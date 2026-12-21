-- Configurable documentation-retention countdown for protocol accounts.
ALTER TABLE gpo_protocol_accounts
  ADD COLUMN IF NOT EXISTS retention_days INT UNSIGNED NULL,
  ADD COLUMN IF NOT EXISTS last_admin_activity_at DATETIME NULL;

UPDATE gpo_protocol_accounts
   SET last_admin_activity_at = COALESCE(updated_at, created_at, NOW())
 WHERE last_admin_activity_at IS NULL;