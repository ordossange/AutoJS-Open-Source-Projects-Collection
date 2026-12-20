/* Сборка выкладки из исходника (папка на уровень выше).
   Что делает:
   - запутывает скрипты (строки закодированы, комментариев нет) и даёт им имена с отпечатком содержимого;
   - картинки наград, ролей и пасхалок кладёт в a/ под именами-отпечатками;
   - в реестре оформления игроков оставляет только отпечатки ников и нейтральные id;
   - проставляет версию BUILD (дата и время по Тбилиси), список файлов и версию кэша в sw.js;
   - в конце проверяет, что в выкладке не читается ничего о пасхалках.
   Запуск: cd _build && npm i && node build.js [папка-выкладки]  (по умолчанию ../../mafia-host)
   Папка node_modules после npm i весит ~60 МБ; в архив её класть не нужно. */
const fs = require('fs'), path = require('path'), crypto = require('crypto');
const Obf = require('javascript-obfuscator'), { minify } = require('terser');
const SRC = path.resolve(__dirname, '..'), OUT = path.resolve(process.argv[2] || path.join(SRC, '..', 'mafia-host'));
const rd = f => fs.readFileSync(path.join(SRC, f), 'utf8');
const hash = (buf, n = 10) => crypto.createHash('sha1').update(buf).digest('hex').slice(0, n);
const walk = d => fs.readdirSync(path.join(SRC, d), { withFileTypes: true }).flatMap(e => e.isDirectory() ? walk(path.join(d, e.name)) : [path.join(d, e.name).split(path.sep).join('/')]);

(async () => {
  if (path.resolve(OUT) === path.resolve(SRC)) throw new Error('папка выкладки совпадает с исходником');
  fs.rmSync(OUT, { recursive: true, force: true }); fs.mkdirSync(path.join(OUT, 'a'), { recursive: true });
  const files = [];
  const put = (rel, data) => { fs.mkdirSync(path.dirname(path.join(OUT, rel)), { recursive: true }); fs.writeFileSync(path.join(OUT, rel), data); if (!files.includes(rel)) files.push(rel); };

  // 1. картинки под отпечатками
  const map = {};
  for (const f of [...walk('icons'), ...(fs.existsSync(path.join(SRC, 'eggs')) ? walk('eggs') : [])]) { const buf = fs.readFileSync(path.join(SRC, f)), to = `a/${hash(buf)}${path.extname(f)}`; map[f] = to; put(to, buf); }
  for (const f of ['manifest.webmanifest', 'icon-192.png', 'icon-512.png', ...walk('fonts')]) put(f, fs.readFileSync(path.join(SRC, f)));

  // 2. app.js: реестр оформления → отпечатки, пути картинок → новые имена, версия
  let app = rd('app.js');
  const line = re => { const m = app.match(re); if (!m) throw new Error('не найдено: ' + re); return m[0]; };
  const normNick = eval(line(/^const normNick = .*$/m).replace(/^const normNick = /, '').replace(/;$/, ''));
  const nickKey = eval('(' + line(/^function nickKey\(.*$/m) + ')');
  const block = line(/^const SKINS = \[[\s\S]*?^\];$/m);
  const skins = eval(block.replace(/^const SKINS = /, '').replace(/;$/, ''));
  const out = skins.map(e => {
    const x = Object.assign({}, e, { id: 's' + nickKey(e.id).slice(0, 6), h: [...new Set(e.names.map(n => nickKey(normNick(n))))] });
    delete x.names;
    if (x.mark) x.mark = Object.assign({}, x.mark, { src: map[x.mark.src] });
    if (x.corners) x.corners = x.corners.map(c => Object.assign({}, c, { src: map[c.src] }));
    return x;
  });
  if (new Set(out.map(x => x.id)).size !== out.length) throw new Error('совпали id оформления');
  app = app.replace(block, 'const SKINS = ' + JSON.stringify(out) + ';');
  for (const [from, to] of Object.entries(map)) app = app.split(`'${from}'`).join(`'${to}'`);
  if (/'eggs\//.test(app)) throw new Error('остались пути eggs/');
  const iconMap = Object.fromEntries(Object.entries(map).filter(([k]) => k.startsWith('icons/')));
  if (!app.includes('const ASSETS = {};')) throw new Error('не найдена таблица ASSETS');
  app = app.replace('const ASSETS = {};', 'const ASSETS = ' + JSON.stringify(iconMap) + ';');
  const stamp = new Intl.DateTimeFormat('ru-RU', { timeZone: 'Asia/Tbilisi', day: '2-digit', month: '2-digit', hour: '2-digit', minute: '2-digit' }).format(new Date()).replace(',', '');
  if (!app.includes("const BUILD = 'исходник';")) throw new Error('не найдена строка версии');
  app = app.replace("const BUILD = 'исходник';", `const BUILD = '${stamp}';`);

  // 3. скрипты: запутывание; у каждого файла свой префикс служебных имён
  const obf = (code, tag) => Obf.obfuscate(code, {
    identifiersPrefix: '_' + tag, compact: true, simplify: true, stringArray: true, stringArrayEncoding: ['base64'], stringArrayThreshold: 1,
    stringArrayRotate: true, stringArrayShuffle: true, stringArrayWrappersCount: 1, splitStrings: false,
    transformObjectKeys: false, renameGlobals: false, identifierNamesGenerator: 'hexadecimal',
    controlFlowFlattening: false, deadCodeInjection: false, selfDefending: false, debugProtection: false, unicodeEscapeSequence: false,
  }).getObfuscatedCode();
  const scripts = {};
  const emit = (name, code) => { const f = `${name}.${hash(code)}.js`; put(f, code); scripts[name + '.js'] = f; };
  emit('logic', obf(rd('logic.js'), 'l'));
  emit('app', obf(app, 'a'));
  emit('cloud', obf(rd('cloud.js'), 'c'));
  emit('features', obf(rd('features.js'), 'f'));
  emit('auto', obf(rd('auto.js'), 'u'));
  emit('qrcode', (await minify(rd('qrcode.js'), { compress: true, mangle: true, format: { comments: false } })).code);

  // 4. index.html без комментариев, со ссылками на скрипты с отпечатками
  let html = rd('index.html').replace(/<!--[\s\S]*?-->/g, '').replace(/\/\*[\s\S]*?\*\//g, '').replace(/\n\s*\n+/g, '\n');
  for (const [from, to] of Object.entries(scripts)) { if (!html.includes(`src="${from}"`)) throw new Error('в index.html нет ' + from); html = html.split(`src="${from}"`).join(`src="${to}"`); }
  put('index.html', html);

  // 5. sw.js: список файлов и версия — по содержимому выкладки
  const shell = ['./', ...files.slice().sort()];
  const ver = 'mafia-' + hash(files.slice().sort().map(f => f + hash(fs.readFileSync(path.join(OUT, f)))).join('|'), 8);
  let sw = rd('sw.js').replace(/^const V = .*$/m, `const V = '${ver}';`).replace(/^const SHELL = .*$/m, `const SHELL = ${JSON.stringify(shell)};`);
  if (!sw.includes(ver) || !sw.includes('a/')) throw new Error('не удалось подставить версию в sw.js');
  put('sw.js', (await minify(sw, { compress: true, mangle: true, format: { comments: false } })).code);

  // 6. проверка: в выкладке не должно читаться ничего о пасхалках
  const leaks = [];
  const cyr = ['пасхал']; // в рабочей версии здесь ещё и ники из реестра SKINS
  const lat = ['eggs', 'egg'];
  for (const f of files.filter(f => /\.(js|html)$/.test(f))) {
    const t = fs.readFileSync(path.join(OUT, f), 'utf8'), tl = t.toLowerCase();
    for (const w of cyr) if (tl.includes(w)) leaks.push(`${f}: ${w}`);
    for (const w of lat) if (new RegExp(`(^|[^A-Za-z0-9+/=_$])${w.replace(/[-]/g, '\\-')}($|[^A-Za-z0-9+/=_$])`, 'i').test(t)) leaks.push(`${f}: ${w}`);
  }
  if (leaks.length) { console.error('Видно в выкладке:\n' + leaks.join('\n')); process.exit(1); }
  console.log(`Готово: ${files.length} файлов, версия ${stamp}, кэш ${ver} → ${OUT}`);
})().catch(e => { console.error(e); process.exit(1); });
