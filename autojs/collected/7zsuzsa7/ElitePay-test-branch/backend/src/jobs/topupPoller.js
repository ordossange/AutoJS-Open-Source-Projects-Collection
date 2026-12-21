'use strict';

/**
 * 通用内充轮巡(多通道)——取代 coinsTopupPoller。
 * 每 TOPUP_POLL_SEC 秒(默认 20s)一 tick:
 *   pollOnce()(仅 autoPoll 通道:拉入账+匹配+上分)+ expireOverdue() + retryTopupCallbacks()。
 * 单实例串行防重入。至少一个 autoPoll 通道就绪才启动。
 *
 * ⚠️ 切换须知:与旧 coinsTopupPoller 互斥——上线本 poller 前务必先摘掉 coinsTopupPoller,
 *   否则两者会对同一批 Coins 单分别按 channel_tx_id / coins_tx_id 上分,造成重复上分。
 */

const engine = require('../services/topupEngine.service');
const providers = require('../services/topup/providers');

const INTERVAL_MS = Math.max(5, Number(process.env.TOPUP_POLL_SEC) || 20) * 1000;

let _timer = null;
let _running = false;
let _lastRunAt = null;
let _lastSummary = null;

async function tick() {
  if (_running) return;
  _running = true;
  _lastRunAt = new Date();
  try {
    _lastSummary = await engine.pollOnce();
    if (_lastSummary && (_lastSummary.matched || _lastSummary.credited || _lastSummary.errors.length)) {
      console.log('[topupPoller]', JSON.stringify(_lastSummary));
    }
    await engine.expireOverdue().catch(() => {});
    await engine.retryTopupCallbacks().catch(() => {});
  } catch (e) {
    console.error('[topupPoller] tick 失败:', e.message);
  } finally {
    _running = false;
  }
}

function start() {
  if (_timer) return;
  const chans = providers.autoPollChannels().map((p) => p.channel);
  if (!chans.length) {
    console.log('[topupPoller] 无就绪的 autoPoll 通道,不启动');
    return;
  }
  console.log(`[topupPoller] 启动,每 ${INTERVAL_MS / 1000}s 轮巡 | autoPoll 通道: ${chans.join(',')} | 自动上分开关见各通道设置(默认观测)`);
  _timer = setInterval(tick, INTERVAL_MS);
  if (_timer.unref) _timer.unref();
}

function status() {
  return { running: _running, lastRunAt: _lastRunAt, lastSummary: _lastSummary, intervalMs: INTERVAL_MS };
}

module.exports = { start, tick, status };
