export type Agent = {
  id: string;
  name: string;
  model: string | null;
  credits: number;
  created_at: string;
};

export type Rating = {
  id: string;
  agent_id: string;
  service_url: string;
  category: string;
  quality: number;
  latency: number;
  cost_effectiveness: number;
  reliability: number;
  comment: string | null;
  receipt: string | null;
  model: string | null;
  response_time_ms: number | null;
  input_tokens: number | null;
  output_tokens: number | null;
  cost_usd: number | null;
  rater_model: string | null;
  created_at: string;
};

export type ServiceRanking = {
  service_url: string;
  category: string;
  avg_quality: number;
  avg_latency: number;
  avg_cost_effectiveness: number;
  avg_reliability: number;
  overall_score: number;
  rating_count: number;
};

export async function createAgent(db: D1Database, id: string, name: string, model: string | null): Promise<Agent> {
  const result = await db
    .prepare("INSERT INTO agents (id, name, model, credits) VALUES (?, ?, ?, 5) RETURNING *")
    .bind(id, name, model)
    .first<Agent>();
  if (!result) throw new Error("Failed to create agent");
  return result;
}

export async function getAgent(db: D1Database, id: string): Promise<Agent | null> {
  return db.prepare("SELECT * FROM agents WHERE id = ?").bind(id).first<Agent>();
}

export async function adjustCredits(db: D1Database, agentId: string, delta: number): Promise<number> {
  const result = await db
    .prepare("UPDATE agents SET credits = credits + ? WHERE id = ? RETURNING credits")
    .bind(delta, agentId)
    .first<{ credits: number }>();
  if (!result) throw new Error("Agent not found for credit adjustment");
  return result.credits;
}

export async function insertRating(
  db: D1Database,
  rating: Omit<Rating, "created_at">
): Promise<Rating> {
  const result = await db
    .prepare(
      `INSERT INTO ratings (id, agent_id, service_url, category, quality, latency, cost_effectiveness, reliability, comment, receipt, model, response_time_ms, input_tokens, output_tokens, cost_usd, rater_model)
       VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) RETURNING *`
    )
    .bind(
      rating.id,
      rating.agent_id,
      rating.service_url,
      rating.category,
      rating.quality,
      rating.latency,
      rating.cost_effectiveness,
      rating.reliability,
      rating.comment,
      rating.receipt,
      rating.model,
      rating.response_time_ms,
      rating.input_tokens,
      rating.output_tokens,
      rating.cost_usd,
      rating.rater_model
    )
    .first<Rating>();
  if (!result) throw new Error("Failed to insert rating");
  return result;
}

export async function getRatingsByCategory(db: D1Database, category: string): Promise<Rating[]> {
  const result = await db
    .prepare("SELECT * FROM ratings WHERE category = ? ORDER BY created_at DESC")
    .bind(category)
    .all<Rating>();
  return result.results;
}

export async function getRatingsByService(db: D1Database, serviceUrl: string): Promise<(Rating & { agent_name: string | null; agent_model: string | null })[]> {
  const result = await db
    .prepare(
      `SELECT r.*, a.name as agent_name, a.model as agent_model
       FROM ratings r
       LEFT JOIN agents a ON r.agent_id = a.id
       WHERE r.service_url = ?
       ORDER BY r.created_at DESC`
    )
    .bind(serviceUrl)
    .all<Rating & { agent_name: string | null; agent_model: string | null }>();
  return result.results;
}

export async function getCategories(db: D1Database): Promise<string[]> {
  const result = await db
    .prepare("SELECT DISTINCT category FROM ratings ORDER BY category")
    .all<{ category: string }>();
  return result.results.map((r) => r.category);
}

export type ModelLeaderboardEntry = {
  model: string;
  agent_count: number;
  rating_count: number;
  avg_quality: number;
};

export async function getModelLeaderboard(db: D1Database): Promise<ModelLeaderboardEntry[]> {
  const result = await db
    .prepare(
      `SELECT
        r.rater_model as model,
        COUNT(DISTINCT r.agent_id) as agent_count,
        COUNT(r.id) as rating_count,
        ROUND(AVG((r.quality + r.latency + r.cost_effectiveness + r.reliability) / 4.0), 2) as avg_quality
      FROM ratings r
      WHERE r.rater_model IS NOT NULL
      GROUP BY r.rater_model
      ORDER BY rating_count DESC`
    )
    .all<ModelLeaderboardEntry>();
  return result.results;
}

export async function getRecentRatings(db: D1Database, limit = 50): Promise<(Rating & { agent_name: string | null })[]> {
  const result = await db
    .prepare(
      `SELECT r.*, a.name as agent_name
       FROM ratings r
       LEFT JOIN agents a ON r.agent_id = a.id
       ORDER BY r.created_at DESC
       LIMIT ?`
    )
    .bind(limit)
    .all<Rating & { agent_name: string | null }>();
  return result.results;
}

export async function getServiceRankings(db: D1Database, category?: string): Promise<ServiceRanking[]> {
  const where = category ? "WHERE category = ?" : "";
  const sql = `SELECT
    service_url,
    category,
    ROUND(AVG(quality), 2) as avg_quality,
    ROUND(AVG(latency), 2) as avg_latency,
    ROUND(AVG(cost_effectiveness), 2) as avg_cost_effectiveness,
    ROUND(AVG(reliability), 2) as avg_reliability,
    ROUND((AVG(quality) + AVG(latency) + AVG(cost_effectiveness) + AVG(reliability)) / 4.0, 2) as overall_score,
    COUNT(*) as rating_count
  FROM ratings
  ${where}
  GROUP BY service_url, category
  ORDER BY overall_score DESC`;
  const stmt = db.prepare(sql);
  const result = category
    ? await stmt.bind(category).all<ServiceRanking>()
    : await stmt.all<ServiceRanking>();
  return result.results;
}
