-- ============================================================
-- Gateway API Fixes — 2026-06-01
--
-- 1. Add missing columns to gateway_payment_orders
-- 2. Create gateway_payout_callbacks (for payout callback log)
-- 3. Create gateway_api_nonces (for request anti-replay)
-- ============================================================

-- 1. gateway_payment_orders: add columns written by payment.routes.js
ALTER TABLE gateway_payment_orders
  ADD COLUMN IF NOT EXISTS payment_method    VARCHAR(50)   NULL              AFTER currency,
  ADD COLUMN IF NOT EXISTS provider_code     VARCHAR(50)   NULL              AFTER payment_method,
  ADD COLUMN IF NOT EXISTS provider_order_id VARCHAR(128)  NULL              AFTER provider_code,
  ADD COLUMN IF NOT EXISTS pay_url           VARCHAR(2000) NULL              AFTER provider_order_id;

-- 2. Payout callback log (mirrors gateway_callbacks but payout-specific)
CREATE TABLE IF NOT EXISTS gateway_payout_callbacks (
  id              BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  task_id         BIGINT UNSIGNED NOT NULL,
  task_no         VARCHAR(64)     NOT NULL,
  notify_url      VARCHAR(500)    NOT NULL,
  payload_json    TEXT            NULL,
  response_status INT             NULL,
  response_body   TEXT            NULL,
  success         TINYINT(1)      NOT NULL DEFAULT 0,
  error_message   VARCHAR(500)    NULL,
  created_at      DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  KEY idx_task (task_id),
  KEY idx_task_no (task_no)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 3. API nonce table for replay prevention (TTL managed by application)
CREATE TABLE IF NOT EXISTS gateway_api_nonces (
  nonce      VARCHAR(64) NOT NULL,
  expire_at  DATETIME    NOT NULL,
  PRIMARY KEY (nonce),
  KEY idx_expire (expire_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
