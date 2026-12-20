// Detection-only debug. Takes a screenshot, finds brown tree-stump clusters, and saves
// an annotated PNG with a red dot at each cluster center. No clicks are sent.
//
// Tunables — sample a real stump pixel and adjust if detection is off.
// From actual bot screenshot palette: canopy is R 16-48, G 88-152, B 8-32.
// Grass is brighter (R 72+, B 64+) so these targets cleanly exclude it.
// Sampled tree-canopy colors via sample-highlight.js.
const TARGETS = [
  { rgb: [21, 99, 11],   tol: 12 },  // dominant green canopy (covers most trees)
  { rgb: [33, 126, 23],  tol: 10 },  // lighter canopy variant
];
const MIN_CLUSTER_PX = 15;           // even tiny fragments — many trees show only a sliver of dark green
const MAX_CLUSTER_PX = 10000;
// All these are in DEVICE pixels (screenshot is at canvas device resolution, ~2× CSS).
const EXCLUDE_TOP_PX = 120;          // skip top UI bar
const EXCLUDE_BOTTOM_FRAC = 0.30;    // skip bottom 30% (inventory + chat)
const EXCLUDE_MINIMAP_WH = 380;      // top-right corner square — covers minimap fully at dpr=2

const { chromium } = require('playwright');
const fs = require('fs');
const sharp = require('sharp');
const CDP_PORT = process.env.KINTARA_PORT || '9222';
const OUT_DIR = './shots';
if (!fs.existsSync(OUT_DIR)) fs.mkdirSync(OUT_DIR, { recursive: true });

(async () => {
  const browser = await chromium.connectOverCDP(`http://localhost:${CDP_PORT}`);
  const ctx = browser.contexts()[0];
  const page = ctx.pages().find(p => p.url().includes('kintara.gg/play'));
  if (!page) { console.error('No /play tab'); process.exit(1); }
  console.log('Attached. Taking screenshot...');

  const shot = await page.screenshot({ type: 'png' });
  const img = sharp(shot);
  const meta = await img.metadata();
  const W = meta.width, H = meta.height;
  console.log(`Canvas: ${W}x${H}`);

  // Raw RGBA buffer
  const { data, info } = await img.raw().toBuffer({ resolveWithObject: true });
  const channels = info.channels;
  const yTop = EXCLUDE_TOP_PX;
  const yBot = Math.floor(H * (1 - EXCLUDE_BOTTOM_FRAC));
  const miniXStart = W - EXCLUDE_MINIMAP_WH;
  const miniYEnd = EXCLUDE_MINIMAP_WH;

  // Build binary mask of any pixel matching ANY target color.
  const mask = new Uint8Array(W * H);
  let maskedCount = 0;
  for (let y = yTop; y < yBot; y++) {
    for (let x = 0; x < W; x++) {
      if (x >= miniXStart && y < miniYEnd) continue; // skip minimap area
      const i = (y * W + x) * channels;
      const r = data[i], g = data[i + 1], b = data[i + 2];
      for (const t of TARGETS) {
        if (Math.abs(r - t.rgb[0]) <= t.tol &&
            Math.abs(g - t.rgb[1]) <= t.tol &&
            Math.abs(b - t.rgb[2]) <= t.tol) {
          mask[y * W + x] = 1;
          maskedCount++;
          break;
        }
      }
    }
  }
  console.log(`Pixels matching canopy targets: ${maskedCount}`);

  // Erode the mask N times to disconnect trees whose canopies merely touch at edges.
  const ERODE_ITERATIONS = 3;
  let eroded = mask;
  for (let iter = 0; iter < ERODE_ITERATIONS; iter++) {
    const next = new Uint8Array(W * H);
    for (let y = 1; y < H - 1; y++) {
      for (let x = 1; x < W - 1; x++) {
        if (!eroded[y * W + x]) continue;
        let allMasked = true;
        for (let dy = -1; dy <= 1 && allMasked; dy++) {
          for (let dx = -1; dx <= 1 && allMasked; dx++) {
            if (!eroded[(y + dy) * W + (x + dx)]) allMasked = false;
          }
        }
        if (allMasked) next[y * W + x] = 1;
      }
    }
    eroded = next;
  }

  // Connected-component flood-fill clustering on the ERODED mask.
  const visited = new Uint8Array(W * H);
  const clusters = [];
  const stackX = new Int32Array(W * H);
  const stackY = new Int32Array(W * H);
  for (let y = 0; y < H; y++) {
    for (let x = 0; x < W; x++) {
      const idx = y * W + x;
      if (!eroded[idx] || visited[idx]) continue;
      let top = 0;
      stackX[top] = x; stackY[top] = y; top++;
      visited[idx] = 1;
      let sumX = 0, sumY = 0, count = 0;
      let minX = x, maxX = x, minY = y, maxY = y;
      while (top > 0) {
        top--;
        const cx = stackX[top], cy = stackY[top];
        sumX += cx; sumY += cy; count++;
        if (cx < minX) minX = cx; if (cx > maxX) maxX = cx;
        if (cy < minY) minY = cy; if (cy > maxY) maxY = cy;
        const neighbors = [[1,0],[-1,0],[0,1],[0,-1]];
        for (const [dx, dy] of neighbors) {
          const nx = cx + dx, ny = cy + dy;
          if (nx < 0 || ny < 0 || nx >= W || ny >= H) continue;
          const nidx = ny * W + nx;
          if (visited[nidx] || !eroded[nidx]) continue;
          visited[nidx] = 1;
          stackX[top] = nx; stackY[top] = ny; top++;
        }
      }
      if (count >= MIN_CLUSTER_PX && count <= MAX_CLUSTER_PX) {
        clusters.push({ cx: Math.round(sumX / count), cy: Math.round(sumY / count), size: count, w: maxX - minX + 1, h: maxY - minY + 1 });
      }
    }
  }
  console.log(`Clusters in size range [${MIN_CLUSTER_PX}, ${MAX_CLUSTER_PX}]: ${clusters.length}`);

  // Annotate: tint every matched pixel red (raw mask), then a yellow dot at each cluster center.
  const out = Buffer.from(data); // RGBA copy
  for (let y = 0; y < H; y++) {
    for (let x = 0; x < W; x++) {
      if (!mask[y * W + x]) continue;
      const i = (y * W + x) * channels;
      out[i] = 255; out[i + 1] = 0; out[i + 2] = 0;     // pure red for matched pixels
    }
  }
  // Big magenta cross with black outline at each cluster center.
  for (const c of clusters) {
    for (let dy = -10; dy <= 10; dy++) {
      for (let dx = -10; dx <= 10; dx++) {
        const isCross = (Math.abs(dx) <= 1 || Math.abs(dy) <= 1);
        const isOutline = (Math.abs(dx) <= 2 || Math.abs(dy) <= 2) && !isCross;
        if (!isCross && !isOutline) continue;
        const x = c.cx + dx, y = c.cy + dy;
        if (x < 0 || y < 0 || x >= W || y >= H) continue;
        const i = (y * W + x) * channels;
        if (isCross) { out[i] = 0; out[i + 1] = 255; out[i + 2] = 255; }   // bright cyan
        else         { out[i] = 0; out[i + 1] = 0;   out[i + 2] = 0; }     // black outline
      }
    }
  }
  const outPath = `${OUT_DIR}/vision-debug.png`;
  await sharp(out, { raw: { width: W, height: H, channels } }).png().toFile(outPath);
  console.log(`Saved ${outPath}`);
  if (clusters.length) {
    console.log('First 10 clusters (center, size, bbox):');
    for (const c of clusters.slice(0, 10)) console.log(`  (${c.cx},${c.cy}) size=${c.size} ${c.w}x${c.h}`);
  }
  process.exit(0);
})();
