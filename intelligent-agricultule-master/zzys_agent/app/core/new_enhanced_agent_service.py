"""
基于新数据库结构的增强智能Agent服务
支持村庄管理、农户信息、居民信息等新功能
"""

import asyncio
import logging
from typing import Dict, Any, Optional, List
from datetime import datetime
import json
import base64
import httpx

from .enhanced_nlp_service import EnhancedNLPService
from .voice_service import VoiceService
from .document_service import DocumentService

logger = logging.getLogger(__name__)

class NewEnhancedAgentService:
    """基于新数据库结构的增强智能Agent服务类"""
    
    def __init__(self, backend_base_url: str = "http://localhost:8080"):
        self.nlp_service = EnhancedNLPService()
        self.voice_service = VoiceService()
        self.document_service = DocumentService()
        self.backend_base_url = backend_base_url
        self.conversation_sessions = {}
        self.user_preferences = {}
    
    async def process_text_query(self, query: str, user_id: str, context: Dict = None) -> Dict[str, Any]:
        """
        处理文本查询，支持新的数据库结构
        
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
            if result["response"]["type"] == "village_query":
                result["response"]["data"] = await self._enrich_village_data(result["response"]["data"])
            elif result["response"]["type"] == "farmer_query":
                result["response"]["data"] = await self._enrich_farmer_data(result["response"]["data"])
            elif result["response"]["type"] == "resident_query":
                result["response"]["data"] = await self._enrich_resident_data(result["response"]["data"])
            elif result["response"]["type"] == "department_query":
                result["response"]["data"] = await self._enrich_department_data(result["response"]["data"])
            elif result["response"]["type"] == "statistics_query":
                result["response"]["data"] = await self._enrich_statistics_data(result["response"]["data"])
            elif result["response"]["type"] == "policy_list":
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
            if text_result["response"]["type"] in ["text", "village_query", "farmer_query", "resident_query", "department_query", "statistics_query", "policy_list", "service_application"]:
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
    
    async def _enrich_village_data(self, village_data: Dict) -> Dict:
        """丰富村庄数据"""
        try:
            enriched_data = village_data.copy()
            
            # 获取村庄详细信息
            if "village_id" in village_data:
                village_detail = await self._get_village_detail(village_data["village_id"])
                if village_detail:
                    enriched_data["village_detail"] = village_detail
            
            # 获取村庄统计信息
            if "village_id" in village_data:
                village_stats = await self._get_village_statistics(village_data["village_id"])
                if village_stats:
                    enriched_data["village_statistics"] = village_stats
            
            # 获取村庄农户信息
            if "village_id" in village_data:
                farmers = await self._get_village_farmers(village_data["village_id"])
                if farmers:
                    enriched_data["farmers"] = farmers
            
            # 获取村庄居民信息
            if "village_id" in village_data:
                residents = await self._get_village_residents(village_data["village_id"])
                if residents:
                    enriched_data["residents"] = residents
            
            return enriched_data
            
        except Exception as e:
            logger.error(f"丰富村庄数据失败: {e}")
            return village_data
    
    async def _enrich_farmer_data(self, farmer_data: Dict) -> Dict:
        """丰富农户数据"""
        try:
            enriched_data = farmer_data.copy()
            
            # 获取农户详细信息
            if "farmer_id" in farmer_data:
                farmer_detail = await self._get_farmer_detail(farmer_data["farmer_id"])
                if farmer_detail:
                    enriched_data["farmer_detail"] = farmer_detail
            
            # 获取农户统计信息
            farmer_stats = await self._get_farmer_statistics()
            if farmer_stats:
                enriched_data["farmer_statistics"] = farmer_stats
            
            # 获取农业建议
            if "main_crop" in farmer_data:
                agricultural_advice = await self._get_agricultural_advice(farmer_data["main_crop"])
                if agricultural_advice:
                    enriched_data["agricultural_advice"] = agricultural_advice
            
            return enriched_data
            
        except Exception as e:
            logger.error(f"丰富农户数据失败: {e}")
            return farmer_data
    
    async def _enrich_resident_data(self, resident_data: Dict) -> Dict:
        """丰富居民数据"""
        try:
            enriched_data = resident_data.copy()
            
            # 获取居民详细信息
            if "resident_id" in resident_data:
                resident_detail = await self._get_resident_detail(resident_data["resident_id"])
                if resident_detail:
                    enriched_data["resident_detail"] = resident_detail
            
            # 获取居民统计信息
            resident_stats = await self._get_resident_statistics()
            if resident_stats:
                enriched_data["resident_statistics"] = resident_stats
            
            # 获取相关服务
            if "occupation" in resident_data:
                related_services = await self._get_related_services_by_occupation(resident_data["occupation"])
                if related_services:
                    enriched_data["related_services"] = related_services
            
            return enriched_data
            
        except Exception as e:
            logger.error(f"丰富居民数据失败: {e}")
            return resident_data
    
    async def _enrich_department_data(self, department_data: Dict) -> Dict:
        """丰富部门数据"""
        try:
            enriched_data = department_data.copy()
            
            # 获取部门详细信息
            if "department_id" in department_data:
                department_detail = await self._get_department_detail(department_data["department_id"])
                if department_detail:
                    enriched_data["department_detail"] = department_detail
            
            # 获取部门统计信息
            department_stats = await self._get_department_statistics()
            if department_stats:
                enriched_data["department_statistics"] = department_stats
            
            # 获取部门服务
            if "department_id" in department_data:
                department_services = await self._get_department_services(department_data["department_id"])
                if department_services:
                    enriched_data["department_services"] = department_services
            
            return enriched_data
            
        except Exception as e:
            logger.error(f"丰富部门数据失败: {e}")
            return department_data
    
    async def _enrich_statistics_data(self, statistics_data: Dict) -> Dict:
        """丰富统计数据"""
        try:
            enriched_data = statistics_data.copy()
            
            # 获取综合统计概览
            overview_stats = await self._get_overview_statistics()
            if overview_stats:
                enriched_data["overview_statistics"] = overview_stats
            
            # 获取趋势分析
            trend_analysis = await self._get_trend_analysis(statistics_data.get("stat_type"))
            if trend_analysis:
                enriched_data["trend_analysis"] = trend_analysis
            
            # 获取对比分析
            comparison_analysis = await self._get_comparison_analysis(statistics_data.get("stat_type"))
            if comparison_analysis:
                enriched_data["comparison_analysis"] = comparison_analysis
            
            return enriched_data
            
        except Exception as e:
            logger.error(f"丰富统计数据失败: {e}")
            return statistics_data
    
    async def _get_village_detail(self, village_id: int) -> Optional[Dict]:
        """获取村庄详细信息"""
        try:
            async with httpx.AsyncClient() as client:
                response = await client.get(f"{self.backend_base_url}/villages/{village_id}")
                if response.status_code == 200:
                    return response.json()
        except Exception as e:
            logger.error(f"获取村庄详情失败: {e}")
        return None
    
    async def _get_village_statistics(self, village_id: int) -> Optional[Dict]:
        """获取村庄统计信息"""
        try:
            async with httpx.AsyncClient() as client:
                response = await client.get(f"{self.backend_base_url}/villages/statistics/overview")
                if response.status_code == 200:
                    return response.json()
        except Exception as e:
            logger.error(f"获取村庄统计失败: {e}")
        return None
    
    async def _get_village_farmers(self, village_id: int) -> Optional[List[Dict]]:
        """获取村庄农户信息"""
        try:
            async with httpx.AsyncClient() as client:
                response = await client.get(f"{self.backend_base_url}/farmers/village/{village_id}")
                if response.status_code == 200:
                    return response.json()
        except Exception as e:
            logger.error(f"获取村庄农户失败: {e}")
        return None
    
    async def _get_village_residents(self, village_id: int) -> Optional[List[Dict]]:
        """获取村庄居民信息"""
        try:
            async with httpx.AsyncClient() as client:
                response = await client.get(f"{self.backend_base_url}/residents/village/{village_id}")
                if response.status_code == 200:
                    return response.json()
        except Exception as e:
            logger.error(f"获取村庄居民失败: {e}")
        return None
    
    async def _get_farmer_detail(self, farmer_id: int) -> Optional[Dict]:
        """获取农户详细信息"""
        try:
            async with httpx.AsyncClient() as client:
                response = await client.get(f"{self.backend_base_url}/farmers/{farmer_id}")
                if response.status_code == 200:
                    return response.json()
        except Exception as e:
            logger.error(f"获取农户详情失败: {e}")
        return None
    
    async def _get_farmer_statistics(self) -> Optional[Dict]:
        """获取农户统计信息"""
        try:
            async with httpx.AsyncClient() as client:
                response = await client.get(f"{self.backend_base_url}/farmers/statistics/overview")
                if response.status_code == 200:
                    return response.json()
        except Exception as e:
            logger.error(f"获取农户统计失败: {e}")
        return None
    
    async def _get_resident_detail(self, resident_id: int) -> Optional[Dict]:
        """获取居民详细信息"""
        try:
            async with httpx.AsyncClient() as client:
                response = await client.get(f"{self.backend_base_url}/residents/{resident_id}")
                if response.status_code == 200:
                    return response.json()
        except Exception as e:
            logger.error(f"获取居民详情失败: {e}")
        return None
    
    async def _get_resident_statistics(self) -> Optional[Dict]:
        """获取居民统计信息"""
        try:
            async with httpx.AsyncClient() as client:
                response = await client.get(f"{self.backend_base_url}/residents/statistics/overview")
                if response.status_code == 200:
                    return response.json()
        except Exception as e:
            logger.error(f"获取居民统计失败: {e}")
        return None
    
    async def _get_department_detail(self, department_id: int) -> Optional[Dict]:
        """获取部门详细信息"""
        try:
            async with httpx.AsyncClient() as client:
                response = await client.get(f"{self.backend_base_url}/departments/{department_id}")
                if response.status_code == 200:
                    return response.json()
        except Exception as e:
            logger.error(f"获取部门详情失败: {e}")
        return None
    
    async def _get_department_statistics(self) -> Optional[Dict]:
        """获取部门统计信息"""
        try:
            async with httpx.AsyncClient() as client:
                response = await client.get(f"{self.backend_base_url}/departments/statistics/overview")
                if response.status_code == 200:
                    return response.json()
        except Exception as e:
            logger.error(f"获取部门统计失败: {e}")
        return None
    
    async def _get_department_services(self, department_id: int) -> Optional[List[Dict]]:
        """获取部门服务"""
        try:
            # 这里应该根据部门类型返回相关服务
            # 暂时返回模拟数据
            return [
                {"service_name": "在线申请", "service_type": "online"},
                {"service_name": "进度查询", "service_type": "query"},
                {"service_name": "结果通知", "service_type": "notification"}
            ]
        except Exception as e:
            logger.error(f"获取部门服务失败: {e}")
        return None
    
    async def _get_overview_statistics(self) -> Optional[Dict]:
        """获取综合统计概览"""
        try:
            # 这里应该聚合多个统计接口的数据
            return {
                "total_villages": 8,
                "total_farmers": 1200,
                "total_residents": 8000,
                "total_departments": 10
            }
        except Exception as e:
            logger.error(f"获取综合统计失败: {e}")
        return None
    
    async def _get_trend_analysis(self, stat_type: str) -> Optional[Dict]:
        """获取趋势分析"""
        try:
            # 这里应该根据统计类型返回趋势分析
            return {
                "trend": "上升",
                "growth_rate": "5.2%",
                "period": "近一年"
            }
        except Exception as e:
            logger.error(f"获取趋势分析失败: {e}")
        return None
    
    async def _get_comparison_analysis(self, stat_type: str) -> Optional[Dict]:
        """获取对比分析"""
        try:
            # 这里应该返回对比分析数据
            return {
                "year_over_year": "增长3.5%",
                "month_over_month": "增长0.8%",
                "benchmark": "高于平均水平"
            }
        except Exception as e:
            logger.error(f"获取对比分析失败: {e}")
        return None
    
    async def _get_agricultural_advice(self, crop: str) -> Optional[Dict]:
        """获取农业建议"""
        try:
            # 这里应该根据作物类型返回专业建议
            return {
                "planting_time": "3-4月",
                "harvest_time": "9-10月",
                "fertilizer": "建议使用有机肥",
                "pest_control": "注意防治病虫害"
            }
        except Exception as e:
            logger.error(f"获取农业建议失败: {e}")
        return None
    
    async def _get_related_services_by_occupation(self, occupation: str) -> Optional[List[Dict]]:
        """根据职业获取相关服务"""
        try:
            # 这里应该根据职业类型返回相关服务
            occupation_services = {
                "FARMER": ["农业补贴申请", "农技培训", "农机购置补贴"],
                "WORKER": ["就业服务", "技能培训", "社保查询"],
                "TEACHER": ["教师资格认定", "继续教育", "职称评定"],
                "DOCTOR": ["医师资格认定", "继续教育", "医疗设备申请"]
            }
            return [{"service_name": service} for service in occupation_services.get(occupation, [])]
        except Exception as e:
            logger.error(f"获取相关服务失败: {e}")
        return None
    
    async def _generate_voice_response(self, response: Dict[str, Any]) -> Optional[bytes]:
        """生成语音回复"""
        try:
            if response["type"] == "text":
                return await self.voice_service.text_to_speech(response["content"])
            elif response["type"] == "village_query":
                # 将村庄查询结果转换为语音
                text = "村庄信息查询结果："
                if "village_detail" in response["data"]:
                    village = response["data"]["village_detail"]
                    text += f"{village.get('villageName', '')}，人口{village.get('population', 0)}人，"
                    text += f"户数{village.get('householdCount', 0)}户。"
                return await self.voice_service.text_to_speech(text)
            elif response["type"] == "farmer_query":
                # 将农户查询结果转换为语音
                text = "农户信息查询结果："
                if "farmer_detail" in response["data"]:
                    farmer = response["data"]["farmer_detail"]
                    text += f"{farmer.get('farmerName', '')}，"
                    text += f"主要种植{farmer.get('mainCrop', '')}。"
                return await self.voice_service.text_to_speech(text)
            elif response["type"] == "resident_query":
                # 将居民查询结果转换为语音
                text = "居民信息查询结果："
                if "resident_detail" in response["data"]:
                    resident = response["data"]["resident_detail"]
                    text += f"{resident.get('name', '')}，"
                    text += f"职业{resident.get('occupation', '')}。"
                return await self.voice_service.text_to_speech(text)
            elif response["type"] == "statistics_query":
                # 将统计查询结果转换为语音
                text = "统计数据查询结果："
                if "overview_statistics" in response["data"]:
                    stats = response["data"]["overview_statistics"]
                    text += f"共有{stats.get('totalVillages', 0)}个村庄，"
                    text += f"{stats.get('totalFarmers', 0)}户农户，"
                    text += f"{stats.get('totalResidents', 0)}名居民。"
                return await self.voice_service.text_to_speech(text)
            else:
                return None
                
        except Exception as e:
            logger.error(f"生成语音回复失败: {e}")
            return None
    
    # 保持原有的其他方法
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
            "backend_connection": "正常",
            "timestamp": datetime.now().isoformat()
        }
    
    # 保持原有的辅助方法
    async def _enrich_policy_data(self, policies: List[Dict]) -> List[Dict]:
        """丰富政策数据"""
        try:
            enriched_policies = []
            for policy in policies:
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
            enriched_data["service_status"] = await self._check_service_status(service_data.get("service_type"))
            enriched_data["appointment_available"] = await self._check_appointment_availability(service_data.get("service_type"))
            enriched_data["online_available"] = await self._check_online_availability(service_data.get("service_type"))
            return enriched_data
        except Exception as e:
            logger.error(f"丰富服务数据失败: {e}")
            return service_data
    
    async def _enrich_agricultural_data(self, agricultural_data: Dict) -> Dict:
        """丰富农业数据"""
        try:
            enriched_data = agricultural_data.copy()
            enriched_data["weather_info"] = await self._get_weather_info()
            enriched_data["market_prices"] = await self._get_market_prices(agricultural_data.get("topic"))
            enriched_data["expert_advice"] = await self._get_expert_advice(agricultural_data.get("topic"))
            return enriched_data
        except Exception as e:
            logger.error(f"丰富农业数据失败: {e}")
            return agricultural_data
    
    async def _get_policy_application_guide(self, policy: Dict) -> str:
        """获取政策申请指导"""
        return "请携带相关材料到指定部门办理"
    
    async def _get_related_services(self, policy: Dict) -> List[str]:
        """获取相关服务"""
        return ["在线申请", "进度查询", "结果通知"]
    
    async def _check_service_status(self, service_type: str) -> str:
        """检查服务状态"""
        return "正常"
    
    async def _check_appointment_availability(self, service_type: str) -> bool:
        """检查预约可用性"""
        return True
    
    async def _check_online_availability(self, service_type: str) -> bool:
        """检查在线办理可用性"""
        return True
    
    async def _get_weather_info(self) -> Dict[str, Any]:
        """获取天气信息"""
        return {
            "temperature": "15°C",
            "weather": "晴",
            "humidity": "60%",
            "wind": "微风"
        }
    
    async def _get_market_prices(self, topic: str) -> Dict[str, Any]:
        """获取市场价格信息"""
        return {
            "玉米": "2.5元/斤",
            "小麦": "3.2元/斤",
            "大豆": "4.8元/斤"
        }
    
    async def _get_expert_advice(self, topic: str) -> str:
        """获取专家建议"""
        return "建议咨询当地农技部门获取专业指导"


