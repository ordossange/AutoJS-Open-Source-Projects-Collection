# AutoXEO Compare

Competitive GEO comparison with gap analysis and catch-up strategy. Benchmarks your site against competitors across 10 dimensions and produces a prioritized roadmap.

## Features

- **Side-by-side 10-dimension scoring**: Compare your GEO scores against 2-3 competitors
- **AI visibility comparison**: Measure brand mention and recommendation rates against competitors
- **sameAs coverage comparison**: Evaluate linked entity and platform presence gaps
- **Schema completeness comparison**: Audit structured data coverage relative to competitors
- **Gap analysis with catch-up strategy**: Identify weaknesses and generate actionable improvement plans
- **30/60/90 day roadmap**: Phased execution plan for closing competitive gaps

## Install

```bash
npx @anthropic-ai/claude-code add-skill ./skills/autoxeo-compare
```

## Usage

```
/xeo-compare --own <url> --competitors <url1,url2,url3> --brand "Brand" --competitor-names "A,B,C"
```

## Output

Saved to `.autoxeo/analyses/`:
- `compare-{date}.json` — Structured comparison data
- `compare-{date}.md` — Human-readable comparison report
- `gaps-{date}.md` — Gap analysis and catch-up strategy

## Related Skills

- `autoxeo-audit` — Full GEO+SEO audit
- `autoxeo-visibility` — AI visibility testing across platforms
- `autoxeo-page-fixer` — Actionable fix files from audit findings
- `autoxeo-content-brief` — GEO content brief generator
- `autoxeo-report` — Layered GEO report generation