# Studio10N AI Outreach Pipeline

An agent-orchestrated cold-introspection system that discovers prospects, enriches them with real contact intelligence, personalizes outreach, sends through SMTP with built-in safety guardrails, and automatically follows up.

Built and run in production by **Oluwafemi "Jerry" Akinyele** ([jerry10n.dev](https://jerry10n.dev)) to scale cold outreach for his agency, Studio10N — 1,500+ monthly touches on autopilot.

## How it works

The master orchestrator `pipeline.js` chains six agentic steps, each a single-purpose script with a CLI:

```
Discovery    find-social-prospects.js   Exa.ai neural search, 82 rotating queries,
             (or curate-prospects.js)   60-day freshness cutoff, deduped against
                                        a seen-domains cache
     │
Social hook  social-research.js         Brave Search → per-prospect metrics table
     │                                      + narrative hook
Contact      brave-enrich.js            Names + email guesses the likely
enrichment                                  decision-maker
     │
Verify       scrape-emails.js           Crawls 7 paths per website → replaces
             (optional)                    guessed emails with real published ones
     │
Build        build-prospects.js         Routes prospects → email CSV or WhatsApp,
                                        assigns template by industry
     │
Send         send.js                    SMTP: 20/day cap, 8s delay, circuit breaker
                                        after 5 failures, tracking pixel (opens)
     │
Followup     followup.js                4+ days later; skips replied/sent contacts
```

Wire the WhatsApp leg:

```
whatsapp-auto.js   Puppeteer session on WhatsApp Web, randomized delays,
                   hard cap of 5 messages before a break
```

## Orchestration

- `node pipeline.js` — full live run (discovery → research → enrich → verify → build → send → followup)
- `node pipeline.js --dry-run` — preview every step, send nothing
- `node pipeline.js --social` / `--places` — force a discovery source
- `node pipeline.js --skip-discovery` — reuse existing `prospects-raw.csv`
- `node pipeline.js --batch 10` — override the daily send cap
- `bash cron-setup.sh` — installs a Mon–Fri 09:00 WAT cron job (idempotent)

Streams every step to `pipeline-log.txt`; step failures that are non-fatal are logged as warnings and skipped, fatal ones abort the run (30-min timeout per step).

## Guardrails (the "agent watching itself")

| Failure seen in the field | Fix shipped in this repo |
|---|---|
| Guessed emails bouncing | `scrape-emails.js` crawls the site and swaps in real published emails |
| Gmail flagging bursts | 20/day cap, 8s delay, monotonic per-day send |
| Runaway sends / bad SMTP | Circuit breaker halts batch after `CIRCUIT_BREAKER_LIMIT` (5) failures |
| Re-contacting stale/dead companies | `seen-domains.json` cache + 60-day freshness cutoff |
| Sending to people who already replied | `sent-log.csv` + followup skip logic |
| Testing safely | `--dry-run` on every step; `--test` sends to your own inbox |

## Setup

```bash
npm install
cp .env.example .env.local   # fill in SMTP + API keys
node pipeline.js --dry-run   # preview before your first live run
```

Copy `.env.local` with at minimum `SMTP_*`, then use the placeholders in `.env.example` for Exa/Brave keys. All runtime data (prospect CSVs, logs) is gitignored — the repo ships code only.

## Tech

Node.js, no agent frameworks — plain orchestrated modules. Deps: `exa-js` (neural search), `nodemailer` (SMTP), `puppeteer` (WhatsApp Web), `xlsx` (outreach workbook export).

## Contents

| Purpose | Files |
|---|---|
| Orchestrator | `pipeline.js` |
| Discovery | `find-social-prospects.js`, `curate-prospects.js`, `social-listen.js` |
| Enrichment | `social-research.js`, `brave-enrich.js`, `research-imports.js` |
| Verification | `scrape-emails.js` |
| Build / routing | `build-prospects.js`, `generate-outreach-xlsx.js`, `import-xlsx.js` |
| Send | `send.js`, `prepare-followups.js`, `followup.js`, `sequence-runner.js`, `templates.js`, `followup-opens.js` |
| Inbound | `inbound-respond.js` |
| WhatsApp | `whatsapp-auto.js`, `whatsapp-send.js` |
| Ops | `cron-setup.sh`, `workflow-map.md` |

## Ethical note

This pipeline respects `sent-log.csv` / `seen-domains.json` so no one is contacted twice, applies a daily send cap to avoid mailbox abuse, and complies with the sender-warm-up practices we run (never scraping private data — only public contact info).