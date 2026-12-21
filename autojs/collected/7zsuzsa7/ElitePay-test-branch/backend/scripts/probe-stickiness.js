'use strict';

/**
 * Measure how long a proxy actually holds its exit IP.
 *
 * IPDeep documents the sticky window as a parameter with no stated ceiling, but
 * also advises against going past 10 minutes because stability drops — the node
 * on the other end is somebody's real connection and can simply go away. The
 * only way to know what a given setting does is to hold a session open and watch.
 *
 * Probes each matching proxy on a fixed cadence and reports, per proxy, the
 * round where its exit IP first changed (or that it never did) and any round it
 * could not be reached at all — a drop being exactly the failure mode the
 * vendor's advice is about.
 *
 * Read-only: probes go through detectViaProxy directly and nothing is written
 * back to ip_proxies, so a measurement run cannot disturb health state or
 * clobber the readings the dedupe sweep works from.
 *
 * Usage (from backend/):
 *   node scripts/probe-stickiness.js
 *   node scripts/probe-stickiness.js --match '-sessiontime-30' --minutes 45 --interval 5
 *   node scripts/probe-stickiness.js --match '-sessiontime-30' --limit 5
 */

require('dotenv').config();
const pool = require('../src/config/db');
const proxyHealth = require('../src/services/proxyHealth.service');

function arg(name, fallback) {
  const i = process.argv.indexOf(`--${name}`);
  return i >= 0 && process.argv[i + 1] ? process.argv[i + 1] : fallback;
}

const MATCH    = arg('match', '-sessiontime-30');
const MINUTES  = Number(arg('minutes', 45));
const INTERVAL = Number(arg('interval', 5));
const LIMIT    = Number(arg('limit', 10));

const sleep = (ms) => new Promise(r => setTimeout(r, ms));
const hhmm  = () => new Date().toLocaleTimeString('en-GB', { hour12: false });

async function main() {
  const [rows] = await pool.execute(
    `SELECT id, label, host, port, proxy_type, username,
            password_enc, password_iv, password_tag,
            EXISTS (SELECT 1 FROM gpo_protocol_accounts a WHERE a.proxy_id=ip_proxies.id) AS is_bound
       FROM ip_proxies
      WHERE status='active' AND username LIKE ?
      ORDER BY id
      LIMIT ${LIMIT}`,
    [`%${MATCH}%`]
  );

  if (!rows.length) {
    console.log(`No active proxy matches "${MATCH}".`);
    await pool.end();
    return;
  }

  const bound = rows.filter(r => Number(r.is_bound)).length;
  console.log(`Probing ${rows.length} proxy(s) matching "${MATCH}" every ${INTERVAL}min for ${MINUTES}min.`);
  if (bound) console.log(`WARNING: ${bound} of them are bound to an account — probing is read-only, but their traffic is live.`);
  console.log('');

  const history = new Map(rows.map(r => [r.id, []]));
  const rounds = Math.floor(MINUTES / INTERVAL) + 1;

  for (let round = 0; round < rounds; round += 1) {
    const elapsed = round * INTERVAL;
    const line = [];
    for (const p of rows) {
      const password = proxyHealth.decryptProxyPassword(p);
      const r = await proxyHealth.detectViaProxy(p, password);
      const ip = r.ok ? (r.exit_ip || 'ok-no-ip') : null;
      history.get(p.id).push({ elapsed, ip });
      line.push(`${p.label}=${ip || 'UNREACHABLE'}`);
    }
    console.log(`[${hhmm()}] +${String(elapsed).padStart(3)}min  ${line.join('  ')}`);
    if (round < rounds - 1) await sleep(INTERVAL * 60 * 1000);
  }

  console.log('\n─── result ───');
  for (const p of rows) {
    const h = history.get(p.id);
    const first = h[0].ip;
    const changed = h.find(x => x.ip && first && x.ip !== first);
    const drops = h.filter(x => !x.ip).map(x => `+${x.elapsed}min`);

    let verdict;
    if (!first) verdict = 'never reachable — check the credentials or the sticky value itself';
    else if (changed) verdict = `held ${changed.elapsed - INTERVAL}-${changed.elapsed}min, then moved ${first} → ${changed.ip}`;
    else verdict = `held ${first} for the full ${MINUTES}min`;

    console.log(`${p.label.padEnd(8)} ${verdict}${drops.length ? `  |  unreachable at ${drops.join(', ')}` : ''}`);
  }
  console.log('\nA window that ends early means the vendor caps it below the requested value.');
  console.log('Unreachable rounds mid-run are the stability cost they warn about, not a config error.');

  await pool.end();
}

main().catch(err => { console.error(err); process.exit(1); });
