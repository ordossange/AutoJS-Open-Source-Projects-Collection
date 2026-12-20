/* Мои смены: напоминания при закрытом приложении (Web Push) и общий график с коллегами. Обе функции — платные и идут через сервер (server/).
   Напоминания: телефон подписывается на уведомления, приложение отправляет на сервер расписание «что и когда напомнить» на месяц вперёд,
   а сервер раз в 5 минут рассылает подошедшие. Общий график: свой график публикуется под постоянным кодом, друзья по ссылке видят его изменения сами. */

/* ---------- напоминания при закрытом приложении ---------- */
const PUSHK='shiftcal.push';   // '1' — на этом устройстве уведомления включены
let pushOn=false;try{pushOn=localStorage.getItem(PUSHK)==='1'}catch{}
// в iPhone-приложении напоминания — родные уведомления телефона: расписание ставится на нём самом, без сервера и интернета
const nativeLN=()=>nativeApp()&&Capacitor.Plugins&&Capacitor.Plugins.LocalNotifications;
const pushSupported=()=>!!nativeLN()||'serviceWorker' in navigator&&'PushManager' in window&&'Notification' in window&&location.protocol==='https:';
const pushIosNeedsInstall=()=>platform()==='ios'&&!isStandalone();
const setPushFlag=v=>{pushOn=v;try{v?localStorage.setItem(PUSHK,'1'):localStorage.removeItem(PUSHK)}catch{}};
// что напомнить на месяц вперёд: те же пункты и то же время, что у напоминаний внутри приложения
function pushItems(){
  const[hh,mm]=getRem().time.split(':').map(Number),now=Date.now(),out=[];
  for(let i=1;i<=31;i++){
    const d=new Date();d.setHours(0,0,0,0);d.setDate(d.getDate()+i);
    const items=reminderItems(fmt(d));if(!items.length)continue;
    const at=new Date(d.getFullYear(),d.getMonth(),d.getDate()-1,hh,mm).getTime();
    if(at>now)out.push({at,title:tr('remNotifTitle'),body:tr('remTomorrow',{list:items.join(' · ')})});
  }
  return out;
}
async function lnSchedule(LN,items){
  const p=await LN.getPending();
  if(p.notifications.length)await LN.cancel({notifications:p.notifications.map(n=>({id:n.id}))});
  if(items.length)await LN.schedule({notifications:items.map((x,i)=>({id:i+1,title:x.title,body:x.body,schedule:{at:new Date(x.at),allowWhileIdle:true}}))});
}
async function pushSync(){
  const LN=nativeLN();
  if(LN){try{await lnSchedule(LN,pushOn&&acct&&aiaOn()&&paidOn()?pushItems():[])}catch{}return}   // подписка кончилась — расписание снимается
  if(!pushOn||!acct||!aiaOn()||!paidOn())return;
  try{await aiaCall('/push/schedule',{items:pushItems()})}
  catch(e){if(e.code==='SUB')setPushFlag(false)}   // подписка закончилась — выключаем и на устройстве
}
async function pushEnable(){
  if(!acct||!paidOn()){openSub();return false}
  if(!pushSupported())return false;
  const LN=nativeLN();
  if(LN)try{
    if((await LN.requestPermissions()).display!=='granted'){toast(tr('pushDenied'),false,6000);return false}
    setPushFlag(true);await pushSync();toast(tr('pushOnDone'),false);return true;
  }catch(e){toast(tr('pushErr',{m:e.message||'?'}),false,7000);return false}
  const perm=await Notification.requestPermission();
  if(perm!=='granted'){toast(tr('pushDenied'),false,6000);return false}
  try{
    const reg=await navigator.serviceWorker.register('sw.js'),ready=await navigator.serviceWorker.ready;void reg;
    const{key}=await aiaCall('/push/key');
    let sub=await ready.pushManager.getSubscription();
    if(!sub)sub=await ready.pushManager.subscribe({userVisibleOnly:true,applicationServerKey:unb64u(key)});
    await aiaCall('/push/sub',sub.toJSON());
    setPushFlag(true);await pushSync();
    toast(tr('pushOnDone'),false);return true;
  }catch(e){toast(tr('pushErr',{m:e.code||e.message||'?'}),false,7000);return false}
}
async function pushDisable(){
  setPushFlag(false);
  if(nativeLN()){await pushSync();toast(tr('pushOffDone'),false);return}
  try{const r=await navigator.serviceWorker.ready,s=await r.pushManager.getSubscription();if(s)await s.unsubscribe()}catch{}
  try{await aiaCall('/push/off',{})}catch{}
  toast(tr('pushOffDone'),false);
}
// блок в «Уведомлениях»: переключатель или объяснение, почему недоступно
function pushHtml(){
  if(!aiaOn())return'';
  const head=`<div class="sec" style="margin-top:0"><h3>${tr('pushTitle')}</h3>`;
  if(!paidOn()||!acct)return head+`<button class="navrow" data-sub><span class="mic">${ico('bell',20)}</span><span class="nm">${tr('pushOnLbl')}</span><span class="muted"><i class="pro">${ico('lock',12)} PRO</i></span></button></div>`;
  if(pushIosNeedsInstall())return head+`<div class="muted">${tr('pushIos')}</div></div>`;
  if(!pushSupported())return head+`<div class="muted">${tr('pushNo')}</div></div>`;
  return head+`<div class="hrow"><div>${tr('pushOnLbl')}<div class="muted">${tr('pushHint')}</div></div>
      <label class="sw"><input type="checkbox" id="pushOn" ${pushOn?'checked':''}><span></span></label></div>
    ${window.Notification&&Notification.permission==='denied'?`<div class="warnline">${tr('pushDenied')}</div>`:''}</div>`;
}

/* ---------- общий график с коллегами ---------- */
const LIVEK='shiftcal.live';   // {code} — свой график опубликован под этим кодом
let liveMine=null;try{liveMine=JSON.parse(localStorage.getItem(LIVEK))}catch{}
const saveLive=()=>{try{liveMine?localStorage.setItem(LIVEK,JSON.stringify(liveMine)):localStorage.removeItem(LIVEK)}catch{}};
const liveLink=code=>location.href.split('#')[0].split('?')[0]+'#f=L'+code;
async function livePublish(){
  if(!liveMine||!acct||!aiaOn()||!paidOn())return;
  try{const j=await aiaCall('/share',{data:buildShare()});if(j.code&&j.code!==liveMine.code){liveMine={code:j.code};saveLive()}}
  catch(e){if(e.code==='SUB'){liveMine=null;saveLive()}}
}
async function liveEnable(){
  if(!acct||!paidOn()){openSub();return}
  try{const j=await aiaCall('/share',{data:buildShare()});liveMine={code:j.code};saveLive()}
  catch(e){toast(tr('frLiveErr',{m:e.code||'?'}),false,6000)}
}
async function liveDisable(){
  liveMine=null;saveLive();
  try{await aiaCall('/share/off',{})}catch{}
}
async function liveShare(){
  if(!liveMine)return;
  const url=liveLink(liveMine.code);
  if(navigator.share&&matchMedia('(pointer:coarse)').matches){
    try{await navigator.share({title:tr('frTitle'),text:tr('frShareTxt',{n:frMe||''}),url});return}
    catch(err){if(err.name==='AbortError')return}
  }
  try{await navigator.clipboard.writeText(url);toast(tr('frCopied'),false)}catch{}
}
// графики друзей, добавленные по онлайн-ссылке, обновляются сами (не чаще раза в 5 минут)
let liveAt=0;
async function liveRefresh(force){
  if(!aiaOn()||!paidOn()||(!force&&Date.now()-liveAt<300e3))return;
  liveAt=Date.now();
  let changed=false;
  for(const f of friends.filter(x=>x.live)){
    try{
      const r=await fetch(CLOUD.aiUrl.replace(/\/+$/,'')+'/share/'+f.live);
      if(r.status===404){if(!f.gone){f.gone=1;changed=true}continue}
      if(!r.ok)continue;
      const o=cleanShare((await r.json()).data);
      if(JSON.stringify([o.n,o.b,o.t,o.d,o.o])!==JSON.stringify([f.n,f.b,f.t,f.d,f.o])||f.gone){Object.assign(f,{b:o.b,t:o.t,d:o.d,o:o.o},o.n&&!f.custom?{n:o.n}:{});delete f.gone;changed=true}
    }catch{}
  }
  if(changed){saveFr();render();if($('menuDlg').open&&menuPage==='friends')renderMenuNow()}
}
// блок «Мой график онлайн» в разделе друзей
function liveHtml(){
  if(!aiaOn()||!acct)return'';
  return`<div class="hrow" style="margin-top:12px"><div>${tr('frLive')}<div class="muted">${tr('frLiveHint')}</div></div>
      <label class="sw"><input type="checkbox" id="frLiveOn" ${liveMine?'checked':''}><span></span></label></div>
    <div class="livebox${liveMine?' open':''}" id="liveBox"><div>${liveMine?liveInner():''}</div></div>`;
}
// кнопка и ссылка под переключателем; блок плавно раскрывается и сворачивается (класс open, см. .livebox в стилях)
const liveInner=(pending)=>`<button class="primary" data-frlive style="width:100%;margin-top:10px" ${pending?'disabled':''}>${ico('share',16)} ${tr('frLiveCopy')}</button>
      <div class="muted" style="margin-top:6px;word-break:break-all;min-height:3.2em">${pending?tr('accStBusy'):esc(liveLink(liveMine.code))}</div>`;   // pending — ссылки ещё нет: тот же размер блока, чтобы он не «подпрыгивал»
// Плавно меняет высоту блока от текущей до высоты содержимого (или до нуля). Общий помощник: им же раскрывается быстрое время смены в шторке дня.
// Высота меряется и анимируется скриптом — так это одинаково плавно на любом телефоне.
function liveResize(box,open,change){
  const from=box.getBoundingClientRect().height;   // высоту «до» меряем раньше, чем меняется содержимое
  if(change)change();
  box.getAnimations().forEach(x=>x.cancel());
  box.classList.toggle('open',open);
  const to=open?box.firstElementChild.getBoundingClientRect().height:0;
  if(reduceMotion()||!box.animate||Math.abs(to-from)<1)return;
  box.animate([{height:from+'px',opacity:from>0||!open?1:0},{height:to+'px',opacity:open?1:0}],{duration:340,easing:'cubic-bezier(.2,.8,.2,1)'});
}
let liveBusy=false;
async function liveToggle(t){
  if(liveBusy){t.checked=!t.checked;return}   // пока идёт запрос, повторные нажатия не принимаем (переключатель не гасим — без мигания)
  liveBusy=true;
  const box=$('liveBox'),inner=box&&box.firstElementChild;
  if(t.checked&&needNick()){t.checked=false;liveBusy=false;return}   // сначала ник
  if(t.checked){
    if(inner)liveResize(box,true,()=>{inner.innerHTML=liveInner(true)})   // раскрываем сразу, пока идёт публикация
    await liveEnable();
    if(!liveMine){t.checked=false;if(box)liveResize(box,false)}
    else if(inner)liveResize(box,true,()=>{inner.innerHTML=liveInner()})  // пришла ссылка: подстраиваем высоту так же плавно
  }else{
    if(box)liveResize(box,false);
    await liveDisable();
    setTimeout(()=>{if(inner&&!liveMine)inner.innerHTML=''},360);   // содержимое убираем, когда блок уже свернулся
  }
  liveBusy=false;
}
// шторка дня: кто из друзей в этот день свободен, а кто на смене
function friendsDayHtml(k){
  if(!friends.length||!paidOn())return'';
  const free=[],busy=[];
  for(const f of friends){
    const x=friendInfo(f)[k],ft=x&&x.t,oh=x?x.ot.reduce((s,o)=>s+o.h,0):0;   // nadčas — тоже занят
    if(ft&&ft.w||oh)busy.push(`${esc(f.n)} <span class="cd" style="background:${ft&&ft.w?ft.c:x.ot[0].t.c}">${ft&&ft.w?esc(ft.s||'•'):'+'+nf(oh)}</span>`);else free.push(esc(f.n));
  }
  return`<div class="frday">${ico('users',16)}<span>${free.length?`<b>${tr('frFreeDay')}:</b> ${free.join(', ')}`:''}${free.length&&busy.length?'<br>':''}${busy.length?`<b>${tr('frBusyDay')}:</b> ${busy.join(', ')}`:''}</span></div>`;
}

/* ---------- общее ---------- */
// вызывается из save(): после правки графика обновляем расписание напоминаний и опубликованный график
let socialT=0;
function socialTouch(){
  if(!acct||(!pushOn&&!liveMine))return;
  clearTimeout(socialT);socialT=setTimeout(()=>{pushSync();livePublish()},4000);
}
$('menuBody').addEventListener('change',async e=>{
  const t=e.target;
  if(t.id==='pushOn'){t.disabled=true;if(t.checked){if(!await pushEnable())t.checked=false}else await pushDisable();t.disabled=false}
  else if(t.id==='frLiveOn')liveToggle(t);
  else if(t.id==='remTime'||t.id==='remOn')socialTouch();   // время или включение напоминаний поменялись
});
$('menuBody').addEventListener('click',e=>{if(e.target.closest('[data-frlive]'))liveShare()});
// после запуска: свежие графики друзей, расписание на месяц вперёд и свой график (окно в 3 месяца сдвигается со временем)
if(acct)setTimeout(()=>{liveRefresh(true);pushSync();livePublish()},6000);
document.addEventListener('visibilitychange',()=>{if(!document.hidden)liveRefresh()});

/* ---------- календарь друга на месяц ---------- */
// Всё, что человек отметил: смена и её время, отпуск, Paragraf, больничный, nadčas. Нажатие на день — подробности.
let frCalId=null,frCalM=null,frCalSel=null;
// что у друга в каждый день: {t: категория, s,e: своё время, ot: [{t, h}]}
function friendInfo(f){
  const b=parse(f.b),M={},key=o=>fmt(new Date(b.getFullYear(),b.getMonth(),b.getDate()+o));
  for(const[o,i,s,e]of f.d){const t=f.t[i];if(t)M[key(o)]={...(M[key(o)]||{ot:[]}),t,s,e}}
  for(const[o,i,h]of f.o||[]){const t=f.t[i];if(t){const k=key(o);(M[k]=M[k]||{ot:[]}).ot.push({t,h})}}
  return M;
}
function openFrCal(id){
  const f=friends.find(x=>x.id===id);if(!f)return;
  frCalId=id;const n=new Date();frCalM=new Date(n.getFullYear(),n.getMonth(),1);frCalSel=fmt(n);
  renderFrCal();openDlg($('frCalDlg'));
  if(f.live&&typeof liveRefresh==='function')liveRefresh(true).then(()=>{if($('frCalDlg').open)renderFrCal()});   // свежая версия онлайн-графика
}
function frDayLines(x){
  if(!x)return`<div class="muted">${tr('frCalNone')}</div>`;
  const L=[];
  if(x.t){const tm=x.s&&x.e?[x.s,x.e]:x.t.a&&x.t.b?[x.t.a,x.t.b]:null;L.push(`<div class="fcl"><i style="background:${x.t.c}"></i><b>${esc(x.t.n||x.t.s)}</b>${tm?`<span>${tm[0]}–${tm[1]}</span>`:''}</div>`)}
  for(const o of x.ot)L.push(`<div class="fcl"><i style="background:${o.t.c}"></i><b>${esc(o.t.n||o.t.s)}</b><span>+${nf(o.h)} ${tr('h')}</span></div>`);
  return L.join('')||`<div class="muted">${tr('frCalNone')}</div>`;
}
function renderFrCal(){
  const f=friends.find(x=>x.id===frCalId);if(!f){closeDlg($('frCalDlg'));return}
  const info=friendInfo(f),y=frCalM.getFullYear(),m=frCalM.getMonth(),first=new Date(y,m,1),lead=(first.getDay()+6)%7,dim=new Date(y,m+1,0).getDate(),tk=fmt(new Date());
  let g=Array.from({length:7},(_,i)=>`<i class="wk">${new Date(2024,0,1+i).toLocaleDateString(LOC[LANG],{weekday:'short'})}</i>`).join('');
  for(let i=0;i<lead;i++)g+='<i></i>';
  const used=new Map();
  for(let d=1;d<=dim;d++){
    const k=fmt(new Date(y,m,d)),x=info[k],t=x&&x.t,oh=x?x.ot.reduce((a,o)=>a+o.h,0):0;
    if(t)used.set(t.n+t.c,t);if(x)x.ot.forEach(o=>used.set(o.t.n+o.t.c,o.t));
    const cls=t?(t.w?'w':'o'):'';
    g+=`<button type="button" class="fcc ${cls}${k===tk?' t':''}${k===frCalSel?' sel':''}" data-fcd="${k}"${t?` style="--c:${t.c}"`:''}><span>${d}</span>${oh?`<u class="ob" style="background:${x.ot[0].t.c}">+${nf(oh)}</u>`:''}</button>`;
  }
  const sel=frCalSel&&frCalSel.startsWith(fmt(first).slice(0,7))?frCalSel:null;
  $('frCalBody').innerHTML=`<div class="grab"></div>
    <div class="dhead"><span class="av" style="width:36px;height:36px;font-size:15px">${esc(([...f.n][0]||'?').toUpperCase())}</span><h2>${esc(f.n)}</h2><button class="icon ghost" data-close aria-label="${tr('close')}">${ico('x',18)}</button></div>
    <div class="paymon"><button class="icon" data-fcm="-1" aria-label="${tr('prev')}">${ico('chevL',18)}</button><span>${monthLabel(first)}</span><button class="icon" data-fcm="1" aria-label="${tr('next')}">${ico('chevR',18)}</button></div>
    <div class="fcg">${g}</div>
    <div class="fclg">${[...used.values()].map(t=>`<span><i class="${t.w||t.ov?'':'off'}" style="--c:${t.c};${t.w||t.ov?'background:'+t.c:''}"></i>${esc(t.n||t.s)}</span>`).join('')}</div>
    <div class="fcday"><h3>${sel?frDate(sel):tr('frCalPick')}</h3>${sel?frDayLines(info[sel]):''}</div>
    ${f.live?`<div class="muted" style="margin-top:10px">${f.gone?tr('frGone'):tr('frLiveTag')}</div>`:''}`;
}
$('frCalBody').addEventListener('click',e=>{
  const b=e.target.closest('button');if(!b)return;
  if(b.dataset.fcm){frCalM=new Date(frCalM.getFullYear(),frCalM.getMonth()+ +b.dataset.fcm,1);renderFrCal()}
  else if(b.dataset.fcd){frCalSel=b.dataset.fcd;renderFrCal()}
});
$('menuBody').addEventListener('click',e=>{const b=e.target.closest('[data-frcal]');if(b)openFrCal(b.dataset.frcal)});

// переименовать график друга у себя: своё название сохраняется и при обновлении онлайн-графика
$('menuBody').addEventListener('click',e=>{
  const b=e.target.closest('[data-frren]');if(!b)return;
  const f=friends.find(x=>x.id===b.dataset.frren);if(!f)return;
  const n=prompt(tr('frRename'),f.n);if(n===null)return;
  const v=n.trim().slice(0,24);if(!v)return;
  f.n=v;f.custom=1;saveFr();render();renderMenuNow();
});
