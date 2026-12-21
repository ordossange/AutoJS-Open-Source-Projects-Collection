function jsonResponse(req, res, next) {
  res.ok   = (data = null, message = 'ok') => res.json({ ok: true, message, data });
  res.fail = (message = 'error', status = 400, data = null) => res.status(status).json({ ok: false, message, data });
  next();
}

function notFound(req, res) {
  res.status(404).json({ ok: false, message: `Cannot ${req.method} ${req.path}` });
}

function errorHandler(err, req, res, next) {
  // 库不可用不是"内部错误":它是暂时的、可重试的,而且调用方需要能区分这两者。
  // 统一翻译成 503 + db_unavailable,避免把裸的 mysql 错误栈丢给商户。
  let dbUnavailable = false;
  try { dbUnavailable = require('../config/db').isDbUnavailable(err); } catch (_) {}
  if (dbUnavailable && !res.headersSent) {
    console.error(`[error] ${req.method} ${req.originalUrl} → 503 database unavailable:`, err.code || err.message);
    return res.status(503).json({ ok: false, code: 'db_unavailable', message: 'Service temporarily unavailable, please retry' });
  }

  const status = err.status || err.statusCode || 500;
  console.error(`[error] ${req.method} ${req.originalUrl} → ${status}:`, err.message);
  if (status >= 500) console.error(err.stack);

  // Guard: if headers already sent, delegate to Express default
  if (res.headersSent) return next(err);

  // Always return JSON — never let Express emit HTML error pages
  res.status(status).json({ ok: false, message: err.message || 'Internal server error' });
}

module.exports = { jsonResponse, notFound, errorHandler };
