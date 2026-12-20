# 本地使用指南

这些命令都需要在你自己的电脑上运行，不是在 ChatGPT 沙箱中运行。

## 第一次检查

```bash
python scripts/autojs6_cli.py scan
```

输出会展示本机候选 IPv4 地址、AutoJs6 标准端口、ADB 是否可用、在线设备和多设备提示。

本工具使用的标准端口：

```text
7347   Python/PC 连接 AutoJs6 服务端模式
6347   Python/PC 监听 AutoJs6 客户端模式
20347  VSCode 扩展中使用的 AutoJs6 ADB server 端口
10347  VSCode 扩展中使用的 HTTP command server 端口
```

## 局域网模式：AutoJs6 是服务端，Python 作为客户端连接

1. 在 AutoJs6 中开启服务端模式。
2. 找到手机局域网 IP。
3. 电脑发送命令：

```bash
python scripts/autojs6_cli.py send --host PHONE_IP run --file main.js
python scripts/autojs6_cli.py send --host PHONE_IP save --file main.js
python scripts/autojs6_cli.py send --host PHONE_IP stop --file main.js
python scripts/autojs6_cli.py send --host PHONE_IP stop-all
```

`send` 默认端口是 `7347`，通常不需要额外传 `--port`。

## 局域网模式：Python 是服务端，AutoJs6 作为客户端连接

先在电脑启动监听：

```bash
python scripts/autojs6_cli.py listen run --file main.js
```

然后在 AutoJs6 中开启客户端模式，填入电脑 IP。保持终端打开，用于接收设备 hello 和后续日志。

`listen` 默认端口是 `6347`。

也可以只监听、不立即发送命令：

```bash
python scripts/autojs6_cli.py listen
```

## USB / ADB 模式

推荐使用一步式 ADB：

```bash
python scripts/autojs6_cli.py adb devices
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL run --file main.js
```

`--adb-serial` 会建立临时 `adb forward`，通过 `127.0.0.1` 连接手机上的 AutoJs6 服务端，命令结束后自动清理。

也可以手动 forward：

```bash
python scripts/autojs6_cli.py adb -s DEVICE_SERIAL forward --local-port 17347 --remote-port 7347
python scripts/autojs6_cli.py send --host 127.0.0.1 --port 17347 run --file main.js
```

如果你的 AutoJs6 构建暴露的是 VSCode 扩展 ADB server 端口，可以尝试：

```bash
python scripts/autojs6_cli.py adb -s DEVICE_SERIAL forward --local-port 7347 --remote-port 20347
python scripts/autojs6_cli.py send --host 127.0.0.1 run --file main.js
```

如果 AutoJs6 是客户端模式，需要通过 USB 连接回本地监听，可以使用 reverse：

```bash
python scripts/autojs6_cli.py adb -s DEVICE_SERIAL reverse --local-port 6347 --remote-port 6347
python scripts/autojs6_cli.py listen --bind 127.0.0.1 run --file main.js
```

## 多设备 ADB

如果同时连接真机和模拟器，使用 `-s` / `--serial` 指定目标设备：

```bash
python scripts/autojs6_cli.py adb devices
python scripts/autojs6_cli.py adb -s DEVICE_SERIAL forward --local-port 17347 --remote-port 7347
python scripts/autojs6_cli.py send --host 127.0.0.1 --port 17347 run --file examples/main.js
```

一步式 ADB 也支持指定 serial：

```bash
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL run --file examples/main.js
```

也可以让 CLI 在安全时自动选择：

```bash
python scripts/autojs6_cli.py send --via-adb run --file examples/main.js
```

选择顺序：缓存的上次设备、唯一真机、唯一在线设备。多台真机同时在线时会要求显式传 `--adb-serial`。

## 项目命令

项目命令使用 v1.0.13 兼容格式：先发送 zip bytes frame，再发送 `bytes_command` JSON frame。

```bash
python scripts/autojs6_cli.py send --host PHONE_IP run-project --project ./my-autojs6-project
python scripts/autojs6_cli.py send --host PHONE_IP save-project --project ./my-autojs6-project
```

zip 会递归包含项目文件，读取 `project.json.ignore`，并排除常见重目录或产物，例如 `.git`、`node_modules`、`dist`、`build`、压缩包和 APK/AAB。

## 高频 ADB 工作流

```bash
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL run --file examples/main.js
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL run-project --project ./my-project
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL stop-all --no-warn-no-ack
```

固定本地端口：

```bash
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL --adb-local-port 17347 run --file examples/main.js
```

保留 forward：

```bash
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL --keep-adb-forward run --file examples/main.js
```

## Smoke 检查

常用验证一条命令跑完：

```bash
python scripts/autojs6_cli.py smoke --adb-serial DEVICE_SERIAL
```

局域网：

```bash
python scripts/autojs6_cli.py smoke --host PHONE_IP
```

机器可读日志：

```bash
python scripts/autojs6_cli.py smoke --adb-serial DEVICE_SERIAL --json
```

PowerShell：

```powershell
python scripts/autojs6_cli.py smoke --adb-serial 10AE8Y1PBP005QJ --json | ConvertFrom-Json
```

## 缓存管理

```bash
python scripts/autojs6_cli.py config show
python scripts/autojs6_cli.py config path
python scripts/autojs6_cli.py config clear
```

覆盖缓存位置。Unix/macOS：

```bash
AUTOJS6_BRIDGE_CONFIG=/path/to/config.json python scripts/autojs6_cli.py config show
```

PowerShell：

```powershell
$env:AUTOJS6_BRIDGE_CONFIG = "$PWD\autojs6-cache.json"
python scripts/autojs6_cli.py config show
```

## Payload 检查

检查单文件命令，不实际发送：

```bash
python scripts/autojs6_cli.py send --host PHONE_IP --print-payload run --file main.js
```

期望结构：

```json
{
  "id": 2,
  "type": "command",
  "data": {
    "id": "/absolute/path/main.js",
    "name": "/absolute/path/main.js",
    "script": "...",
    "command": "run"
  }
}
```

检查项目命令：

```bash
python scripts/autojs6_cli.py send --host PHONE_IP --print-payload run-project --project ./my-autojs6-project
```

期望结构：

```json
{
  "frames": [
    {"frame_type": 2, "byte_length": 1234, "md5": "..."},
    {"frame_type": 1, "json": {"type": "bytes_command", "md5": "...", "data": {"command": "run_project"}}}
  ]
}
```

## Raw 诊断

只在需要测试精确 payload 时使用 raw：

```bash
python scripts/autojs6_cli.py raw --host PHONE_IP --no-attach --json '{"type":"hello","data":{}}'
```

当对端不会先发送 v1.0.13 设备 hello 时，才使用 `--no-attach`。

## 协议切换

默认传输是 `--protocol framed`：8 字节 header，`int32BE length + int32BE frame_type`，后接 payload。JSON frame type 为 `1`，项目 zip frame type 为 `2`。

旧版或自定义构建仅作诊断时可以尝试：

```bash
--no-attach --protocol legacy --legacy-width 8
--no-attach --protocol newline-json
--no-attach --protocol plain-json
```

命令 payload schema 可用 `--schema path/to/map.json` 覆盖，起点可以参考 `references/default-command-map.json`。

## stop-all 说明

如果 `stop-all` 只返回初始设备 hello，不一定表示失败。部分 AutoJs6 构建不会返回详细 stopAll ack；需要等待更久时增加 `--read-timeout`，需要静默时使用 `--no-warn-no-ack`。
