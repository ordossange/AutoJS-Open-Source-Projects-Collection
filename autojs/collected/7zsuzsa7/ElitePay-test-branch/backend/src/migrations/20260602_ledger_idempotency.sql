-- Add frozen balance tracking and idempotency key to balance logs
ALTER TABLE gateway_merchant_balance_logs
  ADD COLUMN IF NOT EXISTS frozen_before DECIMAL(18,2) NULL DEFAULT NULL AFTER balance_after,
  ADD COLUMN IF NOT EXISTS frozen_after  DECIMAL(18,2) NULL DEFAULT NULL AFTER frozen_before;

-- Idempotency: prevent duplicate ledger entries for the same operation
-- ref_type + ref_id + change_type uniquely identifies one ledger event
ALTER TABLE gateway_merchant_balance_logs
  ADD UNIQUE KEY IF NOT EXISTS uk_ref (ref_type, ref_id, change_type);
