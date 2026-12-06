import json
import os
import threading
import time

from fastapi import FastAPI, Request
from fastapi.middleware.cors import CORSMiddleware
from fastapi.responses import JSONResponse
from starlette.middleware.base import BaseHTTPMiddleware

from .config import CORS_ORIGINS
from .deps import AuthError, unauthorized_response
from .security import decode_token
from .routers import (archives, assistant, auth, bills, departments, extras,
                      party_jobs, permissions, select, specials, town, users,
                      villages_residents)

app = FastAPI(title="zzys-backend (FastAPI clone)", docs_url=None,
              redoc_url=None, openapi_url=None)

app.add_middleware(
    CORSMiddleware, allow_origins=CORS_ORIGINS,
    allow_credentials=True,
    allow_methods=["GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS"],
    allow_headers=["Authorization", "Content-Type"])


class SecurityHeadersMiddleware(BaseHTTPMiddleware):
    async def dispatch(self, request, call_next):
        response = await call_next(request)
        response.headers.setdefault("X-Content-Type-Options", "nosniff")
        response.headers.setdefault("X-Frame-Options", "SAMEORIGIN")
        response.headers.setdefault("Referrer-Policy", "no-referrer")
        response.headers.setdefault(
            "Permissions-Policy", "geolocation=(), microphone=(), camera=()")
        response.headers.setdefault(
            "Content-Security-Policy", "default-src 'none'; frame-ancestors 'none'")
        return response


_RATE = {}
_RATE_LOCK = threading.Lock()


def _rate_ok(key, limit, window):
    now = time.time()
    with _RATE_LOCK:
        arr = _RATE.setdefault(key, [])
        arr[:] = [t for t in arr if now - t < window]
        if len(arr) >= limit:
            return False
        arr.append(now)
        return True


def _too_many():
    return JSONResponse(
        {"code": 429, "message": "请求过于频繁，请稍后再试",
         "timestamp": int(time.time() * 1000)}, status_code=429)


class RateLimitMiddleware(BaseHTTPMiddleware):
    async def dispatch(self, request, call_next):
        ip = request.client.host if request.client else "unknown"
        path = request.url.path
        if request.method == "POST" and path.endswith("/auth/login"):
            if not _rate_ok("login:" + ip, 10, 60):
                return _too_many()
        if "/assistant/" in path:
            if not _rate_ok("ai:" + ip, 20, 60):
                return _too_many()
        return await call_next(request)


class AuditMiddleware(BaseHTTPMiddleware):
    """Append a JSON line for every mutating request (operation audit)."""

    async def dispatch(self, request, call_next):
        response = await call_next(request)
        if request.method in ("POST", "PUT", "DELETE", "PATCH"):
            try:
                username = None
                auth = request.headers.get("Authorization") or ""
                if auth.startswith("Bearer "):
                    try:
                        username = decode_token(auth[7:]).get("username")
                    except Exception:
                        username = None
                path = os.environ.get("AUDIT_LOG", "/data/logs/audit.log")
                d = os.path.dirname(path)
                if d:
                    os.makedirs(d, exist_ok=True)
                rec = {"ts": time.strftime("%Y-%m-%d %H:%M:%S"),
                       "user": username, "method": request.method,
                       "path": request.url.path, "query": request.url.query,
                       "status": response.status_code,
                       "ip": request.client.host if request.client else None}
                with open(path, "a", encoding="utf-8") as f:
                    f.write(json.dumps(rec, ensure_ascii=False) + "\n")
            except Exception:
                pass
        return response


app.add_middleware(AuditMiddleware)
app.add_middleware(RateLimitMiddleware)
app.add_middleware(SecurityHeadersMiddleware)


@app.exception_handler(AuthError)
async def auth_error_handler(request: Request, exc: AuthError):
    return unauthorized_response(exc)


API = "/api"
for r in (auth.router, users.router, departments.router, permissions.router,
          assistant.router, select.router):
    app.include_router(r, prefix=API)
for r in villages_residents.ROUTERS:
    app.include_router(r, prefix=API)
for r in specials.ROUTERS:
    app.include_router(r, prefix=API)
for r in extras.ROUTERS:
    app.include_router(r, prefix=API)
for r in town.ROUTERS:
    app.include_router(r, prefix=API)
for r in party_jobs.ROUTERS:
    app.include_router(r, prefix=API)
for r in bills.ROUTERS:
    app.include_router(r, prefix=API)
for r in archives.ROUTERS:
    app.include_router(r, prefix=API)

# The original stacks class-level "/api/..." mappings on top of the /api
# context path, so these modules also answer under /api/api/... — mirror it.
for r in (permissions.router, town.household, specials.person_search,
          specials.dashboard, specials.health, town.tasks):
    app.include_router(r, prefix=API + "/api")
