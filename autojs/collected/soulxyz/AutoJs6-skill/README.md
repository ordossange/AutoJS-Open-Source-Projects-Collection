# AutoJs6 Python Bridge Skill

Version: `0.1.0`

A local-first Python bridge for using AutoJs6 without the VSCode extension.

Chinese documentation: [README.zh-CN.md](README.zh-CN.md).

This version keeps the uploaded skill's diagnostic-oriented CLI, but changes the defaults to match AutoJs6 VSCode Extension v1.0.13:

- `send` default port: `7347`
- `listen` default port: `6347`
- framed socket protocol: `int32BE length + int32BE type`
- JSON frames: type `1`
- bytes frames: type `2`
- normal attach: wait for device `hello`, reply with extension `hello`
- script command format: `type="command"`, action in `data.command`
- project command format: zip bytes frame + `bytes_command` JSON

## Quick start

```bash
python scripts/autojs6_cli.py scan
python scripts/autojs6_cli.py send --host PHONE_IP run --file main.js
python scripts/autojs6_cli.py send --host PHONE_IP stop-all
python scripts/autojs6_cli.py send --host PHONE_IP run-project --project ./my-project

# ADB / USB one-step mode; --adb-serial implies --via-adb and creates a temporary forward:
python scripts/autojs6_cli.py adb devices
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL run --file main.js
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL run-project --project ./my-project

# Optional manual forwarding still works:
python scripts/autojs6_cli.py adb -s DEVICE_SERIAL forward --local-port 17347 --remote-port 7347
python scripts/autojs6_cli.py send --host 127.0.0.1 --port 17347 run --file main.js
```


## ADB one-step mode

For USB-connected devices, `send` can now set up and clean up a temporary ADB port forward automatically:

```bash
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL run --file examples/main.js
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL stop-all
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL run-project --project ./my-project
```

By default, short-lived ADB one-step commands choose a fresh free local port and remove the forward after the command exits. Use `--adb-local-port 17347` to force a specific local port, or `--keep-adb-forward` to keep the forward in place and reuse that port more predictably across repeated commands.

## Validate locally first

```bash
python -m compileall scripts tests
python -m pytest -q
```

Run a fake server in one terminal:

```bash
python -u tests/fake_autojs6_server.py
```

Send a command from another terminal:

```bash
python scripts/autojs6_cli.py send --host 127.0.0.1 run --file examples/main.js
```

See `VALIDATION.md` for detailed validation steps.

## Notes on command feedback

Some AutoJs6 commands, especially `stop-all`, may not emit an explicit success acknowledgement. The CLI now prints a stderr notice when `stop-all` was sent but no post-command frame was received within `--read-timeout`; increase `--read-timeout` if you expect delayed logs.

## High-frequency workflow helpers

### One-step ADB with automatic device selection

If you omit `--adb-serial`, the CLI now tries to reduce repeated typing:

1. reuse the cached last ADB serial when it is still online;
2. otherwise select the only physical phone when exactly one physical phone is online;
3. otherwise select the only online device;
4. otherwise stop and ask for `--adb-serial`.

```bash
python scripts/autojs6_cli.py send --via-adb run --file examples/main.js
python scripts/autojs6_cli.py send --via-adb stop-all --no-warn-no-ack
```

For deterministic multi-device work, still prefer explicit serials:

```bash
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL run --file examples/main.js
```

### Smoke test

Run the common regression loop with one command:

```bash
python scripts/autojs6_cli.py smoke --adb-serial DEVICE_SERIAL
```

It performs:

- `run`
- `stop-all`
- `run-project`

Use JSON output for CI/log parsing:

```bash
python scripts/autojs6_cli.py smoke --adb-serial DEVICE_SERIAL --json
```

`smoke --json` and `send --json-lines` keep stdout machine-readable; helper messages from automatic ADB selection and temporary forward setup stay off stdout so they are safe to pipe into JSON parsers.

LAN mode is also supported:

```bash
python scripts/autojs6_cli.py smoke --host PHONE_IP
```

### Recent-device cache

The CLI stores the last successful ADB serial and ports in `~/.autojs6-bridge.json` by default.

```bash
python scripts/autojs6_cli.py config show
python scripts/autojs6_cli.py config path
python scripts/autojs6_cli.py config clear
```

Disable cache reads/writes for a single command:

```bash
python scripts/autojs6_cli.py send --via-adb --no-cache run --file examples/main.js
```

### Quiet stop-all

For frequent test loops where no explicit AutoJs6 ack is expected:

```bash
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL stop-all --no-warn-no-ack
python scripts/autojs6_cli.py send --adb-serial DEVICE_SERIAL stop-all --fire-and-forget
```
