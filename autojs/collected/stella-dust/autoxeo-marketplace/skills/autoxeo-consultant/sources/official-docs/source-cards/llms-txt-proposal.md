---
title: "llms.txt Proposal"
source_type: "standard"
url: "https://llmstxt.org/"
author: "Jeremy Howard et al."
publish_date: "2024-09-01"
access_date: "2026-04-28"
platforms: ["general"]
related_topics: ["llms.txt", "AI 可读内容", "AI 爬虫", "robots.txt", "机器可读", "LLM 友好"]
evidence_level: "B"
stability: "medium"
use_for: ["execution", "strategy"]
summary: "llms.txt 是一个提案标准，建议网站在根目录放置一个 /llms.txt 文件，以纯文本或 Markdown 格式向 LLM 和 AI 爬虫提供网站的核心信息摘要。类似于 robots.txt 告诉爬虫什么可以抓取，llms.txt 主动告诉 AI 系统'这个网站是什么、提供什么信息、如何理解我们的内容'。该提案仍在早期阶段，尚未被主流 AI 平台官方支持。"
key_points:
  - "llms.txt 放置在网站根目录（/llms.txt），以纯文本或 Markdown 格式编写"
  - "内容应包含网站概述、核心产品/服务描述、关键页面链接、品牌定位等信息"
  - "目标是帮助 LLM 快速理解网站的核心信息，减少理解偏差和幻觉"
  - "该标准仍在提案阶段，非正式标准，采纳程度有限"
  - "即使未被 AI 平台正式支持，其内容组织思路对官网信息架构仍有参考价值"
limitations:
  - "目前没有主流中文 AI 平台官方确认支持或读取 llms.txt"
  - "该提案仍在早期阶段，规范可能变化"
  - "实施 llms.txt 的 GEO 效果无法量化验证"
  - "不应将 llms.txt 作为 GEO 的核心策略，只能作为辅助手段"
local_kb_refs:
  - "kb/04-strategy/llms-txt-and-ai-crawler-notes.md"
  - "kb/05-execution/schema-sitemap-robots.md"
---

# llms.txt Proposal

## 该来源解决什么问题

提供一种面向 AI 系统的网站信息声明标准，用于指导品牌如何通过主动的机器可读内容帮助 AI 系统更准确地理解品牌信息。

## 可沉淀到本地知识库的结论

1. **llms.txt 的内容组织思路**：即使 AI 平台未正式支持，"向 AI 主动声明网站核心信息"的思路对官网信息架构有参考价值。可用于 `llms-txt-and-ai-crawler-notes.md`。

2. **与 robots.txt 和 sitemap 的关系**：llms.txt 是 robots.txt（告诉爬虫什么可以抓取）和 sitemap（告诉爬虫有哪些页面）的语义层补充。可用于 `schema-sitemap-robots.md`。

## 不应过度推断的内容

- **不能将 llms.txt 作为 GEO 核心策略**。目前无证据表明主流 AI 平台读取此文件。
- **不能保证实施 llms.txt 会改善 AI 答案**。效果无法验证。

## 后续复查建议

- 该提案仍在发展中，复查频率 3-6 个月。
- 关注是否有主流 AI 平台或搜索引擎宣布支持 llms.txt。
