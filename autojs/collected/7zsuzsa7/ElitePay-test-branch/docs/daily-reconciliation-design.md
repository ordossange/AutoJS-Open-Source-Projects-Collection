# 每日对账（对账单）设计文档 — paygpo 侧

> 版本 v1 · 业务日以 `Asia/Manila`(UTC+8) 为准 · 状态：设计评审稿
> 配套：面向商户的对接文档见 [`reconciliation-api.md`](./reconciliation-api.md)；PGPay 侧对应文档见 PGPay 仓 `docs/daily-reconciliation-design.md`。

## 一、背景与目标

paygpo（GPO Payout Gateway）在资金链路里同时扮演两个角色：

- **对上游**：它是 PGPay 等上游网关的**商户**（持有上游 api_key，调用 `/api/merchant/payin|payout/create|query`、`/balance`）。
- **对下游**：它是自己商户的**网关**（商户持 paygpo 的 api_key，调 `/api/v1/...`）。

目标：建立一套**每日日终对账**能力，让 paygpo 与「上游 PGPay」以及「自己的每一个商户」之间，每天各自传一次数据、双方独立核对，产出差异清单并告警，**不自动改动资金**（差异人工处理）。

设计原则（本次已确认的决策）：

1. **各自暴露端点、对方来拉**：每个"被对账方"暴露一个同构的**对账单查询端点**，"发起方"来拉、谁拉谁比对。
2. **仅落库 + 告警，不自动冲正**：差异只产出清单并推 Telegram，资金修正走现有 `ledger.service.js` 的 `depositReversal`/`payoutReversal` 由人工确认。
3. **四个维度**：订单逐笔（status/amount）、汇总（笔数/金额）、余额、手续费。
4. **覆盖所有商户 + 可扩展 + 可开关**：对账单端点与具体商户无关，天然覆盖全部现有及新增商户；商户可自助开启/关闭每日对账；上游侧抽象成 provider 适配器方法，未来可加 beidou/galaxy 等。

## 二、总体架构

```
                     ┌──────────── 拉 statement ───────────┐
                     ▼                                      │
   paygpo 的商户 ──拉──►  paygpo 下游对账单端点        paygpo ──拉──►  PGPay 上游对账单端点
   (商户侧比对)          POST /api/v1/reconcile/statement   (paygpo 侧比对)  POST /api/merchant/reconcile/statement
        ▲                     ▲                                 │
        └──（可选）paygpo 也可持商户凭证反向拉取，主动核对        └── provider 适配器 getReconStatement()
```

同一份**对账单数据契约**（第四节）在两个方向复用，只是**外层封装各随所在网关的既有商户 API 风格**：

| 方向 | 端点（谁暴露） | 鉴权风格 | 响应封装 |
|---|---|---|---|
| 下游：商户 ↔ paygpo | paygpo 暴露 `POST /api/v1/reconcile/statement` | body 内 `api_key/timestamp/nonce/sign`（同 [`coins-topup-api.md`](./coins-topup-api.md)） | `{ok:true, data:{...}}` |
| 上游：paygpo ↔ PGPay | PGPay 暴露 `POST /api/merchant/reconcile/statement` | header `x-api-key/x-timestamp/x-nonce/x-sign` | `{code:0, data:{...}}` |

> **完全对称的双向核对**：paygpo 持 PGPay 凭证 → 拉 PGPay 对账单 → 在 paygpo 侧比对；PGPay 由 paygpo 签发一枚**只读对账凭证** → 拉 paygpo 下游端点 → 在 PGPay 侧比对。两侧各自独立得到差异清单，即"互相传输一次、双方核对"。普通商户同样用这枚下游端点与 paygpo 核对。

## 三、切日口径

- **业务日 `bizDate`**：`YYYY-MM-DD`，对 **T-1**（默认对昨天）。
- **日窗**：`[bizDate 00:00:00, bizDate+1 00:00:00)`，`Asia/Manila`(+08:00)。**存储时间戳本就是 Manila 本地**（进程 `Asia/Manila`、pool `timezone:'+08:00'`，见 `telegramNotify.service` 的 `dayRange`），故日窗边界用 Manila 本地字符串**直接比较** `finished_at >= ? AND < ?`，**不要** `CONVERT_TZ('+00:00','+08:00')`（那会凭空 +8h、把跨午夜订单错分日）。输出时间戳用 `DATE_FORMAT(col,'%Y-%m-%dT%H:%i:%s+08:00')` 给原值贴 `+08:00` 标签。
- **归属时间锚点**：终态订单按**完成时间**归日（成功/失败落地时刻，`gateway_payment_orders.completed_at`、`gateway_payout_tasks.finished_at`），**不是** `created_at`。这样"D 日创建、D+1 日成功"的单只会出现在 D+1 的对账里，两侧口径一致。
- **在途单**（当日创建但未终结）：单列 `PENDING` 桶，本次不判差异，留待其终结当日再对。

## 四、对账单数据契约（v1，两方向共用）

金额一律 **2 位小数字符串大单位**（如 `"100.00"`），各侧从自身存储转换（paygpo `DECIMAL(18,2)` 直接 `toFixed(2)`；PGPay 侧由其 `amountUtils` 归一）。状态一律归一为 `SUCCESS / FAIL / PENDING`。

**状态归一表**

| 归一态 | paygpo payin | paygpo payout | PGPay payin | PGPay payout |
|---|---|---|---|---|
| `SUCCESS` | success | success | success | success |
| `FAIL` | failed/cancelled/expired | failed/cancelled | failed/expired | failed/rejected/cancelled |
| `PENDING` | pending/processing | pending/running/submitted/**manual** | routing/pending/processing | pending_approval/processing |

**请求参数（data 部分，两方向一致）**

| 字段 | 必填 | 说明 |
|---|---|---|
| `bizDate` | 是 | `YYYY-MM-DD`，T-1 业务日（Manila） |
| `bizType` | 否 | `payin` / `payout` / `all`（默认 `all`） |
| `cursor` | 否 | 分页游标，首页不传 |
| `limit` | 否 | 每页条数，默认 1000，最大 5000 |

**响应 data**

```json
{
  "bizDate": "2026-08-31",
  "currency": "PHP",
  "summary": {
    "payin":  { "SUCCESS": {"count":120,"amount":"120000.00","fee":"1200.00"},
                "FAIL":    {"count":8,"amount":"8000.00","fee":"0.00"},
                "PENDING": {"count":3,"amount":"3000.00","fee":"0.00"} },
    "payout": { "SUCCESS": {"count":45,"amount":"90000.00","fee":"450.00"}, "FAIL": {...}, "PENDING": {...} }
  },
  "balance": { "PHP": { "available": "50000.00", "frozen": "2000.00", "snapshotAt": "2026-09-01T00:00:00+08:00" } },
  "items": [
    { "bizType":"payin", "merchantOrderNo":"M123", "platformOrderNo":"P456",
      "status":"SUCCESS", "amount":"100.00", "fee":"1.00",
      "finishedAt":"2026-08-31T10:00:00+08:00", "createdAt":"2026-08-31T09:59:00+08:00" }
  ],
  "page": { "cursor": "eyJpZCI6MTIzfQ", "hasMore": true },
  "checksum": null,
  "fullChecksum": null
}
```

- **匹配主键** = `platformOrderNo`（PGPay `platform_order_no` = paygpo `provider_order_id`），兜底 `merchantOrderNo`。
- **`items` 排序**：`(finishedAt, id)` 升序，保证分页稳定。
- **`fullChecksum`**：整批（全部分页合并、按 `platformOrderNo` 排序）逐字段拼接串的 `sha256`，仅在最后一页（`hasMore=false`）返回；发起方用它校验有没有漏页/被篡改。逐字段串定义：`bizType|merchantOrderNo|platformOrderNo|status|amount|fee` 用 `\n` 连接。

## 五、四维度对账规则（发起方侧执行）

设「本地」= 拉取方自己的账、「对方」= 对账单返回方。

**① 订单逐笔** — 以 `platformOrderNo` 全外连接两侧终态集合，逐笔归类：

| 差异类型 | 定义 | 危险级 |
|---|---|---|
| `MATCHED` 平account | 两侧都有、终态一致、amount 与 fee 均一致 | — |
| `STATUS_MISMATCH` 状态不一致 | 两侧都有但终态不同（尤其一方 SUCCESS 一方 FAIL） | 高（资金风险） |
| `AMOUNT_MISMATCH` 金额不一致 | 终态一致但 amount 不一致 | 高 |
| `FEE_MISMATCH` 手续费不一致 | amount 一致、仅 fee 不一致 | 中（单列，不影响本金平account判定） |
| `LOCAL_ONLY` 我方单边账 | 仅本地有终态、对方无此单 | 高 |
| `REMOTE_ONLY` 对方单边账 | 仅对方有终态、本地无 | 高 |
| `PENDING_INFLIGHT` 在途未达 | 任一方为 PENDING | 低（不判差异，留待次日） |

**② 汇总** — 比对两侧 `summary.payin/payout` 的 `SUCCESS/FAIL` 笔数与金额；不一致即整体不平account，用于快速判断"今天平不平"，逐笔差异是其明细。

**③ 手续费** — 逐笔比 `fee`（`FEE_MISMATCH`）+ 汇总比 `summary.*.fee`。手续费差异**单列不阻断本金平account**，因两侧费率快照口径可能不同。

**④ 余额** — 余额是时点量、实时漂移，故按**账务自洽 + 双侧净额一致**两层校验，而非直接比期末数：
- 单侧自洽：`期初余额 + 当日净变动 = 期末余额`（净变动 = payin_credit − payout_debit − fee，取自 `gateway_merchant_balance_logs`），不成立说明本地账有漏记/串账。
- 双侧一致：比对两侧「当日净变动」是否相等。
- 期末 `available/frozen` 快照落入 `recon_batch` 供趋势观察与人工核查。

## 六、落库表（新增迁移 `backend/src/migrations/`）

新增文件（幂等 DDL，`CREATE TABLE IF NOT EXISTS`）：`YYYYMMDD_reconciliation.sql`

```sql
CREATE TABLE IF NOT EXISTS gateway_recon_batch (
  id            BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  counterparty  VARCHAR(64)  NOT NULL,          -- 上游: provider_code(如 'pgpay'); 下游: 'merchant:<merchant_id>'
  direction     ENUM('upstream','downstream') NOT NULL,
  biz_date      DATE         NOT NULL,
  currency      CHAR(3)      NOT NULL DEFAULT 'PHP',
  local_summary_json  JSON    NULL,             -- 本地汇总
  remote_summary_json JSON    NULL,             -- 对方对账单汇总
  balance_json        JSON    NULL,             -- 双侧余额/净额快照
  diff_count    INT          NOT NULL DEFAULT 0,
  status        ENUM('running','balanced','diff','error') NOT NULL DEFAULT 'running',
  local_checksum  CHAR(64)   NULL,
  remote_checksum CHAR(64)   NULL,
  error_message VARCHAR(500) NULL,
  started_at    DATETIME     NULL,
  finished_at   DATETIME     NULL,
  created_at    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  UNIQUE KEY uk_recon_batch (counterparty, direction, biz_date),   -- 幂等键，支持重跑
  KEY idx_biz_date (biz_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS gateway_recon_diff (
  id            BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  batch_id      BIGINT UNSIGNED NOT NULL,
  biz_type      ENUM('payin','payout') NOT NULL,
  diff_type     ENUM('STATUS_MISMATCH','AMOUNT_MISMATCH','FEE_MISMATCH','LOCAL_ONLY','REMOTE_ONLY') NOT NULL,
  merchant_order_no VARCHAR(64) NULL,
  platform_order_no VARCHAR(64) NULL,
  local_status  VARCHAR(16)  NULL,
  remote_status VARCHAR(16)  NULL,
  local_amount  DECIMAL(18,2) NULL,
  remote_amount DECIMAL(18,2) NULL,
  local_fee     DECIMAL(18,2) NULL,
  remote_fee    DECIMAL(18,2) NULL,
  resolved      TINYINT      NOT NULL DEFAULT 0,
  resolved_by   BIGINT UNSIGNED NULL,
  resolved_at   DATETIME     NULL,
  resolve_note  VARCHAR(500) NULL,
  created_at    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  KEY idx_batch (batch_id),
  KEY idx_platform_order (platform_order_no)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

商户开关（同一迁移，幂等 `ADD COLUMN`，runner 跳过 1060）：

```sql
ALTER TABLE gateway_merchants ADD COLUMN daily_recon_enabled TINYINT NOT NULL DEFAULT 0;
ALTER TABLE gateway_merchants ADD COLUMN recon_alert_url VARCHAR(255) NULL;   -- 可选：差异告警回调
```

## 七、代码落点

| 组件 | 位置 | 说明 |
|---|---|---|
| 对账单服务（构造 statement） | `backend/src/services/reconStatement.service.js`（新增） | 按 bizDate 聚合本地订单/余额，产出第四节数据契约；下游端点与上游拉取的自检都复用它 |
| 下游端点（面向商户） | `backend/src/routes/gateway/reconcile.routes.js`（新增） | `POST /api/v1/reconcile/statement`，沿用现有商户鉴权中间件；受 `daily_recon_enabled` 管控 |
| 上游拉取 + provider 适配 | `backend/src/providers/payment/pgpay.provider.js` 增 `getReconStatement(creds,{bizDate,bizType,cursor})` | 调 PGPay `POST /api/merchant/reconcile/statement`，复用现有 `request()`/`sign()` |
| 差异引擎 | `backend/src/services/reconDiff.service.js`（新增） | 第五节四维度比对 + 写 `recon_batch`/`recon_diff` |
| 调度 job | `backend/src/jobs/dailyReconciliation.js`（新增），在 `server.js start()` 注册 | 仿 `telegramDailyReport.js`：Manila 固定时间跑 T-1；先跑上游(PGPay)，再遍历 `daily_recon_enabled=1` 的商户跑下游 |
| 告警 | 复用 `telegramNotify.service.js` | 有差异时推汇总 + Top N 差异明细 |
| 资金修正（人工触发） | 复用 `ledger.service.js` `depositReversal`/`payoutReversal` | 幂等键 `uk_ref (ref_type, ref_id, change_type)`，绝不绕过账务 |

## 八、幂等、安全、可靠性

- **批次幂等**：`recon_batch` 唯一键 `(counterparty, direction, biz_date)`；重跑先按键 `DELETE` 旧 diff 再重算，或 `UPSERT` 批次。可安全重复执行。
- **签名**：复用现成 HMAC-SHA256（下游同 `coins-topup-api.md`，上游同 `pgpay.provider.js`），排除 `sign` 字段、去空值、ASCII 升序。时间戳 ±5 分钟、nonce 防重放沿用现有中间件。
- **完整性**：`fullChecksum` 校验分页无漏；不一致直接判 `error` 并告警，不出对账结论。
- **只读**：对账全过程只读账、只写 `recon_*` 表，**不触碰** `gateway_*_orders`/`balances`/`ledger`。
- **失败可重试**：拉取超时/HTTP 错误 → 批次置 `error`，job 下轮或人工重跑。
- **时区**：进程 `Asia/Manila`、pool `timezone:'+08:00'`——存储时间戳已是 Manila 本地。日窗边界用 Manila 本地字符串直接比较，**不做** `CONVERT_TZ` 平移（与现有 `telegramNotify.service` 日报口径一致）；输出时间戳贴 `+08:00` 标签。注意 CLAUDE.md 里 `CONVERT_TZ('+00:00','+08:00')` 的写法对本运行时数据会双重偏移，勿照搬。

## 九、可扩展性

- **多上游 provider**：`getReconStatement()` 进 provider 适配器接口，PGPay 先实现；beidou/galaxy/ezpay/starpay 后续各自实现即自动纳入上游对账，job 遍历"支持对账"的 provider。
- **全体商户**：下游端点与商户无关，新增商户默认覆盖；`daily_recon_enabled` 逐户开关，`recon_alert_url` 逐户告警。
- **对账维度**：`reconDiff.service` 的四维度可插拔，未来加"渠道维度""国家维度"只加聚合分组。

## 十、实施清单（开工前必做的核实项）

1. **确认 PGPay 侧金额存储单位**：`SHOW CREATE TABLE payin_orders` 看 `amount/fee` 是 `DECIMAL(18,2)` 还是 `BIGINT`（CLAUDE.md 与迁移 021 说法需当面核实），据此写序列化转换；wire 层统一 2dp 字符串不受影响。
2. **确认 PGPay 是否已有对账端点**：若无，需 PGPay 侧先实现 `POST /api/merchant/reconcile/statement`（见 PGPay 仓设计文档）。
3. **确认 paygpo 商户鉴权中间件**签名口径与 `coins-topup-api.md` 一致（body 签名、timestamp/nonce 参与排序）。
4. **给 PGPay 签发 paygpo 只读对账凭证**（如需 PGPay 侧也主动拉 paygpo 做双向核对）。
5. **确定 job 运行时间**（避开 `telegramDailyReport` 与其它日终任务，错峰）。
6. **确定 payout 冻结口径**在对账中的处理（`frozen_balance` 与在途 payout 的关系）。
```
