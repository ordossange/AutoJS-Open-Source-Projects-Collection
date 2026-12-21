'use strict';
// 清掉本机残留的 gpotest_* 测试库(每个测试文件一个,跑完不自动删,下次跑会 DROP+CREATE)。
require('dotenv').config();
const mysql = require('mysql2/promise');
const host = process.env.DB_HOST || '127.0.0.1';
if (!['localhost', '127.0.0.1', '::1'].includes(host) && process.env.ALLOW_DESTRUCTIVE_DB_TEST !== '1') {
  throw new Error(`Refusing to drop databases on a non-local host: ${host}`);
}
(async () => {
  const conn = await mysql.createConnection({ host, port: Number(process.env.DB_PORT || 3306), user: process.env.DB_USER, password: process.env.DB_PASSWORD });
  const [rows] = await conn.query(`SHOW DATABASES LIKE 'gpotest\\_%'`);
  for (const r of rows) {
    const name = Object.values(r)[0];
    await conn.query(`DROP DATABASE \`${name}\``);
    console.log(`[testDb] dropped ${name}`);
  }
  if (!rows.length) console.log('[testDb] nothing to drop');
  await conn.end();
})().catch((e) => { console.error('[testDb]', e.message); process.exit(1); });
