import test from 'node:test';
import assert from 'node:assert/strict';
import {createServer} from 'node:http';
import {chromium} from 'playwright';
import {WebAdapter} from '../src/web.mjs';
import {config} from '../src/common.mjs';
test('本地模拟页面：报名→验证码局部坐标→成功；不访问真实报名接口',async()=>{
 let solves=0;
 const server=createServer(async(req,res)=>{
  if(req.url==='/vision'){let body='';for await(const c of req)body+=c;const j=JSON.parse(body);assert.ok(j.messages[0].content[1].image_url.url.startsWith('data:image/png;base64,'));solves++;res.setHeader('Content-Type','application/json');res.end(JSON.stringify({choices:[{message:{content:JSON.stringify({confidence:0.99,points:[{x:500,y:500}]})}}]}));return;}
  res.setHeader('Content-Type','text/html;charset=utf-8');res.end('<html><body><p>已报名0人/限额200人</p><button id="join" onclick="this.hidden=true;document.querySelector(\'.geetest_panel\').style.display=\'block\'">报名</button><div class="geetest_panel" style="display:none;position:absolute;left:200px;top:100px;width:400px;height:240px;background:#eee"><p>请点击中央目标</p><button style="position:absolute;left:180px;top:100px;width:40px;height:40px" onclick="document.querySelector(\'.geetest_panel\').style.display=\'none\';document.getElementById(\'done\').hidden=false">目标</button></div><p id="done" hidden>报名成功</p></body></html>');
 });await new Promise(r=>server.listen(0,'127.0.0.1',r));
 const browser=await chromium.launch({channel:'msedge',headless:true});
 try{const page=await browser.newPage();await page.goto('http://127.0.0.1:'+server.address().port);const c=await config();c.captcha.endpoint='http://127.0.0.1:'+server.address().port+'/vision';const adapter=new WebAdapter(c,{joined:async()=>false});adapter.pages.set('local-test',page);const result=await adapter.attempt({id:'local-test',name:'本地演练'});assert.equal(result.status,'success');assert.equal(solves,1);}finally{await browser.close();await new Promise(r=>server.close(r));}
});
