#!/usr/bin/env node
/**
 * Studio10n WhatsApp Outreach Automation
 *
 * Uses WhatsApp Web URL scheme to open pre-filled messages.
 * Opens each message in the browser  -  Jerry clicks Send manually.
 *
 * Usage:
 *   node outreach/whatsapp-send.js                     -  Preview all messages
 *   node outreach/whatsapp-send.js --open              -  Open WhatsApp Web links in browser
 *   node outreach/whatsapp-send.js --open --batch 10   -  Open first 10 only
 *   node outreach/whatsapp-send.js --open --offset 10  -  Skip first 10, open rest
 */

const fs = require("fs");
const path = require("path");
const { exec } = require("child_process");

const CSV_PATH = path.join(__dirname, "whatsapp-messages.csv");
const LOG_PATH = path.join(__dirname, "whatsapp-log.csv");

// Parse CLI args
const args = process.argv.slice(2);
const shouldOpen = args.includes("--open");
const batchSize = parseInt(args.find((a, i) => args[i - 1] === "--batch") || "0");
const offset = parseInt(args.find((a, i) => args[i - 1] === "--offset") || "0");

function parseCSV(filePath) {
  const content = fs.readFileSync(filePath, "utf-8");
  const lines = content.trim().split("\n");
  const headers = lines[0].split(",").map((h) => h.trim());

  return lines.slice(1).filter(Boolean).map((line) => {
    const values = [];
    let current = "";
    let inQuotes = false;
    for (const char of line) {
      if (char === '"') inQuotes = !inQuotes;
      else if (char === "," && !inQuotes) { values.push(current.trim()); current = ""; }
      else current += char;
    }
    values.push(current.trim());
    const obj = {};
    headers.forEach((h, i) => { obj[h] = values[i] || ""; });
    return obj;
  });
}

function formatPhone(phone) {
  // Convert Nigerian phone to international format for wa.me
  let clean = phone.replace(/[\s\-\(\)]/g, "");
  if (clean.startsWith("+")) clean = clean.slice(1);
  if (clean.startsWith("0")) clean = "234" + clean.slice(1);
  if (!clean.startsWith("234")) clean = "234" + clean;
  return clean;
}

function loadSentPhones() {
  if (!fs.existsSync(LOG_PATH)) return new Set();
  const content = fs.readFileSync(LOG_PATH, "utf-8");
  return new Set(
    content.split("\n").filter(Boolean).map((line) => line.split(",")[1]).filter(Boolean)
  );
}

function delay(ms) {
  return new Promise((r) => setTimeout(r, ms));
}

function openInBrowser(url) {
  return new Promise((resolve) => {
    exec(`open "${url}"`, (err) => resolve(!err));
  });
}

async function main() {
  if (!fs.existsSync(CSV_PATH)) {
    console.error("ERROR: whatsapp-messages.csv not found in outreach/");
    process.exit(1);
  }

  let prospects = parseCSV(CSV_PATH);

  // Skip already messaged
  const alreadySent = loadSentPhones();
  const originalCount = prospects.length;
  prospects = prospects.filter((p) => !alreadySent.has(formatPhone(p.phone)));
  const skipped = originalCount - prospects.length;

  // Apply offset and batch
  if (offset) prospects = prospects.slice(offset);
  if (batchSize) prospects = prospects.slice(0, batchSize);

  console.log(`WhatsApp Outreach`);
  console.log(`Prospects: ${prospects.length}${skipped ? ` (${skipped} already messaged, skipped)` : ""}`);
  console.log(`Mode: ${shouldOpen ? "OPEN IN BROWSER" : "PREVIEW ONLY"}\n`);

  for (let i = 0; i < prospects.length; i++) {
    const p = prospects[i];
    const phone = formatPhone(p.phone);
    const message = p.message;

    console.log(`--- [${i + 1}/${prospects.length}] ${p.name} (${p.company}) ---`);
    console.log(`Phone: ${p.phone} -> ${phone}`);
    console.log(`Message:\n${message}\n`);

    if (!shouldOpen) continue;

    // Build wa.me URL with pre-filled message
    const waUrl = `https://wa.me/${phone}?text=${encodeURIComponent(message)}`;
    console.log(`Opening: ${waUrl}`);

    const ok = await openInBrowser(waUrl);
    if (ok) {
      console.log("Opened in browser. Click Send in WhatsApp Web.\n");

      // Log
      const logLine = `${new Date().toISOString()},${phone},${p.company},${p.name}\n`;
      fs.appendFileSync(LOG_PATH, logLine);
    } else {
      console.log("Failed to open browser.\n");
    }

    // Wait 15 seconds between openings so Jerry can click Send
    if (i < prospects.length - 1) {
      console.log("Waiting 15s before next message...\n");
      await delay(15000);
    }
  }

  if (!shouldOpen) {
    console.log("Preview complete. Use --open to open WhatsApp Web links in browser.");
  } else {
    console.log(`\nDone! Opened ${prospects.length} WhatsApp conversations.`);
    console.log("Remember to click Send in each WhatsApp Web tab.");
  }
}

main().catch(console.error);
