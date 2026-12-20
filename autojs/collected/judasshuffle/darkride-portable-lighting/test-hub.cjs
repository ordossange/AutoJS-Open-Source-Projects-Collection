const fs=require('fs'),vm=require('vm'),assert=require('assert/strict'),{environment}=require('./test-native.cjs');
const h=environment();vm.runInContext(fs.readFileSync('Auto-Package.js','utf8'),h.ctx);
// Entity Script.load must not be needed for automatically hosting the desk.
h.box.Script.load=undefined;
const hub=h.box.Entities.addEntity({type:'Box',name:'registry'}),url='atp:hub';h.assets.set(url,h.ctx.PortableAssets.hub);
h.launch(hub,url);h.tick(1000);assert(!h.state);assert(h.logs.some(l=>l.includes('REGISTRY READY')));
h.clients.get(hub).object.unload();const buttons=h.bus.size;h.tick(5000);assert.equal(h.bus.size,buttons);
console.log('PASS persistent registry, without world-to-personal script loading or hardware access.');
