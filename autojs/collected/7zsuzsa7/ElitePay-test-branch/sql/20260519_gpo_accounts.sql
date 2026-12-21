-- PayGPO Gateway: GPO Accounts resource
-- Run once: mysql -u root gpo_payout_gateway < sql/20260519_gpo_accounts.sql
--
-- Field naming aligned with GPO Management:
--   gpo_code       ← gpo_accounts.gpo_name
--   retailer_id    ← gpo_account_progress.retailer_id
--   login_mobile_no← gpo_account_progress.mobile_number

CREATE TABLE IF NOT EXISTS gateway_gpo_accounts (
  id                     BIGINT UNSIGNED  NOT NULL AUTO_INCREMENT,
  gpo_code               VARCHAR(100)     NOT NULL COMMENT 'Unique GPO identifier (gpo_name in GPO Management)',
  retailer_id            VARCHAR(100)     NULL     COMMENT 'Retailer ID (retailer_id in gpo_account_progress)',
  login_mobile_no        VARCHAR(30)      NULL     COMMENT 'Login mobile number (mobile_number in gpo_account_progress)',
  mpin_encrypted         VARCHAR(512)     NULL     COMMENT 'AES-256-CBC encrypted MPIN',
  status                 VARCHAR(20)      NOT NULL DEFAULT 'active' COMMENT 'active | disabled | suspended',
  remark                 VARCHAR(255)     NULL,
  -- Payout control
  daily_order_limit      INT UNSIGNED     NOT NULL DEFAULT 50,
  daily_amount_limit     DECIMAL(18,2)    NOT NULL DEFAULT 50000.00,
  used_order_count_today INT UNSIGNED     NOT NULL DEFAULT 0,
  used_amount_today      DECIMAL(18,2)    NOT NULL DEFAULT 0.00,
  min_order_amount       DECIMAL(18,2)    NOT NULL DEFAULT 10.00,
  max_order_amount       DECIMAL(18,2)    NOT NULL DEFAULT 5000.00,
  work_start_time        TIME             NULL     DEFAULT '08:00:00',
  work_end_time          TIME             NULL     DEFAULT '22:00:00',
  timezone               VARCHAR(64)      NOT NULL DEFAULT 'Asia/Manila',
  last_used_at           DATETIME         NULL,
  last_reset_date        DATE             NULL,
  created_at             DATETIME         NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at             DATETIME         NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  UNIQUE KEY uk_gpo_code (gpo_code),
  INDEX idx_status (status),
  INDEX idx_retailer_id (retailer_id),
  INDEX idx_login_mobile (login_mobile_no)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Remove MPIN from cloud_phone_bindings; MPIN now lives in gateway_gpo_accounts.mpin_encrypted
ALTER TABLE cloud_phone_bindings DROP COLUMN mpin_encrypted;
