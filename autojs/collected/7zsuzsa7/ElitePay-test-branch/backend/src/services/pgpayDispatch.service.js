'use strict';

/**
 * PGPay dispatch helpers
 *
 * loadPgpayCreds(conn, merchantId, channelType)
 *   Looks up the active PGPay credential for a merchant.
 *   1. Checks merchant-specific binding in gateway_merchant_provider_bindings.
 *   2. Falls back to any active system-level PGPay credential.
 *   Returns decrypted creds object or null.
 */

const vault = require('./gateway/credentialVault.service');

async function loadPgpayCreds(conn, merchantId, channelType) {
  // 1. Merchant-specific binding
  const [[binding]] = await conn.execute(
    `SELECT b.credential_id
     FROM gateway_merchant_provider_bindings b
     JOIN gateway_payment_providers p ON p.id = b.provider_id
     WHERE b.merchant_id = ? AND b.channel_type = ? AND p.code = 'pgpay' AND b.status = 'active'
     ORDER BY b.priority ASC LIMIT 1`,
    [merchantId, channelType]
  );
  if (binding?.credential_id) {
    const [[row]] = await conn.execute(
      `SELECT credentials_enc, enc_iv, enc_tag
       FROM gateway_provider_credentials WHERE id = ? AND status = 'active'`,
      [binding.credential_id]
    );
    if (row) return vault.decrypt(row.credentials_enc, row.enc_iv, row.enc_tag);
  }

  // 2. System-level fallback
  const [[row]] = await conn.execute(
    `SELECT c.credentials_enc, c.enc_iv, c.enc_tag
     FROM gateway_provider_credentials c
     JOIN gateway_payment_providers p ON p.id = c.provider_id
     WHERE p.code = 'pgpay' AND c.status = 'active'
     LIMIT 1`
  );
  if (!row) return null;
  return vault.decrypt(row.credentials_enc, row.enc_iv, row.enc_tag);
}

module.exports = { loadPgpayCreds };
