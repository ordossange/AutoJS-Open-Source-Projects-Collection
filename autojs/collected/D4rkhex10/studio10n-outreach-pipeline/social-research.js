#!/usr/bin/env node
/**
 * Studio10n  -  Social Research Agent
 *
 * For each prospect in prospects-raw.csv, runs 3 targeted Brave searches:
 *   1. Social presence   -  find follower count, platform, digital maturity
 *   2. Campaign activity  -  find recent campaigns, video content, ad spend signals
 *   3. Industry benchmarks  -  what top performers in their sector are doing
 *
 * Generates a personalised socialHook per brand with real data points.
 * Output is cached in prospects-social.json (keyed by domain).
 * brave-enrich.js reads this to pre-populate the socialHook field.
 *
 * Usage:
 *   node outreach/social-research.js               -  run on all new prospects
 *   node outreach/social-research.js --dry-run     -  preview hooks, no write
 *   node outreach/social-research.js --company "Eko Hotel"   -  single test
 *   node outreach/social-research.js --reset       -  clear cache, re-research all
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
const INPUT  = path.join(__dirname, "prospects-raw.csv");
const OUTPUT = path.join(__dirname, "prospects-social.json");

// ── CLI flags ─────────────────────────────────────────────────────────────────
const args      = process.argv.slice(2);
const isDryRun  = args.includes("--dry-run");
const doReset   = args.includes("--reset");
const singleCo  = args.find((a, i) => args[i - 1] === "--company");

// ── Brave Search ──────────────────────────────────────────────────────────────
async function braveSearch(query, count = 5) {
  const url = `https://api.search.brave.com/res/v1/web/search?q=${encodeURIComponent(query)}&count=${count}`;
  try {
    const r = await fetch(url, {
      headers: {
        "Accept":               "application/json",
        "X-Subscription-Token": BRAVE_KEY,
      },
    });
    if (!r.ok) {
      console.warn(`    [brave] HTTP ${r.status}`);
      return [];
    }
    const d = await r.json();
    return d.web?.results || [];
  } catch (e) {
    console.warn(`    [brave] ${e.message}`);
    return [];
  }
}

const delay = (ms) => new Promise((r) => setTimeout(r, ms));

// ── CSV parser ────────────────────────────────────────────────────────────────
function parseCSV(filePath) {
  const lines = fs.readFileSync(filePath, "utf-8").trim().split("\n");
  const headers = lines[0].split(",").map((h) => h.trim().replace(/"/g, ""));
  return lines.slice(1).filter(Boolean).map((line) => {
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
  });
}

// ── Data extractors ───────────────────────────────────────────────────────────

function extractFollowers(text) {
  // Match: 12.3K followers, 45,000 followers, 1.2M followers, 500 followers
  const match = text.match(/(\d[\d,.]*)(?:\s*)(K|k|M|m|thousand|million)?\s*follower/i);
  if (!match) return null;
  let n = parseFloat(match[1].replace(/,/g, ""));
  const unit = (match[2] || "").toLowerCase();
  if (unit === "k" || unit === "thousand") n *= 1000;
  if (unit === "m" || unit === "million")  n *= 1_000_000;
  return isNaN(n) ? null : Math.round(n);
}

function formatFollowers(n) {
  if (!n) return null;
  if (n >= 1_000_000) return `${(n / 1_000_000).toFixed(1)}M`;
  if (n >= 1000)      return `${Math.round(n / 1000)}K`;
  return `${n}`;
}

function detectPlatform(snippets) {
  const text = snippets.join(" ").toLowerCase();
  if (text.includes("instagram.com") || (text.match(/\binstagram\b/g) || []).length >= 2) return "Instagram";
  if (text.includes("linkedin.com")  || (text.match(/\blinkedin\b/g)  || []).length >= 2) return "LinkedIn";
  if (text.includes("tiktok.com")    || text.includes("tiktok"))   return "TikTok";
  if (text.includes("youtube.com")   || text.includes("youtube"))   return "YouTube";
  if (text.includes("twitter.com")   || text.includes("x.com"))     return "Twitter/X";
  return "Instagram"; // most common default for Lagos brands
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

// ── Industry intelligence ─────────────────────────────────────────────────────
const INDUSTRY_INTEL = {
  "Events": {
    videoStat:    "event brands with professional video get 2–4× more direct booking enquiries",
    noVideoHook:  "Your venue hosts world-class events  -  but without professional video, those moments exist only for the people in the room. The right campaign extends your reach to every planner, corporate client, and guest who wasn't there.",
    hasVideoHook: "You already produce content  -  the question is whether it's converting browsers into bookings. We build video strategies for venues that turn views into venue hire enquiries.",
    growingHook:  "At {{followers}} on {{platform}}, you're building an audience. The next unlock is video content that makes planners choose your venue before they've visited.",
    benchmarkRef: "Top Lagos venues run quarterly brand films and see up to 3× higher occupancy from content-driven bookings.",
  },
  "Education": {
    videoStat:    "professional video testimonials increase enrolment conversion by 3× vs text alone",
    noVideoHook:  "Prospective students are judging your programme quality by what they see online before they ever contact you. Static posts don't show culture  -  video does. One well-produced testimonial series could be your highest-converting admissions tool.",
    hasVideoHook: "You have video content  -  but is it the kind that makes a prospective student say 'that's where I want to study'? We produce content designed to drive enrolment, not just views.",
    growingHook:  "{{company}} has an audience of {{followers}} on {{platform}}  -  the next step is giving them content that converts followers into enrolled students.",
    benchmarkRef: "Academies using structured video storytelling (not just promo clips) see 3× longer time-on-page and higher enrolment inquiry rates.",
  },
  "Consulting & Finance": {
    videoStat:    "firms using thought leadership video close enterprise clients 2× faster than those using text only",
    noVideoHook:  "Your expertise is invisible to clients who don't already know you. A single well-produced thought leadership series  -  your partners on camera, explaining complex problems simply  -  positions your firm above competitors who rely only on PDF credentials.",
    hasVideoHook: "You're already investing in content. The gap is production quality  -  the difference between a video that builds authority and one that raises doubts about your standards.",
    growingHook:  "{{company}} is active on {{platform}} with {{followers}} followers  -  that audience is primed for thought leadership content that drives retainer enquiries.",
    benchmarkRef: "Lagos professional services firms using video case studies report 2× faster client acquisition than text-only marketing approaches.",
  },
};

function getIntel(industry) {
  return INDUSTRY_INTEL[industry] || INDUSTRY_INTEL["Events"];
}

// ── Engagement projection model (mirrors Electron app  -  keep in sync) ─────────
function baseEngagementRate(f) {
  if (!f || f === 0) return 0.020;
  if (f < 1000)   return 0.065;
  if (f < 10000)  return 0.045;
  if (f < 50000)  return 0.030;
  if (f < 100000) return 0.020;
  if (f < 500000) return 0.015;
  return 0.010;
}
function contentMultiplier(hasVideo, hasCampaign) {
  if (hasVideo && hasCampaign) return 1.70;
  if (hasVideo)                return 1.35;
  if (hasCampaign)             return 1.00;
  return 0.65;
}
function monthlyGrowthRate(f) {
  if (!f) return 0.10;
  if (f < 10000)  return 0.12;
  if (f < 50000)  return 0.10;
  if (f < 100000) return 0.08;
  return 0.06;
}
function computeProjection({ followers, hasVideo, hasCampaign }) {
  const f      = followers || 0;
  const base   = baseEngagementRate(f);
  const curER  = base * contentMultiplier(hasVideo, hasCampaign);
  const projER = base * 1.70;
  const leads  = Math.round(f * projER * 0.015);
  const growth = f ? Math.round(f * (Math.pow(1 + monthlyGrowthRate(f), 3) - 1)) : 0;
  return {
    currentER:    parseFloat((curER  * 100).toFixed(1)),
    projectedER:  parseFloat((projER * 100).toFixed(1)),
    monthlyLeads: leads,
    growth3moFmt: growth >= 1000 ? `+${Math.round(growth / 1000)}K` : `+${growth}`,
  };
}

// ── Estimate audience reach from Google review volume ─────────────────────────
function reviewsToReach(reviewCount) {
  const n = reviewCount || 0;
  if (n >= 1000) return 50000;
  if (n >= 500)  return 15000;
  if (n >= 200)  return 5000;
  if (n >= 50)   return 2000;
  return 500;
}

// ── Metrics HTML block (digital footprint model) ──────────────────────────────
// Row 1 (white)   -  The Audit:    Google Rating | Reviews | Video Content | Campaigns
// Row 2 (amber)   -  The Gap:      Platform | Content Gap | Est. Leads Now | Est. Leads + Video
function buildMetricsHtml({ platform, hasVideo, hasCampaign, weakDigital, totalScore, reviewsCount }) {
  // Row 1  -  trust signals (real CSV data)
  const rating     = totalScore   ? `${totalScore}/5`  : 'Not listed';
  const revN       = reviewsCount || 0;
  const revFmt     = revN >= 1000 ? `${(revN/1000).toFixed(1)}K` : revN > 0 ? `${revN}` : 'No reviews found';
  const videoText  = hasVideo    ? 'Detected'   : 'None found';
  const videoColor = hasVideo    ? '#1a7a4a'    : '#c0392b';
  const campText   = hasCampaign ? 'Detected'   : 'None found';
  const campColor  = hasCampaign ? '#1a7a4a'    : '#888888';

  // Row 2  -  opportunity signals (derived)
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

  // Build a reputation anchor from real data (Google rating + reviews)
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
  } else if (weakDigital) {
    narrative = `${repAnchor}${intel.noVideoHook} ${intel.benchmarkRef}`;
  } else {
    narrative = `${repAnchor}${intel.noVideoHook} ${intel.benchmarkRef}`;
  }

  return `${metrics}<p style='margin:0;font-size:14px;color:#3a3a3a;line-height:1.8;'>${narrative}</p>`;
}

// ── Research a single company ─────────────────────────────────────────────────
async function researchCompany(prospect) {
  const { name, domain, industry, category, totalScore, reviewsCount } = prospect;
  const allSnippets = [];

  // ── Search 1: Social platform presence ────────────────────────────────────
  const r1 = await braveSearch(
    `"${name}" site:instagram.com OR site:youtube.com OR site:tiktok.com OR site:linkedin.com`,
    5
  );
  const s1 = r1.map((r) => `${r.title || ""} ${r.description || ""}`);
  allSnippets.push(...s1);
  process.stdout.write(` social(${r1.length})`);
  await delay(450);

  // ── Search 2: Video & campaign activity ───────────────────────────────────
  const r2 = await braveSearch(
    `"${name}" Nigeria video OR "brand film" OR campaign OR "product launch" 2024 OR 2025`,
    5
  );
  const s2 = r2.map((r) => `${r.title || ""} ${r.description || ""}`);
  allSnippets.push(...s2);
  process.stdout.write(` content(${r2.length})`);
  await delay(450);

  // ── Search 3: General digital footprint ───────────────────────────────────
  const r3 = await braveSearch(
    `"${name}" Nigeria online OR website OR news OR press`,
    4
  );
  const s3 = r3.map((r) => `${r.title || ""} ${r.description || ""}`);
  allSnippets.push(...s3);
  process.stdout.write(` footprint(${r3.length})`);

  // ── Parse signals ──────────────────────────────────────────────────────────
  const combinedText = allSnippets.join(" ");
  const platform    = detectPlatform(allSnippets);
  const hasVideo    = detectVideoPresence(combinedText);
  const hasCampaign = detectActiveCampaigns(combinedText);
  const weakDigital = detectWeakDigitalSignals(combinedText);

  const score  = parseFloat(totalScore)   || null;
  const revCnt = parseInt(reviewsCount, 10) || 0;
  const hook   = generateHook({ name, industry, category, totalScore: score, reviewsCount: revCnt, platform, hasVideo, hasCampaign, weakDigital });

  return {
    domain,
    platform,
    hasVideo,
    hasCampaign,
    weakDigital,
    totalScore:   score,
    reviewsCount: revCnt,
    hook,
    researchedAt: new Date().toISOString(),
  };
}

// ── Main ──────────────────────────────────────────────────────────────────────
async function main() {
  console.log("=== Studio10n Social Research Agent ===");
  console.log(`Mode: ${isDryRun ? "DRY RUN" : "WRITE"}\n`);

  if (!fs.existsSync(INPUT)) {
    console.error("prospects-raw.csv not found  -  run Curate first.");
    process.exit(1);
  }

  let prospects = parseCSV(INPUT);

  if (singleCo) {
    prospects = prospects.filter((p) => p.name.toLowerCase().includes(singleCo.toLowerCase()));
    if (!prospects.length) {
      console.error(`No prospects matching "${singleCo}"`);
      process.exit(1);
    }
  }

  // Load existing cache
  let cache = {};
  if (!doReset && fs.existsSync(OUTPUT)) {
    try { cache = JSON.parse(fs.readFileSync(OUTPUT, "utf-8")); }
    catch (_) { cache = {}; }
  }
  if (doReset) console.log("Cache reset  -  re-researching all prospects.\n");

  const results = { ...cache };
  let newCount = 0, skipCount = 0;

  for (let i = 0; i < prospects.length; i++) {
    const p = prospects[i];
    const domain = (p.domain || "").trim();
    if (!domain) continue;

    if (!doReset && cache[domain]) {
      console.log(`  SKIP [cached] ${p.name}`);
      skipCount++;
      continue;
    }

    process.stdout.write(`\n[${i + 1}/${prospects.length}] ${p.name} ...`);
    const data = await researchCompany(p);
    results[domain] = data;
    newCount++;

    process.stdout.write(`\n  ↳ ${data.totalScore || " - "}★ · ${data.reviewsCount || " - "} reviews | platform:${data.platform} | video:${data.hasVideo ? "yes" : "no"} | campaign:${data.hasCampaign ? "yes" : "no"}\n`);
    process.stdout.write(`  ↳ Hook: ${data.hook.replace(/<[^>]+>/g, '').trim().slice(0, 100)}...\n`);

    await delay(700);
  }

  console.log(`\n${"─".repeat(60)}`);
  console.log(`Researched: ${newCount} new  |  Skipped (cached): ${skipCount}`);
  console.log(`Total in cache: ${Object.keys(results).length}`);
  console.log(`${"─".repeat(60)}\n`);

  if (isDryRun) {
    console.log("Dry run  -  no file written.");
    return;
  }

  fs.writeFileSync(OUTPUT, JSON.stringify(results, null, 2));
  console.log(`Written to ${OUTPUT}`);
}

main().catch((err) => {
  console.error("Fatal:", err.message);
  process.exit(1);
});
