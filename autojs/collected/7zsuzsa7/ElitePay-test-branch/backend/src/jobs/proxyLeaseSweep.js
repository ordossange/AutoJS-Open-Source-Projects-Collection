'use strict';

/**
 * Return proxies to the pool when their account is not earning its uniform, so
 * the limited pool (fewer proxies than accounts) only clothes accounts that can
 * actually work. An account stays online only when it has an in-flight order OR
 * (it can take work AND is on-shift AND not idle). Otherwise it is logged out and
 * its proxy returned:
 *   - can't take work  (usable balance < 100, no in-flight order)
 *   - off-shift        (下班休息)
 *   - idle past the hold window / orphan (3h lease lapsed)
 * An in-flight order is ABSOLUTE protection — an account is never logged out
 * mid-payout, even off-shift or low on balance.
 *
 * Does NO probing: it only reads leases/shift/balance and unbinds, so it is cheap.
 * The "no two online accounts share an IP" guarantee is enforced at checkout time.
 *
 * Each release is a single atomic multi-table UPDATE that RE-CHECKS the release
 * condition, so an account that logged in (refreshing its lease / gaining an
 * order) between the candidate scan and the release is left untouched — the sweep
 * can't clobber a concurrent login. Orphan reclamation rides the 3h lease rather
 * than a short grace timer, so a slow login / new-device OTP wait keeps its proxy.
 */

const pool = require('../config/db');
const { shiftFilterSql } = require('../utils/workShift');

const INTERVAL_MS    = Number(process.env.PROXY_LEASE_SWEEP_INTERVAL_MS || 5 * 60 * 1000);
const START_DELAY_MS = Number(process.env.PROXY_LEASE_SWEEP_START_DELAY_MS || 60 * 1000);
const MAX_RELEASES   = Number(process.env.PROXY_LEASE_SWEEP_MAX || 500);

// Absolute protection: never log an account out while it has an in-flight order.
// Includes processing manual transfers (Pa Cash Out awaiting GCash confirmation):
// logging such an account out forces a re-login before its 查收/confirmation can
// run, and a failed re-login surfaces as the "内充/出款查收受阻" alert.
const HAS_INFLIGHT_ORDER_SQL = `(
     EXISTS (SELECT 1 FROM gateway_payout_tasks pt
              WHERE pt.protocol_account_id = a.id
                AND pt.status IN ('pending','running','submitted'))
  OR EXISTS (SELECT 1 FROM gateway_deposit_attempts da
              WHERE da.gpo_account_id = a.id
                AND da.status IN ('allocated','cashout_submitted','waiting_sms','processing'))
  OR EXISTS (SELECT 1 FROM gpo_manual_transfers mt
              WHERE mt.protocol_account_id = a.id
                AND LOWER(mt.status) = 'processing')
  OR EXISTS (SELECT 1 FROM gpo_manual_transfers mt
              WHERE mt.protocol_account_id = a.id
                AND LOWER(mt.status) = 'success'
                AND mt.created_at > DATE_SUB(NOW(), INTERVAL 24 HOUR)
                AND NOT EXISTS (SELECT 1 FROM protocol_account_ledger l
                                 WHERE l.ref_type='manual_cashout' AND l.ref_id=mt.id))
)`;

// Can't take work: usable balance (last_real_balance - min_balance, same as the
// dispatcher) is KNOWN and below 100. Unknown balance (NULL) is kept until a
// balance check fills it in, so a just-logged-in account isn't released early.
const CANT_WORK_SQL = `(a.last_real_balance IS NOT NULL
  AND (a.last_real_balance - COALESCE(a.min_balance,0)) < 100)`;

// Releasable = holds a proxy, has NO in-flight order, and is either unable to
// work (low balance), off-shift, or idle past the hold window (incl. orphans).
const RELEASE_COND_SQL = `a.proxy_id IS NOT NULL
  AND NOT ${HAS_INFLIGHT_ORDER_SQL}
  AND ( ${CANT_WORK_SQL}
     OR (NOT ${shiftFilterSql('a')})
     OR p.lease_until IS NULL OR p.lease_until < NOW() )`;

let _running = false;
let _startedAt = null;
let _last = null;

async function sweep() {
  if (_running) return { skipped: true };
  _running = true;
  try {
    // pool.query (not execute): mysql2 prepared statements reject a `LIMIT ?`.
    const [rows] = await pool.query(
      `SELECT a.id
         FROM gpo_protocol_accounts a
         JOIN ip_proxies p ON p.id = a.proxy_id
        WHERE ${RELEASE_COND_SQL}
        LIMIT ?`,
      [MAX_RELEASES]
    );

    let released = 0;
    for (const r of rows) {
      try {
        // Atomic guarded release: re-checks RELEASE_COND so a login that refreshed
        // the lease (or brought money/orders) since the scan is left alone. Takes
        // the account offline and returns its proxy to the pool in one statement.
        const [res] = await pool.execute(
          `UPDATE gpo_protocol_accounts a
             JOIN ip_proxies p ON p.id = a.proxy_id
              SET a.gpo_session_token=NULL, a.gpo_session_at=NULL,
                  a.proxy_id=NULL, a.gpo_session_ip=NULL, a.updated_at=NOW(),
                  p.lease_account_id=NULL, p.lease_until=NULL
            WHERE a.id=? AND ${RELEASE_COND_SQL}`,
          [r.id]
        );
        if (res.affectedRows > 0) released += 1;
      } catch (err) {
        console.warn(`[proxyLeaseSweep] account#${r.id} release failed: ${err.message}`);
      }
    }

    _last = { at: new Date(), candidates: rows.length, released };
    if (released) console.log(`[proxyLeaseSweep] released ${released}/${rows.length} idle/off-shift/orphan proxies back to the pool`);
    return _last;
  } catch (err) {
    console.error('[proxyLeaseSweep] sweep failed:', err.message);
    return { error: err.message };
  } finally {
    _running = false;
  }
}

function start() {
  if (process.env.PROXY_LEASE_SWEEP_ENABLED === 'false') {
    console.log('[proxyLeaseSweep] disabled');
    return;
  }
  _startedAt = new Date();
  console.log(`[proxyLeaseSweep] started (every ${Math.round(INTERVAL_MS / 60000)}min)`);
  setInterval(() => sweep().catch(() => {}), INTERVAL_MS);
  setTimeout(() => sweep().catch(() => {}), START_DELAY_MS);
}

module.exports = {
  start,
  sweep,
  getStatus: () => ({ started_at: _startedAt, running: _running, interval_ms: INTERVAL_MS, last: _last }),
};
