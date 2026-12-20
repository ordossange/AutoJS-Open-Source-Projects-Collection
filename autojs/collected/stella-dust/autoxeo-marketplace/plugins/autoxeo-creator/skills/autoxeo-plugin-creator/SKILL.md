---
name: autoxeo-plugin-creator
description: Design and scaffold custom AutoXEO workflow plugins from a customer segment, asset model, and workflow requirements.
---

# AutoXEO Plugin Creator

Use this skill when a developer wants to create a new composite AutoXEO plugin for a specific customer type or repeatable GEO workflow.

## Principle

Customer segment or repeated workflow shape is a plugin boundary. Packs are sub-scenario boundaries inside a plugin. A single focused behavior should stay a standalone skill.

Do not create one universal plugin that bundles unrelated customer contexts such as owned websites, restaurants, marketplaces, regulated pharma, and cross-border ecommerce together.

## Required Design Questions

1. Who is the customer segment?
2. What content assets can they directly change?
3. Which AI/search platforms matter?
4. What actions can the plugin safely execute locally?
5. What packs are needed for sub-scenarios?
6. Which artifacts must every command produce?
7. Which workflows are out of scope?
8. Where does the GEO/AEO loop write demand, prompts, collections, analyses, briefs, patches, distribution notes, and retest reports?

## Output

Produce a plugin blueprint with:

- product positioning;
- customer boundary;
- included skills;
- included packs;
- command surface;
- artifact schema;
- GEO/AEO execution cycle;
- safety policy;
- repo structure.

## Required Cycle

Every generated plugin must account for:

1. Hot demand research.
2. Question and prompt production.
3. AI answer and citation collection or import.
4. Visibility, citation, competitor, sentiment, and answer-quality analysis.
5. Content construction, schema, FAQ, source patches, and briefs.
6. Distribution through reviewed publishing channels.
7. Retest and iteration.
