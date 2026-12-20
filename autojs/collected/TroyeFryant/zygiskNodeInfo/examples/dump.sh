#!/usr/bin/env bash
# 用 adb + nc 直接取一帧节点（在设备上跑 nc，连本机回环端口）。
# 用法： ./dump.sh [port]
set -euo pipefail
PORT="${1:-28900}"
adb shell "timeout 3 nc 127.0.0.1 ${PORT} </dev/null"
