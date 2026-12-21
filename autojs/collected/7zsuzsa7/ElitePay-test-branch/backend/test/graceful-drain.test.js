'use strict';

/**
 * 回归测试 · P0-② 优雅停机。
 *
 *   1) 3 件在途工作 → SIGTERM → 进程必须等它们结束才退出(退出码 0,耗时 ≥ 在途时长)
 *   2) 一件永远不结束的在途 → SIGTERM → DRAIN_TIMEOUT_MS 后强制退出,日志必须点名被放弃的工作
 *   3) 排水期间不再认领:lifecycle.isDraining() 置位后 worker/派单器不再拿新任务(单元)
 *
 * 在途工作用 server.js 的测试钩子 DRAIN_TEST_HOLD="<ms>,<count>" 登记——它走的是和 worker 每笔任务完全相同的
 * lifecycle.track(),所以"等不等"的逻辑是同一条路径;真实 GPO 出款在本地跑不了。
 * 需要本地数据库(server.js 会跑迁移)。
 * 对照组:把 server.js shutdown() 里 `await lifecycle.drain(...)` 那一步删掉,用例 1 必须变红(进程立刻退出)。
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

function freePort() {
  return new Promise((resolve, reject) => {
    const s = net.createServer();
    s.listen(0, '127.0.0.1', () => { const p = s.address().port; s.close(() => resolve(p)); });
    s.on('error', reject);
  });
}

function spawnServer(env) {
  const spawnedAt = Date.now();   // DRAIN_TEST_HOLD 的计时从进程启动就开始,不是从 SIGTERM 开始
  const child = spawn(process.execPath, [path.join(__dirname, '..', 'src', 'server.js')], {
    cwd: path.join(__dirname, '..'),
    env: { ...process.env, PAYMONGO_SECRET_KEY: '', COINS_WEB_API_KEY: '', PROTOCOL_WORKER_ENABLED: 'false', ...env },
    stdio: ['ignore', 'pipe', 'pipe'],
  });
  let out = '';
  child.stdout.on('data', (d) => { out += d; });
  child.stderr.on('data', (d) => { out += d; });
  const waitFor = (re, ms = 40000) => new Promise((resolve, reject) => {
    const t0 = Date.now();
    const iv = setInterval(() => {
      if (re.test(out)) { clearInterval(iv); resolve(); }
      else if (child.exitCode !== null) { clearInterval(iv); reject(new Error(`exited (${child.exitCode}) before "${re}":\n${out.slice(-1500)}`)); }
      else if (Date.now() - t0 > ms) { clearInterval(iv); reject(new Error(`timeout waiting for "${re}":\n${out.slice(-1500)}`)); }
    }, 50);
  });
  const exited = () => new Promise((resolve) => { if (child.exitCode !== null) return resolve(child.exitCode); child.once('exit', resolve); });
  return { child, spawnedAt, logs: () => out, waitFor, exited, kill9: () => { try { child.kill('SIGKILL'); } catch (_) {} } };
}

test('SIGTERM 等 3 件在途工作跑完再退出(退出码 0)', async (t) => {
  const HOLD = 3000;
  const srv = spawnServer({ PORT: String(await freePort()), DRAIN_TEST_HOLD: `${HOLD},3`, DRAIN_TIMEOUT_MS: '30000' });
  t.after(srv.kill9);
  await srv.waitFor(/listening on/);
  srv.child.kill('SIGTERM');
  const code = await srv.exited();
  // 时间基准是**进程启动**而不是 SIGTERM:假在途是启动时登记的、从那一刻开始计时,
  // 而启动本身的耗时取决于机器(#32 的每文件建库会让它更慢)。拿 SIGTERM 当基准会在启动慢时假红。
  const sinceSpawn = Date.now() - srv.spawnedAt;
  assert.equal(code, 0, `exit code should be 0, logs:\n${srv.logs().slice(-800)}`);
  assert.ok(sinceSpawn >= HOLD, `must not exit before the in-flight work (${HOLD}ms from start) finished; exited ${sinceSpawn}ms after start`);
  assert.match(srv.logs(), /draining 3 in-flight task\(s\)/);
  assert.match(srv.logs(), /drained all in-flight tasks/);
});

test('超时路径:永远不结束的在途 → DRAIN_TIMEOUT_MS 后强制退出并点名放弃', async (t) => {
  const srv = spawnServer({ PORT: String(await freePort()), DRAIN_TEST_HOLD: '600000,1', DRAIN_TIMEOUT_MS: '2000' });
  t.after(srv.kill9);
  await srv.waitFor(/listening on/);
  const t0 = Date.now();
  srv.child.kill('SIGTERM');
  const code = await srv.exited();
  const elapsed = Date.now() - t0;
  assert.equal(code, 0);
  assert.ok(elapsed >= 2000 && elapsed < 20000, `should exit shortly after the 2s drain timeout, took ${elapsed}ms`);
  assert.match(srv.logs(), /DRAIN TIMEOUT after \d+ms — abandoning 1 in-flight task\(s\): DRAIN_TEST#1/, 'log must name the abandoned task');
});

test('排水中不再认领:isDraining 置位后 lifecycle 拒绝新工作的入口语义', async () => {
  // 在独立进程里验证 lifecycle 模块:drain() 一开始就置 draining,新工作应被入口拒绝;已登记的等到结束
  const lifecycle = require('../src/lifecycle');
  assert.equal(lifecycle.isDraining(), false);
  lifecycle.track('x', new Promise((r) => setTimeout(r, 300)));
  const p = lifecycle.drain(5000);
  assert.equal(lifecycle.isDraining(), true, 'draining flag must flip immediately so claim sites stop');
  const r = await p;
  assert.equal(r.done, true);
  assert.equal(lifecycle.inflightCount(), 0);
});

test('ROLE=api:没有在途出款可等,SIGTERM 后不必空等 drain 上限', async (t) => {
  // api 进程从不认领任务,drain 对它永远是立即返回;但日志不能说"正在等在途出款",
  // 否则运维看到会以为主机在等单子,不敢往下走。
  const srv = spawnServer({ ROLE: 'api', PORT: String(await freePort()), DRAIN_TIMEOUT_MS: '60000' });
  t.after(srv.kill9);
  await srv.waitFor(/listening on/);
  const t0 = Date.now();
  srv.child.kill('SIGTERM');
  const code = await srv.exited();
  const elapsed = Date.now() - t0;
  assert.equal(code, 0);
  assert.ok(elapsed < 5000, `an api process has nothing to drain, exited after ${elapsed}ms`);
  assert.match(srv.logs(), /no background work on this role/);
});

test('认领与排水撞上:认领还没回来时 drain 不能判定"已排空"', async () => {
  // 这是本 PR 里最窄的那个窗口:processOne 越过"是否在排水"的检查之后,还要等一次数据库往返才认领到任务。
  // 只在动手前查一次的话,drain() 会看到 inflight=0 立刻返回 done,而那笔任务在库里已经是 running,
  // 紧接着就要向 GPO 提交 —— 进程这时退出就是"钱可能已经出去、状态停在 running"。
  //
  // 在**子进程**里跑:lifecycle 的 draining 是模块级状态、一旦置位不再复位,
  // 同文件里前面的用例已经排过水了。子进程也顺便保证这条用例不依赖执行顺序。
  const script = `
    process.env.PROTOCOL_TEST_CLAIM_DELAY_MS = '800';
    const lifecycle = require('./src/lifecycle');
    const worker = require('./src/workers/protocolWorker');
    (async () => {
      const claiming = worker.processOne();             // 越过检查,卡在"认领"里
      await new Promise((r) => setTimeout(r, 150));
      const inflightWhileClaiming = lifecycle.inflightCount();
      let drainDoneAt = null;
      const drained = lifecycle.drain(5000).then((r) => { drainDoneAt = Date.now(); return r; });
      await new Promise((r) => setTimeout(r, 300));
      const drainSettledEarly = drainDoneAt !== null;   // 认领还没回来就判定排空 = 那个坏窗口
      await claiming;
      const r = await drained;
      console.log(JSON.stringify({ inflightWhileClaiming, drainSettledEarly, done: r.done }));
      process.exit(0);
    })().catch((e) => { console.log(JSON.stringify({ error: e.message })); process.exit(1); });
  `;
  const { execFileSync } = require('node:child_process');
  const out = execFileSync(process.execPath, ['-e', script], {
    cwd: path.join(__dirname, '..'), encoding: 'utf8', stdio: ['ignore', 'pipe', 'pipe'],
    env: { ...process.env, PAYMONGO_SECRET_KEY: '', COINS_WEB_API_KEY: '' },
  });
  const r = JSON.parse(out.trim().split('\n').filter((l) => l.startsWith('{')).pop());
  assert.equal(r.error, undefined, `child failed: ${r.error}`);
  assert.equal(r.inflightWhileClaiming, 1, 'a processOne that is mid-claim must already be counted as in-flight');
  assert.equal(r.drainSettledEarly, false, 'drain must not report an empty fleet while a claim is still in flight');
  assert.equal(r.done, true, 'once the claim finished, drain settles');
});

test('排水开始后不再发新的占位', () => {
  const lifecycle = require('../src/lifecycle');
  // drain() 已经在上一条里把 draining 置位了(同一个进程内的模块状态)
  assert.equal(lifecycle.isDraining(), true);
  assert.equal(lifecycle.begin('should be refused'), null, 'begin() must refuse new work once draining started');
});
