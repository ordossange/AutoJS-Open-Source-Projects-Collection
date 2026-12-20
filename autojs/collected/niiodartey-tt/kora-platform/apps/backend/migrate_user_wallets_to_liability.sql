-- Migration: Change user wallet accounts from ASSET to LIABILITY
-- This reflects the true accounting nature: platform owes users their balance

-- Step 1: Update all user wallet accounts to LIABILITY type
UPDATE accounts
SET type = 'LIABILITY'
WHERE "userId" IS NOT NULL 
  AND type = 'ASSET'
  AND code LIKE 'WALLET_USER_%';

-- Step 2: Verify the change
SELECT 
  code,
  name,
  type,
  balance,
  "userId"
FROM accounts
WHERE "userId" IS NOT NULL
ORDER BY "createdAt";

-- Expected result: All user wallets should now be type 'LIABILITY'