'use strict';

const { buildDispatcher } = require('../providers/gpo/gpo-api.provider');
const vault = require('./gateway/credentialVault.service');

const GEO_URL = process.env.PROXY_HEALTH_GEO_URL || 'https://ipinfo.io/json';
const DEFAULT_TIMEOUT_MS = Number(process.env.PROXY_HEALTH_TIMEOUT_MS || 12000);

function buildProxyUrl(proxy, password) {
  const scheme = proxy.proxy_type === 'socks5' ? 'socks5'
               : proxy.proxy_type === 'https'  ? 'https'
               : 'http';
  const auth = proxy.username
    ? `${encodeURIComponent(proxy.username)}:${encodeURIComponent(password || '')}@`
    : '';
  return `${scheme}://${auth}${proxy.host}:${proxy.port}`;
}

function decryptProxyPassword(proxy) {
  if (!proxy?.password_enc) return null;
  try {
    return vault.decrypt(proxy.password_enc, proxy.password_iv, proxy.password_tag)?.password || null;
  } catch {
    return null;
  }
}

// Returns { ok, exit_ip?, country?, region?, city? }.
// Uses the same dispatcher path as the GPO API client, so the request exits
// through the configured proxy instead of the server's direct network.
async function detectViaProxy(proxy, password = null, timeoutMs = DEFAULT_TIMEOUT_MS) {
  const proxyUrl = buildProxyUrl(proxy, password);
  let dispatcher;
  try { dispatcher = buildDispatcher(proxyUrl); }
  catch { return { ok: false }; }

  try {
    const resp = await fetch(GEO_URL, {
      dispatcher,
      headers: { Accept: 'application/json', 'User-Agent': 'curl/8' },
      signal: AbortSignal.timeout(timeoutMs),
    });
    if (!resp.ok) return { ok: true };
    const body = await resp.json().catch(() => null);
    if (body?.ip) {
      return {
        ok: true,
        exit_ip: body.ip,
        country: body.country || null,
        region: body.region || null,
        city: body.city || null,
      };
    }
    return { ok: true };
  } catch {
    return { ok: false };
  }
}

async function updateProxyHealth(db, proxy, result) {
  if (result.ok && result.exit_ip) {
    await db.execute(
      `UPDATE ip_proxies
          SET last_checked_at=NOW(),
              last_check_ok=1,
              exit_ip=?,
              geo_country=?,
              geo_region=?,
              geo_city=?
        WHERE id=?`,
      [result.exit_ip, result.country || null, result.region || null, result.city || null, proxy.id]
    );
  } else {
    await db.execute(
      `UPDATE ip_proxies SET last_checked_at=NOW(), last_check_ok=? WHERE id=?`,
      [result.ok ? 1 : 0, proxy.id]
    );
  }
}

async function checkProxy(db, proxy) {
  const password = decryptProxyPassword(proxy);
  const result = await detectViaProxy(proxy, password);
  await updateProxyHealth(db, proxy, result);
  return result;
}

async function checkProxyById(db, id) {
  const [[proxy]] = await db.execute(
    `SELECT id, host, port, proxy_type, username, password_enc, password_iv, password_tag
       FROM ip_proxies
      WHERE id=?
      LIMIT 1`,
    [id]
  );
  if (!proxy) return null;
  const result = await checkProxy(db, proxy);
  return { proxy, result };
}

module.exports = {
  buildProxyUrl,
  detectViaProxy,
  decryptProxyPassword,
  updateProxyHealth,
  checkProxy,
  checkProxyById,
};
