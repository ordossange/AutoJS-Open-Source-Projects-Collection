// Зарплата (Словакия) и разбор ответа нейросети по расчётным листам. Логика та же, что у сайта (js/pay.js).
// Два типа оплаты: почасовая и оклад в месяц (hrubá mzda). Надбавки — в €/ч или в % от часовой ставки.
import { S, type, fmt, parse, times, dayHours, isWork, r2, snap, done } from './store';
import { tr } from './i18n';
import { holidaysFor } from './holidays';
import { monthKey } from './view';
import { R, setRole } from './role';
import { paidOn, premiumOn } from './sub';

export const fx = n => (Math.round(n * 100) / 100).toFixed(2).replace('.', ',');
const trunc2 = n => Math.floor(n * 100 + 1e-6) / 100;
// зарплата — платная функция
export const payOn = () => !!(S.pay && S.pay.mode !== 'none' && (S.pay.rate || S.pay.base)) && paidOn();
// заработок на экранах: подписка активна и зарплата настроена
export const earnOn = () => premiumOn() && payOn();
const NCZD = 497.23;   // nezdaniteľná časť základu dane na mesiac, 2026 (на листе — «Daňov. -497,23»)
export function payDefaults(mode, v, ptype = 'hourly') {
  const E = x => ({ v: x, unit: '€' });
  const c = { mode, payType: ptype, rate: ptype === 'hourly' ? v : 0, base: ptype === 'monthly' ? v : 0, dayH: 8, fund: {}, otPct: 0, vacH: 8, pgH: 4, avgNem: 0, avgNah: 0, nem1: 25, nem2: 55, calib: 1, official: {}, childBonus: 0, avgBy: {}, avgNemUnit: 'day', netAdd: {}, rules: { otMode: 'marked', otPremBase: 'rate', otBasePaid: true, absencePay: 'avg' } };
  return mode === 'student'
    ? { ...c, prem: { night: E(0), sat: E(2.63), sun: E(0), hol: E(0) }, contrib: [['Starobné poistenie', 4], ['Invalidné poistenie', 3]], deduct: 200, taxRate: 19, taxFree: 0 }
    : { ...c, otPct: 25, prem: { night: E(1.05), sat: E(2.63), sun: E(5.26), hol: E(5.26) },
      contrib: [['Zdravotné poistenie', 4], ['Nemocenské poistenie', 1.4], ['Starobné poistenie', 4], ['Invalidné poistenie', 3], ['Poistenie v nezamestnanosti', 1]],
      deduct: 0, taxRate: 15, taxFree: NCZD };
}
// приводит настройки старого формата к новому
export function payFix(P) {
  P.payType = P.payType || 'hourly'; P.base = +P.base || 0; P.dayH = +P.dayH || 8; P.fund = P.fund || {}; P.official = P.official || {}; P.bonus = P.bonus || []; P.bonus.forEach(b => { if (b.lose === undefined) b.lose = /omo/i.test(b.n || '') }); P.extra = P.extra || {}; P.avgBy = P.avgBy || {}; P.netAdd = P.netAdd || {};
  P.rules = Object.assign({ otMode: 'marked', otPremBase: 'rate', otBasePaid: true, absencePay: 'avg' }, P.rules || {});
  // priemer na nemoc на листе — это € в ДЕНЬ. Раньше он хранился как €/ч: переводим один раз
  if (P.avgNemUnit !== 'day') { if (+P.avgNem) P.avgNem = Math.round(P.avgNem * (+P.vacH || 8) * 10000) / 10000; P.avgNemUnit = 'day' }
  for (const k of ['night', 'sat', 'sun', 'hol']) { const x = P.prem[k]; if (typeof x === 'number') P.prem[k] = { v: x, unit: '€' } }
  // Разбор листа до версии 4.23 не видел у бригадника nezdaniteľnú časť и подгонял ставку налога под один месяц (выходило, например, 9,34 %).
  // «Некруглая» ставка при нулевой необлагаемой части — след этой ошибки (с зарплаты удерживают ровно 19 %): один раз исправляем на 19 % и 497,23 €
  if (!P.taxFix) { P.taxFix = 1; if (P.mode === 'student' && !(+P.taxFree > 0) && +P.taxRate > 0 && ![15, 19, 25].includes(+P.taxRate)) { P.taxRate = 19; P.taxFree = NCZD } }
  return P;
}
// priemer меняется от месяца к месяцу: берём значение этого месяца, иначе ближайшего предыдущего, иначе общее
export function avgFor(ym, P) {
  const by = P.avgBy || {}, keys = Object.keys(by).sort();
  const pick = fld => { let r = null; for (const k of keys) { if (k > ym) break; if (+(by[k] && by[k][fld])) r = k } return r };
  const kn = pick('nah'), km = pick('nem');
  const nah = kn ? +by[kn].nah : +P.avgNah || 0, nem = km ? +by[km].nem : +P.avgNem || 0;
  const from = [kn, km].filter(k => k && k !== ym).sort().pop() || null;
  return { nah, nem, from };
}
// фонд рабочего времени месяца: будни без праздников × часов в дне (можно задать вручную)
export function fundHours(ym, P) {
  if (+P.fund[ym]) return +P.fund[ym];
  const [y, m] = ym.split('-').map(Number), n = new Date(y, m, 0).getDate(), hol = holidaysFor('SK', y); let d = 0;
  for (let i = 1; i <= n; i++) { const dt = new Date(y, m - 1, i), w = dt.getDay(); if (w > 0 && w < 6 && !hol[fmt(dt)]) d++ }
  return d * P.dayH;
}
// часы смены по группам: обычные, ночные (22:00–06:00), суббота, воскресенье, праздник (с учётом вычета обеда)
function bands(k, e, t) {
  const x = times(e, t), net = dayHours(e, t), date = parse(k);
  const fl = [0, 1].map(i => { const d = new Date(date.getFullYear(), date.getMonth(), date.getDate() + i);
    return { hol: !!holidaysFor('SK', d.getFullYear())[fmt(d)], sat: d.getDay() === 6, sun: d.getDay() === 0 } });
  const out = { base: net, night: 0, sat: 0, sun: 0, hol: 0 };
  if (!x) { const f = fl[0]; if (f.hol) out.hol = net; else if (f.sat) out.sat = net; else if (f.sun) out.sun = net; return out }
  const s = toMin_(x[0]); let en = toMin_(x[1]); if (en <= s) en += 1440;
  const f = en > s ? net / ((en - s) / 60) : 0;
  const ov = (a, b) => Math.max(0, Math.min(b, en) - Math.max(a, s)) / 60 * f;
  out.night = ov(0, 360) + ov(1320, 1800) + ov(2760, 3240);
  [0, 1].forEach(i => { const m = ov(i * 1440, (i + 1) * 1440); if (fl[i].hol) out.hol += m; else if (fl[i].sat) out.sat += m; else if (fl[i].sun) out.sun += m });
  return out;
}
const toMin_ = s => { const [a, b] = s.split(':').map(Number); return a * 60 + b };
// какой по счёту день подряд идёт больничный (для оплаты фирмой первых 10 дней)
function pnIndex(k) {
  let n = 1; const d = parse(k);
  for (;;) { d.setDate(d.getDate() - 1); const e = S.days[fmt(d)], t = e && e.t && type(e.t); if (t && t.key === 's') n++; else return n }
}
export function payCalc(ym, P, upTo) {
  payFix(P);
  const C = { shifts: 0, hours: 0, night: 0, sat: 0, sun: 0, hol: 0, ot: 0, otMarked: 0, vacDays: 0, pgH: 0, pgDays: 0, pnDays: 0, pnAll: 0, pnRaw: 0 };
  const monthly = P.payType === 'monthly', st = P.mode === 'student';
  C.fund = monthly ? fundHours(ym, P) : 0;
  C.hr = monthly ? (C.fund ? P.base / C.fund : 0) : P.rate;
  const av = avgFor(ym, P), avgNah = av.nah || C.hr, avgNemDay = av.nem || C.hr * P.vacH;
  const Rr = P.rules, absRate = Rr.absencePay === 'rate' ? C.hr : avgNah, otRate = Rr.otPremBase === 'avg' ? avgNah : C.hr;
  for (const [k, e] of Object.entries(S.days)) {
    if (!k.startsWith(ym) || (upTo && k > upTo)) continue;
    const t = e.t && type(e.t);
    if (t && !t.overlay) {
      if (isWork(t)) { const b = bands(k, e, t); C.shifts++; C.hours += b.base; C.night += b.night; C.sat += b.sat; C.sun += b.sun; C.hol += b.hol }
      else if (t.key === 'v') C.vacDays++;
      else if (t.key === 'pg') { C.pgDays++; C.pgH += dayHours(e, t) || P.pgH }
      else if (t.key === 's') { C.pnAll++; const n = pnIndex(k); if (n <= 10) { C.pnDays++; C.pnRaw += avgNemDay * (n <= 3 ? P.nem1 : P.nem2) / 100 } }
    }
    for (const v of Object.values(e.ov || {})) C.otMarked += +v || 0;
  }
  // оклад уменьшается на часы отсутствия (отпуск, Paragraf, PN); их оплата идёт отдельными строками
  C.absH = monthly ? C.vacDays * P.vacH + C.pgH + C.pnAll * P.vacH : 0;
  C.basePay = monthly ? r2(P.base * (C.fund ? Math.max(0, 1 - C.absH / C.fund) : 1)) : r2(C.hours * P.rate);
  // надбавки фирма округляет вниз
  const pa = (h, pr) => trunc2(h * (pr.unit === '%' ? C.hr * pr.v / 100 : pr.v));
  C.prem = { night: pa(C.night, P.prem.night), sat: pa(C.sat, P.prem.sat), sun: pa(C.sun, P.prem.sun), hol: pa(C.hol, P.prem.hol) };
  const otAuto = monthly && !st && Rr.otMode === 'fund';
  if (otAuto) {
    const worked = C.hours + C.otMarked, paidAbs = C.vacDays * P.vacH + C.pgH;
    C.ot = Math.max(0, r2(worked + paidAbs - C.fund));
  } else C.ot = C.otMarked;
  C.otPay = r2(C.ot * ((Rr.otBasePaid || otAuto) ? C.hr : 0) + C.ot * otRate * P.otPct / 100);
  C.vacPay = st ? 0 : r2(C.vacDays * P.vacH * absRate);
  C.pgPay = st ? 0 : r2(C.pgH * absRate);
  C.pnPay = st ? 0 : r2(C.pnRaw);
  // бонус с отметкой «пропадает при PN / Paragraf» не начисляется, если в месяце есть хотя бы один такой день
  const absent = !st && (C.pnAll > 0 || C.pgDays > 0);
  C.bonuses = P.bonus.map(b => {
    const v = +b.v || 0;
    const a = b.u === '%' ? C.basePay * v / 100 : b.u === '€/h' ? C.hours * v : b.u === '€/s' ? C.shifts * v : v;
    const lost = !!b.lose && absent;
    return { n: b.n || '', u: b.u || '€', v, a: lost ? 0 : r2(a), lost, was: r2(a) };
  });
  C.extra = r2(+P.extra[ym] || 0);
  C.bonusTot = r2(C.bonuses.reduce((a, b) => a + b.a, 0) + C.extra);
  C.gross = r2(C.basePay + C.prem.night + C.prem.sat + C.prem.sun + C.prem.hol + C.otPay + C.vacPay + C.pgPay + C.pnPay + C.bonusTot);
  const base = Math.max(0, C.gross - P.deduct);
  C.contribs = P.contrib.map(([n, p]) => [n, p, trunc2(base * p / 100)]);
  C.cTot = r2(C.contribs.reduce((a, c) => a + c[2], 0));
  C.tax = r2(Math.max(0, Math.round(Math.max(0, C.gross - C.cTot - P.taxFree) * P.taxRate) / 100 - P.childBonus));
  C.net0 = r2(C.gross - C.cTot - C.tax);
  C.net = r2(C.net0 * P.calib);
  C.netAdd = r2(+P.netAdd[ym] || 0); C.payout = r2(C.net + C.netAdd);
  return C;
}
// Сколько «на руки» приходится на каждый день месяца: чистая сумма делится между днями по их доле в начислениях
export function payDays(ym, P) {
  const C = payCalc(ym, P), W = {}, st = P.mode === 'student', Rr = P.rules; let tot = 0;
  const av = avgFor(ym, P), avgNah = av.nah || C.hr, avgNemDay = av.nem || C.hr * P.vacH;
  const absRate = Rr.absencePay === 'rate' ? C.hr : avgNah, otRate = Rr.otPremBase === 'avg' ? avgNah : C.hr;
  const pr = (h, p) => h * (p.unit === '%' ? C.hr * p.v / 100 : p.v);
  for (const [k, e] of Object.entries(S.days)) {
    if (!k.startsWith(ym)) continue;
    const t = e.t && type(e.t); let w = 0, ot = 0;
    if (t && !t.overlay) {
      if (isWork(t)) { const b = bands(k, e, t); w += b.base * C.hr + pr(b.night, P.prem.night) + pr(b.sat, P.prem.sat) + pr(b.sun, P.prem.sun) + pr(b.hol, P.prem.hol) }
      else if (!st && t.key === 'v') w += P.vacH * absRate;
      else if (!st && t.key === 'pg') w += (dayHours(e, t) || P.pgH) * absRate;
      else if (!st && t.key === 's') { const n = pnIndex(k); if (n <= 10) w += avgNemDay * (n <= 3 ? P.nem1 : P.nem2) / 100 }
    }
    for (const v of Object.values(e.ov || {})) ot += +v || 0;
    w += ot * (C.hr + otRate * P.otPct / 100);
    if (w > 0) { W[k] = w; tot += w }
  }
  const net = {};
  for (const k in W) net[k] = C.net * W[k] / tot;
  return { C, net };
}
// «на руки» за отрезок дат включительно; отрезок может захватывать два месяца
export function payRange(from, to) {
  const P = S.pay, by = {}; let sum = 0;
  for (const d = parse(from), end = parse(to); d <= end; d.setDate(d.getDate() + 1)) {
    const k = fmt(d), ym = k.slice(0, 7);
    sum += (by[ym] || (by[ym] = payDays(ym, P).net))[k] || 0;
  }
  return sum;
}
// «Что если»: насколько изменится «на руки», если дни поменять так, как в changes ({ключ дня: новая запись или null})
export function payWhatIf(changes) {
  const P = S.pay, keys = Object.keys(changes), months = [...new Set(keys.map(k => k.slice(0, 7)))];
  const net = () => months.reduce((a, ym) => a + payCalc(ym, P).net, 0);
  const before = net(), saved = {};
  for (const k of keys) { saved[k] = S.days[k]; if (changes[k]) S.days[k] = changes[k]; else delete S.days[k] }
  try { return net() - before }
  finally { for (const k of keys) { if (saved[k] === undefined) delete S.days[k]; else S.days[k] = saved[k] } }
}
export function dayWith(k, t, tm) {
  const x = { ...(S.days[k] || {}), t: t.id }; delete x.auto; delete x.busy; delete x.ok; delete x.s; delete x.e;
  if (tm) { x.s = tm.s; x.e = tm.e }
  return x;
}
export function dayWithout(k) { const x = { ...(S.days[k] || {}) }; for (const f of ['t', 'auto', 's', 'e', 'ok', 'busy']) delete x[f]; return Object.keys(x).length ? x : null }
// Проверка листа: на сколько «на руки» с листа расходится с расчётом и на что это похоже
export function payCheckExplain(ym, actual) {
  const P = S.pay, C = payCalc(ym, P), diff = r2(actual - C.net), k = C.gross > 0 ? C.net / C.gross : 0.75;
  const res = { diff, calc: C.net, like: [], hours: null };
  if (Math.abs(diff) <= 1) return res;
  const parts = [['payNight', C.prem.night], ['paySat', C.prem.sat], ['paySun', C.prem.sun], ['payHol', C.prem.hol], ['Nadčas', C.otPay],
    ['payVac', C.vacPay], ['payPg', C.pgPay], ['payPn', C.pnPay], ['payExtra', C.extra], ...C.bonuses.map(b => ['=' + (b.n || tr('payBonus')), b.a])];
  const want = Math.abs(diff);
  for (const [name, gross] of parts) {
    const v = r2((gross || 0) * k);
    if (v > 0 && Math.abs(v - want) <= Math.max(1, want * 0.05)) res.like.push({ n: name.startsWith('=') ? name.slice(1) : name === 'Nadčas' ? name : tr(name), v });
  }
  if (C.hr > 0) res.hours = Math.round(want / (C.hr * k) * 2) / 2;
  return res;
}
// по числам с расчётного листа находит вычет из базы взносов, общий процент взносов и ставку налога
function learnFromSlip(g, b, o, t, nc, P) {
  const out = {};
  if (!(g > 0)) return out;
  const base = b > 0 ? b : g;
  out.deduct = Math.max(0, r2(g - base));
  if (o > 0) {
    const rate = o / base * 100, cur = P.contrib.reduce((a, c) => a + c[1], 0);
    out.contribRate = Math.round(rate * 100) / 100; out.keepContrib = Math.abs(rate - cur) < 0.06;
  }
  const free = nc > 0 ? nc : P.taxFree; if (nc > 0) out.taxFree = nc;
  if (t > 0) {
    const taxable = g - (o > 0 ? o : 0) - free;
    if (taxable > 0) { const r = t / taxable * 100, std = [15, 19, 25].find(x => Math.abs(r - x) < 0.4); out.taxRate = std ?? Math.round(r * 100) / 100 }
  }
  return out;
}
// какая подсказка относится к какому полю (по пути в настройках)
const HINTS = { rate: 'hRate', base: 'hBase', dayH: 'hDayH', otPct: 'hOtPct', taxRate: 'hTaxRate', deduct: 'hDeduct', taxFree: 'hTaxFree', childBonus: 'hChild',
  vacH: 'hVacH', pgH: 'hPgH', avgNah: 'hAvgNah', avgNem: 'hAvgNem', nem1: 'hNem', nem2: 'hNem', 'prem.night': 'hNight', 'prem.sat': 'hSat', 'prem.sun': 'hSun', 'prem.hol': 'hHol' };
export const hintKey = path => HINTS[path] || (path.startsWith('avgBy.') ? (path.endsWith('.nah') ? 'hAvgNah' : 'hAvgNem') : null) || HINTS[path.split('.').slice(0, 2).join('.')] ||
  (path.startsWith('fund.') ? 'hFund' : path.startsWith('official.') ? 'hOfficial' : path.startsWith('extra.') ? 'hExtra' : path.startsWith('contrib.') ? 'hContrib' : null);

/* ---------- ответ нейросети по расчётным листам ---------- */
export const PD = { draft: {} };   // черновик мастера зарплаты: {mode, type}
export function aiExtract(text) {
  const s = String(text || '').replace(/[“”„]/g, '"').replace(/[‘’]/g, "'");
  const a = s.indexOf('{'), b = s.lastIndexOf('}');
  if (a < 0 || b <= a) return null;
  const j = s.slice(a, b + 1);
  try { return JSON.parse(j) } catch {}
  try { return JSON.parse(j.replace(/\/\/.*$/gm, '').replace(/,\s*([}\]])/g, '$1')) } catch { return null }
}
const aiNum = v => {
  if (v === null || v === undefined || v === '') return null;
  const x = typeof v === 'number' ? v : parseFloat(String(v).replace(/[\s€]/g, '').replace(',', '.'));
  return Number.isFinite(x) ? x : null;
};
export function aiProposal(o) {
  if (!o || typeof o !== 'object') return { error: 'aiErrParse' };
  const gross = aiNum(o.gross), net = aiNum(o.net);
  if (!(gross > 0)) return { error: 'aiErrGross' };
  const P0 = S.pay && S.pay.mode !== 'none' ? S.pay : null;
  const mode = o.mode === 'student' || o.mode === 'regular' ? o.mode : (P0 ? P0.mode : (PD.draft && PD.draft.mode) || (R.role === 'student' ? 'student' : 'regular'));
  const payType = o.payType === 'monthly' ? 'monthly' : 'hourly', st = mode === 'student';
  const hours = aiNum(o.hoursWorked), official = aiNum(o.official), baseWage = aiNum(o.baseWage);
  let rate = aiNum(o.rate), base = aiNum(o.base);
  if (payType === 'hourly' && !(rate > 0) && baseWage > 0) { const h = official > 0 ? official : hours; if (h > 0) rate = r2(baseWage / h) }
  if (payType === 'monthly' && !(base > 0) && baseWage > 0) base = baseWage;
  const clamp = (x, lo, hi) => x === null || x < lo || x > hi ? null : x;
  rate = clamp(rate, 0.01, 500); base = clamp(base, 1, 100000);
  const dayH = clamp(aiNum(o.dayHours), 1, 24);
  const pm = o.premiums && typeof o.premiums === 'object' ? o.premiums : {};
  const perH = k => { const x = pm[k]; if (!x || typeof x !== 'object') return { v: null, amount: 0, hours: null, baseAmount: null }; const a = aiNum(x.amount), hh = aiNum(x.hours); return { v: a > 0 && hh > 0 ? clamp(r2(a / hh), 0.01, 500) : null, amount: a > 0 ? a : 0, hours: hh, baseAmount: aiNum(x.baseAmount) } };
  const prem = { night: perH('night'), sat: perH('sat'), sun: perH('sun'), hol: perH('holiday') };
  const ot = perH('overtime');
  const ab = o.absence && typeof o.absence === 'object' ? o.absence : {};
  const abx = k => { const x = ab[k]; if (!x || typeof x !== 'object') return { amount: 0, hours: null, days: null }; const a = aiNum(x.amount); return { amount: a > 0 ? a : 0, hours: aiNum(x.hours), days: aiNum(x.days) } };
  const vac = abx('vacation'), pgf = abx('paragraf'), sick = abx('sick');
  const vacH = !st && vac.hours > 0 && vac.days > 0 ? clamp(r2(vac.hours / vac.days), 1, 24) : null;
  const pgH = !st && pgf.hours > 0 && pgf.days > 0 ? clamp(r2(pgf.hours / pgf.days), 0.5, 24) : null;
  const avgIn = st ? null : clamp(aiNum(o.avgNah), 0.01, 500);
  let nemIn = st ? null : clamp(aiNum(o.avgNem), 0.01, 5000);
  if (nemIn && o.avgNemUnit === 'hour') nemIn = clamp(r2(nemIn * (vacH || dayH || 8)), 0.01, 5000);
  const fundIn = !st && payType === 'monthly' ? clamp(aiNum(o.fundHours), 1, 400) : null;
  const hr = payType === 'hourly' ? rate : (base && fundIn ? base / fundIn : (base && dayH ? base / ((dayH || 8) * 21) : null));
  const absH = (aiNum(o.paidAbsenceHours) > 0 ? aiNum(o.paidAbsenceHours) : 0) || ((vac.hours > 0 ? vac.hours : 0) + (pgf.hours > 0 ? pgf.hours : 0));
  let rules = null, otPct = null;
  if (!st) {
    let otMode = 'marked';
    if (payType === 'monthly' && fundIn && hours > 0 && ot.hours > 0 && Math.abs(hours + absH - fundIn - ot.hours) <= 0.26) otMode = 'fund';
    let otPremBase = 'rate';
    if (ot.v) {
      const pa = avgIn ? ot.v / avgIn * 100 : null, pr = hr ? ot.v / hr * 100 : null;
      const dist = x => x === null ? 9e9 : Math.abs(x - Math.round(x / 5) * 5);
      if (pa !== null && (pr === null || dist(pa) <= dist(pr))) { otPremBase = 'avg'; otPct = Math.round(pa) }
      else if (pr !== null) { otPct = Math.round(pr) }
    }
    let absencePay = avgIn ? 'avg' : 'rate';
    const tryAbs = x => { if (!(x.amount > 0 && x.hours > 0)) return null; const r = x.amount / x.hours; if (avgIn && Math.abs(r - avgIn) / avgIn < 0.03) return 'avg'; if (hr && Math.abs(r - hr) / hr < 0.03) return 'rate'; return null };
    absencePay = tryAbs(pgf) || tryAbs(vac) || absencePay;
    rules = { otMode, otPremBase, otBasePaid: !(ot.baseAmount === 0), absencePay };
  }
  const cb = aiNum(o.contribBase) > 0 ? aiNum(o.contribBase) : 0;
  const list = Array.isArray(o.contributions) ? o.contributions.map(c => ({ n: String((c && c.name) || 'Odvody').slice(0, 40), a: aiNum(c && c.amount) })).filter(c => c.a > 0) : [];
  const ctotRaw = aiNum(o.contribTotal), ctot = ctotRaw > 0 ? ctotRaw : list.reduce((s, c) => s + c.a, 0);
  // nezdaniteľná časť бывает и у бригадников (если подписано vyhlásenie): на листе «Úprava zákl. dane – Daňov. -497,23»
  const tax = aiNum(o.tax), taxFreeIn = aiNum(o.taxFree);
  const dedMissing = ctotRaw === 0 && !list.length && (tax === 0 || tax === null) && net > 0 && gross - net > 1;
  const noContrib = ctotRaw === 0 && !list.length && !dedMissing;
  // необлагаемую часть берём только с листа (или 0), не из прежних настроек: они могли быть от другого режима
  const PL = { ...(P0 || payDefaults(mode, 1)), taxFree: 0 };
  let Lr = learnFromSlip(gross, cb, ctot, tax || 0, taxFreeIn || 0, PL);
  // нейросеть не нашла nezdaniteľnú časť, и ставка вышла «некруглой» (например 9,34 %): пробуем стандартную часть месяца —
  // если с ней ставка становится 15/19/25 %, значит она на листе и была. Иначе ставка подгоняется под один месяц и врёт в остальных
  if (tax > 0 && !(taxFreeIn > 0) && Lr.taxRate !== undefined && ![15, 19, 25].includes(Lr.taxRate)) { const L2 = learnFromSlip(gross, cb, ctot, tax, NCZD, PL); if ([15, 19, 25].includes(L2.taxRate)) Lr = L2 }
  const eff = Lr.deduct !== undefined ? Lr.deduct : 0;
  const cbase = cb > 0 ? cb : Math.max(0, gross - eff);
  let contrib = null;
  if (noContrib) contrib = [];
  else if (list.length && cbase > 0) contrib = list.map(c => [c.n, r2(c.a / cbase * 100)]);
  else if (ctot > 0 && cbase > 0) contrib = [['Odvody', Lr.contribRate]];
  const taxRate = dedMissing ? null : tax === 0 ? 0 : (Lr.taxRate !== undefined ? Lr.taxRate : null);
  const childBonus = st ? null : (aiNum(o.childBonus) > 0 ? aiNum(o.childBonus) : null);
  // ставка сошлась без необлагаемой части — значит её нет (0); налога на листе нет — по нему не узнать, оставляем как было
  const taxFree = taxFreeIn > 0 ? taxFreeIn : Lr.taxFree !== undefined ? Lr.taxFree : tax > 0 && Lr.taxRate !== undefined ? 0 : null;
  const ym = /^\d{4}-\d{2}$/.test(String(o.month || '')) ? o.month : monthKey();
  const notes = [];
  let bonusItems = (Array.isArray(o.bonuses) ? o.bonuses : []).map(b => {
    const a = aiNum(b && b.amount); if (!(a > 0)) return null;
    const n = String((b && b.name) || '').slice(0, 40) || 'Bonus', q = aiNum(b && b.quantity), bs = b && b.basis;
    if (bs === 'per_hour' && q > 0) return { n, u: '€/h', v: r2(a / q), amount: a, rec: true, auto: true };
    if (bs === 'per_shift' && q > 0) return { n, u: '€/s', v: r2(a / q), amount: a, rec: true, auto: true };
    if (bs === 'percent' && baseWage > 0) return { n, u: '%', v: r2(a / baseWage * 100), amount: a, rec: true, auto: true };
    return { n, u: '€', v: a, amount: a, rec: b.recurring === true, auto: false };
  }).filter(Boolean);
  const bonusAllSum = r2(bonusItems.reduce((s, b) => s + b.amount, 0));
  if (st && bonusItems.some(b => !b.auto)) { notes.push(tr('aiStudentBonus')); bonusItems = bonusItems.filter(b => b.auto) }
  if (!st && bonusItems.some(b => !b.auto)) notes.push(tr('aiBonusNote', { m: ym }));
  const netAdd = r2((Array.isArray(o.netAdditions) ? o.netAdditions : []).map(x => aiNum(x && x.amount)).filter(a => a > 0).reduce((s, a) => s + a, 0));
  const dd = eff, cTot2 = (contrib || []).reduce((s, [, p]) => s + trunc2(Math.max(0, gross - dd) * p / 100), 0);
  const tfree = taxFree || 0, taxCalc = r2(Math.max(0, Math.round(Math.max(0, gross - cTot2 - tfree) * (taxRate ?? 0)) / 100 - (childBonus || 0)));
  const netCalc = r2(gross - cTot2 - taxCalc);
  const check = { net: net > 0 && !dedMissing ? { calc: netCalc, slip: net, diff: r2(netCalc - net) } : null, dedMissing: dedMissing ? r2(gross - net) : 0 };
  const prSum = ['night', 'sat', 'sun', 'hol'].reduce((s, k) => s + prem[k].amount, 0) + ot.amount + (ot.baseAmount > 0 ? ot.baseAmount : 0) + vac.amount + pgf.amount + sick.amount;
  if (baseWage > 0) check.sum = { calc: r2(baseWage + prSum + bonusAllSum), gross, diff: r2(baseWage + prSum + bonusAllSum - gross) };
  return { mode, payType, rate, base, dayH, prem: { night: prem.night.v, sat: prem.sat.v, sun: prem.sun.v, hol: prem.hol.v }, otPct, rules, fund: fundIn, vacH, pgH,
    deduct: Lr.deduct !== undefined ? Lr.deduct : null, contrib, taxRate, taxFree, childBonus,
    official: st && payType === 'hourly' && official > 0 ? official : null,
    avgNah: avgIn, avgNem: nemIn, bonusItems, netAdd: netAdd > 0 ? netAdd : null, payout: aiNum(o.payout),
    ym, notes, check, net, gross };
}
// разобрать текст ответа: {prop} или {err}
export function aiAnalyze(text) {
  const o = aiExtract(text);
  if (!o) return { err: 'aiErrParse' };
  const r = aiProposal(o);
  if (r.error) return { err: r.error };
  return { prop: r };
}
// применяем найденные настройки; всё, чего нет в ответе, остаётся как было
export function applyAi(p) {
  snap();
  const had = S.pay && S.pay.mode !== 'none' ? payFix(S.pay) : null;
  const P = had && had.mode === p.mode && !p.fresh ? had : payDefaults(p.mode, p.payType === 'monthly' ? (p.base || 1) : (p.rate || 1), p.payType);
  P.payType = p.payType;
  if (p.payType === 'hourly' && p.rate) P.rate = p.rate;
  if (p.payType === 'monthly' && p.base) P.base = p.base;
  if (p.dayH) P.dayH = p.dayH;
  for (const k of ['night', 'sat', 'sun', 'hol']) if (p.prem[k]) P.prem[k] = { v: p.prem[k], unit: '€' };
  if (p.otPct !== null) P.otPct = p.otPct;
  if (p.deduct !== null) P.deduct = p.deduct;
  if (p.contrib) P.contrib = p.contrib;
  if (p.taxRate !== null) P.taxRate = p.taxRate;
  if (p.taxFree !== null) P.taxFree = p.taxFree;
  if (p.childBonus !== null) P.childBonus = p.childBonus;
  if (p.avgNah) P.avgNah = p.avgNah;
  if (p.avgNem) P.avgNem = p.avgNem;
  if (p.vacH) P.vacH = p.vacH;
  if (p.pgH) P.pgH = p.pgH;
  payFix(P);
  // смена работы: правила и надбавки с чистого листа, а записи по прошлым месяцам остаются
  if (p.fresh && had) for (const k of ['fund', 'avgBy', 'official', 'extra', 'netAdd']) if (had[k]) P[k] = { ...had[k], ...P[k] };
  if (p.rules) P.rules = { ...P.rules, ...p.rules };
  if (p.fund) P.fund[p.ym] = p.fund;
  if (p.avgNah || p.avgNem) P.avgBy[p.ym] = { ...(P.avgBy[p.ym] || {}), ...(p.avgNah ? { nah: p.avgNah } : {}), ...(p.avgNem ? { nem: p.avgNem } : {}) };
  if (p.official) P.official[p.ym] = p.official;
  let once = 0;
  (p.bonusItems || []).forEach(b => {
    if (b.rec || b.auto) { const ex = P.bonus.find(x => (x.n || '') === b.n); if (ex) { ex.v = b.v; ex.u = b.u } else P.bonus.push({ n: b.n, v: b.v, u: b.u, lose: /omo/i.test(b.n || '') }) }
    else once += b.amount;
  });
  if (once > 0) P.extra[p.ym] = r2(once);
  if (p.netAdd) P.netAdd[p.ym] = p.netAdd;
  P.calib = 1;
  S.pay = P; setRole(P.mode);
  done(tr('aiApplied'));
}
// изменить настройку по пути вида prem.sat.v или contrib.0.1
export function paySetPath(pf, val) {
  snap();
  const parts = pf.split('.'); let o = S.pay;
  for (let i = 0; i < parts.length - 1; i++) o = o[parts[i]] ?? (o[parts[i]] = {});
  const last = parts[parts.length - 1];
  if (['official', 'fund', 'extra', 'avgBy', 'netAdd'].includes(parts[0]) && !val) delete o[last]; else o[last] = val;
  done(tr('paySaved'));
}
export function payGetPath(pf) { let o = S.pay; for (const p of pf.split('.')) { if (o == null) return undefined; o = o[p] } return o }
