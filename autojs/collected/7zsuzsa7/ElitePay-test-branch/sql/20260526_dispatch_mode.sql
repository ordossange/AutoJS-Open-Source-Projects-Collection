-- Add dispatch_mode to cloud_phone_bindings
-- Controls whether tasks are routed via cloud-phone UI automation or server-side GPO protocol.
-- Run AFTER 20260519_gpo_accounts_v2.sql (which adds protocol_account_id).
-- If protocol_account_id already exists use AFTER protocol_account_id; otherwise AFTER business_type.
ALTER TABLE cloud_phone_bindings
  ADD COLUMN IF NOT EXISTS dispatch_mode ENUM('cloud_phone','protocol') NOT NULL DEFAULT 'cloud_phone'
  AFTER business_type;
