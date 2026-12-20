# AutoJs6 Python Bridge Skill

版本：`0.1.0`

这是一个本地优先的 AutoJs6 Python 桥接工具，用来替代 AutoJs6 VSCode 扩展的常用工作流。它不会让 ChatGPT 云端直接连接你的手机；你需要在自己的电脑上运行 `scripts/autojs6_cli.py`。

本工具默认兼容 **AutoJs6 VSCode Extension v1.0.13** 的通信方式：

- `send` 默认端口：`7347`
- `listen` 默认端口：`6347`
- Socket 分帧：`int32BE length + int32BE type`
- JSON frame 类型：`1`
- bytes frame 类型：`2`
- 正常握手：等待设备 `hello`，再回复扩展端 `hello`
- 脚本命令：外层 `type="command"`，动作放在 `data.command`
- 项目命令：先发送 zip bytes frame，再发送 `bytes_command` JSON frame

英文文档见：[README.md](README.md)。

## 快速开始

进入解压后的 `autojs6-bridge` 目录：

```bash
python scripts/autojs6_cli.py --version
python scripts/autojs6_cli.py scan
```

局域网模式，AutoJs6 手机端开启服务端：

```bash
python scripts/autojs6_cli.py send --host PHONE_IP run --file main.js
python scripts/autojs6_cli.py send --host PHONE_IP stop-all
python scripts/autojs6_cli.py send --host PHONE_IP run-project --project ./my-project
```

USB / ADB 一步直连模式：

```bash
python scripts/autojs6_cli.py adb devices
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL run --file main.js
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL run-project --project ./my-project
```

也可以让工具在安全时自动选择设备：

```bash
python scripts/autojs6_cli.py send --via-adb run --file examples/main.js
```

自动选择规则：

1. 显式传了 `--adb-serial` 时优先使用它。
2. 缓存中的上次设备仍在线时复用缓存。
3. 只有一台真机在线时自动选择真机。
4. 只有一台在线设备时自动选择该设备。
5. 多台设备都在线且无法安全判断时，要求手动传 `--adb-serial`。

## 常用命令

运行单文件：

```bash
python scripts/autojs6_cli.py send --host PHONE_IP run --file examples/main.js
```

保存单文件到设备：

```bash
python scripts/autojs6_cli.py send --host PHONE_IP save --file examples/main.js
```

停止当前脚本：

```bash
python scripts/autojs6_cli.py send --host PHONE_IP stop --file examples/main.js
```

停止所有脚本：

```bash
python scripts/autojs6_cli.py send --host PHONE_IP stop-all
```

项目运行：

```bash
python scripts/autojs6_cli.py send --host PHONE_IP run-project --project ./my-project
```

项目保存：

```bash
python scripts/autojs6_cli.py send --host PHONE_IP save-project --project ./my-project
```

## 高频调试工作流

### ADB 一步运行

```bash
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL run --file examples/main.js
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL stop-all --no-warn-no-ack
```

`--adb-serial` 会自动：

1. 建立临时 `adb forward`。
2. 通过 `127.0.0.1:<local-port>` 连接 AutoJs6。
3. 发送命令。
4. 命令结束后清理临时 forward。

需要固定本地端口时：

```bash
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL --adb-local-port 17347 run --file examples/main.js
```

需要保留 forward 时：

```bash
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL --keep-adb-forward run --file examples/main.js
```

### 一键 smoke 验证

```bash
python scripts/autojs6_cli.py smoke --adb-serial DEVICE_SERIAL
```

它会自动跑：

- `run`
- `stop-all`
- `run-project`

输出 JSON，方便记录日志：

```bash
python scripts/autojs6_cli.py smoke --adb-serial DEVICE_SERIAL --json
```

局域网 smoke：

```bash
python scripts/autojs6_cli.py smoke --host PHONE_IP
```

### 缓存管理

默认缓存文件：`~/.autojs6-bridge.json`

```bash
python scripts/autojs6_cli.py config show
python scripts/autojs6_cli.py config path
python scripts/autojs6_cli.py config clear
```

单次禁用缓存：

```bash
python scripts/autojs6_cli.py send --via-adb --no-cache run --file examples/main.js
```

### 静默 stop-all

某些 AutoJs6 版本对 `stopAll` 不会返回明确成功回执。高频测试时可以静默该提示：

```bash
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL stop-all --no-warn-no-ack
```

完全不等待命令后续输出：

```bash
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL stop-all --fire-and-forget
```

## 本地验证

```bash
python -m compileall scripts tests
python -m pytest -q
```

启动假 AutoJs6 服务端：

```bash
python -u tests/fake_autojs6_server.py
```

另开一个终端发送命令：

```bash
python scripts/autojs6_cli.py send --host 127.0.0.1 run --file examples/main.js
```

更多验证步骤见：[VALIDATION.zh-CN.md](VALIDATION.zh-CN.md)。

## Windows PowerShell 快速示例

```powershell
python scripts/autojs6_cli.py adb devices
python scripts/autojs6_cli.py send --adb-serial 10AE8Y1PBP005QJ run --file .\examples\main.js
python scripts/autojs6_cli.py send --adb-serial 10AE8Y1PBP005QJ stop-all --no-warn-no-ack
python scripts/autojs6_cli.py smoke --adb-serial 10AE8Y1PBP005QJ --json | ConvertFrom-Json
```

## 诊断命令

查看生成的 JSON，不真正连接设备：

```bash
python scripts/autojs6_cli.py send --host PHONE_IP --print-payload run --file examples/main.js
```

发送原始 JSON，用于协议排查：

```bash
python scripts/autojs6_cli.py raw --host PHONE_IP --no-attach --json '{"type":"hello","data":{}}'
```

解码 framed 数据：

```bash
python scripts/autojs6_cli.py decode-frame < frame.bin
```

## 注意

AutoJs6 脚本可能通过无障碍、文件系统、网络等能力影响设备行为。运行脚本前请确认脚本逻辑可审计，不要运行来源不明或包含隐蔽网络请求、凭据读取、破坏性文件操作的脚本。
