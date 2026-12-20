-- Remove incorrect balance constraint from ledger_entries
-- LIABILITY accounts require negative balances in double-entry accounting

-- Drop the constraint that prevents negative balances
ALTER TABLE "ledger_entries" 
DROP CONSTRAINT IF EXISTS "ledger_entries_balance_check";

-- Drop the constraint on accounts table as well (LIABILITY accounts can have negative balances)
ALTER TABLE "accounts" 
DROP CONSTRAINT IF EXISTS "accounts_balance_check";

-- Add a more nuanced constraint for accounts:
-- Only ASSET accounts should enforce non-negative balances
-- LIABILITY, REVENUE, EXPENSE, EQUITY accounts can go negative
ALTER TABLE "accounts"
ADD CONSTRAINT "accounts_asset_balance_check"
CHECK (
  type != 'ASSET' OR balance >= 0
);

-- Note: ledger_entries.balanceAfter represents running balance and must be allowed to go negative
-- for LIABILITY accounts in proper double-entry bookkeeping
