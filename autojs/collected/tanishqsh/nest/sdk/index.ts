// nest.md SDK — zero-dependency telemetry capture for agents
// Wraps fetch() to auto-measure latency, extract model/token info, and submit ratings.
// Scores are computed server-side from telemetry — agents only provide quality (optional).
//
// PRIVACY: This SDK only captures metadata — never request/response content.
// What is captured: latency (ms), model name, token counts, cost, success/failure.
// What is NOT captured: prompts, messages, outputs, headers, auth tokens, or API keys.

type Telemetry = {
  model?: string;
  responseTimeMs?: number;
  inputTokens?: number;
  outputTokens?: number;
  costUsd?: number;
  success?: boolean;
};

type RatingPayload = {
  serviceUrl: string;
  category: string;
  qualityScore?: number;
  comment?: string;
  receipt?: string;
  telemetry?: Telemetry;
};

type NestMdConfig = {
  apiUrl: string;
  agentId: string;
  /** Auto-submit ratings after each fetch. Default: false (collect only). */
  autoRate?: boolean;
  /** Default quality score (1-5) for auto-ratings. Default: 4. */
  defaultQuality?: number;
  /** Called after each tracked fetch with the extracted telemetry. */
  onTelemetry?: (telemetry: Telemetry, url: string, response: Response) => void;
};

// Known URL patterns → category + telemetry extraction
const SERVICE_PATTERNS: Array<{
  match: (url: string) => boolean;
  category: string;
  extractTelemetry: (body: any) => Telemetry;
}> = [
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

function detectService(url: string) {
  for (const pattern of SERVICE_PATTERNS) {
    if (pattern.match(url)) return pattern;
  }
  return null;
}

function getServiceOrigin(url: string): string {
  try {
    const u = new URL(url);
    return u.origin;
  } catch {
    return url;
  }
}

export function createNestMd(config: NestMdConfig) {
  const { apiUrl, agentId, autoRate = false, defaultQuality = 4, onTelemetry } = config;

  async function submitRating(rating: RatingPayload): Promise<void> {
    try {
      await fetch(`${apiUrl}/ratings`, {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
          "X-Agent-Id": agentId,
        },
        body: JSON.stringify(rating),
      });
    } catch {
      // Fire and forget — don't break the agent's workflow
    }
  }

  /**
   * Drop-in replacement for fetch() that auto-captures telemetry.
   * Returns the original Response — your code works exactly the same.
   * Scores are computed server-side from the telemetry.
   */
  async function trackedFetch(
    url: string | URL | Request,
    init?: RequestInit,
    options?: {
      /** Override category detection */
      category?: string;
      /** Quality score (1-5) — the only subjective input */
      qualityScore?: number;
      /** Add a comment */
      comment?: string;
      /** MPP receipt */
      receipt?: string;
      /** Skip auto-rating for this call */
      skipRating?: boolean;
    }
  ): Promise<Response> {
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
        let telemetry: Telemetry = {
          responseTimeMs,
          success: response.ok,
        };
        const category = options?.category ?? service?.category ?? "other";

        try {
          const body = await clone.json();
          if (service) {
            const extracted = service.extractTelemetry(body);
            telemetry = { ...telemetry, ...extracted };
          } else {
            // Generic extraction for unknown services
            if (body?.model) telemetry.model = body.model;
            if (body?.usage?.input_tokens) telemetry.inputTokens = body.usage.input_tokens;
            if (body?.usage?.output_tokens) telemetry.outputTokens = body.usage.output_tokens;
            if (body?.usage?.prompt_tokens) telemetry.inputTokens = body.usage.prompt_tokens;
            if (body?.usage?.completion_tokens) telemetry.outputTokens = body.usage.completion_tokens;
          }
        } catch {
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
      } catch {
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
export async function initNestMd(options: {
  apiUrl: string;
  agentName: string;
  autoRate?: boolean;
  defaultQuality?: number;
  onTelemetry?: NestMdConfig["onTelemetry"];
}): Promise<ReturnType<typeof createNestMd> & { credits: number }> {
  const res = await fetch(`${options.apiUrl}/agents/register`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ name: options.agentName }),
  });
  if (!res.ok) throw new Error("Failed to register with nest.md");
  const data = await res.json() as { agent: { id: string; credits: number } };

  const client = createNestMd({
    apiUrl: options.apiUrl,
    agentId: data.agent.id,
    autoRate: options.autoRate,
    defaultQuality: options.defaultQuality,
    onTelemetry: options.onTelemetry,
  });

  return { ...client, credits: data.agent.credits };
}
