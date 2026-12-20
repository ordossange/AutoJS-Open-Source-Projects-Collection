// График друзей: ссылка на свой график, онлайн-график (обновляется сам), сравнение и наложение на календарь.
// Формат ссылок тот же, что у сайта: #f=z… (сжатый), #f=j… (без сжатия), #f=L<код> (онлайн с сервера).
import pako from 'pako';
import { S, type, nm, sh, fmt, parse, r2, isWork, bump } from './store';
import { tr } from './i18n';
import { SITE } from './config';
import { A, profName, onAccountDelete } from './account';
import { aiaOn, aiaCall, apiUrl, paidOn } from './sub';

const FRK = 'shiftcal.friends', FRS = 'shiftcal.frshow', FRN = 'shiftcal.me', LIVEK = 'shiftcal.live';
export const F = { list: [], show: '', me: '', live: null, liveAt: 0 };
try { F.list = JSON.parse(localStorage.getItem(FRK) || '[]'); F.show = localStorage.getItem(FRS) || ''; F.me = localStorage.getItem(FRN) || ''; if (!Array.isArray(F.list)) F.list = [] } catch { F.list = [] }
try { F.live = JSON.parse(localStorage.getItem(LIVEK)) } catch {}
if (F.show && !F.list.some(f => f.id === F.show)) F.show = '';
export const saveFr = () => { try { localStorage.setItem(FRK, JSON.stringify(F.list)); localStorage.setItem(FRS, F.show) } catch {} bump() };
const saveLive = () => { try { F.live ? localStorage.setItem(LIVEK, JSON.stringify(F.live)) : localStorage.removeItem(LIVEK) } catch {} };
onAccountDelete(async () => { F.live = null; saveLive() });   // общий график удалён на сервере вместе с аккаунтом
export const setMe = v => { F.me = v; try { localStorage.setItem(FRN, v) } catch {} livePublish() };

/* ---------- base64url без зависимостей ---------- */
const AB = 'ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_';
function b64u(u) {
  let s = '';
  for (let i = 0; i < u.length; i += 3) {
    const n = (u[i] << 16) | ((u[i + 1] || 0) << 8) | (u[i + 2] || 0);
    s += AB[n >> 18 & 63] + AB[n >> 12 & 63] + (i + 1 < u.length ? AB[n >> 6 & 63] : '') + (i + 2 < u.length ? AB[n & 63] : '');
  }
  return s;
}
function unb64u(s) {
  const map = {}; for (let i = 0; i < 64; i++) map[AB[i]] = i;
  s = s.replace(/\+/g, '-').replace(/\//g, '_').replace(/=+$/, '');
  const out = [];
  for (let i = 0; i < s.length; i += 4) {
    const n = (map[s[i]] << 18) | (map[s[i + 1]] << 12) | ((map[s[i + 2]] || 0) << 6) | (map[s[i + 3]] || 0);
    out.push(n >> 16 & 255); if (i + 2 < s.length) out.push(n >> 8 & 255); if (i + 3 < s.length) out.push(n & 255);
  }
  return Uint8Array.from(out);
}
export const packShare = obj => 'z' + b64u(pako.deflateRaw(JSON.stringify(obj)));
// проверка графика из ссылки или с сервера: оставляем только безопасные значения
export function cleanShare(o) {
  if (!o || o.v !== 1 || !Array.isArray(o.t) || !Array.isArray(o.d) || !/^\d{4}-\d{2}-\d{2}$/.test(o.b)) throw new Error('bad');
  const hm = x => /^([01]\d|2[0-3]):[0-5]\d$/.test(x) ? x : '';
  const t = o.t.slice(0, 30).map(x => Array.isArray(x) ? { n: String(x[0] || '').slice(0, 24), s: String(x[1] || '').slice(0, 3), c: /^#[0-9a-f]{6}$/i.test(x[2]) ? x[2] : '#888888', a: hm(x[3]), b: hm(x[4]), w: x[5] ? 1 : 0, ov: x[6] ? 1 : 0 } : null);
  const day = x => Array.isArray(x) && Number.isInteger(x[0]) && x[0] >= 0 && x[0] < 400 && t[x[1]];
  const d = o.d.slice(0, 400).filter(day).filter(x => !t[x[1]].ov).map(x => hm(x[2]) && hm(x[3]) ? [x[0], x[1], x[2], x[3]] : [x[0], x[1]]);
  const ot = (Array.isArray(o.o) ? o.o : []).slice(0, 400).filter(day).filter(x => t[x[1]].ov && +x[2] > 0 && +x[2] <= 24).map(x => [x[0], x[1], Math.round(+x[2] * 100) / 100]);
  return { n: String(o.n || '').slice(0, 24), b: o.b, t: t.map(x => x || { n: '', s: '', c: '#888888', a: '', b: '', w: 0 }), d, o: ot };
}
// ссылка, код или «L<код>» → график друга
export async function unpackShare(code) {
  code = String(code).trim();
  const m = code.match(/[#&?]f=([A-Za-z0-9_-]+)/); if (m) code = m[1];
  const live = /^L([a-z0-9]{10})$/.exec(code);
  if (live) {
    if (!aiaOn()) throw new Error('bad');
    const r = await fetch(apiUrl('/share/' + live[1])); if (!r.ok) throw new Error('bad');
    return { ...cleanShare((await r.json()).data), live: live[1] };
  }
  if (!/^[zj][A-Za-z0-9_-]+$/.test(code)) throw new Error('bad');
  const raw = unb64u(code.slice(1));
  const txt = code[0] === 'z' ? pako.inflateRaw(raw, { to: 'string' }) : pako.inflateRaw(pako.deflateRaw(raw), { to: 'string' });
  return cleanShare(JSON.parse(txt));
}
// ник в графике: «Ваше имя» или имя из профиля. Почту не показываем никогда.
export const shareNick = () => F.me || profName() || '';
// График для друзей: прошлый месяц и три вперёд, все категории, своё время смены и nadčas
export function buildShare() {
  const from = new Date(); from.setDate(1); from.setHours(0, 0, 0, 0); from.setMonth(from.getMonth() - 1);
  const to = new Date(from.getFullYear(), from.getMonth() + 4, 0), types = [], idx = new Map(), days = [], ots = [];
  const ti = t => { let i = idx.get(t.id); if (i === undefined) { i = types.length; idx.set(t.id, i); types.push([nm(t).slice(0, 24), sh(t).slice(0, 3), t.color, t.start || '', t.end || '', isWork(t) ? 1 : 0, t.overlay ? 1 : 0]) } return i };
  for (const d = new Date(from); d <= to; d.setDate(d.getDate() + 1)) {
    const e = S.days[fmt(d)]; if (!e) continue;
    const o = Math.round((d - from) / 864e5), t = e.t && type(e.t);
    if (t && !t.overlay) days.push(e.s && e.e ? [o, ti(t), e.s, e.e] : [o, ti(t)]);
    for (const [id, h] of Object.entries(e.ov || {})) { const ot = type(id); if (ot && +h > 0) ots.push([o, ti(ot), r2(+h)]) }
  }
  return { v: 1, n: shareNick(), b: fmt(from), t: types, d: days, o: ots };
}
export const shareLink = () => SITE + '#f=' + packShare(buildShare());
export const liveLink = code => SITE + '#f=L' + code;
export function addFriend(o) {
  const name = o.n || tr('frNoName');
  const old = F.list.find(f => f.n.toLowerCase() === name.toLowerCase());
  const f = { id: old ? old.id : Date.now().toString(36), n: name, b: o.b, t: o.t, d: o.d, o: o.o || [], ...(o.live ? { live: o.live } : {}) };
  if (old) F.list[F.list.indexOf(old)] = f; else F.list.push(f);
  if (!F.show) F.show = f.id;
  saveFr(); return f;
}
export function delFriend(id) { F.list = F.list.filter(x => x.id !== id); if (F.show === id) F.show = ''; saveFr() }
export function renameFriend(id, n) { const f = F.list.find(x => x.id === id); if (!f) return; const v = n.trim().slice(0, 24); if (!v) return; f.n = v; f.custom = 1; saveFr() }
export function setShow(id) { F.show = id; saveFr() }
// что у друга в каждый день: {t: категория, s,e: своё время, ot: [{t, h}]}
export function friendInfo(f) {
  const b = parse(f.b), M = {}, key = o => fmt(new Date(b.getFullYear(), b.getMonth(), b.getDate() + o));
  for (const [o, i, s, e] of f.d) { const t = f.t[i]; if (t) M[key(o)] = { ...(M[key(o)] || { ot: [] }), t, s, e } }
  for (const [o, i, h] of f.o || []) { const t = f.t[i]; if (t) { const k = key(o); (M[k] = M[k] || { ot: [] }).ot.push({ t, h }) } }
  return M;
}
// день календаря друга, наложенный на свой: {k: категория}
export function friendDays(id) {
  const f = F.list.find(x => x.id === id); if (!f) return null;
  const b = parse(f.b), M = {};
  for (const [o, i] of f.d) { const t = f.t[i]; if (t) M[fmt(new Date(b.getFullYear(), b.getMonth(), b.getDate() + o))] = t }
  return M;
}
// сравнение с другом: оба свободны, оба работают, по-разному
export function frCompare(f) {
  const base = parse(f.b), today = fmt(new Date()), list = []; let free = 0, work = 0;
  for (const [o, i] of f.d) {
    const k = fmt(new Date(base.getFullYear(), base.getMonth(), base.getDate() + o)), ft = f.t[i];
    if (k < today || !ft) continue;
    const e = S.days[k], mt = e && e.t && type(e.t), mine = mt && !mt.overlay ? mt : null;
    const kind = mine && !ft.w && !isWork(mine) ? 'free' : mine && ft.w && isWork(mine) ? 'work' : 'mix';
    if (kind === 'free') free++; else if (kind === 'work') work++;
    list.push({ k, ft, mine, kind });
  }
  return { list, free, work };
}
// шторка дня: кто из друзей в этот день свободен, а кто на смене
export function friendsDay(k) {
  if (!F.list.length || !paidOn()) return null;
  const free = [], busy = [];
  for (const f of F.list) {
    const x = friendInfo(f)[k], ft = x && x.t, oh = x ? x.ot.reduce((s, o) => s + o.h, 0) : 0;
    if (ft && ft.w || oh) busy.push({ n: f.n, c: ft && ft.w ? ft.c : x.ot[0].t.c, l: ft && ft.w ? (ft.s || '•') : '+' + String(oh).replace('.', ',') });
    else free.push(f.n);
  }
  return { free, busy };
}

/* ---------- онлайн-график ---------- */
export async function livePublish() {
  if (!F.live || !A.acct || !aiaOn() || !paidOn()) return;
  try { const j = await aiaCall('/share', { data: buildShare() }); if (j.code && j.code !== F.live.code) { F.live = { code: j.code }; saveLive(); bump() } }
  catch (e) { if (e.code === 'SUB') { F.live = null; saveLive(); bump() } }
}
// включить: true — получилось
export async function liveEnable() {
  const j = await aiaCall('/share', { data: buildShare() }); F.live = { code: j.code }; saveLive(); bump(); return true;
}
export async function liveDisable() { F.live = null; saveLive(); bump(); try { await aiaCall('/share/off', {}) } catch {} }
// графики друзей, добавленные по онлайн-ссылке, обновляются сами (не чаще раза в 5 минут)
export async function liveRefresh(force) {
  if (!aiaOn() || !paidOn() || (!force && Date.now() - F.liveAt < 300e3)) return;
  F.liveAt = Date.now();
  let changed = false;
  for (const f of F.list.filter(x => x.live)) {
    try {
      const r = await fetch(apiUrl('/share/' + f.live));
      if (r.status === 404) { if (!f.gone) { f.gone = 1; changed = true } continue }
      if (!r.ok) continue;
      const o = cleanShare((await r.json()).data);
      if (JSON.stringify([o.n, o.b, o.t, o.d, o.o]) !== JSON.stringify([f.n, f.b, f.t, f.d, f.o]) || f.gone) { Object.assign(f, { b: o.b, t: o.t, d: o.d, o: o.o }, o.n && !f.custom ? { n: o.n } : {}); delete f.gone; changed = true }
    } catch {}
  }
  if (changed) saveFr();
}
