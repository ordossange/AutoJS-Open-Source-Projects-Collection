'use strict';

/**
 * 回归测试 · P0-① ROLE 开关。
 *
 *   ROLE=standby:进程只跑 HTTP —— 启动日志写明跳过了哪些作业,任何作业的"已启动"标记都不能出现,
 *                /api/health 200 且 role=standby、jobs_enabled=false,观察期内作业不会向库里写任何东西
 *                (以 gateway_task_logs 行数为准)。
 *   ROLE=primary / 不设:行为与现状一致,作业全部启动。
 *   非法 ROLE:拒绝启动。
 *
 * 需要本地数据库(会真正拉起 server.js)。观察期默认 15s,想按任务书跑 2 分钟:ROLE_TEST_WAIT_MS=120000。
 * 对照组:把 server.js 里 `if (role.runsJobs) startJobs(); else logSkippedJobs();` 改成无条件 startJobs(),
 *        standby 用例必须变红。
 */

require('dotenv').config();
require('./helpers/testDb').claimSync(__filename);   // 每个测试文件一个独立库(见 helpers/testDb.js)
const test = require('node:test');
const assert = require('node:assert/strict');
const { spawn } = require('node:child_process');
const path = require('node:path');
const net = require('node:net');

const DB_HOST = process.env.DB_HOST || '127.0.0.1';
if (!['localhost', '127.0.0.1', '::1'].includes(DB_HOST) && process.env.ALLOW_DESTRUCTIVE_DB_TEST !== '1') {
  throw new Error(`Refusing to run against non-local DB host ${DB_HOST}`);
}

const db = require('../src/config/db');
const WAIT_MS = Number(process.env.ROLE_TEST_WAIT_MS || 15000);

// 作业启动时各自打的标记;standby 下一条都不能出现
const JOB_START_MARKERS = [
  '[protocolWorker] started',
  '[payoutQueue] scheduler started',
  '[releaseHeldTasks] Scheduler started',
  '[paymongoSync] Scheduler started',
  'started ',                       // "[role] ROLE=…: started N background job(s)"
];

function freePort() {
  return new Promise((resolve, reject) => {
    const s = net.createServer();
    s.listen(0, '127.0.0.1', () => { const p = s.address().port; s.close(() => resolve(p)); });
    s.on('error', reject);
  });
}

function spawnServer(env) {
  const child = spawn(process.execPath, [path.join(__dirname, '..', 'src', 'server.js')], {
    cwd: path.join(__dirname, '..'),
    env: { ...process.env, PAYMONGO_SECRET_KEY: '', COINS_WEB_API_KEY: '', ...env },
    stdio: ['ignore', 'pipe', 'pipe'],
  });
  let out = '';
  child.stdout.on('data', (d) => { out += d; });
  child.stderr.on('data', (d) => { out += d; });
  const waitFor = (re, ms = 40000) => new Promise((resolve, reject) => {
    const t0 = Date.now();
    const iv = setInterval(() => {
      if (re.test(out)) { clearInterval(iv); resolve(); }
      else if (child.exitCode !== null) { clearInterval(iv); reject(new Error(`server exited (${child.exitCode}) before "${re}":\n${out.slice(-1500)}`)); }
      else if (Date.now() - t0 > ms) { clearInterval(iv); reject(new Error(`timeout waiting for "${re}":\n${out.slice(-1500)}`)); }
    }, 100);
  });
  const stop = () => new Promise((resolve) => {
    if (child.exitCode !== null) return resolve();
    child.once('exit', resolve);
    child.kill('SIGKILL');
  });
  return { child, logs: () => out, waitFor, stop };
}

async function health(port) {
  const r = await fetch(`http://127.0.0.1:${port}/api/health`);
  return { status: r.status, body: await r.json() };
}

async function taskLogCount() {
  const [[{ n }]] = await db.query('SELECT COUNT(*) n FROM gateway_task_logs');
  return Number(n);
}

test.after(async () => { await db.end().catch(() => {}); });

test('ROLE=standby: 只跑 HTTP,不启任何作业,观察期内作业不写库', async (t) => {
  const port = await freePort();
  const srv = spawnServer({ ROLE: 'standby', PORT: String(port) });
  t.after(srv.stop);
  await srv.waitFor(/listening on/);
  await new Promise((r) => setTimeout(r, 1500));   // 给"启动作业"的那一拍留时间——如果它会发生的话

  const logs = srv.logs();
  assert.match(logs, /\[role\] ROLE=standby/, 'startup log must state the role');
  assert.match(logs, /skipped migrations, permission seeding and \d+ background job/, 'startup log must list what was skipped');
  for (const m of JOB_START_MARKERS) assert.ok(!logs.includes(m), `standby must not start jobs, but saw "${m}"`);
  assert.ok(!/\[migrations\]/.test(logs), 'standby must not run migrations');

  const h = await health(port);
  assert.equal(h.status, 200);
  assert.equal(h.body.data.role, 'standby');
  assert.equal(h.body.data.jobs_enabled, false);

  const before = await taskLogCount();
  await new Promise((r) => setTimeout(r, WAIT_MS));
  const after = await taskLogCount();
  assert.equal(after, before, `no job-driven writes expected in standby (gateway_task_logs ${before} → ${after})`);
  for (const m of JOB_START_MARKERS) assert.ok(!srv.logs().includes(m), `standby must not start jobs later either ("${m}")`);
});

test('ROLE 不设(默认 primary):迁移 + 作业全部启动,health 标 jobs_enabled=true', async (t) => {
  const port = await freePort();
  const srv = spawnServer({ PORT: String(port), ROLE: '' });
  t.after(srv.stop);
  await srv.waitFor(/started \d+ background job\(s\)/);
  const logs = srv.logs();
  assert.match(logs, /\[role\] ROLE=primary \(default/, 'unset ROLE must default to primary and say so');
  assert.match(logs, /\[migrations\]/, 'primary runs migrations');
  assert.match(logs, /payoutDispatchQueue/, 'started job list includes the dispatcher');
  assert.match(logs, /\[payoutQueue\] scheduler started/, 'dispatcher really started');
  const h = await health(port);
  assert.equal(h.body.data.role, 'primary');
  assert.equal(h.body.data.jobs_enabled, true);
});

test('非法 ROLE 拒绝启动', async () => {
  const srv = spawnServer({ ROLE: 'bogus', PORT: String(await freePort()) });
  const code = await new Promise((resolve) => srv.child.once('exit', resolve));
  assert.notEqual(code, 0, 'invalid ROLE must exit non-zero');
  assert.match(srv.logs(), /invalid ROLE="bogus"/);
});
