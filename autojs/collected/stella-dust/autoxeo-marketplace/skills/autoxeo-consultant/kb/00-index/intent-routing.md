---
title: "意图路由"
slug: "intent-routing"
category: "index"
related_topics: ["意图识别", "文档映射", "问题分类"]
platforms: []
evidence_level: "A"
stability: "stable"
source_refs: []
status: "active"
---

# 意图路由

本文件负责把用户问题映射到知识文档。`SKILL.md` 不维护详细文档清单，只维护"先读路由层"的原则。

## 意图分类表

| 意图代码 | 意图名称 | 典型问题 | 先读文档 | 再读文档 |
|---|---|---|---|---|
| `concept` | 概念解释 | GEO 是什么？和 SEO/AEO 有什么区别？ | `01-foundations/geo-aeo-seo-foundations.md` | `01-foundations/answer-generation-chain.md` |
| `mechanism` | 机制解释 | AI 为什么会引用某些来源？ | `01-foundations/answer-generation-chain.md` | `01-foundations/citation-and-source-model.md` |
| `platform` | 平台策略 | 豆包/千问/元宝怎么做 GEO？ | `02-platforms/platform-comparison-matrix.md` | 对应平台文档 |
| `diagnosis` | 可见度诊断 | 为什么品牌没有被 AI 推荐？ | `03-diagnosis/brand-visibility-audit.md` | `03-diagnosis/citation-source-audit.md` |
| `query_design` | 问题集设计 | 如何生成 GEO 测试问题？ | `03-diagnosis/query-set-design.md` | `03-diagnosis/sampling-protocol.md` |
| `source` | 来源策略 | 如何让 AI 引用官网或权威来源？ | `04-strategy/third-party-source-strategy.md` | `01-foundations/citation-and-source-model.md` |
| `website` | 官网策略 | 官网应该怎么设计才利于 GEO？ | `04-strategy/official-website-strategy.md` | `05-execution/page-template-service.md` |
| `content` | 内容策略 | 应该发什么内容、怎么组织内容集群？ | `04-strategy/content-cluster-strategy.md` | `05-execution/publishing-checklist.md` |
| `social` | 社媒 AI | 小红书问一问、微博 bot 怎么做？ | `04-strategy/social-platform-strategy.md` | 对应平台文档 |
| `measurement` | 指标评测 | SOV/SoR/SoC 怎么算？ | `06-measurement/metric-definitions.md` | `06-measurement/experiment-design.md` |
| `report` | 报告生成 | 出一份 GEO 审计报告/优化方案 | `08-templates/` 对应模板 | 相关诊断/策略/指标文档 |
| `compliance` | 合规边界 | 能不能刷评价、造引用、批量发帖？ | `09-governance/compliance-boundaries.md` | `09-governance/anti-spam-and-manipulation-policy.md` |
| `entity` | 品牌实体 | AI 对品牌描述不准确/不一致怎么办？ | `01-foundations/brand-entity-model.md` | `03-diagnosis/brand-entity-audit.md` |
| `evolve` | 知识更新 | 帮我更新知识库/检索最新 GEO 资料 | `prompts/evolve-knowledge-base.md` | `sources/source-registry.md` |
| `competitor` | 竞品分析 | 竞品在 AI 搜索中表现如何？差距在哪？ | `03-diagnosis/competitive-analysis.md` | `06-measurement/metric-definitions.md` |

## 多意图处理

用户问题通常同时包含多个意图。例如：

> 我们官网在豆包里搜不到，怎么优化？

应识别为：

- `platform`：豆包
- `diagnosis`：搜不到
- `website`：官网优化
- `measurement`：后续监测

建议加载：

1. `02-platforms/doubao.md`
2. `03-diagnosis/brand-visibility-audit.md`
3. `04-strategy/official-website-strategy.md`
4. `06-measurement/metric-definitions.md`

## 默认回答深度

| 意图类型 | 回答深度 |
|---|---|
| 概念 | 给定义、边界、例子、常见误区 |
| 策略 | 给优先级、动作清单、验证方式 |
| 执行 | 给模板、结构、清单 |
| 平台 | 给确认事实、实测假设、推荐动作 |
| 报告 | 直接按模板生成交付物 |
| 诊断 | 给现象、可能原因、检测方法、修复动作 |

## 无法匹配时的处理

如果用户问题无法明确匹配到上表中的意图：

1. 尝试拆解为多个子意图后重新匹配。
2. 如果仍无法匹配，先加载 `01-foundations/geo-aeo-seo-foundations.md` 建立基础上下文。
3. 向用户澄清具体需求后再加载对应文档。
