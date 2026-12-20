# AutoJs7 MCP Skill

为 [AutoJs7](https://github.com/SiwuXue/AutoJs7) 的 Android MCP 服务配套的 Codex skill，同时提供通用 MCP 客户端接入说明。它是调用指南，不包含 APK、MCP 服务器或访问令牌。

## 安装到 Codex

将本仓库的 `autojs7-mcp` 文件夹复制到 Codex 的 skills 目录：Windows 默认为 `%USERPROFILE%\.codex\skills\`，macOS/Linux 默认为 `~/.codex/skills/`。重新打开 Codex 会话后，可以用 `$autojs7-mcp` 明确调用；与 Android 设备上的 AutoJs7 MCP 交互时也可自动匹配。

Skill 不会替你建立连接。先在 AutoJs7 的开发者选项或悬浮菜单中启用 MCP，再在所用客户端配置 Streamable HTTP 地址 `http://<设备 IP>:7788/mcp`，并以 `Authorization: Bearer <令牌>` 发送应用内显示的令牌。设备与客户端须能在可信网络中互相访问；不要把令牌提交到仓库、写入公开配置或发到聊天中。

通用客户端的握手、会话与排错说明见 [连接参考](autojs7-mcp/references/connection.md)。不同客户端的配置格式不同，应以该客户端的 MCP 设置为准；不能把示意字段当作通用配置文件直接粘贴。

## 适用能力

Skill 指导 AI 先观察设备状态，再选择专用 MCP 工具执行界面操作、截图/OCR、脚本、文件及设备任务，并检查结果。`run_shell`、`shizuku`、安装或删除等高影响操作仍需符合用户授权；安装此 skill 不等于授予这些操作权限。

本仓库依据 AutoJs7 当前的 MCP 工具注册表编写，连接方式参考 `v6.7.1-mcp.1`。实际可用工具及参数以当前客户端的 `tools/list` 结果为准。
