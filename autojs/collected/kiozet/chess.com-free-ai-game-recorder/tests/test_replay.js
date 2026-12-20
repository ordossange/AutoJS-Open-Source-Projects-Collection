// Structured analysis / chat / validation tests. chess.js is ESM, so the whole file runs inside an async IIFE.
const assert = require('assert');
const path = require('path');
const ext = path.join(__dirname, '..', 'extension');
const L = require(ext + '/lib/pgn.js'), A = require(ext + '/lib/analysis.js'), N = require(ext + '/lib/annotations.js'), C = require(ext + '/lib/chat.js');

// ----- schema conformance -----
const BAD_KEYWORDS = ['minLength', 'maxLength', 'minimum', 'maximum', 'minItems', 'maxItems', 'pattern', '$ref', 'oneOf', 'allOf'];
function walk(schema, where, stats) {
  for (const k of BAD_KEYWORDS) assert(!(k in schema), `${where}: unsupported keyword ${k}`);
  if (schema.type === 'object' || schema.properties) {
    assert.strictEqual(schema.additionalProperties, false, `${where}: additionalProperties must be false`);
    assert.deepStrictEqual([...schema.required].sort(), Object.keys(schema.properties).sort(), `${where}: required must list all properties`);
    stats.objects++;
    for (const [k, v] of Object.entries(schema.properties)) walk(v, `${where}.${k}`, stats);
  }
  if (schema.items) walk(schema.items, where + '[]', stats);
}
for (const [name, sch] of [['ANALYSIS_SCHEMA', A.ANALYSIS_SCHEMA], ['CHAT_SCHEMA', A.CHAT_SCHEMA]]) {
  const st = { objects: 0 };
  walk(sch, name, st);
  assert(st.objects >= 3, name);
}

// ----- JSON fences -----
assert.strictEqual(N.stripFences('```json\n{"a":1}\n```'), '{"a":1}');
assert.strictEqual(N.stripFences('Here you go:\n```\n{"a":1}\n```\nbye'), '{"a":1}');
assert.strictEqual(N.stripFences('  {"a":1}  '), '{"a":1}');
assert.strictEqual(N.stripFences('Sure! {"a":{"b":2}} hope it helps'), '{"a":{"b":2}}');
assert.deepStrictEqual(N.parseJsonText('```JSON\n{"x":[1,2]}\n```'), { x: [1, 2] });
assert.throws(() => N.parseJsonText('not json'));

// ----- requests -----
const S = A.withDefaults({ anthropicKey: 'k', openaiKey: 'o', effort: 'max' }, 'en');
const rq = A.buildAnthropicRequest(S, 'u', { schema: A.ANALYSIS_SCHEMA });
assert.strictEqual(rq.body.output_config.effort, 'max');
assert.deepStrictEqual(rq.body.output_config.format, { type: 'json_schema', schema: A.ANALYSIS_SCHEMA });
assert.strictEqual(rq.body.max_tokens, 64000); assert(rq.body.stream); assert.strictEqual(rq.headers['anthropic-version'], '2026-10-21');
assert.strictEqual(rq.headers['anthropic-dangerous-direct-browser-access'], 'true');
assert(!('format' in A.buildAnthropicRequest(S, 'u').body.output_config)); // legacy path unchanged
const ro = A.buildOpenAIRequest(S, 'u', { schema: A.ANALYSIS_SCHEMA, schemaName: 'chess_analysis' });
assert.deepStrictEqual(ro.body.response_format, { type: 'json_schema', json_schema: { name: 'chess_analysis', strict: true, schema: A.ANALYSIS_SCHEMA } });
assert(/Reply with ONLY a JSON object/.test(A.structuredSystemPrompt(S, 'en')) && /1-based half-moves/.test(A.structuredSystemPrompt(S, 'en')));
assert(/ТОЛЬКО JSON/.test(A.structuredSystemPrompt(S, 'ru')) && A.structuredSystemPrompt({ systemPrompt: 'custom' }, 'en').startsWith('custom'));
const game = { id: '1', white: 'me', black: 'foe', result: '1-0', userColor: 'white', moves: ['e4', 'e5', 'Nf3', 'Nc6', 'Bb5', 'a6'], whiteRating: 1500 };
const sp = A.buildStructuredPrompt(game, 'me', 'en');
assert(sp.includes('ply 1: e4 (white, 1)') && sp.includes('ply 6: a6 (black, 3)') && sp.includes('[White "me"]'));
const jp = A.buildJsonCopyPrompt(S, game, 'me', 'ru');
assert(jp.includes('"additionalProperties": false') && jp.includes('ply 3: Nf3'));

// chat messages: cache_control on the first user message's game-context block
const ctx = { ply: 3, total: 6, label: '2.Nf3', fen: 'rnbqkbnr/pppp1ppp/8/4p3/4P3/5N2/PPPP1PPP/RNBQKB1R b KQkq - 1 2', line: { startFen: 'x w - - 0 5', sans: ['Bb5', 'a6'], idx: 1 } };
const blk = C.buildContextBlock(ctx, 'en');
assert(blk.includes('ply 3 of 6') && blk.includes('FEN: rnbqkbnr') && blk.includes('5.Bb5 a6') && blk.includes('Black') && blk.split('\n').length === 2);
const m1 = C.makeUserMessage({ first: true, game, username: 'me', lang: 'en', analysisData: { summary: 's' }, contextBlock: blk, text: 'why?' });
assert(Array.isArray(m1.content) && m1.content[0].cache_control.type === 'ephemeral' && !m1.content[1].cache_control);
assert(m1.content[0].text.includes('{"summary":"s"}') && m1.content[1].text.endsWith('why?') && m1.displayText === 'why?');
const m2 = C.makeUserMessage({ first: false, game, lang: 'en', contextBlock: blk, text: 'and?' });
assert.strictEqual(typeof m2.content, 'string');
const chatReq = A.buildAnthropicRequest(S, null, { system: C.chatSystemPrompt('en'), messages: [{ role: 'user', content: m1.content }], schema: A.CHAT_SCHEMA });
assert(chatReq.body.messages[0].content[0].cache_control && chatReq.body.output_config.format.schema === A.CHAT_SCHEMA && chatReq.body.system === C.chatSystemPrompt('en'));
const chatReqO = A.buildOpenAIRequest(S, null, { system: 'sys', messages: [{ role: 'user', content: m1.content }], schema: A.CHAT_SCHEMA });
assert.strictEqual(typeof chatReqO.body.messages[1].content, 'string'); assert(!JSON.stringify(chatReqO.body).includes('cache_control'));

(async () => {
  const { Chess } = await import(require('url').pathToFileURL(ext + '/vendor/chess.js').href);
  const gm = { moves: game.moves };

  // ----- replay -----
  const rp = N.replayGame(Chess, game.moves);
  assert.strictEqual(rp.moves.length, 6); assert.strictEqual(rp.fens.length, 7); assert.strictEqual(rp.truncatedAt, -1);
  assert.deepStrictEqual([rp.moves[0].from, rp.moves[0].to], ['e2', 'e4']);
  assert.strictEqual(N.replayGame(Chess, ['e4', 'e4']).truncatedAt, 1);

  // ----- validator -----
  const good = {
    summary: 'Ruy Lopez.', opening: { name: 'Ruy Lopez', eco: 'C60', comment: 'Main line.', deviation_ply: null },
    phases: [{ phase: 'opening', from_ply: 1, to_ply: 6, comment: 'Theory.' }],
    moves: [
      { ply: 5, san: 'Bb5', classification: 'book', comment: 'Ruy Lopez.', best_move: null, line: [], arrows: [{ from: 'f1', to: 'b5', color: 'green' }], eval_note: null },
      { ply: 4, san: 'Nf3', classification: 'good', comment: 'Wrong ply, should be fixed to 3.', best_move: 'Bc4', line: ['Bc4', 'Nf6', 'Qxh7'], arrows: [{ from: 'z9', to: 'e4', color: 'red' }], eval_note: '≈ +0.3' },
      { ply: 2, san: 'Qh5', classification: 'blunder', comment: 'Not in the game.', best_move: 'Nf6', line: ['Nf6'], arrows: [], eval_note: null },
    ],
    key_mistakes: [{ ply: 3, explanation: 'x' }, { ply: 99, explanation: 'out of range' }],
    good_moves: [{ ply: 1, explanation: 'y' }], recommendations: ['study'],
  };
  const r = N.processAnalysisAnswer(JSON.stringify(good), gm, Chess);
  assert(r.ok, JSON.stringify(r.errors));
  const mv = r.data.moves;
  assert.deepStrictEqual(mv.map((x) => x.ply), [2, 3, 5]); // sorted by ply
  const fixed = mv.find((x) => x.san === 'Nf3');
  assert.strictEqual(fixed.ply, 3); assert.strictEqual(fixed.fixed_ply, 4);
  assert.deepStrictEqual(fixed.line, ['Bc4', 'Nf6']); assert(fixed.line_truncated); assert.strictEqual(fixed.best_move, 'Bc4');
  assert.deepStrictEqual(fixed.arrows, []); // bad square dropped
  const bad = mv.find((x) => x.san === 'Qh5');
  assert(bad.invalid && bad.best_move_invalid && bad.line.length === 0);
  assert.strictEqual(mv.find((x) => x.san === 'Bb5').arrows.length, 1);
  assert.deepStrictEqual(r.data.key_mistakes.map((x) => x.ply), [3]);
  assert(r.warnings.some((w) => w.code === 'plyFixed') && r.warnings.some((w) => w.code === 'lineTruncated') && r.warnings.some((w) => w.code === 'plyInvalid'));
  // ply in range and san matches: untouched
  assert(!('fixed_ply' in mv.find((x) => x.san === 'Bb5')));
  // best_move canonicalisation + best_move without line
  const r2 = N.processAnalysisAnswer(JSON.stringify(Object.assign({}, good, { moves: [{ ply: 2, san: 'e5', classification: 'best', comment: 'c', best_move: 'Nc6', line: [], arrows: [], eval_note: null }] })), gm, Chess);
  assert.deepStrictEqual(r2.data.moves[0].line, ['Nc6']);
  // illegal best move
  const r3 = N.processAnalysisAnswer(Object.assign({}, good, { moves: [{ ply: 2, san: 'e5', classification: 'best', comment: 'c', best_move: 'Qd7', line: ['Qd7'], arrows: [], eval_note: null }] }), gm, Chess);
  assert(r3.data.moves[0].best_move_invalid && r3.data.moves[0].line_truncated && r3.data.moves[0].line.length === 0);
  // wrong types / missing / bad enum rejected
  assert(!N.processAnalysisAnswer(Object.assign({}, good, { summary: 5 }), gm, Chess).ok);
  assert(!N.processAnalysisAnswer(Object.assign({}, good, { moves: [Object.assign({}, good.moves[0], { classification: 'meh' })] }), gm, Chess).ok);
  assert(!N.processAnalysisAnswer(Object.assign({}, good, { moves: [Object.assign({}, good.moves[0], { ply: 1.5 })] }), gm, Chess).ok);
  const noRec = Object.assign({}, good); delete noRec.recommendations; delete noRec.opening;
  assert(!N.processAnalysisAnswer(noRec, gm, Chess).ok); // opening is an object: not auto-filled
  const noNull = JSON.parse(JSON.stringify(good)); delete noNull.moves[0].eval_note; delete noNull.recommendations;
  assert(N.processAnalysisAnswer(noNull, gm, Chess).ok); // nullable / array gaps are filled for pasted answers
  assert(!N.processAnalysisAnswer('nope', gm, Chess).ok);
  assert(N.processAnalysisAnswer('```json\n' + JSON.stringify(good) + '\n```', gm, Chess).ok);
  assert(N.analysisToMarkdown({ format: 'structured', data: r.data }).includes('Ruy Lopez') && N.analysisToMarkdown({ text: 'old' }) === 'old');

  // ----- chat reply normalisation -----
  const reply = { message: 'Try this', variations: [{ title: 'A', start_fen: rp.fens[2], moves: ['Nf3', 'Nc6', 'Bb5', 'a6', 'Ba4'] }, { title: 'B', start_fen: 'garbage', moves: ['e4'] }], arrows: [{ from: 'e2', to: 'e4', color: 'blue' }, { from: 'e2', to: 'e2', color: 'blue' }] };
  const cr = C.parseChatText('```json\n' + JSON.stringify(reply) + '\n```', Chess);
  assert(cr.ok);
  const [va, vb] = cr.parsed.variations;
  assert.deepStrictEqual(va.moves, ['Nf3', 'Nc6', 'Bb5', 'a6', 'Ba4']); assert(!va.truncated);
  assert(vb.invalid); assert.strictEqual(cr.parsed.arrows.length, 1);
  const cr2 = C.parseChatText(JSON.stringify(Object.assign({}, reply, { variations: [{ title: 'A', start_fen: rp.fens[2], moves: ['Nf3', 'Nc6', 'Qxh7'] }] })), Chess);
  assert(cr2.parsed.variations[0].truncated && cr2.parsed.variations[0].moves.length === 2 && cr2.parsed.variations[0].illegal === 'Qxh7');
  const cr3 = C.parseChatText('just prose', Chess);
  assert(!cr3.ok && cr3.parsed.message === 'just prose');

  // ----- streaming with mock fetch -----
  const enc = new TextEncoder();
  const sse = (text) => [{ type: 'content_block_delta', delta: { type: 'text_delta', text: text.slice(0, 40) } }, { type: 'content_block_delta', delta: { type: 'text_delta', text: text.slice(40) } }, { type: 'message_delta', delta: { stop_reason: 'end_turn' } }]
    .map((o) => `event: ${o.type}\ndata: ${JSON.stringify(o)}\n\n`).join('');
  const mk = (s) => new Response(new ReadableStream({ start(c) { c.enqueue(enc.encode(s)); c.close(); } }), { status: 200 });
  let sent = null, progress = 0;
  const out = await C.runStructuredAnalysis({
    game, username: 'me', settings: { anthropicKey: 'k' }, lang: 'en', Chess, onText: (_, all) => { progress = all.length; },
    fetch: async (u, o) => { sent = JSON.parse(o.body); return mk(sse(JSON.stringify(good))); },
  });
  assert(sent.output_config.format.schema && sent.system.includes('OUTPUT FORMAT') && sent.messages[0].content.includes('ply 1: e4'));
  assert(progress > 100 && out.record.format === 'structured' && out.record.data.moves.length === 3 && out.record.provider === 'anthropic');
  await assert.rejects(C.runStructuredAnalysis({ game, settings: { anthropicKey: 'k' }, lang: 'en', Chess, fetch: async () => mk(sse('{"summary":1}')) }), (e) => e.code === 'invalid');
  let sentChat = null;
  const cres = await C.streamChat({ settings: { openaiKey: 'k' }, provider: 'openai', lang: 'en', messages: [{ role: 'user', content: m1.content }], fetch: async (u, o) => { sentChat = JSON.parse(o.body); return mk(`data: ${JSON.stringify({ choices: [{ delta: { content: '{"message":"hi","variations":[],"arrows":[]}' } }] })}\n\ndata: [DONE]\n\n`); } });
  assert(sentChat.response_format.json_schema.strict && C.parseChatText(cres.text, Chess).parsed.message === 'hi');

  // ----- merge keeps chats -----
  const chat = { id: 'c1', createdAt: 1, provider: 'anthropic', model: 'm', messages: [{ role: 'user', content: 'x', displayText: 'x', parsed: null }] };
  const chat2 = Object.assign({}, chat, { messages: chat.messages.concat([{ role: 'assistant', content: '{}', displayText: 'ok', parsed: null }]) });
  const ex = { id: '1', source: 'live', moves: ['e4'], chats: [chat], updatedAt: 1 };
  assert.deepStrictEqual(L.mergeRecords(ex, { id: '1', source: 'live', moves: ['e4', 'e5'], updatedAt: 2 }).chats, [chat]);
  const api = L.fromApiGame({ url: 'https://www.chess.com/game/live/1', pgn: '1. e4 e5 *', white: { username: 'a' }, black: { username: 'b' } }, 'a');
  assert.deepStrictEqual(L.mergeRecords(ex, api).chats, [chat]);
  assert.deepStrictEqual(L.mergeRecords(ex, { id: '1', moves: ['e4'], chats: [chat2, { id: 'c0', createdAt: 0, messages: [] }] }).chats.map((c) => [c.id, c.messages.length]), [['c0', 0], ['c1', 2]]);
  assert(!('chats' in L.mergeRecords({ id: '2', moves: [] }, { id: '2', moves: ['e4'] })));
  const sa = { provider: 'anthropic', model: 'm', createdAt: 7, format: 'structured', data: good };
  assert.strictEqual(L.mergeRecords({ id: '1', moves: [], analyses: [sa] }, { id: '1', moves: [], analyses: [sa] }).analyses.length, 1);
  console.log('replay tests OK');
})().catch((e) => { console.error(e); process.exit(1); });
