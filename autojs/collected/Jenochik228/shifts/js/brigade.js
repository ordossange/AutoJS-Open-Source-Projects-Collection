/* Мои смены: Режим бригадника: шаблоны времени, цель, занятость, подтверждение по факту. Файлы подключаются подряд в index.html, общие переменные и функции у них общие. */
/* ---------- режим бригадника: шаблоны времени, цель, занятость, подтверждение по факту ---------- */
const ROLEK='shiftcal.role';
let ROLE='';try{ROLE=localStorage.getItem(ROLEK)||''}catch{}
const setRole=r=>{ROLE=r;try{localStorage.setItem(ROLEK,r)}catch{}};
// режим зарплаты главнее: если он выбран, роль берётся из него; иначе из выбора на первом экране
const isBrig=()=>S.pay&&S.pay.mode&&S.pay.mode!=='none'?S.pay.mode==='student':ROLE==='student';

// категории, которых у бригадника нет: nadčas, отпуск, Paragraf, больничный
const brigHides=t=>isBrig()&&(!!t.overlay||['v','pg','s'].includes(t.key));
const MAX_SHIFT=12;   // легальный максимум смены: дольше пользователь может поставить сам, но с предупреждением
const isLong=(a,b)=>isBrig()&&!!a&&!!b&&span(a,b)>MAX_SHIFT;
const warnLong=(a,b)=>{if(isLong(a,b))toast(tr('maxShift'),false,6500)};
// 1. шаблоны времени
const DEF_TPL=[['06:00','16:00'],['08:00','14:00'],['14:00','22:00']];
const tplList=()=>Array.isArray(S.tpl)?S.tpl:DEF_TPL.map(([s,e])=>({s,e}));
const tFmt=t=>{const[a,b]=t.split(':');return b==='00'?String(+a):`${+a}:${b}`};
const tplLabel=t=>`${tFmt(t.s)}–${tFmt(t.e)}`;
const tplIsNight=t=>toMin(t.e)<=toMin(t.s)||toMin(t.s)>=18*60;
const tplType=t=>S.types.find(x=>x.key===(tplIsNight(t)?'n':'d'))||S.types.find(x=>isWork(x));
const tplNet=t=>{const ty=tplType(t);return ty?netOf(span(t.s,t.e),ty):0};
let tplEdit=false;
function tplHtml(e){
  const chips=tplList().map((t,i)=>`<span class="tc"><button data-tpl="${i}"><b>${span(t.s,t.e)>MAX_SHIFT?ico('alert',12)+' ':''}${tplLabel(t)}</b><small>${nf(tplNet(t))} ${tr('h')}</small></button>${tplEdit?`<button class="x" data-tpldel="${i}" aria-label="${tr('remove')}">${ico('x',18)}</button>`:''}</span>`).join('');
  return`<div class="tplrow"><div class="tplh"><span>${tr('tplTitle')}</span><button class="ghost${tplEdit?' on':''}" data-tpledit aria-label="${tr('edit')}">${ico('edit',16)}</button></div>
    <div class="emos tpls">${chips}<button class="busyb${e.busy?' on':''}" data-busy>${ico('ban',16)} ${tr('tplBusy')}</button></div>
    ${tplEdit?`<div class="row" style="flex-wrap:nowrap;margin-top:6px"><input type="time" id="tplS" value="08:00"><span>–</span><input type="time" id="tplE" value="16:00"><button class="primary" data-tpladd>${tr('tplAdd')}</button></div>`:''}</div>`;
}
function tplAddTimes(s,e){
  if(!s||!e||s===e)return false;
  if(!Array.isArray(S.tpl))S.tpl=DEF_TPL.map(([a,b])=>({s:a,e:b}));
  if(S.tpl.some(t=>t.s===s&&t.e===e))return false;
  S.tpl.push({s,e});S.tpl.sort((a,b)=>toMin(a.s)-toMin(b.s)||toMin(a.e)-toMin(b.e));S.tpl=S.tpl.slice(0,12);save();return true;
}
function tplApply(i){
  const t=tplList()[i],ty=t&&tplType(t);if(!ty)return;
  snap();const x=S.days[dayKey]||{};
  x.t=ty.id;delete x.auto;delete x.busy;delete x.ok;
  if(t.s===ty.start&&t.e===ty.end){delete x.s;delete x.e}else{x.s=t.s;x.e=t.e}
  if(dayKey<fmt(new Date()))x.ok=1;
  S.days[dayKey]=x;done(tr('shiftChanged'));closeDlg($('catSheet'));if($('dayDlg').open)renderDay();
  warnLong(t.s,t.e);
}
function toggleBusy(){
  snap();const x=S.days[dayKey]||{};
  if(x.busy){delete x.busy;S.days[dayKey]=x;cleanup(dayKey);save();render();renderCatNow();return}
  // «не могу»: смена на этот день снимается, день штрихуется
  const had=!!x.t;
  x.busy=1;delete x.t;delete x.auto;delete x.s;delete x.e;delete x.ok;
  S.days[dayKey]=x;save();render();
  closeDlg($('catSheet'));if($('dayDlg').open)renderDay();
  if(had)toast(tr('busyCleared'));
}

// 3. занятость по дням недели (учёба, другая работа)
const wdNames=()=>[1,2,3,4,5].map(d=>[d,new Date(2024,0,7+d).toLocaleDateString(LOC[LANG],{weekday:'short'})]);
const isBusyDay=(k,e)=>!!(e&&e.busy)||(S.busyWd||[]).includes(parse(k).getDay());

// 2. цель на месяц
function netPerHour(){
  if(!payOn())return 0;
  const P=payFix(S.pay),hr=P.payType==='monthly'?(+P.base||0)/((+P.dayH||8)*21):+P.rate||0;
  const c=P.contrib.reduce((a,x)=>a+(+x[1]||0),0)/100;
  return hr*(1-c)*(1-(+P.taxRate||0)/100);
}
const spreadPick=(arr,cnt)=>Array.from({length:cnt},(_,j)=>arr[Math.floor((j+.5)*arr.length/cnt)]);
// чистая зарплата месяца, если добавить смены по шаблону t в cnt свободных дней (расчёт по всем настройкам зарплаты)
function simNet(ym,empty,t,cnt){
  const ty=tplType(t),ks=spreadPick(empty,cnt),saved=ks.map(k=>S.days[k]);
  ks.forEach(k=>{const x={t:ty.id};if(!(t.s===ty.start&&t.e===ty.end)){x.s=t.s;x.e=t.e}S.days[k]=x});
  try{return payCalc(ym,S.pay).net}
  finally{ks.forEach((k,i)=>{if(saved[i]===undefined)delete S.days[k];else S.days[k]=saved[i]})}
}
function goalState(ym){
  const g=S.goal;if(!g||!(g.v>0))return null;
  const today=fmt(new Date()),[y,m]=ym.split('-').map(Number),n=new Date(y,m,0).getDate(),empty=[];
  let wk=0,pl=0;
  for(let d=1;d<=n;d++){
    const k=`${ym}-${pad(d)}`,e=S.days[k],t=e&&e.t&&type(e.t);
    let h=0;if(t&&!t.overlay)h+=dayHours(e,t);
    if(e)for(const v of Object.values(e.ov||{}))h+=+v||0;
    if(k<=today)wk+=h;else pl+=h;
    const wd=new Date(y,m-1,d).getDay();
    // только будни (пн–пт), не праздники, не «занят»
    if(k>today&&wd>=1&&wd<=5&&!(e&&e.t)&&!isBusyDay(k,e)&&!holidaysFor('SK',y)[k]&&!holidayOf(k))empty.push(k);
  }
  const u=g.u==='e'?'e':'h',target=+g.v;
  const okTpl=tplList().map((t,i)=>({t,i,len:tplNet(t)})).filter(x=>x.len>0&&span(x.t.s,x.t.e)<=MAX_SHIFT);
  let a,b,left,needH;const vars=[];
  if(u==='h'){
    a=wk;b=pl;left=Math.max(0,target-wk-pl);needH=left;
    const seen=new Set();
    okTpl.forEach(({i,len})=>{
      if(seen.has(len)||!(needH>0))return;
      seen.add(len);const cnt=Math.ceil(needH/len-1e-9);vars.push({i,len,cnt,fit:cnt<=empty.length});
    });
  }else{
    if(!payOn())return{u,target,nopay:true};
    // деньги считаются по ВСЕМ настройкам зарплаты (ставка, надбавки, бонусы, налоги): смены примеряются на свободные дни
    const C=payCalc(ym,S.pay),Cn=payCalc(ym,S.pay,today);
    a=Cn.net;b=Math.max(0,C.net-Cn.net);left=Math.max(0,target-C.net);
    needH=0;
    if(left>0&&empty.length&&okTpl.length){
      const f0=okTpl[0],c0=Math.min(3,empty.length),mg=(simNet(ym,empty,f0.t,c0)-C.net)/(c0*f0.len);
      needH=mg>0?left/mg:left/Math.max(netPerHour(),.01);
      const seen=new Set();
      okTpl.forEach(({t,i,len})=>{
        if(seen.has(len))return;seen.add(len);
        if(simNet(ym,empty,t,empty.length)<target-.005){vars.push({i,len,cnt:empty.length,fit:false});return}
        let lo=1,hi=empty.length;
        while(lo<hi){const mid=(lo+hi)>>1;if(simNet(ym,empty,t,mid)>=target-.005)hi=mid;else lo=mid+1}
        vars.push({i,len,cnt:lo,fit:true});
      });
    }else if(left>0){needH=left/Math.max(netPerHour(),.01)}
  }
  return{u,target,wk:r2(a),pl:r2(b),left:r2(left),needH:r2(needH),free:empty.length,empty,vars};
}
const goalUnit=u=>u==='e'?'€':tr('h');
function goalHtml(){
  const g=S.goal||{u:'h',v:0},ym=monthKey(),s=goalState(ym),e=g.u==='e';
  let h=`<div class="muted" style="margin-bottom:10px">${tr('goalHint')} ${tr('goalRule')}</div>
    <div class="sec" style="margin-top:0"><h3>${tr('goalSet')}</h3>
      <div class="seg"><button data-gu="h" class="${e?'':'on'}">${tr('goalUnitH')}</button><button data-gu="e" class="${e?'on':''}">${tr('goalUnitE')}</button></div>
      <div class="row" style="margin-top:8px;flex-wrap:nowrap"><input type="number" id="goalV" min="0" step="${e?10:1}" inputmode="decimal" value="${g.v||''}" placeholder="${e?'600':'84'}" style="flex:1;min-width:0"><span class="muted">${goalUnit(g.u)}</span></div>
      ${g.v>0||goalAutoKeys(ym).length?`<button class="ghost danger" data-goalreset style="width:100%;margin-top:10px">${ico('undo',16)} ${tr('goalReset')}</button>`:''}</div>`;
  if(s&&s.nopay)h+=`<div class="muted" style="margin-top:10px">${tr('goalNoPay')}</div>`;
  else if(s){
    const pct=x=>Math.min(100,x/s.target*100);
    h+=`<div class="sec"><h3>${monthLabel(cur)}</h3><div class="bal"><div class="bbar stack"><i style="width:${pct(s.wk)}%;background:var(--accent)"></i><i style="width:${Math.min(100-pct(s.wk),pct(s.pl))}%;background:var(--accent-soft)"></i></div>
      <div class="muted">${tr('goalWk')}: <b>${nf(s.wk)}</b> · ${tr('goalPl')}: <b>${nf(s.pl)}</b> · ${tr('goalLeft')}: <b>${nf(s.left)}</b> ${tr('goalOf',{t:nf(s.target)+' '+goalUnit(s.u)})}</div></div></div>`;
    if(s.left>0){
      h+=`<div class="sec"><h3>${tr('goalPlanTitle')}</h3><div class="muted">${tr('goalNeed',{h:nf(s.needH)})} · ${tr('goalFree',{n:s.free})}</div>`;
      const fit=s.vars.filter(v=>v.fit);
      h+=fit.length?fit.map(v=>{const t=tplList()[v.i];return`<button class="lrow" data-plan="${v.i}" style="margin-top:6px"><span class="lcode">${v.cnt}</span><span class="lname"><b>${v.cnt} × ${tplLabel(t)}</b><small>${nf(v.len)} ${tr('h')}</small></span><span class="muted">${ico('chevR',16)}</span></button>`}).join('')+`<div class="muted" style="margin-top:8px">${tr('goalPlanHint')}</div>`
        :`<div class="muted" style="margin-top:6px">${tr('goalNoDays')}</div>`;
      h+='</div>';
    }
  }
  const bw=S.busyWd||[];
  h+=`<div class="sec"><h3>${tr('goalBusyWd')}</h3><div class="chips">${wdNames().map(([d,n])=>`<button class="chip${bw.includes(d)?' on':''}" data-bwd="${d}">${esc(n)}</button>`).join('')}</div><div class="muted" style="margin-top:8px">${tr('goalBusyWdHint')}</div></div>`;
  return h;
}
// предложенные (пунктирные) смены месяца — их ставит «разложить по дням»; отмеченные вами смены сюда не входят
const goalAutoKeys=ym=>Object.keys(S.days).filter(k=>k.startsWith(ym)&&S.days[k].auto&&S.days[k].t);
// сброс цели: сумма или часы на месяц обнуляются, предложенные смены месяца убираются (можно отменить)
function goalReset(){
  const ym=monthKey();
  if(!confirm(tr('goalResetQ',{m:monthLabel(cur)})))return;
  snap();
  S.goal=Object.assign({u:'h'},S.goal,{v:0});
  for(const k of goalAutoKeys(ym)){const x=S.days[k];delete x.t;delete x.auto;delete x.s;delete x.e;cleanup(k)}
  done(tr('goalResetDone'));renderMenu();
}
function applyPlan(i){
  const s=goalState(monthKey()),v=s&&s.vars&&s.vars.find(x=>x.i===i),t=tplList()[i],ty=t&&tplType(t);
  if(!v||!ty)return;
  const cnt=Math.min(v.cnt,s.empty.length);if(!cnt)return;
  snap();
  const picks=spreadPick(s.empty,cnt);
  for(let j=0;j<cnt;j++){
    const k=picks[j],x=S.days[k]||{};
    x.t=ty.id;x.auto=1;delete x.busy;
    if(!(t.s===ty.start&&t.e===ty.end)){x.s=t.s;x.e=t.e}
    S.days[k]=x;
  }
  done(tr('goalPlaced',{n:cnt}));renderMenu();
}

// 4. «Всё по плану?» после конца смены
let cfmKey=null;
function pendingConfirm(now=new Date()){
  let best=null;
  for(let i=0;i>-4;i--){
    const k=fmt(new Date(now.getFullYear(),now.getMonth(),now.getDate()+i)),e=S.days[k],t=e&&e.t&&type(e.t);
    if(!e||e.ok||!isWork(t))continue;
    const sp=shiftSpan(k,e,t);if(!sp||sp[1]>now)continue;
    if(!best||sp[1]>best.b)best={k,e,t,a:sp[0],b:sp[1]};
  }
  return best;
}

// «Да» на вопросе «Всё по плану?»
function cfmConfirm(){
  if(!cfmKey)return;
  snap();const x=S.days[cfmKey];
  if(x){x.ok=1;delete x.auto}
  save();render();toast(tr('cfmDone'));
}
let menuPage=null,lastMenuPage=null;
const MENU_NAV=[
  ['acc','user',()=>tr('accTitle'),()=>acct?esc(profName()||acct.email.split('@')[0]):''],
  ['cats','list',()=>tr('categories'),()=>String(S.types.length)],
  ['auto','sparkles',()=>tr('auto'),()=>''],
  ['bal','umbrella',()=>tr('navBal'),()=>'',()=>!isBrig()],
  ['goal','target',()=>tr('goalTitle'),()=>{const s=goalState(monthKey());return s&&!s.nopay?(s.left>0?nf(Math.round(s.left*10)/10)+' '+goalUnit(s.u):'✓'):''},isBrig],
  ['stats','chart',()=>tr('stTitle'),()=>''],
  ['find','search',()=>tr('fdTitle'),()=>''],
  ['friends','users',()=>tr('frTitle'),()=>friends.length?String(friends.length):''],
  ['hol','flag',()=>tr('holTitle'),()=>HOL?(holCountry()?regionName(holCountry()):tr('navOn')):tr('navOff')],
  ['pay','wallet',()=>tr('payTitle'),()=>''],
  ['rem','bell',()=>tr('remTitle'),()=>getRem().on?tr('navOn'):tr('navOff')],
  ['look','drop',()=>tr('lookTitle'),()=>LANG.toUpperCase()],
  ['data','db',()=>tr('data'),()=>'v'+APP_VERSION],
  ['help','help',()=>tr('helpBtn'),()=>'']
];
// тема, акцентный цвет и язык: показываются в «Оформлении» и в меню пользователя
function lookHtml(first){
  const m=document.documentElement.dataset.mode;
  return`<div class="sec"${first?' style="margin-top:0"':''}><h3>${tr('theme')}</h3>
      <div class="seg" id="theme"><button data-m="light" class="${m==='light'?'on':''}">${ico('sun',16)} ${tr('light')}</button><button data-m="auto" class="${m==='auto'?'on':''}">${tr('themeAuto')}</button><button data-m="dark" class="${m==='dark'?'on':''}">${ico('moon',16)} ${tr('dark')}</button><button data-m="oled" class="${m==='oled'?'on':''}">OLED</button></div></div>
    <div class="sec"><h3>${tr('accentTitle')}</h3><div class="accs">${accHtml()}</div></div>
    <div class="sec"><h3>${tr('language')}</h3>
      <button class="lrow" data-langdlg><span class="lcode">${LANG.toUpperCase()}</span><span class="lname"><b>${LANGS.find(l=>l[0]===LANG)[1]}</b></span><span class="muted">${ico('chevR',16)}</span></button></div>`;
}
function menuSection(p){
  if(p==='cats')return`<div class="catlist">${S.types.filter(t=>!brigHides(t)).map(t=>`<button data-edit="${t.id}"><span class="dot" style="background:${t.color}">${esc(sh(t))}</span>
    <span class="nm">${esc(nm(t))}</span><span class="muted">${t.overlay?tr('overlayTag'):(t.start&&t.end?t.start+'–'+t.end+' · ':'')+typeNet(t)+' '+tr('h')}</span><span class="muted">${ico('chevR',16)}</span></button>`).join('')}
    <button class="primary" data-add>${tr('addCat')}</button></div>`;
  if(p==='auto')return`<div class="muted" id="analysis" style="margin-bottom:10px">${analysisText()}</div>
    <div class="row"><span>${tr('autoOn')}</span><input id="months" type="number" min="1" max="12" value="3" style="width:64px"><span>${tr('months')}</span>
      <button class="primary" data-gen>${tr('build')}</button></div>
    <div class="row" style="margin-top:8px"><button data-confirm>${tr('confirmAuto')}</button><button class="ghost" data-clearauto>${tr('clearAuto')}</button></div>
    <div class="muted" style="margin-top:8px">${tr('autoHint')}</div>`;
  if(p==='acc')return accountHtml();
  if(p==='goal')return goalHtml();
  if(p==='stats')return statsHtml();
  if(p==='find')return findHtml();
  if(p==='friends')return friendsHtml();
  if(p==='bal')return`<div class="muted" style="margin-bottom:8px">${tr('balTitle',{y:cur.getFullYear()})}</div>${balancesHtml()}`;
  if(p==='hol')return`<div class="hrow"><div>${tr('holShow')}</div>
      <label class="sw"><input type="checkbox" id="holToggle" ${HOL?'checked':''}><span></span></label></div>
    <div class="sec"><h3>${tr('holCountry')}</h3>${countryRow()}</div>
    <div class="muted" style="margin-top:6px">${HOL&&!holCountry()?tr('holPick')+' ':''}${tr('holHint')}</div>`;
  if(p==='rem')return`${typeof pushHtml==='function'?pushHtml():''}<div class="hrow"><div>${tr('remShifts')}<div class="muted">${tr('remShiftsHint')}</div></div>
      <label class="sw"><input type="checkbox" id="remOn" ${getRem().on?'checked':''}><span></span></label></div>
    <div class="row" style="margin-top:10px"><span>${tr('remTime')}</span><input type="time" id="remTime" value="${getRem().time}"></div>
    ${'Notification' in window?(Notification.permission==='granted'?`<div class="muted" style="margin-top:10px">${ico('check',14)} ${tr('remPermOn')}</div>`
      :Notification.permission==='denied'?`<div class="muted" style="margin-top:10px">${tr('remPermDenied')}</div>`
      :`<button data-notif style="width:100%;margin-top:10px">${ico('bell',16)} ${tr('remPerm')}</button>`):''}
    <button data-ics style="width:100%;margin-top:10px">${ico('calendar',16)} ${tr('remIcs')}</button>
    <div class="muted" style="margin-top:8px">${tr('remIcsHint')}</div>
    <div class="muted" style="margin-top:6px">${tr('remNote')}</div>`;
  if(p==='look')return lookHtml(true);
  if(p==='data'){
    const ym=monthKey(),hasData=Object.keys(S.days).some(k=>k.startsWith(ym));
    return`<div class="row"><button data-exp>${tr('export')}</button>
      <label class="btn">${tr('import')}<input type="file" id="fileImp" accept="application/json,.json,text/plain"></label></div>
      <div class="muted" style="margin-top:8px">${tr(acct?'accDataNote':'localNote')}</div>
      ${deferredInstall?`<button class="primary" data-install style="width:100%;margin-top:12px">${ico('download',16)} ${tr('inInstall')}</button>`:''}
      <div class="row" style="margin-top:12px"><button data-update>↻ ${tr('updateApp')}</button><span class="muted">${tr('version')} ${APP_VERSION}</span></div>
      <div class="sec"><h3>${tr('clearSec')}</h3>
        <button class="danger" data-clearmonth ${hasData?'':'disabled'} style="width:100%">${ico('trash',16)} ${tr('clearMonthBtn',{m:monthLabel(cur)})}</button>
        <div class="muted" style="margin-top:8px">${tr('clearHint')}</div></div>`;
  }
  return'';
}
function renderMenuNow(){
  if(menuPage&&PAID.has(menuPage)&&!paidOn())menuPage=null;   // платный раздел без подписки не открывается
  const page=menuPage&&['acc','cats','auto','bal','goal','stats','find','friends','hol','rem','look','data'].includes(menuPage)&&(menuPage!=='goal'||isBrig())&&(menuPage!=='bal'||!isBrig())?menuPage:null;
  if(!page){
    const free=!paidOn();
    const nav=(attr,ic,label,hint,lock)=>`<button class="navrow" ${attr}><span class="mic">${ico(ic,20)}</span><span class="nm">${label}</span><span class="muted">${lock?`<i class="pro">${ico('lock',12)} PRO</i>`:hint}</span><span class="muted">${ico('chevR',16)}</span></button>`;
    $('menuBody').innerHTML=`
      <div class="dhead"><h2>${tr('menu')}</h2><button class="icon ghost" data-close aria-label="${tr('close')}">${ico('x',18)}</button></div>
      <button data-undo ${hist.length?'':'disabled'} style="width:100%">${ico('undo',16)} ${tr('undoBtn')}</button>
      <div class="sec"><h3>${tr('summary',{m:monthLabel(cur)})}</h3><div class="stats">${monthStats()}</div></div>
      ${free?subBannerHtml():''}
      <div class="sec"><div class="navlist">${MENU_NAV.filter(n=>!n[4]||n[4]()).map(([k,ic,l,h])=>{const lock=free&&PAID.has(k);return nav(k==='pay'?'data-pay':k==='help'?'data-help':`data-mp="${k}"`,ic,l(),lock?'':h(),lock)}).join('')}</div></div>`;
  }else{
    const title=MENU_NAV.find(n=>n[0]===page)[2]();
    $('menuBody').innerHTML=`
      <div class="dhead"><button class="icon ghost" data-mback aria-label="${tr('payBack')}">${ico('chevL',18)}</button><h2>${title}</h2><button class="icon ghost" data-close aria-label="${tr('close')}">${ico('x',18)}</button></div>
      ${menuSection(page)}`;
  }
  if(lastMenuPage!==page){$('menuBody').scrollTop=0;lastMenuPage=page}
}
$('menuBody').addEventListener('input',e=>{
  if(e.target.id==='findQ'){findQ=e.target.value;$('findRes').innerHTML=findResults()}
});
$('menuBody').addEventListener('change',e=>{
  const t=e.target;
  if(t.id==='remOn'){setRem({on:t.checked});try{localStorage.removeItem(RL)}catch{}}
  else if(t.dataset.frshow){frShow=t.checked?t.dataset.frshow:'';saveFr();smooth(()=>{render();renderMenuNow()},$('cal'))}
  else if(t.id==='goalV'){snap();const v=Math.max(0,+t.value||0);S.goal=Object.assign({u:'h'},S.goal,{v});save();render();renderMenu()}
  else if(t.id==='frName'){frMe=t.value.trim();try{localStorage.setItem(FRN,frMe)}catch{}if(typeof livePublish==='function')livePublish()}   // новый ник сразу виден друзьям
  else if(t.id==='remTime'){if(t.value){setRem({time:t.value});try{localStorage.removeItem(RL)}catch{}}}
  else if(t.id==='holToggle'){
    HOL=t.checked;try{localStorage.setItem(HK,HOL?'1':'0')}catch{}
    smooth(()=>{render();renderMenuNow()},$('menuBody'));
  }else if(t.dataset.quota){
    const ty=type(t.dataset.quota);if(!ty)return;
    snap();const v=Math.max(0,Math.floor(+t.value||0));
    if(v)ty.quota=v;else delete ty.quota;
    done(tr('limitSaved'));renderMenu();
  }
});
function clearMonth(){
  const ym=monthKey();
  if(!confirm(tr('confirmClear',{m:monthLabel(cur)})))return;
  snap();
  for(const k of Object.keys(S.days))if(k.startsWith(ym))delete S.days[k];
  done(tr('monthCleared'));renderMenu();
}
$('menuBody').onclick=e=>{
  const b=e.target.closest('button');if(!b)return;const d=b.dataset;
  if(d.m)setTheme(d.m,e);
  else if(d.acc){setAccent(d.acc);renderMenuNow()}
  else if(d.au)accountAct(d.au)
  else if('sub' in d)openSub();
  else if(d.mp){if(PAID.has(d.mp)&&!paidOn()){openSub();return}menuPage=d.mp;renderMenu()}
  else if('mback' in d){if(menuPage==='friends'&&frOpen)frOpen=null;else menuPage=null;renderMenu()}
  else if('goalreset' in d)goalReset();
  else if(d.gu){snap();S.goal=Object.assign({u:'h',v:0},S.goal,{u:d.gu});save();render();renderMenu()}
  else if(d.bwd!==undefined){snap();const w=+d.bwd,a=S.busyWd||[];S.busyWd=a.includes(w)?a.filter(x=>x!==w):a.concat(w);save();render();renderMenu()}
  else if(d.plan!==undefined)applyPlan(+d.plan);
  else if(d.stab){statTab=d.stab;renderMenu()}
  else if(d.smode){statMode=d.smode;renderMenu()}
  else if(d.sy){statY=(statY==null?cur.getFullYear():statY)+(+d.sy);renderMenu()}
  else if(d.ft){findT.has(d.ft)?findT.delete(d.ft):findT.add(d.ft);renderMenuNow()}
  else if(d.fk){
    closeDlg($('menuDlg'));const p=parse(d.fk);cur=new Date(p.getFullYear(),p.getMonth(),1);setView('month');
    setTimeout(()=>openCat(d.fk),320);
  }
  else if('frshare' in d)shareMine();
  else if('frpaste' in d){
    unpackShare($('frPaste').value).then(o=>{const f=addFriend(o);render();renderMenuNow();toast(tr('frAdded',{n:f.n}),false)}).catch(()=>toast(tr('frBad'),false));
  }
  else if(d.fropen){frOpen=d.fropen;renderMenu()}
  else if(d.frf){frFilter=d.frf;renderMenuNow()}
  else if(d.frdel){
    const f=friends.find(x=>x.id===d.frdel);
    if(f&&confirm(tr('frDelQ',{n:f.n}))){friends=friends.filter(x=>x!==f);if(frShow===f.id)frShow='';saveFr();render();renderMenu()}
  }
  else if('langdlg' in d)openLangDlg();
  else if('countrydlg' in d)openCountryDlg();
  else if('undo' in d)undo();
  else if(d.edit)openType(d.edit);
  else if('add' in d)openType(null);
  else if('gen' in d)generate();
  else if('clearmonth' in d)clearMonth();
  else if('confirm' in d){snap();for(const k in S.days)delete S.days[k].auto;done(tr('autoConfirmed'));renderMenu()}
  else if('clearauto' in d){snap();for(const k in S.days)if(S.days[k].auto){delete S.days[k].t;delete S.days[k].auto;delete S.days[k].s;delete S.days[k].e;cleanup(k)}done(tr('autoCleared'));renderMenu()}
  else if('exp' in d)exportData();
  else if('pay' in d){closeDlg($('menuDlg'));openPay()}
  else if('help' in d){closeDlg($('menuDlg'));openHelp(false)}
  else if('ics' in d)exportIcs();
  else if('notif' in d)Notification.requestPermission().then(()=>renderMenu());
  else if('install' in d)installApp();
  else if('update' in d)forceUpdate();
};
// Сбрасывает кэш приложения и загружает свежую версию. Данные (смены) не затрагиваются.
async function forceUpdate(){
  try{
    const regs=await navigator.serviceWorker.getRegistrations();
    await Promise.all(regs.map(r=>r.unregister()));
    await Promise.all((await caches.keys()).map(k=>caches.delete(k)));
  }catch{}
  location.href=location.pathname+'?r='+Date.now();
}
// На телефоне — системное меню «Поделиться» (сохранить в Файлы/отправить), на компьютере — обычная загрузка.
async function saveFile(blob,name){
  const file=new File([blob],name,{type:blob.type});
  if(navigator.canShare&&matchMedia('(pointer:coarse)').matches&&navigator.canShare({files:[file]})){
    try{await navigator.share({files:[file],title:name});return}
    catch(err){if(err.name==='AbortError')return}
  }
  const url=URL.createObjectURL(blob),a=document.createElement('a');
  a.href=url;a.download=name;
  $('menuBody').appendChild(a);a.click();a.remove();
  setTimeout(()=>URL.revokeObjectURL(url),2000);
}
const exportData=()=>saveFile(new Blob([JSON.stringify(S,null,1)],{type:'application/json'}),`shifts-${fmt(new Date())}.json`);
