const https = require('https');
const db    = require('../config/db');

let _token = null;

async function getToken() {
  if (_token) return _token;
  const [[row]] = await db.query(
    `SELECT setting_value FROM system_settings WHERE setting_key='TELEGRAM_BOT_TOKEN' LIMIT 1`
  );
  _token = row?.setting_value || null;
  return _token;
}

// Invalidate cached token so next call re-reads DB (called after admin updates token)
function clearTokenCache() { _token = null; }

async function callApi(method, body) {
  const token = await getToken();
  if (!token) throw new Error('TELEGRAM_BOT_TOKEN not configured');
  return new Promise((resolve, reject) => {
    const payload = JSON.stringify(body);
    const req = https.request({
      hostname: 'api.telegram.org',
      path: `/bot${token}/${method}`,
      method: 'POST',
      headers: { 'Content-Type': 'application/json', 'Content-Length': Buffer.byteLength(payload) },
      timeout: 10000,
    }, (res) => {
      let data = '';
      res.on('data', d => { data += d; });
      res.on('end', () => {
        try { resolve(JSON.parse(data)); }
        catch { resolve({ ok: false, raw: data }); }
      });
    });
    req.on('error', reject);
    req.on('timeout', () => { req.destroy(); reject(new Error('Telegram API timeout')); });
    req.write(payload);
    req.end();
  });
}

async function sendMessage(chatId, text, extra = {}) {
  return callApi('sendMessage', { chat_id: chatId, text, parse_mode: 'HTML', ...extra });
}

async function getMe() {
  return callApi('getMe', {});
}

async function setWebhook(url, secret) {
  return callApi('setWebhook', { url, secret_token: secret });
}

async function deleteWebhook() {
  return callApi('deleteWebhook', {});
}

async function getWebhookInfo() {
  return callApi('getWebhookInfo', {});
}

module.exports = { sendMessage, getMe, setWebhook, deleteWebhook, getWebhookInfo, clearTokenCache };
