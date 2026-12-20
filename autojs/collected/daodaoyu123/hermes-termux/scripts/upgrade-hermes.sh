#!/data/data/com.termux/files/usr/bin/bash
# ============================================================
# Hermes 安全升级（Termux 专用）
#
# 背景：`hermes update` 会 git pull + 重装依赖，而升级时你正跑在这个 venv 里；
# 直接前台跑，升级杀掉 agent 的那一刻输出全丢。本脚本：
#   1. 脱离当前进程组（调用时用 setsid）
#   2. 全量输出落 ~/hermes-upgrade.log
#   3. 升级后自动重打 Termux 补丁（上游会覆盖本地改动）
#   4. 跑一遍部署验证
#
# 用法:
#   setsid bash ~/bin/upgrade-hermes.sh        # 脱离进程后台跑
#   tail -f ~/hermes-upgrade.log               # 另一个窗口看进度
#
# 耗时预期：手机上要现场编译 Rust 扩展，单步 8~10 分钟很正常。
# ============================================================
HERE="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
ROOT="$(dirname "$HERE")"
DIR="${HERMES_DIR:-$HOME/hermes-agent}"
LOG="${HERMES_UPGRADE_LOG:-$HOME/hermes-upgrade.log}"

exec > "$LOG" 2>&1
echo "===== Hermes 升级 $(date '+%F %T') ====="
cd "$DIR" || { echo "找不到 hermes 目录: $DIR"; exit 1; }

echo "-- 升级前 --"
"$DIR/venv/bin/hermes" --version 2>&1 | head -1
git log -1 --format='HEAD=%h %ad %s' --date=short

echo
echo "-- 补丁预检（升级前状态） --"
bash "$ROOT/deploy/apply-patches.sh" check || true

echo
echo "-- 执行 hermes update -y --backup --"
hermes update -y --backup
rc=$?
echo "-- hermes update 退出码: $rc --"
[ "$rc" = 0 ] || { echo "!! 升级失败，日志见上方；如需回滚: hermes update --backup 的备份或 git stash list"; exit 1; }

echo
echo "-- 检查 upstream 是否已自带修复（冲突时说明上游改好了，可删对应补丁） --"
echo "-- 重新应用 Termux 补丁 --"
bash "$ROOT/deploy/apply-patches.sh"
PRC=$?

echo
echo "-- 升级后验证 --"
bash "$ROOT/deploy/verify.sh"
VRC=$?

echo
echo "===== 完成 $(date '+%F %T') ====="
echo "补丁: $([ $PRC = 0 ] && echo 全部就位 || echo '有冲突，看上面输出')"
echo "验证: $([ $VRC = 0 ] && echo 通过 || echo '未全过，看上面输出')"
echo "日志: $LOG"
