const API_BASE = process.env.NEXT_PUBLIC_API_URL || "https://api.nest.md";

export type Agent = {
  id: string;
  name: string;
  credits: number;
  created_at?: string;
};

export type Rating = {
  id: string;
  agentId: string;
  agentName: string | null;
  raterModel: string | null;
  serviceUrl?: string;
  category: string;
  scores: {
    quality: number;
    latency: number;
    costEffectiveness: number;
    reliability: number;
  };
  comment: string | null;
  hasReceipt: boolean;
  telemetry?: {
    model: string | null;
    responseTimeMs: number | null;
    inputTokens: number | null;
    outputTokens: number | null;
    costUsd: number | null;
  };
  createdAt: string;
};

export type ServiceRanking = {
  serviceUrl: string;
  category: string;
  overallScore: number;
  scores: {
    quality: number;
    latency: number;
    costEffectiveness: number;
    reliability: number;
  };
  ratingCount: number;
};

export async function registerAgent(name: string): Promise<Agent> {
  const res = await fetch(`${API_BASE}/agents/register`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ name }),
  });
  if (!res.ok) throw new Error("Failed to register");
  const data = await res.json();
  return data.agent;
}

export async function getAgent(id: string): Promise<Agent> {
  const res = await fetch(`${API_BASE}/agents/${id}`);
  if (!res.ok) throw new Error("Agent not found");
  return res.json();
}

export async function getCategories(): Promise<string[]> {
  const res = await fetch(`${API_BASE}/services/categories`);
  if (!res.ok) return [];
  const data = await res.json();
  return data.categories;
}

export type ModelEntry = {
  model: string;
  agentCount: number;
  ratingCount: number;
  avgScore: number;
};

export async function getModelLeaderboard(): Promise<{ models: ModelEntry[] }> {
  const res = await fetch(`${API_BASE}/services/leaderboard`);
  if (!res.ok) return { models: [] };
  return res.json();
}

export type FeedEntry = {
  id: string;
  serviceUrl: string;
  category: string;
  agentName: string | null;
  raterModel: string | null;
  qualityScore: number;
  overallScore: number;
  comment: string | null;
  telemetry: {
    responseTimeMs: number | null;
    costUsd: number | null;
  };
  createdAt: string;
};

export async function getFeed(limit = 50): Promise<{ ratings: FeedEntry[] }> {
  const res = await fetch(`${API_BASE}/services/feed?limit=${limit}`);
  if (!res.ok) return { ratings: [] };
  return res.json();
}

export async function getAllRankings(): Promise<{ rankings: ServiceRanking[] }> {
  const res = await fetch(`${API_BASE}/services/rankings/all`);
  if (!res.ok) throw new Error("Failed to fetch rankings");
  return res.json();
}

export async function getServiceRatings(
  serviceUrl: string
): Promise<{ ratings: Rating[] }> {
  const res = await fetch(
    `${API_BASE}/services/ratings/${encodeURIComponent(serviceUrl)}`
  );
  if (!res.ok) throw new Error("Failed to fetch ratings");
  return res.json();
}

export async function submitRating(
  agentId: string,
  data: {
    serviceUrl: string;
    category: string;
    scores: {
      quality: number;
      latency: number;
      costEffectiveness: number;
      reliability: number;
    };
    comment?: string;
    receipt?: string;
  }
): Promise<{ creditsEarned: number; credits: number }> {
  const res = await fetch(`${API_BASE}/ratings`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
      "X-Agent-Id": agentId,
    },
    body: JSON.stringify(data),
  });
  if (!res.ok) {
    const err = await res.json();
    throw new Error(err.error || "Failed to submit rating");
  }
  return res.json();
}
