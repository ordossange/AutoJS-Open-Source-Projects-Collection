'use strict';

/**
 * 兜底扫描上游故障事件:故障期间可能长时间**一笔都没成功**,
 * 那样 gpoProtocol 成功路径上的 noteSuccess() 永远不会被调用,事件就一直开着 ——
 * 恢复通知也就永远发不出去。这个作业负责"没有新失败了就算恢复",顺手清过期窗口数据。
 */

const outage = require('../services/gpoUpstreamOutage.service');

const INTERVAL_MS = Number(process.env.GPO_UPSTREAM_SWEEP_MS) > 0
  ? Number(process.env.GPO_UPSTREAM_SWEEP_MS) : 60_000;

let _timer = null;
let _startedAt = null;

function start() {
  _startedAt = new Date();
  console.log(`[gpoUpstreamSweep] Scheduler started (every ${Math.round(INTERVAL_MS / 1000)}s)`);
  _timer = setInterval(() => { outage.sweep().catch(() => {}); }, INTERVAL_MS);
  if (_timer.unref) _timer.unref();
}

function stop() { if (_timer) { clearInterval(_timer); _timer = null; } }

module.exports = { start, stop, getStatus: () => ({ started_at: _startedAt, interval_ms: INTERVAL_MS }) };
