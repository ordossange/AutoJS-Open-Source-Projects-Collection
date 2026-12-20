// Click colors in the game; every click ADDS to the highlights so they persist on-screen.
const { chromium } = require('playwright');
const sharp = require('sharp');

const TOL = 12;
const CDP_PORT = process.env.KINTARA_PORT || '9222';

(async () => {
  const browser = await chromium.connectOverCDP(`http://localhost:${CDP_PORT}`);
  const page = browser.contexts()[0].pages().find(p => p.url().includes('kintara.gg/play'));
  if (!page) { console.error('No /play tab'); process.exit(1); }

  await page.exposeFunction('__hlAt', async (cx, cy) => {
    try {
      const shot = await page.screenshot({ type: 'png' });
      const img = sharp(shot);
      const meta = await img.metadata();
      const W = meta.width, H = meta.height;
      const { data, info } = await img.raw().toBuffer({ resolveWithObject: true });
      const dpr = W > 1500 ? 2 : 1;
      const cssW = Math.floor(W / dpr), cssH = Math.floor(H / dpr);
      const dx = cx * dpr, dy = cy * dpr;
      if (dx < 0 || dy < 0 || dx >= W || dy >= H) { console.log(`Click out of bounds`); return; }
      const i = (dy * W + dx) * info.channels;
      const r = data[i], g = data[i + 1], b = data[i + 2];

      console.log(`Click (${cx},${cy}) RGB(${r},${g},${b})`);

      const overlay = Buffer.alloc(cssW * cssH * 4, 0);
      let matched = 0;
      for (let y = 0; y < H; y++) {
        for (let x = 0; x < W; x++) {
          const j = (y * W + x) * info.channels;
          if (Math.abs(data[j] - r) <= TOL && Math.abs(data[j + 1] - g) <= TOL && Math.abs(data[j + 2] - b) <= TOL) {
            const ox = Math.floor(x / dpr), oy = Math.floor(y / dpr);
            const oi = (oy * cssW + ox) * 4;
            overlay[oi] = 255; overlay[oi + 1] = 0; overlay[oi + 2] = 0; overlay[oi + 3] = 200;
            matched++;
          }
        }
      }
      const png = await sharp(overlay, { raw: { width: cssW, height: cssH, channels: 4 } }).png().toBuffer();
      const url = `data:image/png;base64,${png.toString('base64')}`;
      await page.evaluate(({ url, w, h }) => {
        let i = document.getElementById('__hlOverlay');
        if (!i) {
          i = document.createElement('img');
          i.id = '__hlOverlay';
          i.style.cssText = `position:fixed;left:0;top:0;width:${w}px;height:${h}px;pointer-events:none;z-index:99999`;
          document.body.appendChild(i);
        }
        i.src = url;
      }, { url, w: cssW, h: cssH });
      console.log(`  -> ${matched} pixels matched`);
    } catch (e) { console.log(`err: ${e.message}`); }
  });

  const installer = `(() => {
    if (window.__hlInstalled) return; window.__hlInstalled = true;
    document.addEventListener('mousedown', e => {
      if (window.__hlAt) window.__hlAt(Math.round(e.clientX), Math.round(e.clientY));
    }, true);
  })();`;
  await page.addInitScript(installer);
  await page.evaluate(installer).catch(() => {});

  console.log('Click colors in the game. Each click ADDS to the highlight. Highlights stay on-screen.');
  console.log('Press Ctrl+C in this terminal when done; then run a clear script to remove the overlay.\n');
  await new Promise(() => {});
})();
