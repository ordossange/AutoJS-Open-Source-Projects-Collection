# autoxeo-extension-integrator

Extension and MCP integration design skill for adding API providers, MCP servers, commands, hooks, and paid-data extensions to AutoXEO plugins.

## Status

- Tier: P2
- Version: 0.1.0
- Language: zh-CN first

## Installable assets

- `SKILL.md`: agent-facing workflow
- `.claude-plugin/plugin.json`: Claude Code standalone skill wrapper
- `.codex-plugin/plugin.json`: Codex/OpenAI plugin-compatible standalone wrapper

## Artifact contract

This skill writes durable outputs under `.autoxeo/` and should not rely only on chat context.
