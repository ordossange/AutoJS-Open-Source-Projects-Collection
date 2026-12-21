# 为 Multi-Point Color Finder 做贡献

感谢您对 Multi-Point Color Finder 的关注！

## 开发环境配置

### 环境要求

- [Bun](https://bun.sh/)（**禁止**使用 npm/yarn）
- Rust（最新稳定版）
- Node.js 18+

### 安装依赖

```bash
bun install
```

### 开发模式运行

```bash
bun run tauri dev
```

### 生产构建

```bash
bun run tauri build
```

## 代码规范

### 提交信息格式

本项目遵循 [Conventional Commits](https://www.conventionalcommits.org/) 规范：

- `feat:` 新功能
- `fix:` Bug 修复
- `refactor:` 代码重构
- `chore:` 构建/工具类改动
- `docs:` 仅文档改动
- `test:` 添加或更新测试

格式：`<类型>: <描述>`

示例：
```
feat: 添加深色模式支持
fix: 修复旋转图片取色错误
chore: 更新 Rust 依赖
```

### TypeScript 规范

- 所有新代码使用 TypeScript
- 避免使用 `any` 类型
- 对象类型优先使用 interface

### Rust（Tauri 后端）规范

- 提交前运行 `cargo check --manifest-path src-tauri/Cargo.toml`
- 遵循 Rust 惯用法和最佳实践
- 公开 API 应添加文档注释

## 测试规范

### 运行测试

```bash
bun run test:run
```

### Rust 检查

```bash
cargo check --manifest-path src-tauri/Cargo.toml
```

## 文档规范

修改源代码时：

1. 检查 `docs/` 目录下的文档是否需要同步更新
2. 运行 `bun run doc` 确保文档构建正常
3. 如果行为有变化，更新相关使用指南

## Pull Request 流程

1. Fork 本仓库
2. 从 `master` 分支创建功能分支
3. 在通过测试的前提下进行修改
4. 确保 `bun run test:run` 和 `cargo check` 均通过
5. 提交 Pull Request 并附上清晰描述

## 行为准则

- 保持尊重和建设性
- 以项目利益为重
- 大幅度改动前先开 Issue 讨论
