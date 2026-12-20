import fs from 'fs';
import path from 'path';
import { fileURLToPath } from 'url';

const FILE = process.env.AGENT_METER_FILE || 'usage.jsonl';
const SELF = fileURLToPath(import.meta.url);
const FRAMES = 5;
// Frames belonging to the meter itself are never interesting. auto.js registers
// itself here too, so an auto-patched call still points at the user's own line.
const OURS = new Set([SELF]);
export function skipFrames(file) { OURS.add(path.resolve(file)); }

// Where the call came from, as file:line. A project that uses one model for a dozen
// different features gets a dozen identical rows without this, and no way to tell
// which feature spends the money.
//
// We keep a CHAIN, not a single frame, because a call almost always goes through the
// project's own wrapper: the nearest frame is then the same line for every feature,
// and the frame that actually identifies the feature is two or three levels up.
// Guarded: inside meter() only the file write is protected, so an exception raised
// here would propagate into the caller's request. Metering must never break the call
// it is measuring.
export function callChain() {
  try { return frames(); } catch { return []; }
}

function frames() {
  const lines = (new Error().stack || '').split('\n');
  const out = [];
  for (const line of lines) {
    const m = line.match(/(?:\(|\s)(?:file:\/{2,3})?([A-Za-z]:[\\/][^():]+|\/[^():]+):(\d+):\d+\)?\s*$/);
    if (!m) continue;
    let file = m[1];
    try { file = decodeURIComponent(file); } catch { /* leave as is */ }
    if (OURS.has(path.resolve(file))) continue;
    const rel = path.relative(process.cwd(), file).replace(/\\/g, '/');
    out.push(`${rel.startsWith('..') ? file.replace(/\\/g, '/') : rel}:${m[2]}`);
    if (out.length >= FRAMES) break;
  }
  return out;
}

// $ per 1M tokens (input, output) for providers that do not return a cost field.
// OpenRouter returns usage.cost and needs no entry here.
const PRICES = {};

export function setPrices(table) {
  Object.assign(PRICES, table);
}

// Pass the raw JSON body of a chat completion. Everything we keep is metadata:
// token counts, cache hits, latency, cost. Never the messages themselves.
export function meter(body, ms, opts = {}) {
  const usage = body?.usage;
  if (!usage) return;
  const model = opts.model || body.model || 'unknown';
  const pd = usage.prompt_tokens_details || {};
  const cd = usage.completion_tokens_details || {};
  const inp = usage.prompt_tokens || 0;
  const out = usage.completion_tokens || 0;
  const [pin, pout] = PRICES[model] || [0, 0];
  // opts.chain comes from auto.js: it captures the stack before the await, where the
  // caller's frames are still on it. After an await they are gone.
  const chain = opts.chain || (opts.site ? [opts.site] : callChain());

  const row = {
    t: new Date().toISOString(),
    model,
    provider: body.provider || opts.provider || null,
    // site = the caller, chain = the path up to it, tool = which agent tool asked for
    // this call (only an agent knows that, so it comes from the caller)
    site: chain[0] || null,
    chain: chain.length > 1 ? chain : undefined,
    tool: opts.tool || undefined,
    in: inp,
    hit: pd.cached_tokens || 0,
    write: pd.cache_write_tokens || 0,
    out,
    reasoning: cd.reasoning_tokens || 0,
    cost: usage.cost ?? +(inp / 1e6 * pin + out / 1e6 * pout).toFixed(6),
    // "estimated" means we priced it ourselves from the table because the provider
    // returned no cost. Such an estimate is an UPPER bound: it cannot know the
    // provider's discount for cached tokens, which for a warm prefix is most of the bill.
    cost_src: usage.cost != null ? 'provider' : 'estimated',
    ms,
    // a paid answer you threw away: empty, or cut off by the token limit and retried
    wasted: !!(opts.wasted ?? (!body.choices?.[0]?.message?.content?.trim()
      || body.choices?.[0]?.finish_reason === 'length')),
  };

  try {
    const dir = path.dirname(FILE);
    if (dir && dir !== '.') fs.mkdirSync(dir, { recursive: true });
    fs.appendFileSync(FILE, JSON.stringify(row) + '\n');
  } catch { /* a read-only volume should never break the caller */ }
  return row;
}

export function read(file = FILE) {
  try {
    return fs.readFileSync(file, 'utf8').trim().split('\n').filter(Boolean).map((l) => JSON.parse(l));
  } catch { return []; }
}

// One line for the end of a run. Cron containers die right after finishing, so
// the numbers have to come to you: nobody will ever open that file by hand.
export function summary(sinceMs = 0, file = FILE) {
  const rows = read(file).filter((r) => new Date(r.t).getTime() >= sinceMs);
  if (!rows.length) return null;
  const sum = (f) => rows.reduce((a, r) => a + (r[f] || 0), 0);
  const inTok = sum('in');
  const wasted = rows.filter((r) => r.wasted);
  const wastedCost = wasted.reduce((a, r) => a + (r.cost || 0), 0);
  return `${rows.length} calls, $${sum('cost').toFixed(4)}`
    + `, ${inTok ? Math.round(sum('hit') / inTok * 100) : 0}% of input from cache`
    + `, ${sum('reasoning')} reasoning tokens`
    + (wasted.length ? `, WASTED ${wasted.length} calls on $${wastedCost.toFixed(4)}` : '');
}