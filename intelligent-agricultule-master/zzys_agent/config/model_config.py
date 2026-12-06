"""
模型配置
定义各种AI模型的配置参数
"""

from typing import Dict, Any, List
from dataclasses import dataclass


@dataclass
class ModelConfig:
    """模型配置基类"""
    name: str
    path: str
    max_length: int = 512
    batch_size: int = 32
    device: str = "auto"
    precision: str = "fp32"


@dataclass
class BERTConfig(ModelConfig):
    """BERT模型配置"""
    name: str = "bert-base-chinese"
    path: str = "./models/bert-base-chinese"
    max_length: int = 512
    batch_size: int = 32
    num_labels: int = 2
    hidden_dropout_prob: float = 0.1
    attention_probs_dropout_prob: float = 0.1


@dataclass
class RoBERTaConfig(ModelConfig):
    """RoBERTa模型配置"""
    name: str = "hfl/chinese-roberta-wwm-ext"
    path: str = "./models/chinese-roberta-wwm-ext"
    max_length: int = 512
    batch_size: int = 32
    num_labels: int = 2
    hidden_dropout_prob: float = 0.1
    attention_probs_dropout_prob: float = 0.1


@dataclass
class T5Config(ModelConfig):
    """T5模型配置"""
    name: str = "t5-base"
    path: str = "./models/t5-base"
    max_length: int = 512
    batch_size: int = 16
    max_output_length: int = 256
    num_beams: int = 4
    early_stopping: bool = True


@dataclass
class SentenceBERTConfig(ModelConfig):
    """Sentence-BERT模型配置"""
    name: str = "sentence-transformers/paraphrase-multilingual-MiniLM-L12-v2"
    path: str = "./models/paraphrase-multilingual-MiniLM-L12-v2"
    max_length: int = 384
    batch_size: int = 64
    pooling_mode: str = "mean"


# 模型配置字典
MODEL_CONFIGS = {
    "bert": BERTConfig(),
    "roberta": RoBERTaConfig(),
    "t5": T5Config(),
    "sentence_bert": SentenceBERTConfig(),
}

# 预训练模型下载配置
PRETRAINED_MODELS = {
    "bert-base-chinese": {
        "url": "https://huggingface.co/bert-base-chinese",
        "size": "1.2GB",
        "description": "中文BERT基础模型"
    },
    "hfl/chinese-roberta-wwm-ext": {
        "url": "https://huggingface.co/hfl/chinese-roberta-wwm-ext",
        "size": "1.2GB",
        "description": "中文RoBERTa模型"
    },
    "t5-base": {
        "url": "https://huggingface.co/t5-base",
        "size": "900MB",
        "description": "T5基础模型"
    },
    "sentence-transformers/paraphrase-multilingual-MiniLM-L12-v2": {
        "url": "https://huggingface.co/sentence-transformers/paraphrase-multilingual-MiniLM-L12-v2",
        "size": "400MB",
        "description": "多语言句子嵌入模型"
    }
}

# 模型性能配置
MODEL_PERFORMANCE = {
    "bert": {
        "inference_time": 0.1,  # 秒
        "memory_usage": 1.5,    # GB
        "accuracy": 0.85
    },
    "roberta": {
        "inference_time": 0.12,
        "memory_usage": 1.8,
        "accuracy": 0.87
    },
    "t5": {
        "inference_time": 0.2,
        "memory_usage": 2.0,
        "accuracy": 0.82
    },
    "sentence_bert": {
        "inference_time": 0.05,
        "memory_usage": 0.8,
        "accuracy": 0.88
    }
}

# 模型使用场景配置
MODEL_SCENARIOS = {
    "intent_classification": ["bert", "roberta"],
    "entity_extraction": ["bert", "roberta"],
    "text_generation": ["t5"],
    "text_similarity": ["sentence_bert"],
    "sentiment_analysis": ["bert", "roberta"],
    "text_classification": ["bert", "roberta"],
    "question_answering": ["bert", "roberta"],
    "text_summarization": ["t5"]
}

# 模型优化配置
MODEL_OPTIMIZATION = {
    "quantization": {
        "enabled": True,
        "method": "dynamic",
        "dtype": "int8"
    },
    "pruning": {
        "enabled": False,
        "sparsity": 0.1
    },
    "distillation": {
        "enabled": False,
        "teacher_model": "bert-base-chinese",
        "student_model": "distilbert-base-chinese"
    }
}

# 缓存配置
MODEL_CACHE = {
    "enabled": True,
    "max_size": 1000,
    "ttl": 3600,  # 1小时
    "strategy": "lru"
}

# 批处理配置
BATCH_PROCESSING = {
    "enabled": True,
    "max_batch_size": 64,
    "timeout": 30,  # 秒
    "retry_count": 3
}

# 错误处理配置
ERROR_HANDLING = {
    "max_retries": 3,
    "retry_delay": 1,  # 秒
    "fallback_model": "bert-base-chinese",
    "graceful_degradation": True
}

def get_model_config(model_name: str) -> ModelConfig:
    """获取模型配置"""
    return MODEL_CONFIGS.get(model_name, BERTConfig())

def get_pretrained_model_info(model_name: str) -> Dict[str, Any]:
    """获取预训练模型信息"""
    return PRETRAINED_MODELS.get(model_name, {})

def get_model_performance(model_name: str) -> Dict[str, Any]:
    """获取模型性能信息"""
    return MODEL_PERFORMANCE.get(model_name, {})

def get_available_models_for_scenario(scenario: str) -> List[str]:
    """获取场景可用的模型列表"""
    return MODEL_SCENARIOS.get(scenario, [])

def is_model_available(model_name: str) -> bool:
    """检查模型是否可用"""
    return model_name in MODEL_CONFIGS

def get_optimization_config() -> Dict[str, Any]:
    """获取模型优化配置"""
    return MODEL_OPTIMIZATION

def get_cache_config() -> Dict[str, Any]:
    """获取缓存配置"""
    return MODEL_CACHE

def get_batch_config() -> Dict[str, Any]:
    """获取批处理配置"""
    return BATCH_PROCESSING

def get_error_handling_config() -> Dict[str, Any]:
    """获取错误处理配置"""
    return ERROR_HANDLING













