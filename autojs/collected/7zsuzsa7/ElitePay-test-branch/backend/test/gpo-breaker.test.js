'use strict';

/**
 * 回归测试 · P0-③ GPO 上游熔断 + 并发上限。
 *
 *   1) 某账号连续 3 次超时 → 派单候选里不再有它(第 2 次时还在)
 *   2) 冷却期过后自动恢复:候选里重新出现;一笔成功清零并记录恢复
 *   3) 压测:GPO 上游全部挂起、并发打 60 个请求 → 上游最多只收到 GPO_MAX_INFLIGHT(20)个连接,
 *      其余请求快速失败(preSend,可安全重试);期间 /api/health 每次都 200 且 <100ms
 *
 * 需要本地数据库。临时账号 gpo_code 以 BRKTEST_ 开头,结束后删除。
 * 对照组:① 把 receiverRegionService 候选查询里的 `AND ${BREAKER_SKIP}` 删掉 → 用例 1 变红
 *         ② 把 gpo-api.provider 里 `await _acquireSlot(path)` 删掉 → 用例 3 "上游连接数 ≤ 20" 变红
 */

require('dotenv').config();
require('./helpers/testDb').claimSync(__filename);   // 每个测试文件一个独立库(见 helpers/testDb.js)
const test = require('node:test');
const assert = require('node:assert/strict');
const http = require('node:http');
const net = require('node:net');

const DB_HOST = process.env.DB_HOST || '127.0.0.1';
if (!['localhost', '127.0.0.1', '::1'].includes(DB_HOST) && process.env.ALLOW_DESTRUCTIVE_DB_TEST !== '1') {
  throw new Error(`Refusing to run against non-local DB host ${DB_HOST}`);
}

// 上游 mock:接受连接后永远不回应(模拟 GPO 挂死)。必须在 require provider 之前定好 GPO_API_BASE。
let hangServer; let hangConnections = 0; const hangSockets = new Set();
const HANG_PORT = 39901;
process.env.GPO_API_BASE = `http://127.0.0.1:${HANG_PORT}`;
process.env.GPO_MAX_INFLIGHT = '20';
process.env.GPO_INFLIGHT_WAIT_MS = '500';
process.env.GPO_BREAKER_THRESHOLD = '3';
process.env.GPO_BREAKER_COOLDOWN_MS = '300000';

const pool = require('../src/config/db');
const breaker = require('../src/services/gpoBreaker.service');
const region = require('../src/services/receiverRegionService');
const gpo = require('../src/providers/gpo/gpo-api.provider');

const REGION = 'BRKTEST_REGION';
let acctId;

// 让临时账号在"现在"处于班次内(班次/工作日过滤只看马尼拉当前时段)
function shiftNow() {
  const mnl = new Date(Date.now() + 8 * 3600e3);
  const h = mnl.getUTCHours(); const shift = h < 8 ? '0-8' : h < 16 ? '8-16' : '16-24';
  const other = shift === '0-8' ? '8-16' : '0-8';
  const day = ((mnl.getUTCDay() + 6) % 7) + 1;           // 周一=1..周日=7
  const days = [1, 2, 3, 4, 5, 6, 7].filter((d) => d !== (day % 7) + 1).join(',');  // 休一天,不是今天
  return { shifts: `${shift},${other}`.split(',').sort().join(','), days };
}

test.before(async () => {
  await pool.execute(`DELETE FROM gpo_protocol_accounts WHERE gpo_code LIKE 'BRKTEST_%'`);
  const { shifts, days } = shiftNow();
  const [r] = await pool.execute(
    `INSERT INTO gpo_protocol_accounts (mobile_no, gpo_code, gpo_region, status, payout_enabled, last_real_balance, min_balance, work_shifts, work_days)
     VALUES ('09000000001', 'BRKTEST_A', ?, 'active', 1, 100000, 0, ?, ?)`, [REGION, shifts, days]);
  acctId = r.insertId;
  hangServer = net.createServer((sock) => { hangConnections += 1; hangSockets.add(sock); sock.on('error', () => {}); sock.on('close', () => hangSockets.delete(sock)); /* never respond */ });
  await new Promise((res) => hangServer.listen(HANG_PORT, '127.0.0.1', res));
});
test.after(async () => {
  await pool.execute(`DELETE FROM gpo_protocol_accounts WHERE gpo_code LIKE 'BRKTEST_%'`);
  for (const sock of hangSockets) sock.destroy();   // 挂着的连接不销毁,close() 永远不回调
  await new Promise((res) => hangServer.close(() => res()));
  await pool.end();
});

async function isCandidate() {
  const conn = await pool.getConnection();
  try { const a = await region.selectAccountFromRegion(conn, REGION, 100); return !!a && a.id === acctId; }
  finally { conn.release(); }
}

test('连续 3 次超时 → 熔断,派单候选里不再有该账号', async () => {
  assert.equal(await isCandidate(), true, 'sanity: account is dispatchable before failures');
  const timeoutErr = Object.assign(new Error('GPO API /vj-service/rf/ecOrder/order timed out after 55000ms'), { timedOut: true });
  assert.equal(breaker.classify(timeoutErr), 'timeout');
  assert.equal(breaker.classify(Object.assign(new Error('GPO API → code 100005: The user is not logged in'), { gpoCode: 100005 })), 'not_logged_in');
  assert.equal(breaker.classify(new Error('GPO balance insufficient')), null, 'business errors must not count');

  await breaker.recordFailure(acctId, 'timeout', 'task#1 submit');
  await breaker.recordFailure(acctId, 'timeout', 'task#2 submit');
  assert.equal(await isCandidate(), true, 'still dispatchable after 2 failures');
  const r = await breaker.recordFailure(acctId, 'timeout', 'task#3 submit');
  assert.equal(r.failures, 3);
  assert.ok(r.open_until, 'breaker_open_until must be set');
  assert.equal(await isCandidate(), false, '4th task must NOT be dispatched to the tripped account');
});

test('冷却期过后自动恢复;成功清零', async () => {
  // 把到期时间拨到过去 = 冷却期结束
  await pool.execute(`UPDATE gpo_protocol_accounts SET breaker_open_until = DATE_SUB(NOW(), INTERVAL 1 SECOND) WHERE id = ?`, [acctId]);
  assert.equal(await isCandidate(), true, 'dispatchable again after cooldown (half-open)');
  // 半开时再失败一次 → 立即重新熔断(计数没清)
  await breaker.recordFailure(acctId, 'not_logged_in', 'task#4 session');
  assert.equal(await isCandidate(), false, 'one more failure in half-open re-opens immediately');
  await pool.execute(`UPDATE gpo_protocol_accounts SET breaker_open_until = DATE_SUB(NOW(), INTERVAL 1 SECOND) WHERE id = ?`, [acctId]);
  await breaker.recordSuccess(acctId);
  const [[row]] = await pool.execute(`SELECT breaker_failures, breaker_open_until, breaker_reason FROM gpo_protocol_accounts WHERE id = ?`, [acctId]);
  assert.equal(Number(row.breaker_failures), 0);
  assert.equal(row.breaker_open_until, null);
  assert.equal(await isCandidate(), true);
});

test('压测:上游全挂 + 60 并发 → 上游只收到 ≤20 连接,其余快速失败;/api/health 全程 <100ms', async () => {
  const app = require('../src/app');
  const server = await new Promise((res) => { const s = http.createServer(app).listen(0, '127.0.0.1', () => res(s)); });
  const base = `http://127.0.0.1:${server.address().port}`;
  try {
    hangConnections = 0;
    const N = 60;
    const results = [];
    const started = Date.now();
    const calls = Array.from({ length: N }, () =>
      gpo.getBalance('tok', { timeoutMs: 8000 }).then(() => results.push('ok'), (e) => results.push(e.code || (e.timedOut ? 'TIMEOUT' : e.message))));
    // 等 0.8s 让 20 个占满、其余等 500ms 后放弃
    await new Promise((r) => setTimeout(r, 800));
    // 上游挂着 20 个的同时探 health
    const lat = [];
    for (let i = 0; i < 20; i += 1) {
      const t0 = process.hrtime.bigint();
      const resp = await fetch(`${base}/api/health`);
      const ms = Number(process.hrtime.bigint() - t0) / 1e6;
      assert.equal(resp.status, 200);
      lat.push(ms);
      await new Promise((r) => setTimeout(r, 50));
    }
    const worst = Math.max(...lat);
    const st = gpo.getStats();
    console.log(`  [load] upstream connections=${hangConnections} inflight=${st.inflight} waiting=${st.waiting} health max=${worst.toFixed(1)}ms p50=${lat.sort((a, b) => a - b)[10].toFixed(1)}ms`);
    assert.ok(hangConnections <= 20, `upstream must see at most GPO_MAX_INFLIGHT=20 connections, saw ${hangConnections}`);
    assert.ok(st.inflight <= 20, `inflight ${st.inflight} > cap`);
    assert.ok(worst < 100, `/api/health must stay <100ms while GPO hangs, worst ${worst.toFixed(1)}ms`);
    await Promise.all(calls);
    const busy = results.filter((r) => r === 'GPO_BUSY').length;
    const timedOut = results.filter((r) => r === 'TIMEOUT').length;
    console.log(`  [load] after ${Date.now() - started}ms: GPO_BUSY=${busy} TIMEOUT=${timedOut} other=${N - busy - timedOut}`);
    assert.equal(busy, N - 20, 'requests beyond the cap fail fast with GPO_BUSY (preSend, safe to retry)');
    assert.equal(timedOut, 20, 'the 20 that got a slot hit the request timeout');
  } finally {
    await new Promise((r) => server.close(() => r()));
  }
});
