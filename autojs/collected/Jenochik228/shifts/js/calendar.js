/* Мои смены: Календарь: праздники, шапка, экраны «Сегодня / Неделя / Месяц / Год», свайпы, строка «скажи, что поставить», перемотка времени. Файлы подключаются подряд в index.html, общие переменные и функции у них общие. */
/* ---------- календарь ---------- */
const track=$('track'),vp=$('vp'),cal=$('cal');
/* ---------- праздники ---------- */
// Страна по умолчанию зависит от языка (для русского и английского не выбрана), но её можно выбрать вручную.
const HK='shiftcal.hol',HCK='shiftcal.holc';
const COUNTRY={uk:'UA',sk:'SK',cs:'CZ',pl:'PL',hu:'HU',de:'DE'};
const HCOUNTRIES=['SK','UA','CZ','PL','HU','DE'];
let HOL=(()=>{try{return localStorage.getItem(HK)==='1'}catch{return false}})();
let HC=(()=>{try{return localStorage.getItem(HCK)||'auto'}catch{return'auto'}})();   // auto | none | код страны
const holCountry=()=>HC==='auto'?(COUNTRY[LANG]||null):HC==='none'?null:HC;
const regionName=c=>{try{return new Intl.DisplayNames([LOC[LANG]],{type:'region'}).of(c)}catch{return c}};
const HDATA={
  SK:{west:true,fixed:{'01-01':'Deň vzniku Slovenskej republiky','01-06':'Zjavenie Pána (Traja králi)','05-01':'Sviatok práce','05-08':'Deň víťazstva nad fašizmom',
    '07-05':'Sviatok svätého Cyrila a Metoda','08-29':'Výročie Slovenského národného povstania','09-01':'Deň Ústavy Slovenskej republiky',
    '09-15':'Sedembolestná Panna Mária','11-01':'Sviatok všetkých svätých','11-17':'Deň boja za slobodu a demokraciu',
    '12-24':'Štedrý deň','12-25':'Prvý sviatok vianočný','12-26':'Druhý sviatok vianočný'},
    easter:{'-2':'Veľký piatok','1':'Veľkonočný pondelok'}},
  UA:{west:false,fixed:{'01-01':'Новий рік','03-08':'Міжнародний жіночий день','05-01':'День праці','05-08':'День пам’яті та перемоги над нацизмом',
    '06-28':'День Конституції України','07-15':'День Української Державності','08-24':'День Незалежності України',
    '10-01':'День захисників і захисниць України','12-25':'Різдво Христове'},
    easter:{'0':'Великдень','49':'Трійця'}},
  CZ:{west:true,fixed:{'01-01':'Nový rok','05-01':'Svátek práce','05-08':'Den vítězství','07-05':'Den slovanských věrozvěstů Cyrila a Metoděje',
    '07-06':'Den upálení mistra Jana Husa','09-28':'Den české státnosti','10-28':'Den vzniku samostatného československého státu',
    '11-17':'Den boje za svobodu a demokracii','12-24':'Štědrý den','12-25':'1. svátek vánoční','12-26':'2. svátek vánoční'},
    easter:{'-2':'Velký pátek','1':'Velikonoční pondělí'}},
  PL:{west:true,fixed:{'01-01':'Nowy Rok','01-06':'Święto Trzech Króli','05-01':'Święto Pracy','05-03':'Święto Konstytucji 3 Maja',
    '08-15':'Wniebowzięcie Najświętszej Maryi Panny','11-01':'Wszystkich Świętych','11-11':'Narodowe Święto Niepodległości',
    '12-24':'Wigilia Bożego Narodzenia','12-25':'Boże Narodzenie','12-26':'Drugi dzień Bożego Narodzenia'},
    easter:{'0':'Wielkanoc','1':'Poniedziałek Wielkanocny','49':'Zielone Świątki','60':'Boże Ciało'}},
  HU:{west:true,fixed:{'01-01':'Újév','03-15':'Nemzeti ünnep (1848–49-es forradalom)','05-01':'A munka ünnepe','08-20':'Az államalapítás ünnepe',
    '10-23':'Nemzeti ünnep (1956-os forradalom)','11-01':'Mindenszentek','12-24':'Szenteste','12-25':'Karácsony','12-26':'Karácsony másnapja'},
    easter:{'-2':'Nagypéntek','0':'Húsvétvasárnap','1':'Húsvéthétfő','49':'Pünkösdvasárnap','50':'Pünkösdhétfő'}},
  DE:{west:true,fixed:{'01-01':'Neujahr','05-01':'Tag der Arbeit','10-03':'Tag der Deutschen Einheit','12-25':'1. Weihnachtstag','12-26':'2. Weihnachtstag'},
    easter:{'-2':'Karfreitag','1':'Ostermontag','39':'Christi Himmelfahrt','50':'Pfingstmontag'}}
};
// Пасха: западная (григорианская) и православная (юлианская + 13 дней)
const easterW=y=>{const a=y%19,b=Math.floor(y/100),c=y%100,d=Math.floor(b/4),e=b%4,f=Math.floor((b+8)/25),g=Math.floor((b-f+1)/3),
  h=(19*a+b-d-g+15)%30,i=Math.floor(c/4),k=c%4,l=(32+2*e+2*i-h-k)%7,m=Math.floor((a+11*h+22*l)/451);
  return new Date(y,Math.floor((h+l-7*m+114)/31)-1,((h+l-7*m+114)%31)+1)};
const easterO=y=>{const a=y%4,b=y%7,c=y%19,d=(19*c+15)%30,e=(2*a+4*b-d+34)%7;
  return new Date(y,Math.floor((d+e+114)/31)-1,((d+e+114)%31)+1+13)};
const hcache={};
const holidayMap=y=>{const c=holCountry();return c&&HOL&&HDATA[c]?holidaysFor(c,y):{}};   // для показа: зависит от страны и переключателя
function holidaysFor(c,y){   // для расчётов: страна задана явно
  const ck=`${c}${y}`;if(hcache[ck])return hcache[ck];
  const D=HDATA[c],out={};
  for(const[md,name]of Object.entries(D.fixed))out[`${y}-${md}`]=name;
  const e=D.west?easterW(y):easterO(y);
  for(const[off,name]of Object.entries(D.easter))out[fmt(new Date(e.getFullYear(),e.getMonth(),e.getDate()+ +off))]=name;
  return hcache[ck]=out;
}
const holidayOf=k=>holidayMap(+k.slice(0,4))[k];

// Название месяца всегда пишется полностью: если оно не помещается рядом с кнопками, шрифт уменьшается (но не меньше 15 px).
function fitTitle(){
  const h=$('title');if(!h)return;
  h.style.fontSize='';
  let fs=parseFloat(getComputedStyle(h).fontSize)||32;
  while(h.scrollWidth>h.clientWidth+1&&fs>15){fs-=1;h.style.fontSize=fs+'px'}
}
addEventListener('resize',fitTitle);
addEventListener('orientationchange',()=>setTimeout(fitTitle,150));
if(document.fonts&&document.fonts.ready)document.fonts.ready.then(fitTitle);   // шрифт Geologica подгружается позже и меняет ширину

const monthAt=o=>{const d=new Date(cur);d.setDate(1);d.setMonth(d.getMonth()+o);return d};
const nf=n=>String(r2(n)).replace('.',',');
function isoWeek(dt){
  const t=new Date(Date.UTC(dt.getFullYear(),dt.getMonth(),dt.getDate()));
  t.setUTCDate(t.getUTCDate()+4-(t.getUTCDay()||7));
  return Math.ceil(((t-new Date(Date.UTC(t.getUTCFullYear(),0,1)))/864e5+1)/7);
}
// выходной: рабочая категория без часов и времени (рисуется пустым кольцом)
const isOff=t=>!t.overlay&&!t.ignore&&!t.start&&!(+t.hours>0);
// читаемый цвет цифры на цветном круге
function inkOn(hex){
  if(!/^#[0-9a-f]{6}$/i.test(hex))return '#fff';
  const n=parseInt(hex.slice(1),16),r=n>>16,g=(n>>8)&255,b=n&255;
  return .299*r+.587*g+.114*b>170?'#2a1e00':'#fff';
}

// Месяц: недели строками, слева номер недели, день — круг цвета смены.
function gridHtml(m){
  const y=m.getFullYear(),mo=m.getMonth(),lead=(new Date(y,mo,1).getDay()+6)%7;
  const cells=Math.ceil((lead+new Date(y,mo+1,0).getDate())/7)*7;
  const today=fmt(new Date());let h='';const FM=frShow?friendDays(frShow):null;
  for(let i=0;i<cells;i++){
    const d=new Date(y,mo,1-lead+i);
    if(i%7===0)h+=`<span class="wn">${isoWeek(d)}</span>`;
    const k=fmt(d),e=S.days[k]||{},t=e.t&&type(e.t),other=d.getMonth()!==mo;
    let cls='disc',st='';const brig=isBrig();
    // будущие дни — пунктирный контур, наступившие (сегодня и раньше) — полный круг цвета
    if(t&&!t.overlay){cls+=k>today?' on auto':isOff(t)?' off':e.auto?' on auto':' on';st=` style="--c:${t.color};--ink:${inkOn(t.color)}"`}
    // «не могу» перекрывает смену: день заштрихован, цвет смены не рисуется
    if(brig&&e.busy){cls='disc busy';st=''}
    else if(brig&&!(t&&!t.overlay)&&isBusyDay(k,e))cls+=' busy';
    const ov=Object.entries(e.ov||{}).filter(([id])=>type(id));
    const ob=ov.length?`<u class="ob" style="background:${type(ov[0][0]).color}">+${nf(ov.reduce((a,[,v])=>a+(+v||0),0))}</u>`:'';
    // день только с nadčas (или nadčas поверх выходного) — тоже рабочий: круг закрашен цветом nadčas
    const otw=ov.find(([,v])=>(+v||0)>0);
    if(otw&&!(brig&&e.busy)&&!(t&&!t.overlay&&!isOff(t))){const ot0=type(otw[0]);cls='disc'+(k>today?' on auto':' on');st=` style="--c:${ot0.color};--ink:${inkOn(ot0.color)}"`}
    const hn=holidayOf(k);
    h+=`<div class="dc${other?' other':''}${k===today?' today':''}" data-k="${k}"${hn?` title="${esc(hn)}"`:''}><span class="${cls}"${st}>${d.getDate()}${ob}${e.emo?`<em class="emo${ob?' l':''}">${esc(e.emo)}</em>`:''}${e.note?'<i class="nt"></i>':''}${hn?'<i class="hl"></i>':''}${FM&&FM[k]?`<i class="fr${FM[k].w?'':' off'}" style="--c:${FM[k].c}"></i>`:''}</span></div>`;
  }
  return h;
}
// колонка nadčas в сводке периода: есть только тогда, когда в периоде был nadčas
function otCol(h){const t=S.types.find(x=>x.overlay);return h>0&&t?`<span><b>${nf(r2(h))} ${tr('h')}</b>${esc(nm(t))}</span>`:''}
function monthTotals(m){
  const ym=`${m.getFullYear()}-${pad(m.getMonth()+1)}`;let h=0,s=0,o=0,ot=0;   // ot — часы nadčas: идут отдельной колонкой, в часы и смены не входят
  for(const[k,e]of Object.entries(S.days)){
    if(!k.startsWith(ym))continue;
    const t=e.t&&type(e.t);
    let off=false,dayOt=0;
    if(t&&!t.overlay){const x=dayHours(e,t);h+=x;if(x>0)s++;if(isOff(t))off=true}
    for(const v of Object.values(e.ov||{}))dayOt+=+v||0;
    ot+=dayOt;
    if(off&&!dayOt)o++;   // день с nadčas — не смена, но и не выходной
  }
  return{h,s,o,ot};
}
/* ---------- экраны: «Сегодня», неделя, месяц, год ---------- */
const VIEWS=['today','week','month','year'];
const VIEW_KEY='shiftcal.view';
let VIEW='today';
try{const v=localStorage.getItem(VIEW_KEY);if(VIEWS.includes(v))VIEW=v}catch{}
const mondayOf=d=>{const x=new Date(d.getFullYear(),d.getMonth(),d.getDate());x.setDate(x.getDate()-((x.getDay()+6)%7));return x};
let weekStart=mondayOf(new Date()),yearY=new Date().getFullYear();
const viewEl=v=>$('v'+v[0].toUpperCase()+v.slice(1));
function applyViewDom(anim){
  VIEWS.forEach(v=>{const el=viewEl(v);if(el)el.hidden=v!==VIEW&&!(anim&&v===anim)});
  document.querySelectorAll('#tabs button').forEach(b=>{const on=b.dataset.v===VIEW;b.classList.toggle('on',on);if(on)b.setAttribute('aria-current','page');else b.removeAttribute('aria-current')});
  const nav=document.querySelector('header .nav');if(nav)nav.classList.toggle('off',VIEW==='today');
  cmdVis(VIEW==='today'||VIEW==='month',anim);
  const tb=$('tabs');if(tb)tb.style.setProperty('--i',VIEWS.indexOf(VIEW));   // подсветка вкладки плавно переезжает
}
// строка команд: при смене вкладки плавно сворачивается или разворачивается (без анимации — сразу)
let cmdT=0;
function cmdVis(show,anim){
  const c=$('cmd');if(!c)return;
  clearTimeout(cmdT);c.classList.remove('cshow','chide');
  if(!anim||reduceMotion()||c.hidden===!show){c.hidden=!show;return}
  if(show){c.hidden=false;void c.offsetWidth;c.classList.add('cshow');cmdT=setTimeout(()=>c.classList.remove('cshow'),420)}
  else{c.classList.add('chide');cmdT=setTimeout(()=>{c.hidden=true;c.classList.remove('chide')},380)}
}
let vOldEl=null,vOldT=0;
function setView(v,reset){
  if(!VIEWS.includes(v))return;
  const prev=VIEW,changed=prev!==v,prevEl=viewEl(prev);
  // если предыдущий переход ещё идёт — дорисовываем его сразу
  if(vOldEl){clearTimeout(vOldT);vOldEl.classList.remove('vout');vOldEl.hidden=true;const cur0=viewEl(prev);cur0.classList.remove('vin');vOldEl=null}
  VIEW=v;
  try{localStorage.setItem(VIEW_KEY,v)}catch{}
  if(reset){                      // повторное нажатие на вкладку возвращает к текущему периоду
    if(v==='week')weekStart=mondayOf(new Date());
    else if(v==='year')yearY=new Date().getFullYear();
    else if(v==='month'){const t=new Date();t.setDate(1);t.setHours(0,0,0,0);cur=t}
  }
  applyViewDom(changed&&!reduceMotion()&&prev);
  render();
  const el=viewEl(v);
  if(changed&&el&&!reduceMotion()){
    // экраны перетекают друг в друга: уходящий уезжает и гаснет, новый приезжает с той стороны, где его вкладка
    const dir=VIEWS.indexOf(v)>VIEWS.indexOf(prev)?1:-1;
    prevEl.hidden=false;prevEl.style.setProperty('--vd',dir);prevEl.classList.add('vout');vOldEl=prevEl;
    el.style.setProperty('--vd',dir);el.classList.remove('vin');void el.offsetWidth;el.classList.add('vin');
    const tt=document.querySelector('header .ttl');if(tt){tt.classList.remove('chg');void tt.offsetWidth;tt.classList.add('chg')}
    vOldT=setTimeout(()=>{prevEl.hidden=true;prevEl.classList.remove('vout');el.classList.remove('vin');vOldEl=null},560);
  }
}
applyViewDom();
function renderHeader(){
  const t=$('title'),y=$('yr');
  const shortM=d=>d.toLocaleDateString(LOC[LANG],{month:'short'}).replace('.','');
  if(VIEW==='today'){
    t.textContent=tr('today');
    y.textContent=new Date().toLocaleDateString(LOC[LANG],{weekday:'long',day:'numeric',month:'long'});
  }else if(VIEW==='week'){
    const a=weekStart,b=new Date(a.getFullYear(),a.getMonth(),a.getDate()+6);
    t.textContent=a.getMonth()===b.getMonth()?`${a.getDate()}–${b.toLocaleDateString(LOC[LANG],{day:'numeric',month:'long'})}`:`${a.getDate()} ${shortM(a)} – ${b.getDate()} ${shortM(b)}`;
    y.textContent=`${tr('weekWord')} ${isoWeek(a)}`;
  }else if(VIEW==='year'){
    t.textContent=String(yearY);y.textContent=tr('tabYear');
  }else{
    t.textContent=cur.toLocaleDateString(LOC[LANG],{month:'long'});y.textContent=cur.getFullYear();
  }
  t.style.textTransform=VIEW==='week'?'none':'';
  fitTitle();
}
function applyTabsLang(){
  const names={today:tr('today'),week:tr('tabWeek'),month:tr('tabMonth'),year:tr('tabYear')};
  document.querySelectorAll('#tabs button').forEach(b=>{const l=b.querySelector('span:not(.ti)');if(l)l.textContent=names[b.dataset.v]});
  const c=$('cin');if(c){c.placeholder=tr('cmdPh');c.setAttribute('aria-label',tr('cmdPh'))}
  $('cmdOk').textContent=tr('cmdOk');$('cmdNo').textContent=tr('cmdNo');
}
/* отрезки смен дня на шкале 0–24 ч: основная смена (включая ночную с прошлого дня) и nadčas */
function daySegs(k){
  const d=parse(k),mid=d.getTime(),out=[];
  const add=(a,b,c,ot,n)=>{const s=Math.max(a.getTime(),mid),e2=Math.min(b.getTime(),mid+864e5);if(e2>s)out.push({a:(s-mid)/36e5,b:(e2-mid)/36e5,c,ot,n})};
  for(const off of [-1,0]){
    const kk=fmt(new Date(d.getFullYear(),d.getMonth(),d.getDate()+off)),e=S.days[kk];if(!e)continue;
    const t=e.t&&type(e.t);
    if(t&&isWork(t)){const sp=shiftSpan(kk,e,t);if(sp)add(sp[0],sp[1],t.color,false,nm(t))}
    for(const o of S.types)if(o.overlay){const sp=otSpan(kk,e,o.id);if(sp)add(sp[0],sp[1],o.color,true,nm(o))}
  }
  return out;
}
const hh2=h=>`${pad(Math.floor(h)%24)}:${pad(Math.round((h%1)*60)%60)}`;
/* «Дальше»: ближайшие дни с категорией или nadčas */
function renderNext(){
  const box=$('nextList');if(!box)return;
  const now=new Date(),today=new Date(now.getFullYear(),now.getMonth(),now.getDate());
  const rows=[];
  for(let i=1;i<=14&&rows.length<4;i++){
    const d=new Date(today.getFullYear(),today.getMonth(),today.getDate()+i),k=fmt(d),e=S.days[k];if(!e)continue;
    const t=e.t&&type(e.t),ovs=S.types.filter(o=>o.overlay&&(+(e.ov&&e.ov[o.id])||0)>0);
    if(!(t&&!t.overlay)&&!ovs.length)continue;
    const c=t&&!t.overlay?t.color:ovs[0].color;
    const name=t&&!t.overlay?nm(t):ovs.map(nm).join(', ');
    const sp=daySegs(k).filter(s=>!s.ot)[0],tm=t&&!t.overlay?times(e,t):null;
    const sub=[d.toLocaleDateString(LOC[LANG],{weekday:'short'}),tm?`${tm[0]}–${tm[1]}`:'',ovs.length&&t&&!t.overlay?ovs.map(o=>`+${nf(+e.ov[o.id])} ${tr('h')}`).join(' '):''].filter(Boolean).join(' · ');
    void sp;
    rows.push(`<button class="nx" data-k="${k}" style="--c:${c};--ink:${inkOn(c)}"><span class="dt">${d.getDate()}</span><span><b>${esc(name)}</b><small>${esc(sub)}</small></span><em>${i===1?tr('nbTomorrow'):tr('fanDays',{n:i})}</em></button>`);
  }
  box.innerHTML=`<h3>${tr('nextTitle')}</h3>`+(rows.length?rows.join(''):`<div class="nx none">${tr('nextNone')}</div>`);
}
/* неделя: каждый день — строка со шкалой 0–24 */
function renderWeek(){
  const box=$('weekBox');if(!box)return;
  const tk=fmt(new Date());let tot=0,sh=0,otTot=0;const leg=new Map();
  const rows=Array.from({length:7},(_,i)=>{
    const d=new Date(weekStart.getFullYear(),weekStart.getMonth(),weekStart.getDate()+i),k=fmt(d),e=S.days[k]||{},t=e.t&&type(e.t);
    let h=0;if(t&&!t.overlay)h+=dayHours(e,t);
    const oth=Object.values(e.ov||{}).reduce((a,v)=>a+(+v||0),0);tot+=h;if(h>0)sh++;otTot+=oth;   // nadčas считается отдельно
    const segs=daySegs(k);
    segs.forEach(s=>{if(s.n)leg.set(s.n,s)});
    const bars=segs.map(s=>{const w=(s.b-s.a)/24*100;return`<u class="${s.ot?'ot':''}" style="--c:${s.c};--ink:${inkOn(s.c)};left:${s.a/24*100}%;width:${w}%">${w>26?`${hh2(s.a)}–${hh2(s.b)}`:''}</u>`}).join('');
    const lab=!segs.length&&t&&!t.overlay?`<span class="wlab" style="--c:${t.color}">${esc(nm(t))}</span>`:'';
    return`<button class="wd${k===tk?' today':''}" data-k="${k}"><span class="wl1"><small>${d.toLocaleDateString(LOC[LANG],{weekday:'short'})}</small><b>${d.getDate()}</b>${oth?`<i class="wot">+${nf(oth)}</i>`:''}</span><span class="tl">${bars}${lab}</span></button>`;
  }).join('');
  // заработок за неделю — платная функция (js/ai-auto.js)
  const earn=typeof earnOn==='function'&&earnOn()?payRange(fmt(weekStart),fmt(new Date(weekStart.getFullYear(),weekStart.getMonth(),weekStart.getDate()+6))):null;
  box.innerHTML=`<div class="wsum"><span><b>${nf(r2(tot))} ${tr('h')}</b>${tr('netWord')}</span><span><b>${sh}</b>${tr('shiftsWord')}</span>${otCol(otTot)}${earn!==null?`<span class="earn"><b>${eur(earn)}</b>${tr('earnNet')}</span>`:''}</div><div class="wruler"><span class="rl">${[0,6,12,18,24].map(x=>`<i style="left:${x/24*100}%">${pad(x%24)}</i>`).join('')}</span></div><div class="wk">${rows}</div><div class="wleg">${[...leg.values()].map(s=>`<span><i style="background:${s.c}"></i>${esc(s.n)}</span>`).join('')}</div><p class="whint">${tr('weekHint')}</p>`;
}
/* год: двенадцать мини-месяцев */
function renderYear(){
  const box=$('yearBox');if(!box)return;
  const now=new Date(),tk=fmt(now);let hrs=0,sh=0,vac=0,nights=0,otY=0;
  const vt=S.types.find(t=>t.key==='v'),nt=S.types.find(t=>t.key==='n');
  let earn=typeof earnOn==='function'&&earnOn()?0:null;   // заработок за год — платная функция
  const months=Array.from({length:12},(_,m)=>{
    const first=new Date(yearY,m,1),lead=(first.getDay()+6)%7,days=new Date(yearY,m+1,0).getDate();
    const tt=monthTotals(first);hrs+=tt.h;sh+=tt.s;otY+=tt.ot;if(earn!==null)earn+=payCalc(`${yearY}-${pad(m+1)}`,S.pay).net;
    let c='';for(let i=0;i<lead;i++)c+='<i class="e"></i>';
    for(let d=1;d<=days;d++){
      const k=fmt(new Date(yearY,m,d)),e=S.days[k],t=e&&e.t&&type(e.t);
      let cls='',col='';
      if(t&&!t.overlay){col=t.color;cls=isOff(t)?'o':'w';if(t.key==='v')vac++;if(t.key==='n')nights++}
      else if(e&&e.ov){const o=S.types.find(x=>x.overlay&&(+e.ov[x.id]||0)>0);if(o){col=o.color;cls='w'}}
      c+=`<i class="${cls}${k===tk?' t':''}"${col?` style="--c:${col}"`:''}></i>`;
    }
    return`<button class="ym" data-m="${m}"><b>${first.toLocaleDateString(LOC[LANG],{month:'short'}).replace('.','')}</b><span class="yc">${c}</span></button>`;
  }).join('');
  const otT=S.types.find(t=>t.overlay);
  box.innerHTML=`<div class="ysum${earn!==null||otY>0?' q':''}"><div class="ytile"><b>${sh}</b>${tr('shiftsWord')}</div><div class="ytile"><b>${nf(r2(hrs))}</b>${tr('netWord')} ${tr('h')}</div><div class="ytile"><b>${vac}</b>${esc(vt?nm(vt):'')}</div>${otY>0&&otT?`<div class="ytile"><b>${nf(r2(otY))} ${tr('h')}</b>${esc(nm(otT))}</div>`:''}${earn!==null?`<div class="ytile earn"><b>${eur(earn)}</b>${tr('earnNet')}</div>`:''}</div><div class="yg">${months}</div>`;
  void nights;
}
function renderViews(){
  renderNext();
  if(VIEW==='week')renderWeek();
  if(VIEW==='year')renderYear();
  applyTabsLang();
}
$('tabs').addEventListener('click',e=>{const b=e.target.closest('button');if(b)setView(b.dataset.v,b.dataset.v===VIEW)});
$('nextList').addEventListener('click',e=>{const b=e.target.closest('[data-k]');if(b)openCat(b.dataset.k)});
$('weekBox').addEventListener('click',e=>{const b=e.target.closest('[data-k]');if(b)openCat(b.dataset.k)});
$('yearBox').addEventListener('click',e=>{const b=e.target.closest('[data-m]');if(!b)return;cur=new Date(yearY,+b.dataset.m,1);setView('month')});
function goPeriod(dir){
  if(VIEW==='month')goMonth(dir);
  else if(VIEW==='week'){weekStart=new Date(weekStart.getFullYear(),weekStart.getMonth(),weekStart.getDate()+7*dir);render()}
  else if(VIEW==='year'){yearY+=dir;render()}
}
// Три панели рядом: предыдущий, текущий и следующий месяц. Во время свайпа соседний месяц уже на экране,
// анимируется только transform (GPU), перерисовка происходит один раз — когда анимация закончилась.
function render(){
  renderHeader();
  $('dow').innerHTML='<span></span>'+Array.from({length:7},(_,i)=>`<span>${new Date(2024,0,1+i).toLocaleDateString(LOC[LANG],{weekday:'short'})}</span>`).join('');
  const tt=monthTotals(cur),now=new Date();
  $('sum').innerHTML=`<span><b>${nf(tt.h)} ${tr('h')}</b>${tr('netWord')}</span><span><b>${tt.s}</b>${tr('shiftsWord')}</span><span><b>${tt.o}</b>${tr('offsWord')}</span>${otCol(tt.ot)}${typeof earnOn==='function'&&earnOn()?`<span class="earn"><b>${eur(payCalc(monthKey(),S.pay).net)}</b>${tr('earnNet')}</span>`:''}`;
  $('todayBtn').hidden=cur.getFullYear()===now.getFullYear()&&cur.getMonth()===now.getMonth();
  // легенда: категории, которые есть в этом месяце
  const ym=`${cur.getFullYear()}-${pad(cur.getMonth()+1)}`,used=new Set();
  for(const[k,e]of Object.entries(S.days))if(k.startsWith(ym)){if(e.t)used.add(e.t);for(const id of Object.keys(e.ov||{}))used.add(id)}
  const hasHol=Object.keys(holidayMap(cur.getFullYear())).some(k=>k.startsWith(ym));
  $('lg').innerHTML=S.types.filter(t=>used.has(t.id)).map(t=>`<span><i${isOff(t)?` class="off" style="--c:${t.color}"`:` style="background:${t.color}"`}></i>${esc(nm(t))}</span>`).join('')
    +(hasHol?`<span><i style="background:#e5484d"></i>${tr('holiday')}</span>`:'')+(isBrig()&&((S.busyWd||[]).length||Object.entries(S.days).some(([k,e])=>k.startsWith(ym)&&e.busy))?`<span><i class="off" style="--c:var(--muted)"></i>${tr('busyLegend')}</span>`:'')+(()=>{const f=frShow&&friends.find(x=>x.id===frShow);return f?`<span><i class="off" style="--c:var(--accent)"></i>${esc(f.n)}</span>`:''})();
  renderBar();renderPills();renderCfm();renderViews();
  if(typeof renderEarn==='function')renderEarn();
  track.style.transition='none';track.style.transform='';
  track.innerHTML=[-1,0,1].map(o=>`<div class="pn">${gridHtml(monthAt(o))}</div>`).join('');
}
track.onclick=e=>{const c=e.target.closest('.dc');if(c)openCat(c.dataset.k)};
/* ---------- перемотка времени пальцем: по шкале суток или по часам ---------- */
function scrubSet(m){
  const v=Math.max(0,Math.min(1439,Math.round(m)));
  if(v===scrubMin)return;
  scrubMin=v;
  clearTimeout(scrubT);scrubT=setTimeout(scrubOff,15000);   // через 15 секунд без движения возвращаемся к настоящему времени
  renderBar();
}
function scrubOff(){
  clearTimeout(scrubT);if(scrubMin==null)return;
  scrubMin=null;renderBar();
}
// угол пальца вокруг центра циферблата → минуты суток (верх = 00:00, по часовой стрелке), шаг 5 минут
function dialMin(e,r){
  const dx=e.clientX-(r.left+r.width/2),dy=e.clientY-(r.top+r.height/2);
  let a=Math.atan2(dx,-dy);if(a<0)a+=2*Math.PI;
  return Math.round(a/(2*Math.PI)*288)*5;
}
const nowMin=()=>{const n=new Date();return n.getHours()*60+n.getMinutes()};
$('bar').addEventListener('pointerdown',e=>{
  if(e.pointerType==='mouse'&&e.button!==0)return;
  const ax=e.target.closest('.dial');
  if(ax){
    scrubDrag={id:e.pointerId,kind:'dial'};
    scrubSet(dialMin(e,ax.getBoundingClientRect()));
    try{$('bigw').setPointerCapture(e.pointerId)}catch{}
    return;
  }
  const pg=e.target.closest('#pager');
  if(pg&&!e.target.closest('.clkreset')){
    // быстрый свайп по карточке листает страницы; удержание на цифрах часов (0,3 с) включает перемотку времени
    const d=scrubDrag={id:e.pointerId,kind:'pager',x:e.clientX,y:e.clientY,lx:e.clientX,mode:null,base:0,hold:0};
    if(pgIdx===0&&e.target.closest('.flip')){
      d.hold=setTimeout(()=>{
        if(scrubDrag!==d||d.mode)return;
        d.mode='scrub';d.base=scrubMin!=null?scrubMin:nowMin();d.x=d.lx;
        try{navigator.vibrate&&navigator.vibrate(10)}catch{}
      },300);
    }
    try{pg.setPointerCapture(e.pointerId)}catch{}
  }
});
$('bar').addEventListener('pointermove',e=>{
  const d=scrubDrag;if(!d||e.pointerId!==d.id)return;
  if(d.kind==='dial'){
    const ax=$('bigw').querySelector('.dial');
    if(ax)scrubSet(dialMin(e,ax.getBoundingClientRect()));
  }else{
    d.lx=e.clientX;
    if(d.mode==='scrub'){scrubSet(d.base+(e.clientX-d.x)/3);return}      // 3 пикселя = 1 минута: цифры часов переворачиваются под пальцем
    if(!d.mode&&Math.abs(e.clientX-d.x)>10&&Math.abs(e.clientX-d.x)>Math.abs(e.clientY-d.y)){d.mode='swipe';clearTimeout(d.hold)}
  }
});
const endScrub=e=>{
  const d=scrubDrag;if(!d||e.pointerId!==d.id)return;
  scrubDrag=null;clearTimeout(d.hold);
  if(d.kind!=='pager')return;
  if(d.mode==='scrub')scrubSkip=Date.now()+350;
  else if(d.mode==='swipe'&&e.type==='pointerup'){
    const dx=e.clientX-d.x;scrubSkip=Date.now()+350;
    if(Math.abs(dx)>=36){pgPause=Date.now()+9000;pagerGo(dx<0?1:-1)}   // влево — дальше, вправо — назад
  }
};
$('bar').addEventListener('pointerup',endScrub);
$('bar').addEventListener('pointercancel',endScrub);
$('bar').onclick=e=>{
  if(Date.now()<scrubSkip)return;                              // после перемотки часов шторка не открывается
  if(e.target.closest('[data-scrubreset],.clkreset')){scrubOff();return}
  const b=e.target.closest('button');
  if(b&&'bmain' in b.dataset)openCat(barKey);
  else if(e.target.closest('#pager'))openSum();       // карусель: нажали — открылась шторка «Сводка»
};
$('cfmBar').onclick=e=>{
  const b=e.target.closest('button');if(!b)return;
  if('fcok' in b.dataset)cfmConfirm();
  else if('fcedit' in b.dataset){const k=cfmKey;if(k)openDay(k)}
};

let busy=false;
const EASE='cubic-bezier(.22,.85,.3,1)';
// dir: +1 следующий месяц, -1 предыдущий, 0 — вернуться на место
function slide(dir,ms,commit){
  busy=true;let fin=false;
  const end=()=>{
    if(fin)return;fin=true;track.removeEventListener('transitionend',onEnd);
    if(dir)commit();
    render();busy=false;
  };
  const onEnd=e=>{if(e.target===track&&e.propertyName==='transform')end()};
  track.addEventListener('transitionend',onEnd);
  setTimeout(end,ms+90);                       // запасной вариант, если transitionend не придёт
  track.style.transition=`transform ${ms}ms ${EASE}`;
  track.style.transform=`translate3d(${-100*(1+dir)}%,0,0)`;
}
function goMonth(dir,target){
  if(busy)return;
  if(target)track.children[dir>0?2:0].innerHTML=gridHtml(target);   // далёкий переход (например «Сегодня»)
  slide(dir,300,()=>{cur=target?new Date(target):monthAt(dir)});
}
$('prev').onclick=()=>goPeriod(-1);
$('next').onclick=()=>goPeriod(1);
$('todayBtn').onclick=()=>{
  const t=new Date();t.setDate(1);t.setHours(0,0,0,0);
  const dir=Math.sign(t-cur);if(!dir)return;
  goMonth(dir,t);
};

// свайп: календарь следует за пальцем
let drag=null;
vp.addEventListener('pointerdown',e=>{
  if(e.pointerType==='mouse'||busy)return;
  drag={id:e.pointerId,x:e.clientX,y:e.clientY,on:false,dx:0,raf:0,pts:[]};
});
vp.addEventListener('pointermove',e=>{
  const d=drag;if(!d||e.pointerId!==d.id)return;
  const dx=e.clientX-d.x,dy=e.clientY-d.y;
  if(!d.on){
    if(Math.abs(dx)>8&&Math.abs(dx)>Math.abs(dy)*1.2){
      d.on=true;d.x=e.clientX;track.style.transition='none';
      try{vp.setPointerCapture(e.pointerId)}catch{}
    }else{if(Math.abs(dy)>10)drag=null;return}
  }
  d.dx=e.clientX-d.x;
  const now=performance.now();d.pts.push([now,e.clientX]);
  while(d.pts.length>2&&now-d.pts[0][0]>100)d.pts.shift();
  if(!d.raf)d.raf=requestAnimationFrame(()=>{d.raf=0;track.style.transform=`translate3d(calc(-100% + ${d.dx}px),0,0)`});
});
function endDrag(e,cancel){
  const d=drag;if(!d||e.pointerId!==d.id)return;
  drag=null;cancelAnimationFrame(d.raf);
  if(!d.on)return;
  track.style.transform=`translate3d(calc(-100% + ${d.dx}px),0,0)`;void track.offsetWidth;   // фиксируем текущую позицию
  const w=vp.clientWidth,p=d.pts,dt=p.length>1?p[p.length-1][0]-p[0][0]:0;
  const v=dt>0?(p[p.length-1][1]-p[0][1])/dt:0;                      // px/мс
  const go=!cancel&&d.dx&&(Math.abs(d.dx)>w*.25||(Math.abs(v)>.35&&Math.sign(v)===Math.sign(d.dx)));
  if(go){
    const dir=d.dx<0?1:-1,left=w-Math.abs(d.dx);
    const ms=Math.max(140,Math.min(320,left/Math.max(Math.abs(v),.8)));
    slide(dir,ms,()=>{cur=monthAt(dir)});
  }else slide(0,240);
}
vp.addEventListener('pointerup',e=>endDrag(e,false));
vp.addEventListener('pointercancel',e=>endDrag(e,true));
