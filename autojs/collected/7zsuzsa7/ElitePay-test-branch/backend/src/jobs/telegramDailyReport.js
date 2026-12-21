'use strict';

const tg = require('../services/telegramNotify.service');

const CHECK_MS = 60 * 1000;
let _startedAt = null;
let _lastRunKey = '';
let _timer = null;

function manilaParts(date = new Date()) {
  const s = new Date(date).toLocaleString('sv-SE', { timeZone: 'Asia/Manila' });
  const [day, time] = s.split(' ');
  return { day, hm: (time || '').slice(0, 5) };
}

function previousDay() {
  const d = new Date(Date.now() - 24 * 60 * 60 * 1000);
  return tg.manilaDate(d);
}

async function isEnabled() {
  const v = await tg.setting('TELEGRAM_DAILY_REPORT_ENABLED', 'true');
  return String(v).toLowerCase() !== 'false';
}

async function configuredTime() {
  const v = String(await tg.setting('TELEGRAM_DAILY_REPORT_TIME', '00:00') || '00:00').trim();
  return /^\d{2}:\d{2}$/.test(v) ? v : '00:00';
}

async function runScheduled({ date = previousDay(), reason = 'scheduled' } = {}) {
  await tg.sendAdminDailyReport(date);
  await tg.sendMerchantDailyReports(date);
  console.log(`[telegramDailyReport] ${reason} report sent for ${date}`);
  return { date };
}

async function tick() {
  if (!(await isEnabled())) return;
  const target = await configuredTime();
  const now = manilaParts();
  const key = `${now.day} ${target}`;
  if (now.hm !== target || _lastRunKey === key) return;
  _lastRunKey = key;
  await runScheduled().catch((err) => {
    console.error('[telegramDailyReport] scheduled send failed:', err.message);
  });
}

function start() {
  if (_timer) return;
  _startedAt = new Date();
  _timer = setInterval(() => tick().catch((err) => console.error('[telegramDailyReport] tick failed:', err.message)), CHECK_MS);
  console.log('[telegramDailyReport] started');
}

module.exports = {
  start,
  runScheduled,
  getStatus: () => ({ started_at: _startedAt, last_run_key: _lastRunKey, interval_ms: CHECK_MS }),
};
