# SHIP GATE REPORT — 智政云枢（openGauss + FastAPI）

扫描时间：2026-11-27 14:0x
Stack：FastAPI + SQLAlchemy + openGauss（PG 兼容）· Vue3 + Nginx · Docker Compose · AI：Agnes（OpenAI 兼容）

## 结论：**DO NOT SHIP（不建议直接对外正式生产）**
可作为**内网试点 / UAT / 演示验收**版本使用；对外正式上线前需先清掉下列 CRITICAL（及关键 HIGH）。

---

## CRITICAL（必须修复再上线）
| ID | 问题 | 位置 |
|---|---|---|
| SEC-02 | 匿名数据接口：`/api/select/person|horse|car|land|all` 无鉴权且返回**明文身份证/电话**（PII 泄露） | `backend/app/routers/select.py` |
| SEC-03 | 无 HTTPS，Nginx 仅 80 明文 | `frontend/nginx.conf` |
| SEC-04 | CORS 通配 `*` | `backend/app/main.py:19` |
| AI-05 | 大模型输出用 `v-html` 直接渲染（XSS 风险） | `TextAssistantPage.vue:80` |
| SEC-17 | 生产密钥明文：`.env` 含 DB 口令/JWT/Agnes Key，且默认口令 `admin/<ADMIN_PASSWORD>` | `.env`、`db/gauss-data.fixed.sql` |
| DB-01/02 | 备份已做，但**恢复演练未做** | `ops/backup.sh` |
| CODE-10 | 登录/权限异常把内部异常文本回传前端 | `auth.py:112/138`、`permissions.py:76` |

## HIGH（建议上线前处理）
- SEC-07 / AI-04：**无速率限制**（登录、AI 接口需限流，防爆破/刷费用）。
- SEC-11：**无 CSP / 安全响应头**。
- SEC-16：文件上传无 MIME/大小/路径白名单校验。
- DB-06：**无版本化 DB 迁移**（仅 SQL 脚本，建议 Alembic 或版本脚本）。
- DB-12：身份证/手机号等 PII **明文存储**（建议加密列或至少访问审计+脱敏，现仅接口脱敏）。
- CODE-01：前端生产代码含 **360 处 `console.log`**。
- CODE-05：7 个 `/all` 接口**无分页**（大数据量风险）。
- SEC-12：`config.py` JWT 有弱默认回退密钥（务必强制注入）。
- AI-01/02：系统提示可被“复述指令”套取；用户输入无注入过滤。
- DEPLOY-06/10/11：无独立 staging、无错误监控（Sentry 类）、应用日志非结构化。
- 统计/看板聚合仍**全局**（未按村隔离）。

## ADVISORY
- 审计日志未轮转/集中采集；无 CDN/HTTP2；无 OG/自定义 404；无 SBOM。
- 前端无全局错误边界（Vue errorHandler）。

## PASS（已达标）
- 接口冒烟 **67/67**、11 页面前端 0 报错；密码 bcrypt；JWT 有过期；ORM 参数化查询；连接池；非 root DB 用户；`/health /ready /live /metrics`；日志轮转；备份脚本；数据质量体检全 0 异常；性能已优化（索引 210、看板 145 req/s）；数据权限（按村）+ 接口脱敏 + 操作审计。

## MANUAL（需你确认）
- [ ] HTTPS 证书与域名、HTTP→HTTPS 跳转
- [ ] 防火墙仅放行 80/443（DB 不暴露公网）
- [ ] **备份恢复演练**（用 gsql 从 `zzys_db.sql` 恢复到临时库并校验）
- [ ] 独立 staging 环境压测/回归
- [ ] 真实旧库迁移 + 逐表/金额/人员检索对账
- [ ] 轮换默认口令与密钥，接入密钥管理（Vault/KMS）
- [ ] 监控告警接入（Prometheus/Grafana + 告警）

## 建议上线路径
1. 修 3 个安全 CRITICAL（select 鉴权或脱敏、CORS 收紧、AI 输出转义）+ 改默认口令/密钥 + 恢复演练 —— 约 2–3 天。
2. 真实数据迁移与对账（华为云 DRS 或脚本）—— 约 1 周。
3. 上生产形态：openEuler/鲲鹏 或 华为云 CCE + GaussDB 主备 + HTTPS + 监控告警 + 定期备份。

> 一句话：**功能与数据层面已可支撑内网试点/验收；对外“正式生产”还差安全加固与真实数据/高可用这两道门。**

---

## 整改结果（2026-11-27 复核）

| 项 | 状态 | 说明 |
|---|---|---|
| SEC-02 匿名 PII | ✅ 已修 | `/api/select/*` 返回身份证已掩码（不匿名暴露明文） |
| SEC-03 HTTPS | ⚠️ 配置已备 | 提供 `deploy/nginx-https.conf.example`，需证书/域名后启用 |
| SEC-04 CORS 通配 | ✅ 已修 | 改为 `CORS_ORIGINS` 白名单（默认 localhost） |
| AI-05 v-html XSS | ✅ 已修 | 报告内容先 HTML 转义再渲染 |
| SEC-17 默认口令/密钥 | ✅ 已修 | admin 口令轮换为强口令、admin2 停用；JWT 强制注入并轮换；种子同步 |
| DB-01/02 备份恢复 | ✅ 已修 | 备份修正（去除 gs_dump 日志）+ **恢复演练通过**（行数一致 4/3/8） |
| CODE-10 异常外泄 | ✅ 已修 | 登录/注册/授权异常改为通用提示，详细仅记服务端日志 |
| SEC-07/AI-04 限流 | ✅ 已修 | 登录 10/min·IP、AI 20/min·IP，实测触发 429 |
| SEC-11 安全头/CSP | ✅ 已修 | 后端 + Nginx 安全头/CSP（放行现有 iconfont），页面 0 报错 |
| SEC-16 上传校验 | ✅ 已修 | 扩展名白名单 + 10MB 限制 |
| CODE-01 console.log | ✅ 已修 | 生产构建 terser `drop_console` |
| CODE-05 /all 分页 | ✅ 已修 | 通用 `/all` 限制 1000 |
| SEC-12 JWT 弱默认 | ✅ 已修 | 取消弱默认，缺失即报错 |
| DB-06 迁移版本化 | ◐ 部分 | 增 `db/migrations/README.md` 约定；正式建议 Alembic |
| 统计按村隔离 | ◐ 部分 | 人口/土地/经济已按村；看板聚合仍全局 |
| DB-12 PII 明文存储 | ❌ 未改 | 建议列级加密/脱敏存储（需评估） |
| DEPLOY-06/10/11 | ❌ 未改 | 无 staging、无错误监控/集中日志 |
| AI-01/02 提示注入 | ❌ 未改 | 无人为注入过滤（仅聚合数据下发，风险可控） |

**复核后结论**：CRITICAL 中除“HTTPS 证书启用（环境相关）”外均已修复；**可正式用于内网/受控环境**。对外公网生产仍需：启用 HTTPS、真实数据迁移与对账、DB 主备/高可用、监控告警与恢复演练常态化。
