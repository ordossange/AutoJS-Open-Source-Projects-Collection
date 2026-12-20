# Publishing AutoXEO Marketplace

Updated: 2026-08-11

AutoXEO Marketplace is the standalone canonical open-source repository and a Claude Code compatible
plugin marketplace. Website code is a release consumer, not a source or export authority.

## Repository Strategy

Use this shape from the beginning:

```text
autoxeo-marketplace/
  .claude-plugin/marketplace.json
  skills/
  plugins/
  registry/
  shared-ui/
  content-schema/
```

This lets Claude Code resolve relative marketplace sources from the repository root:

```json
{
  "name": "autoxeo-audit-suite",
  "source": "./plugins/autoxeo-audit-suite"
}
```

## Install Path

The intended public install command is:

```text
/plugin marketplace add autoxeo https://github.com/stella-dust/autoxeo-marketplace
```

Users can then install entries with:

```text
/plugin install autoxeo-audit-suite@autoxeo-marketplace
```

The primary cross-agent install path is:

```sh
npm exec --yes --package=https://codeload.github.com/stella-dust/autoxeo-marketplace/tar.gz/refs/tags/v0.1.3 -- autoxeo install autoxeo-audit-suite --agent codex
npm exec --yes --package=https://codeload.github.com/stella-dust/autoxeo-marketplace/tar.gz/refs/tags/v0.1.3 -- autoxeo install autoxeo-creator --agent claude-code
```

## Release Checklist

- `npm run check` passes.
- `.claude-plugin/marketplace.json` contains only public entries.
- `registry/plugins.json` has the same entry IDs.
- Each local entry has `.claude-plugin/plugin.json`.
- Each exposed skill path has `SKILL.md`.
- Public README explains install and support paths.
- Workspace-development manifests may reference shared canonical skills with `sharedSkillMode: "workspace-root"`.
- Release artifacts for installers that copy only one plugin directory must be self-contained.

## Consumer Contract

`registry/release.json` freezes the current website-consumable tag, commit and SHA-256 digests. A
consumer may cache the two JSON files for an offline build, but the cache must be generated from the
tagged URLs and must match those digests. Never consume moving `main` in a production build.

## Future Asset Split

When the ecosystem grows, individual plugins can move to dedicated repositories and the marketplace can switch entries to `github`, `url`, `git-subdir`, or `npm` sources. Until then, this canonical repository keeps relative sources for simpler local validation and clearer review. Shared source skills must still be packaged into self-contained release directories when the target agent requires it.
