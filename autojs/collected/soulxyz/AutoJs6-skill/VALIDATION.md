# Validation checklist

Run these commands inside the extracted `autojs6-bridge` folder.

## 1. CLI and syntax check

```bash
python scripts/autojs6_cli.py --help
python -m compileall scripts tests
```

Expected: no syntax errors.

## 2. Unit tests

```bash
python -m pytest -q
```

Expected:

```text
17 passed
```

If `pytest` is not installed, still run the payload checks manually:

Unix/macOS shell:

```bash
mkdir -p examples
printf "toastLog('hello');\n" > examples/main.js
python scripts/autojs6_cli.py send --host 127.0.0.1 --print-payload run --file examples/main.js | python -m json.tool
python scripts/autojs6_cli.py send --host 127.0.0.1 --print-payload stop-all | python -m json.tool
```

Windows PowerShell:

```powershell
New-Item -ItemType Directory -Force examples | Out-Null
Set-Content -Encoding UTF8 examples\main.js "toastLog('hello');"
python scripts/autojs6_cli.py send --host 127.0.0.1 --print-payload run --file examples\main.js | python -m json.tool
python scripts/autojs6_cli.py send --host 127.0.0.1 --print-payload stop-all | python -m json.tool
```

Expected `run` shape:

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

Expected `stop-all` shape:

```json
{
  "id": 2,
  "type": "command",
  "data": {
    "command": "stopAll"
  }
}
```

## 3. Fake AutoJs6 server validation

Terminal A:

```bash
python -u tests/fake_autojs6_server.py
```

Expected:

```text
fake AutoJs6 server listening on 127.0.0.1:7347
```

Terminal B:

```bash
python scripts/autojs6_cli.py send --host 127.0.0.1 run --file examples/main.js
```

Terminal A should show:

```json
{"frame_type":1,"json":{"id":1,"type":"hello","data":{"extensionVersion":"1.0.13"}}}
{"frame_type":1,"json":{"id":2,"type":"command","data":{"command":"run"}}}
```

The full `run` JSON also includes `id`, `name`, and `script`.

## 4. Fake project command validation

Create a temporary project. Unix/macOS shell:

```bash
mkdir -p /tmp/autojs6-demo
printf '{"ignore": []}\n' > /tmp/autojs6-demo/project.json
printf "toastLog('project');\n" > /tmp/autojs6-demo/main.js
```

Windows PowerShell:

```powershell
$dir = Join-Path $env:TEMP 'autojs6-demo'
New-Item -ItemType Directory -Force $dir | Out-Null
Set-Content -Encoding UTF8 (Join-Path $dir 'project.json') '{"ignore": []}'
Set-Content -Encoding UTF8 (Join-Path $dir 'main.js') "toastLog('project');"
```

Terminal A:

```bash
python -u tests/fake_autojs6_server.py
```

Terminal B. Unix/macOS shell:

```bash
python scripts/autojs6_cli.py send --host 127.0.0.1 run-project --project /tmp/autojs6-demo
```

Windows PowerShell:

```powershell
python scripts/autojs6_cli.py send --host 127.0.0.1 run-project --project (Join-Path $env:TEMP 'autojs6-demo')
```

Terminal A should show:

```json
{"frame_type":1,"json":{"id":1,"type":"hello","data":{"extensionVersion":"1.0.13"}}}
{"frame_type":2,"byte_length":123}
{"frame_type":1,"json":{"type":"bytes_command","md5":"...","data":{"command":"run_project"}}}
```

## 5. Real phone validation over LAN

Phone side:

1. Open AutoJs6.
2. Enable server mode.
3. Confirm phone and computer are on the same LAN.
4. Note the phone IP.

Computer side:

```bash
python scripts/autojs6_cli.py send --host PHONE_IP run --file examples/main.js
```

Expected:

- the CLI prints the device `hello` frame
- the phone runs the script
- AutoJs6 logs or toasts appear on the phone

Then test:

```bash
python scripts/autojs6_cli.py send --host PHONE_IP stop-all
```

If AutoJs6 does not return an explicit acknowledgement, the CLI should still print the device `hello` frame and a stderr notice similar to:

```text
sent stop-all; no post-command response within 1.0s (AutoJs6 may not emit an explicit acknowledgement for stopAll)
```

## 6. ADB validation

Recommended one-step mode:

```bash
python scripts/autojs6_cli.py adb devices
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL run --file examples/main.js
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL stop-all
```

`--adb-serial` implies `--via-adb`: it creates a temporary local forward to the Android AutoJs6 server port, sends the command through `127.0.0.1`, and removes the forward on exit. When `--adb-local-port` is omitted, short-lived commands now prefer a fresh free local port instead of reusing an old cached one.

Manual forwarding still works:

```bash
python scripts/autojs6_cli.py adb -s DEVICE_SERIAL forward --local-port 17347 --remote-port 7347
python scripts/autojs6_cli.py send --host 127.0.0.1 --port 17347 run --file examples/main.js
```

If your AutoJs6 build uses the VSCode extension ADB server port:

```bash
python scripts/autojs6_cli.py adb forward --local-port 7347 --remote-port 20347
python scripts/autojs6_cli.py send --host 127.0.0.1 run --file examples/main.js
```

## 7. Troubleshooting

`device hello was not received before timeout` means the TCP connection did not behave like AutoJs6 v1.0.13 server/client mode. Check the AutoJs6 mode, IP, port, firewall, and whether the phone and computer are on the same network.

Use `--no-attach` only when talking to fake/custom peers:

```bash
python scripts/autojs6_cli.py raw --host 127.0.0.1 --no-attach --json '{"type":"hello","data":{}}'
```

Use `--print-payload` to inspect what would be sent without opening a socket.


## 8. One-command smoke validation

ADB mode with explicit device:

```bash
python scripts/autojs6_cli.py smoke --adb-serial DEVICE_SERIAL
```

ADB mode with automatic selection/cache:

```bash
python scripts/autojs6_cli.py smoke
```

LAN mode:

```bash
python scripts/autojs6_cli.py smoke --host PHONE_IP
```

Expected output:

```text
AutoJs6 smoke result: PASS
target: 127.0.0.1:<local-port> via adb
- run: PASS (...ms, frames=...)
- stop-all: PASS (...ms, frames=...)
- run-project: PASS (...ms, frames=...)
```

PowerShell example:

```powershell
python scripts/autojs6_cli.py smoke --adb-serial 10AE8Y1PBP005QJ --json | ConvertFrom-Json
```

`smoke --json` should be parseable as JSON without extra helper lines mixed into stdout.

## 9. Automatic ADB selection and cache

Show the cache:

```bash
python scripts/autojs6_cli.py config show
```

Clear the cache:

```bash
python scripts/autojs6_cli.py config clear
```

Run using automatic selection. This will reuse the cached serial when online, or choose the only physical phone / only online device:

```bash
python scripts/autojs6_cli.py send --via-adb run --file examples/main.js
```

PowerShell equivalent:

```powershell
python scripts/autojs6_cli.py send --via-adb run --file .\examples\main.js
```

For machine-readable output, this should also stay clean:

```powershell
python scripts/autojs6_cli.py send --via-adb run --file .\examples\main.js --json-lines | ConvertFrom-Json
```

If multiple physical devices are online, pass the serial explicitly:

```bash
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL run --file examples/main.js
```

## 10. Quiet stop-all modes

Suppress only the no-ack notice:

```bash
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL stop-all --no-warn-no-ack
```

Skip post-command reads entirely after the attach handshake:

```bash
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL stop-all --fire-and-forget
```
