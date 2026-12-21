'use strict';

/**
 * Credential Vault
 *
 * Encrypts/decrypts provider credentials using AES-256-GCM.
 * Key sourced from CREDENTIAL_VAULT_KEY env var (32 bytes hex = 64 hex chars).
 * Falls back to a deterministic dev-only key if not set (NOT for production).
 *
 * Never log or expose plaintext credentials. Never store key in DB.
 */

const crypto = require('crypto');

const ALGO = 'aes-256-gcm';
const IV_LEN = 12;   // GCM recommended IV length
const TAG_LEN = 16;

function getKey() {
  const hex = process.env.CREDENTIAL_VAULT_KEY;
  if (hex && hex.length === 64) {
    return Buffer.from(hex, 'hex');
  }
  // Dev fallback — warn loudly
  if (process.env.NODE_ENV === 'production') {
    throw new Error('CREDENTIAL_VAULT_KEY must be set in production (64 hex chars = 32 bytes)');
  }
  // Deterministic dev key — never used for real credentials
  return crypto.scryptSync('dev-only-not-for-prod', 'gpo-gateway-salt', 32);
}

/**
 * Encrypt a credentials object.
 * @param {object} plainObj - the credentials JSON to encrypt
 * @returns {{ enc: string, iv: string, tag: string }}
 */
function encrypt(plainObj) {
  const key  = getKey();
  const iv   = crypto.randomBytes(IV_LEN);
  const cipher = crypto.createCipheriv(ALGO, key, iv, { authTagLength: TAG_LEN });
  const plain = JSON.stringify(plainObj);
  const enc = Buffer.concat([cipher.update(plain, 'utf8'), cipher.final()]);
  const tag = cipher.getAuthTag();
  return {
    enc: enc.toString('base64'),
    iv:  iv.toString('hex'),
    tag: tag.toString('hex'),
  };
}

/**
 * Decrypt stored credentials.
 * @param {string} encBase64 - base64-encoded ciphertext
 * @param {string} ivHex     - hex IV
 * @param {string} tagHex    - hex auth tag
 * @returns {object} decrypted credentials object
 */
function decrypt(encBase64, ivHex, tagHex) {
  const key    = getKey();
  const iv     = Buffer.from(ivHex, 'hex');
  const tag    = Buffer.from(tagHex, 'hex');
  const encBuf = Buffer.from(encBase64, 'base64');
  const decipher = crypto.createDecipheriv(ALGO, key, iv, { authTagLength: TAG_LEN });
  decipher.setAuthTag(tag);
  const plain = Buffer.concat([decipher.update(encBuf), decipher.final()]);
  return JSON.parse(plain.toString('utf8'));
}

module.exports = { encrypt, decrypt };
