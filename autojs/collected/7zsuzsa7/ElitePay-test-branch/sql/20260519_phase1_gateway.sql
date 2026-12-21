-- PayGPO Gateway — Phase 1 migration
-- 2026-05-19

USE gpo_payout_gateway;

-- ── 1. Enhance gateway_merchants ──────────────────────────────────────────────

ALTER TABLE gateway_merchants
  ADD COLUMN api_secret    VARCHAR(128)  NULL         AFTER api_key,
  ADD COLUMN fee_rate      DECIMAL(6,4)  NOT NULL DEFAULT 0.0000 AFTER api_secret,
  ADD COLUMN currency      VARCHAR(16)   NOT NULL DEFAULT 'PHP'  AFTER fee_rate,
  ADD COLUMN notify_url    VARCHAR(500)  NULL         AFTER callback_url,
  ADD COLUMN ip_whitelist  TEXT          NULL         AFTER notify_url;

-- ── 2. gateway_admin_login_logs ───────────────────────────────────────────────

CREATE TABLE IF NOT EXISTS gateway_admin_login_logs (
  id              BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  admin_user_id   BIGINT UNSIGNED NULL,
  username        VARCHAR(80)  NOT NULL,
  ip              VARCHAR(64)  NULL,
  user_agent      VARCHAR(500) NULL,
  success         TINYINT(1)   NOT NULL DEFAULT 0,
  fail_reason     VARCHAR(255) NULL,
  created_at      DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_admin_user_id (admin_user_id),
  INDEX idx_created_at    (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ── 3. gateway_merchant_users ─────────────────────────────────────────────────

CREATE TABLE IF NOT EXISTS gateway_merchant_users (
  id             BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  merchant_id    BIGINT UNSIGNED NOT NULL,
  username       VARCHAR(80)  NOT NULL,
  password_hash  VARCHAR(255) NOT NULL,
  role           ENUM('owner','staff') NOT NULL DEFAULT 'staff',
  status         ENUM('active','disabled') NOT NULL DEFAULT 'active',
  last_login_at  DATETIME NULL,
  created_at     DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at     DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uk_username (username),
  INDEX idx_merchant_id  (merchant_id),
  INDEX idx_status       (status),
  CONSTRAINT fk_muser_merchant
    FOREIGN KEY (merchant_id) REFERENCES gateway_merchants(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ── 4. gateway_merchant_login_logs ───────────────────────────────────────────

CREATE TABLE IF NOT EXISTS gateway_merchant_login_logs (
  id               BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  merchant_user_id BIGINT UNSIGNED NULL,
  merchant_id      BIGINT UNSIGNED NULL,
  username         VARCHAR(80)  NOT NULL,
  ip               VARCHAR(64)  NULL,
  user_agent       VARCHAR(500) NULL,
  success          TINYINT(1)   NOT NULL DEFAULT 0,
  fail_reason      VARCHAR(255) NULL,
  created_at       DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_merchant_id (merchant_id),
  INDEX idx_created_at  (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ── 5. gateway_merchant_balances ──────────────────────────────────────────────

CREATE TABLE IF NOT EXISTS gateway_merchant_balances (
  id                BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  merchant_id       BIGINT UNSIGNED NOT NULL,
  currency          VARCHAR(16) NOT NULL DEFAULT 'PHP',
  available_balance DECIMAL(18,2) NOT NULL DEFAULT 0.00,
  frozen_balance    DECIMAL(18,2) NOT NULL DEFAULT 0.00,
  updated_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uk_merchant_currency (merchant_id, currency),
  CONSTRAINT fk_balance_merchant
    FOREIGN KEY (merchant_id) REFERENCES gateway_merchants(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ── 6. gateway_merchant_balance_logs ─────────────────────────────────────────

CREATE TABLE IF NOT EXISTS gateway_merchant_balance_logs (
  id             BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  merchant_id    BIGINT UNSIGNED NOT NULL,
  currency       VARCHAR(16)   NOT NULL DEFAULT 'PHP',
  change_type    ENUM('topup','payout','fee','adjustment','freeze','unfreeze') NOT NULL,
  amount         DECIMAL(18,2) NOT NULL,
  balance_before DECIMAL(18,2) NOT NULL,
  balance_after  DECIMAL(18,2) NOT NULL,
  ref_type       VARCHAR(64)   NULL,
  ref_id         BIGINT UNSIGNED NULL,
  ref_no         VARCHAR(128)  NULL,
  remark         VARCHAR(500)  NULL,
  created_at     DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_merchant_id (merchant_id, created_at),
  INDEX idx_ref         (ref_type, ref_id),
  CONSTRAINT fk_bal_log_merchant
    FOREIGN KEY (merchant_id) REFERENCES gateway_merchants(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ── 7. gateway_merchant_topups ────────────────────────────────────────────────

CREATE TABLE IF NOT EXISTS gateway_merchant_topups (
  id                       BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  topup_no                 VARCHAR(64)   NOT NULL,
  merchant_id              BIGINT UNSIGNED NOT NULL,
  amount                   DECIMAL(18,2) NOT NULL,
  currency                 VARCHAR(16)   NOT NULL DEFAULT 'PHP',
  status                   ENUM('pending','waiting_payment','paid_submitted','success','failed','cancelled','expired')
                             NOT NULL DEFAULT 'pending',
  assigned_bank_account_id BIGINT UNSIGNED NULL,
  assigned_bank_name       VARCHAR(160)  NULL,
  assigned_account_name    VARCHAR(160)  NULL,
  assigned_account_no      VARCHAR(180)  NULL,
  assigned_receiver_phone  VARCHAR(64)   NULL,
  payment_proof_url        VARCHAR(500)  NULL,
  merchant_paid_at         DATETIME NULL,
  paid_submitted_at        DATETIME NULL,
  confirmed_by             BIGINT UNSIGNED NULL,
  confirmed_at             DATETIME NULL,
  completed_at             DATETIME NULL,
  expire_at                DATETIME NULL,
  remark                   VARCHAR(500)  NULL,
  created_at               DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at               DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uk_topup_no    (topup_no),
  INDEX idx_merchant_status (merchant_id, status),
  INDEX idx_status          (status),
  INDEX idx_expire_at       (expire_at),
  CONSTRAINT fk_topup_merchant
    FOREIGN KEY (merchant_id) REFERENCES gateway_merchants(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ── 8. gateway_payment_orders ─────────────────────────────────────────────────

CREATE TABLE IF NOT EXISTS gateway_payment_orders (
  id                BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  order_no          VARCHAR(64)   NOT NULL,
  merchant_id       BIGINT UNSIGNED NOT NULL,
  merchant_order_no VARCHAR(120)  NOT NULL,
  amount            DECIMAL(18,2) NOT NULL,
  fee_amount        DECIMAL(18,2) NOT NULL DEFAULT 0.00,
  net_amount        DECIMAL(18,2) NOT NULL DEFAULT 0.00,
  currency          VARCHAR(16)   NOT NULL DEFAULT 'PHP',
  payer_name        VARCHAR(160)  NULL,
  payer_mobile      VARCHAR(64)   NULL,
  payer_email       VARCHAR(255)  NULL,
  status            ENUM('pending','processing','success','failed','cancelled','expired')
                      NOT NULL DEFAULT 'pending',
  notify_url        VARCHAR(500)  NULL,
  receipt_no        VARCHAR(128)  NULL,
  callback_status   ENUM('pending','success','failed') NOT NULL DEFAULT 'pending',
  callback_attempts INT           NOT NULL DEFAULT 0,
  last_callback_at  DATETIME NULL,
  expire_at         DATETIME NULL,
  completed_at      DATETIME NULL,
  remark            VARCHAR(500)  NULL,
  extra_json        JSON          NULL,
  created_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uk_order_no       (order_no),
  UNIQUE KEY uk_merchant_order (merchant_id, merchant_order_no),
  INDEX idx_merchant_status    (merchant_id, status),
  INDEX idx_status             (status),
  INDEX idx_callback_status    (callback_status),
  INDEX idx_expire_at          (expire_at),
  CONSTRAINT fk_pay_order_merchant
    FOREIGN KEY (merchant_id) REFERENCES gateway_merchants(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ── 9. gateway_callbacks ──────────────────────────────────────────────────────

CREATE TABLE IF NOT EXISTS gateway_callbacks (
  id              BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  order_id        BIGINT UNSIGNED NOT NULL,
  order_no        VARCHAR(64)   NOT NULL,
  merchant_id     BIGINT UNSIGNED NOT NULL,
  notify_url      VARCHAR(500)  NOT NULL,
  request_body    TEXT          NULL,
  response_status INT           NULL,
  response_body   TEXT          NULL,
  error_message   VARCHAR(500)  NULL,
  success         TINYINT(1)    NOT NULL DEFAULT 0,
  created_at      DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_order_id    (order_id),
  INDEX idx_merchant_id (merchant_id),
  CONSTRAINT fk_callback_order
    FOREIGN KEY (order_id) REFERENCES gateway_payment_orders(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ── 10. gateway_api_logs ──────────────────────────────────────────────────────

CREATE TABLE IF NOT EXISTS gateway_api_logs (
  id              BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  merchant_id     BIGINT UNSIGNED NULL,
  path            VARCHAR(255)  NOT NULL,
  method          VARCHAR(16)   NOT NULL,
  request_body    TEXT          NULL,
  response_status INT           NULL,
  response_body   TEXT          NULL,
  ip              VARCHAR(64)   NULL,
  latency_ms      INT           NULL,
  created_at      DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_merchant_id (merchant_id, created_at),
  INDEX idx_created_at  (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ── Seed balance rows for existing merchants ──────────────────────────────────

INSERT IGNORE INTO gateway_merchant_balances (merchant_id, currency)
SELECT id, COALESCE(currency, 'PHP') FROM gateway_merchants;
