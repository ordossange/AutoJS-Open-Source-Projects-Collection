# AutoXEO Audit

Comprehensive GEO+SEO audit with China-first AI platform coverage, 12-dimension scoring, layered reporting, and actionable fix plans.

## Features

- **Three audit modes**: Quick (60s snapshot), Full audit (12 dimensions), Diff (before/after comparison)
- **12-dimension scoring**: AI Citability, Crawler Access, llms.txt, Schema, Technical, E-E-A-T, Brand, China AI Readiness, Content, Internal Links, Search Intent, Freshness
- **Layered reporting**: Boss (executive summary), Operator (action items), Specialist (technical details)
- **China-first**: Extended coverage for Doubao, Qwen/Quark, DeepSeek, Kimi, Yuanbao, Baidu AI, XHS AI
- **0-100 scoring**: Weighted scoring with clear rating levels

## Install

```bash
# As standalone skill
npx @anthropic-ai/claude-code add-skill ./skills/autoxeo-audit

# As part of autoxeo-audit-suite plugin
npx @anthropic-ai/claude-code add-plugin ./plugins/autoxeo-audit-suite
```

## Usage

```
/xeo-audit <url> [--mode quick|audit|diff] [--baseline path]
```

## Output

All outputs saved to `.autoxeo/audits/`:
- `geo-audit-{date}.json` — Structured results
- `geo-audit-{date}.md` — Human-readable report
- `geo-findings-{date}.json` — Issue list with priorities

## Related Skills

- `autoxeo-citability` — Deep AI citability scoring
- `autoxeo-crawlers` — AI crawler access check
- `autoxeo-llmstxt` — llms.txt analysis and generation
- `autoxeo-schema` — Structured data audit and generation
- `autoxeo-eeat` — E-E-A-T signal assessment
- `autoxeo-visibility` — AI visibility testing across platforms