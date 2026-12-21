-- Migration: Expand gateway_merchant_topups.status enum
-- Adds 'partial' and 'confirmed' while retaining all legacy values.
--
-- EXECUTION ORDER (must run in this sequence):
--   1. Run THIS file first:
--      mysql -u root -p your_db < migrate-merchant-topup-status-enum.sql
--   2. Then run the history backfill:
--      mysql -u root -p your_db < 20260520_normalize_merchant_topup_status_history.sql
--
-- Safe to run on live data: MODIFY COLUMN on an enum with all existing
-- values retained is a metadata-only change in InnoDB (no row rewrites).

ALTER TABLE gateway_merchant_topups
  MODIFY COLUMN status ENUM(
    'pending',
    'waiting_payment',
    'paid_submitted',
    'partial',
    'confirmed',
    'success',
    'failed',
    'cancelled',
    'expired'
  ) NOT NULL DEFAULT 'pending';
