'use strict';

/**
 * 管理后台接口只在指定 Host 上提供(哈希子域名,不对外暴露)。
 *
 * ADMIN_HOSTS=<host>[,<host>...]  允许访问 /api/admin/* 的 Host(小写,不含端口)。逗号分隔可在换域名时并行一段时间。
 * 未配置 → 不限制(本地开发 / 旧部署行为不变)。
 * 命中拒绝时返回和"路由不存在"一样的 404 JSON,不透露后台的存在。
 *
 * Host 取值:默认只看 Host 头(nginx 用 proxy_set_header Host $host 原样转发,客户端改不了)。
 * X-Forwarded-Host 是客户端可伪造的:只要 nginx 没有显式覆盖,攻击者在 api 域名上带一个
 * X-Forwarded-Host: <哈希子域名> 就能绕过——所以默认忽略,只有 ADMIN_TRUST_XFH=1(确认 nginx 会覆盖该头)才采信。
 * nginx 侧也应只在该子域名的 server 块里反代 /api/admin,这里是第二道。
 */
const ALLOWED = String(process.env.ADMIN_HOSTS || '')
  .split(',').map((h) => h.trim().toLowerCase()).filter(Boolean);
const TRUST_XFH = String(process.env.ADMIN_TRUST_XFH || '') === '1';

function requestHost(req) {
  const raw = (TRUST_XFH && req.get('x-forwarded-host')) || req.get('host') || '';
  return raw.split(',')[0].trim().toLowerCase().replace(/:\d+$/, '');
}

module.exports = function adminHostGuard(req, res, next) {
  if (!ALLOWED.length) return next();
  const host = requestHost(req);
  if (ALLOWED.includes(host)) return next();
  return res.status(404).json({ ok: false, message: `Cannot ${req.method} ${req.originalUrl.split('?')[0]}` });
};
module.exports.allowedHosts = () => ALLOWED.slice();
module.exports.requestHost = requestHost;
