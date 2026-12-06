#!/usr/bin/env python3
"""
模型下载脚本
"""
import os
import sys
from pathlib import Path
from transformers import AutoTokenizer, AutoModel, AutoModelForSequenceClassification, AutoModelForTokenClassification
from loguru import logger

# 添加项目根目录到Python路径
sys.path.append(str(Path(__file__).parent.parent))

from config.settings import settings


def download_models():
    """下载预训练模型"""
    try:
        logger.info("开始下载预训练模型...")
        
        # 确保模型缓存目录存在
        os.makedirs(settings.model_cache_dir, exist_ok=True)
        
        # 要下载的模型列表
        models = [
            {
                "name": "bert-base-chinese",
                "type": "tokenizer",
                "description": "中文BERT分词器"
            },
            {
                "name": "bert-base-chinese",
                "type": "model",
                "description": "中文BERT模型"
            },
            {
                "name": "hfl/chinese-roberta-wwm-ext",
                "type": "tokenizer",
                "description": "中文RoBERTa分词器"
            },
            {
                "name": "hfl/chinese-roberta-wwm-ext",
                "type": "model",
                "description": "中文RoBERTa模型"
            },
            {
                "name": "google/mt5-base",
                "type": "tokenizer",
                "description": "多语言T5分词器"
            },
            {
                "name": "google/mt5-base",
                "type": "model",
                "description": "多语言T5模型"
            },
            {
                "name": "sentence-transformers/paraphrase-multilingual-MiniLM-L12-v2",
                "type": "tokenizer",
                "description": "多语言句子嵌入分词器"
            },
            {
                "name": "sentence-transformers/paraphrase-multilingual-MiniLM-L12-v2",
                "type": "model",
                "description": "多语言句子嵌入模型"
            }
        ]
        
        for model_info in models:
            try:
                logger.info(f"正在下载 {model_info['name']} ({model_info['type']})...")
                
                if model_info["type"] == "tokenizer":
                    tokenizer = AutoTokenizer.from_pretrained(
                        model_info["name"],
                        cache_dir=settings.model_cache_dir
                    )
                    logger.info(f"✓ {model_info['name']} 分词器下载完成")
                    
                elif model_info["type"] == "model":
                    if "bert" in model_info["name"]:
                        model = AutoModel.from_pretrained(
                            model_info["name"],
                            cache_dir=settings.model_cache_dir
                        )
                    elif "roberta" in model_info["name"]:
                        model = AutoModel.from_pretrained(
                            model_info["name"],
                            cache_dir=settings.model_cache_dir
                        )
                    elif "t5" in model_info["name"]:
                        model = AutoModel.from_pretrained(
                            model_info["name"],
                            cache_dir=settings.model_cache_dir
                        )
                    elif "sentence-transformers" in model_info["name"]:
                        model = AutoModel.from_pretrained(
                            model_info["name"],
                            cache_dir=settings.model_cache_dir
                        )
                    
                    logger.info(f"✓ {model_info['name']} 模型下载完成")
                
            except Exception as e:
                logger.error(f"✗ {model_info['name']} 下载失败: {e}")
                continue
        
        logger.info("模型下载完成！")
        
    except Exception as e:
        logger.error(f"模型下载失败: {e}")
        sys.exit(1)


if __name__ == "__main__":
    download_models()
