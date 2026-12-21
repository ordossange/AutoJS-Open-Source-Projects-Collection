'use strict';

/**
 * GPO 代收状态同步。规划见 docs/gpo-deposit-checkout-plan.md §15。
 *
 * 每 tick(DEPOSIT_STATUS_SYNC_MS,默认 60s):
 *   1) 对在途尝试(allocated/cashout_submitted/waiting_sms/processing)判定成败:
 *        · 关联的底层手动订单(gpo_manual_transfers)success  → 代收订单标成功
 *        · 底层订单(gpo_account_orders)映射为 failed        → 代收订单标失败
 *        · best-effort:用账号已缓存的会话 token 轮询 getOrderStatus(不强制重登,避免登陆风暴)
 *      成功走 deposit.markDepositSuccess(via:'gpo_status')(幂等、只上分一次)。
 *   2) 过期处理(§15.2):expired_at 已过且仍在活态的订单 —— 若底层其实已成功则转 'manual'
 *      人工复核(不自动上分);**已经提交给 GPO 但上游没回的转 confirming**(见 deposit.expireOrder),
 *      只有从头到尾没提交过的才判 expired。
 *   2b) confirming 兜底:超过 DEPOSIT_CONFIRM_MAX_MIN 仍无终态 → 转人工复核。
 *   2c) manual 回扫(慢节拍 DEPOSIT_MANUAL_SWEEP_MS):manual 名义上是终态,实际是
 *       「等人看」,上游之后完全可能给出真终态。不扫它 = 一笔单进了 manual 就再也
 *       没有任何东西会看它。上分仍然只走 markDepositSuccess(证据校验不绕)。
 *   3) 回调重试(退避):notify pending/failed 的订单再发。
 *
 * 说明:底层 GPO 轮询/余额同步主要由 manualTransferStatusSync + syncGpoAccountOrders 负责,
 * 手动订单成功时会经 manualTransfer.creditCashOutSuccess 的 hook 近实时触发上分;本 job 为兜底对账。
 */

const pool = require('../config/db');
const gpo = require('../providers/gpo/gpo-api.provider');
const { resolveProxyForMobile } = require('../utils/proxyResolver');
const { mapGpoStatus, upsertOrders } = require('../services/gpoAccountOrders.service');
const { clearSession, recordSessionRejected } = require('../services/gpoProtocol.service');
const deposit = require('../services/deposit.service');

// Adaptive cadence: poll fast while an account is actively receiving, back off
// to idle when nothing is in flight so we don't keep hammering myKitaOrders.
const FAST_MS = Number(process.env.DEPOSIT_STATUS_FAST_MS || 5_000);
const IDLE_MS = Number(process.env.DEPOSIT_STATUS_IDLE_MS || process.env.DEPOSIT_STATUS_SYNC_MS || 60_000);
// Only trust sessions still comfortably inside the GPO ~2h window (no forced re-login).
const SESSION_TTL_MIN = 110;
// manual 单的低频回扫。它不是活单 —— 客户已经动不了它,快轮询也不该为它加速 ——
// 但它必须留在对账循环里,所以单独一个慢节拍。
const MANUAL_SWEEP_MS = Number(process.env.DEPOSIT_MANUAL_SWEEP_MS || 10 * 60_000);
// 超过这个天数的 manual 单不再自动收口:上游早就该给终态了,再自动动它不如让人看。
const MANUAL_SWEEP_DAYS = Number(process.env.DEPOSIT_MANUAL_SWEEP_DAYS || 7);
let _lastManualSweepAt = 0;

let _liveCount = 0;
let _timer = null;
// confirming 也在跟单范围内 —— 它正是「已提交、上游未回」的那批,恰恰最需要被跟。
const LIVE_ATTEMPT = ['allocated', 'cashout_submitted', 'waiting_sms', 'processing', 'confirming'];
const LIVE_ORDER = ['waiting_sms', 'processing', 'confirming'];
// 这两个是代码里的常量,不是外部输入 —— 直接内联成 SQL 字面量,查询就不必为它们
// 排占位符,参数表也保持原样。
const sqlList = (arr) => arr.map((v) => `'${v}'`).join(',');
const LIVE_ATTEMPT_SQL = sqlList(LIVE_ATTEMPT);
const LIVE_ORDER_SQL = sqlList(LIVE_ORDER);

let _startedAt = null;
let _running = false;

// best-effort:仅用账号已缓存 token 轮询,不触发重登。
async function pollOrderStatus(row) {
  if (!row.cashout_order_no || !row.gpo_session_token) return null;
  try {
    let proxy = null;
    try { proxy = await resolveProxyForMobile(row.mobile_no); } catch (_) {}
    const detail = await gpo.getOrderStatus(row.gpo_session_token, row.cashout_order_no, { proxyUrl: proxy?.url || null });
    if (detail && typeof detail === 'object') {
      const st = detail.status ?? detail.statusName ?? detail.state ?? detail.dealStatus ?? detail.orderStatus ?? detail.transactionStatus ?? detail.resultStatus;
      return mapGpoStatus(st);
    }
  } catch (_) { /* token 可能过期/网络问题 → 交给 DB 信号与其他 job */ }
  return null;
}

// Near-real-time crediting: the reliable success signal is the account's order
// list (gpo_account_orders, from myKitaOrders). The global sync only refreshes
// it every 30min, so a deposit could sit un-credited until an admin manually
// opened 最近订单. Here we proactively pull the order list — every tick — for
// just the accounts that currently have an in-flight deposit attempt, using
// their cached session only (no forced re-login / OTP). The success row then
// appears within one tick and reconcileLiveAttempts credits it right away.
async function refreshLiveDepositAccountOrders() {
  let accounts = [];
  try {
    [accounts] = await pool.execute(
      `SELECT DISTINCT acc.id, acc.mobile_no, acc.gpo_session_token
         FROM gateway_deposit_attempts a
         JOIN gateway_deposit_orders o ON o.id = a.deposit_order_id
         JOIN gpo_protocol_accounts acc ON acc.id = a.gpo_account_id
        WHERE a.status IN (${LIVE_ATTEMPT_SQL})
          AND o.status IN (${LIVE_ORDER_SQL})
          AND acc.status = 'active'
          AND acc.channel <> 'maya'
          AND acc.gpo_session_token IS NOT NULL
          AND acc.gpo_session_at IS NOT NULL
          AND acc.gpo_session_at > DATE_SUB(NOW(), INTERVAL ? MINUTE)
        LIMIT 50`,
      [SESSION_TTL_MIN]
    );
  } catch (err) {
    console.warn(`[depositStatusSync] live-account query error: ${err.message}`);
    return 0;
  }

  for (const acc of accounts) {
    try {
      const proxy = await resolveProxyForMobile(acc.mobile_no).catch(() => null);
      const data  = await gpo.getOrders(acc.gpo_session_token, undefined, { proxyUrl: proxy?.url || null });
      await upsertOrders(acc.id, data);
    } catch (err) {
      // Dead session → drop it (a real task re-establishes one via ensureSession);
      // never force a login here just to read the list.
      if (Number(err?.body?.code ?? err?.gpoCode) === 100005 || /not logged in/i.test(err.message || '')) {
        // 事故当天这条分支在订单过期前就连着走了 5 次,而日志里只有一句 skip ——
        // 谁在跟、走的哪个出口 IP,一个都没留下。现在留下。
        await recordSessionRejected(acc.id, { source: 'job:depositStatusSync:liveOrders', detail: err.message });
        await clearSession(acc.id).catch(() => {});
      }
      console.warn(`[depositStatusSync] live-order refresh account#${acc.id} skip: ${err.message}`);
    }
  }
  return accounts.length;
}

async function reconcileLiveAttempts() {
  const [rows] = await pool.execute(
    `SELECT a.id AS attempt_id, a.deposit_order_id, a.gpo_account_id, a.cashout_order_no,
            a.manual_transfer_id, a.status AS attempt_status,
            o.status AS order_status,
            mt.status AS mt_status,
            acc.gpo_session_token, acc.mobile_no,
            go.status AS gpo_order_status
       FROM gateway_deposit_attempts a
       JOIN gateway_deposit_orders o ON o.id = a.deposit_order_id
       LEFT JOIN gpo_manual_transfers mt ON mt.id = a.manual_transfer_id
       LEFT JOIN gpo_protocol_accounts acc ON acc.id = a.gpo_account_id
       LEFT JOIN gpo_account_orders go ON go.protocol_account_id = a.gpo_account_id AND go.order_no = a.cashout_order_no
      WHERE a.status IN (${LIVE_ATTEMPT_SQL})
        AND o.status IN (${LIVE_ORDER_SQL})
      ORDER BY a.id ASC
      LIMIT 200`
  );

  for (const row of rows) {
    try {
      // 成功信号:手动订单成功 或 底层订单映射成功
      let mtSuccess = String(row.mt_status || '').toLowerCase() === 'success';
      let gpoMapped = row.gpo_order_status ? mapGpoStatus(row.gpo_order_status) : null;

      if (!mtSuccess && gpoMapped == null) {
        gpoMapped = await pollOrderStatus(row); // best-effort
      }

      if (mtSuccess || gpoMapped === 'success') {
        await deposit.markDepositSuccess(row.deposit_order_id, { via: 'gpo_status', actor: 'job:depositStatusSync' })
          .catch(e => console.warn(`[depositStatusSync] markDepositSuccess order#${row.deposit_order_id} failed: ${e.message}`));
        continue;
      }
      if (gpoMapped === 'failed') {
        await deposit.markFailed(row.deposit_order_id, { code: 'GPO_FAILED', reason: `Underlying order ${row.cashout_order_no} failed`, actor: 'job:depositStatusSync' })
          .catch(e => console.warn(`[depositStatusSync] markFailed order#${row.deposit_order_id} failed: ${e.message}`));
      }
    } catch (e) {
      console.warn(`[depositStatusSync] attempt#${row.attempt_id} reconcile error: ${e.message}`);
    }
  }
  return rows.length;
}

async function handleExpired() {
  const [rows] = await pool.execute(
    `SELECT o.id, o.expired_at,
            a.id AS attempt_id, a.cashout_order_no, a.gpo_account_id, a.manual_transfer_id,
            mt.status AS mt_status, go.status AS gpo_order_status
       FROM gateway_deposit_orders o
       LEFT JOIN gateway_deposit_attempts a ON a.id = (
         SELECT x.id FROM gateway_deposit_attempts x WHERE x.deposit_order_id=o.id ORDER BY x.id DESC LIMIT 1)
       LEFT JOIN gpo_manual_transfers mt ON mt.id = a.manual_transfer_id
       LEFT JOIN gpo_account_orders go ON go.protocol_account_id = a.gpo_account_id AND go.order_no = a.cashout_order_no
      WHERE o.status IN ('created','reviewing','waiting_sms','processing')
        AND o.expired_at IS NOT NULL AND o.expired_at < NOW()
      ORDER BY o.id ASC
      LIMIT 200`
  );
  for (const row of rows) {
    try {
      const mtSuccess = String(row.mt_status || '').toLowerCase() === 'success';
      const gpoMapped = row.gpo_order_status ? mapGpoStatus(row.gpo_order_status) : null;
      // §15.2:过期后底层其实成功 → 不自动上分,转人工复核。
      if (mtSuccess || gpoMapped === 'success') {
        await deposit.markManual(row.id, { code: 'LATE_SUCCESS', reason: 'Cash-out succeeded after order expiry — needs review', actor: 'job:depositStatusSync' })
          .catch(e => console.warn(`[depositStatusSync] markManual order#${row.id} failed: ${e.message}`));
        continue;
      }
      if (gpoMapped === 'failed') {
        await deposit.markFailed(row.id, { code: 'GPO_FAILED', reason: `Underlying order ${row.cashout_order_no} failed`, actor: 'job:depositStatusSync' })
          .catch(e => console.warn(`[depositStatusSync] markFailed order#${row.id} failed: ${e.message}`));
        continue;
      }
      // expireOrder 自己会分辨:已提交的走 confirming,没提交的才判 expired。
      // 支付窗口关闭只代表「不再接受新的支付动作」,不代表放弃一笔在飞的钱。
      await deposit.expireOrder(row.id)
        .catch(e => console.warn(`[depositStatusSync] expireOrder order#${row.id} failed: ${e.message}`));
    } catch (e) {
      console.warn(`[depositStatusSync] expire order#${row.id} error: ${e.message}`);
    }
  }
  return rows.length;
}

/**
 * confirming 的兜底:上游拖过 DEPOSIT_CONFIRM_MAX_MIN 还没给终态 → 转人工复核。
 * 不是判失败 —— 钱可能已经在飞,判失败等于既不上分又让人以为没扣。
 */
async function handleStaleConfirming() {
  const [rows] = await pool.execute(
    `SELECT id, confirming_at FROM gateway_deposit_orders
      WHERE status='confirming'
        AND confirming_at IS NOT NULL
        AND confirming_at < DATE_SUB(NOW(), INTERVAL ? MINUTE)
      ORDER BY id ASC LIMIT 200`,
    [deposit.CONFIRM_MAX_MIN]
  );
  for (const row of rows) {
    await deposit.markManual(row.id, {
      code: 'CONFIRM_TIMEOUT',
      reason: `Cash-out still unconfirmed ${deposit.CONFIRM_MAX_MIN}min after submission — needs review`,
      actor: 'job:depositStatusSync',
    }).catch(e => console.warn(`[depositStatusSync] markManual(confirm timeout) order#${row.id} failed: ${e.message}`));
  }
  return rows.length;
}

/**
 * manual 单回到对账循环。
 *
 * 为什么必须有这个:manual 在 TERMINAL 里,_terminate 拒绝再动它;LIVE_ORDER 里
 * 没有它,reconcileLiveAttempts 看不到它;handleExpired 的 WHERE 里也没有它。
 * 于是一笔单一进 manual 就**没有任何作业会再看它** —— GPO 之后把这笔 cash-out
 * 跑成功了,商户不会上分,钱进了协议账号而系统当它没发生过。
 *
 * 这里放开的只有**对账作业的读取范围**:manual 不会变回活单,收银台侧仍是只读的
 * 复核页,客户依然动不了它。
 *
 * 判据沿用现有的那两条(底层手动订单成功 / gpo_account_orders 映射成功),而且
 * **证据校验一步都不绕** —— 上分统一走 markDepositSuccess,#43 的 evidence.inspect
 * 是这里唯一的护栏,这个作业只是负责把这笔单送到它面前。
 */
async function reconcileManualOrders() {
  const [rows] = await pool.execute(
    `SELECT o.id, o.order_no,
            a.id AS attempt_id, a.cashout_order_no, a.gpo_account_id,
            mt.status AS mt_status, go.status AS gpo_order_status
       FROM gateway_deposit_orders o
       LEFT JOIN gateway_deposit_attempts a ON a.id = (
         SELECT x.id FROM gateway_deposit_attempts x WHERE x.deposit_order_id=o.id ORDER BY x.id DESC LIMIT 1)
       LEFT JOIN gpo_manual_transfers mt ON mt.id = a.manual_transfer_id
       LEFT JOIN gpo_account_orders go ON go.protocol_account_id = a.gpo_account_id AND go.order_no = a.cashout_order_no
      WHERE o.status = 'manual'
        AND o.created_at >= DATE_SUB(NOW(), INTERVAL ? DAY)
      ORDER BY o.id ASC
      LIMIT 200`,
    [MANUAL_SWEEP_DAYS]
  );

  let settled = 0, failed = 0;
  for (const row of rows) {
    try {
      const mtSuccess = String(row.mt_status || '').toLowerCase() === 'success';
      const gpoMapped = row.gpo_order_status ? mapGpoStatus(row.gpo_order_status) : null;

      if (mtSuccess || gpoMapped === 'success') {
        const r = await deposit.markDepositSuccess(row.id,
          { via: 'gpo_status', actor: 'job:depositStatusSync:manualSweep' });
        // 证据不足时 markDepositSuccess 自己会落 issue 并返回 pending —— 不上分,
        // 也不改状态。这正是想要的:宁可留给人看,也不能凭一条 mt 状态就上分。
        if (r?.ok) { settled += 1; console.log(`[depositStatusSync] manual order#${row.id} settled by upstream evidence`); }
        else if (r?.code && r.code !== 'AWAITING_EVIDENCE') {
          console.warn(`[depositStatusSync] manual order#${row.id} success signal rejected by evidence: ${r.code}`);
        }
        continue;
      }
      if (gpoMapped === 'failed') {
        await deposit.markFailed(row.id, {
          code: 'GPO_FAILED',
          reason: `Underlying order ${row.cashout_order_no} failed (found during manual sweep)`,
          actor: 'job:depositStatusSync:manualSweep',
          fromTerminal: ['manual'],
        });
        failed += 1;
        console.log(`[depositStatusSync] manual order#${row.id} closed as failed by upstream evidence`);
      }
    } catch (e) {
      console.warn(`[depositStatusSync] manual order#${row.id} sweep error: ${e.message}`);
    }
  }
  if (settled || failed) console.log(`[depositStatusSync] manual sweep: ${rows.length} scanned, ${settled} settled, ${failed} failed`);
  return rows.length;
}

async function syncOnce() {
  if (_running) return _liveCount;
  _running = true;
  try {
    _liveCount = await refreshLiveDepositAccountOrders();
    await reconcileLiveAttempts();
    await handleExpired();
    await handleStaleConfirming();
    // 慢节拍:manual 单不该把主循环拽进快轮询,所以按自己的间隔走。
    if (Date.now() - _lastManualSweepAt >= MANUAL_SWEEP_MS) {
      _lastManualSweepAt = Date.now();
      await reconcileManualOrders().catch(e => console.warn(`[depositStatusSync] manual sweep failed: ${e.message}`));
    }
    await deposit.retryCallbacks().catch(() => {});
  } catch (e) {
    console.error('[depositStatusSync] error:', e.message);
  } finally {
    _running = false;
  }
  return _liveCount;
}

// Self-rescheduling loop: fast cadence while an account is actively receiving
// (so crediting is near-real-time), idle cadence when nothing is in flight
// (so we stop hammering myKitaOrders once every deposit has been submitted).
function scheduleNext(delay) {
  _timer = setTimeout(async () => {
    let live = 0;
    try { live = await syncOnce(); } catch (err) { console.error('[depositStatusSync] error:', err.message); }
    scheduleNext(live > 0 ? FAST_MS : IDLE_MS);
  }, delay);
}

function start() {
  _startedAt = new Date();
  console.log(`[depositStatusSync] Scheduler started (fast: ${Math.round(FAST_MS / 1000)}s / idle: ${Math.round(IDLE_MS / 1000)}s)`);
  scheduleNext(20_000); // first pass shortly after boot
}

module.exports = {
  start,
  syncOnce,
  handleExpired,
  handleStaleConfirming,
  reconcileLiveAttempts,
  reconcileManualOrders,
  getStatus: () => ({ started_at: _startedAt, running: _running, live_accounts: _liveCount, fast_ms: FAST_MS, idle_ms: IDLE_MS }),
};
