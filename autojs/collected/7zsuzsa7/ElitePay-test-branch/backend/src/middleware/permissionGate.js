'use strict';

/**
 * 整站权限闸门(挂在 /api/admin 入口):按 permissions/routePermissions 的映射检查每个请求。
 *
 * 模式 PERMISSIONS_ENFORCE = off | observe(默认)| strict
 *   observe:按规则会被拒的调用只写审计表(gateway_admin_permission_audit),放行 —— 用来先把各角色缺的项补齐
 *   strict :写接口拒绝(403);读接口仍只观测,除非 PERMISSIONS_ENFORCE_READS=strict
 * 未映射的写接口:observe 记 unmapped 放行;strict 拒绝(新加接口必须先登记到映射表)。
 * super_admin 直通。各动钱路由上自己的 requirePermission 不受本开关影响(始终严格)。
 */
const db = require('../config/db');
const adminAuth = require('./adminAuth');
const { findRule } = require('../permissions/routePermissions');
const { permissionName } = require('../services/adminPermissions.service');

const MODE = () => String(process.env.PERMISSIONS_ENFORCE || 'observe').toLowerCase();
const READS_STRICT = () => String(process.env.PERMISSIONS_ENFORCE_READS || '').toLowerCase() === 'strict';

// 用户权限集(含是否超管),按请求缓存 5s,避免每个请求两次查库
const _cache = new Map();
async function userPerms(adminUserId) {
  const c = _cache.get(adminUserId);
  if (c && Date.now() - c.at < 5000) return c.v;
  const [rows] = await db.query(
    `SELECT r.code AS role_code, rp.permission_code
       FROM gateway_admin_user_roles ur
       JOIN gateway_admin_roles r ON r.id = ur.role_id AND r.status='active'
       LEFT JOIN gateway_admin_role_permissions rp ON rp.role_id = r.id
      WHERE ur.admin_user_id = ?`, [adminUserId]
  );
  const v = { super: rows.some((x) => x.role_code === 'super_admin'), codes: new Set(rows.map((x) => x.permission_code).filter(Boolean)) };
  _cache.set(adminUserId, { at: Date.now(), v });
  return v;
}

async function audit(req, { code, kind, allowed, mode }) {
  try {
    await db.query(
      `INSERT INTO gateway_admin_permission_audit (admin_user_id, username, method, path, code, kind, mode, allowed)
       VALUES (?,?,?,?,?,?,?,?)`,
      [req.admin?.id || null, req.admin?.username || null, req.method, String(req.originalUrl || '').split('?')[0].slice(0, 255),
       code, kind, mode, allowed ? 1 : 0]
    );
  } catch (e) { /* 审计表未就绪时不影响业务 */ }
}

module.exports = function permissionGate(req, res, next) {
  const mode = MODE();
  if (mode === 'off') return next();
  const rel = String(req.path || '');          // 相对 /api/admin
  const rule = findRule(req.method, rel);
  if (rule.kind === 'public') return next();

  adminAuth(req, res, async () => {
    try {
      const perms = await userPerms(req.admin?.id);
      if (perms.super) return next();
      const isWrite = rule.kind === 'write' || rule.kind === 'unmapped_write';
      const enforce = isWrite ? mode === 'strict' : (mode === 'strict' && READS_STRICT());
      let ok;
      if (rule.kind === 'unmapped_write' || rule.kind === 'unmapped_read') ok = false;   // 未登记:observe 放行(记录),strict 拒
      else ok = perms.codes.has(rule.code);
      if (ok) return next();
      await audit(req, { code: rule.code, kind: rule.kind, allowed: !enforce, mode });
      if (!enforce) return next();
      const what = rule.code ? `「${permissionName(rule.code)}」(${rule.code})` : '(接口未登记到权限映射)';
      return res.fail(`无此操作权限:${what}。请超级管理员在「权限管理」给你的角色勾选该项`, 403);
    } catch (e) {
      console.error('[permissionGate]', e.message);
      return mode === 'strict' ? res.fail('权限校验失败,已拒绝', 403) : next();
    }
  });
};
module.exports.userPerms = userPerms;
