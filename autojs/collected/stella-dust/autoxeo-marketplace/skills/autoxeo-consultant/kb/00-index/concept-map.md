---
title: "概念地图"
slug: "concept-map"
category: "index"
related_topics: ["概念关系", "知识结构", "学习路径"]
platforms: []
evidence_level: "A"
stability: "stable"
source_refs: []
status: "active"
---

# 概念地图

本文件展示 `autoxeo-consultant` 知识库中核心概念的关系，帮助理解知识之间的依赖和关联。

## 核心概念关系

```
用户查询
  ↓
AI 平台接收查询
  ↓
┌─────────────────────────┐
│ 答案生成链路              │ → kb/01-foundations/answer-generation-chain.md
│ ┌─────────┐             │
│ │ 意图理解 │             │
│ └────┬────┘             │
│      ↓                  │
│ ┌─────────┐             │
│ │ 检索阶段 │ ← RAG 机制  │
│ └────┬────┘             │
│      ↓                  │
│ ┌─────────┐             │
│ │ 排序筛选 │ ← 来源质量  │
│ └────┬────┘             │
│      ↓                  │
│ ┌─────────┐             │
│ │ 答案生成 │ ← 品牌实体  │
│ └────┬────┘             │
│      ↓                  │
│ ┌─────────┐             │
│ │ 引用展示 │ ← 引用模型  │
│ └─────────┘             │
└─────────────────────────┘
  ↓
用户看到 AI 答案（含/不含品牌信息）
```

## GEO 优化的切入点

```
GEO 优化切入点
├── 被发现（Discoverable）
│   ├── 官网技术可发现性     → kb/05-execution/schema-sitemap-robots.md
│   ├── 结构化数据           → kb/05-execution/schema-sitemap-robots.md
│   └── llms.txt / AI 爬虫  → kb/04-strategy/llms-txt-and-ai-crawler-notes.md
│
├── 被检索（Retrieved）
│   ├── 内容与查询的匹配度   → kb/04-strategy/content-cluster-strategy.md
│   ├── 来源权威性           → kb/01-foundations/citation-and-source-model.md
│   └── 站外来源建设         → kb/04-strategy/third-party-source-strategy.md
│
├── 被引用（Cited）
│   ├── 引用来源模型         → kb/01-foundations/citation-and-source-model.md
│   ├── 引用友好内容写作     → kb/05-execution/
│   └── 第三方权威背书       → kb/04-strategy/media-and-pr-strategy.md
│
├── 被准确描述（Accurate）
│   ├── 品牌实体一致性       → kb/01-foundations/brand-entity-model.md
│   ├── 幻觉风险控制         → kb/03-diagnosis/hallucination-risk-audit.md
│   └── 事实密集内容         → kb/04-strategy/official-website-strategy.md
│
└── 被正向评价（Positive）
    ├── 社媒与社区信号       → kb/04-strategy/social-platform-strategy.md
    ├── UGC 与口碑管理       → kb/04-strategy/community-and-ugc-strategy.md
    └── 媒体与公关           → kb/04-strategy/media-and-pr-strategy.md
```

## 诊断 → 策略 → 执行 → 度量 闭环

```
诊断（kb/03-diagnosis/）
  │ 发现问题：品牌不可见/引用异常/实体不一致/竞品领先
  ↓
策略（kb/04-strategy/）
  │ 制定方案：官网/站外/社媒/内容集群/行业打法
  ↓
执行（kb/05-execution/）
  │ 落地实施：页面模板/结构化数据/写作规范/发布清单
  ↓
度量（kb/06-measurement/）
  │ 效果评估：SOV/SoR/SoC/Position Score/Volatility
  ↓
复诊（kb/03-diagnosis/）
  │ 周期复查：问题集重测、采样对比、竞品变化
  ↓
... 持续优化循环
```

## 平台差异维度

```
平台差异（kb/02-platforms/）
├── 搜索模式：全网搜索 / 站内搜索 / 深度研究
├── 引用展示：显式引用链接 / 隐式参考 / 无引用
├── 内容源偏好：全网 / 生态内 / 混合
├── 答案形式：文本 / 列表 / 卡片 / 语音
├── 用户场景：通用问答 / 生活决策 / 专业研究
└── 联网能力：实时联网 / 知识截止 / 混合
```
