const _fs=require('fs');try{_fs.mkdirSync(require('path').join(__dirname,'.tmp'),{recursive:true});}catch(e){}
const { chromium } = require('playwright-core');
const path = require('path'); const fs = require('fs');
const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';
(async () => {
  const b = await chromium.launch({ executablePath: exe, args: ['--no-sandbox'] });
  const p = await b.newPage({ viewport: { width: 1100, height: 820 } });
  const errs = []; p.on('pageerror', e => errs.push(e.message));
  const code = fs.readFileSync(path.join(__dirname, '../study-auto.user.js'), 'utf8');
  await p.route('**/study-auto.user.js', r => r.fulfill({ status: 200, contentType: 'application/javascript', body: code }));
  await p.addInitScript(() => {
    try { localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify({
      pool: [], quizAuto: false, videoAutoPlay: false, panelPos: { left: 40, top: 40 }
    })); } catch (e) {}
  });
  await p.goto('file://' + path.join(__dirname, 'course.html'), { waitUntil: 'load' });
  await p.waitForTimeout(1500);
  const geo = await p.evaluate(() => {
    const el = document.getElementById('cwb-auto-panel');
    const r = el.getBoundingClientRect();
    return { top: Math.round(r.top), bottom: Math.round(r.bottom), vh: innerHeight,
             maxH: el.style.maxHeight, scrollable: el.scrollHeight > el.clientHeight };
  });
  console.log('面板几何:', JSON.stringify(geo));
  console.log('JS 错误:', errs.length ? errs : '无');
  await p.screenshot({ path: 'test/.tmp/shot-ui3.png' });
  await b.close();
})();
