const assert = require('assert');
const D = require('path').join(__dirname, '..', 'extension', 'lib') + '/';
const L = require(D + 'pgn.js'), A = require(D + 'analysis.js');

const pgn = `[Event "Live Chess"]\n[White "me"]\n[Black "foe"]\n[Result "0-1"]\n[ECO "C20"]\n[Opening "King's Pawn Game"]\n[TimeControl "180+2"]\n\n1. e4 {[%clk 0:03:00]} e5 {[%clk 0:03:00]} 2. Qh5 {[%clk 0:02:58]} Nc6 0-1`;
const game = L.fromApiGame({ url: 'https://www.chess.com/game/live/123456', pgn, white: { username: 'me', rating: 1500, result: 'resigned' }, black: { username: 'foe', rating: 1550, result: 'win' }, time_class: 'blitz', time_control: '180+2', end_time: 1700000000 }, 'me');
const p = A.buildAnalysisPrompt(game, 'me', 'ru');
assert(p.includes('белыми') && p.includes('рейтинг 1500') && p.includes('поражение') && p.includes('%clk') && p.includes('1. e4 e5') && p.includes('C20') && p.includes('3 мин + 2 с') && p.includes('2023-11-14') && p.endsWith('Сделай подробный разбор этой партии.'));
const p2 = A.buildAnalysisPrompt({ id: 'x', moves: ['e4', 'e5', 'Nf3'], white: 'a', black: 'b', result: '1-0', userColor: 'black' }, '', 'ru');
assert(p2.includes('чёрными') && p2.includes('2. Nf3') && p2.includes('[White "a"]'));

const pe = A.buildAnalysisPrompt(game, 'me', 'en');
assert(pe.includes('I played White') && pe.includes('(rating 1500)') && pe.includes('loss') && pe.includes('3 min + 2 s per move') && pe.endsWith('Please give a detailed analysis of this game.') && !/[\u0400-\u04FF]/.test(pe));
assert(A.buildAnalysisPrompt(game, 'me').includes('I played'));
// system prompt language handling
assert.strictEqual(A.withDefaults({}, 'ru').systemPrompt, A.DEFAULT_SYSTEM_PROMPTS.ru);
assert.strictEqual(A.withDefaults({}, 'en').systemPrompt, A.DEFAULT_SYSTEM_PROMPTS.en);
assert(/Answer in English/.test(A.DEFAULT_SYSTEM_PROMPTS.en) && /на русском/.test(A.DEFAULT_SYSTEM_PROMPTS.ru));
assert.strictEqual(A.withDefaults({ systemPrompt: A.DEFAULT_SYSTEM_PROMPTS.ru }, 'en').systemPrompt, A.DEFAULT_SYSTEM_PROMPTS.en); // legacy stored Russian default
assert.strictEqual(A.withDefaults({ systemPrompt: 'mine' }, 'ru').systemPrompt, 'mine');
assert(A.withDefaults({ systemPrompt: 'mine' }, 'ru').promptCustomized && !A.withDefaults({ systemPrompt: '' }, 'ru').promptCustomized);
assert.strictEqual(A.buildAnthropicRequest(A.withDefaults({ anthropicKey: 'k' }, 'ru'), 'u').body.system, A.DEFAULT_SYSTEM_PROMPTS.ru);

// markdown
const h = A.renderMarkdown('# T\n<script>alert(1)</script> **b** *i* `<x>`\nline2\n\n- a\n- b\n\n1. x\n```\n<b>raw</b>\n```\n[l](javascript:alert(1)) <img src=x onerror=1>');
assert(!/<script|<img|<b>raw/.test(h), h);
assert(h.includes('&lt;script&gt;') && h.includes('<strong>b</strong>') && h.includes('<em>i</em>') && h.includes('<code>&lt;x&gt;</code>') && h.includes('<ul>') && h.includes('<ol>') && h.includes('<h2>T</h2>') && h.includes('<br>'));

// SSE chunking
function feed(parserFactory, str, size) {
  const evs = []; const ps = A.createSseParser((e) => evs.push(e));
  for (let i = 0; i < str.length; i += size) ps.push(str.slice(i, i + size)); ps.flush(); return evs;
}
const ev = (n, o) => `event: ${n}\ndata: ${JSON.stringify(o)}\n\n`;
const anth = ev('message_start', { type: 'message_start' }) + ev('content_block_delta', { type: 'content_block_delta', delta: { type: 'thinking_delta', thinking: 'hm' } })
  + ev('content_block_delta', { type: 'content_block_delta', delta: { type: 'text_delta', text: 'При' } }) + ': ping\n\n'
  + ev('content_block_delta', { type: 'content_block_delta', delta: { type: 'text_delta', text: 'вет 👋' } })
  + ev('message_delta', { type: 'message_delta', delta: { stop_reason: 'max_tokens' } }) + ev('message_stop', { type: 'message_stop' });
const oai = ['Пр', 'ивет'].map((c) => `data: ${JSON.stringify({ choices: [{ delta: { content: c } }] })}\n\n`).join('') + `data: ${JSON.stringify({ choices: [{ delta: {}, finish_reason: 'stop' }] })}\n\ndata: [DONE]\n\n`;
for (const size of [1, 3, 7, 1000]) {
  let text = '', th = 0, st = {};
  const h1 = A.anthropicHandler({ onText: (t) => text += t, onThinking: () => th++ }, st);
  feed(null, anth.replace(/\n/g, '\r\n'), size).forEach(h1);
  assert.strictEqual(text, 'Привет 👋'); assert.strictEqual(st.stopReason, 'max_tokens'); assert(th >= 1);
  let t2 = '', s2 = {};
  feed(null, oai, size).forEach(A.openaiHandler({ onText: (t) => t2 += t }, s2));
  assert.strictEqual(t2, 'Привет'); assert(s2.done);
}
// error event
let st = {}; feed(null, ev('error', { type: 'error', error: { type: 'overloaded_error', message: 'Overloaded' } }), 5).forEach(A.anthropicHandler({ onText() {} }, st));
assert.strictEqual(st.error, 'Overloaded');

// requests
const rq = A.buildAnthropicRequest(A.withDefaults({ anthropicKey: 'k' }), 'u');
assert(rq.body.fallbacks === 'default' && rq.headers['anthropic-beta'] && rq.body.thinking.type === 'adaptive' && !('temperature' in rq.body));
const rq2 = A.buildAnthropicRequest(A.withDefaults({ anthropicKey: 'k', anthropicModel: 'claude-haiku-4' }), 'u');
assert(!('fallbacks' in rq2.body) && !rq2.headers['anthropic-beta']);

// streamAnalysis with mock fetch
(async () => {
  const enc = new TextEncoder();
  const mk = (s) => new Response(new ReadableStream({ start(c) { for (let i = 0; i < s.length; i += 5) c.enqueue(enc.encode(s.slice(i, i + 5))); c.close(); } }), { status: 200 });
  const r = await A.streamAnalysis({ settings: { anthropicKey: 'k' }, prompt: 'p', fetch: async () => mk(anth) });
  assert.strictEqual(r.text, 'Привет 👋'); assert(r.truncated);
  const r2 = await A.streamAnalysis({ provider: 'openai', settings: { openaiKey: 'k' }, prompt: 'p', fetch: async () => mk(oai) });
  assert.strictEqual(r2.text, 'Привет');
  await assert.rejects(A.streamAnalysis({ settings: { anthropicKey: 'k' }, prompt: 'p', fetch: async () => new Response('{"error":{"message":"bad"}}', { status: 401 }) }), /invalid key.*bad/);
  await assert.rejects(A.streamAnalysis({ settings: { anthropicKey: 'k' }, prompt: 'p', fetch: async () => mk(ev('error', { type: 'error', error: { message: 'boom' } })) }), /boom/);
  await assert.rejects(A.streamAnalysis({ settings: {}, prompt: 'p' }), /API key/);
  require(D + 'i18n.js').setOverride('ru');
  await assert.rejects(A.streamAnalysis({ settings: {}, prompt: 'p' }), /API-ключ/);
  require(D + 'i18n.js').setOverride('en');

  // merge preserves analyses
  const an = { provider: 'anthropic', model: 'm', createdAt: 5, text: 'разбор' };
  const ex = { id: '1', source: 'live', moves: ['e4'], analyses: [an], updatedAt: 1 };
  const m1 = L.mergeRecords(ex, { id: '1', source: 'live', moves: ['e4', 'e5'], updatedAt: 2 });
  assert.deepStrictEqual(m1.analyses, [an]);
  const m2 = L.mergeRecords(ex, L.fromApiGame({ url: 'https://www.chess.com/game/live/1', pgn: '1. e4 e5 *', white: { username: 'a' }, black: { username: 'b' } }, 'a'));
  assert.deepStrictEqual(m2.analyses, [an]); assert.strictEqual(m2.source, 'api');
  const an2 = { provider: 'openai', model: 'g', createdAt: 9, text: 'x' };
  const m3 = L.mergeRecords(ex, { id: '1', moves: ['e4', 'e5'], analyses: [an, an2] });
  assert.strictEqual(m3.analyses.length, 2);
  assert(!('analyses' in L.mergeRecords({ id: '2', moves: [] }, { id: '2', moves: ['e4'] })));
  console.log('analysis tests OK');
})().catch((e) => { console.error(e); process.exit(1); });
