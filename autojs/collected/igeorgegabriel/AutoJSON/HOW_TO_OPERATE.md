# AutoJSON - Complete Operation Guide

**A local error aggregation system for clean, fast, and effective debugging with LLMs**

---

## Table of Contents

1. [Quick Start](#quick-start)
2. [Installation](#installation)
3. [Configuration](#configuration)
4. [Running the System](#running-the-system)
5. [Stopping and Pausing Services](#stopping-and-pausing-services) ⭐ **NEW**
6. [Using the Dashboard](#using-the-dashboard)
7. [Time-Travel Debugging](#time-travel-debugging)
8. [Using with LLMs](#using-with-llms)
9. [Understanding the Features](#understanding-the-features)
10. [Customization](#customization)
11. [Troubleshooting](#troubleshooting)
12. [Advanced Usage](#advanced-usage)

---

## Quick Start

### Option 1: Dashboard Setup (Windows - Recommended)

**The easiest way to get started on Windows:**

```bash
# 1. Navigate to AutoJSON directory
cd path\to\AutoJSON  # Windows: use backslashes

# 2. Run one-click setup (first time only)
# Double-click: SETUP.bat
# This installs all dependencies and runs tests (~2-3 minutes)

# 3. Start the dashboard
# Double-click: START_DASHBOARD.bat
# Dashboard opens automatically at http://localhost:9001/dashboard

# 4. In the dashboard:
# - Add your project path
# - Click "Start Service"
# - Install Chrome extension (see below)
```

**That's it!** The dashboard provides a visual interface to manage AutoJSON.

### Option 2: Manual Setup (Cross-Platform)

```bash
# 1. Navigate to AutoJSON directory
cd /path/to/AutoJSON

# 2. Install dependencies
pip install -r requirements.txt

# 3. Start the aggregator
uvicorn autojson_core.main:app --reload --port 9000

# 4. Install Chrome extension (see Chrome Extension Setup below)

# 5. Check the debug context file
# File: .autojson_debug_context.json (created in your project root)
```

**That's it!** Errors from your frontend and backend are now being collected and sorted by impact.

---

## Installation

### Prerequisites

- Python 3.10 or higher
- Chrome browser (for frontend error collection)
- Your web application (frontend + backend)

### Installation Method 1: One-Click Setup (Windows)

**The easiest way - fully automated:**

1. **Run Setup Script**
   ```
   Double-click: SETUP.bat
   ```
   This automatically:
   - ✅ Checks Python installation
   - ✅ Creates virtual environment
   - ✅ Installs all dependencies (FastAPI, Uvicorn, Pydantic, psutil, etc.)
   - ✅ Runs all 87 tests to verify
   - ⏱️ Takes ~2-3 minutes

2. **Install Chrome Extension**
   - Open Chrome and go to `chrome://extensions/`
   - Enable "Developer mode" (toggle in top-right)
   - Click "Load unpacked"
   - Select the folder: `AutoJSON\chrome_extension_autojson`
   - The extension icon should appear in your toolbar

3. **Start Using AutoJSON**
   ```
   Double-click: START_DASHBOARD.bat
   ```
   Or for service only:
   ```
   Double-click: START_SERVICE.bat
   ```

**That's it!** AutoJSON is ready to use.

### Installation Method 2: Manual Setup (Cross-Platform)

**For Linux/Mac or manual control:**

#### Step 1: Install Python Dependencies

```bash
cd /path/to/AutoJSON
pip install -r requirements.txt
```

Or install individually:
```bash
pip install fastapi uvicorn pydantic httpx psutil
```

#### Step 2: Install Chrome Extension

1. Open Chrome and go to `chrome://extensions/`
2. Enable "Developer mode" (toggle in top-right)
3. Click "Load unpacked"
4. Select the folder: `AutoJSON/chrome_extension_autojson`
5. The extension icon should appear in your toolbar

#### Step 3: Verify Installation

```bash
# Run tests to ensure everything works
pytest tests/ -v

# Expected output: 87 passed
```

### Troubleshooting Installation

**SETUP.bat fails on Windows:**
- Ensure Python 3.10+ is installed: `python --version`
- Ensure Python is in PATH
- Run Command Prompt as Administrator

**Tests fail:**
- Check Python version: `python --version` (must be 3.10+)
- Reinstall dependencies: `pip install -r requirements.txt --force-reinstall`
- Check for conflicting packages

**Chrome extension not loading:**
- Verify you selected `chrome_extension_autojson` folder (not a file)
- Check for manifest.json in the folder
- Reload the extension in chrome://extensions/

---

## Configuration

### Filter Configuration

AutoJSON uses **noise filtering** to keep only relevant errors. Configuration is in `.autojson_filter_config.json`.

#### Default Configuration

Create this file in your **project root** (where you want `.autojson_debug_context.json`):

```json
{
  "frontend": {
    "domain_whitelist": ["localhost", "yourdomain.com"],
    "path_whitelist": ["/src/", "/app/"],
    "severity_threshold": "warning",
    "message_blacklist": [
      "ResizeObserver loop",
      "chrome-extension://"
    ]
  },
  "backend": {
    "status_code_threshold": 400,
    "endpoint_whitelist": ["/api/"],
    "endpoint_blacklist": ["/health", "/metrics"],
    "module_whitelist": ["app.", "src."],
    "message_blacklist": [
      "Client disconnected",
      "Connection reset"
    ]
  }
}
```

#### Customization Guide

**Frontend Filters:**
- `domain_whitelist`: Only capture errors from these domains
- `path_whitelist`: Only capture errors from files in these paths
- `severity_threshold`: Minimum severity (`"warning"`, `"error"`, `"critical"`)
- `message_blacklist`: Ignore errors containing these phrases

**Backend Filters:**
- `status_code_threshold`: Minimum HTTP status code (e.g., 400 = client errors and above)
- `endpoint_whitelist`: Only capture errors from these endpoints
- `endpoint_blacklist`: Ignore errors from these endpoints
- `module_whitelist`: Only capture errors from these Python modules
- `message_blacklist`: Ignore errors containing these phrases

**Example: Strict Production Filtering**
```json
{
  "frontend": {
    "domain_whitelist": ["myapp.com"],
    "path_whitelist": ["/src/"],
    "severity_threshold": "error",
    "message_blacklist": ["ResizeObserver", "chrome-extension", "Script error"]
  },
  "backend": {
    "status_code_threshold": 500,
    "endpoint_whitelist": ["/api/"],
    "endpoint_blacklist": ["/health", "/metrics", "/debug"],
    "module_whitelist": ["myapp."],
    "message_blacklist": ["Client disconnected", "Timeout", "Connection reset"]
  }
}
```

---

## Running the System

### Option 1: Using the Dashboard (Windows)

```bash
# Start with dashboard UI
Double-click: START_DASHBOARD.bat

# Or start service only (no dashboard UI)
Double-click: START_SERVICE.bat
```

**Dashboard Features:**
- Visual service control (Start/Stop/Restart)
- Real-time error statistics
- Project management (add/switch/remove projects)
- Quick actions (view debug context, edit config, run tests)
- System logs with color-coded messages

**Dashboard URLs:**
- Dashboard UI: http://localhost:9001/dashboard
- Dashboard API: http://localhost:9001
- AutoJSON Service: http://localhost:9000

### Option 2: Manual Start (Cross-Platform)

```bash
# Development mode (auto-reload on code changes)
uvicorn autojson_core.main:app --reload --port 9000

# Production mode
uvicorn autojson_core.main:app --port 9000 --log-level info
```

**Service endpoints:**
- Health check: http://localhost:9000/
- Frontend errors: http://localhost:9000/ingest/frontend (POST)
- Backend errors: http://localhost:9000/ingest/backend (POST)
- View context: http://localhost:9000/context (GET)
- Reload config: http://localhost:9000/reload-config (POST)

### Integrate Backend Error Reporting

#### Method 1: Automatic Integration (Recommended)

Use the built-in FastAPI integration for automatic error collection:

```python
from fastapi import FastAPI
from integrations.fastapi_autojson import attach_autojson

app = FastAPI()

# Attach AutoJSON - automatically captures all errors!
attach_autojson(app)

# That's it! All unhandled exceptions and 5xx errors are now reported

@app.get("/api/users/{user_id}")
async def get_user(user_id: int):
    # Any error here is automatically sent to AutoJSON
    user = db.get_user(user_id)  # If this raises, AutoJSON captures it
    return user
```

**Benefits:**
- ✅ Zero manual error reporting code
- ✅ Captures all unhandled exceptions
- ✅ Captures 5xx HTTP responses
- ✅ Automatic stack traces
- ✅ Fail-safe (won't crash your app if AutoJSON is down)

**Configuration:**
```python
# Custom aggregator URL and timeout
attach_autojson(
    app,
    aggregator_url="http://localhost:9000",  # Default
    timeout=1.0  # Request timeout in seconds
)
```

#### Method 2: Manual Error Reporting

For fine-grained control, manually report specific errors:

```python
from autojson_core.models import BackendErrorInput
import httpx
import traceback

async def report_error_to_autojson(error: Exception, endpoint: str, method: str, status_code: int):
    """Report backend error to AutoJSON aggregator."""
    try:
        error_data = BackendErrorInput(
            message=str(error),
            endpoint=endpoint,
            method=method,
            status_code=status_code,
            stack=traceback.format_exc(),
            severity="error"
        )

        async with httpx.AsyncClient() as client:
            await client.post(
                "http://localhost:9000/ingest/backend",
                json=error_data.model_dump(),
                timeout=1.0  # Don't block main app
            )
    except:
        pass  # Silent fail - don't crash app if AutoJSON is down
```

**Example usage:**
```python
from fastapi import FastAPI, HTTPException

app = FastAPI()

@app.get("/api/users/{user_id}")
async def get_user(user_id: int):
    try:
        user = db.get_user(user_id)
        return user
    except Exception as e:
        # Manually report to AutoJSON
        await report_error_to_autojson(
            error=e,
            endpoint=f"/api/users/{user_id}",
            method="GET",
            status_code=500
        )
        raise HTTPException(status_code=500, detail="Internal error")
```

**Use Method 2 when:**
- You need to report specific errors only
- You want custom error messages or metadata
- You're using a different framework (not FastAPI)

### Frontend Integration (Automatic via Chrome Extension)

The Chrome extension automatically captures:
- Uncaught JavaScript errors
- Promise rejections
- Console errors (error level)

No code changes needed in your frontend!

---

## Stopping and Pausing Services

### Quick Stop Methods

**Method 1: Dashboard (Recommended)**

The easiest way to stop or pause AutoJSON:

```
1. Open Dashboard: http://localhost:9001/dashboard
2. Click "Stop Service" button in Service Control Panel
3. Service stops gracefully in 1-2 seconds
4. (Optional) Close the dashboard browser tab
5. (Optional) Close the dashboard terminal/command prompt
```

**Benefits:**
- ✅ Graceful shutdown - no data loss
- ✅ Dashboard stays running for quick restart
- ✅ One-click operation
- ✅ Service status updates automatically

**Method 2: Windows Quick Stop**

If you started with `.bat` files:

```
1. Find the command prompt windows (usually 1-2 windows)
2. Press Ctrl+C in each window
3. Or simply close the windows (x button)
```

**Method 3: Command Line Stop**

If you started manually with `uvicorn`:

```bash
# In the terminal running uvicorn:
Ctrl+C (or Cmd+C on Mac)

# Or from another terminal:

# Windows:
netstat -ano | findstr :9000
taskkill /PID <PID> /F

# Linux/Mac:
lsof -ti:9000 | xargs kill -9
# Or:
pkill -f "uvicorn autojson_core.main:app"
```

### When to Stop vs Pause

**Stop Completely (End of Day):**
- You're done debugging for the day
- Shutting down your computer
- Need to free system resources
- Switching to different project

**Just Stop the Service (Pause During Work):**
- Taking a break but coming back soon
- Running other resource-intensive tasks
- Testing something unrelated
- Want to restart service with new config

**Keep Running (Recommended During Active Development):**
- Working on bugs throughout the day
- Minimal resource usage (10-20MB RAM)
- Instant error collection when needed
- Auto-restart handles service issues

### Best Practices

**Daily Development Workflow:**
```bash
# Morning: Start everything
START_DASHBOARD.bat (Windows) or dashboard startup

# During day: Keep running
# (Uses minimal resources, always ready)

# Lunch break: Optional - stop service via dashboard
Click "Stop Service" if you want

# After lunch: Quick restart
Click "Start Service" in dashboard (2 seconds)

# Evening: Stop everything
Click "Stop Service" → Close dashboard window
```

**Resource Usage When Running:**
- AutoJSON Service: ~10-15 MB RAM, <1% CPU
- Dashboard: ~8-10 MB RAM, <1% CPU
- Chrome Extension: ~2-5 MB RAM, <0.1% CPU

**Total Impact:** Negligible - safe to keep running all day!

### Auto-Restart Consideration

If you enabled Auto-Restart feature:

```
1. Stop service via dashboard "Stop Service" button
2. Auto-restart will NOT trigger (it only restarts on crashes)
3. To permanently disable auto-restart:
   - Click the Auto-Restart toggle to OFF
   - Then stop the service
```

### Stopping from Code/Scripts

You can also stop the service programmatically:

```python
import requests

# Stop the service via API
response = requests.post("http://localhost:9001/stop-service")
print(response.json())  # {"status": "stopped"}
```

### Emergency Stop

If services won't stop normally:

**Windows:**
```bash
# Kill all Python processes (NUCLEAR option - stops ALL Python!)
taskkill /F /IM python.exe

# Kill by port (safer)
netstat -ano | findstr :9000
taskkill /PID <PID> /F
netstat -ano | findstr :9001
taskkill /PID <PID> /F
```

**Linux/Mac:**
```bash
# Kill by port
lsof -ti:9000 | xargs kill -9
lsof -ti:9001 | xargs kill -9

# Or by process name
pkill -9 -f uvicorn
```

### Verifying Services are Stopped

**Check via Dashboard:**
- Service status shows "Not Running" (red indicator)
- Start button is enabled

**Check via Browser:**
- http://localhost:9000 - Should not connect
- http://localhost:9001 - Should not connect (if dashboard stopped)

**Check via Command Line:**

Windows:
```bash
netstat -ano | findstr :9000
netstat -ano | findstr :9001
# Empty output = services stopped
```

Linux/Mac:
```bash
lsof -i:9000
lsof -i:9001
# Empty output = services stopped
```

### Summary

**For most users:** Use the dashboard "Stop Service" button - it's the safest and easiest method!

**Quick Reference:**
- **Pause work:** Stop service via dashboard (keeps dashboard running)
- **End of day:** Stop service → Close dashboard → Close terminals
- **Emergency:** Ctrl+C in terminals or `taskkill`/`kill` commands
- **Verify:** Check dashboard status or test URLs don't connect

---

## Time-Travel Debugging

### Overview

**Time-Travel Debugging** lets you see your errors at any point in time - completely automatic! 

**Available in Two Ways:**
1. **🎨 Dashboard (Visual)** - One-click comparison in your browser (see [Using the Dashboard](#using-the-dashboard))
2. **⌨️ Command Line** - Quick commands for terminal users (detailed below)

**Key Benefits:**
- ✅ Compare errors "before PR" vs "after PR"
- ✅ Track which errors were fixed or introduced  
- ✅ Detect if errors are getting worse (increasing frequency)
- ✅ Find regressions (fixed errors coming back)
- ✅ **100% Automatic** - snapshots created transparently
- ✅ **Zero Configuration** - works immediately
- ✅ **Visual Interface** - Dashboard integration for easy viewing

### How It Works (Automatic!)

Every time AutoJSON saves errors, it automatically creates a **snapshot** (a copy of your errors at that moment). These snapshots are saved in `.autojson_history/` folder.

**You don't need to do anything - it just works! 🎉**

**Automatic Features:**
- Snapshots created on every error save
- Auto-cleanup after 7 days (prevents disk bloat)
- Auto-added to `.gitignore` (won't commit to git)
- Perfect sync with AutoJSON error collection

### Quick Commands (Command Line)

> **💡 Prefer Visual Interface?** Use the [Dashboard Time-Travel Feature](#5-time-travel-debugging-visual-interface--new) for one-click comparisons!

#### Check Status
```bash
python scripts/time_travel.py status
```

Shows how many snapshots you have and when the latest one was created.

**Example output:**
```
📊 Time-Travel Archives
   Total: 42 snapshots
   Latest: 2025-12-11 14:30:15
   Oldest: 2025-12-10 09:15:00
   Location: .autojson_history
```

#### Compare with 1 Hour Ago
```bash
python scripts/time_travel.py last-hour
```

Shows what changed in the last hour:
- ✅ Which errors got fixed
- ❌ Which new errors appeared
- ⚠️ Which errors got worse (happening more often)
- 📉 Which errors got better (happening less often)

**Example output:**
```
🕐 Comparing current errors with 1 hour ago...

Comparing:
  Before: 2025-12-11 13:30:00
  Now:    2025-12-11 14:30:00

✅ FIXED (2 errors resolved!):
   • TypeError: Cannot read property 'user' of undefined...
     at src/components/Dashboard.tsx:42

   • API 500 error on /api/users...
     at app/routes/users.py:88

❌ NEW (1 error appeared):
   • Null reference in Login component...
     at src/pages/Login.tsx:15
     Impact: 75/100, Category: api_failure

Summary: 2 fixed, 1 new, 0 worse, 0 better
```

#### Compare with Yesterday
```bash
python scripts/time_travel.py last-day
```

Shows what changed in the last 24 hours.

#### List All Snapshots
```bash
python scripts/time_travel.py list
```

Shows all your snapshots with timestamps and error counts.

### Real-World Usage Scenarios

#### Scenario 1: After Fixing a Bug

**You just fixed a bug. Did it work?**

```bash
# Fix the bug in your code
# Wait a minute for AutoJSON to capture new errors
python scripts/time_travel.py last-hour
```

**Look for:**
- ✅ Your bug should be in "FIXED" section
- ❌ Hopefully no "NEW" errors appeared
- If new errors appeared, they might be related to your fix!

#### Scenario 2: Before Committing Code

**Did I break anything?**

```bash
python scripts/time_travel.py last-hour
```

**If you see:**
- ✅ Only "FIXED" errors → Great! Commit your code
- ❌ New "crash" category errors → Fix before committing
- ⚠️ Errors getting "WORSE" → Investigate first

#### Scenario 3: Monday Morning Review

**What happened over the weekend?**

```bash
python scripts/time_travel.py last-day
```

**Check:**
- Did any new errors appear overnight?
- Did any fixed errors come back? (regression)
- Are errors getting worse?

### Using with Claude Code

#### Quick Check Before Asking Claude
```bash
python scripts/time_travel.py last-hour
```

Then tell Claude:
```
I just ran time-travel comparison. Here's what changed:
[paste output]

Can you analyze if the new errors are related to what I just fixed?
```

#### Deep Analysis
```
Claude, read .autojson_history/[latest-snapshot].json and compare it with .autojson_debug_context.json.

What's the biggest change? Should I be worried about any new errors?
```

### Advanced Scripts (Optional)

If you need more control, you can use the manual scripts:

#### Manual Archiving
```bash
python scripts/archive_errors.py
```
Creates a timestamped snapshot manually (though automatic snapshots already do this).

#### Manual Comparison
```bash
python scripts/compare_errors.py .autojson_history/2025-12-10.json .autojson_debug_context.json
```
Compare any two specific snapshot files.

#### Export for Claude
```bash
python scripts/export_for_claude.py
```
Creates `autojson_report.md` with formatted error list for easy Claude analysis.

#### Cleanup Old Archives
```bash
python scripts/cleanup_old_archives.py
```
Removes archives older than 30 days manually (automatic cleanup already handles 7 days).

### Efficiency & Performance

**Q: Won't snapshots use lots of disk space?**

**A:** No! Here's why:
- Each snapshot is ~10-50KB (very small)
- Old snapshots (7+ days) are automatically deleted
- 100 snapshots = only ~5MB (less than a small image!)

**Q: Does it slow down AutoJSON?**

**A:** No! Snapshots are created:
- Only when errors are actually saved (not constantly)
- In the background (doesn't block anything)
- Uses fast file copying (takes <5 milliseconds)

**Q: Do I need to configure anything?**

**A:** Nope! It's automatic:
- Starts working immediately when you use AutoJSON
- `.autojson_history/` folder auto-created
- Auto-added to `.gitignore` (won't commit to git)
- Auto-cleanup after 7 days

### Tips for Beginners

#### ✅ DO:
- Run `python scripts/time_travel.py last-hour` before committing
- Check time-travel after fixing bugs to confirm they're gone
- Use `last-day` for your Monday morning review

#### ❌ DON'T:
- Don't manually delete `.autojson_history/` folder (your snapshots!)
- Don't worry about disk space (old snapshots auto-delete after 7 days)
- Don't try to manually create snapshots (it's automatic!)

### Troubleshooting

#### "No snapshot from 1 hour ago found"

**This means:** You just started using AutoJSON, so there aren't snapshots yet.

**Solution:** Just wait! Snapshots are created automatically every time errors are saved. Come back in an hour and try again.

#### "No current error context found"

**This means:** AutoJSON hasn't saved any errors yet.

**Solution:** Make sure:
1. AutoJSON service is running
2. Your app is actually generating errors
3. Chrome extension is installed and enabled

---

## Using with LLMs

### Understanding the Output File

AutoJSON creates `.autojson_debug_context.json` in your project root:

```json
{
  "meta": {
    "environment": "local",
    "last_updated": "2025-12-11T10:30:00Z"
  },
  "frontend_errors": [
    {
      "id": "fe_abc123",
      "message": "TypeError: Cannot read property 'user' of undefined",
      "source": "/src/components/Dashboard.tsx",
      "line": 42,
      "column": 15,
      "url": "http://localhost:3000/dashboard",
      "severity": "error",
      "impact_score": 85,
      "category": "crash",
      "primary_file": "src/components/Dashboard.tsx",
      "approx_line": 42,
      "count": 3,
      "first_seen": "2025-12-11T10:00:00Z",
      "last_seen": "2025-12-11T10:29:00Z",
      "status": "active"
    }
  ],
  "backend_errors": [
    {
      "id": "be_xyz789",
      "message": "ValueError: Invalid user ID",
      "endpoint": "/api/users",
      "method": "GET",
      "status_code": 500,
      "stack": "Traceback...",
      "severity": "error",
      "impact_score": 90,
      "category": "crash",
      "primary_file": "app/routes/users.py",
      "approx_line": 88,
      "count": 5,
      "first_seen": "2025-12-11T09:00:00Z",
      "last_seen": "2025-12-11T10:29:00Z",
      "status": "active"
    }
  ],
  "noise_samples": []
}
```

### LLM Prompts for Debugging

#### 1. Fix Top Errors by Impact

```
Read .autojson_debug_context.json and fix the top 3 errors by impact_score.

For each error:
1. Navigate to {primary_file}:{approx_line}
2. Show me the problematic code
3. Explain what's wrong
4. Propose a minimal fix
5. Apply the fix using the Edit tool
```

#### 2. Focus on Critical Errors

```
Read .autojson_debug_context.json and show me all errors with:
- category = "crash"
- impact_score >= 80

Navigate to each error location and propose fixes, starting with the highest impact_score.
```

#### 3. Focus on Specific Component

```
Read .autojson_debug_context.json and filter for errors where:
- primary_file contains "auth" or "login"

Review these authentication-related errors and identify if there's a common root cause.
```

#### 4. Track Progress

```
I just deployed a fix. Read .autojson_debug_context.json and tell me:
1. How many errors remain?
2. Which errors disappeared (no longer in the file)?
3. What's the next highest priority error to fix?
```

#### 5. Security Review

```
Read .autojson_debug_context.json and identify any errors that might indicate:
- Security vulnerabilities
- Data leakage
- Authentication/authorization issues

Focus on errors from endpoints containing "auth", "admin", "payment", or "api/users".
```

---

## Using the Dashboard

### Dashboard Overview

AutoJSON includes a web-based dashboard for visual management of the error aggregation system. The dashboard is available on Windows via the `START_DASHBOARD.bat` script.

**Access:** http://localhost:9001/dashboard

### Dashboard Features

#### 1. Service Control Panel
- **▶ Start Service** - Launch the AutoJSON aggregator
- **⏹ Stop Service** - Stop the aggregator
- **🔄 Restart Service** - Fast restart using dedicated endpoint (1-2 seconds)
- **🌐 Open Browser** - View API documentation
- **Service Status** - Real-time status indicator (running/stopped)

**🔄 Auto-Restart Feature** ⭐ **NEW - Solves LLM Fix Workflow Problem**

The dashboard now includes automatic service restart - perfect for when LLM fixes require server restarts!

**The Problem:**
- LLM fixes bugs in your code
- LLM says "restart the server to apply changes"
- You manually restart → AutoJSON stops collecting errors
- You manually restart AutoJSON → breaks your workflow

**The Solution:**
- Enable auto-restart with one click (toggle switch)
- Service automatically restarts if it crashes or stops
- Zero manual intervention needed
- Errors continue to be collected without interruption
- Setting persists across dashboard restarts

**How to Use:**
1. In dashboard, find "🔄 Auto-Restart" section (under Service Control)
2. Toggle switch to **ON** (turns green ✅)
3. Status shows: "Enabled - Service will auto-restart if it crashes"
4. Now you can safely restart your backend for LLM fixes!

**Example Workflow with LLM:**
```
1. LLM: "Fixed the bug! Restart your server to apply changes."
2. You: Restart your backend server
3. AutoJSON: Automatically restarts within 5 seconds
4. You: Continue asking LLM questions - errors still collected!
```

**Benefits:**
- ✅ Never lose error collection during development
- ✅ LLM workflows no longer break
- ✅ Automatic recovery from crashes
- ✅ One-time setup (persists forever)
- ✅ Zero performance overhead

#### 2. Project Management
```
Add Multiple Projects:
1. Enter project name (e.g., "My Web App")
2. Enter project path (e.g., C:\projects\myapp)
3. Click "Add Project"
4. Switch between projects as needed
```

**Features:**
- Monitor multiple projects simultaneously
- Switch active project from dropdown
- Open project folder directly
- Remove projects from list
- Projects persist between sessions

#### 3. Real-Time Statistics
The dashboard displays live metrics:
- **Frontend Errors** - Total frontend errors collected
- **Backend Errors** - Total backend errors collected  
- **Critical Errors** - Errors with "crash" category
- **Active Projects** - Number of monitored projects

#### 4. Quick Actions
- **📄 View Debug Context** - Open `.autojson_debug_context.json` in default editor
- **⚙️ Edit Config** - Open `.autojson_filter_config.json` for customization
- **🧪 Run Tests** - Execute all 87 tests to verify system
- **📚 Documentation** - Quick links to guides

#### 5. Time-Travel Debugging (Visual Interface) ⭐ **NEW**

The dashboard now includes a **visual interface** for time-travel debugging - perfect for visual learners!

**Features:**
- **📊 Archive Status** - See how many snapshots you have
- **🔍 One-Click Comparison** - Compare errors visually
  - "Compare Last Hour" - See changes from 1 hour ago
  - "Compare Yesterday" - See changes from 24 hours ago
  - "List All Snapshots" - View all available snapshots
- **📋 Visual Results** - Beautiful formatted output showing:
  - ✅ Fixed errors (resolved)
  - ❌ New errors (appeared)
  - ⚠️ Worse errors (increasing frequency)
  - 📉 Better errors (decreasing frequency)
- **🔄 Auto-Refresh** - Status loads automatically on page load

**How to Use:**

1. **Check Archive Status:**
   - Dashboard loads status automatically
   - Click "🔄 Refresh Status" to update
   - Shows: Total snapshots, latest snapshot date, location

2. **Compare Errors Visually:**
   ```
   Click "Compare Last Hour" to see what changed in the last hour
   → Results appear in the comparison box below
   → Color-coded output: ✅ Fixed, ❌ New, ⚠️ Worse, 📉 Better
   ```

3. **Daily Comparison:**
   ```
   Click "Compare Yesterday" to see changes over 24 hours
   → Perfect for Monday morning reviews
   → See what happened over the weekend
   ```

4. **View All Snapshots:**
   ```
   Click "List All Snapshots" to see complete history
   → Shows dates, times, and error counts
   → Helps track long-term trends
   ```

**Example Workflow with Dashboard:**

```bash
Morning Routine (Visual):
1. Open dashboard (START_DASHBOARD.bat)
2. Dashboard automatically shows time-travel status
3. Click "Compare Yesterday"
4. See visual output with emojis and color coding
5. Read results: "2 fixed, 1 new, 0 worse"
6. Click "View Debug Context" to see current errors
7. Ask Claude to analyze the new error

Before Commit:
1. Click "Compare Last Hour" in dashboard
2. Visual check: Any new errors? Any worse errors?
3. Green = good to commit
4. Red = need to investigate first

Monday Morning:
1. Open dashboard
2. Click "Compare Yesterday"
3. See weekend changes visually
4. Review any regressions (fixed errors that came back)
```

**Benefits for Visual Learners:**
- ✅ No command line needed
- ✅ One-click operation
- ✅ Color-coded results
- ✅ Emoji indicators for quick scanning
- ✅ All in your browser
- ✅ Real-time updates

**Note:** Snapshots are created automatically by AutoJSON - no manual action needed! The dashboard just provides a visual interface to view and compare them.

#### 6. System Logs
Real-time activity monitoring:
- Color-coded messages (Info/Success/Error/Warning)
- Timestamps for all operations
- Service start/stop events
- Error collection notifications
- Clear logs button

### Dashboard Workflows

#### Daily Development with Dashboard
```bash
1. Morning: Double-click START_DASHBOARD.bat
2. Dashboard opens → Click "Start Service"
3. Develop normally - errors collected automatically
4. Check dashboard statistics periodically
5. Before commit: Review error counts
6. Ask LLM: "Read .autojson_debug_context.json and fix top 3 errors"
7. Evening: Stop service or close dashboard
```

#### Managing Multiple Projects
```bash
1. Open dashboard
2. Add Project: "Frontend" → C:\projects\frontend
3. Add Project: "Backend API" → C:\projects\backend
4. Add Project: "Mobile App" → C:\projects\mobile
5. Switch active project from dropdown
6. Each project gets its own .autojson_debug_context.json
```

### Dashboard Technical Details

**Ports:**
- Dashboard API: `9001`
- AutoJSON Service: `9000`

**Requirements:**
- Python 3.10+
- `psutil` package (auto-installed by Windows SETUP.bat or `pip install psutil`)
- Windows OS (for batch scripts; Linux/Mac use manual commands)
- Any modern web browser

**Files:**
- `dashboard/dashboard_api.py` - Dashboard backend (FastAPI)
- `dashboard/index.html` - Dashboard UI (HTML/CSS/JS)
- `START_DASHBOARD.bat` - Launch script

### Manual Dashboard Start

If you prefer not to use the batch script:

```bash
# Activate virtual environment
venv\Scripts\activate  # Windows
source venv/bin/activate  # Linux/Mac

# Start dashboard API
python -m uvicorn dashboard.dashboard_api:app --host localhost --port 9001

# Open browser
# Navigate to: http://localhost:9001/dashboard
```

**Note:** On Linux/Mac, you'll need to adapt the batch scripts or use manual commands.

### Dashboard vs Command Line

| Feature | Dashboard | Command Line |
|---------|-----------|--------------|
| Visual interface | ✅ Yes | ❌ No |
| Project management | ✅ Built-in | ⚠️ Manual |
| Service control | ✅ One-click | ⚠️ Commands |
| Real-time stats | ✅ Yes | ❌ No |
| Quick actions | ✅ Yes | ⚠️ Manual |
| System logs | ✅ Visual | ⚠️ Console |
| Windows one-click | ✅ Yes | ❌ No |
| Cross-platform | ⚠️ Needs adaptation | ✅ Yes |

**Recommendation:**
- **Windows users:** Use dashboard for easier management
- **Linux/Mac users:** Use command line (dashboard requires adaptation)
- **Advanced users:** Both work equally well

For complete dashboard documentation, see [DASHBOARD_GUIDE.md](DASHBOARD_GUIDE.md).

---

## Understanding the Features

### 1. Impact Scoring (0-100)

**How scores are calculated:**

```
Final Score = Base Score + Frequency Bonus + Critical Path Bonus
(clamped to 0-100)
```

**Backend Errors:**
- Base: 70 (5xx errors) or 40 (4xx errors)
- Frequency: +min(count × 5, 20)
- Critical path: +10 if endpoint contains `login`, `auth`, `checkout`, `payment`, `signup`, `register`

**Frontend Errors:**
- Base: 60 (TypeError/ReferenceError) or 40 (other)
- Frequency: +min(count × 5, 20)
- Critical path: +10 if source contains `auth`, `payment`, `checkout`, etc.

**Categories:**
- **crash** (80-100): Critical errors requiring immediate attention
- **api_failure** (60-79): Server errors affecting functionality
- **minor_ui** (40-59): UI glitches with low user impact
- **low_priority** (0-39): Informational or edge case errors

**Example:**
```
Backend error: /api/login, status 500, count 5
Base: 70 (5xx error)
Frequency: +20 (5 × 5, capped)
Critical: +10 ("/login" endpoint)
Total: 100 (capped)
Category: crash
```

### 2. File Anchors (LLM Navigation)

Every error includes stable navigation points:

- **`primary_file`**: Repo-relative path (e.g., `src/components/Button.tsx`)
- **`approx_line`**: Line number where error occurred (e.g., `42`)

**Frontend:** Extracted from `source` and `line` fields
**Backend:** Parsed from traceback, preferring deepest project code frame

**LLM Usage:**
```
Navigate to {primary_file}:{approx_line} and show me the code
```

### 3. Batching and Debouncing

**Performance optimization** to reduce disk I/O:

- **Time threshold**: Flush after 1 second (default)
- **Count threshold**: Flush after 20 updates (default)
- **Force flush**: On shutdown or `clear_errors()`

**Benefits:**
- 20x reduction in disk writes
- Same data safety (max 1 second or 20 errors delay)
- Configurable thresholds

**Configuration:**
Edit `autojson_core/store.py`:
```python
class ErrorStore:
    FLUSH_INTERVAL_SECONDS = 1.0   # Adjust time threshold
    FLUSH_COUNT_THRESHOLD = 20      # Adjust count threshold
```

### 4. Error Deduplication

Errors are deduplicated by signature:

**Frontend:** `hash(message + source + line)`
**Backend:** `hash(message + endpoint)`

**Result:** Same error increments `count` instead of creating duplicates

**Example:**
```
First error: TypeError at Button.tsx:42 → Creates entry, count=1
Same error again → Updates entry, count=2
Same error again → Updates entry, count=3
```

### 5. Atomic Writes

All writes use **temp file + rename** pattern:
1. Write to `.autojson_tmp_xyz.json`
2. Atomically rename to `.autojson_debug_context.json`
3. Never corrupts existing file, even on crash

---

## Customization

### Adjust Impact Scoring

Edit `autojson_core/utils.py`:

```python
def compute_impact_score(entry: dict, kind: Literal["frontend", "backend"]):
    # Custom base scores
    if kind == "backend":
        if status_code >= 500:
            score = 80  # Higher base for 5xx
        else:
            score = 30  # Lower base for 4xx

    # Custom frequency multiplier
    frequency_bonus = min(count * 10, 30)  # More weight to frequency

    # Custom critical keywords
    critical_keywords = ["checkout", "payment", "auth", "admin", "billing"]

    # ... rest of function
```

### Add Custom Project Patterns

For backend traceback parsing, edit `autojson_core/utils.py`:

```python
def extract_primary_file_and_line_from_traceback(stack: str):
    project_indicators = [
        "/app/", "\\app\\",
        "/src/", "\\src\\",
        "/mycompany/",  # Add your custom path
        "myapp.",        # Add your module name
        # ... more patterns
    ]
```

### Create Custom Filters

Add custom filter logic in `autojson_core/filters.py`:

```python
class ErrorFilter:
    def should_keep_frontend_error(self, error: FrontendErrorInput) -> bool:
        # ... existing filters ...

        # Custom: Ignore errors from test users
        if error.url and "test-user" in error.url:
            return False

        # Custom: Always keep payment errors
        if error.source and "payment" in error.source.lower():
            return True

        return True  # Keep by default
```

### Reload Configuration Without Restart

```bash
# Make changes to .autojson_filter_config.json
# Then reload:
curl -X POST http://localhost:9000/reload-config
```

---

## Troubleshooting

### Problem: No errors appearing in `.autojson_debug_context.json`

**Check:**
1. Is the aggregator running? `curl http://localhost:9000/`
2. Are errors being filtered? Check `noise_samples` in the JSON
3. Is the Chrome extension enabled? Check `chrome://extensions/`
4. Backend integration: Are errors being sent to `http://localhost:9000/ingest/backend`?

**Debug:**
```bash
# Check aggregator logs
uvicorn autojson_core.main:app --reload --port 9000 --log-level debug

# Send test error
curl -X POST http://localhost:9000/ingest/frontend \
  -H "Content-Type: application/json" \
  -d '{
    "message": "Test error",
    "source": "/src/test.js",
    "line": 1,
    "url": "http://localhost:3000",
    "severity": "error"
  }'
```

### Problem: File anchors are `null`

**Frontend errors:**
- Error source is cross-origin (e.g., `chrome-extension://`)
- Minified code without source maps
- Check `source` field is populated

**Backend errors:**
- Traceback doesn't contain project code patterns
- Add custom patterns in `extract_primary_file_and_line_from_traceback()`

### Problem: All errors have low impact scores

**Adjust scoring:**
- Lower `status_code_threshold` for backend
- Add more critical keywords
- Increase frequency multiplier
- See [Adjust Impact Scoring](#adjust-impact-scoring)

### Problem: Too many noise errors

**Tighten filters:**
```json
{
  "frontend": {
    "severity_threshold": "error",  // Ignore warnings
    "message_blacklist": [
      "ResizeObserver",
      "chrome-extension",
      "Script error",
      "Load failed"  // Add custom patterns
    ]
  },
  "backend": {
    "status_code_threshold": 500,  // Only 5xx errors
    "endpoint_blacklist": [
      "/health",
      "/metrics",
      "/static/",  // Add more patterns
      "/favicon.ico"
    ]
  }
}
```

### Problem: Aggregator crashes or won't start

**Check:**
```bash
# Python version (requires 3.10+)
python --version

# Dependencies installed
pip list | grep -E "fastapi|uvicorn|pydantic"

# Port not in use
netstat -an | grep 9000  # Windows: netstat -ano | findstr 9000

# Run tests
pytest tests/ -v
```

---

## Advanced Usage

### Running Tests

```bash
# All tests
pytest tests/ -v

# Specific test file
pytest tests/test_batching.py -v

# Specific test
pytest tests/test_impact_scoring.py::TestImpactScoring::test_backend_5xx_base_score -v

# With coverage
pytest tests/ --cov=autojson_core --cov-report=html
```

### Manual Error Injection (Testing)

```python
from autojson_core.store import ErrorStore
from autojson_core.models import FrontendErrorInput

store = ErrorStore()

# Add test error
error = FrontendErrorInput(
    message="Test error",
    source="/src/test.js",
    line=10,
    url="http://localhost:3000",
    severity="error"
)

store.add_frontend_error(error)
store.flush_if_needed(force=True)

# Check result
print(store.context.frontend_errors)
```

### Programmatic Access

```python
from autojson_core.store import ErrorStore
from pathlib import Path

# Load existing context
store = ErrorStore(Path(".autojson_debug_context.json"))

# Get all crash errors
crashes = [
    e for e in store.context.frontend_errors + store.context.backend_errors
    if e.category == "crash"
]

# Sort by impact
crashes.sort(key=lambda e: e.impact_score, reverse=True)

# Print top 5
for error in crashes[:5]:
    print(f"[{error.impact_score}] {error.message}")
    print(f"  → {error.primary_file}:{error.approx_line}")
```

### Export for External Tools

```python
import json
from autojson_core.store import ErrorStore

store = ErrorStore()

# Export to custom format
export_data = {
    "critical_errors": [
        {
            "message": e.message,
            "file": e.primary_file,
            "line": e.approx_line,
            "score": e.impact_score
        }
        for e in store.context.frontend_errors + store.context.backend_errors
        if e.impact_score >= 80
    ]
}

with open("critical_errors_report.json", "w") as f:
    json.dump(export_data, f, indent=2)
```

### Integration with CI/CD

```bash
#!/bin/bash
# ci_check_errors.sh

# Start AutoJSON aggregator
uvicorn autojson_core.main:app --port 9000 &
AGGREGATOR_PID=$!

# Run your tests (errors will be collected)
pytest your_tests/

# Stop aggregator
kill $AGGREGATOR_PID

# Check for critical errors
python - <<EOF
import json
with open(".autojson_debug_context.json") as f:
    context = json.load(f)

critical = [
    e for e in context["frontend_errors"] + context["backend_errors"]
    if e["category"] == "crash"
]

if critical:
    print(f"❌ Found {len(critical)} critical errors!")
    for e in critical[:5]:
        print(f"  - {e['message']} ({e['primary_file']}:{e['approx_line']})")
    exit(1)
else:
    print("✅ No critical errors found")
    exit(0)
EOF
```

---

## System Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                     Your Application                         │
│                                                              │
│  ┌──────────────┐                    ┌──────────────┐      │
│  │   Frontend   │                    │   Backend    │      │
│  │  (Browser)   │                    │   (FastAPI)  │      │
│  └──────┬───────┘                    └──────┬───────┘      │
│         │                                    │              │
│         │ Errors captured                    │ Errors sent  │
│         │ by Chrome ext                      │ via httpx    │
└─────────┼────────────────────────────────────┼──────────────┘
          │                                    │
          │                                    │
          ▼                                    ▼
   ┌────────────────────────────────────────────────┐
   │    AutoJSON Aggregator (localhost:9000)        │
   │                                                 │
   │  ┌──────────────────────────────────────────┐  │
   │  │  Filter Pipeline                         │  │
   │  │  - Domain whitelist                      │  │
   │  │  - Path whitelist                        │  │
   │  │  - Message blacklist                     │  │
   │  │  - Severity threshold                    │  │
   │  └──────────────────────────────────────────┘  │
   │                     │                           │
   │                     ▼                           │
   │  ┌──────────────────────────────────────────┐  │
   │  │  Error Store (Batching + Debouncing)     │  │
   │  │  - Deduplication                         │  │
   │  │  - Impact scoring                        │  │
   │  │  - File anchor extraction                │  │
   │  │  - In-memory buffer                      │  │
   │  └──────────────────────────────────────────┘  │
   │                     │                           │
   │                     ▼ (flush every 1s or 20 errors)
   │  ┌──────────────────────────────────────────┐  │
   │  │  Atomic Write to Disk                    │  │
   │  │  - Temp file + rename                    │  │
   │  └──────────────────────────────────────────┘  │
   └─────────────────────────────────────────────────┘
                        │
                        ▼
          .autojson_debug_context.json
          (Sorted by impact_score, descending)
                        │
                        ▼
          ┌────────────────────────┐
          │   LLM (Claude Code)    │
          │   - Read errors        │
          │   - Navigate to files  │
          │   - Propose fixes      │
          │   - Apply edits        │
          └────────────────────────┘
```

---

## File Structure

```
AutoJSON/
├── autojson_core/                   # Core error aggregation system
│   ├── __init__.py
│   ├── main.py                      # FastAPI app (aggregator service)
│   ├── models.py                    # Pydantic data models
│   ├── store.py                     # Error storage with batching
│   ├── filters.py                   # Noise filtering logic
│   ├── config.py                    # Configuration loader
│   └── utils.py                     # Scoring, normalization, parsing
│
├── dashboard/                       # Web-based dashboard (NEW!)
│   ├── dashboard_api.py             # Dashboard backend (FastAPI)
│   └── index.html                   # Dashboard UI (HTML/CSS/JS)
│
├── integrations/                    # Backend integration helpers (NEW!)
│   ├── __init__.py
│   └── fastapi_autojson.py          # One-line FastAPI integration
│
├── chrome_extension_autojson/       # Frontend error capture
│   ├── manifest.json                # Extension manifest (V3)
│   ├── background.js                # Error capture service worker
│   └── content_script.js            # Page-level error capture
│
├── tests/                           # Comprehensive test suite (87 tests)
│   ├── test_autojson_filters.py    # 18 filter tests
│   ├── test_autojson_store.py      # 15 store tests
│   ├── test_batching.py            # 11 batching tests
│   ├── test_file_anchors.py        # 23 file anchor tests
│   └── test_impact_scoring.py      # 20 impact scoring tests
│
├── SETUP.bat                        # One-click setup (Windows) (NEW!)
├── START_DASHBOARD.bat              # Start dashboard UI (Windows) (NEW!)
├── START_SERVICE.bat                # Start service only (Windows) (NEW!)
│
├── .autojson_filter_config.json    # Filter configuration
├── .autojson_debug_context.json    # Output (errors stored here)
├── .autojson_filters.json           # Legacy filter format
├── requirements.txt                 # Python dependencies
│
├── README.md                        # Project overview (GitHub landing page)
├── HOW_TO_OPERATE.md                # This file - Complete operation guide
├── DASHBOARD_GUIDE.md               # Dashboard-specific guide (NEW!)
├── IMPACT_SCORING_GUIDE.md          # Impact scoring details
├── IMPACT_SCORING_SUMMARY.md        # Implementation summary
├── FILE_ANCHORS_GUIDE.md            # File anchors details
├── FILE_ANCHORS_SUMMARY.md          # Implementation summary
└── BATCHING_SUMMARY.md              # Batching/debouncing details
```

---

## Common Workflows

### Daily Development Workflow

**With Dashboard (Windows):**
```bash
# Morning: Start dashboard
Double-click: START_DASHBOARD.bat
Click "Start Service" in dashboard

# Code as usual, errors are collected automatically
# Check dashboard statistics periodically

# Afternoon: Review errors
Click "View Debug Context" in dashboard
# Or ask LLM: "Read .autojson_debug_context.json and fix the top 3 errors"

# End of day: Stop service
Click "Stop Service" in dashboard or close window
```

**Command Line (All Platforms):**
```bash
# Morning: Start aggregator
uvicorn autojson_core.main:app --reload --port 9000

# Code as usual, errors are collected automatically

# Before lunch: Check for critical issues
cat .autojson_debug_context.json | jq '.frontend_errors[] | select(.category=="crash")'

# Afternoon: Ask LLM to fix top 3 errors
# "Read .autojson_debug_context.json and fix the top 3 errors"

# End of day: Clear old errors for fresh start tomorrow
curl -X DELETE http://localhost:9000/context  # (if you add this endpoint)
# Or manually delete .autojson_debug_context.json
```

### Bug Fix Sprint

```bash
# 1. Collect errors from production logs
python scripts/import_from_logs.py

# 2. Start aggregator
uvicorn autojson_core.main:app --port 9000

# 3. LLM: Analyze and prioritize
# "Read .autojson_debug_context.json. Group errors by component and identify the most impactful bugs."

# 4. LLM: Fix systematically
# "Fix all 'crash' category errors, starting with highest impact_score"

# 5. Verify fixes
# Re-run tests, check that errors disappeared from JSON
```

### Code Review Preparation

```bash
# Before creating PR, check for new errors
# "Read .autojson_debug_context.json. Show me errors that were added in the last hour."

# Compare before/after
cp .autojson_debug_context.json before.json
# Make changes
# LLM: "Compare before.json and .autojson_debug_context.json. Which errors were fixed? Which new errors appeared?"
```

---

## Performance Metrics

### Test Results

- **Total tests:** 87
- **Test execution time:** ~0.6 seconds
- **Coverage:** All core functionality

### Disk I/O Optimization

- **Before batching:** 100 errors = 100 writes (~2000ms)
- **After batching:** 100 errors = 5 writes (~100ms)
- **Improvement:** 20x reduction

### Memory Usage

- **Aggregator:** ~50-100 MB (FastAPI + Pydantic)
- **Chrome extension:** ~10-20 MB
- **In-memory buffer:** Negligible (< 1 MB for typical workloads)

---

## Security Considerations

### Data Privacy

- **All data stays local** - no external services
- `.autojson_debug_context.json` may contain sensitive info (error messages, stack traces)
- Add to `.gitignore`:
  ```
  .autojson_debug_context.json
  .autojson_filter_config.json  # If it contains sensitive domains
  ```

### Network Security

- Aggregator runs on `localhost:9000` only
- Chrome extension only sends to `localhost`
- No internet access required

### Secrets in Errors

Errors may accidentally contain:
- API keys in URLs
- User IDs or emails
- Database connection strings

**Mitigation:**
- Add to `message_blacklist` in config
- Review `.autojson_debug_context.json` before sharing
- Consider custom sanitization in `store.py`

---

## FAQ

### Q: Can I use this in production?

**A:** AutoJSON is designed for **development/staging**. For production:
- Use with VPN or internal network only
- Consider adding authentication
- Monitor disk usage (errors accumulate)
- Set up log rotation for `.autojson_debug_context.json`

### Q: How do I clear old errors?

**A:**
```python
from autojson_core.store import ErrorStore
store = ErrorStore()
store.clear_errors()
```

Or delete `.autojson_debug_context.json` manually.

### Q: Can I use this without Chrome extension?

**A:** Yes! Backend errors work independently. For frontend, you can:
- Manually send errors via JavaScript fetch
- Integrate with other error tracking libraries

### Q: Does this replace Sentry/Rollbar?

**A:** No, AutoJSON is complementary:
- **AutoJSON:** Local development, LLM integration, quick fixes
- **Sentry/Rollbar:** Production monitoring, alerting, team collaboration

### Q: Can I customize the output format?

**A:** The JSON schema is defined in `autojson_core/models.py`. You can:
- Add custom fields to `ErrorRecord`
- Create export scripts for other formats
- Use programmatic access to transform data

### Q: How do I handle multiple projects?

**A:**
- Option 1: Run aggregator on different ports (9000, 9001, etc.)
- Option 2: Use `project_id` field in error input
- Option 3: Use separate config files per project

---

## Getting Help

### Resources

1. **Documentation:**
   - [README.md](README.md) - Project overview and quick start
   - [DASHBOARD_GUIDE.md](DASHBOARD_GUIDE.md) - Dashboard-specific guide
   - [IMPACT_SCORING_GUIDE.md](IMPACT_SCORING_GUIDE.md) - Scoring details
   - [FILE_ANCHORS_GUIDE.md](FILE_ANCHORS_GUIDE.md) - Navigation details
   - [BATCHING_SUMMARY.md](BATCHING_SUMMARY.md) - Performance optimization

2. **Code Examples:**
   - `tests/` - Comprehensive test suite with examples
   - `test_impact_example.py` - Impact scoring demonstration
   - `integrations/fastapi_autojson.py` - Backend integration examples

3. **Source Code:**
   - `autojson_core/` - Core aggregation system
   - `dashboard/` - Dashboard implementation
   - `integrations/` - Backend integration helpers
   - All code is well-documented with docstrings

### Debug Mode

```bash
# Run with verbose logging
uvicorn autojson_core.main:app --reload --port 9000 --log-level debug

# Check what's being filtered
cat .autojson_debug_context.json | jq '.noise_samples'

# Test with minimal filtering
# Edit .autojson_filter_config.json to allow everything
```

---

## Summary

AutoJSON provides a **complete local error aggregation system** for clean, fast debugging with LLMs:

✅ **Automatic collection** (Chrome extension + backend integration)
✅ **Smart filtering** (configurable noise reduction)
✅ **Impact scoring** (0-100, automatic prioritization)
✅ **File anchors** (stable LLM navigation)
✅ **Batching** (20x performance improvement)
✅ **LLM-ready** (sorted, structured JSON output)
✅ **Web dashboard** (visual management and monitoring)
✅ **One-click setup** (Windows batch scripts)
✅ **Easy integration** (one-line FastAPI middleware)
✅ **Fully tested** (87 tests, all passing)

**Start using AutoJSON in 5 minutes:**

**Windows (Easiest):**
```bash
Double-click: SETUP.bat          # One-time setup
Double-click: START_DASHBOARD.bat # Start with dashboard
# Load Chrome extension
# Start debugging with LLMs!
```

**Cross-Platform:**
```bash
pip install -r requirements.txt
uvicorn autojson_core.main:app --reload --port 9000
# Load Chrome extension
# Start debugging with LLMs!
```

**Backend Integration (One Line):**
```python
from integrations.fastapi_autojson import attach_autojson
attach_autojson(app)  # Done! All errors auto-reported
```

---

**Built for developers who want clean debugging with AI assistance. Zero external dependencies, runs entirely on localhost.**
