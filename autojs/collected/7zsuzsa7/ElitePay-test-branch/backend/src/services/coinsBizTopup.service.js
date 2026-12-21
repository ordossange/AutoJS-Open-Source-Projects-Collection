'use strict';

/**
 * Coins 商务账号 Checkout 内充通道(COINS_BIZ)。
 *
 * 一句话原则:**Coins 的 SUCCEEDED 只是必要条件,不是充分条件。**
 * 订单引用、交易号、币种、金额四项全部对齐后,才允许进入上分主干。
 *
 * 资金安全:
 *   1) 只收 PHP。Coins checkout 固定按比索收款,而单据币种是商户传的;
 *      放行别的币种 = 实收 ₱100、按该币种上分 100。路由与本服务两层都拦。
 *   2) 证据四项对齐(verifySuccess):requestId / checkoutId / 官方币种 / 金额(按整数分)。
 *      任一缺失或不符 → 不上分、不标 success、落一条可追踪可解决的 issue。
 *      官方金额缺失**不做兜底**(缺失本身就是证据不完整);空值绝不经 String() 变成
 *      'null' 落进 channel_tx_id —— 那会污染唯一约束,后续同类撞键会被误判为"已上分"。
 *   3) 回调只当触发器,不信 payload 的 status,一律回查官方 status-check。
 *   4) 晚到的成功不会丢:本地已终态但官方后来 SUCCEEDED 的单,在有界窗口内继续复查,
 *      形成 late_success issue 交人工;**不绕过状态机偷偷上分**,也不靠调长 TTL 掩盖。
 *   5) 观测模式(auto_credit=0)不动钱,但官方成功必须留痕成 observed_success issue,
 *      不能只打一行日志然后被通用过期任务吞掉。
 *
 * 调用节流:所有官方调用走 coinsBiz 的跨进程预算;同一单同时只允许一个在途查询
 * (进程内单飞 + DB 上的 channel_next_check_at 去抖),回调被刷也不会放大成 N 次官方调用。
 */

const db = require('../config/db');
const coinsBiz = require('./coinsBiz.service');
const topupEngine = require('./topupEngine.service');

const CHANNEL = 'COINS_BIZ';
const CURRENCY = 'PHP';
const LIVE_STATUSES = ['pending', 'waiting_payment', 'paid_submitted'];
const CLOSED_STATUSES = ['expired', 'failed', 'cancelled'];

// 收款链接有效期(官方硬上限 30 分钟)= 商户看到的付款截止时间
const EXPIRE_SEC = Math.min(
  coinsBiz.CHECKOUT_EXPIRE_MAX,
  Math.max(coinsBiz.CHECKOUT_EXPIRE_MIN, Number(process.env.COINS_BIZ_EXPIRE_SEC) || 1800)
);
// 本地等待官方终态的截止(确认宽限),比付款截止晚:商户卡在最后一秒付款、
// Coins 稍后才确认时,单子还活着才能正常上分。这是内部值,不是给商户看的付款期限。
const CONFIRM_GRACE_SEC = Math.max(60, Number(process.env.COINS_BIZ_CONFIRM_GRACE_SEC) || 300);
const CONFIRM_DEADLINE_SEC = EXPIRE_SEC + CONFIRM_GRACE_SEC;
// 已终态但从未上分的单,继续复查多久(有界,不扫全表)
const LATE_WINDOW_H = Math.max(1, Number(process.env.COINS_BIZ_LATE_WINDOW_H) || 168);
const POLL_BATCH = Math.max(1, Number(process.env.COINS_BIZ_POLL_BATCH) || 20);
const LATE_BATCH = Math.max(1, Number(process.env.COINS_BIZ_LATE_BATCH) || 5);
// 同一单两次官方查询的最小间隔(回调去抖的下限)
const MIN_CHECK_GAP_SEC = Math.max(3, Number(process.env.COINS_BIZ_MIN_CHECK_GAP_SEC) || 15);

function configured() { return coinsBiz.configured(); }

// 金额一律换成整数分再比,避免浮点误差把 0.01 的差吃掉
function toCents(v) {
  const n = Number(v);
  return Number.isFinite(n) ? Math.round(n * 100) : null;
}

/**
 * 落一条可追踪、可解决的内充异常。(topup_id, issue_type) 唯一 —— 同一单同类问题只有一行,
 * 轮询重复发现只累加 occurrences。**只有首次插入才告警**,不会每轮轰炸 Telegram。
 * detail 只写单号/字段名/金额,不写密钥、签名、完整 header 或 payload。
 */
async function recordIssue(topup, issueType, detail) {
  let inserted = false;
  try {
    const [r] = await db.query(
      `INSERT INTO gateway_topup_issues (topup_id, topup_no, channel, issue_type, detail)
         VALUES (?,?,?,?,?)
       ON DUPLICATE KEY UPDATE occurrences = occurrences + 1, last_seen_at = NOW(), detail = VALUES(detail)`,
      [topup.id, topup.topup_no, CHANNEL, issueType, String(detail || '').slice(0, 1000)]
    );
    inserted = r.affectedRows === 1;      // 1=新插入,2=更新既有行
  } catch (e) {
    console.error('[coinsBizTopup] 写 issue 失败:', e.message);
  }
  const line = `[coinsBizTopup] ${issueType} 单 ${topup.topup_no}: ${detail}`;
  if (inserted) {
    console.error('🚨 ' + line);
    try { await require('./telegramNotify.service').notifyAdmin('coins_biz_' + issueType, `内充单 ${topup.topup_no} 需人工复核(${issueType}):${detail}`); }
    catch { /* 告警失败不影响主流程 */ }
  } else {
    console.log(line + '(已有 issue,只累加不重复告警)');
  }
  return inserted;
}

async function createForTopup(topupId) {
  const [[t]] = await db.query(
    `SELECT id, topup_no, merchant_id, amount, currency, status, channel_order_no, channel_pay_url, channel_deeplink
       FROM gateway_merchant_topups WHERE id=?`, [topupId]
  );
  if (!t) throw new Error('内充单不存在');
  if (String(t.currency || '').trim().toUpperCase() !== CURRENCY) {
    throw new Error(`${CHANNEL} 只支持 ${CURRENCY},本单币种为 ${t.currency}`);
  }
  if (t.channel_order_no && t.channel_pay_url) {
    return { checkout_id: t.channel_order_no, checkout_url: t.channel_pay_url, deeplink_url: t.channel_deeplink, expire_seconds: EXPIRE_SEC, reused: true };
  }
  if (!['pending', 'waiting_payment'].includes(t.status)) throw new Error('内充单状态不可建收款单: ' + t.status);

  const co = await coinsBiz.createCheckout({
    requestId: t.topup_no,
    amount: Number(t.amount),
    feeAmount: 0,                     // 手续费走我们自己的账本,不能重复收
    expireSeconds: EXPIRE_SEC,
  });
  if (!co.checkout_id || !co.checkout_url) throw new Error('Coins 未返回收款单号或链接');

  await db.query(
    `UPDATE gateway_merchant_topups
        SET status='waiting_payment', channel=?, channel_order_no=?, channel_pay_url=?, channel_deeplink=?,
            assigned_bank_name='Coins'
      WHERE id=?`,
    [CHANNEL, co.checkout_id, co.checkout_url, co.deeplink_url, topupId]
  );
  return co;
}

/**
 * 上分证据校验。返回问题清单,空数组=四项全对齐,可以进入上分主干。
 * 任何一项缺失或不符都不上分 —— 宁可挂单等人工,也不凭残缺证据动钱。
 */
function verifySuccess(topup, st) {
  const problems = [];

  if (!st || String(st.status || '').toUpperCase() !== 'SUCCEEDED') {
    problems.push(`官方状态不是 SUCCEEDED(${st ? st.status : '无返回'})`);
  }
  // ① 订单引用
  if (!st?.request_id) problems.push('官方未返回 requestId');
  else if (String(st.request_id) !== String(topup.topup_no)) problems.push(`requestId 不符(本地 ${topup.topup_no} / 官方 ${st.request_id})`);
  // ② 交易号(幂等键的来源,空值绝不能落库)
  if (!st?.checkout_id) problems.push('官方未返回 checkoutId');
  else if (topup.channel_order_no && String(st.checkout_id) !== String(topup.channel_order_no)) {
    problems.push(`checkoutId 不符(本地 ${topup.channel_order_no} / 官方 ${st.checkout_id})`);
  }
  // ③ 币种:本地与官方都必须是 PHP,官方缺失即证据不完整
  if (String(topup.currency || '').trim().toUpperCase() !== CURRENCY) problems.push(`本地币种必须是 ${CURRENCY},实为 ${topup.currency}`);
  if (!st?.currency) problems.push('官方未返回币种');
  else if (String(st.currency).trim().toUpperCase() !== CURRENCY) problems.push(`官方币种不是 ${CURRENCY}(${st.currency})`);
  // ④ 金额:按整数分比较,缺失不兜底
  const want = toCents(topup.amount);
  const paid = toCents(st?.total_amount);
  if (paid == null) problems.push('官方未返回金额');
  else if (paid !== want) problems.push(`金额不符(应收 ${want / 100} / 官方 ${paid / 100})`);

  return problems;
}

// PENDING 的有界退避:刚建的单查得勤,久了拉长,不要每 30 秒永远打同一批
function nextCheckDelaySec(topup) {
  const ageMs = topup.created_at ? Date.now() - new Date(topup.created_at).getTime() : 0;
  if (ageMs < 2 * 60_000) return MIN_CHECK_GAP_SEC;
  if (ageMs < 10 * 60_000) return Math.max(MIN_CHECK_GAP_SEC, 30);
  return Math.max(MIN_CHECK_GAP_SEC, 90);
}

async function markChecked(topupId, { st = null, note = null, delaySec = MIN_CHECK_GAP_SEC } = {}) {
  await db.query(
    `UPDATE gateway_merchant_topups
        SET channel_polled_at = NOW(),
            channel_next_check_at = NOW() + INTERVAL ? SECOND,
            channel_status = COALESCE(?, channel_status),
            channel_completed_at = COALESCE(?, channel_completed_at),
            channel_check_note = ?
      WHERE id = ?`,
    [Math.round(delaySec), st?.status || null, st?.completed_at ? new Date(st.completed_at) : null, note ? String(note).slice(0, 500) : null, topupId]
  ).catch((e) => console.error('[coinsBizTopup] 留痕失败:', e.message));
}

// 进程内单飞:同一单同时只发一个官方查询(跨进程由 channel_next_check_at 去抖兜住)
const _inflight = new Map();

async function syncOne(topupId, { force = false } = {}) {
  if (_inflight.has(topupId)) return _inflight.get(topupId);
  const p = _syncOne(topupId, { force }).finally(() => _inflight.delete(topupId));
  _inflight.set(topupId, p);
  return p;
}

async function _syncOne(topupId, { force = false } = {}) {
  const [[t]] = await db.query(
    `SELECT id, topup_no, status, amount, currency, created_at, notify_url,
            channel_order_no, channel_tx_id, channel_next_check_at
       FROM gateway_merchant_topups WHERE id=? AND channel=?`, [topupId, CHANNEL]
  );
  if (!t) return null;
  if (t.status === 'success') return { topup_no: t.topup_no, status: t.status, action: 'skip' };
  // 去抖:同一单刚查过就不再打官方(回调被刷 100 次也只会真查一次)
  if (!force && t.channel_next_check_at && new Date(t.channel_next_check_at) > new Date()) {
    return { topup_no: t.topup_no, status: t.status, action: 'debounced' };
  }

  const st = await coinsBiz.checkoutStatus(
    t.channel_order_no ? { checkoutId: t.channel_order_no } : { requestId: t.topup_no }
  );
  if (!st) {
    await markChecked(t.id, { note: '官方查无此单(data:null)', delaySec: nextCheckDelaySec(t) });
    return { topup_no: t.topup_no, status: t.status, action: 'not_found' };
  }

  const isLive = LIVE_STATUSES.includes(t.status);
  const official = String(st.status || '').toUpperCase();

  if (official === 'SUCCEEDED') {
    const problems = verifySuccess(t, st);
    if (problems.length) {
      await markChecked(t.id, { st, note: '证据不通过: ' + problems.join('; '), delaySec: nextCheckDelaySec(t) });
      await recordIssue(t, 'evidence_mismatch', `官方 SUCCEEDED 但证据不通过 — ${problems.join('; ')}`);
      return { topup_no: t.topup_no, status: official, action: 'mismatch', problems };
    }
    if (!isLive) {
      // 本地已被通用过期任务收走。不擅自改回 live 迎合 creditTopup —— 交人工复核。
      await markChecked(t.id, { st, note: '官方 SUCCEEDED,本地已终态,待人工复核', delaySec: 3600 });
      await recordIssue(t, 'late_success', `官方 SUCCEEDED(金额 ${st.total_amount})但本地为 ${t.status},钱已到未上分`);
      return { topup_no: t.topup_no, status: official, action: 'stuck' };
    }
    const auto = await topupEngine.getAutoCredit(CHANNEL);
    if (!auto) {
      // 观测模式也必须留痕:否则单子随后被通用过期任务吞掉,回调一丢就永远发现不了
      await markChecked(t.id, { st, note: '观测模式:官方 SUCCEEDED,未上分', delaySec: 3600 });
      await recordIssue(t, 'observed_success', `观测模式下官方已 SUCCEEDED(金额 ${st.total_amount},方式 ${st.payment_method || '-'}),未自动上分`);
      return { topup_no: t.topup_no, status: official, action: 'observed' };
    }
    const r = await topupEngine.creditTopup(t.id, { txId: String(st.checkout_id), amount: Number(st.total_amount) });
    await markChecked(t.id, { st, note: r ? '已上分' : '重复上分被幂等拦下', delaySec: 3600 });
    if (r) console.log(`[coinsBizTopup] ✅ 上分 单 ${t.topup_no} 到账${r.received} 手续费${r.fee} 上分${r.credited} ← checkout ${st.checkout_id}`);
    return { topup_no: t.topup_no, status: official, action: r ? 'credited' : 'already' };
  }

  if (!isLive) {
    await markChecked(t.id, { st, note: `本地与官方均为非成功态(${official})`, delaySec: 3600 });
    return { topup_no: t.topup_no, status: t.status, action: 'skip' };
  }

  if (['FAILED', 'CANCELED', 'EXPIRED'].includes(official)) {
    const next = official === 'FAILED' ? 'failed' : official === 'CANCELED' ? 'cancelled' : 'expired';
    const conn = await db.getConnection();
    try {
      await conn.beginTransaction();
      const [[cur]] = await conn.query('SELECT id, status, notify_url FROM gateway_merchant_topups WHERE id=? FOR UPDATE', [t.id]);
      if (!cur || !LIVE_STATUSES.includes(cur.status)) { await conn.rollback(); return { topup_no: t.topup_no, status: official, action: 'skip' }; }
      await conn.query(
        `UPDATE gateway_merchant_topups
            SET status=?, completed_at=NOW(),
                callback_status = IF(notify_url IS NULL OR notify_url='', 'none', 'pending')
          WHERE id=?`, [next, t.id]
      );
      await conn.commit();
      if (cur.notify_url) topupEngine.fireTopupCallback(t.id).catch(() => {});
    } catch (e) {
      await conn.rollback().catch(() => {});
      throw e;
    } finally { conn.release(); }
    await markChecked(t.id, { st, note: `官方终态 ${official}`, delaySec: 3600 });
    return { topup_no: t.topup_no, status: official, action: next };
  }

  await markChecked(t.id, { st, note: `官方 ${official}`, delaySec: nextCheckDelaySec(t) });
  return { topup_no: t.topup_no, status: official, action: 'pending' };
}

async function findByRef({ checkoutId = null, requestId = null } = {}) {
  const [[row]] = await db.query(
    `SELECT id FROM gateway_merchant_topups
      WHERE channel=? AND (${checkoutId ? 'channel_order_no=?' : 'topup_no=?'}) LIMIT 1`,
    [CHANNEL, checkoutId || requestId]
  );
  return row ? row.id : null;
}

/** 待付单:到点该查的,最久没查的优先。next_check_at 同时承担退避与公平轮转。 */
async function dueLive(limit = POLL_BATCH) {
  const [rows] = await db.query(
    `SELECT id FROM gateway_merchant_topups
      WHERE channel=? AND status IN (?)
        AND (channel_next_check_at IS NULL OR channel_next_check_at <= NOW())
      ORDER BY channel_next_check_at IS NULL DESC, channel_next_check_at ASC, channel_polled_at ASC, id ASC
      LIMIT ?`, [CHANNEL, LIVE_STATUSES, limit]
  );
  return rows.map((r) => r.id);
}

/** 已终态但从未上分的单:有界窗口内继续复查,专抓晚到的成功。 */
async function dueLate(limit = LATE_BATCH) {
  const [rows] = await db.query(
    `SELECT id FROM gateway_merchant_topups
      WHERE channel=? AND status IN (?) AND channel_tx_id IS NULL
        AND created_at > NOW() - INTERVAL ? HOUR
        AND (channel_next_check_at IS NULL OR channel_next_check_at <= NOW())
      ORDER BY channel_next_check_at IS NULL DESC, channel_next_check_at ASC, id ASC
      LIMIT ?`, [CHANNEL, CLOSED_STATUSES, LATE_WINDOW_H, limit]
  );
  return rows.map((r) => r.id);
}

/**
 * 轮巡:回调是快路径,这里是兜底。
 * **不在这里调 retryTopupCallbacks/expireOverdue** —— 通用 topupPoller 是它们唯一的所有者,
 * 两个 job 同时跑会对所有通道重复发商户回调。
 */
async function pollOnce() {
  const ids = [...(await dueLive()), ...(await dueLate())];
  const summary = { orders: ids.length, credited: 0, closed: 0, stuck: 0, mismatch: 0, observed: 0, errors: [] };
  for (const id of ids) {
    try {
      const out = await syncOne(id);
      if (out?.action === 'credited') summary.credited++;
      else if (CLOSED_STATUSES.includes(out?.action)) summary.closed++;
      else if (out?.action === 'stuck') summary.stuck++;
      else if (out?.action === 'mismatch') summary.mismatch++;
      else if (out?.action === 'observed') summary.observed++;
    } catch (e) {
      // 预算用尽 / 官方 429 / 418 → 立刻停掉本轮,继续打只会把封禁拉长
      if (['rate_limited', 'upstream_paused', 'upstream_rate_limited', 'upstream_banned'].includes(e?.code)) {
        summary.errors.push(`本轮提前结束:${e.message}`);
        break;
      }
      summary.errors.push(`#${id}: ${e.message}`);
    }
  }
  return summary;
}

module.exports = {
  CHANNEL, CURRENCY, EXPIRE_SEC, CONFIRM_DEADLINE_SEC, LATE_WINDOW_H, POLL_BATCH, MIN_CHECK_GAP_SEC,
  configured, createForTopup, syncOne, findByRef, pollOnce, dueLive, dueLate, verifySuccess, recordIssue, toCents,
};
