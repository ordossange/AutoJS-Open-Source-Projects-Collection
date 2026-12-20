# AutoJSON Scripts

Practical scripts for error archiving and time-travel debugging with VS Code + Claude Code.

## ⭐ NEW: Simple Time-Travel for Beginners

### `time_travel.py` (Easiest way!)

**Ultra-simple time-travel debugging with one command.**

**Usage:**
```bash
# Compare with 1 hour ago (most common)
python scripts/time_travel.py last-hour

# Compare with yesterday
python scripts/time_travel.py last-day

# Show status
python scripts/time_travel.py status

# List all snapshots
python scripts/time_travel.py list
```

**Features:**
- ✅ Automatic snapshots (no manual work!)
- ✅ Simple one-word commands
- ✅ Beautiful output with emojis
- ✅ Newbie-friendly
- ✅ Shows fixed/new/worse/better errors

**See:** [HOW_TO_OPERATE.md - Time-Travel Debugging](../HOW_TO_OPERATE.md#time-travel-debugging) for complete beginner's guide.

---

## 🔒 Security Scripts

### `scan_git_history.py`
Scan git repository history for accidentally committed sensitive files and secrets.

**Usage:**
```bash
# Quick scan with summary
python scripts/scan_git_history.py

# Verbose output with detailed progress
python scripts/scan_git_history.py --verbose

# Save report to file
python scripts/scan_git_history.py --output security_report.txt
```

**What it detects:**
- 🔑 API keys, tokens, passwords
- 🗄️ Database connection strings
- 🔐 Private keys and certificates
- 📄 Sensitive file extensions (.env, .key, .pem, etc.)
- ⚠️ Files with suspicious patterns (secret, credential, etc.)

**When to use:**
- Before open-sourcing your project
- Regular security audits
- After accidentally committing sensitive data
- When onboarding new contributors

**Output:**
- Detailed report with findings by type
- Commit information (hash, author, date)
- Context and line numbers for secrets
- Recommendations for remediation

**See:** [SECURITY.md](../SECURITY.md) for complete security policy and best practices.

---

## Advanced Scripts

### `archive_errors.py`
Archive current error state for time-travel debugging.

**Usage:**
```bash
python scripts/archive_errors.py
```

**Output:**
- Creates `.autojson_history/YYYY-MM-DD.json` with snapshot of current errors
- Prints summary of archived errors

**When to use:**
- End of each day
- Before starting a PR
- Before deploying code
- When tracking a persistent bug

---

### `compare_errors.py`
Compare two error archives to see what changed.

**Usage:**
```bash
# Compare yesterday vs today
python scripts/compare_errors.py .autojson_history/2025-12-10.json .autojson_debug_context.json

# Compare two archived dates
python scripts/compare_errors.py .autojson_history/2025-12-08.json .autojson_history/2025-12-10.json
```

**Output:**
- ✅ Fixed errors
- ❌ New errors
- ⚠️ Worsening errors (increased count)
- 📉 Improving errors (decreased count)

**When to use:**
- After completing a PR
- After deploying code
- Daily error review
- Regression detection

---

### `cleanup_old_archives.py`
Remove archives older than 30 days to save disk space.

**Usage:**
```bash
python scripts/cleanup_old_archives.py
```

**When to use:**
- Monthly cleanup
- When disk space is low

---

### `export_for_claude.py`
Export errors in Claude-friendly markdown format.

**Usage:**
```bash
python scripts/export_for_claude.py
```

**Output:**
- Creates `autojson_report.md` with formatted error list
- Groups by crash-level and API failures
- Sorted by impact score

**Then tell Claude:**
```
Read autojson_report.md and fix the top 3 crash-level errors
```

---

## Quick Start

1. **Setup** (one-time):
```bash
mkdir -p .autojson_history
echo ".autojson_history/" >> .gitignore
```

2. **Daily workflow**:
```bash
# Morning: Archive yesterday's state
python scripts/archive_errors.py

# Work on code...

# Evening: Compare to see what changed
python scripts/compare_errors.py .autojson_history/2025-12-10.json .autojson_debug_context.json
```

3. **Ask Claude to analyze**:
```
Run: python scripts/compare_errors.py .autojson_history/2025-12-10.json .autojson_debug_context.json

Then read both files and tell me:
1. Which fixed errors were highest impact?
2. Are new errors related to fixed ones?
3. Should I investigate or revert?
```

## See Also

- **[HOW_TO_OPERATE.md](../HOW_TO_OPERATE.md#time-travel-debugging)** - Complete operational guide with time-travel debugging section
- **[VSCODE_CLAUDE_SETUP.md](../VSCODE_CLAUDE_SETUP.md)** - Advanced VS Code integration and Claude workflows
