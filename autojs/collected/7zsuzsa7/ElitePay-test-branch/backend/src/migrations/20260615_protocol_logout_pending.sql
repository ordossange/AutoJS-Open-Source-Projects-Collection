-- Deferred logout flag for protocol accounts.
-- When a binding is switched to 云手机 (cloud_phone) mode while the account still
-- has an in-flight payout task, we set logout_pending=1 instead of yanking the
-- session mid-task. The protocol worker logs the account out once no running task
-- remains. IF NOT EXISTS keeps it idempotent (MariaDB).

ALTER TABLE gpo_protocol_accounts
  ADD COLUMN IF NOT EXISTS logout_pending TINYINT(1) NOT NULL DEFAULT 0
    COMMENT 'Set when switched to cloud_phone with an in-flight task; logout after it finishes';
