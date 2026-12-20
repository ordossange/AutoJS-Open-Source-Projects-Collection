// Calibrate tile-size + camera offset by observing N user clicks + their harv_hit responses.
// Solves cx = (col-row)*W + Cx  and  cy = (col+row)*H + Cy  via least squares.
const { chromium } = require('playwright');
const fs = require('fs');
const sleep = ms => new Promise(r => setTimeout(r, ms));

const OUT_FILE = './tile-calibration.json';
const TARGET_PAIRS = 4;     // collect this many click→tile pairs before solving
const PAIR_WINDOW_MS = 5000; // max ms between a click and its harv_hit

(async () => {
  const browser = await chromium.connectOverCDP('http://localhost:9222');
  const ctx = browser.contexts()[0];
  const page = ctx.pages().find(p => p.url().includes('kintara.gg/play'));
  if (!page) { console.error('No /play tab'); process.exit(1); }
  console.log('Attached to:', page.url());

  // DOM click listener
  let lastClick = null;
  const pairs = [];
  await page.exposeFunction('__calClick', (x, y) => {
    lastClick = { x, y, t: Date.now() };
    console.log(`  click @ ${x},${y}`);
  });
  const installer = `(() => {
    if (window.__calInstalled) return; window.__calInstalled = true;
    document.addEventListener('mousedown', e => {
      if (window.__calClick) window.__calClick(Math.round(e.clientX), Math.round(e.clientY));
    }, true);
  })();`;
  await page.addInitScript(installer);
  await page.evaluate(installer).catch(() => {});

  // WS listener
  const cdp = await ctx.newCDPSession(page);
  await cdp.send('Network.enable');
  cdp.on('Network.webSocketFrameSent', ({ response }) => {
    try {
      const d = JSON.parse(response.payloadData);
      if (d.t !== 'harv_hit') return;
      if (!lastClick) return; // already consumed by a previous harv_hit
      if (Date.now() - lastClick.t > PAIR_WINDOW_MS) { lastClick = null; return; }
      const tile = d.keys?.[0];
      if (!tile) return;
      const [col, row] = tile.split(',').map(Number);
      if (Number.isNaN(col) || Number.isNaN(row)) return;
      const pair = { tile, col, row, cx: lastClick.x, cy: lastClick.y, t: Date.now() };
      pairs.push(pair);
      lastClick = null; // each click contributes at most ONE pair
      console.log(`  PAIR #${pairs.length}: click(${pair.cx},${pair.cy}) -> tile[${tile}]`);
    } catch {}
  });

  console.log(`\nClick ${TARGET_PAIRS} different trees (spread across the screen — top-left, bottom-right, etc.).`);
  console.log(`Each click + chop confirmation produces one pair. Avoid clicking the same tile twice in a row.\n`);

  while (pairs.length < TARGET_PAIRS) await sleep(300);

  console.log(`\nSolving from ${pairs.length} pairs...`);
  const uniqueA = new Set(pairs.map(p => p.col - p.row)).size;
  const uniqueB = new Set(pairs.map(p => p.col + p.row)).size;
  console.log(`Diversity: ${uniqueA} unique col-row values, ${uniqueB} unique col+row values.`);
  if (uniqueA < 3 || uniqueB < 3) {
    console.log(`⚠ Low diversity — the linear fit is under-constrained. Re-run and click trees in:`);
    console.log(`  - top-LEFT (small col, big row)`);
    console.log(`  - top-RIGHT (big col, small row)`);
    console.log(`  - bottom-LEFT (small col, small row)`);
    console.log(`  - bottom-RIGHT (big col, big row)`);
  }
  // X regression: cx_i = a_i * W + Cx,  a_i = col_i - row_i
  // Y regression: cy_i = b_i * H + Cy,  b_i = col_i + row_i
  const fit = (xs, ys) => {
    const n = xs.length;
    const sx = xs.reduce((s,v) => s+v, 0);
    const sy = ys.reduce((s,v) => s+v, 0);
    const sxx = xs.reduce((s,v) => s+v*v, 0);
    const sxy = xs.reduce((s,v,i) => s+v*ys[i], 0);
    const denom = n * sxx - sx * sx;
    if (Math.abs(denom) < 1e-9) return null; // can't solve — all clicks had same a or b
    const slope = (n * sxy - sx * sy) / denom;
    const intercept = (sy - slope * sx) / n;
    return { slope, intercept };
  };
  const a = pairs.map(p => p.col - p.row);
  const b = pairs.map(p => p.col + p.row);
  const cxs = pairs.map(p => p.cx);
  const cys = pairs.map(p => p.cy);
  const fx = fit(a, cxs);
  const fy = fit(b, cys);
  if (!fx || !fy) {
    console.error('Could not solve. Your clicks didn’t span enough tile diversity. Re-run and click trees in different rows AND columns.');
    process.exit(1);
  }

  const calib = {
    W_HALF: Math.round(fx.slope * 100) / 100,
    H_HALF: Math.round(fy.slope * 100) / 100,
    CAMERA: {
      x: Math.round(fx.intercept * 100) / 100,
      y: Math.round(fy.intercept * 100) / 100,
    },
    pairs,
  };
  console.log(`\nResult:  W_HALF=${calib.W_HALF}  H_HALF=${calib.H_HALF}  CAMERA=(${calib.CAMERA.x}, ${calib.CAMERA.y})`);

  // Sanity check: residuals
  let maxErr = 0;
  for (const p of pairs) {
    const predX = (p.col - p.row) * calib.W_HALF + calib.CAMERA.x;
    const predY = (p.col + p.row) * calib.H_HALF + calib.CAMERA.y;
    const err = Math.hypot(predX - p.cx, predY - p.cy);
    if (err > maxErr) maxErr = err;
  }
  console.log(`Max residual across pairs: ${maxErr.toFixed(1)}px`);
  if (maxErr > 20) console.log(`  ⚠ large residual — calibration may be poor. Recalibrate with more careful clicks.`);

  fs.writeFileSync(OUT_FILE, JSON.stringify(calib, null, 2));
  console.log(`\nSaved to ${OUT_FILE}`);
  process.exit(0);
})();
