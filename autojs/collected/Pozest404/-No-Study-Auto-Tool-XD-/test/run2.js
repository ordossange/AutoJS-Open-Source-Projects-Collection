const _fs=require('fs');try{_fs.mkdirSync(require('path').join(__dirname,'.tmp'),{recursive:true});}catch(e){}
const { chromium } = require('playwright-core');
const path = require('path');
const fs = require('fs');
const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';

(async () => {
  const browser = await chromium.launch({ executablePath: exe, args: ['--no-sandbox','--autoplay-policy=no-user-gesture-required'] });
  const page = await browser.newPage({ viewport: { width: 1280, height: 900 } });
  const errs = [];
  page.on('pageerror', e => errs.push('PAGEERROR: ' + e.message));

  const code = fs.readFileSync(path.join(__dirname, '../study-auto.user.js'), 'utf8');
  await page.route('**/study-auto.user.js', r => r.fulfill({ status: 200, contentType: 'application/javascript', body: code }));

  await page.addInitScript(() => {
    localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify({
      apiBase: 'http://fake.local/v1', apiKey: 'k', model: 'fake',
      quizAutoSubmit: true, videoRate: 4, videoMute: true,
      videoAutoPlay: true, videoNext: false, quizAuto: true
    }));
    const realFetch = window.fetch;
    window.fetch = function (url, opt) {
      if (String(url).includes('fake.local')) {
        const b = opt && opt.body ? JSON.parse(opt.body) : {};
        const p = b.messages ? b.messages[b.messages.length-1].content : '';
        let ans = ['B'];
        if (p.includes('请求方法')) ans = ['A','C'];
        if (p.includes('两大存储结构')) ans = ['顺序存储','链式存储'];
        if (p.includes('默认端口')) ans = ['A'];
        return Promise.resolve(new Response(JSON.stringify({
          choices: [{ message: { content: JSON.stringify({ answer: ans, reason: 'mock' }) } }]
        }), { status: 200 }));
      }
      return realFetch.apply(this, arguments);
    };
  });

  await page.goto('file://' + path.join(__dirname, 'hard.html'), { waitUntil: 'load' });
  await page.waitForTimeout(13000);

  const r = await page.evaluate(() => ({
    multi: [...document.querySelectorAll('input[name="qm"]:checked')].map(i=>i.value),
    blanks: [...document.querySelectorAll('#qb input.blank')].map(i=>i.value),
    popup: (document.querySelector('input[name="qp"]:checked')||{}).value,
    popupClosed: !document.getElementById('popup').classList.contains('on'),
    rate: document.getElementById('v').playbackRate,
    clicks: window.__clicks,
    log: [...document.querySelectorAll('#cwb-auto-log div')].map(d=>d.textContent)
  }));
  console.log(JSON.stringify(r, null, 2));
  console.log('JS 错误:', errs.length ? errs : '无');
  await page.screenshot({ path: 'test/.tmp/shot2.png' });
  await browser.close();
})();
