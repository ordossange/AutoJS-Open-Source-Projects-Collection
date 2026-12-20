---
name: autoxeo-marketplace-packager
description: Prepare AutoXEO skills and plugins for AutoXEO Marketplace, skills.sh-style distribution, and compatible external plugin marketplaces.
---

# AutoXEO Marketplace Packager

Use this skill when a generated AutoXEO skill or plugin needs to be listed in AutoXEO Marketplace or prepared for another marketplace.

## Outputs

- Marketplace entry.
- Skill or plugin description.
- Tags.
- Version.
- Source path, split repository URL, npm package, or release tarball.
- Support and service handoff links.

## AutoXEO Marketplace Role

AutoXEO Marketplace is the brand-owned distribution surface. Standalone skills must also be packageable as directly uploadable repos for skills.sh-style distribution. Composite plugins must ship as self-contained agent-specific release directories without monorepo-relative skill paths.
