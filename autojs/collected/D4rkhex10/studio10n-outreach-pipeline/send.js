#!/usr/bin/env node
/**
 * Studio10n Cold Outreach Sender
 *
 * Usage:
 *   node outreach/send.js                      -  Preview all emails (dry run)
 *   node outreach/send.js --send               -  Send all emails
 *   node outreach/send.js --send --template fear   -  Send using "fear" template (overrides CSV)
 *   node outreach/send.js --send --to "john@example.com"   -  Send to one person only
 *   node outreach/send.js --send --batch 15 --offset 0   -  Send first 15 prospects
 *   node outreach/send.js --test               -  Send test email to jerry@studio10n.com
 */

const nodemailer = require("nodemailer");
const fs = require("fs");
const path = require("path");
const crypto = require("crypto");

// ── Tracking config ───────────────────────────────────────────────────────────
const TRACKING_BASE = "https://studio10n.com/api/track";
// Load custom templates (from editor) merged over defaults
function loadTemplates() {
  const customPath = path.join(__dirname, 'templates-custom.json');
  const defaults = require('./templates');
  if (fs.existsSync(customPath)) {
    try {
      const custom = JSON.parse(fs.readFileSync(customPath, 'utf8'));
      return { ...defaults, ...custom };
    } catch (e) {
      console.warn('Could not load templates-custom.json:', e.message);
    }
  }
  return defaults;
}
const templates = loadTemplates();

// Load env from .env.local next to this file
const envPath = path.join(__dirname, ".env.local");
if (fs.existsSync(envPath)) {
  const envContent = fs.readFileSync(envPath, "utf-8");
  envContent.split("\n").forEach((line) => {
    const trimmed = line.trim();
    if (trimmed && !trimmed.startsWith("#")) {
      const [key, ...rest] = trimmed.split("=");
      process.env[key.trim()] = rest.join("=").trim();
    }
  });
}

// SMTP config
const SMTP_HOST = process.env.SMTP_HOST || "mail.privateemail.com";
const SMTP_PORT = parseInt(process.env.SMTP_PORT || "465");
const SMTP_USER = process.env.SMTP_USER || "Hello@studio10n.com";
const SMTP_PASS = process.env.SMTP_PASS;
const SMTP_FROM = process.env.SMTP_FROM || "Hello@studio10n.com";

// Safety settings
const SEND_DELAY_MS          = parseInt(process.env.SEND_DELAY_MS || "8000");
const CIRCUIT_BREAKER_LIMIT  = parseInt(process.env.CIRCUIT_BREAKER_LIMIT || "5");

if (!SMTP_PASS) {
  console.error("ERROR: SMTP_PASS not found. Check .env.local");
  process.exit(1);
}

// Parse CLI args
const args = process.argv.slice(2);
const shouldSend = args.includes("--send");
const isTest = args.includes("--test");
const forceResend = args.includes("--force");
const templateArg = args.find((a, i) => args[i - 1] === "--template");
const targetEmail = args.find((a, i) => args[i - 1] === "--to");
const batchSize = parseInt(args.find((a, i) => args[i - 1] === "--batch") || "0");
const offset = parseInt(args.find((a, i) => args[i - 1] === "--offset") || "0");

// Parse CSV
function parseCSV(filePath) {
  const content = fs.readFileSync(filePath, "utf-8");
  const lines = content.trim().split("\n");
  const headers = lines[0].split(",").map((h) => h.trim());

  return lines.slice(1).filter(Boolean).map((line) => {
    const values = [];
    let current = "";
    let inQuotes = false;
    for (const char of line) {
      if (char === '"') {
        inQuotes = !inQuotes;
      } else if (char === "," && !inQuotes) {
        values.push(current.trim());
        current = "";
      } else {
        current += char;
      }
    }
    values.push(current.trim());

    const obj = {};
    headers.forEach((h, i) => {
      obj[h] = values[i] || "";
    });
    return obj;
  });
}

// Replace template variables
function fillTemplate(text, prospect) {
  return text
    .replace(/\{\{name\}\}/g, prospect.name || "there")
    .replace(/\{\{company\}\}/g, prospect.company || "your company")
    .replace(/\{\{role\}\}/g, prospect.role || "")
    .replace(/\{\{industry\}\}/g, prospect.industry || "")
    .replace(/\{\{hook\}\}/g, prospect.hook || "I think video could really help you stand out");
}

// Detect whether the body contains HTML markup
function isHtml(body) {
  return /<[a-z][\s\S]*>/i.test(body);
}

// Strip HTML tags for plain-text fallback
function stripHtml(html) {
  return html
    .replace(/<br\s*\/?>/gi, '\n')
    .replace(/<\/p>/gi, '\n\n')
    .replace(/<\/div>/gi, '\n')
    .replace(/<[^>]+>/g, '')
    .replace(/&nbsp;/g, ' ')
    .replace(/&amp;/g, '&')
    .replace(/&lt;/g, '<')
    .replace(/&gt;/g, '>')
    .replace(/&quot;/g, '"')
    .replace(/\n{3,}/g, '\n\n')
    .trim();
}

// Send email
async function sendEmail(transporter, to, subject, body) {
  const mailOpts = {
    from: `"Oluwafemi from Studio10n" <${SMTP_FROM}>`,
    to,
    subject,
    headers: { "X-Mailer": "Studio10n Outreach" },
  };
  if (isHtml(body)) {
    mailOpts.html = body;
    mailOpts.text = stripHtml(body);
  } else {
    mailOpts.text = body;
  }
  const info = await transporter.sendMail(mailOpts);
  return info;
}

// Delay between sends
function delay(ms) {
  return new Promise((resolve) => setTimeout(resolve, ms));
}

// ── Email tracking helpers ────────────────────────────────────────────────────
function generateTrackingId() {
  return crypto.randomUUID();
}

// Inject 1×1 pixel before </body>  -  only for HTML emails
function injectTrackingPixel(body, trackingId) {
  const pixel = `<img src="${TRACKING_BASE}/open?id=${trackingId}" width="1" height="1" alt="" style="display:none;border:0;outline:none;text-decoration:none;" />`;
  if (/<\/body>/i.test(body)) {
    return body.replace(/<\/body>/i, `${pixel}\n</body>`);
  }
  return body + pixel;
}

// Fire-and-forget  -  never blocks or crashes send flow
async function registerTracking({ trackingId, email, company, template, sentAt }) {
  try {
    await fetch(`${TRACKING_BASE}/register`, {
      method:  "POST",
      headers: { "Content-Type": "application/json" },
      body:    JSON.stringify({ trackingId, email, company, template, sentAt }),
      signal:  AbortSignal.timeout(8000),
    });
  } catch (_) {
    // Silently ignore  -  tracking must never block delivery
  }
}

// Load already-sent emails from log
function loadSentEmails() {
  const logPath = path.join(__dirname, "sent-log.csv");
  if (!fs.existsSync(logPath)) return new Set();
  const content = fs.readFileSync(logPath, "utf-8");
  return new Set(
    content.split("\n").filter(Boolean).map((line) => line.split(",")[1]).filter(Boolean)
  );
}

// Load high-risk / bounce-flagged emails — zero-bounce enforcement.
// File is generated by the Pulse Sendr verifier (Contacts → export with risk=high).
function loadBlocklist() {
  const blockPath = path.join(__dirname, "high-risk-emails.txt");
  if (!fs.existsSync(blockPath)) return new Set();
  return new Set(
    fs.readFileSync(blockPath, "utf-8")
      .split("\n")
      .map((l) => l.trim().toLowerCase())
      .filter(Boolean)
  );
}

async function main() {
  // Validate template arg if provided
  if (templateArg && !templates[templateArg]) {
    console.error(`ERROR: Template "${templateArg}" not found.`);
    console.log("Available templates:", Object.keys(templates).join(", "));
    process.exit(1);
  }

  // Create transporter
  const transporter = nodemailer.createTransport({
    host: SMTP_HOST,
    port: SMTP_PORT,
    secure: SMTP_PORT === 465,
    requireTLS: SMTP_PORT === 587,
    auth: { user: SMTP_USER, pass: SMTP_PASS },
  });

  // Verify connection
  try {
    await transporter.verify();
    console.log("SMTP connection verified.\n");
  } catch (err) {
    console.error("SMTP connection failed:", err.message);
    process.exit(1);
  }

  // Test mode
  if (isTest) {
    const tplName = templateArg || "branded";
    const template = templates[tplName];
    const testRecipient = targetEmail || "jerry@studio10n.com";
    const testProspect = {
      name: "Oluwafemi",
      company: "Test Company",
      role: "CEO",
      industry: "Tech",
      hook: "this is a test email to verify the outreach system works",
    };
    const subject = fillTemplate(template.subject, testProspect);
    const body = fillTemplate(template.body, testProspect);

    console.log("=== TEST EMAIL ===");
    console.log(`To: ${testRecipient}`);
    console.log(`Subject: ${subject}`);
    console.log(`Template: ${tplName}`);
    console.log("---");
    console.log(body);
    console.log("==================\n");

    const info = await sendEmail(transporter, testRecipient, subject, body);
    console.log(`Test email sent! Message ID: ${info.messageId}`);
    process.exit(0);
  }

  // Load prospects
  const csvPath = path.join(__dirname, "prospects.csv");
  if (!fs.existsSync(csvPath)) {
    console.error("ERROR: prospects.csv not found in outreach/");
    process.exit(1);
  }

  let prospects = parseCSV(csvPath);

  // Filter to specific email
  if (targetEmail) {
    prospects = prospects.filter((p) => p.email === targetEmail);
    if (prospects.length === 0) {
      console.error(`ERROR: No prospect found with email "${targetEmail}"`);
      process.exit(1);
    }
  }

  // Apply offset and batch
  if (offset) prospects = prospects.slice(offset);
  if (batchSize) prospects = prospects.slice(0, batchSize);

  // Skip already-sent (unless --force for follow-ups)
  const alreadySent = loadSentEmails();
  const blocklist = loadBlocklist();
  const originalCount = prospects.length;
  if (!forceResend) {
    prospects = prospects.filter((p) => !alreadySent.has(p.email));
  }
  const skipped = originalCount - prospects.length;

  // Zero-bounce: drop high-risk addresses flagged by the verifier
  const preVerifyCount = prospects.length;
  if (blocklist.size > 0) {
    prospects = prospects.filter((p) => !blocklist.has((p.email || "").toLowerCase()));
  }
  const blocked = preVerifyCount - prospects.length;
  if (blocked) console.log(`High-risk skip: ${blocked} address(es) removed from blocklist (${blocklist.size} total)`);

  const defaultTemplate = templateArg || "branded";
  console.log(`Default template: ${defaultTemplate}`);
  console.log(`Prospects: ${prospects.length}${skipped ? ` (${skipped} already sent, skipped)` : ""}`);
  console.log(`Mode: ${shouldSend ? "SEND" : "DRY RUN (preview only)"}\n`);

  let sent = 0;
  let failed = 0;
  let consecutiveFails = 0;

  console.log(`Send delay: ${SEND_DELAY_MS / 1000}s between emails`);
  console.log(`Circuit breaker: abort after ${CIRCUIT_BREAKER_LIMIT} consecutive failures\n`);

  for (let i = 0; i < prospects.length; i++) {
    const prospect = prospects[i];

    // Per-prospect template from CSV, or fallback to CLI arg / default
    const tplName = prospect.template || defaultTemplate;
    const template = templates[tplName];
    if (!template) {
      console.error(`Template "${tplName}" not found for ${prospect.name}, skipping`);
      failed++;
      continue;
    }

    const subject = fillTemplate(template.subject, prospect);
    let body = fillTemplate(template.body, prospect);

    // Generate tracking ID and inject pixel (HTML emails only)
    const trackingId = generateTrackingId();
    if (isHtml(body)) {
      body = injectTrackingPixel(body, trackingId);
    }

    console.log(`--- [${i + 1}/${prospects.length}] ${prospect.name} (${prospect.email}) [${tplName}] ---`);
    console.log(`Subject: ${subject}`);
    console.log(`Tracking ID: ${trackingId}`);

    if (!shouldSend) {
      console.log(body);
      console.log("");
      continue;
    }

    try {
      const sentAt = new Date().toISOString();
      const info = await sendEmail(transporter, prospect.email, subject, body);
      console.log(`SENT! Message ID: ${info.messageId}`);
      sent++;
      consecutiveFails = 0; // reset on success

      // Log to sent file
      const logLine = `${sentAt},${prospect.email},${prospect.company},${tplName},${info.messageId}\n`;
      fs.appendFileSync(path.join(__dirname, "sent-log.csv"), logLine);

      // Register tracking record (fire-and-forget)
      registerTracking({
        trackingId,
        email:    prospect.email,
        company:  prospect.company,
        template: tplName,
        sentAt,
      });
    } catch (err) {
      console.error(`FAILED: ${err.message}`);
      failed++;
      consecutiveFails++;

      // ── Circuit breaker ────────────────────────────────────────────────
      if (consecutiveFails >= CIRCUIT_BREAKER_LIMIT) {
        console.error(`\n🚨 CIRCUIT BREAKER TRIGGERED: ${consecutiveFails} consecutive failures.`);
        console.error(`Aborting to protect domain reputation. Check SMTP connection.`);
        console.log(`\nStopped early. Sent: ${sent}, Failed: ${failed}`);
        process.exit(1);
      }
    }

    // Wait between emails (configurable, default 8s)
    if (i < prospects.length - 1) {
      console.log(`Waiting ${SEND_DELAY_MS / 1000}s before next send...\n`);
      await delay(SEND_DELAY_MS);
    }
  }

  if (shouldSend) {
    console.log(`\nDone! Sent: ${sent}, Failed: ${failed}`);
  } else {
    console.log(`\nDry run complete. Use --send to actually send emails.`);
  }
}

main().catch(console.error);
