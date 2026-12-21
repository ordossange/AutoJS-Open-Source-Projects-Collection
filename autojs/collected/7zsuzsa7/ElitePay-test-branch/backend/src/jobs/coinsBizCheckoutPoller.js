'use strict';

/**
 * 后台轮巡:Coins Checkout 内充单状态同步(回调的兜底)。
 *
 * 回调是快路径,但它是人工配置的、也可能丢;这里每 COINS_BIZ_POLL_SEC 秒(默认 30s)
 * 把所有待付的 COINS_BIZ 单按官方 status-check 推一遍。观测模式下只记日志不上分。
 *
 * 仅在配置了商务账号密钥时启动;单实例串行(不重入)。
 */

const coinsBizTopup = require('../services/coinsBizTopup.service');

const INTERVAL_MS = Math.max(10, Number(process.env.COINS_BIZ_POLL_SEC) || 30) * 1000;

let _timer = null;
let _running = false;
let _lastRunAt = null;
let _lastSummary = null;

async function tick() {
  if (_running) return;
  _running = true;
  _lastRunAt = new Date();
  try {
    _lastSummary = await coinsBizTopup.pollOnce();
    if (_lastSummary && (_lastSummary.credited || _lastSummary.closed || _lastSummary.stuck || _lastSummary.mismatch || _lastSummary.errors.length)) {
      console.log('[coinsBizCheckoutPoller]', JSON.stringify(_lastSummary));
    }
    // 这里**不做**全局的商户回调重试与过期扫描 —— 通用 topupPoller 是它们唯一的所有者。
    // 两个 job 同时跑没有 claim/lease,会选中同一批单子对所有通道重复发商户回调。
  } catch (e) {
    console.error('[coinsBizCheckoutPoller] tick 失败:', e.message);
  } finally {
    _running = false;
  }
}

function start() {
  if (_timer) return;
  if (!coinsBizTopup.configured()) {
    console.log('[coinsBizCheckoutPoller] 未配置 Coins 商务账号密钥,不启动');
    return;
  }
  console.log(`[coinsBizCheckoutPoller] 启动,每 ${INTERVAL_MS / 1000}s 同步一次 | 自动上分开关见通道设置(默认观测)`);
  _timer = setInterval(tick, INTERVAL_MS);
  if (_timer.unref) _timer.unref();
}

function status() {
  return { running: _running, lastRunAt: _lastRunAt, lastSummary: _lastSummary, intervalMs: INTERVAL_MS };
}

module.exports = { start, tick, status };
