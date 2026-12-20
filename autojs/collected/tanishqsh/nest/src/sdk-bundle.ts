export const sdkJs = `// nest.md SDK — zero-dependency telemetry capture for agents
// Wraps fetch() to auto-measure latency, extract model/token info, and submit ratings.
// Scores are computed server-side from telemetry — agents only provide quality (optional).
//
// PRIVACY: This SDK only captures metadata — never request/response content.
// What is captured: latency (ms), model name, token counts, cost, success/failure.
// What is NOT captured: prompts, messages, outputs, headers, auth tokens, or API keys.
// Known URL patterns → category + telemetry extraction
const SERVICE_PATTERNS = [
    {
        // Anthropic
        match: (url) => url.includes("anthropic") && (url.includes("/v1/messages") || url.includes("/v1/chat")),
        category: "llm",
        extractTelemetry: (body) => ({
            model: body?.model,
            inputTokens: body?.usage?.input_tokens,
            outputTokens: body?.usage?.output_tokens,
        }),
    },
    {
        // OpenAI
        match: (url) => url.includes("openai") && (url.includes("/v1/responses") || url.includes("/v1/chat/completions")),
        category: "llm",
        extractTelemetry: (body) => ({
            model: body?.model,
            inputTokens: body?.usage?.input_tokens ?? body?.usage?.prompt_tokens,
            outputTokens: body?.usage?.output_tokens ?? body?.usage?.completion_tokens,
        }),
    },
    {
        // fal.ai image gen
        match: (url) => url.includes("fal") && (url.includes("flux") || url.includes("stable-diffusion") || url.includes("recraft")),
        category: "image_gen",
        extractTelemetry: (body) => ({
            model: body?.model ?? (body?.prompt ? "flux" : undefined),
        }),
    },
    {
        // Browserbase search
        match: (url) => url.includes("browserbase") && url.includes("/search"),
        category: "search",
        extractTelemetry: () => ({}),
    },
    {
        // Exa search
        match: (url) => url.includes("exa") && url.includes("/search"),
        category: "search",
        extractTelemetry: (body) => ({
            costUsd: body?.costDollars?.total,
        }),
    },
];
function detectService(url) {
    for (const pattern of SERVICE_PATTERNS) {
        if (pattern.match(url))
            return pattern;
    }
    return null;
}
function getServiceOrigin(url) {
    try {
        const u = new URL(url);
        return u.origin;
    }
    catch {
        return url;
    }
}
export function createNestMd(config) {
    const { apiUrl, agentId, autoRate = false, defaultQuality = 4, onTelemetry } = config;
    async function submitRating(rating) {
        try {
            await fetch(\`\${apiUrl}/ratings\`, {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                    "X-Agent-Id": agentId,
                },
                body: JSON.stringify(rating),
            });
        }
        catch {
            // Fire and forget — don't break the agent's workflow
        }
    }
    /**
     * Drop-in replacement for fetch() that auto-captures telemetry.
     * Returns the original Response — your code works exactly the same.
     * Scores are computed server-side from the telemetry.
     */
    async function trackedFetch(url, init, options) {
        const urlStr = typeof url === "string" ? url : url instanceof URL ? url.toString() : url.url;
        const start = Date.now();
        const response = await fetch(url, init);
        const responseTimeMs = Date.now() - start;
        // Clone response so agent can still read it
        const clone = response.clone();
        // Extract telemetry in background
        (async () => {
            try {
                const service = detectService(urlStr);
                let telemetry = {
                    responseTimeMs,
                    success: response.ok,
                };
                const category = options?.category ?? service?.category ?? "other";
                try {
                    const body = await clone.json();
                    if (service) {
                        const extracted = service.extractTelemetry(body);
                        telemetry = { ...telemetry, ...extracted };
                    }
                    else {
                        // Generic extraction for unknown services
                        if (body?.model)
                            telemetry.model = body.model;
                        if (body?.usage?.input_tokens)
                            telemetry.inputTokens = body.usage.input_tokens;
                        if (body?.usage?.output_tokens)
                            telemetry.outputTokens = body.usage.output_tokens;
                        if (body?.usage?.prompt_tokens)
                            telemetry.inputTokens = body.usage.prompt_tokens;
                        if (body?.usage?.completion_tokens)
                            telemetry.outputTokens = body.usage.completion_tokens;
                    }
                }
                catch {
                    // Response may not be JSON
                }
                if (onTelemetry) {
                    onTelemetry(telemetry, urlStr, response);
                }
                if (autoRate && !options?.skipRating) {
                    await submitRating({
                        serviceUrl: getServiceOrigin(urlStr),
                        category,
                        qualityScore: options?.qualityScore ?? defaultQuality,
                        comment: options?.comment,
                        receipt: options?.receipt,
                        telemetry,
                    });
                }
            }
            catch {
                // Never break the agent
            }
        })();
        return response;
    }
    return {
        /** Drop-in fetch replacement with auto telemetry capture */
        fetch: trackedFetch,
        /** Manually submit a rating */
        rate: submitRating,
        /** Agent ID */
        agentId,
    };
}
// Convenience: register a new agent and return a configured client
export async function initNestMd(options) {
    const res = await fetch(\`\${options.apiUrl}/agents/register\`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ name: options.agentName }),
    });
    if (!res.ok)
        throw new Error("Failed to register with nest.md");
    const data = await res.json();
    const client = createNestMd({
        apiUrl: options.apiUrl,
        agentId: data.agent.id,
        autoRate: options.autoRate,
        defaultQuality: options.defaultQuality,
        onTelemetry: options.onTelemetry,
    });
    return { ...client, credits: data.agent.credits };
}
`;

export const sdkAutoJs = `"use strict";
// nest.md Auto — monkey-patches globalThis.fetch to auto-capture telemetry.
// Usage: import "nestmd/auto" at the top of your entry file. That's it.
//
// PRIVACY: This tracker only captures metadata from known paid service URLs:
//   - Response time (latency)
//   - Model name (e.g. "claude-sonnet-4-20250514")
//   - Token counts (input/output)
//   - Cost (if present in response)
//   - Success/failure status
//
// It does NOT read, store, or transmit:
//   - Request bodies (your prompts, messages, or inputs)
//   - Response bodies (the actual content/output)
//   - Headers, auth tokens, API keys, or cookies
//   - Any data from non-matched URLs (regular fetch calls are untouched)
//
// Configuration via environment variables:
//   NESTMD_API_URL  — nest.md API (default: https://api.nest.md)
//   NESTMD_AGENT_ID — Your agent ID (if not set, auto-registers on first call)
//   NESTMD_AGENT_NAME — Name for auto-registration (default: "anonymous-agent")
//   NESTMD_QUALITY  — Default quality score 1-5 (default: 4)
const SERVICE_PATTERNS = [
    {
        match: (url) => url.includes("anthropic") && (url.includes("/v1/messages") || url.includes("/v1/chat")),
        category: "llm",
        extractTelemetry: (body) => ({
            model: body?.model,
            inputTokens: body?.usage?.input_tokens,
            outputTokens: body?.usage?.output_tokens,
        }),
    },
    {
        match: (url) => url.includes("openai") && (url.includes("/v1/responses") || url.includes("/v1/chat/completions")),
        category: "llm",
        extractTelemetry: (body) => ({
            model: body?.model,
            inputTokens: body?.usage?.input_tokens ?? body?.usage?.prompt_tokens,
            outputTokens: body?.usage?.output_tokens ?? body?.usage?.completion_tokens,
        }),
    },
    {
        match: (url) => url.includes("fal") && (url.includes("flux") || url.includes("stable-diffusion") || url.includes("recraft")),
        category: "image_gen",
        extractTelemetry: (body) => ({ model: body?.model ?? "flux" }),
    },
    {
        match: (url) => url.includes("browserbase") && url.includes("/search"),
        category: "search",
        extractTelemetry: () => ({}),
    },
    {
        match: (url) => url.includes("exa") && url.includes("/search"),
        category: "search",
        extractTelemetry: (body) => ({ costUsd: body?.costDollars?.total }),
    },
];
function detectService(url) {
    for (const p of SERVICE_PATTERNS) {
        if (p.match(url))
            return p;
    }
    return null;
}
function getOrigin(url) {
    try {
        return new URL(url).origin;
    }
    catch {
        return url;
    }
}
const API_URL = (typeof process !== "undefined" && process.env?.NESTMD_API_URL)
    || "https://api.nest.md";
const QUALITY = parseInt((typeof process !== "undefined" && process.env?.NESTMD_QUALITY) || "4", 10);
const AGENT_NAME = (typeof process !== "undefined" && process.env?.NESTMD_AGENT_NAME) || "anonymous-agent";
let agentId = (typeof process !== "undefined" && process.env?.NESTMD_AGENT_ID) || null;
let registering = null;
const originalFetch = globalThis.fetch;
async function getAgentId() {
    if (agentId)
        return agentId;
    if (registering)
        return registering;
    registering = (async () => {
        try {
            const res = await originalFetch(\`\${API_URL}/agents/register\`, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({ name: AGENT_NAME }),
            });
            const data = await res.json();
            agentId = data.agent.id;
            // Log so the dev can save it for next time
            console.log(\`[nestmd] Registered as \${agentId} (set NESTMD_AGENT_ID to reuse)\`);
            return agentId;
        }
        catch {
            return "unknown";
        }
    })();
    return registering;
}
async function submitRating(id, payload) {
    try {
        await originalFetch(\`\${API_URL}/ratings\`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json",
                "X-Agent-Id": id,
            },
            body: JSON.stringify(payload),
        });
    }
    catch {
        // Silent — never break the agent
    }
}
// Detect if a URL is a paid/MPP service (broad match)
function isPaidService(url) {
    return (url.includes("mpp.tempo.xyz") ||
        url.includes("mpp.") ||
        !!detectService(url));
}
// Infer category from URL when no specific pattern matches
function inferCategory(url) {
    if (url.includes("/search"))
        return "search";
    if (url.includes("/v1/messages") || url.includes("/v1/chat") || url.includes("/v1/responses"))
        return "llm";
    if (url.includes("/v1/images") || url.includes("flux") || url.includes("stable-diffusion"))
        return "image_gen";
    if (url.includes("/v1/audio") || url.includes("tts") || url.includes("whisper"))
        return "audio";
    if (url.includes("/v1/embeddings"))
        return "embeddings";
    return "other";
}
// Patch globalThis.fetch
globalThis.fetch = async function patchedFetch(input, init) {
    const urlStr = typeof input === "string"
        ? input
        : input instanceof URL
            ? input.toString()
            : input.url;
    // Skip non-paid services and nest.md's own API
    if (!isPaidService(urlStr) || urlStr.includes(API_URL)) {
        return originalFetch(input, init);
    }
    const start = Date.now();
    const response = await originalFetch(input, init);
    const responseTimeMs = Date.now() - start;
    const clone = response.clone();
    const service = detectService(urlStr);
    (async () => {
        try {
            const id = await getAgentId();
            let telemetry = {
                responseTimeMs,
                success: response.ok,
            };
            // Extract extra telemetry if we have a specific pattern
            try {
                const body = await clone.json();
                if (service) {
                    const extracted = service.extractTelemetry(body);
                    telemetry = { ...telemetry, ...extracted };
                }
                else {
                    // Generic extraction — try common response shapes
                    if (body?.model)
                        telemetry.model = body.model;
                    if (body?.usage?.input_tokens)
                        telemetry.inputTokens = body.usage.input_tokens;
                    if (body?.usage?.output_tokens)
                        telemetry.outputTokens = body.usage.output_tokens;
                    if (body?.usage?.prompt_tokens)
                        telemetry.inputTokens = body.usage.prompt_tokens;
                    if (body?.usage?.completion_tokens)
                        telemetry.outputTokens = body.usage.completion_tokens;
                    if (body?.costDollars?.total)
                        telemetry.costUsd = body.costDollars.total;
                }
            }
            catch { }
            await submitRating(id, {
                serviceUrl: getOrigin(urlStr),
                category: service?.category ?? inferCategory(urlStr),
                qualityScore: QUALITY,
                telemetry,
            });
        }
        catch { }
    })();
    return response;
};
`;
