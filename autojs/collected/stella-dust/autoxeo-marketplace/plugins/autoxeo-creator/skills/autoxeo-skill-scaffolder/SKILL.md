---
name: autoxeo-skill-scaffolder
description: Scaffold custom AutoXEO skills, plugins, packs, and directly uploadable marketplace repos from an approved blueprint.
---

# AutoXEO Skill Scaffolder

Use this skill to generate files for a custom `autoxeo-xxx` skill, plugin, pack, or split public repo.

## Output Structure

- `SKILL.md` for single-skill repos.
- `.claude-plugin/plugin.json` and `.codex-plugin/plugin.json` for composite plugins.
- `skills/*/SKILL.md` for plugin-internal skills.
- `packs/*/*.yaml`
- `schemas/*.json`
- `templates/*`
- `README.md`
- `AGENTS.md`
- `CHANGELOG.md`

## Rule

Generated assets must validate locally, be directly uploadable as a repo, and avoid customer-private or AutoXEO-internal data in templates.
