// Данные приложения и их хранение. Формат тот же, что у сайта (ключ shiftcal.v1), поэтому облако и экспорт общие.
// S меняется на месте; после изменения — save() (сохранить и перерисовать) или bump() (только перерисовать).
import { I18N, L, tr } from './i18n';

export const APP_VERSION = '5.1.0';
export const KEY = 'shiftcal.v1';
export const DEF = {
  types: [
    { id: 'd', key: 'd', color: '#e08a00', hours: 12, start: '07:00', end: '19:00', ignore: false },
    { id: 'n', key: 'n', color: '#4f46e5', hours: 12, start: '19:00', end: '07:00', ignore: false },
    { id: 'o', key: 'o', color: '#10b981', hours: 0, ignore: false },
    { id: 'v', key: 'v', color: '#ec4899', hours: 0, ignore: true },
    { id: 's', key: 's', color: '#ef4444', hours: 0, ignore: true },
    { id: 'ot', key: 'ot', color: '#f97316', hours: 4, ignore: true, overlay: true },
    { id: 'pg', key: 'pg', color: '#0ea5a4', hours: 0, ignore: true }],
  seed: ['pg'], days: {},
};
export const SWATCH = ['#e08a00', '#4f46e5', '#10b981', '#ec4899', '#ef4444', '#f97316', '#06b6d4', '#8b5cf6', '#64748b'];
const clone = o => JSON.parse(JSON.stringify(o));

export let S;
try { S = JSON.parse(localStorage.getItem(KEY)) || clone(DEF) } catch { S = clone(DEF) }
// Данные приходят и снаружи: из файла импорта, из облака, из старых версий. Оставляем только то, что имеет ожидаемый вид:
// цвета — только #rrggbb, время — только ЧЧ:ММ, идентификаторы — только буквы и цифры, числа — в разумных пределах, строки — ограниченной длины
// и без угловых скобок. Так специально подготовленный файл не сможет ни сломать приложение, ни вставить на страницу свой код.
function sanitize() {
  const hex = c => typeof c === 'string' && /^#[0-9a-f]{6}$/i.test(c), hm = x => typeof x === 'string' && /^([01]\d|2[0-3]):[0-5]\d$/.test(x);
  const obj = o => !!o && typeof o === 'object' && !Array.isArray(o);
  const str = (v, n) => typeof v === 'string' ? v.replace(/[<>]/g, '').slice(0, n) : '';
  const num = (v, lo, hi) => { v = +v; return Number.isFinite(v) ? Math.min(hi, Math.max(lo, v)) : 0 };
  const ymMap = (o, f) => { if (!obj(o)) return {}; for (const k of Object.keys(o)) { if (!/^\d{4}-\d{2}$/.test(k)) delete o[k]; else o[k] = f(o[k]) } return o };
  if (!obj(S)) S = clone(DEF);
  if (!Array.isArray(S.types)) S.types = clone(DEF.types);
  const ids = new Set();
  S.types = S.types.filter(t => obj(t) && typeof t.id === 'string' && /^[A-Za-z0-9_-]{1,32}$/.test(t.id) && !ids.has(t.id) && !!ids.add(t.id)).slice(0, 60);
  for (const t of S.types) {
    if (!hex(t.color)) t.color = '#888888';
    for (const [f, n] of [['name', 30], ['short', 3]]) if (f in t) { const v = str(t[f], n); if (v) t[f] = v; else delete t[f] }
    if ('key' in t && !(typeof t.key === 'string' && /^[a-z]{1,4}$/.test(t.key))) delete t.key;
    t.hours = num(t.hours, 0, 24);
    if (!hm(t.start) || !hm(t.end)) { delete t.start; delete t.end }
    if ('lunch' in t) t.lunch = num(t.lunch, 0, 600);
    if ('quota' in t) { const q = Math.floor(num(t.quota, 0, 366)); if (q) t.quota = q; else delete t.quota }
    t.ignore = !!t.ignore; if (t.overlay) t.overlay = true; else delete t.overlay;
  }
  if (!obj(S.days)) S.days = {};
  for (const k of Object.keys(S.days)) {
    const e = S.days[k];
    if (!/^\d{4}-\d{2}-\d{2}$/.test(k) || !obj(e)) { delete S.days[k]; continue }
    if ('t' in e && !ids.has(e.t)) delete e.t;
    if (!hm(e.s) || !hm(e.e)) { delete e.s; delete e.e }
    if ('note' in e) { const v = typeof e.note === 'string' ? e.note.slice(0, 2000) : ''; if (v) e.note = v; else delete e.note }
    if ('emo' in e) { const v = str(e.emo, 16); if (v) e.emo = v; else delete e.emo }
    for (const f of ['ov', 'ovp', 'ovs', 'ovr']) {
      if (!(f in e)) continue; const o = e[f];
      if (!obj(o)) { delete e[f]; continue }
      for (const id of Object.keys(o)) {
        if (!ids.has(id)) { delete o[id]; continue }
        if (f === 'ov') o[id] = num(o[id], 0, 24); else if (f === 'ovp') { if (o[id] !== 'd' && o[id] !== 'n') delete o[id] } else if (f === 'ovs') { if (!hm(o[id])) delete o[id] } else o[id] = 1;
      }
      if (!Object.keys(o).length) delete e[f];
    }
  }
  if ('seed' in S) S.seed = Array.isArray(S.seed) ? S.seed.filter(x => typeof x === 'string' && /^[a-z]{1,4}$/.test(x)).slice(0, 20) : [];
  if ('tpl' in S) { if (Array.isArray(S.tpl)) S.tpl = S.tpl.filter(t => obj(t) && hm(t.s) && hm(t.e)).map(t => ({ s: t.s, e: t.e })).slice(0, 12); else delete S.tpl }
  if ('busyWd' in S) S.busyWd = Array.isArray(S.busyWd) ? [...new Set(S.busyWd.filter(x => Number.isInteger(x) && x >= 0 && x <= 6))] : [];
  if ('goal' in S) { if (obj(S.goal)) S.goal = { u: S.goal.u === 'e' ? 'e' : 'h', v: num(S.goal.v, 0, 1e6) }; else delete S.goal }
  if ('profile' in S) {
    if (!obj(S.profile)) delete S.profile;
    else { if ('name' in S.profile) S.profile.name = str(S.profile.name, 30); if ('av' in S.profile && !obj(S.profile.av)) delete S.profile.av }
  }
  if ('fan' in S) {
    if (!obj(S.fan)) delete S.fan;
    else {
      S.fan.hide = Array.isArray(S.fan.hide) ? S.fan.hide.filter(x => typeof x === 'string' && /^[a-z]{1,12}$/.test(x)).slice(0, 20) : [];
      S.fan.items = Array.isArray(S.fan.items) ? S.fan.items.filter(c => obj(c) && typeof c.id === 'string' && /^[a-z0-9]{1,16}$/.test(c.id)).slice(0, 6)
        .map(c => ({ id: c.id, kind: c.kind === 'count' ? 'count' : 'note', title: str(c.title, 24), text: str(c.text, 80), date: /^\d{4}-\d{2}-\d{2}$/.test(c.date || '') ? c.date : '', icon: typeof c.icon === 'string' && /^[a-zA-Z]{1,12}$/.test(c.icon) ? c.icon : 'star', color: hex(c.color) ? c.color : '#4f6bff' })) : [];
    }
  }
  if ('pay' in S) {
    const P = S.pay;
    if (!obj(P) || !['student', 'regular', 'none'].includes(P.mode)) delete S.pay;
    else if (P.mode !== 'none') {
      P.payType = P.payType === 'monthly' ? 'monthly' : 'hourly';
      // неполные настройки (старый или чужой файл) дополняются значениями по умолчанию — иначе расчёт дал бы «не число»
      const PD0 = { rate: 0, base: 0, dayH: 8, otPct: 0, vacH: 8, pgH: 4, avgNem: 0, avgNah: 0, nem1: 25, nem2: 55, deduct: 0, taxRate: 19, taxFree: 0, childBonus: 0 };
      for (const f in PD0) P[f] = f in P ? num(P[f], 0, 1e6) : PD0[f];
      if (!(P.dayH > 0)) P.dayH = 8;
      P.calib = 'calib' in P ? num(P.calib, .5, 1.5) || 1 : 1;
      P.prem = obj(P.prem) ? P.prem : {};
      for (const k of ['night', 'sat', 'sun', 'hol']) { const x = P.prem[k]; P.prem[k] = obj(x) ? { v: num(x.v, 0, 1e4), unit: x.unit === '%' ? '%' : '€' } : { v: num(x, 0, 1e4), unit: '€' } }
      P.contrib = Array.isArray(P.contrib) ? P.contrib.filter(c => Array.isArray(c)).slice(0, 12).map(c => [str(c[0], 40).replace(/["'`&]/g, '') || 'Odvody', num(c[1], 0, 100)]) : [];
      P.bonus = Array.isArray(P.bonus) ? P.bonus.filter(obj).slice(0, 20).map(b => ({ n: str(b.n, 40), v: num(b.v, 0, 1e6), u: ['€', '%', '€/h', '€/s'].includes(b.u) ? b.u : '€', ...(b.lose === undefined ? {} : { lose: !!b.lose }) })) : [];
      if (obj(P.rules)) P.rules = { otMode: P.rules.otMode === 'fund' ? 'fund' : 'marked', otPremBase: P.rules.otPremBase === 'avg' ? 'avg' : 'rate', otBasePaid: P.rules.otBasePaid !== false, absencePay: P.rules.absencePay === 'rate' ? 'rate' : 'avg' }; else delete P.rules;
      for (const f of ['fund', 'official', 'extra', 'netAdd']) if (f in P) P[f] = ymMap(P[f], v => num(v, 0, 1e6));
      if ('avgBy' in P) P.avgBy = ymMap(P.avgBy, v => obj(v) ? { ...('nah' in v ? { nah: num(v.nah, 0, 1e4) } : {}), ...('nem' in v ? { nem: num(v.nem, 0, 1e5) } : {}) } : {});
    }
  }
}
export function normalize() {
  sanitize();
  if (!Array.isArray(S.types)) S.types = clone(DEF.types);
  if (!S.days || typeof S.days !== 'object') S.days = {};
  if (!S.types.some(t => t.overlay)) S.types.push(clone(DEF.types[5]));
  // новые стандартные категории добавляются один раз; удалённую пользователем второй раз не возвращаем
  S.seed = S.seed || [];
  if (!S.seed.includes('pg')) {
    if (!S.types.some(t => t.key === 'pg')) S.types.push(clone(DEF.types[6]));
    S.seed.push('pg');
  }
  // стандартные категории: имя и метка берутся из перевода, пока пользователь их не изменил
  for (const t of S.types) {
    const ru = I18N.ru.types;
    if (!t.key && ru[t.id]) t.key = t.id;
    if (t.key && ru[t.key]) {
      if (t.name === ru[t.key][0]) delete t.name;
      if (t.short === ru[t.key][1]) delete t.short;
    }
  }
  const ot = S.types.find(t => t.overlay).id;
  for (const k in S.days) {
    const e = S.days[k];
    if ('ot' in e) { e.ov = e.ov || {}; e.ov[ot] = e.ot; delete e.ot }
    if (e.ov && !Object.keys(e.ov).length) delete e.ov;
  }
}
normalize();
// заменить все данные целиком (отмена, импорт, облако)
export function setS(n) { S = n; normalize(); persist() }
export const persist = () => { try { localStorage.setItem(KEY, JSON.stringify(S)) } catch {} };

/* ---------- перерисовка: всё приложение подписано на одно событие ---------- */
const subs = new Set();
let rev = 0;
export const subscribe = f => { subs.add(f); return () => subs.delete(f) };
export const getRev = () => rev;
export function bump() { rev++; subs.forEach(f => f(rev)) }
// хуки на сохранение: облако (account.js) и общий график/напоминания (social.js)
const saveHooks = [];
export const onSave = f => saveHooks.push(f);
export function save() { persist(); saveHooks.forEach(f => { try { f() } catch {} }); bump() }

/* ---------- отмена ---------- */
export const hist = [];
export function snap() { hist.push(JSON.stringify(S)); if (hist.length > 50) hist.shift() }
export function undo() {
  if (!hist.length) return;
  S = JSON.parse(hist.pop()); normalize(); save();
  toast(tr('undone'), false);
}

/* ---------- всплывающее сообщение внизу (с кнопкой «Отменить») ---------- */
let toastFn = null;
export const setToastHandler = f => { toastFn = f };
export function toast(msg, canUndo = true, ms = 4500) { if (toastFn) toastFn({ msg, undo: canUndo && hist.length > 0, ms, at: Date.now() }) }
export function done(msg) { save(); toast(msg) }

/* ---------- мелочи ---------- */
export const pad = n => String(n).padStart(2, '0');
export const fmt = d => `${d.getFullYear()}-${pad(d.getMonth() + 1)}-${pad(d.getDate())}`;
export const parse = s => { const [a, b, c] = s.split('-').map(Number); return new Date(a, b - 1, c) };
export const dayNum = d => Math.round(Date.UTC(d.getFullYear(), d.getMonth(), d.getDate()) / 864e5);
export const type = id => S.types.find(t => t.id === id);
export const nm = t => t.name ?? L().types[t.key]?.[0] ?? '';
export const sh = t => t.short ?? L().types[t.key]?.[1] ?? '';
export const cleanup = k => { const x = S.days[k]; if (x && !x.t && !x.note && !x.emo && !x.busy && !(x.ov && Object.keys(x.ov).length)) delete S.days[k] };
export const r2 = n => Math.round(n * 100) / 100;
export const nf = n => String(r2(n)).replace('.', ',');

/* ---------- время смены ---------- */
export const toMin = s => { const [a, b] = s.split(':').map(Number); return a * 60 + b };
export const span = (s, e) => { let d = toMin(e) - toMin(s); if (d <= 0) d += 1440; return Math.round(d / 60 * 100) / 100 };   // ночная смена переходит через полночь
export const times = (e, t) => e.s && e.e ? [e.s, e.e] : t && t.start && t.end ? [t.start, t.end] : null;
// обед вычитается из рабочих часов; для отпуска/больничного по умолчанию не вычитается
export const lunchOf = t => t.overlay ? 0 : t.lunch !== undefined ? +t.lunch || 0 : t.ignore ? 0 : 30;
export const netOf = (g, t) => g > 0 ? Math.max(0, r2(g - lunchOf(t) / 60)) : 0;
export const dayHours = (e, t) => { const x = times(e, t); return netOf(x ? span(...x) : +t.hours || 0, t) };
export const typeNet = t => netOf(t.start && t.end ? span(t.start, t.end) : +t.hours || 0, t);
// выходной: рабочая категория без часов и времени (рисуется пустым кольцом)
export const isOff = t => !t.overlay && !t.ignore && !t.start && !(+t.hours > 0);
export const isWork = t => !!t && !t.overlay && !t.ignore && !isOff(t);
export const hhmm = d => pad(d.getHours()) + ':' + pad(d.getMinutes());
export function timeInfo(a, b, t) {
  const l = lunchOf(t || {});
  return `${netOf(span(a, b), t || {})} ${tr('h')}${l ? ' · ' + tr('lunchShort', { m: l }) : ''}${toMin(b) <= toMin(a) ? ' · ' + tr('nextDay') : ''}`;
}
// читаемый цвет текста на цветном круге или карточке (на сайте действует именно эта формула)
export function inkOn(c) {
  const m = /^#?([0-9a-f]{6}|[0-9a-f]{3})$/i.exec((c || '').trim()); if (!m) return '#fff';
  let h = m[1]; if (h.length === 3) h = h.replace(/./g, x => x + x);
  const [r, g, b] = [0, 2, 4].map(i => parseInt(h.substr(i, 2), 16) / 255).map(v => v <= .03928 ? v / 12.92 : Math.pow((v + .055) / 1.055, 2.4));
  return .2126 * r + .7152 * g + .0722 * b > .42 ? '#12141f' : '#fff';
}
export const inkCard = inkOn;
// прозрачность для цвета #rrggbb (вместо color-mix из стилей сайта)
export function alpha(hex, a) {
  if (!/^#[0-9a-f]{6}$/i.test(hex || '')) return hex;
  const n = parseInt(hex.slice(1), 16);
  return `rgba(${n >> 16},${(n >> 8) & 255},${n & 255},${a})`;
}
// смешать цвет с другим (color-mix(in srgb, a p%, b))
export function mix(a, b, p) {
  const h = x => { const n = parseInt(x.slice(1), 16); return [n >> 16, (n >> 8) & 255, n & 255] };
  if (!/^#[0-9a-f]{6}$/i.test(a) || !/^#[0-9a-f]{6}$/i.test(b)) return a;
  const A = h(a), B = h(b);
  return '#' + A.map((v, i) => Math.round(v * p + B[i] * (1 - p)).toString(16).padStart(2, '0')).join('');
}
