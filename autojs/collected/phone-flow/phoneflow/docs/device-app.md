# 设备端 App 接入指南

> 设备端 App 是 PhoneFlow 运行在 Android 手机上的执行组件：接收网关下发的脚本，在设备上完成点击、滑动、输入、屏幕感知等操作。

---

## 一、闭源组件声明

- 设备端 App 为 PhoneFlow 的**独立闭源组件**，**不适用 AGPL-3.0**
- 仅随 **GitHub Releases** 提供安装包，**不随源码开放**
- 授权：开源用户按 [COMMERCIAL-LICENSE.md](../COMMERCIAL-LICENSE.md) 获得使用授权；商业授权捆绑使用
- 仅授权使用，不得反编译、逆向、二次分发

---

## 二、下载与安装

> 📦 安装包：**[PhoneFlow v0.1.0](https://github.com/phone-flow/phoneflow/releases/tag/v0.1.0)**
> 下载：[phoneFlow-Client.apk](https://github.com/phone-flow/phoneflow/releases/download/v0.1.0/phoneFlow-Client.apk)
> SHA-256：`4ce97a59c78931647ab4e27e1615bc228a04b17929b4cd546714db424aa4dbac`

1. 下载 APK 安装包（见上方链接）
2. 安装到 Android 手机（需允许"安装未知来源应用"）
3. 打开 App，进入设置页

---

## 三、网关配置

在 App 设置中填写以下项（与 `env/.env.example` 对应）：

| 配置项 | 对应环境变量 | 说明 | 示例 |
|--------|-------------|------|------|
| 网关地址 | `PHONEFLOW_WS_URL` | WebSocket 网关地址（设备须能访问，不能用 127.0.0.1） | `ws://<网关IP>:8889` |
| 网关 Token | `PHONEFLOW_WS_TOKEN` | 网关认证 token，与网关一致 | （按需） |
| 文件服务地址 | `PHONEFLOW_FILE_HOST` | 设备可访问的 HTTP 文件地址（脚本/截图传输） | `http://<网关IP>:8889` |

**网络要求**：手机与电脑处于**同一局域网**；若使用远程网关，请确保端口可外网访问（`8889`）。

---

## 四、验证连接

1. 确保 PhoneFlow 服务已启动（`./start.sh`，网关监听 `8889`）
2. 手机 App 点击"连接"
3. Web 界面 →「设备管理」→ 应能看到该设备在线（`/api/devices`）

> 看不到设备时，检查：网关地址是否手机可达、token 是否一致、防火墙是否放行 `8889`。

---

## 五、常见问题

| 现象 | 解决 |
|------|------|
| 连接失败 | 确认网关 `ws://<网关IP>:8889` 从手机可 ping 通；token 一致 |
| 设备操作超时 | 确认文件服务地址 `PHONEFLOW_FILE_HOST` 非 `127.0.0.1`，改为局域网 IP |
| 设备不在线 | 重新连接；查看 `logs/service.log` 网关日志 |
