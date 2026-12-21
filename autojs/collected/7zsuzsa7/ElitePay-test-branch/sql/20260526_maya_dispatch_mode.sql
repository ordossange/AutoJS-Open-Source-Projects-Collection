-- Add 'maya' dispatch mode to cloud_phone_bindings.
-- Maya protocol accounts are stored in gpo_protocol_accounts (channel='maya').
-- Maya tasks route directly through the Maya Negosyo API — no cloud phone needed.
-- Run AFTER 20260526_dispatch_mode.sql.
ALTER TABLE cloud_phone_bindings
  MODIFY COLUMN dispatch_mode ENUM('cloud_phone','protocol','maya') NOT NULL DEFAULT 'cloud_phone';

-- Also add gpo_session_at to gpo_protocol_accounts if not present (for Maya session TTL).
ALTER TABLE gpo_protocol_accounts
  ADD COLUMN IF NOT EXISTS gpo_session_at DATETIME NULL
    COMMENT 'Timestamp of last successful login (GPO or Maya session)'
  AFTER gpo_session_token;
