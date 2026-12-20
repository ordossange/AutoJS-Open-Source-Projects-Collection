// Cooking bot. Two modes:
//   node cook.js record   → click each button in one cook cycle, press 'q' to save
//   node cook.js          → loop the saved clicks until raw fish runs out
//
// First click in the record sequence is usually the firepit itself (walk
// character near it before recording so the walk doesn't time out).

const { chromium } = require('playwright');
const fs = require('fs');

const CDP_PORT = process.env.KINTARA_PORT || '9222';
const COORDS_FILE = process.env.KINTARA_COOK_COORDS || './cook-coords.json';
const MODE = process.argv[2] === 'record' ? 'record' : 'run';

const SLEEP_BETWEEN_CLICKS_MS = 450;   // pause between buttons in one cycle
const CYCLE_TAIL_WAIT_MS = 3000;       // wait after last click for backpack update
const INVENTORY_TIMEOUT_MS = 8000;     // max time to wait for save-backpack POST after a cycle
const CLICK_JITTER_PX = 2;

const sleep = ms => new Promise(r => setTimeout(r, ms));
const randInt = (lo, hi) => Math.floor(lo + Math.random() * (hi - lo + 1));

(async () => {
  const browser = await chromium.connectOverCDP(`http://localhost:${CDP_PORT}`);
  const ctx = browser.contexts()[0];
  const page = ctx.pages().find(p => p.url().includes('kintara.gg/play'));
  if (!page) { console.error('No /play tab on port ' + CDP_PORT); process.exit(1); }
  console.log('Attached to', page.url());
  const cdp = await ctx.newCDPSession(page);
  await cdp.send('Network.enable');

  // ----- Inventory tracker -----
  let fishCount = null, cookedCount = null;
  let lastBackpackAt = 0;
  cdp.on('Network.requestWillBeSent', (params) => {
    try {
      const url = params.request?.url || '';
      if (!url.includes('/api/auth/save-backpack')) return;
      const body = params.request?.postData;
      if (!body) return;
      const parsed = JSON.parse(body);
      const r = parsed.resources || {};
      if (typeof r.fish === 'number') fishCount = r.fish;
      if (typeof r.cooked_fish_meat === 'number') cookedCount = r.cooked_fish_meat;
      lastBackpackAt = Date.now();
    } catch {}
  });

  // ============================================================================
  // RECORD MODE
  // ============================================================================
  if (MODE === 'record') {
    const captured = [];
    await page.exposeFunction('__cookClick', (x, y) => {
      captured.push({ x, y });
      console.log(`  [${captured.length}] (${x},${y})`);
    });
    let done = false;
    await page.exposeFunction('__cookDone', () => { done = true; });
    const installer = `(() => {
      if (window.__cookRecorderInstalled) return; window.__cookRecorderInstalled = true;
      document.addEventListener('mousedown', e => {
        if (window.__cookClick) window.__cookClick(Math.round(e.clientX), Math.round(e.clientY));
      }, true);
      document.addEventListener('keydown', e => {
        if (e.key === 'q' && window.__cookDone) { e.preventDefault(); window.__cookDone(); }
      }, true);
    })();`;
    await page.addInitScript(installer);
    await page.evaluate(installer).catch(() => {});

    console.log('\nRECORD MODE');
    console.log('Walk character near the firepit first if not already there.');
    console.log('Now click each button needed for ONE cook cycle in order.');
    console.log('Press "q" in the game window to save and exit.\n');
    while (!done) await sleep(200);

    if (!captured.length) { console.log('No clicks recorded — nothing to save.'); process.exit(0); }
    fs.writeFileSync(COORDS_FILE, JSON.stringify(captured, null, 2));
    console.log(`\nSaved ${captured.length} click coords to ${COORDS_FILE}.`);
    process.exit(0);
  }

  // ============================================================================
  // RUN MODE
  // ============================================================================
  let coords;
  try { coords = JSON.parse(fs.readFileSync(COORDS_FILE, 'utf8')); }
  catch (e) { console.error(`Can't load ${COORDS_FILE}. Run: node cook.js record`); process.exit(1); }
  if (!Array.isArray(coords) || !coords.length) { console.error('Coords file is empty.'); process.exit(1); }
  console.log(`Loaded ${coords.length} click coords. Cooking until raw fish runs out…`);

  const sessionStart = Date.now();
  let cycles = 0, cookedStart = null, fishStart = null;
  const printStats = () => {
    const m = ((Date.now() - sessionStart) / 60000).toFixed(1);
    const cookedDelta = cookedStart != null && cookedCount != null ? cookedCount - cookedStart : '?';
    const fishDelta   = fishStart   != null && fishCount   != null ? fishStart - fishCount    : '?';
    console.log(`\n[FINAL] ${m}m | cycles ${cycles} | cooked +${cookedDelta} | raw -${fishDelta} | raw=${fishCount} cooked=${cookedCount}`);
  };
  for (const sig of ['SIGINT', 'SIGTERM', 'SIGHUP']) process.on(sig, () => { printStats(); process.exit(0); });

  // Wait for an initial inventory reading so we know where we started.
  console.log('Waiting for first backpack update to read raw fish count…');
  const initDeadline = Date.now() + 30000;
  while (fishCount == null && Date.now() < initDeadline) await sleep(300);
  if (fishCount == null) console.log('(no backpack update yet — running anyway; will use the first one as the baseline)');
  else { fishStart = fishCount; cookedStart = cookedCount ?? 0; console.log(`Starting raw fish: ${fishCount}, cooked: ${cookedCount ?? '?'}`); }

  while (true) {
    if (fishCount === 0) { console.log('Raw fish hit 0 — done.'); break; }

    const beforeFish = fishCount;
    const cycleStartedAt = Date.now();

    for (const c of coords) {
      const x = c.x + randInt(-CLICK_JITTER_PX, CLICK_JITTER_PX);
      const y = c.y + randInt(-CLICK_JITTER_PX, CLICK_JITTER_PX);
      await page.mouse.click(x, y);
      await sleep(SLEEP_BETWEEN_CLICKS_MS);
    }
    cycles++;

    // Wait for the backpack POST that confirms the cycle landed.
    const waitDeadline = Date.now() + INVENTORY_TIMEOUT_MS;
    while (Date.now() < waitDeadline) {
      if (lastBackpackAt > cycleStartedAt && fishCount !== beforeFish) break;
      await sleep(200);
    }
    await sleep(CYCLE_TAIL_WAIT_MS - SLEEP_BETWEEN_CLICKS_MS);

    if (fishStart == null && fishCount != null) { fishStart = fishCount; cookedStart = cookedCount ?? 0; }
    if (cycles % 5 === 0) {
      const m = ((Date.now() - sessionStart) / 60000).toFixed(1);
      const cph = m > 0 ? (cycles / m * 60).toFixed(0) : '0';
      console.log(`[${m}m] cycles ${cycles} (~${cph}/hr) | raw ${fishCount ?? '?'} | cooked ${cookedCount ?? '?'}`);
    }
  }

  printStats();
  process.exit(0);
})();
