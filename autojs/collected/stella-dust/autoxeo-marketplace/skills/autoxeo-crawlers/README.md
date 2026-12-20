# AutoXEO Crawlers

AI crawler access analysis for 40+ crawlers including China platforms. Analyzes robots.txt rules, meta tags, and AI training vs. AI search distinctions to optimize crawler access strategy.

## Features

- **40+ AI crawler coverage**: Including China platforms — Doubao, Qwen, DeepSeek, Kimi, Yuanbao, Baidu, XHS
- **robots.txt analysis**: Parse and evaluate crawler access rules with AI-specific recommendations
- **Meta tag check**: Verify AI crawler directives in page-level meta tags
- **AI training vs. AI search distinction**: Different rules and strategies for training crawlers vs. search/retrieval crawlers
- **Strategy templates**: Pre-built templates for max-exposure, selective, and private access policies

## Install

```bash
# As standalone skill
npx @anthropic-ai/claude-code add-skill ./skills/autoxeo-crawlers

# As part of autoxeo-audit-suite plugin
npx @anthropic-ai/claude-code add-plugin ./plugins/autoxeo-audit-suite
```

## Usage

```
/xeo-crawlers <url> [--strategy max-exposure|selective|private]
```

## Output

All outputs saved to `.autoxeo/audits/`:
- `crawler-access-{date}.json` — Structured crawler access analysis
- `crawler-access-{date}.md` — Human-readable report
- `robots-fix-{date}.txt` — Generated robots.txt with optimized rules

## Related Skills

- `autoxeo-audit` — Full GEO+SEO audit (includes crawler dimension)
- `autoxeo-llmstxt` — llms.txt analysis and generation
- `autoxeo-schema` — Structured data audit and generation
- `autoxeo-visibility` — AI visibility testing across platforms