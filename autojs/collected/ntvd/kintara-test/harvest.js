const { chromium } = require('playwright');

const trees = process.argv.slice(2).map(s => {
  const parts = s.split(',').map(Number);
  if (parts.length !== 2 || parts.some(isNaN)) return null;
  return { x: parts[0], y: parts[1] };
}).filter(Boolean);

if (trees.length === 0) {
  console.error('Usage: node harvest.js <x1,y1> <x2,y2> ...');
  console.error('  e.g.  node harvest.js 1007,636 800,400 600,500');
  process.exit(1);
}

const DEATH_TIMEOUT_MS = 90000;
const BETWEEN_TREES_MS = 1500;

(async () => {
  try {
    const browser = await chromium.connectOverCDP('http://localhost:9222');
    const context = browser.contexts()[0];
    const page = context.pages().find(p => p.url().includes('kintara.gg/play'));
    if (!page) throw new Error('No kintara.gg/play tab.');
    console.log('Attached to:', page.url());

    const cdp = await context.newCDPSession(page);
    await cdp.send('Network.enable');

    let pendingResolve = null;
    let totalHarvests = 0;

    cdp.on('Network.webSocketFrameReceived', ({ response }) => {
      try {
        const data = JSON.parse(response.payloadData);
        if (data.t === 'res_evt' && data.evt === 'wear') {
          totalHarvests++;
          console.log(`  HARV  tile=${data.keys?.[0]}  h=${data.h}/${data.hm}  loot=${data.loot}`);
        }
        if (data.t === 'res_evt' && data.evt === 'death') {
          console.log(`  DEAD  tile=${data.keys?.[0]}`);
          if (pendingResolve) {
            const r = pendingResolve;
            pendingResolve = null;
            r('death');
          }
        }
      } catch (e) {}
    });

    const waitForDeath = () => new Promise((resolve) => {
      pendingResolve = resolve;
      setTimeout(() => {
        if (pendingResolve) {
          pendingResolve = null;
          resolve('timeout');
        }
      }, DEATH_TIMEOUT_MS);
    });

    console.log(`\nHarvesting ${trees.length} trees in sequence.\n`);

    for (let i = 0; i < trees.length; i++) {
      const { x, y } = trees[i];
      const jx = x + Math.floor((Math.random() - 0.5) * 8);
      const jy = y + Math.floor((Math.random() - 0.5) * 8);
      console.log(`\nTree ${i+1}/${trees.length}: clicking (${jx}, ${jy})`);
      await page.mouse.click(jx, jy);

      const result = await waitForDeath();
      if (result === 'timeout') {
        console.log(`  TIMEOUT - probably misclicked. Moving to next.`);
      }

      const pause = BETWEEN_TREES_MS + Math.floor((Math.random() - 0.5) * 600);
      await new Promise(r => setTimeout(r, pause));
    }

    console.log(`\nDone. ${totalHarvests} total harvest swings across ${trees.length} trees.`);
    process.exit(0);
  } catch (e) {
    console.error('FATAL:', e.message);
    process.exit(1);
  }
})();
