'use strict';

const crypto = require('crypto');
const pool = require('../config/db');
const vault = require('./gateway/credentialVault.service');
const proxyHealth = require('./proxyHealth.service');

// IPDeep's spec: the session value is a NUMBER between 10000 and 9999999999.
//
// This used to emit `${unixSeconds}_${5 digits}` — not a number at all, and 16
// characters wide. Whatever IPDeep did with that (most likely reading the
// leading digits and stopping at the underscore) left the effective session
// keyed on the current second, so every proxy created or rotated in the same
// batch carried a near-identical value. That is the signature we measured:
// proxies whose sessions were established 4-5 seconds apart kept landing on one
// exit IP, in groups that reproduced across snapshots and even moved together.
//
// Drawing uniformly across the full documented range removes the correlation
// between when a session was made and what it looks like.
const SESSION_MIN = 10000;
const SESSION_MAX = 9999999999;

function sessionId() {
  return String(SESSION_MIN + Math.floor(Math.random() * (SESSION_MAX - SESSION_MIN + 1)));
}

async function readIpdeepConfig() {
  const [rows] = await pool.execute(
    `SELECT setting_key, setting_value FROM system_settings WHERE group_name='ipdeep'`
  );
  const m = {};
  for (const r of rows) m[r.setting_key] = r.setting_value;
  return {
    host: (m.ipdeep_host || '').trim(),
    port: Number(m.ipdeep_port) || 0,
    proxy_type: (m.ipdeep_proxy_type || 'socks5').trim(),
    account: (m.ipdeep_account || '').trim(),
    password: m.ipdeep_password || '',
    default_cc: (m.ipdeep_default_cc || 'PH').trim(),
    default_state: (m.ipdeep_default_state || '').trim(),
    default_city: (m.ipdeep_default_city || '').trim(),
    // 粘性时长(分钟)。须 ≥ 代理持有租约(PROXY_LEASE_TTL_MS,默认180),否则出口 IP 会在
    // 租约内静默轮换,导致 gpo_session_ip 过期、在线账号查重失效。与 b2proxy(默认180)对齐。
    ttl: (m.ipdeep_ttl || '180').trim(),
    username_template: (m.ipdeep_username_template || '{account}-res-country-{cc}-session-{session}-sessiontime-{ttl}').trim(),
    api_base: (m.ipdeep_api_base || 'https://openapi.ipdeep.com').trim(),
    api_key: (m.ipdeep_api_key || process.env.IPDEEP_API_KEY || '').trim(),
    api_secret: (m.ipdeep_api_secret || process.env.IPDEEP_API_SECRET || '').trim(),
  };
}

function fillTemplate(template, vars) {
  return String(template || '').replace(/\{(\w+)\}/g, (_, key) => {
    const v = vars[key];
    return v == null ? '' : String(v);
  }).replace(/--+/g, '-').replace(/-@/g, '@').replace(/-$/g, '');
}

function ipdeepUsername(cfg, { cc, state = '', city = '', session = sessionId(), ttl = '' } = {}) {
  const country = String(cc || cfg.default_cc || 'PH').trim();
  const stateCode = String(state || '').trim();
  const cityCode = String(city || '').trim();
  return fillTemplate(cfg.username_template, {
    account: cfg.account,
    cc: country,
    country: country,
    state: stateCode,
    city: cityCode,
    session,
    sessid: session,
    ttl: ttl || cfg.ttl || '',
  });
}

/**
 * Build a fresh set of IPDeep connection credentials from the stored config.
 * Shared by pool generation and by migrating an existing row to IPDeep.
 */
async function buildIpdeepCredentials({ cc, state = '', city = '' } = {}) {
  const cfg = await readIpdeepConfig();
  if (!cfg.host || !cfg.port || !cfg.account || !cfg.password) {
    throw new Error('IPDeep config missing: host/port/account/password');
  }
  const country = String(cc || cfg.default_cc || 'PH').trim();
  const stateCode = String(state || cfg.default_state || '').trim();
  const cityCode = String(city || cfg.default_city || '').trim();
  return {
    provider: 'ipdeep',
    host: cfg.host,
    port: cfg.port,
    proxy_type: cfg.proxy_type,
    username: ipdeepUsername(cfg, { cc: country, state: stateCode, city: cityCode, session: sessionId() }),
    password: cfg.password,
    region: country,
  };
}

async function nextProxySeq() {
  const [[{ maxSeq }]] = await pool.execute(
    `SELECT COALESCE(MAX(CAST(SUBSTRING(label,3) AS UNSIGNED)),0) AS maxSeq
       FROM ip_proxies
      WHERE label REGEXP '^IP[0-9]+$'`
  );
  return Number(maxSeq || 0);
}

async function generateIpdeepProxies({ count = 1, cc, state = '', city = '', notes = 'IPDeep' } = {}) {
  const cfg = await readIpdeepConfig();
  if (!cfg.host || !cfg.port || !cfg.account || !cfg.password) {
    throw new Error('IPDeep config missing: host/port/account/password');
  }

  const total = Math.min(Math.max(Number(count) || 1, 1), 200);
  const country = String(cc || cfg.default_cc || 'PH').trim();
  const stateCode = String(state || cfg.default_state || '').trim();
  const cityCode = String(city || cfg.default_city || '').trim();
  const enc = vault.encrypt({ password: cfg.password });
  let seq = await nextProxySeq();
  const ids = [];

  for (let i = 0; i < total; i += 1) {
    seq += 1;
    const username = ipdeepUsername(cfg, { cc: country, state: stateCode, city: cityCode, session: sessionId() });
    const [r] = await pool.execute(
      `INSERT INTO ip_proxies
         (label, host, port, proxy_type, username, password_enc, password_iv, password_tag, region, status, notes, provider)
       VALUES (?,?,?,?,?,?,?,?,?,?,?,'ipdeep')`,
      [
        `IP${String(seq).padStart(3, '0')}`,
        cfg.host,
        cfg.port,
        cfg.proxy_type,
        username,
        enc.enc,
        enc.iv,
        enc.tag,
        country,
        'active',
        notes,
      ]
    );
    ids.push(r.insertId);
  }
  return { created: ids.length, ids };
}

async function countAvailableProxyCandidates() {
  const [[row]] = await pool.execute(
    `SELECT COUNT(*) AS n
       FROM ip_proxies p
      WHERE p.status='active'
        AND (p.last_check_ok IS NULL OR p.last_check_ok=1 OR p.username LIKE '%-sessid-%' OR p.username LIKE '%-session-%')
        AND NOT EXISTS (SELECT 1 FROM gpo_protocol_accounts a WHERE a.proxy_id=p.id)`
  );
  return Number(row?.n || 0);
}

async function ensureIpdeepPool({ minAvailable = 5, createCount = 20 } = {}) {
  const min = Math.max(Number(minAvailable) || 0, 0);
  const count = Math.max(Number(createCount) || 0, 0);
  if (!min || !count) return { created: 0, available: await countAvailableProxyCandidates() };

  const available = await countAvailableProxyCandidates();
  if (available >= min) return { created: 0, available };

  const cfg = await readIpdeepConfig();
  const result = await generateIpdeepProxies({
    count,
    cc: process.env.IPDEEP_AUTO_CC || cfg.default_cc || 'PH',
    state: process.env.IPDEEP_AUTO_STATE || cfg.default_state || '',
    city: process.env.IPDEEP_AUTO_CITY || cfg.default_city || '',
    notes: 'IPDeep auto Manila',
  });
  console.log(`[ipdeep] available proxy candidates ${available}<${min}; created ${result.created} Manila proxies`);
  return { ...result, available };
}

function rotateUsername(username) {
  if (!username) return null;
  const next = sessionId();
  if (username.includes('-sessid-')) return username.replace(/-sessid-[^-]+/, `-sessid-${next}`);
  if (username.includes('-session-')) return username.replace(/-session-[^-]+/, `-session-${next}`);
  return null;
}

async function rotateIpdeepProxy(id, db = pool) {
  const [[proxy]] = await db.execute(
    `SELECT id, host, port, proxy_type, username, password_enc, password_iv, password_tag
       FROM ip_proxies WHERE id=?`,
    [id]
  );
  if (!proxy) throw Object.assign(new Error('Not found'), { status: 404 });

  const username = rotateUsername(proxy.username);
  if (!username) {
    throw new Error('该代理不是支持 sessid/session 的 IPDeep 动态代理，无法换 IP');
  }

  await db.execute(
    `UPDATE ip_proxies SET username=?, last_check_ok=NULL, updated_at=NOW() WHERE id=?`,
    [username, proxy.id]
  );

  await new Promise(resolve => setTimeout(resolve, 2000));
  const password = proxyHealth.decryptProxyPassword(proxy);
  let result = await proxyHealth.detectViaProxy({ ...proxy, username }, password);
  if (!result.ok) {
    await new Promise(resolve => setTimeout(resolve, 2000));
    result = await proxyHealth.detectViaProxy({ ...proxy, username }, password);
  }
  await proxyHealth.updateProxyHealth(db, proxy, result);

  return {
    ok: result.ok,
    id: proxy.id,
    username,
    exit_ip: result.exit_ip || null,
    geo_country: result.country || null,
    geo_region: result.region || null,
    geo_city: result.city || null,
  };
}

function encryptOpenApiData(key, secret, data) {
  const aesKey = crypto.createHash('sha256').update(`${key}${secret}`).digest('hex').slice(0, 32);
  const iv = Buffer.alloc(16, 0);
  const cipher = crypto.createCipheriv('aes-256-cbc', Buffer.from(aesKey), iv);
  const json = JSON.stringify(data || {});
  return Buffer.concat([cipher.update(json, 'utf8'), cipher.final()]).toString('base64');
}

function signOpenApiParams(params, secret) {
  const source = Object.keys(params)
    .filter(k => params[k] !== undefined && params[k] !== null && k !== 'sign')
    .sort()
    .map(k => `${k}=${params[k]}`)
    .join('&') + secret;
  return crypto.createHash('sha256').update(source).digest('hex');
}

module.exports = {
  readIpdeepConfig,
  sessionId,
  ipdeepUsername,
  buildIpdeepCredentials,
  generateIpdeepProxies,
  countAvailableProxyCandidates,
  ensureIpdeepPool,
  rotateIpdeepProxy,
  encryptOpenApiData,
  signOpenApiParams,
};
