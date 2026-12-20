---
title: "知识库总索引"
slug: "manifest"
category: "index"
related_topics: ["知识库结构", "文档加载", "路由"]
platforms: []
evidence_level: "A"
stability: "stable"
source_refs: []
status: "active"
---

# 知识库总索引

本文件用于帮助 `autoxeo-consultant` 快速理解知识库结构。回答用户问题时，不应一次性加载全部知识，而应根据意图、平台和交付类型渐进式加载。

## 目录地图

| 目录 | 作用 | 何时加载 |
|---|---|---|
| `kb/00-index/` | 索引、路由、术语、加载策略 | 每次回答前优先加载 |
| `kb/01-foundations/` | GEO/AEO/SEO、答案生成链路、引用模型、品牌实体 | 用户问概念、原理、方法论 |
| `kb/02-platforms/` | 中文 AI 平台差异化手册 | 用户提到具体平台或需要平台对比 |
| `kb/03-diagnosis/` | 问题集、采样、竞品对比、可见度/引用/幻觉诊断 | 用户问"为什么没有被推荐/引用/提及" |
| `kb/04-strategy/` | 官网、站外来源、社媒、公关、UGC、内容集群策略 | 用户问"怎么做""怎么优化" |
| `kb/05-execution/` | 页面模板、写作规范、结构化数据、发布清单 | 用户要求具体落地执行 |
| `kb/06-measurement/` | 指标定义、实验设计、仪表盘、报告模板 | 用户问指标、监测、评估 |
| `kb/07-cases/` | 行业案例与行业打法 | 用户给出行业或客户类型 |
| `kb/08-templates/` | 审计报告、策略报告、内容 brief、月报等交付模板 | 用户要求输出交付物 |
| `kb/09-governance/` | 证据等级、合规边界、平台波动、知识更新政策 | 涉及风险、不确定性、合规问题 |
| `kb/10-observations/` | 平台实测记录、采样结果、答案变化观察 | 需要基于实测判断或复盘 |

## 核心任务类型

| 任务类型 | 说明 | 关联目录 |
|---|---|---|
| 解释 | 说明 GEO/AEO/SEO、AI 搜索机制、引用模型、品牌实体 | `01-foundations/` |
| 诊断 | 判断品牌为什么不可见、为什么未被推荐、引用源异常 | `03-diagnosis/` |
| 策略 | 制定官网、站外、社媒、行业、平台策略 | `04-strategy/` |
| 执行 | 生成页面结构、内容 brief、FAQ、案例、对比页 | `05-execution/` |
| 评测 | 设计问题集、采样协议、指标和看板 | `06-measurement/` |
| 交付 | 输出咨询报告、月报、竞品分析、路线图 | `08-templates/` |
| 治理 | 处理合规、证据等级、平台不确定性 | `09-governance/` |

## 默认加载顺序

1. `manifest.md`（本文件）
2. `intent-routing.md`
3. 如涉及平台：`platform-routing.md` + 对应平台文档
4. 对应专题文档（2-5 篇）
5. 如需交付物：对应模板文档
6. 如涉及不确定性：治理或实测观察文档

## 外部来源底座

知识库的所有结论都应能追溯到 `sources/` 目录中的 source card。来源管理的入口文件：

- `sources/source-registry.md`：已登记的全部来源索引
- `sources/source-taxonomy.md`：来源分类体系
- `sources/source-evidence-levels.md`：证据等级定义与使用规则

## 自进化入口

当用户要求更新知识库时，参见 `prompts/evolve-knowledge-base.md`。
