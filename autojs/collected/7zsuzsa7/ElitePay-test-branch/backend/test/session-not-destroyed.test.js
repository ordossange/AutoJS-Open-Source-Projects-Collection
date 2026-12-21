'use strict';

/**
 * 回归测试 · 不许把**别人正在用的**会话扔掉(2026-09-07 21:05,客户点支付等 50 秒)。
 *
 * 生产 gpo_session_events 里的形状:
 *
 *   12:58:26  acct=128  login     src=unknown                          ← 登录成功
 *   12:58:46  acct=128  rejected  src=job:depositStatusSync:liveOrders ← 20 秒后会话就没了
 *   12:59:14  attempt#6 submitted                                      ← 重试后才成功
 *   12:59:28  acct=128  login     src=reloginAndRefreshBalance
 *   12:59:43  acct=128  login     src=reloginAndRefreshBalance         ← 15 秒内又登一次
 *
 * 90 秒内同一个账号登了 3 次、被拒 2 次,而客户的支付请求正夹在中间。
 *
 * 凶手是两处**无条件** clearSession:`reloginAndRefreshBalance` 每轮开头一次
 * (这个作业 60 秒一轮),`protocolWorker.getFreshSession` 每次调用一次。
 * #45 的单飞挡不住它 —— 单飞让 N 个调用方共用一次登录,前提是**那个会话还在**;
 * 它管不住有人主动把大家正在用的会话扔掉。GPO 一个账号只认一个活跃会话。
 *
 *   1) 会话健康时,余额刷新不许清掉它(也不该重登)—— 这条是核心
 *   2) 只有 GPO 亲口说 100005 才清:网络错误不许动会话
 *   3) 延迟登出要同时看在途代收,不能只数代付任务
 *   4) 三处**条件式** clearSession(有证据才清)一个都没被动
 *
 * 对照组:把 reloginAndRefreshBalance 循环顶部那次无条件 clearSession 加回去
 *         → 用例 1 变红。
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

process.env.PROTOCOL_REQUIRE_PROXY = 'false';

const db = require('../src/config/db');
const gpoApi = require('../src/providers/gpo/gpo-api.provider');
const vault = require('../src/services/gateway/credentialVault.service');

// 假 provider:一次网络请求都不发。
let loginCalls = 0;
let balanceMode = 'ok';           // ok | rejected | network
gpoApi.initDetection = async () => ({ ok: true });
gpoApi.login = async () => {
  loginCalls += 1;
  return { authorization: 'tok-' + crypto.randomBytes(6).toString('hex'), accessLevel: 'L1' };
};
gpoApi.getBalance = async () => {
  if (balanceMode === 'rejected') { const e = new Error('code 100005: The user is not logged in'); e.body = { code: 100005 }; throw e; }
  if (balanceMode === 'network') throw new Error('fetch failed: socket hang up');
  return { creditsBalance: 1234.5 };
};

const gpoProtocol = require('../src/services/gpoProtocol.service');

const MOBILE = '09178881234';
let accountId, bindingId;

const accountRow = async () => (await db.execute(`SELECT * FROM gpo_protocol_accounts WHERE id=?`, [accountId]))[0][0];

/** 模拟「另一个调用方已经建好会话并正在用它」。 */
async function seedLiveSession(token = 'tok-someone-else-is-using-this') {
  await db.execute(
    `UPDATE gpo_protocol_accounts SET gpo_session_token=?, gpo_session_at=NOW(), gpo_session_ip='203.0.113.9' WHERE id=?`,
    [token, accountId]);
  loginCalls = 0;
}

test.before(async () => {
  const enc = vault.encrypt({ mpin: '1234' });
  const [a] = await db.execute(
    `INSERT INTO gpo_protocol_accounts (mobile_no, channel, status, mpin_enc, mpin_iv, mpin_tag, created_at, updated_at)
     VALUES (?, 'gpo', 'active', ?, ?, ?, NOW(), NOW())`, [MOBILE, enc.enc, enc.iv, enc.tag]);
  accountId = a.insertId;
  const [b] = await db.execute(
    `INSERT INTO cloud_phone_bindings (provider, cloud_phone_id, business_type, dispatch_mode, status,
       protocol_account_id, gpo_device_id, gpo_app_version, created_at, updated_at)
     VALUES ('geelark', ?, 'gpo', 'protocol', 'active', ?, ?, '1.0.7', NOW(), NOW())`,
    ['cp-' + crypto.randomBytes(4).toString('hex'), accountId, 'dev-' + crypto.randomBytes(6).toString('hex')]);
  bindingId = b.insertId;
});

test.after(async () => { await db.end(); });

test('会话健康时,余额刷新不许把它清掉,也不该重登', async () => {
  const token = 'tok-in-use-by-a-live-deposit';
  await seedLiveSession(token);
  balanceMode = 'ok';

  const balance = await gpoProtocol.reloginAndRefreshBalance(accountId);

  assert.equal(balance, 1234.5, '余额还是要刷到');
  assert.equal(loginCalls, 0,
    '会话是好的就该复用 —— 每轮开头无条件清一次,等于 60 秒一次替别人制造 100005');
  assert.equal((await accountRow()).gpo_session_token, token,
    '别人正在用的会话必须原封不动地还在');
});

test('GPO 亲口说 100005 才清会话 —— 网络错误不许动它', async () => {
  // ① 网络错误:会话没有任何问题,不许清
  const token = 'tok-survives-a-network-blip';
  await seedLiveSession(token);
  balanceMode = 'network';
  await assert.rejects(() => gpoProtocol.reloginAndRefreshBalance(accountId));
  assert.equal((await accountRow()).gpo_session_token, token,
    '网络抖动不是"会话坏了"的证据,清掉就是替别人制造一次 100005');

  // ② 100005:有证据,该清
  await seedLiveSession('tok-really-dead');
  balanceMode = 'rejected';
  await assert.rejects(() => gpoProtocol.reloginAndRefreshBalance(accountId));
  const [ev] = await db.execute(
    `SELECT * FROM gpo_session_events WHERE account_id=? AND event='rejected' ORDER BY id DESC LIMIT 1`, [accountId]);
  assert.equal(ev.length, 1, '有证据的清要留痕,不然又查不动');
  assert.equal(ev[0].source, 'reloginAndRefreshBalance');
  balanceMode = 'ok';
});

test('延迟登出要同时看在途代收,不能只数代付任务', () => {
  const src = require('fs').readFileSync(require.resolve('../src/workers/protocolWorker.js'), 'utf8');
  const guard = /async function maybeDeferredLogout[\s\S]*?\n}/.exec(src)[0];
  assert.match(guard, /gateway_deposit_attempts/,
    '代收和代付共用同一批协议账号,任何"这个账号闲着吗"的判断都必须同时看两边');
  assert.match(guard, /'allocated','cashout_submitted','waiting_sms','processing'/,
    '在途 attempt 的四个状态都要算进去');
  assert.match(guard, /running > 0 \|\| depositing > 0/, '两边任意一边忙都不许登出');
});

test('无条件销毁会话的两处已经消失', () => {
  const fs = require('fs');
  const gpo = fs.readFileSync(require.resolve('../src/services/gpoProtocol.service.js'), 'utf8');
  const loop = /for \(let attempt = 0; attempt < 3;[\s\S]*?\n  \}/.exec(gpo)[0];
  const n = (loop.match(/clearSession/g) || []).length;
  assert.equal(n, 1, `余额刷新的循环里只该剩 1 处 clearSession(有证据的那次),实际 ${n} 处`);

  const worker = fs.readFileSync(require.resolve('../src/workers/protocolWorker.js'), 'utf8');
  const fresh = /async function getFreshSession[\s\S]*?\n}/.exec(worker)[0];
  assert.ok(!/await clearSession\(accountId\)/.test(fresh),
    'getFreshSession 不许再"先毁再建" —— 要换会话就用 ensureSession 的 force(它持锁换)');
  assert.match(fresh, /source:/, '并且要补上 source,别再留 src=unknown');
});

test('三处条件式 clearSession(有证据才清)一个都没被动', () => {
  const fs = require('fs');
  for (const [file, marker] of [
    ['../src/jobs/depositStatusSync.js', /never force a login here just to read the list/],
    ['../src/jobs/syncGpoAccountOrders.js', /must not log an idle account back in/],
    ['../src/jobs/walletHistorySync.js', /Bookkeeping must never wake an account up/],
  ]) {
    const src = fs.readFileSync(require.resolve(file), 'utf8');
    // 注释还在 —— 这三段里的判断是对的,别顺手"统一"掉:它们是受害者不是凶手。
    assert.match(src, marker, `${file} 里那句注释被改掉了`);
    // 而且它们的 clearSession 必须仍然**在 100005 分支里面**,不是被提到外面变成无条件。
    const guarded = /100005[\s\S]{0,600}?clearSession/.test(src);
    assert.ok(guarded, `${file} 的 clearSession 必须仍然只在收到 100005 之后才执行`);
  }
});
