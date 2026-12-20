#!/usr/bin/env node
/**
 * Prepare branded follow-ups for contacts that opened emails.
 *
 * 1. Runs Brave social research on any domains missing from prospects-social.json
 * 2. Generates branded HTML hooks (same format as Iyewo email)
 * 3. Writes all contacts to prospects.csv with template=branded
 *
 * Usage:
 *   node outreach/prepare-followups.js              -- research + write CSV
 *   node outreach/prepare-followups.js --dry-run    -- preview only
 */
const fs   = require("fs");
const path = require("path");

// ── Env ──────────────────────────────────────────────────────────────────────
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
if (!BRAVE_KEY) { console.error("ERROR: BRAVE_SEARCH_API_KEY not set"); process.exit(1); }

const SOCIAL_PATH = path.join(__dirname, "prospects-social.json");
const OUTPUT_CSV  = path.join(__dirname, "prospects.csv");
const DRY_RUN     = process.argv.includes("--dry-run");

// ── Follow-up contacts (from tracking opens) ────────────────────────────────
const contacts = [
  // HOT: 3x opens
  { email: "didi.uwem@teamapt.com",      company: "TeamApt",      name: "Didi",     domain: "teamapt.com",    industry: "Consulting & Finance" },
  // HOT: 2x opens
  { email: "razaq@cowrywise.com",         company: "Cowrywise",    name: "Razaq",    domain: "cowrywise.com",  industry: "Consulting & Finance" },
  { email: "eneyi@risevest.com",          company: "Risevest",     name: "Eneyi",    domain: "risevest.com",   industry: "Consulting & Finance" },
  { email: "norah@kuda.com",             company: "Kuda",         name: "Norah",    domain: "kuda.com",       industry: "Consulting & Finance" },
  // WARM: 1x opens
  { email: "elias@propertypro.ng",        company: "PropertyPro",  name: "Elias",    domain: "propertypro.ng", industry: "Events" },
  { email: "ope@onepipe.io",             company: "OnePipe",      name: "Ope",      domain: "onepipe.io",     industry: "Consulting & Finance" },
  { email: "misan@risevest.com",         company: "Risevest",     name: "Misan",    domain: "risevest.com",   industry: "Consulting & Finance" },
  { email: "amandine@paystack.com",      company: "Paystack",     name: "Amandine", domain: "paystack.com",   industry: "Consulting & Finance" },
  { email: "gary.johnson@kuda.com",      company: "Kuda",         name: "Gary",     domain: "kuda.com",       industry: "Consulting & Finance" },
  { email: "dmitry.filippov@kuda.com",   company: "Kuda",         name: "Dmitry",   domain: "kuda.com",       industry: "Consulting & Finance" },
  { email: "daniel.hegarty@kuda.com",    company: "Kuda",         name: "Daniel",   domain: "kuda.com",       industry: "Consulting & Finance" },
  { email: "babs@kuda.com",             company: "Kuda",         name: "Babs",     domain: "kuda.com",       industry: "Consulting & Finance" },
  { email: "hello@techdella.com",        company: "Techdella",    name: "there",    domain: "techdella.com",  industry: "Consulting & Finance" },
  { email: "enquiries@hiitplc.com",      company: "HiiT Plc",    name: "there",    domain: "hiitplc.com",    industry: "Education" },
];

// ── Brave Search ─────────────────────────────────────────────────────────────
async function braveSearch(query, count = 5) {
  const url = `https://api.search.brave.com/res/v1/web/search?q=${encodeURIComponent(query)}&count=${count}`;
  try {
    const r = await fetch(url, {
      headers: { "Accept": "application/json", "X-Subscription-Token": BRAVE_KEY },
    });
    if (!r.ok) { console.warn(`    [brave] HTTP ${r.status}`); return []; }
    const d = await r.json();
    return d.web?.results || [];
  } catch (e) { console.warn(`    [brave] ${e.message}`); return []; }
}

const delay = (ms) => new Promise((r) => setTimeout(r, ms));

// ── Signal detectors ─────────────────────────────────────────────────────────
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

// ── Industry intelligence ────────────────────────────────────────────────────
const INDUSTRY_INTEL = {
  "Events": {
    noVideoHook:  "Your brand hosts world-class events - but without professional video, those moments exist only for the people in the room. The right campaign extends your reach to every planner, corporate client, and guest who wasn't there.",
    hasVideoHook: "You already produce content - the question is whether it's converting browsers into bookings. We build video strategies that turn views into real enquiries.",
    benchmarkRef: "Top Lagos brands run quarterly brand films and see up to 3\u00d7 higher engagement from content-driven marketing.",
  },
  "Consulting & Finance": {
    noVideoHook:  "Your expertise is invisible to clients who don't already know you. A single well-produced thought leadership series - your team on camera, explaining complex problems simply - positions your brand above competitors who rely only on text and PDFs.",
    hasVideoHook: "You're already investing in content. The gap is production quality - the difference between a video that builds authority and one that raises doubts about your standards.",
    benchmarkRef: "Lagos fintech and finance brands using video case studies report 2\u00d7 faster client acquisition than text-only marketing approaches.",
  },
  "Education": {
    noVideoHook:  "Prospective students are judging your programme quality by what they see online before they ever contact you. Static posts don't show culture - video does. One well-produced testimonial series could be your highest-converting admissions tool.",
    hasVideoHook: "You have video content - but is it the kind that makes a prospective student say 'that's where I want to study'? We produce content designed to drive enrolment, not just views.",
    benchmarkRef: "Academies using structured video storytelling see 3\u00d7 longer time-on-page and higher enrolment inquiry rates.",
  },
};

function getIntel(industry) {
  return INDUSTRY_INTEL[industry] || INDUSTRY_INTEL["Consulting & Finance"];
}

// ── Metrics HTML + Hook generator (same format as Iyewo email) ──────────────
function reviewsToReach(n) {
  if (n >= 1000) return 50000;
  if (n >= 500)  return 15000;
  if (n >= 200)  return 5000;
  if (n >= 50)   return 2000;
  return 500;
}

function contentMultiplier(hasVideo, hasCampaign) {
  if (hasVideo && hasCampaign) return 1.70;
  if (hasVideo)                return 1.35;
  if (hasCampaign)             return 1.00;
  return 0.65;
}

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
    narrative = `${repAnchor}You're actively running campaigns - the next level is video production quality that turns those impressions into real enquiries. ${intel.benchmarkRef}`;
  } else {
    narrative = `${repAnchor}${intel.noVideoHook} ${intel.benchmarkRef}`;
  }

  return `${metrics}<p style='margin:0;font-size:14px;color:#3a3a3a;line-height:1.8;'>${narrative}</p>`;
}

// ── Research a single domain via Brave ───────────────────────────────────────
async function researchDomain(company, domain, industry) {
  const allSnippets = [];

  // Search 1: Social platform presence
  const r1 = await braveSearch(`"${company}" site:instagram.com OR site:youtube.com OR site:tiktok.com OR site:linkedin.com`, 5);
  allSnippets.push(...r1.map(r => `${r.title || ""} ${r.description || ""}`));
  process.stdout.write(` social(${r1.length})`);
  await delay(500);

  // Search 2: Video & campaign activity
  const r2 = await braveSearch(`"${company}" Nigeria video OR "brand film" OR campaign OR "product launch" 2024 OR 2025 OR 2026`, 5);
  allSnippets.push(...r2.map(r => `${r.title || ""} ${r.description || ""}`));
  process.stdout.write(` content(${r2.length})`);
  await delay(500);

  // Search 3: General digital footprint
  const r3 = await braveSearch(`"${company}" Nigeria online OR website OR digital OR news`, 4);
  allSnippets.push(...r3.map(r => `${r.title || ""} ${r.description || ""}`));
  process.stdout.write(` footprint(${r3.length})`);

  const combinedText = allSnippets.join(" ");
  const platform    = detectPlatform(allSnippets);
  const hasVideo    = detectVideoPresence(combinedText);
  const hasCampaign = detectActiveCampaigns(combinedText);
  const weakDigital = detectWeakDigitalSignals(combinedText);

  const hook = generateHook({ name: company, industry, totalScore: null, reviewsCount: 0, platform, hasVideo, hasCampaign, weakDigital });

  return {
    domain,
    platform,
    hasVideo,
    hasCampaign,
    weakDigital,
    totalScore: null,
    reviewsCount: 0,
    hook,
    researchedAt: new Date().toISOString(),
  };
}

// ── Main ─────────────────────────────────────────────────────────────────────
async function main() {
  console.log("Prepare Follow-Up Pipeline (Branded Template)");
  console.log("==============================================");
  console.log(`Contacts: ${contacts.length}`);
  console.log(`Mode: ${DRY_RUN ? "DRY RUN" : "LIVE"}\n`);

  // Load existing social research
  let socialData = {};
  if (fs.existsSync(SOCIAL_PATH)) {
    socialData = JSON.parse(fs.readFileSync(SOCIAL_PATH, "utf-8"));
  }

  // Find unique domains that need research
  const uniqueDomains = [...new Set(contacts.map(c => c.domain))];
  const needsResearch = uniqueDomains.filter(d => !socialData[d]);
  const alreadyHave   = uniqueDomains.filter(d => socialData[d]);

  console.log(`Domains with hooks: ${alreadyHave.length} (${alreadyHave.join(", ")})`);
  console.log(`Domains need research: ${needsResearch.length} (${needsResearch.join(", ")})\n`);

  // Research missing domains
  if (needsResearch.length > 0) {
    console.log("Running Brave research on missing domains...\n");

    for (const domain of needsResearch) {
      const contact = contacts.find(c => c.domain === domain);
      process.stdout.write(`  ${contact.company.padEnd(15)} (${domain})`);

      if (DRY_RUN) {
        console.log(" [SKIP - dry run]");
        continue;
      }

      const result = await researchDomain(contact.company, domain, contact.industry);
      socialData[domain] = result;
      console.log(` → ${result.platform}, video=${result.hasVideo}, campaigns=${result.hasCampaign}`);

      await delay(1000); // Rate limit between companies
    }

    if (!DRY_RUN) {
      // Save updated social data
      fs.writeFileSync(SOCIAL_PATH, JSON.stringify(socialData, null, 2));
      console.log(`\nSaved ${needsResearch.length} new entries to prospects-social.json`);
    }
  }

  // Build prospects.csv
  console.log("\nBuilding prospects.csv...\n");

  const csvHeader = "name,email,company,role,industry,hook,template";
  const csvRows = [];

  for (const c of contacts) {
    const social = socialData[c.domain];
    const hook = social ? social.hook.replace(/"/g, '""') : "";

    // CSV escape
    const esc = (v) => (v || "").includes(",") || (v || "").includes('"') ? `"${v}"` : v;

    csvRows.push([
      esc(c.name),
      c.email,
      esc(c.company),
      "",  // role
      esc(c.industry),
      `"${hook}"`,  // hook is always quoted (contains HTML)
      "branded",
    ].join(","));

    const hookPreview = social ? `✓ hook ready (${social.platform})` : "⚠ no hook";
    console.log(`  ${c.company.padEnd(15)} | ${c.email.padEnd(30)} | ${hookPreview}`);
  }

  if (DRY_RUN) {
    console.log("\nDRY RUN - CSV not written. Run without --dry-run to write.\n");
    console.log("Preview (first 3 rows):");
    console.log(csvHeader);
    csvRows.slice(0, 3).forEach(r => console.log(r.substring(0, 120) + "..."));
    return;
  }

  const csvContent = csvHeader + "\n" + csvRows.join("\n") + "\n";
  fs.writeFileSync(OUTPUT_CSV, csvContent);

  console.log(`\n${"=".repeat(50)}`);
  console.log(`✓ prospects.csv written: ${contacts.length} contacts`);
  console.log(`✓ Template: branded (for all)`);
  console.log(`✓ Social hooks: ${uniqueDomains.filter(d => socialData[d]).length}/${uniqueDomains.length} domains`);
  console.log(`\nNext step:`);
  console.log(`  node outreach/send.js --force              (dry run preview)`);
  console.log(`  node outreach/send.js --force --send       (send all)`);
  console.log(`${"=".repeat(50)}`);
}

main().catch(e => { console.error("Fatal:", e); process.exit(1); });
