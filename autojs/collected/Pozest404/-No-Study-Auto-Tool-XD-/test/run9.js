// 验证：1) 总闸暂停真能暂停视频  2) 浮层关闭只点浮层内按钮，不碰页面上的「确定/关闭」
const { chromium } = require('playwright-core');
const path = require('path');
const fs = require('fs');
const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';

(async () => {
  const b = await chromium.launch({ executablePath: exe, args: ['--no-sandbox', '--autoplay-policy=no-user-gesture-required'] });
  const page = await b.newPage({ viewport: { width: 1200, height: 900 } });
  const errs = [];
  page.on('pageerror', e => errs.push('PAGEERROR: ' + e.message));

  const code = fs.readFileSync(path.join(__dirname, '..', 'study-auto.user.js'), 'utf8');
  await page.route('**/study-auto.user.js', r => r.fulfill({ status: 200, contentType: 'application/javascript', body: code }));

  await page.addInitScript(() => {
    try {
      localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify({
        pool: [{ id: 'f', name: 'f', base: 'http://fake.local/v1', key: 'k', model: 'm', enabled: true }],
        quizAuto: true, quizAutoSubmit: false, videoAutoPlay: true, videoNext: true,
        videoRate: 2, videoMute: true, paused: false
      }));
    } catch (e) {}
    const rf = window.fetch;
    window.fetch = function (u, o) {
      if (String(u).includes('fake.local')) {
        return Promise.resolve(new Response(JSON.stringify({
          choices: [{ message: { content: JSON.stringify({ answer: ['A'], reason: 'mock' }) } }]
        }), { status: 200 }));
      }
      return rf.apply(this, arguments);
    };
  });

  await page.goto('file://' + path.join(__dirname, 'pause.html'), { waitUntil: 'load' });
  await page.waitForTimeout(6000);   // 弹题出现 + 自动答题 + 关浮层

  const afterQuiz = await page.evaluate(() => ({
    popupClosed: !document.getElementById('popup').classList.contains('on'),
    picked: (document.querySelector('input[name="qp"]:checked') || {}).value || null,
    clicks: window.__clicks.slice(),
    playing: !document.getElementById('v').paused
  }));

  // 总闸暂停
  await page.click('#cwb-pause');
  await page.waitForTimeout(1200);
  const afterPause = await page.evaluate(() => {
    const v = document.getElementById('v');
    return { paused: v.paused, rate: v.playbackRate, locked: !!v.__cwbLocked };
  });

  // 继续
  await page.click('#cwb-pause');
  await page.waitForTimeout(1500);
  const afterResume = await page.evaluate(() => {
    const v = document.getElementById('v');
    return { paused: v.paused, rate: v.playbackRate };
  });

  console.log('答完浮层:', JSON.stringify(afterQuiz));
  console.log('暂停后:', JSON.stringify(afterPause));
  console.log('恢复后:', JSON.stringify(afterResume));
  console.log('JS 错误:', errs.length ? errs : '无');
  await page.screenshot({ path: 'test/.tmp/shot-pause.png' });
  await b.close();
})();
