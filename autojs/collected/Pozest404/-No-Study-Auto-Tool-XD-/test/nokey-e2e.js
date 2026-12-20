// 端到端：只有 Pollinations 免 Key 通道时，脚本能不能真的把题答出来
const { chromium } = require('playwright-core');
const path=require('path'), fs=require('fs'), http=require('http');
const exe='/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';
const ROOT='/home/zpoz/WorkBuddy/2026-12-06-00-11-58';
const PORT=8805;
const s=http.createServer((req,res)=>{
  const p=req.url.split('?')[0];
  const f = p === '/study-auto.user.js' ? path.join(ROOT,'study-auto.user.js')
    : path.join(ROOT,'test', p==='/'?'nokey.html':p.replace(/^\//,''));
  if(!fs.existsSync(f)){res.writeHead(404);res.end('nf');return;}
  res.writeHead(200,{'Content-Type':f.endsWith('.js')?'application/javascript; charset=utf-8':'text/html; charset=utf-8'});
  res.end(fs.readFileSync(f));
});
s.listen(PORT,'127.0.0.1',async()=>{
  const b=await chromium.launch({executablePath:exe,args:['--no-sandbox']});
  const pg=await b.newPage({viewport:{width:1000,height:800}});
  const errs=[]; pg.on('pageerror',e=>errs.push(e.message));
  await pg.addInitScript(()=>{
    localStorage.setItem('cwb_auto_v2:cfg',JSON.stringify({
      pool:[{id:'pollinations',name:'Pollinations（免 Key）',base:'https://text.pollinations.ai/openai',
             model:'openai',noKey:true,enabled:true}],
      quizAuto:true, quizAutoSubmit:false, videoAutoPlay:false, videoNext:false, pane:'quiz'
    }));
  });
  await pg.goto(`http://127.0.0.1:${PORT}/nokey.html`);
  await pg.waitForSelector('#cwb-auto-panel', {timeout:20000});

  let picked=null;
  for (let i=0;i<24;i++){            // 最多等 96 秒（45 秒限速 + 模型思考）
    await pg.waitForTimeout(4000);
    picked = await pg.evaluate(()=>{
      const r=document.querySelector('#q1 input:checked');
      return r? r.value : null;
    });
    if (picked) break;
  }
  const log = await pg.evaluate(()=>(document.getElementById('cwb-auto-log')||{}).innerText||'');
  console.log('选中:', picked);
  console.log('日志:\n' + log.split('\n').filter(l=>/答题|免|模型|通道|缓存/.test(l)).join('\n'));
  console.log('JS 错误:', errs.length? errs.join('|') : '无');
  console.log(picked === 'B' ? 'PASS 免 Key 通道端到端答对（B.80）' : 'FAIL 未答出或答错');
  await b.close(); s.close();
  process.exit(picked === 'B' ? 0 : 1);
});
