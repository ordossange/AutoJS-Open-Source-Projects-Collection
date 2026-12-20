// Проверка сайта под строгими заголовками безопасности: раздаём dist/ с теми же заголовками, что и Cloudflare (dist/_headers),
// открываем в Edge без окна и смотрим: календарь нарисовался, а браузер ничего не заблокировал. Запуск: node tools/check-csp.mjs (после npm run build:site)
import http from 'node:http';
import { readFileSync, existsSync } from 'node:fs';
import { execFile } from 'node:child_process';
import { fileURLToPath } from 'node:url';
import path from 'node:path';
import os from 'node:os';

const dist = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '../../dist');
const lines = readFileSync(path.join(dist, '_headers'), 'utf8').split('\n');
const common = {};
for (let i = lines.indexOf('/*') + 1; i < lines.length && lines[i].startsWith('  '); i++) { const m = /^\s+([^:]+):\s*(.*)$/.exec(lines[i]); if (m) common[m[1]] = m[2] }
const types = { '.html': 'text/html; charset=utf-8', '.js': 'text/javascript', '.css': 'text/css', '.png': 'image/png', '.webmanifest': 'application/manifest+json', '.json': 'application/json' };
const srv = http.createServer((q, r) => {
  let f = path.join(dist, decodeURIComponent(q.url.split('?')[0])); if (f.endsWith(path.sep) || !existsSync(f)) f = path.join(dist, 'index.html');
  r.writeHead(200, { 'Content-Type': types[path.extname(f)] || 'application/octet-stream', ...common }); r.end(readFileSync(f));
}).listen(0, () => {
  const base = `http://127.0.0.1:${srv.address().port}/`;
  const edge = 'C:/Program Files (x86)/Microsoft/Edge/Application/msedge.exe';
  const run = url => new Promise(res => execFile(edge, ['--headless', '--disable-gpu', `--user-data-dir=${path.join(os.tmpdir(), 'csp-' + Date.now() + Math.random())}`, '--enable-logging=stderr', '--v=0',
    '--force-prefers-reduced-motion', '--virtual-time-budget=9000', '--dump-dom', url], { maxBuffer: 64e6, timeout: 120000 }, (e, out, err) => res({ out: out || '', err: err || '' })));
  (async () => {
    let bad = 0;
    for (const page of ['', 'privacy.html', 'terms.html']) {
      const { out, err } = await run(base + page);
      const blocked = err.split('\n').filter(l => /Refused to|Content Security Policy|violat/i.test(l)).map(l => l.replace(/^.*?CONSOLE[^"]*"/, '').slice(0, 220));
      const days = (out.match(/class="dc/g) || []).length, okPage = page ? /<h1>/.test(out) : days >= 28;
      console.log(`${page || 'index.html'}: ${okPage ? 'работает' : 'НЕ РАБОТАЕТ'}${page ? '' : `, дней в календаре ${days}`}, заблокировано браузером: ${blocked.length}`);
      blocked.slice(0, 6).forEach(l => console.log('   ' + l));
      if (!okPage || blocked.length) bad++;
    }
    srv.close(); process.exit(bad ? 1 : 0);
  })();
});
