// OpenAI (ChatGPT) path: strict-schema checker, request bodies, SSE parsing, and the no-key manual paste flow.
const assert = require('assert');
const path = require('path');
const ext = path.join(__dirname, '..', 'extension');
const A = require(ext + '/lib/analysis.js'), N = require(ext + '/lib/annotations.js'), C = require(ext + '/lib/chat.js');

// ----- OpenAI structured-outputs (strict) checker -----
// Rules: every object has additionalProperties:false and lists all its properties in required; only supported type
// names; nullable via type arrays (not anyOf/nullable); no `format` and no validation keywords; enum values match type.
const STRICT_FORBIDDEN = ['format', 'minLength', 'maxLength', 'pattern', 'minimum', 'maximum', 'exclusiveMinimum', 'exclusiveMaximum', 'multipleOf',
  'minItems', 'maxItems', 'uniqueItems', 'minProperties', 'maxProperties', 'patternProperties', 'default', '$ref', 'oneOf', 'allOf', 'not', 'if', 'then', 'else', 'nullable'];
const ALLOWED_KEYS = new Set(['type', 'properties', 'required', 'additionalProperties', 'items', 'enum', 'description', 'title', 'anyOf']);
const TYPES = new Set(['string', 'number', 'integer', 'boolean', 'object', 'array', 'null']);
function strictErrors(schema, where, depth, out) {
  out = out || []; depth = depth || 0; where = where || '$';
  if (depth > 5) out.push(`${where}: nesting deeper than 5 levels`);
  for (const k of Object.keys(schema)) {
    if (STRICT_FORBIDDEN.includes(k)) out.push(`${where}: keyword "${k}" is not supported in strict mode`);
    else if (!ALLOWED_KEYS.has(k)) out.push(`${where}: unknown keyword "${k}"`);
  }
  const types = [].concat(schema.type || []);
  if (!types.length && !schema.anyOf) out.push(`${where}: missing type`);
  for (const ty of types) if (!TYPES.has(ty)) out.push(`${where}: bad type ${ty}`);
  if (schema.enum) for (const v of schema.enum) if (!types.includes(typeof v === 'number' ? 'number' : typeof v) && !(Number.isInteger(v) && types.includes('integer'))) out.push(`${where}: enum value ${v} does not match type`);
  if (types.includes('object')) {
    if (schema.additionalProperties !== false) out.push(`${where}: additionalProperties must be false`);
    const props = Object.keys(schema.properties || {});
    if (JSON.stringify([...(schema.required || [])].sort()) !== JSON.stringify([...props].sort())) out.push(`${where}: required must list every property`);
    for (const [k, v] of Object.entries(schema.properties || {})) strictErrors(v, `${where}.${k}`, depth + 1, out);
  }
  if (types.includes('array')) {
    if (!schema.items) out.push(`${where}: array needs items`);
    else strictErrors(schema.items, where + '[]', depth + 1, out);
  }
  return out;
}
assert.deepStrictEqual(strictErrors(A.ANALYSIS_SCHEMA), []);
assert.deepStrictEqual(strictErrors(A.CHAT_SCHEMA), []);
assert.strictEqual(A.ANALYSIS_SCHEMA.type, 'object'); // root must be an object
assert(!JSON.stringify([A.ANALYSIS_SCHEMA, A.CHAT_SCHEMA]).includes('"format"'));
// the checker itself rejects what OpenAI rejects
assert(strictErrors({ type: 'object', properties: { a: { type: 'string', format: 'date' } }, required: ['a'], additionalProperties: false }).length === 1);
assert(strictErrors({ type: 'object', properties: { a: { type: 'string' } }, required: [] }).length === 2);
assert(strictErrors({ type: 'object', properties: { a: { type: 'string', nullable: true } }, required: ['a'], additionalProperties: false }).length === 1);

// ----- request bodies -----
const S = A.withDefaults({ openaiKey: 'sk-o', openaiModel: 'gpt-5', anthropicKey: 'sk-a' }, 'en');
const first = C.makeUserMessage({ first: true, game: { white: 'a', black: 'b', moves: ['e4', 'e5'] }, username: 'a', lang: 'en', analysisData: null, contextBlock: '[Context] x', text: 'why?' });
const chatRq = A.buildOpenAIRequest(S, null, { system: C.chatSystemPrompt('en'), messages: [{ role: 'user', content: first.content }], schema: A.CHAT_SCHEMA, schemaName: 'chess_chat_reply' });
assert.strictEqual(chatRq.url, 'https://api.openai.com/v1/chat/completions');
assert.strictEqual(chatRq.headers.Authorization, 'Bearer sk-o');
const cb = chatRq.body;
assert.strictEqual(cb.model, 'gpt-5'); assert.strictEqual(cb.stream, true);
assert.deepStrictEqual(cb.stream_options, { include_usage: true });
assert(Number.isInteger(cb.max_completion_tokens) && cb.max_completion_tokens > 1000);
for (const k of ['max_tokens', 'temperature', 'top_p', 'thinking', 'output_config', 'system']) assert(!(k in cb), 'must not send ' + k);
assert.deepStrictEqual(cb.response_format, { type: 'json_schema', json_schema: { name: 'chess_chat_reply', strict: true, schema: A.CHAT_SCHEMA } });
assert.strictEqual(cb.messages[0].role, 'system'); assert.strictEqual(cb.messages[0].content, C.chatSystemPrompt('en'));
assert.strictEqual(cb.messages.length, 2);
for (const m of cb.messages) assert.strictEqual(typeof m.content, 'string');
assert(!JSON.stringify(cb).includes('cache_control'));
assert(cb.messages[1].content.includes('[Context] x') && cb.messages[1].content.includes('why?') && cb.messages[1].content.includes('e4'));
const anRq = A.buildOpenAIRequest(S, A.buildStructuredPrompt({ moves: ['e4'] }, 'u', 'en'), { system: A.structuredSystemPrompt(S, 'en'), schema: A.ANALYSIS_SCHEMA, schemaName: 'chess_analysis' });
assert.deepStrictEqual(Object.keys(anRq.body).sort(), ['max_completion_tokens', 'messages', 'model', 'response_format', 'stream', 'stream_options']);
assert.strictEqual(anRq.body.response_format.json_schema.name, 'chess_analysis');
assert.deepStrictEqual(anRq.body.messages.map((m) => m.role), ['system', 'user']);
assert(anRq.body.messages[0].content.includes('OUTPUT FORMAT') && anRq.body.messages[1].content.includes('ply 1: e4'));

// ----- SSE parsing -----
const sseOf = (objs) => objs.map((o) => 'data: ' + (typeof o === 'string' ? o : JSON.stringify(o)) + '\n\n').join('');
const delta = (content, extra) => ({ choices: [{ index: 0, delta: Object.assign(content != null ? { content } : {}, extra || {}), finish_reason: null }] });
const fin = (reason) => ({ choices: [{ index: 0, delta: {}, finish_reason: reason }] });
const usage = { choices: [], usage: { prompt_tokens: 1, completion_tokens: 2, total_tokens: 3 } };
function parseAll(text, step) {
  const state = {}; let out = '';
  const p = A.createSseParser(A.openaiHandler({ onText: (x) => { out += x; } }, state));
  for (let i = 0; i < text.length; i += step) p.push(text.slice(i, i + step));
  p.flush();
  return { out, state };
}
const full = sseOf([{ choices: [{ delta: { role: 'assistant', content: '' } }] }, delta('{"mess'), delta('age":"h'), delta('i — ✓"}'), fin('stop'), usage, '[DONE]']);
for (const step of [1, 2, 3, 7, 1000]) {
  const r = parseAll(full, step);
  assert.strictEqual(r.out, '{"message":"hi — ✓"}', 'step ' + step);
  assert.strictEqual(r.state.stopReason, 'stop'); assert(r.state.done);
}
const lenR = parseAll(sseOf([delta('{"mess'), fin('length'), '[DONE]']), 5);
assert.strictEqual(lenR.state.stopReason, 'length'); assert.strictEqual(lenR.out, '{"mess');
const refR = parseAll(sseOf([delta(null, { refusal: "I'm sorry, " }), delta(null, { refusal: 'I cannot help.' }), fin('stop'), '[DONE]']), 4);
assert.strictEqual(refR.state.stopReason, 'refusal'); assert.strictEqual(refR.state.refusalText, "I'm sorry, I cannot help."); assert.strictEqual(refR.out, '');
assert.strictEqual(parseAll(sseOf([fin('content_filter')]), 9).state.stopReason, 'refusal');
assert.strictEqual(parseAll(sseOf([{ error: { message: 'Rate limit reached' } }]), 9).state.error, 'Rate limit reached');
assert.strictEqual(parseAll('data: not json\n\n' + sseOf([delta('ok')]), 5).out, 'ok'); // garbage lines are skipped

// through streamAnalysis with a mock fetch whose chunks split events (and a multi-byte char) in the middle
const enc = new TextEncoder();
function mockResp(text, status) {
  const bytes = enc.encode(text);
  return new Response(new ReadableStream({ start(c) { for (let i = 0; i < bytes.length; i += 13) c.enqueue(bytes.slice(i, i + 13)); c.close(); } }), { status: status || 200 });
}
(async () => {
  let seen = null;
  const r = await A.streamAnalysis({ provider: 'openai', settings: { openaiKey: 'k' }, lang: 'en', prompt: 'x', system: 's', schema: A.CHAT_SCHEMA, schemaName: 'n',
    fetch: async (u, o) => { seen = { u, o }; return mockResp(full); } });
  assert.strictEqual(r.text, '{"message":"hi — ✓"}'); assert(!r.truncated && !r.refused && !r.refusalText);
  assert.strictEqual(seen.u, 'https://api.openai.com/v1/chat/completions');
  assert.strictEqual(JSON.parse(seen.o.body).max_completion_tokens, 64000);
  const tr = await A.streamAnalysis({ provider: 'openai', settings: { openaiKey: 'k' }, lang: 'en', prompt: 'x', fetch: async () => mockResp(sseOf([delta('{"a"'), fin('length'), '[DONE]'])) });
  assert(tr.truncated && tr.stopReason === 'length' && !tr.refused);
  const rf = await A.streamAnalysis({ provider: 'openai', settings: { openaiKey: 'k' }, lang: 'en', prompt: 'x', fetch: async () => mockResp(sseOf([delta(null, { refusal: 'No can do' }), fin('stop'), '[DONE]'])) });
  assert(rf.refused && rf.refusalText === 'No can do' && rf.text === '');
  await assert.rejects(A.streamAnalysis({ provider: 'openai', settings: { openaiKey: 'k' }, lang: 'en', prompt: 'x', fetch: async () => new Response(JSON.stringify({ error: { message: 'Incorrect API key provided: sk-xxx' } }), { status: 401 }) }),
    (e) => /^HTTP 401/.test(e.message) && /Incorrect API key provided/.test(e.message) && /invalid key/.test(e.message));
  await assert.rejects(A.streamAnalysis({ provider: 'openai', settings: { openaiKey: 'k' }, lang: 'en', prompt: 'x', fetch: async () => new Response(JSON.stringify({ error: { message: 'You exceeded your current quota' } }), { status: 429 }) }),
    (e) => /HTTP 429: You exceeded your current quota/.test(e.message));
  await assert.rejects(A.streamAnalysis({ provider: 'openai', settings: { openaiKey: '' }, lang: 'en', prompt: 'x', fetch: async () => mockResp('') }), /API key/);
  await assert.rejects(A.streamAnalysis({ provider: 'openai', settings: { openaiKey: 'k' }, lang: 'en', prompt: 'x', fetch: async () => mockResp(sseOf([{ error: { message: 'server_error boom' } }])) }), /boom/);

  // structured analysis via OpenAI end to end (refusal surfaces its text)
  const { Chess } = await import(require('url').pathToFileURL(ext + '/vendor/chess.js').href);
  await assert.rejects(C.runStructuredAnalysis({ game: { moves: ['e4'] }, provider: 'openai', settings: { openaiKey: 'k' }, lang: 'en', Chess,
    fetch: async () => mockResp(sseOf([delta(null, { refusal: 'Nope' }), fin('stop'), '[DONE]'])) }), (e) => e.code === 'refused' && e.refusal === 'Nope');
  await assert.rejects(C.runStructuredAnalysis({ game: { moves: ['e4'] }, provider: 'openai', settings: { openaiKey: 'k' }, lang: 'en', Chess,
    fetch: async () => mockResp(sseOf([delta('{"summary":"cut'), fin('length'), '[DONE]'])) }), (e) => e.code === 'truncated');

  // ----- manual paste flow -----
  const startFen = N.START_FEN;
  const reply = { message: 'Play **Nf3**.', variations: [{ title: 'Main', start_fen: startFen, moves: ['e4', 'e5', 'Nf3'] }], arrows: [{ from: 'g1', to: 'f3', color: 'green' }] };
  const j = C.parseManualReply(JSON.stringify(reply), Chess);
  assert(j.ok && j.parsed.message === 'Play **Nf3**.' && j.parsed.variations[0].moves.join() === 'e4,e5,Nf3' && j.parsed.arrows.length === 1);
  const f = C.parseManualReply('Sure! Here it is:\n```json\n' + JSON.stringify(reply) + '\n```\nHope it helps.', Chess);
  assert(f.ok && f.parsed.variations.length === 1 && f.parsed.variations[0].title === 'Main');
  const partial = C.parseManualReply('{"message":"only a message"}', Chess); // missing arrays are filled
  assert(partial.ok && partial.parsed.message === 'only a message' && partial.parsed.variations.length === 0);
  const plain = C.parseManualReply('Just **think** about the knight.\n\n1. Nf3', Chess);
  assert(!plain.ok && !plain.empty && plain.parsed.message === 'Just **think** about the knight.\n\n1. Nf3' && plain.parsed.variations.length === 0 && plain.parsed.arrows.length === 0);
  const badMove = C.parseManualReply(JSON.stringify(Object.assign({}, reply, { variations: [{ title: 'T', start_fen: startFen, moves: ['e4', 'Qh9'] }] })), Chess);
  assert(badMove.ok && badMove.parsed.variations[0].truncated && badMove.parsed.variations[0].moves.join() === 'e4');
  assert(C.parseManualReply('   \n', Chess).empty && C.parseManualReply('', Chess).parsed === null);
  const msgs = C.makeManualMessages('q?', ' raw ', j.parsed);
  assert.deepStrictEqual(msgs.map((m) => m.role), ['user', 'assistant']); assert.strictEqual(msgs[0].displayText, 'q?'); assert.strictEqual(msgs[1].parsed, j.parsed);

  // question builder: question + FEN + ply + exploration line + schema instruction
  const ctx = { ply: 2, total: 6, label: '1...e5', fen: 'rnbqkbnr/pppp1ppp/8/4p3/4P3/8/PPPP1PPP/RNBQKBNR w KQkq e6 0 2', line: { startFen: 'rnbqkbnr/pppp1ppp/8/4p3/4P3/8/PPPP1PPP/RNBQKBNR w KQkq e6 0 2', sans: ['Nf3', 'Nc6'], idx: 1 } };
  for (const lang of ['en', 'ru']) {
    const q = C.buildManualQuestion({ white: 'a', black: 'b', result: '1-0', moves: ['e4', 'e5', 'Nf3'] }, lang, ctx, '  What now? ');
    assert(q.includes('rnbqkbnr/pppp1ppp/8/4p3/4P3/8/PPPP1PPP/RNBQKBNR w KQkq e6 0 2') && q.includes('1. e4 e5 2. Nf3') && q.includes('2.Nf3 Nc6') && q.includes('"additionalProperties":false') && q.includes('"variations"') && q.trimEnd().endsWith('What now?'));
    assert(q.length < 3500, 'compact');
  }
  assert(C.isManualProvider('manual-claude') && !C.isManualProvider('openai') && C.baseProvider('manual-chatgpt') === 'openai' && C.baseProvider('manual-claude') === 'anthropic' && C.baseProvider('openai') === 'openai');
  console.log('openai tests OK');
})().catch((e) => { console.error(e); process.exit(1); });
