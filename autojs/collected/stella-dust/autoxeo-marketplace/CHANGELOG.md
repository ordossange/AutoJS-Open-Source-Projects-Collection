# Changelog

## 0.1.3 — 2026-08-11

- Established this standalone public repository as the only canonical source
  for installable Marketplace assets; the website is now a pinned consumer.
- Corrected the public canonical from `autoxeo.cn` to `autoxeo.com`.
- Added a machine-readable release lock with tagged URLs and SHA-256 digests.

## 0.1.2 — 2026-08-02

- Corrected all Registry and Claude Marketplace metadata to the canonical
  `stella-dust/autoxeo-marketplace` repository and `autoxeo.com/marketplace/`
  detail pages.
- Added a generated one-to-one Registry/manifest sync and validation gate so
  descriptions, sources, versions, homepages and repository URLs cannot drift.
- Hardened public detail-page heading semantics and mobile table overflow.

## 0.1.1 — 2026-07-25

- Pinned public CLI commands to the immutable GitHub release archive so
  installation does not depend on a Git smart-HTTP clone.
- Removed overseas-market assets from the AutoXEO public export and package.

## 0.1.0 — 2026-07-25

- Prepared the first public GitHub release of the Marketplace registry and CLI.
- Added executable GitHub-based installation commands for Claude Code, Codex,
  Hermes and compatible agents.
- Added self-contained Hermes release artifacts and public-release validation.
- Added MIT licensing, a security reporting policy and package repository
  metadata.
- Kept internal workflows and overseas-brand assets outside the public
  registry.

## 2026-05-08

- Added the publishable `@autoxeo/marketplace` CLI with list, inspect, build, install, bundle, verify, and publish-plan commands.
- Added CLI smoke tests for standalone skill install, self-contained plugin build, skills.sh split repo generation, and public registry exclusions.
- Removed `autoxeo-ownedsite` and `autoxeo-crossborder` from the public marketplace.
- Repositioned `autoxeo-creator` as the AutoXEO meta-skill for generating custom GEO/AEO skills, workflow plugins, packs, and marketplace repos.
- Added `INSTALLATION_DEPLOYMENT.md` as the release and deployment manual.
