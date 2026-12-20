# AutoXEO Brand Mentions

Brand entity completeness and authority signal analysis for AI visibility. Evaluates how well your brand is represented and trusted across platforms and knowledge sources.

## Features

- **Brand entity completeness scoring**: Measures how fully your brand identity is defined across the web
- **sameAs coverage analysis**: Audits presence across 15+ platforms including Chinese platforms (WeChat, Weibo, XHS, Zhihu, Bilibili, Douyin)
- **Authority signal inventory**: Catalogs ICP filing, media coverage, certifications, and awards
- **AI mention analysis integration**: Cross-references brand mentions from AI visibility testing
- **sameAs gap plan**: Prioritized plan for closing platform presence gaps
- **Authority building roadmap**: Step-by-step strategy for strengthening brand authority signals

## Install

```bash
npx @anthropic-ai/claude-code add-skill ./skills/autoxeo-brand-mentions
```

## Usage

```
/xeo-brand "Brand Name" --url <url> [--industry industry] [--competitors "A,B"]
```

## Output

Saved to `.autoxeo/analyses/`:
- `brand-mentions-{brand}-{date}.json` — Structured brand analysis data
- `brand-mentions-{brand}-{date}.md` — Human-readable brand analysis report
- `sameAs-gap-*.md` — sameAs coverage gap plan
- `authority-plan-*.md` — Authority building roadmap

## Related Skills

- `autoxeo-audit` — Full GEO+SEO audit
- `autoxeo-visibility` — AI visibility testing across platforms
- `autoxeo-schema` — Structured data audit and generation
- `autoxeo-eeat` — E-E-A-T signal assessment
- `autoxeo-compare` — Competitive GEO comparison