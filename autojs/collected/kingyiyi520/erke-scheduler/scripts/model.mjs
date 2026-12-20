import { spawn } from 'node:child_process';
import { readdir, access } from 'node:fs/promises';
import path from 'node:path';
import { ROOT,log } from '../src/common.mjs';
async function find(dir,name) {for(const entry of await readdir(dir,{withFileTypes:true})){const p=path.join(dir,entry.name);if(entry.isFile()&&entry.name===name)return p;if(entry.isDirectory()){const r=await find(p,name);if(r)return r;}}}
const exe=await find(path.join(ROOT,'.local','llama'),'llama-server.exe').catch(()=>null);
if(!exe)throw new Error('模型运行库尚未部署，请运行 node scripts/deploy-local.mjs');
const model=path.join(ROOT,'.local','models','Qwen3VL-4B-Instruct-Q4_K_M.gguf');
const proj=path.join(ROOT,'.local','models','mmproj-Qwen3VL-4B-Instruct-Q8_0.gguf');
await access(model);await access(proj);
await log('启动本地视觉服务：127.0.0.1:18080');
const proc=spawn(exe,['-m',model,'--mmproj',proj,'--host','127.0.0.1','--port','18080','-ngl','99','-c','8192','--parallel','1','--alias','Qwen3-VL-4B-Instruct','--jinja','--no-webui'],{cwd:path.dirname(exe),windowsHide:true,stdio:'inherit'});
for(const sig of ['SIGINT','SIGTERM'])process.on(sig,()=>proc.kill());
proc.on('error',e=>{console.error(e.message);process.exitCode=1;});proc.on('exit',c=>process.exitCode=c||0);

