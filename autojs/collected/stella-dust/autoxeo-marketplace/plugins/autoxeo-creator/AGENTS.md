# AGENTS.md

This file guides agents working on `autoxeo-creator`.

## Product Decision

`autoxeo-creator` is the AutoXEO meta-skill. It is a pluginized composite skill for building custom GEO/AEO skills, workflow plugins, packs, and marketplace packages.

Reasoning:

- It contains multiple skills.
- It needs installable packaging and versioning.
- It should be discoverable in AutoXEO Marketplace and compatible external marketplaces.
- It creates custom `autoxeo-xxx` skills/plugins from user intent.

## Public Boundary

Do not reference internal self-operations plugins in public creator output. Generated assets must be generic, publishable, and free of customer-private or AutoXEO internal operating data.

## Development Rules

- Keep creator generic enough to produce skills and plugins for China and global markets.
- Use `--market china` for Doubao/Qwen/Yuanbao/DeepSeek defaults.
- Generated standalone skills must include `SKILL.md`, `README.md`, `CHANGELOG.md`, and `.autoxeo-skill.json`.
- Generated plugins must include `.claude-plugin/plugin.json`, `.codex-plugin/plugin.json`, `AGENTS.md`, `CHANGELOG.md`, skills, packs, schemas, templates, and README.

## Validation

```sh
npm run check
npm run creator -- diagnose --market china
npm run creator -- create-skill autoxeo-example-skill ../../tmp --market china
npm run creator -- blueprint autoxeo-example --market china
```
