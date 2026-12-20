import path from 'node:path';
import { fileURLToPath } from 'node:url';
import { readFile, writeFile, mkdir, rename, appendFile, open, unlink } from 'node:fs/promises';
export const ROOT = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '..');
export const DATA = path.join(ROOT,'data');
export const sleep = ms => new Promise(r=>setTimeout(r,ms));
export async function readJson(file,fallback) { try {return JSON.parse(await readFile(file,'utf8'));} catch(e) {if(e.code==='ENOENT' && fallback!==undefined)return fallback;throw e;} }
export async function writeJson(file,value) {
 await mkdir(path.dirname(file),{recursive:true});
 const temp=file+'.'+process.pid+'.'+Math.random().toString(16).slice(2)+'.tmp';
 await writeFile(temp,JSON.stringify(value,null,2),'utf8'); await rename(temp,file);
}
export function merge(base,over) {
 const out={...base};for(const [k,v] of Object.entries(over||{}))out[k]=v&&typeof v==='object'&&!Array.isArray(v)?merge(base[k]||{},v):v;return out;
}
export async function config() {return merge(await readJson(path.join(ROOT,'config.json')),await readJson(path.join(ROOT,'config.local.json'),{}));}
export const beijing = ms => new Intl.DateTimeFormat('sv-SE',{timeZone:'Asia/Shanghai',year:'numeric',month:'2-digit',day:'2-digit',hour:'2-digit',minute:'2-digit',second:'2-digit',hour12:false}).format(new Date(ms));
export function timestamp(value) {
 if(typeof value==='number'||/^\d{10,13}$/.test(String(value))) {const n=Number(value);const ms=n<1e11?n*1000:n;if(!Number.isSafeInteger(ms)||ms<=0)throw new Error('无效时间戳');return ms;}
 if(typeof value!=='string')throw new Error('缺少报名时间');
 let s=value.trim();
 if(/^\d{4}-\d{2}-\d{2}[ T]\d{2}:\d{2}(:\d{2})?$/.test(s))s=s.replace(' ','T')+(s.length===16?':00':'')+'+08:00';
 if(!/\d{4}-\d{2}-\d{2}T.*(?:Z|[+-]\d{2}:\d{2})$/.test(s))throw new Error('时间必须含年份；不含时区时按北京时间 YYYY-MM-DD HH:mm 解析');
 const n=Date.parse(s);if(!Number.isFinite(n))throw new Error('无效报名时间');return n;
}
export function normalizeActivity(row) {
 if(!row.id||!row.name)throw new Error('活动缺少 ID 或名称');
 const start=timestamp(row.joinstartdate),end=timestamp(row.joinenddate);if(end<start)throw new Error('报名截止时间早于开始时间');
 return {id:String(row.id),name:String(row.name),startMs:start,endMs:end,startBeijing:beijing(start),endBeijing:beijing(end),status:String(row.status??''),url:'https://www.5idream.net/activity/activitydetail.html?activityid='+encodeURIComponent(row.id),followed:true,source:'myfocuse',lastSeenAt:new Date().toISOString()};
}
export const taskKey = a=>a.id+':'+a.startMs;
export function eligible(a,history,now,grace) {return a.followed && ['2','3',''].includes(a.status) && now>=a.startMs && now<=Math.min(a.endMs,a.startMs+grace*1000) && !history[taskKey(a)];}
export async function log(message,details={}) {
 const line=JSON.stringify({time:beijing(Date.now()),message,...details});console.log('['+beijing(Date.now())+'] '+message);
 await mkdir(path.join(ROOT,'logs'),{recursive:true}); await appendFile(path.join(ROOT,'logs',beijing(Date.now()).slice(0,10)+'.jsonl'),line+'\n');
}
export async function lock(name) {
 await mkdir(DATA,{recursive:true});const file=path.join(DATA,name+'.lock');
 for(let i=0;i<2;i++){try{const f=await open(file,'wx');await f.writeFile(String(process.pid));await f.close();return async()=>{await unlink(file).catch(()=>{});};}catch(e){if(e.code!=='EEXIST')throw e;const pid=Number(await readFile(file,'utf8'));let alive=true;try{process.kill(pid,0);}catch(err){if(err.code==='ESRCH')alive=false;}if(alive)throw new Error('已有 '+name+' 进程运行（PID '+pid+'），请先停止它。');await unlink(file);}}
 throw new Error('无法获取运行锁');
}
