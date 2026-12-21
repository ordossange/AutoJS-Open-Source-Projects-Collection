'use strict';

const db = require('./db');

/**
 * Protocol & security feature flags.
 * Reads from system_settings table first, falls back to environment variables.
 * All protocol features default to OFF (safe).
 */

const _cache = {};
const CACHE_TTL = 10_000;

async function getSetting(key) {
  const now = Date.now();
  if (_cache[key] && now - _cache[key].at < CACHE_TTL) return _cache[key].val;
  try {
    const [[row]] = await db.execute(
      `SELECT setting_value FROM system_settings WHERE setting_key = ? AND is_enabled = 1 LIMIT 1`,
      [key]
    );
    const val = row?.setting_value ?? null;
    _cache[key] = { val, at: now };
    return val;
  } catch {
    return null;
  }
}

function boolVal(dbVal, envKey, defaultVal) {
  if (dbVal !== null && dbVal !== undefined) return dbVal === 'true';
  const env = process.env[envKey];
  if (env !== undefined) return env === 'true';
  return defaultVal;
}

module.exports = {
  async isProtocolModeEnabled() {
    const v = await getSetting('PROTOCOL_MODE_ENABLED');
    return boolVal(v, 'PROTOCOL_MODE_ENABLED', false);
  },

  async isProtocolWorkerEnabled() {
    const v = await getSetting('PROTOCOL_WORKER_ENABLED');
    return boolVal(v, 'PROTOCOL_WORKER_ENABLED', false);
  },

  async isProtocolDryRun() {
    const v = await getSetting('PROTOCOL_DRY_RUN');
    if (v !== null && v !== undefined) return v !== 'false';
    const env = process.env.PROTOCOL_DRY_RUN;
    if (env !== undefined) return env !== 'false';
    return true;
  },

  // Sync getters kept for hot-path compatibility (env-only)
  get PROTOCOL_MODE_ENABLED()    { return process.env.PROTOCOL_MODE_ENABLED    === 'true'; },
  get PROTOCOL_WORKER_ENABLED()  { return process.env.PROTOCOL_WORKER_ENABLED  === 'true'; },
  get PROTOCOL_DRY_RUN()         { return process.env.PROTOCOL_DRY_RUN         !== 'false'; },
  get PROTOCOL_ALLOWED_ACCOUNTS() {
    const raw = process.env.PROTOCOL_ALLOWED_ACCOUNTS || '';
    return raw.split(',').map(s => s.trim()).filter(Boolean);
  },
};
