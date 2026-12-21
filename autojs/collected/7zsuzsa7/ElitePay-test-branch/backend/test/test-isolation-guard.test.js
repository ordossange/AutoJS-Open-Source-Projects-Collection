'use strict';

/**
 * 元测试:每个碰数据库的测试文件都必须自己声明隔离库。
 *
 * 隔离是逐文件 opt-in 的(一行 claimSync)。少写一行不会报错,只会在并行跑的时候
 * 变成偶发红/偶发绿 —— 而"靠人记得加"正是 T18 修掉的那类问题,不该在修完之后又引入一个新的。
 *
 * 白名单里只放**完全不碰库**的文件(纯静态文本检查)。往里加东西之前先确认:
 * 这个文件真的一次 query 都不会发吗?
 */

const test = require('node:test');
const assert = require('node:assert/strict');
const fs = require('node:fs');
const path = require('node:path');

const DIR = __dirname;
// 不碰库的文件:只读 workflow / 脚本文本做断言
const ALLOWED_WITHOUT_ISOLATION = new Set([
  'deploy-workflow-wiring.test.js',
  'test-isolation-guard.test.js',
]);

test('每个碰库的测试文件都要 claimSync 自己的库', () => {
  const missing = [];
  for (const f of fs.readdirSync(DIR).filter((f) => f.endsWith('.test.js')).sort()) {
    if (ALLOWED_WITHOUT_ISOLATION.has(f)) continue;
    const src = fs.readFileSync(path.join(DIR, f), 'utf8');
    if (!src.includes("require('./helpers/testDb').claimSync(__filename)")) missing.push(f);
  }
  assert.deepEqual(missing, [],
    `these test files touch the database but never claim an isolated one:\n${missing.join('\n')}\n` +
    'add:  require(\'./helpers/testDb\').claimSync(__filename);   right after require(\'dotenv\').config();');
});

test('白名单里的文件确实不碰库(不然就是把问题藏进白名单)', () => {
  for (const f of ALLOWED_WITHOUT_ISOLATION) {
    if (f === path.basename(__filename)) continue;   // 本文件的断言文案里就带着这些字样,跳过自己
    const p = path.join(DIR, f);
    if (!fs.existsSync(p)) continue;
    const src = fs.readFileSync(p, 'utf8');
    for (const needle of ["require('../src/config/db')", 'mysql2']) {
      assert.ok(!src.includes(needle),
        `${f} is whitelisted as "no database", but it references ${needle} — remove it from the whitelist`);
    }
  }
});
