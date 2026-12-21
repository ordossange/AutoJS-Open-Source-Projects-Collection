-- API docs: append a Sandbox (Test Environment) section to the consolidated
-- merchant docs (gateway_api_docs, slug 'elitepay-gateway-api'), EN + ZH.
-- Same guarded-append pattern as 20260825e_api_docs_deposit.sql:
-- idempotent via a unique heading marker; ZH only when the bilingual column exists.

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

SET @sbx_slug        := 'elitepay-gateway-api';
SET @sbx_slug_legacy := 'paygpo-gateway-api';
SET @sbx_sep         := '\n\n---\n\n';
SET @sbx_marker      := '# Sandbox (Test Environment)';
SET @sbx_marker_zh   := '# 沙盒(测试环境)';

SET @sbx_en := '# Sandbox (Test Environment)

Every merchant account has an **environment switch**: `sandbox` or `live`. New merchant accounts start in **sandbox**. There is a single set of API credentials and a single set of endpoints — the environment is controlled entirely by the switch on your merchant account (ask your account manager to change it). Nothing in your integration changes when you go live: same URLs, same `api_key` / `api_secret`, same signature.

While your account is in sandbox:

- Orders are **test orders**. No real money moves: no balance is frozen or deducted, no real payout or cash-in is executed.
- All create and query responses include an `environment` field (`sandbox` or `live`) so you can always tell which mode an order was created in.
- Callbacks are sent exactly like live ones — same fields, same HMAC-SHA256 signature — so you can fully verify your callback handling in sandbox.

## Sandbox Payout behaviour

`POST /api/v1/payout/create` accepts the order (`status: running`) and completes it automatically:

- Around **30 seconds** after creation the task becomes `success` and the callback is sent.
- An amount ending in **`.01`** (for example `100.01`) is completed as `failed` instead — use this to test your failure callback handling.
- Poll `POST /api/v1/payout/query` at any time; the response carries `environment: sandbox`.

## Sandbox Deposit (Cash-In) behaviour

`POST /api/v1/deposit/create` returns a normal `checkout_url`. Opening it shows a **Sandbox Checkout** page with two buttons: **Simulate payment success** and **Simulate payment failure**. Click one to finish the order; the amount breakdown (`cashout_amount`, `credited_amount`, `settle_amount`, …) is filled in exactly as a live order would report it, and the callback is sent.

## Limitations

- The legacy `POST /api/v1/payment/create` endpoint does not support sandbox and rejects sandbox merchants.
- Sandbox orders are visible in your merchant portal and in queries, tagged `environment: sandbox`; they never affect balances or settlements.

When your integration is verified (signing, create, query, callback, status flow), request the switch to **live** — no code changes are needed.';

SET @sbx_zh := '# 沙盒(测试环境)

每个商户账号有一个**环境开关**:`sandbox`(沙盒)或 `live`(正式)。新商户默认处于**沙盒**。API 密钥与接口地址只有一套 —— 环境完全由商户账号上的开关决定(联系运营切换)。切正式时集成零改动:同样的 URL、同样的 `api_key` / `api_secret`、同样的签名。

沙盒状态下:

- 订单均为**测试单**,不动任何真实资金:不冻结/扣减余额,不执行真实出款或收款。
- 所有建单/查单响应都带 `environment` 字段(`sandbox` 或 `live`),可随时区分订单环境。
- 回调与正式环境完全一致 —— 相同字段、相同 HMAC-SHA256 签名,可在沙盒完整验证回调处理。

## 沙盒代付行为

`POST /api/v1/payout/create` 受理订单(`status: running`)后自动完成:

- 创建约 **30 秒**后任务变为 `success` 并发送回调。
- 金额以 **`.01` 结尾**(如 `100.01`)的订单会自动变为 `failed` —— 用于测试失败回调。
- 随时可用 `POST /api/v1/payout/query` 查单,响应带 `environment: sandbox`。

## 沙盒代收(Cash-In)行为

`POST /api/v1/deposit/create` 返回正常的 `checkout_url`。打开后是 **Sandbox Checkout** 页面,提供 **Simulate payment success / failure** 两个按钮;点击即完成订单,金额明细字段(`cashout_amount`、`credited_amount`、`settle_amount` 等)按正式口径填充,并发送回调。

## 限制

- 旧的 `POST /api/v1/payment/create` 接口不支持沙盒,沙盒商户调用会被拒绝。
- 沙盒订单在商户后台与查单中可见,标记为 `environment: sandbox`,不影响余额与结算。

联调完成(签名、建单、查单、回调、状态流转)后,联系运营切换到**正式环境**即可,无需修改任何代码。';

-- (A) Append EN, only when the marker heading is not already present.
SET @sbx_append_en_sql := IF(
  @gateway_api_docs_exists = 1,
  'UPDATE gateway_api_docs
     SET content_markdown = CONCAT(content_markdown, @sbx_sep, @sbx_en)
   WHERE slug IN (@sbx_slug, @sbx_slug_legacy)
     AND content_markdown NOT LIKE CONCAT(''%'', @sbx_marker, ''%'')',
  'DO 0'
);
PREPARE sbx_append_en_stmt FROM @sbx_append_en_sql;
EXECUTE sbx_append_en_stmt;
DEALLOCATE PREPARE sbx_append_en_stmt;

-- (B) Append ZH when the bilingual column exists. Idempotent via the ZH marker.
SET @sbx_append_zh_sql := IF(
  @gateway_api_docs_exists = 1 AND @gateway_api_docs_zh_exists = 1,
  'UPDATE gateway_api_docs
     SET content_markdown_zh = CASE
       WHEN content_markdown_zh IS NULL OR content_markdown_zh = '''' THEN @sbx_zh
       ELSE CONCAT(content_markdown_zh, @sbx_sep, @sbx_zh)
     END
   WHERE slug IN (@sbx_slug, @sbx_slug_legacy)
     AND (content_markdown_zh IS NULL OR content_markdown_zh NOT LIKE CONCAT(''%'', @sbx_marker_zh, ''%''))',
  'DO 0'
);
PREPARE sbx_append_zh_stmt FROM @sbx_append_zh_sql;
EXECUTE sbx_append_zh_stmt;
DEALLOCATE PREPARE sbx_append_zh_stmt;
