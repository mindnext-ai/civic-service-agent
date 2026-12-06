"""
智能Agent服务
整合NLP处理和文档生成，提供智能对话和文档生成能力
"""
import asyncio
from typing import Dict, List, Any, Optional
from datetime import datetime
from loguru import logger

from app.core.nlp_service import NLPService
from app.core.document_service import DocumentService
from config.settings import settings


class AgentService:
    """智能Agent服务"""
    
    def __init__(self, model_manager):
        self.model_manager = model_manager
        self.nlp_service = None
        self.document_service = None
        
        # 对话历史记录
        self.conversation_history = {}
        
        # 用户偏好设置
        self.user_preferences = {}
        
        # 智能推荐缓存
        self.recommendation_cache = {}
    
    async def initialize(self):
        """初始化智能Agent服务"""
        try:
            logger.info("正在初始化智能Agent服务...")
            
            # 初始化NLP服务
            self.nlp_service = NLPService()
            await self.nlp_service.initialize()
            
            # 初始化文档生成服务
            self.document_service = DocumentService()
            
            logger.info("智能Agent服务初始化完成")
            
        except Exception as e:
            logger.error(f"智能Agent服务初始化失败: {e}")
            raise
    
    async def process_query(self, query: str, user_id: str = "default", context: Optional[Dict] = None) -> Dict[str, Any]:
        """处理用户查询"""
        try:
            logger.info(f"处理用户查询: {query}")
            
            # 1. 意图识别
            intent = await self.nlp_service.recognize_intent(query)
            
            # 2. 实体提取
            entities = await self.nlp_service.extract_entities(query)
            
            # 3. 根据意图处理
            response = await self._handle_intent(intent, query, entities, user_id, context)
            
            # 4. 添加智能建议
            suggestions = await self.nlp_service.get_smart_suggestions(query, intent)
            response["suggestions"] = suggestions
            
            # 5. 更新对话历史
            await self._update_conversation_history(user_id, query, response)
            
            # 6. 更新用户偏好
            await self._update_user_preferences(user_id, intent, entities)
            
            logger.info(f"查询处理完成，意图: {intent}")
            
            return response
            
        except Exception as e:
            logger.error(f"查询处理失败: {e}")
            return {
                "type": "error",
                "content": "抱歉，处理您的请求时出现了错误，请稍后重试。",
                "suggestions": ["重新提问", "查看帮助", "联系管理员"]
            }
    
    async def _handle_intent(self, intent: str, query: str, entities: Dict[str, Any], 
                           user_id: str, context: Optional[Dict]) -> Dict[str, Any]:
        """根据意图处理查询"""
        try:
            if intent == "GENERATE_REPORT":
                return await self._handle_report_generation(query, entities, user_id)
            elif intent == "QUERY_PERSONNEL":
                return await self._handle_personnel_query(query, entities, user_id)
            elif intent == "QUERY_POLICY":
                return await self._handle_policy_query(query, entities, user_id)
            elif intent == "STATISTICS":
                return await self._handle_statistics_query(query, entities, user_id)
            elif intent == "FILE_OPERATION":
                return await self._handle_file_operation(query, entities, user_id)
            else:
                return await self._handle_general_query(query, entities, user_id)
                
        except Exception as e:
            logger.error(f"意图处理失败: {e}")
            return {
                "type": "error",
                "content": f"处理{intent}请求时出现错误: {str(e)}"
            }
    
    async def _handle_report_generation(self, query: str, entities: Dict[str, Any], user_id: str) -> Dict[str, Any]:
        """处理报告生成请求"""
        try:
            # 生成报告内容
            report_content = await self.document_service.generate_smart_report(
                query, entities, self.nlp_service
            )
            
            # 生成报告元数据
            metadata = {
                "reportType": entities.get("REPORT_TYPE", "工作"),
                "timeFrame": entities.get("TIME_NORMALIZED", "月度"),
                "department": entities.get("DEPARTMENT_NORMALIZED", "全部"),
                "generatedAt": datetime.now().isoformat(),
                "userId": user_id,
                "version": "1.0"
            }
            
            # 生成报告标题
            title = f"{metadata['reportType']}{metadata['timeFrame']}工作报告"
            
            response = {
                "type": "report",
                "content": report_content,
                "title": title,
                "metadata": metadata,
                "formats": ["pdf", "word", "html", "excel"],
                "download_ready": True
            }
            
            return response
            
        except Exception as e:
            logger.error(f"报告生成失败: {e}")
            return {
                "type": "error",
                "content": "报告生成失败，请检查输入信息或稍后重试。"
            }
    
    async def _handle_personnel_query(self, query: str, entities: Dict[str, Any], user_id: str) -> Dict[str, Any]:
        """处理人员查询请求"""
        try:
            # 这里应该调用主系统的人员查询API
            # 暂时返回模拟数据
            personnel_data = await self._get_personnel_data(entities)
            
            if not personnel_data:
                return {
                    "type": "text",
                    "content": await self._generate_no_result_message(query, entities)
                }
            
            # 生成人员查询摘要
            summary = await self._generate_personnel_summary(personnel_data)
            
            response = {
                "type": "list",
                "content": personnel_data,
                "summary": summary,
                "export_formats": ["excel", "csv", "pdf"],
                "total_count": len(personnel_data)
            }
            
            return response
            
        except Exception as e:
            logger.error(f"人员查询失败: {e}")
            return {
                "type": "error",
                "content": "人员查询失败，请检查查询条件或稍后重试。"
            }
    
    async def _handle_policy_query(self, query: str, entities: Dict[str, Any], user_id: str) -> Dict[str, Any]:
        """处理政策查询请求"""
        try:
            # 生成政策信息
            policy_info = await self._generate_policy_info(query, entities)
            
            response = {
                "type": "policy",
                "content": policy_info,
                "download_formats": ["pdf", "word", "html"],
                "related_policies": await self._get_related_policies(policy_info)
            }
            
            return response
            
        except Exception as e:
            logger.error(f"政策查询失败: {e}")
            return {
                "type": "error",
                "content": "政策查询失败，请稍后重试。"
            }
    
    async def _handle_statistics_query(self, query: str, entities: Dict[str, Any], user_id: str) -> Dict[str, Any]:
        """处理统计查询请求"""
        try:
            # 生成统计数据
            statistics = await self._generate_statistics(query, entities)
            
            response = {
                "type": "statistics",
                "content": statistics,
                "chart_types": ["bar", "line", "pie", "table"],
                "export_formats": ["excel", "pdf", "html"]
            }
            
            return response
            
        except Exception as e:
            logger.error(f"统计查询失败: {e}")
            return {
                "type": "error",
                "content": "统计查询失败，请稍后重试。"
            }
    
    async def _handle_file_operation(self, query: str, entities: Dict[str, Any], user_id: str) -> Dict[str, Any]:
        """处理文件操作请求"""
        try:
            format_type = entities.get("FORMAT", "PDF")
            operation = await self._determine_file_operation(query)
            
            response = {
                "type": "file_operation",
                "operation": operation,
                "format": format_type,
                "content": "文件操作准备就绪",
                "supported_formats": ["pdf", "word", "excel", "html"]
            }
            
            return response
            
        except Exception as e:
            logger.error(f"文件操作失败: {e}")
            return {
                "type": "error",
                "content": "文件操作失败，请稍后重试。"
            }
    
    async def _handle_general_query(self, query: str, entities: Dict[str, Any], user_id: str) -> Dict[str, Any]:
        """处理一般查询"""
        try:
            # 生成帮助信息
            help_content = await self._generate_help_message(query)
            
            response = {
                "type": "text",
                "content": help_content,
                "suggested_actions": [
                    "生成工作报告",
                    "查询人员信息",
                    "查看政策文件",
                    "统计数据"
                ]
            }
            
            return response
            
        except Exception as e:
            logger.error(f"一般查询处理失败: {e}")
            return {
                "type": "error",
                "content": "查询处理失败，请稍后重试。"
            }
    
    async def _get_personnel_data(self, entities: Dict[str, Any]) -> List[Dict[str, Any]]:
        """获取人员数据（模拟数据）"""
        # 这里应该调用主系统的人员查询API
        # 暂时返回模拟数据
        all_personnel = [
            {
                "id": 1,
                "name": "张三",
                "department": "便民服务中心",
                "position": "主任",
                "level": "科级",
                "status": "在职",
                "phone": "13800138001",
                "email": "zhangsan@example.com"
            },
            {
                "id": 2,
                "name": "李四",
                "department": "便民服务中心",
                "position": "副主任",
                "level": "科级",
                "status": "在职",
                "phone": "13800138002",
                "email": "lisi@example.com"
            },
            {
                "id": 3,
                "name": "王五",
                "department": "党群服务中心",
                "position": "主任",
                "level": "科级",
                "status": "在职",
                "phone": "13800138003",
                "email": "wangwu@example.com"
            }
        ]
        
        # 根据实体过滤数据
        filtered_data = all_personnel
        
        if "DEPARTMENT_NORMALIZED" in entities:
            dept = entities["DEPARTMENT_NORMALIZED"]
            filtered_data = [p for p in filtered_data if p["department"] == dept]
        
        if "LEVEL" in entities:
            level = entities["LEVEL"]
            filtered_data = [p for p in filtered_data if p["level"] == level]
        
        if "STATUS" in entities:
            status = entities["STATUS"]
            filtered_data = [p for p in filtered_data if p["status"] == status]
        
        return filtered_data
    
    async def _generate_no_result_message(self, query: str, entities: Dict[str, Any]) -> str:
        """生成无结果消息"""
        message = "未找到符合条件的信息。\n\n"
        
        if "DEPARTMENT_NORMALIZED" in entities:
            message += f"您查询的部门：{entities['DEPARTMENT_NORMALIZED']}\n"
        
        if "LEVEL" in entities:
            message += f"您查询的职级：{entities['LEVEL']}\n"
        
        if "STATUS" in entities:
            message += f"您查询的状态：{entities['STATUS']}\n"
        
        message += "\n建议：\n"
        message += "1. 检查查询条件是否正确\n"
        message += "2. 尝试使用更宽泛的查询条件\n"
        message += "3. 联系管理员确认数据完整性\n"
        
        return message
    
    async def _generate_personnel_summary(self, personnel_data: List[Dict[str, Any]]) -> Dict[str, Any]:
        """生成人员查询摘要"""
        summary = {
            "total_count": len(personnel_data),
            "department_stats": {},
            "level_stats": {},
            "status_stats": {}
        }
        
        # 按部门统计
        for person in personnel_data:
            dept = person.get("department", "未知部门")
            summary["department_stats"][dept] = summary["department_stats"].get(dept, 0) + 1
        
        # 按职级统计
        for person in personnel_data:
            level = person.get("level", "未知职级")
            summary["level_stats"][level] = summary["level_stats"].get(level, 0) + 1
        
        # 按状态统计
        for person in personnel_data:
            status = person.get("status", "未知状态")
            summary["status_stats"][status] = summary["status_stats"].get(status, 0) + 1
        
        return summary
    
    async def _generate_policy_info(self, query: str, entities: Dict[str, Any]) -> Dict[str, Any]:
        """生成政策信息"""
        # 根据查询内容生成相应的政策信息
        if "优化" in query or "改革" in query:
            policy = {
                "title": "关于进一步优化政务服务的实施意见",
                "number": "镇政发〔2024〕1号",
                "date": "2024-01-15",
                "department": "镇政府办公室",
                "content": await self._get_optimization_policy_content()
            }
        elif "党建" in query or "党员" in query:
            policy = {
                "title": "关于加强基层党建工作的指导意见",
                "number": "镇党发〔2024〕2号",
                "date": "2024-01-20",
                "department": "镇党委办公室",
                "content": await self._get_party_building_policy_content()
            }
        elif "民生" in query or "服务" in query:
            policy = {
                "title": "关于提升民生服务质量的实施方案",
                "number": "镇政发〔2024〕3号",
                "date": "2024-01-25",
                "department": "镇政府办公室",
                "content": await self._get_people_livelihood_policy_content()
            }
        else:
            policy = {
                "title": "关于进一步规范政务管理的通知",
                "number": "镇政发〔2024〕4号",
                "date": "2024-01-30",
                "department": "镇政府办公室",
                "content": await self._get_general_policy_content()
            }
        
        return policy
    
    async def _generate_statistics(self, query: str, entities: Dict[str, Any]) -> Dict[str, Any]:
        """生成统计数据"""
        if "人口" in query or "人员" in query:
            statistics = {
                "总人口": 15000,
                "男性人口": 7800,
                "女性人口": 7200,
                "0-18岁": 2500,
                "19-35岁": 4500,
                "36-60岁": 5500,
                "60岁以上": 2500
            }
        elif "经济" in query or "GDP" in query:
            statistics = {
                "GDP": "2.5亿元",
                "GDP增长率": "8.5%",
                "人均收入": "35000元",
                "失业率": "3.2%",
                "农业占比": "35%",
                "工业占比": "40%",
                "服务业占比": "25%"
            }
        elif "服务" in query or "便民" in query:
            statistics = {
                "总服务事项": 1250,
                "已完成事项": 1180,
                "待处理事项": 70,
                "便民服务": 450,
                "政务服务": 320,
                "社会服务": 280,
                "其他服务": 200
            }
        else:
            statistics = {
                "总部门数": 6,
                "总人员数": 25,
                "总服务数": 1250,
                "满意度": "95.5%",
                "效率": "94.2%"
            }
        
        return statistics
    
    async def _determine_file_operation(self, query: str) -> str:
        """确定文件操作类型"""
        if "下载" in query:
            return "download"
        elif "导出" in query:
            return "export"
        elif "打印" in query:
            return "print"
        elif "保存" in query:
            return "save"
        else:
            return "download"
    
    async def _generate_help_message(self, query: str) -> str:
        """生成帮助消息"""
        return """
您好！我是智慧政务助手，我可以帮您：

1. 📊 生成各类政务工作报表
   - "生成本月党建工作报告"
   - "生成便民服务季度总结"

2. 👥 查询干部职工信息
   - "查询便民服务中心在职人员"
   - "查看科级干部名单"

3. 📈 统计各类数据
   - "统计人口数据"
   - "分析经济指标"

4. 📋 查看政策文件
   - "查看最新政策文件"
   - "查询相关制度规定"

请告诉我您需要什么帮助？
"""
    
    async def _get_related_policies(self, policy_info: Dict[str, Any]) -> List[Dict[str, Any]]:
        """获取相关政策"""
        # 这里应该从政策库中查找相关政策
        # 暂时返回模拟数据
        return [
            {
                "title": "相关政策1",
                "number": "镇政发〔2024〕5号",
                "date": "2024-02-01"
            },
            {
                "title": "相关政策2",
                "number": "镇政发〔2024〕6号",
                "date": "2024-02-15"
            }
        ]
    
    async def _update_conversation_history(self, user_id: str, query: str, response: Dict[str, Any]):
        """更新对话历史"""
        if user_id not in self.conversation_history:
            self.conversation_history[user_id] = []
        
        self.conversation_history[user_id].append({
            "timestamp": datetime.now().isoformat(),
            "query": query,
            "response": response
        })
        
        # 保持最近10条对话记录
        if len(self.conversation_history[user_id]) > 10:
            self.conversation_history[user_id] = self.conversation_history[user_id][-10:]
    
    async def _update_user_preferences(self, user_id: str, intent: str, entities: Dict[str, Any]):
        """更新用户偏好"""
        if user_id not in self.user_preferences:
            self.user_preferences[user_id] = {
                "frequent_intents": {},
                "preferred_departments": {},
                "preferred_formats": {}
            }
        
        # 更新意图偏好
        self.user_preferences[user_id]["frequent_intents"][intent] = \
            self.user_preferences[user_id]["frequent_intents"].get(intent, 0) + 1
        
        # 更新部门偏好
        if "DEPARTMENT_NORMALIZED" in entities:
            dept = entities["DEPARTMENT_NORMALIZED"]
            self.user_preferences[user_id]["preferred_departments"][dept] = \
                self.user_preferences[user_id]["preferred_departments"].get(dept, 0) + 1
        
        # 更新格式偏好
        if "FORMAT" in entities:
            format_type = entities["FORMAT"]
            self.user_preferences[user_id]["preferred_formats"][format_type] = \
                self.user_preferences[user_id]["preferred_formats"].get(format_type, 0) + 1
    
    async def get_user_preferences(self, user_id: str) -> Dict[str, Any]:
        """获取用户偏好"""
        return self.user_preferences.get(user_id, {})
    
    async def get_conversation_history(self, user_id: str) -> List[Dict[str, Any]]:
        """获取对话历史"""
        return self.conversation_history.get(user_id, [])
    
    async def cleanup(self):
        """清理资源"""
        try:
            if self.nlp_service:
                await self.nlp_service.cleanup()
            
            if self.document_service:
                await self.document_service.cleanup()
            
            # 清理缓存
            self.conversation_history.clear()
            self.user_preferences.clear()
            self.recommendation_cache.clear()
            
            logger.info("智能Agent服务资源清理完成")
            
        except Exception as e:
            logger.error(f"智能Agent服务资源清理失败: {e}")
    
    # 政策内容生成方法
    async def _get_optimization_policy_content(self) -> str:
        return """
为深入贯彻落实党中央、国务院关于深化"放管服"改革的决策部署，进一步优化政务服务，提高行政效能，更好服务群众和企业，结合我镇实际，制定本实施意见。

一、总体要求
（一）指导思想
以习近平新时代中国特色社会主义思想为指导，全面贯彻党的二十大精神，深入落实"放管服"改革要求，持续优化政务服务，提升群众获得感。

（二）基本原则
1. 坚持便民利民
2. 坚持改革创新
3. 坚持统筹协调
4. 坚持依法依规

二、主要任务
（一）优化政务服务流程
1. 推进政务服务标准化
2. 深化"一窗受理"改革
3. 推广"最多跑一次"改革

（二）提升服务效能
1. 加强信息化建设
2. 完善服务设施
3. 提升人员素质

三、保障措施
（一）加强组织领导
（二）强化监督考核
（三）注重宣传引导
"""
    
    async def _get_party_building_policy_content(self) -> str:
        return """
为深入贯彻落实新时代党的建设总要求，进一步加强基层党建工作，提升基层党组织组织力，结合我镇实际，制定本指导意见。

一、总体要求
（一）指导思想
以习近平新时代中国特色社会主义思想为指导，全面贯彻党的二十大精神，坚持和加强党的全面领导，以提升组织力为重点，突出政治功能。

（二）工作目标
1. 提升基层党组织战斗力
2. 增强党员队伍活力
3. 完善党建工作机制

二、主要任务
（一）加强政治建设
1. 强化理论武装
2. 严肃党内政治生活
3. 严明政治纪律

（二）加强组织建设
1. 优化组织设置
2. 选优配强班子
3. 规范组织生活

三、保障措施
（一）落实主体责任
（二）加强队伍建设
（三）完善制度机制
"""
    
    async def _get_people_livelihood_policy_content(self) -> str:
        return """
为深入贯彻落实以人民为中心的发展思想，进一步提升民生服务质量，增强人民群众获得感、幸福感、安全感，结合我镇实际，制定本实施方案。

一、总体要求
（一）指导思想
以习近平新时代中国特色社会主义思想为指导，全面贯彻党的二十大精神，坚持以人民为中心的发展思想，把保障和改善民生作为根本出发点和落脚点。

（二）工作目标
1. 提升民生服务水平
2. 完善民生保障体系
3. 增强群众满意度

二、主要任务
（一）完善基本公共服务
1. 优化教育资源配置
2. 提升医疗卫生服务
3. 完善社会保障体系

（二）改善民生基础设施
1. 加强基础设施建设
2. 改善人居环境
3. 提升公共服务设施

三、保障措施
（一）加强组织领导
（二）加大投入力度
（三）强化监督考核
"""
    
    async def _get_general_policy_content(self) -> str:
        return """
为进一步规范政务管理，提升行政效能，确保各项工作规范有序开展，结合我镇实际，现就有关事项通知如下：

一、总体要求
（一）指导思想
以习近平新时代中国特色社会主义思想为指导，全面贯彻党的二十大精神，坚持依法行政，规范政务管理，提升服务效能。

（二）基本原则
1. 坚持依法依规
2. 坚持公开透明
3. 坚持便民利民
4. 坚持高效务实

二、主要任务
（一）规范工作流程
1. 完善工作制度
2. 优化办事流程
3. 提高工作效率

（二）加强监督管理
1. 建立监督机制
2. 完善考核体系
3. 强化责任追究

三、保障措施
（一）加强组织领导
（二）完善制度机制
（三）强化队伍建设
"""
