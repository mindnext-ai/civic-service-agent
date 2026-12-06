# 数据库迁移（版本化）说明

本项目目前用 SQL 脚本管理结构（历史原因，无 Alembic）。生产改造建议：

- **基线（当前版本）**：
  - `db/gauss-schema.sql`（38 表 + 序列 + 索引 + 外键）
  - `db/gauss-view.sql`（人员检索视图）
  - `db/perf_indexes.sql`（性能索引，追加）
- **约定**：今后每次结构变更新增 `db/migrations/YYYYMMDD_描述.sql`，只做增量、可重复执行（IF NOT EXISTS / 幂等）。
- **应用顺序**：基线 → 历史增量（按文件名排序）。
- **建议**：正式项目迁移到 Alembic（SQLAlchemy 生态）或华为云 DRS/数据库结构管理工具，禁止直接改生产库。
- **迁移前**：先 `ops/backup.sh` 备份，再执行；迁移后跑 `db/audit_data_quality.sh` 校验。

示例：
```
db/migrations/20261201_add_audit_table.sql
```
