---
title: "Schema.org 规范"
source_type: "standard"
url: "https://schema.org/"
author: "Schema.org Community (Google, Microsoft, Yahoo, Yandex)"
publish_date: "2011-06-02"
access_date: "2026-04-28"
platforms: ["general"]
related_topics: ["结构化数据", "JSON-LD", "Organization", "Article", "Product", "FAQ", "HowTo", "品牌实体", "知识图谱"]
evidence_level: "A"
stability: "stable"
use_for: ["execution", "strategy", "foundation"]
summary: "Schema.org 是由 Google、Microsoft、Yahoo、Yandex 联合发起的结构化数据标记标准。通过在网页中嵌入 JSON-LD 格式的 Schema.org 标记，帮助搜索引擎和 AI 系统理解页面中的实体、属性和关系。对于 GEO 而言，Schema.org 标记是提升品牌实体在 AI 系统中可识别性和准确性的重要技术手段。"
key_points:
  - "Schema.org 定义了丰富的类型体系（Organization, Product, Article, FAQ, HowTo, Person 等），可用于标注品牌实体及其属性"
  - "JSON-LD 是推荐的实现格式，嵌入在 HTML <script> 标签中，不影响页面渲染"
  - "Google 搜索明确支持 Schema.org 标记，可触发富媒体搜索结果"
  - "sameAs 属性可关联品牌在不同平台的官方页面，强化实体一致性"
  - "FAQ 和 HowTo 标记可提升内容被 AI 提取和引用的结构化程度"
limitations:
  - "中文 AI 平台是否在联网检索时解析 Schema.org 标记未经官方确认"
  - "Schema.org 标记本身不能保证被 AI 系统引用，只是提高内容可理解性"
  - "标记错误（信息与页面内容不一致）可能产生负面影响"
  - "Schema.org 标准庞大复杂，实际使用中只需关注与品牌 GEO 相关的核心类型"
local_kb_refs:
  - "kb/05-execution/schema-sitemap-robots.md"
  - "kb/01-foundations/brand-entity-model.md"
  - "kb/04-strategy/official-website-strategy.md"
---

# Schema.org 规范

## 该来源解决什么问题

提供结构化数据标记的权威标准定义，用于指导品牌官网在 GEO 场景下如何通过结构化数据提升内容的机器可理解性，帮助 AI 系统更准确地识别品牌实体和内容属性。

## 可沉淀到本地知识库的结论

1. **结构化数据提升内容可理解性**：Schema.org 标记帮助机器理解"这个页面说的是什么实体、有什么属性"。可用于 `schema-sitemap-robots.md` 的核心实施指南。

2. **品牌实体标注**：Organization、Product、sameAs 等类型可用于强化品牌实体在 AI 系统中的可识别性。可用于 `brand-entity-model.md` 的实体治理实践。

3. **FAQ/HowTo 标记**：结构化的问答和操作步骤标记可能提升被 AI 答案引用的概率。可用于 `official-website-strategy.md` 的内容结构建议。

## 不应过度推断的内容

- **不能假设中文 AI 平台解析 Schema.org 标记**。Google 明确支持，但中文 AI 平台的联网检索是否解析这些标记未经确认。
- **不能把 Schema.org 标记等同于 GEO 效果**。标记只是技术基础，内容质量和来源权威性仍是核心。

## 后续复查建议

- Schema.org 标准本身比较稳定，复查频率 12 个月。
- 关注中文 AI 平台是否发布结构化数据相关的官方指引。
