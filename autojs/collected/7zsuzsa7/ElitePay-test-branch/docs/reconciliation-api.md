# 每日对账（对账单）API 对接文档

> 供商户与平台做**日终对账**。商户每天拉取平台侧的当日对账单，与自己系统的记录逐笔/汇总核对。
> 设计说明见 [`daily-reconciliation-design.md`](./daily-reconciliation-design.md)。

## 一、概述

1. 商户在**商户后台开启「每日对账」**（默认关闭）。开启后方可调用本接口。
2. 每天（建议对 **T-1**，即昨天）商户服务端调用【对账单查询】，分页拉全当日订单明细 + 汇总 + 余额。
3. 商户用平台返回的数据与自己库里的订单**逐笔核对**（以 `platform_order_no` 为主键），并核对**汇总笔数/金额**、**手续费**、**余额净变动**。
4. 发现差异走人工处理与平台核实（平台侧同样会核对并告警）。

> 平台**不会**通过本接口修改任何资金；对账只读。

## 二、通用约定

- **接口域名**：`https://<平台API域名>`（与代收/代付/内充同一域名）
- **请求方式**：`POST`，`Content-Type: application/json`，UTF-8
- **金额**：一律**字符串、单位「元」、固定两位小数**（如 `"5000.00"`）
- **业务日 `bizDate`**：`YYYY-MM-DD`，以平台时区 **`Asia/Manila`(UTC+8)** 的自然日为准；日窗 `[bizDate 00:00, bizDate+1 00:00)`，按订单**完成时间**归日
- **鉴权字段（每个请求都要带，放在 body 内）**：

  | 字段 | 说明 |
  |---|---|
  | `api_key` | 商户标识（平台分配） |
  | `timestamp` | Unix 时间戳（**秒**），服务器允许 ±5 分钟 |
  | `nonce` | 随机串 8–64 位，10 分钟内不可重复（防重放） |
  | `sign` | 签名（同其它接口，见下） |

### 签名算法（与代收/代付/内充完全一致）

1. 取本次请求**所有参数**（**除 `sign` 外**）。
2. 去掉值为空（`''`）或 `null` 的参数。
3. 参数名按 **ASCII 升序**排序。
4. 拼成 `key1=value1&key2=value2&...`（**不做 URL 编码**）。
5. 用商户密钥 `api_secret` 做 **HMAC-SHA256**，输出**小写 hex**，即为 `sign`。

## 三、接口：对账单查询 `POST /api/v1/reconcile/statement`

**请求参数**

| 字段 | 必填 | 说明 |
|---|---|---|
| `api_key` | 是 | 商户标识 |
| `bizDate` | 是 | 业务日 `YYYY-MM-DD`（T-1） |
| `bizType` | 否 | `payin`（代收）/ `payout`（代付）/ `all`（默认） |
| `cursor` | 否 | 分页游标；首页不传，之后传上一页返回的 `page.cursor` |
| `limit` | 否 | 每页条数，默认 `1000`，最大 `5000` |
| `timestamp` `nonce` `sign` | 是 | 见鉴权 |

**成功返回**

```json
{
  "ok": true,
  "data": {
    "bizDate": "2026-08-31",
    "currency": "PHP",
    "summary": {
      "payin":  { "SUCCESS": {"count":120,"amount":"120000.00","fee":"1200.00"},
                  "FAIL":    {"count":8,"amount":"8000.00","fee":"0.00"},
                  "PENDING": {"count":3,"amount":"3000.00","fee":"0.00"} },
      "payout": { "SUCCESS": {"count":45,"amount":"90000.00","fee":"450.00"},
                  "FAIL":    {"count":2,"amount":"4000.00","fee":"0.00"},
                  "PENDING": {"count":1,"amount":"2000.00","fee":"0.00"} }
    },
    "balance": {
      "PHP": { "available":"50000.00", "frozen":"2000.00", "snapshotAt":"2026-09-01T00:00:00+08:00" }
    },
    "items": [
      { "bizType":"payin", "merchantOrderNo":"M123", "platformOrderNo":"P456",
        "status":"SUCCESS", "amount":"100.00", "fee":"1.00",
        "finishedAt":"2026-08-31T10:00:00+08:00", "createdAt":"2026-08-31T09:59:00+08:00" }
    ],
    "page": { "cursor":"eyJpZCI6MTIzfQ", "hasMore": true },
    "fullChecksum": null
  }
}
```

- **失败**：`{"ok": false, "message": "..."}`。未开启每日对账 → HTTP 403 `reconciliation not enabled`。

### 字段说明

| 字段 | 含义 |
|---|---|
| `summary` | 按 `payin/payout` × `SUCCESS/FAIL/PENDING` 分组的笔数/金额/手续费汇总 |
| `balance` | 该业务日**期末**余额快照（`available` 可用、`frozen` 冻结） |
| `items[].merchantOrderNo` | **商户订单号**（= 你下单时传入的订单号） |
| `items[].platformOrderNo` | **平台订单号**（对账**主匹配键**，请以此逐笔匹配） |
| `items[].status` | 归一状态：`SUCCESS` 成功 / `FAIL` 失败(含取消/过期) / `PENDING` 在途 |
| `items[].amount` | 订单金额（元，两位小数字符串） |
| `items[].fee` | 手续费（元） |
| `items[].finishedAt` | 完成时间（终态时刻）；`PENDING` 为 `null` |
| `page.cursor` / `page.hasMore` | 分页游标 / 是否还有下一页 |
| `fullChecksum` | 全量明细的 `sha256` 校验和，仅最后一页（`hasMore=false`）返回，用于校验是否漏页 |

### 分页与校验

- 首次不传 `cursor`；循环调用直到 `page.hasMore=false`。
- `items` 按 `(finishedAt, id)` 升序稳定排序。
- **校验和**：把拉到的全部 `items` 按 `platformOrderNo` 升序，每条按 `bizType|merchantOrderNo|platformOrderNo|status|amount|fee` 拼接、用 `\n` 连接，做 `sha256`，与最后一页的 `fullChecksum` 比对；不一致说明拉取不完整，请重拉。

## 四、对账建议流程

1. **只对终态**：`SUCCESS`/`FAIL` 参与逐笔核对；`PENDING`（在途）本次跳过，留到其终结当日再对。
2. **逐笔**：以 `platformOrderNo` 匹配。差异分类：
   - **状态不一致**（一方成功一方失败）——**最优先**处理，有资金风险；
   - **金额/手续费不一致**；
   - **单边账**（一方有、另一方无）。
3. **汇总**：核对 `summary` 各分组笔数/金额是否与自己一致（快速判断整体平不平）。
4. **余额**：核对「期初 + 当日净变动 = 期末」是否成立，并与平台 `balance` 净变动对齐。
5. 差异**人工处理并与平台核实**，不要据对账单自行改动本地资金。

## 五、状态值 `status`（归一）

| 值 | 含义 | 对应订单原始状态 |
|---|---|---|
| `SUCCESS` | 成功 | payin/payout 的 `success` |
| `FAIL` | 失败 | `failed` / `cancelled` / `expired` |
| `PENDING` | 在途/处理中 | `pending` / `processing` / `running` / `submitted` / `manual` |

## 六、签名示例代码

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

async function pullStatement(bizDate, cursor) {
  const body = {
    api_key: 'YOUR_API_KEY',
    bizDate,
    bizType: 'all',
    limit: 1000,
    ...(cursor ? { cursor } : {}),
    timestamp: Math.floor(Date.now() / 1000),
    nonce: crypto.randomBytes(8).toString('hex'),
  };
  body.sign = makeSign(body, 'YOUR_API_SECRET');
  const resp = await fetch('https://<平台API域名>/api/v1/reconcile/statement', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(body),
  });
  return resp.json();
}

// 拉全所有分页
async function pullAll(bizDate) {
  const items = []; let cursor = null, last;
  do {
    const r = await pullStatement(bizDate, cursor);
    if (!r.ok) throw new Error(r.message);
    last = r.data; items.push(...last.items); cursor = last.page.cursor;
  } while (last.page.hasMore);
  return { summary: last.summary, balance: last.balance, items, fullChecksum: last.fullChecksum };
}
```

### PHP

```php
<?php
function recon_sign(array $params, string $apiSecret): string {
    unset($params['sign']);
    $params = array_filter($params, fn($v) => $v !== '' && $v !== null);
    ksort($params);
    $pairs = [];
    foreach ($params as $k => $v) { $pairs[] = "$k=$v"; }
    return hash_hmac('sha256', implode('&', $pairs), $apiSecret);
}

$body = [
    'api_key'  => 'YOUR_API_KEY',
    'bizDate'  => '2026-08-31',
    'bizType'  => 'all',
    'limit'    => 1000,
    'timestamp'=> time(),
    'nonce'    => bin2hex(random_bytes(8)),
];
$body['sign'] = recon_sign($body, 'YOUR_API_SECRET');
// POST json($body) -> https://<平台API域名>/api/v1/reconcile/statement
```

## 七、注意事项

- 需在**商户后台开启「每日对账」**后才可调用；否则返回 403。
- 建议**每天固定时间**（平台日终任务之后，如 Manila 01:00 后）拉 T-1 对账单。
- 金额一律按**两位小数字符串**比较，避免浮点误差；不要用浮点直接相等判断。
- **以 `platformOrderNo` 为主键**逐笔匹配，`merchantOrderNo` 作兜底。
- 对账单为只读；任何资金差异请与平台核实后由平台处理。
- 需提前由平台分配 `api_key` / `api_secret`（与其它接口共用同一对）。
