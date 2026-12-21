-- Patch: add missing columns to gateway_payment_orders
-- Run this if the table was created before the full schema was applied.

ALTER TABLE gateway_payment_orders
  ADD COLUMN IF NOT EXISTS payment_method    VARCHAR(32)   NULL AFTER currency,
  ADD COLUMN IF NOT EXISTS provider_code     VARCHAR(32)   NULL AFTER notify_url,
  ADD COLUMN IF NOT EXISTS provider_order_id VARCHAR(128)  NULL AFTER provider_code,
  ADD COLUMN IF NOT EXISTS pay_url           VARCHAR(1000) NULL AFTER provider_order_id,
  ADD COLUMN IF NOT EXISTS provider_notify_url VARCHAR(500) NULL AFTER pay_url,
  ADD COLUMN IF NOT EXISTS fee_rule_id       BIGINT UNSIGNED NULL AFTER extra_json,
  ADD COLUMN IF NOT EXISTS remark            VARCHAR(500)  NULL AFTER fee_rule_id;
