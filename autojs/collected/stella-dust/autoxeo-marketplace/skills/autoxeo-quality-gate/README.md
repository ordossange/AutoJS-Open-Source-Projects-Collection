# autoxeo-quality-gate

GEO Quality Gate skill for validating generated or edited content before publishing, with section-level AI citation readiness checks.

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
