"""
文档生成API
"""
from fastapi import APIRouter, HTTPException, Depends
from fastapi.responses import Response
from pydantic import BaseModel, Field
from typing import Dict, List, Any, Optional
import base64
from loguru import logger

from app.main import get_agent_service
from app.core.agent_service import AgentService

router = APIRouter()


class DocumentRequest(BaseModel):
    """文档生成请求模型"""
    content: str = Field(..., description="文档内容", min_length=1)
    title: str = Field(..., description="文档标题", min_length=1, max_length=100)
    format: str = Field(default="pdf", description="文档格式", regex="^(pdf|word|excel|html)$")
    template: Optional[str] = Field(default=None, description="模板名称")
    metadata: Optional[Dict[str, Any]] = Field(default=None, description="元数据")


class DocumentResponse(BaseModel):
    """文档生成响应模型"""
    document: str = Field(..., description="文档内容（base64编码）")
    title: str = Field(..., description="文档标题")
    format: str = Field(..., description="文档格式")
    mime_type: str = Field(..., description="MIME类型")
    file_extension: str = Field(..., description="文件扩展名")
    file_name: str = Field(..., description="文件名")


@router.post("/generate", response_model=DocumentResponse)
async def generate_document(
    request: DocumentRequest,
    agent_service: AgentService = Depends(get_agent_service)
):
    """
    生成文档
    
    支持以下格式：
    - PDF: 专业报告格式
    - Word: 可编辑文档格式
    - Excel: 数据表格格式
    - HTML: 网页格式
    """
    try:
        logger.info(f"收到文档生成请求: {request.title}, 格式: {request.format}")
        
        # 根据格式生成文档
        if request.format.lower() == "pdf":
            document_content = await agent_service.document_service.generate_pdf_report(
                content=request.content,
                title=request.title,
                metadata=request.metadata
            )
            mime_type = "application/pdf"
            file_extension = "pdf"
            
        elif request.format.lower() in ["word", "docx"]:
            document_content = await agent_service.document_service.generate_word_report(
                content=request.content,
                title=request.title,
                metadata=request.metadata
            )
            mime_type = "application/vnd.openxmlformats-officedocument.wordprocessingml.document"
            file_extension = "docx"
            
        elif request.format.lower() in ["excel", "xlsx"]:
            # 这里需要将内容转换为表格数据
            # 暂时使用模拟数据
            data = [
                {"项目": "工作完成情况", "数量": "18项", "完成率": "100%"},
                {"项目": "群众反映问题", "数量": "35件", "完成率": "95%"},
                {"项目": "便民服务活动", "数量": "15次", "完成率": "100%"},
                {"项目": "群众来访", "数量": "120人次", "完成率": "100%"}
            ]
            
            document_content = await agent_service.document_service.generate_excel_report(
                data=data,
                title=request.title,
                metadata=request.metadata
            )
            mime_type = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
            file_extension = "xlsx"
            
        elif request.format.lower() == "html":
            document_content = await agent_service.document_service.generate_html_report(
                content=request.content,
                title=request.title,
                metadata=request.metadata
            )
            mime_type = "text/html"
            file_extension = "html"
            
        else:
            raise HTTPException(
                status_code=400,
                detail=f"不支持的文档格式: {request.format}"
            )
        
        # 生成文件名
        from datetime import datetime
        timestamp = datetime.now().strftime("%Y%m%d_%H%M%S")
        file_name = f"{request.title}_{timestamp}.{file_extension}"
        
        logger.info(f"文档生成完成: {file_name}")
        
        return DocumentResponse(
            document=document_content,
            title=request.title,
            format=request.format,
            mime_type=mime_type,
            file_extension=file_extension,
            file_name=file_name
        )
        
    except Exception as e:
        logger.error(f"文档生成失败: {e}")
        raise HTTPException(
            status_code=500,
            detail=f"文档生成失败: {str(e)}"
        )


@router.post("/download")
async def download_document(
    request: DocumentRequest,
    agent_service: AgentService = Depends(get_agent_service)
):
    """
    下载文档（直接返回文件流）
    """
    try:
        logger.info(f"收到文档下载请求: {request.title}, 格式: {request.format}")
        
        # 生成文档
        response = await generate_document(request, agent_service)
        
        # 解码base64内容
        document_bytes = base64.b64decode(response.document)
        
        # 返回文件流
        return Response(
            content=document_bytes,
            media_type=response.mime_type,
            headers={
                "Content-Disposition": f"attachment; filename={response.file_name}",
                "Content-Length": str(len(document_bytes))
            }
        )
        
    except Exception as e:
        logger.error(f"文档下载失败: {e}")
        raise HTTPException(
            status_code=500,
            detail=f"文档下载失败: {str(e)}"
        )


@router.get("/templates")
async def get_available_templates():
    """
    获取可用的文档模板
    """
    try:
        templates = [
            {
                "name": "report",
                "title": "工作报告模板",
                "description": "适用于各类工作报告生成",
                "sections": ["基本情况", "工作完成情况", "工作亮点", "存在问题", "下步计划"],
                "supported_formats": ["pdf", "word", "html"]
            },
            {
                "name": "policy",
                "title": "政策文件模板",
                "description": "适用于政策文件生成",
                "sections": ["总体要求", "主要任务", "保障措施"],
                "supported_formats": ["pdf", "word", "html"]
            },
            {
                "name": "personnel",
                "title": "人员信息模板",
                "description": "适用于人员信息报表生成",
                "sections": ["基本信息", "工作经历", "联系方式"],
                "supported_formats": ["excel", "pdf", "word"]
            },
            {
                "name": "statistics",
                "title": "统计报表模板",
                "description": "适用于数据统计报表生成",
                "sections": ["数据概览", "详细统计", "分析结论"],
                "supported_formats": ["excel", "pdf", "html"]
            }
        ]
        
        return {
            "templates": templates,
            "total_count": len(templates)
        }
        
    except Exception as e:
        logger.error(f"获取模板列表失败: {e}")
        raise HTTPException(
            status_code=500,
            detail=f"获取模板列表失败: {str(e)}"
        )


@router.get("/formats")
async def get_supported_formats():
    """
    获取支持的文档格式
    """
    try:
        formats = [
            {
                "format": "pdf",
                "name": "PDF文档",
                "description": "专业报告格式，适合打印和分享",
                "mime_type": "application/pdf",
                "extension": "pdf"
            },
            {
                "format": "word",
                "name": "Word文档",
                "description": "可编辑文档格式，适合进一步编辑",
                "mime_type": "application/vnd.openxmlformats-officedocument.wordprocessingml.document",
                "extension": "docx"
            },
            {
                "format": "excel",
                "name": "Excel表格",
                "description": "数据表格格式，适合数据展示和分析",
                "mime_type": "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                "extension": "xlsx"
            },
            {
                "format": "html",
                "name": "HTML网页",
                "description": "网页格式，适合在线查看和分享",
                "mime_type": "text/html",
                "extension": "html"
            }
        ]
        
        return {
            "formats": formats,
            "total_count": len(formats)
        }
        
    except Exception as e:
        logger.error(f"获取格式列表失败: {e}")
        raise HTTPException(
            status_code=500,
            detail=f"获取格式列表失败: {str(e)}"
        )


@router.post("/batch-generate")
async def batch_generate_documents(
    requests: List[DocumentRequest],
    agent_service: AgentService = Depends(get_agent_service)
):
    """
    批量生成文档
    """
    try:
        if len(requests) > 10:
            raise HTTPException(
                status_code=400,
                detail="批量生成文档数量不能超过10个"
            )
        
        logger.info(f"收到批量文档生成请求: {len(requests)}个文档")
        
        results = []
        for i, request in enumerate(requests):
            try:
                response = await generate_document(request, agent_service)
                results.append({
                    "index": i,
                    "success": True,
                    "response": response
                })
            except Exception as e:
                results.append({
                    "index": i,
                    "success": False,
                    "error": str(e)
                })
        
        success_count = sum(1 for r in results if r["success"])
        
        return {
            "results": results,
            "total_count": len(requests),
            "success_count": success_count,
            "failure_count": len(requests) - success_count
        }
        
    except Exception as e:
        logger.error(f"批量文档生成失败: {e}")
        raise HTTPException(
            status_code=500,
            detail=f"批量文档生成失败: {str(e)}"
        )
