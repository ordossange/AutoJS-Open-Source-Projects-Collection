#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Auto-play "Football Game" (InterLink) lewat ADB.

    python3 bot.py --doctor    # cek adb + HP + config (exit 0 kalau siap)
    python3 bot.py --init      # bikin config.json dari resolusi HP yang nyambung
    python3 bot.py --shot      # simpan screenshot (buat kalibrasi manual)
    python3 bot.py --shots 20  # 20 tembakan lalu berhenti
    python3 bot.py --json      # output JSON-lines, buat dibaca AI agent

Butuh: Python 3.8+ dan `adb` di PATH (Android Platform Tools).
Tanpa package tambahan. Runbook buat agent: lihat AGENT.md.

Cara kerja: tiap putaran bot geser (swipe) dari posisi bola ke titik acak di
dalam mulut gawang, dengan jitter kecil di koordinat dan di jeda waktu supaya
kesempatan lolos di sela duri yang muter tetap kebuka.
"""

from __future__ import annotations

import argparse
import hashlib
import json
import random
import subprocess
import sys
import time
from pathlib import Path

HERE = Path(__file__).resolve().parent
CONFIG_PATH = HERE / "config.json"

# Titik bidik di dalam mulut gawang (fraksi 0..1 dari kotak "goal").
# Pojok atas dobel karena itu titik yang paling susah dijangkau kiper.
AIM_FRACTIONS = [
    (0.12, 0.15), (0.12, 0.15),
    (0.88, 0.15), (0.88, 0.15),
    (0.50, 0.10),
    (0.30, 0.15), (0.70, 0.15),
    (0.15, 0.85), (0.85, 0.85),
]

DEFAULT_CONFIG = {
    "ball": [0, 0],
    "goal": {"left": 0, "right": 0, "top": 0, "bottom": 0},
    "swipe_ms": 180,
    "cycle_s": 3.2,
    "cycle_jitter_s": 0.35,
    "jitter_px": 14,
    "static_limit": 5,
}


class Reporter:
    """Output buat manusia, atau JSON-lines buat AI agent (`--json`)."""

    def __init__(self, as_json=False):
        self.as_json = as_json

    def info(self, msg):
        if not self.as_json:
            print(msg, flush=True)

    def warn(self, msg):
        if self.as_json:
            print(json.dumps({"event": "warning", "message": msg}), flush=True)
        else:
            print("! " + msg, flush=True)

    def shot(self, n, src, dst, swipe_ms):
        if self.as_json:
            print(json.dumps({
                "event": "shot",
                "n": n,
                "from": [int(src[0]), int(src[1])],
                "to": [int(round(dst[0])), int(round(dst[1]))],
                "swipe_ms": int(swipe_ms),
            }), flush=True)
        else:
            print(
                "[%d] swipe (%d,%d) -> (%.0f,%.0f) %dms"
                % (n, src[0], src[1], dst[0], dst[1], swipe_ms),
                flush=True,
            )

    def result(self, kind, **fields):
        if self.as_json:
            fields["event"] = kind
            print(json.dumps(fields), flush=True)


class AdbError(RuntimeError):
    pass


# ---------------------------------------------------------------- adb helpers


def adb(args, serial=None, timeout=20):
    cmd = ["adb"]
    if serial:
        cmd += ["-s", serial]
    cmd += args
    try:
        proc = subprocess.run(
            cmd, stdout=subprocess.PIPE, stderr=subprocess.PIPE, timeout=timeout
        )
    except FileNotFoundError:
        raise AdbError(
            "adb nggak ketemu di PATH. Install Android Platform Tools: "
            "https://developer.android.com/tools/releases/platform-tools"
        )
    except subprocess.TimeoutExpired:
        raise AdbError("adb timeout: " + " ".join(cmd))
    if proc.returncode != 0:
        msg = proc.stderr.decode("utf-8", "replace").strip() or proc.stdout.decode(
            "utf-8", "replace"
        ).strip()
        raise AdbError(msg or ("adb gagal: " + " ".join(cmd)))
    return proc.stdout


def parse_size(serial):
    out = adb(["shell", "wm", "size"], serial).decode("utf-8", "replace")
    size = None
    for line in out.splitlines():
        if ":" not in line:
            continue
        value = line.split(":", 1)[1].strip().lower()
        if "x" not in value:
            continue
        w, h = value.split("x", 1)
        w, h = w.strip(), h.strip()
        if w.isdigit() and h.isdigit():
            # baris "Override size" (kalau ada) muncul terakhir -> itu yang menang
            size = (int(w), int(h))
    if not size:
        raise AdbError("nggak bisa baca resolusi layar:\n" + out)
    return size


def capture(serial):
    return adb(["exec-out", "screencap", "-p"], serial, timeout=30)


def swipe(serial, x1, y1, x2, y2, ms):
    adb(
        [
            "shell", "input", "swipe",
            str(int(x1)), str(int(y1)), str(int(x2)), str(int(y2)), str(int(ms)),
        ],
        serial,
    )


# ------------------------------------------------------------------- konfig


def load_config(path):
    if not path.exists():
        sys.exit(
            "config.json belum ada. Jalanin dulu:\n"
            "    python3 bot.py --init\n"
            "(HP harus nyambung dan `adb devices` nunjukin device-nya)"
        )
    cfg = dict(DEFAULT_CONFIG)
    cfg.update(json.loads(path.read_text()))
    goal = cfg["goal"]
    if goal["right"] <= goal["left"] or goal["bottom"] <= goal["top"]:
        sys.exit("config.json: kotak 'goal' kebalik / kosong. Cek left<right dan top<bottom.")
    return cfg


def save_config(cfg, path):
    path.write_text(json.dumps(cfg, indent=2) + "\n")


def build_aims(goal):
    l, r, t, b = goal["left"], goal["right"], goal["top"], goal["bottom"]
    return [(l + (r - l) * fx, t + (b - t) * fy) for fx, fy in AIM_FRACTIONS]


# ------------------------------------------------------------------- perintah


def cmd_doctor(serial, path, rep):
    """Cek semua syarat jalan. Return exit code: 0 siap, 1 ada masalah."""
    checks = []

    def add(name, ok, detail, fatal=True):
        checks.append({"check": name, "ok": bool(ok), "detail": detail, "fatal": fatal})

    devices = []
    try:
        out = adb(["devices"]).decode("utf-8", "replace")
        devices = [ln.split("\t")[0] for ln in out.splitlines()[1:] if "\tdevice" in ln]
        add(
            "device",
            bool(devices),
            ("device: " + ", ".join(devices)) if devices
            else "nggak ada device (adb devices kosong / unauthorized)",
        )
    except AdbError as exc:
        add("device", False, str(exc))

    target = serial or (devices[0] if devices else None)
    if target:
        try:
            model = adb(["shell", "getprop", "ro.product.model"], target).decode().strip()
            ver = adb(["shell", "getprop", "ro.build.version.release"], target).decode().strip()
            add("android", True, "%s, Android %s" % (model or "?", ver or "?"))
        except AdbError as exc:
            add("android", False, str(exc))

        try:
            w, h = parse_size(target)
            add("screen", True, "%dx%d" % (w, h))
        except AdbError as exc:
            add("screen", False, str(exc))

        try:
            dump = adb(["shell", "dumpsys", "window"], target).decode("utf-8", "replace")
            focus = ""
            for line in dump.splitlines():
                if "mCurrentFocus" in line:
                    focus = line.strip()
            add("foreground", True, focus or "nggak kebaca", fatal=False)
        except AdbError as exc:
            add("foreground", False, str(exc), fatal=False)

        try:
            power = adb(["shell", "dumpsys", "power"], target).decode("utf-8", "replace")
            if "mWakefulness" in power:
                awake = "mWakefulness=Awake" in power
                add("screen-on", awake, "layar nyala" if awake else "layar mati / terkunci")
            else:
                add("screen-on", True, "nggak bisa dicek di Android ini", fatal=False)
        except AdbError as exc:
            add("screen-on", False, str(exc), fatal=False)

    if path.exists():
        try:
            cfg = json.loads(path.read_text())
            goal = cfg.get("goal") or {}
            ok = (
                goal.get("right", 0) > goal.get("left", 0)
                and goal.get("bottom", 0) > goal.get("top", 0)
            )
            add("config", ok, "%s %s" % (path.name, "valid" if ok else ": kotak goal kebalik/kosong"))
        except ValueError as exc:
            add("config", False, "%s rusak: %s" % (path.name, exc))
    else:
        add("config", False, "%s belum ada (jalanin: python3 bot.py --init)" % path.name)

    failed = [c["check"] for c in checks if c["fatal"] and not c["ok"]]
    ready = not failed

    if rep.as_json:
        rep.result("doctor", ready=ready, checks=checks)
    else:
        for c in checks:
            rep.info("[%s] %-10s %s" % ("ok" if c["ok"] else "--", c["check"], c["detail"]))
        rep.info("")
        if ready:
            rep.info("Siap dipakai.")
        else:
            rep.info("Belum siap, benerin dulu: " + ", ".join(failed))
    return 0 if ready else 1


def cmd_init(serial, path, rep):
    w, h = parse_size(serial)
    cfg = dict(DEFAULT_CONFIG)
    cfg["ball"] = [round(w * 0.50), round(h * 0.80)]
    cfg["goal"] = {
        "left": round(w * 0.22),
        "right": round(w * 0.78),
        "top": round(h * 0.28),
        "bottom": round(h * 0.42),
    }
    save_config(cfg, path)
    rep.info("Layar %dx%d -> %s" % (w, h, path))
    rep.info("  bola : (%d, %d)" % (cfg["ball"][0], cfg["ball"][1]))
    rep.info(
        "  gawang: kiri=%d kanan=%d atas=%d bawah=%d"
        % (
            cfg["goal"]["left"], cfg["goal"]["right"],
            cfg["goal"]["top"], cfg["goal"]["bottom"],
        )
    )
    rep.info("\nCoba jalanin `python3 bot.py`. Kalau tembakannya meleset, lihat README bagian kalibrasi.")
    rep.result("init", config=str(path), width=w, height=h, ball=cfg["ball"], goal=cfg["goal"])


def cmd_shot(serial, rep):
    data = capture(serial)
    out = HERE / ("shot-%s.png" % time.strftime("%Y%m%d-%H%M%S"))
    out.write_bytes(data)
    w, h = parse_size(serial)
    rep.info("Screenshot disimpan: %s (layar %dx%d)" % (out, w, h))
    rep.result("shot_saved", path=str(out), width=w, height=h)


def cmd_play(cfg, serial, shots=0, dry=False, stop_on_static=False,
             max_seconds=0.0, rep=None):
    rep = rep or Reporter()
    aims = build_aims(cfg["goal"])
    bx, by = cfg["ball"]
    cycle = float(cfg["cycle_s"])
    cj = float(cfg["cycle_jitter_s"])
    jitter = float(cfg["jitter_px"])

    pool = []

    def next_aim():
        nonlocal pool
        if not pool:
            pool = aims[:]
            random.shuffle(pool)
        return pool.pop()

    count = 0
    last_hash = None
    same = 0
    started_all = time.time()

    while True:
        ax, ay = next_aim()
        ax += random.gauss(0, jitter)
        ay += random.gauss(0, jitter * 0.6)
        count += 1

        if dry:
            if rep.as_json:
                rep.result(
                    "dry_shot", n=count,
                    **{"from": [bx, by], "to": [int(round(ax)), int(round(ay))]}
                )
            else:
                rep.info("[%d] (dry-run) swipe (%d,%d) -> (%.0f,%.0f)" % (count, bx, by, ax, ay))
        else:
            swipe(serial, bx, by, ax, ay, cfg["swipe_ms"])
            rep.shot(count, (bx, by), (ax, ay), cfg["swipe_ms"])

        if shots and count >= shots:
            break
        if max_seconds and time.time() - started_all >= max_seconds:
            break

        wait = cycle + random.uniform(-cj, cj)
        started = time.time()

        if cfg["static_limit"] and not dry:
            try:
                digest = hashlib.md5(capture(serial)).hexdigest()
            except AdbError:
                digest = None
            if digest is not None:
                same = same + 1 if digest == last_hash else 0
                last_hash = digest
                if same >= cfg["static_limit"]:
                    rep.warn(
                        "layar nggak berubah %d putaran: game berhenti / ada iklan / game over"
                        % same
                    )
                    if stop_on_static:
                        break
                    same = 0

        sisa = wait - (time.time() - started)
        if sisa > 0:
            time.sleep(sisa)

    rep.result("done", shots=count, seconds=round(time.time() - started_all, 1))
    rep.info("Selesai. Total %d tembakan." % count)


def main():
    ap = argparse.ArgumentParser(description="Auto-play Football Game (InterLink) lewat ADB.")
    ap.add_argument("--serial", help="nomor device kalau disambung lebih dari satu (lihat `adb devices`)")
    ap.add_argument("--config", default=str(CONFIG_PATH), help="path config.json")
    ap.add_argument("--doctor", action="store_true", help="cek adb + HP + config, exit 0 kalau siap")
    ap.add_argument("--init", action="store_true", help="bikin config.json otomatis dari resolusi layar")
    ap.add_argument("--shot", action="store_true", help="simpan screenshot buat kalibrasi")
    ap.add_argument("--shots", type=int, default=0, help="berhenti setelah N tembakan (0 = terus)")
    ap.add_argument("--max-seconds", type=float, default=0.0, help="berhenti otomatis setelah N detik")
    ap.add_argument("--cycle", type=float, help="detik per putaran (override config)")
    ap.add_argument("--dry-run", action="store_true", help="cuma print, nggak nyentuh layar")
    ap.add_argument("--stop-on-static", action="store_true", help="berhenti kalau layar diam terus")
    ap.add_argument("--json", action="store_true", help="output JSON-lines, buat dibaca AI agent")
    ap.add_argument("--seed", type=int, help="seed random buat hasil yang bisa diulang")
    args = ap.parse_args()

    if args.seed is not None:
        random.seed(args.seed)

    path = Path(args.config)
    rep = Reporter(args.json)

    try:
        if args.doctor:
            sys.exit(cmd_doctor(args.serial, path, rep))
        if args.init:
            cmd_init(args.serial, path, rep)
            return
        if args.shot:
            cmd_shot(args.serial, rep)
            return

        cfg = load_config(path)
        if args.cycle:
            cfg["cycle_s"] = args.cycle
        rep.info(
            "Bola (%d,%d) -> gawang x:%d-%d y:%d-%d | putaran %.1fs"
            % (
                cfg["ball"][0], cfg["ball"][1],
                cfg["goal"]["left"], cfg["goal"]["right"],
                cfg["goal"]["top"], cfg["goal"]["bottom"],
                cfg["cycle_s"],
            )
        )
        rep.info("Ctrl+C buat berhenti.\n")
        cmd_play(
            cfg, args.serial, args.shots, args.dry_run,
            args.stop_on_static, args.max_seconds, rep,
        )
    except AdbError as exc:
        rep.warn("adb error: %s. HP udah nyambung? Cek `adb devices`." % exc)
        sys.exit(2)
    except KeyboardInterrupt:
        rep.info("\nDihentikan.")


if __name__ == "__main__":
    main()
