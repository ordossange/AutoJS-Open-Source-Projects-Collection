'use strict';

/**
 * Periodically re-measure every bound proxy's exit IP and move any account off
 * an address another account is already using.
 *
 * This deliberately spends metered traffic — one probe per bound proxy per
 * sweep, plus one or two more for each rotation. That is the price of knowing:
 * an exit IP cannot be observed without going through the proxy, and a stale
 * reading cannot tell you whether two accounts overlap right now. Sized for a
 * vendor whose traffic is cheap; raise PROXY_DEDUPE_INTERVAL_MS or turn it off
 * with PROXY_DEDUPE_ENABLED=false if that stops being true.
 *
 * Rough cost: (bound proxies + rotations) probes per sweep. 224 bound at 60min
 * is ~5.4k probes/day; each is one small HTTPS request through the tunnel.
 */

const dedupe = require('../services/proxyDedupe.service');

const INTERVAL_MS = Number(process.env.PROXY_DEDUPE_INTERVAL_MS || 60 * 60 * 1000);
const START_DELAY_MS = Number(process.env.PROXY_DEDUPE_START_DELAY_MS || 90 * 1000);
// Bounded per sweep: rotations are serial, and leaving some for the next round
// is better than a sweep that runs for an hour.
const MAX_ROTATIONS = Number(process.env.PROXY_DEDUPE_MAX_ROTATIONS || 20);

let _running = false;
let _startedAt = null;
let _last = null;

async function sweep() {
  if (_running) return { skipped: true };
  _running = true;
  try {
    const probed = await dedupe.refreshBoundReadings();
    // 5 minutes: every reading in this sweep is younger than that, and nothing
    // from an earlier sweep can drift in and fake a duplicate.
    const r = await dedupe.dedupeRotate({ minutes: 5, max: MAX_ROTATIONS, boundOnly: true });

    _last = { at: new Date(), ...probed, ...r, results: undefined };
    if (r.duplicate_rows) {
      console.log(`[proxyDedupe] probed=${probed.probed} ok=${probed.ok} — ${r.duplicate_groups} shared exit IP(s), rotated ${r.attempted}, resolved ${r.resolved}, left ${r.skipped}`);
      for (const f of r.results.filter(x => !x.ok)) {
        console.warn(`[proxyDedupe] proxy#${f.id} ${f.label} still duplicated (${f.from} → ${f.to || 'n/a'}): ${f.error}`);
      }
    } else {
      console.log(`[proxyDedupe] probed=${probed.probed} ok=${probed.ok} — no shared exit IPs`);
    }
    return _last;
  } catch (err) {
    console.error('[proxyDedupe] sweep failed:', err.message);
    return { error: err.message };
  } finally {
    _running = false;
  }
}

function start() {
  // Retired by default: exit-IP dedup is now enforced at checkout/login time
  // (proxyResolver.checkoutProxyForLogin) plus the ownership ledger, so this
  // periodic full-pool probing is redundant. Opt in with PROXY_DEDUPE_ENABLED=true
  // to run it as a belt-and-suspenders pass.
  if (process.env.PROXY_DEDUPE_ENABLED !== 'true') {
    console.log('[proxyDedupe] disabled (checkout-time dedup handles this; set PROXY_DEDUPE_ENABLED=true to re-enable)');
    return;
  }
  _startedAt = new Date();
  console.log(`[proxyDedupe] started (every ${Math.round(INTERVAL_MS / 60000)}min, max ${MAX_ROTATIONS} rotations per sweep)`);
  setInterval(() => sweep().catch(() => {}), INTERVAL_MS);
  setTimeout(() => sweep().catch(() => {}), START_DELAY_MS);
}

module.exports = {
  start,
  sweep,
  getStatus: () => ({ started_at: _startedAt, running: _running, interval_ms: INTERVAL_MS, last: _last }),
};
