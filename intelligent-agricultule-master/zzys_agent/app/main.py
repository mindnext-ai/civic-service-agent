"""
智政云枢智能Agent系统主应用
"""
from fastapi import FastAPI, Request
from fastapi.middleware.cors import CORSMiddleware
from fastapi.middleware.trustedhost import TrustedHostMiddleware
from fastapi.responses import JSONResponse
import time
import uvicorn
from loguru import logger

from config.settings import settings
from app.api import chat, document, health
from app.core.agent_service import AgentService
from app.utils.model_utils import ModelManager


# 创建FastAPI应用
app = FastAPI(
    title=settings.app_name,
    version=settings.app_version,
    description=settings.app_description,
    docs_url=f"{settings.api_prefix}/docs",
    redoc_url=f"{settings.api_prefix}/redoc",
)

# 添加CORS中间件
app.add_middleware(
    CORSMiddleware,
    allow_origins=settings.cors_origins,
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)

# 添加受信任主机中间件
app.add_middleware(
    TrustedHostMiddleware,
    allowed_hosts=["*"]  # 生产环境应该限制具体域名
)

# 全局变量
model_manager = None
agent_service = None


@app.on_event("startup")
async def startup_event():
    """应用启动事件"""
    global model_manager, agent_service
    
    logger.info("正在启动智政云枢智能Agent系统...")
    
    try:
        # 初始化模型管理器
        logger.info("正在加载深度学习模型...")
        model_manager = ModelManager()
        await model_manager.initialize()
        
        # 初始化智能Agent服务
        logger.info("正在初始化智能Agent服务...")
        agent_service = AgentService(model_manager)
        await agent_service.initialize()
        
        logger.info("智政云枢智能Agent系统启动成功！")
        
    except Exception as e:
        logger.error(f"系统启动失败: {e}")
        raise


@app.on_event("shutdown")
async def shutdown_event():
    """应用关闭事件"""
    global model_manager, agent_service
    
    logger.info("正在关闭智政云枢智能Agent系统...")
    
    try:
        if agent_service:
            await agent_service.cleanup()
        
        if model_manager:
            await model_manager.cleanup()
            
        logger.info("系统关闭完成")
        
    except Exception as e:
        logger.error(f"系统关闭时发生错误: {e}")


@app.middleware("http")
async def add_process_time_header(request: Request, call_next):
    """添加处理时间头"""
    start_time = time.time()
    response = await call_next(request)
    process_time = time.time() - start_time
    response.headers["X-Process-Time"] = str(process_time)
    return response


@app.exception_handler(Exception)
async def global_exception_handler(request: Request, exc: Exception):
    """全局异常处理器"""
    logger.error(f"未处理的异常: {exc}", exc_info=True)
    
    return JSONResponse(
        status_code=500,
        content={
            "error": "内部服务器错误",
            "message": "系统暂时不可用，请稍后重试",
            "request_id": getattr(request.state, "request_id", None)
        }
    )


# 注册API路由
app.include_router(
    health.router,
    prefix=f"{settings.api_prefix}/health",
    tags=["健康检查"]
)

app.include_router(
    chat.router,
    prefix=f"{settings.api_prefix}/chat",
    tags=["智能对话"]
)

app.include_router(
    document.router,
    prefix=f"{settings.api_prefix}/document",
    tags=["文档生成"]
)


@app.get("/")
async def root():
    """根路径"""
    return {
        "message": "智政云枢智能Agent系统",
        "version": settings.app_version,
        "status": "running",
        "docs": f"{settings.api_prefix}/docs"
    }


@app.get(f"{settings.api_prefix}/info")
async def get_system_info():
    """获取系统信息"""
    return {
        "app_name": settings.app_name,
        "version": settings.app_version,
        "description": settings.app_description,
        "models_loaded": model_manager.get_loaded_models() if model_manager else [],
        "services_status": {
            "model_manager": "running" if model_manager else "stopped",
            "agent_service": "running" if agent_service else "stopped"
        }
    }


# 获取全局服务实例的函数
def get_model_manager() -> ModelManager:
    """获取模型管理器实例"""
    if model_manager is None:
        raise RuntimeError("模型管理器未初始化")
    return model_manager


def get_agent_service() -> AgentService:
    """获取智能Agent服务实例"""
    if agent_service is None:
        raise RuntimeError("智能Agent服务未初始化")
    return agent_service


if __name__ == "__main__":
    uvicorn.run(
        "app.main:app",
        host=settings.host,
        port=settings.port,
        reload=settings.debug,
        log_level=settings.log_level.lower()
    )
