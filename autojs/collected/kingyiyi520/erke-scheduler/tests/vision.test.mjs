import test from 'node:test';
import assert from 'node:assert/strict';
import {parseAnswer,mapPoint} from '../src/vision.mjs';
import {SUCCESS} from '../src/web.mjs';
test('模型坐标只接受有效范围',()=>{assert.throws(()=>parseAnswer('{"confidence":0.9,"points":[{"x":1001,"y":1}]}'));assert.throws(()=>parseAnswer('{"points":[]}'));assert.equal(parseAnswer('{"confidence":0.4,"points":[]}').points.length,0);});
test('验证码截图坐标映射包含裁剪偏移',()=>{assert.deepEqual(mapPoint({x:500,y:250},{x:300,y:100,width:800,height:400}),{x:700,y:200});});
test('活动累计报名人数不能误判本人的报名成功',()=>{assert.equal(SUCCESS.test('已报名0人/限额200人'),false);assert.equal(SUCCESS.test('报名成功'),true);assert.equal(SUCCESS.test('取消报名'),true);});
