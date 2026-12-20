// Правила партии: node tests/logic.test.js  (LOGIC=путь — проверить собранный файл)
const assert = require('assert');
const L = require(process.env.LOGIC || '../../logic.js');
const S = {};
let gid = 0;
// партия: роли по игрокам, события и голосование первого дня
function game(roles, day = {}, opts = {}) {
  const pids = Object.keys(roles);
  const phases = [{ id: 'n0', type: 'night', n: 0, actions: {}, events: [] },
    { id: 'd1', type: 'day', n: 1, speeches: day.speeches || {}, vote: day.vote || {}, events: day.events || [] }];
  (opts.more || []).forEach(p => phases.push(p));
  return { id: 'g' + (++gid), num: gid, created: gid, mode: 'village', status: opts.status || 'running', result: opts.result || null,
    players: pids.map((pid, i) => ({ pid, seat: i + 1, role: roles[pid] })), phases };
}
const expel = (who, by) => ({ speeches: { [by]: { nom: who } }, vote: { r1: { [who]: 5 }, r1done: true, done: true } });
const kill = (...ps) => ({ events: ps.map(p => ({ k: 'kill', p, cause: 'manual' })) });

// --- Клоун
const CL = { a: 'mafia', b: 'civ', c: 'civ', d: 'civ', e: 'clown', f: 'sheriff' };
let c = L.compute(game(CL, expel('e', 'b')), S);
assert.strictEqual(c.suggest, 'third', 'Клоуна изгнали — победа Клоуна'); assert.strictEqual(c.clownWin.reason, 'vote');
c = L.compute(game(CL, expel('a', 'b')), S);
assert.strictEqual(c.suggest, 'civ', 'мафии нет — победа мирных, Клоун проигрывает');
c = L.compute(game(CL, Object.assign(expel('a', 'f'), kill('b', 'c', 'd'))), S);
assert.strictEqual(c.suggest, 'civ', 'Клоун один на один с мирным — проигрывает, победа мирных'); assert.strictEqual(c.clownWin, null);
c = L.compute(game(CL, kill('b', 'c', 'd', 'f')), S);
assert.strictEqual(c.suggest, 'maf', 'Клоун один на один с мафией — проигрывает, победа мафии'); assert.strictEqual(c.clownWin, null);
c = L.compute(game(CL, kill('a', 'b', 'c', 'd', 'f')), S);
assert.strictEqual(c.suggest, 'third', 'Клоун остался один — победа Клоуна'); assert.strictEqual(c.clownWin.reason, 'alone');
c = L.compute(game(CL, kill('b')), S);
assert.strictEqual(c.suggest, null, 'мафия в игре, Клоун жив — партия продолжается');
// Клоун в балансе — мирный житель
const M3 = { a: 'mafia', b: 'mafia', c: 'don', d: 'civ', e: 'civ', f: 'clown', g: 'civ' };
assert.strictEqual(L.compute(game(M3), S).suggest, null, '3 мафии против 3 мирных и Клоуна — партия продолжается');
assert.strictEqual(L.compute(game(M3, kill('g')), S).suggest, 'maf', '3 мафии против 2 мирных и Клоуна — 3 на 3, победа мафии');
// проверки: Шериф видит Клоуна Клоуном
assert.strictEqual(L.sheriffLook('clown', { view: { sheriffThird: 'third' } }), 'clown');

// --- совместная победа
const R6 = { a: 'mafia', b: 'don', c: 'civ', d: 'sheriff', e: 'maniac', f: 'civ' };
for (const [w, winners] of [['civ+maf', ['civ', 'maf']], ['civ+third', ['civ', 'third']], ['maf+third', ['maf', 'third']]]) {
  const g = game(R6, {}, { status: 'finished', result: { winner: w } });
  const R = L.gameResults(g, S);
  for (const r of R.rows) {
    const shouldWin = winners.includes(L.teamOf(r.role));
    assert.strictEqual(r.win, shouldWin, `${w}: ${r.role}`);
    assert.strictEqual(r.pts, shouldWin ? 1.3 : (L.teamOf(r.role) === 'third' ? 0.5 : 0.3), `${w}: очки ${r.role}`);
  }
  const E = L.eveningStats([g], S);
  for (const t of ['civ', 'maf', 'third']) assert.strictEqual(E.wins[t], winners.includes(t) ? 1 : 0, `${w}: счёт побед ${t}`);
}
assert.ok(L.wonBy('civ+maf', 'maf') && !L.wonBy('civ+maf', 'third') && L.wonBy('civ', 'civ') && !L.wonBy(null, 'civ'));

// --- голосование за всех
{
  const ALL = { vote: { all: true } };
  const R = { a: 'mafia', b: 'civ', c: 'civ', d: 'civ', e: 'sheriff' };
  // выставление в речи при голосовании за всех не учитывается; кандидаты — все живые по местам
  let g = game(R, { speeches: { b: { nom: 'c' } }, vote: { r1: { a: 3, d: 1 }, r1done: true, done: false } });
  let c = L.compute(g, ALL);
  assert.deepStrictEqual(c.phases[1].cands, ['a', 'b', 'c', 'd', 'e'], 'кандидаты — все живые по порядку мест');
  assert.deepStrictEqual(c.phases[1].noms, [], 'выставлений нет');
  assert.deepStrictEqual(c.phases[1].vote.expelled, ['a'], 'изгнан лидер голосования');
  // подтверждённое голосование помнит свои правила: смена настройки его не пересчитывает
  g = game(R, { speeches: { b: { nom: 'c' } }, vote: { r1: { c: 4 }, r1done: true, done: true, style: { all: false } } });
  c = L.compute(g, ALL);
  assert.deepStrictEqual(c.phases[1].cands, ['c'], 'прошедшее голосование по выставлениям остаётся таким');
  assert.ok(c.S.deaths.c && c.S.deaths.c.cause === 'vote');
  // прежние партии без отметки — по выставлениям
  g = game(R, expel('a', 'b'));
  assert.deepStrictEqual(L.compute(g, ALL).phases[1].cands, ['a'], 'старое подтверждённое голосование — по выставлениям');
  // награды за выставления не выдаются по дням голосования за всех
  const more = [2, 3, 4].flatMap(n => [{ id: 'n' + (n - 1), type: 'night', n: n - 1, actions: {}, stage: 'report', events: [] }, { id: 'd' + n, type: 'day', n, speeches: {}, vote: { skipped: true, done: true, style: { all: true } }, events: [] }]);
  g = game(R, { vote: { skipped: true, done: true, style: { all: true } } }, { status: 'finished', result: { winner: 'civ' }, more });
  const aw = L.gameResults(g, ALL).awards.map(x => x.key);
  assert.ok(!aw.includes('quiet') && !aw.includes('invisible'), 'Тихоня и Невидимка не выдаются, когда никого не выставляли');
}

// --- игра без ведущего
{
  const st = L.mergeSettings({});
  const R = { a: 'mafia', b: 'don', c: 'mafia', d: 'sheriff', e: 'doctor', f: 'civ', g: 'civ' };
  const g = game(R), alive = new Set(Object.keys(R));
  // Дон решает
  assert.strictEqual(L.mafiaPick(g, { a: { maf: 'f' }, b: { maf: 'g' }, c: { maf: 'f' } }, alive), 'g', 'последнее слово за Доном');
  // без выбора Дона — общий выбор остальных, воздержавшийся не мешает
  assert.strictEqual(L.mafiaPick(g, { a: { maf: 'f' }, c: {} }, alive), 'f', 'один выбрал, другой воздержался — выстрел');
  assert.strictEqual(L.mafiaPick(g, { a: { maf: 'f' }, c: { maf: 'g' } }, alive), null, 'выборы разошлись, Дон не выбрал — выстрела нет');
  const noDon = new Set(['a', 'c', 'd', 'e', 'f', 'g']);
  assert.strictEqual(L.mafiaPick(g, { a: { maf: 'f' }, c: { maf: 'g' } }, noDon), null, 'Дона нет, не договорились — выстрела нет');
  assert.strictEqual(L.mafiaPick(g, {}, alive), null, 'никто не выбрал — выстрела нет');
  // задачи и действия
  assert.deepStrictEqual(L.autoTasks(g, 'b', alive, 1, st), { steps: ['don'], maf: true }, 'Дон: проверка и выбор цели мафии');
  assert.deepStrictEqual(L.autoTasks(g, 'f', alive, 1, st), { steps: [], maf: false }, 'мирному нечего делать');
  assert.deepStrictEqual(L.autoTasks(g, 'd', alive, 0, st).steps, [], 'в нулевую ночь действий нет');
  const A = L.autoActions(g, { a: { maf: 'f' }, d: { steps: { checker: { t: 'a' } } } }, alive, 1, st);
  assert.deepStrictEqual(A.mafia, { t: 'f' }); assert.deepStrictEqual(A.checker, { t: 'a' }); assert.deepStrictEqual(A.medic, { skip: true }); assert.deepStrictEqual(A.don, { skip: true });
  // расчёт ночи по этим действиям
  const g2 = game(R, {}, { more: [{ id: 'n1', type: 'night', n: 1, actions: A, stage: 'report', events: [] }] });
  const c2 = L.compute(g2, {});
  assert.ok(c2.S.deaths.f && c2.S.deaths.f.cause === 'mafia', 'выстрел мафии по общему выбору');
  assert.strictEqual(c2.phases[2].night.checks.sheriff.res, 'maf', 'Шериф получил результат');
  // состав
  assert.deepStrictEqual(L.compRoles({ mafia: 2, don: 1, sheriff: 1 }, 6).sort(), ['civ', 'civ', 'don', 'mafia', 'mafia', 'sheriff']);
  assert.strictEqual(L.compRoles({ mafia: 5 }, 3), null, 'ролей больше, чем мест');
  assert.ok(L.compMatches(['civ', 'mafia', 'sheriff', 'civ'], { mafia: 1, sheriff: 1 }), 'роли с карт сошлись');
  assert.ok(!L.compMatches(['civ', 'mafia', 'mafia', 'civ'], { mafia: 1, sheriff: 1 }), 'роли с карт не сошлись');
  const dealt = L.dealRoles(['a', 'b', 'c', 'd', 'e'], { mafia: 1, don: 1, doctor: 1 });
  assert.deepStrictEqual(Object.values(dealt).sort(), ['civ', 'civ', 'doctor', 'don', 'mafia'], 'раздача по составу');
}

// --- прежние правила
{ // «Меткий выстрел» — только мирному
  const R = { a: 'mafia', b: 'civ', c: 'maniac', d: 'civ' };
  let g = game(R, expel('a', 'c'), { status: 'finished', result: { winner: 'civ' } });
  assert.ok(!L.gameResults(g, S).awards.some(x => x.key === 'sharp_shot'), 'третья сторона не получает Меткий выстрел');
  g = game(R, expel('a', 'b'), { status: 'finished', result: { winner: 'civ' } });
  assert.ok(L.gameResults(g, S).awards.some(x => x.key === 'sharp_shot' && x.pid === 'b'), 'мирный получает Меткий выстрел');
}
{ // «Чистая партия» — от трёх дней в игре
  const R = { a: 'mafia', b: 'civ', c: 'civ', d: 'civ' };
  let g = game(R, {}, { status: 'finished', result: { winner: 'civ' } });
  assert.ok(!L.gameResults(g, S).awards.some(x => x.key === 'clean_game'), 'один день — нет');
  const more = [2, 3].flatMap(n => [{ id: 'n' + (n - 1), type: 'night', n: n - 1, actions: {}, stage: 'report', events: [] }, { id: 'd' + n, type: 'day', n, speeches: {}, vote: {}, events: [] }]);
  g = game(R, {}, { status: 'finished', result: { winner: 'civ' }, more });
  assert.ok(L.gameResults(g, S).awards.some(x => x.key === 'clean_game'), 'три дня — да');
}
assert.strictEqual(L.AWARDS.antidote.tier, 'rare', 'Противоядие — редкая');
assert.ok(!('tier' in L.DEFAULT_SETTINGS.antidote), 'в настройках противоядия нет лишнего поля');
// в условиях наград нет технических порогов допуска («от 4 партий», «от 3 раз» и т. п.)
assert.ok(Object.values(L.AWARDS).every(a => !/\(от \d|, от \d|минимум \d|[Дд]ень 0|неаварийн|Выдаёт ведущий/.test(a.cond)));
// --- итог за всё время: у каждого игрока свои счётчики (в собранной версии они были общими)
{
  const RR = { a: 'mafia', b: 'civ', c: 'civ', d: 'civ' };
  const gs2 = [1, 2, 3].map(() => game(RR, {}, { status: 'finished', result: { winner: 'civ' } }));
  const list = L.lifetimeStats([{ id: 'e', created: 1, games: gs2 }], () => S, 0);
  const A = list.find(x => x.pid === 'a'), B = list.find(x => x.pid === 'b');
  assert.strictEqual(A.teams.maf.games, 3); assert.strictEqual(A.teams.civ.games, 0, 'мафиози не играл за мирных');
  assert.strictEqual(B.teams.civ.games, 3); assert.strictEqual(B.teams.maf.games, 0);
  assert.notStrictEqual(A.teams, B.teams); assert.notStrictEqual(A.best, B.best);
}
// --- какие роли вызывать ночью: по ходу партии известно, кого за столом нет
{
  const night = (n, actions, extra) => Object.assign({ id: 'n' + n, type: 'night', n, actions: actions || {}, stage: 'report', events: [] }, extra);
  const day = n => ({ id: 'd' + n, type: 'day', n, speeches: {}, vote: {}, events: [] });
  const called = (g, nightN) => { const c = L.compute(g, S); const i = g.phases.findIndex(p => p.type === 'night' && p.n === nightN); return L.calledSteps(g, L.mergeSettings(S), new Set(c.phases[i].absent), nightN); };
  const absent = (g, nightN) => { const c = L.compute(g, S); return c.phases[g.phases.findIndex(p => p.type === 'night' && p.n === nightN)].absent; };
  const R7 = { a: 'mafia', b: 'civ', c: 'civ', d: 'civ', e: 'maniac', f: 'sheriff', g: 'civ' };
  // два убийства в первую ночь — есть Маньяк: Сталкера, Алхимика и Клоуна нет, шаг «Маньяк» остаётся
  let g = game(R7, {}, { more: [night(1, { mafia: { t: 'b' }, killer: { t: 'c' } }), day(2), night(2)] });
  assert.ok(['stalker', 'alchemist', 'clown'].every(r => absent(g, 2).includes(r)), 'после двух убийств Сталкера, Алхимика и Клоуна нет');
  assert.ok(!absent(g, 2).includes('maniac') && called(g, 2).includes('killer'), 'шаг Маньяка остаётся');
  assert.strictEqual(L.modeStepTitle('killer', L.mergeSettings(S), null, 2, new Set(absent(g, 2))), 'Маньяк', 'шаг называется только Маньяком');
  assert.strictEqual(absent(g, 1).length, 0, 'до убийств ничего не известно');
  // одно убийство — ничего не известно
  g = game(R7, {}, { more: [night(1, { mafia: { t: 'b' } }), day(2), night(2)] });
  assert.ok(!absent(g, 2).includes('stalker'), 'одно убийство: Сталкер возможен');
  // Мститель открылся (забрал игрока): Химика и Журналиста нет; шаги Химика не зовут, шаг Шерифа остаётся
  const AV = { a: 'mafia', b: 'avenger', c: 'civ', d: 'civ', e: 'sheriff', f: 'don' };
  g = game(AV, kill('b'), { more: [night(1), day(2), night(2)] });
  let comp = L.compute(g, S);
  assert.ok(comp.phases[comp.phases.length - 1].absent.includes('chemist') && comp.phases[comp.phases.length - 1].absent.includes('journalist'), 'Мститель открылся — Химика и Журналиста нет');
  const cs = called(g, 2); assert.ok(!cs.includes('chemist') && cs.includes('checker'), 'Химика не зовут, Шерифа зовут');
  assert.strictEqual(L.modeStepTitle('checker', L.mergeSettings(S), null, 2, new Set(absent(g, 2))), 'Шериф');
  // Мститель жив и не открылся — ничего не известно
  g = game(AV, {}, { more: [night(1), day(2), night(2)] });
  assert.ok(!absent(g, 2).includes('chemist') && called(g, 2).includes('chemist'), 'Мститель не открылся — Химика зовут');
  // Журналист и Мститель вместе в партии — по умолчанию нельзя
  assert.ok(L.exclusiveGroups(L.mergeSettings(S)).some(gr => gr.includes('journalist') && gr.includes('avenger')));
  assert.ok(!L.exclusiveGroups(L.mergeSettings({ pairs: { journalistAvenger: false } })).some(gr => gr.includes('journalist') && gr.includes('avenger')));
}
// --- фол на последнем слове выбывшего
{
  const R = { a: 'mafia', b: 'civ', c: 'civ', d: 'civ', e: 'sheriff' };
  let g = game(R, { events: [{ k: 'kill', p: 'b', cause: 'manual' }, { k: 'foul', p: 'b', lw: true }, { k: 'foul', p: 'b', lw: true }, { k: 'foul', p: 'b', lw: true }, { k: 'foul', p: 'b', lw: true }] });
  let c = L.compute(g, S);
  assert.strictEqual(c.S.fouls.b, 4); assert.strictEqual(c.S.foulsTotal.b, 4);
  assert.strictEqual(c.S.deaths.b.cause, 'manual', 'фолы на последнем слове не меняют причину выбытия');
  assert.ok(!c.S.silence.b, 'молчания нет');
  g = game(R, { events: [{ k: 'kill', p: 'b', cause: 'manual' }, { k: 'foul', p: 'b' }] });
  assert.strictEqual(L.compute(g, S).S.fouls.b, 0, 'обычный фол выбывшему не засчитывается');
}
// --- исключённый из партии игрок (его нет в составе): ходы, выставления и события с ним не действуют
{
  const R = { a: 'mafia', b: 'civ', c: 'civ', d: 'civ', e: 'sheriff', f: 'doctor' };
  const n1 = { id: 'n1', type: 'night', n: 1, actions: { mafia: { t: 'x' }, checker: { t: 'x' }, medic: { t: 'b' } }, events: [] };
  const d2 = { id: 'd2', type: 'day', n: 2, speeches: { b: { nom: 'x' } }, extraNoms: [{ by: 'x', t: 'c', slot: 0 }], vote: { r1: { x: 5 }, r1done: true, done: true }, events: [{ k: 'foul', p: 'x', lw: true }, { k: 'kill', p: 'x', cause: 'manual' }] };
  const g = game(R, {}, { more: [n1, d2] });
  const c = L.compute(g, S);
  assert.deepStrictEqual(c.phases[2].deaths, [], 'выстрел в исключённого не убивает никого');
  assert.ok(!c.sheriffChecks.length, 'проверка исключённого не засчитывается');
  assert.deepStrictEqual(c.phases[3].noms, [], 'выставления исключённого и его самого не учитываются');
  assert.ok(!('x' in c.S.fouls), 'фолы исключённого не считаются');
  assert.strictEqual(c.S.alive.size, 6);
  assert.strictEqual(L.gameResults(Object.assign({}, g, { status: 'finished', result: { winner: 'civ' } }), S).rows.length, 6);
  assert.ok(!L.bestMoveScore(g, L.mergeSettings(S), 'x', ['a']).counts, 'лучший ход исключённого не считается');
}
// --- лучшие за период: настоящий лидер, равенство, порог для долей
{
  const P = (pid, o) => Object.assign({ pid, games: 6, wins: 3, winRate: 0.5, pts: 5, survived: 3, made: 0, noms: 0, expelled: 0, nightDeaths: 0, fouls: 0, best: { pts: 0 },
    teams: { civ: { wins: 0 }, maf: { wins: 0 }, third: { wins: 0 } } }, o);
  const list = [P('a', { pts: 9, games: 8 }), P('b', { pts: 9, games: 6, winRate: 0.9, wins: 9 }), P('c', { winRate: 1, games: 2 }), P('d', { winRate: 0.1, nightDeaths: 4 })];
  const by = k => L.periodBest(list).find(x => x.key === k);
  assert.deepStrictEqual(by('king').pids, ['b'], 'при равных очках выше тот, кто сыграл меньше партий');
  assert.strictEqual(by('king').name, 'Король месяца'); assert.strictEqual(L.periodBest(list, 'сезона').find(x => x.key === 'king').name, 'Король сезона');
  assert.deepStrictEqual(by('invincible').pids, ['b'], 'процент побед — только от PERIOD_MIN партий');
  assert.deepStrictEqual(by('cursed').pids, ['d']);
  assert.ok(!by('godfather') && !by('red_card'), 'нулевой показатель номинацию не даёт');
  const tie = L.periodBest(['a', 'b', 'c', 'e'].map(p => P(p, { nightDeaths: 2 }))).find(x => x.key === 'marked');
  assert.ok(!tie, 'вровень больше трёх — никто не выделился');
  assert.ok(L.PERIOD_BEST.every(b => !/\d-й|с конца|Топ/.test(b.text)), 'в подписях нет мест');
}
// --- итог периода: вечера, партии, победы сторон
{
  const R = { a: 'mafia', b: 'civ', c: 'civ', d: 'civ' };
  const fin = w => Object.assign(game(R), { status: 'finished', result: { winner: w } });
  const evs = [{ id: 'e1', created: 100, games: [fin('civ'), fin('maf')] }, { id: 'e2', created: 200, games: [fin('maf'), Object.assign(fin('civ'), { result: { winner: 'civ', emergency: true } })] }, { id: 'e3', created: 999, games: [fin('civ')] }];
  const S = L.periodStats(evs, {}, e => e.created < 500);
  assert.strictEqual(S.evenings, 2); assert.strictEqual(S.total, 3); assert.strictEqual(S.totalAll, 4);
  assert.deepStrictEqual(S.wins, { civ: 1, maf: 2, third: 0, none: 0 });
  assert.strictEqual(S.players.find(x => x.pid === 'a').games, 3);
}
// --- наборы названий ролей: деревенский набор, свои названия важнее, пустое своё не перекрывает набор
{
  const v = L.mergeSettings({ roleSet: 'village' }, 'village').roleNames;
  assert.strictEqual(v.sheriff, 'Участковый'); assert.strictEqual(v.mafia, 'Гопота'); assert.ok(!v.civ && !v.hound, 'житель и Ищейка — как обычно');
  const own = L.mergeSettings({ roleSet: 'village', roleNames: { sheriff: 'Опер', don: '' } }, 'village').roleNames;
  assert.strictEqual(own.sheriff, 'Опер'); assert.strictEqual(own.don, 'Пахан');
  assert.deepStrictEqual(L.mergeSettings({ roleNames: { don: 'Босс' } }, 'city').roleNames, { don: 'Босс' }, 'обычный набор — только свои');
}
console.log('logic: all tests passed');
