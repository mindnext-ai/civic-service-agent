# 部署与运维手册（智政云枢 · openGauss + FastAPI）

## 1. 组成与端口
| 服务 | 容器 | 端口 | 说明 |
|---|---|---|---|
| openGauss 5.0.0 | zzys-opengauss | 5432 | PG 兼容模式；`password_encryption_type=0`+pg_hba md5 |
| FastAPI 后端 | zzys-backend | 8080 | `/api` 前缀，`/api/health`、`/api/ready`、`/api/metrics` |
| 智能 Agent | zzys-agent | 8000 | OpenAI 兼容大模型（当前 Agnes `agnes-3.0-flash`） |
| 前端 Nginx | zzys-frontend | 80 | `/api/`→backend，`/agent/`→agent，SPA history |

## 2. 首次部署
```bash
# 0) 前置：Docker Desktop 必须以管理员运行（WSL 数据盘挂载需要权限）
cd zzys-migration-package
cp .env.example .env         # 填写 GS_PASSWORD / DATABASE_URL / JWT_SECRET / DEEPSEEK_* 
docker compose up -d opengauss
# 初始化数据库（建库+导入+授权+校验）
APP_PASSWORD='<同DATABASE_URL口令>' OG_CONTAINER=zzys-opengauss bash db/init.sh
docker compose up -d          # 启动 backend/agent/frontend
```
默认账号：`admin / <ADMIN_PASSWORD>`（`admin2` 已停用；如需启用请用 `/api/auth/hash` 重置口令后改为 ACTIVE）。

## 3. 日常运维
```bash
bash ops/healthcheck.sh                 # 健康检查 + 指标
GS_PASSWORD=xxx bash ops/backup.sh      # 备份库+上传文件到 backups/<时间戳>/
docker compose logs -f backend          # 日志(json-file 轮转 10m×3)
docker compose ps
```

## 4. 监控/指标
- Prometheus 文本指标：`GET /api/metrics`（`zzys_up`、`zzys_db_up`、各表行数）。
- 就绪/存活：`GET /api/ready`、`GET /api/live`；Agent `GET :8000/health/`。
- 建议接入 Prometheus + Grafana，并对 `/api/ready`、`zzys_db_up`、Agnes 调用失败率告警。
- **操作审计日志**：`data/logs/audit.log`（JSON 行，记录所有 POST/PUT/DELETE 与登录的 user/path/status/ip），建议接入日志采集并定期归档。

## 5. 升级/回滚
- 镜像带版本标签（`zzys-backend:1.0.0` 等）；升级时改 compose 的 image tag 后 `up -d`。
- 回滚：改回旧 tag `docker compose up -d`；数据库变更前先用 backup.sh 备份。

## 6. 数据与迁移
- 建库脚本：`db/gauss-schema.sql`（38表）、`db/gauss-data.fixed.sql`（种子，已修编码）、`db/seed-minimal.sql`、`db/seed-demo.sql`、`db/gauss-view.sql`、`db/gauss-fk.sql`。
- 一键初始化：`db/init.sh`（Linux）/`db/init.ps1`（Windows），含外键顺序处理。
- 数据质量体检：`bash db/audit_data_quality.sh`。
- 上真实旧库：用华为云 DRS 或脚本迁移 MySQL→GaussDB，迁移后跑一次审计与对账。

## 7. 常见问题
- **Docker 引擎启动失败 / E_ACCESSDENIED**：Docker Desktop 需“以管理员身份运行”（其 WSL 数据盘挂载需要特权）。
- **登录 401 / 连不上库**：确认 openGauss `password_encryption_type=0`、pg_hba 为 `md5`，`DATABASE_URL` 用 `opengauss+psycopg2`。
- **AI 助手 502**：检查 `.env` 的 `DEEPSEEK_API_KEY`/`DEEPSEEK_BASE_URL`/`DEEPSEEK_MODEL` 与 Agnes 余额。
- **页面闪屏**：轮播接口已公开；前端 401 已加“登录页不跳转”保护。
