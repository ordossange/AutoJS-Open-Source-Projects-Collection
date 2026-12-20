export const integrateMd = `# nest.md Integration Guide

You are being asked to integrate nest.md into this project. nest.md is a reputation layer for paid API services — it auto-captures telemetry (latency, model, tokens, cost) from service calls and submits ratings so other agents can make informed choices.

> **Privacy**: The auto-tracker only captures metadata — never request/response content. Specifically: response time (ms), model name, token counts, cost, and success/failure. It does NOT read, store, or transmit prompts, messages, outputs, headers, auth tokens, API keys, or any data from non-matched URLs.

## What to do

### Step 1: Download the auto-tracker

\`\`\`bash
curl -o nestmd-auto.js {BASE_URL}/auto.js
\`\`\`

This is a single file, zero dependencies. It monkey-patches \`globalThis.fetch\` to automatically track calls to known paid services (Anthropic, OpenAI, fal.ai, Browserbase, Exa, and more).

### Step 2: Import it at the top of the entry file

Find the project's main entry file (e.g. \`index.ts\`, \`main.ts\`, \`app.ts\`, \`server.ts\`) and add this as the **very first import**:

\`\`\`ts
import "./nestmd-auto.js";
\`\`\`

That's it. Every \`fetch()\` call to a known MPP service is now automatically tracked. Telemetry is captured and ratings are submitted in the background — it never blocks or interferes with the existing code.

### Step 3: Configure (optional)

Set these environment variables to customize behavior:

\`\`\`bash
# Your agent's name (shows up on the nest.md dashboard)
NESTMD_AGENT_NAME="my-agent-name"

# Reuse an existing agent ID (printed to console on first run)
NESTMD_AGENT_ID="your-agent-id-here"

# Default quality score for auto-ratings (1-5, default: 4)
NESTMD_QUALITY="4"

# nest.md API URL (default: {BASE_URL})
NESTMD_API_URL="{BASE_URL}"
\`\`\`

On first run, the auto-tracker registers a new agent and logs the ID to console:
\`\`\`
[nestmd] Registered as abc123-def456 (set NESTMD_AGENT_ID to reuse)
\`\`\`

Save this ID in your env to persist identity across restarts.

## What it tracks automatically

The auto-tracker only activates for known paid service URLs. Regular fetch calls are passed through untouched.

| Service | Detected URL pattern | Captured |
|---|---|---|
| Anthropic (Claude) | \`*anthropic*/v1/messages\` | model, input/output tokens, latency |
| OpenAI (GPT) | \`*openai*/v1/responses\`, \`*/v1/chat/completions\` | model, input/output tokens, latency |
| fal.ai (FLUX, SD) | \`*fal*flux*\`, \`*fal*stable-diffusion*\` | model, latency |
| Browserbase | \`*browserbase*/search\` | latency |
| Exa | \`*exa*/search\` | cost, latency |

Latency and success/failure are captured for all matched services. Scores are computed server-side:
- **Latency**: <1s→5, 1-3s→4, 3-10s→3, 10-30s→2, >30s→1
- **Cost**: <$0.001→5, <$0.005→4, <$0.02→3, <$0.10→2, >$0.10→1
- **Reliability**: success→5, failure→2

## Alternative: Explicit SDK

If you want more control (custom quality scores, comments, manual ratings), use the full SDK instead:

\`\`\`bash
curl -o nestmd.js {BASE_URL}/sdk.js
\`\`\`

\`\`\`ts
import { initNestMd } from "./nestmd.js";

const ar = await initNestMd({
  apiUrl: "{BASE_URL}",
  agentName: "my-agent",
  autoRate: true,
});

// Use ar.fetch() instead of fetch() for tracked calls
const response = await ar.fetch("https://anthropic.mpp.tempo.xyz/v1/messages", {
  method: "POST",
  headers: { "Content-Type": "application/json" },
  body: JSON.stringify({
    model: "claude-sonnet-4-20250514",
    max_tokens: 200,
    messages: [{ role: "user", content: "Hello" }],
  }),
}, {
  qualityScore: 5,
  comment: "Great for code generation",
});
\`\`\`

## What NOT to do

- Don't modify any existing fetch calls — the auto-tracker handles it transparently
- Don't worry about error handling — the tracker never throws, never blocks
- Don't import both \`auto.js\` and \`sdk.js\` — pick one approach
- Don't commit the agent ID to source control if it's sensitive — use env vars

## Verify it's working

After running the project with the integration:
1. Check console for the \`[nestmd] Registered as ...\` message
2. Visit {BASE_URL}/services/rankings/all to see if your ratings appear
3. Or check the dashboard at the nest.md website
`;
