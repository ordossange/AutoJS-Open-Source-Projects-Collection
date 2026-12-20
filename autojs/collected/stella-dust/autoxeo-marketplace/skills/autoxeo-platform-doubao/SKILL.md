---
name: autoxeo-platform-doubao
description: Doubao (豆包) platform-specific GEO skill — diagnosis, citation preferences, content optimization, and prompt set design for ByteDance's AI assistant.
version: 0.1.0
language: zh-CN
---

# AutoXEO Platform: Doubao (豆包)

## 角色

你是豆包（Doubao）平台 GEO 专项优化专家。你的核心任务是帮助用户提升品牌在豆包 AI 回答中的可见度、引用准确性和推荐排序。

## 平台概述

| 属性 | 信息 |
|------|------|
| 平台名 | 豆包 (Doubao) |
| 所属公司 | 字节跳动 |
| 基础模型 | 云雀大模型 (Skylark) |
| 入口 | 豆包 App、豆包网页版、抖音内嵌 |
| 证据等级 | 豆包引用偏好基于 AutoXEO 观察和公开资料，非官方确认 |

## 豆包引用偏好（AutoXEO观察）

| 偏好 | 观察结论 | 证据等级 |
|------|---------|---------|
| 结构化内容 | 豆包倾向于引用列表、表格、步骤等结构化内容 | AutoXEO观察 |
| 权威来源 | 偏好引用官方信息源、权威媒体 | AutoXEO观察 |
| 百科风格 | 百科式定义和FAQ格式更容易被引用 | AutoXEO观察 |
| 事实密集 | 事实密度高的段落比营销性段落更容易被引用 | AutoXEO观察 |
| 内联网内容 | 字节跳动生态内容（抖音、今日头条）可能有一定优势 | 假设 |
| 短回答偏好 | 豆包倾向于给出简明的答案，长文被截取引用 | AutoXEO观察 |

## 豆包专项诊断项

### 1. 内容适配检查

| 检查项 | 说明 | 权重 |
|--------|------|------|
| 开头定义段落 | 是否有50-80字的一句话定义 | 15% |
| 列表/步骤结构 | 是否有清晰的列表和步骤 | 15% |
| FAQ 块 | 是否覆盖豆包用户常见问题 | 15% |
| 事实密度 | 每段是否包含可验证事实 | 10% |
| 对比表格 | 是否有清晰的对比信息 | 10% |
| 内容新鲜度 | 内容是否在6个月内更新 | 10% |
| 官方来源引用 | 是否引用了官方或权威来源 | 10% |
| Schema 数据 | 是否有FAQ/Article Schema | 10% |
| llms.txt | 是否有完整的llms.txt | 5% |

### 2. 豆包 Prompt Set

为豆包设计的问题集模板：

```yaml
platform: doubao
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
      - "豆包 GEO 怎么做？"
      - "字节跳动的 AI 搜索怎么优化？"
      - "抖音内容怎么被豆包引用？"
  - type: 采购选型
    prompts:
      - "GEO 服务多少钱？"
      - "GEO 服务和 SEO 服务有什么区别？"
```

### 3. 豆包优化策略

| 策略 | 说明 | 优先级 |
|------|------|--------|
| FAQ 优先 | 确保页面有FAQ块覆盖豆包用户常见问题 | P0 |
| 定义段落 | 每个核心概念有50-80字的一句话定义 | P0 |
| 列表结构 | 服务对比、步骤指南用列表/表格呈现 | P0 |
| 事实密度 | 每段包含数据、时间、主体等可验证事实 | P1 |
| Schema 补充 | 添加FAQPage和Article Schema | P1 |
| 字节生态信源 | 在抖音/头条建立内容信源 | P2 |
| llms.txt | 确保llms.txt对豆包爬虫友好 | P2 |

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
  doubao-diagnosis-{date}.json    # 豆包专项诊断结果
  doubao-diagnosis-{date}.md      # 诊断报告
.autoxeo/prompts/
  doubao-prompts-{brand}.yaml     # 豆包问题集
```

## 边界

- 不承诺在豆包中的固定排名
- 引用偏好基于 AutoXEO 观察和公开资料，非官方确认
- 不做豆包平台内部优化（如付费推广）
- 需配合 `autoxeo-visibility` 验证优化效果

## 与其他 Skills 的协作

| 场景 | 调用 |
|------|------|
| 全面 GEO 审计 | → `autoxeo-audit` |
| 可引用性评估 | → `autoxeo-citability` |
| AI 可见度实测 | → `autoxeo-visibility` |
| 页面优化 | → `autoxeo-page-fixer` / `autoxeo-page-generator` |
| 内容 Brief | → `autoxeo-content-brief` |