# AutoXEO Monitor

GEO regression monitoring and trend tracking. Record audit scores over time, detect regressions, compare snapshots, and generate progress summaries.

## Features

- **Five modes**: Record (save snapshot), Trend (plot score history), Regression (detect drops), Diff (compare two periods), Summary (progress report)
- **Score regression alerts**: Automatic detection when scores drop below configurable thresholds
- **Historical snapshots**: Timestamped score records for longitudinal tracking
- **Multi-dimension tracking**: Monitor by individual audit dimension or overall score
- **Threshold-based alerting**: Customizable regression thresholds for proactive issue detection

## Install

```bash
npx @anthropic-ai/claude-code add-skill ./skills/autoxeo-monitor
```

## Usage

```
/xeo-monitor record|trend|regression|diff|summary [--dimension audit] [--period 30d] [--threshold 5]
```

## Output

Saved to `.autoxeo/monitor/`:
- `history.json` — Score history with timestamps
- `trend-*.json` — Trend data by dimension
- `regressions.json` — Detected regression events
- `diff-*.md` — Period comparison reports
- `summary-*.md` — Progress summary reports

## Related Skills

- `autoxeo-audit` — Full GEO+SEO audit
- `autoxeo-visibility` — AI visibility testing across platforms
- `autoxeo-report` — Layered GEO report generation
- `autoxeo-dashboard` — Visual GEO dashboard