# AutoXEO Platform: Xiaohongshu AI (小红书问一问)

XHS AI search GEO skill — diagnosis, citation preferences, and optimization for Xiaohongshu Wen Yi Wen.

## Features

- **Platform-specific diagnosis**: Content adaptation checks for XHS AI citation preferences
- **Citation preference analysis**: Based on AutoXEO observations of XHS AI search behavior
- **Platform-specific prompt set**: YAML question sets for XHS AI visibility testing
- **Optimization strategies**: Prioritized P0/P1/P2 actions for XHS visibility
- **3 modes**: diagnose, optimize, promptset

## Install

```bash
npx @anthropic-ai/claude-code add-skill ./skills/autoxeo-platform-xhs
```

## Usage

```
/xeo-xhs <url> --brand "Brand Name" [--mode diagnose|optimize|promptset]
```

## Related Skills

- `autoxeo-audit` — Full GEO audit
- `autoxeo-visibility` — AI visibility testing across all platforms
- `autoxeo-content-brief` — Generate platform-optimized content briefs
