const _fs=require('fs');try{_fs.mkdirSync(require('path').join(__dirname,'.tmp'),{recursive:true});}catch(e){}
const { chromium } = require('playwright-core');
const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';
const start = require('./server');

(async () => {
  const srv = await start();
  const b = await chromium.launch({ executablePath: exe, args: ['--no-sandbox', '--autoplay-policy=no-user-gesture-required'] });
  const ctx = await b.newContext({ viewport: { width: 1280, height: 950 } });

  const errs = [];
  ctx.on('page', p => p.on('pageerror', e => errs.push('PAGEERROR: ' + e.message)));

  await ctx.addInitScript(() => {
    try { localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify({
      pool: [], quizAuto: false,
      videoAutoPlay: true, videoNext: true, videoRate: 2, videoMute: true,
      chapterSkip: true, lockRate: true, crossFrame: true, courseAutoNext: false
    })); } catch (e) { /* about:blank 无 localStorage */ }
  });

  const page = await ctx.newPage();
  page.on('pageerror', e => errs.push('PAGEERROR: ' + e.message));
  await page.goto('http://127.0.0.1:8711/parent.html', { waitUntil: 'load' });
  await page.waitForTimeout(12000);

  // 父页断言
  const parent = await page.evaluate(() => ({
    hasPanel: !!document.getElementById('cwb-auto-panel'),
    courseName: (document.querySelector('.cwb-course-name') || {}).textContent,
    progTxt: (document.querySelector('.cwb-prog-txt') || {}).textContent,
    frameTip: (document.querySelector('.cwb-frame-tip') || {}).textContent,
    log: [...document.querySelectorAll('#cwb-auto-log div')].map(d => d.textContent)
  }));

  // 子帧断言
  const frameEl = await page.$('#fr');
  const child = await frameEl.contentFrame();
  const childState = await child.evaluate(() => ({
    hasPanel: !!document.getElementById('cwb-auto-panel'),
    jumps: window.__jumps,
    rate: document.getElementById('v').playbackRate,
    muted: document.getElementById('v').muted,
    activeIdx: [...document.querySelectorAll('.catalog li')].findIndex(x => x.classList.contains('active'))
  }));

  // 主控下发跳转指令
  await page.click('#cwb-ch-next');
  await page.waitForTimeout(1500);
  const after = await child.evaluate(() => ({
    jumps: window.__jumps,
    activeIdx: [...document.querySelectorAll('.catalog li')].findIndex(x => x.classList.contains('active')),
    now: document.getElementById('now').textContent
  }));

  console.log('父页:', JSON.stringify(parent, null, 2));
  console.log('子帧:', JSON.stringify(childState, null, 2));
  console.log('下发跳转后:', JSON.stringify(after, null, 2));
  console.log('JS 错误:', errs.length ? errs : '无');

  await page.screenshot({ path: 'test/.tmp/shot-cross.png' });
  await b.close();
  srv.close();
})();
