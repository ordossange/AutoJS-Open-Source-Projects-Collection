# AutoXEO Creator

AutoXEO Creator is the AutoXEO meta-skill.

It is a pluginized composite skill: users install `autoxeo-creator`, describe the GEO/AEO job they need, and use it to diagnose requirements, design boundaries, and generate a custom publishable `autoxeo-xxx` skill, plugin, pack, or marketplace package.

Use `autoxeo-creator` when a user needs a new GEO-related agent capability instead of selecting an existing marketplace asset. The result can be a single skill, a composite workflow plugin, a vertical pack, or a directly uploadable split repo.

## Local Commands

```sh
npm run check
npm run creator -- --help
npm run creator -- diagnose --market china
npm run creator -- blueprint autoxeo-agency
npm run creator -- blueprint autoxeo-agency --market china
npm run creator -- create-skill autoxeo-agency-citability ../../tmp --market china
npm run creator -- create autoxeo-agency ../../tmp --market china
npm run creator -- marketplace-entry autoxeo-agency --market china
```

The package is not published yet. During local development, run commands from this folder.

Private development notes for this plugin live in `docs/`. That path is ignored by the workspace `.gitignore`; keep publishable plugin instructions in `README.md`, `AGENTS.md`, manifests, skills, packs, schemas, and templates.

## Install Concept

```sh
npx autoxeo-creator create-skill autoxeo-custom-citability
npx autoxeo-creator create autoxeo-agency
```

## Output Philosophy

A generated skill or plugin should have:

- a clear customer segment;
- a narrow content asset model;
- a full GEO/AEO loop: demand research, question production, answer collection, analysis, content construction, distribution, and retesting;
- its own skills;
- its own packs for sub-scenarios;
- its own artifact contract;
- its own marketplace entry;
- its own README and release story when published as a standalone repo.

## Why Creator Is a Plugin

Creator is a composite skill internally, but plugin is the right distribution unit because customers need:

- installable product packaging;
- versioned updates;
- discovery through AutoXEO Marketplace and compatible external marketplaces;
- multiple internal skills under one product surface;
- reusable workflow state across diagnosis, scaffolding, marketplace packaging, and service handoff.

## When to Create a New Plugin

Create a new plugin when the customer type changes the operating model: content assets, data sources, platforms, compliance constraints, publishing channel, or success metrics.

Use packs inside an existing plugin when the customer is the same but the sub-scenario changes. Create a new skill when the user needs one focused agent behavior; create a plugin when the workflow requires multiple coordinated skills, packs, schemas, templates, or command/state surfaces.

## China Market Defaults

When running with `--market china`, creator defaults to:

- primary platform: Doubao;
- secondary platforms: Qwen, Yuanbao, DeepSeek;
- language: zh-CN;
- service handoff: GEO diagnosis, consulting/training, managed operations.
