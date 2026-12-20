#!/usr/bin/env node
/**
 * sequence-runner.js — Execute multi-step outreach sequences
 *
 * Reads sequences.json, checks sent-log.csv for what's been sent,
 * and sends the next due step for each prospect.
 *
 * Usage:
 *   node outreach/sequence-runner.js             — Preview due steps (dry run)
 *   node outreach/sequence-runner.js --send      — Send due emails
 *   node outreach/sequence-runner.js --status    — Show sequence status
 */

const nodemailer = require('nodemailer');
const fs   = require('fs');
const path = require('path');

// ── Load .env.local ─────────────────────────────────────────────────────────
const envPath = path.join(__dirname, '.env.local');
if (fs.existsSync(envPath)) {
  fs.readFileSync(envPath, 'utf-8').split('\n').forEach(line => {
    const trimmed = line.trim();
    if (trimmed && !trimmed.startsWith('#')) {
      const [key, ...rest] = trimmed.split('=');
      process.env[key.trim()] = rest.join('=').trim();
    }
  });
}

const SMTP_HOST = process.env.SMTP_HOST || 'mail.privateemail.com';
const SMTP_PORT = parseInt(process.env.SMTP_PORT || '465');
const SMTP_USER = process.env.SMTP_USER || 'Hello@studio10n.com';
const SMTP_PASS = process.env.SMTP_PASS;
const SMTP_FROM = process.env.SMTP_FROM || 'Hello@studio10n.com';

const SEQUENCES_FILE = path.join(__dirname, 'sequences.json');
const SENT_LOG       = path.join(__dirname, 'sent-log.csv');
const SEND_DELAY_MS  = parseInt(process.env.SEND_DELAY_MS || '8000');

// ── CLI args ────────────────────────────────────────────────────────────────
const args       = process.argv.slice(2);
const shouldSend = args.includes('--send');
const showStatus = args.includes('--status');

// ── Load templates ──────────────────────────────────────────────────────────
function loadTemplates() {
  const customPath = path.join(__dirname, 'templates-custom.json');
  const defaults   = require('./templates');
  if (fs.existsSync(customPath)) {
    try {
      const custom = JSON.parse(fs.readFileSync(customPath, 'utf8'));
      return { ...defaults, ...custom };
    } catch (e) { /* ignore */ }
  }
  return defaults;
}
const templates = loadTemplates();

// ── Parse sent log ──────────────────────────────────────────────────────────
function parseSentLog() {
  if (!fs.existsSync(SENT_LOG)) return [];
  const lines = fs.readFileSync(SENT_LOG, 'utf-8').trim().split('\n').filter(Boolean);
  return lines.map(line => {
    const values = [];
    let cur = '', inQ = false;
    for (const ch of line) {
      if (ch === '"') inQ = !inQ;
      else if (ch === ',' && !inQ) { values.push(cur.trim()); cur = ''; }
      else cur += ch;
    }
    values.push(cur.trim());
    return {
      timestamp: values[0] || '',
      email:     values[1] || '',
      company:   values[2] || '',
      template:  values[3] || '',
      messageId: values[4] || '',
    };
  });
}

// ── Main ────────────────────────────────────────────────────────────────────
async function main() {
  if (!fs.existsSync(SEQUENCES_FILE)) {
    console.error('[sequence-runner] No sequences.json found. Run import-xlsx.js first.');
    process.exit(1);
  }

  const sequences = JSON.parse(fs.readFileSync(SEQUENCES_FILE, 'utf-8'));
  const sentLog   = parseSentLog();
  const now       = Date.now();

  // Build sent history per email
  const sentByEmail = {};
  for (const row of sentLog) {
    const email = (row.email || '').toLowerCase();
    if (!sentByEmail[email]) sentByEmail[email] = [];
    sentByEmail[email].push(row);
  }

  // ── Status mode ─────────────────────────────────────────────────────────
  if (showStatus) {
    let total = 0, pending = 0, sent = 0, due = 0;
    for (const [email, seq] of Object.entries(sequences)) {
      const history = sentByEmail[email.toLowerCase()] || [];
      const sentCount = history.length;
      const totalSteps = seq.steps.length;
      const nextStep = sentCount;
      total += totalSteps;
      sent += sentCount;
      pending += Math.max(0, totalSteps - sentCount);

      if (sentCount > 0 && nextStep < totalSteps) {
        const lastSent = history.reduce((a, b) =>
          new Date(a.timestamp) > new Date(b.timestamp) ? a : b
        );
        const daysSince = (now - new Date(lastSent.timestamp).getTime()) / (24 * 60 * 60 * 1000);
        const nextStepData = seq.steps[nextStep];
        const daysBetween = nextStepData.day - (seq.steps[nextStep - 1]?.day || 0);
        if (daysSince >= daysBetween) due++;
      } else if (sentCount === 0) {
        due++; // Initial email is due
      }
    }

    console.log('[sequence-runner] Sequence Status:');
    console.log(`  Total sequences: ${Object.keys(sequences).length}`);
    console.log(`  Total steps:     ${total}`);
    console.log(`  Sent:            ${sent}`);
    console.log(`  Pending:         ${pending}`);
    console.log(`  Due now:         ${due}`);
    console.log('');

    for (const [email, seq] of Object.entries(sequences)) {
      const history = sentByEmail[email.toLowerCase()] || [];
      const nextStep = history.length;
      const statusChar = nextStep >= seq.steps.length ? '✓' : nextStep === 0 ? '○' : '◐';
      console.log(`  ${statusChar} ${seq.priority.padEnd(6)} ${seq.company.padEnd(20)} ${seq.contact.padEnd(25)} Step ${nextStep}/${seq.steps.length}`);
    }
    return;
  }

  // ── Find due steps ────────────────────────────────────────────────────────
  const dueEmails = [];

  for (const [email, seq] of Object.entries(sequences)) {
    const history   = sentByEmail[email.toLowerCase()] || [];
    const sentCount = history.length;
    const nextIdx   = sentCount;

    // All steps done
    if (nextIdx >= seq.steps.length) continue;

    const step = seq.steps[nextIdx];

    if (nextIdx === 0) {
      // Initial email — always due
      dueEmails.push({ email, seq, step, stepIdx: nextIdx });
    } else {
      // Follow-up — check timing
      const lastSent = history.reduce((a, b) =>
        new Date(a.timestamp) > new Date(b.timestamp) ? a : b
      );
      const daysSinceLast = (now - new Date(lastSent.timestamp).getTime()) / (24 * 60 * 60 * 1000);
      const prevStepDay = seq.steps[nextIdx - 1]?.day || 0;
      const daysBetween = step.day - prevStepDay;

      if (daysSinceLast >= daysBetween) {
        dueEmails.push({ email, seq, step, stepIdx: nextIdx });
      }
    }
  }

  // Sort: HIGH priority first
  dueEmails.sort((a, b) => {
    if (a.seq.priority === 'HIGH' && b.seq.priority !== 'HIGH') return -1;
    if (a.seq.priority !== 'HIGH' && b.seq.priority === 'HIGH') return 1;
    return 0;
  });

  console.log(`[sequence-runner] ${dueEmails.length} emails due`);
  if (dueEmails.length === 0) {
    console.log('[sequence-runner] Nothing to send. All sequences up to date.');
    return;
  }

  // ── Preview / Send ────────────────────────────────────────────────────────
  let transporter;
  if (shouldSend) {
    if (!SMTP_PASS) {
      console.error('[sequence-runner] ERROR: SMTP_PASS not found. Check .env.local');
      process.exit(1);
    }
    transporter = nodemailer.createTransport({
      host: SMTP_HOST, port: SMTP_PORT, secure: true,
      auth: { user: SMTP_USER, pass: SMTP_PASS },
    });
  }

  let sentCount = 0;
  let failCount = 0;
  const MAX_FAILURES = 5;

  for (const { email, seq, step, stepIdx } of dueEmails) {
    if (failCount >= MAX_FAILURES) {
      console.log(`[sequence-runner] Circuit breaker: ${MAX_FAILURES} consecutive failures. Stopping.`);
      break;
    }

    const firstName = seq.contact.split(' ')[0] || seq.contact;
    const tplName   = step.template || 'branded';
    const tpl       = templates[tplName] || templates.branded;

    // Build subject
    let subject = step.subject || tpl.subject;
    subject = subject
      .replace(/{{name}}/g, seq.contact)
      .replace(/{{company}}/g, seq.company)
      .replace(/{{role}}/g, seq.title || '')
      .replace(/{{industry}}/g, '')
      .replace(/\[First Name\]/g, firstName)
      .replace(/\[Company\]/g, seq.company);

    // Build body
    let body;
    if (step.message) {
      // Follow-up: use the sequence step message
      body = step.message;
    } else {
      // Initial: use the template body with hook
      body = tpl.body
        .replace(/{{name}}/g, firstName)
        .replace(/{{company}}/g, seq.company)
        .replace(/{{role}}/g, seq.title || '')
        .replace(/{{industry}}/g, '')
        .replace(/{{hook}}/g, step.hook || '');
    }

    const label = `[${stepIdx + 1}/${seq.steps.length}] ${seq.priority} | ${seq.company} | ${seq.contact} <${email}> | ${step.action} (${tplName})`;

    if (!shouldSend) {
      console.log(`  PREVIEW: ${label}`);
      console.log(`    Subject: ${subject}`);
      console.log(`    Body: ${body.substring(0, 120)}...`);
      console.log('');
      continue;
    }

    // Send
    try {
      const isHtml = body.includes('<') && body.includes('>');
      const mailOpts = {
        from: `"Studio10n" <${SMTP_FROM}>`,
        to: email,
        subject,
        ...(isHtml ? { html: body, text: body.replace(/<[^>]+>/g, '') } : { text: body }),
      };

      const info = await transporter.sendMail(mailOpts);
      sentCount++;
      failCount = 0;

      // Log to sent-log.csv
      const ts = new Date().toISOString();
      const msgId = info.messageId || '';
      const logLine = `${ts},${email},${csvEscape(seq.company)},${tplName},${msgId}\n`;
      fs.appendFileSync(SENT_LOG, logLine);

      // Update sequence status
      seq.steps[stepIdx].status = 'sent';
      seq.steps[stepIdx].sentAt = ts;
      fs.writeFileSync(SEQUENCES_FILE, JSON.stringify(
        JSON.parse(fs.readFileSync(SEQUENCES_FILE, 'utf-8')),
        null, 2
      ).replace(
        // Quick update — reload and rewrite the whole file
        /$/,
        ''
      ));
      // Re-read, update, re-write
      const allSeqs = JSON.parse(fs.readFileSync(SEQUENCES_FILE, 'utf-8'));
      allSeqs[email].steps[stepIdx].status = 'sent';
      allSeqs[email].steps[stepIdx].sentAt = ts;
      fs.writeFileSync(SEQUENCES_FILE, JSON.stringify(allSeqs, null, 2));

      console.log(`  ✓ SENT: ${label}`);

      // Delay between sends
      if (sentCount < dueEmails.length) {
        await new Promise(r => setTimeout(r, SEND_DELAY_MS));
      }
    } catch (err) {
      failCount++;
      console.error(`  ✗ FAIL: ${label} — ${err.message}`);
    }
  }

  console.log(`\n[sequence-runner] Done. Sent: ${sentCount}, Failed: ${failCount}`);
}

function csvEscape(val) {
  const s = String(val || '');
  if (s.includes(',') || s.includes('"') || s.includes('\n')) {
    return '"' + s.replace(/"/g, '""') + '"';
  }
  return s;
}

main().catch(err => {
  console.error('[sequence-runner] Fatal:', err);
  process.exit(1);
});
