'use strict';

/**
 * StarPay (stario.org) API Provider
 *
 * Docs: https://starpay.stario.org/docs/global.html
 *
 * All endpoints: POST, Content-Type: application/json
 * Auth: MD5 signature — non-empty params flattened (acct.* dot-notation),
 *       URL-encoded (application/x-www-form-urlencoded), sorted ASCII asc,
 *       joined as key=val&... then appended &key={apiKey}, then MD5 hex lower.
 *
 * Endpoints:
 *   createDeposit  POST /api/pay
 *   queryDeposit   POST /api/pay/query
 *   createPayout   POST /api/remit
 *   queryPayout    POST /api/remit/query
 *   getBalance     POST /api/balance
 *
 * Callback: JSON POST → respond HTTP 200 text "success"
 * Inbound callbacks: success only.
 * Outbound callbacks: success + fail.
 *
 * Deposit status:  submit / paying / fail / success / close
 * Payout status:   submit / process / success / fail
 */

const crypto = require('crypto');

// ── Signature ─────────────────────────────────────────────────────────────────

/**
 * Flatten an object one level deep using dot notation for nested objects.
 * e.g. { acct: { code: 'PH_GCASH', name: 'GCash' } } →
 *      { 'acct.code': 'PH_GCASH', 'acct.name': 'GCash' }
 */
function flatten(params) {
  const out = {};
  for (const [k, v] of Object.entries(params)) {
    if (v !== null && v !== undefined && typeof v === 'object' && !Array.isArray(v)) {
      for (const [sk, sv] of Object.entries(v)) {
        if (sv !== null && sv !== undefined) out[`${k}.${sk}`] = sv;
      }
    } else {
      out[k] = v;
    }
  }
  return out;
}

/**
 * Build StarPay MD5 signature.
 *
 * Steps (per docs/sign.html):
 *   1. Flatten nested objects into dot-notation keys
 *   2. Remove 'sign' field and any empty/null/undefined values
 *   3. URL-encode both keys and values (encodeURIComponent, then spaces→+ for compat)
 *   4. Sort by encoded key ASCII asc
 *   5. Join as key=val&key2=val2
 *   6. Append &key={apiKey} (raw, not encoded)
 *   7. MD5 hex lowercase
 */
function buildSign(params, apiKey) {
  const flat = flatten(params);

  // Filter: remove sign + empty values (null/undefined/'')
  const entries = Object.entries(flat).filter(
    ([k, v]) => k !== 'sign' && v !== null && v !== undefined && v !== ''
  );

  // URL-encode keys and values; spaces become '+'
  const encoded = entries.map(([k, v]) => [
    encodeURIComponent(k).replace(/%20/g, '+'),
    encodeURIComponent(String(v)).replace(/%20/g, '+'),
  ]);

  // Sort by encoded key (ASCII order)
  encoded.sort(([a], [b]) => (a < b ? -1 : a > b ? 1 : 0));

  // Build string and append key
  const raw = encoded.map(([k, v]) => `${k}=${v}`).join('&') + `&key=${apiKey}`;

  return crypto.createHash('md5').update(raw, 'utf8').digest('hex');
}

/**
 * Verify a StarPay callback signature.
 * Callback fields are all included in signing (except 'sign' and 'extend').
 * The 'extend' field is explicitly excluded per docs/callback.html.
 */
function verifyCallback(body, apiKey) {
  const received = body.sign;
  if (!received) return false;
  const params = Object.fromEntries(
    Object.entries(body).filter(([k]) => k !== 'sign' && k !== 'extend')
  );
  const expected = buildSign(params, apiKey);
  return received.toLowerCase() === expected.toLowerCase();
}

// ── HTTP ──────────────────────────────────────────────────────────────────────

async function post(baseUrl, path, params, apiKey) {
  const sign = buildSign(params, apiKey);
  const body = { ...params, sign };

  const resp = await fetch(baseUrl + path, {
    method:  'POST',
    headers: { 'Content-Type': 'application/json' },
    body:    JSON.stringify(body),
  });

  const text = await resp.text();
  let json;
  try { json = JSON.parse(text); } catch { json = { _raw: text }; }

  if (!resp.ok) {
    const err = new Error(`StarPay HTTP ${resp.status} on ${path}: ${text.slice(0, 200)}`);
    err.status = resp.status;
    err.body   = json;
    throw err;
  }
  // StarPay returns HTTP 500 for business errors with { code, message }
  if (json.code) {
    const err = new Error(`StarPay error ${json.code}: ${json.message || 'unknown'}`);
    err.starPayCode = json.code;
    err.body        = json;
    throw err;
  }
  return json;
}

// ── Public API ────────────────────────────────────────────────────────────────

/**
 * Create a deposit (collection) order.
 *
 * @param {object} creds        { baseUrl, merid, apiKey }
 * @param {object} order
 * @param {string} order.tno         Merchant order number (max 32 chars)
 * @param {string} order.amt         Amount (e.g. "100.00")
 * @param {string} order.chnl        Channel code assigned to merchant
 * @param {string} order.notifyUrl   Callback URL
 * @param {string} [order.returnUrl] Redirect URL after payment
 * @param {string} [order.clientIp]  Payer IP
 * @param {object} [order.acct]      Payer account { type, code, name, number, user }
 * @param {string} [order.extra]     Channel-specific extra data
 *
 * @returns {object} { sn, tno, amt, fee, ctm, etm, data, url, acct }
 */
async function createDeposit(creds, order) {
  const params = {
    merid:      creds.merid,
    tno:        order.tno,
    amt:        String(order.amt),
    chnl:       order.chnl,
    notify_url: order.notifyUrl,
  };
  if (order.returnUrl)  params.return_url = order.returnUrl;
  if (order.clientIp)   params.client_ip  = order.clientIp;
  if (order.acct)       params.acct       = order.acct;
  if (order.extra)      params.extra      = order.extra;

  const res = await post(creds.baseUrl, '/api/pay', params, creds.apiKey);
  return res.data ?? res;
}

/**
 * Query a deposit order by platform SN.
 *
 * @param {object} creds  { baseUrl, merid, apiKey }
 * @param {string} sn     Platform order number (from createDeposit response)
 * @returns {object} { merid, sn, tno, ctm, amt, fee, sts, sign, acct }
 */
async function queryDeposit(creds, sn) {
  const res = await post(creds.baseUrl, '/api/pay/query', {
    merid: creds.merid,
    sn,
  }, creds.apiKey);
  return res.data ?? res;
}

/**
 * Create a payout (remittance) order.
 *
 * @param {object} creds  { baseUrl, merid, apiKey }
 * @param {object} order
 * @param {string} order.tno           Merchant order number (max 32 chars)
 * @param {string} order.amt           Amount (e.g. "500.00")
 * @param {string} order.cur           Currency code (e.g. "PHP")
 * @param {string} order.notifyUrl     Callback URL (retried at 5s/10s/30s/180s/600s)
 * @param {object} order.acct          Recipient account:
 *   { type: "bankcard", code: "PH_GCASH", name: "GCash", number: "09XX", user: "FULL NAME" }
 * @param {string} [order.extra]       Channel-specific extra params
 *
 * @returns {object} { sn, tno, amt, fee, cur, ctm, sts }
 */
async function createPayout(creds, order) {
  const params = {
    merid:      creds.merid,
    tno:        order.tno,
    amt:        String(order.amt),
    cur:        order.cur,
    notify_url: order.notifyUrl,
    acct:       order.acct,
  };
  if (order.extra) params.extra = order.extra;

  const res = await post(creds.baseUrl, '/api/remit', params, creds.apiKey);
  return res.data ?? res;
}

/**
 * Query a payout order by platform SN.
 *
 * @param {object} creds  { baseUrl, merid, apiKey }
 * @param {string} sn     Platform order number (from createPayout response)
 * @returns {object} { merid, sn, tno, ctm, amt, cur, sett_amt, sts, sign }
 */
async function queryPayout(creds, sn) {
  const res = await post(creds.baseUrl, '/api/remit/query', {
    merid: creds.merid,
    sn,
  }, creds.apiKey);
  return res.data ?? res;
}

/**
 * Query account balance.
 *
 * @param {object} creds       { baseUrl, merid, apiKey }
 * @param {string} [currency]  e.g. "PHP"; omit to get all currencies
 * @returns {object|Array} { merid, cur, bal, lock, excpt } or array of same
 */
async function getBalance(creds, currency = null) {
  const params = { merid: creds.merid };
  if (currency) params.cur = currency;
  const res = await post(creds.baseUrl, '/api/balance', params, creds.apiKey);
  return res.data ?? res.list ?? res;
}

// ── Status mapping ────────────────────────────────────────────────────────────

// Payout: submit / process / success / fail
function mapPayoutStatus(sts) {
  if (sts === 'success') return 'success';
  if (sts === 'fail')    return 'failed';
  return null; // submit / process = still processing
}

// Deposit: submit / paying / fail / success / close
function mapDepositStatus(sts) {
  if (sts === 'success')        return 'success';
  if (sts === 'fail' || sts === 'close') return 'failed';
  return 'pending'; // submit / paying
}

module.exports = {
  buildSign,
  verifyCallback,
  createDeposit,
  queryDeposit,
  createPayout,
  queryPayout,
  getBalance,
  mapPayoutStatus,
  mapDepositStatus,
};
