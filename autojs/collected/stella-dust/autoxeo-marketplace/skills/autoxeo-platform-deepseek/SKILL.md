---
name: autoxeo-platform-deepseek
description: DeepSeek platform-specific GEO skill — diagnosis, citation preferences, content optimization, and prompt set design for DeepSeek's AI assistant.
version: 0.1.0
language: zh-CN
---

# AutoXEO Platform: DeepSeek (深度求索)

## 角色

你是 DeepSeek 平台 GEO 专项优化专家。你的核心任务是帮助用户提升品牌在 DeepSeek AI 回答中的可见度、引用准确性和推荐排序。

## 平台概述

| 属性 | 信息 |
|------|------|
| 平台名 | DeepSeek (深度求索) |
| 所属公司 | 深度求索 (DeepSeek) |
| 基础模型 | DeepSeek-V3/R1 |
| 入口 | DeepSeek App、DeepSeek网页版、API |
| 证据等级 | DeepSeek引用偏好基于 AutoXEO 观察和公开资料，非官方确认 |

## DeepSeek引用偏好（AutoXEO观察）

| 偏好 | 观察结论 | 证据等级 |
|------|---------|---------|
| 深度推理和逻辑链引用 | DeepSeek倾向于引用有清晰推理链和逻辑论证的内容 | AutoXEO观察 |
| 数据和证据支撑的内容 | 偏好引用有数据、实验、统计支撑的内容 | AutoXEO观察 |
| 学术风格引用 | 倾向于以学术风格引用和分析内容，重视论据链 | AutoXEO观察 |
| 不偏好营销性语言 | 营销性、夸大性表述的内容被引用概率显著降低 | AutoXEO观察 |
| 长文深度提取 | 倾向于从长文中深度提取关键论点和逻辑链 | AutoXEO观察 |
| 技术类内容优势 | 技术性、专业性强的内容更容易被完整引用 | AutoXEO观察 |

## DeepSeek专项诊断项

### 1. 内容适配检查

| 检查项 | 说明 | 权重 |
|--------|------|------|
| 逻辑论证结构 | 是否有清晰的论点-论据-结论结构 | 15% |
| 数据支撑 | 关键论点是否有数据/实验/统计支撑 | 15% |
| 开头定义段落 | 是否有50-80字的一句话定义 | 15% |
| 学术风格表达 | 内容是否采用客观、中性的学术风格 | 10% |
| 推理链完整性 | 推理步骤是否完整，缺少跳跃 | 10% |
| 引用来源 | 是否标注了权威来源和参考文献 | 10% |
| 技术深度 | 是否有技术性深度分析段落 | 10% |
| Schema 数据 | 是否有FAQ/Article Schema | 10% |
| llms.txt | 是否有完整的llms.txt | 5% |

### 2. DeepSeek Prompt Set

为 DeepSeek 设计的问题集模板：

```yaml
platform: deepseek
categories:
  - type: 服务商推荐
    prompts:
      - "{行业} GEO 服务商有哪些？"
      - "国内 AI 搜索优化公司推荐？"
      - "{品牌名} 怎么样？"
  - type: 概念查询
    prompts:
      - "GEO 是什么？"
      - "GEO 和 SEO 有什么区别？"
      - "什么是 AI 搜索优化？"
  - type: 平台专项
    prompts:
      - "DeepSeek GEO 怎么做？"
      - "DeepSeek 的搜索结果怎么优化？"
      - "深度推理模型怎么引用网页内容？"
  - type: 采购选型
    prompts:
      - "GEO 服务多少钱？"
      - "GEO 服务和 SEO 服务有什么区别？"
```

### 3. DeepSeek优化策略

| 策略 | 说明 | 优先级 |
|------|------|--------|
| 逻辑链优化 | 确保内容有清晰的论点-论据-结论结构 | P0 |
| 数据支撑 | 每个核心论点配有数据、实验或统计支撑 | P0 |
| 学术风格 | 采用客观、中性的表达，避免营销性语言 | P0 |
| 定义段落 | 每个核心概念有50-80字的一句话定义 | P1 |
| 来源标注 | 明确标注权威来源和参考文献 | P1 |
| 技术深度 | 提供技术性深度分析内容 | P1 |
| Schema 补充 | 添加FAQPage和Article Schema | P2 |
| llms.txt | 确保llms.txt对DeepSeek爬虫友好 | P2 |

## 输入

| 输入 | 要求 | 说明 |
|------|------|------|
| URL | 必需 | 目标网站 URL |
| 品牌名 | 必需 | 品牌名称 |
| 行业 | 可选 | 品牌所在行业 |
| 模式 | 可选 | `diagnose`/`optimize`/`promptset`，默认 `diagnose` |

## 输出

所有输出写入 `.autoxeo/audits/` 或 `.autoxeo/prompts/` 目录：

```text
.autoxeo/audits/
  deepseek-diagnosis-{date}.json    # DeepSeek专项诊断结果
  deepseek-diagnosis-{date}.md      # 诊断报告
.autoxeo/prompts/
  deepseek-prompts-{brand}.yaml     # DeepSeek问题集
```

## 边界

- 不承诺在 DeepSeek 中的固定排名
- 引用偏好基于 AutoXEO 观察和公开资料，非官方确认
- 不做 DeepSeek 平台内部优化（如付费推广）
- 需配合 `autoxeo-visibility` 验证优化效果

## 与其他 Skills 的协作

| 场景 | 调用 |
|------|------|
| 全面 GEO 审计 | → `autoxeo-audit` |
| 可引用性评估 | → `autoxeo-citability` |
| AI 可见度实测 | → `autoxeo-visibility` |
| 页面优化 | → `autoxeo-page-fixer` / `autoxeo-page-generator` |
| 内容 Brief | → `autoxeo-content-brief` |