const { chromium } = require('playwright');
const fs = require('fs');

const TILE_OFFSET = 30;
const CALIB_FILE = './tile-calibration.json';
let W_HALF = 29, H_HALF = 16;
let CAMERA = { x: 419, y: -272 };
try {
  const c = JSON.parse(fs.readFileSync(CALIB_FILE, 'utf8'));
  W_HALF = c.W_HALF; H_HALF = c.H_HALF; CAMERA = c.CAMERA;
  console.log(`Loaded calibration: W=${W_HALF} H=${H_HALF} cam=(${CAMERA.x},${CAMERA.y})`);
} catch {
  console.log(`No ${CALIB_FILE} — run \`node calibrate-tiles.js\` first.`);
  process.exit(1);
}
let VIEW = { xMin: 20, xMax: 720, yMin: 50, yMax: 510 }; // Refined at startup from real canvas dims.
const MAX_TILE_DIST = 20;
const DEAD_TTL = 30000;
const SHOT_DIR = './shots';
try { fs.mkdirSync(SHOT_DIR, { recursive: true }); } catch (e) {}

const sleep = ms => new Promise(r => setTimeout(r, ms));
const randInt = (lo, hi) => Math.floor(lo + Math.random() * (hi - lo));
const onScreen = s => s.x >= VIEW.xMin && s.x <= VIEW.xMax && s.y >= VIEW.yMin && s.y <= VIEW.yMax;

function tileToScreen(col, row) {
  return {
    x: Math.round((col - row) * W_HALF + CAMERA.x),
    y: Math.round((col + row) * H_HALF + CAMERA.y),
  };
}

(async () => {
  const browser = await chromium.connectOverCDP('http://localhost:9222');
  const context = browser.contexts()[0];
  const page = context.pages().find(p => p.url().includes('kintara.gg/play'));
  if (!page) throw new Error('No kintara.gg/play tab.');
  console.log('Attached.');
  const cdp = await context.newCDPSession(page);
  await cdp.send('Network.enable');

  let charPos = null, resources = null, userId = null;
  const dead = new Map();         // tile -> clearedAt (ms). Expires after DEAD_TTL.
  const missed = new Map();
  let lastClick = null;           // {cx, cy, t, targetK} — bot's most recent click
  let userClick = null;           // {cx, cy, t} — most recent click that wasn't from the bot
  let lastHarv = null;
  let totalChopped = 0;
  let snapKeysLogged = false, clearKeyLogged = false;
  const startTime = Date.now();

  // Listen for actual mouse clicks in the page. User clicks set userClick; bot clicks within
  // ~150ms of a recorded lastClick are recognized as our own and ignored here.
  await page.exposeFunction('__botSawClick', (x, y) => {
    if (lastClick && Date.now() - lastClick.t < 200 && Math.abs(x - lastClick.cx) < 4 && Math.abs(y - lastClick.cy) < 4) return;
    userClick = { cx: x, cy: y, t: Date.now() };
    console.log(`  [user click @ ${x},${y}]`);
  });
  const installer = `(() => {
    if (window.__botClickInstalled) return;
    window.__botClickInstalled = true;
    document.addEventListener('mousedown', e => {
      if (window.__botSawClick) window.__botSawClick(Math.round(e.clientX), Math.round(e.clientY));
    }, true);
  })();`;
  await page.addInitScript(installer);
  await page.evaluate(installer).catch(() => {});

  cdp.on('Network.webSocketFrameSent', ({ response }) => {
    try {
      const d = JSON.parse(response.payloadData);
      if (d.t === 'pos') {
        charPos = { x: d.x, z: d.z, mov: d.mov };
      }
      if (d.t === 'harv_hit') {
        const tile = d.keys?.[0];
        if (!tile) return;
        lastHarv = { tile, t: Date.now() };
        // Calibration is locked from tile-calibration.json. No auto-drift on harv_hit.

        if (!userId && d.actionProof) {
          try {
            const p = JSON.parse(Buffer.from(d.actionProof.split('.')[1], 'base64').toString('utf8'));
            userId = p.a;
            console.log(`user id: ${userId}`);
          } catch (e) {}
        }
      }
    } catch (e) {}
  });
  cdp.on('Network.webSocketFrameReceived', ({ response }) => {
    try {
      const d = JSON.parse(response.payloadData);
      if (d.t === 'snap' && d.res) {
        resources = d.res;
        if (!snapKeysLogged) {
          const sample = Array.isArray(resources)
            ? resources.slice(0, 3).map(r => r.keys?.[0] || r.k)
            : Object.keys(resources).slice(0, 3);
          console.log(`  [snap sample keys] ${JSON.stringify(sample)}`);
          snapKeysLogged = true;
        }
      }
      if (d.t === 'res_evt' && d.evt === 'clear') {
        const k = d.keys?.[0];
        if (k) {
          dead.set(k, Date.now());
          if (!clearKeyLogged) {
            console.log(`  [first clear key] ${JSON.stringify(k)}`);
            clearKeyLogged = true;
          }
        }
      }
      if (d.t === 'res_evt' && d.evt === 'spawn' && d.kind === 'tree') {
        const k = d.keys?.[0];
        if (k) {
          // Respawned — undo the death so it's a candidate again.
          dead.delete(k);
          missed.delete(k);
        }
      }
    } catch (e) {}
  });

  // Detect actual canvas dimensions and shrink VIEW to exclude top/bottom UI bars.
  try {
    const dims = await page.evaluate(() => {
      const c = document.querySelector('canvas');
      const r = c.getBoundingClientRect();
      return { w: Math.round(r.width), h: Math.round(r.height) };
    });
    VIEW = { xMin: 20, xMax: dims.w - 20, yMin: 60, yMax: Math.round(dims.h - dims.h * 0.30) };
    console.log(`Canvas ${dims.w}x${dims.h} -> VIEW ${JSON.stringify(VIEW)}`);
  } catch (e) { console.log(`canvas-size detect failed: ${e.message}`); }

  console.log('Waiting for snap + pos...');
  while (!resources || !charPos) await sleep(300);
  console.log(`Ready. char (${charPos.x},${charPos.z}) cam (${CAMERA.x},${CAMERA.y})`);
  console.log(`(Click any tree manually in the game to calibrate the camera.)`);

  setInterval(() => {
    const mins = ((Date.now() - startTime) / 60000).toFixed(1);
    const rate = totalChopped > 0 ? (totalChopped / (Date.now() - startTime) * 3600000).toFixed(0) : '0';
    console.log(`\n--- ${totalChopped} chopped in ${mins}m (~${rate}/hr) ---\n`);
  }, 5 * 60 * 1000);

  let cycle = 0;
  while (true) {
    cycle++;
    const now = Date.now();
    for (const [k, e] of missed) if (now > e.until) missed.delete(k);
    for (const [k, t] of dead) if (now - t > DEAD_TTL) dead.delete(k);

    // Wait until the character is stationary before issuing a new click — prevents the
    // walk-redirect storm where every cycle yanks the character to a new place.
    while (charPos.mov) await sleep(150);

    const cCol = charPos.x + TILE_OFFSET, cRow = charPos.z + TILE_OFFSET;
    const entries = Array.isArray(resources)
      ? resources.map(r => [r.keys?.[0] || r.k, r])
      : Object.entries(resources);
    const candidates = entries
      .filter(([k, r]) => k && (r.kind || r.k) === 'tree' && !dead.has(k) && !missed.has(k))
      .map(([k]) => {
        const [col, row] = k.split(',').map(Number);
        return { k, col, row, s: tileToScreen(col, row), d: Math.hypot(col - cCol, row - cRow) };
      })
      .sort((a, b) => a.d - b.d);

    const reachable = candidates.filter(c => c.d <= MAX_TILE_DIST && onScreen(c.s));
    if (!reachable.length) {
      if (cycle % 5 === 0) {
        const top3 = candidates.slice(0, 3).map(c => `${c.k}@d=${c.d.toFixed(1)}/(${c.s.x},${c.s.y})${onScreen(c.s) ? '' : '✗off'}`).join(' ');
        console.log(`[${cycle}] no nearby. char tile≈(${cCol.toFixed(1)},${cRow.toFixed(1)}) dead=${dead.size} missed=${missed.size} candidates=${candidates.length}`);
        console.log(`       top3: ${top3}`);
      }
      await sleep(1500);
      continue;
    }
    const target = reachable[0];

    const cx = target.s.x + randInt(-2, 2);
    const cy = target.s.y + randInt(-2, 2);
    console.log(`[${cycle}] -> ${target.k} (d=${target.d.toFixed(1)}) (${cx},${cy})`);
    const clickT = Date.now();
    lastClick = { cx, cy, t: clickT, targetK: target.k };
    await page.mouse.click(cx, cy);

    // Wait for server to clear our tile. Timeout scales with tile distance (walk takes time).
    const timeout = 4000 + target.d * 500;
    const dl = clickT + timeout;
    while (Date.now() < dl) {
      if (dead.has(target.k)) break;
      await sleep(100);
    }
    if (dead.has(target.k)) {
      totalChopped++;
      console.log(`  ✓ ${target.k} (total: ${totalChopped})`);
    } else {
      const sawOurHarv = lastHarv && lastHarv.t > clickT && lastHarv.tile === target.k;
      console.log(`  ✗ ${target.k} ${sawOurHarv ? 'chop started, no clear' : 'never started'}`);
      missed.set(target.k, { until: Date.now() + 30000 });
      // Capture screenshot with click annotation so we can see what the bot saw.
      if (!sawOurHarv) {
        try {
          await page.evaluate(({x, y}) => {
            const d = document.createElement('div');
            d.id = '__botdot';
            d.style.cssText = `position:fixed;left:${x-10}px;top:${y-10}px;width:20px;height:20px;border:3px solid red;border-radius:50%;pointer-events:none;z-index:99999;`;
            document.body.appendChild(d);
          }, { x: cx, y: cy });
          const shotPath = `${SHOT_DIR}/c${cycle}-${target.k.replace(',', '_')}.png`;
          await page.screenshot({ path: shotPath });
          await page.evaluate(() => document.getElementById('__botdot')?.remove());
          console.log(`  📸 ${shotPath}`);
        } catch (e) { console.log(`  screenshot err: ${e.message}`); }
      }
    }
  }
})();
