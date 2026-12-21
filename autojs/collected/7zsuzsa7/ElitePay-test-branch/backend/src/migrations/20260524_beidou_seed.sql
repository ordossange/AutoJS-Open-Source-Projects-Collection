-- ============================================================
-- 北斗支付 Integration — Seed & Schema Additions
-- Created: 2026-05-24
-- ============================================================

-- 1. Add external_id to credentials for fast callback lookup (e.g. Beidou merchantId)
ALTER TABLE gateway_provider_credentials
  ADD COLUMN IF NOT EXISTS external_id VARCHAR(200) NULL
    COMMENT 'Non-sensitive provider-side ID for callback matching (e.g. Beidou merchantId)'
    AFTER label;

-- 2. Add provider_order_id to payout tasks for storing third-party order references
ALTER TABLE gateway_payout_tasks
  ADD COLUMN IF NOT EXISTS provider_code VARCHAR(50) NULL
    COMMENT 'Which provider processed this task (e.g. beidou)'
    AFTER protocol_enabled,
  ADD COLUMN IF NOT EXISTS provider_order_id VARCHAR(200) NULL
    COMMENT 'Third-party provider order ID (e.g. Beidou orderId)'
    AFTER provider_code;

-- Index for fast callback lookup
ALTER TABLE gateway_payout_tasks
  ADD INDEX IF NOT EXISTS idx_provider_order (provider_code, provider_order_id);

ALTER TABLE gateway_provider_credentials
  ADD INDEX IF NOT EXISTS idx_external_id (external_id);

-- 3. Seed 北斗 in payment providers
INSERT IGNORE INTO gateway_payment_providers
  (code, name, provider_type, status, config_schema, notes)
VALUES (
  'beidou',
  '北斗支付',
  'both',
  'active',
  JSON_OBJECT(
    'merchantId',          '商户ID（后台分配）',
    'secretKey',           'MD5签名密钥',
    'payoutCallbackUrl',   '代付回调地址（可选，默认用系统配置）',
    'depositCallbackUrl',  '代收回调地址（可选，默认用系统配置）'
  ),
  '菲律宾北斗支付 https://phapi.paybeidous.com — 支持GCash/Maya代收代付，MD5签名'
);
