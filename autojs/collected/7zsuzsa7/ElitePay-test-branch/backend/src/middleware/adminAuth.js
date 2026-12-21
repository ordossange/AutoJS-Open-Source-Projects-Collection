const jwt = require('jsonwebtoken');
const db = require('../config/db');

const ADMIN_SECRET = () => process.env.JWT_SECRET_ADMIN || process.env.JWT_SECRET;

function isBlacklisted(ip) {
  const list = (process.env.ADMIN_IP_BLACKLIST || '').split(',').map(s => s.trim()).filter(Boolean);
  return list.length > 0 && list.includes(ip);
}

module.exports = async function adminAuth(req, res, next) {
  // 幂等短路:/api/admin 入口的 permissionGate 已经跑过一次 adminAuth(JWT 校验 + 会话查询 + last_seen_at 写入),
  // 各路由自己的 router.use(adminAuth) 再跑一遍等于把这部分负载翻倍(后台页面是轮询的)。
  if (req.admin) return next();
  const ip = (req.headers['x-forwarded-for'] || req.ip || '').split(',')[0].trim();
  if (isBlacklisted(ip)) return res.fail('Access denied', 403);

  const token = (req.headers.authorization || '').replace(/^Bearer\s+/i, '');
  if (!token) return res.fail('Unauthorized', 401);

  let payload;
  try {
    payload = jwt.verify(token, ADMIN_SECRET());
    if (payload.type !== 'admin') return res.fail('Forbidden', 403);
  } catch {
    return res.fail('Unauthorized', 401);
  }

  // If the token carries a session ID, verify it hasn't been revoked
  if (payload.sid) {
    try {
      const [[session]] = await db.query(
        'SELECT id FROM gateway_admin_sessions WHERE id=? AND revoked=0 AND expires_at > NOW() LIMIT 1',
        [payload.sid]
      );
      if (!session) return res.fail('Session expired or revoked', 401);

      // Update last_seen_at (fire-and-forget)
      db.query('UPDATE gateway_admin_sessions SET last_seen_at=NOW() WHERE id=?', [payload.sid]).catch(() => {});
    } catch {
      return res.fail('Unauthorized', 401);
    }
  }

  req.admin = payload;
  next();
};

module.exports.isBlacklisted = isBlacklisted;
