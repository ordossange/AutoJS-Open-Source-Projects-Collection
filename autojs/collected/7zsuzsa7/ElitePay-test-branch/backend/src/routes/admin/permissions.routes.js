'use strict';

const router = require('express').Router();
const db = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');
const requirePermission = require('../../middleware/requirePermission');
const requireSuperAdmin = require('../../middleware/requireSuperAdmin');
const { ensureSeeded, getUserPermissions, superAdminHolders, SUPER_ADMIN_USERNAME, permissionTier } = require('../../services/adminPermissions.service');

router.use(adminAuth);
router.use(requirePermission('menu.system.permissions'));   // 能看权限管理菜单即可读;写接口另有 requireSuperAdmin

const ah = fn => (req, res, next) => Promise.resolve(fn(req, res, next)).catch(next);

function normalizeCode(input) {
  return String(input || '').trim().toLowerCase().replace(/[^a-z0-9_.-]/g, '_').slice(0, 80);
}

async function loadRolePermissions(roleIds) {
  if (!roleIds.length) return new Map();
  const [rows] = await db.query(
    `SELECT role_id, permission_code
       FROM gateway_admin_role_permissions
      WHERE role_id IN (${roleIds.map(() => '?').join(',')})`,
    roleIds
  );
  const map = new Map(roleIds.map(id => [Number(id), []]));
  for (const row of rows) {
    const list = map.get(Number(row.role_id)) || [];
    list.push(row.permission_code);
    map.set(Number(row.role_id), list);
  }
  return map;
}

router.get('/tree', ah(async (req, res) => {
  await ensureSeeded(db);
  const [rows] = await db.query(
    `SELECT code, name, type, parent_code, sort_order
       FROM gateway_admin_permissions
      ORDER BY type, sort_order, code`
  );
  // tier:动作项分「编辑」/「动钱」两档,权限管理页按 查看/编辑/动钱 三列勾选
  res.ok(rows.map((r) => (r.type === 'action' ? { ...r, tier: permissionTier(r.code) } : r)));
}));

router.get('/roles', ah(async (req, res) => {
  await ensureSeeded(db);
  const [roles] = await db.query(
    `SELECT id, code, name, description, status, is_system, created_at, updated_at
       FROM gateway_admin_roles
      ORDER BY is_system DESC, id ASC`
  );
  const perms = await loadRolePermissions(roles.map(r => r.id));
  res.ok(roles.map(r => ({ ...r, permissions: perms.get(Number(r.id)) || [] })));
}));

router.post('/roles', requireSuperAdmin, ah(async (req, res) => {
  const code = normalizeCode(req.body?.code);
  const name = String(req.body?.name || '').trim();
  if (!code || !name) return res.fail('code and name are required');

  const [result] = await db.query(
    `INSERT INTO gateway_admin_roles (code, name, description, status)
     VALUES (?, ?, ?, ?)`,
    [code, name, req.body?.description || null, req.body?.status === 'disabled' ? 'disabled' : 'active']
  );
  res.ok({ id: result.insertId });
}));

router.patch('/roles/:id', requireSuperAdmin, ah(async (req, res) => {
  const id = Number(req.params.id);
  const [[role]] = await db.query('SELECT id, is_system FROM gateway_admin_roles WHERE id=? LIMIT 1', [id]);
  if (!role) return res.fail('Role not found', 404);

  const name = String(req.body?.name || '').trim();
  if (!name) return res.fail('name is required');

  await db.query(
    `UPDATE gateway_admin_roles
        SET name=?, description=?, status=?
      WHERE id=?`,
    [name, req.body?.description || null, req.body?.status === 'disabled' ? 'disabled' : 'active', id]
  );
  res.ok({ id });
}));

router.put('/roles/:id/permissions', requireSuperAdmin, ah(async (req, res) => {
  const id = Number(req.params.id);
  const permissions = Array.isArray(req.body?.permissions) ? req.body.permissions.map(String) : [];

  const [[role]] = await db.query('SELECT id FROM gateway_admin_roles WHERE id=? LIMIT 1', [id]);
  if (!role) return res.fail('Role not found', 404);

  const [validRows] = await db.query(
    `SELECT code FROM gateway_admin_permissions
      WHERE code IN (${permissions.length ? permissions.map(() => '?').join(',') : "''"})`,
    permissions
  );
  const valid = validRows.map(r => r.code);

  const conn = await db.getConnection();
  try {
    await conn.beginTransaction();
    await conn.query('DELETE FROM gateway_admin_role_permissions WHERE role_id=?', [id]);
    for (const code of valid) {
      await conn.query(
        'INSERT INTO gateway_admin_role_permissions (role_id, permission_code) VALUES (?, ?)',
        [id, code]
      );
    }
    await conn.commit();
    res.ok({ id, permissions: valid });
  } catch (err) {
    try { await conn.rollback(); } catch (_) {}
    throw err;
  } finally {
    conn.release();
  }
}));

// 近 N 天"按规则会被拒"的调用汇总(observe 放行 / strict 拒绝都记):按用户 × 权限项聚合,给权限管理页补勾用
router.get('/audit', ah(async (req, res) => {
  const days = Math.min(30, Math.max(1, Number(req.query.days) || 7));
  await db.query('DELETE FROM gateway_admin_permission_audit WHERE created_at < NOW() - INTERVAL 30 DAY').catch(() => {});
  const [rows] = await db.query(
    `SELECT username, admin_user_id, code, kind, MAX(mode) AS mode, SUM(allowed=0) AS denied, COUNT(*) AS hits, MAX(created_at) AS last_at,
            SUBSTRING_INDEX(GROUP_CONCAT(DISTINCT CONCAT(method,' ',path) ORDER BY id DESC SEPARATOR '|'), '|', 3) AS sample_paths
       FROM gateway_admin_permission_audit
      WHERE created_at >= NOW() - INTERVAL ? DAY
      GROUP BY username, admin_user_id, code, kind
      ORDER BY hits DESC LIMIT 200`, [days]
  );
  res.ok({ days, mode: String(process.env.PERMISSIONS_ENFORCE || 'observe'), rows });
}));

router.get('/users', ah(async (req, res) => {
  await ensureSeeded(db);
  const [users] = await db.query(
    `SELECT id, gpo_user_id, username, display_name, role, status, last_login_at, created_at
       FROM gateway_admin_users
      ORDER BY id DESC`
  );
  const [links] = await db.query(
    `SELECT ur.admin_user_id, r.id, r.code, r.name
       FROM gateway_admin_user_roles ur
       JOIN gateway_admin_roles r ON r.id = ur.role_id
      ORDER BY r.id`
  );
  const roleMap = new Map();
  for (const link of links) {
    const arr = roleMap.get(Number(link.admin_user_id)) || [];
    arr.push({ id: link.id, code: link.code, name: link.name });
    roleMap.set(Number(link.admin_user_id), arr);
  }
  const rows = [];
  for (const user of users) {
    rows.push({
      ...user,
      roles: roleMap.get(Number(user.id)) || [],
      permissions: await getUserPermissions(db, user.id, user.role),
    });
  }
  res.ok(rows);
}));

router.put('/users/:id/roles', requireSuperAdmin, ah(async (req, res) => {
  const userId = Number(req.params.id);
  const roleIds = Array.isArray(req.body?.role_ids) ? req.body.role_ids.map(Number).filter(Boolean) : [];
  const [[user]] = await db.query('SELECT id, username FROM gateway_admin_users WHERE id=? LIMIT 1', [userId]);
  if (!user) return res.fail('User not found', 404);

  // super_admin 固定绑定 SUPER_ADMIN_USERNAME(默认 wayne):不能分给别人,也不能从他身上摘掉。
  const [[superRole]] = await db.query(`SELECT id FROM gateway_admin_roles WHERE code='super_admin' LIMIT 1`);
  const wantsSuper = !!superRole && roleIds.includes(Number(superRole.id));
  const isBound = String(user.username || '').toLowerCase() === SUPER_ADMIN_USERNAME;
  if (wantsSuper && !isBound) return res.fail(`super_admin 固定绑定 ${SUPER_ADMIN_USERNAME},不能分配给其他用户;请给该用户分配其他角色`, 403);
  if (isBound && superRole && !wantsSuper) return res.fail(`不能移除 ${SUPER_ADMIN_USERNAME} 的 super_admin(固定绑定)`, 400);

  const conn = await db.getConnection();
  try {
    await conn.beginTransaction();
    await conn.query('DELETE FROM gateway_admin_user_roles WHERE admin_user_id=?', [userId]);
    for (const roleId of roleIds) {
      await conn.query(
        `INSERT IGNORE INTO gateway_admin_user_roles (admin_user_id, role_id)
         SELECT ?, id FROM gateway_admin_roles WHERE id=?`,
        [userId, roleId]
      );
    }
    await conn.commit();
    res.ok({ user_id: userId, role_ids: roleIds });
  } catch (err) {
    try { await conn.rollback(); } catch (_) {}
    throw err;
  } finally {
    conn.release();
  }
}));

module.exports = router;
