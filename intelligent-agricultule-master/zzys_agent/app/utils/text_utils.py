"""
文本处理工具类
提供常用的文本处理方法
"""

import re
import jieba
import string
from typing import List, Dict, Any, Optional, Tuple
from dataclasses import dataclass
import unicodedata


@dataclass
class TextProcessingResult:
    """文本处理结果"""
    original_text: str
    processed_text: str
    tokens: List[str]
    word_count: int
    char_count: int
    language: str
    confidence: float


class TextUtils:
    """文本处理工具类"""
    
    # 中文标点符号
    CHINESE_PUNCTUATION = "，。！？；：""''（）【】《》〈〉「」『』〔〕｛｝"
    
    # 英文标点符号
    ENGLISH_PUNCTUATION = string.punctuation
    
    # 所有标点符号
    ALL_PUNCTUATION = CHINESE_PUNCTUATION + ENGLISH_PUNCTUATION
    
    # 停用词列表（简化版）
    STOP_WORDS = {
        '的', '了', '在', '是', '我', '有', '和', '就', '不', '人', '都', '一', '一个', '上', '也', '很', '到', '说', '要', '去', '你', '会', '着', '没有', '看', '好', '自己', '这'
    }
    
    @staticmethod
    def clean_text(text: str, remove_punctuation: bool = False, 
                   remove_numbers: bool = False, remove_whitespace: bool = True) -> str:
        """
        清理文本
        
        Args:
            text: 输入文本
            remove_punctuation: 是否移除标点符号
            remove_numbers: 是否移除数字
            remove_whitespace: 是否移除多余空白
            
        Returns:
            清理后的文本
        """
        if not text:
            return ""
        
        # 移除多余空白
        if remove_whitespace:
            text = re.sub(r'\s+', ' ', text).strip()
        
        # 移除标点符号
        if remove_punctuation:
            text = text.translate(str.maketrans('', '', TextUtils.ALL_PUNCTUATION))
        
        # 移除数字
        if remove_numbers:
            text = re.sub(r'\d+', '', text)
        
        return text
    
    @staticmethod
    def normalize_text(text: str) -> str:
        """
        标准化文本
        
        Args:
            text: 输入文本
            
        Returns:
            标准化后的文本
        """
        if not text:
            return ""
        
        # Unicode标准化
        text = unicodedata.normalize('NFKC', text)
        
        # 移除控制字符
        text = ''.join(char for char in text if unicodedata.category(char)[0] != 'C')
        
        # 标准化空白字符
        text = re.sub(r'\s+', ' ', text).strip()
        
        return text
    
    @staticmethod
    def segment_text(text: str, use_jieba: bool = True) -> List[str]:
        """
        文本分词
        
        Args:
            text: 输入文本
            use_jieba: 是否使用jieba分词
            
        Returns:
            分词结果列表
        """
        if not text:
            return []
        
        if use_jieba:
            # 使用jieba分词
            tokens = list(jieba.cut(text))
        else:
            # 简单按空格分词
            tokens = text.split()
        
        # 过滤空字符串
        tokens = [token.strip() for token in tokens if token.strip()]
        
        return tokens
    
    @staticmethod
    def remove_stop_words(tokens: List[str], custom_stop_words: Optional[set] = None) -> List[str]:
        """
        移除停用词
        
        Args:
            tokens: 分词结果
            custom_stop_words: 自定义停用词集合
            
        Returns:
            移除停用词后的分词结果
        """
        if not tokens:
            return []
        
        stop_words = custom_stop_words or TextUtils.STOP_WORDS
        
        return [token for token in tokens if token not in stop_words]
    
    @staticmethod
    def extract_keywords(text: str, top_k: int = 10) -> List[Tuple[str, float]]:
        """
        提取关键词
        
        Args:
            text: 输入文本
            top_k: 返回前k个关键词
            
        Returns:
            关键词及其权重列表
        """
        if not text:
            return []
        
        # 分词
        tokens = TextUtils.segment_text(text)
        
        # 移除停用词
        tokens = TextUtils.remove_stop_words(tokens)
        
        # 计算词频
        word_freq = {}
        for token in tokens:
            word_freq[token] = word_freq.get(token, 0) + 1
        
        # 按频率排序
        sorted_words = sorted(word_freq.items(), key=lambda x: x[1], reverse=True)
        
        # 返回前k个
        return sorted_words[:top_k]
    
    @staticmethod
    def detect_language(text: str) -> Tuple[str, float]:
        """
        检测文本语言
        
        Args:
            text: 输入文本
            
        Returns:
            (语言代码, 置信度)
        """
        if not text:
            return "unknown", 0.0
        
        # 统计中文字符
        chinese_chars = len(re.findall(r'[\u4e00-\u9fff]', text))
        
        # 统计英文字符
        english_chars = len(re.findall(r'[a-zA-Z]', text))
        
        # 统计数字
        digits = len(re.findall(r'\d', text))
        
        total_chars = len(text)
        
        if total_chars == 0:
            return "unknown", 0.0
        
        chinese_ratio = chinese_chars / total_chars
        english_ratio = english_chars / total_chars
        
        if chinese_ratio > 0.5:
            return "zh", chinese_ratio
        elif english_ratio > 0.5:
            return "en", english_ratio
        else:
            return "mixed", max(chinese_ratio, english_ratio)
    
    @staticmethod
    def calculate_similarity(text1: str, text2: str, method: str = "jaccard") -> float:
        """
        计算文本相似度
        
        Args:
            text1: 文本1
            text2: 文本2
            method: 相似度计算方法
            
        Returns:
            相似度分数 (0-1)
        """
        if not text1 or not text2:
            return 0.0
        
        if method == "jaccard":
            return TextUtils._jaccard_similarity(text1, text2)
        elif method == "cosine":
            return TextUtils._cosine_similarity(text1, text2)
        else:
            raise ValueError(f"Unsupported similarity method: {method}")
    
    @staticmethod
    def _jaccard_similarity(text1: str, text2: str) -> float:
        """Jaccard相似度"""
        tokens1 = set(TextUtils.segment_text(text1))
        tokens2 = set(TextUtils.segment_text(text2))
        
        if not tokens1 and not tokens2:
            return 1.0
        
        intersection = len(tokens1.intersection(tokens2))
        union = len(tokens1.union(tokens2))
        
        return intersection / union if union > 0 else 0.0
    
    @staticmethod
    def _cosine_similarity(text1: str, text2: str) -> float:
        """余弦相似度"""
        tokens1 = TextUtils.segment_text(text1)
        tokens2 = TextUtils.segment_text(text2)
        
        if not tokens1 and not tokens2:
            return 1.0
        
        # 构建词汇表
        vocab = set(tokens1 + tokens2)
        
        # 计算词频向量
        vec1 = [tokens1.count(word) for word in vocab]
        vec2 = [tokens2.count(word) for word in vocab]
        
        # 计算余弦相似度
        dot_product = sum(a * b for a, b in zip(vec1, vec2))
        magnitude1 = sum(a * a for a in vec1) ** 0.5
        magnitude2 = sum(b * b for b in vec2) ** 0.5
        
        if magnitude1 == 0 or magnitude2 == 0:
            return 0.0
        
        return dot_product / (magnitude1 * magnitude2)
    
    @staticmethod
    def process_text(text: str, **kwargs) -> TextProcessingResult:
        """
        综合文本处理
        
        Args:
            text: 输入文本
            **kwargs: 其他参数
            
        Returns:
            文本处理结果
        """
        if not text:
            return TextProcessingResult(
                original_text="",
                processed_text="",
                tokens=[],
                word_count=0,
                char_count=0,
                language="unknown",
                confidence=0.0
            )
        
        # 标准化文本
        normalized_text = TextUtils.normalize_text(text)
        
        # 清理文本
        cleaned_text = TextUtils.clean_text(normalized_text, **kwargs)
        
        # 分词
        tokens = TextUtils.segment_text(cleaned_text)
        
        # 检测语言
        language, confidence = TextUtils.detect_language(cleaned_text)
        
        return TextProcessingResult(
            original_text=text,
            processed_text=cleaned_text,
            tokens=tokens,
            word_count=len(tokens),
            char_count=len(cleaned_text),
            language=language,
            confidence=confidence
        )
    
    @staticmethod
    def extract_entities(text: str, entity_types: List[str] = None) -> Dict[str, List[str]]:
        """
        提取实体（简化版）
        
        Args:
            text: 输入文本
            entity_types: 实体类型列表
            
        Returns:
            实体字典
        """
        if not text:
            return {}
        
        entities = {}
        
        # 提取人名（简化版）
        if not entity_types or "PERSON" in entity_types:
            person_pattern = r'[\u4e00-\u9fff]{2,4}(?=先生|女士|老师|主任|经理|部长|局长|处长|科长)'
            persons = re.findall(person_pattern, text)
            if persons:
                entities["PERSON"] = persons
        
        # 提取地名（简化版）
        if not entity_types or "LOCATION" in entity_types:
            location_pattern = r'[\u4e00-\u9fff]{2,6}(?=市|县|区|镇|村|街道|路|号)'
            locations = re.findall(location_pattern, text)
            if locations:
                entities["LOCATION"] = locations
        
        # 提取机构名（简化版）
        if not entity_types or "ORGANIZATION" in entity_types:
            org_pattern = r'[\u4e00-\u9fff]{2,10}(?=公司|集团|中心|局|部|处|科|办公室)'
            organizations = re.findall(org_pattern, text)
            if organizations:
                entities["ORGANIZATION"] = organizations
        
        return entities
    
    @staticmethod
    def summarize_text(text: str, max_length: int = 100) -> str:
        """
        文本摘要（简化版）
        
        Args:
            text: 输入文本
            max_length: 最大长度
            
        Returns:
            摘要文本
        """
        if not text or len(text) <= max_length:
            return text
        
        # 按句子分割
        sentences = re.split(r'[。！？]', text)
        sentences = [s.strip() for s in sentences if s.strip()]
        
        if not sentences:
            return text[:max_length] + "..."
        
        # 选择前几个句子直到达到最大长度
        summary = ""
        for sentence in sentences:
            if len(summary + sentence) <= max_length:
                summary += sentence + "。"
            else:
                break
        
        return summary if summary else text[:max_length] + "..."













