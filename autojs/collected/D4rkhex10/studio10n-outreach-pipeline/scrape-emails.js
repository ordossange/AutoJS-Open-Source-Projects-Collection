#!/usr/bin/env node
/**
 * scrape-emails.js
 * Crawls prospect websites to find real published email addresses.
 * Hits homepage, /contact, /about, /about-us, /contact-us, /team pages.
 * Extracts emails via regex  -  no guessing.
 *
 * Reads:  prospects-raw.csv (domain + website URL)
 * Updates: prospects-with-emails.csv (replaces guessed emails with scraped ones)
 *
 * Usage:
 *   node scrape-emails.js               -  full run
 *   node scrape-emails.js --dry-run     -  preview only, no write
 *   node scrape-emails.js --max 50      -  limit to first 50 prospects
 */

const fs   = require("fs");
const path = require("path");
const http = require("http");
const https = require("https");

const RAW_CSV     = path.join(__dirname, "prospects-raw.csv");
const ENRICHED    = path.join(__dirname, "prospects-with-emails.csv");
const SENT_LOG    = path.join(__dirname, "sent-log.csv");
const CACHE_FILE  = path.join(__dirname, "scraped-emails.json");
const DRY_RUN     = process.argv.includes("--dry-run");
const MAX_ARG     = process.argv.indexOf("--max");
const MAX_LIMIT   = MAX_ARG > -1 ? parseInt(process.argv[MAX_ARG + 1]) || 9999 : 9999;

// Pages to crawl on each site
const PATHS_TO_TRY = ["/", "/contact", "/contact-us", "/about", "/about-us", "/team", "/our-team"];

// Email regex  -  matches most standard email addresses
const EMAIL_RE = /[a-zA-Z0-9._%+\-]+@[a-zA-Z0-9.\-]+\.[a-zA-Z]{2,}/g;

// Junk emails to ignore
const JUNK_PATTERNS = [
  /noreply@/i, /no-reply@/i, /mailer-daemon@/i, /postmaster@/i,
  /webmaster@/i, /abuse@/i, /support@wordpress/i, /example\.com$/i,
  /sentry\.io$/i, /wixpress\.com$/i, /cloudflare/i, /google\.com$/i,
  /facebook\.com$/i, /twitter\.com$/i, /schema\.org$/i,
  /myftpupload\.com$/i, /wpengine\.com$/i, /email\.com$/i,
  /yourdomain\.com$/i, /domain\.com$/i, /test@/i, /changeme/i,
  /\.png$/i, /\.jpg$/i, /\.gif$/i, /\.svg$/i, /\.css$/i, /\.js$/i,
  /w3\.org$/i, /googleapis\.com$/i, /gravatar\.com$/i,
  /gmail\.com$/i, /yahoo\.com$/i, /hotmail\.com$/i, /outlook\.com$/i,
  /aol\.com$/i, /mail\.com$/i, /protonmail\.com$/i,
];

function isJunkEmail(email) {
  return JUNK_PATTERNS.some(p => p.test(email));
}

// Prioritize business emails: info@ > hello@ > contact@ > admin@ > named
function emailPriority(email) {
  const local = email.split("@")[0].toLowerCase();
  if (local === "info") return 0;
  if (local === "hello") return 1;
  if (local === "contact") return 2;
  if (local === "enquiries" || local === "enquiry") return 3;
  if (local === "sales") return 4;
  if (local === "admin") return 5;
  if (local === "office") return 6;
  if (local === "bookings" || local === "booking") return 7;
  if (local === "reservations") return 8;
  // Named emails (e.g. john@company.com) are good  -  personal contact
  if (/^[a-z]+(\.[a-z]+)?$/.test(local)) return 9;
  return 10;
}

function fetchPage(url, timeout = 8000, redirects = 0) {
  if (redirects > 3) return Promise.resolve("");
  return new Promise((resolve) => {
    const mod = url.startsWith("https") ? https : http;
    const req = mod.get(url, {
      headers: {
        "User-Agent": "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36",
        "Accept": "text/html,application/xhtml+xml",
        "Accept-Language": "en-US,en;q=0.9",
      },
      timeout,
      rejectUnauthorized: false,
    }, (res) => {
      // Follow redirects
      if ([301, 302, 303, 307, 308].includes(res.statusCode) && res.headers.location) {
        let loc = res.headers.location;
        if (loc.startsWith("/")) loc = new URL(loc, url).href;
        return fetchPage(loc, timeout, redirects + 1).then(resolve);
      }
      if (res.statusCode !== 200) { resolve(""); return; }

      const chunks = [];
      let size = 0;
      res.on("data", (chunk) => {
        size += chunk.length;
        if (size > 500000) { res.destroy(); resolve(chunks.join("")); return; }
        chunks.push(chunk.toString());
      });
      res.on("end", () => resolve(chunks.join("")));
      res.on("error", () => resolve(""));
    });
    req.on("error", () => resolve(""));
    req.on("timeout", () => { req.destroy(); resolve(""); });
  });
}

function extractEmails(html, targetDomain) {
  if (!html) return [];
  // Decode HTML entities and common obfuscations
  const decoded = html
    .replace(/&#64;/g, "@")
    .replace(/&#x40;/g, "@")
    .replace(/\[at\]/gi, "@")
    .replace(/\(at\)/gi, "@")
    .replace(/ at /gi, "@")
    .replace(/\[dot\]/gi, ".")
    .replace(/\(dot\)/gi, ".");
  const raw = decoded.match(EMAIL_RE) || [];
  const unique = [...new Set(raw.map(e => e.toLowerCase()))];

  return unique
    .filter(e => !isJunkEmail(e))
    .sort((a, b) => {
      // Prioritize same-domain emails
      const aDom = a.split("@")[1] === targetDomain ? 0 : 1;
      const bDom = b.split("@")[1] === targetDomain ? 0 : 1;
      if (aDom !== bDom) return aDom - bDom;
      return emailPriority(a) - emailPriority(b);
    });
}

function loadSentDomains() {
  if (!fs.existsSync(SENT_LOG)) return new Set();
  return new Set(
    fs.readFileSync(SENT_LOG, "utf-8").trim().split("\n").slice(1)
      .map(l => { const e = l.split(",")[1]?.trim(); return e?.includes("@") ? e.split("@")[1].toLowerCase() : null; })
      .filter(Boolean)
  );
}

function parseCSV(filePath) {
  const content = fs.readFileSync(filePath, "utf-8");
  const lines = content.trim().split("\n");
  const headers = lines[0].split(",").map(h => h.trim());
  return lines.slice(1).filter(Boolean).map(line => {
    const values = [];
    let cur = "", inQ = false;
    for (const char of line) {
      if (char === '"') inQ = !inQ;
      else if (char === "," && !inQ) { values.push(cur.trim()); cur = ""; }
      else cur += char;
    }
    values.push(cur.trim());
    const obj = {};
    headers.forEach((h, i) => { obj[h] = values[i] || ""; });
    return obj;
  });
}

function escCsv(v) {
  const s = String(v == null ? "" : v);
  return s.includes(",") || s.includes('"') || s.includes("\n")
    ? `"${s.replace(/"/g, '""')}"` : s;
}

function sleep(ms) { return new Promise(r => setTimeout(r, ms)); }

async function scrapeOneSite(domain, websiteUrl) {
  let base = websiteUrl;
  if (!base.startsWith("http")) base = "https://" + base;
  try { base = new URL(base).origin; } catch { base = "https://" + domain; }

  const allEmails = [];

  for (const p of PATHS_TO_TRY) {
    const url = base + p;
    try {
      const html = await fetchPage(url);
      const emails = extractEmails(html, domain);
      allEmails.push(...emails);
    } catch {
      // skip failed pages
    }
    await sleep(300);
  }

  // Deduplicate and sort by priority
  const unique = [...new Set(allEmails)];
  return unique.sort((a, b) => {
    const aDom = a.split("@")[1] === domain ? 0 : 1;
    const bDom = b.split("@")[1] === domain ? 0 : 1;
    if (aDom !== bDom) return aDom - bDom;
    return emailPriority(a) - emailPriority(b);
  });
}

async function main() {
  // Load cache of previously scraped results
  let cache = {};
  if (fs.existsSync(CACHE_FILE)) {
    try { cache = JSON.parse(fs.readFileSync(CACHE_FILE, "utf-8")); } catch {}
  }

  const sentDomains = loadSentDomains();
  const raw = parseCSV(RAW_CSV);
  console.log(`=== Studio10n Email Scraper ===`);
  console.log(`Prospects: ${raw.length}  |  Cached: ${Object.keys(cache).length}  |  Sent skip: ${sentDomains.size}\n`);

  // Load existing enriched data to merge with
  let enrichedMap = {};
  if (fs.existsSync(ENRICHED)) {
    const enriched = parseCSV(ENRICHED);
    for (const row of enriched) {
      if (row.domain) enrichedMap[row.domain] = row;
    }
  }

  let scraped = 0, found = 0, fromCache = 0;

  const toScrape = raw.filter(p => p.domain && !sentDomains.has(p.domain)).slice(0, MAX_LIMIT);

  for (let i = 0; i < toScrape.length; i++) {
    const p = toScrape[i];
    const domain = p.domain;

    // Use cache if available
    if (cache[domain]) {
      const emails = cache[domain];
      if (emails.length > 0 && enrichedMap[domain]) {
        enrichedMap[domain].email = emails[0];
        enrichedMap[domain].emailSource = "website-scraped";
        enrichedMap[domain].allEmails = emails.join(";");
      }
      fromCache++;
      continue;
    }

    process.stdout.write(`[${i + 1}/${toScrape.length}] ${domain.padEnd(40)} `);

    const emails = await scrapeOneSite(domain, p.website);
    cache[domain] = emails;
    scraped++;

    if (emails.length > 0) {
      found++;
      console.log(`✓ ${emails.length} emails → ${emails[0]}`);

      // Update enriched data
      if (enrichedMap[domain]) {
        enrichedMap[domain].email = emails[0];
        enrichedMap[domain].emailSource = "website-scraped";
        enrichedMap[domain].allEmails = emails.join(";");
      } else {
        enrichedMap[domain] = {
          name: p.name, email: emails[0], contactName: "", contactRole: "",
          emailSource: "website-scraped", website: p.website, phone: p.phone || "",
          industry: p.industry, category: p.category, domain,
          allEmails: emails.join(";"), socialHook: "",
        };
      }
    } else {
      console.log("✗ none");
    }

    await sleep(500);

    // Save cache every 25 sites
    if (scraped % 25 === 0) {
      fs.writeFileSync(CACHE_FILE, JSON.stringify(cache, null, 2));
    }
  }

  // Save final cache
  fs.writeFileSync(CACHE_FILE, JSON.stringify(cache, null, 2));

  console.log(`\n────────────────────────────────────────`);
  console.log(`Scraped: ${scraped}  |  Found emails: ${found}  |  From cache: ${fromCache}`);
  console.log(`Hit rate: ${scraped > 0 ? Math.round(found / scraped * 100) : 0}%`);

  if (DRY_RUN) {
    console.log("\n[DRY RUN] No files written.");
    return;
  }

  // Write updated enriched CSV
  const headers = "name,email,contactName,contactRole,emailSource,website,phone,industry,category,domain,allEmails,socialHook";
  const rows = Object.values(enrichedMap).map(r =>
    [r.name, r.email, r.contactName, r.contactRole, r.emailSource,
     r.website, r.phone, r.industry, r.category, r.domain, r.allEmails, r.socialHook]
      .map(escCsv).join(",")
  );
  fs.writeFileSync(ENRICHED, headers + "\n" + rows.join("\n") + "\n");
  console.log(`\nWritten → ${ENRICHED} (${rows.length} records)`);
}

main().catch(e => { console.error(e); process.exit(1); });
