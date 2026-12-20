import { chromium } from 'playwright';
import { createHash } from 'node:crypto';
import path from 'node:path';
import { mkdir,writeFile } from 'node:fs/promises';
import { ROOT,DATA,sleep,log } from './common.mjs';
import { solveImage,mapPoint } from './vision.mjs';
export const SIGNUP=/^(报名|立即报名|我要报名|去报名|申请报名|确认报名|提交报名)$/;
export const SUCCESS=/^(报名成功[！!。]?|已报名|取消报名|报名成功，.*|您已报名.*)$/;
export async function firstVisible(locator) {for(let i=0;i<await locator.count();i++){const el=locator.nth(i);if(await el.isVisible())return el;}return null;}
export class WebAdapter {
 constructor(settings,site){this.settings=settings;this.site=site;this.pages=new Map();}
 async open(){this.context=await chromium.launchPersistentContext(path.join(ROOT,'.profile'),{channel:this.settings.browserChannel,headless:this.settings.web.headless,locale:'zh-CN',timezoneId:'Asia/Shanghai',viewport:{width:1360,height:900}});this.context.setDefaultTimeout(3000);return this;}
 async prepare(a){if(this.pages.has(a.id)&&!this.pages.get(a.id).isClosed())return;const page=await this.context.newPage();this.pages.set(a.id,page);await page.goto(a.url,{waitUntil:'domcontentloaded',timeout:25000});await page.waitForTimeout(800);if(!page.url().includes('activitydetail'))throw new Error('网页登录失效或活动详情不可访问');await log('网页已提前打开：'+a.name);}
 async captcha(page) {
  const selectors=[this.settings.captcha.selector,'.geetest_panel','.geetest_window','.geetest_captcha','.geetest_popup_wrap','.geetest_panel_box','.yidun_popup','#tcaptcha_transform_dy'].filter(Boolean);
  for(const frame of page.frames())for(const selector of selectors){const el=await firstVisible(frame.locator(selector));if(el){const box=await el.boundingBox();if(box&&box.width>150&&box.height>100)return {el,box};}}
  for(const frame of page.frames()){if(frame===page.mainFrame())continue;if(/captcha|geetest|yidun/i.test(frame.url())){const el=frame.locator('body');if(await el.isVisible()){const box=await el.boundingBox();if(box&&box.width>150&&box.height>100)return {el,box};}}}
  return null;
 }
 async handleCaptcha(page) {
  const cap=await this.captcha(page);if(!cap)return false;
  await log('检测到验证码，调用本地视觉模型。');
  try {
   const png=await cap.el.screenshot({type:'png',scale:'css'});const hint=(await cap.el.innerText().catch(()=>'')).slice(0,500);
   const answer=await solveImage(png,{hint,settings:this.settings.captcha});
   await log('验证码识别完成。',{confidence:answer.confidence,accepted:answer.accepted,question:answer.question});
   if(!answer.accepted)throw new Error('模型无法可靠判断这道题');
   const current=await cap.el.boundingBox();if(!current||Math.abs(current.x-cap.box.x)>3||Math.abs(current.y-cap.box.y)>3)throw new Error('验证码位置改变，需要人工确认');
   const after=await cap.el.screenshot({type:'png',scale:'css'});
   if(createHash('sha256').update(png).digest('hex')!==createHash('sha256').update(after).digest('hex'))throw new Error('验证码在识别期间发生变化，取消旧坐标点击');
   for(const point of answer.points){const xy=mapPoint(point,current);await page.mouse.click(xy.x,xy.y);await sleep(250);}
   const ok=await firstVisible(cap.el.getByText(/^(确定|确认|提交|验证)$/));if(ok)await ok.click();await sleep(1500);
   return true;
  }catch(e){await log('验证码自动处理未完成，请在浏览器中手动验证：'+e.message);process.stdout.write('\x07');return false;}
 }
 async result(page,a){
  if(this.settings.web.successSelector && await firstVisible(page.locator(this.settings.web.successSelector)))return {status:'success',evidence:'configured-success-selector'};
  const success=await firstVisible(page.getByText(SUCCESS));if(success)return {status:'success',evidence:await success.innerText()};
  const full=await firstVisible(page.getByText(/^(名额已满|人数已满|报名已结束|您不符合报名条件|报名人数已满).*$/));if(full)return {status:'rejected',evidence:await full.innerText()};
  return null;
 }
 async attempt(a){
  await this.prepare(a);const page=this.pages.get(a.id);await page.bringToFront();
  if(await this.site.joined(a.id))return {status:'success',evidence:'myjoin-before-submit'};
  let clicks=0,captchaAttempts=0,refreshed=false;const deadline=Date.now()+this.settings.captcha.manualWaitSeconds*1000;
  while(Date.now()<deadline){
   const result=await this.result(page,a);if(result)return result;
   if(await this.captcha(page)){
    if(captchaAttempts<this.settings.captcha.maxAttempts){captchaAttempts++;await this.handleCaptcha(page);}else await sleep(1000);
    continue;
   }
   let button=this.settings.web.signupSelector?await firstVisible(page.locator(this.settings.web.signupSelector)):null;
   button ||= await firstVisible(page.getByText(SIGNUP));
   if(button && await button.isEnabled()){
    if(clicks>=3)break;
    await log('点击网页报名按钮。',{id:a.id,text:await button.innerText().catch(()=>'')});await button.click();clicks++;await sleep(1500);continue;
   }
   if(!refreshed){refreshed=true;await page.reload({waitUntil:'domcontentloaded',timeout:20000});await sleep(500);continue;}
   if(clicks===0)break;await sleep(750);
  }
  if(clicks>0 && await this.site.joined(a.id))return {status:'success',evidence:'myjoin-after-submit'};
  await mkdir(path.join(ROOT,'artifacts'),{recursive:true});await page.screenshot({path:path.join(ROOT,'artifacts',a.id+'-web-'+Date.now()+'.png'),fullPage:false});
  return {status:clicks?'unconfirmed':'no_signup_button',evidence:clicks?'已点击但没有收到成功证明，须人工检查':'当前网页未检测到可操作的报名入口'};
 }
 async close(){await this.context?.storageState({path:path.join(DATA,'session.json')}).catch(()=>{});await this.context?.close();}
}

