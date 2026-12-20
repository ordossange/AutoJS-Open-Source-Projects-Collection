#!/usr/bin/env node
/**
 * Studio10n  -  Research Imported Contacts
 *
 * Reads prospects.csv, finds entries with empty hooks, extracts their domain
 * from email, runs Brave social research, and updates the hook back into
 * prospects.csv so the branded HTML template has real data.
 *
 * Usage:
 *   node outreach/research-imports.js             -  research all un-hooked prospects
 *   node outreach/research-imports.js --dry-run   -  preview without writing
 */

const fs   = require("fs");
const path = require("path");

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

const BRAVE_KEY = process.env.BRAVE_SEARCH_API_KEY;
if (!BRAVE_KEY) {
  console.error("ERROR: BRAVE_SEARCH_API_KEY not set in .env.local");
  process.exit(1);
}

// ── Paths ─────────────────────────────────────────────────────────────────────
const PROSPECTS_CSV = path.join(__dirname, "prospects.csv");
const SOCIAL_CACHE  = path.join(__dirname, "prospects-social.json");

// ── CLI flags ─────────────────────────────────────────────────────────────────
const args     = process.argv.slice(2);
const isDryRun = args.includes("--dry-run");

// ── Brave Search ──────────────────────────────────────────────────────────────
async function braveSearch(query, count = 5) {
  const url = `https://api.search.brave.com/res/v1/web/search?q=${encodeURIComponent(query)}&count=${count}`;
  try {
    const r = await fetch(url, {
      headers: {
        "Accept":               "application/json",
        "X-Subscription-Token": BRAVE_KEY,
      },
      signal: AbortSignal.timeout(12000),
    });
    if (!r.ok) {
      console.warn(`  Brave ${r.status}: ${r.statusText}`);
      return [];
    }
    const data = await r.json();
    return (data.web?.results || []).slice(0, count);
  } catch (e) {
    console.warn(`  Brave error: ${e.message}`);
    return [];
  }
}

const delay = (ms) => new Promise((r) => setTimeout(r, ms));

// ── CSV parser ────────────────────────────────────────────────────────────────
function parseCSV(filePath) {
  const lines = fs.readFileSync(filePath, "utf-8").trim().split("\n");
  const headers = lines[0].split(",").map((h) => h.trim().replace(/"/g, ""));
  return { headers, rows: lines.slice(1).filter(Boolean).map((line) => {
    const values = [];
    let cur = "", inQ = false;
    for (const c of line) {
      if (c === '"') inQ = !inQ;
      else if (c === "," && !inQ) { values.push(cur.trim()); cur = ""; }
      else cur += c;
    }
    values.push(cur.trim());
    const obj = {};
    headers.forEach((h, i) => { obj[h] = values[i] || ""; });
    return obj;
  })};
}

// ── Signal detectors (same as social-research.js) ─────────────────────────────
function extractFollowers(text) {
  const match = text.match(/(\d[\d,.]*)(?:\s*)(K|k|M|m|thousand|million)?\s*follower/i);
  if (!match) return null;
  let n = parseFloat(match[1].replace(/,/g, ""));
  const unit = (match[2] || "").toLowerCase();
  if (unit === "k" || unit === "thousand") n *= 1000;
  if (unit === "m" || unit === "million")  n *= 1_000_000;
  return isNaN(n) ? null : Math.round(n);
}

function detectPlatform(snippets) {
  const text = snippets.join(" ").toLowerCase();
  if (text.includes("instagram.com") || (text.match(/\binstagram\b/g) || []).length >= 2) return "Instagram";
  if (text.includes("linkedin.com")  || (text.match(/\blinkedin\b/g)  || []).length >= 2) return "LinkedIn";
  if (text.includes("tiktok.com")    || text.includes("tiktok"))   return "TikTok";
  if (text.includes("youtube.com")   || text.includes("youtube"))   return "YouTube";
  if (text.includes("twitter.com")   || text.includes("x.com"))     return "Twitter/X";
  return "Instagram";
}

function detectVideoPresence(text) {
  return /\b(youtube|tiktok|reel|brand film|explainer video|product video|tv commercial|motion graphic|video production|behind.the.scenes|video campaign|highlight reel|cinemat)\b/i.test(text);
}

function detectActiveCampaigns(text) {
  return /\b(campaign|product launch|seasonal promo|advert|tv ad|billboard|influencer|brand activat|experiential|sponsored|media buy|press release|featured in)\b/i.test(text);
}

function detectWeakDigitalSignals(text) {
  return /\b(not verified|no website|no social|rarely posts|inactive|last post|hasn.t posted|limited online|low following|few reviews|unresponsive|outdated website)\b/i.test(text);
}

// ── Engagement model ──────────────────────────────────────────────────────────
function contentMultiplier(hasVideo, hasCampaign) {
  if (hasVideo && hasCampaign) return 1.70;
  if (hasVideo)                return 1.35;
  if (hasCampaign)             return 1.00;
  return 0.65;
}

function reviewsToReach(reviewCount) {
  const n = reviewCount || 0;
  if (n >= 1000) return 50000;
  if (n >= 500)  return 15000;
  if (n >= 200)  return 5000;
  if (n >= 50)   return 2000;
  return 500;
}

// ── Industry intelligence ─────────────────────────────────────────────────────
const INDUSTRY_INTEL = {
  "Events": {
    noVideoHook:  "Your venue hosts world-class events  -  but without professional video, those moments exist only for the people in the room. The right campaign extends your reach to every planner, corporate client, and guest who wasn't there.",
    hasVideoHook: "You already produce content  -  the question is whether it's converting browsers into bookings. We build video strategies for venues that turn views into venue hire enquiries.",
    benchmarkRef: "Top Lagos venues run quarterly brand films and see up to 3× higher occupancy from content-driven bookings.",
  },
  "Education": {
    noVideoHook:  "Prospective students are judging your programme quality by what they see online before they ever contact you. Static posts don't show culture  -  video does.",
    hasVideoHook: "You have video content  -  but is it the kind that makes a prospective student say 'that's where I want to study'?",
    benchmarkRef: "Academies using structured video storytelling see 3× longer time-on-page and higher enrolment inquiry rates.",
  },
  "Consulting & Finance": {
    noVideoHook:  "Your expertise is invisible to clients who don't already know you. A single well-produced thought leadership series positions your firm above competitors relying only on PDF credentials.",
    hasVideoHook: "You're already investing in content. The gap is production quality that builds authority.",
    benchmarkRef: "Lagos professional services firms using video case studies report 2× faster client acquisition.",
  },
  "Healthcare": {
    noVideoHook:  "Patients choose clinics they trust  -  and trust is built visually. A facility tour video and doctor introductions convert more website visitors than any amount of text.",
    hasVideoHook: "You have content  -  the question is whether it builds the patient trust that drives bookings.",
    benchmarkRef: "Healthcare providers with professional video see 40% higher appointment conversion rates.",
  },
  "Hospitality": {
    noVideoHook:  "Guests book what they can see. Hotels and restaurants with professional video get significantly more direct bookings than those relying on static photos.",
    hasVideoHook: "You're creating content  -  the next level is cinematic quality that makes guests choose you over competitors before they've visited.",
    benchmarkRef: "Hospitality brands with video content see 2-3× more direct bookings vs photo-only listings.",
  },
  "Technology": {
    noVideoHook:  "Your product solves real problems  -  but without video, potential clients can't feel that impact. A product demo video converts more than any feature list.",
    hasVideoHook: "You have video content  -  is it the kind that makes decision-makers say 'we need this'?",
    benchmarkRef: "Tech companies using product video see 80% higher conversion rates on landing pages.",
  },
};

function getIntel(industry) {
  // Try exact match, then partial match
  if (INDUSTRY_INTEL[industry]) return INDUSTRY_INTEL[industry];
  const lower = (industry || '').toLowerCase();
  for (const [key, val] of Object.entries(INDUSTRY_INTEL)) {
    if (lower.includes(key.toLowerCase()) || key.toLowerCase().includes(lower)) return val;
  }
  return INDUSTRY_INTEL["Events"]; // fallback
}

// ── Metrics HTML block ────────────────────────────────────────────────────────
function buildMetricsHtml({ platform, hasVideo, hasCampaign, weakDigital, totalScore, reviewsCount }) {
  const rating     = totalScore   ? `${totalScore}/5`  : 'Not listed';
  const revN       = reviewsCount || 0;
  const revFmt     = revN >= 1000 ? `${(revN/1000).toFixed(1)}K` : revN > 0 ? `${revN}` : 'No reviews found';
  const videoText  = hasVideo    ? 'Detected'   : 'None found';
  const videoColor = hasVideo    ? '#1a7a4a'    : '#c0392b';
  const campText   = hasCampaign ? 'Detected'   : 'None found';
  const campColor  = hasCampaign ? '#1a7a4a'    : '#888888';
  const platFmt    = platform && platform !== 'Unknown' ? platform : 'Not detected';
  const platColor  = platform && platform !== 'Unknown' ? '#0B0B0B' : '#888888';
  const gapLabel   = hasVideo && hasCampaign ? 'Low'    : hasVideo || hasCampaign ? 'Medium' : 'High';
  const gapColor   = gapLabel === 'Low'      ? '#1a7a4a': gapLabel === 'Medium'   ? '#8C7E52' : '#c0392b';
  const reach      = reviewsToReach(revN);
  const curLeads   = Math.round(reach * 0.020 * contentMultiplier(hasVideo, hasCampaign) * 0.015);
  const vidLeads   = Math.round(reach * 0.020 * 1.70 * 0.015);
  const leadsNow   = curLeads > 0 ? `~${curLeads}/mo`  : 'Low activity';
  const leadsVideo = vidLeads > 0 ? `~${vidLeads}/mo`  : 'Needs content';

  return `<table width='100%' cellpadding='0' cellspacing='0' border='0' style='margin-bottom:14px;border-collapse:collapse;'><tr><td width='25%' style='padding:10px 12px;border:1px solid #D9D9D9;vertical-align:top;background:#fff;'><p style='margin:0 0 4px;font-size:9px;color:#999;text-transform:uppercase;letter-spacing:1.5px;font-weight:700;'>Google Rating</p><p style='margin:0;font-size:13px;font-weight:700;color:#0B0B0B;'>${rating}</p></td><td width='25%' style='padding:10px 12px;border:1px solid #D9D9D9;vertical-align:top;background:#fff;'><p style='margin:0 0 4px;font-size:9px;color:#999;text-transform:uppercase;letter-spacing:1.5px;font-weight:700;'>Google Reviews</p><p style='margin:0;font-size:13px;font-weight:700;color:#0B0B0B;'>${revFmt}</p></td><td width='25%' style='padding:10px 12px;border:1px solid #D9D9D9;vertical-align:top;background:#fff;'><p style='margin:0 0 4px;font-size:9px;color:#999;text-transform:uppercase;letter-spacing:1.5px;font-weight:700;'>Video Content</p><p style='margin:0;font-size:13px;font-weight:700;color:${videoColor};'>${videoText}</p></td><td width='25%' style='padding:10px 12px;border:1px solid #D9D9D9;vertical-align:top;background:#fff;'><p style='margin:0 0 4px;font-size:9px;color:#999;text-transform:uppercase;letter-spacing:1.5px;font-weight:700;'>Campaigns</p><p style='margin:0;font-size:13px;font-weight:700;color:${campColor};'>${campText}</p></td></tr><tr><td width='25%' style='padding:10px 12px;border:1px solid #E8DFC8;vertical-align:top;background:#FFF9EC;'><p style='margin:0 0 4px;font-size:9px;color:#8C7E52;text-transform:uppercase;letter-spacing:1.5px;font-weight:700;'>Platform Found</p><p style='margin:0;font-size:13px;font-weight:700;color:${platColor};'>${platFmt}</p></td><td width='25%' style='padding:10px 12px;border:1px solid #E8DFC8;vertical-align:top;background:#FFF9EC;'><p style='margin:0 0 4px;font-size:9px;color:#8C7E52;text-transform:uppercase;letter-spacing:1.5px;font-weight:700;'>Content Gap</p><p style='margin:0;font-size:13px;font-weight:700;color:${gapColor};'>${gapLabel}</p></td><td width='25%' style='padding:10px 12px;border:1px solid #E8DFC8;vertical-align:top;background:#FFF9EC;'><p style='margin:0 0 4px;font-size:9px;color:#8C7E52;text-transform:uppercase;letter-spacing:1.5px;font-weight:700;'>Est. Leads Now</p><p style='margin:0;font-size:13px;font-weight:700;color:#6B5E3A;'>${leadsNow}</p></td><td width='25%' style='padding:10px 12px;border:1px solid #E8DFC8;vertical-align:top;background:#FFF9EC;'><p style='margin:0 0 4px;font-size:9px;color:#8C7E52;text-transform:uppercase;letter-spacing:1.5px;font-weight:700;'>Est. Leads + Video</p><p style='margin:0;font-size:13px;font-weight:700;color:#1a7a4a;'>${leadsVideo}</p></td></tr></table>`;
}

// ── Hook generator ────────────────────────────────────────────────────────────
function generateHook({ name, industry, totalScore, reviewsCount, platform, hasVideo, hasCampaign, weakDigital }) {
  const intel   = getIntel(industry);
  const metrics = buildMetricsHtml({ platform, hasVideo, hasCampaign, weakDigital, totalScore, reviewsCount });

  let repAnchor = '';
  if (totalScore && reviewsCount > 0) {
    const revFmt = reviewsCount >= 1000 ? `${(reviewsCount / 1000).toFixed(1)}K` : `${reviewsCount}`;
    repAnchor = `${name} has a ${totalScore}/5 rating across ${revFmt} Google reviews. That kind of reputation takes years to build. `;
  }

  let narrative;
  if (hasVideo && hasCampaign) {
    narrative = `${repAnchor}${intel.hasVideoHook} ${intel.benchmarkRef}`;
  } else if (hasVideo) {
    narrative = `${repAnchor}${intel.hasVideoHook} ${intel.benchmarkRef}`;
  } else if (hasCampaign) {
    narrative = `${repAnchor}You're actively running campaigns  -  the next level is video production quality that turns those impressions into real enquiries. ${intel.benchmarkRef}`;
  } else {
    narrative = `${repAnchor}${intel.noVideoHook} ${intel.benchmarkRef}`;
  }

  return `${metrics}<p style='margin:0;font-size:14px;color:#3a3a3a;line-height:1.8;'>${narrative}</p>`;
}

// ── Research a single company ─────────────────────────────────────────────────
async function researchCompany(name, domain, industry) {
  const allSnippets = [];

  // Search 1: Social platform presence
  const r1 = await braveSearch(`"${name}" site:instagram.com OR site:youtube.com OR site:tiktok.com OR site:linkedin.com`, 5);
  allSnippets.push(...r1.map(r => `${r.title || ""} ${r.description || ""}`));
  process.stdout.write(` social(${r1.length})`);
  await delay(450);

  // Search 2: Video & campaign activity
  const r2 = await braveSearch(`"${name}" Nigeria video OR "brand film" OR campaign OR "product launch" 2024 OR 2025`, 5);
  allSnippets.push(...r2.map(r => `${r.title || ""} ${r.description || ""}`));
  process.stdout.write(` content(${r2.length})`);
  await delay(450);

  // Search 3: Google presence (rating, reviews)
  const r3 = await braveSearch(`"${name}" Lagos Nigeria reviews OR rating`, 4);
  const s3 = r3.map(r => `${r.title || ""} ${r.description || ""}`);
  allSnippets.push(...s3);
  process.stdout.write(` reviews(${r3.length})`);

  // Parse signals
  const combinedText = allSnippets.join(" ");
  const platform    = detectPlatform(allSnippets);
  const hasVideo    = detectVideoPresence(combinedText);
  const hasCampaign = detectActiveCampaigns(combinedText);
  const weakDigital = detectWeakDigitalSignals(combinedText);

  // Try to extract Google rating from snippets
  let totalScore = null;
  let reviewsCount = 0;
  const ratingMatch = combinedText.match(/(\d\.\d)\s*(?:\/5|out of 5|stars?).*?(\d[\d,]*)\s*(?:reviews?|ratings?)/i);
  if (ratingMatch) {
    totalScore = parseFloat(ratingMatch[1]);
    reviewsCount = parseInt(ratingMatch[2].replace(/,/g, ''));
  }

  const hook = generateHook({ name, industry, totalScore, reviewsCount, platform, hasVideo, hasCampaign, weakDigital });

  return {
    domain,
    platform,
    hasVideo,
    hasCampaign,
    weakDigital,
    totalScore,
    reviewsCount,
    hook,
    researchedAt: new Date().toISOString(),
  };
}

// ── Main ──────────────────────────────────────────────────────────────────────
async function main() {
  console.log("=== Studio10n  -  Research Imported Contacts ===");
  console.log(`Mode: ${isDryRun ? "DRY RUN" : "WRITE"}\n`);

  if (!fs.existsSync(PROSPECTS_CSV)) {
    console.error("prospects.csv not found. Import contacts first.");
    process.exit(1);
  }

  const { headers, rows } = parseCSV(PROSPECTS_CSV);

  // Find prospects with empty or generic hooks
  const needsResearch = rows.filter(r => {
    const hook = (r.hook || '').trim();
    return !hook || hook === 'I think video could really help you stand out';
  });

  if (needsResearch.length === 0) {
    console.log("All prospects already have hooks. Nothing to research.");
    return;
  }

  console.log(`Found ${needsResearch.length} prospects without hooks (out of ${rows.length} total)\n`);

  // Load social cache
  let cache = {};
  if (fs.existsSync(SOCIAL_CACHE)) {
    try { cache = JSON.parse(fs.readFileSync(SOCIAL_CACHE, "utf-8")); }
    catch (_) { cache = {}; }
  }

  let researched = 0, cached = 0;

  for (let i = 0; i < needsResearch.length; i++) {
    const p = needsResearch[i];
    const email = (p.email || '').trim();
    const domain = email.includes('@') ? email.split('@')[1].toLowerCase() : '';
    const company = p.company || p.name || domain;
    const industry = p.industry || '';

    if (!domain) {
      console.log(`  SKIP [no domain] ${company}`);
      continue;
    }

    // Check cache first
    if (cache[domain]) {
      console.log(`  CACHED ${company} (${domain})`);
      p.hook = cache[domain].hook;
      cached++;
      continue;
    }

    process.stdout.write(`[${i + 1}/${needsResearch.length}] ${company} (${domain}) ...`);
    const data = await researchCompany(company, domain, industry);
    cache[domain] = data;
    p.hook = data.hook;
    researched++;

    process.stdout.write(`\n  ↳ platform:${data.platform} | video:${data.hasVideo ? "yes" : "no"} | campaign:${data.hasCampaign ? "yes" : "no"}\n`);
    await delay(700);
  }

  console.log(`\n${"─".repeat(60)}`);
  console.log(`Researched: ${researched} new  |  From cache: ${cached}`);
  console.log(`${"─".repeat(60)}\n`);

  if (isDryRun) {
    console.log("Dry run  -  no files written.");
    return;
  }

  // Write updated prospects.csv
  const escape = v => /[,"\n]/.test(v || '') ? `"${(v||'').replace(/"/g, '""')}"` : (v || '');
  const csvLines = rows.map(r => headers.map(h => escape(r[h])).join(','));
  fs.writeFileSync(PROSPECTS_CSV, [headers.join(','), ...csvLines].join('\n') + '\n');
  console.log(`Updated prospects.csv (${rows.length} rows)`);

  // Update social cache
  fs.writeFileSync(SOCIAL_CACHE, JSON.stringify(cache, null, 2));
  console.log(`Updated prospects-social.json (${Object.keys(cache).length} entries)`);
}

main().catch(console.error);
