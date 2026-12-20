#!/usr/bin/env node
/**
 * scraper.js  -  Unified smart web scraper for Studio10n outreach pipeline
 *
 * Routing strategy (cheapest → most powerful):
 *   1. Direct fetch           -  free, fast, works on ~60% of sites
 *   2. ScrapingDog            -  cheapest paid tier, basic bot protection
 *   3. ScrapingAnt            -  headless Chrome, JS-heavy SPAs
 *   4. Scrapestack            -  100M+ residential proxy pool, highest success rate
 *
 * Each service is tried in order until one succeeds or all fail.
 * Pass { js: true } to skip direct fetch and start from ScrapingAnt.
 * Pass { bulk: true } to go straight to Scrapestack.
 * Pass { service: 'dog'|'ant'|'stack' } to force a specific service.
 *
 * Usage (as module):
 *   const { scrape, scrapeText } = require('./scraper');
 *   const html = await scrape('https://example.com');
 *   const text = await scrapeText('https://example.com/about');
 *
 * Usage (CLI test):
 *   node scraper.js https://example.com
 *   node scraper.js https://example.com --js
 *   node scraper.js https://example.com --service ant
 */

'use strict';

const fs   = require('fs');
const path = require('path');

// ─── Load env ─────────────────────────────────────────────────────────────────
const ENV_PATH = path.join(__dirname, '.env.local');
if (fs.existsSync(ENV_PATH)) {
  for (const line of fs.readFileSync(ENV_PATH, 'utf-8').split('\n')) {
    const t = line.trim();
    if (!t || t.startsWith('#')) continue;
    const idx = t.indexOf('=');
    if (idx < 0) continue;
    const k = t.slice(0, idx).trim();
    const v = t.slice(idx + 1).trim();
    if (!process.env[k]) process.env[k] = v;
  }
}

// ─── API credentials ──────────────────────────────────────────────────────────
const KEYS = {
  scrapestack: process.env.SCRAPESTACK_KEY  || '',
  scrapingant: process.env.SCRAPINGANT_KEY  || '',
  scrapingdog: process.env.SCRAPINGDOG_KEY  || '',
};

// ─── Browser-hint domains (skip direct fetch, use headless Chrome) ────────────
const JS_HEAVY_PATTERNS = [
  /linkedin\.com/,
  /instagram\.com/,
  /twitter\.com/,
  /x\.com/,
  /facebook\.com/,
  /react\.app/,
  /\.vercel\.app/,
  /\.netlify\.app/,
  /webflow\.io/,
  /squarespace\.com/,
];

function needsJs(url) {
  return JS_HEAVY_PATTERNS.some(p => p.test(url));
}

// ─── Request timeout helper ───────────────────────────────────────────────────
async function fetchWithTimeout(url, opts = {}, timeoutMs = 15000) {
  const ctrl = new AbortController();
  const timer = setTimeout(() => ctrl.abort(), timeoutMs);
  try {
    const res = await fetch(url, { ...opts, signal: ctrl.signal });
    return res;
  } finally {
    clearTimeout(timer);
  }
}

// ─── Service implementations ──────────────────────────────────────────────────

/** 1. Direct fetch  -  no proxy */
async function fetchDirect(url) {
  const res = await fetchWithTimeout(url, {
    headers: {
      'User-Agent':      'Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/122.0.0.0 Safari/537.36',
      'Accept':          'text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8',
      'Accept-Language': 'en-US,en;q=0.9',
      'Accept-Encoding': 'gzip, deflate, br',
      'Cache-Control':   'no-cache',
      'DNT':             '1',
    },
  }, 12000);
  if (!res.ok) throw new Error(`HTTP ${res.status}`);
  return res.text();
}

/** 2. ScrapingDog  -  https://api.scrapingdog.com */
async function fetchScrapingDog(url, opts = {}) {
  if (!KEYS.scrapingdog) throw new Error('SCRAPINGDOG_KEY not set');
  const params = new URLSearchParams({
    api_key: KEYS.scrapingdog,
    url,
    dynamic: opts.js ? 'true' : 'false',
    premium: opts.premium ? 'true' : 'false',
  });
  const endpoint = `https://api.scrapingdog.com/scrape?${params}`;
  const res = await fetchWithTimeout(endpoint, {}, 30000);
  if (!res.ok) {
    const body = await res.text().catch(() => '');
    throw new Error(`ScrapingDog ${res.status}: ${body.slice(0, 120)}`);
  }
  return res.text();
}

/** 3. ScrapingAnt  -  https://api.scrapingant.com (headless Chrome) */
async function fetchScrapingAnt(url, opts = {}) {
  if (!KEYS.scrapingant) throw new Error('SCRAPINGANT_KEY not set');
  const params = new URLSearchParams({
    url,
    'x-api-key':    KEYS.scrapingant,
    browser:        opts.noJs ? 'false' : 'true',
    proxy_type:     opts.residential ? 'residential' : 'datacenter',
    return_page_source: 'true',
  });
  if (opts.waitFor) params.set('wait_for_selector', opts.waitFor);
  const endpoint = `https://api.scrapingant.com/v2/general?${params}`;
  const res = await fetchWithTimeout(endpoint, {}, 45000);
  if (!res.ok) {
    const body = await res.text().catch(() => '');
    throw new Error(`ScrapingAnt ${res.status}: ${body.slice(0, 120)}`);
  }
  return res.text();
}

/** 4. Scrapestack  -  https://api.scrapestack.com (residential proxy pool) */
async function fetchScrapestack(url, opts = {}) {
  if (!KEYS.scrapestack) throw new Error('SCRAPESTACK_KEY not set');
  const params = new URLSearchParams({
    access_key:      KEYS.scrapestack,
    url,
    render_js:       opts.js ? '1' : '0',
    residential:     opts.residential ? '1' : '0',
    device_type:     opts.mobile ? 'mobile' : 'desktop',
    follow_redirect: '1',
  });
  const endpoint = `http://api.scrapestack.com/scrape?${params}`;
  const res = await fetchWithTimeout(endpoint, {}, 60000);
  if (!res.ok) {
    const body = await res.text().catch(() => '');
    throw new Error(`Scrapestack ${res.status}: ${body.slice(0, 120)}`);
  }
  return res.text();
}

// ─── Main scrape function ─────────────────────────────────────────────────────
/**
 * Scrape a URL and return the HTML string.
 *
 * @param {string} url
 * @param {object} opts
 *   opts.js         {boolean}   -  force JS rendering
 *   opts.bulk       {boolean}   -  skip direct + dog, go straight to Scrapestack
 *   opts.service    {string}    -  force 'direct'|'dog'|'ant'|'stack'
 *   opts.residential{boolean}   -  use residential proxies on ScrapingAnt/Scrapestack
 *   opts.verbose    {boolean}   -  log which service was used
 */
async function scrape(url, opts = {}) {
  const isJsHeavy = opts.js || needsJs(url);
  const forced    = opts.service;

  // Build attempt chain
  const chain = [];

  if (forced) {
    switch (forced) {
      case 'direct': chain.push({ name: 'direct',     fn: () => fetchDirect(url) }); break;
      case 'dog':    chain.push({ name: 'ScrapingDog', fn: () => fetchScrapingDog(url, opts) }); break;
      case 'ant':    chain.push({ name: 'ScrapingAnt', fn: () => fetchScrapingAnt(url, opts) }); break;
      case 'stack':  chain.push({ name: 'Scrapestack', fn: () => fetchScrapestack(url, opts) }); break;
    }
  } else if (opts.bulk) {
    // Bulk mode: Scrapestack first (largest proxy pool), ant as fallback
    if (KEYS.scrapestack) chain.push({ name: 'Scrapestack', fn: () => fetchScrapestack(url, { ...opts, residential: true }) });
    if (KEYS.scrapingant) chain.push({ name: 'ScrapingAnt',  fn: () => fetchScrapingAnt(url, opts) });
    if (KEYS.scrapingdog) chain.push({ name: 'ScrapingDog',  fn: () => fetchScrapingDog(url, opts) });
  } else if (isJsHeavy) {
    // JS-heavy: skip direct, start with ScrapingAnt (headless Chrome)
    if (KEYS.scrapingant) chain.push({ name: 'ScrapingAnt',  fn: () => fetchScrapingAnt(url, opts) });
    if (KEYS.scrapingdog) chain.push({ name: 'ScrapingDog',  fn: () => fetchScrapingDog(url, { ...opts, js: true }) });
    if (KEYS.scrapestack) chain.push({ name: 'Scrapestack',  fn: () => fetchScrapestack(url, { ...opts, js: true }) });
  } else {
    // Standard: direct first, then paid services
    chain.push({ name: 'direct', fn: () => fetchDirect(url) });
    if (KEYS.scrapingdog) chain.push({ name: 'ScrapingDog', fn: () => fetchScrapingDog(url, opts) });
    if (KEYS.scrapingant) chain.push({ name: 'ScrapingAnt', fn: () => fetchScrapingAnt(url, opts) });
    if (KEYS.scrapestack) chain.push({ name: 'Scrapestack', fn: () => fetchScrapestack(url, opts) });
  }

  if (chain.length === 0) {
    throw new Error('No scraping services configured. Set SCRAPINGDOG_KEY, SCRAPINGANT_KEY, or SCRAPESTACK_KEY in .env.local');
  }

  let lastErr;
  for (const { name, fn } of chain) {
    try {
      const html = await fn();
      if (opts.verbose) console.log(`    [scraper] ✓ ${name} → ${url.slice(0, 60)}`);
      return html;
    } catch (err) {
      if (opts.verbose) console.warn(`    [scraper] ✗ ${name}: ${err.message}`);
      lastErr = err;
    }
  }
  throw new Error(`All scrapers failed for ${url}: ${lastErr?.message}`);
}

// ─── Convenience: return plain text (strip tags) ──────────────────────────────
async function scrapeText(url, opts = {}) {
  const html = await scrape(url, opts);
  return html
    .replace(/<script[^>]*>[\s\S]*?<\/script>/gi, ' ')
    .replace(/<style[^>]*>[\s\S]*?<\/style>/gi, ' ')
    .replace(/<[^>]+>/g, ' ')
    .replace(/\s+/g, ' ')
    .trim();
}

// ─── Which services are configured ───────────────────────────────────────────
function availableServices() {
  return {
    scrapestack: !!KEYS.scrapestack,
    scrapingant: !!KEYS.scrapingant,
    scrapingdog: !!KEYS.scrapingdog,
  };
}

// ─── Exports ──────────────────────────────────────────────────────────────────
module.exports = { scrape, scrapeText, availableServices, KEYS };

// ─── CLI test mode ────────────────────────────────────────────────────────────
if (require.main === module) {
  const args     = process.argv.slice(2);
  const testUrl  = args.find(a => a.startsWith('http'));
  const jsFlag   = args.includes('--js');
  const bulkFlag = args.includes('--bulk');
  const svc      = (args.find((a, i) => args[i - 1] === '--service') || null);

  if (!testUrl) {
    console.log('Usage: node scraper.js <url> [--js] [--bulk] [--service dog|ant|stack]');
    console.log('\nConfigured services:');
    const avail = availableServices();
    for (const [k, v] of Object.entries(avail)) {
      console.log(`  ${v ? '✓' : '✗'} ${k}`);
    }
    process.exit(0);
  }

  console.log(`\nScraping: ${testUrl}`);
  scrapeText(testUrl, { js: jsFlag, bulk: bulkFlag, service: svc, verbose: true })
    .then(text => {
      console.log(`\n─── Result (first 500 chars) ───`);
      console.log(text.slice(0, 500));
    })
    .catch(err => {
      console.error(`\nFailed: ${err.message}`);
      process.exit(1);
    });
}
