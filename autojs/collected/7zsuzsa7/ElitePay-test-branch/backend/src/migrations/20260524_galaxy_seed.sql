-- ============================================================
-- 銀河系統 Integration — Seed
-- Created: 2026-05-24
-- ============================================================

INSERT IGNORE INTO gateway_payment_providers
  (code, name, provider_type, status, config_schema, notes)
VALUES (
  'galaxy',
  '銀河系統',
  'both',
  'active',
  JSON_OBJECT(
    'merchant',            '商户号',
    'secretKey',           'MD5签名密钥',
    'baseUrl',             '接口域名（如 https://xxxxx.com）',
    'payoutCallbackUrl',   '代付回调地址（可选）',
    'depositCallbackUrl',  '代收回调地址（可选）'
  ),
  '菲律宾銀河系統 — 支持GCash/Maya/银行转账代收代付，MD5签名，域名可配置'
);
