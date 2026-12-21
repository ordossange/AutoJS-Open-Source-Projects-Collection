'use strict';

/**
 * Daily reconciliation job.
 * -------------------------
 * Modeled on jobs/telegramDailyReport.js: a self-scheduling 1-minute timer that
 * fires once per day at a fixed Asia/Manila time. On each run it reconciles the
 * T-1 business day:
 *
 *   1. UPSTREAM — reconcile paygpo's pgpay-routed orders against PGPay's
 *      statement (full diff via reconDiff.runUpstream).
 *   2. DOWNSTREAM — for every gateway_merchants row with daily_recon_enabled=1,
 *      record that merchant's own statement (self-record; the full downstream
 *      diff runs on the MERCHANT side, which pulls our /api/v1/reconcile/statement).
 *
 * If a batch ends with diff_count > 0 (or errors), a Telegram summary with the
 * top-N diffs is pushed to the admin chats. Overlapping runs are guarded by a
 * `_running` flag. This job is READ-ONLY on all money tables — it only writes
 * the recon_* tables via reconDiff.service.
 *
 * Settings (system_settings, env fallback):
 *   DAILY_RECON_ENABLED   'true' (default) | 'false'
 *   DAILY_RECON_TIME      'HH:MM' Manila (default '01:30' — offset from the
 *                         00:00 telegramDailyReport job)
 *   DAILY_RECON_PROVIDER  upstream provider_code (default 'pgpay')
 *   DAILY_RECON_ALERT_TOPN  max diff rows per alert (default 10)
 */

const db = require('../config/db');
const tg = require('../services/telegramNotify.service');
const recon = require('../services/reconDiff.service');

const CHECK_MS = 60 * 1000;
const DEFAULT_TIME = '01:30';

let _timer = null;
let _startedAt = null;
let _lastRunKey = '';
let _running = false;

function manilaParts(date = new Date()) {
  const s = new Date(date).toLocaleString('sv-SE', { timeZone: 'Asia/Manila' });
  const [day, time] = s.split(' ');
  return { day, hm: (time || '').slice(0, 5) };
}

function previousDay() {
  return tg.manilaDate(new Date(Date.now() - 24 * 60 * 60 * 1000));
}

async function isEnabled() {
  const v = await tg.setting('DAILY_RECON_ENABLED', 'true');
  return String(v).toLowerCase() !== 'false';
}

async function configuredTime() {
  const v = String(await tg.setting('DAILY_RECON_TIME', DEFAULT_TIME) || DEFAULT_TIME).trim();
  return /^\d{2}:\d{2}$/.test(v) ? v : DEFAULT_TIME;
}

async function topN() {
  const v = Number(await tg.setting('DAILY_RECON_ALERT_TOPN', '10'));
  return Number.isFinite(v) && v > 0 ? Math.floor(v) : 10;
}

function esc(v) {
  return tg.escapeHtml(v);
}

/** Compose a Telegram alert for a batch that has diffs (or errored). */
async function buildAlert(result, limit) {
  const head = `${esc(result.counterparty)} · ${esc(result.direction)} · ${esc(result.bizDate)}`;
  if (result.status === 'error') {
    return `⚠️ <b>${tg.escapeHtml('对账失败')} / Reconciliation error</b>\n${head}\n${esc(result.error || 'unknown')}`;
  }
  const lines = [
    `🧾 <b>${tg.escapeHtml('对账差异')} / Reconciliation diff</b>`,
    head,
    `${tg.escapeHtml('差异数')} / diffs: <b>${result.diffCount}</b>`,
  ];
  if (result.summaryCompare && !result.summaryCompare.match) {
    lines.push(`${tg.escapeHtml('汇总不平')} / summary mismatch: ${result.summaryCompare.details.length}`);
  }
  const top = (result.diffs || []).slice(0, limit);
  for (const d of top) {
    const ln = money(d.local_amount), rn = money(d.remote_amount);
    const ordNo = d.platform_order_no || d.merchant_order_no || '-';
    lines.push(
      `• <code>${esc(ordNo)}</code> ${esc(d.biz_type)} <b>${esc(d.diff_type)}</b> ` +
      `L[${esc(d.local_status || '-')}/${ln}/${money(d.local_fee)}] ` +
      `R[${esc(d.remote_status || '-')}/${rn}/${money(d.remote_fee)}]`
    );
  }
  if ((result.diffCount || 0) > top.length) {
    lines.push(`… +${result.diffCount - top.length} more`);
  }
  return lines.join('\n');
}

function money(x) {
  if (x == null) return '-';
  const n = Number(x);
  return Number.isFinite(n) ? n.toFixed(2) : '-';
}

async function maybeAlert(result, limit) {
  if (!result) return;
  if (result.status === 'error' || (result.diffCount || 0) > 0) {
    const text = await buildAlert(result, limit);
    await tg.notifyAdmin('recon_diff', text).catch((err) => {
      console.error('[dailyReconciliation] alert failed:', err.message);
    });
  }
}

async function runScheduled({ bizDate = previousDay(), reason = 'scheduled' } = {}) {
  const provider = String(await tg.setting('DAILY_RECON_PROVIDER', 'pgpay') || 'pgpay').trim();
  const limit = await topN();
  const results = [];

  // 1. Upstream (PGPay) — full diff.
  const up = await recon.runUpstream(bizDate, { providerCode: provider })
    .catch((e) => ({ status: 'error', error: e.message, diffCount: 0, counterparty: provider, direction: 'upstream', bizDate }));
  results.push(up);
  await maybeAlert(up, limit);

  // 2. Downstream — self-record per enabled merchant.
  const [merchants] = await db.query(
    "SELECT id FROM gateway_merchants WHERE daily_recon_enabled = 1 AND status = 'active'"
  );
  for (const m of merchants) {
    const d = await recon.runDownstream(m.id, bizDate)
      .catch((e) => ({ status: 'error', error: e.message, diffCount: 0, counterparty: `merchant:${m.id}`, direction: 'downstream', bizDate }));
    results.push(d);
    await maybeAlert(d, limit);
  }

  console.log(
    `[dailyReconciliation] ${reason} done for ${bizDate}: ` +
    results.map((r) => `${r.counterparty}=${r.status}(${r.diffCount || 0})`).join(', ')
  );
  return { bizDate, results };
}

async function tick() {
  if (_running) return;
  if (!(await isEnabled())) return;
  const target = await configuredTime();
  const now = manilaParts();
  const key = `${now.day} ${target}`;
  if (now.hm !== target || _lastRunKey === key) return;
  _lastRunKey = key;
  _running = true;
  try {
    await runScheduled();
  } catch (err) {
    console.error('[dailyReconciliation] scheduled run failed:', err.message);
  } finally {
    _running = false;
  }
}

function start() {
  if (_timer) return;
  _startedAt = new Date();
  _timer = setInterval(
    () => tick().catch((err) => console.error('[dailyReconciliation] tick failed:', err.message)),
    CHECK_MS
  );
  console.log('[dailyReconciliation] started');
}

module.exports = {
  start,
  runScheduled,
  getStatus: () => ({ started_at: _startedAt, last_run_key: _lastRunKey, running: _running, interval_ms: CHECK_MS }),
};
