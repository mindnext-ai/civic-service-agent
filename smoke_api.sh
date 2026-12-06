#!/usr/bin/env bash
# Full API smoke for zzys-backend (FastAPI). Prints: RESULT <HTTP> <bodycode> <METHOD> <path>
B=http://localhost:8080/api
ADMIN_PASSWORD="${ADMIN_PASSWORD:?set ADMIN_PASSWORD env}"
TOKEN=$(curl -s -m 10 -X POST $B/auth/login -H 'Content-Type: application/json' \
  -d "{\"username\":\"admin\",\"password\":\"$ADMIN_PASSWORD\"}" | sed -n 's/.*"token":"\([^"]*\)".*/\1/p')
if [ -z "$TOKEN" ]; then echo "LOGIN_FAILED"; exit 1; fi
H="Authorization: Bearer $TOKEN"
OUT=/e/Desktop/huawei-yushu-agent/smoke_results.txt
: > "$OUT"

hit(){ # method path [data]
  local method="$1" path="$2" data="$3" out body code bc
  if [ -n "$data" ]; then
    out=$(curl -s -m 20 -X "$method" -H "$H" -H 'Content-Type: application/json' -d "$data" -w $'\n%{http_code}' "$B$path")
  else
    out=$(curl -s -m 20 -X "$method" -H "$H" -w $'\n%{http_code}' "$B$path")
  fi
  code=$(printf '%s' "$out" | tail -n1)
  body=$(printf '%s' "$out" | sed '$d')
  bc=$(printf '%s' "$body" | grep -o '"code":[0-9]*' | head -1 | cut -d: -f2)
  [ -z "$bc" ] && bc='-'
  local res="OK"; [ "$code" != "200" ] && res="BAD"
  printf '%-3s %-3s %-4s %-6s %s\n' "$res" "$code" "$bc" "$method" "$path" | tee -a "$OUT"
}

echo "===== platform ====="
hit GET /users?page=0\&size=3
hit GET /users/all
hit GET /departments
hit GET /departments/all
hit GET /permissions
hit GET /villages
hit GET /villages/all
hit GET /resident-info?page=0\&size=3

echo "===== archives ====="
for p in /disabled-person /elderly /left-behind-child /village/veterans /enterprises /farms /houses /vehicles /families /farmers /fields; do
  hit GET "$p?page=1&pageSize=3"
done

echo "===== bills ====="
for p in /water-fee-bill /heating-fee-bill /medical-fee-bill /sanitary-fee-bill /land-contract-fee-bill /land-irrigation-fee-bill; do
  hit GET "$p?page=1&pageSize=3"
  hit GET "$p/statistics"
done

echo "===== party/jobs ====="
for p in /village/party-members /village/party-activities /village/dues-payments /village/job-posts /village/job-applications; do
  hit GET "$p?page=1&size=3"
done

echo "===== town ====="
hit GET /news/list?page=1\&size=3
hit GET /news/all
hit GET /carousel/images
hit GET /notifications/my-notifications
hit GET /notifications/my-notifications/unread-count
hit GET /tasks/my-tasks
hit GET /tasks/my-tasks/statistics
hit GET /login-logs/page?page=0\&size=3
hit GET /village/household-registration?pageNum=1\&pageSize=3

echo "===== special/statistics ====="
hit GET /health
hit GET /statistics/population
hit GET /statistics/land
hit GET /statistics/economy
hit GET /statistics/services
hit GET /statistics/all?page=0\&size=3
hit GET /statistics/count
hit GET /village/dashboard
hit POST /village/person-search/search '{"page":1,"pageSize":3}'
hit GET /uploadFile

echo "===== extras statistics ====="
for p in /enterprises /families /disabled-person /fields /houses /vehicles /farms /farmers /elderly /left-behind-child /village/veterans; do
  hit GET "$p/statistics"
done

echo "===== assistant ====="
hit GET /assistant/suggestions

echo "===== summary ====="
echo -n "TOTAL: "; grep -c '^' "$OUT"
echo -n "OK   : "; grep -c '^OK ' "$OUT"
echo -n "BAD  : "; grep -c '^BAD' "$OUT"
echo "--- BAD list ---"; grep '^BAD' "$OUT" || echo "none"
