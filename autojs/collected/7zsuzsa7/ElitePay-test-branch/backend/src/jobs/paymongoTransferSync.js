'use strict';

/**
 * Background job: PayMongo 出款状态兜底同步。
 * webhook 是主路径;这里每 30s 把 created/pending 的单向 PayMongo 查一遍(InstaPay 最长 ~20 分钟出终态)。
 * 未配置 PAYMONGO_SECRET_KEY 时空转。
 */

const pm = require('../services/paymongo.service');
const xfer = require('../services/paymongoTransfer.service');

const INTERVAL_MS = 30 * 1000;
let _startedAt = null;
let _lastRunAt = null;
let _lastSummary = null;
let _running = false;

async function tick() {
  if (_running || !pm.configured()) return;
  _running = true;
  try {
    _lastSummary = await xfer.syncPending();
    // 补款单跟着渠道终态走(到账 → 估算更新该 GCash 号余额),不依赖有人打开页面
    try { await require('../services/gcashFunding.service').syncFromChannels(); } catch (e) { console.warn('[paymongoSync] funding sync:', e.message); }
    _lastRunAt = new Date();
    if (_lastSummary.errors.length) console.warn('[paymongoSync] errors:', _lastSummary.errors.join('; '));
  } catch (e) {
    console.error('[paymongoSync] Error:', e.message);
  } finally { _running = false; }
}

function start() {
  _startedAt = new Date();
  setInterval(tick, INTERVAL_MS);
  console.log(`[paymongoSync] Scheduler started (interval: 30s, configured: ${pm.configured()}, live: ${pm.isLive()})`);
  tick();
}

function getStatus() {
  return { started_at: _startedAt, last_run_at: _lastRunAt, interval_seconds: INTERVAL_MS / 1000, configured: pm.configured(), livemode: pm.isLive(), last_summary: _lastSummary };
}

module.exports = { start, getStatus, tick };
