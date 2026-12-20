# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Added

- 完整的中文文档支持
- CI/CD 自动化测试和发布工作流
- Dependabot 依赖自动更新

### Changed

### Fixed

### Removed

---

## [0.1.0] - 2026-05-25

### Added

- 初始版本发布
- 基础 HermesAdapter 实现
- 支持 `hermes run` 和 `hermes chat -q` 双模式
- 任务处理 (handle_task) 和聊天处理 (handle_chat)
- 心跳检测和统计收集
- Token 使用量追踪
- 系统监控 (进程级统计)
- 配置文件支持 (config.yaml)
- 环境变量配置
- 完整测试套件 (51 个测试，全部通过 ✅)
- 代码格式化 (Black) 和 Lint (Ruff)
- 类型检查 (mypy strict mode)
- 基础文档 (README, CONTRIBUTING, API, USER_GUIDE)
- 项目协调看板 (TASKS.md)
- 发布管理文档 (RELEASES.md)
- GitHub Actions CI/CD 工作流
  - Lint & 格式化检查
  - 多版本 Python 测试矩阵
  - 安全扫描 (Bandit, Safety)
  - 文档链接检查
  - 覆盖率报告 (Codecov)
- GitHub Release 自动化工作流
  - 自动构建分发包
  - 发布到 PyPI
  - 创建 GitHub Release
  - TestPyPI 预发布支持
- Dependabot 配置 (Python, GitHub Actions, npm)

### Changed

- 优化 CLI 模式检测逻辑并添加缓存
- 改进 token 提取的正则表达式回退机制
- 完善错误处理和日志输出

### Fixed

- 修复 Hermes CLI 未找到时的错误处理
- 修复命令超时处理
- 修复非零退出码的错误信息提取
- 修复 token 提取正则回退逻辑 (4 个测试用例)
- 修复 pyproject.toml TOML 语法错误 (mypy exclude 配置)
- 添加缺失的 `__version__` 模块属性

### Security

- 添加 Bandit 安全扫描到 CI
- 依赖漏洞检查 (Safety)

---

## [0.2.0] - 计划中 (2026-06-08)

### Planned

- 更多单元测试和边界条件覆盖
- 集成测试套件
- 性能基准测试
- 多 Hub 支持
- 国际化支持 (i18n)
- 代码覆盖率 > 95%

