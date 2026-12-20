---
title: "GEO: Generative Engine Optimization"
source_type: "paper"
url: "https://arxiv.org/abs/2311.09735"
author: "Pranjal Aggarwal, Vishvak Murahari, Tanmay Rajpurohit, Ashwin Kalyan, Karthik Narasimhan, Ameet Deshpande"
publish_date: "2023-11-16"
access_date: "2026-04-28"
platforms: ["general"]
related_topics: ["GEO", "生成式引擎优化", "AI搜索可见度", "内容优化", "黑盒优化"]
evidence_level: "A"
stability: "stable"
use_for: ["foundation", "strategy", "measurement"]
summary: "该论文首次提出 Generative Engine Optimization（GEO）概念，将面向生成式搜索引擎的内容可见度优化从传统 SEO 中独立出来。论文构建了 GEO-bench 基准，评估了多种内容优化策略（如添加引用、统计数据、权威声明、流畅改写等）对 AI 生成答案中内容可见度的影响。研究发现不同优化策略在不同查询领域和不同生成式引擎上的效果差异显著。"
key_points:
  - "GEO 是面向生成式引擎的内容优化方法论，与传统 SEO 的核心差异在于优化目标从搜索结果排名转向 AI 生成答案中的内容可见度"
  - "在内容中添加引用和统计数据是跨领域最稳定有效的优化策略"
  - "不同查询领域对优化策略的响应差异很大，没有单一的万能优化方法"
  - "该论文提出了基于印象指标的可见度度量框架，为 GEO 效果评估提供了基准方法"
limitations:
  - "实验基于英文内容和英文生成式引擎（BingChat/Perplexity），未验证中文 AI 平台的适用性"
  - "实验环境为受控条件，真实商业环境中的效果可能不同"
  - "论文发表于 2023 年，生成式引擎的架构和行为可能已有变化"
local_kb_refs:
  - "kb/01-foundations/geo-aeo-seo-foundations.md"
  - "kb/01-foundations/answer-generation-chain.md"
  - "kb/06-measurement/metric-definitions.md"
---

# GEO: Generative Engine Optimization

## 该来源解决什么问题

定义了 GEO 作为独立学科的范畴和基础方法论，回答了"什么是 GEO、它和 SEO 有什么区别、哪些内容优化策略在生成式搜索中有效"这三个核心问题。

## 可沉淀到本地知识库的结论

1. **GEO 定义**：面向生成式引擎优化内容可见度的系统方法论。可直接用于 `geo-aeo-seo-foundations.md` 中 GEO 概念定义。

2. **核心优化策略**：引用添加（Cite Sources）、统计数据（Statistics Addition）、权威声明（Authoritative Tone）、流畅改写（Fluency Optimization）等策略在实验中表现显著。可用于 `content-cluster-strategy.md` 的内容写作建议。

3. **可见度度量**：基于位置加权的印象指标（position-adjusted word-level metrics），可用于 `metric-definitions.md` 中 GEO 指标定义的理论基础。

4. **领域差异**：不同查询领域对优化策略敏感度不同。可用于 `query-set-design.md` 中问题集领域覆盖设计。

## 不应过度推断的内容

- 论文结论基于英文实验，**不能直接断言中文 AI 平台有相同表现**。
- 论文中的优化策略效果数据来自受控实验，不代表真实商业环境中的效果量级。
- 论文未覆盖品牌实体、站外来源、社媒信号等维度，这些需要从其他来源补充。

## 后续复查建议

- 关注该论文的后续版本或引用论文。
- 关注是否有针对中文生成式引擎的类似实验研究。
- 论文基础方法论相对稳定，复查频率 6-12 个月即可。
