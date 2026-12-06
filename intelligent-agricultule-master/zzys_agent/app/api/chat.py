"""
智能对话API
"""
from fastapi import APIRouter, HTTPException, Depends
from pydantic import BaseModel, Field
from typing import Dict, List, Any, Optional
from loguru import logger

from app.main import get_agent_service
from app.core.agent_service import AgentService

router = APIRouter()


class ChatRequest(BaseModel):
    """聊天请求模型"""
    query: str = Field(..., description="用户查询内容", min_length=1, max_length=1000)
    user_id: str = Field(default="default", description="用户ID")
    context: Optional[Dict[str, Any]] = Field(default=None, description="上下文信息")


class ChatResponse(BaseModel):
    """聊天响应模型"""
    type: str = Field(..., description="响应类型")
    content: Any = Field(..., description="响应内容")
    suggestions: List[str] = Field(default=[], description="智能建议")
    metadata: Optional[Dict[str, Any]] = Field(default=None, description="元数据")


@router.post("/", response_model=ChatResponse)
async def chat(
    request: ChatRequest,
    agent_service: AgentService = Depends(get_agent_service)
):
    """
    智能对话接口
    
    支持以下类型的查询：
    - 报告生成：生成本月党建工作报告
    - 人员查询：查询便民服务中心科级干部
    - 政策查询：查看最新政策文件
    - 数据统计：统计人口数据
    - 文件操作：下载报告文档
    """
    try:
        logger.info(f"收到聊天请求: {request.query}")
        
        # 处理查询
        response = await agent_service.process_query(
            query=request.query,
            user_id=request.user_id,
            context=request.context
        )
        
        logger.info(f"聊天响应生成完成: {response.get('type', 'unknown')}")
        
        return ChatResponse(**response)
        
    except Exception as e:
        logger.error(f"聊天处理失败: {e}")
        raise HTTPException(
            status_code=500,
            detail=f"处理请求失败: {str(e)}"
        )


@router.get("/suggestions")
async def get_suggestions(
    user_id: str = "default",
    agent_service: AgentService = Depends(get_agent_service)
):
    """
    获取智能建议问题
    """
    try:
        # 获取用户偏好
        preferences = await agent_service.get_user_preferences(user_id)
        
        # 根据用户偏好生成建议
        suggestions = []
        
        # 获取最常用的意图
        frequent_intents = preferences.get("frequent_intents", {})
        if frequent_intents:
            most_frequent = max(frequent_intents.items(), key=lambda x: x[1])
            intent = most_frequent[0]
            
            if intent == "GENERATE_REPORT":
                suggestions = [
                    "生成本月党建工作报告",
                    "生成便民服务季度总结",
                    "生成经济发展年度报告"
                ]
            elif intent == "QUERY_PERSONNEL":
                suggestions = [
                    "查询便民服务中心人员",
                    "查看科级干部名单",
                    "统计在职人员信息"
                ]
            elif intent == "QUERY_POLICY":
                suggestions = [
                    "查看最新政策文件",
                    "查询相关制度规定",
                    "下载政策文档"
                ]
            elif intent == "STATISTICS":
                suggestions = [
                    "统计人口数据",
                    "分析经济指标",
                    "查看服务统计"
                ]
        
        # 如果没有偏好或偏好不足，返回默认建议
        if not suggestions:
            suggestions = [
                "生成本月工作报表",
                "查询在职干部信息",
                "统计民生工作数据",
                "查看最新政策文件",
                "查询便民服务事项",
                "生成党建工作总结"
            ]
        
        return {
            "suggestions": suggestions,
            "user_id": user_id,
            "preferences": preferences
        }
        
    except Exception as e:
        logger.error(f"获取建议失败: {e}")
        raise HTTPException(
            status_code=500,
            detail=f"获取建议失败: {str(e)}"
        )


@router.get("/history")
async def get_conversation_history(
    user_id: str = "default",
    limit: int = 10,
    agent_service: AgentService = Depends(get_agent_service)
):
    """
    获取对话历史
    """
    try:
        history = await agent_service.get_conversation_history(user_id)
        
        # 限制返回数量
        if limit > 0:
            history = history[-limit:]
        
        return {
            "user_id": user_id,
            "history": history,
            "total_count": len(history)
        }
        
    except Exception as e:
        logger.error(f"获取对话历史失败: {e}")
        raise HTTPException(
            status_code=500,
            detail=f"获取对话历史失败: {str(e)}"
        )


@router.delete("/history")
async def clear_conversation_history(
    user_id: str = "default",
    agent_service: AgentService = Depends(get_agent_service)
):
    """
    清除对话历史
    """
    try:
        # 这里应该实现清除特定用户历史记录的逻辑
        # 目前只是返回成功响应
        return {
            "message": "对话历史已清除",
            "user_id": user_id
        }
        
    except Exception as e:
        logger.error(f"清除对话历史失败: {e}")
        raise HTTPException(
            status_code=500,
            detail=f"清除对话历史失败: {str(e)}"
        )


@router.get("/preferences")
async def get_user_preferences(
    user_id: str = "default",
    agent_service: AgentService = Depends(get_agent_service)
):
    """
    获取用户偏好设置
    """
    try:
        preferences = await agent_service.get_user_preferences(user_id)
        
        return {
            "user_id": user_id,
            "preferences": preferences
        }
        
    except Exception as e:
        logger.error(f"获取用户偏好失败: {e}")
        raise HTTPException(
            status_code=500,
            detail=f"获取用户偏好失败: {str(e)}"
        )
