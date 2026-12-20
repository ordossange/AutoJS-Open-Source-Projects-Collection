# Installation Guide - Claude Code Chrome Bridge

Complete installation guide for developers who want to use Chrome automation in their Claude Code projects.

## Quick Start (5 minutes)

```bash
# Option 1: Install from GitHub (currently)
git clone https://github.com/screamm/Claudia_for_Claude.git
cd Claudia_for_Claude/claude-code-chrome-bridge
npm install
npx playwright install chromium
npx claude-bridge

# Option 2: Install from NPM (when published)
npm install -g claude-code-chrome-bridge
npx claude-bridge
npx playwright install chromium
```

## System Requirements

### Required
- **Node.js**: 18.0.0 or higher ([Download](https://nodejs.org/))
- **npm**: 8.0.0 or higher (comes with Node.js)
- **Chrome/Chromium**: Latest version (for extension mode)

### Optional
- **Claude Desktop**: For MCP integration
- **Python 3.9+**: For Python client library (optional)

### Verify Requirements

```bash
node --version  # Should be v18.0.0 or higher
npm --version   # Should be 8.0.0 or higher
```

---

## Installation Methods

### Method 1: Global Installation (Recommended)

Best for using the tool across multiple projects.

```bash
# From GitHub (current)
git clone https://github.com/screamm/Claudia_for_Claude.git
cd Claudia_for_Claude/claude-code-chrome-bridge
npm install -g .

# Or from NPM (when published)
npm install -g claude-code-chrome-bridge

# Run setup wizard
claude-bridge

# Install Playwright browsers
npx playwright install chromium
```

**Commands available globally:**
- `claude-bridge` - Setup wizard
- `chrome-test <url>` - Test any URL instantly

**Usage from anywhere:**
```bash
cd /path/to/your/project
chrome-test http://localhost:3000 "Test my app"
```

---

### Method 2: Local Project Installation

Best for project-specific installation.

```bash
cd /path/to/your/project

# Install as dev dependency
npm install --save-dev claude-code-chrome-bridge

# Or from GitHub
npm install --save-dev github:screamm/Claudia_for_Claude#main:claude-code-chrome-bridge

# Run setup
npx claude-bridge

# Install Playwright
npx playwright install chromium
```

**Usage in project:**
```bash
# Add to package.json scripts:
{
  "scripts": {
    "test:browser": "chrome-test http://localhost:3000"
  }
}

# Run
npm run test:browser "Test description"
```

---

### Method 3: Direct Clone (Development)

Best for contributing or customizing.

```bash
git clone https://github.com/screamm/Claudia_for_Claude.git
cd Claudia_for_Claude/claude-code-chrome-bridge

# Install dependencies
npm install

# Install Playwright browsers
npx playwright install chromium

# Run setup
npm run setup

# Test directly
node cli-test-auto.js https://example.com "Test"
```

---

## Configuration

### Step 1: Run Setup Wizard

```bash
# If installed globally
claude-bridge

# If installed locally
npx claude-bridge

# Or directly
node bin/setup.js
```

The wizard will:
1. Check prerequisites
2. Generate MCP configuration
3. Show Chrome extension installation steps
4. Provide quick start commands

### Step 2: Configure Claude Desktop (For MCP Integration)

#### Find your Claude Desktop config file:

**Windows:**
```
%APPDATA%\Claude\claude_desktop_config.json
```

**macOS:**
```
~/Library/Application Support/Claude/claude_desktop_config.json
```

**Linux:**
```
~/.config/Claude/claude_desktop_config.json
```

#### Add MCP server configuration:

```json
{
  "mcpServers": {
    "chrome-bridge": {
      "command": "node",
      "args": ["/absolute/path/to/mcp-server/index.js"]
    }
  }
}
```

**The setup wizard shows the exact path to use!**

#### Restart Claude Desktop

Close and reopen Claude Desktop completely for changes to take effect.

---

### Step 3: Install Chrome Extension (Optional)

The Chrome Extension enables:
- Real browser automation (not headless)
- Testing in your actual Chrome profile
- Web UI dashboard for manual testing

**Installation Steps:**

1. **Get extension path:**
   ```bash
   # The setup wizard shows this path
   # Example: /path/to/claude-code-chrome-bridge/chrome-extension
   ```

2. **Open Chrome Extensions:**
   - Navigate to: `chrome://extensions/`
   - Or Menu → More Tools → Extensions

3. **Enable Developer Mode:**
   - Toggle switch in top-right corner

4. **Load Extension:**
   - Click "Load unpacked"
   - Select the `chrome-extension` directory
   - Extension appears with green checkmark

5. **Verify Connection:**
   - Click extension icon in toolbar
   - Popup should show: "Ansluten" (Connected) in green
   - If disconnected, click "Återanslut"

---

## Usage

### CLI Testing (Simplest - No Extension Needed)

```bash
# Test any URL
chrome-test https://example.com "Test description"

# Test local development server
chrome-test http://localhost:3000 "Test my app"

# Test with custom actions (via node)
node cli-test-auto.js https://myapp.com "Full test"
```

**What you get:**
- JavaScript errors with stack traces
- Console logs (all levels)
- Network requests (status codes, timing)
- Performance metrics (load time, resources)
- PASSED/FAILED status

### Claude Desktop Integration

After configuring MCP (Step 2):

```
In Claude Desktop conversation:

"Please test https://example.com and report any errors"

"Test my local app at http://localhost:3000"

"Check https://myapp.com for performance issues"
```

Claude will automatically:
1. Start the bridge server
2. Run the test via Playwright
3. Analyze results
4. Provide detailed report

### Python Client (Optional)

```python
import asyncio
from claude_code_client.bridge_client import ClaudeCodeBridge

async def test_my_app():
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    test_id = await bridge.start_test(
        url="http://localhost:3000",
        description="Test after deployment"
    )

    results = await bridge.wait_for_results(test_id)
    report = bridge.format_results(results)
    print(report)

    await bridge.disconnect()

asyncio.run(test_my_app())
```

---

## Verification

### Test 1: CLI Tool Works

```bash
chrome-test https://example.com "Verification test"
```

**Expected output:**
```
Chrome Bridge - Automatic Test (MCP-Chrome)
======================================================================
URL: https://example.com
Description: Verification test
======================================================================

[*] Launching browser...
[*] Navigating to https://example.com...
[+] Page loaded in XXXms

======================================================================
TEST RESULTS:
======================================================================

[ERRORS]: None
...
Status: PASSED
======================================================================
```

### Test 2: Claude Desktop Integration

1. Restart Claude Desktop
2. New conversation
3. Type: "test https://example.com"

**Expected:**
- Claude automatically runs test
- Provides detailed analysis
- Shows errors, logs, performance

### Test 3: Extension (If Installed)

1. Open http://localhost:3000 in Chrome
2. Click extension icon
3. Should show "Ansluten" (Connected)
4. Create test via Web UI
5. Test executes in browser

---

## Troubleshooting

### "Node version too old"

```bash
# Update Node.js
# Download from: https://nodejs.org/
# Or use nvm:
nvm install 20
nvm use 20
```

### "claude-bridge command not found"

```bash
# If installed globally, check npm global prefix
npm config get prefix

# Add to PATH or use npx
npx claude-bridge

# Or install globally again
npm install -g claude-code-chrome-bridge
```

### "Playwright browsers not installed"

```bash
# Install Chromium for Playwright
npx playwright install chromium

# Or all browsers
npx playwright install
```

### Extension shows "Frånkopplad" (Disconnected)

```bash
# Start the bridge server
cd claude-code-chrome-bridge
node server/server.js

# Or if installed globally
# Server starts automatically when using MCP

# Then click "Återanslut" in extension popup
```

### "Cannot find module 'playwright'"

```bash
# Reinstall dependencies
npm install
npx playwright install chromium
```

### Claude Desktop doesn't see MCP server

1. Verify config path is correct
2. Check absolute path to index.js
3. Restart Claude Desktop COMPLETELY
4. Check Claude Desktop logs (if available)

---

## Uninstallation

### Global Installation

```bash
npm uninstall -g claude-code-chrome-bridge

# Remove from Claude Desktop config
# Edit claude_desktop_config.json and remove "chrome-bridge" section

# Remove extension from Chrome
# chrome://extensions/ → Remove
```

### Local Installation

```bash
cd /path/to/your/project
npm uninstall claude-code-chrome-bridge

# Remove any added scripts from package.json
```

---

## Next Steps

1. ✅ Run verification tests
2. ✅ Read [README.md](README.md) for detailed features
3. ✅ Check [USAGE.md](claude-code-chrome-bridge/docs/USER_GUIDE.md) for examples
4. ✅ Try with your own applications

---

## Support

**Issues:** https://github.com/screamm/Claudia_for_Claude/issues

**Documentation:** https://github.com/screamm/Claudia_for_Claude

**Questions:** Open a GitHub Discussion

---

## Security Note

This tool is designed for **local development**. It binds to `localhost` by default.

For production use:
- Review [SECURITY_CONFIGURATION.md](claude-code-chrome-bridge/SECURITY_CONFIGURATION.md)
- Enable authentication
- Use TLS/SSL for remote connections
- Review security audit reports

---

**Installation complete!** Run `chrome-test https://example.com` to verify everything works.
