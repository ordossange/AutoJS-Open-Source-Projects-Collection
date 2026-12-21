'use strict';

const express = require('express');
const pool    = require('../../config/db');
const vault   = require('../../services/gateway/credentialVault.service');
const adminAuth = require('../../middleware/adminAuth');
const proxyHealth = require('../../services/proxyHealth.service');
const ipdeepProxy = require('../../services/ipdeepProxy.service');
const b2proxyProxy = require('../../services/b2proxyProxy.service');
const proxyDedupe = require('../../services/proxyDedupe.service');

const router = express.Router();
router.use(adminAuth);

const COLS = `p.id, p.label, p.host, p.port, p.proxy_type, p.username, p.region, p.provider,
  p.exit_ip, p.geo_country, p.geo_region, p.geo_city,
  p.status, p.last_checked_at, p.last_check_ok, p.notes, p.created_at, p.updated_at,
  (p.password_enc IS NOT NULL) AS has_password,
  (EXISTS (SELECT 1 FROM gpo_protocol_accounts a WHERE a.proxy_id = p.id)) AS is_used,
  (p.lease_until IS NOT NULL AND p.lease_until > NOW()) AS is_leased,
  (SELECT CONCAT_WS(' / ', COALESCE(a.gpo_code, ''), a.mobile_no)
     FROM gpo_protocol_accounts a WHERE a.proxy_id=p.id ORDER BY a.id LIMIT 1) AS bound_account`;

function isDynamicProxyRow(p) {
  return /-(sessid|session)-/.test(p?.username || '');
}

let proxyHealthNormalizeRunning = false;
async function normalizeProxyHealthForList() {
  if (proxyHealthNormalizeRunning) return;
  proxyHealthNormalizeRunning = true;
  const max = Math.min(Math.max(Number(process.env.IP_PROXY_LIST_AUTO_CHECK_LIMIT || 30), 0), 100);
  try {
    if (!max) return;

    const [rows] = await pool.execute(
      `SELECT id, username, last_check_ok
         FROM ip_proxies
        WHERE status='active'
          AND (last_check_ok IS NULL OR last_check_ok=0)
        ORDER BY last_check_ok IS NULL DESC, last_checked_at IS NULL DESC, last_checked_at ASC, id ASC
        LIMIT ${max}`
    );
    if (!rows.length) return;

    for (const p of rows) {
      try {
        if (p.last_check_ok === null) {
          const checked = await proxyHealth.checkProxyById(pool, p.id);
          if (checked?.result?.ok) continue;
        }
        if (isDynamicProxyRow(p)) {
          await rotateProxyById(p.id);
        }
      } catch (err) {
        await pool.execute(
          `UPDATE ip_proxies SET last_checked_at=NOW(), last_check_ok=0 WHERE id=?`,
          [p.id]
        ).catch(() => {});
        console.warn(`[ipProxies] auto health normalize skipped proxy#${p.id}: ${err.message}`);
      }
    }
  } finally {
    proxyHealthNormalizeRunning = false;
  }
}

// GET /admin/ip-proxies
router.get('/', async (req, res) => {
  const { status, region, provider } = req.query;
  normalizeProxyHealthForList().catch(err => console.warn('[ipProxies] auto health normalize failed:', err.message));
  let sql = `SELECT ${COLS} FROM ip_proxies p WHERE 1=1`;
  const params = [];
  if (status) { sql += ' AND p.status=?'; params.push(status); }
  if (region) { sql += ' AND p.region=?'; params.push(region); }
  if (provider) { sql += ' AND COALESCE(p.provider,\'manual\')=?'; params.push(provider); }
  sql += ' ORDER BY p.region, p.label';
  const [rows] = await pool.execute(sql, params);
  res.ok(rows);
});

// POST /admin/ip-proxies
router.post('/', async (req, res) => {
  const { label, host, port, proxy_type, username, password, region, status, notes } = req.body;
  if (!host || !port) return res.fail('host, port required');

  let pwd_enc = null, pwd_iv = null, pwd_tag = null;
  if (password) {
    const enc = vault.encrypt({ password });
    pwd_enc = enc.enc; pwd_iv = enc.iv; pwd_tag = enc.tag;
  }

  // Label is optional; default to a sequential IP### handle (same as bulk import).
  let finalLabel = (label || '').trim();
  if (!finalLabel) {
    const [[{ n }]] = await pool.execute('SELECT COUNT(*) AS n FROM ip_proxies');
    finalLabel = `IP${String(Number(n) + 1).padStart(3, '0')}`;
  }

  const [result] = await pool.execute(
    `INSERT INTO ip_proxies
       (label, host, port, proxy_type, username, password_enc, password_iv, password_tag, region, status, notes)
     VALUES (?,?,?,?,?,?,?,?,?,?,?)`,
    [finalLabel, host, Number(port), proxy_type || 'http', username || null,
     pwd_enc, pwd_iv, pwd_tag,
     region || null, status || 'active', notes || null]
  );
  const [rows] = await pool.execute(`SELECT ${COLS} FROM ip_proxies p WHERE p.id=?`, [result.insertId]);
  res.ok(rows[0]);
});

// PATCH /admin/ip-proxies/:id
router.patch('/:id', async (req, res) => {
  const { label, host, port, proxy_type, username, password, region, status, notes } = req.body;
  const sets = [];
  const params = [];

  if (label      !== undefined) { sets.push('label=?');      params.push(label); }
  if (host       !== undefined) { sets.push('host=?');       params.push(host); }
  if (port       !== undefined) { sets.push('port=?');       params.push(Number(port)); }
  if (proxy_type !== undefined) { sets.push('proxy_type=?'); params.push(proxy_type); }
  if (username   !== undefined) { sets.push('username=?');   params.push(username || null); }
  if (region     !== undefined) { sets.push('region=?');     params.push(region || null); }
  if (status     !== undefined) { sets.push('status=?');     params.push(status); }
  if (notes      !== undefined) { sets.push('notes=?');      params.push(notes || null); }

  if (password) {
    const enc = vault.encrypt({ password });
    sets.push('password_enc=?', 'password_iv=?', 'password_tag=?');
    params.push(enc.enc, enc.iv, enc.tag);
  }

  if (!sets.length) return res.fail('Nothing to update');
  params.push(req.params.id);
  await pool.execute(`UPDATE ip_proxies SET ${sets.join(',')} WHERE id=?`, params);
  const [rows] = await pool.execute(`SELECT ${COLS} FROM ip_proxies p WHERE p.id=?`, [req.params.id]);
  res.ok(rows[0] || {});
});

// POST /admin/ip-proxies/bulk
router.post('/bulk', async (req, res) => {
  const { lines, proxy_type, region, status } = req.body;
  if (!Array.isArray(lines) || !lines.length) return res.fail('lines array required');

  // Get current max sequential label number for auto-naming (IP001, IP002, ...)
  const [[{ maxSeq }]] = await pool.execute(
    `SELECT COALESCE(MAX(CAST(SUBSTRING(label,3) AS UNSIGNED)),0) AS maxSeq
     FROM ip_proxies WHERE label REGEXP '^IP[0-9]+$'`
  );
  let seq = Number(maxSeq);

  const results = { imported: 0, failed: 0, errors: [] };

  for (const raw of lines) {
    const parsed = parseProxyLine(raw);
    if (!parsed) {
      results.failed++;
      results.errors.push(`Invalid format: ${raw}`);
      continue;
    }
    const { host, port, username, password } = parsed;
    let pwd_enc = null, pwd_iv = null, pwd_tag = null;
    if (password) {
      const enc = vault.encrypt({ password });
      pwd_enc = enc.enc; pwd_iv = enc.iv; pwd_tag = enc.tag;
    }
    seq++;
    const label = `IP${String(seq).padStart(3, '0')}`;
    try {
      await pool.execute(
        `INSERT INTO ip_proxies
           (label, host, port, proxy_type, username, password_enc, password_iv, password_tag, region, status)
         VALUES (?,?,?,?,?,?,?,?,?,?)`,
        [label, host, port, proxy_type || 'http',
         username, pwd_enc, pwd_iv, pwd_tag,
         region || null, status || 'active']
      );
      results.imported++;
    } catch (e) {
      seq--;
      results.failed++;
      results.errors.push(`DB error (${host}:${port}): ${e.message}`);
    }
  }

  res.ok(results);
});

// DELETE /admin/ip-proxies/bulk-delete
router.post('/bulk-delete', async (req, res) => {
  const { ids } = req.body;
  if (!Array.isArray(ids) || !ids.length) return res.fail('ids array required');
  const placeholders = ids.map(() => '?').join(',');
  const [result] = await pool.execute(`DELETE FROM ip_proxies WHERE id IN (${placeholders})`, ids);
  res.ok({ deleted: result.affectedRows });
});

// PATCH /admin/ip-proxies/bulk-edit
router.patch('/bulk-edit', async (req, res) => {
  const { ids, proxy_type, region, status } = req.body;
  if (!Array.isArray(ids) || !ids.length) return res.fail('ids array required');
  const sets = []; const params = [];
  if (proxy_type !== undefined) { sets.push('proxy_type=?'); params.push(proxy_type); }
  if (region     !== undefined) { sets.push('region=?');     params.push(region || null); }
  if (status     !== undefined) { sets.push('status=?');     params.push(status); }
  if (!sets.length) return res.fail('Nothing to update');
  const placeholders = ids.map(() => '?').join(',');
  params.push(...ids);
  const [result] = await pool.execute(
    `UPDATE ip_proxies SET ${sets.join(',')} WHERE id IN (${placeholders})`, params
  );
  res.ok({ updated: result.affectedRows });
});

// DELETE /admin/ip-proxies/:id
router.delete('/:id', async (req, res) => {
  await pool.execute('DELETE FROM ip_proxies WHERE id=?', [req.params.id]);
  res.ok({ deleted: true });
});

// POST /admin/ip-proxies/:id/test
router.post('/:id/test', async (req, res) => {
  const checked = await proxyHealth.checkProxyById(pool, req.params.id);
  if (!checked) return res.fail('Not found', 404);
  const { proxy, result: r } = checked;
  res.ok({ ok: r.ok, id: proxy.id, exit_ip: r.exit_ip || null, geo_country: r.country || null, geo_region: r.region || null, geo_city: r.city || null });
});

function parseProxyLine(line) {
  line = (line || '').trim();
  if (!line || line.startsWith('#')) return null;

  // Strip protocol prefix: http:// https:// socks5:// socks4://
  line = line.replace(/^(https?|socks[45]):\/\//i, '');

  let host, port, username, password;

  if (line.includes('@')) {
    // Two possible layouts:
    //   A) host:port@user:pass  (host-first)
    //   B) user:pass@host:port  (creds-first — common in some providers)
    const atIdx = line.lastIndexOf('@');
    const before = line.slice(0, atIdx);
    const after  = line.slice(atIdx + 1);

    // Determine which side is host:port by checking if the port is numeric
    const afterColon = after.lastIndexOf(':');
    const afterPort  = afterColon >= 0 ? parseInt(after.slice(afterColon + 1), 10) : NaN;

    if (Number.isFinite(afterPort) && afterPort > 0 && afterPort <= 65535) {
      // B) user:pass@host:port
      host = after.slice(0, afterColon);
      port = afterPort;
      const credColon = before.indexOf(':');
      username = credColon >= 0 ? before.slice(0, credColon) : before;
      password = credColon >= 0 ? before.slice(credColon + 1) : null;
    } else {
      // A) host:port@user:pass
      const beforeColon = before.lastIndexOf(':');
      if (beforeColon < 0) return null;
      host = before.slice(0, beforeColon);
      port = parseInt(before.slice(beforeColon + 1), 10);
      const credColon = after.indexOf(':');
      username = credColon >= 0 ? after.slice(0, credColon) : after;
      password = credColon >= 0 ? after.slice(credColon + 1) : null;
    }
  } else {
    // host:port[:user[:pass]]
    const parts = line.split(':');
    if (parts.length < 2) return null;
    host     = parts[0];
    port     = parseInt(parts[1], 10);
    username = parts[2] || null;
    password = parts.length > 3 ? parts.slice(3).join(':') : null;
  }

  if (!host || !Number.isFinite(port) || port < 1 || port > 65535) return null;
  return { host: host.trim(), port, username: username?.trim() || null, password: password || null };
}

// POST /admin/ip-proxies/ipdeep-generate  { count, cc?, state?, city? }
router.post('/ipdeep-generate', async (req, res) => {
  try {
    const result = await ipdeepProxy.generateIpdeepProxies({
      count: req.body.count,
      cc: req.body.cc,
      state: req.body.state,
      city: req.body.city,
      notes: 'IPDeep',
    });
    res.ok(result);
  } catch (err) {
    res.fail('请先在系统参数(分组 ipdeep)里配置 IPDeep 主机/端口/账号/提取密码: ' + err.message);
  }
});

// POST /admin/ip-proxies/b2proxy-generate  { count, cc? }
router.post('/b2proxy-generate', async (req, res) => {
  try {
    const result = await b2proxyProxy.generateB2proxyProxies({
      count: req.body.count,
      cc: req.body.cc,
      notes: 'B2Proxy',
    });
    res.ok(result);
  } catch (err) {
    res.fail('请先在系统参数(分组 b2proxy)里配置 B2Proxy 主机/端口/子账户/密码: ' + err.message);
  }
});

const sleep = (ms) => new Promise(r => setTimeout(r, ms));

// Rewrite one proxy row to another vendor's gateway + credentials.
//
// The bound protocol account keeps the same ip_proxies.id, so no rebinding is
// needed — but the row is live, so the health columns are left untouched while
// the new credentials are being probed: blanking last_check_ok mid-flight would
// make resolveProxyForMobile treat the account's proxy as dead and fail it over
// to a different row. On a failed probe the original credentials are restored,
// so a half-migrated row can never survive.
async function migrateProxyToProvider(id, provider, geo, verify = true) {
  const [[row]] = await pool.execute(
    `SELECT p.id, p.label, p.host, p.port, p.proxy_type, p.username, p.provider,
            p.password_enc, p.password_iv, p.password_tag, p.region, p.notes,
            (SELECT CONCAT_WS(' / ', COALESCE(a.gpo_code, ''), a.mobile_no)
               FROM gpo_protocol_accounts a WHERE a.proxy_id=p.id ORDER BY a.id LIMIT 1) AS bound_account
       FROM ip_proxies p WHERE p.id=? LIMIT 1`,
    [id]
  );
  if (!row) return { id, ok: false, error: 'Not found' };

  const creds = provider === 'ipdeep'  ? await ipdeepProxy.buildIpdeepCredentials(geo)
              : provider === 'b2proxy' ? await b2proxyProxy.buildB2proxyCredentials(geo)
              : (() => { throw new Error(`unsupported provider: ${provider}`); })();
  const enc = vault.encrypt({ password: creds.password });

  // Keep operator-written notes; only refresh the auto-generated vendor tag.
  const VENDOR_TAG = { ipdeep: 'IPDeep', b2proxy: 'B2Proxy' };
  const notes = /^(ipdeep|b2proxy)\b/i.test(row.notes || '')
    ? (VENDOR_TAG[provider] || row.notes)
    : row.notes;

  const applyCreds = (p) => pool.execute(
    `UPDATE ip_proxies
        SET provider=?, host=?, port=?, proxy_type=?, username=?,
            password_enc=?, password_iv=?, password_tag=?, region=?, notes=?, updated_at=NOW()
      WHERE id=?`,
    [p.provider, p.host, p.port, p.proxy_type, p.username,
     p.password_enc, p.password_iv, p.password_tag, p.region, p.notes, id]
  );

  await applyCreds({
    provider: creds.provider, host: creds.host, port: creds.port,
    proxy_type: creds.proxy_type, username: creds.username,
    password_enc: enc.enc, password_iv: enc.iv, password_tag: enc.tag,
    region: creds.region, notes,
  });

  const base = { id, label: row.label, from: row.provider || 'manual', to: creds.provider, bound_account: row.bound_account };
  if (!verify) return { ...base, ok: true, verified: false };

  // Dynamic tunnels need a moment to provision the new session.
  await sleep(2000);
  let result = await proxyHealth.detectViaProxy(creds, creds.password);
  if (!result.ok) {
    await sleep(2000);
    result = await proxyHealth.detectViaProxy(creds, creds.password);
  }

  if (result.ok) {
    await proxyHealth.updateProxyHealth(pool, { id }, result);
    return { ...base, ok: true, verified: true, exit_ip: result.exit_ip || null, geo_country: result.country || null, geo_city: result.city || null };
  }

  await applyCreds(row); // restore — the account keeps working on its old proxy
  return { ...base, ok: false, error: '新凭据拨测失败，已回滚为原代理' };
}

// POST /admin/ip-proxies/bulk-migrate  { ids, provider, cc?, state?, city?, verify? }
router.post('/bulk-migrate', async (req, res) => {
  const ids = Array.isArray(req.body?.ids) ? req.body.ids.map(Number).filter(Boolean) : [];
  const provider = String(req.body?.provider || 'ipdeep').trim();
  if (!ids.length) return res.fail('ids 不能为空');
  if (!['ipdeep', 'b2proxy'].includes(provider)) return res.fail('provider 只能是 ipdeep / b2proxy');

  const geo = { cc: req.body?.cc, state: req.body?.state || '', city: req.body?.city || '' };
  const verify = req.body?.verify !== false;

  // Rows are migrated serially and a verified one costs ~3s (2s settle + probe),
  // or ~28s when both probe attempts time out. Past roughly a minute nginx
  // answers 504 while this loop keeps running — the operator sees a failure,
  // can't tell which rows were done, and retries over a migration still in
  // flight. Cap the batch instead so every call answers within the proxy limit.
  const MAX_PER_CALL = verify ? 10 : 50;
  if (ids.length > MAX_PER_CALL) {
    return res.fail(`一次最多修改 ${MAX_PER_CALL} 条${verify ? '（逐条拨测较慢，取消拨测可放宽到 50 条）' : ''}，当前选了 ${ids.length} 条，请分批操作`);
  }

  // Fail fast on a bad vendor config instead of rewriting rows one by one.
  try {
    if (provider === 'ipdeep') await ipdeepProxy.buildIpdeepCredentials(geo);
    else if (provider === 'b2proxy') await b2proxyProxy.buildB2proxyCredentials(geo);
  } catch (err) {
    return res.fail(`请先在系统参数(分组 ${provider})里配置该供应商的主机/账号/密码: ${err.message}`);
  }

  const results = [];
  for (const id of ids) {
    try {
      results.push(await migrateProxyToProvider(id, provider, geo, verify));
    } catch (err) {
      results.push({ id, ok: false, error: err.message });
    }
  }
  res.ok({
    results,
    total: ids.length,
    succeeded: results.filter(r => r.ok).length,
    failed: results.filter(r => !r.ok).length,
  });
});

// Vendor of a proxy row: the provider column, falling back to the pre-column
// heuristics for rows that predate the 20260801 migration.
async function proxyProvider(id) {
  const [[p]] = await pool.execute(
    `SELECT provider, notes, username FROM ip_proxies WHERE id=? LIMIT 1`, [id]
  );
  if (p?.provider) return p.provider;
  if (/ipdeep/i.test(p?.notes || '') || /-res-country-/.test(p?.username || '')) return 'ipdeep';
  return 'b2proxy';
}

// POST /admin/ip-proxies/dedupe-rotate  { minutes?, max?, scope? }
//
// Two proxies answering from one address means the accounts behind them share an
// exit. Rotate the extras onto a different one — keeping the lowest id of each
// group, since somebody has to keep the address.
//
// Deliberately manual: spotting a duplicate needs a current exit IP, and that
// needs a probe. A background version would be the periodic sweep we turned off
// to stop burning metered traffic. Run from the existing readings instead, right
// after a batch test.
router.post('/dedupe-rotate', async (req, res) => {
  const minutes = Math.min(Math.max(Number(req.body?.minutes) || 30, 1), 1440);
  const max = Math.min(Math.max(Number(req.body?.max) || 10, 1), 10);
  try {
    res.ok(await proxyDedupe.dedupeRotate({ minutes, max, boundOnly: req.body?.scope !== 'all' }));
  } catch (err) {
    res.fail(err.message, err.status || 400);
  }
});

// 按 provider 分派换 IP:ipdeep 用 -session-(8位整数),b2proxy 用 -sessid-。
async function rotateProxyById(id) {
  const prov = await proxyProvider(id);
  if (prov === 'ipdeep')  return ipdeepProxy.rotateIpdeepProxy(id, pool);
  return b2proxyProxy.rotateB2proxyProxy(id, pool);
}

// POST /admin/ip-proxies/:id/rotate — swap the sessid for a fresh exit IP, then re-test geo
router.post('/:id/rotate', async (req, res) => {
  try {
    const r = await rotateProxyById(req.params.id);
    res.ok(r);
  } catch (err) {
    res.fail(err.message, err.status || 400);
  }
});
// POST /admin/ip-proxies/batch-rotate — swap the sessid for a list of ip-proxies
router.post('/batch-rotate', async (req, res) => {
  const ids = Array.isArray(req.body?.ids) ? req.body.ids.map(Number).filter(Boolean) : [];
  if (!ids.length) return res.fail('ids 不能为空');
  const results = [];
  for (const id of ids) {
    try {
      const r = await rotateProxyById(id);
      results.push({ id, ok: true, data: r });
    } catch (err) {
      results.push({ id, ok: false, error: err.message });
    }
  }
  res.ok({ results, total: ids.length, succeeded: results.filter(r => r.ok).length });
});


module.exports = router;
