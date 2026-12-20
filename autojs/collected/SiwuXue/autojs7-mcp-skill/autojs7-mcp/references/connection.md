# AutoJs7 MCP 连接参考

本页用于配置通用 MCP 客户端或排查连接；已经在 Codex 中看到并能调用 AutoJs7 工具时，无需手工发送 JSON-RPC。

## 客户端设置

- 传输：Streamable HTTP。
- URL：`http://<设备 IP>:7788/mcp`，以应用显示的实际地址为准；`127.0.0.1` 只适用于客户端与服务处于同一设备。
- 请求头：`Authorization: Bearer <应用中显示的令牌>`。令牌保存在客户端的受保护配置或凭据存储中，不写入本仓库。
- 客户端与 Android 设备须网络互通。服务还提供旧版 SSE 端点 `/sse` 与 `/messages`，新连接优先使用 `/mcp`。

每次 `/mcp` 请求使用独立 HTTP 连接，但初始化会返回 `Mcp-Session-Id` 响应头。客户端后续请求应带回这个会话 ID；未知或过期的 ID 会收到 404，需重新初始化。当前实现支持 MCP 协议版本 `2025-06-18`、`2025-03-26` 和 `2024-11-05`。让兼容的 MCP 客户端完成握手通常比手工构造请求可靠。

## 手工握手形状

以下仅展示协议消息，不是某款客户端的完整配置。向 `/mcp` 发送 `POST`，带 `Content-Type: application/json` 与 Bearer 请求头：

```json
{"jsonrpc":"2.0","id":1,"method":"initialize","params":{"protocolVersion":"2025-06-18","capabilities":{},"clientInfo":{"name":"example-client","version":"1.0.0"}}}
```

保存响应头 `Mcp-Session-Id`，随后带该头发送初始化通知；通知成功时服务返回 HTTP 202：

```json
{"jsonrpc":"2.0","method":"notifications/initialized"}
```

同一会话可发送 `tools/list` 获取实时工具名和 `inputSchema`，再按 schema 发送 `tools/call`。不要把本文中的工具分类当作固定清单。结束会话可向 `/mcp` 发送带会话 ID 的 `DELETE`；闲置约一小时的会话也会被清理。

## 常见现象

| 现象 | 检查方向 |
| --- | --- |
| 连不上端口 | 应用中的服务是否运行；设备 IP 是否改变；是否同一可达网络；防火墙或网络隔离是否阻断。 |
| 401 Unauthorized | Bearer 请求头是否正确、令牌是否被应用重置；不要将令牌贴到公开日志。 |
| 404 Unknown session | 会话 ID 已失效，重新执行 `initialize` 并更新客户端保存的 ID。 |
| 405 Method Not Allowed | `/mcp` 不提供普通 GET；选择 Streamable HTTP 客户端，以 POST 发送消息。 |
| “已连接客户端: 0” | 该数字统计已初始化且仍有效的 MCP 会话；仅 TCP 可达、打开网页或做一次未初始化的探测都不计入。 |
| 工具调用失败 | 先查实时 `tools/list` 和参数 schema，再检查 Android 无障碍、截图等所需权限及应用内状态。 |

局域网 HTTP 不提供传输加密。只在可信网络开启服务，不把端口暴露到公网；若使用隧道或反向代理，应另行考虑加密与访问控制。
