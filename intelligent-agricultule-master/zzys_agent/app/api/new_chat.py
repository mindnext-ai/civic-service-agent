"""
基于新数据库结构的智能对话API
支持村庄管理、农户信息、居民信息等新功能
"""
from fastapi import APIRouter, HTTPException, Depends
from pydantic import BaseModel, Field
from typing import Dict, List, Any, Optional
from loguru import logger

from app.main import get_agent_service
from app.core.new_enhanced_agent_service import NewEnhancedAgentService

router = APIRouter()


class ChatRequest(BaseModel):
    """聊天请求模型"""
    query: str = Field(..., description="用户查询内容", min_length=1, max_length=1000)
    user_id: str = Field(default="default", description="用户ID")
    context: Optional[Dict[str, Any]] = Field(default=None, description="上下文信息")


class ChatResponse(BaseModel):
    """聊天响应模型"""
    intent: str = Field(..., description="识别出的意图")
    entities: Dict[str, Any] = Field(default={}, description="提取的实体")
    response: Dict[str, Any] = Field(..., description="响应内容")
    similar_questions: Optional[List[str]] = Field(default=None, description="相似问题推荐")
    timestamp: str = Field(..., description="响应时间戳")
    voice_processing: Optional[Dict[str, Any]] = Field(default=None, description="语音处理信息")


class VoiceChatRequest(BaseModel):
    """语音聊天请求模型"""
    audio_data: str = Field(..., description="Base64编码的音频数据")
    user_id: str = Field(default="default", description="用户ID")
    language: str = Field(default="zh-CN", description="语言代码")


@router.post("/", response_model=ChatResponse)
async def chat(
    request: ChatRequest,
    agent_service: NewEnhancedAgentService = Depends(get_agent_service)
):
    """
    智能对话接口
    
    支持以下类型的查询：
    - 村庄查询：查询一村的基本信息
    - 农户查询：查询张三的农户信息
    - 居民查询：查询李四的居民信息
    - 部门查询：查询便民服务中心的部门信息
    - 统计查询：统计各村庄的人口数据
    - 报告生成：生成本月党建工作报告
    - 政策查询：查看最新政策文件
    - 服务申请：申请低保服务
    - 农业咨询：咨询玉米种植技术
    """
    try:
        logger.info(f"收到聊天请求: {request.query}")
        
        # 处理查询
        response = await agent_service.process_text_query(
            query=request.query,
            user_id=request.user_id,
            context=request.context
        )
        
        logger.info(f"聊天响应生成完成: {response.get('intent', 'unknown')}")
        
        return ChatResponse(**response)
        
    except Exception as e:
        logger.error(f"聊天处理失败: {e}")
        raise HTTPException(
            status_code=500,
            detail=f"处理请求失败: {str(e)}"
        )


@router.post("/voice", response_model=ChatResponse)
async def voice_chat(
    request: VoiceChatRequest,
    agent_service: NewEnhancedAgentService = Depends(get_agent_service)
):
    """
    语音智能对话接口
    
    支持语音输入和语音输出
    """
    try:
        import base64
        
        logger.info(f"收到语音聊天请求: user_id={request.user_id}")
        
        # 解码音频数据
        audio_data = base64.b64decode(request.audio_data)
        
        # 处理语音查询
        response = await agent_service.process_voice_query(
            audio_data=audio_data,
            user_id=request.user_id,
            language=request.language
        )
        
        logger.info(f"语音聊天响应生成完成: {response.get('intent', 'unknown')}")
        
        return ChatResponse(**response)
        
    except Exception as e:
        logger.error(f"语音聊天处理失败: {e}")
        raise HTTPException(
            status_code=500,
            detail=f"语音处理失败: {str(e)}"
        )


@router.get("/suggestions")
async def get_suggestions(
    user_id: str = "default",
    agent_service: NewEnhancedAgentService = Depends(get_agent_service)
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
            
            if intent == "VILLAGE_QUERY":
                suggestions = [
                    "查询一村的基本信息",
                    "统计各村庄的人口数据",
                    "查看村庄的产业特色",
                    "查询村庄的领导班子"
                ]
            elif intent == "FARMER_QUERY":
                suggestions = [
                    "查询张三的农户信息",
                    "统计贫困农户数量",
                    "查看农户的种植情况",
                    "查询农户的收入情况"
                ]
            elif intent == "RESIDENT_QUERY":
                suggestions = [
                    "查询李四的居民信息",
                    "统计居民的学历分布",
                    "查看居民的职业分布",
                    "查询居民的婚姻状况"
                ]
            elif intent == "DEPARTMENT_QUERY":
                suggestions = [
                    "查询便民服务中心的部门信息",
                    "查看各部门的人员配置",
                    "统计部门的工作量",
                    "查询部门的服务项目"
                ]
            elif intent == "STATISTICS_QUERY":
                suggestions = [
                    "统计各村庄的人口数据",
                    "分析农户的收入情况",
                    "查看居民的年龄分布",
                    "统计部门的工作效率"
                ]
            elif intent == "GENERATE_REPORT":
                suggestions = [
                    "生成本月党建工作报告",
                    "生成便民服务季度总结",
                    "生成经济发展年度报告",
                    "生成人口统计报告"
                ]
            elif intent == "QUERY_POLICY":
                suggestions = [
                    "查看最新政策文件",
                    "查询相关制度规定",
                    "下载政策文档",
                    "了解政策申请流程"
                ]
            elif intent == "SERVICE_APPLICATION":
                suggestions = [
                    "申请低保服务",
                    "申请农业补贴",
                    "申请就业服务",
                    "申请教育资助"
                ]
            elif intent == "AGRICULTURAL_CONSULTATION":
                suggestions = [
                    "咨询玉米种植技术",
                    "了解小麦病虫害防治",
                    "查询农产品市场价格",
                    "咨询农业政策"
                ]
        
        # 如果没有偏好或偏好不足，返回默认建议
        if not suggestions:
            suggestions = [
                "查询一村的基本信息",
                "统计各村庄的人口数据",
                "查询张三的农户信息",
                "查看便民服务中心的部门信息",
                "生成本月党建工作报告",
                "申请低保服务",
                "咨询玉米种植技术",
                "查看最新政策文件"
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
    agent_service: NewEnhancedAgentService = Depends(get_agent_service)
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
    agent_service: NewEnhancedAgentService = Depends(get_agent_service)
):
    """
    清除对话历史
    """
    try:
        await agent_service.clear_conversation_history(user_id)
        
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
    agent_service: NewEnhancedAgentService = Depends(get_agent_service)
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


@router.put("/preferences")
async def update_user_preferences(
    user_id: str = "default",
    preferences: Dict[str, Any] = None,
    agent_service: NewEnhancedAgentService = Depends(get_agent_service)
):
    """
    更新用户偏好设置
    """
    try:
        if preferences is None:
            preferences = {}
        
        await agent_service.update_user_preferences(user_id, preferences)
        
        return {
            "message": "用户偏好已更新",
            "user_id": user_id,
            "preferences": preferences
        }
        
    except Exception as e:
        logger.error(f"更新用户偏好失败: {e}")
        raise HTTPException(
            status_code=500,
            detail=f"更新用户偏好失败: {str(e)}"
        )


@router.get("/languages")
async def get_supported_languages(
    agent_service: NewEnhancedAgentService = Depends(get_agent_service)
):
    """
    获取支持的语言列表
    """
    try:
        languages = await agent_service.get_supported_languages()
        
        return {
            "languages": languages
        }
        
    except Exception as e:
        logger.error(f"获取支持语言失败: {e}")
        raise HTTPException(
            status_code=500,
            detail=f"获取支持语言失败: {str(e)}"
        )


@router.get("/voices")
async def get_supported_voices(
    agent_service: NewEnhancedAgentService = Depends(get_agent_service)
):
    """
    获取支持的语音类型列表
    """
    try:
        voices = await agent_service.get_supported_voices()
        
        return {
            "voices": voices
        }
        
    except Exception as e:
        logger.error(f"获取支持语音失败: {e}")
        raise HTTPException(
            status_code=500,
            detail=f"获取支持语音失败: {str(e)}"
        )


@router.get("/status")
async def get_system_status(
    agent_service: NewEnhancedAgentService = Depends(get_agent_service)
):
    """
    获取系统状态
    """
    try:
        status = await agent_service.get_system_status()
        
        return status
        
    except Exception as e:
        logger.error(f"获取系统状态失败: {e}")
        raise HTTPException(
            status_code=500,
            detail=f"获取系统状态失败: {str(e)}"
        )


@router.post("/audio/analyze")
async def analyze_audio_quality(
    audio_data: str,
    agent_service: NewEnhancedAgentService = Depends(get_agent_service)
):
    """
    分析音频质量
    """
    try:
        import base64
        
        # 解码音频数据
        audio_bytes = base64.b64decode(audio_data)
        
        # 分析音频质量
        analysis = await agent_service.analyze_audio_quality(audio_bytes)
        
        return analysis
        
    except Exception as e:
        logger.error(f"分析音频质量失败: {e}")
        raise HTTPException(
            status_code=500,
            detail=f"分析音频质量失败: {str(e)}"
        )


@router.post("/audio/enhance")
async def enhance_audio(
    audio_data: str,
    agent_service: NewEnhancedAgentService = Depends(get_agent_service)
):
    """
    音频增强
    """
    try:
        import base64
        
        # 解码音频数据
        audio_bytes = base64.b64decode(audio_data)
        
        # 音频增强
        enhanced_audio = await agent_service.enhance_audio(audio_bytes)
        
        # 编码增强后的音频
        enhanced_audio_b64 = base64.b64encode(enhanced_audio).decode()
        
        return {
            "enhanced_audio": enhanced_audio_b64,
            "original_size": len(audio_bytes),
            "enhanced_size": len(enhanced_audio)
        }
        
    except Exception as e:
        logger.error(f"音频增强失败: {e}")
        raise HTTPException(
            status_code=500,
            detail=f"音频增强失败: {str(e)}"
        )


