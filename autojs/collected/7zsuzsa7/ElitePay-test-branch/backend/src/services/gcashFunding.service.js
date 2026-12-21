'use strict';

/**
 * GCash 号补款:在「GCash内充」某个号上发起 → 选金额 + 渠道 → 渠道打款到该号。
 *
 * 渠道可插拔(CHANNELS 注册表),每个渠道只实现三件事:
 *   ready()        是否可用(未配置/未接入 → 界面置灰并给原因)
 *   info()         余额 / 今日剩余额度(弹窗展示,提交前也据此拦)
 *   send(req)      发起打款,返回 { channelRefId, channelOrderId, status, fee }
 * 状态推进不在这里做:各渠道自己的记录表推进终态(PayMongo 靠回调/轮询),
 * syncFromChannels() 只是把渠道表的终态抄回补款单(读列表前调一次)。
 *
 * 目前只接 PayMongo;COINS 预留给 Coins Business API(ready=false,原因写明),coins-web 不接。
 * 审批流预留:approved_by 字段,当前直接出款(与 PayMongo 页同一套二次确认 + admin 角色)。
 */

const crypto = require('crypto');
const db = require('../config/db');
const pm = require('./paymongo.service');
const paymongoTransfer = require('./paymongoTransfer.service');

const LIVE = new Set(['created', 'pending']);

const CHANNELS = {
  PAYMONGO: {
    code: 'PAYMONGO',
    label: 'PayMongo',
    ready: () => pm.configured(),
    reason: () => (pm.configured() ? '' : '未配置 PAYMONGO_SECRET_KEY'),
    async info() {
      const w = await pm.defaultWallet();
      if (!w) return { available: null, remaining_today: null, note: '钱包未激活' };
      const cap = Number(w.limits?.transactions?.outward?.daily);
      const used = Number(w.running_transaction?.outward?.daily || 0);
      const remaining = Number.isFinite(cap) && cap < 1e15 ? Math.max(0, (cap - used) / 100) : null;
      return { available: w.available, remaining_today: remaining, livemode: w.livemode, fee_hint: '≈₱10/笔', rail: 'InstaPay 实时' };
    },
    async send(req) {
      const row = await paymongoTransfer.createTransfer({
        provider: 'instapay', amount: req.amount, destType: 'onsite',
        destNumber: req.dest_number, destName: req.dest_name, destBic: pm.GCASH_BIC, destBankName: 'GCash',
        gcashSimNumber: req.sim_number, description: `GCash funding ${req.request_no}`, operator: req.requested_by,
      });
      return { channelRefId: row.id, channelOrderId: row.transfer_id, status: row.status, fee: row.fee, errorDetail: row.error_detail };
    },
  },
  COINS: {
    code: 'COINS',
    label: 'Coins (Business API)',
    ready: () => false,
    reason: () => '待接入 Coins Business API',
    async info() { return { available: null, remaining_today: null }; },
    async send() { throw badReq('Coins 渠道尚未接入'); },
  },
};

function newRequestNo() {
  const ts = new Date().toISOString().replace(/[-:TZ.]/g, '').slice(0, 14);
  return `GF${ts}${crypto.randomBytes(3).toString('hex').toUpperCase()}`;
}

// 渠道列表(给弹窗):可用性 + 余额/额度(不可用的不查)
async function channels() {
  const out = [];
  for (const ch of Object.values(CHANNELS)) {
    const ready = !!ch.ready();
    let info = null; let error = null;
    if (ready) { try { info = await ch.info(); } catch (e) { error = e.message; } }
    out.push({ code: ch.code, label: ch.label, ready, reason: ready ? '' : ch.reason(), info, error });
  }
  return out;
}

/**
 * 发起补款。
 * @param {object} p { sim_number, amount, channel, dest_name?, note?, requested_by? }
 */
async function createRequest(p) {
  const simNumber = String(p.sim_number || '').trim();
  if (!simNumber) throw badReq('sim_number 必填');
  const amount = Math.round(Number(p.amount) * 100) / 100;
  if (!(amount > 0)) throw badReq('金额必须大于 0');
  const channel = String(p.channel || '').toUpperCase();
  const ch = CHANNELS[channel];
  if (!ch) throw badReq('未知渠道 ' + channel);
  if (!ch.ready()) throw badReq(`${ch.label} 不可用:${ch.reason()}`);

  const [[sim]] = await db.query('SELECT sim_number, holder_name FROM gcash_sms_numbers WHERE sim_number=? LIMIT 1', [simNumber]);
  if (!sim) throw badReq('GCash 号不存在于短信池: ' + simNumber, 404);
  const destName = String(p.dest_name || sim.holder_name || '').trim();
  if (!destName) throw badReq('该号没有持卡人姓名,请在弹窗里填写收款人姓名(需与 GCash 实名一致)');
  const destNumber = pm.normalizeGcashNumber(simNumber);
  if (!/^09\d{9}$/.test(destNumber)) throw badReq('GCash 号格式不对,规整后应为 09XXXXXXXXX: ' + destNumber);

  const requestNo = newRequestNo();
  const [ins] = await db.query(
    `INSERT INTO gcash_funding_requests (request_no, sim_number, dest_number, dest_name, amount, channel, status, requested_by, note)
     VALUES (?,?,?,?,?,?,'created',?,?)`,
    [requestNo, simNumber, destNumber, destName, amount, channel, p.requested_by || null, p.note ? String(p.note).slice(0, 255) : null]
  );
  const id = ins.insertId;
  try {
    const r = await ch.send({ request_no: requestNo, sim_number: simNumber, dest_number: destNumber, dest_name: destName, amount, requested_by: p.requested_by });
    await db.query(
      `UPDATE gcash_funding_requests SET channel_ref_id=?, channel_order_id=?, status=?, fee=?, error_detail=?,
              completed_at=IF(? IN ('succeeded','failed','error'), NOW(), completed_at) WHERE id=?`,
      [r.channelRefId || null, r.channelOrderId || null, r.status || 'pending', r.fee ?? null, r.errorDetail || null, r.status || 'pending', id]
    );
  } catch (e) {
    // 我方校验拒绝(重复提交/余额额度不够等,400 且不是渠道返回):钱没动,也没到渠道,不留痕,免得盖住行内真正处理中的那笔
    if (e.status === 400 && e.name !== 'PayMongoError') {
      await db.query('DELETE FROM gcash_funding_requests WHERE id=? AND status=\'created\'', [id]);
      throw e;
    }
    // 渠道拒绝/提交失败:留 error 记录(渠道层已把不确定的情况留在自己的表里按单号找回)
    await db.query(`UPDATE gcash_funding_requests SET status='error', error_detail=?, completed_at=NOW() WHERE id=?`,
      [String(e.message || '').slice(0, 512), id]);
    throw e;
  }
  return getOne(id);
}

async function getOne(id) {
  const [[row]] = await db.query('SELECT * FROM gcash_funding_requests WHERE id=?', [id]);
  return row || null;
}

// 把渠道表的状态抄回补款单(只动未终态的)。PayMongo:paymongo_transfers。
// 到账(succeeded)的单顺手把金额加到该号 current_balance 作估算(每单只加一次;若该号已有更新的余额短信/人工值则不加),
// 等下一条余额短信到了会覆盖成真实值。
async function syncFromChannels() {
  const [r] = await db.query(
    `UPDATE gcash_funding_requests f
       JOIN paymongo_transfers p ON p.id = f.channel_ref_id
        SET f.status = p.status, f.fee = COALESCE(p.fee, f.fee),
            f.channel_order_id = COALESCE(p.transfer_id, f.channel_order_id),
            f.error_detail = p.error_detail,
            f.completed_at = COALESCE(p.completed_at, f.completed_at)
      WHERE f.channel='PAYMONGO' AND f.status IN ('created','pending') AND p.status <> f.status`
  );
  await applyArrivedToBalance().catch((e) => console.warn('[gcashFunding] applyArrivedToBalance:', e.message));
  return r.affectedRows || 0;
}

async function applyArrivedToBalance() {
  const [rows] = await db.query(
    `SELECT id, sim_number, amount, completed_at FROM gcash_funding_requests
      WHERE status='succeeded' AND balance_applied=0 ORDER BY id ASC LIMIT 50`
  );
  for (const f of rows) {
    const conn = await db.getConnection();
    try {
      await conn.beginTransaction();
      const [[locked]] = await conn.query('SELECT balance_applied FROM gcash_funding_requests WHERE id=? FOR UPDATE', [f.id]);
      if (!locked || Number(locked.balance_applied) === 1) { await conn.rollback(); continue; }
      // 该号余额最后更新时间早于补款到账时间(或从未有余额)才加;否则说明已有更新的余额短信/人工值,里面已包含这笔
      const [u] = await conn.query(
        `UPDATE gcash_sms_numbers
            SET current_balance = COALESCE(current_balance, 0) + ?, balance_at = NOW(), balance_sms_id = NULL,
                balance_manual = 0, balance_source = 'funding'
          WHERE sim_number=? AND (balance_at IS NULL OR balance_at < COALESCE(?, NOW()))`,
        [f.amount, f.sim_number, f.completed_at]
      );
      await conn.query('UPDATE gcash_funding_requests SET balance_applied=1 WHERE id=?', [f.id]);
      await conn.commit();
      if (u.affectedRows) console.log(`[gcashFunding] 💸 ${f.sim_number} 补款到账 +₱${f.amount},余额已估算更新(等余额短信校正)`);
    } catch (e) {
      await conn.rollback().catch(() => {});
      throw e;
    } finally { conn.release(); }
  }
}

async function list({ sim_number = '', status = '', page = 1, pageSize = 30 } = {}) {
  await syncFromChannels().catch(() => {});
  const where = []; const args = [];
  if (sim_number) { where.push('sim_number=?'); args.push(sim_number); }
  if (status) { where.push('status=?'); args.push(status); }
  const w = where.length ? 'WHERE ' + where.join(' AND ') : '';
  const size = Math.min(200, Math.max(1, Number(pageSize) || 30));
  const off = (Math.max(1, Number(page) || 1) - 1) * size;
  const [[{ total }]] = await db.query(`SELECT COUNT(*) total FROM gcash_funding_requests ${w}`, args);
  const [rows] = await db.query(`SELECT * FROM gcash_funding_requests ${w} ORDER BY id DESC LIMIT ? OFFSET ?`, [...args, size, off]);
  return { total, page: Number(page) || 1, pageSize: size, rows };
}

// 每个号最近一笔补款(给卡片行显示):{ [sim_number]: {id, amount, channel, status, created_at} }
async function latestBySim() {
  await syncFromChannels().catch(() => {});
  const [rows] = await db.query(
    `SELECT f.sim_number, f.id, f.request_no, f.amount, f.channel, f.status, f.created_at, f.completed_at
       FROM gcash_funding_requests f
       JOIN (SELECT sim_number, MAX(id) id FROM gcash_funding_requests GROUP BY sim_number) m ON m.id = f.id`
  );
  const out = {};
  for (const r of rows) out[r.sim_number] = r;
  return out;
}

function badReq(msg, status = 400) { const e = new Error(msg); e.status = status; return e; }

module.exports = { channels, createRequest, getOne, list, latestBySim, syncFromChannels, CHANNELS };
