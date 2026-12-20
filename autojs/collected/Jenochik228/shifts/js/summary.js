/* Мои смены: Сводка (карусель и шторка), ближайшая смена, карточка «Сегодня», флип-часы. Файлы подключаются подряд в index.html, общие переменные и функции у них общие. */
/* ---------- сводка: карусель справа внизу и шторка со всеми плитками ---------- */
// Правая карточка внизу сама листает: часы → зарплата → цель → отпуск → ваши элементы. Нажали — шторка со всеми плитками.
// В шторке плитки можно убирать (✎), добавлять свои («＋ Своё») и открывать их разделы.
// Вопрос «Всё по плану?» для бригадников показывается полосой над календарём.
const FAN_MAX=6;
const FAN_ICONS=['star','heart','flag','bell','calendar','clock','target','home','book','car','cart','gift','pin','users'];
const FAN_COLORS=['#4f6bff','#10b981','#f97316','#ec4899','#8b5cf6','#475569'];
const fanCfg=()=>{if(!S.fan||typeof S.fan!=='object')S.fan={};if(!Array.isArray(S.fan.hide))S.fan.hide=[];if(!Array.isArray(S.fan.items))S.fan.items=[];return S.fan};
const fanGroup=id=>id==='paysetup'?'pay':id==='goalsetup'?'goal':id;
const countTxt=date=>{
  if(!/^\d{4}-\d{2}-\d{2}$/.test(date||''))return'';
  const d=Math.round((parse(date)-parse(fmt(new Date())))/864e5);
  return d===0?tr('fanToday'):d>0?tr('fanDays',{n:d}):tr('fanAgo',{n:-d});
};
function payFanItem(){
  const P=S.pay;
  if(!paidOn())return{id:'paysetup',icon:'lock',color:'var(--accent)',label:tr('payTitle'),value:'PRO',act:'pay'};   // без подписки — замок, нажатие открывает окно подписки
  if(!P||P.mode==='none'||!(P.rate||P.base))return null;
  const C=payCalc(monthKey(),P);
  return{id:'pay',icon:'wallet',color:'var(--accent)',label:tr('payTitle'),value:`≈ ${Math.round(C.net)} €`,act:'pay'};
}
function goalFanItem(){
  if(!isBrig())return null;
  const s=goalState(monthKey());if(!s||s.nopay)return null;
  return{id:'goal',icon:'target',color:'#10b981',label:s.left>0?tr('goalLeft'):tr('goalReached'),value:s.left>0?`${nf(Math.round(s.left*10)/10)} ${goalUnit(s.u)}`:'✓',act:'goal'};
}
function fanItems(){
  const L=[],now=new Date(),cfg=fanCfg(),hm=d=>`${pad(d.getHours())}:${pad(d.getMinutes())}`;
  if(isBrig()){
    const p=pendingConfirm();cfmKey=p?p.k:null;
    if(p)L.push({id:'cfm',icon:'check',color:'#f59e0b',warn:true,label:tr('cfmEnded',{t:hm(p.b)}),value:tr('cfmAsk'),
      extra:`<span class="fi-btns"><button class="primary" data-fcok>${tr('cfmYes')}</button><button data-fcedit>${tr('cfmEdit')}</button></span>`});
  }else cfmKey=null;
  const nx=nextShift(now);
  if(nx){const live=nx.a<=now;L.push({id:'live',icon:'clock',color:nx.t.color,label:live?tr('cdEnds'):tr('cdStarts'),value:durTxt(live?nx.b-now:nx.a-now),act:'live'})}
  // если зарплата или цель ещё не настроены, пункт всё равно есть: нажали — открылась настройка
  L.push(payFanItem()||{id:'paysetup',icon:'wallet',color:'var(--accent)',label:tr('payTitle'),value:tr('fanSetup'),act:'pay'});
  if(isBrig()){const gl=goalFanItem()||(!S.goal||!(S.goal.v>0)?{id:'goalsetup',icon:'target',color:'#10b981',label:tr('goalSet'),value:tr('fanSetup'),act:'goal'}:null);if(gl)L.push(gl)}
  const y=cur.getFullYear();
  S.types.filter(t=>!t.overlay&&(t.key==='v'||t.key==='pg')&&!brigHides(t)).forEach(t=>{
    const{days,q}=balStat(t,y),left=q-days;
    L.push({id:'b'+t.key,icon:t.key==='v'?'umbrella':'cross',color:t.color,label:nm(t),value:q?`${tr('left')} ${left} / ${q}`:`${tr('marked')} ${days}`,over:!!q&&left<0,act:'bal'});
  });
  // скрытые пользователем пункты убираем (вопрос «Всё по плану?» скрыть нельзя)
  const out=L.filter(i=>i.id==='cfm'||!cfg.hide.includes(fanGroup(i.id)));
  cfg.items.forEach(c=>out.push({id:'c'+c.id,icon:c.icon||'star',color:c.color||'var(--accent)',label:c.title,value:c.kind==='count'?countTxt(c.date):(c.text||''),act:'edit:'+c.id,custom:true}));
  out.push({id:'fadd',icon:'plus',color:'var(--muted)',label:tr('fanEdit'),value:'',act:'edit',add:true});
  return out;
}
let pgIdx=0,pgTimer=0,pgSig='',sumEdit=false,sumReopen=false;
const sumItems=()=>fanItems().filter(i=>!['live','cfm','fadd'].includes(i.id));
function fanAct(a){
  if(a==='live')openCat(barKey);
  else if(a==='pay')openPay();
  else if(a==='goal'&&!paidOn())openSub();
  else if(a==='goal'||a==='bal'){menuPage=a;renderMenuNow();openDlg($('menuDlg'))}
  else if(a==='edit')openFanDlg(null);
  else if(a&&a.startsWith('edit:'))openFanDlg(a.slice(5));
}
/* --- убрать пункт: свой удаляется, встроенный прячется (вернуть можно в шторке) --- */
function fanRemove(id){
  const it=fanItems().find(x=>x.id===id);
  if(!it||it.add||id==='cfm'||id==='live')return;        // «Всё по плану?» и счётчик смены убрать нельзя
  const el=$('sumDlg').open&&$('sumBody').querySelector(`[data-tile="${id}"]`);
  const go=()=>{
    snap();const cfg=fanCfg();
    const c=cfg.items.find(x=>'c'+x.id===id);
    if(c)cfg.items=cfg.items.filter(x=>x!==c);
    else{const g=fanGroup(id);if(!cfg.hide.includes(g))cfg.hide.push(g)}
    save();renderPills();                                  // без полной перерисовки экрана: ничего не мигает
    toast(tr('fanRemoved',{n:it.label}));
  };
  if(el&&!reduceMotion()){el.classList.add('gone');setTimeout(go,260)}else go();
}
/* --- карусель --- */
function renderPager(){
  const box=$('pager');if(!box)return;
  const items=sumItems(),host=$('pgs'),total=items.length+1;
  box.setAttribute('aria-label',tr('sumTitle'));
  const sig=items.map(i=>i.id+'|'+i.label+'|'+i.value+'|'+i.color).join('~');
  if(pgIdx>=total)pgIdx=0;
  if(sig!==pgSig){
    pgSig=sig;
    host.innerHTML=items.map((it,i)=>`<span class="pg${pgIdx===i+1?' on':''}" style="--c:${it.color}"><span class="ic">${ico(it.icon,16)}</span><span><small>${esc(it.label)}</small><b class="${it.over?'over':''}">${esc(it.value||'·')}</b></span></span>`).join('');
    $('clk').classList.toggle('on',pgIdx===0);
  }
  $('pdots').innerHTML=Array.from({length:total},(_,i)=>`<i class="${i===pgIdx?'on':''}"></i>`).join('');
}
// dir=+1 — следующая страница (уходит влево), dir=-1 — предыдущая (приходит слева)
let pgPause=0;
function pagerGo(dir){
  const els=[$('clk'),...$('pgs').children];if(els.length<2)return;
  const n=els.length,old=els[pgIdx],ni=(pgIdx+dir+n)%n,nw=els[ni];
  old.classList.remove('on');
  if(dir>0){old.classList.add('out');setTimeout(()=>old.classList.remove('out'),540)}
  else{nw.style.transition='none';nw.classList.add('fromL');void nw.offsetWidth;nw.style.transition='';setTimeout(()=>nw.classList.remove('fromL'),560)}
  pgIdx=ni;nw.classList.add('on');
  $('pdots').querySelectorAll('i').forEach((d,i)=>d.classList.toggle('on',i===pgIdx));
}
const pagerNext=()=>pagerGo(1);
clearInterval(pgTimer);
pgTimer=setInterval(()=>{if(document.hidden||document.querySelector('dialog[open]')||reduceMotion()||scrubMin!=null||Date.now()<pgPause)return;pagerNext()},4200);
/* --- вопрос «Всё по плану?» --- */
function renderCfm(){
  const b=$('cfmBar');if(!b)return;
  const p=isBrig()?pendingConfirm():null;cfmKey=p?p.k:null;
  if(!p){b.hidden=true;b.innerHTML='';return}
  b.hidden=false;
  b.innerHTML=`<span class="cfmt"><b>${esc(tr('cfmEnded',{t:`${pad(p.b.getHours())}:${pad(p.b.getMinutes())}`}))}</b> ${esc(tr('cfmAsk'))}</span><span class="cfmb"><button class="primary" data-fcok>${tr('cfmYes')}</button><button data-fcedit>${tr('cfmEdit')}</button></span>`;
}
function renderPills(){
  renderCfm();renderPager();
  if($('sumDlg')&&$('sumDlg').open)refreshSumGrid();
}
/* --- шторка «Сводка» --- */
function sumGridHtml(){
  const cfg=fanCfg();
  return sumItems().map(it=>`<div class="stile${it.over?' over':''}" role="button" tabindex="0" style="--c:${it.color}" data-tile="${it.id}"><button class="sx" data-sdel="${it.id}" aria-label="${esc(tr('fanRemove'))}">${ico('x',12)}</button><span class="ic">${ico(it.icon,16)}</span><span><small>${esc(it.label)}</small><b>${esc(it.value||'·')}</b></span></div>`).join('')
    +`<button class="stile add" data-sadd ${cfg.items.length>=FAN_MAX?'disabled':''}>${ico('plus',18)}<span>${tr('fanOwn')}</span></button>`;
}
function sumRestoreHtml(){const n=fanCfg().hide.length;return sumEdit&&n?`<button class="sumrestore" data-srestore>${tr('sumRestore')} (${n})</button>`:''}
function renderSumNow(){
  $('sumBody').innerHTML=`<div class="grab"></div><div class="dhead"><h2>${tr('sumTitle')}</h2><div class="sumact"><button class="sedit${sumEdit?' on':''}" data-sedit>${sumEdit?tr('done'):tr('edit')}</button><button class="icon ghost" data-ssettings aria-label="${esc(tr('fanEdit'))}">${ico('gear',18)}</button><button class="icon ghost" data-close aria-label="${tr('close')}">${ico('x',18)}</button></div></div><div class="sgrid${sumEdit?' edit':''}" id="sumGrid">${sumGridHtml()}</div><div id="sumRest">${sumRestoreHtml()}</div>`;
}
// обновить только плитки; оставшиеся плавно съезжают на освободившиеся места
function refreshSumGrid(){
  const g=$('sumGrid');if(!g){renderSumNow();return}
  const old={};g.querySelectorAll('[data-tile]').forEach(el=>{old[el.dataset.tile]=el.getBoundingClientRect()});
  g.className='sgrid'+(sumEdit?' edit':'');g.innerHTML=sumGridHtml();
  $('sumRest').innerHTML=sumRestoreHtml();
  if(reduceMotion())return;
  g.querySelectorAll('[data-tile]').forEach(el=>{
    const o=old[el.dataset.tile];if(!o)return;
    const n=el.getBoundingClientRect(),dx=o.left-n.left,dy=o.top-n.top;
    if((dx||dy)&&el.animate)el.animate([{transform:`translate(${dx}px,${dy}px)`},{transform:'none'}],{duration:340,easing:'cubic-bezier(.3,.9,.3,1)'});
  });
}
function openSum(){sumEdit=false;renderSumNow();if(!$('sumDlg').open)openDlg($('sumDlg'))}
$('sumBody').addEventListener('click',e=>{
  const b=e.target.closest('button');
  if(b){
    const d=b.dataset;
    if('sdel' in d){fanRemove(d.sdel);return}
    if('sedit' in d){sumEdit=!sumEdit;renderSumNow();return}
    if('ssettings' in d){sumReopen=true;closeDlg($('sumDlg'));openFanDlg(null);return}
    if('sadd' in d){sumReopen=true;closeDlg($('sumDlg'));openFanDlg('new');return}
    if('srestore' in d){snap();fanCfg().hide=[];save();renderPills();return}
    return;
  }
  const t=e.target.closest('[data-tile]');if(!t)return;
  const it=fanItems().find(x=>x.id===t.dataset.tile);if(!it||!it.act)return;
  if(sumEdit){if(it.custom){sumReopen=true;closeDlg($('sumDlg'));openFanDlg(it.act.slice(5))}return}   // в режиме правки свой элемент открывается для изменения
  closeDlg($('sumDlg'));fanAct(it.act);                                                                  // обычное нажатие: раздел плитки
});
/* --- свои пункты и скрытие стандартных --- */
let fanForm=null;
const fanBuiltins=()=>{
  const L=[['pay',tr('payTitle')]];
  if(isBrig())L.push(['goal',tr('goalSet')]);
  S.types.filter(t=>!t.overlay&&(t.key==='v'||t.key==='pg')&&!brigHides(t)).forEach(t=>L.push(['b'+t.key,nm(t)]));
  return L;
};
function fanFormHtml(){
  const f=fanForm;
  return`<div class="seg"><button data-fk="note" class="${f.kind==='note'?'on':''}">${tr('fanNote')}</button><button data-fk="count" class="${f.kind==='count'?'on':''}">${tr('fanCount')}</button></div>
    <label class="f" style="margin-top:12px"><span>${tr('fanTitleLbl')}</span><input type="text" id="fanTitle" maxlength="24" value="${esc(f.title)}"></label>
    ${f.kind==='note'?`<label class="f"><span>${tr('fanTextLbl')}</span><input type="text" id="fanText" maxlength="80" value="${esc(f.text)}"></label>`:`<label class="f"><span>${tr('fanDateLbl')}</span><input type="date" id="fanDate" value="${esc(f.date)}"></label>`}
    <div class="sec"><h3>${tr('fanIcon')}</h3><div class="emos wrap2">${FAN_ICONS.map(n=>`<button data-fico="${n}" class="${f.icon===n?'on':''}" aria-label="${n}">${ico(n,20)}</button>`).join('')}</div></div>
    <div class="sec"><h3>${tr('fanColor')}</h3><div class="accs">${FAN_COLORS.map(c=>`<button class="acc${f.color===c?' on':''}" data-fcol="${c}" style="--c:${c}" aria-label="${c}">${f.color===c?ico('check',18):''}</button>`).join('')}</div></div>
    <div class="foot"><button data-fancancel>${tr('payBack')}</button><button class="primary" data-fansave>${tr('fanSave')}</button></div>`;
}
function renderFanDlgNow(){
  const cfg=fanCfg();
  let h=`<div class="grab"></div><div class="dhead"><h2>${tr('fanEdit')}</h2><button class="icon ghost" data-close aria-label="${tr('close')}">${ico('x',18)}</button></div>`;
  if(fanForm)h+=fanFormHtml();
  else h+=`<div class="muted">${tr('fanHint')}</div>
    <div class="sec"><h3>${tr('fanShow')}</h3>${fanBuiltins().map(([id,l])=>`<div class="hrow"><div>${esc(l)}</div><label class="sw"><input type="checkbox" data-fanhide="${id}" ${cfg.hide.includes(id)?'':'checked'}><span></span></label></div>`).join('')}</div>
    <div class="sec"><h3>${tr('fanMine')}</h3>${cfg.items.length?cfg.items.map(c=>`<div class="fanrow"><span class="fr-ico" style="--c:${c.color}">${ico(c.icon,18)}</span><div class="fr-t"><b>${esc(c.title)}</b><small>${esc(c.kind==='count'?countTxt(c.date):c.text)}</small></div><button class="icon ghost" data-fanedit="${c.id}" aria-label="${tr('edit')}">${ico('edit',16)}</button><button class="icon ghost danger" data-fandel="${c.id}" aria-label="${tr('remove')}">${ico('trash',16)}</button></div>`).join(''):`<div class="muted">${tr('fanEmpty')}</div>`}
      <button class="primary" data-fanadd style="width:100%;margin-top:10px" ${cfg.items.length>=FAN_MAX?'disabled':''}>${ico('plus',16)} ${tr('fanAdd')}</button></div>
    <div class="foot"><button data-fanreset>${tr('fanReset')}</button><button class="primary" data-close>${tr('done')}</button></div>`;
  $('fanBody').innerHTML=h;
}
const renderFanDlg=()=>$('fanDlg').open?smooth(renderFanDlgNow,$('fanBody')):renderFanDlgNow();
function openFanDlg(id){
  const c=id&&fanCfg().items.find(x=>x.id===id);
  fanForm=c?{...c}:id==='new'&&fanCfg().items.length<FAN_MAX?{id:'',kind:'note',title:'',text:'',date:'',icon:'star',color:FAN_COLORS[0]}:null;
  renderFanDlgNow();if(!$('fanDlg').open)openDlg($('fanDlg'));
}
function fanSaveForm(){
  const f=fanForm,title=f.title.trim();
  if(!title){$('fanTitle').focus();return}
  if(f.kind==='count'&&!/^\d{4}-\d{2}-\d{2}$/.test(f.date||'')){$('fanDate').focus();return}
  snap();const cfg=fanCfg();
  const it={id:f.id||Date.now().toString(36),kind:f.kind,title:title.slice(0,24),text:f.kind==='note'?String(f.text||'').trim().slice(0,80):'',date:f.kind==='count'?f.date:'',icon:f.icon,color:f.color};
  const i=cfg.items.findIndex(x=>x.id===it.id);
  if(i>=0)cfg.items[i]=it;else cfg.items.push(it);
  save();fanForm=null;render();renderFanDlg();
}
$('fanBody').addEventListener('click',e=>{
  const b=e.target.closest('button');if(!b)return;const d=b.dataset;const cfg=fanCfg();
  if('fanadd' in d){if(cfg.items.length>=FAN_MAX)return;fanForm={id:'',kind:'note',title:'',text:'',date:'',icon:'star',color:FAN_COLORS[0]};renderFanDlg()}
  else if(d.fanedit){const c=cfg.items.find(x=>x.id===d.fanedit);if(c){fanForm={...c};renderFanDlg()}}
  else if(d.fandel){
    const c=cfg.items.find(x=>x.id===d.fandel);
    if(c&&confirm(tr('fanDelQ',{n:c.title}))){snap();cfg.items=cfg.items.filter(x=>x!==c);save();render();renderFanDlg()}
  }
  else if('fanreset' in d){snap();cfg.hide=[];save();render();renderFanDlg()}
  else if(d.fk&&fanForm){fanForm.kind=d.fk;renderFanDlg()}
  else if(d.fico&&fanForm){fanForm.icon=d.fico;renderFanDlg()}
  else if(d.fcol&&fanForm){fanForm.color=d.fcol;renderFanDlg()}
  else if('fansave' in d&&fanForm)fanSaveForm();
  else if('fancancel' in d){fanForm=null;renderFanDlg()}
});
$('fanBody').addEventListener('input',e=>{
  if(!fanForm)return;
  if(e.target.id==='fanTitle')fanForm.title=e.target.value;
  else if(e.target.id==='fanText')fanForm.text=e.target.value;
  else if(e.target.id==='fanDate')fanForm.date=e.target.value;
});
$('fanBody').addEventListener('change',e=>{
  const id=e.target.dataset&&e.target.dataset.fanhide;if(!id)return;
  snap();const cfg=fanCfg();
  cfg.hide=cfg.hide.filter(x=>x!==id);if(!e.target.checked)cfg.hide.push(id);
  save();renderPills();
});
$('fanDlg').addEventListener('close',()=>{
  fanForm=null;
  if(sumReopen){sumReopen=false;renderPills();renderSumNow();openDlg($('sumDlg'))}   // вернулись в шторку, откуда пришли
});
// остатки по отпуску и Paragraf за календарный год открытого месяца
function balancesHtml(){
  const y=cur.getFullYear(),list=S.types.filter(t=>!t.overlay&&(t.key==='v'||t.key==='pg'));
  let noLimit=false;
  const rows=list.map(t=>{
    const{days,hrs,q}=balStat(t,y),left=q-days;if(!q)noLimit=true;
    return`<div class="bal"><div class="bh"><span class="dot" style="background:${t.color}">${esc(sh(t))}</span><span class="nm">${esc(nm(t))}</span>
      <label class="muted">${tr('limit')} <input type="number" min="0" step="1" data-quota="${t.id}" value="${q||''}" placeholder="—" style="width:64px"> ${tr('daysShort')}</label></div>
      <div class="bbar"><i style="width:${q?Math.min(100,days/q*100):0}%;background:${t.color}"></i></div>
      <div class="muted">${tr('marked')}: <b>${days}</b> ${tr('daysShort')}${hrs?` · ${nf(hrs)} ${tr('h')}`:''}${q?` · ${tr('left')}: <b style="color:${left<0?'#e5484d':'var(--text)'}">${left}</b>`:''}</div></div>`;
  }).join('');
  return rows+(noLimit?`<div class="muted">${tr('limitHint')}</div>`:'');
}
const renderMenu=()=>$('menuDlg').open?smooth(renderMenuNow,$('menuBody')):renderMenuNow();
// Меню — это список разделов; каждый раздел открывается отдельным экраном со стрелкой «назад».
/* ---------- «что дальше»: ближайшая смена и обратный отсчёт ---------- */
function shiftSpan(k,e,t){
  const x=times(e,t);if(!x)return null;
  const d=parse(k),[sh,sm]=x[0].split(':').map(Number),[eh,em]=x[1].split(':').map(Number);
  const a=new Date(d.getFullYear(),d.getMonth(),d.getDate(),sh,sm),b=new Date(d.getFullYear(),d.getMonth(),d.getDate(),eh,em);
  if(b<=a)b.setDate(b.getDate()+1);
  return[a,b];
}
// nadčas — это тоже смена: у него есть начало (своё или сразу после основной смены) и длительность в часах
const hhmm=d=>pad(d.getHours())+':'+pad(d.getMinutes());
function otDefaultStart(k,e,id){
  const p=(e.ovp&&e.ovp[id])||(e.t==='n'?'n':'d'),t=e.t&&type(e.t),sp=isWork(t)?shiftSpan(k,e,t):null,mainNight=!!t&&t.key==='n';
  if(sp&&((p==='n')===mainNight))return sp[1];            // сразу после основной смены того же вида (день/ночь)
  const d=parse(k);return new Date(d.getFullYear(),d.getMonth(),d.getDate(),p==='n'?22:6,0);
}
function otSpan(k,e,id){
  const hrs=+(e.ov&&e.ov[id])||0;if(!(hrs>0))return null;
  const s=e.ovs&&e.ovs[id];let a;
  if(s&&/^\d{2}:\d{2}$/.test(s)){const d=parse(k);a=new Date(d.getFullYear(),d.getMonth(),d.getDate(),+s.slice(0,2),+s.slice(3))}
  else a=otDefaultStart(k,e,id);
  return[a,new Date(a.getTime()+hrs*3600000)];
}
// ближайшая смена (в том числе nadčas) со временем, которая ещё не закончилась (ищем со вчера: ночная смена переходит через полночь)
function nextShift(now=new Date()){
  const d=new Date(now.getFullYear(),now.getMonth(),now.getDate()-1);
  for(let i=0;i<60;i++,d.setDate(d.getDate()+1)){
    const k=fmt(d),e=S.days[k];if(!e)continue;
    const t=e.t&&type(e.t),spans=[];
    if(isWork(t)){const sp=shiftSpan(k,e,t);if(sp)spans.push({k,e,t,a:sp[0],b:sp[1]})}
    for(const id of Object.keys(e.ov||{})){const ot=type(id),sp=ot&&otSpan(k,e,id);if(sp)spans.push({k,e,t:ot,a:sp[0],b:sp[1],ot:true})}
    const live=spans.filter(s=>s.b>now).sort((x,y)=>x.b-y.b)[0];
    if(live)return live;
  }
  return null;
}
function durTxt(ms){
  const m=Math.max(1,Math.round(ms/60000)),d=Math.floor(m/1440),h=Math.floor(m%1440/60),mm=m%60;
  if(d)return`${d} ${tr('daysShort')}${h?` ${h} ${tr('h')}`:''}`;
  return h?`${h} ${tr('h')}${mm?` ${mm} ${tr('nbMin')}`:''}`:`${mm} ${tr('nbMin')}`;
}
let barKey=fmt(new Date());
// нижняя плашка: идёт ли смена, сколько до начала/конца, какая следующая
// читаемый цвет текста на цветной карточке
function inkOn(c){
  const m=/^#?([0-9a-f]{6}|[0-9a-f]{3})$/i.exec((c||'').trim());if(!m)return'#fff';
  let h=m[1];if(h.length===3)h=h.replace(/./g,x=>x+x);
  const[r,g,b]=[0,2,4].map(i=>parseInt(h.substr(i,2),16)/255).map(v=>v<=.03928?v/12.92:Math.pow((v+.055)/1.055,2.4));
  return .2126*r+.7152*g+.0722*b>.42?'#12141f':'#fff';
}
let scrubMin=null,scrubT=0,scrubSkip=0,scrubDrag=null;
const scrubDate=()=>{if(scrubMin==null)return null;const n=new Date();return new Date(n.getFullYear(),n.getMonth(),n.getDate(),0,scrubMin)};
function ensureBar(){
  if($('bigw'))return;
  $('bar').innerHTML='<div class="hero" id="bigw"></div><button class="pager" id="pager" type="button"><span class="pg clk on" id="clk"></span><span id="pgs"></span><span class="pdots" id="pdots"></span></button>';
}
function renderBar(){
  ensureBar();
  const real=new Date(),scr=scrubMin!=null,now=scr?scrubDate():real,k=fmt(now),e=S.days[k]||{},t=e.t&&type(e.t),nx=nextShift(now);
  const nowW=scr?hhmm(now):tr('nbNow');   // при перемотке вместо «Сейчас» пишем выбранное время
  const rng=(a,b)=>`${pad(a.getHours())}:${pad(a.getMinutes())}–${pad(b.getHours())}:${pad(b.getMinutes())}`;
  const when=a=>fmt(new Date(now.getFullYear(),now.getMonth(),now.getDate()+1))===fmt(a)?tr('nbTomorrow'):a.toLocaleDateString(LOC[LANG],{weekday:'short',day:'numeric',month:'short'});
  // cap — строка сверху, main — крупная строка, sub — строка снизу
  let cap='',main=tr('noShiftToday'),sub='',color='',pct=-1,btn=tr('add');barKey=k;
  if(nx&&(nx.a<=now||fmt(nx.a)===k)){
    const live=nx.a<=now;
    color=nx.t.color;btn=tr('edit');barKey=nx.k;
    cap=`${live?nowW:tr('today')} · ${nm(nx.t)}`;
    main=live?tr('nbEnds',{t:durTxt(nx.b-now)}):tr('nbStarts',{t:durTxt(nx.a-now)});
    sub=rng(nx.a,nx.b);
    if(live)pct=Math.max(0,Math.min(100,Math.round((now-nx.a)/(nx.b-nx.a)*100)));
  }else if(t&&!t.overlay){
    const tm=times(e,t),hh=dayHours(e,t),ot=Object.values(e.ov||{}).reduce((a,v)=>a+(+v||0),0);
    // любая категория: отпуск, больничный, выходной и свои. Крупно её название, снизу время/часы или ближайшая смена
    cap=tr('today');color=t.color;btn=tr('edit');
    main=nm(t);
    sub=[tm?`${tm[0]}–${tm[1]}`:'',hh?`${nf(hh)} ${tr('h')}`:'',ot?`+${nf(ot)} ${tr('h')}`:''].filter(Boolean).join(' · ');
    if(!sub&&e.note)sub=e.note;
    if(!sub&&nx)sub=`${tr('nbNext')}: ${when(nx.a)}, ${rng(nx.a,nx.b)}`;
  }else if(S.types.some(x=>x.overlay&&(+(e.ov&&e.ov[x.id])||0)>0)){
    // на день поставлен только nadčas (поверх смены без основной категории)
    const o=S.types.filter(x=>x.overlay&&(+(e.ov&&e.ov[x.id])||0)>0);
    cap=tr('today');color=o[0].color;btn=tr('edit');main=o.map(nm).join(', ');
    sub=o.map(x=>`+${nf(+e.ov[x.id])} ${tr('h')}`).join(' · ');
    if(nx)sub+=` · ${tr('nbNext')}: ${when(nx.a)}`;
  }else if(nx){
    color=nx.t.color;
    cap=`${tr('nbNext')} · ${nm(nx.t)}`;
    main=tr('nbStarts',{t:durTxt(nx.a-now)});
    sub=`${when(nx.a)}, ${rng(nx.a,nx.b)}`;
  }
  // карточка красится в цвет рабочего дня (идёт сейчас или ближайшего)
  const bw=$('bigw');
  if(color){bw.style.setProperty('--bc',color);bw.style.setProperty('--tc',inkOn(color))}
  else{bw.style.removeProperty('--bc');bw.style.removeProperty('--tc')}
  // циферблат суток: верх — полночь, по часовой стрелке. Белая дуга — смена, оранжевая — nadčas, тёмная точка — выбранное время (её можно крутить пальцем)
  const segs=daySegs(k),DR=54,DC=85,dp=(r,h)=>[DC+r*Math.sin(h/24*2*Math.PI),DC-r*Math.cos(h/24*2*Math.PI)];
  const darc=(x,y)=>{const[x0,y0]=dp(DR,x),[x1,y1]=dp(DR,Math.min(y,23.99));return`M${x0.toFixed(1)} ${y0.toFixed(1)}A${DR} ${DR} 0 ${(y-x)>12?1:0} 1 ${x1.toFixed(1)} ${y1.toFixed(1)}`};
  const nh=now.getHours()+now.getMinutes()/60;
  let dl=`<circle class="dtrack" cx="${DC}" cy="${DC}" r="${DR}"/>`+segs.map(s=>`<path class="seg${s.ot?' ot':''}" d="${darc(s.a,s.b)}"/>`).join('');
  [0,6,12,18].forEach(x=>{const[tx,ty]=dp(DR+19,x);dl+=`<text class="dtk" x="${tx.toFixed(1)}" y="${(ty+3.5).toFixed(1)}">${pad(x)}</text>`});
  if(scr){const[rx,ry]=dp(DR,real.getHours()+real.getMinutes()/60);dl+=`<circle class="live" cx="${rx.toFixed(1)}" cy="${ry.toFixed(1)}" r="5"/>`}
  const[mx,my]=dp(DR,nh);
  dl+=`<text class="dtime" x="${DC}" y="${DC+7}">${hhmm(now)}</text><circle class="mk" cx="${mx.toFixed(1)}" cy="${my.toFixed(1)}" r="9"/>`;
  const lg=segs.map(s=>`<span><i class="${s.ot?'ot':''}"></i>${esc(s.n||'')} ${hh2(s.a)}–${hh2(s.b)}</span>`).join('')
    +(scr?`<span><i class="mk"></i>${hhmm(now)}</span><span><i class="lv"></i>${tr('nbNow')} ${hhmm(real)}</span>`:`<span><i class="mk"></i>${tr('nbNow')}</span>`);
  bw.innerHTML=`<div class="wtop"><span class="tag">${esc(cap)||'&nbsp;'}</span><span class="wb">${scr?`<button class="wgo" data-scrubreset>↺ ${tr('nbNow')}</button>`:''}<button class="wgo" data-bmain>${btn}</button></span></div><div class="hrow"><div class="htxt"><div class="hbig">${esc(main)}</div><div class="hsub">${esc(sub)||'&nbsp;'}</div><div class="alg">${lg}</div></div><svg class="dial" viewBox="0 0 170 170" role="img" aria-label="${esc(tr('scrubHint'))}">${dl}</svg></div>${scr?'':`<div class="ahint">${esc(tr('scrubHint'))}</div>`}`;
  tickClock();
}
/* ---------- флип-часы ---------- */
const clkLoc=()=>LANG==='en'?'en-US':LOC[LANG];   // у английского 12-часовой формат, у остальных 24-часовой
function clkParts(d){
  const h12=new Intl.DateTimeFormat(clkLoc(),{hour:'numeric'}).resolvedOptions().hour12;
  let h=d.getHours(),ap='';
  if(h12){ap=h<12?'AM':'PM';h=h%12||12}
  const m=d.getMinutes();
  return{digits:[h12?(h>=10?1:''):Math.floor(h/10),h%10,Math.floor(m/10),m%10],ap};   // в 24-часовом формате десятки часов видны всегда: 08:05
}
const fdHtml=v=>`<span class="fd" data-v="${v}"><span class="h t"><i>${v}</i></span><span class="h b"><i>${v}</i></span><span class="h t fl ft"><i>${v}</i></span><span class="h b fl fb"><i>${v}</i></span></span>`;
function clkCaption(d,ap){return[ap,d.toLocaleDateString(clkLoc(),{weekday:'short',day:'numeric',month:'short'})].filter(Boolean).join(' · ')}
function buildClock(d,p){
  const c=$('clk');c.dataset.loc=clkLoc();
  c.innerHTML=`<div class="flip" role="img" aria-label="${pad(d.getHours())}:${pad(d.getMinutes())}">${fdHtml(p.digits[0])}${fdHtml(p.digits[1])}<span class="fcolon">:</span>${fdHtml(p.digits[2])}${fdHtml(p.digits[3])}</div><small></small>`;
}
function flipTo(el,v){
  const old=el.dataset.v;el.dataset.v=v;
  const q=s=>el.querySelector(s+' i');
  if(reduceMotion()){['.t:not(.fl)','.b:not(.fl)','.ft','.fb'].forEach(s=>q(s).textContent=v);return}
  q('.t:not(.fl)').textContent=v;q('.ft').textContent=old;q('.fb').textContent=v;   // сверху сразу новая цифра, старая откидывается вниз
  el.classList.remove('go');void el.offsetWidth;el.classList.add('go');
  clearTimeout(el._t);el._t=setTimeout(()=>{q('.b:not(.fl)').textContent=v;el.classList.remove('go')},700);
}
function tickClock(){
  const c=$('clk');if(!c)return;
  const d=scrubMin!=null?scrubDate():new Date(),p=clkParts(d);
  if(c.dataset.loc!==clkLoc()||c.querySelectorAll('.fd').length!==4)buildClock(d,p);
  c.querySelectorAll('.fd').forEach((el,i)=>{const v=String(p.digits[i]);if(el.dataset.v!==v)flipTo(el,v)});
  const f=c.querySelector('.flip');if(f)f.setAttribute('aria-label',`${pad(d.getHours())}:${pad(d.getMinutes())}`);
  const s=c.querySelector('small');if(s){s.textContent=scrubMin!=null?'↺ '+tr('nbNow'):clkCaption(d,p.ap);s.className=scrubMin!=null?'clkreset':''}
}
setInterval(tickClock,1000);
setInterval(()=>{renderBar();if(!document.querySelector('dialog[open]'))renderPills()},30000);
