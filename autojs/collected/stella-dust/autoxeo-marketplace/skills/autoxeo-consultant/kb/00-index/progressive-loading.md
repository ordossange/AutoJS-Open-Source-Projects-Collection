---
title: "渐进式加载策略"
slug: "progressive-loading"
category: "index"
related_topics: ["文档加载", "上下文管理", "知识路由"]
platforms: []
evidence_level: "A"
stability: "stable"
source_refs: []
status: "active"
---

# 渐进式加载策略

本知识库不要求一次读完整个目录。正确方式是按问题需求逐层加载，控制每次回答读取的文档数量。

## 一、最小加载集

对于任何问题，最小加载集是：

1. `manifest.md`（知识库总索引）
2. `intent-routing.md`（意图路由）

如果用户提到平台，追加：

3. `platform-routing.md`
4. 对应平台文档（1 篇）

如果用户要求输出交付物，追加：

5. 对应模板文档（1 篇）

## 二、加载预算

| 问题类型 | 文档数量上限 | 说明 |
|---|---|---|
| 普通问答 | 2-3 篇 | 概念解释、机制说明 |
| 诊断/策略 | 3-5 篇 | 需要交叉引用多个主题 |
| 完整报告 | 5-8 篇 | 优先读模板和直接相关专题，不读全库 |
| 知识更新 | 视需求 | 仅加载待更新的目标文档和来源文件 |

## 三、文档优先级

优先级从高到低：

1. 用户明确点名的文档或平台。
2. 意图路由推荐的"先读文档"。
3. 意图路由推荐的"再读文档"。
4. 平台路由推荐的联动策略文档。
5. 模板文档。
6. 治理文档（证据等级、合规、平台波动）。
7. 实测观察文档。

## 四、回答时的知识声明

当平台信息可能已变化、证据等级低于 B 级、或结论来自单次实测时，回答应主动声明：

- 当前依据的知识类型（官方确认 / 公开资料 / 实测观察 / 方法论假设）。
- 哪些是确认事实。
- 哪些是可观察现象。
- 哪些是待测试假设。
- 如何验证。

## 五、典型加载示例

### 示例一：用户问"GEO 和 SEO 有什么区别？"

意图：`concept`

加载：
- `01-foundations/geo-aeo-seo-foundations.md`
- `01-foundations/answer-generation-chain.md`

### 示例二：用户问"我们官网在豆包里搜不到，怎么优化？"

意图：`platform` + `diagnosis` + `website`

加载：
- `02-platforms/doubao.md`
- `03-diagnosis/brand-visibility-audit.md`
- `04-strategy/official-website-strategy.md`
- `06-measurement/metric-definitions.md`

### 示例三：用户问"生成一份小红书问一问优化方案"

意图：`platform` + `social` + `report`

加载：
- `02-platforms/xiaohongshu-wenyiwen.md`
- `04-strategy/social-platform-strategy.md`
- `04-strategy/community-and-ugc-strategy.md`
- `08-templates/` 对应模板

### 示例四：用户问"帮我更新豆包平台的最新变化"

意图：`evolve`

加载：
- `prompts/evolve-knowledge-base.md`
- `sources/source-registry.md`
- `02-platforms/doubao.md`（当前版本，用于比对更新）
