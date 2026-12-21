'use strict';

/**
 * 权限审计表清理:gateway_admin_permission_audit 只保留 PERMISSION_AUDIT_KEEP_DAYS(默认 30)天。
 *
 * 为什么:迁移 20260905d_permission_audit.sql 的注释写着"保留 30 天由 job 清理",但仓库里一直没有这个 job,
 * 表会一直涨;注释描述一个不存在的东西比不写更糟。分批删(每批 5000)避免长事务锁表。
 */
const pool = require('../config/db');

const KEEP_DAYS = (() => {
  const v = Number(process.env.PERMISSION_AUDIT_KEEP_DAYS);
  return Number.isFinite(v) && v > 0 ? Math.floor(v) : 30;
})();
const INTERVAL_MS = 24 * 60 * 60 * 1000;   // 每天一次
const FIRST_RUN_DELAY_MS = 5 * 60 * 1000;  // 启动 5 分钟后跑第一次,别和启动期的迁移/播种抢
const BATCH = 5000;

// scheduled = 定时器已挂上;running = 此刻真的在删。
// 原来只有一个 running,start() 里置 true 之后再没置回去过 —— getStatus() 于是永远报 'running',
// 既看不出它有没有被启动过,也看不出它是不是卡在某一轮里。状态字段说谎和作业不报错是同一类问题。
const _state = { startedAt: null, lastRunAt: null, lastDeleted: 0, keepDays: KEEP_DAYS, scheduled: false, running: false };

async function cleanupOnce() {
  _state.running = true;
  let total = 0;
  for (let i = 0; i < 200; i += 1) {   // 最多 100 万行/次,足够;剩下的下次再来
    const [r] = await pool.execute(
      `DELETE FROM gateway_admin_permission_audit WHERE created_at < DATE_SUB(NOW(), INTERVAL ? DAY) LIMIT ${BATCH}`,
      [KEEP_DAYS]
    );
    total += r.affectedRows;
    if (r.affectedRows < BATCH) break;
  }
  _state.running = false;
  _state.lastRunAt = new Date();
  _state.lastDeleted = total;
  if (total) console.log(`[permissionAuditCleanup] deleted ${total} audit row(s) older than ${KEEP_DAYS} days`);
  return total;
}

function start() {
  _state.startedAt = new Date();
  _state.scheduled = true;
  setTimeout(() => cleanupOnce().catch((e) => console.error('[permissionAuditCleanup] error:', e.message)), FIRST_RUN_DELAY_MS);
  setInterval(() => cleanupOnce().catch((e) => console.error('[permissionAuditCleanup] error:', e.message)), INTERVAL_MS);
  console.log(`[permissionAuditCleanup] scheduler started (daily, keep ${KEEP_DAYS} days)`);
}

function getStatus() {
  return { ..._state, status: _state.scheduled ? (_state.running ? 'running' : 'scheduled') : 'stopped', interval_hours: 24 };
}

module.exports = { start, cleanupOnce, getStatus, KEEP_DAYS };
