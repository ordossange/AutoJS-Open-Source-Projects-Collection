#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
造一个「字体反爬」测试字体：
  把某个码位（假字）映射到另一个字（真字）的字形上。
  平台就是这么干的 —— DOM 里写「理埏」，字体把「埏」画成「想」。
用法：
  python3 tools/mkfont.py out.ttf 理想的实现是一个过程
不依赖 fontTools：手写 TTC 拆包 + cmap format 4 重写。
"""
import struct
import sys
import os


def u16(b, o):
    return struct.unpack('>H', b[o:o + 2])[0]


def u32(b, o):
    return struct.unpack('>I', b[o:o + 4])[0]


def tag(b, o):
    return b[o:o + 4].decode('latin1')


def read_tables(buf, off):
    """读一个 sfnt 的 table directory → {tag: (offset, length)}"""
    num = u16(buf, off + 4)
    out = {}
    for i in range(num):
        p = off + 12 + i * 16
        out[tag(buf, p)] = (u32(buf, p + 8), u32(buf, p + 12))
    return out, off


def sfnt_version(buf, off):
    return buf[off:off + 4]


def parse_cmap(buf, tables):
    """返回 {codepoint: gid}，优先 format 12，其次 format 4"""
    if 'cmap' not in tables:
        return {}
    base = tables['cmap'][0]
    n = u16(buf, base + 2)
    best = None
    for i in range(n):
        p = base + 4 + i * 8
        pid, eid, sub = u16(buf, p), u16(buf, p + 2), u32(buf, p + 4)
        fmt = u16(buf, base + sub)
        score = 0
        if fmt == 12:
            score = 3
        elif fmt == 4:
            score = 2 if (pid, eid) == (3, 1) else 1
        if score and (best is None or score > best[0]):
            best = (score, base + sub, fmt)
    if not best:
        return {}
    _, off, fmt = best
    m = {}
    if fmt == 12:
        ngroups = u32(buf, off + 12)
        for g in range(ngroups):
            p = off + 16 + g * 12
            s, e, gid = u32(buf, p), u32(buf, p + 4), u32(buf, p + 8)
            for c in range(s, min(e, s + 70000) + 1):
                m[c] = gid + (c - s)
    else:
        segx2 = u16(buf, off + 6)
        seg = segx2 // 2
        end_p = off + 14
        start_p = end_p + seg * 2 + 2
        delta_p = start_p + seg * 2
        range_p = delta_p + seg * 2
        for i in range(seg):
            end = u16(buf, end_p + i * 2)
            start = u16(buf, start_p + i * 2)
            delta = struct.unpack('>h', buf[delta_p + i * 2:delta_p + i * 2 + 2])[0]
            ro = u16(buf, range_p + i * 2)
            if start == 0xFFFF:
                continue
            for c in range(start, end + 1):
                if ro == 0:
                    m[c] = (c + delta) & 0xFFFF
                else:
                    gp = range_p + i * 2 + ro + (c - start) * 2
                    g = u16(buf, gp)
                    if g:
                        m[c] = (g + delta) & 0xFFFF
    return m


def build_cmap4(pairs):
    """pairs: [(code, gid)] → 完整 cmap 表（只含一个 format 4 子表）"""
    pairs = sorted(set(pairs))
    segs = [(c, g) for c, g in pairs if g]
    segs.append((0xFFFF, 0))
    n = len(segs)
    ends = b''.join(struct.pack('>H', c) for c, _ in segs)
    starts = b''.join(struct.pack('>H', c) for c, _ in segs)
    deltas = b''.join(struct.pack('>H', (g - c) & 0xFFFF) for c, g in segs)
    ranges = b''.join(struct.pack('>H', 0) for _ in segs)
    sub_len = 16 + n * 8
    sel = 0
    while (1 << (sel + 1)) <= n:
        sel += 1
    search = 2 * (1 << sel)
    sub = struct.pack('>HHHHHHH', 4, sub_len, 0, n * 2, search, sel, n * 2 - search)
    sub += ends + b'\x00\x00' + starts + deltas + ranges
    head = struct.pack('>HH', 0, 1) + struct.pack('>HHI', 3, 1, 12)
    return head + sub


def rebuild(buf, ver, tables, replace=None):
    """把 tables 重新打包成独立 sfnt；replace={tag: bytes} 可换表内容"""
    items = []
    for t, (off, ln) in tables.items():
        data = replace.get(t) if replace and t in replace else buf[off:off + ln]
        items.append((t, data))
    items.sort(key=lambda x: x[0])
    n = len(items)
    sel = 0
    while (1 << (sel + 1)) <= n:
        sel += 1
    search = 16 * (1 << sel)
    head = ver + struct.pack('>HHHH', n, search, sel, n * 16 - search)
    dir_size = 12 + n * 16
    body = b''
    offs = []
    cur = dir_size
    for t, data in items:
        while cur % 4:
            body += b'\x00'
            cur += 1
        offs.append((t, cur, len(data)))
        body += data
        cur += len(data)
    out = head
    for (t, o, ln), (_, data) in zip(offs, items):
        out += t.encode('latin1') + struct.pack('>III', 0, o, ln)
    return out + body


def pick_sc_font(buf):
    """从 TTC 里挑出 Noto Sans CJK SC（找不到就用第一个）"""
    if buf[:4] != b'ttcf':
        return 0
    num = u32(buf, 8)
    offs = [u32(buf, 12 + i * 4) for i in range(num)]
    for off in offs:
        tables, _ = read_tables(buf, off)
        if 'name' not in tables:
            continue
        nb = tables['name'][0]
        cnt, so = u16(buf, nb + 2), u16(buf, nb + 4)
        names = []
        for i in range(cnt):
            p = nb + 6 + i * 12
            pid, eid, lid, nid, ln, o = struct.unpack('>HHHHHH', buf[p:p + 12])
            if nid == 4 and pid == 3 and lid == 0x409:
                try:
                    names.append(buf[nb + so + o:nb + so + o + ln].decode('utf-16-be'))
                except Exception:
                    pass
        if any('SC' in x for x in names):
            return off
    return offs[0]


FAKE = ('埏堚埉墋峊彁埪壛奡弢怣恷惽掱暃栐梥榃檵殢汻沊泤洰涥湋溾滙潉澕濹灻炏焑煃熃燷牪猅玴琷瑔瓕畊疿皒盿砡硥碂磈祙禈秇稺竆筂箥簆粐糚絾緷縗罀羄耉肦脃腃膓臱舦艁芲苩茤莻萙葏蒬蔝薠蘳虖蛂螥蟞衟袾褈襔覂觔訆詚謼豜貒賥趝跁躂軙輈迗逽遾鄓醀釞鈭鉔銐鋘錗鍈鎅鏳鑖閄陙隓雔霋靊韕頍顡飀餀驛骽髛鬄魗鮘鰈鵄麅黂鼀齂')


def main():
    out = sys.argv[1] if len(sys.argv) > 1 else 'test/fonts/obf.ttf'
    text = sys.argv[2] if len(sys.argv) > 2 else '理想的实现是一个过程任何一种理想的实现都需要脚踏实地实践'
    src = '/usr/share/fonts/opentype/noto/NotoSansCJK-Regular.ttc'
    buf = open(src, 'rb').read()
    off = pick_sc_font(buf)
    tables, _ = read_tables(buf, off)
    cmap = parse_cmap(buf, tables)

    # 真字 → 假字（假字取自生僻字池，避开常用字表，模拟平台的做法）
    chars = []
    for c in text:
        if '\u4e00' <= c <= '\u9fa5' and c not in chars:
            chars.append(c)
    pairs, mapping = [], {}
    for i, c in enumerate(chars):
        gid = cmap.get(ord(c))
        if not gid:
            continue
        fake = FAKE[i % len(FAKE)]
        while fake in mapping.values():
            i += 1
            fake = FAKE[i % len(FAKE)]
        pairs.append((ord(fake), gid))
        mapping[fake] = c
    # ASCII 照常映射，别让数字和标点变豆腐块
    for c in range(0x20, 0x7F):
        g = cmap.get(c)
        if g:
            pairs.append((c, g))

    new_cmap = build_cmap4(pairs)
    data = rebuild(buf, sfnt_version(buf, off), tables, {'cmap': new_cmap})
    os.makedirs(os.path.dirname(out) or '.', exist_ok=True)
    open(out, 'wb').write(data)

    inv = {v: k for k, v in mapping.items()}
    fake_text = ''.join(inv.get(c, c) for c in text)
    print('font   :', out, len(data), 'bytes')
    print('true   :', text)
    print('fake   :', fake_text)
    print('pairs  :', len(mapping))
    import json
    print('map    :', json.dumps({k: v for k, v in list(mapping.items())}, ensure_ascii=False))


if __name__ == '__main__':
    main()
