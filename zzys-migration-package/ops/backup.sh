#!/usr/bin/env bash
# 备份 openGauss（plain SQL，pg/gsql 可恢复）+ 上传文件。
# 用法：GS_PASSWORD=xxx bash ops/backup.sh
set -uo pipefail
export MSYS_NO_PATHCONV=1
PKG="$(cd "$(dirname "$0")/.." && pwd)"
if [ -z "${GS_PASSWORD:-}" ] && [ -f "$PKG/.env" ]; then
  GS_PASSWORD=$(grep -E '^GS_PASSWORD=' "$PKG/.env" | head -1 | cut -d= -f2-)
fi
: "${GS_PASSWORD:?需要 GS_PASSWORD（环境变量或 .env）}"
DB="${DB_NAME:-zzys_db}"
TS=$(date +%Y%m%d_%H%M%S)
OUT="$PKG/backups/$TS"
mkdir -p "$OUT"
ENVV=(-i -e GAUSSHOME=/usr/local/opengauss -e LD_LIBRARY_PATH=/usr/local/opengauss/lib -e PATH=/usr/local/opengauss/bin:/usr/bin:/bin)

echo "[backup] dump $DB -> $OUT/zzys_db.sql"
docker exec "${ENVV[@]}" zzys-opengauss gs_dump -U gaussdb -W "$GS_PASSWORD" -p 5432 -F p "$DB" \
  2> "$OUT/gs_dump.log" | grep -v '^gs_dump\[' > "$OUT/zzys_db.sql"
if [ "${PIPESTATUS[0]}" -ne 0 ]; then echo "[backup] gs_dump 失败:"; cat "$OUT/gs_dump.log"; exit 1; fi

if [ -d "$PKG/data/uploads" ]; then
  tar czf "$OUT/uploads.tar.gz" -C "$PKG/data" uploads 2>/dev/null && echo "[backup] uploads 已打包"
fi
echo "[backup] 完成: $OUT"
ls -lh "$OUT"
