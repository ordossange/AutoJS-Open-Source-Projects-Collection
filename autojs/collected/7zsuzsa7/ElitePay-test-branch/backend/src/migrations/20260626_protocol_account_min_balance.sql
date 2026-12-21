-- Protocol account minimum balance threshold — accounts below this won't accept new payouts.

ALTER TABLE gpo_protocol_accounts
  ADD COLUMN IF NOT EXISTS min_balance DECIMAL(14,2) NULL DEFAULT NULL AFTER daily_count_limit;
