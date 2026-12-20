'use strict';
/* Ведущий мафии — интерфейс */
const $ = s => document.querySelector(s);
const esc = s => String(s ?? '').replace(/[&<>"']/g, c => ({ '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;' }[c]));
const uid = () => Date.now().toString(36) + Math.random().toString(36).slice(2, 7);
const clamp = (x, a, b) => Math.max(a, Math.min(b, x));
// Картинки в выкладке лежат под другими именами: сборка подставляет сюда таблицу соответствия
const ASSETS = {};
const asset = p => ASSETS[p] || p;
// Версия сборки: сборка подставляет дату и время выкладки
const BUILD = 'исходник';
// Состояние публикации для зрителей — видно на главном экране, чтобы сразу понять, доходят ли данные
function pubLine() {
  if (typeof Cloud === 'undefined' || !Cloud.user) return D.cloud && D.cloud.email ? '<span class="st-warn">Облако: войдите в настройках</span>' : '';
  if (typeof Sync !== 'undefined' && Sync.state !== 'ok') return `<span class="${['error', 'waiting'].includes(Sync.state) ? 'st-warn' : ''}">${esc(syncText())}</span>`;
  if (!D.cloud || !D.cloud.space || D.cloud.on === false) return 'Синхронизировано';
  return 'Зрители: ' + esc(cloudStatusText()).replace(/^О/, 'о');
}
const fmtT = sec => { sec = Math.max(0, Math.ceil(sec)); return Math.floor(sec / 60) + ':' + String(sec % 60).padStart(2, '0'); };
const fmtDate = ts => new Date(ts).toLocaleDateString('ru-RU', { day: 'numeric', month: 'long', year: 'numeric' });
const pts = x => (Math.round(x * 100) / 100).toString().replace('.', ',');
const WIN_TEXT = { civ: 'Победа мирных', maf: 'Победа мафии', third: 'Победа третьей стороны', none: 'Без победителя',
  'civ+maf': 'Победа мирных и мафии', 'civ+third': 'Победа мирных и третьей стороны', 'maf+third': 'Победа мафии и третьей стороны' };
// Класс цвета итога: при совместной победе — общий
const winCls = w => (w ? 'win-' + (String(w).includes('+') ? 'mix' : w) : '');
const TEAM_WORD = { civ: 'мирных', maf: 'мафии', third: 'третьей стороны' };

/* ---------- хранилище ---------- */
const DB = {
  db: null,
  open() {
    return new Promise((res, rej) => {
      const r = indexedDB.open('mafia-host', 1);
      r.onupgradeneeded = () => r.result.createObjectStore('kv');
      r.onsuccess = () => { this.db = r.result; res(); };
      r.onerror = () => rej(r.error);
    });
  },
  // ошибки чтения и записи не глотаются: иначе приложение решит, что всё сохранено, или начнёт с пустых данных поверх настоящих
  get(k) { return new Promise((res, rej) => { const t = this.db.transaction('kv').objectStore('kv').get(k); t.onsuccess = () => res(t.result); t.onerror = () => rej(t.error); }); },
  set(k, v) { return new Promise((res, rej) => { const t = this.db.transaction('kv', 'readwrite'); t.objectStore('kv').put(v, k); t.oncomplete = () => res(); t.onerror = () => rej(t.error); t.onabort = () => rej(t.error || new Error('abort')); }); },
};
let D = null, saveT = null;
function save() { if (typeof GUEST !== 'undefined' && GUEST) return; U.dver = (U.dver || 0) + 1; clearTimeout(saveT); saveT = setTimeout(flush, 250); if (typeof schedulePush === 'function' && !VIEW) schedulePush(); }
// Запись на телефон; результат виден всегда: «Сохранено 12:41» или тревожная плашка с призывом сохранить копию
function flush() {
  clearTimeout(saveT); if (!D || GUEST) return Promise.resolve();
  return DB.set('data', D).then(() => { const was = U.saveErr; U.savedAt = Date.now(); U.saveErr = null; if (was) render(); else paintSave(); })
    .catch(e => { const was = U.saveErr; U.saveErr = (e && e.name) || 'error'; if (!was) render(); else paintSave(); });
}
const saveText = () => (U.saveErr ? 'Не удалось сохранить на телефоне' : U.savedAt ? 'Сохранено ' + new Date(U.savedAt).toLocaleTimeString('ru-RU', { hour: '2-digit', minute: '2-digit' }) : '');
function paintSave() { const el = document.getElementById('saveStatus'); if (el) el.textContent = saveText(); }
function saveBanner() {
  if (!U.saveErr) return '';
  return `<div class="banner danger"><span class="grow">${U.saveErr === 'open' ? 'Хранилище телефона недоступно: данные не сохраняются.' : 'Не удалось сохранить на телефоне.'} Сохраните копию, чтобы не потерять партии${typeof Sync !== 'undefined' && Sync.ready ? ' (в облаке клуба данные есть)' : ''}</span><button class="btn sm" data-a="exportData">Сохранить копию</button></div>`;
}
function freshData() { return { v: 3, mode: 'village', modes: { village: {}, city: {}, sport: {} }, ui: { secret: true, roleIcons: true, sound: true, theme: 'classic', custom: { shape: null, font: null } }, players: {}, evenings: {}, games: {}, curEvening: null, curGame: null }; }
function migrate(d) {
  d = Object.assign(freshData(), d);
  // у каждого телефона свой код: по нему синхронизация отличает свои правки от чужих
  if (!d.device) d.device = Math.random().toString(36).slice(2) + Date.now().toString(36);
  d.ui = Object.assign({ secret: true, shape: 'round', font: 'normal', roleIcons: true, sound: true }, d.ui);
  if (d.ui.showRoles !== undefined) { d.ui.secret = d.ui.showRoles; delete d.ui.showRoles; }
  if (!d.v || d.v < 2) { if (d.settings) delete d.settings.scoring; d.v = 2; }
  if (d.v < 3) { d.modes = Object.assign({ village: {}, city: {}, sport: {} }, d.modes); if (d.settings) { d.modes.village = d.settings; delete d.settings; } d.mode = d.mode || 'village'; d.v = 3; }
  // темы: прежние «угловатая + пиксельная» — это тема «Майнкрафт», остальное — ручные настройки поверх темы
  if (!d.ui.theme) d.ui.theme = 'classic';
  if (!d.ui.custom) {
    d.ui.custom = { shape: null, font: null };
    if (d.ui.shape === 'square' && d.ui.font === 'pixel' && d.ui.theme === 'classic') d.ui.theme = 'craft';
    else { if (d.ui.shape === 'square') d.ui.custom.shape = 'square'; if (d.ui.font === 'pixel') d.ui.custom.font = 'pixel'; }
  }
  for (const p of Object.values(d.players)) if (p.photo && !p.photoSrc) p.photoSrc = p.photo;
  return d;
}

/* ---------- состояние интерфейса ---------- */
const U = { tab: 'game', viewIdx: null, sheet: null, undo: [], evView: null, jGame: null, vOpen: null, search: '', crop: null,
  T: { key: null, total: 60, left: 60, running: false, endAt: 0, warned: false } };
// Правила по режимам мафии: у каждой партии свой режим, настройки хранятся отдельно для каждого режима
const MODE_IDS = ['village', 'city', 'sport'];
const modeOf = g => (g && g.mode) || 'village';
const modeStore = m => (D.modes[m] = D.modes[m] || {});
function gsMode(m) { return L.mergeSettings(modeStore(m), m); }
function gs(g) { return gsMode(modeOf(g)); }
// Партия, к которой сразу применяются настройки: текущая, ещё не завершённая и ведётся с этого телефона
const liveGame = () => { const g = game(); return g && g.status !== 'finished' && (typeof canEditGame !== 'function' || canEditGame(g)) ? g : null; };
// Контекст экрана: в настройках — режим текущей партии (если её ведут здесь), иначе режим новых партий; в партии — режим этой партии
const curMode = () => { if (U.tab === 'set') { const g = liveGame(); return g ? modeOf(g) : D.mode; } return game() ? modeOf(game()) : D.mode; };
const ST = () => gsMode(curMode());
const evening = () => D.evenings[D.curEvening];
const game = () => D.games[D.curGame] || null;
function ensureEvening() {
  if (D.curEvening && D.evenings[D.curEvening]) return;
  const id = uid(), now = Date.now();
  D.evenings[id] = { id, title: 'Вечер ' + new Date(now).toLocaleDateString('ru-RU', { day: 'numeric', month: 'long' }), created: now, games: [], owner: (typeof Cloud !== 'undefined' && Cloud.user && Cloud.user.uid) || undefined };
  D.curEvening = id; D.curGame = null;
}
const eveningGames = ev => ev.games.map(id => D.games[id]).filter(Boolean);
// Партия без ведущего, пока идёт, «слепая»: телефон за столом держит игрок, поэтому роли и ночные ходы не видны нигде
const isBlind = g => !!(g && g.auto && g.status !== 'finished');
const SEC = () => D.ui.secret && !isBlind(game());

/* ---------- игроки ---------- */
function nick(g, pid) { const p = D.players[pid]; if (p) return p.nick; const x = g && g.players.find(q => q.pid === pid); return x ? x.nick || '?' : '?'; }
function gp(g, pid) { return g.players.find(p => p.pid === pid); }
function plH(g, pid) { const p = gp(g, pid); return `<span class="pl"><span class="n">${p ? p.seat : '?'}</span><span class="k">${esc(nick(g, pid))}</span></span>`; }
function plT(g, pid) { const p = gp(g, pid); return (p ? p.seat : '?') + ' ' + nick(g, pid); }
// Свои названия ролей режима: у ведущего — из настроек, у зрителя — из опубликованного; режим — того, что на экране
const roleNamesOf = mode => (typeof VIEW !== 'undefined' && VIEW ? ((V.index || {}).roleNames || {})[mode] : gsMode(mode).roleNames) || {};
const ctxMode = () => (typeof VIEW !== 'undefined' && VIEW ? V.mode || 'village' : curMode());
const customName = (r, mode) => roleNamesOf(mode || ctxMode())[r] || null;
const roleName = (r, mode) => customName(r, mode) || (L.ROLES[r] || L.ROLES.civ).name;
const stepNames = g => r => customName(r, modeOf(g));
const ROLE_ICON = { mafia: 'mafia', don: 'don', lawyer_m: 'lawyer_m', lawyer_c: 'lawyer_c', civ: 'civ', sheriff: 'sheriff', journalist: 'journalist', bartender: 'bartender', magician_c: 'magician', magician_m: 'magician', doctor: 'doctor', bodyguard: 'bodyguard', chemist: 'chemist', avenger: 'avenger', maniac: 'maniac', stalker: 'stalker', alchemist: 'alchemist', clown: 'clown' };
const roleIconOn = () => D.ui.roleIcons !== false;
const roleAsset = r => `icons/roles/${ROLE_ICON[r]}.png`;
const roleIco = r => roleIconOn() && ROLE_ICON[r] ? `<img class="ri" src="${asset(roleAsset(r))}" alt="">` : '';
const roleH = r => `${esc(roleName(r))}${roleIco(r)}`;
const teamCls = r => 'team-' + L.teamOf(r);
const bySeat = (g, pids) => pids.slice().sort((a, b) => (gp(g, a) || {}).seat - (gp(g, b) || {}).seat);
function avatar(pid, big) {
  const p = D.players[pid];
  const inner = p && p.photo ? `<img src="${esc(p.photo)}" alt="">` : esc((p ? p.nick : '?').slice(0, 1).toUpperCase());
  return `<span class="avatar${big ? ' big' : ''}">${inner}</span>`;
}
function newPlayer(nickName) {
  const id = 'p' + uid();
  D.players[id] = { id, nick: nickName.trim(), photo: null, photoSrc: null, crop: null, favRole: null, note: '', created: Date.now() };
  return id;
}
// Ник должен быть уникальным среди игроков
function nickTaken(n, exceptPid) { const k = normNick(n); return Object.values(D.players).find(p => p.id !== exceptPid && normNick(p.nick) === k) || null; }
// Смена ника с историей прежних ников
function renamePlayer(pid, n, by) {
  n = n.trim(); if (!n) return;
  const P = D.players[pid];
  if (P && P.nick !== n) { P.nicks = (P.nicks || []).concat([{ nick: P.nick, until: Date.now(), by: by || 'host' }]); P.nick = n; }
  for (const g of Object.values(D.games)) for (const p of g.players) if (p.pid === pid) p.nick = n;
}

/* ---------- мутации и отмена ---------- */
function mutG(fn, g) {
  g = g || game(); if (!g) return;
  if (typeof canEditGame === 'function' && !canEditGame(g)) { toast(`Это партия ведущего ${ownerEmail(g.owner)}: менять её может он или админ`); return; }
  const before = JSON.stringify(g); let candidate;
  try { fn(g); candidate = JSON.parse(JSON.stringify(g)); if (candidate.status !== 'finished' && !candidate.driver) { candidate.driver = D.device; candidate.driverName = deviceName(); } }
  finally { Object.keys(g).forEach(k => delete g[k]); Object.assign(g, JSON.parse(before)); }
  const commit = () => {
    if (D.games[g.id] !== g || JSON.stringify(g) !== before) { toast('Партия изменилась после просмотра. Откройте исправление заново.'); return; }
    U.undo.push({ gid: g.id, json: before }); if (U.undo.length > 100) U.undo.shift();
    Object.keys(g).forEach(k => delete g[k]); Object.assign(g, candidate); g.updated = Date.now();
    if (typeof recordCorrection === 'function') recordCorrection(g, JSON.parse(before), candidate);
    save(); render();
  };
  if (needsReview(g, candidate)) { askReview(g, candidate, commit); return; }
  commit();
}
function mut(fn) { fn(); save(); render(); }
// Отменить можно только своё и только в партии, которую этот телефон сейчас может менять
// В партии без ведущего ночь не отменяется: отмена показала бы ход предыдущего игрока
function canUndo() { const u = U.undo[U.undo.length - 1], g = u && D.games[u.gid]; return !!g && canEditGame(g) && !(isBlind(g) && (g.phases[g.phases.length - 1] || {}).type === 'night'); }
function undo() {
  const u = U.undo[U.undo.length - 1], g = u && D.games[u.gid];
  if (!g) { U.undo.pop(); render(); return; }
  if (!canEditGame(g)) { toast('Эту партию сейчас меняет другой телефон или ведущий'); return; }
  if (!canUndo()) { toast('Ночью в партии без ведущего отмена недоступна'); return; }
  const candidate = JSON.parse(u.json);
  const commit = () => {
    U.undo.pop(); const before = JSON.parse(JSON.stringify(g));
    Object.keys(g).forEach(k => delete g[k]); Object.assign(g, candidate); g.updated = Date.now();
    if (D.curGame !== g.id) D.curGame = g.id;
    recordCorrection(g, before, candidate); save(); render(); toast('Действие отменено');
  };
  if (needsReview(g, candidate)) { askReview(g, candidate, commit); return; }
  commit();
}
let toastT;
function toast(msg, undoable) {
  let t = $('#toast'); if (!t) { t = document.createElement('div'); t.id = 'toast'; t.className = 'toast'; document.body.appendChild(t); }
  t.innerHTML = `<span>${esc(msg)}</span>${undoable ? '<button data-a="undo">Отменить</button>' : ''}`;
  t.classList.remove('hidden'); clearTimeout(toastT); toastT = setTimeout(() => t.classList.add('hidden'), undoable ? 3200 : 1800);
}

/* ---------- иконки ---------- */
const I = {
  undo: '<svg viewBox="0 0 24 24"><path d="M9 14 4 9l5-5"/><path d="M4 9h10.5a5.5 5.5 0 0 1 0 11H11"/></svg>',
  eye: '<svg viewBox="0 0 24 24"><path d="M2 12s3.5-7 10-7 10 7 10 7-3.5 7-10 7S2 12 2 12Z"/><circle cx="12" cy="12" r="3"/></svg>',
  eyeoff: '<svg viewBox="0 0 24 24"><path d="M10.7 5.1A10 10 0 0 1 12 5c6.5 0 10 7 10 7a17 17 0 0 1-2.2 3.2M6.6 6.6A17 17 0 0 0 2 12s3.5 7 10 7a9.7 9.7 0 0 0 5.4-1.6M2 2l20 20"/><path d="M9.9 9.9a3 3 0 0 0 4.2 4.2"/></svg>',
  more: '<svg viewBox="0 0 24 24"><circle cx="5" cy="12" r="1.3"/><circle cx="12" cy="12" r="1.3"/><circle cx="19" cy="12" r="1.3"/></svg>',
  x: '<svg viewBox="0 0 24 24"><path d="M18 6 6 18M6 6l12 12"/></svg>',
  reset: '<svg viewBox="0 0 24 24"><path d="M3 12a9 9 0 1 0 3-6.7L3 8"/><path d="M3 3v5h5"/></svg>',
  game: '<svg viewBox="0 0 24 24"><path d="M4 18c0-3 3.6-5 8-5s8 2 8 5"/><path d="M6 10h12M8 10c0-3 1.8-6 4-6s4 3 4 6"/></svg>',
  log: '<svg viewBox="0 0 24 24"><path d="M8 6h12M8 12h12M8 18h12M4 6h.01M4 12h.01M4 18h.01"/></svg>',
  eve: '<svg viewBox="0 0 24 24"><path d="M8 21h8M12 17v4M7 4h10v5a5 5 0 0 1-10 0V4Z"/><path d="M17 5h3v2a3 3 0 0 1-3 3M7 5H4v2a3 3 0 0 0 3 3"/></svg>',
  ppl: '<svg viewBox="0 0 24 24"><circle cx="9" cy="8" r="3.5"/><path d="M2.5 20c0-3.6 2.9-6 6.5-6s6.5 2.4 6.5 6"/><path d="M16 4.5a3.5 3.5 0 0 1 0 7M18 14c2.2.6 3.5 2.8 3.5 6"/></svg>',
  set: '<svg viewBox="0 0 24 24"><path d="M4 7h10M18 7h2M4 17h4M12 17h8"/><circle cx="16" cy="7" r="2"/><circle cx="10" cy="17" r="2"/></svg>',
  up: '<svg viewBox="0 0 24 24"><path d="m6 15 6-6 6 6"/></svg>',
  down: '<svg viewBox="0 0 24 24"><path d="m6 9 6 6 6-6"/></svg>',
  left: '<svg viewBox="0 0 24 24"><path d="m15 6-6 6 6 6"/></svg>',
  right: '<svg viewBox="0 0 24 24"><path d="m9 6 6 6-6 6"/></svg>',
};

/* ---------- таймер ---------- */
let tickI = null, audioCtx = null;
const soundOn = () => D.ui.sound !== false;
// Переключатели интерфейса: звук и иконки ролей по умолчанию включены, остальные выключены
const uiOn = k => (k === 'sound' || k === 'roleIcons') ? D.ui[k] !== false : !!D.ui[k];
function beep(freq, dur) {
  if (!soundOn()) return;
  try {
    audioCtx = audioCtx || new (window.AudioContext || window.webkitAudioContext)();
    const o = audioCtx.createOscillator(), g = audioCtx.createGain();
    o.frequency.value = freq; o.connect(g); g.connect(audioCtx.destination);
    g.gain.setValueAtTime(0.25, audioCtx.currentTime); g.gain.exponentialRampToValueAtTime(0.001, audioCtx.currentTime + dur);
    o.start(); o.stop(audioCtx.currentTime + dur);
  } catch (e) {}
}
// Озвучить фразу (партия без ведущего: «Город засыпает…»). Если голоса нет — только сигнал
function say(text) {
  if (!soundOn()) return;
  try { if (window.speechSynthesis) { const u = new SpeechSynthesisUtterance(text); u.lang = 'ru-RU'; speechSynthesis.cancel(); speechSynthesis.speak(u); return; } } catch (e) {}
  beep(660, 0.3);
}
function timerFor(key, total, sayAtEnd) {
  const T = U.T;
  if (T.key !== key) { timerStop(); Object.assign(T, { key, total, left: total, running: false, warned: false, say: sayAtEnd || '' }); }
  else if (!T.running && T.total !== total && T.left === T.total) { T.total = total; T.left = total; }
}
function timerStart() {
  const T = U.T; if (T.left <= 0) T.left = T.total;
  T.running = true; T.endAt = Date.now() + T.left * 1000;
  if (audioCtx && audioCtx.state === 'suspended') audioCtx.resume();
  clearInterval(tickI); tickI = setInterval(tick, 200); tick();
}
function timerStop() { const T = U.T; if (T.running) { T.left = Math.max(0, (T.endAt - Date.now()) / 1000); T.running = false; } clearInterval(tickI); tick(); }
function timerReset() { timerStop(); U.T.left = U.T.total; U.T.warned = false; tick(); }
function tick() {
  // раздумье Мстителя: когда время вышло — перерисовать, чтобы появилась кнопка случайного выбора
  for (const el of document.querySelectorAll('[data-avt]')) { const left = Math.ceil((+el.dataset.end - Date.now()) / 1000); if (left <= 0) { render(); break; } el.textContent = 'думает: ' + fmtT(left); }
  const T = U.T;
  if (T.running) {
    T.left = Math.max(0, (T.endAt - Date.now()) / 1000);
    if (T.left <= 10 && !T.warned && T.total > 15) { T.warned = true; beep(880, 0.15); }
    if (T.left <= 0) { T.running = false; clearInterval(tickI); beep(520, 0.7); if (navigator.vibrate) navigator.vibrate([300, 120, 300]); if (T.say) say(T.say); }
  }
  const el = $('#clk'); if (!el) return;
  const s = Math.ceil(T.left);
  el.querySelector('.t').textContent = Math.floor(s / 60) + ':' + String(s % 60).padStart(2, '0');
  el.querySelector('.h').textContent = T.running ? 'пауза' : (T.left < T.total && T.left > 0 ? 'дальше' : 'старт');
  el.classList.toggle('warn', T.left <= 10);
  el.classList.toggle('idle', !T.running);
  const pr = $('#prog'); if (pr) pr.style.width = (100 * T.left / T.total) + '%';
}
// Закреплённая панель говорящего: кто говорит, таймер, прогресс
// Длительность таймера из настроек; если таймер выключен в настройках режима — таймера нет
const timerOf = (st, k) => (st.timers.on === false ? 0 : st.timers[k]);
function speakerBar(g, o) {
  if (o.total) timerFor(o.key, o.total, o.say);
  return `<div class="spk">
    <div class="spk-l"><div class="kind">${esc(o.kind)}</div><div class="who">${o.p ? plH(g, o.p) : esc(o.who || '')}</div>${(o.flags || []).map(f => `<span class="flag">${esc(f)}</span>`).join('')}</div>
    ${o.total ? `<button class="ibtn" data-a="timerReset" aria-label="Сначала">${I.reset}</button><button class="clk idle" id="clk" data-a="timerToggle" aria-label="Таймер"><span class="t">0:00</span><span class="h"></span></button>` : ''}
    ${o.total ? '<div class="prog"><i id="prog"></i></div>' : ''}
  </div>`;
}
let wake = null;
async function keepAwake(on) {
  try {
    if (on && !wake && 'wakeLock' in navigator && document.visibilityState === 'visible') { wake = await navigator.wakeLock.request('screen'); wake.addEventListener('release', () => { wake = null; }); }
    if (!on && wake) { wake.release(); wake = null; }
  } catch (e) {}
}

/* ---------- строка игрока ---------- */
// cleared — фолы, которые снял Адвокат: остаются видны зачёркнутыми
function fdash(n, cleared) {
  if (!(n > 0) && !(cleared > 0)) return '';
  return `<span class="fd" aria-label="фолов: ${n}${cleared ? ', снято Адвокатом: ' + cleared : ''}">${cleared ? `<span class="fdx">${'<i></i>'.repeat(Math.min(cleared, 6))}</span>` : ''}${'<i></i>'.repeat(Math.min(n, 6))}</span>`;
}
function deathShort(g, d) { return `${d.cause === 'vote' ? 'изгнан' : L.REMOVAL.includes(d.cause) ? 'удалён' : 'выбыл'} ${d.when}${SEC() && !['vote', 'fouls', 'removed'].includes(d.cause) ? ': ' + deathLine(g, d) : ''}`; }
// Состояние стола, которое уже объявлено залу (ночные смерти видны только с утра)
function announcedAlive(g, idx, comp) {
  const ph = g.phases[idx], res = comp.phases[idx];
  if (ph.type === 'night' && ph.n > 0 && ph.stage !== 'report') {
    const ev = new Set((ph.events || []).filter(e => e.k === 'kill').map(e => e.p));
    return new Set(res.aliveStart.filter(p => !ev.has(p)));
  }
  return isLive(g, idx) ? comp.S.alive : new Set(res.aliveEnd);
}
function listHTML(g, comp, idx) {
  const ph = g.phases[idx], res = comp.phases[idx], S = comp.S, sec = SEC();
  const alive = announcedAlive(g, idx, comp);
  const dayN = ph.type === 'day' ? ph.n : ph.n + 1;
  let cur = null, curLast = false, nomBy = {};
  if (ph.type === 'day') {
    const items = dayItems(g, idx, comp); const it = items[clamp(ph.pos || 0, 0, items.length - 1)];
    if (it && it.p && (it.k === 'speech' || it.k === 'last')) { cur = it.p; if (it.k === 'last') curLast = true; }
    nomBy = res.nomBy || {};
  }
  const canFoul = g.status !== 'setup' && L.foulsOn(g);
  return `<div class="plist">${g.players.slice().sort((a, b) => a.seat - b.seat).map(p => {
    const on = alive.has(p.pid), f = S.fouls[p.pid] || 0, meta = [];
    if (sec) meta.push(`<span class="${teamCls(p.role)}">${roleH(p.role)}</span>`);
    if (!on && S.deaths[p.pid]) meta.push(esc(deathShort(g, S.deaths[p.pid])));
    if (on && nomBy[p.pid] !== undefined) meta.push(`<span class="st-nom">выставлен${nomBy[p.pid] === p.pid ? ' собой' : ' игроком ' + gp(g, nomBy[p.pid]).seat}</span>`);
    if (on && S.drunk[dayN] === p.pid) meta.push('<span class="st-warn">напоен</span>');
    if (on && S.silence[p.pid] === dayN) meta.push('<span class="st-warn">молчит</span>');
    if (on && sec && S.poison[p.pid] != null) meta.push('<span class="st-warn">отравлен</span>');
    return `<div class="prow${on ? '' : ' dead'}${cur === p.pid ? ' cur' : ''}${nickHl(p.pid)}">
      <button class="prow-m" data-a="playerSheet" data-p="${p.pid}"><span class="seatn">${p.seat}</span>
        <span class="pinfo"><span class="pnick"><span class="k">${esc(nick(g, p.pid))}</span>${L.foulsOn(g) ? fdash(f, S.foulsCleared[p.pid]) : ''}</span>${meta.length ? `<span class="pmeta">${meta.join('<span class="sepd"></span>')}</span>` : ''}</span></button>
      ${canFoul && (on || (curLast && cur === p.pid)) ? `<button class="foulbtn" data-a="foul" data-p="${p.pid}">+ фол</button>` : ''}${canFoul && !on && S.deaths[p.pid] ? `<button class="foulbtn revive" data-a="revive" data-p="${p.pid}">оживить</button>` : ''}
    </div>`;
  }).join('')}</div>`;
}

/* ---------- рендер ---------- */
// Темы задают цвета, форму и шрифт; форму и шрифт можно переопределить вручную
const THEMES = { classic: { name: 'Классика', shape: 'round', font: 'normal' }, xcity: { name: 'X-CITY', shape: 'round', font: 'narrow', hidden: true }, craft: { name: 'Майнкрафт', shape: 'square', font: 'pixel' } };
const themeId = () => (THEMES[D.ui.theme] ? D.ui.theme : 'classic');
const shapeEff = () => (D.ui.custom && D.ui.custom.shape) || THEMES[themeId()].shape;
const fontEff = () => (D.ui.custom && D.ui.custom.font) || THEMES[themeId()].font;
function applyTheme() {
  const r = document.documentElement;
  const th = themeId();
  Object.assign(C, PALETTES[th]);
  r.classList.toggle('th-xcity', th === 'xcity');
  r.classList.toggle('th-craft', th === 'craft');
  r.classList.toggle('nr', fontEff() === 'narrow');
  const meta = document.querySelector('meta[name=theme-color]'); if (meta) meta.content = C.bg;
  r.classList.toggle('sq', shapeEff() === 'square');
  r.classList.toggle('px', fontEff() === 'pixel');
}
const bar = (...btns) => btns.filter(Boolean).map(b => `<button class="btn ${b.cls || ''}" data-a="${b.a}"${b.v !== undefined ? ` data-v="${b.v}"` : ''}${b.k ? ` data-k="${b.k}"` : ''}${b.disabled ? ' disabled' : ''}>${esc(b.label)}</button>`).join('');
function gameBanner(g) {
  if (!g || typeof Sync === 'undefined') return '';
  if (drivenElsewhere(g)) {
    const r = Sync.remote['g:' + g.id], ago = r && r._at ? Math.max(0, Math.round((Date.now() - atMs(r._at)) / 60000)) : null;
    return `<div class="banner edit"><span class="grow">Партию ведёт ${esc(g.driverName || 'другой телефон')}${r && r._email ? ' · ' + esc(r._email) : ''}${ago != null ? `, последнее действие ${ago ? ago + ' мин назад' : 'только что'}` : ''}. Здесь только просмотр</span><button class="btn sm" data-a="takeDriverSheet">Вести здесь</button></div>`;
  }
  if (Sync.role && !canEditGame(g)) return `<div class="banner"><span class="grow">Партия ведущего ${esc(ownerEmail(g.owner))}: только просмотр</span></div>`;
  return '';
}
function render() {
  if (!D) return;
  if (VIEW) return renderViewer();
  if (EDIT) return renderEditor();
  if (ROOM) return renderRoom();
  applyTheme();
  const g = game();
  const comp = g && g.status !== 'setup' ? L.compute(g, gs(g)) : null;
  let v = { body: '', title: '', sub: '', phaseCls: '', bar: '' };
  if (U.tab === 'home') v = Object.assign(v, viewHome(g));
  else if (U.tab === 'game') { v = Object.assign(v, viewGame(g, comp)); v.body = gameBanner(g) + v.body + autoTail(g); }
  else if (U.tab === 'log') { v.title = 'Журнал'; v.sub = g ? 'Партия ' + g.num : ''; v.body = viewLog(); }
  else if (U.tab === 'eve') { v.title = 'Вечер'; v.body = viewEvening(); }
  else if (U.tab === 'ppl') { v.title = U.stat.prof ? 'Профиль' : 'Игроки'; v.sub = U.stat.view === 'rating' && !U.stat.prof ? periodLabel(U.stat.period) : ''; v.body = viewPlayers(); }
  else if (U.tab === 'set' && U.setView === 'month') { v.title = 'Итоги ' + PKIND[U.stat.pk || 'month'].of; v.body = '<button class="btn sm ghost" data-a="monthClose" style="margin-bottom:12px">‹ Настройки</button>' + viewMonth(); }
  else if (U.tab === 'set') { v.title = 'Настройки'; v.body = viewSettings(); }
  v.body = saveBanner() + attentionBanner() + v.body;
  document.body.className = (v.phaseCls || '') + (v.bar ? ' has-bar' : '');
  const inGame = U.tab === 'game' && g && g.status !== 'setup';
  $('#app').innerHTML = `
  <header class="top"><div class="ttl">${esc(v.title)}${v.sub ? `<small>${esc(v.sub)}</small>` : ''}</div>
    ${inGame && !isBlind(g) ? `<button class="ibtn${SEC() ? '' : ' off'}" data-a="toggleSecret" aria-label="${SEC() ? 'Скрыть' : 'Показать'} тайную информацию">${SEC() ? I.eye : I.eyeoff}</button>` : ''}
    ${U.tab === 'game' || U.tab === 'log' ? `<button class="ibtn" data-a="undo" aria-label="Отменить" ${canUndo() ? '' : 'disabled'}>${I.undo}</button>` : ''}
    ${U.tab === 'game' && g ? `<button class="ibtn" data-a="gameMenu" aria-label="Действия с партией">${I.more}</button>` : ''}
  </header>
  <main>${v.body}<div id="quietStatus">${statusHTML()}</div></main>
  ${v.bar ? `<div class="bar">${v.bar}</div>` : ''}
  <nav class="tabs">
    ${[['game', 'Партия', I.game], ['log', 'Журнал', I.log], ['eve', 'Вечер', I.eve], ['ppl', 'Игроки', I.ppl], ['set', 'Настройки', I.set]].map(([k, t, ic]) => `<button class="${U.tab === k || (k === 'game' && U.tab === 'home') ? 'on' : ''}" data-a="tab" data-v="${k === 'game' && U.tab === 'game' && g ? 'home' : k}">${ic}<span>${t}</span></button>`).join('')}
  </nav>`;
  renderSheet();
  if (U.gal) galRefresh();
  tick();
  autoSync();
  keepAwake(!!(g && g.status === 'running'));
}
const scrollTop = () => window.scrollTo(0, 0);

/* ---------- вкладка «Партия» ---------- */
function isLive(g, idx) { return g.status === 'running' && idx === g.phases.length - 1; }
function viewIdx(g) { return U.viewIdx != null && U.viewIdx < g.phases.length ? U.viewIdx : g.phases.length - 1; }
function curPhase(g) { return g.phases[viewIdx(g)]; }
// Главный экран: версия, обновление, новая партия. Открывается и посреди вечера — повторным нажатием «Партия» или из меню «⋯»;
// идущая партия при этом не трогается, новую можно начать, только когда текущая завершена
function viewHome(g) {
  ensureEvening();
  const ev = evening(), games = eveningGames(ev), last = games[games.length - 1];
  const busy = !!g && g.status !== 'finished';
  const hero = `<div class="hero"><div class="hero-t">Ведущий<br>мафии</div><div class="hero-s flick" data-flick="MIHSTA">by Mihsta</div><div class="ver">версия ${BUILD} · <span id="saveStatus">${saveText()}</span>${pubLine() ? ' · ' + pubLine() : ''}</div></div>`;
  const back = g ? `<button class="btn ${busy ? 'gold' : 'ghost'} block" data-a="tab" data-v="game">${g.status === 'setup' ? 'Вернуться к подготовке партии' : busy ? 'Вернуться к партии' : 'Итоги партии'} ${g.num}</button>` : '';
  const head = { title: ev.title, sub: fmtDate(ev.created) };
  if (ev.closedAt) return Object.assign(head, { body: `${hero}
      <div class="step center"><div class="st">Вечер завершён</div><div class="hint">Итоги и журналы сохранены в разделе «Вечер».</div></div>
      ${back ? back + '<div class="sp"></div>' : ''}<button class="btn gold block" data-a="newEvening">Новый вечер</button>${installBtn()}` });
  if (busy) return Object.assign(head, { body: `${hero}
      <p class="muted" style="margin:6px 4px 22px">${g.status === 'setup' ? `Партия ${g.num} готовится.` : `Идёт партия ${g.num}.`} Новую можно начать после её завершения.</p>
      ${back}${installBtn()}` });
  return Object.assign(head, { body: `${hero}
      <p class="muted" style="margin:6px 4px 22px">${games.length ? `Сыграно партий за вечер: ${games.length}.` : 'Добавьте игроков, раздайте роли и начинайте.'}</p>
      <button class="btn gold block" data-a="newGame" data-v="prev">Новая партия${last ? `<br><span class="small" style="font-weight:500">состав как в партии ${last.num}</span>` : ''}</button>
      ${last ? `<div class="sp"></div><button class="btn ghost block" data-a="newGame" data-v="empty">Начать с пустого стола</button>` : ''}
      <div class="sp"></div><button class="btn ghost block" data-a="autoNew">Игра без ведущего<br><span class="small muted" style="font-weight:500">телефон по кругу или каждый со своего</span></button>
      ${back ? '<div class="sp"></div>' + back : ''}${installBtn()}` });
}
function viewGame(g, comp) {
  ensureEvening();
  if (!g) return viewHome(null);
  const sub = `Партия ${g.num}, ${L.MODES[modeOf(g)].name.toLowerCase()}, ${D.evenings[g.evening] ? D.evenings[g.evening].title : ''}`;
  if (g.auto && g.status !== 'finished') { const v = autoView(g, comp, sub); if (v) return v; }
  if (g.status === 'setup') {
    const w = setupWarnings(g);
    return { title: 'Подготовка', sub, body: viewSetup(g, w), bar: bar({ label: 'Начать партию', a: 'startGame', cls: 'gold', disabled: !!(D.evenings[g.evening] || {}).closedAt || g.players.length < 3 || w.some(x => x.hard) }) };
  }
  if (g.status === 'finished' && U.viewIdx == null) return { title: 'Итоги партии', sub, body: viewResults(g, comp) };
  const idx = viewIdx(g), ph = g.phases[idx], live = isLive(g, idx);
  const phaseName = ph.type === 'night' ? (ph.n === 0 ? 'Нулевая ночь' : 'Ночь ' + ph.n) : 'День ' + ph.n;
  let head = '';
  if (!live) head = `<div class="banner edit"><span class="grow">Правка: ${phaseName.toLowerCase()}. ${g.status === 'finished' ? 'Итоги партии пересчитаются.' : 'Вся партия пересчитается.'}</span><button class="btn sm" data-a="backLive">Готово</button></div>`;
  else {
    const publicMoment = (ph.type === 'night' && ph.stage === 'report') || (ph.type === 'day' && ((ph.vote && ph.vote.done) || comp.clownWin));
    if (publicMoment && comp.suggest && (comp.clownWin || (!g.suppressEnd && g.dismiss !== comp.suggest + [...comp.S.alive].length)))
      head = `<div class="banner"><span class="grow">${comp.clownWin ? (comp.clownWin.reason==='vote' ? 'Клоун изгнан: он получает 1 очко, все остальные — 0. Допы не учитываются.' : 'Клоун остался в живых один и победил.') : 'Похоже, партия окончена: '+WIN_TEXT[comp.suggest].toLowerCase()}</span><button class="btn sm dark" data-a="finishSheet" data-v="${comp.suggest}">Завершить</button>${comp.clownWin ? '' : `<button class="ibtn plain" data-a="dismissEnd" aria-label="Скрыть">${I.x}</button>`}</div>`;
  }
  let v;
  if (ph.type === 'night') v = ph.n === 0 ? viewNight0(g, idx, comp) : ph.stage === 'report' ? viewReport(g, idx, comp) : viewNight(g, idx, comp);
  else v = viewDay(g, idx, comp);
  return { title: phaseName, sub, body: head + v.body, bar: v.bar, phaseCls: ph.type };
}

/* ---------- подготовка ---------- */
function setupWarnings(g) {
  const w = [];
  const seats = g.players.map(p => p.seat);
  if (new Set(seats).size !== seats.length) w.push({ t: 'Есть повторяющиеся номера мест.', hard: true });
  if (seats.some(s => !(s > 0))) w.push({ t: 'У каждого игрока должен быть номер места.', hard: true });
  const roles = g.players.map(p => p.role);
  if (roles.filter(r=>L.teamOf(r)==='third').length>1) w.push({t:'В партии может быть только один игрок третьей стороны.',hard:true});
  for (const grp of L.exclusiveGroups(gs(g))) { const inG = grp.filter(r => roles.includes(r)); if (inG.length > 1) w.push({ t: `${inG.map(roleName).join(', ')}: в партии может быть только одна из этих ролей.` }); }
  for (const r of L.ROLE_ORDER) if (r !== 'civ' && r !== 'mafia' && roles.filter(x => x === r).length > 1) w.push({ t: `Роль «${roleName(r)}» выдана больше одного раза.` });
  if (g.players.length && !roles.some(r => L.teamOf(r) === 'maf')) w.push({ t: 'В партии нет мафии.' });
  return w;
}
function viewSetup(g, w) {
  const list = g.players.slice().sort((a, b) => a.seat - b.seat);
  const c = { civ: 0, maf: 0, third: 0 }; let active = 0;
  g.players.forEach(p => { c[L.teamOf(p.role)]++; if (L.teamOf(p.role) === 'civ' && p.role !== 'civ') active++; });
  const summary = list.length ? `<div class="summary"><b>${list.length}</b> за столом.${L.foulsOn(g) ? '' : ' Без фолов.'} <span class="team-civ">Мирных ${c.civ}, из них с активной ролью ${active}.</span> <span class="team-maf">Мафии ${c.maf}.</span>${c.third ? ` <span class="team-third">Третья сторона ${c.third}.</span>` : ''}</div>` : '';
  return `${summary}
  <div class="plist" id="seatList">${list.map(p => `<div class="prow srow${nickHl(p.pid)}" data-p="${p.pid}">
      <span class="grip" aria-label="Перетащить">⋮⋮</span>
      <input class="seatin" type="number" inputmode="numeric" value="${p.seat}" data-c="seat" data-p="${p.pid}" aria-label="Номер места">
      <div class="pinfo grow"><button class="pnick" data-a="playerSheet" data-p="${p.pid}"><span class="k">${esc(nick(g, p.pid))}</span></button>
        <button class="rolepick ${teamCls(p.role)}" data-a="roleSheet" data-p="${p.pid}">${roleH(p.role)}</button></div>
      <button class="ibtn" data-a="removeFromGame" data-p="${p.pid}" aria-label="Убрать из партии">${I.x}</button></div>`).join('') || '<div class="muted small" style="padding:14px 4px">Пока никого нет.</div>'}</div>
  <div class="sp"></div>
  <div class="btns three"><button class="btn" data-a="addSheet">Добавить</button><button class="btn" data-a="shuffleSeats" ${list.length > 1 ? '' : 'disabled'}>Перемешать места</button><button class="btn" data-a="randomSheet" ${list.length ? '' : 'disabled'}>Роли случайно</button></div>
  <div class="sp"></div>
  ${w.map(x => `<div class="warn">${esc(x.t)}</div>`).join('')}`;
}

/* ---------- ночь ---------- */
function viewNight0(g, idx, comp) {
  const groups = [];
  const maf = g.players.filter(p => L.teamOf(p.role) === 'maf');
  if (maf.length) groups.push(['Мафия знакомится', maf]);
  const av = g.players.filter(p => p.role === 'avenger'); if (av.length) groups.push(['Мститель', av]);
  const others = g.players.filter(p => !['civ', 'avenger', 'clown'].includes(p.role) && L.teamOf(p.role) !== 'maf');
  if (others.length) groups.push(['Знакомство с ведущим', others]);
  const live = isLive(g, idx);
  return { body: `<div class="step"><div class="st">Знакомство</div><div class="hint">Без игровых действий: знакомство с ведущим и сокомандниками.</div>
    ${SEC() ? `<div class="rep">${groups.map(([t, ps]) => `<div class="ln txt"><b>${t}</b><br>${ps.map(p => `${plH(g, p.pid)} <span class="${teamCls(p.role)} small">${roleH(p.role)}</span>`).join('<br>')}</div>`).join('')}</div>` : ''}
  </div>${listHTML(g, comp, idx)}`,
    bar: live ? bar({ label: 'Начать день 1', a: 'startDay', cls: 'gold', k: 'next' }) : '' };
}
function prevHeal(g, idx, comp) {
  for (let i = idx - 1; i >= 0; i--) { const r = comp.phases[i]; if (r.type === 'night' && r.n > 0) return r.night ? r.night.healIntent : null; }
  return null;
}
const LOOK = { maf: 'Мафия', civ: 'Мирный', third: 'Третья сторона', clown: 'Клоун' };
const DON_RES = { sheriff: 'это Шериф', avenger: 'это Мститель', null: 'не Шериф и не Мститель' };
// Если ночью называются только роли из раздачи, состав открыт — шаг называется реальной ролью
// Роли, которых за столом точно нет по ходу партии, на начало ночи: открылся Мститель, в первую ночь было два убийства
function absentAt(g, ph) { const res = L.compute(g, gs(g)).phases[Math.max(0, g.phases.indexOf(ph))]; return new Set((res && res.absent) || []); }
function stepTitle(g, sid, st, nightN) { return st.call.absent ? L.modeStepTitle(sid, st, stepNames(g), nightN, absentAt(g, g.phases.find(p => p.type === 'night' && p.n === nightN))) : ({ mafia: 'Мафия — выстрел', don: roleName('don', modeOf(g)) + ' — проверка' }[sid] || L.realStepTitle(g, sid, stepNames(g))); }
// Шаги этой ночи: кого называть, зависит и от того, что стало известно по ходу партии (открылся Мститель — Химика и Журналиста нет, два убийства в первую ночь — есть Маньяк, Сталкера и Алхимика нет)
function nightSteps(g, ph) {
  ph = ph || curPhase(g);
  return L.calledSteps(g, gs(g), absentAt(g, ph), ph.n);
}
// Идёт ли сейчас последнее слово этого игрока
function lastWordOf(g, p) {
  const ph = curPhase(g); if (!ph || ph.type !== 'day') return false;
  const comp = L.compute(g, gs(g)), idx = g.phases.indexOf(ph), items = dayItems(g, idx, comp), it = items[clamp(ph.pos || 0, 0, items.length - 1)];
  return !!it && it.k === 'last' && it.p === p;
}
function curStep(g, ph) { const s = nightSteps(g, ph); return s[clamp(ph.step || 0, 0, s.length - 1)]; }
function checkResult(g, sid, info, a, st, blocked) {
  if (!a.t || a.skip || a.sleep || info.status !== 'active') return '';
  const hidden = blocked != null && info.holders.some(p => p.pid === blocked);
  const team = pid => L.teamOf(gp(g, pid).role);
  if (sid === 'checker' && info.role === 'sheriff') return hidden ? 'Результат не показывать' : 'Показать: ' + LOOK[L.sheriffLook(gp(g,a.t).role, st)];
  if (sid === 'checker' && info.role === 'journalist' && a.t2) return hidden ? 'Результат не показывать' : (team(a.t) !== 'third' && team(a.t) === team(a.t2) ? 'Показать: одна команда' : 'Показать: разные команды');
  if (sid === 'don') { const tr = gp(g, a.t).role; return hidden ? 'Результат не показывать' : 'Показать: ' + DON_RES[tr === 'sheriff' ? 'sheriff' : tr === 'avenger' ? 'avenger' : null]; }
  if (sid === 'hound') return hidden ? 'Результат не показывать' : 'Показать: ' + (team(a.t) === 'third' ? 'третья сторона' : 'не третья сторона');
  if (sid === 'killer' && info.role === 'stalker') return 'Если убийство состоится, Сталкер узнает: ' + roleName(gp(g, a.t).role);
  return '';
}
function viewNight(g, idx, comp) {
  const ph = g.phases[idx], res = comp.phases[idx], st = ST();
  const steps = nightSteps(g, ph);
  if (!steps.length) {
    timerStop();
    return {body:`<div class="step"><div class="st">Город спит</div><div class="hint">Этой ночью нет ролей для вызова.</div></div>${listHTML(g,comp,idx)}`,
      bar:bar(null,{label:'Утро',a:'nightReport',cls:'gold',k:'next'})};
  }
  const i = clamp(ph.step || 0, 0, steps.length - 1);
  const sid = steps[i], def = L.STEPS[sid];
  const aliveStart = new Set(res.aliveStart);
  const info = L.stepInfo(g, sid, aliveStart, ph.n, st);
  const A = ph.actions || {}; const a = A[sid] || {};
  const r = res.night, blocked = r ? r.blocked : null, holder = info.holders[0];
  const active = info.status === 'active';
  const mask = !!U.mask;
  let body = '';
  if (!active && !mask) {
    const why = info.status === 'absent' ? 'Этой роли нет за столом.' : info.status === 'dead' ? 'Роль выбыла.' : `Сталкер просыпается с ночи ${st.stalkerStart}.`;
    body = `<div class="hint">${why} Объявите шаг и переходите дальше.</div>`;
  } else {
    const flags = [];
    if (!mask && blocked != null) {
      if (sid === 'mafia') { if (r.mafiaCancelled) flags.push(`Фокусник заблокировал ${plT(g, blocked)}: выстрела не будет`); else if (L.teamOf(gp(g, blocked).role) === 'maf') flags.push(`Заблокирован ${plT(g, blocked)}, но выстрел состоится`); }
      else if (info.holders.some(p => p.pid === blocked)) flags.push(['checker', 'don', 'hound'].includes(sid) ? 'Заблокирован Фокусником: результат не показывать' : 'Заблокирован Фокусником: действие не сработает');
    }
    if (!mask && sid === 'medic' && holder && holder.role === 'doctor' && a.t && a.t === prevHeal(g, idx, comp)) flags.push('Доктор лечил этого игрока прошлой ночью');
    const showMode = sid === 'chemist' || (sid === 'killer' && (mask || info.role === 'alchemist'));
    const two = sid === 'checker' && (mask || info.role === 'journalist');
    const tbtn = (f, label) => `<button class="target${a[f] ? ' set' : ''}" data-a="pickNight" data-v="${f}"><span><span class="lbl">${label}</span>${a[f] ? plH(g, a[f]) : '<span class="muted">не выбрано</span>'}</span><span class="muted">выбрать</span></button>`;
    let tgt = '';
    if (a.skip || a.sleep) tgt = `<div class="target set"><span><span class="lbl">Ход</span>${a.sleep ? 'Не проснулся' : 'Проснулся и пропустил'}</span></div>`;
    else {
      if (showMode) tgt += `<div class="seg" style="margin-top:12px"><button class="${a.mode !== 'antidote' ? 'on' : ''}" data-a="chemMode" data-v="poison">${sid === 'killer' && mask ? 'Убить / отравить' : 'Отравить'}</button><button class="${a.mode === 'antidote' ? 'on' : ''}" data-a="chemMode" data-v="antidote">Противоядие</button></div>`;
      tgt += two ? tbtn('t', mask ? 'Цель' : 'Первый игрок') + tbtn('t2', mask ? 'Второй игрок, если нужен' : 'Второй игрок') : tbtn('t', a.mode === 'antidote' && showMode ? 'Кому противоядие' : 'Цель');
    }
    const out = checkResult(g, sid, info, a, st, blocked);
    const who = !mask && SEC() && holder ? `<div class="hint">${sid === 'mafia' ? 'Просыпаются: ' + g.players.filter(p => aliveStart.has(p.pid) && L.teamOf(p.role) === 'maf').map(p => plH(g, p.pid)).join(', ') : `${esc(L.realStepTitle(g, sid))}: ${info.holders.map(p => plH(g, p.pid)).join(', ')}`}</div>` : '';
    const resultBox = out ? (mask ? `<button class="btn block hold" style="margin-top:12px" data-secret="${esc(out)}">Удерживайте, чтобы увидеть результат</button>` : `<div class="banner" style="margin:12px 0 0">${esc(out)}</div>`)
      : (mask && ['checker', 'don', 'hound'].includes(sid) && a.t ? `<button class="btn block hold" style="margin-top:12px" data-secret="Результата нет">Удерживайте, чтобы увидеть результат</button>` : '');
    body = `${who}${flags.map(f => `<span class="flag">${esc(f)}</span>`).join('')}${tgt}${resultBox}
      <div class="sp"></div><div class="btns three"><button class="btn ghost${a.skip ? ' on' : ''}" data-a="nightMark" data-v="skip">Пропустил</button><button class="btn ghost${a.sleep ? ' on' : ''}" data-a="nightMark" data-v="sleep">Не проснулся</button><button class="btn ghost" data-a="nightClear">Очистить</button></div>`;
  }
  const overview = mask ? '' : `<div class="card steps">${steps.map((s, j) => {
    const x = A[s] || {};
    const inf = L.stepInfo(g, s, aliveStart, ph.n, st);
    let val = inf.status !== 'active' ? (inf.status === 'absent' ? 'нет в игре' : inf.status === 'dead' ? 'выбыл' : 'спит') : x.sleep ? 'не проснулся' : x.skip ? 'пропустил' : x.t ? plT(g, x.t) + (x.t2 ? ' и ' + plT(g, x.t2) : '') : '';
    if (x.t && x.mode === 'antidote' && inf.status === 'active' && !x.skip && !x.sleep) val = 'противоядие ' + val;
    return `<button class="${j === i ? 'on' : ''}" data-a="nightStep" data-v="${j}"><span>${esc(stepTitle(g, s, st, ph.n))}</span><span class="v">${esc(val)}</span></button>`;
  }).join('')}</div>`;
  const last = i === steps.length - 1;
  const timerTotal = isLive(g, idx) ? timerOf(st, sid === 'mafia' ? 'nightMafia' : 'nightAction') : 0;
  const timerKey = g.id + ':' + ph.id + ':night:' + sid + ':' + timerTotal;
  timerFor(timerKey, timerTotal);
  const nightBar = speakerBar(g, {key:timerKey,total:timerTotal,kind:sid === 'mafia' ? 'Просыпается мафия' : 'Просыпается',who:stepTitle(g,sid,st,ph.n)});
  return {
    body: `${nightBar}<div class="step"><div class="row"><div class="kind grow">Шаг ${i + 1} из ${steps.length}</div><button class="btn sm ${mask ? 'gold' : 'ghost'}" data-a="maskToggle">${mask ? 'Показать всё' : 'Скрыть всё'}</button></div>${body}</div>
      ${overview}${mask ? '' : listHTML(g, comp, idx)}`,
    bar: bar({ label: 'Назад', a: 'nightStep', v: i - 1, disabled: !i, k: 'back' }, last ? { label: 'Утро', a: 'nightReport', cls: 'gold', k: 'next' } : { label: 'Далее', a: 'nightStep', v: i + 1, cls: 'gold', k: 'next' }, !last && { label: 'Утро', a: 'nightReport', cls: 'ghost', k: 'phase' }),
  };
}
function deathLine(g, d) {
  let c = L.CAUSES[d.cause] || d.cause;
  if (d.cause === 'guard' && d.ward) c = 'закрыл собой ' + plT(g, d.ward);
  if (d.cause === 'avenger' && d.by) c = 'забран Мстителем ' + plT(g, d.by);
  if (d.cause === 'poison') c = d.src === 'alchemist' ? 'яд Алхимика' : d.src === 'chemist' ? 'яд Химика' : 'яд';
  return c;
}
function avengerPrompts(g, idx, res) {
  const ph = g.phases[idx];
  return (res.avengers || []).map(p => {
    const t = ph.avenger && ph.avenger[p];
    // на раздумье — таймер «Мститель»; когда время вышло (или таймер выключен), можно забрать случайного
    let think = '';
    if (!t && isLive(g, idx)) {
      const key = ph.id + ':av:' + p, total = timerOf(gs(g), 'avenger');
      U.avT = U.avT || {}; if (total && !U.avT[key]) U.avT[key] = Date.now();
      const left = total ? Math.ceil(total - (Date.now() - U.avT[key]) / 1000) : 0;
      think = left > 0 ? `<span class="small muted" data-avt="${key}" data-end="${U.avT[key] + total * 1000}">думает: ${fmtT(left)}</span>` : `<button class="btn sm" data-a="avengerRandom" data-p="${p}">Случайный</button>`;
    }
    return `<div class="ln"><span class="grow">${plH(g, p)} забирает с собой${t && (ph.avengerRandom || {})[p] ? ' <span class="small muted">(случайно)</span>' : ''}</span>${think}<button class="btn sm ${t ? '' : 'gold'}" data-a="avengerPick" data-p="${p}">${t ? esc(plT(g, t)) : 'Выбрать'}</button></div>`;
  }).join('');
}
// Лучший ход: объявляет любой погибший в первую ночь, засчитывается только мирному
function bestMoveBlock(g, idx, res) {
  const ph = g.phases[idx], st = ST(), { limit } = L.bestMoveInfo(g, st);
  return bySeat(g, res.deaths.map(d => d.p)).map(p => {
    const names = (ph.bestMove || {})[p] || [];
    const sc = L.bestMoveScore(g, st, p, names);
    return `<div class="ln"><span class="grow">Лучший ход ${plH(g, p)}<br><span class="small muted">${names.length ? 'назвал: ' + bySeat(g, names).map(x => esc(plT(g, x))).join(', ') : `называет до ${limit} игроков`}</span>
      ${SEC() && names.length ? `<br><span class="small ${sc.counts ? 'st-nom' : 'muted'}">${sc.counts ? `угадано ${sc.hits}: ${sc.v > 0 ? '+' : ''}${pts(sc.v)}` : 'не мирный: не засчитывается'}</span>` : ''}</span>
      <button class="btn sm ${names.length ? '' : 'gold'}" data-a="bestMovePick" data-p="${p}">${names.length ? 'Изменить' : 'Записать'}</button></div>`;
  }).join('');
}
function viewReport(g, idx, comp) {
  const ph = g.phases[idx], res = comp.phases[idx], r = res.night, n = ph.n, S = comp.S;
  const live = isLive(g, idx), dayN = n + 1;
  const deaths = bySeat(g, res.deaths.map(d => d.p));
  const limits = [];
  const drunk = S.drunk[dayN], drunkOn = drunk != null && (res.aliveEnd || []).includes(drunk);
  if (drunkOn) limits.push(`<span class="st-warn">${plH(g, drunk)} напоен</span>: не говорит, не жестикулирует, не голосует, но может выставить`);
  for (const p of bySeat(g, [...S.alive])) if (S.silence[p] === dayN) limits.push(`${plH(g, p)} молчит: ${ST().fouls.silence} фола`);
  const lines = [];
  if (SEC()) {
    // кому и сколько фолов удалил Адвокат — первой строкой (даже если у игрока их не было); не было удаления — строки нет
    if (r.clearFouls != null && res.clearedFrom != null && L.foulsOn(g)) lines.push(`<b>Адвокат удалил фолы: ${plH(g, r.clearFouls)} — ${res.clearedFrom}</b>`);
    for (const d of res.deaths.slice().sort((a, b) => gp(g, a.p).seat - gp(g, b.p).seat)) lines.push(`${plH(g, d.p)} <span class="${teamCls(gp(g, d.p).role)} small">${roleH(gp(g, d.p).role)}</span>: ${esc(deathLine(g, d))}`);
    if (r.drunk != null) lines.push(`${esc(roleName('bartender', modeOf(g)))} напоил ${plH(g, r.drunk)}`);
    if (r.blocked != null) lines.push(`Фокусник заблокировал ${plH(g, r.blocked)}${r.mafiaCancelled ? ', выстрела мафии не было' : ''}`);
    const HEALER = { doctor: 'Доктор', chemist: 'Химик', alchemist: 'Алхимик' };
    for (const x of r.sleep) lines.push(`Не проснулся: ${x.step === 'mafia' ? 'мафия' : roleH(x.role)}`);
    for (const s of r.saves) {
      const who = s.by === 'mafia' ? 'мафии' : s.by === 'maniac' ? 'Маньяка' : 'Сталкера';
      if (s.kind === 'heal') lines.push(`${HEALER[s.healer] || 'Доктор'} спас ${plH(g, s.t)} от ${who}`);
      if (s.kind === 'guard') lines.push(`Телохранитель закрыл ${plH(g, s.t)} от ${who}`);
      if (s.kind === 'immune') lines.push(`${plH(g, s.t)} — Телохранитель, выстрел ${who} не сработал`);
    }
    for (const c of r.cured) lines.push(`${HEALER[c.kind] || 'Доктор'} снял яд с ${plH(g, c.p)}`);
    for (const x of r.poisons) if (r.poisonAfter[x.t] && r.poisonAfter[x.t].n === n) lines.push(`${plH(g, x.t)} отравлен ${x.src === 'alchemist' ? 'Алхимиком' : 'Химиком'}: умрёт следующей ночью, если не вылечат`);
    const ck = r.checks;
    if (ck.sheriff) lines.push(`Шериф проверил ${plH(g, ck.sheriff.t)}: ${ck.sheriff.hidden ? 'заблокирован, результата нет' : LOOK[ck.sheriff.res]}`);
    if (ck.journalist) lines.push(`Журналист сравнил ${plH(g, ck.journalist.t)} и ${plH(g, ck.journalist.t2)}: ${ck.journalist.hidden ? 'заблокирован' : ck.journalist.res ? 'одна команда' : 'разные команды'}`);
    if (ck.hound) lines.push(`Ищейка проверила ${plH(g, ck.hound.t)}: ${ck.hound.hidden ? 'заблокирована, результата нет' : ck.hound.res ? 'третья сторона' : 'не третья сторона'}`);
    if (ck.don) lines.push(`Дон проверил ${plH(g, ck.don.t)}: ${ck.don.hidden ? 'заблокирован, результата нет' : DON_RES[ck.don.res]}`);
    if (r.stalkerLearn) lines.push(`Сталкер узнаёт роль ${plH(g, r.stalkerLearn.t)}: ${roleH(r.stalkerLearn.role)}`);
  }
  return {
    body: `<div class="step"><div class="kind">Для зала</div><div class="st">Утро после ночи ${n}</div>
      <div class="rep">${deaths.length ? `<div class="ln txt muted">Этой ночью ${deaths.length > 1 ? 'погибли' : 'погиб'}:</div>` + deaths.map(p => `<div class="ln"><span class="skull">✕</span><span class="grow">${plH(g, p)}</span><button class="btn sm ghost" data-a="revive" data-p="${p}">Отменить</button></div>`).join('') : '<div class="ln"><b>Этой ночью никто не погиб</b></div>'}
        ${avengerPrompts(g, idx, res)}
        ${n === 1 ? bestMoveBlock(g, idx, res) : ''}
        ${limits.map(l => `<div class="ln txt">${l}</div>`).join('')}</div>
      <div class="btns" style="margin-top:10px"><button class="btn sm" data-a="addNightDeath">Добавить смерть</button>${ph.deathsOverride ? '<button class="btn sm ghost" data-a="resetOverride">Вернуть расчёт</button>' : '<span></span>'}</div>
    </div>
    ${lines.length ? `<div class="card"><div class="kind">Только для ведущего</div><div class="rep">${lines.map(l => `<div class="ln txt">${l}</div>`).join('')}</div></div>` : ''}
    ${listHTML(g, comp, idx)}`,
    bar: bar(!isBlind(g) && { label: 'К шагам ночи', a: 'nightBack', k: 'back' }, live && { label: `День ${dayN}`, a: 'startDay', cls: 'gold', k: 'next' }),
  };
}

/* ---------- день ---------- */
function dayItems(g, idx, comp) {
  const ph = g.phases[idx], res = comp.phases[idx], prev = comp.phases[idx - 1];
  const items = [], bal = gs(g).balagan;
  // забранный Мстителем говорит последним — после самого Мстителя
  const lastOrder = deaths => [...bySeat(g, deaths.filter(d => d.cause !== 'avenger').map(d => d.p)), ...deaths.filter(d => d.cause === 'avenger').map(d => d.p)];
  if (prev && prev.type === 'night' && prev.n > 0) for (const p of lastOrder(prev.deaths)) items.push({ k: 'last', p });
  if (bal === 'morning' || bal === 'both' || bal === 'only') items.push({ k: 'balagan', when: bal === 'only' ? 'only' : 'morning' });
  if (bal !== 'only') for (const p of res.order) items.push({ k: 'speech', p });
  if (bal === 'evening' || bal === 'both') items.push({ k: 'balagan', when: 'evening' });
  items.push({ k: 'vote' });
  if (ph.vote && ph.vote.done) for (const e of res.expelled || []) items.push({ k: 'last', p: e, after: true });
  for (const d of res.deaths || []) if (d.cause === 'avenger') items.push({ k: 'last', p: d.p, after: true });
  items.push({ k: 'end' });
  return items;
}
// Плитки вечера: при третьей стороне победы встают отдельным рядом из трёх
function evTiles(total, players, wins, withThird) {
  const w = (cls, n, t) => `<div><b class="${cls}">${n}</b><span>${t}</span></div>`;
  if (!withThird && !wins.third) return `<div class="stats">${w('', total, 'партий')}${w('', players, 'игроков')}${w('win-civ', wins.civ, 'мирные')}${w('win-maf', wins.maf, 'мафия')}</div>`;
  return `<div class="stats two">${w('', total, 'партий')}${w('', players, 'игроков')}</div><div class="sp" style="height:8px"></div><div class="stats three">${w('win-civ', wins.civ, 'мирные')}${w('win-maf', wins.maf, 'мафия')}${w('win-third', wins.third || 0, 'третья сторона')}</div>`;
}
function viewDay(g, idx, comp) {
  const ph = g.phases[idx], res = comp.phases[idx], st = ST(), S = comp.S;
  const items = dayItems(g, idx, comp);
  const pos = clamp(ph.pos || 0, 0, items.length - 1);
  const it = items[pos];
  const live = isLive(g, idx);
  const voteIdx = items.findIndex(x => x.k === 'vote');
  const nightBtn = live && { label: `Ночь ${ph.n}`, a: 'goNight', cls: it.k === 'end' ? 'gold' : 'ghost', k: it.k === 'end' ? 'next' : 'phase' };
  let body = '', b = '';
  if (it.k === 'last' || it.k === 'speech') {
    const p = it.p, alive = S.alive.has(p);
    const flags = []; let canTalk = true;
    if (it.k === 'speech') {
      if (!alive) { flags.push('Выбыл: речь пропускается'); canTalk = false; }
      if (res.drunk === p) { flags.push('Напоен: не говорит и не голосует, может выставить'); canTalk = false; }
      if (res.silenced.includes(p)) { flags.push(`Молчит: ${st.fouls.silence} фола`); canTalk = false; }
    }
    const kind = it.k === 'last' ? 'Последнее слово' : `Речь ${res.order.indexOf(p) + 1} из ${res.order.length}${p === res.order[0] ? `, день ${ph.n} открывает` : ''}`;
    body = speakerBar(g, { p, kind, flags, key: ph.id + ':' + pos, total: canTalk ? timerOf(st, it.k === 'last' ? 'last' : 'speech') : 0 });
    if (it.k === 'speech' && alive && !res.voteStyle.all) {
      const sp = (ph.speeches || {})[p] || {};
      body += `<button class="target${sp.nom ? ' set' : ''}" data-a="pickNom" data-p="${p}"><span><span class="lbl">${esc(plT(g, p))} выставляет</span>${sp.nom ? plH(g, sp.nom) + (sp.nom === p ? ' <span class="small muted">себя</span>' : '') : '<span class="muted">никого</span>'}</span><span class="muted">${sp.nom ? 'изменить' : 'выбрать'}</span></button>`;
    }
    const nextIsVote = items[pos + 1] && items[pos + 1].k === 'vote';
    b = bar({ label: 'Назад', a: 'dayPos', v: pos - 1, disabled: !pos, k: 'back' }, { label: nextIsVote ? 'Голосование' : 'Следующий', a: 'dayPos', v: pos + 1, cls: 'gold', k: 'next' }, it.k === 'speech' && !nextIsVote ? { label: 'Голосование', a: 'dayPos', v: voteIdx, cls: 'ghost', k: 'phase' } : it.after ? nightBtn : null);
  } else if (it.k === 'balagan') {
    body = speakerBar(g, { kind: it.when === 'evening' ? 'Балаган перед голосованием' : it.when === 'only' ? 'Балаган' : 'Балаган до речей', who: 'Говорят все', key: ph.id + ':' + pos, total: timerOf(st, 'balagan') });
    const nextIsVote = items[pos + 1] && items[pos + 1].k === 'vote';
    b = bar({ label: 'Назад', a: 'dayPos', v: pos - 1, disabled: !pos, k: 'back' }, { label: nextIsVote ? 'Голосование' : 'К речам', a: 'dayPos', v: pos + 1, cls: 'gold', k: 'next' });
  } else if (it.k === 'vote') {
    body = viewVote(g, idx, comp);
    b = bar({ label: 'Назад', a: 'dayPos', v: pos - 1, k: 'back' }, ph.vote && ph.vote.done ? { label: 'Дальше', a: 'dayPos', v: pos + 1, cls: 'gold', k: 'next' } : null, nightBtn);
  } else {
    const exp = res.expelled || [];
    body = `<div class="step"><div class="st">День ${ph.n} завершён</div>
      <div class="rep">${exp.length ? bySeat(g, exp).map(e => `<div class="ln"><span class="skull">✕</span><span class="grow">${plH(g, e)} <span class="small muted">изгнан</span></span></div>`).join('') : '<div class="ln">Никто не изгнан</div>'}
      ${avengerPrompts(g, idx, res)}</div></div>`;
    b = bar({ label: 'Назад', a: 'dayPos', v: pos - 1, k: 'back' }, nightBtn);
  }
  // выставить можно в любой момент до голосования: в речи, в балагане, репликой
  const opener = res.opener != null && pos < voteIdx ? `<div class="row small muted" style="margin:8px 4px"><span class="grow">Открывает день: ${plH(g, res.opener)}${ph.opener != null ? ' (выбрал ведущий)' : ''}</span><button class="btn sm ghost" data-a="openerPick">Сменить</button></div>` : '';
  return { body: body + opener + listHTML(g, comp, idx) + (pos < voteIdx && !res.voteStyle.all ? nomPanel(g, ph, res) : ''), bar: b };
}
// Речь и выставление вне речи редактируются из одного списка.
function nomPanel(g,ph,res) {
  const rows=nominationRecords(ph,res).map(x=>`<div class="li"><button class="main" style="text-align:left" data-a="nomEdit" data-source="${x.source}" data-p="${x.by}" data-t="${x.t}" data-v="${x.index==null ? '' : x.index}">${plH(g,x.t)} <span class="small muted">${x.by===x.t ? 'выставил себя' : 'от '+esc(plT(g,x.by))} · изменить</span></button><button class="ibtn sm" data-a="nomRemove" data-source="${x.source}" data-p="${x.by}" data-t="${x.t}" data-v="${x.index==null ? '' : x.index}" aria-label="Убрать выставление">${I.x}</button></div>`).join('');
  return `<h2>Выставления</h2><div class="card list">${rows || '<div class="li muted small">Пока никого не выставили.</div>'}</div><button class="btn block" data-a="nomAdd">Выставить: кто и кого</button>`;
}
// Голоса за кандидатов круга. style — правила голосования дня: один голос или за нескольких, куда идут неотданные голоса
const picksOf = x => (Array.isArray(x) ? x : x ? [x] : []);
function voteRows(g, ph, cands, key, vkey, eligible, style) {
  const V = ph.vote || {}; const counts = V[key] || {}; const vmap = V[vkey] || {};
  const sum = cands.reduce((s, c) => s + (+counts[c] || 0), 0);
  const rest = eligible.length - sum, last = cands[cands.length - 1];
  const chip = (v, c) => { const p = picksOf(vmap[v]); return `<button class="chip${p.includes(c) ? ' on' : ''}${!style.multi && p.length && !p.includes(c) ? ' dim' : ''}" data-a="vVoter" data-k="${key}" data-w="${vkey}" data-c="${c}" data-p="${v}">${esc(plT(g, v))}</button>`; };
  const note = style.multi ? `Голосуют ${eligible.length}, каждый может голосовать за нескольких. Отдано голосов: ${sum}.`
    : `Голосуют ${eligible.length}. Отдано ${sum}${rest > 0 ? (style.rest === 'abstain' ? `, воздержались ${rest}` : `, не проголосовали ${rest}: при подведении итога голоса уйдут последнему — ${esc(plT(g, last))}`) : rest < 0 ? `, лишних ${-rest}` : ''}.`;
  return cands.map(c => `<div class="vrow"><button class="grow" style="text-align:left" data-a="vOpen" data-v="${c}">${plH(g, c)}<br><span class="small muted">${U.vOpen === c ? 'скрыть голосующих' : 'кто голосовал'}</span></button>
      <div class="stepper"><button data-a="vCount" data-k="${key}" data-p="${c}" data-v="-1" aria-label="Минус">−</button><input class="vnum" type="text" inputmode="numeric" value="${+counts[c] || 0}" data-c="vSet" data-k="${key}" data-p="${c}" aria-label="Голосов"><button data-a="vCount" data-k="${key}" data-p="${c}" data-v="1" aria-label="Плюс">+</button></div></div>
      ${U.vOpen === c ? `<div class="voters">${eligible.map(v => chip(v, c)).join('')}</div>` : ''}`).join('')
    + `<div class="small muted" style="margin-top:8px">${note}</div>`;
}
function viewVote(g, idx, comp) {
  const ph = g.phases[idx], res = comp.phases[idx], V = ph.vote || {}, vc = res.vote, st = ST();
  const cands = res.cands, eligible = res.eligible;
  const style = res.voteStyle;
  const nomLine = style.all ? `Голосование за всех: называйте живых игроков по порядку мест${style.multi ? ', голосовать можно за нескольких' : ''}.`
    : 'Порядок выставления:<br>' + cands.map(c => `${plH(g, c)} <span class="small muted">${res.nomBy[c] === c ? 'выставил себя' : 'от ' + esc(plT(g, res.nomBy[c]))}</span>`).join('<br>');
  if (!cands.length && !V.done) return `<div class="step"><div class="st">Голосование</div><div class="hint">Никого не выставили.</div><div class="sp"></div><button class="btn block" data-a="voteSkip">Без голосования</button></div>`;
  if (V.skipped && V.done) return `<div class="step"><div class="st">Голосование</div><div class="hint">Голосования не было.</div><div class="sp"></div><button class="btn block" data-a="voteReset">Провести голосование</button></div>`;
  if (vc.stage === 'r1') return `${autoVoteNote(g)}<div class="step"><div class="st">Голосование</div><div class="hint">${nomLine}</div></div>
      <div class="card">${voteRows(g, ph, cands, 'r1', 'v1', eligible, style)}</div>
      <div class="btns"><button class="btn ghost" data-a="voteSkip">Пропустить</button><button class="btn gold" data-a="voteNext" data-v="r1done">Подвести итог</button></div>`;
  if (vc.stage === 'popil') {
    const L1 = vc.leaders1; const ji = clamp(V.ji || 0, 0, L1.length);
    const head = `<div class="step"><div class="st">Попил</div><div class="hint">Поровну голосов: ${L1.map(c => esc(plT(g, c))).join(', ')}. Оправдательные речи и переголосование.</div></div>`;
    if (ji < L1.length) return speakerBar(g, { p: L1[ji], kind: `Оправдание ${ji + 1} из ${L1.length}`, key: ph.id + ':just:' + L1[ji], total: timerOf(st, 'just') }) + head
      + `<div class="btns"><button class="btn" data-a="justPos" data-v="${ji - 1}" ${ji ? '' : 'disabled'}>Предыдущий</button><button class="btn gold" data-a="justPos" data-v="${ji + 1}">${ji + 1 < L1.length ? 'Следующий' : 'К переголосованию'}</button></div>`;
    return autoVoteNote(g) + head + `<div class="card">${voteRows(g, ph, L1, 'r2', 'v2', eligible, style)}</div>
      <div class="btns"><button class="btn" data-a="justPos" data-v="${L1.length - 1}">К оправданиям</button><button class="btn gold" data-a="voteNext" data-v="r2done">Подвести итог</button></div>`;
  }
  if (vc.stage === 'lift') {
    const need = Math.floor(eligible.length / 2) + 1;
    return `${autoVoteNote(g)}<div class="step"><div class="st">Поднять всех?</div><div class="hint">Снова поровну: ${vc.leaders2.map(c => esc(plT(g, c))).join(', ')}. Голосуем за то, чтобы изгнать всех. Нужно ${need} из ${eligible.length}.</div>
      <div class="row" style="justify-content:center;margin-top:12px"><div class="stepper"><button data-a="vLift" data-v="-1">−</button><input class="vnum" type="text" inputmode="numeric" value="${+V.lift || 0}" data-c="vLiftSet" aria-label="Голосов за подъём"><button data-a="vLift" data-v="1">+</button></div></div></div>
      <div class="btns"><button class="btn" data-a="voteBack" data-v="r2done">Назад</button><button class="btn gold" data-a="voteNext" data-v="liftDone">Подвести итог</button></div>`;
  }
  const exp = V.override || vc.expelled;
  return `<div class="step"><div class="st">${exp.length ? (exp.length > 1 ? 'Изгнаны' : 'Изгнан') : 'Никто не изгнан'}</div>
      <div class="rep">${bySeat(g, exp).map(e => `<div class="ln"><span class="skull">✕</span>${plH(g, e)}</div>`).join('')}</div>
      ${vc.lift != null && !V.override ? `<div class="hint">За подъём: ${vc.lift} из ${eligible.length}</div>` : ''}
      ${V.override ? '<div class="hint">Итог изменён вручную</div>' : ''}</div>
      ${V.done ? `<button class="btn ghost block" data-a="voteReset">Переголосовать</button>`
        : `<div class="btns"><button class="btn ghost" data-a="voteOverride">Изменить вручную</button><button class="btn gold" data-a="voteConfirm">Подтвердить</button></div><div class="sp"></div><button class="btn ghost block" data-a="voteReset">Переголосовать</button>`}`;
}

/* ---------- итоги партии ---------- */
const AUTO_TEXT = { maf: 'мафия не проснулась', don: 'Дон не проснулся и не нашёл Шерифа или Мстителя', third: 'не проснулся, третья сторона проиграла', civ: 'не проснулся, мирные проиграли', lawyerMaf: 'не проснулся, мафия проиграла', best: 'лучший ход' };
function autoText(x) { return `${x.v > 0 ? '+' : ''}${pts(x.v)} ${AUTO_TEXT[x.key]}${x.note ? ' (' + x.note + ')' : ''}`; }
function autoLines(g, pid) {
  if (g.status !== 'finished') return '';
  const r = L.gameResults(g, gs(g)).rows.find(x => x.pid === pid);
  return r && r.autoItems.length ? `<div class="small muted" style="margin:-4px 0 12px">Автоматически: ${r.autoItems.map(autoText).map(esc).join('; ')}</div>` : '';
}
function fateText(g, row) {
  if (row.alive) return 'Выжил';
  const d = row.death;
  if (d.cause === 'vote') return 'Изгнан ' + d.when;
  if (L.REMOVAL.includes(d.cause)) return `Удалён ${d.when}${d.cause === 'fouls' ? ' за фолы' : ''}`;
  return `Убит ${d.when}: ${deathLine(g, d)}`;
}
/* ---------- награды: значки, история, справочник ---------- */
// Награды, которые выдаёт ведущий: переключатель в карточке игрока, если его роль подходит
// Награды от ведущего: в карточке игрока — выданные и кнопка выдать ещё
function manualAwardRows(g, p) {
  const on = ((g.manualAwards || {})[p] || []).filter(k => L.AWARDS[k]);
  return `<div class="card list" style="margin-bottom:12px">${on.map(k => `<button class="li" data-a="manualAward" data-p="${p}" data-v="${k}"><img class="awi${tierCls(k)}" src="${awIcon(k)}" alt=""><span class="main"><b>${esc(L.AWARDS[k].name)}</b><br><span class="small muted">выдал ведущий · нажмите, чтобы убрать</span></span></button>`).join('')}
    <button class="li" data-a="grantSheet" data-p="${p}"><span class="main"><b>Выдать награду</b></span><span class="small muted">${I.more || '…'}</span></button></div>`;
}
const awIcon = k => asset(`icons/${L.AWARD_ICON[k]}.webp`);
// Редкость награды: обычные без выделения, редкие — янтарь, эпические — фиолет, легендарные — перламутр
const TIERS = { legendary: 'Легендарная', epic: 'Эпическая', rare: 'Редкая', common: 'Обычная' };
const TIER_RANK = { legendary: 3, epic: 2, rare: 1, common: 0 };
const tierOf = k => (L.AWARDS[k] && L.AWARDS[k].tier) || 'common';
const tierCls = k => (tierOf(k) === 'common' ? '' : ' t-' + tierOf(k));
const awCount = (x, k) => (x && ((x.awards || {})[k] || (x.titles || {})[k])) || 0;
const plural = (n, one, few, many) => { const a = n % 10, b = n % 100; return a === 1 && b !== 11 ? one : a >= 2 && a <= 4 && (b < 12 || b > 14) ? few : many; };
// Любой значок награды нажимается и открывает листок: за что даётся и где получена
function awardChips(keys, pid) {
  const counts = new Map();
  keys.forEach(k => counts.set(k, (counts.get(k) || 0) + 1));
  return [...counts].map(([k, n]) => `<span class="awc" role="button" tabindex="0" data-a="awardInfo" data-v="${k}" data-p="${pid || ''}"><img class="${tierCls(k).trim()}" src="${awIcon(k)}" alt="">${esc(L.AWARDS[k].name)}${n > 1 ? `<b class="aw-mult">×${n}</b>` : ''}</span>`).join('');
}
// Статистика за всё время — источник истории наград: у ведущего считается на телефоне, у зрителя берётся из опубликованной
function awardSource() { return typeof VIEW !== 'undefined' && VIEW ? vStatsList() : lifeList('all'); }
function evInfo(id) { return typeof VIEW !== 'undefined' && VIEW ? ((V.index || {}).evenings || []).find(x => x.id === id) || null : D.evenings[id] || null; }
function awPlace(at) {
  const ev = at && evInfo(at.e); if (!ev) return '';
  return `<button class="li" data-a="awGo" data-e="${at.e}" data-n="${at.n || ''}"><span class="main">${esc(evLabel(ev))}${at.n ? `, партия ${at.n}` : ''}<br><span class="small muted">${fmtDate(ev.created)}</span></span></button>`;
}
// Справочник: только награды, которые уже кто-то получал; до первого получения награда остаётся секретной
function awardsCatalogHTML(list) {
  if (!list) return '<div class="empty"><b>Загружаю…</b></div>';
  const keys = Object.keys(L.AWARDS).filter(k => list.some(x => awCount(x, k)));
  if (!keys.length) return '<div class="empty"><b>Наград пока нет</b>Награда появится здесь, когда её впервые кто-нибудь получит.</div>';
  const groups = Object.keys(TIERS).map(t => [t, keys.filter(k => tierOf(k) === t)]).filter(([, ks]) => ks.length);
  return `<div class="small muted" style="margin:0 4px 10px">Здесь награды, которые уже кто-то получал. Остальные откроются после первого получения.</div>
  ${groups.map(([t, ks]) => `<h2 class="tier-${t}">${TIERS[t].replace(/ая$/, 'ые')}</h2><div class="card list">${ks.map(k => {
    const holders = list.filter(x => awCount(x, k)).length, n = list.reduce((a, x) => a + awCount(x, k), 0);
    return `<button class="li" data-a="awardInfo" data-v="${k}"><img class="awi${tierCls(k)}" src="${awIcon(k)}" alt=""><span class="main"><b>${esc(L.AWARDS[k].name)}</b><br><span class="small muted">${esc(L.AWARDS[k].desc)}</span></span><span class="pts">${n}<small>${holders} ${plural(holders, 'игрок', 'игрока', 'игроков')}</small></span></button>`;
  }).join('')}</div>`).join('')}`;
}
function viewResults(g, comp) {
  const R = L.gameResults(g, gs(g), comp);
  const res = R.result;
  const aw = {}; R.awards.forEach(a => (aw[a.pid] = aw[a.pid] || []).push(a.key));
  return `<div class="step center"><div class="st ${winCls(res.winner) || ''}">${WIN_TEXT[res.winner || 'none']}</div>
    <div class="hint">${res.emergency ? 'Аварийная партия: очки и награды не начисляются' : 'Нажмите на игрока, чтобы открыть его карточку за партию'}</div></div>
  <div class="plist">${R.rows.slice().sort((a, b) => a.seat - b.seat).map(r => `<div class="prow${r.alive ? '' : ' dead'}${nickHl(r.pid)}">
    <button class="prow-m" data-a="gamePlayerCard" data-g="${g.id}" data-p="${r.pid}"><span class="seatn">${r.seat}</span>
      <span class="pinfo"><span class="pnick"><span class="k">${esc(nick(g, r.pid))}</span></span>
      <span class="pmeta"><span class="${teamCls(r.role)}">${roleH(r.role)}</span><span class="sepd"></span>${esc(fateText(g, r))}${r.fouls ? `<span class="sepd"></span>фолов ${r.fouls}` : ''}</span>
      ${r.autoItems.length ? `<span class="pmeta">${r.autoItems.map(x => esc(autoText(x))).join('<span class="sepd"></span>')}</span>` : ''}
      ${aw[r.pid] ? `<span class="aws">${awardChips(aw[r.pid], r.pid)}</span>` : ''}</span>
      <span class="pts">${pts(r.pts)}${r.bonus ? `<small>доп. ${r.bonus > 0 ? '+' : ''}${pts(r.bonus)}</small>` : ''}</span></button><button class="btn sm ghost" data-a="playerSheet" data-p="${r.pid}" aria-label="Править баллы и награды игрока">Править</button></div>`).join('')}</div>
  ${excludedHTML(g)}${canEditGame(g) && !isBlind(g) ? '<button class="btn ghost block" data-a="addSheet">Добавить игрока</button>' : ''}
  <div class="sp"></div>
  <div class="btns"><button class="btn gold" data-a="shareGameImg">Картинка партии</button><button class="btn" data-a="shareGameText">История текстом</button></div>
  <div class="sp"></div>
${(D.evenings[g.evening]||{}).closedAt ? '<div class="banner">Вечер завершён. Итоги можно исправлять.</div><button class="btn block" data-a="evView" data-v="'+g.evening+'">К вечеру</button>' : '<button class="btn gold block" data-a="newGame" data-v="prev">Следующая партия тем же составом</button><div class="sp"></div><button class="btn ghost block" data-a="newGame" data-v="empty">Следующая партия с пустого стола</button>'}`;
}

/* ---------- журнал ---------- */
function phaseSummary(g, idx, comp, forText) {
  const ph = g.phases[idx], res = comp.phases[idx];
  const sec = (forText && !isBlind(g)) || SEC();
  const out = [];
  if (ph.type === 'night' && ph.n > 0 && sec) {
    const A = ph.actions || {};
    const alive = new Set(res.aliveStart), st = gs(g);
    for (const s of st.order) {
      const a = A[s]; if (!a || (!a.t && !a.skip && !a.sleep)) continue;
      // ход на исключённого из партии игрока не показывается: его как будто не было
      if (a.t && (!gp(g, a.t) || (a.t2 && !gp(g, a.t2)))) continue;
      if (L.stepInfo(g, s, alive, ph.n, st).status !== 'active') continue;
      out.push(`${esc(L.realStepTitle(g, s, stepNames(g)))}: ${a.sleep ? '<span class="st-warn">не проснулся</span>' : a.skip ? 'пропустил' : (a.mode === 'antidote' ? 'противоядие ' : '') + esc(plT(g, a.t)) + (a.t2 ? ' и ' + esc(plT(g, a.t2)) : '')}`);
    }
    if (ph.n === 1 && ph.bestMove) for (const [v, names] of Object.entries(ph.bestMove)) if (gp(g, v)) out.push(`Лучший ход ${esc(plT(g, v))}: ${bySeat(g, names.filter(x => gp(g, x))).map(x => esc(plT(g, x))).join(', ')}`);
  }
  if (ph.type === 'day') {
    if (res.noms.length) out.push('Выставлены: ' + res.noms.map(c => esc(plT(g, c)) + (res.nomBy[c] === c ? ' (себя)' : res.nomBy[c] ? ` (от ${esc(plT(g, res.nomBy[c]))})` : '')).join(', '));
    const V = ph.vote || {};
    // при голосовании за всех — только те, за кого голосовали; воздержавшиеся — отдельно
    const tally = (cands, counts) => { counts = counts || {}; const list = res.voteStyle.all ? cands.filter(c => +counts[c]) : cands; const sum = cands.reduce((s, c) => s + (+counts[c] || 0), 0), abst = res.eligible.length - sum;
      return (list.map(c => `${esc(plT(g, c))} — ${+counts[c] || 0}`).join(', ') || 'никто') + (!res.voteStyle.multi && res.voteStyle.rest === 'abstain' && abst > 0 ? `; воздержались ${abst}` : ''); };
    if (V.r1done) out.push('Голоса: ' + tally(res.cands, V.r1));
    if (V.r2done) out.push('Переголосование: ' + tally(res.vote.leaders1, V.r2));
    if (V.liftDone) out.push(`За подъём всех: ${+V.lift || 0}`);
  }
  const ds = res.deaths.slice().sort((a, b) => gp(g, a.p).seat - gp(g, b.p).seat);
  for (const d of ds) out.push(`<span class="skull">✕</span> ${esc(plT(g, d.p))}${sec ? ': ' + esc(deathLine(g, d)) : ''}`);
  return out;
}
function viewLog() {
  ensureEvening();
  const ev = evening(); const games = eveningGames(ev);
  const g = D.games[U.jGame] || game() || games[games.length - 1];
  if (!g) return `<div class="empty"><b>Журнал пуст</b>Здесь появится ход партии: каждая ночь и день, с правкой задним числом.</div>`;
  const chips = games.length > 1 ? `<div class="row wrap" style="margin-bottom:10px">${games.map(x => `<button class="chip${x.id === g.id ? ' on' : ''}" data-a="jGame" data-v="${x.id}">Партия ${x.num}</button>`).join('')}</div>` : '';
  if (g.status === 'setup') return chips + '<div class="empty"><b>Партия ещё не началась</b></div>';
  const comp = L.compute(g, gs(g));
  const head = `<details class="card"><summary><b>Правила партии</b></summary><div class="small" style="margin-top:6px">${rulesLines(g).map(esc).join('<br>')}</div></details>
    ${g.status === 'finished' ? `<button class="btn block" data-a="logTxt" data-v="${g.id}">Скачать журнал</button><div class="sp"></div>` : ''}
    ${excludedHTML(g)}`;
  return chips + head + g.phases.map((ph, i) => {
    const events = (ph.events || []).map((e, j) => `<div class="row small"><span class="grow">${e.k === 'foul' ? 'Фол' : 'Выбыл' + (SEC() ? ` (${esc(L.CAUSES[e.cause] || '')})` : '')}: ${esc(plT(g, e.p))}</span><button class="ibtn sm" data-a="delEvent" data-g="${g.id}" data-i="${i}" data-j="${j}" aria-label="Удалить">${I.x}</button></div>`).join('');
    const sum = phaseSummary(g, i, comp);
    return `<div class="card"><div class="row"><b class="grow">${ph.type === 'night' ? (ph.n ? 'Ночь ' + ph.n : 'Нулевая ночь') : 'День ' + ph.n}</b><button class="btn sm" data-a="editPhase" data-g="${g.id}" data-i="${i}">Править</button></div>
      ${sum.length ? `<div class="small" style="margin-top:6px">${sum.join('<br>')}</div>` : ''}
      ${events ? `<div style="margin-top:6px">${events}</div>` : ''}</div>`;
  }).join('') + (g.status === 'finished' ? `<div class="card center"><b class="${winCls(g.result.winner) || ''}">${WIN_TEXT[g.result.winner || 'none']}</b>${g.result.emergency ? '<br><span class="small muted">аварийная</span>' : ''}</div>` : '');
}

/* ---------- вечер ---------- */
function placeOf(E, pid) { const x = E.all[pid]; if (!x) return null; return 1 + E.players.filter(y => y.pts > x.pts).length; }
function viewEvening() {
  ensureEvening();
  const ev = D.evenings[U.evView] || evening();
  const isCur = ev.id === D.curEvening;
  const games = eveningGames(ev);
  const E = L.eveningStats(games, gs);
  const resultOf=x=>E.results.find(r=>r.game===x)?.R.result || x.result || {};
  const others = Object.values(D.evenings).filter(x => x.id !== ev.id).sort((a, b) => b.created - a.created);
  return `
  ${ev.closedAt ? `<div class="banner">Вечер завершён · ${esc(new Date(ev.closedAt).toLocaleString('ru-RU'))}</div>` : ''}
  ${!isCur ? `<div class="banner edit"><span class="grow">Архивный вечер</span><button class="btn sm" data-a="evView" data-v="">К текущему</button></div>` : ''}
  <div class="card"><label class="field" style="margin:0"><span>Название вечера</span><input value="${esc(ev.title)}" data-c="evTitle" data-v="${ev.id}"></label><div class="small muted" style="margin-top:6px">${fmtDate(ev.created)}</div></div>
  ${evTiles(E.total, E.players.length, E.wins, eveningGames(ev).some(x => x.players.some(p => L.teamOf(p.role) === 'third')))}
  <h2>Очки вечера</h2>
  ${E.players.length ? `<div class="card list">${E.players.map(x => `<button class="li${nickHl(x.pid)}" data-a="galOpen" data-p="${x.pid}" data-v="${ev.id}">
    <span class="place">${placeOf(E, x.pid)}</span>${avatar(x.pid)}
    <span class="main"><b class="ellipsis" style="display:block">${esc(D.players[x.pid] ? D.players[x.pid].nick : '?')}</b><span class="small muted">игр ${x.games}, побед ${x.wins}</span>${x.titles.length ? `<span class="aws">${awardChips(x.titles, x.pid)}</span>` : ''}</span>
    <span class="pts">${pts(x.pts)}</span></button>`).join('')}</div>` : '<div class="card muted small">Очки появятся после первой завершённой партии.</div>'}
  <h2>Партии</h2>
  ${games.length ? `<div class="card list">${games.map(x => `<button class="li" data-a="openGame" data-v="${x.id}"><span class="main"><b>Партия ${x.num}</b><br><span class="small ${winCls(resultOf(x).winner) || 'muted'}">${x.status === 'finished' ? WIN_TEXT[resultOf(x).winner || 'none'] + (resultOf(x).emergency ? ', аварийная' : '') : x.status === 'setup' ? 'подготовка' : 'идёт'}</span></span><span class="muted small">${x.players.length} игроков</span></button>`).join('')}</div>` : '<div class="card muted small">Партий пока нет.</div>'}
  ${E.total ? `<h2>Материалы вечера</h2>
    <button class="btn gold block" data-a="galOpen" data-v="${ev.id}">Карточки и листы итогов</button><div class="sp"></div>
    <div class="small muted" style="margin:0 4px 10px">Листайте, скачивайте по одной или все сразу, правьте прямо оттуда.</div>
    <button class="btn block" data-a="shareEveText" data-v="${ev.id}">Итоги текстом</button><div class="sp"></div><button class="btn block" data-a="eveningLogTxt" data-v="${ev.id}">Скачать журнал вечера</button>` : ''}
  ${viewerLink() ? `<div class="sp"></div><button class="btn block" data-a="cloudViewer">Посмотреть как игрок</button>` : ''}
  ${Cloud.user ? `<div class="sp"></div><button class="btn block" data-a="cloudShare">Ссылка для зрителей</button>` : ''}
  ${!ev.closedAt ? `<div class="sp"></div><button class="btn block" data-a="endEvening" data-v="${ev.id}">Завершить вечер</button>` : `<div class="sp"></div><button class="btn ghost block" data-a="reopenEvening" data-v="${ev.id}">Возобновить вечер</button>`}
  ${isCur ? `<div class="sp"></div><div class="sp"></div><button class="btn ghost block" data-a="newEvening">Новый вечер</button>` : ''}
  ${others.length ? `<h2>Архив вечеров</h2><div class="card list">${others.map(x => `<button class="li" data-a="evView" data-v="${x.id}"><span class="main"><b>${esc(x.title)}</b><br><span class="small muted">${fmtDate(x.created)}, партий ${x.games.length}</span></span></button>`).join('')}</div>` : ''}`;
}

/* ---------- игроки ---------- */
function viewPlayers() {
  const st = U.stat;
  if (st.prof) return profileHTML(lifeList(st.period).find(x => x.pid === st.prof), true);
  const tabs = `<div class="seg" style="margin-bottom:12px">${[['rating', 'Рейтинг'], ['list', 'Список'], ['awards', 'Награды']].map(([k, t]) => `<button class="${st.view === k ? 'on' : ''}" data-a="statView" data-v="${k}">${t}</button>`).join('')}</div>`;
  if (st.view === 'rating') return tabs + ratingHTML(lifeList(st.period), 'lifeProf');
  if (st.view === 'awards') return tabs + awardsCatalogHTML(lifeList('all'));
  return tabs + playersList() + archivedPlayers();
}
function playersList() {
  const all = Object.values(D.players).filter(p=>!p.archived).sort((a, b) => a.nick.localeCompare(b.nick, 'ru'));
  return `<button class="btn gold block" data-a="editPlayer" data-p="">Новый игрок</button><div class="sp"></div>
  ${all.length ? `<div class="card list">${all.map(p => `<button class="li${nickHl(p.id)}" data-a="editPlayer" data-p="${p.id}">${avatar(p.id)}<span class="main"><b>${esc(p.nick)}</b>${p.favRole ? `<br><span class="small ${teamCls(p.favRole)}">любит роль «${roleH(p.favRole)}»</span>` : ''}${p.note ? `<br><span class="small muted ellipsis" style="display:block">${esc(p.note)}</span>` : ''}</span></button>`).join('')}</div>` : '<div class="empty"><b>Список пуст</b>Игроки сохраняются между вечерами вместе с фото.</div>'}`;
}
// Убранные игроки остаются в истории партий; их можно вернуть
function archivedPlayers() {
  const archived = Object.values(D.players).filter(p => p.archived);
  return archived.length ? `<details class="card"><summary>Убранные игроки (${archived.length})</summary>${archived.map(p => `<div class="li"><span class="main">${esc(p.nick)}</span><button class="btn sm" data-a="restorePlayer" data-p="${p.id}">Вернуть</button></div>`).join('')}</details>` : '';
}

/* ---------- настройки ---------- */
function getPath(o, path) { return path.split('.').reduce((x, k) => x && x[k], o); }
function numset(path, min, max, step) { return `<span class="numset"><input type="number" inputmode="decimal" value="${getPath(ST(), path)}" min="${min}" max="${max}" step="${step || 1}" data-c="setNum" data-v="${path}"></span>`; }
const HOTKEYS = [['timer', 'Таймер: старт и пауза', ' '], ['next', 'Далее', 'ArrowRight'], ['back', 'Назад', 'ArrowLeft'], ['phase', 'Следующая фаза', 'Enter'],
  ['foul', 'Фол, затем номер места', 'f'], ['sleep', 'Не проснулся', 'n'], ['skip', 'Пропустил', 'p'], ['mask', 'Скрыть всё ночью', 'h'], ['secret', 'Тайная информация', 'e'], ['undo', 'Отменить', 'ctrl+z']];
const keyOf = id => (D.ui.keys || {})[id] ?? HOTKEYS.find(h => h[0] === id)[2];
const keyName = k => ({ ' ': 'Пробел', ArrowRight: '→', ArrowLeft: '←', ArrowUp: '↑', ArrowDown: '↓', Enter: 'Enter', Escape: 'Esc', '': 'нет' }[k] ?? k.replace('ctrl+', 'Ctrl+').toUpperCase());
function customSeg(key, opts) { const cur = (D.ui.custom || {})[key] || null; return `<div class="seg wrap">${opts.map(([k, t]) => `<button class="${cur === k ? 'on' : ''}" data-a="customSet" data-k="${key}" data-v="${k || ''}">${t}</button>`).join('')}</div>`; }
function viewSettings() {
  const st = ST(), mode = curMode();
  const sel = (path, opts) => `<select class="inp" data-c="setSel" data-v="${path}">${opts.map(([k, t]) => `<option value="${k}" ${getPath(st, path) === k ? 'selected' : ''}>${t}</option>`).join('')}</select>`;
  const sw = (path, label, on) => `<button class="li" data-a="setToggle" data-v="${path}"><span class="main">${label}</span><span class="sw${(on ?? getPath(st, path)) ? ' on' : ''}"></span></button>`;
  const uisw = (key, label, note) => `<button class="li" data-a="uiToggle" data-v="${key}"><span class="main">${label}${note ? `<br><span class="small muted">${note}</span>` : ''}</span><span class="sw${uiOn(key) ? ' on' : ''}"></span></button>`;
  const seg = (key, opts) => `<div class="seg">${opts.map(([k, t]) => `<button class="${D.ui[key] === k ? 'on' : ''}" data-a="uiSet" data-k="${key}" data-v="${k}">${t}</button>`).join('')}</div>`;
  const look = [['maf', 'Мафия'], ['civ', 'Мирный'], ['third', 'Третья сторона']];
  const civRoles = L.ROLE_ORDER.filter(r => L.teamOf(r) === 'civ' && r !== 'civ' && r !== 'avenger');
  const bmKeys = Object.keys(st.bestMove).sort((a, b) => a - b);
  const desktop = matchMedia('(hover: hover) and (pointer: fine)').matches;
  return `
  ${installBtn() ? `<h2>Приложение</h2>${installBtn()}` : ''}
  <h2>Статистика</h2>
  <button class="btn block" data-a="monthOpen">Итоги месяца и сезона<br><span class="small muted" style="font-weight:500">партии, победы сторон, лучшие за месяц и сезон, картинки</span></button>
  <h2>Оформление</h2>
  <div class="themes two">${Object.entries(THEMES).filter(([k]) => !THEMES[k].hidden || themeId() === k).map(([k, t]) => `<button class="theme th-p-${k}${themeId() === k ? ' on' : ''}" data-a="themeSet" data-v="${k}"><span class="sw3"><i></i><i></i><i></i></span><b>${t.name}</b></button>`).join('')}</div>
  <details class="card fine"${U.fineOpen || (D.ui.custom && (D.ui.custom.shape || D.ui.custom.font)) ? ' open' : ''}><summary>Тонкая настройка темы</summary>
    <div class="small muted" style="margin:10px 0 6px">Форма</div>${customSeg('shape', [[null, 'Как в теме'], ['round', 'Скруглённая'], ['square', 'Угловатая']])}
    <div class="small muted" style="margin:12px 0 6px">Шрифт</div>${customSeg('font', [[null, 'Как в теме'], ['normal', 'Обычный'], ['narrow', 'Узкий'], ['pixel', 'Пиксельный']])}
    <div class="small muted" style="margin:12px 0 6px">Дополнительные темы</div><div class="row wrap">${Object.entries(THEMES).filter(([, t]) => t.hidden).map(([k, t]) => `<button class="chip${themeId() === k ? ' on' : ''}" data-a="themeSet" data-v="${themeId() === k ? 'classic' : k}">${t.name}${themeId() === k ? ': выключить' : ''}</button>`).join('')}</div></details>
  <div class="card list">${uisw('sound', 'Звук', 'Сигналы таймера и голосовые подсказки («Город засыпает…»). Вибрация в конце времени остаётся')}</div>
  <div class="card list">${uisw('roleIcons', 'Иконки ролей', 'Маленькая иконка после названия роли в приложении и на картинках')}</div>
  <div class="card list">${uisw('maskNight', 'Скрывать всё каждую ночь', 'Шаги выглядят одинаково, отсутствующие роли не выдают себя, результат проверки виден только при удержании')}</div>
  <h2>Режим мафии</h2>
  <div class="seg">${MODE_IDS.map(m => `<button class="${mode === m ? 'on' : ''}" data-a="modeSet" data-v="${m}">${L.MODES[m].name}</button>`).join('')}</div>
  <div class="small muted" style="margin:8px 4px 10px">${esc(L.MODES[mode].about)} ${liveGame() ? `Это режим текущей партии ${liveGame().num}: правки ниже сразу действуют в ней и в новых партиях. Уже проведённые голосования не пересчитываются.` : 'Новые партии создаются в выбранном режиме.'} У каждого режима свои настройки.</div>
  <div class="card"><div class="small muted" style="margin-bottom:8px">Роли в этом режиме</div><div class="row wrap">${L.ROLE_ORDER.filter(r => r !== 'civ').map(r => `<button class="chip${st.roles.includes(r) ? ' on' : ''}" data-a="modeRole" data-v="${r}">${roleH(r)}</button>`).join('')}</div>
    <button class="btn sm ghost" style="margin-top:10px" data-a="modeReset">Сбросить режим к стандартным настройкам</button></div>
  <div class="small muted" style="margin:12px 4px 6px">Названия ролей в этом режиме</div>
  <div class="seg">${Object.entries(L.ROLE_SETS).map(([k, x]) => `<button class="${st.roleSet === k ? 'on' : ''}" data-a="setSel" data-p="roleSet" data-v="${k}">${x.name}</button>`).join('')}</div>
  <div class="small muted" style="margin:6px 4px 0">${st.roleSet === 'village' ? 'Участковый, Фельдшер, Гопота, Пахан… ' : ''}Любую роль можно переименовать в расширенных настройках.</div>
  <h2>Очки</h2>
  <div class="card"><table class="sc"><tr><td></td><td>Победа</td><td>Поражение</td></tr>
    ${[['civ', 'Мирные'], ['maf', 'Мафия'], ['third', 'Третья сторона']].map(([k, t]) => `<tr><td class="team-${k}">${t}</td><td>${numset('scoring.win.' + k, -10, 10, 0.1)}</td><td>${numset('scoring.loss.' + k, -10, 10, 0.1)}</td></tr>`).join('')}</table>
    <div class="li" style="padding:10px 0 0"><span class="main">Удаление (фолы или ведущий)</span>${numset('scoring.removed', -10, 10, 0.1)}</div></div>
  <div class="card list">${sw('scoring.emergencyZero', 'Аварийная партия без очков')}</div>
  <h2>Таймеры, секунды</h2>
  <div class="card list">
    ${sw('timers.on', 'Играть с таймером')}${st.timers.on === false ? '' : `
    <div class="li"><span class="main">Мафия ночью</span>${numset('timers.nightMafia', 5, 300)}</div>
    <div class="li"><span class="main">Остальные ночные действия</span>${numset('timers.nightAction', 5, 300)}</div>
    <div class="li"><span class="main">Речь</span>${numset('timers.speech', 10, 600)}</div>
    <div class="li"><span class="main">Последнее слово</span>${numset('timers.last', 10, 600)}</div>
    <div class="li"><span class="main">Оправдание в попиле</span>${numset('timers.just', 10, 600)}</div>
    ${st.roles.includes('avenger') ? `<div class="li"><span class="main">Мститель думает<br><span class="small muted">потом можно забрать случайного</span></span>${numset('timers.avenger', 5, 300)}</div>` : ''}
    ${st.balagan !== 'off' ? `<div class="li"><span class="main">Балаган</span>${numset('timers.balagan', 10, 1800)}</div>` : ''}`}</div>
  <h2>Балаган</h2>
  <div class="seg wrap">${[['off', 'Нет'], ['morning', 'До речей'], ['evening', 'Перед голосованием'], ['both', 'До и после речей'], ['only', 'Вместо речей']].map(([k, t]) => `<button class="${st.balagan === k ? 'on' : ''}" data-a="setSel" data-p="balagan" data-v="${k}">${t}</button>`).join('')}</div>
  <div class="small muted" style="margin:6px 4px 10px">Балаган — общее обсуждение, говорить может любой. Выставлять можно в любой момент до голосования: блок «Выставления» внизу экрана дня.</div>
  <h2>Голосование</h2>
  <div class="card list">${sw('vote.all', 'Голосование за всех<br><span class="small muted">Никого не выставляют. На голосовании ведущий по порядку мест называет всех живых и вносит голоса за каждого</span>')}
    ${sw('vote.multi', 'Можно голосовать за нескольких<br><span class="small muted">Каждый поднимает руку сколько угодно раз</span>')}</div>
  ${st.vote.multi ? '' : `<div class="small muted" style="margin:0 4px 6px">Кто не проголосовал</div>
  <div class="seg">${[['last', 'Голос последнему'], ['abstain', 'Воздерживается']].map(([k, t]) => `<button class="${st.vote.rest === k ? 'on' : ''}" data-a="setSel" data-p="vote.rest" data-v="${k}">${t}</button>`).join('')}</div>
  <div class="small muted" style="margin:6px 4px 10px">${st.vote.rest === 'abstain' ? 'Неотданные голоса считаются воздержавшимися и никому не достаются.' : 'При подведении итога неотданные голоса добавляются последнему кандидату.'}</div>`}
  <h2>Фолы</h2>
  <div class="card list">${sw('fouls.on', 'Играть с фолами')}${st.fouls.on === false ? '' : `
    <div class="li"><span class="main">Лишение речи на фоле</span>${numset('fouls.silence', 1, 10)}</div>
    <div class="li"><span class="main">Удаление на фоле</span>${numset('fouls.remove', 1, 10)}</div>`}</div>
  <div class="small muted" style="margin:-4px 4px 10px">${st.fouls.on === false ? 'Партии идут без фолов: кнопок фола нет, награды за фолы не выдаются.' : 'Если выключить, партии пойдут без фолов, и награды за фолы выдаваться не будут.'} Переключатель действует и на текущую партию; одну партию можно переключить отдельно в её меню «⋯».</div>
  <h2>Ночь</h2>
  <div class="card list">${sw('call.absent', 'Называть роли, которых нет за столом')}</div>
  <div class="small muted" style="margin:-4px 4px 10px">Если выключить, ночью звучат только роли из раздачи. Выбывшие роли называются всё равно.</div>
  <div class="card list">${L.modeSteps(st).map((s, i, vis) => `<div class="li"><span class="place">${i + 1}</span><button class="main" style="text-align:left" data-a="callStep" data-v="${s}">${esc(L.modeStepTitle(s, st, r => customName(r, mode)))}<br><span class="small ${st.call.off.includes(s) ? 'st-warn' : 'muted'}">${st.call.off.includes(s) ? 'не называть' : 'называть'}</span></button>
    <button class="ibtn" data-a="orderMove" data-v="${i}" data-d="-1" ${i ? '' : 'disabled'} aria-label="Выше">${I.up}</button>
    <button class="ibtn" data-a="orderMove" data-v="${i}" data-d="1" ${i < vis.length - 1 ? '' : 'disabled'} aria-label="Ниже">${I.down}</button></div>`).join('')}</div>
  <button class="btn ghost block" data-a="advToggle" style="margin-top:18px">${U.advOpen ? 'Скрыть расширенные настройки' : 'Расширенные настройки'}</button>
  ${U.advOpen ? `<div class="small muted" style="margin:8px 4px 0">Автоминусы, лучший ход, особенности ролей, несовместимые роли, концовки, названия ролей и горячие клавиши.</div>
  <h2>Автоминусы за «не проснулся»</h2>
  <div class="card list">${sw('auto.on', 'Начислять автоминусы')}</div>
  ${st.auto.on === false ? '' : `<div class="card list">
    <div class="li"><span class="main">Мафия не проснулась, мафия проиграла<br><span class="small muted">каждому живому игроку мафии</span></span>${numset('auto.maf', -10, 10, 0.1)}</div>
    <div class="li"><span class="main">Дон не проснулся и за игру не нашёл Шерифа или Мстителя</span>${numset('auto.don', -10, 10, 0.1)}</div>
    <div class="li"><span class="main">Третья сторона не проснулась и проиграла</span>${numset('auto.third', -10, 10, 0.1)}</div>
    <div class="li"><span class="main">Адвокат мафии не проснулся, мафия проиграла</span>${numset('auto.lawyerMaf', -10, 10, 0.1)}</div>
    <div class="li"><span class="main">Мирная роль не проснулась, мирные проиграли</span>${numset('auto.civ', -10, 10, 0.1)}</div>
    <div style="padding:4px 0 12px"><div class="small muted" style="margin-bottom:8px">Какие мирные роли считаются</div><div class="row wrap">${civRoles.map(r => `<button class="chip${st.auto.civRoles.includes(r) ? ' on' : ''}" data-a="civRole" data-v="${r}">${roleH(r)}</button>`).join('')}</div></div></div>
  <div class="small muted" style="margin:-4px 4px 10px">Срабатывает за каждую ночь отдельно, суммы складываются.</div>`}
  <h2>Лучший ход</h2>
  <div class="card list">${sw('bestOn', 'Лучший ход первому убитому')}</div>
  ${st.bestOn === false ? '' : `<div class="card"><div class="small muted" style="margin-bottom:8px">Строка — сколько не мирных в игре, столбец — сколько угадано</div>
    <table class="sc"><tr><td></td>${[1, 2, 3, 4, 5].map(h => `<td>${h}</td>`).join('')}</tr>
    ${bmKeys.map(k => `<tr><td>${k}</td>${[0, 1, 2, 3, 4].map(h => `<td>${h < st.bestMove[k].length ? numset(`bestMove.${k}.${h}`, -10, 10, 0.1) : ''}</td>`).join('')}</tr>`).join('')}</table></div>`}
  <h2>Роли</h2>
  <div class="card"><label class="field"><span>Шериф видит Маньяка, Сталкера и Алхимика как</span>${sel('view.sheriffThird', look)}</label>
    ${[['chemist', 'Противоядие Химика'], ['alchemist', 'Противоядие Алхимика']].filter(([r]) => st.roles.includes(r)).map(([r, t]) => `<label class="field"><span>${t}</span>${sel('antidote.' + r, [['antidote', 'Только снимает яд'], ['heal', 'Лечит как Доктор']])}</label>`).join('')}
    <div class="li" style="padding:0"><span class="main">Сталкер просыпается с ночи</span>${numset('stalkerStart', 2, 10)}</div></div>
  <div class="card list"><div class="small muted" style="padding:10px 0 4px">Мститель забирает игрока, если его:</div>
    ${sw('avenger.night', 'Убили ночью')}${sw('avenger.vote', 'Изгнали голосованием')}${sw('avenger.fouls', 'Удалили за фолы')}${sw('avenger.manual', 'Убрал ведущий')}</div>
  <h2>Несовместимые роли</h2>
  <div class="card list">${sw('pairs.chemistAvenger', 'Химик и Мститель не бывают в одной партии')}${sw('pairs.journalistAvenger', 'Журналист и Мститель не бывают в одной партии')}</div>
  <div class="small muted" style="margin:-4px 4px 10px">Если включено и Мститель погиб, Химика ночью больше не называют: всем ясно, что его в партии нет.</div>
  <h2>Победа третьей стороны утром</h2>
  <div class="card list">${sw('endings.thirdDuel', 'Один на один с любым игроком')}${sw('endings.thirdVsTwo', 'Против двух мирных')}</div>
  <div class="small muted" style="margin:-4px 4px 10px">Маньяк, Сталкер или Алхимик. Проверяется утром, после итогов ночи.</div>
  <h2>Названия ролей</h2>
  <div class="card">${st.roles.map(r => { const own = (modeStore(mode).roleNames || {})[r] || '', base = (L.ROLE_SETS[st.roleSet] || L.ROLE_SETS.plain).names[r] || L.ROLES[r].name;
      return `<label class="field"><span>${esc(L.ROLES[r].name)}</span><input value="${esc(own)}" placeholder="${esc(base)}" data-c="roleName" data-v="${r}"></label>`; }).join('')}
    <div class="small muted">Набор названий — для этого режима. Своё название в поле важнее набора; пустое поле — название из набора (оно видно серым).</div></div>
  ${desktop ? `<h2>Горячие клавиши</h2>
  <div class="card list">${HOTKEYS.map(([id, label]) => `<div class="li"><span class="main">${label}</span><button class="btn sm${U.keyWait === id ? ' gold' : ''}" data-a="keyAssign" data-v="${id}">${U.keyWait === id ? 'Нажмите клавишу…' : esc(keyName(keyOf(id)))}</button></div>`).join('')}</div>
  <div class="small muted" style="margin:-4px 4px 10px">Нажмите на клавишу справа, затем новую. Esc — убрать сочетание.</div>` : ''}
  ` : ''}
  <h2>Зрители по ссылке</h2>
  ${cloudSection()}
  <h2>Данные</h2>
  <div class="card small muted">На этом телефоне хранится рабочая база и автокопии. При подключении к клубу данные также синхронизируются с облаком. Файл копии поможет восстановиться на другом устройстве.</div>
  <div class="btns"><button class="btn" data-a="exportData">Сохранить копию</button><button class="btn" data-a="importData">Загрузить копию</button></div>
  <div class="sig flick" data-flick="MIHSTA">Ведущий мафии by Mihsta</div><div class="ver center">версия ${BUILD}</div>`;
}

/* ---------- листы ---------- */
function openSheet(s) { U.sheet = s; renderSheet(); }
function closeSheet() { U.sheet = null; renderSheet(); }
function renderSheet() {
  const L2 = $('#layer'); const s = U.sheet;
  if (!s || !SHEETS[s.type]) { L2.innerHTML = ''; return; }
  const old = L2.querySelector('.sb'); const scroll = old ? old.scrollTop : 0;
  const [title, body] = SHEETS[s.type](s);
  L2.innerHTML = `<div class="scrim" data-a="closeSheet"></div><div class="sheet${s._shown ? ' still' : ''}" role="dialog" aria-label="${esc(title)}"><div class="sh"><b>${esc(title)}</b><button class="ibtn" data-a="closeSheet" aria-label="Закрыть">${I.x}</button></div><div class="sb">${body}</div></div>`;
  const sb = L2.querySelector('.sb'); if (sb && s._shown) sb.scrollTop = scroll;
  s._shown = true;
  if (s.after) { const f = s.after; s.after = null; f(); }
}
const causeBtns = (list, a, p) => `<div class="menu">${list.map(([k, t]) => `<button data-a="${a}" data-p="${p}" data-v="${k}">${t}</button>`).join('')}</div>`;
function bonusDraftValue(s) {
  const text=String(s && s.bonusText || '').trim().replace(',', '.').replace('−','-');
  if (!/^[+-]?(?:\d+(?:\.\d*)?|\.\d+)$/.test(text)) return null;
  const n=Math.round(Number(text)*100)/100; return Number.isFinite(n) ? n : null;
}
function nominationRecords(ph,res) {
  const seq=[];
  res.order.forEach((by,k)=>{ const t=((ph.speeches||{})[by]||{}).nom; if(t!=null) seq.push({source:'speech',by,t,key:2*k+1}); });
  (ph.extraNoms||[]).forEach((x,index)=>{if(x && x.t!=null && x.by!=null) seq.push({...x,source:'extra',index,key:2*(x.slot||0)});});
  const seen=new Set(); return seq.sort((a,b)=>a.key-b.key).filter(x=>{if(seen.has(x.t))return false;seen.add(x.t);return true;});
}
function nominationOpen(source,by,target,index) {
  const {g,idx,comp,ph}=dayCtx(); if(ph.type!=='day')return;
  const items=dayItems(g,idx,comp),pos=clamp(ph.pos||0,0,items.length-1);
  const original=source==='speech' ? ((ph.speeches||{})[by]||{}).nom||null : index!=null ? JSON.stringify((ph.extraNoms||[])[index]) : null;
  openSheet({type:'nomination',gid:g.id,phase:ph.id,source,by:by||null,target:target||null,index,original,
    slot:items.slice(0,pos+1).filter(x=>x.k==='speech').length,chooseBy:!by});
}
const SHEETS = {
  endEvening(s) {
    const ev=D.evenings[s.eid]; if (!ev) return ['Вечер','Вечер не найден'];
    const running=eveningGames(ev).filter(g=>g.status==='running');
    return ['Завершить вечер', running.length ? `<div class="warn">Сначала завершите идущие партии: выберите итог через меню «⋯». Новый вечер создавать не нужно.</div><div class="menu">${running.map(g=>`<button data-a="openGame" data-v="${g.id}">Партия ${g.num} — перейти</button>`).join('')}</div>` :
      '<p>Вечер будет отмечен завершённым. Итоги, карточки и журнал останутся доступными. Новый вечер не создаётся.</p><p class="small muted">Для продолжения можно будет нажать «Возобновить вечер». Подготовленные партии не запускаются, пока вечер завершён.</p><button class="btn gold block" data-a="endEveningCommit">Завершить вечер</button>'];
  },
  nomination(s) {
    const {g,idx,comp,ph,res}=dayCtx();
    if(g.id!==s.gid || ph.id!==s.phase)return ['Выставление','<div class="warn">Партия изменилась. Откройте окно заново.</div>'];
    if(s.voteConfirm) return ['Исправить выставление', `<div class="warn">Выставления меняются после заполнения голосования. Старые голоса и итог голосования будут сброшены. Проведите голосование заново.</div><div class="sp"></div><button class="btn gold block" data-a="nomSaveConfirmed">Сбросить голосование и ${s.pendingClear ? 'убрать выставление' : 'сохранить'}</button><div class="sp"></div><button class="btn block" data-a="closeSheet">Отмена</button>`];
    const own=nominationRecords(ph,res).find(x=>s.source==='speech' ? x.source==='speech' && x.by===s.by : x.source==='extra' && x.index===s.index);
    const taken=res.noms.filter(x=>!own || x!==own.t);
    const allowed=[...new Set(aliveFor(g,idx,comp).concat(own ? [own.by,own.t] : []))];
    const grid=actor=>'<div class="nom-grid">'+g.players.filter(p=>allowed.includes(p.pid)).map(p=>{
      const disabled=!actor && taken.includes(p.pid),on=p.pid===(actor ? s.by : s.target);
      return `<button class="nom-choice${on ? ' on' : ''}" data-a="${actor ? 'nomBy' : 'nomTarget'}" data-p="${p.pid}" ${disabled ? 'disabled' : ''}><b>${p.seat}</b><span>${esc(nick(g,p.pid))}</span>${disabled ? '<small>уже выставлен</small>' : !actor && p.pid===s.by ? '<small>себя</small>' : ''}</button>`;
    }).join('')+'</div>';
    return ['Выставление',`<div class="row line"><span class="grow">Кто: <b>${s.by ? esc(plT(g,s.by)) : 'выберите игрока'}</b></span>${s.source==='extra' && s.by ? '<button class="btn sm" data-a="nomChooseBy">Изменить</button>' : ''}</div>
      ${s.chooseBy ? grid(true) : '<h3>Кого выставляет</h3>'+grid(false)}
      <div class="sp"></div><div class="small muted">${s.target ? esc(plT(g,s.by))+' → '+esc(plT(g,s.target)) : 'Выберите игрока, затем сохраните.'}</div><div class="sp"></div>
      <button class="btn gold block" data-a="nomSave" ${!s.by || !s.target || s.chooseBy ? 'disabled' : ''}>Сохранить выставление</button>
      ${s.original ? '<div class="sp"></div><button class="btn block danger" data-a="nomClear">Убрать выставление</button>' : ''}`];
  },
  picker(s) {
    const g = game();
    const list = s.showAll && s.all ? s.all : s.list;
    const sel = s.selected || [];
    const rows = g.players.filter(p => list.includes(p.pid)).sort((a, b) => a.seat - b.seat).map(p =>
      `<button class="${sel.includes(p.pid) || s.current === p.pid ? 'on' : ''}${s.list.includes(p.pid) ? '' : ' dim'}${nickHl(p.pid)}" data-a="pk" data-p="${p.pid}"><span class="seatn">${p.seat}</span><span class="k">${esc(nick(g, p.pid))}</span>${s.self === p.pid ? '<span class="small muted">себя</span>' : ''}</button>`).join('');
    return [s.title, `<div class="numin"><input id="pkNum" type="tel" inputmode="numeric" placeholder="Номер места" data-i="pkNum" autocomplete="off"><button class="btn gold" data-a="pkNumGo">OK</button></div>
      <div class="picklist">${rows || '<span class="muted">Никого нет</span>'}</div><div class="sp"></div>
      <div class="btns">${s.none ? `<button class="btn" data-a="pkNone">${esc(s.none)}</button>` : '<span></span>'}${s.all ? `<button class="btn ghost" data-a="pkAll">${s.showAll ? 'Только живые' : 'Показать всех'}</button>` : '<span></span>'}</div>
      ${s.multi ? `<div class="sp"></div><button class="btn gold block" data-a="pkDone">Готово${s.limit ? ` (${s.selected.length} из ${s.limit})` : ''}</button>` : ''}`];
  },
  player(s) {
    const g = game(), p = s.p, P = gp(g, p);
    if (g.status === 'setup') return [plT(g, p), `<div class="menu">
      <button data-a="renameSheet" data-p="${p}">Переименовать</button>
      <button data-a="editPlayer" data-p="${p}">Фото и профиль</button>
      <button data-a="roleSheet" data-p="${p}">Роль: ${roleH(P.role)}</button>
      <button class="danger" data-a="removeFromGame" data-p="${p}">Убрать из партии</button></div>`];
    const comp = L.compute(g, gs(g)), S = comp.S, idx = viewIdx(g), ph = g.phases[idx];
    const alive = S.alive.has(p);
    let nomBtn = '';
    if (ph.type === 'day' && alive && isLive(g, idx)) {
      const items = dayItems(g, idx, comp); const it = items[clamp(ph.pos || 0, 0, items.length - 1)];
      if (it && it.k === 'speech' && S.alive.has(it.p)) nomBtn = `<button class="btn gold block" data-a="nomFromSheet" data-p="${p}" data-s="${it.p}">${it.p === p ? 'Выставил себя' : 'Выставлен игроком ' + esc(plT(g, it.p))}</button><div class="sp"></div>`;
    }
    const d = S.deaths[p]; const bonus = +((g.bonus || {})[p] || 0);
    if (s.bonusBase === undefined) { s.bonusBase = bonus; s.bonusText = pts(bonus); s.bonusGid = g.id; }
    return [plT(g, p), `
      ${!alive && d ? `<div class="warn">${esc(deathShort(g, d))}</div>` : ''}
      ${nomBtn}
      ${L.foulsOn(g) ? `<div class="row line"><span class="grow">Фолы ${fdash(S.fouls[p] || 0, S.foulsCleared[p])}${S.foulsTotal[p] !== S.fouls[p] ? ` <span class="small muted">всего ${S.foulsTotal[p]}</span>` : ''}</span>
        <div class="stepper"><button data-a="foulMinus" data-p="${p}" aria-label="Снять фол">−</button><b>${S.fouls[p] || 0}</b><button data-a="foul" data-p="${p}" aria-label="Фол">+</button></div></div>` : ''}
      ${g.status==='finished' && comp.clownWin?.reason==='vote' ? '<div class="warn">Клоун изгнан: ему 1 очко, остальным 0. Дополнительные баллы и автоматические поправки не учитываются.</div>' : `<div class="row line"><span class="grow">Доп. баллы ±<br><span class="small muted">можно ввести с минусом</span></span>
        <div class="stepper"><button data-a="bonusStep" data-p="${p}" data-v="-0.1" aria-label="Минус 0,1">−</button><input class="vnum bnum" type="text" inputmode="decimal" value="${esc(s.bonusText)}" data-i="bonusDraft" aria-label="Доп. баллы"><button data-a="bonusStep" data-p="${p}" data-v="0.1" aria-label="Плюс 0,1">+</button></div><button class="ibtn" data-a="bonusFlip" data-p="${p}" aria-label="Сменить знак">±</button></div>
      <button class="btn gold block" data-a="bonusSave">Сохранить очки</button><div class="small muted" style="margin:8px 0 16px">Изменения очков сохраняются этой кнопкой.</div>`}
      ${autoLines(g, p)}
      ${manualAwardRows(g, p)}
      <div class="menu">
        ${(SEC() || g.suppressEnd || g.status === 'finished') && !isBlind(g) ? `<button data-a="roleSheet" data-p="${p}">Роль: <span class="${teamCls(P.role)}">${roleH(P.role)}</span></button>` : ''}
        <button data-a="renameSheet" data-p="${p}">Переименовать</button>
        ${isBlind(g) ? '' : `<button data-a="replaceSheet" data-p="${p}">Заменить другим игроком<br><span class="small muted">место, роль и ходы перейдут к нему</span></button>`}
        ${alive ? `<button class="danger" data-a="killSheet" data-p="${p}">Убрать из игры<br><span class="small muted">выбыл по ходу партии: решение ведущего, удаление, фолы</span></button>` : `<button data-a="revive" data-p="${p}">Оживить игрока</button>`}
        ${isBlind(g) ? '' : `<button class="danger" data-a="excludeSheet" data-p="${p}">Исключить из партии<br><span class="small muted">как будто не играл: уйдёт из журнала и очков</span></button>`}</div>`];
  },
  rename(s) {
    return ['Переименовать', `<label class="field"><span>Новый ник</span><input id="rnIn" value="${esc(s.nick)}" data-i="rnIn" autocomplete="off" enterkeyhint="done"></label>
      <div class="small muted" style="margin-bottom:12px">Ник поменяется во всех партиях и карточках.</div>
      <button class="btn gold block" data-a="renameDo">Сохранить</button>`];
  },
  kill(s) {
    const g = game();
    return ['Убрать ' + plT(g, s.p), causeBtns([['manual', 'Решение ведущего'], ['removed', `Удалён ведущим (${pts(ST().scoring.removed)})`], ...(L.foulsOn(g) ? [['fouls', 'Удалён за фолы']] : []), ['avenger', 'Забран Мстителем'], ['vote', 'Изгнан голосованием']], 'killDo', s.p)];
  },
  nightCause(s) {
    return ['Причина: ' + plT(game(), s.p), causeBtns([['mafia', 'Выстрел мафии'], ['maniac', 'Маньяк'], ['stalker', 'Сталкер'], ['poison', 'Яд Химика'], ['manual', 'Решение ведущего']], 'nightDeathDo', s.p)];
  },
  role(s) {
    const g = game(); const P = gp(g, s.p);
    const pool = L.ROLE_ORDER.filter(r => r === 'civ' || ST().roles.includes(r) || r === P.role);
    return ['Роль: ' + plT(g, s.p), `<div class="rolegrid">${pool.map(r => `<button class="${L.teamOf(r)}${P.role === r ? ' on' : ''}" data-a="setRole" data-p="${s.p}" data-v="${r}">${roleH(r)}</button>`).join('')}</div>`];
  },
  // Добавление в состав; с s.replace — выбор игрока на замену
  add(s) {
    const g = game();
    return [s.replace ? 'Заменить ' + plT(g, s.replace) : 'Добавить игроков', `${s.replace ? '<div class="small muted" style="margin-bottom:8px">Новый игрок займёт это место с той же ролью, ходами, фолами и баллами.</div>' : g.status !== 'setup' ? '<div class="small muted" style="margin-bottom:8px">Игрок войдёт в партию мирным жителем и будет в игре до конца. Роль и выбывание можно поправить в его меню.</div>' : ''}<input class="inp" id="addSearch" placeholder="Поиск или новый ник" data-i="search" value="${esc(U.search)}" autocomplete="off" enterkeyhint="done"><div class="sp"></div><div id="addList">${addListHTML()}</div>`];
  },
  random(s) {
    const g = game(); const n = g.players.length;
    const sum = Object.values(s.counts).reduce((a, b) => a + b, 0);
    return ['Раздать роли случайно', `<div class="small muted" style="margin-bottom:8px">Остальным достанется «Мирный житель». Игроков ${n}, особых ролей ${sum}.</div>
      <div class="list">${L.ROLE_ORDER.filter(r => r !== 'civ' && ST().roles.includes(r)).map(r => `<div class="li"><span class="main ${teamCls(r)}">${roleH(r)}</span><div class="stepper"><button data-a="randStep" data-v="${r}" data-d="-1">−</button><b>${s.counts[r] || 0}</b><button data-a="randStep" data-v="${r}" data-d="1">+</button></div></div>`).join('')}</div>
      <div class="sp"></div><button class="btn gold block" data-a="randDo" ${sum <= n ? '' : 'disabled'}>Раздать</button>`];
  },
  finish(s) {
    const g = game(), comp=L.compute(g,gs(g)); if (comp.clownWin) s.winner='third';
    return [g.status === 'finished' ? 'Итог партии' : 'Завершить партию', `
      <div class="rolegrid one">${[['civ', 'Победа мирных'], ['maf', 'Победа мафии'], ['third', 'Победа третьей стороны'], ['none', 'Без победителя']].map(([k, t]) => `<button class="${k === 'none' ? '' : k}${s.winner === k ? ' on' : ''}" ${comp.clownWin && k!=='third' ? 'disabled' : ''} data-a="finWin" data-v="${k}">${t}</button>`).join('')}</div>
      <details class="fine"${L.WIN_PAIRS.includes(s.winner) ? ' open' : ''}><summary class="small">Победа двух команд — при грубом нарушении правил</summary><div class="sp"></div>
      <div class="rolegrid one">${L.WIN_PAIRS.filter(k => !k.includes('third') || isBlind(g) || g.players.some(p => L.teamOf(p.role) === 'third')).map(k => `<button class="mix${s.winner === k ? ' on' : ''}" ${comp.clownWin ? 'disabled' : ''} data-a="finWin" data-v="${k}">${WIN_TEXT[k]}</button>`).join('')}</div></details>
      <div class="sp"></div>
      <button class="li" data-a="finEmerg"><span class="main">Аварийная партия<br><span class="small muted">ошибка ведущего или нарушение правил</span></span><span class="sw${s.emergency ? ' on' : ''}"></span></button>
      <div class="sp"></div><button class="btn gold block" data-a="finDo" ${s.winner ? '' : 'disabled'}>${g.status === 'finished' ? 'Сохранить итог' : 'Завершить партию'}</button>`];
  },
  // Все действия с партией собраны здесь; набор зависит от того, на каком она этапе
  menu() {
    const g = game(); if (!g) return ['Партия', ''];
    const items = {
      setup: [],
      running: [['finishSheet', 'Завершить партию досрочно'], ['jGameTab', 'Журнал партии']],
      finished: [['finishSheet', 'Изменить итог', (g.result && g.result.winner) || 'none'], ['reopenGame', 'Вернуть в игру'], ['jGameTab', 'Журнал партии']],
    }[g.status] || [];
    items.unshift(['tab', 'Главный экран', 'home']);
    if (g.status !== 'setup' && !isBlind(g)) items.push(['addSheet', 'Добавить игрока']);
    items.push(['toggleFouls', L.foulsOn(g) ? 'Играть без фолов' : 'Играть с фолами']);
    if (g.status === 'running') { items.push(['endSuggestions', g.suppressEnd ? 'Включить подсказки завершения' : 'Отключить подсказки завершения']); items.push(['randomSheet', 'Раздать роли']); }
    if (typeof Sync !== 'undefined' && Sync.role) items.push(['versionsSheet', 'Прошлые версии']);
    if (typeof Sync !== 'undefined' && Sync.role && canEditGame(g) && Object.keys((Sync.club || {}).members || {}).length > 1) items.push(['handoverSheet', 'Передать ведение']);
    return [`Партия ${g.num}`, `<div class="menu">${items.map(([a, t, v]) => `<button data-a="${a}" data-v="${v || ''}">${t}</button>`).join('')}<button class="danger" data-a="deleteGame">Удалить партию</button></div>`];
  },
  card(s) {
    return [(D.players[s.p] || {}).nick || 'Карточка', `<div class="cardprev flick" data-flick="MXTA"><img id="cardPrev" alt="Карточка игрока"></div><div class="sp"></div>
      <button class="btn gold block" data-a="shareCardImg" data-p="${s.p}" data-v="${s.ev}">Сохранить картинку</button><div class="sp"></div>
      <button class="btn block" data-a="editPlayer" data-p="${s.p}">Фото и любимая роль</button>`];
  },
  editPlayer(s) {
    const photo = s.photo;
    return [s.p ? 'Профиль игрока' : 'Новый игрок', `<div class="center"><button data-a="photoPick" aria-label="Выбрать фото"><span class="avatar big">${photo ? `<img src="${esc(photo)}" alt="">` : '+'}</span></button>
        <div class="row" style="justify-content:center;gap:8px;margin-top:8px"><button class="btn sm" data-a="photoPick">${photo ? 'Другое фото' : 'Добавить фото'}</button>${s.photoSrc ? '<button class="btn sm" data-a="photoCrop">Кадрировать</button><button class="btn sm ghost" data-a="photoClear">Убрать</button>' : ''}</div></div><div class="sp"></div>
      <label class="field"><span>Ник</span><input id="epNick" value="${esc(s.nick)}" data-i="epNick" autocomplete="off" enterkeyhint="done"></label>
      ${s.p && D.players[s.p] && (D.players[s.p].nicks || []).length ? `<div class="small muted" style="margin:-6px 2px 12px">Прежние ники: ${D.players[s.p].nicks.slice().reverse().map(x => `${esc(x.nick)} (до ${new Date(x.until).toLocaleDateString('ru-RU')}${x.by === 'player' ? ', сменил сам' : ''})`).join(', ')}</div>` : ''}
      <label class="field"><span>Любимая роль (для карточки)</span><select data-c="epFav"><option value="">Не выбрана</option>${L.ROLE_ORDER.map(r => `<option value="${r}" ${s.favRole === r ? 'selected' : ''}>${roleName(r)}</option>`).join('')}</select></label>
      <label class="field"><span>Заметка</span><textarea id="epNote" data-i="epNote">${esc(s.note)}</textarea></label>
      <button class="btn gold block" data-a="savePlayer">Сохранить</button>
      ${s.p ? keySection(s.p) : ''}
      ${s.p ? `<div class="sp"></div><button class="btn ghost block" data-a="deletePlayer">Удалить игрока</button>` : ''}`];
  },
  text(s) {
    return [s.title, `<textarea class="inp" style="min-height:46vh;font-size:14px" readonly>${esc(s.text)}</textarea><div class="sp"></div>
      <div class="btns"><button class="btn gold" data-a="copyText">Копировать</button><button class="btn" data-a="shareText">Поделиться</button></div>`];
  },
  // Выдача награды ведущим: все награды за партию по редкости; первыми — те, что выдаются только вручную и подходят роли
  grant(s) {
    const g = game(), P = g && gp(g, s.p); if (!P) return ['Награда', ''];
    const on = (g.manualAwards || {})[s.p] || [];
    const keys = Object.keys(L.AWARDS).filter(k => !L.AWARDS[k].title)
      .sort((a, b) => (+((L.AWARDS[b].manual || []).includes(P.role)) - +((L.AWARDS[a].manual || []).includes(P.role))) || TIER_RANK[tierOf(b)] - TIER_RANK[tierOf(a)]);
    return [`Награда: ${plT(g, s.p)}`, `<div class="card list">${keys.map(k => `<button class="li" data-a="manualAward" data-p="${s.p}" data-v="${k}"><img class="awi${tierCls(k)}" src="${awIcon(k)}" alt=""><span class="main"><b>${esc(L.AWARDS[k].name)}</b><br><span class="small muted">${esc(L.AWARDS[k].cond)}</span></span><span class="sw${on.includes(k) ? ' on' : ''}"></span></button>`).join('')}</div>`];
  },
  // Листок награды: у игрока — сколько раз и где получена, без игрока — кто её получал
  award(s) {
    const A = L.AWARDS[s.v]; if (!A) return ['Награда', ''];
    const head = `<div class="awhead"><img class="${tierCls(s.v).trim()}" src="${awIcon(s.v)}" alt=""><div><div class="small tier-${tierOf(s.v)}">${TIERS[tierOf(s.v)]}${A.title ? ' · титул по итогам вечера' : ''}</div><div>${esc(A.desc)}</div></div></div><div class="awsub">Критерий получения</div><div class="small" style="margin:0 4px 14px">${esc(A.cond)}</div>`;
    const list = awardSource();
    if (!list) return [A.name, head + '<div class="small muted">Загружаю историю…</div>'];
    const x = s.p ? list.find(y => y.pid === s.p) : null;
    if (x) {
      const n = awCount(x, s.v), log = (x.awardLog || {})[s.v];
      if (!n || !log) return [A.name, head + `<div class="awsub">${esc(x.nick)}: за всё время пока не получена</div>`];
      const older = n > log.last.length;
      return [A.name, head + `<div class="awsub">${esc(x.nick)}: ${n} ${plural(n, 'раз', 'раза', 'раз')} за всё время</div>
        ${older ? `<div class="small muted" style="margin:0 4px 6px">Последние ${log.last.length}:</div>` : ''}<div class="card list">${log.last.map(awPlace).join('')}</div>
        ${older ? `<div class="small muted" style="margin:12px 4px 6px">Впервые:</div><div class="card list">${awPlace(log.first)}</div>` : ''}`];
    }
    const holders = list.filter(y => awCount(y, s.v)).sort((a, b) => awCount(b, s.v) - awCount(a, s.v) || String(a.nick).localeCompare(b.nick, 'ru'));
    return [A.name, head + (holders.length ? `<div class="awsub">Получали</div><div class="card list">${holders.map(y => `<button class="li${nickHlById(y.skin)}" data-a="awHolder" data-p="${y.pid}"><span class="main"><b>${esc(y.nick)}</b></span><span class="pts">×${awCount(y, s.v)}</span></button>`).join('')}</div>` : '<div class="small muted">Пока никто не получал.</div>')];
  },
  confirm(s) {
    return [s.title, `<div style="margin-bottom:14px">${esc(s.text)}</div><div class="btns"><button class="btn" data-a="closeSheet">Отмена</button><button class="btn ${s.danger ? 'red' : 'gold'}" data-a="confirmOk">${esc(s.ok)}</button></div>`];
  },
};
function addListHTML() {
  const g = game(); if (!g) return '';
  const rp = U.sheet && U.sheet.replace;
  // на замену не предлагаются и исключённые из этой партии: их можно только вернуть
  const inGame = new Set(g.players.map(p => p.pid).concat(rp ? (g.excluded || []).map(x => x.player.pid) : []));
  const q = U.search.trim().toLowerCase();
  const all = Object.values(D.players).filter(p => !inGame.has(p.id) && (!p.archived || q) && (!q || p.nick.toLowerCase().includes(q))).sort((a, b) => a.nick.localeCompare(b.nick, 'ru'));
  const exact = Object.values(D.players).some(p => p.nick.toLowerCase() === q);
  return `${q && !exact ? `<button class="btn gold block" data-a="${rp ? 'replaceNew' : 'addNew'}">Новый игрок «${esc(U.search.trim())}»</button><div class="sp"></div>` : ''}
    <div class="list">${all.map(p => `<button class="li" data-a="${rp ? 'replaceDo' : 'addRoster'}" data-p="${p.id}">${avatar(p.id)}<span class="main"><b>${esc(p.nick)}</b></span><span class="muted small">${rp ? 'выбрать' : isExcluded(g, p.id) ? 'вернуть' : 'добавить'}</span></button>`).join('') || `<div class="small muted" style="padding:8px 0">${q ? 'Не найдено' : 'Все игроки уже за столом'}</div>`}</div>
    ${rp ? '' : `<div class="sp"></div><div class="small muted">За столом ${g.players.length}</div>`}`;
}
function openPicker(o) { openSheet(Object.assign({ type: 'picker', selected: [], showAll: false }, o)); }
function aliveFor(g, idx, comp) { return isLive(g, idx) ? [...comp.S.alive] : comp.phases[idx].aliveStart; }
const allPids = g => g.players.map(p => p.pid);
function nextSeat(g) { const s = new Set(g.players.map(p => p.seat)); let i = 1; while (s.has(i)) i++; return i; }
// Места идут подряд с 1: когда игрок уходит из состава, номера после него сдвигаются, порядок за столом сохраняется
function renumberSeats(g) { g.players.slice().sort((a, b) => a.seat - b.seat).forEach((p, i) => { p.seat = i + 1; }); }
const editorName = () => (typeof Cloud !== 'undefined' && Cloud.user && Cloud.user.email) || 'Этот телефон';
// Исключение из партии — игрока как будто не было за столом: он уходит из состава, очков и журнала, места остальных сдвигаются.
// Это не выбывание по ходу игры («Убрать из игры»). Запись о нём, его фолы и выбывания, доп. баллы и награды
// хранятся в g.excluded с пометкой, кто и когда исключил, — чтобы игрока можно было вернуть
function excludeFromGame(g, pid) {
  const P = gp(g, pid); if (!P) return;
  const events = [];
  g.phases.forEach(ph => { if (ph.events) ph.events = ph.events.filter((e, j) => { if (e.p !== pid) return true; events.push({ ph: ph.id, j, e }); return false; }); });
  const x = { player: Object.assign({}, P, { nick: nick(g, pid) }), at: Date.now(), by: editorName(), events };
  if (g.bonus && pid in g.bonus) { x.bonus = g.bonus[pid]; delete g.bonus[pid]; }
  if (g.manualAwards && g.manualAwards[pid]) { x.awards = g.manualAwards[pid]; delete g.manualAwards[pid]; }
  g.players = g.players.filter(p => p.pid !== pid);
  (g.excluded = g.excluded || []).push(x);
  renumberSeats(g);
}
// Возврат исключённого: на прежнее место (остальные сдвигаются), с его фолами, выбываниями, баллами и наградами
function restoreToGame(g, pid) {
  const i = (g.excluded || []).findIndex(x => x.player.pid === pid); if (i < 0 || gp(g, pid)) return;
  const x = g.excluded.splice(i, 1)[0]; if (!g.excluded.length) delete g.excluded;
  const seat = clamp(x.player.seat, 1, g.players.length + 1);
  g.players.forEach(p => { if (p.seat >= seat) p.seat++; });
  g.players.push(Object.assign({}, x.player, { seat, nick: (D.players[pid] || {}).nick || x.player.nick }));
  for (const ev of x.events) { const ph = g.phases.find(p => p.id === ev.ph); if (!ph) continue; const list = ph.events = ph.events || []; list.splice(Math.min(ev.j, list.length), 0, ev.e); }
  if (x.bonus !== undefined) g.bonus = Object.assign({}, g.bonus, { [pid]: x.bonus });
  if (x.awards) g.manualAwards = Object.assign({}, g.manualAwards, { [pid]: x.awards });
  renumberSeats(g);
}
// Замена игрока: место, роль, ходы, фолы и баллы переходят к другому игроку из справочника (за столом записали не того)
function replaceInGame(g, from, to) {
  const swap = x => Array.isArray(x) ? x.map(swap) : x && typeof x === 'object' ? Object.fromEntries(Object.entries(x).map(([k, v]) => [k === from ? to : k, swap(v)])) : x === from ? to : x;
  for (const k of ['players', 'phases', 'bonus', 'manualAwards', 'auto']) if (g[k]) g[k] = swap(g[k]);
  const P = gp(g, to); if (P) P.nick = D.players[to].nick;
}
// Добавление в уже идущую или завершённую партию — исправление: оно попадает в журнал исправлений
function noteAdd(pid) { const g = game(); if (g && g.status !== 'setup') U.pendingCorrection = (isExcluded(g, pid) ? 'Игрок возвращён в партию: ' : 'Игрок добавлен в партию: ') + ((D.players[pid] || {}).nick || ''); }
const isExcluded = (g, pid) => (g.excluded || []).some(x => x.player.pid === pid);
// Исключённые видны с пометкой: в итогах и журнале, с возможностью вернуть
function excludedHTML(g) {
  const list = g.excluded || []; if (!list.length) return '';
  const showRole = !isBlind(g) && (g.status === 'finished' || SEC());
  return `<div class="card"><div class="small muted">Исключены из партии — не учитываются в составе, журнале, очках и рейтинге. Данные сохранены.</div>${list.map(x => `<div class="row line"><span class="grow">${esc((D.players[x.player.pid] || {}).nick || x.player.nick)}<br><span class="small muted">было место ${x.player.seat}${showRole ? ' · ' + roleH(x.player.role) : ''} · ${esc(x.by)}, ${esc(new Date(x.at).toLocaleString('ru-RU', { day: 'numeric', month: 'long', hour: '2-digit', minute: '2-digit' }))}</span></span>${canEditGame(g) && !isBlind(g) ? `<button class="btn sm" data-a="restoreToGame" data-g="${g.id}" data-p="${x.player.pid}">Вернуть</button>` : ''}</div>`).join('')}</div>`;
}
function confirmSheet(title, text, ok, fn, danger) { openSheet({ type: 'confirm', title, text, ok, fn, danger }); }
function editSheetFor(pid) {
  const p = D.players[pid];
  return { type: 'editPlayer', p: pid || null, nick: p ? p.nick : '', note: p ? p.note || '' : '', favRole: p ? p.favRole || '' : '', photo: p ? p.photo : null, photoSrc: p ? p.photoSrc : null, crop: p ? p.crop : null };
}

/* ---------- фото: загрузка и кадрирование ---------- */
const FRAME = 4 / 5; // пропорции кадра на карточке
function loadImage(src) { return new Promise((res, rej) => { const im = new Image(); im.onload = () => res(im); im.onerror = rej; im.src = src; }); }
async function fileToSrc(file, max) {
  if (!/^image\/(jpeg|png|webp|gif|heic|heif)$/.test(file.type) || file.size > 20000000) throw new Error('photo-size');
  const url = URL.createObjectURL(file);
  try {
    const im = await loadImage(url);
    const s = Math.min(1, max / Math.max(im.width, im.height));
    const c = document.createElement('canvas'); c.width = Math.round(im.width * s); c.height = Math.round(im.height * s);
    c.getContext('2d').drawImage(im, 0, 0, c.width, c.height);
    let quality = 0.86, src = c.toDataURL('image/jpeg', quality);
    while (src.length > 600000 && quality > 0.35) { quality -= 0.1; src = c.toDataURL('image/jpeg', quality); }
    if (src.length > 900000) throw new Error('photo-size');
    return src;
  } finally { URL.revokeObjectURL(url); }
}
// Кадр: центр (cx, cy) в долях картинки и увеличение z относительно «заполнить рамку»
function cropRect(im, crop, fw, fh) {
  const c = crop || { cx: 0.5, cy: 0.5, z: 1 };
  const scale = Math.max(fw / im.naturalWidth, fh / im.naturalHeight) * c.z;
  const w = fw / scale, h = fh / scale;
  let x = c.cx * im.naturalWidth - w / 2, y = c.cy * im.naturalHeight - h / 2;
  x = clamp(x, 0, im.naturalWidth - w); y = clamp(y, 0, im.naturalHeight - h);
  return { x, y, w, h };
}
async function makeThumb(src, crop) {
  const im = await loadImage(src);
  const r = cropRect(im, crop, 400, 500);
  const side = r.w, y = r.y + (r.h - side) * 0.35;
  const c = document.createElement('canvas'); c.width = c.height = 360;
  c.getContext('2d').drawImage(im, r.x, y, side, side, 0, 0, 360, 360);
  return c.toDataURL('image/jpeg', 0.85);
}
function openCrop(src, crop, onSave) {
  loadImage(src).then(im => { U.crop = { src, im, c: Object.assign({ cx: 0.5, cy: 0.5, z: 1 }, crop || {}), onSave }; renderCrop(); });
}
function renderCrop() {
  const el = $('#crop'), C = U.crop;
  if (!C) { el.innerHTML = ''; el.className = ''; return; }
  el.className = 'on';
  el.innerHTML = `<div class="crop-top">Двигайте фото пальцем, увеличивайте двумя пальцами</div>
    <div class="cframe" id="cframe"><img id="cimg" src="${esc(C.src)}" alt="" draggable="false"><div class="cguide"></div></div>
    <div class="crop-z"><span>−</span><input type="range" id="czoom" min="1" max="5" step="0.01" value="${C.c.z}"><span>+</span></div>
    <div class="btns crop-b"><button class="btn" data-a="cropCancel">Отмена</button><button class="btn gold" data-a="cropDone">Готово</button></div>`;
  layoutCrop();
  const fr = $('#cframe'); const pts2 = new Map(); let last = null;
  const state = () => { const a = [...pts2.values()]; if (!a.length) return null; const mx = a.reduce((s, p) => s + p.x, 0) / a.length, my = a.reduce((s, p) => s + p.y, 0) / a.length; const d = a.length > 1 ? Math.hypot(a[0].x - a[1].x, a[0].y - a[1].y) : 0; return { mx, my, d, n: a.length }; };
  fr.addEventListener('pointerdown', e => { fr.setPointerCapture(e.pointerId); pts2.set(e.pointerId, { x: e.clientX, y: e.clientY }); last = state(); });
  fr.addEventListener('pointermove', e => {
    if (!pts2.has(e.pointerId)) return; pts2.set(e.pointerId, { x: e.clientX, y: e.clientY });
    const s = state(); if (!s || !last || s.n !== last.n) { last = s; return; }
    const { scale } = cropGeom();
    C.c.cx -= (s.mx - last.mx) / (C.im.naturalWidth * scale);
    C.c.cy -= (s.my - last.my) / (C.im.naturalHeight * scale);
    if (s.n > 1 && last.d > 0) C.c.z = clamp(C.c.z * s.d / last.d, 1, 5);
    last = s; layoutCrop(); $('#czoom').value = C.c.z;
  });
  const up = e => { pts2.delete(e.pointerId); last = state(); };
  fr.addEventListener('pointerup', up); fr.addEventListener('pointercancel', up);
  fr.addEventListener('wheel', e => { e.preventDefault(); C.c.z = clamp(C.c.z * (e.deltaY < 0 ? 1.08 : 0.93), 1, 5); layoutCrop(); $('#czoom').value = C.c.z; }, { passive: false });
  $('#czoom').addEventListener('input', e => { C.c.z = +e.target.value; layoutCrop(); });
}
function cropGeom() {
  const C = U.crop, fr = $('#cframe'); const fw = fr.clientWidth, fh = fr.clientHeight;
  const scale = Math.max(fw / C.im.naturalWidth, fh / C.im.naturalHeight) * C.c.z;
  return { fw, fh, scale };
}
function layoutCrop() {
  const C = U.crop; const { fw, fh, scale } = cropGeom();
  const w = C.im.naturalWidth * scale, h = C.im.naturalHeight * scale;
  C.c.cx = clamp(C.c.cx, fw / 2 / w, 1 - fw / 2 / w); C.c.cy = clamp(C.c.cy, fh / 2 / h, 1 - fh / 2 / h);
  const img = $('#cimg'); img.style.width = w + 'px'; img.style.height = h + 'px';
  img.style.transform = `translate(${fw / 2 - C.c.cx * w}px, ${fh / 2 - C.c.cy * h}px)`;
}

/* ---------- смерть и возврат ---------- */
function phaseByWhen(g, when) { const t = when[0] === 'Н' ? 'night' : 'day', n = +when.slice(1); return g.phases.findIndex(p => p.type === t && p.n === n); }
function reviveIn(g, p) {
  const comp = L.compute(g, gs(g)); const d = comp.S.deaths[p]; if (!d) return;
  const i = phaseByWhen(g, d.when); if (i < 0) return; const ph = g.phases[i];
  const evI = (ph.events || []).map((e, j) => [e, j]).filter(([e]) => e.k === 'kill' && e.p === p).map(x => x[1]);
  if (evI.length) { ph.events.splice(evI[evI.length - 1], 1); return; }
  if (d.cause === 'fouls') { for (let j = (ph.events || []).length - 1; j >= 0; j--) if (ph.events[j].k === 'foul' && ph.events[j].p === p) { ph.events.splice(j, 1); return; } }
  if (d.cause === 'avenger' && ph.avenger) { for (const k of Object.keys(ph.avenger)) if (ph.avenger[k] === p) delete ph.avenger[k]; return; }
  if (d.cause === 'vote') { const res = comp.phases[i]; ph.vote.override = (res.expelled || []).filter(x => x !== p); return; }
  if (ph.type === 'night') { const res = comp.phases[i]; ph.deathsOverride = (ph.deathsOverride || res.proposed).filter(x => x.p !== p); }
}

/* ---------- действия ---------- */
// Голоса за кандидата: не меньше нуля; когда можно голосовать за нескольких — не больше числа голосующих
function setVotes(k, p, f) {
  const { ph, res } = dayCtx(), max = res.voteStyle.multi ? res.eligible.length : Infinity;
  mutG(() => { const V = ph.vote = ph.vote || {}; const c = V[k] = V[k] || {}; c[p] = clamp(f(+c[p] || 0), 0, max); });
}
function dayCtx() { const g = game(), idx = viewIdx(g), comp = L.compute(g, gs(g)); return { g, idx, comp, ph: g.phases[idx], res: comp.phases[idx] }; }
const ACT = {
  tab(d) { U.tab = d.v; U.sheet = null; U.setView = null; if (d.v !== 'eve') U.evView = null; render(); scrollTop(); },
  toggleSecret() { if (isBlind(game())) return toast('В партии без ведущего роли откроются после её завершения'); mut(() => { D.ui.secret = !D.ui.secret; }); toast(D.ui.secret ? 'Тайная информация видна' : 'Тайная информация скрыта'); },
  uiSet(d) { mut(() => { D.ui[d.k] = d.v; }); },
  uiToggle(d) { mut(() => { D.ui[d.v] = !uiOn(d.v); }); },
  civRole(d) { mut(() => { const l = ST().auto.civRoles.slice(); const i = l.indexOf(d.v); if (i >= 0) l.splice(i, 1); else l.push(d.v); setSetting('auto.civRoles', l); }); },
  callStep(d) { mut(() => { const l = ST().call.off.slice(); const i = l.indexOf(d.v); if (i >= 0) l.splice(i, 1); else l.push(d.v); setSetting('call.off', l); }); },
  // Режим выбирается для новых партий и сразу переключает текущую, если её ведут здесь
  modeSet(d) {
    const g = liveGame(); mut(() => { D.mode = d.v; });
    if (g && modeOf(g) !== d.v) { mutG(x => { x.mode = d.v; alignFouls(x); }, g); toast(`Партия ${g.num} теперь в режиме «${L.MODES[d.v].name}»`); }
  },
  modeRole(d) { mut(() => { const l = ST().roles.slice(); const i = l.indexOf(d.v); if (i >= 0) l.splice(i, 1); else l.push(d.v); setSetting('roles', L.ROLE_ORDER.filter(r => r === 'civ' || l.includes(r))); }); },
  modeReset() { const m = curMode(); confirmSheet('Сбросить режим?', `Все настройки режима «${L.MODES[m].name}» вернутся к стандартным: роли, очки, ночь, таймеры, голосование.`, 'Сбросить', () => { D.modes[m] = {}; settingsToGame('fouls.on'); }); },
  themeSet(d) { mut(() => { D.ui.theme = d.v; }); },
  customSet(d) { mut(() => { D.ui.custom = Object.assign({ shape: null, font: null }, D.ui.custom, { [d.k]: d.v || null }); }); },
  keyAssign(d) { U.keyWait = U.keyWait === d.v ? null : d.v; render(); },
  undo, closeSheet,
  gameMenu() { openSheet({ type: 'menu' }); },
  newGame(d) {
    if (evening() && evening().closedAt) return toast('Вечер завершён. Возобновите его или начните новый в разделе «Вечер»');
    ensureEvening(); const ev = evening();
    const prev = eveningGames(ev).slice(-1)[0];
    const id = uid();
    const previousNumbers = [...eveningGames(ev), ...Object.values(D.trash || {}).map(t => t.game).filter(g => g && g.evening === ev.id)].map(g => g.num || 0);
    const num = Math.max(0, ...previousNumbers) + 1;
    const g = { owner: (typeof Cloud !== 'undefined' && Cloud.user && Cloud.user.uid) || undefined, driver: D.device, driverName: deviceName(), id, evening: ev.id, num, created: Date.now(), status: 'setup', mode: D.mode, players: [], phases: [], bonus: {}, result: null };
    alignFouls(g);
    if (d.v !== 'empty' && prev) { g.players = prev.players.map(p => ({ pid: p.pid, seat: p.seat, role: 'civ', nick: p.nick })); renumberSeats(g); }
    D.games[id] = g; ev.games.push(id); D.curGame = id; U.viewIdx = null; U.sheet = null; U.tab = 'game';
    save(); render(); scrollTop();
  },
  addSheet() { U.search = ''; openSheet({ type: 'add' }); },
  // исключённого из этой партии добавление возвращает вместе с его данными
  addRoster(d) { if (D.players[d.p]) delete D.players[d.p].archived; noteAdd(d.p); mutG(g => { if (isExcluded(g, d.p)) restoreToGame(g, d.p); else g.players.push({ pid: d.p, seat: nextSeat(g), role: 'civ', nick: D.players[d.p].nick }); }); },
  addNew() { const n = U.search.trim(); if (!n) return; const id = newPlayer(n); U.search = ''; noteAdd(id); mutG(g => g.players.push({ pid: id, seat: nextSeat(g), role: 'civ', nick: n })); const i = $('#addSearch'); if (i) i.focus(); },
  shuffleSeats() {
    mutG(g => { const seats = g.players.map((_, i) => i + 1); for (let i = seats.length - 1; i > 0; i--) { const j = Math.floor(Math.random() * (i + 1)); [seats[i], seats[j]] = [seats[j], seats[i]]; } g.players.forEach((p, i) => { p.seat = seats[i]; }); });
    toast('Места перемешаны', true);
  },
  removeFromGame(d) { mutG(g => { g.players = g.players.filter(p => p.pid !== d.p); renumberSeats(g); }); if (U.sheet) closeSheet(); },
  excludeSheet(d) {
    const g = game(), p = d.p; if (!gp(g, p)) return;
    confirmSheet('Исключить ' + plT(g, p) + '?', 'Игрок пропадёт из состава, журнала, очков и рейтинга этой партии, как будто его не было за столом. Места остальных сдвинутся по порядку. Данные о нём сохранятся в партии с пометкой, его можно будет вернуть. Если игрок выбыл по ходу игры (убит, удалён, изгнан), выберите «Убрать из игры».', 'Исключить', () => {
      U.pendingCorrection = 'Игрок исключён из партии: ' + plT(g, p); mutG(x => excludeFromGame(x, p), g);
    }, true);
  },
  restoreToGame(d) { const g = D.games[d.g] || game(); if (!g || !isExcluded(g, d.p)) return; U.pendingCorrection = 'Игрок возвращён в партию: ' + nick(g, d.p); mutG(x => restoreToGame(x, d.p), g); },
  replaceSheet(d) { U.search = ''; openSheet({ type: 'add', replace: d.p }); },
  replaceDo(d) {
    const g = game(), from = U.sheet && U.sheet.replace; if (!g || !from || !gp(g, from)) return;
    if (gp(g, d.p) || isExcluded(g, d.p)) { toast('Этот игрок уже записан в партии'); return; }
    if (D.players[d.p]) delete D.players[d.p].archived;
    const was = plT(g, from); closeSheet();
    U.pendingCorrection = 'Замена игрока: ' + was + ' → ' + D.players[d.p].nick; mutG(x => replaceInGame(x, from, d.p));
    toast(was + ' → ' + D.players[d.p].nick, true);
  },
  replaceNew() { const n = U.search.trim(); if (!n) return; if (nickTaken(n)) { toast(`Ник «${n}» уже занят другим игроком`); return; } const id = newPlayer(n); U.search = ''; ACT.replaceDo({ p: id }); },
  roleSheet(d) { openSheet({ type: 'role', p: d.p, back: U.sheet && U.sheet.type === 'player' ? { type: 'player', p: d.p } : null }); },
  setRole(d) { if (L.teamOf(d.v)==='third' && game().players.some(p=>p.pid!==d.p && L.teamOf(p.role)==='third')) return toast('В партии может быть только один игрок третьей стороны'); const back = U.sheet.back; mutG(g => { gp(g, d.p).role = d.v; }); if (back) openSheet(back); else closeSheet(); },
  randomSheet() { const n = game().players.length; openSheet({ type: 'random', counts: { don: 1, mafia: Math.max(0, Math.round(n / 3.5) - 1), sheriff: 1, doctor: 1 } }); },
  randStep(d) { const c = U.sheet.counts; c[d.v] = clamp((c[d.v] || 0) + +d.d, 0, L.teamOf(d.v)==='third' ? 1 : 20); if (c[d.v]) for (const grp of L.exclusiveGroups(ST())) if (grp.includes(d.v)) grp.forEach(r => { if (r !== d.v) c[r] = 0; }); renderSheet(); },
  randDo() {
    const pool = []; for (const [r, k] of Object.entries(U.sheet.counts)) for (let i = 0; i < k; i++) pool.push(r);
    if (pool.filter(r=>L.teamOf(r)==='third').length>1) return toast('В партии может быть только один игрок третьей стороны');
    mutG(g => { const ps = g.players.slice(); for (let i = ps.length - 1; i > 0; i--) { const j = Math.floor(Math.random() * (i + 1)); [ps[i], ps[j]] = [ps[j], ps[i]]; } ps.forEach((p, i) => { p.role = pool[i] || 'civ'; }); });
    closeSheet(); toast('Роли розданы');
  },
  startGame() {
    if ((D.evenings[game().evening]||{}).closedAt) return toast('Сначала возобновите вечер');
    const issues = startWarnings(game());
    if (issues.length) openSheet({ type: 'startCheck', issues }); else ACT.startGameNow();
  },
  startGameNow() {
    if (game().players.filter(p=>L.teamOf(p.role)==='third').length>1) return toast('В партии может быть только один игрок третьей стороны');
    mutG(g => { g.players.forEach(p => { p.nick = nick(g, p.pid); }); g.status = 'running'; g.started = Date.now(); g.phases = [{ id: uid(), type: 'night', n: 0, events: [] }]; });
    U.viewIdx = null; scrollTop();
  },
  // партия уходит в общую корзину клуба, её можно вернуть
  deleteGame() { const g = game(); if (!g || !canEditGame(g)) return toast('Эту партию сейчас меняет другой телефон или ведущий'); openSheet({ type: 'trashConfirm', gid: g.id }); },
  startDay() {
    timerStop();
    mutG(g => { const last = g.phases[g.phases.length - 1]; if (last.type !== 'night') return; last.stage = 'report'; g.phases.push({ id: uid(), type: 'day', n: last.n + 1, speeches: {}, vote: {}, pos: 0, events: [] }); });
    U.viewIdx = null; scrollTop();
  },
  startNight() {
    timerStop(); U.mask = !!D.ui.maskNight;
    mutG(g => { const last = g.phases[g.phases.length - 1]; if (last.type !== 'day') return; g.phases.push(Object.assign({ id: uid(), type: 'night', n: last.n, actions: {}, step: 0, stage: 'steps', events: [] }, g.auto ? { auto: autoNightInit(g) } : null)); });
    U.viewIdx = null; scrollTop();
    if (isBlind(game())) autoNightStarted(game());
  },
  goNight() {
    const { g, ph, res } = dayCtx(); const V = ph.vote || {};
    const go = () => { if (!V.done) mutG(() => { ph.vote = { skipped: true, done: true, style: res.voteStyle }; }); ACT.startNight(); };
    if (!V.done && res.cands.length) confirmSheet(`Начать ночь ${ph.n}?`, 'Голосование не завершено. Если продолжить, в этот день никто не будет изгнан.', 'Начать ночь', go);
    else go();
  },
  nightStep(d) { const g = game(); const ph = curPhase(g); mutG(() => { ph.step = clamp(+d.v, 0, nightSteps(g, ph).length - 1); }); },
  maskToggle() { U.mask = !U.mask; render(); },
  nightMark(d) { const g = game(); const ph = curPhase(g); const sid = curStep(g, ph); mutG(() => { ph.actions = ph.actions || {}; const x = ph.actions[sid] || {}; ph.actions[sid] = x[d.v] ? {} : { [d.v]: true }; }); },
  bestMovePick(d) {
    const { g, idx, comp, ph } = dayCtx(); const { limit } = L.bestMoveInfo(g, ST());
    openPicker({ title: `Лучший ход ${plT(g, d.p)}: до ${limit}`, list: allPids(g).filter(x => x !== d.p), multi: true, limit, selected: ((ph.bestMove || {})[d.p] || []).slice(),
      onDone: sel => mutG(() => { ph.bestMove = Object.assign({}, ph.bestMove || {}, { [d.p]: sel }); if (!sel.length) delete ph.bestMove[d.p]; }) });
  },
  nightReport() { timerStop(); const g = game(); mutG(() => { curPhase(g).stage = 'report'; }); scrollTop(); },
  nightBack() { const g = game(); mutG(() => { curPhase(g).stage = 'steps'; }); },
  pickNight(d) {
    const { g, idx, ph, res } = dayCtx();
    const sid = curStep(g, ph);
    const a = (ph.actions || {})[sid] || {};
    openPicker({ title: L.STEPS[sid].title + (d.v === 't2' ? ': второй игрок' : ''), list: res.aliveStart, all: allPids(g), current: a[d.v], none: 'Очистить',
      onPick: pid => mutG(() => { ph.actions = ph.actions || {}; const x = ph.actions[sid] = Object.assign({}, ph.actions[sid] || {}); delete x.skip; delete x.sleep; if (pid) x[d.v] = pid; else delete x[d.v]; }) });
  },
  chemMode(d) { const g = game(); const ph = curPhase(g); const sid = curStep(g, ph); mutG(() => { ph.actions = ph.actions || {}; const x = Object.assign({}, ph.actions[sid] || {}, { mode: d.v }); delete x.skip; delete x.sleep; ph.actions[sid] = x; }); },
  nightClear() { const g = game(); const ph = curPhase(g); const sid = curStep(g, ph); mutG(() => { ph.actions = ph.actions || {}; delete ph.actions[sid]; }); },
  revive(d) { mutG(g => reviveIn(g, d.p)); if (U.sheet) closeSheet(); toast(`${plT(game(), d.p)} снова в игре`, true); },
  addNightDeath() {
    const { g, idx, comp } = dayCtx();
    openPicker({ title: 'Кто погиб этой ночью', list: aliveFor(g, idx, comp), all: allPids(g), onPick: pid => { if (pid) openSheet({ type: 'nightCause', p: pid }); } });
  },
  nightDeathDo(d) {
    const { g, idx, comp } = dayCtx();
    mutG(() => { const ph = g.phases[idx]; ph.deathsOverride = (ph.deathsOverride || comp.phases[idx].proposed).concat([{ p: d.p, cause: d.v }]); });
    closeSheet();
  },
  resetOverride() { const g = game(); mutG(() => { delete curPhase(g).deathsOverride; }); },
  avengerRandom(d) {
    const { g, idx, comp, ph } = dayCtx();
    const pool = (isLive(g, idx) ? [...comp.S.alive] : comp.phases[idx].aliveStart).filter(x => x !== d.p);
    if (!pool.length) return;
    const t = pool[Math.floor(Math.random() * pool.length)];
    mutG(() => { ph.avenger = ph.avenger || {}; ph.avenger[d.p] = t; (ph.avengerRandom = ph.avengerRandom || {})[d.p] = true; });
    toast(`${plT(g, d.p)} забирает: ${plT(g, t)} (случайно)`);
  },
  avengerPick(d) {
    const { g, idx, comp, ph } = dayCtx();
    const alive = (isLive(g, idx) ? [...comp.S.alive] : comp.phases[idx].aliveStart.filter(x => x !== d.p)).concat(ph.avenger && ph.avenger[d.p] ? [ph.avenger[d.p]] : []);
    openPicker({ title: plT(g, d.p) + ' забирает', list: alive, all: allPids(g), current: ph.avenger && ph.avenger[d.p], none: 'Никого',
      onPick: pid => mutG(() => { ph.avenger = ph.avenger || {}; if (pid) ph.avenger[d.p] = pid; else delete ph.avenger[d.p]; if (ph.avengerRandom) delete ph.avengerRandom[d.p]; }) });
  },
  dayPos(d) { const { g, idx, comp } = dayCtx(); const n = dayItems(g, idx, comp).length; timerStop(); mutG(() => { g.phases[idx].pos = clamp(+d.v, 0, n - 1); }); },
  // выставление вне речи: сначала кто выставляет, потом кого; место в порядке — по тому, сколько речей уже началось
  nomAdd() {
    const {g,idx,comp,ph}=dayCtx(),items=dayItems(g,idx,comp),it=items[clamp(ph.pos||0,0,items.length-1)];
    nominationOpen('extra',it && it.k==='speech' && aliveFor(g,idx,comp).includes(it.p) ? it.p : null);
  },
  nomBy(d) { U.sheet.by=d.p; U.sheet.chooseBy=false; U.sheet.target=null; renderSheet(); },
  nomTarget(d) { U.sheet.target=d.p; renderSheet(); },
  nomChooseBy() { U.sheet.chooseBy=true; renderSheet(); },
  nomEdit(d) { nominationOpen(d.source,d.p,d.t,d.source==='extra' ? +d.v : undefined); },
  nomRemove(d) { nominationOpen(d.source,d.p,d.t,d.source==='extra' ? +d.v : undefined); ACT.nomClear(); },
  nomClear() { ACT.nomSave({clear:true}); },
  nomSaveConfirmed() { const s=U.sheet; if(!s || s.type!=='nomination' || !s.voteConfirm)return; s.voteAcknowledged=true; ACT.nomSave({clear:s.pendingClear}); },
  nomSave(d={}) {
    const s=U.sheet,{g,idx,comp,ph,res}=dayCtx();
    if(!s || s.type!=='nomination' || g.id!==s.gid || ph.id!==s.phase)return;
    const current=s.source==='speech' ? ((ph.speeches||{})[s.by]||{}).nom||null : s.index!=null ? JSON.stringify((ph.extraNoms||[])[s.index]) : null;
    if(current!==s.original)return toast('Выставление уже изменено. Откройте окно заново');
    const own=nominationRecords(ph,res).find(x=>s.source==='speech' ? x.source==='speech' && x.by===s.by : x.source==='extra' && x.index===s.index);
    const allowed=new Set(aliveFor(g,idx,comp).concat(own ? [own.by,own.t] : []));
    if(!d.clear && (!allowed.has(s.by) || !allowed.has(s.target) || res.noms.some(x=>x===s.target && (!own || own.t!==x))))return toast('Выберите живого игрока, которого ещё не выставили');
    const changeCandidates=!own || d.clear || own.t!==s.target;
    const V=ph.vote||{}, filled=Object.values(V).some(x=>x && (typeof x==='object' ? Object.keys(x).length>0 : true));
    if(changeCandidates && filled && !s.voteAcknowledged){s.voteConfirm=true;s.pendingClear=!!d.clear;renderSheet();return;}
    if(own && !d.clear && own.by===s.by && own.t===s.target){closeSheet();return;}
    mutG(()=>{
      if(changeCandidates && filled) ph.vote={};
      if(s.source==='speech'){ph.speeches=ph.speeches||{};ph.speeches[s.by]=Object.assign({},ph.speeches[s.by]||{},{nom:d.clear ? null : s.target});}
      else if(d.clear){if(s.index!=null)ph.extraNoms.splice(s.index,1);}
      else if(s.index!=null)ph.extraNoms[s.index]={...ph.extraNoms[s.index],by:s.by,t:s.target};
      else(ph.extraNoms=ph.extraNoms||[]).push({by:s.by,t:s.target,slot:s.slot});
    });
    closeSheet();
  },
  // ведущий выбирает, кто открывает день; дальше по кругу от него
  openerPick() {
    const { g, idx, comp, ph } = dayCtx();
    openPicker({ title: 'Кто открывает день', list: aliveFor(g, idx, comp), all: allPids(g), onPick: p => { if (p) mutG(() => { ph.opener = p; }); } });
  },
  pickNom(d) { const {ph}=dayCtx(); nominationOpen('speech',d.p,((ph.speeches||{})[d.p]||{}).nom); },
  nomFromSheet(d) { nominationOpen('speech',d.s,d.p); },
  foul(d) {
    const g = game(); if (!L.foulsOn(g)) { toast('В этой партии играют без фолов'); return; }
    const before = L.compute(g, gs(g)).S;
    // выбывшему фол ставится только на его последнем слове: он идёт в счёт фолов, но молчания и удаления не вызывает
    const lw = !before.alive.has(d.p);
    if (lw && !lastWordOf(g, d.p)) { toast('Игрок выбыл: фол ставится только на его последнем слове'); return; }
    mutG(() => { const ph = curPhase(g); (ph.events = ph.events || []).push(lw ? { k: 'foul', p: d.p, lw: true } : { k: 'foul', p: d.p }); });
    const S = L.compute(game(), gs(game())).S; const f = S.fouls[d.p] || 0, st = ST();
    let msg = `Фол${lw ? ' на последнем слове' : ''}: ${plT(game(), d.p)}, теперь ${f}`;
    if (before.alive.has(d.p) && !S.alive.has(d.p)) msg = `${plT(game(), d.p)} удалён: ${f} фола`;
    else if (f === st.fouls.silence) msg += ', пропускает следующую речь';
    toast(msg, true);
  },
  foulMinus(d) { mutG(g => { for (let i = g.phases.length - 1; i >= 0; i--) { const ev = g.phases[i].events || []; for (let j = ev.length - 1; j >= 0; j--) if (ev[j].k === 'foul' && ev[j].p === d.p) { ev.splice(j, 1); return; } } }); },
  bonusFlip() { const s=U.sheet, v=bonusDraftValue(s); if (v===null) return toast('Введите число'); s.bonusText=pts(-v); renderSheet(); },
  bonusStep(d) { const s=U.sheet, v=bonusDraftValue(s); if (v===null) return toast('Введите число'); s.bonusText=pts(Math.round((v + +d.v)*100)/100); renderSheet(); },
  bonusSave() {
    const s=U.sheet, g=game(), v=bonusDraftValue(s);
    if (!s || s.type!=='player' || !g || s.bonusGid!==g.id) return;
    if (v===null) return toast('Введите число');
    if (+((g.bonus||{})[s.p]||0)!==s.bonusBase) return toast('Очки уже изменены. Откройте карточку заново');
    if (v!==s.bonusBase) mutG(g=>{ (g.bonus=g.bonus||{})[s.p]=v; });
    closeSheet();
  },
  playerSheet(d) { openSheet({ type: 'player', p: d.p }); },
  renameSheet(d) { openSheet({ type: 'rename', p: d.p, nick: (D.players[d.p] || {}).nick || nick(game(), d.p), after: () => { const i = $('#rnIn'); if (i) { i.focus(); i.select(); } } }); },
  renameDo() { const s = U.sheet; const n = (s.nick || '').trim(); if (!n) { toast('Введите ник'); return; } if (nickTaken(n, s.p)) { toast(`Ник «${n}» уже занят другим игроком`); return; } mut(() => renamePlayer(s.p, n)); closeSheet(); toast('Ник изменён'); },
  killSheet(d) { openSheet({ type: 'kill', p: d.p }); },
  killDo(d) { const g = game(); mutG(() => { const ph = curPhase(g); (ph.events = ph.events || []).push({ k: 'kill', p: d.p, cause: d.v }); }); closeSheet(); toast('Выбыл: ' + plT(game(), d.p), true); },
  timerToggle() { if (U.T.running) timerStop(); else timerStart(); },
  timerReset,
  vOpen(d) { U.vOpen = U.vOpen === d.v ? null : d.v; render(); },
  vCount(d) { setVotes(d.k, d.p, c => c + +d.v); },
  // Отметить голосующего. При одном голосе отметка переносится к новому кандидату, при нескольких — добавляется
  vVoter(d) {
    const { ph, res } = dayCtx(), multi = res.voteStyle.multi;
    mutG(() => { const V = ph.vote = ph.vote || {}; const m = V[d.w] = V[d.w] || {}; const c = V[d.k] = V[d.k] || {}; const had = picksOf(m[d.p]);
      const next = had.includes(d.c) ? had.filter(x => x !== d.c) : multi ? [...had, d.c] : [d.c];
      for (const x of had) if (!next.includes(x)) c[x] = Math.max(0, (+c[x] || 0) - 1);
      for (const x of next) if (!had.includes(x)) c[x] = (+c[x] || 0) + 1;
      if (!next.length) delete m[d.p]; else m[d.p] = multi ? next : next[0]; });
  },
  // Подвести итог круга. Если не проголосовавшие отдают голос последнему — добавить их голоса последнему кандидату
  voteNext(d) {
    const { ph, res } = dayCtx(), style = res.voteStyle; U.vOpen = null;
    const round = { r1done: ['r1', res.cands], r2done: ['r2', res.vote.leaders1] }[d.v];
    let gave = null;
    mutG(() => { const V = ph.vote = ph.vote || {}; V[d.v] = true; if (d.v === 'r1done') V.ji = 0;
      if (round && !style.multi && style.rest !== 'abstain') { const [k, cands] = round, c = V[k] = V[k] || {}, last = cands[cands.length - 1];
        const rest = res.eligible.length - cands.reduce((s, x) => s + (+c[x] || 0), 0);
        if (rest > 0 && last != null) { c[last] = (+c[last] || 0) + rest; gave = [last, rest]; } } });
    if (gave) toast(`Голоса не проголосовавших (${gave[1]}) ушли последнему: ${plT(game(), gave[0])}`);
  },
  voteBack(d) { const g = game(); mutG(() => { curPhase(g).vote[d.v] = false; }); },
  vLift(d) { const { g, res } = dayCtx(); mutG(() => { const V = curPhase(g).vote; V.lift = clamp((+V.lift || 0) + +d.v, 0, res.eligible.length); }); },
  justPos(d) { const g = game(); timerStop(); mutG(() => { curPhase(g).vote.ji = Math.max(0, +d.v); }); },
  voteSkip() { const { ph, res } = dayCtx(); mutG(() => { ph.vote = { skipped: true, done: true, style: res.voteStyle }; }); },
  voteReset() { const g = game(); U.vOpen = null; mutG(() => { curPhase(g).vote = {}; }); },
  voteConfirm() {
    // голосование запоминает правила, по которым прошло: дальнейшая смена настроек его не пересчитает
    const { g, idx, res } = dayCtx();
    mutG(() => { Object.assign(g.phases[idx].vote, { done: true, style: res.voteStyle }); });
    const items = dayItems(g, idx, L.compute(g, gs(g)));
    mutG(() => { g.phases[idx].pos = items.findIndex(x => x.k === 'vote') + 1; });
  },
  voteOverride() {
    const { g, idx, comp, ph, res } = dayCtx();
    openPicker({ title: 'Кого изгнать', list: res.aliveStart.filter(p => comp.phases[idx].aliveEnd.includes(p) || (res.expelled || []).includes(p)), multi: true, selected: (ph.vote.override || res.vote.expelled || []).slice(),
      onDone: sel => mutG(() => { ph.vote.override = sel; }) });
  },
  pk(d) {
    const s = U.sheet;
    if (s.multi) { const i = s.selected.indexOf(d.p); if (i >= 0) s.selected.splice(i, 1); else if (!s.limit || s.selected.length < s.limit) s.selected.push(d.p); else toast(`Можно выбрать не больше ${s.limit}`); renderSheet(); return; }
    const fn = s.onPick; closeSheet(); fn && fn(d.p);
  },
  pkNone() { const fn = U.sheet.onPick; closeSheet(); fn && fn(null); },
  pkAll() { U.sheet.showAll = !U.sheet.showAll; renderSheet(); },
  pkDone() { const s = U.sheet; closeSheet(); s.onDone && s.onDone(s.selected.slice()); },
  pkNumGo() { pickByNumber(true); },
  finishSheet(d) { const g = game(); openSheet({ type: 'finish', winner: d.v || (g.result && (g.result.winner || 'none')) || null, emergency: !!(g.result && g.result.emergency) }); },
  finWin(d) { U.sheet.winner = d.v; renderSheet(); },
  finEmerg() { U.sheet.emergency = !U.sheet.emergency; renderSheet(); },
  finDo() { backupNow('Перед завершением/изменением итога'); const s = U.sheet, comp=L.compute(game(),gs(game())); if(comp.clownWin)s.winner='third'; timerStop(); mutG(g => { g.status = 'finished'; g.result = { winner: s.winner === 'none' ? null : s.winner, emergency: s.emergency, at: Date.now() }; }); U.viewIdx = null; closeSheet(); scrollTop(); },
  reopenGame() { if ((D.evenings[game().evening]||{}).closedAt) return toast('Сначала возобновите вечер'); U.sheet = null; mutG(g => { g.status = 'running'; g.result = null; g.driver = D.device; g.driverName = deviceName(); }); },
  grantSheet(d) { openSheet({ type: 'grant', p: d.p }); },
  manualAward(d) {
    mutG(g => { const m = g.manualAwards = g.manualAwards || {}; const l = m[d.p] = m[d.p] || []; const i = l.indexOf(d.v); if (i >= 0) l.splice(i, 1); else l.push(d.v); if (!l.length) delete m[d.p]; });
    renderSheet();
  },
  toggleFouls() { U.sheet = null; mutG(g => { if (L.foulsOn(g)) g.noFouls = true; else delete g.noFouls; }); toast(L.foulsOn(game()) ? 'Фолы в этой партии включены' : 'Эта партия без фолов: фолы не считаются, награды за них не выдаются'); },
  logTxt(d) { const g = D.games[d.v]; if (g) saveLog(gameVM(g)); },
  jGameTab() { U.jGame = D.curGame; ACT.tab({ v: 'log' }); },
  dismissEnd() { mutG(g => { g.suppressEnd = true; }); toast('Предложения завершить эту партию отключены. Итог можно указать в меню партии.'); },
  backLive() { U.viewIdx = null; render(); scrollTop(); },
  jGame(d) { U.jGame = d.v; render(); },
  editPhase(d) { D.curGame = d.g; const g = game(); const i = +d.i; U.viewIdx = g.status === 'running' && i === g.phases.length - 1 ? null : i; U.tab = 'game'; save(); render(); scrollTop(); },
  delEvent(d) { const g = D.games[d.g]; mutG(() => { g.phases[+d.i].events.splice(+d.j, 1); }, g); },
  evView(d) { U.evView = d.v || null; render(); scrollTop(); },
  cardSheet(d) {
    openSheet({ type: 'card', p: d.p, ev: d.v, after: async () => { const c = await cardCanvas(D.evenings[d.v], d.p); const im = $('#cardPrev'); if (im) im.src = c.toDataURL('image/jpeg', 0.9); } });
  },
  openGame(d) { D.curGame = d.v; U.viewIdx = null; U.tab = 'game'; save(); render(); scrollTop(); },
  newEvening() { openSheet({ type: 'newEveningSafe' }); },
  // оригинал фото хранится в облаке клуба: подгружается, если на этом телефоне его нет
  async editPlayer(d) {
    openSheet(editSheetFor(d.p));
    const p = D.players[d.p], sheet = U.sheet;
    if (p && !p.photoSrc && p.photoRef && Cloud.api && navigator.onLine) {
      try { const photo = await withTimeout(Cloud.api.get(`${CLUB}/photos/${d.p}-${p.photoRef}`), 15000); if (photo && U.sheet === sheet) { sheet.photoSrc = photo.src; renderSheet(); } }
      catch { toast('Оригинал фото недоступен; можно выбрать новое'); }
    }
  },
  photoPick() { $('#photoIn').click(); },
  photoCrop() { const s = U.sheet; openCrop(s.photoSrc, s.crop, (crop, thumb) => { s.crop = crop; s.photo = thumb; renderSheet(); }); },
  photoClear() { Object.assign(U.sheet, { photo: null, photoSrc: null, crop: null }); renderSheet(); },
  cropCancel() { U.crop = null; renderCrop(); },
  async cropDone() { const C = U.crop; const crop = { cx: C.c.cx, cy: C.c.cy, z: C.c.z }; const thumb = await makeThumb(C.src, crop); U.crop = null; renderCrop(); C.onSave(crop, thumb); },
  savePlayer() {
    const s = U.sheet; const n = (s.nick || '').trim(); if (!n) { toast('Введите ник'); return; }
    if (nickTaken(n, s.p)) { toast(`Ник «${n}» уже занят другим игроком. Добавьте букву или цифру, чтобы их различать`); return; }
    mut(() => { let id = s.p; if (!id) id = newPlayer(n); renamePlayer(id, n); Object.assign(D.players[id], { note: s.note || '', favRole: s.favRole || null, photo: s.photo || null, photoSrc: s.photoSrc || null, crop: s.crop || null }); });
    closeSheet(); toast('Сохранено');
  },
  // игрок из сыгранных партий не удаляется, а убирается из списка: история и рейтинг остаются целыми
  deletePlayer() {
    const id = U.sheet.p; if (!D.players[id]) return;
    const referenced = () => Object.values(D.games).concat(Object.values(D.trash || {}).map(t => t.game)).some(g => g.players.some(x => x.pid === id) || isExcluded(g, id));
    confirmSheet('Убрать игрока?', referenced() ? 'Карточка останется в истории партий. Игрока можно будет вернуть из списка убранных.' : 'Карточка будет удалена; перед этим сохранится автокопия.', 'Убрать', () => {
      if (!D.players[id]) return; backupNow('Перед удалением игрока');
      if (referenced()) D.players[id].archived = true; else delete D.players[id];
    }, true);
  },
  restorePlayer(d) { const p = D.players[d.p]; if (p) { delete p.archived; save(); render(); } },
  confirmOk() { const s = U.sheet; closeSheet(); s.fn(); save(); render(); },
  // перестановка среди видимых шагов: соседний шаг — ближайший из тех, что есть в режиме
  orderMove(d) { mut(() => { const st = ST(), o = st.order, vis = L.modeSteps(st); const a = vis[+d.v], b = vis[+d.v + +d.d]; if (!a || !b) return; const i = o.indexOf(a), j = o.indexOf(b); [o[i], o[j]] = [o[j], o[i]]; modeStore(curMode()).order = o; }); },
  advToggle() { U.advOpen = !U.advOpen; render(); },
  setSel(d) { mut(() => setSetting(d.p, d.v)); },
  setToggle(d) { mut(() => setSetting(d.v, !getPath(ST(), d.v))); },
  exportData() { D.sig = '4D 49 48 53 54 41'; downloadBlob(new Blob([JSON.stringify(D)], { type: 'application/json' }), `mafia-mxta-${new Date().toISOString().slice(0, 10)}.json`); },
  importData() { $('#importIn').click(); },
  shareGameImg() { const g = game(); shareFiles([{ fn: () => drawGame(g), name: `партия-${g.num}.png` }]); },
  shareGameText() { openSheet({ type: 'text', title: 'История партии', text: gameText(game()) }); },
  shareEveImg(d) { shareFiles([{ fn: () => drawEvening(D.evenings[d.v]), name: 'итоги-вечера.png' }]); },
  shareBoardImg(d) { shareFiles([{ fn: () => drawBoard(D.evenings[d.v]), name: 'очки-вечера.png' }]); },
  shareCardImg(d) { shareFiles([{ fn: () => cardCanvas(D.evenings[d.v], d.p), name: `${(D.players[d.p] || {}).nick || 'игрок'}.png` }]); },
  shareAllCards(d) {
    const ev = D.evenings[d.v]; const E = L.eveningStats(eveningGames(ev), gs);
    toast('Готовлю карточки…');
    shareFiles(E.players.map((x, i) => ({ fn: () => cardCanvas(ev, x.pid), name: `${String(i + 1).padStart(2, '0')}-${(D.players[x.pid] || {}).nick || 'игрок'}.png` })), 'карточки-игроков.zip');
  },
  eveningLogTxt(d) { const ev=D.evenings[d.v]; if (!ev) return; const games=eveningGames(ev).filter(g=>g.status==='finished').map(g=>gameVM(g)); if (!games.length) return toast('Нет завершённых партий'); saveEveningLog(ev,games); },
  endEvening(d) { if (D.evenings[d.v]) openSheet({type:'endEvening',eid:d.v}); },
  async endEveningCommit() {
    const s=U.sheet, ev=s && D.evenings[s.eid]; if (!ev || ev.closedAt) return;
    if (eveningGames(ev).some(g=>g.status==='running')) return toast('Сначала завершите идущие партии');
    if (!await requireBackup('Перед завершением вечера')) return;
    if (U.sheet!==s || D.evenings[ev.id]!==ev || ev.closedAt || eveningGames(ev).some(g=>g.status==='running')) return toast('Вечер изменился. Откройте его заново');
    timerStop(); mut(()=>{ev.closedAt=Date.now();ev.explicit=true;U.tab='eve';U.evView=ev.id;U.sheet=null;});
  },
  reopenEvening(d) { const ev=D.evenings[d.v]; if (!ev || !ev.closedAt) return; confirmSheet('Возобновить вечер?', 'Можно будет добавлять и запускать партии в этом вечере.', 'Возобновить', ()=>{if(D.evenings[ev.id]!==ev)return toast('Вечер уже изменился. Откройте его заново');delete ev.closedAt;}); },
  shareEveText(d) { openSheet({ type: 'text', title: 'Итоги вечера', text: eveningText(D.evenings[d.v]) }); },
  async copyText() { try { await navigator.clipboard.writeText(U.sheet.text); toast('Скопировано'); } catch (e) { const t = $('.sheet textarea'); t.select(); document.execCommand('copy'); toast('Скопировано'); } },
  async shareText() { try { await navigator.share({ text: U.sheet.text }); } catch (e) { if (e.name !== 'AbortError') ACT.copyText(); } },
};
function setSetting(path, val) {
  const keys = path.split('.'); const st = ST();
  const top = keys[0];
  const store = modeStore(curMode());
  if (keys.length === 1) store[top] = val;
  else {
  // свои названия ролей берутся из хранилища режима, а не из собранных настроек: иначе в них попал бы весь выбранный набор
  const copy = JSON.parse(JSON.stringify(top === 'roleNames' ? store.roleNames || {} : st[top]));
  if (keys.length === 2) { if (top === 'roleNames' && !val) delete copy[keys[1]]; else copy[keys[1]] = val; }
  else { let o = copy; for (let i = 1; i < keys.length - 1; i++) o = o[keys[i]]; o[keys[keys.length - 1]] = val; }
  store[top] = copy;
  }
  settingsToGame(path);
}
// Почти все настройки партия читает из своего режима на лету. Отметку «с фолами» партия хранит у себя
// (чтобы её можно было переключить только для одной партии), поэтому переключатель в настройках переносится в текущую партию
function alignFouls(g) { if (gsMode(modeOf(g)).fouls.on === false) g.noFouls = true; else delete g.noFouls; }
function settingsToGame(path) {
  const g = liveGame();
  if (g && path === 'fouls.on' && L.foulsOn(g) !== (gs(g).fouls.on !== false)) mutG(alignFouls, g);
}
function pickByNumber(force) {
  const s = U.sheet; if (!s || s.type !== 'picker') return;
  const v = ($('#pkNum') || {}).value || ''; if (!v) return;
  const g = game(); const list = s.showAll && s.all ? s.all : s.list;
  const cands = g.players.filter(p => list.includes(p.pid));
  const exact = cands.find(p => String(p.seat) === v);
  const longer = cands.some(p => String(p.seat) !== v && String(p.seat).startsWith(v));
  if (exact && (force || !longer)) ACT.pk({ p: exact.pid });
  else if (force) toast('Нет игрока с номером ' + v);
}

/* ---------- события ---------- */
document.addEventListener('click', e => {
  const b = e.target.closest('[data-a]'); if (!b) return;
  const f = ACT[b.dataset.a]; if (f) { e.preventDefault(); f(Object.assign({}, b.dataset), b, e); }
});
document.addEventListener('change', e => {
  const t = e.target, c = t.dataset.c; if (!c) return;
  if (c === 'seat') { const v = parseInt(t.value, 10); mutG(g => { gp(g, t.dataset.p).seat = v > 0 ? v : 0; }); }
  if (c === 'evTitle') mut(() => { D.evenings[t.dataset.v].title = t.value.trim() || D.evenings[t.dataset.v].title; });
  if (c === 'setNum') { const v = parseFloat(String(t.value).replace(',', '.')); if (isNaN(v)) return render(); mut(() => setSetting(t.dataset.v, v)); }
  if (c === 'setSel') mut(() => setSetting(t.dataset.v, t.value));
  if (c === 'roleName') mut(() => setSetting('roleNames.' + t.dataset.v, t.value.trim()));
  if (c === 'epFav') U.sheet.favRole = t.value || null;
  if (c === 'vSet') { const v = parseInt(t.value, 10) || 0; setVotes(t.dataset.k, t.dataset.p, () => v); }
  if (c === 'vLiftSet') { const v = Math.max(0, parseInt(t.value, 10) || 0); const g = game(); mutG(() => { curPhase(g).vote.lift = v; }); }

});
document.addEventListener('input', e => {
  const t = e.target, i = t.dataset.i; if (!i) return;
  if (i==='bonusDraft' && U.sheet && U.sheet.type==='player') U.sheet.bonusText=t.value;
  if (i === 'search') { U.search = t.value; const l = $('#addList'); if (l) l.innerHTML = addListHTML(); }
  if (i === 'pkNum') pickByNumber(false);
  if (i === 'epNick') U.sheet.nick = t.value;
  if (i === 'epNote') U.sheet.note = t.value;
  if (i === 'rnIn') U.sheet.nick = t.value;
});
document.addEventListener('keydown', e => {
  if (e.key !== 'Enter') return;
  const id = e.target.id;
  if (id === 'pkNum') pickByNumber(true);
  if (id === 'rnIn') ACT.renameDo();
  if (id === 'addSearch' && U.sheet && U.sheet.replace) { const q = U.search.trim().toLowerCase(); if (!q) return; const m = Object.values(D.players).find(p => p.nick.toLowerCase() === q); if (m) ACT.replaceDo({ p: m.id }); else ACT.replaceNew(); return; }
  if (id === 'addSearch') { const q = U.search.trim().toLowerCase(); if (!q) return; const m = Object.values(D.players).find(p => p.nick.toLowerCase() === q); if (m) { if (!game().players.some(x => x.pid === m.id)) ACT.addRoster({ p: m.id }); U.search = ''; const i = $('#addSearch'); if (i) { i.value = ''; i.focus(); } } else ACT.addNew(); }
});
// Поле ввода всегда над клавиатурой
document.addEventListener('focusin', e => { if (e.target.classList.contains('vnum') || e.target.classList.contains('bnum')) setTimeout(() => e.target.select(), 0); if (e.target.matches('input,textarea') && e.target.closest('.sheet')) setTimeout(() => e.target.scrollIntoView({ block: 'nearest' }), 300); });
function fitViewport() {
  const vv = window.visualViewport; if (!vv) return;
  const kb = Math.max(0, window.innerHeight - vv.height - vv.offsetTop);
  document.documentElement.style.setProperty('--kb', kb + 'px');
  document.documentElement.style.setProperty('--vvh', vv.height + 'px');
  document.documentElement.classList.toggle('kbd', kb > 80);
}
if (window.visualViewport) { visualViewport.addEventListener('resize', fitViewport); visualViewport.addEventListener('scroll', fitViewport); }
$('#photoIn').addEventListener('change', async e => {
  const f = e.target.files[0]; e.target.value = ''; if (!f) return;
  if (EDIT && !U.sheet) { editorPhoto(f); return; }
  if (!U.sheet) return;
  try {
    const s = U.sheet; const src = await fileToSrc(f, 1600);
    openCrop(src, null, (crop, thumb) => { Object.assign(s, { photoSrc: src, crop, photo: thumb }); renderSheet(); });
  } catch (err) { toast('Не удалось открыть фото'); }
});
$('#importIn').addEventListener('change', async e => {
  const f = e.target.files[0]; e.target.value = ''; if (!f) return;
  try {
    const data = JSON.parse(await f.text());
    if (!data || !data.games || !data.players) throw new Error('bad');
    prepareImport(data);
  } catch (err) { toast('Файл не похож на копию данных'); }
});
document.addEventListener('visibilitychange', () => { if (GUEST) return; if (document.visibilityState === 'hidden') flush(); else { const g = game(); keepAwake(!!(g && g.status === 'running')); } });
window.addEventListener('pagehide', flush);

/* ---------- картинки для игроков ---------- */
const imgCache = {};
function img(src) { if (!src) return null; src = asset(src); if (imgCache[src]) return imgCache[src]; const im = new Image(); im.src = src; const keys=Object.keys(imgCache); if(keys.length>180){const key=keys.find(k=>k.startsWith('data:'));if(key)delete imgCache[key];} imgCache[src] = im; return im; }
function preloadIcons() { Object.values(L.AWARD_ICON).forEach(k => img(`icons/${k}.webp`)); Object.keys(ROLE_ICON).forEach(r => img(roleAsset(r))); }
const PALETTES = {
  classic: { bg: '#101a17', card: '#1b2b26', line: '#2e4640', text: '#efe7d6', muted: '#98a89f', dim: '#6b7c74', gold: '#f0c96e', ink: '#15100a', civ: '#6fa6d6', maf: '#d0564a', third: '#b58ad8', ok: '#8fd3a8', brand: 'МАФИЯ' },
  craft: { bg: '#1b1c1e', card: '#2a2b2e', line: '#44464b', text: '#f2f2f2', muted: '#a9a9a9', dim: '#707070', gold: '#7ec850', ink: '#0f1f08', civ: '#63a8ea', maf: '#e2553f', third: '#b682e4', ok: '#9ad86f', brand: 'МАФИЯ' },
  xcity: { bg: '#0a0a0b', card: '#18181b', line: '#303035', text: '#f5f5f5', muted: '#a3a3a8', dim: '#6d6d73', gold: '#e3172d', ink: '#ffffff', civ: '#7fb2e5', maf: '#ff5a4f', third: '#c39be6', ok: '#9fdcb4', brand: 'X-CITY' },
};
const C = { bg: '#101a17', card: '#1b2b26', line: '#2e4640', text: '#efe7d6', muted: '#98a89f', dim: '#6b7c74', gold: '#f0c96e', civ: '#6fa6d6', maf: '#d0564a', third: '#b58ad8', ok: '#8fd3a8' };
const PX = () => fontEff() === 'pixel';
const XC = () => themeId() === 'xcity';
const NARROW = () => fontEff() === 'narrow';
function fD(w, s) { return PX() ? `${Math.round(s * 0.82)}px Monocraft, monospace` : NARROW() ? `700 ${Math.round(s * 1.12)}px Oswald, "Golos Text", sans-serif` : `${w} ${s}px Unbounded, "Golos Text", sans-serif`; }
// Диагональные полосы — фирменный мотив темы X-CITY
function slashes(x, X, Y, s) {
  if (!XC()) return;
  x.save(); x.fillStyle = C.gold;
  [[0, 1], [0.42, 0.55], [0.72, 0.3]].forEach(([o, a]) => { x.globalAlpha = a; x.beginPath(); x.moveTo(X + o * s, Y + s); x.lineTo(X + o * s + s * 0.22, Y + s); x.lineTo(X + o * s + s * 0.22 + s * 0.5, Y); x.lineTo(X + o * s + s * 0.5, Y); x.closePath(); x.fill(); });
  x.restore();
}
function fB(w, s) { return PX() ? `${Math.round(s * 0.86)}px Monocraft, monospace` : `${w} ${s}px "Golos Text", system-ui, sans-serif`; }
const RAD = r => shapeEff() === 'square' ? 0 : r;
function cv(w, h) { const c = document.createElement('canvas'); c.width = w; c.height = h; const x = c.getContext('2d'); x.fillStyle = C.bg; x.fillRect(0, 0, w, h); return [c, x]; }
function path(x, X, Y, W, H, R) { R = RAD(R); x.beginPath(); x.moveTo(X + R, Y); x.arcTo(X + W, Y, X + W, Y + H, R); x.arcTo(X + W, Y + H, X, Y + H, R); x.arcTo(X, Y + H, X, Y, R); x.arcTo(X, Y, X + W, Y, R); x.closePath(); }
function rr(x, X, Y, W, H, R, fill) { path(x, X, Y, W, H, R); x.fillStyle = fill; x.fill(); }
function tx(x, t, X, Y, font, color, align, maxW) {
  x.font = font; x.fillStyle = color; x.textAlign = align || 'left';
  t = String(t);
  if (maxW && x.measureText(t).width > maxW) { while (t.length > 1 && x.measureText(t + '…').width > maxW) t = t.slice(0, -1); t += '…'; }
  x.fillText(t, X, Y);
}
// Имя целиком: шрифт уменьшается до min, пока строка не влезет; многоточие — только если и так не влезла
function txFit(x, t, X, Y, w, size, min, color, align, font) {
  font = font || (s => fB(600, s)); let s = size;
  for (; s > min; s--) { x.font = font(s); if (x.measureText(String(t)).width <= w) break; }
  tx(x, t, X, Y, font(s), color, align, w);
}
function wrapLines(x, t, font, maxW) {
  x.font = font; const words = String(t).split(' '); const lines = []; let cur = '';
  for (const w of words) { const test = cur ? cur + ' ' + w : w; if (x.measureText(test).width > maxW && cur) { lines.push(cur); cur = w; } else cur = test; }
  if (cur) lines.push(cur); return lines;
}
function roleIcon(x, r, X, Y, S) {
  if (!roleIconOn() || !ROLE_ICON[r]) return 0;
  const im = img(roleAsset(r)); if (!im || !im.naturalWidth) return 0;
  const sm = x.imageSmoothingEnabled; x.imageSmoothingEnabled = false; x.drawImage(im, X, Y, S, S); x.imageSmoothingEnabled = sm; return S;
}
function drawImgSafe(x, im, X, Y, W, H) { try { if (im && im.complete && im.naturalWidth) x.drawImage(im, X, Y, W, H); } catch (e) {} }
function icon(x, k, X, Y, S) {
  x.save(); path(x, X, Y, S, S, S * 0.2); x.clip(); drawImgSafe(x, img(`icons/${L.AWARD_ICON[k]}.webp`), X, Y, S, S); x.restore();
  const t = tierOf(k); if (t === 'common') return;
  // обводка по редкости; перламутр на картинке застывает градиентом
  x.save(); const lw = Math.max(3, S * 0.045); x.lineWidth = lw;
  let st = t === 'rare' ? '#f2b632' : '#a86cff';
  if (t === 'legendary') { st = x.createLinearGradient(X, Y, X + S, Y + S); [['#fdf6ff', 0], ['#bfefff', 0.3], ['#ffd1ec', 0.55], ['#fff2c4', 0.8], ['#e8dcff', 1]].forEach(([c, o]) => st.addColorStop(o, c)); }
  x.strokeStyle = st; x.shadowColor = t === 'rare' ? 'rgba(242,182,50,.55)' : t === 'epic' ? 'rgba(168,108,255,.6)' : 'rgba(255,230,250,.7)'; x.shadowBlur = S * 0.12;
  path(x, X + lw / 2, Y + lw / 2, S - lw, S - lw, S * 0.2); x.stroke(); x.restore();
}
// Подпись награды целиком: перенос по словам до 3 строк, при длинных словах шрифт чуть меньше
function fitLines(x, t, maxW, sizes, weight) {
  for (const sz of sizes) { const f = fB(weight || 600, sz); x.font = f; const words = String(t).split(' ');
    if (words.some(w => x.measureText(w).width > maxW)) continue;
    const lines = wrapLines(x, t, f, maxW); if (lines.length <= 3) return { lines, f, sz }; }
  const sz = sizes[sizes.length - 1]; return { lines: wrapLines(x, t, fB(weight || 600, sz), maxW), f: fB(weight || 600, sz), sz };
}
function circleImg(x, src, cx, cy, r, letter) {
  x.save(); x.beginPath(); x.arc(cx, cy, r, 0, Math.PI * 2); x.closePath(); x.fillStyle = C.card; x.fill(); x.clip();
  const im = img(src);
  if (im && im.complete && im.naturalWidth) { const s = Math.max(2 * r / im.naturalWidth, 2 * r / im.naturalHeight); x.drawImage(im, cx - im.naturalWidth * s / 2, cy - im.naturalHeight * s / 2, im.naturalWidth * s, im.naturalHeight * s); }
  else tx(x, (letter || '?').slice(0, 1).toUpperCase(), cx, cy + r * 0.35, fD(700, Math.round(r)), C.muted, 'center');
  x.restore();
}
function evLabel(ev) { const dm = new Date(ev.created).toLocaleDateString('ru-RU', { day: 'numeric', month: 'long' }); return (ev.title || '').includes(dm) ? `${ev.title}, ${new Date(ev.created).getFullYear()}` : `${ev.title}, ${fmtDate(ev.created)}`; }
// Разделитель: линия, в конце которой азбукой Морзе записано MIHSTA
const DASHES = ['--', '..', '....', '...', '-', '.-'];
function divider(x, X, Y, W, color) {
  const u = 7; let len = 0;
  DASHES.forEach((l, i) => { for (let j = 0; j < l.length; j++) len += (l[j] === '-' ? 3 : 1) * u + (j < l.length - 1 ? u : 0); if (i < DASHES.length - 1) len += 3 * u; });
  x.fillStyle = color;
  const start = X + W - len;
  x.fillRect(X, Y - 1, start - X - 3 * u, 2);
  let p = start;
  DASHES.forEach((l, i) => { for (let j = 0; j < l.length; j++) { const w = (l[j] === '-' ? 3 : 1) * u; x.fillRect(p, Y - u / 2, w, u); p += w + (j < l.length - 1 ? u : 0); } p += 3 * u; });
}
async function prepareDraw(extra) {
  try { await Promise.all([document.fonts.load(fD(800, 40)), document.fonts.load(fB(600, 30)), document.fonts.load(fB(400, 30))]); } catch (e) {}
  preloadIcons(); (extra || []).forEach(img);
  await Promise.all(Object.values(imgCache).map(im => im.complete ? 0 : new Promise(r => { im.onload = im.onerror = r; setTimeout(r, 2500); })));
}
const teamColor = t => (t && String(t).includes('+') ? C.gold : C[t] || C.muted);

/* ---------- публичные выжимки: из них рисуются картинки, их же видят зрители ---------- */
// В выжимки не попадают ночные ходы и ход идущей партии — только то, что уже объявлено
// Правила, по которым считается партия: берутся из её режима
function rulesLines(g) {
  const st = gs(g), mode = modeOf(g), roles = g.players.map(p => p.role), has = r => roles.includes(r);
  const cnt = {}; roles.forEach(r => { cnt[r] = (cnt[r] || 0) + 1; });
  const yes = v => (v ? 'да' : 'нет');
  const sc = st.scoring, n = v => pts(v);
  const BAL = { off: 'нет', morning: 'до речей', evening: 'перед голосованием', both: 'до и после речей', only: 'вместо речей' };
  const out = [
    `Режим: ${(L.MODES[mode] || {}).name || mode}`,
    `Роли: ${L.ROLE_ORDER.filter(r => cnt[r]).map(r => roleName(r, mode) + (cnt[r] > 1 ? ' ×' + cnt[r] : '')).join(', ')}`,
    `Фолы: ${L.foulsOn(g) ? `да, молчание на ${st.fouls.silence}-м, удаление на ${st.fouls.remove}-м` : 'нет'}`,
    `Балаган: ${BAL[st.balagan] || 'нет'}`,
    `Голосование: ${st.vote.all ? 'за всех живых, без выставлений' : 'по выставлениям'}; ${st.vote.multi ? 'можно голосовать за нескольких' : st.vote.rest === 'abstain' ? 'один голос, можно воздержаться' : 'один голос, неотданные голоса — последнему кандидату'}`,
    ...(g.players.some(p=>p.role==='clown') ? ['Клоун: третья сторона, не просыпается ночью. Шериф видит его Клоуном, Дон — нет. Побеждает, только если его изгнали голосованием или он остался в живых один; в балансе сил считается мирным. При изгнании: Клоуну 1 очко, остальным 0; допы и автоматические поправки не учитываются.'] : []),
    `Таймер: ${st.timers.on === false ? 'нет' : `речь ${st.timers.speech} с, последнее слово ${st.timers.last} с, оправдание ${st.timers.just} с, мафия ночью ${st.timers.nightMafia} с, остальные ночные действия ${st.timers.nightAction} с`}`,
  ];
  for (const r of ['chemist', 'alchemist']) if (has(r)) out.push(`Противоядие (${roleName(r, mode)}): ${(st.antidote || {})[r] === 'heal' ? 'лечит как Доктор' : 'только снимает яд'}`);
  if (has('chemist') || has('avenger')) out.push(`Химик и Мститель в одной партии: ${yes(st.pairs.chemistAvenger === false)}`);
  if (has('journalist') || has('avenger')) out.push(`Журналист и Мститель в одной партии: ${yes(st.pairs.journalistAvenger === false)}`);
  if (roles.some(r => L.teamOf(r) === 'third')) out.push(`Третья сторона побеждает утром: один на один — ${yes(st.endings.thirdDuel)}, против двух мирных — ${yes(st.endings.thirdVsTwo)}`);
  out.push(`Очки: победа — мирные ${n(sc.win.civ)}, мафия ${n(sc.win.maf)}, третья сторона ${n(sc.win.third)}; поражение — ${n(sc.loss.civ)} / ${n(sc.loss.maf)} / ${n(sc.loss.third)}; удаление ${n(sc.removed)}`);
  out.push(`Автодопы: ${yes(st.auto.on)}, лучший ход: ${yes(st.bestOn)}`);
  return out;
}
const htmlText = h => String(h).replace(/<br\s*\/?>/g, '\n').replace(/<[^>]+>/g, '').replace(/&nbsp;/g, ' ').replace(/&lt;/g, '<').replace(/&gt;/g, '>').replace(/&quot;/g, '"').replace(/&#39;/g, "'").replace(/&amp;/g, '&');
// Журнал партии текстом — из публичной выжимки, поэтому у ведущего и у зрителя файл одинаковый
function logText(vm) {
  const L1 = [`Мафия: журнал партии`, `${vm.evLabel}, партия ${vm.num}`, `Итог: ${WIN_TEXT[vm.winner || 'none']}${vm.emergency ? ' (аварийная)' : ''}`, '', 'Правила партии'];
  (vm.rules || []).forEach(x => L1.push('  ' + x));
  L1.push('', 'Состав');
  vm.rows.forEach(r => L1.push(`  ${r.seat}. ${r.nick} — ${roleName(r.role, vm.mode)} — ${r.fate} — ${pts(r.pts)}${r.awards && r.awards.length ? ' — ' + r.awards.map(k => L.AWARDS[k].name).join(', ') : ''}`));
  if ((vm.excluded || []).length) L1.push('  Исключены из партии (не учитываются): ' + vm.excluded.map(x => `${x.nick} (было место ${x.seat})`).join(', '));
  L1.push('', 'Ход партии');
  (vm.log || []).forEach(x => { L1.push('', x.t); x.lines.forEach(l => htmlText(l).split('\n').forEach(t => L1.push('  ' + t))); });
  return L1.join('\n') + '\n';
}
function eveningLogText(ev, games) {
  const complete=games.filter(g=>g.status==='finished' && g.kind==='game').slice().sort((a,b)=>a.num-b.num || a.created-b.created);
  return ['Мафия: журнал вечера',ev.title,'Дата: '+fmtDate(ev.created),'Завершённых партий: '+complete.length,'Статус вечера: '+(ev.closedAt ? 'завершён' : 'не завершён'),'','Включены только завершённые партии.','',...complete.map(g=>'════════════════════════════════════════\n'+logText(g))].join('\n');
}
function saveEveningLog(ev,games) { downloadBlob(new Blob([eveningLogText(ev,games)],{type:'text/plain;charset=utf-8'}),'вечер-'+new Date(ev.created).toLocaleDateString('sv-SE')+'-журнал.txt'); }
function saveLog(vm) { downloadBlob(new Blob([logText(vm)], { type: 'text/plain;charset=utf-8' }), `партия-${vm.num}-журнал.txt`); }
function gameVM(g, cached) {
  const R = cached || L.gameResults(g, gs(g)), comp = R.comp, ev = D.evenings[g.evening] || {};
  const rows = R.rows.slice().sort((a, b) => a.seat - b.seat);
  return {
    kind: 'game', id: g.id, num: g.num, created: g.created || 0, ev: ev.id || null, evLabel: evLabel(ev), status: g.status, mode: modeOf(g),
    // журнал завершённой партии: роли и ночные ходы уже не тайна
    rules: rulesLines(g),
    excluded: (g.excluded || []).map(x => ({ seat: x.player.seat, nick: nick(g, x.player.pid) })),
    log: g.status === 'finished' ? g.phases.map((ph, i) => ({ t: ph.type === 'night' ? (ph.n ? 'Ночь ' + ph.n : 'Нулевая ночь') : 'День ' + ph.n, lines: phaseSummary(g, i, comp, true) })).filter(x => x.lines.length) : null,
    winner: R.result.winner || null, emergency: !!R.result.emergency, clownReason: R.result.clownReason || null, counts: R.counts, withFouls: R.withFouls,
    rows: rows.map(r => ({ pid: r.pid, skin: skinId(r.pid), seat: r.seat, nick: nick(g, r.pid), role: r.role, team: r.team, alive: r.alive, fate: fateText(g, r), pts: r.pts, fouls: r.fouls, bonus: r.bonus, auto: r.autoItems.map(autoText), awards: R.awards.filter(a => a.pid === r.pid).map(a => a.key) })),
    awards: Object.keys(L.AWARDS).map(k => ({ key: k, names: bySeat(g, [...new Set(R.awards.filter(a => a.key === k).map(a => a.pid))]).map(p => plT(g, p)) })).filter(a => a.names.length),
  };
}
function liveVM(g) {
  const ev = D.evenings[g.evening] || {};
  const base = { kind: 'live', id: g.id, num: g.num, created: g.created || 0, ev: ev.id || null, evLabel: evLabel(ev), status: g.status, mode: modeOf(g) };
  if (g.status === 'setup') return Object.assign(base, { phase: 'Рассадка', players: g.players.slice().sort((a, b) => a.seat - b.seat).map(p => ({ seat: p.seat, skin: skinId(p.pid), nick: nick(g, p.pid), alive: true })) });
  const comp = L.compute(g, gs(g)), idx = g.phases.length - 1, ph = g.phases[idx];
  const alive = announcedAlive(g, idx, comp);
  // открытое для стола: фолы, выставления текущего дня, кто напоен
  const res = comp.phases[idx] || {}, day = ph.type === 'day', fouls = L.foulsOn(g);
  const items = day ? dayItems(g,idx,comp) : [], item = items[clamp(ph.pos||0,0,Math.max(0,items.length-1))];
  const speaker = item && item.p && ['speech','last'].includes(item.k) ? {seat:gp(g,item.p).seat,nick:nick(g,item.p),kind:item.k==='last'?'Последнее слово':'Говорит'} : null;
  const vote = day && item && item.k==='vote' && res.vote ? {stage:res.vote.stage,counts:Object.entries((ph.vote||{})[res.vote.stage==='r2'?'r2':'r1']||{}).filter(([pid])=>gp(g,pid)).map(([pid,n])=>({seat:gp(g,pid).seat,nick:nick(g,pid),n:+n||0}))} : null;
  return Object.assign(base, {
    speaker, vote,
    phase: ph.type === 'night' ? (ph.n === 0 ? 'Нулевая ночь' : ph.stage === 'report' ? 'Утро после ночи ' + ph.n : 'Ночь ' + ph.n) : 'День ' + ph.n,
    players: g.players.slice().sort((a, b) => a.seat - b.seat).map(p => ({ seat: p.seat, skin: skinId(p.pid), nick: nick(g, p.pid), alive: alive.has(p.pid),
      fouls: fouls ? comp.S.fouls[p.pid] || 0 : null, foulsCleared: fouls ? comp.S.foulsCleared[p.pid] || 0 : 0,
      nomBy: day && res.nomBy && res.nomBy[p.pid] != null ? gp(g, res.nomBy[p.pid]).seat : null,
      drunk: day && res.drunk === p.pid })),
  });
}
// Карточка одной партии строится только из уже опубликованных итогов.
function gamePlayerCardVM(vm, pid) {
  const r = vm.rows.find(x => x.pid === pid); if (!r) return null;
  const awards = {}; (r.awards || []).forEach(k => { awards[k] = (awards[k] || 0) + 1; });
  return { scope: 'game', pid, evId: vm.id, evTitle: `Партия ${vm.num} · ${vm.evLabel}`, evCreated: vm.created, mode: vm.mode,
    nick: r.nick, favRole: null, skin: r.skin, place: null, role: r.role, seat: r.seat, fate: r.fate, fouls: vm.withFouls === false ? null : r.fouls || 0,
    stats: { games: 1, wins: !vm.emergency && L.wonBy(vm.winner, r.team) ? 1 : 0, survived: r.alive ? 1 : 0, pts: r.pts, roles: [r.role], awards, titles: [], rel: {} } };
}
function openGamePlayerGallery(vm, pid, photoOf, viewer) {
  if (!vm || vm.kind !== 'game' || vm.status !== 'finished') return;
  const items = vm.rows.map(r => ({ kind: 'card', id: r.pid, title: `${r.nick} · партия ${vm.num}`,
    draw: () => cardCanvasVM(gamePlayerCardVM(vm, r.pid), photoOf(r.pid)) }));
  U.gal = { ev: vm.ev, items, i: Math.max(0, items.findIndex(it => it.id === pid)), cache: {}, ver: 1, grid: false, fixed: true, viewer: !!viewer };
  renderGallery();
}
function cardVM(ev, pid, E, context) {
  E = E || L.eveningStats(eveningGames(ev), gs);
  const P = D.players[pid] || { nick: '?' }, s = E.all[pid] || { games: 0, wins: 0, deaths: 0, survived: 0, pts: 0, roles: [], awards: {}, titles: [] };
  context = context || {games:Object.values(D.games),results:new Map()};
  const life = L.lifetime(context.games, gs, pid, Math.max(...eveningGames(ev).map(g => g.created || 0), ev.created), context.results);
  const sk = skinFor(pid);
  // связи вечера по выставлениям: на карточке нужны только ники
  const rel = {}; for (const [k, r] of Object.entries(s.rel || {})) rel[k] = { nick: (D.players[r.pid] || {}).nick || '?' };
  const lastG = eveningGames(ev).slice(-1)[0];
  return { pid, evId: ev.id, evTitle: ev.title, evCreated: ev.created, mode: lastG ? modeOf(lastG) : D.mode, nick: P.nick, favRole: P.favRole || null, skin: sk ? sk.id : null, place: placeOf(E, pid),
    stats: { games: s.games, wins: s.wins, survived: s.survived, pts: s.pts, roles: s.roles, awards: s.awards, titles: life.mxta ? ['mxta', ...s.titles] : s.titles, rel } };
}
function eveningVM(ev, context) {
  const games = eveningGames(ev), E = L.eveningStats(games, gs);
  context = context || {games:Object.values(D.games),results:new Map()};
  for(const row of E.results)context.results.set(row.game,row.R);
  const cards = {}; E.players.forEach(x => { cards[x.pid] = cardVM(ev, x.pid, E, context); });
  return {
    withThird: games.some(x => x.players.some(p => L.teamOf(p.role) === 'third')),
    id: ev.id, title: ev.title, created: ev.created, closedAt: ev.closedAt || null, label: evLabel(ev), total: E.total, totalAll: E.totalAll, playersCount: E.players.length, wins: E.wins,
    games: games.map(g => ({ id: g.id, num: g.num, status: g.status, winner: (context.results.get(g)?.result || g.result || {}).winner || null, emergency: !!(g.result && g.result.emergency) })),
    board: E.players.map(x => ({ pid: x.pid, skin: skinId(x.pid), place: placeOf(E, x.pid), nick: (D.players[x.pid] || {}).nick || '?', games: x.games, wins: x.wins, pts: x.pts, titles: x.titles })),
    cards,
  };
}
const hostPhoto = pid => { const P = D.players[pid]; return P ? { thumb: P.photo, src: P.photoSrc, crop: P.crop } : {}; };

function drawGame(g) { return drawGameVM(gameVM(g)); }
function drawBoard(ev) { return drawBoardVM(eveningVM(ev), hostPhoto); }
function drawEvening(ev) { return drawEveningVM(eveningVM(ev)); }
function cardCanvas(ev, pid) { return cardCanvasVM(cardVM(ev, pid), hostPhoto(pid)); }

function drawGameVM(vm) {
  const W = 1080, rowH = 92, top = 360;
  const [, m] = cv(10, 10);
  const lay = vm.awards.map(a => { const lines = wrapLines(m, a.names.join(', '), fB(500, 26), 760); return { k: a.key, lines, h: Math.max(96, 56 + lines.length * 34) }; });
  const awH = lay.length ? 110 + lay.reduce((s, a) => s + a.h, 0) : 0;
  const H = top + vm.rows.length * rowH + awH + 90;
  const [c, x] = cv(W, H);
  tx(x, `Партия ${vm.num}`, 60, 110, fD(800, 66), C.text); slashes(x, W - 200, 50, 130);
  tx(x, vm.evLabel, 60, 162, fB(500, 30), C.muted, 'left', 960);
  rr(x, 60, 200, W - 120, 92, 22, vm.winner ? teamColor(vm.winner) : C.card);
  tx(x, WIN_TEXT[vm.winner || 'none'] + (vm.emergency ? ' (аварийная)' : ''), W / 2, 260, fD(800, 40), vm.winner ? C.ink : C.text, 'center', W - 160);
  divider(x, 60, 330, W - 120, C.line);
  vm.rows.forEach((r, i) => {
    const y = top + i * rowH;
    if (i) { x.fillStyle = C.line; x.fillRect(60, y - 12, W - 120, 2); }
    tx(x, r.seat, 100, y + 46, fD(800, 42), r.alive ? C.gold : C.dim, 'center');
    tx(x, r.nick, 160, y + 34, fB(600, 33), r.alive ? C.text : C.muted, 'left', 400);
    tx(x, roleName(r.role), 160, y + 70, fB(600, 25), teamColor(r.team), 'left', 360); x.font = fB(600, 25); roleIcon(x, r.role, 160 + Math.min(360, x.measureText(roleName(r.role)).width) + 8, y + 50, 26);
    tx(x, r.fate, 580, y + 32, fB(500, 25), r.alive ? C.ok : C.muted, 'left', 300);
    if (vm.withFouls !== false) tx(x, `Фолы: ${r.fouls || 0}`, 580, y + 68, fB(500, 23), C.muted, 'left', 300);
    if (vm.counts) tx(x, pts(r.pts), W - 60, y + 52, fD(800, 42), C.text, 'right');
  });
  if (lay.length) {
    let y = top + vm.rows.length * rowH + 30;
    tx(x, 'Награды', 60, y + 40, fD(800, 38), C.text); y += 80;
    lay.forEach(a => {
      icon(x, a.k, 60, y, 76);
      tx(x, L.AWARDS[a.k].name, 160, y + 32, fB(700, 30), C.gold, 'left', 860);
      a.lines.forEach((l, j) => tx(x, l, 160, y + 68 + j * 34, fB(500, 26), C.text));
      y += a.h;
    });
  }
  return c;
}
function drawBoardVM(vm, photoOf) {
  const rowH = 96, top = 270, W = 1080, H = top + vm.board.length * rowH + 60;
  const [c, x] = cv(W, H);
  tx(x, vm.heading || 'Очки вечера', 60, 110, fD(800, 64), C.text); slashes(x, W - 200, 50, 130);
  tx(x, `${vm.label}, партий ${vm.total}`, 60, 162, fB(500, 30), C.muted, 'left', 960);
  divider(x, 60, 200, W - 120, C.line);
  tx(x, 'игр', 800, 250, fB(500, 24), C.dim, 'center'); tx(x, 'очки', W - 60, 250, fB(500, 24), C.dim, 'right');
  vm.board.forEach((p, i) => {
    const y = top + i * rowH;
    if (p.place <= 3) rr(x, 44, y - 8, W - 88, rowH - 10, 20, C.card);
    tx(x, p.place, 96, y + 52, fD(800, 36), p.place <= 3 ? C.gold : C.dim, 'center');
    circleImg(x, (photoOf(p.pid) || {}).thumb, 180, y + 40, 32, p.nick);
    txFit(x, p.nick, 232, y + 52, 360, 34, 18, C.text);
    // не больше трёх значков: четвёртый заходил на столбец «игр»
    p.titles.slice(0, 3).forEach((k, j) => icon(x, k, 600 + j * 46, y + 20, 40));
    tx(x, p.games, 800, y + 52, fD(700, 32), C.muted, 'center');
    tx(x, pts(p.pts), W - 60, y + 54, fD(800, 40), C.text, 'right');
  });
  return c;
}
function drawEveningVM(vm) {
  const games = vm.games.filter(g => g.status === 'finished');
  const W = 1080, H = 720 + games.length * 70;
  const [c, x] = cv(W, H);
  tx(x, vm.title, 60, 110, fD(800, 60), C.text, 'left', XC() ? 780 : 960); slashes(x, W - 200, 50, 130);
  tx(x, fmtDate(vm.created), 60, 162, fB(500, 30), C.muted);
  divider(x, 60, 200, W - 120, C.line);
  const box = (X, v, l, col) => { rr(x, X, 240, 300, 170, 26, C.card); tx(x, v, X + 150, 342, fD(800, 76), col || C.gold, 'center'); tx(x, l, X + 150, 386, fB(500, 26), C.muted, 'center'); };
  box(60, vm.total, 'партий'); box(390, vm.playersCount, 'игроков'); box(720, vm.totalAll - vm.total, 'аварийных', C.muted);
  const sides = [['civ', 'Мирные'], ['maf', 'Мафия'], ['third', 'Третья сторона']].filter(([k]) => k !== 'third' || vm.wins.third);
  const tot = Math.max(1, vm.total); let y = 470;
  tx(x, 'Победы', 60, y, fD(700, 30), C.text); y += 30;
  sides.forEach(([k, t]) => {
    rr(x, 60, y, W - 120, 56, 16, C.card); const w = (W - 120) * vm.wins[k] / tot; if (w > 0) rr(x, 60, y, Math.max(32, w), 56, 16, teamColor(k));
    const label = `${t}: ${vm.wins[k]}`; x.font = fB(700, 27); const inside = w > x.measureText(label).width + 40;
    tx(x, label, inside || w <= 0 ? 84 : 60 + Math.max(32, w) + 16, y + 38, fB(700, 27), inside ? C.ink : teamColor(k)); y += 72;
  });
  y += 30;
  games.forEach(g => { tx(x, `Партия ${g.num}`, 60, y + 20, fB(600, 28), C.text); tx(x, WIN_TEXT[g.winner || 'none'] + (g.emergency ? ', аварийная' : ''), W - 60, y + 20, fB(600, 28), g.winner ? teamColor(g.winner) : C.muted, 'right'); y += 70; });
  return c;
}
// Значки для панели статистики карточки
function glyph(x, k, cx, cy, s, col) {
  x.save(); x.strokeStyle = col; x.fillStyle = col; x.lineWidth = s * 0.09; x.lineJoin = 'round'; x.lineCap = 'round'; x.beginPath();
  if (k === 'star') { for (let i = 0; i < 10; i++) { const r = i % 2 ? s * 0.22 : s * 0.5, a = -Math.PI / 2 + i * Math.PI / 5; x.lineTo(cx + r * Math.cos(a), cy + r * Math.sin(a)); } x.closePath(); x.stroke(); }
  if (k === 'cards') { x.rect(cx - s * 0.42, cy - s * 0.3, s * 0.5, s * 0.7); x.rect(cx - s * 0.08, cy - s * 0.42, s * 0.5, s * 0.7); x.stroke(); }
  if (k === 'crown') { x.moveTo(cx - s * 0.45, cy + s * 0.3); x.lineTo(cx - s * 0.45, cy - s * 0.3); x.lineTo(cx - s * 0.2, cy); x.lineTo(cx, cy - s * 0.42); x.lineTo(cx + s * 0.2, cy); x.lineTo(cx + s * 0.45, cy - s * 0.3); x.lineTo(cx + s * 0.45, cy + s * 0.3); x.closePath(); x.stroke(); }
  if (k === 'heart') { x.moveTo(cx, cy + s * 0.4); x.bezierCurveTo(cx - s * 0.6, cy, cx - s * 0.35, cy - s * 0.5, cx, cy - s * 0.18); x.bezierCurveTo(cx + s * 0.35, cy - s * 0.5, cx + s * 0.6, cy, cx, cy + s * 0.4); x.stroke(); }
  if (k === 'mask') { x.ellipse(cx, cy, s * 0.36, s * 0.46, 0, 0, Math.PI * 2); x.stroke(); x.beginPath(); x.ellipse(cx - s * 0.14, cy - s * 0.08, s * 0.08, s * 0.05, 0, 0, Math.PI * 2); x.ellipse(cx + s * 0.14, cy - s * 0.08, s * 0.08, s * 0.05, 0, 0, Math.PI * 2); x.fill(); }
  if (k === 'gavel') { x.translate(cx, cy); x.rotate(-Math.PI / 4); x.rect(-s * 0.34, -s * 0.44, s * 0.46, s * 0.26); x.moveTo(-s * 0.11, -s * 0.18); x.lineTo(-s * 0.11, s * 0.46); x.stroke(); }
  if (k === 'swords') { for (const d of [1, -1]) { const px = cx - d * s * 0.22, py = cy + s * 0.22; x.moveTo(cx - d * s * 0.42, cy + s * 0.42); x.lineTo(cx + d * s * 0.4, cy - s * 0.4); x.moveTo(px - s * 0.13, py - d * s * 0.13); x.lineTo(px + s * 0.13, py + d * s * 0.13); } x.stroke(); }
  if (k === 'target') { x.arc(cx, cy, s * 0.42, 0, Math.PI * 2); x.stroke(); x.beginPath(); x.arc(cx, cy, s * 0.14, 0, Math.PI * 2); x.fill(); }
  x.restore();
}
// Шифры для подписи шаблона: у каждой карточки свой вариант
const SERIALS = ['шаблон MIH-STA', 'серия 13-9-8-19-20-1', 'рамка 4D 49 48 53 54 41', 'код MHS-TA', 'тема MH / STA', 'MXTA'];
function hashStr(s) { let h = 7; for (const c of String(s)) h = (h * 31 + c.charCodeAt(0)) >>> 0; return h; }
// Шесть заклёпок по рамке: размер — номер буквы в алфавите, форма — гласная или согласная
function rivets(x, W, H, M) {
  const L6 = [['M', 13], ['I', 9], ['H', 8], ['S', 19], ['T', 20], ['A', 1]];
  const pos = [[M + 30, M + 30], [W - M - 30, M + 30], [W - M - 18, H / 2], [W - M - 30, H - M - 30], [M + 30, H - M - 30], [M + 18, H / 2]];
  L6.forEach(([ch, n], i) => {
    const [cx, cy] = pos[i], r = 3 + n / 3;
    x.fillStyle = hexA(C.gold, 0.55);
    if ('AEIOU'.includes(ch)) { x.beginPath(); x.arc(cx, cy, r, 0, Math.PI * 2); x.fill(); }
    else x.fillRect(cx - r, cy - r, r * 2, r * 2);
    x.fillStyle = hexA(C.bg, 0.9); x.beginPath(); x.arc(cx, cy, Math.max(1.5, r * 0.3), 0, Math.PI * 2); x.fill();
  });
}
function plate(x, X, Y) {
  const w = 196, h = 60;
  x.save(); x.globalAlpha = 0.38; x.strokeStyle = C.gold; x.fillStyle = hexA(C.bg, 0.55);
  path(x, X, Y, w, h, 10); x.fill(); x.lineWidth = 2; x.stroke();
  path(x, X + 5, Y + 5, w - 10, h - 10, 7); x.lineWidth = 1; x.stroke();
  for (const [cx, cy] of [[X, Y + h / 2], [X + w, Y + h / 2]]) { x.beginPath(); x.moveTo(cx, cy - 7); x.lineTo(cx + 7, cy); x.lineTo(cx, cy + 7); x.lineTo(cx - 7, cy); x.closePath(); x.fillStyle = C.gold; x.fill(); }
  tx(x, 'Нарния', X + w / 2, Y + h / 2 + 9, fD(700, 24), C.gold, 'center');
  x.restore();
}
async function cardCanvasVM(vm, photo) {
  photo = photo || {};
  const egg = SKINS.find(e => e.id === vm.skin) || null;
  await prepareDraw([photo.src, ...(egg ? [...(egg.corners || []).map(c => c.src), egg.mark && egg.mark.src, egg.gun !== false && SKIN_GUN.src] : [])].filter(Boolean));
  const P = { nick: vm.nick, favRole: vm.favRole, photoSrc: photo.src, crop: photo.crop }, pid = vm.pid;
  const ev = { id: vm.evId, title: vm.evTitle, created: vm.evCreated };
  if (typeof VIEW !== 'undefined' && VIEW && vm.mode) V.mode = vm.mode;  // названия ролей на карточке — из режима вечера
  const s = vm.stats, place = vm.place;
  const titles = vm.mxta && !s.titles.includes('mxta') ? ['mxta', ...s.titles] : s.titles; // vm.mxta — у выжимок старого формата
  // связи по выставлениям занимают строку в панели; панель растёт вверх, всё, что над ней, сдвигается вместе с ней
  const rel = s.rel || {}, relCells = vm.scope === 'game' ? [['gavel', 'Фолы', vm.fouls == null ? 'Без фолов' : vm.fouls], ['heart', 'Итог', vm.fate]] : rel.nemesis ? [['swords', 'Злейший враг', rel.nemesis.nick]] : [rel.prosecutor && ['gavel', 'Прокурор', rel.prosecutor.nick], rel.suspect && ['target', 'Главный подозреваемый', rel.suspect.nick]].filter(Boolean);
  const showRoles = vm.scope !== 'lifetime' && vm.scope !== 'game';
  const baseHeight = showRoles ? 320 : 212;
  const extra = vm.scope === 'game' ? 260 : relCells.length ? 104 : 0, ph = baseHeight + extra, py = 1610 - ph;
  const W = 1080, H = 1920, M = 40, R = 56;
  const [c, x] = cv(W, H);
  const fx = M + 8, fw = W - 2 * M - 16, fh = Math.round(fw / FRAME), fy = 300;
  x.save(); path(x, M + 8, M + 8, W - 2 * M - 16, H - 2 * M - 16, R - 6); x.clip();
  const im = P.photoSrc ? img(P.photoSrc) : null;
  if (im && im.complete && im.naturalWidth) { const r = cropRect(im, P.crop, fw, fh); x.drawImage(im, r.x, r.y, r.w, r.h, fx, fy, fw, fh); }
  else { x.globalAlpha = 0.07; tx(x, P.nick.slice(0, 1).toUpperCase(), W / 2, fy + fh * 0.72, fD(800, 720), C.text, 'center'); x.globalAlpha = 1; }
  let gr = x.createLinearGradient(0, fy, 0, fy + 360); gr.addColorStop(0, hexA(C.bg, 1)); gr.addColorStop(1, hexA(C.bg, 0)); x.fillStyle = gr; x.fillRect(0, fy - 2, W, 362);
  gr = x.createLinearGradient(0, fy + fh - 560, 0, fy + fh - 60); gr.addColorStop(0, hexA(C.bg, 0)); gr.addColorStop(1, hexA(C.bg, 1)); x.fillStyle = gr; x.fillRect(0, fy + fh - 560, W, 502);
  x.fillStyle = C.bg; x.fillRect(0, fy + fh - 60, W, H);
  // водяной знак в дымке
  const hs = hashStr(pid + '|' + ev.id);
  // водяной знак — примерно на трёх карточках из десяти, у левого или правого края
  if (hashStr('wm' + pid + ev.id) % 10 < 3) {
    const wx = hs & 2 ? 160 + (hs % 110) : W - 160 - (hs % 110);
    x.save(); x.globalAlpha = 0.028; x.translate(wx, 460 + ((hs >>> 10) % 760)); x.rotate(((hs >>> 20) % 40 - 20) / 100); x.font = fB(600, 28); x.fillStyle = C.text; x.textAlign = 'center';
    x.fillText(hs & 1 ? 'Михста' : 'Mihsta', 0, 0); x.restore();
  }
  const gc = egg && egg.bg ? egg.bg : C.gold;
  const glow = x.createRadialGradient(W / 2, 800, 40, W / 2, 800, egg && egg.bg ? 900 : 820); glow.addColorStop(0, hexA(gc, egg && egg.bg ? 0.2 : 0.1)); glow.addColorStop(1, hexA(gc, 0));
  x.fillStyle = glow; x.fillRect(0, 0, W, H);
  // персональные пасхалки: водяной знак и картинки в нижних углах фото
  // личный значок: в правом нижнем углу фото, полупрозрачный
  if (egg && egg.mark) { const m = img(egg.mark.src); if (m && m.naturalWidth) { const mw = egg.mark.w, mh = mw * m.naturalHeight / m.naturalWidth; x.save(); x.globalAlpha = egg.mark.alpha || 0.42; if (egg.mark.pixel) x.imageSmoothingEnabled = false; x.drawImage(m, W - M - 34 - mw, py - 20 - mh, mw, mh); x.restore(); } }
  // табличка «Нарния» в левом нижнем углу фото
  if (egg && egg.plate !== false) plate(x, M + 36, py - 94);
  // общий автомат целиком, слегка под углом, в левом нижнем углу у наград
  if (egg && egg.gun !== false) { const m = img(SKIN_GUN.src); if (m && m.naturalWidth) { const gw = SKIN_GUN.w, gh = gw * m.naturalHeight / m.naturalWidth; x.save(); x.globalAlpha = 0.45; x.translate(M + 34 + gw / 2, 1812); x.rotate(-0.16); x.drawImage(m, -gw / 2, -gh / 2, gw, gh); x.restore(); } }
  // картинки внизу выглядывают сбоку из-за рамки: видна передняя половина
  for (const cn of (egg && egg.corners) || []) {
    const m = img(cn.src); if (!m || !m.naturalWidth) continue;
    const h = cn.w * m.naturalHeight / m.naturalWidth, X = cn.at === 'left' ? M + 8 - cn.w * 0.5 : W - M - 8 - cn.w * 0.5;
    x.save(); x.globalAlpha = 0.5; x.drawImage(m, X, 1790 - h / 2, cn.w, h); x.restore();
  }
  x.restore();
  // рамка и заклёпки
  x.save(); x.shadowColor = egg && egg.frame ? hexA(egg.frame, 0.75) : hexA(C.gold, 0.6); x.shadowBlur = 44; path(x, M, M, W - 2 * M, H - 2 * M, R); x.strokeStyle = C.gold; x.lineWidth = 8; x.stroke(); x.restore();
  rivets(x, W, H, M);
  if (XC()) { x.save(); path(x, M + 8, M + 8, W - 2 * M - 16, H - 2 * M - 16, R - 6); x.clip(); slashes(x, W - M - 150, H - M - 120, 150); x.restore(); }
  // шапка
  tx(x, C.brand, 100, 138, fD(800, 34), C.gold);
  tx(x, ev.title, 100, 182, fB(500, 26), C.muted, 'left', 560);
  tx(x, new Date(ev.created).toLocaleDateString('ru-RU'), W - 100, 138, fD(700, 28), C.gold, 'right');
  if (hashStr('code' + pid + ev.id) % 10 < 2) tx(x, SERIALS[hashStr(pid + ev.id) % SERIALS.length], W - 100, 178, fB(500, 18), 'rgba(152,168,159,.55)', 'right');
  // ник, место, любимая роль
  let size = 170; const name = P.nick.toUpperCase();
  while (size > 60) { x.font = fD(800, size); if (x.measureText(name).width <= 880) break; size -= 6; }
  x.save(); x.shadowColor = 'rgba(0,0,0,.7)'; x.shadowBlur = 24; tx(x, name, W / 2, 300 + size * 0.35, fD(800, size), '#ffffff', 'center', 900); x.restore();
  let y = 300 + size * 0.35 + 96;
  if (place) { x.save(); x.shadowColor = hexA(C.gold, 0.8); x.shadowBlur = 30; tx(x, `${place} МЕСТО`, W / 2, y, fD(800, 76), C.gold, 'center'); x.restore(); y += 58; }
  if (vm.scope === 'game') tx(x, `Роль: ${roleName(vm.role, vm.mode)} · Место ${vm.seat}`, W / 2, y, fB(600, 32), C.text, 'center', 880);
  else if (P.favRole) { const t = `Любимая роль: ${roleName(P.favRole)}`; x.font = fB(600, 32); const tw = x.measureText(t).width, iw = roleIconOn() && ROLE_ICON[P.favRole] ? 40 : 0; tx(x, t, W / 2 - iw / 2, y, fB(600, 32), C.text, 'center'); roleIcon(x, P.favRole, W / 2 - iw / 2 + tw / 2 + 10, y - 29, 32); }
  // панель статистики
  x.save(); path(x, 90, py, W - 180, ph, 30); x.fillStyle = 'rgba(8,14,12,.88)'; x.fill(); x.strokeStyle = C.line; x.lineWidth = 3; x.stroke(); x.restore();
  x.fillStyle = C.line; x.fillRect(W / 2 - 1, py + 30, 2, 160);
  const cell = (k, label, val, X, Y, maxW) => { glyph(x, k, X + 34, Y + 30, 52, C.gold); tx(x, label, X + 84, Y + 16, fB(500, 26), C.muted, 'left', maxW); tx(x, val, X + 84, Y + 58, fD(800, 40), C.text, 'left', maxW); };
  cell('star', 'Очки', pts(s.pts), 130, py + 36); cell('cards', 'Игры', s.games, W / 2 + 40, py + 36);
  cell('crown', 'Победы', s.wins, 130, py + 122); cell('heart', 'Дожил до конца', s.survived, W / 2 + 40, py + 122);
  if (showRoles) {
  const roles = {}; s.roles.forEach(r => roles[r] = (roles[r] || 0) + 1);
  const rl = Object.entries(roles).map(([r, k]) => roleName(r) + (k > 1 ? ' ×' + k : '')).join(', ') || '—';
  x.fillStyle = C.line; x.fillRect(130, py + 212, W - 260, 2);
  glyph(x, 'mask', 164, py + 262, 52, C.gold);
  if (roleIconOn()) { let rx = 214; x.font = fB(600, 30); for (const [r, k] of Object.entries(roles)) { const t = roleName(r) + (k > 1 ? ' ×' + k : ''); const w = x.measureText(t).width; if (rx + w + 44 > W - 110) { tx(x, '…', rx, py + 274, fB(600, 30), C.text); break; } tx(x, t, rx, py + 274, fB(600, 30), C.text); rx += w + 6; rx += roleIcon(x, r, rx, py + 250, 30) + 22; } if (!s.roles.length) tx(x, '—', 214, py + 274, fB(600, 30), C.text); }
  else tx(x, rl, 214, py + 274, fB(600, 30), C.text, 'left', W - 330);
  }
  if (vm.scope === 'game') {
    x.fillStyle = C.line; x.fillRect(130, py + 212, W - 260, 2);
    cell('gavel', 'Фолы', vm.fouls == null ? 'Без фолов' : vm.fouls, 130, py + 242, W - 324);
    glyph(x, 'heart', 164, py + 362, 52, C.gold);
    tx(x, 'Итог', 214, py + 348, fB(500, 26), C.muted);
    const fate = fitLines(x, vm.fate || '—', W - 324, [34, 32, 30, 28, 26], 600);
    fate.lines.forEach((line, i) => tx(x, line, 214, py + 388 + i * (fate.sz + 6), fate.f, C.text));
  } else if (relCells.length) {
    x.fillStyle = C.line; x.fillRect(130, py + 316, W - 260, 2);
    if (relCells.length === 1) cell(...relCells[0], 130, py + 342, W - 110 - 214);
    else { x.fillRect(W / 2 - 1, py + 336, 2, 70); cell(...relCells[0], 130, py + 342, W / 2 - 234); cell(...relCells[1], W / 2 + 40, py + 342, W / 2 - 234); }
  }
  // награды
  const badges = [...titles.map(k => [k, 1]), ...Object.entries(s.awards)];
  const show = badges.slice(0, 6), bs = 104, gap = 40;
  const bw = show.length * bs + (show.length - 1) * gap; let bx = (W - bw) / 2; const by = 1636;
  show.forEach(([k, n]) => {
    icon(x, k, bx, by, bs);
    if (n > 1) { rr(x, bx + bs - 44, by + bs - 34, 54, 38, 19, C.gold); tx(x, '×' + n, bx + bs - 17, by + bs - 7, fD(800, 22), C.ink, 'center'); }
    const fl = fitLines(x, L.AWARDS[k].name, bs + gap - 6, [20, 18, 16, 15, 14]); fl.lines.forEach((l, j) => tx(x, l, bx + bs / 2, by + bs + 28 + j * (fl.sz + 3), fl.f, C.text, 'center'));
    bx += bs + gap;
  });
  if (!show.length) tx(x, 'Награды впереди', W / 2, by + 60, fB(500, 24), C.dim, 'center');
  const t = { civ: 0, maf: 0, third: 0 }; s.roles.forEach(r => t[L.teamOf(r)]++);
  tx(x, [badges.length > 6 && `и ещё наград: ${badges.length - 6}`, t.civ && `за мирных ${t.civ}`, t.maf && `за мафию ${t.maf}`, t.third && `за третью сторону ${t.third}`].filter(Boolean).join('   '), W / 2, 1826, fB(600, 21), C.dim, 'center');
  // девиз: первые буквы складываются в МИХСТА
  if (hashStr('motto' + pid + ev.id) % 10 < 3) tx(x, 'Мафия. Интрига. Хитрость. Слежка. Тайна. Азарт.', W / 2, 1858, fB(500, 19), 'rgba(152,168,159,.6)', 'center');
  return c;
}

/* ---------- отправка файлов ---------- */
const toBlob = c => new Promise(r => c.toBlob(r, 'image/png'));
async function shareFiles(list, zipName) {
  await prepareDraw();
  const files = [];
  for (const it of list) { const c = await it.fn(); files.push(new File([await toBlob(c)], it.name, { type: 'image/png' })); }
  if (navigator.canShare && navigator.canShare({ files })) { try { await navigator.share({ files }); return; } catch (e) { if (e.name === 'AbortError') return; } }
  if (files.length === 1) downloadBlob(files[0], files[0].name);
  else downloadBlob(await makeZip(files), zipName || 'картинки.zip');
}
function downloadBlob(blob, name) { const a = document.createElement('a'); a.href = URL.createObjectURL(blob); a.download = name; document.body.appendChild(a); a.click(); setTimeout(() => { URL.revokeObjectURL(a.href); a.remove(); }, 1500); }
const CRC = (() => { const t = new Uint32Array(256); for (let n = 0; n < 256; n++) { let c = n; for (let k = 0; k < 8; k++) c = c & 1 ? 0xEDB88320 ^ (c >>> 1) : c >>> 1; t[n] = c >>> 0; } return t; })();
function crc32(b) { let c = 0xFFFFFFFF; for (let i = 0; i < b.length; i++) c = CRC[(c ^ b[i]) & 0xFF] ^ (c >>> 8); return (c ^ 0xFFFFFFFF) >>> 0; }
async function makeZip(files) {
  const enc = new TextEncoder(), parts = [], central = []; let off = 0;
  const d = new Date(), time = (d.getHours() << 11) | (d.getMinutes() << 5) | (d.getSeconds() >> 1), date = ((d.getFullYear() - 1980) << 9) | ((d.getMonth() + 1) << 5) | d.getDate();
  for (const f of files) {
    const data = new Uint8Array(await f.arrayBuffer()), name = enc.encode(f.name), crc = crc32(data);
    const h = new DataView(new ArrayBuffer(30));
    h.setUint32(0, 0x04034b50, true); h.setUint16(4, 20, true); h.setUint16(6, 0x0800, true); h.setUint16(8, 0, true); h.setUint16(10, time, true); h.setUint16(12, date, true);
    h.setUint32(14, crc, true); h.setUint32(18, data.length, true); h.setUint32(22, data.length, true); h.setUint16(26, name.length, true); h.setUint16(28, 0, true);
    parts.push(h.buffer, name, data);
    const cd = new DataView(new ArrayBuffer(46));
    cd.setUint32(0, 0x02014b50, true); cd.setUint16(4, 20, true); cd.setUint16(6, 20, true); cd.setUint16(8, 0x0800, true); cd.setUint16(10, 0, true); cd.setUint16(12, time, true); cd.setUint16(14, date, true);
    cd.setUint32(16, crc, true); cd.setUint32(20, data.length, true); cd.setUint32(24, data.length, true); cd.setUint16(28, name.length, true); cd.setUint32(42, off, true);
    central.push(cd.buffer, name);
    off += 30 + name.length + data.length;
  }
  const cdSize = central.reduce((s, p) => s + (p.byteLength || p.length), 0);
  const e = new DataView(new ArrayBuffer(22));
  e.setUint32(0, 0x06054b50, true); e.setUint16(8, files.length, true); e.setUint16(10, files.length, true); e.setUint32(12, cdSize, true); e.setUint32(16, off, true);
  return new Blob([...parts, ...central, e.buffer], { type: 'application/zip' });
}

/* ---------- тексты ---------- */
const stripTags = s => s.replace(/<[^>]+>/g, '').replace(/&amp;/g, '&').replace(/&lt;/g, '<').replace(/&gt;/g, '>').replace(/&quot;/g, '"').replace(/&#39;/g, "'").trim();
function gameText(g) {
  const comp = L.compute(g, gs(g)); const R = L.gameResults(g, gs(g), comp); const ev = D.evenings[g.evening] || {};
  const out = [`Партия ${g.num}: ${WIN_TEXT[(g.result && g.result.winner) || 'none'].toLowerCase()}${g.result && g.result.emergency ? ' (аварийная)' : ''}`, evLabel(ev), '', 'Роли:'];
  g.players.slice().sort((a, b) => a.seat - b.seat).forEach(p => out.push(`${plT(g, p.pid)} — ${roleName(p.role)}`));
  out.push('', 'Ход партии:');
  g.phases.forEach((ph, i) => {
    if (ph.type === 'night' && ph.n === 0) return;
    const lines = phaseSummary(g, i, comp, true).map(stripTags);
    out.push(`${ph.type === 'night' ? 'Ночь' : 'День'} ${ph.n}${lines.length ? ':' : ': без событий'}`);
    lines.forEach(l => out.push('  ' + l));
  });
  out.push('', 'Итог:');
  R.rows.slice().sort((a, b) => a.seat - b.seat).forEach(r => out.push(`${plT(g, r.pid)}: ${fateText(g, r).toLowerCase()}${R.counts ? `, очков ${pts(r.pts)}` : ''}${r.autoItems.length ? ` (${r.autoItems.map(autoText).join('; ')})` : ''}`));
  if (R.awards.length) {
    out.push('', 'Награды:');
    Object.keys(L.AWARDS).forEach(k => { const ps = bySeat(g, [...new Set(R.awards.filter(a => a.key === k).map(a => a.pid))]); if (ps.length) out.push(`${L.AWARDS[k].name}: ${ps.map(p => plT(g, p)).join(', ')}`); });
  }
  return out.join('\n');
}
function eveningText(ev) {
  const E = L.eveningStats(eveningGames(ev), gs);
  const out = [evLabel(ev), `Партий ${E.total}, игроков ${E.players.length}`, `Победы: мирные ${E.wins.civ}, мафия ${E.wins.maf}${E.wins.third ? `, третья сторона ${E.wins.third}` : ''}`, '', 'Очки:'];
  E.players.forEach(p => out.push(`${placeOf(E, p.pid)}. ${(D.players[p.pid] || {}).nick || '?'} — ${pts(p.pts)} (игр ${p.games}, побед ${p.wins})`));
  const titled = E.players.filter(p => p.titles.length);
  if (titled.length) { out.push('', 'Титулы вечера:'); titled.forEach(p => out.push(`${(D.players[p.pid] || {}).nick}: ${p.titles.map(k => L.AWARDS[k].name).join(', ')}`)); }
  out.push('', 'Партии:');
  eveningGames(ev).filter(g => g.status === 'finished').forEach(g => out.push(`${g.num}. ${WIN_TEXT[g.result.winner || 'none']}${g.result.emergency ? ' (аварийная)' : ''}`));
  return out.join('\n');
}

/* ---------- запуск ---------- */
window.addEventListener('DOMContentLoaded', async function init() {
  setupInstall();
  if (GUEST) { D = freshData(); fitViewport(); if (EDIT) startEditor(); else if (ROOM) startRoom(); else startViewer(); return; }
  try { await DB.open(); D = migrate((await DB.get('data')) || freshData()); }
  catch (e) { D = migrate(freshData()); U.saveErr = 'open'; DB.set = async () => { throw new Error('storage'); }; }
  ensureEvening(); render(); fitViewport();
  featureInit();
  if (D.cloud && D.cloud.email) cloudInit(true).catch(() => {});
  if (navigator.storage && navigator.storage.persist) navigator.storage.persist().catch(() => {});
});
function setupInstall() {
  if (EDIT || ROOM) { $('link[rel=manifest]')?.remove(); return; }
  if (!('serviceWorker' in navigator) || !location.protocol.startsWith('http')) return;
  // У установленного экрана игроков собственный адрес запуска и идентификатор.
  const viewerManifest = () => {
    if (VIEW && navigator.serviceWorker.controller) $('link[rel=manifest]').href = 'viewer.webmanifest?v=' + encodeURIComponent(VIEW) + '&sw=' + Date.now();
  };
  navigator.serviceWorker.addEventListener('controllerchange', viewerManifest);
  navigator.serviceWorker.register('sw.js').then(() => navigator.serviceWorker.ready).then(viewerManifest).catch(() => {});
}

/* ---------- перетаскивание игроков при рассадке ---------- */
document.addEventListener('pointerdown', e => {
  const grip = e.target.closest('.grip'); if (!grip) return;
  const row = grip.closest('.srow'), list = row.parentElement, rows = [...list.children];
  const from = rows.indexOf(row), h = row.offsetHeight, y0 = e.clientY;
  let to = from;
  row.classList.add('dragging'); grip.setPointerCapture(e.pointerId); e.preventDefault();
  const move = ev => {
    const dy = ev.clientY - y0; row.style.transform = `translateY(${dy}px)`;
    to = clamp(from + Math.round(dy / h), 0, rows.length - 1);
    rows.forEach((r, i) => { if (r === row) return; let s = 0; if (from < to && i > from && i <= to) s = -h; if (from > to && i < from && i >= to) s = h; r.style.transform = s ? `translateY(${s}px)` : ''; });
  };
  const up = () => {
    grip.removeEventListener('pointermove', move); grip.removeEventListener('pointerup', up); grip.removeEventListener('pointercancel', up);
    rows.forEach(r => { r.style.transform = ''; }); row.classList.remove('dragging');
    if (to === from) return;
    const order = rows.map(r => r.dataset.p); const [m] = order.splice(from, 1); order.splice(to, 0, m);
    mutG(g => { order.forEach((pid, i) => { gp(g, pid).seat = i + 1; }); });
  };
  grip.addEventListener('pointermove', move); grip.addEventListener('pointerup', up); grip.addEventListener('pointercancel', up);
});

/* ---------- горячие клавиши ---------- */
let foulBuf = null, foulT = null;
function foulCommit() {
  clearTimeout(foulT); const seat = +foulBuf; foulBuf = null;
  const g = game(); if (!g || g.status === 'setup') return;
  const p = g.players.find(x => x.seat === seat);
  if (p) ACT.foul({ p: p.pid }); else toast('Нет игрока с номером ' + seat);
}
function runHotkey(id) {
  const click = k => { const b = $(`.bar [data-k="${k}"]`); if (b && !b.disabled) { b.click(); return true; } return false; };
  if (id === 'timer') { if ($('#clk')) ACT.timerToggle(); }
  else if (id === 'next' || id === 'back') click(id);
  else if (id === 'phase') { if (!click('phase')) click('next'); }
  else if (id === 'foul') { if (game() && !L.foulsOn(game())) toast('В этой партии играют без фолов'); else { foulBuf = ''; toast('Фол: наберите номер места'); } }
  else if (id === 'sleep' || id === 'skip') { if ($('[data-a=nightMark]')) ACT.nightMark({ v: id }); }
  else if (id === 'mask') { if ($('[data-a=maskToggle]')) ACT.maskToggle(); }
  else if (id === 'secret') { if (game() && game().status !== 'setup') ACT.toggleSecret(); }
  else if (id === 'undo') undo();
}
document.addEventListener('keydown', e => {
  const combo = (e.ctrlKey || e.metaKey ? 'ctrl+' : '') + (e.key.length === 1 ? e.key.toLowerCase() : e.key);
  if (U.keyWait) {
    if (['Control', 'Meta', 'Shift', 'Alt'].includes(e.key)) return;
    e.preventDefault(); D.ui.keys = Object.assign({}, D.ui.keys, { [U.keyWait]: e.key === 'Escape' ? '' : combo }); U.keyWait = null; save(); render(); return;
  }
  if (e.key === 'Escape' && U.crop) { ACT.cropCancel(); return; }
  if (e.key === 'Escape' && U.sheet) { closeSheet(); return; }
  if (e.target.matches('input,textarea,select') || U.crop) return;
  if (foulBuf !== null) {
    if (/^\d$/.test(e.key)) { e.preventDefault(); foulBuf += e.key; clearTimeout(foulT); foulT = setTimeout(foulCommit, 900); toast('Фол: место ' + foulBuf); return; }
    if (e.key === 'Enter') { e.preventDefault(); foulCommit(); return; }
    if (e.key === 'Escape') { foulBuf = null; toast('Фол отменён'); return; }
  }
  if (U.sheet) {
    if (e.key === 'Escape') { closeSheet(); return; }
    if (U.sheet.type === 'picker' && /^\d$/.test(e.key)) { const i = $('#pkNum'); if (i) i.focus(); return; }
    return;
  }
  if (U.gal) { if (e.key === 'Escape') ACT.galClose(); if (e.key === 'ArrowRight') galGo(U.gal.i + 1); if (e.key === 'ArrowLeft') galGo(U.gal.i - 1); return; }
  const id = HOTKEYS.map(h => h[0]).find(k => keyOf(k) && keyOf(k).toLowerCase() === combo.toLowerCase());
  if (!id) return;
  e.preventDefault(); runHotkey(id);
});

/* ---------- удержание для тайного результата ---------- */
document.addEventListener('pointerdown', e => {
  const h = e.target.closest('.hold'); if (!h) return;
  h.dataset.label = h.dataset.label || h.textContent; h.textContent = h.dataset.secret; h.classList.add('shown');
  const off = () => { h.textContent = h.dataset.label; h.classList.remove('shown'); window.removeEventListener('pointerup', off); window.removeEventListener('pointercancel', off); };
  window.addEventListener('pointerup', off); window.addEventListener('pointercancel', off);
});

/* ---------- пасхалки интерфейса ---------- */
let flickCool = 0;
function flick(el) { const now = Date.now(); if (now - flickCool < 60000 && el.dataset.hover) return; flickCool = now; el.classList.remove('flicking'); void el.offsetWidth; el.classList.add('flicking'); setTimeout(() => el.classList.remove('flicking'), 450); }
let pressT = null;
document.addEventListener('pointerdown', e => { const el = e.target.closest('.flick'); if (!el) return; clearTimeout(pressT); pressT = setTimeout(() => flick(el), 550); });
['pointerup', 'pointercancel', 'pointerleave'].forEach(t => document.addEventListener(t, () => clearTimeout(pressT)));
document.addEventListener('mouseover', e => { const el = e.target.closest('.flick'); if (el && matchMedia('(hover: hover)').matches) { el.dataset.hover = '1'; flick(el); } });

/* ---------- персональные пасхалки ---------- */
// Персональные пасхалки на карточке: свечение рамки, свечение фона, водяной знак, небольшие полупрозрачные картинки в углах фото
const SKINS = [
  // Персональное оформление карточек под ники конкретных игроков (свечение рамки, водяной знак, картинки в углах).
  // В публичной копии реестр пуст: ники и картинки друзей остаются только в рабочей версии.
  // Формат записи: { id: 'demo', names: ['ник', 'nick'], outline: '#39d98a', mark: { src: 'eggs/demo.webp', w: 200 } }
];
// Общие пасхалки для всех из списка: полупрозрачный автомат внизу у наград и табличка «Нарния» в углу
const SKIN_GUN = { src: 'eggs/gun-common.webp', w: 210 };
const normNick = s => String(s || '').trim().toLowerCase().replace(/ё/g, 'е');
// Пасхалка привязана к первому нику, под которым ведущий записал игрока: смена ника её не отнимает,
// а игрок, переименованный в чужой ник, её не получает
const origNick = p => (p.nicks && p.nicks.length ? p.nicks[0].nick : p.nick);
function skinFor(pid) { const p = D.players[pid]; if (!p) return null; const k = nickKey(normNick(origNick(p))); return SKINS.find(e => (e.h || e.names.map(n => nickKey(normNick(n)))).includes(k)) || null; }
// Отпечаток ника (сборка кладёт в реестр только отпечатки, не сами ники)
function nickKey(n) { let a = 0xdeadbeef ^ 13, b = 0x41c6ce57 ^ 19; for (let i = 0; i < n.length; i++) { const c = n.charCodeAt(i); a = Math.imul(a ^ c, 2654435761); b = Math.imul(b ^ c, 1597334677); } a = Math.imul(a ^ (a >>> 16), 2246822507) ^ Math.imul(b ^ (b >>> 13), 3266489909); b = Math.imul(b ^ (b >>> 16), 2246822507) ^ Math.imul(a ^ (a >>> 13), 3266489909); return (b >>> 0).toString(36) + (a >>> 0).toString(36); }
// В интерфейсе пасхалка — только тонкая обводка строки и ника в цвет игрока
const skinId = pid => (skinFor(pid) || {}).id || null;
function nickHl(pid) { return nickHlById(skinId(pid)); }
function nickHlById(id) { const e = SKINS.find(x => x.id === id); if (!e || !e.outline) return ''; const c = e.outline; return ` hl" style="--hl-line:${hexA(c, 0.32)};--hl-soft:${hexA(c, 0.55)}`; }
function mixHex(a, b, t) { const p = h => [1, 3, 5].map(i => parseInt(h.slice(i, i + 2), 16)); const x = p(a), y = p(b); return `rgb(${x.map((v, i) => Math.round(v + (y[i] - v) * t)).join(',')})`; }
function hexA(h, a) { const n = parseInt(h.slice(1), 16); return `rgba(${n >> 16 & 255},${n >> 8 & 255},${n & 255},${a})`; }

/* ---------- галерея материалов вечера ---------- */
function galItems(ev) {
  const E = L.eveningStats(eveningGames(ev), gs);
  const items = [{ kind: 'eve', title: 'Итоги вечера' }, { kind: 'board', title: 'Таблица очков' }];
  eveningGames(ev).filter(g => g.status === 'finished').forEach(g => items.push({ kind: 'game', id: g.id, title: `Партия ${g.num}` }));
  E.players.forEach(p => items.push({ kind: 'card', id: p.pid, title: (D.players[p.pid] || {}).nick || 'Игрок' }));
  return items;
}
function galDraw(ev, it) { if (it.draw) return it.draw(); return it.kind === 'eve' ? drawEvening(ev) : it.kind === 'board' ? drawBoard(ev) : it.kind === 'game' ? drawGame(D.games[it.id]) : cardCanvas(ev, it.id); }
function galFile(it, i) { return it.file || (it.draw ? (it.kind === 'eve' ? 'итоги-вечера.png' : it.kind === 'board' ? 'очки-вечера.png' : it.kind === 'game' ? `${it.title}.png` : `${String(i + 1).padStart(2, '0')}-${it.title}.png`) : galName(it, i)); }
function galName(it, i) { return it.kind === 'eve' ? 'итоги-вечера.png' : it.kind === 'board' ? 'очки-вечера.png' : it.kind === 'game' ? `партия-${D.games[it.id].num}.png` : `${String(i + 1).padStart(2, '0')}-${it.title}.png`; }
let galQueue = Promise.resolve();
function galLoad(i, force) {
  const G = U.gal; if (!G || i < 0 || i >= G.items.length) return;
  const show = () => { const im = document.querySelector(`#gal img[data-i="${i}"]`); if (im && G.cache[i]) im.src = G.cache[i]; };
  if (G.cache[i] && !force) return show();
  const ver = G.ver;
  galQueue = galQueue.then(async () => {
    if (U.gal !== G || G.ver !== ver) return;
    await prepareDraw();
    const c = await galDraw(D.evenings && D.evenings[G.ev], G.items[i]);
    if (U.gal !== G || G.ver !== ver) return;
    G.cache[i] = c.toDataURL('image/jpeg', 0.88); show();
  }).catch(() => {});
}
function renderGallery() {
  const el = $('#gal'), G = U.gal;
  if (!G) { el.className = ''; el.innerHTML = ''; return; }
  el.className = 'on';
  if (G.grid) {
    el.innerHTML = `<div class="gal-top"><div class="grow"><div class="kind">${G.items.length} картинок</div><b>Материалы вечера</b></div><button class="btn sm" data-a="galMode">Листать</button><button class="ibtn" data-a="galClose" aria-label="Закрыть">${I.x}</button></div>
      <div class="gal-grid">${G.items.map((it, i) => `<button class="gal-th" data-a="galPick" data-v="${i}"><img data-i="${i}" alt=""><span>${esc(it.kind === 'card' ? it.title : it.title)}</span></button>`).join('')}</div>
      <div class="gal-bot one"><button class="btn gold" data-a="galAll">Скачать все</button></div>`;
    G.items.forEach((_, i) => galLoad(i));
    return;
  }
  el.innerHTML = `<div class="gal-top"><div class="grow"><div class="kind" id="galN"></div><b id="galT"></b></div><button class="btn sm" data-a="galMode">Сетка</button><button class="ibtn" data-a="galClose" aria-label="Закрыть">${I.x}</button></div>
    <div class="gal-strip" id="galStrip">${G.items.map((it, i) => `<div class="gal-slide"><img data-i="${i}" alt="${esc(it.title)}"></div>`).join('')}</div>
    <div class="gal-bot${G.viewer || G.fixed ? ' four' : ''}"><button class="btn" data-a="galPrev" aria-label="Предыдущая">‹</button>${G.viewer || G.fixed ? '' : '<button class="btn" data-a="galEdit">Изменить</button>'}<button class="btn gold" data-a="galSave">Скачать</button><button class="btn" data-a="galAll">Все</button><button class="btn" data-a="galNext" aria-label="Следующая">›</button></div>`;
  const strip = $('#galStrip');
  strip.scrollLeft = G.i * strip.clientWidth;
  let t = null;
  strip.addEventListener('scroll', () => { clearTimeout(t); t = setTimeout(() => { const i = Math.round(strip.scrollLeft / strip.clientWidth); if (i !== G.i) { G.i = i; galMeta(); } }, 80); });
  galMeta();
}
function galMeta() {
  const G = U.gal; if (!G) return; const it = G.items[G.i]; if (!it) return;
  $('#galN').textContent = `${G.i + 1} из ${G.items.length}`; $('#galT').textContent = it.kind === 'card' ? 'Карточка: ' + it.title : it.title;
  galLoad(G.i); galLoad(G.i + 1); galLoad(G.i - 1);
}
function galGo(i) { const G = U.gal; if (!G) return; i = clamp(i, 0, G.items.length - 1); const s = $('#galStrip'); s.scrollTo({ left: i * s.clientWidth, behavior: 'smooth' }); G.i = i; galMeta(); }
// после любой правки данных картинки пересобираются
function galRefresh() {
  const G = U.gal; if (!G || G.viewer) return;
  if (G.fixed) { G.ver++; G.cache = {}; if (G.grid) G.items.forEach((_, i) => galLoad(i)); else galMeta(); return; }
  const cur = G.items[G.i];
  const items = galItems(D.evenings[G.ev]);
  const same = items.length === G.items.length && items.every((x, i) => x.kind === G.items[i].kind && x.id === G.items[i].id);
  G.ver++; G.cache = {};
  if (!same) { G.items = items; G.i = Math.max(0, items.findIndex(x => x.kind === cur.kind && x.id === cur.id)); renderGallery(); }
  else if (G.grid) G.items.forEach((_, i) => galLoad(i));
  else galMeta();
}
Object.assign(ACT, {
  gamePlayerCard(d) { const g = D.games[d.g]; if (g) openGamePlayerGallery(gameVM(g), d.p, hostPhoto, false); },
  galOpen(d) {
    const ev = D.evenings[d.v]; const items = galItems(ev);
    const i = d.p ? Math.max(0, items.findIndex(x => x.kind === 'card' && x.id === d.p)) : 0;
    U.gal = { ev: ev.id, items, i, cache: {}, ver: 1, grid: !d.p }; renderGallery();
  },
  galClose() { U.gal = null; renderGallery(); },
  galMode() { U.gal.grid = !U.gal.grid; renderGallery(); },
  galPick(d) { U.gal.grid = false; U.gal.i = +d.v; renderGallery(); },
  galPrev() { galGo(U.gal.i - 1); }, galNext() { galGo(U.gal.i + 1); },
  galSave() { const G = U.gal, it = G.items[G.i]; shareFiles([{ fn: () => galDraw(D.evenings[G.ev], it), name: galFile(it, G.i) }]); },
  galAll() { const G = U.gal; toast('Готовлю все картинки…'); shareFiles(G.items.map((it, i) => ({ fn: () => galDraw(D.evenings[G.ev], it), name: galFile(it, i) })), 'материалы-вечера.zip'); },
  galEdit() {
    const G = U.gal, it = G.items[G.i];
    if (it.kind === 'card') openSheet(editSheetFor(it.id));
    else if (it.kind === 'game') { U.gal = null; renderGallery(); D.curGame = it.id; U.viewIdx = null; U.tab = 'game'; save(); render(); scrollTop(); toast('Правьте итог, баллы или ход партии — картинка обновится'); }
    else openSheet({ type: 'evTitle', ev: G.ev, title: D.evenings[G.ev].title });
  },
  evTitleDo() { const s = U.sheet; const t = (s.title || '').trim(); if (!t) return; mut(() => { D.evenings[s.ev].title = t; }); closeSheet(); },
});
SHEETS.info = s => [s.title, `<div style="white-space:pre-line;line-height:1.55">${esc(s.text)}</div>${s.html || ''}`];
SHEETS.evTitle = s => ['Название вечера', `<label class="field"><span>Название</span><input id="evtIn" value="${esc(s.title)}" data-i="evtIn" autocomplete="off" enterkeyhint="done"></label><button class="btn gold block" data-a="evTitleDo">Сохранить</button>`];
document.addEventListener('input', e => { if (e.target.dataset.i === 'evtIn') U.sheet.title = e.target.value; });


/* ---------- установка как приложения ---------- */
let installEvt = null;
const isStandalone = () => matchMedia('(display-mode: standalone)').matches || navigator.standalone === true;
const isIOS = () => /iphone|ipad|ipod/i.test(navigator.userAgent) || (navigator.platform === 'MacIntel' && navigator.maxTouchPoints > 1);
window.addEventListener('beforeinstallprompt', e => { e.preventDefault(); installEvt = e; if (D && !GUEST) render(); });
window.addEventListener('appinstalled', () => { installEvt = null; toast('Приложение установлено'); if (D && !GUEST) render(); });
function installBtn() { return isStandalone() ? '' : `<div class="sp"></div><button class="btn block" data-a="install">Установить приложение</button>`; }
ACT.install = async () => {
  if (installEvt) { installEvt.prompt(); try { await installEvt.userChoice; } catch (e) {} installEvt = null; render(); return; }
  const inApp = /telegram|instagram|fbav|vk/i.test(navigator.userAgent);
  openSheet({ type: 'info', title: 'Установить приложение', text: isIOS()
    ? 'Откройте сайт в Safari.\n1. Нажмите «Поделиться» (квадрат со стрелкой вверх).\n2. Выберите «На экран Домой».\n3. Нажмите «Добавить».\n\nПриложение появится на главном экране и будет работать без адресной строки и без интернета.'
    : (inApp ? 'Сейчас сайт открыт внутри другого приложения. Нажмите ⋮ и выберите «Открыть в браузере», затем снова нажмите «Установить приложение».\n\n' : '')
      + 'В Chrome: меню ⋮ → «Установить приложение» или «Добавить на главный экран».\nВ Samsung Internet: меню ≡ → «Добавить страницу на» → «Главный экран».' });
};

/* ---------- статистика за всё время ---------- */
const PERIODS = [['all', 'Всё'], ['year', 'Год'], ['season', 'Сезон'], ['month', 'Месяц'], ['last5', '5 вечеров']];
/* Рейтинг и итоги считаются за календарный период, а не за «последние N дней»: с первого числа нового месяца,
   сезона или года борьба начинается заново. Сезоны — времена года: зима (декабрь–февраль), весна, лето, осень.
   off — сдвиг от текущего периода (0 — текущий, -1 — прошлый). Вечер целиком относится к периоду, в котором начался */
const PKIND = {
  month: { len: 1, of: 'месяца', at: 'за месяц', none: 'В этом месяце' },
  season: { len: 3, of: 'сезона', at: 'за сезон', none: 'В этом сезоне' },
  year: { len: 12, of: 'года', at: 'за год', none: 'В этом году' },
};
function periodRange(kind, off, now) {
  const d = now || new Date(), y = d.getFullYear(), m = d.getMonth();
  const start = kind === 'year' ? 12 * off : kind === 'season' ? (m < 2 ? -1 : 2 + Math.floor((m - 2) / 3) * 3) + 3 * off : m + off;
  return [new Date(y, start, 1), new Date(y, start + PKIND[kind].len, 1)];
}
const SEASON_NAME = { 11: 'Зима', 2: 'Весна', 5: 'Лето', 8: 'Осень' };
function periodTitle(kind, from) {
  const y = from.getFullYear();
  if (kind === 'year') return y + ' год';
  if (kind === 'season') return SEASON_NAME[from.getMonth()] + ' ' + (from.getMonth() === 11 ? y + '–' + (y + 1) : y);
  const t = from.toLocaleDateString('ru-RU', { month: 'long', year: 'numeric' }).replace(/\s*г\.$/, ''); return t[0].toUpperCase() + t.slice(1);
}
const periodLabel = period => (PKIND[period] ? periodTitle(period, periodRange(period, 0)[0]) : period === 'all' ? 'Всё время' : PERIODS.find(p => p[0] === period)[1]);
const SORTS = [['pts', 'Очки'], ['avg', 'Среднее'], ['rate', '% побед'], ['games', 'Игр']];
const MIN_GAMES = 5;
U.dver = 0; U.stat = { period: 'all', sort: 'pts', view: 'rating', prof: null, month: 0, pk: 'month' };
function lifeList(period) {
  const range = PKIND[period] ? periodRange(period, 0) : null;
  const key = period + ':' + U.dver + ':' + (range ? +range[0] : '');
  if (U.lifeCache && U.lifeCache.key === key) return U.lifeCache.list;
  const evs = Object.values(D.evenings).filter(e => e.games.length).sort((a, b) => b.created - a.created);
  const last5 = new Set(evs.slice(0, 5).map(e => e.id));
  const include = period === 'last5' ? e => last5.has(e.id) : range ? e => (e.created || 0) >= +range[0] && (e.created || 0) < +range[1] : () => true;
  const list = L.lifetimeStats(evs.map(e => ({ id: e.id, created: e.created, games: eveningGames(e) })), gs, include);
  list.forEach(x => { const P = D.players[x.pid] || {}; x.nick = P.nick || '?'; x.favRole = P.favRole || null; x.skin = skinId(x.pid); });
  rankLife(list);
  U.lifeCache = { key, list };
  return list;
}
function rankLife(list) { list.forEach(x => { x.place = 1 + list.filter(y => y.pts > x.pts).length; }); return list; }
const pct = x => Math.round(x * 100) + '%';
function sortLife(list, sort) {
  const f = { pts: x => x.pts, avg: x => x.avg, rate: x => x.winRate, games: x => x.games }[sort];
  const need = sort === 'avg' || sort === 'rate';
  return list.slice().sort((a, b) => (need ? (b.games >= MIN_GAMES) - (a.games >= MIN_GAMES) : 0) || f(b) - f(a) || b.games - a.games);
}
// Карточка «за всё время» из строки статистики — одинаково у ведущего и у зрителя
function lifeCardVM(x) {
  const roles = []; Object.entries(x.roles).sort((a, b) => b[1].games - a[1].games).forEach(([r, v]) => { for (let i = 0; i < v.games; i++) roles.push(r); });
  const awards = {};
  Object.entries(x.titles).sort((a, b) => b[1] - a[1]).forEach(([k, v]) => { awards[k] = v; });
  Object.entries(x.awards).sort((a, b) => b[1] - a[1]).forEach(([k, v]) => { awards[k] = v; });
  return { scope: 'lifetime', pid: x.pid, evId: 'all', evTitle: 'За всё время', evCreated: Date.now(), nick: x.nick, favRole: x.favRole, skin: x.skin, place: x.place,
    stats: { games: x.games, wins: x.wins, survived: x.survived, pts: x.pts, roles, awards, titles: [] } };
}
function lifeRowHTML(x, sort, a) {
  const main = sort === 'avg' ? pts(x.avg) : sort === 'rate' ? pct(x.winRate) : sort === 'games' ? x.games : pts(x.pts);
  const low = (sort === 'avg' || sort === 'rate') && x.games < MIN_GAMES;
  return `<button class="li${nickHlById(x.skin)}${low ? ' low' : ''}" data-a="${a}" data-p="${x.pid}"><span class="place">${x.place}</span>${a === 'lifeProf' ? avatar(x.pid) : vAvatar(x)}
    <span class="main"><b>${esc(x.nick)}</b><br><span class="small muted">игр ${x.games}, побед ${pct(x.winRate)}, среднее ${pts(x.avg)}</span></span><span class="pts">${main}</span></button>`;
}
function ratingHTML(list, a) {
  const st = U.stat;
  const seg = (key, opts, act) => `<div class="seg">${opts.map(([k, t]) => `<button class="${st[key] === k ? 'on' : ''}" data-a="${act}" data-v="${k}">${t}</button>`).join('')}</div>`;
  const sorted = sortLife(list, st.sort);
  return `${a === 'lifeProf' ? seg('period', PERIODS, 'lifePeriod') + '<div class="sp"></div>' : ''}${seg('sort', SORTS, 'lifeSort')}
    ${st.sort === 'avg' || st.sort === 'rate' ? `<div class="small muted" style="margin:8px 4px 0">В рейтинг по среднему и % побед входят игроки от ${MIN_GAMES} игр, остальные ниже.</div>` : ''}
    <div class="sp"></div>${sorted.length ? `<div class="card list">${sorted.map(x => lifeRowHTML(x, st.sort, a)).join('')}</div>` : '<div class="empty"><b>Пока пусто</b>Статистика появится после завершённых партий.</div>'}`;
}
function profileHTML(x, host) {
  if (!x) return '<div class="empty"><b>Нет данных</b>У игрока пока нет завершённых партий за этот период.</div>';
  const P = host ? D.players[x.pid] : null;
  const teams = [['civ', 'Мирные'], ['maf', 'Мафия'], ['third', 'Третья сторона']].filter(([k]) => x.teams[k].games);
  const roles = Object.entries(x.roles).sort((a, b) => b[1].games - a[1].games);
  const badges = [...Object.entries(x.titles).sort((a, b) => b[1] - a[1]), ...Object.entries(x.awards).sort((a, b) => b[1] - a[1])];
  const old = P && (P.nicks || []).length ? P.nicks.slice().reverse().map(n => esc(n.nick)).join(', ') : '';
  return `<button class="btn ghost block" data-a="${host ? 'lifeBack' : 'vLifeBack'}">Назад к рейтингу</button><div class="sp"></div>
    <div class="center">${host ? avatar(x.pid, true) : vAvatar(x, true)}<div class="hero-t" style="font-size:30px;margin-top:10px">${esc(x.nick)}</div>
      <div class="small muted">${x.place} место по очкам${x.favRole ? `, любимая роль ${roleH(x.favRole)}` : ''}</div>${old ? `<div class="small muted">Прежние ники: ${old}</div>` : ''}</div>
    <div class="sp"></div>
    <div class="stats"><div><b>${x.games}</b><span>игр</span></div><div><b>${pct(x.winRate)}</b><span>побед</span></div><div><b>${pts(x.pts)}</b><span>очков</span></div><div><b>${pts(x.avg)}</b><span>в среднем</span></div></div>
    <div class="sp"></div>
    <div class="stats"><div><b>${x.evenings}</b><span>вечеров</span></div><div><b>${pct(x.survived / x.games)}</b><span>дожил</span></div><div><b>${(x.noms / x.games).toFixed(1).replace('.', ',')}</b><span>выставлен за игру</span></div><div><b>${x.foulGames ? (x.fouls / x.foulGames).toFixed(1).replace('.', ',') : '—'}</b><span>фолов за игру</span></div></div>
    <h2>Команды</h2><div class="card list">${teams.map(([k, t]) => `<div class="li"><span class="main team-${k}"><b>${t}</b></span><span class="small muted">игр ${x.teams[k].games}</span><span class="pts">${pct(x.teams[k].wins / x.teams[k].games)}</span></div>`).join('')}</div>
    <h2>Роли</h2><div class="card list">${roles.map(([r, v]) => `<div class="li"><span class="main ${teamCls(r)}">${roleH(r)}</span><span class="small muted">игр ${v.games}</span><span class="pts">${pct(v.wins / v.games)}</span></div>`).join('')}</div>
    ${badges.length ? `<h2>Награды и титулы</h2><div class="badges">${badges.map(([k, c]) => `<button class="badge2" data-a="awardInfo" data-v="${k}" data-p="${x.pid}"><img class="${tierCls(k).trim()}" src="${awIcon(k)}" alt=""><span>${esc(L.AWARDS[k].name)}</span>${c > 1 ? `<span class="x">×${c}</span>` : ''}</button>`).join('')}</div>` : ''}
    <h2>Разное</h2><div class="card list">
      <div class="li"><span class="main">Убит в первую ночь</span><span class="pts">${x.firstNight}</span></div>
      <div class="li"><span class="main">Убит ночью всего</span><span class="pts">${x.nightDeaths}</span></div>
      <div class="li"><span class="main">Изгнан голосованием</span><span class="pts">${x.expelled}</span></div>
      <div class="li"><span class="main">Удалён</span><span class="pts">${x.removed}</span></div>
      <div class="li"><span class="main">Лучший ход засчитан</span><span class="pts">${x.best.n}${x.best.n ? `<small>+${pts(x.best.pts)}</small>` : ''}</span></div></div>
    <div class="sp"></div><button class="btn gold block" data-a="${host ? 'lifeCards' : 'vLifeCards'}" data-p="${x.pid}">Карточка за всё время</button>
    ${host ? `<div class="sp"></div><button class="btn block" data-a="editPlayer" data-p="${x.pid}">Фото и профиль</button>` : ''}`;
}
/* ---------- итоги месяца и сезона ---------- */
const dmy = d => d.toLocaleDateString('ru-RU', { day: '2-digit', month: '2-digit', year: 'numeric' });
const bestVal = b => (b.fmt === 'pct' ? pct(b.value) : b.fmt === 'pts' ? pts(b.value) : String(b.value));
const bestTone = b => (b.team ? C[b.team] : b.bad ? C.maf : C.gold);
function periodVM(kind, off) {
  const [from, to] = periodRange(kind, off), last = new Date(to - 864e5), K = PKIND[kind];
  const key = kind + ':' + +from + ':' + U.dver;
  if (U.monthCache && U.monthCache.key === key) return U.monthCache.vm;
  const evs = Object.values(D.evenings).filter(e => e.games.length).map(e => ({ id: e.id, created: e.created, games: eveningGames(e) }));
  const S = L.periodStats(evs, gs, e => (e.created || 0) >= +from && (e.created || 0) < +to, K.of);
  const nickOf = pid => (D.players[pid] || {}).nick || '?';
  const best = S.best.map(b => Object.assign({}, b, { nicks: b.pids.map(nickOf), valText: bestVal(b) }));
  const won = pid => best.filter(b => b.pids.includes(pid)).map(b => b.key);
  const board = rankLife(S.players).sort((a, b) => b.pts - a.pts || b.wins - a.wins).map(x => ({ pid: x.pid, skin: skinId(x.pid), place: x.place, nick: nickOf(x.pid), games: x.games, wins: x.wins, pts: x.pts, titles: won(x.pid) }));
  const vm = { kind, of: K.of, at: K.at, title: periodTitle(kind, from), dates: `${dmy(from)} — ${dmy(last)}`, evenings: S.evenings, total: S.total, emergency: S.totalAll - S.total, wins: S.wins, players: board.length, board, best };
  U.monthCache = { key, vm };
  return vm;
}
function viewMonth() {
  const kind = U.stat.pk || 'month', off = U.stat.month || 0, vm = periodVM(kind, off);
  const nav = `<div class="seg" style="margin-bottom:10px">${[['month', 'Месяц'], ['season', 'Сезон']].map(([k, t]) => `<button class="${kind === k ? 'on' : ''}" data-a="periodKind" data-v="${k}">${t}</button>`).join('')}</div>
    <div class="row" style="align-items:center;gap:8px;margin-bottom:12px"><button class="ibtn" data-a="monthGo" data-v="-1" aria-label="Предыдущий период">${I.left}</button>
    <b class="grow" style="text-align:center">${esc(vm.title)}</b><button class="ibtn" data-a="monthGo" data-v="1" aria-label="Следующий период" ${off >= 0 ? 'disabled' : ''}>${I.right}</button></div>`;
  if (!vm.total) return nav + `<div class="empty"><b>${PKIND[kind].none} партий нет</b>Итоги появятся после первой завершённой партии.</div>`;
  const w = (cls, n, t) => `<div><b class="${cls}">${n}</b><span>${t}</span></div>`;
  const notes = [vm.wins.none ? 'без победителя: ' + vm.wins.none : '', vm.emergency ? 'аварийных: ' + vm.emergency + ' (в победы и очки не входят)' : ''].filter(Boolean);
  return `${nav}
  <div class="stats three">${w('', vm.total, 'партий')}${w('', vm.evenings, 'вечеров')}${w('', vm.players, 'игроков')}</div><div class="sp" style="height:8px"></div>
  <div class="stats${vm.wins.third ? ' three' : ' two'}">${w('win-civ', vm.wins.civ, 'победы мирных')}${w('win-maf', vm.wins.maf, 'победы мафии')}${vm.wins.third ? w('win-third', vm.wins.third, 'третья сторона') : ''}</div>
  ${notes.length ? `<div class="small muted" style="margin:8px 4px 0">${notes.join(' · ')}</div>` : ''}
  <div class="sp"></div><button class="btn gold block" data-a="monthGal">Картинки ${vm.of}</button>
  <h2>Лучшие ${vm.at}</h2>
  ${vm.best.length ? `<div class="card list">${vm.best.map(b => `<div class="li"><img class="awi" src="${awIcon(b.key)}" alt=""><span class="main"><b>${esc(b.name)}</b><br><span class="small muted">${esc(b.text)}</span><br><b style="color:${bestTone(b)}">${esc(b.nicks.join(', '))}</b></span><span class="pts">${esc(b.valText)}</span></div>`).join('')}</div>`
    : '<div class="card small muted">Пока никто не выделился.</div>'}
  <div class="small muted" style="margin:8px 4px 0">Процент побед и выживаемость — среди сыгравших от ${L.PERIOD_MIN} партий ${vm.at}.</div>
  <h2>Очки ${vm.of}</h2>
  <div class="card list">${vm.board.map(x => `<div class="li${nickHlById(x.skin)}"><span class="place">${x.place}</span>${avatar(x.pid)}<span class="main"><b>${esc(x.nick)}</b><br><span class="small muted">игр ${x.games}, побед ${x.wins}</span></span><span class="pts">${pts(x.pts)}</span></div>`).join('')}</div>`;
}
// Общий итог месяца или сезона: сколько сыграно, кто сколько побеждал, лучшие по очкам
function drawMonthVM(vm) {
  const W = 1080, top5 = vm.board.slice(0, 5);
  const sides = [['civ', 'Мирные'], ['maf', 'Мафия'], ['third', 'Третья сторона'], ['none', 'Без победителя']].filter(([k]) => k === 'civ' || k === 'maf' || vm.wins[k]);
  const H = 500 + (vm.emergency ? 50 : 0) + 30 + sides.length * 72 + (top5.length ? 110 + top5.length * 84 : 0) + 50;
  const [c, x] = cv(W, H);
  tx(x, 'Итоги ' + vm.of, 60, 110, fD(800, 60), C.text, 'left', XC() ? 780 : 960); slashes(x, W - 200, 50, 130);
  tx(x, `${vm.title} · ${vm.dates}`, 60, 162, fB(500, 30), C.muted, 'left', 960);
  divider(x, 60, 200, W - 120, C.line);
  const box = (X, v, l) => { rr(x, X, 240, 300, 170, 26, C.card); tx(x, v, X + 150, 342, fD(800, 76), C.gold, 'center'); tx(x, l, X + 150, 386, fB(500, 26), C.muted, 'center'); };
  box(60, vm.total, 'партий'); box(390, vm.evenings, 'вечеров'); box(720, vm.players, 'игроков');
  let y = 470;
  if (vm.emergency) { tx(x, `Аварийных партий: ${vm.emergency} — в победы и очки не входят`, 60, y, fB(500, 26), C.muted, 'left', 960); y += 50; }
  y += 30; tx(x, 'Победы', 60, y, fD(700, 30), C.text); y += 30;
  const tot = Math.max(1, vm.total);
  sides.forEach(([k, t]) => {
    const col = k === 'none' ? C.dim : teamColor(k);
    rr(x, 60, y, W - 120, 56, 16, C.card); const w = (W - 120) * (vm.wins[k] || 0) / tot; if (w > 0) rr(x, 60, y, Math.max(32, w), 56, 16, col);
    const label = `${t}: ${vm.wins[k] || 0}`; x.font = fB(700, 27); const inside = w > x.measureText(label).width + 40;
    tx(x, label, inside || w <= 0 ? 84 : 60 + Math.max(32, w) + 16, y + 38, fB(700, 27), inside ? C.ink : col); y += 72;
  });
  if (top5.length) {
    y += 50; tx(x, 'Больше всех очков', 60, y, fD(700, 30), C.text); y += 30;
    top5.forEach(p => {
      rr(x, 60, y, W - 120, 70, 18, C.card);
      tx(x, p.place, 110, y + 48, fD(800, 32), p.place <= 3 ? C.gold : C.dim, 'center');
      txFit(x, p.nick, 170, y + 46, 560, 30, 18, C.text);
      tx(x, `игр ${p.games}`, 800, y + 46, fB(500, 26), C.muted, 'center');
      tx(x, pts(p.pts), W - 90, y + 48, fD(800, 34), C.text, 'right'); y += 84;
    });
  }
  return c;
}
// Лист «Лучшие за месяц» (сезон): плитки по две в ряд. Значок стоит в своей колонке, название и заслуга — справа от него и на значок
// не заходят; имя — во всю ширину плитки и всегда целиком: шрифт уменьшается, а если и так не входит — переносится.
// Высота плитки считается по содержимому, ряд — по самой высокой из двух
function drawBestVM(vm) {
  const W = 1080, top = 240, gap = 24, cw = (W - 120 - gap) / 2, pad = 24, IS = 96, col = pad + IS + 20, tw = cw - col - pad, pw = cw - pad * 2;
  const [, m] = cv(10, 10);
  const nameFont = s => fD(800, s);
  const fit = (t, maxW, big, small) => { for (let s = big; s >= small; s--) { m.font = nameFont(s); if (m.measureText(t).width <= maxW) return s; } return 0; };
  const lay = vm.best.map(b => {
    let ns = fit(b.name, tw, 32, 22), nl = [b.name];
    if (!ns) { ns = 24; nl = wrapLines(m, b.name, nameFont(ns), tw); }
    const tl = wrapLines(m, b.text, fB(500, 23), tw);
    // имена: сначала в одну строку крупно; не влезли — в две строки, ник не рвётся, пока целиком помещается в строку
    // ник, который целиком не влезает в строку, начинается с новой строки и делится по словам — так он не рвётся о соседа
    const wrapWho = s => { m.font = nameFont(s); const out = []; let cur = '';
      const add = (t, sep) => { const next = cur ? cur + sep + t : t; if (cur && m.measureText(next).width > pw) { out.push(cur); cur = t; } else cur = next; };
      b.nicks.forEach(n => { if (m.measureText(n).width <= pw) add(n, ' · '); else { if (cur) out.push(cur); cur = ''; n.split(' ').forEach(w => add(w, ' ')); } });
      if (cur) out.push(cur); return out; };
    let ps = 46, pl = wrapWho(ps);
    while (pl.length > 1 && ps > 28) pl = wrapWho(--ps);
    if (pl.length > 1) { ps = 36; pl = wrapWho(ps); while (pl.length > 2 && ps > 16) pl = wrapWho(--ps); }
    const colH = nl.length * ns * 1.15 + 8 + tl.length * 29 + 58;
    const h = pad + Math.max(IS, colH) + 14 + pl.length * ps * 1.15 + pad;
    return { b, ns, nl, tl, ps, pl, h };
  });
  const rows = []; for (let i = 0; i < lay.length; i += 2) rows.push(Math.max(lay[i].h, (lay[i + 1] || lay[i]).h));
  const H = Math.max(900, top + rows.reduce((s, h) => s + h + gap, 0) + 50);
  const [c, x] = cv(W, H);
  tx(x, 'Лучшие ' + vm.at, 60, 110, fD(800, 60), C.text, 'left', XC() ? 780 : 960); slashes(x, W - 200, 50, 130);
  tx(x, `${vm.title} · ${vm.dates}`, 60, 162, fB(500, 30), C.muted, 'left', 960);
  divider(x, 60, 200, W - 120, C.line);
  if (!lay.length) { tx(x, 'Пока никто не выделился', W / 2, 500, fB(600, 34), C.muted, 'center'); return c; }
  let Y = top;
  lay.forEach((t, i) => {
    const X = 60 + (i % 2) * (cw + gap), h = rows[Math.floor(i / 2)], tone = bestTone(t.b);
    rr(x, X, Y, cw, h, 26, C.card);
    x.save(); x.globalAlpha = 0.55; x.strokeStyle = tone; x.lineWidth = 2; path(x, X + 1, Y + 1, cw - 2, h - 2, 26); x.stroke(); x.restore();
    icon(x, t.b.key, X + pad, Y + pad, IS);
    let yy = Y + pad + t.ns * 0.85;
    t.nl.forEach((l, j) => { if (j) yy += t.ns * 1.15; tx(x, l, X + col, yy, nameFont(t.ns), C.text); });
    yy += 8;
    t.tl.forEach(l => { yy += 29; tx(x, l, X + col, yy, fB(500, 23), C.muted); });
    tx(x, t.b.valText, X + col, yy + 52, fD(800, 40), C.text);
    let py = Y + h - pad - (t.pl.length - 1) * t.ps * 1.15;
    x.save(); x.shadowColor = tone; x.shadowBlur = 14;
    t.pl.forEach(l => { tx(x, l, X + cw - pad, py, nameFont(t.ps), tone, 'right'); py += t.ps * 1.15; });
    x.restore();
    if (i % 2 === 1 || i === lay.length - 1) Y += h + gap;
  });
  return c;
}
function openMonthGallery(kind, off) {
  const vm = periodVM(kind, off);
  const board = { heading: 'Очки ' + vm.of, label: vm.title, total: vm.total, board: vm.board };
  const items = [{ kind: 'month', title: 'Итоги ' + vm.of, file: `итоги-${vm.of}.png`, draw: () => drawMonthVM(vm) },
    { kind: 'best', title: 'Лучшие ' + vm.at, file: `лучшие-${vm.at.replace(' ', '-')}.png`, draw: () => drawBestVM(vm) },
    { kind: 'mboard', title: 'Очки ' + vm.of, file: `очки-${vm.of}.png`, draw: () => drawBoardVM(board, hostPhoto) }];
  U.gal = { ev: null, items, i: 0, cache: {}, ver: 1, grid: false, fixed: true }; renderGallery();
}
function openLifeGallery(list, pid, photoOf, viewer) {
  const sorted = list.slice().sort((a, b) => b.pts - a.pts);
  const items = sorted.map(x => ({ kind: 'card', id: x.pid, title: x.nick, draw: () => cardCanvasVM(lifeCardVM(x), photoOf(x.pid)) }));
  U.gal = { ev: null, items, i: Math.max(0, items.findIndex(it => it.id === pid)), cache: {}, ver: 1, grid: false, viewer: !!viewer, fixed: true }; renderGallery();
}
Object.assign(ACT, {
  statView(d) { U.stat.view = d.v; U.stat.prof = null; render(); },
  monthGo(d) { U.stat.month = Math.min(0, (U.stat.month || 0) + +d.v); render(); },
  monthGal() { openMonthGallery(U.stat.pk || 'month', U.stat.month || 0); },
  periodKind(d) { U.stat.pk = d.v; U.stat.month = 0; render(); },
  monthOpen() { U.tab = 'set'; U.setView = 'month'; render(); scrollTop(); },
  monthClose() { U.setView = null; render(); scrollTop(); },
  lifePeriod(d) { U.stat.period = d.v; (VIEW ? renderViewer : render)(); },
  lifeSort(d) { U.stat.sort = d.v; (VIEW ? renderViewer : render)(); },
  lifeProf(d) { U.stat.prof = d.p; render(); scrollTop(); },
  lifeBack() { U.stat.prof = null; render(); },
  awardInfo(d) { openSheet({ type: 'award', v: d.v, p: d.p || null }); },
  // из истории награды — к вечеру или к партии, где она получена
  awGo(d) {
    U.sheet = null;
    if (VIEW) { V.evSel = d.e; V.tab = 'eve'; V.prof = null; const e = V.ev[d.e]; const gm = e && d.n ? e.games.find(g => g.num === +d.n) : null; V.gameOpen = gm ? gm.id : null; renderViewer(); scrollTop(); return; }
    const ev = D.evenings[d.e]; if (!ev) return render();
    const gid = d.n ? ev.games[+d.n - 1] : null;
    if (gid && D.games[gid]) return ACT.openGame({ v: gid });
    ACT.tab({ v: 'eve' }); U.evView = d.e === D.curEvening ? null : d.e; render();
  },
  awHolder(d) {
    U.sheet = null;
    if (VIEW) { V.tab = 'rate'; V.rateView = 'rating'; V.prof = d.p; V.gameOpen = null; renderViewer(); scrollTop(); return; }
    Object.assign(U.stat, { view: 'rating', period: 'all', prof: d.p }); ACT.tab({ v: 'ppl' });
  },
  lifeCards(d) { openLifeGallery(lifeList(U.stat.period), d.p, hostPhoto, false); },
});

// раскрытый блок «Тонкая настройка темы» остаётся раскрытым после перерисовки
document.addEventListener('toggle', e => { if (e.target.classList && e.target.classList.contains('fine')) U.fineOpen = e.target.open; }, true);
