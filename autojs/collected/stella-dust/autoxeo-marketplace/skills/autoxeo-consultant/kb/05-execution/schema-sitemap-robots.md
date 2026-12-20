---
title: "结构化数据、站点地图与 robots.txt"
slug: "schema-sitemap-robots"
category: "execution"
related_topics: ["结构化数据", "Schema.org", "JSON-LD", "sitemap", "robots.txt", "技术SEO", "AI爬虫", "可发现性"]
platforms: ["general"]
evidence_level: "mixed"
stability: "stable"
source_refs:
  - "sources/official-docs/source-cards/schema-org.md"
  - "sources/official-docs/source-cards/google-seo-starter-guide.md"
  - "sources/official-docs/source-cards/llms-txt-proposal.md"
status: "active"
---

# 结构化数据、站点地图与 robots.txt

## 这篇文档解决什么问题

品牌官网的"技术可发现性"是 GEO 优化的前提——如果 AI 平台的联网检索无法正常抓取、理解和索引网站内容，所有内容优化都无效。本文档提供结构化数据（Schema.org）、站点地图（sitemap.xml）和 robots.txt 的 GEO 场景实施指南，帮助品牌确保官网在技术层面对 AI 系统友好。

## 核心结论

1. **sitemap.xml 和 robots.txt 是 AI 联网检索的基础设施。** sitemap 告诉爬虫"有哪些页面"，robots.txt 告诉爬虫"哪些可以访问"。这两个文件的正确配置是内容被 AI 索引的前提。（来源：Google SEO Starter Guide，证据等级 A；在中文 AI 平台的适用性为方法论假设）

2. **Schema.org 结构化数据帮助 AI 系统理解实体和属性。** 通过 JSON-LD 格式的 Schema.org 标记，品牌可以明确告诉机器"这个页面描述的是什么实体、有什么属性"，减少 AI 系统的理解误差。（来源：Schema.org 规范，证据等级 A；中文 AI 平台是否解析为待验证）

3. **关键内容不应依赖 JavaScript 动态加载。** 部分 AI 爬虫可能不执行 JavaScript，如果核心内容通过 JS 动态渲染，爬虫可能无法获取。品牌的关键信息应在 HTML 源代码中直接可见。（来源：Google SEO Starter Guide 的 JavaScript SEO 建议，证据等级 A；中文 AI 爬虫的 JS 执行能力为待验证）

4. **技术实施是低成本高确定性的 GEO 动作。** 相比内容创作和第三方来源建设，技术基础设施的优化成本低、实施确定性高、不存在平台差异。适合作为 GEO 项目的首批执行动作。（方法论假设）

## 方法论框架

### 一、robots.txt 配置

**GEO 友好的 robots.txt 原则**：确保核心内容对 AI 爬虫可访问。

```
# 允许所有爬虫访问核心内容
User-agent: *
Allow: /

# 屏蔽无 GEO 价值的路径
Disallow: /admin/
Disallow: /cart/
Disallow: /checkout/
Disallow: /account/
Disallow: /internal/

# 指向站点地图
Sitemap: https://www.example.com/sitemap.xml
```

**检查清单**：
- [ ] 不存在 `Disallow: /` 全站屏蔽
- [ ] 核心内容路径（产品页、关于我们、博客、FAQ）未被屏蔽
- [ ] 已知 AI 爬虫（GPTBot 等）未被显式屏蔽（除非有意为之）
- [ ] Sitemap 路径正确声明

### 二、sitemap.xml 配置

**核心要求**：

```xml
<?xml version="1.0" encoding="UTF-8"?>
<urlset xmlns="http://www.sitemaps.org/schemas/sitemap/0.9">
  <url>
    <loc>https://www.example.com/about</loc>
    <lastmod>2026-04-01</lastmod>
    <priority>1.0</priority>
  </url>
  <url>
    <loc>https://www.example.com/products/main-product</loc>
    <lastmod>2026-04-15</lastmod>
    <priority>0.9</priority>
  </url>
</urlset>
```

**检查清单**：
- [ ] 所有核心页面包含在 sitemap 中
- [ ] `lastmod` 日期反映真实的内容更新时间
- [ ] 无死链或重定向 URL
- [ ] 文件大小未超过限制（50MB / 50,000 URLs）
- [ ] 在 robots.txt 中声明了 sitemap 路径

### 三、Schema.org 结构化数据

**GEO 优先实施的 Schema.org 类型**：

| 类型 | 适用页面 | GEO 价值 | 实施优先级 |
|---|---|---|---|
| **Organization** | 关于我们、首页 | 明确品牌实体身份和核心属性 | 高 |
| **Product** | 产品页 | 产品属性结构化（名称、描述、价格、评分） | 高 |
| **FAQPage** | FAQ 页面 | 问答对直接可被 AI 提取 | 高 |
| **Article** | 博客文章 | 标明作者、发布时间、主题 | 中 |
| **HowTo** | 教程页 | 步骤结构化，适合 AI 引用 | 中 |
| **BreadcrumbList** | 全站 | 帮助理解网站结构和页面层级 | 低 |

**Organization 标记示例**：

```json
{
  "@context": "https://schema.org",
  "@type": "Organization",
  "name": "品牌名称",
  "url": "https://www.example.com",
  "logo": "https://www.example.com/logo.png",
  "description": "品牌一句话定位描述",
  "foundingDate": "2015",
  "numberOfEmployees": "100-500",
  "sameAs": [
    "https://www.zhihu.com/org/brand",
    "https://weibo.com/brand",
    "https://baike.baidu.com/item/品牌名"
  ]
}
```

**FAQPage 标记示例**：

```json
{
  "@context": "https://schema.org",
  "@type": "FAQPage",
  "mainEntity": [
    {
      "@type": "Question",
      "name": "品牌产品适合什么场景？",
      "acceptedAnswer": {
        "@type": "Answer",
        "text": "品牌产品适合...（具体回答）"
      }
    }
  ]
}
```

### 四、其他技术要点

| 技术要素 | 要求 | 检查方法 |
|---|---|---|
| HTTPS | 全站启用 | 检查是否有 HTTP 页面 |
| 移动适配 | 响应式或移动站 | Google Mobile-Friendly Test |
| 页面加载速度 | 核心指标合格 | Lighthouse / PageSpeed |
| JavaScript 依赖 | 关键内容在 HTML 中可见 | 禁用 JS 后查看页面 |
| URL 结构 | 清晰、有语义 | 避免纯 ID 参数 URL |
| Canonical 标签 | 避免重复内容 | 检查每个页面的 canonical |

## 适用场景

- GEO 项目启动后的技术基础审计。
- 官网新建或改版时的 GEO 技术需求。
- 品牌发现 AI 平台无法正确获取官网内容的技术排查。
- 常规 GEO 技术维护和检查。

## 如何应用到 GEO 实践

1. **技术审计**：逐项检查 robots.txt、sitemap、HTTPS、移动适配、JS 渲染等基础设施。
2. **问题修复**：优先修复阻断性问题（robots.txt 全站屏蔽、sitemap 缺失、HTTPS 未启用等）。
3. **结构化数据实施**：按优先级为核心页面添加 Schema.org JSON-LD 标记。
4. **验证测试**：使用 Google Rich Results Test 验证结构化数据正确性。在目标 AI 平台测试内容可见度。
5. **持续维护**：新页面发布时更新 sitemap，Schema.org 标记随内容更新同步。

## 常见误区

**误区：中文 AI 平台一定会解析 Schema.org 标记。**
→ 正解：没有中文 AI 平台官方确认支持 Schema.org 解析。但实施成本低，即使当前未被利用，也为未来的支持做好了准备。且 Google 等搜索引擎明确支持，对跨平台 SEO/GEO 仍有价值。

**误区：robots.txt 可以精确控制哪些 AI 平台能抓取。**
→ 正解：中文 AI 平台的爬虫 User-Agent 大多不透明，难以精确针对。策略应聚焦"确保核心内容对所有爬虫可访问"而非精确控制。

**误区：技术优化做好了 GEO 就解决了。**
→ 正解：技术可发现性只是前提条件，不是充分条件。内容质量、第三方来源、品牌实体一致性等仍是 GEO 效果的核心决定因素。

## 与其他文档的关系

**上游依赖**：
- `kb/04-strategy/official-website-strategy.md` — 官网策略的整体框架
- `kb/04-strategy/llms-txt-and-ai-crawler-notes.md` — AI 爬虫管理策略
- `kb/01-foundations/brand-entity-model.md` — Schema.org 标记的实体模型基础

**下游关联**：
- `kb/05-execution/page-template-service.md` — 页面模板中的 Schema.org 集成
- `kb/05-execution/publishing-checklist.md` — 发布前的技术检查项

## 证据与来源

- Schema.org 规范（证据等级：A）→ `sources/official-docs/source-cards/schema-org.md`
- Google SEO Starter Guide（证据等级：A）→ `sources/official-docs/source-cards/google-seo-starter-guide.md`
- llms.txt Proposal（证据等级：B）→ `sources/official-docs/source-cards/llms-txt-proposal.md`
- 中文 AI 平台的 Schema.org 支持情况：待验证
- AI 爬虫的 JS 执行能力和标识：实测观察（证据等级 C）
- GEO 优先实施的 Schema.org 类型、配置示例：方法论假设（基于 Schema.org 规范和 GEO 原理推理）
