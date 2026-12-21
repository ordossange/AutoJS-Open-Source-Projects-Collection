'use strict';

const router = require('express').Router();
const bcrypt = require('bcryptjs');
const jwt = require('jsonwebtoken');
const rateLimit = require('express-rate-limit');
const { generateSecret, verify: verifyTotp, generateURI } = require('otplib');
const QRCode = require('qrcode');
const db = require('../../config/db');
const merchantAuth = require('../../middleware/merchantAuth');
const { validateNotifyUrl } = require('../../utils/urlSafety');
const { checkBruteForce } = require('../../utils/loginMonitor');

const APP_NAME = process.env.OTP_APP_NAME || 'Elitepay';
const MERCHANT_SECRET = () => process.env.JWT_SECRET_MERCHANT || process.env.JWT_SECRET;

const loginLimiter = rateLimit({
  windowMs: 15 * 60 * 1000,
  max: 10,
  standardHeaders: true,
  legacyHeaders: false,
  message: { ok: false, message: 'Too many login attempts, please try again in 15 minutes' },
});

async function checkTotp(token, secret) {
  const result = await verifyTotp({ token, secret });
  return result?.valid === true;
}

// ── Login ─────────────────────────────────────────────────────────────────────
router.post('/login', loginLimiter, async (req, res) => {
  const { username, password, pre_token, totp_code } = req.body;
  const ip = req.headers['x-forwarded-for'] || req.ip;
  const ua = req.headers['user-agent'] || '';

  // ── 2FA verification step (pre_token + totp_code) ──────────────────────────
  if (pre_token) {
    let decoded;
    try {
      decoded = jwt.verify(pre_token, MERCHANT_SECRET());
      if (decoded.scope !== '2fa_verify') throw new Error('Invalid scope');
    } catch {
      return res.fail('Invalid or expired session, please login again', 401);
    }
    if (!totp_code) return res.fail('totp_code is required', 400);

    try {
      const [[user]] = await db.execute(
        `SELECT u.*, m.status AS merchant_status, m.merchant_name
         FROM gateway_merchant_users u
         JOIN gateway_merchants m ON m.id = u.merchant_id
         WHERE u.id = ? LIMIT 1`,
        [decoded.id]
      );
      if (!user || user.status !== 'active' || user.merchant_status !== 'active') {
        return res.fail('Account unavailable', 401);
      }
      if (!await checkTotp(totp_code, user.totp_secret)) {
        return res.fail('Invalid 2FA code', 401);
      }
      const token = jwt.sign(
        { type: 'merchant', id: user.id, merchantId: user.merchant_id, username: user.username, role: user.role },
        MERCHANT_SECRET(),
        { expiresIn: process.env.JWT_EXPIRES_IN || '12h' }
      );
      return res.ok({ token, user: { id: user.id, username: user.username, role: user.role, merchantId: user.merchant_id, merchantName: user.merchant_name } });
    } catch (e) {
      return res.fail(e.message, 500);
    }
  }

  // ── Normal credential login ────────────────────────────────────────────────
  if (!username || !password) return res.fail('Username and password required');

  try {
    const [rows] = await db.query(
      `SELECT u.*, m.status AS merchant_status, m.merchant_name, m.currency AS merchant_currency,
              m.login_ip_restriction, m.login_ip_whitelist
       FROM gateway_merchant_users u
       JOIN gateway_merchants m ON m.id = u.merchant_id
       WHERE u.username = ? LIMIT 1`,
      [username]
    );
    const user = rows[0];
    const pwOk = user && await bcrypt.compare(password, user.password_hash);

    let failReason = null;
    let ipBlocked = false;
    if (pwOk && user.status === 'active' && user.merchant_status === 'active' && user.login_ip_restriction) {
      const allowedIps = (user.login_ip_whitelist || '').split(/[\s,]+/).map(s => s.trim()).filter(Boolean);
      const clientIp = (String(ip).split(',')[0] || '').trim();
      if (allowedIps.length && !allowedIps.includes(clientIp)) {
        ipBlocked = true;
        failReason = 'Login not allowed from this IP';
      }
    }

    const success = pwOk && user?.status === 'active' && user?.merchant_status === 'active' && !ipBlocked;
    if (!success && !failReason) {
      if (!user) failReason = 'User not found';
      else if (!pwOk) failReason = 'Wrong password';
      else if (user.status !== 'active') failReason = 'User account disabled';
      else failReason = 'Merchant account disabled';
    }

    await db.query(
      'INSERT INTO gateway_merchant_login_logs (merchant_user_id,merchant_id,username,ip,user_agent,success,fail_reason) VALUES (?,?,?,?,?,?,?)',
      [user?.id || null, user?.merchant_id || null, username, ip, ua, success ? 1 : 0, failReason]
    );

    if (!success) {
      checkBruteForce(db, { table: 'gateway_merchant_login_logs', ip, username, portalName: '商户后台' }).catch(() => {});
      return res.fail(failReason || 'Invalid credentials', 401);
    }

    await db.query('UPDATE gateway_merchant_users SET last_login_at=NOW() WHERE id=?', [user.id]);

    // ── Owner 2FA enforcement ──────────────────────────────────────────────
    if (user.role === 'owner') {
      if (!user.totp_secret) {
        // First login — must set up 2FA
        const setupToken = jwt.sign(
          { type: 'merchant', id: user.id, merchantId: user.merchant_id, scope: '2fa_setup' },
          MERCHANT_SECRET(),
          { expiresIn: '20m' }
        );
        return res.ok({ require_2fa_setup: true, setup_token: setupToken });
      }
      // 2FA already set up — require TOTP
      const preToken = jwt.sign(
        { type: 'merchant', id: user.id, merchantId: user.merchant_id, scope: '2fa_verify' },
        MERCHANT_SECRET(),
        { expiresIn: '5m' }
      );
      return res.ok({ require_totp: true, pre_token: preToken });
    }

    // Staff: no 2FA required
    const token = jwt.sign(
      { type: 'merchant', id: user.id, merchantId: user.merchant_id, username: user.username, role: user.role },
      MERCHANT_SECRET(),
      { expiresIn: process.env.JWT_EXPIRES_IN || '12h' }
    );
    res.ok({ token, user: { id: user.id, username: user.username, role: user.role, merchantId: user.merchant_id, merchantName: user.merchant_name } });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── 2FA Setup step 1: generate secret + QR code ───────────────────────────────
// Accepts setup_token (issued at login when owner has no 2FA)
router.post('/2fa/setup', async (req, res) => {
  const { setup_token } = req.body;
  if (!setup_token) return res.fail('setup_token required', 400);

  let decoded;
  try {
    decoded = jwt.verify(setup_token, MERCHANT_SECRET());
    if (decoded.scope !== '2fa_setup') throw new Error('Invalid scope');
  } catch {
    return res.fail('Invalid or expired setup token, please login again', 401);
  }

  try {
    const [[user]] = await db.execute(
      'SELECT username FROM gateway_merchant_users WHERE id=? LIMIT 1',
      [decoded.id]
    );
    if (!user) return res.fail('User not found', 404);

    const secret = generateSecret();
    const otpauth = generateURI({ label: user.username, issuer: APP_NAME, secret, type: 'totp' });
    const qrDataUrl = await QRCode.toDataURL(otpauth);

    // Issue a confirm_token that carries the secret (never writes to DB until confirmed)
    const confirmToken = jwt.sign(
      { type: 'merchant', id: decoded.id, merchantId: decoded.merchantId, scope: '2fa_setup', secret },
      MERCHANT_SECRET(),
      { expiresIn: '20m' }
    );

    res.ok({ qr_data_url: qrDataUrl, secret, confirm_token: confirmToken });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── 2FA Setup step 2: verify TOTP + save secret ───────────────────────────────
router.post('/2fa/confirm', async (req, res) => {
  const { confirm_token, totp_code } = req.body;
  if (!confirm_token || !totp_code) return res.fail('confirm_token and totp_code required', 400);

  let decoded;
  try {
    decoded = jwt.verify(confirm_token, MERCHANT_SECRET());
    if (decoded.scope !== '2fa_setup' || !decoded.secret) throw new Error('Invalid scope');
  } catch {
    return res.fail('Invalid or expired confirm token, please start setup again', 401);
  }

  if (!await checkTotp(totp_code, decoded.secret)) {
    return res.fail('Invalid 2FA code, please try again', 401);
  }

  try {
    await db.execute(
      'UPDATE gateway_merchant_users SET totp_secret=? WHERE id=?',
      [decoded.secret, decoded.id]
    );

    const [[user]] = await db.execute(
      `SELECT u.id, u.username, u.role, u.merchant_id, m.merchant_name
       FROM gateway_merchant_users u
       JOIN gateway_merchants m ON m.id = u.merchant_id
       WHERE u.id = ? LIMIT 1`,
      [decoded.id]
    );

    const token = jwt.sign(
      { type: 'merchant', id: user.id, merchantId: user.merchant_id, username: user.username, role: user.role },
      MERCHANT_SECRET(),
      { expiresIn: process.env.JWT_EXPIRES_IN || '12h' }
    );
    res.ok({ token, user: { id: user.id, username: user.username, role: user.role, merchantId: user.merchant_id, merchantName: user.merchant_name } });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── Profile & settings ────────────────────────────────────────────────────────
router.get('/me', merchantAuth, async (req, res) => {
  try {
    const [rows] = await db.query(
      `SELECT u.id, u.username, u.role, u.status, u.last_login_at,
              m.id AS merchant_id, m.merchant_code, m.merchant_name, m.status AS merchant_status,
              m.currency, m.api_key, m.api_secret, m.notify_url, m.ip_whitelist,
              COALESCE(b.available_balance, 0) AS available_balance,
              COALESCE(b.frozen_balance, 0) AS frozen_balance
       FROM gateway_merchant_users u
       JOIN gateway_merchants m ON m.id = u.merchant_id
       LEFT JOIN gateway_merchant_balances b ON b.merchant_id = m.id AND b.currency = m.currency
       WHERE u.id = ?`,
      [req.merchantUser.id]
    );
    if (!rows[0]) return res.fail('Not found', 404);
    res.ok(rows[0]);
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.patch('/settings', merchantAuth, async (req, res) => {
  const { notify_url, ip_whitelist } = req.body;
  if (notify_url) {
    const urlErr = validateNotifyUrl(notify_url);
    if (urlErr) return res.fail(urlErr, 400);
  }
  try {
    await db.query(
      'UPDATE gateway_merchants SET notify_url=?, ip_whitelist=?, updated_at=NOW() WHERE id=?',
      [notify_url || null, ip_whitelist || null, req.merchantUser.merchantId]
    );
    res.ok({ notify_url: notify_url || null, ip_whitelist: ip_whitelist || null });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.post('/logout', merchantAuth, (_req, res) => res.ok({ message: 'Logged out' }));

router.post('/change-password', merchantAuth, async (req, res) => {
  const { current_password, new_password } = req.body;
  if (!current_password || !new_password) return res.fail('current_password and new_password required');
  if (new_password.length < 8) return res.fail('New password must be at least 8 characters');

  try {
    const [rows] = await db.query(
      'SELECT password_hash FROM gateway_merchant_users WHERE id=?', [req.merchantUser.id]
    );
    if (!rows[0]) return res.fail('Not found', 404);
    if (!await bcrypt.compare(current_password, rows[0].password_hash)) {
      return res.fail('Current password is incorrect', 401);
    }
    const hash = await bcrypt.hash(new_password, 12);
    await db.query('UPDATE gateway_merchant_users SET password_hash=? WHERE id=?', [hash, req.merchantUser.id]);
    res.ok({ message: 'Password changed' });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

module.exports = router;
