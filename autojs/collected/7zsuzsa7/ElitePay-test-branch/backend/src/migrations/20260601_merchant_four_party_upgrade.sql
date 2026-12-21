-- ============================================================
-- gateway_payout_tasks: add missing operational columns
ALTER TABLE gateway_payout_tasks
  ADD COLUMN IF NOT EXISTS payment_method   VARCHAR(50)  NULL COMMENT 'GCASH|MAYA|BANK' AFTER payout_bank_name,
  ADD COLUMN IF NOT EXISTS payout_channel   VARCHAR(50)  NULL COMMENT 'gcash|maya|bank — channel for dispatch' AFTER payment_method,
  ADD COLUMN IF NOT EXISTS currency         CHAR(3)      NULL DEFAULT 'PHP' AFTER amount,
  ADD COLUMN IF NOT EXISTS notify_url       VARCHAR(500) NULL COMMENT 'merchant callback URL for this task' AFTER remark,
  ADD COLUMN IF NOT EXISTS callback_status  VARCHAR(20)  NULL DEFAULT 'pending' AFTER notify_url,
  ADD COLUMN IF NOT EXISTS callback_attempts INT         NOT NULL DEFAULT 0 AFTER callback_status;

-- ============================================================
-- Merchant Four-Party Upgrade
-- 2026-06-01
--
-- Remove merchant_type binary model (topup_fee | payout_fee).
-- Merchants now support both deposit (代收) and payout (代付)
-- independently, controlled by deposit_enabled / payout_enabled.
-- fee_rate stays as deposit fee rate; payout_fee_rate stays.
-- ============================================================

-- Make merchant_type nullable (deprecated, kept for backward compat)
ALTER TABLE gateway_merchants
  MODIFY COLUMN merchant_type ENUM('topup_fee','payout_fee') NULL DEFAULT NULL
    COMMENT 'Deprecated — use deposit_enabled / payout_enabled instead';

-- Add deposit / payout service toggles
ALTER TABLE gateway_merchants
  ADD COLUMN IF NOT EXISTS deposit_enabled TINYINT(1) NOT NULL DEFAULT 1
    COMMENT '是否开启代收服务' AFTER payout_fee_rate,
  ADD COLUMN IF NOT EXISTS payout_enabled  TINYINT(1) NOT NULL DEFAULT 1
    COMMENT '是否开启代付服务' AFTER deposit_enabled;

-- Backfill: all existing merchants get both services enabled
UPDATE gateway_merchants SET deposit_enabled = 1, payout_enabled = 1
  WHERE deposit_enabled IS NULL OR payout_enabled IS NULL;

-- Add gateway_merchant_payment_orders table for deposit orders
CREATE TABLE IF NOT EXISTS gateway_payment_orders (
  id                  BIGINT UNSIGNED  NOT NULL AUTO_INCREMENT,
  order_no            VARCHAR(64)      NOT NULL COMMENT '平台订单号',
  merchant_id         BIGINT UNSIGNED  NOT NULL,
  merchant_order_no   VARCHAR(120)     NOT NULL,
  provider_code       VARCHAR(50)      NULL COMMENT '渠道提供商',
  provider_order_id   VARCHAR(128)     NULL COMMENT '渠道侧订单号',
  currency            CHAR(3)          NOT NULL DEFAULT 'PHP',
  payment_method      VARCHAR(50)      NULL COMMENT 'GCASH|MAYA|BANK',
  amount              DECIMAL(18,2)    NOT NULL,
  merchant_fee        DECIMAL(18,2)    NOT NULL DEFAULT 0.00,
  net_amount          DECIMAL(18,2)    NOT NULL DEFAULT 0.00 COMMENT '实际到账金额',
  payer_name          VARCHAR(160)     NULL,
  payer_account       VARCHAR(180)     NULL,
  pay_url             VARCHAR(2000)    NULL COMMENT '收款页面URL',
  callback_url        VARCHAR(500)     NULL,
  status              ENUM('pending','processing','success','failed','expired','cancelled')
                        NOT NULL DEFAULT 'pending',
  remark              VARCHAR(500)     NULL,
  raw_request         JSON             NULL,
  raw_response        JSON             NULL,
  raw_callback        JSON             NULL,
  success_at          DATETIME         NULL,
  failed_at           DATETIME         NULL,
  expired_at          DATETIME         NULL,
  created_at          DATETIME         NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at          DATETIME         NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  UNIQUE KEY uk_order_no (order_no),
  UNIQUE KEY uk_merchant_order (merchant_id, merchant_order_no),
  KEY idx_status (status),
  KEY idx_merchant (merchant_id, created_at),
  KEY idx_created (created_at),
  CONSTRAINT fk_gpo_merchant FOREIGN KEY (merchant_id) REFERENCES gateway_merchants(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
