# AutoXEO Platform: Tencent Yuanbao (腾讯元宝)

Tencent AI platform GEO skill — diagnosis, citation preferences, and optimization.

## Features

- **Platform-specific diagnosis**: Content adaptation checks for Yuanbao citation preferences
- **Citation preference analysis**: Based on AutoXEO observations
- **Platform-specific prompt set**: YAML question sets for Yuanbao visibility testing
- **Optimization strategies**: Prioritized P0/P1/P2 actions
- **3 modes**: diagnose, optimize, promptset

## Install

```bash
npx @anthropic-ai/claude-code add-skill ./skills/autoxeo-platform-yuanbao
```

## Usage

```
/xeo-yuanbao <url> --brand "Brand Name" [--mode diagnose|optimize|promptset]
```

## Related Skills

- `autoxeo-audit` — Full GEO audit
- `autoxeo-visibility` — AI visibility testing across all platforms
- `autoxeo-content-brief` — Generate platform-optimized content briefs
