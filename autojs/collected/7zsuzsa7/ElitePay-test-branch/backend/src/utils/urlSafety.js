'use strict';
const net = require('net');
const ipaddr = require('ipaddr.js');
function isPrivateHost(hostname) {
  const host = String(hostname || '').replace(/^\[|\]$/g, '').toLowerCase().replace(/\.$/, '');
  if (host === 'localhost' || host.endsWith('.localhost') || host.endsWith('.local')) return true;
  if (!net.isIP(host)) return false;
  try {
    let ip = ipaddr.parse(host);
    if (ip.kind() === 'ipv6' && ip.isIPv4MappedAddress()) ip = ip.toIPv4Address();
    return ip.range() !== 'unicast';
  } catch { return true; }
}
function validateNotifyUrl(value) {
  if (!value) return null;
  let u;
  try { u = new URL(value); } catch { return 'notify_url is not a valid URL'; }
  if (!['http:', 'https:'].includes(u.protocol)) return 'notify_url must use http or https';
  if (u.username || u.password) return 'notify_url cannot contain credentials';
  if (isPrivateHost(u.hostname)) return 'notify_url cannot point to internal or private addresses';
  return null;
}
module.exports = { validateNotifyUrl, isPrivateHost };
