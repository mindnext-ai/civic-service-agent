"""
模型工具类
提供模型加载、推理、缓存等工具方法
"""

import os
import json
import pickle
import hashlib
from typing import Any, Dict, List, Optional, Union, Tuple
from pathlib import Path
import torch
import numpy as np
from transformers import (
    AutoTokenizer, AutoModel, AutoModelForSequenceClassification,
    AutoModelForTokenClassification, T5ForConditionalGeneration, T5Tokenizer
)
from sentence_transformers import SentenceTransformer
import logging

logger = logging.getLogger(__name__)


class ModelManager:
    """模型管理器"""
    
    def __init__(self, cache_dir: str = "./models"):
        self.cache_dir = Path(cache_dir)
        self.cache_dir.mkdir(exist_ok=True)
        self.loaded_models = {}
        self.model_configs = {}
    
    def load_model(self, model_name: str, model_type: str = "auto", 
                   force_reload: bool = False, **kwargs) -> Any:
        """
        加载模型
        
        Args:
            model_name: 模型名称
            model_type: 模型类型
            force_reload: 是否强制重新加载
            **kwargs: 其他参数
            
        Returns:
            加载的模型
        """
        cache_key = f"{model_name}_{model_type}"
        
        # 检查缓存
        if not force_reload and cache_key in self.loaded_models:
            logger.info(f"Using cached model: {cache_key}")
            return self.loaded_models[cache_key]
        
        try:
            # 根据模型类型加载
            if model_type == "bert" or model_type == "auto":
                model = self._load_bert_model(model_name, **kwargs)
            elif model_type == "roberta":
                model = self._load_roberta_model(model_name, **kwargs)
            elif model_type == "t5":
                model = self._load_t5_model(model_name, **kwargs)
            elif model_type == "sentence_bert":
                model = self._load_sentence_bert_model(model_name, **kwargs)
            else:
                raise ValueError(f"Unsupported model type: {model_type}")
            
            # 缓存模型
            self.loaded_models[cache_key] = model
            logger.info(f"Successfully loaded model: {cache_key}")
            
            return model
            
        except Exception as e:
            logger.error(f"Failed to load model {model_name}: {str(e)}")
            raise
    
    def _load_bert_model(self, model_name: str, **kwargs) -> Tuple[Any, Any]:
        """加载BERT模型"""
        model_path = self.cache_dir / model_name
        
        # 加载tokenizer
        tokenizer = AutoTokenizer.from_pretrained(
            model_name,
            cache_dir=str(model_path),
            **kwargs
        )
        
        # 加载模型
        model = AutoModel.from_pretrained(
            model_name,
            cache_dir=str(model_path),
            **kwargs
        )
        
        return model, tokenizer
    
    def _load_roberta_model(self, model_name: str, **kwargs) -> Tuple[Any, Any]:
        """加载RoBERTa模型"""
        model_path = self.cache_dir / model_name
        
        # 加载tokenizer
        tokenizer = AutoTokenizer.from_pretrained(
            model_name,
            cache_dir=str(model_path),
            **kwargs
        )
        
        # 加载模型
        model = AutoModel.from_pretrained(
            model_name,
            cache_dir=str(model_path),
            **kwargs
        )
        
        return model, tokenizer
    
    def _load_t5_model(self, model_name: str, **kwargs) -> Tuple[Any, Any]:
        """加载T5模型"""
        model_path = self.cache_dir / model_name
        
        # 加载tokenizer
        tokenizer = T5Tokenizer.from_pretrained(
            model_name,
            cache_dir=str(model_path),
            **kwargs
        )
        
        # 加载模型
        model = T5ForConditionalGeneration.from_pretrained(
            model_name,
            cache_dir=str(model_path),
            **kwargs
        )
        
        return model, tokenizer
    
    def _load_sentence_bert_model(self, model_name: str, **kwargs) -> Any:
        """加载Sentence-BERT模型"""
        model_path = self.cache_dir / model_name
        
        model = SentenceTransformer(
            model_name,
            cache_folder=str(model_path),
            **kwargs
        )
        
        return model
    
    def unload_model(self, model_name: str, model_type: str = "auto"):
        """卸载模型"""
        cache_key = f"{model_name}_{model_type}"
        if cache_key in self.loaded_models:
            del self.loaded_models[cache_key]
            logger.info(f"Unloaded model: {cache_key}")
    
    def get_model_info(self, model_name: str) -> Dict[str, Any]:
        """获取模型信息"""
        model_path = self.cache_dir / model_name
        info_file = model_path / "model_info.json"
        
        if info_file.exists():
            with open(info_file, 'r', encoding='utf-8') as f:
                return json.load(f)
        
        return {}
    
    def save_model_info(self, model_name: str, info: Dict[str, Any]):
        """保存模型信息"""
        model_path = self.cache_dir / model_name
        model_path.mkdir(exist_ok=True)
        
        info_file = model_path / "model_info.json"
        with open(info_file, 'w', encoding='utf-8') as f:
            json.dump(info, f, ensure_ascii=False, indent=2)


class ModelCache:
    """模型缓存管理器"""
    
    def __init__(self, max_size: int = 1000, ttl: int = 3600):
        self.max_size = max_size
        self.ttl = ttl
        self.cache = {}
        self.access_times = {}
        self.creation_times = {}
    
    def get(self, key: str) -> Optional[Any]:
        """获取缓存"""
        if key not in self.cache:
            return None
        
        # 检查TTL
        if self._is_expired(key):
            self.remove(key)
            return None
        
        # 更新访问时间
        self.access_times[key] = time.time()
        return self.cache[key]
    
    def set(self, key: str, value: Any):
        """设置缓存"""
        # 检查缓存大小
        if len(self.cache) >= self.max_size:
            self._evict_lru()
        
        self.cache[key] = value
        self.access_times[key] = time.time()
        self.creation_times[key] = time.time()
    
    def remove(self, key: str):
        """移除缓存"""
        if key in self.cache:
            del self.cache[key]
            del self.access_times[key]
            del self.creation_times[key]
    
    def clear(self):
        """清空缓存"""
        self.cache.clear()
        self.access_times.clear()
        self.creation_times.clear()
    
    def _is_expired(self, key: str) -> bool:
        """检查是否过期"""
        if key not in self.creation_times:
            return True
        
        return time.time() - self.creation_times[key] > self.ttl
    
    def _evict_lru(self):
        """移除最近最少使用的项"""
        if not self.cache:
            return
        
        # 找到最近最少使用的项
        lru_key = min(self.access_times.keys(), key=lambda k: self.access_times[k])
        self.remove(lru_key)


class ModelOptimizer:
    """模型优化器"""
    
    @staticmethod
    def quantize_model(model: Any, method: str = "dynamic") -> Any:
        """量化模型"""
        try:
            if method == "dynamic":
                return torch.quantization.quantize_dynamic(
                    model, {torch.nn.Linear}, dtype=torch.qint8
                )
            elif method == "static":
                # 静态量化需要更多配置
                return model
            else:
                logger.warning(f"Unsupported quantization method: {method}")
                return model
        except Exception as e:
            logger.error(f"Quantization failed: {str(e)}")
            return model
    
    @staticmethod
    def optimize_for_inference(model: Any) -> Any:
        """优化模型用于推理"""
        try:
            model.eval()
            # 可以添加更多优化策略
            return model
        except Exception as e:
            logger.error(f"Model optimization failed: {str(e)}")
            return model


class ModelMetrics:
    """模型性能指标"""
    
    def __init__(self):
        self.metrics = {}
    
    def record_inference_time(self, model_name: str, time_taken: float):
        """记录推理时间"""
        if model_name not in self.metrics:
            self.metrics[model_name] = {}
        
        if "inference_times" not in self.metrics[model_name]:
            self.metrics[model_name]["inference_times"] = []
        
        self.metrics[model_name]["inference_times"].append(time_taken)
    
    def record_memory_usage(self, model_name: str, memory_usage: float):
        """记录内存使用"""
        if model_name not in self.metrics:
            self.metrics[model_name] = {}
        
        self.metrics[model_name]["memory_usage"] = memory_usage
    
    def get_average_inference_time(self, model_name: str) -> float:
        """获取平均推理时间"""
        if model_name not in self.metrics:
            return 0.0
        
        times = self.metrics[model_name].get("inference_times", [])
        return sum(times) / len(times) if times else 0.0
    
    def get_metrics_summary(self) -> Dict[str, Any]:
        """获取指标摘要"""
        summary = {}
        for model_name, metrics in self.metrics.items():
            summary[model_name] = {
                "average_inference_time": self.get_average_inference_time(model_name),
                "memory_usage": metrics.get("memory_usage", 0),
                "total_inferences": len(metrics.get("inference_times", []))
            }
        return summary


# 全局实例
model_manager = ModelManager()
model_cache = ModelCache()
model_optimizer = ModelOptimizer()
model_metrics = ModelMetrics()


def get_model_manager() -> ModelManager:
    """获取模型管理器实例"""
    return model_manager


def get_model_cache() -> ModelCache:
    """获取模型缓存实例"""
    return model_cache


def get_model_optimizer() -> ModelOptimizer:
    """获取模型优化器实例"""
    return model_optimizer


def get_model_metrics() -> ModelMetrics:
    """获取模型指标实例"""
    return model_metrics