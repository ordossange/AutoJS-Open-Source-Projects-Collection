# AutoXEO E-E-A-T

E-E-A-T signal assessment with 80+ checkpoints and China-specific signals. Evaluates Experience, Expertise, Authoritativeness, and Trustworthiness across your site to boost AI model confidence in citing your content.

## Features

- **4-dimension framework**: Experience, Expertise, Authoritativeness, Trustworthiness — with per-dimension scoring
- **80+ checkpoints**: Comprehensive signal coverage across all four E-E-A-T dimensions
- **China market special checks**: ICP license, WeChat official account, Zhihu presence, Baidu breadcrumb verification
- **3 modes**: Assess (score your site), Compare (benchmark vs. competitor), Fix (generate action plan)
- **Competitor comparison**: Side-by-side E-E-A-T signal gap analysis

## Install

```bash
# As standalone skill
npx @anthropic-ai/claude-code add-skill ./skills/autoxeo-eeat

# As part of autoxeo-audit-suite plugin
npx @anthropic-ai/claude-code add-plugin ./plugins/autoxeo-audit-suite
```

## Usage

```
/xeo-eeat <url> [--mode assess|compare|fix] [--competitor url]
```

## Output

All outputs saved to `.autoxeo/audits/`:
- `eeat-assessment-{date}.json` — Structured assessment results
- `eeat-assessment-{date}.md` — Human-readable report
- `eeat-fixes-{date}.md` — Actionable fix plan with priorities

## Related Skills

- `autoxeo-audit` — Full GEO+SEO audit (includes E-E-A-T dimension)
- `autoxeo-schema` — Structured data audit and generation
- `autoxeo-llmstxt` — llms.txt analysis and generation
- `autoxeo-visibility` — AI visibility testing across platforms