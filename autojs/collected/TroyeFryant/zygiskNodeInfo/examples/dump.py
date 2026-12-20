#!/usr/bin/env python3
"""
最小客户端：通过 adb forward 把设备上的 127.0.0.1:PORT 映射到本机，然后取一帧节点。

用法：
    adb forward tcp:28900 tcp:28900
    python3 dump.py                     # 打印整帧 JSON
    python3 dump.py --find 立即购买      # 只打印文字含关键词的节点(含中心点坐标)
"""
import argparse
import json
import socket
import sys


def fetch(host: str, port: int, timeout: float = 2.0) -> dict:
    with socket.create_connection((host, port), timeout=timeout) as s:
        s.settimeout(timeout)
        chunks = []
        while True:
            b = s.recv(65536)
            if not b:
                break
            chunks.append(b)
    raw = b"".join(chunks).decode("utf-8", "replace")
    return json.loads(raw)


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--host", default="127.0.0.1")
    ap.add_argument("--port", type=int, default=28900)
    ap.add_argument("--find", default=None, help="只输出文字包含该子串的节点")
    args = ap.parse_args()

    data = fetch(args.host, args.port)
    nodes = data.get("nodes", [])
    print(f"# activity={data.get('activity','')}  pkg={data.get('pkg','')}  nodes={len(nodes)}",
          file=sys.stderr)

    if args.find:
        for n in nodes:
            t = n.get("t", "")
            if args.find in t:
                cx = (n["l"] + n["r"]) // 2
                cy = (n["tp"] + n["b"]) // 2
                print(f"({cx},{cy})  clk={n['clk']}  {t}")
    else:
        print(json.dumps(data, ensure_ascii=False, indent=2))


if __name__ == "__main__":
    main()
