"""Point d'entrée CLI du bot.

    python -m bot.main run [--first-launch]
    python -m bot.main ready | pause | resume
    python -m bot.main speed <adaptive|very_slow|slow|medium|fast|very_fast>
    python -m bot.main status
    python -m bot.main analyze <image.png> [--read]
    python -m bot.main config-get <chemin.pointé>
"""

from __future__ import annotations

import argparse
import asyncio
import json
import sys
import time
from pathlib import Path

from bot.config import Config, ConfigError
from bot.control import send_cli_command


def _cmd_run(cfg: Config, args: argparse.Namespace) -> int:
    from bot.runner import BotRunner

    runner = BotRunner(cfg, first_launch=bool(args.first_launch))
    try:
        asyncio.run(runner.run())
    except KeyboardInterrupt:
        return 130
    return 0


def _cmd_status(cfg: Config) -> int:
    path = cfg.data_dir / "state" / "status.json"
    if not path.exists():
        print("Aucun statut : le bot n'a pas encore tourné.")
        return 1
    data = json.loads(path.read_text(encoding="utf-8"))
    age = time.time() - float(data.get("at", 0))
    print(json.dumps(data, ensure_ascii=False, indent=2))
    if age > 30:
        print(f"\n⚠ statut vieux de {int(age)} s : le bot est probablement arrêté.")
    return 0


def _cmd_analyze(cfg: Config, image: str, read: bool) -> int:
    import cv2

    from bot.ocr.engine import create_engine
    from bot.vision.digits import DigitParams, read_grid
    from bot.vision.screens import ScreenAnalyzer

    img = cv2.imread(image, cv2.IMREAD_COLOR)
    if img is None:
        print(f"Image illisible : {image}", file=sys.stderr)
        return 2
    ocr = create_engine(cfg.s("ocr.engine"), cfg.s("ocr.tesseract_lang"))
    analysis = ScreenAnalyzer(cfg, ocr).analyze(img)
    out = analysis.to_dict()
    if read and analysis.grid is not None:
        reading = read_grid(img, analysis.grid, ocr, DigitParams.from_dict(cfg.section("digits")))
        out["values"] = reading.values()
        out["kinds"] = [[k.value for k in row] for row in reading.kinds()]
        out["min_confidence"] = round(reading.confidence, 3)
    print(json.dumps(out, ensure_ascii=False, indent=1))
    return 0


def main(argv: list[str] | None = None) -> int:
    parser = argparse.ArgumentParser(prog="bot", description="Sudoku Automate")
    sub = parser.add_subparsers(dest="cmd", required=True)
    run = sub.add_parser("run", help="lance le bot (attend PRÊT)")
    run.add_argument("--first-launch", action="store_true")
    for name in ("ready", "pause", "resume", "status"):
        sub.add_parser(name)
    sp = sub.add_parser("speed")
    sp.add_argument("tier")
    an = sub.add_parser("analyze", help="analyse hors ligne d'une capture")
    an.add_argument("image")
    an.add_argument("--read", action="store_true", help="lit aussi les chiffres")
    cg = sub.add_parser("config-get")
    cg.add_argument("path")
    args = parser.parse_args(argv)
    try:
        cfg = Config()
    except ConfigError as exc:
        print(f"Configuration invalide : {exc}", file=sys.stderr)
        return 2
    if args.cmd == "run":
        return _cmd_run(cfg, args)
    if args.cmd in ("ready", "pause", "resume"):
        path = send_cli_command(cfg.data_dir, args.cmd)
        print(f"Commande « {args.cmd} » déposée ({Path(path).name}) — prise en compte en < 1 s.")
        return 0
    if args.cmd == "speed":
        send_cli_command(cfg.data_dir, "set_speed", {"tier": args.tier})
        print(f"Vitesse demandée : {args.tier}")
        return 0
    if args.cmd == "status":
        return _cmd_status(cfg)
    if args.cmd == "analyze":
        return _cmd_analyze(cfg, args.image, args.read)
    if args.cmd == "config-get":
        try:
            value = cfg.get(args.path)
        except ConfigError as exc:
            print(str(exc), file=sys.stderr)
            return 1
        print(json.dumps(value, ensure_ascii=False) if isinstance(value, (dict, list)) else value)
        return 0
    return 1


if __name__ == "__main__":
    sys.exit(main())
