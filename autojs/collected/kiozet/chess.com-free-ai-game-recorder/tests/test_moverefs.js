// Move references in AI text: tokenizer, game/variation resolution, safe rendering. chess.js is ESM -> async IIFE.
const assert = require('assert');
const path = require('path');
const ext = path.join(__dirname, '..', 'extension');
const A = require(ext + '/lib/analysis.js'), M = require(ext + '/lib/moverefs.js');

const GAME = '1. e4 e5 2. Nf3 Nc6 3. Bc4 Bc5 4. c3 Nf6 5. d3 d6 6. O-O a6 7. Bb3 Ba7 8. Re1 O-O 9. Nbd2 Re8 10. Nf1 h6 11. Ng3 Be6 12. Bxe6 Rxe6 13. h3 Qd7 14. Nh2 Rae8 15. Qf3 Bb8 16. Nhf1 Qe7 17. Ne3 Nd7 18. Nef5 Qf8 19. Nh4 Nc5 20. Qg4 Nxd3 21. Re3 Nxc1 22. Rxc1 Ne7 23. Ngf5 Nxf5 24. Nxf5 Kh7 25. Rd1 Ba7 26. Nxd6 Rxd6 27. Rxd6 Qxd6 28. Qf3 Qd2 29. Re2 Qd1+ 30. Re1 Qxf3 31. gxf3 Rd8 32. Kg2 Rd2 33. Rf1 Rxb2';

(async () => {
  const { Chess } = await import(ext + '/vendor/chess.js');
  const g0 = new Chess();
  const sans = GAME.replace(/\d+\./g, ' ').split(/\s+/).filter(Boolean).map((m) => g0.move(m).san);
  assert.strictEqual(sans.length, 66);
  const find = (text, opts) => M.findMoveRefs(text, sans, Chess, opts);
  const byText = (refs) => Object.fromEntries(refs.map((r) => [r.text, r]));

  // ----- numbered refs: shapes, annotations, spacing -----
  {
    const r = byText(find('Ход 20.Qg4? плох, лучше 20... Nxe4! или 20…Nxe4, а 12. Bxe6+ и 33.Rf1#, 6.O-O 6.0-0 6...a6?! 9.Nbd2'));
    assert.deepStrictEqual([r['20.Qg4?'].kind, r['20.Qg4?'].ply], ['game', 39]);
    assert.strictEqual(r['12. Bxe6+'].kind, 'game'); assert.strictEqual(r['12. Bxe6+'].ply, 23);
    assert.strictEqual(r['6.O-O'].ply, 11); assert.strictEqual(r['6.0-0'].kind, 'game');
    assert.deepStrictEqual([r['6...a6?!'].kind, r['6...a6?!'].ply], ['game', 12]);
    assert.strictEqual(r['9.Nbd2'].kind, 'game');
    // deviating moves: 20...Nxe4 is not the game move (20...Nxd3) -> variation from the position before ply 40
    const v = r['20... Nxe4!'];
    assert.strictEqual(v.kind, 'var'); assert.strictEqual(v.ply, 40);
    assert.strictEqual(v.variation.startPly, 39); assert.deepStrictEqual(v.variation.sans, ['Nxe4']); assert.strictEqual(v.step, 1);
    assert.strictEqual(r['20…Nxe4'].kind, 'var');
    // 33.Rf1 is ply 65 and its suffix '#' is parsed even though not a mate; game compare ignores marks
    assert.strictEqual(r['33.Rf1#'].kind, 'game');
  }

  // ----- the sample shapes from the feedback -----
  {
    const text = 'Ты проиграл на 33-м ходу. На 7-м ходу ты пропустил выигрыш фигуры (7...d5!), а на 8-м отдал пешку (8...Qe7?). '
      + 'Затем ты грамотно вернул материал (12...Rxe6! и 13.h3) ... Критический момент — 24...Qc3?? После него у белых был мат в один ход 25.Qf7# ... '
      + 'ходы 29.Re2 и 30...Qxf3 стоили. Финал: 29.Re2 Qd1+ 30.Re1 Qd2 31.Rf1 Rd8.';
    const refs = find(text, { userColor: 'black' });
    const r = byText(refs);
    // words
    assert.deepStrictEqual([r['На 7-м ходу'].kind, r['На 7-м ходу'].ply, r['На 7-м ходу'].plain], ['game', 14, true]); // "ты" -> user's (black) ply
    assert.strictEqual(refs[0].text, 'на 33-м ходу'.replace('на', 'на'));
    // variations: 7...d5 (game: 7...Ba7), 8...Qe7 (game: 8...O-O)
    assert.deepStrictEqual([r['7...d5!'].kind, r['7...d5!'].ply, r['7...d5!'].variation.startPly, r['7...d5!'].variation.sans], ['var', 14, 13, ['d5']]);
    assert.deepStrictEqual([r['8...Qe7?'].kind, r['8...Qe7?'].variation.startPly], ['var', 15]);
    // matches
    assert.deepStrictEqual([r['12...Rxe6!'].kind, r['12...Rxe6!'].ply], ['game', 24]);
    assert.deepStrictEqual([r['13.h3'].kind, r['13.h3'].ply], ['game', 25]);
    // illegal moves: no link
    assert.strictEqual(r['24...Qc3??'].kind, 'none');
    assert.strictEqual(r['25.Qf7#'].kind, 'none');
    // a run that follows the game, then deviates: 30...Qd2 is not the game move
    const run = refs.filter((x) => /^(29\.Re2|Qd1\+|30\.Re1|Qd2|31\.Rf1|Rd8)$/.test(x.text) && x.start > text.indexOf('Финал'));
    assert.deepStrictEqual(run.map((x) => [x.text, x.kind, x.ply]), [['29.Re2', 'game', 57], ['Qd1+', 'game', 58], ['30.Re1', 'game', 59], ['Qd2', 'var', 60], ['31.Rf1', 'var', 61], ['Rd8', 'var', 62]]);
    const v = run[3].variation;
    assert.strictEqual(v.startPly, 59);
    assert.strictEqual(v.sans[0], 'Qd2');
    assert.deepStrictEqual(run.slice(3).map((x) => x.step), [1, 2, 3]);
    assert(run.slice(3).every((x) => x.variation === v));
    assert.strictEqual(v.startFen, new Chess(sans.slice(0, 59).reduce((c, s) => (c.move(s), c), new Chess()).fen()).fen());
    // overlap: word refs never overlap move tokens
    for (let i = 1; i < refs.length; i++) assert(refs[i].start >= refs[i - 1].end, 'overlap at ' + i);
  }

  // ----- truncation of a variation run at the first illegal move -----
  {
    const refs = find('1.e4 e5 2.Nf3 Nc6 3.Bb5 a6 4.Bxd7+ Kxd7 5.Qh9 Nf6'); // 3.Bb5 deviates (game 3.Bc4); 4.Bxd7+ is illegal? (Bb5 x d7 with pawn d7 present)
    const kinds = refs.map((r) => r.kind);
    assert.deepStrictEqual(kinds.slice(0, 4), ['game', 'game', 'game', 'game']);
    assert.strictEqual(refs[4].kind, 'var'); assert.strictEqual(refs[4].variation.startPly, 4);
    assert.strictEqual(refs[4].variation.sans[0], 'Bb5');
    const lastVar = refs.filter((r) => r.kind === 'var').length;
    assert(refs.slice(4).every((r, i) => (i < lastVar ? r.kind === 'var' : r.kind === 'none')), 'var tokens first, then none');
    assert.strictEqual(refs[refs.length - 1].kind, 'none');
  }

  // ----- mate and promotion shapes -----
  {
    const fool = ['f3', 'e5', 'g4', 'Qh4#'];
    const all = M.findMoveRefs('1.f3 e5 2.g4 Qh4#', fool, Chess);
    assert.deepStrictEqual(all.map((r) => [r.kind, r.ply]), [['game', 1], ['game', 2], ['game', 3], ['game', 4]]);
    const dev = M.findMoveRefs('2.g3 Qh4 3.Bg2', ['f3', 'e5'], Chess);
    assert.deepStrictEqual(dev.map((r) => [r.kind, r.ply, r.step]), [['var', 3, 1], ['var', 4, 2], ['var', 5, 3]]);
    assert.strictEqual(dev[0].variation.startPly, 2);
  }

  // ----- Russian piece letters -----
  {
    const r = find('2.Кf3 (Cyrillic К), 28...Фd2, 27.Лxd6, 12.Сxe6, 32.Крg2, 17.Кe3 Nd7');
    assert.deepStrictEqual(r.map((x) => [x.kind, x.ply]), [['game', 3], ['game', 56], ['game', 53], ['game', 23], ['game', 63], ['game', 33], ['game', 34]]);
    assert.strictEqual(M.normSan('Кр'.concat('g2+')), 'Kg2'); assert.strictEqual(M.normSan('Фd2?!'), 'Qd2'); assert.strictEqual(M.normSan('0-0-0'), 'O-O-O');
  }

  // ----- plain-word references -----
  {
    const r = (t, o) => find(t, o).map((x) => [x.kind, x.ply, x.plain === true]);
    assert.deepStrictEqual(r('на 7-м ходу белые'), [['game', 13, true]]);
    assert.deepStrictEqual(r('На 7-м ходу ты', { userColor: 'black' }), [['game', 14, true]]);
    assert.deepStrictEqual(r('На 7-м ходу ты', { userColor: 'white' }), [['game', 13, true]]);
    assert.deepStrictEqual(r('в этот момент, ход 25 был плох'), [['game', 49, true]]);
    assert.deepStrictEqual(r('on move 26 you blundered', { userColor: 'black' }), [['game', 52, true]]);
    assert.deepStrictEqual(r('At move 26 Black blundered', { userColor: 'white' }), [['game', 52, true]]);
    assert.deepStrictEqual(r('move 7 was fine'), [['game', 13, true]]);
    assert.deepStrictEqual(r('на 40-м ходу'), []); // beyond the game
    assert.deepStrictEqual(r('ходить надо 5 раз'), []);
    assert.strictEqual(find('ходы 20...Nxd3! и 21.Re3').length, 2); // "ходы 20" overlaps a token -> no extra word ref
  }

  // ----- false positives -----
  assert.deepStrictEqual(find('Версия 1.2.3, около 3.5 пешек, 2026.11.14 и e4 без номера, Nf3 тоже'), []);

  // ----- sentences -----
  {
    const s = M.splitSentences('Ты сыграл 7. Nf3 и всё. А потом 12...Nxe4. Затем ход 13! Ok\n- пункт два. Конец');
    assert.deepStrictEqual(s.map((x) => x.text), ['Ты сыграл 7. Nf3 и всё.', 'А потом 12...Nxe4.', 'Затем ход 13!', 'Ok', 'пункт два.', 'Конец']);
  }

  assert.deepStrictEqual(M.splitSentences('Критично 20.Qg4? После 20...Nxd3! 21.Re3 Nxc1 ты терял пешку! Дальше всё.').map((x) => x.text),
    ['Критично 20.Qg4?', 'После 20...Nxd3! 21.Re3 Nxc1 ты терял пешку!', 'Дальше всё.']);

  // ----- rendering: XSS-safe, code spans untouched -----
  {
    const labels = { game: 'g"tip', var: 'v', bad: 'b' };
    const opts = { linkRefs: M.makeLinker(M.makeRefFinder(sans, Chess, { userColor: 'black' }), labels) };
    const html = A.renderMarkdown('<img src=x onerror=alert(1)> **20.Qg4?** <script>x</script> 20...Nxe4! "><b>20.Nxd5</b>\n\n- <i onclick=1>12...Rxe6</i> и `20.Qg4?`\n\n# 33.Rf1# [l](javascript:alert(1))', opts);
    assert(!/<img|<script|<i |<b>|onerror=alert\(1\)>/.test(html.replace(/<button[^>]*>/g, '')), html);
    assert(html.includes('&lt;img src=x onerror=alert(1)&gt;'), html);
    assert(html.includes('<strong><button type="button" class="mvref" data-kind="game" data-ply="39" title="g&quot;tip">20.Qg4?</button></strong>'), html);
    assert(html.includes('class="mvref var" data-kind="var" data-ply="40" data-step="1" data-var-id="39|Nxe4"'), html);
    assert(html.includes('<code>20.Qg4?</code>'), 'code span untouched');
    assert.strictEqual((html.match(/<button/g) || []).length, 4, html); // 20.Qg4?, 20...Nxe4!, 12...Rxe6, 33.Rf1#
    assert.strictEqual((html.match(/class="mvref bad"/g) || []).length, 1, html); // 20.Nxd5 is illegal
    assert(!html.includes('href="javascript'), html);
    // the numbered token with illegal move is a plain span, never a button
    const bad = A.renderMarkdown('24...Qc3??', opts);
    assert(bad.includes('class="mvref bad"') && !bad.includes('<button'), bad);
    // inline helper and no-opts behaviour unchanged
    assert.strictEqual(A.renderInline('**a** <b>', opts), '<strong>a</strong> &lt;b&gt;');
    assert.strictEqual(A.renderMarkdown('20.Qg4?'), '<p>20.Qg4?</p>');
    // var-id round trip
    assert.deepStrictEqual(M.parseVarId('39|Nxe4 Rxe3+'), { startPly: 39, sans: ['Nxe4', 'Rxe3+'] });
    assert.strictEqual(M.parseVarId('nope'), null);
  }

  // ----- regression: continuation lines across prose, word refs in lists (sanitized real-game shapes) -----
  {
    const g1 = new Chess();
    const s2 = ('e4 e5 Nf3 Nc6 c4 Nb4 d3 d5 Nxe5 dxe4 dxe4 Qxd1+ Kxd1 f6 Ng4 Bxg4+ Ke1 Nc2+ Kd2 Nxa1 c5 Bxc5 Bb5+ c6 Be2 Bxe2 Kxe2 Rd8 Nd2 f5 '
      + 'exf5 Rd7 Rd1 Re7+ Kf3 g5 g4 Nf6 Nc4 h5 Nd6+ Kd7 Bxg5 hxg4+ Kg2 Bxd6 Bxf6 g3 Bxh8 Rh7 Bf6 Rxh2+ Kf3 Rxf2+ Ke3 Nc2+ Kd3 Ke8 Bh4 Bf4 Rc1 Bxc1')
      .split(' ').map((m) => g1.move(m).san);
    assert.strictEqual(s2.length, 62);
    const f2 = (t) => M.findMoveRefs(t, s2, Chess, { userColor: 'white' });
    const row = (t) => f2(t).map((r) => [r.text, r.kind, r.ply]);
    // "8.Nf3: if 8...Bg4, then 9.Be2" is ONE deviating line (not a game link for 8...Bg4)
    const a = f2('Better 8.Nf3: if 8...Bg4, then 9.Be2.');
    assert.deepStrictEqual(a.map((r) => [r.text, r.kind, r.step]), [['8.Nf3', 'var', 1], ['8...Bg4', 'var', 2], ['9.Be2', 'var', 3]]);
    assert.deepStrictEqual(a[0].variation.sans, ['Nf3', 'Bg4', 'Be2']); assert.strictEqual(a[0].variation.startPly, 14);
    // markdown asterisks, parentheses and "after"
    const b = f2('**9.Be2** (after 9...Bxe2+ 10.Kxe2), or 9.f3.');
    assert.deepStrictEqual(b.map((r) => [r.kind, r.step || 0]), [['var', 1], ['var', 2], ['var', 3], ['var', 1]]);
    // "(22...Kc7 23.Nxh8)" continues 22.Nf7+; "..." between moves is a gap too
    const c = f2('- **22.Nf7+!** (22...Kc7 23.Nxh8);\n- 22.Nxb7+');
    assert.deepStrictEqual(c.map((r) => r.kind), ['var', 'var', 'var', 'var']);
    assert.deepStrictEqual(c[0].variation.sans, ['Nf7+', 'Kc7', 'Nxh8']);
    assert.strictEqual(c[3].variation.sans.length, 1);
    const d = f2('**26.hxg3**: after 26...Rxh8 27.Rxa1. Also 26.Be5.');
    assert.deepStrictEqual(d.map((r) => r.kind), ['var', 'var', 'var', 'var']);
    assert.strictEqual(d[2].variation.sans.join(' '), 'hxg3 Rxh8 Rxa1');
    // a sentence break between moves still starts a new run (here: game moves, not a continuation)
    assert.deepStrictEqual(row('Fine 8.Ng4. 8...Bxg4+ was the reply'), [['8.Ng4', 'game', 15], ['8...Bxg4+', 'game', 16]]);
    // game moves stay game moves; the whole chain "21...Bxd6 22.Rxd6" is one variation
    assert.deepStrictEqual(row('Game: 8.Ng4?? Bxg4+ 9.Ke1??').map((x) => x[1]), ['game', 'game', 'game']);
    // illegal in a continuation: no link, others stay
    assert.deepStrictEqual(row('Try 8.Nf3 Bg4 9.Qxh7').map((x) => x[1]), ['var', 'var', 'none']);
    // unnumbered "Bb2xa1" is not a ref
    assert.deepStrictEqual(f2('idea Bb2xa1 later'), []);
    // word refs: "к 6-му ходу", "на 8-м и 9-м ходах", "На 22-м ходу"
    const w = f2('к 6-му ходу, на 8-м и 9-м ходах и На 22-м ходу.');
    assert.deepStrictEqual(w.map((r) => [r.text, r.ply]), [['к 6-му ходу', 11], ['8-м', 15], ['9-м ходах', 17], ['На 22-м ходу', 43]]);
    assert(w.every((r) => r.kind === 'game' && r.plain));
    // ref to ply numbers: 10...Nxa1 is ply 20, 28...Nc2+ is ply 56
    assert.deepStrictEqual(row('с 10...Nxa1 до 28...Nc2+'), [['10...Nxa1', 'game', 20], ['28...Nc2+', 'game', 56]]);
  }

  // ----- prompts ask for every ply and the clickable notation (API prompt and JSON-copy prompt, both languages) -----
  for (const [lang, every] of [['ru', 'КАЖДОГО полухода'], ['en', 'EVERY ply']]) {
    for (const p of [A.structuredSystemPrompt(null, lang), A.buildJsonCopyPrompt(null, { moves: sans }, 'x', lang)]) {
      assert(p.includes(every) && p.includes('N...SAN'), lang);
    }
  }
  const C = require(ext + '/lib/chat.js');
  assert(C.chatSystemPrompt('ru').includes('N...SAN') && C.chatSystemPrompt('en').includes('N...SAN'));

  console.log('moverefs tests OK');
})().catch((e) => { console.error(e); process.exit(1); });
