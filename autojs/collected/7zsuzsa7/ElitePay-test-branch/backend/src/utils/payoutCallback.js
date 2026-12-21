'use strict';

const http = require('http');
const https = require('https');
const pool = require('../config/db');
const { makeSign } = require('./hmac');
const { validateNotifyUrl } = require('./urlSafety');
const telegramNotify = require('../services/telegramNotify.service');

const TIMEOUT_MS = 12_000;
const MAX_ATTEMPTS = 5;
// Retry worker: SELECT id,... FROM gateway_payout_tasks WHERE callback_status='pending' AND callback_attempts < MAX_ATTEMPTS AND finished_at < DATE_SUB(NOW(), INTERVAL 1 MINUTE)

/**
 * Fire an HTTP POST to notify_url with the payout result payload.
 * Payload is HMAC-signed using the merchant's api_secret.
 * Returns { status, body } — never throws.
 */
async function fireNotify(notifyUrl, payload, apiSecret) {
  const ssrfErr = validateNotifyUrl(notifyUrl);
  if (ssrfErr) {
    console.warn('[payoutCallback] Blocked unsafe notify_url:', notifyUrl, '-', ssrfErr);
    return { status: 0, body: ssrfErr };
  }
  let parsed;
  try { parsed = new URL(notifyUrl); } catch { return { status: 0, body: 'Invalid notify_url' }; }

  const withSign = { ...payload, sign: makeSign(payload, apiSecret) };
  const data = JSON.stringify(withSign);
  const lib = parsed.protocol === 'https:' ? https : http;

  return new Promise((resolve) => {
    const req = lib.request(
      {
        hostname: parsed.hostname,
        port:     parsed.port || (parsed.protocol === 'https:' ? 443 : 80),
        path:     parsed.pathname + parsed.search,
        method:   'POST',
        headers:  { 'Content-Type': 'application/json', 'Content-Length': Buffer.byteLength(data) },
      },
      (res) => {
        let body = '';
        res.setEncoding('utf8');
        res.on('data', (c) => { body += c; if (body.length > 2000) body = body.slice(0, 2000); });
        res.on('end', () => resolve({ status: res.statusCode, body }));
      }
    );
    req.on('error', (e) => resolve({ status: 0, body: e.message }));
    req.setTimeout(TIMEOUT_MS, () => { req.destroy(); resolve({ status: 0, body: 'timeout' }); });
    req.write(data);
    req.end();
  });
}

/**
 * Send payout task callback to merchant and record the attempt.
 * Should be called AFTER finalizeSuccess commits.
 * Never throws — all errors are logged.
 *
 * @param {object} task  full gateway_payout_tasks row (must have notify_url, merchant_id, task_no, status, amount, fee)
 */
async function sendPayoutCallback(task) {
  if (!task?.notify_url) return;

  let apiSecret;
  try {
    const [[m]] = await pool.execute(
      'SELECT api_secret FROM gateway_merchants WHERE id=? LIMIT 1', [task.merchant_id]
    );
    if (!m) return;
    apiSecret = m.api_secret;
  } catch (err) {
    console.error(`[payoutCallback] task#${task.id} — failed to load merchant secret:`, err.message);
    return;
  }

  const payload = {
    task_no:           task.task_no,
    merchant_order_no: task.merchant_order_no || '',
    status:            task.status,
    amount:            String(task.amount),
    fee:               String(task.fee || 0),
    currency:          task.currency || 'PHP',
    payout_account_no: task.payout_account_no || '',
    result_message:    task.result_message || '',
    finished_at:       task.finished_at ? new Date(task.finished_at).toISOString() : '',
  };

  const result = await fireNotify(task.notify_url, payload, apiSecret);
  const success = result.status >= 200 && result.status < 300;

  try {
    await pool.execute(
      `INSERT INTO gateway_payout_callbacks
         (task_id, task_no, notify_url, payload_json, response_status, response_body, success, error_message)
       VALUES (?, ?, ?, ?, ?, ?, ?, ?)`,
      [
        task.id, task.task_no, task.notify_url,
        JSON.stringify(payload), result.status || null,
        result.body ? result.body.slice(0, 500) : null,
        success ? 1 : 0,
        success ? null : `HTTP ${result.status}: ${(result.body || '').slice(0, 200)}`,
      ]
    );

    const newAttempts = (task.callback_attempts || 0) + 1;
    const newStatus   = success ? 'success' : (newAttempts >= MAX_ATTEMPTS ? 'failed' : 'pending');
    await pool.execute(
      `UPDATE gateway_payout_tasks
       SET callback_status=?, callback_attempts=?, last_callback_at=NOW()
       WHERE id=?`,
      [newStatus, newAttempts, task.id]
    );
  } catch (err) {
    console.error(`[payoutCallback] task#${task.id} — DB write failed:`, err.message);
  }

  if (!success) {
    console.warn(`[payoutCallback] task#${task.id} — notify_url returned HTTP ${result.status}`);
    telegramNotify.notifyAdmin('callback_failed', [
      '⚠️ <b>代付回调失败 / Payout Callback Failed</b>',
      `单号 / Task: <code>${telegramNotify.escapeHtml(task.task_no)}</code>`,
      `原因 / Reason: HTTP ${telegramNotify.escapeHtml(result.status || 0)} · ${telegramNotify.escapeHtml(String(result.body || '').slice(0, 120))}`,
    ].join('\n')).catch(() => {});
  }
}

module.exports = { sendPayoutCallback };
