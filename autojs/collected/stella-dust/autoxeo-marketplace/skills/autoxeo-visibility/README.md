# AutoXEO Visibility

AI visibility testing across Chinese AI platforms. Measures how often and how accurately Chinese AI models mention and recommend your brand, with monthly retest tracking for progress monitoring.

## Features

- **9+ Chinese AI platforms**: Doubao, Qwen/Quark, DeepSeek, Kimi, Yuanbao, Baidu AI, XHS, Weibo, Zhihu
- **Question set design**: Industry-specific question sets in YAML format for consistent, repeatable testing
- **7 analysis dimensions**: Mention rate, recommendation rate, accuracy, hallucination rate, source attribution, sentiment, consistency
- **Monthly retest tracking**: Longitudinal trend data to measure GEO improvement over time
- **YAML question set format**: Version-controlled, editable question sets for custom testing

## Install

```bash
# As standalone skill
npx @anthropic-ai/claude-code add-skill ./skills/autoxeo-visibility

# As part of autoxeo-audit-suite plugin
npx @anthropic-ai/claude-code add-plugin ./plugins/autoxeo-audit-suite
```

## Usage

```
/xeo-visibility <brand-name> [--industry industry] [--platforms doubao,qwen,deepseek]
```

## Output

All outputs saved to `.autoxeo/visibility/`:
- `question-set-{brand}.yaml` — Generated question set
- `results-{platform}-{date}.csv` — Per-platform raw results
- `analysis-{brand}-{date}.json` — Structured analysis
- `analysis-{brand}-{date}.md` — Human-readable report
- `trend-{brand}.json` — Longitudinal trend data

## Related Skills

- `autoxeo-audit` — Full GEO+SEO audit
- `autoxeo-eeat` — E-E-A-T signal assessment
- `autoxeo-crawlers` — AI crawler access check
- `autoxeo-llmstxt` — llms.txt analysis and generation