-- ============================================================
-- Daily Reconciliation — persistence tables + merchant toggles
-- 2026-09-01
--
-- Adds the reconciliation batch/diff tables and the per-merchant
-- daily-reconciliation switch + alert URL. See design doc §六
-- (docs/daily-reconciliation-design.md).
--
-- Idempotent DDL: CREATE TABLE IF NOT EXISTS + plain ADD COLUMN.
-- The migration runner skips MySQL 1050 (table exists) / 1060
-- (duplicate column) / 1061 (duplicate key), so re-runs are safe.
--
-- Read-only feature: this migration ONLY creates its own recon_* tables
-- and two nullable/defaulted columns on gateway_merchants. It does NOT
-- touch any existing order / balance / ledger table or data.
-- ============================================================

-- 1. Reconciliation batch (one row per counterparty × direction × biz_date)
CREATE TABLE IF NOT EXISTS gateway_recon_batch (
  id            BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  counterparty  VARCHAR(64)  NOT NULL,          -- upstream: provider_code (e.g. 'pgpay'); downstream: 'merchant:<merchant_id>'
  direction     ENUM('upstream','downstream') NOT NULL,
  biz_date      DATE         NOT NULL,
  currency      CHAR(3)      NOT NULL DEFAULT 'PHP',
  local_summary_json  JSON    NULL,             -- local aggregation
  remote_summary_json JSON    NULL,             -- counterparty statement aggregation
  balance_json        JSON    NULL,             -- both-side balance / net-change snapshot
  diff_count    INT          NOT NULL DEFAULT 0,
  status        ENUM('running','balanced','diff','error') NOT NULL DEFAULT 'running',
  local_checksum  CHAR(64)   NULL,
  remote_checksum CHAR(64)   NULL,
  error_message VARCHAR(500) NULL,
  started_at    DATETIME     NULL,
  finished_at   DATETIME     NULL,
  created_at    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  UNIQUE KEY uk_recon_batch (counterparty, direction, biz_date),   -- idempotency key, supports re-runs
  KEY idx_biz_date (biz_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 2. Reconciliation per-order diff rows (children of a batch)
CREATE TABLE IF NOT EXISTS gateway_recon_diff (
  id            BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  batch_id      BIGINT UNSIGNED NOT NULL,
  biz_type      ENUM('payin','payout') NOT NULL,
  diff_type     ENUM('STATUS_MISMATCH','AMOUNT_MISMATCH','FEE_MISMATCH','LOCAL_ONLY','REMOTE_ONLY') NOT NULL,
  merchant_order_no VARCHAR(64) NULL,
  platform_order_no VARCHAR(64) NULL,
  local_status  VARCHAR(16)  NULL,
  remote_status VARCHAR(16)  NULL,
  local_amount  DECIMAL(18,2) NULL,
  remote_amount DECIMAL(18,2) NULL,
  local_fee     DECIMAL(18,2) NULL,
  remote_fee    DECIMAL(18,2) NULL,
  resolved      TINYINT      NOT NULL DEFAULT 0,
  resolved_by   BIGINT UNSIGNED NULL,
  resolved_at   DATETIME     NULL,
  resolve_note  VARCHAR(500) NULL,
  created_at    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  KEY idx_batch (batch_id),
  KEY idx_platform_order (platform_order_no)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 3. Per-merchant daily reconciliation switch (default OFF) + optional alert callback.
--    Separate ALTER per column so a pre-existing column (errno 1060, skipped by the
--    runner) never suppresses the other column being added.
ALTER TABLE gateway_merchants ADD COLUMN daily_recon_enabled TINYINT NOT NULL DEFAULT 0;
ALTER TABLE gateway_merchants ADD COLUMN recon_alert_url VARCHAR(255) NULL;
