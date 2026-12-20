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
  page.on('console', m => { if (m.type() === 'error') errs.push('CONSOLE: ' + m.text()); });

  // 把 .user.js 内容注入为普通脚本（绕过 file:// 的 MIME 限制）
  const code = fs.readFileSync(path.join(__dirname, '../study-auto.user.js'), 'utf8');
  await page.route('**/study-auto.user.js', route => {
    route.fulfill({ status: 200, contentType: 'application/javascript', body: code });
  });

  // 预置配置：假 API，返回固定答案
  await page.addInitScript(() => {
    localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify({
      apiBase: 'http://fake.local/v1', apiKey: 'test-key', model: 'fake',
      quizAutoSubmit: false, videoRate: 2, videoMute: true,
      videoAutoPlay: true, videoNext: true, quizAuto: true
    }));
    // 拦截 fetch 模拟模型
    const realFetch = window.fetch;
    window.fetch = function (url, opt) {
      if (String(url).includes('fake.local')) {
        const body = opt && opt.body ? JSON.parse(opt.body) : {};
        const prompt = body.messages ? body.messages[body.messages.length-1].content : '';
        let ans = ['B'];
        if (prompt.includes('先进先出')) ans = ['B'];
        if (prompt.includes('中序遍历')) ans = ['递增'];
        return Promise.resolve(new Response(JSON.stringify({
          choices: [{ message: { content: JSON.stringify({ answer: ans, reason: 'mock' }) } }]
        }), { status: 200, headers: { 'Content-Type': 'application/json' } }));
      }
      return realFetch.apply(this, arguments);
    };
  });

  await page.goto('file://' + path.join(__dirname, 'fixture.html'), { waitUntil: 'load' });
  await page.waitForTimeout(2500);

  const panel = await page.$('#cwb-auto-panel');
  console.log('面板渲染:', !!panel);

  // 等自动答题跑完
  await page.waitForTimeout(9000);

  const state = await page.evaluate(() => ({
    q1: !!document.querySelector('input[name="q1"]:checked'),
    q1val: (document.querySelector('input[name="q1"]:checked')||{}).value,
    q2val: (document.querySelector('input[name="q2"]:checked')||{}).value,
    q3: document.querySelector('#q3 textarea').value,
    rate: document.getElementById('v').playbackRate,
    muted: document.getElementById('v').muted,
    clicks: window.__clicks,
    logLines: [...document.querySelectorAll('#cwb-auto-log div')].map(d=>d.textContent)
  }));
  console.log(JSON.stringify(state, null, 2));
  console.log('JS 错误:', errs.length ? errs : '无');

  await page.screenshot({ path: 'test/.tmp/shot.png', fullPage: false });
  await browser.close();
})();
