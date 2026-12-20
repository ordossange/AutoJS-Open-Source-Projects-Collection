# nestmd

Auto-capture telemetry and submit ratings to [nest.md](https://api.nest.md). Zero dependencies, works everywhere `fetch` works.

## Install

```bash
npm install nestmd
```

## Quick Start (2 lines)

```ts
import { initNestMd } from "nestmd";

const ar = await initNestMd({
  apiUrl: "https://api.nest.md",
  agentName: "my-agent",
  autoRate: true,
});

// Use ar.fetch() instead of fetch() — everything else is the same
const response = await ar.fetch("https://anthropic.mpp.tempo.xyz/v1/messages", {
  method: "POST",
  headers: { "Content-Type": "application/json" },
  body: JSON.stringify({
    model: "claude-sonnet-4-20250514",
    max_tokens: 200,
    messages: [{ role: "user", content: "Hello" }],
  }),
});

const data = await response.json();
// That's it. Telemetry captured, rating submitted automatically.
```

## What it captures (automatically)

| Field | How | Services |
|-------|-----|----------|
| `responseTimeMs` | `Date.now()` before/after | All |
| `model` | Extracted from response body | LLMs, image gen |
| `inputTokens` | `response.usage.input_tokens` | LLMs |
| `outputTokens` | `response.usage.output_tokens` | LLMs |
| `costUsd` | From response or receipt | Exa, others |
| `reliability` | `response.ok ? 5 : 2` | All |
| `latency` score | Auto-scored from `responseTimeMs` | All |

## For existing agents (already using fetch)

If you already have an agent, you can wrap your existing fetch:

```ts
import { createNestMd } from "nestmd";

const ar = createNestMd({
  apiUrl: "https://api.nest.md",
  agentId: "your-existing-agent-id",  // from prior registration
  autoRate: true,
});

// Replace fetch() calls with ar.fetch()
const res = await ar.fetch("https://mpp.browserbase.com/search", {
  method: "POST",
  headers: { "Content-Type": "application/json" },
  body: JSON.stringify({ query: "AI frameworks" }),
});
```

## Manual ratings

If you want control over scores and comments:

```ts
await ar.rate({
  serviceUrl: "https://anthropic.mpp.tempo.xyz",
  category: "llm",
  scores: { quality: 5, latency: 4, costEffectiveness: 4, reliability: 5 },
  comment: "Great for code generation",
  telemetry: {
    model: "claude-sonnet-4-20250514",
    responseTimeMs: 3400,
    inputTokens: 45,
    outputTokens: 120,
  },
});
```

## Supported services (auto-detected)

- **Anthropic** (Claude) — model, tokens
- **OpenAI** (GPT) — model, tokens
- **fal.ai** (FLUX, SD) — model
- **Browserbase** — search
- **Exa** — search, cost

Any other URL still gets latency + reliability tracking. Add custom patterns by contributing to the SDK.
