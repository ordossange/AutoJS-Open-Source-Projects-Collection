---
title: "来源注册表"
slug: "source-registry"
category: "sources"
status: "active"
---

# 来源注册表

本文件是所有已登记外部来源的主索引。每一个外部来源在 `sources/` 目录下对应一个 source card 文件。

## 使用方式

1. 写新知识文档时，在 source card 中查找支撑结论的来源。
2. 引用来源时，在知识文档的 `source_refs` frontmatter 中填入对应 source card 路径。
3. 新增来源时，先创建 source card，再更新本注册表。

## 来源卡格式

所有 source card 遵循 `tools/source-card.schema.json` 定义的格式。核心字段：

- `title`：来源标题
- `source_type`：来源类型（见 `source-taxonomy.md`）
- `evidence_level`：证据等级（A/B/C/D，见 `source-evidence-levels.md`）
- `stability`：稳定性（stable / medium / volatile）
- `summary`：100-300 字摘要
- `key_points`：关键观点列表
- `limitations`：该来源的局限
- `local_kb_refs`：与哪些本地知识文档关联

## 来源目录结构

```
sources/
├── papers/                    # 学术论文、预印本
│   ├── README.md
│   └── source-cards/          # 论文 source cards
├── official-docs/             # 平台官方文档、帮助中心、开发者文档
│   ├── README.md
│   └── source-cards/          # 官方文档 source cards
├── industry-reports/          # 行业报告、机构研究
│   ├── README.md
│   └── source-cards/          # 报告 source cards
└── raw-notes/                 # 未整理的原始笔记、观察
    └── README.md
```

## 已登记来源索引

### 论文类（papers/）

| 编号 | 标题 | 证据等级 | 稳定性 | 关联主题 | 状态 |
|---|---|---|---|---|---|
| P001 | GEO: Generative Engine Optimization | A | stable | GEO 定义、可见度优化 | 已创建 |
| P002 | Retrieval-Augmented Generation for Knowledge-Intensive NLP Tasks | A | stable | RAG、检索增强、知识融合 | 已创建 |
| P003 | Introduction to Information Retrieval | A | stable | 检索基础、索引、排序 | 已创建 |
| P004 | Generative Engine Optimization: How to Dominate AI Search | A | stable | 第三方来源、跨引擎差异、查询改写敏感性 | 已创建 |

### 官方文档类（official-docs/）

| 编号 | 标题 | 证据等级 | 稳定性 | 关联主题 | 状态 |
|---|---|---|---|---|---|
| O001 | Google SEO Starter Guide | A | stable | SEO 基础、可抓取性 | 已创建 |
| O002 | Google Search Quality Rater Guidelines | A | medium | E-E-A-T、页面质量 | 已创建 |
| O003 | 阿里云百炼 / 千问联网检索文档 | A | volatile | 千问平台能力 | 已创建 |
| O004 | 火山引擎 / 豆包产品文档 | A | volatile | 豆包平台能力 | 已创建 |
| O005 | Kimi / Moonshot 官方文档 | A | volatile | Kimi 平台能力 | 已创建 |
| O006 | Schema.org 规范 | A | stable | 结构化数据 | 已创建 |
| O007 | llms.txt Proposal | B | medium | AI 可读内容标准 | 已创建 |
| O008 | 腾讯混元 / 元宝产品文档 | A | volatile | 腾讯元宝、混元、微信生态 | 已创建 |
| O009 | 百度文心一言 / 文小言产品文档 | A | volatile | 百度 AI、百度搜索生态 | 已创建 |
| O010 | 微博 AI Bot 产品观察 | B | volatile | 微博 AI、社交平台 | 已创建 |
| O011 | 知乎直答产品文档 | B | volatile | 知乎直答、站内 RAG | 已创建 |
| O012 | 微信搜一搜与微信生态 AI 功能 | B | volatile | 微信搜一搜、封闭生态 | 已创建 |

### 行业报告类（industry-reports/）

| 编号 | 标题 | 证据等级 | 稳定性 | 关联主题 | 状态 |
|---|---|---|---|---|---|
| R001 | （预留）| - | - | - | 待创建 |

## 来源登记流程

1. 确认来源的类型（论文 / 官方文档 / 行业报告 / 原始笔记）。
2. 按 `source-taxonomy.md` 分类。
3. 按 `source-evidence-levels.md` 评定证据等级。
4. 在对应子目录下创建 source card 文件。
5. 更新本注册表。
6. 在使用该来源的知识文档中添加 `source_refs` 引用。
