# User Guide

**Version**: 1.0.0
**Last Updated**: 2025-10-10
**Target Audience**: Developers, QA Engineers, Test Automation Engineers

---

## Table of Contents

1. [Getting Started](#getting-started)
2. [Common Use Cases](#common-use-cases)
3. [Test Creation Best Practices](#test-creation-best-practices)
4. [Execution Modes](#execution-modes)
5. [Troubleshooting Common Issues](#troubleshooting-common-issues)
6. [FAQ](#faq)
7. [Tips and Tricks](#tips-and-tricks)

---

## Getting Started

### What is Claude Code Chrome Bridge?

Claude Code Chrome Bridge is a comprehensive testing system that connects Claude Code with Chrome browsers for automated web application testing. It enables:

- **Automated Browser Testing**: Execute tests directly in Chrome
- **Real-time Data Collection**: Capture logs, errors, network activity, and performance metrics
- **Flexible Execution**: Manual or automated test execution
- **Integration with Claude Code**: Seamless AI-powered testing workflows

### Architecture Overview

```
┌─────────────────┐
│   Claude Code   │  Your AI testing assistant
│   (Terminal)    │
└────────┬────────┘
         │
         │ WebSocket
         ▼
┌─────────────────┐
│  Bridge Server  │  Coordination hub
│   (Node.js)     │
└────────┬────────┘
         │
    ┌────┴────┬──────────┐
    │         │          │
    ▼         ▼          ▼
┌────────┐ ┌──────┐ ┌──────────┐
│Web UI  │ │Chrome│ │ MCP      │
│Browser │ │Ext.  │ │ Chrome   │
└────────┘ └──────┘ └──────────┘
```

### Quick Start Tutorial

#### Step 1: Start the Server

Open terminal and start the bridge server:

```bash
cd server
npm start
```

**Success indicator**:
```
╔════════════════════════════════════════════════════╗
║   Claude Code Chrome Bridge Server                 ║
║   HTTP Server:      http://localhost:3000          ║
║   WebSocket:        ws://localhost:8080            ║
║   Status:           Running ✓                      ║
╚════════════════════════════════════════════════════╝
```

#### Step 2: Verify Setup

Open browser and navigate to:
```
http://localhost:3000
```

You should see the **Chrome Bridge Dashboard** with:
- Connection status indicators
- Empty test list (initially)
- Server health information

#### Step 3: Run Your First Test

**Using Python Client**:

```python
import asyncio
from claude_code_client.bridge_client import ClaudeCodeBridge

async def my_first_test():
    # Connect to bridge server
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    # Create a simple test
    test_id = await bridge.start_test(
        url="https://example.com",
        description="My First Test"
    )

    print(f"Test created: {test_id}")
    print("Open Web UI to execute the test manually")

    # Wait for results
    results = await bridge.wait_for_results(test_id, timeout=120)

    if results:
        report = bridge.format_results(results)
        print(report)
    else:
        print("Test timed out")

    await bridge.disconnect()

# Run the test
asyncio.run(my_first_test())
```

#### Step 4: Execute Test

**Manual Execution** (via Web UI):
1. Test appears in "Aktiva Tester" section
2. Click "Öppna Test-sida" button
3. New tab opens with target URL
4. Chrome Extension observes and collects data
5. Results automatically sent back

**Automated Execution** (via Extension):
- Extension automatically detects new tests
- Executes actions if provided
- Sends results back

#### Step 5: Review Results

Results are displayed:
- In terminal (Python client)
- In Web UI (real-time updates)
- Saved to file (if configured)

---

## Common Use Cases

### Use Case 1: Simple Page Load Test

**Goal**: Verify a web page loads without errors

```python
import asyncio
from claude_code_client.bridge_client import ClaudeCodeBridge

async def test_page_load():
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    test_id = await bridge.start_test(
        url="https://your-app.com",
        description="Page Load Test - Homepage"
    )

    results = await bridge.wait_for_results(test_id)

    # Check for errors
    if results:
        if results.get('errors'):
            print(f"❌ Found {len(results['errors'])} errors")
            for error in results['errors']:
                print(f"  - {error['message']}")
        else:
            print("✅ Page loaded without errors")

        # Check performance
        perf = results.get('performance', {})
        load_time = perf.get('loadComplete', 0)
        print(f"Load time: {load_time}ms")

    await bridge.disconnect()

asyncio.run(test_page_load())
```

### Use Case 2: Login Flow Test

**Goal**: Test user authentication flow

```python
async def test_login_flow():
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    test_id = await bridge.start_test(
        url="https://your-app.com/login",
        actions=[
            # Wait for page to load
            {"type": "wait", "ms": 1000},

            # Enter username
            {"type": "input", "selector": "#username", "value": "testuser@example.com"},

            # Enter password
            {"type": "input", "selector": "#password", "value": "Test123!"},

            # Click login button
            {"type": "click", "selector": "#login-button"},

            # Wait for redirect
            {"type": "wait", "ms": 2000}
        ],
        description="Login Flow Test"
    )

    results = await bridge.wait_for_results(test_id)

    if results:
        # Check for authentication errors
        errors = [e for e in results.get('errors', []) if 'auth' in e['message'].lower()]
        if errors:
            print("❌ Authentication failed")
        else:
            print("✅ Login successful")

        # Check network requests
        network = results.get('network', [])
        auth_requests = [r for r in network if '/auth' in r['url']]
        for req in auth_requests:
            print(f"Auth request: {req['status']} - {req['url']}")

    await bridge.disconnect()

asyncio.run(test_login_flow())
```

### Use Case 3: Form Validation Test

**Goal**: Test form validation behavior

```python
async def test_form_validation():
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    test_id = await bridge.start_test(
        url="https://your-app.com/signup",
        actions=[
            # Enter invalid email
            {"type": "input", "selector": "#email", "value": "invalid-email"},

            # Try to submit
            {"type": "click", "selector": "#submit"},

            # Wait for validation message
            {"type": "wait", "ms": 1000}
        ],
        description="Form Validation Test"
    )

    results = await bridge.wait_for_results(test_id)

    if results:
        logs = results.get('logs', [])

        # Look for validation messages
        validation_logs = [l for l in logs if 'validation' in str(l).lower()]

        if validation_logs:
            print("✅ Form validation working")
        else:
            print("❌ No validation detected")

    await bridge.disconnect()

asyncio.run(test_form_validation())
```

### Use Case 4: API Request Monitoring

**Goal**: Monitor API calls and responses

```python
async def test_api_requests():
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    test_id = await bridge.start_test(
        url="https://your-app.com/dashboard",
        actions=[
            {"type": "wait", "ms": 3000}  # Let page load and make API calls
        ],
        description="API Request Monitor"
    )

    results = await bridge.wait_for_results(test_id)

    if results:
        network = results.get('network', [])

        # Filter API requests
        api_requests = [r for r in network if '/api/' in r['url']]

        print(f"\n📡 API Requests: {len(api_requests)}\n")

        for req in api_requests:
            status_icon = "✅" if req['status'] < 400 else "❌"
            print(f"{status_icon} {req['status']} - {req['url']}")
            print(f"   Response time: {req['timing']['receiveHeadersEnd']}ms")

        # Check for failed requests
        failed = [r for r in api_requests if r['status'] >= 400]
        if failed:
            print(f"\n❌ {len(failed)} API requests failed")
        else:
            print("\n✅ All API requests successful")

    await bridge.disconnect()

asyncio.run(test_api_requests())
```

### Use Case 5: Performance Regression Test

**Goal**: Monitor page performance over time

```python
async def test_performance():
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    test_id = await bridge.start_test(
        url="https://your-app.com",
        description="Performance Regression Test"
    )

    results = await bridge.wait_for_results(test_id)

    if results:
        perf = results.get('performance', {})

        # Define performance budgets
        BUDGET = {
            'domContentLoaded': 1000,  # 1 second
            'loadComplete': 3000,      # 3 seconds
            'resourceCount': 50         # Max 50 resources
        }

        print("\n📊 Performance Metrics\n")

        # Check against budget
        for metric, budget_value in BUDGET.items():
            actual_value = perf.get(metric, 0)
            passed = actual_value <= budget_value
            icon = "✅" if passed else "❌"

            print(f"{icon} {metric}: {actual_value} (budget: {budget_value})")

        # Calculate score
        passed_checks = sum(1 for metric in BUDGET if perf.get(metric, 0) <= BUDGET[metric])
        score = (passed_checks / len(BUDGET)) * 100

        print(f"\n📈 Performance Score: {score:.0f}%")

        if score < 80:
            print("⚠️  Performance degradation detected!")

    await bridge.disconnect()

asyncio.run(test_performance())
```

### Use Case 6: Regression Test Suite

**Goal**: Run multiple tests in sequence

```python
async def regression_suite():
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    test_cases = [
        {
            "name": "Homepage Load",
            "url": "https://your-app.com",
            "actions": []
        },
        {
            "name": "Login Flow",
            "url": "https://your-app.com/login",
            "actions": [
                {"type": "input", "selector": "#username", "value": "testuser"},
                {"type": "input", "selector": "#password", "value": "password"},
                {"type": "click", "selector": "#login"}
            ]
        },
        {
            "name": "Dashboard Load",
            "url": "https://your-app.com/dashboard",
            "actions": []
        }
    ]

    results_summary = []

    for test_case in test_cases:
        print(f"\n🧪 Running: {test_case['name']}")

        test_id = await bridge.start_test(
            url=test_case['url'],
            actions=test_case['actions'],
            description=test_case['name']
        )

        results = await bridge.wait_for_results(test_id)

        if results:
            errors = len(results.get('errors', []))
            passed = errors == 0

            results_summary.append({
                "name": test_case['name'],
                "passed": passed,
                "errors": errors
            })

            icon = "✅" if passed else "❌"
            print(f"{icon} {test_case['name']}: {errors} errors")

    # Print summary
    print("\n" + "="*50)
    print("📊 Regression Test Summary")
    print("="*50)

    for result in results_summary:
        icon = "✅" if result['passed'] else "❌"
        print(f"{icon} {result['name']}: {result['errors']} errors")

    passed_tests = sum(1 for r in results_summary if r['passed'])
    total_tests = len(results_summary)

    print(f"\n✓ {passed_tests}/{total_tests} tests passed")

    await bridge.disconnect()

asyncio.run(regression_suite())
```

---

## Test Creation Best Practices

### 1. Selector Best Practices

#### Use Specific Selectors

**Good**:
```python
{"type": "click", "selector": "#submit-button"}
{"type": "click", "selector": "[data-testid='login-submit']"}
{"type": "click", "selector": ".auth-form > button[type='submit']"}
```

**Bad**:
```python
{"type": "click", "selector": "button"}        # Too generic
{"type": "click", "selector": ".btn"}           # Could match multiple
{"type": "click", "selector": "div div button"} # Brittle hierarchy
```

#### Selector Priority

1. **ID selectors** (most specific): `#submit-button`
2. **Data attributes**: `[data-testid='submit']`
3. **Class + type**: `button.submit-btn`
4. **Attribute selectors**: `button[type='submit']`
5. **Complex CSS** (last resort): `.form > .actions > button:first-child`

### 2. Timing and Waits

#### Add Appropriate Waits

```python
actions=[
    {"type": "click", "selector": "#load-data"},
    {"type": "wait", "ms": 2000},  # Wait for data to load
    {"type": "click", "selector": "#process-data"}
]
```

#### Wait Timing Guidelines

- **Fast operations** (clicks, inputs): 100-500ms
- **AJAX requests**: 1000-2000ms
- **Page loads**: 2000-3000ms
- **Heavy computations**: 3000-5000ms

### 3. Test Structure

#### Keep Tests Focused

**Good** (single purpose):
```python
async def test_login():
    """Test login functionality only"""
    # Login actions only
    pass

async def test_dashboard():
    """Test dashboard display"""
    # Dashboard actions only
    pass
```

**Bad** (multiple purposes):
```python
async def test_everything():
    """Test login, dashboard, settings, logout"""
    # Too many responsibilities
    pass
```

#### Use Descriptive Names

```python
# Good
test_id = await bridge.start_test(
    url="https://app.com/checkout",
    description="Checkout Flow - Payment Processing with Credit Card"
)

# Bad
test_id = await bridge.start_test(
    url="https://app.com/checkout",
    description="Test 1"
)
```

### 4. Error Handling

```python
async def robust_test():
    bridge = ClaudeCodeBridge()

    try:
        await bridge.connect()

        test_id = await bridge.start_test(
            url="https://your-app.com",
            description="Robust Test"
        )

        if not test_id:
            print("❌ Failed to create test")
            return

        results = await bridge.wait_for_results(test_id, timeout=60)

        if results is None:
            print("⚠️  Test timed out")
            return

        # Process results
        report = bridge.format_results(results)
        print(report)

    except Exception as e:
        print(f"❌ Test failed with exception: {e}")

    finally:
        await bridge.disconnect()

asyncio.run(robust_test())
```

### 5. Data-Driven Testing

```python
test_data = [
    {"username": "user1@test.com", "password": "pass1"},
    {"username": "user2@test.com", "password": "pass2"},
    {"username": "admin@test.com", "password": "admin123"}
]

async def data_driven_login_test():
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    for data in test_data:
        test_id = await bridge.start_test(
            url="https://your-app.com/login",
            actions=[
                {"type": "input", "selector": "#username", "value": data["username"]},
                {"type": "input", "selector": "#password", "value": data["password"]},
                {"type": "click", "selector": "#login"}
            ],
            description=f"Login Test - {data['username']}"
        )

        results = await bridge.wait_for_results(test_id)
        # Process results

    await bridge.disconnect()

asyncio.run(data_driven_login_test())
```

### 6. Screenshot Capture

```python
actions=[
    {"type": "click", "selector": "#open-modal"},
    {"type": "wait", "ms": 500},
    {"type": "screenshot"},  # Capture modal
    {"type": "click", "selector": "#close-modal"}
]
```

**When to take screenshots**:
- Critical UI states
- Error conditions
- Before/after major actions
- Final test state

---

## Execution Modes

### Mode 1: Manual Execution (Web UI)

**Best for**:
- Exploratory testing
- Complex user interactions
- Visual verification
- Debugging

**Process**:
1. Python client creates test
2. Test appears in Web UI
3. User clicks "Öppna Test-sida"
4. User manually interacts with page
5. Extension collects data
6. Results sent back automatically

**Advantages**:
- Full manual control
- Visual feedback
- Complex interactions
- Real user experience

**Limitations**:
- Not fully automated
- Requires manual intervention
- Slower execution

### Mode 2: Automated Execution (Extension)

**Best for**:
- Regression testing
- Repeated tests
- CI/CD integration
- Performance testing

**Process**:
1. Python client creates test with actions
2. Extension detects new test
3. Extension executes actions automatically
4. Data collected during execution
5. Results sent back

**Advantages**:
- Fully automated
- Fast execution
- Repeatable
- CI/CD friendly

**Limitations**:
- Limited to defined actions
- No visual verification
- Requires Chrome Extension

### Mode 3: Dual-Mode (MCP Chrome)

**Best for**:
- Maximum flexibility
- Fallback scenarios
- Headless execution

**Process**:
1. Tries Extension first
2. Falls back to MCP-Chrome if needed
3. Automatic path selection

**Configuration**:
```python
test_id = await bridge.start_test(
    url="https://your-app.com",
    execution_mode="auto",  # Try extension first, fallback to mcp-chrome
    description="Dual-Mode Test"
)
```

**Modes**:
- `auto`: Automatic (extension → mcp-chrome)
- `extension`: Extension only
- `mcp-chrome`: MCP-Chrome only

---

## Troubleshooting Common Issues

### Issue 1: Test Results Not Returning

**Symptoms**:
- Test stuck in "pending" status
- `wait_for_results()` times out

**Diagnosis**:
```python
# Check test status
curl http://localhost:3000/api/tests/<test-id>

# Check server health
curl http://localhost:3000/api/health
```

**Solutions**:

**Extension Disconnected**:
```
1. Open chrome://extensions/
2. Find "Claude Code Chrome Bridge"
3. Click "Reload"
4. Verify extension icon shows "Ansluten"
```

**Server Not Running**:
```bash
cd server
npm start
```

**Timeout Too Short**:
```python
# Increase timeout
results = await bridge.wait_for_results(test_id, timeout=300)  # 5 minutes
```

### Issue 2: Selector Not Found

**Symptoms**:
- Test completes but actions not executed
- "Element not found" in logs

**Diagnosis**:
```python
# Enable verbose logging
results = await bridge.wait_for_results(test_id)
print(results.get('logs', []))
```

**Solutions**:

**Incorrect Selector**:
```
1. Open target page in Chrome
2. Right-click element → Inspect
3. Verify selector in DevTools console:
   document.querySelector('#your-selector')
```

**Element Not Loaded**:
```python
# Add wait before action
actions=[
    {"type": "wait", "ms": 2000},  # Let page load
    {"type": "click", "selector": "#button"}
]
```

**Dynamic Content**:
```python
# Use more specific selector
{"type": "click", "selector": "[data-loaded='true'] #button"}
```

### Issue 3: Connection Failed

**Symptoms**:
- `connect()` returns `False`
- "Connection refused" error

**Diagnosis**:
```bash
# Check server is running
curl http://localhost:3000/api/health

# Check port is open
netstat -an | grep 8080
```

**Solutions**:

**Server Not Started**:
```bash
cd server
npm start
```

**Wrong URL**:
```python
# Verify server URL
bridge = ClaudeCodeBridge(server_url="ws://localhost:8080")
```

**Firewall Blocking**:
```bash
# Allow port (Linux)
sudo ufw allow 8080/tcp

# Windows: Add firewall exception
```

### Issue 4: High Memory Usage

**Symptoms**:
- Slow test execution
- Server becomes unresponsive

**Solutions**:

**Restart Server**:
```bash
systemctl restart chrome-bridge.service
```

**Clear Browser Cache**:
```
1. Open Chrome Settings
2. Privacy and Security → Clear browsing data
3. Select "Cached images and files"
```

**Limit Concurrent Tests**:
```python
# Run tests sequentially, not in parallel
for test in test_cases:
    await run_test(test)
    await asyncio.sleep(5)  # Delay between tests
```

### Issue 5: Extension Not Connecting

**Symptoms**:
- Extension popup shows "Frånkopplad"
- No automatic test execution

**Solutions**:

**Reload Extension**:
```
1. chrome://extensions/
2. Find extension
3. Click reload icon
```

**Check Server URL**:
```javascript
// chrome-extension/config.js
const config = {
  serverUrl: 'ws://localhost:8080'  // Verify this matches server
};
```

**Clear Extension Storage**:
```
1. Extension popup → More options
2. Clear local storage
3. Reconnect
```

---

## FAQ

### General Questions

**Q: Do I need to install the Chrome Extension?**
A: Not required with dual-mode execution (MCP-Chrome fallback), but recommended for best performance and features.

**Q: Can I test any website?**
A: Yes, but the extension needs permission to access the site. Some sites may have security measures that prevent automation.

**Q: Can I run tests in headless mode?**
A: Yes, with MCP-Chrome execution mode. Set `execution_mode="mcp-chrome"`.

**Q: How many concurrent tests can I run?**
A: Recommended maximum is 20 concurrent tests per server instance.

**Q: Can I use this for production monitoring?**
A: Yes, but ensure proper security measures are in place. See [Security Guide](SECURITY_CONFIGURATION.md).

### Testing Questions

**Q: How do I test file uploads?**
A: Currently not supported in automated mode. Use manual execution (Web UI) for file uploads.

**Q: Can I test authentication flows?**
A: Yes, but avoid hardcoding credentials. Use environment variables or secure storage.

**Q: How do I test responsive design?**
A: Execute tests at different viewport sizes (future feature) or test manually.

**Q: Can I capture screenshots during tests?**
A: Yes, use `{"type": "screenshot"}` action in your test.

**Q: How do I test API responses?**
A: Review the `network` section in test results for API calls and responses.

### Troubleshooting Questions

**Q: Tests are slow, how can I speed them up?**
A:
- Reduce wait times
- Use specific selectors
- Run tests in parallel (with caution)
- Use MCP-Chrome for headless execution

**Q: Extension keeps disconnecting, why?**
A:
- Server might be restarting
- Network issues
- Browser going to sleep
- Check server logs for details

**Q: Results are incomplete, what's wrong?**
A:
- Test might have timed out
- Extension lost connection
- Target page blocked data collection
- Increase timeout and retry

---

## Tips and Tricks

### Tip 1: Use Test Templates

Create reusable test templates:

```python
# test_templates.py
LOGIN_TEMPLATE = {
    "url": "https://your-app.com/login",
    "actions": [
        {"type": "input", "selector": "#username", "value": "{username}"},
        {"type": "input", "selector": "#password", "value": "{password}"},
        {"type": "click", "selector": "#login"}
    ]
}

def create_login_test(username, password):
    return {
        "url": LOGIN_TEMPLATE["url"],
        "actions": [
            action if not isinstance(action.get("value"), str) else
            {**action, "value": action["value"].format(username=username, password=password)}
            for action in LOGIN_TEMPLATE["actions"]
        ]
    }
```

### Tip 2: Batch Process Results

```python
async def save_results_to_file(results, filename):
    """Save test results to file for later analysis"""
    import json
    with open(filename, 'w') as f:
        json.dump(results, f, indent=2)

# Usage
results = await bridge.wait_for_results(test_id)
await save_results_to_file(results, f"test-results-{test_id}.json")
```

### Tip 3: Custom Result Analysis

```python
def analyze_results(results):
    """Custom analysis of test results"""
    analysis = {
        "total_errors": len(results.get('errors', [])),
        "total_logs": len(results.get('logs', [])),
        "api_calls": len([r for r in results.get('network', []) if '/api/' in r['url']]),
        "load_time": results.get('performance', {}).get('loadComplete', 0),
        "status": "PASS" if len(results.get('errors', [])) == 0 else "FAIL"
    }
    return analysis

# Usage
results = await bridge.wait_for_results(test_id)
analysis = analyze_results(results)
print(f"Status: {analysis['status']}")
print(f"Errors: {analysis['total_errors']}")
print(f"Load Time: {analysis['load_time']}ms")
```

### Tip 4: Environment-Based Configuration

```python
import os

CONFIG = {
    "development": {
        "base_url": "http://localhost:5000",
        "timeout": 60
    },
    "staging": {
        "base_url": "https://staging.your-app.com",
        "timeout": 120
    },
    "production": {
        "base_url": "https://your-app.com",
        "timeout": 300
    }
}

env = os.getenv("TEST_ENV", "development")
config = CONFIG[env]

test_id = await bridge.start_test(
    url=f"{config['base_url']}/login",
    description=f"Login Test - {env}"
)
```

### Tip 5: Retry Logic

```python
async def test_with_retry(bridge, url, max_retries=3):
    """Retry test on failure"""
    for attempt in range(max_retries):
        try:
            test_id = await bridge.start_test(
                url=url,
                description=f"Test (attempt {attempt + 1})"
            )

            results = await bridge.wait_for_results(test_id)

            if results and len(results.get('errors', [])) == 0:
                print(f"✅ Test passed on attempt {attempt + 1}")
                return results

            print(f"❌ Test failed, retrying... ({attempt + 1}/{max_retries})")
            await asyncio.sleep(5)  # Wait before retry

        except Exception as e:
            print(f"⚠️  Error on attempt {attempt + 1}: {e}")
            if attempt == max_retries - 1:
                raise

    return None
```

### Tip 6: Performance Comparison

```python
async def compare_performance(urls):
    """Compare performance across multiple pages"""
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    results_comparison = []

    for url in urls:
        test_id = await bridge.start_test(url=url)
        results = await bridge.wait_for_results(test_id)

        if results:
            perf = results.get('performance', {})
            results_comparison.append({
                "url": url,
                "load_time": perf.get('loadComplete', 0),
                "resources": perf.get('resourceCount', 0),
                "size": perf.get('transferSize', 0)
            })

    # Sort by load time
    results_comparison.sort(key=lambda x: x['load_time'])

    print("\n📊 Performance Comparison\n")
    for result in results_comparison:
        print(f"URL: {result['url']}")
        print(f"  Load Time: {result['load_time']}ms")
        print(f"  Resources: {result['resources']}")
        print(f"  Size: {result['size']} bytes\n")

    await bridge.disconnect()
```

### Tip 7: Scheduled Testing

```python
import schedule
import time

async def daily_regression_test():
    """Run regression test suite"""
    # Your test suite here
    pass

# Schedule daily at 2 AM
schedule.every().day.at("02:00").do(lambda: asyncio.run(daily_regression_test()))

# Keep script running
while True:
    schedule.run_pending()
    time.sleep(60)
```

---

## Next Steps

### Learn More

- [API Reference](API_REFERENCE.md) - Complete API documentation
- [Deployment Guide](DEPLOYMENT_GUIDE.md) - Production setup
- [Operations Manual](OPERATIONS_MANUAL.md) - Day-to-day operations

### Advanced Topics

- Integration with CI/CD pipelines
- Custom result processors
- Performance optimization
- Security best practices

### Community

- Share your test templates
- Report issues and bugs
- Contribute improvements
- Request new features

---

**Document Version**: 1.0.0
**Last Updated**: 2025-10-10
**Need Help?** Check the [FAQ](#faq) or [Troubleshooting](#troubleshooting-common-issues) sections
