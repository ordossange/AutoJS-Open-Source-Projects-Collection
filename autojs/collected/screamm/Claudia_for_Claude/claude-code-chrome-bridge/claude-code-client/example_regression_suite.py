"""
Regression Test Suite Example
Demonstrates running multiple tests in sequence
"""

import asyncio
from bridge_client import ClaudeCodeBridge
from datetime import datetime
import json

async def run_test(bridge, test_config):
    """Run a single test and return results"""
    print(f"\n{'=' * 70}")
    print(f"🧪 Test: {test_config['description']}")
    print(f"   URL: {test_config['url']}")
    print('=' * 70)

    test_id = await bridge.start_test(**test_config)

    if not test_id:
        return {"passed": False, "error": "Failed to create test"}

    results = await bridge.wait_for_results(test_id, timeout=120)

    if not results:
        return {"passed": False, "error": "Test timed out"}

    # Analyze results
    has_errors = bool(results.get("errors"))
    has_network_issues = any(
        r.get("status", 200) >= 400
        for r in results.get("network", [])
    )
    has_console_errors = any(
        log.get("type") == "error"
        for log in results.get("logs", [])
    )

    passed = not (has_errors or has_network_issues)

    # Summary
    if passed:
        print("✅ PASSED")
    else:
        print("❌ FAILED")
        if has_errors:
            print(f"   - {len(results['errors'])} JavaScript errors")
        if has_network_issues:
            failed = [r for r in results["network"] if r.get("status", 200) >= 400]
            print(f"   - {len(failed)} failed network requests")
        if has_console_errors:
            errors = [l for l in results["logs"] if l.get("type") == "error"]
            print(f"   - {len(errors)} console errors")

    return {
        "passed": passed,
        "results": results,
        "test_config": test_config
    }

async def main():
    print("🔬 Starting Regression Test Suite\n")

    # Initialize bridge
    bridge = ClaudeCodeBridge()

    print("Connecting to bridge server...")
    if not await bridge.connect():
        print("❌ Failed to connect. Make sure the server is running.")
        return

    # Define test suite
    test_suite = [
        {
            "url": "http://localhost:3000",
            "description": "Homepage Load Test",
            "actions": []
        },
        {
            "url": "http://localhost:3000/about",
            "description": "About Page Test",
            "actions": []
        },
        {
            "url": "http://localhost:3000/contact",
            "description": "Contact Page Test",
            "actions": [
                {"type": "input", "selector": "#name", "value": "Test User"},
                {"type": "input", "selector": "#email", "value": "test@example.com"}
            ]
        },
        {
            "url": "http://localhost:3000/search",
            "description": "Search Functionality Test",
            "actions": [
                {"type": "input", "selector": "#search", "value": "test query"},
                {"type": "click", "selector": "#search-button"},
                {"type": "wait", "ms": 2000}
            ]
        }
    ]

    print(f"\n📋 Test Suite: {len(test_suite)} tests")
    print(f"   Estimated time: ~{len(test_suite) * 2} minutes\n")

    # Run all tests
    results = []
    passed_count = 0
    failed_count = 0

    start_time = datetime.now()

    for i, test_config in enumerate(test_suite, 1):
        print(f"\n[{i}/{len(test_suite)}] Running test...")

        result = await run_test(bridge, test_config)
        results.append(result)

        if result.get("passed"):
            passed_count += 1
        else:
            failed_count += 1

        # Small delay between tests
        if i < len(test_suite):
            await asyncio.sleep(2)

    end_time = datetime.now()
    duration = (end_time - start_time).total_seconds()

    # Final summary
    print("\n" + "=" * 70)
    print("📊 REGRESSION TEST SUITE SUMMARY")
    print("=" * 70)
    print(f"\nTotal Tests: {len(test_suite)}")
    print(f"✅ Passed: {passed_count}")
    print(f"❌ Failed: {failed_count}")
    print(f"⏱️  Duration: {duration:.1f} seconds")
    print(f"📅 Completed: {end_time.strftime('%Y-%m-%d %H:%M:%S')}")

    # Overall result
    if failed_count == 0:
        print("\n🎉 ALL TESTS PASSED!")
    else:
        print(f"\n⚠️  {failed_count} TEST(S) FAILED")
        print("\nFailed tests:")
        for result in results:
            if not result.get("passed"):
                print(f"  - {result['test_config']['description']}")

    # Save detailed report
    timestamp = datetime.now().strftime("%Y%m%d_%H%M%S")
    report_file = f"regression_report_{timestamp}.txt"

    with open(report_file, "w", encoding="utf-8") as f:
        f.write("REGRESSION TEST SUITE REPORT\n")
        f.write("=" * 70 + "\n\n")
        f.write(f"Date: {end_time.strftime('%Y-%m-%d %H:%M:%S')}\n")
        f.write(f"Duration: {duration:.1f} seconds\n")
        f.write(f"Total: {len(test_suite)} | Passed: {passed_count} | Failed: {failed_count}\n")
        f.write("\n" + "=" * 70 + "\n\n")

        for i, result in enumerate(results, 1):
            test = result["test_config"]
            f.write(f"Test {i}: {test['description']}\n")
            f.write(f"URL: {test['url']}\n")
            f.write(f"Status: {'PASSED' if result.get('passed') else 'FAILED'}\n")

            if not result.get("passed") and result.get("results"):
                formatted = bridge.format_results(result["results"])
                f.write("\nDetails:\n")
                f.write(formatted)

            f.write("\n" + "-" * 70 + "\n\n")

    print(f"\n💾 Detailed report saved to: {report_file}")

    # Save results as JSON
    json_file = f"regression_results_{timestamp}.json"
    with open(json_file, "w", encoding="utf-8") as f:
        json.dump({
            "summary": {
                "total": len(test_suite),
                "passed": passed_count,
                "failed": failed_count,
                "duration": duration,
                "timestamp": end_time.isoformat()
            },
            "results": [
                {
                    "test": r["test_config"]["description"],
                    "passed": r.get("passed"),
                    "url": r["test_config"]["url"]
                }
                for r in results
            ]
        }, f, indent=2)

    print(f"💾 JSON results saved to: {json_file}")

    # Disconnect
    await bridge.disconnect()
    print("\n✨ Regression suite completed!\n")

if __name__ == "__main__":
    print("\n" + "=" * 70)
    print("  REGRESSION TEST SUITE")
    print("  Update URLs and selectors to match your application")
    print("=" * 70)

    asyncio.run(main())
