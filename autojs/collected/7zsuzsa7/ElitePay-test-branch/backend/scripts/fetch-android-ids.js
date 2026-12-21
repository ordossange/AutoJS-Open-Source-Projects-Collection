#!/usr/bin/env node
/**
 * Batch-populate gpo_device_id for cloud_phone_bindings.
 *
 * For every binding where gpo_device_id IS NULL (or --all flag re-runs existing):
 *   1. Ensure the cloud phone is running (queryStatus; start + wait if not).
 *   2. Read the real android_id via GeeLark /shell/execute:
 *        settings get secure android_id
 *
 * This is the ONLY value GPO actually uses (= Settings.Secure.android_id). The
 * GeeLark fingerprint / serialNum endpoints return ro.serialno, a DIFFERENT
 * value, so they are not used here.
 *
 * Does NOT write fake/derived IDs. If the read fails, the binding is skipped
 * and reported so the user can investigate.
 *
 * Usage:
 *   node backend/scripts/fetch-android-ids.js          # only NULL bindings
 *   node backend/scripts/fetch-android-ids.js --all    # re-check all bindings
 *   node backend/scripts/fetch-android-ids.js --id 3   # single binding by DB id
 */
'use strict';
require('dotenv').config({ path: require('path').resolve(__dirname, '../.env') });

const pool = require('../src/config/db');
const provider = require('../src/providers/cloud-phone/geelark.provider');

const ARGS   = new Set(process.argv.slice(2));
const ALL    = ARGS.has('--all');
const bindId = (() => { const i = process.argv.indexOf('--id'); return i !== -1 ? Number(process.argv[i + 1]) : null; })();

// ── helpers ──────────────────────────────────────────────────────────────────

function isValidAndroidId(s) {
  return s && typeof s === 'string' && /^[0-9a-f]{8,32}$/i.test(s.trim()) && s.trim() !== 'null';
}

// GeeLark status codes: 0 Started, 1 Starting, 2 Shut down, 3 Expired.
function statusOf(res, cloudPhoneId) {
  const d = res?.data ?? res;
  const ok = (d?.successDetails || []).find(x => String(x.id) === String(cloudPhoneId));
  if (ok) return Number(ok.status);
  const fail = (d?.failDetails || []).find(x => String(x.id) === String(cloudPhoneId));
  if (fail) throw new Error(`status ${fail.code}: ${fail.msg || 'query failed'}`);
  return null;
}

// Ensure the phone is running; start it and poll if it isn't. Throws if it
// can't be brought to Started within the timeout.
async function ensureRunning(cloudPhoneId, steps) {
  let st = statusOf(await provider.queryStatus([cloudPhoneId]), cloudPhoneId);
  if (st === 0) { steps.push('already-running'); return; }
  if (st === 3) throw new Error('cloud phone expired');

  steps.push(`status=${st}→start`);
  await provider.startDevice(cloudPhoneId);
  for (let i = 0; i < 30; i++) {              // up to ~60s
    await new Promise(r => setTimeout(r, 2000));
    st = statusOf(await provider.queryStatus([cloudPhoneId]), cloudPhoneId);
    if (st === 0) { steps.push(`started(${(i + 1) * 2}s)`); return; }
  }
  throw new Error('device did not reach Started within 60s');
}

// ── per-binding logic ─────────────────────────────────────────────────────────

async function fetchAndroidId(cloudPhoneId) {
  const steps = [];
  try {
    await ensureRunning(cloudPhoneId, steps);
  } catch (e) {
    steps.push(`ensureRunning:err(${e.message.slice(0, 60)})`);
    return { id: null, steps };
  }

  try {
    const res = await provider.shellExecute(cloudPhoneId, 'settings get secure android_id');
    const raw = String(res?.data?.output ?? res?.output ?? '').trim();
    if (isValidAndroidId(raw)) { steps.push('shell/execute'); return { id: raw, steps }; }
    steps.push(`shell:bad-output(${JSON.stringify(raw).slice(0, 40)})`);
  } catch (e) {
    steps.push(`shell:err(${e.message.slice(0, 60)})`);
  }

  return { id: null, steps };
}

// ── main ──────────────────────────────────────────────────────────────────────

(async () => {
  let where = ALL ? '1=1' : 'b.gpo_device_id IS NULL';
  const params = [];
  if (bindId) { where = 'b.id = ?'; params.push(bindId); }

  const [bindings] = await pool.execute(
    `SELECT b.id, b.cloud_phone_id, b.device_name, b.gpo_device_id,
            pa.mobile_no AS gpo_mobile
     FROM cloud_phone_bindings b
     LEFT JOIN gpo_protocol_accounts pa ON pa.id = b.protocol_account_id
     WHERE ${where}
     ORDER BY b.id`,
    params
  );

  console.log(`\nFound ${bindings.length} binding(s) to process.\n`);
  if (bindings.length === 0) { process.exit(0); }

  const results = { ok: [], skip: [], fail: [] };

  for (const b of bindings) {
    const label = `[binding #${b.id} | device ${b.cloud_phone_id} | ${b.gpo_mobile || 'no-account'}]`;
    process.stdout.write(`${label} fetching...`);

    const { id, steps } = await fetchAndroidId(b.cloud_phone_id);

    if (id) {
      await pool.execute(
        `UPDATE cloud_phone_bindings SET gpo_device_id=?, updated_at=NOW() WHERE id=?`,
        [id, b.id]
      );
      console.log(` ✓  ${id}  (via ${steps.join(' → ')})`);
      results.ok.push({ binding: b.id, device: b.cloud_phone_id, android_id: id, via: steps });
    } else {
      console.log(` ✗  not found  (${steps.join(' → ')})`);
      results.fail.push({ binding: b.id, device: b.cloud_phone_id, steps });
    }
  }

  console.log('\n── Summary ─────────────────────────────────────────────');
  console.log(`  ✓ populated : ${results.ok.length}`);
  console.log(`  ✗ failed    : ${results.fail.length}`);

  if (results.fail.length) {
    console.log('\nFailed devices (need device to be running or check GeeLark API):');
    for (const f of results.fail) {
      console.log(`  binding #${f.binding} | ${f.device}`);
      console.log(`    ${f.steps.join('\n    ')}`);
    }
    console.log('\nFor failed devices: start the GeeLark phone, then re-run with --id <binding_id>');
  }

  await pool.end();
  process.exit(results.fail.length > 0 ? 1 : 0);
})().catch(err => {
  console.error('\nFatal:', err.message);
  process.exit(1);
});
