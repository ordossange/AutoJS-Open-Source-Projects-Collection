/* Scene audio: synthesized background music + interface sound effects (Web Audio), and shared sound preferences.
   Narration is pre-rendered speech played by the scene player; this module ducks the music under it. */
(function(){
"use strict";
var KEY="d365-scene-audio:v1";
var prefs={voice:true,music:true,sfx:true,subs:true,vol:0.9};
try{var raw=localStorage.getItem(KEY);if(raw){var p=JSON.parse(raw);for(var k in prefs)if(k in p)prefs[k]=p[k]}}catch(e){}
function save(){try{localStorage.setItem(KEY,JSON.stringify(prefs))}catch(e){}}

/* Measured: voice ≈ −21 dBFS RMS; music bus ≈ −31 dBFS RMS at 0.55, ducked to ≈ −38 under the voice. */
var LVL={music:0.55,sfx:0.55,duck:0.45};
var ctx=null,master,comp,musicBus,duckBus,sfxBus,noise=null,listeners=[];

function mtof(m){return 440*Math.pow(2,(m-69)/12)}
function makeNoise(c){var n=c.sampleRate*2,b=c.createBuffer(1,n,c.sampleRate),d=b.getChannelData(0);for(var i=0;i<n;i++)d[i]=Math.random()*2-1;return b}
function env(g,t,a,peak,d){g.gain.setValueAtTime(0.0001,t);g.gain.linearRampToValueAtTime(peak,t+a);g.gain.exponentialRampToValueAtTime(0.0001,t+a+d)}

function ensure(){
  if(ctx)return ctx;
  var C=window.AudioContext||window.webkitAudioContext;if(!C)return null;
  try{ctx=new C({latencyHint:"interactive"})}catch(e){try{ctx=new C()}catch(e2){return null}}
  comp=ctx.createDynamicsCompressor();comp.threshold.value=-16;comp.knee.value=12;comp.ratio.value=3;comp.attack.value=.006;comp.release.value=.2;
  master=ctx.createGain();master.gain.value=prefs.vol;
  comp.connect(master);master.connect(ctx.destination);
  musicBus=ctx.createGain();musicBus.gain.value=prefs.music?LVL.music:0;
  duckBus=ctx.createGain();duckBus.gain.value=1;
  musicBus.connect(duckBus);duckBus.connect(comp);
  sfxBus=ctx.createGain();sfxBus.gain.value=prefs.sfx?LVL.sfx:0;sfxBus.connect(comp);
  noise=makeNoise(ctx);
  return ctx;
}

/* ---------- Music: warm lo-fi loop, 84 BPM, IV–V–iii–vi in C ---------- */
var BPM=84,BEAT=60/BPM,EIGHTH=BEAT/2,BAR=BEAT*4;
var CH=[
  {pad:[53,57,60,64],bass:41,arp:[69,72,76,77]},  /* Fmaj7 */
  {pad:[55,59,62,64],bass:43,arp:[71,74,76,79]},  /* G6    */
  {pad:[52,55,59,62],bass:40,arp:[67,71,74,76]},  /* Em7   */
  {pad:[57,60,64,67],bass:45,arp:[72,76,79,81]}   /* Am7   */
];
var ARP=[0,2,1,3,2,1,3,1];
function Music(c,dest){this.c=c;this.dest=dest;this.on=false;this.step=0;this.next=0;
  this.out=c.createGain();this.out.gain.value=0;this.out.connect(dest);
  this.dly=c.createDelay(1.5);this.dly.delayTime.value=BEAT*.75;this.fb=c.createGain();this.fb.gain.value=.34;
  this.dlp=c.createBiquadFilter();this.dlp.type="lowpass";this.dlp.frequency.value=2400;
  this.dly.connect(this.dlp);this.dlp.connect(this.fb);this.fb.connect(this.dly);this.dlp.connect(this.out);
  this.padF=c.createBiquadFilter();this.padF.type="lowpass";this.padF.frequency.value=950;this.padF.Q.value=.4;this.padF.connect(this.out);
  this.noise=c===ctx?noise:makeNoise(c);
}
Music.prototype.pad=function(ch,t){var c=this.c,self=this;ch.pad.forEach(function(m,i){
  [-6,6].forEach(function(det,j){var o=c.createOscillator(),g=c.createGain();o.type=j?"sawtooth":"triangle";o.frequency.value=mtof(m);o.detune.value=det;
    g.gain.setValueAtTime(0.0001,t);g.gain.linearRampToValueAtTime(j?.010:.034,t+.9);g.gain.setValueAtTime(j?.010:.034,t+BAR-.25);g.gain.exponentialRampToValueAtTime(0.0001,t+BAR+1.4);
    o.connect(g);g.connect(self.padF);o.start(t);o.stop(t+BAR+1.5)})})};
Music.prototype.pluck=function(m,t,v){var c=this.c,o=c.createOscillator(),o2=c.createOscillator(),g=c.createGain(),f=c.createBiquadFilter();
  o.type="triangle";o.frequency.value=mtof(m);o2.type="sine";o2.frequency.value=mtof(m+12);
  f.type="lowpass";f.frequency.setValueAtTime(3600,t);f.frequency.exponentialRampToValueAtTime(900,t+.35);
  var g2=c.createGain();g2.gain.value=.25;
  env(g,t,.006,.075*v,.55);o.connect(f);o2.connect(g2);g2.connect(f);f.connect(g);g.connect(this.out);g.connect(this.dly);
  o.start(t);o2.start(t);o.stop(t+.7);o2.stop(t+.7)};
Music.prototype.bass=function(m,t,len){var c=this.c,o=c.createOscillator(),g=c.createGain();o.type="sine";o.frequency.value=mtof(m);
  g.gain.setValueAtTime(0.0001,t);g.gain.linearRampToValueAtTime(.16,t+.03);g.gain.exponentialRampToValueAtTime(0.0001,t+len);
  o.connect(g);g.connect(this.out);o.start(t);o.stop(t+len+.05)};
Music.prototype.hat=function(t,v){var c=this.c,s=c.createBufferSource(),f=c.createBiquadFilter(),g=c.createGain();
  s.buffer=this.noise;f.type="highpass";f.frequency.value=7500;env(g,t,.002,.018*v,.05);
  s.connect(f);f.connect(g);g.connect(this.out);s.start(t,Math.random());s.stop(t+.08)};
Music.prototype.kick=function(t){var c=this.c,o=c.createOscillator(),g=c.createGain();o.type="sine";
  o.frequency.setValueAtTime(110,t);o.frequency.exponentialRampToValueAtTime(42,t+.18);env(g,t,.004,.13,.28);
  o.connect(g);g.connect(this.out);o.start(t);o.stop(t+.35)};
Music.prototype.schedule=function(step,t){var bar=Math.floor(step/8)%4,pos=step%8,ch=CH[bar],loop=Math.floor(step/32);
  if(pos===0){this.pad(ch,t);this.bass(ch.bass,t,BEAT*1.7)}
  if(pos===4)this.bass(ch.bass+(bar%2?7:0),t,BEAT*1.4);
  if(loop>0||bar>1){ if(pos===0||pos===5)this.kick(t); if(pos%2===1)this.hat(t,pos===3||pos===7?1:.6) }
  var rest=(pos===7&&bar%2===1);
  if(!rest)this.pluck(ch.arp[ARP[pos]],t+(pos%2?.012:0),pos===0?1:.62+Math.random()*.2)};
Music.prototype.pump=function(){var c=this.c;while(this.next<c.currentTime+.4){this.schedule(this.step,this.next);this.next+=EIGHTH;this.step++}};
Music.prototype.start=function(){if(this.on)return;var c=this.c,self=this;this.on=true;this.step=0;this.next=c.currentTime+.08;
  this.out.gain.cancelScheduledValues(c.currentTime);this.out.gain.setValueAtTime(0.0001,c.currentTime);this.out.gain.linearRampToValueAtTime(1,c.currentTime+2.5);
  this.pump();this.timer=setInterval(function(){self.pump()},90)};
Music.prototype.stop=function(fade){var c=this.c,self=this;if(!this.on)return;this.on=false;fade=fade==null?1.2:fade;
  this.out.gain.cancelScheduledValues(c.currentTime);this.out.gain.setValueAtTime(this.out.gain.value,c.currentTime);this.out.gain.linearRampToValueAtTime(0.0001,c.currentTime+fade);
  var timer=this.timer;setTimeout(function(){if(!self.on)clearInterval(timer)},fade*1000+50)};
Music.prototype.renderUntil=function(sec){this.on=true;this.out.gain.value=1;this.next=.05;while(this.next<sec){this.schedule(this.step,this.next);this.next+=EIGHTH;this.step++}};

/* ---------- Sound effects ---------- */
function out(){return sfxBus}
var FX={
  click:function(c,t){var s=c.createBufferSource(),f=c.createBiquadFilter(),g=c.createGain();s.buffer=noise;f.type="bandpass";f.frequency.value=3200;f.Q.value=.9;
    env(g,t,.001,.55,.028);s.connect(f);f.connect(g);g.connect(out());s.start(t,Math.random());s.stop(t+.05);
    var o=c.createOscillator(),g2=c.createGain();o.type="sine";o.frequency.setValueAtTime(1900,t);o.frequency.exponentialRampToValueAtTime(900,t+.03);
    env(g2,t,.001,.22,.04);o.connect(g2);g2.connect(out());o.start(t);o.stop(t+.06);
    var o2=c.createOscillator(),g3=c.createGain();o2.type="sine";o2.frequency.value=150;env(g3,t,.001,.12,.035);o2.connect(g3);g3.connect(out());o2.start(t);o2.stop(t+.05)},
  key:function(c,t){var s=c.createBufferSource(),f=c.createBiquadFilter(),g=c.createGain();s.buffer=noise;f.type="bandpass";f.frequency.value=1800+Math.random()*2600;f.Q.value=1.4;
    env(g,t,.001,.32+Math.random()*.14,.03);s.connect(f);f.connect(g);g.connect(out());s.start(t,Math.random()*1.5);s.stop(t+.05);
    var o=c.createOscillator(),g2=c.createGain();o.type="sine";o.frequency.value=210+Math.random()*60;env(g2,t,.001,.09,.03);o.connect(g2);g2.connect(out());o.start(t);o.stop(t+.05)},
  whoosh:function(c,t,big){var s=c.createBufferSource(),f=c.createBiquadFilter(),g=c.createGain(),d=big?.95:.75;s.buffer=noise;f.type="bandpass";f.Q.value=.75;
    f.frequency.setValueAtTime(280,t);f.frequency.exponentialRampToValueAtTime(big?2600:1900,t+d*.45);f.frequency.exponentialRampToValueAtTime(420,t+d);
    g.gain.setValueAtTime(0.0001,t);g.gain.linearRampToValueAtTime(big?.26:.14,t+d*.42);g.gain.exponentialRampToValueAtTime(0.0001,t+d);
    s.connect(f);f.connect(g);g.connect(out());s.start(t,Math.random());s.stop(t+d+.05)},
  pop:function(c,t){var o=c.createOscillator(),g=c.createGain();o.type="sine";o.frequency.setValueAtTime(540,t);o.frequency.exponentialRampToValueAtTime(1020,t+.07);
    env(g,t,.004,.2,.13);o.connect(g);g.connect(out());o.start(t);o.stop(t+.2)},
  chime:function(c,t){[[1046.5,0],[1568,.09]].forEach(function(n){var o=c.createOscillator(),o2=c.createOscillator(),g=c.createGain(),g2=c.createGain();
    o.type="sine";o.frequency.value=n[0];o2.type="sine";o2.frequency.value=n[0]*2.01;g2.gain.value=.18;
    env(g,t+n[1],.005,.16,.9);o.connect(g);o2.connect(g2);g2.connect(g);g.connect(out());o.start(t+n[1]);o2.start(t+n[1]);o.stop(t+n[1]+1);o2.stop(t+n[1]+1)})},
  success:function(c,t){[[659.25,0],[987.77,.075],[1318.5,.15]].forEach(function(n){var o=c.createOscillator(),g=c.createGain();o.type="triangle";o.frequency.value=n[0];
    env(g,t+n[1],.004,.12,.42);o.connect(g);g.connect(out());o.start(t+n[1]);o.stop(t+n[1]+.5)})},
  swap:function(c,t){FX.whoosh(c,t,false);[[587.33,.05],[880,.14]].forEach(function(n){var o=c.createOscillator(),g=c.createGain();o.type="sine";o.frequency.value=n[0];
    env(g,t+n[1],.006,.11,.3);o.connect(g);g.connect(out());o.start(t+n[1]);o.stop(t+n[1]+.4)})},
  reveal:function(c,t){FX.whoosh(c,t,true);[523.25,659.25,783.99,1046.5].forEach(function(f,i){var o=c.createOscillator(),g=c.createGain();o.type="sine";o.frequency.value=f;
    env(g,t+.12+i*.07,.006,.11,.9);o.connect(g);g.connect(out());o.start(t+.12+i*.07);o.stop(t+1.2+i*.07)})},
  blip:function(c,t){var o=c.createOscillator(),g=c.createGain();o.type="sine";o.frequency.setValueAtTime(880,t);o.frequency.exponentialRampToValueAtTime(1175,t+.05);
    env(g,t,.003,.12,.12);o.connect(g);g.connect(out());o.start(t);o.stop(t+.18)}
};
FX.screen=function(c,t){FX.whoosh(c,t,true)};

var music=null;
window.SceneAudio={
  prefs:prefs,
  ensure:ensure,
  running:function(){return !!ctx&&ctx.state==="running"},
  resume:function(){var c=ensure();if(c&&c.state!=="running"){var p=c.resume();if(p&&p.catch)p.catch(function(){})}return c},
  suspend:function(){if(ctx&&ctx.state==="running"){var p=ctx.suspend();if(p&&p.catch)p.catch(function(){})}},
  sfx:function(name,arg){if(!prefs.sfx||!ctx||ctx.state!=="running"||!FX[name])return;try{FX[name](ctx,ctx.currentTime+.005,arg)}catch(e){}},
  musicStart:function(){var c=ensure();if(!c)return;if(!music)music=new Music(c,musicBus);music.start()},
  musicStop:function(fade){if(music)music.stop(fade)},
  musicOn:function(){return !!(music&&music.on)},
  duck:function(on){if(!ctx)return;var g=duckBus.gain;g.cancelScheduledValues(ctx.currentTime);g.setTargetAtTime(on?LVL.duck:1,ctx.currentTime,on?.12:.45)},
  set:function(k,v){prefs[k]=v;save();
    if(ctx){var now=ctx.currentTime;
      if(k==="vol"){master.gain.setTargetAtTime(v,now,.05)}
      if(k==="music"){musicBus.gain.setTargetAtTime(v?LVL.music:0,now,.15)}
      if(k==="sfx"){sfxBus.gain.setTargetAtTime(v?LVL.sfx:0,now,.05)}}
    listeners.forEach(function(fn){try{fn(k,v)}catch(e){}})},
  on:function(fn){listeners.push(fn)},
  /* Offline render for level checks: returns Float32Array of the music bus alone. */
  renderMusic:function(sec,sr){var O=window.OfflineAudioContext||window.webkitOfflineAudioContext;var oc=new O(1,Math.ceil(sec*sr),sr);
    var bus=oc.createGain();bus.gain.value=LVL.music;bus.connect(oc.destination);var m=new Music(oc,bus);m.renderUntil(sec);return oc.startRendering()}
};
})();
