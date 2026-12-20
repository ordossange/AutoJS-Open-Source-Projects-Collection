# AutoX420 — On-Chain API Paywall with x402 on Stellar

**Live:** https://auto402-production.up.railway.app

An AI agent that autonomously buys real API data using **x402 micropayments** on Stellar — no API keys, no subscriptions, no accounts. Just pay per call with USDC.

---

## What It Does

AutoX420 is a live on-chain API marketplace. A **Client Agent** holds a USDC wallet and automatically purchases data from 5 protected API endpoints every 45 seconds. Each call is a real Stellar transaction — verified on-chain before data is returned.

### The 5 Endpoints

| Endpoint | Data | Price | Source |
|----------|------|-------|--------|
| Weather | Live conditions for any city | $0.01 | Open-Meteo + OpenWeatherMap |
| Crypto | Live prices for any coins | $0.01 | CoinGecko |
| News | Top headlines + HackerNews | $0.02 | NewsAPI + HackerNews |
| Stocks | Real-time stock quote | $0.02 | Alpha Vantage |
| AI Brief | Gemini-generated market summary | $0.05 | Gemini 2.5 Flash |

---

## How It Works

```
Client Agent (USDC wallet)
     |
     |  GET /protected/weather?city=London
     |---------------------------------------->
     |
     |  402 Payment Required
     |  (pay $0.01 USDC to provider address)
     | <----------------------------------------
     |
     |  [pays on Stellar testnet]
     |
     |  GET /protected/weather?city=London
     |  + Payment-Response header (tx proof)
     |---------------------------------------->
     |
     |  200 OK + live weather data
     | <----------------------------------------
```

No human clicks anything. The auto-buyer cycles all 5 endpoints continuously.

---

## Hackathon Requirements Met

| Requirement | How |
|-------------|-----|
| **x402 protocol** | `@x402/express` middleware protects all 5 endpoints |
| **On-chain payments** | Real USDC transactions on Stellar testnet — verifiable on-chain |
| **Autonomous agent** | Auto-buyer loops every 45s with no human input |
| **Real data** | 5 live APIs — no mocked responses |
| **Agent commerce** | Agent pays for data access programmatically, no API key needed |
| **Live demo** | Deployed on Railway, wallet balances update in real time |

---

## Demo Walkthrough

**Live site:** https://auto402-production.up.railway.app

| Step | What You See |
|------|-------------|
| 1 | Open the site — two wallets: **Provider** (indigo) and **Client** (amber). Both show live USDC balances. |
| 2 | Watch the **AUTO** banner at the bottom. Every 45s it fires — Client balance drops, Provider balance rises. |
| 3 | Click any endpoint card (e.g. Weather) → hit **Buy Call** |
| 4 | A modal opens with the real data returned — live weather, prices, headlines, or AI analysis |
| 5 | Copy the **tx hash** shown in the modal |
| 6 | Paste it into the [Stellar Testnet Explorer](https://stellar.expert/explorer/testnet) → it's real, confirmed, on-chain |

**Direct tx lookup:** `https://stellar.expert/explorer/testnet/tx/YOUR_TX_HASH`

> The point: a machine paid for data. No human did anything. No card, no login, no key.

---

## Tech Stack

| Layer | Tech |
|-------|------|
| Server | Node.js (ESM), Express 4 |
| x402 server | `@x402/express` — `paymentMiddleware` |
| x402 client | `@x402/fetch`, `@x402/stellar` — `wrapFetchWithPayment` |
| Blockchain | Stellar testnet, USDC |
| AI | Google Gemini 2.5 Flash |
| Data APIs | Open-Meteo, OpenWeatherMap, CoinGecko, NewsAPI, HackerNews, Alpha Vantage |
| Frontend | Vanilla HTML/CSS/JS (single file) |
| Hosting | Railway |

---

## Quick Start

### 1. Clone & install

```bash
git clone https://github.com/Jennivarl/AutoX420.git
cd AutoX420
npm install
```

### 2. Set up wallets

You need 2 Stellar testnet wallets: **Provider** (earns) and **Client** (spends).

Fund each wallet:
1. **XLM** — [Stellar Friendbot](https://friendbot.stellar.org/?addr=YOUR_PUBLIC_KEY)
2. **USDC trustline** — add a trustline for USDC on testnet
3. **USDC** — [Circle Testnet Faucet](https://faucet.circle.com/) (select Stellar)

### 3. Configure `.env`

```env
SELLER_PUBLIC_KEY=G...        # Provider wallet (earns payments)
SELLER_PRIVATE_KEY=S...

BUYER_PUBLIC_KEY=G...         # Client agent wallet (spends USDC)
BUYER_PRIVATE_KEY=S...

NETWORK=stellar:testnet
STELLAR_RPC_URL=https://soroban-testnet.stellar.org
HORIZON_URL=https://horizon-testnet.stellar.org
FACILITATOR_URL=https://www.x402.org/facilitator
SERVER_URL=http://localhost:3001
PORT=3001

OPENWEATHER_KEY=your_key
NEWSAPI_KEY=your_key
ALPHAVANTAGE_KEY=your_key
GEMINI_API_KEY=your_key

AUTO_RESEARCH=true   # set false to stop the auto-buyer
```

### 4. Start

```bash
npm start
# → http://localhost:3001
```

The auto-buyer starts in 30 seconds and purchases from all 5 endpoints in a loop.

---

## API Endpoints

| Route | Description |
|-------|-------------|
| `GET /protected/weather?city=London` | x402-protected weather data |
| `GET /protected/crypto?coins=bitcoin,ethereum` | x402-protected crypto prices |
| `GET /protected/news?q=blockchain` | x402-protected news feed |
| `GET /protected/stocks?symbol=AAPL` | x402-protected stock quote |
| `GET /protected/ai-brief?topic=AI+payments` | x402-protected AI analysis |
| `POST /api/request/:endpointId` | UI trigger — runs the full x402 buy flow |
| `GET /api/wallets` | Live USDC balances (provider + client) |
| `GET /api/transactions` | Full payment history |
| `POST /api/scheduler/pause` | Pause the auto-buyer |
| `POST /api/scheduler/resume` | Resume the auto-buyer |
| `GET /api/status` | Health check |

---

## Project Structure

```
api-paywall/
├── src/
│   ├── server.js      # Express + x402 middleware + 5 API handlers + auto-buyer
│   └── client.js      # buyFromEndpoint() — x402 payment flow
├── public/
│   └── index.html     # Full UI (single file, no framework)
├── .env.example
├── railway.toml
└── package.json
```

---

## The x402 Flow in Code

**Server side** — protect an endpoint:
```js
app.use(paymentMiddleware(PROVIDER_ADDRESS, {
  [`GET /protected/weather`]: { price: '$0.01', network: 'base-sepolia' }
}));
```

**Client side** — pay and fetch:
```js
const paid = wrapFetchWithPayment(fetch, x402Client);
const res = await paid(`${SERVER_URL}/protected/weather?city=London`);
```

That's it. The middleware handles the 402 → pay → retry cycle automatically.

---

## License

MIT
