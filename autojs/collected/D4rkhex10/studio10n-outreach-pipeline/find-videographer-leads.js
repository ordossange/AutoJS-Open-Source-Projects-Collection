#!/usr/bin/env node
/**
 * Studio10n  -  "Videographer Needed" Lead Scraper
 * ================================================
 * Multi-source scraper: Brave Search + Nairaland + MyJobMag
 * Finds posts from people/companies looking to hire videographers
 * in Lagos/Nigeria.
 *
 * Output: outreach/videographer-leads.json + videographer-leads.csv
 *
 * Usage:
 *   node outreach/find-videographer-leads.js           -- full run (all sources)
 *   node outreach/find-videographer-leads.js --brave    -- Brave only
 *   node outreach/find-videographer-leads.js --nairaland -- Nairaland only
 *   node outreach/find-videographer-leads.js --jobs     -- Job boards only
 */

const fs = require("fs");
const path = require("path");

// ── Load .env.local ──────────────────────────────────────────────────────────
const envPath = path.join(__dirname, ".env.local");
if (fs.existsSync(envPath)) {
  for (const line of fs.readFileSync(envPath, "utf-8").split("\n")) {
    const match = line.match(/^([^#=]+)=(.*)$/);
    if (match) process.env[match[1].trim()] = match[2].trim();
  }
}

const BRAVE_KEY = process.env.BRAVE_SEARCH_API_KEY || process.env.BRAVE_API_KEY || "";

const OUTPUT_JSON = path.join(__dirname, "videographer-leads.json");
const OUTPUT_CSV = path.join(__dirname, "videographer-leads.csv");

const args = process.argv.slice(2);
const RUN_BRAVE = args.length === 0 || args.includes("--brave");
const RUN_NAIRALAND = args.length === 0 || args.includes("--nairaland");
const RUN_JOBS = args.length === 0 || args.includes("--jobs");

// ── Shared Utils ─────────────────────────────────────────────────────────────

const CHROME_UA = "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36";

const URGENCY_KEYWORDS = [
  "urgent", "asap", "immediately", "today", "this week",
  "tomorrow", "budget available", "ready to hire", "needed now",
];

const PHONE_RE = /(?:\+?234|0)[789]\d{9}/g;
const EMAIL_RE = /[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}/g;
const WHATSAPP_RE = /wa\.me\/(\d+)/g;

const SKIP_DOMAINS = new Set([
  "youtube.com", "facebook.com", "pinterest.com", "tiktok.com",
  "shutterstock.com", "gettyimages.com", "istockphoto.com",
  "wikipedia.org", "wiktionary.org",
]);

function classifyType(text) {
  const lower = text.toLowerCase();
  if (/wedding/i.test(lower)) return "wedding";
  if (/corporate|company|brand/i.test(lower)) return "corporate";
  if (/event|conference|summit/i.test(lower)) return "event";
  if (/music\s*video/i.test(lower)) return "music_video";
  if (/real\s*estate|property/i.test(lower)) return "real_estate";
  if (/tiktok|instagram|reel|content/i.test(lower)) return "social_content";
  return "general";
}

function extractLocation(text) {
  const lower = text.toLowerCase();
  if (/abuja/i.test(lower)) return "Abuja";
  if (/port\s*harcourt/i.test(lower)) return "Port Harcourt";
  if (/ibadan/i.test(lower)) return "Ibadan";
  return "Lagos";
}

function extractContacts(text) {
  return {
    phones: [...new Set(text.match(PHONE_RE) || [])],
    emails: [...new Set(text.match(EMAIL_RE) || [])],
    whatsapp: [...new Set((text.match(WHATSAPP_RE) || []).map((w) => w.replace("wa.me/", "")))],
  };
}

function isUrgent(text) {
  const lower = text.toLowerCase();
  return URGENCY_KEYWORDS.filter((k) => lower.includes(k));
}

function sleep(ms) {
  return new Promise((r) => setTimeout(r, ms));
}

// Simple HTML tag stripper for extracting text
function stripTags(html) {
  return (html || "").replace(/<[^>]+>/g, " ").replace(/\s+/g, " ").trim();
}

// ══════════════════════════════════════════════════════════════════════════════
// SOURCE 1: BRAVE SEARCH
// ══════════════════════════════════════════════════════════════════════════════

const BRAVE_QUERY_SETS = [
  // Set 0: Direct "needed" posts
  [
    '"videographer needed" Lagos',
    '"need a videographer" Lagos Nigeria',
    '"looking for videographer" Lagos',
    '"hire videographer" Lagos Nigeria',
    '"videographer wanted" Nigeria',
  ],
  // Set 1: Corporate/event demand
  [
    '"corporate video" "videographer" Lagos',
    '"event coverage" "videographer needed" Lagos',
    '"wedding videographer" Lagos Nigeria',
    '"conference" "videographer" Lagos',
    '"product video" "videographer" Nigeria',
  ],
  // Set 2: Platform-specific
  [
    'site:nairaland.com "videographer" "Lagos"',
    'site:linkedin.com "videographer needed" Nigeria',
    '"videographer" "DM" Lagos Nigeria',
    '"content creator" "video" "needed" Lagos',
  ],
  // Set 3: Industry-specific
  [
    '"real estate" "videographer" Lagos Nigeria',
    '"music video" "videographer" Lagos',
    '"brand video" "production" Lagos "hire"',
    '"drone" "videographer" Lagos Nigeria',
    '"TikTok" OR "Instagram Reel" "videographer" Lagos',
  ],
  // Set 4: Broader net
  [
    '"video production" "needed" Lagos Nigeria',
    '"videography services" Lagos',
    '"filmmaker needed" Lagos Nigeria',
    '"camera operator" "needed" Lagos',
    '"video editor" "needed" Lagos Nigeria',
  ],
];

const dayOfYear = Math.floor(
  (Date.now() - new Date(new Date().getFullYear(), 0, 0)) / 86400000
);

async function braveSearch(query, count = 10) {
  const url = `https://api.search.brave.com/res/v1/web/search?q=${encodeURIComponent(query)}&count=${count}&freshness=pm`;
  const r = await fetch(url, {
    headers: {
      Accept: "application/json",
      "X-Subscription-Token": BRAVE_KEY,
    },
  });
  if (!r.ok) {
    console.error(`  Brave API error ${r.status}`);
    return [];
  }
  const d = await r.json();
  return d.web && d.web.results ? d.web.results : [];
}

async function scrapeBrave() {
  if (!BRAVE_KEY) {
    console.log("  Skipping Brave (no API key)\n");
    return [];
  }

  const todaySet = BRAVE_QUERY_SETS[dayOfYear % BRAVE_QUERY_SETS.length];
  const alwaysRun = [
    '"videographer needed" Lagos 2025 OR 2026',
    '"need videographer" Nigeria "budget" OR "ASAP" OR "urgent"',
  ];
  const queries = [...todaySet, ...alwaysRun];

  console.log(`  Running ${queries.length} queries (set ${dayOfYear % BRAVE_QUERY_SETS.length})`);
  const leads = [];

  for (const query of queries) {
    process.stdout.write(`  ${query.slice(0, 55)}... `);
    const results = await braveSearch(query);
    let count = 0;

    for (const r of results) {
      if (!r.title || !r.url) continue;
      try {
        const hostname = new URL(r.url).hostname.replace(/^www\./, "");
        if (SKIP_DOMAINS.has(hostname)) continue;
      } catch { continue; }

      const text = `${r.title} ${r.description || ""}`;
      if (!/videograph|video\s*produc|filmmaker|camera\s*operator|video\s*editor/i.test(text)) continue;

      const urgencySignals = isUrgent(text);
      const contacts = extractContacts(text);

      leads.push({
        title: r.title.substring(0, 200),
        url: r.url,
        description: (r.description || "").substring(0, 300).replace(/<[^>]+>/g, ""),
        type: classifyType(text),
        location: extractLocation(text),
        urgent: urgencySignals.length > 0,
        urgency_signals: urgencySignals,
        ...contacts,
        source: "brave",
        source_query: query,
        scraped_at: new Date().toISOString(),
      });
      count++;
    }

    console.log(`${count} leads`);
    await sleep(1200);
  }

  return leads;
}

// ══════════════════════════════════════════════════════════════════════════════
// SOURCE 2: NAIRALAND FORUM
// ══════════════════════════════════════════════════════════════════════════════

const NAIRALAND_SEARCHES = [
  // board=29 is Jobs/Vacancies, board=45 is Art/Graphics/Video
  { q: "videographer+needed", board: 29 },
  { q: "videographer+Lagos", board: 29 },
  { q: "video+production+needed", board: 29 },
  { q: "cameraman+needed", board: 29 },
  { q: "videographer", board: 45 },
  { q: "video+editor+needed", board: 29 },
  { q: "videographer+hire", board: 0 },
  { q: "videographer+wanted+Lagos", board: 0 },
];

async function fetchNairaland(url) {
  const r = await fetch(url, {
    headers: {
      "User-Agent": CHROME_UA,
      Accept: "text/html,application/xhtml+xml",
      "Accept-Language": "en-US,en;q=0.9",
      Referer: "https://www.nairaland.com/",
    },
  });
  if (!r.ok) {
    console.error(`  Nairaland ${r.status} for ${url}`);
    return null;
  }
  return await r.text();
}

function parseNairalandSearch(html, query) {
  const leads = [];
  if (!html) return leads;

  // Match topic links: /DIGITS/slug pattern
  // Nairaland search results have: <td class="bold l pu"> with topic links
  // and <td class="l w pd"> with content snippets

  // Extract all topic blocks using regex (Nairaland is table-based HTML)
  // Each result: header td.bold.l.pu → content td.l.w.pd
  const headerRe = /<td\s+class="bold l pu"[^>]*>([\s\S]*?)<\/td>/gi;
  const contentRe = /<td\s+class="l w pd"[^>]*>([\s\S]*?)<\/td>/gi;

  const headers = [];
  const contents = [];
  let m;

  while ((m = headerRe.exec(html)) !== null) headers.push(m[1]);
  while ((m = contentRe.exec(html)) !== null) contents.push(m[1]);

  for (let i = 0; i < headers.length; i++) {
    const hdr = headers[i];
    const content = contents[i] || "";

    // Extract topic link: <a href="/DIGITS/slug">Title</a>
    const linkMatch = hdr.match(/<a\s+href="(\/\d+\/[^"]+)"[^>]*>([^<]+)<\/a>/);
    if (!linkMatch) continue;

    const topicPath = linkMatch[1];
    const title = stripTags(linkMatch[2]);
    const url = `https://www.nairaland.com${topicPath.split("#")[0]}`;

    // Extract author
    const authorMatch = hdr.match(/<a\s+class="user"[^>]*>([^<]+)<\/a>/);
    const author = authorMatch ? authorMatch[1] : "";

    // Extract section
    const sectionMatch = hdr.match(/<a\s+href="\/([a-z-]+)">([^<]+)<\/a>/);
    const section = sectionMatch ? sectionMatch[2] : "";

    // Extract date
    const dateMatch = hdr.match(/(\d+:\d+[ap]m\s+On\s+\w+\s+\d+)/);
    const postDate = dateMatch ? dateMatch[1] : "";

    // Content snippet
    const snippet = stripTags(content).substring(0, 400);

    const text = `${title} ${snippet}`;
    if (!/videograph|video\s*produc|filmmaker|camera|video\s*editor/i.test(text)) continue;

    const urgencySignals = isUrgent(text);
    const contacts = extractContacts(text);

    leads.push({
      title: title.substring(0, 200),
      url,
      description: snippet.substring(0, 300),
      type: classifyType(text),
      location: extractLocation(text),
      urgent: urgencySignals.length > 0,
      urgency_signals: urgencySignals,
      ...contacts,
      source: "nairaland",
      source_query: `nairaland:${query}`,
      nairaland_section: section,
      nairaland_author: author,
      nairaland_date: postDate,
      scraped_at: new Date().toISOString(),
    });
  }

  return leads;
}

async function scrapeNairaland() {
  const leads = [];

  for (const { q, board } of NAIRALAND_SEARCHES) {
    // URL pattern: /search/{query}/{board}/{topicsonly}/{imagesonly}/{page}
    const url = `https://www.nairaland.com/search/${q}/${board}/1/0/0`;
    process.stdout.write(`  ${q} (board=${board})... `);

    const html = await fetchNairaland(url);
    if (html) {
      const found = parseNairalandSearch(html, q);
      leads.push(...found);
      console.log(`${found.length} leads`);
    } else {
      console.log("failed");
    }

    await sleep(3000); // Respectful delay for Nairaland
  }

  // Also scrape page 2 of the most productive searches
  for (const { q, board } of NAIRALAND_SEARCHES.slice(0, 3)) {
    const url = `https://www.nairaland.com/search/${q}/${board}/1/0/1`;
    process.stdout.write(`  ${q} page 2... `);

    const html = await fetchNairaland(url);
    if (html) {
      const found = parseNairalandSearch(html, q);
      leads.push(...found);
      console.log(`${found.length} leads`);
    } else {
      console.log("failed");
    }

    await sleep(3000);
  }

  return leads;
}

// ══════════════════════════════════════════════════════════════════════════════
// SOURCE 3: MYJOBMAG (Server-rendered job board)
// ══════════════════════════════════════════════════════════════════════════════

const JOBMAG_SEARCHES = [
  "videographer",
  "video+editor",
  "video+production",
  "cinematographer",
  "cameraman",
  "content+creator+video",
];

async function fetchMyJobMag(url) {
  const r = await fetch(url, {
    headers: {
      "User-Agent": CHROME_UA,
      Accept: "text/html,application/xhtml+xml",
      "Accept-Language": "en-US,en;q=0.9",
    },
  });
  if (!r.ok) {
    console.error(`  MyJobMag ${r.status}`);
    return null;
  }
  return await r.text();
}

function parseMyJobMag(html, query) {
  const leads = [];
  if (!html) return leads;

  // MyJobMag: job listings in <li> with <a href="/job/slug-id">
  // Pattern: <a href="/job/...">Job Title at Company</a>
  const jobLinkRe = /<a\s+href="(\/job\/[^"]+)"[^>]*>([\s\S]*?)<\/a>/gi;
  const seen = new Set();
  let m;

  while ((m = jobLinkRe.exec(html)) !== null) {
    const jobPath = m[1];
    const linkText = stripTags(m[2]);

    if (seen.has(jobPath)) continue;
    seen.add(jobPath);

    // Filter: must be video-related
    if (!/videograph|video|cinema|camera|content\s*creat/i.test(linkText)) continue;

    const url = `https://www.myjobmag.com${jobPath}`;

    // Parse "Job Title at Company" format
    let title = linkText;
    let company = "";
    const atMatch = linkText.match(/^(.+?)\s+at\s+(.+)$/i);
    if (atMatch) {
      title = atMatch[1].trim();
      company = atMatch[2].trim();
    }

    // Extract date from surrounding HTML context
    // Look for date pattern near the link
    const linkPos = html.indexOf(jobPath);
    const context = html.substring(Math.max(0, linkPos - 200), linkPos + 500);
    const dateMatch = context.match(/(\d{1,2}\s+\w+(?:\s+\d{4})?)/);
    const postDate = dateMatch ? dateMatch[1] : "";

    // Get description from <p> near the link
    const descMatch = context.match(/<p[^>]*>([\s\S]*?)<\/p>/);
    const description = descMatch ? stripTags(descMatch[1]).substring(0, 300) : "";

    const text = `${title} ${company} ${description}`;
    const contacts = extractContacts(text);
    const urgencySignals = isUrgent(text);

    leads.push({
      title: `${title}${company ? ` at ${company}` : ""}`.substring(0, 200),
      url,
      description,
      type: classifyType(text),
      location: "Lagos",
      urgent: urgencySignals.length > 0,
      urgency_signals: urgencySignals,
      ...contacts,
      source: "myjobmag",
      source_query: `myjobmag:${query}`,
      company,
      post_date: postDate,
      scraped_at: new Date().toISOString(),
    });
  }

  return leads;
}

async function scrapeMyJobMag() {
  const leads = [];

  for (const q of JOBMAG_SEARCHES) {
    const url = `https://www.myjobmag.com/search/jobs?q=${q}&loc=Lagos`;
    process.stdout.write(`  ${q}... `);

    const html = await fetchMyJobMag(url);
    if (html) {
      const found = parseMyJobMag(html, q);
      leads.push(...found);
      console.log(`${found.length} leads`);
    } else {
      console.log("failed");
    }

    await sleep(2500); // Respectful delay
  }

  // Also check page 2 for the main search
  const p2url = `https://www.myjobmag.com/search/jobs?q=videographer&loc=Lagos&currentpage=2`;
  process.stdout.write("  videographer page 2... ");
  const html2 = await fetchMyJobMag(p2url);
  if (html2) {
    const found = parseMyJobMag(html2, "videographer-p2");
    leads.push(...found);
    console.log(`${found.length} leads`);
  } else {
    console.log("failed");
  }

  return leads;
}

// ══════════════════════════════════════════════════════════════════════════════
// ORCHESTRATION
// ══════════════════════════════════════════════════════════════════════════════

function deduplicateLeads(leads) {
  const seen = new Set();
  return leads.filter((lead) => {
    // Normalize URL for dedup
    const key = lead.url.replace(/[#?].*$/, "").replace(/\/$/, "").toLowerCase();
    if (seen.has(key)) return false;
    seen.add(key);
    return true;
  });
}

function writeOutputs(leads) {
  // JSON
  fs.writeFileSync(OUTPUT_JSON, JSON.stringify(leads, null, 2));
  console.log(`Written: ${OUTPUT_JSON}`);

  // CSV
  const headers = [
    "title", "url", "type", "location", "urgent", "source",
    "phones", "emails", "whatsapp", "company", "description",
    "source_query", "scraped_at",
  ];
  const esc = (v) => {
    const s = String(v || "");
    return s.includes(",") || s.includes('"') || s.includes("\n")
      ? `"${s.replace(/"/g, '""')}"` : s;
  };
  const rows = leads.map((l) =>
    [
      l.title, l.url, l.type, l.location, l.urgent, l.source,
      (l.phones || []).join(";"), (l.emails || []).join(";"), (l.whatsapp || []).join(";"),
      l.company || "", l.description, l.source_query, l.scraped_at,
    ].map(esc).join(",")
  );
  fs.writeFileSync(OUTPUT_CSV, [headers.join(","), ...rows].join("\n") + "\n");
  console.log(`Written: ${OUTPUT_CSV}`);
}

async function main() {
  console.log("Studio10n  -  Videographer Lead Scraper");
  console.log("=====================================");
  console.log(`Sources: ${[RUN_BRAVE && "Brave", RUN_NAIRALAND && "Nairaland", RUN_JOBS && "MyJobMag"].filter(Boolean).join(" + ")}\n`);

  const allLeads = [];

  // Phase 1: Brave Search
  if (RUN_BRAVE) {
    console.log("Phase 1: Brave Search");
    const braveLeads = await scrapeBrave();
    allLeads.push(...braveLeads);
    console.log(`  Total from Brave: ${braveLeads.length}\n`);
  }

  // Phase 2: Nairaland Forum
  if (RUN_NAIRALAND) {
    console.log("Phase 2: Nairaland Forum");
    const nairalandLeads = await scrapeNairaland();
    allLeads.push(...nairalandLeads);
    console.log(`  Total from Nairaland: ${nairalandLeads.length}\n`);
  }

  // Phase 3: MyJobMag
  if (RUN_JOBS) {
    console.log("Phase 3: MyJobMag Job Board");
    const jobLeads = await scrapeMyJobMag();
    allLeads.push(...jobLeads);
    console.log(`  Total from MyJobMag: ${jobLeads.length}\n`);
  }

  // Deduplicate
  const unique = deduplicateLeads(allLeads);

  // Sort: urgent first, then by source, then by type
  unique.sort((a, b) => {
    if (a.urgent !== b.urgent) return b.urgent ? 1 : -1;
    if (a.source !== b.source) return a.source.localeCompare(b.source);
    return a.type.localeCompare(b.type);
  });

  // Stats
  const urgent = unique.filter((l) => l.urgent).length;
  const withContact = unique.filter(
    (l) => (l.phones || []).length || (l.emails || []).length || (l.whatsapp || []).length
  ).length;
  const bySource = {};
  const byType = {};
  for (const l of unique) {
    bySource[l.source] = (bySource[l.source] || 0) + 1;
    byType[l.type] = (byType[l.type] || 0) + 1;
  }

  console.log(`${"=".repeat(50)}`);
  console.log(`Total unique leads: ${unique.length}`);
  console.log(`Urgent: ${urgent}`);
  console.log(`With contact info: ${withContact}`);
  console.log(`\nBy source:`);
  for (const [src, count] of Object.entries(bySource).sort((a, b) => b[1] - a[1])) {
    console.log(`  ${src}: ${count}`);
  }
  console.log(`\nBy type:`);
  for (const [type, count] of Object.entries(byType).sort((a, b) => b[1] - a[1])) {
    console.log(`  ${type}: ${count}`);
  }
  console.log(`${"=".repeat(50)}\n`);

  writeOutputs(unique);
}

main().catch((e) => {
  console.error("Fatal:", e);
  process.exit(1);
});
