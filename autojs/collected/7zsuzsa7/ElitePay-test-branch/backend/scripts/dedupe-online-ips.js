'use strict';

/**
 * One-off: give every CURRENTLY LOGGED-IN protocol account a unique exit IP.
 *
 * Run this on the live system BEFORE deploying the checkout/lease model, so the
 * ownership backfill (migration 20260829c) starts from a duplicate-free state.
 * Two logged-in accounts sharing an exit IP is the correlation we want gone; the
 * new model's reuse path would otherwise "grandfather" existing duplicates.
 *
 * What it does, per round: probe each logged-in account's bound proxy for its
 * current exit IP, group by IP, keep the lowest account id of each shared group,
 * and rotate the rest onto a fresh IP (verifying the new IP isn't already taken).
 * Rotating changes only the proxy's exit IP — the account stays logged in.
 *
 * Uses only existing services, so it runs on the current (pre-deploy) code.
 * Safe/idempotent: re-run until it reports clean. Static proxies (no rotatable
 * session) can't be rotated and are listed for manual handling.
 *
 * Usage (from backend/):
 *   node scripts/dedupe-online-ips.js            # do it
 *   node scripts/dedupe-online-ips.js --dry      # show what it would rotate
 *   node scripts/dedupe-online-ips.js --rounds=8 # more passes (default 6)
 */

require('dotenv').config();
const pool = require('../src/config/db');
const proxyHealth = require('../src/services/proxyHealth.service');
const { rotateIpdeepProxy } = require('../src/services/ipdeepProxy.service');
const { rotateB2proxyProxy } = require('../src/services/b2proxyProxy.service');

const DRY = process.argv.includes('--dry');
const ROUNDS = Number((process.argv.find(a => a.startsWith('--rounds=')) || '').split('=')[1]) || 6;
const CONCURRENCY = 8;

async function loadOnline() {
  const [rows] = await pool.query(
    `SELECT a.id AS account_id, a.mobile_no, p.id AS proxy_id,
            COALESCE(p.provider,'manual') AS provider, p.username, p.exit_ip
       FROM gpo_protocol_accounts a
       JOIN ip_proxies p ON p.id = a.proxy_id
      WHERE a.gpo_session_at IS NOT NULL AND p.status='active'
      ORDER BY a.id ASC`
  );
  return rows;
}

async function refreshReadings(rows) {
  let i = 0;
  const worker = async () => {
    while (i < rows.length) {
      const r = rows[i++];
      const c = await proxyHealth.checkProxyById(pool, r.proxy_id).catch(() => null);
      if (c?.result?.exit_ip) r.exit_ip = c.result.exit_ip;
    }
  };
  await Promise.all(Array.from({ length: Math.min(CONCURRENCY, rows.length) }, worker));
}

function duplicateGroups(rows) {
  const byIp = new Map();
  for (const r of rows) {
    if (!r.exit_ip) continue;
    if (!byIp.has(r.exit_ip)) byIp.set(r.exit_ip, []);
    byIp.get(r.exit_ip).push(r);
  }
  return [...byIp.values()].filter(g => g.length > 1); // each group already ordered by account id
}

function isRotatable(username) {
  return /-(sessid|session)-/.test(username || '');
}

async function rotate(r) {
  return r.provider === 'ipdeep'
    ? rotateIpdeepProxy(r.proxy_id, pool)
    : rotateB2proxyProxy(r.proxy_id, pool);
}

(async () => {
  const rows = await loadOnline();
  console.log(`[dedupe-online] ${rows.length} logged-in account(s); probing current exit IPs…`);
  await refreshReadings(rows);

  const manual = [];
  for (let round = 1; round <= ROUNDS; round++) {
    const groups = duplicateGroups(rows);
    if (!groups.length) { console.log(`[dedupe-online] round ${round}: no shared exit IPs — clean`); break; }

    const taken = new Set(rows.map(r => r.exit_ip).filter(Boolean));
    const extras = groups.flatMap(g => g.slice(1)); // keep lowest account id per group
    console.log(`[dedupe-online] round ${round}: ${groups.length} shared IP group(s), ${extras.length} account(s) to move`);

    for (const r of extras) {
      if (!isRotatable(r.username)) {
        console.warn(`  account#${r.account_id} (${r.mobile_no}) is on a STATIC proxy#${r.proxy_id} @ ${r.exit_ip} — cannot rotate, handle manually`);
        if (!manual.find(m => m.account_id === r.account_id)) manual.push(r);
        continue;
      }
      if (DRY) { console.log(`  would rotate account#${r.account_id} (${r.mobile_no}) off ${r.exit_ip}`); continue; }

      let done = false;
      for (let attempt = 1; attempt <= 2 && !done; attempt++) {
        const res = await rotate(r).catch(e => ({ ok: false, error: e.message }));
        if (res?.ok && res.exit_ip && !taken.has(res.exit_ip)) {
          taken.delete(r.exit_ip);
          taken.add(res.exit_ip);
          console.log(`  account#${r.account_id} (${r.mobile_no}): ${r.exit_ip} → ${res.exit_ip}`);
          r.exit_ip = res.exit_ip;
          done = true;
        } else if (res?.ok && res.exit_ip) {
          console.log(`  account#${r.account_id}: rotated onto ${res.exit_ip} (still taken) — retry`);
          r.exit_ip = res.exit_ip;
        } else {
          console.warn(`  account#${r.account_id}: rotate attempt ${attempt} failed: ${res?.error || '拨测未通过'}`);
        }
      }
      if (!done) console.warn(`  account#${r.account_id} (${r.mobile_no}): could NOT reach a unique IP this round`);
    }
  }

  const left = duplicateGroups(rows);
  if (DRY) {
    console.log(`[dedupe-online] DRY RUN — ${left.length} duplicate group(s) would remain to work through`);
  } else if (left.length) {
    console.log(`[dedupe-online] ${left.length} duplicate group(s) still remain — re-run the script`);
    for (const g of left) console.log(`  ${g[0].exit_ip}: accounts ${g.map(r => r.account_id).join(', ')}`);
  } else {
    console.log(`[dedupe-online] DONE — every logged-in account has a unique exit IP`);
  }
  if (manual.length) {
    console.log(`[dedupe-online] ${manual.length} static-proxy account(s) need manual handling: ${manual.map(r => `#${r.account_id}(${r.mobile_no})`).join(', ')}`);
  }
  process.exit(0);
})().catch(e => { console.error('[dedupe-online] failed:', e); process.exit(1); });
