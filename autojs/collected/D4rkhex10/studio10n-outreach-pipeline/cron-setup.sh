#!/bin/bash
# cron-setup.sh
# Installs a daily cron job to run the outreach pipeline at 09:00 WAT (08:00 UTC).
# Runs Mon–Fri only. Safe to run multiple times (idempotent).
#
# Usage:  bash outreach/cron-setup.sh
# Remove: crontab -e  ->  delete the line ending with "# Studio10n Outreach Pipeline"

set -e

# ─── Resolve paths ────────────────────────────────────────────────────────────
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_DIR="$(cd "$SCRIPT_DIR/.." && pwd)"
PIPELINE_SCRIPT="$SCRIPT_DIR/pipeline.js"
LOG_FILE="$SCRIPT_DIR/pipeline-log.txt"

echo "=== Studio10n Cron Setup ==="
echo "Project:  $PROJECT_DIR"
echo "Pipeline: $PIPELINE_SCRIPT"
echo "Log:      $LOG_FILE"
echo ""

# ─── Find node binary (cron has minimal PATH) ────────────────────────────────
NODE_BIN="$(which node 2>/dev/null || echo "")"

# Try common install paths if not in PATH
if [ -z "$NODE_BIN" ]; then
  for TRY in /usr/local/bin/node /opt/homebrew/bin/node /usr/bin/node ~/.nvm/versions/node/*/bin/node; do
    if [ -x "$TRY" ]; then
      NODE_BIN="$TRY"
      break
    fi
  done
fi

if [ -z "$NODE_BIN" ]; then
  echo "ERROR: node not found. Install Node.js and try again."
  exit 1
fi

echo "Node.js:  $NODE_BIN ($(${NODE_BIN} --version))"
echo ""

# ─── Verify pipeline.js exists ────────────────────────────────────────────────
if [ ! -f "$PIPELINE_SCRIPT" ]; then
  echo "ERROR: pipeline.js not found at $PIPELINE_SCRIPT"
  exit 1
fi

# ─── Build cron entry ─────────────────────────────────────────────────────────
# 08:00 UTC = 09:00 WAT (Lagos, UTC+1), Mon–Fri only
CRON_MARKER="# Studio10n Outreach Pipeline"
CRON_SCHEDULE="0 8 * * 1-5"
CRON_CMD="cd $PROJECT_DIR && $NODE_BIN outreach/pipeline.js >> $LOG_FILE 2>&1"
CRON_ENTRY="$CRON_SCHEDULE $CRON_CMD $CRON_MARKER"

# ─── Install (idempotent) ─────────────────────────────────────────────────────
echo "Installing cron job..."
echo "  Schedule: Mon–Fri at 08:00 UTC = 09:00 WAT"
echo "  Command:  $CRON_CMD"
echo ""

# Read current crontab, strip any existing Studio10n entry, append new one
CURRENT="$(crontab -l 2>/dev/null || true)"
CLEANED="$(echo "$CURRENT" | grep -v "$CRON_MARKER" || true)"
NEW_CRONTAB="${CLEANED}
${CRON_ENTRY}"

echo "$NEW_CRONTAB" | crontab -

echo "✓ Cron job installed."
echo ""
echo "Verify:  crontab -l"
echo "Monitor: tail -f $LOG_FILE"
echo ""
echo "To test immediately (dry run, no emails sent):"
echo "  node $PIPELINE_SCRIPT --dry-run"
echo ""
echo "To remove cron:"
echo "  crontab -e  ->  delete the line ending with: $CRON_MARKER"
