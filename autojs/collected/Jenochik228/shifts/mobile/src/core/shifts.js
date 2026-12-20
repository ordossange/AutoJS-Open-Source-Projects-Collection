// Расчёты по сменам: отрезки времени, ближайшая смена, итоги месяца, анализ цикла и автоплан, напоминания и файл .ics.
import { S, type, nm, sh, fmt, parse, pad, dayNum, times, dayHours, isWork, isOff, r2, nf, toMin, snap, done, hhmm } from './store';
import { tr } from './i18n';

/* ---------- отрезки смены ---------- */
export function shiftSpan(k, e, t) {
  const x = times(e, t); if (!x) return null;
  const d = parse(k), [sh_, sm] = x[0].split(':').map(Number), [eh, em] = x[1].split(':').map(Number);
  const a = new Date(d.getFullYear(), d.getMonth(), d.getDate(), sh_, sm), b = new Date(d.getFullYear(), d.getMonth(), d.getDate(), eh, em);
  if (b <= a) b.setDate(b.getDate() + 1);
  return [a, b];
}
// nadčas — это тоже смена: у него есть начало (своё или сразу после основной смены) и длительность в часах
export function otDefaultStart(k, e, id) {
  const p = (e.ovp && e.ovp[id]) || (e.t === 'n' ? 'n' : 'd'), t = e.t && type(e.t), sp = isWork(t) ? shiftSpan(k, e, t) : null, mainNight = !!t && t.key === 'n';
  if (sp && ((p === 'n') === mainNight)) return sp[1];            // сразу после основной смены того же вида (день/ночь)
  const d = parse(k); return new Date(d.getFullYear(), d.getMonth(), d.getDate(), p === 'n' ? 22 : 6, 0);
}
export function otSpan(k, e, id) {
  const hrs = +(e.ov && e.ov[id]) || 0; if (!(hrs > 0)) return null;
  const s = e.ovs && e.ovs[id]; let a;
  if (s && /^\d{2}:\d{2}$/.test(s)) { const d = parse(k); a = new Date(d.getFullYear(), d.getMonth(), d.getDate(), +s.slice(0, 2), +s.slice(3)) }
  else a = otDefaultStart(k, e, id);
  return [a, new Date(a.getTime() + hrs * 3600000)];
}
// ближайшая смена (в том числе nadčas) со временем, которая ещё не закончилась (ищем со вчера: ночная смена переходит через полночь)
export function nextShift(now = new Date()) {
  const d = new Date(now.getFullYear(), now.getMonth(), now.getDate() - 1);
  for (let i = 0; i < 60; i++, d.setDate(d.getDate() + 1)) {
    const k = fmt(d), e = S.days[k]; if (!e) continue;
    const t = e.t && type(e.t), spans = [];
    if (isWork(t)) { const sp = shiftSpan(k, e, t); if (sp) spans.push({ k, e, t, a: sp[0], b: sp[1] }) }
    for (const id of Object.keys(e.ov || {})) { const ot = type(id), sp = ot && otSpan(k, e, id); if (sp) spans.push({ k, e, t: ot, a: sp[0], b: sp[1], ot: true }) }
    const live = spans.filter(s => s.b > now).sort((x, y) => x.b - y.b)[0];
    if (live) return live;
  }
  return null;
}
export function durTxt(ms) {
  const m = Math.max(1, Math.round(ms / 60000)), d = Math.floor(m / 1440), h = Math.floor(m % 1440 / 60), mm = m % 60;
  if (d) return `${d} ${tr('daysShort')}${h ? ` ${h} ${tr('h')}` : ''}`;
  return h ? `${h} ${tr('h')}${mm ? ` ${mm} ${tr('nbMin')}` : ''}` : `${mm} ${tr('nbMin')}`;
}
/* отрезки смен дня на шкале 0–24 ч: основная смена (включая ночную с прошлого дня) и nadčas */
export function daySegs(k) {
  const d = parse(k), mid = d.getTime(), out = [];
  const add = (a, b, c, ot, n) => { const s = Math.max(a.getTime(), mid), e2 = Math.min(b.getTime(), mid + 864e5); if (e2 > s) out.push({ a: (s - mid) / 36e5, b: (e2 - mid) / 36e5, c, ot, n }) };
  for (const off of [-1, 0]) {
    const kk = fmt(new Date(d.getFullYear(), d.getMonth(), d.getDate() + off)), e = S.days[kk]; if (!e) continue;
    const t = e.t && type(e.t);
    if (t && isWork(t)) { const sp = shiftSpan(kk, e, t); if (sp) add(sp[0], sp[1], t.color, false, nm(t)) }
    for (const o of S.types) if (o.overlay) { const sp = otSpan(kk, e, o.id); if (sp) add(sp[0], sp[1], o.color, true, nm(o)) }
  }
  return out;
}
export const hh2 = h => `${pad(Math.floor(h) % 24)}:${pad(Math.round((h % 1) * 60) % 60)}`;

/* ---------- итоги ---------- */
// ot — часы nadčas: идут отдельной колонкой, в часы и смены не входят
export function monthTotals(m) {
  const ym = `${m.getFullYear()}-${pad(m.getMonth() + 1)}`; let h = 0, s = 0, o = 0, ot = 0;
  for (const [k, e] of Object.entries(S.days)) {
    if (!k.startsWith(ym)) continue;
    const t = e.t && type(e.t);
    let off = false, dayOt = 0;
    if (t && !t.overlay) { const x = dayHours(e, t); h += x; if (x > 0) s++; if (isOff(t)) off = true }
    for (const v of Object.values(e.ov || {})) dayOt += +v || 0;
    ot += dayOt;
    if (off && !dayOt) o++;   // день с nadčas — не смена, но и не выходной
  }
  return { h, s, o, ot };
}
// сводка месяца в меню: часы, nadčas по дням/ночам, число дней каждой категории
export function monthStatsData(ym) {
  let hours = 0; const over = {}, cnt = {}, per = {};
  for (const [k, e] of Object.entries(S.days)) {
    if (!k.startsWith(ym)) continue;
    const t = e.t && type(e.t);
    if (t) { hours += dayHours(e, t); cnt[t.id] = (cnt[t.id] || 0) + 1 }
    for (const [id, hh] of Object.entries(e.ov || {})) {
      over[id] = (over[id] || 0) + (+hh || 0);
      const p = e.ovp && e.ovp[id];
      if (p) { per[id] = per[id] || {}; per[id][p] = (per[id][p] || 0) + (+hh || 0) }
    }
  }
  const ovTotal = Object.values(over).reduce((a, b) => a + b, 0);
  return { total: r2(hours + ovTotal), over, cnt, per };
}
// сколько дней категории отмечено за год и какой лимит задан
export function balStat(t, y) {
  let days = 0, hrs = 0;
  for (const [k, e] of Object.entries(S.days)) { if (!k.startsWith(y + '-') || e.t !== t.id) continue; days++; hrs += dayHours(e, t) }
  return { days, hrs, q: +t.quota || 0 };
}

/* ---------- анализ цикла ---------- */
// Ищет повторяющийся цикл (2–14 дней) в последних 90 днях, отмеченных вручную.
// Пустой день между отмеченными считается выходным (OFF). Отпуск, больничный и прочие «не влияющие» категории не учитываются.
export const OFF = '_';
export function detect() {
  const marked = Object.entries(S.days).filter(([, e]) => !e.auto && e.t && type(e.t))
    .map(([k, e]) => [dayNum(parse(k)), e.t]).sort((a, b) => a[0] - b[0]);
  const real = marked.filter(([, id]) => !type(id).ignore);
  if (real.length < 6) return null;
  const last = real[real.length - 1][0], from = Math.max(real[0][0], last - 89);
  const skip = new Set(marked.filter(([, id]) => type(id).ignore).map(([d]) => d));
  const byDay = new Map(real), m = new Map();
  for (let d = from; d <= last; d++) if (!skip.has(d)) m.set(d, byDay.get(d) || OFF);
  for (let p = 2; p <= 14; p++) {
    // пары «выходной — выходной» не в счёт, иначе пустой месяц выглядел бы идеальным циклом
    let ok = 0, tot = 0;
    for (const [d, a] of m) { const b = m.get(d + p); if (b === undefined || (a === OFF && b === OFF)) continue; tot++; if (a === b) ok++ }
    if (tot >= p && ok / tot >= 0.85) {
      const votes = Array.from({ length: p }, () => ({}));
      for (const [d, t] of m) { const r = ((d % p) + p) % p; votes[r][t] = (votes[r][t] || 0) + 1 }
      const pat = votes.map(v => Object.entries(v).sort((a, b) => b[1] - a[1])[0]?.[0]);
      if (pat.some(x => !x) || pat.every(x => x === OFF)) continue;
      return { p, pat, last, conf: ok / tot, n: real.length };
    }
  }
  return null;
}
export function analysisText() {
  const r = detect();
  return r ? tr('found', { p: r.p, pat: r.pat.map(id => id === OFF ? '·' : sh(type(id))).join(' '), c: Math.round(r.conf * 100), n: r.n }) : tr('notEnough');
}
// продлить найденный цикл на months месяцев вперёд; false — цикл не найден
export function generate(months) {
  const r = detect(); if (!r) return false;
  snap();
  const end = new Date(); end.setDate(1); end.setMonth(end.getMonth() + +months + 1); end.setDate(0);
  const endN = dayNum(end);
  for (let d = r.last + 1; d <= endN; d++) {
    const dt = new Date(d * 864e5); const k = fmt(new Date(dt.getUTCFullYear(), dt.getUTCMonth(), dt.getUTCDate()));
    const x = S.days[k] || {}; if (x.t) continue;
    const id = r.pat[((d % r.p) + r.p) % r.p]; if (id === OFF) continue;   // выходной из цикла — день остаётся пустым
    x.t = id; x.auto = true; S.days[k] = x;
  }
  done(tr('built'));
  return true;
}

/* ---------- напоминания ---------- */
const RK = 'shiftcal.rem';
export const RL = 'shiftcal.remlast';
export const getRem = () => { try { return { on: true, time: '18:00', ...JSON.parse(localStorage.getItem(RK) || '{}') } } catch { return { on: true, time: '18:00' } } };
export const setRem = p => { try { localStorage.setItem(RK, JSON.stringify({ ...getRem(), ...p })) } catch {} };
// что напомнить про день k: смена (если включено) и nadčas с галочкой «Напомнить»
export function reminderItems(k) {
  const e = S.days[k]; if (!e) return [];
  const out = [], t = e.t && type(e.t);
  if (getRem().on && isWork(t)) { const tm = times(e, t); out.push(`${nm(t)}${tm ? ' ' + tm[0] + '–' + tm[1] : ''}`) }
  for (const [id, v] of Object.entries(e.ov || {})) if (e.ovr && e.ovr[id] && type(id)) out.push(`${nm(type(id))} +${nf(v)} ${tr('h')}`);
  return out;
}
// .ics: смены и nadčas с сигналом «накануне в заданное время»
const pad2 = n => String(n).padStart(2, '0');
const icsMin = m => pad2(Math.floor(m / 60)) + pad2(m % 60) + '00';
const icsDay = (k, add = 0) => { const d = parse(k); d.setDate(d.getDate() + add); return fmt(d).replace(/-/g, '') };
const icsEsc = s => String(s).replace(/[\\;,]/g, c => '\\' + c).replace(/\n/g, '\\n');
export function buildIcs() {
  const R = getRem(), rm = toMin(R.time), today = fmt(new Date());
  const stamp = new Date().toISOString().replace(/[-:]/g, '').replace(/\.\d+Z$/, 'Z');
  const out = [];
  const add = (uid, sum, desc, k, sMin, eMin, alarmText) => {
    const before = 1440 + sMin - rm;
    const L = ['BEGIN:VEVENT', `UID:${uid}@shiftcal`, `DTSTAMP:${stamp}`, `SUMMARY:${icsEsc(sum)}`];
    if (desc) L.push(`DESCRIPTION:${icsEsc(desc)}`);
    if (sMin === null) { L.push(`DTSTART;VALUE=DATE:${icsDay(k)}`, `DTEND;VALUE=DATE:${icsDay(k, 1)}`) }
    else {
      const over = eMin >= 1440;
      L.push(`DTSTART:${icsDay(k)}T${icsMin(sMin)}`, `DTEND:${icsDay(k, over || eMin <= sMin ? 1 : 0)}T${icsMin(over ? eMin - 1440 : eMin)}`);
    }
    L.push('BEGIN:VALARM', 'ACTION:DISPLAY', `DESCRIPTION:${icsEsc(alarmText)}`, `TRIGGER:-PT${sMin === null ? 1440 - rm : before}M`, 'END:VALARM', 'END:VEVENT');
    out.push(...L);
  };
  for (const k of Object.keys(S.days).sort()) {
    if (k < today) continue;
    const e = S.days[k], t = e.t && type(e.t), tm = t && !t.overlay ? times(e, t) : null;
    if (R.on && isWork(t)) {
      const hrs = dayHours(e, t);
      add(`${k}-${t.id}`, nm(t), hrs ? `${nf(hrs)} ${tr('h')}` : '', k, tm ? toMin(tm[0]) : null, tm ? toMin(tm[1]) + (toMin(tm[1]) <= toMin(tm[0]) ? 1440 : 0) : 0, tr('remTomorrow', { list: nm(t) + (tm ? ' ' + tm[0] + '–' + tm[1] : '') }));
    }
    for (const [id, v] of Object.entries(e.ov || {})) {
      const ty = type(id); if (!ty || !(e.ovr && e.ovr[id])) continue;
      const h = +v || 0, p = e.ovp && e.ovp[id], night = p ? p === 'n' : !!tm && toMin(tm[1]) <= toMin(tm[0]);
      let s = night ? (tm ? toMin(tm[0]) : 1140) - h * 60 : (tm ? toMin(tm[1]) : 1140);
      s = Math.max(0, Math.min(1439, s));
      add(`${k}-ot-${id}`, `${nm(ty)} +${nf(h)} ${tr('h')}`, '', k, s, Math.min(1440, s + h * 60), tr('remTomorrow', { list: `${nm(ty)} +${nf(h)} ${tr('h')}` }));
    }
  }
  if (!out.length) return null;
  return ['BEGIN:VCALENDAR', 'VERSION:2.0', 'PRODID:-//ShiftCal//RU', 'CALSCALE:GREGORIAN', `X-WR-CALNAME:${icsEsc(tr('title'))}`, ...out, 'END:VCALENDAR'].join('\r\n');
}
export { hhmm };
