# AutoXEO Report

Layered GEO report generation for different decision-making levels. Produces client-ready reports tailored for executives, operators, and specialists.

## Features

- **Three reporting levels**: Boss (executive summary), Operator (action items), Specialist (technical details)
- **6 report types**: audit, citability, visibility, eeat, monthly, comparison
- **Markdown output**: Clean, version-controllable, client-ready formatting
- **Trend comparisons**: Compare current period scores against historical baselines
- **Client-ready formatting**: Professional layout suitable for direct delivery

## Install

```bash
npx @anthropic-ai/claude-code add-skill ./skills/autoxeo-report
```

## Usage

```
/xeo-report <type> [--level boss|operator|specialist] [--brand "Brand Name"]
```

## Output

Saved to `.autoxeo/reports/`:
- `{type}-{level}-{date}.md` — Human-readable report
- `{type}-{level}-{date}.json` — Structured report data

## Related Skills

- `autoxeo-audit` — Full GEO+SEO audit
- `autoxeo-visibility` — AI visibility testing across platforms
- `autoxeo-monitor` — GEO regression monitoring and trend tracking
- `autoxeo-compare` — Competitive GEO comparison