// Exchange rates + user settings, used by the popup.
//
// PRIVACY: the only network traffic this extension makes is the rate download below:
// a plain GET of a public, static USD rate table. No page content, URL, price, setting,
// cookie or identifier is ever sent. Settings are kept in chrome.storage.local (this device
// only; NOT synced to any account or server).
export const DEFAULT_SETTINGS = {
  target: null,    // currency to convert into; null = guess from browser region on first run
  markup: 0,       // extra % on top of mid-market rate (bank card fees etc.)
  dollar: 'auto',  // what a bare "$" means: 'auto' or a code like 'USD'
};

const CACHE_KEY = 'moneyme_rates';
const MAX_AGE_MS = 6 * 60 * 60 * 1000; // refresh every 6 hours

const REGION_CURRENCY = {
  US: 'USD', GB: 'GBP', IN: 'INR', BD: 'BDT', PK: 'PKR', LK: 'LKR', NP: 'NPR', CA: 'CAD', AU: 'AUD',
  NZ: 'NZD', SG: 'SGD', HK: 'HKD', JP: 'JPY', CN: 'CNY', KR: 'KRW', TW: 'TWD', MY: 'MYR', TH: 'THB',
  ID: 'IDR', PH: 'PHP', VN: 'VND', AE: 'AED', SA: 'SAR', QA: 'QAR', KW: 'KWD', EG: 'EGP', NG: 'NGN',
  ZA: 'ZAR', TR: 'TRY', RU: 'RUB', UA: 'UAH', PL: 'PLN', CZ: 'CZK', HU: 'HUF', RO: 'RON', SE: 'SEK',
  NO: 'NOK', DK: 'DKK', CH: 'CHF', IL: 'ILS', BR: 'BRL', MX: 'MXN', AR: 'ARS', CL: 'CLP', CO: 'COP',
  PE: 'PEN', KZ: 'KZT', DE: 'EUR', FR: 'EUR', ES: 'EUR', IT: 'EUR', NL: 'EUR', BE: 'EUR', AT: 'EUR',
  IE: 'EUR', PT: 'EUR', FI: 'EUR', GR: 'EUR',
};

export function guessHomeCurrency() {
  for (const lang of navigator.languages || [navigator.language]) {
    const region = lang.split('-')[1]?.toUpperCase();
    if (region && REGION_CURRENCY[region]) return REGION_CURRENCY[region];
  }
  return 'USD';
}

const CODE_RE = /^[A-Z]{3}$/;

// Only ever keep well-formed values, whatever is in storage.
function cleanSettings(s) {
  const out = { ...DEFAULT_SETTINGS };
  if (CODE_RE.test(s?.target)) out.target = s.target;
  const m = Number(s?.markup);
  if (isFinite(m)) out.markup = Math.min(50, Math.max(0, m));
  if (s?.dollar === 'auto' || CODE_RE.test(s?.dollar)) out.dollar = s.dollar;
  return out;
}

export async function getSettings() {
  const { settings } = await chrome.storage.local.get('settings');
  const merged = cleanSettings(settings);
  if (!merged.target) merged.target = guessHomeCurrency();
  return merged;
}

export async function saveSettings(patch) {
  const current = await getSettings();
  const settings = cleanSettings({ ...current, ...patch });
  await chrome.storage.local.set({ settings });
  return settings;
}

// Fetch with no cookies, no referrer and no cache sharing: the server learns nothing but
// that someone asked for the public rate table.
const FETCH_OPTS = { credentials: 'omit', referrerPolicy: 'no-referrer', cache: 'no-store', redirect: 'error' };

async function getJson(url) {
  const res = await fetch(url, FETCH_OPTS);
  if (!res.ok) throw new Error(`HTTP ${res.status}`);
  return res.json();
}

// Keep only 3-letter codes with sane positive numbers; anything else is dropped.
function cleanRates(raw, upper = false) {
  const rates = {};
  for (const [k, v] of Object.entries(raw || {})) {
    const code = upper ? k.toUpperCase() : k;
    if (CODE_RE.test(code) && typeof v === 'number' && isFinite(v) && v > 0 && v < 1e9) rates[code] = v;
  }
  if (!rates.EUR || Object.keys(rates).length < 50) throw new Error('Rate data looks wrong');
  rates.USD = 1;
  return rates;
}

// Returns { base: 'USD', rates: { EUR: 0.89, ... }, updated, source, fetchedAt, stale? }
export async function getRates({ force = false } = {}) {
  const { [CACHE_KEY]: cached } = await chrome.storage.local.get(CACHE_KEY);
  if (!force && cached && Date.now() - cached.fetchedAt < MAX_AGE_MS) return cached;
  try {
    const fresh = await fetchRates();
    await chrome.storage.local.set({ [CACHE_KEY]: fresh });
    return fresh;
  } catch (err) {
    if (cached) return { ...cached, stale: true }; // offline: use old rates
    throw err;
  }
}

async function fetchRates() {
  const now = Date.now();
  const sane = (t) => (isFinite(t) && t > 0 && t <= now + 864e5 ? t : now);
  try {
    const json = await getJson('https://open.er-api.com/v6/latest/USD');
    if (json.result !== 'success') throw new Error('bad response');
    return {
      base: 'USD',
      rates: cleanRates(json.rates),
      updated: sane(Number(json.time_last_update_unix) * 1000),
      source: 'open.er-api.com',
      fetchedAt: now,
    };
  } catch {
    // Fallback: fawazahmed0 currency-api (lowercase keys, daily updates)
    const json = await getJson('https://cdn.jsdelivr.net/npm/@fawazahmed0/currency-api@latest/v1/currencies/usd.min.json');
    return {
      base: 'USD',
      rates: cleanRates(json.usd, true),
      updated: sane(Date.parse(json.date)),
      source: 'fawazahmed0/currency-api',
      fetchedAt: now,
    };
  }
}
