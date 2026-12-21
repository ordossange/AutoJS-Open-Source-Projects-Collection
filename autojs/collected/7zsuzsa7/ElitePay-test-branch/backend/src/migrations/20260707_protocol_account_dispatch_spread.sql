-- Spread payout dispatch across protocol accounts.
-- last_assigned_at records when an account last received a task so
-- selection can prefer the least-recently-assigned account (LRU).
ALTER TABLE gpo_protocol_accounts
  ADD COLUMN last_assigned_at DATETIME NULL COMMENT '最近一次派单时间（LRU 分散派单）';

ALTER TABLE gpo_protocol_accounts
  ADD INDEX idx_last_assigned_at (last_assigned_at);
