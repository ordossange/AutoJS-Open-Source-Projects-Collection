/* Мои смены: Напоминания, редактор категорий, анализ цикла. Файлы подключаются подряд в index.html, общие переменные и функции у них общие. */
/* ---------- напоминания ---------- */
// Приложение без сервера не может само будить телефон, пока закрыто. Поэтому два способа:
// 1) напоминание при открытии приложения (и системное уведомление, если разрешено);
// 2) экспорт смен в календарь телефона (.ics) со встроенными сигналами — они работают всегда.
const RK='shiftcal.rem',RL='shiftcal.remlast';
const getRem=()=>{try{return{on:true,time:'18:00',...JSON.parse(localStorage.getItem(RK)||'{}')}}catch{return{on:true,time:'18:00'}}};
const setRem=p=>{try{localStorage.setItem(RK,JSON.stringify({...getRem(),...p}))}catch{}};
const isWork=t=>t&&!t.overlay&&!t.ignore&&!isOff(t);
// что напомнить про день k: смена (если включено) и nadčas с галочкой «Напомнить»
function reminderItems(k){
  const e=S.days[k];if(!e)return[];
  const out=[],t=e.t&&type(e.t);
  if(getRem().on&&isWork(t)){const tm=times(e,t);out.push(`${nm(t)}${tm?' '+tm[0]+'–'+tm[1]:''}`)}
  for(const[id,v]of Object.entries(e.ov||{}))if(e.ovr&&e.ovr[id]&&type(id))out.push(`${nm(type(id))} +${nf(v)} ${tr('h')}`);
  return out;
}
function notify(title,body,tag){
  if(!('Notification' in window)||Notification.permission!=='granted')return;
  const opt={body,icon:'icon-192.png',tag};
  if('serviceWorker' in navigator)navigator.serviceWorker.ready.then(r=>r.showNotification(title,opt)).catch(()=>{try{new Notification(title,opt)}catch{}});
  else try{new Notification(title,opt)}catch{}
}
function checkReminders(){
  const now=new Date(),[hh,mm]=getRem().time.split(':').map(Number);
  if(now<new Date(now.getFullYear(),now.getMonth(),now.getDate(),hh,mm))return;   // ещё рано
  const k=fmt(new Date(now.getFullYear(),now.getMonth(),now.getDate()+1));
  let last;try{last=localStorage.getItem(RL)}catch{}
  if(last===k)return;
  const items=reminderItems(k);if(!items.length)return;
  try{localStorage.setItem(RL,k)}catch{}
  const text=tr('remTomorrow',{list:items.join(' · ')});
  toast(text,false,9000);notify(tr('remNotifTitle'),text,'rem-'+k);
}

// .ics: смены и nadčas с сигналом «накануне в заданное время»
const pad2=n=>String(n).padStart(2,'0');
const icsMin=m=>pad2(Math.floor(m/60))+pad2(m%60)+'00';
const icsDay=(k,add=0)=>{const d=parse(k);d.setDate(d.getDate()+add);return fmt(d).replace(/-/g,'')};
const icsEsc=s=>String(s).replace(/[\\;,]/g,c=>'\\'+c).replace(/\n/g,'\\n');
function buildIcs(){
  const R=getRem(),rm=toMin(R.time),today=fmt(new Date());
  const stamp=new Date().toISOString().replace(/[-:]/g,'').replace(/\.\d+Z$/,'Z');
  const out=[];
  const add=(uid,sum,desc,k,sMin,eMin,alarmText)=>{
    const before=1440+sMin-rm;                  // минут от напоминания накануне до начала
    const L=['BEGIN:VEVENT',`UID:${uid}@shiftcal`,`DTSTAMP:${stamp}`,`SUMMARY:${icsEsc(sum)}`];
    if(desc)L.push(`DESCRIPTION:${icsEsc(desc)}`);
    if(sMin===null){L.push(`DTSTART;VALUE=DATE:${icsDay(k)}`,`DTEND;VALUE=DATE:${icsDay(k,1)}`)}
    else{
      const over=eMin>=1440;
      L.push(`DTSTART:${icsDay(k)}T${icsMin(sMin)}`,`DTEND:${icsDay(k,over||eMin<=sMin?1:0)}T${icsMin(over?eMin-1440:eMin)}`);
    }
    L.push('BEGIN:VALARM','ACTION:DISPLAY',`DESCRIPTION:${icsEsc(alarmText)}`,`TRIGGER:-PT${sMin===null?1440-rm:before}M`,'END:VALARM','END:VEVENT');
    out.push(...L);
  };
  for(const k of Object.keys(S.days).sort()){
    if(k<today)continue;
    const e=S.days[k],t=e.t&&type(e.t),tm=t&&!t.overlay?times(e,t):null;
    if(R.on&&isWork(t)){
      const hrs=dayHours(e,t);
      add(`${k}-${t.id}`,nm(t),hrs?`${nf(hrs)} ${tr('h')}`:'',k,tm?toMin(tm[0]):null,tm?toMin(tm[1])+(toMin(tm[1])<=toMin(tm[0])?1440:0):0,tr('remTomorrow',{list:nm(t)+(tm?' '+tm[0]+'–'+tm[1]:'')}));
    }
    for(const[id,v]of Object.entries(e.ov||{})){
      const ty=type(id);if(!ty||!(e.ovr&&e.ovr[id]))continue;
      const h=+v||0,p=e.ovp&&e.ovp[id],night=p?p==='n':!!tm&&toMin(tm[1])<=toMin(tm[0]);
      let s=night?(tm?toMin(tm[0]):1140)-h*60:(tm?toMin(tm[1]):1140);
      s=Math.max(0,Math.min(1439,s));
      add(`${k}-ot-${id}`,`${nm(ty)} +${nf(h)} ${tr('h')}`,'',k,s,Math.min(1440,s+h*60),tr('remTomorrow',{list:`${nm(ty)} +${nf(h)} ${tr('h')}`}));
    }
  }
  if(!out.length)return null;
  return['BEGIN:VCALENDAR','VERSION:2.0','PRODID:-//ShiftCal//RU','CALSCALE:GREGORIAN',`X-WR-CALNAME:${icsEsc(tr('title'))}`,...out,'END:VCALENDAR'].join('\r\n');
}
async function exportIcs(){
  const ics=buildIcs();
  if(!ics){toast(tr('icsEmpty'),false);return}
  await saveFile(new Blob([ics],{type:'text/calendar'}),`shifts-${fmt(new Date())}.ics`);
}
// поле выбора файла живёт внутри окна меню — снаружи модального окна браузер блокирует к нему доступ
$('menuBody').addEventListener('change',async e=>{
  if(e.target.id!=='fileImp')return;
  const f=e.target.files[0];e.target.value='';
  if(!f)return;
  try{
    const n=JSON.parse(await f.text());
    if(!n||!Array.isArray(n.types)||!n.days||typeof n.days!=='object')throw new Error('format');
    snap();S=n;normalize();done(tr('imported'));renderMenu();
  }catch{alert(tr('badFile'))}
});

/* ---------- редактор категории ---------- */
let editId=null,editColor=SWATCH[6],shortTouched=false;
function syncHours(){
  const s=$('tStart').value,e=$('tEnd').value,h=$('tHours');
  if(s&&e){h.value=span(s,e);h.disabled=true}else h.disabled=false;
  const g=+h.value||0,l=+$('tLunch').value||0;
  $('tNet').textContent=tr('net',{h:g>0?Math.max(0,r2(g-l/60)):0});
}
function openType(id){
  editId=id;const t=id?type(id):null;
  editColor=t?t.color:SWATCH[Math.floor(Math.random()*SWATCH.length)];
  shortTouched=!!t;
  $('typeBody').innerHTML=`
   <div class="dhead"><h2>${t?tr('catTitle'):tr('newCat')}</h2><button class="icon ghost" data-close aria-label="${tr('close')}">${ico('x',18)}</button></div>
   <label class="f"><span>${tr('name')}</span><input type="text" id="tName" value="${t?esc(nm(t)):''}" placeholder="${esc(tr('namePh'))}" maxlength="30"></label>
   <div class="row" style="margin-top:12px;align-items:flex-end">
     <label class="f" style="margin:0;width:90px"><span>${tr('short')}</span><input type="text" id="tShort" value="${t?esc(sh(t)):''}" maxlength="3"></label>
     <label class="f" style="margin:0;width:100px"><span>${tr('hours')}</span><input type="number" id="tHours" min="0" step="0.5" value="${t?t.hours:8}"></label>
     <label class="f" style="margin:0"><span>${tr('color')}</span><input type="color" id="tColor" value="${editColor}"></label>
   </div>
   <div class="swatches" id="tSw">${SWATCH.map(c=>`<button data-c="${c}" style="background:${c}" class="${c===editColor?'on':''}" aria-label="${c}"></button>`).join('')}</div>
   <div id="tTimeRow" class="row" style="margin-top:12px;align-items:flex-end" ${t&&t.overlay?'hidden':''}>
     <label class="f" style="margin:0"><span>${tr('start')}</span><input type="time" id="tStart" value="${t&&t.start||''}"></label>
     <label class="f" style="margin:0"><span>${tr('end')}</span><input type="time" id="tEnd" value="${t&&t.end||''}"></label>
     <label class="f" style="margin:0;width:96px"><span>${tr('lunch')}</span><input type="number" id="tLunch" min="0" step="5" value="${t?lunchOf(t):30}"></label>
     <button data-cleartime>${tr('noTime')}</button>
   </div>
   <div class="muted" id="tTimeHint" style="margin-top:6px" ${t&&t.overlay?'hidden':''}>${tr('timeHint')}<br><b id="tNet" style="color:var(--text)"></b></div>
   <label class="chk"><input type="checkbox" id="tOverlay" ${t&&t.overlay?'checked':''} ${t?'disabled':''}>
     <span>${tr('overlayLbl')}<small>${tr('overlayHint')}</small></span></label>
   <label class="chk"><input type="checkbox" id="tIgnore" ${t&&t.ignore?'checked':''}>
     <span>${tr('ignoreLbl')}<small>${tr('ignoreHint')}</small></span></label>
   <div class="foot">${t?`<button class="danger" data-del>${tr('delete')}</button>`:''}<button data-close>${tr('cancel')}</button><button class="primary" data-save>${tr('save')}</button></div>`;
  syncHours();
  openDlg($('typeDlg'));
  if(!t)setTimeout(()=>$('tName').focus(),50);
}
$('typeBody').oninput=e=>{
  if(e.target.id==='tShort')shortTouched=true;
  if(e.target.id==='tName'&&!shortTouched)$('tShort').value=e.target.value.trim().slice(0,2);
  if(e.target.id==='tColor')setColor(e.target.value);
  if(['tStart','tEnd','tLunch','tHours'].includes(e.target.id))syncHours();
};
$('typeBody').onchange=e=>{
  if(e.target.id==='tOverlay')$('tTimeRow').hidden=$('tTimeHint').hidden=e.target.checked;
};
function setColor(c){editColor=c;$('tColor').value=c;document.querySelectorAll('#tSw button').forEach(b=>b.classList.toggle('on',b.dataset.c===c))}
$('typeBody').onclick=e=>{
  const b=e.target.closest('button');if(!b)return;
  if(b.dataset.c)setColor(b.dataset.c);
  else if('cleartime' in b.dataset){$('tStart').value=$('tEnd').value='';syncHours()}
  else if('save' in b.dataset){
    const name=$('tName').value.trim();
    if(!name){$('tName').focus();return}
    const o=editId?type(editId):null;
    const overlay=o?!!o.overlay:$('tOverlay').checked;
    const s=$('tStart').value,en=$('tEnd').value,timed=!overlay&&s&&en;
    const shortV=$('tShort').value.trim()||name[0].toUpperCase();
    const v={color:editColor,hours:timed?span(s,en):+$('tHours').value||0,ignore:$('tIgnore').checked};
    if(timed){v.start=s;v.end=en}
    if(!overlay)v.lunch=Math.max(0,+$('tLunch').value||0);
    snap();
    if(o){
      delete o.start;delete o.end;Object.assign(o,v);
      // стандартные имя и метка остаются переводимыми, пока не изменены
      if(o.key&&name===L().types[o.key][0])delete o.name;else o.name=name;
      if(o.key&&shortV===L().types[o.key][1])delete o.short;else o.short=shortV;
    }else{
      const n={id:'t'+Date.now(),name,short:shortV,...v};if(overlay)n.overlay=true;S.types.push(n);
    }
    done(tr('typeSaved'));renderMenu();closeDlg($('typeDlg'));
  }
  else if('del' in b.dataset){
    if(!confirm(tr('confirmDelType')))return;
    snap();
    const t=type(editId);S.types=S.types.filter(x=>x.id!==editId);
    for(const k in S.days){const x=S.days[k];
      if(t.overlay&&x.ov){delete x.ov[t.id];if(!Object.keys(x.ov).length)delete x.ov;if(x.ovp){delete x.ovp[t.id];if(!Object.keys(x.ovp).length)delete x.ovp}}
      else if(x.t===t.id){delete x.t;delete x.auto;delete x.s;delete x.e}
      cleanup(k)}
    normalize();done(tr('typeDeleted'));renderMenu();closeDlg($('typeDlg'));
  }
};

/* ---------- анализ цикла ---------- */
// Ищет повторяющийся цикл (2–14 дней) в последних 90 днях, отмеченных вручную.
// Пустой день между отмеченными считается выходным (OFF): обычно отмечают только смены, а выходные оставляют пустыми.
// Отпуск, больничный и прочие «не влияющие» категории — не выходной и не смена: такие дни просто не учитываются.
const OFF='_';
function detect(){
  const marked=Object.entries(S.days).filter(([k,e])=>!e.auto&&e.t&&type(e.t))
    .map(([k,e])=>[dayNum(parse(k)),e.t]).sort((a,b)=>a[0]-b[0]);
  const real=marked.filter(([,id])=>!type(id).ignore);
  if(real.length<6)return null;
  const last=real[real.length-1][0],from=Math.max(real[0][0],last-89);
  const skip=new Set(marked.filter(([,id])=>type(id).ignore).map(([d])=>d));
  const byDay=new Map(real),m=new Map();
  for(let d=from;d<=last;d++)if(!skip.has(d))m.set(d,byDay.get(d)||OFF);
  for(let p=2;p<=14;p++){
    // сравниваем день с днём через p; пары «выходной — выходной» не в счёт, иначе пустой месяц выглядел бы идеальным циклом
    let ok=0,tot=0;
    for(const[d,a]of m){const b=m.get(d+p);if(b===undefined||(a===OFF&&b===OFF))continue;tot++;if(a===b)ok++}
    if(tot>=p&&ok/tot>=0.85){
      const votes=Array.from({length:p},()=>({}));
      for(const[d,t]of m){const r=((d%p)+p)%p;votes[r][t]=(votes[r][t]||0)+1}
      const pat=votes.map(v=>Object.entries(v).sort((a,b)=>b[1]-a[1])[0]?.[0]);
      if(pat.some(x=>!x)||pat.every(x=>x===OFF))continue;
      return{p,pat,last,conf:ok/tot,n:real.length};
    }
  }
  return null;
}
function analysisText(){
  const r=detect();
  return r?esc(tr('found',{p:r.p,pat:r.pat.map(id=>id===OFF?'·':sh(type(id))).join(' '),c:Math.round(r.conf*100),n:r.n})):tr('notEnough');
}
function generate(){
  const r=detect();if(!r){alert(tr('cantDetect'));return}
  snap();
  const end=new Date();end.setDate(1);end.setMonth(end.getMonth()+ +$('months').value+1);end.setDate(0);
  const endN=dayNum(end);
  for(let d=r.last+1;d<=endN;d++){
    const dt=new Date(d*864e5);const k=fmt(new Date(dt.getUTCFullYear(),dt.getUTCMonth(),dt.getUTCDate()));
    const x=S.days[k]||{};if(x.t)continue;
    const id=r.pat[((d%r.p)+r.p)%r.p];if(id===OFF)continue;   // выходной из цикла — день остаётся пустым, как и был
    x.t=id;x.auto=true;S.days[k]=x;
  }
  done(tr('built'));closeDlg($('menuDlg'));
}
