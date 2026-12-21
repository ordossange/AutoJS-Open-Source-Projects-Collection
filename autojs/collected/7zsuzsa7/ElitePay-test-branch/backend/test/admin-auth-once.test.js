'use strict';

/**
 * 回归测试 · P2-⑦ adminAuth 每个请求只跑一遍。
 *
 * permissionGate 挂在 /api/admin 入口并内部调用 adminAuth;各路由又 router.use(adminAuth)。
 * 修复前每个请求跑两遍 = 2 次 JWT 校验 + 2 次会话查询 + 2 次 last_seen_at 写入。
 * 断言方式:数同一请求里 `UPDATE gateway_admin_sessions SET last_seen_at` 的执行次数,必须恰好 1。
 * 需要本地数据库;临时用户 authtest_once / 会话行用完即删。
 * 对照组:删掉 adminAuth 顶部的 `if (req.admin) return next();` → 变红(2 次)。
 */

require('dotenv').config();
require('./helpers/testDb').claimSync(__filename);   // 每个测试文件一个独立库(见 helpers/testDb.js)
const test = require('node:test');
const assert = require('node:assert/strict');
const http = require('node:http');
const jwt = require('jsonwebtoken');

const DB_HOST = process.env.DB_HOST || '127.0.0.1';
if (!['localhost', '127.0.0.1', '::1'].includes(DB_HOST) && process.env.ALLOW_DESTRUCTIVE_DB_TEST !== '1') {
  throw new Error(`Refusing to run against non-local DB host ${DB_HOST}`);
}
process.env.PERMISSIONS_ENFORCE = 'observe';   // 闸门开着(默认模式),它内部会调 adminAuth

const pool = require('../src/config/db');
// 在 require app 之前包一层 pool.query:各模块拿的是同一个 pool 对象,调用时才取方法,所以这里能数到
let lastSeenWrites = 0;
const origQuery = pool.query.bind(pool);
pool.query = function (sql, ...rest) {
  if (/UPDATE gateway_admin_sessions SET last_seen_at/i.test(String(sql))) lastSeenWrites += 1;
  return origQuery(sql, ...rest);
};
const app = require('../src/app');

const SECRET = process.env.JWT_SECRET_ADMIN || process.env.JWT_SECRET;
let server, base, userId, sid, token;

test.before(async () => {
  await pool.execute(`DELETE FROM gateway_admin_users WHERE username = 'authtest_once'`);
  const [u] = await pool.execute(`INSERT INTO gateway_admin_users (username, display_name, password_hash, role, status) VALUES ('authtest_once', 'authtest', 'x', 'operator', 'active')`);
  userId = u.insertId;
  const [s] = await pool.execute(`INSERT INTO gateway_admin_sessions (admin_user_id, username, ip, user_agent, revoked, created_at, expires_at) VALUES (?, 'authtest_once', '127.0.0.1', 'test', 0, NOW(), DATE_ADD(NOW(), INTERVAL 1 HOUR))`, [userId]);
  sid = s.insertId;
  token = jwt.sign({ type: 'admin', id: userId, username: 'authtest_once', role: 'operator', sid }, SECRET, { expiresIn: '10m' });
  server = await new Promise((res) => { const srv = http.createServer(app).listen(0, '127.0.0.1', () => res(srv)); });
  base = `http://127.0.0.1:${server.address().port}`;
});
test.after(async () => {
  if (server) await new Promise((r) => server.close(() => r()));
  await pool.execute(`DELETE FROM gateway_admin_sessions WHERE id = ?`, [sid]);
  await pool.execute(`DELETE FROM gateway_admin_user_roles WHERE admin_user_id = ?`, [userId]);
  await pool.execute(`DELETE FROM gateway_admin_permission_audit WHERE username = 'authtest_once'`);
  await pool.execute(`DELETE FROM gateway_admin_users WHERE id = ?`, [userId]);
  await pool.end();
});

test('同一请求 adminAuth 只执行一次(last_seen_at 只写 1 次)', async () => {
  // /system/settings:经过 permissionGate(adminAuth 第 1 次)+ systemManagement 路由自己的 adminAuth(修复后短路)
  lastSeenWrites = 0;
  const r = await fetch(`${base}/api/admin/system/settings`, { headers: { authorization: `Bearer ${token}` } });
  await r.text();
  await new Promise((res) => setTimeout(res, 150));   // last_seen_at 是 fire-and-forget,等它落
  assert.equal(r.status, 200, `request must still succeed (got ${r.status})`);
  assert.equal(lastSeenWrites, 1, `adminAuth must run exactly once per request, saw ${lastSeenWrites} last_seen_at writes`);
});

test('没有 token 仍然 401(短路只对已认证的请求生效)', async () => {
  const r = await fetch(`${base}/api/admin/system/settings`);
  assert.equal(r.status, 401);
});
