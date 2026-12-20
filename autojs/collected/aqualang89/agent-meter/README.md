# agent-meter

A tiny, honest cost meter for LLM agents. One line per call, written by your own process, into your own file. No dashboard, no vendor, no message content ever leaving your machine.

It exists because of one number we did not expect.

## The idle tax

**The less an agent is used, the more each call costs.**

Providers cache the prompt prefix: your system prompt plus your tool definitions, the part that never changes. A cached prefix is billed at a fraction of the normal price. But it expires after a few tens of minutes of silence. A busy agent keeps its own cache warm and pays the discount. A quiet agent finds a dead cache on every wake-up and pays full price for the same unchanged prefix, over and over.

Measured on two production Telegram agents (different owners, different domains, different traffic shapes), 73 days of billing data, 1413 messages:

| | days | messages | quiet days (5 msgs or fewer) | busy days (20+ msgs) | ratio |
|---|---|---|---|---|---|
| agent B | 54 | 1197 | $0.1022 / msg | $0.0520 / msg | **1.97x** |
| agent C | 19 | 216 | $0.0716 / msg | $0.0324 / msg | **2.21x** |

The correlation between messages per day and cost per message is negative on both (-0.48 and -0.68).

**A longer cache does not fix it.** Agent B spent that entire period on Anthropic with the prefix marked up by hand and the lifetime extended to a full hour with `anthropic-beta: extended-cache-ttl`. That is the longest window the provider offers, and the effect is still there at 1.97x. Real conversations have gaps longer than an hour: someone writes in the morning and comes back after lunch. You cannot buy your way out of this with a bigger TTL, which is why the fix has to start with seeing it.

Then we went down to individual calls and watched the cache itself:

```
idle before     calls   $ per call  cache hit
under 1 min        20      0.01334        84%
1-5 min             4      0.01863        69%
5-30 min            2      0.01269        84%
over 2 h            1      0.05250         0%

a call after a long silence costs 3.7x a call in a busy stretch
```

The mechanism is not a mystery, and it is not a bug. It is just invisible.

## The benchmark: five providers, one fixed prefix, six idle gaps

Same 9.4k-token prefix, same question, only the waiting changes. Provider pinned on every call, because one model name on a router is served by several upstreams at different prices with separate caches. Run it yourself: [`experiments/cache-ttl.js`](experiments/cache-ttl.js).

| idle | OpenAI gpt-5.6-terra | Anthropic sonnet-5 (1h header) | Fireworks qwen3p7 | DeepSeek v4-flash | Google gemini-3.7-flash |
|---|---|---|---|---|---|
| 1 min | 100% | 100% | 98% | 80% | 0% |
| 5 min | 100% | 100% | 98% | 0% | 0% |
| 10 min | 100% | 100% | **0%** | 97% | 0% |
| 20 min | 100% | 100% | 0% | 89% | 0% |
| 30 min | **0%** | 100% | 0% | **0%** | 0% |
| 45 min | 0% | **100%** | 0% | 0% | 0% |
| cold vs warm call | $0.02362 / $0.00195 | $0.05564 / $0.00285 | (no cost returned) | $0.00106 / $0.00014 | $0.00709 flat |
| **price gap** | **12.1x** | **19.5x** | unknown | **7.6x** | none observed |

**Cache lifetime ranges from under 10 minutes to over an hour, depending only on who serves the model.** Fireworks drops the prefix between 5 and 10 minutes. OpenAI holds it 20 to 30. Anthropic, when you mark the blocks with `cache_control` and send the one-hour beta header, still had a full hit rate at 45 minutes. That is a spread of more than six to one, and none of it is in any documentation we could find.

The price gap between a warm and a cold call runs from 7.6x to 19.5x. The most expensive model punishes idling hardest: Anthropic's cold call costs $0.05564 against $0.00285 warm, so a Sonnet agent that answers a few times a day pays close to twenty times per call what the same agent would pay inside a busy conversation.

Two providers refused to behave, and that is a finding too. Google returned zero cached tokens on every probe once we pinned the upstream, though an unpinned run earlier had shown 43%, so its caching depends on where the request lands. DeepSeek alternated: 80% at one minute, nothing at five, 97% at ten, nothing at thirty. Neither is a number you can plan a budget around, and neither is visible unless you measure.

## Measured directly: two providers, two very different answers

Production data is noisy, so we also ran a controlled staircase: one fixed 9.4k-token prefix, probed after 1, 5, 10, 20, 30 and 45 minutes of silence. Same request every time, only the waiting changes. The script is in [`experiments/cache-ttl.js`](experiments/cache-ttl.js), so you can run it against your own provider.

| idle before probe | OpenAI (gpt-5.6-terra) | Fireworks (qwen3p7-plus) |
|---|---|---|
| 1 min | 100% cached, $0.00195 | 98% cached |
| 5 min | 100% cached, $0.00195 | 98% cached |
| 10 min | 100% cached, $0.00195 | **0%** |
| 20 min | 100% cached, $0.00195 | 0% |
| 30 min | **0%**, $0.02362 | 0% |
| 45 min | 0%, $0.02362 | 0% |

Caching is also switched on differently depending on who you talk to. OpenAI and Fireworks cache the prefix automatically. Anthropic caches only the blocks you explicitly mark with `cache_control`, and keeps them for 5 minutes unless you also send a beta header to extend it to an hour. An agent whose author never learned about that parameter pays full price on every call, forever, and nothing in the response ever mentions it.

Two findings, neither of them documented anywhere we could find:

**The same call costs 12x more after a pause.** On OpenAI a warm prefix is billed at $0.00195 and the identical request on a dead cache at $0.02362. Not 20% more. Twelve times. Production averages hide this because busy and quiet calls get mixed together; the effect only shows in full when you isolate the waiting.

**Cache lifetime differs by 3-4x between providers.** OpenAI holds the prefix somewhere between 20 and 30 minutes. Fireworks drops it between 5 and 10. An agent that gets a message every 8 minutes is permanently warm on one provider and permanently cold on the other, at no fault of its own. Nobody publishes this number, and it changes without announcement, which is precisely why the tool measures instead of assuming.

A caveat we have to state plainly: Fireworks returns token counts but no cost, so its prices here are computed from a table and cannot account for whatever discount it applies to cached tokens. The meter marks such rows `"cost_src": "estimated"` and the analyzer says so out loud. An estimate is an upper bound, never a receipt.

## Why this matters beyond your bill

The people who pay the idle tax hardest are the ones with the fewest users: a clinic assistant answering nine questions a day, a tutor bot in a village school, a support agent for a two-person business. Per unit of usefulness delivered, a small deployment pays roughly twice what a busy one pays. Inference economics quietly penalises exactly the projects that can least afford it.

## The second problem: nobody can see any of this

While measuring, we could not find anywhere to get the data from.

- **Platform logs are short.** Our host returns at most ~700 lines no matter what you ask for (`--lines 5000`, `--since 30d`, same result). That was 3 days of history for one agent, and zero calls for another. Everything older is simply gone.
- **Provider dashboards give you a total, not a breakdown.** OpenRouter returns lifetime spend on a normal key; the per-day activity endpoint answers `403: Only management keys can fetch activity for an account`.
- **A popular tracing tool reported our spend at roughly a third of the real figure.**
- **Some providers return no cost at all.** Fireworks returns token counts and nothing else, so the price has to be computed on your side from a table.

So the monthly invoice goes down while the cost per message goes up, and both look like good news. On agent B the per-message cost rose from $0.0465 to $0.0711 over two months, +53%, while the monthly total fell from $27.69 to $16.08. Nothing anywhere flagged this. It only shows up if someone writes the numbers down at the moment of the call.

That is all this tool does: write them down, then read them back to you in a way that makes the leak obvious.

## Install

Copy one file. There is no package to install and no service to sign up for.

**Node, without touching your code at all**

```
node --import ./node/auto.js app.js
```

That is the whole integration. It patches global `fetch`, meters every call that goes to a
known provider (OpenRouter, OpenAI, Anthropic, Google, Perplexity, xAI, DeepSeek, Mistral,
Fireworks, Together, Groq) and leaves everything else alone. Your code neither imports nor
calls anything.

A project that talks to a model from a dozen places would otherwise need a dozen edits, and
that is where a measuring tool dies unused. The patch runs in your process on purpose: the
stack is there, so each row can say which of your lines paid. A proxy would be easier to set
up and would see only HTTP, which is exactly the number nobody needs.

The response your code receives is untouched: the meter reads a clone, skips streamed answers
(they carry no usage block), and any failure inside it is swallowed rather than raised into
your request.

**Node, by hand** when you want your own tags, or when the call does not go through `fetch`

```js
import { meter, summary, setPrices } from './meter.js';

const t0 = Date.now();
const res = await fetch(endpoint, { method: 'POST', body: JSON.stringify(body) });
const json = await res.json();
meter(json, Date.now() - t0);   // <- the whole integration

// at the end of a cron run, so the numbers reach you instead of dying with the container
console.log(summary(RUN_STARTED));
```

**Python**

```python
import meter

t0 = time.monotonic()
r = client.chat.completions.create(model=m, messages=msgs)
meter.meter(r, int((time.monotonic() - t0) * 1000))
```

For providers that do not return a cost field, give it a price table once:

```python
meter.set_prices({"accounts/fireworks/models/qwen3p7-plus": (0.4, 1.6)})
```

**Read the numbers**

```
python analyze.py usage.jsonl
```

## What gets written

One JSON object per call:

```json
{"t":"2026-08-25T13:00:17","model":"openai/gpt-5.6-terra","provider":"OpenAI",
 "site":"src/llm.js:1021","chain":["src/llm.js:1021","src/llm.js:208","src/scan-once.js:625"],
 "in":18669,"hit":12202,"write":6464,"out":52,"reasoning":140,
 "cost":0.0231,"ms":842,"wasted":false}
```

Four fields are there because they hide real money:

- **`reasoning`** counts the model's internal thinking. It is billed as output and you never see it in the answer.
- **`wasted`** marks a call you paid for and threw away: an empty answer, or one cut off by the token limit before a retry. Retry logic is normal and often invisible in code review; the bill is not.
- **`site`** and **`chain`** say where in your code the call came from, captured automatically from the stack. One model serving a dozen features produces a dozen identical rows otherwise, and the total tells you nothing about which feature to fix. The chain matters because calls almost always pass through your own wrapper: the nearest frame is then the same line every time, and the frame that names the feature sits two or three levels up. Pass `site` yourself to override it, and `tool` to record which agent tool asked for the call.

Paths are relative to the working directory, and only file and line are kept: no function names, no arguments.

Never written: prompts, completions, user identifiers, tool arguments. The file holds counts and timings only, which is what makes it safe to run on someone else's data.

## Honesty notes

- The per-call table above is reconstructed: those logs carried token counts but no price, so cost was computed from the model's published rate (input, output, and cached input at 10% of input). Data collected by the meter itself carries the provider's own cost figure where the provider returns one.
- Cache lifetime measured on one provider by holding a fixed prefix and probing after set delays: alive at 20 minutes, dead at 30. Others differ, and providers change this without announcement. Measure yours; the tool exists so you can.
- The prefix is shared by every call to your agent, so live traffic warms the cache for your own experiments. There is no such thing as a clean measurement on a running system, and any honest report should say so.

## Where this is going

Measure first, then see, then act. We are at the end of the first step.

- **Keep the benchmark alive.** These numbers rot: providers change cache behaviour without announcing it. A weekly automated run across every provider, published here, costs cents and would be the only public source for figures that directly determine what a small agent pays.
- **Find out why the cache is missing, not just that it is.** The most common cause is not idling, it is a moving value at the front of the prompt: a date, a clock, a counter, a running total. One changing number in the prefix breaks the cache on every single call, forever, and nothing tells you. The meter sees every request, so it can point at the exact byte where the prefix stopped being stable.
- **Say whether keeping the cache warm is worth it.** Pinging a model to keep the prefix alive costs money too. With a real traffic profile the answer is arithmetic, not guesswork: worth it at one message every 25 minutes, pointless at one a day.
- **Batch scheduled work into warm windows.** Cron jobs that wake a cold model one at a time can often be grouped, saving money without touching the agent's logic.
- **Alert instead of report.** Cache degradation is silent. A hit rate that slid from 80% to zero should reach you the day it happens, not the month you next open a dashboard.
- **Reconcile against the provider's own invoice**, because tracing tools disagree with reality (one reported our spend at a third of the truth).
- **Local and on-device inference**, where the currency is electricity, time and someone's old phone rather than dollars.

**What this will not become:** a hosted dashboard with a subscription, or anything that ships your data to us. The file stays with its owner and holds only counters. The moment a tool starts collecting other people's telemetry, it stops being something you can put on a production system that handles real users.

## License

Apache 2.0.