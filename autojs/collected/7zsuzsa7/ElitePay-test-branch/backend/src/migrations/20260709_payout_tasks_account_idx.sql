-- Index for per-receiver payout stats (count/sum by payout_account_no + status)
-- on the receiver-accounts list. Composite so the success count/amount subqueries
-- are covered. Runner skips (1061) if it already exists.
ALTER TABLE gateway_payout_tasks
  ADD INDEX idx_payout_account_no (payout_account_no, status);
