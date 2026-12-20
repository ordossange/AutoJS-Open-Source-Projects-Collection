import {spawn} from 'node:child_process';
import {mkdir,open} from 'node:fs/promises';
import path from 'node:path';
import {ROOT,sleep,log} from '../src/common.mjs';
const target=process.argv[2]||'android';if(!['web','android'].includes(target))throw new Error('请选择 web 或 android');
let model,keepAwake,worker,stopping=false;
async function health(){try{const r=await fetch('http://127.0.0.1:18080/v1/models',{signal:AbortSignal.timeout(1500)});const j=await r.json();return r.ok&&j.data?.some(m=>m.id==='Qwen3-VL-4B-Instruct');}catch{return false;}}
function launch(exe,args,options={}){const p=spawn(exe,args,{cwd:ROOT,windowsHide:true,...options});p.on('error',e=>console.error(e.message));return p;}
const stop=()=>{stopping=true;worker?.kill();model?.kill();keepAwake?.kill();};for(const sig of ['SIGINT','SIGTERM'])process.on(sig,stop);
try{
 await mkdir(path.join(ROOT,'logs'),{recursive:true});
 if(!await health()){
  const out=await open(path.join(ROOT,'logs','vision-server.log'),'a');
  model=launch(path.join(ROOT,'.local','llama','llama-server.exe'),['-m',path.join(ROOT,'.local','models','Qwen3VL-4B-Instruct-Q4_K_M.gguf'),'--mmproj',path.join(ROOT,'.local','models','mmproj-Qwen3VL-4B-Instruct-Q8_0.gguf'),'--host','127.0.0.1','--port','18080','-ngl','99','-c','8192','--parallel','1','--alias','Qwen3-VL-4B-Instruct','--jinja','--no-webui'],{stdio:['ignore',out.fd,out.fd]});
  await log('正在加载本地验证码模型……');let ready=false;
  for(let i=0;i<120&&!stopping;i++){if(await health()){ready=true;break;}if(model.exitCode!==null)break;await sleep(1000);}
  await out.close();if(!ready)throw new Error('模型启动失败，请查看 logs/vision-server.log');
 }
 if(process.platform==='win32'){
  const code="Add-Type -TypeDefinition 'using System; using System.Runtime.InteropServices; public static class ErkePower { [DllImport(\"kernel32.dll\")] public static extern uint SetThreadExecutionState(uint flags); }'; [ErkePower]::SetThreadExecutionState(2147483649) | Out-Null; while ($true) { Start-Sleep -Seconds 20 }";
  keepAwake=launch('powershell.exe',['-NoProfile','-Command',code],{stdio:'ignore'});
 }
 await log('启动 '+(target==='android'?'安卓 USB':'网页')+' 定时器。运行期间临时阻止电脑自动睡眠。');
 worker=launch(process.execPath,[path.join(ROOT,'src','cli.mjs'),'watch',...(target==='android'?['--android']:[])],{stdio:'inherit'});
 const exit=await new Promise(r=>{worker.once('exit',r);worker.once('error',()=>r(1));});process.exitCode=exit||0;
}finally{stop();}

