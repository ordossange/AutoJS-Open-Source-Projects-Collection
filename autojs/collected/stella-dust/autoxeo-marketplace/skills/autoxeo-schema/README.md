# AutoXEO Schema

Structured data audit and generation optimized for AI citation. Ensures your Schema.org markup is complete, valid, and tuned for AI model consumption rather than just search engine rich results.

## Features

- **AI-priority Schema type ranking**: P0 (must-have), P1 (recommended), P2 (nice-to-have) prioritization for AI citation impact
- **China AI platform specific types**: Additional Schema types optimized for Doubao, Qwen, DeepSeek, Kimi, Yuanbao, Baidu AI
- **3 modes**: Audit (check existing), Generate (create new), Validate (test correctness)
- **JSON-LD generation**: Clean, valid JSON-LD output ready for production
- **sameAs with Chinese platforms**: Social profile links for WeChat, Weibo, Zhihu, Douyin, Xiaohongshu, Bilibili

## Install

```bash
# As standalone skill
npx @anthropic-ai/claude-code add-skill ./skills/autoxeo-schema

# As part of autoxeo-audit-suite plugin
npx @anthropic-ai/claude-code add-plugin ./plugins/autoxeo-audit-suite
```

## Usage

```
/xeo-schema <url> [--mode audit|generate|validate] [--type homepage|product|service|blog|faq]
```

## Output

All outputs saved to `.autoxeo/schemas/`:
- `schema-audit-{date}.json` — Structured audit results
- `schema-audit-{date}.md` — Human-readable report
- `schema-fixes-{date}.jsonld` — Generated JSON-LD markup
- `schema-validate-{date}.json` — Validation results

## Related Skills

- `autoxeo-audit` — Full GEO+SEO audit (includes Schema dimension)
- `autoxeo-llmstxt` — llms.txt analysis and generation
- `autoxeo-eeat` — E-E-A-T signal assessment
- `autoxeo-crawlers` — AI crawler access check