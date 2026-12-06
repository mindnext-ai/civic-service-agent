"""
自然语言处理服务
基于深度学习的NLP处理能力
"""
import re
import jieba
import torch
import numpy as np
from typing import Dict, List, Tuple, Optional, Any
from transformers import (
    AutoTokenizer, AutoModel, AutoModelForSequenceClassification,
    AutoModelForTokenClassification, pipeline
)
from loguru import logger

from config.settings import settings, model_config


class NLPService:
    """自然语言处理服务"""
    
    def __init__(self):
        self.device = self._get_device()
        self.models = {}
        self.tokenizers = {}
        self.pipelines = {}
        
        # 意图标签映射
        self.intent_labels = {
            0: "GENERATE_REPORT",      # 生成报告
            1: "QUERY_PERSONNEL",      # 查询人员
            2: "QUERY_POLICY",         # 查询政策
            3: "STATISTICS",           # 数据统计
            4: "FILE_OPERATION",       # 文件操作
            5: "GENERAL_QUERY"         # 一般查询
        }
        
        # 实体标签映射
        self.entity_labels = {
            0: "O",                    # 非实体
            1: "B-DEPARTMENT",         # 部门开始
            2: "I-DEPARTMENT",         # 部门内部
            3: "B-POSITION",           # 职务开始
            4: "I-POSITION",           # 职务内部
            5: "B-LEVEL",              # 职级开始
            6: "I-LEVEL",              # 职级内部
            7: "B-TIME",               # 时间开始
            8: "I-TIME"                # 时间内部
        }
        
        # 部门名称映射
        self.department_mapping = {
            "便民服务中心": ["便民", "服务中心", "便民服务"],
            "党群服务中心": ["党群", "党建", "党群服务"],
            "退役军人服务站": ["退役军人", "退伍军人", "军人服务"],
            "社会事务办公室": ["社会事务", "社会", "事务办"],
            "行政执法办公室": ["行政执法", "执法", "执法办"],
            "经济发展办公室": ["经济发展", "经济", "经发办"]
        }
        
        # 职级映射
        self.level_mapping = {
            "科级": ["科级", "科长", "副科长"],
            "处级": ["处级", "处长", "副处长"],
            "厅级": ["厅级", "厅长", "副厅长"],
            "部级": ["部级", "部长", "副部长"]
        }
        
        # 状态映射
        self.status_mapping = {
            "在职": ["在职", "工作", "上班"],
            "退休": ["退休", "离休"],
            "离职": ["离职", "辞职", "调离"]
        }
        
        # 时间表达式映射
        self.time_mapping = {
            "月度": ["月", "本月", "这个月", "月度"],
            "季度": ["季", "本季度", "这个季度", "季度"],
            "年度": ["年", "本年", "今年", "年度"],
            "周": ["周", "本周", "这周", "周度"]
        }
        
        # 报告类型映射
        self.report_type_mapping = {
            "党建": ["党建", "党务", "党组织"],
            "民生": ["民生", "民生工作", "民生服务"],
            "经济": ["经济", "经济发展", "经济工作"],
            "便民": ["便民", "便民服务", "政务服务"],
            "工作": ["工作", "工作总结", "工作报告"]
        }
        
        # 文件格式映射
        self.format_mapping = {
            "PDF": ["pdf", "PDF"],
            "Word": ["word", "doc", "docx", "Word", "DOC", "DOCX"],
            "Excel": ["excel", "xls", "xlsx", "Excel", "XLS", "XLSX"],
            "HTML": ["html", "htm", "HTML", "HTM"]
        }
    
    def _get_device(self) -> str:
        """获取计算设备"""
        if settings.device == "auto":
            if torch.cuda.is_available():
                return "cuda"
            elif torch.backends.mps.is_available():
                return "mps"
            else:
                return "cpu"
        return settings.device
    
    async def initialize(self):
        """初始化NLP服务"""
        try:
            logger.info("正在初始化NLP服务...")
            
            # 加载意图识别模型
            await self._load_intent_model()
            
            # 加载实体识别模型
            await self._load_ner_model()
            
            # 加载文本生成模型
            await self._load_generation_model()
            
            # 加载相似度计算模型
            await self._load_similarity_model()
            
            # 初始化jieba分词
            jieba.initialize()
            
            logger.info("NLP服务初始化完成")
            
        except Exception as e:
            logger.error(f"NLP服务初始化失败: {e}")
            raise
    
    async def _load_intent_model(self):
        """加载意图识别模型"""
        try:
            model_name = model_config.intent_model_config["model_name"]
            logger.info(f"正在加载意图识别模型: {model_name}")
            
            self.tokenizers["intent"] = AutoTokenizer.from_pretrained(
                model_name, cache_dir=settings.model_cache_dir
            )
            
            self.models["intent"] = AutoModelForSequenceClassification.from_pretrained(
                model_name, 
                num_labels=model_config.intent_model_config["num_labels"],
                cache_dir=settings.model_cache_dir
            ).to(self.device)
            
            self.models["intent"].eval()
            logger.info("意图识别模型加载完成")
            
        except Exception as e:
            logger.error(f"意图识别模型加载失败: {e}")
            raise
    
    async def _load_ner_model(self):
        """加载实体识别模型"""
        try:
            model_name = model_config.ner_model_config["model_name"]
            logger.info(f"正在加载实体识别模型: {model_name}")
            
            self.tokenizers["ner"] = AutoTokenizer.from_pretrained(
                model_name, cache_dir=settings.model_cache_dir
            )
            
            self.models["ner"] = AutoModelForTokenClassification.from_pretrained(
                model_name,
                num_labels=model_config.ner_model_config["num_labels"],
                cache_dir=settings.model_cache_dir
            ).to(self.device)
            
            self.models["ner"].eval()
            logger.info("实体识别模型加载完成")
            
        except Exception as e:
            logger.error(f"实体识别模型加载失败: {e}")
            raise
    
    async def _load_generation_model(self):
        """加载文本生成模型"""
        try:
            model_name = model_config.generation_model_config["model_name"]
            logger.info(f"正在加载文本生成模型: {model_name}")
            
            self.pipelines["generation"] = pipeline(
                "text2text-generation",
                model=model_name,
                device=0 if self.device == "cuda" else -1,
                cache_dir=settings.model_cache_dir
            )
            
            logger.info("文本生成模型加载完成")
            
        except Exception as e:
            logger.error(f"文本生成模型加载失败: {e}")
            raise
    
    async def _load_similarity_model(self):
        """加载相似度计算模型"""
        try:
            model_name = model_config.similarity_model_config["model_name"]
            logger.info(f"正在加载相似度计算模型: {model_name}")
            
            self.tokenizers["similarity"] = AutoTokenizer.from_pretrained(
                model_name, cache_dir=settings.model_cache_dir
            )
            
            self.models["similarity"] = AutoModel.from_pretrained(
                model_name, cache_dir=settings.model_cache_dir
            ).to(self.device)
            
            self.models["similarity"].eval()
            logger.info("相似度计算模型加载完成")
            
        except Exception as e:
            logger.error(f"相似度计算模型加载失败: {e}")
            raise
    
    async def recognize_intent(self, text: str) -> str:
        """识别用户意图"""
        try:
            # 预处理文本
            processed_text = self._preprocess_text(text)
            
            # 分词和编码
            tokenizer = self.tokenizers["intent"]
            inputs = tokenizer(
                processed_text,
                max_length=model_config.intent_model_config["max_length"],
                padding=True,
                truncation=True,
                return_tensors="pt"
            ).to(self.device)
            
            # 模型推理
            model = self.models["intent"]
            with torch.no_grad():
                outputs = model(**inputs)
                predictions = torch.nn.functional.softmax(outputs.logits, dim=-1)
                predicted_class = torch.argmax(predictions, dim=-1).item()
                confidence = predictions[0][predicted_class].item()
            
            intent = self.intent_labels.get(predicted_class, "GENERAL_QUERY")
            
            logger.info(f"意图识别结果: {intent}, 置信度: {confidence:.3f}")
            
            return intent
            
        except Exception as e:
            logger.error(f"意图识别失败: {e}")
            return "GENERAL_QUERY"
    
    async def extract_entities(self, text: str) -> Dict[str, Any]:
        """提取实体信息"""
        try:
            entities = {}
            
            # 使用NER模型提取实体
            ner_entities = await self._extract_ner_entities(text)
            entities.update(ner_entities)
            
            # 使用规则提取补充实体
            rule_entities = await self._extract_rule_entities(text)
            entities.update(rule_entities)
            
            # 标准化实体值
            entities = await self._normalize_entities(entities)
            
            logger.info(f"实体提取结果: {entities}")
            
            return entities
            
        except Exception as e:
            logger.error(f"实体提取失败: {e}")
            return {}
    
    async def _extract_ner_entities(self, text: str) -> Dict[str, Any]:
        """使用NER模型提取实体"""
        try:
            tokenizer = self.tokenizers["ner"]
            model = self.models["ner"]
            
            # 分词和编码
            inputs = tokenizer(
                text,
                max_length=model_config.ner_model_config["max_length"],
                padding=True,
                truncation=True,
                return_tensors="pt"
            ).to(self.device)
            
            # 模型推理
            with torch.no_grad():
                outputs = model(**inputs)
                predictions = torch.argmax(outputs.logits, dim=-1)
            
            # 解码实体
            tokens = tokenizer.convert_ids_to_tokens(inputs["input_ids"][0])
            entities = self._decode_ner_entities(tokens, predictions[0].cpu().numpy())
            
            return entities
            
        except Exception as e:
            logger.error(f"NER实体提取失败: {e}")
            return {}
    
    async def _extract_rule_entities(self, text: str) -> Dict[str, Any]:
        """使用规则提取实体"""
        entities = {}
        
        # 提取部门
        for dept, keywords in self.department_mapping.items():
            for keyword in keywords:
                if keyword in text:
                    entities["DEPARTMENT"] = dept
                    break
        
        # 提取职级
        for level, keywords in self.level_mapping.items():
            for keyword in keywords:
                if keyword in text:
                    entities["LEVEL"] = level
                    break
        
        # 提取状态
        for status, keywords in self.status_mapping.items():
            for keyword in keywords:
                if keyword in text:
                    entities["STATUS"] = status
                    break
        
        # 提取时间
        for time_expr, keywords in self.time_mapping.items():
            for keyword in keywords:
                if keyword in text:
                    entities["TIME"] = time_expr
                    break
        
        # 提取报告类型
        for report_type, keywords in self.report_type_mapping.items():
            for keyword in keywords:
                if keyword in text:
                    entities["REPORT_TYPE"] = report_type
                    break
        
        # 提取文件格式
        for format_type, keywords in self.format_mapping.items():
            for keyword in keywords:
                if keyword in text:
                    entities["FORMAT"] = format_type
                    break
        
        return entities
    
    async def _normalize_entities(self, entities: Dict[str, Any]) -> Dict[str, Any]:
        """标准化实体值"""
        normalized = {}
        
        # 标准化部门名称
        if "DEPARTMENT" in entities:
            dept = entities["DEPARTMENT"]
            for standard_name, keywords in self.department_mapping.items():
                if dept in keywords or dept == standard_name:
                    normalized["DEPARTMENT_NORMALIZED"] = standard_name
                    break
        
        # 标准化时间表达式
        if "TIME" in entities:
            time_expr = entities["TIME"]
            for standard_time, keywords in self.time_mapping.items():
                if time_expr in keywords or time_expr == standard_time:
                    normalized["TIME_NORMALIZED"] = standard_time
                    break
        
        # 保留原始实体
        normalized.update(entities)
        
        return normalized
    
    def _decode_ner_entities(self, tokens: List[str], predictions: np.ndarray) -> Dict[str, Any]:
        """解码NER实体"""
        entities = {}
        current_entity = None
        current_text = ""
        
        for i, (token, pred) in enumerate(zip(tokens, predictions)):
            if token in ["[CLS]", "[SEP]", "[PAD]"]:
                continue
            
            label = self.entity_labels.get(pred, "O")
            
            if label.startswith("B-"):
                # 开始新实体
                if current_entity:
                    entities[current_entity] = current_text.strip()
                
                current_entity = label[2:]
                current_text = token.replace("##", "")
                
            elif label.startswith("I-") and current_entity == label[2:]:
                # 继续当前实体
                current_text += token.replace("##", "")
                
            else:
                # 结束当前实体
                if current_entity:
                    entities[current_entity] = current_text.strip()
                    current_entity = None
                    current_text = ""
        
        # 处理最后一个实体
        if current_entity:
            entities[current_entity] = current_text.strip()
        
        return entities
    
    def _preprocess_text(self, text: str) -> str:
        """预处理文本"""
        # 去除多余空格
        text = re.sub(r'\s+', ' ', text.strip())
        
        # 去除特殊字符
        text = re.sub(r'[^\w\s\u4e00-\u9fff]', '', text)
        
        return text
    
    async def generate_text(self, prompt: str, max_length: int = 512) -> str:
        """生成文本内容"""
        try:
            pipeline = self.pipelines["generation"]
            
            result = pipeline(
                prompt,
                max_length=max_length,
                temperature=model_config.generation_model_config["temperature"],
                top_p=model_config.generation_model_config["top_p"],
                top_k=model_config.generation_model_config["top_k"],
                repetition_penalty=model_config.generation_model_config["repetition_penalty"],
                do_sample=model_config.generation_model_config["do_sample"]
            )
            
            generated_text = result[0]["generated_text"]
            logger.info(f"文本生成完成，长度: {len(generated_text)}")
            
            return generated_text
            
        except Exception as e:
            logger.error(f"文本生成失败: {e}")
            return ""
    
    async def calculate_similarity(self, text1: str, text2: str) -> float:
        """计算文本相似度"""
        try:
            tokenizer = self.tokenizers["similarity"]
            model = self.models["similarity"]
            
            # 编码文本
            inputs1 = tokenizer(text1, return_tensors="pt", padding=True, truncation=True).to(self.device)
            inputs2 = tokenizer(text2, return_tensors="pt", padding=True, truncation=True).to(self.device)
            
            # 获取句子嵌入
            with torch.no_grad():
                outputs1 = model(**inputs1)
                outputs2 = model(**inputs2)
                
                embeddings1 = outputs1.last_hidden_state.mean(dim=1)
                embeddings2 = outputs2.last_hidden_state.mean(dim=1)
                
                # 计算余弦相似度
                similarity = torch.cosine_similarity(embeddings1, embeddings2).item()
            
            return similarity
            
        except Exception as e:
            logger.error(f"相似度计算失败: {e}")
            return 0.0
    
    async def get_smart_suggestions(self, query: str, intent: str) -> List[str]:
        """获取智能建议"""
        suggestions = []
        
        # 根据意图生成建议
        if intent == "GENERATE_REPORT":
            suggestions = [
                "生成党建工作报告",
                "生成民生工作总结",
                "生成经济发展报告",
                "生成便民服务总结"
            ]
        elif intent == "QUERY_PERSONNEL":
            suggestions = [
                "查询便民服务中心人员",
                "查看科级干部名单",
                "统计在职人员信息",
                "导出人员花名册"
            ]
        elif intent == "QUERY_POLICY":
            suggestions = [
                "查看最新政策文件",
                "查询相关制度规定",
                "下载政策文档",
                "了解政策解读"
            ]
        elif intent == "STATISTICS":
            suggestions = [
                "统计人口数据",
                "分析经济指标",
                "查看服务统计",
                "生成统计报表"
            ]
        else:
            suggestions = [
                "生成本月工作报表",
                "查询在职干部信息",
                "统计民生工作数据",
                "查看最新政策文件"
            ]
        
        return suggestions
    
    async def cleanup(self):
        """清理资源"""
        try:
            # 清理模型
            for model in self.models.values():
                if hasattr(model, 'cpu'):
                    model.cpu()
                del model
            
            # 清理tokenizer
            for tokenizer in self.tokenizers.values():
                del tokenizer
            
            # 清理pipeline
            for pipeline in self.pipelines.values():
                del pipeline
            
            # 清理缓存
            if torch.cuda.is_available():
                torch.cuda.empty_cache()
            
            logger.info("NLP服务资源清理完成")
            
        except Exception as e:
            logger.error(f"NLP服务资源清理失败: {e}")
