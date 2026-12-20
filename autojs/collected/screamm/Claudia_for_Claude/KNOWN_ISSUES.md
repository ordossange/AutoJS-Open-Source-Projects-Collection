# Chrome Bridge - Known Issues and Limitations

## Critical Understanding

### Playwright Mode: Production Ready ✅
The Playwright CLI tool (`cli-test-auto.js`) is **fully production ready** and recommended for all Claude Code integration.

### Extension Mode: Requires Active Browser ⚠️
The Chrome Extension has a **fundamental architectural limitation** that prevents fully automatic CLI operation.

---

## Known Issues

### 1. Extension Mode Cannot Work Automatically from CLI
**Status**: By Design (Chrome Manifest V3 limitation)
**Severity**: Critical for CLI usage
**Impact**: Extension requires browser window open with active tabs

**Why This Happens**:
- Chrome Manifest V3 uses Service Workers that sleep after 30 seconds
- Service Workers cannot create tabs when browser is closed or all tabs closed
- WebSocket connections close when service worker sleeps without active tabs
- No programmatic way to wake service worker without user interaction

**Solution**: Use Playwright mode (already default for CLI)
```bash
# This works automatically - NO BROWSER NEEDED
node cli-test-auto.js https://example.com
```

**When Extension Works**:
- ✅ Browser open with active tabs
- ✅ User manually using Web UI (http://localhost:3000)
- ✅ Manual test creation from extension popup

**When Extension Fails**:
- ❌ Trying to run from CLI without browser
- ❌ All tabs closed in browser
- ❌ Browser minimized/background for extended period

### 2. Misleading "Test completed successfully" Message
**Status**: Bug
**Severity**: Low
**Impact**: Confusing output when navigation fails

**Example**:
```bash
[ERROR] Navigation failed: net::ERR_NAME_NOT_RESOLVED
[*] Closing browser...
[+] Test completed successfully  # ← MISLEADING
```

**Workaround**: Read the error message above the final line

**Fix Location**: `cli-test-auto.js` lines 175-177
```javascript
// Current (wrong):
.then(() => {
    console.log('\n[+] Test completed successfully');
    process.exit(0);
})

// Should be:
.then((results) => {
    if (results && results.error) {
        console.log('\n[!] Test completed with errors');
        process.exit(1);
    } else {
        console.log('\n[+] Test completed successfully');
        process.exit(0);
    }
})
```

### 3. No Headed Mode Toggle
**Status**: Feature Request
**Severity**: Low
**Impact**: Cannot see browser during debugging

**Current**:
```javascript
// cli-test-auto.js line 21
const browser = await chromium.launch({ headless: true });
```

**Workaround**: Manually edit line 21 to `headless: false`

**Recommended Fix**:
```javascript
const headless = !process.argv.includes('--headed');
const browser = await chromium.launch({ headless });
```

**Usage**:
```bash
# Headless (current - fast, invisible)
node cli-test-auto.js https://example.com

# Headed (for debugging - see browser)
node cli-test-auto.js https://example.com --headed
```

### 4. Fixed 30-Second Timeout
**Status**: Limitation
**Severity**: Low
**Impact**: Cannot test very slow pages

**Current**: 30-second hardcoded timeout
```javascript
// cli-test-auto.js line 69
await page.goto(url, { waitUntil: 'networkidle', timeout: 30000 });
```

**Workaround**: Edit timeout value manually

**Recommended Fix**:
```javascript
const timeout = parseInt(process.argv.find(a => a.startsWith('--timeout='))?.split('=')[1]) || 30000;
await page.goto(url, { waitUntil: 'networkidle', timeout });
```

### 5. No Screenshot Capture
**Status**: Feature Request
**Severity**: Medium
**Impact**: No visual evidence of issues

**Workaround**: Use extension mode with Web UI (has screenshot feature)

**Recommended Fix**:
```javascript
// Auto-capture on errors
if (results.errors.length > 0 || failedRequests.length > 0) {
    const screenshotPath = `error-${Date.now()}.png`;
    await page.screenshot({ path: screenshotPath, fullPage: true });
    console.log(`[*] Screenshot saved: ${screenshotPath}`);
}
```

---

## Limitations

### Cannot Test Behind Authentication
**Impact**: Cannot test pages requiring login
**Workaround**: Add login action sequence
```javascript
const actions = [
    { type: 'input', selector: '#username', value: 'testuser' },
    { type: 'input', selector: '#password', value: 'testpass' },
    { type: 'click', selector: '#login-button' },
    { type: 'wait', ms: 2000 }
];
```

### Cannot Handle CAPTCHAs
**Impact**: Tests fail on CAPTCHA-protected pages
**Solution**: Test in environment without CAPTCHA or use test credentials

### Cannot Test File Uploads
**Status**: Not implemented
**Workaround**: Use Playwright API directly for file upload tests

### Fixed User Agent
**Impact**: Cannot test mobile user agents
**Workaround**: Edit Playwright launch config to add custom user agent

---

## Troubleshooting

### Error: "net::ERR_NAME_NOT_RESOLVED"
**Cause**: Invalid URL or DNS failure
**Check**:
1. URL spelling correct?
2. Internet connection working?
3. Domain exists?

**Solution**: Verify URL and network connectivity

### Error: "net::ERR_EMPTY_RESPONSE"
**Cause**: Server not responding
**Check**:
1. Server running? `curl http://localhost:3000`
2. Firewall blocking?
3. Correct port?

**Solution**: Verify server is running and accessible

### Error: "Timeout 30000ms exceeded"
**Cause**: Page load took longer than 30 seconds
**Common Reasons**:
- Slow network connection
- Very large page
- Blocked resources (CSP, CORS)
- Infinite loading spinner

**Solutions**:
1. Check network speed
2. Increase timeout (edit code)
3. Check browser console for blocked resources
4. Try direct URL without redirects

### Extension Shows "Disconnected"
**Cause**: Bridge server not running
**Solution**:
```bash
# Start bridge server
cd claude-code-chrome-bridge/server
npm start

# Wait 2-3 seconds, extension will auto-reconnect
```

### Extension Won't Start Test from CLI
**Cause**: See Issue #1 - this is by design
**Solution**: Use Playwright mode instead
```bash
node cli-test-auto.js https://example.com
```

---

## Best Practices

### For Claude Code Integration
✅ **DO**: Use Playwright mode by default
```bash
node cli-test-auto.js https://your-app.com "Test description"
```

✅ **DO**: Add description to all tests
```bash
node cli-test-auto.js http://localhost:3000 "After fixing bug #123"
```

✅ **DO**: Test after every significant change
```bash
# In your development workflow
git commit -m "Fix login bug"
node cli-test-auto.js http://localhost:3000 "Verify login fix"
```

❌ **DON'T**: Rely on extension mode for automated testing

❌ **DON'T**: Ignore error output before final message

❌ **DON'T**: Test production sites too frequently (be nice to servers)

### For Manual Testing
✅ **DO**: Use extension + Web UI for manual tests
```
1. Open Chrome with extension installed
2. Go to http://localhost:3000
3. Create test with actions
4. View results in UI
```

✅ **DO**: Use extension for interactive testing with actions
```javascript
// Complex interaction testing
{
    "actions": [
        { "type": "click", "selector": "#login" },
        { "type": "input", "selector": "#email", "value": "test@example.com" },
        { "type": "wait", "ms": 1000 },
        { "type": "click", "selector": "#submit" }
    ]
}
```

### For CI/CD Integration
✅ **DO**: Use Playwright mode in headless
```yaml
# .github/workflows/test.yml
- name: Run browser tests
  run: |
    cd claude-code-chrome-bridge
    node cli-test-auto.js ${{ secrets.APP_URL }} "CI Test"
```

✅ **DO**: Check exit codes
```bash
node cli-test-auto.js https://app.com "CI Test" || exit 1
```

---

## Getting Help

### Check Status First
```bash
# Check if Playwright is installed
npx playwright --version

# Check if Chromium browser is available
npx playwright install chromium --dry-run
```

### Common Solutions

**Problem**: "Cannot find module 'playwright'"
```bash
cd claude-code-chrome-bridge
npm install
```

**Problem**: "Executable doesn't exist at ..."
```bash
npx playwright install chromium
```

**Problem**: Tests hang forever
- Check URL is accessible: `curl -I https://your-url.com`
- Check timeout isn't too short
- Try with --headed to see what's happening

---

## Version Information

**Last Updated**: 2025-10-10
**System Version**: 1.0.0
**Playwright Version**: 1.56.0
**Node Version Required**: 18+
**Chrome Extension Manifest**: V3

---

## Quick Reference

### Working Test Examples
```bash
# Simple production test
node cli-test-auto.js https://example.com

# Localhost development
node cli-test-auto.js http://localhost:3000 "Dev test"

# With description
node cli-test-auto.js https://myapp.com "After deployment"

# API endpoint
node cli-test-auto.js https://api.example.com/health "Health check"
```

### What to Expect

**Success Output**:
```
[+] Page loaded in 1234ms
[ERRORS]: None
[PERFORMANCE]: Load Complete: 1234ms
[SUMMARY]: Status: PASSED
```

**Failure Output**:
```
[ERRORS DETECTED]:
  Error 1: ReferenceError: foo is not defined

[NETWORK ISSUES]:
  404 - https://example.com/missing.js

[SUMMARY]: Status: FAILED
```

---

**For detailed test results and analysis, see [TEST_REPORT.md](TEST_REPORT.md)**
