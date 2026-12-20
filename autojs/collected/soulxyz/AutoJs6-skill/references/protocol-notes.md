# Protocol notes

## Default compatibility target

This bridge defaults to the protocol used by AutoJs6 VSCode Extension v1.0.13.

### Frame format

```text
0               4               8
+---------------+---------------+-------------------+
| int32 length  | int32 type    | payload bytes     |
| big endian    | big endian    | JSON or zip bytes |
+---------------+---------------+-------------------+
```

Frame types:

```text
1 = JSON
2 = bytes
```

The decoder validates non-negative lengths and caps payloads at 64 MiB by default.

## Attach handshake

For normal `send` and `listen` usage, the bridge expects the AutoJs6 side to send a `hello` JSON frame first. The bridge then replies with:

```json
{
  "id": 1,
  "type": "hello",
  "data": {
    "extensionVersion": "1.0.13"
  }
}
```

Then the bridge sends the requested command as message `id = 2`.

Use `--no-attach` only for raw diagnostics or peers that do not implement the v1.0.13 hello flow.

## Script commands

Run/save/stop use outer `type = "command"`. The actual action is stored in `data.command`.

```json
{
  "id": 2,
  "type": "command",
  "data": {
    "id": "/absolute/path/main.js",
    "name": "/absolute/path/main.js",
    "script": "toastLog('hello')",
    "command": "run"
  }
}
```

`stop-all` uses:

```json
{
  "id": 2,
  "type": "command",
  "data": {
    "command": "stopAll"
  }
}
```

## Project commands

Project commands are two frames:

1. A bytes frame containing a zip archive.
2. A JSON frame containing `type = "bytes_command"`.

```json
{
  "type": "bytes_command",
  "md5": "<zip md5>",
  "data": {
    "id": "/absolute/project/path",
    "name": "/absolute/project/path",
    "deletedFiles": [],
    "override": false,
    "command": "run_project"
  }
}
```

`save-project` changes `data.command` to `save_project`.

## What is still configurable

- Transport: `framed`, `legacy`, `plain-json`, `newline-json`.
- Frame type for raw JSON diagnostics via `--frame-type`.
- Command JSON templates via `--schema`.
- Attach behavior via `--no-attach`.

These options are diagnostic escape hatches; the default path should be used first.
