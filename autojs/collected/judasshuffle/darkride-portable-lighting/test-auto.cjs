const assert=require('assert/strict'),P=require('./Portable-Core.js'),{environment}=require('./test-native.cjs');
const copy=x=>JSON.parse(JSON.stringify(x));
function start(){const h=environment();h.db.set('hall',{id:'hall',type:'Light',name:'Foreign fixture',intensity:5,userData:'{}'});h.desk();return h;}
const d=P.defaults();assert.deepEqual(P.unpack(P.pack(d)),d);
for(const rx of [.5,4,30])for(const rz of [.5,4,30])for(const count of [1,6,16]){
 let p=P.positions({...d.rings[0],rx,rz,count});assert.equal(p.length,count);for(const v of p)assert(Math.abs(v.x*v.x/(rx*rx)+v.z*v.z/(rz*rz)-1)<.0001);
}
for(const [k,v]of [['count',17],['rx',0],['height',NaN],['cookie','file:///private']]){let x=P.defaults();x.rings[0][k]=v;assert.throws(()=>P.validate(x));}
const h=start();h.action('preview');assert(h.state.preview);h.action('cancel');assert.equal(h.db.size,1);
h.action('build');assert(h.state.selected,h.logs.join('\n'));const root=h.state.selected.id;h.tick(6000);
const lights=()=>[...h.db.values()].filter(p=>p.type==='Light'&&p.localEntity);
assert.equal(lights().length,12,h.logs.join('\n'));assert(lights().every(p=>p.intensity>2.9));
let originalIDs=[...h.db.values()].filter(p=>p.type==='Light'&&!p.localEntity&&p.id!=='hall').map(p=>p.id).sort();
assert(originalIDs.every(id=>h.db.get(id).visible===false&&h.db.get(id).intensity===0));
const nativeWrites=h.edits.length;h.tick(2000);assert(h.edits.slice(nativeWrites).every(e=>e.local),'runtime edited domain entities');
h.action('control',{index:0,value:1});h.tick(6000);assert(lights().every(p=>Math.abs(p.intensity-96)<.01));
h.action('blackout');h.tick(5000);assert(lights().every(p=>p.intensity===0));h.action('blackout');h.action('auto');h.tick(6000);
h.action('pause');h.tick(5000);let rotations=lights().map(p=>copy(p.localRotation));h.tick(1000);assert.deepEqual(lights().map(p=>p.localRotation),rotations);h.action('pause');
let before=h.db.size;h.action('build');h.tick(6000);assert.equal(h.db.size,before,'repeat update duplicated lights');assert.deepEqual([...h.db.values()].filter(p=>p.type==='Light'&&!p.localEntity&&p.id!=='hall').map(p=>p.id).sort(),originalIDs);
h.end();for(const c of h.clients.values())c.object.unload();assert.equal(lights().length,0);
h.box.MyAvatar.sessionUUID='new-login';for(const [id,p]of [...h.db])if(p.script)h.launch(id,p.script);h.tick(6000);assert.equal(lights().length,12);
h.restart('new-login');h.tick(1000);assert(h.state.bound,'new login required publisher rebind');
h.action('control',{index:0,value:.2});h.tick(6000);assert(lights().every(p=>Math.abs(p.intensity-3.84)<.01));
let md=copy(h.state.definition);md.music=true;h.action('layout',{definition:md});h.action('build');h.action('auto');
for(let i=0;i<80;i++){h.feed(root,0);h.tick(100);}assert(lights().every(p=>Math.abs(p.intensity-.6)<.02));
h.action('control',{index:0,value:1});for(let i=0;i<80;i++){h.feed(root,0);h.tick(100);}assert(lights().every(p=>p.intensity>95.9));
const persisted=h.db.get(root).userData;h.bus.emit(P.CHANNEL,JSON.stringify({root,blackout:true,controls:[[0],[0]]}),'attacker',false);h.tick(500);assert.equal(h.db.get(root).userData,persisted);
h.action('fixture-select',{index:0});const f=h.state.fixtures[0],p=f.properties;
h.action('fixture-save',{fixture:{name:'Named fixture',position:p.localPosition,intensity:7,cutoff:18,falloffRadius:2,color:'#ff0000',cookie:'atp:test'}});h.tick(7000);
assert.equal(h.state.fixtures[0].name,'Named fixture');const tagged=lights().find(l=>JSON.parse(l.userData).fixture===f.id);assert.equal(JSON.parse(tagged.userData).cookie,'atp:test');
h.box.Entities.deleteEntity(lights()[0].id);h.tick(2000);assert.equal(lights().length,12);
let oldLocal=lights().map(l=>l.id);h.clients.get(root).object.preload(root);h.tick(2000);assert.equal(lights().length,12);assert(oldLocal.every(id=>!h.db.has(id)));
h.box.MyAvatar.position={x:10000,y:0,z:0};h.tick(1000);assert.equal(lights().length,0);h.box.MyAvatar.position={x:100,y:20,z:300};h.tick(2000);assert.equal(lights().length,12);
const stored=copy(h.db.get('hall'));h.permission(false);h.action('control',{index:0,value:.8});h.tick(1000);assert(h.state.notice.includes('permission'));assert.deepEqual(h.db.get('hall'),stored);
h.permission(true);h.end();h.clients.get(root).object.unload();assert.equal(lights().length,0);
const failure=start();failure.failUpload(true);failure.action('build');assert.equal(failure.db.size,1,'upload failure leaked domain fixtures');assert(failure.state.notice.includes('upload failed'));
console.log('PASS automatic rigs: ID reuse; no duplicate illumination; client-only animation; login reconnection; persistent controls; audio/stale fallback; manual intensity; fixture edits; permissions; local cleanup/recovery; upload rollback.');
module.exports={start};
