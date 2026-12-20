#!/usr/bin/env node
/**
 * pipeline.js
 * Master orchestrator for Studio10n cold outreach.
 * Runs the full pipeline end-to-end, logs every step to pipeline-log.txt.
 *
 * Steps:
 *   1. Discovery   -  find-social-prospects.js (default) OR curate-prospects.js
 *                   (auto-detected: uses Places if ~/Downloads/hitlist/ has CSVs)
 *   2. Emails      -  scrape-emails.js
 *   3. Build       -  build-prospects.js
 *   4. Send        -  send.js --send --batch 20  (capped at 20/day)
 *   5. Followups   -  followup.js --send
 *
 * Usage:
 *   node outreach/pipeline.js                  -- auto-detect source, full send
 *   node outreach/pipeline.js --dry-run        -- no emails sent, preview only
 *   node outreach/pipeline.js --social         -- force social discovery source
 *   node outreach/pipeline.js --places         -- force Google Places source
 *   node outreach/pipeline.js --skip-discovery -- skip step 1 (use existing prospects-raw.csv)
 *   node outreach/pipeline.js --batch 10       -- override daily send cap
 */

const { spawnSync, spawn } = require("child_process");
const fs   = require("fs");
const path = require("path");
const os   = require("os");

// ─── Resolve Node binary (safe for when spawned from Electron) ───────────────
function resolveNode() {
  const HOME = os.homedir();
  const candidates = [
    '/usr/local/Cellar/node/24.9.0/bin/node',
    '/usr/local/bin/node',
    '/opt/homebrew/bin/node',
    '/opt/homebrew/opt/node/bin/node',
    ...(() => {
      try {
        const nvmDir = path.join(HOME, '.nvm', 'versions', 'node');
        if (!fs.existsSync(nvmDir)) return [];
        return fs.readdirSync(nvmDir).sort().reverse()
          .map(v => path.join(nvmDir, v, 'bin', 'node'));
      } catch { return []; }
    })(),
    path.join(HOME, '.volta', 'bin', 'node'),
  ];
  for (const p of candidates) {
    try { if (p && fs.existsSync(p)) return p; } catch {}
  }
  return process.execPath; // fallback (works when run from terminal)
}
const NODE_BIN = resolveNode();

// ─── Paths ────────────────────────────────────────────────────────────────────
const OUTREACH_DIR  = __dirname;
const LOG_FILE      = path.join(OUTREACH_DIR, "pipeline-log.txt");
const PROSPECTS_RAW = path.join(OUTREACH_DIR, "prospects-raw.csv");

// ─── CLI args ─────────────────────────────────────────────────────────────────
const args          = process.argv.slice(2);
const isDryRun      = args.includes("--dry-run");
const forceSocial   = args.includes("--social");
const forcePlaces   = args.includes("--places");
const skipDiscovery = args.includes("--skip-discovery");
const batchOverride = parseInt(args.find((a, i) => args[i - 1] === "--batch") || "20");

// ─── Logging ──────────────────────────────────────────────────────────────────
function log(msg) {
  const line = `[${new Date().toISOString()}] ${msg}`;
  console.log(line);
  fs.appendFileSync(LOG_FILE, line + "\n");
}

function logLine() {
  const sep = "─".repeat(60);
  console.log(sep);
  fs.appendFileSync(LOG_FILE, sep + "\n");
}

// ─── Run a single pipeline step (streaming output in real-time) ──────────────
function runStep(label, scriptPath, extraArgs = []) {
  log(`START: ${label}`);
  logLine();

  return new Promise((resolve) => {
    const child = spawn(NODE_BIN, [scriptPath, ...extraArgs], {
      stdio: ["ignore", "pipe", "pipe"],
    });

    // Stream stdout line by line to console + log file
    child.stdout.on("data", (chunk) => {
      process.stdout.write(chunk);
      fs.appendFileSync(LOG_FILE, chunk);
    });
    child.stderr.on("data", (chunk) => {
      process.stderr.write(chunk);
      fs.appendFileSync(LOG_FILE, chunk);
    });

    // Timeout after 30 mins (enrichment can take ~10 mins for 50 prospects)
    const timer = setTimeout(() => {
      child.kill("SIGTERM");
      log(`TIMEOUT: ${label} exceeded 30 minutes`);
      resolve(false);
    }, 30 * 60 * 1000);

    child.on("close", (code) => {
      clearTimeout(timer);
      const ok = code === 0;
      log(`END: ${label}  -  exit ${code}`);
      logLine();
      resolve(ok);
    });
  });
}

// ─── Detect prospect source ───────────────────────────────────────────────────
function loadEnv() {
  const envPath = path.join(OUTREACH_DIR, ".env.local");
  if (!fs.existsSync(envPath)) return;
  fs.readFileSync(envPath, "utf-8").split("\n").forEach((line) => {
    const t = line.trim();
    if (t && !t.startsWith("#")) {
      const [k, ...v] = t.split("=");
      process.env[k.trim()] = v.join("=").trim();
    }
  });
}

function detectSource() {
  if (forceSocial) return "social";
  if (forcePlaces) return "places";
  loadEnv();
  // Use live Places API if key is configured, otherwise fall back to social discovery
  if (process.env.GOOGLE_PLACES_API_KEY) return "places";
  return "social";
}

// ─── Count CSV rows (excluding header) ───────────────────────────────────────
function csvRowCount(filePath) {
  if (!fs.existsSync(filePath)) return 0;
  return fs.readFileSync(filePath, "utf-8").split("\n").filter(Boolean).length - 1;
}

// ─── Main ─────────────────────────────────────────────────────────────────────
async function main() {
  const source = detectSource();
  const runId  = new Date().toISOString().replace(/[:.]/g, "-");

  log("=== Studio10n Outreach Pipeline ===");
  log(`Run ID:  ${runId}`);
  log(`Mode:    ${isDryRun ? "DRY RUN (no sends)" : "LIVE"}`);
  log(`Source:  ${source}`);
  log(`Batch:   ${batchOverride} emails/day`);
  log(`Node:    ${process.version}`);
  logLine();

  // ── Step 1: Discovery ─────────────────────────────────────────────────────
  if (!skipDiscovery) {
    const scriptName = source === "places" ? "curate-prospects.js" : "find-social-prospects.js";
    const step1Args  = (source === "social" && isDryRun) ? ["--dry-run"] : [];

    const ok = await runStep(`Step 1  -  Discovery (${scriptName})`,
      path.join(OUTREACH_DIR, scriptName), step1Args);

    if (!ok) {
      log("PIPELINE ABORTED: Step 1 failed.");
      process.exit(1);
    }

    const count = csvRowCount(PROSPECTS_RAW);
    log(`Step 1 OK  -  prospects-raw.csv has ${count} prospect(s).`);

    if (count === 0) {
      log("PIPELINE STOPPED: No prospects discovered. Nothing to do.");
      process.exit(0);
    }
  } else {
    log("Step 1 SKIPPED (--skip-discovery).");
    if (!fs.existsSync(PROSPECTS_RAW)) {
      log("PIPELINE ABORTED: prospects-raw.csv missing and --skip-discovery used.");
      process.exit(1);
    }
    log(`Step 1 SKIPPED  -  using existing prospects-raw.csv (${csvRowCount(PROSPECTS_RAW)} rows).`);
  }

  // ── Step 2: Social Research (brand intelligence per prospect) ─────────────
  const step2 = await runStep("Step 2  -  Social Research (social-research.js)",
    path.join(OUTREACH_DIR, "social-research.js"));

  if (!step2) {
    log("Step 2 WARNING: social-research.js failed. Continuing without social hooks.");
  } else {
    log("Step 2 OK  -  social hooks generated.");
  }

  // ── Step 3: Brave-powered contact enrichment ─────────────────────────────
  const step3a = await runStep("Step 3a  -  Contact Enrichment (brave-enrich.js)",
    path.join(OUTREACH_DIR, "brave-enrich.js"));

  if (!step3a) {
    log("PIPELINE ABORTED: Step 3a failed.");
    process.exit(1);
  }
  log("Step 3a OK.");

  // ── Step 3b: Website email scraping (replaces guessed emails with real) ─
  const step3b = await runStep("Step 3b  -  Website Email Scraping (scrape-emails.js)",
    path.join(OUTREACH_DIR, "scrape-emails.js"));

  if (!step3b) {
    log("Step 3b WARNING: scrape-emails.js failed. Continuing with enriched emails.");
  } else {
    log("Step 3b OK  -  real scraped emails merged.");
  }

  // ── Step 4: Build prospects ──────────────────────────────────────────────
  const step4 = await runStep("Step 4  -  Build Prospects (build-prospects.js)",
    path.join(OUTREACH_DIR, "build-prospects.js"));

  if (!step4) {
    log("PIPELINE ABORTED: Step 4 failed.");
    process.exit(1);
  }
  log("Step 4 OK.");

  // ── Step 5: Send emails ───────────────────────────────────────────────────
  const sendArgs = isDryRun
    ? ["--batch", String(batchOverride)]
    : ["--send", "--batch", String(batchOverride)];

  const step5 = await runStep(`Step 5  -  Send Emails (send.js ${sendArgs.join(" ")})`,
    path.join(OUTREACH_DIR, "send.js"), sendArgs);

  if (!step5) {
    log("Step 5 WARNING: send.js exited non-zero. Continuing to followups.");
  } else {
    log("Step 5 OK.");
  }

  // ── Step 6: Followups ─────────────────────────────────────────────────────
  const followupArgs = isDryRun ? [] : ["--send"];
  const step6 = await runStep(`Step 6  -  Followups (followup.js${isDryRun ? " [dry]" : " --send"})`,
    path.join(OUTREACH_DIR, "followup.js"), followupArgs);

  if (!step6) {
    log("Step 6 WARNING: followup.js exited non-zero. Check log.");
  } else {
    log("Step 6 OK.");
  }

  // ── Summary ───────────────────────────────────────────────────────────────
  log("=== PIPELINE COMPLETE ===");
  log(`Full log: ${LOG_FILE}`);
  log(`Monitor: tail -f ${LOG_FILE}`);
}

main().catch(err => {
  console.error("PIPELINE FATAL:", err.message);
  process.exit(1);
});
