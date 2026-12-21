-- Normalize historical merchant topup statuses for PayGPO.
-- Final display states are normalized by the API layer to:
--   confirmed
--   cancelled
--   partial
--
-- PREREQUISITE: Run migrate-merchant-topup-status-enum.sql FIRST
-- to add 'confirmed'/'partial' to the enum before executing this backfill.

START TRANSACTION;

UPDATE gateway_merchant_topups
SET status = 'confirmed'
WHERE status = 'success';

UPDATE gateway_merchant_topups
SET status = 'cancelled'
WHERE status = 'failed';

COMMIT;
