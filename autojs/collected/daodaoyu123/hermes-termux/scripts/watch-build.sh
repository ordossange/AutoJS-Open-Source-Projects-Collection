#!/data/data/com.termux/files/usr/bin/bash
# 编译进度观察器：pip 安装 Hermes 依赖时（Rust/C 扩展现场编译）盯进度。
# 手机上编译 cryptography / pydantic-core 要 8~10 分钟且吃满 CPU，
# 用这个脚本确认"在干活而不是卡死"：rustc 存活、target 目录增长、site-packages 数量。
# 用法: bash scripts/watch-build.sh [日志文件]
#   Ctrl+C 停止；pip 结束后自动退出。
DIR="${HERMES_DIR:-$HOME/hermes-agent}"
LOG="${1:-$DIR/_build_watch.log}"
VENV="$DIR/venv"
: > "$LOG"
echo "观察中（每 20 秒一行），日志：$LOG"
echo "列义: rustc-alive=正在编译 | target_kb=编译产物大小 | site_pkgs=已装包数"
while true; do
  ts=$(date '+%H:%M:%S')
  rust_pid=$(ps -ef 2>/dev/null | grep "_pydantic_core\|^_rustc\|rustc" | grep -v grep | awk '{print $2}' | head -1)
  pip_alive=$(ps -ef 2>/dev/null | grep "pip install" | grep -v grep | wc -l)
  cnt=$(ls "$VENV"/lib/python*/site-packages/ 2>/dev/null | wc -l)
  sz=$(du -sk "$PREFIX"/tmp/pip-install-*/*/target/release 2>/dev/null | tail -1 | awk '{print $1}')
  line="$ts rustc-alive pid=${rust_pid:-none} pip_alive=$pip_alive site_pkgs=$cnt target_kb=${sz:-0}"
  echo "$line" | tee -a "$LOG"
  if [ -z "$rust_pid" ] && [ "$pip_alive" -eq 0 ]; then
    echo "$ts PIP_FINISHED" | tee -a "$LOG"
    exit 0
  fi
  sleep 20
done
