# 智政云枢 · openGauss + FastAPI 可落地运行清单

> 目标：用 **华为 openGauss（GaussDB 同源）+ Python FastAPI** 把「智政云枢」跑成一套**可演示、可交付、可回滚**的系统。
> 基线：`zzys-migration-package/`（迁移交付包，后端已重写为 FastAPI）。
> 状态：读代码后的实测盘点，✅=包内已有，⬜=需补/需做。

---

## 0. 系统组成清单（要跑起来需要哪些件）

| # | 组件 | 端口 | 来源 | 状态 |
|---|---|---|---|---|
| 1 | openGauss 数据库 | 5432 | 自建 / 华为云 GaussDB | ⬜ 需建库 |
| 2 | FastAPI 后端（zzys-backend） | 8080 | `backend/` | ✅ 源码齐 |
| 3 | 智能 Agent（DeepSeek 版） | 8000 | `agent-api/` | ✅ 源码齐 |
| 4 | 前端（Vue3，零改动） | 80（nginx） | 原 `zzys_frontend` | ✅ 源码齐 |
| 5 | Assistant 桥接路由 | — | `backend/app/routers/assistant.py` | ❌ **缺失** |
| 6 | 容器编排 | — | `docker-compose.yml` | ❌ **包内无，需新建** |
| 7 | 建库脚本 | — | `db/gauss-schema.sql` 等 | ✅ 齐 |

---

## 1. P0 阻断项（不处理则系统跑不全 / 跑不对）

- [ ] **补齐 `backend/app/routers/assistant.py` 并在 `main.py` 注册**
  - 前端 `assistantAPI` 调的是 `/api/assistant/chat`、`/assistant/generate-report`、`/assistant/suggestions`、`/assistant/download-document`，会落到后端。
  - 当前 `routers/` 无此文件、`main.py` 未挂载 → **AI 助手 4 个接口 404**。
  - 桥接映射建议：`chat→POST agent:/chat/`、`generate-report→POST agent:/document/generate`、`suggestions→GET agent:/chat/suggestions`、`download-document→POST agent:/document/download`；统一套 `{code,message,data,timestamp}` 信封；新增环境变量 `AGENT_URL=http://agent:8000`。
- [ ] **统一 JWT 过期口径**
  - 原版 `application.yml` 是 `86400000`（**毫秒 = 24 小时**）；新 `config.py` 按**秒**用。
  - 建议注入 `JWT_EXPIRATION=86400`（=24h），并保持登录响应 `expiresIn=86400`、`expiresAt=+24h` 自洽。**不要**填 86400000（会变约 1000 天）。
- [ ] **`DATABASE_URL` 必须用 `opengauss+psycopg2://`**
  - 自定义方言注册名是 `opengauss.psycopg2`；用默认的 `postgresql+psycopg2` 会绕过 `OpenGaussDialect`（版本 pin、关闭 insertmanyvalues、DB 默认值生效），可能出现插入/默认值异常。
- [ ] **补主数据种子**（见第 3 节种子覆盖表）
  - 现 `gauss-data.sql` 无 `village_info / sys_departments / resident_info / household_registration / family / farmer / field` 等数据 → 下拉框空、数据看板计数为 0、人员检索视图查不到人。
  - 至少补：1 个镇/村、若干部门、若干户籍/家庭/农户/农田，保证「人员检索」「农户/农田」「数据看板」有内容可演示。
- [ ] **修复种子乱码**
  - `gauss-data.sql` 本身仍是双重编码乱码（如 `å¼ å¤§æ˜Ž`）。加载后**必须**跑 `tools/fix_encoding.py`（在能连库的环境执行），或重新生成已修复的数据脚本。
- [x] **确认管理员口令（已实测）**
  - 种子 `sys_users`：`admin`（SUPER_ADMIN）密码为 **`<ADMIN_PASSWORD>`**（已用 bcrypt 实测校验通过）；`admin2`（ADMIN）口令未知，建议用 `/api/auth/hash` 重置或忽略。
  - 如需改密：`GET /api/auth/hash?password=新密码` 生成散列后 `UPDATE sys_users SET password='<hash>' WHERE username='admin'`。
- [ ] **新建 `docker-compose.yml`**（见附录 A）。

---

## 2. 环境准备清单

- [ ] 操作系统：openEuler（或鲲鹏云 ECS）；x86 亦可先跑通
- [ ] Docker + Docker Compose
- [ ] Python 3.11（后端/Agent 镜像均基于 `python:3.11-slim`）
- [ ] Node.js 16/18（仅构建前端）
- [ ] openGauss 5.0.0（`enmotech/opengauss:5.0.0` 或华为云 GaussDB）
- [ ] 磁盘：≥10 GB；内存：≥4 GB（DeepSeek 版 Agent 常驻仅约 43MB，压力小）
- [ ] 出网能力（Agent 调 DeepSeek 在线 API；离线演示需另备 mock）

---

## 3. openGauss 数据库清单

- [ ] 建应用用户与库（**必须 PG 兼容模式**）
  - `CREATE USER zzys_app WITH PASSWORD '<强口令>';`
  - `CREATE DATABASE zzys_db WITH DBCOMPATIBILITY 'PG' OWNER zzys_app;`
- [ ] 连接前置：`password_encryption_type = 0`，`pg_hba.conf` 对应用户规则为 `md5`，重启生效（否则标准 psycopg2 连不上）
- [ ] 建结构：`gsql -d zzys_db -f db/gauss-schema.sql`（38 表 + 38 序列 + 147 索引 + 9 外键）
- [ ] 导数据：`gsql -d zzys_db -f db/gauss-data.sql`（末尾已含 setval 重置序列）
- [ ] 建视图：`gsql -d zzys_db -f db/gauss-view.sql`（`v_person_search`）
- [ ] 修乱码：`python tools/fix_encoding.py`（`DATABASE_URL` 指向本库；只修 UTF-8→latin1 双重编码值，安全幂等）
- [ ] 校验：`SELECT count(*) FROM v_person_search;` 及各表行数对账

### 种子覆盖表（gauss-data.sql 实测）

| 有数据（可演示） | 无数据（空表，需补或接受为空） |
|---|---|
| disabled_person、elderly、enterprise、farm、left_behind_child、veteran、vehicle、job_post、job_application、party_member、party_activity、party_dues_payment、sys_users | village_info、sys_departments、sys_user_permissions、resident_info、residents、household_registration、family、farmer、field、house、7 类费用账单、sys_news、sys_carousel、sys_notifications、sys_tasks、login_logs、statistics、statistics_data、upload_file、party_activity_attendance |

> 影响：`v_person_search` 以 `household_registration` 为主表，**不补则人员检索全空**；看板 `overview.families/fields/population` 依赖 family/field/household_registration，**不补则显示 0**。

---

## 4. FastAPI 后端清单

- [ ] `cd backend && pip install -r requirements.txt`
- [ ] 环境变量：`DATABASE_URL`（opengauss+psycopg2）、`JWT_SECRET`、`JWT_EXPIRATION=86400`、`UPLOAD_DIR=/data/uploads`、`AGENT_URL=http://agent:8000`（桥接用）
- [ ] 启动：`uvicorn app.main:app --host 0.0.0.0 --port 8080`
- [ ] 冒烟：
  - [ ] `GET /api/health` → `UP`
  - [ ] `POST /api/auth/login {"username":"admin","password":"..."}` → 200 + `token`
  - [ ] 带 Bearer 访问 `GET /api/users`、`GET /api/villages/all`
  - [ ] 双前缀特例：`GET /api/api/permissions`、`/api/api/village/person-search/search`
- [ ] 验证软删除/审计：新增→修改→删除一条档案，检查 `is_deleted/deleted`、`created_time/updated_time`
- [ ] 注意：新后端关闭了 Swagger（`docs_url/openapi_url=None`），契约以原前端调用为准

---

## 5. 智能 Agent 清单（DeepSeek 版）

- [ ] `cd agent-api && pip install -r requirements.txt`
- [ ] 环境变量：`DEEPSEEK_API_KEY`、`DEEPSEEK_MODEL=deepseek-chat`、`DATABASE_DSN=postgresql://zzys_app:<pwd>@opengauss:5432/zzys_db`（只读聚合计数用，可选）
- [ ] 启动：`uvicorn app:app --host 0.0.0.0 --port 8000`
- [ ] 冒烟：`GET /health/` → `deepseek_configured=true`；`POST /chat/ {"query":"统计家庭户数量"}` 返回 `{type,content,...}`
- [ ] 数据边界确认：只读聚合计数，不读个人明细（符合代码设计）
- [ ] 若无 API Key：`/chat/` 返回 503，需先注入密钥或接 mock

---

## 6. 前端与 Nginx 清单

- [ ] `cd zzys_frontend && npm install && npm run build`（产物 `dist/`）
- [ ] 构建时 `VUE_APP_API_BASE_URL=/api`、`VUE_APP_AGENT_URL=/agent`（生产默认即此）
- [ ] nginx（已含在 `zzys_frontend/nginx.conf`）：
  - `/api/ → backend:8080/api/`
  - `/agent/ → agent:8000/`
  - SPA history：`try_files $uri $uri/ /index.html`
- [ ] 确认 AI 助手链路：前端 `/api/assistant/*` → 后端桥接 → `AGENT_URL`（8080 后端到 8000 Agent）
- [ ] 浏览器实测：登录、菜单、镇级/村级页面、统计页、AI 助手页

---

## 7. 联调验收清单（逐项打勾）

- [ ] 登录/登出；401 自动跳登录；角色菜单按 SUPER_ADMIN/ADMIN 区分
- [ ] 用户管理：列表/新增/改/删/改角色/锁定解锁/改密
- [ ] 部门管理：树、搜索、统计（需先补 sys_departments）
- [ ] 档案 11 模块：残疾/老人/留守/退役/企业/农场/房屋/车辆/家庭/农户/农田 CRUD
- [ ] 费用 6 类账单：列表、批量生成、缴费状态、统计收缴率
- [ ] 党建就业：党员/活动/党费/岗位/申请
- [ ] 镇级内容：新闻/轮播/上传文件
- [ ] 通知与待办：我的通知、未读数、任务统计
- [ ] 统计接口：`/statistics/population|land|economy|services`（演示常量，与原版一致）
- [ ] 人员检索：`POST /village/person-search/search`（需先补 household_registration）
- [ ] 数据看板：`GET /village/dashboard`（需补 family/field 数据）
- [ ] AI 助手：`/api/assistant/chat|generate-report|suggestions|download-document`

---

## 8. 部署与回滚清单

- [ ] 用 `docker-compose.yml` 编排：opengauss + backend + agent + frontend(nginx)
- [ ] 数据卷：`./data/opengauss`、`./data/uploads`（后端 UPLOAD_DIR 与卷一致）
- [ ] 健康检查：backend `/api/health`、agent `/health/`、nginx `/`
- [ ] 灰度：先并行旧后端（如有），nginx upstream 指新后端验收后再切
- [ ] 回滚：nginx `/api/` 改回旧后端 + 启动旧容器；注意新库新增数据不回流 MySQL
- [ ] 凭据：DB 口令 / JWT_SECRET 全部走环境变量，不入库不入包；旧明文口令视为已泄露

---

## 9. 可选增强（不进本期主线）

- [ ] 华为云 CCE + SWR 镜像仓部署
- [ ] 文件存储迁华为云 OBS（保持 URL 形式不变）
- [ ] 缓存接华为云 DCS Redis
- [ ] 昇腾（Ascend）+ MindSpore 替换 DeepSeek/PyTorch（单独立项）
- [ ] 鲲鹏 ARM 轮子验证（torch/transformers/spaCy，agent 原版才需要；DeepSeek 版无此问题）

---

## 附录 A：docker-compose 骨架（待按实际调整）

```yaml
services:
  opengauss:
    image: enmotech/opengauss:5.0.0
    environment:
      GS_PASSWORD: "<强口令>"
    ports: ["5432:5432"]
    volumes:
      - ./data/opengauss:/var/lib/opengauss
    healthcheck:
      test: ["CMD-SHELL", "gsql -d postgres -p 5432 -c 'select 1' || exit 1"]
      interval: 20s
      retries: 10

  backend:
    build: ./zzys-migration-package/backend
    environment:
      DATABASE_URL: "opengauss+psycopg2://zzys_app:<pwd>@opengauss:5432/zzys_db"
      JWT_SECRET: "<64字节以上随机串>"
      JWT_EXPIRATION: "86400"
      UPLOAD_DIR: "/data/uploads"
      AGENT_URL: "http://agent:8000"
    ports: ["8080:8080"]
    volumes:
      - ./data/uploads:/data/uploads
    depends_on: [opengauss, agent]

  agent:
    build: ./zzys-migration-package/agent-api
    environment:
      DEEPSEEK_API_KEY: "<key>"
      DEEPSEEK_MODEL: "deepseek-chat"
      DATABASE_DSN: "postgresql://zzys_app:<pwd>@opengauss:5432/zzys_db"
    ports: ["8000:8000"]
    depends_on: [opengauss]

  frontend:
    build: ./intelligent-agricultule-master/zzys_frontend
    ports: ["80:80"]
    depends_on: [backend, agent]
```

> 说明：openGauss 首次启动后仍需按第 3 节用 `gsql` 手动建 `zzys_db`（`DBCOMPATIBILITY 'PG'`）并导入脚本；`password_encryption_type=0`、pg_hba `md5` 需在容器配置中设置后重启。

---

## 附录 B：环境变量总表

| 变量 | 所属 | 建议值 | 说明 |
|---|---|---|---|
| `DATABASE_URL` | backend | `opengauss+psycopg2://zzys_app:<pwd>@opengauss:5432/zzys_db` | 必须 opengauss 方言 |
| `JWT_SECRET` | backend | 64 字节随机串 | 可沿用原密钥以兼容存量令牌 |
| `JWT_EXPIRATION` | backend | `86400` | 秒；=24h，与原版一致 |
| `UPLOAD_DIR` | backend | `/data/uploads` | 与卷一致 |
| `AGENT_URL` | backend(桥接) | `http://agent:8000` | 新增，供 assistant 桥接 |
| `DEEPSEEK_API_KEY` | agent | `<key>` | 必需 |
| `DEEPSEEK_MODEL` | agent | `deepseek-chat` | 默认 |
| `DATABASE_DSN` | agent | `postgresql://zzys_app:<pwd>@opengauss:5432/zzys_db` | 只读聚合计数 |
| `VUE_APP_API_BASE_URL` | frontend 构建 | `/api` | 生产默认 |
| `VUE_APP_AGENT_URL` | frontend 构建 | `/agent` | 生产默认 |

---

## 附录 C：已知偏差备注（供排障）

- `JWT_ALGORITHM` 环境变量代码未读取，算法写死 `HS512`。
- `config.py` 的 `DATABASE_URL` 默认值是 `postgresql+psycopg2`，与 README/方言不一致，务必显式覆盖。
- 统计四组接口是硬编码演示常量（人口 47979 等），非真实聚合。
- 数据看板中老人/退役/残疾/留守/党员及部分账单返回空 map（复刻原版引用不存在列的既有行为）。
- 响应风格不统一（信封 vs 裸 JSON、HTTP 200 vs 真实 4xx/5xx），是刻意复刻原版，前端以原版为准。
- 包内无 `alembic/`、无 `tests/`；表结构以 `gauss-schema.sql` 为准。

---

## 附录 D：P0 执行记录（2026-11-24，本次已完成代码层）

| # | P0 项 | 状态 | 落点 |
|---|---|---|---|
| 1 | 补 assistant 桥接路由并注册 | ✅ 已完成 | 新增 `backend/app/routers/assistant.py`；`backend/app/main.py` 已 `include_router(assistant.router, prefix="/api")` |
| 2 | 统一 JWT 过期口径 | ✅ 已完成 | `config.py` 默认 `JWT_EXPIRATION=86400`；`security.py` 读取 `JWT_ALGORITHM`；README 已更正 |
| 3 | `DATABASE_URL` 默认改 opengauss 方言 | ✅ 已完成 | `config.py` 默认 `opengauss+psycopg2://...`；新增 `AGENT_URL/AGENT_TIMEOUT` |
| 4 | 补主数据种子 | ✅ 已提供 | 新增 `db/seed-minimal.sql`（部门/村/家庭/农户/农田/户籍，正确 UTF-8；含 setval） |
| 5 | 种子乱码可重放修复 | ✅ 已提供 | 新增 `tools/fix_data_sql.py`（离线生成 `gauss-data.fixed.sql`）；运行期仍可用 `tools/fix_encoding.py` |
| 6 | 确认 admin 口令 | ✅ 已实测 | `admin / <ADMIN_PASSWORD>`（bcrypt 校验通过）；`admin2` 口令未知，建议重置 |
| 7 | 新建 docker-compose | ✅ 已提供 | 新增 `docker-compose.yml` + `.env.example` |

**已通过的自检：**
- `py_compile` 全部通过（assistant/main/config/security/fix_data_sql）。
- 真实导入 `app.main` 成功：共 **319** 条路由；`/api/assistant/chat|generate-report|suggestions|download-document` 均已挂载。
- 桥接契约单测通过：`chat`→data 为对象、`suggestions`→data 为数组、`download`→data 含 document/mimeType/fileName；上游异常→信封 `code=502`、空提问→`code=400`。
- 一键脚本语法通过：`init.ps1` PowerShell 解析 OK、`init.sh` `bash -n` OK。
- SQL 全部经 `sqlglot(postgres)` 解析通过：`gauss-schema.sql`(232)、`gauss-data.fixed.sql`(124)、`seed-minimal.sql`(15)、`gauss-view.sql`(1)。
- `gauss-data.fixed.sql` 已生成（125 行中 104 行完成乱码修复，首行 `张大明/男/肢体残疾` 正确）。
- 管理员口令实测：**`admin / <ADMIN_PASSWORD>`**（bcrypt 校验通过）。

**仍需在目标环境执行（属 P1 运行步骤）：**
1. 起 openGauss → 建 `zzys_app`/`zzys_db(PG 兼容)`、`password_encryption_type=0`+`md5`
2. 导入 `gauss-schema.sql` → `gauss-data.sql`（或 `gauss-data.fixed.sql`）→ `seed-minimal.sql` → `gauss-view.sql`
3. 启动 backend/agent/frontend，跑第 7 节验收
4. 校验 `admin` 登录；必要时重置口令

---

## 附录 E：P1 运行结果（2026-11-26 实测，已跑通）

**环境**：Docker Desktop 29.7.2（需以管理员启动以挂载 WSL 数据盘）+ openGauss 5.0.0（`enmotech/opengauss:5.0.0`，从 DaoCloud 镜像站拉取）。

**容器**：`zzys-opengauss`(healthy) / `zzys-backend`(8080) / `zzys-agent`(8000) / `zzys-frontend`(80) 全部 Up。

**数据库**（`zzys_db`，PG 兼容，`password_encryption_type=0`）：38 表 + 视图均建；关键行数 sys_users=2、sys_departments=6、village_info=1、household_registration=8、family=3、farmer=3、field=3、disabled_person=10、party_member=8、veteran=1、`v_person_search`=8。

**冒烟结果**：
- `GET /api/health` → `"UP"`
- `POST /api/auth/login`（admin / <ADMIN_PASSWORD>）→ code 200，含 token
- `GET /api/users`、`/api/villages/all`、`POST /api/village/person-search/search`、`/api/village/dashboard`、`/api/statistics/population` 均 200 且数据正确
- `GET /api/assistant/suggestions` → 200（经 bridge 调通 agent）
- `POST /api/assistant/chat` → 502「智能服务调用失败: HTTP 503」（**因未注入 DEEPSEEK_API_KEY，属预期**；填 key 后即可用）
- 前端 `http://localhost/` → HTTP 200

**过程中修复并回灌到交付物的问题**：
- openGauss 密码需含大小写+数字+特殊字符（`<DB_PASSWORD>`，URL 中 `%40`）。
- 默认 `password_encryption_type=1(sha256)` → 用 `gs_guc` 改 `0(md5)` 供 psycopg2 连接。
- `gauss-data` 存在子表先插入的外键顺序问题 → 新增 [`db/gauss-fk.sql`](zzys-migration-package/db/gauss-fk.sql)，`init.sh/init.ps1` 改为「建表→移除外键→导数据→重建外键」。
- 前端 Dockerfile `npm ci --only=production` 缺 devDependencies → 改为 `npm ci`。
- 容器内 gsql 需带 `-e GAUSSHOME/LD_LIBRARY_PATH/PATH` 且 `-e` 必须在容器名前；已修入 init 脚本。

**日常使用**：`docker compose up -d`（Docker Desktop 以管理员运行）；前端 http://localhost，API http://localhost:8080/api/health。生产请替换 `.env` 中演示口令/JWT 密钥并注入 `DEEPSEEK_API_KEY`。

---

## 附录 F：访问闪屏修复（2026-11-26）

**现象**：打开前端（尤其登录页）整页反复刷新/闪屏。
**根因**：登录页请求 `GET /api/carousel/images`，后端要求登录 → 401；axios 拦截器遇 401 执行 `window.location.href='/login'`，已在登录页时又整页重载 → 再次 401，形成死循环（nginx 日志同一秒数十次 401/重载）。

**修复**：
1. 后端 `town.py`：`/carousel/images`、`/carousel/images/enabled` 改为**公开读**（无需登录），重建 backend。
2. 前端 `utils/request.js` 与 `services/api.js`：401 处理增加「已在 `/login` 则不再跳转」保护，防止任何 401 造成整页刷新循环。
3. 首页 banner 图片文件名被错误存成 `#U57fa...#U...png`（中文名缺失→404）：已复制为正确名（`基层政务横条.png`/`慈善代表大会.png`），随前端重建固化。

**验证**：`/api/carousel/images` 匿名访问 200（空数组）、后端近 60s carousel 401=0、`/`、`/login`、banner 均 200。
**提示**：浏览器请 `Ctrl+F5` 清除旧缓存后再访问。

---

## 附录 G：切换到 Agnes AI 大模型（2026-11-26，已实测）

- 服务：**Agnes AI**，OpenAI 兼容接口，base `https://api.agnes-ai.cn/v1`（agent 内配置只需到 `https://api.agnes-ai.cn`，程序自动拼 `/v1/chat/completions`）。
- 模型：**`agnes-3.0-flash`**（用户口语 `agnes3.0flash` 实际 id 是带连字符的 `agnes-3.0-flash`；裸写会报 model_not_found）。
- 配置：`.env` 中 `DEEPSEEK_API_KEY=<Agnes Key>`、`DEEPSEEK_BASE_URL=https://api.agnes-ai.cn`、`DEEPSEEK_MODEL=agnes-3.0-flash`；`docker-compose.yml` 的 agent 服务增加 `DEEPSEEK_BASE_URL` 透传；`docker compose up -d --force-recreate agent` 生效。
- 验证：agent `/health/` → `model=agnes-3.0-flash, deepseek_configured=true`；`/api/assistant/chat` → 200，正确回答「居民 8 人、家庭户 3 户」；`/assistant/generate-report`、`/assistant/download-document` 均 200。
- 顺带修正：agent 数据快照里「居民」改为统计 `household_registration`（原来错计空的 `resident_info` 得 0）。
- 安全：Key 以明文存于 `.env`（勿提交版本库），生产建议走环境变量/密钥管理并定期轮换。

---

## 附录 H：P2 功能验收进展（2026-11-26）

- **全量接口冒烟：67/67 全 200**（脚本 [`smoke_api.sh`](smoke_api.sh)，结果 `smoke_results.txt`）。覆盖平台/11 档案/6 账单（含统计）/党建就业/镇级内容/统计/看板/人员检索/上传/助手。
- **演示数据**：新增 [`db/seed-demo.sql`](zzys-migration-package/db/seed-demo.sql)（轮播2、新闻3、任务3、通知2）；6 类账单经 `/generate` 各生成 3 条（水/取暖/医疗/卫生/土地承包/土地灌溉）。
- **修复 Bug**：`/medical-fee-bill/generate` 500 —— `medical_fee_bill` 表无 `bill_month` 列但代码按月处理，已把 `BILLS` 中该表 `has_month` 改为 `False`，重建后端后恢复正常（3 条）。
- **待继续**：前端逐页视觉/交互点检（点击各模块、看控制台报错/空态）；权限账号（admin2/部门/村级）验证；随后进入 P3 安全加固。

**P2 收尾结果（补充）**
- **前端逐页点检（Playwright + 系统 Edge）**：11 个页面（`/`、`/answer`、`/search`、`/management-village`、`/admin/users`、`/admin/roles`、`/admin/permissions`、`/admin/news`、`/admin/files`、`/profile`、`/login`）全部 **0 控制台错误 / 0 失败请求 / 0 坏图**；登录成功。脚本 `.pwjs/p2_pages.cjs`，截图 `.p2_shots/`。
- **点检发现并修复**：`/api/news/list` 空 `status=` 报 422 → 后端改为字符串容错并支持 `keyword`；`/answer`、`/management-village` 缺 `gov-assistant-avatar.png`、`avatar.png` → 已补占位图（重建前端）。
- **权限账号**：`admin2` 密码已重置为 `<ADMIN_PASSWORD>`，登录成功（role=ADMIN）。
- **预留接口**：前端 `agricultural.js`/`farmer-life.js` 的 `/agricultural/*`、`/farmer-life/*` 后端仍 404（原项目预留、当前路由未直接暴露）；如需启用再补桩或隐藏入口。

---

## 附录 I：A 功能补齐（2026-11-27 完成）

1. **统计真实化**（`backend/app/routers/specials.py`，原为硬编码常量）：
   - `/statistics/population` → 按 `household_registration` 实算（当前 total=8、男5/女3、年龄分段）。
   - `/statistics/land` → 按 `field` 实算（totalArea=13.1、耕地10、园地/林地3.1）。
   - `/statistics/economy` → 按 `enterprise.annual_revenue` + `farm.annual_output` 折算（gdp≈0.3 亿元）。
   - `/statistics/services` → 按 `statistics_data` 实算。
2. **数据看板补齐空项**：老人/退役/残疾/留守/党员 由 `{}` 改为真实计数（当前 5/1/10/10/8）；6 类账单均接入实缴统计。
3. **智能检索 `/search` 打通**：新增公开路由 `backend/app/routers/select.py`，实现 `/api/select/person|horse|car|land|all`（旧版响应 `{code:1,data:[...]}`，拼音字段映射）；Playwright 实测 `POST /api/select/all` 200、返回“张自强”等 3 行、0 控制台错误。
4. **预留接口结论**：`agricultural_development`、`farmer_life_services` 页面**未接入路由且无组件引用**（孤立代码），不影响当前 UI；如需启用再补桩。
5. **回归**：全量接口冒烟复测 **67/67 全 200**。

---

## 附录 J：B-lite 数据质量体检（2026-11-27）

脚本 [`db/audit_data_quality.sh`](zzys-migration-package/db/audit_data_quality.sh)，报告 `data-quality-report.txt`。结论：**结构/约束/编码健康**。

| 检查项 | 结果 |
|---|---|
| 表/行 | 38 张表、176 行、空表 8 张 |
| 外键孤儿 | **0**（9 个外键全部无孤儿） |
| 逻辑删除双轨 | **0** 张表同时含 `deleted` 与 `is_deleted`；已删行 0 |
| 序列 vs max(id) | **0** 落后（不会出现主键冲突） |
| 业务键重复 | **0**（username/id_card/householder_id_card/location_code/enterprise_code…） |
| 关键字段空值 | **0** |
| 中文乱码残留 | **0** |
| 人员检索视图 | 8 行；农户3/党员1/退役1/残疾1/老人1/留守1/家庭3 |

**8 张空表及建议**：`house`、`resident_info`、`residents`、`statistics`、`statistics_data`、`party_activity_attendance`、`sys_user_permissions`、`upload_file`。
- `residents`/`resident_info` 为旧表并行数据（主数据在 `household_registration`）；`party_activity_attendance` 无对应 UI。
- `house`、`statistics_data`、`sys_user_permissions`、`upload_file` 可按需补演示数据（房屋/统计/授权/文件），非数据缺陷。

---

## 附录 K：D 可观测 + E 交付打包（2026-11-27 完成）

**D 可观测/运维**
- 后端新增健康与指标：`GET /api/live`、`GET /api/ready`（含 DB 探测）、`GET /api/metrics`（Prometheus 文本：`zzys_up`、`zzys_db_up`、各表行数 `zzys_*_total`）。
- `docker-compose.yml`：backend/agent/frontend/openGauss **全部配置 healthcheck**，日志 `json-file` 轮转 `max-size=10m max-file=3`；当前 4 容器均 `healthy`。
- 运维脚本：`ops/healthcheck.sh`（健康检查+容器+指标，异常退出码）、`ops/backup.sh`（`gs_dump -F p` 导出 `zzys_db.sql` + 上传文件打包，已实测 219K）。

**E 交付打包**
- 镜像带版本标签：`zzys-backend:1.0.0`、`zzys-agent:1.0.0`、`zzys-frontend:1.0.0`，便于升级/回滚。
- 部署运维手册：`DEPLOY_OPS.md`（首次部署、日常运维、监控、升级回滚、迁移、常见问题）。
- `.gitignore`：忽略 `.env`、`data/`、`backups/`、`node_modules/`、日志等敏感/临时物。

**回归**：接口冒烟 **67/67 全 200**；4 容器全 healthy。

---

## 附录 L：C 性能与容量（2026-11-27）

脚本：`ops/perf_test.sh`（延迟/并发/索引/计划/前端体积）、`ops/perf_client.py`（多线程真实吞吐）；报告 `performance-report.txt`。

**单请求延迟（ms）**：/health 3.6、/users 12、/families 12、/disabled-person 15、person-search 21、/news/list 11、/statistics/population ~36（p95 124）、/village/dashboard ~166、login 84（bcrypt）。

**优化后吞吐（Python 多线程）**：/health **~1202 req/s**、/families ~293、person-search ~223、dashboard **~145（优化前 19，约 7.6×）**。

**已做优化**
- 补齐 **25 个索引**（`db/perf_indexes.sql`，总数 185→210）：覆盖人员检索视图 join（`id_card`/`id_number`）、`village_id`、账单 `family_id`、新闻分类等；`v_person_search` 计划代价 **71.78 → 8.69**。
- 后端 `--workers 4`（Dockerfile）。
- 数据看板加 **15s TTL 缓存**（降聚合压力；数据新鲜度 15s 可接受）。
- 前端 4.5MB，最大 `chunk-vendors` 462K，nginx gzip 已开。

**后续建议**：生产按 CPU 调 workers/连接池；看板缓存 TTL 可按业务调；前端可上 HTTP/2、CDN、路由懒加载；大数据量前先用真实数据复跑本基线。

---

## 附录 M：F 数据权限 / 审计 / 脱敏（2026-11-27 完成）

- **按村数据范围**：新增 `backend/app/scope.py`。非管理员（非 SUPER_ADMIN/ADMIN/TOWN_ADMIN）在通用档案 CRUD（列表/详情/增改删）、人员检索、账单（列表/统计/详情）按 `user.village_id` 过滤；无村绑定则 fail-closed 看不到数据。
- **敏感字段脱敏**：新增 `backend/app/mask.py`。非管理员响应中 `idCard/idNumber/householderIdCard/phone/familyPhone` 掩码（如 `330102********0012`、`136****5432`）；管理员明文。
- **操作审计**：`main.py` 新增 `AuditMiddleware`，所有 POST/PUT/DELETE（含登录）写 JSON 行到 `data/logs/audit.log`（`ts/user/method/path/status/ip`），已实测记录（21 行，含删除操作）。
- **验证**：`vempty`(村999) 档案/账单/检索均为 0 行；`vadmin`(村1001) 可见数据但身份证/电话已掩码；`admin` 明文；全量冒烟 **67/67**。
- **未覆盖（后续）**：部门维度范围、统计/看板聚合仍为全局（未按村隔离）、审计日志轮转/集中采集、字段级权限。

---

## 附录 N：功能增强包 v1（2026-11-27 完成）

1. **数据看板增强**：新增 `scope`（非管理员概览/账单按村隔离）、`partyStats`（党员/活动/党费）、`employmentStats`（岗位/申请）、`billSummary`（账单总览与收缴率）；缓存按范围键区分。
2. **AI 助手增强**：数据快照扩展（党员活动/党费/账单收缴率/岗位申请等）；新增**政策口径问答**（低保/医疗/养老/残疾/退役/乡村振兴）；**提示注入防护**；业务化建议问题；**报告 Word 导出**（后端 python-docx→base64，前端兼容下载）。
3. **通知实时化（SSE）**：新增 `GET /api/notifications/stream?token=`，前端 `notification` store 用 EventSource 实时刷新未读，保留 30s 轮询兜底。
4. **补齐空表 + 文件分类/版本**：新增 `db/seed-demo2.sql`（房屋2/统计3/权限1/文件1）；`upload_file` 增加 `category`、`version` 字段，支持上传分类、按分类筛选、`POST /uploadFile/{id}/new-version` 新版本上传。
5. **数据大屏 + 移动端**：新增 `/screen` 可视化大屏（KPI + 账单收缴条 + 党建/就业），响应式桌面/移动，浏览器实测 **0 报错**。

**验证**：全量冒烟 **67/67**、健康检查全 200；AI 回答“账单收缴率 33.3%（6/18）”与看板一致；SSE 推送 `{"unread":2}`；数据大屏桌面/移动截图见 `.p2_shots/data-screen-*.png`。
**说明/待完善**：看板**明细/分布类统计已按村隔离**（family/farmer/field/house/vehicle/enterprise/farm 等含 `village_id` 的表；残疾/老人等表无 `village_id`，仍为全员聚合）；文件版本目前只保留最新文件（无历史版本列表 UI）；全站移动端重点适配了大屏，其他页面为 Element Plus 原生响应式。

---

## 附录 O：三项收尾（文件版本 UI / 移动端 / 验收材料，2026-11-27）

1. **文件版本历史（含 UI）**：新增 `file_versions` 表；接口 `GET /uploadFile/{id}/versions`、`GET /uploadFile/versions/{vid}/download`、`POST /uploadFile/{id}/restore/{vid}`；上传/新版本自动写入版本记录；新增页面 **`/admin/file-versions`**（列表 + 版本历史弹窗 + 下载/恢复）。实测 v1→v2→恢复 v1 正常，页面 0 报错。
2. **全站移动端适配**：新增 `src/assets/responsive.css` 并在 `main.js` 全局引入（弹窗近全屏、表格横向滚动、表单/卡片/按钮触控优化）；Playwright 390px 实测 `/`、`/admin/users`、`/management-village` **无横向溢出、0 控制台错误**；数据大屏独立响应式。
3. **验收材料**：新增 [`验收演示脚本.md`](验收演示脚本.md)（5 分钟演示路径+预期+风险兜底）；截图包 `验收演示截图/`（10 张）；教程导出 Word：`系统使用教程-管理员版.docx`、`系统使用教程-普通用户版.docx`、`系统使用教程.docx`。
