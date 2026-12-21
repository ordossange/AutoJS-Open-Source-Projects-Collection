-- PayGPO Gateway: GPO accounts design revision
-- Supersedes: 20260519_gpo_accounts.sql
--
-- Design change:
--   MPIN and login_mobile_no are now fetched from GPO Management internal API.
--   Gateway only stores a gpo_code reference in cloud_phone_bindings.
--   No complex local GPO account table needed.
--
-- Run once (after 20260519_gpo_accounts.sql has been run):
--   mysql -u root gpo_payout_gateway < sql/20260519_gpo_accounts_v2.sql

-- 1. Drop the complex gateway_gpo_accounts table (MPIN now lives in GPO Management)
DROP TABLE IF EXISTS gateway_gpo_accounts;

-- 2. Remove login_mobile_no from cloud_phone_bindings
--    (now fetched live from GPO Management internal API)
ALTER TABLE cloud_phone_bindings DROP COLUMN IF EXISTS login_mobile_no;

-- 3. Add gpo_code column: lightweight reference matching gpo_accounts.gpo_name in GPO Management
ALTER TABLE cloud_phone_bindings
  ADD COLUMN gpo_code VARCHAR(100) NULL
    COMMENT 'GPO code (gpo_name in GPO Management) for credential lookup'
    AFTER gpo_account_id;
