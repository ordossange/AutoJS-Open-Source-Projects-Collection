# Changelog

## 2026-05-08

### Changed

- Repositioned `autoxeo-creator` as AutoXEO's meta-skill for generating custom GEO/AEO skills, workflow plugins, packs, and marketplace repos.
- Added standalone skill scaffolding via `create-skill`.
- Removed public positioning that depended on internal self-operations plugins.

## 2026-04-26

### Changed

- Repositioned `autoxeo-creator` as the primary AutoXEO product.
- Defined creator as a pluginized composite skill.
- Added Claude plugin manifest alongside Codex plugin manifest.
- Added creator sub-skills for orchestration, diagnosis, blueprinting, scaffolding, and marketplace packaging.
- Added `diagnose`, `marketplace-entry`, and China market defaults to the CLI.
- Generated plugins now include `.claude-plugin`, `.codex-plugin`, `AGENTS.md`, and `CHANGELOG.md`.
