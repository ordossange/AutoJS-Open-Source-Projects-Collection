// Vision-assisted auto-routing chopper.
// 1. Take screenshot, detect tree clusters.
// 2. Pick the smallest geographic area that contains TARGET_CLUSTER_SIZE+ trees.
// 3. Build a nearest-neighbor route through them.
// 4. Replay the route 2 laps using fast spam-click logic.
// 5. If trees/hr beats KEEP_LOOPING_TPH, keep looping the same route until reload.
// 6. Otherwise re-detect a new route.
// 7. Every 5 laps, skip one random tree (anti-detection variability).

const { chromium } = require('playwright');
const fs = require('fs');
const sharp = require('sharp');

const CDP_PORT = process.env.KINTARA_PORT || '9222';
const STATS_FILE = process.env.KINTARA_STATS_FILE || './stats-vision-auto.json';
const TOOL_COORDS_FILE = process.env.KINTARA_TOOL_COORDS || './tools-coords.json';

// Axe slot coord (loaded from tools-coords.json via record-tools.js). If
// missing, bot assumes axe is already equipped manually.
let AXE_EQUIP = null;
try {
  const tools = JSON.parse(fs.readFileSync(TOOL_COORDS_FILE, 'utf8'));
  if (tools.axe) AXE_EQUIP = { x: tools.axe.x, y: tools.axe.y };
} catch {}

// ---- Vision config -----------------------------------------------------------
const TARGETS = [
  { rgb: [21, 99, 11],  tol: 12 },
  { rgb: [33, 126, 23], tol: 10 },
];
// Water targets (lifted from vision-fish.js). Used to skip trees on the far side of rivers.
const WATER_TARGETS = [
  { rgb: [48, 89, 156],   tol: 15 },
  { rgb: [52, 112, 157],  tol: 15 },
  { rgb: [107, 137, 184], tol: 15 },
];
const ERODE_ITERATIONS = 1;             // was 2 — 2 was killing small canopies entirely. 1 still separates adjacent trees.
const MIN_CLUSTER_PX = 15;           // restored — original value that detected 100+ trees historically
const MAX_CLUSTER_PX = 10000;
const EXCLUDE_TOP_PX = 120;
const EXCLUDE_BOTTOM_FRAC = 0.30;
const EXCLUDE_MINIMAP_WH = 380;
const DOWNSCALE = 2;                     // process at 1/N resolution; 2 cuts CPU ~4x

// ---- Routing config ---------------------------------------------------------
const TARGET_CLUSTER_SIZE = 40;
const LAPS_PER_RECORDING = 2;
const KEEP_LOOPING_TPH = 1500;
const BAIL_TPH = 800;                    // below this, bail mid-lap and re-detect
const BAIL_AFTER_N_TREES = 10;           // wait this many trees before evaluating bail conditions
const BAIL_MISS_RATIO = 2.0;             // bail when misses > this * chops (2x is much more tolerant than 1:1)
const REDETECT_EVERY_N_TREES = 15;       // mid-route re-screenshot to refresh tree positions
const SKIP_EVERY_N_LAPS = 5;

// ---- Chop config -----------------------------------------------------------
const CLICK_JITTER_PX = 2;            // tighter — small jitter, less chance of falling off a small hitbox
const SPAM_SPEED_MS = [200, 167, 133];
const SPAM_JITTER_MS = 25;
const POST_TREE_PAUSE_MS = [20, 80];
const PER_TREE_TIMEOUT_MS = 10000;
const MAX_WALK_WAIT_MS = 15000;
const IDLE_GIVEUP_MS = 2000;          // give the game more time after character stops to fire harv_hit
const WEAR_STALL_MS = 2500;           // tolerate network lag between swings

// ---- Recovery config -------------------------------------------------------
const RECOVERY_TRIGGER_MS = 60000;       // WS silent this long -> reload + rejoin
const RECOVERY_QUEUE_TIMEOUT_MS = 600000;
const LOADING_STUCK_MS = 60000;
const RECOVERY_MAX_ATTEMPTS = 20;

// ---- Inventory config ------------------------------------------------------
const WOOD_THRESHOLD = parseInt(process.env.KINTARA_WOOD_THRESHOLD || '19000', 10);
const WOOD_RESUME_DELTA = 1000;          // auto-resume if wood drops at least this much below threshold

// Exit after this many session chops (0 = run forever). Used by the
// orchestrator to advance phases.
// vision-auto runs FOREVER by default. Only KINTARA_WOOD_TARGET (env) makes it exit on a target.
// grind-all.sh sets this env var explicitly when running its wood phase.
const WOOD_TARGET = parseInt(process.env.KINTARA_WOOD_TARGET || '0', 10);
if (WOOD_TARGET > 0) console.log(`Grind target: gain ${WOOD_TARGET} wood this session before exit.`);

// ---- Manual route capture --------------------------------------------------
const MANUAL_ROUTE_TARGET = 40;          // user must hit this many tree clicks to arm a manual route
const MANUAL_IDLE_TIMEOUT_MS = 20000;    // if user stops clicking for this long, decide (arm if 40+, else resume vision)
const MANUAL_CAPTURE_MIN_CLICKS = 2;     // require this many clicks within window before pausing (avoid false positives)
const MANUAL_CAPTURE_WINDOW_MS = 2000;

const sleep = ms => new Promise(r => setTimeout(r, ms));
const randInt = (lo, hi) => Math.floor(lo + Math.random() * (hi - lo + 1));
const randRange = ([a, b]) => a + Math.random() * (b - a);

// ---- Stats ----------------------------------------------------------------
let stats = { lifetime: { chopped: 0, missed: 0, routes: 0 }, firstRun: new Date().toISOString(), lastRun: new Date().toISOString() };
try { stats = { ...stats, ...JSON.parse(fs.readFileSync(STATS_FILE, 'utf8')) }; } catch {}
stats.lastRun = new Date().toISOString();
const saveStats = () => { try { fs.writeFileSync(STATS_FILE, JSON.stringify(stats, null, 2)); } catch {} };

// ---- Detection -------------------------------------------------------------
async function detectClusters(page) {
  // JPEG is ~3-5x faster to encode than PNG and our color tolerance absorbs the lossy compression.
  const shot = await page.screenshot({ type: 'jpeg', quality: 80 });
  const meta = await sharp(shot).metadata();
  const origW = meta.width, origH = meta.height;
  const dpr = origW > 1500 ? 2 : 1;
  // Downsize for processing.
  let pipeline = sharp(shot);
  if (DOWNSCALE > 1) pipeline = pipeline.resize(Math.floor(origW / DOWNSCALE), Math.floor(origH / DOWNSCALE), { kernel: 'nearest' });
  const { data, info } = await pipeline.raw().toBuffer({ resolveWithObject: true });
  const W = info.width, H = info.height;
  const channels = info.channels;

  const mask = new Uint8Array(W * H);
  const waterMask = new Uint8Array(W * H);
  const yTop = Math.floor(EXCLUDE_TOP_PX / DOWNSCALE), yBot = Math.floor(H * (1 - EXCLUDE_BOTTOM_FRAC));
  const miniXStart = W - Math.floor(EXCLUDE_MINIMAP_WH / DOWNSCALE), miniYEnd = Math.floor(EXCLUDE_MINIMAP_WH / DOWNSCALE);
  const minPx = Math.max(2, Math.floor(MIN_CLUSTER_PX / (DOWNSCALE * DOWNSCALE)));
  const maxPx = Math.floor(MAX_CLUSTER_PX / (DOWNSCALE * DOWNSCALE));
  for (let y = yTop; y < yBot; y++) {
    for (let x = 0; x < W; x++) {
      if (x >= miniXStart && y < miniYEnd) continue;
      const i = (y * W + x) * channels;
      const r = data[i], g = data[i + 1], b = data[i + 2];
      for (const t of TARGETS) {
        if (Math.abs(r - t.rgb[0]) <= t.tol && Math.abs(g - t.rgb[1]) <= t.tol && Math.abs(b - t.rgb[2]) <= t.tol) {
          mask[y * W + x] = 1;
          break;
        }
      }
      for (const t of WATER_TARGETS) {
        if (Math.abs(r - t.rgb[0]) <= t.tol && Math.abs(g - t.rgb[1]) <= t.tol && Math.abs(b - t.rgb[2]) <= t.tol) {
          waterMask[y * W + x] = 1;
          break;
        }
      }
    }
  }
  let eroded = mask;
  for (let iter = 0; iter < ERODE_ITERATIONS; iter++) {
    const next = new Uint8Array(W * H);
    // Restrict erosion to the gameplay region only (huge CPU saver).
    for (let y = Math.max(yTop, 1); y < Math.min(yBot, H - 1); y++) {
      for (let x = 1; x < W - 1; x++) {
        if (!eroded[y * W + x]) continue;
        let all = true;
        for (let dy = -1; dy <= 1 && all; dy++) {
          for (let dx = -1; dx <= 1 && all; dx++) {
            if (!eroded[(y + dy) * W + (x + dx)]) all = false;
          }
        }
        if (all) next[y * W + x] = 1;
      }
    }
    eroded = next;
  }
  const visited = new Uint8Array(W * H);
  const clusters = [];
  const sx = new Int32Array(W * H), sy = new Int32Array(W * H);
  // Same restriction on flood-fill.
  for (let y = yTop; y < yBot; y++) {
    for (let x = 0; x < W; x++) {
      const idx = y * W + x;
      if (!eroded[idx] || visited[idx]) continue;
      let top = 0;
      sx[top] = x; sy[top] = y; top++;
      visited[idx] = 1;
      let sumX = 0, sumY = 0, count = 0, maxY = y;
      while (top > 0) {
        top--;
        const cx = sx[top], cy = sy[top];
        sumX += cx; sumY += cy; count++;
        if (cy > maxY) maxY = cy;
        const nb = [[1,0],[-1,0],[0,1],[0,-1]];
        for (const [dx, dy] of nb) {
          const nx = cx + dx, ny = cy + dy;
          if (nx < 0 || ny < 0 || nx >= W || ny >= H) continue;
          const nidx = ny * W + nx;
          if (visited[nidx] || !eroded[nidx]) continue;
          visited[nidx] = 1;
          sx[top] = nx; sy[top] = ny; top++;
        }
      }
      if (count >= minPx && count <= maxPx) {
        // Scale coords back to ORIGINAL (device-pixel) space so click conversion still divides by dpr.
        clusters.push({
          cx: Math.round(sumX / count) * DOWNSCALE,
          cy: maxY * DOWNSCALE,
          size: count * DOWNSCALE * DOWNSCALE,
        });
      }
    }
  }
  // Return ORIGINAL-resolution dimensions so downstream code (clip-to-screen, dpr conversion) still works.
  return { clusters, W: origW, H: origH, dpr, waterMask, maskW: W, maskH: H };
}

// Pick the smallest geographic area containing TARGET+ clusters. Returns a route ordered by NN-TSP.
// Returns true if a straight line from (x0,y0) to (x1,y1) crosses any pixel marked in waterMask.
// Coords are in ORIGINAL device space; mask is at downscaled (W=maskW, H=maskH).
function pathCrossesWater(waterMask, maskW, maskH, x0, y0, x1, y1, downscale) {
  if (!waterMask) return false;
  const sx = x0 / downscale, sy = y0 / downscale, ex = x1 / downscale, ey = y1 / downscale;
  const dx = ex - sx, dy = ey - sy;
  const dist = Math.hypot(dx, dy);
  if (dist < 1) return false;
  const stepPx = 3;
  const steps = Math.max(1, Math.floor(dist / stepPx));
  for (let i = 1; i < steps; i++) {  // skip endpoints (they're trees themselves)
    const t = i / steps;
    const px = Math.round(sx + dx * t);
    const py = Math.round(sy + dy * t);
    if (px < 0 || py < 0 || px >= maskW || py >= maskH) continue;
    if (waterMask[py * maskW + px]) return true;
  }
  return false;
}

function buildRoute(detection, target) {
  const { clusters, W, H, dpr, waterMask, maskW, maskH } = detection;
  if (!clusters.length) return null;

  // For each cluster, find its (target) nearest neighbors and the radius needed.
  // Pick the cluster whose target-neighborhood has the smallest radius (densest).
  let best = null;
  for (const seed of clusters) {
    const distances = clusters.map(c => Math.hypot(c.cx - seed.cx, c.cy - seed.cy)).sort((a, b) => a - b);
    const radius = distances[Math.min(target - 1, distances.length - 1)];
    if (!best || radius < best.radius) best = { seed, radius };
  }

  // Gather clusters within 1.5× the target-radius — include extras if they're convenient.
  const expansionRadius = best.radius * 1.5;
  const maxGroupSize = Math.floor(target * 1.5);
  const inRange = clusters
    .map(c => ({ c, d: Math.hypot(c.cx - best.seed.cx, c.cy - best.seed.cy) }))
    .filter(({ d }) => d <= expansionRadius)
    .sort((a, b) => a.d - b.d)
    .slice(0, maxGroupSize)
    .map(x => x.c);

  // Filter out trees on the far side of water — line from seed to tree crosses a water pixel.
  const reachable = inRange.filter(c =>
    !pathCrossesWater(waterMask, maskW, maskH, best.seed.cx, best.seed.cy, c.cx, c.cy, DOWNSCALE)
  );
  const blockedCount = inRange.length - reachable.length;
  if (blockedCount > 0) console.log(`  filtered ${blockedCount} trees blocked by water`);
  const group = reachable;

  // Nearest-neighbor TSP starting from the seed.
  const remaining = group.slice();
  const route = [];
  let cur = best.seed;
  // Remove seed from remaining first
  const seedIdx = remaining.indexOf(best.seed);
  if (seedIdx >= 0) remaining.splice(seedIdx, 1);
  route.push(best.seed);
  while (remaining.length) {
    let bi = 0, bd = Infinity;
    for (let i = 0; i < remaining.length; i++) {
      const d = Math.hypot(remaining[i].cx - cur.cx, remaining[i].cy - cur.cy);
      if (d < bd) { bd = d; bi = i; }
    }
    cur = remaining.splice(bi, 1)[0];
    route.push(cur);
  }
  return { route, W, H, dpr, density: best.radius };
}

// ---- Main ------------------------------------------------------------------
(async () => {
  const browser = await chromium.connectOverCDP(`http://localhost:${CDP_PORT}`);
  const ctx = browser.contexts()[0];
  const page = ctx.pages().find(p => p.url().includes('kintara.gg/play'));
  if (!page) { console.error('No /play tab'); process.exit(1); }
  console.log('Attached.');
  const cdp = await ctx.newCDPSession(page);
  await cdp.send('Network.enable');

  let charMov = false;
  let lastHarv = null;
  let lastWsFrame = Date.now();
  let lastGameReady = 0;
  let inRecovery = false;
  let needsAxeEquip = true;   // set to true on startup + after every recovery
  const dead = new Map();
  const wearByTile = new Map();
  cdp.on('Network.webSocketFrameSent', ({ response }) => {
    lastWsFrame = Date.now();
    try {
      const d = JSON.parse(response.payloadData);
      if (d.t === 'pos') charMov = !!d.mov;
      if (d.t === 'harv_hit') {
        const tile = d.keys?.[0]; if (tile) lastHarv = { tile, t: Date.now() };
      }
    } catch {}
  });
  cdp.on('Network.webSocketFrameReceived', ({ response }) => {
    lastWsFrame = Date.now();
    try {
      const d = JSON.parse(response.payloadData);
      if (d.t === 'snap' && d.res) lastGameReady = Date.now();
      if (d.t === 'res_evt' && d.evt === 'clear') {
        const k = d.keys?.[0]; if (k) dead.set(k, Date.now());
      }
      if (d.t === 'res_evt' && d.evt === 'wear' && d.keys?.[0]) {
        wearByTile.set(d.keys[0], Date.now());
      }
    } catch {}
  });

  // Inventory tracker: listen for save-backpack POSTs containing resource counts.
  let woodCount = 0;
  let woodAtStart = 0;             // baseline wood at first save-backpack — for gain-based grind target
  let inventoryFull = false;
  cdp.on('Network.requestWillBeSent', (params) => {
    try {
      const url = params.request?.url || '';
      if (!url.includes('/api/auth/save-backpack')) return;
      const body = params.request?.postData;
      if (!body) return;
      const parsed = JSON.parse(body);
      const w = parsed.resources?.wood;
      if (typeof w !== 'number') return;
      const firstReading = woodCount === 0 && w > 0;
      woodCount = w;
      if (firstReading) {
        woodAtStart = w;
        console.log(`[INV] tracker online — current wood: ${w} (session baseline)`);
      }
      if (!inventoryFull && w >= WOOD_THRESHOLD) {
        inventoryFull = true;
        console.log(`\n>>> WOOD AT ${w} >= ${WOOD_THRESHOLD} — PAUSING. List items manually, then press SPACE in the game window to resume.\n`);
      }
      if (inventoryFull && w <= WOOD_THRESHOLD - WOOD_RESUME_DELTA) {
        inventoryFull = false;
        console.log(`[INV] wood dropped to ${w} (below ${WOOD_THRESHOLD - WOOD_RESUME_DELTA}) — auto-resuming.`);
      }
    } catch {}
  });
  // Periodic wood-count log every 10 minutes.
  setInterval(() => console.log(`[INV] wood: ${woodCount}`), 10 * 60 * 1000);

  // Manual-route capture: any user click pauses the bot. Buffer all user-clicked trees.
  // After MANUAL_IDLE_TIMEOUT_MS without a new user click, decide:
  //   - >= 40 confirmed tree clicks → arm as the active route, resume bot with it
  //   - <  40                       → discard, resume normal vision routing
  let lastBotClick = null;            // {cx, cy, t} — set by chopOne before each bot click
  let userClickBuf = [];              // [{cx, cy, tile, t}]
  let lastUserClickAt = 0;
  let inUserCapture = false;          // bot pauses while true
  let armedManualRoute = null;

  // Pre-capture buffer: collect candidate user clicks. Only enter capture mode after
  // MANUAL_CAPTURE_MIN_CLICKS within MANUAL_CAPTURE_WINDOW_MS, so a single stray
  // mousedown doesn't falsely pause the bot.
  let pendingClicks = [];
  await page.exposeFunction('__manualClick', (cx, cy) => {
    // Ignore bot's own clicks (widened window: 1500ms, 15px tolerance).
    if (lastBotClick && Date.now() - lastBotClick.t < 1500
        && Math.abs(cx - lastBotClick.cx) < 15 && Math.abs(cy - lastBotClick.cy) < 15) return;
    const now = Date.now();
    if (inUserCapture) {
      lastUserClickAt = now;
      userClickBuf.push({ cx, cy, t: now, tile: null });
      return;
    }
    // Pre-capture: collect, expire old, decide when we hit the threshold.
    pendingClicks.push({ cx, cy, t: now });
    pendingClicks = pendingClicks.filter(c => now - c.t <= MANUAL_CAPTURE_WINDOW_MS);
    if (pendingClicks.length >= MANUAL_CAPTURE_MIN_CLICKS) {
      inUserCapture = true;
      lastUserClickAt = now;
      userClickBuf = pendingClicks.map(c => ({ cx: c.cx, cy: c.cy, t: c.t, tile: null }));
      pendingClicks = [];
      console.log(`\n[MANUAL] ${MANUAL_CAPTURE_MIN_CLICKS} user clicks within ${MANUAL_CAPTURE_WINDOW_MS}ms — bot paused, listening for more.`);
    }
  });
  const manualInstaller = `(() => {
    if (window.__manualClickInstalled) return; window.__manualClickInstalled = true;
    document.addEventListener('mousedown', e => {
      if (window.__manualClick) window.__manualClick(Math.round(e.clientX), Math.round(e.clientY));
    }, true);
  })();`;
  await page.addInitScript(manualInstaller);
  await page.evaluate(manualInstaller).catch(() => {});

  // Tag each harv_hit with the most recent unpaired user click so we know it was a tree.
  cdp.on('Network.webSocketFrameSent', ({ response }) => {
    try {
      const d = JSON.parse(response.payloadData);
      if (d.t !== 'harv_hit') return;
      const tile = d.keys?.[0];
      if (!tile) return;
      for (let i = userClickBuf.length - 1; i >= 0; i--) {
        const c = userClickBuf[i];
        if (c.tile) continue;
        if (Date.now() - c.t > 5000) break;
        if (userClickBuf.some(x => x.tile === tile)) return;
        c.tile = tile;
        const tagged = userClickBuf.filter(x => x.tile).length;
        console.log(`[MANUAL] tile[${tile}] (${tagged}/${MANUAL_ROUTE_TARGET})`);
        return;
      }
    } catch {}
  });

  // Watcher: every second while in user-capture mode, check the idle window.
  setInterval(() => {
    if (!inUserCapture) return;
    if (Date.now() - lastUserClickAt < MANUAL_IDLE_TIMEOUT_MS) return;
    const tagged = userClickBuf.filter(c => c.tile);
    if (tagged.length >= MANUAL_ROUTE_TARGET) {
      const dpr = 2;
      armedManualRoute = {
        route: tagged.map(c => ({ cx: c.cx * dpr, cy: c.cy * dpr, size: 1 })),
        dpr,
      };
      console.log(`\n>>> MANUAL ROUTE ARMED with ${tagged.length} trees — bot resuming with this route until recovery.\n`);
    } else {
      console.log(`\n[MANUAL] only ${tagged.length} tree clicks in capture (need ${MANUAL_ROUTE_TARGET}) — resuming normal vision routing.\n`);
    }
    inUserCapture = false;
    userClickBuf = [];
  }, 1000);

  // SPACE key in the game window also clears the pause (in case auto-resume didn't trigger).
  await page.exposeFunction('__resumeFromInventory', () => {
    if (inventoryFull) {
      inventoryFull = false;
      console.log('[INV] manual resume via SPACE');
    }
  });
  const inventoryInstaller = `(() => {
    if (window.__invListenerInstalled) return; window.__invListenerInstalled = true;
    document.addEventListener('keydown', e => {
      if (e.code === 'Space' && window.__resumeFromInventory) { e.preventDefault(); window.__resumeFromInventory(); }
    }, true);
  })();`;
  await page.addInitScript(inventoryInstaller);
  await page.evaluate(inventoryInstaller).catch(() => {});

  // ---- Recovery: reload, smart-pick server, wait for game ready ----------
  const detectScreen = async () => {
    return await page.evaluate(() => {
      const t = (document.body.textContent || '').toUpperCase();
      if (t.includes('SOMETHING WENT WRONG') || t.includes('CONNECTION ERROR') || t.includes('COULD NOT')) return 'error';
      if (t.includes('SELECT A SERVER') || t.includes('CHOOSE YOUR REALM')) return 'serverSelect';
      if (t.includes('YOU ARE IN QUEUE')) return 'queue';
      if (t.includes('LOADING GAME CODE')) return 'loading';
      return 'unknown';
    }).catch(() => 'unknown');
  };

  // Scroll the server list to the bottom so virtual-rendered items hydrate into the DOM.
  const scrollServerList = () => page.evaluate(async () => {
    // Find the scrollable element by walking from a known SERVER row upward.
    const all = Array.from(document.querySelectorAll('body *'));
    const aServer = all.find(el => /SERVER \d+/.test((el.textContent || '')) && el.children.length === 0);
    if (!aServer) return false;
    let scroller = aServer;
    while (scroller && scroller !== document.body) {
      const cs = getComputedStyle(scroller);
      if ((cs.overflowY === 'auto' || cs.overflowY === 'scroll') && scroller.scrollHeight > scroller.clientHeight) break;
      scroller = scroller.parentElement;
    }
    if (!scroller || scroller === document.body) return false;
    // Scroll in small steps so virtual lists render each chunk.
    const max = scroller.scrollHeight;
    for (let y = 0; y < max; y += 300) {
      scroller.scrollTop = y;
      await new Promise(r => setTimeout(r, 80));
    }
    scroller.scrollTop = 0; // back to top for the picker
    await new Promise(r => setTimeout(r, 200));
    return true;
  }).catch(() => false);

  // Find server cards by their STATUS text (unambiguous), pick best, click. Returns chosen info.
  const pickBestServer = () => page.evaluate(() => {
    const all = Array.from(document.querySelectorAll('body *'));
    const skipStatuses = ['MEMBERS ONLY', 'REQUIRES LEVEL'];
    const candidates = [];
    // Permissive regexes: tolerate any separator chars (·, dash, space) between phrases.
    const reOpen = /OPEN[^]{0,5}JOIN INSTANTLY/;
    const reQueueOpens = /QUEUE OPENS/;
    const reQueued = /(\d+)\s*IN QUEUE/;
    for (const el of all) {
      const text = (el.textContent || '').toUpperCase().trim();
      if (!text) continue;
      if (skipStatuses.some(s => text.includes(s))) continue;
      let category = null, queueNum = null;
      if (reOpen.test(text)) category = 'open';
      else if (reQueueOpens.test(text)) category = 'queue_opens';
      else { const m = text.match(reQueued); if (m) { category = 'queued'; queueNum = parseInt(m[1]); } }
      if (!category) continue;
      const childHasSame = Array.from(el.children).some(c => {
        const ct = (c.textContent || '').toUpperCase();
        const matches =
          (category === 'open' && reOpen.test(ct)) ||
          (category === 'queue_opens' && reQueueOpens.test(ct)) ||
          (category === 'queued' && reQueued.test(ct));
        return matches && (c.textContent || '').length < (el.textContent || '').length;
      });
      if (childHasSame) continue;
      candidates.push({ el, category, queueNum });
    }
    if (!candidates.length) return null;
    const order = { open: 0, queue_opens: 1, queued: 2 };
    candidates.sort((a, b) => {
      if (order[a.category] !== order[b.category]) return order[a.category] - order[b.category];
      if (a.category === 'queued') return (a.queueNum ?? 9999) - (b.queueNum ?? 9999);
      return 0;
    });
    const best = candidates[0];
    // Walk UP from the status element to find the card (ancestor containing both status + "SERVER N").
    let card = best.el;
    for (let i = 0; i < 8; i++) {
      if (/SERVER \d+/i.test(card.textContent || '') && !/MEMBERS ONLY|REQUIRES LEVEL/i.test(card.textContent || '')) break;
      if (!card.parentElement) break;
      card = card.parentElement;
    }
    const nameMatch = (card.textContent || '').match(/SERVER (\d+)/i);
    const name = nameMatch ? `SERVER ${nameMatch[1]}` : '?';
    // Ensure the card is on screen before clicking (in case it was off-viewport).
    card.scrollIntoView({ block: 'center' });
    card.click();
    return { name, category: best.category, queueNum: best.queueNum };
  }).catch(() => null);

  async function recover() {
    if (inRecovery) return;
    inRecovery = true;
    console.log(`\n[RECOVER] WS silent ${((Date.now() - lastWsFrame) / 1000).toFixed(0)}s — starting recovery.`);
    for (let attempt = 1; attempt <= RECOVERY_MAX_ATTEMPTS; attempt++) {
      console.log(`[RECOVER] attempt ${attempt}/${RECOVERY_MAX_ATTEMPTS} — hard reload`);
      try { await page.reload({ waitUntil: 'domcontentloaded' }); }
      catch (e) { console.log(`[RECOVER] reload err: ${e.message}`); await sleep(3000); continue; }

      // Wait for server-select. Bail if loading hangs or error appears.
      const phase1Start = Date.now();
      let screen = 'unknown';
      while (Date.now() - phase1Start < LOADING_STUCK_MS + 30000) {
        screen = await detectScreen();
        if (screen === 'serverSelect' || screen === 'error') break;
        if (screen === 'loading' && Date.now() - phase1Start > LOADING_STUCK_MS) {
          console.log(`[RECOVER] loading stuck >${LOADING_STUCK_MS / 1000}s — hard reload`); break;
        }
        await sleep(1500);
      }
      if (screen === 'error')        { console.log('[RECOVER] error screen — hard reload'); continue; }
      if (screen !== 'serverSelect') { console.log(`[RECOVER] never reached server-select (saw '${screen}') — retry`); continue; }

      // The header may appear before server cards populate. Wait for actual server status text.
      console.log('[RECOVER] server-select header up. Waiting for server cards to render...');
      const cardsAppeared = await (async () => {
        const cardsDeadline = Date.now() + 30000;
        while (Date.now() < cardsDeadline) {
          const has = await page.evaluate(() => {
            const t = (document.body.textContent || '').toUpperCase();
            return /OPEN[^]{0,5}JOIN INSTANTLY/.test(t) || /QUEUE OPENS/.test(t) || /\d+\s*IN QUEUE/.test(t);
          }).catch(() => false);
          if (has) return true;
          await sleep(1000);
        }
        return false;
      })();
      if (!cardsAppeared) { console.log('[RECOVER] no server cards appeared in 30s — hard reload'); continue; }

      // Scroll the server list so all virtual-rendered cards are in DOM before picking.
      await scrollServerList();
      const picked = await pickBestServer();
      if (!picked) { console.log('[RECOVER] could not pick a server — retry'); continue; }
      console.log(`[RECOVER] picked ${picked.name} (open=${picked.isOpen} full=${picked.isFull} queue=${picked.queue})`);

      // Wait for game ready or error.
      const joinStart = Date.now();
      let joined = false, errored = false;
      while (Date.now() - joinStart < RECOVERY_QUEUE_TIMEOUT_MS) {
        if (lastGameReady > joinStart) { joined = true; break; }
        const sc = await detectScreen();
        if (sc === 'error') { errored = true; break; }
        await sleep(2000);
      }
      if (joined) {
        console.log(`[RECOVER] game ready. Resuming.\n`);
        inRecovery = false;
        lastWsFrame = Date.now();
        armedManualRoute = null;
        userClickBuf = [];
        needsAxeEquip = true;   // game reload likely un-equipped axe
        return;
      }
      if (errored) { console.log('[RECOVER] error during queue — hard reload'); continue; }
      console.log(`[RECOVER] queue timeout — retry`);
    }
    console.log(`[RECOVER] exhausted ${RECOVERY_MAX_ATTEMPTS} attempts. Pausing.`);
    inRecovery = false;
    lastWsFrame = Date.now();
  }

  // WS silence watcher
  setInterval(() => {
    if (!inRecovery && Date.now() - lastWsFrame > RECOVERY_TRIGGER_MS) recover();
  }, 5000);

  let sessionChopped = 0, sessionMissed = 0;
  let lapsCompleted = 0;
  let lastMinChopped = 0;
  setInterval(() => {
    const m = (Date.now() - sessionStart) / 60000;
    const sessionTph = m > 0 ? (sessionChopped / m * 60).toFixed(0) : '0';
    const minDelta = sessionChopped - lastMinChopped;
    const recentTph = (minDelta * 60).toFixed(0);     // pace based on the just-elapsed minute
    lastMinChopped = sessionChopped;
    console.log(`[${m.toFixed(0)}m] chopped ${sessionChopped} | last-min +${minDelta} (~${recentTph}/hr) | session avg ~${sessionTph}/hr | miss ${sessionMissed} | wood ${woodCount} | lifetime ${stats.lifetime.chopped}`);
    saveStats();
  }, 60000);

  const sessionStart = Date.now();
  process.on('SIGINT', () => { saveStats(); console.log(`\nchopped ${sessionChopped} | missed ${sessionMissed}`); process.exit(0); });

  async function equipAxeIfNeeded() {
    if (!needsAxeEquip) return;
    if (!AXE_EQUIP) { console.log(`[AXE] no tools-coords.json axe entry — assuming equipped manually`); needsAxeEquip = false; return; }
    console.log(`[AXE] clicking axe slot at (${AXE_EQUIP.x},${AXE_EQUIP.y})`);
    await page.mouse.click(AXE_EQUIP.x, AXE_EQUIP.y);
    await sleep(400);
    needsAxeEquip = false;
  }

  const VERBOSE = process.env.KINTARA_VERBOSE === '1';
  async function chopOne(target, dpr) {
    const jx = randInt(-CLICK_JITTER_PX, CLICK_JITTER_PX);
    const jy = randInt(-CLICK_JITTER_PX, CLICK_JITTER_PX);
    const cssX = Math.round(target.cx / dpr) + jx;
    const cssY = Math.round(target.cy / dpr) + jy;
    const clickT = Date.now();
    lastBotClick = { cx: cssX, cy: cssY, t: clickT };
    if (VERBOSE) {
      console.log(`  → cluster device(${target.cx},${target.cy}) size=${target.size || '?'}  → CSS(${Math.round(target.cx / dpr)},${Math.round(target.cy / dpr)}) +jit(${jx},${jy}) → CLICK(${cssX},${cssY})`);
    }
    await page.mouse.click(cssX, cssY);

    // Phase 1: wait for harv_hit while character walks. The hard ceiling only fires when
    // the character is NOT moving — if they're still walking, keep waiting (long routes can
    // legitimately take 20+ seconds of walking).
    let hitTile = null, lastMovingAt = clickT;
    const hardDeadline = clickT + MAX_WALK_WAIT_MS;
    while (true) {
      if (lastHarv && lastHarv.t > clickT) { hitTile = lastHarv.tile; break; }
      if (charMov) lastMovingAt = Date.now();
      if (Date.now() - lastMovingAt > IDLE_GIVEUP_MS) break;          // idle + no hit = give up
      if (!charMov && Date.now() > hardDeadline) break;               // safety ceiling (only if idle)
      await sleep(80);
    }
    if (!hitTile) {
      if (VERBOSE) {
        const walkedMs = Date.now() - clickT;
        const reason = walkedMs >= MAX_WALK_WAIT_MS - 100 ? 'hit MAX_WALK_WAIT'
          : (Date.now() - lastMovingAt > IDLE_GIVEUP_MS) ? `char idle ${IDLE_GIVEUP_MS}ms, no harv_hit`
          : 'unknown';
        console.log(`     ✗ MISS after ${walkedMs}ms — ${reason}`);
      }
      return { result: 'miss' };
    }
    if (VERBOSE) {
      const walkedMs = Date.now() - clickT;
      console.log(`     • harv_hit on tile[${hitTile}] after ${walkedMs}ms walk`);
    }

    // Phase 2: one click is enough — game auto-continues. Just wait for the
    // clear event or a wear stall.
    const chopDeadline = clickT + PER_TREE_TIMEOUT_MS;
    wearByTile.set(hitTile, clickT);
    let lastWearAt = clickT;
    while (Date.now() < chopDeadline) {
      const at = dead.get(hitTile);
      if (at && at > clickT) break;
      const wt = wearByTile.get(hitTile);
      if (wt && wt > lastWearAt) lastWearAt = wt;
      if (Date.now() - lastWearAt > WEAR_STALL_MS) break;
      await sleep(120);
    }
    const at = dead.get(hitTile);
    if (VERBOSE) {
      const totalMs = Date.now() - clickT;
      if (at && at > clickT) console.log(`     ✓ CHOPPED tile[${hitTile}] in ${totalMs}ms`);
      else console.log(`     ✗ STALLED tile[${hitTile}] (no clear in ${totalMs}ms)`);
    }
    return at && at > clickT ? { result: 'chopped', tile: hitTile } : { result: 'stalled' };
  }

  while (true) {
    if (inRecovery) { await sleep(2000); continue; }
    if (inventoryFull) { await sleep(2000); continue; }
    if (inUserCapture) { await sleep(500); continue; }
    await equipAxeIfNeeded();
    let built = null;
    if (armedManualRoute) {
      console.log(`\n=== using ARMED MANUAL ROUTE (${armedManualRoute.route.length} trees) ===`);
      built = { route: armedManualRoute.route.slice(), W: 0, H: 0, dpr: armedManualRoute.dpr, density: 0 };
    } else {
      console.log(`\n=== detecting new route (target ${TARGET_CLUSTER_SIZE}+ trees) ===`);
      const det = await detectClusters(page);
      console.log(`  detected ${det.clusters.length} clusters`);
      built = buildRoute(det, TARGET_CLUSTER_SIZE);
    }
    if (!built || !built.route.length) {
      // No trees visible — check whether we've been kicked to a non-game screen.
      const screen = await detectScreen();
      if (screen === 'error' || screen === 'serverSelect' || screen === 'queue' || screen === 'loading') {
        console.log(`  no trees + on '${screen}' screen → triggering recovery now`);
        await recover();
        continue;
      }
      // Click the recorded safe-spot (if any) to unstick character from cabins/buildings.
      let safeSpot = null;
      try { safeSpot = JSON.parse(fs.readFileSync('./safespot.json', 'utf8')); } catch {}
      if (safeSpot && typeof safeSpot.x === 'number' && typeof safeSpot.y === 'number') {
        console.log(`  no trees visible — clicking safe-spot (${safeSpot.x}, ${safeSpot.y}) to unstick + resting 5s`);
        await page.mouse.click(safeSpot.x, safeSpot.y);
      } else {
        console.log(`  no trees visible — resting 5s`);
      }
      await sleep(5000);
      continue;
    }
    const { route, dpr, density } = built;
    console.log(`  route: ${route.length} trees, density radius ${density.toFixed(0)}px`);
    stats.lifetime.routes++;

    let routeChopped = 0, routeMissed = 0, routeStart = Date.now();
    let keepLooping = false, bailRoute = false;

    do {
      for (let lap = 0; lap < LAPS_PER_RECORDING || keepLooping; lap++) {
        if (bailRoute) break;
        const skipIdx = (lapsCompleted + 1) % SKIP_EVERY_N_LAPS === 0
          ? randInt(0, route.length - 1) : -1;
        if (skipIdx >= 0) console.log(`  [lap ${lap + 1}] skipping tree #${skipIdx + 1} (anti-detection)`);
        let lastChopPos = null;             // {cx, cy} of the most recent successful chop
        const SAME_TILE_PX = 30;            // skip next entry if it's within this many device px of the just-chopped tree
        for (let i = 0; i < route.length; i++) {
          if (inRecovery) break;
          if (inventoryFull) break;
          if (inUserCapture) break;
          if (i === skipIdx) continue;
          const t = route[i];
          // If this entry is essentially the same tile we just chopped, skip — would land on an empty tile.
          if (lastChopPos && Math.hypot(t.cx - lastChopPos.cx, t.cy - lastChopPos.cy) < SAME_TILE_PX) {
            continue;
          }
          const r = await chopOne(t, dpr);
          if (r.result === 'chopped') {
            sessionChopped++; routeChopped++; stats.lifetime.chopped++;
            lastChopPos = { cx: t.cx, cy: t.cy };
            if (WOOD_TARGET > 0 && woodAtStart > 0 && (woodCount - woodAtStart) >= WOOD_TARGET) {
              const gained = woodCount - woodAtStart;
              console.log(`\n>>> WOOD_TARGET reached: gained ${gained} wood this session (${woodAtStart} → ${woodCount}). Exiting.`);
              saveStats();
              process.exit(0);
            }
          } else {
            sessionMissed++; routeMissed++; stats.lifetime.missed = (stats.lifetime.missed || 0) + 1;
          }
          await sleep(randRange(POST_TREE_PAUSE_MS));

          // Mid-route re-detect was making routes shrink and zigzag. Disabled.
          // The original screenshot's cluster IS the route — ride it out, then re-detect once depleted.

          // Mid-lap bail conditions (only after enough samples, and never for manual routes).
          if (!keepLooping && !armedManualRoute && routeChopped + routeMissed >= BAIL_AFTER_N_TREES) {
            if (routeMissed > BAIL_MISS_RATIO * routeChopped) {
              console.log(`  >>> BAIL: misses (${routeMissed}) > ${BAIL_MISS_RATIO}× chops (${routeChopped}) — re-detect`);
              bailRoute = true; break;
            }
            const hours = (Date.now() - routeStart) / 3600000;
            const tph = hours > 0 ? routeChopped / hours : 0;
            if (tph < BAIL_TPH) {
              console.log(`  >>> BAIL: ${tph.toFixed(0)}/hr below ${BAIL_TPH} — re-detect`);
              bailRoute = true; break;
            }
          }
        }
        if (bailRoute) break;
        lapsCompleted++;

        const hours = (Date.now() - routeStart) / 3600000;
        const tph = hours > 0 ? routeChopped / hours : 0;
        console.log(`  [lap ${lap + 1}] route total: ${routeChopped} chops / ${routeMissed} miss in ${(hours * 60).toFixed(1)}m (~${tph.toFixed(0)}/hr)`);

        // Between laps: reorder route starting from character's current position (last chopped tree)
        // so we don't walk back to route[0]. Pure NN-TSP from current pos.
        if (route.length > 1 && lap + 1 < LAPS_PER_RECORDING || keepLooping) {
          const lastTree = route[route.length - 1];
          const remaining = route.slice(0, -1);
          const reordered = [lastTree];
          let cur = lastTree;
          while (remaining.length) {
            let bi = 0, bd = Infinity;
            for (let i = 0; i < remaining.length; i++) {
              const d = Math.hypot(remaining[i].cx - cur.cx, remaining[i].cy - cur.cy);
              if (d < bd) { bd = d; bi = i; }
            }
            cur = remaining.splice(bi, 1)[0];
            reordered.push(cur);
          }
          route.length = 0; route.push(...reordered);
        }

        if (!keepLooping && lap + 1 >= LAPS_PER_RECORDING) {
          if (tph >= KEEP_LOOPING_TPH) {
            keepLooping = true;
            console.log(`  >>> ROUTE IS HOT (${tph.toFixed(0)}/hr >= ${KEEP_LOOPING_TPH}) — looping until reload`);
          } else {
            break; // re-detect
          }
        }
      }
      if (!keepLooping || bailRoute) break;
    } while (keepLooping);
  }
})();
