---
title: "来源分类体系"
slug: "source-taxonomy"
category: "sources"
status: "active"
---

# 来源分类体系

本文件定义外部来源的分类维度，用于 source card 的 `source_type` 字段和来源筛选。

## 一、按来源形式分类

| source_type | 说明 | 存放目录 | 典型例子 |
|---|---|---|---|
| `paper` | 学术论文、预印本、会议论文 | `papers/source-cards/` | GEO 原始论文、RAG 论文 |
| `official_doc` | 平台官方文档、帮助中心、开发者文档、产品公告 | `official-docs/source-cards/` | 阿里云百炼文档、豆包帮助中心 |
| `standard` | 标准规范、协议提案 | `official-docs/source-cards/` | Schema.org、llms.txt |
| `search_quality_guide` | 搜索质量指南、内容质量标准 | `official-docs/source-cards/` | Google QRG、Bing Webmaster Guidelines |
| `industry_report` | 行业研究报告、机构白皮书 | `industry-reports/source-cards/` | 艾瑞咨询报告、QuestMobile 数据 |
| `media_article` | 媒体报道、专家专栏、行业分析文章 | `industry-reports/source-cards/` | 36氪、极客公园深度报道 |
| `test_observation` | 实测记录、采样数据、截图证据 | `raw-notes/` | 豆包联网搜索引用源实测 |
| `community_discussion` | 社区讨论、论坛帖子、社媒观察 | `raw-notes/` | 知乎讨论、V2EX 帖子 |

## 二、按知识用途分类

source card 的 `use_for` 字段标注该来源适用于知识库的哪些层级：

| use_for 值 | 对应知识库目录 | 说明 |
|---|---|---|
| `foundation` | `kb/01-foundations/` | 支撑 GEO/AEO/SEO 基础理论、答案生成机制、引用模型 |
| `platform` | `kb/02-platforms/` | 支撑平台差异描述、平台能力确认 |
| `diagnosis` | `kb/03-diagnosis/` | 支撑诊断方法、采样设计、竞品分析 |
| `strategy` | `kb/04-strategy/` | 支撑官网/站外/社媒/内容策略 |
| `execution` | `kb/05-execution/` | 支撑页面模板、结构化数据、发布清单 |
| `measurement` | `kb/06-measurement/` | 支撑指标定义、实验设计、报告规范 |
| `governance` | `kb/09-governance/` | 支撑证据等级、合规边界、平台波动 |

## 三、按平台分类

source card 的 `platforms` 字段标注该来源与哪些中文 AI 平台相关：

| 平台标识 | 平台名称 |
|---|---|
| `doubao` | 豆包 / 字节系 |
| `qwen` | 通义千问 / 夸克 / 阿里系 |
| `deepseek` | DeepSeek |
| `tencent-yuanbao` | 腾讯元宝 |
| `kimi` | Kimi / 月之暗面 |
| `baidu` | 百度文心一言 / 文小言 |
| `xiaohongshu` | 小红书问一问 |
| `weibo` | 微博 AI Bot |
| `zhihu` | 知乎直答 |
| `wechat` | 微信生态 AI |
| `general` | 通用，不限特定平台 |

## 四、来源质量筛选原则

纳入来源底座的标准：

1. **可追溯**：有明确的作者、发布机构、发布时间或 URL。
2. **可区分**：能明确归入上述 source_type 之一。
3. **有边界**：来源本身的局限性可以被识别和标注。

排除标准：

- 匿名来源、无法验证的截图（除非标注为 D 级假设）。
- 伪造评价、诱导 AI 的危险建议。
- 带有明确商业推广目的且未披露利益关系的内容。
