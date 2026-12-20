/* Auto-explainer: turns any written answer into an animated, narrated scene with no hand-written script.
   Numbered list -> flow diagram; bullets with a lead term -> cards; plain bullets -> checklist; paragraph -> statement; then a recap.
   window.autoPlan(q) gives the narration lines (used offline to render the voice); window.autoScene(q) gives a playable scene. */
(function(){
"use strict";
var W=1200,H=675;
var ORD=["First","Second","Third","Fourth","Fifth","Sixth","Seventh","Eighth","Ninth","Tenth","Eleventh","Twelfth","Thirteenth","Fourteenth"];
var PROPER=/^(Microsoft|Dynamics|Dataverse|Power|Azure|Salesforce|Excel|Outlook|SharePoint|Entra|Copilot|Teams|KingswaySoft|Kotter|ADKAR|Word|Visio|Lucidchart|FastTrack|AppSource|Synapse|Fabric|Logic|Unified|Customer|Field|Sales)\b/;
function esc(s){return String(s).replace(/&/g,"&amp;").replace(/</g,"&lt;").replace(/>/g,"&gt;").replace(/"/g,"&quot;")}
function plain(s){return String(s).replace(/\*\*/g,"").replace(/\{\{(.+?)\}\}/g,"$1")}
function cap(s){s=String(s).trim();return s.charAt(0).toUpperCase()+s.slice(1)}
function lc1(s){s=String(s).trim();if(PROPER.test(s)||/^[A-Z0-9]{2,}/.test(s))return s;return s.charAt(0).toLowerCase()+s.slice(1)}
function words(s){return String(s).trim().split(/\s+/).filter(Boolean).length}
/* Text for the voice and subtitles: no markdown, brackets read as pauses, slashes read as lists. */
function speak(s){var t=plain(s);
  t=t.replace(/\s*\(([^)]*)\)/g,", $1,").replace(/→/g," to ").replace(/\be\.g\.\s*/gi,"for example ").replace(/\bi\.e\.\s*/gi,"that is ").replace(/&/g," and ");
  t=t.replace(/\b([A-Za-z][\w-]*)(?:\/([A-Za-z][\w-]*))+/g,function(m){var p=m.split("/");return p.length===2?p[0]+" and "+p[1]:p.slice(0,-1).join(", ")+" and "+p[p.length-1]});
  t=t.replace(/,\s*,/g,",").replace(/,\s*\./g,".").replace(/\s+,/g,",").replace(/\s{2,}/g," ").replace(/[,:;]\s*$/,"").trim();
  if(!/[.!?]$/.test(t))t+=".";return t}
function inlineHtml(s){return esc(s).replace(/\*\*(.+?)\*\*/g,"<mark>$1</mark>").replace(/\{\{(.+?)\}\}/g,"<code>$1</code>")}

function parse(a){var blocks=[],cur=null;
  String(a).split("\n").forEach(function(raw){
    if(!raw.trim()){cur=null;return}
    var m=raw.match(/^(\s*)(-|\d+\.)\s+(.*)$/);
    if(m){var ind=m[1].length,ord=m[2]!=="-";
      if(ind>0&&cur&&cur.type==="list"&&cur.items.length){cur.items[cur.items.length-1].sub.push(m[3]);return}
      if(!cur||cur.type!=="list"||cur.ordered!==ord){cur={type:"list",ordered:ord,items:[]};blocks.push(cur)}
      cur.items.push({text:m[3],sub:[]})}
    else{cur=null;blocks.push({type:"p",text:raw.trim()})}});
  return blocks}
function split(t){var m=t.match(/^\*\*(.+?)\*\*\s*[:\-–]?\s*(.*)$/);if(m)return {lead:plain(m[1]).replace(/:$/,""),detail:m[2]?cap(plain(m[2])).replace(/\.$/,""):"",has:true};
  var p=plain(t).replace(/\.$/,"");
  m=p.match(/^([^:]{2,60}):\s+(.+)$/);if(m)return {lead:m[1],detail:cap(m[2]),has:true};
  m=p.match(/^([^()]{2,50}?)\s*\(([^)]+)\)\s*(.*)$/);if(m)return {lead:(m[1]+(m[3]?" "+m[3]:"")).replace(/\s+([,.])/g,"$1").trim(),detail:cap(m[2]),has:true,short:m[1].trim()};
  m=p.match(/^([^,]{2,40}),\s+(then|so|which|because|but)\s+(.+)$/i);if(m)return {lead:m[1],detail:cap(m[2]+" "+m[3]),has:true};
  return {lead:p,detail:"",has:false}}
function chip(x){var lead=typeof x==="string"?x:(x.short||x.lead),c=lead.split(/,|\s\(|:|\s[-–]\s/)[0].trim(),w=c.split(/\s+/);return w.length>4?w.slice(0,4).join(" ")+"…":c}
function joinList(a){return a.length<2?a.join(""):a.slice(0,-1).join(", ")+", and "+a[a.length-1]}

/* Slides + narration plan. Each line: {text, slide, role, item}. */
function plan(q){
  var blocks=parse(q.a),slides=[{kind:"title"}],head=null,lists=[];
  blocks.forEach(function(b,i){
    if(b.type==="p"){var nx=blocks[i+1],txt=plain(b.text);
      if(nx&&nx.type==="list"&&(/:$/.test(txt)||words(txt)<=22)){head=b.text.replace(/:\s*$/,"");return}
      slides.push({kind:"stmt",text:b.text});return}
    var it=b.items.map(function(x){var s=split(x.text);s.text=x.text;s.sub=x.sub;return s});
    var withLead=it.filter(function(x){return x.has}).length;
    var kind=b.ordered?"flow":(withLead>=Math.ceil(it.length/2)?"cards":"checks");
    var per=kind==="checks"?7:8;
    for(var c=0;c<it.length;c+=per){var chunk=it.slice(c,c+per);slides.push({kind:kind,head:c===0?head:(head?head+" (continued)":null),items:chunk,start:c,total:it.length})}
    lists.push({kind:kind,items:it,head:head});head=null});
  if(head)slides.push({kind:"stmt",text:head});
  var main=lists.slice().sort(function(a,b){return b.items.length-a.items.length})[0];
  if(main&&main.items.length>1)slides.push({kind:"recap",list:main});
  var L=[];
  slides.forEach(function(s,k){
    if(s.kind==="title")L.push({slide:k,role:"q",text:"Interview question. "+speak(q.q)});
    else if(s.kind==="stmt")L.push({slide:k,role:"p",text:speak(s.text)});
    else if(s.kind==="recap"){var ch=s.list.items.map(function(x){return lc1(chip(x))});
      L.push({slide:k,role:"r",text:(s.list.kind==="flow"?"To sum up, the order is: ":"So, remember: ")+speak(joinList(ch))})}
    else{if(s.head)L.push({slide:k,role:"h",text:speak(s.head)});
      s.items.forEach(function(x,j){var n=s.start+j,t=speak(x.text);
        if(s.kind==="flow")t=(ORD[n]||("Step "+(n+1)))+", "+lc1(t);
        if(x.sub&&x.sub.length)t=t.replace(/\.$/,":")+" "+x.sub.map(speak).join(" ");
        L.push({slide:k,role:"i",item:j,text:t})})}});
  return {slides:slides,lines:L};
}
window.autoPlan=function(q){return plan(q).lines.map(function(l){return l.text})};

/* ---------- Layout ---------- */
function grid(n,kind){
  var top=kind==="flow"?196:200,bottom=640,rows,cols;
  if(kind==="checks")return null;
  if(n<=4){rows=1;cols=n}else if(n<=8){rows=2;cols=Math.ceil(n/2)}else{rows=3;cols=Math.ceil(n/3)}
  if(kind==="cards"&&n===4){rows=2;cols=2}
  var gapX=kind==="flow"?64:28,gapY=kind==="flow"?64:26,maxW=kind==="flow"?250:(cols<=2?440:330);
  var w=Math.min(maxW,(1080-(cols-1)*gapX)/cols),h=Math.min(rows===1?230:190,(bottom-top-(rows-1)*gapY)/rows);
  var x0=(W-(cols*w+(cols-1)*gapX))/2,y0=top+((bottom-top)-(rows*h+(rows-1)*gapY))/2,pos=[];
  for(var i=0;i<n;i++){var r=Math.floor(i/cols),c=i%cols;
    if(kind==="flow"&&r%2===1)c=cols-1-c;            /* snake so arrows stay short */
    pos.push({x:x0+c*(w+gapX),y:y0+r*(h+gapY),w:w,h:h,r:r})}
  return pos}
function arrow(a,b,k,id){var x1,y1,x2,y2;
  if(a.r===b.r){var dir=b.x>a.x?1:-1;y1=y2=a.y+a.h/2;x1=dir>0?a.x+a.w+8:a.x-8;x2=dir>0?b.x-10:b.x+b.w+10}
  else{x1=x2=a.x+a.w/2;y1=a.y+a.h+8;y2=b.y-10}
  var len=Math.hypot(x2-x1,y2-y1),ang=Math.atan2(y2-y1,x2-x1)*180/Math.PI;
  return '<g class="ax-ar" data-k="'+id+'" data-on="0" style="--len:'+len.toFixed(1)+'"><path d="M'+x1.toFixed(1)+' '+y1.toFixed(1)+'L'+x2.toFixed(1)+' '+y2.toFixed(1)+'"/>'+
    '<polygon points="0,-7 12,0 0,7" transform="translate('+x2.toFixed(1)+' '+y2.toFixed(1)+') rotate('+ang.toFixed(1)+')"/></g>'}

function slideHtml(q,topic,s,k,nSlides,oneLiner){
  var id="s"+k,tag='<span class="ax-tag">'+esc(q.id)+' · '+esc(topic.name)+'</span><span class="ax-pg">'+(k+1)+' / '+nSlides+'</span>';
  if(s.kind==="title")return '<section class="dx-scr ax ax-title" data-k="'+id+'" data-in="0"><span class="ax-ghost" aria-hidden="true">'+esc(topic.code)+'</span>'+
    '<div class="ax-tw"><span class="ax-eye">Interview question · '+esc(topic.name)+'</span><h2 class="ax-q">'+esc(q.q)+'</h2>'+
    '<div class="ax-meta"><span class="ax-pill">'+({E:"Easy",M:"Medium",H:"Hard"}[q.d])+'</span>'+(q.s?'<span class="ax-pill ax-sc">Scenario</span>':'')+'<span class="ax-pill ax-id">'+esc(q.id)+'</span></div></div></section>';
  var top='<header class="ax-hd">'+tag+'</header>';
  if(s.kind==="stmt"){var marks=(s.text.match(/\*\*(.+?)\*\*/g)||[]).length,t=plain(s.text),fs=t.length<90?44:t.length<170?36:t.length<260?30:25;
    var n=0,html=inlineHtml(s.text).replace(/<mark>/g,function(){return '<mark data-k="'+id+'m'+(n++)+'" data-on="0">'});
    return '<section class="dx-scr ax ax-stmt" data-k="'+id+'" data-in="0">'+top+'<div class="ax-sw"><span class="ax-kicker">'+(k===1?"In short":"Key point")+'</span>'+
      '<p class="ax-big" style="font-size:'+fs+'px">'+html+'</p></div></section>'}
  if(s.kind==="recap"){var it=s.list.items,flow=s.list.kind==="flow";
    return '<section class="dx-scr ax ax-recap" data-k="'+id+'" data-in="0">'+top+'<h3 class="ax-h">'+(flow?"The order to remember":"What to remember")+'</h3>'+
      '<div class="ax-chips">'+it.map(function(x,j){return (j&&flow?'<i class="ax-cha" data-k="'+id+'a'+j+'" data-on="0">→</i>':'')+
        '<span class="ax-chip" data-k="'+id+'c'+j+'" data-on="0">'+(flow?'<b>'+(j+1)+'</b>':'')+esc(chip(x))+'</span>'}).join("")+'</div>'+
      (oneLiner?'<div class="ax-one" data-k="'+id+'one" data-on="0"><span>In one line</span><p>'+inlineHtml(oneLiner)+'</p></div>':'')+'</section>'}
  var head=s.head?plain(s.head):(s.kind==="flow"?"Step by step":s.kind==="cards"?"Key points":"Checklist"),hs=head.length>70?26:head.length>40?31:36;
  var out='<section class="dx-scr ax ax-list ax-'+s.kind+'" data-k="'+id+'" data-in="0">'+top+'<h3 class="ax-h" style="font-size:'+hs+'px">'+esc(head)+'</h3>';
  if(s.kind==="checks"){out+='<ul class="ax-ck">'+s.items.map(function(x,j){return '<li data-k="'+id+'i'+j+'" data-st="0"><span class="ax-tick">'+window.DXI("check")+'</span><span>'+inlineHtml(x.text)+'</span></li>'}).join("")+'</ul>';return out+'</section>'}
  var pos=grid(s.items.length,s.kind),svg="";
  if(s.kind==="flow")for(var j=1;j<pos.length;j++)svg+=arrow(pos[j-1],pos[j],j,id+"a"+j);
  out+=svg?'<svg class="ax-svg" viewBox="0 0 1200 675" aria-hidden="true">'+svg+'</svg>':'';
  out+=s.items.map(function(x,j){var p=pos[j],det=[x.detail].concat(x.sub&&x.sub.length?[x.sub.map(plain).join(" · ")]:[]).filter(Boolean).join(" — "),f=fit(p.w,p.h,x.lead,det);
    return '<div class="ax-card" data-k="'+id+'i'+j+'" data-st="0" style="left:'+p.x.toFixed(1)+'px;top:'+p.y.toFixed(1)+'px;width:'+p.w.toFixed(1)+'px;height:'+p.h.toFixed(1)+'px">'+
      (s.kind==="flow"?'<span class="ax-n">'+(s.start+j+1)+'</span>':'<span class="ax-dot">'+window.DXI("check")+'</span>')+
      '<b class="ax-lead" style="font-size:'+f.lf+'px;-webkit-line-clamp:'+f.ll+'">'+esc(x.lead)+'</b>'+
      (det&&f.dl>0?'<span class="ax-det" style="-webkit-line-clamp:'+f.dl+'">'+esc(det)+'</span>':'')+'</div>'}).join("");
  return out+'</section>'}
/* Size a card's text to its box: shrink long titles, then give the detail whatever lines are left. */
function fit(w,h,lead,det){var lw=w-36-46,lf=21,ll;
  function lines(fs){return Math.ceil(lead.length*fs*.52/lw)}
  ll=lines(lf);if(ll>2){lf=18;ll=lines(lf)}if(ll>3){lf=16.5;ll=Math.min(4,lines(lf))}
  var leadH=Math.max(36,ll*lf*1.18),dl=Math.floor((h-34-leadH-8)/21.5);
  return {lf:lf,ll:ll,dl:det?Math.max(0,Math.min(6,dl)):0}}

/* ---------- Scene ---------- */
window.autoScene=function(q){
  var topic=null;(window.TOPICS||[]).forEach(function(t){if(t.id===q.t)topic=t});topic=topic||{name:"",code:""};
  var P=plan(q),S=P.slides,L=P.lines,firstList=null;
  S.forEach(function(s){if(!firstList&&s.head&&(s.kind==="flow"||s.kind==="cards"))firstList=s});
  var oneLiner=firstList?firstList.head:null;
  var d={title:q.q,auto:true,start:"s0",narration:[],actions:[],chapters:[],dur:0,
    html:function(){return S.map(function(s,k){return slideHtml(q,topic,s,k,S.length,oneLiner)}).join("")}};
  d.build=function(){
    var V=d.voice&&d.voice.segs||[],t=0,li=0,A=[],N=[],C=[];
    function dur(i){return V[i]?V[i].dur:Math.max(1300,words(L[i].text)*370)}
    function say(at){N.push([at,L[li].text]);var e=at+dur(li);li++;return e}
    S.forEach(function(s,k){var id="s"+k;
      var title=s.kind==="title"?"The question":s.kind==="stmt"?(k===1?"In short":"Key point"):s.kind==="recap"?"Recap":(s.head?plain(s.head):(s.kind==="flow"?"Step by step":"Key points"));
      if(title.length>44)title=title.slice(0,42).replace(/\s+\S*$/,"")+"…";
      var mine=s.kind==="title"?q.q:s.kind==="stmt"?plain(s.text):s.kind==="recap"?(oneLiner?"In one line: "+plain(oneLiner)+".":"Recap of the key points."):
        (s.items.length+(s.kind==="flow"?" steps: ":" points: ")+s.items.map(function(x){return chip(x)}).join(s.kind==="flow"?" → ":" · "));
      C.push({t:t,title:title,text:mine.length>260?mine.slice(0,257).replace(/\s+\S*$/,"")+"…":mine});
      A.push([t,"screen",id]);A.push([t+60,"set",id,"in","1"]);
      if(s.kind==="title"){A.push([t+300,"sfx","reveal"]);t=say(t+900)+700;return}
      if(s.kind==="stmt"){var m=(s.text.match(/\*\*(.+?)\*\*/g)||[]).length,st=t+700,e=say(st);
        for(var j=0;j<m;j++)A.push([st+Math.round((e-st)*(j+.5)/Math.max(1,m)),"set",id+"m"+j,"on","1"]);t=e+900;return}
      if(s.kind==="recap"){var n=s.list.items.length,st2=t+700,e2=say(st2),step=(e2-st2)/n;
        for(var c=0;c<n;c++){var at=st2+Math.round(step*c);if(c)A.push([at-120,"set",id+"a"+c,"on","1"]);A.push([at,"set",id+"c"+c,"on","1"]);A.push([at,"sfx","blip"])}
        if(oneLiner){A.push([e2+300,"set",id+"one","on","1"]);A.push([e2+300,"sfx","chime"]);t=e2+3200}else t=e2+1800;return}
      /* list slides */
      t+=600;
      if(s.head&&L[li]&&L[li].slide===k&&L[li].role==="h")t=say(t)+350;
      var zoom=s.kind!=="checks";
      s.items.forEach(function(x,j){var key=id+"i"+j;
        if(zoom)A.push([t,"cam",key,{z:s.items.length<=3?1.7:2.05,pad:46,quiet:j>0}]);
        if(j){A.push([t+150,"set",id+"i"+(j-1),"st","2"]);if(s.kind==="flow")A.push([t+60,"set",id+"a"+j,"on","1"])}
        A.push([t+250,"set",key,"st","1"]);A.push([t+250,"sfx","blip"]);
        t=say(t+450)+420});
      A.push([t,"set",id+"i"+(s.items.length-1),"st","2"]);
      if(zoom){A.push([t,"cam",null]);t+=2000}else t+=900});
    d.narration=N;d.actions=A;d.chapters=C;d.dur=t+1500};
  return d};
})();
