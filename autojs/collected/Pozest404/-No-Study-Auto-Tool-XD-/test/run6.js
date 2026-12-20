// 父页没有脚本（域名不在 @match）→ 子帧应自己接管出面板
const { chromium } = require('playwright-core');
const http = require('http');
const fs = require('fs');
const path = require('path');
const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';

const bare = `<!DOCTYPE html><html><head><meta charset="utf-8"><title>无脚本外壳</title></head>
<body style="margin:0"><iframe id="fr" src="http://localhost:8714/catalog.html"
 style="width:100%;height:800px;border:0"></iframe></body></html>`;

const child = fs.readFileSync(path.join(__dirname, 'server.js'), 'utf8')
  .match(/const childHtml = `([\s\S]*?)`;/)[1];

function serve(port, html, inject) {
  return new Promise(res => {
    const s = http.createServer((req, rsp) => {
      if (inject && req.url.startsWith('/study-auto.user.js')) {
        rsp.writeHead(200, { 'Content-Type': 'application/javascript' });
        rsp.end(fs.readFileSync(path.join(__dirname, '..', 'study-auto.user.js')));
        return;
      }
      rsp.writeHead(200, { 'Content-Type': 'text/html; charset=utf-8' });
      rsp.end(html);
    });
    s.listen(port, '0.0.0.0', () => res(s));
  });
}

(async () => {
  const a = await serve(8713, bare, false);          // 外壳：不注入脚本
  const b = await serve(8714, child, true);          // 子页：注入

  const br = await chromium.launch({ executablePath: exe, args: ['--no-sandbox', '--autoplay-policy=no-user-gesture-required'] });
  const ctx = await br.newContext({ viewport: { width: 1280, height: 900 } });
  const errs = [];
  ctx.on('page', p => p.on('pageerror', e => errs.push('PAGEERROR: ' + e.message)));
  await ctx.addInitScript(() => {
    try { localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify({
      pool: [], quizAuto: false, videoAutoPlay: false, videoNext: false,
      chapterSkip: true, crossFrame: true, videoRate: 2
    })); } catch (e) {}
  });

  const page = await ctx.newPage();
  await page.goto('http://127.0.0.1:8713/shell.html', { waitUntil: 'load' });
  await page.waitForTimeout(9000);

  const fr = await (await page.$('#fr')).contentFrame();
  const st = await fr.evaluate(() => ({
    hasPanel: !!document.getElementById('cwb-auto-panel'),
    progTxt: (document.querySelector('.cwb-prog-txt') || {}).textContent,
    tip: (document.querySelector('.cwb-frame-tip') || {}).textContent,
    log: [...document.querySelectorAll('#cwb-auto-log div')].map(d => d.textContent)
  }));
  console.log(JSON.stringify(st, null, 2));
  console.log('JS 错误:', errs.length ? errs : '无');
  await page.screenshot({ path: 'test/.tmp/shot-solo.png' });
  await br.close(); a.close(); b.close();
})();
