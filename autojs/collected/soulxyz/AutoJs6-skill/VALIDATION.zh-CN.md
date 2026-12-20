# 验证清单

以下命令都在解压后的 `autojs6-bridge` 目录内执行。

## 1. CLI 和语法检查

```bash
python scripts/autojs6_cli.py --help
python scripts/autojs6_cli.py --version
python -m compileall scripts tests
```

期望：无语法错误，版本输出为 `autojs6_cli.py 0.1.0`。

## 2. 单元测试

```bash
python -m pytest -q
```

期望：

```text
17 passed
```

如果没有安装 `pytest`，可以先手动检查 payload。

Unix/macOS：

```bash
mkdir -p examples
printf "toastLog('hello');\n" > examples/main.js
python scripts/autojs6_cli.py send --host 127.0.0.1 --print-payload run --file examples/main.js | python -m json.tool
python scripts/autojs6_cli.py send --host 127.0.0.1 --print-payload stop-all | python -m json.tool
```

Windows PowerShell：

```powershell
New-Item -ItemType Directory -Force examples | Out-Null
Set-Content -Encoding UTF8 examples\main.js "toastLog('hello');"
python scripts/autojs6_cli.py send --host 127.0.0.1 --print-payload run --file examples\main.js | python -m json.tool
python scripts/autojs6_cli.py send --host 127.0.0.1 --print-payload stop-all | python -m json.tool
```

`run` 期望结构：

```json
{
  "id": 2,
  "type": "command",
  "data": {
    "id": "/absolute/path/main.js",
    "name": "/absolute/path/main.js",
    "script": "toastLog('hello');\n",
    "command": "run"
  }
}
```

`stop-all` 期望结构：

```json
{
  "id": 2,
  "type": "command",
  "data": {
    "command": "stopAll"
  }
}
```

## 3. fake AutoJs6 server 验证

终端 A：

```bash
python -u tests/fake_autojs6_server.py
```

期望：

```text
fake AutoJs6 server listening on 127.0.0.1:7347
```

终端 B：

```bash
python scripts/autojs6_cli.py send --host 127.0.0.1 run --file examples/main.js
```

终端 A 应看到类似：

```json
{"frame_type":1,"json":{"id":1,"type":"hello","data":{"extensionVersion":"1.0.13"}}}
{"frame_type":1,"json":{"id":2,"type":"command","data":{"command":"run"}}}
```

完整 `run` JSON 还会包含 `id`、`name`、`script`。

## 4. fake 项目命令验证

创建临时项目。Unix/macOS：

```bash
mkdir -p /tmp/autojs6-demo
printf '{"ignore": []}\n' > /tmp/autojs6-demo/project.json
printf "toastLog('project');\n" > /tmp/autojs6-demo/main.js
```

Windows PowerShell：

```powershell
$dir = Join-Path $env:TEMP 'autojs6-demo'
New-Item -ItemType Directory -Force $dir | Out-Null
Set-Content -Encoding UTF8 (Join-Path $dir 'project.json') '{"ignore": []}'
Set-Content -Encoding UTF8 (Join-Path $dir 'main.js') "toastLog('project');"
```

终端 A：

```bash
python -u tests/fake_autojs6_server.py
```

终端 B。Unix/macOS：

```bash
python scripts/autojs6_cli.py send --host 127.0.0.1 run-project --project /tmp/autojs6-demo
```

Windows PowerShell：

```powershell
python scripts/autojs6_cli.py send --host 127.0.0.1 run-project --project (Join-Path $env:TEMP 'autojs6-demo')
```

终端 A 应看到：

```json
{"frame_type":1,"json":{"id":1,"type":"hello","data":{"extensionVersion":"1.0.13"}}}
{"frame_type":2,"byte_length":123}
{"frame_type":1,"json":{"type":"bytes_command","md5":"...","data":{"command":"run_project"}}}
```

## 5. 真机局域网验证

手机端：

1. 打开 AutoJs6。
2. 开启服务端模式。
3. 确认手机和电脑在同一个局域网。
4. 记下手机 IP。

电脑端：

```bash
python scripts/autojs6_cli.py send --host PHONE_IP run --file examples/main.js
```

期望：

- CLI 输出设备 `hello` frame。
- 手机执行脚本。
- 手机端或终端中能看到 AutoJs6 日志 / toast。

再测试：

```bash
python scripts/autojs6_cli.py send --host PHONE_IP stop-all
```

某些 AutoJs6 版本不会对 `stopAll` 返回明确成功回执。此时 CLI 仍应输出设备 `hello`，并在 stderr 提示类似：

```text
sent stop-all; no post-command response within 1.0s (AutoJs6 may not emit an explicit acknowledgement for stopAll)
```

## 6. ADB 验证

推荐一条命令模式：

```bash
python scripts/autojs6_cli.py adb devices
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL run --file examples/main.js
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL stop-all
```

`--adb-serial` 会自动启用 `--via-adb`，建立临时本地 forward，命令结束后清理。

手动 forward 仍然可用：

```bash
python scripts/autojs6_cli.py adb -s DEVICE_SERIAL forward --local-port 17347 --remote-port 7347
python scripts/autojs6_cli.py send --host 127.0.0.1 --port 17347 run --file examples/main.js
```

如果你的 AutoJs6 构建使用 VSCode 扩展的 ADB server 端口：

```bash
python scripts/autojs6_cli.py adb -s DEVICE_SERIAL forward --local-port 7347 --remote-port 20347
python scripts/autojs6_cli.py send --host 127.0.0.1 run --file examples/main.js
```

## 7. 一键 smoke 验证

ADB 显式设备：

```bash
python scripts/autojs6_cli.py smoke --adb-serial DEVICE_SERIAL
```

ADB 自动选择 / 缓存：

```bash
python scripts/autojs6_cli.py smoke
```

局域网：

```bash
python scripts/autojs6_cli.py smoke --host PHONE_IP
```

期望输出：

```text
AutoJs6 smoke result: PASS
target: 127.0.0.1:<local-port> via adb
- run: PASS (...ms, frames=...)
- stop-all: PASS (...ms, frames=...)
- run-project: PASS (...ms, frames=...)
```

PowerShell JSON 示例：

```powershell
python scripts/autojs6_cli.py smoke --adb-serial 10AE8Y1PBP005QJ --json | ConvertFrom-Json
```

`smoke --json` 的 stdout 应该是干净 JSON，不应混入自动选择设备或 forward 建立提示。

## 8. 自动 ADB 选择和缓存

查看缓存：

```bash
python scripts/autojs6_cli.py config show
```

清理缓存：

```bash
python scripts/autojs6_cli.py config clear
```

自动选择设备运行：

```bash
python scripts/autojs6_cli.py send --via-adb run --file examples/main.js
```

PowerShell：

```powershell
python scripts/autojs6_cli.py send --via-adb run --file .\examples\main.js
```

机器可读输出也应保持干净：

```powershell
python scripts/autojs6_cli.py send --via-adb run --file .\examples\main.js --json-lines | ConvertFrom-Json
```

如果多台真机在线，请显式传 serial：

```bash
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL run --file examples/main.js
```

## 9. 静默 stop-all

只隐藏 no-ack 提示：

```bash
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL stop-all --no-warn-no-ack
```

握手后不等待命令后续输出：

```bash
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL stop-all --fire-and-forget
```

## 10. 排障

`device hello was not received before timeout` 表示 TCP 连接没有按 AutoJs6 v1.0.13 设备协议发送 hello。检查 AutoJs6 模式、IP、端口、防火墙，以及手机和电脑是否在同一网络。

只在 fake/custom peer 诊断时使用 `--no-attach`：

```bash
python scripts/autojs6_cli.py raw --host 127.0.0.1 --no-attach --json '{"type":"hello","data":{}}'
```

用 `--print-payload` 查看即将发送的内容，不建立 socket：

```bash
python scripts/autojs6_cli.py send --host PHONE_IP --print-payload run --file examples/main.js
```
