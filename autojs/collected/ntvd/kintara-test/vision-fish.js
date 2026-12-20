// Vision-assisted auto-fisher.
// Loop:
//   1. (Re)equip rod if not equipped.
//   2. Screenshot, find the largest blue-water blob.
//   3. Click somewhere inside that blob — character walks and casts.
//   4. Wait for catch WS event (or timeout) and move on.
//   5. Pause when raw fish count hits FISH_THRESHOLD.
//
// First-run setup (you must do these before this works):
//   a) Sample water RGB:
//        node sample-color.js
//      then click a few water pixels in the game; paste values into WATER_TARGETS below.
//   b) Run the probe to find the catch event + rod-equip details:
//        node probe-fish.js
//      then equip your rod, cast and catch one fish. Note:
//        - the RECV res_evt frame on catch (evt/kind) → CATCH_EVENT
//        - the SENT frame when you equip the rod (or the inventory click coords)
//        - the resource key for raw fish (e.g. 'fish' or 'raw_fish') → FISH_RESOURCE_KEY
//   c) Edit the constants in the CONFIG block below.

const { chromium } = require('playwright');
const fs = require('fs');
const sharp = require('sharp');

const CDP_PORT = process.env.KINTARA_PORT || '9222';
const STATS_FILE = process.env.KINTARA_STATS_FILE || './stats-vision-fish.json';

// ============================================================================
// CONFIG — fill these in after running sample-color.js + probe-fish.js
// ============================================================================

// Water color targets. Sample a few water pixels with sample-color.js and add
// each one here. Tolerance is per-channel; widen if water has shading.
const WATER_TARGETS = [
  { rgb: [48, 89, 156],   tol: 15 },  // resting water (6 samples; r 46-50, g 86-92, b 153-158)
  { rgb: [107, 137, 184], tol: 15 },  // mouse-hover highlight on water (3 samples)
];

// WS event shape that fires when a fish is caught. Update after probe.
// Match returns true if this frame represents a successful catch.
// Server fires { t: 'fish_bite', fc, fr, ms } once per successful catch.
// fish count in backpack goes up by 1 each time this fires (verified via probe).
function isCatchEvent(d) {
  return d.t === 'fish_bite';
}

// Resource key in body.resources for raw fish (confirmed via probe).
const FISH_RESOURCE_KEY = 'fish';
const COOKED_RESOURCE_KEY = 'cooked_fish_meat';         // tracked only for display

// Rod-equip: loaded from tools-coords.json (recorded via record-tools.js).
// If the file is missing or doesn't have a 'fishing_rod' entry, bot assumes
// the rod is already equipped manually.
const TOOL_COORDS_FILE = process.env.KINTARA_TOOL_COORDS || './tools-coords.json';
let TOOL_EQUIP = null;
try {
  const tools = JSON.parse(require('fs').readFileSync(TOOL_COORDS_FILE, 'utf8'));
  if (tools.fishing_rod) TOOL_EQUIP = { mode: 'click', x: tools.fishing_rod.x, y: tools.fishing_rod.y };
} catch {}

// ============================================================================
// Vision config
// ============================================================================
const ERODE_ITERATIONS = 2;
const MIN_BLOB_PX = 200;                 // ignore tiny blue specks
const EXCLUDE_TOP_PX = 120;
const EXCLUDE_BOTTOM_FRAC = 0.30;
const EXCLUDE_MINIMAP_WH = 380;
const DOWNSCALE = 2;

// ============================================================================
// Fishing config
// ============================================================================
const CAST_TIMEOUT_MS = 45000;           // give up + recast if no catch in this long
const POST_CATCH_PAUSE_MS = [800, 1400];   // extra breathing room after catch animation clears
const CATCH_ANIM_WAIT_MS = 5000;           // max time to let the catch animation finish before recasting
const POST_MISS_PAUSE_MS  = [1000, 2000];
const CLICK_JITTER_PX = 4;               // jitter when finding a working spot
const LOCKED_JITTER_PX = 2;              // tight jitter once a spot has caught a fish (anti-detect variation)
const RECAST_SAME_SPOT_MAX = 9999;       // once locked we keep that spot forever
const TOO_FAR_BEFORE_WALK = 3;           // after this many "too far" alerts, walk closer
const LOCKED_MISS_RESET = 3;             // unlock after this many consecutive failures at a locked spot
const WALK_WAIT_MS = 8000;               // wait up to this long after walk-click for character to arrive

// Recovery (mirrors vision-auto)
const RECOVERY_TRIGGER_MS = 60000;
const RECOVERY_QUEUE_TIMEOUT_MS = 600000;
const LOADING_STUCK_MS = 60000;
const RECOVERY_MAX_ATTEMPTS = 20;

// Inventory
const FISH_THRESHOLD = parseInt(process.env.KINTARA_FISH_THRESHOLD || '10000', 10);
const FISH_RESUME_DELTA = 1000;

const sleep = ms => new Promise(r => setTimeout(r, ms));
const randInt = (lo, hi) => Math.floor(lo + Math.random() * (hi - lo + 1));
const randRange = ([a, b]) => a + Math.random() * (b - a);

// ============================================================================
// Stats
// ============================================================================
let stats = { lifetime: { caught: 0, missed: 0, casts: 0 }, firstRun: new Date().toISOString(), lastRun: new Date().toISOString() };
try { stats = { ...stats, ...JSON.parse(fs.readFileSync(STATS_FILE, 'utf8')) }; } catch {}
stats.lastRun = new Date().toISOString();
const saveStats = () => { try { fs.writeFileSync(STATS_FILE, JSON.stringify(stats, null, 2)); } catch {} };

// ============================================================================
// Detection: find the largest blue-water blob.
// ============================================================================
async function detectWaterBlobs(page) {
  const shot = await page.screenshot({ type: 'jpeg', quality: 80 });
  const meta = await sharp(shot).metadata();
  const origW = meta.width, origH = meta.height;
  const dpr = origW > 1500 ? 2 : 1;

  let pipeline = sharp(shot);
  if (DOWNSCALE > 1) pipeline = pipeline.resize(Math.floor(origW / DOWNSCALE), Math.floor(origH / DOWNSCALE), { kernel: 'nearest' });
  const { data, info } = await pipeline.raw().toBuffer({ resolveWithObject: true });
  const W = info.width, H = info.height, channels = info.channels;

  const mask = new Uint8Array(W * H);
  const yTop = Math.floor(EXCLUDE_TOP_PX / DOWNSCALE), yBot = Math.floor(H * (1 - EXCLUDE_BOTTOM_FRAC));
  const miniXStart = W - Math.floor(EXCLUDE_MINIMAP_WH / DOWNSCALE), miniYEnd = Math.floor(EXCLUDE_MINIMAP_WH / DOWNSCALE);
  const minPx = Math.max(20, Math.floor(MIN_BLOB_PX / (DOWNSCALE * DOWNSCALE)));

  for (let y = yTop; y < yBot; y++) {
    for (let x = 0; x < W; x++) {
      if (x >= miniXStart && y < miniYEnd) continue;
      const i = (y * W + x) * channels;
      const r = data[i], g = data[i + 1], b = data[i + 2];
      for (const t of WATER_TARGETS) {
        if (Math.abs(r - t.rgb[0]) <= t.tol && Math.abs(g - t.rgb[1]) <= t.tol && Math.abs(b - t.rgb[2]) <= t.tol) {
          mask[y * W + x] = 1;
          break;
        }
      }
    }
  }

  let eroded = mask;
  for (let iter = 0; iter < ERODE_ITERATIONS; iter++) {
    const next = new Uint8Array(W * H);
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
  const blobs = [];
  const sx = new Int32Array(W * H), sy = new Int32Array(W * H);
  for (let y = yTop; y < yBot; y++) {
    for (let x = 0; x < W; x++) {
      const idx = y * W + x;
      if (!eroded[idx] || visited[idx]) continue;
      let top = 0;
      sx[top] = x; sy[top] = y; top++;
      visited[idx] = 1;
      let sumX = 0, sumY = 0, count = 0;
      const pixels = [];
      while (top > 0) {
        top--;
        const cx = sx[top], cy = sy[top];
        sumX += cx; sumY += cy; count++;
        pixels.push([cx, cy]);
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
      if (count >= minPx) {
        blobs.push({
          cx: Math.round(sumX / count) * DOWNSCALE,
          cy: Math.round(sumY / count) * DOWNSCALE,
          size: count * DOWNSCALE * DOWNSCALE,
          pixels,                         // for random-pixel jitter; in DOWNSCALE space
        });
      }
    }
  }
  blobs.sort((a, b) => b.size - a.size);
  return { blobs, W: origW, H: origH, dpr };
}

// Find the single water pixel (across ALL blobs) closest to screen center —
// character lives there. Returns the pixel + which blob it came from. Blobs
// whose centroid is within ~80px of any `skipCentroids` entry are ignored
// (used to skip blobs we've already proved we can't walk to).
function findClosestWaterPixel(blobs, viewW, viewH, skipCentroids = []) {
  const cxDS = (viewW / 2) / DOWNSCALE, cyDS = (viewH / 2) / DOWNSCALE;
  let best = null, bestD = Infinity, bestBlob = null;
  const skipR2 = 80 * 80;
  const isSkipped = (b) => skipCentroids.some(s => (b.cx - s.cx) ** 2 + (b.cy - s.cy) ** 2 < skipR2);
  for (const b of blobs) {
    if (isSkipped(b)) continue;
    for (const p of b.pixels) {
      const d = (p[0] - cxDS) ** 2 + (p[1] - cyDS) ** 2;
      if (d < bestD) { bestD = d; best = p; bestBlob = b; }
    }
  }
  if (!best) return null;
  return {
    point: { x: best[0] * DOWNSCALE, y: best[1] * DOWNSCALE },
    blob: bestBlob,
    distancePx: Math.sqrt(bestD) * DOWNSCALE,
  };
}

// Pick a random pixel from the candidate blob, biased toward the screen-center
// edge (closest 15% to the character). Used after a "too far" alert.
function pickBiasedCenterPoint(blob, viewW, viewH) {
  const cxDS = (viewW / 2) / DOWNSCALE, cyDS = (viewH / 2) / DOWNSCALE;
  const scored = blob.pixels.map(p => [p, (p[0] - cxDS) ** 2 + (p[1] - cyDS) ** 2]);
  scored.sort((a, b) => a[1] - b[1]);
  const nearest = scored.slice(0, Math.max(5, Math.floor(scored.length * 0.15)));
  const px = nearest[randInt(0, nearest.length - 1)][0];
  return { x: px[0] * DOWNSCALE, y: px[1] * DOWNSCALE };
}

// Step toward the target water pixel: returns a point along the line from
// character (screen center) to the closest water pixel, but stops about
// `stopOffsetPx` short of the water so we don't walk into it.
function walkStepTarget(closest, viewW, viewH, stopOffsetPx = 80) {
  const cx = viewW / 2, cy = viewH / 2;
  const dx = closest.point.x - cx, dy = closest.point.y - cy;
  const dist = Math.hypot(dx, dy);
  if (dist < stopOffsetPx + 20) {
    // Already very close; nudge a tiny step.
    return { x: Math.round(cx + dx * 0.3), y: Math.round(cy + dy * 0.3) };
  }
  const t = (dist - stopOffsetPx) / dist;
  return { x: Math.round(cx + dx * t), y: Math.round(cy + dy * t) };
}

// ============================================================================
// Main
// ============================================================================
(async () => {
  const browser = await chromium.connectOverCDP(`http://localhost:${CDP_PORT}`);
  const ctx = browser.contexts()[0];
  const page = ctx.pages().find(p => p.url().includes('kintara.gg/play'));
  if (!page) { console.error('No /play tab'); process.exit(1); }
  console.log('Attached.');
  const cdp = await ctx.newCDPSession(page);
  await cdp.send('Network.enable');

  let lastWsFrame = Date.now();
  let lastGameReady = 0;
  let inRecovery = false;
  let lastCatchAt = 0;
  let charMov = false;
  let needsRodEquip = true;     // re-equip on first cast and after recovery

  cdp.on('Network.webSocketFrameSent', ({ response }) => {
    lastWsFrame = Date.now();
    try {
      const d = JSON.parse(response.payloadData);
      if (d.t === 'pos') charMov = !!d.mov;
    } catch {}
  });
  cdp.on('Network.webSocketFrameReceived', ({ response }) => {
    lastWsFrame = Date.now();
    try {
      const d = JSON.parse(response.payloadData);
      if (d.t === 'snap' && d.res) lastGameReady = Date.now();
      if (isCatchEvent(d)) lastCatchAt = Date.now();
    } catch {}
  });

  // ----- In-game text alerts -----
  // Poll visible page text and fire on each new appearance of these phrases.
  const ALERT_PATTERNS = {
    tooFar:     /get closer to (?:the )?water/i,
    lineOut:    /line out.{0,30}wait/i,
    reeling:    /you reel in the line/i,
    standStill: /stand still to fish/i,
    caught:     /caught a fish/i,
  };
  const lastAlerts = { tooFar: 0, lineOut: 0, reeling: 0, standStill: 0, caught: 0 };
  let alertsPresent = new Set();
  setInterval(async () => {
    const text = await page.evaluate(() => document.body.textContent || '').catch(() => '');
    const now = Date.now();
    const seen = new Set();
    for (const [k, re] of Object.entries(ALERT_PATTERNS)) {
      if (re.test(text)) {
        seen.add(k);
        if (!alertsPresent.has(k)) {
          lastAlerts[k] = now;
          console.log(`[ALERT] ${k}`);
        }
      }
    }
    alertsPresent = seen;
  }, 100);

  // Inventory tracker.
  let fishCount = 0, cookedCount = 0;
  let inventoryFull = false;
  cdp.on('Network.requestWillBeSent', (params) => {
    try {
      const url = params.request?.url || '';
      if (!url.includes('/api/auth/save-backpack')) return;
      const body = params.request?.postData;
      if (!body) return;
      const parsed = JSON.parse(body);
      const res = parsed.resources || {};
      const f = res[FISH_RESOURCE_KEY];
      const c = res[COOKED_RESOURCE_KEY];
      if (typeof f === 'number') {
        const firstReading = fishCount === 0 && f > 0;
        fishCount = f;
        if (firstReading) console.log(`[INV] tracker online — current ${FISH_RESOURCE_KEY}: ${f}`);
        if (!inventoryFull && f >= FISH_THRESHOLD) {
          inventoryFull = true;
          console.log(`\n>>> ${FISH_RESOURCE_KEY.toUpperCase()} AT ${f} >= ${FISH_THRESHOLD} — PAUSING. Cook + sell, then press SPACE in the game window to resume.\n`);
        }
        if (inventoryFull && f <= FISH_THRESHOLD - FISH_RESUME_DELTA) {
          inventoryFull = false;
          console.log(`[INV] ${FISH_RESOURCE_KEY} dropped to ${f} — auto-resuming.`);
        }
      }
      if (typeof c === 'number') cookedCount = c;
    } catch {}
  });
  setInterval(() => console.log(`[INV] ${FISH_RESOURCE_KEY}: ${fishCount} | ${COOKED_RESOURCE_KEY}: ${cookedCount}`), 10 * 60 * 1000);

  // SPACE manual resume.
  await page.exposeFunction('__resumeFromInventory', () => {
    if (inventoryFull) { inventoryFull = false; console.log('[INV] manual resume via SPACE'); }
  });
  const inventoryInstaller = `(() => {
    if (window.__invListenerInstalled) return; window.__invListenerInstalled = true;
    document.addEventListener('keydown', e => {
      if (e.code === 'Space' && window.__resumeFromInventory) { e.preventDefault(); window.__resumeFromInventory(); }
    }, true);
  })();`;
  await page.addInitScript(inventoryInstaller);
  await page.evaluate(inventoryInstaller).catch(() => {});

  // ----- Recovery (reload + smart server-pick) — copied from vision-auto -----
  const detectScreen = async () => page.evaluate(() => {
    const t = (document.body.textContent || '').toUpperCase();
    if (t.includes('SOMETHING WENT WRONG') || t.includes('CONNECTION ERROR') || t.includes('COULD NOT')) return 'error';
    if (t.includes('SELECT A SERVER') || t.includes('CHOOSE YOUR REALM')) return 'serverSelect';
    if (t.includes('YOU ARE IN QUEUE')) return 'queue';
    if (t.includes('LOADING GAME CODE')) return 'loading';
    return 'unknown';
  }).catch(() => 'unknown');

  const scrollServerList = () => page.evaluate(async () => {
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
    const max = scroller.scrollHeight;
    for (let y = 0; y < max; y += 300) { scroller.scrollTop = y; await new Promise(r => setTimeout(r, 80)); }
    scroller.scrollTop = 0; await new Promise(r => setTimeout(r, 200));
    return true;
  }).catch(() => false);

  const pickBestServer = () => page.evaluate(() => {
    const all = Array.from(document.querySelectorAll('body *'));
    const skipStatuses = ['MEMBERS ONLY', 'REQUIRES LEVEL'];
    const candidates = [];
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
    let card = best.el;
    for (let i = 0; i < 8; i++) {
      if (/SERVER \d+/i.test(card.textContent || '') && !/MEMBERS ONLY|REQUIRES LEVEL/i.test(card.textContent || '')) break;
      if (!card.parentElement) break;
      card = card.parentElement;
    }
    const nameMatch = (card.textContent || '').match(/SERVER (\d+)/i);
    const name = nameMatch ? `SERVER ${nameMatch[1]}` : '?';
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

      const cardsDeadline = Date.now() + 30000;
      let cardsAppeared = false;
      while (Date.now() < cardsDeadline) {
        const has = await page.evaluate(() => {
          const t = (document.body.textContent || '').toUpperCase();
          return /OPEN[^]{0,5}JOIN INSTANTLY/.test(t) || /QUEUE OPENS/.test(t) || /\d+\s*IN QUEUE/.test(t);
        }).catch(() => false);
        if (has) { cardsAppeared = true; break; }
        await sleep(1000);
      }
      if (!cardsAppeared) { console.log('[RECOVER] no server cards appeared in 30s — hard reload'); continue; }

      await scrollServerList();
      const picked = await pickBestServer();
      if (!picked) { console.log('[RECOVER] could not pick a server — retry'); continue; }
      console.log(`[RECOVER] picked ${picked.name} (${picked.category}${picked.queueNum != null ? ' #' + picked.queueNum : ''})`);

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
        needsRodEquip = true;   // re-equip after every recovery
        return;
      }
      if (errored) { console.log('[RECOVER] error during queue — hard reload'); continue; }
      console.log(`[RECOVER] queue timeout — retry`);
    }
    console.log(`[RECOVER] exhausted ${RECOVERY_MAX_ATTEMPTS} attempts. Pausing.`);
    inRecovery = false;
    lastWsFrame = Date.now();
  }

  setInterval(() => {
    if (!inRecovery && Date.now() - lastWsFrame > RECOVERY_TRIGGER_MS) recover();
  }, 5000);

  // ----- Rod equipping -----
  async function equipRodIfNeeded() {
    if (!needsRodEquip) return;
    if (!TOOL_EQUIP) {
      console.log(`[ROD] no tools-coords.json fishing_rod entry — assuming equipped manually`);
      needsRodEquip = false; return;
    }
    console.log(`[ROD] clicking fishing_rod slot at (${TOOL_EQUIP.x}, ${TOOL_EQUIP.y})`);
    await page.mouse.click(TOOL_EQUIP.x, TOOL_EQUIP.y);
    await sleep(400);
    needsRodEquip = false;
  }

  // ----- Session loop -----
  const sessionStart = Date.now();
  let sessionCaught = 0, sessionMissed = 0, sessionCasts = 0;
  setInterval(() => {
    const m = (Date.now() - sessionStart) / 60000;
    const fph = m > 0 ? (sessionCaught / m * 60).toFixed(0) : '0';
    console.log(`[${m.toFixed(0)}m] caught ${sessionCaught} (~${fph}/hr) | miss ${sessionMissed} | casts ${sessionCasts} | ${FISH_RESOURCE_KEY} ${fishCount} | lifetime ${stats.lifetime.caught}`);
    saveStats();
  }, 60000);
  process.on('SIGINT', () => { saveStats(); console.log(`\ncaught ${sessionCaught} | missed ${sessionMissed}`); process.exit(0); });

  // After a bite, the game runs an auto-reel animation: "you reel in the line"
  // and "line out - waiting for a bite" toasts may both be on screen briefly.
  // Clicking during this window cancels the catch sequence. Hold until both
  // toasts have cleared (or we hit a hard ceiling).
  async function waitForCatchAnimation() {
    const end = Date.now() + CATCH_ANIM_WAIT_MS;
    while (Date.now() < end) {
      if (!alertsPresent.has('lineOut') && !alertsPresent.has('reeling')) break;
      await sleep(150);
    }
    await sleep(300);   // small buffer past the toast disappearance
  }

  // State machine driven by in-game alerts + fish_bite WS event.
  // Returns one of: caught | too_far | moving | timeout | interrupted.
  // The returned object includes the actual cssX/cssY clicked so the caller
  // can lock onto a successful spot.
  async function castAt(point, dpr, jitterPx = CLICK_JITTER_PX) {
    // Wait until character is stopped before casting (avoids "stand still" alert).
    const stopDeadline = Date.now() + 5000;
    while (charMov && Date.now() < stopDeadline) await sleep(100);

    const cssX = Math.round(point.x / dpr) + randInt(-jitterPx, jitterPx);
    const cssY = Math.round(point.y / dpr) + randInt(-jitterPx, jitterPx);
    const castT = Date.now();

    // Give the game ~600ms to surface its auto-recast toast before checking.
    const recheckEnd = Date.now() + 600;
    while (Date.now() < recheckEnd) {
      if (alertsPresent.has('lineOut')) break;
      await sleep(80);
    }
    // If a line is already out (game auto-recast after last catch), skip the
    // click — clicking would reel and cancel that cast. Just wait for a bite.
    if (alertsPresent.has('lineOut')) {
      console.log(`    line already out — waiting passively for bite (no click)`);
      const deadline = castT + CAST_TIMEOUT_MS;
      while (Date.now() < deadline) {
        if (lastCatchAt > castT || lastAlerts.caught > castT) { return { result: 'caught', cssX, cssY }; }
        if (inRecovery || inventoryFull) return { result: 'interrupted', cssX, cssY };
        await sleep(200);
      }
      return { result: 'timeout', cssX, cssY };
    }

    await page.mouse.click(cssX, cssY);
    sessionCasts++;
    stats.lifetime.casts++;

    // Phase 1: wait for `lineOut` confirmation that the cast actually took.
    // The click may trigger a walk first, so we stay in phase 1 while the
    // character is moving (up to a hard ceiling). If we never see lineOut,
    // we treat it as too_far — phase 2 is only entered on confirmed cast.
    const phase1HardEnd = castT + 12000;
    let sawLineOut = false;
    while (Date.now() < phase1HardEnd) {
      // Check success signals BEFORE failure signals: when a fish catches, the
      // game often shows "line out" and "you reel in the line" in the same poll
      // cycle. We want the success to win that race.
      if (lastAlerts.lineOut    > castT) { sawLineOut = true; break; }
      if (lastCatchAt > castT || lastAlerts.caught > castT) {
        await waitForCatchAnimation();
        return { result: 'caught', cssX, cssY };
      }
      if (lastAlerts.tooFar     > castT) return { result: 'too_far', cssX, cssY };
      if (lastAlerts.standStill > castT) { await sleep(800); return { result: 'moving', cssX, cssY }; }
      // Note: 'reeling' is intentionally not a failure — the game also shows
      // "you reel in the line" as part of the natural catch animation.
      if (inRecovery || inventoryFull) return { result: 'interrupted', cssX, cssY };
      // Past the basic 4s window: stay in phase 1 only while still walking.
      if (Date.now() - castT > 4000 && !charMov) break;
      await sleep(120);
    }
    if (!sawLineOut) {
      // Cast never confirmed. Don't burn 45s waiting for a bite that won't come.
      return { result: 'too_far', cssX, cssY, silent: true };
    }

    // Phase 2: cast is CONFIRMED (lineOut seen). DO NOT click again or we'll
    // reel and waste the cast. Only signals that matter now are fish_bite/
    // caught alert (success) or true timeout. Any 'tooFar' alert here is a
    // stray (e.g. leftover toast or unrelated movement) — ignore it.
    const deadline = castT + CAST_TIMEOUT_MS;
    while (Date.now() < deadline) {
      if (lastCatchAt > castT || lastAlerts.caught > castT) {
        await waitForCatchAnimation();
        return { result: 'caught', cssX, cssY };
      }
      if (inRecovery || inventoryFull) return { result: 'interrupted', cssX, cssY };
      await sleep(200);
    }
    return { result: 'timeout', cssX, cssY };
  }

  // Click a walk target and confirm the character actually started moving.
  // If the click lands on an obstacle (tree, rock) the game silently ignores it
  // and charMov never goes true. Retry at lateral offsets before giving up.
  // Returns true if movement was observed, false otherwise.
  async function walkTo(cssX, cssY) {
    const attempts = [
      [cssX, cssY],
      [cssX + 40, cssY], [cssX - 40, cssY],
      [cssX, cssY + 40], [cssX, cssY - 40],
      [cssX + 40, cssY + 40], [cssX - 40, cssY - 40],
    ];
    for (const [tx, ty] of attempts) {
      console.log(`  walking toward (${tx},${ty})`);
      const clickT = Date.now();
      await page.mouse.click(tx, ty);
      // Give the game ~800ms to register the click and start the walk.
      let moved = false;
      const checkUntil = Date.now() + 800;
      while (Date.now() < checkUntil) {
        if (charMov) { moved = true; break; }
        await sleep(80);
      }
      if (moved) {
        // Walk in progress — wait for it to finish.
        const start = Date.now();
        while (charMov && Date.now() - start < WALK_WAIT_MS) await sleep(150);
        await sleep(300);
        return true;
      }
      console.log(`    (${tx},${ty}) didn't move character — trying offset`);
    }
    console.log(`  walk failed: every click on/near (${cssX},${cssY}) was blocked`);
    return false;
  }

  // Blobs whose centroid we've proven unreachable this session. Reset on each
  // successful catch (character may have moved, world may have changed).
  let unreachableBlobs = [];

  while (true) {
    if (inRecovery)    { await sleep(2000); continue; }
    if (inventoryFull) { await sleep(2000); continue; }

    await equipRodIfNeeded();

    const det = await detectWaterBlobs(page);
    if (!det.blobs.length) {
      const screen = await detectScreen();
      if (screen === 'error' || screen === 'serverSelect' || screen === 'queue' || screen === 'loading') {
        console.log(`  no water + on '${screen}' screen → recovery`);
        await recover();
        continue;
      }
      console.log(`  no water visible — resting 5s`);
      await sleep(5000);
      continue;
    }
    let closest = findClosestWaterPixel(det.blobs, det.W, det.H, unreachableBlobs);
    if (!closest) {
      console.log(`  all ${det.blobs.length} visible blobs are unreachable — clearing blacklist + resting`);
      unreachableBlobs = [];
      await sleep(5000);
      continue;
    }
    console.log(`  ${det.blobs.length} blob(s); closest reachable water at (${closest.point.x},${closest.point.y}) dist=${closest.distancePx.toFixed(0)}px${unreachableBlobs.length ? ` [skipping ${unreachableBlobs.length} unreachable]` : ''}`);

    // lockedPoint is in CSS px (already / dpr). Once we catch a fish at a
    // spot, we keep clicking there forever (with tiny jitter for variation).
    let lockedPoint = null;
    let lockedMisses = 0;
    let biasCenter = false;
    let tooFarStreak = 0;

    for (let i = 0; i < RECAST_SAME_SPOT_MAX; i++) {
      if (inRecovery || inventoryFull) break;

      let point, jitter;
      if (lockedPoint) {
        point = { x: lockedPoint.x * det.dpr, y: lockedPoint.y * det.dpr };  // castAt divides by dpr
        jitter = LOCKED_JITTER_PX;
      } else if (biasCenter) {
        point = pickBiasedCenterPoint(closest.blob, det.W, det.H);
        jitter = CLICK_JITTER_PX;
      } else {
        point = closest.point;
        jitter = CLICK_JITTER_PX;
      }

      const r = await castAt(point, det.dpr, jitter);

      if (r.result === 'caught') {
        sessionCaught++; stats.lifetime.caught++;
        biasCenter = false; tooFarStreak = 0; lockedMisses = 0;
        unreachableBlobs = [];
        if (!lockedPoint) {
          lockedPoint = { x: r.cssX, y: r.cssY };
          console.log(`  >>> LOCKED ON spot (${r.cssX},${r.cssY}) — will keep fishing here with ±${LOCKED_JITTER_PX}px jitter`);
        }
        await sleep(randRange(POST_CATCH_PAUSE_MS));

      } else if (r.result === 'too_far') {
        if (lockedPoint) {
          // A proven spot just reported too_far. Almost certainly a phantom
          // alert. Don't abandon the spot — count it as a miss and retry.
          lockedMisses++;
          if (lockedMisses >= LOCKED_MISS_RESET) {
            console.log(`  ${lockedMisses} too_fars at locked spot — unlocking + re-detect`);
            lockedPoint = null;
            break;
          }
          console.log(`  locked spot too_far (${lockedMisses}/${LOCKED_MISS_RESET}) — retry same spot`);
          await sleep(randRange(POST_MISS_PAUSE_MS));
          continue;
        }
        tooFarStreak++;
        if (tooFarStreak >= TOO_FAR_BEFORE_WALK) {
          // Walk closer. If the walk-target is an obstacle (tree etc) and the
          // character doesn't actually move, blacklist this blob so the next
          // detection picks a different one.
          const walk = walkStepTarget(closest, det.W, det.H);
          const moved = await walkTo(Math.round(walk.x / det.dpr), Math.round(walk.y / det.dpr));
          if (!moved) {
            console.log(`  blob at (${closest.blob.cx},${closest.blob.cy}) is unreachable — blacklisting`);
            unreachableBlobs.push({ cx: closest.blob.cx, cy: closest.blob.cy });
          } else {
            console.log(`  walked closer — re-detect`);
          }
          break;   // exit inner loop → re-screenshot next iteration
        } else {
          biasCenter = true;
          console.log(`  too far — biasing toward screen center (streak ${tooFarStreak})`);
        }
        await sleep(randRange(POST_MISS_PAUSE_MS));

      } else if (r.result === 'moving') {
        console.log(`  character moving — waiting for stillness`);
        await sleep(randRange(POST_MISS_PAUSE_MS));

      } else if (r.result === 'timeout') {
        sessionMissed++; stats.lifetime.missed = (stats.lifetime.missed || 0) + 1;
        if (lockedPoint) {
          lockedMisses++;
          if (lockedMisses >= LOCKED_MISS_RESET) {
            console.log(`  ${lockedMisses} timeouts at locked spot — unlocking + re-detect`);
            lockedPoint = null;
            break;
          }
          console.log(`  locked spot timeout (${lockedMisses}/${LOCKED_MISS_RESET}) — retry`);
        } else {
          console.log(`  cast timeout — recasting`);
        }
        await sleep(randRange(POST_MISS_PAUSE_MS));

      } else {
        break;
      }
    }
  }
})();
