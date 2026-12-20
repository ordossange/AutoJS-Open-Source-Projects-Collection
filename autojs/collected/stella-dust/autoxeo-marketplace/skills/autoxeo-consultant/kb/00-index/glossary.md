---
title: "术语表"
slug: "glossary"
category: "index"
related_topics: ["术语", "缩写", "定义"]
platforms: []
evidence_level: "A"
stability: "stable"
source_refs: []
status: "active"
---

# 术语表

本文件定义 `autoxeo-consultant` 知识库中使用的核心术语。按字母/拼音排序。

## A

**AEO（Answer Engine Optimization）**：答案引擎优化。针对以 AI 问答为核心的搜索场景，优化内容被选为答案来源的概率。是 GEO 的上游概念之一。

**AI 答案可见度**：品牌、产品或内容在 AI 生成答案中出现的频率和质量。包括被提及、被推荐、被引用、被正确描述等多个维度。

## B

**Brand Entity（品牌实体）**：AI 系统对一个品牌的结构化认知，包括名称、类别、属性、关联实体和评价维度。实体一致性影响 AI 答案的准确性。

## C

**Citation（引用）**：AI 答案中标注的信息来源，通常以链接或文字标注形式展示。不同平台的引用展示方式差异很大。

**Citation Quality（引用质量）**：AI 答案中引用来源的权威性、准确性和相关性。

## E

**E-E-A-T**：Experience、Expertise、Authoritativeness、Trustworthiness。Google 搜索质量评估框架，在 GEO 语境下用于评估内容可信度。

**Evidence Level（证据等级）**：本知识库使用的四级证据标注体系（A/B/C/D），详见 `sources/source-evidence-levels.md`。

## G

**GEO（Generative Engine Optimization）**：生成式引擎优化。面向 AI 生成答案场景的内容可见度优化方法论。核心目标是让目标内容更频繁、更准确、更正向地出现在 AI 答案中。

## L

**llms.txt**：面向 LLM 读取网站内容的提议标准。非主流平台强制标准，属于实验性技术方案。

## P

**Position Score（位置得分）**：品牌在 AI 答案中出现位置的量化指标。首位提及、正文推荐、引用来源等位置的权重不同。

## R

**RAG（Retrieval-Augmented Generation）**：检索增强生成。AI 系统结合外部检索结果生成答案的技术架构。理解 RAG 是理解 AI 引用行为的基础。

## S

**SEO（Search Engine Optimization）**：搜索引擎优化。传统搜索场景下的网站和内容优化。在 GEO 语境下，SEO 是基础能力但不等同于 GEO。

**SoC（Share of Citations）**：引用份额。品牌官方来源在 AI 答案引用中占总引用的比例。

**SoR（Share of Recommendations）**：推荐份额。品牌在 AI 答案推荐列表中出现的频率。

**SOV（Share of Voice）**：声量份额。品牌在一组目标查询的 AI 答案中被提及的次数占总提及的比例。

**Source Card**：本知识库中对外部来源的标准化描述卡片，包含标题、类型、证据等级、摘要、关键观点和局限性等字段。

## V

**Volatility（波动性）**：AI 平台答案结果的不稳定程度。同一问题在不同时间可能产生不同答案，影响 GEO 效果的可复现性。

**Volatility Index（波动指数）**：量化答案波动程度的指标。通过多次采样计算同一查询返回不同答案的比率，详见 `kb/03-diagnosis/sampling-protocol.md`。

## Y

**YMYL（Your Money or Your Life）**：涉及用户健康、财务、安全等重大决策的内容类别。此类内容在 AI 答案中受更严格的质量把控，需要更高的证据等级支撑。

## 四

**四层证据原则**：本知识库对平台相关信息的分层标注方式——官方确认 → 公开报道 → 可复现实测 → 待验证假设。越上层的信息越可靠，策略建议应优先基于上层证据。

## 内

**内容集群（Content Cluster）**：围绕一个核心主题（Pillar Page）和多个子主题页面构建的内容矩阵。通过覆盖查询空间中的多个意图角度，提升内容被 AI 检索到的概率。

## 事

**事实密度（Fact Density）**：内容中可验证事实点的密度。GEO 原始论文表明，高事实密度的内容在 AI 答案中被优先引用的概率更高。

## 查

**查询改写（Query Rewriting）**：AI 系统在检索前对用户原始查询进行的重组和扩展。理解查询改写有助于设计更匹配 AI 检索逻辑的内容。

## 站

**站内 RAG**：AI 产品仅从自身平台生态内容（如小红书笔记、知乎回答、微博帖文）中检索和生成答案的模式，区别于全网搜索 RAG。品牌需在对应平台内建设内容才可见。

## 竞

**竞品分析（Competitive Analysis）**：在 GEO 语境下，通过对比品牌与竞品在 AI 答案中的 SOV/SoR/SoC 表现，发现差距并指导策略优先级。
