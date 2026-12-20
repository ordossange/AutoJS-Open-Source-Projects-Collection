import test from 'node:test';
import assert from 'node:assert/strict';
import {timestamp,beijing,normalizeActivity,eligible,taskKey} from '../src/common.mjs';
test('北京时间独立于电脑时区，准确到秒',()=>{assert.equal(timestamp('2026-11-03 10:40'),1793673600000);assert.equal(beijing(1793673600000),'2026-11-03 10:40:00');assert.equal(timestamp('2026-11-03T10:40:00+08:00'),1793673600000);});
test('不从不含年份的日期猜测报名时间',()=>{assert.throws(()=>timestamp('11-03 10:40'));assert.throws(()=>timestamp(''));assert.throws(()=>timestamp(null));});
test('同一时刻多个活动不能相互覆盖',()=>{const a={id:'1',startMs:1000,endMs:9000,status:'2',followed:true},b={...a,id:'2'};const history={[taskKey(a)]:{status:'success'}};assert.equal(eligible(a,history,1000,3),false);assert.equal(eligible(b,history,1000,3),true);});
test('提前、过期、已取消关注均不能报名',()=>{const a={id:'1',startMs:1000,endMs:9000,status:'2',followed:true};assert.equal(eligible(a,{},999,3),false);assert.equal(eligible(a,{},5000,3),false);assert.equal(eligible({...a,followed:false},{},1001,3),false);});
test('网站毫秒字符串正常处理，无效报名区间拒绝',()=>{const r={id:'1',name:'活动',joinstartdate:'1793673600000',joinenddate:'1793797200000',status:'2'};assert.equal(normalizeActivity(r).startBeijing,'2026-11-03 10:40:00');assert.throws(()=>normalizeActivity({...r,joinenddate:'1793673500000'}));});
