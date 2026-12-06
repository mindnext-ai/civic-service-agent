import os

# Dialect must be `opengauss+psycopg2` so the custom OpenGaussDialect is used.
DATABASE_URL = os.environ.get(
    "DATABASE_URL",
    "opengauss+psycopg2://zzys_app:change-me@zzys-gauss:5432/zzys_db")

# Security: JWT secret MUST be injected (no weak default fallback).
JWT_SECRET = os.environ.get("JWT_SECRET")
if not JWT_SECRET:
    raise RuntimeError("JWT_SECRET 未设置：生产必须通过环境变量注入强密钥")
JWT_ALGORITHM = os.environ.get("JWT_ALGORITHM", "HS512")
JWT_EXPIRATION = int(os.environ.get("JWT_EXPIRATION", "86400"))  # seconds

UPLOAD_DIR = os.environ.get("UPLOAD_DIR", "/srv/uploads")
MAX_UPLOAD_MB = int(os.environ.get("MAX_UPLOAD_MB", "10"))

# CORS: comma-separated allowed origins (no wildcard by default).
CORS_ORIGINS = [o.strip() for o in os.environ.get(
    "CORS_ORIGINS", "http://localhost,http://127.0.0.1").split(",") if o.strip()]

# agent-api bridge
AGENT_URL = os.environ.get("AGENT_URL", "http://agent:8000")
AGENT_TIMEOUT = float(os.environ.get("AGENT_TIMEOUT", "95"))
