#!/usr/bin/env python3
"""Read a usage.jsonl written by the collectors and print what it costs you.

The interesting number is not the total. It is how much a call costs depending
on how long the agent sat idle before it: a cached prefix dies after a few
tens of minutes, and a quiet agent pays for it again on every wake-up.
"""
import json
import sys
from datetime import datetime

BUCKETS = [(1, "under 1 min"), (5, "1-5 min"), (30, "5-30 min"), (120, "30 min - 2 h"), (10 ** 9, "over 2 h")]


def load(path):
    rows = []
    with open(path, encoding="utf-8") as f:
        for line in f:
            line = line.strip()
            if line:
                rows.append(json.loads(line))
    for r in rows:
        r["_t"] = datetime.fromisoformat(r["t"].replace("Z", ""))
    rows.sort(key=lambda r: r["_t"])
    return rows


def bucket(gap_min):
    for limit, name in BUCKETS:
        if gap_min < limit:
            return name
    return BUCKETS[-1][1]


def main(path):
    rows = load(path)
    if not rows:
        print("no calls recorded yet")
        return

    # Models cache differently and cost differently. Mixing them into one table
    # averages away the very effect you came here to see.
    models = sorted({r.get("model", "unknown") for r in rows})
    if len(models) > 1:
        for m in models:
            print("=" * 60)
            print(m)
            print("=" * 60)
            report([r for r in rows if r.get("model") == m])
            print()
        return
    report(rows)


def report(rows):
    total = sum(r.get("cost", 0) for r in rows)
    tok_in = sum(r.get("in", 0) for r in rows)
    hit = sum(r.get("hit", 0) for r in rows)
    reasoning = sum(r.get("reasoning", 0) for r in rows)
    wasted = [r for r in rows if r.get("wasted")]

    span = (rows[-1]["_t"] - rows[0]["_t"]).total_seconds() / 86400
    print("calls        %d over %.1f days (%s .. %s)"
          % (len(rows), span, rows[0]["_t"].date(), rows[-1]["_t"].date()))
    print("spend        $%.4f, $%.5f per call" % (total, total / len(rows)))
    print("prefix cache %.0f%% of input tokens served from cache" % (hit / tok_in * 100 if tok_in else 0))
    if any(r.get("cost_src") == "estimated" for r in rows):
        print("             (cost estimated from a price table: this provider returns none,")
        print("              so the cache discount is unknown and these figures are an upper bound)")
    if reasoning:
        print("reasoning    %d tokens billed as output but never shown to you" % reasoning)
    if wasted:
        w = sum(r.get("cost", 0) for r in wasted)
        print("wasted       %d calls, $%.4f (%.0f%% of spend) paid for and thrown away"
              % (len(wasted), w, w / total * 100 if total else 0))

    # the idle tax: group each call by how long the agent was quiet before it
    groups = {}
    prev = None
    for r in rows:
        if prev is not None:
            gap = (r["_t"] - prev).total_seconds() / 60
            g = groups.setdefault(bucket(gap), {"n": 0, "cost": 0.0, "in": 0, "hit": 0})
            g["n"] += 1
            g["cost"] += r.get("cost", 0)
            g["in"] += r.get("in", 0)
            g["hit"] += r.get("hit", 0)
        prev = r["_t"]

    print("\nidle tax - cost of a call by how long the agent was quiet before it")
    print("%-14s %6s %12s %10s" % ("idle before", "calls", "$ per call", "cache hit"))
    order = [n for _, n in BUCKETS if n in groups]
    for name in order:
        g = groups[name]
        print("%-14s %6d %12.5f %9.0f%%"
              % (name, g["n"], g["cost"] / g["n"], g["hit"] / g["in"] * 100 if g["in"] else 0))

    # warm = the agent was busy (under 5 min since the last call), cold = the cache had time to die.
    # Compare by those boundaries, not by position in the list: the "5-30 min" bucket straddles
    # the TTL and averaging it into either side hides the effect.
    warm = [groups[n] for n in ("under 1 min", "1-5 min") if n in groups]
    cold = [groups[n] for n in ("30 min - 2 h", "over 2 h") if n in groups]
    if warm and cold:
        wc = sum(g["cost"] for g in warm) / sum(g["n"] for g in warm)
        cc = sum(g["cost"] for g in cold) / sum(g["n"] for g in cold)
        if wc:
            print("\na call after a long silence costs %.1fx a call in a busy stretch" % (cc / wc))


if __name__ == "__main__":
    main(sys.argv[1] if len(sys.argv) > 1 else "usage.jsonl")