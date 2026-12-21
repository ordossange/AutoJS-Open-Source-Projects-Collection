-- Fix Account Provider model: providers link to GPO devices, not receiver accounts

-- 1. Add provider_id to gateway_devices
ALTER TABLE gateway_devices
  ADD COLUMN IF NOT EXISTS provider_id INT NULL DEFAULT NULL AFTER enabled;

-- 2. Add device_id to gateway_provider_commissions (replace receiver_account_id semantics)
ALTER TABLE gateway_provider_commissions
  ADD COLUMN IF NOT EXISTS device_id INT NULL DEFAULT NULL AFTER receiver_account_id;

-- 3. Remove the wrong provider_id column from gateway_receiver_accounts (was added by mistake)
ALTER TABLE gateway_receiver_accounts
  DROP COLUMN IF EXISTS provider_id;
