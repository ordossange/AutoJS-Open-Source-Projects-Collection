-- Create a view for account summaries
CREATE OR REPLACE VIEW account_summary AS
SELECT 
  'TOTAL_USER_WALLETS' as metric,
  SUM(balance) as total_balance,
  SUM("availableBalance") as total_available,
  COUNT(*) as account_count
FROM accounts
WHERE type = 'LIABILITY' 
  AND code LIKE 'WALLET_USER_%'
  AND "isActive" = true

UNION ALL

SELECT 
  'BANK_CASH' as metric,
  balance as total_balance,
  "availableBalance" as total_available,
  1 as account_count
FROM accounts
WHERE code = 'BANK_CASH'

UNION ALL

SELECT 
  'PLATFORM_FEES' as metric,
  balance as total_balance,
  "availableBalance" as total_available,
  1 as account_count
FROM accounts
WHERE code = 'PLATFORM_FEES';
