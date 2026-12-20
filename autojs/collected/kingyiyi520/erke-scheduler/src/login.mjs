import {chromium} from 'playwright';
import {mkdir} from 'node:fs/promises';
import path from 'node:path';
import {ROOT,DATA,config,lock,log} from './common.mjs';
const release=await lock('scheduler');const settings=await config();let context;
try{
 await mkdir(path.join(ROOT,'.profile'),{recursive:true});
 context=await chromium.launchPersistentContext(path.join(ROOT,'.profile'),{channel:settings.browserChannel,headless:false,locale:'zh-CN',timezoneId:'Asia/Shanghai',viewport:{width:1360,height:900}});
 const page=context.pages()[0]||await context.newPage();await page.goto('https://www.5idream.net/',{waitUntil:'domcontentloaded'});
 await log('请使用到梦空间 APP 扫码登录，会话保存在本机。');
 const login=page.locator('.loginBtn, .indexloginBtn').filter({visible:true}).first();if(await login.count())await login.click();
 const deadline=Date.now()+600000;let saved=false;
 while(Date.now()<deadline){
  await page.waitForTimeout(2000);const cookies=await context.cookies('https://www.5idream.net');
  if(cookies.some(c=>c.name==='dmkj_web_token'&&c.value)){
   await page.goto('https://www.5idream.net/activity/myactivity.html',{waitUntil:'domcontentloaded'});await page.waitForTimeout(1500);
   if(await page.locator('.loginquit').count()){await mkdir(DATA,{recursive:true});await context.storageState({path:path.join(DATA,'session.json')});saved=true;await log('已登录并保存本地会话。');break;}
  }
 }
 if(!saved)throw new Error('登录等待超时，未保存新会话。');
}finally{await context?.close();await release();}
