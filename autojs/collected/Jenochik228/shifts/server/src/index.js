// Мои смены: сервер разбора расчётных листов (Cloudflare Worker).
// Приложение присылает фото листов, сервер проверяет вход, подписку и лимит, отдаёт фото нейросети и возвращает её ответ.
// Ключ нейросети живёт только здесь. Фото нигде не сохраняются: они есть лишь в памяти на время одного запроса.
import Anthropic from '@anthropic-ai/sdk';
import { PROMPT } from './prompt.js';
import { pushSubscribe, pushOff, pushSchedule, sendDue, sharePublish, shareOff, shareGet, wipeUser } from './social.js';

// первая настройка — самая точная модель и три листа; поднастройка — дешёвая модель и один лист
const MODELS = { setup: 'claude-opus-5-5', tune: 'claude-haiku-4-5' };
const NEED = { setup: 3, tune: 1, explain: 1 };   // при смене работы настройка принимает от 1 до 3 листов: за три месяца на новом месте их ещё может не быть
const TYPES = ['image/jpeg', 'image/png', 'image/webp'];
const MAX_B64 = 4_500_000;   // около 3,3 МБ на фото: приложение сжимает сильнее, это защита от чужих запросов

const setupNote = n => `ADDITIONAL RULES FOR THIS REQUEST: you are given exactly ${n} payslip${n > 1 ? 's, and they should be for ' + n + ' different months' : ''}.
- Add one more key to the JSON: "slipMonths": [${Array(n).fill('"YYYY-MM"').join(', ')}], the month of each attached payslip in the order of the images. Read each month from the payslip itself.
- All other numbers come from the NEWEST payslip, as described above.
- For every item in "bonuses" add "recurring": true if a bonus with the same name is also printed on at least one of the other payslips, otherwise "recurring": false.`;
// «Почему не совпало»: лист за месяц сравнивается с расчётом приложения, ответ — короткими строками на языке пользователя
const LANG_NAMES = { ru: 'Russian', uk: 'Ukrainian', sk: 'Slovak', cs: 'Czech', pl: 'Polish', de: 'German', hu: 'Hungarian', en: 'English' };
const explainPrompt = (lang, calc) => `You are checking a Slovak payslip ("výplatná páska") against what a shift-calendar app expected for the same month. The app's expected calculation is the JSON below (amounts in EUR, hours in hours); "actualNet" is the net pay the user read from this payslip.
Compare the payslip with the expected calculation line by line: base pay and hours, night / Saturday / Sunday / holiday premiums, overtime, vacation, paragraf, sick pay, bonuses, gross pay, each employee contribution, tax and net pay.
Reply in ${LANG_NAMES[lang]} with at most 6 short lines of plain text: no markdown, no headings, no greeting. Each line: what differs, the amount on the payslip and the expected amount, and the most likely reason (for example hours missing on the payslip, a shift not marked in the calendar, a different premium rate, a one-off bonus). Start with the biggest difference. If a number on the photo is unreadable, say so instead of guessing. If everything matches, say so in one line.
Expected calculation: ${JSON.stringify(calc)}`;
const TUNE_NOTE = `ADDITIONAL RULES FOR THIS REQUEST: you are given ONE payslip photo. If a number is blurred, cut off or otherwise unreadable, use null for it instead of guessing.`;

// Из браузера запросы принимаются только со своего сайта (и с локальной разработки): чужая страница не сможет обращаться к серверу от имени
// вошедшего пользователя. Приложения на телефоне заголовок Origin не присылают — им CORS не нужен.
const ORIGINS = /^(https:\/\/shifts\.jenochik-shifts\.workers\.dev|http:\/\/(localhost|127\.0\.0\.1)(:\d+)?)$/;
let CORS = {};
const corsFor = req => {
  const o = req.headers.get('Origin') || '';
  return {
    ...(ORIGINS.test(o) ? { 'Access-Control-Allow-Origin': o } : {}),
    'Vary': 'Origin',
    'Access-Control-Allow-Headers': 'Authorization, Content-Type, X-Admin-Key',
    'Access-Control-Allow-Methods': 'GET, POST, OPTIONS',
    'Access-Control-Max-Age': '86400',
  };
};
// ответы не кэшируются и не «угадываются» браузером как другой тип
const SAFE = { 'Content-Type': 'application/json', 'Cache-Control': 'no-store', 'X-Content-Type-Options': 'nosniff', 'Referrer-Policy': 'no-referrer' };
const json = (body, status = 200) => new Response(JSON.stringify(body), { status, headers: { ...SAFE, ...CORS } });
const MAX_BODY = 16_000_000;   // три фото по ~4,5 МБ в base64 и запас; всё, что больше, не читаем вовсе
class Fail extends Error {
  constructor(code, status, extra) { super(code); this.code = code; this.status = status; this.extra = extra; }
}

// кто прислал запрос: пропуск из приложения проверяет сам Firebase
async function userId(req, env) {
  const m = /^Bearer (.+)$/.exec(req.headers.get('Authorization') || '');
  if (!m) throw new Fail('AUTH', 401);
  const r = await fetch(`https://identitytoolkit.googleapis.com/v1/accounts:lookup?key=${env.FIREBASE_API_KEY}`, {
    method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify({ idToken: m[1] }),
  });
  if (!r.ok) throw new Fail('AUTH', 401);
  const j = await r.json();
  const uid = j.users && j.users[0] && j.users[0].localId;
  if (!uid) throw new Fail('AUTH', 401);
  return uid;
}

/* ---------- подписка и счётчики ---------- */
// sub:{uid} = {until}            — до какого времени оплачено
// use:{uid} = {until,setup,tune,job,fail,done} — что потрачено в этом оплаченном периоде:
//   setup — удачные настройки, tune — поднастройки, job — смены работы, fail — настройки, не засчитанные из-за месяцев;
//   done — первая настройка когда-либо удалась (переживает продление)
// Тарифы: пробный месяц (один раз на аккаунт) и подписка на 3 месяца. Лимиты — на один оплаченный период.
// В пробном месяце смены работы нет: первая настройка там же, и менять её через пару недель незачем.
const PLANS = {
  trial: env => ({ days: +env.TRIAL_DAYS || 30, tune: +env.TRIAL_TUNES || 1, job: 0, explain: +env.TRIAL_EXPLAIN || 1 }),
  quarter: env => ({ days: +env.QUARTER_DAYS || 91, tune: +env.QUARTER_TUNES || 3, job: +env.JOB_LIMIT || 1, explain: +env.QUARTER_EXPLAIN || 3 }),
};
const planOf = sub => sub.plan === 'trial' ? 'trial' : 'quarter';   // старые записи без тарифа считаются трёхмесячными
const limits = (env, sub) => ({ setup: +env.SETUP_LIMIT || 1, fail: +env.SETUP_TRIES || 3, ...PLANS[planOf(sub)](env) });
async function load(env, uid) {
  const sub = (await env.KV.get('sub:' + uid, 'json')) || { until: 0 };
  let use = (await env.KV.get('use:' + uid, 'json')) || {};
  if (use.until !== sub.until) use = { until: sub.until, setup: 0, tune: 0, job: 0, fail: 0, explain: 0, done: !!use.done };   // новый период — счётчики с нуля
  use.job = use.job || 0; use.fail = use.fail || 0; use.explain = use.explain || 0;
  return { sub, use };
}
const saveUse = (env, uid, use) => env.KV.put('use:' + uid, JSON.stringify(use));
function view(env, s) {
  const L = limits(env, s.sub), active = s.sub.until > Date.now();
  return {
    active, until: s.sub.until, done: !!s.use.done,
    plan: active ? planOf(s.sub) : null,
    trialUsed: !!(s.sub.trialUsed || s.sub.until),   // пробный месяц положен только тому, у кого подписки ещё не было
    // неудачные попытки (листы не за разные месяцы) настройку не тратят, но их число ограничено: каждая стоит денег
    setupLeft: active && !s.use.done && s.use.fail < L.fail ? Math.max(0, L.setup - s.use.setup) : 0,
    tuneLeft: active ? Math.max(0, L.tune - s.use.tune) : 0,
    explainLeft: active ? Math.max(0, L.explain - s.use.explain) : 0,
    jobLeft: active && s.use.done && s.use.fail < L.fail ? Math.max(0, L.job - s.use.job) : 0,
  };
}

/* ---------- нейросеть ---------- */
function ask(env, kind, images, extra) {
  const client = new Anthropic({ apiKey: env.ANTHROPIC_API_KEY });
  if (kind === 'explain') {
    const content = [{ type: 'image', source: { type: 'base64', media_type: images[0].type, data: images[0].data } }, { type: 'text', text: explainPrompt(extra.lang, extra.calc) }];
    return client.messages.create({ model: MODELS.tune, max_tokens: 1500, messages: [{ role: 'user', content }] });
  }
  const content = [
    ...images.map(i => ({ type: 'image', source: { type: 'base64', media_type: i.type, data: i.data } })),
    { type: 'text', text: PROMPT + '\n\n' + (kind === 'setup' ? setupNote(images.length) : TUNE_NOTE) },
  ];
  if (kind === 'setup') {
    // fallbacks: если защитные фильтры модели отклонят запрос, тот же запрос сам уйдёт на запасную модель
    return client.beta.messages.create({
      model: MODELS.setup, max_tokens: 16000,
      betas: ['server-side-fallback-2026-07-01'], fallbacks: 'default',
      output_config: { effort: 'high' },
      messages: [{ role: 'user', content }],
    });
  }
  return client.messages.create({ model: MODELS.tune, max_tokens: 8000, messages: [{ role: 'user', content }] });
}
// месяцы листов из ответа: нужны, чтобы проверить «три разных месяца»
function slipMonths(text) {
  const a = text.indexOf('{'), b = text.lastIndexOf('}');
  if (a < 0 || b <= a) return [];
  try {
    const o = JSON.parse(text.slice(a, b + 1));
    return Array.isArray(o.slipMonths) ? o.slipMonths.filter(m => /^\d{4}-\d{2}$/.test(String(m))) : [];
  } catch { return []; }
}

async function analyze(req, env, uid) {
  let body;
  try { body = await req.json(); } catch { throw new Fail('BAD', 400); }
  const kind = body && body.kind, images = body && body.images;
  if (!NEED[kind]) throw new Fail('BAD', 400);
  // для «почему не совпало» нужен ещё расчёт приложения (небольшой JSON) и язык ответа
  const extra = kind === 'explain' ? { calc: body.calc, lang: LANG_NAMES[body.lang] ? body.lang : 'en' } : null;
  if (extra && (!extra.calc || typeof extra.calc !== 'object' || JSON.stringify(extra.calc).length > 6000)) throw new Fail('BAD', 400);
  const newJob = kind === 'setup' && body.newJob === true;
  if (!Array.isArray(images) || (newJob ? images.length < 1 || images.length > NEED.setup : images.length !== NEED[kind])
    || images.some(i => !i || !TYPES.includes(i.type) || typeof i.data !== 'string' || !i.data || i.data.length > MAX_B64)) throw new Fail('BAD', 400);

  const s = await load(env, uid), v = view(env, s);
  if (!v.active) throw new Fail('SUB', 402);
  if (kind === 'tune' && !v.done) throw new Fail('SETUP_FIRST', 409);
  if (newJob && !v.done) throw new Fail('SETUP_FIRST', 409);
  if (!(newJob ? v.jobLeft : kind === 'setup' ? v.setupLeft : kind === 'explain' ? v.explainLeft : v.tuneLeft)) throw new Fail('LIMIT', 429);

  // попытку списываем до запроса к нейросети и возвращаем, если запрос не состоялся не по вине пользователя
  const slot = newJob ? 'job' : kind;
  s.use[slot]++;
  await saveUse(env, uid, s.use);
  const refund = async () => { s.use[slot]--; await saveUse(env, uid, s.use); };

  let msg;
  try {
    msg = await ask(env, kind, images, extra);
  } catch (e) {
    await refund();
    console.error('anthropic', e instanceof Anthropic.APIError ? e.status : '', e && e.message);
    if (e instanceof Anthropic.BadRequestError) throw new Fail('AI_REQUEST', 400);
    if (e instanceof Anthropic.AuthenticationError || e instanceof Anthropic.PermissionDeniedError) throw new Fail('CONFIG', 500);
    if (e instanceof Anthropic.RateLimitError) throw new Fail('BUSY', 503);
    if (e instanceof Anthropic.APIError) throw new Fail('AI', 502);
    throw e;
  }
  console.log(JSON.stringify({ kind, newJob, images: images.length, model: msg.model, stop: msg.stop_reason, in: msg.usage.input_tokens, out: msg.usage.output_tokens }));
  if (msg.stop_reason === 'refusal') { await refund(); throw new Fail('REFUSED', 422); }
  const text = msg.content.filter(b => b.type === 'text').map(b => b.text).join('');
  if (!text || msg.stop_reason === 'max_tokens') { await refund(); throw new Fail('AI', 502); }

  if (kind === 'setup') {
    const months = slipMonths(text);
    // листы не за разные месяцы: настройка не засчитана и остаётся доступной, но неудачная попытка записана — их число ограничено
    if (new Set(months).size < images.length) {
      s.use[slot]--; s.use.fail++;
      await saveUse(env, uid, s.use);
      throw new Fail('MONTHS', 422, { months, ...view(env, s) });
    }
    s.use.done = true;
    if (newJob) s.use.tune = 0;   // новая работа — поднастройки с нуля: по одному-двум листам картина неполная
    await saveUse(env, uid, s.use);
  }
  return json({ text, ...view(env, s) });
}

// Пароль администратора сравнивается по отпечаткам за одинаковое время: по скорости ответа его нельзя подбирать по одной букве.
// Пароль короче 8 знаков не принимается вовсе (надёжный — от 16).
async function adminOnly(req, env) {
  const got = req.headers.get('X-Admin-Key') || '', want = env.ADMIN_KEY || '';
  if (want.length < 8 || !got) throw new Fail('AUTH', 401);
  const h = async s => new Uint8Array(await crypto.subtle.digest('SHA-256', new TextEncoder().encode(s)));
  const [a, b] = await Promise.all([h(got), h(want)]);
  let diff = 0; for (let i = 0; i < a.length; i++) diff |= a[i] ^ b[i];
  if (diff) throw new Fail('AUTH', 401);
}
// выдать или продлить подписку; сейчас вызывается вручную, позже — платёжным сервисом после оплаты
async function grant(req, env) {
  await adminOnly(req, env);
  let body;
  try { body = await req.json(); } catch { throw new Fail('BAD', 400); }
  // plan: "trial" — пробный месяц, "quarter" — 3 месяца; days — особый срок вручную (с лимитами трёхмесячной)
  const uid = body && typeof body.uid === 'string' ? body.uid.trim() : '';
  const plan = body && body.plan, days = plan ? (PLANS[plan] ? PLANS[plan](env).days : 0) : +(body && body.days);
  if (!/^[A-Za-z0-9_-]{6,128}$/.test(uid) || !(days > 0 && days <= 3660)) throw new Fail('BAD', 400);
  const cur = (await env.KV.get('sub:' + uid, 'json')) || { until: 0 };
  if (plan === 'trial' && (cur.trialUsed || cur.until)) throw new Fail('TRIAL_USED', 409);
  const until = Math.max(cur.until, Date.now()) + Math.round(days * 864e5);
  const next = { until, plan: plan === 'trial' ? 'trial' : 'quarter', trialUsed: true };
  await env.KV.put('sub:' + uid, JSON.stringify(next));
  return json({ uid, plan: next.plan, until, untilText: new Date(until).toISOString() });
}

// поставить точную дату окончания ("2027-01-31", конец этого дня по UTC) или отключить подписку ("until": 0);
// тариф можно сменить полем plan, иначе остаётся прежний. Отметка о пробном месяце сохраняется всегда.
async function setSub(req, env) {
  await adminOnly(req, env);
  let body;
  try { body = await req.json(); } catch { throw new Fail('BAD', 400); }
  const uid = body && typeof body.uid === 'string' ? body.uid.trim() : '';
  const off = body && (body.until === 0 || body.until === '0');
  const m = !off && /^(\d{4})-(\d{2})-(\d{2})$/.exec(String(body && body.until || ''));
  if (!/^[A-Za-z0-9_-]{6,128}$/.test(uid) || (!off && !m) || (body.plan !== undefined && !PLANS[body.plan])) throw new Fail('BAD', 400);
  const until = off ? 0 : Date.UTC(+m[1], +m[2] - 1, +m[3], 23, 59, 59);
  if (!off && !(until > 0)) throw new Fail('BAD', 400);
  const cur = (await env.KV.get('sub:' + uid, 'json')) || {};
  const next = { until, plan: body.plan || planOf(cur), trialUsed: true };
  await env.KV.put('sub:' + uid, JSON.stringify(next));
  return json({ uid, plan: next.plan, until, untilText: until ? new Date(until).toISOString() : 'off' });
}

// платные действия напоминаний и общего графика: вход + активная подписка
async function paidUser(req, env) {
  const uid = await userId(req, env);
  const s = await load(env, uid);
  if (!(s.sub.until > Date.now())) throw new Fail('SUB', 402);
  return uid;
}
const bodyOf = async req => { try { return await req.json(); } catch { throw new Fail('BAD', 400); } };
// Удаление аккаунта: стираем всё, что сервер знает о пользователе (подписка, счётчики, напоминания, общий график).
// Сами смены и вход удаляет приложение в Firebase; после этого запрос повторить уже нельзя — пропуск перестаёт действовать.
async function deleteAccount(env, uid) {
  await wipeUser(env, uid);
  await Promise.all([env.KV.delete('sub:' + uid), env.KV.delete('use:' + uid)]);
  console.log(JSON.stringify({ account: 'deleted' }));
  return json({ ok: true });
}
const answer = r => r && r.error ? json(r, 400) : json(r);

export default {
  async fetch(req, env) {
    CORS = corsFor(req);
    if (req.method === 'OPTIONS') return new Response(null, { status: 204, headers: CORS });
    const { pathname } = new URL(req.url);
    try {
      if (+req.headers.get('Content-Length') > MAX_BODY) throw new Fail('BIG', 413);
      if (req.method === 'POST' && pathname === '/account/delete') return await deleteAccount(env, await userId(req, env));
      if (req.method === 'POST' && pathname === '/admin/grant') return await grant(req, env);
      if (req.method === 'POST' && pathname === '/admin/set') return await setSub(req, env);
      if (req.method === 'GET' && pathname === '/me') return json(view(env, await load(env, await userId(req, env))));
      if (req.method === 'POST' && pathname === '/analyze') return await analyze(req, env, await userId(req, env));
      // напоминания при закрытом приложении
      if (req.method === 'GET' && pathname === '/push/key') return json({ key: env.VAPID_PUBLIC || '' });
      if (req.method === 'POST' && pathname === '/push/sub') return answer(await pushSubscribe(env, await paidUser(req, env), await bodyOf(req)));
      if (req.method === 'POST' && pathname === '/push/schedule') return answer(await pushSchedule(env, await paidUser(req, env), await bodyOf(req)));
      if (req.method === 'POST' && pathname === '/push/off') return json(await pushOff(env, await userId(req, env)));
      // общий график с коллегами
      if (req.method === 'POST' && pathname === '/share') return answer(await sharePublish(env, await paidUser(req, env), await bodyOf(req)));
      if (req.method === 'POST' && pathname === '/share/off') return json(await shareOff(env, await userId(req, env)));
      if (req.method === 'GET' && pathname.startsWith('/share/')) { const r = await shareGet(env, pathname.slice(7)); return r ? json(r) : json({ error: 'NOT_FOUND' }, 404); }
      return json({ error: 'NOT_FOUND' }, 404);
    } catch (e) {
      if (e instanceof Fail) return json({ error: e.code, ...e.extra }, e.status);
      console.error('unexpected', e && e.message);
      return json({ error: 'SERVER' }, 500);
    }
  },
  // Cron Trigger: раз в 5 минут отправляем подошедшие напоминания (только тем, у кого подписка ещё активна)
  async scheduled(event, env, ctx) {
    const r = await sendDue(env, async uid => (await load(env, uid)).sub.until > Date.now());
    if (r.due) console.log(JSON.stringify({ cron: 'reminders', ...r }));
  },
};
