#!/system/bin/sh
# PayGPO 自有开机初始化脚本 —— 替换 maochi 的 /system/bin/boot_setup.sh
# 作用：把这台手机变成【我们的】短信网关节点，开机自动就位、不再受 maochi 控制。
#   1. 跳过开机向导 + 屏幕常亮 + 开数据(沿用 maochi 已验证的做法)
#   2. 把网络 adb 换到我们自己的端口(挡掉 maochi 惯用的 5555)
#   3. 启动 Shizuku(我们的 agent 提权用)
#   4. 拉起我们的 agent(AutoJS 打包的 apk)——它连我们的后端、收发短信、切卡
# 由 /system/etc/init/boot_setup.rc 在 sys.boot_completed=1 时以 root 触发(oneshot)。

LOG=/data/local/tmp/boot_setup.log
mkdir -p /data/local/tmp 2>/dev/null
echo "==================== $(date) PayGPO ====================" >> $LOG

# ── 可配置项 ─────────────────────────────────────────────────────────────────
ADB_PORT=5566                              # 我们自己的网络 adb 端口(≠ maochi 5555)
AGENT_PKG="com.gpo.payoutagent"            # 我们 agent 的包名(AutoJS 打包时设定)

# ── 跳过开机向导 ─────────────────────────────────────────────────────────────
settings put global device_provisioned 1
settings put secure user_setup_complete 1
echo "[$(date)] provisioning done" >> $LOG

# ── 屏幕常亮 ─────────────────────────────────────────────────────────────────
settings put system screen_off_timeout 2147483647
settings put system screen_brightness_mode 0
input keyevent KEYCODE_WAKEUP
echo "[$(date)] screen kept on" >> $LOG

# ── 网络 adb 换端口(挡掉 maochi 的 5555) ────────────────────────────────────
# 关掉默认 5555，改到我们的端口。maochi 服务器再连 5555 会失败。
setprop service.adb.tcp.port $ADB_PORT
setprop persist.adb.tcp.port $ADB_PORT       # 覆盖 maochi ROM 留的 persist=5555
stop adbd 2>/dev/null; start adbd 2>/dev/null
echo "[$(date)] adb tcp port -> $ADB_PORT" >> $LOG

# ── 禁用 maochi 伪装远控 agent(投屏/远程控制) ────────────────────────────────
# com.android.activationlock 伪装成"激活锁"，实为 maochi 远控:CAPTURE_VIDEO_OUTPUT/
# MEDIA_PROJECTION/RECORD_AUDIO 全权限，主动反连 maochi 腾讯云(STUN 3478)投屏。
# 出站反连，改 adb 端口挡不住 → 直接禁用它(重启后仍需保险起见每次禁一遍)。
pm disable-user --user 0 com.android.activationlock 2>/dev/null
am force-stop com.android.activationlock 2>/dev/null
echo "[$(date)] disabled maochi remote agent (com.android.activationlock)" >> $LOG

# ── SIM ready 后开数据 ───────────────────────────────────────────────────────
(
  for i in $(seq 1 60); do
    S=$(getprop gsm.sim.state | cut -d, -f1)
    if [ "$S" = "READY" ] || [ "$S" = "LOADED" ]; then svc data enable; echo "[$(date)] data enabled ($S)" >> $LOG; break; fi
    sleep 2
  done
) &

# ── Shizuku 自启 ─────────────────────────────────────────────────────────────
SHIZUKU_APK=/system/app/Shizuku/Shizuku.apk
if [ -f "$SHIZUKU_APK" ]; then
  pm install -r -t -g "$SHIZUKU_APK" >> $LOG 2>&1
  sleep 3
  LIB=$(find /data/app -path "*/lib/arm64/libshizuku.so" 2>/dev/null | head -1)
  [ -z "$LIB" ] && [ -f /system/app/Shizuku/lib/arm64/libshizuku.so ] && LIB=/system/app/Shizuku/lib/arm64/libshizuku.so
  if [ -n "$LIB" ]; then chmod 755 "$LIB" 2>/dev/null; "$LIB" >> $LOG 2>&1 & echo "[$(date)] Shizuku started" >> $LOG; fi
fi

# ── 我们的 agent:授权 + 开无障碍 + 拉起 ─────────────────────────────────────
# 系统应用(烧进 /system/app)或已 adb install 均可。烧进 /system 后 /data 清空也不丢。
if pm path "$AGENT_PKG" >/dev/null 2>&1; then
  # 短信/电话权限直接授(root),免运行时弹窗
  for P in READ_SMS SEND_SMS RECEIVE_SMS READ_PHONE_STATE READ_PHONE_NUMBERS; do
    pm grant "$AGENT_PKG" android.permission.$P 2>/dev/null
  done
  # 开无障碍(agent 点卡多宝"多号切换"切卡要用)。
  ACC="$AGENT_PKG/com.gpo.payoutagent.GpoAccessibilityService"
  settings put secure enabled_accessibility_services "$ACC" 2>/dev/null
  settings put secure accessibility_enabled 1 2>/dev/null
  # 悬浮窗(前台服务浮标)+ 通知
  appops set "$AGENT_PKG" SYSTEM_ALERT_WINDOW allow 2>/dev/null
  pm grant "$AGENT_PKG" android.permission.POST_NOTIFICATIONS 2>/dev/null
  # 电池优化白名单 + 拉起
  dumpsys deviceidle whitelist +$AGENT_PKG >/dev/null 2>&1
  monkey -p "$AGENT_PKG" -c android.intent.category.LAUNCHER 1 >> $LOG 2>&1
  echo "[$(date)] agent $AGENT_PKG granted+launched" >> $LOG
else
  echo "[$(date)] agent $AGENT_PKG NOT installed — adb install 或烧进 /system/app" >> $LOG
fi

echo "[$(date)] PayGPO boot_setup done" >> $LOG
exit 0
