'use strict';

/**
 * Coins.ph 商务账号(Business / Open API)瘦客户端 —— 当前只做只读打通。
 *
 * 用途:用官方 API 替换 coins-web 那套个人号网页会话(登录/MPIN/TOTP/静态IP/重登),
 *       作为内充通道与 PayMongo 并行跑。出款仍走既有 coins-web,不在本文件范围。
 *
 * 文档:https://docs.coins.ph/rest-api/
 *   Base    https://api.pro.coins.ph
 *   鉴权    header X-COINS-APIKEY: <apiKey>
 *   签名    SIGNED 接口:HMAC-SHA256(secretKey, totalParams) → 小写 hex,作为 signature 参数追加在最后
 *           totalParams = query string 拼 request body(排除 signature 本身);GET 全部放 query。
 *           **签名的就是实际发出的那串 query**(含 URL 编码),顺序即拼接顺序,不排序。
 *   时间    timestamp 毫秒必填;recvWindow 可选,默认 5000,最大 60000
 *           服务端校验 timestamp < serverTime+1000 且 serverTime-timestamp <= recvWindow
 *           → 机器时钟漂移会直接 401,用 clockDrift() 自检。
 *   限频    IP 120 次/分,UID 180 次/分;429=超频,418=封 IP
 *
 * 只读端点:
 *   GET /openapi/v1/ping     连通性,回 {}
 *   GET /openapi/v1/time     回 { serverTime }(毫秒)
 *   GET /openapi/v1/account  SIGNED,回 { balances:[{asset,free,locked}], ... }
 *
 * 配置(env,密钥只在网关侧,不落库不打印):
 *   COINS_BIZ_API_KEY / COINS_BIZ_API_SECRET(必填)、COINS_BIZ_API_BASE、COINS_BIZ_RECV_WINDOW(默认 10000)
 */

const crypto = require('crypto');
const db = require('../config/db');

const BASE = (process.env.COINS_BIZ_API_BASE || 'https://api.pro.coins.ph').replace(/\/$/, '');
const API_KEY = process.env.COINS_BIZ_API_KEY || '';
const API_SECRET = process.env.COINS_BIZ_API_SECRET || '';
const RECV_WINDOW = Math.min(60000, Math.max(1000, Number(process.env.COINS_BIZ_RECV_WINDOW) || 10000));

function configured() { return Boolean(API_KEY && API_SECRET); }

class CoinsBizError extends Error {
  constructor(message, { status = 502, code = null, body = null } = {}) {
    super(message); this.name = 'CoinsBizError'; this.status = status; this.code = code; this.body = body;
  }
}

// 按插入顺序拼 query(剔除空值);签名对象就是这串,所以编码后不能再改
function buildQuery(params) {
  return Object.entries(params)
    .filter(([, v]) => v !== undefined && v !== null && v !== '')
    .map(([k, v]) => `${encodeURIComponent(k)}=${encodeURIComponent(v)}`)
    .join('&');
}

function sign(totalParams) {
  return crypto.createHmac('sha256', API_SECRET).update(totalParams).digest('hex');
}

// ── 速率预算(跨进程)────────────────────────────────────────────────────────
// Coins:同出口 IP 约 120 请求/分,429 限流、418 封 IP。API 与 worker 是两个进程,
// 进程内计数拦不住彼此 —— 预算落在 gateway_api_rate_budget 表上,一条 UPDATE 原子扣减。
// 轮巡、回调触发的回查、后台页读余额,全部走这里。
const BUDGET_BUCKET = 'coins_biz';
const RATE_LIMIT_PER_MIN = Math.max(10, Number(process.env.COINS_BIZ_RATE_PER_MIN) || 60);
const PAUSE_ON_429_SEC = Math.max(30, Number(process.env.COINS_BIZ_PAUSE_429_SEC) || 90);
const PAUSE_ON_418_SEC = Math.max(300, Number(process.env.COINS_BIZ_PAUSE_418_SEC) || 1800);

// 表未就绪(全新环境/迁移未跑)时的进程内兜底,避免因为限流设施本身不可用就完全不能调用
const _localCalls = [];
function localGate() {
  const now = Date.now();
  while (_localCalls.length && now - _localCalls[0] > 60_000) _localCalls.shift();
  if (_localCalls.length >= RATE_LIMIT_PER_MIN) {
    throw new CoinsBizError(`本地限流:每分钟最多 ${RATE_LIMIT_PER_MIN} 次`, { status: 429, code: 'rate_limited' });
  }
  _localCalls.push(now);
}

/** 扣一次预算。超预算或处于暂停期 → 抛 rate_limited / upstream_paused,调用方应当退避。 */
async function consumeBudget() {
  let r;
  try {
    [r] = await db.query(
      `UPDATE gateway_api_rate_budget
          SET used = IF(window_started_at <= NOW() - INTERVAL 60 SECOND, 1, used + 1),
              window_started_at = IF(window_started_at <= NOW() - INTERVAL 60 SECOND, NOW(), window_started_at)
        WHERE bucket = ?
          AND (paused_until IS NULL OR paused_until <= NOW())
          AND (window_started_at <= NOW() - INTERVAL 60 SECOND OR used < ?)`,
      [BUDGET_BUCKET, RATE_LIMIT_PER_MIN]
    );
  } catch {
    return localGate();          // 预算表不可用 → 退回进程内闸
  }
  if (r && r.affectedRows) return;
  const [[row]] = await db.query('SELECT paused_until, pause_reason, used FROM gateway_api_rate_budget WHERE bucket=?', [BUDGET_BUCKET]).catch(() => [[null]]);
  if (row && row.paused_until && new Date(row.paused_until) > new Date()) {
    throw new CoinsBizError(`上游调用已暂停至 ${row.paused_until}(${row.pause_reason || '未知原因'})`, { status: 429, code: 'upstream_paused' });
  }
  throw new CoinsBizError(`速率预算已用尽(每分钟 ${RATE_LIMIT_PER_MIN} 次,Coins 上限 120)`, { status: 429, code: 'rate_limited' });
}

/** 收到官方 429/418 后暂停主动调用。418 是封 IP,必须停久一点并告警。 */
async function pauseUpstream(seconds, reason) {
  try {
    await db.query(
      `UPDATE gateway_api_rate_budget SET paused_until = NOW() + INTERVAL ? SECOND, pause_reason = ? WHERE bucket = ?`,
      [Math.round(seconds), String(reason || '').slice(0, 200), BUDGET_BUCKET]
    );
  } catch { /* 表不可用时只能靠进程内闸 */ }
}

async function rateState() {
  try {
    const [[row]] = await db.query('SELECT used, window_started_at, paused_until, pause_reason FROM gateway_api_rate_budget WHERE bucket=?', [BUDGET_BUCKET]);
    return { limit: RATE_LIMIT_PER_MIN, used: Number(row?.used || 0), window_started_at: row?.window_started_at || null, paused_until: row?.paused_until || null, pause_reason: row?.pause_reason || null };
  } catch {
    return { limit: RATE_LIMIT_PER_MIN, used: _localCalls.length, window_started_at: null, paused_until: null, pause_reason: 'budget table unavailable' };
  }
}

async function call(path, { method = 'GET', params = {}, body = null, signed = true, timeoutMs = 20000 } = {}) {
  if (signed && !configured()) {
    throw new CoinsBizError('Coins 商务账号未配置(COINS_BIZ_API_KEY / COINS_BIZ_API_SECRET)', { status: 503, code: 'not_configured' });
  }
  await consumeBudget();
  const p = { ...params };
  if (signed) { p.recvWindow = RECV_WINDOW; p.timestamp = Date.now(); }
  let query = buildQuery(p);
  // 实测(probe-coins-checkout-auth + create-checkout 三种拼法对比):
  // 签名对象 = 实际发出的 query 串拼上原始 JSON body,signature 再追加进 query。
  // 不要求参数排序(签什么顺序就发什么顺序);signature/timestamp 走 header 也认,这里统一走 query。
  const rawBody = body == null ? '' : JSON.stringify(body);
  if (signed) {
    const sig = sign(query + rawBody);
    query += (query ? '&' : '') + 'signature=' + sig;
  }

  const ac = new AbortController();
  const timer = setTimeout(() => ac.abort(), timeoutMs);
  try {
    const headers = API_KEY ? { 'X-COINS-APIKEY': API_KEY } : {};
    if (rawBody) headers['Content-Type'] = 'application/json';
    const res = await fetch(BASE + path + (query ? '?' + query : ''), {
      method, headers, body: rawBody || undefined, signal: ac.signal,
    });
    const text = await res.text();
    let out;
    try { out = text ? JSON.parse(text) : {}; } catch { out = { raw: text }; }
    // 官方限流:429 退避;418 是封 IP,停久一点 —— 继续重试只会把封禁拉长
    if (res.status === 429 || res.status === 418) {
      const secs = res.status === 418 ? PAUSE_ON_418_SEC : PAUSE_ON_429_SEC;
      await pauseUpstream(secs, `Coins 返回 HTTP ${res.status}`);
      throw new CoinsBizError(
        res.status === 418 ? `Coins 返回 418(IP 可能已被封),已暂停主动调用 ${secs}s` : `Coins 限流 429,已退避 ${secs}s`,
        { status: 429, code: res.status === 418 ? 'upstream_banned' : 'upstream_rate_limited', body: out }
      );
    }
    if (!res.ok) {
      const msg = out.msg || out.message || out.error || `Coins API HTTP ${res.status}`;
      throw new CoinsBizError(msg, { status: 502, code: out.code ?? null, body: out });
    }
    // 坑:这些接口出错也回 HTTP 200,错误藏在 body 里({code:-1022,msg:'Signature ... not valid'})。
    // 只看 res.ok 会把 -1020/-1022 当成成功数据往下传。
    if (out && typeof out.code === 'number' && out.code !== 0 && typeof out.msg === 'string') {
      throw new CoinsBizError(`${out.msg} (code ${out.code})`, { status: 502, code: out.code, body: out });
    }
    return out;
  } catch (e) {
    if (e instanceof CoinsBizError) throw e;
    if (e.name === 'AbortError') throw new CoinsBizError('Coins API 无响应(超时)', { status: 504, code: 'timeout' });
    throw new CoinsBizError(`Coins API 请求失败: ${e.message}`, { status: 502, code: 'network' });
  } finally {
    clearTimeout(timer);
  }
}

// ── 只读接口 ──────────────────────────────────────────────────────────────────
const ping = () => call('/openapi/v1/ping', { signed: false, timeoutMs: 8000 });

async function serverTime() {
  const r = await call('/openapi/v1/time', { signed: false, timeoutMs: 8000 });
  return Number(r.serverTime) || 0;
}

// 本机时钟相对 Coins 服务器的偏差(毫秒,正=本机快)。|drift| 接近 recvWindow 就会开始 401。
async function clockDrift() {
  const t0 = Date.now();
  const st = await serverTime();
  const t1 = Date.now();
  return st ? Math.round((t0 + t1) / 2) - st : null;
}

const account = () => call('/openapi/v1/account');

// 归一余额数组:[{asset, free, locked, total}]
function normalizeBalances(list) {
  return (Array.isArray(list) ? list : []).map((b) => {
    const free = Number(b.free) || 0;
    const locked = Number(b.locked) || 0;
    return { asset: b.asset, free, locked, total: Math.round((free + locked) * 1e8) / 1e8 };
  });
}

// 只留有钱的 + PHP(all=true 给全量)
async function balances({ all = false } = {}) {
  const list = normalizeBalances((await account()).balances);
  return all ? list : list.filter((b) => b.total > 0 || b.asset === 'PHP');
}

async function balance(asset = 'PHP') {
  const list = await balances({ all: true });
  return list.find((b) => String(b.asset).toUpperCase() === String(asset).toUpperCase())
      || { asset, free: 0, locked: 0, total: 0 };
}

// 额度:日/月/年的 cash-in / cash-out 上限与剩余。
// 单位以账户主币种(account.token,实测 PHP)计,数值原样透传不换算 —— 后台显示的口径以 Coins 后台为准。
// 内充要看的是 daily.cash_in_remaining:不够就别再派单到这个通道。
function pickLimit(o) {
  if (!o) return null;
  return {
    cash_in_limit: Number(o.cashInLimit) || 0,
    cash_in_remaining: Number(o.cashInRemaining) || 0,
    cash_out_limit: Number(o.cashOutLimit) || 0,
    cash_out_remaining: Number(o.cashOutRemaining) || 0,
  };
}

// 账户概况:能力位 + 额度 + 余额,一次请求拿全(自检口/后台页用)
async function summary() {
  const acc = await account();
  return {
    account_type: acc.accountType || null,
    token: acc.token || null,
    can_deposit: !!acc.canDeposit,
    can_withdraw: !!acc.canWithdraw,
    can_trade: !!acc.canTrade,
    limits: { daily: pickLimit(acc.daily), monthly: pickLimit(acc.monthly), annually: pickLimit(acc.annually) },
    balances: normalizeBalances(acc.balances),
  };
}

// ── Checkout(内充收款:一单一链接,商户用 Coins 钱包直接付)────────────────────
//
// 建单 POST /openapi/fiat/v1/checkout/create-checkout
// 查状态 GET /openapi/fiat/v1/checkout/status-check
//
// fiat 接口统一信封 {status:0, error:'OK', data:...};查不到的单回 data:null 而不是报错。
const CHECKOUT_EXPIRE_MIN = 300;    // 官方允许的最短有效期(秒)
const CHECKOUT_EXPIRE_MAX = 1800;   // 官方允许的最长有效期(秒)= 30 分钟

function unwrapFiat(res) {
  if (res && typeof res === 'object' && 'status' in res && 'data' in res) {
    if (Number(res.status) !== 0) {
      throw new CoinsBizError(res.error || `Coins 业务失败 status=${res.status}`, { status: 502, code: res.status, body: res });
    }
    return res.data;
  }
  return res;
}

const money2 = (v) => (Math.round(Number(v) * 100) / 100).toFixed(2);

/**
 * 建一张收款单。
 *
 * @param requestId  商户侧订单号 —— 直接用内充单号 topup_no。官方按它幂等,
 *                   同一个 requestId 重复调不会重复建单(所以重发链接要么复用,要么换号)。
 * @param amount     收款金额(元)
 * @param feeAmount  传给 Coins 的商户手续费。**默认 0**:我们的内充手续费走自己的账本
 *                   (creditTopup 里按商户费率扣),塞给 Coins 会变成重复收费。
 * @param expireSeconds 有效期,官方只允许 300–1800(最长 30 分钟),超范围自动夹取。
 * @returns {{checkout_id, checkout_url, deeplink_url, expire_seconds}}
 */
async function createCheckout({
  requestId, amount, feeAmount = 0, expireSeconds = null,
  redirectUrl = null, merchantName = null, customerId = null,
} = {}) {
  if (!requestId) throw new CoinsBizError('requestId 必填(用内充单号)', { status: 400, code: 'bad_request' });
  const amt = Number(amount);
  if (!Number.isFinite(amt) || amt <= 0) throw new CoinsBizError('amount 必须大于 0', { status: 400, code: 'bad_request' });

  // redirectUrl 是官方必填项;没配就直说,别等 Coins 那边回一个看不懂的校验错
  const redirect = redirectUrl || (process.env.COINS_BIZ_REDIRECT_URL || '').trim();
  if (!redirect) {
    throw new CoinsBizError('未配置支付完成跳转地址(COINS_BIZ_REDIRECT_URL),Coins 要求必填', { status: 503, code: 'not_configured' });
  }

  const fee = Number(feeAmount) || 0;
  const expire = expireSeconds == null ? null
    : Math.min(CHECKOUT_EXPIRE_MAX, Math.max(CHECKOUT_EXPIRE_MIN, Number(expireSeconds) || 0));

  const body = {
    requestId: String(requestId),
    amount: money2(amt),
    feeAmount: money2(fee),
    totalAmount: money2(amt + fee),
    currency: 'PHP',
    redirectUrl: typeof redirect === 'object' ? redirect : { defaultUrl: redirect },
  };
  if (expire) body.expireSeconds = String(expire);
  if (merchantName) body.merchantName = String(merchantName);
  if (customerId) body.customerId = String(customerId);

  const data = unwrapFiat(await call('/openapi/fiat/v1/checkout/create-checkout', { method: 'POST', body, timeoutMs: 30000 }));
  return {
    checkout_id: data?.checkoutId || null,
    checkout_url: data?.checkoutUrl || null,
    deeplink_url: data?.checkoutDeeplinkUrl || null,
    expire_seconds: expire,
    raw: data,
  };
}

/**
 * 查收款单状态。checkoutId 优先于 requestId。
 * @returns null = 查无此单(官方回 data:null,不是报错,别当异常重试)
 *          否则 { checkout_id, request_id, status, payment_method, total_amount, completed_at, error_code, error_msg }
 *          status: PENDING / SUCCEEDED / FAILED / CANCELED / EXPIRED
 */
async function checkoutStatus({ checkoutId = null, requestId = null } = {}) {
  if (!checkoutId && !requestId) throw new CoinsBizError('checkoutId 或 requestId 至少给一个', { status: 400, code: 'bad_request' });
  const data = unwrapFiat(await call('/openapi/fiat/v1/checkout/status-check', {
    params: checkoutId ? { checkoutId } : { requestId },
  }));
  if (!data) return null;
  return {
    checkout_id: data.checkoutId || null,
    request_id: data.requestId || null,
    // 官方币种:文档没列这个字段,实测可能叫 currency 或 token。取不到就是 null,
    // 证据校验会因此拒绝上分(缺证据即不上分),不做任何默认值兜底。
    currency: (data.currency || data.token || null) && String(data.currency || data.token).toUpperCase(),
    status: String(data.status || '').toUpperCase() || null,
    payment_method: data.paymentMethod || null,     // COINS_P2P(钱包付) / QRPH(扫码)
    total_amount: data.totalAmount != null ? Number(data.totalAmount) : null,
    fee_amount: data.coinsFeeAmount != null ? Number(data.coinsFeeAmount) : null,
    checkout_url: data.checkoutUrl || null,
    deeplink_url: data.checkoutDeepLinkUrl || data.checkoutDeeplinkUrl || null,
    completed_at: data.completedAt ? Number(data.completedAt) : null,
    error_code: data.errorCode || null,
    error_msg: data.errorMsg || null,
    raw: data,
  };
}

module.exports = {
  configured, CoinsBizError,
  base: () => BASE,
  recvWindow: () => RECV_WINDOW,
  call, ping, serverTime, clockDrift, account, balances, balance, summary,
  createCheckout, checkoutStatus, CHECKOUT_EXPIRE_MIN, CHECKOUT_EXPIRE_MAX,
  rateState, pauseUpstream, consumeBudget, RATE_LIMIT_PER_MIN,
};
