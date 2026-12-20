# 抖音procc

<p align="center">
  <a href="https://github.com/tiantong007/io.github.tiantong007.douyinspark"><img src="https://img.shields.io/badge/源码仓库-douyinspark-181717?logo=github" alt="源码仓库"></a>
  <a href="https://github.com/Xposed-Modules-Repo/io.github.tiantong007.douyinspark"><img src="https://img.shields.io/badge/另一版本-简版抖音续火花cc-2f81f7" alt="另一版本"></a>
  <a href="https://github.com/tiantong007/io.github.tiantong007.douyinspark/stargazers"><img src="https://img.shields.io/github/stars/tiantong007/io.github.tiantong007.douyinspark?style=social" alt="Star"></a>
  <a href="https://github.com/tiantong007/io.github.tiantong007.douyinspark/issues"><img src="https://img.shields.io/github/issues/tiantong007/io.github.tiantong007.douyinspark" alt="Issue"></a>
</p>

## 界面预览

<p align="center">
  <a href="https://tiantong007.github.io/io.github.tiantong007.douyinspark/ui/index-b.html"><img src="https://raw.githubusercontent.com/tiantong007/io.github.tiantong007.douyinspark/main/docs/ui/preview-status.png" width="360" alt="状态看板"></a>
  <a href="https://tiantong007.github.io/io.github.tiantong007.douyinspark/ui/index-b.html"><img src="https://raw.githubusercontent.com/tiantong007/io.github.tiantong007.douyinspark/main/docs/ui/preview-drawer-b.png" width="360" alt="侧边栏"></a>
</p>

<p align="center"><sub>状态看板 · 侧边栏（点图进入可点原型）</sub></p>

抖音「自动续火花 + Pro 工具层」LSPosed 模块 · **全功能版（full）**。一套代码的 Pro 形态：在续火花之外，额外提供 81 个抖音工具与本机 REST / MCP 接口。

> **关于本版本**：全功能版 **full**（含工具层），独立包名 `io.github.tiantong007.douyinpro`，可与简版同时安装；同时安装时全功能版优先、简版自动让位。只需要续火花可装简版（另一商店条目）。

**下载**：见本仓库 [Releases](https://github.com/Xposed-Modules-Repo/io.github.tiantong007.douyinpro/releases)。

## 它能做什么

- **自动续火花**：给抖音判定今天还没互动的会话，自动发一条你自己写的私信，每会话每天最多一条；五档分类（全部 / 已燃 / 待互动 / 待发 / 无火花）+ 发送名单。
- **真实状态驱动**：徽章永远显示抖音真实状态，规则只决定「谁被自动续」，绝不改写真实状态。
- **定时唤醒**：每天到点拉起抖音，发完关掉；自动 / 仅 root / 仅免 root 三种通道，失败可回退；15 分钟 JobScheduler 兜底。

## Pro 功能（本版独有）

- **81 个抖音工具**：私信 / 账号 / 视频 / 搜索 / 评论 / 互动 / 发布 / 数据库 / 通知 / 系统 / 逆向调试。
- **本机 HTTP 接口**：抖音进程内起 `127.0.0.1:19320` —— `GET /api` 列表、`POST /api/{工具名}` 调用、`/mcp` 给 AI 客户端。
- **App 内工具台 / 调试页**：工具台按分组列出全部工具；调试页显示接口地址、宿主存活、工具数、curl 示例。
- **AutoJs 只读接口**：ContentProvider `io.github.tiantong007.douyinpro.config`，供外部脚本只读取数。

## 安装

1. 装本 APK。
2. LSPosed 里启用，勾作用域「抖音」。
3. **强制停止抖音再打开**。
4. 打开模块 App 一次，看「设置 → 运行日志」有内容即接通。
5. 设置 → 定时唤醒 → 唤醒权限：四项确认开启，点「测试唤醒」提示「已拉起抖音」即通。

## 致谢

- [yfishyon/doumcp](https://github.com/yfishyon/doumcp)：本版的工具命名与参数、部分抖音 IM 协议和表情交互参考了该项目的公开实现（Apache-2.0）。本项目与 doumcp 无隶属关系。

## 许可

Apache-2.0，见 [LICENSE](LICENSE)。
