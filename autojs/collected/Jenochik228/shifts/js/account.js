/* Мои смены: Аккаунт: вход по почте и паролю, синхронизация данных с облаком и PIN-код.
   Облако — Firebase (Authentication + Firestore), запросы идут обычным fetch, без библиотек. Настройка — js/cloud-config.js. */
const SESK='shiftcal.acc',SYNK='shiftcal.sync',PINK='shiftcal.pin';
const cloudOn=()=>typeof CLOUD==='object'&&!!CLOUD.apiKey&&!!CLOUD.projectId;
// acct: кто вошёл {email,uid,rt,it,exp}; syncMeta: ut — метка версии в облаке, с которой совпадало устройство; dirty — есть неотправленные изменения
let acct=null;try{acct=JSON.parse(localStorage.getItem(SESK))}catch{}
if(!acct||!acct.rt||!acct.uid||!cloudOn())acct=null;
let syncMeta={ut:null,dirty:false,at:0};try{Object.assign(syncMeta,JSON.parse(localStorage.getItem(SYNK)||'{}'))}catch{}
const saveAcct=()=>{try{acct?localStorage.setItem(SESK,JSON.stringify(acct)):localStorage.removeItem(SESK)}catch{}};
const saveSync=()=>{try{localStorage.setItem(SYNK,JSON.stringify(syncMeta))}catch{}};

/* ---------- запросы ---------- */
const cloudFail=(code,status,st)=>Object.assign(new Error(code),{code,status,st});
async function cloudApi(url,opt){
  let r;try{r=await fetch(url,opt)}catch{throw cloudFail('NET')}
  let j=null;try{j=await r.json()}catch{}
  if(!r.ok){const e=j&&j.error||{};throw cloudFail(e.message||e.status||'HTTP'+r.status,r.status,e.status)}
  return j||{};
}
const authUrl=m=>`https://identitytoolkit.googleapis.com/v1/accounts:${m}?key=${CLOUD.apiKey}`;
const cloudPost=(url,body)=>cloudApi(url,{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify(body)});
async function acctAuth(mode,email,password){
  const j=await cloudPost(authUrl(mode==='up'?'signUp':'signInWithPassword'),{email,password,returnSecureToken:true});
  return{email:j.email||email,uid:j.localId,rt:j.refreshToken,it:j.idToken,exp:Date.now()+(+j.expiresIn||3600)*1000};
}
// пропуск для запросов живёт час; за минуту до конца берём новый
async function acctToken(){
  if(acct.it&&acct.exp-Date.now()>60000)return acct.it;
  let j;
  try{
    j=await cloudApi(`https://securetoken.googleapis.com/v1/token?key=${CLOUD.apiKey}`,{method:'POST',
      headers:{'Content-Type':'application/x-www-form-urlencoded'},body:'grant_type=refresh_token&refresh_token='+encodeURIComponent(acct.rt)});
  }catch(e){
    if(/TOKEN_EXPIRED|USER_DISABLED|USER_NOT_FOUND|INVALID_REFRESH_TOKEN/.test(e.code)){acctDrop();toast(tr('accExpired'),false)}
    throw e;
  }
  if(!acct)throw cloudFail('OUT');
  acct.it=j.id_token;acct.rt=j.refresh_token||acct.rt;acct.exp=Date.now()+(+j.expires_in||3600)*1000;saveAcct();
  return acct.it;
}
// данные аккаунта лежат одним документом users/{uid}: поле data — те же данные, что и в «Экспорте»
const docUrl=()=>`https://firestore.googleapis.com/v1/projects/${CLOUD.projectId}/databases/(default)/documents/users/${acct.uid}`;
async function cloudGet(tk){
  try{
    const j=await cloudApi(docUrl(),{headers:{Authorization:'Bearer '+tk}});
    return{ut:j.updateTime,data:j.fields&&j.fields.data&&j.fields.data.stringValue||''};
  }catch(e){if(e.status===404&&!/does not exist/i.test(e.code))return null;throw e}   // нет документа — аккаунт новый; нет самой базы — это ошибка настройки
}
// Запись проходит, только если облако не менялось с версии ut (или документа ещё нет, когда ut пустой).
// Иначе возвращает null: значит, там уже чужие изменения, и их сначала надо прочитать.
async function cloudPut(tk,data,ut){
  const q=ut?'currentDocument.updateTime='+encodeURIComponent(ut):'currentDocument.exists=false';
  try{
    const j=await cloudApi(docUrl()+'?'+q,{method:'PATCH',headers:{Authorization:'Bearer '+tk,'Content-Type':'application/json'},
      body:JSON.stringify({fields:{data:{stringValue:data},at:{integerValue:String(Date.now())}}})});
    return j.updateTime||null;
  }catch(e){
    if(ut?(e.st==='FAILED_PRECONDITION'||e.st==='NOT_FOUND'):(e.st==='ALREADY_EXISTS'||e.status===409))return null;
    throw e;
  }
}

/* ---------- синхронизация ---------- */
let cloudState=syncMeta.dirty?'wait':syncMeta.at?'ok':'idle',cloudErr='',cloudBusy=false,cloudAgain=false,cloudRev=0,cloudT;
const setCloud=s=>{cloudState=s;if(acct&&$('menuDlg').open&&menuPage==='acc')renderMenuNow()};
// вызывается из save(): изменения уходят в облако через пару секунд после последней правки
function cloudTouch(){
  if(!acct)return;
  cloudRev++;
  if(!syncMeta.dirty){syncMeta.dirty=true;saveSync()}
  if(cloudState==='ok'||cloudState==='idle')cloudState='wait';
  clearTimeout(cloudT);cloudT=setTimeout(cloudSync,2500);
}
const cloudLocalEmpty=()=>!Object.keys(S.days).length&&!S.pay;
function cloudApply(rem){
  let n;try{n=JSON.parse(rem.data)}catch{return false}
  if(!n||!Array.isArray(n.types)||!n.days||typeof n.days!=='object')return false;
  snap();S=n;normalize();
  try{localStorage.setItem(KEY,JSON.stringify(S))}catch{}
  syncMeta.ut=rem.ut;syncMeta.dirty=false;saveSync();
  smooth(()=>{
    render();acctBadge();
    if($('typeDlg').open)closeDlg($('typeDlg'));
    if($('dayDlg').open)renderDayNow();
    if($('menuDlg').open)renderMenuNow();
    if($('payDlg').open&&S.pay)renderPayNow();
    if($('sumDlg').open)renderSumNow();
  },document.querySelector('.wrap'));
  toast(tr('accPulled'),false);
  return true;
}
// один проход; true — устройство и облако совпали
async function cloudPass(tk){
  const rev=cloudRev,data=JSON.stringify(S);
  const sent=ut=>{syncMeta.ut=ut;if(rev===cloudRev)syncMeta.dirty=false;saveSync();return true};
  if(syncMeta.dirty&&syncMeta.ut){const ut=await cloudPut(tk,data,syncMeta.ut);if(ut)return sent(ut)}   // обычный случай: облако с прошлого раза не менялось
  const rem=await cloudGet(tk);
  if(!acct)return true;
  if(!rem){const ut=await cloudPut(tk,data,null);return ut?sent(ut):false}
  if(rem.data===data)return sent(rem.ut);
  if(rem.ut===syncMeta.ut&&!syncMeta.dirty)return true;
  let take;
  if(syncMeta.ut&&!syncMeta.dirty)take=true;                 // менялось только облако
  else if(!syncMeta.ut&&cloudLocalEmpty())take=true;         // новое устройство без своих данных
  else take=confirm(tr(syncMeta.ut?'accConflictQ':'accFirstQ'));
  if(take){if(!cloudApply(rem))throw cloudFail('BAD_DATA');return true}
  const ut=await cloudPut(tk,data,rem.ut);
  return ut?sent(ut):false;
}
async function cloudSync(){
  if(!acct||pinLocked())return;
  if(cloudBusy){cloudAgain=true;return}
  cloudBusy=true;clearTimeout(cloudT);setCloud('busy');
  try{
    const tk=await acctToken();
    let ok=false;
    for(let i=0;i<3&&!ok&&acct;i++)ok=await cloudPass(tk);
    if(!acct)return;
    if(!ok)throw cloudFail('CONFLICT');
    syncMeta.at=Date.now();saveSync();cloudErr='';setCloud(syncMeta.dirty?'wait':'ok');
  }catch(e){
    if(acct){cloudErr=e.code||'';setCloud(e.code==='NET'?'off':'err')}
  }finally{
    cloudBusy=false;
    if(acct&&(cloudAgain||(syncMeta.dirty&&cloudState==='wait'))){cloudAgain=false;clearTimeout(cloudT);cloudT=setTimeout(cloudSync,1500)}
  }
}
function cloudStatus(){
  if(cloudState==='busy')return tr('accStBusy');
  if(cloudState==='off')return tr('accStOff');
  if(cloudState==='err')return tr(cloudErr==='PERMISSION_DENIED'||/permission/i.test(cloudErr)?'accErrRules':'accStErr');
  if(cloudState==='wait')return tr('accStWait');
  return syncMeta.at?tr('accStOk',{t:new Date(syncMeta.at).toLocaleString(LOC[LANG],{day:'numeric',month:'short',hour:'2-digit',minute:'2-digit'})}):'';
}
window.addEventListener('online',()=>cloudSync());

/* ---------- профиль: имя и аватар ---------- */
// Лежит в S.profile, поэтому сохраняется, синхронизируется и попадает в «Экспорт» вместе со сменами.
// av: k — вид (l буква, i значок, p фото), c — цвет кружка (пусто — акцентный), i — значок, p — фото 160×160 в виде data-адреса
const AV_ICONS=['smile','star','heart','sun','moon','sparkles','brief','cap','home','car','gift','camera','book','target','flag','bell'];
const profName=()=>S.profile&&typeof S.profile.name==='string'?S.profile.name:'';
function profAv(){
  const a=Object.assign({k:'l',c:'',i:'smile',p:''},S.profile&&S.profile.av);
  if(!/^#[0-9a-f]{6}$/i.test(a.c))a.c='';
  if(!/^data:image\/(jpeg|png|webp);base64,[A-Za-z0-9+/=]+$/.test(a.p))a.p='';
  if(!['l','i','p'].includes(a.k))a.k='l';
  return a;
}
function avInner(size){
  const a=profAv();
  if(a.k==='p'&&a.p)return`<img src="${a.p}" alt="">`;
  if(a.k==='i'&&ICONS[a.i])return ico(a.i,Math.round(size*.5));
  return esc((profName()||acct.email)[0].toUpperCase());
}
const profSet=patch=>{S.profile=Object.assign({},S.profile,patch);save()};
// обновляет аватар и имя на месте, без перерисовки меню: иначе нажатие по кнопке сразу после ввода имени пропадало бы
function profRefresh(){
  acctBadge();
  const av=$('pfAv'),nm=$('pfCardName'),em=$('pfCardMail');
  if(av){av.innerHTML=avInner(56);av.style.setProperty('--c',profAv().c||'var(--accent)')}
  if(nm)nm.textContent=profName()||acct.email;
  if(em)em.hidden=!profName();
}
function profAvSet(patch){profSet({av:Object.assign({},S.profile&&S.profile.av,patch)});acctBadge();renderMenuNow()}
// фото обрезается по центру до квадрата 160×160 и сжимается: так оно весит около 10 КБ и спокойно синхронизируется
async function profPhoto(file){
  try{
    const url=URL.createObjectURL(file),img=new Image();
    await new Promise((ok,no)=>{img.onload=ok;img.onerror=no;img.src=url});
    const n=160,c=document.createElement('canvas'),s=Math.min(img.naturalWidth,img.naturalHeight);
    c.width=c.height=n;
    c.getContext('2d').drawImage(img,(img.naturalWidth-s)/2,(img.naturalHeight-s)/2,s,s,0,0,n,n);
    URL.revokeObjectURL(url);
    profAvSet({k:'p',p:c.toDataURL('image/jpeg',.82)});
  }catch{toast(tr('pfBadPhoto'),false)}
}
function profileHtml(){
  const a=profAv(),seg=(k,l)=>`<button data-au="avk:${k}" class="${a.k===k?'on':''}">${tr(l)}</button>`;
  const icons=()=>`<div class="avis">${AV_ICONS.map(i=>`<button class="icon${a.i===i?' on':''}" data-au="avi:${i}" aria-label="${i}">${ico(i,20)}</button>`).join('')}</div>`;
  const colors=()=>`<div class="accs">${['',...SWATCH].map(c=>`<button class="acc${a.c===c?' on':''}" data-au="avc:${c}" style="--c:${c||'var(--accent)'}" aria-label="${tr('pfColor')}">${a.c===c?ico('check',18):''}</button>`).join('')}</div>`;
  const photo=()=>`<div class="row" style="margin-top:12px"><label class="btn">${ico('camera',16)}&nbsp;${tr('pfUpload')}<input type="file" id="pfPhoto" accept="image/*"></label>${a.p?`<button class="danger" data-au="avdel">${tr('pfDelPhoto')}</button>`:''}</div>`;
  return`<div class="sec"><h3>${tr('pfTitle')}</h3>
      <label class="f" style="margin-top:0"><span>${tr('pfName')}</span><input type="text" id="pfName" maxlength="30" autocomplete="nickname" value="${esc(profName())}" placeholder="${esc(tr('pfNamePh'))}"></label></div>
    <div class="sec"><h3>${tr('pfAvatar')}</h3>
      <div class="seg">${seg('l','pfLetter')}${seg('i','pfIcon')}${seg('p','pfPhoto')}</div>
      ${a.k==='i'?icons():''}${a.k==='p'?photo():colors()}
      <div class="muted" style="margin-top:10px">${tr('pfNote')}</div></div>`;
}
$('menuBody').addEventListener('change',e=>{
  const t=e.target;
  if(t.id==='pfName'){profSet({name:t.value.trim().slice(0,30)});profRefresh()}
  else if(t.id==='pfPhoto'){const f=t.files[0];t.value='';if(f)profPhoto(f)}
});

/* ---------- вход и выход ---------- */
let acctMode='in',acctDraft={email:'',pass:''};
// кружок профиля в шапке рядом с шестерёнкой: виден, пока вы в аккаунте, и открывает раздел «Аккаунт»
function acctBadge(){
  const b=$('accBtn');$('accW').hidden=!acct;
  if(!acct)return;
  b.innerHTML=avInner(40);b.style.setProperty('--c',profAv().c||'var(--accent)');
  // под аватаром — тариф: PRO с подпиской, Standard без неё (если сервер подписок подключён)
  const t=$('accTier'),known=typeof premiumOn==='function'&&aiaOn(),pro=known&&premiumOn();
  t.hidden=!known;t.textContent=pro?'PRO':'Standard';t.classList.toggle('pro',pro);
  b.setAttribute('aria-label',tr('accTitle')+': '+(profName()||acct.email)+(known?' · '+t.textContent:''));
}
$('accBtn').onclick=()=>{menuPage='acc';renderMenuNow();openDlg($('menuDlg'))};
acctBadge();
function acctErrText(e){
  const c=e&&e.code||'';
  if(c==='NET')return tr('accENet');
  if(/EMAIL_EXISTS/.test(c))return tr('accEExists');
  if(/INVALID_LOGIN_CREDENTIALS|INVALID_PASSWORD|EMAIL_NOT_FOUND/.test(c))return tr('accEBad');
  if(/WEAK_PASSWORD/.test(c))return tr('accEWeak');
  if(/INVALID_EMAIL|MISSING_EMAIL/.test(c))return tr('accEMail');
  if(/TOO_MANY_ATTEMPTS/.test(c))return tr('accEMany');
  if(/OPERATION_NOT_ALLOWED|CONFIGURATION_NOT_FOUND|ADMIN_ONLY_OPERATION/.test(c))return tr('accEOff');
  return tr('accEAny',{m:c||'?'});
}
const acctRead=()=>{if($('acEmail'))acctDraft={email:$('acEmail').value.trim(),pass:$('acPass').value}};
const acctErr=msg=>{const el=$('acErr');if(el)el.textContent=msg};
async function acctSubmit(){
  acctRead();const{email,pass}=acctDraft,btn=$('acGo');
  if(!email){acctErr(tr('accNeedEmail'));return}
  if(pass.length<6){acctErr(tr('accEWeak'));return}
  if(btn)btn.disabled=true;acctErr('');
  try{
    acct=await acctAuth(acctMode,email,pass);saveAcct();
    syncMeta={ut:null,dirty:false,at:0};saveSync();cloudState='idle';
    acctDraft={email:'',pass:''};acctBadge();
    toast(tr('accWelcome',{e:acct.email}),false);
    if(typeof aiaLoadMe==='function'&&aiaOn())aiaLoadMe();   // подписка этого аккаунта
    if($('menuDlg').open&&menuPage==='acc')renderMenuNow();
    cloudSync();
  }catch(e){acctErr(acctErrText(e));if($('acGo'))$('acGo').disabled=false}
}
async function acctForgot(){
  acctRead();
  if(!acctDraft.email){acctErr(tr('accNeedEmail'));return}
  try{await cloudPost(authUrl('sendOobCode'),{requestType:'PASSWORD_RESET',email:acctDraft.email});acctErr('');toast(tr('accResetSent',{e:acctDraft.email}),false,7000)}
  catch(e){acctErr(acctErrText(e))}
}
// выход: данные на устройстве остаются, PIN снимается вместе с аккаунтом
function acctDrop(){
  acct=null;saveAcct();clearTimeout(cloudT);
  syncMeta={ut:null,dirty:false,at:0};saveSync();cloudState='idle';cloudErr='';
  pinClear();acctBadge();render();   // платные блоки на экранах прячутся вместе с аккаунтом
  if($('menuDlg').open&&menuPage==='acc')renderMenuNow();
}
function accountHtml(){
  if(!cloudOn())return`<div class="muted">${tr('accNoCfg')}</div>`;
  if(!acct){
    const up=acctMode==='up';
    return`<div class="seg"><button data-au="in" class="${up?'':'on'}">${tr('accIn')}</button><button data-au="up" class="${up?'on':''}">${tr('accUp')}</button></div>
      <form class="aform" id="acForm" novalidate>
        <label class="f"><span>${tr('accEmail')}</span><input type="email" id="acEmail" autocomplete="username" inputmode="email" autocapitalize="off" value="${esc(acctDraft.email)}"></label>
        <label class="f"><span>${tr('accPass')}</span><input type="password" id="acPass" autocomplete="${up?'new-password':'current-password'}" value="${esc(acctDraft.pass)}"></label>
        ${up?`<div class="muted">${tr('accPassHint')}</div>`:''}
        <div class="aerr" id="acErr" role="alert"></div>
        <button class="primary" id="acGo" type="submit">${tr(up?'accSignUp':'accSignIn')}</button>
        ${up?'':`<button class="ghost" type="button" data-au="forgot">${tr('accForgot')}</button>`}
      </form>
      <div class="muted" style="margin-top:14px">${tr('accWhy')}</div>
      <div class="muted" style="margin-top:10px">${tr('legalAgree')}</div>${legalHtml()}`;
  }
  return`<div class="acard"><span class="av" id="pfAv" style="--c:${profAv().c||'var(--accent)'}">${avInner(56)}</span>
      <div><b id="pfCardName">${esc(profName()||acct.email)}</b><span class="muted" id="pfCardMail" ${profName()?'':'hidden'}>${esc(acct.email)}</span><span class="muted">${cloudStatus()}</span></div></div>
    ${typeof premiumOn==='function'&&aiaOn()?`<button class="subrow" data-sub style="margin-top:10px"><span class="mic">${ico('sparkles',20)}</span><span class="nm"><b>${tr('subTitle')}</b><small>${premiumOn()?tr(subCache.plan==='trial'?'subTrialActive':'subActive',{d:subUntilText()}):subPriceText()}</small></span><span>${ico('chevR',16)}</span></button>`:''}
    ${profileHtml()}
    ${lookHtml()}
    <div class="sec"><h3>${tr('accSyncTitle')}</h3>
      <button data-au="sync" style="width:100%" ${cloudState==='busy'?'disabled':''}>${ico('cloud',16)} ${tr('accSyncNow')}</button></div>
    <div class="sec"><h3>${tr('pinTitle')}</h3>
      ${pin?`<div class="row"><span class="muted" style="flex:1">${ico('check',14)} ${tr('pinOn')}</span><button data-au="pinchg">${tr('pinChange')}</button><button class="danger" data-au="pinoff">${tr('pinRemove')}</button></div>`
        :`<button data-au="pinset" style="width:100%">${ico('lock',16)} ${tr('pinSet')}</button>`}
      <div class="muted" style="margin-top:8px">${tr('pinHint')}</div></div>
    <div class="sec"><button class="danger" data-au="out" style="width:100%">${tr('accOut')}</button>
      <div class="muted" style="margin-top:8px">${tr('accWhy')}</div></div>
    <div class="sec"><h3>${tr('legalTitle')}</h3>${legalHtml()}</div>
    <div class="sec"><h3>${tr('accDel')}</h3>
      <div class="muted">${tr('accDelHint')}</div>
      ${typeof premiumOn==='function'&&premiumOn()?`<div class="warnline">${ico('alert',16)} ${tr('accDelSub',{d:subUntilText()})}</div>`:''}
      <form id="acDelForm" novalidate style="margin-top:10px"><input type="password" id="acDelPass" autocomplete="current-password" placeholder="${esc(tr('accDelPass'))}" style="width:100%">
        <div class="aerr" id="acDelErr" role="alert"></div>
        <button class="danger" id="acDelGo" type="submit" style="width:100%;margin-top:8px">${ico('trash',16)} ${tr('accDelGo')}</button></form></div>`;
}
function accountAct(a){
  if(a.startsWith('avk:'))profAvSet({k:a.slice(4)});
  else if(a.startsWith('avc:'))profAvSet({c:a.slice(4)});
  else if(a.startsWith('avi:'))profAvSet({k:'i',i:a.slice(4)});
  else if(a==='avdel')profAvSet({k:'l',p:''});
  else if(a==='in'||a==='up'){acctRead();acctMode=a;renderMenuNow()}
  else if(a==='forgot')acctForgot();
  else if(a==='sync')cloudSync();
  else if(a==='out'){if(confirm(tr('accOutQ')))acctDrop()}
  else if(a==='pinset')pinOpen('new');
  else if(a==='pinchg')pinOpen('check',()=>{pinMode='new'});
  else if(a==='pinoff')pinOpen('check',()=>{pinClear();closeDlg($('lockDlg'));toast(tr('pinRemoved'),false);renderMenuNow()});
}
$('menuBody').addEventListener('submit',e=>{if(e.target.id==='acForm'){e.preventDefault();acctSubmit()}else if(e.target.id==='acDelForm'){e.preventDefault();acctDelete()}});
// документы лежат на сайте рядом с приложением
const legalHtml=()=>`<div class="row" style="margin-top:8px"><a class="btn" href="privacy.html" target="_blank" rel="noopener">${tr('legalPrivacy')}</a><a class="btn" href="terms.html" target="_blank" rel="noopener">${tr('legalTerms')}</a></div>`;
// Удаление аккаунта. Пароль нужен заново: так удалить аккаунт не сможет тот, кому просто попал в руки разблокированный телефон.
// Порядок: данные в облаке → данные на сервере (подписка, напоминания, общий график) → сам аккаунт. Смены на устройстве остаются.
async function acctDelete(){
  const pass=$('acDelPass').value,btn=$('acDelGo'),err=m=>{const el=$('acDelErr');if(el)el.textContent=m};
  if(!acct)return;
  if(!pass){$('acDelPass').focus();return}
  if(!confirm(tr('accDelQ',{e:acct.email})))return;
  btn.disabled=true;err('');
  try{
    const a=await acctAuth('in',acct.email,pass);
    if(a.uid!==acct.uid)throw cloudFail('INVALID_LOGIN_CREDENTIALS');
    acct=a;saveAcct();clearTimeout(cloudT);
    try{await cloudApi(docUrl(),{method:'DELETE',headers:{Authorization:'Bearer '+a.it}})}catch(e){if(e.status!==404)throw e}
    if(typeof aiaOn==='function'&&aiaOn())await aiaCall('/account/delete',{});
    await cloudPost(authUrl('delete'),{idToken:a.it});
    try{localStorage.removeItem('shiftcal.sub');localStorage.removeItem('shiftcal.live');localStorage.removeItem('shiftcal.push')}catch{}
    if(typeof subCache!=='undefined')subCache=null;if(typeof liveMine!=='undefined')liveMine=null;if(typeof setPushFlag==='function')setPushFlag(false);
    acctDrop();toast(tr('accDelDone'),false,7000);
  }catch(e){err(acctErrText(e));if($('acDelGo'))$('acDelGo').disabled=false}
}

/* ---------- PIN-код ---------- */
// Хранится не сам код, а его отпечаток. Это защита от посторонних глаз, а не шифрование: данные на устройстве лежат открыто.
let pin=null;try{pin=JSON.parse(localStorage.getItem(PINK))}catch{}
if(!pin||!pin.s||!pin.h||!acct)pin=null;
let locked=!!pin;                       // до ввода кода ничего не открывается и не синхронизируется
let pinMode='unlock',pinBuf='',pinFirst='',pinThen=null,pinMsg='',pinShake=false,pinBusy=false,pinFails=0,pinUntil=0,pinTick;
const pinQueue=[];
function pinLocked(){return locked}
// окна, которые хотели открыться под замком, ждут разблокировки (вызывается из openDlg)
function pinDefer(d){if(!locked||d.id==='lockDlg')return false;if(!pinQueue.includes(d))pinQueue.push(d);return true}
function pinClear(){pin=null;locked=false;try{localStorage.removeItem(PINK)}catch{}}
async function pinHash(code,salt){
  const str=salt+':'+code;
  if(window.crypto&&crypto.subtle){
    try{const b=await crypto.subtle.digest('SHA-256',new TextEncoder().encode(str));return Array.from(new Uint8Array(b),x=>x.toString(16).padStart(2,'0')).join('')}catch{}
  }
  let h=5381;for(let i=0;i<str.length*500;i++)h=(Math.imul(h,33)^str.charCodeAt(i%str.length))>>>0;   // запасной вариант, когда crypto недоступен (страница не по https)
  return'x'+h.toString(16);
}
function pinOpen(mode,then){
  pinMode=mode;pinThen=then||null;pinBuf='';pinFirst='';pinMsg='';
  renderLock();
  if(!$('lockDlg').open)openDlg($('lockDlg'));
}
function pinLock(){if(!pin)return;locked=true;pinOpen('unlock')}
function pinUnlock(){
  locked=false;closeDlg($('lockDlg'));
  setTimeout(()=>pinQueue.splice(0).forEach(d=>{if(!d.open)openDlg(d)}),220);
  cloudSync();
}
const pinDots=()=>{const el=$('lkDots');if(el)[...el.children].forEach((d,i)=>d.classList.toggle('on',i<pinBuf.length));const m=$('lkMsg');if(m&&!pinMsg)m.textContent=''};
function renderLock(){
  clearTimeout(pinTick);
  if(pinMode==='forgot'){
    $('lockBody').innerHTML=`<form class="lk" id="lkForm" novalidate>
      <div class="lk-ic">${ico('lock',28)}</div><h2>${tr('pinForgot')}</h2>
      <div class="muted">${tr('pinForgotHint',{e:esc(acct?acct.email:'')})}</div>
      <input type="password" id="lkPass" autocomplete="current-password" placeholder="${esc(tr('accPass'))}" style="width:100%">
      <div class="lk-msg" id="lkMsg" role="alert">${esc(pinMsg)}</div>
      <button class="primary" id="lkGo" type="submit" style="width:100%">${tr('pinRemove')}</button>
      <button class="ghost" type="button" data-pk="back" style="width:100%">${tr('payBack')}</button></form>`;
    return;
  }
  const wait=Math.ceil((pinUntil-Date.now())/1000);
  if(wait>0)pinTick=setTimeout(()=>{if($('lockDlg').open&&pinMode!=='forgot')renderLock()},1000);
  const title=tr({unlock:'pinEnter',check:'pinCur',new:'pinNew',repeat:'pinRepeat'}[pinMode]);
  const key=n=>`<button type="button" data-pk="${n}">${n}</button>`;
  $('lockBody').innerHTML=`<div class="lk">
    <div class="lk-ic">${ico('lock',28)}</div><h2>${title}</h2>
    <div class="lk-dots${pinShake?' bad':''}" id="lkDots">${[0,1,2,3].map(i=>`<i class="${i<pinBuf.length?'on':''}"></i>`).join('')}</div>
    <div class="lk-msg" id="lkMsg" role="alert">${esc(wait>0?tr('pinWait',{n:wait}):pinMsg)}</div>
    <div class="lk-pad">${[1,2,3,4,5,6,7,8,9].map(key).join('')}
      ${pinMode==='unlock'?`<button type="button" class="lk-s" data-pk="forgot">${tr('pinForgot')}</button>`:`<button type="button" class="lk-s" data-pk="cancel">${tr('cancel')}</button>`}
      ${key(0)}<button type="button" class="lk-s" data-pk="del" aria-label="${esc(tr('pinDel'))}">${ico('back',24)}</button></div></div>`;
  pinShake=false;
}
async function pinKey(k){
  if(pinBusy||pinMode==='forgot')return;
  if(k==='del'){pinBuf=pinBuf.slice(0,-1);pinDots();return}
  if(Date.now()<pinUntil||pinBuf.length>=4)return;
  pinBuf+=k;pinMsg='';pinDots();
  if(pinBuf.length<4)return;
  const code=pinBuf;pinBusy=true;
  await new Promise(r=>setTimeout(r,140));   // четвёртая точка успевает загореться
  try{
    if(pinMode==='new'){pinFirst=code;pinMode='repeat'}
    else if(pinMode==='repeat'){
      if(code===pinFirst){
        const s=Array.from(crypto.getRandomValues(new Uint8Array(8)),x=>x.toString(16).padStart(2,'0')).join('');
        pin={s,h:await pinHash(code,s)};try{localStorage.setItem(PINK,JSON.stringify(pin))}catch{}
        closeDlg($('lockDlg'));toast(tr('pinSaved'),false);if($('menuDlg').open)renderMenuNow();
      }else{pinMode='new';pinMsg=tr('pinMismatch');pinShake=true}
    }else if(pin&&await pinHash(code,pin.s)===pin.h){
      pinFails=0;
      if(pinMode==='unlock')pinUnlock();else if(pinThen){const f=pinThen;pinThen=null;f()}
    }else{
      pinMsg=tr('pinWrong');pinShake=true;
      if(++pinFails>=5){pinFails=0;pinUntil=Date.now()+30000}   // пять промахов подряд — пауза 30 секунд
    }
  }finally{pinBuf='';pinBusy=false}
  renderLock();
}
// забыли PIN: снимается паролем от аккаунта (нужен интернет)
async function pinForgotGo(){
  const pass=$('lkPass').value,btn=$('lkGo');
  if(!pass||!acct)return;
  btn.disabled=true;
  try{
    const a=await acctAuth('in',acct.email,pass);
    if(a.uid!==acct.uid)throw cloudFail('INVALID_LOGIN_CREDENTIALS');
    acct=a;saveAcct();pinClear();pinUnlock();toast(tr('pinRemoved'),false);
  }catch(e){pinMsg=acctErrText(e);renderLock()}
}
$('lockBody').addEventListener('click',e=>{
  const b=e.target.closest('[data-pk]');if(!b)return;const k=b.dataset.pk;
  if(k==='cancel'){if(!locked)closeDlg($('lockDlg'))}
  else if(k==='forgot'){pinMode='forgot';pinMsg='';renderLock()}
  else if(k==='back'){pinMode='unlock';pinMsg='';renderLock()}
  else pinKey(k);
});
$('lockBody').addEventListener('submit',e=>{e.preventDefault();pinForgotGo()});
// слушаем весь документ: после перерисовки клавиш фокус уходит с окна, а цифры с клавиатуры должны работать дальше
document.addEventListener('keydown',e=>{
  if(!$('lockDlg').open||pinMode==='forgot')return;
  if(/^\d$/.test(e.key))pinKey(e.key);
  else if(e.key==='Backspace')pinKey('del');
  else if(e.key==='Escape'&&!locked)closeDlg($('lockDlg'));
});
// приложение свернули больше чем на минуту — при возврате снова спрашиваем код
let hidAt=0;
document.addEventListener('visibilitychange',()=>{
  if(document.hidden){hidAt=Date.now();return}
  if(pin&&!locked&&hidAt&&Date.now()-hidAt>60000)pinLock();else cloudSync();
});
// вызывается из start.js, когда заставка уходит: сначала замок, потом сверка с облаком
function acctStart(){if(pin)pinLock();else cloudSync()}
