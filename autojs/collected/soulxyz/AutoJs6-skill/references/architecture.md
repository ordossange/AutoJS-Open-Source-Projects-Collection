# Architecture notes

This skill converts the VSCode-extension-centric AutoJs6 workflow into a local-first Python workflow plus ChatGPT guidance.

## Conceptual mapping

| VSCode extension feature | Python + skill replacement |
|---|---|
| command palette actions | `scripts/autojs6_cli.py send ...` or `listen ...` subcommands |
| device connection UI | terminal `scan`, `listen`, `send`, and `adb` helpers |
| output panel logs | decoded socket frames printed as JSON/text in the terminal |
| run/save current file | `run --file file.js` and `save --file file.js` |
| run/save project | zip frame + `bytes_command` via `run-project --project dir` and `save-project --project dir` |
| stop/stop-all | `stop --file file.js` and `stop-all` |
| device selection | run one command per `--host`, or keep multiple listener terminals |

## Local-first boundary

A ChatGPT Skill can package reusable instructions and Python code, but it cannot directly reach the user's phone on a private LAN from the cloud sandbox. Treat the bundled Python script as a local tool that the user runs on their own computer. ChatGPT uses this skill to generate commands, adjust schemas, debug payloads, and write AutoJs6 scripts/projects.

## Why this version changed the original uploaded skill

The uploaded skill was a good diagnostic shell, but its defaults were generic. This optimized version keeps the shell and diagnostic tools, while changing the default behavior to match AutoJs6 VSCode Extension v1.0.13:

- default `send` port changed from `9317` to `7347`
- default `listen` port changed to `6347`
- default hello changed to `{extensionVersion: "1.0.13"}`
- default script commands changed to `type="command"` plus `data.command`
- project commands changed from JSON `files[]` to zip bytes frame plus `bytes_command`
- `listen` can now run without a command

## Recommended implementation phases

1. Use `scan` to confirm IPs, ports, and ADB availability.
2. Use fake server validation from `VALIDATION.md` to verify local framing.
3. Verify `--print-payload` for one `run` command and one `run-project` command.
4. Test LAN server mode: AutoJs6 listens on the phone, Python connects to port `7347`.
5. Test client mode: Python listens on port `6347`, AutoJs6 connects back.
6. Add ADB forwarding only after LAN mode is confirmed.
