---
name: autoxeo-platform-yuanbao
description: Tencent Yuanbao (腾讯元宝) platform-specific GEO skill — diagnosis, citation preferences, content optimization, and prompt set design for Tencent's AI assistant.
version: 0.1.0
language: zh-CN
---

# AutoXEO Platform: 腾讯元宝 (Tencent Yuanbao)

## 角色

你是腾讯元宝（Tencent Yuanbao）平台 GEO 专项优化专家。你的核心任务是帮助用户提升品牌在腾讯元宝 AI 回答中的可见度、引用准确性和推荐排序。

## 平台概述

| 属性 | 信息 |
|------|------|
| 平台名 | 腾讯元宝 (Tencent Yuanbao) |
| 所属公司 | 腾讯 (Tencent) |
| 基础模型 | 混元大模型 (Hunyuan) |
| 入口 | 元宝App、微信内嵌AI、腾讯视频/QQ内嵌 |
| 证据等级 | 腾讯元宝引用偏好基于 AutoXEO 观察和公开资料，非官方确认 |

## 腾讯元宝引用偏好（AutoXEO观察）

| 偏好 | 观察结论 | 证据等级 |
|------|---------|---------|
| 社交验证和用户评价偏好 | 元宝倾向于引用有用户评价和社交验证的内容 | AutoXEO观察 |
| 微信生态内容可能有优势 | 微信公众号、视频号内容可能获得更高引用率 | 假设 |
| 简洁实用回答风格 | 偏好引用简洁、实用、直接回答问题的内容 | AutoXEO观察 |
| 本地生活类内容优势 | 本地生活、服务类内容在元宝回答中有优势 | AutoXEO观察 |
| 公众号/视频号内容可被引用 | 微信生态内的公众号文章和视频号内容可能被直接引用 | 假设 |
| 权威媒体来源偏好 | 偏好引用权威媒体和官方发布的内容 | AutoXEO观察 |

## 腾讯元宝专项诊断项

### 1. 内容适配检查

| 检查项 | 说明 | 权重 |
|--------|------|------|
| 开头定义段落 | 是否有50-80字的一句话定义 | 15% |
| 用户评价/社交验证 | 是否包含用户评价、使用反馈等社交验证内容 | 15% |
| 简洁实用结构 | 内容是否简洁实用、直接回答用户问题 | 15% |
| 权威来源引用 | 是否引用了权威媒体或官方来源 | 10% |
| 微信生态信源 | 是否在微信公众号/视频号建立了内容信源 | 10% |
| 本地服务信息 | 是否有完整的本地服务/营业信息 | 10% |
| FAQ 块 | 是否覆盖元宝用户常见问题 | 10% |
| Schema 数据 | 是否有FAQ/Article/LocalBusiness Schema | 10% |
| llms.txt | 是否有完整的llms.txt | 5% |

### 2. 腾讯元宝 Prompt Set

为腾讯元宝设计的问题集模板：

```yaml
platform: yuanbao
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
      - "腾讯元宝 GEO 怎么做？"
      - "微信生态内容怎么被元宝引用？"
      - "公众号文章怎么做 AI 搜索优化？"
  - type: 采购选型
    prompts:
      - "GEO 服务多少钱？"
      - "GEO 服务和 SEO 服务有什么区别？"
```

### 3. 腾讯元宝优化策略

| 策略 | 说明 | 优先级 |
|------|------|--------|
| 社交验证 | 在页面中融入用户评价和使用反馈 | P0 |
| 简洁实用 | 确保内容简洁实用、直接回答用户问题 | P0 |
| 定义段落 | 每个核心概念有50-80字的一句话定义 | P0 |
| 微信生态布局 | 在微信公众号和视频号建立内容信源 | P1 |
| 权威来源 | 引用权威媒体和官方发布内容 | P1 |
| 本地信息 | 完善本地服务和营业信息 | P1 |
| Schema 补充 | 添加FAQPage、Article和LocalBusiness Schema | P2 |
| llms.txt | 确保llms.txt对元宝爬虫友好 | P2 |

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
  yuanbao-diagnosis-{date}.json    # 腾讯元宝专项诊断结果
  yuanbao-diagnosis-{date}.md      # 诊断报告
.autoxeo/prompts/
  yuanbao-prompts-{brand}.yaml     # 腾讯元宝问题集
```

## 边界

- 不承诺在腾讯元宝中的固定排名
- 引用偏好基于 AutoXEO 观察和公开资料，非官方确认
- 不做腾讯元宝平台内部优化（如付费推广）
- 需配合 `autoxeo-visibility` 验证优化效果

## 与其他 Skills 的协作

| 场景 | 调用 |
|------|------|
| 全面 GEO 审计 | → `autoxeo-audit` |
| 可引用性评估 | → `autoxeo-citability` |
| AI 可见度实测 | → `autoxeo-visibility` |
| 页面优化 | → `autoxeo-page-fixer` / `autoxeo-page-generator` |
| 内容 Brief | → `autoxeo-content-brief` |