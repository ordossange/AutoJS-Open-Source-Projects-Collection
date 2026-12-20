---
title: "知识更新政策"
slug: "knowledge-update-policy"
category: "governance"
related_topics: ["知识管理", "自进化", "更新机制"]
platforms: []
evidence_level: "A"
stability: "stable"
source_refs: []
status: "active"
---

# 知识更新政策

## 这篇文档解决什么问题

定义知识库内容的更新规则、质量保障和生命周期管理，确保知识库持续可靠。

## 核心原则

1. **来源可追溯**：每个核心结论都能追溯到 `sources/` 中的 source card，或明确标注为"方法论假设"。
2. **证据分层**：使用 A/B/C/D 四级证据标注，不同等级有不同的使用规则。
3. **时效性标注**：通过 `stability` 字段标注信息的时效性，指导复查频率。
4. **变更集中记录**：单篇文档不写更新记录，统一在 `CHANGELOG.md` 中管理。

## 更新触发

| 触发类型 | 说明 | 责任方 |
|---|---|---|
| 用户驱动 | 用户要求更新知识库 | Skill 通过自进化流程处理 |
| 事件驱动 | 平台重大变化、新论文、标准更新 | 维护者或 Skill 发现后处理 |
| 定期复查 | 按 stability 字段建议频率复查 | 维护者定期触发 |
| 矛盾发现 | 新证据与现有结论矛盾 | 发现后立即处理 |

## 更新流程

1. 判断更新范围和影响面。
2. 检索或获取新来源。
3. 按 `sources/source-evidence-levels.md` 评定证据等级。
4. 创建或更新 source card。
5. 修改知识文档（标注变更原因和新证据等级）。
6. 更新索引文件（如需要）。
7. 在 `CHANGELOG.md` 中记录变更。

## 质量门禁

任何知识文档更新必须通过以下检查：

- 新增结论是否有 source card 支撑或标注为方法论假设？
- 证据等级是否正确标注？
- 是否存在将 C/D 级观察写成确定性规则的情况？
- 是否存在将海外平台经验直接套用到中文平台的情况？
- 是否包含违反合规边界的建议？

## 文档状态管理

| status | 说明 |
|---|---|
| `draft` | 初稿，内容待完善 |
| `active` | 已审核，可正常使用 |
| `needs_review` | 需要复查，可能因来源更新或平台变化而过时 |

## 与其他文档的关系

- 自进化执行流程：`prompts/evolve-knowledge-base.md`
- 来源更新政策：`sources/source-update-policy.md`
- 证据等级定义：`sources/source-evidence-levels.md`
- 合规边界：`kb/09-governance/compliance-boundaries.md`
