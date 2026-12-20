#!/usr/bin/env node
/**
 * Videographer Freelance Outreach
 * ================================
 * Sends personalized emails to companies hiring videographers,
 * offering Oluwafemi's freelance services.
 *
 * Reads: videographer-leads-enriched.json
 * Logs:  videographer-sent-log.csv
 *
 * Usage:
 *   node outreach/videographer-outreach.js                -- send all unsent
 *   node outreach/videographer-outreach.js --dry-run      -- preview without sending
 *   node outreach/videographer-outreach.js --limit 5      -- send max 5
 *   node outreach/videographer-outreach.js --template portfolio -- use specific template
 */

const fs = require("fs");
const path = require("path");
const nodemailer = require("nodemailer");

// ── Load .env.local ──────────────────────────────────────────────────────────
const envPath = path.join(__dirname, ".env.local");
if (fs.existsSync(envPath)) {
  for (const line of fs.readFileSync(envPath, "utf-8").split("\n")) {
    const match = line.match(/^([^#=]+)=(.*)$/);
    if (match) process.env[match[1].trim()] = match[2].trim();
  }
}

const SMTP_HOST = process.env.SMTP_HOST || "mail.privateemail.com";
const SMTP_PORT = parseInt(process.env.SMTP_PORT || "465");
const SMTP_SECURE = process.env.SMTP_SECURE === "true";
const SMTP_USER = process.env.SMTP_USER;
const SMTP_PASS = process.env.SMTP_PASS;
const FROM_NAME = "Oluwafemi Akinyele";
const FROM_EMAIL = process.env.SMTP_FROM || "hello@studio10n.com";

const INPUT = path.join(__dirname, "videographer-leads-enriched.json");
const SENT_LOG = path.join(__dirname, "videographer-sent-log.csv");

const args = process.argv.slice(2);
const DRY_RUN = args.includes("--dry-run");
const LIMIT_IDX = args.indexOf("--limit");
const SEND_LIMIT = LIMIT_IDX > -1 ? parseInt(args[LIMIT_IDX + 1]) || 999 : 999;
const TPL_IDX = args.indexOf("--template");
const TPL_OVERRIDE = TPL_IDX > -1 ? args[TPL_IDX + 1] : null;
const SEND_DELAY = parseInt(process.env.SEND_DELAY_MS || "8000");

// ── Templates ────────────────────────────────────────────────────────────────
// All plain text. Personal freelance tone, not agency pitch.

const templates = {

  // Default: portfolio pitch  -  shows range, keeps it short
  portfolio: {
    subject: "Re: {{jobTitle}}  -  available and based in Lagos",
    body: `Hi,

I saw your listing for a {{jobTitle}} and wanted to reach out directly.

I'm Oluwafemi, a Lagos-based videographer and editor with experience across corporate, events, and social content. Recent work includes brand films for Providus Bank, event coverage for Lagos Food Fest, and social-first content for several Lagos brands.

What I bring:
- Full production capability (own gear, lighting, audio)
- Fast turnaround (1-2 week delivery for most projects)
- Experience with drone, gimbal, and multi-cam setups
- Editing and color grading included

Happy to send my reel or jump on a quick call to discuss {{company}}'s needs.

Best,
Oluwafemi Akinyele
Videographer & Creative Director
studio10n.com | wa.me/234XXXXXXXXXX
`,
  },

  // For corporate/brand roles  -  emphasize professionalism
  corporate: {
    subject: "{{jobTitle}}  -  experienced Lagos videographer available",
    body: `Hi,

I noticed {{company}} is looking for a {{jobTitle}}. I'd like to put my name forward.

I've spent the past few years producing corporate video content across Lagos  -  brand films, internal comms, event documentation, and social campaigns. Clients include Providus Bank, where I produced their end-of-year celebration film, and several other corporate brands.

I'm comfortable working independently or alongside your team, and I can handle the full pipeline from shooting through to final edit and delivery.

If it's easier, here's my WhatsApp: wa.me/234XXXXXXXXXX. Happy to share my portfolio and rates.

Oluwafemi Akinyele
studio10n.com
`,
  },

  // For event/wedding roles  -  emphasize style and reliability
  event: {
    subject: "Re: {{jobTitle}}  -  Lagos videographer with event experience",
    body: `Hi,

Saw your listing for a {{jobTitle}} and I think I'd be a great fit.

I've covered corporate events, brand launches, and social gatherings across Lagos. My approach is cinematic but efficient  -  I deliver highlight reels and full edits that clients actually use for marketing, not just internal archives.

I own professional gear (Sony FX series, gimbal, drone, audio kit) and can work solo or with a crew depending on the scale.

Would love to chat about what you need. Available on WhatsApp: wa.me/234XXXXXXXXXX

Oluwafemi Akinyele
Videographer | studio10n.com
`,
  },

  // For content creator roles  -  emphasize social-first thinking
  content: {
    subject: "{{jobTitle}} role  -  Lagos videographer with social content experience",
    body: `Hi,

I came across your listing for a {{jobTitle}} and wanted to reach out.

I specialize in social-first video content  -  the kind built for engagement, not just views. Short-form vertical, reels, TikTok-native edits. I understand hooks, pacing, and what stops the scroll because I've been producing this for Lagos brands consistently.

I also handle the full production side: shooting, lighting, editing, color, and motion graphics. No need to coordinate multiple freelancers.

Happy to share examples that match what {{company}} is looking for. Quickest way to reach me: wa.me/234XXXXXXXXXX

Oluwafemi
studio10n.com
`,
  },
};

// ── Template Selection ───────────────────────────────────────────────────────

function pickTemplate(lead) {
  if (TPL_OVERRIDE && templates[TPL_OVERRIDE]) return TPL_OVERRIDE;

  const type = (lead.type || "").toLowerCase();
  const title = (lead.jobTitle || lead.title || "").toLowerCase();

  if (type === "wedding" || type === "event" || /event|wedding/i.test(title)) return "event";
  if (type === "corporate" || /corporate|brand|company/i.test(title)) return "corporate";
  if (type === "social_content" || /content\s*creat|social|tiktok|reel/i.test(title)) return "content";
  return "portfolio";
}

function renderTemplate(tplName, lead) {
  const tpl = templates[tplName];
  const vars = {
    "{{jobTitle}}": lead.jobTitle || lead.title || "Videographer",
    "{{company}}": lead.company || "your company",
  };

  let subject = tpl.subject;
  let body = tpl.body;
  for (const [k, v] of Object.entries(vars)) {
    subject = subject.replace(new RegExp(k.replace(/[{}]/g, "\\$&"), "g"), v);
    body = body.replace(new RegExp(k.replace(/[{}]/g, "\\$&"), "g"), v);
  }

  return { subject, body };
}

// ── Sent Log ─────────────────────────────────────────────────────────────────

function loadSentEmails() {
  const sent = new Set();
  if (!fs.existsSync(SENT_LOG)) return sent;
  const lines = fs.readFileSync(SENT_LOG, "utf-8").trim().split("\n");
  for (const line of lines.slice(1)) { // skip header
    const email = (line.split(",")[1] || "").trim().replace(/"/g, "").toLowerCase();
    if (email) sent.add(email);
  }
  return sent;
}

function logSent(email, company, template, messageId) {
  const exists = fs.existsSync(SENT_LOG);
  if (!exists) {
    fs.writeFileSync(SENT_LOG, "timestamp,email,company,template,messageId\n");
  }
  const esc = (v) => (v || "").includes(",") ? `"${v}"` : v;
  fs.appendFileSync(
    SENT_LOG,
    `${new Date().toISOString()},${esc(email)},${esc(company)},${template},${messageId || ""}\n`
  );
}

// ── Send ─────────────────────────────────────────────────────────────────────

async function main() {
  if (!fs.existsSync(INPUT)) {
    console.error(`No enriched leads. Run videographer-enrich.js first.`);
    process.exit(1);
  }

  const leads = JSON.parse(fs.readFileSync(INPUT, "utf-8"));
  const sentEmails = loadSentEmails();

  // Filter to leads with emails, not already sent, Nigeria-relevant only
  const sendable = leads.filter((l) => {
    const emails = l.emails || [];
    if (!emails.length) return false;
    if (emails.every((e) => sentEmails.has(e.toLowerCase()))) return false;

    // Skip non-Nigerian leads (Brave results from other countries)
    const loc = (l.location || "").toLowerCase();
    const url = (l.url || "").toLowerCase();
    const desc = (l.description || "").toLowerCase();
    const isNigerian = loc === "lagos" || loc === "abuja" || loc === "port harcourt" || loc === "ibadan"
      || url.includes("myjobmag.com") || url.includes("nairaland.com")
      || url.includes(".ng") || desc.includes("lagos") || desc.includes("nigeria");
    if (!isNigerian) return false;

    return true;
  });

  console.log(`Videographer Freelance Outreach`);
  console.log(`===============================`);
  console.log(`Total leads: ${leads.length}`);
  console.log(`With email: ${leads.filter((l) => (l.emails || []).length).length}`);
  console.log(`Already sent: ${sentEmails.size}`);
  console.log(`Ready to send: ${sendable.length}`);
  console.log(`Limit: ${SEND_LIMIT}`);
  console.log(`Mode: ${DRY_RUN ? "DRY RUN" : "LIVE"}\n`);

  if (!sendable.length) {
    console.log("Nothing to send. Run find-videographer-leads.js + videographer-enrich.js first.");
    return;
  }

  const batch = sendable.slice(0, SEND_LIMIT);

  // Preview
  console.log("Batch preview:");
  for (const lead of batch) {
    const tplName = pickTemplate(lead);
    const email = lead.emails[0];
    console.log(`  ${email} (${lead.company || "?"})  -  template: ${tplName}`);
  }
  console.log();

  if (DRY_RUN) {
    console.log("DRY RUN  -  showing first email:\n");
    const first = batch[0];
    const tplName = pickTemplate(first);
    const { subject, body } = renderTemplate(tplName, first);
    console.log(`To: ${first.emails[0]}`);
    console.log(`Subject: ${subject}`);
    console.log(`Template: ${tplName}`);
    console.log(`---`);
    console.log(body);
    return;
  }

  // Create transporter
  const transporter = nodemailer.createTransport({
    host: SMTP_HOST,
    port: SMTP_PORT,
    secure: SMTP_SECURE,
    auth: { user: SMTP_USER, pass: SMTP_PASS },
    connectionTimeout: 15000,
    greetingTimeout: 10000,
  });

  // Verify connection
  try {
    await transporter.verify();
    console.log("SMTP connected.\n");
  } catch (e) {
    console.error(`SMTP connection failed: ${e.message}`);
    process.exit(1);
  }

  let sent = 0;
  let failed = 0;
  const CIRCUIT_BREAKER = 3; // consecutive failures

  for (let i = 0; i < batch.length; i++) {
    const lead = batch[i];
    const email = lead.emails[0];
    const tplName = pickTemplate(lead);
    const { subject, body } = renderTemplate(tplName, lead);

    process.stdout.write(`  [${i + 1}/${batch.length}] ${email}... `);

    try {
      const info = await transporter.sendMail({
        from: `"${FROM_NAME}" <${FROM_EMAIL}>`,
        to: email,
        subject,
        text: body,
      });
      logSent(email, lead.company, tplName, info.messageId);
      sent++;
      failed = 0; // reset circuit breaker
      console.log("SENT");
    } catch (e) {
      console.log(`FAILED: ${e.message}`);
      failed++;
      if (failed >= CIRCUIT_BREAKER) {
        console.error(`\nCircuit breaker: ${CIRCUIT_BREAKER} consecutive failures. Stopping.`);
        break;
      }
    }

    if (i < batch.length - 1) {
      await new Promise((r) => setTimeout(r, SEND_DELAY));
    }
  }

  console.log(`\n${"=".repeat(40)}`);
  console.log(`Sent: ${sent} / ${batch.length}`);
  console.log(`Log: ${SENT_LOG}`);
  console.log(`${"=".repeat(40)}`);
}

main().catch((e) => {
  console.error("Fatal:", e);
  process.exit(1);
});
