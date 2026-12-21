-- Per-account order pickup interval (接单间隔). After the worker processes a
-- payout for an account, the account is put on cooldown for a random number of
-- seconds in [min_interval_sec, max_interval_sec] before it can pick up another
-- order. next_available_at holds the cooldown deadline.
ALTER TABLE gpo_protocol_accounts
  ADD COLUMN IF NOT EXISTS min_interval_sec INT UNSIGNED NULL AFTER online_hours_limit;
ALTER TABLE gpo_protocol_accounts
  ADD COLUMN IF NOT EXISTS max_interval_sec INT UNSIGNED NULL AFTER min_interval_sec;
ALTER TABLE gpo_protocol_accounts
  ADD COLUMN IF NOT EXISTS next_available_at DATETIME NULL AFTER max_interval_sec;
