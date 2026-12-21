'use strict';

/**
 * requirePermission('action.xxx') — 动作权限校验,叠在 adminAuth + requireAdminRole 之后作为第二道闸。
 *
 * 严格按角色授权表判断(gateway_admin_user_roles → gateway_admin_role_permissions):
 *   · 用户挂了 super_admin 角色 → 直通
 *   · 否则必须有某个启用中的角色显式带有该 code
 * 故意不走 getUserPermissions 里"legacy role='admin' 拥有全部权限"的捷径——那条捷径会让这道闸在
 * requireAdminRole 之后形同虚设。新加的 action.* 只默认给 super_admin(ensureSeeded),其他角色由管理员勾选。
 * 查询失败时拒绝(fail closed),不会退化成"谁都能调"。
 */
const db = require('../config/db');
const { permissionName } = require('../services/adminPermissions.service');

async function userHasPermission(adminUserId, code) {
  if (!adminUserId) return false;
  const [[row]] = await db.query(
    `SELECT
       SUM(r.code='super_admin') AS is_super,
       SUM(rp.permission_code = ?) AS has_code
     FROM gateway_admin_user_roles ur
     JOIN gateway_admin_roles r ON r.id = ur.role_id AND r.status='active'
     LEFT JOIN gateway_admin_role_permissions rp ON rp.role_id = r.id AND rp.permission_code = ?
    WHERE ur.admin_user_id = ?`,
    [code, code, adminUserId]
  );
  return !!row && (Number(row.is_super) > 0 || Number(row.has_code) > 0);
}

module.exports = function requirePermission(code) {
  return async function (req, res, next) {
    try {
      if (!(await userHasPermission(req.admin?.id, code))) {
        return res.fail(`无此操作权限:「${permissionName(code)}」(${code})。请超级管理员在「权限管理」给你的角色勾选该项`, 403);
      }
      next();
    } catch (e) {
      console.error('[requirePermission]', code, e.message);
      return res.fail('权限校验失败,已拒绝', 403);
    }
  };
};
module.exports.userHasPermission = userHasPermission;
