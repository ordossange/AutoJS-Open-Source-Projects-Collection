#!/usr/bin/env python3
"""Tiny fake AutoJs6 v1.0.13 server for local validation.

It sends a device hello frame immediately after accepting a connection, then
prints every received JSON/bytes frame as JSON Lines. It is not an AutoJs6
emulator; it only validates transport, handshake, and outgoing payload shape.
"""
from __future__ import annotations

import argparse
import json
import socket
import struct
import sys

HEADER = struct.Struct(">ii")
TYPE_JSON = 1
TYPE_BYTES = 2


def pack_json(obj):
    payload = json.dumps(obj, ensure_ascii=False, separators=(",", ":")).encode("utf-8")
    return HEADER.pack(len(payload), TYPE_JSON) + payload


def recvall(conn, n):
    chunks = []
    remaining = n
    while remaining:
        chunk = conn.recv(remaining)
        if not chunk:
            return b"".join(chunks)
        chunks.append(chunk)
        remaining -= len(chunk)
    return b"".join(chunks)


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--host", default="127.0.0.1")
    ap.add_argument("--port", type=int, default=7347)
    args = ap.parse_args()

    hello = {
        "type": "hello",
        "data": {
            "device_name": "Fake AutoJs6",
            "device_id": "fake-device-id",
            "app_version": "6.7.0",
            "app_version_code": "3591",
        },
    }

    with socket.socket(socket.AF_INET, socket.SOCK_STREAM) as server:
        server.setsockopt(socket.SOL_SOCKET, socket.SO_REUSEADDR, 1)
        server.bind((args.host, args.port))
        server.listen(1)
        print(f"fake AutoJs6 server listening on {args.host}:{args.port}", flush=True)
        conn, addr = server.accept()
        with conn:
            print(json.dumps({"event": "accepted", "addr": addr}, ensure_ascii=False), flush=True)
            conn.sendall(pack_json(hello))
            while True:
                header = recvall(conn, 8)
                if len(header) < 8:
                    break
                length, frame_type = HEADER.unpack(header)
                payload = recvall(conn, length)
                if len(payload) < length:
                    break
                if frame_type == TYPE_JSON:
                    try:
                        obj = json.loads(payload.decode("utf-8"))
                    except Exception as exc:
                        obj = {"decode_error": str(exc), "text": payload.decode("utf-8", errors="replace")}
                    print(json.dumps({"frame_type": frame_type, "json": obj}, ensure_ascii=False), flush=True)
                else:
                    print(json.dumps({"frame_type": frame_type, "byte_length": len(payload)}, ensure_ascii=False), flush=True)


if __name__ == "__main__":
    main()
