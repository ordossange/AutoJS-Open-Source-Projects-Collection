-- ============================================================
-- EZPayTechs Platform API Integration — Seed
-- Created: 2026-08-18
-- ============================================================

INSERT IGNORE INTO gateway_payment_providers
  (code, name, provider_type, status, config_schema, notes)
VALUES (
  'ezpay',
  'EZPayTechs',
  'both',
  'active',
  JSON_OBJECT(
    'baseUrl',            'EZPay API 域名，例如 https://api.ezpaytechs.com',
    'appId',              'EZPay 分配的 App ID',
    'privateKey',         '商户 RSA 私钥，支持 PKCS8 PEM 或 Base64 内容',
    'platformPublicKey',  'EZPay Platform RSA 公钥，用于验证回调',
    'countryCode',        '国家代码，默认 PH',
    'currency',           '币种，默认 PHP',
    'channelCode',        '默认代收渠道，建议 PH_QRPH_DYNAMIC(实测GCash扫码可用)',
    'channels',           '代收渠道映射(实测):{"GCASH":"PH_QRPH_DYNAMIC","MAYA":"PH_PAYMAYA_URL","GRABPAY":"PH_GRABPAY_URL","COINS":"PH_COINS_URL","QRPH":"PH_QRPH_DYNAMIC"}',
    'payoutCallbackUrl',  '代付回调地址，建议 https://当前域名/api/internal/ezpay/payout-callback',
    'depositCallbackUrl', '代收回调地址，建议 https://当前域名/api/internal/ezpay/deposit-callback'
  ),
  'EZPayTechs Platform API — Philippines payin/payout via RSA SHA256 signed param envelope'
);
