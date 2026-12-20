const assert=require('assert/strict'),{environment}=require('./test-native.cjs');
const h=environment();h.desk();h.action('build');h.tick(5000);const root=h.state.selected.id;
const lights=()=>[...h.db.values()].filter(p=>p.type==='Light'&&p.localEntity),metadata=()=>JSON.parse(h.db.get(root).userData);
function cc(index,value,device=0,channel=1){h.midi.emit({type:11,device,channel,note:21+index,velocity:value});h.tick(300);}
cc(0,127);h.tick(4000);assert(lights().every(l=>Math.abs(l.intensity-96)<.01));assert.deepEqual(metadata().definition.c.map(a=>a[0]),[1,1]);
cc(0,0,1);cc(0,0,0,2);assert.deepEqual(metadata().definition.c.map(a=>a[0]),[1,1],'foreign MIDI device/channel drove lights');
h.action('control',{index:1,value:.5});h.tick(300);cc(1,120);assert.equal(h.state.definition.controls[0][1],.5,'hardware pickup jumped');
cc(1,64);assert(Math.abs(h.state.definition.controls[0][1]-.5)<.01,'matching hardware failed pickup');
h.action('target',{target:'ring2'});cc(3,127);assert.equal(metadata().definition.c[1][3],1);assert.equal(metadata().definition.c[0][3],null);
h.midi.emit({type:9,device:0,channel:10,note:36,velocity:127});h.tick(300);assert.equal(metadata().state.pad.level,1);
h.midi.emit({type:8,device:0,channel:10,note:36,velocity:0});h.tick(300);assert(!metadata().state.pad,'note-off left pad latched');
h.end();assert.equal(h.midi.size,0);
console.log('PASS MIDI input: CC mapping, device/channel isolation, pickup, group routing, velocity pad/release, persistent settings and callback cleanup.');
