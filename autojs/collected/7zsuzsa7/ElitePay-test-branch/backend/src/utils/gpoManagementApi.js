/**
 * Internal HTTP client for GPO Management.
 * Used exclusively by the /by-device-code endpoint to fetch agent credentials.
 * MPIN is never logged and never returned to the frontend.
 */
const https = require('https');
const http = require('http');

function callInternal(path) {
  const base = (process.env.GPO_MANAGEMENT_INTERNAL_URL || '').replace(/\/$/, '');
  const secret = process.env.GPO_MANAGEMENT_INTERNAL_SECRET || '';
  if (!base || !secret) return Promise.resolve(null);

  return new Promise((resolve) => {
    let url;
    try { url = new URL(base + path); } catch { return resolve(null); }

    const mod = url.protocol === 'https:' ? https : http;
    const options = {
      hostname: url.hostname,
      port: url.port || (url.protocol === 'https:' ? 443 : 80),
      path: url.pathname + url.search,
      method: 'GET',
      headers: { 'X-Internal-Secret': secret, 'Accept': 'application/json' },
    };

    const req = mod.request(options, (res) => {
      let body = '';
      res.on('data', (chunk) => { body += chunk; });
      res.on('end', () => {
        try {
          const parsed = JSON.parse(body);
          resolve(parsed.ok ? parsed.data : null);
        } catch {
          resolve(null);
        }
      });
    });

    req.setTimeout(5000, () => { req.destroy(); resolve(null); });
    req.on('error', () => resolve(null));
    req.end();
  });
}

/**
 * Fetch login_mobile_no, mpin, region, status for a GPO code from GPO Management.
 * Returns { login_mobile_no, mpin, region, status } or null on failure.
 * Never log the returned mpin.
 */
async function getGpoCredentials(gpoCode) {
  if (!gpoCode) return null;
  return callInternal(`/api/internal/gpo-credentials?gpo_code=${encodeURIComponent(gpoCode)}`);
}

/**
 * Fetch all enabled region options from GPO Management.
 * Returns [{ value, label, sort_order }, ...] or [] on failure.
 */
async function getRegions() {
  const data = await callInternal('/api/internal/gpo-regions');
  if (!Array.isArray(data)) return [];
  return data.map(r => ({
    ...r,
    value: r.label || r.value,
  }));
}

/**
 * Fetch active GPO account count per region from GPO Management.
 * Returns [{ region, gpo_account_count }, ...] or [] on failure.
 */
async function getRegionStats() {
  const data = await callInternal('/api/internal/gpo-region-stats');
  return Array.isArray(data) ? data : [];
}

module.exports = { getGpoCredentials, getRegions, getRegionStats };
