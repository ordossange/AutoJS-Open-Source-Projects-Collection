# autoxeo-analytics-connectors

BYOK analytics and search connector skill for GSC, GA4, Bing Webmaster, DataForSEO, Bright Data, Firecrawl, and API-backed GEO workflows.

## Status

- Tier: P1
- Version: 0.1.0
- Language: zh-CN first

## Installable assets

- `SKILL.md`: agent-facing workflow
- `.claude-plugin/plugin.json`: Claude Code standalone skill wrapper
- `.codex-plugin/plugin.json`: Codex/OpenAI plugin-compatible standalone wrapper

## Artifact contract

This skill writes durable outputs under `.autoxeo/` and should not rely only on chat context.
