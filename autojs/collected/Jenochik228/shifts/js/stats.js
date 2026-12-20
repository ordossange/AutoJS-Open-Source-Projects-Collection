/* Мои смены: Статистика, поиск, график друзей. Файлы подключаются подряд в index.html, общие переменные и функции у них общие. */
/* ---------- статистика: сравнение месяцев и год ---------- */
const payOn=()=>!!(S.pay&&S.pay.mode!=='none'&&(S.pay.rate||S.pay.base))&&paidOn();   // зарплата — платная функция (js/ai-auto.js)
let statTab='months',statY=null,statMode='h';
const monthName=d=>d.toLocaleDateString(LOC[LANG],{month:'short'}).replace('.','');
function monthStat(ym){
  let h=0,s=0,ot=0,v=0,pg=0,sk=0;
  for(const[k,e]of Object.entries(S.days)){
    if(!k.startsWith(ym))continue;
    const t=e.t&&type(e.t);
    if(t&&!t.overlay){const x=dayHours(e,t);h+=x;if(x>0)s++;if(t.key==='v')v++;else if(t.key==='pg')pg++;else if(t.key==='s')sk++}
    for(const x of Object.values(e.ov||{}))ot+=+x||0;   // nadčas — отдельная строка: в часы и в число смен не входит
  }
  return{h:r2(h),s,ot:r2(ot),v,pg,sk,C:payOn()?payCalc(ym,S.pay):null};
}
function statsHtml(){
  const pay=payOn();if(!pay)statMode='h';
  const tabs=`<div class="seg" style="margin-bottom:12px"><button data-stab="months" class="${statTab==='months'?'on':''}">${tr('stMonths')}</button><button data-stab="year" class="${statTab==='year'?'on':''}">${tr('stYear')}</button></div>`;
  return tabs+(statTab==='year'?yearHtml(pay):monthsHtml(pay));
}
function monthsHtml(pay){
  const ms=[];
  for(let i=5;i>=0;i--){const d=new Date(cur.getFullYear(),cur.getMonth()-i,1);ms.push({d,s:monthStat(`${d.getFullYear()}-${pad(d.getMonth()+1)}`)})}
  const money=statMode==='m';
  const val=m=>money?(m.s.C?m.s.C.net:0):m.s.h;
  const fv=v=>money?Math.round(v)+' €':nf(v);
  const mx=Math.max(1,...ms.map(val));
  const bars=ms.map((m,i)=>`<div class="mb${i===5?' on':''}"><b>${fv(val(m))}</b><i style="height:max(3px,calc((100% - 38px)*${(val(m)/mx).toFixed(3)}))"></i><span>${esc(monthName(m.d))}</span></div>`).join('');
  const a=ms[5],p=ms[4],dv=r2(val(a)-val(p)),pct=val(p)?Math.round(dv/val(p)*100):null,sg=dv>0?'+':dv<0?'−':'';
  const delta=`<div class="muted" style="text-align:center">${tr('stVs')}: <b style="color:${dv<0?'#e5484d':dv>0?'#16a34a':'var(--text)'}">${sg}${fv(Math.abs(dv))}${money?'':' '+tr('h')}${pct!==null?` (${sg}${Math.abs(pct)} %)`:''}</b></div>`;
  const rows=[[tr('stHours'),x=>nf(x.h)],[tr('stShifts'),x=>x.s]];
  if(!isBrig())rows.push([tr('stOt'),x=>nf(x.ot)],[tr('stVac'),x=>x.v],[tr('stPg'),x=>x.pg],[tr('stSick'),x=>x.sk]);
  if(pay)rows.push([tr('stNet'),x=>x.C?fx(x.C.net)+' €':'—']);
  const tbl=`<div class="cmp"><span></span><b>${esc(monthName(p.d))}</b><b>${esc(monthName(a.d))}</b>`+rows.map(([l,f])=>`<span>${l}</span><span>${f(p.s)}</span><span>${f(a.s)}</span>`).join('')+`</div>`;
  const seg=pay?`<div class="seg" style="margin-bottom:4px"><button data-smode="h" class="${money?'':'on'}">${tr('stHours')}</button><button data-smode="m" class="${money?'on':''}">${tr('stMoney')}</button></div>`:'';
  return`${seg}<div class="mbars">${bars}</div>${delta}<div class="sec">${tbl}</div><div class="muted" style="margin-top:10px">${tr('stPlanNote')}</div>`;
}
function yearHtml(pay){
  const y=statY==null?cur.getFullYear():statY;statY=y;
  const T={h:0,s:0,ot:0,v:0,pg:0,sk:0,gross:0,con:0,tax:0,net:0},list=[];
  for(let m=1;m<=12;m++){
    const s=monthStat(`${y}-${pad(m)}`);
    T.h+=s.h;T.s+=s.s;T.ot+=s.ot;T.v+=s.v;T.pg+=s.pg;T.sk+=s.sk;
    if(s.C){T.gross+=s.C.gross;T.con+=s.C.cTot;T.tax+=s.C.tax;T.net+=s.C.net}
    list.push([m,s]);
  }
  const row=(l,v,cls='')=>`<div class="pr ${cls}"><span>${l}</span><b>${v}</b></div>`;
  const nav=`<div class="paymon"><button class="icon" data-sy="-1" aria-label="${tr('prev')}">${ico('chevL',18)}</button><span>${y}</span><button class="icon" data-sy="1" aria-label="${tr('next')}">${ico('chevR',18)}</button></div>`;
  let h=nav;
  if(pay)h+=`<div class="paybig"><small>${tr('stNetYear')}</small><b>≈ ${fx(T.net)} €</b></div>`;
  h+=row(tr('stHours'),nf(T.h)+' '+tr('h'))+row(tr('stShifts'),T.s)+(isBrig()?'':row(tr('stOt'),nf(T.ot)+' '+tr('h'))+row(tr('stVac'),T.v+' '+tr('daysShort'))+row(tr('stPg'),T.pg+' '+tr('daysShort'))+row(tr('stSick'),T.sk+' '+tr('daysShort')));
  if(pay)h+=row(tr('stGross'),fx(T.gross)+' €','tot')+row('− '+tr('stCon'),fx(T.con)+' €','neg')+row('− '+tr('stTax'),fx(T.tax)+' €','neg')+row(tr('stNet'),fx(T.net)+' €','tot');
  h+=`<div class="sec"><h3>${tr('stByMonth')}</h3>`+list.filter(([,s])=>s.h||s.v||s.pg||s.sk).map(([m,s])=>row(esc(monthName(new Date(y,m-1,1))),`${nf(s.h)} ${tr('h')}${s.C?` · ${fx(s.C.net)} €`:''}`)).join('')+`</div>`;
  return h+`<div class="muted" style="margin-top:10px">${tr('stPlanNote')}${pay?' '+tr('stNoPay'):''}</div>`;
}

/* ---------- поиск по заметкам и категориям ---------- */
let findQ='';const findT=new Set();
function findResults(){
  const q=findQ.trim().toLowerCase(),keys=[];let hrs=0;
  for(const[k,e]of Object.entries(S.days)){
    const ids=new Set([e.t,...Object.keys(e.ov||{})].filter(id=>id&&type(id)));
    if(findT.size&&![...findT].some(id=>ids.has(id)))continue;
    const note=e.note||'';
    if(q){const names=[...ids].map(id=>nm(type(id))).join(' ');if(!(note+' '+names).toLowerCase().includes(q))continue}
    else if(!findT.size&&!note)continue;
    keys.push(k);
    const t=e.t&&type(e.t);if(t&&!t.overlay)hrs+=dayHours(e,t);
    for(const v of Object.values(e.ov||{}))hrs+=+v||0;
  }
  keys.sort().reverse();
  if(!keys.length)return`<div class="muted" style="margin-top:12px">${tr(q||findT.size?'fdEmpty':'fdHint')}</div>`;
  const rows=keys.slice(0,150).map(k=>{
    const e=S.days[k],t=e.t&&type(e.t)&&!type(e.t).overlay?type(e.t):null;
    const when=parse(k).toLocaleDateString(LOC[LANG],{weekday:'short',day:'numeric',month:'short',year:'numeric'});
    const hh=t?dayHours(e,t):0;
    return`<button class="frow" data-fk="${k}"><span class="dot" style="background:${t?t.color:'var(--muted)'}">${t?esc(sh(t)):'•'}</span>
      <span class="nm"><b>${esc(when)}</b>${e.note?`<small>${esc(e.note)}</small>`:t?`<small>${esc(nm(t))}</small>`:''}</span><span class="muted">${hh?nf(hh)+' '+tr('h'):''}</span></button>`;
  }).join('');
  return`<div class="muted" style="margin:12px 2px 0">${tr('fdCount',{n:keys.length,h:nf(r2(hrs))})}</div>${rows}`;
}
function findHtml(){
  const chips=S.types.map(t=>`<button class="chip${findT.has(t.id)?' on':''}" data-ft="${t.id}"><i style="background:${t.color}"></i>${esc(nm(t))}</button>`).join('');
  return`<input type="search" id="findQ" value="${esc(findQ)}" placeholder="${esc(tr('fdPh'))}" autocomplete="off" style="width:100%"><div class="chips">${chips}</div><div id="findRes">${findResults()}</div>`;
}

/* ---------- график друзей: ссылка, сравнение, наложение на календарь ---------- */
const FRK='shiftcal.friends',FRS='shiftcal.frshow',FRN='shiftcal.me';
let friends=[],frShow='',frMe='',frOpen=null,frFilter='free';
try{friends=JSON.parse(localStorage.getItem(FRK)||'[]');frShow=localStorage.getItem(FRS)||'';frMe=localStorage.getItem(FRN)||'';if(!Array.isArray(friends))friends=[]}catch{friends=[]}
if(frShow&&!friends.some(f=>f.id===frShow))frShow='';
const saveFr=()=>{try{localStorage.setItem(FRK,JSON.stringify(friends));localStorage.setItem(FRS,frShow)}catch{}};
const b64u=u=>{let s='';u.forEach(c=>s+=String.fromCharCode(c));return btoa(s).replace(/\+/g,'-').replace(/\//g,'_').replace(/=+$/,'')};
const unb64u=s=>{s=s.replace(/-/g,'+').replace(/_/g,'/');while(s.length%4)s+='=';return Uint8Array.from(atob(s),c=>c.charCodeAt(0))};
async function packShare(obj){
  const raw=new TextEncoder().encode(JSON.stringify(obj));
  if(typeof CompressionStream!=='undefined'){
    try{return'z'+b64u(new Uint8Array(await new Response(new Blob([raw]).stream().pipeThrough(new CompressionStream('deflate-raw'))).arrayBuffer()))}catch{}
  }
  return'j'+b64u(raw);
}
// данные из ссылки приходят снаружи: проверяем всё и оставляем только безопасные значения
async function unpackShare(code){
  code=String(code).trim();
  const m=code.match(/[#&?]f=([A-Za-z0-9_-]+)/);if(m)code=m[1];
  // онлайн-ссылка (L + код): график берётся с сервера и дальше обновляется сам (js/social.js)
  const live=/^L([a-z0-9]{10})$/.exec(code);
  if(live){
    if(typeof aiaOn!=='function'||!aiaOn())throw new Error('bad');
    const r=await fetch(CLOUD.aiUrl.replace(/\/+$/,'')+'/share/'+live[1]);if(!r.ok)throw new Error('bad');
    return{...cleanShare((await r.json()).data),live:live[1]};
  }
  if(!/^[zj][A-Za-z0-9_-]+$/.test(code))throw new Error('bad');
  let raw=unb64u(code.slice(1));
  if(code[0]==='z')raw=new Uint8Array(await new Response(new Blob([raw]).stream().pipeThrough(new DecompressionStream('deflate-raw'))).arrayBuffer());
  return cleanShare(JSON.parse(new TextDecoder().decode(raw)));
}
// проверка графика из ссылки или с сервера: оставляем только безопасные значения
function cleanShare(o){
  if(!o||o.v!==1||!Array.isArray(o.t)||!Array.isArray(o.d)||!/^\d{4}-\d{2}-\d{2}$/.test(o.b))throw new Error('bad');
  const hm=x=>/^([01]\d|2[0-3]):[0-5]\d$/.test(x)?x:'';
  const t=o.t.slice(0,30).map(x=>Array.isArray(x)?{n:String(x[0]||'').slice(0,24),s:String(x[1]||'').slice(0,3),c:/^#[0-9a-f]{6}$/i.test(x[2])?x[2]:'#888888',a:hm(x[3]),b:hm(x[4]),w:x[5]?1:0,ov:x[6]?1:0}:null);
  const day=x=>Array.isArray(x)&&Number.isInteger(x[0])&&x[0]>=0&&x[0]<400&&t[x[1]];
  const d=o.d.slice(0,400).filter(day).filter(x=>!t[x[1]].ov).map(x=>hm(x[2])&&hm(x[3])?[x[0],x[1],x[2],x[3]]:[x[0],x[1]]);
  const ot=(Array.isArray(o.o)?o.o:[]).slice(0,400).filter(day).filter(x=>t[x[1]].ov&&+x[2]>0&&+x[2]<=24).map(x=>[x[0],x[1],Math.round(+x[2]*100)/100]);
  return{n:String(o.n||'').slice(0,24),b:o.b,t:t.map(x=>x||{n:'',s:'',c:'#888888',a:'',b:'',w:0}),d,o:ot};
}
// ник в графике: имя для друзей, иначе имя профиля, иначе начало почты
// ник в графике: «Ваше имя» здесь же или имя из профиля. Почту не показываем никогда.
const shareNick=()=>frMe||(typeof profName==='function'&&profName())||'';
// без ника график не публикуем: просим вписать его в поле «Ваше имя»
function needNick(){
  if(shareNick())return false;
  toast(tr('frNeedNick',{f:tr('frMyName')}),false,6000);
  const i=$('frName');if(i){i.focus();i.scrollIntoView({block:'center',behavior:reduceMotion()?'auto':'smooth'})}
  return true;
}
// График для друзей: прошлый месяц и три вперёд, все категории (отпуск, Paragraf, больничный…), своё время смены и nadčas.
// d: [день от начала, категория, начало?, конец?]; o: [день, категория nadčas, часы]. Старые приложения читают только d.
function buildShare(){
  const from=new Date();from.setDate(1);from.setHours(0,0,0,0);from.setMonth(from.getMonth()-1);
  const to=new Date(from.getFullYear(),from.getMonth()+4,0),types=[],idx=new Map(),days=[],ots=[];
  const ti=t=>{let i=idx.get(t.id);if(i===undefined){i=types.length;idx.set(t.id,i);types.push([nm(t).slice(0,24),sh(t).slice(0,3),t.color,t.start||'',t.end||'',isWork(t)?1:0,t.overlay?1:0])}return i};
  for(const d=new Date(from);d<=to;d.setDate(d.getDate()+1)){
    const e=S.days[fmt(d)];if(!e)continue;
    const o=Math.round((d-from)/864e5),t=e.t&&type(e.t);
    if(t&&!t.overlay)days.push(e.s&&e.e?[o,ti(t),e.s,e.e]:[o,ti(t)]);
    for(const[id,h]of Object.entries(e.ov||{})){const ot=type(id);if(ot&&+h>0)ots.push([o,ti(ot),r2(+h)])}
  }
  return{v:1,n:shareNick(),b:fmt(from),t:types,d:days,o:ots};
}
function addFriend(o){
  const name=o.n||tr('frNoName');
  const old=friends.find(f=>f.n.toLowerCase()===name.toLowerCase());
  const f={id:old?old.id:Date.now().toString(36),n:name,b:o.b,t:o.t,d:o.d,o:o.o||[],...(o.live?{live:o.live}:{})};   // live — код онлайн-графика
  if(old)friends[friends.indexOf(old)]=f;else friends.push(f);
  if(!frShow)frShow=f.id;
  saveFr();return f;
}
function friendDays(id){
  const f=friends.find(x=>x.id===id);if(!f)return null;
  const b=parse(f.b),M={};
  for(const[o,i]of f.d){const t=f.t[i];if(t)M[fmt(new Date(b.getFullYear(),b.getMonth(),b.getDate()+o))]=t}
  return M;
}
async function shareMine(){
  if(needNick())return;
  const o=buildShare();
  if(!o.d.length){toast(tr('frEmpty'),false);return}
  const url=location.href.split('#')[0].split('?')[0]+'#f='+await packShare(o);
  const box=$('frLink');if(box)box.innerHTML=`<textarea readonly rows="3" id="frLinkTa">${esc(url)}</textarea>`;
  if(navigator.share&&matchMedia('(pointer:coarse)').matches){
    try{await navigator.share({title:tr('frTitle'),text:tr('frShareTxt',{n:frMe||''}),url});return}
    catch(err){if(err.name==='AbortError')return}
  }
  try{await navigator.clipboard.writeText(url);toast(tr('frCopied'),false)}catch{}
  const ta=$('frLinkTa');if(ta){ta.focus();ta.select()}
}
const frDate=k=>parse(k).toLocaleDateString(LOC[LANG],{weekday:'short',day:'numeric',month:'short'});
function frCompareHtml(f){
  const base=parse(f.b),today=fmt(new Date()),list=[];let free=0,work=0;
  for(const[o,i]of f.d){
    const k=fmt(new Date(base.getFullYear(),base.getMonth(),base.getDate()+o)),ft=f.t[i];
    if(k<today||!ft)continue;
    const e=S.days[k],mt=e&&e.t&&type(e.t),mine=mt&&!mt.overlay?mt:null;
    const kind=mine&&!ft.w&&!isWork(mine)?'free':mine&&ft.w&&isWork(mine)?'work':'mix';
    if(kind==='free')free++;else if(kind==='work')work++;
    list.push({k,ft,mine,kind});
  }
  const shown=frFilter==='all'?list:list.filter(x=>x.kind===frFilter);
  const chip=(t,c)=>`<span class="cd" style="background:${c}">${esc(t)}</span>`;
  const rows=shown.map(x=>`<div class="frrow"><span class="fd">${esc(frDate(x.k))}</span><span class="fp">${x.mine?chip(sh(x.mine),x.mine.color):'<span class="muted">—</span>'}${chip(x.ft.s||'•',x.ft.c)}</span><span class="fe">${x.kind==='free'?'🎉':x.kind==='work'?'🤝':''}</span></div>`).join('');
  const fl=(k,l)=>`<button data-frf="${k}" class="${frFilter===k?'on':''}">${l}</button>`;
  return`<div class="muted" style="margin-bottom:10px">${tr('frVs',{n:esc(f.n)})}</div>
    <div class="stats"><div class="stat"><b>${free}</b><span>${tr('frSumFree')}</span></div><div class="stat"><b>${work}</b><span>${tr('frSumWork')}</span></div></div>
    <div class="seg" style="margin:12px 0 4px">${fl('free',tr('frTogFree'))}${fl('work',tr('frTogWork'))}${fl('all',tr('frTogAll'))}</div>
    ${rows||`<div class="muted" style="margin-top:12px">${tr('frNoMatch')}</div>`}`;
}
function friendsHtml(){
  if(typeof liveRefresh==='function')liveRefresh();   // онлайн-графики друзей подтягиваются при открытии раздела
  if(frOpen){const f=friends.find(x=>x.id===frOpen);if(f)return frCompareHtml(f);frOpen=null}
  const list=friends.map(f=>`<div class="bal"><div class="bh"><span class="dot" style="background:var(--accent)">${esc([...f.n][0]||'?').toUpperCase()}</span><span class="nm">${esc(f.n)}${f.live?` <i class="pro">${f.gone?tr('frGone'):tr('frLiveTag')}</i>`:''}</span>
      <label class="sw"><input type="checkbox" data-frshow="${f.id}" ${frShow===f.id?'checked':''}><span></span></label></div>
      <div class="muted">${tr('frShowCal')}</div>
      <div class="row" style="margin-top:8px"><button class="primary" data-frcal="${f.id}">${ico('calendar',16)} ${tr('frCal')}</button><button data-fropen="${f.id}">${tr('frCompare')}</button><button class="ghost" data-frren="${f.id}">${ico('edit',16)} ${tr('frRenameBtn')}</button><button class="danger ghost" data-frdel="${f.id}">${tr('frDel')}</button></div></div>`).join('');
  return`<div class="muted">${tr('frHint')}</div>
    <div class="sec"><h3>${tr('frMine')}</h3>
      <label class="f"><span>${tr('frMyName')}</span><input type="text" id="frName" maxlength="24" value="${esc(frMe)}" placeholder="${esc((typeof profName==='function'&&profName())||tr('frMyNamePh'))}"></label>
      <button class="primary" data-frshare style="width:100%;margin-top:10px">${ico('link',16)} ${tr('frShare')}</button>
      <div id="frLink"></div>${typeof liveHtml==='function'?liveHtml():''}</div>
    <div class="sec"><h3>${tr('frList')}</h3>${list||`<div class="muted">${tr('frNone')}</div>`}
      <div class="row" style="margin-top:8px;flex-wrap:nowrap"><input type="text" id="frPaste" placeholder="${esc(tr('frPastePh'))}" autocomplete="off" style="flex:1;min-width:0"><button data-frpaste>${tr('frAdd')}</button></div>
      <div class="muted" style="margin-top:8px">${tr('frSafari')}</div></div>`;
}
