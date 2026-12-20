import express from "express";
import cors from "cors";
import dotenv from "dotenv";
import { Horizon } from "@stellar/stellar-sdk";
import { paymentMiddlewareFromConfig } from "@x402/express";
import { HTTPFacilitatorClient } from "@x402/core/server";
import { ExactStellarScheme } from "@x402/stellar/exact/server";
import { fileURLToPath } from "node:url";
import { join, dirname } from "node:path";

dotenv.config({ path: fileURLToPath(new URL("../.env", import.meta.url)), quiet: true });

// ─── Config ──────────────────────────────────────────────────────────────────
const PORT              = process.env.PORT || 3001;
const NETWORK           = process.env.NETWORK || "stellar:testnet";
const FACILITATOR_URL   = process.env.FACILITATOR_URL || "https://www.x402.org/facilitator";
const PROVIDER_ADDRESS  = process.env.SELLER_PUBLIC_KEY;
const BUYER_PUBLIC_KEY  = process.env.BUYER_PUBLIC_KEY;
const HORIZON_URL       = process.env.HORIZON_URL || "https://horizon-testnet.stellar.org";
const SELF_URL          = process.env.SERVER_URL || `http://localhost:${PORT}`;

const OPENWEATHER_KEY   = process.env.OPENWEATHER_KEY;
const NEWSAPI_KEY       = process.env.NEWSAPI_KEY;
const ALPHAVANTAGE_KEY  = process.env.ALPHAVANTAGE_KEY;
const GEMINI_API_KEY    = process.env.GEMINI_API_KEY;

// ─── API Catalogue ────────────────────────────────────────────────────────────
const ENDPOINTS = [
    {
        id: "weather",
        name: "Live Weather Data",
        price: "0.01",
        description: "Real-time weather for any city: temperature, humidity, wind, UV index and conditions. Dual-sourced from Open-Meteo + OpenWeatherMap for maximum accuracy.",
        category: "Environmental",
        sources: ["Open-Meteo", "OpenWeatherMap"],
        exampleParam: "city=London",
    },
    {
        id: "crypto",
        name: "Crypto Price Feed",
        price: "0.01",
        description: "Live prices, 24h change, market cap and volume for any cryptocurrency. No API key needed — served direct from CoinGecko.",
        category: "Financial",
        sources: ["CoinGecko"],
        exampleParam: "coins=bitcoin,ethereum,stellar",
    },
    {
        id: "news",
        name: "News Headlines",
        price: "0.02",
        description: "Breaking headlines for any topic from NewsAPI (global coverage) + HackerNews (tech/crypto). Returns latest 5 articles per source.",
        category: "Information",
        sources: ["NewsAPI", "HackerNews"],
        exampleParam: "q=blockchain+payments",
    },
    {
        id: "stocks",
        name: "Stock Market Data",
        price: "0.02",
        description: "Real-time stock quotes: price, open, high, low, volume, daily change for any ticker symbol. Powered by Alpha Vantage.",
        category: "Financial",
        sources: ["Alpha Vantage"],
        exampleParam: "symbol=AAPL",
    },
    {
        id: "ai-brief",
        name: "AI Intelligence Brief",
        price: "0.05",
        description: "Gemini 2.5 Flash generates a structured intelligence brief on any topic: summary, key insights, signals and a concrete recommendation.",
        category: "Intelligence",
        sources: ["Gemini 2.5 Flash"],
        exampleParam: "topic=Stellar+blockchain+payments",
    },
];

// ─── Transaction log ──────────────────────────────────────────────────────────
const transactions = [];
function logTransaction({ endpointId, param, buyerAddress, txHash }) {
    const ep = ENDPOINTS.find(e => e.id === endpointId);
    transactions.push({
        id: txHash || `tx_${Date.now()}`,
        endpoint: ep?.name || endpointId,
        endpointId,
        param: param || "",
        amount: ep?.price || "0",
        currency: "USDC",
        buyerAddress,
        providerAddress: PROVIDER_ADDRESS,
        timestamp: new Date().toISOString(),
        status: "completed",
    });
}

// ─── WMO weather code map ─────────────────────────────────────────────────────
const WMO = {
    0: "Clear sky", 1: "Mainly clear", 2: "Partly cloudy", 3: "Overcast",
    45: "Fog", 48: "Icy fog",
    51: "Light drizzle", 53: "Moderate drizzle", 55: "Heavy drizzle",
    61: "Slight rain", 63: "Moderate rain", 65: "Heavy rain",
    71: "Slight snow", 73: "Moderate snow", 75: "Heavy snow",
    80: "Slight showers", 81: "Moderate showers", 82: "Heavy showers",
    95: "Thunderstorm", 96: "Thunderstorm + hail", 99: "Severe thunderstorm",
};

// ─── API handlers ─────────────────────────────────────────────────────────────
async function handleWeather(req) {
    const city = req.query.city || req.query.q || "London";

    // Geocode via Open-Meteo (free, no key)
    const geoRes = await fetch(
        `https://geocoding-api.open-meteo.com/v1/search?name=${encodeURIComponent(city)}&count=1`
    );
    const geoData = await geoRes.json();
    const loc = geoData.results?.[0];
    if (!loc) throw new Error(`City not found: ${city}`);
    const { latitude, longitude, name, country } = loc;

    // Open-Meteo current conditions
    const omRes = await fetch(
        `https://api.open-meteo.com/v1/forecast?latitude=${latitude}&longitude=${longitude}` +
        `&current=temperature_2m,apparent_temperature,relative_humidity_2m,wind_speed_10m,weather_code,precipitation` +
        `&timezone=auto`
    );
    const omData = await omRes.json();
    const curr = omData.current || {};

    // OpenWeatherMap for pressure, visibility, sunrise/sunset
    let owm = null;
    try {
        const owmRes = await fetch(
            `https://api.openweathermap.org/data/2.5/weather?q=${encodeURIComponent(city)}&appid=${OPENWEATHER_KEY}&units=metric`
        );
        if (owmRes.ok) owm = await owmRes.json();
    } catch { /* non-fatal */ }

    return {
        location: { city: name, country, lat: latitude, lon: longitude },
        current: {
            temperature_c:   curr.temperature_2m,
            feels_like_c:    curr.apparent_temperature,
            humidity_pct:    curr.relative_humidity_2m,
            wind_kph:        curr.wind_speed_10m,
            precipitation_mm: curr.precipitation,
            condition:       WMO[curr.weather_code] || `Code ${curr.weather_code}`,
            pressure_hpa:    owm?.main?.pressure ?? null,
            visibility_m:    owm?.visibility ?? null,
            sunrise:         owm?.sys?.sunrise ? new Date(owm.sys.sunrise * 1000).toLocaleTimeString() : null,
            sunset:          owm?.sys?.sunset  ? new Date(owm.sys.sunset  * 1000).toLocaleTimeString() : null,
        },
        sources: ["Open-Meteo", "OpenWeatherMap"],
    };
}

async function handleCrypto(req) {
    const coins = (req.query.coins || "bitcoin,ethereum,stellar").toLowerCase().replace(/ /g, "");
    const res = await fetch(
        `https://api.coingecko.com/api/v3/coins/markets?vs_currency=usd&ids=${coins}` +
        `&order=market_cap_desc&per_page=10&page=1&sparkline=false&price_change_percentage=24h`
    );
    if (!res.ok) throw new Error(`CoinGecko ${res.status}`);
    const data = await res.json();
    return {
        prices: data.map(c => ({
            id:             c.id,
            symbol:         c.symbol.toUpperCase(),
            name:           c.name,
            price_usd:      c.current_price,
            change_24h_pct: c.price_change_percentage_24h?.toFixed(2),
            market_cap_usd: c.market_cap,
            volume_24h_usd: c.total_volume,
            high_24h:       c.high_24h,
            low_24h:        c.low_24h,
        })),
        timestamp: new Date().toISOString(),
        source: "CoinGecko",
    };
}

async function handleNews(req) {
    const q = req.query.q || req.query.query || "blockchain";
    const out = { query: q, articles: [], hackerNews: [] };

    // NewsAPI
    try {
        const naRes = await fetch(
            `https://newsapi.org/v2/everything?q=${encodeURIComponent(q)}&pageSize=5&sortBy=publishedAt&language=en&apiKey=${NEWSAPI_KEY}`
        );
        const naData = await naRes.json();
        out.articles = (naData.articles || []).slice(0, 5).map(a => ({
            title:       a.title,
            source:      a.source?.name,
            publishedAt: a.publishedAt,
            url:         a.url,
            description: a.description?.slice(0, 150),
        }));
    } catch (e) { out.newsApiError = e.message; }

    // HackerNews top stories
    try {
        const hnIds = await fetch("https://hacker-news.firebaseio.com/v0/topstories.json").then(r => r.json());
        const top5 = await Promise.all(
            hnIds.slice(0, 5).map(id =>
                fetch(`https://hacker-news.firebaseio.com/v0/item/${id}.json`).then(r => r.json())
            )
        );
        out.hackerNews = top5.filter(s => s?.title).slice(0, 3).map(s => ({
            title: s.title,
            score: s.score,
            url:   s.url || `https://news.ycombinator.com/item?id=${s.id}`,
            by:    s.by,
            time:  new Date(s.time * 1000).toISOString(),
        }));
    } catch (e) { out.hnError = e.message; }

    out.totalArticles = out.articles.length + out.hackerNews.length;
    out.sources = ["NewsAPI", "HackerNews"];
    return out;
}

async function handleStocks(req) {
    const symbol = (req.query.symbol || "AAPL").toUpperCase();
    const res = await fetch(
        `https://www.alphavantage.co/query?function=GLOBAL_QUOTE&symbol=${symbol}&apikey=${ALPHAVANTAGE_KEY}`
    );
    if (!res.ok) throw new Error(`Alpha Vantage ${res.status}`);
    const data = await res.json();
    const q = data["Global Quote"];
    if (!q?.["05. price"]) throw new Error("Symbol not found or API rate limit reached");
    return {
        symbol:            q["01. symbol"],
        price_usd:         parseFloat(q["05. price"]),
        open_usd:          parseFloat(q["02. open"]),
        high_usd:          parseFloat(q["03. high"]),
        low_usd:           parseFloat(q["04. low"]),
        prev_close_usd:    parseFloat(q["08. previous close"]),
        change_usd:        parseFloat(q["09. change"]),
        change_pct:        q["10. change percent"],
        volume:            parseInt(q["06. volume"]),
        latest_trading_day: q["07. latest trading day"],
        source: "Alpha Vantage",
    };
}

async function handleAiBrief(req) {
    const topic = req.query.topic || req.query.q || "AI payments on blockchain";
    if (!GEMINI_API_KEY) throw new Error("Gemini API key not configured");

    const res = await fetch(
        `https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=${GEMINI_API_KEY}`,
        {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({
                contents: [{
                    parts: [{
                        text: `You are an intelligence analyst. Generate a structured brief on: "${topic}". Return ONLY valid JSON (no markdown fences) with exactly: title (string), summary (2-3 sentences), keyInsights (array of 4 strings), signals (array of 3 short strings), recommendation (1 sentence), confidence (float 0-1).`,
                    }],
                }],
                generationConfig: { maxOutputTokens: 1024, temperature: 0.7 },
            }),
        }
    );
    if (!res.ok) throw new Error(`Gemini ${res.status}`);
    const data = await res.json();
    const parts = data.candidates?.[0]?.content?.parts ?? [];
    const part  = parts.find(p => !p.thought) ?? parts[0];
    const text  = part?.text;
    if (!text) throw new Error("Empty Gemini response");
    const clean = text.replace(/^```(?:json)?\n?/i, "").replace(/\n?```$/i, "").trim();
    return { ...JSON.parse(clean), topic, model: "Gemini 2.5 Flash", source: "Gemini AI" };
}

const HANDLERS = {
    weather:    handleWeather,
    crypto:     handleCrypto,
    news:       handleNews,
    stocks:     handleStocks,
    "ai-brief": handleAiBrief,
};

// ─── Express app ──────────────────────────────────────────────────────────────
const app = express();
app.use(cors());
app.use(express.json());

const __dirname = dirname(fileURLToPath(import.meta.url));
app.use(express.static(join(__dirname, "../public")));

// ─── x402 paywall ─────────────────────────────────────────────────────────────
const protectedRoutes = {};
for (const ep of ENDPOINTS) {
    protectedRoutes[`GET /protected/${ep.id}`] = {
        accepts: { scheme: "exact", price: `$${ep.price}`, network: NETWORK, payTo: PROVIDER_ADDRESS },
    };
}
const facilitator   = new HTTPFacilitatorClient({ url: FACILITATOR_URL });
const schemesConfig = [{ network: NETWORK, server: new ExactStellarScheme() }];
app.use(paymentMiddlewareFromConfig(protectedRoutes, facilitator, schemesConfig));

// ─── Protected endpoints ──────────────────────────────────────────────────────
for (const ep of ENDPOINTS) {
    app.get(`/protected/${ep.id}`, async (req, res) => {
        try {
            const data = await HANDLERS[ep.id](req);
            res.json({
                success:    true,
                endpoint:   ep.name,
                endpointId: ep.id,
                paid:       `${ep.price} USDC`,
                data,
                timestamp:  new Date().toISOString(),
            });
        } catch (err) {
            console.error(`[${ep.id}] error:`, err.message);
            res.status(500).json({ success: false, error: err.message });
        }
    });
}

// ─── Public REST API ──────────────────────────────────────────────────────────
app.get("/api/endpoints",    (_req, res) => res.json(ENDPOINTS));
app.get("/api/transactions", (_req, res) => res.json(transactions));
app.get("/api/status", (_req, res) => res.json({
    endpoints: ENDPOINTS.length, network: NETWORK, healthy: true, uptime: process.uptime(),
}));

app.get("/api/wallets", async (_req, res) => {
    const horizon = new Horizon.Server(HORIZON_URL);
    async function getBal(address) {
        if (!address) return "0.00";
        try {
            const acct = await horizon.loadAccount(address);
            return acct.balances.find(b => b.asset_type !== "native" && b.asset_code === "USDC")?.balance || "0.0000000";
        } catch { return "0.00"; }
    }
    const [providerBal, clientBal] = await Promise.all([getBal(PROVIDER_ADDRESS), getBal(BUYER_PUBLIC_KEY)]);
    res.json([
        { role: "provider", name: "API Provider",  address: PROVIDER_ADDRESS, balance: providerBal, note: "Earns USDC per API call via x402 paywall." },
        { role: "client",   name: "Client Agent",  address: BUYER_PUBLIC_KEY, balance: clientBal,   note: "Autonomous agent that pays per call. Keypair in .env." },
    ]);
});

// ─── Trigger buy from client agent ────────────────────────────────────────────
app.post("/api/request/:endpointId", async (req, res) => {
    const { endpointId } = req.params;
    const ep = ENDPOINTS.find(e => e.id === endpointId);
    if (!ep) return res.status(404).json({ error: `Endpoint "${endpointId}" not found.` });

    const param = req.body?.param || req.query.q || ep.exampleParam || "";
    try {
        const { buyFromEndpoint } = await import("./client.js");
        const result = await buyFromEndpoint(endpointId, param, SELF_URL);
        logTransaction({ endpointId, param, buyerAddress: result._buyer, txHash: result._txHash });
        res.json(result);
    } catch (err) {
        console.error(`[Server] /api/request/${endpointId} error:`, err.message);
        res.status(500).json({ error: err.message });
    }
});

// ─── Scheduler pause / resume ──────────────────────────────────────────────────
let _schedulerPaused = false;
app.post("/api/scheduler/pause",  (_req, res) => { _schedulerPaused = true;  res.json({ paused: true }); });
app.post("/api/scheduler/resume", (_req, res) => { _schedulerPaused = false; res.json({ paused: false }); });

// ─── Autonomous buyer scheduler ───────────────────────────────────────────────
const AUTO_CYCLE = ["weather", "crypto", "news", "stocks", "ai-brief"];
const AUTO_PARAMS = {
    weather:    "city=London",
    crypto:     "coins=bitcoin,ethereum,stellar",
    news:       "q=AI+blockchain",
    stocks:     "symbol=AAPL",
    "ai-brief": "topic=machine+payments+Stellar",
};
let _autoCount = 0;

async function _runAuto() {
    if (_schedulerPaused) { console.log("[AutoAgent] Paused — skipping"); return; }
    const endpointId = AUTO_CYCLE[_autoCount % AUTO_CYCLE.length];
    const param      = AUTO_PARAMS[endpointId];
    _autoCount++;
    console.log(`\n[AutoAgent] Buy #${_autoCount}: ${endpointId} (${param})`);
    try {
        const { buyFromEndpoint } = await import("./client.js");
        const result = await buyFromEndpoint(endpointId, param, SELF_URL);
        logTransaction({ endpointId, param, buyerAddress: result._buyer, txHash: result._txHash });
        console.log(`[AutoAgent] ✓ txHash=${result._txHash}`);
    } catch (e) {
        console.warn(`[AutoAgent] ✗ ${e.message}`);
    }
}

if (process.env.AUTO_RESEARCH !== "false") {
    setTimeout(() => { _runAuto(); setInterval(_runAuto, 45_000); }, 30_000);
    console.log("[AutoAgent] Scheduler ENABLED — fires in 30s then every 45s");
}

// ─── Start ────────────────────────────────────────────────────────────────────
app.listen(Number(PORT), () => {
    console.log(`
  ╔══════════════════════════════════════════════╗
  ║       API PAYWALL — x402 · Stellar           ║
  ║  Listening at http://localhost:${PORT}           ║
  ╚══════════════════════════════════════════════╝
  Protected: ${ENDPOINTS.map(e => `/protected/${e.id}`).join("  ")}
  `);
});
