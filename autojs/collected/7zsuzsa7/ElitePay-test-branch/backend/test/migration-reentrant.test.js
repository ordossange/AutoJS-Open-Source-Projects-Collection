'use strict';

/**
 * 回归测试 · T5-b 熔断迁移必须可重入。
 *
 * DDL 在 MySQL/MariaDB 里不回滚:一个文件跑到第 3 条挂掉时,前两列已经加上了,
 * 而运行器只在**整个文件**成功后才写 schema_migrations —— 下次再跑就从第 1 条开始。
 * 带 IF NOT EXISTS 时这没问题;不带的话,手工用 mysql 客户端重跑会卡在 Duplicate column。
 *
 *   1) 半途中断(只跑前两条)后重跑整个文件 → 必须成功
 *   2) 完整跑两遍 → 第二遍必须成功
 *   3) 迁移最终产出的列和索引都在
 *
 * 全程在一个临时库里进行(只复制 gpo_protocol_accounts 的表结构),不碰任何真实数据。
 * 对照组:去掉四条 IF NOT EXISTS → 用例 1、2 变红(Duplicate column name)。
 */

require('dotenv').config();
require('./helpers/testDb').claimSync(__filename);   // 每个测试文件一个独立库(见 helpers/testDb.js)
const test = require('node:test');
const assert = require('node:assert/strict');
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const mysql = require('mysql2/promise');

const DB_HOST = process.env.DB_HOST || '127.0.0.1';
if (!['localhost', '127.0.0.1', '::1'].includes(DB_HOST) && process.env.ALLOW_DESTRUCTIVE_DB_TEST !== '1') {
  throw new Error(`Refusing to run against non-local DB host ${DB_HOST}`);
}

const MIGRATION = path.join(__dirname, '..', 'src', 'migrations', '20260905e_gpo_account_breaker.sql');
const TMP_DB = 'gpo_migtest_' + crypto.randomBytes(4).toString('hex');
const SRC_DB = process.env.DB_NAME;
let conn;

// 直接用运行器自己的切分器:它是引号感知的(这个文件的 COMMENT 里就带着分号,
// 用朴素的 split(';') 会把一条 ALTER 切成两半)
const { splitStatements } = require('../src/services/migrationRunner.service');
const statements = () => splitStatements(fs.readFileSync(MIGRATION, 'utf8'));

test.before(async () => {
  const root = await mysql.createConnection({ host: DB_HOST, port: Number(process.env.DB_PORT || 3306), user: process.env.DB_USER, password: process.env.DB_PASSWORD });
  await root.query(`CREATE DATABASE \`${TMP_DB}\` CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci`);
  await root.end();
  conn = await mysql.createConnection({ host: DB_HOST, port: Number(process.env.DB_PORT || 3306), user: process.env.DB_USER, password: process.env.DB_PASSWORD, database: TMP_DB });
  // 只复制表结构;再把这个迁移要加的列/索引去掉,回到"迁移之前"的状态
  await conn.query(`CREATE TABLE gpo_protocol_accounts LIKE \`${SRC_DB}\`.gpo_protocol_accounts`);
  for (const drop of ['DROP INDEX idx_breaker_open_until', 'DROP COLUMN breaker_failures', 'DROP COLUMN breaker_open_until', 'DROP COLUMN breaker_reason']) {
    await conn.query(`ALTER TABLE gpo_protocol_accounts ${drop}`).catch(() => {});
  }
});
test.after(async () => {
  if (conn) { await conn.query(`DROP DATABASE IF EXISTS \`${TMP_DB}\``); await conn.end(); }
});

async function runAll() { for (const s of statements()) await conn.query(s); }

test('半途中断后重跑整个文件必须成功', async () => {
  const stmts = statements();
  assert.equal(stmts.length, 4, 'this migration is expected to have 4 statements');
  await conn.query(stmts[0]);
  await conn.query(stmts[1]);            // ← 模拟跑到第 3 条时进程被打断
  await runAll();                        // 重跑:前两条已经存在
});

test('完整跑两遍,第二遍也必须成功', async () => {
  await runAll();
  await runAll();
});

test('迁移产出的列与索引确实都在', async () => {
  const [cols] = await conn.query(
    `SELECT column_name FROM information_schema.columns WHERE table_schema=? AND table_name='gpo_protocol_accounts' AND column_name LIKE 'breaker%'`, [TMP_DB]);
  assert.deepEqual(cols.map((c) => c.COLUMN_NAME || c.column_name).sort(), ['breaker_failures', 'breaker_open_until', 'breaker_reason']);
  const [idx] = await conn.query(
    `SELECT index_name FROM information_schema.statistics WHERE table_schema=? AND table_name='gpo_protocol_accounts' AND index_name='idx_breaker_open_until'`, [TMP_DB]);
  assert.equal(idx.length, 1);
});
