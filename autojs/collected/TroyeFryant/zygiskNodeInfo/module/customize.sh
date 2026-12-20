#!/system/bin/sh
# Zygisk NodeInfo 安装脚本：基本校验 + 权限设置 + 保留用户已有 config.prop。

SKIPUNZIP=0

if [ "$ZYGISK_ENABLED" != "1" ]; then
  ui_print "! 提醒：请确保已启用 Zygisk（Magisk 设置 / APatch 装 Zygisk Next），否则本模块不生效"
fi

ui_print "- 安装 Zygisk NodeInfo"

# 升级安装时，保留用户此前编辑过的 config.prop（不覆盖）
OLD="/data/adb/modules/zygisk_nodeinfo/config.prop"
if [ -f "$OLD" ]; then
  ui_print "- 检测到已有 config.prop，保留你的配置"
  cp -f "$OLD" "$MODPATH/config.prop"
fi

set_perm_recursive "$MODPATH" 0 0 0755 0644

ui_print "- 目标包名/端口请编辑：/data/adb/modules/zygisk_nodeinfo/config.prop"
ui_print "- 编辑后重启生效；注意不要把目标 App 加入 Magisk DenyList"
