/* Мои смены: Окно дня, шторка выбора категории, меню. Файлы подключаются подряд в index.html, общие переменные и функции у них общие. */
/* ---------- окно дня ---------- */
let dayKey=null,noteSnap=false;
function openDay(k){dayKey=k;noteSnap=false;renderDay();if(!$('dayDlg').open)openDlg($('dayDlg'))}
function timeInfo(a,b,t){
  const l=lunchOf(t||{});
  return`${netOf(span(a,b),t||{})} ${tr('h')}${l?' · '+tr('lunchShort',{m:l}):''}${toMin(b)<=toMin(a)?' · '+tr('nextDay'):''}`;
}
/* ---------- шторка выбора категории ---------- */
// Нажатие на день открывает шторку: выбрал категорию — готово. «Подробнее» открывает время, nadčas и заметку.
function openCat(k){dayKey=k;noteSnap=false;qtId=null;renderCatNow();openDlg($('catSheet'))}
/* ---------- быстрое время смены прямо в шторке ---------- */
// «⋮» у рабочей категории: поля «с — до» (и шаблоны для бригадника) — и смена встаёт на этот день со своим временем,
// без перехода в «Подробнее». Особенно удобно бригадникам, у которых время каждый раз другое.
let qtId=null;
function qtHtml(e){
  const t=qtId&&type(qtId);if(!t)return'';
  const tm=e.t===t.id?times(e,t):(t.start&&t.end?[t.start,t.end]:['','']),tpls=isBrig()?tplList():[];
  return`<div class="qt" id="qtBox" style="--c:${t.color}">
    <div class="qth"><b>${esc(sh(t))}</b><span>${tr('qtTitle',{c:esc(nm(t))})}</span></div>
    ${tpls.length?`<div class="qtpl">${tpls.map((x,i)=>`<button type="button" class="chip" data-qtpl="${i}">${tplLabel(x)}</button>`).join('')}</div>`:''}
    <div class="row qtrow"><input type="time" id="qtS" value="${tm&&tm[0]||''}"><span>–</span><input type="time" id="qtE" value="${tm&&tm[1]||''}"><span class="muted" id="qtH">${tm&&tm[0]&&tm[1]?timeInfo(tm[0],tm[1],t):''}</span></div>
    <div class="warnline" id="qtW"${tm&&isLong(tm[0],tm[1])?'':' hidden'}>${tr('maxShift')}</div>
    <div class="row" style="margin-top:10px"><button class="primary" data-qtsave>${ico('check',16)} ${tr('qtSet')}</button><button class="ghost" data-qtno>${tr('cancel')}</button></div></div>`;
}
// часы пересчитываются на лету, пока меняете время
function qtSync(){
  const t=qtId&&type(qtId),a=$('qtS')&&$('qtS').value,b=$('qtE')&&$('qtE').value;if(!t)return;
  $('qtH').textContent=a&&b?timeInfo(a,b,t):'';$('qtW').hidden=!(a&&b&&isLong(a,b));
}
// открыть, закрыть или переключить панель — плавно, без перерисовки всей шторки (высоту ведёт liveResize из js/social.js)
function qtToggle(id){
  const wrap=$('qtWrap');if(!wrap)return;
  const inner=wrap.firstElementChild,prev=qtId;
  qtId=prev===id?null:id;
  document.querySelectorAll('#catBody .catw').forEach(w=>{const d=w.querySelector('[data-qt]');w.classList.toggle('qtopen',!!qtId&&!!d&&d.dataset.qt===qtId)});
  if(qtId){liveResize(wrap,true,()=>{inner.innerHTML=qtHtml(S.days[dayKey]||{})});setTimeout(qtFocus,60)}
  else{liveResize(wrap,false);setTimeout(()=>{if(!qtId)inner.innerHTML=''},360)}   // содержимое убираем, когда панель уже свернулась
}
function qtFocus(){const box=$('qtBox');if(!box)return;box.scrollIntoView({block:'nearest',behavior:reduceMotion()?'auto':'smooth'})}
function qtSave(){
  const t=qtId&&type(qtId),a=$('qtS').value,b=$('qtE').value;if(!t)return;
  if(!a||!b){(a?$('qtE'):$('qtS')).focus();return}
  snap();
  const x=S.days[dayKey]||{};
  x.t=t.id;delete x.auto;delete x.busy;delete x.ok;
  if(a===t.start&&b===t.end){delete x.s;delete x.e}else{x.s=a;x.e=b}   // обычное время категории не храним отдельно
  if(isBrig()&&dayKey<fmt(new Date()))x.ok=1;
  S.days[dayKey]=x;qtId=null;
  done(tr('shiftChanged'));closeDlg($('catSheet'));if($('dayDlg').open)renderDay();
  warnLong(a,b);
}
$('catBody').addEventListener('input',e=>{if(e.target.id==='qtS'||e.target.id==='qtE')qtSync()});
// эмодзи дня: маленький значок в углу дня (как у nadčas)
const EMOJIS=['🎂','🎉','🏖️','✈️','🏥','🦷','🚗','🎓','⭐','❤️','🛒','🏋️','🎮','📌','💰','🏠'];
const firstEmoji=v=>{v=String(v||'').trim();if(!v)return'';try{return[...new Intl.Segmenter(undefined,{granularity:'grapheme'}).segment(v)][0].segment}catch{return Array.from(v)[0]||''}};
// компактная кнопка вместо ряда эмодзи: сами эмодзи спрятаны в отдельной шторке
const emoBtn=e=>`<button class="lrow emopick" data-emopen><span class="lcode">${e.emo?esc(e.emo):ico('smile',22)}</span><span class="lname"><b>${tr('emoTitle')}</b><small>${e.emo?tr('emoChange'):tr('emoNone')}</small></span><span class="muted">${ico('chevR',16)}</span></button>`;
const EK='shiftcal.emos';
let myEmos=[];try{myEmos=JSON.parse(localStorage.getItem(EK)||'[]').filter(x=>typeof x==='string'&&x).slice(0,40)}catch{}
const saveEmos=()=>{try{localStorage.setItem(EK,JSON.stringify(myEmos))}catch{}};
const isEmoji=v=>/\p{Extended_Pictographic}|\p{Regional_Indicator}/u.test(v);
function setEmoji(v){
  snap();const x=S.days[dayKey]||{};
  if(v&&x.emo!==v)x.emo=v;else delete x.emo;
  S.days[dayKey]=x;cleanup(dayKey);save();render();
}
function renderEmoNow(){
  const e=S.days[dayKey]||{};
  const grid=list=>list.map(m=>`<button data-emo="${esc(m)}" class="${e.emo===m?'on':''}" aria-label="${esc(m)}">${esc(m)}</button>`).join('');
  $('emoBody').innerHTML=`<div class="grab"></div>
    <div class="dhead"><h2>${tr('emoTitle')}</h2><button class="icon ghost" data-close aria-label="${tr('close')}">${ico('x',18)}</button></div>
    <div class="emos wrap2">${grid(EMOJIS)}</div>
    ${myEmos.length?`<div class="sec"><h3>${tr('emoMy')}</h3><div class="emos wrap2">${myEmos.map(m=>`<span class="emx"><button data-emo="${esc(m)}" class="${e.emo===m?'on':''}" aria-label="${esc(m)}">${esc(m)}</button><button class="x" data-emodel="${esc(m)}" aria-label="${tr('remove')}">${ico('x',18)}</button></span>`).join('')}</div></div>`:''}
    <div class="sec"><h3>${tr('emoCustom')}</h3>
      <div class="row" style="flex-wrap:nowrap"><input type="text" id="emoIn" maxlength="12" placeholder="${esc(tr('emoPh'))}" style="flex:1;min-width:0" autocomplete="off"><button class="primary" data-emoadd>${tr('emoAdd')}</button></div></div>
    ${e.emo?`<div class="foot"><button class="danger" data-emoclear>${tr('emoRemove')}</button></div>`:''}`;
}
function openEmo(){renderEmoNow();openDlg($('emoSheet'))}
function afterEmo(){closeDlg($('emoSheet'));renderCatNow();if($('dayDlg').open)renderDay()}
function addCustomEmoji(){
  const v=firstEmoji($('emoIn').value);
  if(!v||!isEmoji(v)){toast(tr('emoBad'),false);return}
  if(!EMOJIS.includes(v)&&!myEmos.includes(v)){myEmos.unshift(v);myEmos=myEmos.slice(0,40);saveEmos()}
  const x=S.days[dayKey]||{};if(x.emo!==v)setEmoji(v);
  afterEmo();
}
$('emoBody').addEventListener('click',e=>{
  const b=e.target.closest('button');if(!b)return;const d=b.dataset;
  if(d.emodel){myEmos=myEmos.filter(m=>m!==d.emodel);saveEmos();renderEmoNow()}
  else if(d.emo){setEmoji(d.emo);afterEmo()}
  else if('emoclear' in d){const x=S.days[dayKey]||{};if(x.emo)setEmoji(x.emo);afterEmo()}
  else if('emoadd' in d)addCustomEmoji();
});
$('emoBody').addEventListener('keydown',e=>{if(e.key==='Enter'&&e.target.id==='emoIn'){e.preventDefault();addCustomEmoji()}});
function renderCatNow(){
  const e=S.days[dayKey]||{},main=S.types.filter(t=>!t.overlay&&!brigHides(t));
  const title=parse(dayKey).toLocaleDateString(LOC[LANG],{weekday:'long',day:'numeric',month:'long'});
  const extra=!!e.note||!!(e.ov&&Object.keys(e.ov).length);   // эмодзи видно в самой строке
  // что стоит на этом дне сейчас: от и до, часы
  const ct=e.t&&type(e.t),curShift=ct&&!ct.overlay?{t:ct,tm:times(e,ct),h:dayHours(e,ct)}:null;
  const otl=Object.keys(e.ov||{}).map(id=>{const t2=type(id),sp=t2&&otSpan(dayKey,e,id);return sp?{t:t2,a:sp[0],b:sp[1],h:+e.ov[id]}:null}).filter(Boolean);
  $('catBody').innerHTML=`<div class="grab"></div>
    <div class="dhead"><h2>${title}</h2><button class="icon ghost" data-close aria-label="${tr('close')}">${ico('x',18)}</button></div>
    ${holidayOf(dayKey)?`<div class="hnote">${tr('holiday')}: ${esc(holidayOf(dayKey))}</div>`:''}
    ${curShift?`<div class="curshift"><i style="background:${curShift.t.color}"></i><b>${curShift.tm?`${curShift.tm[0]}–${curShift.tm[1]}`:esc(nm(curShift.t))}</b><span>${curShift.h?nf(curShift.h)+' '+tr('h'):tr('noHours')}${e.auto?' · '+tr('autoTag'):''}</span></div>`:''}
    ${otl.map(o=>`<div class="curshift"><i style="background:${o.t.color}"></i><b>${hhmm(o.a)}–${hhmm(o.b)}</b><span>${esc(nm(o.t))} · ${nf(o.h)} ${tr('h')}</span></div>`).join('')}
    ${typeof friendsDayHtml==='function'?friendsDayHtml(dayKey):''}
    <div class="cats">${(()=>{
      // PRO: сколько «на руки» принесёт эта смена в этот день — разница всей месячной зарплаты с ней и без неё
      const wi=typeof earnOn==='function'&&earnOn(),base=wi?payWhatIf({[dayKey]:dayWithout(dayKey)}):0;
      return main.map(t=>{
      const worth=wi&&isWork(t)?Math.round(payWhatIf({[dayKey]:dayWith(dayKey,t)})-base):0;
      // у выбранной категории показываем время именно этого дня (оно может отличаться от стандартного)
      const on=e.t===t.id,tm=on?times(e,t):(t.start&&t.end?[t.start,t.end]:null),hh=on?dayHours(e,t):typeNet(t);
      const dots=isWork(t)?`<button class="catdots" data-qt="${t.id}" aria-label="${esc(tr('qtDots'))}">${ico('dotsv',18)}</button>`:'';
      return`<div class="catw${qtId===t.id?' qtopen':''}"><button class="cat${on&&!e.auto?' on':''}${dots?' hasdots':''}" data-set="${t.id}" style="--c:${t.color}">
      <b>${esc(sh(t))}</b><span>${esc(nm(t))}<small>${tm?tm[0]+'–'+tm[1]+' · ':''}${hh?nf(hh)+' '+tr('h'):tr('noHours')}${worth>0?` · <em class="wi">≈ ${worth} €</em>`:''}</small></span></button>${dots}</div>`}).join('')})()}</div>
    <div class="livebox${qtId?' open':''}" id="qtWrap"><div>${qtHtml(e)}</div></div>
    ${isBrig()?tplHtml(e):''}
    ${emoBtn(e)}
    <div class="foot sheetfoot"><button data-more>${ico('more',18)} ${tr('moreBtn')}${extra?' ●':''}</button>${e.t?`<button class="danger" data-clear>${tr('clearShift')}</button>`:''}</div>`;
}
$('catBody').addEventListener('click',e=>{
  const b=e.target.closest('button');if(!b)return;const x=S.days[dayKey]||{};
  if(b.dataset.qt)qtToggle(b.dataset.qt);
  else if(b.dataset.qtpl!==undefined){const t=tplList()[+b.dataset.qtpl];if(t){$('qtS').value=t.s;$('qtE').value=t.e;qtSync()}}
  else if('qtsave' in b.dataset)qtSave();
  else if('qtno' in b.dataset)qtToggle(qtId);
  else if('emopen' in b.dataset)openEmo();
  else if(b.dataset.tpl!==undefined)tplApply(+b.dataset.tpl);
  else if('tpledit' in b.dataset){tplEdit=!tplEdit;renderCatNow()}
  else if('tpladd' in b.dataset){
    const ta=$('tplS').value,tb=$('tplE').value,r=tplAddTimes(ta,tb);
    if(r===true){renderCatNow();warnLong(ta,tb)}else toast(tr('tplExists'),false);
  }
  else if(b.dataset.tpldel!==undefined){snap();if(!Array.isArray(S.tpl))S.tpl=DEF_TPL.map(([s,e])=>({s,e}));S.tpl.splice(+b.dataset.tpldel,1);save();renderCatNow()}
  else if('busy' in b.dataset)toggleBusy();
  else if(b.dataset.set){
    snap();x.t=b.dataset.set;delete x.auto;delete x.s;delete x.e;delete x.busy;delete x.ok;if(isBrig()&&dayKey<fmt(new Date()))x.ok=1;S.days[dayKey]=x;
    done(tr('shiftChanged'));closeDlg($('catSheet'));if($('dayDlg').open)renderDay();
  }else if('clear' in b.dataset){
    snap();delete x.t;delete x.auto;delete x.s;delete x.e;S.days[dayKey]=x;cleanup(dayKey);
    done(tr('shiftCleared'));closeDlg($('catSheet'));if($('dayDlg').open)renderDay();
  }else if('more' in b.dataset){
    closeDlg($('catSheet'));
    setTimeout(()=>openDay(dayKey),160);
  }
});

// перерисовка уже открытой панели идёт плавно; первое открытие — сразу (его анимирует само окно)
const renderDay=()=>$('dayDlg').open?smooth(renderDayNow,$('dayBody')):renderDayNow();
function renderDayNow(){
  const e=S.days[dayKey]||{},cur_t=e.t&&type(e.t);
  const title=parse(dayKey).toLocaleDateString(LOC[LANG],{weekday:'long',day:'numeric',month:'long'});
  const main=S.types.filter(t=>!t.overlay),ovs=S.types.filter(t=>t.overlay&&!brigHides(t));
  const tm=cur_t&&!cur_t.overlay?times(e,cur_t)||['','']:null;
  $('dayBody').innerHTML=`
   <div class="dhead"><h2>${title}</h2><button class="icon ghost" data-close aria-label="${tr('close')}">${ico('x',18)}</button></div>
   ${holidayOf(dayKey)?`<div class="hnote">${tr('holiday')}: ${esc(holidayOf(dayKey))}</div>`:''}
   <button class="lrow catpick" data-opencat style="--c:${cur_t?cur_t.color:'var(--accent)'}">
     <span class="lcode">${cur_t?esc(sh(cur_t)):'+'}</span>
     <span class="lname"><b>${cur_t?esc(nm(cur_t)):tr('pickCat')}</b>${cur_t?`<small>${tm&&tm[0]&&tm[1]?tm[0]+'–'+tm[1]+' · ':''}${dayHours(e,cur_t)?nf(dayHours(e,cur_t))+' '+tr('h'):tr('noHours')}${e.auto?' · '+tr('autoTag'):''}</small>`:''}</span>
     <span class="muted">${ico('chevR',16)}</span></button>
   ${tm?`<div class="sec"><h3>${tr('timeTitle')}</h3><div class="row">
      <input type="time" id="tmS" value="${tm[0]}"><span>–</span><input type="time" id="tmE" value="${tm[1]}">
      <span class="muted" id="tmH">${tm[0]&&tm[1]?timeInfo(tm[0],tm[1],cur_t):''}</span>
      ${e.s?`<button data-tmreset>${tr('reset')}</button>`:''}${isBrig()&&tm[0]&&tm[1]?`<button data-tplsave>${ico('save',16)} ${tr('tplSave')}</button>`:''}</div><div class="warnline" id="tmW"${isLong(tm[0],tm[1])?'':' hidden'}>${ico('alert',16)} ${tr('maxShift')}</div></div>`:''}
   ${ovs.length?`<div class="sec"><h3>${tr('overlayTitle')}</h3>${ovs.map(t=>{const has=e.ov&&e.ov[t.id]!==undefined;return`
     <div class="ovrow"><div class="cat" style="--c:${t.color}"><b>${esc(sh(t))}</b><span>${esc(nm(t))}</span></div>
       <input type="number" min="0" step="0.5" id="ov_${t.id}" value="${has?e.ov[t.id]:t.hours}" style="width:76px"><span class="muted">${tr('h')}</span>
       <label class="muted otstart">${tr('otStart')} <input type="time" id="ovs_${t.id}" value="${(e.ovs&&e.ovs[t.id])||hhmm(otDefaultStart(dayKey,e,t.id))}"></label>
       <div class="seg" id="per_${t.id}">${['d','n'].map(p=>`<button data-per="${p}" class="${p===((e.ovp&&e.ovp[t.id])||(e.t==='n'?'n':'d'))?'on':''}">${PIC[p]} ${tr(p==='d'?'pDay':'pNight')}</button>`).join('')}</div>
       <label class="muted" style="display:flex;align-items:center;gap:6px;white-space:nowrap"><input type="checkbox" id="rem_${t.id}" ${e.ovr&&e.ovr[t.id]?'checked':''}> ${ico('bell',14)} ${tr('remOt')}</label>
       <button class="primary" data-ov="${t.id}">${has?tr('update'):tr('add')}</button>
       ${has?`<button class="icon danger" data-ovdel="${t.id}" aria-label="${tr('remove')}">${ico('x',18)}</button>`:''}</div>`}).join('')}</div>`:''}
   <div class="sec">${emoBtn(e)}</div>
   <div class="sec"><h3>${tr('noteTitle')}</h3><textarea id="dayNote" rows="3" placeholder="${esc(tr('notePh'))}">${esc(e.note||'')}</textarea></div>
   <div class="foot">${e.t?`<button class="danger" data-clear>${tr('clearShift')}</button>`:''}<button class="primary" data-close>${tr('done')}</button></div>`;
}
$('dayBody').onclick=e=>{
  const b=e.target.closest('button');if(!b)return;
  const x=S.days[dayKey]||{};
  if('emopen' in b.dataset)openEmo();
  else if('opencat' in b.dataset){renderCatNow();openDlg($('catSheet'))}
  else if('clear' in b.dataset){snap();delete x.t;delete x.auto;delete x.s;delete x.e;S.days[dayKey]=x;cleanup(dayKey);done(tr('shiftCleared'));renderDay()}
  else if('tplsave' in b.dataset){const x2=S.days[dayKey],t2=x2&&x2.t&&type(x2.t),tm2=t2&&times(x2,t2);{const r=tm2?tplAddTimes(tm2[0],tm2[1]):false;toast(r===true?tr('tplSaved'):tr('tplExists'),false)}}
  else if('tmreset' in b.dataset){snap();delete x.s;delete x.e;done(tr('timeReset'));renderDay()}
  else if(b.dataset.per){b.parentElement.querySelectorAll('button').forEach(o=>o.classList.toggle('on',o===b))}
  else if(b.dataset.ov){
    snap();const id=b.dataset.ov,v=+$('ov_'+id).value||0;
    x.ov=x.ov||{};x.ov[id]=v;
    x.ovp=x.ovp||{};x.ovp[id]=$('per_'+id).querySelector('.on').dataset.per;
    // начало nadčas хранится, только если отличается от стандартного (сразу после основной смены)
    {const sv=$('ovs_'+id);x.ovs=x.ovs||{};if(sv&&/^\d{2}:\d{2}$/.test(sv.value)&&sv.value!==hhmm(otDefaultStart(dayKey,x,id)))x.ovs[id]=sv.value;else delete x.ovs[id];if(!Object.keys(x.ovs).length)delete x.ovs}
    x.ovr=x.ovr||{};if($('rem_'+id).checked)x.ovr[id]=1;else delete x.ovr[id];
    if(!Object.keys(x.ovr).length)delete x.ovr;
    S.days[dayKey]=x;done(tr('otSaved'));closeDlg($('dayDlg'));
  }
  else if(b.dataset.ovdel){
    snap();const id=b.dataset.ovdel;delete x.ov[id];if(!Object.keys(x.ov).length)delete x.ov;
    if(x.ovp){delete x.ovp[id];if(!Object.keys(x.ovp).length)delete x.ovp}
    if(x.ovs){delete x.ovs[id];if(!Object.keys(x.ovs).length)delete x.ovs}
    if(x.ovr){delete x.ovr[id];if(!Object.keys(x.ovr).length)delete x.ovr}
    S.days[dayKey]=x;cleanup(dayKey);done(tr('removed'));renderDay();
  }
};
$('dayBody').addEventListener('input',e=>{
  if(e.target.id!=='dayNote')return;
  if(!noteSnap){snap();noteSnap=true}
  const x=S.days[dayKey]||{},v=e.target.value;
  if(v.trim())x.note=v;else delete x.note;
  S.days[dayKey]=x;cleanup(dayKey);save();render();
});
$('dayBody').addEventListener('change',e=>{
  if(e.target.id!=='tmS'&&e.target.id!=='tmE')return;
  const a=$('tmS').value,b=$('tmE').value,x=S.days[dayKey];
  if(!x||!a||!b)return;
  snap();x.s=a;x.e=b;if(isBrig())x.ok=1;done(tr('timeChanged'));
  if($('tmW'))$('tmW').hidden=!isLong(a,b);
  warnLong(a,b);
  $('tmH').textContent=timeInfo(a,b,type(x.t));
});

/* ---------- меню ---------- */
$('menuBtn').onclick=()=>{menuPage=null;renderMenuNow();openDlg($('menuDlg'))};
$('menuDlg').addEventListener('close',()=>$('menuBtn').classList.remove('open'));
const monthKey=()=>`${cur.getFullYear()}-${pad(cur.getMonth()+1)}`;
function monthStats(){
  const ym=monthKey();
  let hours=0,over={},cnt={},per={};
  for(const[k,e]of Object.entries(S.days)){
    if(!k.startsWith(ym))continue;
    const t=e.t&&type(e.t);
    if(t){hours+=dayHours(e,t);cnt[t.id]=(cnt[t.id]||0)+1}
    for(const[id,hh]of Object.entries(e.ov||{})){
      over[id]=(over[id]||0)+(+hh||0);
      const p=e.ovp&&e.ovp[id];
      if(p){per[id]=per[id]||{};per[id][p]=(per[id][p]||0)+(+hh||0)}
    }
  }
  const ovTotal=Object.values(over).reduce((a,b)=>a+b,0);
  const r=n=>Math.round(n*100)/100;
  return`<div class="stat big"><b>${r(hours+ovTotal)}</b><span class="muted">${tr('totalHours')}</span></div>`+
    S.types.filter(t=>t.overlay&&over[t.id]).map(t=>{const p=per[t.id]||{};
      const sub=Object.keys(PIC).filter(k=>p[k]).map(k=>`${PIC[k]} ${r(p[k])}`).join(' · ');
      return`<div class="stat"><b style="color:${t.color}">${r(over[t.id])}</b><span class="muted">${esc(nm(t))}, ${tr('h')}</span>${sub?`<span class="muted" style="display:block;font-size:12px">${sub}</span>`:''}</div>`}).join('')+
    S.types.filter(t=>cnt[t.id]).map(t=>`<div class="stat"><b style="color:${t.color}">${cnt[t.id]}</b><span class="muted">${esc(nm(t))}</span></div>`).join('');
}
// сколько дней категории отмечено за год и какой лимит задан
function balStat(t,y){
  let days=0,hrs=0;
  for(const[k,e]of Object.entries(S.days)){if(!k.startsWith(y+'-')||e.t!==t.id)continue;days++;hrs+=dayHours(e,t)}
  return{days,hrs,q:+t.quota||0};
}
