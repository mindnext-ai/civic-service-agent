# 智政云枢智能Agent系统

## 项目概述

智政云枢智能Agent系统是基于Python和深度学习的自然语言处理和文档生成服务，为智政云枢平台提供强大的AI能力支持。

## 技术架构

### 核心技术栈
- **Python 3.9+**: 主要开发语言
- **FastAPI**: 高性能Web框架
- **PyTorch**: 深度学习框架
- **Transformers**: 预训练模型库
- **spaCy**: 自然语言处理
- **Jinja2**: 模板引擎
- **ReportLab**: PDF生成
- **python-docx**: Word文档生成
- **openpyxl**: Excel文档生成

### 深度学习模型
- **BERT**: 中文预训练模型，用于意图识别和实体提取
- **RoBERTa**: 优化的BERT模型，用于语义理解
- **T5**: 文本生成模型，用于报告内容生成
- **Sentence-BERT**: 句子嵌入模型，用于相似度计算

## 项目结构

```
zzys_agent/
├── README.md                 # 项目说明
├── requirements.txt          # Python依赖
├── Dockerfile               # Docker配置
├── docker-compose.yml       # 容器编排
├── config/                  # 配置文件
│   ├── __init__.py
│   ├── settings.py          # 应用配置
│   └── model_config.py      # 模型配置
├── app/                     # 主应用
│   ├── __init__.py
│   ├── main.py             # FastAPI应用入口
│   ├── api/                # API路由
│   │   ├── __init__.py
│   │   ├── chat.py         # 智能对话API
│   │   ├── document.py     # 文档生成API
│   │   └── health.py       # 健康检查API
│   ├── core/               # 核心服务
│   │   ├── __init__.py
│   │   ├── nlp_service.py  # NLP处理服务
│   │   ├── document_service.py # 文档生成服务
│   │   └── agent_service.py # 智能Agent服务
│   ├── models/             # 数据模型
│   │   ├── __init__.py
│   │   ├── request.py      # 请求模型
│   │   └── response.py     # 响应模型
│   ├── utils/              # 工具函数
│   │   ├── __init__.py
│   │   ├── text_utils.py   # 文本处理工具
│   │   ├── file_utils.py   # 文件处理工具
│   │   └── model_utils.py  # 模型工具
│   └── templates/          # 文档模板
│       ├── report_templates/ # 报告模板
│       ├── policy_templates/ # 政策模板
│       └── document_templates/ # 文档模板
├── models/                 # 预训练模型
│   ├── bert-base-chinese/  # 中文BERT模型
│   ├── roberta-chinese/    # 中文RoBERTa模型
│   └── t5-chinese/         # 中文T5模型
├── data/                   # 数据文件
│   ├── training/           # 训练数据
│   ├── evaluation/         # 评估数据
│   └── test/               # 测试数据
├── scripts/                # 脚本文件
│   ├── train.py            # 模型训练脚本
│   ├── evaluate.py         # 模型评估脚本
│   └── download_models.py  # 模型下载脚本
├── tests/                  # 测试文件
│   ├── __init__.py
│   ├── test_nlp.py         # NLP服务测试
│   ├── test_document.py    # 文档生成测试
│   └── test_api.py         # API测试
└── logs/                   # 日志文件
    ├── app.log             # 应用日志
    └── error.log           # 错误日志
```

## 功能特性

### 1. 自然语言处理 (NLP)
- **意图识别**: 使用BERT模型识别用户查询意图
- **实体提取**: 使用NER模型提取关键实体信息
- **语义理解**: 深度理解用户需求和上下文
- **情感分析**: 分析用户情感倾向
- **文本分类**: 自动分类政务文档类型

### 2. 智能文档生成
- **多格式支持**: PDF、Word、HTML、Excel等格式
- **模板化生成**: 基于Jinja2的模板系统
- **内容智能**: 根据查询内容自动生成相应文档
- **样式优化**: 专业的政务文档样式
- **批量生成**: 支持批量文档生成

### 3. 智能对话系统
- **上下文理解**: 支持多轮对话和上下文关联
- **智能推荐**: 基于用户行为推荐相关内容
- **个性化服务**: 根据用户角色提供个性化服务
- **知识问答**: 基于知识库的智能问答

## 快速开始

### 1. 环境准备
```bash
# 创建虚拟环境
python -m venv venv
source venv/bin/activate  # Linux/Mac
# 或
venv\Scripts\activate     # Windows

# 安装依赖
pip install -r requirements.txt
```

### 2. 下载预训练模型
```bash
python scripts/download_models.py
```

### 3. 启动服务
```bash
# 开发模式
uvicorn app.main:app --reload --host 0.0.0.0 --port 8000

# 生产模式
gunicorn app.main:app -w 4 -k uvicorn.workers.UvicornWorker --bind 0.0.0.0:8000
```

### 4. 使用Docker
```bash
# 构建镜像
docker build -t zzys-agent .

# 运行容器
docker run -p 8000:8000 zzys-agent

# 使用docker-compose
docker-compose up -d
```

## API文档

启动服务后，访问以下地址查看API文档：
- Swagger UI: http://localhost:8000/docs
- ReDoc: http://localhost:8000/redoc

### 主要API端点

#### 1. 智能对话
```http
POST /api/v1/chat
Content-Type: application/json

{
  "query": "查询便民服务中心科级干部",
  "context": {},
  "user_id": "user123"
}
```

#### 2. 文档生成
```http
POST /api/v1/document/generate
Content-Type: application/json

{
  "content": "报告内容",
  "title": "工作报告",
  "format": "pdf",
  "template": "report_template"
}
```

#### 3. 健康检查
```http
GET /api/v1/health
```

## 模型训练

### 1. 准备训练数据
将训练数据放在`data/training/`目录下，支持以下格式：
- JSON格式的对话数据
- CSV格式的分类数据
- TXT格式的文本数据

### 2. 训练模型
```bash
python scripts/train.py --config config/model_config.py
```

### 3. 评估模型
```bash
python scripts/evaluate.py --model_path models/trained_model/
```

## 性能优化

### 1. 模型优化
- 使用量化技术减少模型大小
- 使用蒸馏技术提升推理速度
- 使用缓存机制减少重复计算

### 2. 服务优化
- 使用异步处理提升并发性能
- 使用连接池优化数据库访问
- 使用Redis缓存提升响应速度

## 部署说明

### 1. 开发环境
```bash
# 安装依赖
pip install -r requirements.txt

# 启动服务
uvicorn app.main:app --reload
```

### 2. 生产环境
```bash
# 使用Docker部署
docker-compose -f docker-compose.prod.yml up -d

# 或使用Kubernetes
kubectl apply -f k8s/
```

## 监控和日志

### 1. 日志配置
- 应用日志: `logs/app.log`
- 错误日志: `logs/error.log`
- 访问日志: `logs/access.log`

### 2. 监控指标
- API响应时间
- 模型推理时间
- 内存使用情况
- GPU使用情况

## 贡献指南

1. Fork项目
2. 创建功能分支
3. 提交更改
4. 推送到分支
5. 创建Pull Request

## 许可证

本项目采用MIT许可证，详见LICENSE文件。

## 联系方式

- 项目维护者: ZZYS Team
- 邮箱: support@zzys.com
- 项目地址: https://github.com/zzys/zzys-agent
