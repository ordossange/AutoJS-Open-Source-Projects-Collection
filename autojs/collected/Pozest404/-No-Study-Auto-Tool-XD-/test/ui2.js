const _fs=require('fs');try{_fs.mkdirSync(require('path').join(__dirname,'.tmp'),{recursive:true});}catch(e){}
const { chromium } = require('playwright-core');
const path = require('path'); const fs = require('fs');
const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';
(async () => {
  const b = await chromium.launch({ executablePath: exe, args:['--no-sandbox'] });
  const p = await b.newPage({ viewport:{width:1200,height:950} });
  const errs=[]; p.on('pageerror',e=>errs.push(e.message));
  const code = fs.readFileSync(path.join(__dirname,'../study-auto.user.js'),'utf8');
  await p.route('**/study-auto.user.js', r=>r.fulfill({status:200,contentType:'application/javascript',body:code}));
  await p.addInitScript(()=>localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify({pool:[], quizAuto:false, videoAutoPlay:false})));
  await p.goto('file://'+path.join(__dirname,'hard.html'),{waitUntil:'load'});
  await p.waitForTimeout(1000);
  await p.click('#cwb-auto-set');            // 展开设置
  await p.click('#cwb-pool-free');           // 载入免费预设
  await p.waitForTimeout(400);
  const n1 = await p.$$eval('.cwb-prov', els=>els.length);
  await p.click('.cwb-prov:nth-child(2) .cwb-prov-h');  // 展开第二个
  await p.waitForTimeout(300);
  const n2 = await p.$$eval('.cwb-prov.open', els=>els.length);
  const states = await p.$$eval('.cwb-prov', els=>els.map(e=>e.querySelector('b').textContent+'|'+e.querySelector('.p-state').textContent));
  await p.screenshot({path:'test/.tmp/shot-pool.png'});
  console.log('预设条数:', n1, '展开数:', n2);
  console.log(states.join('\n'));
  console.log('JS 错误:', errs.length?errs:'无');
  await b.close();
})();
