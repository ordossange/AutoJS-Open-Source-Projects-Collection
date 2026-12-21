/**
 * SSO verify client for GPO Management internal API.
 * Calls POST /api/internal/paygpo/sso/verify with the SSO token.
 * Never log the token.
 */
const https = require('https');
const http = require('http');

async function verifySsoToken(ssoToken) {
  const base = (process.env.GPO_MANAGEMENT_INTERNAL_URL || '').replace(/\/$/, '');
  const secret = process.env.GPO_MANAGEMENT_INTERNAL_SECRET || '';

  if (!base || !secret) throw new Error('SSO verification unavailable');

  let url;
  try {
    url = new URL(base + '/api/internal/paygpo/sso/verify');
  } catch {
    throw new Error('SSO verification unavailable');
  }

  const body = JSON.stringify({ token: ssoToken });
  const mod = url.protocol === 'https:' ? https : http;

  return new Promise((resolve, reject) => {
    const options = {
      hostname: url.hostname,
      port: url.port || (url.protocol === 'https:' ? 443 : 80),
      path: url.pathname,
      method: 'POST',
      headers: {
        'X-Internal-Secret': secret,
        'Content-Type': 'application/json',
        'Content-Length': Buffer.byteLength(body),
        'Accept': 'application/json',
      },
    };

    const req = mod.request(options, (res) => {
      let raw = '';
      res.on('data', (chunk) => { raw += chunk; });
      res.on('end', () => {
        let parsed;
        try { parsed = JSON.parse(raw); } catch {
          return reject(new Error('SSO verification unavailable'));
        }
        if (!parsed.ok) return reject(new Error(parsed.message || 'SSO verification failed'));
        resolve(parsed.data);
      });
    });

    req.setTimeout(8000, () => {
      req.destroy();
      reject(new Error('SSO verification unavailable'));
    });
    req.on('error', () => reject(new Error('SSO verification unavailable')));
    req.write(body);
    req.end();
  });
}

module.exports = { verifySsoToken };
