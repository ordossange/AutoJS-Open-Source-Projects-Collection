'use strict';

/**
 * 回归测试 · P2-⑩ 幽灵单守卫的 env 健壮性:PAYOUT_GHOST_MINUTES 非法时回落 5 并 warn,自愈 SQL 仍能跑。
 * 在子进程里加载模块(常量在 require 时求值)。需要本地数据库(自愈查询真的执行一次)。
 * 对照组:改回 Number(process.env.PAYOUT_GHOST_MINUTES || 5) → 变红(NaN 进 SQL)。
 */
require('dotenv').config();
require('./helpers/testDb').claimSync(__filename);   // 每个测试文件一个独立库(见 helpers/testDb.js)
const test = require('node:test');
const assert = require('node:assert/strict');
const { execFileSync } = require('node:child_process');
const path = require('node:path');

const DB_HOST = process.env.DB_HOST || '127.0.0.1';
if (!['localhost', '127.0.0.1', '::1'].includes(DB_HOST) && process.env.ALLOW_DESTRUCTIVE_DB_TEST !== '1') {
  throw new Error(`Refusing to run against non-local DB host ${DB_HOST}`);
}

function loadWith(envValue) {
  const script = `
    require('dotenv').config();
    const m = require('./src/jobs/releaseHeldPayoutTasks');
    m.unbindGhostPendingTasks().then((n) => { console.log(JSON.stringify({ ghostMin: m.GHOST_PENDING_MIN, ran: true, n })); process.exit(0); },
      (e) => { console.log(JSON.stringify({ ghostMin: m.GHOST_PENDING_MIN, ran: false, err: e.message })); process.exit(0); });`;
  const env = { ...process.env };
  if (envValue === undefined) delete env.PAYOUT_GHOST_MINUTES; else env.PAYOUT_GHOST_MINUTES = envValue;
  const out = execFileSync(process.execPath, ['-e', script], { cwd: path.join(__dirname, '..'), env, encoding: 'utf8', stdio: ['ignore', 'pipe', 'pipe'] });
  const line = out.trim().split('\n').filter((l) => l.startsWith('{')).pop();
  return JSON.parse(line);
}

test('PAYOUT_GHOST_MINUTES 非法("abc" / "0" / "-3")→ 回落 5,自愈 SQL 正常执行', () => {
  for (const bad of ['abc', '0', '-3']) {
    const r = loadWith(bad);
    assert.equal(r.ghostMin, 5, `env=${bad} must fall back to 5, got ${r.ghostMin}`);
    assert.equal(r.ran, true, `env=${bad}: self-heal query must not fail (${r.err || ''})`);
  }
});

test('合法值照用;未设置默认 5', () => {
  assert.equal(loadWith('12').ghostMin, 12);
  assert.equal(loadWith(undefined).ghostMin, 5);
});
