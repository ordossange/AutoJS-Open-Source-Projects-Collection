# 医考帮题库

医考帮医学考研 / 临床期末真题题库 —— 数据采集脚本 + 离线刷题桌面应用。

本项目包含两部分：

1. **数据采集与处理脚本**（`crawler/`、`processor/`）：从医考帮 App 抓取试题，清洗并生成 SQLite 题库。
2. **离线刷题桌面应用**（`quizrx/`）：基于 Tauri 2 的 Windows 桌面应用，无需联网即可刷题、搜题、组卷。

## ✨ 功能特性

- 🔒 **离线刷题**：题库内置，无需联网
- 📚 **科目 / 章节浏览**：按医学学科、章节分类查看
- 🎯 **自定义组题**：按科目 / 章节 / 题型 / 题数随机抽题
- 🔍 **全文搜索**：基于 SQLite FTS5 的题干 / 解析全文检索
- ✅ **答案解析**：作答后显示答案、课本出处与解析
- 🎲 **选项乱序**：每次刷题选项随机打乱

## 📥 下载安装

在 [Releases](../../releases) 页面下载最新安装包：

- **`quizrx_0.1.0_x64-setup.exe`** —— 一键安装（推荐，NSIS）
- **`quizrx_0.1.0_x64_en-US.msi`** —— MSI 安装包

> 仅支持 Windows x64。安装包已内置题库数据库。

## 📊 题库规模

| 题型 | 名称 | 题量 |
|------|------|------|
| A1 | 单选题 | 37229 |
| X | 多选题 | 7497 |
| A2 | 案例单选 | 1738 |
| B | 配伍题 | 1281 |
| A3 | 共用题干 | 1040 |
| C | 比较题 | 328 |
| **合计** | | **49113** |

## 📁 项目结构

```
医考帮题库/
├── crawler/                  # 数据采集脚本
│   └── ykb.js                # Auto.js X 爬虫脚本
├── processor/                # 数据处理脚本
│   ├── json_to_sqlite.py     # JSON → SQLite 题库（quizbank.db）
│   ├── dedupe.py             # 题目去重
│   ├── cleanjson.py          # 清理畸形 JSON
│   └── ...                   # 其余清洗脚本
├── quizrx/                   # Tauri 2 桌面应用
│   ├── src/                  # React + TypeScript 前端
│   └── src-tauri/            # Rust 后端（rusqlite + FTS5）
└── main.py
```

## 🖥️ 桌面应用构建

环境要求：Node.js、pnpm、Rust（MSVC 工具链）、VS Build Tools。

```bash
cd quizrx
pnpm install
pnpm tauri build
```

安装包输出在 `quizrx/src-tauri/target/release/bundle/`。

## 🔄 数据采集与处理

1. 用 Auto.js X 在模拟器中运行 `crawler/ykb.js` 抓取试题（JSON）。
2. 运行 `processor/` 下的清洗脚本去重、修正题型。
3. `python processor/json_to_sqlite.py --db quizbank.db` 生成题库数据库。

## ⚠️ 免责声明

本项目仅用于个人学习、研究用途。题库内容版权归原作者及「医考帮」所有，请勿用于任何商业用途。请支持正版。
