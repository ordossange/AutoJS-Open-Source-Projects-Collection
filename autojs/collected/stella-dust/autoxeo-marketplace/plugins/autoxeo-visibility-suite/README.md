# AutoXEO Visibility Suite

AI visibility monitoring plugin — bundles visibility testing, monitoring, dashboard, and reporting skills for ongoing GEO performance tracking.

## Included Skills

| Skill | Description |
|-------|-------------|
| `autoxeo-visibility` | AI visibility testing across 9+ Chinese AI platforms |
| `autoxeo-monitor` | GEO regression monitoring and trend tracking |
| `autoxeo-dashboard` | Operational dashboard with overview, tasks, trends |
| `autoxeo-report` | Layered report generation (Boss/Operator/Specialist) |
| `autoxeo-brand-mentions` | Brand entity and authority signal analysis |

## Typical Workflow

1. Run `autoxeo-visibility` to establish baseline metrics
2. Run `autoxeo-brand-mentions` for brand entity completeness check
3. Set up `autoxeo-monitor` for monthly regression tracking
4. Use `autoxeo-dashboard` for operational overview
5. Run `autoxeo-report` monthly for client reporting

## Install

```bash
npx @anthropic-ai/claude-code add-plugin ./plugins/autoxeo-visibility-suite
```

## Target Audience

- GEO operators running monthly checks
- Client success teams tracking progress
- Brand managers monitoring AI visibility