// Состояние экранов, общее для логики и интерфейса: открытый месяц, вкладка, неделя, год.
import { fmt, pad } from './store';
import { LOC, LANG } from './i18n';

const first = () => { const t = new Date(); t.setDate(1); t.setHours(0, 0, 0, 0); return t };
export const mondayOf = d => { const x = new Date(d.getFullYear(), d.getMonth(), d.getDate()); x.setDate(x.getDate() - ((x.getDay() + 6) % 7)); return x };
export const VIEWS = ['today', 'week', 'month', 'year'];
const VIEW_KEY = 'shiftcal.view';
let v0 = 'today'; try { const v = localStorage.getItem(VIEW_KEY); if (VIEWS.includes(v)) v0 = v } catch {}
export const V = { cur: first(), view: v0, weekStart: mondayOf(new Date()), yearY: new Date().getFullYear() };
export const saveView = () => { try { localStorage.setItem(VIEW_KEY, V.view) } catch {} };
export const monthAt = o => { const d = new Date(V.cur); d.setDate(1); d.setMonth(d.getMonth() + o); return d };
export const monthKey = () => `${V.cur.getFullYear()}-${pad(V.cur.getMonth() + 1)}`;
export const monthLabel = d => d.toLocaleDateString(LOC[LANG], { month: 'long', year: 'numeric' }).replace(/\s*р\.$/, '');
export const todayKey = () => fmt(new Date());
export function isoWeek(dt) {
  const t = new Date(Date.UTC(dt.getFullYear(), dt.getMonth(), dt.getDate()));
  t.setUTCDate(t.getUTCDate() + 4 - (t.getUTCDay() || 7));
  return Math.ceil(((t - new Date(Date.UTC(t.getUTCFullYear(), 0, 1))) / 864e5 + 1) / 7);
}
export const resetMonth = () => { V.cur = first() };
