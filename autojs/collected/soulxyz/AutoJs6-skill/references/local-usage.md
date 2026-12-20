# Local usage guide

Run these commands locally on your own computer, not in the ChatGPT sandbox.

## First-time checks

```bash
python scripts/autojs6_cli.py scan
```

The output shows candidate IPv4 addresses, standard AutoJs6 ports, and whether `adb` is visible.

Standard ports used by this bridge:

```text
7347   Python/PC connects to AutoJs6 server mode
6347   Python/PC listens for AutoJs6 client mode
20347  AutoJs6 ADB server port used by the VSCode extension
10347  HTTP command server port used by the VSCode extension
```

## LAN mode: AutoJs6 app is server, Python connects as client

1. In AutoJs6, enable server mode.
2. Find the phone's LAN IP address.
3. Send commands from the computer:

```bash
python scripts/autojs6_cli.py send --host PHONE_IP run --file main.js
python scripts/autojs6_cli.py send --host PHONE_IP save --file main.js
python scripts/autojs6_cli.py send --host PHONE_IP stop --file main.js
python scripts/autojs6_cli.py send --host PHONE_IP stop-all
```

`--port 7347` is the default for `send`, so it is usually unnecessary.

## LAN mode: Python is server, AutoJs6 app connects as client

1. Start the listener locally:

```bash
python scripts/autojs6_cli.py listen run --file main.js
```

2. In AutoJs6, enable client mode and enter the computer's IP address.
3. Keep the terminal open to receive the device hello and diagnostic frames.

`--port 6347` is the default for `listen`.

You can also listen without immediately sending a command:

```bash
python scripts/autojs6_cli.py listen
```

## USB/ADB mode

If AutoJs6 is in server mode on the phone and the phone is attached by USB:

```bash
python scripts/autojs6_cli.py adb devices
python scripts/autojs6_cli.py adb forward --local-port 7347 --remote-port 7347
python scripts/autojs6_cli.py send --host 127.0.0.1 run --file main.js
```

If your AutoJs6 build exposes the VSCode extension ADB server port instead, try:

```bash
python scripts/autojs6_cli.py adb forward --local-port 7347 --remote-port 20347
python scripts/autojs6_cli.py send --host 127.0.0.1 run --file main.js
```

If AutoJs6 is in client mode and needs to connect back to a local listener through USB, use reverse forwarding:

```bash
python scripts/autojs6_cli.py adb reverse --local-port 6347 --remote-port 6347
python scripts/autojs6_cli.py listen --bind 127.0.0.1 run --file main.js
```

## Project commands

Project commands are sent in the v1.0.13-compatible format: a zip bytes frame, then a `bytes_command` JSON frame.

```bash
python scripts/autojs6_cli.py send --host PHONE_IP run-project --project ./my-autojs6-project
python scripts/autojs6_cli.py send --host PHONE_IP save-project --project ./my-autojs6-project
```

The zip includes project files recursively, respects `project.json.ignore`, and excludes common heavy folders/files such as `.git`, `node_modules`, `dist`, `build`, and archive/package outputs.

## Payload inspection

Inspect a single-file command before sending:

```bash
python scripts/autojs6_cli.py send --host PHONE_IP --print-payload run --file main.js
```

Expected shape:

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

Inspect a project command:

```bash
python scripts/autojs6_cli.py send --host PHONE_IP --print-payload run-project --project ./my-autojs6-project
```

Expected shape:

```json
{
  "frames": [
    {"frame_type": 2, "byte_length": 1234, "md5": "..."},
    {"frame_type": 1, "json": {"type": "bytes_command", "md5": "...", "data": {"command": "run_project"}}}
  ]
}
```

## Raw diagnostics

Use raw mode only when testing exact payloads:

```bash
python scripts/autojs6_cli.py raw --host PHONE_IP --no-attach --json '{"type":"hello","data":{}}'
```

Use `--no-attach` when the peer does not send a v1.0.13 device hello first.

## Protocol switches

Default transport is `--protocol framed`: 8-byte header, `int32BE length + int32BE frame_type`, then payload bytes. JSON frames use type `1`; project zip frames use type `2`.

For older/custom builds, try diagnostics only:

```bash
--no-attach --protocol legacy --legacy-width 8
--no-attach --protocol newline-json
--no-attach --protocol plain-json
```

The command payload schema can be overridden with `--schema path/to/map.json`. Start from `references/default-command-map.json`.


## ADB multi-device usage

When both a physical phone and an emulator are connected, use `-s` / `--serial` so `adb forward` or `adb reverse` targets the intended device:

```bash
python scripts/autojs6_cli.py adb devices
python scripts/autojs6_cli.py adb -s DEVICE_SERIAL forward --local-port 17347 --remote-port 7347
python scripts/autojs6_cli.py send --host 127.0.0.1 --port 17347 run --file examples/main.js
```

If `stop-all` only returns the initial device hello, that is not necessarily a failure. Some AutoJs6 builds do not emit a detailed stopAll acknowledgement; increase `--read-timeout` if you want to wait longer for logs.

## Faster ADB workflow

Use one-step ADB forwarding instead of manual `adb forward`:

```bash
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL run --file examples/main.js
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL run-project --project ./my-project
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL stop-all --no-warn-no-ack
```

Or let the CLI select a safe default device:

```bash
python scripts/autojs6_cli.py send --via-adb run --file examples/main.js
```

Selection order: cached last serial, only physical phone, only online device. If multiple physical devices are online, the CLI asks for `--adb-serial`.

## Smoke checks

Run the common validation loop with one command:

```bash
python scripts/autojs6_cli.py smoke --adb-serial DEVICE_SERIAL
```

For LAN:

```bash
python scripts/autojs6_cli.py smoke --host PHONE_IP
```

For machine-readable logs:

```bash
python scripts/autojs6_cli.py smoke --adb-serial DEVICE_SERIAL --json
```

## Cache management

```bash
python scripts/autojs6_cli.py config show
python scripts/autojs6_cli.py config path
python scripts/autojs6_cli.py config clear
```

Override cache location:

```bash
AUTOJS6_BRIDGE_CONFIG=/path/to/config.json python scripts/autojs6_cli.py config show
```

PowerShell:

```powershell
$env:AUTOJS6_BRIDGE_CONFIG = "$PWD\autojs6-cache.json"
python scripts/autojs6_cli.py config show
```
