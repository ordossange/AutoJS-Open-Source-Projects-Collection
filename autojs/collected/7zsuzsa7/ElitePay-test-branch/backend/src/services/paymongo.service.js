'use strict';

/**
 * PayMongo Money Movement(Disbursements)瘦客户端。
 *
 * 用途:从 PayMongo Wallet 打款到 GCash/银行(InstaPay 实时 / PESONet 批量),
 *       与 Coins 转账同一用法——把资金打到本站 GCash 号,GCash 再用于 GPO 内充。
 *
 * 文档:https://docs.paymongo.com/docs/money-movement-moving-money-with-api
 *   认证   Basic base64(secret_key:)            —— 必须是 sk_test_/sk_live_,公钥不行
 *   钱包   GET  /v2/wallets/?fields=limits&fields=balance&fields=account —— 出款账户 + 余额/额度(分);不带 fields 只回摘要
 *   机构   GET  /v1/wallets/receiving_institutions?provider=instapay|pesonet
 *          GCash = "G-Xchange, Inc." BIC GXCHPHM2XXX(仅 InstaPay);Maya = PAPHPHM1XXX
 *   出款   POST /v2/batch_transfers             —— amount 单位:分(centavos)
 *   查单   GET  /v2/transfers/{tr_id}           —— status: pending|succeeded|failed
 *   Webhook 事件 transfer.outward.successful / transfer.outward.failed,或 callback_url 直推
 *
 * 测试模式(sk_test_):收款账号 999999990001 → succeeded;999999990002~6 → failed(不同错误码);
 *   其它账号永远 pending(模拟器不处理)。真钱不动。
 *
 * 配置(env):PAYMONGO_SECRET_KEY(必填)、PAYMONGO_API_BASE、PAYMONGO_WEBHOOK_SECRET(可选)、
 *            PAYMONGO_CALLBACK_URL(可选,公网可达的回调地址)。密钥只在网关侧,不落库不打印。
 */

const crypto = require('crypto');
const db = require('../config/db');

const BASE = (process.env.PAYMONGO_API_BASE || 'https://api.paymongo.com').replace(/\/$/, '');
const SECRET_KEY = process.env.PAYMONGO_SECRET_KEY || '';
const ENV_WEBHOOK_SECRET = process.env.PAYMONGO_WEBHOOK_SECRET || '';
const ENV_CALLBACK_URL = process.env.PAYMONGO_CALLBACK_URL || '';

// 出款 webhook 订阅的事件(transfer.outward.* 为终态;qr.paid 留给以后内充池 QR 用)
const TRANSFER_EVENTS = ['transfer.outward.successful', 'transfer.outward.failed'];

// ── 运行配置(system_settings 分组 paymongo,空值退回 env;缓存 10s)────────────
const SETTING_KEYS = ['paymongo_callback_url', 'paymongo_webhook_id', 'paymongo_webhook_secret', 'paymongo_low_balance'];
let _settingsCache = { at: 0, val: null };
async function getSettings() {
  if (_settingsCache.val && Date.now() - _settingsCache.at < 10_000) return _settingsCache.val;
  const out = { callback_url: ENV_CALLBACK_URL, webhook_id: '', webhook_secret: ENV_WEBHOOK_SECRET, low_balance: 0 };
  try {
    const [rows] = await db.query('SELECT setting_key, setting_value FROM system_settings WHERE setting_key IN (?)', [SETTING_KEYS]);
    const m = Object.fromEntries(rows.map((r) => [r.setting_key, r.setting_value]));
    if (m.paymongo_callback_url) out.callback_url = String(m.paymongo_callback_url).trim();
    if (m.paymongo_webhook_id) out.webhook_id = String(m.paymongo_webhook_id).trim();
    if (m.paymongo_webhook_secret) out.webhook_secret = String(m.paymongo_webhook_secret).trim();
    out.low_balance = Number(m.paymongo_low_balance || 0) || 0;
  } catch { /* 表/行未就绪 → env 兜底 */ }
  _settingsCache = { at: Date.now(), val: out };
  return out;
}
async function setSetting(key, value) {
  if (!SETTING_KEYS.includes(key)) throw new Error('unknown setting ' + key);
  await db.query(
    `INSERT INTO system_settings (setting_key, setting_value, value_type, group_name, label)
       VALUES (?, ?, ?, 'paymongo', ?)
     ON DUPLICATE KEY UPDATE setting_value=VALUES(setting_value)`,
    [key, String(value ?? ''), key === 'paymongo_low_balance' ? 'number' : 'string', key]
  );
  _settingsCache = { at: 0, val: null };
}

const PAYMONGO_BIC = 'PAEYPHM2XXX';   // PayMongo 自身机构码(source_account.bic)
const GCASH_BIC = 'GXCHPHM2XXX';      // G-Xchange, Inc.(GCash),InstaPay
const MAYA_BIC = 'PAPHPHM1XXX';       // Maya Philippines, Inc.
// 机构俗称(API 只给法定名,如 GCash 的法定名是 G-Xchange, Inc.)
const ALIASES = { [GCASH_BIC]: 'GCash', [MAYA_BIC]: 'Maya / PayMaya', MYDBPHM2XXX: 'Maya Bank' };

function configured() { return /^sk_(test|live)_/.test(SECRET_KEY); }
function isLive() { return SECRET_KEY.startsWith('sk_live_'); }

class PayMongoError extends Error {
  constructor(message, { status = 502, code = null, body = null } = {}) {
    super(message); this.name = 'PayMongoError'; this.status = status; this.code = code; this.body = body;
  }
}

async function call(path, { method = 'GET', body = null, headers = {}, timeoutMs = 30000 } = {}) {
  if (!configured()) throw new PayMongoError('PayMongo 未配置(PAYMONGO_SECRET_KEY 需为 sk_test_/sk_live_)', { status: 503, code: 'not_configured' });
  const ac = new AbortController();
  const timer = setTimeout(() => ac.abort(), timeoutMs);
  try {
    const res = await fetch(BASE + path, {
      method,
      redirect: 'follow',
      signal: ac.signal,
      headers: {
        accept: 'application/json',
        authorization: 'Basic ' + Buffer.from(SECRET_KEY + ':').toString('base64'),
        ...(body != null ? { 'content-type': 'application/json' } : {}),
        ...headers,
      },
      body: body != null ? JSON.stringify(body) : undefined,
    });
    const text = await res.text();
    let j = {};
    try { j = text ? JSON.parse(text) : {}; } catch { j = { raw: text }; }
    if (!res.ok) {
      const first = Array.isArray(j.errors) ? j.errors[0] : null;
      const msg = first ? `${first.code || 'error'}: ${first.detail || ''}`.trim() : `PayMongo HTTP ${res.status}`;
      throw new PayMongoError(msg, { status: res.status, code: first?.code || null, body: j });
    }
    return j;
  } catch (e) {
    if (e instanceof PayMongoError) throw e;
    if (e.name === 'AbortError') throw new PayMongoError('PayMongo 无响应(超时)', { status: 504, code: 'timeout' });
    throw new PayMongoError(`PayMongo 请求失败: ${e.message}`, { status: 502, code: 'network' });
  } finally { clearTimeout(timer); }
}

// ── 钱包 ────────────────────────────────────────────────────────────────────
// 归一钱包:{ id, status, livemode, is_default, available(₱), pending(₱), limits, source_account{number,name,bic} }
function normalizeWallet(w) {
  if (!w) return null;
  const a = w.attributes || w;
  const acct = a.source_account || a.account || {};
  const bal = a.balance || {};
  return {
    id: w.id || a.id,
    status: a.status || null,
    livemode: !!a.livemode,
    is_default: !!a.is_default,
    type: a.type || null,
    available: centsToPeso(bal.available),
    pending: centsToPeso(bal.pending),
    limits: a.limits || null,
    running_transaction: a.running_transaction || null,
    source_account: {
      number: acct.number || acct.account_number || null,
      name: acct.name || acct.account_name || null,
      bic: acct.bic || PAYMONGO_BIC,
    },
    raw: a,
  };
}

async function wallets() {
  // 默认只回摘要;balance / limits / account 要用重复的 fields= 显式要(逗号分隔或 fields[] 都不认)
  const j = await call('/v2/wallets/?fields=limits&fields=balance&fields=account');
  const list = Array.isArray(j.data) ? j.data : (j.data ? [j.data] : []);
  return list.map(normalizeWallet);
}

// 默认出款钱包:is_default 且已激活 > 任一已激活 > 第一个
async function defaultWallet() {
  const list = await wallets();
  if (!list.length) return null;
  const active = list.filter((w) => w.status === 'activated');
  return active.find((w) => w.is_default) || active[0] || list.find((w) => w.is_default) || list[0];
}

// ── 收款机构(缓存 1h) ───────────────────────────────────────────────────────
const _instCache = new Map(); // provider → { at, list }
async function institutions(provider = 'instapay') {
  const p = String(provider || 'instapay').toLowerCase();
  const hit = _instCache.get(p);
  if (hit && Date.now() - hit.at < 3600_000) return hit.list;
  const j = await call(`/v1/wallets/receiving_institutions?provider=${encodeURIComponent(p)}`);
  const list = (Array.isArray(j.data) ? j.data : []).map((x) => ({
    id: x.id,
    name: x.attributes?.name || '',
    alias: ALIASES[x.attributes?.provider_code] || '',
    provider: x.attributes?.provider || p,
    bic: x.attributes?.provider_code || '',
    roles: x.attributes?.type || [],
  })).filter((x) => x.bic && (!x.roles.length || x.roles.includes('receiver')));
  _instCache.set(p, { at: Date.now(), list });
  return list;
}

// ── 出款 ─────────────────────────────────────────────────────────────────────
/**
 * 发起一笔出款(单笔 batch)。
 * @param {object} p { provider, amountPeso, referenceNumber, source{number,name,bic}, dest{number,name,bic},
 *                     description?, purpose?, metadata?, callbackUrl? }
 * @returns 归一后的 transfer(见 normalizeTransfer)+ batch_transfer_id
 */
async function createTransfer(p) {
  const body = {
    transfers: [{
      provider: p.provider || 'instapay',
      amount: pesoToCents(p.amountPeso),
      currency: 'PHP',
      purpose: p.purpose || 'Disbursement',
      description: p.description || 'Fund transfer',
      reference_number: p.referenceNumber,
      source_account: { number: p.source.number, name: p.source.name, bic: p.source.bic || PAYMONGO_BIC },
      destination_account: { number: p.dest.number, name: p.dest.name, bic: p.dest.bic },
      ...(p.callbackUrl ? { callback_url: p.callbackUrl } : {}),
      ...(p.metadata ? { metadata: p.metadata } : {}),
    }],
  };
  // 幂等:同一 reference_number 重放同一请求不会二次出款(PayMongo 约 24h 内回放响应)。
  // 网络/超时/5xx/409(幂等处理中)按官方建议用同一 Idempotency-Key 退避重试(1s,2s,4s);4xx 不重试。
  let j; let lastErr;
  for (let attempt = 0; attempt < 4; attempt++) {
    if (attempt) await new Promise((r) => setTimeout(r, 1000 * 2 ** (attempt - 1)));
    try {
      j = await call('/v2/batch_transfers', { method: 'POST', body, headers: { 'Idempotency-Key': p.referenceNumber }, timeoutMs: 60000 });
      lastErr = null; break;
    } catch (e) {
      lastErr = e;
      const retryable = !e.status || e.status >= 500 || e.status === 409 || e.code === 'timeout' || e.code === 'network';
      if (!retryable) throw e;
      console.warn(`[paymongo] createTransfer ${p.referenceNumber} attempt ${attempt + 1} failed: ${e.message}`);
    }
  }
  if (lastErr) throw lastErr;
  const d = j.data || {};
  const tr = Array.isArray(d.transfers) ? d.transfers[0] : null;
  const t = normalizeTransfer(tr);
  if (t && !t.batch_transfer_id) t.batch_transfer_id = d.id || null;
  return t;
}

async function getTransfer(transferId) {
  const j = await call(`/v2/transfers/${encodeURIComponent(transferId)}`);
  return normalizeTransfer(j.data);
}

// 列表(按 reference_number 找回未拿到 tr_id 的单;PayMongo 支持 ?reference_number=)
async function listTransfers(q = {}) {
  const qs = new URLSearchParams();
  for (const [k, v] of Object.entries(q)) if (v != null && v !== '') qs.set(k, String(v));
  const j = await call(`/v2/transfers/${qs.toString() ? `?${qs}` : ''}`);
  return (Array.isArray(j.data) ? j.data : []).map(normalizeTransfer);
}

// PayMongo transfer(v2 batch/transfer 与 webhook 的 wallet_transaction 两种形状)→ 统一
function normalizeTransfer(t) {
  if (!t) return null;
  const a = t.attributes || t;
  const dst = a.destination_account || (a.receiver ? {
    number: a.receiver.bank_account_number, name: a.receiver.bank_account_name,
    bic: a.receiver.bank_code, bank_name: a.receiver.bank_name,
  } : {});
  const src = a.source_account || (a.sender ? {
    number: a.sender.bank_account_number, name: a.sender.bank_account_name, bic: a.sender.bank_code,
  } : {});
  return {
    id: a.transfer_id || t.id || a.id || null,
    wallet_transaction_id: (t.type === 'wallet_transaction' ? t.id : null),
    batch_transfer_id: a.batch_transfer_id || a.batch_transaction_id || null,
    wallet_id: a.wallet_id || null,
    livemode: a.livemode,
    status: String(a.status || '').toLowerCase(),
    provider: a.provider || null,
    amount: centsToPeso(a.amount),
    fee: centsToPeso(a.fee),
    currency: a.currency || 'PHP',
    reference_number: a.reference_number || null,
    provider_reference_number: a.provider_reference_number || null,
    error_code: a.provider_error_code || a.error_code || a.failure_code || null,
    error_detail: a.provider_error || a.error || a.failure_message || null,
    source_account: src,
    destination_account: dst,
    description: a.description || null,
    created_at: a.created_at || null,
    updated_at: a.updated_at || null,
    raw: t,
  };
}

// ── Webhook 管理(/v1/webhooks)──────────────────────────────────────────────
function normalizeWebhook(w) {
  if (!w) return null;
  const a = w.attributes || w;
  return { id: w.id, url: a.url, events: a.events || [], status: a.status, livemode: a.livemode, secret_key: a.secret_key || null, created_at: a.created_at, updated_at: a.updated_at };
}
async function listWebhooks() {
  const j = await call('/v1/webhooks');
  return (Array.isArray(j.data) ? j.data : []).map(normalizeWebhook);
}
async function createWebhook(url, events = TRANSFER_EVENTS) {
  const j = await call('/v1/webhooks', { method: 'POST', body: { data: { attributes: { url, events } } } });
  return normalizeWebhook(j.data);
}
async function updateWebhook(id, { url, events } = {}) {
  const attributes = {}; if (url) attributes.url = url; if (events) attributes.events = events;
  const j = await call(`/v1/webhooks/${encodeURIComponent(id)}`, { method: 'PUT', body: { data: { attributes } } });
  return normalizeWebhook(j.data);
}
async function enableWebhook(id) {
  const j = await call(`/v1/webhooks/${encodeURIComponent(id)}/enable`, { method: 'POST', body: {} });
  return normalizeWebhook(j.data);
}

// ── 钱包充值 QR(QR Ph,扫码即可从 GCash/Maya/银行 App 往钱包打钱;生成不动钱)────
// static=不限金额、长期有效;dynamic=固定金额 + 有效期(60~9000s)。返回 { qr_string, qr_image(base64 png)? }
async function generateFundingQr({ amountPeso = null, expirySeconds = 1800 } = {}) {
  const body = { nation: 'ph', mode: 'p2p', type: amountPeso ? 'dynamic' : 'static', transaction_currency: 'PHP', qr_image: true };
  if (amountPeso) { body.transaction_amount = pesoToCents(amountPeso); body.expiry_seconds = Math.min(9000, Math.max(60, Number(expirySeconds) || 1800)); }
  const j = await call('/v3/qr/mpm/generate', { method: 'POST', body });
  const d = j.data?.attributes || j.data || j;
  return { qr_string: d.qr_string || null, qr_image: d.qr_image || null, expires_at: d.expires_at || d.expiry || null, raw: j };
}

// ── Webhook 签名 ──────────────────────────────────────────────────────────────
// Header: Paymongo-Signature: t=<unix>,te=<hex>,li=<hex>;HMAC-SHA256(`${t}.${rawBody}`, webhook secret_key)
// 测试模式比对 te,正式比对 li。secret 空时返回 null(=无法校验,由调用方决定)。
function verifySignature(headerValue, rawBody, secret = ENV_WEBHOOK_SECRET) {
  const WEBHOOK_SECRET = secret || '';
  if (!WEBHOOK_SECRET) return null;
  if (!headerValue || !rawBody) return false;
  const parts = Object.fromEntries(String(headerValue).split(',').map((kv) => {
    const i = kv.indexOf('='); return i < 0 ? [kv.trim(), ''] : [kv.slice(0, i).trim(), kv.slice(i + 1).trim()];
  }));
  const t = parts.t;
  const want = isLive() ? parts.li : parts.te;
  if (!t || !want) return false;
  const raw = Buffer.isBuffer(rawBody) ? rawBody.toString('utf8') : String(rawBody);
  const got = crypto.createHmac('sha256', WEBHOOK_SECRET).update(`${t}.${raw}`).digest('hex');
  try { return crypto.timingSafeEqual(Buffer.from(got, 'hex'), Buffer.from(String(want), 'hex')); } catch { return false; }
}

// ── 工具 ──────────────────────────────────────────────────────────────────────
function pesoToCents(v) { return Math.round(Number(v) * 100); }
function centsToPeso(v) { return v == null || v === '' ? null : Math.round(Number(v)) / 100; }

// GCash 手机号规整成 11 位 09XXXXXXXXX(PayMongo/InstaPay 收款账号格式)
function normalizeGcashNumber(v) {
  let d = String(v || '').replace(/\D/g, '');
  if (d.startsWith('63') && d.length === 12) d = '0' + d.slice(2);
  else if (d.length === 10 && d.startsWith('9')) d = '0' + d;
  return d;
}

module.exports = {
  configured, isLive, PayMongoError,
  PAYMONGO_BIC, GCASH_BIC, MAYA_BIC, TRANSFER_EVENTS,
  getSettings, setSetting,
  wallets, defaultWallet, institutions,
  createTransfer, getTransfer, listTransfers, normalizeTransfer,
  listWebhooks, createWebhook, updateWebhook, enableWebhook, generateFundingQr,
  verifySignature, pesoToCents, centsToPeso, normalizeGcashNumber,
};
