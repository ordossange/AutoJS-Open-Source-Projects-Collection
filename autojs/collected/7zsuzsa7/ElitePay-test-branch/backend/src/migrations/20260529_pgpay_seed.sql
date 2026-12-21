-- ============================================================
-- PGPay / GlobalPay Merchant API Integration — Seed
-- Created: 2026-05-29
-- ============================================================

INSERT IGNORE INTO gateway_payment_providers
  (code, name, provider_type, status, config_schema, notes)
VALUES (
  'pgpay',
  'PGPay',
  'both',
  'active',
  JSON_OBJECT(
    'baseUrl',             'PGPay接口域名（如 https://pgpay.net）',
    'apiKey',              '商户API Key',
    'apiSecret',           '商户API Secret（HMAC-SHA256签名密钥）',
    'countryCode',         '国家代码（可选，默认 PH）',
    'currency',            '币种（可选，默认 PHP）',
    'payoutCallbackUrl',   '代付回调地址（建议 https://当前域名/api/internal/pgpay/payout-callback）',
    'depositCallbackUrl',  '代收回调地址（建议 https://当前域名/api/internal/pgpay/deposit-callback）'
  ),
  'PGPay / GlobalPay merchant API — HMAC-SHA256 headers, supports payin/payout through unified merchant endpoints'
);
