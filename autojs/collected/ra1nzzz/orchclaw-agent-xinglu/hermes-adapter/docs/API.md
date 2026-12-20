# API Reference

Hermes Adapter API 文档。

---

## 目录

1. [HermesAdapter 类](#hermesadapter-类)
2. [配置参数](#配置参数)
3. [核心方法](#核心方法)
4. [数据模型](#数据模型)
5. [异常处理](#异常处理)
6. [使用示例](#使用示例)

---

## HermesAdapter 类

`hermes_adapter.HermesAdapter`

Hermes Agent 适配器主类，继承自 `OrchClawAdapterBase`。通过子进程调用 Hermes CLI 执行任务。

### 构造函数

```python
HermesAdapter(
    hub_url: str,
    agent_id: str,
    token: str,
    hermes_cmd: str = "hermes",
    hermes_timeout: int = 120,
    work_dir: Optional[str] = None,
    **kwargs
)
```

**参数:**

| 参数 | 类型 | 必需 | 描述 |
|------|------|------|------|
| `hub_url` | `str` | ✅ | OrchClaw Hub WebSocket URL |
| `agent_id` | `str` | ✅ | Agent 唯一标识符 |
| `token` | `str` | ✅ | Hub 认证令牌 |
| `hermes_cmd` | `str` | ❌ | Hermes CLI 命令或路径 (默认: `"hermes"`) |
| `hermes_timeout` | `int` | ❌ | 命令超时时间（秒） (默认: `120`) |
| `work_dir` | `str \| None` | ❌ | 工作目录，None 表示使用当前目录 |
| `**kwargs` | `dict` | ❌ | 传递给父类 `OrchClawAdapterBase` 的其他参数 |

**示例:**

```python
adapter = HermesAdapter(
    hub_url="ws://localhost:3009/ws",
    agent_id="my-agent",
    token="secret-token",
    hermes_cmd="/usr/local/bin/hermes",
    hermes_timeout=180,
    work_dir="/tmp/hermes-work",
)
```

---

## 配置参数

### 环境变量

所有配置参数都可以通过环境变量设置：

| 环境变量 | 对应参数 | 描述 |
|---------|---------|------|
| `HERMES_HUB_URL` | `hub_url` | Hub WebSocket URL |
| `HERMES_AGENT_ID` | `agent_id` | Agent 唯一 ID |
| `HERMES_TOKEN` | `token` | 认证令牌 |
| `HERMES_CMD` | `hermes_cmd` | Hermes CLI 命令 |
| `HERMES_TIMEOUT` | `hermes_timeout` | 超时时间（秒） |
| `HERMES_WORK_DIR` | `work_dir` | 工作目录 |

### 配置文件

在项目根目录创建 `config.yaml`:

```yaml
hub_url: "wss://your-hub.example.com/ws"
agent_id: "your-agent-id"
token: "your-secret-token"
hermes_cmd: "hermes"
hermes_timeout: 120
work_dir: "/path/to/workdir"
```

**优先级**: 命令行参数 > 环境变量 > 配置文件

---

## 核心方法

### `_call_hermes(prompt: str, timeout: int | None = None) -> str`

调用 Hermes CLI 执行任务。

**参数:**

| 参数 | 类型 | 描述 |
|------|------|------|
| `prompt` | `str` | 要发送给 Hermes 的提示文本 |
| `timeout` | `int \| None` | 超时时间（秒），None 表示使用实例默认值 |

**返回:**

- `str`: Hermes 的输出或错误信息

**异常:**

- `subprocess.TimeoutExpired`: 当命令超时时
- `RuntimeError`: 当 Hermes CLI 不可用时

**示例:**

```python
output = adapter._call_hermes("Explain quantum computing")
print(output)
```

---

### `_detect_cli_mode() -> str`

检测 Hermes CLI 支持的调用模式。

**返回:**

- `str`: `"run"` 或 `"chat"`

**描述:**

自动检测 Hermes CLI 版本：
- 如果 `hermes run --help` 成功，使用 `run` 模式
- 否则回退到 `chat -q` 模式

**缓存:**

检测结果会被缓存，后续调用直接返回缓存值。

---

### `handle_chat(content: str, metadata: dict | None = None) -> dict`

处理聊天消息。

**参数:**

| 参数 | 类型 | 描述 |
|------|------|------|
| `content` | `str` | 聊天内容 |
| `metadata` | `dict \| None` | 附加元数据（可选） |

**返回:**

```python
{
    "success": bool,          # 是否成功
    "output": str,            # Hermes 输出
    "tokens": {
        "prompt": int,        # 输入 token 数
        "completion": int,    # 输出 token 数
        "total": int          # 总 token 数
    },
    "error": str | None,      # 错误信息（如果失败）
    "metadata": dict          # 原始元数据（如果提供）
}
```

**示例:**

```python
result = adapter.handle_chat(
    content="Write a Python function to calculate fibonacci",
    metadata={"user_id": "123", "session_id": "abc"}
)

if result["success"]:
    print(result["output"])
else:
    print(f"Error: {result['error']}")
```

---

### `handle_task(task_type: str, params: dict | None = None, metadata: dict | None = None) -> dict`

处理任务消息。

**参数:**

| 参数 | 类型 | 描述 |
|------|------|------|
| `task_type` | `str` | 任务类型（如 `"code_review"`, `"documentation"`） |
| `params` | `dict \| None` | 任务参数 |
| `metadata` | `dict \| None` | 附加元数据 |

**返回:**

```python
{
    "success": bool,          # 是否成功
    "result": dict,           # 任务结果
    "tokens": {
        "prompt": int,
        "completion": int,
        "total": int
    },
    "error": str | None,
    "metadata": dict
}
```

**示例:**

```python
result = adapter.handle_task(
    task_type="code_review",
    params={
        "code": "def foo(): pass",
        "language": "python"
    },
    metadata={"priority": "high"}
)
```

---

### `collect_system_stats() -> dict`

收集系统统计信息。

**返回:**

```python
{
    "timestamp": str,         # ISO 8601 时间戳
    "tokens": {
        "prompt": int,
        "completion": int,
        "total": int
    },
    "process": {
        "pid": int,           # 进程 ID
        "memory_mb": float,   # 内存使用（MB）
        "cpu_percent": float  # CPU 使用率（%）
    }
}
```

**注意:** 如果 `psutil` 不可用，`process` 字段将为 `None`。

---

### `start() -> None`

启动适配器并连接到 Hub。

**描述:**

异步方法，启动 WebSocket 连接并开始接收任务。

**示例:**

```python
import asyncio

async def main():
    adapter = HermesAdapter(...)
    await adapter.start()

asyncio.run(main())
```

---

### `stop() -> None`

停止适配器并断开 Hub 连接。

**描述:**

优雅关闭 WebSocket 连接。

---

## 数据模型

### 聊天响应

```python
ChatResponse = TypedDict("ChatResponse", {
    "success": bool,
    "output": str,
    "tokens": TokenUsage,
    "error": str | None,
    "metadata": dict | None
})
```

### 任务响应

```python
TaskResponse = TypedDict("TaskResponse", {
    "success": bool,
    "result": dict,
    "tokens": TokenUsage,
    "error": str | None,
    "metadata": dict | None
})
```

### Token 使用量

```python
TokenUsage = TypedDict("TokenUsage", {
    "prompt": int,        # 输入 token 数
    "completion": int,    # 输出 token 数
    "total": int          # 总 token 数
})
```

### 系统统计

```python
SystemStats = TypedDict("SystemStats", {
    "timestamp": str,
    "tokens": TokenUsage | None,
    "process": ProcessStats | None
})

ProcessStats = TypedDict("ProcessStats", {
    "pid": int,
    "memory_mb": float,
    "cpu_percent": float
})
```

---

## 异常处理

### 常见异常

| 异常 | 描述 | 处理建议 |
|------|------|---------|
| `subprocess.TimeoutExpired` | Hermes 命令超时 | 增加 `hermes_timeout` 或优化提示 |
| `RuntimeError` | Hermes CLI 不可用 | 检查 PATH 或设置 `hermes_cmd` |
| `ConnectionError` | 无法连接到 Hub | 检查 `hub_url` 和网络 |
| `json.JSONDecodeError` | 解析 Hermes 输出失败 | 检查 Hermes 输出格式 |

### 错误响应示例

```python
{
    "success": False,
    "error": "Hermes CLI not found: hermes",
    "output": "",
    "tokens": {"prompt": 0, "completion": 0, "total": 0}
}
```

---

## 使用示例

### 基本用法

```python
import asyncio
from hermes_adapter import HermesAdapter

async def main():
    adapter = HermesAdapter(
        hub_url="ws://localhost:3009/ws",
        agent_id="example-agent",
        token="example-token"
    )

    try:
        await adapter.start()
        print("Adapter started, waiting for tasks...")

        # 保持运行
        while True:
            await asyncio.sleep(1)

    except KeyboardInterrupt:
        print("\nShutting down...")
    finally:
        await adapter.stop()

asyncio.run(main())
```

### 处理聊天

```python
result = adapter.handle_chat("What is Python?")
if result["success"]:
    print(f"Answer: {result['output']}")
    print(f"Tokens used: {result['tokens']['total']}")
else:
    print(f"Error: {result['error']}")
```

### 处理任务

```python
result = adapter.handle_task(
    task_type="summarize",
    params={"text": "Long article text here..."},
    metadata={"max_length": 100}
)

if result["success"]:
    summary = result["result"]["summary"]
    print(f"Summary: {summary}")
```

### 收集统计信息

```python
stats = adapter.collect_system_stats()
print(f"Timestamp: {stats['timestamp']}")
print(f"Total tokens: {stats['tokens']['total']}")

if stats['process']:
    print(f"Memory: {stats['process']['memory_mb']:.1f} MB")
    print(f"CPU: {stats['process']['cpu_percent']:.1f}%")
```

### 自定义超时

```python
# 为特定调用设置超时
result = adapter._call_hermes(
    "Long running task...",
    timeout=300  # 5 分钟
)
```

### 使用自定义工作目录

```python
adapter = HermesAdapter(
    hub_url="ws://localhost:3009/ws",
    agent_id="my-agent",
    token="secret",
    work_dir="/tmp/my-workspace"
)
```

---

## WebSocket 消息格式

### 接收消息（来自 Hub）

```json
{
  "id": "msg_123",
  "type": "task",
  "agent_id": "my-agent",
  "content": "Write a Python function",
  "metadata": {
    "task_type": "code",
    "priority": "high"
  },
  "timestamp": "2026-05-25T10:30:00Z"
}
```

### 发送消息（到 Hub）

```json
{
  "id": "msg_123",
  "type": "task_result",
  "agent_id": "my-agent",
  "success": true,
  "result": {
    "output": "def foo(): pass",
    "tokens": {"prompt": 10, "completion": 20, "total": 30}
  },
  "timestamp": "2026-05-25T10:30:05Z"
}
```

---

## 版本历史

- **v0.1.0** (开发中) — 初始版本
  - 基础任务和聊天处理
  - CLI 模式自动检测
  - Token 统计
  - 系统监控

---

最后更新: 2026-05-25
