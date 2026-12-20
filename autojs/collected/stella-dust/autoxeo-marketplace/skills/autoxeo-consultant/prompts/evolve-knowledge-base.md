---
title: "知识库自进化流程"
slug: "evolve-knowledge-base"
category: "prompts"
status: "active"
---

# 知识库自进化流程

本文件定义 `autoxeo-consultant` 知识库的自进化机制。当用户要求更新知识库时，按此流程执行。

## 一、触发条件

当用户提出以下请求时，进入自进化模式：

- "更新这个知识库"
- "检索最新 GEO 资料"
- "补充某个平台的最新变化"
- "检查豆包/千问/Kimi/小红书问一问最近有什么变化"
- "把新的研究论文整理进知识库"
- "根据最新资料修订平台文档"
- 用户直接提供新的外部资料并要求整合

## 二、完整流程

### 第 1 步：明确更新范围

确认以下信息：

- **更新目标**：哪个知识文档或哪个平台？
- **更新类型**：新增来源 / 修订结论 / 补充平台变化 / 全面复查？
- **优先级**：紧急（平台产品重大变化）/ 常规（定期复查）/ 探索性（用户好奇心驱动）？

### 第 2 步：检索阶段

使用联网检索能力查找以下类型的信息：

| 检索目标 | 检索方法 | 优先级 |
|---|---|---|
| 平台官方文档 | 搜索平台帮助中心、开发者文档 | 高 |
| 产品公告与更新日志 | 搜索平台官方公告、版本更新 | 高 |
| 学术论文 | 搜索 GEO、AI search、answer engine optimization 相关论文 | 中 |
| 搜索质量指南 | 检查 Google/Bing 质量指南是否更新 | 中 |
| 行业报告 | 搜索 AI 搜索市场报告、内容生态报告 | 中 |
| 媒体报道 | 搜索平台产品变化的深度报道 | 低 |
| 可复现实测 | 如有条件，执行实际测试 | 视情况 |

### 第 3 步：来源筛选

对检索到的信息进行筛选：

**纳入标准**：
- 有明确作者、发布机构、发布时间或 URL。
- 能归入 `source-taxonomy.md` 中的某个 source_type。
- 与知识库现有内容有关联（支撑、修正、补充或推翻）。

**排除标准**：
- 匿名来源、无法验证的截图（除非标注为 D 级假设）。
- 带有明确商业推广目的且未披露利益关系的内容。
- 伪造评价、诱导 AI 的危险建议。
- 与已有 A/B 级来源矛盾但未提供更强证据的内容。

### 第 4 步：创建或更新 Source Card

对通过筛选的来源，按 source card 格式创建文件：

```yaml
---
title: "来源标题"
source_type: "paper | official_doc | standard | search_quality_guide | industry_report | media_article | test_observation | community_discussion"
url: "来源 URL"
author: "作者/机构"
publish_date: "YYYY-MM-DD"
access_date: "YYYY-MM-DD"
platforms: ["doubao", "qwen", "general"]
related_topics: ["GEO", "引用来源", "结构化数据"]
evidence_level: "A | B | C | D"
stability: "stable | medium | volatile"
use_for: ["foundation", "platform", "diagnosis", "strategy", "execution", "measurement"]
summary: "100-300字摘要"
key_points:
  - "关键观点1"
  - "关键观点2"
  - "关键观点3"
limitations:
  - "该来源的局限性"
local_kb_refs:
  - "kb/01-foundations/answer-generation-chain.md"
---

# 来源卡正文

## 该来源解决什么问题

## 可沉淀到本地知识库的结论

## 不应过度推断的内容

## 后续复查建议
```

### 第 5 步：更新本地知识文档

根据新来源的内容，决定对本地知识文档的处理：

| 情况 | 处理方式 |
|---|---|
| 新来源支撑现有结论 | 在知识文档 `source_refs` 中追加引用 |
| 新来源修正现有结论 | 修改知识文档正文，标注证据等级变化 |
| 新来源填补空白 | 新增知识文档段落或创建新文档 |
| 新来源推翻现有结论 | 修改知识文档，将旧结论标注为"已被更新" |

### 第 6 步：更新索引

- 在 `sources/source-registry.md` 中登记新来源。
- 如有新增知识文档，在 `kb/00-index/manifest.md` 的目录地图中补充。
- 如有意图路由变化，更新 `kb/00-index/intent-routing.md`。

### 第 7 步：记录变更

- 在 `CHANGELOG.md`（Skill 根目录）中追加本次更新的版本号、内容、来源和日期。
- 如果发现了重要的平台实测现象，在 `kb/10-observations/` 中创建观察记录。
- 在 `sources/source-registry.md` 中登记新 source card 的编号和路径。

## 三、定期复查节奏

| 知识类型 | 建议复查频率 | 重点关注 |
|---|---|---|
| 平台产品能力 | 每 1-3 个月 | 联网搜索、引用展示、新功能上线 |
| 行业报告与数据 | 每 3-6 个月 | 市场格局、用户行为变化 |
| 基础理论与方法论 | 每 6-12 个月 | 新论文、新框架、方法论修正 |
| 标准与规范 | 每 6-12 个月 | Schema.org 更新、llms.txt 进展 |

## 四、质量保障

每次自进化更新后，执行以下检查：

1. **来源可追溯**：新增结论是否都有对应 source card？
2. **证据等级正确**：是否按 `source-evidence-levels.md` 正确标注？
3. **不过度推断**：是否把 C/D 级来源的观察写成了确定性规则？
4. **平台差异尊重**：是否把海外平台经验直接套用到中文平台？
5. **合规边界**：是否包含任何违反 `kb/09-governance/compliance-boundaries.md` 的建议？
6. **无黑帽建议**：是否包含伪造评价、刷量、批量垃圾内容等建议？

## 五、输出格式

自进化完成后，向用户汇报：

```
## 知识库更新报告

### 更新范围
[本次更新涉及的平台/主题]

### 新增来源
- [来源标题]（证据等级：X，存放路径：Y）

### 知识文档变更
- [文档路径]：[变更说明]

### 待验证假设
- [假设内容]：[验证方案]

### 下次建议复查时间
[日期]
```
