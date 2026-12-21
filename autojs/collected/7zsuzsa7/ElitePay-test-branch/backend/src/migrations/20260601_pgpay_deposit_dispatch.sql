-- ============================================================
-- PGPay Auto-dispatch — schema additions
-- Created: 2026-06-01
--
-- Adds provider tracking columns to gateway_payment_orders so
-- deposit orders can store the PGPay pay_url and order reference.
-- gateway_payout_tasks already has provider_code / provider_order_id
-- from the Beidou migration (20260524_beidou_seed.sql).
-- ============================================================

ALTER TABLE gateway_payment_orders
  ADD COLUMN IF NOT EXISTS payment_method   VARCHAR(50)   NULL
    COMMENT 'Payment method passed to upstream provider (e.g. GCASH, MAYA)'
    AFTER currency,
  ADD COLUMN IF NOT EXISTS provider_code    VARCHAR(50)   NULL
    COMMENT 'Which provider processed this order (e.g. pgpay)'
    AFTER payment_method,
  ADD COLUMN IF NOT EXISTS provider_order_id VARCHAR(128) NULL
    COMMENT 'Provider-side order ID (platformOrderNo from PGPay)'
    AFTER provider_code,
  ADD COLUMN IF NOT EXISTS pay_url          VARCHAR(1000) NULL
    COMMENT 'Checkout URL returned by provider for customer redirect'
    AFTER provider_order_id;
