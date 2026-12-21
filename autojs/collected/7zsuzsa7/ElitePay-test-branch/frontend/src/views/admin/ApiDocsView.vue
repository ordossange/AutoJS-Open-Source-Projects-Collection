<template>
  <div class="stack docs-page">
    <div class="toolbar docs-toolbar">
      <div>
        <strong>{{ $t('apiDocs.title') }}</strong>
        <div class="hint">{{ $t('apiDocs.editHint') }}</div>
      </div>
      <div class="toolbar-actions">
        <button @click="newDoc">{{ $t('apiDocs.newDoc') }}</button>
        <button @click="loadDocs">{{ $t('common.refresh') }}</button>
      </div>
    </div>

    <div v-if="message" class="ok-msg">{{ message }}</div>
    <div v-if="error" class="login-error">{{ error }}</div>

    <div class="docs-grid">
      <div class="panel docs-list-panel">
        <div class="panel-head">
          <h3>{{ $t('apiDocs.documents') }}</h3>
          <span class="hint">{{ $t('apiDocs.total', { n: docs.length }) }}</span>
        </div>

        <table class="data-table docs-table">
          <thead>
            <tr>
              <th>{{ $t('apiDocs.tableTitle') }}</th>
              <th>{{ $t('apiDocs.slug') }}</th>
              <th>{{ $t('apiDocs.version') }}</th>
              <th>{{ $t('apiDocs.status') }}</th>
              <th>{{ $t('apiDocs.updated') }}</th>
              <th></th>
            </tr>
          </thead>
          <tbody>
            <tr
              v-for="doc in docs"
              :key="doc.id"
              :class="{ 'row-selected': selectedId === doc.id }"
              @click="selectDoc(doc)"
            >
              <td>
                <div class="doc-title-cell">
                  <strong>{{ doc.title }}</strong>
                  <span class="hint">#{{ doc.id }}</span>
                </div>
              </td>
              <td><code>{{ doc.slug }}</code></td>
              <td>{{ doc.version }}</td>
              <td>
                <span class="status" :data-status="doc.status">{{ doc.status }}</span>
              </td>
              <td>{{ fmtDate(doc.updated_at) }}</td>
              <td class="doc-row-actions" @click.stop>
                <button @click="selectDoc(doc)">{{ $t('common.edit') }}</button>
                <button class="primary" @click="publishDoc(doc)">{{ $t('apiDocs.publishBtn') }}</button>
              </td>
            </tr>
            <tr v-if="!docs.length">
              <td colspan="6" class="empty">{{ $t('apiDocs.noDocuments') }}</td>
            </tr>
          </tbody>
        </table>
      </div>

      <div class="panel docs-editor-panel">
        <div class="panel-head">
          <h3>{{ selectedId ? $t('apiDocs.editDocTitle') : $t('apiDocs.newDocTitle') }}</h3>
          <span class="hint">{{ form.status === 'published' ? $t('apiDocs.published') : $t('apiDocs.draft') }}</span>
        </div>

        <div class="docs-form-grid">
          <label>
            {{ $t('apiDocs.titleLabel') }}
            <input v-model.trim="form.title" placeholder="ElitePay API" />
          </label>
          <label>
            {{ $t('apiDocs.slugLabel') }}
            <input v-model.trim="form.slug" placeholder="elitepay-api" />
          </label>
          <label>
            {{ $t('apiDocs.versionLabel') }}
            <input v-model.trim="form.version" placeholder="1.0.0" />
          </label>
        </div>

        <el-tabs v-model="activeTab" class="docs-edit-tabs">
          <el-tab-pane :label="$t('apiDocs.englishTab')" name="en-US">
            <label class="docs-content-label">
              {{ $t('apiDocs.markdownContent') }}
              <textarea
                v-model="form.content_markdown"
                rows="22"
                placeholder="# Overview"
              />
            </label>
          </el-tab-pane>
          <el-tab-pane :label="$t('apiDocs.chineseTab')" name="zh-CN">
            <label class="docs-content-label">
              {{ $t('apiDocs.markdownContentZh') }}
              <textarea
                v-model="form.content_markdown_zh"
                rows="22"
                :placeholder="$t('apiDocs.markdownContentZhPlaceholder')"
              />
            </label>
            <div v-if="!form.content_markdown_zh.trim()" class="docs-empty-hint">
              {{ $t('apiDocs.chineseEmptyHint') }}
            </div>
          </el-tab-pane>
        </el-tabs>

        <div class="docs-actions">
          <button class="primary" :disabled="saving" @click="saveDraft">
            {{ saving ? $t('apiDocs.saving') : $t('apiDocs.saveDraft') }}
          </button>
          <button class="primary" :disabled="publishing" @click="publishCurrent">
            {{ publishing ? $t('apiDocs.publishing') : $t('apiDocs.publishBtn') }}
          </button>
          <button @click="resetCurrent">{{ $t('apiDocs.resetBtn') }}</button>
        </div>

        <div class="preview-block">
          <div class="panel-head">
            <h3>{{ $t('apiDocs.preview') }}</h3>
            <span class="hint">{{ previewLabel }}</span>
          </div>
          <div class="markdown-preview" v-html="previewHtml"></div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { computed, onMounted, reactive, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';
import { renderMarkdown } from '../../utils/markdown.js';

const { t } = useI18n();

const TEMPLATE = `# ElitePay API Documentation

## 1. Overview
ElitePay provides merchant APIs for both **payment (代收, pay-in)** and **payout (代付, pay-out)**: creating payment and payout orders, querying their status, receiving callbacks, and managing merchant balance.

- **Payment (代收)** — collect funds from a payer. See §6–§10.
- **Payout (代付)** — disburse funds to a recipient GCash/Maya account. See §13–§15.

## 2. Environment
Production API Base URL:
\`https://api.elitepay8.com\`

Sandbox API Base URL:
\`https://api-test.elitepay8.com\`

Request method:
\`POST\`

Content-Type:
\`application/json\`

## 3. Common Request Parameters

These fields appear on every request. The business fields required by each endpoint (e.g. \`merchant_order_no\`, \`amount\`, \`payout_account_no\`) are listed in that endpoint's own section.

| Field | Required | Type | Description |
|---|---|---|---|
| api_key | Yes | string | Merchant API Key |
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
\`amount=1000.00&api_key=YOUR_API_KEY&currency=PHP&merchant_order_no=ORD202605200001&nonce=RANDOM123456&timestamp=1779200000\`

Signature:
\`sign = HMAC_SHA256(canonical_string, api_secret)\`

## 5. Balance Query

Endpoint:
\`POST /api/v1/balance/query\`

Request:
\`\`\`json
{
  "api_key": "YOUR_API_KEY",
  "timestamp": 1779200000,
  "sign": "YOUR_SIGN"
}
\`\`\`

Response:
\`\`\`json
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
\`\`\`

## 6. Create Payment Order

Endpoint:
\`POST /api/v1/payment/create\`

Request fields:

| Field | Required | Type | Description |
|---|---|---|---|
| api_key | Yes | string | Merchant API Key |
| merchant_order_no | Yes | string | Unique merchant order number |
| amount | Yes | decimal | Order amount |
| currency | No | string | Currency (default: PHP) |
| payment_method | No | string | GCASH (default) / MAYA / QRPH |
| notify_url | No | string | Callback URL for payment result |
| payer_name | No | string | Payer name |
| payer_mobile | No | string | Payer mobile number |
| remark | No | string | Notes |
| timestamp | Yes | integer | Unix timestamp in seconds |
| nonce | Yes | string | Random string, 8-64 chars, must be unique within 10 minutes |
| sign | Yes | string | HMAC-SHA256 signature |

Request:
\`\`\`json
{
  "api_key": "YOUR_API_KEY",
  "merchant_order_no": "ORD202605200001",
  "amount": "1000.00",
  "currency": "PHP",
  "payment_method": "GCASH",
  "notify_url": "https://merchant.example.com/payment/callback",
  "timestamp": 1779200000,
  "nonce": "RANDOM123456",
  "sign": "YOUR_SIGN"
}
\`\`\`

Response:
\`\`\`json
{
  "ok": true,
  "data": {
    "order_no": "PO20260601ABC123XYZ",
    "merchant_order_no": "ORD202605200001",
    "amount": 1000,
    "fee_amount": 20,
    "net_amount": 980,
    "currency": "PHP",
    "payment_method": "GCASH",
    "status": "processing",
    "pay_url": "https://pay.pgpay.net/pay/xxxxxxxx",
    "expire_at": "2026-06-01 12:30:00"
  }
}
\`\`\`

**Important**: Redirect the user to \`pay_url\` to complete the payment.

**Payment method**: use \`payment_method\` to select the channel — \`GCASH\` (default), \`MAYA\`, or \`QRPH\`. If omitted, the default is \`GCASH\`.

**QR / checkout**: this API returns \`pay_url\`. Redirect the payer to this URL. If an upstream channel provides QR content, it will be displayed on the hosted payment page rather than returned as a separate \`qrContent\` field by this Gateway API.

## 7. Query Payment Order

Endpoint:
\`POST /api/v1/payment/query\`

Query by \`merchant_order_no\` or by ElitePay \`order_no\` (provide either one).

Request:
\`\`\`json
{
  "api_key": "YOUR_API_KEY",
  "merchant_order_no": "ORD202605200001",
  "timestamp": 1779200000,
  "sign": "YOUR_SIGN"
}
\`\`\`

Response:
\`\`\`json
{
  "ok": true,
  "data": {
    "order_no": "PO20260601ABC123XYZ",
    "merchant_order_no": "ORD202605200001",
    "amount": "1000.00",
    "fee_amount": "20.00",
    "net_amount": "980.00",
    "currency": "PHP",
    "payment_method": "GCASH",
    "pay_url": "https://pay.example.com/pay/xxxxxxxx",
    "status": "success",
    "callback_status": "success",
    "completed_at": "2026-06-01 12:05:00",
    "created_at": "2026-06-01 12:00:00"
  }
}
\`\`\`

## 8. Payment Callback

ElitePay will send payment result notifications to the merchant notify_url using HTTP POST with JSON body.

Callback fields:

| Field | Type | Description |
|---|---|---|
| order_no | string | ElitePay order number |
| merchant_order_no | string | Merchant order number |
| amount | decimal | Order amount |
| fee_amount | decimal | Fee amount |
| net_amount | decimal | Net amount credited to merchant |
| currency | string | Currency |
| status | string | Order status (success / failed) |
| completed_at | string | Completion time |
| sign | string | Signature |

Callback example:
\`\`\`json
{
  "order_no": "PO20260601ABC123XYZ",
  "merchant_order_no": "ORD202605200001",
  "amount": "1000.00",
  "fee_amount": "20.00",
  "net_amount": "980.00",
  "currency": "PHP",
  "status": "success",
  "completed_at": "2026-06-01 12:05:00",
  "sign": "CALLBACK_SIGN"
}
\`\`\`

Merchant response:
\`success\`

Or:
\`\`\`json
{
  "ok": true
}
\`\`\`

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

On failure, every endpoint returns a non-2xx HTTP status with body:
\`\`\`json
{ "ok": false, "message": "Reason for the error" }
\`\`\`

| HTTP Code | Description |
|---|---|
| 400 | Invalid request |
| 401 | Invalid API key or signature |
| 403 | Merchant disabled or IP not allowed |
| 404 | Order not found |
| 409 | Duplicate merchant_order_no |
| 500 | System error |

## 12. Query Balance

Endpoint:
\`POST /api/v1/balance/query\`

Request:
\`\`\`json
{
  "api_key": "YOUR_API_KEY",
  "timestamp": 1779200000,
  "sign": "YOUR_SIGN"
}
\`\`\`

Response:
\`\`\`json
{
  "ok": true,
  "data": {
    "currency": "PHP",
    "available_balance": "9500.00",
    "frozen_balance": "500.00",
    "total_balance": "10000.00"
  }
}
\`\`\`

## 13. Create Payout Order

Endpoint:
\`POST /api/v1/payout/create\`

Request fields:

| Field | Required | Type | Description |
|---|---|---|---|
| api_key | Yes | string | Merchant API Key |
| sign | Yes | string | Signature |
| merchant_order_no | Yes | string | Unique payout order number |
| payout_account_no | Yes | string | Recipient GCash/Maya account number |
| payout_account_name | No | string | Recipient name |
| payout_bank_name | No | string | Bank/wallet name |
| payment_method | No | string | GCASH (default) / MAYA / QRPH |
| amount | Yes | decimal | Payout amount |
| notify_url | No | string | Callback URL for payout result |
| remark | No | string | Notes |
| timestamp | Yes | integer | Unix timestamp in seconds |
| nonce | Yes | string | Random string, 8-64 chars, must be unique within 10 minutes |

Request:
\`\`\`json
{
  "api_key": "YOUR_API_KEY",
  "merchant_order_no": "PAY202605200001",
  "payout_account_no": "09171234567",
  "payout_account_name": "Juan dela Cruz",
  "payment_method": "GCASH",
  "amount": "500.00",
  "notify_url": "https://merchant.example.com/payout/callback",
  "timestamp": 1779200000,
  "nonce": "RANDOM123458",
  "sign": "YOUR_SIGN"
}
\`\`\`

Response:
\`\`\`json
{
  "ok": true,
  "data": {
    "task_no": "GPW17291234560001",
    "merchant_order_no": "PAY202605200001",
    "status": "running",
    "amount": 500,
    "fee": 10,
    "currency": "PHP",
    "held": false
  }
}
\`\`\`

Note: status is "running" when the payout is dispatched to the channel. If dispatch fails, status may be "pending" — retry or contact support.

## 14. Query Payout Order

Endpoint:
\`POST /api/v1/payout/query\`

Request:
\`\`\`json
{
  "api_key": "YOUR_API_KEY",
  "task_no": "GPW17291234560001",
  "timestamp": 1779200000,
  "sign": "YOUR_SIGN"
}
\`\`\`

Or query by merchant_order_no:
\`\`\`json
{
  "api_key": "YOUR_API_KEY",
  "merchant_order_no": "PAY202605200001",
  "timestamp": 1779200000,
  "sign": "YOUR_SIGN"
}
\`\`\`

Response:
\`\`\`json
{
  "ok": true,
  "data": {
    "task_no": "GPW17291234560001",
    "merchant_order_no": "PAY202605200001",
    "status": "success",
    "amount": 500,
    "fee": 10,
    "payout_account_no": "09171234567",
    "result_message": "Payout completed",
    "finished_at": "2026-05-20 12:10:00",
    "created_at": "2026-05-20 12:00:00"
  }
}
\`\`\`

## 15. Payout Callback

When the payout reaches a terminal status (success/failed/cancelled), ElitePay will POST to notify_url.

Callback body:
\`\`\`json
{
  "task_no": "GPW17291234560001",
  "merchant_order_no": "PAY202605200001",
  "status": "success",
  "amount": 500,
  "fee": 10,
  "payout_account_no": "09171234567",
  "result_message": "Payout completed",
  "finished_at": "2026-05-20 12:10:00",
  "timestamp": 1779200000,
  "sign": "CALLBACK_SIGN"
}
\`\`\`

Payout status values:

| Status | Description |
|---|---|
| pending | Queued, waiting for execution |
| running | Currently being processed |
| success | Payout succeeded |
| failed | Payout failed (receiver issue) |
| cancelled | Cancelled by admin |
| manual | Requires manual intervention |

## 16. Bank Codes

Coming Soon.

## 17. Example curl

Create payment:
\`\`\`bash
curl -X POST https://api.elitepay8.com/api/v1/payment/create \\
  -H 'Content-Type: application/json' \\
  -d '{
    "api_key": "YOUR_API_KEY",
    "merchant_order_no": "ORD202605200001",
    "amount": "1000.00",
    "currency": "PHP",
    "payment_method": "GCASH",
    "notify_url": "https://merchant.example.com/payment/callback",
    "timestamp": 1779200000,
    "nonce": "RANDOM123456",
    "sign": "YOUR_SIGN"
  }'
\`\`\`

Query payment:
\`\`\`bash
curl -X POST https://api.elitepay8.com/api/v1/payment/query \\
  -H 'Content-Type: application/json' \\
  -d '{
    "api_key": "YOUR_API_KEY",
    "merchant_order_no": "ORD202605200001",
    "timestamp": 1779200000,
    "sign": "YOUR_SIGN"
  }'
\`\`\`

Create payout:
\`\`\`bash
curl -X POST https://api.elitepay8.com/api/v1/payout/create \\
  -H 'Content-Type: application/json' \\
  -d '{
    "api_key": "YOUR_API_KEY",
    "merchant_order_no": "PAY202605200001",
    "payout_account_no": "09171234567",
    "payout_account_name": "Juan dela Cruz",
    "payment_method": "GCASH",
    "amount": "500.00",
    "notify_url": "https://merchant.example.com/payout/callback",
    "timestamp": 1779200000,
    "nonce": "RANDOM123459",
    "sign": "YOUR_SIGN"
  }'
\`\`\`

## 18. JavaScript Signature Example

\`\`\`js
const crypto = require('crypto');

function sign(params, secret) {
  const canonical = Object.keys(params)
    .filter((key) => key !== 'sign' && params[key] !== undefined && params[key] !== null && params[key] !== '')
    .sort()
    .map((key) => key + '=' + params[key])
    .join('&');

  return crypto
    .createHmac('sha256', secret)
    .update(canonical)
    .digest('hex');
}
\`\`\`

## 19. PHP Signature Example

\`\`\`php
function elitepay_sign($params, $secret) {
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
\`\`\`
`;

const TEMPLATE_ZH = `# ElitePay API Documentation

## 1. 概览
ElitePay 提供商户支付相关 API，同时支持 **代收（收款 / pay-in）** 与 **代付（出款 / pay-out）**：创建代收/代付订单、查询订单状态、接收回调以及管理商户余额。

- **代收** —— 向付款方收款，详见 §6–§10。
- **代付** —— 向收款方 GCash/Maya 账号出款，详见 §13–§15。

## 2. 环境地址
生产环境 API Base URL：
\`https://api.elitepay8.com\`

Sandbox API Base URL：
\`https://api-test.elitepay8.com\`

统一请求方式：
\`POST\`

Content-Type：
\`application/json\`

## 3. 公共请求参数

以下字段出现在每个请求中。各接口所需的业务字段（如 \`merchant_order_no\`、\`amount\`、\`payout_account_no\` 等）在对应接口章节中单独列出。

| Field | Required | Type | Description |
|---|---|---|---|
| api_key | Yes | string | 商户 API Key |
| timestamp | Yes | integer | Unix 时间戳，秒 |
| nonce | Yes | string | 随机字符串，8-64 位，10 分钟内不可重复 |
| sign | Yes | string | HMAC-SHA256 签名 |

## 4. 签名规则

ElitePay 对外继续使用 HMAC-SHA256。

步骤：
1. 去掉 sign 字段。
2. 去掉值为 null 或空字符串的字段。
3. 将剩余字段按 key 的 ASCII 升序排列。
4. 按 \`key=value\` 方式用 \`&\` 拼接。
5. 使用商户 api_secret 作为 HMAC-SHA256 的密钥。
6. 输出小写 hex 字符串。

示例 canonical string：
\`amount=1000.00&api_key=YOUR_API_KEY&currency=PHP&merchant_order_no=ORD202605200001&nonce=RANDOM123456&timestamp=1779200000\`

签名结果：
\`sign = HMAC_SHA256(canonical_string, api_secret)\`

## 5. 余额查询

接口：
\`POST /api/v1/balance/query\`

请求：
\`\`\`json
{
  "api_key": "YOUR_API_KEY",
  "timestamp": 1779200000,
  "sign": "YOUR_SIGN"
}
\`\`\`

响应：
\`\`\`json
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
\`\`\`

## 6. 创建代收订单

接口：
\`POST /api/v1/payment/create\`

请求字段：

| Field | Required | Type | Description |
|---|---|---|---|
| api_key | Yes | string | 商户 API Key |
| merchant_order_no | Yes | string | 商户唯一订单号 |
| amount | Yes | decimal | 订单金额 |
| currency | No | string | 币种（默认 PHP） |
| payment_method | No | string | 支付方式：GCASH（默认）/ MAYA / QRPH |
| notify_url | No | string | 支付结果回调地址 |
| payer_name | No | string | 付款人姓名 |
| payer_mobile | No | string | 付款人手机号 |
| remark | No | string | 备注 |
| timestamp | Yes | integer | Unix 时间戳，秒 |
| nonce | Yes | string | 随机字符串，8-64 位，10 分钟内不可重复 |
| sign | Yes | string | HMAC-SHA256 签名 |

请求：
\`\`\`json
{
  "api_key": "YOUR_API_KEY",
  "merchant_order_no": "ORD202605200001",
  "amount": "1000.00",
  "currency": "PHP",
  "payment_method": "GCASH",
  "notify_url": "https://merchant.example.com/payment/callback",
  "timestamp": 1779200000,
  "nonce": "RANDOM123456",
  "sign": "YOUR_SIGN"
}
\`\`\`

响应：
\`\`\`json
{
  "ok": true,
  "data": {
    "order_no": "PO20260601ABC123XYZ",
    "merchant_order_no": "ORD202605200001",
    "amount": 1000,
    "fee_amount": 20,
    "net_amount": 980,
    "currency": "PHP",
    "payment_method": "GCASH",
    "status": "processing",
    "pay_url": "https://pay.pgpay.net/pay/xxxxxxxx",
    "expire_at": "2026-06-01 12:30:00"
  }
}
\`\`\`

**重要**：请将用户跳转至 \`pay_url\` 完成支付。

**支付方式**：通过 \`payment_method\` 选择通道，可选值为 \`GCASH\`（默认）、\`MAYA\`、\`QRPH\`。不传时默认 \`GCASH\`。

**二维码/收银台**：本接口返回 \`pay_url\`，请将用户跳转到该链接完成支付。如果上游通道提供二维码，会在托管支付页面中展示，当前 Gateway API 不单独返回 \`qrContent\` 字段。

## 7. 查询代收订单

接口：
\`POST /api/v1/payment/query\`

可使用 \`merchant_order_no\` 或 ElitePay 的 \`order_no\` 查询（二者任选其一）。

请求：
\`\`\`json
{
  "api_key": "YOUR_API_KEY",
  "merchant_order_no": "ORD202605200001",
  "timestamp": 1779200000,
  "sign": "YOUR_SIGN"
}
\`\`\`

响应：
\`\`\`json
{
  "ok": true,
  "data": {
    "order_no": "PO20260601ABC123XYZ",
    "merchant_order_no": "ORD202605200001",
    "amount": "1000.00",
    "fee_amount": "20.00",
    "net_amount": "980.00",
    "currency": "PHP",
    "payment_method": "GCASH",
    "pay_url": "https://pay.example.com/pay/xxxxxxxx",
    "status": "success",
    "callback_status": "success",
    "completed_at": "2026-06-01 12:05:00",
    "created_at": "2026-06-01 12:00:00"
  }
}
\`\`\`

## 8. 支付结果回调

ElitePay 会通过 HTTP POST + JSON 的方式，把支付结果通知到商户的 notify_url。

回调字段：

| Field | Type | Description |
|---|---|---|
| order_no | string | ElitePay 订单号 |
| merchant_order_no | string | 商户订单号 |
| amount | decimal | 订单金额 |
| fee_amount | decimal | 手续费 |
| net_amount | decimal | 商户实际入账金额 |
| currency | string | 币种 |
| status | string | 订单状态（success / failed） |
| completed_at | string | 完成时间 |
| sign | string | 签名 |

回调示例：
\`\`\`json
{
  "order_no": "PO20260601ABC123XYZ",
  "merchant_order_no": "ORD202605200001",
  "amount": "1000.00",
  "fee_amount": "20.00",
  "net_amount": "980.00",
  "currency": "PHP",
  "status": "success",
  "completed_at": "2026-06-01 12:05:00",
  "sign": "CALLBACK_SIGN"
}
\`\`\`

商户响应：
\`success\`

或者：
\`\`\`json
{
  "ok": true
}
\`\`\`

## 9. 回调重试规则

如果商户没有返回 \`success\` 或 \`{"ok":true}\`，ElitePay 会继续重试回调。

推荐重试节奏：
1. 10 秒
2. 30 秒
3. 1 分钟
4. 5 分钟
5. 10 分钟
6. 30 分钟
7. 1 小时
8. 4 小时

## 10. 订单状态

| Status | Description |
|---|---|
| pending | 订单已创建，等待付款 |
| processing | 处理中 |
| success | 支付成功 |
| failed | 支付失败 |
| cancelled | 已取消 |
| expired | 已过期 |

## 11. 错误码

失败时，所有接口均返回非 2xx 的 HTTP 状态码，Body 为：
\`\`\`json
{ "ok": false, "message": "错误原因" }
\`\`\`

| HTTP Code | Description |
|---|---|
| 400 | 请求参数错误 |
| 401 | API Key 或签名无效 |
| 403 | 商户被禁用或 IP 不允许 |
| 404 | 订单不存在 |
| 409 | merchant_order_no 重复 |
| 500 | 系统错误 |

## 12. 查询余额

接口：
\`POST /api/v1/balance/query\`

请求：
\`\`\`json
{
  "api_key": "YOUR_API_KEY",
  "timestamp": 1779200000,
  "sign": "YOUR_SIGN"
}
\`\`\`

响应：
\`\`\`json
{
  "ok": true,
  "data": {
    "currency": "PHP",
    "available_balance": "9500.00",
    "frozen_balance": "500.00",
    "total_balance": "10000.00"
  }
}
\`\`\`

## 13. 创建代付订单

接口：
\`POST /api/v1/payout/create\`

请求字段：

| Field | Required | Type | Description |
|---|---|---|---|
| api_key | Yes | string | 商户 API Key |
| sign | Yes | string | 签名 |
| merchant_order_no | Yes | string | 商户代付唯一单号 |
| payout_account_no | Yes | string | 收款方 GCash/Maya 账号 |
| payout_account_name | No | string | 收款方姓名 |
| payout_bank_name | No | string | 银行/钱包名称 |
| payment_method | No | string | 支付方式：GCASH（默认）/ MAYA / QRPH |
| amount | Yes | decimal | 代付金额 |
| notify_url | No | string | 结果回调地址 |
| remark | No | string | 备注 |
| timestamp | Yes | integer | Unix 时间戳，秒 |
| nonce | Yes | string | 随机字符串，8-64 位，10 分钟内不可重复 |

请求：
\`\`\`json
{
  "api_key": "YOUR_API_KEY",
  "merchant_order_no": "PAY202605200001",
  "payout_account_no": "09171234567",
  "payout_account_name": "Juan dela Cruz",
  "payment_method": "GCASH",
  "amount": "500.00",
  "notify_url": "https://merchant.example.com/payout/callback",
  "timestamp": 1779200000,
  "nonce": "RANDOM123458",
  "sign": "YOUR_SIGN"
}
\`\`\`

响应：
\`\`\`json
{
  "ok": true,
  "data": {
    "task_no": "GPW17291234560001",
    "merchant_order_no": "PAY202605200001",
    "status": "running",
    "amount": 500,
    "fee": 10,
    "currency": "PHP",
    "held": false
  }
}
\`\`\`

注：status 为 "running" 表示已成功提交到支付通道。若提交失败状态为 "pending"，请联系运营处理。

## 14. 查询代付订单

接口：
\`POST /api/v1/payout/query\`

请求：
\`\`\`json
{
  "api_key": "YOUR_API_KEY",
  "task_no": "GPW17291234560001",
  "timestamp": 1779200000,
  "sign": "YOUR_SIGN"
}
\`\`\`

或按 merchant_order_no 查询：
\`\`\`json
{
  "api_key": "YOUR_API_KEY",
  "merchant_order_no": "PAY202605200001",
  "timestamp": 1779200000,
  "sign": "YOUR_SIGN"
}
\`\`\`

响应：
\`\`\`json
{
  "ok": true,
  "data": {
    "task_no": "GPW17291234560001",
    "merchant_order_no": "PAY202605200001",
    "status": "success",
    "amount": 500,
    "fee": 10,
    "payout_account_no": "09171234567",
    "result_message": "Payout completed",
    "finished_at": "2026-05-20 12:10:00",
    "created_at": "2026-05-20 12:00:00"
  }
}
\`\`\`

## 15. 代付结果回调

当代付任务到达终态（success/failed/cancelled），ElitePay 会 POST 到 notify_url。

回调 Body：
\`\`\`json
{
  "task_no": "GPW17291234560001",
  "merchant_order_no": "PAY202605200001",
  "status": "success",
  "amount": 500,
  "fee": 10,
  "payout_account_no": "09171234567",
  "result_message": "Payout completed",
  "finished_at": "2026-05-20 12:10:00",
  "timestamp": 1779200000,
  "sign": "CALLBACK_SIGN"
}
\`\`\`

代付订单状态：

| Status | Description |
|---|---|
| pending | 已排队，等待执行 |
| running | 执行中 |
| success | 代付成功 |
| failed | 代付失败（收款方问题） |
| cancelled | 已取消 |
| manual | 需人工介入 |

## 16. 银行编码

Coming Soon.

## 17. 示例 curl

创建代收：
\`\`\`bash
curl -X POST https://api.elitepay8.com/api/v1/payment/create \\
  -H 'Content-Type: application/json' \\
  -d '{
    "api_key": "YOUR_API_KEY",
    "merchant_order_no": "ORD202605200001",
    "amount": "1000.00",
    "currency": "PHP",
    "payment_method": "GCASH",
    "notify_url": "https://merchant.example.com/payment/callback",
    "timestamp": 1779200000,
    "nonce": "RANDOM123456",
    "sign": "YOUR_SIGN"
  }'
\`\`\`

查询代收：
\`\`\`bash
curl -X POST https://api.elitepay8.com/api/v1/payment/query \\
  -H 'Content-Type: application/json' \\
  -d '{
    "api_key": "YOUR_API_KEY",
    "merchant_order_no": "ORD202605200001",
    "timestamp": 1779200000,
    "sign": "YOUR_SIGN"
  }'
\`\`\`

创建代付：
\`\`\`bash
curl -X POST https://api.elitepay8.com/api/v1/payout/create \\
  -H 'Content-Type: application/json' \\
  -d '{
    "api_key": "YOUR_API_KEY",
    "merchant_order_no": "PAY202605200001",
    "payout_account_no": "09171234567",
    "payout_account_name": "Juan dela Cruz",
    "payment_method": "GCASH",
    "amount": "500.00",
    "notify_url": "https://merchant.example.com/payout/callback",
    "timestamp": 1779200000,
    "nonce": "RANDOM123459",
    "sign": "YOUR_SIGN"
  }'
\`\`\`

## 18. JavaScript 签名示例

\`\`\`js
const crypto = require('crypto');

function sign(params, secret) {
  const canonical = Object.keys(params)
    .filter((key) => key !== 'sign' && params[key] !== undefined && params[key] !== null && params[key] !== '')
    .sort()
    .map((key) => key + '=' + params[key])
    .join('&');

  return crypto
    .createHmac('sha256', secret)
    .update(canonical)
    .digest('hex');
}
\`\`\`

## 19. PHP 签名示例

\`\`\`php
function elitepay_sign($params, $secret) {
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
\`\`\`
`;

const docs = ref([]);
const selectedId = ref(null);
const saving = ref(false);
const publishing = ref(false);
const message = ref('');
const error = ref('');

const form = reactive({
  title: 'ElitePay API Documentation',
  slug: 'elitepay-api',
  version: '1.0.0',
  content_markdown: TEMPLATE,
  content_markdown_zh: TEMPLATE_ZH,
  status: 'draft',
});

const activeTab = ref('en-US');
const previewMarkdown = computed(() => (
  activeTab.value === 'zh-CN' ? (form.content_markdown_zh || '') : (form.content_markdown || '')
));
const previewHtml = computed(() => renderMarkdown(previewMarkdown.value));
const previewLabel = computed(() => (
  activeTab.value === 'zh-CN' ? t('apiDocs.chineseTab') : t('apiDocs.englishTab')
));

function fmtDate(value) {
  return value ? new Date(value).toLocaleString() : '—';
}

function setForm(doc) {
  selectedId.value = doc?.id || null;
  form.title = doc?.title || '';
  form.slug = doc?.slug || '';
  form.version = doc?.version || '1.0.0';
  form.content_markdown = doc?.content_markdown || '';
  form.content_markdown_zh = doc?.content_markdown_zh || '';
  form.status = doc?.status || 'draft';
}

function resetCurrent() {
  selectedId.value = null;
  setForm({
    title: 'ElitePay API Documentation',
    slug: 'elitepay-api',
    version: '1.0.0',
    content_markdown: TEMPLATE,
    content_markdown_zh: TEMPLATE_ZH,
    status: 'draft'
  });
  activeTab.value = 'en-US';
  message.value = '';
  error.value = '';
}

function selectDoc(doc) {
  setForm(doc);
  message.value = '';
  error.value = '';
}

function newDoc() {
  resetCurrent();
}

async function loadDocs() {
  error.value = '';
  try {
    const data = await adminApi.apiDocs();
    docs.value = data.list || [];
    if (!selectedId.value && docs.value.length) {
      setForm(docs.value[0]);
    }
  } catch (e) {
    error.value = e.message;
  }
}

async function saveDraft() {
  error.value = '';
  message.value = '';
  if (!form.title.trim()) {
    error.value = t('apiDocs.titleRequired');
    return;
  }
  if (!form.slug.trim()) {
    error.value = t('apiDocs.slugRequired');
    return;
  }
  saving.value = true;
  try {
    const payload = {
      title: form.title,
      slug: form.slug,
      version: form.version,
      content_markdown: form.content_markdown,
      content_markdown_zh: form.content_markdown_zh,
      status: 'draft'
    };
    const data = selectedId.value
      ? await adminApi.updateApiDoc(selectedId.value, payload)
      : await adminApi.createApiDoc(payload);
    selectedId.value = data.id;
    setForm(data);
    message.value = t('apiDocs.draftSaved');
    await loadDocs();
  } catch (e) {
    error.value = e.message;
  } finally {
    saving.value = false;
  }
}

async function publishCurrent() {
  error.value = '';
  message.value = '';
  if (!selectedId.value) {
    await saveDraft();
    if (!selectedId.value) return;
  }
  if (!confirm(t('apiDocs.publishConfirm'))) return;
  publishing.value = true;
  try {
    const draft = await adminApi.updateApiDoc(selectedId.value, {
      title: form.title,
      slug: form.slug,
      version: form.version,
      content_markdown: form.content_markdown,
      content_markdown_zh: form.content_markdown_zh,
      status: 'draft'
    });
    const data = await adminApi.publishApiDoc(draft.id);
    setForm(data);
    message.value = t('apiDocs.documentPublished');
    await loadDocs();
  } catch (e) {
    error.value = e.message;
  } finally {
    publishing.value = false;
  }
}

async function publishDoc(doc) {
  selectDoc(doc);
  await publishCurrent();
}

onMounted(loadDocs);
</script>
