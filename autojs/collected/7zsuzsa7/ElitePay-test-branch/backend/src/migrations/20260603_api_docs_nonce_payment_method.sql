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

SET @elitepay_docs_nonce_en_sql := IF(
  @gateway_api_docs_exists = 1,
  "UPDATE gateway_api_docs
   SET content_markdown = REPLACE(
     REPLACE(
       REPLACE(
         REPLACE(
           content_markdown,
           '| timestamp | Yes | integer | Unix timestamp in seconds |\n| sign | Yes | string | HMAC-SHA256 signature |',
           '| timestamp | Yes | integer | Unix timestamp in seconds |\n| nonce | Yes | string | Random string, 8-64 chars, must be unique within 10 minutes |\n| sign | Yes | string | HMAC-SHA256 signature |'
         ),
         'amount=1000.00&api_key=YOUR_API_KEY&currency=PHP&merchant_order_no=ORD202605200001&timestamp=1779200000',
         'amount=1000.00&api_key=YOUR_API_KEY&currency=PHP&merchant_order_no=ORD202605200001&nonce=RANDOM123456&timestamp=1779200000'
       ),
       '\"timestamp\": 1779200000,\n  \"sign\": \"YOUR_SIGN\"',
       '\"timestamp\": 1779200000,\n  \"nonce\": \"RANDOM123456\",\n  \"sign\": \"YOUR_SIGN\"'
     ),
     '**Important**: Redirect the user to `pay_url` to complete the payment.',
     '**Important**: Redirect the user to `pay_url` to complete the payment.\n\n**Payment method**: use `payment_method` to select the channel, for example `GCASH` or `MAYA`. If omitted, the default is `GCASH`.\n\n**QR / checkout**: this API returns `pay_url`. Redirect the payer to this URL. If an upstream channel provides QR content, it will be displayed on the hosted payment page rather than returned as a separate `qrContent` field by this Gateway API.'
   )
   WHERE content_markdown IS NOT NULL",
  "SELECT 'gateway_api_docs table not found; skipped API docs nonce migration' AS message"
);

PREPARE elitepay_docs_nonce_en_stmt FROM @elitepay_docs_nonce_en_sql;
EXECUTE elitepay_docs_nonce_en_stmt;
DEALLOCATE PREPARE elitepay_docs_nonce_en_stmt;

SET @elitepay_docs_nonce_zh_sql := IF(
  @gateway_api_docs_exists = 1 AND @gateway_api_docs_zh_exists = 1,
  "UPDATE gateway_api_docs
   SET content_markdown_zh = REPLACE(
     REPLACE(
       REPLACE(
         REPLACE(
           content_markdown_zh,
           '| timestamp | Yes | integer | Unix 时间戳，秒 |\n| sign | Yes | string | HMAC-SHA256 签名 |',
           '| timestamp | Yes | integer | Unix 时间戳，秒 |\n| nonce | Yes | string | 随机字符串，8-64 位，10 分钟内不可重复 |\n| sign | Yes | string | HMAC-SHA256 签名 |'
         ),
         'amount=1000.00&api_key=YOUR_API_KEY&currency=PHP&merchant_order_no=ORD202605200001&timestamp=1779200000',
         'amount=1000.00&api_key=YOUR_API_KEY&currency=PHP&merchant_order_no=ORD202605200001&nonce=RANDOM123456&timestamp=1779200000'
       ),
       '\"timestamp\": 1779200000,\n  \"sign\": \"YOUR_SIGN\"',
       '\"timestamp\": 1779200000,\n  \"nonce\": \"RANDOM123456\",\n  \"sign\": \"YOUR_SIGN\"'
     ),
     '**重要**：请将用户跳转至 `pay_url` 完成支付。',
     '**重要**：请将用户跳转至 `pay_url` 完成支付。\n\n**支付方式**：通过 `payment_method` 选择通道，例如 `GCASH` 或 `MAYA`。不传时默认 `GCASH`。\n\n**二维码/收银台**：本接口返回 `pay_url`，请将用户跳转到该链接完成支付。如果上游通道提供二维码，会在托管支付页面中展示，当前 Gateway API 不单独返回 `qrContent` 字段。'
   )
   WHERE content_markdown_zh IS NOT NULL",
  "SELECT 'gateway_api_docs.content_markdown_zh not found; skipped Chinese API docs nonce migration' AS message"
);

PREPARE elitepay_docs_nonce_zh_stmt FROM @elitepay_docs_nonce_zh_sql;
EXECUTE elitepay_docs_nonce_zh_stmt;
DEALLOCATE PREPARE elitepay_docs_nonce_zh_stmt;
