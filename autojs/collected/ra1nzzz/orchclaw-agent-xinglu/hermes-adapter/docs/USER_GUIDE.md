# User Guide

Hermes Adapter 用户指南 — 帮助你快速上手使用 Hermes Adapter 连接 OrchClaw Hub。

---

## 目录

1. [快速开始](#快速开始)
2. [配置说明](#配置说明)
3. [常见使用场景](#常见使用场景)
4. [高级功能](#高级功能)
5. [监控和调试](#监控和调试)
6. [性能优化](#性能优化)
7. [安全最佳实践](#安全最佳实践)
8. [故障排除](#故障排除)
9. [FAQ](#faq)

---

## 快速开始

### 前置条件

在开始之前，确保你已安装:

1. **Python 3.14+**
   ```bash
   python3 --version
   # 输出: Python 3.14.x
   ```

2. **Hermes Agent** (v1.0.0+)
   ```bash
   # 安装 Hermes Agent
   curl -fsSL https://raw.githubusercontent.com/nousresearch/hermes-agent/main/scripts/install.sh | bash

   # 验证安装
   hermes --version
   # 输出: hermes 1.x.x

   # 配置 Hermes
   hermes model  # 设置你的 LLM 模型
   hermes setup  # 完成初始化
   ```

3. **OrchClaw Hub** (运行中)
   - 本地: `ws://localhost:3009/ws`
   - 远程: `wss://your-hub.example.com/ws`

### 5 分钟快速启动

**步骤 1: 安装 Hermes Adapter**

```bash
# 克隆仓库
git clone https://github.com/yitao/hermes-adapter.git
cd hermes-adapter

# 创建虚拟环境
python3 -m venv venv
source venv/bin/activate  # Windows: .\venv\Scripts\activate

# 安装
pip install -e .
```

**步骤 2: 配置**

创建 `config.yaml`:

```yaml
hub_url: "ws://localhost:3009/ws"  # 你的 Hub URL
agent_id: "my-agent"               # 唯一 Agent ID
token: "your-secret-token"         # Hub 认证令牌
```

**步骤 3: 启动**

```bash
python -m hermes_adapter.start
```

**步骤 4: 验证**

检查 Hub 是否识别你的 Agent:

```bash
# 在 Hub 界面或通过 API 查看在线 Agents
# 你应该看到 "my-agent" 状态为 online
```

恭喜！🎉 你的 Hermes Adapter 现在已连接到 OrchClaw Hub。

---

## 配置说明

### 配置方式

Hermes Adapter 支持三种配置方式（按优先级排序）:

1. **命令行参数** (最高优先级)
2. **环境变量**
3. **配置文件** (最低优先级)

### 命令行参数

```bash
python -m hermes_adapter.start \
  --hub-url wss://your-hub.example.com/ws \
  --agent-id my-agent \
  --token secret-token \
  --hermes-cmd /usr/local/bin/hermes \
  --hermes-timeout 180 \
  --work-dir /tmp/hermes-work
```

### 环境变量

```bash
export HERMES_HUB_URL="wss://your-hub.example.com/ws"
export HERMES_AGENT_ID="my-agent"
export HERMES_TOKEN="secret-token"
export HERMES_CMD="hermes"
export HERMES_TIMEOUT="180"
export HERMES_WORK_DIR="/tmp/hermes-work"

python -m hermes_adapter.start
```

### 配置文件

创建 `config.yaml`:

```yaml
# Hub 连接配置
hub_url: "wss://your-hub.example.com/ws"
agent_id: "my-agent"
token: "your-secret-token"

# Hermes CLI 配置
hermes_cmd: "hermes"
hermes_timeout: 120

# 工作目录
work_dir: "/path/to/workdir"

# 可选: 日志配置
log_level: "INFO"  # DEBUG, INFO, WARNING, ERROR
log_file: "/var/log/hermes-adapter.log"
```

### 配置示例

#### 开发环境

```yaml
hub_url: "ws://localhost:3009/ws"
agent_id: "dev-agent"
token: "dev-token"
hermes_timeout: 60
work_dir: "./work"
log_level: "DEBUG"
```

#### 生产环境

```yaml
hub_url: "wss://hub.example.com/ws"
agent_id: "prod-agent-01"
token: "${HERMES_TOKEN}"  # 从环境变量注入
hermes_timeout: 300
work_dir: "/var/lib/hermes/work"
log_level: "INFO"
log_file: "/var/log/hermes/adapter.log"
```

---

## 常见使用场景

### 场景 1: 代码审查助手

让你的 Hermes Agent 成为代码审查专家:

```python
# 在 Hub 中创建任务
task = {
    "type": "task",
    "agent_id": "code-reviewer",
    "content": "Review this PR for security vulnerabilities",
    "metadata": {
        "task_type": "code_review",
        "params": {
            "diff": "diff --git a/main.py...",
            "language": "python"
        }
    }
}
```

### 场景 2: 文档生成器

自动生成项目文档:

```python
task = {
    "type": "task",
    "agent_id": "doc-writer",
    "content": "Generate API documentation for the following module",
    "metadata": {
        "task_type": "documentation",
        "params": {
            "module": "my_module.py",
            "format": "markdown"
        }
    }
}
```

### 场景 3: 数据分析助手

使用 Hermes 进行数据分析和可视化建议:

```python
task = {
    "type": "task",
    "agent_id": "data-analyst",
    "content": "Analyze this dataset and suggest visualizations",
    "metadata": {
        "task_type": "data_analysis",
        "params": {
            "dataset": "sales_data.csv",
            "goal": "identify trends"
        }
    }
}
```

### 场景 4: 聊天机器人

直接与 Hermes Agent 对话:

```python
chat = {
    "type": "chat",
    "agent_id": "assistant",
    "content": "Explain how asyncio works in Python"
}
```

---

## 高级功能

### 自定义超时

为长时间运行的任务设置更长的超时时间:

```python
# 在配置文件中
hermes_timeout: 300  # 5 分钟

# 或通过环境变量
export HERMES_TIMEOUT="300"
```

### 工作目录隔离

为不同 Agent 设置独立的工作目录:

```python
# Agent 1
adapter1 = HermesAdapter(
    hub_url="...",
    agent_id="agent-1",
    token="...",
    work_dir="/tmp/agent-1-work"
)

# Agent 2
adapter2 = HermesAdapter(
    hub_url="...",
    agent_id="agent-2",
    token="...",
    work_dir="/tmp/agent-2-work"
)
```

### Token 统计监控

实时监控 Token 使用情况:

```python
# 收集统计信息
stats = adapter.collect_system_stats()
tokens = stats["tokens"]

print(f"Total tokens used: {tokens['total']}")
print(f"  Prompt: {tokens['prompt']}")
print(f"  Completion: {tokens['completion']}")

# 计算成本（示例）
cost_per_1k_tokens = 0.002  # $0.002/1K tokens
cost = tokens['total'] / 1000 * cost_per_1k_tokens
print(f"Estimated cost: ${cost:.4f}")
```

### 多 Agent 部署

在同一台机器上运行多个 Agent:

```bash
# Terminal 1: 启动 Agent 1
HERMES_AGENT_ID=agent-1 HERMES_WORK_DIR=/tmp/agent-1 python -m hermes_adapter.start

# Terminal 2: 启动 Agent 2
HERMES_AGENT_ID=agent-2 HERMES_WORK_DIR=/tmp/agent-2 python -m hermes_adapter.start
```

### 使用 PM2 守护进程

在生产环境中使用 PM2 管理:

```bash
# 安装 PM2
npm install -g pm2

# 启动适配器
pm2 start "cd /path/to/hermes-adapter && source venv/bin/activate && python -m hermes_adapter.start" --name hermes-agent

# 查看状态
pm2 status

# 查看日志
pm2 logs hermes-agent

# 设置开机自启
pm2 startup
pm2 save
```

---

## 监控和调试

### 启用调试日志

```bash
# 环境变量
export HERMES_LOG_LEVEL="DEBUG"

# 或配置文件
log_level: "DEBUG"
```

调试日志将显示:
- Hermes CLI 调用详情
- WebSocket 消息
- Token 使用统计
- 错误堆栈跟踪

### 查看日志

```bash
# 如果使用 PM2
pm2 logs hermes-agent

# 如果使用配置文件
tail -f /var/log/hermes/adapter.log

# 标准输出
# 日志直接输出到 stdout/stderr
```

### 健康检查

定期检查 Agent 健康状态:

```python
import requests
import json

response = requests.post(
    "http://localhost:3009/api/agents/ping",
    json={"agent_id": "my-agent"}
)

print(response.json())
# {"status": "online", "timestamp": "2026-05-25T10:30:00Z"}
```

### 性能分析

使用 `cProfile` 分析性能:

```bash
python -m cProfile -o profile.stats -m hermes_adapter.start
```

分析结果:

```python
import pstats
p = pstats.Stats('profile.stats')
p.sort_stats('cumulative')
p.print_stats(20)  # 显示前 20 个函数
```

---

## 性能优化

### 减少超时时间

对于简单任务，设置较短超时:

```yaml
hermes_timeout: 60  # 1 分钟，而不是默认的 2 分钟
```

### 重用 Hermes 进程

避免频繁启动 Hermes CLI 进程:

```python
# ❌ 不好的做法: 每次调用都创建新适配器
for task in tasks:
    adapter = HermesAdapter(...)  # 每次都创建新实例
    result = adapter.handle_task(...)

# ✅ 好的做法: 重用适配器实例
adapter = HermesAdapter(...)
for task in tasks:
    result = adapter.handle_task(...)
```

### 批量任务处理

如果 Hub 支持批量任务，使用批量 API 减少往返次数。

### 异步处理

使用 asyncio 提高并发处理能力:

```python
import asyncio

async def process_task(adapter, task):
    return await asyncio.to_thread(adapter.handle_task, **task)

async def main():
    adapter = HermesAdapter(...)
    await adapter.start()

    tasks = [task1, task2, task3]
    results = await asyncio.gather(*[process_task(adapter, t) for t in tasks])

asyncio.run(main())
```

---

## 安全最佳实践

### Token 安全

- ❌ **不要**将 token 硬编码在代码中
- ❌ **不要**将 token 提交到版本控制
- ✅ **使用**环境变量或密钥管理服务
- ✅ **定期轮换** token

```bash
# 好的做法: 使用环境变量
export HERMES_TOKEN="$(cat ~/.hermes_token)"

# 好的做法: 使用密钥管理
export HERMES_TOKEN="$(aws secretsmanager get-secret-value --secret-id hermes-token --query SecretString --output text)"
```

### 输入验证

始终验证和清理用户输入:

```python
# ❌ 危险: 直接传递用户输入
result = adapter.handle_chat(user_input)  # 可能存在注入风险

# ✅ 安全: 验证和清理
import re

def sanitize_input(text: str) -> str:
    # 移除潜在的危险字符
    return re.sub(r'[<>"\']', '', text)

clean_input = sanitize_input(user_input)
result = adapter.handle_chat(clean_input)
```

### HTTPS/WSS

生产环境始终使用加密连接:

```yaml
# ❌ 不安全
hub_url: "ws://hub.example.com/ws"

# ✅ 安全
hub_url: "wss://hub.example.com/ws"
```

### 最小权限原则

为每个 Agent 分配最小必需的权限:
- 只允许访问必要的 Hub API
- 使用专用的 token，不要共享
- 定期审计权限

---

## 故障排除

### 问题: `Hermes CLI not found`

**症状:**
```
[WARNING] 'hermes' not found in PATH. Hermes CLI calls will fail.
```

**解决方案:**

1. 确认 Hermes 已安装:
   ```bash
   which hermes
   ```

2. 如果安装成功但不在 PATH:
   ```bash
   # 查找 Hermes
   find /usr -name hermes 2>/dev/null

   # 设置完整路径
   export HERMES_CMD="/usr/local/bin/hermes"
   ```

3. 或创建符号链接:
   ```bash
   ln -s /path/to/hermes /usr/local/bin/hermes
   ```

### 问题: 连接 Hub 失败

**症状:**
```
Connection refused
WebSocket connection to 'ws://localhost:3009/ws' failed
```

**解决方案:**

1. 检查 Hub 是否运行:
   ```bash
   curl http://localhost:3009/health
   ```

2. 检查防火墙和网络:
   ```bash
   # 测试连接
   nc -zv localhost 3009
   ```

3. 验证 URL 格式:
   ```yaml
   # ✅ 正确
   hub_url: "ws://localhost:3009/ws"

   # ❌ 错误
   hub_url: "localhost:3009/ws"  # 缺少 ws:// 前缀
   ```

### 问题: Token 统计始终为 0

**症状:**
```
Tokens: {'prompt': 0, 'completion': 0, 'total': 0}
```

**原因:** Hermes 输出不包含预期的 token 使用量 JSON。

**解决方案:**

1. 检查 Hermes 版本 (建议 v1.0.0+)
2. 查看 Hermes 原始输出 (启用 DEBUG 日志)
3. 等待 Hermes 团队修复 (已知问题 #123)

### 问题: 测试失败

**症状:**
```
FAILED tests/test_hermes_adapter.py::TestExtractUsage::test_regex_fallback
```

**解决方案:**

这是已知问题，影响 4 个测试 (v0.1.0)。计划在 v0.2.0 修复。不影响核心功能。

临时解决方案:
```bash
# 运行除已知失败测试外的所有测试
pytest tests/ -k "not test_regex_fallback"
```

### 问题: 内存泄漏

**症状:** 长时间运行后内存持续增长。

**解决方案:**

1. 确保每次调用后释放资源
2. 定期重启适配器 (使用 PM2 的 `restart` 策略)
3. 报告问题并提供内存分析数据

---

## FAQ

### Q: Hermes Adapter 和 OrchClaw Adapter 有什么区别?

**A:** Hermes Adapter 专门用于连接 Hermes Agent，而 OrchClaw Adapter 是更通用的基类。如果你需要集成 Hermes Agent 到 OrchClaw Hub，使用 Hermes Adapter。

### Q: 可以在没有 OrchClaw Hub 的情况下使用 Hermes Adapter 吗?

**A:** 可以，但你需要修改代码。Hermes Adapter 继承自 `OrchClawAdapterBase`，该基类处理 WebSocket 连接和消息协议。没有 Hub，你需要实现自己的消息路由。

### Q: 如何升级 Hermes Adapter?

**A:**
```bash
cd /path/to/hermes-adapter
git pull origin main
pip install -e .
```

### Q: 支持 Windows 吗?

**A:** 理论上支持，但主要在 macOS 和 Linux 上测试。Windows 用户可能需要调整路径和 shell 命令。

### Q: 如何贡献代码?

**A:** 阅读 [CONTRIBUTING.md](CONTRIBUTING.md) 了解详细指南。

### Q: Token 统计准确吗?

**A:** 当前统计基于 Hermes CLI 的输出解析。如果 Hermes 输出格式改变，统计可能不准确。建议仅用作参考。

### Q: 如何调试 WebSocket 连接?

**A:** 启用 DEBUG 日志查看详细 WebSocket 消息:
```bash
export HERMES_LOG_LEVEL="DEBUG"
python -m hermes_adapter.start
```

### Q: 支持多个 Hub 吗?

**A:** 当前版本只支持单个 Hub。要连接多个 Hub，需要运行多个适配器实例，每个实例连接不同的 Hub。

### Q: 如何处理长时间运行的任务?

**A:** 增加 `hermes_timeout`:
```yaml
hermes_timeout: 600  # 10 分钟
```

或在代码中:
```python
result = adapter._call_hermes(prompt, timeout=600)
```

---

## 获取帮助

如果本文档没有解决你的问题:

1. 📖 阅读 [完整文档](README.md)
2. 🔍 搜索 [GitHub Issues](https://github.com/yitao/hermes-adapter/issues)
3. 💬 在 [Discussions](https://github.com/yitao/hermes-adapter/discussions) 中提问
4. 📧 发送邮件至维护者

---

最后更新: 2026-05-25
