// Record a single screen coord (a "safe spot" on the map). vision-auto.js will click this
// preventively whenever it logs "no trees visible" — handy for un-stucking the character
// from cabins/buildings.
//
// Usage:
//   node record-safespot.js
//   > Click ONE pixel on the screen to mark the safe spot.
//   > Saved (430, 380) to ./safespot.json
const { chromium } = require('playwright');
const fs = require('fs');
const CDP_PORT = process.env.KINTARA_PORT || '9222';
const FILE = './safespot.json';

(async () => {
  const browser = await chromium.connectOverCDP(`http://localhost:${CDP_PORT}`);
  const page = browser.contexts()[0].pages().find(p => p.url().includes('kintara.gg/play'));
  if (!page) { console.error('No /play tab'); process.exit(1); }

  await page.exposeFunction('__safespotClick', (x, y) => {
    fs.writeFileSync(FILE, JSON.stringify({ x, y }, null, 2));
    console.log(`Saved (${x}, ${y}) → ${FILE}`);
    process.exit(0);
  });
  const installer = `(() => {
    if (window.__ssInstalled) return; window.__ssInstalled = true;
    document.addEventListener('mousedown', e => {
      if (window.__safespotClick) window.__safespotClick(Math.round(e.clientX), Math.round(e.clientY));
    }, true);
  })();`;
  await page.addInitScript(installer);
  await page.evaluate(installer).catch(() => {});

  console.log('Click ONE pixel on the screen to mark the safe spot. Bot will click that coord when it gets stuck.');
  await new Promise(() => {});
})();
