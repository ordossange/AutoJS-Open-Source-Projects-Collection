# AutoXEO Marketplace

AutoXEO Marketplace is the canonical open-source release source for
[`autoxeo.com/marketplace`](https://autoxeo.com/marketplace/) and compatible local Agent installers.

This workspace is not a generic website folder. It owns the installable AutoXEO skills/plugins, the marketplace manifest, release metadata, validation scripts, and future shared UI/schema packages used by the marketplace site.

Long-term product, design, and operating specifications stay in AutoXEO's private project docs and
are intentionally not copied into this public package. This README and `AGENTS.md` define the
public release boundary.

## Directory Map

```text
autoxeo-marketplace/
  .claude-plugin/marketplace.json
  skills/
    autoxeo-consultant/
    autoxeo-audit/
    autoxeo-visibility/
    autoxeo-*/
  plugins/
    autoxeo-creator/
    autoxeo-audit-suite/
    autoxeo-visibility-suite/
    autoxeo-matrixops/
    autoxeo-*/
  registry/plugins.json
  shared-ui/
  content-schema/
  docs/
  src/cli.js
  scripts/validate.js
```

## Claude Code Compatibility

Claude Code discovers this marketplace through `.claude-plugin/marketplace.json`.

Local entries use relative plugin sources:

```json
"source": "./plugins/autoxeo-creator"
```

Relative paths must stay inside this repository root. Workflow plugins may reference shared canonical skills under `./skills` by declaring `sharedSkillMode: "workspace-root"` in local development manifests. Release packaging must emit a self-contained plugin directory for installers that copy only the plugin source.

Every listed local entry must include:

- `.claude-plugin/plugin.json`
- one or more `skills/*/SKILL.md` directories, or a root `SKILL.md` when the entry is a packaged standalone skill
- version metadata in sync with `registry/plugins.json`

## Current Entries

The marketplace currently exposes 38 standalone skills and 10 workflow plugins. Use `registry/plugins.json` as the machine-readable source of truth. Customer-internal workflows and overseas-market assets are not part of the AutoXEO public marketplace.

## Local Validation

```sh
npm run check
```

The validator checks the Claude marketplace manifest, local plugin source paths, plugin manifests, exposed skill paths, shared workspace-root skill references, and registry sync.

## Publication Model

This standalone repository owns public source and releases. The private website consumes a pinned
tag and verified registry snapshot; changes must never be exported from the website back into this
repository. The default public install path is AutoXEO CLI:

```text
npm exec --yes --package=https://codeload.github.com/stella-dust/autoxeo-marketplace/tar.gz/refs/tags/v0.1.3 -- autoxeo install autoxeo-audit-suite --agent auto
```

Build self-contained release packages with:

```sh
npm run build:dist
```

Claude Code native marketplace users can also use:

```text
/plugin marketplace add autoxeo https://github.com/stella-dust/autoxeo-marketplace
```

The commercial path remains:

```text
Marketplace discovery -> open-source workflow trial -> consulting / operations / enterprise customization
```
