'use strict';

const db = require('../config/db');

// Cache the site_enabled flag; refresh from DB at most every 5 seconds
let cache = { enabled: true, fetchedAt: 0 };
const TTL_MS = 5000;

async function isSiteEnabled() {
  const now = Date.now();
  if (now - cache.fetchedAt < TTL_MS) return cache.enabled;

  try {
    const [[row]] = await db.query(
      "SELECT setting_value FROM system_settings WHERE setting_key='site_enabled' LIMIT 1"
    );
    cache = { enabled: !row || row.setting_value !== '0', fetchedAt: now };
  } catch {
    // DB error → fail open (keep serving)
  }
  return cache.enabled;
}

// Call this after toggling the setting to make the change take effect immediately
function invalidateCache() {
  cache.fetchedAt = 0;
}

module.exports = async function siteGuard(req, res, next) {
  if (await isSiteEnabled()) return next();
  res.status(503).json({ ok: false, message: '系统维护中，请稍后再试' });
};

module.exports.invalidateCache = invalidateCache;
