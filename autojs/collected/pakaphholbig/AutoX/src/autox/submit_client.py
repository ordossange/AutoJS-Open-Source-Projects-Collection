"""`autox submit` client — the sole agent->control interface (AX Section 6.1).

A thin blocking client over the mounted unix socket: send the envelope, block,
return the typed verdict. The agent talks to the control plane through this one
narrow door and nothing else.
"""
import json
import socket


def submit(sock_path, envelope, timeout=None) -> dict:
    s = socket.socket(socket.AF_UNIX, socket.SOCK_STREAM)
    s.settimeout(timeout)
    s.connect(str(sock_path))
    try:
        s.sendall(json.dumps(envelope).encode() + b"\n")
        buf = b""
        while not buf.endswith(b"\n"):
            chunk = s.recv(4096)
            if not chunk:
                break
            buf += chunk
        return json.loads(buf.decode())
    finally:
        s.close()
