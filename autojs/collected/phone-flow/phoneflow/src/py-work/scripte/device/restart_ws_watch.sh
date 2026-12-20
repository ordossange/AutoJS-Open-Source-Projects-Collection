#!/bin/bash
# ws_watch_service 重启脚本
# 用法：直接运行，或通过 cronjob --no-agent --script 调用
# 步骤：查状态 → 杀进程 → 清队列 → 启动 → 验证

echo "=== [1] 当前 ws_watch_service 状态 ==="
pids=$(pgrep -f ws_watch_service)
if [ -n "$pids" ]; then
    echo "运行中 PIDs: $pids"
    ps -p $(echo $pids | tr '\n' ' ') -o pid,state,etime,args --no-headers 2>/dev/null
else
    echo "无运行中的 ws_watch_service"
fi

echo ""
echo "=== [2] 重启 ws_watch_service ==="

# 杀旧进程
if [ -n "$pids" ]; then
    kill $pids 2>/dev/null
    sleep 1
    remaining=$(pgrep -f ws_watch_service)
    if [ -n "$remaining" ]; then
        kill -9 $remaining 2>/dev/null
        sleep 1
    fi
    echo "旧进程已终止"
fi

# 清队列残留
rm -f /tmp/phoneflow/ws_cmd/*.req /tmp/phoneflow/ws_cmd/*.resp
echo "命令队列已清理"

# 启动新进程（相对本脚本定位项目根）
cd "$(dirname "$0")/../../../../"
PROJ_ROOT="$(pwd)"
PHONEFLOW_DB_PATH="$PROJ_ROOT/data/phoneflow.db"
PHONEFLOW_LOG_DIR="$PROJ_ROOT/logs"
nohup env PHONEFLOW_DB_PATH=$PHONEFLOW_DB_PATH PHONEFLOW_LOG_DIR=$PHONEFLOW_LOG_DIR python3 src/py-work/scripte/device/util_ws_watch.py > /dev/null 2>&1 &
new_pid=$!
sleep 3

echo ""
echo "=== [3] 验证启动 ==="
if kill -0 $new_pid 2>/dev/null; then
    echo "新 ws_watch_service 已启动, PID=$new_pid"
else
    echo "启动失败 — 进程不存在"
fi

echo ""
echo "=== [4] 最终进程状态 ==="
final_pids=$(pgrep -f ws_watch_service)
if [ -n "$final_pids" ]; then
    echo "运行中 PIDs: $final_pids"
    ps -p $(echo $final_pids | tr '\n' ' ') -o pid,etime,args --no-headers 2>/dev/null
fi
