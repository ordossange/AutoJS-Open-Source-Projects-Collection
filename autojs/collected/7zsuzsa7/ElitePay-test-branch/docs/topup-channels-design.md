# 内充通道通用化设计(Topup Channels)

> 状态:**Phase 0–2 已实现**(2026-08-15,通用底座 + Coins 迁到通用引擎,已本机验证)。目标读者:网关后端。
> 已落地文件:迁移 `20260815_topup_generic_schema.sql`、`services/topupEngine.service.js`、`services/topup/providers/{index,coins}.js`、`jobs/topupPoller.js`;路由(gateway/merchant/admin topup·coins)与 server.js poller 已切到 engine。银行/USDT provider 与前端多通道 Tab 待后续 Phase。
> 目标:把当前「Coins 专用」的内充池,重构为**通道无关(channel-agnostic)** 的通用底座,
> 让 **银行账号(InstaPay)/ USDT 链上自动 / 更多 Coins 号**都作为「Provider」插进来,而不是每加一个通道复制一整套表+服务+轮巡。

---

## 1. 背景与问题

内充(merchant top-up)现在有三种形态,各自独立演化,已经开始互相打架:

| 通道 | 现状 | 形态 | 匹配 / 幂等键 | 自动化 |
|---|---|---|---|---|
| **Coins** | 成熟 | **账号池**(专号/按金额共享) | `coinsWeb.received()` 入账,金额+时间窗;`coins_tx_id` UNIQUE | ✅ 轮巡自动上分 |
| **USDT** | 手工 | **固定地址**(商户挂 `usdt_address`) | `usdt_tx_hash` UNIQUE,`usdt_amount/usdt_rate` | ❌ 手工传 hash + 后台确认 |
| **银行转账** | 手工 | 后台**手动指派**一个收款账号 | `assigned_bank_name/account_no` + 收据 | ❌ 人工核收据 |

### 已经暴露的三个耦合/分裂点

1. **`payment_method` 语义混乱**:同一列既存 `PHP/USDT`(币种维度),又存 `COINS`(通道维度)。
2. **每通道往主表塞专属列**:`coins_account_id / coins_tx_id`、`usdt_amount / usdt_rate / usdt_tx_hash`。再加银行 = 第三组 `bank_*` 列 + 一张 `bank_topup_accounts` 表 + 一个 `bankTopup.service` + 一个 `bankPoller`。**复制粘贴爆炸**。
3. **状态词表分裂**(隐藏隐患):
   - 手工收据流:`assigned / paid_submitted / confirmed / cancelled`
   - Coins 流:`pending / waiting_payment / paid_submitted / success / expired / failed`
   通用化必须顺带统一成一套状态机。

### 为什么现在做

**第 2、第 3 份复制粘贴还没写出来之前**抽象,收益最大、迁移面最小。等银行 + USDT-auto 各自成型再抽,就要动三套线上资金逻辑。

---

## 2. 设计目标 / 非目标

**目标**
- 一套通用**订单生命周期 + 记账 + 回调 + 过期**主干,通道无关。
- **Provider(策略)接口**:每个通道只实现「怎么拉入账 / 怎么匹配 / 幂等键」这一小块。
- 通用数据模型同时支持两种 **mode**:`pool`(Coins、银行)与 `fixed_address`(USDT)。
- 通道可通过配置启停 + 各自「观测/自动上分」开关。
- 池水平扩容零改代码(加账号即可),与 coins-web 的 scan/harvest 自动接入闭环([§12](#12-与-coins-web-scanharvest-的衔接)))。

**推进原则:对账先手动,自动化后置(重要)**
- 每个新通道**先以「人工确认到账」上线**:运营核对收款(银行到账/USDT 到账)后在后台点确认 → 走通用 `creditTopup` 上分。
- 通道的**自动拉入账 `fetchIncoming` / 轮巡是可选的后续升级**,跑通并对账无误后再逐通道开启。
- 因此 `Provider` 的 `fetchIncoming/match` 是**可选实现**;引擎必须原生支持「无 Provider 自动扫描、纯人工确认」的通道。
- Coins 已跑通自动,保持自动;银行/USDT 先手动,后自动。

**非目标**
- 不改动商户可用余额 / 账本 / 手续费(`feeCalculation`)的既有口径——通用层**复用**它们。
- 不追求一次性删掉旧列;走**加列 + 回填 + 双跑对账 + 灰度**,最后再退役旧列。
- 本文档不含代码改动;是后续分阶段实现的依据。

---

## 3. 核心抽象:Channel × Mode × Provider

```
                         ┌─────────────────────────────────────────────┐
                         │            通用主干  topupEngine              │
   商户/开放API 建单 ──▶  │  createOrder → assign(pool) / bindAddress    │
                         │  pollOnce → provider.fetchIncoming + match   │
                         │  creditTopup(记账/扣费/账本/置 success/幂等) │
                         │  expireOverdue / callbacks(回调重试)         │
                         └───────────────┬─────────────────────────────┘
                                         │ 按 channel 分发
              ┌──────────────────────────┼──────────────────────────┐
              ▼                          ▼                          ▼
     providers/coins.js         providers/bank.js         providers/usdt.js
     mode = pool                mode = pool               mode = fixed_address
     fetchIncoming=coinsWeb     fetchIncoming=银行入账源   fetchIncoming=TRC20链查询
     match=金额+时间窗          match=金额+时间窗          match=金额+地址+hash
```

- **Channel**:业务通道枚举 `COINS / BANK / USDT`(可扩)。
- **Mode**:决定"收款账号"的分配方式。
  - `pool`:从账号池 LRU 独占/按金额共享地分一个收款账号给该单(Coins、银行)。
  - `fixed_address`:不分账号,商户/通道用一个固定收款地址;靠金额(+地址+hash/备注)匹配(USDT)。
- **Provider**:通道专属的三件事——拉入账、匹配、幂等键。**唯一需要为每个通道单独写的东西。**

---

## 4. 通用数据模型

### 4.1 通用收款账号池 `topup_accounts`(取代 `coins_topup_accounts`)

```sql
CREATE TABLE IF NOT EXISTS topup_accounts (
  id               BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  channel          VARCHAR(16)  NOT NULL COMMENT '通道: COINS/BANK/USDT',
  account_ref      VARCHAR(64)  NOT NULL COMMENT '通道内账号引用:coins acc id / 银行账号 / usdt 地址',
  label            VARCHAR(64)  NULL,
  -- 展示给商户的收款信息(不同通道填不同字段;也可后续收进 meta JSON)
  receiver_name    VARCHAR(120) NULL,
  receiver_phone   VARCHAR(64)  NULL COMMENT 'Coins 收款手机号',
  receiver_bank    VARCHAR(64)  NULL COMMENT '银行名',
  receiver_account VARCHAR(64)  NULL COMMENT '银行账号 / USDT 地址',
  meta             JSON         NULL COMMENT '通道特有扩展(如 usdt 链、限额)',
  enabled          TINYINT      NOT NULL DEFAULT 1,
  -- pool 独占绑定(fixed_address 通道不用这三列)
  bound_topup_id   BIGINT UNSIGNED NULL,
  bound_at         DATETIME     NULL,
  last_assigned_at DATETIME     NULL COMMENT 'LRU 分散',
  -- 收款限额(风控):NULL=不限。当日/当月累计收款达上限的账号不再被 assign 分配。
  daily_limit      DECIMAL(18,2) NULL COMMENT '单账号当日收款上限(通道币种)',
  monthly_limit    DECIMAL(18,2) NULL COMMENT '单账号当月收款上限(通道币种)',
  created_at       DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at       DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uq_channel_ref (channel, account_ref),
  KEY idx_free (channel, enabled, bound_topup_id, last_assigned_at),
  KEY idx_bound (bound_topup_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='通用内充收款账号池(多通道)';
```

> `coins_topup_accounts` 的所有语义都能一对一映射进来(`coins_account_id→account_ref`, `channel='COINS'`)。

### 4.2 主表 `gateway_merchant_topups` 通用列

**新增通用列**(取代 `coins_account_id/coins_tx_id`,并让 USDT 的 hash 归一):

```sql
ALTER TABLE gateway_merchant_topups
  ADD COLUMN channel             VARCHAR(16)  NULL COMMENT '通道 COINS/BANK/USDT' AFTER payment_method,
  ADD COLUMN channel_account_ref VARCHAR(64)  NULL COMMENT '分配/绑定的收款账号引用' AFTER channel,
  ADD COLUMN channel_tx_id       VARCHAR(80)  NULL COMMENT '通道入账幂等键(coins txId/usdt hash/银行流水号)',
  ADD UNIQUE KEY uq_channel_tx (channel_tx_id);
```

- `channel` 成为**唯一的通道维度**;`payment_method` 回归**只表币种/支付币种**(PHP / USDT-as-settlement),或直接弃用改由 `currency` + `channel` 表达(见 §9 迁移)。
- `channel_tx_id` **全局唯一**=一笔通道入账只能给一单上分一次(硬幂等,替代 `coins_tx_id`/`usdt_tx_hash` 两个 UNIQUE)。
- USDT 的 `usdt_amount/usdt_rate` 属于"金额换算"信息,保留在主表或收进 `channel_meta JSON`(见 §6.3)。

### 4.3 通用通道设置 `topup_channel_settings`(取代单行 `coins_settings`)

```sql
CREATE TABLE IF NOT EXISTS topup_channel_settings (
  channel      VARCHAR(16) NOT NULL PRIMARY KEY,
  enabled      TINYINT NOT NULL DEFAULT 1 COMMENT '通道总开关',
  auto_credit  TINYINT NOT NULL DEFAULT 0 COMMENT '1=自动上分(真动钱) 0=观测',
  config       JSON    NULL COMMENT '通道级配置(轮巡间隔/宽限/汇率源等)',
  updated_at   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO topup_channel_settings (channel, auto_credit) VALUES
  ('COINS', 0), ('BANK', 0), ('USDT', 0)
  ON DUPLICATE KEY UPDATE channel=channel;
```

> 每通道独立的**观测/自动上分闸**——银行先观测跑对账、Coins 已上线自动,可分别控制,不再一个全局开关。

### 4.4 统一状态机(修分裂)

目标统一为一套:

```
pending ──assign/bind──▶ waiting_payment ──商户声明已付──▶ paid_submitted
   └────────────────────────┴──────────────────────────────┴──▶ success   (匹配到账/上分)
                                                             ├──▶ expired   (超时未到账)
                                                             └──▶ failed    (人工驳回/异常)
```

- 手工收据流的 `assigned→waiting_payment`、`confirmed→success`、`cancelled→failed` 做一次数据迁移对齐(见 §9)。
- 迁移期用视图/映射函数兼容旧值,避免前端/回调破。

---

## 5. Provider 接口

一个 Provider 只实现通道专属的三件事;其余全部由 `topupEngine` 提供。

```js
/** @typedef {Object} Incoming  一笔通道入账(已归一)
 *  @property {string} txId    唯一入账标识(→ channel_tx_id)
 *  @property {number} amount  到账金额(通道币种)
 *  @property {string} time    ISO 时间
 *  @property {object} [raw]   原始数据(排错用)
 */

/** @typedef {Object} TopupProvider
 *  @property {string} channel               'COINS' | 'BANK' | 'USDT'
 *  @property {'pool'|'fixed_address'} mode
 *  @property {boolean} [autoPoll]           false/缺省 = 纯人工确认(引擎不自动扫入账)
 *
 *  // 【可选,autoPoll 通道才实现】拉某收款账号/地址的最近入账
 *  //   pool: account=分配的账号引用;fixed: account=商户绑定地址
 *  @property {(account: string, opts:{days,pages}) => Promise<Incoming[]>} [fetchIncoming]
 *
 *  // 【可选,autoPoll 通道才实现】从入账列表给订单挑一笔匹配,挑不到返回 null
 *  @property {(order, list: Incoming[], used: Set<string>) => Incoming|null} [match]
 *
 *  // fixed_address 专用:给订单确定收款地址(pool 模式不实现,走通用 assign)
 *  @property {(order) => Promise<{account_ref, receiver}>} [resolveAddress]
 *
 *  // 可选:金额换算(如 PHP→USDT),写回订单
 *  @property {(order) => Promise<{payAmount, rate, currency}>} [quote]
 */
```

`match` 内联通用匹配工具(金额容差、时间窗宽限)供 pool 类 Provider 复用;通道只写差异部分。

---

## 6. 三个 Provider 的具体设计

### 6.1 `providers/coins.js`(pool,现有逻辑搬迁)

- `mode='pool'`
- `fetchIncoming(accId,{days,pages}) = coinsWeb.received(accId, days, pages)` → 归一成 `Incoming{txId,amount,time}`
- `match` = 现有「金额 ±0.01 + 入账时间 ≥ 建单时刻−15min 宽限」
- 幂等键 = Coins `txId`
- **迁移**:`coinsTopup.service.js` 的 `assign/creditTopup/pollOnce` 主体上移到 `topupEngine`;本文件只留 `fetchIncoming/match`。行为逐字节等价,便于灰度对拍。

### 6.2 `providers/bank.js`(pool,新建,InstaPay)

- `mode='pool'`,池分配/共享金额逻辑**与 Coins 完全共用** `topupEngine.assign`。
- 收款账号 = 银行名 + 账号 + 户名(`receiver_bank/receiver_account/receiver_name`)。
- **上线即用:`autoPoll=false`,纯人工确认**——运营核对 InstaPay 到账后在后台点确认(`confirmManual`,`ref`=银行流水号防重)→ 上分。**这是先上的形态。**
- **自动入账(后续升级,`autoPoll=true`)**入账源三选一,跑通对账后再开:
  1. **短信解析**:收款卡绑定手机,到账短信 → 复用 [[project_gpo_gcash_sms_autoreply]] / maochi 短信网关解析(金额+对手+时间)。
  2. **银行 App 协议服务**:UnionBank/Netbank 等 API 或已逆向的协议服务查流水(类似 coins-web 独立服务)。
  3. **对账文件**:定时导入银行流水 CSV。
- `match`(自动阶段)= 金额 + 时间窗(同 Coins);幂等键 = 银行流水号 / 短信 ref。

### 6.3 `providers/usdt.js`(fixed_address,新建)

- `mode='fixed_address'`:不进池。**每商户一个固定收款地址**(= 现有 `gateway_merchants.usdt_address`,一对一),不用平台统一归集。
- `resolveAddress(order)` = 返回该商户的 TRC20 地址;`quote(order)` = 取 PHP→USDT 汇率、算 `usdt_amount`(复用现有汇率逻辑)。
- **上线即用:`autoPoll=false`,人工确认**——商户付款后提交 txHash / 运营核对到账 → `confirmManual`(`ref`=txHash)上分。**这是先上的形态**(现有手工流并入)。
- **自动入账(后续升级,`autoPoll=true`)**:`fetchIncoming(address)` = **TRC20 链上查询**(TronGrid / 自建节点 / Tronscan)该商户地址最近 USDT 转入;`match` = 金额(±容差)+ 未用过的 `txHash`。
- 幂等键 = `txHash`(即现 `usdt_tx_hash`,归一进 `channel_tx_id`)。
- **同商户同额撞单**:一个商户地址上多笔相同 USDT 金额难区分 → 建议**每单唯一金额尾数**(现有 dup 约束已在应用层挡同额待付单)。

> **已定**:USDT = 每商户一地址;银行/USDT 均先人工确认、后自动。
> **仍开放(仅影响自动阶段,不阻塞通用层与人工上线)**:银行自动入账源选哪条。

---

## 7. 通用服务层与轮巡器改造

### 7.1 `services/topupEngine.service.js`(新,主干)

从 `coinsTopup.service.js` 上移、去 Coins 化:

- `getSettings(channel) / setAutoCredit(channel,on)` ← 读 `topup_channel_settings`
- `assign(topupId, channel)`:pool 模式的 LRU + 按金额独占(现 Coins `assign` 泛化,过滤 `channel`)
- `releaseByTopup(topupId)`:清 `topup_accounts.bound_topup_id`
- `creditTopup(topupId, incoming)`:**记账主干完全复用**(fee 计算、`gateway_merchant_balances`、`balance_logs`、置 success、`channel_tx_id` 幂等、回调)。只把 remark 里的 "Coins" 换成 `${order.channel}`。
- `confirmManual(topupId, {received_amount, ref, operator})`:**人工确认到账**(所有通道通用,新通道上线第一步)。运营核对后调用 → 组装 `incoming{txId:ref, amount:received_amount}` → 同一 `creditTopup` 路径上分。`ref` 落 `channel_tx_id` 保幂等(防重复确认)。已存在的手工收据确认逻辑并入此口。
- `pollOnce()`:遍历所有 **`autoPoll=true` 且已启用**的通道 → 取该通道待付单 → 按账号/地址分组 → `provider.fetchIncoming` + `provider.match` → `creditTopup`。非 autoPoll 通道跳过(只走 `confirmManual`)。
- `expireOverdue()`:过滤条件从 `payment_method='COINS'` 改为通用(所有 pool 通道超时释放账号 + fixed_address 通道超时置 expired)
- `retryTopupCallbacks()` / `fireTopupCallback()`:**原样复用**(本就通道无关)

### 7.2 轮巡器 `jobs/topupPoller.js`(取代 `coinsTopupPoller.js`)

- 一个 poller 驱动**所有通道**;每 tick = `topupEngine.pollOnce()`(内部按通道分发)+ `expireOverdue()` + `retryTopupCallbacks()`。
- 通道各自的 `fetchIncoming` 可能耗时不同(Coins 内网、USDT 链上、银行短信)→ 通道间可并行、通道内串行;单实例防重入(现有 `_running` 机制)。
- 启动条件从「配了 coins-web」放宽为「至少一个通道 enabled 且其 Provider 就绪」。

---

### 7.3 账号收款限额(日 / 月)

每个 `topup_accounts` 账号可设 `daily_limit` / `monthly_limit`(通道币种;NULL=不限)。达上限的账号在 `assign` 时被排除,自动把流量分到其它号——量大时靠加号 + 限额分摊单号风控额度。

**累计口径 = 从账本实时算,不用会滚动计数器**(计数器易漂移/漏重置;资金系统以账本为准):

- **已实现(realized)**:该账号名下 `status='success'` 且 `confirmed_at` 落在当日/当月窗口内的 `received_amount` 之和。
- **已预占(reserved)**:该账号当前挂着的待付单(`pending/waiting_payment/paid_submitted` 且未过期)的 `amount` 之和——**必须计入**,否则会给一个"已实现没超但在途会超"的号继续分单,导致到账时集体超限。
- **窗口时区 = Asia/Manila(UTC+8)**:"当日"= 马尼拉自然日,"当月"= 马尼拉自然月。跨时区结算会算错边界,须在 SQL 里用 `CONVERT_TZ`(或存储即 +8)统一。

**`assign` 选号谓词(在现有 enabled + 同金额独占 + LRU 之上再加)**:

```sql
-- 令 :amt = 本单金额;窗口用马尼拉时区
AND ( a.daily_limit IS NULL OR
      :amt + realized_today(a) + reserved_pending(a) <= a.daily_limit )
AND ( a.monthly_limit IS NULL OR
      :amt + realized_month(a) + reserved_pending(a) <= a.monthly_limit )
```

其中(子查询,均带 `channel_account_ref` + 时间索引):

```sql
-- realized_today(a)
SELECT COALESCE(SUM(received_amount),0) FROM gateway_merchant_topups t
 WHERE t.channel_account_ref = a.account_ref AND t.channel = a.channel
   AND t.status='success'
   AND DATE(CONVERT_TZ(t.confirmed_at,'+00:00','+08:00')) = DATE(CONVERT_TZ(NOW(),'+00:00','+08:00'))

-- realized_month(a):同上,条件换成 同年同月(马尼拉)
-- reserved_pending(a)
SELECT COALESCE(SUM(amount),0) FROM gateway_merchant_topups t
 WHERE t.channel_account_ref = a.account_ref AND t.channel = a.channel
   AND t.status IN ('pending','waiting_payment','paid_submitted')
   AND (t.expire_at IS NULL OR t.expire_at > NOW())
```

- 建索引 `idx_acct_window (channel, channel_account_ref, status, confirmed_at)` 支撑上述聚合。
- **性能**:池不大(几十~上百号)时子查询可接受;号很多时可加**每账号轻量计数缓存**(`received_today/received_month/counter_date`),写在 `creditTopup` 事务内递增、跨日/跨月惰性重置,但**以账本为对账基准**定期校正。起步先用账本直算,简单可靠。
- **后台展示**:池列表每个号显示「今日已收 / 日限额」「本月已收 / 月限额」+ 进度条;达限的号标灰(仍显示但不分配)。
- **fixed_address 通道(USDT)**:限额语义可选——按地址维度同样用上述账本聚合;若用平台统一归集地址则限额挂在通道级而非账号级。

## 8. API / 路由改造

### 8.1 开放 API `POST /api/v1/topup/create`

- 请求加可选 `channel`(默认 `COINS` 保持向后兼容);校验商户对该通道是否开通。
- 分发:`pool` 通道 → `topupEngine.assign` 返回收款账号;`fixed_address` → `provider.resolveAddress + quote` 返回地址+应付 USDT。
- 响应 `channel` 字段已在返回体里(现在硬编码 `'COINS'`,改成实际通道)。
- `/query` 返回加 `channel`。

### 8.2 后台 `admin/coins.routes.js` → `admin/topup.routes.js`

- 池管理接口泛化:`/pool?channel=BANK`、`/pool`(增改/启停/**设日限额+月限额**)、`/topups/:id/assign`、`/poller/status`、每通道 `auto_credit` 开关。
- `/ops/coins` 页 → `/ops/topup`,顶部通道 Tab(Coins / 银行 / USDT),各自的池 + 观测/自动开关 + 上分记录。
- 池列表每账号展示:今日已收/日限额、本月已收/月限额(进度条),达限标灰。

### 8.3 商户端 `merchant/topups.routes.js`

- 现有 `payment_method` 分支(COINS/USDT/手工)统一成 `channel` 分发到 `topupEngine`;去掉三段重复的建单+分配代码。
- meta 接口(可用银行、USDT 汇率、商户 USDT 地址)按开通通道返回。

---

## 9. 迁移与灰度策略(线上资金系统,务必分步)

> 原则:**加列不删列、先回填、再双跑对账、后切流、最后退役**。任何一步可独立回滚。

**Phase 0 — 加通用结构(纯加,零风险)**
- 建 `topup_accounts` / `topup_channel_settings`;主表加 `channel / channel_account_ref / channel_tx_id`(+UNIQUE)。
- 回填:`coins_topup_accounts → topup_accounts`(channel=COINS);主表 `coins_account_id→channel_account_ref`、`coins_tx_id→channel_tx_id`、`payment_method='COINS'→channel='COINS'`;USDT 行 `usdt_tx_hash→channel_tx_id`、`channel='USDT'`。
- `topup_channel_settings.COINS.auto_credit` ← 现 `coins_settings.auto_credit`。

**Phase 1 — 通用层与旧逻辑双写/双读对拍**
- 上 `topupEngine + providers/coins.js`,与现 `coinsTopup.service` **并行跑**(读同数据,比对 `assign/match/credit` 结果一致)。观测无差异后切换 Coins 走通用层。

**Phase 2 — 退役 Coins 专用代码**
- 删 `coinsTopup.service.js` 里已上移的部分(留薄 provider);`coinsTopupPoller → topupPoller`。

**Phase 3 — 接入银行通道(人工确认先行)**
- `providers/bank.js`(`autoPoll=false`)+ 通用池 + 后台 Tab + `confirmManual`。运营人工核收款上分,跑量对账。
- 后续:选定入账源 → 实现 `fetchIncoming/match` → 开 `autoPoll=true` + `BANK.auto_credit=1`。

**Phase 4 — 接入 USDT 通道(人工确认先行)**
- `providers/usdt.js`(`mode=fixed_address, autoPoll=false`,每商户地址)+ `confirmManual`(txHash 幂等),并入现有手工流。
- 后续:TRC20 链上扫描 → 开 `autoPoll=true` 自动上分。

**Phase 5 — 退役旧列**
- 确认无引用后,删 `coins_account_id/coins_tx_id`、`usdt_*` 冗余、统一状态枚举、`payment_method` 收敛为币种或弃用。

---

## 10. 风险与回滚

- **记账幂等**:通用 `channel_tx_id` UNIQUE 是最后防线;回填时确保 `coins_tx_id/usdt_tx_hash` 无跨通道撞值(加 `channel` 前缀或分段命名规避)。
- **同额撞单**:pool 模式已有「同账号不并存同金额待付单」约束;USDT fixed_address 需靠唯一金额尾数/子地址,设计时定死。
- **双跑期数据一致**:Phase 1 只读比对、不双写动钱,避免两条路径同时上分。
- **回滚**:每个 Phase 只加不删,任何阶段可关掉通用层开关回退到旧路径,直到 Phase 5 才真正不可逆。

---

## 11. 落地检查清单(供实现时拆 issue)

- [x] Phase 0 迁移脚本 `20260815_topup_generic_schema.sql`(加表/加列/回填,幂等,本机跑通)
- [x] `services/topupEngine.service.js`(assign/credit/poll/expire/callbacks 泛化)
- [x] `assign` 加日/月收款限额排除(realized+reserved,马尼拉时区)+ 聚合索引
- [x] `confirmManual` 通用人工确认到账(后台确认按钮待接线)
- [x] `services/topup/providers/{index,coins}.js`(bank/usdt 待建)
- [x] `jobs/topupPoller.js`(多通道)+ server.js 切换(摘旧 coinsTopupPoller)
- [x] `routes/gateway·merchant·admin topups`/`admin coins` 切到 engine(路由面不变,coins_account_id↔account_ref 兼容)
- [x] 前端 CoinsView 池表加日/月限额列 + 编辑(dist 已重建)
- [ ] 银行/USDT provider(人工确认先行)+ 前端多通道 Tab(`/ops/topup`)
- [ ] 状态词表统一迁移 + 兼容映射
- [ ] Phase 5 退役旧列(coins_account_id/coins_tx_id/usdt_*)+ 删旧 coinsTopup.service/coinsTopupPoller(现为无引用死代码,留作回滚)迁移

---

## 12. 与 coins-web scan/harvest 的衔接(Coins 号扩容)

「更多 Coins 号扩容」在本模型下是**纯加账号**,零改代码:

- coins-web 端:比特浏览器多开 profile 人工登录 → `scan-accounts` 自动接入建 `accN` + `harvest` 传会话(已闭环)。
- 网关端:后台「内充池」把 `accN` 加进 `topup_accounts(channel='COINS')`、填收款手机号、`enabled=1` → 立即参与 `assign` 分流。
- 池越大,`assign` 的「按金额独占 + LRU 分散」越能抗并发撞单、分摊单号限额。

> 相关:coins-web 的 scan/harvest 稳定性优化(跨进程锁防并发驱动比特窗口的假阴性、scan 内联上传免双开窗)见另一条线,对扩容后的多号 harvest 直接受益。相关记忆 [[project_coins_ph_reverse]]。
