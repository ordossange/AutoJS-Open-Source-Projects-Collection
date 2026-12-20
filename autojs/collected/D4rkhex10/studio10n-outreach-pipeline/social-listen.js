#!/usr/bin/env node
/**
 * social-listen.js  -  Social intent listener for Studio10n outreach pipeline
 *
 * Searches social media & the web for people/brands actively asking for:
 *   - Videography / cinematography
 *   - Event photography / coverage
 *   - Corporate video production
 *   - Motion graphics / animation
 *   - Content creation / brand films
 *   - Live streaming
 *
 * Strategy:
 *   1. Exa.ai neural search  -  finds recent social posts with intent signals
 *      (Twitter/X, LinkedIn, Facebook, Instagram, Reddit, Nairaland, etc.)
 *   2. Brave Search API  -  finds forum threads, tweets, IG posts in recency order
 *
 * Output: social-leads.csv (appended each run, no duplicates by URL)
 *
 * Usage:
 *   node social-listen.js             -- full run
 *   node social-listen.js --dry-run   -- print results, no file write
 *   node social-listen.js --quota 15  -- results per query (default 8)
 */

'use strict';

const fs   = require('fs');
const path = require('path');

// ─── Load env ─────────────────────────────────────────────────────────────────
const ENV_PATHS = [
  path.join(__dirname, '.env.local'),
  path.join(__dirname, '.env.local'),
];
for (const envPath of ENV_PATHS) {
  if (!fs.existsSync(envPath)) continue;
  for (const line of fs.readFileSync(envPath, 'utf-8').split('\n')) {
    const idx = line.indexOf('=');
    if (idx < 1) continue;
    const k = line.slice(0, idx).trim();
    const v = line.slice(idx + 1).trim();
    if (k && !process.env[k]) process.env[k] = v;
  }
}

const EXA_KEY   = process.env.EXA_API_KEY;
const BRAVE_KEY = process.env.BRAVE_SEARCH_API_KEY || process.env.BRAVE_API_KEY;

if (!EXA_KEY && !BRAVE_KEY) {
  console.error('ERROR: Set EXA_API_KEY and/or BRAVE_API_KEY in .env.local');
  process.exit(1);
}

const LEADS_CSV = path.join(__dirname, 'social-leads.csv');
const SENT_LOG  = path.join(__dirname, 'sent-log.csv');
const DRY_RUN   = process.argv.includes('--dry-run');
const QUOTA_ARG = process.argv.indexOf('--quota');
const PER_QUERY = QUOTA_ARG > -1 ? parseInt(process.argv[QUOTA_ARG + 1]) || 8 : 8;

// ─── Intent queries  -  Exa.ai neural search ────────────────────────────────────
// These target social posts & web pages where someone is asking for video/media
const EXA_QUERIES = [
  // Active requests on social
  { q: 'looking for videographer Lagos Nigeria video production',         intent: 'Videographer' },
  { q: 'need event photographer Lagos Nigeria recommend',                 intent: 'Event Photo' },
  { q: 'cinematographer needed Lagos Nigeria shoot',                      intent: 'Cinematographer' },
  { q: 'corporate video production company Lagos Nigeria looking',        intent: 'Corporate Video' },
  { q: 'motion graphics designer animator needed Nigeria',                intent: 'Motion Graphics' },
  { q: 'brand film content creator Lagos hire',                           intent: 'Brand Film' },
  { q: 'live streaming service Nigeria Lagos event broadcast',            intent: 'Live Stream' },
  { q: 'product photography videography Lagos brand shoot',               intent: 'Product Video' },
  { q: 'music video director Lagos Nigeria hire',                         intent: 'Music Video' },
  { q: 'wedding videographer cinematographer Lagos Nigeria',              intent: 'Wedding' },
  { q: 'social media video content creator Lagos hire Nigeria',           intent: 'Social Content' },
  { q: 'documentary filmmaker Lagos Nigeria project',                     intent: 'Documentary' },
  { q: 'event coverage Lagos conference summit video crew',               intent: 'Event Coverage' },
  { q: '2D 3D animation studio Lagos Nigeria project',                    intent: 'Animation' },
  { q: 'YouTube video production Lagos brand channel Nigeria',            intent: 'YouTube Content' },
  { q: 'startup pitch video production Lagos Nigeria investor',           intent: 'Pitch Video' },
  { q: 'real estate property tour videographer Lagos',                    intent: 'Real Estate Video' },
  { q: 'TVC television commercial production Lagos Nigeria brand',        intent: 'TVC' },
];

// ─── Brave Search queries  -  social + job boards + general web ─────────────────
const BRAVE_QUERIES = [
  // Twitter/X intent signals
  'site:twitter.com "videographer Lagos" OR "video production Lagos" 2025 OR 2026',
  'site:twitter.com "looking for" "video" Lagos Nigeria',
  'site:twitter.com "need a videographer" Nigeria',
  'site:twitter.com "cinematographer" Lagos Nigeria recommend 2025 2026',
  'site:twitter.com "content creator" Lagos hire needed',
  'site:twitter.com "photographer needed" Lagos Nigeria',

  // LinkedIn posts
  'site:linkedin.com "video production" Lagos Nigeria "looking for" OR "hiring"',
  'site:linkedin.com "motion graphics" Nigeria "need" OR "hire" 2025 2026',
  'site:linkedin.com "brand video" Lagos "anyone recommend"',
  'site:linkedin.com "videographer" Lagos Nigeria hiring',

  // Job boards
  'site:upwork.com "videographer" Lagos Nigeria',
  'site:upwork.com "video production" Nigeria',
  'site:upwork.com "video editor" Nigeria Lagos',
  'site:fiverr.com "videographer" Lagos Nigeria',
  'site:peopleperhour.com "video production" Nigeria',
  'site:jobberman.com "video production" OR "videographer"',
  'site:jobberman.com "content creator" OR "cinematographer"',
  'site:myjobmag.com "videographer" OR "video editor" OR "video production"',
  'site:indeed.com "videographer" Lagos Nigeria',

  // Forums & community
  'site:nairaland.com videographer Lagos recommend hire 2025 2026',
  'site:nairaland.com "video production" Lagos "looking for"',
  'site:facebook.com "videographer needed" Lagos Nigeria',
  'site:facebook.com/groups "video production" Lagos Nigeria',
  '"looking for a videographer" Lagos Nigeria site:facebook.com OR site:twitter.com OR site:instagram.com',

  // General web intent
  '"videographer needed" Lagos Nigeria 2025 2026',
  '"looking for video production" Lagos Nigeria 2025 2026',
  '"animation company" Lagos Nigeria recommend hire',
  '"event videographer" Lagos Nigeria needed 2025 2026',
  '"production company" Lagos Nigeria "looking for" OR "needed" OR "hiring" 2026',
  '"photographer needed" Lagos Nigeria event corporate 2025 2026',
];

// ─── Social platform + news site domains that are relevant as SOURCE ──────────
const SOCIAL_INCLUDE = [
  'twitter.com', 'x.com', 'linkedin.com', 'facebook.com', 'instagram.com',
  'nairaland.com', 'reddit.com', 'threads.net',
];

// Exclude irrelevant domains (job boards are now INCLUDED as lead sources)
const EXCLUDE_DOMAINS = [
  'youtube.com', 'tripadvisor.com', 'booking.com', 'hotels.com',
  'google.com', 'wikipedia.org', 'glassdoor.com',
];

// ─── Helpers ──────────────────────────────────────────────────────────────────
function extractDomain(url) {
  try { return new URL(url).hostname.replace(/^www\./, ''); }
  catch { return ''; }
}

function escCsv(v) {
  const s = String(v == null ? '' : v).replace(/\r?\n/g, ' ');
  return s.includes(',') || s.includes('"') ? `"${s.replace(/"/g, '""')}"` : s;
}

function sleep(ms) { return new Promise(r => setTimeout(r, ms)); }

function detectPlatform(url) {
  if (!url) return 'web';
  if (/twitter\.com|x\.com/.test(url))    return 'twitter';
  if (/linkedin\.com/.test(url))          return 'linkedin';
  if (/facebook\.com/.test(url))          return 'facebook';
  if (/instagram\.com/.test(url))         return 'instagram';
  if (/nairaland\.com/.test(url))         return 'nairaland';
  if (/reddit\.com/.test(url))            return 'reddit';
  if (/threads\.net/.test(url))           return 'threads';
  if (/upwork\.com/.test(url))            return 'upwork';
  if (/fiverr\.com/.test(url))            return 'fiverr';
  if (/jobberman\.com/.test(url))         return 'jobberman';
  if (/myjobmag\.com/.test(url))          return 'myjobmag';
  if (/indeed\.com/.test(url))            return 'indeed';
  if (/peopleperhour\.com/.test(url))     return 'peopleperhour';
  return 'web';
}

// Try to extract email addresses from text snippets
function extractEmail(text) {
  if (!text) return '';
  const match = text.match(/[a-zA-Z0-9._%+\-]+@[a-zA-Z0-9.\-]+\.[a-zA-Z]{2,}/);
  return match ? match[0].toLowerCase() : '';
}

function isExcluded(url) {
  return EXCLUDE_DOMAINS.some(d => url.includes(d));
}

// Load already-seen URLs from existing social-leads.csv
function loadSeenUrls() {
  if (!fs.existsSync(LEADS_CSV)) return new Set();
  const lines = fs.readFileSync(LEADS_CSV, 'utf-8').trim().split('\n').slice(1);
  return new Set(lines.map(l => {
    // URL is column 2 (0-indexed)
    const parts = l.split(',');
    return parts[1]?.replace(/^"|"$/g, '').trim() || '';
  }).filter(Boolean));
}

// Load sent domains to skip contacts we've already emailed
function loadSentDomains() {
  if (!fs.existsSync(SENT_LOG)) return new Set();
  return new Set(
    fs.readFileSync(SENT_LOG, 'utf-8').trim().split('\n').slice(1)
      .map(l => { const e = l.split(',')[1]?.trim(); return e?.includes('@') ? e.split('@')[1].toLowerCase() : null; })
      .filter(Boolean)
  );
}

// Extract a short snippet  -  first 200 chars of relevant text
function snippet(text, maxLen = 200) {
  if (!text) return '';
  return text.replace(/\s+/g, ' ').trim().slice(0, maxLen);
}

// Try to extract a name/handle from a social post URL or title
function extractHandle(url, title) {
  // Twitter: twitter.com/handle/status/...
  const twitterMatch = url.match(/(?:twitter|x)\.com\/([^/]+)\/status/);
  if (twitterMatch) return '@' + twitterMatch[1];

  // LinkedIn: linkedin.com/in/name or linkedin.com/company/name
  const liMatch = url.match(/linkedin\.com\/(?:in|company)\/([^/?]+)/);
  if (liMatch) return liMatch[1].replace(/-/g, ' ');

  // Nairaland: username from post
  const nlMatch = url.match(/nairaland\.com\/([^/]+)\/[^/]+\//);
  if (nlMatch) return nlMatch[1];

  // Fallback: first word(s) from title
  if (title) return title.slice(0, 40).replace(/['"""]/g, '').trim();
  return '';
}

// ─── Exa.ai search ────────────────────────────────────────────────────────────
async function searchExa(exa, query, intent) {
  const results = [];
  try {
    const res = await exa.searchAndContents(query, {
      numResults: PER_QUERY,
      type: 'neural',
      useAutoprompt: true,
      startPublishedDate: new Date(Date.now() - 365 * 24 * 60 * 60 * 1000).toISOString(), // last 12 months
      contents: {
        text: { maxCharacters: 300 },
        highlights: { numSentences: 2, highlightsPerUrl: 1 },
      },
    });

    for (const r of (res.results || [])) {
      if (!r.url || isExcluded(r.url)) continue;
      const text = r.text || (r.highlights || []).join(' ') || '';
      results.push({
        handle:       extractHandle(r.url, r.title),
        url:          r.url,
        platform:     detectPlatform(r.url),
        intent,
        snippet:      snippet(text),
        contactEmail: extractEmail(text),
        source:       'exa',
        foundAt:      new Date().toISOString().slice(0, 10),
      });
    }
  } catch (e) {
    console.warn(`  [exa] ${e.message}`);
  }
  return results;
}

// ─── Brave Search ─────────────────────────────────────────────────────────────
async function searchBrave(query) {
  if (!BRAVE_KEY) return [];
  const url = `https://api.search.brave.com/res/v1/web/search?q=${encodeURIComponent(query)}&count=10&freshness=py`;
  try {
    const r = await fetch(url, {
      headers: {
        'Accept':               'application/json',
        'X-Subscription-Token': BRAVE_KEY,
      },
    });
    if (!r.ok) {
      console.warn(`  [brave] HTTP ${r.status}`);
      return [];
    }
    const d = await r.json();
    return (d.web && d.web.results) ? d.web.results : [];
  } catch (e) {
    console.warn(`  [brave] ${e.message}`);
    return [];
  }
}

// ─── Main ─────────────────────────────────────────────────────────────────────
async function main() {
  console.log('=== Studio10n Social Intent Listener ===\n');

  const seenUrls    = loadSeenUrls();
  const sentDomains = loadSentDomains();
  console.log(`Already tracked: ${seenUrls.size} URLs | Sent domains skip: ${sentDomains.size}\n`);

  const leads = [];
  const seen  = new Set(seenUrls); // don't duplicate within this run either

  // ── Phase 1: Exa.ai neural search ──────────────────────────────────────────
  if (EXA_KEY) {
    const ExaMod   = require('exa-js');
    const ExaClass = ExaMod.default || ExaMod;
    const exa      = new ExaClass(EXA_KEY);

    console.log(`Phase 1: Exa.ai (${EXA_QUERIES.length} intent queries)\n`);

    for (let i = 0; i < EXA_QUERIES.length; i++) {
      const { q, intent } = EXA_QUERIES[i];
      process.stdout.write(`  [${i + 1}/${EXA_QUERIES.length}] ${intent}  -  ${q.slice(0, 55)}... `);

      const results = await searchExa(exa, q, intent);
      let added = 0;

      for (const lead of results) {
        if (seen.has(lead.url)) continue;
        seen.add(lead.url);
        leads.push(lead);
        added++;
      }

      console.log(`${added} new`);
      await sleep(1200);
    }
  } else {
    console.log('Phase 1: Skipped (no EXA_API_KEY)\n');
  }

  // ── Phase 2: Brave Search social queries ───────────────────────────────────
  if (BRAVE_KEY) {
    console.log(`\nPhase 2: Brave Search (${BRAVE_QUERIES.length} queries)\n`);

    for (let i = 0; i < BRAVE_QUERIES.length; i++) {
      const query = BRAVE_QUERIES[i];
      process.stdout.write(`  [${i + 1}/${BRAVE_QUERIES.length}] ${query.slice(0, 60)}... `);

      const results = await searchBrave(query);
      let added = 0;

      for (const r of results) {
        if (!r.url || isExcluded(r.url) || seen.has(r.url)) continue;
        seen.add(r.url);

        // Infer intent from the query
        let intent = 'Video Production';
        if (/motion.graphic|animation/i.test(query)) intent = 'Motion Graphics';
        else if (/event/i.test(query))               intent = 'Event Coverage';
        else if (/cinemat/i.test(query))             intent = 'Cinematographer';
        else if (/music.video/i.test(query))         intent = 'Music Video';
        else if (/content.creator/i.test(query))     intent = 'Social Content';
        else if (/brand/i.test(query))               intent = 'Brand Film';
        else if (/photographer/i.test(query))        intent = 'Photography';
        else if (/video.editor/i.test(query))        intent = 'Video Editing';

        const rawText = (r.description || r.title || '').replace(/<[^>]+>/g, ' ');
        leads.push({
          handle:       extractHandle(r.url, r.title),
          url:          r.url,
          platform:     detectPlatform(r.url),
          intent,
          snippet:      snippet(rawText),
          contactEmail: extractEmail(rawText),
          source:       'brave',
          foundAt:      new Date().toISOString().slice(0, 10),
        });
        added++;
      }

      console.log(`${added} new`);
      await sleep(500);
    }
  } else {
    console.log('\nPhase 2: Skipped (no BRAVE_API_KEY)\n');
  }

  // ── Summary ────────────────────────────────────────────────────────────────
  console.log(`\n────────────────────────────────────────`);
  console.log(`Total new intent signals: ${leads.length}`);

  // Group by intent for a quick overview
  const byIntent = {};
  for (const l of leads) {
    byIntent[l.intent] = (byIntent[l.intent] || 0) + 1;
  }
  for (const [intent, count] of Object.entries(byIntent).sort((a, b) => b[1] - a[1])) {
    console.log(`  ${intent}: ${count}`);
  }

  const withEmail = leads.filter(l => l.contactEmail).length;
  console.log(`\nLeads with contact email: ${withEmail}/${leads.length}`);

  if (DRY_RUN) {
    console.log('\n[DRY RUN] Sample leads:');
    leads.slice(0, 15).forEach(l => {
      const email = l.contactEmail ? ` <${l.contactEmail}>` : '';
      console.log(`  [${l.platform}] ${l.intent} | ${l.handle}${email} | ${l.url.slice(0, 60)}`);
    });
    return;
  }

  if (leads.length === 0) {
    console.log('No new signals found. Try again later or expand queries.');
    return;
  }

  // ── Write to social-leads.csv ───────────────────────────────────────────────
  const HEADER = 'handle,url,platform,intent,snippet,contactEmail,source,foundAt';
  const needsHeader = !fs.existsSync(LEADS_CSV);

  const rows = leads.map(l =>
    [l.handle, l.url, l.platform, l.intent, l.snippet, l.contactEmail, l.source, l.foundAt]
      .map(escCsv).join(',')
  );

  if (needsHeader) {
    fs.writeFileSync(LEADS_CSV, HEADER + '\n' + rows.join('\n') + '\n');
  } else {
    fs.appendFileSync(LEADS_CSV, rows.join('\n') + '\n');
  }

  console.log(`\nWritten → ${LEADS_CSV}`);
  console.log('\nNext step: Review social-leads.csv and follow up with promising leads.');
}

main().catch(err => {
  console.error('Fatal:', err.message);
  process.exit(1);
});
