# AutoXEO Content Brief

GEO content brief generator for AI-citation-optimized content. Produces structured briefs that align content with how AI platforms discover, evaluate, and cite information.

## Features

- **Question-targeted briefs**: Briefs centered on specific questions AI platforms are asked by users
- **Platform-specific adaptation**: Tailored recommendations for 7 Chinese AI platforms (Doubao, Qwen, DeepSeek, Kimi, Yuanbao, Baidu AI, XHS)
- **Brand entity anchoring**: Ensures brand identity and key entities are consistently represented
- **AI-citable structure templates**: Content structures designed to be easily extracted and cited by AI models
- **Evidence-level requirements**: Specifies the depth and type of evidence needed for each section
- **Writing guardrails**: Rules and constraints to maintain factual accuracy and brand consistency

## Install

```bash
npx @anthropic-ai/claude-code add-skill ./skills/autoxeo-content-brief
```

## Usage

```
/xeo-brief --questions "Q1,Q2" [--platforms doubao,qwen] [--brand "Brand"]
```

## Output

Saved to `.autoxeo/briefs/`:
- `brief-{topic}-{date}.md` — Human-readable content brief
- `brief-{topic}-{date}.json` — Structured brief data

## Related Skills

- `autoxeo-audit` — Full GEO+SEO audit
- `autoxeo-citability` — AI citability scoring and optimization
- `autoxeo-page-generator` — GEO-optimized page generation
- `autoxeo-schema` — Structured data audit and generation