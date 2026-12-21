# KEYS.md — PolyClawster Project Keys
> ⚠️ PRIVATE — do not commit to public repo
> Last updated: 2026-03-03

---

## 🟢 Supabase (primary DB)
- **Project:** PolyClawster
- **Ref:** `hlcwzuggblsvcofwphza`
- **URL:** `https://hlcwzuggblsvcofwphza.supabase.co`
- **Dashboard:** https://supabase.REDACTED
- **Publishable key:** `REDACTED`
- **Secret key:** `REDACTED`
- **Anon (public JWT):** `REDACTED.REDACTED.REDACTED`
- **Service role JWT:** `REDACTED.REDACTED.REDACTED`

Tables: users, bets, signals, wallets, payouts, referrals
Used in: lib/db.js (all API files import this)

---

## 🟣 Vercel (frontend + API)
- **Project:** polyclawster
- **Project ID:** `REDACTED`
- **Team ID:** `REDACTED`
- **Token:** `REDACTED`
- **Dashboard:** https://vercel.com/virixl/polyclawster
- **Production URL:** https://polyclawster.com
- **Deploy:** manual via API (webhook broken) — see AGENTS.md

---

## 🐙 GitHub
- **Repo:** `al1enjesus/polyclawster`
- **Repo ID:** `1170503702`
- **Token:** `gh_REDACTED`
- Used for: pushing data.json, users.json fallback, triggering Vercel builds

---

## 🤖 Telegram Bot
- **Bot username:** @PolyClawsterBot
- **Token:** `8721816606:REDACTED`
- **Bot file:** `/workspace/tma/bot-v2.js`
- **pm2 name:** `polyclawster-bot`

---

## 🔷 Polygon Wallet (master trading wallet)
- **Address:** `REDACTED`
- **Network:** Polygon (MATIC/USDC)
- **File:** `REDACTED.json` (contains privateKey — NEVER share)
- **Current balance:** $0 USDC (needs top-up for real $1 demo grants)

---

## 🌐 Polymarket
- **API:** `https://data-api.polymarket.com`
- **CLOB API:** `https://clob.polymarket.com`
- **Gamma API:** `https://gamma-api.polymarket.com`
- **Wallet tracked:** `REDACTED`

---

## 📰 Perplexity (news/search)
- **API Key:** `REDACTED`
- **Models:** `sonar` (fast), `sonar-pro` (deeper)
- Used in: edge/modules/news.js

---

## 🔐 2Captcha
- **API Key:** `REDACTED`

---

## 🏗️ Infrastructure
- **VPS:** Docker container on `2a515138dbb9`
- **Internal API:** `172.17.0.8:3001`
- **pm2 processes:** `polyclawster-bot`, `deposit-watcher`, `edge-runner`
- **Persistent DB dir:** `/workspace/edge/db/`
- **Plan:** promo_monthly via GetClawster

---

## 📊 Supabase Tables Schema
```
users         id(bigint PK), username, address, demo_balance, total_deposited,
              total_pnl, ref_earned, ref_count, referral_code, onboarded
wallets       tg_id(FK→users), address, private_key_enc, network
bets          id, tg_id(FK), market, side, amount, price, payout, status,
              is_demo, signal_type, signal_score, created_at, resolved_at
signals       id, type, score, market, side, price, raw(jsonb), detected_at
referrals     referrer_id, referee_id, bonus_paid, bonus_amount(4.00),
              commission_rate(0.40)
payouts       id, tg_id, amount, reason, status, tx_hash
```

---

## 💰 Business Rules
- Platform fee: **5%** of profit only
- Referral bonus: **$4** per referred user who deposits ≥$10
- Referral commission: **40%** of platform fee from referral, forever
- Referred user gets: first month without fee
- Demo balance: **$1** granted on wallet creation
- Withdrawal minimum: **$10** via Polygon USDC

---

## 🌐 Domain
- **Domain:** PolyClawster.com
- **Registrar:** Namecheap
- **Target:** Vercel deployment (polyclawster.com)
