'use strict';

/**
 * Reusable Pa Cash Out (GCASHOUT) submit path for a protocol account.
 *
 * Extracts the minimal session-context resolution used by the admin
 * POST /admin/protocol-accounts/:id/cashout route (resolveSessionCtx + submitCashOut)
 * so the GPO 代收 (deposit checkout) orchestration can reuse the exact same
 * underlying action without duplicating the mpin decrypt / binding / proxy logic.
 *
 * The admin route keeps its own richer handling (pending-response timing,
 * verifyBeforeRetry, timeout reconciliation) — this service is the plain submit:
 * resolve session → submitCashOut → return the raw GPO order result.
 *
 * SECURITY: never log the decrypted MPIN.
 */

const pool = require('../config/db');
const vault = require('./gateway/credentialVault.service');
const { resolveProxyForMobile } = require('../utils/proxyResolver');
const { ensureSession } = require('./gpoProtocol.service');
const gpo = require('../providers/gpo/gpo-api.provider');

/**
 * Resolve the account's active session (mpin + active binding + proxy → token).
 * Mirrors protocolAccounts.routes resolveSessionCtx minimally.
 * @param {number} accountId
 * @returns {Promise<{account:object, token:string, opts:object}>}
 */
async function resolveSessionCtx(accountId, stages = null) {
  const [[account]] = await pool.execute(
    `SELECT id, mobile_no, mpin_enc, mpin_iv, mpin_tag, status
       FROM gpo_protocol_accounts WHERE id=? LIMIT 1`,
    [accountId]
  );
  if (!account) throw Object.assign(new Error('Protocol account not found'), { status: 404 });
  if (!account.mpin_enc) throw new Error('MPIN not set for protocol account');

  const [[binding]] = await pool.execute(
    `SELECT id FROM cloud_phone_bindings
      WHERE protocol_account_id=? AND status='active' AND gpo_device_id IS NOT NULL
      ORDER BY id ASC LIMIT 1`,
    [accountId]
  );
  if (!binding) throw new Error('No active binding with device params for this account');

  let creds;
  try { creds = vault.decrypt(account.mpin_enc, account.mpin_iv, account.mpin_tag); }
  catch { throw new Error('Failed to decrypt MPIN'); }
  if (!creds?.mpin) throw new Error('Stored MPIN is invalid');

  const tProxy = Date.now();
  const proxy = await resolveProxyForMobile(account.mobile_no).catch(() => null);
  if (stages) stages.proxy_ms = Date.now() - tProxy;

  const tSession = Date.now();
  const session = await ensureSession(binding.id, account.mobile_no, creds.mpin, proxy?.url || null, true,
    { source: stages?.source || 'protocolCashout:session' });
  if (stages) {
    stages.session_ms = Date.now() - tSession;
    // 命中缓存(毫秒级)和真登录(秒级)必须分开记 —— 否则看不出那几十秒花在哪。
    stages.session_cached = session.cached === true;
  }
  return { account, token: session.token, opts: session.opts };
}

/**
 * Submit a Pa Cash Out on the given protocol account.
 * @param {number} accountId
 * @param {object} params
 * @param {string} params.customerMobile  receiver GCash mobile (09XXXXXXXXX)
 * @param {number} params.amount          底层 cashout 金额 (money)
 * @param {string} [params.accountName]
 * @param {string} [params.idtype]
 * @param {string} [params.idnumber]
 * @param {object} [options]              passed to submitCashOut opts (timeouts etc.)
 * @returns {Promise<object>} raw GPO order result (contains orderNo/status when available)
 */
/**
 * @param {object} [stages] 传进来就把分段耗时写进去(proxy_ms / session_ms /
 *   session_cached / submit_ms)。调用方不传就完全不受影响。
 */
async function submitCashoutForAccount(accountId, params = {}, options = {}, stages = null) {
  const { customerMobile, amount, accountName, idtype, idnumber } = params;
  if (!customerMobile) throw new Error('customerMobile is required');
  if (!(Number(amount) > 0)) throw new Error('amount must be a positive number');

  const ctx = await resolveSessionCtx(accountId, stages);
  const tSubmit = Date.now();
  const result = await gpo.submitCashOut(ctx.token, {
    customerMobile,
    money: Number(amount),
    accountName: accountName || '',
    idtype: idtype || '',
    idnumber: idnumber || '',
  }, { ...ctx.opts, ...options });

  if (stages) stages.submit_ms = Date.now() - tSubmit;

  await pool.execute(`UPDATE gpo_protocol_accounts SET last_used_at=NOW() WHERE id=?`, [accountId]).catch(() => {});
  return result;
}

module.exports = { submitCashoutForAccount, resolveSessionCtx };
