// Record a click-route. Every click is saved immediately. If a matching harv_hit arrives later,
// the entry is tagged with the tile id so run-route.js can use death/respawn detection.
const { chromium } = require('playwright');
const fs = require('fs');
const path = require('path');
const CDP_PORT = process.env.KINTARA_PORT || '9222';
const ROUTES_DIR = process.env.KINTARA_ROUTES_DIR || './routes';
const routeName = process.argv[2] || 'default';
const ROUTE_FILE = path.join(ROUTES_DIR, `${routeName}.json`);
if (!fs.existsSync(ROUTES_DIR)) fs.mkdirSync(ROUTES_DIR, { recursive: true });
const TAG_WINDOW_MS = 30000;  // tag a click with a tile if harv_hit arrives within this window
const DEDUP_PX = 5;            // ignore clicks within this many pixels of the previous one

(async () => {
  const browser = await chromium.connectOverCDP(`http://localhost:${CDP_PORT}`);
  const ctx = browser.contexts()[0];
  const page = ctx.pages().find(p => p.url().includes('kintara.gg/play'));
  if (!page) { console.error('No /play tab'); process.exit(1); }
  console.log('Attached to:', page.url());

  const route = [];
  const save = () => fs.writeFileSync(ROUTE_FILE, JSON.stringify(route, null, 2));

  await page.exposeFunction('__rrClick', (x, y) => {
    if (route.length) {
      const last = route[route.length - 1];
      if (Math.abs(last.cx - x) < DEDUP_PX && Math.abs(last.cy - y) < DEDUP_PX) return;
    }
    route.push({ cx: x, cy: y, tile: null, t: Date.now() });
    console.log(`  #${route.length}: click @ (${x},${y})`);
    save();
  });
  const installer = `(() => {
    if (window.__rrInstalled) return; window.__rrInstalled = true;
    document.addEventListener('mousedown', e => {
      if (window.__rrClick) window.__rrClick(Math.round(e.clientX), Math.round(e.clientY));
    }, true);
  })();`;
  await page.addInitScript(installer);
  await page.evaluate(installer).catch(() => {});

  const cdp = await ctx.newCDPSession(page);
  await cdp.send('Network.enable');
  cdp.on('Network.webSocketFrameSent', ({ response }) => {
    try {
      const d = JSON.parse(response.payloadData);
      if (d.t !== 'harv_hit') return;
      const tile = d.keys?.[0];
      if (!tile) return;
      // Don't tag a tile that's already on another entry.
      if (route.some(e => e.tile === tile)) return;
      // Walk back to find the most recent untagged click within the tag window.
      const now = Date.now();
      for (let i = route.length - 1; i >= 0; i--) {
        const e = route[i];
        if (now - e.t > TAG_WINDOW_MS) break;
        if (e.tile) continue;
        e.tile = tile;
        console.log(`  ↑ entry #${i + 1} tagged tile[${tile}]`);
        save();
        return;
      }
    } catch {}
  });

  console.log(`\nClick each tree on your route, in the order you want the bot to visit them.`);
  console.log(`Every click is saved to ${ROUTE_FILE} immediately. Tiles get tagged as chops complete.`);
  console.log(`Press Ctrl+C when done.\n`);
  await new Promise(() => {});
})();
