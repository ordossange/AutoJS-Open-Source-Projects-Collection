const router = require('express').Router();
const bcrypt = require('bcryptjs');
const jwt = require('jsonwebtoken');
const rateLimit = require('express-rate-limit');
const db = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');
const { isBlacklisted } = adminAuth;
const { verifySsoToken } = require('../../utils/gpoManagementSsoApi');
const { securityAlert } = require('../../utils/securityAlert');
const { checkBruteForce } = require('../../utils/loginMonitor');
const {
  ensureSeeded: ensurePermissionsSeeded,
  getUserPermissions,
  assignDefaultRole,
} = require('../../services/adminPermissions.service');

const ADMIN_SECRET = () => process.env.JWT_SECRET_ADMIN || process.env.JWT_SECRET;

// Roles allowed in this system — must match DB enum
const ALLOWED_ROLES = ['admin', 'operator'];

async function createSession(db, { adminUserId, username, ip, ua, expiresAt }) {
  const [ins] = await db.query(
    `INSERT INTO gateway_admin_sessions (admin_user_id, username, ip, user_agent, expires_at)
     VALUES (?, ?, ?, ?, ?)`,
    [adminUserId, username, ip, ua, expiresAt]
  );
  return ins.insertId;
}

const loginLimiter = rateLimit({
  windowMs: 15 * 60 * 1000,
  max: 10,
  standardHeaders: true,
  legacyHeaders: false,
  message: { ok: false, message: 'Too many login attempts, please try again in 15 minutes' },
});

// ── 登录方式配置(公开,登录页据此决定显示密码表单还是只留 SSO)────────────────
// ADMIN_PASSWORD_LOGIN=0 → 关闭账号密码登录,只允许 SSO(GPO Management);默认 1(兼容旧部署)。
// SSO_ENTRY_URL → 登录页"通过 GPO Management 登录"按钮的跳转地址(可选)。
const passwordLoginEnabled = () => String(process.env.ADMIN_PASSWORD_LOGIN ?? '1') !== '0';
router.get('/config', (req, res) => {
  res.ok({ password_login: passwordLoginEnabled(), sso_entry_url: process.env.SSO_ENTRY_URL || '' });
});

// ── Local login ───────────────────────────────────────────────────────────────
router.post('/login', loginLimiter, async (req, res) => {
  const { username, password } = req.body;
  const ip = (req.headers['x-forwarded-for'] || req.ip || '').split(',')[0].trim();
  const ua = req.headers['user-agent'] || '';

  if (!passwordLoginEnabled()) {
    await db.query(
      'INSERT INTO gateway_admin_login_logs (admin_user_id,username,ip,user_agent,success,fail_reason) VALUES (?,?,?,?,?,?)',
      [null, username || '', ip, ua, 0, 'password_login_disabled']
    ).catch(() => {});
    return res.fail('账号密码登录已关闭,请通过 GPO Management(SSO)登录', 403);
  }

  if (isBlacklisted(ip)) return res.status(403).json({ ok: false, message: 'Access denied' });
  if (!username || !password) return res.fail('Username and password required');

  try {
    const [rows] = await db.query(
      'SELECT * FROM gateway_admin_users WHERE username = ? LIMIT 1', [username]
    );
    const user = rows[0];
    const pwOk = user && await bcrypt.compare(password, user.password_hash);
    const success = pwOk && user.status === 'active';

    let failReason = null;
    if (!success) {
      if (!user) failReason = 'User not found';
      else if (!pwOk) failReason = 'Wrong password';
      else failReason = 'Account disabled';
    }

    await db.query(
      'INSERT INTO gateway_admin_login_logs (admin_user_id,username,ip,user_agent,success,fail_reason) VALUES (?,?,?,?,?,?)',
      [user?.id || null, username, ip, ua, success ? 1 : 0, failReason]
    );

    if (!success) {
      checkBruteForce(db, { table: 'gateway_admin_login_logs', ip, username, portalName: '管理后台' }).catch(() => {});
      return res.fail(failReason || 'Invalid credentials', 401);
    }

    await db.query('UPDATE gateway_admin_users SET last_login_at=NOW(), last_login_ip=? WHERE id=?', [ip, user.id]);
    await ensurePermissionsSeeded(db).catch(() => {});
    await assignDefaultRole(db, user.id, user.role).catch(() => {});
    const permissions = await getUserPermissions(db, user.id, user.role).catch(() => []);

    const expiresIn = process.env.JWT_EXPIRES_IN || '12h';
    const expiresAt = new Date(Date.now() + parseExpiry(expiresIn));
    const sid = await createSession(db, { adminUserId: user.id, username: user.username, ip, ua, expiresAt }).catch(() => null);

    const token = jwt.sign(
      { type: 'admin', id: user.id, username: user.username, role: user.role, ...(sid ? { sid } : {}) },
      ADMIN_SECRET(),
      { expiresIn }
    );
    res.ok({ token, user: { id: user.id, username: user.username, role: user.role, permissions } });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── SSO login ─────────────────────────────────────────────────────────────────
router.post('/sso-login', loginLimiter, async (req, res) => {
  const { token: ssoToken } = req.body;
  const ip = (req.headers['x-forwarded-for'] || req.ip || '').split(',')[0].trim();
  const ua = req.headers['user-agent'] || '';

  if (!ssoToken) return res.fail('token required', 400);

  let gpoUser;
  try {
    gpoUser = await verifySsoToken(ssoToken);
  } catch (e) {
    await db.query(
      'INSERT INTO gateway_admin_login_logs (admin_user_id,username,ip,user_agent,success,fail_reason) VALUES (?,?,?,?,?,?)',
      [null, '(sso)', ip, ua, 0, 'sso_verify_failed']
    ).catch(() => {});
    checkBruteForce(db, { table: 'gateway_admin_login_logs', ip, username: '(sso)', portalName: '管理后台 SSO' }).catch(() => {});
    return res.fail(e.message, 401);
  }

  const { gpo_user_id, username, display_name, role: ssoRole, status } = gpoUser;
  if (!gpo_user_id || !username) {
    await db.query(
      'INSERT INTO gateway_admin_login_logs (admin_user_id,username,ip,user_agent,success,fail_reason) VALUES (?,?,?,?,?,?)',
      [null, username || '(sso)', ip, ua, 0, 'sso_invalid_user']
    ).catch(() => {});
    return res.fail('GPO Management login required', 401);
  }

  if (status !== 'active') {
    await db.query(
      'INSERT INTO gateway_admin_login_logs (admin_user_id,username,ip,user_agent,success,fail_reason) VALUES (?,?,?,?,?,?)',
      [null, username || '(sso)', ip, ua, 0, 'sso_user_disabled']
    ).catch(() => {});
    return res.fail('Account disabled', 403);
  }

  // Cap role to allowed values — never trust arbitrary role strings from SSO
  const safeRole = ALLOWED_ROLES.includes(ssoRole) ? ssoRole : 'operator';

  try {
    const [rows] = await db.query(
      'SELECT * FROM gateway_admin_users WHERE gpo_user_id = ? LIMIT 1', [gpo_user_id]
    );
    let user = rows[0];
    let isNew = false;

    if (!user) {
      isNew = true;
      const [ins] = await db.query(
        `INSERT INTO gateway_admin_users (gpo_user_id, username, display_name, role, status, created_at, updated_at)
         VALUES (?, ?, ?, ?, 'active', NOW(), NOW())`,
        [gpo_user_id, username, display_name || null, safeRole]
      );
      const [newRows] = await db.query('SELECT * FROM gateway_admin_users WHERE id = ?', [ins.insertId]);
      user = newRows[0];
      await ensurePermissionsSeeded(db).catch(() => {});
      await assignDefaultRole(db, user.id, safeRole).catch(() => {});
    } else {
      await db.query(
        `UPDATE gateway_admin_users
         SET username=?, display_name=?, role=?, status=?, last_login_at=NOW(), last_login_ip=?, updated_at=NOW()
         WHERE id=?`,
        [username, display_name || null, safeRole, status, ip, user.id]
      );
      user = { ...user, username, display_name, role: safeRole, status };
      await ensurePermissionsSeeded(db).catch(() => {});
      await assignDefaultRole(db, user.id, safeRole).catch(() => {});
    }

    await db.query(
      'INSERT INTO gateway_admin_login_logs (admin_user_id,username,ip,user_agent,success,fail_reason) VALUES (?,?,?,?,?,?)',
      [user.id, user.username, ip, ua, 1, null]
    ).catch(() => {});

    if (isNew) {
      securityAlert(
        `新管理员账号已创建（SSO）\n用户：<code>${username}</code>\n角色：${safeRole}\nGPO ID：${gpo_user_id}\nIP：${ip}`
      ).catch(() => {});
    }

    const expiresIn = process.env.JWT_EXPIRES_IN || '12h';
    const expiresAt = new Date(Date.now() + parseExpiry(expiresIn));
    const sid = await createSession(db, { adminUserId: user.id, username: user.username, ip, ua, expiresAt }).catch(() => null);

    const token = jwt.sign(
      { type: 'admin', id: user.id, gpo_user_id, username: user.username, role: user.role, ...(sid ? { sid } : {}) },
      ADMIN_SECRET(),
      { expiresIn }
    );
    const permissions = await getUserPermissions(db, user.id, user.role).catch(() => []);

    res.ok({
      token,
      user: {
        id: user.id,
        gpo_user_id,
        username: user.username,
        display_name: user.display_name || display_name || null,
        role: user.role,
        permissions,
      },
    });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.get('/me', adminAuth, async (req, res) => {
  try {
    const [rows] = await db.query(
      'SELECT id,gpo_user_id,username,display_name,role,status,last_login_at,created_at FROM gateway_admin_users WHERE id=?',
      [req.admin.id]
    );
    if (!rows[0]) return res.fail('Not found', 404);
    const permissions = await getUserPermissions(db, rows[0].id, rows[0].role).catch(() => []);
    res.ok({ ...rows[0], permissions });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.post('/logout', adminAuth, async (req, res) => {
  if (req.admin?.sid) {
    await db.query('UPDATE gateway_admin_sessions SET revoked=1 WHERE id=?', [req.admin.sid]).catch(() => {});
  }
  res.ok({ message: 'Logged out' });
});

router.post('/bind-push-token', adminAuth, async (req, res) => {
  const adminId = req.admin?.id;
  const { deviceToken } = req.body;
  if (!adminId || !deviceToken) return res.fail('Missing deviceToken');
  try {
    // 自动兼容升级：如果 gateway_admin_users 表没有 push_token，自动创建该列
    await db.query("ALTER TABLE gateway_admin_users ADD COLUMN push_token varchar(255) DEFAULT NULL").catch(() => {});
    
    await db.query('UPDATE gateway_admin_users SET push_token = ? WHERE id = ?', [deviceToken, adminId]);
    res.ok({ success: true, message: 'Push token bound' });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── Session management ────────────────────────────────────────────────────────
router.get('/sessions', adminAuth, async (req, res) => {
  try {
    const [rows] = await db.query(
      `SELECT id, admin_user_id, username, ip, user_agent, created_at, last_seen_at, expires_at
       FROM gateway_admin_sessions
       WHERE revoked=0 AND expires_at > NOW()
       ORDER BY last_seen_at DESC`
    );
    res.ok(rows);
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.delete('/sessions/:id', adminAuth, async (req, res) => {
  try {
    await db.query('UPDATE gateway_admin_sessions SET revoked=1 WHERE id=?', [req.params.id]);
    res.ok({ message: 'Session revoked' });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// Revoke ALL other sessions (current user keeps theirs)
router.post('/sessions/revoke-all', adminAuth, async (req, res) => {
  try {
    const currentSid = req.admin?.sid || 0;
    await db.query(
      'UPDATE gateway_admin_sessions SET revoked=1 WHERE id != ? AND revoked=0',
      [currentSid]
    );
    res.ok({ message: 'All other sessions revoked' });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

module.exports = router;

// ── helpers ───────────────────────────────────────────────────────────────────
function parseExpiry(str) {
  const m = String(str).match(/^(\d+)(s|m|h|d)?$/i);
  if (!m) return 12 * 3600 * 1000;
  const n = Number(m[1]);
  switch ((m[2] || 'h').toLowerCase()) {
    case 's': return n * 1000;
    case 'm': return n * 60 * 1000;
    case 'd': return n * 86400 * 1000;
    default:  return n * 3600 * 1000;
  }
}
