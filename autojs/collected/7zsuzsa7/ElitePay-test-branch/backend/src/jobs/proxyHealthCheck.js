'use strict';

const pool = require('../config/db');
const proxyHealth = require('../services/proxyHealth.service');
const { rotateB2proxyProxy } = require('../services/b2proxyProxy.service');
const { rotateIpdeepProxy } = require('../services/ipdeepProxy.service');
const { failoverProxyForAccount, ensureDynamicProxyPool } = require('../utils/proxyResolver');

const INTERVAL_MS = Number(process.env.PROXY_HEALTH_INTERVAL_MS || 10 * 60 * 1000);
const BATCH_SIZE = Number(process.env.PROXY_HEALTH_BATCH_SIZE || 50);
const START_DELAY_MS = Number(process.env.PROXY_HEALTH_START_DELAY_MS || 15 * 1000);

// Every probe spends metered traffic through the proxy it is testing, and an
// unbound pool row carries no traffic until an account is actually bound to it
// — so this can be limited to bound rows with PROXY_HEALTH_SCOPE=bound. The
// default checks all active rows so the IP management page does not leave the
// standby pool stuck in "untested".
const SCOPE = (process.env.PROXY_HEALTH_SCOPE || 'all').toLowerCase();
const SCOPE_SQL = SCOPE === 'all'
  ? ''
  : 'AND EXISTS (SELECT 1 FROM gpo_protocol_accounts a WHERE a.proxy_id=p.id)';

let running = false;

async function checkBatch() {
  if (running) return { skipped: true };
  running = true;
  const summary = { checked: 0, online: 0, offline: 0 };

  try {
    const [rows] = await pool.execute(
      `SELECT p.id, p.host, p.port, p.proxy_type, p.username,
              p.password_enc, p.password_iv, p.password_tag
         FROM ip_proxies p
        WHERE p.status='active'
          ${SCOPE_SQL}
        ORDER BY
          p.last_checked_at IS NULL DESC,
          p.last_checked_at ASC,
          p.id ASC
        LIMIT ${BATCH_SIZE}`
    );

    for (const proxy of rows) {
      const result = await proxyHealth.checkProxy(pool, proxy);
      summary.checked++;
      if (result.ok) {
        summary.online++;
      } else if (proxy.username?.includes('-sessid-') && process.env.B2PROXY_AUTO_ROTATE_OFFLINE !== 'false') {
        const rotated = await rotateB2proxyProxy(proxy.id, pool).catch((err) => {
          console.warn(`[proxyHealth] auto rotate proxy#${proxy.id} skipped: ${err.message}`);
          return null;
        });
        if (rotated?.ok) {
          summary.online++;
          summary.rotated = (summary.rotated || 0) + 1;
          console.log(`[proxyHealth] proxy#${proxy.id} offline; rotated exit IP to ${rotated.exit_ip || 'unknown'}`);
        } else {
          summary.offline++;
        }
      } else if (proxy.username?.includes('-session-') && process.env.IPDEEP_AUTO_ROTATE_OFFLINE !== 'false') {
        const rotated = await rotateIpdeepProxy(proxy.id, pool).catch((err) => {
          console.warn(`[proxyHealth] auto rotate IPDeep proxy#${proxy.id} skipped: ${err.message}`);
          return null;
        });
        if (rotated?.ok) {
          summary.online++;
          summary.rotated = (summary.rotated || 0) + 1;
          console.log(`[proxyHealth] proxy#${proxy.id} offline; rotated IPDeep exit IP to ${rotated.exit_ip || 'unknown'}`);
        } else {
          summary.offline++;
        }
      } else {
        summary.offline++;
        try {
          const [accounts] = await pool.execute(
            `SELECT id, mobile_no FROM gpo_protocol_accounts WHERE proxy_id=?`,
            [proxy.id]
          );
          for (const acc of accounts) {
            const switched = await failoverProxyForAccount(acc.id, { reason: 'network' });
            if (switched) {
              console.log(`[proxyHealth] Auto-switched account ${acc.mobile_no} from offline proxy#${proxy.id} to new proxy#${switched.host}:${switched.port}`);
            } else {
              console.warn(`[proxyHealth] No available online proxy to switch for account ${acc.mobile_no}`);
            }
          }
        } catch (err) {
          console.error(`[proxyHealth] Proactive proxy switch failed for proxy#${proxy.id}:`, err.message);
        }
      }
    }

    if (summary.checked) {
      console.log(`[proxyHealth] checked=${summary.checked} online=${summary.online} offline=${summary.offline}`);
    }

    // Refill through the shared resolver so the pool is topped up from the
    // vendor named by proxy_auto_provider.
    if (process.env.PROXY_AUTO_REFILL !== 'false') {
      const minAvailable = Number(process.env.PROXY_AUTO_MIN_AVAILABLE || 5);
      const createCount = Number(process.env.PROXY_AUTO_CREATE_COUNT || 20);
      const refill = await ensureDynamicProxyPool({ minAvailable, createCount }).catch((err) => {
        console.warn(`[proxyHealth] auto refill skipped: ${err.message}`);
        return null;
      });
      if (refill?.created) {
        summary.created = refill.created;
      }
    }

    return summary;
  } catch (err) {
    console.error('[proxyHealth] check failed:', err.message);
    return { ...summary, error: err.message };
  } finally {
    running = false;
  }
}

function start() {
  if (process.env.PROXY_HEALTH_ENABLED === 'false') {
    console.log('[proxyHealth] disabled (on-demand failover only; set PROXY_HEALTH_ENABLED=true to enable periodic probing)');
    return;
  }
  console.log(`[proxyHealth] started (interval: ${Math.round(INTERVAL_MS / 1000)}s, batch: ${BATCH_SIZE}, scope: ${SCOPE})`);
  setInterval(() => checkBatch().catch(() => {}), INTERVAL_MS);
  setTimeout(() => checkBatch().catch(() => {}), START_DELAY_MS);
}

module.exports = { start, checkBatch };
