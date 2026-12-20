# 协议说明

## 默认兼容目标

本桥接工具默认兼容 AutoJs6 VSCode Extension v1.0.13 使用的协议。

## Frame 格式

```text
0               4               8
+---------------+---------------+-------------------+
| int32 length  | int32 type    | payload bytes     |
| big endian    | big endian    | JSON or zip bytes |
+---------------+---------------+-------------------+
```

Frame 类型：

```text
1 = JSON
2 = bytes
```

解码器会校验长度非负，并默认限制 payload 最大 64 MiB。

## Attach 握手

正常 `send` 和 `listen` 流程中，桥接工具期望 AutoJs6 侧先发送 `hello` JSON frame。随后桥接工具回复：

```json
{
  "id": 1,
  "type": "hello",
  "data": {
    "extensionVersion": "1.0.13"
  }
}
```

之后请求命令使用消息 `id = 2`。

只在 raw 诊断或对端不实现 v1.0.13 hello 流程时使用 `--no-attach`。

## 脚本命令

`run` / `save` / `stop` 使用外层 `type = "command"`，真正动作放在 `data.command`。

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

`stop-all` 使用：

```json
{
  "id": 2,
  "type": "command",
  "data": {
    "command": "stopAll"
  }
}
```

## 项目命令

项目命令由两个 frame 组成：

1. bytes frame：payload 是 zip 包。
2. JSON frame：`type = "bytes_command"`。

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

`save-project` 会把 `data.command` 改为 `save_project`。

## 可配置项

这些选项主要用于诊断或自定义构建：

- 传输方式：`framed`、`legacy`、`plain-json`、`newline-json`
- raw JSON 诊断的 frame type：`--frame-type`
- 命令 JSON 模板：`--schema`
- attach 行为：`--no-attach`

优先使用默认路径，只有排障时再切换这些选项。
