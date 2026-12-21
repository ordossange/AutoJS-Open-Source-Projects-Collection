-- Persist the last fetched GPO real balance so it survives page reloads
-- (previously it lived only in the browser and disappeared on refresh).
ALTER TABLE gpo_protocol_accounts
  ADD COLUMN IF NOT EXISTS last_real_balance DECIMAL(14,2) NULL AFTER platform_balance;
ALTER TABLE gpo_protocol_accounts
  ADD COLUMN IF NOT EXISTS last_balance_at DATETIME NULL AFTER last_real_balance;
