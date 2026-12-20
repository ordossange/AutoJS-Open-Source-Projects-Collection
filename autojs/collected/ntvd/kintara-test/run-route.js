// Cycle through one or more recorded routes. Skip tiles that just died; spam-click to drive swings;
// rotate routes; track per-minute + lifetime stats; detect disconnects + stuck states.
const { chromium } = require('playwright');
const fs = require('fs');
const path = require('path');

const CDP_PORT = process.env.KINTARA_PORT || '9222';
const ROUTES_DIR = process.env.KINTARA_ROUTES_DIR || './routes';
const LEGACY_ROUTE_FILE = './route.json';
const STATS_FILE = process.env.KINTARA_STATS_FILE || './stats.json';

const LAPS_PER_ROUTE = 7;
const PER_TREE_TIMEOUT_MS = 10000;
const NO_HIT_TIMEOUT_MS = 3500;
const RESPAWN_TTL_MS = 30000;
const SPAM_SPEED_MS = [200, 167, 133];       // 5/s, 6/s, 7.5/s — picked randomly per tree
const CLICK_JITTER_PX = 2;
const SPAM_JITTER_MS = 25;                   // small variance around chosen speed
const MAX_WALK_WAIT_MS = 15000;              // upper bound: stop waiting after this no matter what
const IDLE_GIVEUP_MS = 1200;                 // if char has been idle this long with no harv_hit, give up
const POST_TREE_PAUSE_MS = [20, 80];         // [min, max] random pause between trees
const WS_SILENCE_WARN_MS = 20000;            // warn if WS goes quiet this long
const RECOVERY_TRIGGER_MS = 60000;           // if WS silent this long, reload + rejoin
const RECOVERY_QUEUE_TIMEOUT_MS = 600000;    // give up waiting for game per attempt
const LOADING_STUCK_MS = 60000;              // if "Loading game code" persists this long, hard reload
const RECOVERY_MAX_ATTEMPTS = 20;            // hard-reload at most this many times before giving up
const SERVER_RANGE = [3, 10];                // pick a random server in this range on each recovery attempt
const STUCK_WARN_MS = 120000;                // warn if no chop for this long
const STATS_REPORT_EVERY_MS = 60000;         // per-minute status line

const sleep = ms => new Promise(r => setTimeout(r, ms));
const randInt = (lo, hi) => Math.floor(lo + Math.random() * (hi - lo + 1));
const randRange = ([a, b]) => a + Math.random() * (b - a);

// ---- Load routes ----------------------------------------------------------
let routes = [];
if (!fs.existsSync(ROUTES_DIR)) {
  fs.mkdirSync(ROUTES_DIR, { recursive: true });
  // Migrate legacy single-route file
  if (fs.existsSync(LEGACY_ROUTE_FILE)) {
    const dst = path.join(ROUTES_DIR, 'default.json');
    fs.renameSync(LEGACY_ROUTE_FILE, dst);
    console.log(`Migrated ${LEGACY_ROUTE_FILE} -> ${dst}`);
  }
}
const routeFiles = fs.readdirSync(ROUTES_DIR).filter(f => f.endsWith('.json')).sort();
for (const f of routeFiles) {
  try {
    const trees = JSON.parse(fs.readFileSync(path.join(ROUTES_DIR, f), 'utf8'));
    if (Array.isArray(trees) && trees.length) {
      routes.push({ name: f.replace(/\.json$/, ''), file: f, trees });
    }
  } catch (e) { console.error(`Skipping ${f}: ${e.message}`); }
}
if (!routes.length) {
  console.error(`No routes in ${ROUTES_DIR}/. Run \`node record-route.js\` first.`);
  process.exit(1);
}
console.log(`Loaded ${routes.length} route(s): ${routes.map(r => `${r.name}(${r.trees.length})`).join(', ')}`);

const routeSave = (r) => fs.writeFileSync(path.join(ROUTES_DIR, r.file), JSON.stringify(r.trees, null, 2));

// ---- Stats ----------------------------------------------------------------
const blankStats = () => ({
  lifetime: { chopped: 0, skipped: 0, missed: 0 },
  perTile: {},                                       // tile -> { chopped, missed, skipped }
  perRoute: {},                                      // routeName -> { chopped, missed, skipped, laps }
  firstRun: new Date().toISOString(),
  lastRun: new Date().toISOString(),
});
let stats = blankStats();
try {
  const loaded = JSON.parse(fs.readFileSync(STATS_FILE, 'utf8'));
  stats = { ...blankStats(), ...loaded };
} catch {}
stats.lastRun = new Date().toISOString();
const saveStats = () => { try { fs.writeFileSync(STATS_FILE, JSON.stringify(stats, null, 2)); } catch {} };
const bumpTile = (tile, key) => {
  if (!tile) return;
  if (!stats.perTile[tile]) stats.perTile[tile] = { chopped: 0, missed: 0, skipped: 0 };
  stats.perTile[tile][key]++;
};
const bumpRoute = (routeName, key) => {
  if (!stats.perRoute[routeName]) stats.perRoute[routeName] = { chopped: 0, missed: 0, skipped: 0, laps: 0 };
  stats.perRoute[routeName][key]++;
};

// ---- Main -----------------------------------------------------------------
(async () => {
  const browser = await chromium.connectOverCDP(`http://localhost:${CDP_PORT}`);
  const ctx = browser.contexts()[0];
  const page = ctx.pages().find(p => p.url().includes('kintara.gg/play'));
  if (!page) { console.error('No /play tab'); process.exit(1); }
  const cdp = await ctx.newCDPSession(page);
  await cdp.send('Network.enable');

  // WS tracking
  const dead = new Map();
  let lastHarv = null;
  let lastWsFrame = Date.now();
  let lastGameReady = 0;                       // timestamp of last snap that included the world
  let warnedDisconnect = false;
  let inRecovery = false;
  let cameraReady = true;                      // false while we're waiting for user to re-pan camera

  // Listen for spacebar in the game window — signal that camera is back in place.
  await page.exposeFunction('__camReady', () => {
    if (cameraReady) return;
    cameraReady = true;
    console.log('[RECOVER] camera ready signal received — resuming.');
  });
  const camInstaller = `(() => {
    if (window.__camListenerInstalled) return;
    window.__camListenerInstalled = true;
    document.addEventListener('keydown', e => {
      if (e.code === 'Space' && window.__camReady) { e.preventDefault(); window.__camReady(); }
    }, true);
  })();`;
  await page.addInitScript(camInstaller);
  await page.evaluate(camInstaller).catch(() => {});

  const wearByTile = new Map();   // tile -> { h, hm, t }
  cdp.on('Network.webSocketFrameReceived', ({ response }) => {
    lastWsFrame = Date.now();
    if (warnedDisconnect) { console.log('  [WS] frames flowing again'); warnedDisconnect = false; }
    try {
      const d = JSON.parse(response.payloadData);
      if (d.t === 'snap' && d.res) lastGameReady = Date.now();
      if (d.t === 'res_evt' && d.evt === 'wear' && d.keys?.[0]) {
        wearByTile.set(d.keys[0], { h: d.h, hm: d.hm, t: Date.now() });
      }
      if (d.t === 'res_evt' && d.evt === 'clear') {
        const k = d.keys?.[0]; if (k) dead.set(k, Date.now());
      }
      if (d.t === 'res_evt' && d.evt === 'spawn' && d.kind === 'tree') {
        const k = d.keys?.[0]; if (k) dead.delete(k);
      }
    } catch {}
  });
  let charPos = null;
  cdp.on('Network.webSocketFrameSent', ({ response }) => {
    lastWsFrame = Date.now();
    try {
      const d = JSON.parse(response.payloadData);
      if (d.t === 'pos') charPos = { x: d.x, z: d.z, mov: !!d.mov };
      if (d.t === 'harv_hit') {
        const tile = d.keys?.[0]; if (tile) lastHarv = { tile, t: Date.now() };
      }
    } catch {}
  });

  // Session counters
  let sessionChopped = 0, sessionSkipped = 0, sessionMissed = 0;
  let lastMinuteChopped = 0;
  let lastChopAt = Date.now();
  const sessionStart = Date.now();

  // ---- Recovery: reload, click SERVER 4, wait for game ready. Retries on error screens. ----
  // Returns a coarse description of what screen is currently shown.
  const detectScreen = async () => {
    return await page.evaluate(() => {
      const t = (document.body.textContent || '').toUpperCase();
      if (t.includes('SOMETHING WENT WRONG') || t.includes('CONNECTION ERROR')) return 'error';
      if (t.includes('SELECT A SERVER') || t.includes('CHOOSE YOUR REALM')) return 'serverSelect';
      if (t.includes('YOU ARE IN QUEUE')) return 'queue';
      if (t.includes('LOADING GAME CODE')) return 'loading';
      return 'unknown';
    }).catch(() => 'unknown');
  };

  async function recover() {
    if (inRecovery) return;
    inRecovery = true;
    console.log(`\n[RECOVER] WS silent ${((Date.now() - lastWsFrame) / 1000).toFixed(0)}s — starting recovery.\n`);

    for (let attempt = 1; attempt <= RECOVERY_MAX_ATTEMPTS; attempt++) {
      const serverName = `SERVER ${randInt(SERVER_RANGE[0], SERVER_RANGE[1])}`;
      console.log(`[RECOVER] attempt ${attempt}/${RECOVERY_MAX_ATTEMPTS} — hard reload, will pick ${serverName}`);
      try {
        await page.reload({ waitUntil: 'domcontentloaded' });
      } catch (e) {
        console.log(`[RECOVER] reload err: ${e.message}`);
        await sleep(3000);
        continue;
      }

      // Phase 1: wait for server-select. Bail if loading hangs >LOADING_STUCK_MS or error appears.
      const phase1Start = Date.now();
      let screen = 'unknown';
      while (Date.now() - phase1Start < LOADING_STUCK_MS + 30000) {
        screen = await detectScreen();
        if (screen === 'serverSelect' || screen === 'error') break;
        if (screen === 'loading' && Date.now() - phase1Start > LOADING_STUCK_MS) {
          console.log(`[RECOVER] loading stuck >${LOADING_STUCK_MS / 1000}s — hard reload`);
          break;
        }
        await sleep(1500);
      }
      if (screen === 'error')      { console.log('[RECOVER] error screen — hard reload'); continue; }
      if (screen !== 'serverSelect') { console.log(`[RECOVER] never reached server-select (saw '${screen}') — retry`); continue; }

      // Phase 2: click the random server by walking up from the matching text node.
      console.log(`[RECOVER] clicking ${serverName}`);
      const clicked = await page.evaluate((name) => {
        const all = Array.from(document.querySelectorAll('body *'));
        const matches = all.filter(el => {
          const tx = (el.textContent || '').trim().toUpperCase();
          if (!tx.includes(name)) return false;
          return !Array.from(el.children).some(c => (c.textContent || '').trim().toUpperCase().includes(name));
        });
        const target = matches[0];
        if (!target) return false;
        let el = target;
        for (let i = 0; i < 6; i++) {
          const r = el.getBoundingClientRect();
          if (r.width > 50 && r.height > 30) { el.click(); return true; }
          if (!el.parentElement) break;
          el = el.parentElement;
        }
        target.click();
        return true;
      }, serverName).catch(() => false);
      if (!clicked) { console.log('[RECOVER] click failed — retry'); continue; }

      // Phase 3: wait in queue / join. Watch for error or game-ready.
      console.log(`[RECOVER] waiting for queue + join...`);
      const joinStart = Date.now();
      let joined = false, errored = false;
      while (Date.now() - joinStart < RECOVERY_QUEUE_TIMEOUT_MS) {
        if (lastGameReady > joinStart) { joined = true; break; }
        const sc = await detectScreen();
        if (sc === 'error') { errored = true; break; }
        await sleep(2000);
      }
      if (joined) {
        console.log(`[RECOVER] game ready. >>> Drag the camera to your chop position, then press SPACE in the game window. <<<`);
        cameraReady = false;
        while (!cameraReady) await sleep(500);
        inRecovery = false;
        lastWsFrame = Date.now();
        warnedDisconnect = false;
        return;
      }
      if (errored) { console.log('[RECOVER] error screen during queue — hard reload'); continue; }
      console.log(`[RECOVER] gave up waiting (${RECOVERY_QUEUE_TIMEOUT_MS / 1000}s) — retry`);
    }

    console.log(`[RECOVER] exhausted ${RECOVERY_MAX_ATTEMPTS} attempts. Pausing bot — manual intervention needed.`);
    inRecovery = false;       // unpause the loop; it'll just sit clicking into the void until you fix it
    lastWsFrame = Date.now(); // suppress repeated triggers
  }

  // Per-minute stats line + disconnect + stuck warnings (single interval, low overhead)
  setInterval(() => {
    const sessionMin = (Date.now() - sessionStart) / 60000;
    const diff = sessionChopped - lastMinuteChopped;
    lastMinuteChopped = sessionChopped;
    const tph = sessionMin > 0 ? (sessionChopped / sessionMin * 60).toFixed(0) : '0';
    const wsAge = Date.now() - lastWsFrame;
    const wsStatus = wsAge < WS_SILENCE_WARN_MS ? '✓' : `⚠ ${(wsAge/1000).toFixed(0)}s quiet`;
    const stuckAge = Date.now() - lastChopAt;
    const stuck = stuckAge > STUCK_WARN_MS ? ` STUCK ${(stuckAge/60000).toFixed(1)}m` : '';
    console.log(
      `[${sessionMin.toFixed(0)}m] last-min +${diff} | session ${sessionChopped} (~${tph}/hr) ` +
      `skip ${sessionSkipped} miss ${sessionMissed} | lifetime ${stats.lifetime.chopped} | WS ${wsStatus}${stuck}`
    );
    if (wsAge >= WS_SILENCE_WARN_MS && !warnedDisconnect) {
      console.log(`  [WS] no frames for ${(wsAge/1000).toFixed(0)}s — game may be disconnected or in queue.`);
      warnedDisconnect = true;
    }
    if (wsAge >= RECOVERY_TRIGGER_MS && !inRecovery) recover();
    saveStats();
  }, STATS_REPORT_EVERY_MS);

  // Ctrl+C: print summary, save stats, exit cleanly
  const finish = () => {
    saveStats();
    const sessionMin = ((Date.now() - sessionStart) / 60000).toFixed(1);
    console.log(`\n--- session ended after ${sessionMin}m ---`);
    console.log(`  chopped ${sessionChopped} | skipped ${sessionSkipped} | missed ${sessionMissed}`);
    console.log(`  lifetime ${stats.lifetime.chopped} chopped across all sessions`);
    process.exit(0);
  };
  process.on('SIGINT', finish);
  process.on('SIGTERM', finish);

  // ---- Run loop ---------------------------------------------------------
  let routeIdx = 0;
  let lapsOnCurrent = 0;
  let idx = 0;
  console.log(`Running from route '${routes[routeIdx].name}'. Ctrl+C for clean exit.\n`);

  while (true) {
    if (inRecovery) { await sleep(2000); continue; }

    const route = routes[routeIdx];
    const trees = route.trees;
    const t = trees[idx];
    const lap = `${route.name} #${idx + 1}/${trees.length}`;

    // Skip if tile is recently dead.
    if (t.tile) {
      const diedAt = dead.get(t.tile);
      if (diedAt) {
        const age = Date.now() - diedAt;
        if (age < RESPAWN_TTL_MS) {
          sessionSkipped++; stats.lifetime.skipped++;
          bumpTile(t.tile, 'skipped'); bumpRoute(route.name, 'skipped');
          console.log(`${lap} ${t.tile} skip (dead ${(age / 1000).toFixed(0)}s ago)`);
          advanceIdx();
          await sleep(150);
          continue;
        }
        dead.delete(t.tile);
      }
    }

    // Jittered click coordinates and label
    const cx = t.cx + randInt(-CLICK_JITTER_PX, CLICK_JITTER_PX);
    const cy = t.cy + randInt(-CLICK_JITTER_PX, CLICK_JITTER_PX);
    const label = t.tile || '?';
    console.log(`${lap} ${label} -> click(${cx},${cy})`);
    const clickT = Date.now();
    await page.mouse.click(cx, cy);

    // Phase 1: wait for harv_hit. While char is moving, keep waiting (don't blacklist trees
    // we never reached). Only give up after char has been idle for IDLE_GIVEUP_MS with no hit.
    let hitTile = null;
    let lastMovingAt = clickT;
    const hardDeadline = clickT + MAX_WALK_WAIT_MS;
    while (Date.now() < hardDeadline) {
      if (lastHarv && lastHarv.t > clickT) {
        hitTile = lastHarv.tile;
        if (!t.tile) {
          t.tile = hitTile;
          routeSave(route);
          console.log(`  ↑ tagged tile[${hitTile}]`);
        }
        break;
      }
      if (charPos && charPos.mov) lastMovingAt = Date.now();
      if (Date.now() - lastMovingAt > IDLE_GIVEUP_MS) break;  // char stopped, still no hit
      await sleep(80);
    }
    if (!hitTile) {
      sessionMissed++; stats.lifetime.missed++;
      bumpTile(t.tile, 'missed'); bumpRoute(route.name, 'missed');
      console.log(`  ✗ arrived but no tree`);
      advanceIdx();
      await sleep(randRange(POST_TREE_PAUSE_MS));
      continue;
    }

    // Phase 2: spam at the SAME jittered coords. Exit early when wear shows 1 HP left
    // (pipelining: tree's about to fall, start walking to the next tree now).
    const speedMs = SPAM_SPEED_MS[randInt(0, SPAM_SPEED_MS.length - 1)];
    const tileToWatch = hitTile;
    const chopDeadline = clickT + PER_TREE_TIMEOUT_MS;
    let pipelined = false;
    while (Date.now() < chopDeadline) {
      const at = dead.get(tileToWatch);
      if (at && at > clickT) break;
      const w = wearByTile.get(tileToWatch);
      if (w && w.t > clickT && w.h >= w.hm - 1) { pipelined = true; break; }
      await page.mouse.click(cx, cy);
      await sleep(speedMs + randInt(-SPAM_JITTER_MS, SPAM_JITTER_MS));
    }
    const at = dead.get(tileToWatch);
    if (at && at > clickT) {
      sessionChopped++; stats.lifetime.chopped++;
      bumpTile(hitTile, 'chopped'); bumpRoute(route.name, 'chopped');
      lastChopAt = Date.now();
      console.log(`  ✓ chopped (session ${sessionChopped})`);
    } else if (pipelined) {
      // Counted optimistically — the final swing was triggered server-side, clear arrives in a few ms
      sessionChopped++; stats.lifetime.chopped++;
      bumpTile(hitTile, 'chopped'); bumpRoute(route.name, 'chopped');
      lastChopAt = Date.now();
      console.log(`  ✓ pipelined (session ${sessionChopped})`);
    } else {
      sessionMissed++; stats.lifetime.missed++;
      bumpTile(hitTile, 'missed'); bumpRoute(route.name, 'missed');
      console.log(`  ✗ chop started but no clear`);
    }

    advanceIdx();
    // Skip the post-tree pause when we pipelined — point of the optimization
    if (!pipelined) await sleep(randRange(POST_TREE_PAUSE_MS));
  }

  function advanceIdx() {
    idx++;
    if (idx >= routes[routeIdx].trees.length) {
      idx = 0;
      lapsOnCurrent++;
      bumpRoute(routes[routeIdx].name, 'laps');
      if (routes.length > 1 && lapsOnCurrent >= LAPS_PER_ROUTE) {
        lapsOnCurrent = 0;
        routeIdx = (routeIdx + 1) % routes.length;
        console.log(`\n>>> Switching to route '${routes[routeIdx].name}' (${routes[routeIdx].trees.length} trees)\n`);
      }
    }
  }
})();
