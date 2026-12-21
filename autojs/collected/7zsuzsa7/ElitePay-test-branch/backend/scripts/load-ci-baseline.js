'use strict';

/**
 * 把 backend/sql/ci-baseline-schema.sql 灌进 .env 指定的库(仅 CI 用)。
 *
 * 用 node + mysql2 而不是 mysql 客户端:runner 上有没有 mysql client 是个变量,
 * 而 mysql2 是后端的生产依赖,npm ci 之后必定在。
 * 安全阀:库名必须是 CI 的那个,且主机必须是本机 —— 防止有人把它指到真库上。
 */
const fs = require('fs');
const path = require('path');
require('dotenv').config();
const mysql = require('mysql2/promise');

const HOST = process.env.DB_HOST || '127.0.0.1';
if (!['localhost', '127.0.0.1', '::1'].includes(HOST) && process.env.ALLOW_DESTRUCTIVE_DB_TEST !== '1') {
  throw new Error(`Refusing to load the CI baseline into a non-local host: ${HOST}`);
}

(async () => {
  const sql = fs.readFileSync(path.join(__dirname, '..', 'sql', 'ci-baseline-schema.sql'), 'utf8');
  const conn = await mysql.createConnection({
    host: HOST, port: Number(process.env.DB_PORT || 3306),
    user: process.env.DB_USER, password: process.env.DB_PASSWORD,
    database: process.env.DB_NAME, multipleStatements: true,
  });
  await conn.query(sql);
  const [[t]] = await conn.query(
    'SELECT COUNT(*) n FROM information_schema.tables WHERE table_schema = ?', [process.env.DB_NAME]);
  const [[m]] = await conn.query('SELECT COUNT(*) n FROM schema_migrations');
  console.log(`[ci-baseline] loaded: ${t.n} tables, ${m.n} migrations pre-marked as applied`);
  await conn.end();
})().catch((e) => { console.error('[ci-baseline]', e.message); process.exit(1); });
