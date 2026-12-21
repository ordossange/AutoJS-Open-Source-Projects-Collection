-- Protocol account platform balance should be initialized, not unknown.
UPDATE gpo_protocol_accounts
   SET platform_balance = 0
 WHERE platform_balance IS NULL;

ALTER TABLE gpo_protocol_accounts
  MODIFY COLUMN platform_balance DECIMAL(14,2) NOT NULL DEFAULT 0;
