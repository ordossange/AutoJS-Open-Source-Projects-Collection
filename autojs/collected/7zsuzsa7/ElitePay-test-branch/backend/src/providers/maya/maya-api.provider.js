'use strict';

/**
 * Maya Negosyo (com.paymaya.negosyo) HTTP API provider.
 *
 * Implements the same HTTP calls as the Maya Business Android app by replicating
 * the OkHttp interceptor headers and auth flow extracted via jadx decompilation
 * on 2026-05-26.
 *
 * Auth flow (two-token pattern):
 *   1. App token  — POST /negosyo/auth/v2/accesstoken (client_credentials)
 *                   Expires in ~30 days; cached in module state; auto-refreshed.
 *   2. Session token — POST /negosyo/v1/sessions (user login)
 *                   Caller manages; returned from login().
 *
 * P2P transfer flow:
 *   1. createTransfer()  → {id, otp_id?}
 *   2. verifyOtp() if otp_id is present
 *   3. executeTransfer(id)
 *
 * Key values extracted from APK decompilation:
 *   - client_id    : plaintext from AES/GCM decrypt of hardcoded Base64 blob
 *   - client_secret: plaintext from AES/GCM decrypt of hardcoded Base64 blob
 *   - AES key      : "qYlYFYgtKQ1CYSPI" (V9/i.java:326)
 *   - Auth URL     : negosyo-api.paymaya.com/negosyo/auth/v2/accesstoken (b.java:117)
 *   - Headers      : App-Version=2.30.1.365, App-Id=com.paymaya.negosyo (b.java:169-171)
 */

const BASE_URL      = process.env.MAYA_API_BASE       || 'https://negosyo-api.paymaya.com';
const APP_VERSION   = process.env.MAYA_APP_VERSION    || '2.30.1.365';
const APP_ID        = process.env.MAYA_APP_ID         || 'com.paymaya.negosyo';
const CLIENT_ID     = process.env.MAYA_CLIENT_ID      || 'paymaya_negosyo';
const CLIENT_SECRET = process.env.MAYA_CLIENT_SECRET  || 'T9B_LjS6VbcWTgCHkxYquZ8fZCJnHbZWS5jE-YEVLLvQO4pLJtFUT3DtK_8giPMs8A1v99lDv7Uz-wHhfct1Vw';
const USER_AGENT    = process.env.MAYA_USER_AGENT     || `Dalvik/2.1.0 (Linux; U; Android 12; SM-A546E Build/SP1A.210812.016) Maya/${APP_VERSION}`;

// ── App-token cache ──────────────────────────────────────────────────────────
// Shared across all calls; refreshed automatically when expired.
let _appToken       = null;
let _appTokenExpiry = 0;   // ms epoch

async function getAppToken() {
  if (_appToken && Date.now() < _appTokenExpiry - 60_000) return _appToken;

  const url  = `${BASE_URL}/negosyo/auth/v2/accesstoken`;
  const body = JSON.stringify({
    client_id:     CLIENT_ID,
    client_secret: CLIENT_SECRET,
    grant_type:    'client_credentials',
  });

  const resp = await fetch(url, {
    method:  'POST',
    headers: buildHeaders(null, null),
    body,
  });

  const text = await resp.text();
  let json;
  try { json = JSON.parse(text); } catch { json = { _raw: text }; }

  if (!resp.ok) {
    const err = new Error(`Maya auth token → HTTP ${resp.status}`);
    err.status = resp.status;
    err.body = json;
    throw err;
  }

  _appToken       = json.access_token;
  _appTokenExpiry = Date.now() + (json.expires_in ?? 86400) * 1000;
  return _appToken;
}

// ── Header builder ───────────────────────────────────────────────────────────
/**
 * Build request headers matching the OkHttp interceptor in b.java.
 * @param {string|null} appToken     App-level Bearer token
 * @param {string|null} sessionToken User-level Token header
 */
function buildHeaders(appToken, sessionToken) {
  const headers = {
    'Content-Type': 'application/json; charset=utf-8',
    'User-Agent':   USER_AGENT,
    'App-Version':  APP_VERSION,
    'App-Id':       APP_ID,
  };
  if (appToken)     headers['Authorization'] = `Bearer ${appToken}`;
  if (sessionToken) headers['Token']         = sessionToken;
  return headers;
}

// ── HTTP helpers ─────────────────────────────────────────────────────────────
async function request(method, path, body, sessionToken = null) {
  const appToken = await getAppToken();
  const url      = BASE_URL + path;
  const bodyStr  = body !== null ? JSON.stringify(body) : undefined;

  const resp = await fetch(url, {
    method,
    headers: buildHeaders(appToken, sessionToken),
    body:    bodyStr,
  });

  const text = await resp.text();
  let json;
  try { json = JSON.parse(text); } catch { json = { _raw: text }; }

  console.log(`[maya-api] ${method} ${path} → ${resp.status}`, text.slice(0, 400));

  if (!resp.ok) {
    const err = new Error(`Maya API ${method} ${path} → HTTP ${resp.status}`);
    err.status = resp.status;
    err.body   = json;
    throw err;
  }

  return json;
}

const post = (path, body, session) => request('POST', path, body,  session);
const get  = (path, session)       => request('GET',  path, null,  session);

// ── Public API ───────────────────────────────────────────────────────────────

/**
 * Login with phone number and password to get a session token.
 *
 * Field names from LoginRequestDto (b.java / jadx 2026-05-26):
 *   identity.type  → Moshi adapter: IdentityTypeDto.getValue() = "msisdn" (ModelAdapters.java:133)
 *   identity.value → phone number string
 *   password       → account password
 *   device_token   → FCM push token; pass any non-empty string if not available
 *   source         → defaults to http.agent in the app; we use User-Agent
 *
 * @param {string} phone         e.g. "09XXXXXXXXX"
 * @param {string} password      account password
 * @param {string} [deviceToken] FCM device token (pass "server" if not available)
 * @returns {object} response — session token is in response.token
 */
async function login(phone, password, deviceToken = 'server') {
  return post('/negosyo/v1/sessions', {
    identity:     { type: 'msisdn', value: phone },
    password,
    device_token: deviceToken,
    source:       USER_AGENT,
  });
}

/**
 * Get wallet balance.
 * @param {string} sessionToken  Token from login()
 * @returns {object} balance data
 */
async function getBalance(sessionToken) {
  return get('/negosyo/v1/wallet/balance', sessionToken);
}

/**
 * Get transaction activity list.
 * @param {string} sessionToken
 * @returns {object} activities list
 */
async function getActivities(sessionToken) {
  return get('/negosyo/v1/activities', sessionToken);
}

/**
 * Step 1 of P2P send-money: create a pending transfer.
 *
 * Request body from CreateP2PTransferRequestDto (jadx 2026-05-26):
 *   target.type   → "msisdn"
 *   target.value  → recipient phone
 *   amount.value  → BigDecimal serialized as string by Moshi (ModelAdapters.java toJson)
 *   amount.currency → "PHP"
 *
 * Response CreateP2PTransferResponseDto:
 *   id      → transfer UUID (needed for executeTransfer)
 *   otp_id  → present if OTP verification is required before executing
 *   amount, fees, target
 *
 * @param {string} sessionToken
 * @param {string} recipientPhone  e.g. "09XXXXXXXXX"
 * @param {number|string} amount   transfer amount in PHP (e.g. 100 or "100.00")
 * @returns {object} {id, otp_id?, target, amount, fees}
 */
async function createTransfer(sessionToken, recipientPhone, amount) {
  return post('/negosyo/p2p/v1/send-money/transfers', {
    target: { type: 'msisdn', value: recipientPhone },
    amount: { value: String(amount), currency: 'PHP' },
  }, sessionToken);
}

/**
 * Verify OTP for a pending transfer.
 *
 * Endpoint: POST /negosyo/v1/otp/{otpId}
 * Request body from VerifyOtpRequestDto:
 *   otp                  → SMS OTP code
 *   additional_information → optional; omit if not needed
 *
 * @param {string} sessionToken
 * @param {string} otpId   from createTransfer() response.otp_id
 * @param {string} otp     6-digit SMS code received by user
 * @returns {object}
 */
async function verifyOtp(sessionToken, otpId, otp) {
  return post(`/negosyo/v1/otp/${encodeURIComponent(otpId)}`, { otp }, sessionToken);
}

/**
 * Step 2 of P2P send-money: execute the confirmed transfer.
 *
 * Endpoint: POST /negosyo/p2p/v1/send-money/transfers/{transfer_id}/execute
 * No request body (Ba/a.smali confirms: method a(String transferId) — no @Body).
 *
 * Response ExecuteP2PTransferResponseDto:
 *   id, transfer_reference_number, target, amount, fees, balance, timestamp
 *
 * @param {string} sessionToken
 * @param {string} transferId  from createTransfer() response.id
 * @returns {object} completed transfer details including transfer_reference_number
 */
async function executeTransfer(sessionToken, transferId) {
  return post(
    `/negosyo/p2p/v1/send-money/transfers/${encodeURIComponent(transferId)}/execute`,
    null,
    sessionToken,
  );
}

/**
 * Full send-money flow: create → (verify OTP if required) → execute.
 *
 * If the create step returns an otp_id, this function THROWS an OtpRequiredError
 * so the caller can collect the OTP from the user and call verifyOtp() +
 * executeTransfer() manually. This keeps the OTP step explicit.
 *
 * @param {string} sessionToken
 * @param {string} recipientPhone
 * @param {number|string} amount
 * @returns {object} ExecuteP2PTransferResponseDto on success
 * @throws  OtpRequiredError if OTP verification is needed
 */
async function sendMoney(sessionToken, recipientPhone, amount) {
  const pending = await createTransfer(sessionToken, recipientPhone, amount);

  if (pending.otp_id) {
    const err    = new Error('OTP required before executing transfer');
    err.code     = 'OTP_REQUIRED';
    err.transferId = pending.id;
    err.otpId    = pending.otp_id;
    err.pending  = pending;
    throw err;
  }

  return executeTransfer(sessionToken, pending.id);
}

/**
 * Resend OTP for an existing OTP request.
 * @param {string} sessionToken
 * @param {string} otpId
 */
async function resendOtp(sessionToken, otpId) {
  return post(`/negosyo/v1/otp/${encodeURIComponent(otpId)}/resend`, null, sessionToken);
}

/**
 * Check the authentication type for an account (password vs. biometric etc.).
 * @param {string} phone
 * @returns {object}
 */
async function getAuthType(phone) {
  const appToken = await getAppToken();
  const url      = `${BASE_URL}/negosyo/v1/auth_type`;
  const resp     = await fetch(url, {
    method:  'GET',
    headers: { ...buildHeaders(appToken, null), 'X-Identity': phone },
  });
  const text = await resp.text();
  let json;
  try { json = JSON.parse(text); } catch { json = { _raw: text }; }
  return json;
}

module.exports = {
  getAppToken,
  login,
  getBalance,
  getActivities,
  createTransfer,
  verifyOtp,
  executeTransfer,
  sendMoney,
  resendOtp,
  getAuthType,
  BASE_URL,
  APP_VERSION,
  APP_ID,
};
