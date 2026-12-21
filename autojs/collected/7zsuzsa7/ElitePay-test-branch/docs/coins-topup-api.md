# Coins 内充（充值）API 对接文档

## 一、概述

商户通过本接口发起 **Coins 内充**（充值到商户在平台的余额）。流程：

1. 商户服务端调用【创建内充单】→ 得到 **Coins 收款账号** + 应付金额。
2. 商户把该金额转入返回的 Coins 收款账号。
3. 平台检测到到账后**自动上分**到商户余额，并向商户 `notify_url` 推送**上分成功回调**。
4. 商户也可主动调用【查询】确认状态。

---

## 二、通用约定

- **接口域名**：`https://<平台API域名>`（与代收/代付同一域名）
- **请求方式**：`POST`，`Content-Type: application/json`
- **编码**：UTF-8
- **金额**：数字，单位「元」（如 `5000` = ₱5000），最多两位小数
- **鉴权字段（每个请求都要带）**：
  | 字段 | 说明 |
  |---|---|
  | `api_key` | 商户标识（平台分配） |
  | `timestamp` | Unix 时间戳（**秒**），服务器允许 ±5 分钟 |
  | `nonce` | 随机串 8–64 位，10 分钟内不可重复（防重放） |
  | `sign` | 签名（见下） |

### 签名算法

1. 取本次请求**所有参数**（`api_key/amount/timestamp/nonce/...`，**除 `sign` 外**）。
2. **去掉值为空('')或 null 的参数**。
3. 参数名按 **ASCII 升序**排序。
4. 拼成 `key1=value1&key2=value2&...`（**不做 URL 编码**）。
5. 用商户密钥 `api_secret` 做 **HMAC-SHA256**，输出**小写 hex**，即为 `sign`。

---

## 三、接口

### 1) 创建内充单 `POST /api/v1/topup/create`

**请求参数**

| 字段 | 必填 | 说明 |
|---|---|---|
| `api_key` | 是 | 商户标识 |
| `amount` | 是 | 内充金额（元） |
| `currency` | 否 | 默认 `PHP` |
| `notify_url` | 否 | 本单回调地址（不传则用商户默认回调；必须是公网 `https://`，不能内网地址） |
| `remark` | 否 | 商户自定义备注/订单号 |
| `timestamp` `nonce` `sign` | 是 | 见鉴权 |

**成功返回**

```json
{
  "ok": true,
  "topup_no": "TU20260812XXXX",
  "amount": 5000,
  "currency": "PHP",
  "status": "waiting_payment",
  "channel": "COINS",
  "receiver_account": "09xxxxxxxxx",
  "receiver_name": "XXX",
  "expire_at": "2026-08-12T10:00:00.000Z"
}
```

- **`receiver_account`**：把 `amount` **精确转入**这个 Coins 账号（金额必须一致才会匹配上分）。
- **失败**：`{"ok": false, "message": "..."}`；无空闲收款账号时 HTTP 503，可稍后重试。

#### 通道选择 `channel`

| 值 | 形态 | 收款方式 |
|---|---|---|
| `COINS`(默认) | 平台分配一个 Coins 收款账号 | 按**精确金额**转入 `receiver_account` |
| `COINS_BIZ` | 平台生成一条**收款链接** | 点开链接用 Coins 钱包付,金额已锁死 |
| `PAYMONGO` | 平台分配收款账号 | InstaPay / PESONet 转入 |

**`COINS_BIZ` 的返回不一样**(没有 `receiver_account`,改为链接):

```json
{
  "ok": true,
  "topup_no": "TU20260909XXXX",
  "amount": 5000,
  "currency": "PHP",
  "status": "waiting_payment",
  "channel": "COINS_BIZ",
  "pay_url": "https://...",
  "deeplink_url": "https://...",
  "expire_at": "2026-09-09T10:30:00.000Z",
  "pay_expire_at": "2026-09-09T10:30:00.000Z",
  "confirm_deadline": "2026-09-09T10:35:00.000Z"
}
```

- `pay_url`:收款页链接,发给付款人打开即可。
- `deeplink_url`:直接拉起 Coins App,手机上体验更好。
- **只支持 `PHP`**。传其它币种直接 400 —— Coins 固定按比索收款,放行别的币种会变成「实收 ₱100、按该币种上分 100」。
- **付款截止时间**:`expire_at` 与 `pay_expire_at` 是同一个时刻(约 30 分钟,Coins 对收款链接的硬限制),都表示「还能付款到什么时候」。过了这个点链接打不开,请**重新建一张单**拿新链接,不要复用旧链接。
- `confirm_deadline` 比它晚约 5 分钟,是**平台内部**等待 Coins 返回终态的截止时间(留给「卡在最后一秒付款、Coins 稍后才确认」的情况)。**它不是付款期限**,请不要拿它提示付款人。
- 金额已经锁死在链接里,付款人不需要手输金额,也**不存在金额转错导致匹配不上**的问题。
- 查询接口对这个通道会额外返回 `pay_url` / `deeplink_url`,链接丢了可以查回来。

---

### 2) 查询内充单 `POST /api/v1/topup/query`

**请求参数**：`api_key`, `topup_no`, `timestamp`, `nonce`, `sign`

**返回**

```json
{
  "ok": true,
  "topup_no": "TU20260812XXXX",
  "amount": 5000,
  "currency": "PHP",
  "status": "success",
  "received_amount": 5000,
  "fee_amount": 100,
  "credit_amount": 4900,
  "receiver_account": "09xxxxxxxxx",
  "completed_at": "2026-08-12T09:30:00.000Z",
  "created_at": "2026-08-12T09:00:00.000Z"
}
```

### 状态值 `status`

| 值 | 含义 |
|---|---|
| `waiting_payment` | 已分配收款账号，等待付款 |
| `success` | 已到账并上分成功 |
| `pending` / `paid_submitted` | 处理中 |
| `failed` / `cancelled` / `expired` | 失败 / 取消 / 过期 |

---

## 四、回调（Webhook）

订单**上分成功**或**超时失败**时，平台都会 `POST` 到 `notify_url`（`Content-Type: application/json`），用 `status` 区分：

**上分成功**：
```json
{
  "topup_no": "TU20260812XXXX",
  "status": "success",
  "amount": "5000",
  "received_amount": "5000",
  "fee_amount": "100",
  "credit_amount": "4900",
  "currency": "PHP",
  "sign": "..."
}
```

**超时失败**（默认 1 小时未到账，订单自动作废）：
```json
{
  "topup_no": "TU20260812XXXX",
  "status": "expired",
  "amount": "5000",
  "received_amount": "0",
  "fee_amount": "0",
  "credit_amount": "0",
  "currency": "PHP",
  "sign": "..."
}
```
> 商户以 `status === "success"` 判定到账；`expired`（及 `failed`）表示订单未完成。

- 商户按**同一签名算法**验签（用 `api_secret`，对除 `sign` 外字段）。
- 商户处理完请**返回 HTTP 200**（2xx 即视为成功）。非 2xx 或 12 秒超时 → 平台**每 60 秒重试，最多 8 次**。
- 请对 `topup_no` 做**幂等处理**（可能收到重复回调）。

---

## 五、签名示例代码

### Node.js

```js
const crypto = require('crypto');

function makeSign(params, apiSecret) {
  const str = Object.keys(params)
    .filter(k => k !== 'sign' && params[k] !== '' && params[k] != null)
    .sort()
    .map(k => `${k}=${params[k]}`)
    .join('&');
  return crypto.createHmac('sha256', apiSecret).update(str).digest('hex');
}

// 创建内充单
const body = {
  api_key: 'YOUR_API_KEY',
  amount: 5000,
  currency: 'PHP',
  notify_url: 'https://your.com/coins/callback',
  timestamp: Math.floor(Date.now() / 1000),
  nonce: crypto.randomBytes(8).toString('hex'),
};
body.sign = makeSign(body, 'YOUR_API_SECRET');
// POST JSON body -> https://<平台API域名>/api/v1/topup/create

// 验证回调
function verifyCallback(payload, apiSecret) {
  const expect = makeSign(payload, apiSecret);
  return expect === payload.sign;
}
```

### PHP

```php
<?php
function coins_sign(array $params, string $apiSecret): string {
    unset($params['sign']);
    $params = array_filter($params, fn($v) => $v !== '' && $v !== null);
    ksort($params);
    $pairs = [];
    foreach ($params as $k => $v) { $pairs[] = "$k=$v"; }
    return hash_hmac('sha256', implode('&', $pairs), $apiSecret);
}

// 创建内充单
$body = [
    'api_key'    => 'YOUR_API_KEY',
    'amount'     => 5000,
    'currency'   => 'PHP',
    'notify_url' => 'https://your.com/coins/callback',
    'timestamp'  => time(),
    'nonce'      => bin2hex(random_bytes(8)),
];
$body['sign'] = coins_sign($body, 'YOUR_API_SECRET');
// POST json($body) -> https://<平台API域名>/api/v1/topup/create

// 验证回调
function verify_callback(array $payload, string $apiSecret): bool {
    return hash_equals(coins_sign($payload, $apiSecret), $payload['sign'] ?? '');
}
```

---

## 六、注意事项

- **金额必须与实际转入完全一致**才会自动匹配上分（系统按精确金额识别订单）。
- 请在**过期前（默认 1 小时）**完成付款。
- 上分金额 = 内充金额 − 手续费（`fee_amount`，按商户费率）。
- 需提前由平台分配 `api_key` / `api_secret`。
- 建议同时实现【回调】+【查询】双保险（回调兜底靠查询）。
