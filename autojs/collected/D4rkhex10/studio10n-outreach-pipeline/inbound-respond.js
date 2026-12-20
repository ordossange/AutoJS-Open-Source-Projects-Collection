#!/usr/bin/env node
/**
 * inbound-respond.js  -  Auto-respond to inbound "videographer needed" leads
 *
 * Reads social-leads.csv, finds leads with contact emails that haven't been
 * responded to yet, sends a short personalized pitch, and logs to inbound-log.csv.
 *
 * Usage:
 *   node inbound-respond.js             -- send responses
 *   node inbound-respond.js --dry-run   -- preview emails without sending
 *   node inbound-respond.js --batch 10  -- limit to N emails per run
 */

'use strict';

const fs   = require('fs');
const path = require('path');
const nodemailer = require('nodemailer');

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

const LEADS_CSV   = path.join(__dirname, 'social-leads.csv');
const INBOUND_LOG = path.join(__dirname, 'inbound-log.csv');
const SENT_LOG    = path.join(__dirname, 'sent-log.csv');

const DRY_RUN   = process.argv.includes('--dry-run');
const BATCH_ARG = process.argv.indexOf('--batch');
const BATCH_MAX = BATCH_ARG > -1 ? parseInt(process.argv[BATCH_ARG + 1]) || 10 : 50;
const DELAY_MS  = parseInt(process.env.SEND_DELAY_MS || '8000');

// ─── SMTP setup ──────────────────────────────────────────────────────────────
const SMTP_HOST = process.env.SMTP_HOST || 'mail.privateemail.com';
const SMTP_PORT = parseInt(process.env.SMTP_PORT || '465');
const SMTP_USER = process.env.SMTP_USER || 'hello@studio10n.com';
const SMTP_PASS = process.env.SMTP_PASS;
const SMTP_FROM = process.env.SMTP_FROM || 'hello@studio10n.com';
const SMTP_FROM_NAME = process.env.SMTP_FROM_NAME || 'Oluwafemi from Studio10n';

// ─── Intent-based email pitches (plain text, short, direct) ──────────────────
const PITCHES = {
  'Videographer': {
    subject: 'Re: videographer in Lagos',
    body: (handle) => `Hi${handle ? ' ' + handle : ''},

Saw your post looking for a videographer. We're Studio10n, a Lagos production company. We shoot brand films, event coverage, corporate docs, and social content.

Quick reel: studio10n.com

Happy to jump on a 10-minute call to discuss what you need and give you an honest quote.

Jerry
Studio10n . Lagos
jerry@studio10n.com`,
  },
  'Event Coverage': {
    subject: 'Re: event coverage in Lagos',
    body: (handle) => `Hi${handle ? ' ' + handle : ''},

Saw you're looking for event coverage. We do end-to-end event production in Lagos: multi-camera shoots, same-week highlight reels, and full documentary edits.

Recent work: studio10n.com

Worth a quick call to scope it out?

Jerry
Studio10n . Lagos
jerry@studio10n.com`,
  },
  'Event Photo': {
    subject: 'Re: event photography in Lagos',
    body: (handle) => `Hi${handle ? ' ' + handle : ''},

Saw your post about event photography. We cover events across Lagos with photo + video packages. You get edited photos within 48 hours and a highlight reel within the week.

Portfolio: studio10n.com

Free to chat about what you need?

Jerry
Studio10n . Lagos
jerry@studio10n.com`,
  },
  'Cinematographer': {
    subject: 'Re: cinematographer needed',
    body: (handle) => `Hi${handle ? ' ' + handle : ''},

Saw you're looking for a cinematographer. We shoot with cinema-grade gear in Lagos and have worked on brand films, music videos, and commercials.

Our work: studio10n.com

Happy to discuss your project. 10-minute call?

Jerry
Studio10n . Lagos
jerry@studio10n.com`,
  },
  'Corporate Video': {
    subject: 'Re: corporate video production',
    body: (handle) => `Hi${handle ? ' ' + handle : ''},

Saw your post about corporate video. We produce corporate films, training videos, and internal comms content for companies across Lagos.

See our work: studio10n.com

Worth a quick conversation?

Jerry
Studio10n . Lagos
jerry@studio10n.com`,
  },
  'Motion Graphics': {
    subject: 'Re: motion graphics / animation',
    body: (handle) => `Hi${handle ? ' ' + handle : ''},

Saw you need motion graphics work. We handle 2D/3D animation, explainer videos, and motion design for brands in Nigeria.

Portfolio: studio10n.com

Happy to scope your project over a quick call.

Jerry
Studio10n . Lagos
jerry@studio10n.com`,
  },
  'Brand Film': {
    subject: 'Re: brand film production',
    body: (handle) => `Hi${handle ? ' ' + handle : ''},

Saw your post about brand films. That's our bread and butter. We produce brand stories, campaign videos, and docu-style content that companies actually use.

Our work: studio10n.com

Free for a 10-minute chat this week?

Jerry
Studio10n . Lagos
jerry@studio10n.com`,
  },
  'Music Video': {
    subject: 'Re: music video director in Lagos',
    body: (handle) => `Hi${handle ? ' ' + handle : ''},

Saw you're looking for a music video director. We shoot music videos in Lagos with cinema-grade production.

Reel: studio10n.com

Let's talk about your vision. Quick call?

Jerry
Studio10n . Lagos
jerry@studio10n.com`,
  },
  'Photography': {
    subject: 'Re: photographer needed in Lagos',
    body: (handle) => `Hi${handle ? ' ' + handle : ''},

Saw your post looking for a photographer. We do commercial, event, and brand photography across Lagos.

Portfolio: studio10n.com

Happy to discuss. Quick call this week?

Jerry
Studio10n . Lagos
jerry@studio10n.com`,
  },
};

// Default pitch for any intent not specifically covered
const DEFAULT_PITCH = {
  subject: 'Re: video production in Lagos',
  body: (handle) => `Hi${handle ? ' ' + handle : ''},

Saw your post about video/media production. We're Studio10n, a Lagos production company. We handle everything from brand films and event coverage to animation and social content.

Our work: studio10n.com

Happy to jump on a quick call to discuss what you need.

Jerry
Studio10n . Lagos
jerry@studio10n.com`,
};

// ─── Helpers ──────────────────────────────────────────────────────────────────
function escCsv(v) {
  const s = String(v == null ? '' : v).replace(/\r?\n/g, ' ');
  return s.includes(',') || s.includes('"') ? `"${s.replace(/"/g, '""')}"` : s;
}

function sleep(ms) { return new Promise(r => setTimeout(r, ms)); }

function loadRespondedUrls() {
  if (!fs.existsSync(INBOUND_LOG)) return new Set();
  const lines = fs.readFileSync(INBOUND_LOG, 'utf-8').trim().split('\n').slice(1);
  return new Set(lines.map(l => l.split(',')[2]?.replace(/^"|"$/g, '').trim()).filter(Boolean));
}

function loadSentEmails() {
  const emails = new Set();
  // From outbound sent-log
  if (fs.existsSync(SENT_LOG)) {
    const lines = fs.readFileSync(SENT_LOG, 'utf-8').trim().split('\n').slice(1);
    for (const l of lines) {
      const e = l.split(',')[1]?.trim();
      if (e) emails.add(e.toLowerCase());
    }
  }
  // From inbound-log
  if (fs.existsSync(INBOUND_LOG)) {
    const lines = fs.readFileSync(INBOUND_LOG, 'utf-8').trim().split('\n').slice(1);
    for (const l of lines) {
      const e = l.split(',')[1]?.trim();
      if (e) emails.add(e.toLowerCase());
    }
  }
  return emails;
}

// Parse CSV respecting quoted fields
function parseCsvLine(line) {
  const fields = [];
  let current = '';
  let inQuotes = false;
  for (let i = 0; i < line.length; i++) {
    const ch = line[i];
    if (ch === '"') {
      if (inQuotes && line[i + 1] === '"') { current += '"'; i++; }
      else { inQuotes = !inQuotes; }
    } else if (ch === ',' && !inQuotes) {
      fields.push(current.trim());
      current = '';
    } else {
      current += ch;
    }
  }
  fields.push(current.trim());
  return fields;
}

function parseLeadsCsv() {
  if (!fs.existsSync(LEADS_CSV)) return [];
  const lines = fs.readFileSync(LEADS_CSV, 'utf-8').trim().split('\n');
  if (lines.length < 2) return [];
  const header = parseCsvLine(lines[0]);
  const emailIdx    = header.indexOf('contactEmail');
  const handleIdx   = header.indexOf('handle');
  const urlIdx      = header.indexOf('url');
  const platformIdx = header.indexOf('platform');
  const intentIdx   = header.indexOf('intent');
  const snippetIdx  = header.indexOf('snippet');
  const foundIdx    = header.indexOf('foundAt');

  return lines.slice(1).map(line => {
    const parts = parseCsvLine(line);
    const email = emailIdx >= 0 ? (parts[emailIdx] || '') : '';
    // Validate it looks like a real email
    const isValidEmail = /^[a-zA-Z0-9._%+\-]+@[a-zA-Z0-9.\-]+\.[a-zA-Z]{2,}$/.test(email);
    return {
      handle:       parts[handleIdx] || '',
      url:          parts[urlIdx] || '',
      platform:     parts[platformIdx] || '',
      intent:       parts[intentIdx] || '',
      snippet:      parts[snippetIdx] || '',
      contactEmail: isValidEmail ? email : '',
      foundAt:      parts[foundIdx] || '',
    };
  });
}

// ─── Main ─────────────────────────────────────────────────────────────────────
async function main() {
  console.log('=== Studio10n Inbound Auto-Responder ===\n');

  const leads = parseLeadsCsv();
  console.log(`Total social leads: ${leads.length}`);

  const respondedUrls = loadRespondedUrls();
  const sentEmails    = loadSentEmails();
  console.log(`Already responded: ${respondedUrls.size} | Sent emails skip: ${sentEmails.size}\n`);

  // Filter to actionable leads
  const withEmail = [];
  const noEmail   = [];

  for (const lead of leads) {
    if (respondedUrls.has(lead.url)) continue; // already responded
    if (lead.contactEmail && !sentEmails.has(lead.contactEmail.toLowerCase())) {
      withEmail.push(lead);
    } else if (!lead.contactEmail) {
      noEmail.push(lead);
    }
  }

  console.log(`Actionable (with email): ${withEmail.length}`);
  console.log(`Manual follow-up needed (no email): ${noEmail.length}\n`);

  if (withEmail.length === 0) {
    console.log('No new leads with emails to respond to.');
    if (noEmail.length > 0) {
      console.log(`\n${noEmail.length} leads need manual DM:`);
      noEmail.slice(0, 10).forEach(l => {
        console.log(`  [${l.platform}] ${l.intent} | ${l.handle} | ${l.url.slice(0, 60)}`);
      });
    }
    return;
  }

  const batch = withEmail.slice(0, BATCH_MAX);
  console.log(`Sending to ${batch.length} leads (batch limit: ${BATCH_MAX})\n`);

  // Setup SMTP
  let transporter;
  if (!DRY_RUN) {
    if (!SMTP_PASS) {
      console.error('ERROR: SMTP_PASS not set in .env.local');
      process.exit(1);
    }
    transporter = nodemailer.createTransport({
      host: SMTP_HOST,
      port: SMTP_PORT,
      secure: SMTP_PORT === 465,
      requireTLS: SMTP_PORT === 587,
      auth: { user: SMTP_USER, pass: SMTP_PASS },
      connectionTimeout: 15000,
      greetingTimeout: 10000,
    });

    // Verify SMTP
    try {
      await transporter.verify();
      console.log('SMTP verified.\n');
    } catch (err) {
      console.error('SMTP verification failed:', err.message);
      process.exit(1);
    }
  }

  let sent = 0, failed = 0;

  for (let i = 0; i < batch.length; i++) {
    const lead = batch[i];
    const pitch = PITCHES[lead.intent] || DEFAULT_PITCH;
    const subject = pitch.subject;
    // Clean handle for greeting: use first name/word, skip long junk
    let cleanHandle = lead.handle || '';
    if (cleanHandle.startsWith('@')) cleanHandle = cleanHandle.slice(1); // remove @
    cleanHandle = cleanHandle.split(/[\s,.|#\-]+/)[0].trim(); // first word only
    if (cleanHandle.length > 20 || cleanHandle.length < 2) cleanHandle = ''; // skip junk
    const body = pitch.body(cleanHandle);

    console.log(`--- [${i + 1}/${batch.length}] ${lead.contactEmail} (${lead.intent}) ---`);

    if (DRY_RUN) {
      console.log(`  TO: ${lead.contactEmail}`);
      console.log(`  SUBJECT: ${subject}`);
      console.log(`  BODY: ${body.split('\n')[2] || body.slice(0, 80)}...`);
      console.log(`  URL: ${lead.url.slice(0, 60)}`);
      console.log('  [DRY RUN] Skipped.\n');
      sent++;
      continue;
    }

    try {
      const html = `<div style="font-family:-apple-system,BlinkMacSystemFont,'Segoe UI',Roboto,sans-serif;max-width:600px;margin:0 auto;padding:20px;color:#1a1a1a;font-size:15px;line-height:1.7;">${body.split('\n').map(l => l.trim() ? `<p>${l}</p>` : '').join('')}</div>`;

      const info = await transporter.sendMail({
        from: `"Jerry from Studio10n" <${SMTP_FROM}>`,
        replyTo: 'jerry@studio10n.com',
        to: lead.contactEmail,
        subject,
        text: body,
        html,
      });

      console.log(`  SENT: ${info.messageId}\n`);
      sent++;

      // Log to inbound-log.csv
      const logLine = [
        new Date().toISOString(),
        lead.contactEmail,
        lead.url,
        lead.intent,
        lead.platform,
        lead.handle,
        info.messageId,
      ].map(escCsv).join(',');

      const logHeader = 'timestamp,email,url,intent,platform,handle,messageId';
      if (!fs.existsSync(INBOUND_LOG)) {
        fs.writeFileSync(INBOUND_LOG, logHeader + '\n' + logLine + '\n');
      } else {
        fs.appendFileSync(INBOUND_LOG, logLine + '\n');
      }

    } catch (err) {
      console.error(`  FAILED: ${err.message}\n`);
      failed++;
    }

    // Delay between sends
    if (i < batch.length - 1) {
      await sleep(DELAY_MS);
    }
  }

  console.log(`\n────────────────────────────────────────`);
  console.log(`Done. Sent: ${sent}, Failed: ${failed}`);

  if (noEmail.length > 0) {
    console.log(`\n${noEmail.length} leads need manual DM on social:`);
    const byPlatform = {};
    for (const l of noEmail) {
      byPlatform[l.platform] = (byPlatform[l.platform] || 0) + 1;
    }
    for (const [p, c] of Object.entries(byPlatform).sort((a, b) => b[1] - a[1])) {
      console.log(`  ${p}: ${c}`);
    }
  }
}

main().catch(err => {
  console.error('Fatal:', err.message);
  process.exit(1);
});
