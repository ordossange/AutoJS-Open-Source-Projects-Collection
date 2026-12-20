const assert = require('assert');
const L = require(require('path').join(__dirname, '..', 'extension', 'lib', 'pgn.js'));
const pgn = `[Event "Live Chess"]
[Site "Chess.com"]
[Date "2024.05.01"]
[White "alice"]
[Black "bob"]
[Result "1-0"]
[TimeControl "600+5"]
[Termination "alice won by checkmate"]

1. e4 {[%clk 0:10:04.9]} 1... e5 {[%clk 0:10:03.8]} 2. Nf3 {[%clk 0:10:03]} 2... Nc6 {[%clk 0:10:00.1]} 3. Bb5 $1 a6 (3... Nf6 4. O-O) 4. Ba4 Nf6 5. O-O Be7 6. Re1 b5 7. Bb3 d6 8. c3 O-O 9. h3 Nb8 10. d4 Nbd7 11. Qxd7+ Nxd7 12. exd5 e8=Q#! 1-0`;
const m = L.parseMoves(pgn);
assert.deepStrictEqual(m.slice(0, 8), ['e4','e5','Nf3','Nc6','Bb5','a6','Ba4','Nf6']);
assert.strictEqual(m.filter(x=>x==='Nf6').length, 1); // вариант 3...Nf6 отброшен
assert(m.includes('O-O') && m.includes('Qxd7+') && m.includes('e8=Q#'));
assert(!m.some(x => /clk|1-0|\d\./.test(x)));
assert.strictEqual(m.length, 24);
assert.strictEqual(L.parseHeaders(pgn).White, 'alice');
assert.strictEqual(L.gameIdFromUrl('https://www.chess.com/game/live/123456789'), '123456789');
assert.strictEqual(L.gameIdFromUrl('https://www.chess.com/game/daily/987654'), '987654');
assert.strictEqual(L.gameIdFromUrl('https://www.chess.com/play/online'), null);
assert.strictEqual(L.normalizeSan('0-0-0'), 'O-O-O');
const rec = L.fromApiGame({ url: 'https://www.chess.com/game/live/123456789', pgn, time_class: 'rapid', time_control: '600+5', end_time: 1714560000,
  white: { username: 'Alice', rating: 1500, result: 'win' }, black: { username: 'bob', rating: 1490, result: 'checkmated' } }, 'alice');
assert.strictEqual(rec.id, '123456789'); assert.strictEqual(rec.result, '1-0'); assert.strictEqual(rec.userColor, 'white');
assert.deepStrictEqual(L.userPerspective(rec, 'bob'), { color: 'black', outcome: 'loss' });
// merge: API побеждает, live-поля сохраняются
const live = { id: '123456789', moves: ['e4','e5','Nf3'], userColor: 'white', source: 'live', result: '', updatedAt: 5 };
const mg = L.mergeRecords(live, Object.assign({}, rec, { userColor: '' }));
assert.strictEqual(mg.source, 'api'); assert.strictEqual(mg.moves.length, m.length); assert.strictEqual(mg.userColor, 'white');
const mg2 = L.mergeRecords(rec, live); assert.strictEqual(mg2.moves.length, m.length);
// buildPgn из ходов
const built = L.buildPgn({ white: 'a', black: 'b', moves: ['e4','e5','Nf3'], result: '1-0', url: 'u' });
assert(built.includes('1. e4 e5 2. Nf3 1-0') && built.includes('[White "a"]'));
assert.deepStrictEqual(L.parseMoves(built), ['e4','e5','Nf3']);
console.log('moves parsed:', m.length, 'ALL OK');
