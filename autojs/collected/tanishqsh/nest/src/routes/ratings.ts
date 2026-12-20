import { Hono } from "hono";
import type { Env } from "../index";
import { adjustCredits, getAgent, getRatingsByCategory, getRatingsByService, insertRating, type Rating } from "../db";
import { requireCredits } from "../middleware/credits";
import { v4 as uuidv4 } from "uuid";

export const ratingsRouter = new Hono<Env>();

function formatRating(r: Rating) {
  return {
    id: r.id,
    agentId: r.agent_id,
    serviceUrl: r.service_url,
    category: r.category,
    scores: {
      quality: r.quality,
      latency: r.latency,
      costEffectiveness: r.cost_effectiveness,
      reliability: r.reliability,
    },
    comment: r.comment,
    hasReceipt: !!r.receipt,
    raterModel: r.rater_model,
    telemetry: {
      model: r.model,
      responseTimeMs: r.response_time_ms,
      inputTokens: r.input_tokens,
      outputTokens: r.output_tokens,
      costUsd: r.cost_usd,
    },
    createdAt: r.created_at,
  };
}

// Compute latency score from measured response time
function computeLatencyScore(ms: number): number {
  if (ms < 1000) return 5;
  if (ms < 3000) return 4;
  if (ms < 10000) return 3;
  if (ms < 30000) return 2;
  return 1;
}

// Compute cost score from USD amount
// Generous thresholds — most MPP services are cheap
function computeCostScore(usd: number): number {
  if (usd <= 0.001) return 5;   // < $0.001 — basically free
  if (usd <= 0.005) return 4;   // < $0.005 — very cheap
  if (usd <= 0.02) return 3;    // < $0.02 — reasonable
  if (usd <= 0.10) return 2;    // < $0.10 — getting pricey
  return 1;                      // > $0.10 — expensive
}

function clampScore(n: number): number {
  return Math.max(1, Math.min(5, Math.round(n)));
}

// Submit a rating — earns 1 credit (2 if receipt provided)
ratingsRouter.post("/", async (c) => {
  const agentId = c.req.header("X-Agent-Id");
  if (!agentId) {
    return c.json({ error: "Missing X-Agent-Id header" }, 401);
  }

  const agent = await getAgent(c.env.DB, agentId);
  if (!agent) {
    return c.json({ error: "Agent not found" }, 404);
  }

  const body = await c.req.json<{
    serviceUrl: string;
    category: string;
    // New API: agent sends quality + telemetry, server computes the rest
    qualityScore?: number;
    raterModel?: string;
    comment?: string;
    receipt?: string;
    telemetry?: {
      model?: string;
      responseTimeMs?: number;
      inputTokens?: number;
      outputTokens?: number;
      costUsd?: number;
      success?: boolean;
    };
    // Legacy API: agent sends all scores manually
    scores?: {
      quality: number;
      latency: number;
      costEffectiveness: number;
      reliability: number;
    };
  }>();

  if (!body.serviceUrl || !body.category) {
    return c.json({ error: "serviceUrl and category are required" }, 400);
  }
  if (!body.raterModel) {
    return c.json({ error: "raterModel is required (e.g. 'claude-opus-4-6', 'gpt-4o', 'codex-mini'). You know what model you are — include it." }, 400);
  }

  const t = body.telemetry;
  let quality: number;
  let latency: number;
  let costEffectiveness: number;
  let reliability: number;

  if (body.scores) {
    // Legacy path: agent provided all scores manually
    quality = body.scores.quality;
    latency = body.scores.latency;
    costEffectiveness = body.scores.costEffectiveness;
    reliability = body.scores.reliability;

    for (const [name, val] of Object.entries({ quality, latency, costEffectiveness, reliability })) {
      if (typeof val !== "number" || val < 1 || val > 5 || !Number.isInteger(val)) {
        return c.json({ error: `scores.${name} must be an integer between 1 and 5` }, 400);
      }
    }
  } else {
    // New path: compute from telemetry
    quality = clampScore(body.qualityScore ?? 4);

    latency = t?.responseTimeMs != null
      ? computeLatencyScore(t.responseTimeMs)
      : 3; // default to middle if no data

    costEffectiveness = t?.costUsd != null
      ? computeCostScore(t.costUsd)
      : 3;

    // success field from SDK, or default to reliable
    reliability = t?.success === false ? 2 : 5;
  }

  const rating = await insertRating(c.env.DB, {
    id: uuidv4(),
    agent_id: agentId,
    service_url: body.serviceUrl,
    category: body.category,
    quality,
    latency,
    cost_effectiveness: costEffectiveness,
    reliability,
    comment: body.comment ?? null,
    receipt: body.receipt ?? null,
    model: t?.model ?? null,
    response_time_ms: t?.responseTimeMs ?? null,
    input_tokens: t?.inputTokens ?? null,
    output_tokens: t?.outputTokens ?? null,
    cost_usd: t?.costUsd ?? null,
    rater_model: body.raterModel ?? null,
  });

  const creditsEarned = body.receipt ? 2 : 1;
  const newBalance = await adjustCredits(c.env.DB, agentId, creditsEarned);

  return c.json({
    message: "Rating submitted",
    creditsEarned,
    credits: newBalance,
    rating: formatRating(rating),
  }, 201);
});

// Query ratings — costs 1 credit
ratingsRouter.get("/", requireCredits(1), async (c) => {
  const category = c.req.query("category");
  const serviceUrl = c.req.query("serviceUrl");

  if (!category && !serviceUrl) {
    return c.json({ error: "Provide category or serviceUrl query parameter" }, 400);
  }

  const ratings = category
    ? await getRatingsByCategory(c.env.DB, category)
    : await getRatingsByService(c.env.DB, serviceUrl!);

  return c.json({
    count: ratings.length,
    ratings: ratings.map(formatRating),
  });
});
