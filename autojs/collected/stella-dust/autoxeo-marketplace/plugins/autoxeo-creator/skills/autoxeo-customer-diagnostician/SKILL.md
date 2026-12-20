---
name: autoxeo-customer-diagnostician
description: Diagnose user intent, GEO/AEO task boundary, AI platform targets, assets, execution safety, and service opportunity before creating a custom AutoXEO skill or plugin.
---

# AutoXEO Customer Diagnostician

Use this skill before generating a new `autoxeo-xxx` skill, plugin, pack, or repo.

## Questions

1. What GEO/AEO job does the user need the agent to perform?
2. Which AI platforms matter most?
3. Which content assets can they change?
4. Which sources can be collected or imported?
5. Which claims need human review?
6. Should this be a single skill, composite plugin, pack, template, or full marketplace repo?
7. What validation, publishing, or service handoff is expected?

## China Market Defaults

- Primary platform: Doubao.
- Secondary platforms: Qwen, Yuanbao, DeepSeek.
- Content assets: Chinese website, docs, blog, case studies, FAQ, AI-readable Markdown, plugin listing.

## Outputs

- `customer_segment`
- `job_to_be_done`
- `asset_model`
- `platform_targets`
- `recommended_asset_type`
- `plugin_boundary`
- `pack_candidates`
- `service_handoff`
