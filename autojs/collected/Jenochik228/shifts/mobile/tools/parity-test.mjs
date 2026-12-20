// Сверка логики приложения с сайтом: оба кода считают на одних и тех же данных, результаты должны совпасть.
// Сайт грузится целиком (js/*.js по порядку из index.html) с заглушкой вместо страницы; приложение — сборкой src/core через esbuild.
// Запуск: npm run parity
import { readFileSync } from 'node:fs';
import { fileURLToPath, pathToFileURL } from 'node:url';
import path from 'node:path';
import vm from 'node:vm';
import { createRequire } from 'node:module';

const here = path.dirname(fileURLToPath(import.meta.url)), root = path.resolve(here, '../..');
const require = createRequire(import.meta.url);
const { build } = await import(pathToFileURL(path.join(root, 'server/node_modules/esbuild/lib/main.js')).href);

// одни и те же «сейчас» и данные для обоих
const NOW = new Date(2026, 9, 14, 13, 30).getTime();
class FakeDate extends Date { constructor(...a) { a.length ? super(...a) : super(NOW) } static now() { return NOW } }
const mkStore = () => { const m = new Map(); return { getItem: k => m.has(k) ? m.get(k) : null, setItem: (k, v) => m.set(k, String(v)), removeItem: k => m.delete(k) } };

/* ---------- сайт ---------- */
const stub = new Proxy(function () {}, {
  get: (t, p) => p === Symbol.iterator ? function* () {} : p === Symbol.toPrimitive ? () => '' : p === 'then' ? undefined : p === 'length' ? 0 : stub,
  apply: () => stub, set: () => true, construct: () => stub, has: () => true,
});
const web = vm.createContext({
  console, Date: FakeDate, Intl, Math, JSON, Promise, Map, Set, Array, Object, String, Number, RegExp, Error, Symbol, Uint8Array, TextEncoder, TextDecoder,
  localStorage: mkStore(), setTimeout: () => 0, clearTimeout: () => {}, setInterval: () => 0, clearInterval: () => {}, requestAnimationFrame: () => 0,
  matchMedia: () => ({ matches: false, onchange: null, addEventListener() {} }), addEventListener() {}, structuredClone: o => JSON.parse(JSON.stringify(o)),
  navigator: { language: 'ru', userAgent: 'node' }, location: { href: 'https://x/', pathname: '/', search: '', hash: '', protocol: 'https:' }, history: stub,
  fetch: async () => ({ ok: false, json: async () => ({}) }), crypto: { getRandomValues: a => a }, confirm: () => true, alert() {},
  document: { getElementById: () => stub, querySelector: () => stub, querySelectorAll: () => [], addEventListener() {}, createElement: () => stub, documentElement: stub, fonts: null, hidden: false },
});
web.window = web; web.self = web;
const html = readFileSync(path.join(root, 'index.html'), 'utf8');
for (const m of html.matchAll(/<script src="(js\/[^"]+)"><\/script>/g)) {
  try { vm.runInContext(readFileSync(path.join(root, m[1]), 'utf8'), web, { filename: m[1] }) }
  catch (e) { console.log('сайт:', m[1], e.message) }
}
const W = code => vm.runInContext(code, web);

/* ---------- приложение ---------- */
const stubs = {
  'react-native': 'export const Platform={OS:"web"};',
  'expo-localization': 'export const getLocales=()=>[{languageCode:"ru"}];',
  'expo-crypto': 'export const CryptoDigestAlgorithm={SHA256:1};export const digestStringAsync=async s=>s;export const getRandomBytes=n=>new Uint8Array(n);',
  'expo-image-manipulator': 'export const ImageManipulator={};export const SaveFormat={};',
  'expo-notifications': 'export {};',
};
const out = await build({
  stdin: { contents: ['store', 'view', 'holidays', 'shifts', 'brigade', 'pay', 'command', 'friends', 'stats', 'sub', 'account', 'i18n', 'config'].map(m => `export * as ${m} from './src/core/${m}.js';`).join('\n'), resolveDir: path.resolve(here, '..'), loader: 'js' },
  bundle: true, write: false, format: 'cjs', platform: 'node', logLevel: 'error',
  plugins: [{ name: 'stubs', setup(b) {
    b.onResolve({ filter: /^(react-native|expo-[a-z-]+)$/ }, a => ({ path: a.path, namespace: 'stub' }));
    b.onLoad({ filter: /.*/, namespace: 'stub' }, a => ({ contents: stubs[a.path] || 'export {};', loader: 'js' }));
  } }],
});
const appCtx = { module: { exports: {} }, require, localStorage: mkStore(), Date: FakeDate, console, setTimeout: () => 0, clearTimeout: () => {}, fetch: web.fetch };
appCtx.exports = appCtx.module.exports;
vm.runInNewContext(out.outputFiles[0].text, Object.assign(appCtx, { Intl, Math, JSON, Promise, Map, Set, Uint8Array, TextEncoder, TextDecoder, Array, Object, String, Number, RegExp, Error, Symbol }));
const M = appCtx.module.exports;

/* ---------- одинаковые данные ---------- */
function dataset(mode, payType) {
  const S = JSON.parse(JSON.stringify(M.store.DEF));
  let seed = mode === 'student' ? 7 : 3; const rnd = () => (seed = (seed * 9301 + 49297) % 233280) / 233280;
  const cyc = ['d', 'd', 'n', 'n', null, null, null, null];
  for (let i = -70; i < 40; i++) {
    const d = new Date(2026, 9, 14 + i), k = `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')}`;
    let t = cyc[(i + 400) % 8]; const x = {};
    const r = rnd();
    if (r < .05) t = 'v'; else if (r < .08) t = 's'; else if (r < .1) t = 'pg';
    if (t) x.t = t;
    if (t === 'd' && rnd() < .3) { x.s = '06:00'; x.e = '14:30' }
    if (rnd() < .12) { x.ov = { ot: Math.round(rnd() * 8) / 2 + 1 }; x.ovp = { ot: rnd() < .5 ? 'd' : 'n' }; if (rnd() < .5) x.ovr = { ot: 1 } }
    if (rnd() < .06) x.note = 'заметка ' + i;
    if (i > 0 && rnd() < .2) x.auto = true;
    if (Object.keys(x).length) S.days[k] = x;
  }
  S.pay = M.pay.payDefaults(mode, payType === 'monthly' ? 1450 : 7.25, payType);
  S.pay.bonus = [{ n: 'Prémia', v: 5, u: '%' }, { n: 'Dochádzka', v: 0.4, u: '€/h', lose: true }, { n: 'Stravné', v: 30, u: '€' }];
  S.pay.prem.night = { v: 20, unit: '%' };
  if (payType === 'monthly') S.pay.rules.otMode = 'fund';
  S.goal = { u: 'e', v: 1500 }; S.busyWd = [3];
  S.profile = { name: 'Женя' };
  return S;
}
let fail = 0, ok = 0;
const same = (name, a, b) => {
  const A = JSON.stringify(a), B = JSON.stringify(b);
  if (A === B) { ok++; return }
  fail++; console.log('РАЗНИЦА', name, '\n  сайт:', B.slice(0, 400), '\n  прил:', A.slice(0, 400));
};
for (const [mode, ptype, role] of [['student', 'hourly', 'student'], ['regular', 'hourly', 'regular'], ['regular', 'monthly', 'regular']]) {
  const S = dataset(mode, ptype), js = JSON.stringify(S);
  // сайт: свои данные, роль, подписка «есть» (сервер подписок считается неподключённым)
  W(`S=JSON.parse(${JSON.stringify(js)});normalize();ROLE=${JSON.stringify(role)};cur=new Date(2026,9,1);VIEW='month';HOL=true;HC='SK';CLOUD.aiUrl='';`);
  M.store.setS(JSON.parse(js)); M.brigade.setRole(role); M.view.V.cur = new Date(2026, 9, 1); M.view.V.view = 'month';
  M.holidays.setHolOn(true); M.holidays.setHolCountry('SK'); M.config.CLOUD.aiUrl = '';
  const tag = `${mode}/${ptype}`;
  for (const ym of ['2026-08', '2026-09', '2026-10', '2026-11']) {
    same(`${tag} payCalc ${ym}`, M.pay.payCalc(ym, M.store.S.pay), W(`payCalc('${ym}',S.pay)`));
    same(`${tag} payCalc upTo ${ym}`, M.pay.payCalc(ym, M.store.S.pay, '2026-10-14'), W(`payCalc('${ym}',S.pay,'2026-10-14')`));
    same(`${tag} payDays ${ym}`, M.pay.payDays(ym, M.store.S.pay).net, W(`payDays('${ym}',S.pay).net`));
    same(`${tag} monthStat ${ym}`, M.stats.monthStat(ym), W(`monthStat('${ym}')`));
    same(`${tag} monthTotals ${ym}`, M.shifts.monthTotals(new Date(+ym.slice(0, 4), +ym.slice(5) - 1, 1)), W(`monthTotals(new Date(${+ym.slice(0, 4)},${+ym.slice(5) - 1},1))`));
  }
  same(`${tag} payRange`, M.pay.payRange('2026-09-28', '2026-10-04'), W(`payRange('2026-09-28','2026-10-04')`));
  same(`${tag} whatIf`, M.pay.payWhatIf({ '2026-10-20': { t: 'n' }, '2026-10-21': null }), W(`payWhatIf({'2026-10-20':{t:'n'},'2026-10-21':null})`));
  same(`${tag} checkExplain`, M.pay.payCheckExplain('2026-09', 900), W(`payCheckExplain('2026-09',900)`));
  same(`${tag} detect`, M.shifts.detect(), W('detect()'));
  same(`${tag} goalState`, M.brigade.goalState('2026-10'), W(`goalState('2026-10')`));
  same(`${tag} nextShift`, (x => x && [x.k, +x.a, +x.b, x.t.id])(M.shifts.nextShift(new Date(NOW))), W(`(x=>x&&[x.k,+x.a,+x.b,x.t.id])(nextShift(new Date()))`));
  same(`${tag} pending`, (x => x && [x.k, +x.b])(M.brigade.pendingConfirm(new Date(NOW))), W(`(x=>x&&[x.k,+x.b])(pendingConfirm(new Date()))`));
  same(`${tag} daySegs`, M.shifts.daySegs('2026-10-14'), W(`daySegs('2026-10-14')`));
  same(`${tag} buildShare`, M.friends.buildShare(), W('buildShare()'));
  same(`${tag} ics`, (M.shifts.buildIcs() || '').replace(/DTSTAMP:\S+/g, ''), W(`(buildIcs()||'').replace(/DTSTAMP:\\S+/g,'')`));
  same(`${tag} reminderItems`, M.shifts.reminderItems('2026-10-15'), W(`reminderItems('2026-10-15')`));
  same(`${tag} find`, M.stats.findDays('замет', new Set(['n'])), (W(`findQ='замет';findT.clear();findT.add('n');0`), JSON.parse(W(`(()=>{const q=findQ.trim().toLowerCase(),keys=[];let hrs=0;for(const[k,e]of Object.entries(S.days)){const ids=new Set([e.t,...Object.keys(e.ov||{})].filter(id=>id&&type(id)));if(findT.size&&![...findT].some(id=>ids.has(id)))continue;const note=e.note||'';if(q){const names=[...ids].map(id=>nm(type(id))).join(' ');if(!(note+' '+names).toLowerCase().includes(q))continue}else if(!findT.size&&!note)continue;keys.push(k);const t=e.t&&type(e.t);if(t&&!t.overlay)hrs+=dayHours(e,t);for(const v of Object.values(e.ov||{}))hrs+=+v||0}keys.sort().reverse();return JSON.stringify({keys,hrs:r2(hrs)})})()`))));
  for (const ph of ['ночные 12-16', 'дневная смена с 8 до 18 завтра', 'nadčas 3 часа 20.10', 'отпуск 1.11-5.11', 'смена пятница', 'overtime 2.5h tomorrow', 'очисти все пятницы', 'Nachtschicht 22-6 morgen', 'выходной 25', 'смена 7:30-15:45 понедельник'])
    for (const clr of [false, true]) same(`${tag} cmd "${ph}" ${clr}`, (p => p && { ...p, t: p.t.id || p.t.color })(M.command.cmdParse(ph, clr)), W(`(p=>p&&{...p,t:p.t.id||p.t.color})(cmdParse(${JSON.stringify(ph)},${clr}))`));
}
// ответ нейросети → предложение настроек
const aiText = JSON.stringify({ mode: 'regular', payType: 'monthly', month: '2026-09', gross: 1689.4, net: 1301.2, base: 1450, dayHours: 8, fundHours: 176, hoursWorked: 168,
  premiums: { night: { amount: 42.1, hours: 40 }, sat: { amount: 21.04, hours: 8 }, overtime: { amount: 60.5, hours: 6, baseAmount: 0 } },
  absence: { vacation: { amount: 98.2, hours: 16, days: 2 } }, avgNah: 6.14, contributions: [{ name: 'ZP', amount: 67.58 }, { name: 'SP', amount: 158.81 }], tax: 161.81, taxFree: 479.48,
  bonuses: [{ name: 'Prémia', amount: 72.5, basis: 'percent' }, { name: 'Jednorazová', amount: 50, recurring: false }] });
same('aiProposal', M.pay.aiAnalyze(aiText).prop, W(`aiAnalyze(${JSON.stringify(aiText)}),aiProp`));
// настоящие листки бригадника (Minebea, июль и сентябрь 2026): нейросеть не нашла nezdaniteľnú časť — ставка всё равно 19 % и часть 497,23
const slip = JSON.stringify({ mode: 'student', payType: 'hourly', month: '2026-09', rate: 6.5, hoursWorked: 88, official: 88, baseWage: 572, gross: 1036.75, net: 886.8, contribBase: 836.75,
  contributions: [{ name: 'DPs-zamestnanec', amount: 33.47 }, { name: 'DPi-zamestnanec', amount: 25.1 }], contribTotal: 58.57, tax: 91.38, taxFree: null, bonuses: [{ name: 'dohoda - odmena', amount: 464.75, basis: 'fixed' }] });
const want = (name, got, exp) => { if (JSON.stringify(got) === JSON.stringify(exp)) ok++; else { fail++; console.log('НЕ ТАК', name, 'есть', JSON.stringify(got), 'надо', JSON.stringify(exp)) } };
for (const [who, p] of [['прил', M.pay.aiAnalyze(slip).prop], ['сайт', W(`aiAnalyze(${JSON.stringify(slip)}),aiProp`)]]) want(`${who}: налог по листку`, [p.taxRate, p.taxFree, p.deduct], [19, 497.23, 200]);
{
  // часы как на листке: июль 106,5 ч (598 + 94,25), сентябрь 159,5 ч (572 + 464,75), только будни, без надбавок
  const S = JSON.parse(JSON.stringify(M.store.DEF));
  S.types.push({ id: 'w', name: 'Brigáda', short: 'B', color: '#888888', hours: 8, start: '06:00', end: '14:00', lunch: 0, ignore: false });
  const fill = (y, m, hrs) => { let left = hrs; for (let d = 1; left > 0; d++) { const dt = new Date(y, m - 1, d); if (dt.getDay() === 0 || dt.getDay() === 6) continue; const h = Math.min(8, left); const k = `${y}-${String(m).padStart(2, '0')}-${String(d).padStart(2, '0')}`; S.days[k] = h === 8 ? { t: 'w' } : { t: 'w', s: '06:00', e: `${String(6 + Math.floor(h)).padStart(2, '0')}:${h % 1 ? '30' : '00'}` }; left -= h } };
  fill(2026, 7, 106.5); fill(2026, 9, 159.5);
  S.pay = M.pay.payDefaults('student', 6.5, 'hourly');
  Object.assign(S.pay, { taxFree: 497.23, prem: { night: { v: 0, unit: '€' }, sat: { v: 0, unit: '€' }, sun: { v: 0, unit: '€' }, hol: { v: 0, unit: '€' } } });
  const js = JSON.stringify(S);
  W(`S=JSON.parse(${JSON.stringify(js)});normalize();`); M.store.setS(JSON.parse(js));
  // настройки, сохранённые до исправления (9,34 % без необлагаемой части), чинятся сами — и расчёт снова как на листке
  const old = JSON.parse(js); Object.assign(old.pay, { taxRate: 9.34, taxFree: 0 }); delete old.pay.taxFix;
  W(`S=JSON.parse(${JSON.stringify(JSON.stringify(old))});normalize();`); M.store.setS(JSON.parse(JSON.stringify(old)));
  want('прил: старые настройки чинятся', [M.pay.payCalc('2026-07', M.store.S.pay).net, M.store.S.pay.taxRate, M.store.S.pay.taxFree], [627.29, 19, 497.23]);
  want('сайт: старые настройки чинятся', W(`[payCalc('2026-07',S.pay).net,S.pay.taxRate,S.pay.taxFree]`), [627.29, 19, 497.23]);
  W(`S=JSON.parse(${JSON.stringify(js)});normalize();`); M.store.setS(JSON.parse(js));
  for (const [ym, net] of [['2026-07', 627.29], ['2026-09', 886.8]]) {
    want(`прил: на руки ${ym} как на листке`, M.pay.payCalc(ym, M.store.S.pay).net, net);
    want(`сайт: на руки ${ym} как на листке`, W(`payCalc('${ym}',S.pay).net`), net);
  }
}
// вредоносный файл импорта: код в цвете, названиях, ключах и числах — после загрузки ничего опасного не остаётся, сайт и приложение чистят одинаково
{
  const X = '"><img src=x onerror=alert(1)>';
  const bad = { types: [{ id: 'd', key: 'd', color: 'red;background:url(//evil)', name: X, short: '<b>', hours: '1e999', start: '25:99', end: '07:00', lunch: -5 },
    { id: X, color: '#123456', hours: 8 }, { id: 'ot', key: 'ot', color: '#f97316', hours: 4, overlay: 1, ignore: 'yes' }, null, 'x', { id: 'd', color: '#000000' }],
    days: { '2026-10-01': { t: 'd', s: X, e: '10:00', note: 5, emo: X, ov: { ot: 'NaN', [X]: 3 }, ovp: { ot: X }, ovs: { ot: X }, ovr: { ot: X } }, [X]: { t: 'd' }, '2026-10-02': 'str', '2026-10-03': { t: 'nope', note: 'ok<i>' } },
    seed: [X, 'pg'], tpl: [{ s: X, e: '10:00' }, { s: '08:00', e: '16:00' }], busyWd: [1, X, 9], goal: { u: X, v: X }, profile: { name: X + 'имя', av: X },
    fan: { hide: [X, 'pay'], items: [{ id: 'a1', title: X, text: X, icon: X, color: X, date: X }, { id: X }] },
    pay: { mode: 'student', payType: X, rate: X, taxRate: 19, contrib: [[X, '4'], 'x', ['Ok', X]], bonus: [{ n: X, v: X, u: X }], prem: { night: X, sat: { v: X, unit: X } }, rules: { otMode: X }, fund: { [X]: 1, '2026-10': X }, avgBy: { '2026-10': { nah: X } } } };
  const js = JSON.stringify(bad);
  W(`S=JSON.parse(${JSON.stringify(js)});normalize();`); M.store.setS(JSON.parse(js));
  const a = JSON.stringify(M.store.S), b = W('JSON.stringify(S)');
  want('вредоносный файл: сайт и приложение чистят одинаково', a === b, true);
  // заметка дня — свободный текст («<3» писать можно): она нигде не вставляется как разметка, поэтому её не трогаем и здесь не проверяем
  want('вредоносный файл: нет разметки и кода', /[<>]|url\(|javascript:/.test(a.replace(/"note":"[^"]*"/g, '')), false);
  want('вредоносный файл: цвета только #rrggbb', M.store.S.types.every(t => /^#[0-9a-f]{6}$/i.test(t.color)), true);
  want('вредоносный файл: лишние категории и дни убраны', [M.store.S.types.some(t => t.id === 'd'), Object.keys(M.store.S.days).sort()], [true, ['2026-10-01', '2026-10-03']]);
  want('вредоносный файл: расчёт не падает', Number.isFinite(M.pay.payCalc('2026-10', M.store.S.pay).net) && Number.isFinite(W(`payCalc('2026-10',S.pay).net`)), true);
}
console.log(fail ? `НЕ СОВПАЛО: ${fail} из ${ok + fail}` : `совпадает с сайтом: ${ok} проверок`);
process.exit(fail ? 1 : 0);
