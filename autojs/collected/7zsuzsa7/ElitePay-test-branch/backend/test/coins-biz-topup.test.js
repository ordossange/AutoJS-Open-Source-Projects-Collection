'use strict';

/**
 * 回归测试 · COINS_BIZ(Coins 商务账号 Checkout)内充:资金正确性与轮询安全。
 * 对应 PR #54 返工任务书第 10 节的 14 项场景。
 *
 * 原则:Coins 的 SUCCEEDED 只是必要条件 —— 订单引用、交易号、币种、金额四项全部对齐,
 *      才允许进入上分主干。每条用例都核对余额/账本/订单状态/官方调用次数,不写只断言
 *      "返回 ok" 的弱测试。
 *
 * Coins 客户端全部打桩,不访问真实 Coins;数据库是本文件独占的隔离库(helpers/testDb)。
 */
require('dotenv').config();
require('./helpers/testDb').claimSync(__filename);
const test = require('node:test');
const assert = require('node:assert/strict');
const crypto = require('crypto');
const express = require('express');

const db = require('../src/config/db');
const { makeSign } = require('../src/utils/hmac');
const coinsBiz = require('../src/services/coinsBiz.service');
const telegram = require('../src/services/telegramNotify.service');
const engine = require('../src/services/topupEngine.service');
const svc = require('../src/services/coinsBizTopup.service');

// ── 打桩 ──────────────────────────────────────────────────────────────────────
let stubStatus = null;
let statusCalls = 0;              // 官方 status-check 被真正调用了几次
let createdCheckouts = [];
let alerts = [];

coinsBiz.configured = () => true;
coinsBiz.checkoutStatus = async () => { statusCalls++; return stubStatus; };
coinsBiz.createCheckout = async (args) => {
  createdCheckouts.push(args);
  return { checkout_id: 'CO_' + args.requestId, checkout_url: 'https://pay.example/' + args.requestId, deeplink_url: null };
};
telegram.notifyAdmin = async (event, text) => { alerts.push({ event, text }); return true; };

const okStatus = (t, over = {}) => ({
  status: 'SUCCEEDED', checkout_id: t.channel_order_no, request_id: t.topup_no,
  currency: 'PHP', total_amount: t.amount, payment_method: 'COINS_P2P', ...over,
});

let merchantId, apiKey, apiSecret, server, baseUrl;
const MERCHANT_CODE = 'cbz_' + crypto.randomBytes(4).toString('hex');

async function mkTopup({ amount = 100, currency = 'PHP', status = 'waiting_payment', orderNo = 'CO_' + crypto.randomBytes(3).toString('hex'),
                         txId = null, nextCheckAt = null, createdAgoH = 0 } = {}) {
  const no = 'TU' + crypto.randomBytes(6).toString('hex').toUpperCase();
  const [r] = await db.execute(
    `INSERT INTO gateway_merchant_topups
       (topup_no, merchant_id, amount, currency, status, channel, channel_order_no, channel_tx_id, channel_next_check_at, created_at)
     VALUES (?,?,?,?,?,'COINS_BIZ',?,?,?, NOW() - INTERVAL ? HOUR)`,
    [no, merchantId, amount, currency, status, orderNo, txId, nextCheckAt, createdAgoH]
  );
  return { id: r.insertId, topup_no: no, amount, currency, channel_order_no: orderNo };
}
const readTopup = async (id) =>
  (await db.execute(`SELECT status, channel_tx_id, channel_status, channel_check_note, credit_amount FROM gateway_merchant_topups WHERE id=?`, [id]))[0][0];
const balanceOf = async () =>
  Number((await db.execute(`SELECT available_balance b FROM gateway_merchant_balances WHERE merchant_id=? AND currency='PHP'`, [merchantId]))[0][0]?.b ?? 0);
const ledgerCount = async (topupId) =>
  Number((await db.execute(`SELECT COUNT(*) n FROM gateway_merchant_balance_logs WHERE ref_type='topup' AND ref_id=?`, [topupId]))[0][0].n);
const issuesOf = async (topupId) =>
  (await db.execute(`SELECT issue_type, occurrences, status, detail FROM gateway_topup_issues WHERE topup_id=?`, [topupId]))[0];

test.before(async () => {
  apiKey = 'k_' + crypto.randomBytes(10).toString('hex');
  apiSecret = crypto.randomBytes(16).toString('hex');
  await db.execute(
    `INSERT INTO gateway_merchants (merchant_code, merchant_name, status, currency, api_key, api_secret, topup_fee_rate)
     VALUES (?, 'COINS_BIZ Test', 'active', 'PHP', ?, ?, 0)`,
    [MERCHANT_CODE, apiKey, apiSecret]
  );
  const [[m]] = await db.execute(`SELECT id FROM gateway_merchants WHERE merchant_code=? LIMIT 1`, [MERCHANT_CODE]);
  merchantId = m.id;
  await engine.setAutoCredit('COINS_BIZ', true);

  const app = express();
  app.use(express.json());
  app.use('/api/v1/topup', require('../src/routes/gateway/topup.routes'));
  server = app.listen(0);
  await new Promise((r) => server.once('listening', r));
  baseUrl = `http://127.0.0.1:${server.address().port}`;
});
test.after(async () => { server?.close(); await db.end(); });
test.beforeEach(() => { stubStatus = null; statusCalls = 0; createdCheckouts = []; alerts = []; });

async function apiCreate(body) {
  const payload = { api_key: apiKey, timestamp: Math.floor(Date.now() / 1000), nonce: crypto.randomBytes(8).toString('hex'), ...body };
  payload.sign = makeSign(payload, apiSecret);
  const res = await fetch(`${baseUrl}/api/v1/topup/create`, {
    method: 'POST', headers: { 'content-type': 'application/json' }, body: JSON.stringify(payload),
  });
  return { status: res.status, body: await res.json() };
}

// ── ①② 币种 ─────────────────────────────────────────────────────────────────
test('① COINS_BIZ + USD:API 400,不建本地单,不调 Coins', async () => {
  const before = Number((await db.execute(`SELECT COUNT(*) n FROM gateway_merchant_topups WHERE merchant_id=?`, [merchantId]))[0][0].n);
  const r = await apiCreate({ amount: 100, currency: 'USD', channel: 'COINS_BIZ' });
  assert.equal(r.status, 400);
  assert.match(r.body.message, /PHP/);
  const after = Number((await db.execute(`SELECT COUNT(*) n FROM gateway_merchant_topups WHERE merchant_id=?`, [merchantId]))[0][0].n);
  assert.equal(after, before, '不能落库');
  assert.equal(createdCheckouts.length, 0, '不能调 Coins');
});

test('② DB 里被写成非 PHP 的单:service 再次拒绝建收款单(不只靠路由自觉)', async () => {
  const t = await mkTopup({ currency: 'USD', status: 'pending', orderNo: null });
  await assert.rejects(() => svc.createForTopup(t.id), /PHP/);
  assert.equal(createdCheckouts.length, 0);
});

// ── ③④⑤⑥ 证据四项 ───────────────────────────────────────────────────────────
test('③ requestId 不匹配:不上分,余额不变,落 issue', async () => {
  const t = await mkTopup();
  stubStatus = okStatus(t, { request_id: 'TU_SOMEONE_ELSE' });
  const before = await balanceOf();
  const out = await svc.syncOne(t.id);
  assert.equal(out.action, 'mismatch');
  assert.equal(await balanceOf(), before);
  assert.equal((await readTopup(t.id)).channel_tx_id, null);
  const issues = await issuesOf(t.id);
  assert.equal(issues.length, 1);
  assert.equal(issues[0].issue_type, 'evidence_mismatch');
});

test('④ checkoutId 缺失:不上分,channel_tx_id 绝不出现 "null"/"undefined"', async () => {
  const t = await mkTopup();
  stubStatus = okStatus(t, { checkout_id: null });
  const out = await svc.syncOne(t.id);
  assert.equal(out.action, 'mismatch');
  const row = await readTopup(t.id);
  assert.equal(row.channel_tx_id, null);
  assert.notEqual(row.channel_tx_id, 'null');
  assert.notEqual(row.channel_tx_id, 'undefined');
});

test('④b checkoutId 与本地不符:不上分', async () => {
  const t = await mkTopup();
  stubStatus = okStatus(t, { checkout_id: 'CO_OTHER' });
  assert.equal((await svc.syncOne(t.id)).action, 'mismatch');
  assert.equal((await readTopup(t.id)).channel_tx_id, null);
});

test('⑤ 金额缺失 / 相差 0.01(按整数分比较):都不上分', async () => {
  const missing = await mkTopup({ amount: 100 });
  stubStatus = okStatus(missing, { total_amount: undefined });
  assert.equal((await svc.syncOne(missing.id)).action, 'mismatch');

  const off = await mkTopup({ amount: 100 });
  stubStatus = okStatus(off, { total_amount: 99.99 });
  const out = await svc.syncOne(off.id);
  assert.equal(out.action, 'mismatch');
  assert.ok(out.problems.some((p) => /金额不符/.test(p)));
  assert.equal(await ledgerCount(off.id), 0);
});

test('⑥ 官方币种缺失 / 不是 PHP:都不上分', async () => {
  const noCur = await mkTopup();
  stubStatus = okStatus(noCur, { currency: null });
  let out = await svc.syncOne(noCur.id);
  assert.equal(out.action, 'mismatch');
  assert.ok(out.problems.some((p) => /官方未返回币种/.test(p)));

  const usd = await mkTopup();
  stubStatus = okStatus(usd, { currency: 'USD' });
  out = await svc.syncOne(usd.id);
  assert.equal(out.action, 'mismatch');
  assert.equal(await ledgerCount(usd.id), 0);
});

// ── ⑦ 证据齐全:只上分一次 ───────────────────────────────────────────────────
test('⑦ 四项对齐:上分一次;回调与 poller 并发触发仍只有一条账本、一次余额增量', async () => {
  const t = await mkTopup({ amount: 250 });
  stubStatus = okStatus(t);
  const before = await balanceOf();
  // 并发:模拟回调与轮询同时命中同一单
  const [a, b] = await Promise.all([svc.syncOne(t.id, { force: true }), svc.syncOne(t.id, { force: true })]);
  const actions = [a.action, b.action];
  assert.ok(actions.includes('credited'), '至少一条上分成功');
  assert.equal(await balanceOf(), before + 250, '余额只加一次');
  assert.equal(await ledgerCount(t.id), 1, '账本只有一条');
  const row = await readTopup(t.id);
  assert.equal(row.status, 'success');
  assert.equal(row.channel_tx_id, t.channel_order_no);
});

// ── ⑧ 观测模式 ───────────────────────────────────────────────────────────────
test('⑧ auto_credit=0 且官方 SUCCEEDED:余额不动,但官方状态与 review 持久化可见', async () => {
  await engine.setAutoCredit('COINS_BIZ', false);
  try {
    const t = await mkTopup({ amount: 77 });
    stubStatus = okStatus(t);
    const before = await balanceOf();
    assert.equal((await svc.syncOne(t.id)).action, 'observed');
    assert.equal(await balanceOf(), before, '观测模式不能动钱');
    const row = await readTopup(t.id);
    assert.equal(row.channel_tx_id, null);
    assert.equal(row.channel_status, 'SUCCEEDED', '官方状态必须留痕,不能只打日志');
    const issues = await issuesOf(t.id);
    assert.equal(issues.length, 1);
    assert.equal(issues[0].issue_type, 'observed_success');
    assert.equal(issues[0].status, 'open');
  } finally { await engine.setAutoCredit('COINS_BIZ', true); }
});

// ── ⑨ 晚到的成功 ─────────────────────────────────────────────────────────────
test('⑨ 本地已 expired、回调丢失、官方后来 SUCCEEDED:有界窗口内发现,issue 唯一不重复告警', async () => {
  const t = await mkTopup({ status: 'expired' });
  stubStatus = okStatus(t);
  assert.ok((await svc.dueLate(50)).includes(t.id), '过期未上分的单必须仍在复查名单');

  const out = await svc.syncOne(t.id, { force: true });
  assert.equal(out.action, 'stuck');
  assert.equal(alerts.length, 1, '首次必须告警');
  // 再来两轮:issue 只累加,不重复轰炸
  await svc.syncOne(t.id, { force: true });
  await svc.syncOne(t.id, { force: true });
  const issues = await issuesOf(t.id);
  assert.equal(issues.length, 1, 'issue 唯一');
  assert.equal(issues[0].issue_type, 'late_success');
  assert.equal(Number(issues[0].occurrences), 3, '重复发现只累加计数');
  assert.equal(alerts.length, 1, '只告警一次,不能每轮轰炸');
});

test('⑨b 已上分的过期单不再复查(channel_tx_id 非空 → 出名单)', async () => {
  const t = await mkTopup({ status: 'expired', txId: 'CO_DONE_' + crypto.randomBytes(3).toString('hex') });
  assert.ok(!(await svc.dueLate(50)).includes(t.id));
});

// ── ⑩ 公平轮询 ───────────────────────────────────────────────────────────────
test('⑩ 51 条以上 pending:有限轮次内第 51 条及之后一定被查到,不会永远只扫前 50', async () => {
  await db.execute(`DELETE FROM gateway_merchant_topups WHERE merchant_id=? AND status IN ('pending','waiting_payment','paid_submitted')`, [merchantId]);
  const ids = [];
  for (let i = 0; i < 55; i++) ids.push((await mkTopup()).id);
  const tail = ids.slice(50);                       // 第 51 条及以后

  stubStatus = { status: 'PENDING' };
  const seen = new Set();
  for (let round = 0; round < 4; round++) {
    const due = await svc.dueLive(20);
    for (const id of due) { seen.add(id); await svc.syncOne(id); }
  }
  const missed = tail.filter((id) => !seen.has(id));
  assert.equal(missed.length, 0, `第 51 条及以后必须在有限轮次内被查到,漏了 ${missed.length} 条`);
});

// ── ⑪ 回调去抖 ───────────────────────────────────────────────────────────────
test('⑪ 同一 reference 连续回调 100 次:官方 status-check 不会被调用 100 次', async () => {
  const t = await mkTopup();
  stubStatus = { status: 'PENDING' };
  statusCalls = 0;
  for (let i = 0; i < 100; i++) await svc.syncOne(t.id);      // 非 force,走去抖
  assert.equal(statusCalls, 1, `应当只真调 1 次,实际 ${statusCalls} 次`);
});

test('⑪b 未知 reference 不会触发官方查询', async () => {
  statusCalls = 0;
  const id = await svc.findByRef({ requestId: 'TU_DOES_NOT_EXIST' });
  assert.equal(id, null);
  assert.equal(statusCalls, 0);
});

// ── ⑫ 预算与 429/418 ─────────────────────────────────────────────────────────
test('⑫ 预算用尽:后续调用被拒,轮巡提前结束而不是继续打满', async () => {
  const [[b]] = await db.execute(`SELECT used FROM gateway_api_rate_budget WHERE bucket='coins_biz'`);
  assert.ok(b, '预算行必须存在(迁移已建)');
  await db.execute(`UPDATE gateway_api_rate_budget SET window_started_at=NOW(), used=999999 WHERE bucket='coins_biz'`);
  try {
    await assert.rejects(() => coinsBiz.consumeBudget(), (e) => e.code === 'rate_limited');
  } finally {
    await db.execute(`UPDATE gateway_api_rate_budget SET used=0, window_started_at=NOW(), paused_until=NULL WHERE bucket='coins_biz'`);
  }
});

test('⑫b 收到 418 后暂停主动调用(不继续重试扩大封禁)', async () => {
  await coinsBiz.pauseUpstream(600, 'Coins 返回 HTTP 418');
  try {
    await assert.rejects(() => coinsBiz.consumeBudget(), (e) => e.code === 'upstream_paused');
    const st = await coinsBiz.rateState();
    assert.ok(st.paused_until, '暂停时刻必须可见');
  } finally {
    await db.execute(`UPDATE gateway_api_rate_budget SET paused_until=NULL, pause_reason=NULL, used=0 WHERE bucket='coins_biz'`);
  }
});

test('⑫c 本地预算上限显著低于 Coins 的 120/分', () => {
  assert.ok(coinsBiz.RATE_LIMIT_PER_MIN < 120);
});

// ── ⑬ 全局回调重试唯一所有者 ─────────────────────────────────────────────────
test('⑬ coinsBizCheckoutPoller 不调全局 retryTopupCallbacks,而 topupPoller 仍调一次', async () => {
  let retried = 0;
  const orig = engine.retryTopupCallbacks;
  const origExpire = engine.expireOverdue;
  engine.retryTopupCallbacks = async () => { retried++; return 0; };
  engine.expireOverdue = async () => 0;
  try {
    await require('../src/jobs/coinsBizCheckoutPoller').tick();
    assert.equal(retried, 0, 'Coins poller 不得抢全局回调重试');
    await require('../src/jobs/topupPoller').tick();
    assert.equal(retried, 1, 'topupPoller 仍是唯一所有者');
  } finally { engine.retryTopupCallbacks = orig; engine.expireOverdue = origExpire; }
});

// ── ⑭ 有效期语义 ─────────────────────────────────────────────────────────────
test('⑭ API 返回的付款截止=链接 30 分钟;内部确认宽限是独立的更晚时刻', async () => {
  const r = await apiCreate({ amount: 100, currency: 'PHP', channel: 'COINS_BIZ' });
  assert.equal(r.status, 200, JSON.stringify(r.body));
  const pay = new Date(r.body.expire_at).getTime();
  const payAlias = new Date(r.body.pay_expire_at).getTime();
  const confirm = new Date(r.body.confirm_deadline).getTime();
  assert.equal(pay, payAlias, 'expire_at 必须与 pay_expire_at 同义(老客户端读的是它)');
  const minutes = (pay - Date.now()) / 60000;
  assert.ok(minutes > 28 && minutes <= 30.5, `付款截止应为 30 分钟量级,实为 ${minutes.toFixed(1)} 分钟`);
  assert.ok(confirm > pay, '确认宽限必须晚于付款截止');
  assert.ok(r.body.pay_url, '必须返回收款链接');
});
