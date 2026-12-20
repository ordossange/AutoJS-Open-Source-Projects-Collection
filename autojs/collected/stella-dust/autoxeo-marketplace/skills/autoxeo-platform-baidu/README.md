# AutoXEO Platform: Baidu AI Search (百度AI搜索)

Baidu AI search GEO skill — diagnosis, citation preferences, and optimization for Baidu AI Search and Wenxiaoyan.

## Features

- **Platform-specific diagnosis**: Content adaptation checks for Baidu AI Search citation preferences
- **Citation preference analysis**: Based on AutoXEO observations and partial official confirmation
- **Platform-specific prompt set**: YAML question sets for Baidu AI Search visibility testing
- **Optimization strategies**: Prioritized P0/P1/P2 actions
- **3 modes**: diagnose, optimize, promptset

## Install

```bash
npx @anthropic-ai/claude-code add-skill ./skills/autoxeo-platform-baidu
```

## Usage

```
/xeo-baidu <url> --brand "Brand Name" [--mode diagnose|optimize|promptset]
```

## Related Skills

- `autoxeo-audit` — Full GEO audit
- `autoxeo-visibility` — AI visibility testing across all platforms
- `autoxeo-content-brief` — Generate platform-optimized content briefs
