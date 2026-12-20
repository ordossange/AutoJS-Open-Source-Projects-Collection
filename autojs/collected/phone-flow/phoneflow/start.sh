#!/usr/bin/env bash
# PhoneFlow 一键启动 — Python 服务（Web/WS_WATCH/GATEWAY/DEVICE_MONITOR）
# 用法:
#   ./start.sh            # 启动
#   ./start.sh --restart  # 重启
#   ./start.sh --stop     # 停止
#   ./start.sh --status   # 状态
set -e
cd "$(dirname "$0")"
# 优先使用 .venv（scripts/install.sh 创建）；否则系统 python3
if [ -x ".venv/bin/python" ]; then
  PY=".venv/bin/python"
else
  PY="python3"
fi
ACTION="start"

for arg in "$@"; do
  case "$arg" in
    --stop) ACTION="stop" ;;
    --status) ACTION="status" ;;
    --restart) ACTION="restart" ;;
  esac
done

mkdir -p /tmp/phoneflow

case "$ACTION" in
  stop)
    "$PY" src/py-work/service/server.py stop || true
    echo "[start] 服务已停止"
    exit 0 ;;
  status)
    echo "=== PhoneFlow 服务状态 ==="
    "$PY" src/py-work/service/server.py status || true
    exit 0 ;;
esac

if [ "$ACTION" = "restart" ]; then
  "$PY" src/py-work/service/server.py stop >/dev/null 2>&1 || true
  sleep 2
fi

# 前端产物检查
if [ ! -f "web-ui/dist/index.html" ]; then
  echo "[start] ⚠️ 未检测到前端构建产物 web-ui/dist"
  if command -v node >/dev/null 2>&1; then
    echo "[start]    有 Node：可运行 ./scripts/install.sh 一键安装，或 cd web-ui && npm install && npm run build"
  else
    echo "[start]    无 Node：将退回旧静态页面；建议用 Docker 部署（docker compose up -d）"
  fi
fi

echo "[start] 启动 PhoneFlow 服务（Web + 网关 + Python 领域编排）"
"$PY" src/py-work/service/server.py start
sleep 2
"$PY" src/py-work/service/server.py status
echo "[start] Web: http://localhost:5000 | 网关 WS:8889"

