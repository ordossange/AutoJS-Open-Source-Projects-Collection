'use strict';

/**
 * Keep bound proxies off each other's exit IP.
 *
 * Two proxies answering from one address means the accounts behind them are seen
 * coming from a single IP — the correlation the one-proxy-per-account rule
 * exists to prevent. Residential pools hand out repeats on their own, so this
 * has to be detected and corrected rather than assumed away.
 *
 * Detection needs a current exit IP, which costs a probe per proxy. Callers
 * decide when to pay that: the admin route works off whatever readings already
 * exist, while the sweep job refreshes them first.
 */

const pool = require('../config/db');
const proxyHealth = require('./proxyHealth.service');
const ipdeepProxy = require('./ipdeepProxy.service');
const b2proxyProxy = require('./b2proxyProxy.service');

/**
 * Proxies whose exit IP is shared with another, based on readings no older than
 * `minutes`. Returns { groups, extras, taken } where `extras` are the rows to
 * move (the lowest id of each group keeps the address — somebody has to).
 */
async function findDuplicates({ minutes = 30, boundOnly = true } = {}) {
  const [rows] = await pool.execute(
    `SELECT p.id, p.label, p.exit_ip, COALESCE(p.provider,'manual') AS provider
       FROM ip_proxies p
      WHERE p.status='active'
        AND p.exit_ip IS NOT NULL
        AND p.last_checked_at > DATE_SUB(NOW(), INTERVAL ? MINUTE)
        ${boundOnly ? 'AND EXISTS (SELECT 1 FROM gpo_protocol_accounts a WHERE a.proxy_id=p.id)' : ''}
      ORDER BY p.exit_ip, p.id`,
    [minutes]
  );

  const byIp = new Map();
  for (const r of rows) {
    if (!byIp.has(r.exit_ip)) byIp.set(r.exit_ip, []);
    byIp.get(r.exit_ip).push(r);
  }
  const groups = [...byIp.values()].filter(g => g.length > 1);
  return {
    groups,
    extras: groups.flatMap(g => g.slice(1)),
    // Every address currently in play, so a rotation is not called a success for
    // landing on one somebody else already holds.
    taken: new Set(rows.map(r => r.exit_ip)),
  };
}

async function rotateOne(proxy) {
  return proxy.provider === 'ipdeep'
    ? ipdeepProxy.rotateIpdeepProxy(proxy.id, pool)
    : b2proxyProxy.rotateB2proxyProxy(proxy.id, pool);
}

/**
 * Rotate duplicate-holding proxies onto free addresses.
 * `max` bounds the work per call — each rotation waits for the tunnel to
 * provision and then probes, so an unbounded run would outlast any HTTP request.
 */
async function dedupeRotate({ minutes = 30, max = 10, boundOnly = true } = {}) {
  const { groups, extras, taken } = await findDuplicates({ minutes, boundOnly });

  const results = [];
  for (const t of extras.slice(0, max)) {
    let outcome = null;
    for (let attempt = 1; attempt <= 2; attempt += 1) {
      const rotated = await rotateOne(t).catch(err => ({ ok: false, error: err.message }));
      if (!rotated?.ok) {
        outcome = { ok: false, from: t.exit_ip, attempts: attempt, error: rotated?.error || '轮换后拨测未通过' };
        continue;
      }
      const ip = rotated.exit_ip || null;
      if (ip && !taken.has(ip)) {
        taken.delete(t.exit_ip);
        taken.add(ip);
        outcome = { ok: true, from: t.exit_ip, to: ip, attempts: attempt };
        break;
      }
      outcome = { ok: false, from: t.exit_ip, to: ip, attempts: attempt, error: '换到的出口仍与其他代理重复' };
    }
    results.push({ id: t.id, label: t.label, provider: t.provider, ...outcome });
  }

  return {
    duplicate_groups: groups.length,
    duplicate_rows: extras.length,
    attempted: results.length,
    resolved: results.filter(r => r.ok).length,
    skipped: Math.max(extras.length - results.length, 0),
    results,
  };
}

/**
 * Refresh the exit IP of every bound proxy. Duplicate detection is only as good
 * as the freshness of the readings it compares, and readings taken minutes apart
 * can show a repeat that never actually overlapped.
 */
async function refreshBoundReadings({ concurrency = 8 } = {}) {
  const [rows] = await pool.execute(
    `SELECT p.id, p.host, p.port, p.proxy_type, p.username,
            p.password_enc, p.password_iv, p.password_tag
       FROM ip_proxies p
      WHERE p.status='active'
        AND EXISTS (SELECT 1 FROM gpo_protocol_accounts a WHERE a.proxy_id=p.id)`
  );

  let cursor = 0;
  let ok = 0;
  const worker = async () => {
    while (cursor < rows.length) {
      const proxy = rows[cursor++];
      const result = await proxyHealth.checkProxy(pool, proxy).catch(() => ({ ok: false }));
      if (result.ok) ok += 1;
    }
  };
  await Promise.all(Array.from({ length: Math.min(concurrency, rows.length) }, worker));
  return { probed: rows.length, ok };
}

module.exports = { findDuplicates, dedupeRotate, refreshBoundReadings };
