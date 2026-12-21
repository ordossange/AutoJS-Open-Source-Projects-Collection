'use strict';

const express   = require('express');
const pool      = require('../../config/db');
const vault     = require('../../services/gateway/credentialVault.service');
const adminAuth = require('../../middleware/adminAuth');
const requirePermission = require('../../middleware/requirePermission');
const {
  ensureSession,
  verifyNewDevice,
  clearSession,
  isSessionRejected,
  isProxyNetworkError,
  isUpstreamUnavailable,
  ERR,
} = require('../../services/gpoProtocol.service');
const { resolveProxyForMobile, failoverProxyForAccount, releaseProxy } = require('../../utils/proxyResolver');
const gpo = require('../../providers/gpo/gpo-api.provider');
const protocolBalance = require('../../services/protocolBalance.service');
const gpoAccountOrders = require('../../services/gpoAccountOrders.service');
const manualTransfers = require('../../services/manualTransfer.service');
const { normalizeShifts, normalizeDays } = require('../../utils/workShift');
const { startFastConfirm } = require('../../services/cashoutFastConfirm.service');
const walletHistorySync = require('../../jobs/walletHistorySync');
const gpoManagement = require('../../utils/gpoManagementApi');
const { randomFilipinoName, randomEmail } = require('../../utils/filipinoName');

// Pull the official available balance out of a GPO searchCredits response.
// The money field is creditsBalance; retailerId is an account ID, NOT a balance.
function extractRealBalance(data) {
  if (!data || typeof data !== 'object') return null;
  const v = data.creditsBalance ?? data.credits ?? data.balance ?? data.availableBalance;
  return v != null && !isNaN(Number(v)) ? Number(v) : null;
}

function isGpoOrderTimeout(err) {
  return err?.timedOut && /\/ecOrder\/order/.test(err.message || '');
}

// GPO expects the 11-digit local form (09XXXXXXXXX); operators may paste
// 639.../+63... variants. Normalizing before submit/persist keeps
// gpo_manual_transfers.receiver_no comparable with the receiver GPO echoes
// back in the order list (firstField), which the no-order_no reconciliation
// matches on. Falls back to the trimmed input when it isn't a PH mobile.
function normalizeGcashMobile(v) {
  const raw = String(v || '').trim();
  let d = raw.replace(/\D/g, '');
  if (d.startsWith('63')) d = d.slice(2);
  d = d.replace(/^0+/, '');
  const local = d ? `0${d}` : '';
  return /^09\d{9}$/.test(local) ? local : raw;
}

// GPO relays ecPay/GCash outages as code 100018 with the provider's raw text
// (e.g. "[4003] (GCASHOUT) FAILED : Service is currently unavailable."). Give
// the operator a verdict instead of the raw dump, and answer 503 so it reads as
// "retry later", not "this order is bad".
function upstreamUnavailableResponse(res, err, action) {
  const raw = err.body ? JSON.stringify(err.body) : err.message;
  return res.fail(`GPO 上游通道暂时不可用，${action}未提交（未扣款），请稍后重试。原始返回: ${raw}`, 503);
}

const router = express.Router();
router.use(adminAuth);

// gpo_session_token excluded — server-side only, never sent to frontend.
// 地域分组 = gpo_region (synced from GPO Management). The GeeLark/DSP device
// group is derived per-row from the bound cloud phone (see DEVICE_GROUP).
let protocolAccountColumns = null;
let protocolAccountTagsReady = false;
async function getProtocolAccountColumns() {
  if (protocolAccountColumns) return protocolAccountColumns;
  try {
    const [rows] = await pool.execute('SHOW COLUMNS FROM gpo_protocol_accounts');
    protocolAccountColumns = new Set(rows.map(r => r.Field));
  } catch (err) {
    protocolAccountColumns = new Set();
  }
  return protocolAccountColumns;
}

async function ensureProtocolAccountTags() {
  if (protocolAccountTagsReady) return;
  await pool.execute(`
    CREATE TABLE IF NOT EXISTS gpo_protocol_account_tags (
      id INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
      protocol_account_id INT UNSIGNED NOT NULL,
      tag VARCHAR(50) NOT NULL,
      created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
      UNIQUE KEY uq_protocol_account_tag (protocol_account_id, tag),
      KEY idx_protocol_account_tags_tag (tag),
      CONSTRAINT fk_protocol_account_tags_account
        FOREIGN KEY (protocol_account_id) REFERENCES gpo_protocol_accounts(id)
        ON DELETE CASCADE ON UPDATE CASCADE
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4
  `);
  protocolAccountTagsReady = true;
}

function normalizeTags(tags) {
  if (!Array.isArray(tags)) return null;
  const seen = new Set();
  const out = [];
  for (const raw of tags) {
    const tag = String(raw || '').trim().replace(/\s+/g, ' ').slice(0, 50);
    const key = tag.toLowerCase();
    if (!tag || seen.has(key)) continue;
    seen.add(key);
    out.push(tag);
  }
  return out.slice(0, 20);
}

async function replaceAccountTags(accountId, tags) {
  const normalized = normalizeTags(tags);
  if (!normalized) return;
  await ensureProtocolAccountTags();
  const conn = await pool.getConnection();
  try {
    await conn.beginTransaction();
    await conn.execute(`DELETE FROM gpo_protocol_account_tags WHERE protocol_account_id=?`, [accountId]);
    for (const tag of normalized) {
      await conn.execute(
        `INSERT IGNORE INTO gpo_protocol_account_tags (protocol_account_id, tag) VALUES (?, ?)`,
        [accountId, tag]
      );
    }
    await conn.commit();
  } catch (err) {
    await conn.rollback();
    throw err;
  } finally {
    conn.release();
  }
}

function normalizeAccountRow(row) {
  if (!row) return row;
  if (typeof row.tags === 'string') {
    try { row.tags = JSON.parse(row.tags); } catch { row.tags = []; }
  }
  if (!Array.isArray(row.tags)) row.tags = [];
  return row;
}

function accountCol(columns, name, fallback = 'NULL') {
  return columns.has(name) ? `a.${name}` : `${fallback} AS ${name}`;
}

function getCols(columns) {
  const platformBalanceCol = columns.has('platform_balance') ? 'COALESCE(a.platform_balance, 0) AS platform_balance' : '0 AS platform_balance';
  const realBalanceValue = columns.has('last_real_balance') ? 'COALESCE(a.last_real_balance, 0)' : '0';
  const minBalanceValue = columns.has('min_balance') ? 'COALESCE(a.min_balance, 0)' : '0';
  const minBalanceCol = columns.has('min_balance') ? 'a.min_balance' : 'NULL AS min_balance';
  const maxBalanceCol = columns.has('max_balance') ? 'a.max_balance' : 'NULL AS max_balance';
  // 可用余额 = 实际余额(last_real_balance) - 最低余额，下限 0。派单以实际余额为准，平台余额(platform_balance)仅用于对账。
  const availableBalanceCol = `GREATEST(0, ${realBalanceValue} - ${minBalanceValue}) AS available_balance`;
  return `a.id, a.mobile_no, a.channel, ${accountCol(columns, 'card_vendor')}, a.region,
  a.gpo_code, a.gpo_region, ${accountCol(columns, 'retailer_id')}, ${accountCol(columns, 'account_level')}, ${platformBalanceCol},
  ${accountCol(columns, 'last_real_balance')}, ${accountCol(columns, 'last_balance_at')}, a.gpo_session_at, a.gpo_session_ip,
  a.daily_amount_limit, a.daily_count_limit, ${minBalanceCol}, ${maxBalanceCol}, ${availableBalanceCol}, a.online_hours_limit, ${accountCol(columns, 'work_shifts')}, ${accountCol(columns, 'work_days')},
  ${accountCol(columns, 'min_interval_sec')}, ${accountCol(columns, 'max_interval_sec')}, ${accountCol(columns, 'next_available_at')},
  ${accountCol(columns, 'retention_days')}, ${accountCol(columns, 'last_admin_activity_at')},
  a.status, ${columns.has('payout_enabled') ? 'a.payout_enabled' : '1 AS payout_enabled'},
  ${columns.has('deposit_enabled') ? 'a.deposit_enabled' : '1 AS deposit_enabled'}, a.notes,
  a.last_used_at, a.created_at, a.updated_at,
  COALESCE((
    SELECT JSON_ARRAYAGG(t.tag)
      FROM gpo_protocol_account_tags t
     WHERE t.protocol_account_id = a.id
     ORDER BY t.tag
  ), JSON_ARRAY()) AS tags,
  (a.mpin_enc IS NOT NULL) AS has_mpin,
  a.proxy_id,
  p.label AS proxy_label, p.host AS proxy_host, p.port AS proxy_port,
  p.proxy_type, p.last_check_ok AS proxy_online, p.provider AS proxy_provider,
  p.exit_ip AS proxy_exit_ip, p.last_checked_at AS proxy_checked_at,
  (SELECT COALESCE(SUM(t.amount),0) FROM gateway_payout_tasks t
    WHERE t.protocol_account_id=a.id AND t.status='success' AND DATE(t.created_at)=CURDATE()) AS today_amount,
  (SELECT COUNT(*) FROM gateway_payout_tasks t
    WHERE t.protocol_account_id=a.id AND t.status='success' AND DATE(t.created_at)=CURDATE()) AS today_count`;
}

// The account's primary bound cloud phone (active binding first). Its GeeLark
// group and GPS are surfaced read-only on the protocol account (device-sourced).
const DEVICE_PICK = `(
  SELECT b.id FROM cloud_phone_bindings b
   WHERE b.protocol_account_id = a.id
   ORDER BY (b.status='active') DESC, b.id LIMIT 1
)`;

// GET /admin/protocol-accounts → { accounts, regions }
router.get('/', async (req, res) => {
  try {
    await ensureProtocolAccountTags();
    const { status, channel, gpo_region, card_vendor, tag } = req.query;
    const columns = await getProtocolAccountColumns();
    const cols = getCols(columns);
    let sql = `SELECT ${cols},
        dev.group_name AS device_group_name,
        dev.gpo_lat    AS device_lat,
        dev.gpo_lng    AS device_lng
      FROM gpo_protocol_accounts a
      LEFT JOIN ip_proxies p ON p.id = a.proxy_id
      LEFT JOIN cloud_phone_bindings dev ON dev.id = ${DEVICE_PICK}
      WHERE 1=1`;
    const params = [];
    if (status)     { sql += ' AND a.status=?';     params.push(status); }
    if (channel)    { sql += ' AND a.channel=?';    params.push(channel); }
    if (columns.has('card_vendor') && card_vendor) { sql += ' AND a.card_vendor=?'; params.push(card_vendor); }
    if (gpo_region) { sql += ' AND a.gpo_region=?'; params.push(gpo_region); }
    if (tag) {
      sql += ` AND EXISTS (
        SELECT 1 FROM gpo_protocol_account_tags ft
         WHERE ft.protocol_account_id = a.id AND ft.tag LIKE ?
      )`;
      params.push(`%${String(tag).trim()}%`);
    }
    sql += ' ORDER BY a.gpo_region IS NULL, a.gpo_region, a.channel, a.mobile_no';
    const [rows] = await pool.execute(sql, params);
    rows.forEach(normalizeAccountRow);

    // 地域分组 options come from GPO Management; fall back to distinct values in use.
    let regions = await gpoManagement.getRegions().catch(() => []);
    if (!Array.isArray(regions) || !regions.length) {
      const [rr] = await pool.execute(
        `SELECT DISTINCT gpo_region FROM gpo_protocol_accounts WHERE gpo_region IS NOT NULL ORDER BY gpo_region`
      );
      regions = rr.map(r => ({ value: r.gpo_region, label: r.gpo_region }));
    }
    res.ok({ accounts: rows, regions });
  } catch (err) {
    console.error('[protocolAccounts] list failed:', err.message);
    res.fail(err.message, 500);
  }
});

// GET /admin/protocol-accounts/manual-transfers — list 手动转账订单 (paginated).
router.get('/manual-transfers', async (req, res) => {
  try {
    const page = Math.max(1, Number(req.query.page) || 1);
    const size = Math.min(100, Math.max(1, Number(req.query.page_size) || 20));
    const { receiver, status, account_id, order_type, date_from, date_to } = req.query;
    let where = 'WHERE 1=1';
    const params = [];
    if (receiver) { where += ' AND t.receiver_no LIKE ?'; params.push(`%${receiver}%`); }
    if (status)   { where += ' AND LOWER(t.status)=LOWER(?)'; params.push(status); }
    if (account_id) { where += ' AND t.protocol_account_id=?'; params.push(Number(account_id)); }
    if (date_from) { where += ' AND t.created_at>=?'; params.push(`${date_from} 00:00:00`); }
    if (date_to) { where += ' AND t.created_at<=?'; params.push(`${date_to} 23:59:59`); }
    if (order_type === 'cashout') where += ` AND JSON_UNQUOTE(JSON_EXTRACT(t.gpo_receipt_json, '$._type')) = 'cashout'`;
    else if (order_type === 'fundin') where += ` AND JSON_UNQUOTE(JSON_EXTRACT(t.gpo_receipt_json, '$._type')) = 'fundin'`;
    else if (order_type === 'payout') where += ` AND (t.gpo_receipt_json IS NULL OR JSON_UNQUOTE(JSON_EXTRACT(t.gpo_receipt_json, '$._type')) IS NULL)`;
    where += ` AND (t.order_no IS NULL OR t.id = (
      SELECT MIN(t2.id)
        FROM gpo_manual_transfers t2
       WHERE t2.protocol_account_id <=> t.protocol_account_id
         AND t2.order_no = t.order_no
    ))`;
    const [[{ total }]] = await pool.execute(
      `SELECT COUNT(*) AS total FROM gpo_manual_transfers t ${where}`, params
    );
    const exportAll = req.query.all === '1';
    const limitClause = exportAll ? 'LIMIT 5000' : `LIMIT ${size} OFFSET ${(page - 1) * size}`;
    const [list] = await pool.execute(
      `SELECT t.*, a.mobile_no AS account_mobile, a.gpo_code AS account_code
         FROM gpo_manual_transfers t
         LEFT JOIN gpo_protocol_accounts a ON a.id = t.protocol_account_id
         ${where}
         ORDER BY t.id DESC ${limitClause}`,
      params
    );
    res.ok({ list, total, page, page_size: size });
  } catch (err) {
    console.error('[manual-transfers] list failed:', err.message);
    res.fail(err.message || 'Failed to load manual transfers');
  }
});

// GET /admin/protocol-accounts/manual-transfers/:id/status — 单笔状态(内充弹窗轮询用)。
// credited = 平台账本已入账(严格闸门放行);status=success 而 credited=false 表示还在等 GPO 底层订单确认。
router.get('/manual-transfers/:id/status', async (req, res) => {
  try {
    const id = Number(req.params.id);
    if (!Number.isInteger(id) || id <= 0) return res.fail('bad id');
    const [[t]] = await pool.execute(
      `SELECT t.id, t.status, t.order_no,
              EXISTS(SELECT 1 FROM protocol_account_ledger l
                      WHERE l.ref_type='manual_cashout' AND l.ref_id=t.id) AS credited
         FROM gpo_manual_transfers t WHERE t.id=? LIMIT 1`,
      [id]
    );
    if (!t) return res.fail('not found', 404);
    res.ok({ id: t.id, status: t.status, order_no: t.order_no, credited: !!Number(t.credited) });
  } catch (err) {
    res.fail(err.message || 'Failed to load transfer status');
  }
});

// POST /admin/protocol-accounts
router.post('/', async (req, res) => {
  const { mobile_no, channel, card_vendor, region,
          gpo_code, gpo_region, online_hours_limit, work_shifts, work_days,
          min_interval_sec, max_interval_sec,
          mpin, daily_amount_limit, daily_count_limit, min_balance, max_balance, retention_days, status, notes, proxy_id, tags } = req.body;
  if (!mobile_no || !channel) return res.fail('mobile_no and channel are required');
  await ensureProtocolAccountTags();

  let mpin_enc = null, mpin_iv = null, mpin_tag = null;
  if (mpin) {
    const enc = vault.encrypt({ mpin });
    mpin_enc = enc.enc; mpin_iv = enc.iv; mpin_tag = enc.tag;
  }

  const columns = await getProtocolAccountColumns();
  const fields = [
    'mobile_no', 'channel', 'region', 'gpo_code', 'gpo_region',
    'mpin_enc', 'mpin_iv', 'mpin_tag',
    'daily_amount_limit', 'daily_count_limit', 'online_hours_limit',
    'status', 'notes', 'proxy_id'
  ];
  const placeholders = fields.map(() => '?');
  const values = [
    mobile_no, channel, region || null, gpo_code || null, gpo_region || null,
    mpin_enc, mpin_iv, mpin_tag,
    daily_amount_limit || null, daily_count_limit || null, online_hours_limit || null,
    status || 'active', notes || null, proxy_id || null
  ];
  let workShiftsCsv = null, workDaysCsv = null;
  try { workShiftsCsv = normalizeShifts(work_shifts); workDaysCsv = normalizeDays(work_days); }
  catch (e) { return res.fail(e.message); }
  const optionalValues = {
    card_vendor: card_vendor || null,
    work_shifts: workShiftsCsv,
    work_days: workDaysCsv,
    platform_balance: 0,
    min_balance: min_balance || null,
    max_balance: max_balance || null,
    min_interval_sec: min_interval_sec || null,
    max_interval_sec: max_interval_sec || null,
    retention_days: retention_days || null,
    last_admin_activity_at: new Date(),
  };
  for (const [field, value] of Object.entries(optionalValues)) {
    if (!columns.has(field)) continue;
    fields.push(field);
    placeholders.push('?');
    values.push(value);
  }

  const [result] = await pool.execute(
    `INSERT INTO gpo_protocol_accounts (${fields.join(',')}) VALUES (${placeholders.join(',')})`,
    values
  );
  await replaceAccountTags(result.insertId, tags);

  // No proxy picked → assign one now rather than leaving the account to exit
  // through the server's own address on its first login. failoverProxyForAccount
  // pulls from the vendor named by proxy_auto_provider (IPDeep), tops the pool
  // up if it is short, and probes the row before handing it over; standby rows
  // of the backup vendor are never picked.
  if (!proxy_id) {
    const assigned = await failoverProxyForAccount(result.insertId).catch((err) => {
      console.warn(`[protocol] account#${result.insertId} auto proxy assignment failed: ${err.message}`);
      return null;
    });
    console.log(assigned
      ? `[protocol] account#${result.insertId} (${mobile_no}) auto-assigned proxy ${assigned.host}:${assigned.port}`
      : `[protocol] account#${result.insertId} (${mobile_no}) created WITHOUT a proxy — pool empty or vendor misconfigured`);
  }

  const cols = getCols(columns);
  const [rows] = await pool.execute(
    `SELECT ${cols} FROM gpo_protocol_accounts a LEFT JOIN ip_proxies p ON p.id=a.proxy_id WHERE a.id=?`,
    [result.insertId]
  );
  res.ok(normalizeAccountRow(rows[0]));
});

// PATCH /admin/protocol-accounts/:id
router.patch('/:id', async (req, res) => {
  const { region, card_vendor, gpo_code, gpo_region, online_hours_limit, work_shifts, work_days,
          min_interval_sec, max_interval_sec,
          mpin, daily_amount_limit, daily_count_limit, min_balance, max_balance, retention_days, status, payout_enabled, deposit_enabled, notes, proxy_id, tags } = req.body;
  await ensureProtocolAccountTags();
  const columns = await getProtocolAccountColumns();
  const sets = [];
  const params = [];

  if (region             !== undefined) { sets.push('region=?');               params.push(region || null); }
  if (columns.has('card_vendor') && card_vendor !== undefined) { sets.push('card_vendor=?');     params.push(card_vendor || null); }
  if (gpo_code           !== undefined) { sets.push('gpo_code=?');             params.push(gpo_code || null); }
  if (gpo_region         !== undefined) { sets.push('gpo_region=?');           params.push(gpo_region || null); }
  if (online_hours_limit !== undefined) { sets.push('online_hours_limit=?');   params.push(online_hours_limit || null); }
  if (columns.has('work_shifts') && work_shifts !== undefined) {
    try { sets.push('work_shifts=?'); params.push(normalizeShifts(work_shifts)); }
    catch (e) { return res.fail(e.message); }
  }
  if (columns.has('work_days') && work_days !== undefined) {
    try { sets.push('work_days=?'); params.push(normalizeDays(work_days)); }
    catch (e) { return res.fail(e.message); }
  }
  if (columns.has('min_interval_sec') && min_interval_sec !== undefined) { sets.push('min_interval_sec=?');     params.push(min_interval_sec || null); }
  if (columns.has('max_interval_sec') && max_interval_sec !== undefined) { sets.push('max_interval_sec=?');     params.push(max_interval_sec || null); }
  if (columns.has('retention_days') && retention_days !== undefined) { sets.push('retention_days=?'); params.push(retention_days || null); }
  if (daily_amount_limit !== undefined) { sets.push('daily_amount_limit=?');   params.push(daily_amount_limit || null); }
  if (daily_count_limit  !== undefined) { sets.push('daily_count_limit=?');    params.push(daily_count_limit || null); }
  if (columns.has('min_balance') && min_balance !== undefined) { sets.push('min_balance=?');          params.push(min_balance || null); }
  if (columns.has('max_balance') && max_balance !== undefined) { sets.push('max_balance=?');          params.push(max_balance || null); }
  if (status             !== undefined) { sets.push('status=?');               params.push(status); }
  if (columns.has('payout_enabled') && payout_enabled !== undefined) { sets.push('payout_enabled=?'); params.push(payout_enabled ? 1 : 0); }
  if (columns.has('deposit_enabled') && deposit_enabled !== undefined) { sets.push('deposit_enabled=?'); params.push(deposit_enabled ? 1 : 0); }
  if (notes              !== undefined) { sets.push('notes=?');                params.push(notes || null); }
  if (proxy_id           !== undefined) { sets.push('proxy_id=?');             params.push(proxy_id || null); }

  if (mpin) {
    const enc = vault.encrypt({ mpin });
    sets.push('mpin_enc=?', 'mpin_iv=?', 'mpin_tag=?');
    params.push(enc.enc, enc.iv, enc.tag);
  }

  if (sets.length || Array.isArray(tags)) sets.push('last_admin_activity_at=NOW()');

  if (!sets.length && !Array.isArray(tags)) return res.fail('Nothing to update');
  if (sets.length) {
    params.push(req.params.id);
    await pool.execute(`UPDATE gpo_protocol_accounts SET ${sets.join(',')} WHERE id=?`, params);
  }
  await replaceAccountTags(req.params.id, tags);
  const cols = getCols(columns);
  const [rows] = await pool.execute(
    `SELECT ${cols} FROM gpo_protocol_accounts a LEFT JOIN ip_proxies p ON p.id=a.proxy_id WHERE a.id=?`,
    [req.params.id]
  );
  res.ok(normalizeAccountRow(rows[0]) || {});
});

// POST /admin/protocol-accounts/:id/clear-session
router.post('/:id/clear-session', async (req, res) => {
  await pool.execute(
    `UPDATE gpo_protocol_accounts SET gpo_session_token=NULL, gpo_session_at=NULL, updated_at=NOW() WHERE id=?`,
    [req.params.id]
  );
  res.ok(null, 'session cleared');
});

// POST /admin/protocol-accounts/:id/sync-from-gpo
// Fetch gpo_region and MPIN from GPO Management using the stored gpo_code,
// then update gpo_protocol_accounts in-place.
router.post('/:id/sync-from-gpo', async (req, res) => {
  const { getGpoCredentials } = require('../../utils/gpoManagementApi');

  const [[account]] = await pool.execute(
    `SELECT id, gpo_code FROM gpo_protocol_accounts WHERE id=? LIMIT 1`,
    [req.params.id]
  );
  if (!account)          return res.fail('Protocol account not found', 404);
  if (!account.gpo_code) return res.fail('gpo_code not set — enter it first then sync');

  const creds = await getGpoCredentials(account.gpo_code).catch(() => null);
  if (!creds) return res.fail('GPO Management returned no data for gpo_code: ' + account.gpo_code);

  const sets = ['updated_at=NOW()'];
  const params = [];
  if (creds.region) { sets.push('gpo_region=?'); params.push(creds.region); }
  if (creds.mpin) {
    const enc = vault.encrypt({ mpin: creds.mpin });
    sets.push('mpin_enc=?', 'mpin_iv=?', 'mpin_tag=?');
    params.push(enc.enc, enc.iv, enc.tag);
  }

  if (sets.length === 1) return res.ok({ synced: false, message: 'GPO Management returned no region or MPIN' });

  params.push(account.id);
  await pool.execute(`UPDATE gpo_protocol_accounts SET ${sets.join(',')} WHERE id=?`, params);

  await ensureProtocolAccountTags();
  const columns = await getProtocolAccountColumns();
  const cols = getCols(columns);
  const [[updated]] = await pool.execute(
    `SELECT ${cols} FROM gpo_protocol_accounts a LEFT JOIN ip_proxies p ON p.id=a.proxy_id WHERE a.id=?`,
    [account.id]
  );
  res.ok({ synced: true, region: creds.region || null, has_mpin: !!creds.mpin, account: normalizeAccountRow(updated) });
});

// POST /admin/protocol-accounts/:id/login
// Manually warm up the GPO protocol session using the stored MPIN and the
// first active binding that has device params (gpo_device_id) configured.
router.post('/:id/login', async (req, res) => {
  const id = Number(req.params.id);

  const [[account]] = await pool.execute(
    `SELECT id, mobile_no, mpin_enc, mpin_iv, mpin_tag, status
     FROM gpo_protocol_accounts WHERE id=? LIMIT 1`,
    [id]
  );
  if (!account)          return res.fail('Protocol account not found', 404);
  if (!account.mpin_enc) return res.fail('MPIN not set — use Rekey MPIN first');

  const [[binding]] = await pool.execute(
    `SELECT id FROM cloud_phone_bindings
     WHERE protocol_account_id=? AND status='active' AND gpo_device_id IS NOT NULL
     ORDER BY id ASC LIMIT 1`,
    [id]
  );
  if (!binding) return res.fail('No active binding with device params found for this account');

  let creds;
  try { creds = vault.decrypt(account.mpin_enc, account.mpin_iv, account.mpin_tag); }
  catch { return res.fail('Failed to decrypt MPIN'); }
  if (!creds?.mpin) return res.fail('Stored MPIN is invalid');

  const proxy = await resolveProxyForMobile(account.mobile_no).catch(() => null);

  try {
    // A login response alone is insufficient: GPO can immediately reject the
    // issued JWT. Require one authenticated balance read before showing logged in.
    await withSession(id, (token, opts) => gpo.getBalance(token, opts), { retryNetwork: true });
    const [[updated]] = await pool.execute(
      `SELECT gpo_session_at, account_level FROM gpo_protocol_accounts WHERE id=?`, [id]
    );
    res.ok({ message: 'Login successful', session_at: updated?.gpo_session_at || null, account_level: updated?.account_level || null });
  } catch (err) {
    // 100098 = new device — GPO sent SMS OTP to the SIM; prompt admin to enter it
    if (err.code === ERR.NEW_DEVICE_REQUIRED) {
      return res.ok({
        needs_otp:  true,
        message:    'GPO 已发送短信验证码到云手机 SIM 卡，请输入验证码完成设备注册',
        gpo_body:   err.body  ?? null,
        gpo_code:   err.gpoCode ?? null,
      });
    }
    const detail = err.body ? ` — GPO: ${JSON.stringify(err.body)}` : '';
    res.fail(`Login failed: ${err.message}${detail}`);
  }
});

// POST /admin/protocol-accounts/:id/refresh-profile
// Force a fresh GPO re-login (ignoring the 2h session cache) to pull the latest
// account profile, then return it. Same OTP/new-device handling as /login.
router.post('/:id/refresh-profile', async (req, res) => {
  const id = Number(req.params.id);

  const [[account]] = await pool.execute(
    `SELECT id, mobile_no, mpin_enc, mpin_iv, mpin_tag
     FROM gpo_protocol_accounts WHERE id=? LIMIT 1`, [id]
  );
  if (!account)          return res.fail('Protocol account not found', 404);
  if (!account.mpin_enc) return res.fail('MPIN not set — use Rekey MPIN first');

  const [[binding]] = await pool.execute(
    `SELECT id FROM cloud_phone_bindings
     WHERE protocol_account_id=? AND status='active' AND gpo_device_id IS NOT NULL
     ORDER BY id ASC LIMIT 1`, [id]
  );
  if (!binding) return res.fail('No active binding with device params found for this account');

  let creds;
  try { creds = vault.decrypt(account.mpin_enc, account.mpin_iv, account.mpin_tag); }
  catch { return res.fail('Failed to decrypt MPIN'); }
  if (!creds?.mpin) return res.fail('Stored MPIN is invalid');

  const proxy = await resolveProxyForMobile(account.mobile_no).catch(() => null);

  try {
    // Force re-login: 用 ensureSession 的显式 force,而不是先把 token 抹掉再登。
    // 抹 token 是在锁外动公共资源:那一瞬间别人(代收 /start、代付 worker)正用着的
    // 会话就没了,它下一个请求就是 100005。force 在**持账号锁**的前提下换会话。
    await ensureSession(binding.id, account.mobile_no, creds.mpin, proxy?.url || null, true,
      { source: 'admin:protocolAccounts:forceRelogin', force: true });

    const [[row]] = await pool.execute(
      `SELECT mobile_no, gpo_code, retailer_id, account_level, gpo_profile_json,
              gpo_session_at, last_used_at, created_at
         FROM gpo_protocol_accounts WHERE id=?`, [id]
    );
    let profile = null;
    try { profile = row?.gpo_profile_json ? JSON.parse(row.gpo_profile_json) : null; } catch {}
    res.ok({
      mobile_no: row.mobile_no, gpo_code: row.gpo_code, retailer_id: row.retailer_id,
      account_level: row.account_level, gpo_session_at: row.gpo_session_at,
      last_used_at: row.last_used_at, created_at: row.created_at, profile,
    });
  } catch (err) {
    if (err.code === ERR.NEW_DEVICE_REQUIRED) {
      return res.ok({
        needs_otp: true,
        message:   'GPO 已发送短信验证码到云手机 SIM 卡，请输入验证码完成设备注册',
        gpo_body:  err.body ?? null,
        gpo_code:  err.gpoCode ?? null,
      });
    }
    const detail = err.body ? ` — GPO: ${JSON.stringify(err.body)}` : '';
    res.fail(`Refresh failed: ${err.message}${detail}`);
  }
});

// POST /admin/protocol-accounts/:id/verify-otp
// Submit the SMS OTP received after a 100098 "New device" response.
// On success, registers the device with GPO and performs the full login.
router.post('/:id/verify-otp', async (req, res) => {
  const id = Number(req.params.id);
  const { code } = req.body;
  if (!code?.trim()) return res.fail('验证码不能为空');

  const [[account]] = await pool.execute(
    `SELECT id, mobile_no, mpin_enc, mpin_iv, mpin_tag FROM gpo_protocol_accounts WHERE id=? LIMIT 1`,
    [id]
  );
  if (!account)          return res.fail('Protocol account not found', 404);
  if (!account.mpin_enc) return res.fail('MPIN not set');

  const [[binding]] = await pool.execute(
    `SELECT id FROM cloud_phone_bindings
     WHERE protocol_account_id=? AND status='active' AND gpo_device_id IS NOT NULL
     ORDER BY id ASC LIMIT 1`,
    [id]
  );
  if (!binding) return res.fail('No active binding with device params found');

  const proxy = await resolveProxyForMobile(account.mobile_no).catch(() => null);

  // Step 1: verify OTP → registers this deviceId with GPO
  try {
    await verifyNewDevice(binding.id, account.mobile_no, code.trim(), proxy?.url || null);
  } catch (err) {
    const detail = err.body ? ` — GPO: ${JSON.stringify(err.body)}` : '';
    return res.fail(`验证失败: ${err.message}${detail}`);
  }

  // Step 2: device registered — perform login
  let creds;
  try { creds = vault.decrypt(account.mpin_enc, account.mpin_iv, account.mpin_tag); }
  catch { return res.fail('Failed to decrypt MPIN'); }

  try {
    await ensureSession(binding.id, account.mobile_no, creds.mpin, proxy?.url || null, true,
      { source: 'admin:protocolAccounts:verifyDevice' });
    const [[updated]] = await pool.execute(
      `SELECT gpo_session_at FROM gpo_protocol_accounts WHERE id=?`, [id]
    );
    res.ok({ message: '设备验证成功，已登录', session_at: updated?.gpo_session_at || null });
  } catch (err) {
    const detail = err.body ? ` — GPO: ${JSON.stringify(err.body)}` : '';
    res.fail(`验证通过但登录失败: ${err.message}${detail}`);
  }
});

// ── Shared helper: resolve session context (mpin + binding + proxy) ───────────
async function resolveSessionCtx(id) {
  const [[account]] = await pool.execute(
    `SELECT id, mobile_no, mpin_enc, mpin_iv, mpin_tag, status
     FROM gpo_protocol_accounts WHERE id=? LIMIT 1`,
    [id]
  );
  if (!account)          throw Object.assign(new Error('Protocol account not found'), { status: 404 });
  if (!account.mpin_enc) throw new Error('MPIN not set — use Rekey MPIN first');

  const [[binding]] = await pool.execute(
    `SELECT id FROM cloud_phone_bindings
     WHERE protocol_account_id=? AND status='active' AND gpo_device_id IS NOT NULL
     ORDER BY id ASC LIMIT 1`,
    [id]
  );
  if (!binding) throw new Error('No active binding with device params found for this account');

  let creds;
  try { creds = vault.decrypt(account.mpin_enc, account.mpin_iv, account.mpin_tag); }
  catch { throw new Error('Failed to decrypt MPIN'); }
  if (!creds?.mpin) throw new Error('Stored MPIN is invalid');

  const proxy = await resolveProxyForMobile(account.mobile_no).catch(() => null);
  const { token, opts } = await ensureSession(binding.id, account.mobile_no, creds.mpin, proxy?.url || null, true,
    { source: 'admin:protocolAccounts:session' });
  return { account, token, opts };
}

const isSessionExpired = isSessionRejected;

// Run a GPO call with the account's session; if GPO reports the session is dead,
// clear the cached token, force a fresh login, and retry. For non-mutating reads,
// proxy network errors also switch the account to another available IP.
async function withSession(id, fn, options = {}) {
  const retryNetwork = options.retryNetwork === true;
  // 动钱操作(如 cashout)不宜对含糊网络错误盲目重试(可能重复出款),但「连接建立阶段就失败、
  // 请求从未发出」(err.preSend, 见 gpo-api describeFetchError)是安全的 —— 换出口 IP 重试一次,
  // 否则操作员手动重试还是打到同一个坏代理、一直 "fetch failed"。
  const retryConnRefused = options.retryConnRefused === true;
  for (let attempt = 0; attempt < 3; attempt++) {
    let ctx = null;
    try {
      ctx = await resolveSessionCtx(id);   // 登录也在此,代理被封时 403 会在这里抛
      return await fn(ctx.token, ctx.opts);
    } catch (err) {
      // nginx/边缘 403 = 代理出口 IP 被 GPO 封 → 自动换代理重试。登录或读取阶段都可能触发;
      // 403 表示请求没到 GPO 应用(边缘就挡了),重试安全,故不受 retryNetwork 限制。
      if (err && err.status === 403 && attempt < 2) {
        const replacement = await failoverProxyForAccount(id, { reason: 'blocked-403' }).catch(() => null);
        if (replacement) {
          console.log(`[protocol] proxy blocked (403) for account#${id} — switched IP and retrying`);
          await clearSession(id).catch(() => {});
          continue;
        }
        console.warn(`[protocol] account#${id} got 403 but no replacement proxy available`);
      }
      if (isSessionExpired(err) && attempt < 2) {
        console.log(`[protocol] session dead for account#${id} — clearing and re-logging in`);
        await clearSession(id).catch(() => {});
        continue;
      }
      if (retryNetwork && isProxyNetworkError(err) && attempt < 2) {
        const replacement = await failoverProxyForAccount(id, { reason: 'network' }).catch(() => null);
        if (replacement) {
          console.log(`[protocol] proxy network error for account#${id} — switched IP and retrying`);
          await clearSession(id).catch(() => {});
          continue;
        }
      }
      if (!retryNetwork && retryConnRefused && isProxyNetworkError(err) && !err?.preSend && attempt < 2 && ctx && typeof options.verifyBeforeRetry === 'function') {
        let safeToRetry = false;
        try {
          safeToRetry = await options.verifyBeforeRetry(err, ctx);
        } catch (verifyErr) {
          console.warn(`[protocol] account#${id} network retry verification failed: ${verifyErr.message}`);
        }
        if (safeToRetry) {
          const replacement = await failoverProxyForAccount(id, { reason: 'network-verified-absent' }).catch(() => null);
          if (replacement) {
            console.log(`[protocol] verified no submitted order for account#${id} — switched IP and retrying`);
            await clearSession(id).catch(() => {});
            continue;
          }
          console.warn(`[protocol] account#${id} verified no submitted order but no replacement proxy available`);
        }
      }
      // 仅对「连接被拒 / DNS 解析失败」(请求从未发出)做安全切换重试 —— 动钱操作也不会重复出款。
      if (!retryNetwork && retryConnRefused && err?.preSend === true && attempt < 2) {
        const replacement = await failoverProxyForAccount(id, { reason: 'conn-refused' }).catch(() => null);
        if (replacement) {
          console.log(`[protocol] proxy connect refused for account#${id} — switched IP and retrying (safe: request never sent)`);
          await clearSession(id).catch(() => {});
          continue;
        }
        console.warn(`[protocol] account#${id} connect refused but no replacement proxy available`);
      }
      if (isSessionExpired(err)) await clearSession(id).catch(() => {});
      throw err;
    }
  }
}

// POST /admin/protocol-accounts/:id/balance
router.post('/:id/balance', async (req, res) => {
  try {
    const id = Number(req.params.id);
    const data = await withSession(id, (token, opts) => gpo.getBalance(token, opts), { retryNetwork: true });
    console.log('[protocol-balance] raw GPO response:', JSON.stringify(data));
    // Capture the GPO retailerId once (it's stable per account, not a balance).
    if (data?.retailerId != null) {
      await pool.execute(
        `UPDATE gpo_protocol_accounts SET retailer_id=? WHERE id=? AND retailer_id IS NULL`,
        [data.retailerId, id]
      );
    }
    // Persist the latest real balance so it shows after a page reload.
    const real = extractRealBalance(data);
    if (real != null) {
      await pool.execute(
        `UPDATE gpo_protocol_accounts SET last_real_balance=?, last_balance_at=NOW() WHERE id=?`,
        [real, id]
      );
    }
    res.ok(data);
  } catch (err) {
    const detail = err.body ? ` — GPO: ${JSON.stringify(err.body)}` : '';
    res.fail(`${err.message}${detail}`, err.status || 400);
  }
});

// POST /admin/protocol-accounts/:id/reconcile-balance
// 归正平台余额: fetch the official GPO balance and snap platform_balance to it.
router.post('/:id/reconcile-balance', async (req, res) => {
  const id = Number(req.params.id);
  try {
    const data = await withSession(id, (token, opts) => gpo.getBalance(token, opts), { retryNetwork: true });
    const real = extractRealBalance(data);
    if (real == null) return res.fail('GPO 未返回可识别的余额字段,无法归正');
    await pool.execute(`UPDATE gpo_protocol_accounts SET last_real_balance=?, last_balance_at=NOW() WHERE id=?`, [real, id]);
    const r = await protocolBalance.reconcile(id, real, `归正: 平台余额 → 真实余额 ${real}`);
    res.ok({ ...r, real_balance: real });
  } catch (err) {
    const detail = err.body ? ` — GPO: ${JSON.stringify(err.body)}` : '';
    res.fail(`${err.message}${detail}`, err.status || 400);
  }
});

// POST /admin/protocol-accounts/reconcile-balance/batch  { ids: [...] }
// Batch 归正 — reconciles each account in turn, never aborting on one failure.
router.post('/reconcile-balance/batch', async (req, res) => {
  const ids = Array.isArray(req.body?.ids) ? req.body.ids.map(Number).filter(Boolean) : [];
  if (!ids.length) return res.fail('ids 不能为空');
  const results = [];
  for (const id of ids) {
    try {
      const data = await withSession(id, (token, opts) => gpo.getBalance(token, opts), { retryNetwork: true });
      const real = extractRealBalance(data);
      if (real == null) { results.push({ id, ok: false, error: '无可识别余额字段' }); continue; }
      await pool.execute(`UPDATE gpo_protocol_accounts SET last_real_balance=?, last_balance_at=NOW() WHERE id=?`, [real, id]);
      const r = await protocolBalance.reconcile(id, real, `批量归正: 平台余额 → 真实余额 ${real}`);
      results.push({ id, ok: true, real_balance: real, ...r });
    } catch (err) {
      results.push({ id, ok: false, error: err.message });
    }
  }
  res.ok({ results, total: ids.length, succeeded: results.filter(r => r.ok).length });
});

// POST /admin/protocol-accounts/batch-update  { ids, card_vendor?, daily_amount_limit?, daily_count_limit?, min_balance?, max_balance?, online_hours_limit?, status? }
// Batch-edit daily limits and/or status across accounts. Only provided fields change.
router.post('/batch-update', async (req, res) => {
  const ids = Array.isArray(req.body?.ids) ? req.body.ids.map(Number).filter(Boolean) : [];
  if (!ids.length) return res.fail('ids 不能为空');

  const { card_vendor, daily_amount_limit, daily_count_limit, min_balance, max_balance, online_hours_limit, work_shifts, work_days, min_interval_sec, max_interval_sec, status } = req.body;
  const columns = await getProtocolAccountColumns();
  const sets = [];
  const params = [];
  const numOrNull = v => (v === '' || v === null || v === undefined || Number(v) === 0 ? null : Number(v));
  if (columns.has('card_vendor') && card_vendor !== undefined) { sets.push('card_vendor=?');   params.push(card_vendor || null); }
  if (daily_amount_limit !== undefined) { sets.push('daily_amount_limit=?'); params.push(numOrNull(daily_amount_limit)); }
  if (daily_count_limit  !== undefined) { sets.push('daily_count_limit=?');  params.push(numOrNull(daily_count_limit)); }
  if (columns.has('min_balance') && min_balance !== undefined) { sets.push('min_balance=?');        params.push(numOrNull(min_balance)); }
  if (columns.has('max_balance') && max_balance !== undefined) { sets.push('max_balance=?');        params.push(numOrNull(max_balance)); }
  if (online_hours_limit !== undefined) { sets.push('online_hours_limit=?'); params.push(numOrNull(online_hours_limit)); }
  if (columns.has('work_shifts') && work_shifts !== undefined) {
    try { sets.push('work_shifts=?'); params.push(normalizeShifts(work_shifts)); }
    catch (e) { return res.fail(e.message); }
  }
  if (columns.has('work_days') && work_days !== undefined) {
    try { sets.push('work_days=?'); params.push(normalizeDays(work_days)); }
    catch (e) { return res.fail(e.message); }
  }
  if (columns.has('min_interval_sec') && min_interval_sec !== undefined) { sets.push('min_interval_sec=?');   params.push(numOrNull(min_interval_sec)); }
  if (columns.has('max_interval_sec') && max_interval_sec !== undefined) { sets.push('max_interval_sec=?');   params.push(numOrNull(max_interval_sec)); }
  if (status             !== undefined) {
    if (!['active', 'inactive', 'suspended'].includes(status)) return res.fail('无效状态');
    sets.push('status=?'); params.push(status);
  }
  if (!sets.length) return res.fail('没有要更新的字段');

  sets.push('updated_at=NOW()');
  const placeholders = ids.map(() => '?').join(',');
  await pool.execute(
    `UPDATE gpo_protocol_accounts SET ${sets.join(',')} WHERE id IN (${placeholders})`,
    [...params, ...ids]
  );
  res.ok({ updated: ids.length });
});

// POST /admin/protocol-accounts/batch-login  { ids }
// Logs in each account; reports per-account result (OTP-required accounts are flagged).
router.post('/batch-login', async (req, res) => {
  const ids = Array.isArray(req.body?.ids) ? req.body.ids.map(Number).filter(Boolean) : [];
  if (!ids.length) return res.fail('ids 不能为空');
  const results = [];
  for (const id of ids) {
    try {
      await resolveSessionCtx(id); // performs login via ensureSession
      const [[u]] = await pool.execute(`SELECT gpo_session_at FROM gpo_protocol_accounts WHERE id=?`, [id]);
      results.push({ id, ok: true, session_at: u?.gpo_session_at || null });
    } catch (err) {
      if (err.code === ERR.NEW_DEVICE_REQUIRED) results.push({ id, ok: false, needs_otp: true, error: '需要短信验证(新设备),请单独登录' });
      else results.push({ id, ok: false, error: err.message });
    }
  }
  res.ok({ results, total: ids.length, succeeded: results.filter(r => r.ok).length });
});

// POST /admin/protocol-accounts/batch-logout  { ids }
// Clears each account's cached session (best-effort GPO logout if a live token exists).
router.post('/batch-logout', async (req, res) => {
  const ids = Array.isArray(req.body?.ids) ? req.body.ids.map(Number).filter(Boolean) : [];
  if (!ids.length) return res.fail('ids 不能为空');
  const results = [];
  for (const id of ids) {
    try {
      const [[acc]] = await pool.execute(
        `SELECT gpo_session_token FROM gpo_protocol_accounts WHERE id=? LIMIT 1`, [id]
      );
      // Best-effort remote logout only when we already hold a token (never re-login here).
      if (acc?.gpo_session_token) {
        const proxy = null; // proxy not needed for a best-effort logout
        await gpo.logout(acc.gpo_session_token, { proxyUrl: proxy }).catch(() => null);
      }
      await pool.execute(
        `UPDATE gpo_protocol_accounts SET gpo_session_token=NULL, gpo_session_at=NULL, updated_at=NOW() WHERE id=?`, [id]
      );
      await releaseProxy(id).catch(() => {});
      results.push({ id, ok: true });
    } catch (err) {
      results.push({ id, ok: false, error: err.message });
    }
  }
  res.ok({ results, total: ids.length, succeeded: results.filter(r => r.ok).length });
});
// POST /admin/protocol-accounts/batch-rotate-proxy  { ids }
// Rotates the exit IP / proxy for a batch of protocol accounts.
router.post('/batch-rotate-proxy', async (req, res) => {
  const ids = Array.isArray(req.body?.ids) ? req.body.ids.map(Number).filter(Boolean) : [];
  if (!ids.length) return res.fail('ids 不能为空');
  const results = [];
  for (const id of ids) {
    try {
      const replacement = await failoverProxyForAccount(id);
      results.push({ id, ok: true, proxy: replacement });
    } catch (err) {
      results.push({ id, ok: false, error: err.message });
    }
  }
  res.ok({ results, total: ids.length, succeeded: results.filter(r => r.ok).length });
});

// POST /admin/protocol-accounts/:id/rotate-proxy
router.post('/:id/rotate-proxy', async (req, res) => {
  const id = Number(req.params.id);
  try {
    const replacement = await failoverProxyForAccount(id);
    if (replacement) {
      res.ok({ message: 'IP rotated successfully', proxy: replacement });
    } else {
      res.fail('No available proxy to rotate / switch to');
    }
  } catch (err) {
    res.fail(err.message);
  }
});


// GET /admin/protocol-accounts/:id/stats — today / this-month in-out totals
router.get('/:id/stats', async (req, res) => {
  try {
    const stats = await protocolBalance.getStats(Number(req.params.id));
    res.ok(stats);
  } catch (err) {
    res.fail(err.message, 400);
  }
});

// Ensure the account's RetailerID (required by the credits APIs). Captures it
// via a balance call if not yet stored. Must be called inside a withSession cb.
async function ensureRetailerId(id, token, opts) {
  const [[acc]] = await pool.execute(`SELECT retailer_id FROM gpo_protocol_accounts WHERE id=?`, [id]);
  let rid = acc?.retailer_id;
  if (rid == null) {
    const bal = await gpo.getBalance(token, opts).catch(() => null);
    rid = bal?.retailerId;
    if (rid != null) await pool.execute(`UPDATE gpo_protocol_accounts SET retailer_id=? WHERE id=? AND retailer_id IS NULL`, [rid, id]);
  }
  return rid;
}

// POST /admin/protocol-accounts/:id/fund-in/dragonpay-banks — Online Bank list.
router.post('/:id/fund-in/dragonpay-banks', async (req, res) => {
  const id = Number(req.params.id);
  try {
    const data = await withSession(id, async (token, opts) => {
      const body = { RetailerID: await ensureRetailerId(id, token, opts) };
      if (req.body?.channel_id != null) body.channelId = req.body.channel_id;
      console.log('[fund-in] getDragonPayBanks req:', JSON.stringify(body));
      return gpo.getDragonPayBanks(token, body, opts);
    });
    console.log('[fund-in] getDragonPayBanks raw:', JSON.stringify(data));
    res.ok(data);
  } catch (err) {
    const detail = err.body ? ` — GPO: ${JSON.stringify(err.body)}` : '';
    res.fail(`${err.message}${detail}`, err.status || 400);
  }
});

// POST /admin/protocol-accounts/:id/fund-in/dragonpay — generate Online Bank pay link.
// Body: { amount, bank_code, channel_id? }. Returns the DragonPay reference/link.
router.post('/:id/fund-in/dragonpay', requirePermission('action.protocol.fundin'), async (req, res) => {
  const id   = Number(req.params.id);
  const amt  = Number(req.body?.amount);
  const bank = String(req.body?.bank_code || '').trim();
  // Email is required by DragonPay; auto-generate one if none supplied.
  const email = String(req.body?.email || '').trim() || randomEmail();
  if (!amt || amt <= 0) return res.fail('金额必须为正数');
  if (!bank)            return res.fail('请选择银行');
  try {
    const data = await withSession(id, async (token, opts) => {
      const body = { RetailerID: await ensureRetailerId(id, token, opts), amount: String(amt), bankCode: bank, bank, Email: email, email };
      if (req.body?.channel_id != null) body.channelId = req.body.channel_id;
      if (req.body?.extra && typeof req.body.extra === 'object') Object.assign(body, req.body.extra);
      console.log('[fund-in] generateDragonPayReference req:', JSON.stringify(body));
      return gpo.generateDragonPayReference(token, body, opts);
    });
    console.log('[fund-in] generateDragonPayReference raw:', JSON.stringify(data));
    res.ok(data);
  } catch (err) {
    const detail = err.body ? ` — GPO: ${JSON.stringify(err.body)}` : '';
    res.fail(`${err.message}${detail}`, err.status || 400);
  }
});

// POST /admin/protocol-accounts/:id/fund-in/channels — list Fund In channels.
router.post('/:id/fund-in/channels', async (req, res) => {
  try {
    const data = await withSession(Number(req.params.id), (t, o) => gpo.getCreditsChannels(t, o), { retryNetwork: true });
    console.log('[fund-in] channels raw:', JSON.stringify(data));
    res.ok(data);
  } catch (err) {
    const detail = err.body ? ` — GPO: ${JSON.stringify(err.body)}` : '';
    res.fail(`${err.message}${detail}`, err.status || 400);
  }
});

// POST /admin/protocol-accounts/:id/fund-in — generate a Fund In barcode / pay link.
// Body: { amount, channel_id?, extra? }. Returns the raw GPO response (contains
// the barcode / payment link). Field names are logged for verification.
router.post('/:id/fund-in', requirePermission('action.protocol.fundin'), async (req, res) => {
  const id  = Number(req.params.id);
  const amt = Number(req.body?.amount);
  if (!amt || amt <= 0) return res.fail('金额必须为正数');

  const [[acc]] = await pool.execute(`SELECT retailer_id FROM gpo_protocol_accounts WHERE id=?`, [id]);

  try {
    const data = await withSession(id, async (token, opts) => {
      // RetailerID is required by generateBarcode — capture via balance if absent.
      let retailerId = acc?.retailer_id;
      if (retailerId == null) {
        const bal = await gpo.getBalance(token, opts).catch(() => null);
        retailerId = bal?.retailerId;
        if (retailerId != null) {
          await pool.execute(`UPDATE gpo_protocol_accounts SET retailer_id=? WHERE id=? AND retailer_id IS NULL`, [retailerId, id]);
        }
      }
      const body = { RetailerID: retailerId, amount: String(amt) };
      if (req.body?.channel_id != null) { body.channelId = req.body.channel_id; body.channel = req.body.channel_id; }
      if (req.body?.bank_code != null)  { body.bankCode = req.body.bank_code; body.bank = req.body.bank_code; }
      if (req.body?.extra && typeof req.body.extra === 'object') Object.assign(body, req.body.extra);
      console.log('[fund-in] generateBarcode req:', JSON.stringify(body));
      return gpo.generateBarcode(token, body, opts);
    });
    console.log('[fund-in] generateBarcode raw:', JSON.stringify(data));
    res.ok(data);
  } catch (err) {
    const detail = err.body ? ` — GPO: ${JSON.stringify(err.body)}` : '';
    res.fail(`${err.message}${detail}`, err.status || 400);
  }
});

// POST /admin/protocol-accounts/:id/fund-in/history — Wallet History (内充记录).
// Calls searchCreditsDeal; pagination fields mirror myKitaOrders by default.
router.post('/:id/fund-in/history', async (req, res) => {
  const params = (req.body?.params && typeof req.body.params === 'object')
    ? req.body.params
    : { condition: '', current: '1', size: '30', timeSlot: '1', startTime: '', endTime: '', type: '1' };
  try {
    const data = await withSession(Number(req.params.id), (t, o) => gpo.searchCreditsDeal(t, params, o), { retryNetwork: true });
    console.log('[fund-in] history raw:', JSON.stringify(data).slice(0, 1200));
    res.ok(data);
  } catch (err) {
    const detail = err.body ? ` — GPO: ${JSON.stringify(err.body)}` : '';
    res.fail(`${err.message}${detail}`, err.status || 400);
  }
});

// POST /admin/protocol-accounts/:id/transfer — manual GPO → GCash transfer.
// Same flow as a test payout: enter amount + receiver mobile, submit via the
// account's protocol session. GPO only pays out to GCash, so channel is fixed.
router.post('/:id/transfer', requirePermission('action.protocol.transfer'), async (req, res) => {
  const id = Number(req.params.id);
  const receiver = normalizeGcashMobile(req.body?.receiver_mobile);
  const amt      = Number(req.body?.amount);
  if (!receiver)            return res.fail('收款手机号不能为空');
  if (!amt || amt <= 0)     return res.fail('金额必须为正数');

  // No name supplied → generate a random Filipino name (persisted below).
  const name = String(req.body?.receiver_name || '').trim() || randomFilipinoName();

  const diag = {};   // surfaced in the error response for debugging
  try {
    const result = await withSession(id, async (token, opts) => {
      // Resolve the receiver's customerId (required by submitOrder); tolerate failure.
      let cust = null;
      try { cust = await gpo.checkCustomerStatus(receiver, token, opts); }
      catch (e) {
        // Session expired → rethrow so withSession re-logs in and retries the whole flow.
        if (isSessionExpired(e)) throw e;
        // New receiver has no record (100018 etc.) — tolerate, GPO creates it on order.
        diag.checkErr = e.body || e.message;
        console.error('[transfer] checkCustomerStatus error:', e.message, e.body ? JSON.stringify(e.body) : '');
      }
      diag.check = cust;
      console.log('[transfer] checkCustomerStatus raw:', JSON.stringify(cust));
      // customerStatus resp: {customerStatus:"Yes", recentCustomers:{customerId, mobile}} (object).
      const rc = cust?.recentCustomers;
      const customerId = Array.isArray(rc) ? rc[0]?.customerId : (rc?.customerId ?? cust?.customerId);
      diag.customerId = customerId ?? null;
      // EXACT Pa-Cash In body captured from a live successful order (heap dump 2026-06-14):
      // receiver mobile in accountNumber + customerMobile (NO firstField); type "4"; money
      // plain string; itemCode/skusId empty; customerId "0" when not a recent customer.
      const orderBody = {
        payType:        '1',
        money:          String(Number(amt)),
        itemCode:       '',
        customerId:     customerId != null ? String(customerId) : '0',
        skusId:         '',
        secondField:    name,
        accountNumber:  receiver,
        type:           '4',
        customerMobile: receiver,
        productName:    'GCASH',
      };
      diag.orderBody = orderBody;
      console.log('[transfer] submitOrder req:', JSON.stringify(orderBody));
      return gpo.submitOrder(token, orderBody, opts);
    });

    // Submitted OK → record an 'out' on the platform balance, touch last_used_at.
    await protocolBalance.recordMovement(pool, {
      accountId: id, direction: 'out', changeType: 'transfer', amount: amt,
      refType: 'transfer',
      remark: `手动转账 → ${receiver} (${name})`,
    }).catch(e => console.error('[transfer] ledger failed:', e.message));
    await pool.execute(`UPDATE gpo_protocol_accounts SET last_used_at=NOW() WHERE id=?`, [id]);

    // Persist as a 手动订单 (manual transfer order) with the GPO receipt.
    const od = result || {};
    const realName = od.identifier || od.accountName || name;
    await manualTransfers.saveManualTransfer(pool, {
      protocolAccountId: id,
      orderNo: od.orderNo || null,
      receiverNo: receiver,
      receiverName: realName,
      amount: od.transAmount ?? amt,
      fee: od.convenienceFee ?? null,
      total: od.money ?? null,
      status: String(od.status || 'success').toLowerCase() === 'completed' ? 'success' : (od.status || 'success'),
      receipt: od,
      operatorUserId: req.user?.id ?? null,
    }).catch(e => console.error('[transfer] manual-transfer save failed:', e.message));

    // Keep the receiver name and link to the protocol account's region/gpo_code.
    const [[pa]] = await pool.execute(
      `SELECT gpo_code, gpo_region FROM gpo_protocol_accounts WHERE id=? LIMIT 1`, [id]
    ).catch(() => [[null]]);
    await pool.execute(
      `INSERT INTO gateway_receiver_accounts (account_no, account_name, region, last_gpo_code, last_gpo_account_id, last_payout_at)
       VALUES (?, ?, ?, ?, ?, NOW())
       ON DUPLICATE KEY UPDATE
         account_name = COALESCE(VALUES(account_name), account_name),
         region = COALESCE(VALUES(region), region),
         last_gpo_code = COALESCE(VALUES(last_gpo_code), last_gpo_code),
         last_gpo_account_id = COALESCE(VALUES(last_gpo_account_id), last_gpo_account_id),
         last_payout_at = NOW(),
         updated_at = NOW()`,
      [receiver, name, pa?.gpo_region || null, pa?.gpo_code || null, id]
    ).catch(e => console.error('[transfer] receiver upsert failed:', e.message));

    // Auto-capture the underlying GPO order into 底层订单 for 对账 (best-effort).
    if (od.orderNo) await gpoAccountOrders.upsertOrders(id, [od]).catch(() => {});

    res.ok({ success: true, receiver, amount: amt, receiver_name: name, result });
  } catch (err) {
    // Submit timed out → the order may still complete on GPO. Persist a
    // processing 手动订单 so the status-sync job can match it against the
    // account's Pa-Cash In order list (底层订单) and confirm/fail it, instead
    // of losing the order (and tempting the operator to pay out twice).
    if (isGpoOrderTimeout(err)) {
      await manualTransfers.saveManualTransfer(pool, {
        protocolAccountId: id,
        orderNo: null,
        receiverNo: receiver,
        receiverName: name,
        amount: amt,
        status: 'processing',
        receipt: { timeout: true, message: err.message, receiver, amount: amt },
        operatorUserId: req.user?.id ?? null,
      }).catch(e => console.error('[transfer] timeout manual-transfer save failed:', e.message));
      return res.ok({
        success: true,
        pending: true,
        receiver,
        amount: amt,
        receiver_name: name,
        message: 'GPO 下单响应超时，订单可能仍在处理中。系统会通过底层订单同步自动确认成功或失败，请勿重复提交。',
      });
    }
    if (isUpstreamUnavailable(err)) return upstreamUnavailableResponse(res, err, '转账');
    const detail = err.body ? ` — GPO: ${JSON.stringify(err.body)}` : '';
    // Surface checkCustomerStatus result + resolved customerId for diagnosis.
    const diagStr = ` | 诊断: check=${JSON.stringify(diag.check ?? diag.checkErr ?? null)} customerId=${diag.customerId ?? 'null'}`;
    res.fail(`${err.message}${detail}${diagStr}`, err.status || 400);
  }
});

// POST /admin/protocol-accounts/:id/cashout — Pa-Cash Out (GCASHOUT)
//
// GPO can be slow through mobile proxies; if we exceed the reverse-proxy
// timeout nginx answers 504 with an HTML page while the cash-out keeps
// running server-side — the operator then retries and pays out twice. So we
// answer with a JSON "pending" response before that limit and finish the
// order (persist + balance credit) in the background; the status-sync job
// picks it up from there.
router.post('/:id/cashout', requirePermission('action.protocol.cashout'), async (req, res) => {
  const { amount, account_name, idtype, idnumber } = req.body || {};
  const customer_mobile = normalizeGcashMobile(req.body?.customer_mobile);
  if (!customer_mobile) return res.fail('customer_mobile is required');
  if (!amount || isNaN(Number(amount)) || Number(amount) <= 0) return res.fail('amount must be a positive number');

  const id = Number(req.params.id);
  const amt = Number(amount);
  const fee = Math.round(amt * 0.02 * 100) / 100;
  const RESPONSE_TIMEOUT_MS = Number(process.env.CASHOUT_RESPONSE_TIMEOUT_MS || 5_000);

  const verifyCashOutNotSubmitted = async (err, ctx) => {
    console.warn(`[cashout] account#${id} submit network error; verifying recent orders before retry: ${err.message}`);
    const params = { condition: '', current: '1', size: '50', timeSlot: '1', startTime: '', endTime: '', type: '6' };
    const verifyTimeoutMs = Number(process.env.CASHOUT_VERIFY_TIMEOUT_MS || 5_000);
    const data = await gpo.getOrders(ctx.token, params, { ...ctx.opts, timeoutMs: verifyTimeoutMs });
    await gpoAccountOrders.upsertOrders(id, data).catch(() => {});

    const wantNo = String(customer_mobile || '').replace(/\D/g, '');
    const wantAmt = Number(amt);
    const windowMs = Number(process.env.CASHOUT_VERIFY_WINDOW_MINUTES || 15) * 60 * 1000;
    const cutoff = Date.now() - windowMs;
    const list = gpoAccountOrders.extractList(data);

    for (const raw of list) {
      const n = gpoAccountOrders.normalize(raw);
      if (!n) continue;
      const recv = String(n.receiver_no || '').replace(/\D/g, '');
      if (recv !== wantNo) continue;
      const amountMatches = Math.abs(Number(n.amount || 0) - wantAmt) < 0.01
        || Math.abs(Number(n.total || 0) - (wantAmt + fee)) < 0.01;
      if (!amountMatches) continue;
      const orderAt = n.order_at ? new Date(n.order_at).getTime() : NaN;
      if (!Number.isFinite(orderAt) || orderAt < cutoff) continue;
      console.warn(`[cashout] account#${id} matched possible submitted order ${n.order_no}; not retrying to avoid duplicate`);
      return false;
    }
    return true;
  };

  // Persist as 手动订单 + credit balance — shared by the fast path and the
  // background continuation after a pending response.
  const finalize = async (result) => {
    await pool.execute(`UPDATE gpo_protocol_accounts SET last_used_at=NOW() WHERE id=?`, [id]);

    const od = result || {};
    const st = String(od.status || od.orderStatus || '').toLowerCase();
    const isCompleted = ['completed', 'success', 'done', '1'].includes(st);
    const status = isCompleted ? 'success' : 'processing';

    const savedTransfer = await manualTransfers.saveManualTransfer(pool, {
      protocolAccountId: id,
      orderNo: od.orderNo || null,
      receiverNo: customer_mobile,
      receiverName: account_name || '',
      amount: amt,
      fee,
      total: amt + fee,
      status,
      receipt: { ...od, _type: 'cashout', productName: 'GCASHOUT' },
      operatorUserId: req.user?.id ?? null,
    }).catch(e => { console.error('[cashout] manual-transfer save failed:', e.message); return null; });

    // Immediately-completed cash-out → credit amount+fee to the platform
    // balance now; otherwise the status-sync job credits on confirmation.
    if (savedTransfer?.id && status === 'success') {
      await manualTransfers.creditCashOutSuccess(pool, savedTransfer.id)
        .catch(e => console.error('[cashout] balance credit failed:', e.message));
    }

    // Auto-capture into 底层订单 (best-effort)
    if (od.orderNo) await gpoAccountOrders.upsertOrders(id, [od]).catch(() => {});

    // 未即时完成的单:趁提交会话还热,短周期轮询查收(不依赖后续登录/人工抓单)
    const tid = savedTransfer?.id ?? placeholderTransfer?.id ?? null;
    if (tid && status !== 'success') startFastConfirm(id, tid);

    return { success: true, customer: customer_mobile, amount: amt, fee: { convenienceFee: fee, totalAmount: amt + fee }, order: result, transfer_id: tid };
  };

  let responded = false;
  const placeholderTransfer = await manualTransfers.saveManualTransfer(pool, {
    protocolAccountId: id,
    orderNo: null,
    receiverNo: customer_mobile,
    receiverName: account_name || '',
    amount: amt,
    fee,
    total: amt + fee,
    status: 'processing',
    receipt: {
      _type: 'cashout',
      productName: 'GCASHOUT',
      precreated: true,
      customer_mobile,
      amount: amt,
    },
    operatorUserId: req.user?.id ?? null,
  }).catch(e => { console.error('[cashout] precreate manual-transfer failed:', e.message); return null; });

  const timer = setTimeout(() => {
    if (responded) return;
    responded = true;
    res.ok({
      success: true,
      pending: true,
      customer: customer_mobile,
      amount: amt,
      transfer_id: placeholderTransfer?.id ?? null,
      message: 'GPO 响应较慢，订单仍在提交中。请稍后在「手动订单」查看结果；确认前切勿重复提交，以免重复出款。',
    });
    console.warn(`[cashout] account#${id} slow GPO response — pending answer sent after ${RESPONSE_TIMEOUT_MS}ms, continuing in background`);
  }, RESPONSE_TIMEOUT_MS);

  try {
    const result = await withSession(id, (token, opts) =>
      gpo.submitCashOut(token, {
        customerMobile: customer_mobile, money: amt,
        accountName: account_name || '', idtype: idtype || '', idnumber: idnumber || '',
      }, opts),
      {
        retryConnRefused: true,
        verifyBeforeRetry: verifyCashOutNotSubmitted,
      }   // 代理断线时先核验最近订单;确认未提交才换IP重试,避免重复出款。
    );
    const payload = await finalize(result);
    clearTimeout(timer);
    if (!responded) {
      responded = true;
      res.ok(payload);
    } else {
      console.log(`[cashout] account#${id} completed after pending response (order ${result?.orderNo || 'n/a'})`);
    }
  } catch (err) {
    clearTimeout(timer);
    const detail = err.body ? ` — GPO: ${JSON.stringify(err.body)}` : '';
    if (isGpoOrderTimeout(err)) {
      let timeoutTransferId = placeholderTransfer?.id ?? null;
      if (!timeoutTransferId) {
        const saved = await manualTransfers.saveManualTransfer(pool, {
          protocolAccountId: id,
          orderNo: null,
          receiverNo: customer_mobile,
          receiverName: account_name || '',
          amount: amt,
          fee,
          total: amt + fee,
          status: 'processing',
          receipt: { _type: 'cashout', productName: 'GCASHOUT', timeout: true, message: err.message, customer_mobile, amount: amt },
          operatorUserId: req.user?.id ?? null,
        }).catch(e => { console.error('[cashout] timeout manual-transfer save failed:', e.message); return null; });
        timeoutTransferId = saved?.id ?? null;
      }
      // 提交超时的单最依赖抓单确认 —— 立刻用热会话快速查收
      if (timeoutTransferId) startFastConfirm(id, timeoutTransferId);
      if (!responded) {
        responded = true;
        return res.ok({
          success: true,
          pending: true,
          customer: customer_mobile,
          amount: amt,
          transfer_id: timeoutTransferId,
          message: 'GPO 下单响应超时，订单可能仍在处理中。系统会通过底层订单同步自动确认成功或失败，请勿重复提交。',
        });
      }
      console.warn(`[cashout] account#${id} order timed out after pending response; saved processing row for reconciliation`);
      return;
    }
    // GPO answered with an error body → the order was definitively rejected
    // (nothing was submitted). Fail the precreated 手动订单 right away so it
    // doesn't sit in processing for the 2h hard timeout — and, worse, get
    // claimed by an unrelated same-amount CASHOUT SMS (double credit). The
    // submit_failed marker keeps the SMS claimer away from this row for good.
    // Ambiguous network errors (no body) keep the placeholder processing so
    // the order-list reconciliation can still confirm a slow success.
    if (placeholderTransfer?.id && err.body) {
      const failedReceipt = JSON.stringify({
        _type: 'cashout', productName: 'GCASHOUT', precreated: true,
        customer_mobile, amount: amt,
        submit_failed: true, error: String(err.message || 'GPO rejected').slice(0, 500),
      });
      await pool.execute(
        `UPDATE gpo_manual_transfers
            SET status='failed', gpo_receipt_json=?, updated_at=NOW()
          WHERE id=? AND LOWER(status)='processing'`,
        [failedReceipt, placeholderTransfer.id]
      ).catch(e => console.error('[cashout] placeholder fail-mark failed:', e.message));
    }
    if (!responded) {
      responded = true;
      if (isUpstreamUnavailable(err)) return upstreamUnavailableResponse(res, err, '存款');
      res.fail(`${err.message}${detail}`, err.status || 400);
    } else {
      console.error(`[cashout] account#${id} failed after pending response: ${err.message}${detail}`);
    }
  }
});

// POST /admin/protocol-accounts/:id/cashout-validate — fee query only
router.post('/:id/cashout-validate', async (req, res) => {
  const { amount } = req.body || {};
  if (!amount || Number(amount) <= 0) return res.fail('amount required');
  const amt = Number(amount);
  try {
    const data = await withSession(Number(req.params.id),
      (token, opts) => gpo.validateCashOut(token, amt, opts),
      { retryNetwork: true }
    );
    const feeValue = data?.convenienceFee ?? data?.fee ?? data?.serviceFee ?? data?.charge;
    const totalValue = data?.totalAmount ?? data?.total ?? data?.amountDue;
    const fee = feeValue != null && !Number.isNaN(Number(feeValue))
      ? Number(feeValue)
      : Math.round(amt * 0.02 * 100) / 100;
    const total = totalValue != null && !Number.isNaN(Number(totalValue))
      ? Number(totalValue)
      : amt + fee;
    res.ok({ amount: amt, convenienceFee: fee, totalAmount: total, rate: fee && amt ? `${((fee / amt) * 100).toFixed(2)}%` : null, raw: data });
  } catch (err) {
    const fee = Math.round(amt * 0.02 * 100) / 100;
    const detail = err.body ? ` — GPO: ${JSON.stringify(err.body)}` : '';
    res.ok({ amount: amt, convenienceFee: fee, totalAmount: amt + fee, rate: '2%', warning: `${err.message}${detail}` });
  }
});

// POST /admin/protocol-accounts/:id/logout
router.post('/:id/logout', async (req, res) => {
  const id = Number(req.params.id);
  try {
    const { token, opts } = await resolveSessionCtx(id);
    await gpo.logout(token, opts).catch(() => null); // best-effort
    await pool.execute(
      `UPDATE gpo_protocol_accounts SET gpo_session_token=NULL, gpo_session_at=NULL, updated_at=NOW() WHERE id=?`,
      [id]
    );
    // "Take off the uniform": an explicit logout returns the proxy to the pool.
    await releaseProxy(id).catch(() => {});
    res.ok({ message: 'Logged out' });
  } catch (err) {
    const detail = err.body ? ` — GPO: ${JSON.stringify(err.body)}` : '';
    res.fail(`${err.message}${detail}`, err.status || 400);
  }
});

// GET /admin/protocol-accounts/:id/profile — GPO account profile (from login).
router.get('/:id/profile', async (req, res) => {
  try {
    const [[row]] = await pool.execute(
      `SELECT mobile_no, gpo_code, retailer_id, account_level, gpo_profile_json,
              gpo_session_at, last_used_at, created_at
         FROM gpo_protocol_accounts WHERE id=?`, [Number(req.params.id)]
    );
    if (!row) return res.fail('Protocol account not found', 404);
    let profile = null;
    try { profile = row.gpo_profile_json ? JSON.parse(row.gpo_profile_json) : null; } catch {}
    res.ok({
      mobile_no: row.mobile_no, gpo_code: row.gpo_code, retailer_id: row.retailer_id,
      account_level: row.account_level, gpo_session_at: row.gpo_session_at,
      last_used_at: row.last_used_at, created_at: row.created_at, profile,
    });
  } catch (err) {
    res.fail(err.message || 'Failed to load profile');
  }
});

// GET /admin/protocol-accounts/:id/exit-ips — this account's recent exit-IP
// history from the ownership ledger (exit IPs it has used, newest first), plus
// the IP it is currently logged in from so the UI can mark it.
router.get('/:id/exit-ips', async (req, res) => {
  try {
    const id = Number(req.params.id);
    const [[acc]] = await pool.execute(
      `SELECT gpo_session_ip, (gpo_session_at IS NOT NULL) AS online
         FROM gpo_protocol_accounts WHERE id=? LIMIT 1`, [id]
    );
    if (!acc) return res.fail('Protocol account not found', 404);
    const [rows] = await pool.execute(
      `SELECT exit_ip, created_at AS first_seen, last_used_at AS last_seen
         FROM proxy_exit_ip_owners WHERE account_id=? ORDER BY last_used_at DESC LIMIT 200`,
      [id]
    ).catch(() => [[]]);
    res.ok({
      current_ip: acc.online ? (acc.gpo_session_ip || null) : null,
      history: rows,
    });
  } catch (err) {
    res.fail(err.message || 'Failed to load exit IPs');
  }
});

// POST /admin/protocol-accounts/:id/orders — fetch live orders AND persist them for 对账.
router.post('/:id/orders', async (req, res) => {
  try {
    const id = Number(req.params.id);
    const data = await withSession(id, (token, opts) => gpo.getOrders(token, undefined, opts), { retryNetwork: true });
    // Capture-on-view: snapshot the returned orders (best-effort, never blocks the response).
    let saved = 0;
    try { saved = await gpoAccountOrders.upsertOrders(id, data); }
    catch (e) { console.error(`[protocol-orders] persist failed for #${id}:`, e.message); }
    res.ok({ live: data, saved });
  } catch (err) {
    const detail = err.body ? ` — GPO: ${JSON.stringify(err.body)}` : '';
    res.fail(`${err.message}${detail}`, err.status || 400);
  }
});

// POST /admin/protocol-accounts/:id/fetch-wallet — 抓取内充记录 → gpo_account_orders
router.post('/:id/fetch-wallet', async (req, res) => {
  try {
    const id = Number(req.params.id);
    const data = await withSession(
      id,
      (token, opts) => gpo.searchCreditsDeal(token, { condition: '', current: '1', size: '30', timeSlot: '1', startTime: '', endTime: '', type: '1' }, opts),
      { retryNetwork: true }
    );
    const records = Array.isArray(data) ? data : (data?.records || data?.list || []);
    let inserted = 0;
    for (const r of records) {
      try {
        if (await walletHistorySync.saveFundInRecord(id, r)) inserted++;
      } catch (e) {
        console.warn(`[fetch-wallet] account#${id} fund-in save failed: ${e.message}`);
      }
    }
    res.ok({ records: records.length, inserted, raw: records });
  } catch (err) {
    const detail = err.body ? ` — GPO: ${JSON.stringify(err.body)}` : '';
    res.fail(`${err.message}${detail}`, err.status || 400);
  }
});

// GET /admin/protocol-accounts/:id/stored-orders — persisted GPO orders, reconciled
// against our payout tasks (provider_order_id) and manual transfers (order_no).
// ?match=unmatched|duplicate|matched filters; response includes summary counts.
router.get('/:id/stored-orders', async (req, res) => {
  try {
    const id   = Number(req.params.id);
    const page = Math.max(1, Number(req.query.page) || 1);
    const size = Math.min(200, Math.max(1, Number(req.query.page_size) || 50));

    // join once; reuse for both list and summary
    const JOINS = `
      FROM gpo_account_orders o
      LEFT JOIN gpo_manual_transfers mt
             ON mt.order_no = o.order_no AND mt.protocol_account_id = o.protocol_account_id
      LEFT JOIN gateway_payout_tasks  pt  ON pt.provider_order_id = o.order_no
      WHERE o.protocol_account_id = ?`;

    let matchWhere = '';
    if (req.query.match === 'unmatched') {
      matchWhere = " AND pt.task_no IS NULL AND mt.id IS NULL AND LOWER(o.status) IN ('completed', 'success')";
    }
    else if (req.query.match === 'duplicate') matchWhere = ' AND pt.task_no IS NOT NULL AND mt.id IS NOT NULL';
    else if (req.query.match === 'matched') matchWhere = ' AND (pt.task_no IS NOT NULL OR mt.id IS NOT NULL)';

    const [[summary]] = await pool.execute(
      `SELECT COUNT(DISTINCT o.id) AS total,
              COUNT(DISTINCT IF(pt.task_no IS NULL AND mt.id IS NULL AND LOWER(o.status) IN ('completed', 'success'), o.id, NULL)) AS unmatched,
              COUNT(DISTINCT IF(pt.task_no IS NOT NULL AND mt.id IS NOT NULL, o.id, NULL)) AS duplicate
       ${JOINS}`, [id]
    );

    const [rows] = await pool.execute(
      `SELECT o.id, o.order_no, o.order_type, o.amount, o.fee, o.total, o.status,
              o.receiver_no, o.receiver_name, o.order_at, o.synced_at,
              mt.id AS manual_id, mt.status AS manual_status,
              pt.id AS task_id, pt.task_no, pt.status AS task_status, pt.merchant_order_no
       ${JOINS}${matchWhere}
       ORDER BY (o.order_at IS NULL), o.order_at DESC, o.id DESC
       LIMIT ${size} OFFSET ${(page - 1) * size}`,
      [id]
    );

    const list = rows.map(r => ({
      ...r,
      match_type: (r.task_no && r.manual_id) ? 'duplicate'
                : r.task_no ? 'task'
                : r.manual_id ? 'manual'
                : (['completed', 'success'].includes(String(r.status || '').toLowerCase()) ? 'unmatched' : 'failed'),
    }));

    res.ok({
      list, page, page_size: size,
      total: Number(summary.total || 0),
      unmatched: Number(summary.unmatched || 0),
      duplicate: Number(summary.duplicate || 0),
    });
  } catch (err) {
    res.fail(err.message || 'Failed to load stored orders');
  }
});

// DELETE /admin/protocol-accounts/:id
router.delete('/:id', async (req, res) => {
  await pool.execute('DELETE FROM gpo_protocol_accounts WHERE id=?', [req.params.id]);
  res.ok({ deleted: true });
});

module.exports = router;
