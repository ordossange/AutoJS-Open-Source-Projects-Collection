const fs=require('fs'),vm=require('vm'),assert=require('assert/strict'),{environment}=require('./test-native.cjs');
const h=environment();h.desk();h.action('build');h.tick(4000);const root=h.state.selected.id;
let d=h.state.definition;d.rings.forEach(r=>r.count=10);h.action('layout',{definition:d});h.action('build');h.tick(5000);
assert.equal([...h.db.values()].filter(p=>p.type==='Light'&&!p.localEntity).length,20);
vm.runInContext(fs.readFileSync('Auto-Undo.js','utf8'),h.ctx);h.tick(10000);
assert(!h.db.has(root));assert.equal([...h.db.values()].filter(p=>p.type==='Light').length,0);assert(h.logs.some(l=>l==='PAUTO UNDO OK'));
console.log('PASS actual undo script after resize: local cleanup and all managed additions removed; no orphan anchor or surplus fixtures.');
