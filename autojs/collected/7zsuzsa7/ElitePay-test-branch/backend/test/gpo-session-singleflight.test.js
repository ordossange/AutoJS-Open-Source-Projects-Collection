'use strict';

/**
 * 回归测试 · GPO 会话建立必须单飞 + 按账号跨进程串行(2026-09-07)。
 *
 * 事故当天:1878 次 100005「用户未登录」,而 gpoProtocol.service.js 里搜不到任何
 * 单飞/锁/mutex。GPO 一个账号只认一个活跃会话,N 个调用方同时发现会话死了就同时登录,
 * 后一次把前一次踢掉 —— 每个调用方都拿到一个转眼就作废的 token。
 *
 *   1) 进程内单飞:同一账号 8 个并发请求 → 只发起 1 次真实登录,8 个拿到同一个 token
 *   2) 跨进程串行:api 和 worker 是两个进程,进程内单飞挡不住。这里用另一个"进程"
 *      持有 gateway_account_locks 上的账号锁来模拟 —— 锁没放之前一次登录都不许发;
 *      对方把会话建好之后,等待方**复用**它的结果,而不是绕过去自己登
 *   3) 埋点:登录留 login 行(带出口 IP 与发起方),100005 留 rejected 行(带 session_ip
 *      与当前 exit_ip,用来判 100005 是不是总跟在出口 IP 变化之后)
 *
 * 对照组:把 gpoProtocol 里 _inflightSessionLogins 那段删掉 → 用例 1 变红(loginCalls=8);
 *         把 accountLock.acquire 那段删掉 → 用例 2 变红(锁还举着就登录了)。
 */

require('dotenv').config();
require('./helpers/testDb').claimSync(__filename);
const test = require('node:test');
const assert = require('node:assert/strict');
const crypto = require('node:crypto');

const DB_HOST = process.env.DB_HOST || '127.0.0.1';
if (!['localhost', '127.0.0.1', '::1'].includes(DB_HOST) && process.env.ALLOW_DESTRUCTIVE_DB_TEST !== '1') {
  throw new Error(`Refusing to run against non-local DB host ${DB_HOST}`);
}

// 无代理环境:让 ensureSession 不因为"没代理"而拒登(生产默认仍然强制走代理)。
process.env.PROTOCOL_REQUIRE_PROXY = 'false';
process.env.GPO_SESSION_LOCK_WAIT_MS = '20000';
process.env.GPO_SESSION_LOCK_POLL_MS = '100';

const db = require('../src/config/db');
// 先拿到 provider 模块对象,再替换它的方法 —— gpoProtocol 持有的是同一个对象引用,
// 所以之后的调用都会走到这里的假实现,一次网络请求都不会发出去。
const gpoApi = require('../src/providers/gpo/gpo-api.provider');
const vault = require('../src/services/gateway/credentialVault.service');

let loginCalls = 0;
let loginDelayMs = 150;
gpoApi.initDetection = async () => ({ ok: true });
gpoApi.login = async () => {
  loginCalls += 1;
  await new Promise((r) => setTimeout(r, loginDelayMs));
  return { authorization: 'tok-' + crypto.randomBytes(8).toString('hex'), accessLevel: 'L1' };
};

const gpoProtocol = require('../src/services/gpoProtocol.service');
const accountLock = require('../src/services/accountLock.service');

// 数一数究竟有几个调用方去抢了账号锁。gpoProtocol 持有的是同一个模块对象,所以这里
// 包一层就能观测到 —— 这是区分"进程内单飞"和"光靠数据库锁串行"的唯一办法:
// 两者最终都只登录 1 次,区别在于后者是 N 个调用方排队各抢一次锁。
const realAcquire = accountLock.acquire;
let acquireCalls = 0;
accountLock.acquire = async (...args) => {
  if (args[2] === 'gpo_session_login') acquireCalls += 1;
  return realAcquire(...args);
};

const MOBILE = '09179998877';
const MPIN = '1234';
let accountId, bindingId;

const sleep = (ms) => new Promise((r) => setTimeout(r, ms));
const sessionRef = () => `gpo-session:acct:${accountId}`;
const accountRow = async () => (await db.execute(`SELECT * FROM gpo_protocol_accounts WHERE id=?`, [accountId]))[0][0];
const events = async (event) => (await db.execute(
  `SELECT * FROM gpo_session_events WHERE account_id=?${event ? ' AND event=?' : ''} ORDER BY id`,
  event ? [accountId, event] : [accountId]))[0];

async function clearSessionAndLocks() {
  await db.execute(`UPDATE gpo_protocol_accounts SET gpo_session_token=NULL, gpo_session_at=NULL, gpo_session_ip=NULL WHERE id=?`, [accountId]);
  await db.execute(`UPDATE gateway_account_locks SET released_at=NOW() WHERE account_ref=? AND released_at IS NULL`, [sessionRef()]);
  loginCalls = 0;
  acquireCalls = 0;
}

test.before(async () => {
  const enc = vault.encrypt({ mpin: MPIN });
  const [a] = await db.execute(
    `INSERT INTO gpo_protocol_accounts (mobile_no, channel, status, mpin_enc, mpin_iv, mpin_tag, created_at, updated_at)
     VALUES (?, 'gpo', 'active', ?, ?, ?, NOW(), NOW())`,
    [MOBILE, enc.enc, enc.iv, enc.tag]);
  accountId = a.insertId;
  const [b] = await db.execute(
    `INSERT INTO cloud_phone_bindings (provider, cloud_phone_id, business_type, dispatch_mode, status,
                                       protocol_account_id, gpo_device_id, gpo_app_version, created_at, updated_at)
     VALUES ('geelark', ?, 'gpo', 'protocol', 'active', ?, ?, '1.0.7', NOW(), NOW())`,
    ['cp-' + crypto.randomBytes(4).toString('hex'), accountId, 'dev-' + crypto.randomBytes(8).toString('hex')]);
  bindingId = b.insertId;
});

test.after(async () => { await db.end(); });

test('进程内单飞:同一账号 8 个并发请求只发起 1 次真实登录,且只去抢 1 次锁', async () => {
  await clearSessionAndLocks();
  await db.execute(`DELETE FROM gateway_account_locks WHERE account_ref=?`, [sessionRef()]);

  const results = await Promise.all(
    Array.from({ length: 8 }, (_, i) =>
      gpoProtocol.ensureSession(bindingId, MOBILE, MPIN, null, true, { source: `test:concurrent#${i}` }))
  );

  assert.equal(loginCalls, 1, `8 个并发只该有 1 次真实登录,实际 ${loginCalls} 次`);
  const tokens = new Set(results.map((r) => r.token));
  assert.equal(tokens.size, 1, '所有调用方必须拿到同一个 token,而不是各自一个转眼被踢掉的');
  assert.equal(results[0].token, (await accountRow()).gpo_session_token);

  // 这一条才真正钉住"进程内"那一层:光靠数据库锁也能串行成 1 次登录,但那是 8 个调用方
  // 排队各抢一次锁。进程内单飞让 7 个直接等同一个 promise,压根不去碰数据库。
  assert.equal(acquireCalls, 1, `进程内 8 个并发只该有 1 个去抢锁,实际 ${acquireCalls} 个`);
});

test('跨进程串行:另一个进程举着账号锁时,一次登录都不许发;它建好后复用其结果', async () => {
  await clearSessionAndLocks();

  // 模拟另一个进程(worker)已经在给这个账号建会话:它持有同一把账号锁。
  const otherHolder = 987654321;
  await accountLock.acquire(sessionRef(), otherHolder, 'gpo_session_login', 'test:other-process', 1);

  const pending = gpoProtocol.ensureSession(bindingId, MOBILE, MPIN, null, true, { source: 'test:this-process' });

  await sleep(700); // 远超轮询间隔 100ms
  assert.equal(loginCalls, 0, '锁还在对方手里就登录 = 把对方刚建的会话踢掉,这正是要修的');

  // 对方登录成功、写好会话、放锁。
  const otherToken = 'tok-other-process';
  await db.execute(
    `UPDATE gpo_protocol_accounts SET gpo_session_token=?, gpo_session_at=NOW(), gpo_session_ip='203.0.113.7' WHERE id=?`,
    [otherToken, accountId]);
  await accountLock.release(sessionRef(), otherHolder, 'test-done');

  const got = await pending;
  assert.equal(got.token, otherToken, '拿不到锁时要等待并复用结果,不是绕过去自己登');
  assert.equal(loginCalls, 0, '全程 0 次自己的登录');
});

test('埋点:登录留 login 行(出口 IP + 发起方),100005 留 rejected 行(session_ip vs 当前 exit_ip)', async () => {
  await clearSessionAndLocks();
  await db.execute(`DELETE FROM gpo_session_events WHERE account_id=?`, [accountId]);

  await gpoProtocol.ensureSession(bindingId, MOBILE, MPIN, null, true, { source: 'job:test-suite' });

  const logins = await events('login');
  assert.equal(logins.length, 1);
  assert.equal(logins[0].source, 'job:test-suite', '要能回答"是谁在建会话"');
  assert.ok('exit_ip' in logins[0], '要记实际生效的出口 IP');
  assert.match(String(logins[0].token_fp), /^[0-9a-f]{8}$/, 'token 只留哈希前 8 位');
  assert.ok(!String(JSON.stringify(logins[0])).includes((await accountRow()).gpo_session_token),
    'token 明文绝不能落库');

  // 会话是在 203.0.113.7 建的,现在出口换成了别的 —— 这正是要比对的那组数据。
  await db.execute(`UPDATE gpo_protocol_accounts SET gpo_session_ip='203.0.113.7' WHERE id=?`, [accountId]);
  await gpoProtocol.recordSessionRejected(accountId,
    { bindingId, source: 'job:depositStatusSync:liveOrders', detail: 'code 100005: The user is not logged in' });

  const rejected = await events('rejected');
  assert.equal(rejected.length, 1);
  assert.equal(rejected[0].session_ip, '203.0.113.7', '会话是从哪个出口建的');
  assert.equal(rejected[0].source, 'job:depositStatusSync:liveOrders', '事故当天缺的正是这一栏');
  assert.match(rejected[0].detail, /100005/);
});
