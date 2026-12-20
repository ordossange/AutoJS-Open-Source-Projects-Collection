/* Scene engine: plays scripted walkthroughs over recreated app screens.
   A scene = { title, dur, start, html(), chapters:[{t,title,text}], actions:[[ms, verb, ...args]] }.
   Every action is a state change, so seeking = rebuild + replay actions instantly up to t. */
(function(){
"use strict";
var W=1200,H=675;
var SC=window.SCENES=window.SCENES||{};
var I={
  search:'<circle cx="7" cy="7" r="4.5"/><path d="M10.5 10.5L14 14"/>',
  plus:'<path d="M8 3v10M3 8h10"/>',
  bulb:'<path d="M6 12h4M6.5 14h3M8 2a4 4 0 0 0-2.5 7.1c.6.5 1 1.1 1 1.9h3c0-.8.4-1.4 1-1.9A4 4 0 0 0 8 2z"/>',
  gear:'<circle cx="8" cy="8" r="2.2"/><path d="M8 1.5v2M8 12.5v2M1.5 8h2M12.5 8h2M3.4 3.4l1.4 1.4M11.2 11.2l1.4 1.4M3.4 12.6l1.4-1.4M11.2 4.8l1.4-1.4"/>',
  help:'<circle cx="8" cy="8" r="6"/><path d="M6.3 6.2a1.8 1.8 0 1 1 2.4 1.7c-.5.2-.7.6-.7 1.1v.4M8 11.6v.2"/>',
  bell:'<path d="M4 11.5V7.5a4 4 0 0 1 8 0v4l1 1H3zM6.5 14h3"/>',
  home:'<path d="M2.5 7.5L8 3l5.5 4.5V13H9.5v-3h-3v3h-4z"/>',
  clock:'<circle cx="8" cy="8" r="5.5"/><path d="M8 5v3.2l2 1.3"/>',
  pin:'<path d="M9.5 2.5l4 4-2 1-2.5 2.5.5 2.5-1 1-6-6 1-1 2.5.5L8.5 4.5zM5 11l-2.5 2.5"/>',
  chart:'<path d="M3 13V8M6.5 13V4M10 13V7M13.5 13V10"/>',
  list:'<path d="M5.5 4.5h8M5.5 8h8M5.5 11.5h8M2.5 4.5h.5M2.5 8h.5M2.5 11.5h.5"/>',
  building:'<path d="M3 13.5V3h7v10.5M10 6.5h3v7M5 5.5h1M7.5 5.5h.5M5 8h1M7.5 8h.5M5 10.5h1M7.5 10.5h.5M2 13.5h12"/>',
  person:'<circle cx="8" cy="5.5" r="2.5"/><path d="M3 13.5c.6-2.6 2.6-4 5-4s4.4 1.4 5 4"/>',
  target:'<circle cx="8" cy="8" r="5.5"/><circle cx="8" cy="8" r="2.5"/>',
  trophy:'<path d="M5 2.5h6v3a3 3 0 0 1-6 0zM5 3.5H3a2 2 0 0 0 2 3M11 3.5h2a2 2 0 0 1-2 3M8 8.5v3M5.5 13.5h5M6.5 11.5h3"/>',
  doc:'<path d="M4 2h5l3 3v9H4zM9 2v3h3M6 8.5h4M6 11h4"/>',
  box:'<path d="M2.5 5L8 2.5 13.5 5v6L8 13.5 2.5 11zM2.5 5L8 7.5 13.5 5M8 7.5v6"/>',
  chev:'<path d="M4.5 6.5L8 10l3.5-3.5"/>',
  back:'<path d="M13 8H3.5M7 4.5L3.5 8 7 11.5"/>',
  save:'<path d="M3 3h8l2 2v8H3zM5.5 3v3h5V3M5 13V9.5h6V13"/>',
  lock:'<rect x="3.5" y="7" width="9" height="6.5" rx="1"/><path d="M5.5 7V5a2.5 2.5 0 0 1 5 0v2"/>',
  check:'<path d="M3.5 8.5l3 3 6-7"/>',
  x:'<path d="M4 4l8 8M12 4l-8 8"/>',
  ban:'<circle cx="8" cy="8" r="5.5"/><path d="M4.2 11.8l7.6-7.6"/>',
  users:'<circle cx="6" cy="6" r="2.2"/><path d="M2 13c.4-2.2 2-3.4 4-3.4s3.6 1.2 4 3.4"/><circle cx="11.2" cy="5.2" r="1.8"/><path d="M11 9.2c1.6.1 2.7 1.1 3 2.8"/>',
  table:'<rect x="2.5" y="3" width="11" height="10" rx="1"/><path d="M2.5 6.5h11M6.5 6.5v6.5"/>',
  flow:'<circle cx="4" cy="4" r="1.6"/><circle cx="12" cy="12" r="1.6"/><path d="M4 5.6V9a3 3 0 0 0 3 3h3.4"/>',
  apps:'<rect x="2.5" y="2.5" width="4.5" height="4.5" rx="1"/><rect x="9" y="2.5" width="4.5" height="4.5" rx="1"/><rect x="2.5" y="9" width="4.5" height="4.5" rx="1"/><rect x="9" y="9" width="4.5" height="4.5" rx="1"/>',
  book:'<path d="M2.5 3.5h4A1.5 1.5 0 0 1 8 5v8.5a1.5 1.5 0 0 0-1.5-1.5h-4zM13.5 3.5h-4A1.5 1.5 0 0 0 8 5v8.5a1.5 1.5 0 0 1 1.5-1.5h4z"/>',
  shield:'<path d="M8 2l5 2v4c0 3-2.2 5-5 6-2.8-1-5-3-5-6V4z"/>',
  more:'<circle cx="3.5" cy="8" r=".6"/><circle cx="8" cy="8" r=".6"/><circle cx="12.5" cy="8" r=".6"/>',
  refresh:'<path d="M13 8a5 5 0 1 1-1.5-3.5M13 3v3h-3"/>',
  phone:'<path d="M4 2.5h2l1 3-1.5 1a7 7 0 0 0 3 3l1-1.5 3 1v2a1.5 1.5 0 0 1-1.5 1.5C6.5 12.5 3.5 9.5 2.5 4A1.5 1.5 0 0 1 4 2.5z"/>',
  mail:'<rect x="2" y="3.5" width="12" height="9" rx="1"/><path d="M2.5 4.5L8 8.5l5.5-4"/>',
  note:'<path d="M3 2.5h10v8l-3 3H3zM10 13.5v-3h3"/>',
  task:'<rect x="2.5" y="2.5" width="11" height="11" rx="1.5"/><path d="M5 8l2 2 4-4"/>',
  edit:'<path d="M10.5 2.5l3 3L6 13H3v-3z"/>',
  money:'<rect x="1.5" y="4" width="13" height="8" rx="1"/><circle cx="8" cy="8" r="1.8"/>',
  menu:'<path d="M2.5 4.5h11M2.5 8h11M2.5 11.5h11"/>',
  waffle:'<path d="M3 3h.01M8 3h.01M13 3h.01M3 8h.01M8 8h.01M13 8h.01M3 13h.01M8 13h.01M13 13h.01" stroke-width="2.6"/>'
};
function ico(n,cls){return '<svg class="dx-i'+(cls?" "+cls:"")+'" viewBox="0 0 16 16" aria-hidden="true">'+(I[n]||"")+'</svg>'}
window.DXI=ico;

var PI={
  play:'<path d="M5 3.2v9.6L12.6 8z"/>',
  pause:'<path d="M4.2 3h2.6v10H4.2zM9.2 3h2.6v10H9.2z"/>',
  prev:'<path d="M3.5 3h1.8v10H3.5zM12.8 3.2v9.6L6 8z"/>',
  next:'<path d="M10.7 3h1.8v10h-1.8zM3.2 3.2v9.6L10 8z"/>',
  fs:'<path d="M2.5 6V2.5H6M10 2.5h3.5V6M13.5 10v3.5H10M6 13.5H2.5V10" fill="none" stroke="currentColor" stroke-width="1.6"/>',
  replay:'<path d="M3.2 8a4.8 4.8 0 1 0 1.5-3.5" fill="none" stroke="currentColor" stroke-width="1.6"/><path d="M2.6 2.2v3.6h3.6z"/>',
  vol:'<path d="M2 6h2.6L8 3v10L4.6 10H2z"/><path d="M10.4 5.6a3.2 3.2 0 0 1 0 4.8M12.2 3.8a5.6 5.6 0 0 1 0 8.4" fill="none" stroke="currentColor" stroke-width="1.4" stroke-linecap="round"/>',
  mute:'<path d="M2 6h2.6L8 3v10L4.6 10H2z"/><path d="M10.5 6l4 4M14.5 6l-4 4" fill="none" stroke="currentColor" stroke-width="1.4" stroke-linecap="round"/>',
  chk:'<path d="M3.5 8.5l3 3 6-7" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>'
};
var SA=window.SceneAudio||{prefs:{voice:false,music:false,sfx:false,subs:true,vol:.85},ensure:function(){},resume:function(){},suspend:function(){},sfx:function(){},
  musicStart:function(){},musicStop:function(){},musicOn:function(){return false},duck:function(){},set:function(){},on:function(){}};

/* Fit the timeline to the narration: when a line is longer than the gap to the next line, add time at its hold point. */
function prep(d){
  if(d._p)return d._p;
  if(d.build&&!d._built){d.build();d._built=true}
  var N=(d.narration||[]).map(function(n,i){var v=d.voice&&d.voice.segs&&d.voice.segs[i];
    return {at:n[0],text:n[1],hold:n[2],dur:v?v.dur:Math.round(n[1].split(/\s+/).length*370),src:v?v.src:null}});
  var ins=[];
  function map(t){var s=0;for(var j=0;j<ins.length;j++)if(t>=ins[j][0])s+=ins[j][1];return t+s}
  for(var i=0;i<N.length;i++){var a=N[i],last=i===N.length-1,nx=last?d.dur:N[i+1].at,need=a.dur+(last?1600:380),avail=map(nx)-map(a.at);
    if(avail<need){var h=a.hold!=null&&a.hold>a.at&&a.hold<=nx?a.hold:nx;ins.push([h,need-avail]);ins.sort(function(x,y){return x[0]-y[0]})}}
  var A=d.actions.map(function(a){var b=a.slice();b[0]=map(a[0]);return b});
  N.forEach(function(s,i){s.at=map(s.at);A.push([s.at,"say",i])});
  A.sort(function(x,y){return x[0]-y[0]});
  d._p={A:A,S:N,C:d.chapters.map(function(c){return {t:map(c.t),title:c.title,text:c.text}}),dur:map(d.dur),urls:[]};
  return d._p;
}
function blobUrl(p,i){if(p.urls[i])return p.urls[i];var s=p.S[i]&&p.S[i].src;if(!s)return null;
  try{var bin=atob(s.slice(s.indexOf(",")+1)),u=new Uint8Array(bin.length);for(var j=0;j<bin.length;j++)u[j]=bin.charCodeAt(j);
    p.urls[i]=URL.createObjectURL(new Blob([u],{type:"audio/mpeg"}))}catch(e){p.urls[i]=s}
  return p.urls[i]}
function pi(n,sz){sz=sz||16;return '<svg width="'+sz+'" height="'+sz+'" viewBox="0 0 16 16" fill="currentColor" aria-hidden="true">'+PI[n]+'</svg>'}
function esc(s){return String(s).replace(/&/g,"&amp;").replace(/</g,"&lt;").replace(/>/g,"&gt;").replace(/"/g,"&quot;")}
function fmt(ms){var s=Math.max(0,Math.round(ms/1000));return Math.floor(s/60)+":"+(s%60<10?"0":"")+(s%60)}
var players=[];

function tpl(d,id,p){
  var C=p.C,uid=id.replace(/[^A-Za-z0-9]/g,""),hasVoice=p.S.some(function(s){return s.src});
  d={title:d.title,dur:p.dur,label:d.auto?"Animated explainer":"Animated walkthrough"};
  function tg(k,label){return '<button type="button" class="pl-tg" data-snd="'+k+'" aria-pressed="'+!!SA.prefs[k]+'">'+pi("chk",12)+label+'</button>'}
  return '<div class="pl'+(SA.prefs.subs?" subs-on":"")+'">'+
   '<div class="pl-stage">'+
     '<div class="pl-fit" aria-hidden="true"><div class="pl-cam dx"></div></div>'+
     '<div class="pl-lower" aria-hidden="true"><span class="pl-ln"></span><b class="pl-lt"></b></div>'+
     '<div class="pl-sub" aria-hidden="true"><span></span></div>'+
     (d.label==="Animated walkthrough"?'<span class="pl-badge" aria-hidden="true">Recreated screens for learning</span>':'')+
     '<button type="button" class="pl-poster" aria-label="Play the walkthrough: '+esc(d.title)+'"><span class="pl-big">'+pi("play",30)+'</span>'+
       '<span class="pl-pt"><small>'+d.label+' · '+fmt(d.dur)+' · '+C.length+' steps'+(hasVoice?' · voice-over':'')+'</small><b>'+esc(d.title)+'</b>'+
       (hasVoice?'<em class="pl-hint">'+pi("vol",14)+'Sound on for narration and music</em>':'')+'</span></button>'+
     '<button type="button" class="pl-replay">'+pi("replay",15)+'Replay</button>'+
   '</div>'+
   '<div class="pl-ctrl">'+
     '<button type="button" class="pl-b pl-play" aria-label="Play">'+pi("play")+'</button>'+
     '<button type="button" class="pl-b" data-pl="prev" aria-label="Previous step">'+pi("prev")+'</button>'+
     '<button type="button" class="pl-b" data-pl="next" aria-label="Next step">'+pi("next")+'</button>'+
     '<span class="pl-time">0:00 / '+fmt(d.dur)+'</span>'+
     '<div class="pl-bar" role="slider" tabindex="0" aria-label="Seek" aria-valuemin="0" aria-valuemax="'+Math.round(d.dur/1000)+'" aria-valuenow="0">'+
       '<span class="pl-track"><span class="pl-fill"></span></span>'+
       C.slice(1).map(function(c){return '<i class="pl-tick" style="left:'+(c.t/d.dur*100).toFixed(2)+'%"></i>'}).join("")+
     '</div>'+
     '<select class="pl-speed" id="pl-speed-'+uid+'" aria-label="Playback speed"><option value="0.75">0.75×</option><option value="1" selected>1×</option><option value="1.25">1.25×</option><option value="1.5">1.5×</option></select>'+
     '<button type="button" class="pl-b pl-sndb" data-pl="snd" aria-expanded="false" aria-controls="pl-snd-'+uid+'" aria-label="Sound settings">'+pi("vol")+'</button>'+
     '<button type="button" class="pl-b" data-pl="fs" aria-label="Full screen">'+pi("fs")+'</button>'+
   '</div>'+
   '<div class="pl-snd" id="pl-snd-'+uid+'" hidden><span class="pl-sl">Sound</span>'+tg("voice","Voice-over")+tg("music","Music")+tg("sfx","Effects")+tg("subs","Subtitles")+
     '<label class="pl-vol" for="pl-vol-'+uid+'">Volume<input type="range" id="pl-vol-'+uid+'" min="0" max="100" step="1" value="'+Math.round(SA.prefs.vol*100)+'"></label></div>'+
   '<div class="pl-cap" aria-live="polite"><span class="pl-cn"></span><b class="pl-ct"></b><p class="pl-cx"></p></div>'+
   '<ol class="pl-chaps" aria-label="Steps">'+C.map(function(c,i){
     return '<li><button type="button" data-ch="'+i+'" title="'+esc(c.title)+'"><span class="pl-n">'+(i+1)+'</span><span class="pl-tt">'+esc(c.title)+'</span><span class="pl-tm">'+fmt(c.t)+'</span></button></li>'}).join("")+'</ol>'+
  '</div>';
}

function Player(host,id){
  var d=SC[id],self=this,p=prep(d);
  this.d=d;this.p=p;this.id=id;this.host=host;this.C=p.C;this.dur=p.dur;this.A=p.A;this.S=p.S;
  this.t=0;this.i=0;this.speed=1;this.playing=false;this.started=false;this.chap=-1;this.typing=[];this.vCur=-1;this.subIx=-2;
  this.view={tx:0,ty:0,s:1};this.fitS=1;
  host.innerHTML=tpl(d,id,p);
  var r=host.firstChild;this.root=r;
  this.stage=r.querySelector(".pl-stage");this.fit=r.querySelector(".pl-fit");this.cam=r.querySelector(".pl-cam");
  this.fill=r.querySelector(".pl-fill");this.bar=r.querySelector(".pl-bar");this.time=r.querySelector(".pl-time");
  this.pbtn=r.querySelector(".pl-play");this.lower=r.querySelector(".pl-lower");this.sub=r.querySelector(".pl-sub");
  this.sndb=r.querySelector(".pl-sndb");this.snd=r.querySelector(".pl-snd");
  this.tick=this.tick.bind(this);
  if(!document.fullscreenEnabled)r.querySelector('[data-pl="fs"]').hidden=true;
  this.reset();this.layout();
  if(window.ResizeObserver){this.ro=new ResizeObserver(function(){self.layout()});this.ro.observe(this.stage)}
  else{this.onResize=function(){self.layout()};window.addEventListener("resize",this.onResize)}
  r.addEventListener("click",function(e){self.onClick(e)});
  r.addEventListener("keydown",function(e){self.onKey(e)});
  r.querySelector(".pl-speed").addEventListener("change",function(e){self.setSpeed(+e.target.value)});
  r.querySelector(".pl-vol input").addEventListener("input",function(e){SA.set("vol",(+e.target.value)/100)});
  SA.on(function(k,v){if(!self.dead)self.onPref(k,v)});
  this.sndIcon();this.ui(true);
}
var P=Player.prototype;

P.k=function(key){return this.cam.querySelector('[data-k="'+key+'"]')};
P.rect=function(el){var x=0,y=0,e=el;while(e&&e!==this.cam){x+=e.offsetLeft;y+=e.offsetTop;e=e.offsetParent}return{x:x,y:y,w:el.offsetWidth,h:el.offsetHeight}};
P.reset=function(){
  this.cam.innerHTML=this.d.html()+'<div class="dx-ring"></div><div class="dx-tip" data-side="b"><span></span></div>'+
    '<div class="dx-cur"><svg viewBox="0 0 24 24"><path d="M4 2.5l14.5 9.2-6.3 1.2 3.7 6.9-2.6 1.4-3.7-6.9-4.6 4.3z"/></svg></div>';
  this.ring=this.cam.querySelector(".dx-ring");this.tip=this.cam.querySelector(".dx-tip");this.cur=this.cam.querySelector(".dx-cur");
  this.i=0;this.typing=[];this.curVis=false;this.ringVis=false;this.tipArgs=null;this.cx=W*.6;this.cy=H*.6;
  this.view={tx:0,ty:0,s:1};this.applyView();
  this.screen=this.k(this.d.start);this.screen.classList.add("on");
};
P.applyView=function(){var v=this.view;this.cam.style.transform="translate("+v.tx.toFixed(2)+"px,"+v.ty.toFixed(2)+"px) scale("+v.s.toFixed(4)+")";
  this.cam.style.setProperty("--px",(1/(v.s*this.fitS)).toFixed(4))};
P.layout=function(){var w=this.stage.clientWidth,h=this.stage.clientHeight;if(!w||!h)return;
  var s=Math.min(w/W,h/H);this.fitS=s;
  this.fit.style.transform="translate("+((w-W*s)/2).toFixed(2)+"px,"+((h-H*s)/2).toFixed(2)+"px) scale("+s.toFixed(5)+")";
  this.applyView();if(this.tipArgs)this.placeTip()};

P.camTo=function(key,o,quiet){o=o||{};var s=1,tx=0,ty=0,el=key&&this.k(key);
  if(el){var r=this.rect(el),pad=o.pad==null?36:o.pad,z=o.z||2.2;
    s=o.fit==="w"?Math.min(W/(r.w+pad*2),z):Math.min(W/(r.w+pad*2),H/(r.h+pad*2),z);s=Math.max(1,s);
    var cx=r.x+r.w*(o.x==null?.5:o.x),cy=r.y+r.h*(o.y==null?.5:o.y);
    tx=W/2-s*cx;ty=H/2-s*cy;tx=Math.min(0,Math.max(W-s*W,tx));ty=Math.min(0,Math.max(H-s*H,ty))}
  var v0=this.view;
  if(!quiet&&!o.quiet&&(Math.abs(v0.s-s)>.08||Math.abs(v0.tx-tx)>40||Math.abs(v0.ty-ty)>40))SA.sfx("whoosh");
  this.view={tx:tx,ty:ty,s:s};this.applyView()};
P.curTo=function(x,y,instant){var c=this.cur;
  if(!this.curVis&&!instant){c.style.transition="none";c.style.transform="translate("+(x+80)+"px,"+(y+100)+"px)";void c.offsetWidth;c.style.transition=""}
  this.curVis=true;c.classList.add("on");c.style.transform="translate("+x.toFixed(1)+"px,"+y.toFixed(1)+"px)";this.cx=x;this.cy=y};
P.ringTo=function(key,o){var g=this.ring,el=key&&this.k(key);
  if(!el){g.classList.remove("on");this.ringVis=false;return}
  o=o||{};var r=this.rect(el),px=1/(this.view.s*this.fitS),p=(o.pad==null?6:o.pad)*px;
  if(!this.ringVis)g.style.transition="none";
  g.style.left=(r.x-p)+"px";g.style.top=(r.y-p)+"px";g.style.width=(r.w+2*p)+"px";g.style.height=(r.h+2*p)+"px";
  g.classList.toggle("spot",o.spot!==false);
  if(!this.ringVis){void g.offsetWidth;g.style.transition=""}
  g.classList.add("on");this.ringVis=true};
P.tipTo=function(key,text,side){if(!key){this.tip.classList.remove("on");this.tipArgs=null;return}
  this.tipArgs={key:key,text:text,side:side||"b"};this.tip.firstChild.textContent=text;this.placeTip();this.tip.classList.add("on")};
P.placeTip=function(){var a=this.tipArgs,t=this.tip,v=this.view,el=this.k(a.key);if(!el)return;
  var px=1/(v.s*this.fitS),r=this.rect(el),eff=Math.max(13,Math.min(21,this.stage.clientWidth*0.0165));
  t.style.fontSize=(eff*px).toFixed(3)+"px";t.setAttribute("data-side",a.side);
  var tw=t.offsetWidth,th=t.offsetHeight,g=12*px,m=10*px,L,T;
  var vx0=-v.tx/v.s,vx1=(W-v.tx)/v.s,vy0=-v.ty/v.s,vy1=(H-v.ty)/v.s;
  if(a.side==="b"||a.side==="t"){var cx=r.x+r.w/2;L=Math.max(vx0+m,Math.min(vx1-m-tw,cx-tw/2));T=a.side==="b"?r.y+r.h+g:r.y-g-th;
    t.style.setProperty("--ax",Math.max(14*px,Math.min(tw-14*px,cx-L)).toFixed(2)+"px")}
  else{var cy=r.y+r.h/2;T=Math.max(vy0+m,Math.min(vy1-m-th,cy-th/2));L=a.side==="r"?r.x+r.w+g:r.x-g-tw;
    t.style.setProperty("--ay",Math.max(12*px,Math.min(th-12*px,cy-T)).toFixed(2)+"px")}
  t.style.left=L.toFixed(2)+"px";t.style.top=T.toFixed(2)+"px"};
P.click=function(key){var el=key&&this.k(key),rp=document.createElement("span");
  rp.className="dx-rip";rp.style.left=this.cx+"px";rp.style.top=this.cy+"px";this.cam.appendChild(rp);
  setTimeout(function(){if(rp.parentNode)rp.parentNode.removeChild(rp)},900);
  var c=this.cur;c.classList.add("down");setTimeout(function(){c.classList.remove("down")},170);
  if(el){el.classList.add("dx-press");setTimeout(function(){el.classList.remove("dx-press")},240)}};

P.apply=function(a,instant){var v=a[1],el;
  switch(v){
  case "screen":el=this.k(a[2]);if(!el)return;if(this.screen&&this.screen!==el){this.screen.classList.remove("on");if(!instant)SA.sfx("screen")}
    el.classList.add("on");this.screen=el;this.camTo(null,null,true);return;
  case "cam":this.camTo(a[2],a[3],instant);return;
  case "cur":el=this.k(a[2]);if(!el)return;var r=this.rect(el),o=a[3]||{};this.curTo(r.x+r.w*(o.x==null?.5:o.x),r.y+r.h*(o.y==null?.5:o.y),instant);return;
  case "hide":this.cur.classList.remove("on");this.curVis=false;return;
  case "click":if(!instant){this.click(a[2]);SA.sfx("click")}return;
  case "set":el=this.k(a[2]);if(el)el.setAttribute("data-"+a[3],a[4]);return;
  case "ring":this.ringTo(a[2],a[3]);return;
  case "call":this.tipTo(a[2],a[3],a[4]);if(a[2]&&!instant)SA.sfx("pop");return;
  case "type":el=this.k(a[2]);if(!el)return;el.textContent="";el.classList.add("dx-typing");this.typing.push({el:el,text:a[3],at:a[0],dur:a[4]||900,n:0});return;
  case "fx":if(instant)return;el=this.k(a[2]);if(!el)return;el.classList.remove(a[3]);void el.offsetWidth;el.classList.add(a[3]);return;
  case "sfx":if(!instant)SA.sfx(a[2]);return;
  case "say":if(!instant)this.say(a[2],0);return;
  }
};
P.run=function(instant){var A=this.A;
  while(this.i<A.length&&A[this.i][0]<=this.t){this.apply(A[this.i],instant);this.i++}
  for(var j=this.typing.length-1;j>=0;j--){var y=this.typing[j],f=Math.max(0,Math.min(1,(this.t-y.at)/y.dur)),n=Math.round(f*y.text.length);
    if(!instant&&n>y.n){for(var q=0;q<Math.min(2,n-y.n);q++)if(y.text.charAt(y.n+q)!==" ")SA.sfx("key")}
    y.n=n;y.el.textContent=y.text.slice(0,n);
    if(f>=1){y.el.classList.remove("dx-typing");this.typing.splice(j,1)}}
};
P.seek=function(t){t=Math.max(0,Math.min(this.dur,t));
  this.vStop();
  this.stage.classList.add("pl-instant");this.reset();this.t=t;this.run(true);void this.stage.offsetWidth;this.stage.classList.remove("pl-instant");
  this.started=true;this.root.classList.add("is-started");this.root.classList.toggle("is-ended",t>=this.dur);
  if(t>=this.dur&&this.playing)this.pause();
  if(!this.playing){clearTimeout(this.lt);this.lower.classList.remove("on")}
  else{this.vSync();this.musicCheck()}
  this.ui()};
P.play=function(){var self=this;if(this.t>=this.dur)this.seek(0);
  var fresh=!this.started||this.t<60;
  players.forEach(function(p){if(p!==self&&p.playing)p.pause()});
  this.playing=true;this.started=true;this.root.classList.add("is-started","is-playing");this.root.classList.remove("is-ended");
  SA.resume();this.vInit();this.musicCheck();
  if(this.vCur>-1&&SA.prefs.voice&&this.vEl){var pr=this.vEl.play();if(pr&&pr.catch)pr.catch(function(){})}else this.vSync();
  this.ui();if(fresh)this.lowerThird(this.chap);
  this.last=performance.now();cancelAnimationFrame(this.raf);this.raf=requestAnimationFrame(this.tick)};
P.pause=function(){this.playing=false;this.root.classList.remove("is-playing");cancelAnimationFrame(this.raf);
  if(this.vEl&&this.vCur>-1)this.vEl.pause();SA.suspend();this.ui()};
P.toggle=function(){if(this.playing)this.pause();else this.play()};
P.tick=function(now){
  if(!this.host.isConnected){this.destroy();return}
  var dt=Math.min(100,now-this.last);this.last=now;
  if(this.playing){this.t=Math.min(this.dur,this.t+dt*this.speed);this.run(false);
    if(this.t>=this.dur-2800&&SA.musicOn()&&!this.fading){this.fading=true;SA.musicStop(2.8)}
    if(this.t>=this.dur){this.playing=false;this.root.classList.remove("is-playing");this.root.classList.add("is-ended");this.vStop()}}
  this.ui();if(this.playing)this.raf=requestAnimationFrame(this.tick)};

/* ---------- Narration (one audio element, unlocked on the first play click) ---------- */
P.vInit=function(){if(this.vEl||!this.S.some(function(s){return s.src}))return;var el=new Audio(),self=this;el.preload="auto";this.vEl=el;
  el.addEventListener("ended",function(){if(self.vCur>-1){self.vCur=-1;SA.duck(false)}});
  try{var u=blobUrl(this.p,0);if(u){el.muted=true;el.src=u;el.setAttribute("data-seg","0");var pr=el.play();
    if(pr&&pr.then)pr.then(function(){if(self.vCur<0)el.pause();el.muted=false},function(){el.muted=false});else el.muted=false}}catch(e){}};
P.say=function(i,off){var s=this.S[i];if(!s||!s.src||!SA.prefs.voice)return;this.vInit();var el=this.vEl;if(!el)return;
  this.vCur=i;el.muted=false;
  if(el.getAttribute("data-seg")!==String(i)){el.src=blobUrl(this.p,i);el.setAttribute("data-seg",String(i))}
  var setT=function(){try{el.currentTime=off||0}catch(e){}};
  if(el.readyState>=1)setT();else el.addEventListener("loadedmetadata",setT,{once:true});
  el.defaultPlaybackRate=this.speed;el.playbackRate=this.speed;el.volume=Math.max(0,Math.min(1,SA.prefs.vol));
  if(this.playing){var pr=el.play();if(pr&&pr.catch)pr.catch(function(){})}
  SA.duck(true)};
P.vStop=function(){if(this.vEl&&this.vCur>-1)this.vEl.pause();if(this.vCur>-1)SA.duck(false);this.vCur=-1};
P.vSync=function(){var t=this.t;for(var i=0;i<this.S.length;i++){var s=this.S[i];if(t>=s.at&&t<s.at+s.dur-150){this.say(i,(t-s.at)/1000);return}}this.vStop()};
P.musicCheck=function(){if(this.t<this.dur-2800){this.fading=false;if(SA.prefs.music&&!SA.musicOn())SA.musicStart()}};
P.onPref=function(k,v){
  this.root.querySelectorAll('[data-snd="'+k+'"]').forEach(function(b){b.setAttribute("aria-pressed",String(!!v))});
  if(k==="voice"){if(!v)this.vStop();else if(this.playing)this.vSync()}
  if(k==="music"&&v&&this.playing)this.musicCheck();
  if(k==="vol"){if(this.vEl)this.vEl.volume=Math.max(0,Math.min(1,v));var r=this.root.querySelector(".pl-vol input");if(r&&document.activeElement!==r)r.value=Math.round(v*100)}
  if(k==="subs"){this.root.classList.toggle("subs-on",!!v);this.subIx=-2}
  this.sndIcon()};
P.sndIcon=function(){var pr=SA.prefs,muted=pr.vol<=0||(!pr.voice&&!pr.music&&!pr.sfx);
  if(this.sndMuted!==muted){this.sndMuted=muted;this.sndb.innerHTML=pi(muted?"mute":"vol")}};
P.go=function(i){i=Math.max(0,Math.min(this.C.length-1,i));this.seek(this.C[i].t);if(!this.playing)this.play();this.lowerThird(i)};
P.prev=function(){var c=Math.max(0,this.chap);if(this.t-this.C[c].t>1500)this.go(c);else this.go(c-1)};
P.next=function(){if(this.chap<this.C.length-1)this.go(this.chap+1);else this.seek(this.dur)};
P.setSpeed=function(v){this.speed=v||1;this.stage.style.setProperty("--k",String(1/this.speed));
  if(this.vEl){this.vEl.defaultPlaybackRate=this.speed;this.vEl.playbackRate=this.speed}};
P.lowerThird=function(i){var L=this.lower,c=this.C[i];if(!c)return;
  L.querySelector(".pl-ln").textContent=(i<9?"0":"")+(i+1);L.querySelector(".pl-lt").textContent=c.title;
  L.classList.add("on");clearTimeout(this.lt);this.lt=setTimeout(function(){L.classList.remove("on")},2800/this.speed)};
P.ui=function(force){var t=this.t,C=this.C,ch=0,r=this.root;
  for(var c=0;c<C.length;c++)if(C[c].t<=t+5)ch=c;
  this.fill.style.width=(this.dur?t/this.dur*100:0).toFixed(3)+"%";
  this.time.textContent=fmt(t)+" / "+fmt(this.dur);
  this.bar.setAttribute("aria-valuenow",String(Math.round(t/1000)));this.bar.setAttribute("aria-valuetext",fmt(t)+" of "+fmt(this.dur));
  if(this.pstate!==this.playing){this.pstate=this.playing;this.pbtn.innerHTML=pi(this.playing?"pause":"play");this.pbtn.setAttribute("aria-label",this.playing?"Pause":"Play")}
  var si=-1;if(this.started)for(var q=0;q<this.S.length;q++){var s=this.S[q];if(t>=s.at&&t<s.at+s.dur+250){si=q;break}}
  if(si!==this.subIx){this.subIx=si;if(si>-1)this.sub.firstChild.textContent=this.S[si].text;this.sub.classList.toggle("on",si>-1)}
  if(ch!==this.chap||force){var prev=this.chap;this.chap=ch;
    r.querySelector(".pl-cn").textContent="Step "+(ch+1)+" of "+C.length;
    r.querySelector(".pl-ct").textContent=C[ch].title;r.querySelector(".pl-cx").textContent=C[ch].text;
    r.querySelectorAll(".pl-chaps button").forEach(function(b,i){b.classList.toggle("cur",i===ch);b.classList.toggle("done",i<ch);
      if(i===ch)b.setAttribute("aria-current","step");else b.removeAttribute("aria-current")});
    if(this.playing&&prev>-1&&ch>prev)this.lowerThird(ch)}
};
P.onClick=function(e){var b=e.target.closest("button,.pl-bar,.pl-stage");if(!b||!this.root.contains(b))return;
  if(b.classList.contains("pl-poster")||b.classList.contains("pl-replay")){this.play();return}
  if(b.classList.contains("pl-play")){this.toggle();return}
  var a=b.getAttribute("data-pl");
  if(a==="prev"){this.prev();return}if(a==="next"){this.next();return}if(a==="fs"){this.fs();return}
  if(a==="snd"){var open=this.snd.hidden;this.snd.hidden=!open;b.setAttribute("aria-expanded",String(open));return}
  if(b.hasAttribute("data-snd")){var key=b.getAttribute("data-snd");SA.set(key,!SA.prefs[key]);if(SA.prefs[key]&&key!=="subs")SA.resume();return}
  if(b.hasAttribute("data-ch")){this.go(+b.getAttribute("data-ch"));return}
  if(b.classList.contains("pl-bar")){var rc=b.getBoundingClientRect();if(rc.width)this.seek((e.clientX-rc.left)/rc.width*this.dur);return}
  if(b.classList.contains("pl-stage"))this.toggle()};
P.onKey=function(e){var tg=e.target,tag=(tg.tagName||"").toLowerCase();
  if(tag==="select"||e.metaKey||e.ctrlKey||e.altKey)return;
  if(e.key===" "||e.key==="k"||e.key==="K"){e.stopPropagation();if(tag==="button"&&e.key===" ")return;e.preventDefault();this.toggle();return}
  if(tg.classList&&tg.classList.contains("pl-bar")){
    if(e.key==="ArrowRight")this.seek(this.t+5000);else if(e.key==="ArrowLeft")this.seek(this.t-5000);
    else if(e.key==="Home")this.seek(0);else if(e.key==="End")this.seek(this.dur);else return;
    e.preventDefault();e.stopPropagation();return}
  if(e.key==="ArrowRight"){e.preventDefault();e.stopPropagation();this.next()}
  else if(e.key==="ArrowLeft"){e.preventDefault();e.stopPropagation();this.prev()}};
P.fs=function(){var r=this.root;
  if(document.fullscreenElement===r){if(document.exitFullscreen)document.exitFullscreen()}
  else if(r.requestFullscreen){var p=r.requestFullscreen();if(p&&p.catch)p.catch(function(){})}};
P.destroy=function(){cancelAnimationFrame(this.raf);clearTimeout(this.lt);if(this.ro)this.ro.disconnect();if(this.onResize)window.removeEventListener("resize",this.onResize);
  if(this.playing){this.vStop();SA.musicStop(.6)}if(this.vEl){this.vEl.pause();this.vEl.removeAttribute("src")}this.playing=false;this.dead=true};
document.addEventListener("visibilitychange",function(){if(document.hidden)players.forEach(function(p){if(p.playing)p.pause()})});

window.mountScenes=function(root){
  players=players.filter(function(p){if(!p.host.isConnected){p.destroy();return false}return true});
  (root||document).querySelectorAll(".pl-host:not([data-ready])").forEach(function(h){var id=h.getAttribute("data-scene");if(!SC[id])return;
    h.setAttribute("data-ready","1");players.push(new Player(h,id))})};
window.pauseScenes=function(root){players.forEach(function(p){if(p.playing&&(!root||root.contains(p.host)))p.pause()})};
window.playScene=function(id){for(var i=0;i<players.length;i++){var p=players[i];if(p.id===id&&p.host.isConnected){p.play();return p}}return null};
})();
