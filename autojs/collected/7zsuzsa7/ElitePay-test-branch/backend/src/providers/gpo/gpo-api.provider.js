'use strict';

const tls            = require('tls');
const { SocksClient } = require('socks');

// Lazy-load undici — ProxyAgent/Agent only needed when a proxyUrl is supplied.
let _ProxyAgent = null;
let _Agent      = null;
function getProxyAgent() {
  if (!_ProxyAgent) _ProxyAgent = require('undici').ProxyAgent;
  return _ProxyAgent;
}
function getAgent() {
  if (!_Agent) _Agent = require('undici').Agent;
  return _Agent;
}

/**
 * GPO (GCash Pera Outlet) HTTP API provider.
 *
 * Implements the same HTTP calls as the GPO Android app (com.vj.gcashperaoutlet)
 * by replicating the OkHttp interceptor headers including API-Signature.
 *
 * All header names verified via Frida runtime capture on 2026-05-23:
 *   POST /vj-member/rfd/init/detection    → phone number detection
 *   POST /vj-member/rfd/login             → loginByPwd()
 *   POST /vj-service/rf/homepage/searchCredits  → balance
 *   POST /vj-service/rf/ecOrder/myKitaOrders    → orders
 *   POST /vj-service/rf/ecOrder/order           → submitOrder
 *   POST /vj-service/rf/ecOrder/customerTransaction → customerTransaction
 *   POST /vj-member/rfd/logout            → logout()
 */

const { computeSignature } = require('./gpo-signature');

// ── 并发上限 + 耗时统计 ────────────────────────────────────────────────────────
// 为什么:2026-09-05 几十个 GPO 请求各挂 55 秒堆在一个进程里把服务拖死。同时在途的 GPO 请求数
// 封顶(GPO_MAX_INFLIGHT,默认 30);超过上限的请求最多等 GPO_INFLIGHT_WAIT_MS(默认 10s)拿不到名额就
// 直接失败——失败是 preSend(请求从未发出),对动钱操作也安全,不会出现"钱出了不知道"。
// 耗时统计给"55s 超时能不能收紧"提供数据(见 getStats / 后台 scheduler-status),不拍脑袋改。
const MAX_INFLIGHT     = Math.max(1, Number(process.env.GPO_MAX_INFLIGHT) || 30);
const INFLIGHT_WAIT_MS = Number(process.env.GPO_INFLIGHT_WAIT_MS) >= 0 ? Number(process.env.GPO_INFLIGHT_WAIT_MS) : 10_000;
let _inflight = 0;
const _waiters = [];   // resolve 函数队列(FIFO)
const _stats = new Map();  // path → { count, timeouts, busy, durations:[最近 200 个 ms] }

function _acquireSlot(path) {
  if (_inflight < MAX_INFLIGHT) { _inflight += 1; return Promise.resolve(); }
  return new Promise((resolve, reject) => {
    const w = { resolve: () => { _inflight += 1; resolve(); }, reject };
    _waiters.push(w);
    const t = setTimeout(() => {
      const i = _waiters.indexOf(w);
      if (i >= 0) _waiters.splice(i, 1);
      _bump(path, 'busy');
      const e = new Error(`GPO API ${path}: fetch failed — GPO_BUSY ${_inflight} requests in flight (cap ${MAX_INFLIGHT}), gave up after ${INFLIGHT_WAIT_MS}ms`);
      e.code = 'GPO_BUSY'; e.connFailed = true; e.preSend = true; e.busy = true;
      reject(e);
    }, INFLIGHT_WAIT_MS);
    w.resolve = () => { clearTimeout(t); _inflight += 1; resolve(); };
  });
}
function _releaseSlot() {
  _inflight = Math.max(0, _inflight - 1);
  const next = _waiters.shift();
  if (next) next.resolve();
}
function _bump(path, kind, ms) {
  let st = _stats.get(path);
  if (!st) { st = { count: 0, timeouts: 0, busy: 0, durations: [] }; _stats.set(path, st); }
  if (kind === 'done') { st.count += 1; st.durations.push(ms); if (st.durations.length > 200) st.durations.shift(); }
  else if (kind === 'timeout') { st.count += 1; st.timeouts += 1; }
  else if (kind === 'busy') st.busy += 1;
}
function _pct(arr, p) { if (!arr.length) return null; const a = [...arr].sort((x, y) => x - y); return a[Math.min(a.length - 1, Math.floor(p * a.length))]; }
function getStats() {
  const paths = {};
  for (const [path, st] of _stats) {
    paths[path] = { count: st.count, timeouts: st.timeouts, busy: st.busy,
      p50_ms: _pct(st.durations, 0.5), p95_ms: _pct(st.durations, 0.95), max_ms: _pct(st.durations, 1) };
  }
  return { inflight: _inflight, waiting: _waiters.length, max_inflight: MAX_INFLIGHT, paths };
}

const BASE_URL = process.env.GPO_API_BASE || 'https://mobapigw.ecpayretailstores.com';
const APP_VERSION = process.env.GPO_APP_VERSION || '1.0.7';
const PACKAGE_NAME = process.env.GPO_PACKAGE_NAME || 'com.vj.gcashperaoutlet';
const DEVICE_ID = process.env.GPO_DEVICE_ID || 'a1b2c3d4e5f60000';
const MOBILE_PLATFORM = process.env.GPO_MOBILE_PLATFORM || 'android';

// Header names verified from live capture on 2026-05-23.
const HDR = {
  SIGNATURE:       'API-Signature',     // xfp => "API-Signature"     ✓ verified
  MOBILE_PLATFORM: 'Mobile-Platform',   // xfL => "Mobile-Platform"   ✓ verified
  DEVICE_ID:       'deviceId',          // xfK => "deviceId"          ✓ verified
  APP_VERSION:     'appVersion',        // xf6 => "appVersion"        ✓ verified
  PACKAGE_NAME:    'Package-Name',      // xfe => "Package-Name"      ✓ verified
  AUTHORIZATION:   'authorization',     // xfH => "authorization"     ✓ verified
  CONTENT_TYPE:    'Content-Type',      // xfr => "Content-Type"      ✓ verified
  LAT:             'lat',               // xfw => "lat"               ✓ verified
  LNG:             'long',              // xfo => "long"              ✓ verified
};

// Lat/lng values sent in every request (captured: 14.5971 / 120.9798 = Manila area)
const GPO_LAT = process.env.GPO_LAT || '0.0';
const GPO_LNG = process.env.GPO_LNG || '0.0';

/**
 * Build the shared headers for a GPO API request.
 * opts can override per-binding device params: { deviceId, appVersion, lat, lng }
 */
function buildHeaders(url, bodyStr, token, opts = {}) {
  const authHeader = token || null;
  const sig = computeSignature(url, authHeader, bodyStr);
  const headers = {
    [HDR.MOBILE_PLATFORM]: MOBILE_PLATFORM,
    [HDR.APP_VERSION]:     opts.appVersion || APP_VERSION,
    [HDR.DEVICE_ID]:       opts.deviceId   || DEVICE_ID,
    [HDR.SIGNATURE]:       sig,
    [HDR.PACKAGE_NAME]:    PACKAGE_NAME,
    [HDR.LAT]:             opts.lat        || GPO_LAT,
    [HDR.LNG]:             opts.lng        || GPO_LNG,
    Accept:                'application/json',
  };
  if (authHeader) headers[HDR.AUTHORIZATION] = authHeader;
  return { headers, authHeader };
}

/**
 * Build a fetch dispatcher for the given proxy URL, or undefined if none.
 * HTTP/HTTPS proxies → undici ProxyAgent (HTTP CONNECT tunnel).
 * SOCKS5 proxies     → SocksProxyAgent (node http.Agent, used via undici connector).
 */
function buildDispatcher(proxyUrl) {
  if (!proxyUrl) return undefined;

  if (proxyUrl.startsWith('socks')) {
    // SOCKS5: build an undici Agent with a custom connect that tunnels via socks package.
    // undici ProxyAgent only handles HTTP CONNECT proxies (http:// uri), so we bypass it.
    const u = new URL(proxyUrl);
    const proxyHost = u.hostname;
    const proxyPort = Number(u.port);
    const username  = u.username ? decodeURIComponent(u.username) : undefined;
    const password  = u.password ? decodeURIComponent(u.password) : undefined;

    const Agent = getAgent();
    return new Agent({
      connect: async (options, callback) => {
        try {
          const destPort = Number(options.port) || (options.protocol === 'https:' ? 443 : 80);
          const { socket: rawSocket } = await SocksClient.createConnection({
            proxy: {
              host: proxyHost, port: proxyPort, type: 5,
              ...(username ? { userId: username, password: password || '' } : {}),
            },
            command: 'connect',
            destination: { host: options.host, port: destPort },
          });

          // For HTTPS destinations, wrap the tunnel in TLS.
          // undici's custom connect must return a ready TLS socket for https: requests.
          if (options.protocol === 'https:' || destPort === 443) {
            const tlsSocket = tls.connect({
              socket: rawSocket,
              servername: options.servername || options.host,
              rejectUnauthorized: options.rejectUnauthorized !== false,
            });
            tlsSocket.once('secureConnect', () => callback(null, tlsSocket));
            tlsSocket.once('error', callback);
          } else {
            rawSocket.setKeepAlive(true);
            callback(null, rawSocket);
          }
        } catch (err) {
          callback(err);
        }
      },
    });
  }

  return new (getProxyAgent())(proxyUrl);
}

/**
 * POST to the GPO API with all required headers.
 * @param {string}      path   e.g. "/vj-member/rfd/login"
 * @param {object|null} body   JSON body; pass null for no-body endpoints (balance, logout)
 * @param {string|null} token  JWT token (raw — no "Bearer " prefix, verified from live capture)
 * @param {object}      opts   optional per-binding overrides: { deviceId, appVersion, lat, lng, proxyUrl }
 * @returns {Promise<object>} parsed JSON response body
 */
// Per-request timeout — without it undici waits up to 5 minutes on a dead
// proxy/upstream, which surfaces as nginx 504s for admin-triggered calls.
function requestTimeoutMs(opts) {
  return Number(opts.timeoutMs || process.env.GPO_HTTP_TIMEOUT_MS || 30_000);
}

function isAbortError(err) {
  return err?.name === 'TimeoutError' || err?.name === 'AbortError' || err?.cause?.name === 'AbortError';
}

// undici 的 fetch 连接失败会抛通用 `TypeError: fetch failed`,真实原因藏在 err.cause
// (ECONNREFUSED / ENOTFOUND / socket hang up / 证书错误 等)。GPO 调用走每账号代理,
// 这类错绝大多数是「代理不可达 / 上游连不上」。把 cause 展开成可诊断消息,并标注是否经代理,
// 否则操作员只看到没用的 "fetch failed"。原始 err 挂到 .cause 保留栈。
// 连接建立阶段就失败(请求从未发出)的错误码 —— 对这些做故障切换重试是安全的,
// 不存在「请求已到 GPO、只是响应丢了」导致重复出款的风险。ETIMEDOUT/socket 挂断等
// 含糊错误不列入(可能发生在请求已发出之后),对动钱操作按含糊处理、不自动重试。
const PRESEND_CODES = new Set(['ECONNREFUSED', 'ENOTFOUND', 'EAI_AGAIN']);

// 隐去代理 URL 中的账号密码,便于安全地写日志/回给操作员。
function maskProxy(proxyUrl) {
  return proxyUrl ? String(proxyUrl).replace(/\/\/[^@/]*@/, '//***@') : null;
}

function describeFetchError(err, label, proxyUrl) {
  const c = err?.cause || {};
  const code = c.code || (c.cause && c.cause.code) || null;
  const parts = [];
  if (code) parts.push(code);
  if (c.message && code !== c.message) parts.push(c.message);
  const addr = [c.address || c.hostname, c.port].filter(v => v != null).join(':');
  if (addr) parts.push(`→ ${addr}`);
  const detail = parts.join(' ');
  const via = proxyUrl ? ` (经代理 ${maskProxy(proxyUrl)})` : ' (未配置代理/直连)';
  // 保留原始 "fetch failed" 字样,确保 isProxyNetworkError 等基于文本的匹配不被削弱。
  const e = new Error(`${label}: ${err?.message || 'fetch failed'}${detail ? ' — ' + detail : ''}${via}`);
  e.cause = err;
  e.connFailed = true;
  if (code) e.code = code;
  // preSend=true 表示请求在连接阶段就失败、从未发出 → 动钱操作也可安全切换代理重试。
  // SOCKS 代理的握手期错误(认证失败/连接被拒/主机不可达)只带 "Socks5 ..." 文案、无标准 errno,
  // 但它必定发生在 HTTP 请求写出之前 → 同样是 preSend,可安全换代理重试。
  const isSocksHandshakeErr = /socks/i.test(c.name || '') || /socks\d?\b/i.test(c.message || '') || /socks/i.test(err?.message || '');
  e.preSend = (code ? PRESEND_CODES.has(code) : false) || isSocksHandshakeErr;
  return e;
}

async function post(path, body = null, token = null, opts = {}) {
  const url = BASE_URL + path;
  const bodyStr = body !== null ? JSON.stringify(body) : null;
  const { headers } = buildHeaders(url, bodyStr, token, opts);
  if (bodyStr !== null) headers[HDR.CONTENT_TYPE] = 'application/json';

  const dispatcher = buildDispatcher(opts.proxyUrl);
  const timeoutMs = requestTimeoutMs(opts);
  let resp;
  await _acquireSlot(path);
  const t0 = Date.now();
  try {
    resp = await fetch(url, { method: 'POST', headers, body: bodyStr, dispatcher, signal: AbortSignal.timeout(timeoutMs) });
    _bump(path, 'done', Date.now() - t0);
  } catch (err) {
    if (isAbortError(err)) {
      _bump(path, 'timeout');
      const via = opts.proxyUrl ? ` (经代理 ${maskProxy(opts.proxyUrl)})` : ' (未配置代理/直连)';
      const e = new Error(`GPO API ${path} timed out after ${timeoutMs}ms${via}`);
      e.timedOut = true;
      throw e;
    }
    throw describeFetchError(err, `GPO API POST ${path}`, opts.proxyUrl);
  } finally {
    _releaseSlot();
  }

  const text = await resp.text();
  let json;
  try { json = JSON.parse(text); } catch { json = { _raw: text }; }

  console.log(`[gpo-api] POST ${path} → ${resp.status}`, text.slice(0, 800));

  if (!resp.ok) {
    const err = new Error(`GPO API ${path} → HTTP ${resp.status}`);
    err.status = resp.status;
    err.body = json;
    throw err;
  }

  // GPO returns HTTP 200 but uses body.status for application errors (e.g. 500 + code 100098).
  if (json.status !== undefined && json.status !== 200) {
    const err = new Error(`GPO API ${path} → code ${json.code}: ${json.msg || json.message || 'error'}`);
    err.gpoCode = json.code;
    err.status = resp.status;
    err.body = json;
    throw err;
  }

  return json;
}

/**
 * GET from the GPO API (used for order status polling).
 * Signature uses empty body placeholder (same as no-body POST).
 */
async function get(path, token = null, opts = {}) {
  const url = BASE_URL + path;
  const { headers } = buildHeaders(url, null, token, opts);

  const dispatcher = buildDispatcher(opts.proxyUrl);
  const timeoutMs = requestTimeoutMs(opts);
  let resp;
  await _acquireSlot(path);
  const t0 = Date.now();
  try {
    resp = await fetch(url, { method: 'GET', headers, dispatcher, signal: AbortSignal.timeout(timeoutMs) });
    _bump(path, 'done', Date.now() - t0);
  } catch (err) {
    if (isAbortError(err)) {
      _bump(path, 'timeout');
      const via = opts.proxyUrl ? ` (经代理 ${maskProxy(opts.proxyUrl)})` : ' (未配置代理/直连)';
      const e = new Error(`GPO API GET ${path} timed out after ${timeoutMs}ms${via}`);
      e.timedOut = true;
      throw e;
    }
    throw describeFetchError(err, `GPO API GET ${path}`, opts.proxyUrl);
  } finally {
    _releaseSlot();
  }

  const text = await resp.text();
  let json;
  try { json = JSON.parse(text); } catch { json = { _raw: text }; }

  console.log(`[gpo-api] GET ${path} → ${resp.status}`, text.slice(0, 800));

  if (!resp.ok) {
    const err = new Error(`GPO API GET ${path} → HTTP ${resp.status}`);
    err.status = resp.status;
    err.body = json;
    throw err;
  }

  // GPO returns HTTP 200 but signals app errors via body.status (e.g. 100005
  // "not logged in"). Throw here so callers/withSession can re-login & retry.
  if (json.status !== undefined && json.status !== 200) {
    const err = new Error(`GPO API GET ${path} → code ${json.code}: ${json.msg || json.message || 'error'}`);
    err.gpoCode = json.code;
    err.status = resp.status;
    err.body = json;
    throw err;
  }

  return json;
}

// ── Public API ───────────────────────────────────────────────────────────────

/**
 * Step 1: Initialize detection for a phone number.
 * Field names verified: mobileNo (III9a).
 * @param {string} mobileNo  e.g. "09129885321"
 * @param {object} [opts]    per-binding device overrides
 */
async function initDetection(mobileNo, opts = {}) {
  // detection 是登录前的轻量检测,代理半死时最先卡在这里。允许用 GPO_DETECTION_TIMEOUT_MS
  // 单独把它的超时调短(默认沿用通用 GPO_HTTP_TIMEOUT_MS/30s,不改变现有行为),
  // 调短后代理卡住能更快触发 ensureSession 的换代理重试。
  const detTimeout = opts.timeoutMs || Number(process.env.GPO_DETECTION_TIMEOUT_MS) || undefined;
  const res = await post('/vj-member/rfd/init/detection', { mobileNo }, null,
    detTimeout ? { ...opts, timeoutMs: detTimeout } : opts);
  return res?.data ?? res;
}

/**
 * Step 2: Login with mobile number + MPIN.
 * Field names verified: mobileNo (III9O), password (III9b), type (III94) = "1".
 * detectionToken is optional — server accepts login without it.
 * @param {string}      mobileNo
 * @param {string}      mpin           NEVER log this value
 * @param {string|null} detectionToken optional cached JWT
 * @param {object}      [opts]         per-binding device overrides
 * @returns {object} response data — JWT is in data.authorization
 */
async function login(mobileNo, mpin, detectionToken = null, opts = {}) {
  const res = await post(
    '/vj-member/rfd/login',
    { mobileNo, password: mpin, type: '1' },
    detectionToken,
    opts,
  );
  return res?.data ?? res;
}

/**
 * Get account balance/credits.
 * Retrofit: h63wE8(@Header("authorization") String) — no request body.
 * @param {string} token  JWT from login
 * @param {object} [opts]
 */
async function getBalance(token, opts = {}) {
  const res = await post('/vj-service/rf/homepage/searchCredits', null, token, opts);
  return res?.data ?? res;
}

/**
 * Get order history.
 * Verified body from live capture: condition, current, size, timeSlot, startTime, endTime, type.
 * @param {string} token
 * @param {object} [params]
 * @param {object} [opts]
 */
async function getOrders(token, params = { condition: '', current: '1', size: '15', timeSlot: '1', startTime: '', endTime: '', type: '1' }, opts = {}) {
  const res = await post('/vj-service/rf/ecOrder/myKitaOrders', params, token, opts);
  return res?.data ?? res;
}

/**
 * Verify receiver GCash wallet status before submitting an order.
 * Field names verified via jadx APK decompilation (2026-05-24):
 *   classes2.dex confirms: mobileNum, alternateMobile
 *   Call site: checkCustomStatus(phone, alternateMobile) → Map { mobileNum, alternateMobile }
 * Response: data.recentCustomers.customerId (int) — used in submitOrder body.
 * @param {string} mobileNo   receiver's primary mobile number
 * @param {string} token
 * @param {object} [opts]
 */
async function checkCustomerStatus(mobileNo, token, opts = {}, alternateMobile = null) {
  // Field name is "mobileNo" (NOT "mobileNum" — verified live 2026-06-14: mobileNum→100018,
  // mobileNo→100000 SUCCESS {recentCustomers:{customerId,mobile}}). alternateMobile defaults to mobileNo.
  const body = { mobileNo: mobileNo, alternateMobile: alternateMobile ?? mobileNo };
  const res = await post('/vj-service/rf/ecOrder/checkCustomerStatus', body, token, opts);
  return res?.data ?? res;
}

/**
 * Submit a Pa-Cash In / payout order.
 * @param {string} token
 * @param {object} orderParams  field names TBD — must be captured via Frida
 * @param {object} [opts]
 */
async function submitOrder(token, orderParams, opts = {}) {
  const timeoutMs = Number(opts.timeoutMs || process.env.GPO_ORDER_TIMEOUT_MS || 55_000);
  const res = await post('/vj-service/rf/ecOrder/order', orderParams, token, { ...opts, timeoutMs });
  return res?.data ?? res;
}

/**
 * Alternate payout path (customerTransaction).
 * @param {string} token
 * @param {object} params
 * @param {object} [opts]
 */
async function customerTransaction(token, params, opts = {}) {
  const res = await post('/vj-service/rf/ecOrder/customerTransaction', params, token, opts);
  return res?.data ?? res;
}

/**
 * Poll a single order's status by order number.
 * Retrofit: @GET("/vj-service/rf/ecOrder/{orderNo}") — no request body.
 * @param {string} token
 * @param {string} orderNo
 * @param {object} [opts]
 */
async function getOrderStatus(token, orderNo, opts = {}) {
  const res = await get(`/vj-service/rf/ecOrder/${encodeURIComponent(orderNo)}`, token, opts);
  const data = res?.data ?? res;
  if (data && typeof data === 'object' && data.orderNo == null && data.order_no == null && data.orderId == null && data.id == null) {
    data.orderNo = orderNo;
  }
  return data;
}

/**
 * Verify OTP for new device registration.
 * Endpoint discovered via jadx: /vj-member/rfd/init/codeVerify
 * Called after initDetection returns 100098 "New device login" — GPO sends SMS OTP to the SIM.
 * Field names use common GPO pattern (need Frida capture to confirm exact obfuscated keys).
 * @param {string}      mobileNo  phone number e.g. "09129885321"
 * @param {string}      code      6-digit OTP received via SMS
 * @param {string|null} token     auth token (null for new device — no prior session)
 * @param {object}      [opts]
 */
async function codeVerify(mobileNo, code, token = null, opts = {}) {
  const res = await post('/vj-member/rfd/init/codeVerify', { mobileNo, code, type: '1' }, token, opts);
  return res?.data ?? res;
}

/**
 * Logout.
 * Retrofit: logout(@Header("authorization") String) — no @Body.
 * @param {string} token
 * @param {object} [opts]
 */
async function logout(token, opts = {}) {
  return post('/vj-member/rfd/logout', null, token, opts);
}

// ── Fund In / 充值 ─────────────────────────────────────────────────────────────
// Full endpoint set (from APK capture):
//   GET  /vj-service/rf/credits/getECCreditsChannelList     channel list
//   POST /vj-service/rf/credits/generateBarcode             create cash-in barcode/link
//   GET  /vj-service/rf/credits/cashInTransactionReceipt?referenceNo=  receipt
//   POST /vj-service/rf/credits/searchCreditsDeal           fund-in history

/** List the available cash-in (Fund In) channels. */
async function getCreditsChannels(token, opts = {}) {
  const res = await get('/vj-service/rf/credits/getECCreditsChannelList', token, opts);
  return res?.data ?? res;
}

/**
 * Generate a Fund In barcode / payment link.
 * NOTE: request body field names are unverified — log the response and adjust.
 * @param {object} body  e.g. { amount, channelId }
 */
async function generateBarcode(token, body, opts = {}) {
  const res = await post('/vj-service/rf/credits/generateBarcode', body, token, opts);
  return res?.data ?? res;
}

/** Fetch a Fund In receipt by reference number. */
async function getCashInReceipt(token, referenceNo, opts = {}) {
  const res = await get(`/vj-service/rf/credits/cashInTransactionReceipt?referenceNo=${encodeURIComponent(referenceNo)}`, token, opts);
  return res?.data ?? res;
}

/** Search Fund In (credits) transaction history. */
async function searchCreditsDeal(token, params = {}, opts = {}) {
  const res = await post('/vj-service/rf/credits/searchCreditsDeal', params, token, opts);
  return res?.data ?? res;
}

// ── Fund In · Online Bank (DragonPay) branch ───────────────────────────────────
//   POST /vj-service/rf/credits/getDragonPayBanks              supported banks
//   POST /vj-service/rf/credits/generateDragonPayReference     create pay reference/link
//   POST /vj-service/rf/credits/dragonpayCashInRequestValidate validate after return
//   GET  /vj-service/rf/credits/dpaOtpAsYes?mobile=            OTP confirm
//   POST /vj-service/rf/credits/getServiceConvenienceFee       fee query
//   POST /vj-service/rf/credits/validateBarcode                OTC barcode validate
// Request body field names are unverified (need Frida) — responses are logged.

async function getDragonPayBanks(token, body = {}, opts = {}) {
  const res = await post('/vj-service/rf/credits/getDragonPayBanks', body, token, opts);
  return res?.data ?? res;
}
async function generateDragonPayReference(token, body, opts = {}) {
  const res = await post('/vj-service/rf/credits/generateDragonPayReference', body, token, opts);
  return res?.data ?? res;
}
async function dragonpayValidate(token, body, opts = {}) {
  const res = await post('/vj-service/rf/credits/dragonpayCashInRequestValidate', body, token, opts);
  return res?.data ?? res;
}
async function dpaOtpAsYes(token, mobile, opts = {}) {
  const res = await get(`/vj-service/rf/credits/dpaOtpAsYes?mobile=${encodeURIComponent(mobile)}`, token, opts);
  return res?.data ?? res;
}
async function getServiceConvenienceFee(token, body = {}, opts = {}) {
  const res = await post('/vj-service/rf/credits/getServiceConvenienceFee', body, token, opts);
  return res?.data ?? res;
}
async function validateBarcode(token, body, opts = {}) {
  const res = await post('/vj-service/rf/credits/validateBarcode', body, token, opts);
  return res?.data ?? res;
}

// ── Pa-Cash Out (GCASHOUT / ecRemit) ─────────────────────────────────────────
// Fields from GPO v1.0.3 process memory dump (2026-06-25).
// Full flow: getServiceTypeList → checkCustomerStatus → validateECRemit → customerTransaction

const ID_TYPES = ["DRIVER'S LICENSE","NATIONAL ID","PASSPORT / E-PASSPORT","POSTAL ID","SSS CARD","UMID CARD","PRC ID","NBI CLEARANCE"];

async function getServiceTypeList(token, opts = {}) {
  const res = await get('/vj-service/rf/ecOrder/getServiceTypeList', token, opts);
  return res?.data ?? res;
}

async function getRemitFee(token, amount, opts = {}) {
  const res = await post('/vj-service/rf/ecOrder/getRemitFee', { amount: String(amount) }, token, opts);
  return res?.data ?? res;
}

async function validateCashOut(token, amount, opts = {}) {
  const res = await post('/vj-service/rf/transaction/validateECRemit', {
    serviceType: 'ecRemit', amount: String(amount), serviceName: 'GCashout',
  }, token, opts).catch(() => null);
  if (res?.data) return res.data;
  return getRemitFee(token, amount, opts);
}

async function queryCashOutCustomer(token, mobile, opts = {}) {
  const res = await post('/vj-service/rf/ecOrder/queryECRemit', {
    amount: 0, customerMobileNumber: null, customerProfileId: 0,
    firstField: mobile, paymentMethodId: 1, secondField: null,
    serviceName: 'GCASHOUT',
  }, token, opts);
  return res?.data ?? res;
}

/**
 * Full Pa-Cash Out flow: validate → check customer → submit.
 * Must follow this sequence or the server ignores the submission.
 */
async function submitCashOut(token, params, opts = {}) {
  const idtype = params.idtype || process.env.GPO_CASHOUT_ID_TYPE || ID_TYPES[Math.floor(Math.random() * ID_TYPES.length)];
  const idnumber = params.idnumber || process.env.GPO_CASHOUT_ID_NUMBER || Math.random().toString(36).slice(2, 10).toUpperCase();
  const amount = String(params.money);

  // Preflight steps get short timeouts so the whole flow stays well under the
  // reverse-proxy limit; only the final submit uses the full request timeout.
  const preflightOpts = { ...opts, timeoutMs: Number(opts.preflightTimeoutMs || 10_000) };

  // The app primes the Pa-Cash Out flow before submitting the order. Without
  // this preflight the upstream sometimes returns 100018 / invalid response.
  try {
    await getServiceTypeList(token, preflightOpts);
  } catch (e) {
    console.log(`[gpo-api] getServiceTypeList failed (${e.message}), continuing`);
  }
  const validation = await validateCashOut(token, amount, preflightOpts);
  console.log('[gpo-api] validateCashOut raw:', JSON.stringify(validation).slice(0, 500));

  // queryECRemit validation — best effort, don't block if it fails
  let customerId = '0';
  try {
    const customer = await queryCashOutCustomer(token, params.customerMobile, preflightOpts);
    customerId = customer?.recentCustomers?.customerId || customer?.customerId || '0';
  } catch (e) {
    console.log(`[gpo-api] queryECRemit failed (${e.message}), proceeding with customerId=0`);
  }

  // Pa-Cash Out uses the SAME /ecOrder/order endpoint as Pa-Cash In (submitOrder),
  // NOT /ecOrder/customerTransaction. Confirmed via smali: hSnTb9 → vlvP64.submitOrder(11 params)
  // → qvhzJ1.submitOrder(@Body Map, @Header auth) → POST /ecOrder/order
  const timeoutMs = Number(opts.timeoutMs || process.env.GPO_ORDER_TIMEOUT_MS || 55_000);
  const res = await post('/vj-service/rf/ecOrder/order', {
    customerMobile: params.customerMobile,
    money:          amount,
    accountName:    params.accountName || '',
    type:           '6',
    productName:    'GCASHOUT',
    customerId:     String(customerId),
    idtype,
    idnumber,
  }, token, { ...opts, timeoutMs });
  return res?.data ?? res;
}

module.exports = {
  getStats,
  describeFetchError,   // exported for connectivity-error diagnostics/tests
  initDetection,
  login,
  getBalance,
  getOrders,
  checkCustomerStatus,
  submitOrder,
  customerTransaction,
  getOrderStatus,
  codeVerify,
  logout,
  getCreditsChannels,
  generateBarcode,
  getCashInReceipt,
  searchCreditsDeal,
  getDragonPayBanks,
  generateDragonPayReference,
  dragonpayValidate,
  dpaOtpAsYes,
  getServiceConvenienceFee,
  validateBarcode,
  getServiceTypeList,
  getRemitFee,
  validateCashOut,
  queryCashOutCustomer,
  submitCashOut,
  post,
  get,
  buildDispatcher,
  HDR,
  BASE_URL,
};
