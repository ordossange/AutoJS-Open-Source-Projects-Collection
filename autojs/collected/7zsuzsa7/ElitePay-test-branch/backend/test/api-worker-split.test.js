'use strict';

/**
 * 回归测试 · P1-④ API 与 worker 拆成两个进程。
 *
 * 事故本质:同一个 Node 进程里,对外 API 要毫秒级响应,GPO 协议 worker 单次调用可能挂 55 秒;
 * 上游一抽风 API 跟着一起死。拆开后 worker 卡死不应影响 API。
 *
 *   1) ROLE=worker 不监听端口,但启动全部作业
 *   2) ROLE=api 监听端口,不启动任何作业
 *   3) 验收:worker 进程用 SIGSTOP 完全冻住(比 GPO 挂起更极端),
 *      paygpo-api 的 /api/health 和 /api/v1/payout/create 必须照常响应
 *
 * 需要本地数据库(worker 进程会跑迁移)。
 * 对照组:把 SPLIT_CONTROL=1 传给本测试 —— 它改成只起一个 ROLE=primary 进程(= 合并回一个进程),
 * 冻住它之后同样的断言必须变红(请求超时)。
 */

require('dotenv').config();
require('./helpers/testDb').claimSync(__filename);   // 每个测试文件一个独立库(见 helpers/testDb.js)
const test = require('node:test');
const assert = require('node:assert/strict');
const { spawn } = require('node:child_process');
const path = require('node:path');
const net = require('node:net');
const fs = require('node:fs');

const DB_HOST = process.env.DB_HOST || '127.0.0.1';
if (!['localhost', '127.0.0.1', '::1'].includes(DB_HOST) && process.env.ALLOW_DESTRUCTIVE_DB_TEST !== '1') {
  throw new Error(`Refusing to run against non-local DB host ${DB_HOST}`);
}
const CONTROL = process.env.SPLIT_CONTROL === '1';   // 对照组:合并回一个进程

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
    env: { ...process.env, PAYMONGO_SECRET_KEY: '', COINS_WEB_API_KEY: '', PROTOCOL_WORKER_ENABLED: 'false', SPLIT_CONTROL: '', ...env },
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
    }, 100);
  });
  const kill = () => { try { child.kill('SIGCONT'); } catch (_) {} try { child.kill('SIGKILL'); } catch (_) {} };
  return { child, logs: () => out, waitFor, kill };
}

// 带超时的请求:进程被冻住时 fetch 会一直挂着,这里 2 秒判定为"没响应"
async function timedFetch(url, opts = {}, timeoutMs = 2000) {
  const t0 = Date.now();
  try {
    const r = await fetch(url, { ...opts, signal: AbortSignal.timeout(timeoutMs) });
    const body = await r.text();
    return { ok: true, status: r.status, ms: Date.now() - t0, body };
  } catch (e) {
    return { ok: false, error: e.name || e.message, ms: Date.now() - t0 };
  }
}

test('ROLE=worker 不监听端口,但启动全部后台作业', async (t) => {
  const port = await freePort();
  const w = spawnServer({ ROLE: 'worker', PORT: String(port) });
  t.after(w.kill);
  await w.waitFor(/started \d+ background job\(s\)/);
  assert.match(w.logs(), /not listening for HTTP/);
  const probe = await timedFetch(`http://127.0.0.1:${port}/api/health`, {}, 1500);
  assert.equal(probe.ok, false, 'worker must not serve HTTP');
});

test('ROLE=api 监听端口,不启动任何作业', async (t) => {
  const port = await freePort();
  const a = spawnServer({ ROLE: 'api', PORT: String(port) });
  t.after(a.kill);
  // 等的是"跳过作业"那一行,不是"listening on"。
  // server.js 里这两行都在 app.listen 的回调里,listening 先打、logSkippedJobs() 紧随其后;
  // 只等 listening 就立刻断言第二行,等于赌那一小块 stdout 已经送到父进程 ——
  // 2026-09-06 在 CI 上真的赌输过一次(日志里只有前两行,断言当场红)。
  await a.waitFor(/HTTP only — skipped migrations/);
  assert.match(a.logs(), /listening on/);
  assert.doesNotMatch(a.logs(), /started \d+ background job\(s\)/);
  const h = await timedFetch(`http://127.0.0.1:${port}/api/health`);
  assert.equal(h.status, 200);
  assert.match(h.body, /"role":"api"/);
  assert.match(h.body, /"jobs_enabled":false/);
});

test('验收:worker 完全卡死时,API 的 /api/health 与 /api/v1/payout/create 照常响应', async (t) => {
  const apiPort = await freePort();
  const workerPort = await freePort();
  // 对照组(SPLIT_CONTROL=1):合并回一个进程 —— API 和 worker 在同一个 primary 里
  const api = spawnServer(CONTROL
    ? { ROLE: 'primary', PORT: String(apiPort) }
    : { ROLE: 'api', PORT: String(apiPort) });
  t.after(api.kill);
  await api.waitFor(/listening on/);

  let worker = null;
  if (!CONTROL) {
    worker = spawnServer({ ROLE: 'worker', PORT: String(workerPort) });
    t.after(worker.kill);
    await worker.waitFor(/started \d+ background job\(s\)/);
  }

  // 把跑作业的那个进程完全冻住(比 GPO 挂 55 秒更极端:事件循环彻底不动)
  const frozen = CONTROL ? api.child : worker.child;
  frozen.kill('SIGSTOP');
  try {
    await new Promise((r) => setTimeout(r, 500));

    const h = await timedFetch(`http://127.0.0.1:${apiPort}/api/health`);
    console.log(`  [split] health → ${h.ok ? h.status : h.error} in ${h.ms}ms`);
    assert.equal(h.ok, true, `/api/health must respond while the job process is frozen (got ${h.error} after ${h.ms}ms)`);
    assert.equal(h.status, 200);
    assert.ok(h.ms < 500, `/api/health took ${h.ms}ms`);

    // 递单入口:缺字段的请求走完 校验 + 写 api 日志(要用数据库),足以证明 API 进程没被拖住;
    // 真实签名的下单逻辑由 payout-idempotency 等用例覆盖,这里只验"还活着"。
    const c = await timedFetch(`http://127.0.0.1:${apiPort}/api/v1/payout/create`, {
      method: 'POST', headers: { 'content-type': 'application/json' }, body: JSON.stringify({}),
    });
    console.log(`  [split] payout/create → ${c.ok ? c.status : c.error} in ${c.ms}ms`);
    assert.equal(c.ok, true, `/api/v1/payout/create must respond while the job process is frozen (got ${c.error} after ${c.ms}ms)`);
    assert.equal(c.status, 400, 'missing-field request should come back as a normal 400');
  } finally {
    try { frozen.kill('SIGCONT'); } catch (_) {}
  }
});

test('ecosystem:worker 排在 api 之前,且只有 worker 跑迁移', () => {
  // pm2 按 apps 数组顺序启动。api 排前面 = 机器重启后 api 会先于迁移对外服务。
  // ecosystem 现在按部署角色导出不同的 apps(备机只有一个 paygpo-backend),
  // 所以这条要显式按主机加载 —— 默认(读不到角色)是 standby,那是有意的安全侧。
  process.env.DEPLOY_ROLE = 'primary';
  delete require.cache[require.resolve('../ecosystem.config.js')];
  const { apps } = require('../ecosystem.config.js');
  delete process.env.DEPLOY_ROLE;
  delete require.cache[require.resolve('../ecosystem.config.js')];
  assert.deepEqual(apps.map((a) => a.name), ['paygpo-worker', 'paygpo-api'],
    'pm2 starts apps in array order — the migration runner (worker) must come first');
  assert.equal(apps.find((a) => a.name === 'paygpo-worker').env.ROLE, 'worker');
  assert.equal(apps.find((a) => a.name === 'paygpo-api').env.ROLE, 'api');
  // 只有一个写手:api 角色不跑迁移
  const roleOf = (r) => { const prev = process.env.ROLE; process.env.ROLE = r; delete require.cache[require.resolve('../src/config/role')]; const m = require('../src/config/role'); process.env.ROLE = prev; delete require.cache[require.resolve('../src/config/role')]; return m; };
  assert.equal(roleOf('api').runsMigrations, false, 'ROLE=api must never run migrations');
  assert.equal(roleOf('worker').runsMigrations, true);
});

test('部署脚本用 ecosystem 起进程,而且 kill_timeout 大于 drain 上限', () => {
  // 部署顺序(迁移在起进程之前、不许 || true)已经由 main 上的 deploy-workflow-wiring.test.js 管着,
  // 那套逻辑在 #29 之后不在 workflow 内联里,而在 scripts/deploy-remote.sh。这里只管这个 PR 自己的部分:
  // 远端脚本要认得 ecosystem.config.js,而 ecosystem 的 kill_timeout 必须放得下优雅停机(#14)。
  const sh = fs.readFileSync(path.join(__dirname, '..', '..', 'scripts', 'deploy-remote.sh'), 'utf8');
  assert.match(sh, /ecosystem\.config\.js/, 'the remote script must start processes from ecosystem.config.js');

  const { apps } = require('../ecosystem.config.js');
  const killTimeout = apps[0].kill_timeout;
  // #14 的 drain 上限 90s + HTTP 关闭上限 15s = 105s。pm2 的默认值只有 1600ms,
  // 所以两个 PR 必须一起看:先合 #14 而没有这份 ecosystem,SIGTERM 之后 1.6 秒就 SIGKILL,
  // 日志还在说"正在等 90 秒的在途出款"——比没有这个功能更糟。
  assert.ok(killTimeout >= 150000,
    `kill_timeout must leave real headroom over drain(90s)+http close(15s); got ${killTimeout}`);
  for (const a of apps) assert.equal(a.kill_timeout, killTimeout, 'both apps need the same kill_timeout');
});
