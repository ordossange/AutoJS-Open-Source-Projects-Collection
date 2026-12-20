// Combined fish + cook bot for grinding to level 5 in both skills.
//
// First-time setup:
//   node cook.js record
//     → click the firepit, the + button, and the Cook button in that order
//     → press 'q' to save (you should end up with exactly 3 coords)
//
// Then:
//   node fish-and-cook.js
//     → fishes; once 10 raw fish are in inventory, walks to firepit,
//       clicks +×9 to make a batch of 10, clicks Cook, waits 102s, ESC,
//       resumes fishing. Stops when both targets are met.
//
// Targets (overridable):
//   KINTARA_FISH_TARGET=200    catches before stopping fishing
//   KINTARA_COOK_TARGET=100    cook batches before stopping cooking
//   KINTARA_COOK_BATCH=10      raw fish per batch
//
// Counts are by action, not level — we can't read level directly from the
// game. Watch the in-game stats panel; ^C when both hit 5.

const { chromium } = require('playwright');
const fs = require('fs');
const sharp = require('sharp');

const CDP_PORT      = process.env.KINTARA_PORT || '9222';
const COORDS_FILE      = process.env.KINTARA_COOK_COORDS || './cook-coords.json';
const TOOL_COORDS_FILE = process.env.KINTARA_TOOL_COORDS || './tools-coords.json';
const STATS_FILE       = process.env.KINTARA_STATS_FILE   || './stats-fish-and-cook.json';

let TOOL_EQUIP = null;   // fishing_rod slot coord, loaded from tools-coords.json
try {
  const tools = JSON.parse(fs.readFileSync(TOOL_COORDS_FILE, 'utf8'));
  if (tools.fishing_rod) TOOL_EQUIP = { x: tools.fishing_rod.x, y: tools.fishing_rod.y };
} catch {}

const FISH_TARGET   = parseInt(process.env.KINTARA_FISH_TARGET || '500', 10);
const COOK_TARGET   = parseInt(process.env.KINTARA_COOK_TARGET || '200', 10);
const COOK_BATCH    = parseInt(process.env.KINTARA_COOK_BATCH  || '10', 10);
const PLUS_CLICKS   = COOK_BATCH;       // counter starts at 1, so +(N-1) reaches N — but click one extra as buffer in case a click drops; UI caps at max anyway
const COOK_WAIT_MS  = 110000;           // 102s cook + buffer (close button pressed after this)
const MENU_OPEN_WAIT_MS = 5000;         // wait for menu after clicking firepit
const BTN_GAP_MS    = [350, 550];       // slower than 200ms — game sometimes drops fast successive clicks

// ---- Water/fishing config (mirrors vision-fish.js) -------------------------
const WATER_TARGETS = [
  { rgb: [48, 89, 156],   tol: 15 },   // resting water (original sample)
  { rgb: [52, 112, 157],  tol: 15 },   // mid-tone water (94k pixels matched in test)
  { rgb: [107, 137, 184], tol: 15 },   // hover/highlight
];

// Firepit flame colors. The flame is bright orange/red — distinctive enough
// that narrow targets work well. If detection misses, sample with sample-color.js
// on the flame center, body, and edges and add entries here.
const FIREPIT_TARGETS = [
  { rgb: [255, 180, 50],  tol: 25 },   // bright yellow-orange flame tip
  { rgb: [240, 110, 30],  tol: 25 },   // orange flame body
  { rgb: [210, 70, 20],   tol: 20 },   // darker red-orange edges
];
const FIREPIT_MIN_PX = 30;             // minimum flame size (small at distance)
const ERODE_ITERATIONS = 2;
const MIN_BLOB_PX      = 200;
const EXCLUDE_TOP_PX   = 120;
const EXCLUDE_BOTTOM_FRAC = 0.30;
const EXCLUDE_MINIMAP_WH  = 380;
const DOWNSCALE        = 2;

const CAST_TIMEOUT_MS  = 45000;
const POST_CATCH_PAUSE_MS = [800, 1400];
const POST_MISS_PAUSE_MS  = [1000, 2000];
const CATCH_ANIM_WAIT_MS  = 5000;
const CLICK_JITTER_PX  = 4;
const LOCKED_JITTER_PX = 2;
const TOO_FAR_BEFORE_WALK = 3;
const LOCKED_MISS_RESET = 3;
const WALK_WAIT_MS      = 8000;

const sleep = ms => new Promise(r => setTimeout(r, ms));
const randInt = (lo, hi) => Math.floor(lo + Math.random() * (hi - lo + 1));
const randRange = ([a, b]) => a + Math.random() * (b - a);

// ---- Stats -----------------------------------------------------------------
let stats = { lifetime: { fish_xp: 0, cook_xp: 0 }, firstRun: new Date().toISOString(), lastRun: new Date().toISOString() };
try { stats = { ...stats, ...JSON.parse(fs.readFileSync(STATS_FILE, 'utf8')) }; } catch {}
stats.lastRun = new Date().toISOString();
const saveStats = () => { try { fs.writeFileSync(STATS_FILE, JSON.stringify(stats, null, 2)); } catch {} };

// ---- Water detection (mirrors vision-fish.js) -----------------------------
async function detectWaterBlobs(page) {
  const shot = await page.screenshot({ type: 'jpeg', quality: 80 });
  const meta = await sharp(shot).metadata();
  const origW = meta.width, origH = meta.height;
  const dpr = origW > 1500 ? 2 : 1;
  let pipeline = sharp(shot);
  if (DOWNSCALE > 1) pipeline = pipeline.resize(Math.floor(origW / DOWNSCALE), Math.floor(origH / DOWNSCALE), { kernel: 'nearest' });
  const { data, info } = await pipeline.raw().toBuffer({ resolveWithObject: true });
  const W = info.width, H = info.height, C = info.channels;
  const mask = new Uint8Array(W * H);
  const yTop = Math.floor(EXCLUDE_TOP_PX / DOWNSCALE), yBot = Math.floor(H * (1 - EXCLUDE_BOTTOM_FRAC));
  const miniXStart = W - Math.floor(EXCLUDE_MINIMAP_WH / DOWNSCALE), miniYEnd = Math.floor(EXCLUDE_MINIMAP_WH / DOWNSCALE);
  const minPx = Math.max(20, Math.floor(MIN_BLOB_PX / (DOWNSCALE * DOWNSCALE)));
  for (let y = yTop; y < yBot; y++) for (let x = 0; x < W; x++) {
    if (x >= miniXStart && y < miniYEnd) continue;
    const i = (y * W + x) * C;
    const r = data[i], g = data[i+1], b = data[i+2];
    for (const t of WATER_TARGETS) {
      if (Math.abs(r - t.rgb[0]) <= t.tol && Math.abs(g - t.rgb[1]) <= t.tol && Math.abs(b - t.rgb[2]) <= t.tol) { mask[y*W+x] = 1; break; }
    }
  }
  let eroded = mask;
  for (let iter = 0; iter < ERODE_ITERATIONS; iter++) {
    const next = new Uint8Array(W * H);
    for (let y = Math.max(yTop,1); y < Math.min(yBot, H-1); y++) for (let x = 1; x < W-1; x++) {
      if (!eroded[y*W+x]) continue;
      let all = true;
      for (let dy=-1; dy<=1 && all; dy++) for (let dx=-1; dx<=1 && all; dx++) if (!eroded[(y+dy)*W+(x+dx)]) all = false;
      if (all) next[y*W+x] = 1;
    }
    eroded = next;
  }
  const visited = new Uint8Array(W * H);
  const blobs = [];
  const sx = new Int32Array(W*H), sy = new Int32Array(W*H);
  for (let y = yTop; y < yBot; y++) for (let x = 0; x < W; x++) {
    const idx = y*W+x;
    if (!eroded[idx] || visited[idx]) continue;
    let top = 0; sx[top] = x; sy[top] = y; top++; visited[idx] = 1;
    let sumX=0, sumY=0, count=0;
    const pixels = [];
    while (top > 0) {
      top--;
      const cx = sx[top], cy = sy[top];
      sumX+=cx; sumY+=cy; count++;
      pixels.push([cx, cy]);
      for (const [dx,dy] of [[1,0],[-1,0],[0,1],[0,-1]]) {
        const nx=cx+dx, ny=cy+dy;
        if (nx<0||ny<0||nx>=W||ny>=H) continue;
        const nidx = ny*W+nx;
        if (visited[nidx] || !eroded[nidx]) continue;
        visited[nidx]=1; sx[top]=nx; sy[top]=ny; top++;
      }
    }
    if (count >= minPx) blobs.push({ cx: Math.round(sumX/count)*DOWNSCALE, cy: Math.round(sumY/count)*DOWNSCALE, size: count*DOWNSCALE*DOWNSCALE, pixels });
  }
  return { blobs, W: origW, H: origH, dpr };
}

function findClosestWaterPixel(blobs, viewW, viewH) {
  const cxDS = (viewW/2)/DOWNSCALE, cyDS = (viewH/2)/DOWNSCALE;
  let best=null, bestD=Infinity, bestBlob=null;
  for (const b of blobs) for (const p of b.pixels) {
    const d = (p[0]-cxDS)**2 + (p[1]-cyDS)**2;
    if (d < bestD) { bestD = d; best = p; bestBlob = b; }
  }
  if (!best) return null;
  return { point: { x: best[0]*DOWNSCALE, y: best[1]*DOWNSCALE }, blob: bestBlob, distancePx: Math.sqrt(bestD)*DOWNSCALE };
}

function pickBiasedCenterPoint(blob, viewW, viewH) {
  const cxDS = (viewW/2)/DOWNSCALE, cyDS = (viewH/2)/DOWNSCALE;
  const scored = blob.pixels.map(p => [p, (p[0]-cxDS)**2 + (p[1]-cyDS)**2]);
  scored.sort((a,b) => a[1]-b[1]);
  const nearest = scored.slice(0, Math.max(5, Math.floor(scored.length*0.15)));
  const px = nearest[randInt(0, nearest.length-1)][0];
  return { x: px[0]*DOWNSCALE, y: px[1]*DOWNSCALE };
}

// Detect the firepit flame visually and return its CSS-px click coord, or
// null if not found. Same color-mask approach as water detection.
async function detectFirepit(page) {
  const shot = await page.screenshot({ type: 'jpeg', quality: 80 });
  const meta = await sharp(shot).metadata();
  const origW = meta.width, origH = meta.height;
  const dpr = origW > 1500 ? 2 : 1;
  let pipeline = sharp(shot);
  if (DOWNSCALE > 1) pipeline = pipeline.resize(Math.floor(origW / DOWNSCALE), Math.floor(origH / DOWNSCALE), { kernel: 'nearest' });
  const { data, info } = await pipeline.raw().toBuffer({ resolveWithObject: true });
  const W = info.width, H = info.height, C = info.channels;
  const yTop = Math.floor(EXCLUDE_TOP_PX / DOWNSCALE), yBot = Math.floor(H * (1 - EXCLUDE_BOTTOM_FRAC));
  const miniXStart = W - Math.floor(EXCLUDE_MINIMAP_WH / DOWNSCALE), miniYEnd = Math.floor(EXCLUDE_MINIMAP_WH / DOWNSCALE);
  const mask = new Uint8Array(W * H);
  for (let y = yTop; y < yBot; y++) for (let x = 0; x < W; x++) {
    if (x >= miniXStart && y < miniYEnd) continue;
    const i = (y * W + x) * C;
    const r = data[i], g = data[i+1], b = data[i+2];
    for (const t of FIREPIT_TARGETS) {
      if (Math.abs(r - t.rgb[0]) <= t.tol && Math.abs(g - t.rgb[1]) <= t.tol && Math.abs(b - t.rgb[2]) <= t.tol) { mask[y*W+x] = 1; break; }
    }
  }
  // Flood-fill blobs (no erosion — flame is small, can be a few pixels wide).
  const visited = new Uint8Array(W*H);
  const sx = new Int32Array(W*H), sy = new Int32Array(W*H);
  const blobs = [];
  const minPx = Math.max(2, Math.floor(FIREPIT_MIN_PX / (DOWNSCALE*DOWNSCALE)));
  for (let y = yTop; y < yBot; y++) for (let x = 0; x < W; x++) {
    const idx = y*W+x;
    if (!mask[idx] || visited[idx]) continue;
    let top = 0; sx[top]=x; sy[top]=y; top++; visited[idx]=1;
    let sumX=0, sumY=0, count=0;
    while (top > 0) {
      top--;
      const cx = sx[top], cy = sy[top];
      sumX+=cx; sumY+=cy; count++;
      for (const [dx,dy] of [[1,0],[-1,0],[0,1],[0,-1]]) {
        const nx=cx+dx, ny=cy+dy;
        if (nx<0||ny<0||nx>=W||ny>=H) continue;
        const nidx = ny*W+nx;
        if (visited[nidx] || !mask[nidx]) continue;
        visited[nidx]=1; sx[top]=nx; sy[top]=ny; top++;
      }
    }
    if (count >= minPx) blobs.push({ cx: Math.round(sumX/count)*DOWNSCALE, cy: Math.round(sumY/count)*DOWNSCALE, size: count*DOWNSCALE*DOWNSCALE });
  }
  if (!blobs.length) return null;
  // Largest blob = main flame. Convert centroid to CSS px.
  blobs.sort((a, b) => b.size - a.size);
  const f = blobs[0];
  return { cssX: Math.round(f.cx / dpr), cssY: Math.round(f.cy / dpr), size: f.size, blobCount: blobs.length };
}

function walkStepTarget(closest, viewW, viewH, stopOffsetPx = 80) {
  const cx = viewW/2, cy = viewH/2;
  const dx = closest.point.x - cx, dy = closest.point.y - cy;
  const dist = Math.hypot(dx, dy);
  if (dist < stopOffsetPx + 20) return { x: Math.round(cx + dx*0.3), y: Math.round(cy + dy*0.3) };
  const t = (dist - stopOffsetPx) / dist;
  return { x: Math.round(cx + dx*t), y: Math.round(cy + dy*t) };
}

// ============================================================================
// Main
// ============================================================================
const MODE = process.argv[2] || 'run';   // 'run' (default) or 'cook-test'

(async () => {
  // Load cook coords first — abort early if missing.
  let cookCoords;
  try { cookCoords = JSON.parse(fs.readFileSync(COORDS_FILE, 'utf8')); }
  catch { console.error(`Missing ${COORDS_FILE}. Run: node cook.js record\n(record firepit, +, cook in that order)`); process.exit(1); }
  if (!Array.isArray(cookCoords) || cookCoords.length < 3) {
    console.error(`${COORDS_FILE} must have at least 3 coords [firepit, +, cook] (4 recommended: + close-button). Got ${cookCoords.length}.`); process.exit(1);
  }
  const [firepitC, plusC, cookC, closeC] = cookCoords;
  console.log(`Cook coords: firepit=${JSON.stringify(firepitC)} +=${JSON.stringify(plusC)} cook=${JSON.stringify(cookC)} close=${closeC ? JSON.stringify(closeC) : '(none — will use ESC fallback)'}`);
  console.log(`Targets: fish=${FISH_TARGET} cook=${COOK_TARGET} (batch=${COOK_BATCH})`);

  const browser = await chromium.connectOverCDP(`http://localhost:${CDP_PORT}`);
  const ctx = browser.contexts()[0];
  const page = ctx.pages().find(p => p.url().includes('kintara.gg/play'));
  if (!page) { console.error('No /play tab'); process.exit(1); }
  console.log('Attached.');
  const cdp = await ctx.newCDPSession(page);
  await cdp.send('Network.enable');

  // ---- WS + HTTP listeners ----
  let lastCatchAt = 0, charMov = false;
  let fishCount = null;
  let fishXpCount = 0, cookXpCount = 0;
  cdp.on('Network.webSocketFrameSent', ({ response }) => {
    try {
      const d = JSON.parse(response.payloadData);
      if (d.t === 'pos') charMov = !!d.mov;
    } catch {}
  });
  cdp.on('Network.webSocketFrameReceived', ({ response }) => {
    try {
      const d = JSON.parse(response.payloadData);
      if (d.t === 'fish_bite') lastCatchAt = Date.now();
    } catch {}
  });
  cdp.on('Network.requestWillBeSent', (params) => {
    try {
      const url = params.request?.url || '';
      const body = params.request?.postData;
      if (url.includes('/api/auth/save-backpack') && body) {
        const parsed = JSON.parse(body);
        const f = parsed.resources?.fish;
        if (typeof f === 'number') fishCount = f;
      }
      if (url.includes('/api/auth/grant-fish-xp')) { fishXpCount++; stats.lifetime.fish_xp++; }
      if (url.includes('/api/auth/grant-cook-xp')) { cookXpCount++; stats.lifetime.cook_xp++; }
    } catch {}
  });

  // ---- In-game alert poller (only the alerts we care about for fishing) ----
  const ALERT_PATTERNS = {
    tooFar:     /get closer to (?:the )?water/i,
    lineOut:    /line out.{0,30}wait/i,
    standStill: /stand still to fish/i,
    caught:     /caught a fish/i,
  };
  const lastAlerts = { tooFar: 0, lineOut: 0, standStill: 0, caught: 0 };
  let alertsPresent = new Set();
  setInterval(async () => {
    const text = await page.evaluate(() => document.body.textContent || '').catch(() => '');
    const now = Date.now();
    const seen = new Set();
    for (const [k, re] of Object.entries(ALERT_PATTERNS)) {
      if (re.test(text)) {
        seen.add(k);
        if (!alertsPresent.has(k)) { lastAlerts[k] = now; console.log(`[ALERT] ${k}`); }
      }
    }
    alertsPresent = seen;
  }, 100);

  async function waitForCatchAnimation() {
    const end = Date.now() + CATCH_ANIM_WAIT_MS;
    while (Date.now() < end) {
      if (!alertsPresent.has('lineOut')) break;
      await sleep(150);
    }
    await sleep(300);
  }

  // ---- Cast state machine (simplified copy of vision-fish.js) -----------
  async function castAt(point, dpr, jitter = CLICK_JITTER_PX) {
    const stopDeadline = Date.now() + 5000;
    while (charMov && Date.now() < stopDeadline) await sleep(100);
    const cssX = Math.round(point.x / dpr) + randInt(-jitter, jitter);
    const cssY = Math.round(point.y / dpr) + randInt(-jitter, jitter);
    const castT = Date.now();

    // Give the game ~600ms to surface its auto-recast toast before we check.
    // Otherwise we might check right inside the gap between catch animation
    // and the next "line out" toast, see no line, and click unnecessarily.
    const recheckEnd = Date.now() + 600;
    while (Date.now() < recheckEnd) {
      if (alertsPresent.has('lineOut')) break;
      await sleep(80);
    }
    // If the game already shows "line out — wait for a bite" (e.g. it auto-
    // recast after the previous catch), DO NOT click — clicking would reel
    // and cancel that cast. Just wait passively for the next bite.
    if (alertsPresent.has('lineOut')) {
      console.log(`    line already out — waiting passively for bite (no click)`);
      const deadline = castT + CAST_TIMEOUT_MS;
      while (Date.now() < deadline) {
        if (lastCatchAt > castT || lastAlerts.caught > castT) { return { result: 'caught', cssX, cssY }; }
        await sleep(200);
      }
      return { result: 'timeout', cssX, cssY };
    }

    await page.mouse.click(cssX, cssY);

    const phase1End = castT + 12000;
    let sawLineOut = false;
    while (Date.now() < phase1End) {
      if (lastAlerts.lineOut    > castT) { sawLineOut = true; break; }
      if (lastCatchAt > castT || lastAlerts.caught > castT) { return { result: 'caught', cssX, cssY }; }
      if (lastAlerts.tooFar     > castT) return { result: 'too_far', cssX, cssY };
      if (lastAlerts.standStill > castT) { await sleep(800); return { result: 'moving', cssX, cssY }; }
      if (Date.now() - castT > 4000 && !charMov) break;
      await sleep(120);
    }
    if (!sawLineOut) return { result: 'too_far', cssX, cssY, silent: true };

    const deadline = castT + CAST_TIMEOUT_MS;
    while (Date.now() < deadline) {
      if (lastCatchAt > castT || lastAlerts.caught > castT) { return { result: 'caught', cssX, cssY }; }
      await sleep(200);
    }
    return { result: 'timeout', cssX, cssY };
  }

  async function walkTo(cssX, cssY) {
    await page.mouse.click(cssX, cssY);
    const start = Date.now();
    await sleep(400);
    while (charMov && Date.now() - start < WALK_WAIT_MS) await sleep(150);
    await sleep(300);
  }

  // ---- Tool equip --------------------------------------------------------
  async function equipRod() {
    if (!TOOL_EQUIP) {
      console.log(`[ROD] no tools-coords.json fishing_rod entry — assuming equipped manually`);
      return;
    }
    console.log(`[ROD] clicking fishing_rod slot at (${TOOL_EQUIP.x},${TOOL_EQUIP.y})`);
    await page.mouse.click(TOOL_EQUIP.x, TOOL_EQUIP.y);
    await sleep(400);
  }

  // ---- Cook routine -------------------------------------------------------
  // Find firepit visually (flame color), walk + open menu, +×N, click Cook by
  // DOM text, wait 102s, ESC.
  async function doOneCook() {
    const detected = await detectFirepit(page);
    let fx, fy;
    if (detected) {
      fx = detected.cssX; fy = detected.cssY;
      console.log(`\n>>> COOK: detected firepit flame at (${fx},${fy}) [${detected.blobCount} blob(s), size=${detected.size}px]`);
    } else {
      fx = firepitC.x; fy = firepitC.y;
      console.log(`\n>>> COOK: no flame detected — falling back to recorded coord (${fx},${fy})`);
      console.log(`   if this happens often, sample firepit colors with sample-color.js and add to FIREPIT_TARGETS`);
    }
    await page.mouse.click(fx, fy);
    // Wait for character to arrive + menu to open.
    const start = Date.now();
    await sleep(500);
    while (charMov && Date.now() - start < 15000) await sleep(150);
    await sleep(MENU_OPEN_WAIT_MS);  // menu animation
    console.log(`    pressing + ×${PLUS_CLICKS}`);
    for (let i = 0; i < PLUS_CLICKS; i++) {
      await page.mouse.click(plusC.x + randInt(-1, 1), plusC.y + randInt(-1, 1));
      await sleep(randRange(BTN_GAP_MS));
    }
    // Settle a beat after the last + click so the cook button is interactive.
    await sleep(400);
    // Find the on-screen "Cook" button by DOM text — more reliable than a
    // recorded coord. Falls back to the recorded coord if text isn't found.
    const cookRect = await page.evaluate(() => {
      // Look for visible elements whose visible text is exactly "Cook"
      // (case-insensitive). Prefer leaf elements (no element children) so we
      // get the button itself, not a wrapper.
      const matches = [];
      for (const el of document.querySelectorAll('body *')) {
        if (el.children.length > 0) continue;
        const txt = (el.textContent || '').trim();
        if (!/^cook$/i.test(txt)) continue;
        const r = el.getBoundingClientRect();
        if (r.width < 4 || r.height < 4) continue;
        // Visibility check.
        const cs = getComputedStyle(el);
        if (cs.visibility === 'hidden' || cs.display === 'none' || +cs.opacity === 0) continue;
        matches.push({ x: r.left + r.width / 2, y: r.top + r.height / 2, area: r.width * r.height });
      }
      if (!matches.length) return null;
      // Smallest area wins (button label, not a container).
      matches.sort((a, b) => a.area - b.area);
      return matches[0];
    }).catch(() => null);

    const beforeCookXp = cookXpCount;
    if (cookRect) {
      console.log(`    found "Cook" text at (${Math.round(cookRect.x)},${Math.round(cookRect.y)}) — clicking`);
      await page.mouse.click(Math.round(cookRect.x), Math.round(cookRect.y));
    } else {
      console.log(`    no "Cook" text found in DOM — falling back to recorded coord (${cookC.x},${cookC.y})`);
      await page.mouse.click(cookC.x, cookC.y);
    }
    // Note: grant-cook-xp fires AFTER the cook timer completes, not at click time.
    // So we always proceed through the full wait + close, and check after.
    console.log(`    waiting ${(COOK_WAIT_MS/1000).toFixed(0)}s for cook to finish…`);
    await sleep(COOK_WAIT_MS);
    // After the cook timer finishes, click the fishing rod slot. This both
    // closes the cook menu AND re-equips the rod for fishing — one stone,
    // two birds. Falls back to recorded close coord or ESC.
    if (TOOL_EQUIP) {
      console.log(`    clicking fishing_rod slot at (${TOOL_EQUIP.x},${TOOL_EQUIP.y}) (closes menu + re-equips rod)`);
      await page.mouse.click(TOOL_EQUIP.x, TOOL_EQUIP.y);
    } else if (closeC) {
      console.log(`    clicking close button at (${closeC.x},${closeC.y})`);
      await page.mouse.click(closeC.x + randInt(-1, 1), closeC.y + randInt(-1, 1));
    } else {
      console.log(`    no close coord or rod coord — pressing ESC`);
      await page.keyboard.press('Escape');
    }
    await sleep(800);
    const cookFired = cookXpCount > beforeCookXp;
    console.log(cookFired
      ? `    ✓ cook fired (${cookXpCount - beforeCookXp} grant-cook-xp POST(s) seen this cycle)`
      : `    ✗ no grant-cook-xp this cycle — cook click probably missed, or menu wasn't ready`);
  }

  // ---- COOK-TEST MODE: run one cook cycle and exit ----------------------
  if (MODE === 'cook-test') {
    console.log('\n>>> COOK-TEST: running one cook cycle and exiting');
    console.log('   (you should have raw fish in inventory before running this)');
    const beforeCook = cookXpCount;
    await doOneCook();
    const after = cookXpCount;
    console.log(`\nResult: grant-cook-xp fired ${after - beforeCook} time(s) during this cycle.`);
    console.log(after > beforeCook ? '✓ Cook fired — looks correct.' : '✗ No grant-cook-xp POST detected. Check coords/timing.');
    process.exit(0);
  }

  // ---- Status logging -----------------------------------------------------
  const sessionStart = Date.now();
  let sessionFishXp = 0, sessionCookXp = 0;
  let baselineFishXp = null, baselineCookXp = null;
  setInterval(() => {
    if (baselineFishXp == null) { baselineFishXp = fishXpCount; baselineCookXp = cookXpCount; }
    sessionFishXp = fishXpCount - baselineFishXp;
    sessionCookXp = cookXpCount - baselineCookXp;
    const m = (Date.now() - sessionStart) / 60000;
    console.log(`[${m.toFixed(0)}m] fish ${sessionFishXp}/${FISH_TARGET} | cook ${sessionCookXp}/${COOK_TARGET} | raw fish ${fishCount ?? '?'}`);
    saveStats();
  }, 60000);

  process.on('SIGINT', () => {
    console.log(`\nfish caught this session: ${sessionFishXp} (lifetime ${stats.lifetime.fish_xp})`);
    console.log(`cook batches this session: ${sessionCookXp} (lifetime ${stats.lifetime.cook_xp})`);
    saveStats();
    process.exit(0);
  });

  // Wait briefly for first backpack reading so we know inventory.
  const initDeadline = Date.now() + 15000;
  while (fishCount == null && Date.now() < initDeadline) await sleep(300);
  if (fishCount == null) console.log('(no backpack reading yet — proceeding; cooking will trigger once we see one)');
  else console.log(`Starting raw fish: ${fishCount}`);

  baselineFishXp = fishXpCount; baselineCookXp = cookXpCount;

  // Make sure rod is equipped before the first cast.
  await equipRod();

  // ============================================================================
  // Main loop: fish until we have a cook batch, then cook, repeat. Exit when
  // both targets met.
  // ============================================================================
  let lockedPoint = null, lockedMisses = 0;
  let noWaterStreak = 0;

  while (true) {
    const fishDone = (fishXpCount - baselineFishXp) >= FISH_TARGET;
    const cookDone = (cookXpCount - baselineCookXp) >= COOK_TARGET;
    if (fishDone && cookDone) {
      console.log(`\n>>> DONE. Both targets met. Exiting.`);
      break;
    }

    // If the cook menu is still on screen (close didn't work), dismiss it by
    // clicking the rod slot. Detect via DOM: the cook menu has a visible "Cook"
    // button label that we don't see during normal fishing.
    const cookMenuOpen = await page.evaluate(() => {
      for (const el of document.querySelectorAll('body *')) {
        if (el.children.length > 0) continue;
        const txt = (el.textContent || '').trim();
        if (!/^cook$/i.test(txt)) continue;
        const r = el.getBoundingClientRect();
        if (r.width < 4 || r.height < 4) continue;
        const cs = getComputedStyle(el);
        if (cs.visibility === 'hidden' || cs.display === 'none' || +cs.opacity === 0) continue;
        return true;
      }
      return false;
    }).catch(() => false);
    if (cookMenuOpen) {
      console.log('cook menu still open — clicking rod to dismiss');
      if (TOOL_EQUIP) await page.mouse.click(TOOL_EQUIP.x, TOOL_EQUIP.y);
      await sleep(800);
      continue;
    }

    // If we have enough raw fish and still need cook XP, cook.
    if (!cookDone && fishCount != null && fishCount >= COOK_BATCH) {
      lockedPoint = null;  // we're about to walk away, lock is stale
      await doOneCook();
      continue;
    }

    // Otherwise fish. (We fish even if fishDone but cookDone is false and we
    // don't have a batch yet, because we need raw fish for more cook XP.)
    const det = await detectWaterBlobs(page);
    if (!det.blobs.length) {
      // Try to walk in a direction to find water. Rotate N→E→S→W on each failure.
      noWaterStreak++;
      if (TOOL_EQUIP) await page.mouse.click(TOOL_EQUIP.x, TOOL_EQUIP.y);  // dismiss any open menu
      const cssW = det.W / det.dpr, cssH = det.H / det.dpr;
      const margin = 80;
      const cx = Math.round(cssW / 2), cy = Math.round(cssH / 2);
      const targets = [
        { x: cx, y: margin },              // N
        { x: cssW - margin, y: cy },       // E
        { x: cx, y: cssH - margin },       // S
        { x: margin, y: cy },              // W
      ];
      const dirNames = ['N', 'E', 'S', 'W'];
      const idx = (noWaterStreak - 1) % 4;
      const t = targets[idx];
      console.log(`no water visible — walking ${dirNames[idx]} to (${t.x},${t.y}) to search (attempt ${noWaterStreak})`);
      await walkTo(t.x, t.y);
      continue;
    }
    noWaterStreak = 0;
    const closest = findClosestWaterPixel(det.blobs, det.W, det.H);
    let tooFarStreak = 0, biasCenter = false;

    let castsThisBatch = 0;
    // Break out as soon as we have a full batch and still need cook XP — the
    // outer loop will handle the cook. Otherwise keep fishing until fish XP
    // target is reached.
    while (true) {
      const cookDoneNow = (cookXpCount - baselineCookXp) >= COOK_TARGET;
      const needFishXp  = (fishXpCount - baselineFishXp) < FISH_TARGET;
      const haveBatch   = fishCount != null && fishCount >= COOK_BATCH;
      if (haveBatch && !cookDoneNow) { console.log(`  raw fish ${fishCount} >= ${COOK_BATCH} — heading to firepit`); break; }
      if (!needFishXp && cookDoneNow) break;

      let point, jitter;
      if (lockedPoint) { point = { x: lockedPoint.x * det.dpr, y: lockedPoint.y * det.dpr }; jitter = LOCKED_JITTER_PX; }
      else if (biasCenter) { point = pickBiasedCenterPoint(closest.blob, det.W, det.H); jitter = CLICK_JITTER_PX; }
      else { point = closest.point; jitter = CLICK_JITTER_PX; }

      const r = await castAt(point, det.dpr, jitter);
      castsThisBatch++;

      if (r.result === 'caught') {
        lockedMisses = 0; biasCenter = false; tooFarStreak = 0;
        if (!lockedPoint) { lockedPoint = { x: r.cssX, y: r.cssY }; console.log(`  >>> LOCKED at (${r.cssX},${r.cssY})`); }
        await sleep(randRange(POST_CATCH_PAUSE_MS));
      } else if (r.result === 'too_far') {
        if (lockedPoint) {
          lockedMisses++;
          if (lockedMisses >= LOCKED_MISS_RESET) { console.log(`  unlocking after ${lockedMisses} too_fars`); lockedPoint = null; break; }
          await sleep(randRange(POST_MISS_PAUSE_MS));
          continue;
        }
        tooFarStreak++;
        if (tooFarStreak >= TOO_FAR_BEFORE_WALK) {
          const walk = walkStepTarget(closest, det.W, det.H);
          await walkTo(Math.round(walk.x / det.dpr), Math.round(walk.y / det.dpr));
          break;
        }
        biasCenter = true;
        await sleep(randRange(POST_MISS_PAUSE_MS));
      } else if (r.result === 'moving') {
        await sleep(randRange(POST_MISS_PAUSE_MS));
      } else if (r.result === 'timeout') {
        if (lockedPoint) {
          lockedMisses++;
          if (lockedMisses >= LOCKED_MISS_RESET) { lockedPoint = null; break; }
        }
        await sleep(randRange(POST_MISS_PAUSE_MS));
      } else break;

      // Safety: if we've been at this for many casts and inventory hasn't moved,
      // re-detect to refresh state.
      if (castsThisBatch > 50) break;
    }
  }

  console.log(`\nfish XP gained: ${fishXpCount - baselineFishXp} | cook XP gained: ${cookXpCount - baselineCookXp}`);
  saveStats();
  process.exit(0);
})();
