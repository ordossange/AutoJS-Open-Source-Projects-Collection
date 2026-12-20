const _fs=require('fs');try{_fs.mkdirSync(require('path').join(__dirname,'.tmp'),{recursive:true});}catch(e){}
const { chromium } = require('playwright-core');
const path = require('path'); const fs = require('fs');
const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';

(async () => {
  const b = await chromium.launch({ executablePath: exe, args:['--no-sandbox','--autoplay-policy=no-user-gesture-required'] });
  const page = await b.newPage({ viewport:{width:1200,height:900} });
  const errs = [];
  page.on('pageerror', e => errs.push('PAGEERROR: ' + e.message));

  const code = fs.readFileSync(path.join(__dirname,'../study-auto.user.js'),'utf8');
  await page.route('**/study-auto.user.js', r=>r.fulfill({status:200,contentType:'application/javascript',body:code}));

  await page.addInitScript(() => {
    // 三条通道：A 返回 401，B 返回 429，C 正常
    localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify({
      pool: [
        { id:'a', name:'通道A-401', base:'http://a.test/v1', key:'k1', model:'m', enabled:true },
        { id:'b', name:'通道B-429', base:'http://b.test/v1', key:'k2', model:'m', enabled:true },
        { id:'c', name:'通道C-正常', base:'http://c.test/v1', key:'k3', model:'m', enabled:true }
      ],
      autoFallback: true, quizAuto:true, quizAutoSubmit:false,
      videoAutoPlay:false, videoNext:false
    }));
    const rf = window.fetch;
    window.fetch = function (u, o) {
      const s = String(u);
      if (s.includes('a.test')) return Promise.resolve(new Response('{"error":{"message":"invalid api key"}}',{status:401}));
      if (s.includes('b.test')) return Promise.resolve(new Response('{"error":{"message":"rate limit exceeded"}}',{status:429}));
      if (s.includes('c.test')) {
        const body = o&&o.body?JSON.parse(o.body):{};
        const p = body.messages?body.messages[body.messages.length-1].content:'';
        let a=['B']; if(p.includes('请求方法'))a=['A','C']; if(p.includes('两大存储'))a=['顺序','链式'];
        return Promise.resolve(new Response(JSON.stringify({choices:[{message:{content:JSON.stringify({answer:a,reason:'C通道'})}}]}),{status:200}));
      }
      return rf.apply(this, arguments);
    };
  });

  await page.goto('file://' + path.join(__dirname,'hard.html'), { waitUntil:'load' });
  await page.waitForTimeout(6000);

  const r = await page.evaluate(() => ({
    multi: [...document.querySelectorAll('input[name="qm"]:checked')].map(i=>i.value),
    blanks: [...document.querySelectorAll('#qb input.blank')].map(i=>i.value),
    badges: [...document.querySelectorAll('.cwb-prov')].map(el => ({
      name: el.querySelector('b').textContent,
      state: el.querySelector('.p-state').textContent
    })),
    log: [...document.querySelectorAll('#cwb-auto-log div')].map(d=>d.textContent).filter(t=>/通道|答案|完成/.test(t))
  }));
  console.log(JSON.stringify(r,null,2));
  console.log('JS 错误:', errs.length?errs:'无');
  await page.screenshot({path:'test/.tmp/shot3.png'});
  await b.close();
})();
