CREATE TABLE IF NOT EXISTS gateway_api_docs (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(255) NOT NULL,
  slug VARCHAR(120) NOT NULL,
  version VARCHAR(50) NOT NULL DEFAULT '1.0.0',
  content_markdown LONGTEXT NOT NULL,
  status ENUM('draft','published') NOT NULL DEFAULT 'draft',
  published_at DATETIME NULL,
  created_by BIGINT NULL,
  updated_by BIGINT NULL,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uk_gateway_api_docs_slug (slug),
  KEY idx_gateway_api_docs_status (status),
  KEY idx_gateway_api_docs_published_at (published_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO gateway_api_docs (
  title, slug, version, content_markdown, status, published_at, created_by, updated_by
) VALUES (
  'ElitePay API Documentation',
  'elitepay8-gateway-api',
  '1.0.0',
  '# ElitePay API Documentation

## 1. Overview
ElitePay provides merchant payment APIs for creating payment orders, querying order status, receiving callbacks, and managing merchant balance.

## 2. Environment
Production API Base URL:
`https://api.elitepay8.com`

Sandbox API Base URL:
`https://api-test.elitepay8.com`

Request method:
`POST`

Content-Type:
`application/json`

## 3. Common Request Parameters

| Field | Required | Type | Description |
|---|---|---|---|
| api_key | Yes | string | Merchant API Key |
| merchant_order_no | Yes | string | Unique merchant order number |
| amount | Yes | decimal | Order amount, two decimal places |
| currency | Yes | string | Currency, e.g. PHP |
| notify_url | No | string | Merchant callback URL |
| timestamp | Yes | integer | Unix timestamp in seconds |
| nonce | Yes | string | Random string, 8-64 chars, must be unique within 10 minutes |
| sign | Yes | string | HMAC-SHA256 signature |

## 4. Signature Rules

ElitePay uses HMAC-SHA256.

Steps:
1. Remove the sign field.
2. Remove fields with null or empty string values.
3. Sort all remaining fields by key in ascending ASCII order.
4. Join as key=value with & separator.
5. Use the merchant api_secret as the HMAC-SHA256 key.
6. Output lowercase hex string.

Example canonical string:
`amount=1000.00&api_key=YOUR_API_KEY&currency=PHP&merchant_order_no=ORD202605200001&nonce=RANDOM123456&timestamp=1779200000`

Signature:
`sign = HMAC_SHA256(canonical_string, api_secret)`

## 5. Balance Query

Endpoint:
`POST /api/v1/balance/query`

Request:
```json
{
  "api_key": "YOUR_API_KEY",
  "timestamp": 1779200000,
  "sign": "YOUR_SIGN"
}
```

Response:
```json
{
  "ok": true,
  "message": "ok",
  "data": {
    "currency": "PHP",
    "available_balance": "10000.00",
    "frozen_balance": "500.00",
    "total_balance": "10500.00"
  }
}
```

## 6. Create Payment Order

Endpoint:
`POST /api/v1/payment/create`

Request:
```json
{
  "api_key": "YOUR_API_KEY",
  "merchant_order_no": "ORD202605200001",
  "amount": "1000.00",
  "currency": "PHP",
  "payment_method": "GCASH",
  "notify_url": "https://merchant.example.com/payment/callback",
  "remark": "test order",
  "timestamp": 1779200000,
  "nonce": "RANDOM123456",
  "sign": "YOUR_SIGN"
}
```

Response:
```json
{
  "ok": true,
  "message": "ok",
  "data": {
    "gateway_order_no": "PGO202605200001",
    "merchant_order_no": "ORD202605200001",
    "amount": "1000.00",
    "fee_amount": "20.00",
    "net_amount": "980.00",
    "currency": "PHP",
    "payment_method": "GCASH",
    "status": "pending",
    "pay_url": "https://pay.pgpay.net/pay/xxxxxxxx",
    "expire_at": "2026-06-01 12:30:00",
    "created_at": "2026-05-20 12:00:00"
  }
}
```

Use `payment_method` to select the channel, for example `GCASH` or `MAYA`. If omitted, the default is `GCASH`.

This API returns `pay_url`. Redirect the payer to this URL. QR content, when provided by the upstream channel, is displayed on the hosted payment page rather than returned as a separate `qrContent` field by this Gateway API.

## 7. Query Payment Order

Endpoint:
`POST /api/v1/payment/query`

Request:
```json
{
  "api_key": "YOUR_API_KEY",
  "merchant_order_no": "ORD202605200001",
  "timestamp": 1779200000,
  "sign": "YOUR_SIGN"
}
```

Response:
```json
{
  "ok": true,
  "message": "ok",
  "data": {
    "gateway_order_no": "PGO202605200001",
    "merchant_order_no": "ORD202605200001",
    "amount": "1000.00",
    "fee_amount": "20.00",
    "net_amount": "980.00",
    "currency": "PHP",
    "status": "success",
    "paid_at": "2026-05-20 12:05:00",
    "callback_status": "success"
  }
}
```

## 8. Payment Callback

ElitePay will send payment result notifications to the merchant notify_url using HTTP POST with JSON body.

Callback fields:

| Field | Type | Description |
|---|---|---|
| api_key | string | Merchant API Key |
| gateway_order_no | string | ElitePay order number |
| merchant_order_no | string | Merchant order number |
| amount | decimal | Order amount |
| fee_amount | decimal | Fee amount |
| net_amount | decimal | Net amount credited to merchant |
| currency | string | Currency |
| status | string | Order status |
| paid_at | string | Payment time |
| timestamp | integer | Unix timestamp |
| sign | string | Signature |

Callback example:
```json
{
  "api_key": "YOUR_API_KEY",
  "gateway_order_no": "PGO202605200001",
  "merchant_order_no": "ORD202605200001",
  "amount": "1000.00",
  "fee_amount": "20.00",
  "net_amount": "980.00",
  "currency": "PHP",
  "status": "success",
  "paid_at": "2026-05-20 12:05:00",
  "timestamp": 1779200300,
  "sign": "CALLBACK_SIGN"
}
```

Merchant response:
`success`

Or:
```json
{
  "ok": true
}
```

## 9. Callback Retry Rules

If the merchant does not return success or {"ok":true}, ElitePay will retry callback.

Recommended retry schedule:
1. 10 seconds
2. 30 seconds
3. 1 minute
4. 5 minutes
5. 10 minutes
6. 30 minutes
7. 1 hour
8. 4 hours

## 10. Order Status

| Status | Description |
|---|---|
| pending | Order created, waiting for payment |
| processing | Processing |
| success | Payment successful |
| failed | Payment failed |
| cancelled | Cancelled |
| expired | Expired |

## 11. Error Codes

| HTTP Code | Description |
|---|---|
| 400 | Invalid request |
| 401 | Invalid API key or signature |
| 403 | Merchant disabled or IP not allowed |
| 404 | Order not found |
| 409 | Duplicate merchant_order_no |
| 500 | System error |

## 12. Create Payout Order

Coming Soon.

## 13. Query Payout Order

Coming Soon.

## 14. Bank Codes

Coming Soon.

## 15. Example curl

Create payment:
```bash
curl -X POST https://api.elitepay8.com/api/v1/payment/create \
  -H 'Content-Type: application/json' \
  -d '{
    "api_key": "YOUR_API_KEY",
    "merchant_order_no": "ORD202605200001",
    "amount": "1000.00",
    "currency": "PHP",
    "notify_url": "https://merchant.example.com/payment/callback",
    "timestamp": 1779200000,
    "sign": "YOUR_SIGN"
  }'
```

Query payment:
```bash
curl -X POST https://api.elitepay8.com/api/v1/payment/query \
  -H 'Content-Type: application/json' \
  -d '{
    "api_key": "YOUR_API_KEY",
    "merchant_order_no": "ORD202605200001",
    "timestamp": 1779200000,
    "sign": "YOUR_SIGN"
  }'
```

## 16. JavaScript Signature Example

```js
const crypto = require('crypto');

function sign(params, secret) {
  const canonical = Object.keys(params)
    .filter((key) => key !== 'sign' && params[key] !== undefined && params[key] !== null && params[key] !== '')
    .sort()
    .map((key) => `${key}=${params[key]}`)
    .join('&');

  return crypto
    .createHmac('sha256', secret)
    .update(canonical)
    .digest('hex');
}
```

## 17. PHP Signature Example

```php
function elitepay8_sign($params, $secret) {
    unset($params['sign']);
    ksort($params);
    $pairs = [];
    foreach ($params as $key => $value) {
        if ($value === null || $value === '') {
            continue;
        }
        $pairs[] = $key . '=' . $value;
    }
    $canonical = implode('&', $pairs);
    return hash_hmac('sha256', $canonical, $secret);
}
```
',
  'published',
  NOW(),
  NULL,
  NULL
) ON DUPLICATE KEY UPDATE
  title = VALUES(title),
  version = VALUES(version),
  content_markdown = VALUES(content_markdown),
  status = VALUES(status),
  published_at = VALUES(published_at),
  updated_at = CURRENT_TIMESTAMP;
