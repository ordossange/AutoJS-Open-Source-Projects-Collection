import path from 'node:path';
import {config,DATA,ROOT,readJson,writeJson,log} from './common.mjs';
import {Site} from './site.mjs';
import {WebAdapter} from './web.mjs';
import {AndroidAdapter,byId} from './android.mjs';
import {watch} from './scheduler.mjs';
const command=process.argv[2]||'help';const settings=await config();
try{
 if(command==='login'){process.chdir(ROOT);await import('./login.mjs');}
 else if(command==='sync'||command==='watch'||command==='probe'){
  const site=new Site();try{
   await site.open();
   if(command==='sync')await site.sync();
   else{
    const target=process.argv.includes('--android')?'android':'web';const adapter=target==='android'?new AndroidAdapter(settings,site):new WebAdapter(settings,site);
    if(command==='watch')await watch(settings,site,adapter);
    else{try{await adapter.open();const state=await site.sync();const activity=state.activities.find(a=>a.startMs>Date.now())||state.activities[0];if(!activity)throw new Error('没有关注活动');await adapter.prepare(activity);if(target==='android'){const nodes=await adapter.dump();console.log(JSON.stringify({activityId:byId(nodes,'tvActivityId')?.text,signupTime:byId(nodes,'tvJoinTime')?.text,button:byId(nodes,'tvMainButton')?.text},null,2));}else console.log('网页预加载通过：'+activity.id);console.log('演练完成，未点击报名。');}finally{await adapter.close();}}
   }
  }finally{await site.close();}
 }else if(command==='stop'){
  await writeJson(path.join(DATA,'stop.json'),{requestedAt:new Date().toISOString()});
  console.log('已请求停止，当前页面处理结束后退出。');
 }else if(command==='status'){
  console.log(JSON.stringify({schedule:await readJson(path.join(DATA,'activities.json'),{}),runtime:await readJson(path.join(DATA,'runtime.json'),{}),history:await readJson(path.join(DATA,'history.json'),{})},null,2));
 }else console.log('命令：login / sync / watch [--android] / probe [--android] / status');
}catch(error){await log('运行停止：'+error.message);process.exitCode=1;}

