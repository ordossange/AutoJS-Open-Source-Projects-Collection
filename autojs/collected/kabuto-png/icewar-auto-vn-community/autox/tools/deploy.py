#!/usr/bin/env python3
"""Assemble the AutoX.js project and push it to the phone.

Validates every manifest with the Python validators first (refuses on any
problem), then builds `<out>/icewar/` mirroring the repo layout the runtime
expects:

    icewar/project.json                 (from autox/runtime/autojs/project.json)
    icewar/version.json                 ({"version": "adb-<git sha12>[-dirty]"})
    icewar/runtime/autojs/*.js
    icewar/src/core/*.js
    icewar/config/{cycle,tutorial,observe-targets}.json, config/tasks/*.json
    icewar/resources/templates/vi/*.png
    icewar/replay-input.json, replay-frames/   (only with --replay DIR)

and pushes it to /sdcard/脚本/icewar (AutoX's script folder). `--run` starts
a script (default boot.js, the project entry) through AutoX's shortcut
activity; nothing is tapped by this tool.

    python3 autox/tools/deploy.py --no-push --out /tmp/autox
    python3 autox/tools/deploy.py --run
    python3 autox/tools/deploy.py --run replay.js
"""

from __future__ import annotations

import argparse
import json
import shutil
import subprocess
import sys
import tempfile
from pathlib import Path


ROOT = Path(__file__).resolve().parent.parent.parent
TEMPLATES = ROOT / "autox" / "resources" / "templates" / "vi"
PHONE_DIR = "/sdcard/脚本"
PROJECT = "icewar"
AUTOX_SHORTCUT = (
    "org.autojs.autoxjs.v6/org.autojs.autojs.external.shortcut.ShortcutActivity"
)
CONFIG_FILES = ("cycle.json", "tutorial.json", "observe-targets.json")
REPLACED = (
    "project.json", "runtime", "src", "config", "resources",
    "replay-input.json", "replay-frames", "replay-output.json", "version.json",
)  # fmt: skip


def validation_problems() -> list[str]:
    """Every problem in the cycle's task manifests and tutorial config."""
    validator = ROOT / "autox" / "tools" / "validate-configs.js"
    try:
        result = subprocess.run(
            ["node", str(validator)], cwd=ROOT, capture_output=True, text=True
        )
    except FileNotFoundError:
        return ["Node.js 20 or newer is required to validate the deployment"]
    if result.returncode == 0:
        return []
    output = "\n".join(part for part in (result.stderr.strip(), result.stdout.strip()) if part)
    return output.splitlines() or [f"config validator exited with {result.returncode}"]


def copy_glob(src: Path, pattern: str, dest: Path) -> int:
    dest.mkdir(parents=True, exist_ok=True)
    files = sorted(src.glob(pattern))
    for path in files:
        shutil.copy2(path, dest / path.name)
    return len(files)


def assemble(out: Path, replay: Path | None) -> Path:
    """Fresh `<out>/icewar` tree; returns its path."""
    project = out / PROJECT
    if project.exists():
        shutil.rmtree(project)
    project.mkdir(parents=True)
    shutil.copy2(ROOT / "autox" / "runtime" / "autojs" / "project.json", project / "project.json")
    copy_glob(ROOT / "autox" / "runtime" / "autojs", "*.js", project / "runtime" / "autojs")
    copy_glob(ROOT / "autox" / "src" / "core", "*.js", project / "src" / "core")
    (project / "config").mkdir()
    for name in CONFIG_FILES:
        shutil.copy2(ROOT / "autox" / "config" / name, project / "config" / name)
    copy_glob(ROOT / "autox" / "config" / "tasks", "*.json", project / "config" / "tasks")
    copy_glob(TEMPLATES, "*.png", project / "resources" / "templates" / "vi")
    if replay is not None:
        shutil.copy2(replay / "replay-input.json", project / "replay-input.json")
        copy_glob(replay / "replay-frames", "*.png", project / "replay-frames")
    return project



def adb_version() -> str:
    """`adb-<HEAD sha12>`, or `adb-community` outside a Git checkout."""
    revision = subprocess.run(
        ["git", "rev-parse", "--verify", "HEAD"], cwd=ROOT, capture_output=True, text=True
    )
    sha = revision.stdout.strip() if revision.returncode == 0 else "community"
    status = subprocess.run(
        ["git", "status", "--porcelain"], cwd=ROOT, capture_output=True, text=True
    )
    dirty = status.returncode == 0 and bool(status.stdout.strip())
    return f"adb-{sha[:12]}" + ("-dirty" if dirty else "")


def write_version(project: Path, version: str) -> Path:
    """`<project>/version.json` = {"version": version}; returns its path."""
    path = project / "version.json"
    path.write_text(json.dumps({"version": version}) + "\n", encoding="utf-8")
    return path


def adb(args: argparse.Namespace, *command: str) -> None:
    base = [args.adb_path] + (["-s", args.serial] if args.serial else [])
    subprocess.run(base + list(command), check=True)


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    parser.add_argument("--adb-path", default=str(Path.home() / ".local/bin/adb"))
    parser.add_argument("--serial", help="adb device serial")
    parser.add_argument("--out", type=Path, help="assembly dir (default: temp dir)")
    parser.add_argument("--no-push", action="store_true", help="assemble only")
    parser.add_argument(
        "--replay",
        type=Path,
        help="dir with replay-input.json + replay-frames/ (autox_replay_compare.py build)",
    )
    parser.add_argument(
        "--run",
        nargs="?",
        const="boot.js",
        choices=("boot.js", "main.js", "replay.js"),
        help="start this runtime script after pushing (default: boot.js)",
    )
    args = parser.parse_args()

    problems = validation_problems()
    if problems:
        for problem in problems:
            print(f"invalid: {problem}", file=sys.stderr)
        print("refusing to deploy", file=sys.stderr)
        return 1

    out = args.out or Path(tempfile.mkdtemp(prefix="autox-"))
    project = assemble(out, args.replay)
    write_version(project, adb_version())
    count = sum(1 for path in project.rglob("*") if path.is_file())
    print(f"assembled {project} ({count} files)")
    if args.no_push:
        if args.run:
            print("--run ignored with --no-push", file=sys.stderr)
        return 0

    # Fresh code/config (stale files of an older deploy would still load);
    # logs/ on the phone is kept
    stale = [f"{PHONE_DIR}/{PROJECT}/{name}" for name in REPLACED]
    adb(args, "shell", "rm", "-rf", *stale)
    adb(args, "shell", "mkdir", "-p", PHONE_DIR)
    adb(args, "push", str(project), f"{PHONE_DIR}/")
    print(f"pushed to {PHONE_DIR}/{PROJECT}")
    if args.run:
        script = f"{PHONE_DIR}/{PROJECT}/runtime/autojs/{args.run}"
        adb(args, "shell", "am", "start", "-n", AUTOX_SHORTCUT, "--es", "path", script)
        print(f"started {script}")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
