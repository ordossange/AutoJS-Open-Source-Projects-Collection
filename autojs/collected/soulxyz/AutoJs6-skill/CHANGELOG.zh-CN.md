# 更新日志

## 0.1.0

AutoJs6 Python Bridge Skill 的初始公开基线版本。

包含能力：

- 兼容 AutoJs6 VSCode Extension v1.0.13 的 framed socket 协议。
- 支持局域网 `send` 和 `listen` 工作流。
- 支持 `send --adb-serial` / `send --via-adb` 一步式 USB/ADB 调试。
- 在安全时自动选择 ADB 设备。
- 新增 `smoke` 一键回归验证命令。
- 新增 `config` 最近设备缓存管理命令。
- 兼容脚本命令：`run`、`save`、`stop`、`stop-all`。
- 兼容项目命令：zip bytes frame + `bytes_command` JSON frame。
- 诊断命令：`scan`、`raw`、`adb`、`decode-frame`、`--print-payload`。
- 提供 fake AutoJs6 server 和 pytest 回归测试。
- 提供英文和简体中文文档。
