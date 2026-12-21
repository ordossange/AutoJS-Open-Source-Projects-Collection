'use strict';
/**
 * 探测 Coins /openapi/fiat/v1/ 这组接口的签名口径(文档没写死,试出来)。
 *
 * 用法(在网关 backend 目录):
 *   node scripts/probe-coins-checkout-auth.js
 *
 * 原理:拿 status-check 查一个不存在的单(纯只读,不建单不动钱),把几种常见签名拼法各打一遍。
 *   · 报「单不存在」之类的业务错  → 这种拼法的鉴权过了,就是它
 *   · 报签名/鉴权错              → 换下一种
 * 全部失败就把输出发给 Coins techops,让他们给准确定义。
 *
 * 密钥只从 .env 读,全程不打印。
 */
require('dotenv').config();
const crypto = require('crypto');

const BASE = (process.env.COINS_BIZ_API_BASE || 'https://api.pro.coins.ph').replace(/\/$/, '');
const KEY = process.env.COINS_BIZ_API_KEY || '';
const SECRET = process.env.COINS_BIZ_API_SECRET || '';
const PATH = '/openapi/fiat/v1/checkout/status-check';
const REQUEST_ID = 'probe-not-exist-' + Date.now();
const RECV = 10000;

const hmac = (s) => crypto.createHmac('sha256', SECRET).update(s).digest('hex');
const enc = encodeURIComponent;

// 业务参数(不含 timestamp/recvWindow/signature)
const bizParams = { requestId: REQUEST_ID };

function joinPairs(obj, { sort = false } = {}) {
  const entries = Object.entries(obj).filter(([, v]) => v !== undefined && v !== null && v !== '');
  if (sort) entries.sort(([a], [b]) => (a < b ? -1 : a > b ? 1 : 0));
  return entries.map(([k, v]) => `${enc(k)}=${enc(v)}`).join('&');
}

// 每个候选返回 { name, url, headers, note }
function candidates() {
  const ts = Date.now();
  const withTs = { ...bizParams, recvWindow: RECV, timestamp: ts };
  const qUnsorted = joinPairs(withTs);
  const qSorted = joinPairs(withTs, { sort: true });
  const qNoTs = joinPairs({ ...bizParams, recvWindow: RECV }, { sort: true });
  const apiKeyHeader = { 'X-COINS-APIKEY': KEY };

  return [
    { name: 'A. query 签名(同 /openapi/v1/account:签 query 原序,signature 进 query)',
      url: `${BASE}${PATH}?${qUnsorted}&signature=${hmac(qUnsorted)}`, headers: apiKeyHeader },

    { name: 'B. query 签名但按字典序排序后再签',
      url: `${BASE}${PATH}?${qSorted}&signature=${hmac(qSorted)}`, headers: apiKeyHeader },

    { name: 'C. header 签名:签 query 串(含 timestamp),Timestamp/Signature 走 header',
      url: `${BASE}${PATH}?${qUnsorted}`,
      headers: { ...apiKeyHeader, Timestamp: String(ts), Signature: hmac(qUnsorted) } },

    { name: 'D. header 签名:签「字典序 query(不含 timestamp)」',
      url: `${BASE}${PATH}?${qNoTs}`,
      headers: { ...apiKeyHeader, Timestamp: String(ts), Signature: hmac(qNoTs) } },

    { name: 'E. header 签名:签「timestamp + 字典序 query」',
      url: `${BASE}${PATH}?${qNoTs}`,
      headers: { ...apiKeyHeader, Timestamp: String(ts), Signature: hmac(String(ts) + qNoTs) } },

    { name: 'F. header 签名:签「METHOD + path + timestamp + query」',
      url: `${BASE}${PATH}?${qNoTs}`,
      headers: { ...apiKeyHeader, Timestamp: String(ts), Signature: hmac('GET' + PATH + ts + qNoTs) } },

    { name: 'G. header 签名:签 timestamp 单独一项',
      url: `${BASE}${PATH}?${qNoTs}`,
      headers: { ...apiKeyHeader, Timestamp: String(ts), Signature: hmac(String(ts)) } },
  ];
}

(async () => {
  if (!KEY || !SECRET) { console.error('✗ .env 里 COINS_BIZ_API_KEY / COINS_BIZ_API_SECRET 未配置'); process.exit(1); }
  console.log(`探测 ${PATH}`);
  console.log(`用一个不存在的单号:${REQUEST_ID}(只读,不建单)\n`);

  const hits = [];
  for (const c of candidates()) {
    let line;
    try {
      const res = await fetch(c.url, { method: 'GET', headers: c.headers });
      const text = (await res.text()).slice(0, 220).replace(/\s+/g, ' ');
      // 鉴权类失败的特征词;命中说明这种拼法不对
      const authFail = res.status === 401 || res.status === 403 ||
        /signature|unauthor|api[- ]?key|forbidden|invalid.*(sign|key|timestamp)|permission/i.test(text);
      line = `HTTP ${res.status} ${authFail ? '✗ 鉴权未过' : '✓ 鉴权过了(业务错即成功)'} | ${text}`;
      if (!authFail) hits.push(c.name);
    } catch (e) {
      line = `✗ 请求失败: ${e.message}`;
    }
    console.log(`${c.name}\n   ${line}\n`);
  }

  if (hits.length) {
    console.log('===> 可用的签名口径:');
    for (const h of hits) console.log('     ' + h);
  } else {
    console.log('===> 没有一种通过。把上面整段输出发给 Coins techops,让他们给出 fiat 接口的准确签名定义。');
  }
  process.exit(0);
})();
