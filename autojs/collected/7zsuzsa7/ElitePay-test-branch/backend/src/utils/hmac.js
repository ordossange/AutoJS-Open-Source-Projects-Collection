const crypto = require('crypto');

/**
 * Build the canonical sign string from a params object.
 * Rules: exclude 'sign', exclude empty/null values, sort keys ascending, join as key=value&key=value
 */
function buildSignString(params) {
  return Object.keys(params)
    .filter(k => k !== 'sign' && params[k] !== '' && params[k] != null)
    .sort()
    .map(k => `${k}=${params[k]}`)
    .join('&');
}

function hmacSha256(secret, str) {
  return crypto.createHmac('sha256', secret).update(str).digest('hex');
}

function verifySign(params, apiSecret) {
  const { sign } = params;
  if (!sign) return false;
  const expected = hmacSha256(apiSecret, buildSignString(params));
  // Use timing-safe comparison to prevent timing oracle attacks
  try {
    return crypto.timingSafeEqual(Buffer.from(expected, 'hex'), Buffer.from(sign, 'hex'));
  } catch {
    return false; // sign was not valid hex (wrong length etc.)
  }
}

function makeSign(params, apiSecret) {
  return hmacSha256(apiSecret, buildSignString(params));
}

/**
 * Validate that a Unix timestamp (seconds) is within an acceptable window.
 * Returns null if valid, or an error string if invalid.
 * @param {number|string} ts   Unix timestamp in seconds
 * @param {number} windowSec   Max age / future drift in seconds (default 300 = 5 min)
 */
function checkTimestamp(ts, windowSec = 300) {
  const t = Number(ts);
  if (!Number.isFinite(t) || t <= 0) return 'timestamp is missing or invalid';
  const now = Math.floor(Date.now() / 1000);
  const diff = now - t;
  if (diff > windowSec) return `Request timestamp expired (${diff}s ago, max ${windowSec}s)`;
  if (diff < -60) return `Request timestamp is in the future (${-diff}s ahead)`;
  return null;
}

/**
 * Check that a nonce has not been used before, then mark it as used.
 * @param {object} pool  mysql2 pool (supports execute)
 * @param {string} nonce  must be 8-64 printable chars
 * @param {number} windowSec  how long to remember the nonce (default 600 = 10 min)
 * @returns {Promise<string|null>} null = OK, string = error message
 */
async function checkAndInsertNonce(pool, nonce, merchantId = 0, windowSec = 600) {
  if (!nonce || typeof nonce !== 'string' || nonce.length < 8 || nonce.length > 64) {
    return 'nonce is required (8-64 chars)';
  }
  const mid = Number(merchantId) || 0;
  // Expire stale nonces opportunistically (low cost; avoids unbounded table growth)
  pool.execute('DELETE FROM gateway_api_nonces WHERE expire_at < NOW()').catch(() => {});
  const expireAt = new Date(Date.now() + windowSec * 1000);
  try {
    await pool.execute(
      'INSERT INTO gateway_api_nonces (merchant_id, nonce, expire_at) VALUES (?, ?, ?)',
      [mid, nonce, expireAt]
    );
    return null;
  } catch (e) {
    if (e.code === 'ER_DUP_ENTRY') return 'Duplicate nonce — possible replay attack';
    throw e;
  }
}

module.exports = { buildSignString, hmacSha256, verifySign, makeSign, checkTimestamp, checkAndInsertNonce };
