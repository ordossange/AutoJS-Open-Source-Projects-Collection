-- Add SSO fields to gateway_admin_users for GPO Management SSO login.
-- Run once. Safe to run if columns don't exist yet.
-- WARNING: This migration is NOT idempotent — run only once per environment.

ALTER TABLE gateway_admin_users
  ADD COLUMN gpo_user_id  BIGINT       NULL AFTER id,
  ADD COLUMN display_name VARCHAR(120) NULL AFTER username,
  ADD COLUMN last_login_ip VARCHAR(64) NULL AFTER last_login_at,
  ADD UNIQUE KEY uniq_gateway_admin_gpo_user_id (gpo_user_id);

-- Allow SSO-created admin users to have no local password.
-- (SSO users authenticate via GPO Management; password_hash is unused for them.)
ALTER TABLE gateway_admin_users
  MODIFY COLUMN password_hash VARCHAR(255) NULL;
