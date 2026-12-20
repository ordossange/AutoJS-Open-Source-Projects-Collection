---
title: "Introduction to Information Retrieval"
source_type: "paper"
url: "https://nlp.stanford.edu/IR-book/information-retrieval-book.html"
author: "Christopher D. Manning, Prabhakar Raghavan, Hinrich Schütze"
publish_date: "2008-07-07"
access_date: "2026-04-28"
platforms: ["general"]
related_topics: ["信息检索", "索引", "排序", "查询意图", "相关性", "评测"]
evidence_level: "A"
stability: "stable"
use_for: ["foundation", "measurement"]
summary: "信息检索领域的经典教科书，涵盖文本索引、布尔检索、向量空间模型、概率检索、评测指标（Precision/Recall/F1/MAP/NDCG）、查询处理、Web 检索等核心概念。为理解搜索引擎和 AI 检索系统的底层机制提供了必要的理论基础。"
key_points:
  - "建立检索、索引、排序、相关性等基础概念，是理解 AI 搜索检索阶段的必要知识"
  - "评测指标体系（Precision/Recall/MAP/NDCG）为设计 GEO 效果评估指标提供参考"
  - "查询意图分类（导航型/信息型/事务型）与 GEO 中的用户问题分类有直接对应"
limitations:
  - "成书于 2008 年，不涉及生成式 AI 和 RAG 架构"
  - "以传统搜索引擎为背景，不能直接映射到中文 AI 问答平台"
  - "评测指标基于传统检索场景，需要调整才能用于 GEO 度量"
local_kb_refs:
  - "kb/01-foundations/answer-generation-chain.md"
  - "kb/06-measurement/metric-definitions.md"
  - "kb/03-diagnosis/query-set-design.md"
---

# Introduction to Information Retrieval

## 该来源解决什么问题

提供检索、索引、排序、相关性评估和评测指标的基础理论。在 GEO 语境下用于构建"AI 答案从何而来"的底层认知。

## 可沉淀到本地知识库的结论

1. **查询意图分类**：导航型 / 信息型 / 事务型三分法，可扩展用于 GEO 问题集设计中的意图覆盖维度。可用于 `query-set-design.md`。

2. **评测指标参考**：Precision、Recall、MAP、NDCG 等指标的定义和计算逻辑，可作为 GEO 指标（SOV、SoR、Position Score）设计的参考框架。可用于 `metric-definitions.md`。

3. **相关性判断**：文档与查询的相关性判断标准，可用于理解 AI 检索阶段的来源筛选逻辑。

## 不应过度推断的内容

- 传统 IR 理论中的排序模型（BM25、TF-IDF）**不能直接等同于中文 AI 平台的检索排序**。
- 书中的评测框架面向传统检索结果列表，GEO 面向的是生成式答案中的内容呈现，需要重新定义。

## 后续复查建议

- 经典教科书，不需要频繁复查。
- 关注是否有面向生成式检索的信息检索新教材或综述。
