'use strict';

/**
 * GPO Agent HTTP client — communicates with the Android GPO Agent app.
 *
 * The Android app runs on a real device with a real Android ID, handles GPO
 * API calls directly, and exposes a local HTTP server on port 8765.
 * The backend calls this provider instead of gpo-api.provider when an agent
 * phone is available, bypassing the "new device" / SMS-OTP problem.
 *
 * Agent app endpoints:
 *   GET  /health            — device info + session status
 *   POST /session/init      — login (triggers OTP dialog on device if needed)
 *   POST /session/clear     — logout
 *   GET  /balance           — balance
 *   POST /payout            — submit payout
 *   GET  /orders            — order list
 */

const AGENT_BASE = process.env.GPO_AGENT_URL || 'http://192.168.1.100:8765';
const AGENT_TIMEOUT_MS     = parseInt(process.env.GPO_AGENT_TIMEOUT_MS      || '30000',  10);
// session/init may block up to 5 min waiting for the user to enter OTP on the device
const AGENT_INIT_TIMEOUT_MS = parseInt(process.env.GPO_AGENT_INIT_TIMEOUT_MS || '360000', 10);

async function agentFetch(path, options = {}, timeoutMs = AGENT_TIMEOUT_MS) {
  const url = AGENT_BASE + path;
  const resp = await fetch(url, {
    ...options,
    headers: { 'Content-Type': 'application/json', ...options.headers },
    signal: AbortSignal.timeout(timeoutMs),
  });
  const json = await resp.json();
  if (!resp.ok || json.ok === false) {
    const err = new Error(`GPO agent ${path} → ${json.error || resp.status}`);
    err.agentResponse = json;
    throw err;
  }
  return json;
}

/**
 * Initialize (or reuse) a GPO session.
 * If the phone is a new device, the Android app shows an OTP dialog and waits for user input.
 * @param {string} mobileNo
 * @param {string} mpin
 * @returns {Promise<{token: string, reused: boolean}>}
 */
async function initSession(mobileNo, mpin) {
  return agentFetch('/session/init', {
    method: 'POST',
    body: JSON.stringify({ mobileNo, mpin }),
  }, AGENT_INIT_TIMEOUT_MS);
}

async function clearSession() {
  return agentFetch('/session/clear', { method: 'POST', body: '{}' });
}

async function getBalance() {
  const res = await agentFetch('/balance');
  return res.data;
}

/**
 * Submit a payout order.
 * @param {object} params  { mobileNo, amount, accountName, idType?, idNumber?, customerId? }
 * @returns {Promise<object>} order result from GPO
 */
async function submitPayout(params) {
  const res = await agentFetch('/payout', {
    method: 'POST',
    body: JSON.stringify(params),
  });
  return res.data;
}

async function getOrders() {
  const res = await agentFetch('/orders');
  return res.data;
}

/**
 * Health check — returns { androidId, sessionActive, mobileNo }.
 */
async function health() {
  return agentFetch('/health');
}

module.exports = { initSession, clearSession, getBalance, submitPayout, getOrders, health, AGENT_BASE };
