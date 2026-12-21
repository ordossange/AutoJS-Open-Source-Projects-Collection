'use strict';

/**
 * Online exit-IP re-verification — closes the mid-session drift gap.
 *
 * Checkout guarantees no two accounts share an exit IP AT LOGIN, but a sticky
 * residential IP can drift mid-session without a re-login, leaving the recorded
 * gpo_session_ip stale. The login-time dedup compares against those stale
 * snapshots, so a drifted IP can silently collide with another online account.
 *
 * This job re-probes every online account's current exit IP, refreshes the
 * snapshot (so subsequent logins dedup against fresh values), and — when two
 * online accounts are found on one address — rotates the extras onto a fresh
 * unique IP via failover. It DELIBERATELY spends one probe per online account
 * per pass; enable/tune via env, or turn off with PROXY_ONLINE_DEDUPE_ENABLED=false.
 *
 * An account with an in-flight order keeps its IP (never rotated mid-payment);
 * if a whole duplicate group is in-flight it is left for the next pass + logged.
 */

const pool = require('../config/db');
const proxyHealth = require('../services/proxyHealth.service');
const { failoverProxyForAccount } = require('../utils/proxyResolver');

const INTERVAL_MS    = Number(process.env.PROXY_ONLINE_DEDUPE_INTERVAL_MS || 10 * 60 * 1000);
const START_DELAY_MS = Number(process.env.PROXY_ONLINE_DEDUPE_START_DELAY_MS || 120 * 1000);
const CONCURRENCY    = Number(process.env.PROXY_ONLINE_DEDUPE_CONCURRENCY || 8);
const MAX_ROTATIONS  = Number(process.env.PROXY_ONLINE_DEDUPE_MAX || 20);

// Same in-flight guard the lease sweep uses: never rotate a working account.
const HAS_INFLIGHT_ORDER_SQL = `(
     EXISTS (SELECT 1 FROM gateway_payout_tasks pt
              WHERE pt.protocol_account_id = a.id AND pt.status IN ('pending','running','submitted'))
  OR EXISTS (SELECT 1 FROM gateway_deposit_attempts da
              WHERE da.gpo_account_id = a.id
                AND da.status IN ('allocated','cashout_submitted','waiting_sms','processing'))
  OR EXISTS (SELECT 1 FROM gpo_manual_transfers mt
              WHERE mt.protocol_account_id = a.id AND LOWER(mt.status) = 'processing')
)`;

let _running = false;
let _startedAt = null;
let _last = null;

async function sweep() {
  if (_running) return { skipped: true };
  _running = true;
  try {
    const [rows] = await pool.execute(
      `SELECT a.id, a.mobile_no, a.proxy_id, (${HAS_INFLIGHT_ORDER_SQL}) AS in_flight
         FROM gpo_protocol_accounts a
        WHERE a.gpo_session_at IS NOT NULL AND a.proxy_id IS NOT NULL`
    );
    if (!rows.length) { _last = { at: new Date(), online: 0 }; return _last; }

    // 1) Re-probe each online account's live exit IP and refresh its snapshot.
    let cursor = 0;
    const worker = async () => {
      while (cursor < rows.length) {
        const r = rows[cursor++];
        const checked = await proxyHealth.checkProxyById(pool, r.proxy_id).catch(() => null);
        r.exit_ip = checked?.result?.exit_ip || null;
        if (r.exit_ip) {
          await pool.execute(
            `UPDATE gpo_protocol_accounts SET gpo_session_ip=? WHERE id=? AND gpo_session_at IS NOT NULL`,
            [r.exit_ip, r.id]
          ).catch(() => {});
        }
      }
    };
    await Promise.all(Array.from({ length: Math.min(CONCURRENCY, rows.length) }, worker));

    // 2) Group online accounts by live exit IP; find shared addresses.
    const byIp = new Map();
    for (const r of rows) {
      if (!r.exit_ip) continue;
      if (!byIp.has(r.exit_ip)) byIp.set(r.exit_ip, []);
      byIp.get(r.exit_ip).push(r);
    }
    const groups = [...byIp.values()].filter(g => g.length > 1);

    // 3) Keep one per group (prefer an in-flight account, else lowest id); rotate
    //    the rest onto a fresh unique IP. Skip in-flight extras (defer, don't
    //    disrupt a payment); if a whole group is in-flight, log it.
    let rotated = 0, deferred = 0;
    for (const g of groups) {
      g.sort((x, y) => (Number(y.in_flight) - Number(x.in_flight)) || (x.id - y.id)); // keeper first
      const extras = g.slice(1);
      for (const r of extras) {
        if (rotated >= MAX_ROTATIONS) { deferred++; continue; }
        if (Number(r.in_flight)) { deferred++; continue; } // never rotate mid-payment
        const rep = await failoverProxyForAccount(r.id, { reason: 'online-dedupe' }).catch(() => null);
        if (rep) { rotated++; console.warn(`[proxyOnlineDedupe] account#${r.id}(${r.mobile_no}) shared ${r.exit_ip} — rotated to a fresh IP`); }
        else { deferred++; console.warn(`[proxyOnlineDedupe] account#${r.id}(${r.mobile_no}) shared ${r.exit_ip} — could not rotate`); }
      }
    }

    _last = { at: new Date(), online: rows.length, dup_groups: groups.length, rotated, deferred };
    if (groups.length) console.log(`[proxyOnlineDedupe] online=${rows.length} — ${groups.length} shared exit IP(s), rotated ${rotated}, deferred ${deferred}`);
    else console.log(`[proxyOnlineDedupe] online=${rows.length} — no shared exit IPs`);
    return _last;
  } catch (err) {
    console.error('[proxyOnlineDedupe] sweep failed:', err.message);
    return { error: err.message };
  } finally {
    _running = false;
  }
}

function start() {
  if (process.env.PROXY_ONLINE_DEDUPE_ENABLED === 'false') {
    console.log('[proxyOnlineDedupe] disabled');
    return;
  }
  _startedAt = new Date();
  console.log(`[proxyOnlineDedupe] started (every ${Math.round(INTERVAL_MS / 60000)}min, probes every online account)`);
  setInterval(() => sweep().catch(() => {}), INTERVAL_MS);
  setTimeout(() => sweep().catch(() => {}), START_DELAY_MS);
}

module.exports = {
  start,
  sweep,
  getStatus: () => ({ started_at: _startedAt, running: _running, interval_ms: INTERVAL_MS, last: _last }),
};
