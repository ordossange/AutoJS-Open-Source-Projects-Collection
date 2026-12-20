/* Мои смены: Разбор расчётных листов нейросетью через свой сервер (папка server/, адрес — CLOUD.aiUrl в js/cloud-config.js).
   Первая настройка: 3 листа за 3 разных месяца. Дальше — поднастройка по одному чёткому фото нового листа.
   Ответ сервера идёт в тот же разбор, что и вставленный вручную (aiAnalyze в js/pay.js): пользователь видит найденное и сам нажимает «Применить». */
const aiaOn=()=>cloudOn()&&!!CLOUD.aiUrl;
// me: статус подписки с сервера {active,until,setupLeft,tuneLeft,jobLeft,done}; files: выбранные фото, уже сжатые;
// job: идёт настройка под новую работу (от 1 до 3 листов, прежние правила расчёта заменяются)
let aiaMe=null,aiaMeFor='',aiaMeBusy=false,aiaKind='',aiaJob=false,aiaJobAsk=false,aiaFiles=[],aiaBusy=false,aiaErr='';
const AIA_NEED={setup:3,tune:1};
// длинная сторона картинки: больше max — сжимаем; меньше — увеличиваем (не более чем вдвое), чтобы мелкий шрифт читался увереннее;
// меньше min — не принимаем. Порог низкий, потому что лист из банка или PDF — это небольшой, но совершенно чёткий снимок экрана.
const AIA_SIZE={setup:{max:2000,min:500},tune:{max:1568,min:500}};
async function aiaCall(path,body){
  const tk=await acctToken();
  let r;
  try{r=await fetch(CLOUD.aiUrl.replace(/\/+$/,'')+path,{method:body?'POST':'GET',headers:Object.assign({Authorization:'Bearer '+tk},body?{'Content-Type':'application/json'}:{}),body:body?JSON.stringify(body):undefined})}
  catch{throw cloudFail('NET')}
  let j=null;try{j=await r.json()}catch{}
  if(!r.ok)throw Object.assign(cloudFail(j&&j.error||'HTTP'+r.status,r.status),{info:j||{}});
  return j||{};
}
const aiaRerender=()=>{if($('payDlg').open)renderPayNow()};
/* ---------- платные функции ---------- */
// Срок подписки запоминается на устройстве, чтобы заработок на экранах был виден сразу и без интернета; сверяется с сервером при запуске.
const SUBK='shiftcal.sub';
let subCache=null;try{subCache=JSON.parse(localStorage.getItem(SUBK))}catch{}
const premiumOn=()=>!!(acct&&subCache&&subCache.uid===acct.uid&&subCache.until>Date.now());
// показывать ли заработок на экранах «Сегодня», «Неделя», «Месяц», «Год»: подписка активна и зарплата настроена
const earnOn=()=>premiumOn()&&payOn();
const eur=n=>'≈ '+Math.round(n).toLocaleString(LOC[LANG])+' €';
const aiaTake=j=>{
  if(!j||!('active' in j)||!acct)return;
  aiaMe={active:j.active,until:j.until,plan:j.plan,setupLeft:j.setupLeft,tuneLeft:j.tuneLeft,jobLeft:j.jobLeft||0,explainLeft:j.explainLeft||0,done:j.done};aiaMeFor=acct.uid;
  const was=premiumOn();
  subCache={uid:acct.uid,until:j.active?j.until:0,plan:j.plan||null,trialUsed:!!j.trialUsed};try{localStorage.setItem(SUBK,JSON.stringify(subCache))}catch{}
  if(was!==premiumOn())render();
  acctBadge();   // PRO / Standard под аватаром
};
// заработок на экране «Сегодня»: за сегодняшний день, с начала месяца и за весь месяц по графику
function renderEarn(){
  const box=$('earnBox');if(!box)return;
  if(!earnOn()){box.hidden=true;return}
  const now=new Date(),k=fmt(now),ym=k.slice(0,7),D=payDays(ym,S.pay);
  let soFar=0;for(const d in D.net)if(d<=k)soFar+=D.net[d];
  box.hidden=false;
  box.innerHTML=`<span><b>${eur(D.net[k]||0)}</b>${tr('earnToday')}</span><span><b>${eur(soFar)}</b>${tr('earnSoFar')}</span><span><b>${eur(D.C.net)}</b>${tr('earnMonth')}</span>`;
}
if(acct&&aiaOn())setTimeout(()=>{if(acct&&!aiaMe)aiaLoadMe()},5000);   // после заставки сверяем подписку с сервером
async function aiaLoadMe(){
  if(aiaMeBusy||!acct)return;
  aiaMeBusy=true;
  try{aiaTake(await aiaCall('/me'));aiaErr=''}
  catch(e){aiaMe={fail:true};aiaMeFor=acct?acct.uid:'';aiaErr=aiaErrText(e)}
  finally{aiaMeBusy=false;aiaRerender()}
}
function aiaErrText(e){
  const c=e&&e.code||'';
  if(c==='NET')return tr('aiAutoENet');
  if(c==='SMALL')return tr('aiAutoSmall');
  if(c==='PHOTO')return tr('pfBadPhoto');
  if(c==='SUB')return tr('aiAutoOff');
  if(c==='LIMIT')return tr('aiAutoELimit');
  if(c==='MONTHS')return tr('aiAutoMonths',{m:(e.info&&e.info.months||[]).join(', ')||'?'});
  if(c==='REFUSED')return tr('aiAutoRefused');
  if(c==='BUSY')return tr('accEMany');
  return tr('aiAutoEAny',{m:c||'?'});
}
// фото → JPEG нужного размера в base64 и маленькая картинка для предпросмотра
async function aiaPrep(file,kind){
  const url=URL.createObjectURL(file),img=new Image();
  try{await new Promise((ok,no)=>{img.onload=ok;img.onerror=no;img.src=url})}
  catch{URL.revokeObjectURL(url);throw cloudFail('PHOTO')}
  const w=img.naturalWidth,h=img.naturalHeight,lim=AIA_SIZE[kind];
  const draw=(side,up=1)=>{const k=Math.min(up,side/Math.max(w,h)),c=document.createElement('canvas');c.width=Math.round(w*k);c.height=Math.round(h*k);c.getContext('2d').drawImage(img,0,0,c.width,c.height);return c};
  try{
    if(Math.max(w,h)<lim.min)throw cloudFail('SMALL');
    return{type:'image/jpeg',data:draw(lim.max,2).toDataURL('image/jpeg',.9).split(',')[1],thumb:draw(160).toDataURL('image/jpeg',.7)};
  }finally{URL.revokeObjectURL(url)}
}
async function aiaPick(i,file){
  aiaErr='';
  try{aiaFiles[i]=await aiaPrep(file,aiaKind)}
  catch(e){aiaFiles[i]=null;aiaErr=aiaErrText(e)}
  aiaRerender();
}
async function aiaGo(){
  const kind=aiaKind,job=aiaJob&&kind==='setup',imgs=aiaFiles.slice(0,AIA_NEED[kind]).filter(Boolean);
  if(aiaBusy||(job?!imgs.length:imgs.length<AIA_NEED[kind]))return;
  aiaBusy=true;aiaErr='';aiText='';aiProp=null;aiErr='';aiaRerender();
  try{
    const j=await aiaCall('/analyze',Object.assign({kind,images:imgs.map(f=>({type:f.type,data:f.data}))},job?{newJob:true}:{}));
    aiaTake(j);aiaFiles=[];aiaKind='';aiaJob=false;   // после удачной настройки дальше по умолчанию предлагается поднастройка
    aiText=j.text||'';aiAnalyze(aiText);
    if(job&&aiProp)aiProp.fresh=true;                // новая работа: «Применить» начнёт правила расчёта с чистого листа
  }catch(e){
    aiaTake(e.info);aiaErr=aiaErrText(e);
    if(e.code==='MONTHS')aiaFiles=[];
  }finally{aiaBusy=false;payOpenSet.add('ai');aiaRerender()}
}
function aiAutoAct(a){
  if(a==='go')aiaGo();
  // «Я сменил работу»: сначала предупреждение прямо в окне, настройка заново — только после «Да»
  else if(a==='job'){aiaJobAsk=true;aiaRerender()}
  else if(a==='jobno'){aiaJobAsk=false;aiaRerender()}
  else if(a==='jobyes'){aiaJobAsk=false;aiaKind='setup';aiaJob=true;aiaFiles=[];aiaErr='';aiaRerender()}
  else if(a==='tune'){aiaKind='tune';aiaJob=false;aiaFiles=[];aiaErr='';aiaRerender()}
  else if(a==='retry'){aiaMe=null;aiaErr='';aiaRerender()}
  else if(a==='acc'){closeDlg($('payDlg'));menuPage='acc';renderMenuNow();setTimeout(()=>openDlg($('menuDlg')),200)}
}
$('payBody').addEventListener('change',e=>{
  const t=e.target;
  if(!t.dataset||t.dataset.aiaf===undefined)return;
  const f=t.files&&t.files[0];t.value='';
  if(f)aiaPick(+t.dataset.aiaf,f);
});
// предупреждение перед сменой работы: что понадобится и что заменится
function aiaJobWarn(){
  const[q,...rest]=tr('aiAutoJobQ').split(/\n\s*\n/);   // первая строка вопроса — заголовок, остальное — пояснение
  return`<div class="jobwarn" role="alert">${ico('alert',20)}<div><b>${esc(q)}</b><p>${esc(rest.join(' '))}</p>
    <div class="row"><button class="primary" data-aia="jobyes">${tr('aiAutoJobYes')}</button><button class="ghost" data-aia="jobno">${tr('cancel')}</button></div></div></div>`;
}
function aiAutoHtml(){
  if(!aiaOn())return'';
  const head=`<div class="aia"><h3>${ico('sparkles',16)} ${tr('aiAutoTitle')}</h3>`;
  if(!acct)return head+`<div class="muted">${tr('aiAutoLogin')}</div><button data-aia="acc" style="width:100%;margin-top:10px">${ico('user',16)} ${tr('accSignIn')}</button></div>`;
  if(aiaMeFor!==acct.uid){aiaMe=null;aiaKind='';aiaFiles=[]}
  if(!aiaMe){aiaLoadMe();return head+`<div class="muted">${tr('accStBusy')}</div></div>`}
  if(aiaMe.fail)return head+`<div class="warnline">${esc(aiaErr)}</div><button data-aia="retry" style="width:100%;margin-top:10px">${tr('aiAutoRetry')}</button></div>`;
  if(!aiaMe.active)return head+`<div class="muted">${tr('aiAutoOff')}</div><button class="ghost" data-aia="retry" style="width:100%;margin-top:6px">${tr('aiAutoRetry')}</button></div>`;
  // пока первой настройки не было, доступна только она; потом по умолчанию предлагаем поднастройку
  // обычная настройка делается один раз; после неё настройка по трём ячейкам открывается только кнопкой «Я сменил работу»
  if(!aiaMe.done){aiaKind='setup';aiaJob=false}else if(aiaKind!=='setup'||!aiaJob){aiaKind='tune';aiaJob=false}
  const kind=aiaKind,job=aiaJob,need=AIA_NEED[kind],left=job?aiaMe.jobLeft:kind==='setup'?aiaMe.setupLeft:aiaMe.tuneLeft;
  const until=new Date(aiaMe.until).toLocaleDateString(LOC[LANG],{day:'numeric',month:'long',year:'numeric'});
  const slot=i=>{const f=aiaFiles[i];return`<label class="aia-slot${f?' has':''}"><input type="file" accept="image/*" data-aiaf="${i}" ${aiaBusy?'disabled':''}>${f?`<img src="${f.thumb}" alt="">`:ico('camera',22)}<span>${need>1?tr('aiAutoSlot',{n:i+1}):tr('aiAutoPick')}</span></label>`};
  const picked=aiaFiles.slice(0,need).filter(Boolean).length,ready=job?picked>0:picked===need;
  let h=head+`<div class="muted">${tr(job?'aiAutoJobHint':kind==='setup'?'aiAutoSetupHint':'aiAutoTuneHint')}</div>
    <div class="aia-slots">${Array.from({length:need},(_,i)=>slot(i)).join('')}</div>
    <div class="warnline">${ico('lock',16)} ${tr('aiAutoConsent')}</div>`;
  if(aiaBusy)h+=`<div class="okline">${ico('clock',16)} ${tr('aiAutoBusy')}</div>`;
  if(aiaErr)h+=`<div class="warnline">${ico('alert',16)} ${esc(aiaErr)}</div>`;
  h+=left>0?`<button class="primary" data-aia="go" style="width:100%;margin-top:10px" ${ready&&!aiaBusy?'':'disabled'}>${ico('sparkles',16)} ${tr('aiAutoGo')}</button>`
    :`<div class="warnline">${tr('aiAutoELimit')}</div>`;
  h+=`<div class="muted" style="margin-top:8px">${tr('aiAutoUntil',{d:until})}${aiaMe.done?' · '+tr('aiAutoTunesLeft',{t:aiaMe.tuneLeft}):''}</div>`;
  if(!aiaBusy){
    if(job)h+=`<button class="ghost" data-aia="tune" style="width:100%;margin-top:6px">${tr('cancel')}</button>`;
    else if(aiaMe.done&&aiaMe.jobLeft>0)h+=aiaJobAsk?aiaJobWarn():`<button class="ghost" data-aia="job" style="width:100%;margin-top:6px">${ico('brief',16)} ${tr('aiAutoJob')}</button>`;
  }
  return h+'</div>';
}

/* ---------- бесплатный и платный доступ ---------- */
// Бесплатно: календарь и смены, категории, оформление, язык, праздники, напоминания, поиск, копия данных.
// По подписке: разделы из PAID и всё, что зависит от расчёта зарплаты. Чтобы перенести раздел, достаточно поправить этот список.
const PAID=new Set(['pay','stats','auto','friends','goal']);
// пока сервер подписок не подключён (нет CLOUD.aiUrl), ограничений нет: проверять подписку негде
function paidOn(){return!aiaOn()||premiumOn()}
const SUB_FEATURES=['subF1','subF2','subF3','subF4','subF5'];
const subUntilText=()=>new Date(subCache.until).toLocaleDateString(LOC[LANG],{day:'numeric',month:'long',year:'numeric'});
// цены: пробный месяц — один раз на аккаунт (сервер помнит trialUsed), дальше — 3 месяца
const PRICE={get trial(){return money(1.99)},get quarter(){return money(4.99)}};
const money=n=>new Intl.NumberFormat(LOC[LANG],{style:'currency',currency:'EUR'}).format(n);   // 1,99 € или €1.99 — как принято в языке
const trialLeft=()=>!(acct&&subCache&&subCache.uid===acct.uid&&subCache.trialUsed);
// в iPhone-приложении цен и кнопки оплаты нет: Apple разрешает продавать там только через свою оплату (её пока нет)
const iosApp=()=>nativeApp()&&platform()==='ios';
const subPriceText=()=>iosApp()?'':trialLeft()?tr('subPrice'):PRICE.quarter+' '+tr('subPerQ');
const subBannerHtml=()=>`<button class="subrow" data-sub><span class="mic">${ico('sparkles',20)}</span><span class="nm"><b>${tr('subOpen')}</b><small>${subPriceText()}</small></span><span>${ico('chevR',16)}</span></button>`;
function renderSubNow(){
  const on=premiumOn();
  $('subBody').innerHTML=`<div class="dhead"><h2>${ico('sparkles',20)} ${tr('subTitle')}</h2><button class="icon ghost" data-close aria-label="${tr('close')}">${ico('x',18)}</button></div>
    <div class="muted">${tr('subLead')}</div>
    <ul class="sublist">${SUB_FEATURES.map(k=>`<li>${ico('check',16)}<span>${tr(k)}</span></li>`).join('')}</ul>
    <div class="muted">${tr('subFree')}</div>
    ${on?`<div class="okline">${ico('check',16)} ${tr(subCache.plan==='trial'?'subTrialActive':'subActive',{d:subUntilText()})}</div>`
      :iosApp()?`<div class="muted subterms">${tr('subSoon')}</div>`
      :trialLeft()?`<div class="subprice">${PRICE.trial}<small>${tr('subPerTrial')}</small></div><button class="primary" data-subgo style="width:100%">${tr('subGoTrial')}</button><div class="muted subterms">${tr('subTerms')}</div>`
      :`<div class="subprice">${PRICE.quarter}<small>${tr('subPerQ')}</small></div><button class="primary" data-subgo style="width:100%">${tr('subGo')}</button><div class="muted subterms">${tr('subTermsQ')}</div>`}`;
}
function openSub(){renderSubNow();if(!$('subDlg').open)openDlg($('subDlg'))}
// оплаты пока нет: кнопка только сообщает об этом (без входа — сначала ведёт в аккаунт, подписка привязывается к нему)
$('subBody').addEventListener('click',e=>{
  if(!e.target.closest('[data-subgo]'))return;
  if(!acct){closeDlg($('subDlg'));toast(tr('subNeedAcc'),false,6000);menuPage='acc';renderMenuNow();setTimeout(()=>{if(!$('menuDlg').open)openDlg($('menuDlg'))},220)}
  else toast(tr('subSoon'),false,6000);
});

/* ---------- «Почему не совпало?»: фото листа за месяц + расчёт приложения → объяснение нейросети ---------- */
let chkAns='',chkBusy=false,chkErr='';
function chkReset(){chkAns='';chkErr=''}
const chkRefresh=()=>{const el=$('payCheckRes');if(el)el.innerHTML=chkResHtml()};
function chkAiHtml(){
  if(!aiaOn()||!acct||!aiaMe||!aiaMe.active)return'';
  if(chkBusy)return`<div class="okline">${ico('clock',16)} ${tr('chkBusy')}</div>`;
  let h='';
  if(chkAns)h+=`<div class="chkans"><b>${ico('sparkles',16)} ${tr('chkTitle')}</b><p>${esc(chkAns).replace(/\n+/g,'<br>')}</p></div>`;
  if(chkErr)h+=`<div class="warnline">${ico('alert',16)} ${esc(chkErr)}</div>`;
  if(!chkAns)h+=aiaMe.explainLeft>0
    ?`<label class="btn chkask">${ico('camera',16)}&nbsp;${tr('chkAsk')}<input type="file" accept="image/*" data-chkf></label><div class="muted" style="margin-top:6px">${tr('chkAskHint',{n:aiaMe.explainLeft})}</div>`
    :`<div class="muted" style="margin-top:6px">${tr('chkNoLeft')}</div>`;
  return h;
}
// что приложение насчитало за месяц — нейросеть сверит с этим строки листа
function chkCalc(ym){
  const P=S.pay,C=payCalc(ym,P),r=n=>Math.round((+n||0)*100)/100;
  return{month:ym,actualNet:chkActual,payType:P.payType,rate:P.rate,base:P.base,hours:r(C.hours),shifts:C.shifts,
    nightHours:r(C.night),saturdayHours:r(C.sat),sundayHours:r(C.sun),holidayHours:r(C.hol),premiums:C.prem,
    overtimeHours:r(C.ot),overtimePay:C.otPay,vacationDays:C.vacDays,vacationPay:C.vacPay,paragrafHours:r(C.pgH),paragrafPay:C.pgPay,
    sickDays:C.pnDays,sickPay:C.pnPay,bonuses:C.bonuses.map(b=>({name:b.n,amount:b.a})),oneOffBonus:C.extra,gross:C.gross,
    contributions:C.contribs.map(([n,p,a])=>({name:n,rate:p,amount:a})),tax:C.tax,net:C.net};
}
async function chkAsk(file){
  if(chkBusy)return;
  chkBusy=true;chkErr='';chkAns='';chkRefresh();
  try{
    const img=await aiaPrep(file,'tune');
    const j=await aiaCall('/analyze',{kind:'explain',images:[{type:img.type,data:img.data}],calc:chkCalc(monthKey()),lang:LANG});
    aiaTake(j);chkAns=String(j.text||'').trim();
  }catch(e){aiaTake(e.info);chkErr=aiaErrText(e)}
  finally{chkBusy=false;chkRefresh()}
}
$('payBody').addEventListener('change',e=>{
  const t=e.target;if(!t.dataset||t.dataset.chkf===undefined)return;
  const f=t.files&&t.files[0];t.value='';if(f)chkAsk(f);
});
