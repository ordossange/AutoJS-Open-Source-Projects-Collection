#!/system/bin/sh
# 全量清理脚本 — 移除所有 adb TLS 研究相关修改，恢复设备初始状态
# 用法: adb push 到设备后 su -c "sh /data/local/tmp/full_cleanup.sh"

echo "=== 1. Remove service.d script ==="
rm -f /data/adb/service.d/adb_tls_5555.sh
echo "done"

echo "=== 2. Remove Magisk module ==="
rm -rf /data/adb/modules/adb_tcpip_sw
echo "done"

echo "=== 3. Clear adb properties ==="
setprop persist.adb.tls_server.enable ""
setprop persist.adb.tcp.port ""
setprop service.adb.tcp.port ""
setprop service.adb.tls.port ""

echo "=== 4. Flush iptables 5555 rules ==="
while iptables -t nat -D PREROUTING -p tcp --dport 5555 -j REDIRECT 2>/dev/null; do :; done
echo "done"

echo "=== 5. Remove temp files ==="
rm -f /data/local/tmp/adb_tls_5555.log /data/local/tmp/adb_tcpip_sw.log
rm -f /data/local/tmp/*.sh
echo "done"

echo "=== 6. Verify ==="
getprop persist.adb.tls_server.enable
getprop persist.adb.tcp.port
getprop service.adb.tcp.port
iptables -t nat -L PREROUTING -n 2>/dev/null | grep 5555
echo "=== CLEANUP COMPLETE ==="
