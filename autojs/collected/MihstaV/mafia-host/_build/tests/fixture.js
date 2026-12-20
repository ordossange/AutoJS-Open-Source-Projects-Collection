window.__fixture = function () {
  const nicks = ['Линда', 'Михста', 'Равиль', 'Арбуз', 'Тони', 'Кеша', 'Боб', 'Ира', 'Саша', 'Длинноникович Константинопольский'];
  const players = {}; const pids = nicks.map((n, i) => { const id = 'p' + i; players[id] = { id, nick: n, photo: null, photoSrc: null, crop: null, favRole: i === 0 ? 'doctor' : null, note: '', created: 1 }; return id; });
  const roles = ['civ', 'civ', 'sheriff', 'mafia', 'don', 'civ', 'doctor', 'civ', 'civ', 'civ'];
  const evenings = {}, games = {}; let n = 0;
  function mk(evId, num, days, winner, rot, extra) {
    const id = 'g' + (++n);
    const ps = pids.map((pid, i) => ({ pid, seat: i + 1, role: (extra && extra.roles && extra.roles[i]) || roles[(i + rot) % roles.length], nick: players[pid].nick }));
    const phases = [{ id: id + 'n0', type: 'night', n: 0, actions: {}, events: [] }];
    days.forEach((noms, i) => {
      const speeches = {}; noms.forEach(([b, t]) => { speeches[pids[b]] = { nom: pids[t] }; });
      phases.push({ id: id + 'd' + i, type: 'day', n: i + 1, speeches, vote: {}, pos: 0, events: [] });
      if (i < days.length - 1) phases.push({ id: id + 'n' + (i + 1), type: 'night', n: i + 1, actions: {}, step: 0, stage: 'report', events: [] });
    });
    games[id] = { id, evening: evId, num, created: 1000 + n, updated: 1000 + n, mode: 'village', status: 'finished', players: ps, phases, bonus: {}, result: { winner, emergency: false, at: 1 } };
    evenings[evId].games.push(id);
  }
  const now = Date.now();
  evenings.e1 = { id: 'e1', title: 'Вечер 12 сентября', created: now - 10 * 864e5, games: [] };
  evenings.e2 = { id: 'e2', title: 'Вечер 26 сентября', created: now - 864e5, games: [] };
  mk('e1', 1, [[[5, 6]], [], []], 'civ', 0); mk('e1', 2, [[[5, 7]], [], []], 'maf', 1);
  for (let k = 1; k <= 4; k++) mk('e2', k, [[[1, 0], [0, 1], [5, 2]], [[1, 0], [0, 1], [5, 2]], []], k % 2 ? 'civ' : 'maf', k);
  return { v: 3, mode: 'village', modes: { village: {}, city: {}, sport: {} }, ui: { secret: true, roleIcons: true, theme: 'classic', custom: { shape: null, font: null } },
    players, evenings, games, curEvening: 'e2', curGame: null };
};
