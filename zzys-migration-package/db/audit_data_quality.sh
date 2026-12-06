#!/usr/bin/env bash
# Data-quality audit for zzys_db (openGauss). Read-only.
set -uo pipefail
DB=zzys_db
PW="${GS_PASSWORD:-$(grep -E '^GS_PASSWORD=' "$(dirname "$0")/../.env" 2>/dev/null | cut -d= -f2-)}"
[ -n "$PW" ] || { echo "set GS_PASSWORD (env or .env)"; exit 1; }
ENVV=(-i -e GAUSSHOME=/usr/local/opengauss -e LD_LIBRARY_PATH=/usr/local/opengauss/lib -e PATH=/usr/local/opengauss/bin:/usr/bin:/bin)
OUT="/e/Desktop/huawei-yushu-agent/data-quality-report.txt"
: > "$OUT"

q() { docker exec "${ENVV[@]}" zzys-opengauss gsql -d "$DB" -p 5432 -U gaussdb -W "$PW" -t -A -v ON_ERROR_STOP=1 -c "$1" 2>&1 | sed 's/[[:space:]]*$//'; }
say() { echo "$@" | tee -a "$OUT"; }

say "==================== 智政云枢 数据质量体检报告 ===================="
say "时间: $(date '+%Y-%m-%d %H:%M:%S')   数据库: $DB"
say ""

say "---- 1) 各表行数 ----"
TABLES=$(q "SELECT table_name FROM information_schema.tables WHERE table_schema='public' AND table_type='BASE TABLE' ORDER BY table_name;")
EMPTY=0; TOTAL_T=0; TOTAL_ROWS=0
for t in $TABLES; do
  c=$(q "SELECT count(*) FROM \"$t\";")
  TOTAL_T=$((TOTAL_T+1)); TOTAL_ROWS=$((TOTAL_ROWS+c))
  [ "$c" = "0" ] && EMPTY=$((EMPTY+1))
  printf '  %-32s %s\n' "$t" "$c" | tee -a "$OUT"
done
say "  合计: 表 $TOTAL_T 张, 行 $TOTAL_ROWS, 空表 $EMPTY 张"

say ""
say "---- 2) 外键孤儿检查（应为 0）----"
ORPHAN_TOTAL=0
check_fk() { # child childcol parent parentcol
  n=$(q "SELECT count(*) FROM \"$1\" c LEFT JOIN \"$3\" p ON c.\"$2\"=p.\"$4\" WHERE c.\"$2\" IS NOT NULL AND p.\"$4\" IS NULL;")
  ORPHAN_TOTAL=$((ORPHAN_TOTAL+n))
  printf '  %-28s -> %-16s : %s\n' "$1.$2" "$3" "$n" | tee -a "$OUT"
}
check_fk job_application job_post_id job_post id
check_fk heating_fee_bill family_id family id
check_fk land_contract_fee_bill family_id family id
check_fk land_irrigation_fee_bill family_id family id
check_fk medical_fee_bill family_id family id
check_fk party_activity_attendance activity_id party_activity id
check_fk party_dues_payment member_id party_member id
check_fk sanitary_fee_bill family_id family id
check_fk water_fee_bill family_id family id
say "  孤儿合计: $ORPHAN_TOTAL"

say ""
say "---- 3) 逻辑删除双轨（is_deleted / deleted）----"
BOTH=0
COLS=$(q "SELECT table_name||'|'||column_name FROM information_schema.columns WHERE table_schema='public' AND column_name IN ('is_deleted','deleted') ORDER BY table_name, column_name;")
for line in $COLS; do
  t=${line%%|*}; col=${line##*|}
  n=$(q "SELECT count(*) FROM \"$t\" WHERE \"$col\"::text IN ('1','true','t');")
  printf '  %-30s %-10s 已删除行: %s\n' "$t" "$col" "$n" | tee -a "$OUT"
done
BOTH=$(q "SELECT count(*) FROM (SELECT table_name FROM information_schema.columns WHERE table_schema='public' AND column_name IN ('is_deleted','deleted') GROUP BY table_name HAVING count(DISTINCT column_name)>1) x;")
say "  同时存在两列的“双轨表”数量（应为 0）: $BOTH"

say ""
say "---- 4) 序列 vs max(id) 一致性（last_value 应 >= max(id)）----"
SEQ_ISSUE=0
for t in $TABLES; do
  seq="${t}_id_seq"
  has=$(q "SELECT count(*) FROM pg_class WHERE relname='$seq' AND relkind='S';")
  [ "$has" != "1" ] && continue
  lv=$(q "SELECT last_value FROM \"$seq\";")
  mx=$(q "SELECT COALESCE(MAX(id),0) FROM \"$t\";")
  if [ "$lv" -lt "$mx" ] 2>/dev/null; then
    SEQ_ISSUE=$((SEQ_ISSUE+1)); printf '  MISMATCH %-28s seq=%s max=%s\n' "$t" "$lv" "$mx" | tee -a "$OUT"
  fi
done
say "  序列落后数量: $SEQ_ISSUE"

say ""
say "---- 5) 业务键重复检查（应为 0）----"
DUP_TOTAL=0
dup() { n=$(q "SELECT count(*) FROM (SELECT \"$2\" FROM \"$1\" WHERE \"$2\" IS NOT NULL AND \"$2\"<>'' GROUP BY \"$2\" HAVING count(*)>1) x;"); DUP_TOTAL=$((DUP_TOTAL+n)); printf '  %-30s %-22s 重复键组: %s\n' "$1" "$2" "$n" | tee -a "$OUT"; }
dup sys_users username
dup household_registration id_card
dup family householder_id_card
dup farmer id_card
dup field location_code
dup enterprise enterprise_code
dup party_member id_card
say "  重复键组合计: $DUP_TOTAL"

say ""
say "---- 6) 关键字段空值检查 ----"
NULL_ISSUE=0
nullchk() { n=$(q "SELECT count(*) FROM \"$1\" WHERE \"$2\" IS NULL OR \"$2\"='';"); NULL_ISSUE=$((NULL_ISSUE+n)); printf '  %-30s %-16s 空值: %s\n' "$1" "$2" "$n" | tee -a "$OUT"; }
nullchk household_registration name
nullchk household_registration id_card
nullchk family family_name
nullchk family householder_id_card
nullchk farmer farmer_name
nullchk field field_name
nullchk sys_users username
say "  空值合计: $NULL_ISSUE"

say ""
say "---- 7) 中文乱码残留检查（应全部 0）----"
MOJI=0
moji() { n=$(q "SELECT count(*) FROM \"$1\" WHERE \"$2\" LIKE '%å%' OR \"$2\" LIKE '%æ%' OR \"$2\" LIKE '%ç%' OR \"$2\" LIKE '%è%';"); MOJI=$((MOJI+n)); printf '  %-30s %-14s 疑似乱码: %s\n' "$1" "$2" "$n" | tee -a "$OUT"; }
moji disabled_person name
moji elderly name
moji household_registration name
moji party_member name
moji enterprise name
moji sys_users real_name
say "  乱码合计: $MOJI"

say ""
say "---- 8) 人员检索视图覆盖 ----"
say "  v_person_search 总数: $(q 'SELECT count(*) FROM v_person_search;')"
for pair in "farmer_name 农户" "party_member_name 党员" "veteran_name 退役军人" "disabled_name 残疾" "elderly_name 老人" "child_name 留守" "family_name 家庭"; do
  col=${pair%% *}; label=${pair##* }
  n=$(q "SELECT count(*) FROM v_person_search WHERE \"$col\" IS NOT NULL;")
  printf '  %-20s(%s): %s\n' "$col" "$label" "$n" | tee -a "$OUT"
done

say ""
say "==================== 体检完成 ===================="
say "汇总: 表=$TOTAL_T 行=$TOTAL_ROWS 空表=$EMPTY 外键孤儿=$ORPHAN_TOTAL 双轨表=$BOTH 序列落后=$SEQ_ISSUE 重复键组=$DUP_TOTAL 空值=$NULL_ISSUE 乱码=$MOJI"
say "报告文件: $OUT"
