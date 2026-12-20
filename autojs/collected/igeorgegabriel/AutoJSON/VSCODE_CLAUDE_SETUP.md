# AutoJSON: Ultimate Debugging with VS Code + Claude Code

**Your Setup:** VS Code + Claude Code  
**Goal:** Transform AutoJSON into your ultimate debugging tool  
**Approach:** Practical, immediate improvements without infrastructure expansion

---

## Quick Overview

This guide focuses on **3 high-impact improvements** you can implement yourself using VS Code and Claude Code, without team expansion or complex infrastructure:

1. **Error Archiving & Time-Travel Debugging** (30 minutes setup)
2. **Smart VS Code Integration** (1 hour setup)
3. **Enhanced Claude Code Workflows** (ongoing optimization)

---

## 1. Error Archiving & Time-Travel Debugging

### What It Is

**Error Archiving** creates automatic snapshots of your error context over time, allowing you to:
- Compare errors "before PR" vs "after PR"
- Track which errors were fixed
- See if errors are getting worse (increasing frequency)
- Detect regressions (fixed errors coming back)

**Time-Travel Debugging** lets you go back to any point in time and see what errors existed then.

### Why It's Powerful

**Scenario:** You just merged a PR. Did it introduce new errors? Fix old ones? Make things worse?

**Without Archiving:**
```
You: "Claude, did my PR introduce any new errors?"
Claude: "I can only see current errors in .autojson_debug_context.json. 
        I don't know what existed before."
```

**With Archiving:**
```
You: "Claude, compare .autojson_history/2025-12-10.json vs today. 
      What changed?"
Claude: "✅ Fixed: 3 errors (TypeError in Dashboard)
        ❌ New: 1 error (Null reference in Login)
        ⚠️ Worse: 1 error (API timeout count: 2 → 8)
        
        Recommendation: Investigate the Login error and API timeout spike."
```

### Implementation (30 Minutes)

#### Step 1: Create Archive Directory

```bash
cd /home/runner/work/AutoJSON/AutoJSON
mkdir -p .autojson_history
echo ".autojson_history/" >> .gitignore  # Don't commit history to git
```

#### Step 2: Add Archiving Script

Create `scripts/archive_errors.py`:

```python
#!/usr/bin/env python3
"""Archive AutoJSON debug context for time-travel debugging."""

import json
import shutil
from pathlib import Path
from datetime import datetime

def archive_errors():
    """Archive current error state with timestamp."""
    # Paths
    current_context = Path(".autojson_debug_context.json")
    history_dir = Path(".autojson_history")
    
    # Create history directory if needed
    history_dir.mkdir(exist_ok=True)
    
    # Check if current context exists
    if not current_context.exists():
        print("No .autojson_debug_context.json found. Nothing to archive.")
        return
    
    # Generate archive filename with date
    today = datetime.now().strftime("%Y-%m-%d")
    archive_path = history_dir / f"{today}.json"
    
    # Copy current context to archive
    shutil.copy2(current_context, archive_path)
    
    # Load and print summary
    with open(current_context, 'r') as f:
        data = json.load(f)
    
    fe_count = len(data.get('frontend_errors', []))
    be_count = len(data.get('backend_errors', []))
    total = fe_count + be_count
    
    print(f"✅ Archived {total} errors to {archive_path}")
    print(f"   - Frontend: {fe_count}")
    print(f"   - Backend: {be_count}")

if __name__ == "__main__":
    archive_errors()
```

Make it executable:
```bash
chmod +x scripts/archive_errors.py
```

#### Step 3: Add Comparison Script

Create `scripts/compare_errors.py`:

```python
#!/usr/bin/env python3
"""Compare two error archives to see what changed."""

import json
import sys
from pathlib import Path
from datetime import datetime

def load_errors(file_path):
    """Load errors from archive file."""
    with open(file_path, 'r') as f:
        data = json.load(f)
    
    # Create lookup by error ID
    errors = {}
    for fe in data.get('frontend_errors', []):
        errors[fe['id']] = fe
    for be in data.get('backend_errors', []):
        errors[be['id']] = be
    
    return errors

def compare_archives(before_file, after_file):
    """Compare two error archives."""
    before = load_errors(before_file)
    after = load_errors(after_file)
    
    # Find differences
    before_ids = set(before.keys())
    after_ids = set(after.keys())
    
    fixed = before_ids - after_ids  # In before, not in after
    new = after_ids - before_ids     # In after, not in before
    persisting = before_ids & after_ids  # In both
    
    # Check for worsening errors (increased count)
    worse = []
    better = []
    for error_id in persisting:
        before_count = before[error_id]['count']
        after_count = after[error_id]['count']
        if after_count > before_count:
            worse.append((error_id, before[error_id], after[error_id]))
        elif after_count < before_count:
            better.append((error_id, before[error_id], after[error_id]))
    
    # Print report
    print(f"\n📊 Error Comparison Report")
    print(f"   Before: {before_file}")
    print(f"   After:  {after_file}")
    print(f"\n{'='*60}")
    
    if fixed:
        print(f"\n✅ FIXED ERRORS ({len(fixed)}):")
        for error_id in fixed:
            error = before[error_id]
            print(f"   - {error['message'][:60]}...")
            print(f"     ({error.get('primary_file', 'unknown')}:{error.get('approx_line', '?')})")
    
    if new:
        print(f"\n❌ NEW ERRORS ({len(new)}):")
        for error_id in new:
            error = after[error_id]
            print(f"   - {error['message'][:60]}...")
            print(f"     ({error.get('primary_file', 'unknown')}:{error.get('approx_line', '?')})")
            print(f"     Impact: {error.get('impact_score', 0)}, Category: {error.get('category', 'unknown')}")
    
    if worse:
        print(f"\n⚠️  WORSENING ERRORS ({len(worse)}):")
        for error_id, before_e, after_e in worse:
            print(f"   - {after_e['message'][:60]}...")
            print(f"     Count: {before_e['count']} → {after_e['count']} (+{after_e['count'] - before_e['count']})")
    
    if better:
        print(f"\n📉 IMPROVING ERRORS ({len(better)}):")
        for error_id, before_e, after_e in better:
            print(f"   - {after_e['message'][:60]}...")
            print(f"     Count: {before_e['count']} → {after_e['count']} (-{before_e['count'] - after_e['count']})")
    
    if persisting and not worse and not better:
        print(f"\n➡️  UNCHANGED ERRORS ({len(persisting)}):")
        print(f"   All persisting errors have same frequency")
    
    print(f"\n{'='*60}")
    print(f"Summary:")
    print(f"  Fixed: {len(fixed)}, New: {len(new)}, Worse: {len(worse)}, Better: {len(better)}")
    
    # Return stats for programmatic use
    return {
        'fixed': len(fixed),
        'new': len(new),
        'worse': len(worse),
        'better': len(better),
        'total_before': len(before),
        'total_after': len(after)
    }

if __name__ == "__main__":
    if len(sys.argv) != 3:
        print("Usage: python compare_errors.py <before.json> <after.json>")
        print("\nExamples:")
        print("  # Compare yesterday vs today")
        print("  python compare_errors.py .autojson_history/2025-12-10.json .autojson_debug_context.json")
        print("\n  # Compare two archived dates")
        print("  python compare_errors.py .autojson_history/2025-12-08.json .autojson_history/2025-12-10.json")
        sys.exit(1)
    
    before = Path(sys.argv[1])
    after = Path(sys.argv[2])
    
    if not before.exists():
        print(f"Error: {before} not found")
        sys.exit(1)
    
    if not after.exists():
        print(f"Error: {after} not found")
        sys.exit(1)
    
    compare_archives(before, after)
```

Make it executable:
```bash
chmod +x scripts/compare_errors.py
```

### Usage Examples

#### Daily Archive (Run at end of day)
```bash
python scripts/archive_errors.py
```

#### Before/After PR Comparison
```bash
# Before starting work on PR
python scripts/archive_errors.py  # Creates today's archive

# ... work on PR, fix bugs ...

# After completing PR
python scripts/compare_errors.py .autojson_history/2025-12-10.json .autojson_debug_context.json
```

#### Ask Claude to Analyze
```
You: "Run: python scripts/compare_errors.py .autojson_history/2025-12-10.json .autojson_debug_context.json
      
      Then read both files and tell me:
      1. Which fixed errors had the highest impact_score?
      2. Are any new errors related to the fixed ones?
      3. Should I revert my changes?"

Claude: *Analyzes both files and provides detailed comparison*
```

### VS Code Integration

Add to `.vscode/tasks.json`:

```json
{
  "version": "2.0.0",
  "tasks": [
    {
      "label": "AutoJSON: Archive Errors",
      "type": "shell",
      "command": "python",
      "args": ["scripts/archive_errors.py"],
      "problemMatcher": [],
      "group": {
        "kind": "build",
        "isDefault": false
      },
      "presentation": {
        "echo": true,
        "reveal": "always",
        "focus": false,
        "panel": "shared"
      }
    },
    {
      "label": "AutoJSON: Compare with Yesterday",
      "type": "shell",
      "command": "python",
      "args": [
        "scripts/compare_errors.py",
        ".autojson_history/$(date -d yesterday +%Y-%m-%d).json",
        ".autojson_debug_context.json"
      ],
      "problemMatcher": [],
      "group": "build",
      "presentation": {
        "echo": true,
        "reveal": "always",
        "focus": false,
        "panel": "shared"
      }
    }
  ]
}
```

**Usage in VS Code:**
1. Press `Ctrl+Shift+P` (or `Cmd+Shift+P` on Mac)
2. Type "Tasks: Run Task"
3. Select "AutoJSON: Archive Errors" or "AutoJSON: Compare with Yesterday"

---

## 2. Smart VS Code Integration

### Quick Access to Error Files

Add to `.vscode/settings.json`:

```json
{
  "files.associations": {
    ".autojson_debug_context.json": "json",
    ".autojson_history/*.json": "json"
  },
  
  "files.watcherExclude": {
    "**/.autojson_history/**": true
  },
  
  "search.exclude": {
    "**/.autojson_history": true
  }
}
```

### Keyboard Shortcuts

Add to `.vscode/keybindings.json`:

```json
[
  {
    "key": "ctrl+alt+e",
    "command": "workbench.action.quickOpen",
    "args": ".autojson_debug_context.json"
  }
]
```

Now press `Ctrl+Alt+E` to instantly open AutoJSON debug context.

### Code Snippets for Claude Prompts

Create `.vscode/autojson.code-snippets`:

```json
{
  "Ask Claude to Fix Top Errors": {
    "prefix": "claude-fix-top",
    "body": [
      "Read .autojson_debug_context.json and fix the top 3 errors by impact_score.",
      "",
      "For each error:",
      "1. Navigate to {primary_file}:{approx_line}",
      "2. Show the problematic code",
      "3. Explain what's wrong",
      "4. Propose and apply a minimal fix"
    ],
    "description": "Ask Claude to fix top errors"
  },
  
  "Ask Claude to Compare Errors": {
    "prefix": "claude-compare",
    "body": [
      "Run: python scripts/compare_errors.py .autojson_history/${1:YYYY-MM-DD}.json .autojson_debug_context.json",
      "",
      "Then analyze:",
      "1. Which fixed errors were highest impact?",
      "2. Are new errors related to fixed ones?",
      "3. Any concerning trends?",
      "4. Should I investigate or revert?"
    ],
    "description": "Ask Claude to compare error archives"
  },
  
  "Ask Claude to Focus on Crashes": {
    "prefix": "claude-crashes",
    "body": [
      "Read .autojson_debug_context.json and show me all errors with:",
      "- category = \"crash\"",
      "- impact_score >= 80",
      "",
      "Fix them in order, starting with highest impact_score."
    ],
    "description": "Ask Claude to fix crash-level errors"
  },
  
  "Ask Claude for Component Analysis": {
    "prefix": "claude-component",
    "body": [
      "Read .autojson_debug_context.json and:",
      "1. Group errors by primary_file",
      "2. Calculate total impact per component",
      "3. Identify which component needs most attention",
      "4. Propose a fix strategy"
    ],
    "description": "Ask Claude to analyze by component"
  }
}
```

**Usage:**
1. In VS Code, type `claude-fix-top` and press Tab
2. Snippet expands into full Claude prompt
3. Copy and paste to Claude Code
4. Claude reads the file and starts fixing

---

## 3. Enhanced Claude Code Workflows

### Workflow 1: Daily Error Review

**Morning Routine (5 minutes):**

```bash
# Terminal
cd your-project
python scripts/archive_errors.py  # Archive yesterday's state
```

**Claude Prompt:**
```
Run: python scripts/compare_errors.py .autojson_history/2025-12-10.json .autojson_debug_context.json

Read both files and tell me:
1. Did any new crash-level errors appear overnight?
2. Are any errors getting worse (increasing count)?
3. What should I prioritize today?
```

### Workflow 2: Pre-Commit Check

**Before committing:**

```bash
# Archive current state
python scripts/archive_errors.py
```

**Claude Prompt:**
```
Read .autojson_debug_context.json and check:
1. Are there any category="crash" errors?
2. Any errors with impact_score >= 90?
3. Any errors in files I just modified?

If yes, show me the errors and suggest if I should fix before committing.
```

### Workflow 3: PR Review Preparation

**After completing PR, before creating it:**

```bash
# Compare errors
python scripts/compare_errors.py .autojson_history/2025-12-10.json .autojson_debug_context.json
```

**Claude Prompt:**
```
I just completed a PR. Compare the errors:
- Before: .autojson_history/2025-12-10.json
- After: .autojson_debug_context.json

Tell me:
1. Did I introduce any new errors?
2. Did I fix any existing errors?
3. Did any error get worse (higher count)?
4. Is it safe to create the PR, or should I fix something first?

Be specific about file locations and error details.
```

### Workflow 4: Root Cause Investigation

**When you see multiple related errors:**

**Claude Prompt:**
```
Read .autojson_debug_context.json and analyze errors with primary_file containing "auth".

For these errors:
1. Group by likely root cause
2. Identify if one error might cause others
3. Determine which single fix would resolve the most errors
4. Show me the fix priority order

Then navigate to the highest-priority file and propose a fix.
```

### Workflow 5: Regression Detection

**After deploying or merging:**

**Claude Prompt:**
```
Compare three archives to detect regressions:
1. Last week: .autojson_history/2025-12-03.json
2. Yesterday: .autojson_history/2025-12-10.json  
3. Today: .autojson_debug_context.json

Identify:
1. Any errors that were fixed but came back (regression)
2. Any error trends (improving or worsening)
3. Root cause of regressions if detectable
```

---

## 4. Automation Scripts

### Auto-Archive on Git Commit

Add to `.git/hooks/post-commit`:

```bash
#!/bin/bash
# Auto-archive errors after each commit

# Only archive if debug context exists
if [ -f ".autojson_debug_context.json" ]; then
    python scripts/archive_errors.py
    echo "✅ AutoJSON: Errors archived"
fi
```

Make it executable:
```bash
chmod +x .git/hooks/post-commit
```

Now every commit automatically creates an archive snapshot!

### Weekly Cleanup Script

Create `scripts/cleanup_old_archives.py`:

```python
#!/usr/bin/env python3
"""Clean up old error archives (keep last 30 days)."""

from pathlib import Path
from datetime import datetime, timedelta

def cleanup_archives(keep_days=30):
    """Remove archives older than keep_days."""
    history_dir = Path(".autojson_history")
    
    if not history_dir.exists():
        print("No history directory found.")
        return
    
    cutoff_date = datetime.now() - timedelta(days=keep_days)
    removed = 0
    
    for archive in history_dir.glob("*.json"):
        # Extract date from filename (YYYY-MM-DD.json)
        try:
            date_str = archive.stem  # Remove .json
            file_date = datetime.strptime(date_str, "%Y-%m-%d")
            
            if file_date < cutoff_date:
                archive.unlink()
                removed += 1
                print(f"Removed old archive: {archive.name}")
        except ValueError:
            # Skip files that don't match date format
            pass
    
    print(f"\n✅ Cleanup complete: Removed {removed} archives older than {keep_days} days")

if __name__ == "__main__":
    cleanup_archives(keep_days=30)
```

Run monthly:
```bash
python scripts/cleanup_old_archives.py
```

---

## 5. Power User Tips

### Tip 1: Quick Error Counts

Add to your shell profile (`.bashrc` or `.zshrc`):

```bash
alias autojson-count='jq ".frontend_errors | length as \$fe | .backend_errors | length as \$be | \"Frontend: \(\$fe), Backend: \(\$be), Total: \(\$fe + \$be)\"" .autojson_debug_context.json'

alias autojson-crashes='jq ".frontend_errors + .backend_errors | map(select(.category == \"crash\")) | length" .autojson_debug_context.json'
```

Usage:
```bash
$ autojson-count
Frontend: 12, Backend: 8, Total: 20

$ autojson-crashes
3
```

### Tip 2: VS Code Status Bar

Add to `.vscode/settings.json`:

```json
{
  "statusBar.commands": [
    {
      "command": "workbench.action.tasks.runTask",
      "args": "AutoJSON: Archive Errors",
      "text": "$(archive) Archive Errors"
    }
  ]
}
```

### Tip 3: Claude-Friendly Error Export

Create `scripts/export_for_claude.py`:

```python
#!/usr/bin/env python3
"""Export errors in Claude-friendly markdown format."""

import json
from pathlib import Path

def export_errors():
    """Export errors as markdown."""
    context_file = Path(".autojson_debug_context.json")
    
    if not context_file.exists():
        print("No .autojson_debug_context.json found.")
        return
    
    with open(context_file, 'r') as f:
        data = json.load(f)
    
    # Combine all errors
    all_errors = data.get('frontend_errors', []) + data.get('backend_errors', [])
    
    # Sort by impact score
    all_errors.sort(key=lambda e: e.get('impact_score', 0), reverse=True)
    
    # Generate markdown
    md = "# AutoJSON Error Report\n\n"
    md += f"**Total Errors:** {len(all_errors)}\n\n"
    
    # Group by category
    crashes = [e for e in all_errors if e.get('category') == 'crash']
    failures = [e for e in all_errors if e.get('category') == 'api_failure']
    
    if crashes:
        md += f"## 🔥 Crash-Level Errors ({len(crashes)})\n\n"
        for error in crashes[:10]:  # Top 10
            md += f"### {error.get('message', 'Unknown')}\n"
            md += f"- **Impact:** {error.get('impact_score', 0)}/100\n"
            md += f"- **Location:** `{error.get('primary_file', 'unknown')}:{error.get('approx_line', '?')}`\n"
            md += f"- **Count:** {error.get('count', 1)} occurrences\n"
            md += f"- **Last seen:** {error.get('last_seen', 'unknown')}\n\n"
    
    if failures:
        md += f"## ⚠️ API Failures ({len(failures)})\n\n"
        for error in failures[:5]:  # Top 5
            md += f"### {error.get('message', 'Unknown')}\n"
            md += f"- **Impact:** {error.get('impact_score', 0)}/100\n"
            md += f"- **Location:** `{error.get('primary_file', 'unknown')}:{error.get('approx_line', '?')}`\n"
            md += f"- **Count:** {error.get('count', 1)} occurrences\n\n"
    
    # Write to file
    output = Path("autojson_report.md")
    output.write_text(md)
    
    print(f"✅ Exported {len(all_errors)} errors to {output}")
    print(f"\nNow you can tell Claude: 'Read autojson_report.md and fix the crashes'")

if __name__ == "__main__":
    export_errors()
```

Usage:
```bash
python scripts/export_for_claude.py
# Creates autojson_report.md

# Then tell Claude:
# "Read autojson_report.md and fix the top 3 crash-level errors"
```

---

## 6. Real-World Example: Complete Workflow

### Scenario: Monday Morning Debugging Session

**1. Archive Weekend State (30 seconds)**
```bash
python scripts/archive_errors.py
```

**2. Check What Changed Over Weekend (1 minute)**
```bash
python scripts/compare_errors.py .autojson_history/2025-12-08.json .autojson_debug_context.json
```

Output shows:
- ❌ 2 new errors
- ⚠️ 1 error got worse (count: 3 → 12)

**3. Ask Claude for Analysis (2 minutes)**
```
Claude, I have 2 new errors and 1 worsening error. Read .autojson_debug_context.json:

1. Show me the 2 new errors with highest impact_score
2. Show me the worsening error
3. Are they related?
4. Which should I fix first?
```

**4. Claude Responds:**
```
Based on .autojson_debug_context.json:

1. New Errors:
   - "TypeError: Cannot read property 'user' of undefined" 
     (src/components/Dashboard.tsx:42, impact: 85)
   - "API 500 error on /api/users"
     (app/routes/users.py:88, impact: 90)

2. Worsening Error:
   - "Network request failed"
     (src/utils/api.ts:15, count: 3 → 12, impact: 75)

3. Yes, they're related! The API 500 error is causing the frontend 
   TypeError (no user data returned) and the network failures.

4. Fix Priority: Fix the backend error first (users.py:88). 
   This will likely resolve all 3 issues.

Let me navigate to app/routes/users.py:88...
```

**5. Claude Fixes the Root Cause (5 minutes)**

Claude navigates, finds the issue, proposes fix, applies it.

**6. Test and Verify (2 minutes)**
```bash
# Run your app, test the affected feature
# Check if errors disappeared
```

**7. Archive the Fixed State**
```bash
python scripts/archive_errors.py
```

**8. Confirm with Claude**
```
Claude, compare .autojson_history/2025-12-11-morning.json 
vs .autojson_debug_context.json

Did the fix work?
```

**Total Time:** 10-12 minutes to identify, fix, and verify root cause of 3 related errors!

---

## 7. Getting Started Checklist

### Setup (One-time, 30 minutes)

- [ ] Create `.autojson_history` directory
- [ ] Add `.autojson_history/` to `.gitignore`
- [ ] Create `scripts/archive_errors.py`
- [ ] Create `scripts/compare_errors.py`
- [ ] Make scripts executable (`chmod +x`)
- [ ] Test: `python scripts/archive_errors.py`
- [ ] Add VS Code tasks (`.vscode/tasks.json`)
- [ ] Add VS Code snippets (`.vscode/autojson.code-snippets`)
- [ ] Optional: Add git post-commit hook

### Daily Usage

**Morning:**
```bash
python scripts/archive_errors.py
python scripts/compare_errors.py .autojson_history/yesterday.json .autojson_debug_context.json
# Ask Claude to analyze changes
```

**Before Commit:**
```
# Ask Claude: "Any crash-level errors I should fix before committing?"
```

**After PR:**
```bash
python scripts/compare_errors.py .autojson_history/before-pr.json .autojson_debug_context.json
# Ask Claude to analyze impact
```

---

## 8. Why This Setup is "Ultimate"

### For Your Solo Development + Claude Workflow:

✅ **Time-Travel Debugging** - See errors at any point in time  
✅ **Zero Infrastructure** - Just Python scripts, works offline  
✅ **VS Code Integrated** - One keypress to archive or compare  
✅ **Claude-Optimized** - Snippets and workflows designed for Claude Code  
✅ **Automated** - Git hooks archive automatically  
✅ **Lightweight** - No servers, databases, or external services  
✅ **Immediate Value** - Start using in 30 minutes  

### What You Get:

**Before:**
- Can only see current errors
- No way to track progress
- Can't compare before/after PR
- Manual analysis of relationships

**After:**
- Full error history
- Automated progress tracking
- Before/after comparison built-in
- Claude analyzes relationships automatically

---

## 9. Next Steps

1. **Start with error archiving** (simplest, highest value)
2. **Add VS Code tasks** (convenience)
3. **Create one Claude snippet** (productivity boost)
4. **Use for one week** and refine your workflow

This setup transforms AutoJSON from "error collector" to "time-traveling debugging assistant" without any infrastructure expansion!

---

## FAQ

**Q: Do I need to archive every day?**  
A: No. Archive when it matters: before/after PRs, before/after deploys, or when tracking a persistent bug.

**Q: How much disk space do archives use?**  
A: Minimal. Each archive is typically 10-50KB. 30 days = ~1MB. The cleanup script keeps this manageable.

**Q: Can I archive hourly instead of daily?**  
A: Yes! Just modify the filename in `archive_errors.py` to include time:
```python
timestamp = datetime.now().strftime("%Y-%m-%d_%H-%M")
archive_path = history_dir / f"{timestamp}.json"
```

**Q: What if I forget to archive before making changes?**  
A: If you have git commits, you can reconstruct history:
```bash
git show HEAD~1:.autojson_debug_context.json > .autojson_history/before-pr.json
```

**Q: Can Claude automatically compare without me running the script?**  
A: Yes! Just tell Claude:
```
Run: python scripts/compare_errors.py file1.json file2.json
Then read both files and analyze the output
```

Claude will execute the script and analyze the results.

---

**That's it!** You now have a practical, implementable path to make AutoJSON your ultimate debugging tool using just VS Code + Claude Code, with no infrastructure expansion needed.

**Next:** Try error archiving today. Archive now, work for a few hours, archive again, then ask Claude to compare. You'll immediately see the value! 🚀
