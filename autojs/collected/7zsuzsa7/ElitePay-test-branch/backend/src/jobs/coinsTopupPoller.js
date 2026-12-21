'use strict';

/**
 * 后台轮巡:Coins 内充自动上分。
 *
 * 每 COINS_POLL_SEC 秒(默认 20s)扫一遍被占用的 Coins 收款账号,
 * 把已到账的内充单上分(见 coinsTopup.service)。观测模式下只记日志不入账。
 *
 * 仅在配置了 coins-web(COINS_WEB_API_KEY)时启动;单实例串行(不重入)。
 */

const coinsTopup = require('../services/coinsTopup.service');
const coinsWeb = require('../services/coinsWeb.service');

const INTERVAL_MS = Math.max(5, Number(process.env.COINS_POLL_SEC) || 20) * 1000;

let _timer = null;
let _running = false;
let _lastRunAt = null;
let _lastSummary = null;

async function tick() {
  if (_running) return;            // 上一轮未结束,跳过本轮防重入
  _running = true;
  _lastRunAt = new Date();
  try {
    _lastSummary = await coinsTopup.pollOnce();
    if (_lastSummary && (_lastSummary.matched || _lastSummary.credited || _lastSummary.errors.length)) {
      console.log('[coinsTopupPoller]', JSON.stringify(_lastSummary));
    }
    // 过期未到账的内充单 → 置 expired + 回调失败
    await coinsTopup.expireOverdue().catch(() => {});
    // 重试上分成功/过期但回调未成功的内充单
    await coinsTopup.retryTopupCallbacks().catch(() => {});
  } catch (e) {
    console.error('[coinsTopupPoller] tick 失败:', e.message);
  } finally {
    _running = false;
  }
}

function start() {
  if (_timer) return;
  if (!coinsWeb.configured()) {
    console.log('[coinsTopupPoller] 未配置 coins-web(COINS_WEB_API_KEY),不启动');
    return;
  }
  console.log(`[coinsTopupPoller] 启动,每 ${INTERVAL_MS / 1000}s 轮巡 | 自动上分开关见「商户内充池」页(默认观测)`);
  _timer = setInterval(tick, INTERVAL_MS);
  if (_timer.unref) _timer.unref();
}

function status() {
  return { running: _running, lastRunAt: _lastRunAt, lastSummary: _lastSummary, intervalMs: INTERVAL_MS };
}

module.exports = { start, tick, status };
