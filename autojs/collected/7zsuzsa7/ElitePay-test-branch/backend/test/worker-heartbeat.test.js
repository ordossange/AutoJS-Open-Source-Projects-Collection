'use strict';

/**
 * 回归测试 · T16 worker 死了要看得见。
 *
 * #16 之后 worker 是独立进程、不监听端口,api 的 /api/health 报的是**它自己那个进程**的 jobsState:
 * worker 崩溃循环 → 代付全线停摆 → health 依然 200、jobs_ok=true。这套心跳就是补这个洞。
 *
 *   1) 有新鲜心跳 → health 列出是哪台在跑,jobs_ok 保持 true
 *   2) 心跳过期(worker 死了)→ jobs_ok 变 false,并列在 stale 里
 *   3) 两台同时新鲜 → split_brain=true(两个 worker 同时派单,#18 放宽锁重入之后这是最后一道能看见的信号)
 *   4) 一条心跳都没有 → unknown,不把 jobs_ok 翻成 false(全新部署不该因此失败)
 *
 * 需要本地数据库;临时 host 以 hbtest- 开头,用完即删。
 * 对照组:把 health 里 `&& workersOk !== false` 去掉 → 用例 2 变红。
 */

require('dotenv').config();
require('./helpers/testDb').claimSync(__filename);   // 每个测试文件一个独立库(见 helpers/testDb.js)
const test = require('node:test');
const assert = require('node:assert/strict');
const http = require('node:http');

const DB_HOST = process.env.DB_HOST || '127.0.0.1';
if (!['localhost', '127.0.0.1', '::1'].includes(DB_HOST) && process.env.ALLOW_DESTRUCTIVE_DB_TEST !== '1') {
  throw new Error(`Refusing to run against non-local DB host ${DB_HOST}`);
}

const pool = require('../src/config/db');
const heartbeat = require('../src/jobs/workerHeartbeat');
const app = require('../src/app');

let server, base;
// 心跳读在 **readiness** 上,不在 liveness 上:liveness 按设计不碰库(库挂了不该重启进程),
// 拿不到心跳。readiness 的状态码只由"库通不通"决定 —— worker 死了是集群级问题,
// 不该把每台 API 节点都摘出轮转(那会在 worker 一挂时让对外容量归零),所以这里断言的是 body 里的 jobs_ok。
const health = async () => {
  await new Promise((r) => setTimeout(r, 5100));   // 心跳读缓存 5 秒,等它过期再读
  const r = await fetch(`${base}/api/health/ready`);
  assert.equal(r.status, 200, 'the database is up, so readiness must be 200 regardless of worker health');
  return (await r.json()).data;
};
const beatFrom = (host, agoSeconds = 0) => pool.execute(
  `INSERT INTO gateway_worker_heartbeats (host, role, pid, jobs_ok, beat_at)
   VALUES (?, 'worker', 1, 1, DATE_SUB(NOW(), INTERVAL ? SECOND))
   ON DUPLICATE KEY UPDATE beat_at=VALUES(beat_at)`, [host, agoSeconds]);
const clearBeats = () => pool.execute(`DELETE FROM gateway_worker_heartbeats`);

let saved = [];
test.before(async () => {
  // 备份现有心跳行(开发库里可能有真的),测完还回去
  [saved] = await pool.execute(`SELECT host, role, pid, jobs_ok, beat_at, started_at FROM gateway_worker_heartbeats`);
  await clearBeats();
  server = await new Promise((r) => { const s = http.createServer(app).listen(0, '127.0.0.1', () => r(s)); });
  base = `http://127.0.0.1:${server.address().port}`;
});
test.after(async () => {
  if (server) await new Promise((r) => server.close(() => r()));
  await clearBeats();
  for (const s of saved) {
    await pool.execute(
      `INSERT INTO gateway_worker_heartbeats (host, role, pid, jobs_ok, beat_at, started_at) VALUES (?,?,?,?,?,?)`,
      [s.host, s.role, s.pid, s.jobs_ok, s.beat_at, s.started_at]).catch(() => {});
  }
  await pool.end();
});

test('一条心跳都没有 → unknown,不把 jobs_ok 翻成 false', async () => {
  await clearBeats();
  const h = await health();
  assert.equal(h.jobs_ok, true, 'a fresh install with no heartbeat row yet must not fail the deploy');
  assert.deepEqual(h.workers.fresh, []);
});

test('有新鲜心跳 → 列出是哪台在跑,jobs_ok 保持 true', async () => {
  await clearBeats();
  await beatFrom('hbtest-a', 0);
  const h = await health();
  assert.deepEqual(h.workers.fresh, ['hbtest-a']);
  assert.equal(h.workers.split_brain, false);
  assert.equal(h.jobs_ok, true);
});

test('心跳过期(worker 死了)→ jobs_ok 变 false', async () => {
  await clearBeats();
  await beatFrom('hbtest-a', heartbeat.STALE_AFTER_S + 30);
  const h = await health();
  assert.equal(h.jobs_ok, false, 'a dead worker must be visible on the api process health');
  assert.deepEqual(h.workers.stale, ['hbtest-a']);
  assert.deepEqual(h.workers.fresh, []);
});

test('两台同时新鲜 → split_brain,两个 worker 在同时派单', async () => {
  await clearBeats();
  await beatFrom('hbtest-a', 0);
  await beatFrom('hbtest-b', 1);
  const h = await health();
  assert.equal(h.workers.split_brain, true, 'two live workers on one database must be visible immediately');
  assert.equal(h.workers.fresh.length, 2);
});

test('心跳本身写得进去(worker 进程写的就是这一行)', async () => {
  await clearBeats();
  await heartbeat.beat();
  const [rows] = await pool.execute(`SELECT host, role, pid FROM gateway_worker_heartbeats`);
  assert.equal(rows.length, 1);
  assert.equal(rows[0].host, heartbeat.HOST);
  assert.equal(Number(rows[0].pid), process.pid);
});
