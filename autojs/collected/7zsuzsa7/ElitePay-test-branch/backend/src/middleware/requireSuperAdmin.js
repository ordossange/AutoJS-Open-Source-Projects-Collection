'use strict';

/**
 * 只允许持有 super_admin 角色的用户(全系统唯一,固定绑定 SUPER_ADMIN_USERNAME)。
 * 用在改权限/改角色的接口上:否则任何账号类型为 admin 的受限用户(如财务)都能给自己的角色勾上出款权限。
 * 叠在 adminAuth + requireAdminRole 之后;查询出错即拒绝。
 */
const db = require('../config/db');

module.exports = async function requireSuperAdmin(req, res, next) {
  try {
    const [[row]] = await db.query(
      `SELECT COUNT(*) n FROM gateway_admin_user_roles ur
         JOIN gateway_admin_roles r ON r.id = ur.role_id AND r.code='super_admin' AND r.status='active'
        WHERE ur.admin_user_id = ?`,
      [req.admin?.id]
    );
    if (!row || Number(row.n) === 0) return res.fail('只有超级管理员才能修改角色与授权', 403);
    next();
  } catch (e) {
    console.error('[requireSuperAdmin]', e.message);
    return res.fail('权限校验失败,已拒绝', 403);
  }
};
