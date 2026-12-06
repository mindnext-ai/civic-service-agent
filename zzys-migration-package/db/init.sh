#!/usr/bin/env bash
# ---------------------------------------------------------------------------
# 智政云枢 · openGauss 一键初始化（建库 + 导入 + 授权 + 校验）
#
# 前置（openGauss 服务端设置，必须）：
#   password_encryption_type = 0        # 让 psycopg2 能以 md5 连接
#   pg_hba.conf 对应用户规则为 md5
#   （enmotech/opengauss 镜像通常已是 md5；若改过请重载生效）
#
# 用法 A：在装了 gsql 客户端的机器上直连
#   APP_PASSWORD='强口令' OG_HOST=127.0.0.1 OG_PORT=5432 \
#   OG_ADMIN_USER=gaussdb OG_ADMIN_PASSWORD='管理员口令' bash db/init.sh
#
# 用法 B：通过 docker exec 在容器内执行（宿主无需 gsql，SQL 经 stdin 送入）
#   APP_PASSWORD='强口令' OG_CONTAINER=zzys-opengauss bash db/init.sh
#
# 可用环境变量：
#   DB_NAME(zzys_db) APP_USER(zzys_app) APP_PASSWORD(必填)
#   OG_ADMIN_USER(gaussdb) OG_ADMIN_PASSWORD() OG_HOST(127.0.0.1) OG_PORT(5432)
#   OG_CONTAINER() GSQL_BIN(gsql)
# ---------------------------------------------------------------------------
set -euo pipefail

HERE="$(cd "$(dirname "$0")" && pwd)"

DB_NAME="${DB_NAME:-zzys_db}"
APP_USER="${APP_USER:-zzys_app}"
APP_PASSWORD="${APP_PASSWORD:?APP_PASSWORD 必填}"
OG_ADMIN_USER="${OG_ADMIN_USER:-gaussdb}"
OG_ADMIN_PASSWORD="${OG_ADMIN_PASSWORD:-}"
OG_HOST="${OG_HOST:-127.0.0.1}"
OG_PORT="${OG_PORT:-5432}"
OG_CONTAINER="${OG_CONTAINER:-}"
GSQL_BIN="${GSQL_BIN:-gsql}"

log() { printf '\n[init] %s\n' "$*"; }

# ---- 组装连接参数 ----
if [ -n "$OG_CONTAINER" ]; then
  BASE=(docker exec -i -e GAUSSHOME=/usr/local/opengauss -e LD_LIBRARY_PATH=/usr/local/opengauss/lib -e PATH=/usr/local/opengauss/bin:/usr/bin:/bin "$OG_CONTAINER" "$GSQL_BIN")
  CONN=(-U "$OG_ADMIN_USER" -p "$OG_PORT")
  [ -n "$OG_ADMIN_PASSWORD" ] && CONN+=(-W "$OG_ADMIN_PASSWORD")
else
  BASE=("$GSQL_BIN")
  CONN=(-h "$OG_HOST" -p "$OG_PORT" -U "$OG_ADMIN_USER")
  [ -n "$OG_ADMIN_PASSWORD" ] && CONN+=(-W "$OG_ADMIN_PASSWORD")
fi

sql_run() {  # sql_run <db> <sql>
  local db="$1"; shift
  "${BASE[@]}" "${CONN[@]}" -d "$db" -v ON_ERROR_STOP=1 -c "$*"
}
file_run() {  # file_run <db> <file>
  local db="$1" f="$2"
  "${BASE[@]}" "${CONN[@]}" -d "$db" -v ON_ERROR_STOP=1 < "$f"
}
q() {  # q <db> <sql>  -> 单值
  local db="$1"; shift
  "${BASE[@]}" "${CONN[@]}" -d "$db" -t -A -v ON_ERROR_STOP=1 -c "$*" | tr -d '[:space:]'
}

# ---- 等待数据库就绪 ----
log "等待 openGauss 就绪 ..."
ok=""
for i in $(seq 1 60); do
  if sql_run postgres "SELECT 1" >/dev/null 2>&1; then ok="1"; break; fi
  sleep 2
done
[ -n "$ok" ] || { echo "openGauss 未就绪（60x2s 超时）"; exit 1; }

# ---- 角色 ----
log "确保应用角色 $APP_USER 存在"
if [ "$(q postgres "SELECT 1 FROM pg_roles WHERE rolname='$APP_USER'" || true)" != "1" ]; then
  sql_run postgres "CREATE ROLE $APP_USER LOGIN PASSWORD '$APP_PASSWORD';"
else
  sql_run postgres "ALTER ROLE $APP_USER WITH PASSWORD '$APP_PASSWORD';"
fi

# ---- 数据库（PG 兼容模式） ----
log "确保数据库 $DB_NAME 存在（DBCOMPATIBILITY 'PG'，owner=$APP_USER）"
if [ "$(q postgres "SELECT 1 FROM pg_database WHERE datname='$DB_NAME'" || true)" != "1" ]; then
  sql_run postgres "CREATE DATABASE $DB_NAME WITH DBCOMPATIBILITY 'PG' OWNER $APP_USER;"
fi

# ---- 导入顺序：结构 -> 数据 -> 最小主数据 -> 视图 ----
NEED_FIX=""
SCHEMA="$HERE/gauss-schema.sql"
DATA_FIXED="$HERE/gauss-data.fixed.sql"
DATA_RAW="$HERE/gauss-data.sql"
SEED="$HERE/seed-minimal.sql"
VIEW="$HERE/gauss-view.sql"
FK="$HERE/gauss-fk.sql"
REINIT="${REINIT:-0}"

if [ "$REINIT" != "1" ] && \
   [ "$(q "$DB_NAME" "SELECT count(*) FROM information_schema.tables WHERE table_schema='public' AND table_name='sys_users'" || true)" = "1" ]; then
  log "检测到已初始化（sys_users 已存在），跳过导入；如需重建请设 REINIT=1 或先删库"
else
  log "导入表结构 gauss-schema.sql"
  file_run "$DB_NAME" "$SCHEMA"

  # 导入数据前临时移除外键，避免 data 文件中先插入子表导致的 FK 顺序问题
  log "临时移除外键"
  sql_run "$DB_NAME" "ALTER TABLE heating_fee_bill DROP CONSTRAINT IF EXISTS heating_fee_bill_ibfk_1;
ALTER TABLE job_application DROP CONSTRAINT IF EXISTS fk_application_job_post;
ALTER TABLE land_contract_fee_bill DROP CONSTRAINT IF EXISTS land_contract_fee_bill_ibfk_1;
ALTER TABLE land_irrigation_fee_bill DROP CONSTRAINT IF EXISTS land_irrigation_fee_bill_ibfk_1;
ALTER TABLE medical_fee_bill DROP CONSTRAINT IF EXISTS medical_fee_bill_ibfk_1;
ALTER TABLE party_activity_attendance DROP CONSTRAINT IF EXISTS party_activity_attendance_ibfk_1;
ALTER TABLE party_dues_payment DROP CONSTRAINT IF EXISTS party_dues_payment_ibfk_1;
ALTER TABLE sanitary_fee_bill DROP CONSTRAINT IF EXISTS sanitary_fee_bill_ibfk_1;
ALTER TABLE water_fee_bill DROP CONSTRAINT IF EXISTS water_fee_bill_ibfk_1;" >/dev/null

  if [ -f "$DATA_FIXED" ]; then
    log "导入种子数据 gauss-data.fixed.sql（已修复中文编码）"
    file_run "$DB_NAME" "$DATA_FIXED"
  else
    log "警告：未找到 gauss-data.fixed.sql，回退导入 gauss-data.sql（仍为乱码）"
    file_run "$DB_NAME" "$DATA_RAW"
    NEED_FIX="1"
  fi

  log "导入最小主数据 seed-minimal.sql（部门/村/家庭/农户/农田/户籍）"
  file_run "$DB_NAME" "$SEED"

  log "创建人员检索视图 gauss-view.sql"
  file_run "$DB_NAME" "$VIEW"

  if [ -f "$FK" ]; then
    log "重建外键 gauss-fk.sql"
    file_run "$DB_NAME" "$FK"
  fi
fi

# ---- 授权（导入以 admin 身份执行，需把对象权限授予应用用户） ----
log "授予 $APP_USER 对 public 下对象的使用权"
sql_run "$DB_NAME" "GRANT ALL ON SCHEMA public TO $APP_USER;"
sql_run "$DB_NAME" "GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO $APP_USER;"
sql_run "$DB_NAME" "GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO $APP_USER;"
sql_run "$DB_NAME" "ALTER DEFAULT PRIVILEGES IN SCHEMA public GRANT ALL ON TABLES TO $APP_USER;"
sql_run "$DB_NAME" "ALTER DEFAULT PRIVILEGES IN SCHEMA public GRANT ALL ON SEQUENCES TO $APP_USER;"

# ---- 校验 ----
log "校验关键表行数"
sql_run "$DB_NAME" "SELECT 'sys_users' AS t, count(*) AS c FROM sys_users
 UNION ALL SELECT 'village_info', count(*) FROM village_info
 UNION ALL SELECT 'sys_departments', count(*) FROM sys_departments
 UNION ALL SELECT 'household_registration', count(*) FROM household_registration
 UNION ALL SELECT 'family', count(*) FROM family
 UNION ALL SELECT 'farmer', count(*) FROM farmer
 UNION ALL SELECT 'field', count(*) FROM field
 UNION ALL SELECT 'disabled_person', count(*) FROM disabled_person
 UNION ALL SELECT 'party_member', count(*) FROM party_member
 UNION ALL SELECT 'veteran', count(*) FROM veteran;"
log "人员检索视图行数"
sql_run "$DB_NAME" "SELECT count(*) AS v_person_search_rows FROM v_person_search;"

if [ -n "$NEED_FIX" ]; then
  log "注意：本次用了乱码版数据，请在能连库的环境执行 tools/fix_encoding.py 修复中文"
fi

log "完成。数据库=$DB_NAME 应用用户=$APP_USER"
log "默认管理员：admin / <ADMIN_PASSWORD>（admin2 口令未知，建议用 GET /api/auth/hash?password=新密码 生成散列后 UPDATE sys_users 重置）"
