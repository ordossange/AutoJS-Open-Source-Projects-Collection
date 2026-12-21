# GPO 代收收银台规划

> 状态:规划确认中。本文档用于后续实现 GPO 代收、存款账号、英文收银台、短信确认、商户回调和后台管理。
> 原则:复用现有手动 Pa Cash Out / GCASHOUT 能力,但代收订单和存款账号独立建模,不要和代付任务、收款账号混在一起。

---

## 1. 菜单与模块

在后台「GPO运营」下新增两个模块:

| 菜单 | 对应现有模块 | 作用 |
|---|---|---|
| GPO代收 | GPO代付任务 | 管理代收订单、客户收银台、短信确认、协议账号分配、回调状态和失败原因 |
| 存款账号 | 收款账号 | 管理客户 GCash 手机号、地域分组、历史协议账号、优先协议账号、状态和备注 |

建议的 GPO 运营菜单结构:

- GPO代付任务
- GPO代收
- 收款账号
- 存款账号
- 协议账号
- IP代理
- GCash短信

逻辑边界:

- 代付任务 / 收款账号:服务出款。
- GPO代收 / 存款账号:服务入款。
- 两套数据可以按手机号关联和复制基础信息,但不要共用同一张业务表。

---

## 2. 业务目标

GPO 代收基于现有 GCASHOUT 流程:

1. 商户创建代收订单。
2. 客户打开英文收银台。
3. 客户输入 GCash 手机号。
4. 客户选择付款模式。
5. 系统分配一个可用 GPO 协议账号并发起 Pa Cash Out。
6. 客户收到 GCash 短信后回复 `CASHOUT xxxxxx`。
7. 系统通过短信 / GPO 订单状态 / 人工确认识别成功。
8. 商户余额增加。
9. 系统向商户发送回调。

客户侧不能出现中文,也不能暴露平台域名、平台品牌、GPO Gateway、PayGPO、ElitePay 等内部信息。

---

## 3. 收银台入口与隐藏域名

生产环境应使用独立收银台域名,不要直接暴露 `elitepay8.com`。

第一版 URL:

```text
https://{checkout-domain}/p/{session_token}
```

后续可升级为二段跳:

```text
https://{checkout-domain}/r/{public_token} -> /p/{session_token}
```

要求:

- URL 不直接包含内部订单号,例如不要把 `GPD...` 放到地址里。
- 收银台 API 使用同域名路径,避免客户看到真实后端域名。
- 页面不展示平台名称、协议账号、GPO 账号余额等内部信息。

---

## 4. 客户收银台流程

### 4.1 输入手机号

页面标题:

```text
Enter your GCash mobile number
```

输入规则:

- 页面固定展示前缀 `0`。
- 客户只需要输入 `9XXXXXXXXX`。
- 支持粘贴并统一格式化:
  - `9123456789`
  - `09123456789`
  - `639123456789`
  - `+639123456789`
- 后端统一保存为 `09123456789`。

提示文案:

```text
We will send a GCash confirmation request to this number.
SMS reply is free. Please make sure your SIM is active and able to send SMS.
```

### 4.2 选择付款模式

标题:

```text
Choose how much to credit
```

默认选项:

```text
FULL CREDIT
Pay PHP 102.00
Get PHP 102.00
Best if your GCash balance is enough.
```

备选选项:

```text
FIT BALANCE
Pay PHP 100.00
Get PHP 100.00
Use this if you only have PHP 100.00.
```

FULL CREDIT 明细:

```text
Amount        PHP 100.00
Service Fee   PHP 2.00
You Pay       PHP 102.00
You Get       PHP 102.00
```

FIT BALANCE 明细:

```text
Amount        PHP 100.00
Service Fee   Included
You Pay       PHP 100.00
You Get       PHP 100.00
```

按钮文案随选择变化:

```text
PAY PHP 102.00
PAY PHP 100.00
```

### 4.3 等待短信确认

标题:

```text
Confirm via SMS
```

默认倒计时 5 分钟。

提示文案:

```text
A GCash confirmation SMS has been sent to your mobile number.
Reply with the exact CASHOUT code shown in the SMS.
The SMS reply is free, but your SIM must be active.
Never enter your MPIN or OTP on this page.
Waiting for your SMS reply...
```

### 4.4 结果页

成功页:

```text
Payment Successful
Your payment has been confirmed.
Amount Credited PHP xxx
```

失败 / 过期页:

- 面向客户只显示友好提示。
- 不展示内部错误,例如无协议账号、GPO API 错误、代理错误、账号余额不足等。

---

## 5. 金额与手续费规则

官方 Pa Cash Out 会产生 2% 服务费,该费用实际由我们收到。

客户需要明确看到:

- `Pay`:客户 GCash 实际需要支付多少。
- `Get`:商户应该给客户上分多少。

### 5.1 FULL CREDIT

适合客户余额充足的情况。

规则:

```text
cashout_amount = order.amount
cashout_fee = order.amount * 2%
customer_pay_amount = cashout_amount + cashout_fee
credited_amount = customer_pay_amount
merchant_fee = credited_amount * merchant_deposit_fee_rate
merchant_balance_add = credited_amount - merchant_fee
```

示例:

```text
订单金额 PHP 100.00
客户支付 PHP 102.00
客户上分 PHP 102.00
商户手续费按 PHP 102.00 计算
```

### 5.2 FIT BALANCE

适合客户只有基础金额余额的情况。

规则:

```text
customer_pay_amount = order.amount
credited_amount = order.amount
cashout_amount = floor(order.amount / 1.02, 2)
cashout_fee = customer_pay_amount - cashout_amount
merchant_fee = credited_amount * merchant_deposit_fee_rate
merchant_balance_add = credited_amount - merchant_fee
```

示例:

```text
订单金额 PHP 100.00
客户支付 PHP 100.00
客户上分 PHP 100.00
实际 Pa Cash Out 金额约 PHP 98.04
官方服务费约 PHP 1.96
商户手续费按 PHP 100.00 计算
```

实现要求:

- 使用 Decimal 精确计算。
- FIT BALANCE 的 `cashout_amount` 需要向下保留 2 位,确保客户实际支付不超过页面展示金额。
- 如果 FIT BALANCE 计算后的 Pa Cash Out 金额低于通道最低金额,需要禁用该选项。
- FULL CREDIT 如果客户余额不足,提示客户返回选择 FIT BALANCE,不要静默切换。

---

## 6. 存款账号

新增「存款账号」表,不要直接复用「收款账号」。

存款账号用于记录客户 GCash 手机号的入款历史和分配偏好。

建议字段:

```text
id
mobile_no
normalized_mobile
account_name
region
region_key
receiver_account_id
preferred_gpo_account_id
last_success_gpo_account_id
last_success_at
success_count
failed_count
last_failed_at
status
remark
created_at
updated_at
```

创建规则:

- 客户手机号首次进入代收时,先查存款账号。
- 如果不存在,再查收款账号。
- 如果收款账号中存在相同手机号,复制基础信息:
  - 手机号
  - 姓名
  - 地域分组
  - 标准地域 key
  - 收款账号 ID
- 如果收款账号也不存在,创建新的存款账号。

不要复制:

- 代付状态
- 代付限额
- 代付失败原因
- 代付风控标记

---

## 7. GPO 协议账号分配

分配代收账号时必须使用 GPO 官方真实余额,也就是协议账号的 `last_real_balance`。

可用判断:

```text
last_real_balance - min_balance >= cashout_amount
```

不是使用平台余额,也不是使用平账余额。

分配优先级:

1. 同一商户 + 同一手机号最近成功使用过的 GPO 协议账号。
2. 全平台同一手机号最近成功使用过的 GPO 协议账号。
3. 存款账号设置的优先 GPO 协议账号。
4. 同地域分组的可用 GPO 协议账号。
5. 跨地域可用 GPO 协议账号。

历史账号强优先:

- 如果客户手机号有历史成功账号,且该账号在线、可用、余额足够,优先使用历史账号。
- 只有历史账号不可用或余额不足时才降级到其他账号。
- 如果 fallback 成功,需要更新存款账号的历史成功账号。

地域要求:

- 存款账号和协议账号都使用标准 `region_key`。
- 显示名称也应统一,避免 `Bulacan` / `BULACAN` 这种不一致。
- 客户侧不展示地域信息。
- 后台记录:
  - 收款地域
  - 协议账号地域
  - 是否同地域
  - 分配策略
  - fallback 原因

如果没有满足条件的账号:

- 客户侧显示:

```text
Payment is temporarily unavailable. Please try again later.
```

- 后台原因记录:

```text
No protocol account has enough official balance above minimum balance.
```

---

## 8. 代收与代付互斥

同一个 GPO 协议账号不能同时处理代付和代收。

要求:

- 代收 attempt 处理中,该 GPO 账号不能接代付。
- 代付任务处理中,该 GPO 账号不能接代收。
- 第一版按单账号单并发处理。
- 锁定状态要基于数据库订单状态恢复,不要只放在内存。

代收处理中状态:

```text
allocated
cashout_submitted
waiting_sms
processing
```

释放锁的状态:

```text
success
failed
expired
cancelled
manual
```

---

## 9. 数据模型

### 9.1 代收订单 `gateway_deposit_orders`

```text
id
order_no
merchant_id
merchant_order_no
amount
currency
status
customer_mobile
customer_name
deposit_account_id
checkout_token
public_token
session_token
checkout_domain
notify_url
return_url
notify_status
notify_count
notify_last_error
expired_at
paid_at
created_at
updated_at
```

状态:

```text
created
reviewing
waiting_sms
processing
success
failed
expired
cancelled
manual
```

### 9.2 代收尝试 `gateway_deposit_attempts`

```text
id
deposit_order_id
attempt_no
fee_mode
customer_mobile
cashout_amount
cashout_fee_rate
cashout_fee
customer_pay_amount
credited_amount
merchant_fee_rate
merchant_fee
settle_amount
gpo_account_id
manual_transfer_id
cashout_order_no
cashout_ref
status
failure_code
failure_reason
allocation_policy
allocation_fallback_reason
receiver_region
account_region
region_match
expires_at
submitted_at
paid_at
created_at
updated_at
```

状态:

```text
created
allocated
cashout_submitted
waiting_sms
processing
success
failed
expired
cancelled
```

### 9.3 代收日志 `gateway_deposit_order_logs`

```text
id
order_id
action
message
payload_json
actor_type
actor_id
created_at
```

---

## 10. 复用 Pa Cash Out

现有手动 Pa Cash Out 能力可以作为代收的底层动作。

发起时需要在 receipt / JSON 中标记来源:

```json
{
  "_type": "cashout",
  "productName": "GCASHOUT",
  "source_type": "gateway_deposit",
  "deposit_order_no": "GPD...",
  "deposit_attempt_id": 123,
  "merchant_id": 3,
  "merchant_order_no": "D202608250001",
  "fee_mode": "full_credit",
  "credited_amount": "102.00"
}
```

成功确认来源:

1. GPO Pa Cash Out 订单状态成功。
2. GCash 成功短信。
3. 人工确认。

幂等要求:

- 同一个 `deposit_order_id` 只能给商户加余额一次。
- 账变唯一键建议使用:

```text
ref_type = deposit_order
ref_id = gateway_deposit_orders.id
```

- 多次短信、多次轮询、多次人工点击都不能重复加钱。

---

## 11. 商户余额与回调

代收成功后:

```text
merchant_fee = credited_amount * merchant_deposit_fee_rate
merchant_balance_add = credited_amount - merchant_fee
```

账变:

```text
change_type = deposit_success
ref_type = deposit_order
ref_id = gateway_deposit_orders.id
ref_no = GPD...
amount = merchant_balance_add
```

必须先完成商户余额增加和账变记录,再发送商户回调。

回调示例:

```json
{
  "merchant_code": "pgpay",
  "order_no": "GPD...",
  "merchant_order_no": "D202608250001",
  "amount": "100.00",
  "fee_mode": "full_credit",
  "cashout_amount": "100.00",
  "cashout_fee": "2.00",
  "customer_pay_amount": "102.00",
  "credited_amount": "102.00",
  "merchant_fee": "1.02",
  "settle_amount": "100.98",
  "currency": "PHP",
  "status": "success",
  "paid_at": "2026-08-25 15:20:30",
  "sign": "..."
}
```

商户 API 文档必须明确:

```text
Merchant should credit the user by credited_amount.
```

---

## 12. API 规划

### 12.1 商户 API

创建代收订单:

```http
POST /api/v1/deposit/create
```

请求:

```json
{
  "merchant_order_no": "D202608250001",
  "amount": "100.00",
  "currency": "PHP",
  "notify_url": "https://merchant.example/notify",
  "return_url": "https://merchant.example/result"
}
```

响应:

```json
{
  "ok": true,
  "data": {
    "order_no": "GPD...",
    "merchant_order_no": "D202608250001",
    "amount": "100.00",
    "status": "pending",
    "checkout_url": "https://secure-domain.example/p/x7A9..."
  }
}
```

查询订单:

```http
POST /api/v1/deposit/query
```

### 12.2 收银台 API

```http
GET  /api/public/pay/:token
POST /api/public/pay/:token/mobile
POST /api/public/pay/:token/start
GET  /api/public/pay/:token/status
POST /api/public/pay/:token/cancel
POST /api/public/pay/:token/retry
```

要求:

- 只返回客户需要看到的信息。
- 不返回 GPO 账号 ID、协议账号手机号、代理、真实余额等内部信息。

---

## 13. 后台页面

### 13.1 GPO代收

列表筛选:

- 状态
- 商户
- 时间
- 今日 / 昨日 / 本周 / 上周 / 最近三十天
- 平台订单号
- 商户订单号
- 客户手机号
- 导出

列表字段:

- 平台订单号
- 商户
- 商户订单号
- 客户手机号
- 订单金额
- 客户支付金额
- 客户上分金额
- 手续费模式
- 分配协议账号
- 状态
- 回调状态
- 创建时间
- 成功时间

详情页:

- 订单基础信息
- 客户手机号
- Pay / Get 金额
- 手续费模式
- 分配协议账号
- 历史账号命中情况
- 地域匹配情况
- 关联 Pa Cash Out 手动订单
- SMS 记录
- GPO 错误
- 商户账变
- 回调日志
- 人工成功 / 人工失败
- 重新回调

### 13.2 存款账号

筛选:

- 手机号
- 地域分组
- 状态
- 历史协议账号
- 优先协议账号

字段:

- 手机号
- 姓名
- 地域分组
- 历史成功协议账号
- 优先协议账号
- 成功次数
- 失败次数
- 最近成功时间
- 状态
- 备注

操作:

- 编辑地域分组
- 设置优先协议账号
- 拉黑 / 恢复
- 查看代收历史
- 从收款账号同步基础信息

---

## 14. 商户后台

商户后台需要增加代收订单列表和详情。

字段:

- 商户订单号
- 平台订单号
- 订单金额
- 客户支付金额
- 客户上分金额
- 商户手续费
- 实际入账金额
- 状态
- 创建时间
- 成功时间
- 回调状态

商户侧也要清楚展示:

```text
客户上分金额 = credited_amount
商户余额增加 = settle_amount
```

---

## 15. 风险点与处理

### 15.1 重复成功

短信、GPO 订单状态、人工确认都可能同时确认成功。

处理:

- 成功入口统一走同一个 `markDepositSuccess`。
- 数据库事务内检查订单状态。
- 商户账变使用唯一约束防重复。

### 15.2 迟到短信

短信可能在订单过期后才到。

处理:

- 不要直接成功旧 attempt。
- 如果能确认 GPO 实际成功,转人工复核。

### 15.3 客户取消

如果还没发起 Cash Out,可以直接取消。

如果已经发起 Cash Out:

- 不能保证 GCash 请求真的取消。
- 标记为取消中或转人工。
- 如果之后收到成功短信,进入人工复核。

### 15.4 账号余额不足

分配时用:

```text
last_real_balance - min_balance >= cashout_amount
```

如果 FULL CREDIT 余额不足,可以提示客户选择 FIT BALANCE。

如果所有账号都不满足,客户侧显示临时不可用,后台记录详细原因。

### 15.5 地域与历史账号

同一客户历史成功账号优先级高于地域。

只有历史账号不可用或余额不足时,才使用同地域或跨地域 fallback。

### 15.6 商户订单重复

唯一约束:

```text
merchant_id + merchant_order_no
```

规则:

- 参数完全一致:返回已有订单。
- 参数不一致:返回重复订单错误。

---

## 16. 实现顺序

建议按以下顺序实现:

1. 数据库迁移。
2. 金额计算服务。
3. 存款账号服务。
4. 代收订单 / attempt 服务。
5. GPO 协议账号分配服务。
6. 复用 Pa Cash Out 并标记代收来源。
7. 成功确认与幂等记账。
8. 商户余额账变。
9. 商户回调。
10. 商户创建 / 查询 API。
11. 英文收银台 API。
12. 英文收银台 UI。
13. 后台 GPO代收页面。
14. 后台 存款账号页面。
15. 商户后台代收订单页面。
16. API 文档。
17. 小额真实订单测试。

---

## 17. 第一版验收标准

- 商户可以创建代收订单并拿到隐藏域名收银台链接。
- 客户可以输入手机号并选择 FULL CREDIT / FIT BALANCE。
- 系统按官方真实余额和最低余额分配 GPO 协议账号。
- 系统能发起 Pa Cash Out。
- 客户回复短信后订单能自动成功。
- 成功后商户余额只增加一次。
- 商户收到成功回调。
- 后台 GPO代收能看到完整订单、分配、短信、回调和失败原因。
- 后台 存款账号能看到手机号、地域、历史账号和备注。
- 同一 GPO 协议账号不会同时处理代收和代付。
