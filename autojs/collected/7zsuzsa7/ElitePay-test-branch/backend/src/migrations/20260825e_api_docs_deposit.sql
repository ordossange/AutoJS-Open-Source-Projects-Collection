-- Merchant-facing API documentation for the Deposit (代收 / Cash-In) API.
--
-- Docs are stored in gateway_api_docs (see public/apiDocs.routes.js + DocsView.vue):
-- a single consolidated, published doc keyed by slug 'elitepay-gateway-api' whose
-- content_markdown (EN) / content_markdown_zh (ZH, when the column exists) hold the
-- whole docs site. The public site renders the latest published doc / the doc for a
-- slug. To keep the Deposit docs on the SAME page as the existing Payout & Top-up
-- sections, this migration APPENDS a Deposit section to that consolidated doc, and,
-- on a fresh environment where the doc does not yet exist, CREATES it.
--
-- Idempotent: the append is guarded by a unique heading marker so re-running the
-- runner never duplicates the section; the create uses ON DUPLICATE KEY UPDATE.
-- The Chinese content is only written when content_markdown_zh exists on this env.

SET @gateway_api_docs_exists := (
  SELECT COUNT(*)
  FROM information_schema.TABLES
  WHERE TABLE_SCHEMA = DATABASE()
    AND TABLE_NAME = 'gateway_api_docs'
);

SET @gateway_api_docs_zh_exists := (
  SELECT COUNT(*)
  FROM information_schema.COLUMNS
  WHERE TABLE_SCHEMA = DATABASE()
    AND TABLE_NAME = 'gateway_api_docs'
    AND COLUMN_NAME = 'content_markdown_zh'
);

SET @dep_slug        := 'elitepay-gateway-api';
SET @dep_slug_legacy := 'paygpo-gateway-api';
SET @dep_title       := 'Elitepay Payment Gateway API';
SET @dep_version     := '1.0.0';
SET @dep_sep         := '\n\n---\n\n';
SET @dep_marker      := '# Deposit (Cash-In) API';
SET @dep_marker_zh   := '# 代收 (Cash-In) API';

SET @dep_en := '# Deposit (Cash-In) API

The Deposit API (代收 / Cash-In) lets your platform collect payments from your end users. You create a deposit order, redirect the customer to the returned checkout page, and receive an asynchronous callback once the payment succeeds. Use the amounts the callback reports to credit the end user on your side.

## Base URL

The Deposit API shares the same base URL and signing scheme as the Payout API. Replace the host with the domain assigned to your account.

```
POST https://<your-gateway-domain>/api/v1/deposit/create
POST https://<your-gateway-domain>/api/v1/deposit/query
```

## Authentication and Signing

Every request is authenticated with your `api_key` and an HMAC-SHA256 signature computed with your `api_secret`. The signing method is identical to the Payout API, so a single implementation works for both.

Common parameters, required in every request:

| Field | Required | Type | Description |
| --- | --- | --- | --- |
| api_key | Yes | string | Your merchant API key |
| timestamp | Yes | integer | Unix timestamp in seconds |
| nonce | Yes | string | Random string, 8-64 chars, must be unique within 10 minutes |
| sign | Yes | string | HMAC-SHA256 signature (see below) |

To compute `sign`:

1. Collect all request parameters except `sign`.
2. Sort the parameter names in ascending ASCII order.
3. Join them as `key=value` pairs separated by `&` (do not URL-encode the values).
4. Compute HMAC-SHA256 over that string using your `api_secret` as the key.
5. Lowercase hex-encode the result and send it as `sign`.

Signature base string example:

```
amount=100.00&api_key=YOUR_API_KEY&currency=PHP&merchant_order_no=ORD202608250001&nonce=RANDOM123456&timestamp=1779200000
```

Requests whose `timestamp` is more than 5 minutes old, or that reuse a `nonce`, are rejected.

## 1. Create Deposit Order

`POST /api/v1/deposit/create`

Creates a deposit (cash-in) order and returns a hosted checkout URL. Redirect your customer to `checkout_url` to complete the payment.

Request body:

| Field | Required | Type | Description |
| --- | --- | --- | --- |
| api_key | Yes | string | Your merchant API key |
| sign | Yes | string | HMAC-SHA256 signature |
| nonce | Yes | string | Unique random string |
| timestamp | Yes | integer | Unix timestamp in seconds |
| merchant_order_no | Yes | string | Your unique order number |
| amount | Yes | string | Order amount, 2 decimal places, e.g. `100.00` |
| currency | No | string | Currency code, default `PHP` |
| notify_url | No | string | URL that receives the async success callback |
| return_url | No | string | URL the checkout page returns the customer to after payment |

Request example:

```
{
  "api_key": "YOUR_API_KEY",
  "sign": "YOUR_SIGN",
  "nonce": "RANDOM123456",
  "timestamp": 1779200000,
  "merchant_order_no": "ORD202608250001",
  "amount": "100.00",
  "currency": "PHP",
  "notify_url": "https://example.com/callbacks/deposit",
  "return_url": "https://example.com/pay/done"
}
```

Response:

| Field | Type | Description |
| --- | --- | --- |
| ok | boolean | `true` on success |
| data.order_no | string | Platform order number |
| data.merchant_order_no | string | Your order number, echoed back |
| data.amount | string | Order amount, e.g. `100.00` |
| data.currency | string | Currency code |
| data.status | string | Order status, `pending` on creation |
| data.checkout_url | string | Hosted payment page; redirect the customer here |

Response example:

```
{
  "ok": true,
  "data": {
    "order_no": "D202608250001ABCDEF",
    "merchant_order_no": "ORD202608250001",
    "amount": "100.00",
    "currency": "PHP",
    "status": "pending",
    "checkout_url": "https://<your-gateway-domain>/checkout/D202608250001ABCDEF"
  }
}
```

Notes:

- The endpoint is idempotent on `(merchant_id, merchant_order_no)`. Repeating the request with identical parameters returns the existing order instead of creating a duplicate.
- Reusing the same `merchant_order_no` with conflicting parameters (for example a different `amount`) returns an error.
- Always redirect the customer to `checkout_url`; that page hosts the payment experience.

## 2. Query Deposit Order

`POST /api/v1/deposit/query`

Returns the current state and settlement figures of a deposit order. Provide either `order_no` or `merchant_order_no` (at least one).

Request body:

| Field | Required | Type | Description |
| --- | --- | --- | --- |
| api_key | Yes | string | Your merchant API key |
| sign | Yes | string | HMAC-SHA256 signature |
| nonce | Yes | string | Unique random string |
| timestamp | Yes | integer | Unix timestamp in seconds |
| order_no | Conditional | string | Platform order number (provide this or merchant_order_no) |
| merchant_order_no | Conditional | string | Your order number (provide this or order_no) |

Response `data` fields:

| Field | Type | Description |
| --- | --- | --- |
| order_no | string | Platform order number |
| merchant_order_no | string | Your order number |
| amount | string | Order amount |
| fee_mode | string | `full_credit` or `fit_balance` (see Fee Modes) |
| cashout_amount | string | Base amount matched for this collection |
| cashout_fee | string | Fee applied to the collection |
| customer_pay_amount | string | Amount the customer actually pays at checkout |
| credited_amount | string | Amount you must credit to the end user (客户上分金额) |
| merchant_fee | string | Platform fee charged to your account |
| settle_amount | string | Net amount added to your platform balance (= credited_amount − merchant_fee) |
| currency | string | Currency code |
| status | string | `pending`, `processing`, `success`, `failed`, `expired`, or `cancelled` |
| paid_at | string | Payment completion time, or `null` if unpaid |

All money fields are strings with 2 decimal places.

Response example:

```
{
  "ok": true,
  "data": {
    "order_no": "D202608250001ABCDEF",
    "merchant_order_no": "ORD202608250001",
    "amount": "100.00",
    "fee_mode": "full_credit",
    "cashout_amount": "100.00",
    "cashout_fee": "2.00",
    "customer_pay_amount": "102.00",
    "credited_amount": "100.00",
    "merchant_fee": "1.00",
    "settle_amount": "99.00",
    "currency": "PHP",
    "status": "success",
    "paid_at": "2026-08-25 14:30:00"
  }
}
```

## 3. Success Callback (Notify)

When a deposit order is paid, the platform sends an asynchronous HTTP `POST` to your `notify_url`. The body is JSON and carries a `sign` field you should verify with the same signing method.

Callback body:

| Field | Type | Description |
| --- | --- | --- |
| merchant_code | string | Your merchant code |
| order_no | string | Platform order number |
| merchant_order_no | string | Your order number |
| amount | string | Order amount |
| fee_mode | string | `full_credit` or `fit_balance` |
| cashout_amount | string | Base amount matched for this collection |
| cashout_fee | string | Fee applied to the collection |
| customer_pay_amount | string | Amount the customer actually paid |
| credited_amount | string | Amount you must credit to the end user (客户上分金额) |
| merchant_fee | string | Platform fee charged to your account |
| settle_amount | string | Net amount added to your platform balance |
| currency | string | Currency code |
| status | string | Always `success` for this callback |
| paid_at | string | Payment completion time |
| sign | string | HMAC-SHA256 signature of the callback body |

Callback example:

```
{
  "merchant_code": "M10001",
  "order_no": "D202608250001ABCDEF",
  "merchant_order_no": "ORD202608250001",
  "amount": "100.00",
  "fee_mode": "full_credit",
  "cashout_amount": "100.00",
  "cashout_fee": "2.00",
  "customer_pay_amount": "102.00",
  "credited_amount": "100.00",
  "merchant_fee": "1.00",
  "settle_amount": "99.00",
  "currency": "PHP",
  "status": "success",
  "paid_at": "2026-08-25 14:30:00",
  "sign": "SIGNATURE"
}
```

Acknowledging the callback:

- Verify `sign` before trusting the payload.
- Respond with HTTP `200` and a body of exactly `success` to acknowledge receipt.
- If the acknowledgement is not received, the callback is retried with backoff several times over the following minutes. Make your handler idempotent so repeated deliveries of the same `order_no` are processed only once.

## Crediting the End User (Important)

Read this carefully — it determines how much you give the customer.

- **Credit the end user by `credited_amount` (客户上分金额).** This is the amount the customer receives on your platform.
- Your own platform balance increases by `settle_amount`, where **`settle_amount = credited_amount − merchant_fee`**. `merchant_fee` is the platform fee you pay for the deposit.
- Do NOT credit the customer using `amount`, `customer_pay_amount`, or `settle_amount`. Always use `credited_amount`.

## Fee Modes

The `fee_mode` field describes how the service fee is applied:

- `full_credit` — the customer pays the order amount plus a 2% service fee (`customer_pay_amount = amount + 2%`) and receives the full order amount. `credited_amount` equals `amount`; the customer bears the fee.
- `fit_balance` — the customer pays exactly the order amount (`customer_pay_amount = amount`). `credited_amount` is fitted to the paid balance; always read `credited_amount` from the callback for the exact figure to credit.

## Order Status Values

| Status | Meaning |
| --- | --- |
| pending | Order created, awaiting payment |
| processing | Payment received, settlement in progress |
| success | Paid and settled; safe to credit the end user |
| failed | Payment failed |
| expired | Order expired before payment |
| cancelled | Order cancelled |';

SET @dep_zh := '# 代收 (Cash-In) API

代收 (Cash-In) 接口用于向您的终端用户收款。您创建一笔代收订单，将客户跳转到返回的收银台页面完成支付，支付成功后平台会向您发送异步回调。请根据回调返回的金额为终端用户上分。

## 基础地址

代收接口与代付接口共用同一基础地址与签名方式。请将 host 替换为分配给您账户的域名。

```
POST https://<your-gateway-domain>/api/v1/deposit/create
POST https://<your-gateway-domain>/api/v1/deposit/query
```

## 鉴权与签名

每个请求都使用您的 `api_key` 以及用 `api_secret` 计算的 HMAC-SHA256 签名进行鉴权。签名方式与代付接口完全一致，一套实现即可通用。

每个请求都必须包含的公共参数：

| 字段 | 必填 | 类型 | 说明 |
| --- | --- | --- | --- |
| api_key | 是 | string | 您的商户 API Key |
| timestamp | 是 | integer | Unix 时间戳，秒 |
| nonce | 是 | string | 随机字符串，8-64 位，10 分钟内不可重复 |
| sign | 是 | string | HMAC-SHA256 签名，见下文 |

计算 `sign` 的步骤：

1. 取出除 `sign` 以外的所有请求参数。
2. 将参数名按 ASCII 升序排序。
3. 以 `key=value` 形式用 `&` 连接（value 不做 URL 编码）。
4. 用您的 `api_secret` 作为密钥对该字符串计算 HMAC-SHA256。
5. 结果转为小写十六进制字符串，作为 `sign` 传入。

签名原文示例：

```
amount=100.00&api_key=YOUR_API_KEY&currency=PHP&merchant_order_no=ORD202608250001&nonce=RANDOM123456&timestamp=1779200000
```

`timestamp` 超过 5 分钟，或 `nonce` 重复的请求会被拒绝。

## 1. 创建代收订单

`POST /api/v1/deposit/create`

创建一笔代收订单并返回托管收银台链接。请将客户跳转到 `checkout_url` 完成支付。

请求体：

| 字段 | 必填 | 类型 | 说明 |
| --- | --- | --- | --- |
| api_key | 是 | string | 您的商户 API Key |
| sign | 是 | string | HMAC-SHA256 签名 |
| nonce | 是 | string | 唯一随机字符串 |
| timestamp | 是 | integer | Unix 时间戳，秒 |
| merchant_order_no | 是 | string | 您的唯一订单号 |
| amount | 是 | string | 订单金额，2 位小数，例如 `100.00` |
| currency | 否 | string | 币种，默认 `PHP` |
| notify_url | 否 | string | 接收异步成功回调的地址 |
| return_url | 否 | string | 支付完成后收银台跳回客户的地址 |

请求示例：

```
{
  "api_key": "YOUR_API_KEY",
  "sign": "YOUR_SIGN",
  "nonce": "RANDOM123456",
  "timestamp": 1779200000,
  "merchant_order_no": "ORD202608250001",
  "amount": "100.00",
  "currency": "PHP",
  "notify_url": "https://example.com/callbacks/deposit",
  "return_url": "https://example.com/pay/done"
}
```

返回：

| 字段 | 类型 | 说明 |
| --- | --- | --- |
| ok | boolean | 成功为 `true` |
| data.order_no | string | 平台订单号 |
| data.merchant_order_no | string | 回传的您的订单号 |
| data.amount | string | 订单金额，例如 `100.00` |
| data.currency | string | 币种 |
| data.status | string | 订单状态，创建时为 `pending` |
| data.checkout_url | string | 托管收银台页面，请将客户跳转到此地址 |

返回示例：

```
{
  "ok": true,
  "data": {
    "order_no": "D202608250001ABCDEF",
    "merchant_order_no": "ORD202608250001",
    "amount": "100.00",
    "currency": "PHP",
    "status": "pending",
    "checkout_url": "https://<your-gateway-domain>/checkout/D202608250001ABCDEF"
  }
}
```

说明：

- 接口对 `(merchant_id, merchant_order_no)` 幂等。使用相同参数重复请求会返回已存在的订单，而不会重复创建。
- 使用相同 `merchant_order_no` 但参数冲突（例如 `amount` 不同）时会返回错误。
- 请始终将客户跳转到 `checkout_url` 完成支付。

## 2. 查询代收订单

`POST /api/v1/deposit/query`

查询代收订单的当前状态与结算金额。`order_no` 与 `merchant_order_no` 至少提供其一。

请求体：

| 字段 | 必填 | 类型 | 说明 |
| --- | --- | --- | --- |
| api_key | 是 | string | 您的商户 API Key |
| sign | 是 | string | HMAC-SHA256 签名 |
| nonce | 是 | string | 唯一随机字符串 |
| timestamp | 是 | integer | Unix 时间戳，秒 |
| order_no | 二选一 | string | 平台订单号 |
| merchant_order_no | 二选一 | string | 您的订单号 |

返回 `data` 字段：

| 字段 | 类型 | 说明 |
| --- | --- | --- |
| order_no | string | 平台订单号 |
| merchant_order_no | string | 您的订单号 |
| amount | string | 订单金额 |
| fee_mode | string | `full_credit` 或 `fit_balance`，见费率模式 |
| cashout_amount | string | 本笔收款匹配的基础金额 |
| cashout_fee | string | 收款对应的手续费 |
| customer_pay_amount | string | 客户在收银台实际支付的金额 |
| credited_amount | string | 您必须为终端用户上分的金额（客户上分金额） |
| merchant_fee | string | 向您账户收取的平台手续费 |
| settle_amount | string | 计入您平台余额的净额（= credited_amount − merchant_fee） |
| currency | string | 币种 |
| status | string | `pending`、`processing`、`success`、`failed`、`expired` 或 `cancelled` |
| paid_at | string | 支付完成时间，未支付时为 `null` |

所有金额字段均为 2 位小数的字符串。

返回示例：

```
{
  "ok": true,
  "data": {
    "order_no": "D202608250001ABCDEF",
    "merchant_order_no": "ORD202608250001",
    "amount": "100.00",
    "fee_mode": "full_credit",
    "cashout_amount": "100.00",
    "cashout_fee": "2.00",
    "customer_pay_amount": "102.00",
    "credited_amount": "100.00",
    "merchant_fee": "1.00",
    "settle_amount": "99.00",
    "currency": "PHP",
    "status": "success",
    "paid_at": "2026-08-25 14:30:00"
  }
}
```

## 3. 成功回调（Notify）

代收订单支付成功后，平台会以 HTTP `POST` 异步通知您的 `notify_url`。回调体为 JSON，并带有 `sign` 字段，请使用同一签名方式进行校验。

回调体：

| 字段 | 类型 | 说明 |
| --- | --- | --- |
| merchant_code | string | 您的商户编号 |
| order_no | string | 平台订单号 |
| merchant_order_no | string | 您的订单号 |
| amount | string | 订单金额 |
| fee_mode | string | `full_credit` 或 `fit_balance` |
| cashout_amount | string | 本笔收款匹配的基础金额 |
| cashout_fee | string | 收款对应的手续费 |
| customer_pay_amount | string | 客户实际支付的金额 |
| credited_amount | string | 您必须为终端用户上分的金额（客户上分金额） |
| merchant_fee | string | 向您账户收取的平台手续费 |
| settle_amount | string | 计入您平台余额的净额 |
| currency | string | 币种 |
| status | string | 本回调恒为 `success` |
| paid_at | string | 支付完成时间 |
| sign | string | 回调体的 HMAC-SHA256 签名 |

回调示例：

```
{
  "merchant_code": "M10001",
  "order_no": "D202608250001ABCDEF",
  "merchant_order_no": "ORD202608250001",
  "amount": "100.00",
  "fee_mode": "full_credit",
  "cashout_amount": "100.00",
  "cashout_fee": "2.00",
  "customer_pay_amount": "102.00",
  "credited_amount": "100.00",
  "merchant_fee": "1.00",
  "settle_amount": "99.00",
  "currency": "PHP",
  "status": "success",
  "paid_at": "2026-08-25 14:30:00",
  "sign": "SIGNATURE"
}
```

回调确认：

- 在信任回调内容前，请先校验 `sign`。
- 请返回 HTTP `200`，且响应体恰好为 `success` 以确认收到。
- 若未收到确认，回调会在随后数分钟内按退避策略重试多次。请将处理逻辑做成幂等，使同一 `order_no` 的重复回调只处理一次。

## 为终端用户上分（重要）

请务必仔细阅读，这决定了您应给客户上分多少。

- **请按 `credited_amount`（客户上分金额）为终端用户上分。** 这是客户在您平台实际到账的金额。
- 您自己的平台余额增加的是 `settle_amount`，其中 **`settle_amount = credited_amount − merchant_fee`**。`merchant_fee` 是您为本笔代收支付的平台手续费。
- 请勿使用 `amount`、`customer_pay_amount` 或 `settle_amount` 为客户上分，务必使用 `credited_amount`。

## 费率模式

`fee_mode` 字段说明服务费的收取方式：

- `full_credit` — 客户支付订单金额加 2% 服务费（`customer_pay_amount = amount + 2%`），并获得全额订单金额。`credited_amount` 等于 `amount`，服务费由客户承担。
- `fit_balance` — 客户恰好支付订单金额（`customer_pay_amount = amount`）。`credited_amount` 会按实付余额进行匹配，请始终以回调中的 `credited_amount` 为准。

## 订单状态

| 状态 | 含义 |
| --- | --- |
| pending | 已创建，等待支付 |
| processing | 已收款，结算处理中 |
| success | 已支付并结算，可安全为终端用户上分 |
| failed | 支付失败 |
| expired | 支付前订单已过期 |
| cancelled | 订单已取消 |';

-- (A) Create the consolidated doc if it does not exist yet (fresh environment).
--     No-op when the doc already exists (its content is left untouched here; the
--     Deposit section is added by the append steps below).
SET @dep_create_sql := IF(
  @gateway_api_docs_exists = 1,
  'INSERT INTO gateway_api_docs (title, slug, version, content_markdown, status, published_at)
     VALUES (@dep_title, @dep_slug, @dep_version, @dep_en, ''published'', NOW())
   ON DUPLICATE KEY UPDATE id = id',
  'DO 0'
);
PREPARE dep_create_stmt FROM @dep_create_sql;
EXECUTE dep_create_stmt;
DEALLOCATE PREPARE dep_create_stmt;

-- (B) Append the Deposit section (EN) to the consolidated doc, only when the
--     marker heading is not already present. Idempotent across re-runs.
SET @dep_append_en_sql := IF(
  @gateway_api_docs_exists = 1,
  'UPDATE gateway_api_docs
     SET content_markdown = CONCAT(content_markdown, @dep_sep, @dep_en)
   WHERE slug IN (@dep_slug, @dep_slug_legacy)
     AND content_markdown NOT LIKE CONCAT(''%'', @dep_marker, ''%'')',
  'DO 0'
);
PREPARE dep_append_en_stmt FROM @dep_append_en_sql;
EXECUTE dep_append_en_stmt;
DEALLOCATE PREPARE dep_append_en_stmt;

-- (C) Append the Deposit section (ZH) when the bilingual column exists. Sets the
--     column on a freshly created row and appends on an existing bilingual doc.
--     Idempotent via the Chinese marker heading.
SET @dep_append_zh_sql := IF(
  @gateway_api_docs_exists = 1 AND @gateway_api_docs_zh_exists = 1,
  'UPDATE gateway_api_docs
     SET content_markdown_zh = CASE
       WHEN content_markdown_zh IS NULL OR content_markdown_zh = '''' THEN @dep_zh
       ELSE CONCAT(content_markdown_zh, @dep_sep, @dep_zh)
     END
   WHERE slug IN (@dep_slug, @dep_slug_legacy)
     AND (content_markdown_zh IS NULL OR content_markdown_zh NOT LIKE CONCAT(''%'', @dep_marker_zh, ''%''))',
  'DO 0'
);
PREPARE dep_append_zh_stmt FROM @dep_append_zh_sql;
EXECUTE dep_append_zh_stmt;
DEALLOCATE PREPARE dep_append_zh_stmt;
