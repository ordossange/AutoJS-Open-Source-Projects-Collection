import path from 'node:path';
import { unlink } from 'node:fs/promises';
import {DATA,readJson,writeJson,taskKey,eligible,sleep,log,lock,beijing} from './common.mjs';
export async function watch(settings,site,adapter){
 const release=await lock('scheduler');let stop=false;let syncAt=0;let state;let preparedId='';let heartbeatAt=0;
 await unlink(path.join(DATA,'stop.json')).catch(e=>{if(e.code!=='ENOENT')throw e;});
 const history=await readJson(path.join(DATA,'history.json'),{});
 const onStop=()=>{stop=true;};process.on('SIGINT',onStop);process.on('SIGTERM',onStop);
 try{
  await adapter.open();await log('定时器已启用，每 5 分钟同步关注活动。');
  while(!stop){
   if(await readJson(path.join(DATA,'stop.json'),null)){stop=true;break;}
   const now=Date.now()+site.clockOffset;
   const imminent=state?.activities.some(a=>!history[taskKey(a)]&&a.startMs-now>=0&&a.startMs-now<30000);
   if(!state||(now-syncAt>=settings.syncIntervalSeconds*1000&&!imminent)){
    try{state=await site.sync();syncAt=now;const upcoming=state.activities.filter(a=>a.startMs>=now&&!history[taskKey(a)]).sort((a,b)=>a.startMs-b.startMs)[0];if(upcoming)await log('下次报名：'+upcoming.startBeijing+'（北京时间） '+upcoming.name);}catch(e){await log('同步失败，暂停新报名：'+e.message);await sleep(15000);continue;}
   }
   const pending=state.activities.filter(a=>a.followed&&!history[taskKey(a)]&&['2','3',''].includes(a.status)).sort((a,b)=>a.startMs-b.startMs);
   for(const a of pending){if(now>a.startMs+settings.lateStartGraceSeconds*1000||now>a.endMs){history[taskKey(a)]={status:'missed',time:new Date().toISOString(),evidence:'启动或恢复运行时已超过追赶窗口'};await writeJson(path.join(DATA,'history.json'),history);}}
   const next=pending.find(a=>!history[taskKey(a)]);
   if(next && next.startMs-now<=settings.preloadSeconds*1000 && next.id!==preparedId){
    try{await adapter.prepare(next);preparedId=next.id;}catch(e){await log('预加载未完成：'+e.message);await sleep(2000);}
   }
   for(const a of pending){
    if(stop||!eligible(a,history,Date.now()+site.clockOffset,settings.lateStartGraceSeconds))continue;
    await log('开始报名：'+a.name+'（北京时间 '+a.startBeijing+'）');
    history[taskKey(a)]={status:'in_progress',time:new Date().toISOString()};await writeJson(path.join(DATA,'history.json'),history);
    let result;
    for(let attempt=1;attempt<=settings.maxAttempts&&!stop;attempt++){
     try{result=await adapter.attempt(a);}catch(e){result={status:'error',evidence:e.message};}
     if(['success','rejected','unconfirmed'].includes(result.status))break;
     if(Date.now()+site.clockOffset>a.endMs)break;
     if(attempt<settings.maxAttempts)await sleep(settings.retryDelayMs);
    }
    history[taskKey(a)]={...result,time:new Date().toISOString(),name:a.name};await writeJson(path.join(DATA,'history.json'),history);
    await log('报名结果：'+(result?.status||'stopped'),{id:a.id,...result});preparedId='';
   }
   if(now-heartbeatAt>=5000){await writeJson(path.join(DATA,'runtime.json'),{pid:process.pid,time:new Date().toISOString(),target:adapter.constructor.name,next:next?{id:next.id,name:next.name,startBeijing:next.startBeijing}:null});heartbeatAt=now;}
   const delay=next?Math.max(50,Math.min(1000,next.startMs-Date.now()-site.clockOffset)):1000;await sleep(delay);
  }
 }finally{await adapter.close();await release();process.off('SIGINT',onStop);process.off('SIGTERM',onStop);await writeJson(path.join(DATA,'runtime.json'),{stoppedAt:new Date().toISOString(),target:adapter.constructor.name});await log('定时器已停止。');}
}

