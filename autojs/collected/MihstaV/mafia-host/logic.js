/* Мафия — логика партии. Чистые функции без DOM. */
(function (root) {
  const ROLES = {
    civ:        { name: 'Мирный житель',     short: 'Мир', team: 'civ' },
    sheriff:    { name: 'Шериф',             short: 'Шер', team: 'civ' },
    journalist: { name: 'Журналист',         short: 'Жур', team: 'civ' },
    hound:      { name: 'Ищейка',            short: 'Ищ',  team: 'civ' },
    doctor:     { name: 'Доктор',            short: 'Док', team: 'civ' },
    bodyguard:  { name: 'Телохранитель',     short: 'Тел', team: 'civ' },
    bartender:  { name: 'Бармен',            short: 'Бар', team: 'civ' },
    chemist:    { name: 'Химик',             short: 'Хим', team: 'civ' },
    avenger:    { name: 'Мститель',          short: 'Мст', team: 'civ' },
    magician_c: { name: 'Фокусник (мирный)', short: 'Фок', team: 'civ' },
    lawyer_c:   { name: 'Адвокат (мирный)',  short: 'Адв', team: 'civ' },
    mafia:      { name: 'Мафия',             short: 'Маф', team: 'maf' },
    don:        { name: 'Дон',               short: 'Дон', team: 'maf' },
    magician_m: { name: 'Фокусник (мафия)',  short: 'Фок', team: 'maf' },
    lawyer_m:   { name: 'Адвокат (мафия)',   short: 'Адв', team: 'maf' },
    maniac:     { name: 'Маньяк',            short: 'Ман', team: 'third' },
    stalker:    { name: 'Сталкер',           short: 'Стк', team: 'third' },
    clown:      { name: 'Клоун', short: 'Клн', team: 'third' },
    alchemist:  { name: 'Алхимик',           short: 'Алх', team: 'third' },
  };
  const ROLE_ORDER = ['civ','sheriff','journalist','hound','doctor','bodyguard','bartender','chemist','avenger','magician_c','lawyer_c','mafia','don','magician_m','lawyer_m','maniac','stalker','alchemist','clown'];
  // Группы ролей, из которых в партии может быть только одна
  const exclusiveGroups = st => { const pr = (st && st.pairs) || {}; return [...EXCLUSIVE, ...(pr.chemistAvenger === false ? [] : [['chemist', 'avenger']]), ...(pr.journalistAvenger === false ? [] : [['journalist', 'avenger']])]; };
  // Чего в партии точно нет, если стало известно, что роли из known есть: из каждой группы остаётся одна роль
  function absentRoles(known, st) {
    const out = new Set();
    for (const grp of exclusiveGroups(st)) if (grp.some(r => known.has(r))) grp.forEach(r => { if (!known.has(r)) out.add(r); });
    return out;
  }
  const EXCLUSIVE = [['doctor','bodyguard'],['sheriff','journalist'],['maniac','stalker','alchemist','clown'],['magician_c','magician_m','bartender'],['lawyer_c','lawyer_m']];
  const TEAMS = { civ: 'Мирные', maf: 'Мафия', third: 'Третья сторона' };
  // Готовые наборы названий. Свои названия режима (roleNames) важнее набора; роль, которой нет в наборе, зовётся как обычно
  const ROLE_SETS = {
    plain: { name: 'Обычные', names: {} },
    village: { name: 'Деревенские', names: {
      sheriff: 'Участковый', doctor: 'Фельдшер', journalist: 'Сплетница', bodyguard: 'Сторож', bartender: 'Собутыльник', chemist: 'Самогонщик',
      avenger: 'Дед с берданкой', magician_c: 'Шулер (мирный)', magician_m: 'Шулер (мафия)', lawyer_c: 'Кум (мирный)', lawyer_m: 'Кум (мафия)',
      mafia: 'Гопота', don: 'Пахан', clown: 'Дурак', maniac: 'Мясник', stalker: 'Браконьер', alchemist: 'Ведьма',
    } },
  };

  const STEPS = {
    magician: { title: 'Фокусник / Бармен',          roles: ['magician_c','magician_m','bartender'] },
    mafia:    { title: 'Мафия — выстрел',            roles: ['mafia','don','magician_m','lawyer_m'] },
    don:      { title: 'Дон — проверка',             roles: ['don'] },
    chemist:  { title: 'Химик',                      roles: ['chemist'] },
    lawyer:   { title: 'Адвокат',                    roles: ['lawyer_c','lawyer_m'] },
    killer:   { title: 'Маньяк / Сталкер / Алхимик', roles: ['maniac','stalker','alchemist'] },
    medic:    { title: 'Доктор / Телохранитель',     roles: ['doctor','bodyguard'] },
    checker:  { title: 'Шериф / Журналист',          roles: ['sheriff','journalist'] },
    hound:    { title: 'Ищейка',                     roles: ['hound'] },
  };
  const DEFAULT_ORDER = ['magician','mafia','don','chemist','lawyer','killer','medic','checker','hound'];
  // Шаги, где можно выбрать «отравить» или «противоядие»
  const POISON_ROLES = ['chemist','alchemist'];

  const CAUSES = {
    mafia: 'выстрел мафии', maniac: 'Маньяк', stalker: 'Сталкер', poison: 'яд',
    guard: 'закрыл собой подзащитного', vote: 'изгнан голосованием', fouls: 'удалён за фолы',
    avenger: 'забран Мстителем', removed: 'удалён ведущим', manual: 'решение ведущего',
  };
  const NIGHT_CAUSES = ['mafia','maniac','stalker','poison','guard'];
  const REMOVAL = ['fouls','removed'];

  const DEFAULT_SETTINGS = {
    timers: { on: true, speech: 60, last: 60, just: 30, balagan: 120, avenger: 30, nightMafia: 30, nightAction: 15 },
    // Балаган — общее обсуждение, когда говорить может любой: off | morning (до речей) | evening (после речей, перед голосованием) | both | only (вместо речей)
    balagan: 'off',
    fouls: { on: true, silence: 3, remove: 4 },   // on — значение для новых партий; у партии своя отметка game.noFouls
    order: DEFAULT_ORDER.slice(),
    call: { absent: true, off: [] },
    view: { sheriffThird: 'third' },
    // Голосование: all — за всех живых по порядку мест, без выставлений; multi — можно голосовать за нескольких;
    // rest — куда идут голоса не проголосовавших при одном голосе: last — последнему кандидату, abstain — воздержались
    vote: { all: false, multi: false, rest: 'last' },
    antidote: { chemist: 'antidote', alchemist: 'antidote' },   // у каждого отравителя своё: 'antidote' — только снимает яд, 'heal' — лечит как Доктор
    pairs: { chemistAvenger: true, journalistAvenger: true },  // Химик и Мститель, Журналист и Мститель не бывают в одной партии
    // Победа третьей стороны утром при малом составе: один на один с любым; против двух мирных
    endings: { thirdDuel: false, thirdVsTwo: false },
    roleNames: {},                 // свои названия ролей в этом режиме: { роль: 'название' }
    roleSet: 'plain',              // набор названий под своими: plain — обычные, village — деревенские (ROLE_SETS)
    stalkerStart: 2,
    avenger: { night: true, vote: true, fouls: true, manual: true },
    scoring: { win: { civ: 1.3, maf: 1.3, third: 1.3 }, loss: { civ: 0.3, maf: 0.3, third: 0.5 }, removed: -0.6, emergencyZero: true },
    roles: ROLE_ORDER.slice(),
    auto: { on: true, maf: -0.2, don: -0.1, third: -0.2, civ: -0.1, lawyerMaf: -0.1, civRoles: ['chemist','doctor','bodyguard','sheriff','journalist','lawyer_c'] },
    bestOn: true,
    bestMove: { 2: [0.3, 0.5], 3: [0, 0.3, 0.6], 4: [0, 0.2, 0.5, 0.8], 5: [0, 0.2, 0.4, 0.7, 0.9] },
  };

  // Ключ секретного титула — вычисляемый: ключи литералов объектов сборка не запутывает (transformObjectKeys выключен), а строки — запутывает
  const MX = 'mxta';
  const AWARDS = {
    first_blood:     { name: 'Первый блин',       cond: 'Убит в первую ночь' },
    red_card:        { name: 'Красная карточка',  cond: 'Удалён за фолы', tier: 'rare' },
    clean_game:      { name: 'Чистая партия',     cond: 'Ни одного фола за партию' },
    invisible:       { name: 'Невидимка',         cond: 'Ни разу не выставлен и дожил до конца партии' },
    charmed:         { name: 'Непотопляемый',     cond: 'Выставлялся 3 раза и больше и дожил до конца партии', tier: 'rare' },
    sharp_shot:      { name: 'Меткий выстрел',    cond: 'Мирный в начале игры выставил игрока другой команды, и того изгнали' },
    eagle_eye:       { name: 'Зоркий глаз',       cond: 'Шериф нашёл 2+ мафии за игру', tier: 'rare' },
    direct_hit:      { name: 'Прямое попадание',  cond: 'Шериф первой проверкой нашёл Дона', tier: 'epic' },
    guardian_angel:  { name: 'Ангел-хранитель',   cond: 'Доктор спас игрока своей команды от ночного убийства' },
    antidote:        { name: 'Противоядие',       cond: 'Доктор снял яд', tier: 'rare' },
    living_shield:   { name: 'Живой щит',         cond: 'Телохранитель умер вместо подзащитного' },
    exact_dose:      { name: 'Точная дозировка',  cond: 'Яд Химика убил мафию или третью сторону' },
    exposure:        { name: 'Разоблачение',      cond: 'Журналист проверил двух мафиози', tier: 'rare' },
    last_argument:   { name: 'Последний аргумент',cond: 'Мститель забрал мафию или третью сторону', tier: 'rare' },
    toast:           { name: 'Тост за победу',    cond: 'Бармен напоил мафиози' },
    sleight:         { name: 'Ловкость рук',      cond: 'Фокусник мирных отменил ночное убийство', tier: 'rare' },
    court_defense:   { name: 'Защита в суде',     cond: 'Адвокат снял фолы с союзника за шаг до удаления', tier: 'epic' },
    godfather:       { name: 'Крёстный отец',     cond: 'Дон победил и дожил до конца', tier: 'rare' },
    tip_off:         { name: 'Наводка',           cond: 'Дон первой проверкой нашёл Шерифа', tier: 'rare' },
    quiet_family:    { name: 'Тихая семья',       cond: 'Мафия победила без потерь', tier: 'epic' },
    above_suspicion: { name: 'Вне подозрений',    cond: 'Игрок команды мафии победил, дожил до конца партии и ни разу не был выставлен на голосование', tier: 'rare' },
    black_magic:     { name: 'Чёрная магия',      cond: 'Фокусник мафии заблокировал мирного с активной ролью', tier: 'epic' },
    lone_wolf:       { name: 'Одинокий волк',     cond: 'Победа третьей стороной', tier: 'rare' },
    serial:          { name: 'Серийный',          cond: '3+ убийства за игру', tier: 'rare' },
    vip_only:        { name: 'Только по важным',  cond: '2+ убийства, ни одного обычного мирного', tier: 'epic' },
    ripper:          { name: 'Потрошитель',       cond: '2+ убийства, все жертвы — обычные мирные', tier: 'rare' },
    victim:          { name: 'Жертва',            cond: 'Мафия убила своего ночью и проиграла', tier: 'rare' },
    brilliant:       { name: 'Бриллиантовый ход', cond: 'Мафия убила своего ночью и победила; или Доктор спас мафиози от выстрела мафии; или третья сторона пошла в себя, а Доктор спас', tier: 'epic' },
    hippocrates:     { name: 'Клятва Гиппократа', cond: 'Доктор спас мафиози или третью сторону от ночного убийства', tier: 'rare' },
    impostor:        { name: 'Импостер',          cond: 'Мафиози выставил мафиози, и того изгнали', tier: 'rare' },
    thief:           { name: 'Вор в законе',      cond: 'Дон выиграл версию при ложном вскрытии', manual: ['don'], tier: 'epic' },
    recon:           { name: 'Разведка боем',     cond: 'Шериф проверил всю мафию за игру', tier: 'epic' },
    lone_warrior:    { name: 'Один в поле воин',  cond: 'Мирные победили, а из мирных дожил только он', tier: 'rare' },
    kamikaze:        { name: 'Камикадзе',         cond: 'Выставил сам себя, и его изгнали' },
    active:          { name: 'Активная позиция',  cond: 'Выставил других игроков 4 раза и больше за партию' },
    quiet:           { name: 'Тихоня',            cond: 'Никого не выставил за всю партию' },
    invincible:      { name: 'Непобедимый',       cond: 'Выиграл все партии вечера и дожил до конца хотя бы в половине из них', title: true, tier: 'epic' },
    chameleon:       { name: 'Хамелеон',          cond: 'За вечер сыграл за мирных, мафию и третью сторону', title: true, tier: 'rare' },
    cursed:          { name: 'Проклятый',         cond: 'Проиграл все партии вечера', title: true, tier: 'rare' },
    activist:        { name: 'Активист',          cond: 'За вечер выставлял других в среднем 3 раза и больше за партию', title: true, tier: 'rare' },
    silent:          { name: 'Молчун',            cond: 'За весь вечер никого не выставил', title: true, tier: 'rare' },
    collector:       { name: 'Коллекционер',      cond: 'За всё время сыграл 11 разных ролей', title: true, tier: 'epic' },
    king:            { name: 'Король вечера',     cond: 'Больше всех очков за вечер', title: true, tier: 'rare' },
    survivor:        { name: 'Выживший',          cond: 'Больше всех раз дожил до конца партии', title: true, tier: 'rare' },
    lightning_rod:   { name: 'Громоотвод',        cond: 'Больше всех раз выставлен на голосование', title: true, tier: 'rare' },
    suspicious:      { name: 'Подозрительный',    cond: 'Больше всех раз изгнан голосованием', title: true, tier: 'rare' },
    marked:          { name: 'Меченый',           cond: 'Больше всех раз убит ночью', title: true, tier: 'rare' },
    clean_evening:   { name: 'Чистый вечер',      cond: 'Весь вечер без фолов', title: true, tier: 'rare' },
    extremal:        { name: 'Экстремал',         cond: 'В трёх партиях вечера был в шаге от удаления за фолы, но так и не удалён', title: true, tier: 'epic' },
    on_face:         { name: 'На лице',          cond: 'Мафиози изгнан первым же голосованием партии', tier: 'rare' },
    bad_guy:         { name: 'Плохиш',           cond: 'Весь вечер играл за мафию или третью сторону', title: true, tier: 'rare' },
    trustworthy:     { name: 'Благонадежный',    cond: 'Весь вечер играл за мирных', title: true, tier: 'rare' },
    ordinary:        { name: 'Обыкновенный',     cond: 'Весь вечер играл обычным мирным жителем', title: true, tier: 'rare' },
    self_made:       { name: 'Только своими силами', cond: 'Весь вечер играл обычным мирным жителем и выиграл больше 65% партий', title: true, tier: 'epic' },
    [MX]:            { name: 'Код MXTA',          cond: '13-9-8-19-20-1', title: true, secret: true, tier: 'legendary' },
  };
  const AWARD_DESCRIPTIONS = {
    victim: 'Свои же', brilliant: 'Рискнули — и попали', hippocrates: 'Лечит всех без разбора', impostor: 'Сдал своего', thief: 'Переиграл Шерифа',
    first_blood: 'Не повезло с утра', red_card: 'Перебор', clean_game: 'Ни одного фола', invisible: 'Никто не заметил', charmed: 'Голосуй - не голосуй...',
    sharp_shot: 'Этого выносим', eagle_eye: 'Видит насквозь', direct_hit: 'Дон с первой попытки', guardian_angel: 'Вытащил с того света', antidote: 'Успел вовремя',
    living_shield: 'Взял удар на себя', exact_dose: 'Капля в цель', exposure: 'Сенсация', last_argument: 'Ушёл не один', toast: 'Напоил не того',
    sleight: 'Выстрела не было', court_defense: 'Отбил в последний момент', godfather: 'Семья довольна', tip_off: 'Шериф с первой попытки',
    quiet_family: 'Все дома', above_suspicion: 'Чист как стёклышко', black_magic: 'Фокус удался', lone_wolf: 'Сам за себя', serial: 'Три и больше',
    vip_only: 'Разборчивый', ripper: 'Без разбора', king: 'Лучший за вечер', survivor: 'Всегда до финала', lightning_rod: 'Все стрелки на него',
    suspicious: 'Не верят', marked: 'Мишень ночи', clean_evening: 'Весь вечер без фолов', [MX]: '???',
    extremal: 'Джентльмены, вы ходите по очень тонкому льду', on_face: 'На лице написано',
    bad_guy: 'На тёмной стороне', trustworthy: 'Свой человек', ordinary: 'Просто житель', self_made: 'Без суперспособностей',
    recon: 'Вся семья раскрыта', lone_warrior: 'Один за всех', kamikaze: 'Вызвал огонь на себя', active: 'Есть что сказать', quiet: 'Тише воды',
    invincible: 'Победа за победой', chameleon: 'Примерил все стороны', cursed: 'Не его вечер', activist: 'Не сидит без дела', silent: 'Молчание — золото', collector: 'Все роли знакомы',
  };
  Object.entries(AWARDS).forEach(([key, award]) => { award.desc = AWARD_DESCRIPTIONS[key]; });
  const AWARD_ICON = Object.fromEntries(Object.keys(AWARDS).map(k => [k, k]));

  const AUTO_LABEL = { maf: 'мафия не проснулась', don: 'Дон не проснулся', third: 'не проснулся', civ: 'не проснулся', lawyerMaf: 'не проснулся', best: 'лучший ход' };

  // Режимы мафии: каждый задаёт свои значения по умолчанию, поверх них — правки ведущего
  const MODES = {
    village: { name: 'Деревенская', about: 'Много ролей, точный состав заранее неизвестен, ночью называются все роли.', defaults: {} },
    city: { name: 'Городская', about: 'Состав ролей известен заранее, ночью называются только роли из раздачи.',
      defaults: { roles: ['civ','sheriff','journalist','hound','doctor','avenger','lawyer_c','mafia','don','lawyer_m','maniac'], call: { absent: false }, view: { sheriffThird: 'civ' }, auto: { on: false }, bestOn: false } },
    sport: { name: 'Спортивная', about: 'Классический состав: мирные, Шериф, мафия и Дон.',
      defaults: { roles: ['civ','sheriff','mafia','don'], call: { absent: false }, auto: { on: false }, bestOn: false,
        scoring: { win: { civ: 1, maf: 1, third: 1 }, loss: { civ: 0, maf: 0, third: 0 }, removed: -0.5 } } },
  };
  function mergeSettings(s, mode) {
    const d = JSON.parse(JSON.stringify(DEFAULT_SETTINGS));
    const md = MODES[mode] && MODES[mode].defaults;
    const deep = (a, b) => {
      for (const k of Object.keys(a)) {
        if (b[k] === undefined || b[k] === null) continue;
        if (typeof a[k] === 'object' && !Array.isArray(a[k])) { if (typeof b[k] === 'object' && !Array.isArray(b[k])) deep(a[k], b[k]); }
        else if (typeof a[k] === typeof b[k] || Array.isArray(a[k]) && Array.isArray(b[k])) a[k] = b[k];
      }
    };
    if (md) deep(d, md);
    if (s) deep(d, s);
    // прежняя общая настройка противоядия — для обоих отравителей
    if (s && typeof s.antidote === 'string') d.antidote = { chemist: s.antidote, alchemist: s.antidote };
    d.stalkerStart = Math.max(2, d.stalkerStart || 2);
    // пустое своё название (поле очистили) не перекрывает название из набора
    const own = Object.entries(Object.assign({}, md && md.roleNames, s && s.roleNames)).filter(([, v]) => v);
    d.roleNames = Object.assign({}, (ROLE_SETS[d.roleSet] || ROLE_SETS.plain).names, Object.fromEntries(own));
    // старый шаг «Бармен» слит с Фокусником
    d.order = d.order.filter(x => STEPS[x]);
    for (const x of DEFAULT_ORDER) if (!d.order.includes(x)) d.order.push(x);
    return d;
  }

  const teamOf = role => (ROLES[role] || ROLES.civ).team;
  const BASE_NAME = { magician_c: 'Фокусник', magician_m: 'Фокусник', lawyer_c: 'Адвокат', lawyer_m: 'Адвокат' };
  // Название шага по ролям, которые реально есть: в партии — за столом, в настройках режима — выбранные для режима
  function stepTitleFor(stepId, roles, sep, nameOf) {
    const names = [...new Set(STEPS[stepId].roles.filter(r => roles.includes(r)).map(r => (nameOf && nameOf(r)) || BASE_NAME[r] || ROLES[r].name))];
    return names.length ? names.join(sep) : null;
  }
  function realStepTitle(game, stepId, nameOf) {
    if (stepId === 'mafia') return 'Мафия';
    if (stepId === 'don') return (nameOf && nameOf('don')) || 'Дон';
    return stepTitleFor(stepId, game.players.map(p => p.role), ' и ', nameOf) || STEPS[stepId].title;
  }
  // absent — роли, которых за столом точно нет (известно из хода партии): в названии шага их нет
  function modeStepTitle(stepId, st, nameOf, nightN, absent) {
    if (stepId === 'mafia' || stepId === 'don') return STEPS[stepId].title;
    const early = stepId === 'killer' && nightN > 0 && nightN < Math.max(2, st.stalkerStart || 2);
    const roles = st.roles.filter(r => !(early && r === 'stalker') && !(absent && absent.has(r)));
    const fallback = early ? stepTitleFor(stepId, ['maniac','alchemist'], ' / ', nameOf) : STEPS[stepId].title;
    return stepTitleFor(stepId, roles, ' / ', nameOf) || fallback;
  }
  // Шаги ночи, для которых в режиме выбрана хотя бы одна роль
  const modeSteps = st => st.order.filter(s => STEPS[s].roles.some(r => st.roles.includes(r)));
  // Какие шаги называет ведущий ночью
  // absent — роли, которых за столом точно нет по ходу партии (открылся Мститель, в первую ночь два убийства): такой шаг не называют
  function calledSteps(game, st, absent, nightN) {
    const gone = r => absent && absent.has(r) && !game.players.some(p => p.role === r);  // если роль всё же за столом (нарушены правила состава) — шаг называют
    return st.order.filter(s => !st.call.off.includes(s)
      && (st.call.absent ? !STEPS[s].roles.every(gone)
        : game.players.some(p => STEPS[s].roles.includes(p.role) && !(p.role === 'stalker' && nightN > 0 && nightN < Math.max(2, st.stalkerStart || 2)))));
  }

  /* ---------- Ночь ---------- */
  function holders(game, roles) { return game.players.filter(p => roles.includes(p.role)); }
  function stepInfo(game, stepId, alive, n, st) {
    const def = STEPS[stepId];
    const hs = holders(game, def.roles);
    const aliveHs = hs.filter(p => alive.has(p.pid));
    let status = 'active';
    if (!hs.length) status = 'absent';
    else if (!aliveHs.length) status = 'dead';
    if (stepId === 'killer' && status === 'active' && aliveHs[0].role === 'stalker' && n < Math.max(2, st.stalkerStart || 2)) status = 'sleep';
    let role = (aliveHs[0] || hs[0] || {}).role || null;
    if (stepId === 'mafia') role = 'mafia';
    return { status, holders: aliveHs, role };
  }
  // Как проверяющий видит команду игрока. Клоуна Шериф видит Клоуном
  function sheriffLook(role, st) { return role === 'clown' ? 'clown' : look(teamOf(role), st.view.sheriffThird); }
  function look(team, mode) { return team === 'third' ? mode : team; }

  // Разрешение ночи. S — состояние перед ночью. opts.noBlock — симуляция без Фокусника.
  function resolveNight(game, night, S, st, opts = {}) {
    const n = night.n;
    const A = night.actions || {};
    const alive = S.alive;
    const role = pid => (game.players.find(p => p.pid === pid) || {}).role;
    const team = pid => teamOf(role(pid));
    // ход на игрока, которого нет в составе (исключён из партии), не действует
    const inGame = pid => game.players.some(p => p.pid === pid);
    const act = id => { const a = A[id]; return a && !a.skip && !a.sleep && a.t && inGame(a.t) && (a.t2 == null || inGame(a.t2)) ? a : null; };
    const info = id => stepInfo(game, id, alive, n, st);
    const r = { deaths: [], saves: [], checks: {}, blocked: null, drunk: null, clearFouls: null, poisons: [], cured: [],
      poisonAfter: {}, healIntent: null, mafiaCancelled: false, attacks: [], stalkerLearn: null, eff: {}, sleep: [] };

    // кто не проснулся (только живые роли)
    for (const s of Object.keys(STEPS)) {
      if (!A[s] || !A[s].sleep) continue;
      const inf = info(s); if (inf.status !== 'active') continue;
      const who = s === 'mafia' ? game.players.filter(p => alive.has(p.pid) && teamOf(p.role) === 'maf') : inf.holders;
      r.sleep.push({ step: s, pids: who.map(p => p.pid), role: s === 'mafia' ? 'mafia' : inf.holders[0].role });
    }

    // Фокусник или Бармен
    const iMag = info('magician');
    const mag = iMag.status === 'active' ? iMag.holders[0] : null;
    if (mag && mag.role !== 'bartender' && !opts.noBlock && act('magician')) { r.blocked = act('magician').t; r.blockedBy = mag.pid; }
    const isBlocked = pid => r.blocked != null && r.blocked === pid;
    if (mag && mag.role === 'bartender') {
      const a = act('magician') || act('bartender');
      if (a) { r.drunk = a.t; r.eff.bartender = mag.pid; }
    }
    // Мафия
    const killTeam = game.players.filter(p => alive.has(p.pid) && teamOf(p.role) === 'maf');
    const aMaf = act('mafia');
    r.mafiaCancelled = !!(killTeam.length && r.blocked && killTeam.some(p => p.pid === r.blocked) && (role(r.blocked) === 'don' || killTeam.length === 1));
    if (killTeam.length && aMaf && !r.mafiaCancelled) r.attacks.push({ t: aMaf.t, by: 'mafia' });
    // Дон
    const iDon = info('don');
    if (iDon.status === 'active' && act('don')) {
      const don = iDon.holders[0].pid, tr = role(act('don').t);
      r.checks.don = { by: don, t: act('don').t, res: tr === 'sheriff' ? 'sheriff' : tr === 'avenger' ? 'avenger' : null, hidden: isBlocked(don) };
    }
    // Яд и противоядие: Химик и Алхимик
    const antidotes = [];
    const poisonStep = (stepId) => {
      const inf = info(stepId); if (inf.status !== 'active') return;
      const h = inf.holders[0]; if (!POISON_ROLES.includes(h.role)) return;
      const a = act(stepId); if (!a || isBlocked(h.pid)) return;
      if (a.mode === 'antidote') antidotes.push({ t: a.t, by: h.pid, src: h.role });
      else r.poisons.push({ t: a.t, by: h.pid, src: h.role });
    };
    poisonStep('chemist'); poisonStep('killer');
    // Адвокат
    const iLaw = info('lawyer');
    if (iLaw.status === 'active' && act('lawyer') && !isBlocked(iLaw.holders[0].pid)) { r.clearFouls = act('lawyer').t; r.lawyer = iLaw.holders[0].pid; }
    // Маньяк / Сталкер (Алхимик действует ядом выше)
    const iKil = info('killer');
    if (iKil.status === 'active' && act('killer')) {
      const k = iKil.holders[0];
      if (!POISON_ROLES.includes(k.role) && !isBlocked(k.pid)) r.attacks.push({ t: act('killer').t, by: k.role, killer: k.pid });
    }
    const noIntent = step => !A[step] || (!A[step].t && !A[step].skip && !A[step].sleep);
    // Заблокированную роль ведущий может не будить: цели в журнале тогда нет.
    r.killBlockedWithoutTarget = (r.mafiaCancelled && noIntent('mafia')) ||
      (iKil.status === 'active' && ['maniac', 'stalker'].includes(iKil.role) && isBlocked(iKil.holders[0].pid) && noIntent('killer'));
    // Доктор / Телохранитель
    const iMed = info('medic');
    const heals = [];
    let guard = null, bg = null;
    const bgAll = holders(game, ['bodyguard']).find(p => alive.has(p.pid));
    if (bgAll) bg = bgAll.pid;
    const bgActive = bg != null && !isBlocked(bg);
    if (iMed.status === 'active' && act('medic')) {
      const m = iMed.holders[0];
      if (m.role === 'doctor') { r.healIntent = act('medic').t; if (!isBlocked(m.pid)) heals.push({ t: act('medic').t, by: m.pid, kind: 'doctor' }); }
      else if (m.role === 'bodyguard' && bgActive) guard = act('medic').t;
    }
    for (const a of antidotes) if ((st.antidote || {})[a.src] === 'heal') heals.push({ t: a.t, by: a.by, kind: a.src });
    const healOf = t => heals.find(h => h.t === t);
    const cures = t => heals.some(h => h.t === t) || antidotes.some(a => a.t === t);
    const cureBy = t => { const h = heals.find(x => x.t === t); if (h) return { by: h.by, kind: h.kind }; const a = antidotes.find(x => x.t === t); return a ? { by: a.by, kind: a.src } : null; };
    // Шериф / Журналист
    const iChk = info('checker');
    if (iChk.status === 'active' && act('checker')) {
      const c = iChk.holders[0], a = act('checker');
      if (c.role === 'sheriff') r.checks.sheriff = { by: c.pid, t: a.t, res: sheriffLook(role(a.t), st), hidden: isBlocked(c.pid) };
      else if (a.t2) { const ta = team(a.t), tb = team(a.t2); r.checks.journalist = { by: c.pid, t: a.t, t2: a.t2, res: ta !== 'third' && ta === tb, hidden: isBlocked(c.pid) }; }
    }
    // Ищейка
    const iHnd = info('hound');
    if (iHnd.status === 'active' && act('hound')) {
      const h = iHnd.holders[0];
      r.checks.hound = { by: h.pid, t: act('hound').t, res: team(act('hound').t) === 'third', hidden: isBlocked(h.pid) };
    }

    // Нападения
    const dead = new Map();
    const die = (p, cause, extra) => { if (!dead.has(p) && alive.has(p)) dead.set(p, Object.assign({ p, cause }, extra || {})); };
    for (const at of r.attacks) {
      if (!alive.has(at.t)) continue;
      const h = healOf(at.t);
      if (h) { r.saves.push({ t: at.t, by: at.by, saver: h.by, kind: 'heal', healer: h.kind }); continue; }
      if (bgActive && guard === at.t && at.t !== bg) { die(bg, 'guard', { ward: at.t }); r.saves.push({ t: at.t, by: at.by, saver: bg, kind: 'guard' }); continue; }
      if (bgActive && at.t === bg) { r.saves.push({ t: at.t, by: at.by, saver: bg, kind: 'immune' }); continue; }
      die(at.t, at.by, at.killer ? { killer: at.killer } : null);
    }
    // Яд: отравленный прошлой ночью умирает сейчас, если его не вылечили
    const poison = {};
    for (const [p, x] of Object.entries(S.poison || {})) {
      if (!alive.has(p)) continue;
      if (x.n === n - 1) {
        const c = cureBy(p);
        if (c) { r.cured.push({ p, by: c.by, kind: c.kind }); continue; }
        die(p, 'poison', { by: x.by, src: x.src });
      }
    }
    for (const x of r.poisons) {
      if (!alive.has(x.t)) continue;
      const c = cureBy(x.t);
      if (c) { r.cured.push({ p: x.t, by: c.by, kind: c.kind, same: true }); continue; }
      if (!poison[x.t]) poison[x.t] = { n, by: x.by, src: x.src };
    }
    r.poisonAfter = poison;
    r.heals = heals; r.antidotes = antidotes; r.guard = guard; r.bg = bg;
    r.deaths = [...dead.values()];
    const st2 = r.deaths.find(d => d.cause === 'stalker');
    if (st2) r.stalkerLearn = { by: st2.killer, t: st2.p, role: role(st2.p) };
    return r;
  }

  /* ---------- Порядок речей ---------- */
  // Порядок речей дня по кругу мест, начиная с открывающего
  function speakOrder(game, opener, alive) {
    const seats = game.players.slice().sort((a, b) => a.seat - b.seat);
    if (!seats.length) return [];
    const start = Math.max(0, seats.findIndex(p => p.pid === opener));
    const out = [];
    for (let i = 0; i < seats.length; i++) { const p = seats[(start + i) % seats.length]; if (alive.has(p.pid)) out.push(p.pid); }
    return out;
  }
  // Кто открывает день: выбор ведущего (если игрок в игре), иначе следующий живой после вчерашнего открывающего, в первый день — первое живое место
  function dayOpener(game, ph, prev, alive) {
    if (ph.opener != null && alive.has(ph.opener)) return ph.opener;
    const seats = game.players.slice().sort((a, b) => a.seat - b.seat);
    if (!seats.length) return null;
    const from = prev == null ? -1 : seats.findIndex(p => p.pid === prev);
    for (let i = 1; i <= seats.length; i++) { const p = seats[(from + i + seats.length) % seats.length]; if (alive.has(p.pid)) return p.pid; }
    return null;
  }

  /* ---------- Голосование ---------- */
  // По каким правилам идёт голосование дня: пока оно не подтверждено — по действующим настройкам,
  // после — по тем, с которыми его провели (смена настроек не переписывает прошедшие голосования)
  const CLASSIC_VOTE = { all: false, multi: false, rest: 'last' };
  function voteStyle(ph, st) {
    const V = (ph && ph.vote) || {};
    return Object.assign({}, CLASSIC_VOTE, V.done ? V.style : (st && st.vote));
  }
  function leadersOf(votes, cands) {
    let max = -1, L = [];
    for (const c of cands) { const v = +(votes[c] || 0); if (v > max) { max = v; L = [c]; } else if (v === max) L.push(c); }
    return { max, L };
  }
  function voteCalc(vote, cands, eligible) {
    vote = vote || {};
    const out = { stage: 'r1', cands, leaders1: [], leaders2: [], expelled: [], eligible };
    if (vote.skipped || !cands.length) { out.stage = 'result'; out.none = true; return out; }
    if (!vote.r1done) return out;
    const l1 = leadersOf(vote.r1 || {}, cands);
    out.leaders1 = l1.L;
    if (l1.L.length === 1) { out.expelled = l1.L.slice(); out.stage = 'result'; return out; }
    if (!vote.r2done) { out.stage = 'popil'; return out; }
    const l2 = leadersOf(vote.r2 || {}, l1.L);
    out.leaders2 = l2.L;
    if (l2.L.length === 1) { out.expelled = l2.L.slice(); out.stage = 'result'; return out; }
    if (!vote.liftDone) { out.stage = 'lift'; return out; }
    out.lift = +(vote.lift || 0);
    out.expelled = out.lift * 2 > eligible ? l2.L.slice() : [];
    out.stage = 'result';
    return out;
  }

  /* ---------- Прогон партии ---------- */
  // Играют ли в партии с фолами. Отметка хранится в самой партии, чтобы смена настройки не переписывала прошлые игры
  const foulsOn = game => !game || game.noFouls !== true;
  function compute(game, settings) {
    const st = mergeSettings(settings);
    const withFouls = foulsOn(game);
    const P = game.players;
    // Исключённого из партии игрока как будто не было: ходы, выставления и события с ним не учитываются
    const inGame = new Set(P.map(p => p.pid));
    const role = pid => (P.find(p => p.pid === pid) || {}).role;
    const team = pid => teamOf(role(pid));
    const S = { alive: new Set(P.map(p => p.pid)), fouls: {}, foulsTotal: {}, poison: {}, lastHeal: null, deaths: {}, silence: {}, drunk: {}, lastOpener: null, daysAlive: {}, nomOpen: {}, nomMade: {}, nomDays: {}, foulsCleared: {},
      nomCount: {}, expelledCount: {}, checked: {}, votesAgainst: {}, nearRemoval: {}, nightTargets: new Set(), known: new Set() };
    let firstVoteSeen = false;
    P.forEach(p => { S.fouls[p.pid] = 0; S.foulsTotal[p.pid] = 0; S.nomCount[p.pid] = 0; S.checked[p.pid] = 0; S.votesAgainst[p.pid] = 0; });
    const out = { phases: [], S, st, awards: [], thirdKills: {}, sheriffChecks: [], donChecks: [], sleeps: [], bestMove: [], mafShotMaf: [] };
    // why — за что именно, если награду можно получить по-разному
    const aw = (pid, key, why) => { if (pid != null) out.awards.push(why ? { pid, key, why } : { pid, key }); };
    const avCat = c => NIGHT_CAUSES.includes(c) ? 'night' : c === 'vote' ? 'vote' : c === 'fouls' ? 'fouls' : 'manual';

    function kill(ph, res, p, cause, when, extra) {
      if (!S.alive.has(p)) return;
      S.alive.delete(p);
      S.deaths[p] = Object.assign({ when, cause }, extra || {});
      res.deaths.push(Object.assign({ p, cause }, extra || {}));
      if (role(p) === 'avenger' && st.avenger[avCat(cause)]) {
        res.avengers.push(p); S.known.add('avenger');
        const t = ph.avenger && ph.avenger[p];
        if (t != null && S.alive.has(t)) { if (team(t) !== 'civ') aw(p, 'last_argument'); kill(ph, res, t, 'avenger', when, { by: p }); }
      }
    }
    function foul(ph, res, p, dayN, when) {
      if (!S.alive.has(p)) return;
      S.fouls[p] = (S.fouls[p] || 0) + 1; S.foulsTotal[p] = (S.foulsTotal[p] || 0) + 1;
      if (S.fouls[p] === st.fouls.remove - 1) S.nearRemoval[p] = true;
      if (S.fouls[p] === st.fouls.silence) S.silence[p] = dayN;
      if (S.fouls[p] >= st.fouls.remove) kill(ph, res, p, 'fouls', when);
    }
    // Фол на последнем слове (игрок уже выбыл): в счёт фолов идёт, молчания и удаления не вызывает
    function lastWordFoul(p) { S.fouls[p] = (S.fouls[p] || 0) + 1; S.foulsTotal[p] = (S.foulsTotal[p] || 0) + 1; }
    function applyEvents(ph, res, dayN, when) {
      for (const e of ph.events || []) {
        if (!inGame.has(e.p)) continue;
        if (e.k === 'foul') { if (withFouls) { if (e.lw) lastWordFoul(e.p); else foul(ph, res, e.p, dayN, when); } }
        else if (e.k === 'kill') kill(ph, res, e.p, e.cause || 'manual', when);
      }
    }
    const countCheck = (c, ...ts) => { if (c && !c.hidden) ts.forEach(t => { if (t != null) S.checked[t] = (S.checked[t] || 0) + 1; }); };

    for (let i = 0; i < game.phases.length; i++) {
      const ph = game.phases[i];
      const res = { id: ph.id, type: ph.type, n: ph.n, deaths: [], avengers: [], aliveStart: [...S.alive], absent: [...absentRoles(S.known, st)] };
      const when = (ph.type === 'night' ? 'Н' : 'Д') + ph.n;
      if (ph.type === 'night') {
        if (ph.n > 0) {
          const pre = { alive: new Set(S.alive), poison: JSON.parse(JSON.stringify(S.poison)) };
          const r = resolveNight(game, ph, pre, st);
          for (const [step, action] of Object.entries(ph.actions || {})) {
            if (!STEPS[step] || !action || action.skip || action.sleep || stepInfo(game, step, pre.alive, ph.n, st).status !== 'active') continue;
            for (const target of [action.t, action.t2]) if (target != null && pre.alive.has(target)) S.nightTargets.add(target);
          }
          res.night = r; res.proposed = r.deaths;
          const list = ph.deathsOverride || r.deaths;
          // два убийства в первую ночь — в игре точно есть Маньяк (Сталкер до своей ночи не стреляет, яд убивает позже)
          if (ph.n === 1 && st.roles.includes('maniac') && list.filter(d => NIGHT_CAUSES.includes(d.cause)).length >= 2) S.known.add('maniac');
          for (const d of list) kill(ph, res, d.p, d.cause, when, Object.assign({}, d.ward != null ? { ward: d.ward } : null, d.src ? { src: d.src, by: d.by } : null, d.killer ? { killer: d.killer } : null));
          if (r.drunk != null && S.alive.has(r.drunk)) S.drunk[ph.n + 1] = r.drunk;
          if (r.clearFouls != null && S.alive.has(r.clearFouls)) {
            const had = S.fouls[r.clearFouls] || 0; res.clearedFrom = had;
            if (withFouls && had === st.fouls.remove - 1 && team(r.clearFouls) === team(r.lawyer)) aw(r.lawyer, 'court_defense');
            S.foulsCleared[r.clearFouls] = (S.foulsCleared[r.clearFouls] || 0) + had;
            S.fouls[r.clearFouls] = 0;
            if (S.silence[r.clearFouls] === ph.n + 1) delete S.silence[r.clearFouls];
          }
          S.poison = r.poisonAfter; S.lastHeal = r.healIntent;
          r.sleep.forEach(x => out.sleeps.push(Object.assign({ n: ph.n }, x)));
          // награды за ночь
          for (const s of r.saves) if (s.kind === 'heal' && s.healer === 'doctor' && list.every(d => d.p !== s.t)) {
            if (team(s.t) === team(s.saver)) aw(s.saver, 'guardian_angel');
            if (team(s.t) === 'maf' || team(s.t) === 'third') aw(s.saver, 'hippocrates');
            if (s.by === 'mafia' && team(s.t) === 'maf') aw(s.t, 'brilliant', 'Доктор спас от выстрела своей мафии');
            if (team(s.t) === 'third' && s.by === role(s.t)) aw(s.t, 'brilliant', 'пошёл в себя, Доктор спас');
          }
          for (const c of r.cured) if (c.kind === 'doctor') aw(c.by, 'antidote');
          for (const d of res.deaths) {
            if (d.cause === 'mafia' && team(d.p) === 'maf') out.mafShotMaf.push(d.p);
            if (d.cause === 'guard') aw(d.p, 'living_shield');
            if (d.cause === 'poison' && d.src === 'chemist' && team(d.p) !== 'civ') aw(d.by, 'exact_dose');
            const killer = d.cause === 'maniac' || d.cause === 'stalker' ? (d.killer || (P.find(p => p.role === d.cause) || {}).pid) : d.cause === 'poison' && d.src === 'alchemist' ? d.by : null;
            if (killer) (out.thirdKills[killer] = out.thirdKills[killer] || []).push(d.p);
          }
          if (r.eff.bartender && team(r.drunk) === 'maf') aw(r.eff.bartender, 'toast');
          const ck = r.checks;
          if (ck.sheriff && !ck.sheriff.hidden) out.sheriffChecks.push(ck.sheriff);
          if (ck.don && !ck.don.hidden) out.donChecks.push(ck.don);
          countCheck(ck.sheriff, ck.sheriff && ck.sheriff.t); countCheck(ck.don, ck.don && ck.don.t);
          countCheck(ck.journalist, ck.journalist && ck.journalist.t, ck.journalist && ck.journalist.t2); countCheck(ck.hound, ck.hound && ck.hound.t);
          if (ck.journalist && !ck.journalist.hidden && team(ck.journalist.t) === 'maf' && team(ck.journalist.t2) === 'maf') aw(ck.journalist.by, 'exposure');
          if (r.blocked != null) {
            const mr = role(r.blockedBy);
            if (mr === 'magician_c') {
              const sim = resolveNight(game, ph, pre, st, { noBlock: true });
              const actual = new Set(r.deaths.map(d => d.p));
              const saved = sim.deaths.some(d => !actual.has(d.p));
              if (saved || r.killBlockedWithoutTarget) aw(r.blockedBy, 'sleight');
            }
            if (mr === 'magician_m' && pre.alive.has(r.blocked) && team(r.blocked) === 'civ' && role(r.blocked) !== 'civ') aw(r.blockedBy, 'black_magic');
          }
          // Лучший ход: только погибшие в первую ночь
          if (ph.n === 1) res.bestMoveFor = res.deaths.filter(d => NIGHT_CAUSES.includes(d.cause) || d.cause === 'avenger' || d.cause === 'manual').map(d => d.p);
        }
        applyEvents(ph, res, ph.n + 1, when);
      } else {
        const n = ph.n;
        res.opener = dayOpener(game, ph, S.lastOpener, S.alive); S.lastOpener = res.opener;
        res.order = speakOrder(game, res.opener, S.alive);
        for (const p of S.alive) S.daysAlive[p] = (S.daysAlive[p] || 0) + 1;
        res.drunk = S.alive.has(S.drunk[n]) ? S.drunk[n] : null;
        res.silenced = [...S.alive].filter(p => S.silence[p] === n);
        applyEvents(ph, res, n + 1, when);
        // Выставления по порядку дня: речь k-го игрока — место 2k+1; выставление вне речи со слотом s — место 2s
        // (s — сколько речей уже началось: 0 — до речей, order.length — после всех). Кандидата выставляет тот, кто успел первым.
        const noms = [], nomBy = {};
        const seq = [];
        res.order.forEach((p, k) => { const sp = (ph.speeches || {})[p]; if (sp && sp.nom != null && inGame.has(sp.nom)) seq.push({ key: 2 * k + 1, by: p, t: sp.nom }); });
        (ph.extraNoms || []).forEach(x => { if (x && inGame.has(x.t) && inGame.has(x.by)) seq.push({ key: 2 * (x.slot || 0), by: x.by, t: x.t }); });
        seq.sort((a, b) => a.key - b.key);
        for (const x of seq) if (!noms.includes(x.t)) { noms.push(x.t); nomBy[x.t] = x.by; }
        // При голосовании за всех выставлений нет: кандидаты — все живые по порядку мест, награды за выставления в этот день не считаются
        const style = res.voteStyle = voteStyle(ph, st);
        if (style.all) { noms.length = 0; for (const k of Object.keys(nomBy)) delete nomBy[k]; }
        else for (const p of S.alive) S.nomOpen[p] = (S.nomOpen[p] || 0) + 1;
        res.noms = noms; res.nomBy = nomBy;
        for (const c of noms) S.nomCount[c] = (S.nomCount[c] || 0) + 1;
        for (const c of noms) { const by = nomBy[c]; if (by === c) continue; S.nomMade[by] = (S.nomMade[by] || 0) + 1; (S.nomDays[by] = S.nomDays[by] || new Set()).add(n); }
        const cands = style.all ? P.slice().sort((a, b) => a.seat - b.seat).map(p => p.pid).filter(p => S.alive.has(p)) : noms.filter(c => S.alive.has(c));
        const eligible = [...S.alive].filter(p => p !== res.drunk);
        res.cands = cands; res.eligible = eligible;
        res.vote = voteCalc(ph.vote, cands, eligible.length);
        const V = ph.vote || {};
        if (V.r1done) for (const [c, v] of Object.entries(V.r1 || {})) S.votesAgainst[c] = (S.votesAgainst[c] || 0) + (+v || 0);
        if (V.r2done) for (const [c, v] of Object.entries(V.r2 || {})) S.votesAgainst[c] = (S.votesAgainst[c] || 0) + (+v || 0);
        if (V.done) {
          const firstVote = !firstVoteSeen && !V.skipped && cands.length > 0;
          if (!V.skipped && cands.length > 0) firstVoteSeen = true;
          const exp = V.override || res.vote.expelled;
          res.expelled = exp;
          for (const e of exp) {
            if (!S.alive.has(e)) continue;
            if (firstVote && (n === 0 || n === 1) && team(e) === 'maf' && !S.nightTargets.has(e)) aw(e, 'on_face');
            S.expelledCount[e] = (S.expelledCount[e] || 0) + 1;
            const nominator = nomBy[e];
            const checkedBySelf = role(nominator) === 'sheriff' && out.sheriffChecks.some(c => c.by === nominator && c.t === e);
            const focusedBySelf = role(nominator) === 'magician_c' && out.phases.some(p => p.night && p.night.blockedBy === nominator && p.night.blocked === e);
            if ([0, 1, 2].includes(n) && nominator != null && nominator !== e && team(nominator) === 'civ' && team(e) !== 'civ' && !checkedBySelf && !focusedBySelf) aw(nominator, 'sharp_shot');
            if (nomBy[e] === e) aw(e, 'kamikaze');
            if (nomBy[e] != null && nomBy[e] !== e && team(nomBy[e]) === 'maf' && team(e) === 'maf') aw(nomBy[e], 'impostor');
            kill(ph, res, e, 'vote', when);
          }
        }
      }
      res.aliveEnd = [...S.alive];
      out.phases.push(res);
    }
    // Баланс сил: живой Клоун считается мирным жителем (3 мафии против 2 мирных и Клоуна — 3 на 3, победа мафии)
    const cnt = { civ: 0, maf: 0, third: 0 };
    for (const p of S.alive) cnt[role(p) === 'clown' ? 'civ' : team(p)]++;
    out.count = cnt;
    const last = game.phases[game.phases.length - 1];
    // Клоун побеждает только сам: если его изгнали голосованием или если в живых остался он один.
    // В остальных случаях партия решается как обычно, и Клоун проигрывает вместе со всеми, кроме победителей
    const clown = P.find(p => p.role === 'clown');
    const clownDeath = clown && S.deaths[clown.pid];
    out.clownWin = !clown ? null : clownDeath && clownDeath.cause === 'vote' ? { pid: clown.pid, reason: 'vote' } :
      S.alive.size === 1 && S.alive.has(clown.pid) ? { pid: clown.pid, reason: 'alone' } : null;
    out.suggest = out.clownWin ? 'third' : endCheck(cnt, st, !!last && last.type === 'night' && last.n > 0);
    return out;
  }

  // Итог партии: одна команда или две сразу (при грубом нарушении правил объявляется победа противоположных команд)
  const WIN_PAIRS = ['civ+maf', 'civ+third', 'maf+third'];
  const wonBy = (w, t) => !!w && String(w).split('+').includes(t);
  const winTeams = w => (w ? String(w).split('+') : []);
  // morning — проверка утром: тогда действуют настройки малого состава для третьей стороны
  function endCheck(c, st, morning) {
    if (c.maf === 0 && c.third === 0) return 'civ';
    if (c.third === 0 && c.maf >= c.civ) return 'maf';
    if (c.maf === 0 && c.third >= c.civ) return 'third';
    const e = (st && st.endings) || {};
    if (morning && c.third === 1 && e.thirdDuel && c.civ + c.maf === 1) return 'third';
    if (morning && c.third === 1 && e.thirdVsTwo && c.maf === 0 && c.civ === 2) return 'third';
    return null;
  }

  function effectiveResult(game, comp) {
    const res = game.result || {};
    return comp.clownWin && !res.emergency ? {...res,winner:'third',clownReason:comp.clownWin.reason} : res;
  }
  /* ---------- Лучший ход ---------- */
  function bestMoveInfo(game, st) {
    const nonCiv = game.players.filter(p => teamOf(p.role) !== 'civ').map(p => p.pid);
    const limit = Math.max(3, nonCiv.length);
    return { nonCiv, limit };
  }
  function bestMoveScore(game, st, victim, names) {
    const { nonCiv } = bestMoveInfo(game, st);
    const hits = (names || []).filter(x => nonCiv.includes(x)).length;
    const vRole = (game.players.find(p => p.pid === victim) || {}).role;
    const counts = !!vRole && teamOf(vRole) === 'civ';
    const keys = Object.keys(st.bestMove).map(Number).sort((a, b) => a - b);
    const k = keys.reduce((best, x) => (x <= nonCiv.length ? x : best), keys[0]);
    const row = st.bestMove[k] || [];
    const v = counts && hits > 0 ? +(row[Math.min(hits, row.length) - 1] || 0) : 0;
    return { hits, counts, v };
  }

  /* ---------- Очки, допы и награды партии ---------- */
  function autoAdjust(game, comp) {
    const st = comp.st, res = effectiveResult(game, comp), W = res.winner;
    const role = pid => (game.players.find(p => p.pid === pid) || {}).role;
    const items = {};
    const add = (pid, key, v, note) => { if (!v) return; (items[pid] = items[pid] || []).push({ key, v, note }); };
    const lost = t => !!W && !wonBy(W, t);
    const donFound = comp.donChecks.some(c => c.res);
    for (const s of st.auto.on === false ? [] : comp.sleeps) {
      if (s.step === 'mafia') { if (lost('maf')) s.pids.forEach(p => add(p, 'maf', st.auto.maf, `Н${s.n}`)); continue; }
      for (const p of s.pids) {
        const r = role(p), t = teamOf(r);
        if (r === 'don') { if (!donFound) add(p, 'don', st.auto.don, `Н${s.n}`); }
        else if (t === 'third') { if (lost('third')) add(p, 'third', st.auto.third, `Н${s.n}`); }
        else if (r === 'lawyer_m') { if (lost('maf')) add(p, 'lawyerMaf', st.auto.lawyerMaf, `Н${s.n}`); }
        else if (t === 'civ' && st.auto.civRoles.includes(r)) { if (lost('civ')) add(p, 'civ', st.auto.civ, `Н${s.n}`); }
      }
    }
    const n1 = game.phases.find(p => p.type === 'night' && p.n === 1);
    if (n1 && n1.bestMove && st.bestOn !== false) for (const [v, names] of Object.entries(n1.bestMove)) {
      const sc = bestMoveScore(game, st, v, names);
      if (sc.counts) { add(v, 'best', sc.v, `угадано ${sc.hits}`); const l = items[v]; if (l && l.length) l[l.length - 1].hits = sc.hits; }
    }
    return items;
  }
  function gameResults(game, settings, comp) {
    comp = comp || compute(game, settings);
    const st = comp.st, sc = st.scoring;
    const res = effectiveResult(game, comp);
    const clownVote = game.status === 'finished' && comp.clownWin && comp.clownWin.reason === 'vote';
    const counts = !(res.emergency && sc.emergencyZero);
    const auto = game.status === 'finished' && !clownVote ? autoAdjust(game, comp) : {};
    const rows = game.players.map(p => {
      const t = teamOf(p.role);
      const win = !!res.winner && (comp.clownWin && !res.emergency ? p.pid === comp.clownWin.pid : wonBy(res.winner, t));
      const alive = comp.S.alive.has(p.pid);
      const death = comp.S.deaths[p.pid] || null;
      const fouls = comp.S.foulsTotal[p.pid] || 0;
      const bonus = clownVote ? 0 : +((game.bonus || {})[p.pid] || 0);
      const removed = !!death && REMOVAL.includes(death.cause);
      let base = 0;
      if (res.winner) base += win ? sc.win[t] : sc.loss[t];
      if (removed) base += sc.removed;
      if (clownVote) base = p.pid === comp.clownWin.pid ? 1 : 0;
      const autoItems = auto[p.pid] || [];
      const autoSum = round2(autoItems.reduce((s, x) => s + x.v, 0));
      const pts = counts ? round2(base + autoSum + bonus) : 0;
      return { pid: p.pid, seat: p.seat, role: p.role, team: t, win, alive, death, fouls, bonus, base: round2(base), auto: autoSum, autoItems, pts, removed,
        noms: comp.S.nomCount[p.pid] || 0, expelled: comp.S.expelledCount[p.pid] || 0, checked: comp.S.checked[p.pid] || 0, votes: comp.S.votesAgainst[p.pid] || 0,
        nomMade: comp.S.nomMade[p.pid] || 0, daysAlive: comp.S.daysAlive[p.pid] || 0, nomDays: comp.S.nomOpen[p.pid] || 0 };
    });
    let awards = [];
    const withFouls = foulsOn(game);
    if (!res.emergency && game.status === 'finished') {
      awards = comp.awards.slice();
      const add = (pid, key) => awards.push({ pid, key });
      for (const r of rows) {
        const ownKill = r.death && ((r.death.cause === 'mafia' && r.team === 'maf') ||
          r.death.killer === r.pid || r.death.by === r.pid || (['maniac', 'stalker'].includes(r.death.cause) && r.role === r.death.cause));
        if (r.death && r.death.when === 'Н1' && !ownKill) add(r.pid, 'first_blood');
        if (withFouls && r.death && r.death.cause === 'fouls') add(r.pid, 'red_card');
        if (withFouls && r.fouls === 0 && r.daysAlive >= 3) add(r.pid, 'clean_game');
        if (r.nomMade >= 4) add(r.pid, 'active');
        // награды за выставления — только по дням, когда выставляли (не при голосовании за всех)
        if (r.nomMade === 0 && r.nomDays >= 4) add(r.pid, 'quiet');
        if (r.alive && r.noms === 0 && r.nomDays > 0) add(r.pid, 'invisible');
        if (r.alive && r.noms >= 3) add(r.pid, 'charmed');
        if (r.role === 'don' && r.alive && wonBy(res.winner, 'maf')) add(r.pid, 'godfather');
        if (r.team === 'maf' && wonBy(res.winner, 'maf') && r.alive && r.noms === 0 && r.nomDays > 0) add(r.pid, 'above_suspicion');
        if (r.team === 'third' && wonBy(res.winner, 'third')) add(r.pid, 'lone_wolf');
      }
      if (wonBy(res.winner, 'maf') && rows.filter(r => r.team === 'maf').every(r => r.alive)) rows.filter(r => r.team === 'maf').forEach(r => add(r.pid, 'quiet_family'));
      const civAlive = rows.filter(r => r.team === 'civ' && r.alive);
      if (wonBy(res.winner, 'civ') && civAlive.length === 1) add(civAlive[0].pid, 'lone_warrior');
      const mafIds = rows.filter(r => r.team === 'maf').map(r => r.pid);
      const sher = rows.find(r => r.role === 'sheriff');
      if (sher && mafIds.length >= 3 && mafIds.every(m => comp.sheriffChecks.some(c => c.t === m))) add(sher.pid, 'recon');
      const role = pid => (game.players.find(p => p.pid === pid) || {}).role;
      const sc2 = comp.sheriffChecks;
      if (sc2.length) {
        const found = new Set(sc2.filter(c => teamOf(role(c.t)) === 'maf').map(c => c.t));
        if (found.size >= 2) add(sc2[0].by, 'eagle_eye');
        if (role(sc2[0].t) === 'don') add(sc2[0].by, 'direct_hit');
      }
      if (comp.donChecks.length && comp.donChecks[0].res === 'sheriff') add(comp.donChecks[0].by, 'tip_off');
      for (const v of comp.mafShotMaf) { if (wonBy(res.winner, 'maf')) awards.push({ pid: v, key: 'brilliant', why: 'своя мафия убила ночью, и мафия победила' }); else if (res.winner) add(v, 'victim'); }
      // награды от ведущего: хранятся в партии, действуют, только пока у игрока подходящая роль
      // награды от ведущего: любая награда любому игроку партии; уже полученная по условию второй раз не засчитывается
      for (const [pid, keys] of Object.entries(game.manualAwards || {})) for (const k of keys)
        if (AWARDS[k] && !AWARDS[k].title && game.players.some(p => p.pid === pid) && !awards.some(a => a.pid === pid && a.key === k)) add(pid, k);
      for (const [k, victims] of Object.entries(comp.thirdKills)) {
        if (victims.length >= 3) add(k, 'serial');
        if (victims.length >= 2 && victims.every(v => role(v) !== 'civ')) add(k, 'vip_only');
        if (victims.length >= 2 && victims.every(v => role(v) === 'civ')) add(k, 'ripper');
      }
      awards = awards.filter(a => a.pid != null && game.players.some(p => p.pid === a.pid));
    }
    return { rows, awards, counts, comp, withFouls, result:res, clownVote:!!clownVote };
  }
  const round2 = x => Math.round(x * 100) / 100;

  /* ---------- Вечер ---------- */
  const settingsFor = settings => typeof settings === 'function' ? settings : () => settings;
  function eveningStats(games, settings) {
    const sf = settingsFor(settings);
    const done = games.filter(g => g.status === 'finished');
    const valid = done.filter(g => !(g.result && g.result.emergency));
    const pl = {};
    const foulRemoved = new Set();
    for (const g of games.filter(g => g.status === 'running' && foulsOn(g))) {
      const deaths = compute(g, sf(g)).S.deaths;
      for (const [pid, death] of Object.entries(deaths)) if (death.cause === 'fouls') foulRemoved.add(pid);
    }
    const get = pid => pl[pid] || (pl[pid] = { pid, games: 0, roles: [], wins: 0, deaths: 0, survived: 0, pts: 0, noms: 0, expelled: 0, nightDeaths: 0, fouls: 0, foulGames: 0, nomGames: 0, nomMade: 0, nomPlayed: 0, teams: new Set(), awards: {}, titles: [] });
    const results = [];
    for (const g of done) {
      const R = gameResults(g, sf(g));
      results.push({ game: g, R });
      const emergency = g.result && g.result.emergency;
      for (const r of R.rows) {
        const x = get(r.pid);
        if (R.withFouls && r.death && r.death.cause === 'fouls') foulRemoved.add(r.pid);
        if (emergency) { x.emergencyGames = (x.emergencyGames || 0) + 1; continue; }
        x.games++; x.roles.push(r.role); if (r.win) x.wins++;
        if (R.withFouls && R.comp.S.nearRemoval[r.pid]) x.nearRemovalGames = (x.nearRemovalGames || 0) + 1;
        if (r.alive) x.survived++; else x.deaths++;
        x.pts = round2(x.pts + r.pts); x.noms += r.noms; if (r.noms) x.nomGames++; x.nomMade += r.nomMade; if (r.nomDays) x.nomPlayed++; x.teams.add(r.team); x.expelled += r.expelled; x.fouls += r.fouls; if (R.withFouls) x.foulGames++;
        if (r.death && NIGHT_CAUSES.includes(r.death.cause)) x.nightDeaths++;
      }
      if (!emergency) for (const a of R.awards) { const x = get(a.pid); x.awards[a.key] = (x.awards[a.key] || 0) + 1; }
    }
    const list = Object.values(pl).filter(x => x.games > 0);
    // титул — лучшим среди тех, кто прошёл порог
    const title = (key, f, min, ok) => {
      const pool = list.filter(x => f(x) >= min && (!ok || ok(x))); if (!pool.length) return;
      const max = Math.max(...pool.map(f));
      pool.filter(x => f(x) === max).forEach(x => x.titles.push(key));
    };
    title('king', x => x.pts, 0.0001);
    title('survivor', x => x.survived, 3);
    title('lightning_rod', x => x.noms, 6, x => x.nomGames >= 3);
    title('suspicious', x => x.expelled, 3);
    title('marked', x => x.nightDeaths, 3);
    for (const x of list) {
      if (x.games >= 4) {
        if ([...x.teams].every(t => t === 'maf' || t === 'third')) x.titles.push('bad_guy');
        if ([...x.teams].every(t => t === 'civ')) x.titles.push('trustworthy');
        if (x.roles.every(r => r === 'civ')) {
          x.titles.push('ordinary');
          if (x.wins * 100 > x.games * 65) x.titles.push('self_made');
        }
      }
      if (x.nearRemovalGames >= 3 && !foulRemoved.has(x.pid)) x.titles.push('extremal');
      if (x.games >= 4 && x.wins === x.games && x.survived * 2 >= x.games) x.titles.push('invincible');
      if (x.games >= 4 && x.wins === 0) x.titles.push('cursed');
      if (['civ', 'maf', 'third'].every(t => x.teams.has(t))) x.titles.push('chameleon');
      if (x.nomPlayed >= 4 && x.nomMade >= 3 * x.nomPlayed) x.titles.push('activist');
      if (x.nomPlayed >= 3 && x.nomMade === 0) x.titles.push('silent');
      x.teams = [...x.teams];
    }
    const total = valid.length, totalF = valid.filter(foulsOn).length;
    if (totalF >= 3) for (const x of list) if (x.foulGames >= totalF - 1 && x.fouls === 0) { x.titles.push('clean_evening'); delete x.awards.clean_game; }
    const relOf = relations(results);
    list.forEach(x => { x.rel = relOf(x.pid); });
    const wins = { civ: 0, maf: 0, third: 0, none: 0 };
    // при совместной победе засчитывается каждой из двух команд
    for (const g of valid) { const w=results.find(x=>x.game===g).R.result.winner; const ts=winTeams(w); if(!ts.length) wins.none=(wins.none||0)+1; for(const t of ts) wins[t]=(wins[t]||0)+1; }
    list.sort((a, b) => b.pts - a.pts || b.wins - a.wins || b.games - a.games);
    return { players: list, all: pl, total, totalAll: done.length, wins, results };
  }
  // Выставления за вечер: кто кого выставлял, сколько раз и в скольких партиях.
  // Из них — Прокурор (чаще всех выставлял игрока), Главный подозреваемый (его игрок выставлял чаще всех)
  // и Злейший враг, если это один и тот же человек. Самовыставление не считается, аварийные партии тоже.
  const REL_MIN = { n: 5, games: 3 };
  function relations(results) {
    const m = {};
    for (const { game: g, R } of results) {
      if (g.result && g.result.emergency) continue;
      for (const ph of R.comp.phases) for (const [t, by] of Object.entries(ph.nomBy || {})) {
        if (by == null || by === t) continue;
        const row = m[by] = m[by] || {};
        const c = row[t] = row[t] || { n: 0, games: new Set() };
        c.n++; c.games.add(g.id);
      }
    }
    // лидер среди прошедших порог; при полном равенстве лидера нет
    const top = cells => {
      const ok = cells.filter(([, c]) => c.n >= REL_MIN.n && c.games.size >= REL_MIN.games)
        .sort((a, b) => b[1].n - a[1].n || b[1].games.size - a[1].games.size);
      if (!ok.length || (ok[1] && ok[1][1].n === ok[0][1].n && ok[1][1].games.size === ok[0][1].games.size)) return null;
      return { pid: ok[0][0], n: ok[0][1].n, games: ok[0][1].games.size };
    };
    return pid => {
      const prosecutor = top(Object.keys(m).filter(by => m[by][pid]).map(by => [by, m[by][pid]]));
      const suspect = top(Object.entries(m[pid] || {}));
      if (prosecutor && suspect && prosecutor.pid === suspect.pid) return { nemesis: { pid: prosecutor.pid, by: prosecutor.n, at: suspect.n } };
      return Object.assign({}, prosecutor && { prosecutor }, suspect && { suspect });
    };
  }

  // «Код MXTA»: итог всех партий игрока совпал с шифром 13-9-8-19-20-1
  const mxtaHit = t => !!t && t.games === 13 && t.wins === 9 && t.survived === 8 && t.noms === 19 && t.made === 20 && t.maniac === 1;
  const COLLECTOR_ROLES = 11;
  const LOG_KEEP = 5;
  // Статистика за всё время или за период: складывается из вечеров, аварийные партии не считаются.
  // include — начало периода (время) или функция отбора вечеров. Все вечера всё равно проходятся по порядку,
  // чтобы «Код MXTA» считался по итогам всей истории, а не только выбранного периода.
  // awardLog[награда] = { first, last } — где награда получена: { e: вечер, n: номер партии } (у титулов только вечер)
  function lifetimeStats(evenings, settings, include) {
    const inc = typeof include === 'function' ? include : ev => !include || (ev.created || 0) >= include;
    const pl = {};
    const get = pid => pl[pid] || (pl[pid] = { pid, games: 0, wins: 0, pts: 0, survived: 0, deaths: 0, noms: 0, made: 0, expelled: 0, nightDeaths: 0, firstNight: 0, fouls: 0, foulGames: 0, removed: 0,
      evenings: 0, roles: {}, teams: { civ: { games: 0, wins: 0 }, maf: { games: 0, wins: 0 }, third: { games: 0, wins: 0 } }, awards: {}, titles: {}, awardLog: {}, best: { n: 0, pts: 0, hits: 0 }, lastPlayed: 0 });
    const note = (y, key, at) => { const l = y.awardLog[key] || (y.awardLog[key] = { first: at, last: [] }); l.last.unshift(at); if (l.last.length > LOG_KEEP) l.last.pop(); };
    const tot = {};
    const ordered = evenings.slice().sort((a, b) => (a.created || 0) - (b.created || 0));
    for (const ev of ordered) {
      const on = inc(ev);
      const E = eveningStats(ev.games, settings);
      for (const { game: g, R } of E.results) {
        if (g.result && g.result.emergency) continue;
        for (const r of R.rows) {
          const t = tot[r.pid] || (tot[r.pid] = { games: 0, wins: 0, survived: 0, noms: 0, made: 0, maniac: 0, roles: new Set(), collector: false });
          t.games++; if (r.win) t.wins++; if (r.alive) t.survived++; t.noms += r.noms; t.made += r.nomMade; if (r.role === 'maniac') t.maniac++; t.roles.add(r.role);
        }
      }
      // вехи по всей истории — отмечаются в тот вечер, когда случились, даже если он вне периода
      const extra = {};
      for (const x of E.players) {
        const t = tot[x.pid], e = extra[x.pid] = [];
        if (mxtaHit(t)) e.push(MX);
        if (t && !t.collector && t.roles.size >= COLLECTOR_ROLES) { t.collector = true; e.push('collector'); }
      }
      if (!on) continue;
      for (const x of E.players) {
        const y = get(x.pid); y.evenings++;
        const titles = [...extra[x.pid], ...x.titles];
        titles.forEach(t => { y.titles[t] = (y.titles[t] || 0) + 1; note(y, t, { e: ev.id }); });
      }
      for (const { game: g, R } of E.results) {
        if (g.result && g.result.emergency) continue;
        for (const r of R.rows) {
          const y = get(r.pid);
          y.games++; if (r.win) y.wins++; y.pts = round2(y.pts + r.pts);
          if (r.alive) y.survived++; else y.deaths++;
          y.noms += r.noms; y.made += r.nomMade; y.expelled += r.expelled; y.fouls += r.fouls; if (R.withFouls) y.foulGames++; if (r.removed) y.removed++;
          if (r.death && NIGHT_CAUSES.includes(r.death.cause)) { y.nightDeaths++; if (r.death.when === 'Н1') y.firstNight++; }
          const ro = y.roles[r.role] || (y.roles[r.role] = { games: 0, wins: 0 }); ro.games++; if (r.win) ro.wins++;
          const t = y.teams[r.team]; t.games++; if (r.win) t.wins++;
          const b = r.autoItems.find(a => a.key === 'best'); if (b) { y.best.n++; y.best.pts = round2(y.best.pts + b.v); y.best.hits += b.hits || 0; }
          y.votes = (y.votes || 0) + r.votes; y.checked = (y.checked || 0) + r.checked;
          y.lastPlayed = Math.max(y.lastPlayed, g.created || 0);
        }
        for (const a of R.awards) { const y = get(a.pid); y.awards[a.key] = (y.awards[a.key] || 0) + 1; note(y, a.key, Object.assign({ e: ev.id, n: g.num }, a.why && { w: a.why })); }
      }
    }
    const list = Object.values(pl).filter(x => x.games > 0);
    list.forEach(x => { x.avg = round2(x.pts / x.games); x.winRate = x.wins / x.games; });
    return list;
  }
  // Итог периода (календарного месяца): сколько вечеров и партий, сколько побед у каждой стороны, кто сколько набрал и лучшие.
  // include — отбор вечеров; аварийные партии в победы и очки не идут, но считаются отдельно
  // of — «месяца», «сезона»: подставляется в название номинации («Король сезона»)
  function periodStats(evenings, settings, include, of) {
    const out = { evenings: 0, total: 0, totalAll: 0, wins: { civ: 0, maf: 0, third: 0, none: 0 } };
    for (const ev of evenings) {
      if (!include(ev)) continue;
      const E = eveningStats(ev.games, settings); if (!E.totalAll) continue;
      out.evenings++; out.total += E.total; out.totalAll += E.totalAll;
      for (const k of Object.keys(out.wins)) out.wins[k] += E.wins[k] || 0;
    }
    out.players = lifetimeStats(evenings, settings, include);
    out.best = periodBest(out.players, of);
    return out;
  }
  // Лучшие за период. Номинацию получает настоящий лидер по показателю, без перераздачи, —
  // поэтому подпись честная: «больше всех», «самый высокий», а не «3-й с конца».
  // Доли (процент побед, выживаемость) — среди сыгравших не меньше PERIOD_MIN партий: две удачные партии не делают лучшим за месяц
  const PERIOD_MIN = 5;
  const PERIOD_BEST = [
    { key: 'king', name: 'Король {p}', text: 'Больше всех очков', of: x => x.pts, fmt: 'pts' },
    { key: 'trustworthy', name: 'Завсегдатай', text: 'Больше всех партий', of: x => x.games, fmt: 'int' },
    { key: 'invincible', name: 'Непобедимый', text: 'Самый высокий процент побед', of: x => x.winRate, fmt: 'pct', rate: true },
    { key: 'cursed', name: 'Проклятый', text: 'Самый низкий процент побед', of: x => x.winRate, fmt: 'pct', rate: true, dir: 'min', bad: true },
    { key: 'survivor', name: 'Выживший', text: 'Чаще всех доживал до конца партии', of: x => x.survived / x.games, fmt: 'pct', rate: true },
    { key: 'godfather', name: 'Крёстный отец', text: 'Больше всех побед за мафию', of: x => x.teams.maf.wins, fmt: 'int', team: 'maf' },
    { key: 'guardian_angel', name: 'Защитник города', text: 'Больше всех побед за мирных', of: x => x.teams.civ.wins, fmt: 'int', team: 'civ' },
    { key: 'lone_wolf', name: 'Одинокий волк', text: 'Больше всех побед за третью сторону', of: x => x.teams.third.wins, fmt: 'int', team: 'third' },
    { key: 'brilliant', name: 'Лучший ход', text: 'Больше всех очков за лучший ход', of: x => x.best.pts, fmt: 'pts' },
    { key: 'activist', name: 'Активист', text: 'Больше всех выставлял других', of: x => x.made, fmt: 'int' },
    { key: 'lightning_rod', name: 'Громоотвод', text: 'Больше всех раз выставлен на голосование', of: x => x.noms, fmt: 'int', bad: true },
    { key: 'suspicious', name: 'Подозрительный', text: 'Больше всех раз изгнан голосованием', of: x => x.expelled, fmt: 'int', bad: true },
    { key: 'marked', name: 'Меченый', text: 'Больше всех раз убит ночью', of: x => x.nightDeaths, fmt: 'int', bad: true },
    { key: 'red_card', name: 'Нарушитель', text: 'Больше всех фолов', of: x => x.fouls, fmt: 'int', bad: true },
  ];
  const MAX_LEADERS = 3;
  function periodBest(players, of) {
    const out = [];
    for (const b of PERIOD_BEST) {
      const pool = players.filter(x => !b.rate || x.games >= PERIOD_MIN); if (!pool.length) continue;
      const sign = b.dir === 'min' ? -1 : 1, v = x => Math.round(sign * b.of(x) * 1e6);
      const top = Math.max(...pool.map(v));
      if (b.dir !== 'min' && top <= 0) continue;
      let lead = pool.filter(x => v(x) === top);
      // при равенстве по сумме выше тот, кто сыграл меньше партий (добился того же быстрее), по доле — кто больше (надёжнее)
      const g = Math[b.rate ? 'max' : 'min'](...lead.map(x => x.games)); lead = lead.filter(x => x.games === g);
      // если вровень слишком многие, никто не выделился — номинации нет
      if (lead.length > MAX_LEADERS) continue;
      out.push({ key: b.key, name: b.name.replace('{p}', of || 'месяца'), text: b.text, fmt: b.fmt, bad: !!b.bad, team: b.team || null, value: b.of(lead[0]), pids: lead.map(x => x.pid) });
    }
    return out;
  }
  // Итог за всё время (до момента upTo) — для скрытой награды
  function lifetime(games, settings, pid, upTo, results) {
    const t = { games: 0, wins: 0, survived: 0, noms: 0, made: 0, maniac: 0, roles: new Set() };
    for (const g of games) {
      if (g.status !== 'finished' || (g.result && g.result.emergency) || (upTo && (g.created || 0) > upTo)) continue;
      if (!g.players.some(p => p.pid === pid)) continue;
      let R = results && results.get(g);
      if (!R) { R = gameResults(g, settingsFor(settings)(g)); if(results)results.set(g,R); }
      const r = R.rows.find(x => x.pid === pid);
      t.games++; if (r.win) t.wins++; if (r.alive) t.survived++; t.noms += r.noms; t.made += r.nomMade; if (r.role === 'maniac') t.maniac++; t.roles.add(r.role);
    }
    t.mxta = mxtaHit(t);
    return t;
  }

  /* ---------- Игра без ведущего ---------- */
  // Состав партии: { роль: сколько }, остальные места — мирные жители. Возвращает роли по числу мест или null, если ролей больше, чем мест
  function compRoles(comp, n) {
    const out = [];
    for (const r of ROLE_ORDER) if (r !== 'civ') for (let i = 0; i < ((comp || {})[r] || 0); i++) out.push(r);
    if (out.length > n) return null;
    while (out.length < n) out.push('civ');
    return out;
  }
  // Сошлись ли роли, которые игроки ввели с карт, с объявленным составом
  function compMatches(roles, comp) {
    const want = compRoles(comp, roles.length);
    return !!want && JSON.stringify(roles.slice().sort()) === JSON.stringify(want.sort());
  }
  // Случайная раздача по составу
  function dealRoles(pids, comp, rnd = Math.random) {
    const roles = compRoles(comp, pids.length); if (!roles) return null;
    for (let i = roles.length - 1; i > 0; i--) { const j = Math.floor(rnd() * (i + 1)); [roles[i], roles[j]] = [roles[j], roles[i]]; }
    return Object.fromEntries(pids.map((p, i) => [p, roles[i]]));
  }
  // Что игрок делает этой ночью: свои шаги (если шаг называют и игрок его исполнитель) и, если он из мафии, выбор цели
  function autoTasks(game, pid, alive, n, st) {
    const me = game.players.find(p => p.pid === pid);
    if (!me || !n || !alive.has(pid)) return { steps: [], maf: false };
    const steps = st.order.filter(s => s !== 'mafia' && !st.call.off.includes(s)).filter(s => { const inf = stepInfo(game, s, alive, n, st); return inf.status === 'active' && inf.holders.some(h => h.pid === pid); });
    return { steps, maf: teamOf(me.role) === 'maf' };
  }
  // Как спрашивать шаг: одна цель, две цели (Журналист) или «отравить / противоядие» (Химик, Алхимик)
  const autoKind = (stepId, role) => (stepId === 'checker' && role === 'journalist' ? 'two' : POISON_ROLES.includes(role) ? 'mode' : 'one');
  // Цель мафии: последнее слово за Доном; без его выбора — общий выбор остальных (воздержавшиеся не мешают);
  // если выборы расходятся или никто не выбрал — выстрела нет
  function mafiaPick(game, intents, alive) {
    const team = game.players.filter(p => alive.has(p.pid) && teamOf(p.role) === 'maf');
    const pick = p => ((intents || {})[p.pid] || {}).maf || null;
    const don = team.find(p => p.role === 'don');
    if (don && pick(don)) return pick(don);
    const picks = [...new Set(team.map(pick).filter(Boolean))];
    return picks.length === 1 ? picks[0] : null;
  }
  // Ночные действия для расчёта из выборов игроков. Кто не выбрал — пропустил ход
  function autoActions(game, intents, alive, n, st) {
    const A = {};
    for (const p of game.players) for (const s of autoTasks(game, p.pid, alive, n, st).steps) {
      const x = (((intents || {})[p.pid] || {}).steps || {})[s];
      A[s] = x && x.t ? Object.assign({ t: x.t }, x.t2 ? { t2: x.t2 } : null, x.mode === 'antidote' ? { mode: 'antidote' } : null) : { skip: true };
    }
    if (game.players.some(p => alive.has(p.pid) && teamOf(p.role) === 'maf')) { const t = mafiaPick(game, intents, alive); A.mafia = t ? { t } : { skip: true }; }
    return A;
  }

  const api = { ROLES, ROLE_ORDER, EXCLUSIVE, TEAMS, STEPS, DEFAULT_ORDER, CAUSES, NIGHT_CAUSES, REMOVAL, AWARDS, AWARD_ICON, AUTO_LABEL, POISON_ROLES,
    DEFAULT_SETTINGS, ROLE_SETS, mergeSettings, teamOf, realStepTitle, calledSteps, absentRoles, stepInfo, resolveNight, speakOrder, voteCalc, voteStyle, compute, endCheck,
    gameResults, eveningStats, lifetimeStats, periodStats, periodBest, PERIOD_BEST, PERIOD_MIN, leadersOf, MODES, bestMoveInfo, bestMoveScore, lifetime, look, sheriffLook, effectiveResult, REL_MIN, foulsOn, modeStepTitle, modeSteps, exclusiveGroups, dayOpener, COLLECTOR_ROLES, wonBy, winTeams, WIN_PAIRS,
    compRoles, compMatches, dealRoles, autoTasks, autoKind, mafiaPick, autoActions };
  if (typeof module !== 'undefined' && module.exports) module.exports = api; else root.L = api;
})(this);
