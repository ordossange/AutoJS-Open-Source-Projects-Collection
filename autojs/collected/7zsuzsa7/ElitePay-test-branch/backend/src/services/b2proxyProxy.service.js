'use strict';

/**
 * B2Proxy 动态住宅代理 —— 账密提取模型(与 ipdeep 同构)。
 *
 * 官方「账密提取」接口说明:
 *   代理主机: global.B2Proxy.com:10000 (http/socks5 同一 host:port)
 *   用户名  : [account]-zone-custom-region-{cc}-session-<8位整数>-sessTime-{≤180}
 *   密码    : 子账户密码
 *   换 IP   : 换用户名里的 session(8 位整数)→ 新粘性出口 IP;同一 session 在 sessTime 内固定不变。
 *
 * 与 ipdeep 的唯一实质差异:session 必须是「8 位整数」。其余(拼用户名建 ip_proxies 行、
 * 换 session 轮换、池维护)完全一致。换 IP 的失败切换走 proxyResolver.rotateDynamicProxyUsername,
 * 它对 `-session-` token 已生成 8 位整数(见该函数),故 b2proxy 天然可用。
 */

const pool = require('../config/db');
const vault = require('./gateway/credentialVault.service');
const proxyHealth = require('./proxyHealth.service');

// B2Proxy 规格:session 为 8 位整数(10000000..99999999)。
const SESSION_MIN = 10000000;
const SESSION_MAX = 99999999;

function sessionId() {
  return String(SESSION_MIN + Math.floor(Math.random() * (SESSION_MAX - SESSION_MIN + 1)));
}

async function readB2proxyConfig() {
  const [rows] = await pool.execute(
    `SELECT setting_key, setting_value FROM system_settings WHERE group_name='b2proxy'`
  );
  const m = {};
  for (const r of rows) m[r.setting_key] = r.setting_value;
  return {
    host: (m.b2proxy_host || 'hk.rrp.bestgo.work').trim(),
    port: Number(m.b2proxy_port) || 10000,
    proxy_type: (m.b2proxy_proxy_type || 'socks5').trim(),
    account: (m.b2proxy_account || '').trim(),
    password: m.b2proxy_password || '',
    default_cc: (m.b2proxy_default_cc || 'PH').trim(),
    ttl: (m.b2proxy_ttl || '180').trim(),
    // 提前更换IP:1=是(IP 提前掉线时自动换新,避免卡死在死IP);0=否。默认 1。
    sess_auto: (m.b2proxy_sess_auto || '1').trim(),
    username_template: (m.b2proxy_username_template
      || '{account}-zone-custom-region-{cc}-session-{session}-sessTime-{ttl}-sessAuto-{auto}').trim(),
  };
}

function fillTemplate(template, vars) {
  return String(template || '').replace(/\{(\w+)\}/g, (_, key) => {
    const v = vars[key];
    return v == null ? '' : String(v);
  }).replace(/--+/g, '-').replace(/-$/g, '');
}

function b2proxyUsername(cfg, { cc, session = sessionId(), ttl = '' } = {}) {
  // B2Proxy 的 region 用小写国家码(接口说明示例 region-kr/region-ph)。
  const country = String(cc || cfg.default_cc || 'PH').trim();
  let username = fillTemplate(cfg.username_template, {
    account: cfg.account,
    cc: country,
    country: country,
    session,
    sessid: session,
    ttl: ttl || cfg.ttl || '',
    auto: cfg.sess_auto != null && cfg.sess_auto !== '' ? cfg.sess_auto : '1',
  });
  if (!/-sessAuto-[^-]+/.test(username)) {
    username += `-sessAuto-${cfg.sess_auto != null && cfg.sess_auto !== '' ? cfg.sess_auto : '1'}`;
  }
  return username;
}

/**
 * 从存储配置构建一组 B2Proxy 连接凭据。池生成与「迁移某行到 B2Proxy」共用。
 */
async function buildB2proxyCredentials({ cc } = {}) {
  const cfg = await readB2proxyConfig();
  if (!cfg.host || !cfg.port || !cfg.account || !cfg.password) {
    throw new Error('B2Proxy config missing: host/port/account/password');
  }
  const country = String(cc || cfg.default_cc || 'PH').trim();
  return {
    provider: 'b2proxy',
    host: cfg.host,
    port: cfg.port,
    proxy_type: cfg.proxy_type,
    username: b2proxyUsername(cfg, { cc: country, session: sessionId() }),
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

async function generateB2proxyProxies({ count = 1, cc, notes = 'B2Proxy' } = {}) {
  const cfg = await readB2proxyConfig();
  if (!cfg.host || !cfg.port || !cfg.account || !cfg.password) {
    throw new Error('B2Proxy config missing: host/port/account/password');
  }

  const total = Math.min(Math.max(Number(count) || 1, 1), 200);
  const country = String(cc || cfg.default_cc || 'PH').trim();
  const enc = vault.encrypt({ password: cfg.password });
  let seq = await nextProxySeq();
  const ids = [];

  for (let i = 0; i < total; i += 1) {
    seq += 1;
    const username = b2proxyUsername(cfg, { cc: country, session: sessionId() });
    const [r] = await pool.execute(
      `INSERT INTO ip_proxies
         (label, host, port, proxy_type, username, password_enc, password_iv, password_tag, region, status, notes, provider)
       VALUES (?,?,?,?,?,?,?,?,?,?,?,'b2proxy')`,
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

// 与 ipdeep 一致:统计「active + 未被账号绑定」的可用代理候选(供应商无关的共享池)。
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

async function ensureB2proxyPool({ minAvailable = 5, createCount = 20 } = {}) {
  const min = Math.max(Number(minAvailable) || 0, 0);
  const count = Math.max(Number(createCount) || 0, 0);
  if (!min || !count) return { created: 0, available: await countAvailableProxyCandidates() };

  const available = await countAvailableProxyCandidates();
  if (available >= min) return { created: 0, available };

  const cfg = await readB2proxyConfig();
  const result = await generateB2proxyProxies({
    count,
    cc: process.env.B2PROXY_AUTO_CC || cfg.default_cc || 'ph',
    notes: 'B2Proxy auto',
  });
  console.log(`[b2proxy] available proxy candidates ${available}<${min}; created ${result.created} ${cfg.default_cc} proxies`);
  return { ...result, available };
}

function rotateUsername(username) {
  if (!username) return null;
  // b2proxy session 必须是 8 位整数。
  const next = sessionId();
  let rotated = null;
  if (username.includes('-session-')) rotated = username.replace(/-session-[^-]+/, `-session-${next}`);
  else if (username.includes('-sessid-')) rotated = username.replace(/-sessid-[^-]+/, `-sessid-${next}`);
  if (rotated && !/-sessAuto-[^-]+/.test(rotated)) rotated += '-sessAuto-1';
  if (rotated) return rotated;
  return null;
}

async function rotateB2proxyProxy(id, db = pool) {
  const [[proxy]] = await db.execute(
    `SELECT id, host, port, proxy_type, username, password_enc, password_iv, password_tag
       FROM ip_proxies WHERE id=?`,
    [id]
  );
  if (!proxy) throw Object.assign(new Error('Not found'), { status: 404 });

  const username = rotateUsername(proxy.username);
  if (!username) {
    throw new Error('该代理不是支持 session 的 B2Proxy 动态代理，无法换 IP');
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

module.exports = {
  readB2proxyConfig,
  sessionId,
  b2proxyUsername,
  buildB2proxyCredentials,
  generateB2proxyProxies,
  countAvailableProxyCandidates,
  ensureB2proxyPool,
  rotateB2proxyProxy,
};
