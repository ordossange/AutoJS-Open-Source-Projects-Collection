---
title: "校验清单"
slug: "validation-checklist"
category: "tools"
status: "active"
---

# 校验清单

在创建或更新知识文档、source card 时使用此清单进行质量校验。

## 一、知识文档校验

### Frontmatter 完整性

- [ ] 包含 `title`、`slug`、`category` 字段
- [ ] 包含 `related_topics` 字段（至少 1 个主题）
- [ ] 包含 `platforms` 字段（即使为空数组）
- [ ] 包含 `evidence_level` 字段（A/B/C/D/mixed）
- [ ] 包含 `stability` 字段（stable/medium/volatile）
- [ ] 包含 `source_refs` 字段（即使为空数组）
- [ ] 包含 `status` 字段（draft/active/needs_review）

### 内容质量

- [ ] 核心结论有 source card 支撑或标注为"方法论假设"
- [ ] 不存在将 C/D 级证据写成确定性规则的情况
- [ ] 不存在未经验证的"平台算法规则""官方偏好""排名机制"断言
- [ ] 不存在将海外平台经验直接套用到中文平台的内容
- [ ] 不存在黑帽、刷量、伪造评价、操纵平台的建议
- [ ] 文档末尾无更新记录（应统一记入 CHANGELOG.md）

### 结构规范

- [ ] 包含"这篇文档解决什么问题"段落
- [ ] 包含"核心结论"段落
- [ ] 如有平台差异，已标注适用平台
- [ ] 如有操作步骤，步骤可执行
- [ ] 如有常见误区，描述具体

## 二、Source Card 校验

### Frontmatter 完整性

- [ ] 包含 `title`、`source_type`、`evidence_level`、`stability` 字段
- [ ] 包含 `url` 和 `access_date`（如有在线来源）
- [ ] 包含 `summary`（100-300 字）
- [ ] 包含 `key_points`（至少 2 个）
- [ ] 包含 `limitations`（至少 1 个）
- [ ] 包含 `local_kb_refs`（至少 1 个关联知识文档）

### 内容质量

- [ ] "可沉淀到本地知识库的结论"段落内容具体
- [ ] "不应过度推断的内容"段落标注了来源局限
- [ ] 证据等级评定合理
- [ ] 已登记到 `sources/source-registry.md`

## 三、观察记录校验

- [ ] 包含平台、日期、测试问题
- [ ] 包含测试次数
- [ ] 观察现象描述具体
- [ ] 初步推测明确标注为推测
- [ ] 包含后续验证方案
- [ ] `evidence_level` 默认为 D

## 四、自进化更新校验

在每次知识库自进化更新后执行：

- [ ] 所有新增来源已创建 source card
- [ ] source-registry.md 已更新
- [ ] 受影响的知识文档已同步修改
- [ ] 证据等级标注正确
- [ ] CHANGELOG.md 已记录本次变更
- [ ] 无合规边界违反
