---
title: "基础理论文档写作指导"
slug: "write-foundation-doc"
category: "prompts"
status: "active"
---

# 基础理论文档写作指导

本文件指导 `kb/01-foundations/` 目录下基础理论文档的写作。

## 一、定位

基础理论文档承载 GEO/AEO/SEO 核心概念、AI 答案生成机制、引用模型、品牌实体模型等方法论基础。它们是其他所有层级（平台、诊断、策略、执行、度量）的理论依据。

## 二、读者画像

- 做品牌增长、官网优化、内容营销、AI 搜索可见度监测的从业者。
- 做 GEO 产品设计和企业咨询的人。
- 可能是第一次接触 GEO 概念，也可能是有 SEO 经验但需要理解 GEO 差异。

## 三、Frontmatter 规范

严格遵循 `tools/kb-doc.schema.json`：

```yaml
---
title: "文档标题"
slug: "english-slug"
category: "foundations"
related_topics: ["主题1", "主题2"]
platforms: ["general"]
evidence_level: "A | B | mixed"
stability: "stable"
source_refs:
  - "sources/papers/source-cards/xxx.md"
  - "sources/official-docs/source-cards/yyy.md"
status: "active"
---
```

**要求**：
- `category` 固定为 `"foundations"`。
- `evidence_level` 基础理论文档应为 A、B 或 mixed。不允许纯 D 级。
- `stability` 基础理论文档通常为 `"stable"`。
- `source_refs` 必须填写，每个核心结论至少对应一个 source card。如无 source card，先创建。
- `platforms` 如果是通用理论，填 `["general"]`。

## 四、正文结构

```markdown
# 标题

## 这篇文档解决什么问题

[一段话说明这篇文档回答什么问题、为什么读者需要它。]

## 核心结论

[3-7 条结论，每条用粗体开头句 + 展开说明。每条结论标注证据来源。]

## 方法论框架

[核心模型、流程、分类体系。用表格或分步骤说明。]

## 适用场景

[什么时候用这篇文档、什么场景下应该引用它。]

## 操作步骤

[如果有可执行的操作，列出步骤。如果是纯理论文档，可以改为"如何应用到 GEO 实践"。]

## 常见误区

[3-5 个常见错误理解或错误做法。每个用"误区 → 正解"格式。]

## 与其他文档的关系

[列出本文档的上游依赖和下游关联文档。]

## 证据与来源

[列出支撑本文档的 source card，标注证据等级。格式：]
- [来源标题]（证据等级：X） → `source card 路径`
```

## 五、写作原则

1. **中文优先**。术语可保留英文缩写（GEO、AEO、SEO、RAG、E-E-A-T 等）。
2. **不写更新记录**，更新统一记入 `CHANGELOG.md`。
3. **有咨询方法论深度**，不能只做概念解释。要有框架、有步骤、有判断标准。
4. **证据分层**。涉及平台机制时，区分：官方确认（A 级）、公开资料（B 级）、实测观察（C 级）、方法论假设（标注）。
5. **不虚构平台私有算法**，不承诺保证推荐、保证排名、保证引用。
6. **不把海外经验直接套用到中文平台**。可以引用 Google/Bing 的方法论，但必须说明中文平台的差异或不确定性。
7. **结论可追溯**。每个核心结论在"证据与来源"段落中对应至少一个 source card。如果结论来自方法论推理而非外部来源，标注为"方法论假设"。

## 六、质量校验

写完后，按 `tools/validation-checklist.md` 中"知识文档校验"部分逐项检查：

- [ ] Frontmatter 完整且符合 schema
- [ ] 核心结论有 source card 支撑或标注为方法论假设
- [ ] 不存在将 C/D 级证据写成确定性规则
- [ ] 不存在未经验证的平台算法断言
- [ ] 不存在黑帽建议
- [ ] 文档末尾无更新记录
