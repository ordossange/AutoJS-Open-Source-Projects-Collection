-- ═══════════════════════════════════════════════════════════════════════════
-- Phase 2: Drop legacy GPO columns from cloud_phone_bindings
--
-- PRECONDITION: Run 20260525_account_centric_refactor.sql first and confirm
-- the verification query at the end returns unlinked_gpo_bindings = 0.
--
-- Requires MySQL 8.0.23+ for DROP COLUMN IF EXISTS.
-- ═══════════════════════════════════════════════════════════════════════════

-- ── Preflight check ───────────────────────────────────────────────────────
-- Read this result before proceeding. If unlinked > 0, STOP.

SELECT
  COUNT(*) AS unlinked_gpo_bindings,
  IF(COUNT(*) = 0,
     'OK — safe to drop legacy columns',
     'ABORT — unlinked bindings detected, run phase 1 first') AS status
FROM cloud_phone_bindings
WHERE (gpo_code IS NOT NULL OR gpo_login_mobile IS NOT NULL)
  AND protocol_account_id IS NULL;

-- ── Drop legacy columns ───────────────────────────────────────────────────
-- Only execute the ALTER TABLE below after confirming status = 'OK ...' above.

ALTER TABLE cloud_phone_bindings
  DROP COLUMN IF EXISTS gpo_account_id,
  DROP COLUMN IF EXISTS gpo_code,
  DROP COLUMN IF EXISTS gpo_login_mobile,
  DROP COLUMN IF EXISTS gpo_session_token,
  DROP COLUMN IF EXISTS gpo_session_at,
  DROP COLUMN IF EXISTS daily_amount_limit,
  DROP COLUMN IF EXISTS daily_count_limit,
  DROP COLUMN IF EXISTS online_hours_limit,
  DROP COLUMN IF EXISTS gpo_region;
