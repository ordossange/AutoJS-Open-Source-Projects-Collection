# AutoXEO Page Generator

GEO page generator — creates AI-citation-optimized pages from keywords and question sets with structured data.

## Features

- **7 page types**: definition, comparison, guide, case-study, product, FAQ, industry
- **AI-citable structure**: Opening definition paragraph, FAQ blocks, comparison tables, entity-rich content
- **500-token chunks**: Content organized in AI-friendly chunk sizes for precise citation
- **Evidence tagging**: Every claim tagged with evidence level (official/3rd-party/observation/hypothesis)
- **Auto Schema generation**: JSON-LD generated per page type (FAQPage, Article, HowTo, Product, etc.)
- **Quality checklist**: Automated post-generation checks for AI citability readiness
- **Brief matching**: Verifies generated content matches the content brief

## Install

```bash
npx @anthropic-ai/claude-code add-skill ./skills/autoxeo-page-generator
```

## Usage

```
/xeo-generate --type definition|comparison|guide|case-study|product|faq|industry --questions "Q1,Q2" --brand "Brand Name" [--platforms doubao,qwen] [--keywords "keyword1,keyword2"]
```

## Output

Saved to `.autoxeo/generated/{page-type}-{slug}/`:
- `index.md` — Markdown content
- `index.html` — SEO/GEO optimized HTML with meta tags
- `schema.jsonld` — JSON-LD structured data
- `meta.json` — Structured meta tag data
- `brief-match.md` — Brief matching verification

## Related Skills

- `autoxeo-content-brief` — Generate content briefs before page creation
- `autoxeo-citability` — Verify AI citability after generation
- `autoxeo-schema` — Validate generated Schema markup
- `autoxeo-audit` — Full audit after page is published
- `autoxeo-page-fixer` — Fix existing pages instead of generating new ones