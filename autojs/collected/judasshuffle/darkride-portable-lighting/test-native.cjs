const fs=require('fs'),vm=require('vm'),crypto=require('crypto'),assert=require('assert/strict');
const P=require('./Portable-Core.js');
const signal=()=>{const callbacks=new Set();return {connect:f=>callbacks.add(f),disconnect:f=>callbacks.delete(f),emit(...args){for(const f of [...callbacks])f(...args);},get size(){return callbacks.size;}};};
function rotationBetween(a,b){let la=Math.hypot(a.x,a.y,a.z),lb=Math.hypot(b.x,b.y,b.z);a={x:a.x/la,y:a.y/la,z:a.z/la};b={x:b.x/lb,y:b.y/lb,z:b.z/lb};let dot=a.x*b.x+a.y*b.y+a.z*b.z;if(dot<-.99999)return {x:1,y:0,z:0,w:0};let q={x:a.y*b.z-a.z*b.y,y:a.z*b.x-a.x*b.z,z:a.x*b.y-a.y*b.x,w:1+dot},n=Math.hypot(q.x,q.y,q.z,q.w);return Object.fromEntries(Object.entries(q).map(([k,v])=>[k,v/n]));}
const copy=x=>JSON.parse(JSON.stringify(x));
function environment(){
 let now=100000,next=0,nextTimer=0,failUpload=false,canEdit=true,viewer='owner',revoked=false;
 const db=new Map(),store=new Map(),assets=new Map(),mappings=new Map(),clients=new Map(),timers=new Map(),edits=[],logs=[],bus=signal(),web=signal(),ending=signal(),domain=signal(),midi=signal();
 const identity={x:0,y:0,z:0,w:1};let panel;
 const Entities={canRez:()=>canEdit,canWriteAssets:()=>canEdit,
  findEntities:()=>[...db.values()].filter(p=>!p.localEntity).map(p=>p.id),getChildrenIDs:id=>[...db.values()].filter(p=>p.parentID===id).map(p=>p.id),
  getEntityProperties:id=>{if(revoked)return undefined;let p=db.get(id);if(!p)return {};p=copy(p);p.age=(now-p.born)/1000;return p;},
  addEntity:(props,host='domain')=>{const id='id-'+ ++next;db.set(id,{id,born:now,position:{x:100,y:20,z:300},rotation:identity,localEntity:host==='local',entityHostType:host,...copy(props)});return id;},
  editEntity:(id,patch)=>{assert(db.has(id),'editing absent '+id);assert(db.get(id).localEntity||canEdit,'unauthorized domain edit');
   if(patch.script!==undefined&&patch.script!==db.get(id).script){clients.get(id)?.object.unload();clients.delete(id);}
   edits.push({id,patch:copy(patch),local:db.get(id).localEntity});db.set(id,{...db.get(id),...copy(patch)});
   if(patch.script&&!clients.has(id))launch(id,patch.script);return id;},
  deleteEntity:id=>{clients.get(id)?.object.unload();clients.delete(id);db.delete(id);}};
 class FakeDate extends Date{constructor(...args){super(...(args.length?args:[now]));}static now(){return now;}}
 const box={Math,JSON,Array,Error,isFinite,Date:FakeDate,print:s=>logs.push(s),Entities,
  MyAvatar:{position:{x:100,y:20,z:300},orientation:identity,sessionUUID:viewer,goToLocation(p){this.position=copy(p);}},
  Quat:{rotationBetween,safeEulerAngles:()=>({y:0}),fromPitchYawRollDegrees:()=>identity},Vec3:{normalize:v=>{const n=Math.hypot(v.x,v.y,v.z);return {x:v.x/n,y:v.y/n,z:v.z/n};},subtract:(a,b)=>({x:a.x-b.x,y:a.y-b.y,z:a.z-b.z}),distance:(a,b)=>Math.hypot(a.x-b.x,a.y-b.y,a.z-b.z)},
  Settings:{getValue:(k,d)=>store.has(k)?store.get(k):d,setValue:(k,v)=>store.set(k,v)},
  Messages:{subscribe(){},unsubscribe(){},sendLocalMessage:(c,r)=>bus.emit(c,r,box.MyAvatar.sessionUUID,true),sendMessage:(c,r)=>bus.emit(c,r,box.MyAvatar.sessionUUID,false),messageReceived:bus},
  Window:{domainChanged:domain},Midi:{listMidiDevices:()=>['Launchkey Mini'],midiMessage:midi},
  Tablet:{getTablet:()=>({addButton:()=>({clicked:signal(),editProperties(){}}),removeButton(){}})},
  OverlayWebWindow:function(p){panel=this;Object.assign(this,p);this.setURL=v=>this.source=v;this.webEventReceived=web;this.visibleChanged=signal();this.setVisible=v=>this.visible=v;this.close=()=>{};this.emitScriptEvent=raw=>{const p=JSON.parse(raw);if(p.action==='state')this.state=p.state;else this.exported=p.text;};},
  Assets:{uploadData:(raw,cb)=>{if(failUpload){cb(null,null);return;}let h=crypto.createHash('sha256').update(raw).digest('hex');assets.set('atp:'+h,raw);cb('atp:'+h,h);},setMapping:(path,h,cb)=>{mappings.set('atp:'+path,'atp:'+h);cb(null);},downloadData:(url,cb)=>{const raw=assets.get(mappings.get(url)||url);cb(raw||'',{errorMessage:raw?'':'not found'});}},
  Script:{scriptEnding:ending,resolvePath:f=>f,load(){},stop(){},setInterval:(fn,ms)=>{let id=++nextTimer;timers.set(id,{fn,ms,at:now});return id;},clearInterval:id=>timers.delete(id),setTimeout:(fn,ms)=>{let id=++nextTimer;timers.set(id,{fn,ms,at:now,once:true});return id;},clearTimeout:id=>timers.delete(id)}};
 const ctx=vm.createContext(box);box.Script.include=file=>vm.runInContext(fs.readFileSync(file,'utf8'),ctx);
 function launch(id,url){let code=assets.get(mappings.get(url)||url);if(!code)return;let script=Object.create(box.Script),ownTimers=new Set();script.scriptEnding=signal();
  script.setInterval=(f,ms)=>{let t=box.Script.setInterval(f,ms);ownTimers.add(t);return t;};script.setTimeout=(f,ms)=>{let t=box.Script.setTimeout(f,ms);ownTimers.add(t);return t;};
  let local=vm.createContext({...box,Script:script}),C=vm.runInContext(code,local),object=new C();clients.set(id,{object,ownTimers});object.preload(id);
 }
 function tick(ms=100){for(let i=0;i<ms;i+=50){now+=50;for(const [id,t]of [...timers])if(timers.has(id)&&now-t.at>=t.ms){t.at=now;if(t.once)timers.delete(id);t.fn();}}}
 function desk(){vm.runInContext(fs.readFileSync('Portable-Lights.js','utf8'),ctx);}
 return {db,box,ctx,store,assets,mappings,clients,edits,logs,bus,domain,midi,timers,tick,desk,launch,ending,
  get state(){return panel?.state;},get exported(){return panel?.exported;},action(action,p={}){web.emit(JSON.stringify({type:'portable.desk',action,...p}));if(action==='build')tick(5000);},
  server(){},failUpload(v){failUpload=v;},permission(v){canEdit=v;},end(){ending.emit();},restart(session='new-session'){box.MyAvatar.sessionUUID=session;desk();},
  feed(root,energy=.5){const m=JSON.parse(db.get(root).userData),manifest=JSON.parse(assets.get(m.auto.manifest));let f={silent:false,energy,bass:energy,brightness:.5,mid:.3,treble:.2,onset:.1,flatness:.2,trend:0,beatId:1,tempoConfidence:.5,pitchConfidence:0,bpm:null,pitchHz:null,beatTime:null,stereo:null};bus.emit('darkride.shufflizer.music.v1',JSON.stringify({type:'shufflizer.music',v:1,sourceEntity:manifest.screen,sourceSession:box.MyAvatar.sessionUUID,session:'web',seq:now,epoch:1,t:now/1000,state:'playing',f}),box.MyAvatar.sessionUUID,true);},
  revoke(){revoked=true;for(const [id,p]of db)if(p.localEntity)db.delete(id);},get now(){return now;},P};
}
module.exports={environment,rotationBetween,signal};
