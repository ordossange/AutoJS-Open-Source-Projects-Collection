# AutoXEO Citability

AI citability scoring — rates how well your content can be cited by AI engines.

## Features

- **7-dimension CITE scoring**: Passage Quality, FAQ Readiness, Structure Extractability, Readability, Entity Density, Citation Signals, China AI Adaptation
- **Paragraph-level suggestions**: Specific fix recommendations at paragraph granularity
- **Before/after comparison**: Track citability improvements
- **China AI adaptation**: Scoring for Chinese AI platform citation preferences

## Install

```bash
npx @anthropic-ai/claude-code add-skill ./skills/autoxeo-citability
```

## Usage

```
/xeo-citability <url> [--questions "Q1,Q2"] [--platforms doubao,qwen,deepseek]
```

## Output

Saved to `.autoxeo/analyses/`:
- `citability-{date}.json` — Structured scores
- `citability-{date}.md` — Human-readable report
- `citability-fixes-{date}.md` — Fix suggestions