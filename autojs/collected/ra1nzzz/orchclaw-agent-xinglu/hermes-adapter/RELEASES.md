# Release Management

Hermes Adapter 版本发布流程和指南。

**维护者**: xinglu (星露)
**最后更新**: 2026-05-25

---

## 目录

1. [版本策略](#版本策略)
2. [发布流程](#发布流程)
3. [变更日志规范](#变更日志规范)
4. [发布检查清单](#发布检查清单)
5. [自动化发布](#自动化发布)
6. [回滚流程](#回滚流程)
7. [版本历史](#版本历史)

---

## 版本策略

### 语义化版本

本项目遵循 [语义化版本 2.0.0](https://semver.org/lang/zh-CN/) 规范:

```
主版本号.次版本号.修订号 (MAJOR.MINOR.PATCH)

示例: 1.2.3
      │  │  │
      │  │  └─ 修订号: Bug 修复
      │  └──── 次版本号: 新功能（向下兼容）
      └─────── 主版本号: 重大变更（不兼容）
```

### 版本类型

| 版本类型 | 示例 | 描述 |
|---------|------|------|
| **主版本** | `1.0.0` → `2.0.0` | 不兼容的 API 变更 |
| **次版本** | `1.0.0` → `1.1.0` | 向下兼容的新功能 |
| **修订版** | `1.0.0` → `1.0.1` | 向下兼容的问题修复 |

### 预发布版本

预发布版本附加到标准版本号后面:

```
1.0.0-alpha.1   # Alpha 版本
1.0.0-beta.1    # Beta 版本
1.0.0-rc.1      # Release Candidate
```

### 支持策略

- **当前稳定版**: 持续 Bug 修复和安全更新
- **旧版本**: 仅关键安全修复
- **预发布**: 不用于生产环境

---

## 发布流程

### 发布前准备

#### 1. 确认版本目标

检查 [TASKS.md](TASKS.md) 确认本版本包含的任务:

```bash
# 查看已完成但未发布的任务
grep -A 5 "\[ \]" TASKS.md | grep "已完成"
```

#### 2. 更新代码

```bash
# 确保 main 分支最新
git checkout main
git pull origin main

# 创建发布分支
git checkout -b release/v0.2.0
```

#### 3. 更新版本号

更新以下文件中的版本号:

- `pyproject.toml`
- `hermes_adapter.py` (模块级 `__version__`)
- `README.md` ( badges 和引用)
- `docs/API.md`

```python
# hermes_adapter.py
__version__ = "0.2.0"
```

#### 4. 更新 CHANGELOG.md

按照 [变更日志规范](#变更日志规范) 更新 `CHANGELOG.md`:

```markdown
## [0.2.0] - 2026-06-08

### Added
- 新功能描述

### Fixed
- 修复的 Bug 描述

### Changed
- 变更描述
```

#### 5. 运行完整测试套件

```bash
# 单元测试
pytest tests/ -v

# 覆盖率检查
pytest tests/ --cov=hermes_adapter --cov-report=term
# 确保覆盖率 > 90%

# 代码质量检查
black --check hermes_adapter.py tests/
ruff check hermes_adapter.py tests/
mypy hermes_adapter.py --strict
```

**必须所有测试通过才能发布！**

#### 6. 构建分发包

```bash
# 构建 wheel 和 sdist
python -m build

# 检查构建产物
ls -lh dist/
# 应包含:
#   hermes_adapter-0.2.0-py3-none-any.whl
#   hermes_adapter-0.2.0.tar.gz

# 本地测试安装
pip install dist/hermes_adapter-0.2.0-py3-none-any.whl
```

### 发布到 PyPI

#### 1. 配置 PyPI Token

```bash
# 安装 twine
pip install twine

# 配置 ~/.pypirc
[distutils]
  index-servers =
    pypi
    testpypi

[pypi]
  username = __token__
  password = pypi-xxxxxxxxxxxxxxxx

[testpypi]
  repository = https://test.pypi.org/legacy/
  username = __token__
  password = test-xxxxxxxxxxxxxxxx
```

#### 2. 发布到 TestPyPI (可选)

```bash
# 先发布到测试环境
twine upload --repository testpypi dist/*

# 测试安装
pip install --index-url https://test.pypi.org/simple/ hermes-adapter
```

#### 3. 发布到 PyPI

```bash
# 发布
twine upload dist/*

# 验证
pip install hermes-adapter==0.2.0
```

### 创建 GitHub Release

#### 1. 打标签

```bash
# 在发布分支上创建标签
git checkout release/v0.2.0
git tag -a v0.2.0 -m "Release v0.2.0: 修复 token 提取 Bug"

# 推送标签
git push origin v0.2.0
```

#### 2. 创建 GitHub Release

在 GitHub 仓库页面:
1. 导航到 **Releases**
2. 点击 **Create a new release**
3. 选择标签 `v0.2.0`
4. 填写 Release Notes (从 CHANGELOG.md 复制)
5. 点击 **Publish release**

或者使用 GitHub CLI:

```bash
gh release create v0.2.0 \
  --title "v0.2.0: 修复 token 提取 Bug" \
  --notes-file RELEASE_NOTES.md \
  --latest
```

#### 3. 更新 README 徽章

确保 README.md 中的版本徽章指向最新版本:

```markdown
[![PyPI version](https://badge.fury.io/py/hermes-adapter.svg)](https://badge.fury.io/py/hermes-adapter)
[![Python 3.14+](https://img.shields.io/badge/python-3.14+-blue.svg)](https://www.python.org/downloads/)
```

### 合并发布分支

```bash
# 切回 main
git checkout main
git pull origin main

# 合并发布分支
git merge --no-ff release/v0.2.0 -m "chore: release v0.2.0"

# 推送
git push origin main

# 删除发布分支
git branch -d release/v0.2.0
git push origin --delete release/v0.2.0
```

### 发布后

1. **验证 PyPI 安装**:
   ```bash
   pip install hermes-adapter==0.2.0
   ```

2. **验证文档**:
   - 检查 GitHub Pages (如果启用)
   - 确认文档链接有效

3. **通知用户**:
   - 发布到 GitHub Discussions
   - 发送通知到相关频道

4. **监控反馈**:
   - 监控 Issues
   - 监控下载统计

---

## 变更日志规范

### 文件格式

`CHANGELOG.md` 遵循 [Keep a Changelog](https://keepachangelog.com/zh-CN/1.0.0/) 格式:

```markdown
# Changelog

## [Unreleased]
### Added
### Changed
### Deprecated
### Removed
### Fixed
### Security

## [0.2.0] - 2026-06-08
### Added
- 新功能

### Fixed
- Bug 修复

## [0.1.0] - 2026-05-25
### Added
- 初始版本
```

### 分类标签

| 标签 | 描述 |
|------|------|
| `Added` | 新添加的功能 |
| `Changed` | 对现有功能的变更 |
| `Deprecated` | 即将被移除的功能 |
| `Removed` | 已移除的功能 |
| `Fixed` | Bug 修复 |
| `Security` | 安全修复 |

### 提交信息自动生成

可以使用 `standard-version` 或 `semantic-release` 自动生成 CHANGELOG:

```bash
# 安装 standard-version
npm install -g standard-version

# 生成新版本
standard-version --release-as minor

# 查看 CHANGELOG.md 的更新
git diff CHANGELOG.md
```

---

## 发布检查清单

### 发布前

- [ ] 所有任务已完成并通过验收
- [ ] 所有测试通过 (pytest)
- [ ] 代码覆盖率 > 90%
- [ ] Black 格式化检查通过
- [ ] Ruff Lint 检查通过
- [ ] mypy 类型检查通过
- [ ] 更新 CHANGELOG.md
- [ ] 更新版本号 (pyproject.toml, __init__.py)
- [ ] 更新 README.md 中的版本引用
- [ ] 构建分发包并测试安装
- [ ] 确认 PyPI 账户配置正确
- [ ] 准备 Release Notes

### 发布中

- [ ] 创建发布分支
- [ ] 合并所有相关 PR
- [ ] 打 Git 标签
- [ ] 推送到 GitHub
- [ ] 发布到 PyPI
- [ ] 创建 GitHub Release

### 发布后

- [ ] 验证 PyPI 安装
- [ ] 验证 GitHub Release 可见
- [ ] 更新文档网站（如有）
- [ ] 通知社区
- [ ] 监控 Issues 和反馈
- [ ] 关闭已修复的 Issues
- [ ] 更新项目看板 (TASKS.md)

---

## 自动化发布

### GitHub Actions Release Workflow

创建 `.github/workflows/release.yml`:

```yaml
name: Release

on:
  push:
    tags:
      - 'v*'

jobs:
  release:
    runs-on: ubuntu-latest

    steps:
      - name: Checkout code
        uses: actions/checkout@v4
        with:
          fetch-depth: 0

      - name: Set up Python
        uses: actions/setup-python@v5
        with:
          python-version: "3.14"

      - name: Install dependencies
        run: |
          pip install --upgrade pip
          pip install build twine

      - name: Build package
        run: python -m build

      - name: Publish to PyPI
        env:
          TWINE_USERNAME: __token__
          TWINE_PASSWORD: ${{ secrets.PYPI_TOKEN }}
        run: twine upload dist/*

      - name: Create GitHub Release
        uses: softprops/action-gh-release@v1
        with:
          files: dist/*
          generate_release_notes: true
```

### 自动版本号管理

使用 `setuptools-scm` 自动从 Git 标签获取版本号:

```toml
# pyproject.toml
[project]
name = "hermes-adapter"
dynamic = ["version"]

[tool.setuptools.dynamic]
version = {attr = "hermes_adapter.__version__"}
```

---

## 回滚流程

### 何时回滚

- PyPI 发布后发现严重 Bug
- 安装失败
- 核心功能不工作

### 回滚步骤

#### 1. 撤销 PyPI 发布

```bash
# 从 PyPI 删除版本 (需管理员权限)
# 访问 https://pypi.org/manage/project/hermes-adapter/releases/
# 删除有问题的版本
```

#### 2. 撤销 GitHub Release

```bash
# 删除标签
git push --delete origin v0.2.0

# 删除 Release
gh release delete v0.2.0
```

#### 3. 创建修复版本

```bash
# 从上一个稳定版本创建修复分支
git checkout v0.1.0
git checkout -b hotfix/v0.2.1

# 修复 Bug
# ... 进行修复 ...

# 更新版本号
git commit -am "fix: critical bug in v0.2.0"

# 发布修复版本
git tag -a v0.2.1 -m "Hotfix v0.2.1: Rollback v0.2.0"
git push origin v0.2.1
```

### 避免回滚

- 充分测试预发布版本
- 使用 TestPyPI 验证
- 分批发布（金丝雀发布）
- 监控发布后指标

---

## 版本历史

### v0.1.0 (2026-05-25) — 基础设施

**状态**: 🟢 已发布

**主要变更**:
- ✅ 初始版本发布
- ✅ 基础文档 (README, CONTRIBUTING, API, USER_GUIDE)
- ✅ CI/CD 工作流
- ✅ 任务追踪看板
- ✅ 测试覆盖率 ~92%

**已知问题**:
- 4 个正则回退测试失败
- 无自动化发布流程

---

### v0.2.0 (计划中) — 质量和稳定性

**状态**: 🟡 开发中

**目标**: 2026-06-08

**计划变更**:

#### 修复 (Fixed)
- [ ] 修复 token 提取正则回退 Bug (bug-001)
- [ ] 修复测试覆盖率问题

#### 新增 (Added)
- [ ] GitHub Release 自动化工作流 (ci-003)
- [ ] Dependabot 配置 (ci-004)
- [ ] 发布流程文档 (doc-002)

#### 改进 (Changed)
- [ ] 完善集成测试

---

### v0.3.0 (计划中) — 测试和性能

**状态**: ⚪ 计划中

**目标**: 2026-06-22

**计划**:
- 更多单元测试
- 性能基准测试
- 代码覆盖率 > 95%

---

### v0.4.0 (计划中) — 增强功能

**状态**: ⚪ 计划中

**目标**: 2026-07-06

**计划**:
- 国际化支持
- 多 Hub 支持
- 更多 Hermes 特性集成

---

## 发布节奏

### 常规发布

- **修订版**: 按需发布（Bug 修复）
- **次版本**: 每 2 周发布一次
- **主版本**: 按需发布（重大变更）

### 紧急发布

对于严重安全漏洞或数据丢失风险:

1. 立即评估影响
2. 创建修复分支
3. 加速测试和审查
4. 24 小时内发布
5. 通知所有用户

---

## 发布公告模板

```markdown
# 🎉 Hermes Adapter v0.2.0 发布

我们很高兴地宣布 Hermes Adapter v0.2.0 发布！

## 主要变更

### 🐛 Bug 修复
- 修复了 token 提取正则回退逻辑，解决 4 个测试失败问题

### 🚀 新功能
- 新增 GitHub Release 自动化工作流
- 集成 Dependabot 自动依赖更新

### 📚 文档
- 新增完整的发布流程文档

## 升级指南

从 v0.1.0 升级:

```bash
pip install --upgrade hermes-adapter
```

## 完整变更日志

查看 [CHANGELOG.md](CHANGELOG.md) 了解详细变更。

## 反馈

如遇到问题，请在 [GitHub Issues](https://github.com/yitao/hermes-adapter/issues) 提交。

感谢所有贡献者！🚀
```

---

_本文档由项目协调者维护，每次发布后更新。_
