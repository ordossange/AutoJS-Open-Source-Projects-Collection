'use strict';

/**
 * 每个测试文件一个独立数据库。
 *
 * 根因(2026-09-06 查清):这批测试全都连同一个库,而被测代码里有好几处是**全局查询**——
 *   · routingEngine 判断"还有没有可用账号"的 usable 计数没有地域/归属过滤
 *   · assignRegion 在所有地域里挑负载最低的
 *   · releaseHeldTasks / releaseExpired 这类清扫器按条件扫全表
 * 于是 A 文件造的临时账号会被 B 文件的断言数进去。**跟 process.env 和端口无关**:
 * node --test 每个文件是独立进程,env 本来就不共享;真正共享的是那一个数据库。
 * 串行只是让它们不同时发生,库还是同一个 —— 那是止血不是治好。
 *
 * 用法:在 require 任何 src/ 代码**之前**加一行
 *     require('./helpers/testDb').claimSync(__filename);
 * 它同步地把库建好(子进程灌 sql/ci-baseline-schema.sql,和 CI 建库用的是同一份),
 * 并改掉 process.env.DB_NAME —— src/config/db 在 require 时读它,连接是惰性的,所以来得及。
 * 子进程(测试里 spawn 的 server.js)继承 env,自然也连到同一个隔离库。
 *
 * 库名是 gpotest_<文件名>,每次跑都 DROP + CREATE + 跑增量迁移,所以不需要 after 钩子。
 *   npm run test:db:clean   清掉本机残留的 gpotest_*
 *   TEST_DB_REUSE=1         本地反复跑时复用已建好的库(省 2~3 秒/文件;CI 不要设)
 *   TEST_DB_ISOLATION=off   退回共用库的老行为(用来复现干扰)
 */

const fs = require('fs');
const path = require('path');
const { execFileSync } = require('child_process');
require('dotenv').config();

const OFF = String(process.env.TEST_DB_ISOLATION || '').toLowerCase() === 'off';
const BASELINE = path.join(__dirname, '..', '..', 'sql', 'ci-baseline-schema.sql');

function dbNameFor(filename) {
  const base = path.basename(String(filename || 'unknown')).replace(/\.test\.js$/, '').replace(/[^a-z0-9]+/gi, '_').toLowerCase();
  return `gpotest_${base}`.slice(0, 60);
}

function assertLocal() {
  const host = process.env.DB_HOST || '127.0.0.1';
  if (!['localhost', '127.0.0.1', '::1'].includes(host) && process.env.ALLOW_DESTRUCTIVE_DB_TEST !== '1') {
    throw new Error(`Refusing to create test databases on a non-local host: ${host}`);
  }
}

function claimSync(filename) {
  if (OFF) return process.env.DB_NAME;
  assertLocal();
  const name = dbNameFor(filename);
  // 建库要跑 SQL,是异步的;而 claim 必须在 require 之前同步完成 —— 所以丢给一个子进程做。
  execFileSync(process.execPath, [__filename, '--create', name], { stdio: ['ignore', 'ignore', 'inherit'] });
  process.env.DB_NAME = name;
  return name;
}

// 子进程入口:node testDb.js --create <dbName>
if (require.main === module && process.argv[2] === '--create') {
  const name = process.argv[3];
  const mysql = require('mysql2/promise');
  (async () => {
    assertLocal();
    const conn = await mysql.createConnection({
      host: process.env.DB_HOST || '127.0.0.1', port: Number(process.env.DB_PORT || 3306),
      user: process.env.DB_USER, password: process.env.DB_PASSWORD, multipleStatements: true,
    });
    // 默认每次重建,保证确定性(CI 必须如此)。本地反复跑时可以 TEST_DB_REUSE=1:
    // 库在、表数对得上就直接复用,建库那 2~3 秒省下来。
    if (process.env.TEST_DB_REUSE === '1') {
      const [[exists]] = await conn.query(
        'SELECT COUNT(*) AS n FROM information_schema.tables WHERE table_schema = ?', [name]);
      if (Number(exists.n) > 50) {
        await conn.end();
        return;
      }
    }
    await conn.query(`DROP DATABASE IF EXISTS \`${name}\``);
    await conn.query(`CREATE DATABASE \`${name}\` CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci`);
    await conn.query(`USE \`${name}\``);
    await conn.query(fs.readFileSync(BASELINE, 'utf8'));
    await conn.end();
    // 基线只到 main 当时那一版,本次 PR 新增的迁移还得跑一遍 ——
    // 否则新迁移加的列在测试库里不存在,而这恰恰是最需要被测到的部分。
    process.env.DB_NAME = name;
    const pool = require('../../src/config/db');
    await require('../../src/services/migrationRunner.service').runMigrations(pool);
    await pool.end();
  })().catch((e) => { console.error(`[testDb] cannot create ${name}: ${e.message}`); process.exit(1); });
}

module.exports = { claimSync, dbNameFor, isolated: () => !OFF };
