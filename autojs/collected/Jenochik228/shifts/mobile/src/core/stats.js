// Статистика (сравнение месяцев, год), поиск по заметкам и категориям, сводка-карусель на экране «Сегодня».
import { S, type, nm, fmt, parse, pad, dayHours, r2, nf, snap, save, toast } from './store';
import { tr } from './i18n';
import { V, monthKey } from './view';
import { payOn, payCalc } from './pay';
import { isBrig, brigHides, goalState, goalUnit, pendingConfirm } from './brigade';
import { nextShift, durTxt, balStat, hhmm } from './shifts';
import { paidOn } from './sub';

export function monthStat(ym) {
  let h = 0, s = 0, ot = 0, v = 0, pg = 0, sk = 0;
  for (const [k, e] of Object.entries(S.days)) {
    if (!k.startsWith(ym)) continue;
    const t = e.t && type(e.t);
    if (t && !t.overlay) { const x = dayHours(e, t); h += x; if (x > 0) s++; if (t.key === 'v') v++; else if (t.key === 'pg') pg++; else if (t.key === 's') sk++ }
    for (const x of Object.values(e.ov || {})) ot += +x || 0;   // nadčas — отдельная строка: в часы и число смен не входит
  }
  return { h: r2(h), s, ot: r2(ot), v, pg, sk, C: payOn() ? payCalc(ym, S.pay) : null };
}
// поиск: ключи дней, где заметка или название категории содержат q, и/или есть выбранные категории
export function findDays(q, typesSel) {
  q = q.trim().toLowerCase(); const keys = []; let hrs = 0;
  for (const [k, e] of Object.entries(S.days)) {
    const ids = new Set([e.t, ...Object.keys(e.ov || {})].filter(id => id && type(id)));
    if (typesSel.size && ![...typesSel].some(id => ids.has(id))) continue;
    const note = e.note || '';
    if (q) { const names = [...ids].map(id => nm(type(id))).join(' '); if (!(note + ' ' + names).toLowerCase().includes(q)) continue }
    else if (!typesSel.size && !note) continue;
    keys.push(k);
    const t = e.t && type(e.t); if (t && !t.overlay) hrs += dayHours(e, t);
    for (const v of Object.values(e.ov || {})) hrs += +v || 0;
  }
  keys.sort().reverse();
  return { keys, hrs: r2(hrs) };
}

/* ---------- сводка: карусель на «Сегодня» и шторка со всеми плитками ---------- */
export const FAN_MAX = 6;
export const FAN_ICONS = ['star', 'heart', 'flag', 'bell', 'calendar', 'clock', 'target', 'home', 'book', 'car', 'cart', 'gift', 'pin', 'users'];
export const FAN_COLORS = ['#4f6bff', '#10b981', '#f97316', '#ec4899', '#8b5cf6', '#475569'];
export const fanCfg = () => { if (!S.fan || typeof S.fan !== 'object') S.fan = {}; if (!Array.isArray(S.fan.hide)) S.fan.hide = []; if (!Array.isArray(S.fan.items)) S.fan.items = []; return S.fan };
const fanGroup = id => id === 'paysetup' ? 'pay' : id === 'goalsetup' ? 'goal' : id;
export const countTxt = date => {
  if (!/^\d{4}-\d{2}-\d{2}$/.test(date || '')) return '';
  const d = Math.round((parse(date) - parse(fmt(new Date()))) / 864e5);
  return d === 0 ? tr('fanToday') : d > 0 ? tr('fanDays', { n: d }) : tr('fanAgo', { n: -d });
};
function payFanItem() {
  const P = S.pay;
  if (!paidOn()) return { id: 'paysetup', icon: 'lock', color: 'accent', label: tr('payTitle'), value: 'PRO', act: 'pay' };
  if (!P || P.mode === 'none' || !(P.rate || P.base)) return null;
  const C = payCalc(monthKey(), P);
  return { id: 'pay', icon: 'wallet', color: 'accent', label: tr('payTitle'), value: `≈ ${Math.round(C.net)} €`, act: 'pay' };
}
function goalFanItem() {
  if (!isBrig()) return null;
  const s = goalState(monthKey()); if (!s || s.nopay) return null;
  return { id: 'goal', icon: 'target', color: '#10b981', label: s.left > 0 ? tr('goalLeft') : tr('goalReached'), value: s.left > 0 ? `${nf(Math.round(s.left * 10) / 10)} ${goalUnit(s.u)}` : '✓', act: 'goal' };
}
// color 'accent' — акцентный цвет темы (подставляет интерфейс)
export function fanItems() {
  const Lst = [], now = new Date(), cfg = fanCfg();
  if (isBrig()) {
    const p = pendingConfirm();
    if (p) Lst.push({ id: 'cfm', icon: 'check', color: '#f59e0b', warn: true, label: tr('cfmEnded', { t: hhmm(p.b) }), value: tr('cfmAsk'), k: p.k });
  }
  const nx = nextShift(now);
  if (nx) { const live = nx.a <= now; Lst.push({ id: 'live', icon: 'clock', color: nx.t.color, label: live ? tr('cdEnds') : tr('cdStarts'), value: durTxt(live ? nx.b - now : nx.a - now), act: 'live' }) }
  Lst.push(payFanItem() || { id: 'paysetup', icon: 'wallet', color: 'accent', label: tr('payTitle'), value: tr('fanSetup'), act: 'pay' });
  if (isBrig()) { const gl = goalFanItem() || (!S.goal || !(S.goal.v > 0) ? { id: 'goalsetup', icon: 'target', color: '#10b981', label: tr('goalSet'), value: tr('fanSetup'), act: 'goal' } : null); if (gl) Lst.push(gl) }
  const y = V.cur.getFullYear();
  S.types.filter(t => !t.overlay && (t.key === 'v' || t.key === 'pg') && !brigHides(t)).forEach(t => {
    const { days, q } = balStat(t, y), left = q - days;
    Lst.push({ id: 'b' + t.key, icon: t.key === 'v' ? 'umbrella' : 'cross', color: t.color, label: nm(t), value: q ? `${tr('left')} ${left} / ${q}` : `${tr('marked')} ${days}`, over: !!q && left < 0, act: 'bal' });
  });
  const out = Lst.filter(i => i.id === 'cfm' || !cfg.hide.includes(fanGroup(i.id)));
  cfg.items.forEach(c => out.push({ id: 'c' + c.id, icon: c.icon || 'star', color: c.color || 'accent', label: c.title, value: c.kind === 'count' ? countTxt(c.date) : (c.text || ''), act: 'edit:' + c.id, custom: true }));
  return out;
}
export const sumItems = () => fanItems().filter(i => !['live', 'cfm'].includes(i.id));
export const fanBuiltins = () => {
  const Lst = [['pay', tr('payTitle')]];
  if (isBrig()) Lst.push(['goal', tr('goalSet')]);
  S.types.filter(t => !t.overlay && (t.key === 'v' || t.key === 'pg') && !brigHides(t)).forEach(t => Lst.push(['b' + t.key, nm(t)]));
  return Lst;
};
// убрать пункт: свой удаляется, встроенный прячется (вернуть можно в настройке сводки)
export function fanRemove(id) {
  const it = fanItems().find(x => x.id === id);
  if (!it || id === 'cfm' || id === 'live') return;
  snap(); const cfg = fanCfg();
  const c = cfg.items.find(x => 'c' + x.id === id);
  if (c) cfg.items = cfg.items.filter(x => x !== c);
  else { const g = fanGroup(id); if (!cfg.hide.includes(g)) cfg.hide.push(g) }
  save(); toast(tr('fanRemoved', { n: it.label }));
}
export function fanHide(id, hidden) { snap(); const cfg = fanCfg(); cfg.hide = cfg.hide.filter(x => x !== id); if (hidden) cfg.hide.push(id); save() }
export function fanRestore() { snap(); fanCfg().hide = []; save() }
export function fanSaveItem(f) {
  snap(); const cfg = fanCfg();
  const it = { id: f.id || Date.now().toString(36), kind: f.kind, title: f.title.trim().slice(0, 24), text: f.kind === 'note' ? String(f.text || '').trim().slice(0, 80) : '', date: f.kind === 'count' ? f.date : '', icon: f.icon, color: f.color };
  const i = cfg.items.findIndex(x => x.id === it.id);
  if (i >= 0) cfg.items[i] = it; else cfg.items.push(it);
  save();
}
export function fanDelItem(id) { snap(); const cfg = fanCfg(); cfg.items = cfg.items.filter(x => x.id !== id); save() }
export { pad };
