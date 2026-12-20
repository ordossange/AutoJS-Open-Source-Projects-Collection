# Android 16 ADB TCP 5555 研究存档

## 背景

目标：Android 16 设备（Redmi K50 / munch, SDK 36, Magisk 30.7 root），常年热点模式（无 Wi-Fi 客户端），实现 `adb connect ip:5555` 直连 + STCP 穿透远程控制。

## 核心发现

### 1. Android 16 移除了非 TLS 的 TCP adb 支持
- `setprop service.adb.tcp.port 5555` + `adb tcpip 5555` → adbd 会监听端口，但**不处理明文连接**（静默丢弃）
- `setprop persist.adb.tcp.port 5555` 在 Android 15+ **已无效**（init 不再读取此属性）
- 所有 TCP adb 连接必须走 TLS

### 2. TLS 无线调试的架构
```
框架层 (AdbDebuggingManager, system_server)
  ├── 检查 Wi-Fi 客户端连接 (isWifiConnected → ConnectivityManager.TRANSPORT_WIFI)
  ├── 生成/加载 TLS 密钥对（存储在 /data/misc/adb/adb_temp_keys.xml, ABX 格式 Java KeyStore）
  ├── 设置 persist.adb.tls_server.enable = 1
  └── 将 TLS 密钥传给 adbd（通过内部通道，非文件直接读取）

adbd 层
  ├── 属性观察者监听 persist.adb.tls_server.enable
  ├── 值变 1 → 启动 TLS 服务器（随机端口，存入 service.adb.tls.port）
  └── 值变 0 → 停止 TLS 服务器
```

### 3. Root 直接 setprop 的局限
- `setprop persist.adb.tls_server.enable 1` 能让 adbd 启动 TLS 服务
- 但**框架不传 TLS 密钥给 adbd**（因为框架没参与）
- adbd 用了不同的密钥 → PC 端配对证书不匹配 → TLS 握手失败
- **结论：绕不过框架，必须让框架正常启用无线调试**

### 4. 热点模式下的 Wi-Fi 检查问题
- `AdbDebuggingManager.isWifiConnected()` 检查 `ConnectivityManager.getActiveNetwork()` 的 `TRANSPORT_WIFI`
- 设备热点模式（wlan2 AP, wlan0 DOWN）不满足此检查
- 开无线调试开关 → 框架检测无 Wi-Fi → 立即自动关闭
- 日志：`AdbDebuggingManager: Not connected to any wireless network. Not enabling adbwifi.`

### 5. iptables PREROUTING 重定向可行
- `iptables -t nat -A PREROUTING -p tcp --dport 5555 -j REDIRECT --to-port <tls_port>` 有效
- 对所有接口生效（热点、USB tethering 等）
- **注意：不能用 `-F PREROUTING` 清空整条链**，会删掉 Android tethering 规则导致热点/USB 共享无网络

### 6. 一次性配对后 TLS 证书永久存储
- `adb pair ip:port code` → 配对证书存入 PC 端 `~/.android/adb_known_hosts.pb`
- 设备端存入 `/data/misc/adb/adb_temp_keys.xml`
- 配对只需一次，证书跨重启持久

## 验证过的可行路径（需 Wi-Fi 客户端模式）

1. 手机连 Wi-Fi（客户端模式）
2. 开发者选项 → 无线调试 → 使用配对码配对
3. PC: `adb pair ip:port code`
4. root: `setprop persist.adb.tls_server.enable 1` + iptables 5555→TLS端口
5. `adb connect ip:5555` → TLS 握手成功 → 直连
6. ✅ 验证通过（Wi-Fi 客户端模式下）

## 未解决的方案

### 方案 A：开机临时开 Wi-Fi
- boot 脚本先开 Wi-Fi → 框架传密钥 → 关 Wi-Fi 切热点
- 问题：不确定密钥是否在 Wi-Fi 断开后保留；设备无保存的 Wi-Fi 网络

### 方案 B：LSPosed hook（推荐）
- 安装 LSPosed（Zygisk 版，兼容 Magisk 30.7）
- 写 Xposed 模块 hook `AdbDebuggingManager.isWifiConnected()` → 返回 true
- 作用域设为 `android`（system_server）
- 框架正常启用无线调试 + 传密钥给 adbd
- 参考 FakeWifi 模块（但原版太老，Android 4-6 时代）：
  - https://github.com/lemonsqueeze/FakeWifiConnection (79 stars)
  - https://github.com/chylek/FakeWifi (39 stars)

### 方案 C：直接操作 keystore
- `/data/misc/adb/adb_temp_keys.xml` 是 ABX 格式的 Java KeyStore
- 理论上可以解析并注入 TLS 密钥
- 但格式复杂，且不确定 adbd 是否能独立读取

## 相关仓库
- https://github.com/luolong47/adb-tcpip-switch — Android 15 的 Magisk 模块（Android 16 不适用）
- https://github.com/tomcat927/note7_scripts/tree/main/adb远程控制 — 现有 adb_keys 自动授权系统（AutoJs6 + root + Vika）

## 设备信息
- 机型：22021211RC (Redmi K50 / munch)
- 系统：LineageOS Android 16 (SDK 36)
- Root：Magisk 30.7
- 已有模块：QSC_Battery, magisk-autoboot, shizuku_start.sh, zjl_all_in_one.sh
