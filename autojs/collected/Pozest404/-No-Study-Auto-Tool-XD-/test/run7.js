// 总闸 / 提交二次确认 / 面板位置记忆 / 重试失败题
const { chromium } = require('playwright-core');
const path = require('path');
const fs = require('fs');
const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';

const openPane = (page, name) => page.evaluate(n => {
  const t = document.querySelector('.cwb-tab[data-pane="' + n + '"]');
  if (t) t.click();
}, name);

(async () => {
  const b = await chromium.launch({ executablePath: exe, args: ['--no-sandbox', '--autoplay-policy=no-user-gesture-required'] });
  const ctx = await b.newContext({ viewport: { width: 1200, height: 900 } });
  const errs = [];
  ctx.on('page', p => p.on('pageerror', e => errs.push('PAGEERROR: ' + e.message)));

  const code = fs.readFileSync(path.join(__dirname, '..', 'study-auto.user.js'), 'utf8');
  await ctx.route('**/study-auto.user.js', r => r.fulfill({ status: 200, contentType: 'application/javascript', body: code }));

  await ctx.addInitScript(() => {
    try {
      localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify({
        pool: [{ id: 'fake', name: 'fake', base: 'http://fake.local/v1', key: 'k', model: 'm', enabled: true }],
        quizAuto: false, videoAutoPlay: true, videoNext: false, videoRate: 2,
        quizAutoSubmit: false, paused: false,
        panelPos: { left: 120, top: 80 }
      }));
    } catch (e) {}
    const rf = window.fetch;
    window.fetch = function (u, o) {
      if (String(u).includes('fake.local')) {
        return Promise.resolve(new Response(JSON.stringify({
          choices: [{ message: { content: JSON.stringify({ answer: ['B'], reason: 'm' }) } }]
        }), { status: 200 }));
      }
      return rf.apply(this, arguments);
    };
  });

  const page = await ctx.newPage();
  page.on('pageerror', e => errs.push('PAGEERROR: ' + e.message));
  await page.goto('file://' + path.join(__dirname, 'fixture.html'), { waitUntil: 'load' });
  await page.waitForTimeout(2000);

  // 1) 面板位置记忆
  const pos = await page.evaluate(() => {
    const p = document.getElementById('cwb-auto-panel');
    return { left: p.style.left, top: p.style.top, right: p.style.right };
  });

  // 2) 提交二次确认：第一下不该真提交
  await openPane(page, 'quiz');
  await page.click('#cwb-q-submit');
  await page.waitForTimeout(300);
  const armed = await page.evaluate(() => ({
    txt: document.getElementById('cwb-q-submit').textContent,
    clicks: window.__clicks.slice()
  }));
  await page.click('#cwb-q-submit');
  await page.waitForTimeout(500);
  const afterTwo = await page.evaluate(() => ({
    txt: document.getElementById('cwb-q-submit').textContent,
    clicks: window.__clicks.slice()
  }));

  // 3) 总闸
  await page.click('#cwb-pause');
  await page.waitForTimeout(300);
  const pauseBtn = await page.evaluate(() => { const b = document.getElementById('cwb-pause'); return { on: b.classList.contains('on'), title: b.title }; });
  await openPane(page, 'quiz');
  await page.click('#cwb-q-run');
  await page.waitForTimeout(600);
  // 暂停下再走一遍提交（两次点击），也不该点页面提交按钮
  const beforeSubmit = await page.evaluate(() => window.__clicks.length);
  await page.click('#cwb-q-submit'); await page.waitForTimeout(150);
  await page.click('#cwb-q-submit'); await page.waitForTimeout(500);
  const afterPausedSubmit = await page.evaluate(() => window.__clicks.length);

  // 4) 暂停后倍速控制权应还给播放器：手动设 1x 要能设进去
  const unlock = await page.evaluate(() => {
    const v = document.getElementById('v');
    try { v.playbackRate = 1; } catch (e) {}
    return { rate: v.playbackRate, locked: !!v.__cwbLocked };
  });

  const log = await page.evaluate(() => [...document.querySelectorAll('#cwb-auto-log div')].map(d => d.textContent));

  console.log('面板位置:', JSON.stringify(pos));
  console.log('第一次点提交:', JSON.stringify(armed));
  console.log('第二次点提交:', JSON.stringify(afterTwo));
  console.log('暂停按钮状态:', JSON.stringify(pauseBtn));
  console.log('暂停后提交点击增量:', afterPausedSubmit - beforeSubmit);
  console.log('暂停后倍速解锁:', JSON.stringify(unlock));
  console.log('日志:', JSON.stringify(log.slice(-8), null, 2));
  console.log('JS 错误:', errs.length ? errs : '无');
  await page.screenshot({ path: 'test/.tmp/shot-v25.png' });
  await b.close();
})();
