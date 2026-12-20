---
title: "GEO / AEO / SEO 基础理论"
slug: "geo-aeo-seo-foundations"
category: "foundations"
related_topics: ["GEO", "AEO", "SEO", "生成式引擎优化", "答案引擎优化", "搜索引擎优化", "AI搜索可见度"]
platforms: ["general"]
evidence_level: "mixed"
stability: "stable"
source_refs:
  - "sources/papers/source-cards/geo-original-paper.md"
  - "sources/papers/source-cards/geo-dominate-ai-search.md"
  - "sources/official-docs/source-cards/google-seo-starter-guide.md"
  - "sources/official-docs/source-cards/google-qrg.md"
status: "active"
---

# GEO / AEO / SEO 基础理论

## 这篇文档解决什么问题

GEO、AEO、SEO 三个术语在行业中经常被混用或混淆。本文档厘清三者的定义、边界和关系，建立一个统一的概念框架，使后续所有诊断、策略和执行文档有共同的理论起点。读者在此获得的认知是：GEO 不是 SEO 的翻版，也不是 AEO 的同义词，而是面向 AI 生成答案场景的独立方法论。

## 核心结论

1. **GEO 是面向生成式引擎的内容可见度优化方法论。** GEO（Generative Engine Optimization）的核心目标不是提升传统搜索排名，而是让品牌内容更频繁、更准确、更正向地出现在 AI 生成的答案中。这一概念由 Aggarwal 等人在 2023 年首次系统性提出，并通过 GEO-bench 基准验证了多种优化策略的效果差异。（来源：GEO 原始论文，证据等级 A）

2. **SEO 是 GEO 的基础能力，但不等同于 GEO。** SEO 解决的是"被搜索引擎发现、索引和排名"的问题。Google 官方 SEO 入门指南明确了"发现 → 抓取 → 理解 → 索引 → 展示"的基本流程。在 GEO 语境下，SEO 的技术基础（站点地图、robots.txt、结构化数据、HTTPS）仍然是内容"被 AI 平台发现"的前提条件，但 SEO 的优化终点（搜索结果排名）不是 GEO 的优化终点。（来源：Google SEO Starter Guide，证据等级 A）

3. **AEO 关注答案被选中，GEO 关注答案中的呈现。** AEO（Answer Engine Optimization）强调让内容被选为 AI 答案的来源。GEO 在此基础上进一步关注：品牌在答案中的呈现位置、描述准确性、情感倾向和引用质量。两者有重叠但侧重点不同。（方法论定义）

4. **不存在跨引擎的万能优化方案。** GEO 原始论文和后续研究均表明，不同生成式引擎对相同优化策略的响应差异显著。在一个平台有效的策略可能在另一个平台无效甚至产生负面效果。这意味着 GEO 策略必须针对目标平台调整。（来源：GEO 扩展研究论文，证据等级 A，预印本）

5. **E-E-A-T 是内容可信度的评估参考框架，但不是 AI 平台的算法规则。** Google QRG 定义的 E-E-A-T（经验、专业度、权威性、可信赖性）提供了一套评估内容质量的系统方法。在 GEO 实践中，可以将 E-E-A-T 作为内容质量自检工具，但不应写成"做好 E-E-A-T 就一定被 AI 推荐"。中文 AI 平台可能使用完全不同的质量评估维度。（来源：Google QRG，证据等级 A；中文平台适用性为方法论假设）

6. **GEO 的效果度量需要独立指标体系。** 传统 SEO 用排名和点击率衡量效果，GEO 需要用 SOV（声量份额）、SoR（推荐份额）、SoC（引用份额）、Position Score（位置得分）等指标。这些指标的理论基础来自 GEO 论文中基于位置加权的印象度量框架。（来源：GEO 原始论文，证据等级 A）

## 方法论框架

### 三者关系定位

| 维度 | SEO | AEO | GEO |
|---|---|---|---|
| 优化目标 | 搜索结果排名 | 被选为答案来源 | AI 答案中的品牌呈现 |
| 核心场景 | 传统搜索引擎 | 问答引擎 / 精选摘要 | 生成式 AI 搜索 |
| 成功标准 | 排名提升、CTR | 被引用为答案来源 | SOV、SoR、SoC、描述准确性 |
| 技术基础 | 可抓取性、页面结构 | 内容结构、Schema | RAG 链路理解、多来源优化 |
| 内容要求 | 关键词匹配、内容质量 | 答案友好的内容结构 | 事实密集、来源可追溯、实体一致 |
| 覆盖范围 | 官方网站 | 官方网站 | 官网 + 站外来源 + 社媒 + 媒体 |

### GEO 的五个优化切入点

1. **被发现（Discoverable）**：确保内容可被 AI 平台的爬虫抓取和索引。
2. **被检索（Retrieved）**：确保内容在 RAG 检索阶段被选入候选集。
3. **被引用（Cited）**：确保内容在 AI 答案中被标注为信息来源。
4. **被准确描述（Accurate）**：确保品牌在 AI 答案中的描述与事实一致。
5. **被正向评价（Positive）**：确保 AI 答案对品牌的描述倾向正面或中性。

每个切入点对应不同的策略模块，详见 `kb/00-index/concept-map.md`。

## 适用场景

- 向客户或团队解释 GEO 是什么、与 SEO 的区别。
- 作为 GEO 项目的概念入门文档。
- 作为其他所有 KB 文档的理论依据引用源。
- 判断一个需求属于 SEO 范畴还是 GEO 范畴，从而选择正确的策略方向。

## 如何应用到 GEO 实践

1. **概念对齐**：项目启动时，确保团队对 GEO/AEO/SEO 三者边界有共识。使用上方对比表作为沟通工具。
2. **范围界定**：如果客户需求仅涉及搜索排名，属于 SEO 范畴；如果涉及"AI 搜索推荐我们吗？"，进入 GEO 范畴。
3. **优化路径规划**：根据五个切入点，诊断品牌当前最弱的环节，优先解决该环节的问题。
4. **指标选择**：GEO 项目不应用排名指标衡量效果，应使用 SOV/SoR/SoC/Position Score。
5. **平台差异意识**：始终记住优化策略需要针对目标平台调整，不存在一套通用方案。

## 常见误区

**误区：GEO 就是"AI 版的 SEO"，把 SEO 技巧搬过来就行。**
→ 正解：SEO 优化的是搜索结果页排名，GEO 优化的是生成式答案中的内容呈现。两者的技术机制、度量指标和策略手段都有本质差异。SEO 是 GEO 的前提之一，但不是全部。

**误区：做好 E-E-A-T 就能保证被 AI 推荐。**
→ 正解：E-E-A-T 是 Google 的质量评估框架，可以作为内容质量自检工具，但它不是 AI 平台的排名算法。中文 AI 平台可能使用不同的质量评估维度。

**误区：有一套通用的 GEO 优化方案，适用于所有 AI 平台。**
→ 正解：研究表明不同平台对相同策略的响应差异很大。必须针对目标平台设计和验证策略。

**误区：GEO 只需要优化官方网站。**
→ 正解：AI 答案的来源不仅包括品牌官网，还包括第三方媒体、百科条目、行业目录、社媒讨论等。GEO 需要同时管理官方内容和"earned media"。

## 与其他文档的关系

**上游依赖**：
- 无（本文档是基础理论层的入口）

**下游关联**：
- `kb/01-foundations/answer-generation-chain.md` — AI 答案生成的技术机制
- `kb/01-foundations/citation-and-source-model.md` — 引用行为的模型
- `kb/01-foundations/brand-entity-model.md` — 品牌实体认知模型
- `kb/03-diagnosis/query-set-design.md` — GEO 诊断的问题集设计
- `kb/06-measurement/metric-definitions.md` — GEO 效果度量指标
- `kb/04-strategy/` — 所有策略文档均以本文档的概念框架为基础

## 证据与来源

- GEO: Generative Engine Optimization（证据等级：A）→ `sources/papers/source-cards/geo-original-paper.md`
- Generative Engine Optimization: How to Dominate AI Search（证据等级：A，预印本）→ `sources/papers/source-cards/geo-dominate-ai-search.md`
- Google SEO Starter Guide（证据等级：A）→ `sources/official-docs/source-cards/google-seo-starter-guide.md`
- Google Search Quality Rater Guidelines（证据等级：A）→ `sources/official-docs/source-cards/google-qrg.md`
- AEO 定义和 GEO/AEO 边界界定：方法论假设（基于行业共识和上述论文推理）
