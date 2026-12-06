"""
增强的NLP服务模块
提供更强大的自然语言处理能力，包括政策解析、多轮对话、语音识别等
"""

import asyncio
import json
import logging
from typing import Dict, List, Any, Optional, Tuple
from datetime import datetime
import jieba
import jieba.posseg as pseg
from transformers import AutoTokenizer, AutoModel, pipeline
import torch
import numpy as np
from sklearn.metrics.pairwise import cosine_similarity
import re

logger = logging.getLogger(__name__)

class EnhancedNLPService:
    """增强的NLP服务类"""
    
    def __init__(self):
        self.tokenizer = None
        self.model = None
        self.classifier = None
        self.qa_pipeline = None
        self.conversation_memory = {}
        self.policy_knowledge_base = {}
        self.intent_patterns = {}
        self.entity_patterns = {}
        self._initialize_models()
    
    def _initialize_models(self):
        """初始化NLP模型"""
        try:
            # 加载中文BERT模型
            model_name = "bert-base-chinese"
            self.tokenizer = AutoTokenizer.from_pretrained(model_name)
            self.model = AutoModel.from_pretrained(model_name)
            
            # 初始化分类器
            self.classifier = pipeline(
                "text-classification",
                model="bert-base-chinese",
                tokenizer=self.tokenizer
            )
            
            # 初始化问答管道
            self.qa_pipeline = pipeline(
                "question-answering",
                model="bert-base-chinese",
                tokenizer=self.tokenizer
            )
            
            # 初始化jieba分词
            jieba.initialize()
            
            # 加载自定义词典
            self._load_custom_dictionary()
            
            # 初始化意图和实体识别模式
            self._initialize_patterns()
            
            logger.info("NLP模型初始化完成")
            
        except Exception as e:
            logger.error(f"NLP模型初始化失败: {e}")
            raise
    
    def _load_custom_dictionary(self):
        """加载自定义词典"""
        # 政务领域专业词汇
        custom_words = [
            "智政云枢", "下曲镇", "文水县", "吕梁市",
            "农业生产", "农村治理", "农民生活",
            "医保服务", "社保服务", "普惠金融", "教育培训",
            "政策文件", "申请条件", "办理流程",
            "农田管理", "种植计划", "农机调度",
            "党务公开", "村务公开", "数据共享"
        ]
        
        for word in custom_words:
            jieba.add_word(word)
    
    def _initialize_patterns(self):
        """初始化意图和实体识别模式"""
        # 意图识别模式
        self.intent_patterns = {
            "policy_query": [
                r".*政策.*", r".*规定.*", r".*办法.*", r".*通知.*",
                r".*申请.*条件.*", r".*办理.*流程.*", r".*补贴.*"
            ],
            "service_application": [
                r".*申请.*", r".*办理.*", r".*报名.*", r".*提交.*",
                r".*医保.*", r".*社保.*", r".*贷款.*", r".*培训.*"
            ],
            "information_query": [
                r".*查询.*", r".*了解.*", r".*知道.*", r".*什么.*",
                r".*如何.*", r".*怎么.*", r".*哪里.*"
            ],
            "complaint_suggestion": [
                r".*投诉.*", r".*建议.*", r".*意见.*", r".*问题.*",
                r".*不满.*", r".*改进.*"
            ],
            "agricultural_consultation": [
                r".*种植.*", r".*养殖.*", r".*农机.*", r".*农田.*",
                r".*作物.*", r".*病虫害.*", r".*施肥.*", r".*灌溉.*"
            ]
        }
        
        # 实体识别模式
        self.entity_patterns = {
            "person_name": r"[\u4e00-\u9fa5]{2,4}",
            "phone_number": r"1[3-9]\d{9}",
            "id_card": r"\d{17}[\dXx]",
            "address": r"[\u4e00-\u9fa5]+[市县区乡镇村]+",
            "amount": r"\d+(\.\d+)?[万元]?",
            "date": r"\d{4}[-年]\d{1,2}[-月]\d{1,2}[日]?",
            "policy_number": r"[A-Za-z0-9\u4e00-\u9fa5]+[〔\[]\d{4}[〕\]]\d+号"
        }
    
    async def process_query(self, query: str, user_id: str, context: Dict = None) -> Dict[str, Any]:
        """
        处理用户查询的主要方法
        
        Args:
            query: 用户查询文本
            user_id: 用户ID
            context: 上下文信息
            
        Returns:
            处理结果字典
        """
        try:
            # 1. 文本预处理
            processed_query = self._preprocess_text(query)
            
            # 2. 意图识别
            intent = await self._recognize_intent(processed_query)
            
            # 3. 实体提取
            entities = await self._extract_entities(processed_query)
            
            # 4. 上下文理解
            conversation_context = self._get_conversation_context(user_id)
            
            # 5. 根据意图处理查询
            response = await self._handle_intent(intent, processed_query, entities, user_id, context)
            
            # 6. 更新对话记忆
            self._update_conversation_memory(user_id, query, response)
            
            return {
                "intent": intent,
                "entities": entities,
                "response": response,
                "confidence": response.get("confidence", 0.8),
                "timestamp": datetime.now().isoformat()
            }
            
        except Exception as e:
            logger.error(f"处理查询失败: {e}")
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
    
    def _preprocess_text(self, text: str) -> str:
        """文本预处理"""
        # 去除多余空格
        text = re.sub(r'\s+', ' ', text.strip())
        
        # 统一标点符号
        text = text.replace('？', '?').replace('！', '!').replace('，', ',').replace('。', '.')
        
        return text
    
    async def _recognize_intent(self, query: str) -> str:
        """意图识别"""
        try:
            # 使用规则匹配
            for intent, patterns in self.intent_patterns.items():
                for pattern in patterns:
                    if re.search(pattern, query, re.IGNORECASE):
                        return intent
            
            # 使用BERT分类器
            if self.classifier:
                result = self.classifier(query)
                if result and len(result) > 0:
                    return result[0]['label']
            
            return "general_query"
            
        except Exception as e:
            logger.error(f"意图识别失败: {e}")
            return "general_query"
    
    async def _extract_entities(self, query: str) -> Dict[str, List[str]]:
        """实体提取"""
        entities = {}
        
        try:
            for entity_type, pattern in self.entity_patterns.items():
                matches = re.findall(pattern, query)
                if matches:
                    entities[entity_type] = matches
            
            # 使用jieba进行词性标注
            words = pseg.cut(query)
            for word, flag in words:
                if flag in ['nr', 'nrf']:  # 人名
                    if 'person_name' not in entities:
                        entities['person_name'] = []
                    entities['person_name'].append(word)
                elif flag in ['ns']:  # 地名
                    if 'location' not in entities:
                        entities['location'] = []
                    entities['location'].append(word)
                elif flag in ['nt']:  # 机构名
                    if 'organization' not in entities:
                        entities['organization'] = []
                    entities['organization'].append(word)
            
            return entities
            
        except Exception as e:
            logger.error(f"实体提取失败: {e}")
            return {}
    
    def _get_conversation_context(self, user_id: str) -> Dict:
        """获取对话上下文"""
        return self.conversation_memory.get(user_id, {
            "recent_queries": [],
            "current_topic": None,
            "user_preferences": {}
        })
    
    async def _handle_intent(self, intent: str, query: str, entities: Dict, user_id: str, context: Dict) -> Dict[str, Any]:
        """根据意图处理查询"""
        try:
            if intent == "policy_query":
                return await self._handle_policy_query(query, entities, context)
            elif intent == "service_application":
                return await self._handle_service_application(query, entities, context)
            elif intent == "information_query":
                return await self._handle_information_query(query, entities, context)
            elif intent == "complaint_suggestion":
                return await self._handle_complaint_suggestion(query, entities, context)
            elif intent == "agricultural_consultation":
                return await self._handle_agricultural_consultation(query, entities, context)
            else:
                return await self._handle_general_query(query, entities, context)
                
        except Exception as e:
            logger.error(f"处理意图失败: {e}")
            return {
                "type": "error",
                "content": "抱歉，处理您的请求时出现了错误。",
                "confidence": 0.0
            }
    
    async def _handle_policy_query(self, query: str, entities: Dict, context: Dict) -> Dict[str, Any]:
        """处理政策查询"""
        # 这里可以集成政策知识库
        policy_keywords = self._extract_policy_keywords(query)
        
        # 模拟政策查询结果
        policies = await self._search_policies(policy_keywords)
        
        if policies:
            return {
                "type": "policy_list",
                "content": "找到以下相关政策：",
                "data": policies,
                "confidence": 0.9
            }
        else:
            return {
                "type": "text",
                "content": "抱歉，没有找到相关的政策信息。您可以尝试使用更具体的关键词，或者联系相关部门咨询。",
                "confidence": 0.7
            }
    
    async def _handle_service_application(self, query: str, entities: Dict, context: Dict) -> Dict[str, Any]:
        """处理服务申请"""
        service_type = self._identify_service_type(query)
        
        return {
            "type": "service_application",
            "content": f"您想申请{service_type}服务，我来为您提供详细的申请指导。",
            "data": {
                "service_type": service_type,
                "application_guide": await self._get_application_guide(service_type),
                "required_documents": await self._get_required_documents(service_type)
            },
            "confidence": 0.8
        }
    
    async def _handle_information_query(self, query: str, entities: Dict, context: Dict) -> Dict[str, Any]:
        """处理信息查询"""
        # 使用问答模型回答问题
        if self.qa_pipeline:
            try:
                # 这里需要准备知识库文档
                context_doc = "智政云枢是基层智慧政务平台，提供农业生产、农村治理、农民生活等服务。"
                result = self.qa_pipeline(question=query, context=context_doc)
                
                if result['score'] > 0.5:
                    return {
                        "type": "text",
                        "content": result['answer'],
                        "confidence": result['score']
                    }
            except Exception as e:
                logger.error(f"问答模型处理失败: {e}")
        
        return {
            "type": "text",
            "content": "我理解您的问题，但需要更多信息才能给出准确的回答。您可以提供更具体的问题描述。",
            "confidence": 0.6
        }
    
    async def _handle_complaint_suggestion(self, query: str, entities: Dict, context: Dict) -> Dict[str, Any]:
        """处理投诉建议"""
        return {
            "type": "complaint_suggestion",
            "content": "感谢您的反馈，我们会认真处理您的投诉建议。",
            "data": {
                "feedback_type": "complaint" if "投诉" in query else "suggestion",
                "processing_guide": "您的反馈已记录，我们会在3个工作日内回复处理结果。"
            },
            "confidence": 0.9
        }
    
    async def _handle_agricultural_consultation(self, query: str, entities: Dict, context: Dict) -> Dict[str, Any]:
        """处理农业咨询"""
        # 分析农业相关问题
        agricultural_topic = self._identify_agricultural_topic(query)
        
        return {
            "type": "agricultural_consultation",
            "content": f"关于{agricultural_topic}的问题，我来为您提供专业建议。",
            "data": {
                "topic": agricultural_topic,
                "recommendations": await self._get_agricultural_recommendations(agricultural_topic, query)
            },
            "confidence": 0.8
        }
    
    async def _handle_general_query(self, query: str, entities: Dict, context: Dict) -> Dict[str, Any]:
        """处理一般查询"""
        return {
            "type": "text",
            "content": "我是智政云枢智能助手，可以帮您查询政策、申请服务、解答问题。请告诉我您需要什么帮助？",
            "confidence": 0.7
        }
    
    def _extract_policy_keywords(self, query: str) -> List[str]:
        """提取政策关键词"""
        keywords = []
        
        # 使用jieba提取关键词
        words = jieba.cut(query)
        for word in words:
            if len(word) > 1 and word not in ['的', '了', '是', '在', '有', '和', '与', '或']:
                keywords.append(word)
        
        return keywords
    
    async def _search_policies(self, keywords: List[str]) -> List[Dict]:
        """搜索政策（模拟）"""
        # 这里应该连接实际的政策数据库
        return [
            {
                "title": "关于支持农业发展的若干政策措施",
                "summary": "支持农业发展的政策措施",
                "issuing_authority": "文水县人民政府",
                "effective_date": "2024-01-01"
            }
        ]
    
    def _identify_service_type(self, query: str) -> str:
        """识别服务类型"""
        if any(word in query for word in ['医保', '医疗']):
            return '医保服务'
        elif any(word in query for word in ['社保', '养老']):
            return '社保服务'
        elif any(word in query for word in ['贷款', '金融']):
            return '普惠金融'
        elif any(word in query for word in ['培训', '教育']):
            return '教育培训'
        else:
            return '政务服务'
    
    async def _get_application_guide(self, service_type: str) -> str:
        """获取申请指导"""
        guides = {
            '医保服务': '1. 准备身份证、户口本等材料；2. 填写申请表；3. 提交材料审核；4. 等待审核结果',
            '社保服务': '1. 准备相关证件；2. 选择缴费档次；3. 完成缴费；4. 建立个人账户',
            '普惠金融': '1. 选择金融产品；2. 准备申请材料；3. 提交申请；4. 等待审批',
            '教育培训': '1. 浏览培训课程；2. 选择合适课程；3. 在线报名；4. 参加培训'
        }
        return guides.get(service_type, '请咨询相关部门获取详细指导')
    
    async def _get_required_documents(self, service_type: str) -> List[str]:
        """获取所需材料"""
        documents = {
            '医保服务': ['身份证', '户口本', '照片'],
            '社保服务': ['身份证', '户口本', '照片'],
            '普惠金融': ['身份证', '收入证明', '担保材料'],
            '教育培训': ['身份证', '学历证明']
        }
        return documents.get(service_type, ['身份证'])
    
    def _identify_agricultural_topic(self, query: str) -> str:
        """识别农业主题"""
        if any(word in query for word in ['种植', '作物', '种子']):
            return '种植技术'
        elif any(word in query for word in ['养殖', '畜牧', '家禽']):
            return '养殖技术'
        elif any(word in query for word in ['农机', '机械', '设备']):
            return '农机使用'
        elif any(word in query for word in ['病虫害', '防治', '农药']):
            return '病虫害防治'
        else:
            return '农业生产'
    
    async def _get_agricultural_recommendations(self, topic: str, query: str) -> List[str]:
        """获取农业建议"""
        recommendations = {
            '种植技术': [
                '选择适合当地气候的作物品种',
                '合理施肥，注意氮磷钾比例',
                '适时播种，注意播种深度'
            ],
            '养殖技术': [
                '选择健康的种苗',
                '保持适宜的饲养环境',
                '定期防疫，注意疾病预防'
            ],
            '农机使用': [
                '定期保养农机设备',
                '按照操作规程使用',
                '注意安全防护'
            ],
            '病虫害防治': [
                '预防为主，综合防治',
                '选择低毒高效农药',
                '注意用药安全间隔期'
            ]
        }
        return recommendations.get(topic, ['建议咨询当地农技部门获取专业指导'])
    
    def _update_conversation_memory(self, user_id: str, query: str, response: Dict):
        """更新对话记忆"""
        if user_id not in self.conversation_memory:
            self.conversation_memory[user_id] = {
                "recent_queries": [],
                "current_topic": None,
                "user_preferences": {}
            }
        
        # 保存最近的查询
        self.conversation_memory[user_id]["recent_queries"].append({
            "query": query,
            "response": response,
            "timestamp": datetime.now().isoformat()
        })
        
        # 只保留最近10条记录
        if len(self.conversation_memory[user_id]["recent_queries"]) > 10:
            self.conversation_memory[user_id]["recent_queries"] = \
                self.conversation_memory[user_id]["recent_queries"][-10:]
    
    async def get_conversation_history(self, user_id: str) -> List[Dict]:
        """获取对话历史"""
        return self.conversation_memory.get(user_id, {}).get("recent_queries", [])
    
    async def clear_conversation_history(self, user_id: str):
        """清除对话历史"""
        if user_id in self.conversation_memory:
            self.conversation_memory[user_id]["recent_queries"] = []
    
    async def get_similar_questions(self, query: str, limit: int = 5) -> List[str]:
        """获取相似问题"""
        try:
            # 使用BERT计算语义相似度
            if self.model and self.tokenizer:
                query_embedding = self._get_text_embedding(query)
                
                # 这里应该从数据库中获取历史问题
                # 为了演示，使用模拟数据
                historical_questions = [
                    "如何申请医保？",
                    "社保缴费怎么办理？",
                    "农业补贴政策有哪些？",
                    "农机购买有补贴吗？",
                    "培训课程怎么报名？"
                ]
                
                similarities = []
                for question in historical_questions:
                    question_embedding = self._get_text_embedding(question)
                    similarity = cosine_similarity([query_embedding], [question_embedding])[0][0]
                    similarities.append((question, similarity))
                
                # 按相似度排序
                similarities.sort(key=lambda x: x[1], reverse=True)
                
                return [q[0] for q in similarities[:limit]]
            
            return []
            
        except Exception as e:
            logger.error(f"获取相似问题失败: {e}")
            return []
    
    def _get_text_embedding(self, text: str) -> np.ndarray:
        """获取文本嵌入向量"""
        try:
            inputs = self.tokenizer(text, return_tensors="pt", padding=True, truncation=True, max_length=512)
            with torch.no_grad():
                outputs = self.model(**inputs)
                # 使用[CLS]标记的嵌入
                embedding = outputs.last_hidden_state[:, 0, :].numpy()
                return embedding[0]
        except Exception as e:
            logger.error(f"获取文本嵌入失败: {e}")
            return np.zeros(768)  # BERT-base的隐藏层维度
