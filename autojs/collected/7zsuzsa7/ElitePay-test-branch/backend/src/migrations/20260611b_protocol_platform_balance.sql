-- Protocol account grouping + platform balance + per-account ledger.
--
--  group_name        分组标签 — used to group accounts in the admin table.
--  platform_balance  平台余额 — our finance system's running record of this
--                    account's balance. Auto-decremented when a payout succeeds
--                    through the account; reconciled (归正) to the official GPO
--                    real balance when the two drift. NULL = not yet initialized.
-- Separate ALTERs so each column is independently idempotent: a combined
-- statement would be skipped wholesale if just one column already exists.
ALTER TABLE gpo_protocol_accounts
  ADD COLUMN IF NOT EXISTS group_name VARCHAR(80) NULL AFTER channel;
ALTER TABLE gpo_protocol_accounts
  ADD COLUMN IF NOT EXISTS platform_balance DECIMAL(14,2) NULL AFTER retailer_id;

-- Per-account money-movement ledger. Single source of truth for the platform
-- balance running total and the 收支 (income/expense) report.
--   direction    'in'  = topup / reconcile-up / manual credit
--                'out' = payout / transfer / reconcile-down / manual debit
--   amount       always positive; sign is carried by `direction`
--   change_type  what caused the movement
--   balance_after platform_balance immediately after this entry (NULL if unknown)
CREATE TABLE IF NOT EXISTS protocol_account_ledger (
  id                  BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  protocol_account_id INT UNSIGNED    NOT NULL,
  direction           ENUM('in','out') NOT NULL,
  change_type         ENUM('payout','transfer','topup','reconcile','adjust') NOT NULL,
  amount              DECIMAL(14,2)   NOT NULL,
  balance_after       DECIMAL(14,2)   NULL,
  ref_type            VARCHAR(64)     NULL,
  ref_id              BIGINT UNSIGNED NULL,
  remark              VARCHAR(500)    NULL,
  created_at          DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  KEY idx_acct_time (protocol_account_id, created_at),
  KEY idx_ref (ref_type, ref_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
