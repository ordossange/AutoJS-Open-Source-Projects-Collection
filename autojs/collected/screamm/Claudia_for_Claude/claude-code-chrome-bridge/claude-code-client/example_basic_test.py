"""
Basic Test Example
Demonstrates simple page load testing with the Claude Code Chrome Bridge
"""

import asyncio
from bridge_client import ClaudeCodeBridge

async def main():
    print("🚀 Starting Basic Test Example\n")

    # Initialize bridge
    bridge = ClaudeCodeBridge()

    # Connect to bridge server
    print("Connecting to bridge server...")
    if not await bridge.connect():
        print("❌ Failed to connect. Make sure the server is running.")
        print("   Start server: cd server && npm start")
        return

    # Define test
    test_url = "https://example.com"

    print(f"\n📝 Test Configuration:")
    print(f"   URL: {test_url}")
    print(f"   Actions: None (simple page load)")

    # Start test
    test_id = await bridge.start_test(
        url=test_url,
        description="Basic Page Load Test"
    )

    if not test_id:
        print("❌ Failed to create test")
        await bridge.disconnect()
        return

    print(f"\n⏳ Test created: {test_id}")
    print(f"   Waiting for results...")

    # Wait for results (5 minute timeout)
    results = await bridge.wait_for_results(test_id, timeout=300)

    if results:
        print("\n✅ Test completed successfully!\n")

        # Format and display results
        report = bridge.format_results(results)
        print(report)

        # Save results to file
        filename = "basic_test_results.txt"
        with open(filename, "w", encoding="utf-8") as f:
            f.write(report)
        print(f"\n💾 Results saved to: {filename}")
    else:
        print("\n❌ Test timed out or failed")

    # Disconnect
    await bridge.disconnect()
    print("\n✨ Example completed!")

if __name__ == "__main__":
    asyncio.run(main())
