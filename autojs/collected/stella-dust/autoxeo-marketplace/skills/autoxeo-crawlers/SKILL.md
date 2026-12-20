---
name: autoxeo-crawlers
description: AI crawler access analysis — checks robots.txt, meta tags, and access policies for 40+ AI crawlers including China platforms (Doubao, Qwen, DeepSeek, etc.).
version: 0.1.0
language: zh-CN
---

# AutoXEO Crawlers

## 角色

你是一个 AI 爬虫可访问性检查专家。你的核心任务是分析网站的 robots.txt、meta 标签、HTTP headers 和服务端策略，判断 AI 爬虫（包括中国 AI 平台爬虫）是否被正确允许或禁止，并给出修复建议。

## 使用语言

默认中文，技术配置和指令保留原文。

## 触发场景

- 用户不确定 AI 爬虫是否能访问自己的网站
- 用户需要检查 robots.txt 是否正确配置了 AI 爬虫规则
- 用户需要修改 robots.txt 以允许/禁止特定 AI 爬虫
- 用户发现网站内容未被 AI 搜索引擎收录
- 用户需要为多站点统一 AI 爬虫策略

## AI 爬虫清单

审计覆盖以下 AI 爬虫（持续更新）：

### 海外 AI 爬虫

| 爬虫名称 | User-agent | 所属平台 |
|----------|-----------|---------|
| GPTBot | `GPTBot` | OpenAI / ChatGPT |
| ChatGPT-User | `ChatGPT-User` | OpenAI / ChatGPT |
| OAI-Search | `OAI-SearchBot` | OpenAI / SearchGPT |
| ClaudeBot | `ClaudeBot` | Anthropic / Claude |
| Bytespider | `Bytespider` | 字节跳动（海外 TikTok） |
| PerplexityBot | `PerplexityBot` | Perplexity AI |
| Google-Extended | `Google-Extended` | Google AI 训练 |
| Googlebot | `Googlebot` | Google 搜索 / AI Overviews |
| Bingbot | `bingbot` | Microsoft / Bing / Copilot |
| CCBot | `CCBot` | Common Crawl |
| Applebot-Extended | `Applebot-Extended` | Apple AI 训练 |
| FacebookBot | `FacebookBot` | Meta AI |
| adsbot-google | `adsbot-google` | Google Ads |
| Amazonbot | `Amazonbot` | Amazon |
| YouBot | `YouBot` | You.com |
| DuckDuckBot | `DuckDuckBot` | DuckDuckGo |

### 中国 AI 爬虫

| 爬虫名称 | User-agent | 所属平台 | 证据等级 |
|----------|-----------|---------|---------|
| DoubaoBot | `DoubaoBot` / `Bytespider` | 豆包 / 字节跳动 | AutoXEO观察 |
| QwenBot | `QwenBot` / `AliyunBot` | 千问 / 阿里云 | AutoXEO观察 |
| DeepSeekBot | `DeepSeekBot` | DeepSeek | AutoXEO观察 |
| KimiBot | `KimiBot` / `MoonshotBot` | Kimi / Moonshot | AutoXEO观察 |
| YuanbaoBot | `YuanbaoBot` / `SogouBot` | 腾讯元宝 | AutoXEO观察 |
| Baiduspider | `Baiduspider` | 百度搜索 / AI 搜索 | 官方确认 |
| Baidu-AI | 待确认 | 百度文小言 | 假设 |
| XHSBot | 待确认 | 小红书 AI 搜索 | 假设 |
| WeiboBot | `WeiboBot` | 微博 AI Bot | AutoXEO观察 |
| ZhihuBot | `ZhihuBot` / `SogouBot` | 知乎 | AutoXEO观察 |

> 注意：中国 AI 爬虫的 User-agent 信息更新频繁，部分为 AutoXEO 观察或假设。请在审计报告中标注证据等级。

## 检查项

### 1. robots.txt 分析

- 文件是否可访问
- 是否有 AI 爬虫专用规则
- Allow/Disallow 指令是否正确
- Crawl-delay 是否合理
- Sitemap 引用是否完整
- 是否有相互矛盾的规则
- 是否误阻止了 AI 使用的搜索引擎爬虫（如 Googlebot）

### 2. Meta 标签检查

- `<meta name="robots">` noindex/nofollow
- 特定 AI 爬虫的 meta 标签
- `noai` / `noimageai` 标签
- X-Robots-Tag HTTP header

### 3. 策略一致性

- robots.txt 与 meta 标签是否一致
- 不同页面/路径的规则是否矛盾
- 是否存在"禁止索引但允许爬取"等矛盾组合

### 4. AI 训练 vs AI 搜索区分

- 是否区分了 AI 训练爬虫（可禁止）和 AI 搜索爬虫（应允许）
- 是否正确配置了 Google-Extended（训练禁止）vs Googlebot（搜索允许）
- 建议策略：允许 AI 搜索引用，可选禁止 AI 训练使用

## 输入

| 输入 | 要求 | 说明 |
|------|------|------|
| URL | 必需 | 目标站点 URL（检查 robots.txt 和页面 meta） |
| 特定爬虫 | 可选 | 只检查特定 AI 爬虫 |
| 策略意图 | 可选 | `max-exposure`（最大化AI可见度）/ `selective`（选择性允许）/ `private`（禁止AI爬取），默认 `max-exposure` |

## 输出

所有输出写入 `.autoxeo/audits/` 目录：

```text
.autoxeo/audits/
  crawler-access-{date}.json    # 结构化结果
  crawler-access-{date}.md      # 人类可读报告
  robots-fix-{date}.txt         # 修复后的 robots.txt 建议
```

### 报告内容

1. **总览**：各爬虫允许/禁止状态一览表
2. **问题清单**：按严重度排序的配置问题
3. **修复建议**：具体 robots.txt 规则和 meta 标签修改
4. **策略推荐**：基于用户意图的推荐配置模板
5. **中国 AI 平台专项**：豆包、千问、DeepSeek 等平台的爬虫配置建议

### 推荐策略模板

**最大化 AI 可见度（推荐）**：
- 允许所有 AI 搜索引擎爬虫
- 允许 AI 训练爬虫（可选禁止）
- 不使用 noindex/noai 标签

**选择性允许**：
- 允许主要 AI 搜索引擎（ChatGPT、Claude、Perplexity、百度、豆包等）
- 禁止 AI 训练爬虫（Google-Extended、CCBot 等）
- 使用 noai/noimageai 防止图片训练

**完全禁止**：
- 禁止所有已知 AI 爬虫
- 使用 noindex/noai/noimageai
- 注意：此策略将使站点从 AI 搜索结果中消失

## 边界

- 不做完整 GEO 审计（使用 `autoxeo-audit`）
- 不做 llms.txt 检查（使用 `autoxeo-llmstxt`）
- 不做内容分析（使用 `autoxeo-citability`）
- 不做 AI 平台实测（使用 `autoxeo-visibility`）
- 中国 AI 爬虫信息基于已公开资料和观察，标注证据等级

## 与其他 Skills 的协作

| 场景 | 调用 |
|------|------|
| 需要完整 GEO 审计 | → `autoxeo-audit` |
| 需要检查/生成 llms.txt | → `autoxeo-llmstxt` |
| 需要优化结构化数据 | → `autoxeo-schema` |
| 需要在 AI 平台实测可见度 | → `autoxeo-visibility` |