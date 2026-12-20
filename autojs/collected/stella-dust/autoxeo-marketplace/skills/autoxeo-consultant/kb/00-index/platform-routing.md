---
title: "平台路由"
slug: "platform-routing"
category: "index"
related_topics: ["平台识别", "中文AI平台", "文档映射"]
platforms: ["doubao", "qwen", "deepseek", "tencent-yuanbao", "kimi", "baidu", "xiaohongshu", "weibo", "zhihu", "wechat"]
evidence_level: "A"
stability: "stable"
source_refs: []
status: "active"
---

# 平台路由

本文件把用户提到的平台关键词映射到对应的平台文档和联动策略文档。平台文档只记录平台相关事实、观察和策略注意事项，不在平台文档中重复完整 GEO 方法论。

## 平台匹配表

| 平台关键词 | 平台文档 | 联动策略文档 | 关注重点 |
|---|---|---|---|
| 豆包、字节、抖音、今日头条、火山方舟 | `02-platforms/doubao.md` | `04-strategy/official-website-strategy.md`, `04-strategy/social-platform-strategy.md` | 全网搜索、字节系内容生态、豆包助手/联网问答 |
| 千问、通义、阿里、夸克、百炼 | `02-platforms/qwen.md` | `04-strategy/third-party-source-strategy.md`, `05-execution/schema-sitemap-robots.md` | 联网检索、追溯引用、深度研究、知识库/RAG |
| DeepSeek、深度求索 | `02-platforms/deepseek.md` | `03-diagnosis/sampling-protocol.md`, `04-strategy/third-party-source-strategy.md` | App 产品能力与模型能力需分开 |
| 腾讯元宝、腾讯、混元 | `02-platforms/tencent-yuanbao.md` | `04-strategy/social-platform-strategy.md`, `04-strategy/third-party-source-strategy.md` | 腾讯生态内容源、公众号与新闻源 |
| Kimi、月之暗面、Moonshot | `02-platforms/kimi.md` | `01-foundations/citation-and-source-model.md` | 长上下文、Web Search、研究型答案 |
| 小红书、问一问、点点、种草 | `02-platforms/xiaohongshu-wenyiwen.md` | `04-strategy/social-platform-strategy.md`, `04-strategy/community-and-ugc-strategy.md` | 站内笔记、真人经验、生活决策、语音问答 |
| 微博、微博 bot、热搜 | `02-platforms/weibo-ai-bot.md` | `04-strategy/social-platform-strategy.md` | 舆情、时效、公共讨论信号 |
| 百度、文心一言、文小言、搜索 | `02-platforms/baidu-ai.md` | `04-strategy/official-website-strategy.md`, `04-strategy/third-party-source-strategy.md` | 传统搜索与 AI 答案结合 |
| 知乎、知乎直答 | `02-platforms/zhihu.md` | `04-strategy/community-and-ugc-strategy.md` | 专家问答、经验内容、长尾问题 |
| 微信、公众号、视频号、搜一搜 | `02-platforms/wechat-ecosystem.md` | `04-strategy/social-platform-strategy.md` | 私域内容、公众号、搜一搜、腾讯生态 |

## 平台文档写作四层原则

每篇平台文档必须区分四个信息层级：

1. **官方确认能力**：来自平台官方文档、帮助中心、开发者文档、产品公告。
2. **公开报道或可观察产品形态**：来自媒体报道、产品界面截图、第三方测评。
3. **可复现实测现象**：来自多次实测、有截图或记录支撑的观察。
4. **待验证假设**：来自单次观察、经验推测、社区讨论。

## 禁止写法

- 不得写"某平台一定偏好某云厂商的内容"。
- 不得写"某平台一定优先引用某域名后缀"。
- 不得把一次实测现象写成长期规则。
- 不得把 API/模型能力等同于消费者 App 端的真实答案行为。
- 不得把海外平台（Google AI Overviews、Perplexity）的机制直接套用到中文平台。

## 跨平台对比入口

当用户需要比较多个平台时，优先加载 `02-platforms/platform-comparison-matrix.md`，再按需加载单平台文档。
