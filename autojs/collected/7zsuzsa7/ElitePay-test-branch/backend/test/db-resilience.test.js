'use strict';

/**
 * 回归测试 · T27 连接层韧性。
 *
 * 2026-09-06 事故:数据库主机卡死约 6 分钟,业务却中断了 20 分钟,三个进程全部要人工 pm2 restart。
 * 多出来的时间不在库上,在应用连不回来。本地复现时还发现了比事故报告更狠的一层:
 * **库停掉后,一个请求就能把进程打死** —— payout/create 的 getConnection() 在 try 之外,
 * 而 Express 4 不接管 async handler 的 rejection,Node 默认对未捕获 rejection 是崩溃退出。
 *
 *   1) 库不可用时 payout/create 必须快速返回 503 + db_unavailable,而且**进程要活着**
 *   2) liveness 不碰库:库没了它照样 200(库挂不该让进程守护去重启进程)
 *   3) readiness 碰库:连续失败到阈值后返回 503(状态码必须变,否则探测看不见)
 *   4) isDbUnavailable 认得出"库不可用"这一类,不把普通 SQL 错误也算进去
 *
 * 用 DB_PORT 指向一个没人监听的端口来模拟库不可用 —— 不需要真的停本机数据库。
 * 「停库→起库→不重启自愈」那条要真停库,在 PR 描述里贴了完整时间线。
 * 对照组:把 payout.routes 里的 getConnection 挪回 try 外面 → 用例 1 变红(进程被打死)。
 */

// 这个文件对库的使用是**间接**的,所以隔离那一行容易漏:它自己不在顶层 require src/,
// 而是 spawn server.js(子进程继承 DB_NAME)+ 在末尾两条用例里惰性 require src/config/db。
// 漏了就落回共用库,和别的文件抢同一批表 —— T18 的隔离是逐文件 opt-in 的。
// 和 DB_PORT 那个"指向死端口模拟库不可用"的手法不冲突:claimSync 只改 DB_NAME,两者正交。
require('./helpers/testDb').claimSync(__filename);   // 每个测试文件一个独立库(见 helpers/testDb.js)

const test = require('node:test');
const assert = require('node:assert/strict');
const { spawn } = require('node:child_process');
const path = require('node:path');
const net = require('node:net');

const DEAD_DB_PORT = '1';   // 没人监听 → connect ECONNREFUSED,等价于库不可用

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
    env: { ...process.env, ROLE: 'api', PAYMONGO_SECRET_KEY: '', COINS_WEB_API_KEY: '', ...env },
    stdio: ['ignore', 'pipe', 'pipe'],
  });
  let out = '';
  child.stdout.on('data', (d) => { out += d; });
  child.stderr.on('data', (d) => { out += d; });
  const waitFor = (re, ms = 30000) => new Promise((resolve, reject) => {
    const t0 = Date.now();
    const iv = setInterval(() => {
      if (re.test(out)) { clearInterval(iv); resolve(); }
      else if (child.exitCode !== null) { clearInterval(iv); reject(new Error(`exited (${child.exitCode}):\n${out.slice(-800)}`)); }
      else if (Date.now() - t0 > ms) { clearInterval(iv); reject(new Error(`timeout:\n${out.slice(-800)}`)); }
    }, 80);
  });
  return { child, logs: () => out, waitFor, alive: () => child.exitCode === null, kill: () => { try { child.kill('SIGKILL'); } catch (_) {} } };
}

const createBody = (n) => JSON.stringify({
  api_key: 'probe', sign: 'x', nonce: `n${n}`, timestamp: Math.floor(Date.now() / 1000),
  merchant_order_no: `probe-${n}`, payout_account_no: '09170000000', amount: 1,
});

test('库不可用:payout/create 快速返回 503,而且进程不能被打死', async (t) => {
  const port = await freePort();
  const srv = spawnServer({ PORT: String(port), DB_PORT: DEAD_DB_PORT });
  t.after(srv.kill);
  await srv.waitFor(/listening on/);

  const t0 = Date.now();
  const r = await fetch(`http://127.0.0.1:${port}/api/v1/payout/create`, {
    method: 'POST', headers: { 'content-type': 'application/json' }, body: createBody(1),
  });
  const elapsed = Date.now() - t0;
  const body = await r.json();

  assert.equal(r.status, 503, 'an unreachable database must be a clear 503, not a hang and not a dropped connection');
  assert.equal(body.code, 'db_unavailable', 'the merchant needs a code it can branch on, not a raw mysql error');
  assert.ok(elapsed < 3000, `must fail fast (took ${elapsed}ms)`);

  // 这是最关键的一条:改之前,这一个请求就足以让进程退出
  await new Promise((r2) => setTimeout(r2, 500));
  assert.equal(srv.alive(), true, `the process must survive a database outage:\n${srv.logs().slice(-500)}`);

  // 再来一发,确认不是"第一发侥幸"
  const r2 = await fetch(`http://127.0.0.1:${port}/api/v1/payout/create`, {
    method: 'POST', headers: { 'content-type': 'application/json' }, body: createBody(2),
  });
  assert.equal(r2.status, 503);
  assert.equal(srv.alive(), true);
});

test('liveness 不碰库(库没了照样 200);readiness 碰库(到阈值后 503)', async (t) => {
  const port = await freePort();
  const srv = spawnServer({ PORT: String(port), DB_PORT: DEAD_DB_PORT, READY_FAIL_THRESHOLD: '2' });
  t.after(srv.kill);
  await srv.waitFor(/listening on/);

  const live = await fetch(`http://127.0.0.1:${port}/api/health`);
  assert.equal(live.status, 200, 'liveness must not depend on the database — restarting the process cannot fix the database');
  const liveBody = (await live.json()).data;
  assert.equal(liveBody.role, 'api');

  // 连续失败到阈值才判定不就绪:一次抖动就摘节点比不摘更糟
  const first = await fetch(`http://127.0.0.1:${port}/api/health/ready`);
  assert.equal(first.status, 200, 'a single blip must not take the node out of rotation');
  const second = await fetch(`http://127.0.0.1:${port}/api/health/ready`);
  assert.equal(second.status, 503, 'once the threshold is reached the status code must change, or no probe can see it');
  const readyBody = (await second.json()).data;
  assert.equal(readyBody.db.ok, false);
  assert.ok(readyBody.db.consecutive_failures >= 2);

  assert.equal((await fetch(`http://127.0.0.1:${port}/api/health`)).status, 200, 'liveness stays green throughout');
});

test('isDbUnavailable 只认"库不可用",不把普通 SQL 错误算进去', () => {
  const { isDbUnavailable } = require('../src/config/db');
  for (const err of [
    { code: 'ECONNREFUSED' }, { code: 'PROTOCOL_CONNECTION_LOST' }, { code: 'ETIMEDOUT' },
    { code: 'ER_CON_COUNT_ERROR' }, { message: 'Queue limit reached' },
  ]) assert.equal(isDbUnavailable(err), true, `${JSON.stringify(err)} should count as unavailable`);

  for (const err of [
    { code: 'ER_DUP_ENTRY', message: "Duplicate entry 'x' for key 'uq'" },
    { code: 'ER_PARSE_ERROR' }, { code: 'ER_LOCK_DEADLOCK' }, { message: 'Unknown column x' }, null,
  ]) assert.equal(isDbUnavailable(err), false, `${JSON.stringify(err)} must NOT be treated as a database outage`);
});

test('池的三个参数都可配,且默认值就是事故后定的那组', () => {
  // 参数值本身是决策(队列上限 25、连接超时 3s、池大小不动),写成测试是为了让改动必须解释理由
  delete require.cache[require.resolve('../src/config/db')];
  const pool = require('../src/config/db');
  const cfg = pool.pool.config.connectionConfig ? pool.pool.config : pool.config;
  assert.equal(cfg.connectionLimit, 10, 'connectionLimit must stay 10 — connections were never the bottleneck');
  assert.equal(cfg.queueLimit, 25, 'an unbounded queue is what turned a 6-minute database outage into a 20-minute one');
  assert.equal(cfg.connectionConfig.connectTimeout, 3000, 'without a connect timeout the queue can never drain');
});
