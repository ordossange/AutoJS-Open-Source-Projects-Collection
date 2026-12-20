import {spawn,spawnSync} from 'node:child_process';
import {access} from 'node:fs/promises';
import path from 'node:path';
import {fileURLToPath} from 'node:url';
const root=path.resolve(path.dirname(fileURLToPath(import.meta.url)),'..');
const check=process.argv.includes('--check');
function run(exe,args){return new Promise((resolve,reject)=>{const p=spawn(exe,args,{cwd:root,windowsHide:true,stdio:'inherit'});p.once('error',reject);p.once('exit',c=>c===0?resolve():reject(new Error(exe+' 返回 '+c)));});}
try{
 if(process.platform!=='win32'||process.arch!=='x64')throw new Error('当前安装入口仅适用于 Windows x64。');
 if(Number(process.versions.node.split('.')[0])<20)throw new Error('需要 Node.js 20 或更高版本。');
 const edges=[process.env['ProgramFiles(x86)'],process.env.ProgramFiles,process.env.LOCALAPPDATA].filter(Boolean).map(p=>path.join(p,'Microsoft','Edge','Application','msedge.exe'));
 let edge=false;for(const p of edges){try{await access(p);edge=true;break;}catch{}}if(!edge)throw new Error('未找到 Microsoft Edge，请先安装。');
 const gpu=spawnSync('nvidia-smi',['--query-gpu=name','--format=csv,noheader'],{encoding:'utf8',windowsHide:true});if(gpu.status!==0)throw new Error('未检测到可用 NVIDIA 驱动。当前包默认使用 CUDA 12.4 本地视觉运行库。');
 const npm=spawnSync('cmd.exe',['/d','/s','/c','npm.cmd --version'],{encoding:'utf8',windowsHide:true});if(npm.status!==0)throw new Error('未找到 npm，请修复 Node.js 安装。');
 console.log('环境条件检查通过：Windows x64、Node.js、npm、Edge、NVIDIA 驱动。');
 if(!check){console.log('开始安装依赖和下载约 3.6 GB 模型/运行库。');await run('cmd.exe',['/d','/s','/c','npm.cmd ci --ignore-scripts --no-audit --no-fund']);await run(process.execPath,[path.join(root,'scripts','deploy-local.mjs')]);console.log('网页环境已安装。请运行 01-登录.cmd；安卓 USB 端另按 README 放置 Platform-Tools。');}
}catch(error){console.error('安装未完成：'+error.message);process.exitCode=1;}
