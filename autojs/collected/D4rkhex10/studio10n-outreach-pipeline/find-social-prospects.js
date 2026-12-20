#!/usr/bin/env node
/**
 * find-social-prospects.js  (Exa.ai version)
 * Discovers Lagos businesses using Exa neural search.
 * Outputs prospects-raw.csv for the outreach pipeline.
 *
 * Usage:
 *   node find-social-prospects.js             -- full run
 *   node find-social-prospects.js --dry-run   -- print only, no write
 *   node find-social-prospects.js --quota 15  -- results per query (default 10)
 */

const fs   = require("fs");
const path = require("path");

// ─── Load env ────────────────────────────────────────────────────────────────
const envPath = path.join(__dirname, '.env.local');
if (fs.existsSync(envPath)) {
  fs.readFileSync(envPath, "utf-8").split("\n").forEach((line) => {
    const eqIdx = line.indexOf("=");
    if (eqIdx > 0) {
      const k = line.slice(0, eqIdx).trim();
      const v = line.slice(eqIdx + 1).trim();
      if (k && !process.env[k]) process.env[k] = v;
    }
  });
}

const EXA_API_KEY = process.env.EXA_API_KEY;
if (!EXA_API_KEY) { console.error("ERROR: EXA_API_KEY not set in .env.local"); process.exit(1); }

const SENT_LOG    = path.join(__dirname, "sent-log.csv");
const RAW_OUTPUT  = path.join(__dirname, "prospects-raw.csv");
const SEEN_FILE   = path.join(__dirname, "seen-domains.json");
const DRY_RUN     = process.argv.includes("--dry-run");
const RUN_ALL     = process.argv.includes("--all");   // skip rotation, run all queries
const FRESH       = process.argv.includes("--fresh"); // clear seen-domains cache
const QUOTA_ARG   = process.argv.indexOf("--quota");
const PER_QUERY   = QUOTA_ARG > -1 ? parseInt(process.argv[QUOTA_ARG + 1]) || 10 : 10;

// ─── Date filtering: only discover sites updated in the last N days ──────────
const DAYS_BACK   = 60; // look back 60 days for fresh/updated sites
const DATE_CUTOFF = new Date(Date.now() - DAYS_BACK * 86400000).toISOString().slice(0, 10);

// ─── Query rotation: run a different subset each day ─────────────────────────
const DAY_OF_YEAR = Math.floor((Date.now() - new Date(new Date().getFullYear(), 0, 0)) / 86400000);
const ROTATION_GROUPS = 3; // split queries into 3 groups, cycle daily

// ─── Queries: expanded across Lagos + Abuja + PH, 12 industries ──────────────
const QUERIES = [
  // ── Lagos Hospitality (new angles) ────────────────────────────────────────
  { q: "luxury hotel Victoria Island Ikoyi Lagos Nigeria official website",           industry: "Hospitality",           category: "Hotel" },
  { q: "boutique hotel Lagos Island Nigeria",                                         industry: "Hospitality",           category: "Boutique Hotel" },
  { q: "resort and spa Lagos Nigeria",                                                industry: "Hospitality",           category: "Resort" },
  { q: "serviced apartments corporate accommodation Lagos Nigeria",                   industry: "Hospitality",           category: "Serviced Apartment" },
  { q: "luxury shortlet apartment Lagos Nigeria Lekki Ikeja",                         industry: "Hospitality",           category: "Shortlet" },
  { q: "beach resort leisure park Lagos Nigeria waterfront",                          industry: "Hospitality",           category: "Beach Resort" },

  // ── Lagos Events ──────────────────────────────────────────────────────────
  { q: "event venue hire Victoria Island Lagos Nigeria corporate bookings",           industry: "Events",                category: "Event Venue" },
  { q: "conference centre meetings Lagos Nigeria",                                    industry: "Events",                category: "Conference Centre" },
  { q: "wedding reception hall venue Lagos Nigeria",                                  industry: "Events",                category: "Wedding Venue" },
  { q: "event management company Lagos Nigeria brand activations",                    industry: "Events",                category: "Event Management" },
  { q: "private members club Lagos Nigeria dining events",                            industry: "Events",                category: "Members Club" },
  { q: "luxury wedding planner coordination Lagos Nigeria",                           industry: "Events",                category: "Wedding Planner" },
  { q: "event decor styling company Lagos Nigeria",                                   industry: "Events",                category: "Event Decor" },

  // ── Lagos Education ───────────────────────────────────────────────────────
  { q: "tech coding bootcamp software Lagos Nigeria",                                 industry: "Education",             category: "Tech Academy" },
  { q: "digital marketing training institute Lagos Nigeria",                          industry: "Education",             category: "Digital Training" },
  { q: "private secondary school Lagos Nigeria",                                      industry: "Education",             category: "Secondary School" },
  { q: "professional certification training centre Lagos Nigeria",                    industry: "Education",             category: "Training Centre" },
  { q: "data science machine learning training Lagos Nigeria",                        industry: "Education",             category: "Tech Academy" },
  { q: "language school academy Lagos Nigeria",                                       industry: "Education",             category: "Language School" },
  { q: "private university college Lagos Nigeria admission",                          industry: "Education",             category: "University" },
  { q: "international school Lagos Nigeria curriculum",                               industry: "Education",             category: "International School" },

  // ── Lagos Consulting & Finance ────────────────────────────────────────────
  { q: "commercial law firm Lagos Nigeria corporate transactions",                    industry: "Consulting & Finance",  category: "Law Firm" },
  { q: "management consulting strategy firm Lagos Nigeria",                           industry: "Consulting & Finance",  category: "Consulting" },
  { q: "HR recruitment staffing agency Lagos Nigeria",                                industry: "Consulting & Finance",  category: "HR Consulting" },
  { q: "financial advisory wealth management Lagos Nigeria",                          industry: "Consulting & Finance",  category: "Financial Advisory" },
  { q: "audit accounting firm Lagos Nigeria",                                         industry: "Consulting & Finance",  category: "Accounting" },
  { q: "microfinance bank investment Nigeria",                                        industry: "Consulting & Finance",  category: "Microfinance" },
  { q: "insurance broker underwriter Lagos Nigeria",                                  industry: "Consulting & Finance",  category: "Insurance" },

  // ── Lagos Healthcare ──────────────────────────────────────────────────────
  { q: "private hospital specialist medical centre Lagos Nigeria",                    industry: "Healthcare",            category: "Hospital" },
  { q: "dental clinic cosmetic dentistry Lagos Nigeria",                              industry: "Healthcare",            category: "Dental Clinic" },
  { q: "fertility IVF specialist clinic Lagos Nigeria",                               industry: "Healthcare",            category: "Fertility Clinic" },
  { q: "wellness spa physiotherapy rehab centre Lagos Nigeria",                       industry: "Healthcare",            category: "Wellness Centre" },
  { q: "eye care optometry ophthalmology Lagos Nigeria",                              industry: "Healthcare",            category: "Eye Clinic" },
  { q: "aesthetic dermatology skin clinic Lagos Nigeria",                             industry: "Healthcare",            category: "Skin Clinic" },

  // ── Lagos Restaurant & F&B ────────────────────────────────────────────────
  { q: "upscale fine dining restaurant Lagos Nigeria",                                industry: "Restaurant",            category: "Fine Dining" },
  { q: "catering company corporate events Lagos Nigeria",                             industry: "Restaurant",            category: "Catering" },
  { q: "artisan bakery patisserie cafe Lagos Nigeria",                                industry: "Restaurant",            category: "Cafe" },
  { q: "cocktail bar rooftop lounge Lagos Nigeria",                                   industry: "Restaurant",            category: "Bar & Lounge" },
  { q: "food brand beverage company Lagos Nigeria",                                   industry: "Restaurant",            category: "F&B Brand" },

  // ── Lagos Tech & Startups ─────────────────────────────────────────────────
  { q: "fintech startup company Lagos Nigeria",                                       industry: "Tech",                  category: "Fintech" },
  { q: "healthtech startup Nigeria digital health platform",                          industry: "Tech",                  category: "Healthtech" },
  { q: "logistics supply chain tech company Lagos Nigeria",                           industry: "Tech",                  category: "Logistics Tech" },
  { q: "SaaS software company Nigeria B2B enterprise",                                industry: "Tech",                  category: "SaaS" },
  { q: "e-commerce marketplace platform Nigeria",                                     industry: "Tech",                  category: "E-commerce" },
  { q: "proptech real estate technology platform Nigeria",                            industry: "Tech",                  category: "Proptech" },
  { q: "edtech online learning platform Nigeria",                                     industry: "Tech",                  category: "Edtech" },

  // ── Lagos Real Estate & Construction ──────────────────────────────────────
  { q: "real estate development company Lagos Nigeria luxury apartments",             industry: "Real Estate",           category: "Developer" },
  { q: "property management agency Lagos Nigeria commercial",                         industry: "Real Estate",           category: "Property Management" },
  { q: "architecture interior design firm Lagos Nigeria",                             industry: "Real Estate",           category: "Architecture" },
  { q: "construction company Lagos Nigeria infrastructure",                           industry: "Real Estate",           category: "Construction" },

  // ── Lagos Luxury Retail & Fashion ─────────────────────────────────────────
  { q: "luxury fashion brand clothing Lagos Nigeria",                                 industry: "Retail",                category: "Fashion Brand" },
  { q: "jewellery designer boutique Lagos Nigeria",                                   industry: "Retail",                category: "Jewellery" },
  { q: "premium beauty cosmetics brand Nigeria",                                      industry: "Retail",                category: "Beauty Brand" },
  { q: "luxury car dealership Lagos Nigeria",                                         industry: "Retail",                category: "Auto Dealer" },
  { q: "interior design home decor luxury Lagos Nigeria",                             industry: "Retail",                category: "Home Decor" },

  // ── Lagos Media & Entertainment ───────────────────────────────────────────
  { q: "media production company Lagos Nigeria television",                           industry: "Media",                 category: "TV Production" },
  { q: "digital media agency advertising Lagos Nigeria",                              industry: "Media",                 category: "Digital Agency" },
  { q: "music label entertainment company Lagos Nigeria",                             industry: "Media",                 category: "Music Label" },
  { q: "PR communications firm Lagos Nigeria brand management",                       industry: "Media",                 category: "PR Firm" },
  { q: "influencer marketing agency Lagos Nigeria",                                   industry: "Media",                 category: "Influencer Agency" },

  // ── Lagos NGOs & Non-profit ───────────────────────────────────────────────
  { q: "NGO non-profit foundation Lagos Nigeria",                                     industry: "Non-profit",            category: "NGO" },
  { q: "corporate social responsibility foundation Lagos Nigeria",                    industry: "Non-profit",            category: "CSR Foundation" },

  // ── Abuja ─────────────────────────────────────────────────────────────────
  { q: "hotel conference centre Abuja Nigeria FCT corporate",                         industry: "Hospitality",           category: "Hotel" },
  { q: "event venue Abuja Nigeria corporate meetings",                                industry: "Events",                category: "Event Venue" },
  { q: "law firm Abuja Nigeria government corporate",                                 industry: "Consulting & Finance",  category: "Law Firm" },
  { q: "private hospital medical centre Abuja Nigeria",                               industry: "Healthcare",            category: "Hospital" },
  { q: "tech company startup Abuja Nigeria",                                          industry: "Tech",                  category: "Tech Company" },
  { q: "real estate developer Abuja Nigeria luxury",                                  industry: "Real Estate",           category: "Developer" },
  { q: "restaurant fine dining Abuja Nigeria",                                        industry: "Restaurant",            category: "Fine Dining" },
  { q: "fashion brand retail boutique Abuja Nigeria",                                 industry: "Retail",                category: "Retail" },
  { q: "university college private Abuja Nigeria",                                    industry: "Education",             category: "University" },

  // ── Port Harcourt ─────────────────────────────────────────────────────────
  { q: "hotel resort Port Harcourt Nigeria Rivers State",                             industry: "Hospitality",           category: "Hotel" },
  { q: "oil gas energy company Port Harcourt Nigeria",                                industry: "Consulting & Finance",  category: "Energy" },
  { q: "event venue conference centre Port Harcourt Nigeria",                         industry: "Events",                category: "Event Venue" },
  { q: "medical hospital clinic Port Harcourt Nigeria",                               industry: "Healthcare",            category: "Hospital" },
  { q: "tech startup company Port Harcourt Rivers Nigeria",                           industry: "Tech",                  category: "Tech Company" },
  { q: "construction real estate company Port Harcourt Nigeria",                      industry: "Real Estate",           category: "Construction" },

  // ── Pan-Nigeria B2B ───────────────────────────────────────────────────────
  { q: "corporate training leadership development company Nigeria",                   industry: "Consulting & Finance",  category: "Training" },
  { q: "telecom internet service provider Nigeria",                                   industry: "Tech",                  category: "Telecom" },
  { q: "manufacturing FMCG company Lagos Nigeria",                                    industry: "Manufacturing",         category: "FMCG" },
  { q: "logistics courier last mile delivery Nigeria",                                industry: "Tech",                  category: "Logistics" },
  { q: "agricultural agritech company Nigeria",                                       industry: "Tech",                  category: "Agritech" },
];

// ─── Domains to exclude (directories, aggregators, news, social) ──────────────
const EXCLUDE = [
  "tripadvisor","booking.com","hotels.com","expedia","agoda","airbnb",
  "facebook.com","instagram.com","twitter.com","linkedin.com","tiktok.com",
  "google.com","youtube.com","wikipedia.org","maps.google",
  "nairaland.com","vanguardngr.com","punchng.com","thisdaylive.com",
  "businessday.ng","guardian.ng","premiumtimesng.com","nairametrics.com",
  "yellowpages.com.ng","ngcareers.com","jobberman.com","indeed.com",
  "glassdoor.com","yelp.com","foursquare.com","zomato.com",
];

function isExcluded(url) {
  return EXCLUDE.some(d => url.includes(d));
}

function extractDomain(url) {
  try { return new URL(url).hostname.replace(/^www\./, ""); }
  catch { return ""; }
}

function cleanName(title) {
  if (!title) return "";
  return title
    .replace(/\s*[-|–|·]\s*.+$/, "")
    .replace(/\s*(Official|Website|Home|Homepage|Welcome to|About)\b.*$/i, "")
    .replace(/\s*\(.*?\)\s*/g, "")
    .trim()
    .slice(0, 70);
}

function escCsv(v) {
  const s = String(v == null ? "" : v);
  return s.includes(",") || s.includes('"') || s.includes("\n")
    ? `"${s.replace(/"/g, '""')}"` : s;
}

function loadSentDomains() {
  if (!fs.existsSync(SENT_LOG)) return new Set();
  return new Set(
    fs.readFileSync(SENT_LOG, "utf-8").trim().split("\n").slice(1)
      .map(l => { const e = l.split(",")[1]?.trim(); return e?.includes("@") ? e.split("@")[1].toLowerCase() : null; })
      .filter(Boolean)
  );
}

function loadSeenDomains() {
  if (!fs.existsSync(SEEN_FILE)) return new Set();
  try { return new Set(JSON.parse(fs.readFileSync(SEEN_FILE, "utf-8"))); }
  catch { return new Set(); }
}

function saveSeenDomains(seenSet) {
  fs.writeFileSync(SEEN_FILE, JSON.stringify([...seenSet], null, 0));
}

function sleep(ms) { return new Promise(r => setTimeout(r, ms)); }

// ─── Main ─────────────────────────────────────────────────────────────────────
async function main() {
  const ExaMod = require("exa-js");
  const ExaClass = ExaMod.default || ExaMod;
  const exa = new ExaClass(EXA_API_KEY);

  const sentDomains = loadSentDomains();
  const seenDomains = FRESH ? new Set() : loadSeenDomains();
  if (FRESH) console.log("🔄 --fresh: cleared seen-domains cache");
  const skipDomains = new Set([...sentDomains, ...seenDomains]);

  // Rotate: pick today's query group
  const group = DAY_OF_YEAR % ROTATION_GROUPS;
  const todayQueries = RUN_ALL ? QUERIES : QUERIES.filter((_, i) => i % ROTATION_GROUPS === group);

  console.log(`=== Studio10n Prospect Discovery (Exa.ai) ===`);
  console.log(`Date filter: sites updated after ${DATE_CUTOFF} (${DAYS_BACK} days)`);
  console.log(`Rotation: group ${group + 1}/${ROTATION_GROUPS} (${todayQueries.length} of ${QUERIES.length} queries)`);
  console.log(`Skip: ${sentDomains.size} sent + ${seenDomains.size} seen = ${skipDomains.size} domains\n`);

  const seen = new Set();
  const prospects = [];

  for (let i = 0; i < todayQueries.length; i++) {
    const q = todayQueries[i];
    process.stdout.write(`[${i+1}/${todayQueries.length}] ${q.q.slice(0,60)}... `);

    let results = [];
    try {
      const res = await exa.search(q.q, {
        numResults: PER_QUERY,
        type: "neural",
        contents: { highlights: { numSentences: 2, highlightsPerUrl: 1 } },
        startPublishedDate: DATE_CUTOFF,
      });
      results = res.results || [];
    } catch (e) {
      console.log(`ERR: ${e.message}`);
      await sleep(2000);
      continue;
    }

    let added = 0;
    for (const r of results) {
      if (!r.url || isExcluded(r.url)) continue;
      const domain = extractDomain(r.url);
      if (!domain || seen.has(domain)) continue;
      if (skipDomains.has(domain)) continue;

      const name = cleanName(r.title);
      if (!name || name.length < 3) continue;

      seen.add(domain);
      prospects.push({
        name, website: r.url, phone: "",
        industry: q.industry, category: q.category,
        totalScore: "", reviewsCount: "", domain,
      });
      added++;
    }

    console.log(`${added} added (total: ${prospects.length})`);
    await sleep(1200); // stay within free-tier rate limit
  }

  console.log(`\n────────────────────────────────────────`);
  console.log(`Total unique prospects: ${prospects.length}`);

  if (DRY_RUN) {
    console.log("\n[DRY RUN] Sample:");
    prospects.slice(0, 10).forEach(p => console.log(`  ${p.name} | ${p.domain} | ${p.industry}`));
    return;
  }

  const header = "name,website,phone,industry,category,totalScore,reviewsCount,domain";
  const rows = prospects.map(p =>
    [p.name, p.website, p.phone, p.industry, p.category, p.totalScore, p.reviewsCount, p.domain]
      .map(escCsv).join(",")
  );
  fs.writeFileSync(RAW_OUTPUT, [header, ...rows].join("\n") + "\n");
  console.log(`Written → ${RAW_OUTPUT}`);

  // Persist all seen domains so next run skips them
  for (const p of prospects) seenDomains.add(p.domain);
  saveSeenDomains(seenDomains);
  console.log(`Seen domains updated → ${seenDomains.size} total`);
}

main().catch(e => { console.error(e); process.exit(1); });
