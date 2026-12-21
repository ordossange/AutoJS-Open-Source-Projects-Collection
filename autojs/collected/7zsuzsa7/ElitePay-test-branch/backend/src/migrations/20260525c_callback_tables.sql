-- Callback tracking columns and tables (2026-05-25)
-- Adds: callback_status / callback_attempts / last_callback_at to both task tables
-- Creates: gateway_payout_callbacks, gateway_callbacks

-- 1. Payout task callback tracking
ALTER TABLE gateway_payout_tasks
  ADD COLUMN IF NOT EXISTS callback_status
    ENUM('pending','success','failed') NOT NULL DEFAULT 'pending'
    COMMENT 'pending = not yet sent or last attempt failed; success = ACKed; failed = exhausted retries',
  ADD COLUMN IF NOT EXISTS callback_attempts INT NOT NULL DEFAULT 0,
  ADD COLUMN IF NOT EXISTS last_callback_at  DATETIME NULL;

-- 2. Payment order callback tracking
ALTER TABLE gateway_payment_orders
  ADD COLUMN IF NOT EXISTS callback_status
    ENUM('pending','success','failed') NOT NULL DEFAULT 'pending',
  ADD COLUMN IF NOT EXISTS callback_attempts INT NOT NULL DEFAULT 0,
  ADD COLUMN IF NOT EXISTS last_callback_at  DATETIME NULL;

-- 3. Payout task callback log (one row per attempt)
CREATE TABLE IF NOT EXISTS gateway_payout_callbacks (
  id              BIGINT       NOT NULL AUTO_INCREMENT,
  task_id         BIGINT       NOT NULL,
  task_no         VARCHAR(64)  NOT NULL,
  notify_url      VARCHAR(500) NOT NULL,
  payload_json    TEXT         NULL,
  response_status INT          NULL,
  response_body   VARCHAR(500) NULL,
  success         TINYINT(1)   NOT NULL DEFAULT 0,
  error_message   VARCHAR(300) NULL,
  created_at      DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  KEY idx_task_id  (task_id),
  KEY idx_task_no  (task_no),
  KEY idx_success  (success, created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4
  COMMENT='Per-attempt log for payout merchant callbacks';

-- 4. Payment order callback log
CREATE TABLE IF NOT EXISTS gateway_callbacks (
  id              BIGINT       NOT NULL AUTO_INCREMENT,
  order_id        BIGINT       NOT NULL,
  merchant_id     BIGINT       NOT NULL,
  order_no        VARCHAR(64)  NOT NULL,
  notify_url      VARCHAR(500) NOT NULL,
  request_body    TEXT         NULL,
  response_status INT          NULL,
  response_body   VARCHAR(2000) NULL,
  success         TINYINT(1)   NOT NULL DEFAULT 0,
  error_message   VARCHAR(300) NULL,
  created_at      DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  KEY idx_order_id   (order_id),
  KEY idx_merchant   (merchant_id),
  KEY idx_order_no   (order_no)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4
  COMMENT='Per-attempt log for payment order merchant callbacks';
