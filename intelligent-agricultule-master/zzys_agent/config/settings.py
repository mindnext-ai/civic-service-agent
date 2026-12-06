"""
应用配置设置
统一管理所有配置项
"""

import os
from typing import List, Optional
from pydantic import BaseSettings, Field


class Settings(BaseSettings):
    """应用配置类"""
    
    # 应用基础配置
    APP_NAME: str = "智政云枢智能Agent"
    APP_VERSION: str = "2.0.0"
    APP_DESCRIPTION: str = "基于深度学习的自然语言处理和文档生成服务"
    DEBUG: bool = Field(default=False, env="DEBUG")
    
    # 服务配置
    HOST: str = Field(default="0.0.0.0", env="HOST")
    PORT: int = Field(default=8000, env="PORT")
    WORKERS: int = Field(default=1, env="WORKERS")
    
    # 后端服务配置
    BACKEND_URL: str = Field(default="http://localhost:8080", env="BACKEND_URL")
    BACKEND_TIMEOUT: int = Field(default=30, env="BACKEND_TIMEOUT")
    
    # Redis配置
    REDIS_URL: str = Field(default="redis://localhost:6379", env="REDIS_URL")
    REDIS_DB: int = Field(default=0, env="REDIS_DB")
    REDIS_PASSWORD: Optional[str] = Field(default=None, env="REDIS_PASSWORD")
    
    # 数据库配置
    DATABASE_URL: Optional[str] = Field(default=None, env="DATABASE_URL")
    
    # 模型配置
    MODEL_CACHE_DIR: str = Field(default="./models", env="MODEL_CACHE_DIR")
    MODEL_DOWNLOAD_TIMEOUT: int = Field(default=300, env="MODEL_DOWNLOAD_TIMEOUT")
    
    # 日志配置
    LOG_LEVEL: str = Field(default="INFO", env="LOG_LEVEL")
    LOG_FILE: str = Field(default="./logs/app.log", env="LOG_FILE")
    LOG_MAX_SIZE: int = Field(default=10 * 1024 * 1024, env="LOG_MAX_SIZE")  # 10MB
    LOG_BACKUP_COUNT: int = Field(default=5, env="LOG_BACKUP_COUNT")
    
    # 文件配置
    UPLOAD_DIR: str = Field(default="./uploads", env="UPLOAD_DIR")
    TEMP_DIR: str = Field(default="./temp", env="TEMP_DIR")
    MAX_FILE_SIZE: int = Field(default=10 * 1024 * 1024, env="MAX_FILE_SIZE")  # 10MB
    ALLOWED_EXTENSIONS: List[str] = Field(
        default=[".txt", ".pdf", ".doc", ".docx", ".xls", ".xlsx"],
        env="ALLOWED_EXTENSIONS"
    )
    
    # 缓存配置
    CACHE_TTL: int = Field(default=3600, env="CACHE_TTL")  # 1小时
    CACHE_MAX_SIZE: int = Field(default=1000, env="CACHE_MAX_SIZE")
    
    # 安全配置
    SECRET_KEY: str = Field(default="zzys-agent-secret-key-2024", env="SECRET_KEY")
    ACCESS_TOKEN_EXPIRE_MINUTES: int = Field(default=30, env="ACCESS_TOKEN_EXPIRE_MINUTES")
    
    # 限流配置
    RATE_LIMIT_PER_MINUTE: int = Field(default=60, env="RATE_LIMIT_PER_MINUTE")
    RATE_LIMIT_BURST: int = Field(default=10, env="RATE_LIMIT_BURST")
    
    # 模型配置
    BERT_MODEL_NAME: str = Field(default="bert-base-chinese", env="BERT_MODEL_NAME")
    ROBERTA_MODEL_NAME: str = Field(default="hfl/chinese-roberta-wwm-ext", env="ROBERTA_MODEL_NAME")
    T5_MODEL_NAME: str = Field(default="t5-base", env="T5_MODEL_NAME")
    
    # 文本处理配置
    MAX_TEXT_LENGTH: int = Field(default=512, env="MAX_TEXT_LENGTH")
    BATCH_SIZE: int = Field(default=32, env="BATCH_SIZE")
    
    # 文档生成配置
    DEFAULT_TEMPLATE_DIR: str = Field(default="./templates", env="DEFAULT_TEMPLATE_DIR")
    OUTPUT_DIR: str = Field(default="./outputs", env="OUTPUT_DIR")
    
    # 监控配置
    ENABLE_METRICS: bool = Field(default=True, env="ENABLE_METRICS")
    METRICS_PORT: int = Field(default=9090, env="METRICS_PORT")
    
    # 健康检查配置
    HEALTH_CHECK_INTERVAL: int = Field(default=30, env="HEALTH_CHECK_INTERVAL")
    
    class Config:
        env_file = ".env"
        env_file_encoding = "utf-8"
        case_sensitive = True


# 创建全局配置实例
settings = Settings()

# 确保必要的目录存在
def ensure_directories():
    """确保必要的目录存在"""
    directories = [
        settings.MODEL_CACHE_DIR,
        settings.UPLOAD_DIR,
        settings.TEMP_DIR,
        settings.OUTPUT_DIR,
        os.path.dirname(settings.LOG_FILE),
    ]
    
    for directory in directories:
        os.makedirs(directory, exist_ok=True)

# 初始化目录
ensure_directories()