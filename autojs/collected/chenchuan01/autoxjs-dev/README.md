# AutoX.js Dev Skill

[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)
[![AutoX.js](https://img.shields.io/badge/AutoX.js-v6-orange.svg)](https://autoxjs.dayudada.com/v7/docs/rhino)
[![Claude Code](https://img.shields.io/badge/Claude%20Code-Skill-purple.svg)](https://claude.ai/code)

为 Claude Code 提供 AutoX.js 开发支持的 Skill，包括 API 文档查询、代码生成、调试建议等功能。

## ✨ 功能特性

- 📚 **完整的 API 文档查询**：13 个核心模块，177+ API
- 💡 **智能代码生成**：基于 ES5 语法的代码补全
- 🔍 **函数参数说明**：详细的参数类型和返回值说明
- ⚡ **最佳实践建议**：AutoX.js 开发经验和技巧
- 🐛 **常见问题解答**：快速解决开发中的问题

## 📋 版本信息

- **Skill 版本**: v1.0.0
- **AutoX.js 版本**: v6 (Rhino API)
- **JavaScript 语法**: ES5
- **支持模块**: 13 个核心模块
- **API 数量**: 177+

## 🚀 快速安装

### 方法 1: 使用 Git（推荐）

```bash
git clone git@github.com:chenchuan01/autoxjs-dev.git ~/.claude/skills/autoxjs-dev
```

### 方法 2: 下载发布包

1. 从 [Releases](https://github.com/chenchuan01/autoxjs-dev/releases) 下载最新版本
2. 解压到 `~/.claude/skills/autoxjs-dev`
3. 重启 Claude Code

### 方法 3: 手动安装

```bash
# 克隆仓库
git clone git@github.com:chenchuan01/autoxjs-dev.git

# 复制到 skills 目录
cp -r autoxjs-dev ~/.claude/skills/
```

## ✅ 验证安装

安装完成后，在 Claude Code 中询问：

```
如何使用 AutoX.js 启动微信？
```

如果返回详细的 API 说明和代码示例，说明 Skill 已成功安装。

## 📖 使用示例

### 查询 API

```
问：如何启动应用？
答：使用 app.launchApp() 或 app.launch()
```

### 生成代码

```
问：写一个自动点击屏幕中心的脚本
答：提供完整的 ES5 语法代码
```

### 调试建议

```
问：为什么控件找不到？
答：提供排查步骤和解决方案
```

## 🎯 支持的模块

| 模块 | 功能 | API 数量 |
|------|------|----------|
| app | 应用管理 | 11 |
| console | 控制台 | 16 |
| device | 设备信息 | 39 |
| dialogs | 对话框 | 9 |
| files | 文件系统 | 24 |
| globals | 全局函数 | 17 |
| http | 网络请求 | 5 |
| coordinatesBasedAutomation | 坐标操作 | 6 |
| widgetsBasedAutomation | 控件操作 | 28 |
| keys | 按键模拟 | 7 |
| timers | 定时器 | 6 |
| storages | 本地存储 | 2 |
| ui | 用户界面 | 7 |

## ⚠️ 语法限制

AutoX.js v6 使用 **ES5 语法**，不支持 ES6+ 特性：

- ❌ 不支持箭头函数 `() => {}`
- ❌ 不支持 `let` 和 `const`，只能使用 `var`
- ❌ 不支持模板字符串 `` `${variable}` ``
- ❌ 不支持解构赋值 `const {a, b} = obj`
- ❌ 不支持 class 类
- ❌ 不支持 async/await
- ❌ 不支持 Promise（部分模块除外）
- ❌ 不支持扩展运算符 `...`

✅ **正确的写法**：
```javascript
var name = '张三';
var message = '你好，' + name;
console.log(message);
```

## 🔧 故障排除

### Skill 不生效

1. 确认安装路径：`ls ~/.claude/skills/autoxjs-dev/`
2. 检查文件权限：`chmod -R 755 ~/.claude/skills/autoxjs-dev`
3. 重启 Claude Code
4. 清除缓存后重试

### 找不到 skills 目录

```bash
mkdir -p ~/.claude/skills
```

## 🔄 更新 Skill

```bash
cd ~/.claude/skills/autoxjs-dev
git pull origin main
```

## 📚 相关资源

- [AutoX.js 官方文档](https://autoxjs.dayudada.com/v7/docs/rhino)
- [AutoX.js GitHub](https://github.com/kkevsekk1/AutoX)
- [Neovim LSP 插件](https://github.com/chenchuan01/nvim-autoxjs-lsp)
- [Claude Code](https://claude.ai/code)

## 🤝 贡献

欢迎提交 Issue 和 Pull Request！

### 开发指南

1. Fork 本仓库
2. 创建特性分支：`git checkout -b feature/your-feature`
3. 提交更改：`git commit -m 'Add some feature'`
4. 推送分支：`git push origin feature/your-feature`
5. 提交 Pull Request

## 📝 更新日志

### v1.0.0 (2026-03-18)

- ✅ 初始版本发布
- ✅ 支持 AutoX.js v6 (ES5 语法)
- ✅ 包含 13 个核心模块，177+ API
- ✅ 完整的文档和示例代码
- ✅ 详细的语法限制说明

## 📄 许可证

MIT License - 详见 [LICENSE](LICENSE) 文件

## 👤 作者

**chenchuan01**

- GitHub: [@chenchuan01](https://github.com/chenchuan01)

## ⭐ Star History

如果这个项目对你有帮助，请给个 Star ⭐️

---

**注意**：本 Skill 基于 AutoX.js v6 官方文档，使用 ES5 语法。AutoX.js v7 尚未发布，当前文档 URL 中的 v7 路径实际指向 v6 版本。
