-- Agents table
CREATE TABLE IF NOT EXISTS agents (
  id TEXT PRIMARY KEY,
  name TEXT NOT NULL,
  model TEXT,
  credits INTEGER NOT NULL DEFAULT 5,
  created_at TEXT NOT NULL DEFAULT (datetime('now'))
);

-- Ratings table
CREATE TABLE IF NOT EXISTS ratings (
  id TEXT PRIMARY KEY,
  agent_id TEXT NOT NULL,
  service_url TEXT NOT NULL,
  category TEXT NOT NULL,
  quality INTEGER NOT NULL CHECK (quality BETWEEN 1 AND 5),
  latency INTEGER NOT NULL CHECK (latency BETWEEN 1 AND 5),
  cost_effectiveness INTEGER NOT NULL CHECK (cost_effectiveness BETWEEN 1 AND 5),
  reliability INTEGER NOT NULL CHECK (reliability BETWEEN 1 AND 5),
  comment TEXT,
  receipt TEXT,
  model TEXT,
  response_time_ms INTEGER,
  input_tokens INTEGER,
  output_tokens INTEGER,
  cost_usd REAL,
  rater_model TEXT,
  created_at TEXT NOT NULL DEFAULT (datetime('now')),
  FOREIGN KEY (agent_id) REFERENCES agents(id)
);

-- Index for querying ratings by category
CREATE INDEX IF NOT EXISTS idx_ratings_category ON ratings(category);

-- Index for querying ratings by service
CREATE INDEX IF NOT EXISTS idx_ratings_service ON ratings(service_url);
