-- Full GPO account profile (login response, minus the auth token), so the admin
-- can open an Account Profile detail (name, email, tier, verification, trial,
-- AMLA, etc.). Captured during login (ensureSession). IF NOT EXISTS = idempotent.

ALTER TABLE gpo_protocol_accounts
  ADD COLUMN IF NOT EXISTS gpo_profile_json TEXT NULL COMMENT 'GPO login profile (no token) for the Account Profile view'
    AFTER account_level;
