const http = require('http');
const https = require('https');

function callInternal(path, body, method = 'POST') {
  const baseUrl = process.env.GPO_MANAGEMENT_INTERNAL_URL || '';
  const secret = process.env.GPO_MANAGEMENT_INTERNAL_SECRET || '';
  if (!baseUrl || !secret) throw new Error('GPO_MANAGEMENT_INTERNAL_URL or GPO_MANAGEMENT_INTERNAL_SECRET not configured');

  const url = new URL(path, baseUrl);
  const isGet = method === 'GET';
  const data = isGet ? null : JSON.stringify(body);

  return new Promise((resolve, reject) => {
    const lib = url.protocol === 'https:' ? https : http;
    const headers = { 'X-Internal-Secret': secret };
    if (!isGet) {
      headers['Content-Type'] = 'application/json';
      headers['Content-Length'] = Buffer.byteLength(data);
    }
    const req = lib.request(
      {
        hostname: url.hostname,
        port: url.port || (url.protocol === 'https:' ? 443 : 80),
        path: url.pathname + url.search,
        method,
        headers,
      },
      (res) => {
        let raw = '';
        res.on('data', (chunk) => { raw += chunk; });
        res.on('end', () => {
          try {
            const parsed = JSON.parse(raw);
            if (!parsed.ok) reject(new Error(parsed.message || 'GPO API error'));
            else resolve(parsed.data);
          } catch {
            reject(new Error('Invalid GPO Management API response'));
          }
        });
      }
    );
    req.on('error', reject);
    req.setTimeout(10000, () => req.destroy(new Error('GPO Management API timeout')));
    if (!isGet) req.write(data);
    req.end();
  });
}

async function pushMerchantTopup({ paygpo_topup_id, paygpo_topup_no, paygpo_merchant_id, merchant_name, amount, currency, preferred_banks, payment_method, usdt_amount, usdt_rate }) {
  return callInternal('/api/internal/paygpo/merchant-topup', {
    paygpo_topup_id,
    paygpo_topup_no,
    paygpo_merchant_id,
    merchant_name,
    amount,
    currency,
    preferred_banks: Array.isArray(preferred_banks) ? preferred_banks : [],
    payment_method: payment_method || 'PHP',
    usdt_amount: usdt_amount || null,
    usdt_rate: usdt_rate || null,
  });
}

async function getAvailableBanks() {
  return callInternal('/api/internal/paygpo/available-banks', null, 'GET');
}

async function getUsdtRate() {
  return callInternal('/api/internal/paygpo/usdt-rate', null, 'GET');
}

async function syncMerchantTopupStatus(payload) {
  return callInternal('/api/internal/paygpo/merchant-topup-status-sync', payload);
}

module.exports = { pushMerchantTopup, syncMerchantTopupStatus, getAvailableBanks, getUsdtRate };
