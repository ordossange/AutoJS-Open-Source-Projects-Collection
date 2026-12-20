const { chromium } = require('playwright');

(async () => {
  try {
    const browser = await chromium.connectOverCDP('http://localhost:9222');
    const context = browser.contexts()[0];
    const page = context.pages().find(p => p.url().includes('kintara.gg/play'));
    if (!page) throw new Error('No kintara.gg/play tab.');
    console.log('Attached to:', page.url());

    let lastClick = null;
    await page.exposeFunction('__reportClick', (x, y) => {
      lastClick = { x, y, t: Date.now() };
      console.log(`CLICK (${x},${y})`);
    });
    const clickListener = `
      (() => {
        if (window.__clickListenerInstalled) return;
        window.__clickListenerInstalled = true;
        document.addEventListener('mousedown', (e) => {
          if (window.__reportClick) window.__reportClick(Math.round(e.clientX), Math.round(e.clientY));
        }, true);
      })();
    `;
    await page.addInitScript(clickListener);
    await page.evaluate(clickListener);

    const cdp = await context.newCDPSession(page);
    await cdp.send('Network.enable');

    const truncate = (s, n = 800) => (s && s.length > n) ? s.slice(0, n) + `…(+${s.length - n})` : s;
    const seenRecvShapes = new Set();
    const seenSentShapes = new Set();
    let binaryCount = 0;
    let nonJsonCount = 0;

    // "shape" = sorted top-level keys joined, used as dedup key
    const shapeOf = (obj) => {
      if (!obj || typeof obj !== 'object') return 'primitive';
      return Object.keys(obj).sort().join(',');
    };

    cdp.on('Network.webSocketFrameReceived', ({ response }) => {
      const payload = response.payloadData;
      if (typeof payload !== 'string') { binaryCount++; return; }
      try {
        const data = JSON.parse(payload);
        const shape = `t=${data.t || '?'}|${shapeOf(data)}`;
        if (!seenRecvShapes.has(shape)) {
          seenRecvShapes.add(shape);
          console.log(`\nRECV[new shape] ${shape}\n  ${truncate(payload, 800)}\n`);
        }
      } catch (e) { nonJsonCount++; }
    });

    cdp.on('Network.webSocketFrameSent', ({ response }) => {
      const payload = response.payloadData;
      if (typeof payload !== 'string') return;
      try {
        const data = JSON.parse(payload);
        if (data.t === 'harv_hit') {
          const tile = data.keys?.[0];
          const note = lastClick && Date.now() - lastClick.t < 3000
            ? `PAIR click(${lastClick.x},${lastClick.y}) -> tile[${tile}]`
            : `HARV tile[${tile}]`;
          console.log(note);
        } else {
          const shape = `t=${data.t || '?'}|${shapeOf(data)}`;
          if (!seenSentShapes.has(shape)) {
            seenSentShapes.add(shape);
            console.log(`\nSENT[new shape] ${shape}\n  ${truncate(payload, 600)}\n`);
          }
        }
      } catch (e) {}
    });

    // Periodically report binary/non-json counts so we know what we're missing
    setInterval(() => {
      if (binaryCount || nonJsonCount) {
        console.log(`-- so far: ${binaryCount} binary, ${nonJsonCount} non-json frames ignored --`);
      }
    }, 10000);

    console.log('Listening (deduplicated by shape). Move character + click trees.\n');
    await new Promise(() => {});
  } catch (e) {
    console.error('FATAL:', e.message);
    process.exit(1);
  }
})();
