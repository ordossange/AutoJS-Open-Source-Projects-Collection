const { chromium } = require('playwright-core');
const path=require('path'),fs=require('fs'),http=require('http');
const exe='/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';
const PORT=8879;
const MIME={'.html':'text/html; charset=utf-8','.js':'application/javascript; charset=utf-8'};
const s=http.createServer((req,res)=>{
  const p=req.url.split('?')[0];
  const f=p==='/study-auto.user.js'?path.join(__dirname,'..','study-auto.user.js'):path.join(__dirname,p==='/'?'options.html':p.replace(/^\//,''));
  if(!fs.existsSync(f)){res.writeHead(404);res.end('nf');return;}
  res.writeHead(200,{'Content-Type':MIME[path.extname(f)]||'text/plain'});
  res.end(fs.readFileSync(f));
});
let pass=0,fail=0;
function ck(name,cond,extra){ if(cond){pass++;console.log('PASS',name);} else {fail++;console.log('FAIL',name, extra||'');} }
s.listen(PORT,'127.0.0.1',async()=>{
  const b=await chromium.launch({executablePath:exe,args:['--no-sandbox']});
  const pg=await b.newPage({viewport:{width:1440,height:900}});
  await pg.addInitScript((c)=>{ if(!sessionStorage.getItem('__s')){localStorage.setItem('cwb_auto_v2:cfg',JSON.stringify(c));sessionStorage.setItem('__s','1');} },{pool:[{id:'f',name:'mock',base:'http://fake.local/v1',key:'k',model:'m',enabled:true}],quizAuto:false,pane:'quiz',riskPace:false,riskReqGap:0});
  await pg.goto('http://127.0.0.1:'+PORT+'/options.html');
  await pg.waitForSelector('#cwb-auto-panel');
  await pg.waitForTimeout(1200);

  const r1=await pg.evaluate(()=>{
    const panel=document.getElementById('cwb-auto-panel');
    const nav=document.querySelector('.cwb-nav');
    const pane=document.querySelector('.cwb-pane.on');
    const cs=getComputedStyle(nav);
    return {
      w: Math.round(panel.getBoundingClientRect().width),
      navDir: cs.flexDirection,
      navH: Math.round(nav.getBoundingClientRect().height),
      cols: getComputedStyle(pane).gridTemplateColumns.split(' ').length,
      tabRows: new Set([...document.querySelectorAll('.cwb-tab')].map(t=>Math.round(t.getBoundingClientRect().top))).size
    };
  });
  ck('面板宽度 ≥900', r1.w>=900, r1.w);
  ck('标签栏横向', r1.navDir==='row', r1.navDir);
  ck('7 个标签同一行', r1.tabRows===1, '行数='+r1.tabRows);
  ck('内容两列', r1.cols===2, r1.cols);

  // 宽屏切换
  await pg.click('#cwb-auto-wide');
  await pg.waitForTimeout(400);
  const w2=await pg.evaluate(()=>Math.round(document.getElementById('cwb-auto-panel').getBoundingClientRect().width));
  ck('宽屏模式更宽', w2>r1.w, r1.w+' -> '+w2);
  await pg.click('#cwb-auto-wide');
  await pg.waitForTimeout(300);

  // 折叠
  await pg.click('#cwb-auto-min');
  await pg.waitForTimeout(300);
  const collapsed=await pg.evaluate(()=>document.getElementById('cwb-auto-body').offsetHeight===0);
  ck('折叠后内容隐藏', collapsed);
  await pg.click('#cwb-auto-min');
  await pg.waitForTimeout(300);

  // 每页两列且不溢出
  for (const p of ['course','video','quiz','mat','risk','auto','set']) {
    await pg.evaluate((n)=>{ document.querySelector('.cwb-tab[data-pane="'+n+'"]').click(); }, p);
    await pg.waitForTimeout(250);
    const r=await pg.evaluate(()=>{
      const pane=document.querySelector('.cwb-pane.on');
      const panes=document.querySelector('.cwb-panes');
      const kids=[...pane.children];
      const nCol=kids.filter(k=>k.classList.contains('cwb-col')).length;
      return {nCol, scroll: panes.scrollHeight-panes.clientHeight, h: Math.round(pane.getBoundingClientRect().height)};
    });
    ck('页 '+p+' 两列', r.nCol===2, 'col数='+r.nCol);
    ck('页 '+p+' 一屏不滚(1440x900)', r.scroll<=0, '溢出 '+r.scroll+'px');
  }

  // 快捷键切页
  await pg.click('#cwb-auto-head');
  await pg.keyboard.press('3');
  await pg.waitForTimeout(300);
  const onPane=await pg.evaluate(()=>document.querySelector('.cwb-pane.on').dataset.pane);
  ck('快捷键 3 切到作业', onPane==='quiz', onPane);

  // 徽标在标签内联
  const badge=await pg.evaluate(()=>{
    const em=document.querySelector('.cwb-tab[data-pane="quiz"] em');
    return {pos:getComputedStyle(em).position, txt:em.textContent};
  });
  ck('徽标内联显示', badge.pos==='static', badge.pos);
  ck('作业徽标有数字', /\d/.test(badge.txt), badge.txt);

  console.log('\n'+pass+'/'+(pass+fail)+' 通过');
  await b.close(); s.close();
  process.exit(fail?1:0);
});
