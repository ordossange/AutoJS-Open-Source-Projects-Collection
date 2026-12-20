const _fs=require('fs');try{_fs.mkdirSync(require('path').join(__dirname,'.tmp'),{recursive:true});}catch(e){}
const { chromium } = require('playwright-core');
const path = require('path'); const fs = require('fs');
const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';

(async () => {
  const b = await chromium.launch({ executablePath: exe, args:['--no-sandbox','--autoplay-policy=no-user-gesture-required'] });
  const page = await b.newPage({ viewport:{width:1200,height:900} });
  const errs=[]; page.on('pageerror',e=>errs.push('PAGEERROR: '+e.message));
  const code = fs.readFileSync(path.join(__dirname,'../study-auto.user.js'),'utf8');
  await page.route('**/study-auto.user.js', r=>r.fulfill({status:200,contentType:'application/javascript',body:code}));
  await page.addInitScript(()=>localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify({
    pool:[], quizAuto:false, videoAutoPlay:true, videoNext:true, videoRate:2,
    chapterSkip:true, lockRate:true, videoMute:true
  })));
  await page.goto('file://'+path.join(__dirname,'course.html'),{waitUntil:'load'});
  await page.waitForTimeout(13000);

  const r = await page.evaluate(() => {
    const v = document.getElementById('v');
    const before = v.playbackRate;
    try { v.playbackRate = 1; } catch(e) {}
    return {
      jumps: window.__jumps,
      activeIdx: [...document.querySelectorAll('.catalog li')].findIndex(x=>x.classList.contains('active')),
      rateLocked: v.playbackRate,
      rateBefore: before,
      progress: document.querySelector('.cwb-prog-txt') && document.querySelector('.cwb-prog-txt').textContent,
      courseName: document.querySelector('.cwb-course-name') && document.querySelector('.cwb-course-name').textContent,
      barW: document.querySelector('.cwb-prog i') && document.querySelector('.cwb-prog i').style.width,
      log: [...document.querySelectorAll('#cwb-auto-log div')].map(d=>d.textContent)
    };
  });
  console.log(JSON.stringify(r,null,2));
  console.log('JS 错误:', errs.length?errs:'无');
  await page.screenshot({path:'test/.tmp/shot-course.png'});
  await b.close();
})();
