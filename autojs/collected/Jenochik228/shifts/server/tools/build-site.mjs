// Собирает сайт для выкладки в папку dist/ рядом с проектом.
// Исходники остаются читаемыми в репозитории, а наружу уходит один сжатый файл кода с переименованными
// переменными и функциями: скопировать его можно, разобраться и переделать — трудно. Запуск: npm run build:site
import { readFileSync, writeFileSync, mkdirSync, rmSync, copyFileSync, readdirSync } from 'node:fs';
import { createHash } from 'node:crypto';
import { fileURLToPath } from 'node:url';
import path from 'node:path';
import { transform } from 'esbuild';

const root = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '../..');
const dist = path.join(root, 'dist');
const read = f => readFileSync(path.join(root, f), 'utf8');
const hash = s => createHash('sha256').update(s).digest('hex').slice(0, 10);

let html = read('index.html');
// порядок файлов берётся из index.html: скрипты делят общие переменные, и он важен
const scripts = [...html.matchAll(/<script src="(js\/[^"]+)"><\/script>\n?/g)];
const styles = [...html.matchAll(/<link rel="stylesheet" href="(css\/[^"]+)">\n?/g)];
if (!scripts.length || !styles.length) throw new Error('в index.html не найдены скрипты или стили');

// Все скрипты склеиваются в один и заворачиваются в функцию: тогда их общие имена перестают быть глобальными,
// и сжатие может переименовать и их. Тексты интерфейса и имена свойств при этом не меняются.
// Верхнеуровневые const/let превращаются в var. В отдельных файлах проверка «typeof имяИзСледующегоФайла» до его загрузки
// спокойно отвечает 'undefined', а в одном общем файле такое имя ещё «не объявлено» (const до своей строки) — и проверка падает с ошибкой.
// С var поведение то же, что у отдельных файлов. Объявления на нулевом отступе в этом проекте — только верхнеуровневые.
const topVar = src => src.replace(/^(?:const|let) /gm, 'var ');
const js = (await transform(scripts.map(m => topVar(read(m[1]))).join('\n;\n'), { minify: true, format: 'iife', target: 'es2020', legalComments: 'none', charset: 'utf8' })).code;
const css = (await transform(styles.map(m => read(m[1])).join('\n'), { loader: 'css', minify: true, legalComments: 'none', charset: 'utf8' })).code;
const jsName = `app.${hash(js)}.js`, cssName = `app.${hash(css)}.css`;

scripts.forEach((m, i) => { html = html.replace(m[0], i ? '' : `<script src="${jsName}"></script>\n`); });
styles.forEach((m, i) => { html = html.replace(m[0], i ? '' : `<link rel="stylesheet" href="${cssName}">\n`); });

// service worker: свой список файлов и имя кэша от содержимого — телефоны сами подтянут новую версию
let sw = read('sw.js');
const assets = ['./', './index.html', './manifest.webmanifest', './icon-192.png', './icon-512.png', './apple-touch-icon.png', './' + cssName, './' + jsName];
const swNew = sw.replace(/const ASSETS = \[[\s\S]*?\];/, 'const ASSETS = ' + JSON.stringify(assets) + ';')
  .replace(/const CACHE = '[^']*';/, `const CACHE = 'shifts-${hash(js + css + html)}';`);
if (swNew === sw || !swNew.includes(jsName)) throw new Error('не удалось обновить список файлов в sw.js');
sw = (await transform(swNew, { minify: true, target: 'es2020', legalComments: 'none' })).code;

rmSync(dist, { recursive: true, force: true });
mkdirSync(dist, { recursive: true });
writeFileSync(path.join(dist, 'index.html'), html);
writeFileSync(path.join(dist, jsName), js);
writeFileSync(path.join(dist, cssName), css);
writeFileSync(path.join(dist, 'sw.js'), sw);
// sw.js и страница всегда сверяются с сервером; файлы с меткой содержимого в имени можно кэшировать надолго
// Заголовки безопасности для всех страниц.
// CSP — главный рубеж: выполняется только свой файл кода и два встроенных скрипта (тема и текст заставки), узнаваемые по отпечаткам;
// запросы уходят только в Firebase и на свой сервер. Даже если чужой текст когда-нибудь попадёт в разметку, посторонний код не запустится.
const inline = [...html.matchAll(/<script>([\s\S]*?)<\/script>/g)].map(m => `'sha256-${createHash('sha256').update(m[1]).digest('base64')}'`);
if (inline.length !== 2) throw new Error('встроенных скриптов в index.html должно быть два, а найдено ' + inline.length);
const csp = [
  "default-src 'self'",
  `script-src 'self' ${inline.join(' ')}`,
  "style-src 'self' 'unsafe-inline' https://fonts.googleapis.com",        // оформление задаётся и атрибутами style (цвета категорий)
  "font-src 'self' https://fonts.gstatic.com",
  "img-src 'self' data: blob:",                                           // аватар и предпросмотр фото листа
  "connect-src 'self' https://firestore.googleapis.com https://identitytoolkit.googleapis.com https://securetoken.googleapis.com https://shifts-ai.jenochik-shifts.workers.dev https://fonts.googleapis.com https://fonts.gstatic.com",
  "manifest-src 'self'", "worker-src 'self'", "object-src 'none'", "base-uri 'self'", "form-action 'self'", "frame-ancestors 'none'",
].join('; ');
const secure = [
  '  Content-Security-Policy: ' + csp,
  '  X-Content-Type-Options: nosniff',
  '  X-Frame-Options: DENY',                                              // страницу нельзя встроить в чужой сайт (подмена нажатий)
  '  Referrer-Policy: strict-origin-when-cross-origin',
  '  Strict-Transport-Security: max-age=31536000; includeSubDomains',
  '  Cross-Origin-Opener-Policy: same-origin',
  '  Permissions-Policy: camera=(), microphone=(), geolocation=(), payment=(), usb=(), interest-cohort=()',
];
writeFileSync(path.join(dist, '_headers'), ['/*', ...secure, '/sw.js', '  Cache-Control: no-cache', '/index.html', '  Cache-Control: no-cache', '/', '  Cache-Control: no-cache',
  '/privacy.html', '  Cache-Control: no-cache', '/terms.html', '  Cache-Control: no-cache', '/app.*', '  Cache-Control: public, max-age=31536000, immutable', ''].join('\n'));
for (const f of readdirSync(root)) if (/\.(png|webmanifest)$/.test(f)) copyFileSync(path.join(root, f), path.join(dist, f));
// документы: политика конфиденциальности и условия использования (ссылки на них — в аккаунте и на страницах магазинов)
for (const f of ['privacy.html', 'terms.html']) copyFileSync(path.join(root, f), path.join(dist, f));
// подтверждение для Android-приложения: сайт и приложение одного владельца — тогда оно открывается без адресной строки
mkdirSync(path.join(dist, '.well-known'));
copyFileSync(path.join(root, '.well-known/assetlinks.json'), path.join(dist, '.well-known/assetlinks.json'));

const kb = s => (Buffer.byteLength(s) / 1024).toFixed(0) + ' КБ';
console.log(`dist/: ${jsName} ${kb(js)}, ${cssName} ${kb(css)}, sw.js, index.html`);
