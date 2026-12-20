#!/usr/bin/env node
/**
 * followup.js
 * Auto-sends followup emails to prospects emailed 4+ days ago with no followup yet.
 *
 * Reads:  sent-log.csv  (source of truth)
 * Writes: sent-log.csv  (appends followup rows)
 *
 * Usage:
 *   node outreach/followup.js               -- dry run, preview only
 *   node outreach/followup.js --send        -- actually send
 *   node outreach/followup.js --send --days 3  -- use 3-day window instead of 4
 */

const nodemailer = require("nodemailer");
const fs   = require("fs");
const path = require("path");
const templates = require("./templates");

// ─── Load .env.local (identical pattern to send.js) ──────────────────────────
const envPath = path.join(__dirname, ".env.local");
if (fs.existsSync(envPath)) {
  fs.readFileSync(envPath, "utf-8").split("\n").forEach((line) => {
    const trimmed = line.trim();
    if (trimmed && !trimmed.startsWith("#")) {
      const [key, ...rest] = trimmed.split("=");
      process.env[key.trim()] = rest.join("=").trim();
    }
  });
}

const SMTP_HOST = process.env.SMTP_HOST || "mail.privateemail.com";
const SMTP_PORT = parseInt(process.env.SMTP_PORT || "465");
const SMTP_USER = process.env.SMTP_USER || "Hello@studio10n.com";
const SMTP_PASS = process.env.SMTP_PASS;
const SMTP_FROM = process.env.SMTP_FROM || "Hello@studio10n.com";
const SENT_LOG  = path.join(__dirname, "sent-log.csv");

if (!SMTP_PASS) {
  console.error("ERROR: SMTP_PASS not found. Check .env.local");
  process.exit(1);
}

// ─── CLI args ─────────────────────────────────────────────────────────────────
const args       = process.argv.slice(2);
const shouldSend = args.includes("--send");
const daysArg    = parseInt(args.find((a, i) => args[i - 1] === "--days") || "4");
const FOLLOWUP_AFTER_MS = daysArg * 24 * 60 * 60 * 1000;

// ─── Utility ──────────────────────────────────────────────────────────────────
function delay(ms) { return new Promise((r) => setTimeout(r, ms)); }

function fillTemplate(text, prospect) {
  return text
    .replace(/\{\{name\}\}/g,     prospect.name     || "there")
    .replace(/\{\{company\}\}/g,  prospect.company  || "your company")
    .replace(/\{\{role\}\}/g,     prospect.role     || "")
    .replace(/\{\{industry\}\}/g, prospect.industry || "")
    .replace(/\{\{hook\}\}/g,     prospect.hook     || "");
}

// ─── Parse sent-log.csv ───────────────────────────────────────────────────────
// Format: timestamp,email,company,template,messageId
function loadSentLog() {
  if (!fs.existsSync(SENT_LOG)) return [];
  return fs.readFileSync(SENT_LOG, "utf-8")
    .split("\n")
    .filter(Boolean)
    .map((line) => {
      const parts = line.split(",");
      return {
        timestamp: parts[0],
        email:     parts[1],
        company:   parts[2],
        template:  parts[3],
        messageId: parts[4],
        date:      new Date(parts[0]),
      };
    })
    .filter((row) => row.email && row.date && !isNaN(row.date.getTime()));
}

// ─── Identify followup candidates ─────────────────────────────────────────────
function getFollowupCandidates(sentLog) {
  const now = Date.now();

  // Group rows by email
  const byEmail = {};
  for (const row of sentLog) {
    if (!byEmail[row.email]) byEmail[row.email] = [];
    byEmail[row.email].push(row);
  }

  const candidates = [];

  for (const [email, rows] of Object.entries(byEmail)) {
    // Already has a followup  -  skip
    if (rows.some((r) => r.template === "followup")) continue;

    // Find the most recent initial send
    const latest = rows.reduce((prev, cur) => cur.date > prev.date ? cur : prev);

    // Check if enough time has passed
    const ageMs = now - latest.date.getTime();
    if (ageMs < FOLLOWUP_AFTER_MS) continue;

    candidates.push({
      email,
      company:  latest.company,
      name:     latest.company,
      hook:     `I wanted to follow up on my note about video content for ${latest.company}`,
      template: "followup",
      originalTemplate: latest.template,
      ageDays:  Math.floor(ageMs / (24 * 60 * 60 * 1000)),
    });
  }

  return candidates;
}

// ─── Main ─────────────────────────────────────────────────────────────────────
async function main() {
  console.log("=== followup.js ===");
  console.log(`Followup window: > ${daysArg} days since initial send`);
  console.log(`Mode: ${shouldSend ? "SEND" : "DRY RUN (preview only)"}\n`);

  const sentLog    = loadSentLog();
  const candidates = getFollowupCandidates(sentLog);

  console.log(`Sent log entries: ${sentLog.length}`);
  console.log(`Followup candidates: ${candidates.length}\n`);

  if (candidates.length === 0) {
    console.log("No followups due. All caught up.");
    return;
  }

  for (const c of candidates) {
    console.log(`  ${c.email} (${c.company})  -  ${c.ageDays}d since ${c.originalTemplate}`);
  }
  console.log("");

  if (!shouldSend) {
    console.log("Dry run. Use --send to send followups.");
    return;
  }

  // Create SMTP transporter
  const transporter = nodemailer.createTransport({
    host:       SMTP_HOST,
    port:       SMTP_PORT,
    secure:     SMTP_PORT === 465,
    requireTLS: SMTP_PORT === 587,
    auth: { user: SMTP_USER, pass: SMTP_PASS },
    connectionTimeout: 15000,
    greetingTimeout: 10000,
  });

  try {
    await transporter.verify();
    console.log("SMTP verified.\n");
  } catch (err) {
    console.error("SMTP failed:", err.message);
    process.exit(1);
  }

  const tpl = templates.followup;
  let sent = 0, failed = 0;

  for (let i = 0; i < candidates.length; i++) {
    const c = candidates[i];
    const subject = fillTemplate(tpl.subject, c);
    const body    = fillTemplate(tpl.body,    c);

    console.log(`--- [${i + 1}/${candidates.length}] ${c.email} (${c.company}) ---`);
    console.log(`Subject: ${subject}`);

    try {
      const info = await transporter.sendMail({
        from:    `"Oluwafemi from Studio10n" <${SMTP_FROM}>`,
        to:      c.email,
        subject,
        text:    body,
        headers: { "X-Mailer": "Studio10n Outreach" },
      });
      console.log(`SENT! ${info.messageId}`);
      fs.appendFileSync(SENT_LOG, `${new Date().toISOString()},${c.email},${c.company},followup,${info.messageId}\n`);
      sent++;
    } catch (err) {
      console.error(`FAILED: ${err.message}`);
      failed++;
    }

    if (i < candidates.length - 1) {
      console.log("Waiting 5s...\n");
      await delay(5000);
    }
  }

  console.log(`\nDone. Sent: ${sent}, Failed: ${failed}`);
}

main().catch((err) => {
  console.error("Fatal:", err.message);
  process.exit(1);
});
