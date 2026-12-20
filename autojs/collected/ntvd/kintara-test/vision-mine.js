// Vision-assisted auto-routing miner.
// Adapted from vision-auto.js (tree chopper).
// 1. Take screenshot, detect rock clusters by gray color.
// 2. Click the rock closest to screen center (character position).
// 3. Spam-click until the WS reports clear/stall, then redetect and pick the next closest.
// 4. Manual-route override: user-clicked rocks can arm a fixed route (40+ clicks).
//
// NOTE: Tune TARGETS by sampling rock pixels with `node sample-color.js`.
// Initial guesses below are placeholders — confirm against the live game.

const { chromium } = require('playwright');
const fs = require('fs');
const sharp = require('sharp');

const CDP_PORT = process.env.KINTARA_PORT || '9222';
const STATS_FILE = process.env.KINTARA_STATS_FILE || './stats-vision-mine.json';
const TOOL_COORDS_FILE = process.env.KINTARA_TOOL_COORDS || './tools-coords.json';

let PICKAXE_EQUIP = null;
try {
  const tools = JSON.parse(fs.readFileSync(TOOL_COORDS_FILE, 'utf8'));
  if (tools.pickaxe) PICKAXE_EQUIP = { x: tools.pickaxe.x, y: tools.pickaxe.y };
} catch {}

// ---- Vision config -----------------------------------------------------------
// Rocks are warm gray (R >= G >= B). Stone and coal mine identically, so a
// single pair of bands covering shadow + lit faces is enough.
// Tuned from sample-color.js: 13 click samples spanning two clusters.
// Two non-overlapping bands: dark shadow + lit face. Mid-gray (~65,62,58)
// is deliberately skipped because it also matches the campfire.
const TARGETS = [
  { rgb: [50, 47, 43], tol: 10 },   // shadow side — R[40,60]
  { rgb: [93, 91, 89], tol: 10 },   // lit face   — R[83,103]
];
const ERODE_ITERATIONS = 1;        // rocks are small/scattered; 2 erosions wiped most
const MIN_CLUSTER_PX = 8;          // smaller floor catches individual rock highlights
const MAX_CLUSTER_PX = 40000;      // allow merged rock outcrops
const EXCLUDE_TOP_PX = 120;
const EXCLUDE_BOTTOM_FRAC = 0.30;
const EXCLUDE_MINIMAP_WH = 380;
const DOWNSCALE = 2;

// ---- Targeting config ------------------------------------------------------
const REDETECT_AFTER_EACH_ROCK = true;    // closest-first mode: redetect every iteration
const SKIP_EVERY_N_ROCKS = 25;            // anti-detection: occasionally skip the closest

// ---- Mine config -----------------------------------------------------------
const CLICK_JITTER_PX = 2;
const SPAM_SPEED_MS = [200, 167, 133];
const SPAM_JITTER_MS = 25;
const POST_ROCK_PAUSE_MS = [20, 80];
const PER_ROCK_TIMEOUT_MS = 12000;        // mining tends to be slower than chopping
const MAX_WALK_WAIT_MS = 15000;
const IDLE_GIVEUP_MS = 2000;
const WEAR_STALL_MS = 3000;

// ---- Recovery config -------------------------------------------------------
const RECOVERY_TRIGGER_MS = 60000;
const RECOVERY_QUEUE_TIMEOUT_MS = 600000;
const LOADING_STUCK_MS = 60000;
const RECOVERY_MAX_ATTEMPTS = 20;

// ---- Inventory config ------------------------------------------------------
// Combined stone+coal threshold (whichever fills first will trigger pause via
// either resource crossing). Override via env.
const STONE_THRESHOLD = parseInt(process.env.KINTARA_STONE_THRESHOLD || '19000', 10);
const COAL_THRESHOLD  = parseInt(process.env.KINTARA_COAL_THRESHOLD  || '19000', 10);
const RESUME_DELTA = 1000;

// Exit after this many session mines (0 = run forever). Used by orchestrator.
const MINE_TARGET = parseInt(process.env.KINTARA_MINE_TARGET || '0', 10);

const sleep = ms => new Promise(r => setTimeout(r, ms));
const randInt = (lo, hi) => Math.floor(lo + Math.random() * (hi - lo + 1));
const randRange = ([a, b]) => a + Math.random() * (b - a);

// ---- Stats ----------------------------------------------------------------
let stats = { lifetime: { mined: 0, missed: 0, sessions: 0 }, firstRun: new Date().toISOString(), lastRun: new Date().toISOString() };
try { stats = { ...stats, ...JSON.parse(fs.readFileSync(STATS_FILE, 'utf8')) }; } catch {}
stats.lastRun = new Date().toISOString();
const saveStats = () => { try { fs.writeFileSync(STATS_FILE, JSON.stringify(stats, null, 2)); } catch {} };

// ---- Detection -------------------------------------------------------------
async function detectClusters(page) {
  const shot = await page.screenshot({ type: 'jpeg', quality: 80 });
  const meta = await sharp(shot).metadata();
  const origW = meta.width, origH = meta.height;
  const dpr = origW > 1500 ? 2 : 1;
  let pipeline = sharp(shot);
  if (DOWNSCALE > 1) pipeline = pipeline.resize(Math.floor(origW / DOWNSCALE), Math.floor(origH / DOWNSCALE), { kernel: 'nearest' });
  const { data, info } = await pipeline.raw().toBuffer({ resolveWithObject: true });
  const W = info.width, H = info.height;
  const channels = info.channels;

  const mask = new Uint8Array(W * H);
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
  const clusters = [];
  const sx = new Int32Array(W * H), sy = new Int32Array(W * H);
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
        clusters.push({
          cx: Math.round(sumX / count) * DOWNSCALE,
          cy: maxY * DOWNSCALE,
          size: count * DOWNSCALE * DOWNSCALE,
        });
      }
    }
  }
  return { clusters, W: origW, H: origH, dpr };
}

// Pick the cluster closest to screen center (character is ~always centered).
// Returns { target, dpr, W, H } or null.
function pickClosest(detection, excludeKeys = new Set()) {
  const { clusters, W, H, dpr } = detection;
  if (!clusters.length) return null;
  const ccx = W / 2, ccy = H / 2;
  let best = null, bd = Infinity;
  for (const c of clusters) {
    const key = `${c.cx},${c.cy}`;
    if (excludeKeys.has(key)) continue;
    const d = Math.hypot(c.cx - ccx, c.cy - ccy);
    if (d < bd) { bd = d; best = c; }
  }
  if (!best) return null;
  return { target: best, dpr, W, H };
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
  let needsPickaxeEquip = true;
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

  // Inventory tracker: stone + coal.
  let stoneCount = 0, coalCount = 0;
  let inventoryFull = false;
  cdp.on('Network.requestWillBeSent', (params) => {
    try {
      const url = params.request?.url || '';
      if (!url.includes('/api/auth/save-backpack')) return;
      const body = params.request?.postData;
      if (!body) return;
      const parsed = JSON.parse(body);
      const s = parsed.resources?.stone;
      const c = parsed.resources?.coal;
      const haveStone = typeof s === 'number';
      const haveCoal  = typeof c === 'number';
      if (!haveStone && !haveCoal) return;
      const firstReading = stoneCount === 0 && coalCount === 0 && ((s || 0) + (c || 0)) > 0;
      if (haveStone) stoneCount = s;
      if (haveCoal)  coalCount  = c;
      if (firstReading) console.log(`[INV] tracker online — stone:${stoneCount} coal:${coalCount}`);
      const stoneFull = stoneCount >= STONE_THRESHOLD;
      const coalFull  = coalCount  >= COAL_THRESHOLD;
      if (!inventoryFull && (stoneFull || coalFull)) {
        inventoryFull = true;
        const which = stoneFull && coalFull ? 'STONE+COAL' : stoneFull ? 'STONE' : 'COAL';
        console.log(`\n>>> ${which} FULL (stone:${stoneCount}/${STONE_THRESHOLD} coal:${coalCount}/${COAL_THRESHOLD}) — PAUSING. List items manually, then press SPACE to resume.\n`);
      }
      if (inventoryFull
          && stoneCount <= STONE_THRESHOLD - RESUME_DELTA
          && coalCount  <= COAL_THRESHOLD  - RESUME_DELTA) {
        inventoryFull = false;
        console.log(`[INV] both resources below resume threshold (stone:${stoneCount} coal:${coalCount}) — auto-resuming.`);
      }
    } catch {}
  });
  setInterval(() => console.log(`[INV] stone:${stoneCount} coal:${coalCount}`), 10 * 60 * 1000);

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

  // ---- Recovery ----------------------------------------------------------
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
    for (let y = 0; y < max; y += 300) {
      scroller.scrollTop = y;
      await new Promise(r => setTimeout(r, 80));
    }
    scroller.scrollTop = 0;
    await new Promise(r => setTimeout(r, 200));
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

      await scrollServerList();
      const picked = await pickBestServer();
      if (!picked) { console.log('[RECOVER] could not pick a server — retry'); continue; }
      console.log(`[RECOVER] picked ${picked.name} (${picked.category}${picked.queueNum ? ' #' + picked.queueNum : ''})`);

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
        needsPickaxeEquip = true;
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

  let sessionMined = 0, sessionMissed = 0;
  const sessionStart = Date.now();
  setInterval(() => {
    const m = (Date.now() - sessionStart) / 60000;
    const rph = m > 0 ? (sessionMined / m * 60).toFixed(0) : '0';
    console.log(`[${m.toFixed(0)}m] mined ${sessionMined} (~${rph}/hr) | miss ${sessionMissed} | stone:${stoneCount} coal:${coalCount} | lifetime ${stats.lifetime.mined}`);
    saveStats();
  }, 60000);

  process.on('SIGINT', () => { saveStats(); console.log(`\nmined ${sessionMined} | missed ${sessionMissed}`); process.exit(0); });

  async function equipPickaxeIfNeeded() {
    if (!needsPickaxeEquip) return;
    if (!PICKAXE_EQUIP) { console.log(`[PICK] no tools-coords.json pickaxe entry — assuming equipped manually`); needsPickaxeEquip = false; return; }
    console.log(`[PICK] clicking pickaxe slot at (${PICKAXE_EQUIP.x},${PICKAXE_EQUIP.y})`);
    await page.mouse.click(PICKAXE_EQUIP.x, PICKAXE_EQUIP.y);
    await sleep(400);
    needsPickaxeEquip = false;
  }

  async function mineOne(target, dpr) {
    const cssX = Math.round(target.cx / dpr) + randInt(-CLICK_JITTER_PX, CLICK_JITTER_PX);
    const cssY = Math.round(target.cy / dpr) + randInt(-CLICK_JITTER_PX, CLICK_JITTER_PX);
    const clickT = Date.now();
    await page.mouse.click(cssX, cssY);

    // Phase 1: wait for harv_hit while character walks.
    let hitTile = null, lastMovingAt = clickT;
    const hardDeadline = clickT + MAX_WALK_WAIT_MS;
    while (Date.now() < hardDeadline) {
      if (lastHarv && lastHarv.t > clickT) { hitTile = lastHarv.tile; break; }
      if (charMov) lastMovingAt = Date.now();
      if (Date.now() - lastMovingAt > IDLE_GIVEUP_MS) break;
      await sleep(80);
    }
    if (!hitTile) return { result: 'miss' };

    // Phase 2: one click is enough — game auto-continues. Just wait for the
    // clear event or a wear stall.
    const mineDeadline = clickT + PER_ROCK_TIMEOUT_MS;
    wearByTile.set(hitTile, clickT);
    let lastWearAt = clickT;
    while (Date.now() < mineDeadline) {
      const at = dead.get(hitTile);
      if (at && at > clickT) break;
      const wt = wearByTile.get(hitTile);
      if (wt && wt > lastWearAt) lastWearAt = wt;
      if (Date.now() - lastWearAt > WEAR_STALL_MS) break;
      await sleep(120);
    }
    const at = dead.get(hitTile);
    return at && at > clickT ? { result: 'mined', tile: hitTile } : { result: 'stalled' };
  }

  // ---- Main loop --------------------------------------------------------
  // Closest-first vision mode: every iteration, detect & pick the closest rock.
  let rockCount = 0;
  const recentlyDeadKeys = new Set();   // ignore clusters at same spot as freshly-cleared rock
  while (true) {
    if (inRecovery)    { await sleep(2000); continue; }
    if (inventoryFull) { await sleep(2000); continue; }
    await equipPickaxeIfNeeded();

    let target = null, dpr = 2;

    const det = await detectClusters(page);
    console.log(`  detect: ${det.clusters.length} clusters`);
    const picked = pickClosest(det, recentlyDeadKeys);
    if (!picked) {
      const screen = await detectScreen();
      if (screen === 'error' || screen === 'serverSelect' || screen === 'queue' || screen === 'loading') {
        console.log(`  no rocks + on '${screen}' screen → triggering recovery now`);
        await recover();
        continue;
      }
      console.log(`  no rocks visible (${det.clusters.length} clusters total) — resting 3s`);
      recentlyDeadKeys.clear();
      await sleep(3000);
      continue;
    }
    target = picked.target;
    dpr = picked.dpr;
    // Anti-detection: occasionally skip the closest and let next-loop pick again.
    if (rockCount > 0 && rockCount % SKIP_EVERY_N_ROCKS === 0) {
      console.log(`  skipping closest rock at (${target.cx},${target.cy}) (anti-detection)`);
      recentlyDeadKeys.add(`${target.cx},${target.cy}`);
      rockCount++;
      await sleep(randRange(POST_ROCK_PAUSE_MS));
      continue;
    }

    const r = await mineOne(target, dpr);
    rockCount++;
    if (r.result === 'mined') {
      sessionMined++; stats.lifetime.mined++;
      if (MINE_TARGET > 0 && sessionMined >= MINE_TARGET) {
        console.log(`\n>>> MINE_TARGET ${MINE_TARGET} reached (mined ${sessionMined}). Exiting.`);
        saveStats();
        process.exit(0);
      }
      // Mark this screen position as "just cleared" so the next detect won't re-click it
      // before the cleared sprite fades.
      recentlyDeadKeys.add(`${target.cx},${target.cy}`);
      if (recentlyDeadKeys.size > 20) {
        const first = recentlyDeadKeys.values().next().value;
        recentlyDeadKeys.delete(first);
      }
    } else {
      sessionMissed++; stats.lifetime.missed = (stats.lifetime.missed || 0) + 1;
      // On miss/stall, also block this spot briefly so we don't loop on it.
      recentlyDeadKeys.add(`${target.cx},${target.cy}`);
    }
    await sleep(randRange(POST_ROCK_PAUSE_MS));
  }
})();
