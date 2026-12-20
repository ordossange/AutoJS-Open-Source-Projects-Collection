# AutoXEO llms.txt

llms.txt analysis and generation for AI crawler context. Creates and optimizes the emerging llms.txt standard to help AI models understand and cite your site content accurately.

## Features

- **3 modes**: Analyze (score existing file), Generate (create from scratch), Update (incremental improvement)
- **Quality scoring**: 9-criteria evaluation framework for llms.txt quality
- **China AI platform adaptation**: Tailored output for Doubao, Qwen/Quark, DeepSeek, Kimi, Yuanbao, Baidu AI, XHS AI
- **Brand consistency**: Alignment with Schema.org structured data and brand.json for unified brand signals

## Install

```bash
# As standalone skill
npx @anthropic-ai/claude-code add-skill ./skills/autoxeo-llmstxt

# As part of autoxeo-audit-suite plugin
npx @anthropic-ai/claude-code add-plugin ./plugins/autoxeo-audit-suite
```

## Usage

```
/xeo-llmstxt <url> [--mode analyze|generate|update]
```

## Output

All outputs saved to `.autoxeo/llms/`:
- `llmstxt-analysis-{date}.json` — Structured analysis results
- `llmstxt-analysis-{date}.md` — Human-readable report
- `llms.txt` — Generated concise llms.txt
- `llms-full.txt` — Generated comprehensive llms-full.txt

## Related Skills

- `autoxeo-audit` — Full GEO+SEO audit (includes llms.txt dimension)
- `autoxeo-crawlers` — AI crawler access check
- `autoxeo-schema` — Structured data audit and generation
- `autoxeo-eeat` — E-E-A-T signal assessment