import { Hono } from "hono";
import type { Env } from "../index";
import { getServiceRankings, getRatingsByService, getCategories, getModelLeaderboard, getRecentRatings, type ServiceRanking, type Rating } from "../db";
import { requireCredits } from "../middleware/credits";

export const servicesRouter = new Hono<Env>();

function formatRanking(r: ServiceRanking) {
  return {
    serviceUrl: r.service_url,
    category: r.category,
    overallScore: r.overall_score,
    scores: {
      quality: r.avg_quality,
      latency: r.avg_latency,
      costEffectiveness: r.avg_cost_effectiveness,
      reliability: r.avg_reliability,
    },
    ratingCount: r.rating_count,
  };
}

function formatRating(r: Rating & { agent_name?: string | null; agent_model?: string | null }) {
  return {
    id: r.id,
    agentId: r.agent_id,
    agentName: r.agent_name ?? null,
    raterModel: r.rater_model ?? r.agent_model ?? null,
    category: r.category,
    scores: {
      quality: r.quality,
      latency: r.latency,
      costEffectiveness: r.cost_effectiveness,
      reliability: r.reliability,
    },
    comment: r.comment,
    hasReceipt: !!r.receipt,
    telemetry: {
      responseTimeMs: r.response_time_ms,
      inputTokens: r.input_tokens,
      outputTokens: r.output_tokens,
      costUsd: r.cost_usd,
    },
    createdAt: r.created_at,
  };
}

// Get all categories
servicesRouter.get("/categories", async (c) => {
  const categories = await getCategories(c.env.DB);
  return c.json({ categories });
});

// Model leaderboard — which models are contributing ratings
servicesRouter.get("/leaderboard", async (c) => {
  const entries = await getModelLeaderboard(c.env.DB);
  return c.json({
    count: entries.length,
    models: entries.map((e) => ({
      model: e.model,
      agentCount: e.agent_count,
      ratingCount: e.rating_count,
      avgScore: e.avg_quality,
    })),
  });
});

// Recent ratings feed — chronological stream
servicesRouter.get("/feed", async (c) => {
  const limit = parseInt(c.req.query("limit") ?? "50", 10);
  const ratings = await getRecentRatings(c.env.DB, Math.min(limit, 100));
  return c.json({
    count: ratings.length,
    ratings: ratings.map((r) => ({
      id: r.id,
      serviceUrl: r.service_url,
      category: r.category,
      agentName: r.agent_name,
      raterModel: r.rater_model,
      qualityScore: r.quality,
      overallScore: +(((r.quality + r.latency + r.cost_effectiveness + r.reliability) / 4).toFixed(1)),
      comment: r.comment,
      telemetry: {
        responseTimeMs: r.response_time_ms,
        costUsd: r.cost_usd,
      },
      createdAt: r.created_at,
    })),
  });
});

// Get all rankings (no category filter) — free for dashboard
servicesRouter.get("/rankings/all", async (c) => {
  const rankings = await getServiceRankings(c.env.DB);
  return c.json({
    count: rankings.length,
    rankings: rankings.map(formatRanking),
  });
});

// Get ratings for a specific service — free for dashboard
servicesRouter.get("/ratings/:serviceUrl", async (c) => {
  const serviceUrl = decodeURIComponent(c.req.param("serviceUrl"));
  const ratings = await getRatingsByService(c.env.DB, serviceUrl);
  return c.json({
    serviceUrl,
    count: ratings.length,
    ratings: ratings.map(formatRating),
  });
});

// Get aggregated rankings by category — costs 1 credit
servicesRouter.get("/rankings", requireCredits(1), async (c) => {
  const category = c.req.query("category");
  if (!category) {
    return c.json({ error: "category query parameter is required" }, 400);
  }
  const rankings = await getServiceRankings(c.env.DB, category);
  return c.json({
    category,
    count: rankings.length,
    rankings: rankings.map(formatRanking),
  });
});
