'use strict';

/**
 * Maya Negosyo Protocol Service
 *
 * Handles server-side payout via the Maya Business (com.paymaya.negosyo) API.
 * No cloud phone required — the API is directly accessible with credentials
 * extracted from APK decompilation (2026-05-26).
 *
 * Auth:
 *   - App token  : OAuth2 client_credentials; cached in module; auto-refreshed.
 *   - User token : Session from POST /negosyo/v1/sessions; cached in DB;
 *                  TTL 24h (Maya sessions appear longer-lived than GPO).
 *
 * Payout flow (Maya-to-Maya P2P, no OTP required):
 *   1. ensureSession(account, password)  — return valid session token
 *   2. createTransfer(session, phone, amount) → {id, otp_id?}
 *   3. If otp_id present → fail task (Maya says cross-bank needs OTP; P2P should not)
 *   4. executeTransfer(session, id) → {transfer_reference_number, ...}
 *
 * Error codes:
 *   SESSION_EXPIRED      — session rejected by server; cleared + task → manual
 *   INVALID_CREDENTIALS  — wrong password; task → manual (admin must fix)
 *   INSUFFICIENT_BALANCE — Maya wallet balance too low; task → manual + alert
 *   RECEIVER_INVALID     — recipient number not found / not eligible; task → failed
 *   TRANSFER_FAILED      — transfer rejected by Maya; task → failed
 *   OTP_REQUIRED         — Maya asked for OTP (cross-bank or unusual); task → manual
 */

const pool        = require('../config/db');
const maya        = require('../providers/maya/maya-api.provider');
const flags       = require('../config/featureFlags');
const accountLock = require('./accountLock.service');
const vault       = require('./gateway/credentialVault.service');

const SESSION_TTL_MS = 24 * 60 * 60 * 1000;  // 24 hours

class MayaProtocolError extends Error {
  constructor(code, message, httpStatus = null, body = null) {
    super(message);
    this.name       = 'MayaProtocolError';
    this.code       = code;
    this.httpStatus = httpStatus;
    this.body       = body;
  }
}

const ERR = {
  SESSION_EXPIRED:      'SESSION_EXPIRED',
  INVALID_CREDENTIALS:  'INVALID_CREDENTIALS',
  INSUFFICIENT_BALANCE: 'INSUFFICIENT_BALANCE',
  RECEIVER_INVALID:     'RECEIVER_INVALID',
  TRANSFER_FAILED:      'TRANSFER_FAILED',
  OTP_REQUIRED:         'OTP_REQUIRED',
};

// ── Error classification ──────────────────────────────────────────────────────

function classifyMayaError(err, context = '') {
  const status = err?.status ?? err?.httpStatus ?? 0;
  const body   = err?.body ?? {};
  const msg    = body?.message || body?.error?.message || err.message || '';
  const lmsg   = msg.toLowerCase();
  const errCode = body?.error?.code || body?.code || '';

  if (status === 401 || lmsg.includes('unauthorized') || errCode === 'INVALID_CLIENT_CREDENTIALS') {
    throw new MayaProtocolError(ERR.SESSION_EXPIRED, `Maya session rejected (${status}): ${msg}`, status, body);
  }
  if (lmsg.includes('invalid credentials') || lmsg.includes('wrong password') || status === 400 && lmsg.includes('password')) {
    throw new MayaProtocolError(ERR.INVALID_CREDENTIALS, `Maya auth failed (${status}): ${msg}`, status, body);
  }
  if (lmsg.includes('insufficient') || lmsg.includes('balance') || lmsg.includes('funds')) {
    throw new MayaProtocolError(ERR.INSUFFICIENT_BALANCE, `Maya balance insufficient: ${msg}`, status, body);
  }
  if (status === 404 || lmsg.includes('not found') || lmsg.includes('invalid account') || lmsg.includes('not eligible') || lmsg.includes('recipient')) {
    throw new MayaProtocolError(ERR.RECEIVER_INVALID, `Receiver invalid (${status}): ${msg}`, status, body);
  }
  throw err;
}

// ── Session management ────────────────────────────────────────────────────────

async function saveSession(accountId, token) {
  await pool.execute(
    `UPDATE gpo_protocol_accounts SET gpo_session_token=?, gpo_session_at=NOW(), updated_at=NOW() WHERE id=?`,
    [token, accountId]
  );
}

async function clearSession(accountId) {
  await pool.execute(
    `UPDATE gpo_protocol_accounts SET gpo_session_token=NULL, gpo_session_at=NULL, updated_at=NOW() WHERE id=?`,
    [accountId]
  );
}

/**
 * Return a valid Maya session token for the given protocol account.
 * Reuses the cached token if it's still within SESSION_TTL_MS.
 * Otherwise performs a fresh login and caches the new token.
 *
 * @param {object} account  row from gpo_protocol_accounts
 * @param {string} password NEVER log this value
 */
async function ensureSession(account, password) {
  if (account.gpo_session_token && account.gpo_session_at) {
    const age = Date.now() - new Date(account.gpo_session_at).getTime();
    if (age < SESSION_TTL_MS) return account.gpo_session_token;
  }

  console.log(`[mayaProtocol] account#${account.id} (${account.mobile_no}) — re-login`);

  let loginRes;
  try {
    loginRes = await maya.login(account.mobile_no, password);
  } catch (err) {
    if (err.body) console.error(`[mayaProtocol] login error:`, JSON.stringify(err.body).slice(0, 300));
    classifyMayaError(err, 'login');
  }

  const token = loginRes?.token;
  if (!token) throw new Error(`Maya login succeeded but no token in response: ${JSON.stringify(loginRes).slice(0, 200)}`);

  await saveSession(account.id, token);
  console.log(`[mayaProtocol] account#${account.id} — session refreshed`);
  return token;
}

// ── Transfer execution ────────────────────────────────────────────────────────

/**
 * Execute a Maya P2P send-money for a payout task.
 * Create transfer → (OTP check) → execute transfer.
 * Maya-to-Maya P2P does not require OTP.
 *
 * @param {string} sessionToken  from ensureSession()
 * @param {object} task          gateway_payout_tasks row
 * @returns {{ referenceNumber: string, transferId: string, rawResponse: object }}
 */
async function runTransfer(sessionToken, task) {
  const recipientPhone = task.payout_account_no;
  const amount         = task.amount;   // stored as DECIMAL in DB; Maya API wants string

  // Step 1: Create pending transfer
  let pending;
  try {
    pending = await maya.createTransfer(sessionToken, recipientPhone, amount);
  } catch (err) {
    if (err.body) console.error(`[mayaProtocol] createTransfer error:`, JSON.stringify(err.body).slice(0, 300));
    classifyMayaError(err, 'createTransfer');
  }

  console.log(`[mayaProtocol] task#${task.id} — transfer created id=${pending.id} otp_id=${pending.otp_id ?? 'none'}`);

  if (pending.otp_id) {
    throw new MayaProtocolError(
      ERR.OTP_REQUIRED,
      `Maya asked for OTP (otp_id=${pending.otp_id}) — unexpected for P2P transfer to ${recipientPhone}`,
    );
  }

  // Step 2: Execute transfer (no OTP, no body)
  let result;
  try {
    result = await maya.executeTransfer(sessionToken, pending.id);
  } catch (err) {
    if (err.body) console.error(`[mayaProtocol] executeTransfer error:`, JSON.stringify(err.body).slice(0, 300));
    classifyMayaError(err, 'executeTransfer');
  }

  const referenceNumber = result?.transfer_reference_number ?? result?.referenceNumber ?? result?.id;
  if (!referenceNumber) {
    throw new MayaProtocolError(
      ERR.TRANSFER_FAILED,
      `Execute succeeded but no reference number in response: ${JSON.stringify(result).slice(0, 200)}`,
    );
  }

  return { referenceNumber, transferId: pending.id, rawResponse: result };
}

// ── Main entry point ──────────────────────────────────────────────────────────

/**
 * Execute a full payout task via Maya Negosyo Direct API.
 *
 * @param {object} account   row from gpo_protocol_accounts (channel='maya')
 * @param {object} task      row from gateway_payout_tasks
 * @param {string} password  Maya account password — NEVER log this value
 * @returns {{ status: 'success'|'failed'|'manual', message: string, referenceNumber?: string }}
 */
async function executeTask(account, task, password) {
  const accountId  = account.id;
  const mobileNo   = account.mobile_no;
  const receiverNo = task.payout_account_no;

  if (!mobileNo) {
    return { status: 'manual', message: `Maya account#${accountId} has no mobile_no` };
  }

  if (!(await flags.isProtocolModeEnabled())) {
    return { status: 'manual', message: 'Protocol mode is disabled (PROTOCOL_MODE_ENABLED=false)' };
  }

  const allowed = flags.PROTOCOL_ALLOWED_ACCOUNTS;
  if (allowed.length > 0 && !allowed.includes(mobileNo)) {
    return { status: 'manual', message: `Maya account ${mobileNo} not in PROTOCOL_ALLOWED_ACCOUNTS` };
  }

  if (await flags.isProtocolDryRun()) {
    console.log(`[mayaProtocol] DRY RUN — task#${task.id} would send ₱${task.amount} → ${receiverNo} via Maya ${mobileNo}`);
    return { status: 'manual', message: 'Dry run mode — transfer not submitted (PROTOCOL_DRY_RUN=true)' };
  }

  try {
    await accountLock.acquire(receiverNo, task.id, 'maya_processing', mobileNo);
  } catch (lockErr) {
    if (lockErr.code === 'ALREADY_LOCKED') {
      // 不是 manual:这一步在任何 GPO 调用**之前**,provider_order_id 还是空的,
      // GPO 那边根本不知道这笔单存在。锁是收款人级互斥,实测持有 25 秒左右就自然释放 ——
      // 把一个几十秒后就消失的争抢判成需要人介入的终态,等于每天让人手工点几十次(T25-a)。
      // worker 收到 lock_retry 会把它退回队列稍后重试,超过上限才转 manual。
      return { status: 'lock_retry', message: `Account locked: ${lockErr.message}` };
    }
    throw lockErr;
  }

  try {
    const sessionToken = await ensureSession(account, password);
    console.log(`[mayaProtocol] task#${task.id} — sending ₱${task.amount} → ${receiverNo}`);

    const { referenceNumber, transferId } = await runTransfer(sessionToken, task);
    console.log(`[mayaProtocol] task#${task.id} — success: ref=${referenceNumber} id=${transferId}`);

    await accountLock.release(receiverNo, task.id, 'completed');
    return { status: 'success', message: `Maya transfer complete: ref ${referenceNumber}`, referenceNumber };

  } catch (err) {
    await accountLock.release(receiverNo, task.id, err.message || 'error').catch(() => {});

    if (err instanceof MayaProtocolError) {
      console.warn(`[mayaProtocol] task#${task.id} — ${err.code}: ${err.message}`);
      const raw = err.body ? ` | Maya Raw: ${typeof err.body === 'object' ? JSON.stringify(err.body) : err.body}` : '';

      switch (err.code) {
        case ERR.SESSION_EXPIRED:
          await clearSession(accountId).catch(() => {});
          return { status: 'manual', message: `Maya session expired (auto-cleared): ${err.message}${raw}` };
        case ERR.INVALID_CREDENTIALS:
          return { status: 'manual', message: `[CRITICAL] Maya wrong password: ${err.message}${raw}` };
        case ERR.INSUFFICIENT_BALANCE:
          return { status: 'manual', message: `Maya balance insufficient: ${err.message}${raw}` };
        case ERR.RECEIVER_INVALID:
          return { status: 'failed', message: `Receiver not eligible: ${err.message}${raw}` };
        case ERR.TRANSFER_FAILED:
          return { status: 'failed', message: `${err.message}${raw}` };
        case ERR.OTP_REQUIRED:
          return { status: 'manual', message: `${err.message}${raw}` };
        default:
          return { status: 'manual', message: `${err.message}${raw}` };
      }
    }

    console.error(`[mayaProtocol] task#${task.id} unexpected error:`, err.message);
    return { status: 'manual', message: `Maya protocol error: ${err.message}` };
  }
}

module.exports = {
  executeTask,
  ensureSession,
  clearSession,
  MayaProtocolError,
  ERR,
};
