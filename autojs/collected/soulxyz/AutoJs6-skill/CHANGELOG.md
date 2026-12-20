# Changelog

## 0.1.0

Initial public baseline for the AutoJs6 Python Bridge Skill.

Included features:

- AutoJs6 VSCode Extension v1.0.13 compatible framed socket protocol.
- LAN `send` and `listen` workflows.
- One-step ADB mode with `send --adb-serial` / `send --via-adb`.
- Automatic ADB device selection when safe.
- `smoke` command for one-command regression validation.
- `config` command for recent-device cache management.
- Compatible script commands: `run`, `save`, `stop`, `stop-all`.
- Compatible project commands: zip bytes frame + `bytes_command` JSON.
- Diagnostic commands: `scan`, `raw`, `adb`, `decode-frame`, `--print-payload`.
- Fake AutoJs6 server and pytest regression tests.
- English and Simplified Chinese documentation.
