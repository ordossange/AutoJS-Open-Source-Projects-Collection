#!/system/bin/sh
# adb TLS wireless debugging + iptables redirect 5555 -> random TLS port
# Placed in /data/adb/service.d/ — runs on every boot via Magisk
#
# ⚠️ 注意：
# 1. 此脚本单独 setprop persist.adb.tls_server.enable 1 能启动 TLS 服务
#    但框架不传 TLS 密钥给 adbd，导致 PC 端配对证书不匹配，握手失败
# 2. 必须配合 LSPosed hook 让框架以为有 Wi-Fi 连接，框架才会传密钥
# 3. iptables 用 -D 精确删除 5555 规则，绝不用 -F 清空整条链

LOG=/data/local/tmp/adb_tls_5555.log

(
    i=0
    while [ "$(getprop sys.boot_completed)" != "1" ] && [ $i -lt 120 ]; do
        sleep 2
        i=$((i + 1))
    done
    sleep 5

    # force-enable TLS server (bypasses framework Wi-Fi check)
    setprop persist.adb.tls_server.enable 1

    # wait for adbd to report TLS port
    j=0
    TLS_PORT=""
    while [ $j -lt 90 ]; do
        TLS_PORT=$(getprop service.adb.tls.port)
        if [ -n "$TLS_PORT" ] && [ "$TLS_PORT" -gt 0 ] 2>/dev/null; then
            break
        fi
        setprop persist.adb.tls_server.enable 1
        sleep 2
        j=$((j + 1))
    done

    if [ -n "$TLS_PORT" ] && [ "$TLS_PORT" -gt 0 ] 2>/dev/null; then
        # delete ONLY old 5555 redirect rules (not the whole chain!)
        while iptables -t nat -D PREROUTING -p tcp --dport 5555 -j REDIRECT --to-port "$TLS_PORT" 2>/dev/null; do :; done
        while iptables -t nat -D PREROUTING -p tcp --dport 5555 -j REDIRECT 2>/dev/null; do :; done
        # add new redirect
        iptables -t nat -A PREROUTING -p tcp --dport 5555 -j REDIRECT --to-port "$TLS_PORT" 2>/dev/null
        echo "$(date '+%m-%d %H:%M:%S') OK redirect 5555 -> $TLS_PORT" >> "$LOG"
    else
        echo "$(date '+%m-%d %H:%M:%S') FAIL no TLS port" >> "$LOG"
    fi
) &
