"""Bridge the frontend's `assistantAPI` (/assistant/*) to the agent-api service.

Frontend contract (zzys_frontend/src/api/index.js + TextAssistantPage.vue):
  POST /assistant/chat              {question}                       -> {code:200, data:{type,content,...}}
  POST /assistant/generate-report   {title, period, prompt, templateId} -> {code:200, data:{...}}
  GET  /assistant/suggestions                                          -> {code:200, data:[...]}
  POST /assistant/download-document {content, title, format}          -> {code:200, data:{document,mimeType,fileName}}

Upstream agent-api (agent-api/app.py):
  POST /chat/                {query, user_id, context}  -> {type, content, suggestions, metadata}
  GET  /chat/suggestions    ?user_id=                   -> {suggestions:[...], ...}
  POST /document/generate   {title, period, prompt, template_id} -> {id, title, content, format, created_at}
  POST /document/download   {content, title, format}    -> {document, mimeType, fileName}

Uses stdlib urllib (runs in a thread) so the backend image needs no extra HTTP
dependency; AGENT_URL is injected via environment.
"""
import base64
import io
import json
import urllib.parse
import urllib.request

from fastapi import APIRouter, Body, Depends
from starlette.concurrency import run_in_threadpool

from ..config import AGENT_TIMEOUT, AGENT_URL
from ..deps import get_current_user
from ..envelope import err, ok
from ..models import User

router = APIRouter(prefix="/assistant", tags=["assistant"])
AUTH = Depends(get_current_user)


def _agent_call(method: str, path: str, payload=None, params=None):
    url = AGENT_URL.rstrip("/") + path
    if params:
        url += "?" + urllib.parse.urlencode(params)
    data = None
    headers = {"Accept": "application/json"}
    if payload is not None:
        data = json.dumps(payload, ensure_ascii=False).encode("utf-8")
        headers["Content-Type"] = "application/json"
    req = urllib.request.Request(url, data=data, headers=headers, method=method)
    with urllib.request.urlopen(req, timeout=AGENT_TIMEOUT) as resp:
        raw = resp.read().decode("utf-8")
    return json.loads(raw) if raw else {}


async def _call(method: str, path: str, payload=None, params=None):
    return await run_in_threadpool(_agent_call, method, path, payload, params)


def _uid(body, current):
    return str(body.get("user_id") or body.get("userId")
               or getattr(current, "username", "default"))


@router.post("/chat")
async def assistant_chat(body: dict = Body(...), current: User = AUTH):
    question = body.get("question") or body.get("query") or body.get("message")
    if not question:
        return err("提问内容不能为空", code=400)
    payload = {"query": question, "user_id": _uid(body, current),
               "context": body.get("context")}
    try:
        data = await _call("POST", "/chat/", payload)
    except Exception as exc:  # network / upstream failure -> business error envelope
        return err(f"智能服务调用失败: {exc}", code=502)
    # upstream returns {type, content, suggestions, metadata}; frontend reads data.type / data.content
    return ok(data, "对话成功")


@router.get("/suggestions")
async def assistant_suggestions(user_id: str = None, current: User = AUTH):
    uid = user_id or getattr(current, "username", "default")
    try:
        data = await _call("GET", "/chat/suggestions", params={"user_id": uid})
    except Exception as exc:
        return err(f"智能服务调用失败: {exc}", code=502)
    suggestions = data.get("suggestions", data) if isinstance(data, dict) else data
    return ok(suggestions, "获取建议成功")


@router.post("/generate-report")
async def assistant_generate_report(body: dict = Body(...), current: User = AUTH):
    payload = {
        "title": body.get("title") or "工作报告",
        "period": body.get("period"),
        "prompt": body.get("prompt") or body.get("topic"),
        "template_id": body.get("template_id") or body.get("templateId"),
    }
    try:
        data = await _call("POST", "/document/generate", payload)
    except Exception as exc:
        return err(f"报告生成失败: {exc}", code=502)
    return ok(data, "生成报告成功")


@router.post("/download-document")
async def assistant_download_document(body: dict = Body(...), current: User = AUTH):
    content = body.get("content")
    if not content:
        return err("文档内容不能为空", code=400)
    payload = {"content": content,
               "title": body.get("title") or "工作报告",
               "format": body.get("format") or "txt"}
    fmt = payload["format"].lower()
    title = payload["title"]
    if fmt in ("docx", "word", "doc"):
        try:
            from docx import Document
            doc = Document()
            for line in content.splitlines():
                s = line.rstrip()
                if s.startswith("### "):
                    doc.add_heading(s[4:], level=3)
                elif s.startswith("## "):
                    doc.add_heading(s[3:], level=2)
                elif s.startswith("# "):
                    doc.add_heading(s[2:], level=1)
                elif not s.strip():
                    doc.add_paragraph("")
                else:
                    doc.add_paragraph(s.replace("**", ""))
            buf = io.BytesIO()
            doc.save(buf)
            b64 = base64.b64encode(buf.getvalue()).decode()
            return ok({"document": b64, "encoding": "base64",
                       "mimeType": "application/vnd.openxmlformats-officedocument.wordprocessingml.document",
                       "fileName": f"{title}.docx"}, "下载文档成功")
        except Exception as exc:
            return err(f"Word 生成失败: {exc}", code=502)
    try:
        data = await _call("POST", "/document/download", payload)
    except Exception as exc:
        return err(f"文档生成失败: {exc}", code=502)
    return ok(data, "下载文档成功")
