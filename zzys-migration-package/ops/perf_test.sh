#!/usr/bin/env bash
# Performance / capacity baseline for zzys system. Read-only (except none).
set -uo pipefail
export MSYS_NO_PATHCONV=1
B=http://localhost:8080/api
OUT="/e/Desktop/huawei-yushu-agent/performance-report.txt"
: > "$OUT"
say(){ echo "$@" | tee -a "$OUT"; }

PW="${GS_PASSWORD:-$(grep -E '^GS_PASSWORD=' "$(dirname "$0")/../.env" 2>/dev/null | cut -d= -f2-)}"
[ -n "$PW" ] || { echo "set GS_PASSWORD (env or .env)"; exit 1; }
DB=zzys_db
ENVV=(-i -e GAUSSHOME=/usr/local/opengauss -e LD_LIBRARY_PATH=/usr/local/opengauss/lib -e PATH=/usr/local/opengauss/bin:/usr/bin:/bin)
q(){ docker exec "${ENVV[@]}" zzys-opengauss gsql -d "$DB" -p 5432 -U gaussdb -W "$PW" -t -A -c "$1" 2>&1 | sed 's/[[:space:]]*$//'; }

TOKEN=$(curl -s -m 10 -X POST $B/auth/login -H 'Content-Type: application/json' -d '{"username":"admin","password":"<ADMIN_PASSWORD>"}' | sed -n 's/.*"token":"\([^"]*\)".*/\1/p')
H="Authorization: Bearer $TOKEN"
say "============ 性能基线 $(date '+%Y-%m-%d %H:%M:%S') ============"
say "登录 token: ${#TOKEN} chars"

ms(){ awk -v t="$1" 'BEGIN{printf "%.1f", t*1000}'; }

measure(){ # name method path data N
  local name="$1" method="$2" path="$3" data="$4" n="${5:-15}" i t times=()
  for i in $(seq 1 "$n"); do
    if [ "$method" = "POST" ]; then
      t=$(curl -s -o /dev/null -w '%{time_total}' -X POST -H "$H" -H 'Content-Type: application/json' -d "$data" "$B$path")
    else
      t=$(curl -s -o /dev/null -w '%{time_total}' -H "$H" "$B$path")
    fi
    times+=("$(ms "$t")")
  done
  printf '%s\n' "${times[@]}" | sort -n > /tmp/t.$$
  local avg max p95
  avg=$(awk '{s+=$1} END{printf "%.1f", s/NR}' /tmp/t.$$)
  max=$(tail -1 /tmp/t.$$)
  p95=$(awk '{a[NR]=$1} END{idx=int(NR*0.95+0.999); if(idx<1)idx=1; if(idx>NR)idx=NR; printf "%.1f", a[idx]}' /tmp/t.$$)
  printf '  %-42s avg=%-7s p95=%-7s max=%-7s (n=%s ms)\n' "$name" "$avg" "$p95" "$max" "$n" | tee -a "$OUT"
  rm -f /tmp/t.$$
}

say ""
say "---- 1) 单请求延迟（15 次）----"
measure "GET  /health" GET "/health" "" 15
measure "POST /auth/login" POST "/auth/login" '{"username":"admin","password":"<ADMIN_PASSWORD>"}' 10
measure "GET  /users" GET "/users?page=0&size=10" "" 15
measure "GET  /families" GET "/families?page=1&pageSize=10" "" 15
measure "GET  /disabled-person" GET "/disabled-person?page=1&pageSize=10" "" 15
measure "POST /village/person-search/search" POST "/village/person-search/search" '{"page":1,"pageSize":10}' 15
measure "GET  /village/dashboard" GET "/village/dashboard" "" 10
measure "GET  /statistics/population" GET "/statistics/population" "" 15
measure "GET  /news/list" GET "/news/list?page=1&size=10" "" 15

say ""
say "---- 2) 并发测试（20 并发 × 50 请求）----"
conc(){ # name method path data
  local name="$1" method="$2" path="$3" data="$4" P=20 C=50 start end wall
  start=$(date +%s.%N)
  if [ "$method" = "POST" ]; then
    export H DRURL="$B$path" DRDATA="$data"
    seq 1 $C | xargs -P $P -I{} sh -c 'curl -s -o /dev/null -w "%{http_code}\n" -X POST -H "$H" -H "Content-Type: application/json" -d "$DRDATA" "$DRURL"' > /tmp/conc.$$
  else
    export H DRURL="$B$path"
    seq 1 $C | xargs -P $P -I{} sh -c 'curl -s -o /dev/null -w "%{http_code}\n" -H "$H" "$DRURL"' > /tmp/conc.$$
  fi
  end=$(date +%s.%N)
  wall=$(awk -v s=$start -v e=$end 'BEGIN{printf "%.2f", e-s}')
  ok=$(grep -c '^200' /tmp/conc.$$ 2>/dev/null || echo 0)
  printf '  %-42s %s/%s ok, wall=%ss, ~%.0f req/s\n' "$name" "$ok" "$C" "$wall" "$(awk -v c=$C -v w=$wall 'BEGIN{if(w>0)print c/w; else print 0}')" | tee -a "$OUT"
  rm -f /tmp/conc.$$
}
conc "GET  /health" GET "/health" ""
conc "POST /village/person-search/search" POST "/village/person-search/search" '{"page":1,"pageSize":10}'

say ""
say "---- 3) 数据库索引审计 ----"
IDX=$(q "SELECT count(*) FROM pg_indexes WHERE schemaname='public';")
say "  索引总数: $IDX"
chkid(){ local t=$1 c=$2 n; n=$(q "SELECT count(*) FROM pg_indexes WHERE schemaname='public' AND tablename='$t' AND indexdef LIKE '%$c%';"); printf '  %-26s %-20s 索引:%s\n' "$t" "$c" "$n" | tee -a "$OUT"; }
chkid household_registration id_card
chkid household_registration village_id
chkid family village_id
chkid farmer id_card
chkid farmer village_id
chkid field village_id
chkid field farmer_id
chkid sys_users username
chkid sys_news category
chkid sys_notifications user_id
chkid sys_tasks assignee_id
chkid login_logs user_id
chkid job_application job_post_id

say ""
say "---- 4) 人员检索视图执行计划 ----"
q "EXPLAIN ANALYZE SELECT * FROM v_person_search LIMIT 20;" | head -n 15 | tee -a "$OUT"

say ""
say "---- 5) 前端资源体积 / gzip ----"
docker exec zzys-frontend sh -c "du -sh /usr/share/nginx/html 2>/dev/null; echo '--- top js ---'; ls -lhS /usr/share/nginx/html/static/js 2>/dev/null | head -5; echo '--- top css ---'; ls -lhS /usr/share/nginx/html/static/css 2>/dev/null | head -3" 2>&1 | tee -a "$OUT"
raw=$(curl -s -o /dev/null -w '%{size_download}' http://localhost/static/js/ 2>/dev/null || echo 0)
say "  index.html 原始大小: $(curl -s -o /dev/null -w '%{size_download}' http://localhost/)"
say "  index.html gzip 大小: $(curl -s -o /dev/null -w '%{size_download}' -H 'Accept-Encoding: gzip' http://localhost/)"
say ""
say "============ 性能基线完成 ============"
say "报告: $OUT"
