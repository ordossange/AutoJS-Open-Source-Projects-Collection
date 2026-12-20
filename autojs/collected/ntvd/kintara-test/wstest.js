const { chromium } = require('playwright');

(async () => {
  const b = await chromium.connectOverCDP('http://localhost:9222');
  const ctx = b.contexts()[0];
  const p = ctx.pages().find(pg => pg.url().includes('kintara.gg/play'));
  if (!p) {
    console.log('NO KINTARA TAB. Open tabs:');
    ctx.pages().forEach(x => console.log(' ', x.url()));
    process.exit(1);
  }
  console.log('Attached to:', p.url());
  const cdp = await ctx.newCDPSession(p);
  await cdp.send('Network.enable');

  let r = 0, s = 0;
  cdp.on('Network.webSocketFrameReceived', () => {
    r++;
    if (r % 20 === 0) console.log(`RECV total: ${r}`);
  });
  cdp.on('Network.webSocketFrameSent', ({ response }) => {
    s++;
    console.log(`SENT #${s}: ${(response.payloadData || '').slice(0, 120)}`);
  });
  await new Promise(() => {});
})();
