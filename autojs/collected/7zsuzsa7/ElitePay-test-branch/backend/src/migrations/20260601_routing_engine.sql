-- ============================================================
-- Routing Engine — Phase 2 enablement
-- Created: 2026-06-01
--
-- 1. Seed GPO as a virtual payment provider (no external API; tasks
--    stay pending and are claimed by cloud-phone / protocol devices)
-- 2. Add payment_method to gateway_payout_tasks (needed for channel
--    dispatch — e.g. GCASH vs MAYA)
-- 3. Lift Phase 1 enforcement: allow enabled=1 on routing rules
--    (the PATCH endpoint previously blocked setting enabled=1)
-- ============================================================

-- 1. Seed GPO virtual provider
INSERT IGNORE INTO gateway_payment_providers
  (code, name, provider_type, status, config_schema, notes)
VALUES (
  'gpo',
  'GPO (Cloud Phone / Protocol)',
  'payout',
  'active',
  NULL,
  'Virtual provider — no external API. Payout tasks are queued and claimed by GPO cloud-phone or protocol-mode devices.'
);

-- 2. Add payment_method to gateway_payout_tasks
ALTER TABLE gateway_payout_tasks
  ADD COLUMN IF NOT EXISTS payment_method VARCHAR(50) NULL
    COMMENT 'GCASH | MAYA — forwarded to upstream provider on dispatch'
    AFTER payout_bank_name;

-- 3. (No DDL needed for the routing rules change — it is a backend code change only)
--    Reminder: PATCH /api/admin/gateway/routing/:id now accepts enabled=0|1
