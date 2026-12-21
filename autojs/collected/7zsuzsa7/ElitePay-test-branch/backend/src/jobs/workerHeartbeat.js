'use strict';

/**
 * worker 心跳:跑作业的那个进程每 WORKER_HEARTBEAT_MS(默认 30s)写一行,
 * api 进程的 /api/health 读它来回答"作业进程还活着吗"。
 *
 * 为什么需要:#16 把 api 和 worker 拆成两个进程之后,health 报的是**调用它那个进程自己的** jobsState。
 * api 进程的正常状态就是 jobs_enabled=false / started=[],所以 worker 崩溃循环时
 * health 依然 200、jobs_ok=true —— 代付全线停摆而观察期、report、外部巡检全绿。
 *
 * 带 host 还白拿一个能力:两台共用同一个库,两台同时有新鲜心跳 = 脑裂(两个 worker 同时派单),
 * 当场就能看出来。灰度期间必须确认作业只在 A 上跑,靠的就是这个。
 */
const os = require('os');
const pool = require('../config/db');
const role = require('../config/role');
const jobsState = require('../jobsState');

const INTERVAL_MS = Number(process.env.WORKER_HEARTBEAT_MS) > 0 ? Number(process.env.WORKER_HEARTBEAT_MS) : 30_000;
// 3 个周期没写 = 判定它不在了。别设太紧:一次 GC 停顿或数据库抖动不该让部署失败。
const STALE_AFTER_S = Number(process.env.WORKER_HEARTBEAT_STALE_S) > 0 ? Number(process.env.WORKER_HEARTBEAT_STALE_S) : 90;

const HOST = String(process.env.WORKER_HEARTBEAT_HOST || os.hostname() || 'unknown').slice(0, 120);
let _timer = null;
let _startedAt = null;

async function beat() {
  await pool.execute(
    `INSERT INTO gateway_worker_heartbeats (host, role, pid, jobs_ok, beat_at, started_at)
     VALUES (?, ?, ?, ?, NOW(), ?)
     ON DUPLICATE KEY UPDATE role=VALUES(role), pid=VALUES(pid), jobs_ok=VALUES(jobs_ok),
                             beat_at=NOW(), started_at=VALUES(started_at)`,
    [HOST, role.ROLE, process.pid, jobsState.ok() ? 1 : 0, _startedAt]
  );
}

function start() {
  _startedAt = new Date();
  beat().catch((e) => console.error('[workerHeartbeat] first beat failed:', e.message));
  _timer = setInterval(() => beat().catch((e) => console.error('[workerHeartbeat] beat failed:', e.message)), INTERVAL_MS);
  console.log(`[workerHeartbeat] started (host=${HOST}, every ${Math.round(INTERVAL_MS / 1000)}s, stale after ${STALE_AFTER_S}s)`);
}

function stop() { if (_timer) { clearInterval(_timer); _timer = null; } }

/**
 * 读所有 worker 的心跳。给 /api/health 用。
 *   fresh_workers  最近 STALE_AFTER_S 秒内写过的
 *   stale_workers  写过、但已经超时的(worker 死了会落在这里)
 *   split_brain    不止一台有新鲜心跳 = 两个 worker 同时在派单
 */
async function read() {
  const [rows] = await pool.execute(
    `SELECT host, role, pid, jobs_ok, TIMESTAMPDIFF(SECOND, beat_at, NOW()) AS age_s
       FROM gateway_worker_heartbeats ORDER BY beat_at DESC`
  );
  const workers = rows.map((r) => ({ host: r.host, role: r.role, pid: Number(r.pid), jobs_ok: !!r.jobs_ok, age_s: Number(r.age_s) }));
  const fresh = workers.filter((w) => Number.isFinite(w.age_s) && w.age_s <= STALE_AFTER_S);
  return {
    workers,
    fresh_hosts: fresh.map((w) => w.host),
    stale_hosts: workers.filter((w) => !fresh.includes(w)).map((w) => w.host),
    split_brain: fresh.length > 1,
    stale_after_s: STALE_AFTER_S,
  };
}

module.exports = { start, stop, beat, read, HOST, INTERVAL_MS, STALE_AFTER_S };
