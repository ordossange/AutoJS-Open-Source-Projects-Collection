# Usage Guide

Practical examples and common use cases for Claude Code Chrome Bridge.

## Table of Contents

1. [Basic Testing](#basic-testing)
2. [Common Test Patterns](#common-test-patterns)
3. [Advanced Scenarios](#advanced-scenarios)
4. [Integration with Claude Code](#integration-with-claude-code)
5. [Best Practices](#best-practices)

---

## Basic Testing

### Simple Page Load Test

Test basic page loading and console output:

```python
import asyncio
from bridge_client import ClaudeCodeBridge

async def test_page_load():
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    test_id = await bridge.start_test(
        url="https://example.com",
        description="Simple Page Load Test"
    )

    results = await bridge.wait_for_results(test_id)
    report = bridge.format_results(results)
    print(report)

    await bridge.disconnect()

asyncio.run(test_page_load())
```

### Click Button Test

Test button interaction:

```python
async def test_button_click():
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    test_id = await bridge.start_test(
        url="https://example.com",
        actions=[
            {"type": "click", "selector": "#submit-button"}
        ],
        description="Button Click Test"
    )

    results = await bridge.wait_for_results(test_id)
    print(bridge.format_results(results))

    await bridge.disconnect()

asyncio.run(test_button_click())
```

### Form Input Test

Test form filling:

```python
async def test_form_input():
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    test_id = await bridge.start_test(
        url="https://example.com/contact",
        actions=[
            {"type": "input", "selector": "#name", "value": "Test User"},
            {"type": "input", "selector": "#email", "value": "test@example.com"},
            {"type": "input", "selector": "#message", "value": "This is a test message"},
            {"type": "click", "selector": "#submit"}
        ],
        description="Contact Form Test"
    )

    results = await bridge.wait_for_results(test_id)
    print(bridge.format_results(results))

    await bridge.disconnect()

asyncio.run(test_form_input())
```

---

## Common Test Patterns

### Login Flow

Test authentication:

```python
async def test_login():
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    test_id = await bridge.start_test(
        url="http://localhost:3000/login",
        actions=[
            # Enter username
            {"type": "input", "selector": "#username", "value": "testuser"},

            # Enter password
            {"type": "input", "selector": "#password", "value": "password123"},

            # Click login button
            {"type": "click", "selector": "#login-button"},

            # Wait for redirect
            {"type": "wait", "ms": 2000}
        ],
        description="User Login Flow"
    )

    results = await bridge.wait_for_results(test_id, timeout=60)

    if results:
        report = bridge.format_results(results)

        # Check for errors
        if results.get("errors"):
            print("❌ Login failed with errors:")
            for error in results["errors"]:
                print(f"  - {error['message']}")
        else:
            print("✅ Login successful")

        print("\n" + report)

    await bridge.disconnect()

asyncio.run(test_login())
```

### Search Functionality

Test search features:

```python
async def test_search():
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    test_id = await bridge.start_test(
        url="https://example.com",
        actions=[
            # Open search
            {"type": "click", "selector": "#search-icon"},

            # Wait for search box
            {"type": "wait", "ms": 500},

            # Enter search query
            {"type": "input", "selector": "#search-input", "value": "test query"},

            # Submit search
            {"type": "click", "selector": "#search-submit"},

            # Wait for results
            {"type": "wait", "ms": 2000}
        ],
        description="Search Functionality Test"
    )

    results = await bridge.wait_for_results(test_id)
    print(bridge.format_results(results))

    await bridge.disconnect()

asyncio.run(test_search())
```

### Navigation Test

Test multi-page navigation:

```python
async def test_navigation():
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    test_id = await bridge.start_test(
        url="https://example.com",
        actions=[
            # Navigate to About page
            {"type": "click", "selector": "a[href='/about']"},
            {"type": "wait", "ms": 1000},

            # Navigate to Services
            {"type": "click", "selector": "a[href='/services']"},
            {"type": "wait", "ms": 1000},

            # Navigate to Contact
            {"type": "click", "selector": "a[href='/contact']"},
            {"type": "wait", "ms": 1000}
        ],
        description="Multi-Page Navigation Test"
    )

    results = await bridge.wait_for_results(test_id)

    # Check network requests
    if results and "network" in results:
        print(f"Total network requests: {len(results['network'])}")

        # Check for failed requests
        failed = [r for r in results["network"] if r.get("status", 200) >= 400]
        if failed:
            print(f"❌ {len(failed)} failed requests:")
            for req in failed:
                print(f"  {req['status']} - {req['url']}")

    print("\n" + bridge.format_results(results))

    await bridge.disconnect()

asyncio.run(test_navigation())
```

---

## Advanced Scenarios

### Performance Testing

Analyze page performance:

```python
async def test_performance():
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    test_id = await bridge.start_test(
        url="https://example.com",
        description="Performance Analysis Test"
    )

    results = await bridge.wait_for_results(test_id)

    if results and "performance" in results:
        perf = results["performance"]

        print("⚡ Performance Metrics:")
        print(f"  DOM Content Loaded: {perf.get('domContentLoaded', 0):.2f}ms")
        print(f"  Load Complete: {perf.get('loadComplete', 0):.2f}ms")
        print(f"  Transfer Size: {perf.get('transferSize', 0) / 1024:.2f} KB")
        print(f"  Resources: {perf.get('resourceCount', 0)}")

        # Performance thresholds
        if perf.get('loadComplete', 0) > 3000:
            print("\n⚠️  Warning: Page load time exceeds 3 seconds")

        if perf.get('transferSize', 0) > 1000000:
            print("\n⚠️  Warning: Transfer size exceeds 1MB")

    await bridge.disconnect()

asyncio.run(test_performance())
```

### Error Detection

Focus on error detection:

```python
async def test_error_detection():
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    test_id = await bridge.start_test(
        url="https://example.com",
        actions=[
            {"type": "click", "selector": "#trigger-error"}
        ],
        description="Error Detection Test"
    )

    results = await bridge.wait_for_results(test_id)

    if results:
        # Check for JavaScript errors
        if results.get("errors"):
            print(f"❌ Found {len(results['errors'])} JavaScript errors:")
            for i, error in enumerate(results["errors"], 1):
                print(f"\n{i}. {error['message']}")
                print(f"   Location: {error.get('url', 'unknown')}:{error.get('line', '?')}")

        # Check for console errors
        if results.get("logs"):
            error_logs = [log for log in results["logs"] if log.get("type") == "error"]
            if error_logs:
                print(f"\n❌ Found {len(error_logs)} console errors:")
                for log in error_logs:
                    print(f"  - {log['message']}")

        # Check for network errors
        if results.get("network"):
            failed_requests = [r for r in results["network"] if r.get("status", 200) >= 400]
            if failed_requests:
                print(f"\n❌ Found {len(failed_requests)} failed network requests:")
                for req in failed_requests:
                    print(f"  {req['status']} - {req['url']}")

    await bridge.disconnect()

asyncio.run(test_error_detection())
```

### Multi-Step Workflow

Test complex workflows:

```python
async def test_checkout_flow():
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    test_id = await bridge.start_test(
        url="http://localhost:3000/shop",
        actions=[
            # Browse products
            {"type": "click", "selector": ".product-card:first-child"},
            {"type": "wait", "ms": 1000},

            # Add to cart
            {"type": "click", "selector": "#add-to-cart"},
            {"type": "wait", "ms": 500},

            # Go to cart
            {"type": "click", "selector": "#cart-icon"},
            {"type": "wait", "ms": 1000},

            # Proceed to checkout
            {"type": "click", "selector": "#checkout-button"},
            {"type": "wait", "ms": 1000},

            # Fill shipping info
            {"type": "input", "selector": "#shipping-name", "value": "Test User"},
            {"type": "input", "selector": "#shipping-address", "value": "123 Test St"},
            {"type": "input", "selector": "#shipping-city", "value": "Test City"},
            {"type": "input", "selector": "#shipping-zip", "value": "12345"},

            # Continue
            {"type": "click", "selector": "#continue-button"},
            {"type": "wait", "ms": 1000}
        ],
        description="E-commerce Checkout Flow Test"
    )

    results = await bridge.wait_for_results(test_id, timeout=120)
    print(bridge.format_results(results))

    await bridge.disconnect()

asyncio.run(test_checkout_flow())
```

---

## Integration with Claude Code

### Auto-Fix Workflow

Use test results to guide fixes:

```python
async def auto_test_and_fix():
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    # Run test
    test_id = await bridge.start_test(
        url="http://localhost:3000",
        description="Pre-Fix Test"
    )

    results = await bridge.wait_for_results(test_id)

    if results and results.get("errors"):
        print("🔍 Errors detected. Analysis:")

        for error in results["errors"]:
            print(f"\n❌ {error['message']}")
            print(f"   File: {error.get('url', 'unknown')}")
            print(f"   Line: {error.get('line', '?')}")

            # Here Claude Code can analyze and fix
            print("\n💡 Claude Code can now:")
            print("   1. Analyze the error")
            print("   2. Locate the file and line")
            print("   3. Apply a fix")
            print("   4. Re-run the test")

    await bridge.disconnect()

asyncio.run(auto_test_and_fix())
```

### Regression Testing

Run tests before committing:

```python
async def regression_test_suite():
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    tests = [
        {
            "url": "http://localhost:3000",
            "description": "Homepage Load Test"
        },
        {
            "url": "http://localhost:3000/login",
            "description": "Login Page Test"
        },
        {
            "url": "http://localhost:3000/dashboard",
            "description": "Dashboard Test"
        }
    ]

    all_passed = True

    for test_config in tests:
        print(f"\n🧪 Running: {test_config['description']}")

        test_id = await bridge.start_test(**test_config)
        results = await bridge.wait_for_results(test_id, timeout=60)

        if results:
            has_errors = bool(results.get("errors"))
            has_network_issues = any(
                r.get("status", 200) >= 400
                for r in results.get("network", [])
            )

            if has_errors or has_network_issues:
                print(f"❌ FAILED: {test_config['description']}")
                all_passed = False
            else:
                print(f"✅ PASSED: {test_config['description']}")

    if all_passed:
        print("\n✅ All regression tests passed!")
    else:
        print("\n❌ Some tests failed. Review output above.")

    await bridge.disconnect()

asyncio.run(regression_test_suite())
```

---

## Best Practices

### 1. Use Descriptive Test Names

```python
# Good
description="User Login with Valid Credentials"

# Bad
description="Test 1"
```

### 2. Add Appropriate Waits

```python
actions=[
    {"type": "click", "selector": "#button"},
    {"type": "wait", "ms": 1000},  # Wait for animation/response
    {"type": "input", "selector": "#field", "value": "text"}
]
```

### 3. Use Specific Selectors

```python
# Good - specific and stable
{"type": "click", "selector": "#submit-button"}
{"type": "click", "selector": "button[data-testid='submit']"}

# Bad - generic and brittle
{"type": "click", "selector": "button"}
{"type": "click", "selector": ".btn"}
```

### 4. Handle Timeouts

```python
results = await bridge.wait_for_results(test_id, timeout=120)

if results is None:
    print("❌ Test timed out")
    # Handle timeout scenario
```

### 5. Check Connection Status

```python
connected = await bridge.connect()

if not connected:
    print("❌ Failed to connect to bridge server")
    return

# Proceed with tests
```

### 6. Save Test Results

```python
results = await bridge.wait_for_results(test_id)

if results:
    # Save formatted report
    report = bridge.format_results(results)
    timestamp = datetime.now().strftime("%Y%m%d_%H%M%S")
    filename = f"test_report_{timestamp}.txt"

    with open(filename, "w") as f:
        f.write(report)

    # Save raw results as JSON
    with open(f"test_raw_{timestamp}.json", "w") as f:
        json.dump(results, f, indent=2)
```

### 7. Clean Up Resources

```python
try:
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    # Run tests...

finally:
    await bridge.disconnect()
```

### 8. Test Local Development First

```python
# Test local development environment first
test_id = await bridge.start_test(
    url="http://localhost:3000",  # Local first
    description="Local Development Test"
)

# Then test staging/production
```

---

## Troubleshooting Tests

### Selector Not Found

```python
# Add wait before action
actions=[
    {"type": "wait", "ms": 2000},
    {"type": "click", "selector": "#dynamic-element"}
]
```

### Test Takes Too Long

```python
# Increase timeout
results = await bridge.wait_for_results(test_id, timeout=300)
```

### Inconsistent Results

```python
# Add stabilization waits
actions=[
    {"type": "click", "selector": "#button"},
    {"type": "wait", "ms": 1500},  # Wait for DOM updates
    {"type": "input", "selector": "#field", "value": "text"}
]
```

---

## Next Steps

- Review [API Reference](API.md) for detailed API documentation
- Check [Setup Guide](SETUP.md) for configuration options
- Experiment with custom test scenarios for your application
