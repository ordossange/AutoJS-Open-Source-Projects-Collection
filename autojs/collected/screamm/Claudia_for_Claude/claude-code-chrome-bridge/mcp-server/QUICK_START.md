# Quick Start Guide - Dual-Mode Execution

## Installation

```bash
cd mcp-server
npm install
```

This installs all dependencies including Puppeteer (which downloads Chromium automatically).

## Basic Usage

### 1. Simple Test (Auto Mode)

The system automatically tries extension first, falls back to mcp-chrome if needed:

```javascript
chrome_bridge_test({
  url: "https://example.com"
})
```

### 2. Test with Actions

```javascript
chrome_bridge_test({
  url: "https://example.com",
  actions: [
    { type: "click", selector: "#button" },
    { type: "input", selector: "#field", value: "test" },
    { type: "wait", ms: 2000 },
    { type: "scroll" }
  ]
})
```

### 3. Check System Status

```javascript
// Basic status
chrome_bridge_status()

// Detailed status with statistics
chrome_bridge_status({ detailed: true })
```

### 4. Force Fallback Mode

When extension is unavailable or for consistent testing:

```javascript
// Enable forced mcp-chrome mode
chrome_bridge_force_fallback({ enable: true })

// Run your tests...

// Disable when done
chrome_bridge_force_fallback({ enable: false })
```

## Execution Modes

### Auto Mode (Default)

Tries extension first, automatically falls back to mcp-chrome:

```javascript
chrome_bridge_test({
  url: "https://example.com",
  execution_mode: "auto"  // This is default
})
```

### Extension Only

Uses only extension (fails if unavailable):

```javascript
chrome_bridge_test({
  url: "https://example.com",
  execution_mode: "extension"
})
```

### MCP-Chrome Only

Uses only direct browser automation:

```javascript
chrome_bridge_test({
  url: "https://example.com",
  execution_mode: "mcp-chrome"
})
```

## Understanding Results

### Successful Execution

```
Test completed successfully!

Execution Details:
- Path: extension
- Attempts: 1
- Mode: auto

═══════════════════════════════════════════
TEST RESULTS
═══════════════════════════════════════════

✅ Test passed with no critical issues!
```

### With Fallback

```
Test completed successfully!

Execution Details:
- Path: mcp-chrome
- Attempts: 2
- Mode: auto

(Extension was tried first, then fell back to mcp-chrome)
```

## Status Information

### Basic Status

```
Chrome Bridge Status:
═══════════════════════════════════════════

SERVER STATUS:
Bridge Server:   ✓ Running
Extension:       ✓ Connected

EXECUTION PATHS:
Extension:       ✓ Available
  Latency: 120ms
MCP-Chrome:      ✓ Available
  Latency: 850ms

Recommended:     extension
Reason:          Extension available and faster
```

### Detailed Status

```
... (basic status) ...

RECOVERY STATISTICS:
Total Tests:              10
Successful Recoveries:    9
Failed Recoveries:        1
Fallback Usage:           3
Average Attempts/Test:    1.4

ERROR PATTERNS:
  timeout: 2 occurrences
  network: 1 occurrence

RECOMMENDATIONS:
  • Most frequent error: timeout (2 occurrences)
```

## Common Scenarios

### Scenario 1: Extension Not Available

The system automatically falls back to mcp-chrome:

```
[Enhanced Bridge] Starting test: test_123...
[Enhanced Bridge] Initial execution path: extension
[Enhanced Bridge] Attempt 1 via extension...
[Enhanced Bridge] ✗ Attempt 1 failed: Connection refused
[Enhanced Bridge] Recovery strategy: fallback
[Enhanced Bridge] Switching to mcp-chrome path
[Enhanced Bridge] Attempt 2 via mcp-chrome...
[Enhanced Bridge] ✓ Test completed successfully via mcp-chrome
```

### Scenario 2: Temporary Network Issue

The system retries with exponential backoff:

```
[Enhanced Bridge] Attempt 1 via mcp-chrome...
[Enhanced Bridge] ✗ Attempt 1 failed: Network error
[Recovery] Executing strategy: retry
[Recovery] Waiting 1000ms before retry...
[Enhanced Bridge] Attempt 2 via mcp-chrome...
[Enhanced Bridge] ✓ Test completed successfully via mcp-chrome
```

### Scenario 3: Both Paths Available

The system chooses the fastest (extension):

```
[Enhanced Bridge] Starting test: test_456...
[Enhanced Bridge] Initial execution path: extension
[Enhanced Bridge] Attempt 1 via extension...
[Enhanced Bridge] ✓ Test completed successfully via extension
```

## Troubleshooting

### Issue: "Failed to start bridge server"

**Solution:**
```bash
# Start server manually
cd ../server
node server.js
```

### Issue: "Failed to initialize mcp-chrome"

**Solution:**
```bash
# Reinstall Puppeteer
cd mcp-server
npm install puppeteer
```

### Issue: "Both paths unavailable"

**Solution:**
1. Check bridge server is running: `cd ../server && node server.js`
2. Install extension from `../chrome-extension/`
3. Verify Chrome is installed
4. Try manual test: `node test-dual-mode.js`

### Issue: "Tests consistently timeout"

**Solution:**
```javascript
// Increase timeout (default is 300 seconds)
chrome_bridge_test({
  url: "https://slow-site.com",
  timeout: 600  // 10 minutes
})
```

## Performance Tips

1. **Use Auto Mode**: Let the system choose the best path
2. **Monitor Statistics**: Check `chrome_bridge_status({ detailed: true })` regularly
3. **Force Fallback When Needed**: If extension consistently fails
4. **Increase Timeouts**: For slow-loading applications
5. **Review Recommendations**: The system provides actionable insights

## Available Actions

### Click

```javascript
{ type: "click", selector: "#button" }
```

### Input

```javascript
{ type: "input", selector: "#field", value: "text to type" }
```

### Wait

```javascript
{ type: "wait", ms: 2000 }  // Wait 2 seconds
```

### Scroll

```javascript
// Scroll to element
{ type: "scroll", selector: "#section" }

// Scroll to bottom
{ type: "scroll" }
```

### Screenshot

```javascript
{
  type: "screenshot",
  filename: "result.png",  // Optional
  fullPage: true           // Optional, default true
}
```

## Testing

Run the test suite to validate installation:

```bash
node test-dual-mode.js
```

Expected output:
```
═══════════════════════════════════════════
Dual-Mode Execution System Tests
═══════════════════════════════════════════

TEST 1: Check Availability
✓ Test 1 Passed

TEST 2: Simple Test (Auto Mode)
✓ Test 2 Passed

... (6 tests total) ...

✓ Cleanup completed

═══════════════════════════════════════════
Test Suite Completed
═══════════════════════════════════════════
```

## Advanced Configuration

### Retry Configuration

To customize retry behavior, modify `recovery-manager.js`:

```javascript
{
  maxRetries: 3,        // Maximum retry attempts
  baseDelay: 1000,      // Initial delay (ms)
  maxDelay: 30000,      // Maximum delay (ms)
  exponentialBase: 2    // Delay multiplier
}
```

### Path Preference

```javascript
// In your code
enhancedClient.setPreferredPath('auto')      // Smart selection
enhancedClient.setPreferredPath('extension') // Prefer extension
enhancedClient.setPreferredPath('mcp-chrome') // Prefer direct
```

## Need Help?

1. Check the logs in the MCP Server output
2. Run `chrome_bridge_status({ detailed: true })` for diagnostics
3. Review `DUAL_MODE_EXECUTION.md` for detailed documentation
4. Check `IMPLEMENTATION_SUMMARY.md` for architecture details

## Example Workflow

```javascript
// 1. Check system status
chrome_bridge_status({ detailed: true })

// 2. Run test (auto mode)
chrome_bridge_test({
  url: "https://myapp.com",
  actions: [
    { type: "click", selector: "#login" },
    { type: "input", selector: "#username", value: "test" },
    { type: "input", selector: "#password", value: "password" },
    { type: "click", selector: "#submit" },
    { type: "wait", ms: 3000 }
  ],
  description: "Login Test",
  timeout: 60
})

// 3. Check results and statistics
chrome_bridge_status({ detailed: true })

// 4. If extension unavailable, force fallback
chrome_bridge_force_fallback({ enable: true })

// 5. Run more tests...

// 6. Re-enable auto mode when extension returns
chrome_bridge_force_fallback({ enable: false })
```

That's it! The system handles all the complexity of path selection, fallback, and recovery automatically.
