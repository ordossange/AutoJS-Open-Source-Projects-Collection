// Probe for fishing discovery.
// Run this, equip your rod, cast a few times, catch a few fish.
// It prints:
//   - all sent WS frames that look interesting (filters out high-frequency 'pos')
//   - all received WS frames except 'snap'/'pos' (which are spammy)
//   - any /api/auth/save-backpack POST bodies (shows resource keys + current counts)
//
// What to look for:
//   - The SENT frame when you click a water tile (likely { t: 'harv_hit', ... } or similar)
//   - The RECV frame when a fish appears in your inventory
//     (likely something like { t: 'res_evt', evt: 'catch'|'fish'|..., kind: 'fish'|... })
//   - The resource key for raw fish (e.g. 'fish', 'raw_fish') from save-backpack
//
// Copy the relevant frame shapes into vision-fish.js.
const { chromium } = require('playwright');
const CDP_PORT = process.env.KINTARA_PORT || '9222';

(async () => {
  const browser = await chromium.connectOverCDP(`http://localhost:${CDP_PORT}`);
  const ctx = browser.contexts()[0];
  const page = ctx.pages().find(p => p.url().includes('kintara.gg/play'));
  if (!page) { console.error('No /play tab on port ' + CDP_PORT); process.exit(1); }
  console.log('Attached to', page.url());
  const cdp = await ctx.newCDPSession(page);
  await cdp.send('Network.enable');

  const SUPPRESS_TYPES = new Set(['pos', 'snap', 'ping', 'pong']);
  const trunc = s => (s.length > 400 ? s.slice(0, 400) + '…' : s);
  // Heuristic: anything that mentions levels/xp/skills is interesting for the
  // level-tracking work, regardless of frame type. Print these prominently.
  const STAT_RE = /\b(xp|exp|lvl|level|skill|stat|tier|rank|fishing|cooking)\b/i;

  cdp.on('Network.webSocketFrameSent', ({ response }) => {
    const raw = response.payloadData || '';
    try {
      const d = JSON.parse(raw);
      const interesting = STAT_RE.test(raw);
      if (SUPPRESS_TYPES.has(d.t) && !interesting) return;
      console.log(`${interesting ? '*STAT* ' : ''}SENT t=${d.t}  ${trunc(raw)}`);
    } catch { /* binary frame, ignore */ }
  });

  cdp.on('Network.webSocketFrameReceived', ({ response }) => {
    const raw = response.payloadData || '';
    try {
      const d = JSON.parse(raw);
      const interesting = STAT_RE.test(raw);
      if (SUPPRESS_TYPES.has(d.t) && !interesting) return;
      const prefix = interesting ? '*STAT* ' : '';
      if (d.t === 'res_evt') console.log(`${prefix}RECV res_evt  evt=${d.evt}  kind=${d.kind ?? '-'}  keys=${JSON.stringify(d.keys ?? [])}  ${trunc(raw)}`);
      else console.log(`${prefix}RECV t=${d.t}  ${trunc(raw)}`);
    } catch { /* binary */ }
  });

  cdp.on('Network.requestWillBeSent', (params) => {
    try {
      const url = params.request?.url || '';
      const body = params.request?.postData;
      if (url.includes('/api/auth/save-backpack') && body) {
        const parsed = JSON.parse(body);
        console.log(`BACKPACK resources=${JSON.stringify(parsed.resources || {})}`);
        if (parsed.skills || parsed.stats || parsed.xp || parsed.levels) {
          console.log(`*STAT* BACKPACK extra: ${JSON.stringify({ skills: parsed.skills, stats: parsed.stats, xp: parsed.xp, levels: parsed.levels })}`);
        }
      }
      // Any OTHER POST that might carry stat/level data.
      if (body && /skill|level|xp|exp|stat/i.test(url + body) && !url.includes('save-backpack')) {
        console.log(`*STAT* HTTP ${params.request.method} ${url}  body=${body.slice(0, 300)}`);
      }
    } catch {}
  });

  console.log('\nProbe running. To find level/XP signals, do this in-game:');
  console.log('  1. Open your stats/skills panel briefly (it may fetch fresh data)');
  console.log('  2. Catch 1-2 fish (watch for *STAT* lines firing on catch)');
  console.log('  3. Click a firepit, click + a few times, click cook, wait for cook to finish');
  console.log('  4. Open stats again to see if it shows updated XP');
  console.log('Watch for any *STAT* prefixed lines — those mention xp/level/skill/etc.\nCtrl+C when done.\n');
  await new Promise(() => {});
})();
