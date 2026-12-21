'use strict';

/**
 * GPO Direct Protocol Service
 *
 * Security controls:
 *   - Feature flag PROTOCOL_MODE_ENABLED must be true
 *   - Login mobile must be in PROTOCOL_ALLOWED_ACCOUNTS whitelist (if set)
 *   - PROTOCOL_DRY_RUN=true logs the order without submitting to GPO API
 *   - Exclusive account lock acquired per receiver before processing
 *
 * Handles GPO API calls for a specific cloud_phone_binding that has gpo_device_id set.
 * Manages JWT session caching (2-hour TTL) in cloud_phone_bindings.gpo_session_token.
 *
 * Flow per task:
 *   1. ensureSession(mpin) — return valid JWT, re-login if expired
 *   2. checkCustomerStatus(receiverMobile) — verify receiver wallet
 *   3. submitPayout(task, token) — submit Pa-Cash In order
 *   4. pollOrderStatus(token, orderNo) — wait for terminal state
 *   5. logout(token) — invalidate session on success/fatal error
 *
 * Error codes:
 *   SESSION_EXPIRED     — session expired mid-flight, caller should clear + re-login
 *   NEW_DEVICE_REQUIRED — GPO rejected deviceId (100098); admin must re-onboard
 *   INSUFFICIENT_BALANCE— GPO account balance too low; admin alert needed
 *   RECEIVER_INVALID    — receiver not found / not eligible; fail task
 *   RECEIVER_CAPACITY   — receiver wallet capacity exceeded; fail task
 *   ORDER_FAILED        — order returned a failure status code
 *   POLL_TIMEOUT        — order did not complete within timeout window
 */

const pool        = require('../config/db');
const gpo         = require('../providers/gpo/gpo-api.provider');
const breaker     = require('./gpoBreaker.service');
const flags       = require('../config/featureFlags');
const accountLock = require('./accountLock.service');
const { randomFilipinoName } = require('../utils/filipinoName');
const vault       = require('./gateway/credentialVault.service');
const { resolveProxyForMobile, failoverProxyForAccount, checkoutProxyForLogin, probeAccountExitIp } = require('../utils/proxyResolver');
const { withDeadlockRetry } = require('../utils/dbRetry');
const sessionEvents = require('./gpoSessionEvents.service');
const upstreamOutage = require('./gpoUpstreamOutage.service');

const SESSION_TTL_MS    = 2 * 60 * 60 * 1000; // 2 hours
const POLL_INTERVAL_MS  = 5_000;               // poll every 5s
const POLL_MAX_ATTEMPTS = 36;                  // 3 minutes max

// ── Session-establishment concurrency control ────────────────────────────────
// GPO only honours one live session per account: a second login silently voids
// the first. So N callers that all notice a dead session and all log in produce
// N-1 tokens that are already dead when they are handed back — which is exactly
// the shape of the 1878 × 100005 storm on 2026-09-07. One login, shared.
//
// Two layers are needed. api and worker are separate processes
// (ecosystem.config.js), so an in-process promise map cannot see the other
// process's login; the DB account lock is what serialises across processes.
const SESSION_LOCK_TYPE     = 'gpo_session_login';
const SESSION_LOCK_TTL_MIN  = Number(process.env.GPO_SESSION_LOCK_TTL_MIN || 1);
// Waiters poll the cache while they wait, so they almost always return with the
// winner's token long before this deadline. It is only the backstop for a holder
// that died without releasing — hence "longer than the lock's own TTL".
const SESSION_LOCK_WAIT_MS  = Number(process.env.GPO_SESSION_LOCK_WAIT_MS || 75_000);
const SESSION_LOCK_POLL_MS  = Number(process.env.GPO_SESSION_LOCK_POLL_MS || 300);

/** accountId → in-flight login promise (in-process single flight). */
const _inflightSessionLogins = new Map();

const sleep = (ms) => new Promise((r) => setTimeout(r, ms));
const sessionLockRef = (accountId) => `gpo-session:acct:${accountId}`;
// task_id is only an opaque holder identity here (there is no task behind a
// login). It must be unique per attempt, otherwise accountLock's same-task
// re-entrancy would hand the lock to every concurrent process at once.
const newLockHolderId = () => process.pid * 1_000_000_000 + Math.floor(Math.random() * 1_000_000_000);

// GPO business error codes (from server responses)
const GPO_ERR = {
  NEW_DEVICE:    100098,  // "New device login" — wrong/new deviceId
  WRONG_MPIN:    100082,  // invalid MPIN
  ACCOUNT_LOCKED:100085,  // account locked
  BUSINESS_ERROR: 100018, // GPO generic business failure; inspect msg/body before classifying
};

class GpoProtocolError extends Error {
  constructor(code, message, gpoCode = null, body = null) {
    super(message);
    this.name = 'GpoProtocolError';
    this.code = code;
    this.gpoCode = gpoCode;
    this.body = body;
  }
}

const ERR = {
  SESSION_EXPIRED:      'SESSION_EXPIRED',
  NEW_DEVICE_REQUIRED:  'NEW_DEVICE_REQUIRED',
  INSUFFICIENT_BALANCE: 'INSUFFICIENT_BALANCE',
  RECEIVER_INVALID:     'RECEIVER_INVALID',
  RECEIVER_CAPACITY:    'RECEIVER_CAPACITY',
  ORDER_FAILED:         'ORDER_FAILED',
  POLL_TIMEOUT:         'POLL_TIMEOUT',
  UPSTREAM_UNAVAILABLE: 'UPSTREAM_UNAVAILABLE',
};

/**
 * Classify a GPO API error and throw the appropriate GpoProtocolError.
 */
function classifyGpoError(err) {
  // Use Number() so string codes like "100098" match numeric constants
  const code = Number(err?.body?.code ?? err?.body?.status ?? err?.gpoCode ?? NaN);
  const msg  = err?.body?.message || err?.body?.msg || err.message;
  const lmsg = String(msg).toLowerCase();

  // Check NEW_DEVICE by code AND by message — "New device login" contains "login"
  // so it must be matched here before the generic session-expired pattern below.
  if (code === GPO_ERR.NEW_DEVICE || lmsg.includes('new device')) {
    throw new GpoProtocolError(ERR.NEW_DEVICE_REQUIRED, `GPO rejected deviceId (${code}): ${msg}`, code, err.body ?? null);
  }
  if (code === GPO_ERR.WRONG_MPIN || code === GPO_ERR.ACCOUNT_LOCKED) {
    throw new GpoProtocolError(ERR.SESSION_EXPIRED, `GPO auth error (${code}): ${msg}`, code);
  }
  // GPO reuses code 100018 for several business failures. Classify by the raw
  // message first; code-only matching would mislabel "Wallet Capacity Exceeded"
  // as "recipient not registered".
  if (/wallet capacity exceeded|capacity exceeded|wallet.*(full|limit)/.test(lmsg)) {
    throw new GpoProtocolError(ERR.RECEIVER_CAPACITY, `Receiver wallet capacity exceeded (${code}): ${msg}`, code, err.body ?? null);
  }

  // Recipient target invalid (e.g. 100018 "wallet not registered") — permanent.
  // Checked before the session patterns so a bad-recipient message is never
  // mistaken for a login issue.
  if (/not registered|unregistered|wallet is not registered|not a (valid )?gcash|invalid (account|wallet|mobile|number)|no such (account|wallet)|receiver.*(not found|not exist|ineligible)/.test(lmsg)) {
    throw new GpoProtocolError(ERR.RECEIVER_INVALID, `Recipient account not registered (${code}): ${msg}`, code, err.body ?? null);
  }
  if (lmsg.includes('not logged') || lmsg.includes('login') || lmsg.includes('token') || lmsg.includes('expire')) {
    throw new GpoProtocolError(ERR.SESSION_EXPIRED, `GPO session expired: ${msg}`, code);
  }

  // Upstream (ecPay ↔ GCash) rejection relayed by GPO — checked last so the
  // specific classifications above always win.
  if (isUpstreamUnavailable(err)) {
    throw new GpoProtocolError(ERR.UPSTREAM_UNAVAILABLE, `GPO 上游通道暂时不可用 (${code}): ${msg}`, code, err.body ?? null);
  }
  throw err;
}

/**
 * GPO relays upstream (ecPay ↔ GCash) failures under its generic 100018 code,
 * keeping the provider's raw text, e.g. (GCASHOUT outage on 2026-07-31):
 *   {"status":500,"code":"100018",
 *    "msg":"[4003] (GCASHOUT) FAILED : Service is currently unavailable. Request was rejected."}
 * Nothing is wrong on our side there — the channel itself is down, so the only
 * correct handling is "retry later", never "the recipient is bad".
 */
function isUpstreamUnavailable(err) {
  const msg = String(err?.body?.message || err?.body?.msg || err?.message || '');
  const code = Number(err?.body?.code ?? err?.gpoCode ?? NaN);
  // 100105 是 GPO 自己说"我暂时不可用,请稍后再试"(2026-09-07 21:07 那次)。
  // 注意原来的正则只认单数 "service ... unavailable",而 GPO 的原文是
  // "Services are temporarily unavailable" —— 复数 + are,一个字都没匹配上。
  return code === 100105
      || /\[\d{3,5}\]\s*\([A-Z]+\)\s*FAILED/.test(msg)
      || /services?\s+(are\s+|is\s+)?(currently\s+|temporarily\s+)?unavailable|request was rejected/i.test(msg);
}

function isProxyNetworkError(err) {
  return !err?.body && /timeout|timed out|econn|enotfound|socket|fetch failed|proxy/i.test(err?.message || '');
}

function isSessionRejected(err) {
  const code = Number(err?.body?.code ?? err?.gpoCode ?? NaN);
  const msg = String(err?.body?.message || err?.body?.msg || err?.message || '').toLowerCase();
  return code === 100005
    || msg.includes('not logged')
    || msg.includes('not login')
    || msg.includes('session expired')
    || msg.includes('token expired');
}

// ── Session management ────────────────────────────────────────────────────────

/**
 * Load binding from DB. JOINs with gpo_protocol_accounts to get session
 * and account identity. Device fingerprint params come from cloud_phone_bindings.
 */
async function loadBinding(bindingId) {
  const [[row]] = await pool.execute(
    `SELECT b.id, b.gpo_device_id, b.gpo_lat, b.gpo_lng, b.gpo_app_version,
            b.protocol_account_id,
            pa.mobile_no AS gpo_login_mobile,
            pa.gpo_session_token, pa.gpo_session_at
     FROM cloud_phone_bindings b
     LEFT JOIN gpo_protocol_accounts pa ON pa.id = b.protocol_account_id
     WHERE b.id=? LIMIT 1`,
    [bindingId]
  );
  if (!row) throw new Error(`Binding ${bindingId} not found`);
  if (!row.gpo_device_id) throw new GpoProtocolError(ERR.NEW_DEVICE_REQUIRED, `Binding ${bindingId} has no gpo_device_id`);
  return row;
}

/**
 * Save JWT to gpo_protocol_accounts.
 */
async function saveSession(accountId, token, exitIp = null) {
  // gpo_protocol_accounts is a write hotspot (dispatch claim, cooldown, balance
  // refresh) — retry on deadlock so a session save never bubbles up and sends
  // the whole payout to manual.
  // gpo_session_ip records the exit IP this login is exiting from, so a later
  // login can dedup against it (proxyResolver.checkoutProxyForLogin).
  await withDeadlockRetry(`saveSession#${accountId}`, () => pool.execute(
    `UPDATE gpo_protocol_accounts SET gpo_session_token=?, gpo_session_at=NOW(), gpo_session_ip=?, updated_at=NOW() WHERE id=?`,
    [token, exitIp, accountId]
  ));
}

/**
 * Clear JWT from gpo_protocol_accounts.
 */
async function clearSession(accountId) {
  await pool.execute(
    `UPDATE gpo_protocol_accounts SET gpo_session_token=NULL, gpo_session_at=NULL, updated_at=NOW() WHERE id=?`,
    [accountId]
  );
}

// Probing an exit IP costs a network round-trip, and 100005 arrives in bursts —
// cache briefly so a storm cannot turn into a probe storm.
const EXIT_IP_PROBE_TTL_MS = Number(process.env.GPO_EXIT_IP_PROBE_TTL_MS || 30_000);
const _exitIpCache = new Map(); // accountId -> { ip, at }

async function currentExitIp(accountId) {
  const hit = _exitIpCache.get(accountId);
  if (hit && Date.now() - hit.at < EXIT_IP_PROBE_TTL_MS) return hit.ip;
  const ip = await probeAccountExitIp(accountId).catch(() => null);
  _exitIpCache.set(accountId, { ip, at: Date.now() });
  return ip;
}

/**
 * Record a GPO 100005 ("The user is not logged in") against an account.
 *
 * The whole point is the pair of IPs: session_ip is where the session was
 * established, exit_ip is where we are exiting from *now*. If rejections
 * reliably carry exit_ip != session_ip, proxy rotation is the root cause; if
 * they do not, it is somewhere else (concurrent logins / GPO-side TTL) and the
 * proxy theory can be dropped instead of guessed at.
 *
 * Best-effort throughout: instrumentation must never break a caller.
 */
async function recordSessionRejected(accountId, { bindingId = null, source = null, detail = null } = {}) {
  if (!accountId) return;
  try {
    const [[acc]] = await pool.execute(
      `SELECT gpo_session_ip, gpo_session_token FROM gpo_protocol_accounts WHERE id=? LIMIT 1`,
      [accountId]
    );
    const exitIp = await currentExitIp(accountId);
    await sessionEvents.record({
      accountId,
      bindingId,
      event: 'rejected',
      exitIp,
      sessionIp: acc?.gpo_session_ip || null,
      token: acc?.gpo_session_token || null,
      source: source || 'unknown',
      detail,
    });
  } catch (err) {
    console.warn(`[gpoProtocol] recordSessionRejected account#${accountId} failed: ${err.message}`);
  }
}

/**
 * Build device opts from binding row for passing to gpo-api calls.
 * Merges in proxyUrl so every API call routes through the bound proxy.
 */
function deviceOpts(binding, proxyUrl = null) {
  return {
    deviceId:   binding.gpo_device_id,
    appVersion: binding.gpo_app_version || undefined,
    lat:        binding.gpo_lat         || undefined,
    lng:        binding.gpo_lng         || undefined,
    proxyUrl:   proxyUrl                || undefined,
  };
}

/**
 * Return the cached session for this binding row, or null if it cannot be used.
 * Only reuse a cached token when we actually have a proxy to route through —
 * otherwise the caller must fall through to re-login (which checks a proxy out)
 * rather than let the call go out on the server's direct IP.
 */
function cachedSession(binding, proxyUrl) {
  const proxyRequired = process.env.PROTOCOL_REQUIRE_PROXY !== 'false';
  if (!binding.gpo_session_token || !binding.gpo_session_at) return null;
  if (!proxyUrl && proxyRequired) return null;
  const age = Date.now() - new Date(binding.gpo_session_at).getTime();
  if (age >= SESSION_TTL_MS) return null;
  // cached:true = 复用了现成会话(毫秒级);false = 真的登了一次(秒级)。
  // 分段耗时里这两个必须分开,否则看不出 50 秒到底花在哪。
  return { token: binding.gpo_session_token, opts: deviceOpts(binding, proxyUrl), cached: true };
}

/**
 * Ensure a valid session JWT exists for the binding.
 * Returns { token, opts } ready to pass to API calls.
 *
 * Cached-and-valid sessions return straight away. A cache miss goes through the
 * single-flight + cross-process account lock below, so that N concurrent callers
 * on the same account produce exactly ONE real login and all share its token.
 *
 * @param {object} [meta] {source} — who asked (job / route), recorded in gpo_session_events.
 * SECURITY: mpin is never logged.
 */
async function ensureSession(bindingId, mobileNo, mpin, proxyUrl = null, allowProxyFailover = true, meta = {}) {
  // The proxy-failover recursion below re-enters with allowProxyFailover=false;
  // it is already running inside the winner's critical section and must not wait
  // on its own in-flight promise.
  if (!allowProxyFailover) return _establishSession(bindingId, mobileNo, mpin, proxyUrl, false, meta);

  const binding = await loadBinding(bindingId);
  // meta.force = 「我确实要换一个新会话」。表达成一个意图,而不是先 clearSession
  // 把公共资源毁掉再重建 —— 后者会在**没有锁保护**的窗口里,把别人正在用的会话扔掉。
  // GPO 一个账号只认一个活跃会话,被扔掉的那一方下一个请求就是 100005。
  if (!meta.force) {
    const hit = cachedSession(binding, proxyUrl);
    if (hit) return hit;
  }

  const accountId = binding.protocol_account_id;
  const inflight = _inflightSessionLogins.get(accountId);
  // 已经有人在登了:那个结果本来就是崭新的会话,force 想要的就是它 —— 等它,别再登一次。
  if (inflight) return inflight;

  const p = _coordinatedLogin(binding, bindingId, mobileNo, mpin, proxyUrl, meta)
    .finally(() => { _inflightSessionLogins.delete(accountId); });
  _inflightSessionLogins.set(accountId, p);
  return p;
}

/**
 * Serialise the actual login across processes with the existing per-account DB
 * lock (gateway_account_locks / accountLock.service), then log in.
 *
 * A waiter never logs in "just in case": on every poll it re-reads the account
 * row, and the moment the winner's token lands it returns that instead. Failing
 * to get the lock therefore means "wait and reuse", never "go around it".
 */
async function _coordinatedLogin(binding, bindingId, mobileNo, mpin, proxyUrl, meta) {
  const accountId = binding.protocol_account_id;
  const ref = sessionLockRef(accountId);
  const holder = newLockHolderId();
  const startedAt = Date.now();
  const deadline = startedAt + SESSION_LOCK_WAIT_MS;
  let held = false;
  let waited = false;

  // force 的调用方想要的是「比我这次请求更新的会话」。等锁期间别人刚建好的那个
  // 就满足条件(它比我们开始等的时刻还新),照样复用 —— 别为了"新"再登一次。
  const acceptable = (b) => {
    if (!meta.force) return true;
    if (!b?.gpo_session_at) return false;
    // 会话是在我们开始等之后才建的 → 它比我们要换掉的那个新,拿它就行,别再登一次。
    return new Date(b.gpo_session_at).getTime() >= startedAt;
  };

  for (;;) {
    if (waited) {
      // Someone else may have just finished logging in for this account.
      const fresh = await loadBinding(bindingId).catch(() => null);
      const proxyForWaiter = proxyUrl
        || (await resolveProxyForMobile(mobileNo).catch(() => null))?.url
        || null;
      const hit = fresh && acceptable(fresh) && cachedSession(fresh, proxyForWaiter);
      if (hit) {
        console.log(`[gpoProtocol] account#${accountId} — reusing the session another caller just established`);
        return hit;
      }
    }
    try {
      await accountLock.acquire(ref, holder, SESSION_LOCK_TYPE, meta.source || 'gpoProtocol', SESSION_LOCK_TTL_MIN);
      held = true;
      break;
    } catch (lockErr) {
      if (lockErr.code !== 'ALREADY_LOCKED') {
        // The lock table itself is unavailable. Degrading to an unserialised
        // login is worse than a storm only if it is silent, so say so loudly.
        console.error(`[gpoProtocol] account#${accountId} session lock unavailable (${lockErr.message}) — logging in WITHOUT cross-process serialisation`);
        break;
      }
      waited = true;
      if (Date.now() >= deadline) {
        console.warn(`[gpoProtocol] account#${accountId} waited ${Math.round(SESSION_LOCK_WAIT_MS / 1000)}s for the session lock and no session appeared — proceeding to log in`);
        break;
      }
      await sleep(SESSION_LOCK_POLL_MS);
    }
  }

  try {
    // Re-check once more under the lock: the previous holder may have saved a
    // session between our last poll and our acquire.
    const fresh = await loadBinding(bindingId).catch(() => null);
    const proxyForWaiter = proxyUrl || (waited
      ? (await resolveProxyForMobile(mobileNo).catch(() => null))?.url || null
      : null);
    const hit = fresh && acceptable(fresh) && cachedSession(fresh, proxyForWaiter);
    if (hit) return hit;
    // 换会话这件事本身也被账号锁串行化:先在锁内把旧的清掉,再登。锁外的
    // clearSession 会在别人正用着的时候把会话抽走 —— 那正是要修的形状。
    if (meta.force) {
      console.log(`[gpoProtocol] account#${accountId} — forced session swap (source=${meta.source || 'unknown'}), holding the account lock`);
      await clearSession(accountId).catch(() => {});
    }
    return await _establishSession(bindingId, mobileNo, mpin, proxyUrl, true, meta);
  } finally {
    if (held) await accountLock.release(ref, holder, 'session_established').catch(() => {});
  }
}

/**
 * Perform initDetection + login and cache the new token. Callers must go through
 * ensureSession — this is the critical section, not the entry point.
 */
async function _establishSession(bindingId, mobileNo, mpin, proxyUrl = null, allowProxyFailover = true, meta = {}) {
  const binding = await loadBinding(bindingId);
  let opts      = deviceOpts(binding, proxyUrl);

  if (!meta.force) {
    const hit = cachedSession(binding, proxyUrl);
    if (hit) return hit;
  }

  // About to log in (cache miss): check out a proxy for this account — reuses the
  // proxy it already holds (stable IP within the hold window) or leases a fresh
  // free one whose exit IP is not shared with an online account and not owned by
  // another account. The network-retry recursion (allowProxyFailover=false)
  // already carries a freshly checked-out proxy, so it skips this.
  let loginExitIp = null;
  if (allowProxyFailover) {
    const co = await checkoutProxyForLogin(binding.protocol_account_id).catch((e) => {
      console.warn(`[gpoProtocol] binding#${bindingId} proxy checkout failed: ${e.message}`);
      return null;
    });
    if (co?.proxy?.url) {
      proxyUrl = co.proxy.url;
      opts = deviceOpts(binding, proxyUrl);
    }
    loginExitIp = co?.exit_ip || null;

    // Never log in without a proxy — a direct connection would expose the
    // server's own IP (and, on a contested-IP refusal, correlate accounts).
    // Opt out only in a proxy-less environment via PROTOCOL_REQUIRE_PROXY=false.
    if (!proxyUrl && process.env.PROTOCOL_REQUIRE_PROXY !== 'false') {
      throw new Error(`No usable proxy for account#${binding.protocol_account_id}; refusing to log in without one`);
    }
  }

  // Re-login
  console.log(`[gpoProtocol] binding#${bindingId} — re-login for ${mobileNo}${proxyUrl ? ' via proxy' : ''}`);
  console.log(`[gpoProtocol] device opts: deviceId=${opts.deviceId} appVersion=${opts.appVersion} lat=${opts.lat} lng=${opts.lng}`);

  // initDetection: if GPO returns 100098, STOP here — GPO sends SMS to the mobile
  // number at this point. Do not proceed to login (login's 100098 is a duplicate
  // trigger and causes rate-limiting). Caller must collect OTP then call verifyNewDevice.
  try {
    await gpo.initDetection(mobileNo, opts);
  } catch (detectErr) {
    if (detectErr.body) console.error(`[gpoProtocol] initDetection error body:`, JSON.stringify(detectErr.body));
    if (allowProxyFailover && isProxyNetworkError(detectErr)) {
      const replacement = await failoverProxyForAccount(binding.protocol_account_id, { reason: 'network' }).catch(() => null);
      if (replacement) {
        console.warn(`[gpoProtocol] binding#${bindingId} detection network failure; switched proxy and retrying`);
        return _establishSession(bindingId, mobileNo, mpin, replacement.url, false, meta);
      }
    }
    classifyGpoError(detectErr);
  }

  try {
    const loginData = await gpo.login(mobileNo, mpin, null, opts);
    const token = loginData?.authorization;
    if (!token) throw new Error('Login succeeded but no token returned');

    // Record the exit IP this session is logging in from (dedup basis for other
    // logins). On the network-retry path checkout was skipped, so probe once.
    if (!loginExitIp) {
      loginExitIp = await probeAccountExitIp(binding.protocol_account_id).catch(() => null);
    }
    await saveSession(binding.protocol_account_id, token, loginExitIp);
    // Capture the account tier + full profile from the login response (strip the
    // auth token) for the Account Profile view.
    if (loginData && typeof loginData === 'object') {
      const { authorization, ...profile } = loginData;
      await pool.execute(
        `UPDATE gpo_protocol_accounts SET account_level=?, gpo_profile_json=? WHERE id=?`,
        [loginData.accessLevel || null, JSON.stringify(profile), binding.protocol_account_id]
      ).catch(() => {});
    }
    // Forensics: one row per real login, carrying the exit IP that was actually
    // in effect and who asked for it. Cross-referencing these against the
    // 'rejected' rows is what settles whether 100005 follows an exit-IP change.
    await sessionEvents.recordLogin({
      accountId: binding.protocol_account_id,
      bindingId,
      exitIp: loginExitIp,
      token,
      source: meta.source || 'unknown',
    });
    console.log(`[gpoProtocol] binding#${bindingId} — session refreshed (exit_ip=${loginExitIp || 'unknown'}, source=${meta.source || 'unknown'})`);
    return { token, opts, cached: false };
  } catch (err) {
    if (err.body) console.error(`[gpoProtocol] login error body:`, JSON.stringify(err.body));
    if (allowProxyFailover && isProxyNetworkError(err)) {
      const replacement = await failoverProxyForAccount(binding.protocol_account_id, { reason: 'network' }).catch(() => null);
      if (replacement) {
        console.warn(`[gpoProtocol] binding#${bindingId} login network failure; switched proxy and retrying`);
        return _establishSession(bindingId, mobileNo, mpin, replacement.url, false, meta);
      }
    }
    classifyGpoError(err);
  }
}

// Recover a server-rejected session without any admin action, then prove the
// new token works by reading the official balance before retaining it.
/**
 * 按账号 id 建立/复用会话,返回 { token, opts }。
 * 给"读类"用途(对账订单同步)用:ensureSession 内部会复用未过期的缓存会话,只有真过期才登录。
 */
async function ensureAccountSession(accountId, { source = null } = {}) {
  const [[account]] = await pool.execute(
    `SELECT a.id, a.mobile_no, a.mpin_enc, a.mpin_iv, a.mpin_tag, b.id AS binding_id
       FROM gpo_protocol_accounts a
       JOIN cloud_phone_bindings b
         ON b.protocol_account_id=a.id AND b.status='active' AND b.gpo_device_id IS NOT NULL
      WHERE a.id=? ORDER BY b.id ASC LIMIT 1`,
    [accountId]
  );
  if (!account?.binding_id) throw new Error(`Account ${accountId} has no active protocol device binding`);
  if (!account.mpin_enc)    throw new Error(`Account ${accountId} has no stored MPIN`);
  let mpin;
  try { mpin = vault.decrypt(account.mpin_enc, account.mpin_iv, account.mpin_tag)?.mpin; }
  catch { throw new Error(`Account ${accountId} MPIN cannot be decrypted`); }
  if (!mpin) throw new Error(`Account ${accountId} has no usable MPIN`);
  const proxy = await resolveProxyForMobile(account.mobile_no).catch(() => null);
  return ensureSession(account.binding_id, account.mobile_no, mpin, proxy?.url || null, true, { source: source || 'ensureAccountSession' });
}

async function reloginAndRefreshBalance(accountId) {
  const [[account]] = await pool.execute(
    `SELECT a.id, a.mobile_no, a.mpin_enc, a.mpin_iv, a.mpin_tag, b.id AS binding_id
       FROM gpo_protocol_accounts a
       JOIN cloud_phone_bindings b
         ON b.protocol_account_id=a.id AND b.status='active' AND b.gpo_device_id IS NOT NULL
      WHERE a.id=?
      ORDER BY b.id ASC
      LIMIT 1`,
    [accountId]
  );
  if (!account?.binding_id) throw new Error(`Account ${accountId} has no active protocol device binding`);
  if (!account.mpin_enc) throw new Error(`Account ${accountId} has no stored MPIN`);

  let mpin;
  try { mpin = vault.decrypt(account.mpin_enc, account.mpin_iv, account.mpin_tag)?.mpin; }
  catch { throw new Error(`Account ${accountId} MPIN cannot be decrypted`); }
  if (!mpin) throw new Error(`Account ${accountId} has no usable MPIN`);

  let proxy = await resolveProxyForMobile(account.mobile_no).catch(() => null);
  // 循环顶部原来有一次**无条件** clearSession:什么错都还没发生就先把会话扔了,
  // 而那个会话可能完全健康、**而且正被别人用着**(代收 /start 就夹在中间)。
  // 这个作业 60 秒一轮,于是客户等着的那 50 秒里会话被换了两次。
  //
  // 单飞(#45)挡不住这个:它让 N 个调用方共用一次登录,前提是**那个会话还在**;
  // 它管不住有人主动把大家正在用的会话扔掉。
  //
  // 现在交给 ensureSession 自己判断:有效就复用(它本来就会),无效才登。
  // catch 里 sessionRejected 那次清保留 —— 那是**有证据**的清。
  for (let attempt = 0; attempt < 3; attempt++) {
    try {
      const { token, opts } = await ensureSession(account.binding_id, account.mobile_no, mpin, proxy?.url || null, true, { source: 'reloginAndRefreshBalance' });
      const data = await gpo.getBalance(token, opts);
      const value = data?.creditsBalance ?? data?.credits ?? data?.balance ?? data?.availableBalance;
      if (value == null || Number.isNaN(Number(value))) throw new Error('GPO balance response has no numeric balance');
      await pool.execute(
        `UPDATE gpo_protocol_accounts SET last_real_balance=?, last_balance_at=NOW(), updated_at=NOW() WHERE id=?`,
        [Number(value), accountId]
      );
      return Number(value);
    } catch (err) {
      const networkError = isProxyNetworkError(err);
      const sessionRejected = isSessionRejected(err);
      // 唯一一处清会话,而且**要有证据**:GPO 亲口说了 100005 才清。
      // 网络抖动、余额字段格式不对这些都不该动会话 —— 它可能正被一笔代收用着,
      // 清掉就等于替别人制造一次 100005。(原来最后那次无条件清就是这个毛病。)
      if (sessionRejected) {
        await recordSessionRejected(accountId,
          { bindingId: account.binding_id, source: 'reloginAndRefreshBalance', detail: err.message });
        await clearSession(accountId).catch(() => {});
      }
      if (sessionRejected && attempt < 2) {
        console.warn(`[gpoProtocol] account#${accountId} balance refresh session rejected; re-login retry`);
        continue;
      }
      if (attempt < 2 && networkError) {
        const replacement = await failoverProxyForAccount(accountId, { reason: 'network' }).catch(() => null);
        if (replacement) {
          proxy = replacement;
          console.warn(`[gpoProtocol] account#${accountId} balance refresh network failure; switched proxy and retrying`);
          continue;
        }
      }
      throw err;
    }
  }
}

// ── Order execution ───────────────────────────────────────────────────────────

/**
 * Verify the receiver's GCash wallet is active and eligible.
 * Returns { customerId } where customerId comes from recentCustomers in the response.
 * customerId is required by submitOrder (verified via jadx decompilation 2026-05-24).
 */
async function checkReceiver(token, receiverMobile, opts) {
  try {
    const res = await gpo.checkCustomerStatus(receiverMobile, token, opts);
    // Server returns code != 0 or specific flags for invalid receivers
    if (res && (res.code !== undefined) && Number(res.code) !== 0) {
      throw new GpoProtocolError(ERR.RECEIVER_INVALID, `Receiver ${receiverMobile} not eligible: ${res.message || res.code}`);
    }
    // recentCustomers is an ARRAY (GPO Max reads [0].customerId).
    const rc = res?.recentCustomers;
    const customerId = (Array.isArray(rc) ? rc[0]?.customerId : rc?.customerId) ?? null;
    return { customerId };
  } catch (err) {
    if (err instanceof GpoProtocolError) throw err;
    const msg = err?.body?.message || err.message;
    if (String(msg).toLowerCase().includes('customer') || err?.body?.code === 400) {
      throw new GpoProtocolError(ERR.RECEIVER_INVALID, `Receiver check failed: ${msg}`);
    }
    classifyGpoError(err);
  }
}

/**
 * Submit the Pa-Cash In order to GPO.
 * Field names verified via jadx APK decompilation (2026-05-24):
 *   classes2.dex strings: mobileNum, amount, accountName, idType, idNumber, serviceType, customerId
 *   submitOrder(int=6, mobile, amount, idNumber, idType, accountName, customerId) call site in nCYu53.java
 *   customerId = receiver's customerId from checkCustomerStatus response (recentCustomers.customerId)
 *   serviceType = "6" (GCash Pa-Cash In service code)
 *   idType/idNumber = AMLA fields, send empty for automated payout
 *
 * Returns the order number (orderNo) to poll for status.
 */
async function submitOrder(token, task, opts, customerId = null) {
  // Pa-Cash In (代付) order body — EXACT shape captured from the live app's request
  // (heap dump of a successful order, 2026-06-14, orderNo 2614-B199-83BE-6043):
  //   {"payType":"1","money":"100","itemCode":"","customerId":"0","skusId":"",
  //    "secondField":"wayne","accountNumber":"09171709638","type":"4",
  //    "customerMobile":"09171709638","productName":"GCASH"}
  // Notes: receiver mobile goes in accountNumber + customerMobile (NO firstField!);
  // money = cash-in amount as a plain string (server adds the convenience fee);
  // type "4" = Pa-Cash In; itemCode/skusId empty; customerId "0" when not a recent customer.
  const orderBody = {
    payType:        '1',                               // GCash
    money:          String(Number(task.amount)),       // e.g. "100"
    itemCode:       '',
    customerId:     customerId != null ? String(customerId) : '0',
    skusId:         '',
    secondField:    task.payout_account_name || '',    // receiver account name
    accountNumber:  task.payout_account_no,            // receiver 11-digit mobile
    type:           '4',                               // Pa-Cash In
    customerMobile: task.payout_account_no,
    productName:    'GCASH',
  };

  let res;
  try {
    res = await gpo.submitOrder(token, orderBody, opts);
  } catch (err) {
    if (err instanceof GpoProtocolError) throw err;
    const msg = err?.body?.message || err.message;
    const code = err?.body?.code;
    if (String(msg).toLowerCase().includes('balance') || String(msg).toLowerCase().includes('credit')) {
      throw new GpoProtocolError(ERR.INSUFFICIENT_BALANCE, `GPO balance insufficient: ${msg}`, code);
    }
    classifyGpoError(err);
  }

  const orderNo = res?.orderNo || res?.order_no || res?.id;
  if (!orderNo) {
    throw new GpoProtocolError(ERR.ORDER_FAILED, `Submit order succeeded but no orderNo in response: ${JSON.stringify(res).slice(0, 200)}`);
  }
  // Return the full response — Pa-Cash In submit usually carries the terminal status
  // (status:"Completed") synchronously, so executeTask can skip polling.
  return { orderNo, orderData: res };
}

/**
 * Classify a GPO order payload's status.
 * Returns { status:'success', ... } if completed, throws ORDER_FAILED if failed,
 * or null if still pending/unknown (caller should poll).
 */
function classifyOrderStatus(orderData, orderNo) {
  const st = orderData?.status ?? orderData?.orderStatus;
  const stNum = Number(st);
  const stStr = String(st || '').toLowerCase();
  if (stNum === 1 || stStr === 'success' || stStr === 'completed' || stStr === 'done') {
    return { status: 'success', message: `Order ${orderNo} completed`, orderData };
  }
  if (stNum === 2 || stStr === 'failed' || stStr === 'cancelled' || stStr === 'error' || stStr === 'fail') {
    const reason = orderData?.remark || orderData?.message || `Order ${orderNo} failed`;
    throw new GpoProtocolError(ERR.ORDER_FAILED, reason);
  }
  return null; // pending / unknown
}

/**
 * Resolve an ambiguous 'fetch failed' during order submit: the response was
 * lost so we don't know if GPO created the order. Re-fetch the account's recent
 * order list and match by receiver + amount + recency to find out — far safer
 * than routing to manual (where a human retry could double-pay an order that
 * actually succeeded upstream).
 *
 * @returns {Promise<{matched:boolean, status?:'success'|'failed'|'processing', order?:object}>}
 */
async function verifyOrderViaOrderList(token, task, opts) {
  const acctOrders = require('./gpoAccountOrders.service'); // lazy require avoids any load cycle
  const wantAcct = String(task.payout_account_no || '').replace(/\D/g, '');
  const wantAmt  = Number(task.amount);
  if (!wantAcct || !(wantAmt > 0)) return { matched: false };

  const data = await gpo.getOrders(token, undefined, opts); // may throw → caller falls back to manual
  const list = acctOrders.extractList(data);
  const windowMs = Number(process.env.GPO_VERIFY_WINDOW_MINUTES || 15) * 60 * 1000;
  const cutoff = Date.now() - windowMs;

  let best = null;
  for (const o of list) {
    const n = acctOrders.normalize(o);
    if (!n) continue;
    const acct = String(n.receiver_no || '').replace(/\D/g, '');
    if (!acct || acct !== wantAcct) continue;
    if (!(Math.abs(Number(n.amount) - wantAmt) < 0.01)) continue;
    const t = n.order_at ? new Date(n.order_at).getTime() : NaN;
    if (!Number.isFinite(t) || t < cutoff) continue; // require a recent timestamp to be sure it's this attempt
    if (!best || t > best._t) { best = n; best._t = t; }
  }
  if (!best) return { matched: false };
  return { matched: true, status: acctOrders.mapGpoStatus(best.status), order: best };
}

/**
 * Poll GET /vj-service/rf/ecOrder/{orderNo} until the order reaches a terminal state.
 * Fallback only — the submit response normally already carries the final status.
 * Returns { status: 'success'|'failed', message, orderData }.
 */
async function pollOrderStatus(token, orderNo, opts) {
  for (let i = 0; i < POLL_MAX_ATTEMPTS; i++) {
    await new Promise(r => setTimeout(r, POLL_INTERVAL_MS));

    let orderData;
    try {
      orderData = await gpo.getOrderStatus(token, orderNo, opts);
    } catch (err) {
      if (err instanceof GpoProtocolError) throw err;
      classifyGpoError(err);
    }

    const result = classifyOrderStatus(orderData, orderNo);
    if (result) return result;
    const st = orderData?.status ?? orderData?.orderStatus;
    console.log(`[gpoProtocol] order ${orderNo} status=${st} (attempt ${i + 1}/${POLL_MAX_ATTEMPTS})`);
  }

  throw new GpoProtocolError(ERR.POLL_TIMEOUT, `Order ${orderNo} did not complete after ${POLL_MAX_ATTEMPTS} polls`);
}

// ── Main entry point ──────────────────────────────────────────────────────────

/**
 * Execute a full payout task via GPO Direct API.
 * Called by geelarkWorker when binding has gpo_device_id set.
 *
 * @param {object}      binding   row from cloud_phone_bindings (must have gpo_device_id, gpo_login_mobile)
 * @param {object}      task      row from gateway_payout_tasks
 * @param {string}      mpin      NEVER log this value
 * @param {string|null} proxyUrl  bound proxy URL for this account (e.g. "http://user:pass@host:port")
 * @returns {{ status: 'success'|'manual', message: string, orderNo?: string }}
 */
async function executeTask(binding, task, mpin, proxyUrl = null) {
  const bindingId  = binding.id;
  const mobileNo   = binding.gpo_login_mobile;

  if (!mobileNo) {
    return { status: 'manual', message: `Binding ${bindingId} has no gpo_login_mobile configured` };
  }

  // Feature flag guard
  if (!(await flags.isProtocolModeEnabled())) {
    return { status: 'manual', message: 'Protocol mode is disabled (PROTOCOL_MODE_ENABLED=false)' };
  }

  // Account whitelist check
  const allowed = flags.PROTOCOL_ALLOWED_ACCOUNTS;
  if (allowed.length > 0 && !allowed.includes(mobileNo)) {
    return { status: 'manual', message: `Account ${mobileNo} is not in PROTOCOL_ALLOWED_ACCOUNTS whitelist` };
  }

  // Dry-run guard
  if (await flags.isProtocolDryRun()) {
    console.log(`[gpoProtocol] DRY RUN — task#${task.id} would submit to ${mobileNo} → ${task.payout_account_no} ₱${task.amount}`);
    return { status: 'manual', message: 'Dry run mode — order not submitted (PROTOCOL_DRY_RUN=true)' };
  }

  const receiverRef = task.payout_account_no;
  let token, opts;
  let currentProxyUrl = proxyUrl || null;
  // 提到循环外:外层 catch 要靠它判断「这次失败发生在提交出款之前还是之后」。
  // 提交之前 = GPO 侧不可能有这笔单 = 退回队列安全;提交之后一律不许退。
  let phase = 'session';

  // Acquire exclusive account lock — prevents concurrent protocol + manual on same receiver
  try {
    await accountLock.acquire(receiverRef, task.id, 'protocol_processing', mobileNo);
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
    // GPO may invalidate a cached session between login and the next API call.
    // Retry the full pre-submit flow after a fresh login, while retaining the
    // receiver lock. Never retry uncertain order submission errors here.
    for (let sessionAttempt = 0; sessionAttempt < 3; sessionAttempt++) {
      phase = 'session';
      try {
        // Step 1: get valid session (routed through bound proxy)
        ({ token, opts } = await ensureSession(bindingId, mobileNo, mpin, currentProxyUrl, true, { source: `payout:task#${task.id}` }));
        currentProxyUrl = opts?.proxyUrl || currentProxyUrl;

        // Step 1b: resolve the receiver name. If the merchant didn't supply one,
        // reuse the name already stored for this receiver, else generate a random
        // Filipino name (persisted via finalizeSuccess → upsertReceiverAccount).
        if (!task.payout_account_name) {
          const [[rcv]] = await pool.execute(
            `SELECT account_name FROM gateway_receiver_accounts
              WHERE account_no=? AND account_name IS NOT NULL AND account_name<>'' LIMIT 1`,
            [receiverRef]
          );
          task.payout_account_name = rcv?.account_name || randomFilipinoName();
          console.log(`[gpoProtocol] task#${task.id} — receiver name resolved: ${task.payout_account_name}`);
        }

        // Step 2: verify receiver and get customerId.
        // checkCustomerStatus is best-effort: the 北斗 capture (2026-01-23) proves the
        // order path does NOT require customerId, so a failed/unsupported receiver check
        // must not abort the payout. Only a session expiry is fatal here (forces re-login);
        // any other error degrades to customerId=null and we proceed to submitOrder.
        console.log(`[gpoProtocol] task#${task.id} — checking receiver ${receiverRef}`);
        phase = 'receiver_check';
        let customerId = null;
        try {
          ({ customerId } = await checkReceiver(token, receiverRef, opts));
        } catch (chkErr) {
          if (chkErr instanceof GpoProtocolError && chkErr.code === ERR.SESSION_EXPIRED) throw chkErr;
          if (isProxyNetworkError(chkErr)) throw chkErr;
          console.warn(`[gpoProtocol] task#${task.id} — checkReceiver degraded (continuing without customerId): ${chkErr.message}`);
        }

        // Step 3: submit order
        console.log(`[gpoProtocol] task#${task.id} — submitting order (customerId=${customerId})`);
        phase = 'submit';
        let orderNo, orderData;
        try {
          ({ orderNo, orderData } = await submitOrder(token, task, opts, customerId));
          console.log(`[gpoProtocol] task#${task.id} — order submitted: ${orderNo} (status=${orderData?.status})`);
        } catch (submitErr) {
          // Only a network 'fetch failed' is ambiguous (order may or may not have
          // landed). Business rejections were already classified inside submitOrder.
          if (!isProxyNetworkError(submitErr)) throw submitErr;
          console.warn(`[gpoProtocol] task#${task.id} — submit network error; switching to a working proxy to verify the order: ${submitErr.message}`);
          // The proxy that carried the submit lost the response — re-querying through
          // it would just fail again. Fail over to a fresh proxy and re-login on it,
          // then verify whether the order actually landed upstream. token/opts are
          // updated so the success/processing path below polls through the good proxy.
          let vToken = token, vOpts = opts;
          const vRep = await failoverProxyForAccount(binding.protocol_account_id, { reason: 'network' }).catch(() => null);
          if (vRep?.url) {
            currentProxyUrl = vRep.url;
            await clearSession(binding.protocol_account_id).catch(() => {});
            try {
              const s = await ensureSession(bindingId, mobileNo, mpin, vRep.url);
              vToken = s.token; vOpts = s.opts; token = s.token; opts = s.opts;
            } catch (reErr) {
              console.warn(`[gpoProtocol] task#${task.id} — re-login on new proxy failed; verifying best-effort: ${reErr.message}`);
              vOpts = deviceOpts(binding, vRep.url);
            }
          }
          const verified = await verifyOrderViaOrderList(vToken, task, vOpts).catch((e) => {
            console.warn(`[gpoProtocol] task#${task.id} — verify re-fetch failed even on the new proxy: ${e.message}`);
            return null;
          });
          // Couldn't re-fetch → still uncertain → let it go to manual (safe).
          if (!verified) throw submitErr;
          // Re-fetch succeeded and did not find a matching recent order. In
          // that specific case only, it is safe to rotate the proxy and retry
          // instead of sending the task to manual.
          if (!verified.matched) {
            submitErr.safeToRetryAfterVerify = true;
            throw submitErr;
          }
          console.warn(`[gpoProtocol] task#${task.id} — matched upstream order ${verified.order.order_no} (status=${verified.status})`);
          if (verified.status === 'failed') {
            throw new GpoProtocolError(ERR.ORDER_FAILED, `Order failed (confirmed via re-fetch): ${verified.order.order_no}`);
          }
          // success or still-processing: adopt the matched orderNo and let the
          // status classification / poll below finish resolving it.
          orderNo   = verified.order.order_no;
          orderData = verified.status === 'success' ? { status: 'success', orderNo, ...verified.order } : null;
        }

        // Step 4: the submit response normally carries the terminal status synchronously
        // (Pa-Cash In returns status:"Completed"). Use it directly; only poll if still pending.
        phase = 'poll';
        const result = classifyOrderStatus(orderData, orderNo)
                     || await pollOrderStatus(token, orderNo, opts);

        // Step 5: Keep the GPO session cached for subsequent tasks to speed up execution
        // and reduce login frequency.
        await accountLock.release(receiverRef, task.id, 'completed');

        // 熔断计数清零(半开 → 关闭),失败 N 次后第一笔成功会记录恢复
        breaker.recordSuccess(binding.protocol_account_id).catch(() => {});
        // 一笔真的出款成功 = 上游活过来了。这是最硬的恢复信号。
        upstreamOutage.noteSuccess().catch(() => {});
        return { status: 'success', message: result.message, orderNo, orderData: result.orderData };
      } catch (err) {
        // 熔断计数:只记超时 / 100005,每次尝试都算(连续 3 次即熔断,不管是不是同一笔单)
        const breakerReason = breaker.classify(err);
        if (breakerReason) await breaker.recordFailure(binding.protocol_account_id, breakerReason, `task#${task.id} ${phase}`).catch(() => {});
        // 上游自己说它不可用 → 喂给全局判定层。它按「几个不同账号中招」判是不是
        // GPO 整体故障,并且**一次故障只发一条**告警。exit_ip 一起记:8 个账号 8 个
        // 不同出口同时中招,才证明这不是我们某个 IP 被封。
        if (breakerReason === 'upstream_unavailable') {
          const exitIp = await currentExitIp(binding.protocol_account_id).catch(() => null);
          await upstreamOutage.recordFailure({
            accountId: binding.protocol_account_id,
            taskId: task.id,
            exitIp,
            code: err?.body?.code ?? err?.gpoCode ?? null,
            detail: `${phase}: ${err.message}`,
          }).catch(() => {});
        }
        const canRetrySession = err instanceof GpoProtocolError
          && err.code === ERR.SESSION_EXPIRED
          && sessionAttempt < 2;
        if (canRetrySession) {
          console.warn(`[gpoProtocol] task#${task.id} — session expired; clearing and re-logging in (attempt ${sessionAttempt + 2}/3)`);
          if (isSessionRejected(err)) {
            await recordSessionRejected(binding.protocol_account_id,
              { bindingId, source: `payout:task#${task.id}:${phase}`, detail: err.message });
          }
          await clearSession(binding.protocol_account_id).catch(() => {});
          continue;
        }

        const canSwitchProxy = isProxyNetworkError(err)
          && (phase === 'session' || phase === 'receiver_check' || (phase === 'submit' && err.safeToRetryAfterVerify))
          && sessionAttempt < 2;
        if (canSwitchProxy) {
          const replacement = await failoverProxyForAccount(binding.protocol_account_id, { reason: 'network' }).catch(() => null);
          if (replacement?.url) {
            currentProxyUrl = replacement.url;
            console.warn(`[gpoProtocol] task#${task.id} — ${phase} network failure; switched proxy and retrying (attempt ${sessionAttempt + 2}/3)`);
            await clearSession(binding.protocol_account_id).catch(() => {});
            continue;
          }
        }

        throw err;
      }
    }

  } catch (err) {
    await accountLock.release(receiverRef, task.id, err.message || 'error').catch(() => {});

    if (err instanceof GpoProtocolError) {
      console.warn(`[gpoProtocol] task#${task.id} — ${err.code}: ${err.message}`);
      const raw = err.body ? ` | GPO Raw: ${typeof err.body === 'object' ? JSON.stringify(err.body) : err.body}` : '';

      if (err.code === ERR.SESSION_EXPIRED) {
        if (isSessionRejected(err)) {
          await recordSessionRejected(binding.protocol_account_id,
            { bindingId, source: `payout:task#${task.id}`, detail: err.message });
        }
        await clearSession(binding.protocol_account_id).catch(() => {});
        return { status: 'manual', message: `GPO session error (auto-cleared): ${err.message}${raw}` };
      }
      if (err.code === ERR.NEW_DEVICE_REQUIRED) {
        return { status: 'manual', message: `[CRITICAL] GPO rejected deviceId: ${err.message}. Re-extract device params.${raw}` };
      }
      if (err.code === ERR.INSUFFICIENT_BALANCE) {
        return { status: 'manual', message: `GPO balance insufficient: ${err.message}${raw}` };
      }
      if (err.code === ERR.RECEIVER_INVALID) {
        // Bad/unregistered recipient — permanent. Auto-fail with a clean
        // merchant-facing remark; the raw GPO detail is kept in `detail`
        // (logged to the task timeline) for later error collection.
        return {
          status:  'failed',
          message: '账号不存在 / Recipient GCash account not registered',
          detail:  `Receiver invalid${err.gpoCode != null ? ` (${err.gpoCode})` : ''}: ${err.message}${raw}`,
        };
      }
      if (err.code === ERR.RECEIVER_CAPACITY) {
        return {
          status:  'failed',
          message: '收款钱包容量已满 / Receiver wallet capacity exceeded',
          detail:  `Receiver wallet capacity exceeded${err.gpoCode != null ? ` (${err.gpoCode})` : ''}: ${err.message}${raw}`,
        };
      }
      if (err.code === ERR.ORDER_FAILED) {
        return { status: 'failed', message: `${err.message}${raw}` };
      }
      if (err.code === ERR.POLL_TIMEOUT) {
        return { status: 'manual', message: `${err.message}${raw}` };
      }
      if (err.code === ERR.UPSTREAM_UNAVAILABLE) {
        // 上游说"我暂时不可用,请稍后再试" —— 这是**环境**的临时状态,不是这一单的结局。
        //
        // 提交出款**之前**失败(session / receiver_check 两个阶段):GPO 侧根本不知道
        // 这笔单存在,provider_order_id 必为空,退回队列等下一轮是安全的。
        // 交给 worker 做退避重试,而不是烧成人工单 —— 上游打个盹,派出去多少烧多少,
        // 没有上限(2026-09-07 21:07,只烧了 3 笔纯粹因为当时队列几乎是空的)。
        if (phase === 'session' || phase === 'receiver_check') {
          return {
            status:  'upstream_retry',
            message: `GPO 上游暂时不可用(${phase} 阶段,未向 GPO 提交): ${err.message}${raw}`,
          };
        }
        // 提交之后:可能已经有在途订单,退回就是双付风险。照旧转人工。
        return {
          status:  'manual',
          message: `GPO 上游通道暂时不可用（非本系统故障，恢复后可原单重试）: ${err.message}${raw}`,
        };
      }
      return { status: 'manual', message: `${err.message}${raw}` };
    }

    console.error(`[gpoProtocol] task#${task.id} unexpected error:`, err.message);
    const raw = err.body ? ` | GPO Raw: ${typeof err.body === 'object' ? JSON.stringify(err.body) : err.body}` : '';
    return { status: 'manual', message: `Protocol error: ${err.message}${raw}` };
  }
}

/**
 * Verify OTP code to register a new device with GPO.
 * Call this after a 100098 "New device login" response — GPO will have sent an SMS OTP.
 * On success, the deviceId is registered and future logins will work normally.
 */
async function verifyNewDevice(bindingId, mobileNo, code, proxyUrl = null) {
  const binding = await loadBinding(bindingId);
  const opts    = deviceOpts(binding, proxyUrl);
  return gpo.codeVerify(mobileNo, code, null, opts);
}

module.exports = {
  executeTask,
  ensureSession,
  ensureAccountSession,
  reloginAndRefreshBalance,
  verifyNewDevice,
  clearSession,
  recordSessionRejected,
  isSessionRejected,
  isUpstreamUnavailable,
  isProxyNetworkError,
  GpoProtocolError,
  ERR,
};
