'use strict';

/**
 * Deposit dispatch service
 *
 * Selects the correct payment provider for a deposit order using
 * gateway_routing_rules, then dispatches to that provider's API.
 *
 * Credential JSON format per provider:
 *   PGPay:   { baseUrl, merchantId, apiKey, apiSecret }
 *   Starpay: { baseUrl, merid, apiKey, channels: { GCASH: 'chnl_code', QRPH: 'chnl_code', MAYA: 'chnl_code' } }
 *   EZPay:   { baseUrl, appId, privateKey, platformPublicKey, channels: { GCASH: 'PH_GCASH_URL' } }
 */

const vault   = require('./gateway/credentialVault.service');
const pgpay   = require('../providers/payment/pgpay.provider');
const starpay = require('../providers/payment/starpay.provider');
const ezpay   = require('../providers/payment/ezpay.provider');

// ── Route resolution ──────────────────────────────────────────────────────────

async function resolveRoute(db, { merchantId, paymentMethod, amount, currency }) {
  // Merchant-specific rules first (IS NOT NULL), then global (IS NULL)
  // Within each scope: lower priority value = higher priority
  const [rules] = await db.execute(
    `SELECT r.id, r.provider_id, r.merchant_id,
            p.code AS provider_code, p.name AS provider_name
     FROM gateway_routing_rules r
     JOIN gateway_payment_providers p ON p.id = r.provider_id
     WHERE r.channel_type = 'deposit'
       AND r.currency     = ?
       AND r.enabled      = 1
       AND (r.merchant_id = ? OR r.merchant_id IS NULL)
       AND (r.min_amount IS NULL OR r.min_amount <= ?)
       AND (r.max_amount IS NULL OR r.max_amount >= ?)
       AND (r.payment_method IS NULL OR r.payment_method = ?)
     ORDER BY (r.merchant_id IS NULL) ASC, r.priority ASC, r.id ASC
     LIMIT 1`,
    [currency, merchantId, amount, amount, paymentMethod || '']
  );
  return rules[0] || null;
}

// ── Credential loading ────────────────────────────────────────────────────────

async function loadCreds(db, merchantId, providerId, providerCode) {
  // 1. Merchant-specific binding
  const [[binding]] = await db.execute(
    `SELECT b.credential_id
     FROM gateway_merchant_provider_bindings b
     WHERE b.merchant_id   = ?
       AND b.provider_id   = ?
       AND b.channel_type  = 'deposit'
       AND b.status        = 'active'
     ORDER BY b.priority ASC LIMIT 1`,
    [merchantId, providerId]
  );
  if (binding?.credential_id) {
    const [[row]] = await db.execute(
      `SELECT credentials_enc, enc_iv, enc_tag
       FROM gateway_provider_credentials WHERE id = ? AND status = 'active'`,
      [binding.credential_id]
    );
    if (row) return vault.decrypt(row.credentials_enc, row.enc_iv, row.enc_tag);
  }

  // 2. System-level fallback (any active credential for this provider)
  const [[row]] = await db.execute(
    `SELECT c.credentials_enc, c.enc_iv, c.enc_tag
     FROM gateway_provider_credentials c
     JOIN gateway_payment_providers p ON p.id = c.provider_id
     WHERE p.code = ? AND c.status = 'active'
     LIMIT 1`,
    [providerCode]
  );
  if (!row) return null;
  return vault.decrypt(row.credentials_enc, row.enc_iv, row.enc_tag);
}

// ── PGPay dispatch ────────────────────────────────────────────────────────────

async function _dispatchPgpay(db, creds, { merchantId, orderNo, amount, currency, paymentMethod, notifyUrl, remark }) {
  // Fall back to legacy pgpayDispatch if no creds passed
  if (!creds) {
    const { loadPgpayCreds } = require('./pgpayDispatch.service');
    creds = await loadPgpayCreds(db, merchantId, 'deposit');
    if (!creds) throw new Error('No active PGPay credential configured');
  }
  const result = await pgpay.createDeposit(creds, {
    merchantOrderNo: orderNo,
    currency,
    paymentMethod:   paymentMethod || 'GCASH',
    amount,
    callbackUrl:     notifyUrl || undefined,
    remark:          remark || undefined,
  });
  return {
    providerCode:    'pgpay',
    providerOrderId: result?.platformOrderNo || null,
    payUrl:          result?.payUrl || null,
    raw:             result,
  };
}

// ── Starpay dispatch ──────────────────────────────────────────────────────────

async function _dispatchStarpay(creds, { orderNo, amount, currency, paymentMethod, notifyUrl, remark }) {
  // Try exact match first; if not found, fall back to QRPH.
  // QRPH is a universal QR that accepts all Philippine e-wallets (GCash, Maya, etc.)
  // so GCASH/MAYA orders can be fulfilled via QRPH channel when no dedicated channel is configured.
  const method = paymentMethod || 'GCASH';
  const channelCode = creds.channels?.[method] || creds.channels?.['QRPH'];
  if (!channelCode) {
    throw new Error(
      `Starpay: no channel code configured for payment_method "${method}" and no QRPH fallback. ` +
      `Add it to the credential's "channels" field (e.g. { "QRPH": "your_chnl_code" }).`
    );
  }

  const result = await starpay.createDeposit(creds, {
    tno:       orderNo,
    amt:       amount,
    chnl:      channelCode,
    notifyUrl: notifyUrl,
    returnUrl: undefined,
    extra:     remark || undefined,
  });

  return {
    providerCode:    'starpay',
    providerOrderId: result?.sn || null,
    payUrl:          result?.url || null,
    raw:             result,
  };
}

async function _dispatchEzpay(creds, { orderNo, amount, currency, paymentMethod, notifyUrl, returnUrl, remark }) {
  const result = await ezpay.createDeposit(creds, {
    merchantOrderNo: orderNo,
    amount,
    currency,
    paymentMethod: paymentMethod || 'GCASH',
    callbackUrl: notifyUrl,
    returnUrl,
    remark,
  });

  return {
    providerCode: 'ezpay',
    providerOrderId: result?.transactionId || null,
    // EZPay 代收响应字段:cashierUrl=收银台链接(优先给用户), payData=URL/QR/VA 内容, channelType 指明类型
    payUrl: result?.cashierUrl || result?.payData || null,
    channelType: result?.channelType || null,
    raw: result,
  };
}

// ── Main dispatch entry point ─────────────────────────────────────────────────

/**
 * Dispatch a deposit order to the correct provider.
 *
 * @param {object} db
 * @param {object} opts
 * @param {number} opts.merchantId
 * @param {string} opts.orderNo        Internal order_no (used as provider's merchant order ref)
 * @param {number} opts.amount
 * @param {string} opts.currency       e.g. 'PHP'
 * @param {string} opts.paymentMethod  e.g. 'GCASH', 'QRPH', 'MAYA'
 * @param {string} [opts.notifyUrl]      Full callback URL (takes precedence over notifyUrlBase)
 * @param {string} [opts.notifyUrlBase]  Base URL — dispatch builds: {base}/api/internal/{provider}/deposit-callback
 * @param {string} [opts.remark]
 *
 * @returns {{ providerCode, providerOrderId, payUrl, raw }}
 */
async function dispatchDeposit(db, opts) {
  const { merchantId, amount, currency, paymentMethod, notifyUrlBase } = opts;

  // Build notify URL helper — called after provider is known
  const buildNotifyUrl = (providerCode) =>
    opts.notifyUrl || (notifyUrlBase ? `${notifyUrlBase.replace(/\/$/, '')}/api/internal/${providerCode}/deposit-callback` : undefined);

  // 强制指定渠道(测试用):绕过路由,直接用该渠道的可用凭证。
  let providerCode, creds;
  if (opts.forceProviderCode) {
    providerCode = String(opts.forceProviderCode).trim();
    const [[prov]] = await db.execute(`SELECT id FROM gateway_payment_providers WHERE code=? LIMIT 1`, [providerCode]);
    creds = await loadCreds(db, merchantId, prov?.id || null, providerCode);
    if (!creds) throw new Error(`No active credential for forced provider "${providerCode}"`);
    console.info(`[depositDispatch] merchant=${merchantId} method=${paymentMethod} → FORCED ${providerCode}`);
  } else {
    const route = await resolveRoute(db, { merchantId, paymentMethod, amount, currency });
    if (!route) {
      // No routing rule found — legacy fallback to PGPay
      console.info(`[depositDispatch] no routing rule for merchant=${merchantId} method=${paymentMethod} amt=${amount}, falling back to PGPay`);
      return _dispatchPgpay(db, null, { ...opts, notifyUrl: buildNotifyUrl('pgpay') });
    }
    creds = await loadCreds(db, merchantId, route.provider_id, route.provider_code);
    if (!creds) {
      throw new Error(`No active credential for provider "${route.provider_name}" (${route.provider_code})`);
    }
    providerCode = route.provider_code;
    console.info(`[depositDispatch] merchant=${merchantId} method=${paymentMethod} → ${route.provider_code} (rule #${route.id})`);
  }

  const notifyUrl = buildNotifyUrl(providerCode);
  switch (providerCode) {
    case 'starpay': return _dispatchStarpay(creds, { ...opts, notifyUrl });
    case 'pgpay':   return _dispatchPgpay(db, creds, { ...opts, notifyUrl });
    case 'ezpay':   return _dispatchEzpay(creds, { ...opts, notifyUrl });
    default:
      throw new Error(`Unsupported deposit provider: "${providerCode}"`);
  }
}

module.exports = { dispatchDeposit };
