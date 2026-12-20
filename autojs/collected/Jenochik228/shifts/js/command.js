/* Мои смены: строка «скажи, что поставить»: разбор фразы на 8 языках (категория, даты, время, дни недели), выбор дней и постановка смены. Файлы подключаются подряд в index.html, общие переменные и функции у них общие. */
/* ---------- слова, которые понимает строка ---------- */
const CMD_ALIAS={
  d:/днев|день|\bдни\b|денн|\bday|\bden\b|denn|\btag\b|nappal|\bdní\b/,
  n:/ночн|ночь|ноч|night|\bnoc|noč|nacht|éjsz|\béj\b|нічн|ніч/,
  o:/выходн|вихідн|\boff\b|voln|\bfrei|szabadnap|pihen|wolne|\bwol/,
  v:/отпуск|відпуст|dovol|vacat|urlaub|szabads|urlop/,
  s:/больнич|лікарн|ošetř|nemoc|\bsick|krank|beteg|chorob/,
  pg:/paragraf|параграф/,
  ot:/nadč|nadc|надчас|сверхур|надур|overtime|überst|túlór|nadgodz/
};
// просто «смена» без названия категории
const CMD_SHIFT=/смен|змін|смін|směn|zmian|zmien|schicht|shift|műszak|muszak/;
const CMD_TODAY=/сегодня|сьогодні|\btoday|dnes\b|dziś|dzis|heute|\bma\b/;
const CMD_TOMORROW=/послезавтра|післязавтра|pozajtra|pozítří|pojutrze|übermorgen|day after tomorrow|holnapután|завтра|\btomorrow|zajtra|zítra|jutro|morgen|holnap/;
const CMD_AFTER=/послезавтра|післязавтра|pozajtra|pozítří|pojutrze|übermorgen|day after tomorrow|holnapután/;
const CMD_YESTERDAY=/вчера|вчора|\byesterday|včera|wczoraj|gestern|tegnap/;
// дни недели: 0 = понедельник … 6 = воскресенье
const CMD_WD=[
  /(?:^|[^\p{L}])(?:понедельн|понеділ|pondel|pondě|poniedział|montag|monday|hétf|hetf|пн(?![\p{L}])|mon(?![\p{L}]))/u,
  /(?:^|[^\p{L}])(?:вторник|вівтор|utor|úter|uter|wtorek|dienstag|tuesday|kedd|вт(?![\p{L}])|tue(?![\p{L}]))/u,
  /(?:^|[^\p{L}])(?:сред|серед|streda|středa|stred|środ|srod|mittwoch|wednesday|szerd|ср(?![\p{L}])|wed(?![\p{L}]))/u,
  /(?:^|[^\p{L}])(?:четверг|четвер|štvrt|stvrt|čtvrt|ctvrt|czwart|donnerstag|thursday|csütörtök|csutortok|чт(?![\p{L}])|thu(?![\p{L}]))/u,
  /(?:^|[^\p{L}])(?:пятниц|п[’'ʼ]ятниц|piatok|pátek|patek|piątek|piatek|freitag|friday|péntek|pentek|пт(?![\p{L}])|fri(?![\p{L}]))/u,
  /(?:^|[^\p{L}])(?:суббот|субот|sobot|samstag|sonnabend|saturday|szombat|сб(?![\p{L}])|sat(?![\p{L}]))/u,
  /(?:^|[^\p{L}])(?:воскресен|неділ|nedeľ|nedel|neděl|niedziel|sonntag|sunday|vasárnap|vasarnap|вс(?![\p{L}])|нд(?![\p{L}])|sun(?![\p{L}]))/u
];
// месяцы (разные падежи и языки): число с названием месяца → дата
const CMD_MON=[
  /январ|січн|január|janu[aá]ra?|leden|ledn|stycz|januar|january|\bjan\b/u,
  /феврал|лют|február|február|únor|unor|lut(?![\p{L}])|februar|february|\bfeb\b/u,
  /март|берез|marec|marca|březen|brezen|března|marz|marc|märz|march|\bmar\b|március/u,
  /апрел|квіт|apríl|aprí|duben|dubn|kwiet|april|\bapr\b|április/u,
  /(?:^|[^\p{L}])ма[йя]|трав|máj|maj|květ|kvet|kwie?t?|(?:^|[^\p{L}])mai(?![\p{L}])|\bmay\b|május/u,
  /июн|черв|jún|jun[ei]|červen(?!ec)|cerven(?!ec)|czerw|\bjuni\b|\bjune\b|június/u,
  /июл|лип|júl|jul[iy]|červenec|cervenec|lipc|\bjuli\b|\bjuly\b|július/u,
  /август|серп|august|srpen|srpn|sierp|augusztus/u,
  /сентябр|верес|september|septemb|září|zari|wrze|szeptember/u,
  /октябр|жовт|október|októb|říjen|rijen|října|rijna|paźdz|pazdz|oktober|october|\boct\b/u,
  /ноябр|листопад|november|novemb|listopad/u,
  /декабр|груд|december|decemb|prosin|grud/u
];
const hmOf=(h,m)=>`${String(h).padStart(2,'0')}:${String(m||0).padStart(2,'0')}`;
const timeOk=(h,m)=>h>=0&&h<=24&&(m||0)>=0&&(m||0)<60&&!(h===24&&m>0);

/* ---------- разбор фразы ---------- */
// слова «очисти / удали / убери» и «все»
const CMD_CLEAR=/очист|удал|убер|убр[аи]|сотр|сброс|видал|прибер|скас|clear|delet|remove|erase|wipe|vymaž|vymaz|zmaž|zmaz|odstr|smaž|smaz|usu[nń]|wyczy|skasuj|lösch|losch|entfern|töröl|torol/;
const CMD_ALL=/(?:^|[^\p{L}])(?:все|всё|усі|всі|all|alle|vše|vsetk|všetk|vsech|všech|minden|wszystk)/u;
const hasShift=k=>{const e=S.days[k];return!!(e&&(e.t&&type(e.t)||e.busy||(e.ov&&Object.keys(e.ov).length)))};
function cmdParse(raw,clear=false){
  let s=' '+String(raw||'').toLowerCase().replace(/[–—]/g,'-')+' ';
  // венгерское «8-tól 18-ig» → «8-18»
  s=s.replace(/(\d{1,2}(?::\d{2})?)\s*-?\s*t[óőo]l\s+(\d{1,2}(?::\d{2})?)\s*-?\s*ig/g,'$1-$2');
  const now=new Date(),today=new Date(now.getFullYear(),now.getMonth(),now.getDate());
  const bd=VIEW==='month'?cur:now;
  let by=bd.getFullYear(),bm=bd.getMonth();
  // 1. категория
  let t=null;
  const order=S.types.slice().sort((a,b)=>(b.overlay?1:0)-(a.overlay?1:0));   // nadčas проверяем первым
  for(const x of clear?[]:order){
    const al=CMD_ALIAS[x.key];
    if(al&&al.test(s)){t=x;break}
    if(!al){const nmv=nm(x).toLowerCase(),stem=nmv.slice(0,Math.max(3,nmv.length-2));if(stem&&s.includes(stem)){t=x;break}}
  }
  const generic=CMD_SHIFT.test(s);
  let hours=null;
  const hd=s.match(/(\d+[.,]\d+)\s*(?:ч\b|час|h\b|hod|hrs?\b|std|stund|óra|godz)/);
  if(hd){hours=parseFloat(hd[1].replace(',','.'));s=s.replace(hd[0],' ')}
  // 2. конкретные даты: 10.10, 10/10, 10.10.2026 и диапазоны «10.10-15.10»
  const keys=[];
  const addKey=(y,m,d)=>{const dt=new Date(y,m-1,d);if(dt.getFullYear()===y&&dt.getMonth()===m-1&&dt.getDate()===d){const k=fmt(dt);if(!keys.includes(k))keys.push(k)}};
  const yr=v=>v?(v.length===2?2000+ +v:+v):by;
  const D='(\\d{1,2})[./](\\d{1,2})(?:[./](\\d{2,4}))?';
  let rr=s.match(new RegExp(D+'\\s*(?:-|по|до|to|bis|ig|do|till)\\s*'+D));
  if(rr&&+rr[2]>=1&&+rr[2]<=12&&+rr[5]>=1&&+rr[5]<=12){
    const a=new Date(yr(rr[3]),+rr[2]-1,+rr[1]),b=new Date(yr(rr[6]),+rr[5]-1,+rr[4]);
    for(let d=new Date(a),n=0;d<=b&&n<62;d.setDate(d.getDate()+1),n++)addKey(d.getFullYear(),d.getMonth()+1,d.getDate());
    s=s.replace(rr[0],' ');
  }
  const dre=new RegExp(D,'g');let dm;const dateTxt=[];
  while((dm=dre.exec(s))){const dd=+dm[1],mm=+dm[2];if(mm>=1&&mm<=12&&dd>=1&&dd<=31){addKey(yr(dm[3]),mm,dd);dateTxt.push(dm[0])}}
  dateTxt.forEach(x=>{s=s.replace(x,' ')});
  // 3. месяц словами: «10 октября», «október 10.»
  let monIdx=-1;
  for(let i=0;i<12;i++)if(CMD_MON[i].test(s)){monIdx=i;break}
  const wdSet=[];
  CMD_WD.forEach((re,i)=>{if(re.test(s))wdSet.push(i)});
  const explicitDate=keys.length>0||monIdx>=0||wdSet.length>0;
  // 4. время: «с 8 до 18», «8:00-18:00»
  let times=null;
  const T='(\\d{1,2})(?::(\\d{2}))?';
  const tre=new RegExp('(?:(?:з|с|от|від|from|od|von|ab|da)\\s*)?'+T+'\\s*(-|по|до|to|bis|ig|do|till)\\s*'+T+'(?:\\s*(ч\\b|час|год|hod|h\\b|uhr|óra|godz))?');
  const tm=clear?null:s.match(tre);
  if(tm){
    const h1=+tm[1],m1=tm[2]===undefined?0:+tm[2],h2=+tm[4],m2=tm[5]===undefined?0:+tm[5];
    const colon=tm[2]!==undefined||tm[5]!==undefined,unit=!!tm[6];
    const wrap=h2<=h1&&!(h1===h2&&m1===m2)||h2===0;     // 22–6: через полночь
    const namedOnly=t&&!generic;                          // «ночные с 12 по 16» — это дни, а не часы
    let isTime=colon||unit||wrap||explicitDate||generic||!t;
    if(namedOnly&&!colon&&!unit&&!wrap&&!explicitDate)isTime=false;
    if(isTime&&timeOk(h1,m1)&&timeOk(h2,m2)){times={s:hmOf(h1%24,m1),e:hmOf(h2%24,m2)};s=s.replace(tm[0],' ')}
  }
  // 5. часы nadčas: «3 часа»
  const hm=hours===null&&s.match(/(\d+(?:[.,]\d+)?)\s*(?:ч\b|час|h\b|hod|hrs?\b|std|stund|óra|godz)/);
  if(hm){hours=parseFloat(hm[1].replace(',','.'));s=s.replace(hm[0],' ')}
  // 6. остальные числа — дни месяца
  const tgtY=by,tgtM=monIdx>=0?monIdx:bm;
  const dim=new Date(tgtY,tgtM+1,0).getDate();
  let nums=[];
  const r=s.match(/(\d{1,2})\s*(?:-|по|до|to|bis|ig|do|till)\s*(\d{1,2})/);
  if(r&&+r[1]<=+r[2])for(let i=+r[1];i<=Math.min(dim,+r[2]);i++)nums.push(i);
  else nums=[...new Set((s.match(/\b\d{1,2}\b/g)||[]).map(Number).filter(n=>n>=1&&n<=dim))];
  nums.forEach(d=>addKey(tgtY,tgtM+1,d));
  // 7. сегодня, завтра, послезавтра, вчера
  const rel=n=>{const d=new Date(today.getFullYear(),today.getMonth(),today.getDate()+n);addKey(d.getFullYear(),d.getMonth()+1,d.getDate())};
  if(CMD_AFTER.test(s))rel(2);
  else if(CMD_TOMORROW.test(s))rel(1);
  else if(CMD_YESTERDAY.test(s))rel(-1);
  else if(CMD_TODAY.test(s)&&!keys.length)rel(0);
  // 8. категория по времени, если названа только «смена» или время
  if(clear){
    const needPick=keys.length===0;
    let pre=[];
    if(needPick&&wdSet.length){for(let d=1;d<=dim;d++){const dt=new Date(tgtY,tgtM,d);if(wdSet.includes((dt.getDay()+6)%7)&&hasShift(fmt(dt)))pre.push(fmt(dt))}}
    return{clear:true,t:{color:'#ef4444'},keys:keys.filter(hasShift),needPick,pre,wd:wdSet.length>0,pm:{y:tgtY,m:tgtM}};
  }
  if(!t){
    if(!times&&!generic)return null;
    const sh=times?toMin(times.s):600,en=times?toMin(times.e):0;
    const night=times?(en<=sh||sh>=18*60||sh<6*60):false;
    t=S.types.find(x=>x.key===(night?'n':'d')&&!x.overlay)||S.types.find(x=>isWork(x));
    if(!t)return null;
  }
  if(t.overlay){
    if(times&&!(hours>0)){const d=(toMin(times.e)-toMin(times.s)+1440)%1440;hours=Math.round(d/60*100)/100}
    if(!(hours>0))hours=+t.hours||2;
  }else if(!isWork(t))times=null;     // отпуск, выходной и т. п. времени не имеют
  // 9. нет даты — покажем дни месяца на выбор (дни недели заранее отмечаем)
  const needPick=keys.length===0;
  let pre=[];
  if(needPick&&wdSet.length){
    for(let d=1;d<=dim;d++){const dt=new Date(tgtY,tgtM,d);if(wdSet.includes((dt.getDay()+6)%7))pre.push(fmt(dt))}
  }
  return{t,keys,hours,times,needPick,pre,pm:{y:tgtY,m:tgtM}};
}

/* ---------- предпросмотр и выбор дней ---------- */
let cmdPend=null;
function cmdSync(){const g=$('cmdGo');if(g)g.disabled=!$('cin').value.trim()}
$('cin').addEventListener('input',cmdSync);
const cmdLabel=p=>`${nm(p.t)}${p.times?` ${p.times.s}–${p.times.e}`:''}${p.t.overlay&&p.hours?` +${nf(p.hours)} ${tr('h')}`:''}`;
function cmdPickHtml(p){
  const y=p.pm.y,m=p.pm.m,first=new Date(y,m,1),lead=(first.getDay()+6)%7,dim=new Date(y,m+1,0).getDate(),tk=fmt(new Date());
  const head=Array.from({length:7},(_,i)=>`<i class="wk">${new Date(2024,0,1+i).toLocaleDateString(LOC[LANG],{weekday:'short'})}</i>`).join('');
  let g='';for(let i=0;i<lead;i++)g+='<i></i>';
  for(let d=1;d<=dim;d++){
    const k=fmt(new Date(y,m,d)),e=S.days[k],ex=e&&e.t&&type(e.t);
    g+=`<button type="button" class="cd${p.sel.has(k)?' on':''}${k===tk?' tk':''}"${p.clear&&!hasShift(k)?' disabled':''} data-cd="${k}" style="--c:${p.t.color};--i:${lead+d-1}">${d}${ex?`<u style="background:${ex.color}"></u>`:''}</button>`;
  }
  return`<div class="cdh"><button type="button" data-cdm="-1" aria-label="${esc(tr('prev'))}">${ico('chevL',16)}</button><span class="cdm">${first.toLocaleDateString(LOC[LANG],{month:'long',year:'numeric'})}</span><button type="button" data-cdm="1" aria-label="${esc(tr('next'))}">${ico('chevR',16)}</button></div><div class="cdg">${head}${g}</div>`;
}
// dir: 0 — окно только что открыто (дни «выскакивают» по очереди), ±1 — листаем месяц (сетка уезжает в сторону листания)
let cmdAnimT=0;
function cmdRender(dir=0){
  const p=cmdPend;if(!p)return;
  const n=p.needPick?p.sel.size:p.keys.length;
  p.title=p.clear?(p.needPick?tr('cmdClrPick'):tr('cmdClrTitle',{n:p.keys.length})):p.needPick?tr('cmdPick',{c:cmdLabel(p)}):tr('cmdTitle',{c:cmdLabel(p),n:p.keys.length});
  $('cmdTitle').textContent=p.title;
  const box=$('cmdChips');
  box.className=p.needPick?'cc pick':'cc';
  box.innerHTML=p.needPick?cmdPickHtml(p):p.keys.map((k,i)=>`<span style="--c:${p.t.color};--i:${i}">${parse(k).toLocaleDateString(LOC[LANG],{day:'numeric',month:'short'})}</span>`).join('');
  if(!reduceMotion()){
    const g=box.querySelector('.cdg')||box;
    if(dir===0)g.classList.add('pop');
    else{g.classList.add(dir>0?'sl-next':'sl-prev');const m=box.querySelector('.cdm');if(m){m.classList.remove('chg');void m.offsetWidth;m.classList.add('chg')}}
    clearTimeout(cmdAnimT);cmdAnimT=setTimeout(()=>{box.querySelectorAll('.pop,.sl-next,.sl-prev').forEach(x=>x.classList.remove('pop','sl-next','sl-prev'))},900);
  }
  cmdCount(false);
}
// PRO: насколько вырастет «на руки», если поставить выбранное (записи дней — те же, что запишет «Поставить»)
function cmdWorth(p){
  if(p.clear||typeof earnOn!=='function'||!earnOn())return 0;
  const keys=p.needPick?[...p.sel]:p.keys;if(!keys.length)return 0;
  const ch={};
  for(const k of keys){
    if(p.t.overlay){const x={...(S.days[k]||{})};x.ov={...(x.ov||{}),[p.t.id]:p.hours};ch[k]=x}
    else ch[k]=dayWith(k,p.t,p.times);
  }
  return Math.round(payWhatIf(ch));
}
// счётчик на кнопке «Поставить (N)»: при каждом выборе слегка «подпрыгивает»
function cmdCount(bump=true){
  const p=cmdPend;if(!p)return;
  const n=p.needPick?p.sel.size:p.keys.length,ok=$('cmdOk');
  const lbl=tr(p.clear?'cmdClrOk':'cmdOk');
  ok.textContent=p.needPick?`${lbl} (${n})`:lbl;
  const w=cmdWorth(p);$('cmdTitle').textContent=w>0?p.title.replace(/:?\s*$/,` (≈ +${w} €):`):p.title;   // PRO: прибавка «на руки» за выбранные дни
  ok.disabled=!n;
  if(bump&&!reduceMotion()){ok.classList.remove('bump');void ok.offsetWidth;ok.classList.add('bump')}
}
$('cmd').addEventListener('submit',e=>{
  e.preventDefault();
  const raw=$('cin').value,low=' '+raw.toLowerCase()+' ',isClr=CMD_CLEAR.test(low);
  const p=cmdParse(raw,isClr);
  if(!p){toast(tr('cmdUnk'),false);return}
  if(isClr&&p.needPick&&p.wd&&p.pre.length&&!CMD_ALL.test(low))p.keys=[];     // «очисти пятницу» — пятницы месяца отмечены в календаре
  if(isClr&&p.needPick&&CMD_ALL.test(low)){     // «очисти все смены» — весь месяц, «все пятницы» — только пятницы
    p.needPick=false;p.keys=p.wd?p.pre.slice():[];
    if(!p.wd)for(let d=1,n=new Date(p.pm.y,p.pm.m+1,0).getDate();d<=n;d++){const k=fmt(new Date(p.pm.y,p.pm.m,d));if(hasShift(k))p.keys.push(k)}
  }
  if(isClr&&!p.needPick&&!p.keys.length){toast(tr('cmdNone'),false);return}
  p.sel=new Set(p.pre);cmdPend=p;
  clearTimeout(cmdCloseT);
  const pv=$('cmdPrev');pv.classList.remove('out');pv.classList.toggle('clr',!!p.clear);pv.hidden=false;
  cmdRender(0);
  if(!reduceMotion()){pv.classList.remove('in');void pv.offsetWidth;pv.classList.add('in');setTimeout(()=>pv.classList.remove('in'),480)}
});
let cmdCloseT=0;
function cmdClose(){
  cmdPend=null;
  const pv=$('cmdPrev');
  if(reduceMotion()||pv.hidden){pv.hidden=true;return}
  pv.classList.remove('in');pv.classList.add('out');   // плавно уезжает вниз и гаснет
  clearTimeout(cmdCloseT);cmdCloseT=setTimeout(()=>{pv.hidden=true;pv.classList.remove('out')},210);
}
$('cmdNo').onclick=cmdClose;
$('cmdChips').addEventListener('click',e=>{
  const p=cmdPend;if(!p||!p.needPick)return;
  const b=e.target.closest('button');if(!b)return;
  if(b.dataset.cd){const k=b.dataset.cd;if(p.sel.has(k))p.sel.delete(k);else p.sel.add(k);b.classList.toggle('on',p.sel.has(k));cmdCount();return}
  if(b.dataset.cdm){const d=+b.dataset.cdm,o=new Date(p.pm.y,p.pm.m+d,1);p.pm={y:o.getFullYear(),m:o.getMonth()};cmdRender(d)}
});
// ставим смену: у обычной категории — со временем из фразы, у nadčas — часы и начало
$('cmdOk').onclick=()=>{
  const p=cmdPend;if(!p)return;
  const keys=(p.needPick?[...p.sel]:p.keys).sort();
  if(!keys.length)return;
  snap();
  if(p.clear){
    for(const k of keys){const x=S.days[k];if(!x)continue;for(const f of['t','auto','s','e','ok','busy','ov','ovp','ovr','ovs'])delete x[f];cleanup(k)}
    $('cin').value='';cmdSync();cmdClose();done(tr('shiftCleared'));return;
  }
  for(const k of keys){
    const x=S.days[k]||{};
    if(p.t.overlay){x.ov=x.ov||{};x.ov[p.t.id]=p.hours;if(p.times){x.ovs=x.ovs||{};x.ovs[p.t.id]=p.times.s}}
    else{
      x.t=p.t.id;delete x.auto;delete x.busy;delete x.ok;
      if(p.times){x.s=p.times.s;x.e=p.times.e}else{delete x.s;delete x.e}
      if(isBrig()&&k<fmt(new Date()))x.ok=1;
    }
    S.days[k]=x;
  }
  $('cin').value='';cmdSync();cmdClose();
  done(tr('shiftChanged'));
};
