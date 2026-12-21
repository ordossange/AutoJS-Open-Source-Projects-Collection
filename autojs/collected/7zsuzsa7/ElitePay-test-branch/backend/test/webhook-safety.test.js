'use strict';
const test = require('node:test');
const assert = require('node:assert/strict');
require('./helpers/testDb').claimSync(__filename);
const { EventEmitter } = require('events');
const { validateNotifyUrl } = require('../src/utils/urlSafety');
const { post,resolvePublic } = require('../src/utils/safeWebhook');

test('reject non-public literal addresses including mapped IPv6',()=>{
  for (const host of ['127.0.0.1','2130706433','0x7f000001','10.1.2.3','172.16.0.1','192.168.0.1','169.254.169.254','[::1]','[::ffff:127.0.0.1]','[fc00::1]','[fe80::1]','0.0.0.0','localhost']) {
    assert.ok(validateNotifyUrl(`http://${host}/`),host);
  }
  assert.equal(validateNotifyUrl('https://merchant.example/notify'),null);
  assert.ok(validateNotifyUrl('https://user:pass@merchant.example/'));
});
test('all DNS answers must be public',async()=>{
  await assert.rejects(resolvePublic('merchant.example',async()=>[{address:'8.8.8.8',family:4},{address:'127.0.0.1',family:4}]),/Unsafe/);
});
test('pins checked addresses; retains hostname and does not follow redirects',async()=>{
  let resolves=0;
  let sent;
  const result=await post('https://merchant.example/notify',{ok:true},{
    lookup:async()=>{resolves++;return [{address:'8.8.8.8',family:4}];},
    request:(options,callback)=>{
      sent=options;
      const req=new EventEmitter();req.destroy=()=>{};
      req.end=()=>{const res=new EventEmitter();res.statusCode=302;res.headers={location:'http://127.0.0.1'};callback(res);queueMicrotask(()=>res.emit('end'));};
      return req;
    },
  });
  assert.equal(result.status,302);
  assert.equal(resolves,1);
  assert.equal(sent.hostname,'merchant.example');
  sent.lookup('merchant.example',{},(err,ip)=>{assert.equal(err,null);assert.equal(ip,'8.8.8.8');});
});
test('DNS resolution is covered by overall deadline',async()=>{
  let called=false;
  const result=await post('https://merchant.example/notify',{}, {lookup:()=>new Promise(()=>{}),timeoutMs:10,request:()=>{called=true;}});
  assert.equal(result.status,0);
  assert.match(result.body,/deadline/);
  assert.equal(called,false);
});
test('oversized and aborted response bodies fail safely',async()=>{
  for (const mode of ['large','aborted']) {
    const result=await post('https://merchant.example/notify',{}, {
      lookup:async()=>[{address:'8.8.8.8',family:4}],maxBytes:10,
      request:(_options,callback)=>{
        const req=new EventEmitter();req.destroy=()=>{};
        req.end=()=>{const res=new EventEmitter();res.statusCode=200;res.destroy=()=>{};callback(res);
          queueMicrotask(()=>mode==='large'?res.emit('data',Buffer.alloc(11)):res.emit('aborted'));};
        return req;
      },
    });
    assert.equal(result.status,0);
  }
});
