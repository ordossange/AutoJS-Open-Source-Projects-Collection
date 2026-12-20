import { execFile } from 'node:child_process';
import { promisify } from 'node:util';
import { mkdir,writeFile,access } from 'node:fs/promises';
import path from 'node:path';
import { ROOT,sleep,log } from './common.mjs';
import {solveImage,mapPoint} from './vision.mjs';
const exec=promisify(execFile);
function decode(s){return s.replace(/&quot;/g,'"').replace(/&apos;/g,"'").replace(/&lt;/g,'<').replace(/&gt;/g,'>').replace(/&#(x[0-9a-f]+|\d+);/gi,(_,n)=>String.fromCodePoint(n[0]==='x'?parseInt(n.slice(1),16):Number(n))).replace(/&amp;/g,'&');}
export function parseNodes(xml){
 const nodes=[],stack=[];
 for(const m of xml.matchAll(/<node\b[^>]*>|<\/node>/g)){
  if(m[0].startsWith('</')){stack.pop();continue;}
  const a={};for(const p of m[0].matchAll(/([\w-]+)="([^"]*)"/g))a[p[1]]=decode(p[2]);
  const b=(a.bounds||'').match(/^\[(\d+),(\d+)\]\[(\d+),(\d+)\]$/);
  const n={...a,index:nodes.length,parent:stack.at(-1)??null,box:b?{x:+b[1],y:+b[2],width:+b[3]-b[1],height:+b[4]-b[2]}:null};nodes.push(n);
  if(!m[0].endsWith('/>'))stack.push(n.index);
 }
 return nodes;
}
export const byId=(nodes,id)=>nodes.find(n=>n['resource-id']?.endsWith('/'+id));
export class AndroidAdapter {
 constructor(settings,site){this.settings=settings;this.site=site;this.prepared=new Map();}
 async command(args,binary=false){return (await exec(this.adb,[...(this.serial?['-s',this.serial]:[]),...args],{encoding:binary?'buffer':'utf8',maxBuffer:24*1024*1024,windowsHide:true,timeout:20000})).stdout;}
 async open(){
  this.adb=this.settings.android.adbPath||path.join(ROOT,'.local','adb','adb.exe');await access(this.adb);
  const list=await this.command(['devices']);const devices=list.split(/\r?\n/).map(l=>l.trim().split(/\s+/)).filter(a=>a[1]==='device');
  this.serial=this.settings.android.serial||(devices.length===1?devices[0][0]:'');if(!this.serial)throw new Error('请连接并授权一台安卓手机；多设备时请配置 android.serial。');
  this.pkg=this.settings.android.packageName||'com.jingcai.apps.qualitydev';
  const installed=await this.command(['shell','pm','path',this.pkg]);if(!installed.includes('package:'))throw new Error('手机未安装到梦空间。');
  return this;
 }
 async dump(){await this.command(['shell','uiautomator','dump','/sdcard/erke-window.xml']);return parseNodes(await this.command(['shell','cat','/sdcard/erke-window.xml']));}
 async screenshot(){return this.command(['exec-out','screencap','-p'],true);}
 async tap(node,nodes=[]){if(!node?.box||node.enabled==='false')throw new Error('目标控件不可点击');let target=node;while(target.clickable!=='true'&&target.parent!==null&&nodes[target.parent])target=nodes[target.parent];if(!target.box||target.box.width>node.box.width*4)target=node;const b=target.box;await this.command(['shell','input','tap',String(Math.round(b.x+b.width/2)),String(Math.round(b.y+b.height/2))]);}
 async back(){await this.command(['shell','input','keyevent','4']);await sleep(400);}
 async foreground(){const dump=await this.command(['shell','dumpsys','window']);const line=dump.split(String.fromCharCode(10)).find(s=>s.includes('mCurrentFocus='))||'';if(!line.includes(this.pkg))throw new Error('到梦空间不在前台，请解锁手机并打开 APP。');}
 async followList(){
  await this.command(['shell','monkey','-p',this.pkg,'-c','android.intent.category.LAUNCHER','1']);await sleep(700);
  for(let attempt=0;attempt<7;attempt++){
   const nodes=await this.dump();const tab=byId(nodes,'radio_special');
   if(tab){if(tab.checked!=='true'){await this.tap(tab,nodes);await sleep(700);}return;}
   const myActivity=nodes.find(n=>n.text==='我的活动');if(myActivity){await this.tap(myActivity,nodes);await sleep(600);continue;}
   const mine=nodes.find(n=>n.text==='我的'&&n['resource-id']?.endsWith('/tab_view_title'));if(mine){await this.tap(mine,nodes);await sleep(500);continue;}
   await this.back();
  }
  throw new Error('未找到“我的活动 → 收藏”，请在手机上打开该页面。');
 }
 async prepare(a){
  let nodes=await this.dump();let id=byId(nodes,'tvActivityId');
  if(id?.text?.match(/\d+/)?.[0]===a.id){this.prepared.set(a.id,true);return;}
  await this.followList();
  for(let scroll=0;scroll<this.settings.android.maxScrolls;scroll++){
   nodes=await this.dump();const title=nodes.find(n=>n['resource-id']?.endsWith('/tv_activity_name')&&n.text===a.name);
   if(title){
    const detail=nodes.filter(n=>n['resource-id']?.endsWith('/tv_tag_aa')&&n.text==='活动详情'&&n.box?.y>=title.box.y).sort((a,b)=>a.box.y-b.box.y)[0];
    await this.tap(detail||title,nodes);await sleep(600);nodes=await this.dump();id=byId(nodes,'tvActivityId');
    if(id?.text?.match(/\d+/)?.[0]!==a.id)throw new Error('活动 ID 核验失败，未点击报名。');
    this.prepared.set(a.id,true);await log('安卓已打开并核对活动：'+a.id);return;
   }
   const area=nodes.find(n=>n.scrollable==='true'&&n.box?.height>400);if(!area)break;const b=area.box;
   await this.command(['shell','input','swipe',String(Math.round(b.x+b.width/2)),String(Math.round(b.y+b.height*.85)),String(Math.round(b.x+b.width/2)),String(Math.round(b.y+b.height*.2)),'350']);await sleep(400);
  }
  throw new Error('手机收藏列表未找到目标活动，请检查账号和收藏状态。');
 }
 isCaptcha(nodes){return nodes.some(n=>/请完成安全验证|安全验证|请点击.*|请依次点击.*|人机验证/.test(n.text||'')&&n.box?.width>0);}
 async handleCaptcha(nodes){
  const {PNG}=await import('pngjs');
  const original=await this.screenshot();const img=PNG.sync.read(original);
  const webview=nodes.filter(n=>n.class==='android.webkit.WebView'&&n.box?.width>200&&n.box?.height>200).sort((a,b)=>a.box.width*a.box.height-b.box.width*b.box.height)[0];
  const box=webview?.box||{x:0,y:0,width:img.width,height:img.height};
  const crop=new PNG({width:box.width,height:box.height});PNG.bitblt(img,crop,box.x,box.y,box.width,box.height,0,0);
  const answer=await solveImage(PNG.sync.write(crop),{hint:nodes.filter(n=>/请.*点击/.test(n.text)).map(n=>n.text).join(' '),settings:this.settings.captcha});
  await log('安卓验证码识别完成。',{confidence:answer.confidence,accepted:answer.accepted});
  if(!answer.accepted)throw new Error('无法可靠识别验证码，请在手机上手动验证。');
  await this.foreground();
  const now=await this.dump();if(!this.isCaptcha(now))throw new Error('验证码界面已变化，取消点击。');
  const checkImage=PNG.sync.read(await this.screenshot());
  const checkCrop=new PNG({width:box.width,height:box.height});
  PNG.bitblt(checkImage,checkCrop,box.x,box.y,box.width,box.height,0,0);
  if(!crop.data.equals(checkCrop.data))throw new Error('验证码截图在识别期间发生变化，取消旧坐标点击。');
  for(const p of answer.points){const xy=mapPoint(p,box);await this.command(['shell','input','tap',String(Math.round(xy.x)),String(Math.round(xy.y))]);await sleep(250);}
  await sleep(1000);
 }
 async attempt(a){
  await this.prepare(a);await this.foreground();if(await this.site.joined(a.id))return {status:'success',evidence:'myjoin-before-submit'};
  let clicked=false,captchaAttempts=0,submitClicks=0,refreshed=false;const deadline=Date.now()+this.settings.captcha.manualWaitSeconds*1000;
  while(Date.now()<deadline){
   const nodes=await this.dump();const main=byId(nodes,'tvMainButton');
   if(main&&/^(已报名|取消报名)$/.test(main.text))return {status:'success',evidence:main.text};
   const success=nodes.find(n=>/^报名成功[！!。]?$/.test(n.text||''));if(success)return {status:'success',evidence:success.text};
   const full=nodes.find(n=>/^(名额已满|人数已满|报名已结束|您不符合报名条件|报名人数已满)/.test(n.text||''));if(full)return {status:'rejected',evidence:full.text};
   if(this.isCaptcha(nodes)){
    if(captchaAttempts<this.settings.captcha.maxAttempts){captchaAttempts++;try{await this.handleCaptcha(nodes);}catch(e){await log(e.message);process.stdout.write('\x07');}}else await sleep(1000);continue;
   }
   if(!clicked){
    const id=byId(nodes,'tvActivityId');if(id?.text?.match(/\d+/)?.[0]!==a.id)throw new Error('提交前活动 ID 不符，已停止。');
    if(main&&/^(报名|立即报名|我要报名|申请报名)$/.test(main.text)){
     await this.tap(byId(nodes,'llMainButton')||main,nodes);clicked=true;await log('已点击安卓报名按钮。',{id:a.id});await sleep(800);continue;
    }
    if(!refreshed){refreshed=true;await this.back();this.prepared.delete(a.id);await this.prepare(a);continue;}
    break;
   }
   const confirm=nodes.find(n=>/^(确认报名|提交报名|立即报名|我要报名|报名)$/.test(n.text||'')&&n.enabled!=='false');
   if(confirm&&submitClicks<2){submitClicks++;await this.tap(confirm,nodes);await sleep(800);continue;}
   await sleep(500);
  }
  if(clicked&&await this.site.joined(a.id))return {status:'success',evidence:'myjoin-after-submit'};
  await mkdir(path.join(ROOT,'artifacts'),{recursive:true});await writeFile(path.join(ROOT,'artifacts',a.id+'-android-'+Date.now()+'.png'),await this.screenshot());
  return {status:clicked?'unconfirmed':'no_signup_button',evidence:clicked?'没有取得报名成功证明，请检查手机':'没有找到可操作的报名按钮'};
 }
 async close(){}
}

