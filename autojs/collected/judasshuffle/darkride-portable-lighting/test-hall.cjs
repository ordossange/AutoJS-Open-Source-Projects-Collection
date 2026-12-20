const fs=require('fs'),vm=require('vm'),assert=require('assert/strict'),{environment}=require('./test-native.cjs'),P=require('./Portable-Core.js');
const h=environment();for(const file of ['Portable-Core.js','Auto-Package.js','Portable-Auto.js'])vm.runInContext(fs.readFileSync(file,'utf8'),h.ctx);
const root=h.box.Entities.addEntity({type:'Box',name:'Measured hall',userData:JSON.stringify({rig:'dance-hall-static-v2'})});
const fixtures=[];
for(let i=0;i<39;i++){
 const floor=i<8,wall=i>=8&&i<10,audience=i>=10&&i<12,source={x:floor?(i%2?3.3:-4.1):wall?(i===8?-3:3):i*.1,y:3.2,z:floor?-2.5+(i>>1)*2:0};
 const p={type:'Light',parentID:'hall-building',localPosition:source,localRotation:{x:0,y:0,z:0,w:1},dimensions:{x:80,y:80,z:80},intensity:floor?33.6:wall?24:audience?42:7.2,color:{red:255,green:98,blue:0},cutoff:20,falloffRadius:.45,isSpotlight:true,visible:true};
 const id=h.box.Entities.addEntity({...p,name:'Hall fixture '+i,userData:'{}'});
 fixtures.push({id,name:'Hall fixture '+i,ring:floor?0:wall?1:null,index:floor?i:wall?i-8:0,properties:p,audience,
  sweep:floor||wall?{kind:wall?'wall':'floor',source,base:{x:-.5,y:-1.2,z:2},radiusX:2,radiusZ:3,phase:i*.7,period:46,index:i,color:p.color,power:p.intensity,angle:p.cutoff}:null});
}
let d=P.defaults();d.name='Dance Hall';d.music=true;d.palette.enabled=false;d.rings.forEach((r,i)=>{r.count=i?2:8;r.mode='original';r.power=1;});
let result;h.ctx.PortableAuto.install({root,definition:d,manifest:{v:2,root,kind:'hall',screen:'screen',fixtures}},(e,r)=>{assert.ifError(e);result=r;});h.tick(7000);assert(result,h.logs.join('\n'));
const locals=()=>[...h.db.values()].filter(p=>p.localEntity&&p.type==='Light');assert.equal(locals().length,39,h.logs.join('\n'));
for(let i=12;i<39;i++){let l=locals().find(l=>JSON.parse(l.userData).fixture===fixtures[i].id);assert.equal(l.intensity,7.2);assert.deepEqual(l.color,fixtures[i].properties.color);}
const domainCount=h.edits.filter(e=>!e.local).length;
for(let i=0;i<100;i++){h.feed(root,.9);h.tick(100);}assert.equal(h.edits.filter(e=>!e.local).length,domainCount,'hall renderer wrote domain/zone');
assert(h.logs.some(s=>s.includes('"music":true')));const original=locals().find(l=>JSON.parse(l.userData).fixture===fixtures[0].id);assert(original.intensity>8&&original.intensity<34);assert(original.cutoff>0&&original.cutoff<25);
d.controls[0][0]=.1;h.ctx.PortableAuto.save(root,d,{blackout:false,paused:false});h.tick(2000);
assert(Math.abs(locals().find(l=>JSON.parse(l.userData).fixture===fixtures[0].id).intensity-10.752)<.001);
const journal=JSON.parse(h.assets.get(result.undo));assert.equal(journal.before.length,40);assert.equal(journal.before.find(r=>r.id===root).patch.userData,JSON.stringify({rig:'dance-hall-static-v2'}));
h.ctx.PortableAuto.save(root,d,{blackout:false,paused:false,pad:{at:h.now,level:1,hue:.6}});h.tick(3000);
assert(locals().filter(l=>fixtures.find(f=>f.id===JSON.parse(l.userData).fixture)?.audience).every(l=>l.intensity>35),'hall MIDI pad did not raise the existing audience washes');
// Repeat installation preserves every domain fixture and the original journal.
let result2;h.ctx.PortableAuto.install({root,definition:d,manifest:result.manifest},(e,r)=>{assert.ifError(e);result2=r;});h.tick(6000);assert.equal(result2.undo,result.undo);assert.equal(locals().length,39);
h.ctx.PortableAuto.save(root,d,{blackout:true,paused:true});h.tick(2000);assert(locals().every(l=>l.intensity===0));
h.revoke();assert.doesNotThrow(()=>h.clients.get(root).object.unload(),'unload failed after world API revocation');assert.equal(locals().length,0);assert(fixtures.every(f=>h.db.get(f.id).visible===false));
console.log('PASS hall: all 39 established IDs; 27 steady fixtures preserved; reused measured movement/audio; local-only edits; group controls; blackout; immutable undo; repeated install; cleanup.');
