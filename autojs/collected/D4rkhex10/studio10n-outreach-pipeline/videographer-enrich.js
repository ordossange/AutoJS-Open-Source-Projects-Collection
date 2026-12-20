#!/usr/bin/env node
/**
 * Videographer Lead Enrichment
 * ============================
 * Scrapes job detail pages from videographer-leads.json to extract:
 * - Application emails from "Method of Application" sections
 * - Company names, job descriptions, salary info
 * - JSON-LD structured data when available
 *
 * Output: videographer-leads-enriched.json
 *
 * Usage: node outreach/videographer-enrich.js
 */

const fs = require("fs");
const path = require("path");

const INPUT = path.join(__dirname, "videographer-leads.json");
const OUTPUT = path.join(__dirname, "videographer-leads-enriched.json");
const OUTPUT_CSV = path.join(__dirname, "videographer-leads-enriched.csv");

const CHROME_UA = "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36";

const EMAIL_RE = /[\w._%+-]+@[\w.-]+\.[a-zA-Z]{2,}/g;
const PHONE_RE = /(?:\+?234|0)[789]\d{9}/g;

// Domains to ignore when extracting emails
const SKIP_EMAIL_DOMAINS = new Set([
  "myjobmag.com", "example.com", "gmail.com", "yahoo.com",
  "sentry.io", "wixpress.com",
]);

function stripTags(html) {
  return (html || "").replace(/<[^>]+>/g, " ").replace(/&amp;/g, "&")
    .replace(/&lt;/g, "<").replace(/&gt;/g, ">")
    .replace(/&nbsp;/g, " ").replace(/&#\d+;/g, "")
    .replace(/\s+/g, " ").trim();
}

async function fetchPage(url) {
  try {
    const r = await fetch(url, {
      headers: {
        "User-Agent": CHROME_UA,
        Accept: "text/html,application/xhtml+xml",
        "Accept-Language": "en-US,en;q=0.9",
      },
      signal: AbortSignal.timeout(15000),
    });
    if (!r.ok) return null;
    return await r.text();
  } catch {
    return null;
  }
}

function extractJsonLd(html) {
  const match = html.match(/<script[^>]+type="application\/ld\+json"[^>]*>([\s\S]*?)<\/script>/i);
  if (!match) return null;
  try {
    const data = JSON.parse(match[1]);
    // Could be array or single object
    const job = Array.isArray(data) ? data.find(d => d["@type"] === "JobPosting") : data;
    if (!job || job["@type"] !== "JobPosting") return null;
    return {
      jobTitle: job.title || "",
      company: job.hiringOrganization?.name || "",
      location: job.jobLocation?.addressLocality || "",
      datePosted: job.datePosted || "",
      deadline: job.validThrough || "",
      description: stripTags(job.description || ""),
      salary: job.baseSalary?.value?.value || "",
      employmentType: job.employmentType || "",
    };
  } catch {
    return null;
  }
}

function extractEmails(html, text) {
  const allEmails = new Set();

  // Extract from "Method of Application" section first (highest quality)
  const methodMatch = text.match(
    /Method of Application[\s\S]{0,500}?(?=Send your application|Jobs You Might|Related Jobs|$)/i
  );
  if (methodMatch) {
    const methodEmails = methodMatch[0].match(EMAIL_RE) || [];
    for (const e of methodEmails) {
      const domain = e.split("@")[1].toLowerCase();
      if (!SKIP_EMAIL_DOMAINS.has(domain)) allEmails.add(e.toLowerCase());
    }
  }

  // If no email from method section, scan broader page
  if (allEmails.size === 0) {
    const pageEmails = text.match(EMAIL_RE) || [];
    for (const e of pageEmails) {
      const domain = e.split("@")[1].toLowerCase();
      if (!SKIP_EMAIL_DOMAINS.has(domain)) allEmails.add(e.toLowerCase());
    }
  }

  return [...allEmails];
}

function extractPhones(text) {
  return [...new Set(text.match(PHONE_RE) || [])];
}

function extractCompanyFromTitle(html) {
  // <h1>Job Title at Company Name</h1> or similar
  const h1Match = html.match(/<h1[^>]*>([\s\S]*?)<\/h1>/i);
  if (!h1Match) return "";
  const h1 = stripTags(h1Match[1]);
  const atMatch = h1.match(/^(.+?)\s+at\s+(.+)$/i);
  return atMatch ? atMatch[2].trim() : "";
}

function extractHowToApply(text) {
  const match = text.match(
    /Method of Application([\s\S]{0,500}?)(?=Send your application|Jobs You Might|Related Jobs|$)/i
  );
  return match ? match[1].trim().substring(0, 300) : "";
}

function extractSalary(text) {
  const match = text.match(/Salary\s*(?:Range)?:?\s*([\u20A6N][\d,.\s-]+(?:\/\w+)?)/i);
  return match ? match[1].trim() : "";
}

async function enrichLead(lead) {
  const html = await fetchPage(lead.url);
  if (!html) return { ...lead, enriched: false, enrichError: "fetch_failed" };

  const text = stripTags(html);

  // JSON-LD structured data
  const jsonLd = extractJsonLd(html);

  // Emails
  const emails = extractEmails(html, text);

  // Phones from page
  const phones = extractPhones(text);

  // Company name
  const company = (jsonLd && jsonLd.company) || extractCompanyFromTitle(html) || lead.company || "";

  // How to apply
  const howToApply = extractHowToApply(text);
  const isPlatformOnly = /apply using the apply now button/i.test(howToApply) ||
                         /apply now button below/i.test(howToApply);

  // Description
  const description = (jsonLd && jsonLd.description)
    ? jsonLd.description.substring(0, 500)
    : text.substring(0, 500);

  // Salary
  const salary = (jsonLd && jsonLd.salary) || extractSalary(text) || "";

  return {
    ...lead,
    company,
    emails: emails.length ? emails : lead.emails || [],
    phones: phones.length ? phones : lead.phones || [],
    howToApply: howToApply.substring(0, 200),
    isPlatformOnly,
    salary,
    jobTitle: (jsonLd && jsonLd.jobTitle) || lead.title,
    datePosted: (jsonLd && jsonLd.datePosted) || "",
    deadline: (jsonLd && jsonLd.deadline) || "",
    employmentType: (jsonLd && jsonLd.employmentType) || "",
    description: description.substring(0, 400),
    enriched: true,
  };
}

async function main() {
  if (!fs.existsSync(INPUT)) {
    console.error(`No input file: ${INPUT}\nRun find-videographer-leads.js first.`);
    process.exit(1);
  }

  const leads = JSON.parse(fs.readFileSync(INPUT, "utf-8"));
  console.log(`Videographer Lead Enrichment`);
  console.log(`============================`);
  console.log(`Input: ${leads.length} leads\n`);

  // Only enrich myjobmag and brave leads that have real URLs
  const toEnrich = leads.filter(
    (l) => l.source === "myjobmag" || (l.url && !l.url.includes("google.com"))
  );
  const skipped = leads.filter((l) => !toEnrich.includes(l));

  console.log(`Enriching ${toEnrich.length} leads (skipping ${skipped.length})\n`);

  const enriched = [];
  let withEmail = 0;
  let withPhone = 0;
  let failed = 0;

  for (let i = 0; i < toEnrich.length; i++) {
    const lead = toEnrich[i];
    const label = (lead.title || lead.url).substring(0, 50);
    process.stdout.write(`  [${i + 1}/${toEnrich.length}] ${label}... `);

    const result = await enrichLead(lead);
    enriched.push(result);

    if (result.emails && result.emails.length) {
      withEmail++;
      console.log(`${result.emails[0]}`);
    } else if (!result.enriched) {
      failed++;
      console.log("FAILED");
    } else if (result.isPlatformOnly) {
      console.log("platform-only");
    } else {
      console.log("no email");
    }

    // Rate limit
    await new Promise((r) => setTimeout(r, 2000));
  }

  // Add skipped leads back (unenriched)
  const all = [...enriched, ...skipped.map((l) => ({ ...l, enriched: false }))];

  // Sort: leads with emails first
  all.sort((a, b) => {
    const aHas = (a.emails || []).length > 0 ? 0 : 1;
    const bHas = (b.emails || []).length > 0 ? 0 : 1;
    return aHas - bHas;
  });

  // Stats
  console.log(`\n${"=".repeat(50)}`);
  console.log(`Total enriched: ${enriched.length}`);
  console.log(`With email: ${withEmail}`);
  console.log(`With phone: ${withPhone}`);
  console.log(`Platform-only (no email): ${enriched.filter((l) => l.isPlatformOnly).length}`);
  console.log(`Failed to fetch: ${failed}`);
  console.log(`${"=".repeat(50)}\n`);

  // Write JSON
  fs.writeFileSync(OUTPUT, JSON.stringify(all, null, 2));
  console.log(`Written: ${OUTPUT}`);

  // Write CSV
  const headers = [
    "company", "jobTitle", "emails", "phones", "salary", "location",
    "howToApply", "isPlatformOnly", "url", "source", "deadline", "scraped_at",
  ];
  const esc = (v) => {
    const s = String(v || "");
    return s.includes(",") || s.includes('"') || s.includes("\n")
      ? `"${s.replace(/"/g, '""')}"` : s;
  };
  const rows = all.filter((l) => l.enriched).map((l) =>
    [
      l.company, l.jobTitle, (l.emails || []).join(";"), (l.phones || []).join(";"),
      l.salary, l.location, l.howToApply, l.isPlatformOnly,
      l.url, l.source, l.deadline, l.scraped_at,
    ].map(esc).join(",")
  );
  fs.writeFileSync(OUTPUT_CSV, [headers.join(","), ...rows].join("\n") + "\n");
  console.log(`Written: ${OUTPUT_CSV}`);
}

main().catch((e) => {
  console.error("Fatal:", e);
  process.exit(1);
});
