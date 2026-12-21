// 前端权限判断(与 AdminLayout 侧栏同一口径):读登录时存下的 gw_admin_user.permissions。
// 只用于"显示/禁用按钮",真正的拦截在后端 requirePermission 中间件。
export function currentUser() {
  try { return JSON.parse(localStorage.getItem('gw_admin_user') || 'null'); } catch { return null; }
}
export function can(code) {
  const u = currentUser();
  if (!u) return false;
  if (u.role === 'admin') return true;
  if (u.permissions === undefined) return true;
  return (u.permissions || []).includes(code);
}
export function canAny(codes) { return codes.some(can); }
