// Снимок веб-сборки приложения в размере телефона (Edge без окна) — для проверки интерфейса без телефона.
// node tools/shot.mjs out.png [ширина] [высота] [время, мс] [скрипт перед запуском (подготовка localStorage)] [скрипт после запуска]
import http from 'node:http';
import { readFileSync, existsSync, writeFileSync } from 'node:fs';
import { execFile } from 'node:child_process';
import { promisify } from 'node:util';
const run = promisify(execFile);
import path from 'node:path';
import os from 'node:os';

const [out = 'shot.png', w = '412', h = '892', ms = '6000', pre = '', post = ''] = process.argv.slice(2);
const dir = path.resolve('web-build');
const types = { '.html': 'text/html', '.js': 'text/javascript', '.ttf': 'font/ttf', '.png': 'image/png', '.ico': 'image/x-icon', '.json': 'application/json' };
// ошибки страницы пишем в заголовок и в блок #__err — их видно в выводе
const inject = `<script>window.__errs=[];const R=m=>{window.__errs.push(m);document.title='ERR: '+window.__errs.join(' | ')};window.addEventListener('error',e=>R(e.message));window.addEventListener('unhandledrejection',e=>R('promise: '+(e.reason&&e.reason.message||e.reason)));const ce=console.error;console.error=(...a)=>{R('console: '+a.map(String).join(' ').slice(0,300));ce(...a)};${pre}</script>`;
const after = post ? `<script>setTimeout(()=>{try{${post}}catch(e){window.__errs.push('post: '+e.message)}},${Math.max(0, +ms - 2500)})</script>` : '';
const srv = http.createServer((q, r) => {
  let f = path.join(dir, decodeURIComponent(q.url.split('?')[0]));
  if (!existsSync(f) || f.endsWith(path.sep)) f = path.join(dir, 'index.html');
  let b = readFileSync(f);
  if (f.endsWith('index.html')) b = Buffer.from(b.toString().replace('<head>', '<head>' + inject).replace('</body>', after + '</body>'));
  r.writeHead(200, { 'Content-Type': types[path.extname(f)] || 'application/octet-stream' }); r.end(b);
}).listen(0, async () => {
  const url = `http://127.0.0.1:${srv.address().port}/`;
  const edge = 'C:/Program Files (x86)/Microsoft/Edge/Application/msedge.exe';
  const prof = path.join(os.tmpdir(), 'shifts-shot-' + Date.now());
  const args = ['--headless', '--disable-gpu', '--hide-scrollbars', `--user-data-dir=${prof}`, `--window-size=${w},${h}`, `--virtual-time-budget=${ms}`, '--force-device-scale-factor=1', '--force-prefers-reduced-motion'];
  try {
    await run(edge, [...args, `--screenshot=${path.resolve(out)}`, url], { timeout: 120000 });
    const dom = (await run(edge, [...args, '--dump-dom', url], { encoding: 'utf8', timeout: 120000, maxBuffer: 64e6 })).stdout;
    const t = /<title>([^<]*)<\/title>/.exec(dom);
    console.log(t && t[1].startsWith('ERR') ? t[1] : 'ошибок нет');
    writeFileSync(path.resolve(out).replace(/\.png$/, '.html'), dom);
  } catch (e) { console.log('edge:', e.message) }
  srv.close();
});
