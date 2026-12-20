// Vision-based tree chopper: detects tree canopies in screenshots, clicks the nearest,
// uses WS events to confirm chops, re-screenshots periodically to refresh the cluster map.
const { chromium } = require('playwright');
const fs = require('fs');
const sharp = require('sharp');

// ---- Configuration ----------------------------------------------------------
const CDP_PORT = process.env.KINTARA_PORT || '9222';
const STATS_FILE = process.env.KINTARA_STATS_FILE || './stats-vision.json';

// Canopy color targets (sampled from sample-highlight.js).
const TARGETS = [
  { rgb: [21, 99, 11],  tol: 12 },
  { rgb: [33, 126, 23], tol: 10 },
];
const ERODE_ITERATIONS = 2;             // reduce CPU; 2 still separates touching trees well
const MIN_CLUSTER_PX = 15;
const MAX_CLUSTER_PX = 10000;
// Device-pixel exclusion (screenshot is at canvas device resolution, usually 2x CSS).
const EXCLUDE_TOP_PX = 120;
const EXCLUDE_BOTTOM_FRAC = 0.30;
const EXCLUDE_MINIMAP_WH = 380;

// Click behavior
const CLICK_JITTER_PX = 5;
const SPAM_SPEED_MS = [200, 167, 133];
const SPAM_JITTER_MS = 25;
const POST_TREE_PAUSE_MS = [40, 120];
const PER_TREE_TIMEOUT_MS = 10000;
const MAX_WALK_WAIT_MS = 15000;
const IDLE_GIVEUP_MS = 1000;             // 1s after char stops without harv_hit = miss
const STICKY_RADIUS_PX = 250;            // after a chop, prefer trees within this radius of last chop
const MAX_TARGET_DISTANCE_PX = 800;      // hard cap on tree distance (in device pixels)
const BLACKLIST_TTL_MS = 30000;          // skip clicked-but-failed spots for this long
const BLACKLIST_RADIUS_PX = 30;          // ignore clusters within this many device px of a blacklisted spot
const RESCREENSHOT_AFTER_MS = 10000;     // refresh cluster map at least this often
const NO_CANOPY_REST_MS = 3000;          // if no clusters at all, sleep then re-screenshot

const sleep = ms => new Promise(r => setTimeout(r, ms));
const randInt = (lo, hi) => Math.floor(lo + Math.random() * (hi - lo + 1));
const randRange = ([a, b]) => a + Math.random() * (b - a);

// ---- Stats ------------------------------------------------------------------
let stats = { lifetime: { chopped: 0, missed: 0, idle: 0 }, firstRun: new Date().toISOString(), lastRun: new Date().toISOString() };
try { stats = { ...stats, ...JSON.parse(fs.readFileSync(STATS_FILE, 'utf8')) }; } catch {}
stats.lastRun = new Date().toISOString();
const saveStats = () => { try { fs.writeFileSync(STATS_FILE, JSON.stringify(stats, null, 2)); } catch {} };

// ---- Cluster detection ------------------------------------------------------
async function detectClusters(page) {
  const shot = await page.screenshot({ type: 'png' });
  const img = sharp(shot);
  const meta = await img.metadata();
  const W = meta.width, H = meta.height;
  const { data, info } = await img.raw().toBuffer({ resolveWithObject: true });
  const channels = info.channels;
  const dpr = W > 1500 ? 2 : 1;

  // Build mask
  const mask = new Uint8Array(W * H);
  const yTop = EXCLUDE_TOP_PX;
  const yBot = Math.floor(H * (1 - EXCLUDE_BOTTOM_FRAC));
  const miniXStart = W - EXCLUDE_MINIMAP_WH;
  const miniYEnd = EXCLUDE_MINIMAP_WH;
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

  // Erode to separate touching trees
  let eroded = mask;
  for (let iter = 0; iter < ERODE_ITERATIONS; iter++) {
    const next = new Uint8Array(W * H);
    for (let y = 1; y < H - 1; y++) {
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

  // Flood-fill clusters
  const visited = new Uint8Array(W * H);
  const clusters = [];
  const sx = new Int32Array(W * H), sy = new Int32Array(W * H);
  for (let y = 0; y < H; y++) {
    for (let x = 0; x < W; x++) {
      const idx = y * W + x;
      if (!eroded[idx] || visited[idx]) continue;
      let top = 0;
      sx[top] = x; sy[top] = y; top++;
      visited[idx] = 1;
      let sumX = 0, sumY = 0, count = 0;
      let maxY = y;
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
      if (count >= MIN_CLUSTER_PX && count <= MAX_CLUSTER_PX) {
        // Click at horizontal centroid, vertical bottom of canopy (trunk base — the tree's actual tile).
        clusters.push({ cx: Math.round(sumX / count), cy: maxY, size: count });
      }
    }
  }
  // Return in DEVICE pixel coords + dpr so caller can convert for clicks.
  return { clusters, W, H, dpr };
}

// ---- Main -------------------------------------------------------------------
(async () => {
  const browser = await chromium.connectOverCDP(`http://localhost:${CDP_PORT}`);
  const ctx = browser.contexts()[0];
  const page = ctx.pages().find(p => p.url().includes('kintara.gg/play'));
  if (!page) { console.error('No /play tab'); process.exit(1); }
  console.log('Attached.');
  const cdp = await ctx.newCDPSession(page);
  await cdp.send('Network.enable');

  // WS state
  let charMov = false;
  let lastHarv = null;
  cdp.on('Network.webSocketFrameSent', ({ response }) => {
    try {
      const d = JSON.parse(response.payloadData);
      if (d.t === 'pos') charMov = !!d.mov;
      if (d.t === 'harv_hit') {
        const tile = d.keys?.[0];
        if (tile) lastHarv = { tile, t: Date.now() };
      }
    } catch {}
  });
  const dead = new Map();
  const wearByTile = new Map();    // tile -> last wear timestamp; signals chop progress
  cdp.on('Network.webSocketFrameReceived', ({ response }) => {
    try {
      const d = JSON.parse(response.payloadData);
      if (d.t === 'res_evt' && d.evt === 'clear') {
        const k = d.keys?.[0]; if (k) dead.set(k, Date.now());
      }
      if (d.t === 'res_evt' && d.evt === 'wear' && d.keys?.[0]) {
        wearByTile.set(d.keys[0], Date.now());
      }
    } catch {}
  });

  // Blacklist of failed click spots (in device pixel coords)
  const blacklist = [];

  // Stats counters
  let sessionChopped = 0, sessionMissed = 0, sessionSkipped = 0;
  let lastChopAt = Date.now();
  const sessionStart = Date.now();
  let lastMinChopped = 0;
  setInterval(() => {
    const m = (Date.now() - sessionStart) / 60000;
    const tph = m > 0 ? (sessionChopped / m * 60).toFixed(0) : '0';
    const delta = sessionChopped - lastMinChopped;
    lastMinChopped = sessionChopped;
    const stuckMin = ((Date.now() - lastChopAt) / 60000).toFixed(1);
    console.log(`[${m.toFixed(0)}m] last-min +${delta} | chopped ${sessionChopped} (~${tph}/hr) | miss ${sessionMissed} | lifetime ${stats.lifetime.chopped} | stuck ${stuckMin}m`);
    saveStats();
  }, 60000);

  process.on('SIGINT', () => { saveStats(); console.log(`\nchopped ${sessionChopped} | missed ${sessionMissed}`); process.exit(0); });

  // ---- Loop -----------------------------------------------------------------
  let lastDetection = { clusters: [], W: 0, H: 0, dpr: 2, t: 0 };
  let lastClickDevice = null;   // {x, y} in device px, for "nearest from here" picks
  let cycle = 0;

  while (true) {
    cycle++;
    const now = Date.now();

    // Re-screenshot if stale, no remaining clusters, or first cycle.
    if (now - lastDetection.t > RESCREENSHOT_AFTER_MS || lastDetection.clusters.length === 0) {
      const det = await detectClusters(page);
      lastDetection = { ...det, t: Date.now() };
      console.log(`[${cycle}] detected ${det.clusters.length} clusters (${det.W}x${det.H} dpr=${det.dpr})`);
      // Expire blacklist
      for (let i = blacklist.length - 1; i >= 0; i--) {
        if (Date.now() - blacklist[i].t > BLACKLIST_TTL_MS) blacklist.splice(i, 1);
      }
      if (det.clusters.length === 0) {
        console.log(`  no canopy on screen — resting ${NO_CANOPY_REST_MS}ms`);
        await sleep(NO_CANOPY_REST_MS);
        continue;
      }
    }

    const { clusters, W, H, dpr } = lastDetection;
    // Origin for "nearest" picks: last successful click, else canvas center.
    const origin = lastClickDevice || { x: Math.floor(W / 2), y: Math.floor(H / 2) };

    // Filter out blacklisted clusters
    const eligible = clusters.filter(c =>
      !blacklist.some(b => Math.hypot(c.cx - b.x, c.cy - b.y) < BLACKLIST_RADIUS_PX)
    );
    if (!eligible.length) {
      console.log(`[${cycle}] all clusters blacklisted — resting ${NO_CANOPY_REST_MS}ms before re-screenshot`);
      await sleep(NO_CANOPY_REST_MS);
      lastDetection.t = 0;
      continue;
    }
    // Prefer trees within STICKY_RADIUS of last click. Fall back to any-distance if cluster is depleted.
    const sticky = eligible.filter(c => Math.hypot(c.cx - origin.x, c.cy - origin.y) <= STICKY_RADIUS_PX);
    const pool = sticky.length > 0 ? sticky : eligible;
    pool.sort((a, b) => Math.hypot(a.cx - origin.x, a.cy - origin.y) - Math.hypot(b.cx - origin.x, b.cy - origin.y));
    const target = pool[0];
    const targetDist = Math.hypot(target.cx - origin.x, target.cy - origin.y);
    // If the picked tree is far AND we didn't already have a "sticky" set, force a re-screenshot
    // before committing to a long walk — maybe new nearby trees came into view.
    if (sticky.length === 0 && targetDist > STICKY_RADIUS_PX) {
      if (Date.now() - lastDetection.t > 1500) {
        console.log(`[${cycle}] nearest is far (${targetDist.toFixed(0)}px) — refreshing screenshot first`);
        lastDetection.t = 0;
        continue;
      }
    }
    if (targetDist > MAX_TARGET_DISTANCE_PX) {
      console.log(`[${cycle}] nearest tree too far (${targetDist.toFixed(0)}px) — resting`);
      await sleep(NO_CANOPY_REST_MS);
      lastDetection.t = 0;
      continue;
    }

    // Remove this cluster from the list immediately so we don't repeat it
    lastDetection.clusters = clusters.filter(c => c !== target);

    // Convert device px to CSS px for the click
    const cssX = Math.round(target.cx / dpr) + randInt(-CLICK_JITTER_PX, CLICK_JITTER_PX);
    const cssY = Math.round(target.cy / dpr) + randInt(-CLICK_JITTER_PX, CLICK_JITTER_PX);
    console.log(`[${cycle}] -> tree at device(${target.cx},${target.cy}) css(${cssX},${cssY}) size=${target.size} d=${targetDist.toFixed(0)}`);
    const clickT = Date.now();
    await page.mouse.click(cssX, cssY);

    // Phase 1: wait for harv_hit. While char is moving, keep waiting. Once char stops + 1s no hit → miss.
    let hitTile = null;
    let lastMovingAt = clickT;
    const hardDeadline = clickT + MAX_WALK_WAIT_MS;
    while (Date.now() < hardDeadline) {
      if (lastHarv && lastHarv.t > clickT) { hitTile = lastHarv.tile; break; }
      if (charMov) lastMovingAt = Date.now();
      if (Date.now() - lastMovingAt > IDLE_GIVEUP_MS) break;
      await sleep(80);
    }
    if (!hitTile) {
      sessionMissed++; stats.lifetime.missed = (stats.lifetime.missed || 0) + 1;
      console.log(`  ✗ arrived but no tree`);
      blacklist.push({ x: target.cx, y: target.cy, t: Date.now() });
      await sleep(randRange(POST_TREE_PAUSE_MS));
      continue;
    }

    // Kick off a background detection of the NEXT cluster while we're still chopping this one.
    // It refreshes lastDetection in-place when it resolves, so the next loop iteration
    // has a fresh map without paying the screenshot-detect latency.
    let bgDetect = null;
    if (Date.now() - lastDetection.t > 2000) {
      bgDetect = detectClusters(page).then(det => {
        lastDetection = { ...det, t: Date.now() };
      }).catch(() => {});
    }

    // Phase 2: spam-click. Exit early if no wear progress for 1.5s (something's wrong).
    const speedMs = SPAM_SPEED_MS[randInt(0, SPAM_SPEED_MS.length - 1)];
    const tile = hitTile;
    const chopDeadline = clickT + PER_TREE_TIMEOUT_MS;
    wearByTile.delete(tile); // reset so we only see fresh wear
    let lastWearAt = clickT;
    while (Date.now() < chopDeadline) {
      const at = dead.get(tile);
      if (at && at > clickT) break;
      const wt = wearByTile.get(tile);
      if (wt) lastWearAt = wt;
      if (Date.now() - lastWearAt > 1500) break; // chop stalled — bail
      await page.mouse.click(cssX, cssY);
      await sleep(speedMs + randInt(-SPAM_JITTER_MS, SPAM_JITTER_MS));
    }
    if (bgDetect) await bgDetect;       // ensure detection is done before next iteration
    const at = dead.get(tile);
    if (at && at > clickT) {
      sessionChopped++; stats.lifetime.chopped++;
      lastChopAt = Date.now();
      lastClickDevice = { x: target.cx, y: target.cy };
      console.log(`  ✓ chopped ${tile} (session ${sessionChopped})`);
    } else {
      sessionMissed++; stats.lifetime.missed = (stats.lifetime.missed || 0) + 1;
      console.log(`  ✗ chop started but no clear`);
    }

    await sleep(randRange(POST_TREE_PAUSE_MS));
  }
})();
