#!/usr/bin/env node
/**
 * import-xlsx.js — Import Studio10n Pipeline Excel into outreach system
 *
 * Reads all sheets from the pipeline XLSX, merges personalized outreach hooks,
 * and outputs prospects.csv + sequences.json for the sequence runner.
 *
 * Usage:
 *   node outreach/import-xlsx.js <path-to-xlsx>
 *   node outreach/import-xlsx.js <path-to-xlsx> --dry-run   — preview only
 */

const XLSX = require('xlsx');
const fs   = require('fs');
const path = require('path');

// Strip em dashes, en dashes, smart quotes, and email signatures from content
function cleanDashes(str) {
  return String(str || '')
    .replace(/\u2014/g, ' - ')   // em dash
    .replace(/\u2013/g, '-')     // en dash
    .replace(/\u2015/g, ' - ')   // horizontal bar
    .replace(/\u2012/g, '-')     // figure dash
    .replace(/\u2018/g, "'")     // left single quote
    .replace(/\u2019/g, "'")     // right single quote
    .replace(/\u201C/g, '"')     // left double quote
    .replace(/\u201D/g, '"')     // right double quote
    .replace(/\u2026/g, '...')   // ellipsis
    // Strip Studio10n email signature block
    .replace(/Oluwafemi Akinyele[\s\S]*?studio10n\.com[^\n]*/gi, '')
    .replace(/Creative Director,?\s*Studio10n[^\n]*/gi, '')
    .replace(/hello@studio10n\.com[^\n]*/gi, '')
    .replace(/\+?234\d{10,}/g, '')
    .replace(/\s{2,}/g, ' ')     // collapse double spaces
    .trim();
}

const OUTREACH_DIR = __dirname;
const PROSPECTS_OUT = path.join(OUTREACH_DIR, 'prospects.csv');
const SEQUENCES_OUT = path.join(OUTREACH_DIR, 'sequences.json');
const SENT_LOG      = path.join(OUTREACH_DIR, 'sent-log.csv');
const REPORT_OUT    = path.join(OUTREACH_DIR, 'import-report.txt');

// ── CLI ─────────────────────────────────────────────────────────────────────
const args    = process.argv.slice(2);
const xlsxPath = args.find(a => !a.startsWith('--'));
const dryRun   = args.includes('--dry-run');

if (!xlsxPath) {
  console.error('Usage: node import-xlsx.js <path-to-xlsx> [--dry-run]');
  process.exit(1);
}
if (!fs.existsSync(xlsxPath)) {
  console.error(`File not found: ${xlsxPath}`);
  process.exit(1);
}

// ── Parse workbook ──────────────────────────────────────────────────────────
console.log(`[import-xlsx] Reading ${xlsxPath}`);
const wb = XLSX.readFile(xlsxPath);

function sheetToObjects(sheetName) {
  const ws = wb.Sheets[sheetName];
  if (!ws) return [];
  const rows = XLSX.utils.sheet_to_json(ws, { defval: '' });
  return rows;
}

function sheetToArray(sheetName) {
  const ws = wb.Sheets[sheetName];
  if (!ws) return [];
  return XLSX.utils.sheet_to_json(ws, { header: 1, defval: '' });
}

// ── 1. Master Pipeline ─────────────────────────────────────────────────────
const masterRows = sheetToObjects('Master Pipeline');
console.log(`[import-xlsx] Master Pipeline: ${masterRows.length} rows`);

// ── 2. Personalized Outreach — parse free-form sheet ────────────────────────
const outreachRaw = sheetToArray('Personalized Outreach');
const personalizedByCompany = {};
let currentCompany = null;
let currentEmail   = null;
let currentBody    = [];

function flushPersonalized() {
  if (currentCompany && currentBody.length) {
    const key = currentCompany.toLowerCase().replace(/[^a-z0-9]/g, '');
    personalizedByCompany[key] = {
      company: currentCompany,
      email: currentEmail || '',
      body: currentBody.join('\n').trim(),
    };
  }
}

for (const row of outreachRaw) {
  const cell0 = String(row[0] || '').trim();
  const cell1 = String(row[1] || '').trim();

  // Detect company header rows like "STERLING BANK — Chidimma Okoli (...)"
  // Pattern: "COMPANY NAME — Contact Name (Role)" where company is ALL CAPS
  if (cell0 && cell0.includes('—')) {
    const dashIdx = cell0.indexOf('—');
    const beforeDash = cell0.substring(0, dashIdx).trim();
    // Company name is all uppercase (allow spaces, &, numbers)
    if (beforeDash && beforeDash === beforeDash.toUpperCase() && /[A-Z]/.test(beforeDash)) {
      flushPersonalized();
      currentCompany = beforeDash;
      currentEmail = cell1;
      currentBody = [];
      continue;
    }
  }

  // Accumulate body text
  if (currentCompany && cell0) {
    currentBody.push(cell0);
  }
}
flushPersonalized();
console.log(`[import-xlsx] Personalized Outreach: ${Object.keys(personalizedByCompany).length} companies`);

// ── 3. Follow-Up Sequence ───────────────────────────────────────────────────
const followupRaw = sheetToArray('Follow-Up Sequence');
const followupSteps = [];

for (const row of followupRaw) {
  const step = String(row[0] || '').trim();
  const timing = String(row[1] || '').trim();
  const subject = String(row[2] || '').trim();
  const body = String(row[3] || '').trim();
  const notes = String(row[4] || '').trim();

  if (step.startsWith('Follow-Up') || step === 'Re-engagement') {
    // Parse day offset from timing
    let dayOffset = 0;
    const daysMatch = timing.match(/(\d+)\s*days?\s*(after|later)/i);
    if (daysMatch) dayOffset = parseInt(daysMatch[1]);
    // "60-90 days later" → use 60
    const rangeMatch = timing.match(/(\d+)-(\d+)\s*days/i);
    if (rangeMatch) dayOffset = parseInt(rangeMatch[1]);

    followupSteps.push({
      step,
      dayOffset,
      timing,
      subject,
      body,
      notes,
    });
  }
}
console.log(`[import-xlsx] Follow-Up Steps: ${followupSteps.length}`);

// ── 4. Load sent-log to skip already-contacted ──────────────────────────────
const sentEmails = new Set();
if (fs.existsSync(SENT_LOG)) {
  const lines = fs.readFileSync(SENT_LOG, 'utf-8').trim().split('\n');
  for (const line of lines) {
    const email = line.split(',')[1]?.replace(/"/g, '').trim();
    if (email && email.includes('@')) sentEmails.add(email.toLowerCase());
  }
}
console.log(`[import-xlsx] Sent log: ${sentEmails.size} already contacted`);

// ── 5. Build prospects + sequences ──────────────────────────────────────────
const prospects = [];
const sequences = {};
const seen = new Set();
let skipped = 0;

for (const row of masterRows) {
  const email    = String(row['Email'] || '').trim().toLowerCase();
  const verified = String(row['Verified'] || '').trim().toLowerCase();
  const status   = String(row['Status'] || '').trim();

  // Skip invalid emails
  if (!email || !email.includes('@')) { skipped++; continue; }
  // Skip unverified
  if (verified !== 'valid') { skipped++; continue; }
  // Skip already sent
  if (sentEmails.has(email)) { skipped++; continue; }
  // Deduplicate
  if (seen.has(email)) { skipped++; continue; }
  seen.add(email);

  const company  = cleanDashes(row['Company']);
  const name     = cleanDashes(row['Contact Name']);
  const title    = cleanDashes(row['Title']);
  const sector   = cleanDashes(row['Sector']);
  const hook     = cleanDashes(row['Outreach Hook']);
  const solution = cleanDashes(row['Proposed Solution']);
  const estValue = String(row['Est. Value'] || '').trim();
  const priority = String(row['Priority'] || 'MEDIUM').trim().toUpperCase();

  // Check for personalized outreach message
  const compKey = company.toLowerCase().replace(/[^a-z0-9]/g, '');
  const personalized = personalizedByCompany[compKey];

  // Build the hook - prefer personalized outreach body, fall back to master hook
  let finalHook = hook;
  if (personalized && personalized.body) {
    finalHook = cleanDashes(personalized.body);
  }

  // Template assignment: branded for ALL priorities (proven converter)
  const template = 'branded';

  prospects.push({
    name,
    email,
    company,
    role: title,
    industry: sector,
    hook: finalHook,
    template,
    priority,
    estValue,
    solution,
  });

  // Build sequence for this prospect
  const steps = [
    {
      day: 0,
      action: 'email',
      template,
      hook: finalHook,
      subject: null, // uses template default
      status: 'pending',
    },
  ];

  // Add follow-up steps from the Follow-Up Sequence sheet
  let cumulativeDays = 0;
  for (const fu of followupSteps) {
    cumulativeDays += fu.dayOffset;
    const fuBody = cleanDashes(fu.body)
      .replace(/\[First Name\]/g, name.split(' ')[0] || name)
      .replace(/\[Company\]/g, company)
      .replace(/\[Original Subject\]/g, `What we found looking at ${company}'s digital presence`);

    steps.push({
      day: cumulativeDays,
      action: fu.step === 'Re-engagement' ? 'reengagement' : 'followup',
      template: 'followup',
      subject: cleanDashes(fu.subject)
        .replace(/\[First Name\]/g, name.split(' ')[0] || name)
        .replace(/\[Original Subject\]/g, `What we found looking at ${company}'s digital presence`),
      message: fuBody,
      notes: fu.notes,
      status: 'pending',
    });
  }

  sequences[email] = {
    company,
    contact: name,
    title,
    priority,
    estValue,
    solution,
    steps,
  };
}

// Sort: CRITICAL first, then HIGH, then MEDIUM
const PRIORITY_ORDER = { CRITICAL: 0, HIGH: 1, MEDIUM: 2 };
prospects.sort((a, b) => {
  const pa = PRIORITY_ORDER[a.priority] ?? 3;
  const pb = PRIORITY_ORDER[b.priority] ?? 3;
  return pa - pb;
});

console.log(`\n[import-xlsx] Results:`);
console.log(`  Prospects: ${prospects.length}`);
console.log(`  Sequences: ${Object.keys(sequences).length}`);
console.log(`  Skipped:   ${skipped}`);
console.log(`  CRITICAL: ${prospects.filter(p => p.priority === 'CRITICAL').length}`);
console.log(`  HIGH:     ${prospects.filter(p => p.priority === 'HIGH').length}`);
console.log(`  MEDIUM:   ${prospects.filter(p => p.priority === 'MEDIUM').length}`);

// ── 6. Write outputs ────────────────────────────────────────────────────────
if (dryRun) {
  console.log('\n[import-xlsx] DRY RUN — not writing files');
  console.log('\nFirst 5 prospects:');
  for (const p of prospects.slice(0, 5)) {
    console.log(`  ${p.priority} | ${p.company} | ${p.name} (${p.role}) | ${p.email} | template=${p.template}`);
  }
  console.log('\nSequence example (first prospect):');
  const first = Object.values(sequences)[0];
  if (first) {
    console.log(`  ${first.contact} @ ${first.company}`);
    for (const s of first.steps) {
      console.log(`    Day ${s.day}: ${s.action} (${s.template}) — ${s.status}`);
    }
  }
  process.exit(0);
}

// Write prospects.csv
// IMPORTANT: send.js uses a simple line-based CSV parser that breaks on newlines
// inside fields, so we must flatten all content to single lines.
function csvEscape(val) {
  const s = String(val || '').replace(/[\r\n]+/g, ' ').replace(/\s{2,}/g, ' ').trim();
  if (s.includes(',') || s.includes('"')) {
    return '"' + s.replace(/"/g, '""') + '"';
  }
  return s;
}

const csvHeader = 'name,email,company,role,industry,hook,template';
const csvLines = prospects.map(p =>
  [p.name, p.email, p.company, p.role, p.industry, p.hook, p.template]
    .map(csvEscape)
    .join(',')
);
fs.writeFileSync(PROSPECTS_OUT, csvHeader + '\n' + csvLines.join('\n') + '\n');
console.log(`[import-xlsx] Written ${PROSPECTS_OUT} (${prospects.length} rows)`);

// Write sequences.json
fs.writeFileSync(SEQUENCES_OUT, JSON.stringify(sequences, null, 2));
console.log(`[import-xlsx] Written ${SEQUENCES_OUT} (${Object.keys(sequences).length} sequences)`);

// Write import report
const report = [
  `Studio10n Pipeline Import Report`,
  `Date: ${new Date().toISOString()}`,
  `Source: ${path.basename(xlsxPath)}`,
  ``,
  `Total Prospects: ${prospects.length}`,
  `Sequences Created: ${Object.keys(sequences).length}`,
  `Skipped: ${skipped}`,
  `Already Contacted: ${sentEmails.size}`,
  ``,
  `Priority Breakdown:`,
  `  CRITICAL: ${prospects.filter(p => p.priority === 'CRITICAL').length}`,
  `  HIGH:     ${prospects.filter(p => p.priority === 'HIGH').length}`,
  `  MEDIUM:   ${prospects.filter(p => p.priority === 'MEDIUM').length}`,
  ``,
  `Follow-Up Steps per Sequence: ${followupSteps.length + 1} (initial + ${followupSteps.length} follow-ups)`,
  ``,
  `Personalized Outreach Available: ${Object.keys(personalizedByCompany).length} companies`,
  ``,
  `Companies:`,
  ...prospects.map(p => `  ${p.priority.padEnd(6)} | ${p.company.padEnd(20)} | ${p.name.padEnd(25)} | ${p.email}`),
].join('\n');
fs.writeFileSync(REPORT_OUT, report);
console.log(`[import-xlsx] Written ${REPORT_OUT}`);

console.log('\n[import-xlsx] Import complete.');
