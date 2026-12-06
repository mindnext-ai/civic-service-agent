#!/usr/bin/env bash
# 一键健康检查（前端/后端/Agent/就绪/指标 + 容器状态）。
set -uo pipefail
fail=0
check() {
  code=$(curl -s -o /dev/null -w '%{http_code}' --max-time 5 "$1")
  if [ "$code" = "200" ]; then echo "OK   $2 ($code) $1"; else echo "FAIL $2 ($code) $1"; fail=1; fi
}
check http://localhost:8080/api/health  backend-health
check http://localhost:8080/api/ready   backend-ready
check http://localhost:8000/health/     agent-health
check http://localhost/                 frontend
echo "---- containers ----"
docker ps --format '{{.Names}} | {{.Status}}'
echo "---- metrics (head) ----"
curl -s --max-time 5 http://localhost:8080/api/metrics | head -n 10
exit $fail
