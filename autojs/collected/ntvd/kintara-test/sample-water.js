// Click on or near water. Samples the click point (= HOVER color) and 4 points
// offset by 60px (= RESTING color of nearby tiles). Prints all 5 RGBs.
const { chromium } = require('playwright');
const sharp = require('sharp');
const CDP_PORT = process.env.KINTARA_PORT || '9222';
const OFFSET = 60;

(async () => {
  const browser = await chromium.connectOverCDP(`http://localhost:${CDP_PORT}`);
  const ctx = browser.contexts()[0];
  const page = ctx.pages().find(p => p.url().includes('kintara.gg/play'));
  if (!page) { console.error('No /play tab'); process.exit(1); }

  await page.exposeFunction('__sampleAt', async (x, y) => {
    const shot = await page.screenshot({ type: 'png' });
    const { data, info } = await sharp(shot).raw().toBuffer({ resolveWithObject: true });
    const W = info.width, H = info.height, C = info.channels;
    // Coords from the page are CSS px; screenshot is device px. Scale.
    const dpr = W > 1500 ? 2 : 1;
    const get = (xx, yy) => {
      const px = Math.max(0, Math.min(W - 1, xx * dpr));
      const py = Math.max(0, Math.min(H - 1, yy * dpr));
      const i = (py * W + px) * C;
      return `RGB(${data[i]},${data[i+1]},${data[i+2]})  #${[data[i],data[i+1],data[i+2]].map(v=>v.toString(16).padStart(2,'0')).join('')}`;
    };
    console.log(`\nclick (${x},${y}):`);
    console.log(`  center (HOVER):  ${get(x, y)}`);
    console.log(`  +x (resting?):   ${get(x + OFFSET, y)}`);
    console.log(`  -x (resting?):   ${get(x - OFFSET, y)}`);
    console.log(`  +y (resting?):   ${get(x, y + OFFSET)}`);
    console.log(`  -y (resting?):   ${get(x, y - OFFSET)}`);
  });
  const installer = `(() => {
    if (window.__sampleWaterInstalled) return; window.__sampleWaterInstalled = true;
    document.addEventListener('mousedown', e => {
      if (window.__sampleAt) window.__sampleAt(Math.round(e.clientX), Math.round(e.clientY));
    }, true);
  })();`;
  await page.addInitScript(installer);
  await page.evaluate(installer).catch(() => {});

  console.log('Click in the middle of a water area. Will print center + 4 offset samples.\nCtrl+C to stop.\n');
  await new Promise(() => {});
})();
