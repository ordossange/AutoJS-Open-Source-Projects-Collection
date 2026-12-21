const jwt = require('jsonwebtoken');

const MERCHANT_SECRET = () => process.env.JWT_SECRET_MERCHANT || process.env.JWT_SECRET;

module.exports = function merchantAuth(req, res, next) {
  const token = (req.headers.authorization || '').replace(/^Bearer\s+/i, '');
  if (!token) return res.fail('Unauthorized', 401);
  try {
    const payload = jwt.verify(token, MERCHANT_SECRET());
    if (payload.type !== 'merchant') return res.fail('Forbidden', 403);
    req.merchantUser = payload;
    next();
  } catch {
    res.fail('Unauthorized', 401);
  }
};
