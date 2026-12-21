'use strict';

/**
 * 沙盒代付自动完成(在 PGPAY 纯手动模拟之上加的兜底):
 * 沙盒代付任务创建 N 秒后自动模拟终态并发商户回调,商户联调不需要人在后台点按钮。
 *   - 金额 .01 结尾(如 100.01)→ 自动失败,供商户测试失败回调;
 *   - 其余 → 自动成功。
 * 后台「模拟成功/模拟失败」仍可在窗口内提前触发任一结果。
 * 代收沙盒不自动完成 —— 由沙盒收银台按钮或后台模拟触发(拍板决定)。
 */

const pool = require('../config/db');
const { finishSandboxPayout } = require('../services/sandbox.service');

const INTERVAL_MS = Number(process.env.SANDBOX_SWEEP_INTERVAL_MS || 15_000);
const AUTO_SECONDS = Number(process.env.SANDBOX_PAYOUT_AUTO_SECONDS || 30);

let _running = false;

async function sweepOnce() {
  if (_running) return;
  _running = true;
  try {
    const [rows] = await pool.execute(
      `SELECT id, amount FROM gateway_payout_tasks
        WHERE environment='sandbox' AND status IN ('pending','processing','running')
          AND created_at < DATE_SUB(NOW(), INTERVAL ? SECOND)
        ORDER BY id ASC
        LIMIT 50`,
      [AUTO_SECONDS]
    );
    for (const r of rows) {
      const fail = Math.round(Number(r.amount) * 100) % 100 === 1; // .01 结尾 → 模拟失败
      await finishSandboxPayout(r.id, fail ? 'failed' : 'success', {
        actorType: 'system',
        message: fail
          ? 'Sandbox auto-failed (amount ending in .01 triggers failure)'
          : `Sandbox auto-success after ${AUTO_SECONDS}s`,
      }).catch(e => console.error(`[sandboxSweep] task#${r.id}:`, e.message));
    }
  } catch (e) {
    console.error('[sandboxSweep] error:', e.message);
  } finally {
    _running = false;
  }
}

function start() {
  setInterval(() => sweepOnce().catch(() => {}), INTERVAL_MS);
  console.log(`[sandboxSweep] started — sandbox payouts auto-complete after ${AUTO_SECONDS}s (every ${INTERVAL_MS / 1000}s)`);
}

module.exports = { start, sweepOnce };
