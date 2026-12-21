'use strict';

/**
 * 回归测试 · P1-⑤ 权限映射:/system/dashboard 不能被 '/system' 前缀吃掉。
 *
 *   1) findRule:GET /system/dashboard → menu.dashboard;region-overview / scheduler-status 也各归各的菜单
 *   2) 集成:只有 menu.dashboard 的非超管,在 PERMISSIONS_ENFORCE=strict + PERMISSIONS_ENFORCE_READS=strict 下
 *      GET /api/admin/system/dashboard 必须 200;同一用户 GET /api/admin/system/settings 必须 403(证明 strict 真的在拦)
 *   3) 清单:枚举 /api/admin 下所有已注册路由,每一条都必须有映射(unmapped_* = 0)——
 *      这就是任务书里"把审计表当检查清单"的自动化版本,以后新加接口没登记会直接红
 *
 * 需要本地数据库;临时用户/角色以 permtest_ 开头,结束后删除。
 * 对照组:把 READ_PREFIX 里 ['/system/dashboard','menu.dashboard'] 删掉 → 用例 1、2 变红。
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
process.env.PERMISSIONS_ENFORCE = 'strict';
process.env.PERMISSIONS_ENFORCE_READS = 'strict';

const pool = require('../src/config/db');
const { findRule } = require('../src/permissions/routePermissions');
const app = require('../src/app');

const SECRET = process.env.JWT_SECRET_ADMIN || process.env.JWT_SECRET;
let server, base, userId, roleId, token;

test.before(async () => {
  await pool.execute(`DELETE FROM gateway_admin_users WHERE username LIKE 'permtest_%'`);
  await pool.execute(`DELETE FROM gateway_admin_roles WHERE code LIKE 'permtest_%'`);
  const [u] = await pool.execute(
    `INSERT INTO gateway_admin_users (username, display_name, password_hash, role, status) VALUES ('permtest_dash', 'permtest', 'x', 'operator', 'active')`);
  userId = u.insertId;
  const [r] = await pool.execute(`INSERT INTO gateway_admin_roles (code, name, status, is_system) VALUES ('permtest_role', 'permtest', 'active', 0)`);
  roleId = r.insertId;
  await pool.execute(`INSERT INTO gateway_admin_role_permissions (role_id, permission_code) VALUES (?, 'menu.dashboard')`, [roleId]);
  await pool.execute(`INSERT INTO gateway_admin_user_roles (admin_user_id, role_id) VALUES (?, ?)`, [userId, roleId]);
  token = jwt.sign({ type: 'admin', id: userId, username: 'permtest_dash', role: 'operator' }, SECRET, { expiresIn: '10m' });
  server = await new Promise((res) => { const s = http.createServer(app).listen(0, '127.0.0.1', () => res(s)); });
  base = `http://127.0.0.1:${server.address().port}`;
});
test.after(async () => {
  if (server) await new Promise((r) => server.close(() => r()));
  await pool.execute(`DELETE FROM gateway_admin_user_roles WHERE admin_user_id = ?`, [userId]);
  await pool.execute(`DELETE FROM gateway_admin_role_permissions WHERE role_id = ?`, [roleId]);
  await pool.execute(`DELETE FROM gateway_admin_roles WHERE id = ?`, [roleId]);
  await pool.execute(`DELETE FROM gateway_admin_users WHERE id = ?`, [userId]);
  await pool.execute(`DELETE FROM gateway_admin_permission_audit WHERE username = 'permtest_dash'`);
  await pool.end();
});

test('findRule:/system/dashboard → menu.dashboard,不被 /system 前缀吃掉', () => {
  assert.equal(findRule('GET', '/system/dashboard').code, 'menu.dashboard');
  assert.equal(findRule('GET', '/system/region-overview').code, 'menu.system.regions');
  assert.equal(findRule('GET', '/system/scheduler-status').code, 'menu.system.schedulers');
  assert.equal(findRule('GET', '/system/settings').code, 'menu.system.settings', 'other /system reads keep the settings menu');
});

test('strict 读模式下,只有 menu.dashboard 的账号能打开首页;打不开系统参数', async () => {
  const get = (p) => fetch(`${base}/api/admin${p}`, { headers: { authorization: `Bearer ${token}` } });
  const dash = await get('/system/dashboard');
  assert.equal(dash.status, 200, `dashboard should be readable with menu.dashboard only, got ${dash.status}: ${(await dash.text()).slice(0, 200)}`);
  const settings = await get('/system/settings');
  assert.equal(settings.status, 403, 'strict reads must really block a menu the user lacks');
});

test('清单:/api/admin 下每条已注册路由都有权限映射(unmapped = 0)', () => {
  const routes = [];
  const mountOf = (layer) => {
    // express 4:挂载层的 regexp 形如 /^\/api\/admin\/system\/?(?=\/|$)/i
    const src = layer.regexp?.source || '';
    return src.replace(/^\^/, '').replace(/\\\/\?\(\?=\\\/\|\$\)$/, '').replace(/\\\//g, '/');
  };
  const walk = (stack, prefix) => {
    for (const layer of stack) {
      if (layer.route) {
        for (const m of Object.keys(layer.route.methods)) routes.push({ method: m.toUpperCase(), path: prefix + layer.route.path });
      } else if (layer.name === 'router' && layer.handle?.stack) walk(layer.handle.stack, prefix + mountOf(layer));
    }
  };
  walk(app._router.stack, '');
  const admin = routes.filter((r) => r.path.startsWith('/api/admin/'));
  assert.ok(admin.length > 200, `expected to enumerate the admin routes, got ${admin.length}`);
  const unmapped = [];
  for (const r of admin) {
    const sample = r.path.slice('/api/admin'.length).replace(/:[A-Za-z_]+\??/g, '123').replace(/\*/g, 'x');
    const rule = findRule(r.method, sample);
    if (rule.kind.startsWith('unmapped')) unmapped.push(`${r.method} ${r.path}`);
  }
  assert.deepEqual(unmapped, [], `unmapped admin routes must be registered in routePermissions:\n${unmapped.join('\n')}`);
});
