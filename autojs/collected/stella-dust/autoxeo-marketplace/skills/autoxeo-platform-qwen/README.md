# AutoXEO Platform: Qwen/Quark (千问/夸克)

Alibaba Cloud AI platform GEO skill — diagnosis, citation preferences, and optimization for Qwen/Quark.

## Features

- **Platform-specific diagnosis**: Content adaptation checks for Qwen/Quark citation preferences
- **Citation preference analysis**: Based on AutoXEO observations of how Qwen cites content
- **Platform-specific prompt set**: YAML question sets for Qwen/Quark visibility testing
- **Optimization strategies**: Prioritized P0/P1/P2 actions for Qwen/Quark visibility
- **3 modes**: diagnose, optimize, promptset

## Install

```bash
npx @anthropic-ai/claude-code add-skill ./skills/autoxeo-platform-qwen
```

## Usage

```
/xeo-qwen <url> --brand "Brand Name" [--mode diagnose|optimize|promptset]
```

## Related Skills

- `autoxeo-audit` — Full GEO audit
- `autoxeo-visibility` — AI visibility testing across all platforms
- `autoxeo-content-brief` — Generate platform-optimized content briefs
