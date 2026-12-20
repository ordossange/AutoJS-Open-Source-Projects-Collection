#!/data/data/com.termux/files/usr/bin/bash
# ============================================================
#  hermes 一键启动脚本 (Termux + tmux)
#  用法: start-hermes.sh [hermes 参数...]
#    - 已在 tmux 内        -> 直接启动 hermes
#    - tmux 会话已存在     -> 附加到该会话
#    - 会话不存在          -> 新建会话并启动 hermes
# ============================================================

SESSION="hermes"

# 0. 确保 grok 转接层在跑（grokpool 模型 → shim → grok2api；幂等启动器负责拉起）
"$HOME/bin/grok-shim-up.sh" >/dev/null 2>&1 || true

# 1. 已经在 tmux 里了，直接启动 hermes
if [ -n "$TMUX" ]; then
    exec hermes "$@"
fi

# 2. 会话已存在 -> 附加（-A 同时处理"存在则附加，不存在则创建"）
exec tmux new-session -A -s "$SESSION" -c "$HOME" "hermes $*"
