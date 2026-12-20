ALTER TABLE ratings ADD COLUMN model TEXT;
ALTER TABLE ratings ADD COLUMN response_time_ms INTEGER;
ALTER TABLE ratings ADD COLUMN input_tokens INTEGER;
ALTER TABLE ratings ADD COLUMN output_tokens INTEGER;
ALTER TABLE ratings ADD COLUMN cost_usd REAL;
