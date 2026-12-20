# AutoXEO Dashboard

GEO operational dashboard — aggregates diagnostic, collection, analysis, and monitoring data into a unified operational view.

## Features

- **4 views**: Overview, Tasks, Trends, Monthly report
- **Multi-dimension scoring**: GEO audit, citability, E-E-A-T, crawler access, visibility all in one view
- **Platform visibility**: Per-platform AI mention rates and rankings (Doubao, Qwen, DeepSeek, Kimi, Yuanbao, Baidu)
- **Task tracking**: Extracts action items from audits and fixes with priority and status
- **Trend visualization**: Score trends over 6 months with ASCII charts
- **Monthly report**: Auto-generated operational review from aggregated data
- **Data aggregation**: Pulls from all `.autoxeo/` subdirectories

## Install

```bash
npx @anthropic-ai/claude-code add-skill ./skills/autoxeo-dashboard
```

## Usage

```
/xeo-dashboard [--view overview|tasks|trends|monthly|all] [--period 7d|30d|90d] [--brand "Brand Name"]
```

## Output

Saved to `.autoxeo/dashboard/`:
- `overview-{date}.md` — Score overview with platform visibility
- `tasks-{date}.md` — Task list with priority and status
- `trends-{date}.md` — Score trend charts
- `monthly-{month}.md` — Monthly operational review
- `dashboard-data.json` — Structured data for visualization

## Related Skills

- `autoxeo-audit` — Source of audit scores
- `autoxeo-visibility` — Source of platform visibility data
- `autoxeo-monitor` — Source of historical trends
- `autoxeo-report` — Generate formal reports from dashboard data
- `autoxeo-page-fixer` — Source of fix tasks