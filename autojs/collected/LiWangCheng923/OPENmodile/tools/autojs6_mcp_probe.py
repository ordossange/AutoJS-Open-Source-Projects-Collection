#!/usr/bin/env python3
"""Optional read-only AutoJs6 MCP compatibility probe, never an App dependency.

Requires mcp SDK 1.x, an authenticated USB-forwarded AutoJs6 plugin and manual pairing.
Does not send messages, click, take screenshots, upload or write node data.
"""
import argparse
import asyncio
import json
import os
import sys

async def run(args):
    from mcp import ClientSession
    from mcp.client.streamable_http import streamablehttp_client
    token = os.environ.get("AUTOJS6_MCP_TOKEN")
    if not token:
        raise SystemExit("Set AUTOJS6_MCP_TOKEN from the phone's plugin settings.")
    # Only a local ADB tunnel; do not send credentials to arbitrarily supplied hosts.
    url = "http://127.0.0.1:9637/mcp"
    async with streamablehttp_client(url, headers={"Authorization": "Bearer " + token}) as streams:
        async with ClientSession(streams[0], streams[1]) as session:
            await session.initialize()
            tools = {}
            cursor = None
            for _ in range(10):
                page = await session.list_tools(cursor=cursor) if cursor else await session.list_tools()
                tools.update({t.name: t for t in page.tools})
                cursor = page.nextCursor
                if not cursor:
                    break
            for name in ("ui_current_window","ui_dump","ui_find","ui_explain_selector","ui_wait_for"):
                if name in tools:
                    print(name, json.dumps(tools[name].inputSchema, ensure_ascii=False))
                else:
                    print(name, "UNAVAILABLE")
            if args.find_json is not None:
                if "ui_find" not in tools:
                    raise SystemExit("ui_find not available on this plugin build")
                payload = json.loads(args.find_json)
                if not isinstance(payload, dict):
                    raise SystemExit("Provide a JSON object matching ui_find inputSchema")
                result = await session.call_tool("ui_find", arguments=payload)
                # Results can contain personal data. Display locally only when requested.
                print(result.model_dump_json(exclude_none=True, indent=2))

def main():
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument("--find-json", help="Optional explicit ui_find arguments; prints local node results")
    args = ap.parse_args()
    try:
        asyncio.run(asyncio.wait_for(run(args), timeout=60))
    except ImportError:
        sys.exit('Install the MCP 1.x SDK: python -m pip install "mcp>=1.12,<2"')
    except TimeoutError:
        sys.exit("Timed out; check ADB forwarding, plugin status and pairing on the phone.")

if __name__ == "__main__":
    main()
