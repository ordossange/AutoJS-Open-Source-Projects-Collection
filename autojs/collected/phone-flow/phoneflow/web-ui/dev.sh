#!/usr/bin/env bash
# PhoneFlow Web 前端 dev server 统一管理脚本
# 用法:
#   ./dev.sh start    启动（日志 → ../../logs/web-ui.log）
#   ./dev.sh stop     停止
#   ./dev.sh status   状态（进程 + 端口 + 日志尾行）
#   ./dev.sh logs     查看日志尾部
set -e
cd "$(dirname "$0")"
UI_ROOT="$(pwd)"
PROJ_ROOT="$(cd .. && pwd)"
LOG_DIR="$PROJ_ROOT/logs"
LOG_FILE="$LOG_DIR/web-ui.log"
PORT="${PHONEFLOW_WEB_DEV_PORT:-8000}"
PID_FILE="/tmp/phoneflow-web-ui.pid"

mkdir -p "$LOG_DIR"

start() {
  if [ -f "$PID_FILE" ] && kill -0 "$(cat "$PID_FILE")" 2>/dev/null; then
    echo "[web-ui] 已在运行 (PID=$(cat "$PID_FILE"))"
    exit 0
  fi
  echo "[web-ui] 启动 dev server (端口=$PORT, 日志=$LOG_FILE)"
  nohup npm start > "$LOG_FILE" 2>&1 &
  echo $! > "$PID_FILE"
  echo "[web-ui] PID=$(cat "$PID_FILE")"
  echo "[web-ui] 等待编译就绪（查看 logs/web-ui.log 的 'App listening'）..."
}

stop() {
  if [ -f "$PID_FILE" ]; then
    PID=$(cat "$PID_FILE")
    kill "$PID" 2>/dev/null || true
    pkill -P "$PID" 2>/dev/null || true
    rm -f "$PID_FILE"
    echo "[web-ui] 已停止 PID=$PID"
  else
    echo "[web-ui] 未运行"
  fi
}

status() {
  if [ -f "$PID_FILE" ] && kill -0 "$(cat "$PID_FILE")" 2>/dev/null; then
    echo "[web-ui] ✅ 运行中 (PID=$(cat "$PID_FILE"))"
    ss -tln 2>/dev/null | grep ":$PORT " > /dev/null && echo "[web-ui]    端口 :$PORT 监听中" || echo "[web-ui]    ⚠️ 端口 :$PORT 未监听"
  else
    echo "[web-ui] ❌ 未运行"
  fi
  echo "--- 日志尾部 ---"
  tail -5 "$LOG_FILE" 2>/dev/null || echo "(无日志)"
}

case "${1:-status}" in
  start)  start ;;
  stop)   stop ;;
  status) status ;;
  logs)   tail -30 "$LOG_FILE" 2>/dev/null || echo "(无日志)" ;;
  *) echo "用法: $0 {start|stop|status|logs}" ;;
esac
