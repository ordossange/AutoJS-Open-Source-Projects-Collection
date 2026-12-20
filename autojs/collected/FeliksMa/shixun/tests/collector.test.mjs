import {test} from 'node:test';
import assert from 'node:assert/strict';
import vm from 'node:vm';
import {readFileSync} from 'node:fs';
const template=readFileSync(new URL('../public/collector-template.js',import.meta.url),'utf8');
function simulate({isLocked=false,wrongTitle=false,interrupt=false}={}) {
 let page=0,clicks=0,launches=0,scrolls=0,keyHandler;const saved={};
 const node=(t,top,bottom)=>({text:()=>t,bounds:()=>({top,bottom,width:()=>900,height:()=>bottom-top})});
 const collection=a=>({size:()=>a.length,get:i=>a[i]});
 const selector=()=>{let mode='all',value;return {textMatches(){return this},text(v){mode='text';value=v;return this},className(){mode='edit';return this},scrollable(){mode='scroll';return this},exists(){return mode==='edit'},find(){
  if(mode==='scroll')return collection([{bounds:()=>({top:250,bottom:1700,width:()=>900,height:()=>1450}),scrollBackward:()=>{scrolls++;page++;return true}}]);
  const nodes=[node(wrongTitle?'其他群':'测试群',50,100),node('WXTEST-A01-'+(page===0?'002':'001'),400,450)];
  return collection(mode==='text'?nodes.filter(n=>n.text()===value):nodes);
 }}};
 const context={Date,JSON,Math,String,Number,Error,auto:{service:true},dialogs:{confirm:()=>true},alert:()=>{},exit:()=>{throw 'SCRIPT_EXIT'},currentPackage:()=> 'com.tencent.mm',packageName:selector,context:{getSystemService:()=>({isKeyguardLocked:()=>isLocked})},device:{brand:'mock',model:'mock',sdkInt:34,height:2000,width:1000},app:{launchPackage:()=>{launches++;}},sleep:()=>{if(interrupt&&keyHandler)keyHandler()},events:{observeKey(){},onKeyDown(k,f){keyHandler=f},removeAllListeners(){}},files:{join:(...p)=>p.join('/'),getSdcardPath:()=>'/mock',ensureDir(){},write:(p,t)=>{saved[p]=t},cwd:()=>'/mock',exists:()=>false},storages:{create:()=>({get:(k,d)=>d})}};
 try{vm.runInNewContext(template.replace('/*__CONFIG__*/ {}',JSON.stringify({chat:'测试群',run:'A01',expected:2,pages:2})),context,{timeout:2000})}catch(e){if(e!=='SCRIPT_EXIT')throw e}
 return {report:JSON.parse(Object.values(saved)[0]),clicks,launches,scrolls};
}
test('locked device never launches WeChat',()=>{const r=simulate({isLocked:true});assert.equal(r.launches,0);assert.equal(r.report.screens.length,0);assert.match(r.report.stopReason,/锁屏/)});
test('wrong existing chat refuses capture',()=>{const r=simulate({wrongTitle:true});assert.equal(r.report.screens.length,0);assert.equal(r.scrolls,0);assert.match(r.report.stopReason,/其他聊天/)});
test('bounded capture saves both pages',()=>{const r=simulate();assert.equal(r.report.screens.length,2);assert.equal(r.scrolls,1);assert.equal(r.report.source,'autojs6');assert.equal(r.report.coverage,'unknown')});
test('stop key before capture preserves empty report and does not scroll',()=>{const r=simulate({interrupt:true});assert.equal(r.report.screens.length,0);assert.equal(r.scrolls,0);assert.match(r.report.stopReason,/音量/)});
