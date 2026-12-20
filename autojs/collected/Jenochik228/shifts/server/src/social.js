// Напоминания при закрытом приложении и общий график с коллегами. Данные — в базе D1 (таблицы в schema.sql).
// Всё это — платные функции: принимаем только от тех, у кого активна подписка.
import { sendPush } from './push.js';

const MAX_ITEMS = 62, MAX_AHEAD = 40 * 864e5, STALE = 6 * 3600e3, MAX_SHARE = 20000;
const str = (v, n) => typeof v === 'string' ? v.slice(0, n) : '';

/* ---------- напоминания ---------- */
// подписка браузера на уведомления (адрес сервиса доставки и ключи шифрования)
// Адрес доставки — только настоящие сервисы уведомлений браузеров (Chrome, Firefox, Safari, Edge).
// Иначе сервер можно было бы заставить раз в пять минут слать запросы на любой адрес.
const PUSH_HOSTS = /^(fcm\.googleapis\.com|updates\.push\.services\.mozilla\.com|[a-z0-9-]+\.push\.apple\.com|[a-z0-9-]+\.notify\.windows\.com)$/;
export function pushHostOk(ep) { try { const u = new URL(ep); return u.protocol === 'https:' && !u.username && !u.password && (!u.port || u.port === '443') && PUSH_HOSTS.test(u.hostname) } catch { return false } }
export async function pushSubscribe(env, uid, body) {
  const ep = body && body.endpoint, k = body && body.keys || {};
  if (typeof ep !== 'string' || !/^https:\/\/[^\s]{10,900}$/.test(ep) || !pushHostOk(ep) || typeof k.p256dh !== 'string' || typeof k.auth !== 'string'
    || k.p256dh.length > 200 || k.auth.length > 100) return { error: 'BAD' };
  await env.DB.prepare('INSERT INTO push_subs(uid,endpoint,p256dh,auth,updated) VALUES(?,?,?,?,?) ON CONFLICT(uid) DO UPDATE SET endpoint=excluded.endpoint,p256dh=excluded.p256dh,auth=excluded.auth,updated=excluded.updated')
    .bind(uid, ep, k.p256dh, k.auth, Date.now()).run();
  return { ok: true };
}
export async function pushOff(env, uid) {
  await env.DB.batch([
    env.DB.prepare('DELETE FROM push_subs WHERE uid=?').bind(uid),
    env.DB.prepare('DELETE FROM reminders WHERE uid=?').bind(uid),
  ]);
  return { ok: true };
}
// расписание целиком заменяет прежнее: приложение присылает его заново после каждой правки графика
export async function pushSchedule(env, uid, body) {
  const now = Date.now(), items = Array.isArray(body && body.items) ? body.items : null;
  if (!items || items.length > MAX_ITEMS) return { error: 'BAD' };
  const seen = new Set(), rows = [];
  for (const it of items) {
    const at = Math.round(+it.at);
    if (!(at > now && at < now + MAX_AHEAD) || seen.has(at)) continue;
    const title = str(it.title, 120), text = str(it.body, 240);
    if (!title) continue;
    seen.add(at); rows.push([at, title, text]);
  }
  await env.DB.batch([
    env.DB.prepare('DELETE FROM reminders WHERE uid=?').bind(uid),
    ...rows.map(([at, t, b]) => env.DB.prepare('INSERT INTO reminders(uid,at,title,body) VALUES(?,?,?,?)').bind(uid, at, t, b)),
  ]);
  return { ok: true, count: rows.length };
}
// раз в несколько минут (Cron Trigger): отправить подошедшие напоминания
export async function sendDue(env, isActive) {
  const now = Date.now();
  const { results } = await env.DB.prepare('SELECT r.uid,r.at,r.title,r.body,s.endpoint,s.p256dh,s.auth FROM reminders r JOIN push_subs s ON s.uid=r.uid WHERE r.at<=? ORDER BY r.at LIMIT 200').bind(now).all();
  const done = [], gone = new Set(), active = new Map();
  let sent = 0;
  for (const r of results || []) {
    done.push(env.DB.prepare('DELETE FROM reminders WHERE uid=? AND at=?').bind(r.uid, r.at));
    if (r.at < now - STALE || gone.has(r.uid)) continue;                          // давно просроченное (сервер стоял) не шлём
    if (!active.has(r.uid)) active.set(r.uid, await isActive(r.uid));
    if (!active.get(r.uid)) continue;                                            // подписка закончилась — напоминаний нет
    if (!pushHostOk(r.endpoint)) { gone.add(r.uid); done.push(env.DB.prepare('DELETE FROM push_subs WHERE uid=?').bind(r.uid)); continue }
    try {
      const st = await sendPush(r, { title: r.title, body: r.body, tag: 'rem-' + r.at }, env);
      if (st === 404 || st === 410) { gone.add(r.uid); done.push(env.DB.prepare('DELETE FROM push_subs WHERE uid=?').bind(r.uid)); }
      else if (st < 300) sent++;
      else console.error('push', st);
    } catch (e) { console.error('push', e && e.message); }
  }
  done.push(env.DB.prepare('DELETE FROM reminders WHERE at<=? AND uid NOT IN (SELECT uid FROM push_subs)').bind(now));
  await env.DB.batch(done);
  return { due: (results || []).length, sent };
}

// удаление аккаунта: всё, что есть о пользователе в базе
export async function wipeUser(env, uid) {
  await env.DB.batch([
    env.DB.prepare('DELETE FROM push_subs WHERE uid=?').bind(uid),
    env.DB.prepare('DELETE FROM reminders WHERE uid=?').bind(uid),
    env.DB.prepare('DELETE FROM shares WHERE uid=?').bind(uid),
  ]);
}

/* ---------- общий график ---------- */
const newCode = () => { const a = 'abcdefghijkmnpqrstuvwxyz23456789', r = crypto.getRandomValues(new Uint8Array(10)); return Array.from(r, x => a[x % a.length]).join(''); };
// публикует график пользователя (тот же формат, что и ссылка «Поделиться»): код постоянный, данные обновляются
export async function sharePublish(env, uid, body) {
  const data = body && body.data;
  const json = JSON.stringify(data || null);
  if (!data || data.v !== 1 || !Array.isArray(data.t) || !Array.isArray(data.d) || json.length > MAX_SHARE) return { error: 'BAD' };
  const row = await env.DB.prepare('SELECT code FROM shares WHERE uid=?').bind(uid).first();
  const code = row ? row.code : newCode();
  await env.DB.prepare('INSERT INTO shares(uid,code,data,updated) VALUES(?,?,?,?) ON CONFLICT(uid) DO UPDATE SET data=excluded.data,updated=excluded.updated')
    .bind(uid, code, json, Date.now()).run();
  return { code };
}
export async function shareOff(env, uid) {
  await env.DB.prepare('DELETE FROM shares WHERE uid=?').bind(uid).run();
  return { ok: true };
}
// чтение по коду: открыто всем, у кого есть код, — так же, как ссылка с графиком
export async function shareGet(env, code) {
  if (!/^[a-z0-9]{10}$/.test(code)) return null;
  const row = await env.DB.prepare('SELECT data,updated FROM shares WHERE code=?').bind(code).first();
  return row ? { data: JSON.parse(row.data), updated: row.updated } : null;
}
