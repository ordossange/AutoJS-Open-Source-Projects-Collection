#!/usr/bin/env node
/**
 * Studio10n WhatsApp Outreach Automation
 * Uses Puppeteer to control WhatsApp Web
 *
 * Usage:
 *   node outreach/whatsapp-auto.js                     -  Login only (scan QR, save session)
 *   node outreach/whatsapp-auto.js --send              -  Send all unsent messages
 *   node outreach/whatsapp-auto.js --send --max 8      -  Send max 8 messages this session
 *   node outreach/whatsapp-auto.js --send --offset 10  -  Skip first 10 prospects
 *   node outreach/whatsapp-auto.js --preview           -  Show what would be sent
 *
 * First run: Chrome opens, scan QR with your dedicated outreach phone.
 * Session is saved  -  subsequent runs auto-login.
 */

const puppeteer = require("puppeteer");
const fs = require("fs");
const path = require("path");

// Paths
const CSV_PATH = path.join(__dirname, "whatsapp-messages.csv");
const LOG_PATH = path.join(__dirname, "whatsapp-log.csv");
const SESSION_DIR = path.join(__dirname, ".wa-session");
const CONFIG_PATH = path.join(__dirname, "wa-config.json");

// Load config
const defaultConfig = {
  maxPerSession: 8,
  minDelay: 20000,
  maxDelay: 45000,
  breakAfter: 5,
  breakDuration: 180000,
  headless: false,
};
let config = defaultConfig;
if (fs.existsSync(CONFIG_PATH)) {
  try {
    config = { ...defaultConfig, ...JSON.parse(fs.readFileSync(CONFIG_PATH, "utf-8")) };
  } catch (e) {
    console.warn("Warning: Could not parse wa-config.json, using defaults");
  }
}

// CLI args
const args = process.argv.slice(2);
const shouldSend = args.includes("--send");
const isPreview = args.includes("--preview");
const isVerify = args.includes("--verify");
const maxMessages = parseInt(args.find((a, i) => args[i - 1] === "--max") || String(config.maxPerSession));
const offset = parseInt(args.find((a, i) => args[i - 1] === "--offset") || "0");

// Utilities
function randomBetween(min, max) {
  return Math.floor(Math.random() * (max - min + 1)) + min;
}

function delay(ms) {
  return new Promise((r) => setTimeout(r, ms));
}

function formatPhone(phone) {
  let clean = phone.replace(/[\s\-\(\)]/g, "");
  if (clean.startsWith("+")) clean = clean.slice(1);
  if (clean.startsWith("0")) clean = "234" + clean.slice(1);
  if (!clean.startsWith("234")) clean = "234" + clean;
  return clean;
}

function parseCSV(filePath) {
  const content = fs.readFileSync(filePath, "utf-8");

  // Multi-line aware CSV parsing: join lines that are inside quoted fields
  const rawLines = content.split("\n");
  const logicalLines = [];
  let currentLine = "";
  let inQuotes = false;

  for (const rawLine of rawLines) {
    for (const char of rawLine) {
      if (char === '"') inQuotes = !inQuotes;
    }
    currentLine += (currentLine ? "\n" : "") + rawLine;
    if (!inQuotes) {
      logicalLines.push(currentLine);
      currentLine = "";
    }
  }
  if (currentLine) logicalLines.push(currentLine);

  const headers = [];
  let hdr = "";
  let hInQ = false;
  for (const char of logicalLines[0]) {
    if (char === '"') hInQ = !hInQ;
    else if (char === "," && !hInQ) { headers.push(hdr.trim()); hdr = ""; }
    else hdr += char;
  }
  headers.push(hdr.trim());

  return logicalLines.slice(1).filter((l) => l.trim()).map((line) => {
    const values = [];
    let cur = "";
    let inQ = false;
    for (const char of line) {
      if (char === '"') inQ = !inQ;
      else if (char === "," && !inQ) { values.push(cur.trim()); cur = ""; }
      else cur += char;
    }
    values.push(cur.trim());
    const obj = {};
    headers.forEach((h, i) => { obj[h] = values[i] || ""; });
    return obj;
  }).filter((row) => row.phone && row.phone.match(/\d/)); // Only rows with valid phone numbers
}

function loadSentPhones() {
  if (!fs.existsSync(LOG_PATH)) return new Set();
  const content = fs.readFileSync(LOG_PATH, "utf-8");
  return new Set(
    content.split("\n").filter(Boolean).map((line) => line.split(",")[1]).filter(Boolean)
  );
}

function logSend(phone, company, name, status) {
  const line = `${new Date().toISOString()},${phone},${company},${name},${status}\n`;
  fs.appendFileSync(LOG_PATH, line);
}

async function waitForWhatsAppLoad(page) {
  console.log("Waiting for WhatsApp Web to load...");
  // Wait for the main app to appear (either QR code or chat list)
  try {
    await page.waitForSelector('canvas[aria-label="Scan this QR code to link a device!"], div[aria-label="Chat list"], div[aria-label="Chats"]', {
      timeout: 60000,
    });
  } catch {
    // Fallback: just wait
    await delay(10000);
  }

  // Check if QR code is showing (need to scan)
  const qrCode = await page.$('canvas[aria-label="Scan this QR code to link a device!"]');
  if (qrCode) {
    console.log("\n========================================");
    console.log("  QR CODE DETECTED!");
    console.log("  Scan with your dedicated outreach phone.");
    console.log("  Waiting up to 120 seconds...");
    console.log("========================================\n");

    // Wait for QR to disappear (user scanned it)
    try {
      await page.waitForSelector('div[aria-label="Chat list"], div[aria-label="Chats"]', {
        timeout: 120000,
      });
      console.log("QR scanned! WhatsApp Web loaded.\n");
    } catch {
      console.error("Timeout waiting for QR scan. Try again.");
      return false;
    }
  } else {
    console.log("Session restored! WhatsApp Web loaded.\n");
  }

  // Handle "Use here" dialog (WhatsApp open in another window)
  await delay(2000);
  try {
    const useHereBtn = await page.$('div[role="button"]');
    const pageText = await page.evaluate(() => document.body.innerText);
    if (pageText.includes("Use here") || pageText.includes("use WhatsApp in this window")) {
      console.log("  'Use here' dialog detected. Clicking...");
      // Find and click the "Use here" button
      const buttons = await page.$$('div[role="button"]');
      for (const btn of buttons) {
        const text = await btn.evaluate((el) => el.textContent);
        if (text.includes("Use here") || text.includes("Use Here")) {
          await btn.click();
          console.log("  Clicked 'Use here'. Waiting for reload...");
          await delay(5000);
          break;
        }
      }
    }
  } catch {
    // No dialog, continue
  }

  // Extra wait for full load
  await delay(3000);
  return true;
}

async function sendMessage(page, phone, message, name) {
  const url = `https://web.whatsapp.com/send?phone=${phone}&text=${encodeURIComponent(message)}`;

  console.log(`  Navigating to chat...`);
  await page.goto(url, { waitUntil: "networkidle2", timeout: 30000 });

  // Wait for the chat to load
  await delay(randomBetween(3000, 5000));

  // Check for "Phone number shared via url is invalid" or similar error
  const pageContent = await page.content();
  if (pageContent.includes("Phone number shared via url is invalid") ||
      pageContent.includes("phone number is not") ||
      pageContent.includes("isn't a WhatsApp")) {
    console.log(`  ERROR: Number not valid on WhatsApp`);
    return "invalid_number";
  }

  // Check for popup/modal errors (number not on WhatsApp, "Use here", etc.)
  try {
    const pageText = await page.evaluate(() => document.body.innerText);

    // Handle "Use here" dialog mid-session
    if (pageText.includes("Use here") || pageText.includes("use WhatsApp in this window")) {
      console.log(`  'Use here' dialog detected. Clicking...`);
      const buttons = await page.$$('div[role="button"]');
      for (const btn of buttons) {
        const text = await btn.evaluate((el) => el.textContent);
        if (text.includes("Use here") || text.includes("Use Here")) {
          await btn.click();
          await delay(5000);
          break;
        }
      }
      // Retry navigation after taking over session
      await page.goto(url, { waitUntil: "networkidle2", timeout: 30000 });
      await delay(randomBetween(3000, 5000));
    }

    // Check for invalid number dialog
    const errorPopup = await page.$('div[data-animate-modal-popup="true"]');
    if (errorPopup) {
      const errorText = await errorPopup.evaluate((el) => el.textContent);
      console.log(`  ERROR: Dialog detected - ${errorText}`);
      const okBtn = await errorPopup.$('div[role="button"]');
      if (okBtn) await okBtn.click();
      await delay(1000);
      return "not_on_whatsapp";
    }
  } catch {
    // No error popup, continue
  }

  // Wait for the send button to appear
  try {
    await page.waitForSelector('button[aria-label="Send"], span[data-icon="send"]', {
      timeout: 15000,
    });
  } catch {
    console.log(`  ERROR: Send button not found. Chat may not have loaded.`);
    return "send_button_not_found";
  }

  // Small human-like pause before clicking send
  await delay(randomBetween(1500, 3000));

  // Click send
  try {
    // Try multiple selectors for the send button
    const sendBtn = await page.$('button[aria-label="Send"]') ||
                    await page.$('span[data-icon="send"]');
    if (sendBtn) {
      await sendBtn.click();
      console.log(`  Message sent!`);
    } else {
      // Fallback: press Enter
      await page.keyboard.press("Enter");
      console.log(`  Message sent (via Enter key)`);
    }
  } catch (err) {
    console.log(`  ERROR clicking send: ${err.message}`);
    return "send_failed";
  }

  // Wait for message to appear in chat (verification)
  await delay(randomBetween(2000, 4000));

  return "sent";
}

// Verify if a phone number is on WhatsApp (navigate, check for error dialog, go back)
async function verifyNumber(page, phone) {
  const url = `https://web.whatsapp.com/send?phone=${phone}`;
  try {
    await page.goto(url, { waitUntil: "networkidle2", timeout: 30000 });
    await delay(randomBetween(3000, 5000));

    // Check for invalid number dialog
    const errorPopup = await page.$('div[data-animate-modal-popup="true"]');
    if (errorPopup) {
      const errorText = await errorPopup.evaluate((el) => el.textContent);
      const okBtn = await errorPopup.$('div[role="button"]');
      if (okBtn) await okBtn.click();
      await delay(1000);
      if (errorText.includes("isn't on WhatsApp") || errorText.includes("not on WhatsApp")) {
        return "not_on_whatsapp";
      }
      return "invalid";
    }

    // Check for page-level errors
    const pageContent = await page.content();
    if (pageContent.includes("Phone number shared via url is invalid") ||
        pageContent.includes("isn't a WhatsApp")) {
      return "invalid";
    }

    // If we can see the message input or send area, number is valid
    const chatInput = await page.$('div[contenteditable="true"][data-tab="10"]') ||
                      await page.$('footer') ||
                      await page.$('div[title="Type a message"]');
    if (chatInput) return "valid";

    // Fallback: if no error detected, assume valid
    return "valid";
  } catch (err) {
    return "error";
  }
}

async function main() {
  // Preview mode
  if (isPreview) {
    if (!fs.existsSync(CSV_PATH)) {
      console.error("ERROR: whatsapp-messages.csv not found");
      process.exit(1);
    }
    let prospects = parseCSV(CSV_PATH);
    const alreadySent = loadSentPhones();

    if (offset) prospects = prospects.slice(offset);

    let count = 0;
    for (const p of prospects) {
      const phone = formatPhone(p.phone);
      const skip = alreadySent.has(phone) ? " [ALREADY SENT]" : "";
      if (!skip) count++;
      console.log(`${skip ? "SKIP" : "SEND"}: ${p.name} (${p.company}) - ${phone}${skip}`);
      if (count >= maxMessages && !skip) {
        console.log(`\n... (max ${maxMessages} per session)`);
        break;
      }
    }
    console.log(`\nTotal to send: ${count}`);
    return;
  }

  // ── Verify mode: check which numbers are on WhatsApp ──────────────────
  if (isVerify) {
    console.log("=== WhatsApp Number Verification ===\n");
    console.log("Launching Chrome...");

    const browser = await puppeteer.launch({
      headless: config.headless,
      userDataDir: SESSION_DIR,
      args: ["--no-sandbox", "--disable-setuid-sandbox", "--disable-dev-shm-usage", "--window-size=1280,900"],
      defaultViewport: { width: 1280, height: 900 },
    });
    const page = await browser.newPage();
    await page.setUserAgent("Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
    await page.goto("https://web.whatsapp.com", { waitUntil: "networkidle2", timeout: 60000 });

    const loaded = await waitForWhatsAppLoad(page);
    if (!loaded) { await browser.close(); process.exit(1); }

    if (!fs.existsSync(CSV_PATH)) { console.error("ERROR: whatsapp-messages.csv not found"); await browser.close(); process.exit(1); }
    let prospects = parseCSV(CSV_PATH);
    const alreadySent = loadSentPhones();
    prospects = prospects.filter(p => !alreadySent.has(formatPhone(p.phone)));

    const valid = [];
    const invalid = [];

    for (let i = 0; i < prospects.length; i++) {
      const p = prospects[i];
      const phone = formatPhone(p.phone);
      process.stdout.write(`  [${i + 1}/${prospects.length}] ${p.name} (${phone})... `);
      const status = await verifyNumber(page, phone);
      console.log(status === "valid" ? "✓ ON WHATSAPP" : `✗ ${status.toUpperCase()}`);

      if (status === "valid") {
        valid.push(p);
      } else {
        invalid.push({ ...p, reason: status });
      }
      // Small delay between checks to avoid rate limiting
      if (i < prospects.length - 1) await delay(randomBetween(2000, 4000));
    }

    console.log(`\n=== Verification Complete ===`);
    console.log(`Valid: ${valid.length}, Invalid: ${invalid.length}`);
    if (invalid.length > 0) {
      console.log(`\nInvalid numbers:`);
      invalid.forEach(p => console.log(`  ${p.name} (${p.phone})  -  ${p.reason}`));
    }

    // Update CSV  -  mark invalid ones in the log so they're skipped
    if (invalid.length > 0) {
      const logLines = invalid.map(p => {
        const phone = formatPhone(p.phone);
        return `${new Date().toISOString()},${phone},${p.company || ''},${p.name || ''},not_on_whatsapp`;
      });
      fs.appendFileSync(LOG_PATH, logLines.join('\n') + '\n');
      console.log(`\nLogged ${invalid.length} invalid numbers to whatsapp-log.csv (will be skipped on next send)`);
    }

    await browser.close();
    return;
  }

  // Launch browser
  console.log("Launching Chrome...");
  console.log(`Session dir: ${SESSION_DIR}`);
  console.log(`Config: max ${maxMessages}/session, delay ${config.minDelay/1000}-${config.maxDelay/1000}s\n`);

  const browser = await puppeteer.launch({
    headless: config.headless,
    userDataDir: SESSION_DIR,
    args: [
      "--no-sandbox",
      "--disable-setuid-sandbox",
      "--disable-dev-shm-usage",
      "--window-size=1280,900",
    ],
    defaultViewport: { width: 1280, height: 900 },
  });

  const page = await browser.newPage();

  // Set realistic user agent
  await page.setUserAgent(
    "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36"
  );

  // Navigate to WhatsApp Web
  await page.goto("https://web.whatsapp.com", {
    waitUntil: "networkidle2",
    timeout: 60000,
  });

  // Wait for login
  const loaded = await waitForWhatsAppLoad(page);
  if (!loaded) {
    await browser.close();
    process.exit(1);
  }

  // If not sending, just keep browser open for login verification
  if (!shouldSend) {
    console.log("Login successful! Browser will stay open.");
    console.log("Close the browser window when done, or press Ctrl+C.");
    console.log("\nTo start sending, run:");
    console.log("  node outreach/whatsapp-auto.js --send");
    // Keep process alive until browser closes
    browser.on("disconnected", () => process.exit(0));
    return;
  }

  // Load prospects
  if (!fs.existsSync(CSV_PATH)) {
    console.error("ERROR: whatsapp-messages.csv not found");
    await browser.close();
    process.exit(1);
  }

  let prospects = parseCSV(CSV_PATH);
  const alreadySent = loadSentPhones();

  // Apply offset
  if (offset) {
    console.log(`Skipping first ${offset} prospects\n`);
    prospects = prospects.slice(offset);
  }

  // Filter already sent
  const originalCount = prospects.length;
  prospects = prospects.filter((p) => !alreadySent.has(formatPhone(p.phone)));
  const skipped = originalCount - prospects.length;

  // Apply max
  if (prospects.length > maxMessages) {
    prospects = prospects.slice(0, maxMessages);
  }

  console.log(`\n=== WhatsApp Outreach Session ===`);
  console.log(`Prospects: ${prospects.length}${skipped ? ` (${skipped} already sent)` : ""}`);
  console.log(`Max this session: ${maxMessages}`);
  console.log(`Delay: ${config.minDelay / 1000}-${config.maxDelay / 1000}s between messages`);
  console.log(`Break: ${config.breakDuration / 1000}s pause every ${config.breakAfter} messages\n`);

  let sent = 0;
  let failed = 0;

  for (let i = 0; i < prospects.length; i++) {
    const p = prospects[i];
    const phone = formatPhone(p.phone);

    console.log(`--- [${i + 1}/${prospects.length}] ${p.name} (${phone}) ---`);

    const status = await sendMessage(page, phone, p.message, p.name);

    // Log result
    logSend(phone, p.company || p.name, p.name, status);

    if (status === "sent") {
      sent++;
    } else {
      failed++;
      console.log(`  Status: ${status}`);
    }

    // Check if we should take a break
    if ((i + 1) % config.breakAfter === 0 && i < prospects.length - 1) {
      const breakTime = config.breakDuration + randomBetween(0, 30000);
      console.log(`\n  Taking a ${Math.round(breakTime / 1000)}s break...\n`);
      await delay(breakTime);
    } else if (i < prospects.length - 1) {
      // Regular delay between messages
      const waitTime = randomBetween(config.minDelay, config.maxDelay);
      console.log(`  Waiting ${Math.round(waitTime / 1000)}s...\n`);
      await delay(waitTime);
    }

    // Safety check: look for any restriction banners
    try {
      const restrictionBanner = await page.$('div[class*="restricted"], div[class*="banned"]');
      if (restrictionBanner) {
        console.error("\n  ALERT: Possible account restriction detected!");
        console.error("  Stopping immediately for safety.\n");
        break;
      }
    } catch {
      // Continue
    }
  }

  console.log(`\n=== Session Complete ===`);
  console.log(`Sent: ${sent}, Failed: ${failed}`);
  console.log(`Log: ${LOG_PATH}`);

  // Close browser
  await delay(3000);
  await browser.close();
}

main().catch((err) => {
  console.error("Fatal error:", err.message);
  process.exit(1);
});
