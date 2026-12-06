# 智政云枢 · 华为全栈迁移交付包

智政云枢基层智慧政务平台的后端迁移成果：数据库 MySQL → openGauss（与华为云 GaussDB 同源），后端 Java Spring Boot → Python FastAPI，前端零改动。

## 目录

- `backend/`：FastAPI 新后端完整源码（即当前线上运行版本）
  - `app/main.py`：入口与路由挂载，含 `/api` 与 `/api/api` 双前缀兼容
  - `app/models_gen.py`：由表结构生成的 ORM 模型（脚本生成，不要手改）
  - `app/routers/`：按模块拆分的接口实现（平台、档案、账单、党建就业、镇级内容、统计、人员检索、文件等）
  - `app/crud.py`：档案类通用 CRUD 引擎，含审计字段自动填充
  - `scripts/gen_models.py`：模型重新生成脚本
  - `Dockerfile`、`requirements.txt`：镜像构建与依赖
- `db/`：openGauss 建库脚本
  - `gauss-schema.sql`：38 张表 + 序列 + 索引 + 外键
  - `gauss-view.sql`：人员检索视图 `v_person_search`
  - `gauss-data.sql`：种子数据（原始转换产物，中文仍为双重编码乱码）
  - `seed-minimal.sql`：**最小主数据种子**（部门/村/家庭/农户/农田/户籍，正确 UTF-8），补齐空表以便演示
  - 离线修乱码：`python tools/fix_data_sql.py db/gauss-data.sql db/gauss-data.fixed.sql` 再导入；或先导入再跑 `tools/fix_encoding.py`
- `docker-compose.yml` / `.env.example`：openGauss + backend + agent + frontend 编排与变量样例
- `agent-api/`：智能 Agent 的 DeepSeek API 版（2026-11-11 新增，已部署）
  - 原版 agent 本地加载 4 个 NLP 模型约需 2.5G 内存，本版改为调用 DeepSeek 在线 API，镜像 159MB、常驻内存约 43MB，接口形状与原版一致（/chat/、/document/ 等）
  - 环境变量：`DEEPSEEK_API_KEY`、`DEEPSEEK_BASE_URL`（OpenAI 兼容 base，程序拼 `/v1/chat/completions`）、`DEEPSEEK_MODEL`、`DATABASE_DSN`（可选，只读聚合计数用）。当前部署使用 **Agnes AI**：`DEEPSEEK_BASE_URL=https://api.agnes-ai.cn`、`DEEPSEEK_MODEL=agnes-3.0-flash`；也可指回 DeepSeek（base `https://api.deepseek.com`、model `deepseek-chat`）。
  - 主后端新增 `backend/app/routers/assistant.py` 桥接前端调用的 /assistant/* 四个接口到本服务
- `tools/`：一次性迁移工具
  - `convert_schema.py`：MySQL DDL → openGauss DDL 转换
  - `convert_data.py`：MySQL 数据导出 → openGauss INSERT 转换
  - `fix_encoding.py`：种子数据双重编码乱码的修复脚本（已执行，仅备查）
- `docs/`：迁移方案原文

## 运行方式

后端以 Docker 运行，监听 8080，接口挂在 `/api` 下，前端 nginx 把 `/api/` 代理过来即可。

必需环境变量（值不在包内，部署时注入）：

- `DATABASE_URL`：形如 `opengauss+psycopg2://zzys_app:<口令>@<主机>:5432/zzys_db`（**必须用 opengauss 方言**，否则自定义 OpenGaussDialect 不生效）
- `JWT_SECRET`：与原 Java 后端相同的密钥，保证存量令牌继续有效
- `JWT_ALGORITHM`：`HS512`
- `JWT_EXPIRATION`：`86400`（单位秒 = 24 小时，与原版 `86400000` 毫秒一致；不要填 86400000，否则会变成约 1000 天且与登录响应的 expiresIn/expiresAt 矛盾）
- `UPLOAD_DIR`：上传文件目录，默认 `/data/uploads`
- `AGENT_URL`：agent-api 地址，默认 `http://agent:8000`（供 `/assistant/*` 桥接调用）
- `AGENT_TIMEOUT`：调用 agent 的超时秒数，默认 `95`

数据库前置条件：

- openGauss 5.0.0，数据库以 PG 兼容模式创建（`DBCOMPATIBILITY 'PG'`）
- `password_encryption_type = 0` 且 pg_hba 中对应规则为 `md5`，标准 psycopg2 才能连接
- 应用用户需持有 public schema 的属主或建表权限
- 一键初始化：`APP_PASSWORD='强口令' OG_CONTAINER=zzys-opengauss bash db/init.sh`（或 `.\db\init.ps1 -AppPassword '强口令'`）
- 默认管理员：**`admin / <ADMIN_PASSWORD>`**（已用 bcrypt 校验）；`admin2` 已停用（DISABLED），如需启用请用 `/api/auth/hash` 重置口令

## 与原版的行为差异（均为有意处理）

- 原版 5 个模块（残疾人、老人、留守儿童、退役军人、党员）的查询因引用不存在的列恒报 500，新后端按真实表结构实现，可正常使用。
- 统计控制器的四组演示常量（人口 47979 等）原样保留，与原版页面显示一致。
- 原版类级映射带 `/api` 前缀的控制器真实路径为 `/api/api/...`，新后端双挂载，两种路径均可访问。
- 种子数据在最初导入时被双重编码造成的中文乱码已在新库修复，原版 MySQL 中仍为乱码状态。

## 回滚

旧 Java 后端与 MySQL 容器在服务器上保留未删。回滚步骤：把前端 nginx 的 `/api/` 代理改回旧后端地址并重载，启动旧容器。注意切换后在新库产生的数据不回流 MySQL。

## 未包含

- 前端源码：未做任何改动，仍为原项目 `zzys_frontend`。
- agent 原版：本地模型版仍为原项目代码（`zzys_agent`），已被 `agent-api/` 的 DeepSeek API 版替代部署。
- 任何口令与密钥：全部通过环境变量注入，包内不含凭据。
