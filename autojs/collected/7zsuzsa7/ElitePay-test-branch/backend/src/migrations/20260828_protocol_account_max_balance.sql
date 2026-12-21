-- Protocol account maximum balance threshold
-- 1. Accounts above max_balance do not receive deposits / collections (代收).
-- 2. Accounts above max_balance are prioritized for payout dispatch (代付) to drain excess balance.

ALTER TABLE gpo_protocol_accounts
  ADD COLUMN IF NOT EXISTS max_balance DECIMAL(14,2) NULL DEFAULT NULL AFTER min_balance;
