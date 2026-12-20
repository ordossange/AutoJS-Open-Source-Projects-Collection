// Строка «скажи, что поставить»: разбор фразы на 8 языках (категория, даты, время, дни недели) и постановка смены. Как js/command.js сайта.
import { S, type, nm, fmt, toMin, isWork, snap, done, cleanup, nf } from './store';
import { tr } from './i18n';
import { V } from './view';
import { isBrig } from './brigade';
import { earnOn, dayWith, payWhatIf } from './pay';

const CMD_ALIAS = {
  d: /днев|день|\bдни\b|денн|\bday|\bden\b|denn|\btag\b|nappal|\bdní\b/,
  n: /ночн|ночь|ноч|night|\bnoc|noč|nacht|éjsz|\béj\b|нічн|ніч/,
  o: /выходн|вихідн|\boff\b|voln|\bfrei|szabadnap|pihen|wolne|\bwol/,
  v: /отпуск|відпуст|dovol|vacat|urlaub|szabads|urlop/,
  s: /больнич|лікарн|ošetř|nemoc|\bsick|krank|beteg|chorob/,
  pg: /paragraf|параграф/,
  ot: /nadč|nadc|надчас|сверхур|надур|overtime|überst|túlór|nadgodz/,
};
const CMD_SHIFT = /смен|змін|смін|směn|zmian|zmien|schicht|shift|műszak|muszak/;
const CMD_TODAY = /сегодня|сьогодні|\btoday|dnes\b|dziś|dzis|heute|\bma\b/;
const CMD_TOMORROW = /послезавтра|післязавтра|pozajtra|pozítří|pojutrze|übermorgen|day after tomorrow|holnapután|завтра|\btomorrow|zajtra|zítra|jutro|morgen|holnap/;
const CMD_AFTER = /послезавтра|післязавтра|pozajtra|pozítří|pojutrze|übermorgen|day after tomorrow|holnapután/;
const CMD_YESTERDAY = /вчера|вчора|\byesterday|včera|wczoraj|gestern|tegnap/;
// дни недели: 0 = понедельник … 6 = воскресенье
const CMD_WD = [
  /(?:^|[^\p{L}])(?:понедельн|понеділ|pondel|pondě|poniedział|montag|monday|hétf|hetf|пн(?![\p{L}])|mon(?![\p{L}]))/u,
  /(?:^|[^\p{L}])(?:вторник|вівтор|utor|úter|uter|wtorek|dienstag|tuesday|kedd|вт(?![\p{L}])|tue(?![\p{L}]))/u,
  /(?:^|[^\p{L}])(?:сред|серед|streda|středa|stred|środ|srod|mittwoch|wednesday|szerd|ср(?![\p{L}])|wed(?![\p{L}]))/u,
  /(?:^|[^\p{L}])(?:четверг|четвер|štvrt|stvrt|čtvrt|ctvrt|czwart|donnerstag|thursday|csütörtök|csutortok|чт(?![\p{L}])|thu(?![\p{L}]))/u,
  /(?:^|[^\p{L}])(?:пятниц|п[’'ʼ]ятниц|piatok|pátek|patek|piątek|piatek|freitag|friday|péntek|pentek|пт(?![\p{L}])|fri(?![\p{L}]))/u,
  /(?:^|[^\p{L}])(?:суббот|субот|sobot|samstag|sonnabend|saturday|szombat|сб(?![\p{L}])|sat(?![\p{L}]))/u,
  /(?:^|[^\p{L}])(?:воскресен|неділ|nedeľ|nedel|neděl|niedziel|sonntag|sunday|vasárnap|vasarnap|вс(?![\p{L}])|нд(?![\p{L}])|sun(?![\p{L}]))/u,
];
const CMD_MON = [
  /январ|січн|január|janu[aá]ra?|leden|ledn|stycz|januar|january|\bjan\b/u,
  /феврал|лют|február|február|únor|unor|lut(?![\p{L}])|februar|february|\bfeb\b/u,
  /март|берез|marec|marca|březen|brezen|března|marz|marc|märz|march|\bmar\b|március/u,
  /апрел|квіт|apríl|aprí|duben|dubn|kwiet|april|\bapr\b|április/u,
  /(?:^|[^\p{L}])ма[йя]|трав|máj|maj|květ|kvet|kwie?t?|(?:^|[^\p{L}])mai(?![\p{L}])|\bmay\b|május/u,
  /июн|черв|jún|jun[ei]|červen(?!ec)|cerven(?!ec)|czerw|\bjuni\b|\bjune\b|június/u,
  /июл|лип|júl|jul[iy]|červenec|cervenec|lipc|\bjuli\b|\bjuly\b|július/u,
  /август|серп|august|srpen|srpn|sierp|augusztus/u,
  /сентябр|верес|september|septemb|září|zari|wrze|szeptember/u,
  /октябр|жовт|október|októb|říjen|rijen|října|rijna|paźdz|pazdz|oktober|october|\boct\b/u,
  /ноябр|листопад|november|novemb|listopad/u,
  /декабр|груд|december|decemb|prosin|grud/u,
];
const hmOf = (h, m) => `${String(h).padStart(2, '0')}:${String(m || 0).padStart(2, '0')}`;
const timeOk = (h, m) => h >= 0 && h <= 24 && (m || 0) >= 0 && (m || 0) < 60 && !(h === 24 && m > 0);
export const CMD_CLEAR = /очист|удал|убер|убр[аи]|сотр|сброс|видал|прибер|скас|clear|delet|remove|erase|wipe|vymaž|vymaz|zmaž|zmaz|odstr|smaž|smaz|usu[nń]|wyczy|skasuj|lösch|losch|entfern|töröl|torol/;
export const CMD_ALL = /(?:^|[^\p{L}])(?:все|всё|усі|всі|all|alle|vše|vsetk|všetk|vsech|všech|minden|wszystk)/u;
export const hasShift = k => { const e = S.days[k]; return !!(e && (e.t && type(e.t) || e.busy || (e.ov && Object.keys(e.ov).length))) };

export function cmdParse(raw, clear = false) {
  let s = ' ' + String(raw || '').toLowerCase().replace(/[–—]/g, '-') + ' ';
  s = s.replace(/(\d{1,2}(?::\d{2})?)\s*-?\s*t[óőo]l\s+(\d{1,2}(?::\d{2})?)\s*-?\s*ig/g, '$1-$2');
  const now = new Date(), today = new Date(now.getFullYear(), now.getMonth(), now.getDate());
  const bd = V.view === 'month' ? V.cur : now;
  const by = bd.getFullYear(), bm = bd.getMonth();
  let t = null;
  const order = S.types.slice().sort((a, b) => (b.overlay ? 1 : 0) - (a.overlay ? 1 : 0));
  for (const x of clear ? [] : order) {
    const al = CMD_ALIAS[x.key];
    if (al && al.test(s)) { t = x; break }
    if (!al) { const nmv = nm(x).toLowerCase(), stem = nmv.slice(0, Math.max(3, nmv.length - 2)); if (stem && s.includes(stem)) { t = x; break } }
  }
  const generic = CMD_SHIFT.test(s);
  let hours = null;
  const hd = s.match(/(\d+[.,]\d+)\s*(?:ч\b|час|h\b|hod|hrs?\b|std|stund|óra|godz)/);
  if (hd) { hours = parseFloat(hd[1].replace(',', '.')); s = s.replace(hd[0], ' ') }
  const keys = [];
  const addKey = (y, m, d) => { const dt = new Date(y, m - 1, d); if (dt.getFullYear() === y && dt.getMonth() === m - 1 && dt.getDate() === d) { const k = fmt(dt); if (!keys.includes(k)) keys.push(k) } };
  const yr = v => v ? (v.length === 2 ? 2000 + +v : +v) : by;
  const D = '(\\d{1,2})[./](\\d{1,2})(?:[./](\\d{2,4}))?';
  const rr = s.match(new RegExp(D + '\\s*(?:-|по|до|to|bis|ig|do|till)\\s*' + D));
  if (rr && +rr[2] >= 1 && +rr[2] <= 12 && +rr[5] >= 1 && +rr[5] <= 12) {
    const a = new Date(yr(rr[3]), +rr[2] - 1, +rr[1]), b = new Date(yr(rr[6]), +rr[5] - 1, +rr[4]);
    for (let d = new Date(a), n = 0; d <= b && n < 62; d.setDate(d.getDate() + 1), n++) addKey(d.getFullYear(), d.getMonth() + 1, d.getDate());
    s = s.replace(rr[0], ' ');
  }
  const dre = new RegExp(D, 'g'); let dm; const dateTxt = [];
  while ((dm = dre.exec(s))) { const dd = +dm[1], mm = +dm[2]; if (mm >= 1 && mm <= 12 && dd >= 1 && dd <= 31) { addKey(yr(dm[3]), mm, dd); dateTxt.push(dm[0]) } }
  dateTxt.forEach(x => { s = s.replace(x, ' ') });
  let monIdx = -1;
  for (let i = 0; i < 12; i++) if (CMD_MON[i].test(s)) { monIdx = i; break }
  const wdSet = [];
  CMD_WD.forEach((re, i) => { if (re.test(s)) wdSet.push(i) });
  const explicitDate = keys.length > 0 || monIdx >= 0 || wdSet.length > 0;
  let tms = null;
  const T = '(\\d{1,2})(?::(\\d{2}))?';
  const tre = new RegExp('(?:(?:з|с|от|від|from|od|von|ab|da)\\s*)?' + T + '\\s*(-|по|до|to|bis|ig|do|till)\\s*' + T + '(?:\\s*(ч\\b|час|год|hod|h\\b|uhr|óra|godz))?');
  const tm = clear ? null : s.match(tre);
  if (tm) {
    const h1 = +tm[1], m1 = tm[2] === undefined ? 0 : +tm[2], h2 = +tm[4], m2 = tm[5] === undefined ? 0 : +tm[5];
    const colon = tm[2] !== undefined || tm[5] !== undefined, unit = !!tm[6];
    const wrap = h2 <= h1 && !(h1 === h2 && m1 === m2) || h2 === 0;
    const namedOnly = t && !generic;
    let isTime = colon || unit || wrap || explicitDate || generic || !t;
    if (namedOnly && !colon && !unit && !wrap && !explicitDate) isTime = false;
    if (isTime && timeOk(h1, m1) && timeOk(h2, m2)) { tms = { s: hmOf(h1 % 24, m1), e: hmOf(h2 % 24, m2) }; s = s.replace(tm[0], ' ') }
  }
  const hm = hours === null && s.match(/(\d+(?:[.,]\d+)?)\s*(?:ч\b|час|h\b|hod|hrs?\b|std|stund|óra|godz)/);
  if (hm) { hours = parseFloat(hm[1].replace(',', '.')); s = s.replace(hm[0], ' ') }
  const tgtY = by, tgtM = monIdx >= 0 ? monIdx : bm;
  const dim = new Date(tgtY, tgtM + 1, 0).getDate();
  let nums = [];
  const r = s.match(/(\d{1,2})\s*(?:-|по|до|to|bis|ig|do|till)\s*(\d{1,2})/);
  if (r && +r[1] <= +r[2]) for (let i = +r[1]; i <= Math.min(dim, +r[2]); i++) nums.push(i);
  else nums = [...new Set((s.match(/\b\d{1,2}\b/g) || []).map(Number).filter(n => n >= 1 && n <= dim))];
  nums.forEach(d => addKey(tgtY, tgtM + 1, d));
  const rel = n => { const d = new Date(today.getFullYear(), today.getMonth(), today.getDate() + n); addKey(d.getFullYear(), d.getMonth() + 1, d.getDate()) };
  if (CMD_AFTER.test(s)) rel(2);
  else if (CMD_TOMORROW.test(s)) rel(1);
  else if (CMD_YESTERDAY.test(s)) rel(-1);
  else if (CMD_TODAY.test(s) && !keys.length) rel(0);
  if (clear) {
    const needPick = keys.length === 0;
    const pre = [];
    if (needPick && wdSet.length) { for (let d = 1; d <= dim; d++) { const dt = new Date(tgtY, tgtM, d); if (wdSet.includes((dt.getDay() + 6) % 7) && hasShift(fmt(dt))) pre.push(fmt(dt)) } }
    return { clear: true, t: { color: '#ef4444' }, keys: keys.filter(hasShift), needPick, pre, wd: wdSet.length > 0, pm: { y: tgtY, m: tgtM } };
  }
  if (!t) {
    if (!tms && !generic) return null;
    const st = tms ? toMin(tms.s) : 600, en = tms ? toMin(tms.e) : 0;
    const night = tms ? (en <= st || st >= 18 * 60 || st < 6 * 60) : false;
    t = S.types.find(x => x.key === (night ? 'n' : 'd') && !x.overlay) || S.types.find(x => isWork(x));
    if (!t) return null;
  }
  if (t.overlay) {
    if (tms && !(hours > 0)) { const d = (toMin(tms.e) - toMin(tms.s) + 1440) % 1440; hours = Math.round(d / 60 * 100) / 100 }
    if (!(hours > 0)) hours = +t.hours || 2;
  } else if (!isWork(t)) tms = null;
  const needPick = keys.length === 0;
  const pre = [];
  if (needPick && wdSet.length) {
    for (let d = 1; d <= dim; d++) { const dt = new Date(tgtY, tgtM, d); if (wdSet.includes((dt.getDay() + 6) % 7)) pre.push(fmt(dt)) }
  }
  return { t, keys, hours, times: tms, needPick, pre, pm: { y: tgtY, m: tgtM } };
}
// разобрать фразу целиком (с «очисти» и «все»): {p} — что поставить, или {err: ключ перевода}
export function cmdPrepare(raw) {
  const low = ' ' + raw.toLowerCase() + ' ', isClr = CMD_CLEAR.test(low);
  const p = cmdParse(raw, isClr);
  if (!p) return { err: 'cmdUnk' };
  if (isClr && p.needPick && p.wd && p.pre.length && !CMD_ALL.test(low)) p.keys = [];
  if (isClr && p.needPick && CMD_ALL.test(low)) {
    p.needPick = false; p.keys = p.wd ? p.pre.slice() : [];
    if (!p.wd) for (let d = 1, n = new Date(p.pm.y, p.pm.m + 1, 0).getDate(); d <= n; d++) { const k = fmt(new Date(p.pm.y, p.pm.m, d)); if (hasShift(k)) p.keys.push(k) }
  }
  if (isClr && !p.needPick && !p.keys.length) return { err: 'cmdNone' };
  p.sel = new Set(p.pre);
  return { p };
}
export const cmdLabel = p => `${nm(p.t)}${p.times ? ` ${p.times.s}–${p.times.e}` : ''}${p.t.overlay && p.hours ? ` +${nf(p.hours)} ${tr('h')}` : ''}`;
export const cmdTitle = p => p.clear ? (p.needPick ? tr('cmdClrPick') : tr('cmdClrTitle', { n: p.keys.length })) : p.needPick ? tr('cmdPick', { c: cmdLabel(p) }) : tr('cmdTitle', { c: cmdLabel(p), n: p.keys.length });
// PRO: насколько вырастет «на руки», если поставить выбранное
export function cmdWorth(p) {
  if (p.clear || !earnOn()) return 0;
  const keys = p.needPick ? [...p.sel] : p.keys; if (!keys.length) return 0;
  const ch = {};
  for (const k of keys) {
    if (p.t.overlay) { const x = { ...(S.days[k] || {}) }; x.ov = { ...(x.ov || {}), [p.t.id]: p.hours }; ch[k] = x }
    else ch[k] = dayWith(k, p.t, p.times);
  }
  return Math.round(payWhatIf(ch));
}
export function cmdApply(p) {
  const keys = (p.needPick ? [...p.sel] : p.keys).sort();
  if (!keys.length) return false;
  snap();
  if (p.clear) {
    for (const k of keys) { const x = S.days[k]; if (!x) continue; for (const f of ['t', 'auto', 's', 'e', 'ok', 'busy', 'ov', 'ovp', 'ovr', 'ovs']) delete x[f]; cleanup(k) }
    done(tr('shiftCleared')); return true;
  }
  for (const k of keys) {
    const x = S.days[k] || {};
    if (p.t.overlay) { x.ov = x.ov || {}; x.ov[p.t.id] = p.hours; if (p.times) { x.ovs = x.ovs || {}; x.ovs[p.t.id] = p.times.s } }
    else {
      x.t = p.t.id; delete x.auto; delete x.busy; delete x.ok;
      if (p.times) { x.s = p.times.s; x.e = p.times.e } else { delete x.s; delete x.e }
      if (isBrig() && k < fmt(new Date())) x.ok = 1;
    }
    S.days[k] = x;
  }
  done(tr('shiftChanged'));
  return true;
}
