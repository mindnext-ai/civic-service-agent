"""
健康检查API
"""
from fastapi import APIRouter, Depends
from pydantic import BaseModel
from typing import Dict, Any
import psutil
import torch
from datetime import datetime
from loguru import logger

from app.main import get_model_manager, get_agent_service
from app.core.agent_service import AgentService
from app.utils.model_utils import ModelManager

router = APIRouter()


class HealthResponse(BaseModel):
    """健康检查响应模型"""
    status: str
    timestamp: str
    version: str
    uptime: str
    system_info: Dict[str, Any]
    model_info: Dict[str, Any]
    service_info: Dict[str, Any]


@router.get("/", response_model=HealthResponse)
async def health_check(
    model_manager: ModelManager = Depends(get_model_manager),
    agent_service: AgentService = Depends(get_agent_service)
):
    """
    健康检查接口
    
    返回系统状态、模型状态和服务状态信息
    """
    try:
        # 获取系统信息
        system_info = {
            "cpu_percent": psutil.cpu_percent(interval=1),
            "memory_percent": psutil.virtual_memory().percent,
            "disk_percent": psutil.disk_usage('/').percent,
            "python_version": f"{psutil.sys.version_info.major}.{psutil.sys.version_info.minor}.{psutil.sys.version_info.micro}",
            "platform": psutil.sys.platform
        }
        
        # 获取GPU信息（如果可用）
        if torch.cuda.is_available():
            system_info["gpu_available"] = True
            system_info["gpu_count"] = torch.cuda.device_count()
            system_info["gpu_memory"] = {
                f"gpu_{i}": {
                    "total": torch.cuda.get_device_properties(i).total_memory,
                    "allocated": torch.cuda.memory_allocated(i),
                    "cached": torch.cuda.memory_reserved(i)
                }
                for i in range(torch.cuda.device_count())
            }
        else:
            system_info["gpu_available"] = False
        
        # 获取模型信息
        model_info = {
            "models_loaded": model_manager.get_loaded_models() if model_manager else [],
            "model_cache_dir": model_manager.cache_dir if model_manager else None,
            "device": model_manager.device if model_manager else None
        }
        
        # 获取服务信息
        service_info = {
            "nlp_service": "running" if agent_service.nlp_service else "stopped",
            "document_service": "running" if agent_service.document_service else "stopped",
            "conversation_history_count": len(agent_service.conversation_history),
            "user_preferences_count": len(agent_service.user_preferences)
        }
        
        # 计算运行时间
        import time
        start_time = getattr(health_check, 'start_time', time.time())
        uptime_seconds = time.time() - start_time
        uptime = f"{int(uptime_seconds // 3600)}h {int((uptime_seconds % 3600) // 60)}m {int(uptime_seconds % 60)}s"
        
        # 确定整体状态
        status = "healthy"
        if system_info["cpu_percent"] > 90 or system_info["memory_percent"] > 90:
            status = "warning"
        if not model_info["models_loaded"] or service_info["nlp_service"] == "stopped":
            status = "unhealthy"
        
        return HealthResponse(
            status=status,
            timestamp=datetime.now().isoformat(),
            version="1.0.0",
            uptime=uptime,
            system_info=system_info,
            model_info=model_info,
            service_info=service_info
        )
        
    except Exception as e:
        logger.error(f"健康检查失败: {e}")
        return HealthResponse(
            status="error",
            timestamp=datetime.now().isoformat(),
            version="1.0.0",
            uptime="unknown",
            system_info={"error": str(e)},
            model_info={"error": str(e)},
            service_info={"error": str(e)}
        )


@router.get("/ready")
async def readiness_check(
    model_manager: ModelManager = Depends(get_model_manager),
    agent_service: AgentService = Depends(get_agent_service)
):
    """
    就绪检查接口
    
    检查服务是否准备好接收请求
    """
    try:
        # 检查模型是否加载
        if not model_manager or not model_manager.get_loaded_models():
            return {"status": "not_ready", "reason": "模型未加载"}
        
        # 检查服务是否初始化
        if not agent_service or not agent_service.nlp_service:
            return {"status": "not_ready", "reason": "服务未初始化"}
        
        # 检查系统资源
        cpu_percent = psutil.cpu_percent(interval=1)
        memory_percent = psutil.virtual_memory().percent
        
        if cpu_percent > 95 or memory_percent > 95:
            return {"status": "not_ready", "reason": "系统资源不足"}
        
        return {"status": "ready", "timestamp": datetime.now().isoformat()}
        
    except Exception as e:
        logger.error(f"就绪检查失败: {e}")
        return {"status": "not_ready", "reason": f"检查失败: {str(e)}"}


@router.get("/live")
async def liveness_check():
    """
    存活检查接口
    
    检查服务是否存活
    """
    try:
        return {
            "status": "alive",
            "timestamp": datetime.now().isoformat(),
            "message": "服务正常运行"
        }
    except Exception as e:
        logger.error(f"存活检查失败: {e}")
        return {
            "status": "dead",
            "timestamp": datetime.now().isoformat(),
            "error": str(e)
        }


@router.get("/metrics")
async def get_metrics(
    model_manager: ModelManager = Depends(get_model_manager),
    agent_service: AgentService = Depends(get_agent_service)
):
    """
    获取系统指标
    
    返回详细的系统性能指标
    """
    try:
        metrics = {
            "timestamp": datetime.now().isoformat(),
            "system": {
                "cpu_percent": psutil.cpu_percent(interval=1),
                "memory": {
                    "total": psutil.virtual_memory().total,
                    "available": psutil.virtual_memory().available,
                    "percent": psutil.virtual_memory().percent,
                    "used": psutil.virtual_memory().used
                },
                "disk": {
                    "total": psutil.disk_usage('/').total,
                    "used": psutil.disk_usage('/').used,
                    "free": psutil.disk_usage('/').free,
                    "percent": psutil.disk_usage('/').percent
                },
                "network": {
                    "bytes_sent": psutil.net_io_counters().bytes_sent,
                    "bytes_recv": psutil.net_io_counters().bytes_recv,
                    "packets_sent": psutil.net_io_counters().packets_sent,
                    "packets_recv": psutil.net_io_counters().packets_recv
                }
            },
            "models": {
                "loaded_models": model_manager.get_loaded_models() if model_manager else [],
                "model_count": len(model_manager.get_loaded_models()) if model_manager else 0
            },
            "services": {
                "conversation_count": len(agent_service.conversation_history) if agent_service else 0,
                "user_count": len(agent_service.user_preferences) if agent_service else 0
            }
        }
        
        # 添加GPU指标
        if torch.cuda.is_available():
            metrics["gpu"] = {
                "available": True,
                "count": torch.cuda.device_count(),
                "devices": [
                    {
                        "id": i,
                        "name": torch.cuda.get_device_name(i),
                        "memory_total": torch.cuda.get_device_properties(i).total_memory,
                        "memory_allocated": torch.cuda.memory_allocated(i),
                        "memory_cached": torch.cuda.memory_reserved(i),
                        "utilization": torch.cuda.utilization(i) if hasattr(torch.cuda, 'utilization') else None
                    }
                    for i in range(torch.cuda.device_count())
                ]
            }
        else:
            metrics["gpu"] = {"available": False}
        
        return metrics
        
    except Exception as e:
        logger.error(f"获取指标失败: {e}")
        return {
            "timestamp": datetime.now().isoformat(),
            "error": str(e)
        }
