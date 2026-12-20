(function(){
"use strict";
var $=function(s,r){return (r||document).querySelector(s)};
var BY_ID={}; QS.forEach(function(q){BY_ID[q.id]=q});
var TOPIC={}; TOPICS.forEach(function(t){TOPIC[t.id]=t});
var DIFF={E:"Easy",M:"Medium",H:"Hard"};
var PATHS={
  fc:{name:"Functional Consultant",
      blurb:"Supports implementation and configuration across the Sales, Customer Service and Field Service apps, with data migration, integration testing, documentation, end-user training and client demos.",
      topics:["fundamentals","configuration","automation","sales","customer-service","field-service","data-migration","integration","uat-deployment","documentation","training-change"]},
  lead:{name:"Lead Functional Consultant",
      blurb:"Leads discovery, fit-gap and solution design, owns functional documentation and stakeholder engagement, drives UAT and deployment readiness, and mentors the team.",
      topics:["requirements","fit-gap","documentation","security","uat-deployment","training-change","leadership","troubleshooting"]}
};

/* ---------- storage (per browser, optional) ---------- */
var KEY="d365-interview-bank:v1";
var store={done:{},saved:{}};
try{var raw=localStorage.getItem(KEY); if(raw){var p=JSON.parse(raw); store.done=p.done||{}; store.saved=p.saved||{};}}catch(e){}
function persist(){try{localStorage.setItem(KEY,JSON.stringify(store))}catch(e){}}

/* ---------- state ---------- */
var S={view:"overview",topic:null,d:"all",type:"all",status:"all",search:""};
var openSet={};
var P={set:"all",d:"all",fresh:false,deck:[],i:0,shown:false,built:false};

/* ---------- text helpers ---------- */
function esc(s){return String(s).replace(/&/g,"&amp;").replace(/</g,"&lt;").replace(/>/g,"&gt;").replace(/"/g,"&quot;")}
function inline(s){return s.replace(/\*\*(.+?)\*\*/g,"<strong>$1</strong>").replace(/\{\{(.+?)\}\}/g,"<code>$1</code>")}
function md(src){
  var lines=esc(src).split("\n"),html="",stack=[];
  function closeAll(){while(stack.length){html+="</li></"+stack.pop().tag+">"}}
  lines.forEach(function(line){
    if(!line.trim()){closeAll();return}
    var m=line.match(/^(\s*)(-|\d+\.)\s+(.*)$/);
    if(m){
      var ind=m[1].length,tag=m[2]==="-"?"ul":"ol";
      if(!stack.length||ind>stack[stack.length-1].ind){html+="<"+tag+"><li>";stack.push({tag:tag,ind:ind})}
      else{
        while(stack.length>1&&ind<stack[stack.length-1].ind){html+="</li></"+stack.pop().tag+">"}
        if(stack[stack.length-1].tag!==tag){html+="</li></"+stack.pop().tag+"><"+tag+"><li>";stack.push({tag:tag,ind:ind})}
        else html+="</li><li>";
      }
      html+=inline(m[3]);
    }else{closeAll();html+="<p>"+inline(line)+"</p>"}
  });
  closeAll();return html;
}
function terms(){return S.search.toLowerCase().split(/\s+/).filter(Boolean)}
function hl(text){
  var t=terms(),out=esc(text);
  if(!t.length)return out;
  var re=new RegExp("("+t.map(function(x){return esc(x).replace(/[.*+?^${}()|[\]\\]/g,"\\$&")}).join("|")+")","gi");
  return out.replace(re,"<mark>$1</mark>");
}
function plain(s){return s.replace(/\*\*|\{\{|\}\}/g,"")}

/* ---------- filtering ---------- */
function matches(q,ignoreDiff){
  if(!ignoreDiff&&S.d!=="all"&&q.d!==S.d)return false;
  if(S.type==="S"&&!q.s)return false;
  if(S.type==="C"&&q.s)return false;
  if(S.status==="todo"&&store.done[q.id])return false;
  if(S.status==="done"&&!store.done[q.id])return false;
  var t=terms();
  if(t.length){var hay=(q.q+" "+plain(q.a)+" "+q.id+" "+TOPIC[q.t].name).toLowerCase();
    for(var i=0;i<t.length;i++)if(hay.indexOf(t[i])<0)return false;}
  return true;
}
function count(list,fn){var n=0;list.forEach(function(x){if(fn(x))n++});return n}
function doneIn(list){return count(list,function(q){return store.done[q.id]})}

/* ---------- routing ---------- */
function route(){
  var h=(location.hash||"").replace(/^#/,"");
  if(h.indexOf("topic-")===0&&TOPIC[h.slice(6)]){S.view="topic";S.topic=h.slice(6)}
  else if(h==="all"||h==="practice"||h==="saved"){S.view=h;S.topic=null}
  else{S.view="overview";S.topic=null}
  render(true);
}
function go(h){if(location.hash==="#"+h)route();else location.hash=h}

/* ---------- chrome ---------- */
function renderChrome(){
  document.querySelectorAll("[data-nav]").forEach(function(a){
    var on=a.getAttribute("data-nav")===S.view;
    if(on)a.setAttribute("aria-current","page");else a.removeAttribute("aria-current");
  });
  var sc=Object.keys(store.saved).filter(function(k){return BY_ID[k]}).length;
  $("#savedCount").textContent=sc?String(sc):"";
  $("#rail").innerHTML=TOPICS.map(function(t){
    var pct=Math.round(doneIn(t.qs)/t.qs.length*100);
    return '<li><a href="#topic-'+t.id+'"'+(S.view==="topic"&&S.topic===t.id?' aria-current="page"':'')+'>'+
      '<span class="code">'+t.code+'</span><span class="nm">'+esc(t.name)+'</span><span class="ct">'+t.qs.length+'</span>'+
      '<span class="pg" aria-hidden="true"><i style="width:'+pct+'%"></i></span></a></li>';
  }).join("");
}
function topicSelect(){
  return '<div class="field topic-select"><label for="topicSel">Topic</label><select id="topicSel">'+
    '<option value="all"'+(S.view==="all"?" selected":"")+'>All topics ('+QS.length+')</option>'+
    TOPICS.map(function(t){return '<option value="'+t.id+'"'+(S.topic===t.id?" selected":"")+'>'+t.code+' · '+esc(t.name)+' ('+t.qs.length+')</option>'}).join("")+
    '</select></div>';
}

/* ---------- overview ---------- */
function mixBar(list){
  var e=count(list,function(q){return q.d==="E"}),m=count(list,function(q){return q.d==="M"}),h=count(list,function(q){return q.d==="H"});
  return '<div class="mix" aria-label="'+e+' easy, '+m+' medium, '+h+' hard"><i class="e" style="flex:'+e+'"></i><i class="m" style="flex:'+m+'"></i><i class="h" style="flex:'+h+'"></i></div>';
}
function stageBar(list,active,overview){
  var stages=[["all","All levels",list.length,""],["E","Easy",count(list,function(q){return q.d==="E"}),"Concepts"],
    ["M","Medium",count(list,function(q){return q.d==="M"}),"How it works"],["H","Hard",count(list,function(q){return q.d==="H"}),"Design & scenarios"]];
  if(overview)stages.shift();
  return '<div class="bpf" role="group" aria-label="Difficulty">'+stages.map(function(s,i){
    var label=overview?s[1]+" · "+s[3]:s[1];
    return '<button type="button" class="stage" data-stage="'+s[0]+'"'+(s[0]!=="all"?' data-d="'+s[0]+'"':'')+
      ' aria-pressed="'+(active===s[0])+'"><span class="dot">'+(s[0]==="all"?"·":(overview?i+1:s[0]))+'</span>'+
      '<span class="lbl"><b>'+label+'</b><small>'+s[2]+' questions</small></span></button>';
  }).join("")+'</div>';
}
function renderOverview(){
  var done=doneIn(QS),scen=count(QS,function(q){return q.s});
  var pathHtml=Object.keys(PATHS).map(function(k){
    var p=PATHS[k],n=0;p.topics.forEach(function(id){n+=TOPIC[id].qs.length});
    return '<article class="path"><div class="eyebrow">'+n+' questions · '+p.topics.length+' topics</div><h3>'+p.name+'</h3><p>'+p.blurb+'</p>'+
      '<div class="chips">'+p.topics.map(function(id){var t=TOPIC[id];return '<a class="chip" href="#topic-'+id+'"><span class="code">'+t.code+'</span>'+esc(t.name)+'</a>'}).join("")+'</div>'+
      '<button type="button" class="btn primary" data-practice-path="'+k+'">Practise this path</button></article>';
  }).join("");
  var grid=TOPICS.map(function(t){
    var d=doneIn(t.qs),sc=count(t.qs,function(q){return q.s});
    return '<a class="tcard" href="#topic-'+t.id+'"><div class="top"><span class="code">'+t.code+'</span><span class="n">'+t.qs.length+' Q · '+sc+' scenarios</span></div>'+
      '<h3>'+esc(t.name)+'</h3><p>'+esc(t.blurb)+'</p>'+mixBar(t.qs)+'<span class="done">'+d+' of '+t.qs.length+' reviewed</span></a>';
  }).join("");
  $("#main").innerHTML=
   '<section class="hero"><div class="eyebrow">Dynamics 365 Customer Engagement · Interview preparation</div>'+
   '<h1>Prepare for the Dynamics 365 CRM functional interview</h1>'+
   '<p>'+QS.length+' questions with model answers, built from the Functional Consultant and Lead Functional Consultant job descriptions. Every topic moves from easy concepts to hard design decisions and real project scenarios.</p>'+
   '<div class="stats"><div class="stat"><b>'+QS.length+'</b><span>questions</span></div><div class="stat"><b>'+scen+'</b><span>scenario-based</span></div>'+
   '<div class="stat"><b>'+TOPICS.length+'</b><span>topics</span></div><div class="stat"><b>'+Math.round(done/QS.length*100)+'%</b><span>reviewed ('+done+')</span></div></div></section>'+
   (hasScene("SEC-06")?'<section class="feature"><span class="feature-icon" aria-hidden="true"><svg width="22" height="22" viewBox="0 0 16 16" fill="currentColor"><path d="M4 2.5v11L13 8z"/></svg></span>'+
     '<div><div class="eyebrow">New · Animated answers with voice-over (pilot)</div><h2>Watch an answer instead of reading it</h2>'+
     '<p>Two styles to compare. <b>SEC-06</b> is a hand-built walkthrough on recreated Dynamics 365 screens. <b>MIG-03</b> is an explainer generated automatically from the written answer, with no script.</p></div>'+
     '<div class="feature-btns"><button type="button" class="btn primary" data-watch="SEC-06">Walkthrough · SEC-06</button>'+
     (hasScene("MIG-03")?'<button type="button" class="btn" data-watch="MIG-03">Explainer · MIG-03</button>':'')+'</div></section>':'')+
   '<section class="section"><div class="section-head"><h2>Difficulty path</h2><p>Pick a stage to see every question at that level.</p></div>'+stageBar(QS,null,true)+'</section>'+
   '<section class="section"><div class="section-head"><h2>Choose your role</h2><p>Topics mapped to each job description.</p></div><div class="paths">'+pathHtml+'</div></section>'+
   '<section class="section"><div class="section-head"><h2>Topics</h2><p>Bar shows the easy, medium and hard split.</p></div><div class="tgrid">'+grid+'</div></section>'+
   '<section class="section"><div class="section-head"><h2>How to answer</h2></div><div class="tips">'+
   '<div class="tip"><h3>Concept questions</h3><ol><li><b>Define</b> it in one sentence.</li><li>Give a <b>client example</b>.</li><li>Say <b>when you would or wouldn\'t use it</b>.</li></ol></div>'+
   '<div class="tip"><h3>Scenario questions</h3><ol><li><b>Clarify</b> the requirement and constraints.</li><li>Prefer <b>standard features</b>, then low-code, then code.</li><li>Cover <b>security, data and reporting</b>.</li><li>Say how you would <b>test and validate</b> it.</li></ol></div>'+
   '<div class="tip"><h3>Behavioural questions</h3><ol><li><b>Situation</b> and <b>Task</b>: the context and your role.</li><li><b>Action</b>: what you did, in first person.</li><li><b>Result</b>: a measurable outcome and what you learned.</li></ol></div>'+
   '</div></section>';
}

/* ---------- question lists ---------- */
function hasScene(id){return !!(window.SCENES&&window.SCENES[id])}
var VPILL='<span class="pill V"><svg viewBox="0 0 16 16" fill="currentColor" aria-hidden="true"><path d="M4 2.5v11L13 8z"/></svg>Animated</span>';
function sceneHost(q){return hasScene(q.id)?'<div class="pl-host" data-scene="'+q.id+'"></div>':''}
function card(q,showTopic){
  var open=!!openSet[q.id],done=!!store.done[q.id],saved=!!store.saved[q.id];
  return '<article class="q'+(open?" is-open":"")+(done?" is-done":"")+'" data-id="'+q.id+'">'+
    '<button type="button" class="qbtn" aria-expanded="'+open+'" aria-controls="a-'+q.id+'"><span>'+
    '<span class="qmeta"><span class="qid">'+q.id+'</span><span class="pill '+q.d+'">'+DIFF[q.d]+'</span>'+
    (q.s?'<span class="pill S">Scenario</span>':'')+(hasScene(q.id)?VPILL:'')+(showTopic?'<span class="pill T">'+esc(TOPIC[q.t].name)+'</span>':'')+
    (done?'<span class="pill ok">Reviewed</span>':'')+'</span>'+
    '<span class="qtext">'+hl(q.q)+'</span></span>'+
    '<svg class="chev" viewBox="0 0 24 24" aria-hidden="true"><path d="M6 9l6 6 6-6" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/></svg></button>'+
    '<div class="ans" id="a-'+q.id+'"'+(open?'':' hidden')+'>'+(open?answerInner(q):'')+'</div></article>';
}
function answerInner(q){
  return sceneHost(q)+'<div class="prose">'+md(q.a)+'</div><div class="qact">'+
    '<button type="button" class="tog" data-act="done" aria-pressed="'+!!store.done[q.id]+'">'+(store.done[q.id]?"Reviewed":"Mark as reviewed")+'</button>'+
    '<button type="button" class="tog star" data-act="save" aria-pressed="'+!!store.saved[q.id]+'">'+(store.saved[q.id]?"Saved":"Save for later")+'</button></div>';
}
function seg(name,opts,val){
  return '<div class="seg" role="group" aria-label="'+name+'">'+opts.map(function(o){
    return '<button type="button" data-'+name+'="'+o[0]+'" aria-pressed="'+(val===o[0])+'">'+o[1]+'</button>'}).join("")+'</div>';
}
function renderList(){
  var scope,head;
  if(S.view==="topic"){
    var t=TOPIC[S.topic];scope=t.qs;
    head='<div class="qhead">'+topicSelect()+'<span class="code">'+t.code+' · '+t.qs.length+' questions · '+count(t.qs,function(q){return q.s})+' scenarios</span><h1>'+esc(t.name)+'</h1><p>'+esc(t.blurb)+'</p></div>';
  }else if(S.view==="saved"){
    scope=QS.filter(function(q){return store.saved[q.id]});
    head='<div class="qhead"><span class="code">SAVED · '+scope.length+' questions</span><h1>Saved for final review</h1><p>Questions you flagged with Save for later. Go through these the evening before the interview.</p></div>';
  }else{
    scope=QS;
    head='<div class="qhead">'+topicSelect()+'<span class="code">ALL TOPICS · '+QS.length+' questions</span><h1>'+(S.search?"Search results":"All questions")+'</h1><p>Every question across all '+TOPICS.length+' topics, ordered by topic and then from easy to hard.</p></div>';
  }
  var items=scope.filter(function(q){return matches(q)});
  var showTopic=S.view!=="topic";
  var filters='<div class="filters">'+stageBar(scope.filter(function(q){return matches(q,true)}),S.d,false)+
    '<div class="frow"><div class="fgroup">'+seg("type",[["all","All types"],["C","Concept"],["S","Scenario"]],S.type)+
    seg("status",[["all","All"],["todo","To review"],["done","Reviewed"]],S.status)+'</div>'+
    '<div class="fgroup"><span class="result" aria-live="polite">'+items.length+' shown</span><button type="button" class="btn small" data-act="expand">Expand all</button><button type="button" class="btn small" data-act="collapse">Collapse all</button></div></div></div>';
  var body;
  if(!scope.length&&S.view==="saved")body='<div class="empty"><b>Nothing saved yet</b>Open any answer and choose Save for later to collect it here.</div>';
  else if(!items.length)body='<div class="empty"><b>No questions match</b>Try a different difficulty, type or search term. <button type="button" class="btn small" data-act="reset" style="margin-top:10px">Clear filters</button></div>';
  else body='<div class="qlist">'+items.map(function(q){return card(q,showTopic)}).join("")+'</div>';
  $("#main").innerHTML=head+filters+body;
  mount($("#main"));
}
function mount(root){if(window.mountScenes)window.mountScenes(root)}
function pauseIn(root){if(window.pauseScenes)window.pauseScenes(root)}

/* ---------- practice ---------- */
function practicePool(){
  return QS.filter(function(q){
    if(P.set==="fc"&&PATHS.fc.topics.indexOf(q.t)<0)return false;
    if(P.set==="lead"&&PATHS.lead.topics.indexOf(q.t)<0)return false;
    if(TOPIC[P.set]&&q.t!==P.set)return false;
    if(P.d!=="all"&&q.d!==P.d)return false;
    if(P.fresh&&store.done[q.id])return false;
    return true;
  });
}
function buildDeck(){
  var pool=practicePool().map(function(q){return q.id});
  for(var i=pool.length-1;i>0;i--){var j=Math.floor(Math.random()*(i+1)),t=pool[i];pool[i]=pool[j];pool[j]=t}
  P.deck=pool;P.i=0;P.shown=false;P.built=true;
}
function renderPractice(){
  if(!P.built)buildDeck();
  var setOpts='<option value="all">All topics</option><option value="fc">Path: Functional Consultant</option><option value="lead">Path: Lead Functional Consultant</option>'+
    TOPICS.map(function(t){return '<option value="'+t.id+'">'+t.code+' · '+esc(t.name)+'</option>'}).join("");
  setOpts=setOpts.replace('value="'+P.set+'"','value="'+P.set+'" selected');
  var dOpts=[["all","All levels"],["E","Easy"],["M","Medium"],["H","Hard"]].map(function(o){return '<option value="'+o[0]+'"'+(P.d===o[0]?" selected":"")+'>'+o[1]+'</option>'}).join("");
  var html='<div class="prac"><div class="qhead"><span class="code">PRACTICE · flashcards</span><h1>Practice mode</h1><p>Read the question, answer it out loud as you would in the interview, then reveal the model answer and rate yourself.</p></div>'+
    '<div class="prac-set"><div class="field"><label for="pSet">Questions from</label><select id="pSet">'+setOpts+'</select></div>'+
    '<div class="field"><label for="pDiff">Difficulty</label><select id="pDiff">'+dOpts+'</select></div>'+
    '<label class="check"><input type="checkbox" id="pFresh"'+(P.fresh?" checked":"")+'> Only not yet reviewed</label>'+
    '<button type="button" class="btn" data-act="shuffle">Shuffle</button></div>';
  if(!P.deck.length){
    html+='<div class="card"><div class="empty" style="border:0"><b>No questions in this deck</b>Change the topic or difficulty, or untick "Only not yet reviewed".</div></div></div>';
  }else if(P.i>=P.deck.length){
    html+='<div class="card"><div class="deckbar"><span>'+P.deck.length+' of '+P.deck.length+'</span><span class="track"><i style="width:100%"></i></span></div>'+
      '<h2 class="qtext">Deck complete</h2><p class="hint">You went through '+P.deck.length+' questions. Shuffle to go again, or switch to "Only not yet reviewed" to focus on the rest.</p>'+
      '<div class="card-act"><button type="button" class="btn primary" data-act="shuffle">Start again</button></div></div></div>';
  }else{
    var q=BY_ID[P.deck[P.i]],pct=Math.round(P.i/P.deck.length*100);
    html+='<div class="card" data-id="'+q.id+'"><div class="deckbar"><span>'+(P.i+1)+' of '+P.deck.length+'</span><span class="track"><i style="width:'+pct+'%"></i></span></div>'+
      '<div class="qmeta"><span class="qid">'+q.id+'</span><span class="pill '+q.d+'">'+DIFF[q.d]+'</span>'+(q.s?'<span class="pill S">Scenario</span>':'')+'<span class="pill T">'+esc(TOPIC[q.t].name)+'</span></div>'+
      '<h2 class="qtext">'+esc(q.q)+'</h2>';
    if(P.shown){
      html+=sceneHost(q)+'<div class="prose">'+md(q.a)+'</div><div class="card-act"><button type="button" class="btn primary" data-act="got">I knew this</button>'+
        '<button type="button" class="btn" data-act="again">Review again later</button>'+
        '<button type="button" class="btn" data-act="psave" aria-pressed="'+!!store.saved[q.id]+'">'+(store.saved[q.id]?"Saved":"Save for later")+'</button></div>'+
        '<p class="hint"><kbd>G</kbd> knew it · <kbd>R</kbd> review again · <kbd>&rarr;</kbd> next</p>';
    }else{
      html+='<div class="card-act"><button type="button" class="btn primary" data-act="reveal">Show answer</button><button type="button" class="btn" data-act="next">Skip</button></div>'+
        '<p class="hint"><kbd>Space</kbd> show answer · <kbd>&rarr;</kbd> skip</p>';
    }
    html+='</div></div>';
  }
  $("#main").innerHTML=html;
  mount($("#main"));
}

/* ---------- render ---------- */
var pendingWatch=null;
function render(scrollTop){
  renderChrome();
  if(S.view==="overview")renderOverview();
  else if(S.view==="practice")renderPractice();
  else renderList();
  if(scrollTop)window.scrollTo(0,0);
  if(pendingWatch&&S.view==="topic"){
    var wid=pendingWatch;pendingWatch=null;
    var art=document.querySelector('#main [data-id="'+wid+'"]');
    if(art){
      var off=$(".bar").offsetHeight+12,fl=$(".filters");
      if(fl&&getComputedStyle(fl).position==="sticky")off+=fl.offsetHeight;
      window.scrollTo(0,art.getBoundingClientRect().top+window.scrollY-off);
      if(window.playScene)window.playScene(wid);
    }
  }
}
function refreshProgress(){renderChrome()}

/* ---------- events ---------- */
$("#main").addEventListener("click",function(e){
  var el=e.target.closest("button,[data-practice-path]");if(!el)return;
  var art=el.closest("[data-id]"),id=art&&art.getAttribute("data-id");
  if(el.classList.contains("qbtn")){
    var ans=art.querySelector(".ans"),open=!openSet[id];
    if(open){openSet[id]=1;if(!ans.innerHTML)ans.innerHTML=answerInner(BY_ID[id]);ans.hidden=false;mount(ans)}
    else{delete openSet[id];pauseIn(ans);ans.hidden=true}
    art.classList.toggle("is-open",open);el.setAttribute("aria-expanded",String(open));return;
  }
  if(el.hasAttribute("data-watch")){
    var wid=el.getAttribute("data-watch");openSet[wid]=1;S.d="all";S.type="all";S.status="all";S.search="";$("#q").value="";
    pendingWatch=wid;go("topic-"+BY_ID[wid].t);return;
  }
  if(el.hasAttribute("data-practice-path")){P.set=el.getAttribute("data-practice-path");P.d="all";P.built=false;go("practice");return}
  if(el.hasAttribute("data-stage")){
    var v=el.getAttribute("data-stage");
    if(S.view==="overview"){S.d=v;S.type="all";S.status="all";go("all");return}
    S.d=v;renderList();return;
  }
  if(el.hasAttribute("data-type")){S.type=el.getAttribute("data-type");renderList();return}
  if(el.hasAttribute("data-status")){S.status=el.getAttribute("data-status");renderList();return}
  var act=el.getAttribute("data-act");
  if(act==="done"||act==="save"){
    var bag=act==="done"?store.done:store.saved,on=!bag[id];
    if(on)bag[id]=1;else delete bag[id];persist();
    el.setAttribute("aria-pressed",String(on));
    el.textContent=act==="done"?(on?"Reviewed":"Mark as reviewed"):(on?"Saved":"Save for later");
    if(act==="done"){
      art.classList.toggle("is-done",on);
      var meta=art.querySelector(".qmeta"),ok=meta.querySelector(".pill.ok");
      if(on&&!ok)meta.insertAdjacentHTML("beforeend",'<span class="pill ok">Reviewed</span>');
      if(!on&&ok)ok.remove();
    }
    refreshProgress();return;
  }
  if(act==="expand"||act==="collapse"){
    document.querySelectorAll("#main .q").forEach(function(a){
      var qid=a.getAttribute("data-id"),ans=a.querySelector(".ans"),b=a.querySelector(".qbtn");
      if(act==="expand"){openSet[qid]=1;if(!ans.innerHTML)ans.innerHTML=answerInner(BY_ID[qid]);ans.hidden=false;a.classList.add("is-open");b.setAttribute("aria-expanded","true")}
      else{delete openSet[qid];pauseIn(ans);ans.hidden=true;a.classList.remove("is-open");b.setAttribute("aria-expanded","false")}
    });
    if(act==="expand")mount($("#main"));
    return;
  }
  if(act==="reset"){S.d="all";S.type="all";S.status="all";S.search="";$("#q").value="";renderList();return}
  practiceAct(act);
});
function practiceAct(act){
  if(S.view!=="practice"||!act)return;
  var id=P.deck[P.i];
  if(act==="shuffle"){buildDeck()}
  else if(act==="reveal"){P.shown=true}
  else if(act==="next"){P.i++;P.shown=false}
  else if(act==="got"){store.done[id]=1;persist();P.i++;P.shown=false;refreshProgress()}
  else if(act==="again"){P.deck.push(id);P.i++;P.shown=false}
  else if(act==="psave"){if(store.saved[id])delete store.saved[id];else store.saved[id]=1;persist();refreshProgress()}
  else return;
  renderPractice();
}
$("#main").addEventListener("change",function(e){
  var t=e.target;
  if(t.id==="topicSel"){go(t.value==="all"?"all":"topic-"+t.value);return}
  if(t.id==="pSet"){P.set=t.value;buildDeck();renderPractice();return}
  if(t.id==="pDiff"){P.d=t.value;buildDeck();renderPractice();return}
  if(t.id==="pFresh"){P.fresh=t.checked;buildDeck();renderPractice();return}
});
var timer;
$("#q").addEventListener("input",function(e){
  clearTimeout(timer);var v=e.target.value;
  timer=setTimeout(function(){
    S.search=v.trim();
    if(S.view==="overview"||S.view==="practice"){if(S.search){S.d="all";S.type="all";S.status="all";go("all")}}
    else renderList();
  },140);
});
document.addEventListener("keydown",function(e){
  var tag=(e.target.tagName||"").toLowerCase(),typing=tag==="input"||tag==="select"||tag==="textarea";
  if(e.key==="/"&&!typing){e.preventDefault();$("#q").focus();return}
  if(e.key==="Escape"&&e.target.id==="q"){e.target.value="";S.search="";if(S.view!=="overview"&&S.view!=="practice")renderList();return}
  if(S.view!=="practice"||typing||e.metaKey||e.ctrlKey||e.altKey)return;
  if(tag==="button"&&(e.key===" "||e.key==="Enter"))return;
  if(e.key===" "&&!P.shown){e.preventDefault();practiceAct("reveal")}
  else if(e.key==="ArrowRight"){practiceAct("next")}
  else if((e.key==="g"||e.key==="G")&&P.shown){practiceAct("got")}
  else if((e.key==="r"||e.key==="R")&&P.shown){practiceAct("again")}
});
window.addEventListener("hashchange",route);
$("#q").placeholder="Search "+QS.length+" questions and answers";
route();
})();
