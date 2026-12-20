#!/usr/bin/env python3
"""Generate the launcher icon (crosshair on a green gradient) as a PNG.

Pure Python stdlib (zlib + struct) — no Pillow needed. Run from anywhere:

    python tools/make_icon.py

Writes icon.png (192x192) at the project root, which is referenced by
package.json / project.json for the AutoX.js APK build.
"""
import math
import os
import struct
import zlib


def png_chunk(typ, data):
    return (struct.pack(">I", len(data)) + typ + data
            + struct.pack(">I", zlib.crc32(typ + data) & 0xFFFFFFFF))


def make_icon(path, size):
    S = size
    cx = cy = S / 2.0
    R = S * 0.34            # crosshair ring radius
    ring_w = max(1.0, S * 0.02)
    line_w = max(1.0, S * 0.015)
    tick = R * 1.28         # cross line half-length
    cr = S * 0.20           # rounded-rect corner radius
    hx = S / 2.0 - cr       # rounded-rect half extents
    hy = S / 2.0 - cr

    raw = bytearray()
    for y in range(S):
        raw.append(0)       # filter: none
        yy = y + 0.5
        for x in range(S):
            xx = x + 0.5

            # Rounded-rect signed distance: inside <= 0, outside > 0.
            qx = abs(xx - cx) - hx
            qy = abs(yy - cy) - hy
            ax = max(qx, 0.0)
            ay = max(qy, 0.0)
            dist = math.hypot(ax, ay) + min(max(qx, qy), 0.0) - cr

            if dist > 0.0:
                r = g = b = a = 0
            else:
                t = yy / S
                r = int(16 + (0 - 16) * t)      # #10161d -> #00e676
                g = int(22 + (230 - 22) * t)
                b = int(29 + (118 - 29) * t)
                a = 255
                d = math.hypot(xx - cx, yy - cy)
                if abs(d - R) <= ring_w:
                    r, g, b = 230, 237, 243     # ring (near-white)
                if (abs(xx - cx) <= line_w and abs(yy - cy) <= tick) or \
                   (abs(yy - cy) <= line_w and abs(xx - cx) <= tick):
                    r, g, b = 230, 237, 243     # cross lines
                if d <= S * 0.055:
                    r, g, b = 0, 230, 118       # center dot
            raw += struct.pack("4B", r, g, b, a)

    png = b"\x89PNG\r\n\x1a\n"
    png += png_chunk(b"IHDR", struct.pack(">IIBBBBB", S, S, 8, 6, 0, 0, 0))
    png += png_chunk(b"IDAT", zlib.compress(bytes(raw), 9))
    png += png_chunk(b"IEND", b"")
    with open(path, "wb") as f:
        f.write(png)
    print("wrote %s (%d bytes, %dx%d)" % (path, len(png), S, S))


if __name__ == "__main__":
    here = os.path.dirname(os.path.abspath(__file__))
    root = os.path.dirname(here)
    make_icon(os.path.join(root, "icon.png"), 192)