import test from 'node:test';
import assert from 'node:assert/strict';
import {parseNodes,byId} from '../src/android.mjs';
test('安卓控件按资源 ID 与层级定位',()=>{const nodes=parseNodes('<hierarchy><node text="" bounds="[0,0][1080,2400]"><node text="活动ID：12345678" resource-id="com.example:id/tvActivityId" bounds="[10,20][300,60]"/><node text="A &amp; B" bounds="[1,2][5,6]"/></node></hierarchy>');assert.equal(byId(nodes,'tvActivityId').text,'活动ID：12345678');assert.equal(nodes[1].parent,0);assert.equal(nodes[2].text,'A & B');assert.deepEqual(nodes[1].box,{x:10,y:20,width:290,height:40});});
