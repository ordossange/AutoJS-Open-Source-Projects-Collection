/* Мои смены: Ядро: данные и хранение, время смены, язык, отмена, иконки, окна, тема. Файлы подключаются подряд в index.html, общие переменные и функции у них общие. */
/* ---------- данные ---------- */
const APP_VERSION='4.24.0';
// открыто внутри iPhone-приложения из App Store (оболочка Capacitor, папка ios-app/)
const nativeApp=()=>!!(window.Capacitor&&Capacitor.isNativePlatform&&Capacitor.isNativePlatform());
const KEY='shiftcal.v1',TK='shiftcal.theme';
const DEF={types:[
 {id:'d',key:'d',color:'#e08a00',hours:12,start:'07:00',end:'19:00',ignore:false},
 {id:'n',key:'n',color:'#4f46e5',hours:12,start:'19:00',end:'07:00',ignore:false},
 {id:'o',key:'o',color:'#10b981',hours:0,ignore:false},
 {id:'v',key:'v',color:'#ec4899',hours:0,ignore:true},
 {id:'s',key:'s',color:'#ef4444',hours:0,ignore:true},
 {id:'ot',key:'ot',color:'#f97316',hours:4,ignore:true,overlay:true},
 {id:'pg',key:'pg',color:'#0ea5a4',hours:0,ignore:true}],seed:['pg'],days:{}};
const SWATCH=['#e08a00','#4f46e5','#10b981','#ec4899','#ef4444','#f97316','#06b6d4','#8b5cf6','#64748b'];
let S;try{S=JSON.parse(localStorage.getItem(KEY))||structuredClone(DEF)}catch{S=structuredClone(DEF)}
// Данные приходят и снаружи: из файла импорта, из облака, из старых версий. Оставляем только то, что имеет ожидаемый вид:
// цвета — только #rrggbb, время — только ЧЧ:ММ, идентификаторы — только буквы и цифры, числа — в разумных пределах, строки — ограниченной длины
// и без угловых скобок. Так специально подготовленный файл не сможет ни сломать приложение, ни вставить на страницу свой код.
function sanitize() {
  const hex = c => typeof c === 'string' && /^#[0-9a-f]{6}$/i.test(c), hm = x => typeof x === 'string' && /^([01]\d|2[0-3]):[0-5]\d$/.test(x);
  const obj = o => !!o && typeof o === 'object' && !Array.isArray(o);
  const str = (v, n) => typeof v === 'string' ? v.replace(/[<>]/g, '').slice(0, n) : '';
  const num = (v, lo, hi) => { v = +v; return Number.isFinite(v) ? Math.min(hi, Math.max(lo, v)) : 0 };
  const ymMap = (o, f) => { if (!obj(o)) return {}; for (const k of Object.keys(o)) { if (!/^\d{4}-\d{2}$/.test(k)) delete o[k]; else o[k] = f(o[k]) } return o };
  if (!obj(S)) S = structuredClone(DEF);
  if (!Array.isArray(S.types)) S.types = structuredClone(DEF.types);
  const ids = new Set();
  S.types = S.types.filter(t => obj(t) && typeof t.id === 'string' && /^[A-Za-z0-9_-]{1,32}$/.test(t.id) && !ids.has(t.id) && !!ids.add(t.id)).slice(0, 60);
  for (const t of S.types) {
    if (!hex(t.color)) t.color = '#888888';
    for (const [f, n] of [['name', 30], ['short', 3]]) if (f in t) { const v = str(t[f], n); if (v) t[f] = v; else delete t[f] }
    if ('key' in t && !(typeof t.key === 'string' && /^[a-z]{1,4}$/.test(t.key))) delete t.key;
    t.hours = num(t.hours, 0, 24);
    if (!hm(t.start) || !hm(t.end)) { delete t.start; delete t.end }
    if ('lunch' in t) t.lunch = num(t.lunch, 0, 600);
    if ('quota' in t) { const q = Math.floor(num(t.quota, 0, 366)); if (q) t.quota = q; else delete t.quota }
    t.ignore = !!t.ignore; if (t.overlay) t.overlay = true; else delete t.overlay;
  }
  if (!obj(S.days)) S.days = {};
  for (const k of Object.keys(S.days)) {
    const e = S.days[k];
    if (!/^\d{4}-\d{2}-\d{2}$/.test(k) || !obj(e)) { delete S.days[k]; continue }
    if ('t' in e && !ids.has(e.t)) delete e.t;
    if (!hm(e.s) || !hm(e.e)) { delete e.s; delete e.e }
    if ('note' in e) { const v = typeof e.note === 'string' ? e.note.slice(0, 2000) : ''; if (v) e.note = v; else delete e.note }
    if ('emo' in e) { const v = str(e.emo, 16); if (v) e.emo = v; else delete e.emo }
    for (const f of ['ov', 'ovp', 'ovs', 'ovr']) {
      if (!(f in e)) continue; const o = e[f];
      if (!obj(o)) { delete e[f]; continue }
      for (const id of Object.keys(o)) {
        if (!ids.has(id)) { delete o[id]; continue }
        if (f === 'ov') o[id] = num(o[id], 0, 24); else if (f === 'ovp') { if (o[id] !== 'd' && o[id] !== 'n') delete o[id] } else if (f === 'ovs') { if (!hm(o[id])) delete o[id] } else o[id] = 1;
      }
      if (!Object.keys(o).length) delete e[f];
    }
  }
  if ('seed' in S) S.seed = Array.isArray(S.seed) ? S.seed.filter(x => typeof x === 'string' && /^[a-z]{1,4}$/.test(x)).slice(0, 20) : [];
  if ('tpl' in S) { if (Array.isArray(S.tpl)) S.tpl = S.tpl.filter(t => obj(t) && hm(t.s) && hm(t.e)).map(t => ({ s: t.s, e: t.e })).slice(0, 12); else delete S.tpl }
  if ('busyWd' in S) S.busyWd = Array.isArray(S.busyWd) ? [...new Set(S.busyWd.filter(x => Number.isInteger(x) && x >= 0 && x <= 6))] : [];
  if ('goal' in S) { if (obj(S.goal)) S.goal = { u: S.goal.u === 'e' ? 'e' : 'h', v: num(S.goal.v, 0, 1e6) }; else delete S.goal }
  if ('profile' in S) {
    if (!obj(S.profile)) delete S.profile;
    else { if ('name' in S.profile) S.profile.name = str(S.profile.name, 30); if ('av' in S.profile && !obj(S.profile.av)) delete S.profile.av }
  }
  if ('fan' in S) {
    if (!obj(S.fan)) delete S.fan;
    else {
      S.fan.hide = Array.isArray(S.fan.hide) ? S.fan.hide.filter(x => typeof x === 'string' && /^[a-z]{1,12}$/.test(x)).slice(0, 20) : [];
      S.fan.items = Array.isArray(S.fan.items) ? S.fan.items.filter(c => obj(c) && typeof c.id === 'string' && /^[a-z0-9]{1,16}$/.test(c.id)).slice(0, 6)
        .map(c => ({ id: c.id, kind: c.kind === 'count' ? 'count' : 'note', title: str(c.title, 24), text: str(c.text, 80), date: /^\d{4}-\d{2}-\d{2}$/.test(c.date || '') ? c.date : '', icon: typeof c.icon === 'string' && /^[a-zA-Z]{1,12}$/.test(c.icon) ? c.icon : 'star', color: hex(c.color) ? c.color : '#4f6bff' })) : [];
    }
  }
  if ('pay' in S) {
    const P = S.pay;
    if (!obj(P) || !['student', 'regular', 'none'].includes(P.mode)) delete S.pay;
    else if (P.mode !== 'none') {
      P.payType = P.payType === 'monthly' ? 'monthly' : 'hourly';
      // неполные настройки (старый или чужой файл) дополняются значениями по умолчанию — иначе расчёт дал бы «не число»
      const PD0 = { rate: 0, base: 0, dayH: 8, otPct: 0, vacH: 8, pgH: 4, avgNem: 0, avgNah: 0, nem1: 25, nem2: 55, deduct: 0, taxRate: 19, taxFree: 0, childBonus: 0 };
      for (const f in PD0) P[f] = f in P ? num(P[f], 0, 1e6) : PD0[f];
      if (!(P.dayH > 0)) P.dayH = 8;
      P.calib = 'calib' in P ? num(P.calib, .5, 1.5) || 1 : 1;
      P.prem = obj(P.prem) ? P.prem : {};
      for (const k of ['night', 'sat', 'sun', 'hol']) { const x = P.prem[k]; P.prem[k] = obj(x) ? { v: num(x.v, 0, 1e4), unit: x.unit === '%' ? '%' : '€' } : { v: num(x, 0, 1e4), unit: '€' } }
      P.contrib = Array.isArray(P.contrib) ? P.contrib.filter(c => Array.isArray(c)).slice(0, 12).map(c => [str(c[0], 40).replace(/["'`&]/g, '') || 'Odvody', num(c[1], 0, 100)]) : [];
      P.bonus = Array.isArray(P.bonus) ? P.bonus.filter(obj).slice(0, 20).map(b => ({ n: str(b.n, 40), v: num(b.v, 0, 1e6), u: ['€', '%', '€/h', '€/s'].includes(b.u) ? b.u : '€', ...(b.lose === undefined ? {} : { lose: !!b.lose }) })) : [];
      if (obj(P.rules)) P.rules = { otMode: P.rules.otMode === 'fund' ? 'fund' : 'marked', otPremBase: P.rules.otPremBase === 'avg' ? 'avg' : 'rate', otBasePaid: P.rules.otBasePaid !== false, absencePay: P.rules.absencePay === 'rate' ? 'rate' : 'avg' }; else delete P.rules;
      for (const f of ['fund', 'official', 'extra', 'netAdd']) if (f in P) P[f] = ymMap(P[f], v => num(v, 0, 1e6));
      if ('avgBy' in P) P.avgBy = ymMap(P.avgBy, v => obj(v) ? { ...('nah' in v ? { nah: num(v.nah, 0, 1e4) } : {}), ...('nem' in v ? { nem: num(v.nem, 0, 1e5) } : {}) } : {});
    }
  }
}
function normalize(){
  sanitize();
  if(!S.types.some(t=>t.overlay))S.types.push(structuredClone(DEF.types[5]));
  // новые стандартные категории добавляются один раз; удалённую пользователем второй раз не возвращаем
  S.seed=S.seed||[];
  if(!S.seed.includes('pg')){
    if(!S.types.some(t=>t.key==='pg'))S.types.push(structuredClone(DEF.types[6]));
    S.seed.push('pg');
  }
  // стандартные категории: имя и метка берутся из перевода, пока пользователь их не изменил
  for(const t of S.types){
    const ru=I18N.ru.types;
    if(!t.key&&ru[t.id])t.key=t.id;
    if(t.key&&ru[t.key]){
      if(t.name===ru[t.key][0])delete t.name;
      if(t.short===ru[t.key][1])delete t.short;
    }
  }
  const ot=S.types.find(t=>t.overlay).id;
  for(const k in S.days){const e=S.days[k];
    if('ot' in e){e.ov=e.ov||{};e.ov[ot]=e.ot;delete e.ot}
    if(e.ov&&!Object.keys(e.ov).length)delete e.ov;
  }
}
normalize();
const save=()=>{localStorage.setItem(KEY,JSON.stringify(S));if(typeof cloudTouch==='function')cloudTouch();if(typeof socialTouch==='function')socialTouch()};   // и отметка для облака (js/account.js)
const $=id=>document.getElementById(id);
const pad=n=>String(n).padStart(2,'0');
const fmt=d=>`${d.getFullYear()}-${pad(d.getMonth()+1)}-${pad(d.getDate())}`;
const parse=s=>{const[a,b,c]=s.split('-').map(Number);return new Date(a,b-1,c)};
const dayNum=d=>Math.round(Date.UTC(d.getFullYear(),d.getMonth(),d.getDate())/864e5);
const type=id=>S.types.find(t=>t.id===id);
const nm=t=>t.name??L().types[t.key]?.[0]??'';
const sh=t=>t.short??L().types[t.key]?.[1]??'';
const esc=s=>String(s).replace(/[&<>"]/g,c=>({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;'}[c]));
const cleanup=k=>{const x=S.days[k];if(x&&!x.t&&!x.note&&!x.emo&&!x.busy&&!(x.ov&&Object.keys(x.ov).length))delete S.days[k]};
const PIC={get d(){return ico('sun',14)},get n(){return ico('moon',14)}};   // смена, во время которой был nadčas
const monthLabel=d=>d.toLocaleDateString(LOC[LANG],{month:'long',year:'numeric'}).replace(/\s*р\.$/,'');
let cur=new Date();cur.setDate(1);

/* ---------- время смены ---------- */
const toMin=s=>{const[a,b]=s.split(':').map(Number);return a*60+b};
const span=(s,e)=>{let d=toMin(e)-toMin(s);if(d<=0)d+=1440;return Math.round(d/60*100)/100};   // ночная смена переходит через полночь
const times=(e,t)=>e.s&&e.e?[e.s,e.e]:t&&t.start&&t.end?[t.start,t.end]:null;
const r2=n=>Math.round(n*100)/100;
// обед вычитается из рабочих часов; для отпуска/больничного по умолчанию не вычитается
const lunchOf=t=>t.overlay?0:t.lunch!==undefined?+t.lunch||0:t.ignore?0:30;
const netOf=(g,t)=>g>0?Math.max(0,r2(g-lunchOf(t)/60)):0;
const dayHours=(e,t)=>{const x=times(e,t);return netOf(x?span(...x):+t.hours||0,t)};
const typeNet=t=>netOf(t.start&&t.end?span(t.start,t.end):+t.hours||0,t);
const shortT=s=>s.endsWith(':00')?String(+s.slice(0,2)):s;

/* ---------- язык ---------- */
function applyStatic(){
  document.documentElement.lang=LANG;document.title=tr('title');
  $('todayBtn').textContent=tr('today');
  $('prev').setAttribute('aria-label',tr('prev'));$('next').setAttribute('aria-label',tr('next'));
  $('menuBtn').setAttribute('aria-label',tr('menu'));$('tundo').textContent=tr('undo');
}
// Плавное изменение интерфейса: перетекание старого вида в новый (View Transitions),
// а там, где браузер этого не умеет, — быстрое затухание указанного блока.
const reduceMotion=()=>matchMedia('(prefers-reduced-motion:reduce)').matches;
function smooth(fn,fallbackEl){
  const r=document.documentElement;
  if(r.dataset.vt||reduceMotion()){fn();return}
  if(document.startViewTransition){
    r.dataset.vt='fade';
    const t=document.startViewTransition(()=>{fn()});
    t.finished.finally(()=>{delete r.dataset.vt});
    return;
  }
  if(fallbackEl){
    fallbackEl.style.transition='opacity .12s';fallbackEl.style.opacity='0';
    setTimeout(()=>{fn();fallbackEl.style.opacity='1'},120);
    return;
  }
  fn();
}
function setLang(l){
  LANG=l;try{localStorage.setItem(LK,l)}catch{}
  smooth(()=>{
    applyStatic();render();
    if($('menuDlg').open)renderMenuNow();
    if($('dayDlg').open)renderDayNow();
    if($('payDlg').open)renderPayNow();
    if($('helpDlg').open)renderHelpNow();
    if($('roleDlg').open)renderRoleNow();
    if($('fanDlg').open)renderFanDlgNow();
    if($('sumDlg').open)renderSumNow();
    if($('langDlg').open)renderLangNow();
    if($('countryDlg').open)renderCountryNow();
    if($('subDlg').open)renderSubNow();
    if($('frCalDlg').open)renderFrCal();
  },document.querySelector('.wrap'));
}

/* ---------- отмена ---------- */
const hist=[];
function snap(){hist.push(JSON.stringify(S));if(hist.length>50)hist.shift()}
function undo(){
  if(!hist.length)return;
  const prev=hist.pop();
  smooth(()=>{
    S=JSON.parse(prev);normalize();save();render();
    if(typeof acctBadge==='function')acctBadge();   // аватар в шапке тоже мог измениться
    if($('typeDlg').open)closeDlg($('typeDlg'));
    if($('dayDlg').open)renderDayNow();
    if($('menuDlg').open)renderMenuNow();
    if($('payDlg').open&&S.pay)renderPayNow();
    if($('sumDlg').open)renderSumNow();
  },document.querySelector('.wrap'));
  toast(tr('undone'),false);
}
let tt;
function toast(msg,canUndo=true,ms=4500){
  const T=$('toast');$('tmsg').textContent=msg;
  $('tundo').hidden=!(canUndo&&hist.length);
  T.classList.add('on');
  if(T.showPopover&&!T.matches(':popover-open'))T.showPopover();   // поверх открытых окон
  clearTimeout(tt);
  T.classList.remove('out');
  tt=setTimeout(()=>{
    T.classList.add('out');   // сначала плавно гаснет, потом убирается
    setTimeout(()=>{T.classList.remove('on','out');if(T.hidePopover&&T.matches(':popover-open'))T.hidePopover()},reduceMotion()?0:220);
  },ms);
}
function done(msg){save();smooth(render,$('cal'));toast(msg)}
$('tundo').onclick=undo;
document.addEventListener('keydown',e=>{
  const typing=/INPUT|TEXTAREA/.test(document.activeElement.tagName);
  if((e.ctrlKey||e.metaKey)&&e.key.toLowerCase()==='z'&&!typing){e.preventDefault();undo()}
  else if(!typing&&!document.querySelector('dialog[open]')&&(e.key==='ArrowLeft'||e.key==='ArrowRight')){
    goMonth(e.key==='ArrowLeft'?-1:1);
  }
});

/* ---------- свои иконки (единый набор вместо эмодзи) и акцентные цвета ---------- */
const ICONS={
  gear:'<circle cx="12" cy="12" r="3"/><path d="M19.4 15a1.7 1.7 0 0 0 .3 1.8l.1.1a2 2 0 1 1-2.8 2.8l-.1-.1a1.7 1.7 0 0 0-1.8-.3 1.7 1.7 0 0 0-1 1.5V21a2 2 0 1 1-4 0v-.1a1.7 1.7 0 0 0-1.1-1.5 1.7 1.7 0 0 0-1.8.3l-.1.1a2 2 0 1 1-2.8-2.8l.1-.1a1.7 1.7 0 0 0 .3-1.8 1.7 1.7 0 0 0-1.5-1H3a2 2 0 1 1 0-4h.1a1.7 1.7 0 0 0 1.5-1.1 1.7 1.7 0 0 0-.3-1.8l-.1-.1a2 2 0 1 1 2.8-2.8l.1.1a1.7 1.7 0 0 0 1.8.3H9a1.7 1.7 0 0 0 1-1.5V3a2 2 0 1 1 4 0v.1a1.7 1.7 0 0 0 1 1.5 1.7 1.7 0 0 0 1.8-.3l.1-.1a2 2 0 1 1 2.8 2.8l-.1.1a1.7 1.7 0 0 0-.3 1.8V9a1.7 1.7 0 0 0 1.5 1H21a2 2 0 1 1 0 4h-.1a1.7 1.7 0 0 0-1.5 1z"/>',
  x:'<path d="M18 6 6 18M6 6l12 12"/>',
  chevL:'<path d="m15 18-6-6 6-6"/>',
  chevR:'<path d="m9 18 6-6-6-6"/>',
  arrowUp:'<path d="M12 19V5M5 12l7-7 7 7"/>',
  check:'<path d="M20 6 9 17l-5-5"/>',
  clock:'<circle cx="12" cy="12" r="10"/><path d="M12 6v6l4 2"/>',
  wallet:'<rect x="3" y="6" width="18" height="13" rx="3"/><path d="M3 10h18M16 14.5h2"/>',
  target:'<circle cx="12" cy="12" r="10"/><circle cx="12" cy="12" r="6"/><circle cx="12" cy="12" r="2"/>',
  list:'<path d="M8 6h13M8 12h13M8 18h13M3 6h.01M3 12h.01M3 18h.01"/>',
  sparkles:'<path d="m12 3 1.8 5.2L19 10l-5.2 1.8L12 17l-1.8-5.2L5 10l5.2-1.8z"/><path d="M19 16v4M17 18h4"/>',
  umbrella:'<path d="M12 3a9 9 0 0 1 9 9H3a9 9 0 0 1 9-9z"/><path d="M12 12v6.5a2 2 0 0 0 4 0"/>',
  plus:'<path d="M12 5v14M5 12h14"/>',
  cross:'<circle cx="12" cy="12" r="10"/><path d="M12 8v8M8 12h8"/>',
  chart:'<path d="M18 20V10M12 20V4M6 20v-6"/>',
  search:'<circle cx="11" cy="11" r="7"/><path d="m21 21-4.3-4.3"/>',
  users:'<path d="M17 21v-2a4 4 0 0 0-4-4H5a4 4 0 0 0-4 4v2"/><circle cx="9" cy="7" r="4"/><path d="M23 21v-2a4 4 0 0 0-3-3.9M16 3.1a4 4 0 0 1 0 7.8"/>',
  flag:'<path d="M4 22V4M4 4h13l-2 4 2 4H4"/>',
  bell:'<path d="M18 8A6 6 0 0 0 6 8c0 7-3 9-3 9h18s-3-2-3-9M13.7 21a2 2 0 0 1-3.4 0"/>',
  drop:'<path d="M12 2.7 17.7 8.3a8 8 0 1 1-11.4 0z"/>',
  db:'<ellipse cx="12" cy="5" rx="9" ry="3"/><path d="M21 12c0 1.7-4 3-9 3s-9-1.3-9-3M3 5v14c0 1.7 4 3 9 3s9-1.3 9-3V5"/>',
  help:'<circle cx="12" cy="12" r="10"/><path d="M9.1 9a3 3 0 0 1 5.8 1c0 2-3 3-3 3M12 17h.01"/>',
  ban:'<circle cx="12" cy="12" r="10"/><path d="m4.9 4.9 14.2 14.2"/>',
  copy:'<rect x="9" y="9" width="13" height="13" rx="2"/><path d="M5 15H4a2 2 0 0 1-2-2V4a2 2 0 0 1 2-2h9a2 2 0 0 1 2 2v1"/>',
  bot:'<rect x="4" y="8" width="16" height="12" rx="3"/><path d="M12 8V4"/><circle cx="12" cy="3" r="1"/><path d="M9 13h.01M15 13h.01M9.5 17h5"/>',
  lock:'<rect x="5" y="11" width="14" height="10" rx="2"/><path d="M8 11V7a4 4 0 0 1 8 0v4"/>',
  download:'<path d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4M7 10l5 5 5-5M12 15V3"/>',
  edit:'<path d="M12 20h9M16.5 3.5a2.1 2.1 0 0 1 3 3L7 19l-4 1 1-4z"/>',
  more:'<circle cx="5" cy="12" r="1.3" fill="currentColor"/><circle cx="12" cy="12" r="1.3" fill="currentColor"/><circle cx="19" cy="12" r="1.3" fill="currentColor"/>',
  dotsv:'<circle cx="12" cy="5" r="1.3" fill="currentColor"/><circle cx="12" cy="12" r="1.3" fill="currentColor"/><circle cx="12" cy="19" r="1.3" fill="currentColor"/>',
  trash:'<path d="M3 6h18M8 6V4h8v2M19 6l-1 14H6L5 6M10 11v6M14 11v6"/>',
  calendar:'<rect x="3" y="4" width="18" height="18" rx="2"/><path d="M16 2v4M8 2v4M3 10h18"/>',
  link:'<path d="M10 13a5 5 0 0 0 7.1 0l3-3a5 5 0 0 0-7.1-7.1l-1.7 1.7M14 11a5 5 0 0 0-7.1 0l-3 3a5 5 0 0 0 7.1 7.1l1.7-1.7"/>',
  undo:'<path d="M3 7v6h6M21 17a9 9 0 0 0-15-6.7L3 13"/>',
  globe:'<circle cx="12" cy="12" r="10"/><path d="M2 12h20M12 2a15 15 0 0 1 0 20 15 15 0 0 1 0-20"/>',
  cap:'<path d="m22 10-10-5L2 10l10 5z"/><path d="M6 12v5c3 2 9 2 12 0v-5"/>',
  brief:'<rect x="2" y="7" width="20" height="14" rx="2"/><path d="M16 21V5a2 2 0 0 0-2-2h-4a2 2 0 0 0-2 2v16"/>',
  sun:'<circle cx="12" cy="12" r="4"/><path d="M12 2v2M12 20v2M4.9 4.9l1.4 1.4M17.7 17.7l1.4 1.4M2 12h2M20 12h2M4.9 19.1l1.4-1.4M17.7 6.3l1.4-1.4"/>',
  moon:'<path d="M21 12.8A9 9 0 1 1 11.2 3a7 7 0 0 0 9.8 9.8z"/>',
  alert:'<path d="M10.3 3.9 1.8 18a2 2 0 0 0 1.7 3h17a2 2 0 0 0 1.7-3L13.7 3.9a2 2 0 0 0-3.4 0zM12 9v4M12 17h.01"/>',
  phone:'<rect x="7" y="2" width="10" height="20" rx="2"/><path d="M12 18h.01"/>',
  camera:'<path d="M23 19a2 2 0 0 1-2 2H3a2 2 0 0 1-2-2V8a2 2 0 0 1 2-2h4l2-3h6l2 3h4a2 2 0 0 1 2 2z"/><circle cx="12" cy="13" r="4"/>',
  share:'<path d="M4 12v8a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2v-8M16 6l-4-4-4 4M12 2v13"/>',
  smile:'<circle cx="12" cy="12" r="10"/><path d="M8 14s1.5 2 4 2 4-2 4-2M9 9h.01M15 9h.01"/>',
  save:'<path d="M19 21H5a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2h11l5 5v11a2 2 0 0 1-2 2z"/><path d="M17 21v-8H7v8M7 3v5h8"/>',
  star:'<path d="m12 2 3.1 6.3 6.9 1-5 4.9 1.2 6.8L12 17.8 5.8 21l1.2-6.8-5-4.9 6.9-1z"/>',
  heart:'<path d="M20.8 4.6a5.5 5.5 0 0 0-7.8 0L12 5.7l-1-1.1a5.5 5.5 0 0 0-7.8 7.8l1 1.1L12 21.2l7.8-7.7 1-1.1a5.5 5.5 0 0 0 0-7.8z"/>',
  home:'<path d="m3 10 9-7 9 7v10a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2z"/><path d="M9 22V12h6v10"/>',
  book:'<path d="M4 19.5A2.5 2.5 0 0 1 6.5 17H20"/><path d="M6.5 2H20v20H6.5A2.5 2.5 0 0 1 4 19.5v-15A2.5 2.5 0 0 1 6.5 2z"/>',
  car:'<path d="M5 17h14M3 13l2-6a2 2 0 0 1 1.9-1.4h10.2A2 2 0 0 1 19 7l2 6v4H3z"/><circle cx="7.5" cy="17" r="1.8"/><circle cx="16.5" cy="17" r="1.8"/>',
  cart:'<circle cx="9" cy="21" r="1"/><circle cx="20" cy="21" r="1"/><path d="M1 1h4l2.7 13.4a2 2 0 0 0 2 1.6h9.7a2 2 0 0 0 2-1.6L23 6H6"/>',
  gift:'<path d="M20 12v10H4V12M2 7h20v5H2zM12 22V7M12 7H7.5a2.5 2.5 0 0 1 0-5C11 2 12 7 12 7zM12 7h4.5a2.5 2.5 0 0 0 0-5C13 2 12 7 12 7z"/>',
  pin:'<path d="M21 10c0 7-9 13-9 13S3 17 3 10a9 9 0 0 1 18 0z"/><circle cx="12" cy="10" r="3"/>',
  user:'<path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2"/><circle cx="12" cy="7" r="4"/>',
  cloud:'<path d="M18 10h-1.3A8 8 0 1 0 9 20h9a5 5 0 0 0 0-10z"/>',
  back:'<path d="M21 5H9l-7 7 7 7h12a1 1 0 0 0 1-1V6a1 1 0 0 0-1-1zM17 9l-6 6M11 9l6 6"/>'
};
// svg-иконка: цвет берёт у текста (currentColor), размер в пикселях
const ico=(n,s=20)=>`<svg class="ic" viewBox="0 0 24 24" width="${s}" height="${s}" fill="none" stroke="currentColor" stroke-width="1.9" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">${ICONS[n]||''}</svg>`;
// акцентные цвета: [светлая тема, тёмная тема]
const ACCENTS={blue:['#4f6bff','#7b93ff'],green:['#0ea371','#34d399'],orange:['#f97316','#fb923c'],pink:['#ec4899','#f472b6'],purple:['#8b5cf6','#a78bfa'],graphite:['#475569','#94a3b8']};
const ACK='shiftcal.accent';let ACC='blue';
try{ACC=localStorage.getItem(ACK)||'blue';if(!ACCENTS[ACC])ACC='blue'}catch{}
function applyAccent(){
  const r=document.documentElement,dark=r.dataset.theme==='dark',c=ACCENTS[ACC][dark?1:0],n=parseInt(c.slice(1),16);
  r.style.setProperty('--accent',c);
  r.style.setProperty('--accent-soft',`rgba(${n>>16},${(n>>8)&255},${n&255},${dark?.16:.12})`);
}
function setAccent(id){if(!ACCENTS[id])return;ACC=id;try{localStorage.setItem(ACK,id)}catch{}applyAccent()}
const accHtml=()=>{const dark=document.documentElement.dataset.theme==='dark';return Object.entries(ACCENTS).map(([id,c])=>`<button class="acc${id===ACC?' on':''}" data-acc="${id}" style="--c:${c[dark?1:0]}" aria-label="${id}">${id===ACC?ico('check',18):''}</button>`).join('')};

/* ---------- окна ---------- */
function openDlg(d){
  if(typeof pinDefer==='function'&&pinDefer(d))return;   // под PIN-замком окна ждут разблокировки
  d.showModal();
  if(d.id==='menuDlg'){const g=$('menuBtn');if(g)g.classList.add('open')}   // шестерёнка поворачивается
  // фокус на контейнер, а не на первую кнопку (иначе при открытии она обведена рамкой); клавиатурой всё по-прежнему доступно
  const c=d.querySelector('.dlg');if(c){c.tabIndex=-1;c.style.outline='none';c.focus({preventScroll:true})}
}
function closeDlg(d){
  if(!d.open||d.classList.contains('closing'))return;
  if(d.id==='menuDlg'){const g=$('menuBtn');if(g)g.classList.remove('open')}   // и возвращается назад
  d.classList.add('closing');
  const ms=reduceMotion()?0:(parseFloat(getComputedStyle(d).animationDuration)||.18)*1000;   // у меню анимация длиннее, чем у остальных окон
  setTimeout(()=>{d.close();d.classList.remove('closing')},ms);
}
document.querySelectorAll('dialog').forEach(d=>{
  d.addEventListener('cancel',e=>{e.preventDefault();if(!d.hasAttribute('data-lock'))closeDlg(d)});
  d.addEventListener('click',e=>{if(e.target===d&&!d.hasAttribute('data-lock'))closeDlg(d)});      // клик по фону
});
document.addEventListener('click',e=>{const c=e.target.closest('[data-close]');if(c)closeDlg(c.closest('dialog'))});

/* ---------- тема ---------- */
const mq=matchMedia('(prefers-color-scheme:dark)');
const resolve=m=>m==='oled'?'dark':m==='auto'?(mq.matches?'dark':'light'):m;
function paintTheme(m){
  const r=document.documentElement;r.dataset.mode=m;r.dataset.theme=resolve(m);
  if(m==='oled')r.dataset.oled='1';else delete r.dataset.oled;
  document.querySelector('meta[name=theme-color]').content=r.dataset.theme==='dark'?(m==='oled'?'#000000':'#0e1118'):'#f4f5f9';
  applyAccent();
  document.querySelectorAll('#theme button').forEach(b=>b.classList.toggle('on',b.dataset.m===m));
}
function setTheme(m,ev){
  try{localStorage.setItem(TK,m)}catch{}
  const same=resolve(m)===document.documentElement.dataset.theme&&(m==='oled')===(document.documentElement.dataset.oled==='1');
  const reduce=matchMedia('(prefers-reduced-motion:reduce)').matches;
  if(same||reduce){paintTheme(m);return}
  if(document.startViewTransition&&ev){
    const x=ev.clientX,y=ev.clientY;
    const r=Math.hypot(Math.max(x,innerWidth-x),Math.max(y,innerHeight-y));
    const root=document.documentElement;root.dataset.vt='theme';
    const vt=document.startViewTransition(()=>paintTheme(m));
    vt.finished.finally(()=>{delete root.dataset.vt});
    vt.ready.then(()=>
      root.animate(
        {clipPath:[`circle(0 at ${x}px ${y}px)`,`circle(${r}px at ${x}px ${y}px)`]},
        {duration:650,easing:'cubic-bezier(.4,0,.2,1)',pseudoElement:'::view-transition-new(root)'}));
  }else{
    const r=document.documentElement;r.classList.add('theming');paintTheme(m);
    setTimeout(()=>r.classList.remove('theming'),500);
  }
}
mq.onchange=()=>{if(document.documentElement.dataset.mode==='auto')paintTheme('auto')};
