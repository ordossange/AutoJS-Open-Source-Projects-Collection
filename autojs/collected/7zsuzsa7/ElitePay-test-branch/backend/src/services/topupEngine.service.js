'use strict';

/**
 * 通用内充引擎(通道无关)——取代 coinsTopup.service 的主干,支持多通道(Coins/银行/USDT)。
 * 设计见 docs/topup-channels-design.md。
 *
 * 主干(通道无关):
 *   assign()        pool 通道分配收款账号(LRU + 按金额独占 + 日/月收款限额排除)
 *   creditTopup()   一笔通道入账 → 扣费/入商户余额/账本/置 success/幂等/释放账号/回调
 *   confirmManual() 人工确认到账(所有通道通用,新通道上线第一步)→ 同一 creditTopup
 *   pollOnce()      仅对 autoPoll 通道:拉入账 + 匹配 + 自动上分
 *   expireOverdue() 超时未到账 → expired + 释放账号 + 失败回调
 *   retryTopupCallbacks()/fireTopupCallback()  回调(本就通道无关)
 *
 * 通道专属(拉入账/匹配)在 services/topup/providers/*。
 * 记账口径与 admin /confirm 一致;coins_tx_id 的角色由通用 channel_tx_id(UNIQUE)承担。
 *
 * 安全:上分在事务内 + 对内充单 FOR UPDATE + 仅未 success 时上分;channel_tx_id 唯一 = 一笔入账全局只上分一次。
 *       每通道独立观测/自动开关(topup_channel_settings.auto_credit);观测模式只匹配记日志不动钱。
 */

const db = require('../config/db');
const providers = require('./topup/providers');
const { calcFee } = require('./feeCalculation.service');
const merchantCallback = require('./merchantCallback.service');

const LIVE_STATUSES = ['pending', 'waiting_payment', 'paid_submitted'];

// 马尼拉时区(UTC+8)窗口:用数字偏移,不依赖 MySQL tz 表
const WIN_DAY = `DATE(CONVERT_TZ(t.confirmed_at,'+00:00','+08:00')) = DATE(CONVERT_TZ(NOW(),'+00:00','+08:00'))`;
const WIN_MONTH = `DATE_FORMAT(CONVERT_TZ(t.confirmed_at,'+00:00','+08:00'),'%Y-%m') = DATE_FORMAT(CONVERT_TZ(NOW(),'+00:00','+08:00'),'%Y-%m')`;

// 通道未显式写在单上时,从旧 payment_method 推断(过渡期兼容)
function channelOf(row) {
  if (row.channel) return String(row.channel).toUpperCase();
  const m = String(row.payment_method || '').toUpperCase();
  if (m === 'COINS') return 'COINS';
  if (m === 'PAYMONGO') return 'PAYMONGO';
  if (m === 'USDT') return 'USDT';
  return row.assigned_bank_name ? 'BANK' : null;
}

// ── 通道设置(每通道独立 auto_credit;缓存 10s) ───────────────────────────────
const _acCache = new Map();
async function getAutoCredit(channel) {
  const ch = String(channel).toUpperCase();
  const c = _acCache.get(ch);
  if (c && Date.now() - c.at < 10_000) return c.on;
  let on = false;
  try {
    const [[row]] = await db.query('SELECT auto_credit FROM topup_channel_settings WHERE channel=?', [ch]);
    if (row) on = Number(row.auto_credit) === 1;
    else if (ch === 'COINS') on = String(process.env.COINS_AUTO_CREDIT || '') === '1'; // 表缺失时兜底
  } catch { on = ch === 'COINS' && String(process.env.COINS_AUTO_CREDIT || '') === '1'; }
  _acCache.set(ch, { at: Date.now(), on });
  return on;
}
async function setAutoCredit(channel, on) {
  const ch = String(channel).toUpperCase();
  await db.query(
    `INSERT INTO topup_channel_settings (channel, auto_credit) VALUES (?,?)
     ON DUPLICATE KEY UPDATE auto_credit=VALUES(auto_credit)`,
    [ch, on ? 1 : 0]
  );
  _acCache.set(ch, { at: Date.now(), on: !!on });
  return { channel: ch, auto_credit: !!on };
}

// ── 账号池维护 ────────────────────────────────────────────────────────────────
// 池列表:含 今日/本月已收(realized)+ 当前待付单数(active),供后台展示限额进度
async function listPool(channel = null) {
  const where = channel ? 'WHERE a.channel=?' : '';
  const params = channel ? [String(channel).toUpperCase()] : [];
  const [rows] = await db.query(
    `SELECT a.*,
       (SELECT COUNT(*) FROM gateway_merchant_topups t
         WHERE t.channel_account_ref=a.account_ref AND t.channel=a.channel
           AND t.status IN ('pending','waiting_payment','paid_submitted')
           AND (t.expire_at IS NULL OR t.expire_at > NOW())) AS active_orders,
       COALESCE((SELECT SUM(t.received_amount) FROM gateway_merchant_topups t
         WHERE t.channel_account_ref=a.account_ref AND t.channel=a.channel AND t.status='success' AND ${WIN_DAY}),0) AS received_today,
       COALESCE((SELECT SUM(t.received_amount) FROM gateway_merchant_topups t
         WHERE t.channel_account_ref=a.account_ref AND t.channel=a.channel AND t.status='success' AND ${WIN_MONTH}),0) AS received_month
     FROM topup_accounts a ${where}
     ORDER BY a.channel, a.id ASC`,
    params
  );
  return rows;
}

async function upsertAccount(acc = {}) {
  const channel = String(acc.channel || '').toUpperCase();
  const account_ref = String(acc.account_ref || '').trim();
  if (!channel || !account_ref) throw new Error('channel and account_ref required');
  await db.query(
    `INSERT INTO topup_accounts
       (channel, account_ref, label, receiver_name, receiver_phone, receiver_bank, receiver_account, enabled, daily_limit, monthly_limit)
     VALUES (?,?,?,?,?,?,?,?,?,?)
     ON DUPLICATE KEY UPDATE
       label=VALUES(label), receiver_name=VALUES(receiver_name), receiver_phone=VALUES(receiver_phone),
       receiver_bank=VALUES(receiver_bank), receiver_account=VALUES(receiver_account),
       enabled=VALUES(enabled), daily_limit=VALUES(daily_limit), monthly_limit=VALUES(monthly_limit)`,
    [channel, account_ref, acc.label ?? null, acc.receiver_name ?? null, acc.receiver_phone ?? null,
     acc.receiver_bank ?? null, acc.receiver_account ?? null, acc.enabled != null ? (acc.enabled ? 1 : 0) : 1,
     acc.daily_limit ?? null, acc.monthly_limit ?? null]
  );
  const [[row]] = await db.query('SELECT * FROM topup_accounts WHERE channel=? AND account_ref=?', [channel, account_ref]);
  return row;
}
async function setEnabled(channel, account_ref, enabled) {
  await db.query('UPDATE topup_accounts SET enabled=? WHERE channel=? AND account_ref=?',
    [enabled ? 1 : 0, String(channel).toUpperCase(), account_ref]);
}
async function setLimits(channel, account_ref, { daily_limit = null, monthly_limit = null } = {}) {
  await db.query('UPDATE topup_accounts SET daily_limit=?, monthly_limit=? WHERE channel=? AND account_ref=?',
    [daily_limit, monthly_limit, String(channel).toUpperCase(), account_ref]);
}

// ── 分配收款账号(pool 通道;原子占用 + 限额排除) ────────────────────────────
// 已收累计口径 = realized(success 落窗口内 received_amount)+ reserved(在途待付单 amount,排除本单)
const RESERVED_SQL = `COALESCE((SELECT SUM(t.amount) FROM gateway_merchant_topups t
    WHERE t.channel_account_ref=a.account_ref AND t.channel=a.channel
      AND t.status IN ('pending','waiting_payment','paid_submitted')
      AND (t.expire_at IS NULL OR t.expire_at > NOW()) AND t.id <> ?),0)`;
const realizedSql = (win) => `COALESCE((SELECT SUM(t.received_amount) FROM gateway_merchant_topups t
    WHERE t.channel_account_ref=a.account_ref AND t.channel=a.channel AND t.status='success' AND ${win}),0)`;

async function assign(topupId) {
  const conn = await db.getConnection();
  try {
    await conn.beginTransaction();
    const [[topup]] = await conn.query(
      `SELECT id, status, amount, channel, payment_method, channel_account_ref FROM gateway_merchant_topups WHERE id=? FOR UPDATE`,
      [topupId]
    );
    if (!topup) { await conn.rollback(); throw new Error('内充单不存在'); }
    const channel = channelOf(topup);
    if (!channel) { await conn.rollback(); throw new Error('内充单未指定通道'); }

    if (topup.channel_account_ref) { // 已分配 → 幂等返回
      const [[cur]] = await conn.query('SELECT * FROM topup_accounts WHERE channel=? AND account_ref=?', [channel, topup.channel_account_ref]);
      await conn.commit();
      return cur ? accountView(cur) : null;
    }
    if (!['pending', 'waiting_payment'].includes(topup.status)) {
      await conn.rollback(); throw new Error('内充单状态不可分配: ' + topup.status);
    }

    // 选号:启用中 + 该账号下无同金额待付单 + 未触日/月限额;LRU 优先分散;锁定选中行
    const amount = Number(topup.amount);
    const [[acc]] = await conn.query(
      `SELECT a.* FROM topup_accounts a
        WHERE a.channel=? AND a.enabled=1
          AND NOT EXISTS (
            SELECT 1 FROM gateway_merchant_topups t
             WHERE t.channel_account_ref=a.account_ref AND t.channel=a.channel
               AND t.status IN ('pending','waiting_payment','paid_submitted')
               AND (t.expire_at IS NULL OR t.expire_at > NOW())
               AND ABS(t.amount - ?) < 0.01 AND t.id <> ?)
          AND (a.daily_limit   IS NULL OR ? + ${realizedSql(WIN_DAY)}   + ${RESERVED_SQL} <= a.daily_limit)
          AND (a.monthly_limit IS NULL OR ? + ${realizedSql(WIN_MONTH)} + ${RESERVED_SQL} <= a.monthly_limit)
        ORDER BY a.last_assigned_at IS NULL DESC, a.last_assigned_at ASC, a.id ASC
        LIMIT 1 FOR UPDATE`,
      [channel, amount, topupId, amount, topupId, amount, topupId]
    );
    if (!acc) { await conn.rollback(); throw new Error(`无可用 ${channel} 收款账号(同金额占用/已启用为空/触发收款限额)`); }

    await conn.query(
      `UPDATE topup_accounts SET bound_topup_id=?, bound_at=NOW(), last_assigned_at=NOW() WHERE id=?`,
      [topupId, acc.id]
    );
    const d = assignedFields(acc);
    await conn.query(
      `UPDATE gateway_merchant_topups
          SET status='waiting_payment', channel=?, channel_account_ref=?,
              assigned_bank_name=?, assigned_account_no=?, assigned_receiver_phone=?, assigned_account_name=?
        WHERE id=?`,
      [channel, acc.account_ref, d.bank, d.accNo, d.phone, d.name, topupId]
    );
    await conn.commit();
    return accountView(acc);
  } catch (e) {
    await conn.rollback().catch(() => {});
    throw e;
  } finally {
    conn.release();
  }
}

// 展示给商户的收款字段(按通道)
function assignedFields(acc) {
  if (acc.channel === 'COINS') return { bank: 'Coins', accNo: acc.receiver_phone || acc.account_ref, phone: acc.receiver_phone, name: acc.receiver_name };
  if (acc.channel === 'BANK') return { bank: acc.receiver_bank || acc.label || 'Bank', accNo: acc.receiver_account || acc.account_ref, phone: acc.receiver_phone, name: acc.receiver_name };
  if (acc.channel === 'PAYMONGO') return { bank: 'PayMongo', accNo: acc.receiver_account || acc.account_ref, phone: null, name: acc.receiver_name };
  return { bank: acc.label || acc.channel, accNo: acc.receiver_account || acc.account_ref, phone: acc.receiver_phone, name: acc.receiver_name };
}
function accountView(acc) {
  return { channel: acc.channel, account_ref: acc.account_ref, receiver_phone: acc.receiver_phone, receiver_name: acc.receiver_name, receiver_bank: acc.receiver_bank, receiver_account: acc.receiver_account };
}

async function releaseByTopup(topupId, conn = db) {
  await conn.query(`UPDATE topup_accounts SET bound_topup_id=NULL, bound_at=NULL WHERE bound_topup_id=?`, [topupId]);
}

// ── 上分(镜像 admin /confirm 记账口径) ──────────────────────────────────────
/**
 * 把一笔通道入账记为内充单上分:扣 topup 手续费,入商户可用余额,写账变日志,置 success,
 * 记 channel_tx_id(唯一硬幂等),释放账号。全程一个事务。
 * @param {number} topupId
 * @param {{txId:string, amount:number}} incoming  通道入账(txId → channel_tx_id 幂等键)
 * @returns {null|{credited,fee,received}} null=跳过(已上分/状态不符/幂等冲突)
 */
async function creditTopup(topupId, incoming) {
  const conn = await db.getConnection();
  try {
    await conn.beginTransaction();
    const [[topup]] = await conn.query(`SELECT * FROM gateway_merchant_topups WHERE id=? FOR UPDATE`, [topupId]);
    if (!topup) { await conn.rollback(); return null; }
    if (topup.status === 'success' || topup.channel_tx_id) { await conn.rollback(); return null; }
    if (!LIVE_STATUSES.includes(topup.status)) { await conn.rollback(); return null; }

    const channel = channelOf(topup);
    const received = Number(incoming.amount);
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
       `${channel || 'TOPUP'} 上分 ${topup.channel_account_ref || ''} tx ${incoming.txId}`]
    );
    await conn.query(
      `UPDATE gateway_merchant_topups
          SET status='success', confirmed_at=NOW(), completed_at=NOW(),
              received_amount=?, fee_amount=?, credit_amount=?, channel_tx_id=?,
              callback_status = IF(notify_url IS NULL OR notify_url='', 'none', 'pending')
        WHERE id=?`,
      [received, feeAmount, creditAmount, String(incoming.txId), topup.id]
    );
    await conn.query('UPDATE topup_accounts SET bound_topup_id=NULL, bound_at=NULL WHERE bound_topup_id=?', [topup.id]);
    await conn.commit();
    if (topup.notify_url) fireTopupCallback(topup.id).catch(() => {});
    return { credited: creditAmount, fee: feeAmount, received };
  } catch (e) {
    await conn.rollback().catch(() => {});
    if (e.code === 'ER_DUP_ENTRY') return null; // 这笔 tx 已被别的单上分
    throw e;
  } finally {
    conn.release();
  }
}

// 人工确认到账(所有通道通用;新通道上线第一步)。ref=银行流水号/txHash 作幂等键;缺省用 MANUAL:<单>。
async function confirmManual(topupId, { received_amount, ref } = {}) {
  const [[t]] = await db.query('SELECT id, channel, payment_method, amount FROM gateway_merchant_topups WHERE id=?', [topupId]);
  if (!t) throw new Error('内充单不存在');
  const channel = channelOf(t) || 'NA';
  const amount = received_amount != null ? Number(received_amount) : Number(t.amount);
  const txId = ref && String(ref).trim() ? String(ref).trim() : `MANUAL:${channel}:${topupId}`;
  const r = await creditTopup(topupId, { txId, amount });
  if (!r) throw new Error('确认失败:单已上分/状态不符/幂等键重复');
  return r;
}

// ── 上分成功回调商户(通道无关) ─────────────────────────────────────────────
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

// 超时未到账 → expired + 释放账号 + 失败回调(所有通道)
async function expireOverdue(limit = 100) {
  const [rows] = await db.query(
    `SELECT id FROM gateway_merchant_topups
      WHERE status IN ('pending','waiting_payment','paid_submitted')
        AND expire_at IS NOT NULL AND expire_at < NOW()
      ORDER BY id ASC LIMIT ?`, [limit]
  );
  let expired = 0;
  for (const r of rows) {
    const conn = await db.getConnection();
    try {
      await conn.beginTransaction();
      const [[t]] = await conn.query(`SELECT id, status, notify_url FROM gateway_merchant_topups WHERE id=? FOR UPDATE`, [r.id]);
      if (!t || !LIVE_STATUSES.includes(t.status)) { await conn.rollback(); continue; }
      await conn.query(
        `UPDATE gateway_merchant_topups
            SET status='expired', completed_at=NOW(),
                callback_status = IF(notify_url IS NULL OR notify_url='', 'none', 'pending')
          WHERE id=?`, [t.id]
      );
      await conn.query('UPDATE topup_accounts SET bound_topup_id=NULL, bound_at=NULL WHERE bound_topup_id=?', [t.id]);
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

// ── 轮巡:仅 autoPoll 通道,拉入账 → 匹配 → 上分 ─────────────────────────────
async function pollOnce() {
  const summary = { channels: {}, matched: 0, credited: 0, errors: [] };
  for (const provider of providers.autoPollChannels()) {
    const ch = provider.channel;
    const auto = await getAutoCredit(ch);
    const [orders] = await db.query(
      `SELECT id, topup_no, channel_account_ref, amount, created_at
         FROM gateway_merchant_topups
        WHERE channel=? AND channel_account_ref IS NOT NULL
          AND status IN ('pending','waiting_payment','paid_submitted')
          AND (expire_at IS NULL OR expire_at > NOW())
        ORDER BY channel_account_ref, amount`, [ch]
    );
    const byAcc = new Map();
    for (const o of orders) {
      if (!byAcc.has(o.channel_account_ref)) byAcc.set(o.channel_account_ref, []);
      byAcc.get(o.channel_account_ref).push(o);
    }
    const cs = { accounts: byAcc.size, orders: orders.length, matched: 0, credited: 0, auto };
    for (const [accRef, accOrders] of byAcc) {
      try {
        const list = await provider.fetchIncoming(accRef, {});
        if (!Array.isArray(list) || !list.length) continue;
        const used = new Set();
        for (const o of accOrders) {
          const hit = provider.match(o, list, used);
          if (!hit) continue;
          cs.matched++; summary.matched++; used.add(hit.txId);
          if (!auto) { console.log(`[topup:${ch}] (观测)匹配 单#${o.topup_no} 金额${o.amount} ← ${accRef} tx ${hit.txId}`); continue; }
          const r = await creditTopup(o.id, hit);
          if (r) { cs.credited++; summary.credited++; console.log(`[topup:${ch}] ✅ 上分 单#${o.topup_no} 到账${r.received} 费${r.fee} 上分${r.credited} ← ${accRef} tx ${hit.txId}`); }
        }
      } catch (e) { summary.errors.push(`${ch}/${accRef}: ${e.message}`); }
    }
    summary.channels[ch] = cs;
  }
  return summary;
}

module.exports = {
  channelOf,
  getAutoCredit, setAutoCredit,
  listPool, upsertAccount, setEnabled, setLimits,
  assign, releaseByTopup, creditTopup, confirmManual,
  fireTopupCallback, retryTopupCallbacks, expireOverdue, pollOnce,
};
