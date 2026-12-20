/* Мои смены: Зарплата (Словакия) и разбор ответа нейросети по расчётным листам. Файлы подключаются подряд в index.html, общие переменные и функции у них общие. */
/* ---------- зарплата (Словакия) ---------- */
// Два типа оплаты: почасовая и оклад в месяц (hrubá mzda). Надбавки — в €/ч или в % от часовой ставки.
// Значения по умолчанию взяты из листов бригадника (июнь–август 2026, сходятся до цента): взносы 4 % + 3 % с базы «брутто − 200 €» (вниз),
// налог 19 % от «брутто − взносы». Вычет 200 € может быть не у всех фирм, поэтому есть «Настроить по расчётному листу».
const fx=n=>(Math.round(n*100)/100).toFixed(2).replace('.',',');
const trunc2=n=>Math.floor(n*100+1e-6)/100;
const NCZD=497.23;   // nezdaniteľná časť základu dane na mesiac, 2026 (на листе — «Daňov. -497,23»)
function payDefaults(mode,v,ptype='hourly'){
  const E=x=>({v:x,unit:'€'});
  const c={mode,payType:ptype,rate:ptype==='hourly'?v:0,base:ptype==='monthly'?v:0,dayH:8,fund:{},otPct:0,vacH:8,pgH:4,avgNem:0,avgNah:0,nem1:25,nem2:55,calib:1,official:{},childBonus:0,avgBy:{},avgNemUnit:'day',netAdd:{},rules:{otMode:'marked',otPremBase:'rate',otBasePaid:true,absencePay:'avg'}};
  return mode==='student'
    ?{...c,prem:{night:E(0),sat:E(2.63),sun:E(0),hol:E(0)},contrib:[['Starobné poistenie',4],['Invalidné poistenie',3]],deduct:200,taxRate:19,taxFree:0}
    :{...c,otPct:25,prem:{night:E(1.05),sat:E(2.63),sun:E(5.26),hol:E(5.26)},
      contrib:[['Zdravotné poistenie',4],['Nemocenské poistenie',1.4],['Starobné poistenie',4],['Invalidné poistenie',3],['Poistenie v nezamestnanosti',1]],
      deduct:0,taxRate:15,taxFree:NCZD};
}
// приводит настройки старого формата к новому
function payFix(P){
  P.payType=P.payType||'hourly';P.base=+P.base||0;P.dayH=+P.dayH||8;P.fund=P.fund||{};P.official=P.official||{};P.bonus=P.bonus||[];P.bonus.forEach(b=>{if(b.lose===undefined)b.lose=/omo/i.test(b.n||'')});P.extra=P.extra||{};P.avgBy=P.avgBy||{};P.netAdd=P.netAdd||{};
  // правила фирмы (их определяет расчётный лист): как считается nadčas и чем оплачиваются отпуск и Paragraf
  P.rules=Object.assign({otMode:'marked',otPremBase:'rate',otBasePaid:true,absencePay:'avg'},P.rules||{});
  // priemer na nemoc на листе — это € в ДЕНЬ (например 30,6666). Раньше он хранился как €/ч: переводим один раз
  if(P.avgNemUnit!=='day'){if(+P.avgNem)P.avgNem=Math.round(P.avgNem*(+P.vacH||8)*10000)/10000;P.avgNemUnit='day'}
  for(const k of ['night','sat','sun','hol']){const x=P.prem[k];if(typeof x==='number')P.prem[k]={v:x,unit:'€'}}
  // Разбор листа до версии 4.23 не видел у бригадника nezdaniteľnú časť и подгонял ставку налога под один месяц (выходило, например, 9,34 %).
  // «Некруглая» ставка при нулевой необлагаемой части — след этой ошибки (с зарплаты удерживают ровно 19 %): один раз исправляем на 19 % и 497,23 €
  if(!P.taxFix){P.taxFix=1;if(P.mode==='student'&&!(+P.taxFree>0)&&+P.taxRate>0&&![15,19,25].includes(+P.taxRate)){P.taxRate=19;P.taxFree=NCZD}}
  return P;
}
// priemer меняется от месяца к месяцу: берём значение этого месяца, иначе ближайшего предыдущего, иначе общее
function avgFor(ym,P){
  const by=P.avgBy||{},keys=Object.keys(by).sort();
  // каждое поле (nah, nem) ищет своё значение независимо: сначала этот месяц, потом ближайший предыдущий
  const pick=fld=>{let r=null;for(const k of keys){if(k>ym)break;if(+(by[k]&&by[k][fld]))r=k}return r};
  const kn=pick('nah'),km=pick('nem');
  const nah=kn?+by[kn].nah:+P.avgNah||0,nem=km?+by[km].nem:+P.avgNem||0;
  const from=[kn,km].filter(k=>k&&k!==ym).sort().pop()||null;
  return{nah,nem,from};
}
// фонд рабочего времени месяца: будни без праздников × часов в дне (можно задать вручную, как «Fond prac. doby» на листе)
function fundHours(ym,P){
  if(+P.fund[ym])return +P.fund[ym];
  const[y,m]=ym.split('-').map(Number),n=new Date(y,m,0).getDate(),hol=holidaysFor('SK',y);let d=0;
  for(let i=1;i<=n;i++){const dt=new Date(y,m-1,i),w=dt.getDay();if(w>0&&w<6&&!hol[fmt(dt)])d++}
  return d*P.dayH;
}
// часы смены по группам: обычные, ночные (22:00–06:00), суббота, воскресенье, праздник (с учётом вычета обеда)
function bands(k,e,t){
  const x=times(e,t),net=dayHours(e,t),date=parse(k);
  const fl=[0,1].map(i=>{const d=new Date(date.getFullYear(),date.getMonth(),date.getDate()+i);
    return{hol:!!holidaysFor('SK',d.getFullYear())[fmt(d)],sat:d.getDay()===6,sun:d.getDay()===0}});
  const out={base:net,night:0,sat:0,sun:0,hol:0};
  if(!x){const f=fl[0];if(f.hol)out.hol=net;else if(f.sat)out.sat=net;else if(f.sun)out.sun=net;return out}
  const s=toMin(x[0]);let en=toMin(x[1]);if(en<=s)en+=1440;
  const f=en>s?net/((en-s)/60):0;
  const ov=(a,b)=>Math.max(0,Math.min(b,en)-Math.max(a,s))/60*f;
  out.night=ov(0,360)+ov(1320,1800)+ov(2760,3240);
  [0,1].forEach(i=>{const m=ov(i*1440,(i+1)*1440);if(fl[i].hol)out.hol+=m;else if(fl[i].sat)out.sat+=m;else if(fl[i].sun)out.sun+=m});
  return out;
}
// какой по счёту день подряд идёт больничный (для оплаты фирмой первых 10 дней)
function pnIndex(k){
  let n=1;const d=parse(k);
  for(;;){d.setDate(d.getDate()-1);const e=S.days[fmt(d)],t=e&&e.t&&type(e.t);if(t&&t.key==='s')n++;else return n}
}
function payCalc(ym,P,upTo){
  payFix(P);
  const C={shifts:0,hours:0,night:0,sat:0,sun:0,hol:0,ot:0,otMarked:0,vacDays:0,pgH:0,pgDays:0,pnDays:0,pnAll:0,pnRaw:0};
  const monthly=P.payType==='monthly',st=P.mode==='student';
  C.fund=monthly?fundHours(ym,P):0;
  C.hr=monthly?(C.fund?P.base/C.fund:0):P.rate;                 // часовая ставка (для оклада — оклад ÷ фонд часов)
  const av=avgFor(ym,P),avgNah=av.nah||C.hr,avgNemDay=av.nem||C.hr*P.vacH;   // priemer na nemoc — € за день
  const R=P.rules,absRate=R.absencePay==='rate'?C.hr:avgNah,otRate=R.otPremBase==='avg'?avgNah:C.hr;
  for(const[k,e]of Object.entries(S.days)){
    if(!k.startsWith(ym)||(upTo&&k>upTo))continue;
    const t=e.t&&type(e.t);
    if(t&&!t.overlay){
      if(isWork(t)){const b=bands(k,e,t);C.shifts++;C.hours+=b.base;C.night+=b.night;C.sat+=b.sat;C.sun+=b.sun;C.hol+=b.hol}
      else if(t.key==='v')C.vacDays++;
      else if(t.key==='pg'){C.pgDays++;C.pgH+=dayHours(e,t)||P.pgH}
      else if(t.key==='s'){C.pnAll++;const n=pnIndex(k);if(n<=10){C.pnDays++;C.pnRaw+=avgNemDay*(n<=3?P.nem1:P.nem2)/100}}
    }
    for(const v of Object.values(e.ov||{}))C.otMarked+=+v||0;
  }
  // оклад уменьшается на часы отсутствия (отпуск, Paragraf, PN); их оплата идёт отдельными строками
  C.absH=monthly?C.vacDays*P.vacH+C.pgH+C.pnAll*P.vacH:0;
  C.basePay=monthly?r2(P.base*(C.fund?Math.max(0,1-C.absH/C.fund):1)):r2(C.hours*P.rate);
  // надбавки фирма округляет вниз (по листу за июнь: 15,5 ч × 2,63 = 40,765 → 40,76)
  const pa=(h,pr)=>trunc2(h*(pr.unit==='%'?C.hr*pr.v/100:pr.v));
  C.prem={night:pa(C.night,P.prem.night),sat:pa(C.sat,P.prem.sat),sun:pa(C.sun,P.prem.sun),hol:pa(C.hol,P.prem.hol)};
  // nadčas: либо автоматически, как у фирм с фондом часов (отработано + оплаченное отсутствие − фонд; отметки «nadčas» тоже идут в отработанные),
  // либо по отметкам в календаре. Оплата: часы × ставка (если платится отдельно) + доплата (процент от priemer или от ставки: решает лист)
  const otAuto=monthly&&!st&&R.otMode==='fund';
  if(otAuto){
    const worked=C.hours+C.otMarked,paidAbs=C.vacDays*P.vacH+C.pgH;
    C.ot=Math.max(0,r2(worked+paidAbs-C.fund));
  }else C.ot=C.otMarked;
  C.otPay=r2(C.ot*((R.otBasePaid||otAuto)?C.hr:0)+C.ot*otRate*P.otPct/100);
  C.vacPay=st?0:r2(C.vacDays*P.vacH*absRate);
  C.pgPay=st?0:r2(C.pgH*absRate);
  C.pnPay=st?0:r2(C.pnRaw);
  // бонусы: фиксированная сумма, % от оклада (оплаты за часы), € за час, € за смену; плюс разовая премия месяца. Входят в брутто.
  // бонус с отметкой «пропадает при PN / Paragraf» не начисляется целиком, если в месяце есть хотя бы один такой день
  const absent=!st&&(C.pnAll>0||C.pgDays>0);
  C.bonuses=P.bonus.map(b=>{
    const v=+b.v||0;
    const a=b.u==='%'?C.basePay*v/100:b.u==='€/h'?C.hours*v:b.u==='€/s'?C.shifts*v:v;
    const lost=!!b.lose&&absent;
    return{n:b.n||'',u:b.u||'€',v,a:lost?0:r2(a),lost,was:r2(a)};
  });
  C.extra=r2(+P.extra[ym]||0);
  C.bonusTot=r2(C.bonuses.reduce((a,b)=>a+b.a,0)+C.extra);
  C.gross=r2(C.basePay+C.prem.night+C.prem.sat+C.prem.sun+C.prem.hol+C.otPay+C.vacPay+C.pgPay+C.pnPay+C.bonusTot);
  const base=Math.max(0,C.gross-P.deduct);
  C.contribs=P.contrib.map(([n,p])=>[n,p,trunc2(base*p/100)]);
  C.cTot=r2(C.contribs.reduce((a,c)=>a+c[2],0));
  C.tax=r2(Math.max(0,Math.round(Math.max(0,C.gross-C.cTot-P.taxFree)*P.taxRate)/100-P.childBonus));
  C.net0=r2(C.gross-C.cTot-C.tax);
  C.net=r2(C.net0*P.calib);
  C.netAdd=r2(+P.netAdd[ym]||0);C.payout=r2(C.net+C.netAdd);   // сверх чистой: питание, возвраты (идут мимо налогов)
  return C;
}
// Сколько «на руки» приходится на каждый день месяца. Чистая сумма месяца делится между днями по их доле в начислениях
// (часы × ставка, доплаты за ночь и выходные, nadčas, оплата отсутствий), поэтому дни в сумме дают ровно месяц:
// налог, взносы и фиксированные бонусы распределены по дням, а не «висят» на каком-то одном.
function payDays(ym,P){
  const C=payCalc(ym,P),W={},st=P.mode==='student',R=P.rules;let tot=0;
  const av=avgFor(ym,P),avgNah=av.nah||C.hr,avgNemDay=av.nem||C.hr*P.vacH;
  const absRate=R.absencePay==='rate'?C.hr:avgNah,otRate=R.otPremBase==='avg'?avgNah:C.hr;
  const pr=(h,p)=>h*(p.unit==='%'?C.hr*p.v/100:p.v);
  for(const[k,e]of Object.entries(S.days)){
    if(!k.startsWith(ym))continue;
    const t=e.t&&type(e.t);let w=0,ot=0;
    if(t&&!t.overlay){
      if(isWork(t)){const b=bands(k,e,t);w+=b.base*C.hr+pr(b.night,P.prem.night)+pr(b.sat,P.prem.sat)+pr(b.sun,P.prem.sun)+pr(b.hol,P.prem.hol)}
      else if(!st&&t.key==='v')w+=P.vacH*absRate;
      else if(!st&&t.key==='pg')w+=(dayHours(e,t)||P.pgH)*absRate;
      else if(!st&&t.key==='s'){const n=pnIndex(k);if(n<=10)w+=avgNemDay*(n<=3?P.nem1:P.nem2)/100}
    }
    for(const v of Object.values(e.ov||{}))ot+=+v||0;
    w+=ot*(C.hr+otRate*P.otPct/100);
    if(w>0){W[k]=w;tot+=w}
  }
  const net={};
  for(const k in W)net[k]=C.net*W[k]/tot;
  return{C,net};
}
// «на руки» за отрезок дат включительно (ключи YYYY-MM-DD); отрезок может захватывать два месяца
function payRange(from,to){
  const P=S.pay,by={};let sum=0;
  for(const d=parse(from),end=parse(to);d<=end;d.setDate(d.getDate()+1)){
    const k=fmt(d),ym=k.slice(0,7);
    sum+=(by[ym]||(by[ym]=payDays(ym,P).net))[k]||0;
  }
  return sum;
}
// «Что если»: насколько изменится «на руки», если дни поменять так, как в changes ({ключ дня: новая запись или null}).
// Считается честно — вся месячная зарплата до и после, с налогом и взносами, — поэтому ответ равен реальной прибавке.
function payWhatIf(changes){
  const P=S.pay,keys=Object.keys(changes),months=[...new Set(keys.map(k=>k.slice(0,7)))];
  const net=()=>months.reduce((a,ym)=>a+payCalc(ym,P).net,0);
  const before=net(),saved={};
  for(const k of keys){saved[k]=S.days[k];if(changes[k])S.days[k]=changes[k];else delete S.days[k]}
  try{return net()-before}
  finally{for(const k of keys){if(saved[k]===undefined)delete S.days[k];else S.days[k]=saved[k]}}
}
// день с основной категорией t вместо нынешней (заметка, эмодзи и nadčas дня сохраняются); times — своё время смены
function dayWith(k,t,times){
  const x={...(S.days[k]||{}),t:t.id};delete x.auto;delete x.busy;delete x.ok;delete x.s;delete x.e;
  if(times){x.s=times.s;x.e=times.e}
  return x;
}
function dayWithout(k){const x={...(S.days[k]||{})};for(const f of['t','auto','s','e','ok','busy'])delete x[f];return Object.keys(x).length?x:null}
// Проверка листа: на сколько «на руки» с листа расходится с расчётом и на что это похоже.
// Сравниваем разницу с суммами отдельных строк расчёта (в пересчёте на «на руки»): совпала — вероятно, эта строка не оплачена или оплачена лишняя.
function payCheckExplain(ym,actual){
  const P=S.pay,C=payCalc(ym,P),diff=r2(actual-C.net),k=C.gross>0?C.net/C.gross:0.75;
  const res={diff,calc:C.net,like:[],hours:null};
  if(Math.abs(diff)<=1)return res;
  const parts=[['payNight',C.prem.night],['paySat',C.prem.sat],['paySun',C.prem.sun],['payHol',C.prem.hol],['Nadčas',C.otPay],
    ['payVac',C.vacPay],['payPg',C.pgPay],['payPn',C.pnPay],['payExtra',C.extra],...C.bonuses.map(b=>['='+(b.n||tr('payBonus')),b.a])];
  const want=Math.abs(diff);
  for(const[name,gross]of parts){
    const v=r2((gross||0)*k);
    if(v>0&&Math.abs(v-want)<=Math.max(1,want*0.05))res.like.push({n:name.startsWith('=')?name.slice(1):name==='Nadčas'?name:tr(name),v});
  }
  if(C.hr>0)res.hours=Math.round(want/(C.hr*k)*2)/2;   // столько часов по вашей ставке — с точностью до получаса
  return res;
}
// по числам с расчётного листа находит вычет из базы взносов, общий процент взносов и ставку налога
function learnFromSlip(g,b,o,t,nc,P){
  const out={};
  if(!(g>0))return out;
  const base=b>0?b:g;
  out.deduct=Math.max(0,r2(g-base));
  if(o>0){
    const rate=o/base*100,cur=P.contrib.reduce((a,c)=>a+c[1],0);
    out.contribRate=Math.round(rate*100)/100;out.keepContrib=Math.abs(rate-cur)<0.06;
  }
  const free=nc>0?nc:P.taxFree;if(nc>0)out.taxFree=nc;
  if(t>0){
    const taxable=g-(o>0?o:0)-free;
    if(taxable>0){const r=t/taxable*100,std=[15,19,25].find(x=>Math.abs(r-x)<0.4);out.taxRate=std??Math.round(r*100)/100}
  }
  return out;
}

// какая подсказка относится к какому полю (по пути в настройках)
const HINTS={rate:'hRate',base:'hBase',dayH:'hDayH',otPct:'hOtPct',taxRate:'hTaxRate',deduct:'hDeduct',taxFree:'hTaxFree',childBonus:'hChild',
  vacH:'hVacH',pgH:'hPgH',avgNah:'hAvgNah',avgNem:'hAvgNem',nem1:'hNem',nem2:'hNem','prem.night':'hNight','prem.sat':'hSat','prem.sun':'hSun','prem.hol':'hHol'};
const hintKey=path=>HINTS[path]||(path.startsWith('avgBy.')?(path.endsWith('.nah')?'hAvgNah':'hAvgNem'):null)||HINTS[path.split('.').slice(0,2).join('.')]||
  (path.startsWith('fund.')?'hFund':path.startsWith('official.')?'hOfficial':path.startsWith('extra.')?'hExtra':path.startsWith('contrib.')?'hContrib':null);
const tipBtn=k=>k?`<button type="button" class="tip" data-tip="${k}" aria-label="${esc(tr('hintTitle'))}">i</button>`:'';
function closeTip(){
  document.querySelectorAll('#payBody .tipbox').forEach(x=>x.remove());
  document.querySelectorAll('#payBody .tip.on').forEach(x=>x.classList.remove('on'));
}
// Нажали «i» — под полем выскакивает подсказка; повторное нажатие или другая «i» её закрывает.
function toggleTip(btn){
  const host=btn.closest('label.f')||btn.closest('.muted')||btn.parentElement;
  const open=document.querySelector('#payBody .tipbox');
  const same=open&&open.dataset.for===btn.dataset.tip&&open.previousElementSibling===host;
  closeTip();
  if(same)return;
  const box=document.createElement('div');
  box.className='tipbox';box.dataset.for=btn.dataset.tip;
  const t=document.createElement('b');t.textContent=tr('hintTitle');
  const s=document.createElement('span');s.textContent=tr(btn.dataset.tip);
  box.append(t,s);
  host.insertAdjacentElement('afterend',box);
  btn.classList.add('on');
  box.scrollIntoView({block:'nearest',behavior:reduceMotion()?'auto':'smooth'});
}
let payStep=null,payDraft={},payOpen=false,payProposal=null;
const payOpenSet=new Set();
/* ---------- настройка зарплаты по расчётным листам ---------- */
// Листы разбирает нейросеть на сервере (js/ai-auto.js, папка server/): промпт живёт только там.
// Здесь — разбор её ответа: что предложить в настройки и как сверить с числами листа.
let aiText='',aiProp=null,aiErr='';
let chkActual=0;   // «на руки» с листа, введённое в «Сверке с листом» за открытый месяц
// итог сверки: совпало или нет, на что похоже расхождение; ниже — вопрос к нейросети (js/ai-auto.js)
function chkResHtml(){
  if(!(chkActual>0))return'';
  const R=payCheckExplain(monthKey(),chkActual),d=fx(Math.abs(R.diff));
  if(Math.abs(R.diff)<=1)return`<div class="okline">${ico('check',16)} ${tr('chkOk',{d:fx(R.diff)})}</div>`;
  let h=`<div class="warnline">${ico('alert',16)} <b>${tr(R.diff<0?'chkLess':'chkMore',{d})}</b>`;
  if(R.like.length)h+=`<br>${tr('chkLike',{w:R.like.map(x=>esc(x.n)+' ('+fx(x.v)+' €)').join(', ')})}`;
  else if(R.hours)h+=`<br>${tr('chkHours',{h:nf(R.hours)})}`;
  h+=`<br><span class="muted">${tr(R.diff<0?'chkLessHint':'chkMoreHint')}</span></div>`;
  return h+(typeof chkAiHtml==='function'?chkAiHtml():'');
}
// из ответа нейросети достаём JSON, даже если вокруг есть слова и ```
function aiExtract(text){
  const s=String(text||'').replace(/[“”„]/g,'"').replace(/[‘’]/g,"'");
  const a=s.indexOf('{'),b=s.lastIndexOf('}');
  if(a<0||b<=a)return null;
  const j=s.slice(a,b+1);
  try{return JSON.parse(j)}catch{}
  try{return JSON.parse(j.replace(/\/\/.*$/gm,'').replace(/,\s*([}\]])/g,'$1'))}catch{return null}
}
const aiNum=v=>{
  if(v===null||v===undefined||v==='')return null;
  const x=typeof v==='number'?v:parseFloat(String(v).replace(/[\s€]/g,'').replace(',','.'));
  return Number.isFinite(x)?x:null;
};
// ответ нейросети → предложение настроек и проверка по числам листа
function aiProposal(o){
  if(!o||typeof o!=='object')return{error:'aiErrParse'};
  const gross=aiNum(o.gross),net=aiNum(o.net);
  if(!(gross>0))return{error:'aiErrGross'};
  const P0=S.pay&&S.pay.mode!=='none'?S.pay:null;
  const mode=o.mode==='student'||o.mode==='regular'?o.mode:(P0?P0.mode:(payDraft&&payDraft.mode)||(ROLE==='student'?'student':'regular'));
  const payType=o.payType==='monthly'?'monthly':'hourly',st=mode==='student';
  const hours=aiNum(o.hoursWorked),official=aiNum(o.official),baseWage=aiNum(o.baseWage);
  let rate=aiNum(o.rate),base=aiNum(o.base);
  if(payType==='hourly'&&!(rate>0)&&baseWage>0){const h=official>0?official:hours;if(h>0)rate=r2(baseWage/h)}
  if(payType==='monthly'&&!(base>0)&&baseWage>0)base=baseWage;
  const clamp=(x,lo,hi)=>x===null||x<lo||x>hi?null:x;
  rate=clamp(rate,0.01,500);base=clamp(base,1,100000);
  const dayH=clamp(aiNum(o.dayHours),1,24);
  const pm=o.premiums&&typeof o.premiums==='object'?o.premiums:{};
  const perH=k=>{const x=pm[k];if(!x||typeof x!=='object')return{v:null,amount:0,hours:null,baseAmount:null};const a=aiNum(x.amount),hh=aiNum(x.hours);return{v:a>0&&hh>0?clamp(r2(a/hh),0.01,500):null,amount:a>0?a:0,hours:hh,baseAmount:aiNum(x.baseAmount)}};
  const prem={night:perH('night'),sat:perH('sat'),sun:perH('sun'),hol:perH('holiday')};
  const ot=perH('overtime');
  // отсутствия: отпуск, Paragraf, больничный
  const ab=o.absence&&typeof o.absence==='object'?o.absence:{};
  const abx=k=>{const x=ab[k];if(!x||typeof x!=='object')return{amount:0,hours:null,days:null};const a=aiNum(x.amount);return{amount:a>0?a:0,hours:aiNum(x.hours),days:aiNum(x.days)}};
  const vac=abx('vacation'),pgf=abx('paragraf'),sick=abx('sick');
  const vacH=!st&&vac.hours>0&&vac.days>0?clamp(r2(vac.hours/vac.days),1,24):null;
  const pgH=!st&&pgf.hours>0&&pgf.days>0?clamp(r2(pgf.hours/pgf.days),0.5,24):null;
  // priemer: pre náhrady — € за час, na nemoc — € за день (если лист даёт за час, переводим по часам в дне)
  const avgIn=st?null:clamp(aiNum(o.avgNah),0.01,500);
  let nemIn=st?null:clamp(aiNum(o.avgNem),0.01,5000);
  if(nemIn&&o.avgNemUnit==='hour')nemIn=clamp(r2(nemIn*(vacH||dayH||8)),0.01,5000);
  // правила фирмы определяем по числам листа
  const fundIn=!st&&payType==='monthly'?clamp(aiNum(o.fundHours),1,400):null;
  const hr=payType==='hourly'?rate:(base&&fundIn?base/fundIn:(base&&dayH?base/((dayH||8)*21):null));
  const absH=(aiNum(o.paidAbsenceHours)>0?aiNum(o.paidAbsenceHours):0)||((vac.hours>0?vac.hours:0)+(pgf.hours>0?pgf.hours:0));
  let rules=null,otPct=null;
  if(!st){
    let otMode='marked';
    // nadčas по фонду: отработано + оплаченное отсутствие − фонд = часы nadčas на листе
    if(payType==='monthly'&&fundIn&&hours>0&&ot.hours>0&&Math.abs(hours+absH-fundIn-ot.hours)<=0.26)otMode='fund';
    // доплата за nadčas: от priemer или от часовой ставки — берём вариант, где процент получается «круглее»
    let otPremBase='rate';
    if(ot.v){
      const pa=avgIn?ot.v/avgIn*100:null,pr=hr?ot.v/hr*100:null;
      const dist=x=>x===null?9e9:Math.abs(x-Math.round(x/5)*5);
      if(pa!==null&&(pr===null||dist(pa)<=dist(pr))){otPremBase='avg';otPct=Math.round(pa)}
      else if(pr!==null){otPct=Math.round(pr)}
    }
    // отпуск и Paragraf: по priemer или по обычной ставке
    let absencePay=avgIn?'avg':'rate';
    const tryAbs=x=>{if(!(x.amount>0&&x.hours>0))return null;const r=x.amount/x.hours;if(avgIn&&Math.abs(r-avgIn)/avgIn<0.03)return'avg';if(hr&&Math.abs(r-hr)/hr<0.03)return'rate';return null};
    absencePay=tryAbs(pgf)||tryAbs(vac)||absencePay;
    rules={otMode,otPremBase,otBasePaid:!(ot.baseAmount===0),absencePay};
  }
  // взносы, налог, вычет: тот же разбор, что и в «Настроить по расчётному листу»
  const cb=aiNum(o.contribBase)>0?aiNum(o.contribBase):0;
  const list=Array.isArray(o.contributions)?o.contributions.map(c=>({n:String((c&&c.name)||'Odvody').slice(0,40),a:aiNum(c&&c.amount)})).filter(c=>c.a>0):[];
  const ctotRaw=aiNum(o.contribTotal),ctot=ctotRaw>0?ctotRaw:list.reduce((s,c)=>s+c.a,0);
  // nezdaniteľná časť бывает и у бригадников (если подписано vyhlásenie): на листе «Úprava zákl. dane – Daňov. -497,23»
  const tax=aiNum(o.tax),taxFreeIn=aiNum(o.taxFree);
  // нули из шаблона ответа нейросеть оставляет, когда не нашла блок на фото: если «на руки» заметно меньше брутто, а взносы и налог нулевые, это «не нашла», а не «вычетов нет»
  const dedMissing=ctotRaw===0&&!list.length&&(tax===0||tax===null)&&net>0&&gross-net>1;
  const noContrib=ctotRaw===0&&!list.length&&!dedMissing;      // на листе явно нет взносов (например, студент в пределах лимита)
  // необлагаемую часть берём только с листа (или 0), не из прежних настроек: они могли быть от другого режима
  const PL={...(P0||payDefaults(mode,1)),taxFree:0};
  let L=learnFromSlip(gross,cb,ctot,tax||0,taxFreeIn||0,PL);
  // нейросеть не нашла nezdaniteľnú časť, и ставка вышла «некруглой» (например 9,34 %): пробуем стандартную часть месяца —
  // если с ней ставка становится 15/19/25 %, значит она на листе и была. Иначе ставка подгоняется под один месяц и врёт в остальных
  if(tax>0&&!(taxFreeIn>0)&&L.taxRate!==undefined&&![15,19,25].includes(L.taxRate)){const L2=learnFromSlip(gross,cb,ctot,tax,NCZD,PL);if([15,19,25].includes(L2.taxRate))L=L2}
  const eff=L.deduct!==undefined?L.deduct:0;
  const cbase=cb>0?cb:Math.max(0,gross-eff);
  let contrib=null;
  if(noContrib)contrib=[];
  else if(list.length&&cbase>0)contrib=list.map(c=>[c.n,r2(c.a/cbase*100)]);
  else if(ctot>0&&cbase>0)contrib=[['Odvody',L.contribRate]];
  const taxRate=dedMissing?null:tax===0?0:(L.taxRate!==undefined?L.taxRate:null);
  const childBonus=st?null:(aiNum(o.childBonus)>0?aiNum(o.childBonus):null);
  // ставка сошлась без необлагаемой части — значит её нет (0); налога на листе нет — по нему не узнать, оставляем как было
  const taxFree=taxFreeIn>0?taxFreeIn:L.taxFree!==undefined?L.taxFree:tax>0&&L.taxRate!==undefined?0:null;
  const ym=/^\d{4}-\d{2}$/.test(String(o.month||''))?o.month:monthKey();
  // надбавки к брутто: «за час», «за смену» и «в процентах» считаются сами каждый месяц, фиксированные можно сделать постоянными
  const notes=[];
  let bonusItems=(Array.isArray(o.bonuses)?o.bonuses:[]).map(b=>{
    const a=aiNum(b&&b.amount);if(!(a>0))return null;
    const n=String((b&&b.name)||'').slice(0,40)||'Bonus',q=aiNum(b&&b.quantity),bs=b&&b.basis;
    if(bs==='per_hour'&&q>0)return{n,u:'€/h',v:r2(a/q),amount:a,rec:true,auto:true};
    if(bs==='per_shift'&&q>0)return{n,u:'€/s',v:r2(a/q),amount:a,rec:true,auto:true};
    if(bs==='percent'&&baseWage>0)return{n,u:'%',v:r2(a/baseWage*100),amount:a,rec:true,auto:true};
    return{n,u:'€',v:a,amount:a,rec:b.recurring===true,auto:false};   // recurring: бонус был и на других листах (разбор по трём листам)
  }).filter(Boolean);
  const bonusAllSum=r2(bonusItems.reduce((s,b)=>s+b.amount,0));   // для сверки с брутто учитываем все строки листа
  if(st&&bonusItems.some(b=>!b.auto)){notes.push(tr('aiStudentBonus'));bonusItems=bonusItems.filter(b=>b.auto)}
  if(!st&&bonusItems.some(b=>!b.auto))notes.push(tr('aiBonusNote',{m:ym}));
  const netAdd=r2((Array.isArray(o.netAdditions)?o.netAdditions:[]).map(x=>aiNum(x&&x.amount)).filter(a=>a>0).reduce((s,a)=>s+a,0));
  // проверка 1: «на руки» по найденным настройкам против листа
  const dd=eff,cTot2=(contrib||[]).reduce((s,[,p])=>s+trunc2(Math.max(0,gross-dd)*p/100),0);
  const tfree=taxFree||0,taxCalc=r2(Math.max(0,Math.round(Math.max(0,gross-cTot2-tfree)*(taxRate??0))/100-(childBonus||0)));
  const netCalc=r2(gross-cTot2-taxCalc);
  const check={net:net>0&&!dedMissing?{calc:netCalc,slip:net,diff:r2(netCalc-net)}:null,dedMissing:dedMissing?r2(gross-net):0};
  // проверка 2: сумма строк листа против брутто
  const prSum=['night','sat','sun','hol'].reduce((s,k)=>s+prem[k].amount,0)+ot.amount+(ot.baseAmount>0?ot.baseAmount:0)+vac.amount+pgf.amount+sick.amount;
  if(baseWage>0)check.sum={calc:r2(baseWage+prSum+bonusAllSum),gross,diff:r2(baseWage+prSum+bonusAllSum-gross)};
  return{mode,payType,rate,base,dayH,prem:{night:prem.night.v,sat:prem.sat.v,sun:prem.sun.v,hol:prem.hol.v},otPct,rules,fund:fundIn,vacH,pgH,
    deduct:L.deduct!==undefined?L.deduct:null,contrib,taxRate,taxFree,childBonus,
    official:st&&payType==='hourly'&&official>0?official:null,
    avgNah:avgIn,avgNem:nemIn,bonusItems,netAdd:netAdd>0?netAdd:null,payout:aiNum(o.payout),
    ym,notes,check,net,gross};
}
function aiAnalyze(text){
  aiErr='';aiProp=null;
  const o=aiExtract(text);
  if(!o){aiErr='aiErrParse';return}
  const r=aiProposal(o);
  if(r.error){aiErr=r.error;return}
  aiProp=r;
}
function aiPreviewHtml(p){
  const H=tr('h'),pc=n=>String(n).replace('.',','),row=(l,v,cls='')=>`<div class="pr ${cls}"><span>${l}</span><b>${v}</b></div>`;
  const cur_=S.pay&&S.pay.mode!=='none'?S.pay.mode:null;
  let h=`<div class="sec"><h3>${tr('aiFound')}</h3>`;
  h+=row(tr('payWizTitle'),p.mode==='student'?tr('payModeStudent'):tr('payModeRegular'));
  if(cur_&&cur_!==p.mode)h+=`<div class="warnline">${tr('aiModeChange',{m:p.mode==='student'?tr('payModeStudent'):tr('payModeRegular')})}</div>`;
  h+=row(tr('payTypeLbl'),p.payType==='monthly'?tr('payTypeMonthly'):tr('payTypeHourly'));
  if(p.payType==='hourly'&&p.rate)h+=row(tr('payRate'),`${fx(p.rate)} €/${H}`);
  if(p.payType==='monthly'&&p.base)h+=row(tr('payBase'),`${fx(p.base)} €`);
  if(p.payType==='monthly'&&p.dayH)h+=row(tr('payDayH'),String(p.dayH));
  if(p.fund)h+=row(`${tr('payFund')} · ${p.ym}`,`${pc(p.fund)} ${H}`);
  [['night','payNight'],['sat','paySat'],['sun','paySun'],['hol','payHol']].forEach(([k,l])=>{if(p.prem[k])h+=row(tr(l),`${fx(p.prem[k])} €/${H}`)});
  if(p.otPct!==null)h+=row(tr('payOtPct'),`${p.otPct} %`);
  if(p.rules){   // как считает именно эта фирма
    h+=`<div class="muted" style="margin-top:10px">${tr('aiRulesFound')}</div>`;
    if(p.payType==='monthly')h+=row(tr('payOtMode'),p.rules.otMode==='fund'?tr('payOtModeF'):tr('payOtModeM'));
    if(p.otPct!==null)h+=row(tr('payOtBaseL'),p.rules.otPremBase==='avg'?tr('payOtBaseA'):tr('payOtBaseR'));
    h+=row(tr('payAbsPay'),p.rules.absencePay==='avg'?tr('payAbsA'):tr('payAbsR'));
    if(p.vacH)h+=row(tr('payVacH'),pc(p.vacH));
    if(p.pgH)h+=row(tr('payPgH'),pc(p.pgH));
  }
  if(p.deduct!==null)h+=row(tr('payDeduct'),`${fx(p.deduct)} €`);
  if(p.contrib)p.contrib.forEach(([n,pct])=>{h+=row(esc(n),`${pc(pct)} %`)});
  if(p.contrib&&!p.contrib.length)h+=row(tr('payContribRates'),'0 %');
  if(p.taxRate!==null)h+=row(tr('payTaxRate'),`${pc(p.taxRate)} %`);
  if(p.taxFree)h+=row(tr('payTaxFree'),`${fx(p.taxFree)} €`);
  if(p.childBonus)h+=row(tr('payChild'),`${fx(p.childBonus)} €`);
  if(p.official)h+=row(`${tr('payOfficial')}, ${H} · ${p.ym}`,pc(p.official));
  if(p.avgNah)h+=row(`${tr('payAvgNah')} · ${p.ym}`,pc(p.avgNah));
  if(p.avgNem)h+=row(`${tr('payAvgNem')} · ${p.ym}`,pc(p.avgNem));
  (p.bonusItems||[]).forEach((b,i)=>{
    h+=row(esc(b.n),b.auto?`${pc(b.v)} ${b.u==='€/h'?'€/'+H:b.u==='€/s'?'€/'+tr('shiftsWord'):'%'}`:`${fx(b.amount)} €`);
    if(!b.auto)h+=`<label class="aibon"><input type="checkbox" data-aibonus="${i}" ${b.rec?'checked':''}> ${tr('aiBonusEvery')}</label>`;
  });
  if(p.netAdd)h+=row(`${tr('payNetAdd')} · ${p.ym}`,`${fx(p.netAdd)} €`);
  p.notes.forEach(n=>{h+=`<div class="muted" style="margin-top:6px">${esc(n)}</div>`});
  // сверка с листом
  const c=p.check;
  if(c.dedMissing)h+=`<div class="warnline">${ico('alert',16)} ${tr('aiDedMissing',{d:fx(c.dedMissing)})}</div>`;
  if(c.net){
    h+=Math.abs(c.net.diff)<=0.02
      ?`<div class="okline">${ico('check',16)} ${tr('aiNetOk',{a:fx(c.net.calc),b:fx(c.net.slip)})}</div>`
      :`<div class="warnline">${ico('alert',16)} ${tr('aiNetDiff',{a:fx(c.net.calc),b:fx(c.net.slip),d:fx(Math.abs(c.net.diff))})}</div>`;
  }
  if(c.sum&&Math.abs(c.sum.diff)>0.05)h+=`<div class="warnline">${ico('alert',16)} ${tr('aiSumDiff',{a:fx(c.sum.calc),b:fx(c.sum.gross)})}</div>`;
  h+=`<div class="row" style="margin-top:10px"><button class="primary" data-aiapply>${tr('aiApply')}</button></div></div>`;
  return h;
}
function aiBlock(){
  const auto=typeof aiAutoHtml==='function'?aiAutoHtml():'';
  return`${auto||`<div class="muted">${tr('aiAutoLogin')}</div>`}
    ${aiErr?`<div class="warnline">${esc(tr(aiErr))}</div>`:''}${aiProp?aiPreviewHtml(aiProp):''}
    ${aiProp||aiErr?`<div class="row" style="margin-top:8px"><button class="ghost" data-aiclear>${tr('aiClear')}</button></div>`:''}`;
}
// применяем найденные настройки; всё, чего нет в ответе, остаётся как было
function applyAi(p){
  snap();
  const had=S.pay&&S.pay.mode!=='none'?payFix(S.pay):null;
  const P=had&&had.mode===p.mode&&!p.fresh?had:payDefaults(p.mode,p.payType==='monthly'?(p.base||1):(p.rate||1),p.payType);
  P.payType=p.payType;
  if(p.payType==='hourly'&&p.rate)P.rate=p.rate;
  if(p.payType==='monthly'&&p.base)P.base=p.base;
  if(p.dayH)P.dayH=p.dayH;
  for(const k of ['night','sat','sun','hol'])if(p.prem[k])P.prem[k]={v:p.prem[k],unit:'€'};
  if(p.otPct!==null)P.otPct=p.otPct;
  if(p.deduct!==null)P.deduct=p.deduct;
  if(p.contrib)P.contrib=p.contrib;
  if(p.taxRate!==null)P.taxRate=p.taxRate;
  if(p.taxFree!==null)P.taxFree=p.taxFree;
  if(p.childBonus!==null)P.childBonus=p.childBonus;
  if(p.avgNah)P.avgNah=p.avgNah;
  if(p.avgNem)P.avgNem=p.avgNem;
  if(p.vacH)P.vacH=p.vacH;
  if(p.pgH)P.pgH=p.pgH;
  payFix(P);
  // смена работы: правила и надбавки берутся с чистого листа, а записи по прошлым месяцам (фонд, priemer, разовые выплаты) остаются
  if(p.fresh&&had)for(const k of ['fund','avgBy','official','extra','netAdd'])if(had[k])P[k]={...had[k],...P[k]};
  if(p.rules)P.rules={...P.rules,...p.rules};          // правила именно этой фирмы
  if(p.fund)P.fund[p.ym]=p.fund;
  if(p.avgNah||p.avgNem)P.avgBy[p.ym]={...(P.avgBy[p.ym]||{}),...(p.avgNah?{nah:p.avgNah}:{}),...(p.avgNem?{nem:p.avgNem}:{})};   // priemer запоминается именно за месяц листа
  if(p.official)P.official[p.ym]=p.official;
  // надбавки: «за час / за смену / в %» — постоянные; фиксированные — по выбору «каждый месяц» или только этот месяц
  let once=0;
  (p.bonusItems||[]).forEach(b=>{
    if(b.rec||b.auto){const ex=P.bonus.find(x=>(x.n||'')===b.n);if(ex){ex.v=b.v;ex.u=b.u}else P.bonus.push({n:b.n,v:b.v,u:b.u,lose:/omo/i.test(b.n||'')})}
    else once+=b.amount;
  });
  if(once>0)P.extra[p.ym]=r2(once);
  if(p.netAdd)P.netAdd[p.ym]=p.netAdd;
  P.calib=1;
  S.pay=P;setRole(P.mode);
  aiText='';aiProp=null;aiErr='';
  payStep=null;payOpenSet.add('basic');payOpenSet.add('tax');payOpenSet.add('prem');
  done(tr('aiApplied'));renderPay();
}
function openPay(step){
  if(!paidOn()){if($('payDlg').open)closeDlg($('payDlg'));openSub();return}   // зарплата — платная функция
  payStep=step||(S.pay&&S.pay.mode!=='none'&&(S.pay.rate||S.pay.base)?null:'mode');
  renderPay();if(!$('payDlg').open)openDlg($('payDlg'));
}
const renderPay=()=>$('payDlg').open?smooth(renderPayNow,$('payBody')):renderPayNow();
function renderPayNow(){
  const box=$('payBody');
  const head=t=>`<div class="dhead"><h2>${t}</h2><button class="icon ghost" data-close aria-label="${tr('close')}">${ico('x',18)}</button></div>`;
  if(payStep==='mode'){
    box.innerHTML=head(tr('payWizTitle'))+`
      <button class="payopt" data-pmode="student"><b>${ico('cap',20)} ${tr('payModeStudent')}</b><small>${tr('payModeStudentHint')}</small></button>
      <button class="payopt" data-pmode="regular"><b>${ico('brief',20)} ${tr('payModeRegular')}</b><small>${tr('payModeRegularHint')}</small></button>
      <button class="payopt skip" data-pmode="none"><b>${tr('payModeSkip')}</b></button>`;
    return;
  }
  if(payStep==='ai'){
    box.innerHTML=head(ico('bot',20)+' '+tr('aiTitle'))+aiBlock()+`<div class="foot"><button data-paiback>${tr('payBack')}</button></div>`;
    return;
  }
  if(payStep==='rate'){
    const monthly=payDraft.type==='monthly';
    box.innerHTML=head(tr('payRateTitle'))+`
      <div class="seg" id="ptype"><button data-ptype="hourly" class="${monthly?'':'on'}">${tr('payTypeHourly')}</button><button data-ptype="monthly" class="${monthly?'on':''}">${tr('payTypeMonthly')}</button></div>
      <div class="muted" id="payRateHint" style="margin-top:10px">${tr(monthly?'payBaseHint':'payRateHint')}</div>
      <label class="f"><span><span id="payRateLbl">${tr(monthly?'payBase':'payRate')}</span><button type="button" class="tip" id="payRateTip" data-tip="${monthly?'hBase':'hRate'}" aria-label="${esc(tr('hintTitle'))}">i</button></span><input type="number" id="payRateIn" step="0.01" min="0" inputmode="decimal" placeholder="${monthly?'1200':'6,50'}"></label>
      <button class="payopt" data-paiopen style="margin-top:14px"><b>${ico('bot',20)} ${tr('aiOrSetup')}</b><small>${tr('aiOrSetupHint')}</small></button>
      <div class="foot"><button data-pback>${tr('payBack')}</button><button class="primary" data-psave>${tr('payContinue')}</button></div>`;
    setTimeout(()=>{const i=$('payRateIn');if(i)i.focus()},60);
    return;
  }
  const P=payFix(S.pay),ym=monthKey(),C=payCalc(ym,P),st=P.mode==='student',H=tr('h'),monthly=P.payType==='monthly';
  const pc=n=>String(n).replace('.',',');
  const row=(l,sub,v,cls='')=>`<div class="pr ${cls}"><span>${l}${sub?` <small>${sub}</small>`:''}</span><b>${v}</b></div>`;
  let r=monthly
    ?row(tr('payBaseLine'),`${fx(P.base)} €${C.absH?` − ${nf(C.absH)} ${H} / ${nf(C.fund)} ${H}`:` · ${tr('payFund')} ${nf(C.fund)} ${H}`}`,fx(C.basePay)+' €')
    :row(tr('payHoursPay'),`${nf(C.hours)} ${H} × ${fx(P.rate)}`,fx(C.basePay)+' €');
  [['night','payNight'],['sat','paySat'],['sun','paySun'],['hol','payHol']].forEach(([k,l])=>{
    const pr=P.prem[k];
    if(C.prem[k])r+=row(tr(l),`${nf(C[k])} ${H} × ${pr.unit==='%'?pc(pr.v)+' % × '+fx(C.hr):fx(pr.v)}`,fx(C.prem[k])+' €');
  });
  if(C.otPay)r+=row('Nadčas',`${nf(C.ot)} ${H}${monthly&&!st?' · '+tr('payOtOver'):''}`,fx(C.otPay)+' €');
  if(C.vacPay)r+=row(tr('payVac'),`${C.vacDays} × ${P.vacH} ${H}`,fx(C.vacPay)+' €');
  if(C.pgPay)r+=row(tr('payPg'),`${nf(C.pgH)} ${H}`,fx(C.pgPay)+' €');
  if(C.pnPay)r+=row(tr('payPn'),`${C.pnDays} ${tr('daysShort')}`,fx(C.pnPay)+' €');
  C.bonuses.forEach(b=>{
    if(!b.a&&!b.lost)return;
    if(b.lost){r+=row(esc(b.n||tr('payBonus')),tr('payBonusLost'),'0,00 €');return}
    const sub=b.u==='%'?`${pc(b.v)} % × ${fx(C.basePay)}`:b.u==='€/h'?`${nf(C.hours)} ${H} × ${fx(b.v)}`:b.u==='€/s'?`${C.shifts} × ${fx(b.v)}`:'';
    r+=row(esc(b.n||tr('payBonus')),sub,fx(b.a)+' €');
  });
  if(C.extra)r+=row(tr('payExtra'),'',fx(C.extra)+' €');
  r+=row(tr('payGross'),'',fx(C.gross)+' €','tot');
  C.contribs.forEach(([n,p,a])=>{r+=row('− '+esc(n),pc(p)+' %',fx(a)+' €','neg')});
  r+=row('− '+tr('payTax'),pc(P.taxRate)+' %',fx(C.tax)+' €','neg');
  r+=row(tr('payNet'),P.calib!==1?tr('payCalib',{k:P.calib.toFixed(3)}):'',fx(C.net)+' €','tot');
  if(C.netAdd){r+=row(tr('payNetAdd'),'','+ '+fx(C.netAdd)+' €');r+=row(tr('payPayout'),'',fx(C.payout)+' €','tot')}
  const off=+P.official[ym]||0;
  let fc='';
  if(ym===fmt(new Date()).slice(0,7)&&!monthly){
    const Cn=payCalc(ym,P,fmt(new Date())),rest=r2(C.net-Cn.net);
    if(rest>0.005)fc=`<div class="fcast"><span>${tr('pfEarned')}<b>≈ ${fx(Cn.net)} €</b></span><span>${tr('pfRest')}<b>+ ${fx(rest)} €</b></span></div><div class="muted" style="margin:-2px 2px 10px">${tr('pfHint')}</div>`;
  }
  const split=st&&!monthly&&off?(()=>{const tot=C.basePay+C.otPay,a=r2(Math.min(off*P.rate,tot));return`<div class="muted" style="margin-top:6px">${tr('payOfficialSplit',{a:fx(a),b:fx(tot-a)})}</div>`})():'';
  const num=(label,path,val,step='0.01',ph='')=>`<label class="f"><span>${label}${tipBtn(hintKey(path))}</span><input type="number" step="${step}" inputmode="decimal" data-pf="${path}" value="${val}" placeholder="${ph}"></label>`;
  const sel=(label,path,opts,cur)=>`<label class="f"><span>${label}</span><select data-pf="${path}" data-str>${opts.map(([v,l])=>`<option value="${v}"${v===cur?' selected':''}>${l}</option>`).join('')}</select></label>`;
  const prem=(k,l)=>`<label class="f"><span>${tr(l)}${tipBtn(hintKey('prem.'+k))}</span><div class="row" style="flex-wrap:nowrap;gap:6px"><input type="number" step="0.01" inputmode="decimal" data-pf="prem.${k}.v" value="${P.prem[k].v}" style="min-width:0">
    <select data-pf="prem.${k}.u" data-str><option value="€"${P.prem[k].unit==='€'?' selected':''}>€/${H}</option><option value="%"${P.prem[k].unit==='%'?' selected':''}>%</option></select></div></label>`;
  // настройки сгруппированы: каждая группа раскрывается отдельно и помнит, открыта ли она
  const BU=[['€','payBU1'],['%','payBU2'],['€/h','payBU3'],['€/s','payBU4']];
  const grp=(k,t,c)=>`<details class="paydet" data-g="${k}" ${payOpenSet.has(k)?'open':''}><summary>${t}</summary>${c}</details>`;
  const g1=`<label class="f"><span>${tr('payTypeLbl')}${tipBtn('hTypeLbl')}</span><select data-pf="payType" data-str><option value="hourly"${monthly?'':' selected'}>${tr('payTypeHourly')}</option><option value="monthly"${monthly?' selected':''}>${tr('payTypeMonthly')}</option></select></label>
    <div class="pgrid">${monthly?num(tr('payBase'),'base',P.base)+num(tr('payDayH'),'dayH',P.dayH,'0.5')+num(`${tr('payFund')}, ${H} · ${monthLabel(cur)}`,'fund.'+ym,P.fund[ym]||'','1',nf(C.fund)):num(tr('payRate'),'rate',P.rate)}</div>`;
  const g2=`<div class="muted">${tr('payPremH')} — ${tr('payPremHint')}</div><div class="pgrid">${prem('night','payNight')}${prem('sat','paySat')}${prem('sun','paySun')}${prem('hol','payHol')}</div>
    ${st?'':`<div class="pgrid">${num(tr('payOtPct'),'otPct',P.otPct,'1')}</div>
    <div class="muted" style="margin-top:12px">${tr('payRules')}</div><div class="pgrid one">${monthly?sel(tr('payOtMode'),'rules.otMode',[['marked',tr('payOtModeM')],['fund',tr('payOtModeF')]],P.rules.otMode):''}${sel(tr('payOtBaseL'),'rules.otPremBase',[['rate',tr('payOtBaseR')],['avg',tr('payOtBaseA')]],P.rules.otPremBase)}${sel(tr('payAbsPay'),'rules.absencePay',[['avg',tr('payAbsA')],['rate',tr('payAbsR')]],P.rules.absencePay)}</div>`}`;
  let g3=`<div class="pgrid">${num(tr('payTaxRate'),'taxRate',P.taxRate,'0.5')}`;
  if(st&&!monthly)g3+=num(tr('payTaxFree'),'taxFree',P.taxFree)+num(tr('payDeduct'),'deduct',P.deduct)+num(`${tr('payOfficial')}, ${H}`,'official.'+ym,P.official[ym]||'','0.5');
  else if(st)g3+=num(tr('payTaxFree'),'taxFree',P.taxFree)+num(tr('payDeduct'),'deduct',P.deduct);
  else g3+=num(tr('payTaxFree'),'taxFree',P.taxFree)+num(tr('payChild'),'childBonus',P.childBonus)+num(tr('payDeduct'),'deduct',P.deduct);
  g3+=`</div><div class="muted" style="margin-top:12px">${tr('payContribRates')}</div><div class="pgrid">${P.contrib.map(([n,p],i)=>num(esc(n)+', %',`contrib.${i}.1`,p,'0.1')).join('')}</div>`;
  const avN=avgFor(ym,P);
  const g4=st?'':`<div class="pgrid">${num(tr('payVacH'),'vacH',P.vacH,'0.5')}${num(tr('payPgH'),'pgH',P.pgH,'0.5')}</div>
    <div class="muted" style="margin-top:12px">${tr('payAvgHint')}</div>
    <div class="pgrid">${num(`${tr('payAvgNah')} · ${monthLabel(cur)}`,'avgBy.'+ym+'.nah',(P.avgBy[ym]&&P.avgBy[ym].nah)||'','0.0001',avN.nah?String(avN.nah):fx(C.hr))}${num(`${tr('payAvgNem')} · ${monthLabel(cur)}`,'avgBy.'+ym+'.nem',(P.avgBy[ym]&&P.avgBy[ym].nem)||'','0.0001',avN.nem?String(avN.nem):fx(C.hr*P.vacH))}${num(tr('payNem1'),'nem1',P.nem1,'1')}${num(tr('payNem2'),'nem2',P.nem2,'1')}</div>
    ${avN.from?`<div class="muted" style="margin-top:6px">${tr('payAvgFrom',{m:monthLabel(new Date(+avN.from.slice(0,4),+avN.from.slice(5)-1,1))})}</div>`:''}`;
  const g5=`<div class="muted">${tr('payBonusHint')}${tipBtn('hBonus')}</div>`+
    P.bonus.map((b,i)=>`<div class="bonus"><input type="text" data-pf="bonus.${i}.n" data-str value="${esc(b.n||'')}" placeholder="${esc(tr('payBonusName'))}" maxlength="40">
      <input type="number" step="0.01" inputmode="decimal" data-pf="bonus.${i}.v" value="${b.v}">
      <select data-pf="bonus.${i}.u" data-str>${BU.map(([u,l])=>`<option value="${u}"${(b.u||'€')===u?' selected':''}>${tr(l)}</option>`).join('')}</select>
      <button class="icon danger" data-pbdel="${i}" aria-label="${tr('remove')}">${ico('x',18)}</button>
      <label class="aibon" style="flex:1 1 100%;margin:0"><input type="checkbox" data-pbl="${i}" ${b.lose?'checked':''}> ${tr('payBonusLose')}</label></div>`).join('')+
    `<div class="row" style="margin-top:8px"><button data-pbadd>+ ${tr('payBonusAdd')}</button></div>
     <div class="pgrid">${num(`${tr('payExtra')} · ${monthLabel(cur)}`,'extra.'+ym,P.extra[ym]||'')}${num(`${tr('payNetAdd')} · ${monthLabel(cur)}`,'netAdd.'+ym,P.netAdd[ym]||'')}</div>`;
  box.innerHTML=head(tr('payTitle'))+`
    <div class="paymon"><button class="icon" data-pm="-1" aria-label="${tr('prev')}">${ico('chevL',18)}</button><span>${monthLabel(cur)}</span><button class="icon" data-pm="1" aria-label="${tr('next')}">${ico('chevR',18)}</button></div>
    <div class="paybig"><small>${tr('payNet')}</small><b>≈ ${fx(C.net)} €</b></div>
    ${fc}<div>${r}</div>${split}
    ${st?`<div class="muted" style="margin-top:8px">${tr('payStudentNote')}</div>`:''}
    <div class="sec"><h3>${tr('payCheck')}</h3><div class="muted">${tr('payCheckHint')}${tipBtn('hActual')}</div>
      <div class="row" style="margin-top:8px"><input type="number" id="payActual" step="0.01" inputmode="decimal" placeholder="${fx(C.net0)}" value="${chkActual||''}" style="width:130px">
        <button data-pcheck>${tr('payCheckApply')}</button>${P.calib!==1?`<button class="ghost" data-pcalreset>${tr('payCalibReset')}</button>`:''}</div>
      <div id="payCheckRes" style="margin-top:6px">${chkResHtml()}</div></div>
    <div class="sec">${grp('ai',ico('bot',18)+' '+tr('aiTitle'),aiBlock())}</div>
    <div class="sec"><h3>${tr('paySettings')}</h3>${grp('basic',tr('payGrpBasic'),g1)}${grp('prem',tr('payGrpPrem'),g2)}${grp('tax',tr('payGrpTax'),g3)}${st?'':grp('leave',tr('payGrpLeave'),g4)}${grp('bonus',tr('payBonuses'),g5)}</div>
    <div class="muted" style="margin-top:12px">${tr('payFootnote')}</div>
    <div class="foot"><button data-pchange>${tr('payChange')}</button><button class="primary" data-close>${tr('done')}</button></div>`;
}
$('payBody').addEventListener('toggle',e=>{const g=e.target.dataset&&e.target.dataset.g;if(g){if(e.target.open)payOpenSet.add(g);else payOpenSet.delete(g)}},true);
$('payBody').addEventListener('click',e=>{
  const b=e.target.closest('button');if(!b)return;const d=b.dataset;
  if(b.classList.contains('tip')){toggleTip(b);return}
  if(d.aia){aiAutoAct(d.aia);return}
  if('aiclear' in d){aiText='';aiProp=null;aiErr='';renderPay();return}
  if('aiapply' in d){if(aiProp)applyAi(aiProp);return}
  if('paiopen' in d){payStep='ai';renderPay();return}
  if('paiback' in d){payStep=S.pay&&S.pay.mode!=='none'?null:'rate';renderPay();return}
  if(d.pmode){
    if(d.pmode==='none'){snap();S.pay={mode:'none'};save();render();closeDlg($('payDlg'));return}
    setRole(d.pmode);payDraft={mode:d.pmode,type:'hourly'};payStep='rate';renderPay();
  }
  else if(d.ptype){   // переключатель «почасовая / оклад» в мастере: меняем подписи, поле не сбрасываем
    payDraft.type=d.ptype;
    b.parentElement.querySelectorAll('button').forEach(o=>o.classList.toggle('on',o===b));
    const m=d.ptype==='monthly';
    $('payRateLbl').textContent=tr(m?'payBase':'payRate');$('payRateTip').dataset.tip=m?'hBase':'hRate';closeTip();$('payRateHint').textContent=tr(m?'payBaseHint':'payRateHint');
    $('payRateIn').placeholder=m?'1200':'6,50';
  }
  else if('pback' in d){payStep='mode';renderPay()}
  else if('psave' in d){
    const v=parseFloat(String($('payRateIn').value).replace(',','.'));
    if(!(v>0)){$('payRateIn').focus();return}
    snap();S.pay=payDefaults(payDraft.mode,v,payDraft.type);payStep=null;done(tr('paySaved'));renderPay();
  }
  else if(d.pm){cur.setMonth(cur.getMonth()+ +d.pm);chkActual=0;if(typeof chkReset==='function')chkReset();render();renderPay()}
  else if('pchange' in d){payStep='mode';renderPay()}
  else if('pcheck' in d){
    const a=parseFloat(String($('payActual').value).replace(',','.')),C=payCalc(monthKey(),S.pay);
    if(!(a>0)||!(C.net0>0))return;
    snap();S.pay.calib=Math.max(.5,Math.min(1.5,a/C.net0));done(tr('paySaved'));renderPay();
  }
  else if('pcalreset' in d){snap();S.pay.calib=1;done(tr('paySaved'));renderPay()}
  else if('pbadd' in d){snap();S.pay.bonus.push({n:'',v:0,u:'€'});payOpenSet.add('bonus');done(tr('paySaved'));renderPay()}
  else if(d.pbdel!==undefined){snap();S.pay.bonus.splice(+d.pbdel,1);payOpenSet.add('bonus');done(tr('paySaved'));renderPay()}
});
// разница с реальным листом считается на лету, пока вводите число
$('payBody').addEventListener('input',e=>{
  if(e.target.id!=='payActual')return;
  // сверка считается на лету, пока вводите число; поле при этом не перерисовывается и не теряет фокус
  const a=parseFloat(String(e.target.value).replace(',','.'));
  chkActual=a>0?a:0;if(typeof chkReset==='function')chkReset();
  $('payCheckRes').innerHTML=chkResHtml();
});
// настройки: путь в data-pf, например prem.sat.v или contrib.0.1
$('payBody').addEventListener('change',e=>{
  const t=e.target;
  if(t.dataset&&t.dataset.pbl!==undefined&&S.pay){snap();S.pay.bonus[+t.dataset.pbl].lose=t.checked;done(tr('paySaved'));renderPay();return}
  if(t.dataset&&t.dataset.aibonus!==undefined&&aiProp&&aiProp.bonusItems){aiProp.bonusItems[+t.dataset.aibonus].rec=t.checked;return}
  const pf=t.dataset.pf;if(!pf||!S.pay)return;
  const v=parseFloat(String(t.value).replace(',','.')),val=t.dataset.str!==undefined?t.value:(isNaN(v)?0:v);
  snap();
  const parts=pf.split('.');let o=S.pay;
  for(let i=0;i<parts.length-1;i++)o=o[parts[i]]??(o[parts[i]]={});
  const last=parts[parts.length-1];
  if((parts[0]==='official'||parts[0]==='fund'||parts[0]==='extra'||parts[0]==='avgBy'||parts[0]==='netAdd')&&!val)delete o[last];else o[last]=val;
  done(tr('paySaved'));renderPay();
});
// закрыли первое окно, ничего не выбрав — больше не спрашиваем (кнопка остаётся в меню)
$('payDlg').addEventListener('close',()=>{if(!S.pay){S.pay={mode:'none'};save()}payStep=null});
