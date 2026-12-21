#!/usr/bin/env bash
# 红米(或任意干净 AOSP ROM)一键配置脚本 —— 刷完机、连上 USB 后跑一次即可。
# 把 agent 装成普通用户 app、授权、开无障碍、设默认短信、加电池白名单、启动。
# 不依赖 root / /system；ICCID 读不到由后端合成卡键处理；device_code 自动用 ANDROID_ID。
#
# 用法:
#   ./provision-redmi.sh                         # 用脚本旁的 APK，后端用 APK 内置默认地址
#   GATEWAY_URL=https://api.elitepay8.com/api ./provision-redmi.sh
#   KADUOBAO_APK=/path/卡多宝.apk ./provision-redmi.sh    # 顺带装卡多宝
set -euo pipefail

PKG="com.gpo.payoutagent"
ACC="$PKG/$PKG.GpoAccessibilityService"
HERE="$(cd "$(dirname "$0")" && pwd)"
AGENT_APK="${AGENT_APK:-$HERE/../android/app/build/outputs/apk/debug/PayGPO-Agent-debug.apk}"

say(){ printf '\n\033[1;36m▶ %s\033[0m\n' "$*"; }
ok(){ printf '  \033[1;32m✓\033[0m %s\n' "$*"; }
warn(){ printf '  \033[1;33m!\033[0m %s\n' "$*"; }

say "检查设备连接"
adb wait-for-device
SER=$(adb get-serialno)
ok "设备: $SER  ($(adb shell getprop ro.product.model | tr -d '\r') / Android $(adb shell getprop ro.build.version.release | tr -d '\r'))"

say "安装 agent (授予运行时权限)"
[ -f "$AGENT_APK" ] || { echo "找不到 APK: $AGENT_APK"; exit 1; }
adb install -r -g "$AGENT_APK" >/dev/null && ok "已装 $PKG"

if [ -n "${KADUOBAO_APK:-}" ]; then
  say "安装卡多宝"
  adb install -r "$KADUOBAO_APK" >/dev/null && ok "已装卡多宝" || warn "卡多宝安装失败(检查 APK)"
else
  warn "未提供 KADUOBAO_APK —— 卡多宝需手动装(切卡功能依赖它)"
fi

say "补授关键权限(部分 ROM -g 不覆盖)"
for p in READ_SMS SEND_SMS RECEIVE_SMS READ_PHONE_STATE READ_PHONE_NUMBERS POST_NOTIFICATIONS; do
  adb shell pm grant $PKG android.permission.$p 2>/dev/null && ok "$p" || true
done
adb shell appops set $PKG SYSTEM_ALERT_WINDOW allow 2>/dev/null && ok "悬浮窗" || true

say "开启无障碍(远程控制/切卡靠它)"
CUR=$(adb shell settings get secure enabled_accessibility_services 2>/dev/null | tr -d '\r')
if echo "$CUR" | grep -q "$ACC"; then ok "已启用"; else
  NEW="$ACC"; [ "$CUR" != "null" ] && [ -n "$CUR" ] && NEW="$CUR:$ACC"
  adb shell settings put secure enabled_accessibility_services "$NEW"
  adb shell settings put secure accessibility_enabled 1
  ok "已启用无障碍"
fi

say "设为默认短信 app(可靠收发)"
adb shell cmd role add-role-holder android.app.role.SMS $PKG 2>/dev/null && ok "role SMS" \
  || { adb shell settings put secure sms_default_application $PKG 2>/dev/null && ok "sms_default" || warn "默认短信设置失败(可在设置里手动设)"; }

say "免电池优化 + 保持唤醒"
adb shell dumpsys deviceidle whitelist +$PKG >/dev/null 2>&1 && ok "已加电池白名单" || true
adb shell settings put global stay_on_while_plugged_in 3 >/dev/null 2>&1 && ok "插电常亮" || true

if [ -n "${GATEWAY_URL:-}" ]; then
  say "写入后端地址(run-as，debug 版可用)"
  adb shell "run-as $PKG sh -c 'mkdir -p shared_prefs; printf \"%s\" \"<?xml version=1.0 encoding=utf-8 standalone=yes ?><map><string name=gateway_url>$GATEWAY_URL</string></map>\" > shared_prefs/agent.xml'" \
    2>/dev/null && ok "gateway_url=$GATEWAY_URL" || warn "写 prefs 失败(非 debug 版)，改用 APK 内置默认地址"
fi

say "启动 agent"
adb shell am start -n $PKG/.MainActivity >/dev/null 2>&1 || true
ok "已拉起（首页会启动前台服务并开始心跳）"

say "完成。核对清单："
cat <<EOF
  1. 后台里能看到 agent 前台通知/悬浮按钮
  2. 设置→无障碍：'$PKG' 已开
  3. 后端设备列表 ~10s 内出现本机（device_code 以 AID 开头 = 用了 ANDROID_ID）
  4. 插上卡多宝、装好卡多宝 app 后，测切卡 + 收发短信
EOF
