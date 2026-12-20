# AutoXEO Platform: Doubao (豆包)

Doubao platform-specific GEO skill — diagnosis, citation preferences, and optimization strategies for ByteDance's AI assistant.

## Features

- **Doubao-specific diagnosis**: 9-dimension content adaptation check for Doubao citation preferences
- **Citation preference analysis**: Based on AutoXEO observations of how Doubao cites and references content
- **Platform-specific prompt set**: YAML question sets designed for Doubao testing
- **Optimization strategies**: Prioritized P0/P1/P2 actions for Doubao visibility
- **3 modes**: diagnose, optimize, promptset

## Install

```bash
npx @anthropic-ai/claude-code add-skill ./skills/autoxeo-platform-doubao
```

## Usage

```
/xeo-doubao <url> --brand "Brand Name" [--industry industry] [--mode diagnose|optimize|promptset]
```

## Output

Saved to `.autoxeo/audits/` and `.autoxeo/prompts/`:
- `doubao-diagnosis-{date}.json` — Structured diagnosis results
- `doubao-diagnosis-{date}.md` — Diagnosis report
- `doubao-prompts-{brand}.yaml` — Doubao question set

## Related Skills

- `autoxeo-audit` — Full GEO audit
- `autoxeo-visibility` — AI visibility testing across all platforms
- `autoxeo-content-brief` — Generate Doubao-optimized content briefs
- `autoxeo-page-generator` — Generate Doubao-optimized pages