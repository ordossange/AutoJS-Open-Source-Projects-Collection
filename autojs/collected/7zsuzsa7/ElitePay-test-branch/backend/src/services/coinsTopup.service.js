'use strict';

/**
 * Coins 内充通道 —— 专号自动上分。
 *
 * 模型(专号:一账号一时段一单):
 *   1) 商户提 Coins 内充 → assign():从池里挑一个空闲账号(LRU),独占绑定到该单,
 *      写 assigned_* + coins_account_id,状态置 waiting_payment,展示该号收款手机号。
 *   2) 商户向该 Coins 号付款。
 *   3) pollOnce()(轮巡器每 N 秒跑):对每个被占用的账号,调 coins-web 查其 USER_TRANSFER_IN 入账,
 *      按「金额 + 时间窗(>= 绑定时刻)」匹配到该单 → creditTopup() 自动上分 → 释放账号。
 *
 * 钱的安全:
 *   · 上分在事务内 + 对内充单行 FOR UPDATE + 只在未 success 时上分。
 *   · coins_tx_id 唯一约束 = 一笔 Coins 入账全局只能上分一次(硬幂等)。
 *   · 观测模式(COINS_AUTO_CREDIT != '1'):只记日志、不真上分、不释放,便于先跑对账。
 *
 * 上分/记账全在网关侧;coins-web(独立服务,内网 COINS_WEB_URL)只提供入账数据。
 */

const db = require('../config/db');
const coinsWeb = require('./coinsWeb.service');
const { calcFee } = require('./feeCalculation.service');
const merchantCallback = require('./merchantCallback.service');

const AMOUNT_EPSILON = 0.01;             // 金额匹配容差(元)
const MATCH_GRACE_MS = 15 * 60 * 1000;   // 时间窗宽限:允许入账时间早于绑定时刻这么多(抵消时钟/时区偏差)
const RECEIVED_DAYS = 2;                 // 查最近几天入账
const RECEIVED_PAGES = 2;

// 自动上分开关:存 coins_settings.auto_credit(页面开关写它);缓存 10s。
// 环境变量 COINS_AUTO_CREDIT=1 作为兜底(未建表/异常时)。
let _acCache = { at: 0, on: false };
async function getAutoCredit() {
  if (Date.now() - _acCache.at < 10_000) return _acCache.on;
  let on = String(process.env.COINS_AUTO_CREDIT || '') === '1';
  try {
    const [[row]] = await db.query('SELECT auto_credit FROM coins_settings WHERE id=1');
    if (row) on = Number(row.auto_credit) === 1;
  } catch { /* 表未就绪时用 env 兜底 */ }
  _acCache = { at: Date.now(), on };
  return on;
}
async function setAutoCredit(on) {
  await db.query(
    `INSERT INTO coins_settings (id, auto_credit) VALUES (1, ?)
     ON DUPLICATE KEY UPDATE auto_credit=VALUES(auto_credit)`,
    [on ? 1 : 0]
  );
  _acCache = { at: Date.now(), on: !!on };
  return { auto_credit: !!on };
}

// ── 账号池维护 ────────────────────────────────────────────────────────────────
async function listPool() {
  // active_orders = 该账号当前挂着的待付单数(共享模式:一账号可挂多张不同金额的单)
  const [rows] = await db.query(
    `SELECT a.*,
            (SELECT COUNT(*) FROM gateway_merchant_topups t
              WHERE t.coins_account_id = a.coins_account_id
                AND t.status IN ('pending','waiting_payment','paid_submitted')
                AND (t.expire_at IS NULL OR t.expire_at > NOW())) AS active_orders
       FROM coins_topup_accounts a
      ORDER BY a.id ASC`
  );
  return rows;
}

async function upsertAccount({ coins_account_id, label = null, receiver_phone = null, receiver_name = null, enabled = 1 }) {
  const id = String(coins_account_id || '').trim();
  if (!id) throw new Error('coins_account_id required');
  await db.query(
    `INSERT INTO coins_topup_accounts (coins_account_id, label, receiver_phone, receiver_name, enabled)
       VALUES (?,?,?,?,?)
     ON DUPLICATE KEY UPDATE
       label=VALUES(label), receiver_phone=VALUES(receiver_phone),
       receiver_name=VALUES(receiver_name), enabled=VALUES(enabled)`,
    [id, label, receiver_phone, receiver_name, enabled ? 1 : 0]
  );
  const [[row]] = await db.query('SELECT * FROM coins_topup_accounts WHERE coins_account_id=?', [id]);
  return row;
}

async function setEnabled(coinsAccountId, enabled) {
  await db.query('UPDATE coins_topup_accounts SET enabled=? WHERE coins_account_id=?', [enabled ? 1 : 0, coinsAccountId]);
}

// ── 分配专号(原子占用) ──────────────────────────────────────────────────────
/**
 * 给内充单分配一个空闲 Coins 账号(LRU),独占绑定,并把收款信息写回内充单。
 * @returns {{coins_account_id, receiver_phone, receiver_name}} 分配到的收款账号
 * @throws  无空闲账号时抛错(调用方决定是否降级为人工/其它通道)
 */
async function assign(topupId) {
  const conn = await db.getConnection();
  try {
    await conn.beginTransaction();
    const [[topup]] = await conn.query(
      `SELECT id, status, amount, coins_account_id FROM gateway_merchant_topups WHERE id=? FOR UPDATE`,
      [topupId]
    );
    if (!topup) { await conn.rollback(); throw new Error('内充单不存在'); }
    if (topup.coins_account_id) {  // 已分配过 → 幂等返回当前账号
      const [[cur]] = await conn.query('SELECT * FROM coins_topup_accounts WHERE coins_account_id=?', [topup.coins_account_id]);
      await conn.commit();
      return cur ? { coins_account_id: cur.coins_account_id, receiver_phone: cur.receiver_phone, receiver_name: cur.receiver_name } : null;
    }
    if (!['pending', 'waiting_payment'].includes(topup.status)) {
      await conn.rollback(); throw new Error('内充单状态不可分配: ' + topup.status);
    }

    // 挑账号:启用中,且该账号下【没有】同金额的待付单(靠金额区分,绝不让同账号出现两张相同金额待付单)。
    // 允许一账号挂多张【不同金额】的待付单。LRU 优先分散。
    const [[acc]] = await conn.query(
      `SELECT a.* FROM coins_topup_accounts a
        WHERE a.enabled=1
          AND NOT EXISTS (
            SELECT 1 FROM gateway_merchant_topups t
             WHERE t.coins_account_id = a.coins_account_id
               AND t.status IN ('pending','waiting_payment','paid_submitted')
               AND (t.expire_at IS NULL OR t.expire_at > NOW())
               AND ABS(t.amount - ?) < 0.01
               AND t.id <> ?
          )
        ORDER BY a.last_assigned_at IS NULL DESC, a.last_assigned_at ASC, a.id ASC
        LIMIT 1 FOR UPDATE`,
      [Number(topup.amount), topupId]
    );
    if (!acc) { await conn.rollback(); throw new Error('无可用 Coins 收款账号(同金额已被占用或无启用账号)'); }

    await conn.query(
      `UPDATE coins_topup_accounts
          SET bound_topup_id=?, bound_at=NOW(), last_assigned_at=NOW()
        WHERE id=?`,
      [topupId, acc.id]
    );
    await conn.query(
      `UPDATE gateway_merchant_topups
          SET status='waiting_payment', coins_account_id=?,
              assigned_bank_name='Coins', assigned_account_no=?, assigned_receiver_phone=?, assigned_account_name=?
        WHERE id=?`,
      [acc.coins_account_id, acc.receiver_phone || acc.coins_account_id, acc.receiver_phone, acc.receiver_name, topupId]
    );
    await conn.commit();
    return { coins_account_id: acc.coins_account_id, receiver_phone: acc.receiver_phone, receiver_name: acc.receiver_name };
  } catch (e) {
    await conn.rollback().catch(() => {});
    throw e;
  } finally {
    conn.release();
  }
}

// 释放某内充单占用的账号(单完成/过期/取消时调用)
async function releaseByTopup(topupId, conn = db) {
  await conn.query(
    `UPDATE coins_topup_accounts SET bound_topup_id=NULL, bound_at=NULL WHERE bound_topup_id=?`,
    [topupId]
  );
}

// ── 上分(镜像 admin /confirm 的记账口径) ────────────────────────────────────
/**
 * 把一笔 Coins 入账记为内充单上分:扣 topup_fee_rate 手续费,入商户可用余额,写账变日志,
 * 置单 success,记 coins_tx_id(幂等),释放账号。全程一个事务。
 * @returns {null|{credited:number, fee:number}} null=跳过(已上分/状态不符)
 */
async function creditTopup(topupId, tx) {
  const conn = await db.getConnection();
  try {
    await conn.beginTransaction();
    const [[topup]] = await conn.query(
      `SELECT * FROM gateway_merchant_topups WHERE id=? FOR UPDATE`, [topupId]
    );
    if (!topup) { await conn.rollback(); return null; }
    if (topup.status === 'success' || topup.coins_tx_id) { await conn.rollback(); return null; } // 已上分
    if (!['pending', 'waiting_payment', 'paid_submitted'].includes(topup.status)) { await conn.rollback(); return null; }

    const received = Number(tx.amount);
    const feeRule = await calcFee(conn, {
      merchantId: topup.merchant_id, channelType: 'topup',
      paymentMethod: topup.payment_method, amount: Number(topup.amount), currency: topup.currency,
    });
    const feeAmount = feeRule?.fee || 0;
    const creditAmount = Math.max(0, Math.round((Number(topup.amount) - feeAmount) * 100) / 100);

    const [[bal]] = await conn.query(
      'SELECT available_balance FROM gateway_merchant_balances WHERE merchant_id=? AND currency=? FOR UPDATE',
      [topup.merchant_id, topup.currency]
    );
    const before = bal ? Number(bal.available_balance) : 0;
    const after = Math.round((before + creditAmount) * 100) / 100;

    if (bal) {
      await conn.query('UPDATE gateway_merchant_balances SET available_balance=? WHERE merchant_id=? AND currency=?',
        [after, topup.merchant_id, topup.currency]);
    } else {
      await conn.query('INSERT INTO gateway_merchant_balances (merchant_id,currency,available_balance) VALUES (?,?,?)',
        [topup.merchant_id, topup.currency, after]);
    }

    await conn.query(
      `INSERT INTO gateway_merchant_balance_logs
         (merchant_id,currency,change_type,amount,balance_before,balance_after,ref_type,ref_id,ref_no,remark)
       VALUES (?,?,'topup',?,?,?,'topup',?,?,?)`,
      [topup.merchant_id, topup.currency, creditAmount, before, after, topup.id, topup.topup_no,
       `Coins 自动上分 ${topup.coins_account_id || ''} tx ${tx.txId}`]
    );

    // 置单 success + 记 coins_tx_id(唯一约束硬幂等:同一 tx 不会给两单上分)
    await conn.query(
      `UPDATE gateway_merchant_topups
          SET status='success', confirmed_at=NOW(), completed_at=NOW(),
              received_amount=?, fee_amount=?, credit_amount=?, coins_tx_id=?,
              callback_status = IF(notify_url IS NULL OR notify_url='', 'none', 'pending')
        WHERE id=?`,
      [received, feeAmount, creditAmount, String(tx.txId), topup.id]
    );

    // 该单占用的账号绑定清掉(账号可继续服务其它不同金额的单)
    await conn.query('UPDATE coins_topup_accounts SET bound_topup_id=NULL, bound_at=NULL WHERE bound_topup_id=?', [topup.id]);
    await conn.commit();
    // 上分成功 → 回调商户(best-effort;失败由轮巡器重试)
    if (topup.notify_url) fireTopupCallback(topup.id).catch(() => {});
    return { credited: creditAmount, fee: feeAmount, received };
  } catch (e) {
    await conn.rollback().catch(() => {});
    // 唯一键冲突 = 这笔 tx 已被别的单上分,视为已处理
    if (e.code === 'ER_DUP_ENTRY') return null;
    throw e;
  } finally {
    conn.release();
  }
}

// ── 上分成功回调商户 ─────────────────────────────────────────────────────────
async function fireTopupCallback(topupId) {
  const [[row]] = await db.query(
    `SELECT t.id,t.topup_no,t.merchant_id,t.status,t.amount,t.received_amount,t.fee_amount,t.credit_amount,t.currency,t.notify_url,
            m.api_secret
       FROM gateway_merchant_topups t JOIN gateway_merchants m ON m.id=t.merchant_id
      WHERE t.id=?`, [topupId]
  );
  if (!row || !row.notify_url) return false;
  return merchantCallback.notifyTopup(db, row);
}
// 轮巡器每轮调用:重试 pending/failed 的回调(成功或过期单都回调;60s 退避,最多 maxAttempts 次)
async function retryTopupCallbacks(limit = 20, maxAttempts = 8) {
  const [rows] = await db.query(
    `SELECT id FROM gateway_merchant_topups
      WHERE status IN ('success','expired','failed') AND notify_url IS NOT NULL AND notify_url<>''
        AND callback_status IN ('pending','failed') AND callback_attempts < ?
        AND (last_callback_at IS NULL OR last_callback_at < NOW() - INTERVAL 60 SECOND)
      ORDER BY id ASC LIMIT ?`,
    [maxAttempts, limit]
  );
  for (const r of rows) await fireTopupCallback(r.id).catch(() => {});
  return rows.length;
}

// 过期未到账的 Coins 待付单 → 置 expired + 释放账号 + 回调商户(失败通知)
async function expireOverdue(limit = 100) {
  const [rows] = await db.query(
    `SELECT id FROM gateway_merchant_topups
      WHERE payment_method='COINS' AND status IN ('pending','waiting_payment','paid_submitted')
        AND expire_at IS NOT NULL AND expire_at < NOW()
      ORDER BY id ASC LIMIT ?`, [limit]
  );
  let expired = 0;
  for (const r of rows) {
    const conn = await db.getConnection();
    try {
      await conn.beginTransaction();
      const [[t]] = await conn.query(`SELECT id, status, notify_url FROM gateway_merchant_topups WHERE id=? FOR UPDATE`, [r.id]);
      if (!t || !['pending', 'waiting_payment', 'paid_submitted'].includes(t.status)) { await conn.rollback(); continue; }
      await conn.query(
        `UPDATE gateway_merchant_topups
            SET status='expired', completed_at=NOW(),
                callback_status = IF(notify_url IS NULL OR notify_url='', 'none', 'pending')
          WHERE id=?`, [t.id]
      );
      await conn.query('UPDATE coins_topup_accounts SET bound_topup_id=NULL, bound_at=NULL WHERE bound_topup_id=?', [t.id]);
      await conn.commit();
      expired++;
      if (t.notify_url) fireTopupCallback(t.id).catch(() => {});
    } catch (e) {
      await conn.rollback().catch(() => {});
    } finally {
      conn.release();
    }
  }
  return expired;
}

// ── 轮巡:匹配入账 → 上分 ─────────────────────────────────────────────────────
/**
 * 扫描所有被占用的账号,给已到账的内充单上分。返回本轮处理摘要。
 * 观测模式(COINS_AUTO_CREDIT!=1):只找匹配并记日志,不真上分。
 */
async function pollOnce() {
  const auto = await getAutoCredit();
  // 所有待付的 Coins 内充单(已分配账号),按账号分组
  const [orders] = await db.query(
    `SELECT id, topup_no, coins_account_id, amount, created_at
       FROM gateway_merchant_topups
      WHERE payment_method='COINS' AND coins_account_id IS NOT NULL
        AND status IN ('pending','waiting_payment','paid_submitted')
        AND (expire_at IS NULL OR expire_at > NOW())
      ORDER BY coins_account_id, amount`
  );
  const byAcc = new Map();
  for (const o of orders) {
    if (!byAcc.has(o.coins_account_id)) byAcc.set(o.coins_account_id, []);
    byAcc.get(o.coins_account_id).push(o);
  }
  const summary = { accounts: byAcc.size, orders: orders.length, matched: 0, credited: 0, auto, errors: [] };

  for (const [accId, accOrders] of byAcc) {
    try {
      const list = await coinsWeb.received(accId, RECEIVED_DAYS, RECEIVED_PAGES);
      if (!Array.isArray(list) || !list.length) continue;
      const used = new Set();  // 本轮已被某单占用的入账 tx(同账号不同单不会撞,因金额唯一;防御性去重)
      for (const o of accOrders) {
        const want = Number(o.amount);
        const fromMs = o.created_at ? new Date(o.created_at).getTime() : 0;
        const hit = list.find((tx) => {
          if (!tx || !tx.txId || used.has(tx.txId)) return false;
          if (Math.abs(Number(tx.amount) - want) > AMOUNT_EPSILON) return false;
          const txMs = tx.time ? new Date(tx.time).getTime() : 0;
          return txMs >= fromMs - MATCH_GRACE_MS;   // 入账不早于建单时刻(留时钟宽限)
        });
        if (!hit) continue;
        summary.matched++;
        used.add(hit.txId);
        if (!auto) {
          console.log(`[coinsTopup] (观测)匹配 单#${o.topup_no} 金额${want} ← ${accId} tx ${hit.txId} @${hit.time}(未开自动上分)`);
          continue;
        }
        const r = await creditTopup(o.id, hit);
        if (r) {
          summary.credited++;
          console.log(`[coinsTopup] ✅ 上分 单#${o.topup_no} 到账${r.received} 手续费${r.fee} 上分${r.credited} ← ${accId} tx ${hit.txId}`);
        }
      }
    } catch (e) {
      summary.errors.push(`${accId}: ${e.message}`);
    }
  }
  return summary;
}

module.exports = {
  getAutoCredit, setAutoCredit, listPool, upsertAccount, setEnabled,
  assign, releaseByTopup, creditTopup, pollOnce,
  fireTopupCallback, retryTopupCallbacks, expireOverdue,
};
