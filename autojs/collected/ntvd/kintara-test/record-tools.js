// Record inventory slot coords for tool switching.
// Click each tool's inventory square in order: axe, pickaxe, hammer, fishing rod.
// Press 'q' in the game window to save.

const { chromium } = require('playwright');
const fs = require('fs');

const CDP_PORT    = process.env.KINTARA_PORT || '9222';
const COORDS_FILE = process.env.KINTARA_TOOL_COORDS || './tools-coords.json';

const TOOLS = ['axe', 'pickaxe', 'hammer', 'fishing_rod', 'sword'];

const sleep = ms => new Promise(r => setTimeout(r, ms));

(async () => {
  const browser = await chromium.connectOverCDP(`http://localhost:${CDP_PORT}`);
  const ctx = browser.contexts()[0];
  const page = ctx.pages().find(p => p.url().includes('kintara.gg/play'));
  if (!page) { console.error('No /play tab on port ' + CDP_PORT); process.exit(1); }
  console.log('Attached to', page.url());

  const captured = [];
  let done = false;
  await page.exposeFunction('__toolClick', (x, y) => {
    if (captured.length >= TOOLS.length) return;
    captured.push({ tool: TOOLS[captured.length], x, y });
    const last = captured[captured.length - 1];
    console.log(`  [${captured.length}/${TOOLS.length}] ${last.tool} → (${x},${y})`);
    if (captured.length === TOOLS.length) console.log(`  all ${TOOLS.length} tools recorded — press 'q' to save`);
  });
  await page.exposeFunction('__toolDone', () => { done = true; });
  const installer = `(() => {
    if (window.__toolRecorderInstalled) return; window.__toolRecorderInstalled = true;
    document.addEventListener('mousedown', e => {
      if (window.__toolClick) window.__toolClick(Math.round(e.clientX), Math.round(e.clientY));
    }, true);
    document.addEventListener('keydown', e => {
      if (e.key === 'q' && window.__toolDone) { e.preventDefault(); window.__toolDone(); }
    }, true);
  })();`;
  await page.addInitScript(installer);
  await page.evaluate(installer).catch(() => {});

  console.log(`\nRECORD TOOLS — click each inventory slot in order:`);
  TOOLS.forEach((t, i) => console.log(`  ${i + 1}. ${t}`));
  console.log(`Press 'q' in the game window when done to save to ${COORDS_FILE}.\n`);
  while (!done) await sleep(200);

  if (captured.length < TOOLS.length) {
    console.log(`Only ${captured.length}/${TOOLS.length} tools recorded — saving anyway. Missing slots will be undefined.`);
  }
  const out = {};
  for (const c of captured) out[c.tool] = { x: c.x, y: c.y };
  fs.writeFileSync(COORDS_FILE, JSON.stringify(out, null, 2));
  console.log(`\nSaved to ${COORDS_FILE}:\n${JSON.stringify(out, null, 2)}`);
  process.exit(0);
})();
