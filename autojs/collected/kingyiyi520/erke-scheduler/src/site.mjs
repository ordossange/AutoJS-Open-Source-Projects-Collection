import { request } from 'playwright';
import path from 'node:path';
import { DATA, readJson, writeJson, normalizeActivity, sleep, log } from './common.mjs';
const BASE='https://www.5idream.net';
export class Site {
 async open() {
  const state=await readJson(path.join(DATA,'session.json'),null);
  const token=state?.cookies?.find(c=>c.name==='dmkj_web_token')?.value;
  if(!token)throw new Error('请先运行“01-登录.cmd”完成扫码登录。');
  this.http=await request.newContext({baseURL:BASE,storageState:state,timeout:20000});
  const samples=[];let info;
  for(let i=0;i<3;i++) {
   const before=Date.now();const response=await this.http.get('/token/checkToken',{params:{token,_:String(Date.now())}});const after=Date.now();
   info=await response.json();if(String(info.code)!=='100'||!info.result?.id)throw new Error('登录已失效，请重新扫码登录。');
   const d=Date.parse(response.headers().date);if(Number.isFinite(d)&&after-before<5000)samples.push(d+500-(before+after)/2);
  }
  this.uid=String(info.result.id);samples.sort((a,b)=>a-b);this.clockOffset=samples.length?samples[Math.floor(samples.length/2)]:0;
  if(Math.abs(this.clockOffset)>300000)throw new Error('电脑时间与网站相差超过 5 分钟，请先校准 Windows 时间。');
  return this;
 }
 async post(endpoint,form) {
  const r=await this.http.post(endpoint,{form:{userid:this.uid,...form}});
  if(!r.ok())throw new Error('活动查询失败：HTTP '+r.status());
  let j;try{j=await r.json();}catch{throw new Error('网站返回非 JSON，登录可能失效。');}
  if(j.code!==undefined&&String(j.code)!=='100')throw new Error('活动查询被拒绝：'+String(j.code));return j;
 }
 async list(endpoint) {
  const rows=[];const ids=new Set();
  for(let page=1;page<=50;page++){
   const j=await this.post(endpoint,{rows:'50',page:String(page)});
   if(!Array.isArray(j.rows))throw new Error('活动列表结构变化，停止同步以免误删已有任务。');
   if(!j.rows.length)return rows;let added=0;
   for(const row of j.rows){if(row.id&&!ids.has(String(row.id))){rows.push(row);ids.add(String(row.id));added++;}}
   if(!added)throw new Error('分页返回重复活动，未覆盖本地列表。');
   if(j.rows.length<50)return rows; await sleep(300);
  }
  throw new Error('活动超过分页上限，未覆盖本地列表。');
 }
 async sync() {
  const rows=await this.list('/activity/activity/myfocuse');
  const activities=rows.map(normalizeActivity);
  const state={version:1,timezone:'Asia/Shanghai',syncedAt:new Date().toISOString(),clockOffsetMs:this.clockOffset,activities};
  await writeJson(path.join(DATA,'activities.json'),state);
  await log('已同步 '+activities.length+' 个关注活动。',{activities:activities.map(a=>({id:a.id,startBeijing:a.startBeijing}))});return state;
 }
 async joined(id) {return (await this.list('/activity/activity/myjoin')).some(r=>String(r.id)===String(id));}
 async close(){await this.http?.dispose();}
}
