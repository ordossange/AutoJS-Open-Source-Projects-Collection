-- ═══════════════════════════════════════════════════════════════════════════
-- Phase 1 (SAFE): Account-centric refactor
--
-- Problem addressed: gpo_protocol_accounts is empty while cloud_phone_bindings
-- holds 2 rows with live GPO data (gpo_code / gpo_login_mobile). The original
-- migration would have lost that data by running DROP COLUMN with no prior INSERT.
--
-- This file:
--   1. ADD new columns to gpo_protocol_accounts   (IF NOT EXISTS — re-run safe)
--   2. ADD protocol_account_id FK to bindings     (IF NOT EXISTS — re-run safe)
--   3. INSERT protocol accounts from bindings     (NOT EXISTS guard — no duplicates)
--   4. UPDATE protocol_account_id links           (IS NULL guard — re-run safe)
--   5. Verification SELECT (must return 0 before running phase 2)
--
-- Does NOT drop any columns. Run phase 2 only after step 5 returns 0.
-- Requires MySQL 8.0+ (IF NOT EXISTS on ADD COLUMN / ADD CONSTRAINT).
-- ═══════════════════════════════════════════════════════════════════════════

-- ── Step 1: Add new account-level columns to gpo_protocol_accounts ────────
ALTER TABLE gpo_protocol_accounts
  ADD COLUMN IF NOT EXISTS gpo_code           VARCHAR(50)  NULL AFTER channel,
  ADD COLUMN IF NOT EXISTS gpo_region         VARCHAR(50)  NULL AFTER gpo_code,
  ADD COLUMN IF NOT EXISTS gpo_session_token  TEXT         NULL,
  ADD COLUMN IF NOT EXISTS gpo_session_at     DATETIME     NULL,
  ADD COLUMN IF NOT EXISTS online_hours_limit INT UNSIGNED NULL;

-- ── Step 2: Add FK column to cloud_phone_bindings ─────────────────────────
ALTER TABLE cloud_phone_bindings
  ADD COLUMN IF NOT EXISTS protocol_account_id INT UNSIGNED NULL DEFAULT NULL;

ALTER TABLE cloud_phone_bindings
  ADD CONSTRAINT fk_binding_protocol_account
    FOREIGN KEY (protocol_account_id) REFERENCES gpo_protocol_accounts(id)
    ON DELETE SET NULL ON UPDATE CASCADE;

-- ── Step 3: INSERT protocol accounts from bindings ────────────────────────
-- Creates one gpo_protocol_accounts row per unique GPO mobile/code found in
-- cloud_phone_bindings. Skips any row whose mobile_no already exists.
--
-- mobile_no   : prefer gpo_login_mobile; fallback to 'GPO-{id}' (preserves data)
-- account_name: 'GPO {gpo_code}' if gpo_code is set, else 'GPO-{id}'
-- All account-level fields (gpo_code, gpo_region, session, limits) are copied.

INSERT INTO gpo_protocol_accounts
  (mobile_no, account_name, channel,
   gpo_code, gpo_region,
   gpo_session_token, gpo_session_at,
   daily_amount_limit, daily_count_limit, online_hours_limit,
   status, created_at, updated_at)
SELECT
  COALESCE(b.gpo_login_mobile, CONCAT('GPO-', b.id))         AS mobile_no,
  COALESCE(CONCAT('GPO ', b.gpo_code), CONCAT('GPO-', b.id)) AS account_name,
  'gpo'                                                        AS channel,
  b.gpo_code,
  b.gpo_region,
  b.gpo_session_token,
  b.gpo_session_at,
  b.daily_amount_limit,
  b.daily_count_limit,
  b.online_hours_limit,
  'active'                                                     AS status,
  NOW()                                                        AS created_at,
  NOW()                                                        AS updated_at
FROM cloud_phone_bindings b
WHERE (b.gpo_code IS NOT NULL OR b.gpo_login_mobile IS NOT NULL)
  AND NOT EXISTS (
    SELECT 1 FROM gpo_protocol_accounts pa
    WHERE pa.mobile_no = COALESCE(b.gpo_login_mobile, CONCAT('GPO-', b.id))
  );

-- ── Step 4: Link cloud_phone_bindings → newly created protocol accounts ───
UPDATE cloud_phone_bindings b
JOIN gpo_protocol_accounts pa
  ON pa.mobile_no = COALESCE(b.gpo_login_mobile, CONCAT('GPO-', b.id))
SET b.protocol_account_id = pa.id
WHERE (b.gpo_code IS NOT NULL OR b.gpo_login_mobile IS NOT NULL)
  AND b.protocol_account_id IS NULL;

-- ── Step 5: Verification ──────────────────────────────────────────────────
-- Run this query and confirm the result is 0.
-- If > 0, do NOT execute phase 2 — investigate which rows remain unlinked.

SELECT
  COUNT(*) AS unlinked_gpo_bindings,
  'MUST BE 0 before running phase 2' AS instruction
FROM cloud_phone_bindings
WHERE (gpo_code IS NOT NULL OR gpo_login_mobile IS NOT NULL)
  AND protocol_account_id IS NULL;
