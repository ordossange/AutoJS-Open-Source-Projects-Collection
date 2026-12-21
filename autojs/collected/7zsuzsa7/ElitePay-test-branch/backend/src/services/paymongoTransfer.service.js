'use strict';

/**
 * PayMongo 出款业务:本地留痕 + 发起 + 状态同步。
 *
 * 流程(与 Coins 转账一致,后台操作员人工点击触发,非自动派单):
 *   1) createTransfer():先落库 paymongo_transfers(status=created,生成 reference_number 作幂等键)
 *      → POST /v2/batch_transfers(Idempotency-Key = reference_number)
 *      → 成功:记 transfer_id / batch_id / fee,status=pending(或 PayMongo 直接给的终态)
 *      → 失败:status=error + 错误原因(钱没动;网络类错误由 sync 用 reference_number 找回)
 *   2) 状态推进:webhook(callback_url / transfer.outward.*)到达 → syncByTransferId();
 *      轮询 job 每 30s 兜底 syncPending()。最终状态一律以 GET /v2/transfers/{id} 为准,
 *      不直接相信 webhook 载荷。
 *
 * 钱的安全:
 *   · 同一 reference_number 重放不会二次出款(PayMongo 幂等 ~24h)。
 *   · 同收款号+同金额 2 分钟内有未完成单 → 拒绝(防误双击);检查与落库包在 MySQL 命名锁(GET_LOCK)里,
 *     并发请求不会各自生成单号绕过检查(锁前已完成所有网络往返,锁内只有 SELECT+INSERT)。
 *   · InstaPay 单笔 ≤ ₱50,000;超过要走 PESONet(非实时)。
 */

const crypto = require('crypto');
const db = require('../config/db');
const pm = require('./paymongo.service');
const telegram = require('./telegramNotify.service');

const INSTAPAY_MAX = 50000;
const DUP_WINDOW_SEC = 120;
const UNCONFIRMED_GIVEUP_MIN = 15;   // created 且查不回 tr_id 超过这么久 → error

const TERMINAL = new Set(['succeeded', 'failed']);

function newReference() {
  const d = new Date();
  const ts = d.toISOString().replace(/[-:TZ.]/g, '').slice(0, 14);
  return `PM${ts}${crypto.randomBytes(3).toString('hex').toUpperCase()}`; // 22 chars, [A-Z0-9]
}

// ── 发起 ─────────────────────────────────────────────────────────────────────
/**
 * @param {object} p { provider, amount, destType, destNumber, destName, destBic, destBankName?, gcashSimNumber?, description?, operator? }
 */
async function createTransfer(p) {
  const provider = String(p.provider || 'instapay').toLowerCase();
  if (!['instapay', 'pesonet', 'paymongo'].includes(provider)) throw badReq('provider 只能是 instapay / pesonet / paymongo');
  const amount = Math.round(Number(p.amount) * 100) / 100;
  if (!(amount > 0)) throw badReq('金额必须大于 0');
  if (provider === 'instapay' && amount > INSTAPAY_MAX) throw badReq(`InstaPay 单笔上限 ₱${INSTAPAY_MAX.toLocaleString()},更大金额请选 PESONet`);
  const destBic = String(p.destBic || '').trim().toUpperCase();
  if (!destBic) throw badReq('收款机构(BIC)必填');
  const destName = String(p.destName || '').trim();
  if (!destName) throw badReq('收款人姓名必填');
  let destNumber = String(p.destNumber || '').trim();
  if (destBic === pm.GCASH_BIC || destBic === pm.MAYA_BIC) destNumber = pm.normalizeGcashNumber(destNumber);
  if (!destNumber) throw badReq('收款账号必填');
  const destType = p.destType === 'onsite' ? 'onsite' : 'external';

  // 先做所有跨境网络请求(钱包/余额/额度),再进入互斥区,互斥区内不再有网络往返
  const wallet = await pm.defaultWallet();
  if (!wallet) throw badReq('PayMongo 账户下没有钱包:请先在 PayMongo Dashboard 激活 Wallet(签署 Statement of Acceptance)');
  if (wallet.status && wallet.status !== 'activated') throw badReq(`PayMongo 钱包状态为 ${wallet.status},不可出款`);
  if (!wallet.source_account.number) throw badReq('PayMongo 钱包缺少出款账号(source_account),请联系 PayMongo');
  if (wallet.available != null && wallet.available < amount) throw badReq(`PayMongo 钱包可用余额 ₱${wallet.available} 不足`);
  // 钱包档位的出款额度(PayMongo 以分计;"不限"给的是 ~1e18 大数):超了 PayMongo 会拒(transaction_limit_exceeded),这里先拦
  for (const win of ['daily', 'monthly']) {
    const cap = Number(wallet.limits?.transactions?.outward?.[win]);
    if (!Number.isFinite(cap) || cap >= 1e15) continue;
    const used = Number(wallet.running_transaction?.outward?.[win] || 0);
    const left = Math.max(0, (cap - used) / 100);
    if (amount > left) throw badReq(`超过 PayMongo 钱包${win === 'daily' ? '今日' : '本月'}剩余出款额度 ₱${left.toLocaleString()}(上限 ₱${(cap / 100).toLocaleString()})`);
  }

  const reference = newReference();
  const description = (p.description || `GCash topup ${destNumber}`).slice(0, 255);
  // 防误双击/并发重放:「查 2 分钟内同号同金额未完成单 → 落库」必须原子。
  // 用 MySQL 命名锁(GET_LOCK,跨进程/跨实例有效)把检查和 INSERT 包在同一把锁里:
  // 并发的第二个请求要么等到第一个已 INSERT 后被 SELECT 拦下,要么 5s 拿不到锁直接拒绝。
  // 锁在 INSERT 后即释放,不覆盖后面的 PayMongo POST(那一步靠 reference_number 幂等)。
  const lockName = 'pmx:' + crypto.createHash('md5').update(`${destNumber}|${Math.round(amount * 100)}`).digest('hex');
  const conn = await db.getConnection();
  let id;
  try {
    const [[lk]] = await conn.query('SELECT GET_LOCK(?, 5) AS ok', [lockName]);
    if (!lk || Number(lk.ok) !== 1) throw badReq('同收款号同金额的出款正在处理中,请稍后再试');
    try {
      const [[dup]] = await conn.query(
        `SELECT id, reference_number, status FROM paymongo_transfers
          WHERE dest_number=? AND ABS(amount-?)<0.005 AND status IN ('created','pending')
            AND created_at > NOW() - INTERVAL ? SECOND
          ORDER BY id DESC LIMIT 1`,
        [destNumber, amount, DUP_WINDOW_SEC]
      );
      if (dup) throw badReq(`2 分钟内已有同号同金额未完成的出款单 ${dup.reference_number}(${dup.status}),请勿重复提交`);
      const [ins] = await conn.query(
        `INSERT INTO paymongo_transfers
           (reference_number, wallet_id, provider, amount, currency, dest_type, dest_number, dest_name, dest_bic, dest_bank_name,
            gcash_sim_number, status, description, operator)
         VALUES (?,?,?,?,'PHP',?,?,?,?,?,?,'created',?,?)`,
        [reference, wallet.id, provider, amount, destType, destNumber, destName, destBic, p.destBankName || null,
         destType === 'onsite' ? (p.gcashSimNumber || destNumber) : null, description, p.operator || null]
      );
      id = ins.insertId;
    } finally {
      await conn.query('SELECT RELEASE_LOCK(?)', [lockName]).catch(() => {});
    }
  } finally {
    conn.release();
  }

  let remote;
  try {
    const settings = await pm.getSettings();
    remote = await pm.createTransfer({
      provider, amountPeso: amount, referenceNumber: reference,
      source: wallet.source_account,
      dest: { number: destNumber, name: destName, bic: destBic },
      description, purpose: 'Disbursement',
      callbackUrl: settings.callback_url || null,
      metadata: { paygpo_id: String(id), dest_type: destType },
    });
  } catch (e) {
    // 4xx(非 409)= 请求本身有问题,钱没动 → error;网络/超时/5xx = 不确定 → 留 created,由 sync 按 reference 找回
    const definite = e.status && e.status >= 400 && e.status < 500 && e.status !== 409;
    await db.query(
      `UPDATE paymongo_transfers SET status=?, error_code=?, error_detail=?, raw_response=?, submitted_at=NOW() WHERE id=?`,
      [definite ? 'error' : 'created', e.code || null, String(e.message || '').slice(0, 512),
       e.body ? JSON.stringify(e.body).slice(0, 60000) : null, id]
    );
    throw e;
  }
  await applyRemote(id, remote, { submitted: true });
  const row = await getLocal(id);
  if (TERMINAL.has(row.status)) notifyTerminal(row).catch(() => {});
  // 低余额提醒(按提交前余额估算,PayMongo 余额是异步更新的)
  checkLowBalance(wallet.available != null ? wallet.available - amount : null).catch(() => {});
  return row;
}

// ── 通知(Telegram 管理员群;best-effort)─────────────────────────────────────
async function notifyTerminal(row) {
  if (!row) return;
  const ok = row.status === 'succeeded';
  const dest = `${row.dest_bank_name || row.dest_bic} ${row.dest_number}${row.dest_name ? ' ' + row.dest_name : ''}`;
  const text = ok
    ? `✅ PayMongo 出款成功 ₱${Number(row.amount).toLocaleString()} → ${dest}\n单号 ${row.reference_number} · ${row.transfer_id || ''}${row.fee != null ? ` · 手续费 ₱${row.fee}` : ''}`
    : `❌ PayMongo 出款${row.status === 'failed' ? '失败' : '异常'} ₱${Number(row.amount).toLocaleString()} → ${dest}\n单号 ${row.reference_number} · ${row.transfer_id || '-'}\n原因: ${row.error_code || ''} ${row.error_detail || ''}`.trim();
  await telegram.notifyAdmin(ok ? 'paymongo_transfer_success' : 'paymongo_transfer_failed', text);
}
let _lowBalanceNotifiedAt = 0;
async function checkLowBalance(availableAfter) {
  if (availableAfter == null) return;
  const { low_balance } = await pm.getSettings();
  if (!(low_balance > 0) || availableAfter >= low_balance) return;
  if (Date.now() - _lowBalanceNotifiedAt < 30 * 60_000) return;   // 半小时最多提醒一次
  _lowBalanceNotifiedAt = Date.now();
  await telegram.notifyAdmin('paymongo_low_balance',
    `⚠️ PayMongo 钱包余额偏低:约 ₱${Number(availableAfter).toLocaleString()}(提醒阈值 ₱${Number(low_balance).toLocaleString()}),请及时充值`);
}

// ── 同步 ─────────────────────────────────────────────────────────────────────
async function applyRemote(id, remote, { submitted = false, viaCallback = false } = {}) {
  if (!remote) return;
  const status = TERMINAL.has(remote.status) ? remote.status : (remote.status || 'pending');
  await db.query(
    `UPDATE paymongo_transfers
        SET transfer_id = COALESCE(?, transfer_id),
            batch_transfer_id = COALESCE(?, batch_transfer_id),
            wallet_id = COALESCE(?, wallet_id),
            fee = COALESCE(?, fee),
            provider_reference_number = COALESCE(?, provider_reference_number),
            status = ?,
            error_code = CASE WHEN ?='failed' THEN ? ELSE error_code END,
            error_detail = CASE WHEN ?='failed' THEN ? ELSE error_detail END,
            raw_response = ?,
            submitted_at = IF(? AND submitted_at IS NULL, NOW(), submitted_at),
            callback_at = IF(?, NOW(), callback_at),
            synced_at = IF(?, synced_at, NOW()),
            completed_at = IF(? IN ('succeeded','failed') AND completed_at IS NULL, NOW(), completed_at)
      WHERE id = ?`,
    [remote.id, remote.batch_transfer_id, remote.wallet_id, remote.fee, remote.provider_reference_number,
     status, status, remote.error_code, status, remote.error_detail ? String(remote.error_detail).slice(0, 512) : null,
     JSON.stringify(remote.raw || {}).slice(0, 60000),
     submitted ? 1 : 0, viaCallback ? 1 : 0, viaCallback ? 1 : 0, status, id]
  );
}

async function getLocal(id) {
  const [[row]] = await db.query('SELECT * FROM paymongo_transfers WHERE id=?', [id]);
  return row || null;
}

// 主动查 PayMongo 刷新一条(有 tr_id 直接 GET;没有则按 reference_number 找回)
async function syncOne(id, { viaCallback = false } = {}) {
  const row = await getLocal(id);
  if (!row) throw badReq('出款记录不存在', 404);
  if (TERMINAL.has(row.status) || row.status === 'error') return row;
  let remote = null;
  if (row.transfer_id) {
    remote = await pm.getTransfer(row.transfer_id);
  } else {
    const list = await pm.listTransfers({ reference_number: row.reference_number, limit: 5 }).catch(() => []);
    remote = list.find((t) => t.reference_number === row.reference_number) || null;
    if (!remote) {
      const ageMin = (Date.now() - new Date(row.created_at).getTime()) / 60000;
      if (ageMin > UNCONFIRMED_GIVEUP_MIN) {
        await db.query(
          `UPDATE paymongo_transfers SET status='error', error_code=COALESCE(error_code,'unconfirmed'),
                  error_detail=COALESCE(error_detail,'提交后在 PayMongo 查不到该单(按 reference_number),请人工核对 Dashboard'), synced_at=NOW()
            WHERE id=? AND status='created'`, [id]);
      } else {
        await db.query('UPDATE paymongo_transfers SET synced_at=NOW() WHERE id=?', [id]);
      }
      return getLocal(id);
    }
  }
  await applyRemote(id, remote, { viaCallback });
  const after = await getLocal(id);
  if (after && TERMINAL.has(after.status) && !TERMINAL.has(row.status)) {
    console.log(`[paymongo] ${after.status === 'succeeded' ? '✅' : '❌'} ${after.reference_number} ₱${after.amount} → ${after.dest_number} ${after.status}${after.error_detail ? ' ' + after.error_detail : ''}`);
    notifyTerminal(after).catch(() => {});
  }
  return after;
}

// ── 对账:把 PayMongo 侧有、本地没有的出款(如 Dashboard 手工发起)补录进来 ──────
// 只补录,不改已有单(已有单走 syncOne)。返回 { fetched, imported, updated }。
async function reconcile(limit = 100) {
  const remoteList = await pm.listTransfers({ limit: Math.min(200, Math.max(1, Number(limit) || 100)) });
  const summary = { fetched: remoteList.length, imported: 0, updated: 0, errors: [] };
  for (const t of remoteList) {
    if (!t.id) continue;
    try {
      const [[local]] = await db.query(
        'SELECT id, status FROM paymongo_transfers WHERE transfer_id=? OR (reference_number=? AND ? IS NOT NULL) LIMIT 1',
        [t.id, t.reference_number, t.reference_number]
      );
      if (local) {
        if (!TERMINAL.has(local.status) && local.status !== 'error') { await applyRemote(local.id, t); summary.updated++; }
        continue;
      }
      const dst = t.destination_account || {};
      const ref = t.reference_number && /^[A-Za-z0-9_-]{1,40}$/.test(t.reference_number) ? t.reference_number : `EXT${t.id.replace(/^tr_/, '').slice(0, 24).toUpperCase()}`;
      await db.query(
        `INSERT INTO paymongo_transfers
           (reference_number, transfer_id, batch_transfer_id, provider, amount, fee, currency, dest_type, dest_number, dest_name, dest_bic, dest_bank_name,
            status, provider_reference_number, error_code, error_detail, description, operator, raw_response, submitted_at, synced_at, completed_at)
         VALUES (?,?,?,?,?,?,?,'external',?,?,?,?,?,?,?,?,?,'paymongo-dashboard',?,NOW(),NOW(),?)`,
        [ref, t.id, t.batch_transfer_id, t.provider || 'instapay', t.amount ?? 0, t.fee, t.currency || 'PHP',
         dst.number || '', dst.name || '', dst.bic || '', dst.bank_name || null,
         TERMINAL.has(t.status) ? t.status : 'pending', t.provider_reference_number, t.error_code,
         t.error_detail ? String(t.error_detail).slice(0, 512) : null, t.description, JSON.stringify(t.raw || {}).slice(0, 60000),
         TERMINAL.has(t.status) ? new Date() : null]
      );
      summary.imported++;
    } catch (e) {
      if (e.code !== 'ER_DUP_ENTRY') summary.errors.push(`${t.id}: ${e.message}`);
    }
  }
  return summary;
}

// webhook 入口:按 PayMongo transfer_id / reference_number 找到本地单再 syncOne
async function syncByRemote({ transferId, referenceNumber }) {
  const [[row]] = await db.query(
    `SELECT id FROM paymongo_transfers WHERE (? IS NOT NULL AND transfer_id=?) OR (? IS NOT NULL AND reference_number=?) LIMIT 1`,
    [transferId || null, transferId || null, referenceNumber || null, referenceNumber || null]
  );
  if (!row) return null;
  return syncOne(row.id, { viaCallback: true });
}

// 轮询兜底:所有未终态的单(提交 ≥10s 前),逐条刷新
async function syncPending(limit = 50) {
  const [rows] = await db.query(
    `SELECT id FROM paymongo_transfers
      WHERE status IN ('created','pending') AND created_at < NOW() - INTERVAL 10 SECOND
      ORDER BY id ASC LIMIT ?`, [limit]
  );
  const summary = { checked: rows.length, terminal: 0, errors: [] };
  for (const r of rows) {
    try {
      const after = await syncOne(r.id);
      if (after && (TERMINAL.has(after.status) || after.status === 'error')) summary.terminal++;
    } catch (e) { summary.errors.push(`#${r.id}: ${e.message}`); }
  }
  return summary;
}

// ── 列表 ─────────────────────────────────────────────────────────────────────
async function list({ status = '', q = '', page = 1, pageSize = 30 } = {}) {
  const where = []; const args = [];
  if (status) { where.push('status=?'); args.push(status); }
  if (q) { where.push('(reference_number LIKE ? OR transfer_id LIKE ? OR dest_number LIKE ? OR dest_name LIKE ?)'); args.push(`%${q}%`, `%${q}%`, `%${q}%`, `%${q}%`); }
  const w = where.length ? 'WHERE ' + where.join(' AND ') : '';
  const size = Math.min(200, Math.max(1, Number(pageSize) || 30));
  const off = (Math.max(1, Number(page) || 1) - 1) * size;
  const [[{ total }]] = await db.query(`SELECT COUNT(*) total FROM paymongo_transfers ${w}`, args);
  const [rows] = await db.query(
    `SELECT id, reference_number, transfer_id, batch_transfer_id, provider, amount, fee, currency, dest_type, dest_number, dest_name,
            dest_bic, dest_bank_name, gcash_sim_number, status, provider_reference_number, error_code, error_detail, description,
            operator, submitted_at, callback_at, synced_at, completed_at, created_at, updated_at
       FROM paymongo_transfers ${w} ORDER BY id DESC LIMIT ? OFFSET ?`, [...args, size, off]
  );
  return { total, page: Number(page) || 1, pageSize: size, rows };
}

// 今日/本月出款合计(succeeded)
async function stats() {
  const [[row]] = await db.query(
    `SELECT
       COALESCE(SUM(IF(status='succeeded' AND DATE(created_at)=CURDATE(), amount, 0)),0) AS today_amount,
       COALESCE(SUM(status='succeeded' AND DATE(created_at)=CURDATE()),0) AS today_count,
       COALESCE(SUM(IF(status='succeeded' AND created_at >= DATE_FORMAT(NOW(),'%Y-%m-01'), amount, 0)),0) AS month_amount,
       COALESCE(SUM(status IN ('created','pending')),0) AS pending_count
     FROM paymongo_transfers`
  );
  return row;
}

function badReq(msg, status = 400) { const e = new Error(msg); e.status = status; return e; }

module.exports = { createTransfer, syncOne, syncByRemote, syncPending, reconcile, list, stats, getLocal };
