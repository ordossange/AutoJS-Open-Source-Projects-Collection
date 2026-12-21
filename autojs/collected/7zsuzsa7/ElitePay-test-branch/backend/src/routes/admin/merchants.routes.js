const router = require('express').Router();
const bcrypt = require('bcryptjs');
const crypto = require('crypto');
const db = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');
const requirePermission = require('../../middleware/requirePermission');
const { securityAlert } = require('../../utils/securityAlert');
const { validateNotifyUrl } = require('../../utils/urlSafety');

router.use(adminAuth);

const MERCHANT_COLS = `
  m.id, m.merchant_code, m.merchant_name, m.status, m.environment, m.api_key,
  m.fee_rate, m.payout_fee_rate, m.topup_fee_rate, m.deposit_fee_rate,
  m.deposit_min_amount, m.deposit_max_amount, m.deposit_fee_mode, m.deposit_default_mode,
  m.deposit_enabled, m.payout_enabled,
  m.currency, m.notify_url, m.payin_notify_url, m.payout_notify_url, m.ip_whitelist, m.usdt_address, m.remark,
  m.tg_group,
  m.login_ip_restriction, m.login_ip_whitelist,
  m.created_at, m.updated_at,
  COALESCE(b.available_balance,0) AS available_balance,
  COALESCE(b.frozen_balance,0)    AS frozen_balance,
  m.agent_id, a.agent_name
`;

function buildMerchantCode() {
  const yymmdd = new Date().toISOString().slice(2, 10).replace(/-/g, '');
  return `M${yymmdd}${crypto.randomBytes(4).toString('hex').toUpperCase()}`;
}

// ── List ──────────────────────────────────────────────────────────────────────
router.get('/', async (req, res) => {
  const { status, keyword, page = 1, page_size = 20 } = req.query;
  const limit = Math.min(Number(page_size) || 20, 100);
  const offset = (Math.max(Number(page) || 1, 1) - 1) * limit;
  const where = []; const params = [];
  if (status) { where.push('m.status=?'); params.push(status); }
  if (keyword) {
    where.push('(m.merchant_code LIKE ? OR m.merchant_name LIKE ?)');
    params.push(`%${keyword}%`, `%${keyword}%`);
  }
  const w = where.length ? 'WHERE ' + where.join(' AND ') : '';
  try {
    const [rows] = await db.query(
      `SELECT ${MERCHANT_COLS}
       FROM gateway_merchants m
       LEFT JOIN gateway_merchant_balances b ON b.merchant_id=m.id AND b.currency=m.currency
       LEFT JOIN gateway_agents a ON a.id=m.agent_id
       ${w} ORDER BY m.id DESC LIMIT ? OFFSET ?`,
      [...params, limit, offset]
    );
    const [[{ total }]] = await db.query(
      `SELECT COUNT(*) AS total FROM gateway_merchants m ${w}`, params
    );
    res.ok({ list: rows, total, page: Number(page), page_size: limit });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── Create ────────────────────────────────────────────────────────────────────
router.post('/', requirePermission('action.merchant.edit'), async (req, res) => {
  const {
    merchant_name,
    fee_rate = 0, payout_fee_rate = 0, topup_fee_rate = 0,
    deposit_enabled = 1, payout_enabled = 1,
    currency = 'PHP', notify_url, payin_notify_url, payout_notify_url, ip_whitelist, remark
  } = req.body;
  if (!merchant_name) return res.fail('merchant_name required');

  const apiKey    = 'mk_' + crypto.randomBytes(16).toString('hex');
  const apiSecret = crypto.randomBytes(32).toString('hex');

  const conn = await db.getConnection();
  try {
    await conn.beginTransaction();
    let result = null;
    let merchantCode = null;
    for (let i = 0; i < 5; i += 1) {
      merchantCode = buildMerchantCode();
      try {
        [result] = await conn.query(
          `INSERT INTO gateway_merchants
           (merchant_code, merchant_name, status, api_key, api_secret,
            fee_rate, payout_fee_rate, topup_fee_rate, deposit_enabled, payout_enabled,
            currency, notify_url, payin_notify_url, payout_notify_url, ip_whitelist, remark)
           VALUES (?, ?, 'active', ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)`,
          [merchantCode, merchant_name, apiKey, apiSecret,
           fee_rate, payout_fee_rate, topup_fee_rate,
           deposit_enabled ? 1 : 0, payout_enabled ? 1 : 0,
           currency, notify_url || null, payin_notify_url || null, payout_notify_url || null, ip_whitelist || null, remark || null]
        );
        break;
      } catch (e) {
        if (e.code === 'ER_DUP_ENTRY' && i < 4) continue;
        throw e;
      }
    }
    await conn.query(
      'INSERT INTO gateway_merchant_balances (merchant_id, currency) VALUES (?, ?)',
      [result.insertId, currency]
    );
    await conn.commit();
    res.ok({ id: result.insertId, merchant_code: merchantCode, api_key: apiKey, api_secret: apiSecret });
  } catch (e) {
    await conn.rollback();
    if (e.code === 'ER_DUP_ENTRY') return res.fail('Merchant code already exists');
    res.fail(e.message, 500);
  } finally {
    conn.release();
  }
});

// ── Detail ────────────────────────────────────────────────────────────────────
router.get('/:id', async (req, res) => {
  try {
    const [rows] = await db.query(
      `SELECT ${MERCHANT_COLS}
       FROM gateway_merchants m
       LEFT JOIN gateway_merchant_balances b ON b.merchant_id=m.id AND b.currency=m.currency
       LEFT JOIN gateway_agents a ON a.id=m.agent_id
       WHERE m.id=?`,
      [req.params.id]
    );
    if (!rows[0]) return res.fail('Not found', 404);
    const [users] = await db.query(
      `SELECT id, username, role, status, last_login_at, created_at,
              (totp_secret IS NOT NULL AND totp_secret != '') AS has_2fa
       FROM gateway_merchant_users WHERE merchant_id=? ORDER BY id`,
      [req.params.id]
    );
    res.ok({ ...rows[0], users });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// Detailed account movements for the merchant detail view.
router.get('/:id/balance-logs', async (req, res) => {
  const limit = Math.min(Math.max(Number(req.query.limit) || 50, 1), 200);
  try {
    const [rows] = await db.query(
      `SELECT id, currency, change_type, amount, balance_before, balance_after,
              frozen_before, frozen_after, ref_no, remark, created_at
         FROM gateway_merchant_balance_logs
        WHERE merchant_id=? ORDER BY id DESC LIMIT ?`,
      [req.params.id, limit]
    );
    res.ok(rows);
  } catch (e) { res.fail(e.message, 500); }
});

// ── Update merchant ───────────────────────────────────────────────────────────
router.patch('/:id', async (req, res) => {
  const {
    merchant_name, notify_url, payin_notify_url, payout_notify_url, fee_rate, payout_fee_rate, topup_fee_rate, deposit_fee_rate,
    deposit_min_amount, deposit_max_amount, deposit_fee_mode, deposit_default_mode, remark,

    deposit_enabled, payout_enabled,
    ip_whitelist, usdt_address, tg_group,
    login_ip_restriction, login_ip_whitelist,
  } = req.body;
  for (const [field, url] of [['notify_url', notify_url], ['payin_notify_url', payin_notify_url], ['payout_notify_url', payout_notify_url]]) {
    if (url) {
      const urlErr = validateNotifyUrl(url);
      if (urlErr) return res.fail(urlErr.replace('notify_url', field), 400);
    }
  }
  try {
    const [r] = await db.query(
      `UPDATE gateway_merchants
       SET merchant_name=COALESCE(?,merchant_name),
           notify_url=?,
           payin_notify_url=?,
           payout_notify_url=?,
           fee_rate=COALESCE(?,fee_rate),
           payout_fee_rate=COALESCE(?,payout_fee_rate),
           topup_fee_rate=COALESCE(?,topup_fee_rate),
           deposit_fee_rate=COALESCE(?,deposit_fee_rate),
           deposit_min_amount=?,
           deposit_max_amount=?,
           deposit_fee_mode=COALESCE(?,deposit_fee_mode),
           deposit_default_mode=?,
           deposit_enabled=COALESCE(?,deposit_enabled),
           payout_enabled=COALESCE(?,payout_enabled),
           remark=?,
           ip_whitelist=?,
           usdt_address=?,
           tg_group=?,
           login_ip_restriction=COALESCE(?,login_ip_restriction),
           login_ip_whitelist=?,
           updated_at=NOW()
       WHERE id=?`,
      [
        merchant_name || null,
        notify_url ?? null,
        payin_notify_url ?? null,
        payout_notify_url ?? null,
        fee_rate ?? null,
        payout_fee_rate ?? null,
        topup_fee_rate ?? null,
        deposit_fee_rate ?? null,
        (deposit_min_amount === '' || deposit_min_amount == null) ? null : Number(deposit_min_amount),
        (deposit_max_amount === '' || deposit_max_amount == null) ? null : Number(deposit_max_amount),
        ['both', 'full_credit', 'fit_balance'].includes(deposit_fee_mode) ? deposit_fee_mode : null,
        ['full_credit', 'fit_balance'].includes(deposit_default_mode) ? deposit_default_mode : null,
        deposit_enabled != null ? (deposit_enabled ? 1 : 0) : null,
        payout_enabled  != null ? (payout_enabled  ? 1 : 0) : null,
        remark ?? null,
        ip_whitelist ?? null,
        usdt_address ?? null,
        tg_group ?? null,
        login_ip_restriction != null ? (login_ip_restriction ? 1 : 0) : null,
        login_ip_whitelist ?? null,
        req.params.id,
      ]
    );
    if (!r.affectedRows) return res.fail('Not found', 404);
    res.ok(null, 'updated');
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── Environment switch (sandbox / live) ───────────────────────────────────────
// 单套 API key,环境由此开关决定(参考 PGPAY):sandbox 只建测试单不动真实资金,
// live 走真实余额与真实 GPO 出款/收款。前端切 live 时需二次确认。
router.patch('/:id/environment', requirePermission('action.merchant.edit'), async (req, res) => {
  const env = req.body?.environment === 'live' ? 'live' : 'sandbox';
  try {
    const [r] = await db.query(
      `UPDATE gateway_merchants SET environment=?, updated_at=NOW() WHERE id=?`,
      [env, req.params.id]
    );
    if (!r.affectedRows) return res.fail('Not found', 404);
    res.ok({ environment: env }, 'updated');
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── Toggle status ─────────────────────────────────────────────────────────────
router.patch('/:id/status', requirePermission('action.merchant.toggle'), async (req, res) => {
  const { status } = req.body;
  if (!['active', 'disabled'].includes(status)) return res.fail('Invalid status');
  try {
    const [r] = await db.query('UPDATE gateway_merchants SET status=? WHERE id=?', [status, req.params.id]);
    if (!r.affectedRows) return res.fail('Not found', 404);
    res.ok({ status });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── Reset API secret ──────────────────────────────────────────────────────────
router.post('/:id/reset-api-secret', requirePermission('action.merchant.reset_key'), async (req, res) => {
  try {
    const newSecret = crypto.randomBytes(32).toString('hex');
    const [r] = await db.query(
      'UPDATE gateway_merchants SET api_secret=?, updated_at=NOW() WHERE id=?',
      [newSecret, req.params.id]
    );
    if (!r.affectedRows) return res.fail('Not found', 404);
    res.ok({ api_secret: newSecret });
  } catch (e) {
    res.fail(e.message, 500);
  }
});


// ── Add user ──────────────────────────────────────────────────────────────────
router.post('/:id/users', requirePermission('action.merchant.user_create'), async (req, res) => {
  const { username, password, role = 'staff' } = req.body;
  if (!username || !password) return res.fail('username and password required');
  if (password.length < 8) return res.fail('Password must be at least 8 characters');
  if (!['owner', 'staff'].includes(role)) return res.fail('Invalid role');
  try {
    const [ms] = await db.query('SELECT id FROM gateway_merchants WHERE id=?', [req.params.id]);
    if (!ms[0]) return res.fail('Merchant not found', 404);
    const hash = await bcrypt.hash(password, 12);
    const [r] = await db.query(
      'INSERT INTO gateway_merchant_users (merchant_id, username, password_hash, role) VALUES (?, ?, ?, ?)',
      [req.params.id, username, hash, role]
    );
    res.ok({ id: r.insertId, username, role });
  } catch (e) {
    if (e.code === 'ER_DUP_ENTRY') return res.fail('Username already exists');
    res.fail(e.message, 500);
  }
});

// ── Reset user password ───────────────────────────────────────────────────────
router.post('/:id/users/:userId/reset-password', requirePermission('action.merchant.user_reset_password'), async (req, res) => {
  const { new_password } = req.body;
  if (!new_password || new_password.length < 8) return res.fail('new_password must be at least 8 characters');
  try {
    const hash = await bcrypt.hash(new_password, 12);
    const [r] = await db.query(
      'UPDATE gateway_merchant_users SET password_hash=? WHERE id=? AND merchant_id=?',
      [hash, req.params.userId, req.params.id]
    );
    if (!r.affectedRows) return res.fail('User not found', 404);
    res.ok(null, 'Password reset');
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── Reset user 2FA ────────────────────────────────────────────────────────────
router.post('/:id/users/:userId/reset-2fa', requirePermission('action.merchant.user_reset_2fa'), async (req, res) => {
  try {
    const [r] = await db.query(
      'UPDATE gateway_merchant_users SET totp_secret=NULL WHERE id=? AND merchant_id=?',
      [req.params.userId, req.params.id]
    );
    if (!r.affectedRows) return res.fail('User not found', 404);
    res.ok(null, '2FA reset');
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── Manual balance adjustment ────────────────────────────────────────────────
// POST /:id/adjust-balance  { amount (+/-), remark }
// Positive credits, negative debits the merchant's available balance. Guarded so
// it can't push available balance below zero.
const ledger = require('../../services/ledger.service');
router.post('/:id/adjust-balance', requirePermission('action.merchant.balance'), async (req, res) => {
  const amount = Number(req.body.amount);
  const remark = req.body.remark;
  if (!amount || !isFinite(amount)) return res.fail('amount must be a non-zero number');

  const [[merchant]] = await db.execute(
    'SELECT id, currency FROM gateway_merchants WHERE id=? LIMIT 1', [req.params.id]
  );
  if (!merchant) return res.fail('Merchant not found', 404);
  const currency = merchant.currency || 'PHP';

  const conn = await db.getConnection();
  try {
    await conn.beginTransaction();
    const [[bal]] = await conn.execute(
      'SELECT available_balance FROM gateway_merchant_balances WHERE merchant_id=? AND currency=? FOR UPDATE',
      [req.params.id, currency]
    );
    const current = bal ? Number(bal.available_balance) : 0;
    if (current + amount < 0) {
      await conn.rollback();
      return res.fail(`Adjustment would make balance negative (available: ${current.toFixed(2)})`);
    }
    await ledger.manualAdjust(conn, {
      merchantId: Number(req.params.id), currency, amount,
      adminId: req.user?.id ?? null, remark: remark || null,
    });
    await conn.commit();
    res.ok({ adjusted: amount });
  } catch (err) {
    await conn.rollback();
    res.fail(err.message, 500);
  } finally {
    conn.release();
  }
});

module.exports = router;
