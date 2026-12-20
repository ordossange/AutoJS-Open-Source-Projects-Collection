---
name: autojs6-bridge
description: 使用本地 Python 桥接工具替代 AutoJs6 VSCode 扩展。适用于运行、保存、停止、调试、管理 AutoJs6 脚本或项目，排查 LAN/ADB 连接，检查 framed socket payload，或把 AutoJs6 自动化工作流封装成可复用 ChatGPT Skill。
---

# AutoJs6 Bridge

使用这个 Skill 帮助开发者把 AutoJs6 VSCode 扩展工作流迁移为本地 Python 命令行工作流。

## 使用边界

不要声称 ChatGPT 云端可以直接连接用户的 Android 设备。仓库内的 Python 脚本是本地工具，需要用户在自己的电脑上运行。ChatGPT 可以负责生成命令、调整 payload schema、编写 AutoJs6 脚本、解释日志和排查连接问题。

## 兼容目标

默认 CLI 行为兼容 AutoJs6 VSCode Extension v1.0.13：

- framed 传输：`int32BE length + int32BE frame_type`
- JSON frame type：`1`
- bytes frame type：`2`
- AutoJs6 服务端模式端口：`7347`
- AutoJs6 客户端模式 / 本地监听端口：`6347`
- attach 流程：等待设备 `hello`，再发送扩展端 `hello`
- 脚本命令：外层 `type="command"`，动作位于 `data.command`
- 项目命令：zip bytes frame 后跟 `bytes_command` JSON frame

## 推荐工作流

1. 判断连接方式：
   - AutoJs6 服务端模式 + 局域网：本地 Python 用 `send --host PHONE_IP` 连接。
   - AutoJs6 客户端模式：本地 Python 用 `listen` 等待手机连接。
   - AutoJs6 服务端模式 + USB：优先使用 `send --adb-serial DEVICE_SERIAL`；也可手动 `adb forward` 后再 `send --host 127.0.0.1`。
2. 使用 `scripts/autojs6_cli.py scan` 查看本机 IP、标准端口、ADB 可用性和设备提示。
3. 高频 USB 调试优先使用 `send --via-adb ...` 或 `send --adb-serial DEVICE_SERIAL ...`。
4. 单文件使用 `send ... run --file file.js`、`save --file file.js`、`stop --file file.js` 或 `stop-all`。
5. 项目使用 `run-project --project dir` 或 `save-project --project dir`。
6. 回归验证使用 `smoke --adb-serial DEVICE_SERIAL` 或 `smoke --host PHONE_IP`。
7. 命令异常时，使用 `--print-payload`、`raw`、`listen` 或 fake server 验证。

## 内置工具

`scripts/autojs6_cli.py` 无第三方依赖，支持：

- `scan`：输出本机网络提示、标准端口、ADB 状态、在线 ADB 设备和多设备提示。
- `send`：连接 AutoJs6 服务端模式设备并发送兼容命令；支持 `--adb-serial` / `--via-adb` 一步式 USB 转发、自动设备选择、缓存和静默 `stop-all`。
- `smoke`：通过 ADB 或 LAN 一次性执行 `run` / `stop-all` / `run-project` 验证。
- `config`：查看、清理或设置最近设备缓存。
- `listen`：接受 AutoJs6 客户端模式连接，可选择连接后立即发送命令。
- `raw`：发送精确 JSON 或 bytes，用于协议诊断。
- `adb`：提供 ADB forward/reverse 辅助命令。
- `decode-frame`：从 stdin 解码 framed bytes。

默认传输方式是 `--protocol framed`，即 8 字节 header 后接 payload。`--no-attach`、`--protocol legacy`、`--protocol plain-json`、`--protocol newline-json`、`--schema` 主要用于诊断或自定义构建。

## 参考文档

- 本地命令：`references/local-usage.zh-CN.md`
- 验证步骤：`VALIDATION.zh-CN.md`
- 架构说明：`references/architecture.zh-CN.md`
- 协议说明：`references/protocol-notes.zh-CN.md`
- 安全说明：`references/safety.zh-CN.md`
- schema 起点：`references/default-command-map.json`

## 回复模式

协助真实任务时：

1. 说明假设的连接方式和要运行的本地命令。
2. 提供需要的 AutoJs6 脚本或项目文件。
3. 给出简短排障路径：`--print-payload`、`raw`、`listen` 或 fake server。
4. 明确 Python 命令需要在用户自己的电脑上运行。

命令尽量保持可复制粘贴，不要求用户安装或使用 VSCode。
