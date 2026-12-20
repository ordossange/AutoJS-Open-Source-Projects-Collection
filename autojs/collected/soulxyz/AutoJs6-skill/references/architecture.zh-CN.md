# 架构说明

这个 Skill 把以 VSCode 扩展为中心的 AutoJs6 工作流，转换成本地优先的 Python CLI + ChatGPT 指南。

## 概念映射

| VSCode 扩展功能 | Python + Skill 替代方式 |
|---|---|
| 命令面板动作 | `scripts/autojs6_cli.py send ...` 或 `listen ...` 子命令 |
| 设备连接 UI | 终端中的 `scan`、`listen`、`send`、`adb` 辅助命令 |
| 输出面板日志 | 终端中打印解码后的 socket frame / JSON / 文本 |
| 运行/保存当前文件 | `run --file file.js` 和 `save --file file.js` |
| 运行/保存项目 | `run-project --project dir` 和 `save-project --project dir`，底层为 zip frame + `bytes_command` |
| 停止/停止全部 | `stop --file file.js` 和 `stop-all` |
| 设备选择 | `--host`、`--adb-serial`、`--via-adb` 自动选择和缓存 |
| 回归验证 | `smoke --adb-serial DEVICE_SERIAL` 或 `smoke --host PHONE_IP` |

## 本地优先边界

ChatGPT Skill 可以打包可复用说明和 Python 代码，但云端 ChatGPT 不能直接访问用户私有局域网中的手机。这个仓库中的 Python 脚本应被视为用户本地电脑上运行的工具。ChatGPT 负责生成命令、调整 schema、解释日志和编写 AutoJs6 脚本。

## 为什么要改造原上传 Skill

原上传 Skill 是不错的 socket 诊断壳，但默认行为偏通用，和 AutoJs6 VSCode Extension v1.0.13 不完全一致。本版本保留诊断工具，同时把默认行为改为兼容 AutoJs6 扩展：

- 默认 `send` 端口为 `7347`。
- 默认 `listen` 端口为 `6347`。
- 默认 hello 为 `{extensionVersion: "1.0.13"}`。
- 默认脚本命令为 `type="command"` + `data.command`。
- 项目命令从 JSON `files[]` 改为 zip bytes frame + `bytes_command`。
- `listen` 可以不带命令，只接收连接和日志。
- ADB 高频调试可用 `send --adb-serial` / `send --via-adb` 一步完成。

## 推荐实现和验证阶段

1. 使用 `scan` 确认 IP、端口、ADB 可用性。
2. 使用 `VALIDATION.zh-CN.md` 中的 fake server 验证本地分帧逻辑。
3. 用 `--print-payload` 检查一个 `run` 命令和一个 `run-project` 命令。
4. 测试局域网服务端模式：AutoJs6 手机端监听 `7347`，Python 连接。
5. 测试客户端模式：Python 监听 `6347`，AutoJs6 连接回来。
6. 最后再接入 ADB，一步式 USB 调试优先使用 `send --adb-serial`。
