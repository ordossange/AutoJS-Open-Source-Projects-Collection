/* ---------- Игра без ведущего ----------
   Партию ведёт приложение, а телефон за столом держит один из игроков («админ стола»). Пока партия идёт, она «слепая»
   (isBlind): роли и ночные ходы нигде не показываются, прошлые фазы не открываются, ночь не отменяется.
   Два способа игры:
   - pass — один телефон по кругу: каждый по очереди вводит роль с карты и делает ночной ход;
   - net  — каждый со своего телефона по ссылке ?r=…: телефон админа считает партию и выдаёт каждому его экран.
   Экран игрока — «карточка» (autoCard): что он знает и что ему сейчас делать. По кругу карточка показывается прямо
   из партии, по ссылке — из облачного документа rooms/{id}/out/{секрет}, который публикует телефон админа.
   Всё, что игрок вводит, проходит через одну функцию autoInput — и с телефона по кругу, и из облака. */

// По кругу результат проверки виден сразу, а блокировка Фокусника его бы меняла — поэтому без Фокусников
const AUTO_NO_PASS = ['magician_c', 'magician_m'];
const AUTO_TURN_MIN = 5;   // секунд на ход по кругу: ход мирного не короче хода роли
const AUTO_VIA = { pass: 'Один телефон по кругу', net: 'Каждый со своего телефона' };
const AUTO_DEAL = { cards: 'Карты: каждый вводит свою роль', random: 'Раздаёт приложение' };
const autoOrder = g => g.players.slice().sort((a, b) => a.seat - b.seat).map(p => p.pid);
const autoLast = g => g.phases[g.phases.length - 1];
const autoLink = rid => `${location.origin}${location.pathname.replace(/index\.html$/, '')}?r=${rid}`;
const autoDefaultComp = n => (n >= 9 ? { mafia: 2, don: 1, sheriff: 1, doctor: 1 } : n >= 7 ? { mafia: 1, don: 1, sheriff: 1, doctor: 1 } : { mafia: 1, sheriff: 1 });
function autoStepTitle(sid, role) {
  return ({ don: 'Кого проверить: Шериф ли он?', magician: role === 'bartender' ? 'Кого напоить?' : 'Кого заблокировать?', chemist: 'Отравить или дать противоядие?', lawyer: 'С кого снять фолы?',
    killer: role === 'alchemist' ? 'Отравить или дать противоядие?' : 'Кого убить?', medic: role === 'bodyguard' ? 'Кого закрыть собой?' : 'Кого лечить?',
    checker: role === 'journalist' ? 'Каких двух игроков сравнить?' : 'Кого проверить?', hound: 'Кого проверить: третья ли сторона?' })[sid] || 'Ваш ход';
}
// Роли, из которых выбирают при вводе с карты, и состав словами (его знают все)
const autoRoleChoices = g => ['civ', ...L.ROLE_ORDER.filter(r => r !== 'civ' && (g.auto.comp || {})[r] > 0)];
function autoCompText(g) {
  const roles = L.compRoles(g.auto.comp, g.players.length) || [], cnt = {};
  roles.forEach(r => { cnt[r] = (cnt[r] || 0) + 1; });
  return L.ROLE_ORDER.filter(r => cnt[r]).map(r => roleName(r, modeOf(g)) + (cnt[r] > 1 ? ' ×' + cnt[r] : '')).join(', ');
}

/* ---------- создание и подготовка ---------- */
function autoWarnings(g) {
  const A = g.auto, n = g.players.length, w = [];
  const roles = L.compRoles(A.comp, n);
  const seats = g.players.map(p => p.seat);
  if (n < 4) w.push({ t: 'Нужно хотя бы 4 игрока.', hard: true });
  if (new Set(seats).size !== seats.length || seats.some(s => !(s > 0))) w.push({ t: 'У каждого игрока должен быть свой номер места.', hard: true });
  if (!roles) w.push({ t: 'Особых ролей больше, чем игроков.', hard: true });
  else {
    if (!roles.some(r => L.teamOf(r) === 'maf')) w.push({ t: 'В составе нет мафии.', hard: true });
    if (roles.filter(r => L.teamOf(r) === 'third').length > 1) w.push({ t: 'Третья сторона может быть только одна.', hard: true });
    for (const grp of L.exclusiveGroups(gs(g))) { const inG = grp.filter(r => roles.includes(r)); if (inG.length > 1) w.push({ t: `${inG.map(r => roleName(r)).join(', ')}: обычно в партии только одна из этих ролей.` }); }
  }
  if (A.via === 'pass' && AUTO_NO_PASS.some(r => (A.comp || {})[r])) w.push({ t: 'Фокусник не играет, когда телефон идёт по кругу.', hard: true });
  if (A.via === 'net' && !(typeof Cloud !== 'undefined' && Cloud.user)) w.push({ t: 'Чтобы играть по ссылкам, войдите в облако клуба в настройках.', hard: true });
  if (A.via === 'net' && !g.players.some(p => p.pid === A.me)) w.push({ t: 'Выберите своё место за столом.', hard: true });
  return w;
}
function autoSetupView(g, sub) {
  const A = g.auto, st = gs(g), n = g.players.length, w = autoWarnings(g);
  const list = g.players.slice().sort((a, b) => a.seat - b.seat);
  const pool = L.ROLE_ORDER.filter(r => r !== 'civ' && (st.roles.includes(r) || (A.comp || {})[r]) && !(A.via === 'pass' && AUTO_NO_PASS.includes(r)));
  const special = Object.values(A.comp || {}).reduce((s, k) => s + k, 0);
  const seg = (a, cur, opts) => `<div class="seg">${Object.entries(opts).map(([k, t]) => `<button class="${cur === k ? 'on' : ''}" data-a="${a}" data-v="${k}">${t}</button>`).join('')}</div>`;
  const body = `<div class="summary"><b>${n}</b> за столом. Партию ведёт приложение: роли и ночные ходы не видит никто, пока партия не кончится.</div>
  <h2>Как играем</h2>${seg('autoVia', A.via, AUTO_VIA)}
  <div class="small muted" style="margin:6px 4px 10px">${A.via === 'pass' ? 'Ночью телефон передают по кругу: каждый втайне делает свой ход. Мирные тоже выбирают игрока, чтобы ход выглядел одинаково.' : 'Каждый открывает ссылку и выбирает своё место. Ночные ходы и чат мафии — на своих телефонах, день и голосование ведёт этот телефон.'}</div>
  <h2>Роли</h2>${seg('autoDeal', A.deal, AUTO_DEAL)}
  <div class="small muted" style="margin:6px 4px 10px">${A.deal === 'cards' ? 'Раздайте карты, каждый втайне вводит свою роль. Приложение сверит роли с составом.' : A.via === 'net' ? 'Роли раздаются случайно, когда все подключатся.' : 'Роли раздаются случайно при старте, каждый втайне смотрит свою.'}</div>
  <div class="card list">${pool.map(r => `<div class="li"><span class="main ${teamCls(r)}">${roleH(r)}</span><div class="stepper"><button data-a="autoComp" data-v="${r}" data-d="-1">−</button><b>${(A.comp || {})[r] || 0}</b><button data-a="autoComp" data-v="${r}" data-d="1">+</button></div></div>`).join('')}</div>
  <div class="small muted" style="margin:6px 4px 10px">Мирных жителей: ${Math.max(0, n - special)}.</div>
  ${A.via === 'net' ? `<h2>Голосование</h2><div class="card list"><button class="li" data-a="autoVotes"><span class="main">Голосуют со своих телефонов<br><span class="small muted">Голоса видны всем. Если выключено, голоса вносит этот телефон</span></span><span class="sw${A.phoneVotes ? ' on' : ''}"></span></button></div>
  <h2>Ваше место</h2><div class="row wrap">${list.map(p => `<button class="chip${A.me === p.pid ? ' on' : ''}" data-a="autoMe" data-p="${p.pid}">${esc(plT(g, p.pid))}</button>`).join('')}</div>` : ''}
  <h2>Игроки</h2>
  <div class="plist" id="seatList">${list.map(p => `<div class="prow srow${nickHl(p.pid)}" data-p="${p.pid}">
      <span class="grip" aria-label="Перетащить">⋮⋮</span>
      <input class="seatin" type="number" inputmode="numeric" value="${p.seat}" data-c="seat" data-p="${p.pid}" aria-label="Номер места">
      <div class="pinfo grow"><button class="pnick" data-a="playerSheet" data-p="${p.pid}"><span class="k">${esc(nick(g, p.pid))}</span></button></div>
      <button class="ibtn" data-a="removeFromGame" data-p="${p.pid}" aria-label="Убрать из партии">${I.x}</button></div>`).join('') || '<div class="muted small" style="padding:14px 4px">Пока никого нет.</div>'}</div>
  <div class="sp"></div>
  <div class="btns"><button class="btn" data-a="addSheet">Добавить</button><button class="btn" data-a="shuffleSeats" ${n > 1 ? '' : 'disabled'}>Перемешать места</button></div>
  <div class="sp"></div>${w.map(x => `<div class="warn">${esc(x.t)}</div>`).join('')}`;
  return { title: 'Без ведущего', sub, body, bar: bar({ label: 'Начать партию', a: 'autoStart', cls: 'gold', disabled: w.some(x => x.hard) }) };
}

/* ---------- экран стола ---------- */
// Что показывает стол в партии без ведущего. Утро и день — обычные экраны: тайного там нет
function autoView(g, comp, sub) {
  if (g.status === 'setup') return autoSetupView(g, sub);
  const idx = viewIdx(g), ph = g.phases[idx];
  if (idx !== g.phases.length - 1) return { title: 'Без ведущего', sub, body: '<div class="banner"><span class="grow">Прошлые фазы откроются после конца партии: в них видны роли и ночные ходы.</span><button class="btn sm" data-a="backLive">К игре</button></div>' };
  if (ph.type !== 'night' || (ph.n > 0 && ph.stage === 'report')) return null;
  const v = ph.n === 0 ? autoNight0(g, ph, comp) : autoNight(g, ph, comp);
  return { title: ph.n === 0 ? 'Нулевая ночь' : 'Ночь ' + ph.n, sub, body: v.body, bar: v.bar, phaseCls: 'night' };
}
// Под экраном стола в игре по ссылкам: своё место админа и связь с игроками
function autoTail(g) {
  if (!isBlind(g) || g.status === 'setup' || g.auto.via !== 'net') return '';
  const A = g.auto, joined = autoOrder(g).filter(p => p === A.me || (A.claims || {})[p]).length;
  const ph = autoLast(g), mine = ph.type === 'night' && ph.stage !== 'report' ? '' : autoCardHTML(autoCard(g, A.me), 'admin');   // ночью своё место показывает сам экран ночи
  return `${mine ? `<h2>Моё место: ${esc(plT(g, A.me))}</h2>${mine}` : ''}
    <div class="row small muted" style="margin:10px 4px"><span class="grow">На связи ${joined} из ${g.players.length}</span><button class="btn sm ghost" data-a="autoLinkSheet">Ссылка для игроков</button></div>`;
}
function autoNight0(g, ph, comp) {
  const A = g.auto, a = ph.auto || {};
  const err = A.err ? `<div class="warn">${esc(A.err)}</div>` : '';
  if (A.via === 'pass') {
    if (a.stage === 'roles') return autoTurns(g, ph, autoOrder(g), err);
    return autoWake(g, ph, 'Мафия знакомится', 'Мафия засыпает. Город просыпается.', { label: 'День 1', a: 'autoDay', cls: 'gold', k: 'next' });
  }
  if (a.stage === 'join') {
    const all = autoOrder(g), joined = p => p === A.me || !!(A.claims || {})[p], entered = p => !!(a.entry || {})[p];
    const rows = all.map(p => `<div class="li"><span class="main">${plH(g, p)}${p === A.me ? ' <span class="small muted">этот телефон</span>' : ''}</span><span class="small ${joined(p) ? 'st-ok' : 'muted'}">${joined(p) ? (A.deal === 'cards' ? (entered(p) ? 'роль введена' : 'на связи') : 'на связи') : 'ждём'}</span>${joined(p) && p !== A.me ? `<button class="ibtn sm" data-a="autoFree" data-p="${p}" aria-label="Освободить место">${I.x}</button>` : ''}</div>`).join('');
    const ready = all.every(joined);
    return { body: `${err}<div class="step"><div class="st">Подключение</div><div class="hint">Каждый открывает ссылку и выбирает своё место.${A.deal === 'cards' ? ' Затем втайне вводит роль со своей карты.' : ' Когда подключатся все, раздайте роли.'}</div>
      <div class="sp"></div><button class="btn block" data-a="autoLinkSheet">Ссылка и QR-код</button></div>
      <div class="card list">${rows}</div>
      <h2>Моё место: ${esc(plT(g, A.me))}</h2>${autoCardHTML(autoCard(g, A.me, comp), 'admin')}`,
      bar: A.deal === 'random' ? bar({ label: 'Раздать роли', a: 'autoDealNow', cls: 'gold', disabled: !ready, k: 'next' }) : '' };
  }
  return { body: `${autoClock(a.endsAt, 'Мафия знакомится и переписывается в чате')}<div class="step"><div class="st">Знакомство</div><div class="hint">Мафия видит своих на телефонах. Когда будете готовы, начинайте день.</div></div>
    <h2>Моё место: ${esc(plT(g, A.me))}</h2>${autoCardHTML(autoCard(g, A.me, comp), 'admin')}`, bar: bar({ label: 'День 1', a: 'autoDay', cls: 'gold', k: 'next' }) };
}
function autoNight(g, ph, comp) {
  const A = g.auto, a = ph.auto || {}, idx = g.phases.length - 1, alive = bySeat(g, comp.phases[idx].aliveStart);
  if (A.via === 'pass') {
    if (a.stage === 'wake') return autoWake(g, ph, 'Просыпается мафия и выбирает жертву', 'Мафия засыпает. Передавайте телефон по кругу.', { label: 'Ход по кругу', a: 'autoPass', cls: 'gold', k: 'next' });
    if (a.stage === 'pass') return autoTurns(g, ph, alive, '');
    return { body: '<div class="step center"><div class="st">Все сделали ход</div><div class="hint">Положите телефон на стол и откройте глаза по команде.</div></div>', bar: bar({ label: 'Утро', a: 'autoMorning', cls: 'gold', k: 'next' }) };
  }
  const done = alive.filter(p => ((a.intents || {})[p] || {}).done).length;
  const mine = alive.includes(A.me) ? autoCardHTML(autoCard(g, A.me, comp), 'admin') : '<div class="hint">Вы выбыли: ждите утра.</div>';
  return { body: `${autoClock(a.endsAt, 'Ночь')}<div class="step"><div class="st">Город спит</div><div class="hint">Ходят все со своих телефонов. Сделали ход: ${done} из ${alive.length}. Утро наступит, когда сходят все${a.endsAt ? ' или выйдет время' : ''}.</div></div>
    <h2>Мой ход</h2>${mine}`, bar: bar({ label: 'Утро', a: 'autoMorningAsk', cls: done === alive.length ? 'gold' : 'ghost', k: 'next' }) };
}
// Ход по кругу: «передайте телефон» → «это я» → свой экран → «готово»
function autoTurns(g, ph, order, head) {
  const a = ph.auto, i = a.turn || 0, pid = order[i];
  if (pid == null) return { body: head, bar: '' };
  const prog = `<div class="small muted center" style="margin:10px">Ход ${i + 1} из ${order.length}</div>`;
  if (U.autoOpen !== pid) return { body: `${head}<div class="step center"><div class="kind">Передайте телефон</div><div class="st">${esc(plT(g, pid))}</div><div class="hint">Остальные не смотрят в экран.</div></div>${prog}`,
    bar: bar({ label: `Это я, ${nick(g, pid)}`, a: 'autoOpen', v: pid, cls: 'gold', k: 'next' }) };
  const left = Math.ceil(AUTO_TURN_MIN - (Date.now() - (U.autoOpenAt || 0)) / 1000);
  if (left > 0) setTimeout(() => { if (U.autoOpen === pid) render(); }, left * 1000 + 50);
  return { body: autoCardHTML(autoCard(g, pid), 'pass') + prog, bar: bar({ label: left > 0 ? `Готово (${left})` : 'Готово', a: 'autoTurnDone', cls: 'gold', disabled: left > 0, k: 'next' }) };
}
// Ночь с закрытыми глазами: телефон говорит команды вслух, таймер — время мафии
function autoWake(g, ph, text, sayEnd, next) {
  const total = timerOf(gs(g), 'nightMafia');
  return { body: speakerBar(g, { key: g.id + ':' + ph.id + ':wake', total, kind: 'Все закрывают глаза', who: text, say: sayEnd }) +
    `<div class="step"><div class="hint">Телефон произносит команды вслух. Когда время мафии выйдет, он скажет «Мафия засыпает».</div><div class="sp"></div><button class="btn block ghost" data-a="autoSayAgain">Произнести снова</button></div>`, bar: bar(next) };
}
// Обратный отсчёт по времени телефона админа (у игроков — по нему же)
const autoClock = (endsAt, label) => (endsAt ? `<div class="banner"><span class="grow">${esc(label)}</span><b data-aend="${endsAt}">${fmtT((endsAt - Date.now()) / 1000)}</b></div>` : '');

/* ---------- карточка игрока ---------- */
// Что игрок знает и что ему делать сейчас. Строится только из того, что этому игроку положено видеть
function autoCard(g, pid, comp) {
  comp = comp || L.compute(g, gs(g));
  const A = g.auto, st = gs(g), mode = modeOf(g), idx = g.phases.length - 1, ph = g.phases[idx], res = comp.phases[idx], me = gp(g, pid);
  const c = { pid, label: plT(g, pid), phase: autoPhaseLabel(g, ph), alive: comp.S.alive.has(pid), status: g.status };
  if (!me) return c;
  const n0 = ph.type === 'night' && ph.n === 0;
  if (n0 && A.deal === 'cards' && !A.ready) { c.pickRole = autoRoleChoices(g).map(r => [r, roleName(r, mode)]); c.entered = ((ph.auto || {}).entry || {})[pid] || null; }
  if (A.ready) {
    c.role = roleName(me.role, mode); c.team = L.teamOf(me.role);
    if (c.team === 'maf') {
      c.mates = g.players.filter(p => p.pid !== pid && L.teamOf(p.role) === 'maf').map(p => plT(g, p.pid) + ' — ' + roleName(p.role, mode) + (comp.S.alive.has(p.pid) ? '' : ' (выбыл)'));
      c.chatOn = ph.type === 'night' && ph.stage !== 'report' && c.alive;
      c.chat = (A.chat || []).slice(-60).map(m => ({ who: plT(g, m.pid), mine: m.pid === pid, text: m.text }));
    }
  }
  if (ph.type === 'night' && ph.n > 0 && ph.stage !== 'report' && c.alive && A.ready) {
    const alive = new Set(res.aliveStart), t = L.autoTasks(g, pid, alive, ph.n, st), it = ((ph.auto || {}).intents || {})[pid] || {};
    c.night = { ph: ph.id, targets: bySeat(g, [...alive]).map(p => [p, plT(g, p)]), done: !!it.done, sus: it.sus || null,
      steps: t.steps.map(s => { const x = (it.steps || {})[s] || {}; return { s, kind: L.autoKind(s, me.role), title: autoStepTitle(s, me.role), t: x.t || null, t2: x.t2 || null, mode: x.mode === 'antidote' ? 'antidote' : 'poison', res: A.via === 'pass' ? autoCheckText(g, s, me.role, x, st, false) : '' }; }) };
    if (t.maf) {
      const team = g.players.filter(p => alive.has(p.pid) && L.teamOf(p.role) === 'maf');
      c.night.maf = { pick: it.maf || null, don: team.some(p => p.role === 'don'),
        mates: team.filter(p => p.pid !== pid).map(p => { const x = ((ph.auto || {}).intents || {})[p.pid] || {}; return plT(g, p.pid) + (p.role === 'don' ? ' (Дон)' : '') + ': ' + (x.maf ? plT(g, x.maf) : 'ещё не выбрал'); }) };
    }
  }
  c.results = autoResults(g, pid, comp);
  return c;
}
function autoPhaseLabel(g, ph) {
  if (g.status === 'finished') return 'Партия окончена';
  if (ph.type === 'day') return 'День ' + ph.n;
  if (ph.n === 0) return 'Нулевая ночь';
  return ph.stage === 'report' ? 'Утро после ночи ' + ph.n : 'Ночь ' + ph.n;
}
// Результат проверки словами — для того, кто проверял
function autoCheckText(g, s, role, a, st, hidden) {
  if (!a || !a.t) return '';
  const tr = (gp(g, a.t) || {}).role, who = plT(g, a.t);
  if (hidden && ['don', 'checker', 'hound'].includes(s)) return `Проверка ${who}: вас заблокировали, результата нет`;
  if (s === 'checker' && role === 'sheriff') return `${who} — ${LOOK[L.sheriffLook(tr, st)]}`;
  if (s === 'checker' && role === 'journalist') { if (!a.t2) return ''; const ta = L.teamOf(tr), tb = L.teamOf((gp(g, a.t2) || {}).role); return `${who} и ${plT(g, a.t2)}: ${ta !== 'third' && ta === tb ? 'одна команда' : 'разные команды'}`; }
  if (s === 'don') return `${who} — ${DON_RES[tr === 'sheriff' ? 'sheriff' : tr === 'avenger' ? 'avenger' : null]}`;
  if (s === 'hound') return `${who} — ${L.teamOf(tr) === 'third' ? 'третья сторона' : 'не третья сторона'}`;
  if (s === 'killer' && role === 'stalker') return `Если убийство состоится, вы узнаете роль: ${roleName(tr, modeOf(g))}`;
  return '';
}
// Итоги прошлых ночей для этого игрока: проверки и то, что узнал Сталкер
function autoResults(g, pid, comp) {
  const out = [], st = gs(g), role = (gp(g, pid) || {}).role;
  comp.phases.forEach((r, i) => {
    const ph = g.phases[i]; if (ph.type !== 'night' || !ph.n || ph.stage !== 'report' || !r.night) return;
    for (const [k, c] of Object.entries(r.night.checks || {})) if (c.by === pid) out.push(`Ночь ${ph.n}: ` + autoCheckText(g, { sheriff: 'checker', journalist: 'checker', don: 'don', hound: 'hound' }[k], role, c, st, c.hidden));
    const sl = r.night.stalkerLearn; if (sl && sl.by === pid) out.push(`Ночь ${ph.n}: ${plT(g, sl.t)} — ${roleName(sl.role, modeOf(g))}`);
  });
  return out;
}
// Карточка на экране. where: pass — свой ход на общем телефоне, admin — место админа на его телефоне, room — телефон игрока
function autoCardHTML(c, where, local) {
  const night = local && local.night ? Object.assign({}, c.night, local.night) : c.night;
  const chip = (k, v, on, label, extra) => `<button class="chip${on ? ' on' : ''}" data-a="aIn" data-k="${k}" data-v="${esc(v)}"${extra || ''}>${esc(label)}</button>`;
  const parts = [];
  if (c.pickRole) parts.push(`<div class="card"><div class="kind">Ваша роль с карты</div><div class="rolegrid">${c.pickRole.map(([r, t]) => `<button class="${L.teamOf(r)}${(local && local.role || c.entered) === r ? ' on' : ''}" data-a="aIn" data-k="role" data-v="${r}">${esc(t)}</button>`).join('')}</div></div>`);
  else if (c.role) {
    const secret = c.role + (c.mates && c.mates.length ? '. Ваши: ' + c.mates.join(', ') : '');
    parts.push(where === 'pass' ? `<div class="step"><div class="kind">Ваша роль</div><div class="st team-${c.team}">${esc(c.role)}</div>${c.mates && c.mates.length ? `<div class="hint">Ваши: ${c.mates.map(esc).join(', ')}</div>` : ''}</div>`
      : `<button class="btn block hold" data-secret="${esc(secret)}">Удерживайте, чтобы увидеть роль</button>`);
  } else if (c.status !== 'finished') parts.push('<div class="hint">Роли ещё не розданы.</div>');
  if (night) {
    const T = night.targets || [];
    const row = (k, cur, extra) => `<div class="row wrap">${T.map(([p, t]) => chip(k, p, cur === p, t, extra)).join('')}</div>`;
    if (night.maf) parts.push(`<div class="card"><div class="kind">Мафия: кого убить?</div>${row('maf', night.maf.pick)}<div class="row wrap" style="margin-top:6px">${chip('maf', '', !night.maf.pick, 'Воздержаться')}</div>
      ${night.maf.mates.length ? `<div class="small muted" style="margin-top:8px">${night.maf.mates.map(esc).join('<br>')}</div>` : ''}
      <div class="small muted" style="margin-top:6px">${night.maf.don ? 'Последнее слово за Доном.' : 'Выстрел будет, если выбор общий. Воздержавшийся не мешает.'}</div></div>`);
    for (const x of night.steps || []) {
      parts.push(`<div class="card"><div class="kind">${esc(x.title)}</div>
        ${x.kind === 'mode' ? `<div class="seg" style="margin-bottom:8px"><button class="${x.mode !== 'antidote' ? 'on' : ''}" data-a="aIn" data-k="mode" data-s="${x.s}" data-v="poison">Отравить</button><button class="${x.mode === 'antidote' ? 'on' : ''}" data-a="aIn" data-k="mode" data-s="${x.s}" data-v="antidote">Противоядие</button></div>` : ''}
        ${row('step', x.t, ` data-s="${x.s}" data-f="t"`)}${x.kind === 'two' ? `<div class="small muted" style="margin:8px 0 4px">Второй игрок</div>${row('step', x.t2, ` data-s="${x.s}" data-f="t2"`)}` : ''}
        ${x.res ? `<div class="banner" style="margin:10px 0 0">${esc(x.res)}</div>` : ''}</div>`);
    }
    if (!night.maf && !(night.steps || []).length) parts.push(`<div class="card"><div class="kind">Кого вы подозреваете?</div>${row('sus', night.sus)}<div class="small muted" style="margin-top:6px">Ваш выбор ни на что не влияет: так ваш ход выглядит как у всех.</div></div>`);
    if (where !== 'pass') parts.push(`<button class="btn block ${night.done ? 'on' : 'gold'}" data-a="aIn" data-k="done">${night.done ? 'Ход сделан · изменить' : 'Готово'}</button>`);
  }
  // чат только ночью: днём телефон в руках на виду, а заголовок «Чат мафии» выдал бы роль
  if (c.chatOn && where !== 'pass') parts.push(`<div class="card"><div class="kind">Чат мафии</div><div class="achat">${(c.chat || []).map(m => `<div class="${m.mine ? 'me' : ''}"><b>${esc(m.who)}</b> ${esc(m.text)}</div>`).join('') || '<div class="muted small">Пока пусто</div>'}</div>
    ${c.chatOn ? `<div class="row" style="margin-top:8px"><input class="inp grow" id="aChatIn" data-i="aChat" placeholder="Сообщение своим" maxlength="300" autocomplete="off" enterkeyhint="send"><button class="btn sm gold" data-a="aChatSend">Отправить</button></div>` : ''}</div>`);
  if (c.results && c.results.length) parts.push(`<div class="card"><div class="kind">Ваши проверки</div>${c.results.map(t => `<div class="small">${esc(t)}</div>`).join('')}</div>`);
  return parts.join('');
}

/* ---------- ввод игрока ---------- */
// Всё, что игрок сообщает: роль с карты, ночной ход, голос, сообщение в чат. Проверяется по правилам и состоянию партии
function autoInput(g, pid, inp) {
  if (!g || !g.auto || g.status !== 'running' || !gp(g, pid)) return;
  const comp = L.compute(g, gs(g)), idx = g.phases.length - 1, ph = g.phases[idx], A = g.auto, st = gs(g);
  const ops = [];
  if (inp.role && ph.type === 'night' && ph.n === 0 && A.deal === 'cards' && !A.ready && autoRoleChoices(g).includes(inp.role) && ((ph.auto || {}).entry || {})[pid] !== inp.role)
    ops.push(x => { const a = autoLast(x).auto; (a.entry = a.entry || {})[pid] = inp.role; if (A.via === 'net' && autoOrder(x).every(p => a.entry[p])) autoRolesDone(x); });
  if (inp.intent && inp.intent.ph === ph.id && ph.type === 'night' && ph.n > 0 && ph.stage !== 'report' && A.ready) {
    const alive = new Set(comp.phases[idx].aliveStart);
    if (alive.has(pid)) {
      const t = L.autoTasks(g, pid, alive, ph.n, st), ok = p => alive.has(p) ? p : null, src = inp.intent;
      const clean = { done: !!src.done };
      if (t.maf && src.maf) clean.maf = ok(src.maf);
      if (src.sus) clean.sus = ok(src.sus);
      const steps = {};
      for (const s of t.steps) { const x = (src.steps || {})[s]; if (x && ok(x.t)) steps[s] = Object.assign({ t: x.t }, ok(x.t2) ? { t2: x.t2 } : null, x.mode === 'antidote' ? { mode: 'antidote' } : null); }
      if (Object.keys(steps).length) clean.steps = steps;
      for (const k of Object.keys(clean)) if (clean[k] == null) delete clean[k];
      if (JSON.stringify(clean) !== JSON.stringify(((ph.auto || {}).intents || {})[pid] || {})) ops.push(x => { const a = autoLast(x).auto; (a.intents = a.intents || {})[pid] = clean; });
    }
  }
  if (inp.vote) {
    const vs = autoVoteState(g, comp);
    if (vs && vs.key === inp.vote.key && vs.eligible.includes(pid)) ops.push(x => autoApplyVote(x, pid, vs, inp.vote));
  }
  if (inp.chat && A.ready && ph.type === 'night' && ph.stage !== 'report' && comp.S.alive.has(pid) && L.teamOf(gp(g, pid).role) === 'maf') {
    const seen = new Set((A.chat || []).map(m => m.id));
    const fresh = inp.chat.filter(m => m && m.id && !seen.has(m.id) && typeof m.text === 'string' && m.text.trim()).map(m => ({ id: String(m.id).slice(0, 40), pid, text: m.text.trim().slice(0, 300), at: Date.now(), n: ph.n }));
    if (fresh.length) ops.push(x => { x.auto.chat = (x.auto.chat || []).concat(fresh).slice(-300); });
  }
  if (ops.length) mutG(x => ops.forEach(f => f(x)), g);
}
// Все роли с карт введены: сверить с составом. Не сошлись — ввод заново (кто что ввёл, не раскрывается)
function autoRolesDone(x) {
  const a = autoLast(x).auto, order = autoOrder(x), roles = order.map(p => a.entry[p]);
  if (L.compMatches(roles, x.auto.comp)) {
    x.players.forEach(p => { p.role = a.entry[p.pid]; }); x.auto.ready = true; x.auto.err = '';
    a.stage = 'meet'; a.entry = {}; a.endsAt = autoEnds(x, 'nightMafia');
  } else { a.entry = {}; a.turn = 0; x.auto.err = 'Роли не сошлись с составом. Проверьте карты и введите роли заново.'; }
}
const autoEnds = (g, k) => { const s = timerOf(gs(g), k); return g.auto.via === 'net' && s ? Date.now() + s * 1000 : 0; };
function autoNightInit(g) {
  const st = gs(g), s = st.timers.on === false ? 0 : Math.max(st.timers.nightMafia, st.timers.nightAction);
  return { stage: g.auto.via === 'pass' ? 'wake' : 'act', turn: 0, intents: {}, endsAt: g.auto.via === 'net' && s ? Date.now() + s * 1000 : 0 };
}
// Ввод с этого телефона: свой ход по кругу или место админа
function autoLocalInput(d) {
  const g = game(); if (!g || !g.auto) return;
  const pid = g.auto.via === 'pass' ? U.autoOpen : g.auto.me; if (!pid) return;
  const c = autoCard(g, pid), inp = autoInputFrom(c, d);
  if (inp) autoInput(g, pid, inp);
}
// Нажатие на карточке → что отправить: роль, ход целиком или голос
function autoInputFrom(c, d, local) {
  if (d.k === 'role') return { role: d.v };
  const n = c.night; if (!n) return null;
  const cur = local && local.intent && local.intent.ph === n.ph ? local.intent : { ph: n.ph, done: n.done, maf: n.maf ? n.maf.pick : null, sus: n.sus, steps: Object.fromEntries((n.steps || []).filter(x => x.t).map(x => [x.s, { t: x.t, t2: x.t2, mode: x.mode }])) };
  const it = JSON.parse(JSON.stringify(cur));
  if (d.k === 'maf') it.maf = d.v || null;
  if (d.k === 'sus') it.sus = d.v;
  if (d.k === 'done') it.done = !it.done;
  if (d.k === 'step') { const x = it.steps[d.s] = it.steps[d.s] || {}; x[d.f] = x[d.f] === d.v ? null : d.v; if (!x.t) delete it.steps[d.s]; }
  if (d.k === 'mode') { const x = it.steps[d.s] = it.steps[d.s] || {}; x.mode = d.v; }
  if (d.k !== 'done') it.done = false;
  return { intent: it };
}

/* ---------- голосование с телефонов ---------- */
// Открытый круг голосования дня, если голосуют с телефонов: кандидаты, кто может голосовать, кто за кого
function autoVoteState(g, comp) {
  const A = g.auto; if (!A || !A.phoneVotes || A.via !== 'net' || g.status !== 'running') return null;
  const idx = g.phases.length - 1, ph = g.phases[idx]; if (ph.type !== 'day') return null;
  const res = comp.phases[idx], V = ph.vote || {}, vc = res.vote; if (V.done || !vc) return null;
  const items = dayItems(g, idx, comp), pos = clamp(ph.pos || 0, 0, items.length - 1); if (items[pos].k !== 'vote') return null;
  const base = { eligible: res.eligible, multi: !!res.voteStyle.multi, rest: res.voteStyle.rest, at: ph.id };
  if (vc.stage === 'r1' && res.cands.length) return Object.assign(base, { key: ph.id + ':r1', round: 'r1', k: 'r1', w: 'v1', cands: res.cands, counts: V.r1 || {}, picks: V.v1 || {} });
  if (vc.stage === 'popil' && (V.ji || 0) >= vc.leaders1.length) return Object.assign(base, { key: ph.id + ':r2', round: 'r2', k: 'r2', w: 'v2', cands: vc.leaders1, counts: V.r2 || {}, picks: V.v2 || {} });
  if (vc.stage === 'lift') return Object.assign(base, { key: ph.id + ':lift', round: 'lift', cands: vc.leaders2, yes: V.liftBy || {}, need: Math.floor(res.eligible.length / 2) + 1 });
  return null;
}
function autoApplyVote(x, pid, vs, vote) {
  const V = autoLast(x).vote = autoLast(x).vote || {};
  if (vs.round === 'lift') { V.liftBy = V.liftBy || {}; if (vote.yes) V.liftBy[pid] = true; else delete V.liftBy[pid]; V.lift = Object.keys(V.liftBy).length; return; }
  let picks = (Array.isArray(vote.picks) ? vote.picks : []).filter(c => vs.cands.includes(c));
  if (!vs.multi) picks = picks.slice(0, 1);
  const m = V[vs.w] = V[vs.w] || {};
  if (picks.length) m[pid] = vs.multi ? picks : picks[0]; else delete m[pid];
  V[vs.k] = Object.fromEntries(vs.cands.map(c => [c, Object.values(m).filter(v => picksOf(v).includes(c)).length]));
}
function autoVoteNote(g) {
  if (!isBlind(g) || !g.auto.phoneVotes || g.auto.via !== 'net') return '';
  const vs = autoVoteState(g, L.compute(g, gs(g))); if (!vs) return '';
  const n = vs.round === 'lift' ? Object.keys(vs.yes).length : Object.keys(vs.picks).length;
  return `<div class="banner"><span class="grow">Голосуют с телефонов: ${vs.round === 'lift' ? 'за подъём' : 'проголосовали'} ${n} из ${vs.eligible.length}</span></div>`;
}

/* ---------- действия стола ---------- */
Object.assign(ACT, {
  autoNew() {
    const before = D.curGame; ACT.newGame({ v: 'prev' }); const g = game();
    if (!g || g.id === before || g.status !== 'setup') return;
    const prev = Object.values(D.games).filter(x => x.auto && x.id !== g.id).sort((a, b) => (b.created || 0) - (a.created || 0))[0];
    const keep = prev ? { via: prev.auto.via, deal: prev.auto.deal, comp: prev.auto.comp, phoneVotes: !!prev.auto.phoneVotes } : {};
    mutG(x => { x.auto = Object.assign({ via: 'pass', deal: 'cards', comp: autoDefaultComp(x.players.length), phoneVotes: false }, keep); }, g);
  },
  autoVia(d) { mutG(x => { x.auto.via = d.v; }); },
  autoDeal(d) { mutG(x => { x.auto.deal = d.v; }); },
  autoVotes() { mutG(x => { x.auto.phoneVotes = !x.auto.phoneVotes; }); },
  autoMe(d) { mutG(x => { x.auto.me = d.p; }); },
  autoComp(d) { mutG(x => { const c = x.auto.comp = Object.assign({}, x.auto.comp); c[d.v] = Math.max(0, (c[d.v] || 0) + +d.d); if (!c[d.v]) delete c[d.v]; }); },
  autoStart() {
    const g = game(), w = autoWarnings(g); if (w.some(x => x.hard)) return toast(w.find(x => x.hard).t);
    const net = g.auto.via === 'net';
    mutG(x => {
      x.players.forEach(p => { p.nick = nick(x, p.pid); p.role = 'civ'; });
      x.status = 'running'; x.started = Date.now();
      Object.assign(x.auto, { ready: false, err: '', chat: [], claims: {}, room: net ? uid() + uid() + uid() : null });
      if (!net && x.auto.deal === 'random') { const d = L.dealRoles(autoOrder(x), x.auto.comp); x.players.forEach(p => { p.role = d[p.pid]; }); x.auto.ready = true; }
      x.phases = [{ id: uid(), type: 'night', n: 0, events: [], auto: { stage: net ? 'join' : 'roles', turn: 0, entry: {} } }];
    });
    U.autoOpen = null; U.viewIdx = null; scrollTop();
    if (net) ACT.autoLinkSheet();
  },
  autoOpen(d) { U.autoOpen = d.v; U.autoOpenAt = Date.now(); render(); scrollTop(); },
  // Ход по кругу закончен: следующий игрок. После последнего — сверка ролей или конец ночного круга
  autoTurnDone() {
    const g = game(), ph = autoLast(g), pid = U.autoOpen;
    if (ph.n === 0 && g.auto.deal === 'cards' && !g.auto.ready && !(ph.auto.entry || {})[pid]) return toast('Выберите роль со своей карты');
    U.autoOpen = null;
    const comp = L.compute(g, gs(g)), total = ph.n === 0 ? g.players.length : comp.phases[g.phases.length - 1].aliveStart.length;
    let wake = false;
    mutG(x => {
      const a = autoLast(x).auto; a.turn = (a.turn || 0) + 1; if (a.turn < total) return;
      if (autoLast(x).n === 0) { if (!x.auto.ready) autoRolesDone(x); else { a.stage = 'meet'; x.auto.err = ''; } wake = a.stage === 'meet'; }
      else a.stage = 'done';
    });
    scrollTop();
    if (wake) { say('Город засыпает. Мафия просыпается и знакомится.'); if (timerOf(gs(g), 'nightMafia')) timerStart(); }
  },
  autoSayAgain() { const ph = autoLast(game()); say(ph.n === 0 ? 'Мафия просыпается и знакомится.' : 'Просыпается мафия и выбирает жертву.'); },
  autoPass() { timerStop(); mutG(x => { autoLast(x).auto.stage = 'pass'; autoLast(x).auto.turn = 0; }); say('Мафия засыпает. Передавайте телефон по кругу.'); },
  autoDay() { timerStop(); say('Город просыпается.'); ACT.startDay(); },
  autoMorningAsk() {
    const g = game(), comp = L.compute(g, gs(g)), ph = autoLast(g), alive = comp.phases[g.phases.length - 1].aliveStart;
    const left = alive.filter(p => !(((ph.auto || {}).intents || {})[p] || {}).done).length;
    if (left) confirmSheet('Наступает утро?', `Ещё не сходили: ${left}. Их ходы не состоятся.`, 'Утро', () => ACT.autoMorning()); else ACT.autoMorning();
  },
  // Утро: ходы игроков превращаются в ночные действия, дальше ночь считается как обычно
  autoMorning() {
    const g = game(), idx = g.phases.length - 1, ph = g.phases[idx]; if (ph.type !== 'night' || ph.stage === 'report') return;
    const alive = new Set(L.compute(g, gs(g)).phases[idx].aliveStart);
    mutG(x => { const p = autoLast(x); p.actions = L.autoActions(x, (p.auto || {}).intents, alive, p.n, gs(x)); p.stage = 'report'; p.auto.stage = 'over'; });
    say('Город просыпается.'); scrollTop();
  },
  autoDealNow() {
    const g = game(), A = g.auto; if (A.ready) return;
    if (!autoOrder(g).every(p => p === A.me || (A.claims || {})[p])) return toast('Подключились ещё не все');
    mutG(x => { const d = L.dealRoles(autoOrder(x), x.auto.comp); x.players.forEach(p => { p.role = d[p.pid]; }); x.auto.ready = true; const a = autoLast(x).auto; a.stage = 'meet'; a.endsAt = autoEnds(x, 'nightMafia'); });
    say('Город засыпает. Мафия просыпается и знакомится.');
  },
  autoFree(d) {
    const g = game(), s = (g.auto.claims || {})[d.p];
    confirmSheet('Освободить место?', `${plT(g, d.p)} сможет подключиться заново, например с другого телефона.`, 'Освободить', () => {
      mutG(x => { delete x.auto.claims[d.p]; });
      if (s && Cloud.api) Cloud.api.del(`rooms/${g.auto.room}/claims/${d.p}`).catch(() => {});
    });
  },
  autoLinkSheet() {
    const g = game(); if (!g || !g.auto || !g.auto.room) return;
    const url = autoLink(g.auto.room), q = qrcode(0, 'M'); q.addData(url); q.make();
    openSheet({ type: 'info', title: 'Ссылка для игроков', html: `<div class="qr">${q.createSvgTag({ cellSize: 6, margin: 3, scalable: true })}</div><div class="small muted" style="margin:10px 0;word-break:break-all">${esc(url)}</div><div class="btns"><button class="btn gold" data-a="autoShare">Отправить ссылку</button></div>` });
  },
  async autoShare() {
    const url = autoLink(game().auto.room);
    try { if (navigator.share) { await navigator.share({ title: 'Мафия без ведущего', url }); return; } } catch (e) { if (e.name === 'AbortError') return; }
    try { await navigator.clipboard.writeText(url); toast('Ссылка скопирована'); } catch (e) { toast(url); }
  },
  // Ход на карточке: на телефоне игрока — в облако, на столе — сразу в партию
  aIn(d) { if (ROOM) roomInput(d); else autoLocalInput(d); },
  aChatSend() {
    const el = $('#aChatIn'), text = el ? el.value.trim() : ''; if (!text) return;
    const m = { id: uid(), text };
    if (ROOM) { RM.chat.push(m); RM.draft = ''; roomSend(); render(); return; }
    const g = game(); autoInput(g, g.auto.me, { chat: [m] });
  },
});
// После начала ночи в партии без ведущего: голос и таймер мафии
function autoNightStarted(g) {
  if (g.auto.via === 'pass') { say('Город засыпает. Просыпается мафия и выбирает жертву.'); if (timerOf(gs(g), 'nightMafia')) timerStart(); }
  else say('Город засыпает. Ходите на своих телефонах.');
}

/* ---------- облако: телефон админа ---------- */
// Телефон, который ведёт партию по ссылкам, слушает подключения и ходы игроков и публикует общий экран и личные карточки
const AUTO = { rid: null, offs: [], last: {}, t: null, loop: null };
function autoSync() {
  const g = game();
  const rid = g && g.auto && g.auto.via === 'net' && g.auto.room && g.status !== 'setup' && typeof Cloud !== 'undefined' && Cloud.user && Cloud.api && canEditGame(g) && !drivenElsewhere(g) ? g.auto.room : null;
  if (rid !== AUTO.rid) {
    AUTO.offs.forEach(f => { try { f(); } catch (e) {} }); AUTO.offs = []; AUTO.last = {}; AUTO.rid = rid;
    if (rid) {
      AUTO.offs.push(Cloud.api.watchCol(`rooms/${rid}/claims`, ch => {
        const x = game(); if (!x || !x.auto || x.auto.room !== rid) return;
        const next = Object.assign({}, x.auto.claims); ch.forEach(c => { if (c.data && c.data.s) next[c.id] = c.data.s; else delete next[c.id]; });
        if (JSON.stringify(next) !== JSON.stringify(x.auto.claims || {})) mutG(y => { y.auto.claims = next; }, x);
      }, () => {}));
      AUTO.offs.push(Cloud.api.watchCol(`rooms/${rid}/inbox`, ch => {
        const x = game(); if (!x || !x.auto || x.auto.room !== rid) return;
        ch.forEach(c => { const d = c.data; if (d && d.pid && (x.auto.claims || {})[d.pid] === c.id) autoInput(x, d.pid, d); });
      }, () => {}));
    }
  }
  if (rid) { clearTimeout(AUTO.t); AUTO.t = setTimeout(autoPublish, 250); }
  if (!AUTO.loop) AUTO.loop = setInterval(autoTick, 1000);
}
// Общий экран для всех и личная карточка каждому подключившемуся
function autoPublic(g, comp) {
  const A = g.auto, idx = g.phases.length - 1, ph = g.phases[idx], res = comp.phases[idx], fin = g.status === 'finished';
  const vs = autoVoteState(g, comp);
  return {
    owner: Cloud.user.uid, v: 1, title: `Партия ${g.num}`, mode: L.MODES[modeOf(g)].name, comp: autoCompText(g), deal: A.deal, status: g.status, err: A.err || '',
    seats: g.players.slice().sort((a, b) => a.seat - b.seat).map(p => Object.assign({ pid: p.pid, label: plT(g, p.pid), joined: p.pid === A.me || !!(A.claims || {})[p.pid], alive: comp.S.alive.has(p.pid), out: comp.S.deaths[p.pid] ? deathShort(g, comp.S.deaths[p.pid]) : '' }, fin ? { role: roleName(p.role, modeOf(g)), team: L.teamOf(p.role) } : null)),
    phase: { id: ph.id, label: autoPhaseLabel(g, ph), type: ph.type, n: ph.n, stage: (ph.auto || {}).stage || ph.stage || '', endsAt: ph.type === 'night' && ph.stage !== 'report' ? (ph.auto || {}).endsAt || 0 : 0 },
    morning: ph.type === 'night' && ph.stage === 'report' ? bySeat(g, res.deaths.map(d => d.p)).map(p => plT(g, p)) : [],
    vote: vs ? { key: vs.key, round: vs.round, multi: vs.multi, rest: vs.rest, need: vs.need || 0, cands: vs.cands.map(c => [c, plT(g, c)]), eligible: vs.eligible,
      counts: vs.counts || {}, picks: Object.fromEntries(Object.entries(vs.picks || {}).map(([p, v]) => [p, picksOf(v)])), yes: vs.yes || {} } : null,
    result: fin ? WIN_TEXT[(L.effectiveResult(g, comp) || {}).winner || 'none'] || '' : '',
  };
}
async function autoPublish() {
  const g = game(); if (!g || !g.auto || g.auto.room !== AUTO.rid || !AUTO.rid) return;
  const comp = L.compute(g, gs(g)), rid = AUTO.rid, docs = { [`rooms/${rid}`]: autoPublic(g, comp) };
  for (const [pid, s] of Object.entries(g.auto.claims || {})) if (gp(g, pid)) docs[`rooms/${rid}/out/${s}`] = autoCard(g, pid, comp);
  for (const [path, d] of Object.entries(docs)) {
    const h = JSON.stringify(d); if (AUTO.last[path] === h) continue; AUTO.last[path] = h;
    Cloud.api.set(path, JSON.parse(h)).catch(() => { delete AUTO.last[path]; });
  }
}
// Раз в секунду: отсчёт на экране; ночь по ссылкам кончается, когда сходили все или вышло время
function autoTick() {
  for (const el of document.querySelectorAll('[data-aend]')) el.textContent = fmtT((+el.dataset.aend - Date.now()) / 1000);
  if (ROOM || typeof D === 'undefined' || !D) return;
  const g = game(); if (!isBlind(g) || g.auto.via !== 'net' || !canEditGame(g) || drivenElsewhere(g)) return;
  const ph = autoLast(g); if (ph.type !== 'night' || !ph.n || ph.stage === 'report' || !g.auto.ready) return;
  const comp = L.compute(g, gs(g)), alive = comp.phases[g.phases.length - 1].aliveStart, a = ph.auto || {};
  if (alive.every(p => ((a.intents || {})[p] || {}).done) || (a.endsAt && Date.now() > a.endsAt)) ACT.autoMorning();
}

/* ---------- телефон игрока по ссылке ---------- */
const RM = { pub: null, out: null, me: null, err: '', loaded: false, intent: null, role: null, vote: null, chat: [], draft: '', offOut: null };
const roomKey = () => 'mafia-room-' + ROOM;
function startRoom() {
  try { RM.me = JSON.parse(localStorage.getItem(roomKey()) || 'null'); } catch (e) { RM.me = null; }
  render();
  cloudInit(false).then(() => {
    Cloud.api.watch(`rooms/${ROOM}`, d => { RM.pub = d; RM.loaded = true; RM.err = d ? '' : 'Партия не найдена. Проверьте ссылку.'; render(); }, () => { RM.err = 'Нет доступа к партии'; RM.loaded = true; render(); });
    if (RM.me) roomWatchOut();
  }).catch(() => { RM.err = 'Нет связи с сервером. Проверьте интернет.'; RM.loaded = true; render(); });
  setInterval(autoTick, 1000);
}
function roomWatchOut() { if (RM.offOut) RM.offOut(); RM.offOut = Cloud.api.watch(`rooms/${ROOM}/out/${RM.me.s}`, d => { RM.out = d; if (d && d.night && RM.intent && RM.intent.ph !== d.night.ph) RM.intent = null; render(); }, () => {}); }
let roomT = null;
function roomSend() {
  clearTimeout(roomT);
  roomT = setTimeout(() => {
    const doc = { pid: RM.me.pid, at: Date.now() };
    if (RM.role) doc.role = RM.role; if (RM.intent) doc.intent = RM.intent; if (RM.vote) doc.vote = RM.vote; if (RM.chat.length) doc.chat = RM.chat.slice(-20);
    Cloud.api.set(`rooms/${ROOM}/inbox/${RM.me.s}`, doc).catch(() => toast('Не отправилось. Проверьте интернет'));
  }, 150);
}
function roomInput(d) {
  const c = RM.out; if (!c) return;
  const inp = autoInputFrom(c, d, { intent: RM.intent }); if (!inp) return;
  if (inp.role) RM.role = inp.role; if (inp.intent) RM.intent = inp.intent;
  roomSend(); render();
}
Object.assign(ACT, {
  async rClaim(d) {
    const s = Array.from(crypto.getRandomValues(new Uint8Array(18)), b => b.toString(16).padStart(2, '0')).join('');
    try { await Cloud.api.set(`rooms/${ROOM}/claims/${d.p}`, { s, at: Date.now() }); }
    catch (e) { return toast('Это место уже занято'); }
    RM.me = { pid: d.p, s }; try { localStorage.setItem(roomKey(), JSON.stringify(RM.me)); } catch (e) {}
    roomWatchOut(); render();
  },
  rVote(d) {
    const v = RM.pub && RM.pub.vote; if (!v) return;
    if (v.round === 'lift') RM.vote = { key: v.key, yes: d.v === 'yes' };
    else {
      const cur = RM.vote && RM.vote.key === v.key ? RM.vote.picks : (v.picks[RM.me.pid] || []);
      const picks = d.v === '' ? [] : cur.includes(d.v) ? cur.filter(x => x !== d.v) : v.multi ? [...cur, d.v] : [d.v];
      RM.vote = { key: v.key, picks };
    }
    roomSend(); render();
  },
  rForget() { confirmSheet('Выйти из партии на этом телефоне?', 'Место останется за вами: вернуться можно, если ведущий стола освободит его.', 'Выйти', () => { try { localStorage.removeItem(roomKey()); } catch (e) {} RM.me = null; RM.out = null; render(); }); },
});
document.addEventListener('input', e => { if (e.target.dataset.i === 'aChat') RM.draft = e.target.value; });
document.addEventListener('keydown', e => { if (e.key === 'Enter' && e.target.id === 'aChatIn') { e.preventDefault(); ACT.aChatSend(); } });
function roomVoteHTML(P) {
  const v = P.vote, me = RM.me && RM.me.pid; if (!v) return '';
  const label = p => (P.seats.find(s => s.pid === p) || {}).label || '?';
  const can = v.eligible.includes(me);
  if (v.round === 'lift') {
    const yes = RM.vote && RM.vote.key === v.key ? RM.vote.yes : !!v.yes[me];
    return `<div class="card"><div class="kind">Поднять всех: ${v.cands.map(c => esc(c[1])).join(', ')}?</div><div class="small muted">Нужно ${v.need} из ${v.eligible.length}. За: ${Object.keys(v.yes).map(label).map(esc).join(', ') || 'пока никто'}</div>
      ${can ? `<div class="btns" style="margin-top:8px"><button class="btn${yes ? ' gold' : ''}" data-a="rVote" data-v="yes">За</button><button class="btn${yes ? '' : ' gold'}" data-a="rVote" data-v="no">Против</button></div>` : '<div class="hint">Вы не голосуете</div>'}</div>`;
  }
  const mine = RM.vote && RM.vote.key === v.key ? RM.vote.picks : (v.picks[me] || []);
  const voters = c => Object.entries(v.picks).filter(([, ps]) => ps.includes(c)).map(([p]) => label(p));
  return `<div class="card"><div class="kind">Голосование${v.round === 'r2' ? ': переголосование' : ''}</div>
    <div class="small muted" style="margin-bottom:8px">${v.multi ? 'Можно голосовать за нескольких.' : v.rest === 'abstain' ? 'Один голос. Можно воздержаться.' : 'Один голос. Кто не проголосует, отдаст голос последнему.'}</div>
    ${v.cands.map(([c, t]) => `<div class="li"><span class="main"><b>${esc(t)}</b><br><span class="small muted">${voters(c).map(esc).join(', ') || '—'}</span></span><b style="margin:0 10px">${v.counts[c] || 0}</b>${can ? `<button class="btn sm${mine.includes(c) ? ' gold' : ''}" data-a="rVote" data-v="${c}">${mine.includes(c) ? 'Мой голос' : 'Голосовать'}</button>` : ''}</div>`).join('')}
    ${can ? (mine.length ? `<button class="btn ghost block" style="margin-top:8px" data-a="rVote" data-v="">${v.rest === 'abstain' || v.multi ? 'Воздержаться' : 'Снять голос'}</button>` : '') : '<div class="hint">Вы не голосуете</div>'}</div>`;
}
function renderRoom() {
  applyTheme();
  const P = RM.pub, me = RM.me && P ? P.seats.find(s => s.pid === RM.me.pid) : null;
  const focus = document.activeElement && document.activeElement.id === 'aChatIn';
  let body = '';
  if (!RM.loaded) body = '<div class="step center"><div class="hint">Подключаемся…</div></div>';
  else if (RM.err || !P) body = `<div class="step center"><div class="st">Не получилось</div><div class="hint">${esc(RM.err || 'Партия не найдена')}</div></div>`;
  else if (!RM.me || !me) {
    body = P.status === 'finished' ? '' : `<div class="step"><div class="st">Выберите своё место</div><div class="hint">${esc(P.title)} · ${esc(P.mode)}. Состав: ${esc(P.comp)}.</div></div>
      <div class="card list">${P.seats.map(s => `<button class="li" data-a="rClaim" data-p="${s.pid}" ${s.joined ? 'disabled' : ''}><span class="main">${esc(s.label)}</span><span class="small muted">${s.joined ? 'занято' : 'это я'}</span></button>`).join('')}</div>`;
  } else {
    const c = RM.out || {}, local = { role: RM.role, night: RM.intent && c.night && RM.intent.ph === c.night.ph ? { maf: c.night.maf ? Object.assign({}, c.night.maf, { pick: RM.intent.maf || null }) : null, sus: RM.intent.sus, done: !!RM.intent.done,
      steps: (c.night.steps || []).map(x => { const y = (RM.intent.steps || {})[x.s] || {}; return Object.assign({}, x, { t: y.t || null, t2: y.t2 || null, mode: y.mode === 'antidote' ? 'antidote' : 'poison' }); }) } : null };
    body = `${P.err ? `<div class="warn">${esc(P.err)}</div>` : ''}
      ${P.phase.endsAt && P.status === 'running' ? autoClock(P.phase.endsAt, P.phase.label) : ''}
      ${P.morning.length ? `<div class="step"><div class="kind">Этой ночью</div>${P.morning.map(t => `<div class="ln"><span class="skull">✕</span> ${esc(t)}</div>`).join('')}</div>` : ''}
      ${P.status === 'finished' ? `<div class="step center"><div class="st">${esc(P.result)}</div></div>` : !me.alive ? '<div class="hint">Вы выбыли из игры. Можно смотреть дальше.</div>' : ''}
      ${P.status === 'running' ? autoCardHTML(c, 'room', local) : ''}
      ${P.status === 'running' ? roomVoteHTML(P) : ''}
      <h2>Стол</h2><div class="card list">${P.seats.map(s => `<div class="li${s.alive ? '' : ' muted'}"><span class="main">${esc(s.label)}${s.role ? ` <span class="small team-${s.team}">${esc(s.role)}</span>` : ''}</span><span class="small muted">${esc(s.out || '')}</span></div>`).join('')}</div>
      <div class="center" style="margin:18px 0"><button class="btn sm ghost" data-a="rForget">Выйти на этом телефоне</button></div>`;
  }
  $('#app').innerHTML = `<header class="top"><div class="ttl">${P ? esc(P.phase.label) : 'Мафия'}<small>${me ? esc(me.label) + ' · ' : ''}без ведущего</small></div></header><main>${body}</main>`;
  if (focus) { const el = $('#aChatIn'); if (el) { el.value = RM.draft; el.focus(); } } else { const el = $('#aChatIn'); if (el) el.value = RM.draft; }
  renderSheet();
  keepAwake(!!(P && P.status === 'running'));
}
