-- USDT topup support migration
-- Run after migrate-topup-gpo-link.sql and migrate-merchant-topup-status-enum.sql

ALTER TABLE gateway_merchants
  ADD COLUMN usdt_address VARCHAR(100) NULL COMMENT 'TRC20 USDT deposit address' AFTER ip_whitelist;

ALTER TABLE gateway_merchant_topups
  ADD COLUMN payment_method VARCHAR(20)   NOT NULL DEFAULT 'PHP' COMMENT 'PHP or USDT' AFTER remark,
  ADD COLUMN usdt_amount    DECIMAL(20,8) NULL     COMMENT 'USDT amount to send'     AFTER payment_method,
  ADD COLUMN usdt_rate      DECIMAL(10,4) NULL     COMMENT 'PHP/USDT rate at order time' AFTER usdt_amount,
  ADD COLUMN usdt_tx_hash   VARCHAR(100)  NULL     COMMENT 'Confirmed TRC20 tx hash' AFTER usdt_rate,
  ADD UNIQUE KEY uq_usdt_tx_hash (usdt_tx_hash);

-- Prevent duplicate pending USDT topups with same amount for same merchant
-- (enforced at application layer; no DB unique index because status changes)
