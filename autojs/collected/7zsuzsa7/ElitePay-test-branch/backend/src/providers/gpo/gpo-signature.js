'use strict';

/**
 * GPO App API-Signature implementation.
 *
 * Reverse-engineered from GCash Pera Outlet Plus APK (v1.0.2, com.vj.gcashperaoutlet).
 * All parameters verified via Frida runtime capture on 2026-05-23.
 *
 * Algorithm (from ddfj88 interceptor + k23Ey9 crypto class):
 *   1. input   = `${url}:${auth || PLACEHOLDER}:${body || PLACEHOLDER}`
 *   2. hash    = SHA-1(input, UTF-8) → lowercase hex (40 chars)
 *   3. deseKey = modulus_decimal[0:12] + hash[0:12]   (24 UTF-8 bytes)
 *   4. cipher  = DES-EDE3-ECB(hash_as_utf8_bytes, deseKey)  [NoPadding, 40→40 bytes]
 *   5. sig     = Base64(Base64(cipher))   ← Android NO_WRAP double-encode
 *
 * Verified against live capture:
 *   URL  = https://mobapigw.ecpayretailstores.com/vj-member/rfd/init/detection
 *   Body = {"mobileNo":"09618025801"}
 *   Sig  = WFN5K1VFaG1udWt6a0M2ZHNITytGTWUzb0VJK3hqM3oyV2prVmx3SENYNURDOUR3UkE5bVZ3PT0=  ✓
 */

const crypto = require('crypto');

// First 12 decimal digits of the APK signing cert RSA public key modulus.
const MODULUS_PREFIX = '561562006308';

// Placeholder used when auth header or body is absent.
// Verified: sUXay4("xfi") => "{}"
const PLACEHOLDER = '{}';

/**
 * Compute API-Signature for a GPO request.
 *
 * @param {string} url         Full request URL
 * @param {string|null} auth   Value of the "authorization" header (JWT Bearer string)
 * @param {string|null} body   Request body as string (JSON)
 * @returns {string}           API-Signature header value
 */
function computeSignature(url, auth, body) {
  const effAuth = (auth && auth.trim() !== '') ? auth : PLACEHOLDER;
  const effBody = (body && body.trim() !== '') ? body : PLACEHOLDER;

  const input = `${url}:${effAuth}:${effBody}`;

  // SHA-1 hash → lowercase hex (40 chars)
  const hash = crypto.createHash('sha1').update(input, 'utf8').digest('hex');

  // 24-byte DES-EDE3 key: modulus prefix + first 12 chars of hash
  const keyStr = MODULUS_PREFIX + hash.slice(0, 12);
  const keyBuf = Buffer.from(keyStr, 'utf8'); // 24 bytes

  // DES-EDE3-ECB, no padding — hash is 40 bytes (5 × 8-byte DES blocks)
  const cipher = crypto.createCipheriv('des-ede3', keyBuf, null);
  cipher.setAutoPadding(false);
  const encrypted = Buffer.concat([
    cipher.update(Buffer.from(hash, 'utf8')),
    cipher.final(),
  ]);

  // Double Base64 NO_WRAP
  const b64Once = encrypted.toString('base64');
  const b64Twice = Buffer.from(b64Once, 'ascii').toString('base64');

  return b64Twice;
}

module.exports = { computeSignature, PLACEHOLDER, MODULUS_PREFIX };
