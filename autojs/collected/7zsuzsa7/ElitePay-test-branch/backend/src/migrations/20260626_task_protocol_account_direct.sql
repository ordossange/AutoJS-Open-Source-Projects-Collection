-- GPO payout tasks: direct protocol_account_id reference (replaces cloud_phone_binding_id indirection)

ALTER TABLE gateway_payout_tasks
  ADD COLUMN IF NOT EXISTS protocol_account_id BIGINT UNSIGNED NULL DEFAULT NULL AFTER cloud_phone_binding_id;

ALTER TABLE gateway_payout_tasks
  ADD INDEX IF NOT EXISTS idx_protocol_account_status (protocol_account_id, status);

-- Backfill from existing binding references
UPDATE gateway_payout_tasks t
  JOIN cloud_phone_bindings b ON b.id = t.cloud_phone_binding_id
SET t.protocol_account_id = b.protocol_account_id
WHERE t.protocol_account_id IS NULL
  AND t.cloud_phone_binding_id IS NOT NULL;
