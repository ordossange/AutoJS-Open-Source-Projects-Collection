const { chromium } = require('playwright-core');
const path = require('path'); const fs = require('fs');
const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';
(async () => {
  const b = await chromium.launch({ executablePath: exe, args: ['--no-sandbox','--autoplay-policy=no-user-gesture-required'] });
  const p = await b.newPage();
  const code = fs.readFileSync(require('path').join(__dirname,'..','study-auto.user.js'),'utf8');
  await p.route('**/study-auto.user.js', r => r.fulfill({ status:200, contentType:'application/javascript', body: code }));
  await p.addInitScript(() => {
    try { localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify({
      pool: [], quizAuto:false, videoAutoPlay:true, videoNext:false,
      videoRate: 4, lockRate: true, videoMute: true
    })); } catch(e){}
  });
  await p.goto('file:///home/zpoz/WorkBuddy/2026-12-06-00-11-58/test/fixture.html', { waitUntil:'load' });
  await p.waitForTimeout(2500);
  const r = await p.evaluate(async () => {
    const v = document.getElementById('v');
    let proto = Object.getPrototypeOf(v), desc = null;
    while (proto && !desc) { desc = Object.getOwnPropertyDescriptor(proto, 'playbackRate'); proto = Object.getPrototypeOf(proto); }
    try { v.currentTime = 0; await v.play(); } catch(e){}
    await new Promise(r => setTimeout(r, 300));
    const t0 = v.currentTime;
    const w0 = Date.now();
    await new Promise(r => setTimeout(r, 800));
    const t1 = v.currentTime;
    const wall = (Date.now() - w0) / 1000;
    return {
      getterSays: v.playbackRate,
      realRate: desc.get.call(v),          // 绕过实例上的覆盖，读真实倍速
      locked: !!v.__cwbLocked,
      advancedSec: +(t1 - t0).toFixed(2),
      wallSec: +wall.toFixed(2),
      effectiveRate: +((t1 - t0) / wall).toFixed(2)
    };
  });
  console.log(JSON.stringify(r, null, 2));
  await b.close();
})();
