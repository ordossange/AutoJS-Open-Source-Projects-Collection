"""
Login Flow Test Example
Demonstrates testing a login form with the Claude Code Chrome Bridge
"""

import asyncio
from bridge_client import ClaudeCodeBridge
from datetime import datetime

async def main():
    print("🔐 Starting Login Flow Test Example\n")

    # Initialize bridge
    bridge = ClaudeCodeBridge()

    # Connect
    print("Connecting to bridge server...")
    if not await bridge.connect():
        print("❌ Failed to connect. Make sure the server is running.")
        return

    # Test configuration
    test_url = "http://localhost:3000/login"  # Change to your login page
    username = "testuser"
    password = "password123"

    print(f"\n📝 Test Configuration:")
    print(f"   URL: {test_url}")
    print(f"   Username: {username}")
    print(f"   Password: {'*' * len(password)}")

    # Define test actions
    actions = [
        # Fill username field
        {
            "type": "input",
            "selector": "#username",  # Change to match your form
            "value": username
        },

        # Fill password field
        {
            "type": "input",
            "selector": "#password",  # Change to match your form
            "value": password
        },

        # Click login button
        {
            "type": "click",
            "selector": "#login-button"  # Change to match your form
        },

        # Wait for redirect/response
        {
            "type": "wait",
            "ms": 2000
        }
    ]

    print(f"   Actions: {len(actions)} steps")

    # Start test
    test_id = await bridge.start_test(
        url=test_url,
        actions=actions,
        description="Login Flow Test"
    )

    if not test_id:
        print("❌ Failed to create test")
        await bridge.disconnect()
        return

    # Wait for results
    results = await bridge.wait_for_results(test_id, timeout=120)

    if results:
        print("\n📊 Analyzing Results...\n")

        # Check for errors
        has_errors = False
        if results.get("errors"):
            has_errors = True
            print(f"❌ JavaScript Errors Detected: {len(results['errors'])}")
            for error in results["errors"][:3]:  # Show first 3
                print(f"   - {error['message']}")

        # Check for failed network requests
        failed_requests = []
        if results.get("network"):
            failed_requests = [r for r in results["network"] if r.get("status", 200) >= 400]
            if failed_requests:
                has_errors = True
                print(f"❌ Failed Network Requests: {len(failed_requests)}")
                for req in failed_requests[:3]:
                    print(f"   - {req['status']} {req['url']}")

        # Check for console errors
        error_logs = []
        if results.get("logs"):
            error_logs = [log for log in results["logs"] if log.get("type") == "error"]
            if error_logs:
                print(f"⚠️  Console Errors: {len(error_logs)}")

        # Success summary
        if not has_errors:
            print("✅ Login test completed without critical errors!")
        else:
            print("\n⚠️  Login test completed with errors (see details above)")

        # Performance metrics
        if results.get("performance"):
            perf = results["performance"]
            print(f"\n⚡ Performance:")
            print(f"   Load Time: {perf.get('loadComplete', 0):.2f}ms")
            print(f"   Transfer Size: {perf.get('transferSize', 0) / 1024:.2f} KB")

        # Full report
        print("\n" + "=" * 70)
        report = bridge.format_results(results)
        print(report)

        # Save results
        timestamp = datetime.now().strftime("%Y%m%d_%H%M%S")
        filename = f"login_test_{timestamp}.txt"
        with open(filename, "w", encoding="utf-8") as f:
            f.write(report)
        print(f"\n💾 Full report saved to: {filename}")

    else:
        print("\n❌ Test timed out or failed")

    # Disconnect
    await bridge.disconnect()
    print("\n✨ Login test example completed!")

if __name__ == "__main__":
    print("\n" + "=" * 70)
    print("  LOGIN FLOW TEST")
    print("  Update selectors in the code to match your login form")
    print("=" * 70 + "\n")

    asyncio.run(main())
