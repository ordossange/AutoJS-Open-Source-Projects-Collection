/* Мои смены: Выбор языка и страны, знакомство с приложением, первый экран. Файлы подключаются подряд в index.html, общие переменные и функции у них общие. */
/* ---------- окно выбора языка ---------- */
// Выбор отмечается галочкой, интерфейс плавно переключается, окно закрывается само.
const renderLang=()=>$('langDlg').open?smooth(renderLangNow,$('langBody')):renderLangNow();
function renderLangNow(){
  $('langBody').innerHTML=`<div class="dhead"><h2>${tr('language')}</h2><button class="icon ghost" data-close aria-label="${tr('close')}">${ico('x',18)}</button></div>
    <div class="langlist">${LANGS.map(([c,n,en])=>`<button class="lrow${c===LANG?' on':''}" data-lang="${c}"><span class="lcode">${c.toUpperCase()}</span>
      <span class="lname"><b>${n}</b><small>${en}</small></span><span class="lck">${ico('check',18)}</span></button>`).join('')}</div>`;
}
function openLangDlg(){renderLangNow();openDlg($('langDlg'))}
$('langBody').addEventListener('click',e=>{
  const b=e.target.closest('[data-lang]');if(!b)return;
  setLang(b.dataset.lang);
  setTimeout(()=>closeDlg($('langDlg')),340);
});

/* ---------- окно выбора страны для праздников ---------- */
// Выглядит так же, как выбор языка: круглый значок, название, галочка у выбранного.
const CLANG={SK:'sk',UA:'uk',CZ:'cs',PL:'pl',HU:'hu',DE:'de'};
const regionNative=c=>{try{return new Intl.DisplayNames([CLANG[c]],{type:'region'}).of(c)}catch{return c}};
const holAutoName=()=>tr('holAuto')+(COUNTRY[LANG]?` (${regionName(COUNTRY[LANG])})`:'');
function holChoice(){   // что выбрано сейчас: [значок, название]
  if(HC==='none')return[ico('ban',18),tr('holOff')];
  if(HC==='auto')return[ico('globe',18),holAutoName()];
  return[HC,regionName(HC)];
}
const countryRow=()=>{const[b,n]=holChoice();
  return`<button class="lrow" data-countrydlg><span class="lcode">${b}</span><span class="lname"><b>${esc(n)}</b></span><span class="muted">${ico('chevR',16)}</span></button>`};
function renderCountryNow(){
  const rows=[['auto',ico('globe',18),holAutoName(),''],['none',ico('ban',18),tr('holOff'),''],...HCOUNTRIES.map(c=>[c,c,regionName(c),regionNative(c)])];
  $('countryBody').innerHTML=`<div class="dhead"><h2>${tr('holCountry')}</h2><button class="icon ghost" data-close aria-label="${tr('close')}">${ico('x',18)}</button></div>
    <div class="langlist">${rows.map(([v,b,n,s])=>`<button class="lrow${v===HC?' on':''}" data-hc="${v}"><span class="lcode">${b}</span>
      <span class="lname"><b>${esc(n)}</b>${s&&s!==n?`<small>${esc(s)}</small>`:''}</span><span class="lck">${ico('check',18)}</span></button>`).join('')}</div>`;
}
function openCountryDlg(){renderCountryNow();openDlg($('countryDlg'))}
$('countryBody').addEventListener('click',e=>{
  const b=e.target.closest('[data-hc]');if(!b)return;
  HC=b.dataset.hc;try{localStorage.setItem(HCK,HC)}catch{}
  smooth(()=>{render();renderCountryNow();if($('menuDlg').open)renderMenuNow()},document.querySelector('.wrap'));
  setTimeout(()=>closeDlg($('countryDlg')),340);
});

/* ---------- знакомство с приложением ---------- */
// Первый запуск: приветствие и выбор «бригадник / обычный работник» (закрыть нельзя), затем обучение под выбранную роль
// без кнопки «Пропустить». Шаги сменяются плавно: старый уезжает, новый заезжает с нужной стороны.
const HELP_KEY='shiftcal.help';
let helpStep=0,helpBusy=false;
const isStandalone=()=>matchMedia('(display-mode:standalone)').matches||navigator.standalone===true||nativeApp();
const platform=()=>{
  const ua=navigator.userAgent||'';
  if(/iPhone|iPad|iPod/.test(ua)||(/Macintosh/.test(ua)&&navigator.maxTouchPoints>1))return'ios';
  return /Android/.test(ua)?'and':'pc';
};
// шаги обучения зависят от роли
// блок про зарплату: подробно, по группам настроек
const salSteps=brig=>[
  {t:'sl1t',b:'sl1b',art:'sl1'},
  {t:'ai1t',b:'ai1b',art:'ai1'},{t:'ai2t',b:'ai2b',art:'ai2'},{t:'ai3t',b:'ai3b',art:'ai3'},
  {t:'ai4t',b:'ai4b',art:'ai4'},{t:'ai5t',b:'ai5b',art:'ai5'},
  {t:'mant',b:brig?'manb':'manrb',art:'man'},
  {t:'sl8t',b:'sl8b',x:brig?'sl8g':null,art:'sl8'}
];
// Короткая инструкция: как отмечать смены, экраны, настройка под себя, (для бригадника — его особенности), аккаунт, подписка.
// Подробные шаги про зарплату (salSteps) в первый запуск не входят: зарплата открывается по подписке и объясняется там же.
const helpFlowRole=()=>[
  {t:'nh1t',b:'nh1b',art:'cats'},{t:'nh2t',b:'nh2b',art:'views'},{t:'nh3t',b:'nh3b',art:'look'},
  ...(isBrig()?[{t:'nhbt',b:'nhbb',art:'tpl'}]:[]),
  {t:'nh4t',b:'nh4b',art:'acct'},{t:'nh5t',b:'nh5b',art:'sl1'}
];
// «Установить» — системная кнопка Chrome на Android: ловим предложение браузера и показываем свою кнопку
let deferredInstall=null;
window.addEventListener('beforeinstallprompt',e=>{e.preventDefault();deferredInstall=e;if($('helpDlg')&&$('helpDlg').open&&helpFlow()[helpStep]&&helpFlow()[helpStep].html)renderHelpNow()});
window.addEventListener('appinstalled',()=>{deferredInstall=null;if($('menuDlg')&&$('menuDlg').open)renderMenuNow()});
async function installApp(){
  if(!deferredInstall)return;
  deferredInstall.prompt();
  try{await deferredInstall.userChoice}catch{}
  deferredInstall=null;
  if($('helpDlg').open)renderHelpNow();
  if($('menuDlg').open)renderMenuNow();
}
// инструкция «Добавить на экран» для обоих телефонов; карточка своего телефона идёт первой и выделена
function instHtml(){
  const pf=platform(),ios=`<div class="inst${pf==='ios'?' me':''}">${tr('inIos')}</div>`,and=`<div class="inst${pf==='and'?' me':''}">${tr('inAnd')}</div>`;
  return`<p class="hbody" style="margin-bottom:12px">${tr('in1b')}</p><div class="instgrid">${pf==='and'?and+ios:ios+and}</div>${deferredInstall?`<button class="primary" data-install style="margin-top:12px;width:100%">${ico('download',16)} ${tr('inInstall')}</button>`:''}`;
}
const helpFlow=()=>[...(isStandalone()?[]:[{t:'in1t',html:true,art:'in1'}]),...helpFlowRole()];
// картинка к шагу собрана из тех же элементов, что и приложение
function helpArt(art){
  const C={d:'#e08a00',n:'#4f46e5',o:'#10b981'},T=L().types;
  const disc=(k,cls)=>`<span class="disc ${cls}" style="--c:${C[k]};--ink:#fff">${esc(T[k][1])}</span>`;
  const solid=['d','d','n','n','o','o','o','o'].map(k=>disc(k,k==='o'?'off':'on')).join('');
  const plan=['d','d','n','n'].map(k=>disc(k,'on auto')).join('');
  if(art==='in1')return`<span class="tplchip">${ico('share',16)} → ${ico('plus',16)}</span><span class="tplchip">${ico('dotsv',16)} → ${ico('download',16)}</span>`;
  if(art==='views')return['clock','list','calendar','chart'].map(i=>`<span class="tplchip">${ico(i,20)}</span>`).join('');
  if(art==='look')return['list','sun','moon','drop','globe'].map(i=>`<span class="tplchip">${ico(i,20)}</span>`).join('');
  if(art==='acct')return['user','cloud','lock'].map(i=>`<span class="tplchip">${ico(i,20)}</span>`).join('');
  if(art==='cycle')return solid+'<span class="arr">→</span>'+plan;
  if(art==='cats')return['d','n','o'].map(k=>`<span class="cat" style="--c:${C[k]}"><b>${esc(T[k][1])}</b>${esc(T[k][0])}</span>`).join('');
  if(art==='auto')return`<span class="btnlike">${tr('build')}</span><span class="arr">→</span>`+plan;
  if(art==='more')return`<span class="pill"><i style="background:#ec4899"></i>${esc(T.v[0])} <span>${tr('left')}</span><b>17</b><span>/ 20</span></span>
    <span class="pill"><i style="background:var(--accent)"></i>${tr('payTitle')} <span>≈</span><b>577 €</b></span>`;
  if(art==='tpl')return['6–16','8–14','14–22'].map(x=>`<span class="tplchip"><b>${x}</b></span>`).join('')+'<span class="arr">→</span>'+disc('d','on');
  if(art==='goal')return`<span class="gart"><span class="bbar stack"><i style="width:58%;background:var(--accent)"></i><i style="width:20%;background:var(--accent-soft)"></i></span><b>58 / 84 ${tr('h')}</b></span>`;
  if(art==='busy')return`<span class="disc busy">3</span><span class="disc busy">4</span>`+disc('d','on auto')+disc('n','on auto')+`<span class="disc busy">7</span>`;
  if(art==='cfm')return`<span class="cfmart"><b>${tr('cfmAsk')}</b><span class="btnlike">${tr('cfmYes')}</span></span>`;
  const chip=x=>`<span class="tplchip">${x}</span>`;
  if(art==='sl1')return`<span class="hrs"><small>${tr('payNet')}</small> <b>≈ 577 €</b></span><span class="pill"><i style="background:var(--accent)"></i>${tr('payTitle')} <span>≈</span><b>577 €</b></span>`;
  if(art==='ai1')return chip(ico('camera',20))+chip(ico('camera',20))+chip(ico('camera',20))+chip(ico('lock',20));
  if(art==='ai2')return`<span class="btnlike">${ico('copy',16)} ${tr('aiCopy')}</span>`;
  if(art==='ai3')return chip('ChatGPT')+chip('Claude')+chip('Gemini');
  if(art==='ai4')return chip('{ … }')+'<span class="arr">→</span>'+`<span class="btnlike">${tr('aiCheck')}</span>`;
  if(art==='ai5')return chip(ico('check',16)+' <b>576,88 €</b>')+`<span class="btnlike">${tr('aiApply')}</span>`;
  if(art==='man')return chip(tr('payGrpBasic'))+chip(tr('payGrpPrem'))+chip(tr('payGrpTax'))+chip(tr('payBonuses'));
  if(art==='sl8')return`<span class="fcast" style="width:100%"><span>${tr('pfEarned')}<b>≈ 147 €</b></span><span>${tr('pfRest')}<b>+ 375 €</b></span></span>`;
  if(art==='lim')return`<span class="hrs"><b>84,5</b> ${tr('h')}</span><span class="pill"><i style="background:var(--accent)"></i>${tr('payTitle')} <span>≈</span><b>577 €</b></span>`;
  return'<img src="icon-192.png" alt="">';
}
function helpStage(i){
  const f=helpFlow(),s=f[i],last=i===f.length-1;
  if(s.html)return`<div class="hart">${helpArt(s.art)}</div><h2 class="htitle">${tr(s.t)}</h2><div>${instHtml()}</div>`;
  const body=s.b==='inst'?tr('hlp5b'):tr(s.b)+(s.x?' '+tr(s.x):'');
  return`<div class="hart">${helpArt(s.art)}</div><h2 class="htitle">${tr(s.t)}</h2><p class="hbody">${body}</p>`;
}
// «Пропустить» нет: инструкцию нужно прочитать до конца
const helpFoot=i=>`${i?`<button data-hback>${tr('helpBack')}</button>`:'<span></span>'}<button class="primary" data-hnext>${tr(i===helpFlow().length-1?'helpStart':'helpNext')}</button>`;
// элементы картинки появляются по очереди
function helpPop(){$('hstage').querySelectorAll('.hart>*').forEach((el,k)=>el.style.setProperty('--i',k))}
const renderHelp=()=>$('helpDlg').open?smooth(renderHelpNow,$('helpBody')):renderHelpNow();
function renderHelpNow(){
  const i=helpStep,n=helpFlow().length;
  $('helpBody').innerHTML=`
    <div class="hlang"><button data-hlangdlg>${ico('globe',16)} ${LANGS.find(l=>l[0]===LANG)[1]} ▾</button></div>
    <div id="hstage">${helpStage(i)}</div>
    <div class="hdots">${Array.from({length:n},(_,k)=>`<i class="${k===i?'on':''}"></i>`).join('')}</div>
    <div class="foot" id="hfoot">${helpFoot(i)}</div>`;
  helpPop();
}
function openHelp(first){
  helpStep=0;helpBusy=false;renderHelpNow();
  const d=$('helpDlg');
  if(first)d.setAttribute('data-lock','1');else d.removeAttribute('data-lock');   // первый раз закрыть нельзя
  openDlg(d);
  const hb=$('helpBody');hb.tabIndex=-1;hb.style.outline='none';hb.focus({preventScroll:true});
}
const animate=(el,kf,o)=>el&&el.animate?el.animate(kf,o).finished.catch(()=>{}):Promise.resolve();
async function helpGo(n){
  const len=helpFlow().length;
  if(helpBusy||n===helpStep||n<0||n>=len)return;
  helpBusy=true;
  const dir=n>helpStep?1:-1,stage=$('hstage'),mo=!reduceMotion();
  if(mo)await animate(stage,[{opacity:1,transform:'none'},{opacity:0,transform:`translateX(${-dir*30}px)`}],{duration:170,easing:'ease-in'});
  helpStep=n;
  stage.innerHTML=helpStage(n);helpPop();
  document.querySelectorAll('#helpBody .hdots i').forEach((d,k)=>d.classList.toggle('on',k===n));
  $('hfoot').innerHTML=helpFoot(n);
  if(mo)await animate(stage,[{opacity:0,transform:`translateX(${dir*30}px)`},{opacity:1,transform:'none'}],{duration:340,easing:'cubic-bezier(.2,.9,.3,1)'});
  helpBusy=false;
}
$('helpBody').addEventListener('click',e=>{
  const b=e.target.closest('button');if(!b)return;const d=b.dataset;
  if('hlangdlg' in d)openLangDlg();
  else if('install' in d)installApp();
  else if('hback' in d)helpGo(helpStep-1);
  else if('hnext' in d){if(helpStep>=helpFlow().length-1)closeDlg($('helpDlg'));else helpGo(helpStep+1)}
});
// листание пальцем
let hx=null;
$('helpBody').addEventListener('touchstart',e=>{hx=e.touches[0].clientX},{passive:true});
$('helpBody').addEventListener('touchend',e=>{
  if(hx===null)return;
  const dx=e.changedTouches[0].clientX-hx;hx=null;
  if(Math.abs(dx)>60)helpGo(helpStep+(dx<0?1:-1));
},{passive:true});
// после инструкции — настройка зарплаты (сразу со ставки, роль уже выбрана)
function openPayFirst(){
  if(ROLE==='student'||ROLE==='regular'){payDraft={mode:ROLE,type:'hourly'};openPay('rate')}
  else openPay('mode');
}
$('helpDlg').addEventListener('close',()=>{
  $('helpDlg').removeAttribute('data-lock');
  try{localStorage.setItem(HELP_KEY,'1')}catch{}
  if(!S.pay&&paidOn())setTimeout(()=>{if(!document.querySelector('dialog[open]'))openPayFirst()},250);   // настройка зарплаты — только с подпиской
});

/* ---------- первый экран: кто вы ---------- */
function renderRoleNow(){
  $('roleBody').innerHTML=`
    <div class="hlang"><button data-hlangdlg>${ico('globe',16)} ${LANGS.find(l=>l[0]===LANG)[1]} ▾</button></div>
    <div id="rstage" style="text-align:center"><div class="hart hello"><span class="glow"></span><img src="icon-192.png" alt=""><i class="fl f1"></i><i class="fl f2"></i><i class="fl f3"></i></div>
      <h2 class="htitle big">${tr('hlp0t')}</h2><p class="hbody">${tr('hlp0b')}</p></div>
    <h3 class="roleask">${tr('roleAsk')}</h3>
    <button class="payopt" data-role="student"><b>${ico('cap',20)} ${tr('roleBrig')}</b><small>${tr('roleBrigHint')}</small></button>
    <button class="payopt" data-role="regular"><b>${ico('brief',20)} ${tr('roleReg')}</b><small>${tr('roleRegHint')}</small></button>`;
  $('rstage').querySelectorAll('.hart>*').forEach((el,k)=>el.style.setProperty('--i',k));
}
function openRole(){
  renderRoleNow();
  $('roleDlg').classList.add('welcome');
  openDlg($('roleDlg'));
  const rb=$('roleBody');rb.tabIndex=-1;rb.style.outline='none';rb.focus({preventScroll:true});
}
$('roleBody').addEventListener('click',e=>{
  const b=e.target.closest('button');if(!b)return;const d=b.dataset;
  if('hlangdlg' in d)openLangDlg();
  else if(d.role){
    setRole(d.role);render();
    closeDlg($('roleDlg'));
    setTimeout(()=>openHelp(true),260);
  }
});

$('prev').innerHTML=ico('chevL',20);$('next').innerHTML=ico('chevR',20);
{const ti=['clock','list','calendar','chart'];document.querySelectorAll('#tabs .ti').forEach((el,i)=>{el.innerHTML=ico(ti[i],20)});$('cmdIco').innerHTML=ico('sparkles',18);$('cmdGo').innerHTML=ico('arrowUp',18);cmdSync()}document.querySelector('#menuBtn .gear').innerHTML=ico('gear',22);
paintTheme(document.documentElement.dataset.mode);
applyStatic();
render();
checkReminders();setInterval(checkReminders,60000);
// первый запуск: сначала инструкция (только если смен ещё нет), потом выбор режима зарплаты
let showHelp=false;
try{if(localStorage.getItem(HELP_KEY)!=='1'){if(!Object.keys(S.days).length)showHelp=true;else localStorage.setItem(HELP_KEY,'1')}}catch{}
// заставка → плавное появление календаря; касание пропускает заставку
{
  const sp=$('splash');
  const quick=reduceMotion();
  let done=false;const timers=[];
  const reveal=()=>{if(done)return;done=true;timers.forEach(clearTimeout);acctStart();sp.classList.add('out');setTimeout(()=>sp.remove(),550)};
  const leave=()=>{if(done)return;sp.classList.add('rev');timers.push(setTimeout(reveal,300))};
  // Анимация заставки стоит на паузе, пока приложение разворачивается и один раз отрисовывается под ней: иначе тяжёлая работа
  // страницы приходилась бы на момент, когда календарик выезжает, и анимация подвисала. Потом она запускается с самого начала.
  // Календарь просыпается, смотрит по сторонам и подмигивает (~3 с), потом всё плавно уходит.
  if(quick)setTimeout(reveal,50);
  else{
    let started=false;
    const go=()=>{if(started)return;started=true;sp.classList.add('go');timers.push(setTimeout(leave,3000))};
    requestAnimationFrame(()=>requestAnimationFrame(()=>setTimeout(go,100)));
    timers.push(setTimeout(go,1500));            // запасной запуск, если кадры не приходят
    sp.addEventListener('click',()=>{started=true;timers.forEach(clearTimeout);leave()});
  }
}
const launchAt=reduceMotion()?700:4100;   // окна первого запуска открываются, когда заставка уже ушла
if(showHelp)setTimeout(openRole,launchAt);
else if(!S.pay&&paidOn())setTimeout(()=>{if(!document.querySelector('dialog[open]'))openPay('mode')},launchAt);
document.addEventListener('visibilitychange',()=>{if(!document.hidden)checkReminders()});
// в установленном приложении долгое нажатие не открывает меню браузера («Открыть в новой вкладке», «Скачать картинку»)
document.addEventListener('contextmenu',e=>{if(isStandalone()&&!e.target.closest('input,textarea,[contenteditable]'))e.preventDefault()});
if(/[?&]a=today\b/.test(location.search)){
  try{history.replaceState(null,'',location.pathname)}catch{}
  setTimeout(()=>{if(!document.querySelector('dialog[open]'))openCat(fmt(new Date()))},reduceMotion()?300:2800);
}
if(location.hash.startsWith('#f=')){
  const code=location.hash;
  try{history.replaceState(null,'',location.pathname+location.search)}catch{}
  setTimeout(()=>unpackShare(code).then(o=>{
    if(!confirm(tr('frAddQ',{n:o.n||tr('frNoName')})))return;
    addFriend(o);render();menuPage='friends';frOpen=null;renderMenuNow();openDlg($('menuDlg'));
  }).catch(()=>toast(tr('frBad'),false)),2200);
}
if('serviceWorker' in navigator&&location.protocol.startsWith('http')){
  const had=!!navigator.serviceWorker.controller;let reloaded=false;
  // регистрируем уже после заставки, чтобы не мешать её анимации
  setTimeout(()=>navigator.serviceWorker.register('sw.js').then(r=>r.update()).catch(()=>{}),reduceMotion()?0:3700);
  // новая версия взяла управление — перезагружаемся один раз, чтобы сразу её показать
  navigator.serviceWorker.addEventListener('controllerchange',()=>{if(had&&!reloaded){reloaded=true;location.reload()}});
}
