# Contributing to Hermes Adapter

感谢你对 Hermes Adapter 的关注！我们欢迎各种形式的贡献，包括但不限于：

- 🐛 报告 Bug
- 💡 提出新功能建议
- 📝 改进文档
- 🔧 提交代码修复或新功能
- 🧪 编写或改进测试
- 🌍 添加国际化支持

---

## 目录

1. [行为准则](#行为准则)
2. [如何报告 Bug](#如何报告-bug)
3. [如何提出功能建议](#如何提出功能建议)
4. [开发流程](#开发流程)
5. [代码规范](#代码规范)
6. [测试要求](#测试要求)
7. [提交规范](#提交规范)
8. [Pull Request 流程](#pull-request-流程)
9. [社区](#社区)

---

## 行为准则

本项目遵守 [Contributor Covenant Code of Conduct](https://www.contributor-covenant.org/version/2/1/code_of_conduct/)。参与本项目即表示你同意遵守这些准则。

**核心原则:**
- ✅ 尊重他人，保持友善
- ✅ 接受建设性批评
- ✅ 关注对社区最有利的事情
- ❌ 不使用歧视性或攻击性语言
- ❌ 不进行人身攻击或政治攻击

---

## 如何报告 Bug

### 提交前检查

在提交 Bug 报告之前，请确保：

1. ✅ 你已经查看过 [现有 Issues](https://github.com/yitao/hermes-adapter/issues)，确认该 Bug 未被报告
2. ✅ 你使用的是最新版本
3. ✅ 你已经阅读了 [故障排除文档](README.md#故障排除)

### Bug 报告模板

在 [GitHub Issues](https://github.com/yitao/hermes-adapter/issues/new?template=bug_report.md) 中创建 Bug 报告，包含以下信息：

**标题**: `[Bug] 简短描述`

**内容:**

```markdown
## 问题描述
清晰简洁地描述 Bug 是什么。

## 复现步骤
1. 执行 '...'
2. 点击 '....'
3. 滚动到 '....'
4. 看到错误

## 预期行为
清晰简洁地描述你期望发生什么。

## 实际行为
清晰简洁地描述实际发生了什么。

## 环境信息
- OS: [例如 macOS 14.5, Ubuntu 22.04]
- Python 版本: [例如 3.14.3]
- Hermes Adapter 版本: [例如 v0.1.0]
- Hermes CLI 版本: [例如 1.0.0]
- OrchClaw Hub 版本: [例如 2.3.1]

## 错误日志
```
粘贴错误日志或堆栈跟踪
```

## 附加信息
添加任何其他有助于诊断问题的信息，如截图、配置文件等。
```

---

## 如何提出功能建议

### 提交前检查

1. ✅ 查看 [现有 Issues 和 Discussions](https://github.com/yitao/hermes-adapter/issues) 确认功能未被提议
2. ✅ 确保该功能与项目目标一致
3. ✅ 考虑该功能是否可以通过现有配置或插件实现

### 功能建议模板

在 [GitHub Discussions](https://github.com/yitao/hermes-adapter/discussions/new?template=feature_request.md) 中创建功能请求：

**标题**: `[Feature] 功能名称`

**内容:**

```markdown
## 问题描述
清晰描述该功能要解决什么问题。例如："当 [...] 时，我感到沮丧，因为 ..."

## 建议的解决方案
清晰简洁地描述你希望实现的功能。

## 替代方案
你是否考虑过其他替代方案？请描述它们。

## 使用场景
- **用例 1**: 描述如何使用该功能
- **用例 2**: 另一个使用场景

## 额外信息
添加任何其他有助于理解需求的背景信息、截图或参考链接。
```

---

## 开发流程

### 1. Fork 和 Clone

```bash
# Fork 本仓库（在 GitHub 网页上操作）
# 然后克隆你的 fork
git clone https://github.com/<your-username>/hermes-adapter.git
cd hermes-adapter

# 添加上游仓库
git remote add upstream https://github.com/yitao/hermes-adapter.git
```

### 2. 设置开发环境

```bash
# 创建虚拟环境
python3 -m venv venv
source venv/bin/activate  # Linux/macOS
# 或
.\venv\Scripts\activate  # Windows

# 安装项目（开发模式）
pip install -e ".[dev]"

# 安装 pre-commit hooks（可选但推荐）
pip install pre-commit
pre-commit install

# 验证安装
pytest tests/ -v
```

### 3. 创建分支

```bash
# 从最新的 main 分支创建特性分支
git checkout main
git pull upstream main

# 创建你的分支
git checkout -b feature/your-feature-name
# 或
git checkout -b fix/your-bugfix-name
```

**分支命名规范:**
- `feature/` — 新功能
- `fix/` — Bug 修复
- `docs/` — 文档改进
- `refactor/` — 代码重构
- `test/` — 测试相关
- `chore/` — 构建/工具相关

### 4. 开发和测试

```bash
# 进行代码更改...

# 运行测试
pytest tests/ -v

# 运行覆盖率检查
pytest tests/ --cov=hermes_adapter --cov-report=term

# 格式化代码
black hermes_adapter.py tests/

# 检查代码
ruff check hermes_adapter.py tests/

# 类型检查
mypy hermes_adapter.py --strict
```

### 5. 提交更改

```bash
# 检查状态
git status

# 添加文件
git add hermes_adapter.py
git add tests/

# 提交（遵循提交规范）
git commit -m "feat: add new feature X

- Add support for Y
- Improve Z performance
- Fixes #123"
```

---

## 代码规范

### Python 代码风格

本项目遵循以下规范:

- **PEP 8** — Python 代码风格指南
- **Black** — 代码格式化（line-length=88）
- **Ruff** — 快速 Linter（替代 flake8）
- **mypy** — 类型检查（strict mode）

### 类型提示

所有公共函数和方法必须包含类型提示:

```python
def handle_chat(self, content: str, metadata: dict | None = None) -> dict:
    """处理聊天消息."""
    ...
```

### 文档字符串

使用 Google 风格的文档字符串:

```python
def _call_hermes(self, prompt: str, timeout: int | None = None) -> str:
    """
    调用 Hermes CLI 执行任务。

    自动检测 CLI 版本：支持 'run' 子命令时用 run 模式，
    否则 fallback 到 'chat -q' 模式。

    Args:
        prompt: 要发送给 Hermes 的提示文本
        timeout: 超时时间（秒），None 表示使用默认值

    Returns:
        Hermes 的输出字符串或错误信息

    Raises:
        subprocess.TimeoutExpired: 当命令超时时
    """
    ...
```

### 导入顺序

按照以下顺序组织导入:

```python
# 1. 标准库
import asyncio
import json
import os
from typing import Any, Optional

# 2. 第三方库
import requests

# 3. 本地模块
from hermes_adapter import HermesAdapter
from orchclaw_adapter import OrchClawAdapter
```

---

## 测试要求

### 测试覆盖率

- **目标**: 90%+ 行覆盖率
- **最低要求**: 80% 行覆盖率

```bash
# 检查覆盖率
pytest tests/ --cov=hermes_adapter --cov-report=term

# 生成 HTML 报告
pytest tests/ --cov=hermes_adapter --cov-report=html
open htmlcov/index.html
```

### 测试类型

1. **单元测试** (`tests/test_*.py`)
   - 测试单个函数/方法
   - 使用 mock 隔离外部依赖

2. **集成测试** (可选)
   - 测试多个组件的交互
   - 需要实际 Hermes CLI

3. **端到端测试** (可选)
   - 完整的用户场景
   - 需要完整的 Hub + Adapter 环境

### Fixture 使用

使用 `conftest.py` 中定义的 fixtures:

```python
def test_my_feature(adapter, stub_hermes_cli):
    """使用预配置的 adapter 和 hermes CLI stub."""
    with stub_hermes_cli:
        result = adapter.handle_chat("Hello")
        assert result["success"] is True
```

---

## 提交规范

本项目使用 [Conventional Commits](https://www.conventionalcommits.org/) 规范。

### 格式

```
<type>(<scope>): <description>
```

**Type 类型:**

| Type | 描述 |
|------|------|
| `feat` | 新功能 |
| `fix` | Bug 修复 |
| `docs` | 文档更改 |
| `style` | 代码格式（不影响代码含义的更改） |
| `refactor` | 代码重构（无功能变化） |
| `test` | 添加或修改测试 |
| `chore` | 构建/工具相关更改 |
| `perf` | 性能优化 |

**Scope (可选):**

- `adapter` — HermesAdapter
- `cli` — CLI 相关
- `config` — 配置相关
- `docs` — 文档
- `tests` — 测试

**示例:**

```bash
feat(adapter): add support for custom timeout per task

允许在任务级别覆盖默认超时时间。

Fixes #42

feat(config): support YAML config file

添加从 YAML 文件加载配置的功能。
config.yaml 优先级高于环境变量。

docs: update installation instructions for macOS

fix(adapter): handle hermes binary not found gracefully

当 hermes 不在 PATH 中时返回清晰的错误信息而不是崩溃。

refactor(adapter): extract CLI mode detection to separate method
```

### 提交消息正文

- 使用祈使句："add feature" 而不是 "added feature"
- 第一行不超过 72 个字符
- 正文每行不超过 100 个字符
- 解释 "what" 和 "why"，而不是 "how"

---

## Pull Request 流程

### 提交 PR 前

1. ✅ 从最新的 `upstream/main` 更新你的分支
   ```bash
   git checkout main
   git pull upstream main
   git checkout feature/your-feature
   git rebase main
   ```

2. ✅ 确保所有测试通过
   ```bash
   pytest tests/ -v
   ```

3. ✅ 确保代码格式化和类型检查通过
   ```bash
   black hermes_adapter.py tests/
   ruff check hermes_adapter.py tests/
   mypy hermes_adapter.py --strict
   ```

4. ✅ 更新文档（如需要）

### PR 模板

在创建 PR 时，请填写以下信息:

**标题**: `[Type] 简短描述` (遵循 Conventional Commits)

**内容:**

```markdown
## 变更类型
- [ ] Bug 修复 (非破坏性更改)
- [ ] 新功能 (非破坏性更改)
- [ ] 破坏性变更
- [ ] 文档更新

## 描述
清晰简洁地描述这个 PR 做了什么。

## 相关 Issue
Closes #123
Fixes #456
Relates to #789

## 测试
描述你如何测试这些更改:
- [ ] 运行了现有测试
- [ ] 添加了新的测试
- [ ] 手动测试了功能

## 检查清单
- [ ] 我的代码遵循项目的代码规范
- [ ] 我已经添加了测试覆盖我的更改
- [ ] 所有测试通过
- [ ] 我已经更新了文档（如需要）
- [ ] 我的提交信息遵循 Conventional Commits

## 截图（如适用）
添加截图帮助理解更改。
```

### 审查流程

1. **自动化检查**: CI 将自动运行测试、代码质量检查
2. **代码审查**: 至少一名维护者需要审查并批准
3. **反馈**: 审查者可能会要求更改，请耐心回应
4. **合并**: 审查通过后，维护者将合并 PR（通常使用 Squash Merge）

---

## 社区

### 获取帮助

- 📖 阅读 [文档](README.md)
- 🔍 搜索 [现有 Issues](https://github.com/yitao/hermes-adapter/issues)
- 💬 在 [Discussions](https://github.com/yitao/hermes-adapter/discussions) 中提问

### 贡献非代码

除了代码，以下贡献同样珍贵:

- 📝 改进文档
- 🌍 添加或改进国际化
- 🎨 设计改进
- 📊 使用反馈和建议

---

## 许可证

贡献即表示你同意你的代码将在 [MIT License](LICENSE) 下发布。

---

感谢你的贡献！🚀
