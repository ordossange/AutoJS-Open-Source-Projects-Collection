# AutoXEO Page Fixer

Generates actionable fix files and patched content based on GEO audit findings. Transforms audit issues into ready-to-deploy fixes with prioritized fix plans.

## Features

- **Technical fixes**: robots.txt, meta tags, canonical URLs, heading structure
- **Schema fixes**: JSON-LD generation, FAQ Schema markup
- **Content fixes**: Title optimization, meta description, FAQ blocks, entity density improvement
- **Signal fixes**: Author attribution, date markup, citation additions
- **Priority-based fix plans**: P0 (critical), P1 (important), P2 (nice-to-have) prioritization

## Install

```bash
npx @anthropic-ai/claude-code add-skill ./skills/autoxeo-page-fixer
```

## Usage

```
/xeo-fix --audit .autoxeo/audits/geo-audit-*.json [--scope all|critical|quick]
```

## Output

Saved to `.autoxeo/patches/`:
- `fix-plan-*.md` — Prioritized fix plan with P0/P1/P2 items
- `robots.txt` — Patched robots.txt
- `schema-*.jsonld` — Generated JSON-LD structured data
- `meta-*.html` — Patched meta tag snippets
- `content-*.md` — Content rewrite suggestions
- `llms.txt` — Generated llms.txt file

## Related Skills

- `autoxeo-audit` — Full GEO+SEO audit
- `autoxeo-schema` — Structured data audit and generation
- `autoxeo-crawlers` — AI crawler access check
- `autoxeo-llmstxt` — llms.txt analysis and generation
- `autoxeo-page-generator` — GEO-optimized page generation