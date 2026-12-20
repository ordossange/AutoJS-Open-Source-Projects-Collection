#!/usr/bin/env node
/**
 * Studio10n  -  Live Google Places prospect curator
 *
 * Searches Google Places API for businesses in Lagos by industry,
 * filters by rating/reviews, and outputs prospects-raw.csv.
 *
 * Requires: GOOGLE_PLACES_API_KEY in .env.local
 *   → Get one at: console.cloud.google.com  →  APIs & Services  →  Places API
 *   → First $200/month is free (~11,000 searches/month)
 *
 * Usage:
 *   node outreach/curate-prospects.js               -  run live discovery
 *   node outreach/curate-prospects.js --dry-run     -  show what would be selected, no file write
 */

const https  = require("https");
const fs     = require("fs");
const path   = require("path");

// ── Env ───────────────────────────────────────────────────────────────────────
const envPath = path.join(__dirname, '.env.local');
if (fs.existsSync(envPath)) {
  fs.readFileSync(envPath, "utf-8").split("\n").forEach((line) => {
    const t = line.trim();
    if (t && !t.startsWith("#")) {
      const [k, ...v] = t.split("=");
      process.env[k.trim()] = v.join("=").trim();
    }
  });
}

const API_KEY = process.env.GOOGLE_PLACES_API_KEY;
if (!API_KEY) {
  console.error("ERROR: GOOGLE_PLACES_API_KEY not set in .env.local");
  console.error("");
  console.error("To get a key:");
  console.error("  1. Go to: https://console.cloud.google.com/apis/library/places-backend.googleapis.com");
  console.error("  2. Enable the Places API");
  console.error("  3. Create an API key under Credentials");
  console.error("  4. Add to .env.local:  GOOGLE_PLACES_API_KEY=your_key_here");
  console.error("");
  console.error("Free tier: $200/month credit = ~11,000 text searches/month");
  process.exit(1);
}

const isDryRun = process.argv.includes("--dry-run");

// ── Thresholds ────────────────────────────────────────────────────────────────
const MIN_RATING  = 3.5;
const MIN_REVIEWS = 30;

// Victoria Island, Lagos  -  used to bias search results toward the target area
const LAGOS_LAT = 6.4281;
const LAGOS_LNG = 3.4219;

// ── Industry sources ──────────────────────────────────────────────────────────
const SOURCES = [
  {
    industry: "Events",
    quota: 20,
    queries: [
      "event venue Victoria Island Lagos Nigeria",
      "hotel Victoria Island Lagos Nigeria",
      "conference centre Ikoyi Lagos Nigeria",
      "banquet hall Lekki Lagos Nigeria",
      "resort spa Lagos Nigeria",
      "private members club Lagos Nigeria",
    ],
  },
  {
    industry: "Education",
    quota: 15,
    queries: [
      "training center Lagos Nigeria professional",
      "private school Lagos Island Nigeria",
      "business academy Lagos Nigeria",
      "coding bootcamp Lagos Nigeria",
      "professional development institute Lagos Nigeria",
    ],
  },
  {
    industry: "Consulting & Finance",
    quota: 15,
    queries: [
      "law firm Victoria Island Lagos Nigeria",
      "management consulting Lagos Nigeria",
      "financial advisory Lagos Nigeria",
      "business consulting Ikoyi Lagos Nigeria",
      "accounting firm Lagos Nigeria",
    ],
  },
];

// ── Bad filters (same as before) ──────────────────────────────────────────────
const BAD_WEBSITES = [
  "facebook.com", "instagram.com", "twitter.com", "wa.me",
  "linktr.ee", "linkedin.com", "youtube.com", "tiktok.com",
  "google.com", "wixsite.com", "blogspot.com", "lagoswiki.com",
];

const BAD_NAMES = ["mckinsey", "bcg", "heineken", "accor", "marriott", "hilton", "sheraton"];
const BAD_TYPES = ["grocery_or_supermarket", "gym", "church", "government_office", "police", "hospital", "doctor"];

function extractDomain(website) {
  if (!website) return "";
  try {
    const url = new URL(website.startsWith("http") ? website : `https://${website}`);
    return url.hostname.replace(/^www\./, "");
  } catch { return ""; }
}

function isGoodWebsite(website) {
  if (!website) return false;
  const d = extractDomain(website);
  return d && !BAD_WEBSITES.some((b) => d.includes(b));
}

function isGoodProspect(name, types, domain) {
  const n = (name || "").toLowerCase();
  const d = (domain || "").toLowerCase();
  if (BAD_NAMES.some((b) => n.includes(b) || d.includes(b))) return false;
  if (BAD_TYPES.some((b) => (types || []).includes(b))) return false;
  if (d.endsWith(".gov.ng") || d.endsWith(".gov")) return false;
  return true;
}

// ── Helpers ───────────────────────────────────────────────────────────────────
const delay = (ms) => new Promise((r) => setTimeout(r, ms));

// ── Places API (New) calls ────────────────────────────────────────────────────
// Uses the newer REST API which returns websiteUri directly in Text Search,
// eliminating the need for separate Place Details calls.

function httpsPost(url, body, headers) {
  return new Promise((resolve, reject) => {
    const payload = JSON.stringify(body);
    const opts = {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
        "Content-Length": Buffer.byteLength(payload),
        ...headers,
      },
    };
    const req = https.request(url, opts, (res) => {
      let data = "";
      res.on("data", (c) => (data += c));
      res.on("end", () => {
        try { resolve(JSON.parse(data)); }
        catch (e) { reject(new Error(`JSON parse error: ${e.message}`)); }
      });
    });
    req.on("error", reject);
    req.write(payload);
    req.end();
  });
}

// Text Search (New): up to 20 results per call, paginated via nextPageToken
// Field mask includes websiteUri so no separate Place Details call needed
async function textSearch(query) {
  const results = [];
  let pageToken = null;

  for (let page = 0; page < 3; page++) {
    if (page > 0 && !pageToken) break;
    if (page > 0) await delay(500);

    const body = {
      textQuery: query,
      locationBias: {
        circle: {
          center: { latitude: LAGOS_LAT, longitude: LAGOS_LNG },
          radius: 25000.0,
        },
      },
      maxResultCount: 20,
    };
    if (pageToken) body.pageToken = pageToken;

    const data = await httpsPost(
      "https://places.googleapis.com/v1/places:searchText",
      body,
      {
        "X-Goog-Api-Key": API_KEY,
        // Request only the fields we need (controls billing tier)
        "X-Goog-FieldMask": "places.id,places.displayName,places.rating,places.userRatingCount,places.types,places.websiteUri,nextPageToken",
      }
    );

    if (data.error) {
      console.error(`\nAPI error: ${data.error.message}`);
      if (data.error.status === "PERMISSION_DENIED") {
        console.error("Make sure the Places API (New) is enabled for this key.");
        process.exit(1);
      }
      break;
    }

    results.push(...(data.places || []));
    pageToken = data.nextPageToken || null;
    if (!pageToken) break;
  }

  return results;
}

// ── Main ──────────────────────────────────────────────────────────────────────
async function main() {
  console.log(`Mode: ${isDryRun ? "DRY RUN (no file write)" : "LIVE"}\n`);

  const allProspects = [];
  const globalDomains = new Set(); // cross-industry dedup

  for (const source of SOURCES) {
    console.log(`\n── ${source.industry} (target: ${source.quota}) ─────────────────────────────────`);

    // Collect unique candidates across all queries for this industry
    const candidates = [];
    const seenIds    = new Set();

    for (const query of source.queries) {
      process.stdout.write(`  Searching: "${query}" ...`);
      const results = await textSearch(query);
      process.stdout.write(` ${results.length} results\n`);

      for (const r of results) {
        const id = r.id;
        if (seenIds.has(id)) continue;
        seenIds.add(id);

        const rating  = parseFloat(r.rating || "0");
        const reviews = parseInt(r.userRatingCount || "0");
        if (rating < MIN_RATING || reviews < MIN_REVIEWS) continue;

        candidates.push({
          id,
          name:    r.displayName?.text || "",
          types:   r.types || [],
          website: r.websiteUri || "",
          rating,
          reviews,
        });
      }

      await delay(300);
    }

    // Sort by review count (most reviewed = most established)
    candidates.sort((a, b) => b.reviews - a.reviews);

    console.log(`  Candidates after rating filter: ${candidates.length}`);

    const selected = [];

    for (const c of candidates) {
      if (selected.length >= source.quota) break;

      if (!isGoodWebsite(c.website)) continue;

      const domain = extractDomain(c.website);
      if (!domain) continue;
      if (globalDomains.has(domain)) {
        console.log(`    SKIP [dup] ${c.name}  -  ${domain}`);
        continue;
      }
      if (!isGoodProspect(c.name, c.types, domain)) {
        console.log(`    SKIP [bad] ${c.name}`);
        continue;
      }

      globalDomains.add(domain);
      selected.push({
        name:         c.name,
        website:      c.website,
        phone:        "",
        industry:     source.industry,
        category:     c.types[0] || "",
        totalScore:   c.rating.toString(),
        reviewsCount: c.reviews.toString(),
        domain,
        city:         "Lagos",
      });

      console.log(`    ✓ ${c.name} | ${c.rating}* | ${c.reviews} reviews | ${domain}`);
    }

    console.log(`  Selected: ${selected.length}/${source.quota}`);
    allProspects.push(...selected);
  }

  console.log(`\n${"─".repeat(60)}`);
  console.log(`Total selected: ${allProspects.length}`);
  console.log(`${"─".repeat(60)}\n`);

  if (isDryRun) {
    console.log("Dry run  -  no file written.");
    return;
  }

  // Write prospects-raw.csv (same format as before)
  const csvHeader = "name,website,phone,industry,category,totalScore,reviewsCount,domain";
  const escapeCsv = (v) =>
    (v || "").includes(",") || (v || "").includes('"')
      ? `"${(v || "").replace(/"/g, '""')}"`
      : (v || "");
  const csvRows = allProspects.map((p) =>
    [p.name, p.website, p.phone, p.industry, p.category, p.totalScore, p.reviewsCount, p.domain]
      .map(escapeCsv)
      .join(",")
  );

  const outPath = path.join(__dirname, "prospects-raw.csv");
  fs.writeFileSync(outPath, [csvHeader, ...csvRows].join("\n") + "\n");
  console.log(`Written to ${outPath}`);
}

main().catch((err) => {
  console.error("Fatal:", err.message);
  process.exit(1);
});
