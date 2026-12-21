'use strict';

/**
 * 回归测试 · T3 作业启动失败不能被静默吞掉。
 *
 *   1) 有作业启动即抛错 → 进程拒绝启动(exit 1),日志点名是哪个,并尝试发告警
 *   2) JOBS_FAIL_FAST=0 时带伤运行,但 /api/health 的 jobs_failed 必须暴露出来、jobs_ok=false
 *   3) USDT_MONITOR_ENABLED 没设时,trongridMonitor 记在 skipped 而**不是** started
 *      —— 这行日志是切流前判断"这台机器在干什么"的唯一依据,不能说谎
 *
 * 假作业用 server.js 的测试钩子 JOBS_TEST_INJECT_FAILURE=<name> 注入。需要本地数据库。
 * 对照组:把 startJobs() 里的 failed 收集与 reportJobFailures 换回原来的 console.error → 用例 1、2 变红。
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
  const child = spawn(process.execPath, [path.join(__dirname, '..', 'src', 'server.js')], {
    cwd: path.join(__dirname, '..'),
    env: { ...process.env, PAYMONGO_SECRET_KEY: '', COINS_WEB_API_KEY: '', USDT_MONITOR_ENABLED: '', JOBS_TEST_INJECT_FAILURE: '', JOBS_FAIL_FAST: '', ...env },
    stdio: ['ignore', 'pipe', 'pipe'],
  });
  let out = '';
  child.stdout.on('data', (d) => { out += d; });
  child.stderr.on('data', (d) => { out += d; });
  const waitFor = (re, ms = 40000) => new Promise((resolve, reject) => {
    const t0 = Date.now();
    const iv = setInterval(() => {
      if (re.test(out)) { clearInterval(iv); resolve(); }
      else if (child.exitCode !== null) { clearInterval(iv); reject(new Error(`exited (${child.exitCode}) before "${re}":\n${out.slice(-1200)}`)); }
      else if (Date.now() - t0 > ms) { clearInterval(iv); reject(new Error(`timeout waiting for "${re}":\n${out.slice(-1200)}`)); }
    }, 80);
  });
  // 带上限:修复被去掉时(对照组)进程根本不会退出,测试要红得干脆,不能挂住
  const exited = (ms = 20000) => new Promise((resolve) => {
    if (child.exitCode !== null) return resolve(child.exitCode);
    const t = setTimeout(() => resolve('did-not-exit'), ms);
    child.once('exit', (c) => { clearTimeout(t); resolve(c); });
  });
  return { child, logs: () => out, waitFor, exited, kill: () => { try { child.kill('SIGKILL'); } catch (_) {} } };
}

test('作业启动失败 → 拒绝启动(exit 1),日志点名并尝试告警', async (t) => {
  const srv = spawnServer({ ROLE: 'primary', PORT: String(await freePort()), JOBS_TEST_INJECT_FAILURE: 'boomJob' });
  t.after(srv.kill);
  const code = await srv.exited();
  const logs = srv.logs();
  assert.equal(code, 1, `must refuse to start, exit code was ${code}\n${logs.slice(-800)}`);
  assert.match(logs, /boomJob failed to start/, 'log must name the job that failed');
  assert.match(logs, /ALERT: 1 background job\(s\) failed to start/, 'must raise an alert, not just a console.error line');
  assert.match(logs, /refusing to start/);
});

test('JOBS_FAIL_FAST=0:带伤运行,但 health 必须暴露 jobs_failed 且 jobs_ok=false', async (t) => {
  const port = await freePort();
  const srv = spawnServer({ ROLE: 'primary', PORT: String(port), JOBS_TEST_INJECT_FAILURE: 'boomJob', JOBS_FAIL_FAST: '0' });
  t.after(srv.kill);
  await srv.waitFor(/started \d+ background job\(s\)/);
  const h = await (await fetch(`http://127.0.0.1:${port}/api/health`)).json();
  assert.equal(h.data.jobs_ok, false, 'a machine with a dead job must not report jobs_ok');
  assert.deepEqual(h.data.jobs.failed, ['boomJob']);
  assert.ok(!h.data.jobs.started.includes('boomJob'));
  assert.match(srv.logs(), /ALERT: 1 background job\(s\) failed to start/);
});

test('按配置跳过的作业记在 skipped,不算 started(计数不能说谎)', async (t) => {
  const port = await freePort();
  const srv = spawnServer({ ROLE: 'primary', PORT: String(port) });   // USDT_MONITOR_ENABLED 未设
  t.after(srv.kill);
  await srv.waitFor(/started \d+ background job\(s\)/);
  const h = await (await fetch(`http://127.0.0.1:${port}/api/health`)).json();
  assert.ok(h.data.jobs.skipped.includes('trongridMonitor'), 'disabled monitor belongs in skipped');
  assert.ok(!h.data.jobs.started.includes('trongridMonitor'), 'a job that never started must not be counted as started');
  assert.equal(h.data.jobs_ok, true);
  assert.match(srv.logs(), /skipped by config 1 job\(s\): trongridMonitor/);
});

test('异步启动失败:进程先正常起来、health 200,几秒后才退出(所以部署不能只查一次健康)', async (t) => {
  // protocolWorker.start() 是 20 个作业里唯一异步的(要查特性开关),它失败走的就是这条路径。
  // 这个用例存在的意义是把"部署时只 curl 一次就通过"的漏洞钉死:健康检查必须有观察期。
  const port = await freePort();
  const srv = spawnServer({ ROLE: 'primary', PORT: String(port), JOBS_TEST_INJECT_FAILURE: 'lateBoomJob:2500' });
  t.after(srv.kill);
  await srv.waitFor(/started \d+ background job\(s\)/);

  // 失败还没发生:此刻的健康检查是绿的
  const early = await (await fetch(`http://127.0.0.1:${port}/api/health`)).json();
  assert.equal(early.data.jobs_ok, true, 'health is green before the async failure lands — this is the trap');

  const t0 = Date.now();
  const code = await srv.exited();
  assert.equal(code, 1, 'the process must still refuse to keep running once the async start fails');
  assert.ok(Date.now() - t0 >= 1000, 'the failure lands seconds after startup, not at startup');
  assert.match(srv.logs(), /lateBoomJob.*\(async\)/);
});
