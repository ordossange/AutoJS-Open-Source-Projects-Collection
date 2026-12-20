// 真实网络验证：点「测试免 Key 通道」，看 Pollinations 是否真能答题（不走 mock）
const { chromium } = require('playwright-core');
const path=require('path'), fs=require('fs'), http=require('http');
const exe='/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';
const ROOT='/home/zpoz/WorkBuddy/2026-12-06-00-11-58';
const PORT=8804;
const s=http.createServer((req,res)=>{
  const p=req.url.split('?')[0];
  const f = p === '/study-auto.user.js' ? path.join(ROOT,'study-auto.user.js')
    : path.join(ROOT,'test', p==='/'?'hunt.html':p.replace(/^\//,''));
  if(!fs.existsSync(f)){res.writeHead(404);res.end('nf');return;}
  res.writeHead(200,{'Content-Type':f.endsWith('.js')?'application/javascript; charset=utf-8':'text/html; charset=utf-8'});
  res.end(fs.readFileSync(f));
});
s.listen(PORT,'127.0.0.1',async()=>{
  const b=await chromium.launch({executablePath:exe,args:['--no-sandbox']});
  const pg=await b.newPage({viewport:{width:1180,height:900}});
  await pg.addInitScript(()=>{
    localStorage.setItem('cwb_auto_v2:cfg',JSON.stringify({
      pool:[{id:'pollinations',name:'Pollinations（免 Key）',base:'https://text.pollinations.ai/openai',
             model:'openai',noKey:true,enabled:true}],
      pane:'set', videoAutoPlay:false, videoNext:false
    }));
  });
  await pg.goto(`http://127.0.0.1:${PORT}/hunt.html`);
  await pg.waitForSelector('.cwb-tab[data-pane="set"]', {timeout:20000});
  await pg.evaluate(()=>document.querySelector('.cwb-tab[data-pane="set"]').click());
  await pg.waitForTimeout(400);
  await pg.click('#cwb-pool-nokey');
  await pg.waitForTimeout(30000);
  const r = await pg.evaluate(()=>({
    log: (document.getElementById('cwb-auto-log')||{}).innerText||'',
    badge: (document.querySelector('.cwb-prov .p-state')||{}).textContent
  }));
  console.log('--- 日志 ---'); console.log(r.log);
  console.log('--- 徽章 ---', r.badge);
  await b.close(); s.close();
});
