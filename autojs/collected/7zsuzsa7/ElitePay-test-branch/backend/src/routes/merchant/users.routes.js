const router = require('express').Router();
const bcrypt = require('bcryptjs');
const db = require('../../config/db');
const merchantAuth = require('../../middleware/merchantAuth');

router.use(merchantAuth);

function requireOwner(req, res) {
  if (req.merchantUser.role !== 'owner') {
    res.fail('Forbidden', 403);
    return false;
  }
  return true;
}

function normalizeRole(role) {
  if (role == null || role === '') return 'staff';
  return ['owner', 'staff'].includes(role) ? role : null;
}

function normalizeStatus(status) {
  if (status == null || status === '') return 'active';
  return ['active', 'disabled'].includes(status) ? status : null;
}

router.get('/', async (req, res) => {
  if (!requireOwner(req, res)) return;
  try {
    const [rows] = await db.query(
      `SELECT id, username, role, status, last_login_at, created_at, updated_at,
              (totp_secret IS NOT NULL AND totp_secret != '') AS has_2fa
       FROM gateway_merchant_users
       WHERE merchant_id=?
       ORDER BY id DESC`,
      [req.merchantUser.merchantId]
    );
    res.ok({ list: rows });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.post('/', async (req, res) => {
  if (!requireOwner(req, res)) return;
  const { username, password, role, status } = req.body;
  if (!username || !password) return res.fail('username and password required');
  if (password.length < 8) return res.fail('Password must be at least 8 characters');

  const normalizedRole = normalizeRole(role);
  if (!normalizedRole) return res.fail('Invalid role');
  const normalizedStatus = normalizeStatus(status);
  if (!normalizedStatus) return res.fail('Invalid status');

  try {
    const hash = await bcrypt.hash(password, 12);
    const [result] = await db.query(
      `INSERT INTO gateway_merchant_users (merchant_id, username, password_hash, role, status)
       VALUES (?, ?, ?, ?, ?)`,
      [req.merchantUser.merchantId, username, hash, normalizedRole, normalizedStatus]
    );
    res.ok({ id: result.insertId, username, role: normalizedRole, status: normalizedStatus }, 'created');
  } catch (e) {
    if (e.code === 'ER_DUP_ENTRY') return res.fail('Username already exists');
    res.fail(e.message, 500);
  }
});

router.patch('/:id', async (req, res) => {
  if (!requireOwner(req, res)) return;
  const { username, role, status } = req.body;
  if (username != null && username === '') return res.fail('username required');
  const normalizedRole = role == null || role === '' ? null : normalizeRole(role);
  if (role != null && !normalizedRole) return res.fail('Invalid role');
  const normalizedStatus = status == null || status === '' ? null : normalizeStatus(status);
  if (status != null && !normalizedStatus) return res.fail('Invalid status');
  try {
    const [rows] = await db.query(
      'SELECT id, username, role, status FROM gateway_merchant_users WHERE id=? AND merchant_id=?',
      [req.params.id, req.merchantUser.merchantId]
    );
    if (!rows[0]) return res.fail('Not found', 404);
    const isSelf = Number(rows[0].id) === Number(req.merchantUser.id);
    if (isSelf) {
      if (normalizedStatus && normalizedStatus !== 'active') return res.fail('Cannot disable your own account');
      if (normalizedRole && normalizedRole !== 'owner') return res.fail('Cannot change your own role');
    }
    const [result] = await db.query(
      `UPDATE gateway_merchant_users
       SET username=COALESCE(?, username),
           role=COALESCE(?, role),
           status=COALESCE(?, status),
           updated_at=NOW()
       WHERE id=? AND merchant_id=?`,
      [username || null, normalizedRole, normalizedStatus, req.params.id, req.merchantUser.merchantId]
    );
    if (!result.affectedRows) return res.fail('Not found', 404);
    res.ok({ message: 'updated' });
  } catch (e) {
    if (e.code === 'ER_DUP_ENTRY') return res.fail('Username already exists');
    res.fail(e.message, 500);
  }
});

router.patch('/:id/status', async (req, res) => {
  if (!requireOwner(req, res)) return;
  const { status } = req.body;
  const normalizedStatus = normalizeStatus(status);
  if (!normalizedStatus) return res.fail('Invalid status');
  try {
    const [rows] = await db.query(
      'SELECT id FROM gateway_merchant_users WHERE id=? AND merchant_id=?',
      [req.params.id, req.merchantUser.merchantId]
    );
    if (!rows[0]) return res.fail('Not found', 404);
    if (Number(rows[0].id) === Number(req.merchantUser.id) && normalizedStatus !== 'active') {
      return res.fail('Cannot disable your own account');
    }
    const [result] = await db.query(
      'UPDATE gateway_merchant_users SET status=?, updated_at=NOW() WHERE id=? AND merchant_id=?',
      [normalizedStatus, req.params.id, req.merchantUser.merchantId]
    );
    if (!result.affectedRows) return res.fail('Not found', 404);
    res.ok({ status: normalizedStatus }, 'updated');
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.post('/:id/reset-password', async (req, res) => {
  if (!requireOwner(req, res)) return;
  const { new_password } = req.body;
  if (!new_password || new_password.length < 8) return res.fail('new_password must be at least 8 characters');
  try {
    const [rows] = await db.query(
      'SELECT id FROM gateway_merchant_users WHERE id=? AND merchant_id=?',
      [req.params.id, req.merchantUser.merchantId]
    );
    if (!rows[0]) return res.fail('Not found', 404);
    const hash = await bcrypt.hash(new_password, 12);
    const [result] = await db.query(
      'UPDATE gateway_merchant_users SET password_hash=?, updated_at=NOW() WHERE id=? AND merchant_id=?',
      [hash, req.params.id, req.merchantUser.merchantId]
    );
    if (!result.affectedRows) return res.fail('Not found', 404);
    res.ok({ message: 'Password reset' });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

module.exports = router;
