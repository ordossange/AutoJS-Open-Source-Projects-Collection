#!/usr/bin/env node
import fs from 'node:fs';
import path from 'node:path';
import tls from 'node:tls';
import { fileURLToPath } from 'node:url';

const __dirname = path.dirname(fileURLToPath(import.meta.url));
const ROOT_DIR = path.resolve(__dirname, '..');
const ROUTES_PATH = path.join(ROOT_DIR, 'routes.json');

const ARGS = new Set(process.argv.slice(2));
const DRY_RUN = ARGS.has('--dry-run');
const STRICT = ARGS.has('--strict');

const LX_UA = 'Mozilla/5.0 (Windows NT 10.0; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/69.0.3497.100 Safari/537.36';
const BROWSER_UA = 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36';

const WY_TESTS = [
  { id: '347230', name: '海阔天空', singer: 'Beyond', tier: '128k', sec: 326 },
  { id: '1901371647', name: '孤勇者', singer: '陈奕迅', tier: 'master', sec: 256 },
  { id: '254148', name: '不是我不明白', singer: '梁静茹、卢广仲', tier: 'master', sec: 267 },
];

const TX_TESTS = [
  { mid: '001yS0N33yPm1B', name: '海阔天空', singer: 'Beyond', q: 6, quality: '128k', sec: 324 },
  { mid: '0039MnYb0qxYhV', name: '晴天', singer: '周杰伦', q: 10, quality: 'flac', sec: 269 },
  { mid: '0039MnYb0qxYhV', name: '晴天', singer: '周杰伦', q: 14, quality: 'master', sec: 269 },
];

const tlsCache = new Map();

function checkTlsCert(rawUrl) {
  let parsed;
  try {
    parsed = new URL(rawUrl);
  } catch {
    return Promise.resolve({ ok: false, reason: 'invalid-url' });
  }
  if (parsed.protocol !== 'https:') {
    return Promise.resolve({ ok: false, reason: 'non-https' });
  }
  const host = parsed.hostname;
  const port = Number(parsed.port || 443);
  const key = `${host}:${port}`;
  if (tlsCache.has(key)) return tlsCache.get(key);

  const isIp = /^\d{1,3}(?:\.\d{1,3}){3}$/.test(host);
  const promise = new Promise((resolve) => {
    const opts = {
      host,
      port,
      rejectUnauthorized: true,
      timeout: 5000,
    };
    if (!isIp) opts.servername = host;
    const sock = tls.connect(opts, () => {
      sock.end();
      resolve({ ok: true, reason: 'ok' });
    });
    sock.on('error', (err) => {
      resolve({ ok: false, reason: err.code || err.message || 'tls-error' });
    });
    sock.on('timeout', () => {
      sock.destroy();
      resolve({ ok: false, reason: 'tls-timeout' });
    });
  });
  tlsCache.set(key, promise);
  return promise;
}

function parseAudio(buf) {
  let off = 0;
  if (buf.subarray(0, 3).toString('ascii') === 'ID3' && buf.length >= 10) {
    const tagSize = ((buf[6] & 0x7f) << 21) | ((buf[7] & 0x7f) << 14) | ((buf[8] & 0x7f) << 7) | (buf[9] & 0x7f);
    if (10 + tagSize + 4 <= buf.length) off = 10 + tagSize;
    else return { ok: true, fmt: 'MP3(ID3)' };
  }
  const s = buf.subarray(off);
  if (s.length >= 26 && s.subarray(0, 4).toString('ascii') === 'fLaC') {
    const sr = (s[18] << 12) | (s[19] << 4) | (s[20] >> 4);
    const ch = ((s[20] >> 1) & 0x07) + 1;
    const bd = (((s[20] & 0x01) << 4) | (s[21] >> 4)) + 1;
    return { ok: true, fmt: `FLAC ${bd}bit/${(sr / 1000).toFixed(1)}kHz/${ch}ch` };
  }
  if (s[0] === 0xff && (s[1] & 0xe0) === 0xe0) return { ok: true, fmt: 'MP3' };
  if (s.subarray(0, 4).toString('ascii') === 'OggS') return { ok: true, fmt: 'OGG' };
  if (s.length >= 8 && s.subarray(4, 8).toString('ascii') === 'ftyp') return { ok: true, fmt: 'MP4/M4A' };
  return { ok: false, fmt: 'INVALID' };
}

function upgradeAudioUrl(url) {
  const s = String(url || '').trim();
  if (/^http:\/\/(?:[a-z0-9-]+\.music\.126\.net|car-[a-z0-9-]+\.kuwo\.cn|(?:ws|isure|aqqmusic|dl)\.stream\.qqmusic\.qq\.com)\//i.test(s)) {
    return 'https://' + s.slice(7);
  }
  return s;
}

function isPlayableAudioUrl(url) {
  if (typeof url !== 'string') return false;
  const s = url.trim();
  if (!/^https?:\/\//i.test(s)) return false;
  if (/^https?:\/\/(?:music\.163\.com|y\.qq\.com)\//i.test(s)) return false;
  if (/(?:^|\/)(?:RS02|C200)/i.test(s)) return false;
  if (/[?&](?:trial=1|fromtag=preview)(?:&|$)/i.test(s)) return false;
  if (!/#coda-ekey=/i.test(s) && /\.(?:mflac|mgg|mmp4|qmc\d*|kwm|ncm|kgm|kgma|vpr)(?:\?|$)/i.test(s)) return false;
  return true;
}

async function probeAudioStream(rawUrl, durationSec, isLosslessTier) {
  if (!isPlayableAudioUrl(rawUrl)) return { ok: false, reason: 'blocked-url' };
  const url = upgradeAudioUrl(rawUrl);
  const cert = await checkTlsCert(url);
  if (!cert.ok) return { ok: false, reason: `cdn-tls:${cert.reason}` };

  const t0 = performance.now();
  try {
    const r = await fetch(url, {
      headers: { Range: 'bytes=0-255', 'User-Agent': LX_UA },
      redirect: 'follow',
      signal: AbortSignal.timeout(7000),
    });
    const buf = Buffer.from(await r.arrayBuffer());
    const cdnMs = Math.round(performance.now() - t0);
    const rg = r.headers.get('content-range') || '';
    const cl = r.headers.get('content-length') || '';
    const m = rg.match(/\/(\d+)$/);
    const bytes = m ? Number(m[1]) : (cl ? Number(cl) : 0);
    const kbps = durationSec > 0 && bytes > 0 ? Math.round((bytes * 8) / (durationSec * 1000)) : 0;
    const parsed = parseAudio(buf);
    if ((r.status !== 200 && r.status !== 206) || !parsed.ok) {
      return { ok: false, reason: `http-${r.status}-${parsed.fmt}` };
    }
    if (bytes > 0 && kbps < 96) {
      return { ok: false, reason: `low-bitrate-${kbps}kbps` };
    }
    if (isLosslessTier && bytes > 0 && bytes < 5 * 1048576) {
      return { ok: false, reason: 'small-lossless-file' };
    }
    return {
      ok: true,
      cdnMs,
      mb: Number((bytes / 1048576).toFixed(2)),
      kbps,
      fmt: parsed.fmt,
      host: new URL(r.url).host,
    };
  } catch (e) {
    return { ok: false, reason: e.message.slice(0, 60) };
  }
}

function extractByPath(obj, pathStr) {
  if (!obj || typeof obj !== 'object' || !pathStr) return '';
  let cur = obj;
  for (const part of String(pathStr).split('.')) {
    if (cur == null || typeof cur !== 'object') return '';
    cur = cur[part];
  }
  return typeof cur === 'string' ? cur : '';
}

function extractAudioUrl(json, field) {
  if (!json) return '';
  if (typeof json === 'string') return json;
  if (field) {
    const v = extractByPath(json, field);
    if (v) return v;
  }
  if (typeof json.url === 'string') return json.url;
  if (json.data) {
    if (typeof json.data === 'string') return json.data;
    if (typeof json.data.url === 'string') return json.data.url;
  }
  return '';
}

function fillTemplate(tpl, vars) {
  return String(tpl || '').replace(/\{([a-zA-Z0-9_]+)\}/g, (_, k) => (
    vars[k] !== undefined && vars[k] !== null ? encodeURIComponent(String(vars[k])) : ''
  ));
}

async function resolveWyOnce(route, track) {
  const levelMap = { '128k': 'standard', '320k': 'exhigh', flac: 'lossless', hires: 'hires', atmos: 'sky', master: 'jymaster' };
  const hywMap = { '128k': '128k', '320k': '320k', flac: 'flac', hires: 'flac24bit', atmos: 'flac24bit', master: 'flac24bit' };
  const t0 = performance.now();

  if (route.type === 'kxwa') {
    const base = String(route.base || '').replace(/\/+$/, '');
    const devId = 'lx-health-' + Math.random().toString(36).slice(2, 10);
    const tkJson = await fetch(`${base}/token.php?device_id=${encodeURIComponent(devId)}`, {
      headers: { 'User-Agent': 'lx-music', 'X-Client': 'LX-Music-Mobile' },
      signal: AbortSignal.timeout(5000),
    }).then((r) => r.json());
    const tk = tkJson?.data?.token;
    if (!tk) throw new Error('no-token');
    const url = `${base}/?source=wy&name=${encodeURIComponent(track.name)}&singer=${encodeURIComponent(track.singer)}&songmid=${encodeURIComponent(track.id)}&interval=&albumName=&quality=${encodeURIComponent(track.tier)}`;
    const d = await fetch(url, {
      headers: { 'X-Token': tk, 'User-Agent': 'lx-music', 'X-Client': 'LX-Music-Mobile' },
      signal: AbortSignal.timeout(6000),
    }).then((r) => r.json());
    const audioUrl = extractAudioUrl(d, route.urlField);
    if (!audioUrl) throw new Error(d?.msg || d?.message || 'no-url');
    return { audioUrl, apiMs: Math.round(performance.now() - t0) };
  }

  if (route.type === 'hyw') {
    const sep = route.url.includes('?') ? '&' : '?';
    const q = hywMap[track.tier] || 'flac24bit';
    const url = `${route.url}${sep}source=wy&songId=${encodeURIComponent(track.id)}&songmid=${encodeURIComponent(track.id)}&quality=${encodeURIComponent(q)}&name=${encodeURIComponent(track.name)}&singer=${encodeURIComponent(track.singer)}${route.key ? `&key=${encodeURIComponent(route.key)}` : ''}`;
    const d = await fetch(url, { headers: { 'User-Agent': BROWSER_UA }, signal: AbortSignal.timeout(5500) }).then((r) => r.json());
    if (Number(d?.code) !== 200) throw new Error(d?.message || 'hyw-err');
    const audioUrl = extractAudioUrl(d, route.urlField);
    const actualQ = String(d?.actualQuality || d?.quality || '').toLowerCase();
    if (track.tier !== '128k' && track.tier !== '320k' && (['128k', '192k', '320k'].includes(actualQ) || /\.(?:m4a|aac|mp3)(?:\?|$)/i.test(audioUrl))) {
      throw new Error(`hyw-lossy-downgrade(${actualQ})`);
    }
    return { audioUrl, apiMs: Math.round(performance.now() - t0) };
  }

  if (route.type === 'haitang') {
    const sep = route.url.includes('?') ? '&' : '?';
    const lv = levelMap[track.tier] || 'lossless';
    const d = await fetch(`${route.url}${sep}type=json&id=${encodeURIComponent(track.id)}&level=${encodeURIComponent(lv)}`, {
      headers: { 'User-Agent': BROWSER_UA },
      signal: AbortSignal.timeout(4000),
    }).then((r) => r.json());
    if (Number(d?.code) !== 200) throw new Error(d?.msg || 'haitang-err');
    const audioUrl = extractAudioUrl(d, route.urlField);
    return { audioUrl, apiMs: Math.round(performance.now() - t0) };
  }

  if (route.type === 'json_get') {
    const u = fillTemplate(route.url, { id: track.id, songId: track.id, level: levelMap[track.tier] || 'lossless', quality: track.tier, name: track.name, singer: track.singer });
    const d = await fetch(u, { headers: { 'User-Agent': BROWSER_UA, ...(route.headers || {}) }, signal: AbortSignal.timeout(5500) }).then((r) => r.json());
    const audioUrl = extractAudioUrl(d, route.urlField);
    if (!audioUrl) throw new Error('json-no-url');
    return { audioUrl, apiMs: Math.round(performance.now() - t0) };
  }

  throw new Error(`unsupported-type:${route.type}`);
}

async function testWyRoute(route) {
  const endpointUrl = route.base || route.url;
  const cert = await checkTlsCert(endpointUrl);
  if (!cert.ok) {
    return { route, tlsOk: false, tlsReason: cert.reason, passed: 0, total: WY_TESTS.length, avgMs: 99999, details: [] };
  }
  const details = [];
  let passed = 0;
  let msSum = 0;
  for (const track of WY_TESTS) {
    try {
      const { audioUrl, apiMs } = await resolveWyOnce(route, track);
      const isLossless = track.tier !== '128k' && track.tier !== '320k';
      const probe = await probeAudioStream(audioUrl, track.sec, isLossless);
      if (probe.ok) {
        passed += 1;
        msSum += apiMs + probe.cdnMs;
        details.push({ track: track.name, ok: true, apiMs, cdnMs: probe.cdnMs, fmt: probe.fmt, mb: probe.mb });
      } else {
        details.push({ track: track.name, ok: false, reason: probe.reason });
      }
    } catch (e) {
      details.push({ track: track.name, ok: false, reason: e.message.slice(0, 60) });
    }
  }
  return {
    route,
    tlsOk: true,
    tlsReason: 'ok',
    passed,
    total: WY_TESTS.length,
    avgMs: passed ? Math.round(msSum / passed) : 99999,
    details,
  };
}

async function testTxEndpoint(ep) {
  const cert = await checkTlsCert(ep.url);
  if (!cert.ok) {
    return { ep, tlsOk: false, tlsReason: cert.reason, passed: 0, total: TX_TESTS.length, avgMs: 99999, details: [] };
  }
  const details = [];
  let passed = 0;
  let msSum = 0;
  for (const track of TX_TESTS) {
    const t0 = performance.now();
    try {
      const targetUrl = fillTemplate(ep.url, { mid: track.mid, q: track.q, quality: track.quality, name: track.name, singer: track.singer });
      const d = await fetch(targetUrl, {
        headers: { 'User-Agent': 'Mozilla/5.0 (iPhone; CPU iPhone OS 18_0 like Mac OS X) AppleWebKit/605.1.15', Accept: 'application/json', ...(ep.headers || {}) },
        signal: AbortSignal.timeout(6000),
      }).then((r) => r.json());
      const apiMs = Math.round(performance.now() - t0);
      const audioUrl = extractAudioUrl(d, ep.urlField);
      if (!audioUrl) {
        details.push({ track: `${track.name}/${track.quality}`, ok: false, reason: d?.message || 'no-url' });
        continue;
      }
      const probe = await probeAudioStream(audioUrl, track.sec, track.quality === 'flac' || track.quality === 'master');
      if (probe.ok) {
        passed += 1;
        msSum += apiMs + probe.cdnMs;
        details.push({ track: `${track.name}/${track.quality}`, ok: true, apiMs, cdnMs: probe.cdnMs, fmt: probe.fmt, mb: probe.mb });
      } else {
        details.push({ track: `${track.name}/${track.quality}`, ok: false, reason: probe.reason });
      }
    } catch (e) {
      details.push({ track: `${track.name}/${track.quality}`, ok: false, reason: e.message.slice(0, 60) });
    }
  }
  return {
    ep,
    tlsOk: true,
    tlsReason: 'ok',
    passed,
    total: TX_TESTS.length,
    avgMs: passed ? Math.round(msSum / passed) : 99999,
    details,
  };
}

async function discoverFreshCandidates() {
  const wyCandidates = [];
  const txCandidates = [];
  try {
    const [xh, xl, hyw] = await Promise.all([
      fetch('https://raw.githubusercontent.com/pdone/lx-music-source/main/xinghai/latest.js', { signal: AbortSignal.timeout(6000) }).then((r) => r.ok ? r.text() : '').catch(() => ''),
      fetch('https://raw.githubusercontent.com/pdone/lx-music-source/main/xinglan/latest.js', { signal: AbortSignal.timeout(6000) }).then((r) => r.ok ? r.text() : '').catch(() => ''),
      fetch('https://raw.githubusercontent.com/xzh767/lxmusic-source-all/main/' + encodeURIComponent('HYWmusic_公益版-lx_v1.3.2.js'), { signal: AbortSignal.timeout(6000) }).then((r) => r.ok ? r.text() : '').catch(() => ''),
    ]);
    for (const m of xh.matchAll(/https:\/\/[a-z0-9.-]+\/lx\/api/gi)) {
      wyCandidates.push({ type: 'kxwa', base: m[0] });
    }
    if (hyw) {
      const apiBase = hyw.match(/API_BASE\s*=\s*'(https:\/\/[^']+)'/)?.[1];
      const key = hyw.match(/CARD_KEY\s*=\s*'([^']+)'/)?.[1];
      if (apiBase && key) wyCandidates.push({ type: 'hyw', url: `${apiBase}/api/music/url`, key });
    }
    if (xl) {
      for (const m of xl.matchAll(/https:\/\/[a-z0-9.-]+\/v2\/music\/tencent\/geturl/gi)) {
        txCandidates.push({ type: 'vkeys_v2', url: `${m[0]}?mid={mid}&quality={q}` });
      }
      for (const m of xl.matchAll(/https:\/\/[a-z0-9.-]+\/music\/tencent\/song\/link/gi)) {
        txCandidates.push({ type: 'vkeys_v3', url: `${m[0]}?mid={mid}&quality={q}` });
      }
    }
  } catch {}
  return { wyCandidates, txCandidates };
}

function dedupRoutes(items, keyFn) {
  const seen = new Set();
  const out = [];
  for (const item of items) {
    if (!item) continue;
    const k = keyFn(item);
    if (!k || seen.has(k)) continue;
    seen.add(k);
    out.push(item);
  }
  return out;
}

const routeKey = (r) => `${r.type}:${r.base || r.url}`;

async function main() {
  const routes = JSON.parse(fs.readFileSync(ROUTES_PATH, 'utf8'));
  const beforeJson = JSON.stringify(routes);
  let routesModified = false;

  // 1. Check current WY primary & backups
  const currentWyPrimaryRes = await testWyRoute(routes.wy.primary);
  const currentBackupResults = await Promise.all((routes.wy.backups || []).map(testWyRoute));

  const validBackups = currentBackupResults.filter((r) => r.tlsOk).map((r) => r.route);
  if (validBackups.length !== (routes.wy.backups || []).length) {
    routes.wy.backups = validBackups;
    routesModified = true;
  }

  let wyReport = { primary: currentWyPrimaryRes, backups: currentBackupResults, healed: false };

  if (!currentWyPrimaryRes.tlsOk || currentWyPrimaryRes.passed < WY_TESTS.length) {
    // Primary degraded or failed: gather all candidates (existing backups + mirror hosts + discovered)
    const discovered = await discoverFreshCandidates();
    const fallbackPool = dedupRoutes(
      [
        ...(currentWyPrimaryRes.tlsOk && currentWyPrimaryRes.passed > 0 ? [routes.wy.primary] : []),
        ...(routes.wy.backups || []),
        { type: 'kxwa', base: 'https://yy.kxwa.top/lx/api' },
        { type: 'hyw', url: 'https://23.254.145.153/api/music/url', key: '6C1F-53W0-GRKI-EVFG' },
        { type: 'haitang', url: 'https://musicapi.haitangw.net/music/wy_song_kw.php' },
        { type: 'haitang', url: 'https://music.haitangw.cc/music/wy_song_kw.php' },
        ...discovered.wyCandidates,
      ],
      routeKey
    );

    const tested = [];
    for (const cand of fallbackPool) {
      tested.push(cand === routes.wy.primary ? currentWyPrimaryRes : await testWyRoute(cand));
    }
    const passing = tested
      .filter((r) => r.tlsOk && r.passed > 0)
      .sort((a, b) => (b.passed !== a.passed ? b.passed - a.passed : a.avgMs - b.avgMs));

    if (passing.length && routeKey(passing[0].route) !== routeKey(routes.wy.primary)) {
      const winner = passing[0].route;
      const oldPrimary = currentWyPrimaryRes.tlsOk ? [routes.wy.primary] : [];
      routes.wy.primary = winner;
      routes.wy.backups = dedupRoutes([...passing.slice(1).map((x) => x.route), ...oldPrimary, ...validBackups], routeKey)
        .filter((r) => routeKey(r) !== routeKey(winner));
      routesModified = true;
      wyReport.healed = true;
    }
    wyReport.candidates = tested.map((t) => ({ key: routeKey(t.route), tlsOk: t.tlsOk, passed: t.passed, avgMs: t.avgMs }));
  }

  // 2. Check TX endpoints
  const txResults = await Promise.all((routes.tx.endpoints || []).map(testTxEndpoint));
  let txHealed = false;
  let workingTx = txResults.filter((r) => r.tlsOk && r.passed > 0);
  if (!workingTx.length || !txResults[0]?.tlsOk || txResults[0].passed === 0) {
    const discovered = await discoverFreshCandidates();
    const txPool = dedupRoutes(
      [
        ...(routes.tx.endpoints || []),
        { type: 'vkeys_v3', url: 'https://api.vkeys.cn/music/tencent/song/link?mid={mid}&quality={q}' },
        { type: 'vkeys_v2', url: 'https://api.vkeys.cn/v2/music/tencent/geturl?mid={mid}&quality={q}' },
        ...discovered.txCandidates,
      ],
      routeKey
    );
    const retested = await Promise.all(txPool.map(testTxEndpoint));
    const sorted = retested
      .filter((r) => r.tlsOk && r.passed > 0)
      .sort((a, b) => (b.passed !== a.passed ? b.passed - a.passed : a.avgMs - b.avgMs));
    if (sorted.length) {
      routes.tx.endpoints = sorted.map((x) => x.ep);
      workingTx = sorted;
      routesModified = true;
      txHealed = true;
    }
  } else {
    const cleaned = txResults.filter((r) => r.tlsOk && r.passed > 0).map((r) => r.ep);
    if (cleaned.length > 0 && cleaned.length !== routes.tx.endpoints.length) {
      routes.tx.endpoints = cleaned;
      routesModified = true;
    }
  }

  // 3. Anti-sleep heartbeat if lastVerifiedAt > 25 days old
  const nowIso = new Date().toISOString();
  const lastMs = Date.parse(routes.lastVerifiedAt || '1970-01-01T00:00:00Z');
  const daysSinceVerify = (Date.now() - (Number.isFinite(lastMs) ? lastMs : 0)) / (1000 * 60 * 60 * 24);
  if (routesModified) {
    routes.updatedAt = nowIso;
    routes.lastVerifiedAt = nowIso;
  } else if (daysSinceVerify >= 25) {
    routes.lastVerifiedAt = nowIso;
    routesModified = true;
  }

  const afterJson = JSON.stringify(routes);
  if (routesModified && afterJson !== beforeJson && !DRY_RUN) {
    fs.writeFileSync(ROUTES_PATH, JSON.stringify(routes, null, 2) + '\n', 'utf8');
  }

  const wyAlive = wyReport.healed || (currentWyPrimaryRes.tlsOk && currentWyPrimaryRes.passed > 0) || currentBackupResults.some((r) => r.tlsOk && r.passed > 0);
  const txAlive = workingTx.length > 0;

  const summary = {
    checkedAt: nowIso,
    dryRun: DRY_RUN,
    routesUpdated: routesModified && afterJson !== beforeJson,
    wyAlive,
    wyPrimary: {
      key: routeKey(routes.wy.primary),
      passed: wyReport.primary.passed,
      total: wyReport.primary.total,
      avgMs: wyReport.primary.avgMs,
      details: wyReport.primary.details,
    },
    wyBackups: currentBackupResults.map((b) => ({
      key: routeKey(b.route),
      tlsOk: b.tlsOk,
      passed: b.passed,
      avgMs: b.avgMs,
    })),
    txAlive,
    txEndpoints: txResults.map((t) => ({
      key: routeKey(t.ep),
      tlsOk: t.tlsOk,
      passed: t.passed,
      total: t.total,
      avgMs: t.avgMs,
      details: t.details,
    })),
    txHealed,
  };

  console.log(JSON.stringify(summary, null, 2));
  if (STRICT && (!wyAlive || !txAlive)) {
    process.exit(1);
  }
}

main().catch((err) => {
  console.error('health-check fatal:', err);
  process.exit(1);
});
