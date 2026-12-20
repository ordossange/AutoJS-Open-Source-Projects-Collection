// Режим бригадника: шаблоны времени, «не могу», цель на месяц, подтверждение смены по факту.
import { S, type, fmt, parse, pad, span, toMin, netOf, dayHours, isWork, r2, snap, save, done, cleanup, toast } from './store';
import { tr, LOC, LANG } from './i18n';
import { holidaysFor, holidayOf } from './holidays';
import { shiftSpan } from './shifts';
import { payOn, payFix, payCalc } from './pay';

import { R, setRole } from './role';
export { R, setRole };
// режим зарплаты главнее: если он выбран, роль берётся из него; иначе из выбора на первом экране
export const isBrig = () => S.pay && S.pay.mode && S.pay.mode !== 'none' ? S.pay.mode === 'student' : R.role === 'student';
// категории, которых у бригадника нет: nadčas, отпуск, Paragraf, больничный
export const brigHides = t => isBrig() && (!!t.overlay || ['v', 'pg', 's'].includes(t.key));
export const MAX_SHIFT = 12;   // легальный максимум смены: дольше можно поставить, но с предупреждением
export const isLong = (a, b) => isBrig() && !!a && !!b && span(a, b) > MAX_SHIFT;
export const warnLong = (a, b) => { if (isLong(a, b)) setTimeout(() => toast(tr('maxShift'), false, 6500), 400) };

/* 1. шаблоны времени */
export const DEF_TPL = [['06:00', '16:00'], ['08:00', '14:00'], ['14:00', '22:00']];
export const tplList = () => Array.isArray(S.tpl) ? S.tpl : DEF_TPL.map(([s, e]) => ({ s, e }));
export const tFmt = t => { const [a, b] = t.split(':'); return b === '00' ? String(+a) : `${+a}:${b}` };
export const tplLabel = t => `${tFmt(t.s)}–${tFmt(t.e)}`;
export const tplIsNight = t => toMin(t.e) <= toMin(t.s) || toMin(t.s) >= 18 * 60;
export const tplType = t => S.types.find(x => x.key === (tplIsNight(t) ? 'n' : 'd')) || S.types.find(x => isWork(x));
export const tplNet = t => { const ty = tplType(t); return ty ? netOf(span(t.s, t.e), ty) : 0 };
export function tplAddTimes(s, e) {
  if (!s || !e || s === e) return false;
  if (!Array.isArray(S.tpl)) S.tpl = DEF_TPL.map(([a, b]) => ({ s: a, e: b }));
  if (S.tpl.some(t => t.s === s && t.e === e)) return false;
  S.tpl.push({ s, e }); S.tpl.sort((a, b) => toMin(a.s) - toMin(b.s) || toMin(a.e) - toMin(b.e)); S.tpl = S.tpl.slice(0, 12); save(); return true;
}
export function tplDelete(i) { snap(); if (!Array.isArray(S.tpl)) S.tpl = DEF_TPL.map(([s, e]) => ({ s, e })); S.tpl.splice(i, 1); save() }
export function tplApply(k, i) {
  const t = tplList()[i], ty = t && tplType(t); if (!ty) return false;
  snap(); const x = S.days[k] || {};
  x.t = ty.id; delete x.auto; delete x.busy; delete x.ok;
  if (t.s === ty.start && t.e === ty.end) { delete x.s; delete x.e } else { x.s = t.s; x.e = t.e }
  if (k < fmt(new Date())) x.ok = 1;
  S.days[k] = x; done(tr('shiftChanged'));
  warnLong(t.s, t.e);
  return true;
}
// «не могу»: смена на этот день снимается, день штрихуется. true — день стал «занят»
export function toggleBusy(k) {
  snap(); const x = S.days[k] || {};
  if (x.busy) { delete x.busy; S.days[k] = x; cleanup(k); save(); return false }
  const had = !!x.t;
  x.busy = 1; delete x.t; delete x.auto; delete x.s; delete x.e; delete x.ok;
  S.days[k] = x; save();
  if (had) toast(tr('busyCleared'));
  return true;
}

/* 3. занятость по дням недели (учёба, другая работа) */
export const wdNames = () => [1, 2, 3, 4, 5].map(d => [d, new Date(2024, 0, 7 + d).toLocaleDateString(LOC[LANG], { weekday: 'short' })]);
export const isBusyDay = (k, e) => !!(e && e.busy) || (S.busyWd || []).includes(parse(k).getDay());
export function toggleBusyWd(w) { snap(); const a = S.busyWd || []; S.busyWd = a.includes(w) ? a.filter(x => x !== w) : a.concat(w); save() }

/* 2. цель на месяц */
export function netPerHour() {
  if (!payOn()) return 0;
  const P = payFix(S.pay), hr = P.payType === 'monthly' ? (+P.base || 0) / ((+P.dayH || 8) * 21) : +P.rate || 0;
  const c = P.contrib.reduce((a, x) => a + (+x[1] || 0), 0) / 100;
  return hr * (1 - c) * (1 - (+P.taxRate || 0) / 100);
}
const spreadPick = (arr, cnt) => Array.from({ length: cnt }, (_, j) => arr[Math.floor((j + .5) * arr.length / cnt)]);
// чистая зарплата месяца, если добавить смены по шаблону t в cnt свободных дней (расчёт по всем настройкам зарплаты)
function simNet(ym, empty, t, cnt) {
  const ty = tplType(t), ks = spreadPick(empty, cnt), saved = ks.map(k => S.days[k]);
  ks.forEach(k => { const x = { t: ty.id }; if (!(t.s === ty.start && t.e === ty.end)) { x.s = t.s; x.e = t.e } S.days[k] = x });
  try { return payCalc(ym, S.pay).net }
  finally { ks.forEach((k, i) => { if (saved[i] === undefined) delete S.days[k]; else S.days[k] = saved[i] }) }
}
export function goalState(ym) {
  const g = S.goal; if (!g || !(g.v > 0)) return null;
  const today = fmt(new Date()), [y, m] = ym.split('-').map(Number), n = new Date(y, m, 0).getDate(), empty = [];
  let wk = 0, pl = 0;
  for (let d = 1; d <= n; d++) {
    const k = `${ym}-${pad(d)}`, e = S.days[k], t = e && e.t && type(e.t);
    let h = 0; if (t && !t.overlay) h += dayHours(e, t);
    if (e) for (const v of Object.values(e.ov || {})) h += +v || 0;
    if (k <= today) wk += h; else pl += h;
    const wd = new Date(y, m - 1, d).getDay();
    // только будни (пн–пт), не праздники, не «занят»
    if (k > today && wd >= 1 && wd <= 5 && !(e && e.t) && !isBusyDay(k, e) && !holidaysFor('SK', y)[k] && !holidayOf(k)) empty.push(k);
  }
  const u = g.u === 'e' ? 'e' : 'h', target = +g.v;
  const okTpl = tplList().map((t, i) => ({ t, i, len: tplNet(t) })).filter(x => x.len > 0 && span(x.t.s, x.t.e) <= MAX_SHIFT);
  let a, b, left, needH; const vars = [];
  if (u === 'h') {
    a = wk; b = pl; left = Math.max(0, target - wk - pl); needH = left;
    const seen = new Set();
    okTpl.forEach(({ i, len }) => {
      if (seen.has(len) || !(needH > 0)) return;
      seen.add(len); const cnt = Math.ceil(needH / len - 1e-9); vars.push({ i, len, cnt, fit: cnt <= empty.length });
    });
  } else {
    if (!payOn()) return { u, target, nopay: true };
    // деньги считаются по ВСЕМ настройкам зарплаты: смены примеряются на свободные дни
    const C = payCalc(ym, S.pay), Cn = payCalc(ym, S.pay, today);
    a = Cn.net; b = Math.max(0, C.net - Cn.net); left = Math.max(0, target - C.net);
    needH = 0;
    if (left > 0 && empty.length && okTpl.length) {
      const f0 = okTpl[0], c0 = Math.min(3, empty.length), mg = (simNet(ym, empty, f0.t, c0) - C.net) / (c0 * f0.len);
      needH = mg > 0 ? left / mg : left / Math.max(netPerHour(), .01);
      const seen = new Set();
      okTpl.forEach(({ t, i, len }) => {
        if (seen.has(len)) return; seen.add(len);
        if (simNet(ym, empty, t, empty.length) < target - .005) { vars.push({ i, len, cnt: empty.length, fit: false }); return }
        let lo = 1, hi = empty.length;
        while (lo < hi) { const mid = (lo + hi) >> 1; if (simNet(ym, empty, t, mid) >= target - .005) hi = mid; else lo = mid + 1 }
        vars.push({ i, len, cnt: lo, fit: true });
      });
    } else if (left > 0) { needH = left / Math.max(netPerHour(), .01) }
  }
  return { u, target, wk: r2(a), pl: r2(b), left: r2(left), needH: r2(needH), free: empty.length, empty, vars };
}
export const goalUnit = u => u === 'e' ? '€' : tr('h');
// предложенные (пунктирные) смены месяца — их ставит «разложить по дням»
export const goalAutoKeys = ym => Object.keys(S.days).filter(k => k.startsWith(ym) && S.days[k].auto && S.days[k].t);
// сброс цели: сумма или часы обнуляются, предложенные смены месяца убираются (можно отменить)
export function goalReset(ym) {
  snap();
  S.goal = Object.assign({ u: 'h' }, S.goal, { v: 0 });
  for (const k of goalAutoKeys(ym)) { const x = S.days[k]; delete x.t; delete x.auto; delete x.s; delete x.e; cleanup(k) }
  done(tr('goalResetDone'));
}
export function setGoal(patch) { snap(); S.goal = Object.assign({ u: 'h', v: 0 }, S.goal, patch); save() }
export function applyPlan(ym, i) {
  const s = goalState(ym), v = s && s.vars && s.vars.find(x => x.i === i), t = tplList()[i], ty = t && tplType(t);
  if (!v || !ty) return;
  const cnt = Math.min(v.cnt, s.empty.length); if (!cnt) return;
  snap();
  const picks = spreadPick(s.empty, cnt);
  for (let j = 0; j < cnt; j++) {
    const k = picks[j], x = S.days[k] || {};
    x.t = ty.id; x.auto = 1; delete x.busy;
    if (!(t.s === ty.start && t.e === ty.end)) { x.s = t.s; x.e = t.e }
    S.days[k] = x;
  }
  done(tr('goalPlaced', { n: cnt }));
}

/* 4. «Всё по плану?» после конца смены */
export function pendingConfirm(now = new Date()) {
  let best = null;
  for (let i = 0; i > -4; i--) {
    const k = fmt(new Date(now.getFullYear(), now.getMonth(), now.getDate() + i)), e = S.days[k], t = e && e.t && type(e.t);
    if (!e || e.ok || !isWork(t)) continue;
    const sp = shiftSpan(k, e, t); if (!sp || sp[1] > now) continue;
    if (!best || sp[1] > best.b) best = { k, e, t, a: sp[0], b: sp[1] };
  }
  return best;
}
export function cfmConfirm(k) {
  if (!k) return;
  snap(); const x = S.days[k];
  if (x) { x.ok = 1; delete x.auto }
  save(); toast(tr('cfmDone'));
}
