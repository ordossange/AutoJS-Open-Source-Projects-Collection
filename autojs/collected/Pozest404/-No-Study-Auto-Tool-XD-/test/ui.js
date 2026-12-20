const _fs=require('fs');try{_fs.mkdirSync(require('path').join(__dirname,'.tmp'),{recursive:true});}catch(e){}
const { chromium } = require('playwright-core');
const path = require('path'); const fs = require('fs');
const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';
(async () => {
  const b = await chromium.launch({ executablePath: exe, args:['--no-sandbox'] });
  const p = await b.newPage({ viewport:{width:1100,height:900} });
  const code = fs.readFileSync(path.join(__dirname,'../study-auto.user.js'),'utf8');
  await p.route('**/study-auto.user.js', r=>r.fulfill({status:200,contentType:'application/javascript',body:code}));
  await p.addInitScript(()=>localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify({quizAuto:false,videoAutoPlay:false,apiBase:'http://x/v1',apiKey:'sk-demo',model:'deepseek-chat'})));
  await p.goto('file://'+path.join(__dirname,'hard.html'),{waitUntil:'load'});
  await p.waitForTimeout(1200);
  await p.click('#cwb-auto-set');
  await p.waitForTimeout(400);
  await p.screenshot({path:'test/.tmp/shot-ui.png'});
  await b.close();
})();
