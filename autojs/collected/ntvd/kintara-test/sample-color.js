// Click anywhere in the game window and the RGB at that pixel prints here.
// Use this to sample tree-trunk colors so vision-detect.js can target them.
const { chromium } = require('playwright');
const sharp = require('sharp');
const CDP_PORT = process.env.KINTARA_PORT || '9222';

(async () => {
  const browser = await chromium.connectOverCDP(`http://localhost:${CDP_PORT}`);
  const ctx = browser.contexts()[0];
  const page = ctx.pages().find(p => p.url().includes('kintara.gg/play'));
  if (!page) { console.error('No /play tab'); process.exit(1); }

  await page.exposeFunction('__sampleAt', async (x, y) => {
    const shot = await page.screenshot({ type: 'png' });
    const { data, info } = await sharp(shot).raw().toBuffer({ resolveWithObject: true });
    // Screenshot is in device pixels; click coords are CSS pixels. Scale by DPR.
    const dpr = await page.evaluate(() => window.devicePixelRatio || 1);
    const px = Math.round(x * dpr), py = Math.round(y * dpr);
    const i = (py * info.width + px) * info.channels;
    const r = data[i], g = data[i + 1], b = data[i + 2];
    console.log(`(${x},${y}) [dev ${px},${py}]  RGB(${r},${g},${b})  hex #${[r,g,b].map(v => v.toString(16).padStart(2,'0')).join('')}`);
  });
  const installer = `(() => {
    if (window.__sampleInstalled) return; window.__sampleInstalled = true;
    document.addEventListener('mousedown', e => {
      if (window.__sampleAt) window.__sampleAt(Math.round(e.clientX), Math.round(e.clientY));
    }, true);
  })();`;
  await page.addInitScript(installer);
  await page.evaluate(installer).catch(() => {});

  console.log('Click tree trunks in the game window. Ctrl+C to stop.\n');
  await new Promise(() => {});
})();
