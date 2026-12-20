import { mkdir, stat, readFile, writeFile, rename } from 'node:fs/promises';
import { createReadStream } from 'node:fs';
import { createHash } from 'node:crypto';
import { spawn, execFileSync } from 'node:child_process';
import path from 'node:path';
import { fileURLToPath } from 'node:url';
const root = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '..');
const local = path.join(root, '.local');
const proxy = process.platform === 'win32' ? execFileSync('powershell.exe',['-NoProfile','-Command',"[System.Net.WebRequest]::GetSystemWebProxy().GetProxy([uri]'https://huggingface.co').AbsoluteUri"],{encoding:'utf8',windowsHide:true}).trim() : '';
const proxyArgs = proxy && new URL(proxy).hostname !== 'huggingface.co' ? ['--proxy',proxy] : [];
const files = [
 { name:'llama.zip', url:'https://github.com/ggml-org/llama.cpp/releases/download/b12038/llama-b12038-bin-win-cuda-12.4-x64.zip', size:279952521, sha:'20a50ed4fd7fe964352860babe1775b6c346a7e9854470c2f5dd70c973d44c6b' },
 { name:'cudart.zip', url:'https://github.com/ggml-org/llama.cpp/releases/download/b12038/cudart-llama-bin-win-cuda-12.4-x64.zip', size:391443627, sha:'8c79a9b226de4b3cacfd1f83d24f962d0773be79f1e7b75c6af4ded7e32ae1d6' },
 { name:'Qwen3VL-4B-Instruct-Q4_K_M.gguf', url:'https://huggingface.co/Qwen/Qwen3-VL-4B-Instruct-GGUF/resolve/main/Qwen3VL-4B-Instruct-Q4_K_M.gguf', size:2497281664, sha:'66358cb18bb6b3b1b6675aa412c7a88ef01d228f481184d13668e5201c730a0a' },
 { name:'mmproj-Qwen3VL-4B-Instruct-Q8_0.gguf', url:'https://huggingface.co/Qwen/Qwen3-VL-4B-Instruct-GGUF/resolve/main/mmproj-Qwen3VL-4B-Instruct-Q8_0.gguf', size:453974304, sha:'30ba2c7dd3127a4561b6cba9d13d0f711c91bdb38742e2f56d73c8cb596bd06d' },
];
function run(exe,args) { return new Promise((resolve,reject)=>{ const p=spawn(exe,args,{cwd:root,windowsHide:true,stdio:'inherit'});p.once('error',reject);p.once('exit',c=>c===0?resolve():reject(new Error(`${exe} exit ${c}`))); }); }
async function sha(file) { const hash=createHash('sha256');for await (const chunk of createReadStream(file)) hash.update(chunk); return hash.digest('hex'); }
await mkdir(path.join(local,'downloads'),{recursive:true});await mkdir(path.join(local,'models'),{recursive:true});
await Promise.all(files.map(async f=>{
 const dir=path.join(local,f.name.endsWith('.gguf')?'models':'downloads'); const dest=path.join(dir,f.name);
 if((await stat(dest).catch(()=>null))?.size===f.size && await sha(dest)===f.sha) { console.log(`已校验：${f.name}`);return; }
 console.log(`下载：${f.name} (${Math.round(f.size/1e6)} MB)`);
 await run('curl.exe',[...proxyArgs,'--fail','--location','--retry','3','--connect-timeout','30','--max-time','1800','--silent','--show-error','--continue-at','-','--output',dest+'.part',f.url]);
 if((await stat(dest+'.part')).size!==f.size || await sha(dest+'.part')!==f.sha) throw new Error(`校验失败：${f.name}`);
 await rename(dest+'.part',dest); console.log(`下载和 SHA256 校验完成：${f.name}`);
}));
await mkdir(path.join(local,'llama'),{recursive:true});
for(const name of ['llama.zip','cudart.zip']) {
 const archive=path.join(local,'downloads',name).replaceAll("'","''"); const target=path.join(local,'llama').replaceAll("'","''");
 await run('powershell.exe',['-NoProfile','-Command',`Expand-Archive -LiteralPath '${archive}' -DestinationPath '${target}' -Force`]);
}
await writeFile(path.join(local,'manifest.json'),JSON.stringify({llama:'b12038',model:'Qwen/Qwen3-VL-4B-Instruct-GGUF',files,deployedAt:new Date().toISOString()},null,2));
console.log('本地视觉模型部署完成。');
