const { chromium } = require('playwright-core');
const path = require('path'); const fs = require('fs');
const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';
(async () => {
  const browser = await chromium.launch({ executablePath: exe, args: ['--no-sandbox','--autoplay-policy=no-user-gesture-required'] });
  const ctx = await browser.newContext({ viewport: { width: 1200, height: 800 } });
  const code = fs.readFileSync(path.join(__dirname, '../study-auto.user.js'), 'utf8');
  await ctx.route('**/study-auto.user.js', r => r.fulfill({ status:200, contentType:'application/javascript', body: code }));
  let calls = 0;
  await ctx.addInitScript(() => {
    localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify({
      apiBase:'http://fake.local/v1', apiKey:'k', model:'fake',
      quizAuto:true, quizAutoSubmit:false, videoAutoPlay:false, videoNext:false
    }));
    const rf = window.fetch;
    window.fetch = function (u, o) {
      if (String(u).includes('fake.local')) {
        window.__calls = (window.__calls||0)+1;
        const b = o&&o.body?JSON.parse(o.body):{};
        const p = b.messages?b.messages[b.messages.length-1].content:'';
        let a=['B']; if(p.includes('先进先出'))a=['B']; if(p.includes('中序遍历'))a=['递增'];
        return Promise.resolve(new Response(JSON.stringify({choices:[{message:{content:JSON.stringify({answer:a,reason:'m'})}}]}),{status:200}));
      }
      return rf.apply(this, arguments);
    };
  });
  for (let i = 0; i < 2; i++) {
    const page = await ctx.newPage();
    await page.goto('file://' + path.join(__dirname, 'fixture.html'), { waitUntil: 'load' });
    await page.waitForTimeout(7000);
    const r = await page.evaluate(() => ({
      calls: window.__calls || 0,
      log: [...document.querySelectorAll('#cwb-auto-log div')].map(d=>d.textContent).filter(t=>t.includes('缓存')||t.includes('完成'))
    }));
    console.log('第' + (i+1) + '次加载 模型调用数=' + r.calls, r.log);
    await page.close();
  }
  await browser.close();
})();
