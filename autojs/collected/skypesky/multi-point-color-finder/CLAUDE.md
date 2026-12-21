# CLAUDE.md

项目结构说明见 `.docs/ARCHITECTURE.md`（内部文档，不对外发布）。

## ⚠️ 重要：本项目使用 Bun 管理依赖

**不要使用 `npm` / `npm install`**，必须使用 `bun` 命令：

- 安装依赖：`bun install`（不要用 `npm install`）
- 运行脚本：`bun run <script>`（不要用 `npm run`）
- 构建：`bun run build` 或 `bun run tauri build`

## 代码改动规则

每当源代码文件（`src/` 下的 `.ts`/`.tsx` 或 `src-tauri/src/` 下的 `.rs` 文件）有改动时：

1. 执行 `bun run test:run` 确认测试通过
2. 执行 `cargo check --manifest-path src-tauri/Cargo.toml` 确认 Rust 编译通过
3. 验证改动功能正常

测试文件（`.test.ts`）的 TypeScript 错误不阻塞构建，可忽略。

## 文档更新规则

每当源代码文件（`src/` 下的 `.ts`/`.tsx` 或 `src-tauri/src/` 下的 `.rs` 文件）有改动时，**必须同步检查并更新相关文档**，确保文档与代码行为一致：

1. 检查 `docs/` 目录下的文档是否有需要同步更新的内容
2. 如果文档描述与代码行为不一致，必须修改文档使其一致
3. 运行 `bun run doc` 验证文档可以正常构建

**特别注意**：当添加新功能、修改现有功能或修复 bug 时，务必检查相关文档是否需要更新。禁止出现代码已变更但文档未跟进的情况。

常见需要更新的文档位置：
- `docs/zh-cn/guide/*.md` - 功能使用指南
- `docs/images/README.md` - 截图清单说明

## 测试规范

1. **不要使用生产环境的配置** - 所有测试必须使用临时配置
2. **不要破坏生产环境的一切配置** - 测试代码不能修改用户数据
3. **一切配置路径都要用临时的** - 使用 `tempfile` 或临时目录
