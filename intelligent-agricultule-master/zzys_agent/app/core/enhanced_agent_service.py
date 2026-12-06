"""
增强的智能Agent服务
集成增强的NLP服务和语音服务
"""

import asyncio
import logging
from typing import Dict, Any, Optional, List
from datetime import datetime
import json
import base64

from .enhanced_nlp_service import EnhancedNLPService
from .voice_service import VoiceService
from .document_service import DocumentService

logger = logging.getLogger(__name__)

class EnhancedAgentService:
    """增强的智能Agent服务类"""
    
    def __init__(self):
        self.nlp_service = EnhancedNLPService()
        self.voice_service = VoiceService()
        self.document_service = DocumentService()
        self.conversation_sessions = {}
        self.user_preferences = {}
    
    async def process_text_query(self, query: str, user_id: str, context: Dict = None) -> Dict[str, Any]:
        """
        处理文本查询
        
        Args:
            query: 用户查询文本
            user_id: 用户ID
            context: 上下文信息
            
        Returns:
            处理结果
        """
        try:
            # 使用增强的NLP服务处理查询
            result = await self.nlp_service.process_query(query, user_id, context)
            
            # 根据结果类型进行进一步处理
            if result["response"]["type"] == "policy_list":
                result["response"]["data"] = await self._enrich_policy_data(result["response"]["data"])
            elif result["response"]["type"] == "service_application":
                result["response"]["data"] = await self._enrich_service_data(result["response"]["data"])
            elif result["response"]["type"] == "agricultural_consultation":
                result["response"]["data"] = await self._enrich_agricultural_data(result["response"]["data"])
            
            # 添加相似问题推荐
            similar_questions = await self.nlp_service.get_similar_questions(query)
            if similar_questions:
                result["similar_questions"] = similar_questions
            
            return result
            
        except Exception as e:
            logger.error(f"处理文本查询失败: {e}")
            return {
                "intent": "error",
                "entities": {},
                "response": {
                    "type": "error",
                    "content": "抱歉，处理您的请求时出现了错误，请稍后重试。",
                    "confidence": 0.0
                },
                "timestamp": datetime.now().isoformat()
            }
    
    async def process_voice_query(self, audio_data: bytes, user_id: str, language: str = "zh-CN") -> Dict[str, Any]:
        """
        处理语音查询
        
        Args:
            audio_data: 音频数据
            user_id: 用户ID
            language: 语言代码
            
        Returns:
            处理结果
        """
        try:
            # 语音转文字
            stt_result = await self.voice_service.speech_to_text(audio_data, language)
            
            if not stt_result["success"]:
                return {
                    "intent": "error",
                    "entities": {},
                    "response": {
                        "type": "error",
                        "content": "语音识别失败，请重新说话或使用文字输入。",
                        "confidence": 0.0
                    },
                    "timestamp": datetime.now().isoformat(),
                    "voice_processing": {
                        "speech_to_text": stt_result,
                        "text_to_speech": None
                    }
                }
            
            # 处理识别出的文本
            text_result = await self.process_text_query(stt_result["text"], user_id)
            
            # 生成语音回复
            tts_audio = None
            if text_result["response"]["type"] in ["text", "policy_list", "service_application"]:
                tts_audio = await self._generate_voice_response(text_result["response"])
            
            # 添加语音处理信息
            text_result["voice_processing"] = {
                "speech_to_text": stt_result,
                "text_to_speech": {
                    "success": tts_audio is not None,
                    "audio_data": base64.b64encode(tts_audio).decode() if tts_audio else None
                }
            }
            
            return text_result
            
        except Exception as e:
            logger.error(f"处理语音查询失败: {e}")
            return {
                "intent": "error",
                "entities": {},
                "response": {
                    "type": "error",
                    "content": "语音处理失败，请稍后重试。",
                    "confidence": 0.0
                },
                "timestamp": datetime.now().isoformat(),
                "voice_processing": {
                    "speech_to_text": {"success": False, "error": str(e)},
                    "text_to_speech": None
                }
            }
    
    async def generate_document(self, document_type: str, data: Dict[str, Any], user_id: str) -> Dict[str, Any]:
        """
        生成文档
        
        Args:
            document_type: 文档类型
            data: 文档数据
            user_id: 用户ID
            
        Returns:
            文档生成结果
        """
        try:
            # 使用文档服务生成文档
            result = await self.document_service.generate_document(document_type, data)
            
            return {
                "success": True,
                "document_type": document_type,
                "document_data": result,
                "timestamp": datetime.now().isoformat()
            }
            
        except Exception as e:
            logger.error(f"生成文档失败: {e}")
            return {
                "success": False,
                "error": str(e),
                "timestamp": datetime.now().isoformat()
            }
    
    async def get_conversation_history(self, user_id: str) -> List[Dict[str, Any]]:
        """获取对话历史"""
        return await self.nlp_service.get_conversation_history(user_id)
    
    async def clear_conversation_history(self, user_id: str):
        """清除对话历史"""
        await self.nlp_service.clear_conversation_history(user_id)
    
    async def get_supported_languages(self) -> Dict[str, str]:
        """获取支持的语言"""
        return await self.voice_service.get_supported_languages()
    
    async def get_supported_voices(self) -> Dict[str, str]:
        """获取支持的语音类型"""
        return await self.voice_service.get_supported_voices()
    
    async def analyze_audio_quality(self, audio_data: bytes) -> Dict[str, Any]:
        """分析音频质量"""
        return await self.voice_service.analyze_audio_quality(audio_data)
    
    async def enhance_audio(self, audio_data: bytes) -> bytes:
        """音频增强"""
        return await self.voice_service.enhance_audio(audio_data)
    
    async def _enrich_policy_data(self, policies: List[Dict]) -> List[Dict]:
        """丰富政策数据"""
        try:
            enriched_policies = []
            for policy in policies:
                # 添加更多政策信息
                enriched_policy = policy.copy()
                enriched_policy["application_guide"] = await self._get_policy_application_guide(policy)
                enriched_policy["related_services"] = await self._get_related_services(policy)
                enriched_policies.append(enriched_policy)
            
            return enriched_policies
            
        except Exception as e:
            logger.error(f"丰富政策数据失败: {e}")
            return policies
    
    async def _enrich_service_data(self, service_data: Dict) -> Dict:
        """丰富服务数据"""
        try:
            enriched_data = service_data.copy()
            
            # 添加服务状态检查
            enriched_data["service_status"] = await self._check_service_status(service_data.get("service_type"))
            
            # 添加预约功能
            enriched_data["appointment_available"] = await self._check_appointment_availability(service_data.get("service_type"))
            
            # 添加在线办理状态
            enriched_data["online_available"] = await self._check_online_availability(service_data.get("service_type"))
            
            return enriched_data
            
        except Exception as e:
            logger.error(f"丰富服务数据失败: {e}")
            return service_data
    
    async def _enrich_agricultural_data(self, agricultural_data: Dict) -> Dict:
        """丰富农业数据"""
        try:
            enriched_data = agricultural_data.copy()
            
            # 添加天气信息
            enriched_data["weather_info"] = await self._get_weather_info()
            
            # 添加市场价格信息
            enriched_data["market_prices"] = await self._get_market_prices(agricultural_data.get("topic"))
            
            # 添加专家建议
            enriched_data["expert_advice"] = await self._get_expert_advice(agricultural_data.get("topic"))
            
            return enriched_data
            
        except Exception as e:
            logger.error(f"丰富农业数据失败: {e}")
            return agricultural_data
    
    async def _generate_voice_response(self, response: Dict[str, Any]) -> Optional[bytes]:
        """生成语音回复"""
        try:
            if response["type"] == "text":
                return await self.voice_service.text_to_speech(response["content"])
            elif response["type"] == "policy_list":
                # 将政策列表转换为语音
                text = "找到以下相关政策："
                for i, policy in enumerate(response["data"][:3], 1):
                    text += f"{i}、{policy['title']}。"
                return await self.voice_service.text_to_speech(text)
            elif response["type"] == "service_application":
                # 将服务申请信息转换为语音
                text = f"您想申请{response['data']['service_type']}服务。"
                if "application_guide" in response["data"]:
                    text += f"办理流程：{response['data']['application_guide']}"
                return await self.voice_service.text_to_speech(text)
            else:
                return None
                
        except Exception as e:
            logger.error(f"生成语音回复失败: {e}")
            return None
    
    async def _get_policy_application_guide(self, policy: Dict) -> str:
        """获取政策申请指导"""
        # 这里应该连接实际的政策数据库
        return "请携带相关材料到指定部门办理"
    
    async def _get_related_services(self, policy: Dict) -> List[str]:
        """获取相关服务"""
        # 这里应该根据政策类型返回相关服务
        return ["在线申请", "进度查询", "结果通知"]
    
    async def _check_service_status(self, service_type: str) -> str:
        """检查服务状态"""
        # 这里应该检查实际的服务状态
        return "正常"
    
    async def _check_appointment_availability(self, service_type: str) -> bool:
        """检查预约可用性"""
        # 这里应该检查实际的预约情况
        return True
    
    async def _check_online_availability(self, service_type: str) -> bool:
        """检查在线办理可用性"""
        # 这里应该检查实际的在线办理状态
        return True
    
    async def _get_weather_info(self) -> Dict[str, Any]:
        """获取天气信息"""
        # 这里应该连接天气API
        return {
            "temperature": "15°C",
            "weather": "晴",
            "humidity": "60%",
            "wind": "微风"
        }
    
    async def _get_market_prices(self, topic: str) -> Dict[str, Any]:
        """获取市场价格信息"""
        # 这里应该连接市场价格API
        return {
            "玉米": "2.5元/斤",
            "小麦": "3.2元/斤",
            "大豆": "4.8元/斤"
        }
    
    async def _get_expert_advice(self, topic: str) -> str:
        """获取专家建议"""
        # 这里应该连接专家系统
        return "建议咨询当地农技部门获取专业指导"
    
    async def get_user_preferences(self, user_id: str) -> Dict[str, Any]:
        """获取用户偏好"""
        return self.user_preferences.get(user_id, {})
    
    async def update_user_preferences(self, user_id: str, preferences: Dict[str, Any]):
        """更新用户偏好"""
        self.user_preferences[user_id] = preferences
    
    async def get_system_status(self) -> Dict[str, Any]:
        """获取系统状态"""
        return {
            "nlp_service": "正常",
            "voice_service": "正常",
            "document_service": "正常",
            "timestamp": datetime.now().isoformat()
        }
