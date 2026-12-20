# Studio10n — Outreach Workflow Map & Automation Opportunities

## Current Pipeline Flow

```
┌─────────────────────────────────────────────────────────────────┐
│                    DISCOVERY (Automated)                         │
│                                                                 │
│  find-social-prospects.js ──→ prospects-raw.csv                 │
│  • Exa.ai neural search (82 queries, daily rotation)            │
│  • Filters sent domains + seen domains                          │
│  • 60-day date cutoff for freshness                             │
│  Flags: --all (skip rotation), --fresh (clear seen cache)       │
│                                                                 │
│  ALT: curate-prospects.js (Google Places API)                   │
│  ALT: social-listen.js (intent-based "looking for videographer")│
└──────────────────────────┬──────────────────────────────────────┘
                           │
                           ▼
┌─────────────────────────────────────────────────────────────────┐
│                   ENRICHMENT (Automated)                         │
│                                                                 │
│  social-research.js ──→ prospects-social.json                   │
│  • Brave Search: followers, platform, video, campaigns          │
│  • Generates HTML hook (metrics table + narrative)              │
│  • Cached by domain (doesn't re-research known domains)         │
│                                                                 │
│  brave-enrich.js ──→ prospects-with-emails.csv                  │
│  • Brave Search: CEO/marketing director name + email guess      │
│  • SMTP verification of email patterns                          │
│  • Merges (appends new, preserves existing)                     │
│                                                                 │
│  scrape-emails.js ──→ updates prospects-with-emails.csv         │
│  • Crawls 7 paths per website for published emails              │
│  • Priority: info@ > hello@ > contact@ > named                 │
│  • Replaces guessed emails with real scraped ones               │
│  Flags: --dry-run, --max N                                      │
└──────────────────────────┬──────────────────────────────────────┘
                           │
                           ▼
┌─────────────────────────────────────────────────────────────────┐
│                    BUILD (Automated)                             │
│                                                                 │
│  build-prospects.js ──→ prospects.csv + whatsapp-messages.csv   │
│  • Reads enriched data, filters out sent domains                │
│  • Assigns template by industry (branded/social/fear/proof)     │
│  • Injects {{hook}} HTML from social research                   │
│  • Splits: email prospects → CSV, phone prospects → WA CSV      │
└──────────────────────────┬──────────────────────────────────────┘
                           │
                    ┌──────┴──────┐
                    ▼             ▼
┌──────────────────────┐  ┌──────────────────────┐
│   EMAIL (Automated)  │  │  WHATSAPP (Manual)   │
│                      │  │                      │
│  send.js             │  │  whatsapp-auto.js    │
│  • SMTP batch send   │  │  • Puppeteer WA Web  │
│  • 8s delay between  │  │  • Session in        │
│  • Circuit breaker   │  │    .wa-session/      │
│  • Tracking pixel    │  │  • Random delays     │
│  • --send --batch 20 │  │  • Break after 5     │
│                      │  │                      │
│  ──→ sent-log.csv    │  │  ──→ whatsapp-log.csv│
└──────────┬───────────┘  └──────────────────────┘
           │
           ▼ (4+ days later)
┌──────────────────────┐
│  FOLLOWUP (Automated)│
│                      │
│  followup.js         │
│  • Checks sent-log   │
│  • Sends 2nd email   │
│  • --send flag       │
│  ──→ sent-log.csv    │
└──────────────────────┘
```

## Orchestrator
**pipeline.js** — runs all steps sequentially, logs to pipeline-log.txt
Flags: `--dry-run`, `--social`, `--places`, `--skip-discovery`, `--batch N`

---

## Automation Opportunities

### HIGH IMPACT — Build Now

| # | What | Current State | Automation | Impact |
|---|------|--------------|------------|--------|
| 1 | **Reply detection** | No way to know if prospect replied | IMAP polling on Hello@studio10n.com → mark "replied" in sent-log → exclude from followups | Stop annoying prospects who already responded |
| 2 | **Bounce handling** | Bad emails waste sends | Log SMTP failures → auto-remove from future runs | Higher deliverability, cleaner list |
| 3 | **Scrape-emails in pipeline** | Runs separately, not in pipeline.js | Add as step between brave-enrich and build-prospects | Real emails > guessed emails automatically |
| 4 | **Daily cron schedule** | Manual trigger via Electron app | Cron: pipeline.js at 8 AM, followup.js at 4 PM | Runs while you sleep |
| 5 | **AI-generated hooks** | Static template hooks from social research | Claude API: generate personalized opening line per prospect using their website/social data | 3-5x better open rates |

### MEDIUM IMPACT — Build Next

| # | What | Current State | Automation | Impact |
|---|------|--------------|------------|--------|
| 6 | **LinkedIn scraping → enrichment** | Not built | Apify LinkedIn scraper → extract decision makers → email enrichment → prospects.csv | Higher quality contacts with real names |
| 7 | **Content repurposing pipeline** | Manual posting | n8n: one video → YouTube + TikTok + IG Reels + LinkedIn + Twitter clips | 1 shoot = 20+ pieces of content |
| 8 | **AI ad dashboard** | No tracking | Track email opens (pixel exists), clicks, replies → real-time dashboard | Know what's working |
| 9 | **Facebook custom audiences** | Not built | Export sent-log emails → upload to Facebook → create lookalike audience | Retarget warm leads with ads |
| 10 | **Multi-agent content system** | Not built | Researcher → Writer → Editor → Publisher agents | Scale content production |

### LOW EFFORT — Quick Wins

| # | What | How | Time |
|---|------|-----|------|
| 11 | Integrate scrape-emails into pipeline.js | Add 5 lines to pipeline.js after brave-enrich step | 5 min |
| 12 | Add `--scrape` flag to pipeline.js | Optional website scraping during pipeline run | 5 min |
| 13 | WhatsApp auto-send after email batch | Add whatsapp-auto.js call to pipeline.js | 10 min |
| 14 | Slack/WhatsApp notification on pipeline complete | curl webhook at end of pipeline.js | 10 min |
| 15 | Template A/B testing | Track open rates by template, auto-shift to winners | 30 min |

---

## Data Flow Summary

```
INPUTS                          PROCESSING                      OUTPUTS
─────────                       ──────────                      ───────
Exa.ai API ──────┐
Google Places ───┤              ┌─── social-research.js
Brave Search ────┤──→ raw ──→──┤                                prospects.csv (email)
Website scraping ┤              ├─── brave-enrich.js             whatsapp-messages.csv
                 │              ├─── scrape-emails.js            sent-log.csv
                 │              └─── build-prospects.js          whatsapp-log.csv
                 │                                               pipeline-log.txt
                 └──→ sent-log.csv (feedback loop: skip sent)
```

## Environment & Config

| Variable | Purpose | Used By |
|----------|---------|---------|
| EXA_API_KEY | Exa.ai discovery | find-social-prospects.js |
| BRAVE_SEARCH_API_KEY | Brave Search | brave-enrich.js, social-research.js |
| GOOGLE_PLACES_API_KEY | Google Places | curate-prospects.js |
| SMTP_HOST/PORT/USER/PASS | Email sending | send.js, followup.js |
| SEND_DELAY_MS | Delay between emails (default: 8000ms) | send.js |
| CIRCUIT_BREAKER_LIMIT | Max SMTP failures (default: 5) | send.js |
