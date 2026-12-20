#!/usr/bin/env python3
"""Генерирует extension/icons/icon{16,48,128}.png (только stdlib): шахматная доска 4x4 с тёмным кругом."""
import struct, zlib, os

def png(size):
    light, dark, disc, ring = (238, 238, 210), (118, 150, 86), (30, 30, 30), (255, 255, 255)
    rows = []
    c = (size - 1) / 2
    for y in range(size):
        row = bytearray([0])
        for x in range(size):
            col = light if ((x * 4 // size) + (y * 4 // size)) % 2 == 0 else dark
            d = ((x - c) ** 2 + (y - c) ** 2) ** 0.5
            if d <= size * 0.30: col = disc
            elif d <= size * 0.36: col = ring
            row += bytes(col) + b'\xff'
        rows.append(bytes(row))
    raw = b''.join(rows)
    def chunk(t, d):
        body = t + d
        return struct.pack('>I', len(d)) + body + struct.pack('>I', zlib.crc32(body) & 0xffffffff)
    return (b'\x89PNG\r\n\x1a\n' + chunk(b'IHDR', struct.pack('>IIBBBBB', size, size, 8, 6, 0, 0, 0))
            + chunk(b'IDAT', zlib.compress(raw, 9)) + chunk(b'IEND', b''))

out = os.path.join(os.path.dirname(os.path.abspath(__file__)), '..', 'extension', 'icons')
os.makedirs(out, exist_ok=True)
for s in (16, 48, 128):
    with open(os.path.join(out, f'icon{s}.png'), 'wb') as f:
        f.write(png(s))
print('ok')
