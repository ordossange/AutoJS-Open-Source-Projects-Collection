const userRequests = new Map();
const LIMIT = 30;
const WINDOW = 60 * 1000;

const rateLimitMiddleware = (ctx, next) => {
  if (!ctx.from) return next();
  const userId = ctx.from.id;
  const now = Date.now();
  const record = userRequests.get(userId) || { count: 0, resetAt: now + WINDOW };
  if (now > record.resetAt) {
    record.count = 0;
    record.resetAt = now + WINDOW;
  }
  record.count++;
  userRequests.set(userId, record);
  if (record.count > LIMIT) {
    return ctx.reply('⚠️ _Juda ko\'p so\'rov. Iltimos, biroz kuting._', { parse_mode: 'Markdown' });
  }
  return next();
};

module.exports = rateLimitMiddleware;
