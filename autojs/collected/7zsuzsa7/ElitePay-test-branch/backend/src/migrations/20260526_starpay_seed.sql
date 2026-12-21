-- ============================================================
-- StarPay (stario.org) Integration — Seed
-- Created: 2026-05-26
-- ============================================================

INSERT IGNORE INTO gateway_payment_providers
  (code, name, provider_type, status, config_schema, notes)
VALUES (
  'starpay',
  'StarPay',
  'both',
  'active',
  JSON_OBJECT(
    'baseUrl',             '接口域名（如 https://pay.stario.org）',
    'merid',               '商户号',
    'apiKey',              'MD5签名密钥',
    'payoutCallbackUrl',   '代付回调地址',
    'depositCallbackUrl',  '代收回调地址'
  ),
  'StarPay (stario.org) — 支持GCash/Maya代收代付，MD5签名，URL编码排序，域名可配置'
);
