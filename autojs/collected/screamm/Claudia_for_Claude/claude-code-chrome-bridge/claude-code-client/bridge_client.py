"""
Claude Code Bridge Client
Connects Claude Code to the Chrome testing bridge
"""

import asyncio
import websockets
import json
import sys
import webbrowser
from datetime import datetime

class ClaudeCodeBridge:
    def __init__(self, server_url="ws://localhost:3000"):
        self.server_url = server_url
        self.ws = None
        self.connected = False
        self.test_results = {}

    async def connect(self):
        """Establish connection to bridge server"""
        try:
            self.ws = await websockets.connect(self.server_url)
            self.connected = True

            # Register as Claude Code client
            await self.ws.send(json.dumps({
                "type": "register_claude_code"
            }))

            # Wait for confirmation
            response = await self.ws.recv()
            data = json.loads(response)

            if data.get("type") == "registered":
                print("✓ Successfully connected to bridge server")
                print(f"  {data.get('message', '')}")
                return True
            else:
                print("✗ Failed to register with bridge server")
                return False

        except Exception as e:
            print(f"✗ Connection failed: {e}")
            self.connected = False
            return False

    async def start_test(self, url, actions=None, description="Web Application Test"):
        """
        Start a new test

        Args:
            url: URL of the website to test
            actions: List of actions to perform (optional)
            description: Test description

        Returns:
            test_id: Unique test identifier
        """
        if not self.connected:
            print("✗ Not connected to bridge server")
            return None

        test_data = {
            "type": "start_test",
            "url": url,
            "actions": actions or [],
            "description": description
        }

        print(f"\n🚀 Starting test: {description}")
        print(f"   URL: {url}")
        print(f"   Actions: {len(actions or [])} steps")

        await self.ws.send(json.dumps(test_data))

        # Wait for test_created confirmation
        response = await self.ws.recv()
        data = json.loads(response)

        if data.get("type") == "test_created":
            test_id = data.get("testId")
            print(f"✓ Test created: {test_id}")

            # Auto-open browser
            try:
                webbrowser.open('http://localhost:3000')
                print(f"✓ Webbläsaren öppnades automatiskt!")
            except Exception as e:
                print(f"⚠️  Kunde inte öppna webbläsare automatiskt: {e}")

            print(f"\n📋 Instruktioner för att köra testet:")
            print(f"   1. ✓ Webbläsare öppnad → http://localhost:3000")
            print(f"   2. Klicka på testet för att se instruktioner")
            print(f"   3. Öppna test-sidan (knapp finns på localhost:3000)")
            print(f"   4. Använd 'Claude for Chrome' extension på den öppnade sidan")
            print(f"   5. Be Claude utföra testinstruktionerna")
            print(f"   6. Kopiera Claudes rapport och klistra in på localhost:3000")
            print(f"   7. Klicka 'Skicka Resultat till Claude Code'")
            print(f"\n⏳ Väntar på resultat från Claude for Chrome...\n")
            return test_id
        else:
            print("✗ Failed to create test")
            return None

    async def wait_for_results(self, test_id, timeout=300):
        """
        Wait for test results

        Args:
            test_id: Test identifier
            timeout: Maximum wait time in seconds

        Returns:
            results: Test results dictionary
        """
        start_time = asyncio.get_event_loop().time()

        while True:
            if asyncio.get_event_loop().time() - start_time > timeout:
                print(f"✗ Timeout waiting for results ({timeout}s)")
                return None

            try:
                response = await asyncio.wait_for(self.ws.recv(), timeout=10)
                data = json.loads(response)

                if data.get("type") == "test_completed" and data.get("testId") == test_id:
                    print("✓ Test results received!")
                    results = data.get("results")
                    self.test_results[test_id] = results
                    return results

            except asyncio.TimeoutError:
                # Keep waiting
                continue
            except Exception as e:
                print(f"✗ Error waiting for results: {e}")
                return None

    def format_results(self, results):
        """
        Format test results for Claude Code analysis

        Args:
            results: Raw test results

        Returns:
            formatted_report: Human-readable report
        """
        report = []
        report.append("=" * 70)
        report.append("TEST RESULTS REPORT")
        report.append("=" * 70)
        report.append("")

        # Check for error in results
        if "error" in results:
            report.append("❌ TEST EXECUTION FAILED")
            report.append(f"Error: {results['error']}")
            if "stack" in results:
                report.append(f"\nStack Trace:\n{results['stack']}")
            return "\n".join(report)

        # Console Logs
        if "logs" in results and results["logs"]:
            report.append("📝 CONSOLE LOGS:")
            report.append("-" * 70)
            for log in results["logs"][:20]:  # Limit to first 20
                log_type = log.get("type", "log").upper()
                message = log.get("message") or str(log.get("args", ""))
                report.append(f"[{log_type}] {message}")

            if len(results["logs"]) > 20:
                report.append(f"... and {len(results['logs']) - 20} more log entries")
            report.append("")

        # Errors
        if "errors" in results and results["errors"]:
            report.append("❌ ERRORS DETECTED:")
            report.append("-" * 70)
            for i, error in enumerate(results["errors"], 1):
                report.append(f"\nError {i}:")
                report.append(f"  Message: {error.get('message', 'Unknown error')}")
                if "url" in error:
                    report.append(f"  File: {error['url']}")
                if "line" in error:
                    report.append(f"  Line: {error['line']}, Column: {error.get('column', '?')}")
                if "stack" in error and error["stack"]:
                    stack_frames = error["stack"].get("callFrames", [])[:3]
                    if stack_frames:
                        report.append(f"  Stack:")
                        for frame in stack_frames:
                            report.append(f"    at {frame.get('functionName', 'anonymous')} ({frame.get('url', '')}:{frame.get('lineNumber', '')})")
            report.append("")

        # Network Issues
        if "network" in results and results["network"]:
            # Find failed requests
            failed_requests = [r for r in results["network"] if r.get("status", 200) >= 400]
            if failed_requests:
                report.append("🌐 NETWORK ISSUES:")
                report.append("-" * 70)
                for req in failed_requests[:10]:
                    report.append(f"  {req.get('status')} - {req.get('url')}")
                report.append("")

            # Find slow requests
            slow_requests = [r for r in results["network"]
                           if r.get("timing") and
                           r["timing"].get("receiveHeadersEnd", 0) > 2000]
            if slow_requests:
                report.append("⏱️  SLOW REQUESTS (>2s):")
                report.append("-" * 70)
                for req in slow_requests[:5]:
                    duration = req["timing"].get("receiveHeadersEnd", 0) / 1000
                    report.append(f"  {duration:.2f}s - {req.get('url')}")
                report.append("")

        # Performance Metrics
        if "performance" in results and results["performance"]:
            perf = results["performance"]
            report.append("⚡ PERFORMANCE METRICS:")
            report.append("-" * 70)
            report.append(f"  DOM Content Loaded: {perf.get('domContentLoaded', 0):.2f}ms")
            report.append(f"  Load Complete: {perf.get('loadComplete', 0):.2f}ms")
            report.append(f"  DOM Interactive: {perf.get('domInteractive', 0):.2f}ms")
            report.append(f"  Transfer Size: {perf.get('transferSize', 0) / 1024:.2f} KB")
            report.append(f"  Resources Loaded: {perf.get('resourceCount', 0)}")
            report.append("")

        # Actions performed
        if "actions" in results and results["actions"]:
            report.append("✅ ACTIONS PERFORMED:")
            report.append("-" * 70)
            for action in results["actions"]:
                status = "✓" if action.get("success") else "✗"
                report.append(f"  {status} {action.get('action', 'unknown')}")
                if not action.get("success") and "error" in action:
                    report.append(f"     Error: {action['error']}")
            report.append("")

        # Summary
        report.append("=" * 70)
        report.append("SUMMARY")
        report.append("=" * 70)

        error_count = len(results.get("errors", []))
        log_count = len(results.get("logs", []))
        network_issues = len([r for r in results.get("network", []) if r.get("status", 200) >= 400])

        report.append(f"Total Errors: {error_count}")
        report.append(f"Total Logs: {log_count}")
        report.append(f"Network Issues: {network_issues}")

        if error_count == 0 and network_issues == 0:
            report.append("\n✅ Test passed with no critical issues!")
        else:
            report.append(f"\n⚠️  Test completed with {error_count} errors and {network_issues} network issues")

        report.append("=" * 70)

        return "\n".join(report)

    async def disconnect(self):
        """Close connection to bridge server"""
        if self.ws:
            await self.ws.close()
            self.connected = False
            print("\n✓ Disconnected from bridge server")

# Example usage
async def main():
    # Initialize bridge
    bridge = ClaudeCodeBridge()

    # Connect
    if not await bridge.connect():
        return

    # Define test
    test_url = "https://example.com"
    test_actions = [
        {"type": "click", "selector": "button.primary"},
        {"type": "wait", "ms": 1000},
        {"type": "input", "selector": "#search", "value": "test query"}
    ]

    # Start test
    test_id = await bridge.start_test(
        url=test_url,
        actions=test_actions,
        description="Example Website Test"
    )

    if test_id:
        # Wait for results
        results = await bridge.wait_for_results(test_id, timeout=300)

        if results:
            # Format and print results
            report = bridge.format_results(results)
            print(report)

            # Save to file
            timestamp = datetime.now().strftime("%Y%m%d_%H%M%S")
            filename = f"test_results_{timestamp}.txt"
            with open(filename, "w", encoding="utf-8") as f:
                f.write(report)
            print(f"\n💾 Results saved to: {filename}")

    # Disconnect
    await bridge.disconnect()

if __name__ == "__main__":
    asyncio.run(main())
