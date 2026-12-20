// Optional Windows UI smoke test with pre-existing Edge in headless mode.
const {spawnSync}=require('node:child_process');
const fs=require('node:fs'),os=require('node:os'),path=require('node:path'),assert=require('node:assert/strict');
const edge='C:/Program Files (x86)/Microsoft/Edge/Application/msedge.exe';
if(!fs.existsSync(edge))throw Error('Optional browser check requires the existing Microsoft Edge executable.');
const profile=fs.mkdtempSync(path.join(os.tmpdir(),'portable-headless-'));
try{
 for(const width of [540,390]){
  const r=spawnSync(edge,['--headless','--disable-gpu','--no-first-run','--no-default-browser-check','--disable-background-networking',
   '--allow-file-access-from-files','--user-data-dir='+profile,'--window-size='+width+',860','--virtual-time-budget=4500','--dump-dom',
   'file:///'+path.join(__dirname,'test-browser.html').replaceAll('\\','/')],{encoding:'utf8',timeout:25000,maxBuffer:4e6,windowsHide:true});
  const match=(r.stdout||'').match(/<pre id="report">([^<]*)<\/pre>/);console.log(width+'px: '+(match?match[1]:'No browser report'));
  assert(!r.error,r.error?.message);assert(match&&match[1].startsWith('PASS:'),'Browser test failed: '+(match?.[1]||r.stderr.slice(-1000)));
 }
 if(process.argv.includes('--screenshot')){
  const dest=path.join(os.tmpdir(),'portable-lighting-desk-preview.png');
  const r=spawnSync(edge,['--headless','--disable-gpu','--no-first-run','--no-default-browser-check','--disable-background-networking',
   '--allow-file-access-from-files','--user-data-dir='+profile,'--window-size=540,860','--hide-scrollbars','--virtual-time-budget=4500',
   '--screenshot='+dest,'file:///'+path.join(__dirname,'test-browser.html').replaceAll('\\','/')],{encoding:'utf8',timeout:25000,windowsHide:true});
  assert(!r.error,r.error?.message);console.log('SCREENSHOT '+dest);
 }
}finally{
 const resolved=path.resolve(profile),temp=path.resolve(os.tmpdir());
 if(path.dirname(resolved)===temp&&path.basename(resolved).startsWith('portable-headless-'))fs.rmSync(resolved,{recursive:true,force:true,maxRetries:3});
}
