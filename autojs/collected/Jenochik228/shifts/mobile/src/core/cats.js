// Категории (создать, изменить, удалить), лимиты, очистка месяца и автосмен, импорт данных.
import { S, type, setS, snap, done, cleanup, normalize, span } from './store';
import { L as Lang, tr } from './i18n';

// v: {name, short, color, hours, start, end, lunch, ignore, overlay}
export function saveType(id, v) {
  snap();
  const o = id ? type(id) : null;
  const overlay = o ? !!o.overlay : !!v.overlay;
  const timed = !overlay && v.start && v.end;
  const shortV = (v.short || '').trim() || v.name[0].toUpperCase();
  const x = { color: v.color, hours: timed ? span(v.start, v.end) : +v.hours || 0, ignore: !!v.ignore };
  if (timed) { x.start = v.start; x.end = v.end }
  if (!overlay) x.lunch = Math.max(0, +v.lunch || 0);
  if (o) {
    delete o.start; delete o.end; Object.assign(o, x);
    // стандартные имя и метка остаются переводимыми, пока не изменены
    const std = o.key && Lang().types[o.key];
    if (std && v.name === std[0]) delete o.name; else o.name = v.name;
    if (std && shortV === std[1]) delete o.short; else o.short = shortV;
  } else {
    const n = { id: 't' + Date.now(), name: v.name, short: shortV, ...x }; if (overlay) n.overlay = true; S.types.push(n);
  }
  done(tr('typeSaved'));
}
export function deleteType(id) {
  snap();
  const t = type(id); if (!t) return;
  S.types = S.types.filter(x => x.id !== id);
  for (const k in S.days) {
    const x = S.days[k];
    if (t.overlay && x.ov) { delete x.ov[t.id]; if (!Object.keys(x.ov).length) delete x.ov; if (x.ovp) { delete x.ovp[t.id]; if (!Object.keys(x.ovp).length) delete x.ovp } }
    else if (x.t === t.id) { delete x.t; delete x.auto; delete x.s; delete x.e }
    cleanup(k);
  }
  normalize(); done(tr('typeDeleted'));
}
export function setQuota(id, v) {
  const ty = type(id); if (!ty) return;
  snap(); v = Math.max(0, Math.floor(+v || 0));
  if (v) ty.quota = v; else delete ty.quota;
  done(tr('limitSaved'));
}
export function clearMonth(ym) { snap(); for (const k of Object.keys(S.days)) if (k.startsWith(ym)) delete S.days[k]; done(tr('monthCleared')) }
export function confirmAuto() { snap(); for (const k in S.days) delete S.days[k].auto; done(tr('autoConfirmed')) }
export function clearAuto() { snap(); for (const k in S.days) if (S.days[k].auto) { delete S.days[k].t; delete S.days[k].auto; delete S.days[k].s; delete S.days[k].e; cleanup(k) } done(tr('autoCleared')) }
// импорт копии: false — файл не подходит
export function importData(text) {
  let n; try { n = JSON.parse(text) } catch { return false }
  if (!n || !Array.isArray(n.types) || !n.days || typeof n.days !== 'object') return false;
  snap(); setS(n); done(tr('imported')); return true;
}
