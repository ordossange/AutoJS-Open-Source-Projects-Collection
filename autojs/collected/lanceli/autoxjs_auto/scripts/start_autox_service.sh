#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "$0")/.." && pwd)"
SERVICE_FILE="$ROOT_DIR/tools/autox_service.py"
PID_FILE="$ROOT_DIR/.autox_service.pid"
LOG_FILE="$ROOT_DIR/.autox_service.log"
HOST="${AUTOX_SERVICE_HOST:-127.0.0.1}"
PORT="${AUTOX_SERVICE_PORT:-9317}"

if [[ ! -f "$SERVICE_FILE" ]]; then
  echo "service file not found: $SERVICE_FILE" >&2
  exit 1
fi

if [[ -f "$PID_FILE" ]]; then
  old_pid="$(cat "$PID_FILE" || true)"
  if [[ -n "${old_pid}" ]] && kill -0 "$old_pid" 2>/dev/null; then
    echo "autox service already running, pid=$old_pid"
    exit 0
  fi
  rm -f "$PID_FILE"
fi

if lsof -iTCP:"$PORT" -sTCP:LISTEN >/dev/null 2>&1; then
  echo "port $PORT is already in use, refuse to start" >&2
  exit 1
fi

nohup env AUTOX_SERVICE_HOST="$HOST" AUTOX_SERVICE_PORT="$PORT" \
  python3 "$SERVICE_FILE" >"$LOG_FILE" 2>&1 &
new_pid=$!
echo "$new_pid" >"$PID_FILE"

sleep 1
if kill -0 "$new_pid" 2>/dev/null; then
  echo "autox service started: pid=$new_pid host=$HOST port=$PORT"
  echo "health check: curl \"http://$HOST:$PORT/health\""
  exit 0
fi

echo "autox service failed to start, check $LOG_FILE" >&2
exit 1
