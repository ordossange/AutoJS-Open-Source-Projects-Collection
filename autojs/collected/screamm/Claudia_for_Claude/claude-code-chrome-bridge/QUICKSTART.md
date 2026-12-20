# Quick Start Guide

Get up and running with Claude Code Chrome Bridge in 5 minutes.

## Prerequisites Check

Before starting, ensure you have:
- ✅ Node.js 18+ installed
- ✅ Python 3.9+ installed
- ✅ Chrome browser installed

## Installation (One-Time Setup)

### 1. Install Server Dependencies

```bash
cd server
npm install
```

### 2. Install Python Dependencies

```bash
cd claude-code-client
pip install -r requirements.txt
```

### 3. Install Chrome Extension

1. Open Chrome → `chrome://extensions/`
2. Enable "Developer mode" (top-right toggle)
3. Click "Load unpacked"
4. Select `chrome-extension/` folder

## Running Your First Test

### Step 1: Start the Server

Open Terminal 1:

```bash
cd server
npm start
```

**Expected Output**:
```
╔════════════════════════════════════════════════════════╗
║   Claude Code Chrome Bridge Server                     ║
╠════════════════════════════════════════════════════════╣
║   HTTP Server:      http://localhost:3000              ║
║   WebSocket:        ws://localhost:8080                ║
║                                                        ║
║   Status:           Running ✓                          ║
╚════════════════════════════════════════════════════════╝
```

### Step 2: Open Web UI

Open browser and navigate to:
```
http://localhost:3000
```

You should see the Claude Code Chrome Bridge interface.

### Step 3: Run Example Test

Open Terminal 2:

```bash
cd claude-code-client
python example_basic_test.py
```

**What happens:**
1. Python client connects to server
2. Test appears in Web UI
3. Follow instructions in Web UI to execute test
4. Results automatically return to Python client

### Step 4: View Results

The test results will be:
- Displayed in Terminal 2
- Saved to `basic_test_results.txt`

## Testing Your Own Application

### Quick Template

Create `my_test.py`:

```python
import asyncio
from bridge_client import ClaudeCodeBridge

async def main():
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    test_id = await bridge.start_test(
        url="YOUR_URL_HERE",  # ← Change this
        actions=[
            {"type": "click", "selector": "#your-button"},  # ← Change selectors
            {"type": "wait", "ms": 1000}
        ],
        description="My Custom Test"
    )

    results = await bridge.wait_for_results(test_id)
    print(bridge.format_results(results))

    await bridge.disconnect()

asyncio.run(main())
```

### Run Your Test

```bash
python my_test.py
```

## Common Workflows

### Workflow 1: Manual Testing via Web UI

1. Start server
2. Open http://localhost:3000
3. Python client creates test
4. Use "Öppna Test-sida" button
5. Manually interact with page
6. Claude for Chrome observes and reports
7. Results sent back to Python

### Workflow 2: Automated Testing via Extension

1. Start server
2. Python client creates test with actions
3. Extension automatically executes actions
4. Data collected automatically
5. Results sent back to Python

### Workflow 3: Regression Testing

```bash
# Run full test suite
python example_regression_suite.py
```

## Troubleshooting

### Problem: "Failed to connect"

**Solution**: Make sure server is running in Terminal 1

### Problem: Extension shows "Frånkopplad"

**Solution**:
1. Check server is running
2. Click "Återanslut" in extension popup
3. Reload extension in `chrome://extensions/`

### Problem: No test results

**Solution**:
1. Verify Web UI shows "Ansluten" status
2. Check extension status in toolbar
3. Ensure target page allows extension access

## Next Steps

### Learn More

- 📖 [Full Documentation](docs/SETUP.md)
- 🔌 [API Reference](docs/API.md)
- 💡 [Usage Examples](docs/USAGE.md)

### Run Examples

```bash
# Basic page load
python example_basic_test.py

# Login flow
python example_login_test.py

# Regression suite
python example_regression_suite.py
```

### Customize

1. Update selectors in examples to match your app
2. Add more actions (click, input, wait, scroll)
3. Create test suites for your workflows

## Daily Usage

### Start Server (Once per session)

```bash
cd server
npm start
```

### Run Tests

```bash
cd claude-code-client
python my_test.py
```

### View Results

- Console output
- Saved `.txt` files
- Web UI history

## Tips

✅ **DO**:
- Use specific CSS selectors (`#id`, `[data-testid]`)
- Add waits between actions
- Save test results for analysis
- Test locally before production

❌ **DON'T**:
- Use generic selectors (`.btn`, `button`)
- Skip error checking
- Run tests without server
- Forget to disconnect bridge

## Help

Having issues? Check:
1. All prerequisites installed
2. Server running (Terminal 1)
3. Extension installed and enabled
4. Web UI shows "Ansluten"
5. Correct selectors for your app

## Summary

**To run a test:**
1. `cd server && npm start` (Terminal 1)
2. `cd claude-code-client && python example_basic_test.py` (Terminal 2)
3. View results in terminal and Web UI

That's it! You're now ready to test web applications with Claude Code Chrome Bridge.

---

**Questions?** Read the full [documentation](docs/) or review [examples](claude-code-client/).
