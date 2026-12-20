---
name: autojs6-bridge
description: local-first AutoJs6 development bridge for replacing the AutoJs6 VSCode extension with Python workflows. Use when the user wants to run, save, stop, debug, or manage AutoJs6 scripts/projects from a computer without VSCode, create or adjust a Python socket bridge, troubleshoot LAN or ADB connections, inspect framed socket payloads, or package AutoJs6 automation workflows into a reusable ChatGPT skill.
---

# AutoJs6 Bridge

Use this skill to help users replace the AutoJs6 VSCode extension with a local Python workflow and reusable ChatGPT guidance.

## Operating boundary

Do not claim that ChatGPT can directly connect to the user's Android device from the cloud sandbox. The bundled Python script is a local tool the user runs on their own computer. ChatGPT should generate commands, adapt payload schemas, write AutoJs6 scripts, and troubleshoot logs.

## Compatibility target

The default CLI behavior is AutoJs6 VSCode Extension v1.0.13 compatible:

- framed transport: `int32BE length + int32BE frame_type`
- JSON frame type: `1`
- bytes frame type: `2`
- AutoJs6 server mode port: `7347`
- AutoJs6 client mode / local listener port: `6347`
- attach flow: wait for device `hello`, then send extension `hello`
- script commands: `type="command"` with `data.command`
- project commands: zip bytes frame followed by `bytes_command` JSON

## Quick workflow

1. Identify the desired connection mode:
   - AutoJs6 server mode over LAN -> local Python `send --host PHONE_IP` client.
   - AutoJs6 client mode -> local Python `listen` server.
   - AutoJs6 server mode over USB -> prefer one-step `send --adb-serial DEVICE_SERIAL`; manual `adb forward` + `send --host 127.0.0.1` is still available.
2. Use `scripts/autojs6_cli.py scan` to show candidate local IPs, expected ports, and ADB availability.
3. For fast USB work, prefer `send --via-adb ...` or `send --adb-serial DEVICE_SERIAL ...`; the CLI auto-selects the cached/only physical/only online device when safe.
4. For single-file work, use `send ... run --file file.js`, `save --file file.js`, `stop --file file.js`, or `stop-all`.
5. For project work, use `run-project --project dir` or `save-project --project dir`.
6. For regression checks, use `smoke --adb-serial DEVICE_SERIAL` or `smoke --host PHONE_IP`.
7. If commands do not work, inspect generated payloads with `--print-payload`, use `raw` with `--no-attach` for exact diagnostics, and compare against `references/default-command-map.json`.

## Bundled tool

`scripts/autojs6_cli.py` is dependency-free and supports:

- `scan`: print local network hints, standard ports, ADB availability, online ADB devices, and multi-device hints.
- `send`: connect to an AutoJs6 server-mode device and send a compatible command; supports `--adb-serial` / `--via-adb` for one-step USB forwarding, automatic ADB device selection, cache, and quiet `stop-all` modes.
- `smoke`: run one-shot `run` / `stop-all` / `run-project` validation over ADB or LAN.
- `config`: show, clear, or set the recent-device cache.
- `listen`: accept AutoJs6 client-mode device connections and optionally send a command.
- `raw`: send exact JSON or bytes for protocol diagnostics.
- `adb`: run small ADB forwarding helpers.
- `decode-frame`: decode framed bytes from stdin.

Default transport is `--protocol framed`, which writes an 8-byte header (`int32BE length + int32BE frame_type`) followed by payload bytes. Use `--no-attach`, `--protocol legacy`, `--protocol plain-json`, `--protocol newline-json`, or `--schema` only for diagnostics or custom builds.

## References

- Use `references/local-usage.md` for command examples.
- Use `VALIDATION.md` for local and fake-device validation steps.
- Use `references/architecture.md` for the VSCode-to-Python conversion model.
- Use `references/protocol-notes.md` when troubleshooting frame or schema issues.
- Use `references/safety.md` before generating or running automation scripts.
- Use `references/default-command-map.json` as the schema override starting point.

## Response pattern

When helping with a real task:

1. State the assumed connection mode and exact local command.
2. Provide the AutoJs6 script or project files needed.
3. Include a short diagnostic fallback: `--print-payload`, `raw`, `listen`, or fake server validation.
4. Mention that the Python command must run locally on the user's computer.

Keep commands copy-pasteable and avoid requiring VSCode.
