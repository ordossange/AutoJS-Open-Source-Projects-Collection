# OrchClaw Hermes Adapter

[![Python 3.14+](https://img.shields.io/badge/python-3.14+-blue.svg)](https://www.python.org/downloads/)
[![pytest](https://img.shields.io/badge/pytest-tested-blue.svg)](https://pytest.org/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

**Hermes Agent Adapter for OrchClaw Hub** — 通过 Hermes CLI 子进程调用实现任务处理。

Hermes Adapter 是 OrchClaw Hub 的 Agent 适配器，允许 OrchClaw Hub 通过 Hermes CLI 与 Hermes Agent 进行交互。它支持完整的任务生命周期管理，包括任务处理、状态同步、心跳检测和记忆存储。

---

## 目录

- [特性](#特性)
- [架构](#架构)
- [安装](#安装)
- [配置](#配置)
- [使用](#使用)
- [API 文档](#api-文档)
- [开发](#开发)
- [测试](#测试)
- [CI/CD](#cicd)
- [贡献](#贡献)
- [发布流程](#发布流程)
- [故障排除](#故障排除)

---

## 特性

- ✅ **双 CLI 模式支持**: 自动检测并使用 `hermes run` 或 `hermes chat -q` 模式
- ✅ **任务处理**: 支持聊天和任务两种消息类型
- ✅ **心跳检测**: 定期向 Hub 发送健康状态
- ✅ **记忆同步**: 自动同步对话记忆到 Hub
- ✅ **知识库集成**: 支持知识库查询和同步
- ✅ **Token 统计**: 追踪输入/输出 token 使用量
- ✅ **系统监控**: 收集进程级系统统计信息
- ✅ **超时控制**: 可配置的命令超时时间
- ✅ **工作目录隔离**: 支持自定义工作目录和环境变量

---

## 架构

```
┌─────────────────────────────────────────────────────────────┐
│                    OrchClaw Hub                              │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐        │
│  │   Task      │  │   Chat      │  │  Heartbeat  │        │
│  │  Manager    │  │  Handler    │  │  Monitor    │        │
│  └──────┬──────┘  └──────┬──────┘  └──────┬──────┘        │
│         │                │                │                │
│         └────────────────┼────────────────┘                │
│                          │ WebSocket                        │
└──────────────────────────┼──────────────────────────────────┘
                           │
┌──────────────────────────┼──────────────────────────────────┐
│  Hermes Adapter          │                                  │
│  ┌──────────────────────┐│                                  │
│  │ HermesAdapter        ││                                  │
│  │  - _call_hermes()    ││  子进程调用                       │
│  │  - _detect_cli_mode()││                                  │
│  │  - handle_chat()     ││                                  │
│  │  - handle_task()     ││                                  │
│  │  - collect_stats()   ││                                  │
│  └──────────────────────┘│                                  │
└──────────────────────────┼──────────────────────────────────┘
                           │ CLI
┌──────────────────────────┼──────────────────────────────────┐
│  Hermes CLI              │                                  │
│  ┌──────────────────────┐│                                  │
│  │ hermes run/chat      ││                                  │
│  │  - prompt 处理       ││                                  │
│  │  - LLM 调用          ││                                  │
│  │  - 工具执行          ││                                  │
│  └──────────────────────┘│                                  │
└──────────────────────────┴──────────────────────────────────┘
```

### 核心组件

- **HermesAdapter**: 主适配器类，继承自 `OrchClawAdapterBase`
- **CLI 模式检测**: 自动检测 Hermes CLI 版本并选择最佳调用方式
- **任务处理器**: 处理聊天消息和任务执行
- **统计收集器**: 收集 token 使用量和系统资源信息

---

## 安装

### 前置条件

1. **Python 3.14+** 已安装
2. **Hermes Agent** 已安装并配置:
   ```bash
   curl -fsSL https://raw.githubusercontent.com/nousresearch/hermes-agent/main/scripts/install.sh | bash
   hermes model  # 配置模型
   hermes setup  # 完成初始化设置
   ```
3. **Hermes CLI** 在 PATH 中可用: `which hermes`

### 从源码安装

```bash
# 克隆仓库
git clone https://github.com/yitao/hermes-adapter.git
cd hermes-adapter

# 创建虚拟环境
python3 -m venv venv
source venv/bin/activate

# 安装依赖
pip install -e .

# 运行测试
pytest tests/
```

### 使用 pip 安装

```bash
pip install hermes-adapter
```

---

## 配置

### 环境变量

| 变量名 | 描述 | 默认值 |
|--------|------|--------|
| `HERMES_HUB_URL` | OrchClaw Hub WebSocket URL | `ws://localhost:3009/ws` |
| `HERMES_AGENT_ID` | Agent 唯一标识符 | - |
| `HERMES_TOKEN` | Hub 认证令牌 | - |
| `HERMES_CMD` | Hermes CLI 命令路径 | `hermes` |
| `HERMES_TIMEOUT` | 命令超时时间（秒） | `120` |
| `HERMES_WORK_DIR` | 工作目录 | 当前目录 |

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

或使用命令行参数:

```bash
hermes-adapter \
  --hub-url wss://your-hub.example.com/ws \
  --agent-id your-agent-id \
  --token your-secret-token \
  --hermes-cmd hermes \
  --hermes-timeout 120
```

---

## 使用

### 命令行

```bash
# 使用配置文件运行
python -m hermes_adapter.start

# 或直接运行适配器
python -m hermes_adapter --help
```

### 作为库导入

```python
import asyncio
from hermes_adapter import HermesAdapter

async def main():
    adapter = HermesAdapter(
        hub_url="ws://localhost:3009/ws",
        agent_id="my-agent",
        token="secret-token",
    )
    
    await adapter.start()
    # 适配器现在已连接到 Hub 并等待任务

try:
    asyncio.run(main())
except KeyboardInterrupt:
    pass
```

### 任务处理流程

1. Hub 发送任务消息到适配器
2. 适配器调用 `handle_task()` 或 `handle_chat()`
3. Hermes CLI 执行任务并返回结果
4. 适配器解析结果并发送回 Hub
5. 状态和统计数据同步到 Hub

---

## API 文档

### HermesAdapter

主适配器类。

#### `__init__(hub_url, agent_id, token, hermes_cmd='hermes', hermes_timeout=120, work_dir=None, **kwargs)`

初始化适配器。

**参数:**
- `hub_url` (str): Hub WebSocket URL
- `agent_id` (str): Agent 唯一 ID
- `token` (str): Hub 认证令牌
- `hermes_cmd` (str): Hermes CLI 命令
- `hermes_timeout` (int): 超时时间（秒）
- `work_dir` (str, optional): 工作目录

#### `_call_hermes(prompt, timeout=None) -> str`

调用 Hermes CLI 执行任务。

**参数:**
- `prompt` (str): 要发送给 Hermes 的提示
- `timeout` (int, optional): 超时时间

**返回:**
- `str`: Hermes 的输出或错误信息

#### `_detect_cli_mode() -> str`

检测 Hermes CLI 模式（`run` 或 `chat`）。

**返回:**
- `str`: `'run'` 或 `'chat'`

#### `handle_chat(content, metadata=None) -> dict`

处理聊天消息。

**参数:**
- `content` (str): 聊天内容
- `metadata` (dict, optional): 附加元数据

**返回:**
```python
{
    "success": bool,
    "output": str,
    "tokens": {"prompt": int, "completion": int, "total": int},
    "error": str | None
}
```

#### `handle_task(task_type, params=None, metadata=None) -> dict`

处理任务消息。

**参数:**
- `task_type` (str): 任务类型
- `params` (dict, optional): 任务参数
- `metadata` (dict, optional): 附加元数据

**返回:**
```python
{
    "success": bool,
    "result": dict,
    "tokens": {"prompt": int, "completion": int, "total": int},
    "error": str | None
}
```

#### `collect_system_stats() -> dict`

收集系统统计信息。

**返回:**
```python
{
    "timestamp": str,
    "tokens": {"prompt": int, "completion": int, "total": int},
    "process": {
        "pid": int,
        "memory_mb": float,
        "cpu_percent": float
    }
}
```

---

## 开发

### 项目结构

```
hermes-adapter/
├── hermes_adapter.py      # 主适配器实现
├── orchclaw_adapter.py    # OrchClaw 基类
├── config.yaml            # 配置文件
├── config_manager.py      # 配置管理
├── start.py               # 入口点
├── tests/
│   ├── conftest.py        # pytest 配置和 fixtures
│   └── test_hermes_adapter.py  # 测试套件
├── docs/                  # 文档目录
│   ├── API.md
│   └── USER_GUIDE.md
├── .github/workflows/     # CI/CD 工作流
├── pyproject.toml         # 项目配置
└── README.md              # 本文件
```

### 开发环境设置

```bash
# 克隆仓库
git clone https://github.com/yitao/hermes-adapter.git
cd hermes-adapter

# 创建虚拟环境
python3 -m venv venv
source venv/bin/activate

# 安装开发依赖
pip install -e ".[dev]"

# 安装 pre-commit hooks（可选）
pre-commit install
```

### 代码风格

- **格式化**: Black (line-length=88)
- **Linting**: Ruff / flake8
- **类型检查**: mypy（strict mode）

```bash
# 格式化代码
black hermes_adapter.py tests/

# 检查代码
ruff check hermes_adapter.py tests/

# 类型检查
mypy hermes_adapter.py --strict
```

---

## 测试

### 运行所有测试

```bash
# 使用 pytest
pytest tests/ -v

# 带覆盖率报告
pytest tests/ --cov=hermes_adapter --cov-report=html --cov-report=term

# 仅运行快速测试（跳过慢速测试）
pytest tests/ -m "not slow"
```

### 测试覆盖率

当前覆盖率: **~94%** (47/51 tests passing)

**失败的测试:**
- `test_regex_fallback_input_output`
- `test_regex_fallback_input_only`
- `test_regex_fallback_total`
- `test_regex_case_insensitive`

这些测试与 token 提取的正则回退逻辑相关，已知问题，计划在 v0.2.0 修复。

### 编写测试

测试文件位于 `tests/` 目录。使用 `pytest` fixtures 和 `unittest.mock` 进行模拟。

```python
# tests/test_hermes_adapter.py
def test_my_feature(adapter, stub_hermes_cli):
    """测试描述."""
    with stub_hermes_cli:
        result = adapter.handle_chat("Hello")
        assert result["success"] is True
```

---

## CI/CD

GitHub Actions 工作流自动运行测试和代码质量检查。

### 工作流

1. **CI** (`.github/workflows/ci.yml`): 每次推送/PR 时运行
   - 设置 Python 3.14
   - 安装依赖
   - 运行 pytest 测试套件
   - 上传覆盖率报告到 Codecov
   - 代码质量检查（Black, Ruff, mypy）

2. **Release** (`.github/workflows/release.yml`): 创建版本标签时触发
   - 构建分发包
   - 发布到 PyPI
   - 创建 GitHub Release
   - 生成更新日志

### 状态徽章

[![CI](https://github.com/yitao/hermes-adapter/actions/workflows/ci.yml/badge.svg)](https://github.com/yitao/hermes-adapter/actions/workflows/ci.yml)

---

## 贡献

我们欢迎社区贡献！请阅读 [CONTRIBUTING.md](CONTRIBUTING.md) 了解详细信息。

### 快速贡献指南

1. Fork 本仓库
2. 创建特性分支 (`git checkout -b feature/amazing-feature`)
3. 提交更改 (`git commit -m 'Add amazing feature'`)
4. 推送到分支 (`git push origin feature/amazing-feature`)
5. 创建 Pull Request

### 行为准则

- 尊重所有参与者
- 接受建设性批评
- 专注于社区利益

---

## 发布流程

详见 [RELEASES.md](RELEASES.md)。

**当前版本**: v0.1.0 (开发中)

**下一个版本**: v0.2.0 — 修复 token 提取正则回退

---

## 故障排除

### Hermes CLI 未找到

```bash
# 确保 hermes 在 PATH 中
which hermes
# 或使用完整路径
hermes-adapter --hermes-cmd /usr/local/bin/hermes
```

### 连接 Hub 失败

检查 Hub URL 和网络连接:

```bash
# 测试 WebSocket 连接
wscat -c ws://localhost:3009/ws
```

### 测试失败

```bash
# 清理缓存并重试
pytest --cache-clear tests/
```

---

## 许可证

MIT License — 详见 [LICENSE](LICENSE) 文件。

---

## 联系方式

- **Issues**: [GitHub Issues](https://github.com/yitao/hermes-adapter/issues)
- **Hub 项目**: OrchClaw Hub (proj_1779618357515_6tv4is)
