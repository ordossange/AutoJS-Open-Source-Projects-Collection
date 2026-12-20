// Действия с одним днём: категория, своё время, nadčas, заметка, эмодзи. Как js/day.js сайта.
import { S, type, fmt, snap, save, done, cleanup, hhmm, toMin } from './store';
import { tr } from './i18n';
import { isBrig, warnLong } from './brigade';
import { otDefaultStart } from './shifts';

export function setCat(k, id) {
  snap(); const x = S.days[k] || {};
  x.t = id; delete x.auto; delete x.s; delete x.e; delete x.busy; delete x.ok;
  if (isBrig() && k < fmt(new Date())) x.ok = 1;
  S.days[k] = x; done(tr('shiftChanged'));
}
// категория со своим временем на этот день («⋮» в шторке)
export function setCatTime(k, id, a, b) {
  const t = type(id); if (!t || !a || !b) return false;
  snap();
  const x = S.days[k] || {};
  x.t = t.id; delete x.auto; delete x.busy; delete x.ok;
  if (a === t.start && b === t.end) { delete x.s; delete x.e } else { x.s = a; x.e = b }   // обычное время категории не храним отдельно
  if (isBrig() && k < fmt(new Date())) x.ok = 1;
  S.days[k] = x; done(tr('shiftChanged'));
  warnLong(a, b);
  return true;
}
export function clearShift(k) {
  snap(); const x = S.days[k] || {};
  delete x.t; delete x.auto; delete x.s; delete x.e; S.days[k] = x; cleanup(k);
  done(tr('shiftCleared'));
}
// своё время смены в окне «Подробнее»
export function setTime(k, a, b) {
  const x = S.days[k]; if (!x || !a || !b) return;
  snap(); x.s = a; x.e = b; if (isBrig()) x.ok = 1; done(tr('timeChanged'));
  warnLong(a, b);
}
export function resetTime(k) { const x = S.days[k]; if (!x) return; snap(); delete x.s; delete x.e; done(tr('timeReset')) }
// nadčas: часы, день/ночь, своё начало (только если отличается от стандартного), напомнить
export function setOverlay(k, id, { h, per, start, rem }) {
  snap(); const x = S.days[k] || {};
  x.ov = x.ov || {}; x.ov[id] = +h || 0;
  x.ovp = x.ovp || {}; x.ovp[id] = per;
  x.ovs = x.ovs || {};
  if (start && /^\d{2}:\d{2}$/.test(start) && start !== hhmm(otDefaultStart(k, x, id))) x.ovs[id] = start; else delete x.ovs[id];
  if (!Object.keys(x.ovs).length) delete x.ovs;
  x.ovr = x.ovr || {}; if (rem) x.ovr[id] = 1; else delete x.ovr[id];
  if (!Object.keys(x.ovr).length) delete x.ovr;
  S.days[k] = x; done(tr('otSaved'));
}
export function delOverlay(k, id) {
  snap(); const x = S.days[k] || {};
  if (x.ov) { delete x.ov[id]; if (!Object.keys(x.ov).length) delete x.ov }
  for (const f of ['ovp', 'ovs', 'ovr']) if (x[f]) { delete x[f][id]; if (!Object.keys(x[f]).length) delete x[f] }
  S.days[k] = x; cleanup(k); done(tr('removed'));
}
// заметка: снимок для отмены — один раз за время правки
export function setNote(k, v, first) {
  if (first) snap();
  const x = S.days[k] || {};
  if (v.trim()) x.note = v; else delete x.note;
  S.days[k] = x; cleanup(k); save();
}
/* ---------- эмодзи дня ---------- */
export const EMOJIS = ['🎂', '🎉', '🏖️', '✈️', '🏥', '🦷', '🚗', '🎓', '⭐', '❤️', '🛒', '🏋️', '🎮', '📌', '💰', '🏠'];
const EK = 'shiftcal.emos';
export const EMO = { mine: [] };
try { EMO.mine = JSON.parse(localStorage.getItem(EK) || '[]').filter(x => typeof x === 'string' && x).slice(0, 40) } catch {}
const saveEmos = () => { try { localStorage.setItem(EK, JSON.stringify(EMO.mine)) } catch {} };
export const isEmoji = v => /\p{Extended_Pictographic}|\p{Regional_Indicator}/u.test(v);
// первый символ (с учётом составных эмодзи)
export function firstEmoji(v) {
  v = String(v || '').trim(); if (!v) return '';
  try { return [...new Intl.Segmenter(undefined, { granularity: 'grapheme' }).segment(v)][0].segment } catch {}
  const m = v.match(/^(?:\p{Regional_Indicator}{2}|\p{Extended_Pictographic}(?:️|‍\p{Extended_Pictographic}️?|[\u{1F3FB}-\u{1F3FF}])*)/u);
  return m ? m[0] : Array.from(v)[0] || '';
}
export function setEmoji(k, v) {
  snap(); const x = S.days[k] || {};
  if (v && x.emo !== v) x.emo = v; else delete x.emo;
  S.days[k] = x; cleanup(k); save();
}
// своё эмодзи: false — это не эмодзи
export function addCustomEmoji(k, raw) {
  const v = firstEmoji(raw);
  if (!v || !isEmoji(v)) return false;
  if (!EMOJIS.includes(v) && !EMO.mine.includes(v)) { EMO.mine.unshift(v); EMO.mine = EMO.mine.slice(0, 40); saveEmos() }
  const x = S.days[k] || {}; if (x.emo !== v) setEmoji(k, v);
  return true;
}
export function delMyEmoji(v) { EMO.mine = EMO.mine.filter(m => m !== v); saveEmos(); save() }
export { toMin };
