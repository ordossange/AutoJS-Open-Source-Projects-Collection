// How long does a cached prefix actually live?
//
// Providers document prompt caching but rarely the expiry. This walks a staircase of
// idle gaps and probes the same fixed prefix after each one, recording how much of it
// came back from cache. Every probe also refreshes the cache, so gaps do NOT accumulate:
// a probe that survives 20 minutes and fails at 30 puts the boundary at 20-30, not 20-50.
//
//   node experiments/cache-ttl.js
//
// Reads OPENROUTER_API_KEY (and optionally FIREWORKS_API_KEY) from the environment.
// Results land in usage.jsonl via the meter itself, so `python analyze.py` reads them.

import { meter, setPrices } from '../node/meter.js';

// TTL_GAPS=1 node experiments/cache-ttl.js  -> quick smoke run before committing two hours
const GAPS_MIN = (process.env.TTL_GAPS || '1,5,10,20,30,45').split(',').map(Number);

// Caching is not switched on the same way everywhere, and getting this wrong means
// measuring your own mistake instead of the provider. OpenAI, Google and DeepSeek cache
// automatically. Anthropic caches only blocks you mark with cache_control, and keeps them
// 5 minutes unless you send the beta header for an hour.
const openrouter = (model, opts = {}) => ({
  name: model,
  url: 'https://openrouter.ai/api/v1/chat/completions',
  key: () => process.env.OPENROUTER_API_KEY,
  headers: opts.headers,
  body: (prefix, q) => ({
    model,
    messages: [
      {
        role: 'system',
        content: opts.markCache
          ? [{ type: 'text', text: prefix, cache_control: { type: 'ephemeral', ttl: '1h' } }]
          : prefix,
      },
      { role: 'user', content: q },
    ],
    max_tokens: 10,
    // pin the provider where we can: the same model served from Azure or Bedrock is a
    // different cache at a different price, and a silent failover would ruin the run
    ...(opts.pin ? { provider: { order: [opts.pin], allow_fallbacks: false } } : {}),
  }),
});

// Pinning is not optional. One model name on a router can be served by half a dozen
// upstreams at prices that differ more than 2x (deepseek-v4-flash ranges $0.035-$0.079
// per 1M input), each with its own cache. Two identical calls we sent unpinned came back
// at $0.00048 and $0.00109. Without a pin you are measuring routing luck, not caching.
const TARGETS = [
  openrouter('openai/gpt-5.6-terra', { pin: 'openai' }),
  openrouter('anthropic/claude-sonnet-5', {
    pin: 'anthropic',
    markCache: true,
    headers: { 'anthropic-beta': 'extended-cache-ttl-2025-04-11' },
  }),
  openrouter('google/gemini-3.7-flash', { pin: 'google-ai-studio' }),
  openrouter('deepseek/deepseek-v4-flash-0731', { pin: 'gmicloud' }),
  {
    name: 'fireworks/qwen3p7-plus',
    url: 'https://api.fireworks.ai/inference/v1/chat/completions',
    key: () => process.env.FIREWORKS_API_KEY,
    body: (prefix, q) => ({
      model: 'accounts/fireworks/models/qwen3p7-plus',
      messages: [{ role: 'system', content: prefix }, { role: 'user', content: q }],
      max_tokens: 10,
      reasoning_effort: 'none',
    }),
  },
];

// A prefix has to be big enough to be cacheable at all (OpenAI needs 1024+ tokens) and
// byte-identical across probes. Deterministic filler, no timestamps, no randomness.
function buildPrefix(targetTokens = 12000) {
  const para = 'You are a support assistant for a small hardware shop. '
    + 'You answer questions about orders, delivery windows, returns and warranty. '
    + 'You are precise, you never invent stock levels, and you always confirm the order id. ';
  let s = '';
  while (s.length < targetTokens * 4) s += para;
  return s;
}

const sleep = (min) => new Promise((r) => setTimeout(r, min * 60_000));

async function probe(target, prefix, gapMin) {
  const key = target.key();
  if (!key) return null;
  const t0 = Date.now();
  const res = await fetch(target.url, {
    method: 'POST',
    headers: { Authorization: `Bearer ${key}`, 'Content-Type': 'application/json', ...(target.headers || {}) },
    body: JSON.stringify(target.body(prefix, 'Reply with the single word OK.')),
    signal: AbortSignal.timeout(120_000),
  });
  const json = await res.json();
  if (json.error) {
    console.log(`  ${target.name}: API error ${JSON.stringify(json.error).slice(0, 120)}`);
    return null;
  }
  const row = meter(json, Date.now() - t0, { provider: target.name });
  if (!row) return null;
  const pct = row.in ? Math.round(row.hit / row.in * 100) : 0;
  console.log(`  ${target.name.padEnd(26)} gap ${String(gapMin).padStart(3)} min  `
    + `hit ${String(row.hit).padStart(6)}/${row.in}  ${String(pct).padStart(3)}%  `
    + `$${row.cost.toFixed(5)}  ${row.ms} ms`);
  return row;
}

async function main() {
  setPrices({ 'accounts/fireworks/models/qwen3p7-plus': [0.4, 1.6] });
  const prefix = buildPrefix();
  const live = TARGETS.filter((t) => t.key());
  console.log(`prefix ~${Math.round(prefix.length / 4)} tokens, targets: ${live.map((t) => t.name).join(', ')}`);
  console.log(`staircase: ${GAPS_MIN.join(', ')} min (total ${GAPS_MIN.reduce((a, b) => a + b, 0)} min)\n`);

  console.log('warm-up (writes the cache):');
  for (const t of live) await probe(t, prefix, 0);

  for (const gap of GAPS_MIN) {
    await sleep(gap);
    console.log(`\nafter ${gap} min idle:`);
    for (const t of live) await probe(t, prefix, gap);
  }
  console.log('\ndone. run: python analyze.py usage.jsonl');
}

main().catch((e) => { console.error('experiment failed:', e.message); process.exit(1); });