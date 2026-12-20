"""`autox` command-line interface: init | run | submit | doctor.

`ax` is a deprecated alias that warns and forwards to `autox`.
"""
import argparse
import hashlib
import os
import shutil
import socket
import subprocess
import sys
import time
from pathlib import Path

from . import config, control, gitutil
from .control import Budgets, ControlPlane, serve_loop
from .ledger import Ledger
from .submit_client import submit as _submit

CANONICAL_GITIGNORE = "out/\n__pycache__/\n*.safetensors\n*.pyc\n"


# --- helpers ------------------------------------------------------------------

def _paths(project):
    project = Path(project).resolve()
    adir = project / ".autox"
    return project, adir, {
        "canonical": adir / "canonical",
        "worktree": adir / "worktree",
        "data": adir / "data",
        "state": adir / "state",
        "work": adir / "run",
        "sock": adir / "autox.sock",
    }


def _load_cfg(project):
    toml = Path(project).resolve() / "autox.toml"
    if not toml.exists():
        raise SystemExit(f"no autox.toml in {project}")
    return config.load(toml)


def _fmt(v):
    sid = v.get("sub_id", "?")
    verdict = v.get("verdict", "?")
    if "score" in v and v["score"] is not None:
        tail = f"val_bpb={v['score']:.4f}"
    elif v.get("error"):
        tail = f"{v['error']}: {v.get('detail','')}"
    else:
        tail = v.get("detail", "")
    stop = f"  [stop: {v['stop']}]" if v.get("stop") else ""
    return f"  {sid:<4} {verdict:<16} {tail}{stop}"


# --- init ---------------------------------------------------------------------

def init(project):
    project, adir, p = _paths(project)
    cfg = _load_cfg(project)
    if adir.exists():
        shutil.rmtree(adir)

    # 1. canonical repo: copy source files, commit.
    canonical = p["canonical"]
    canonical.mkdir(parents=True)
    sources = set(cfg.editable) | set(cfg.protected) | {
        f"{cfg.module}.py", "program.md", "autox.toml"}
    for rel in sources:
        src = project / rel
        if not src.exists():
            continue
        dst = canonical / rel
        if src.is_dir():
            shutil.copytree(src, dst)
        else:
            dst.parent.mkdir(parents=True, exist_ok=True)
            shutil.copy2(src, dst)
    (canonical / ".gitignore").write_text(CANONICAL_GITIGNORE)
    gitutil.init_canonical(canonical)
    head = gitutil.commit_all(canonical, "seed")

    # 2. agent worktree (no hidden data).
    gitutil.export_worktree(canonical, p["worktree"])

    # 3. carve data splits into the control-only data dir (never in the worktree).
    p["data"].mkdir(parents=True)
    corpus = f'"{cfg.corpus}"' if cfg.corpus else "None"
    code = (f"import prepare; prepare.carve(r'{p['data']}', "
            f"corpus_path={corpus}, max_bytes={cfg.max_bytes})")
    r = subprocess.run([sys.executable, "-c", code], cwd=canonical,
                       capture_output=True, text=True)
    if r.returncode:
        raise SystemExit(f"data carve failed:\n{r.stderr}")

    print(f"initialized {adir}")
    print(f"  canonical  {canonical}  (HEAD {head[:8]})")
    print(f"  worktree   {p['worktree']}  (editable: {cfg.editable})")
    print(f"  data       {p['data']}  (hidden val/test are control-only)")
    doctor(project)


# --- run ----------------------------------------------------------------------

def _spawn_researcher(cfg, worktree, canonical, sock_path):
    if cfg.adapter != "mock":
        raise SystemExit(f"adapter '{cfg.adapter}' not supported in v1 (use 'mock')")
    env = os.environ.copy()
    env.update(AUTOX_SOCK=str(sock_path), AUTOX_WORKTREE=str(worktree),
               AUTOX_SEED=str(canonical))
    mock = Path(__file__).with_name("mock_agent.py")
    return subprocess.Popen([sys.executable, str(mock)], env=env)


def run(project):
    project, adir, p = _paths(project)
    if not p["canonical"].exists():
        raise SystemExit("not initialized — run `autox init` first")
    cfg = _load_cfg(project)
    run_id = time.strftime("run-%Y%m%d-%H%M%S") + f"-{os.getpid()}"
    ledger = Ledger(p["state"], run_id)
    cp = ControlPlane(
        cfg, canonical=p["canonical"], worktree=p["worktree"], ledger=ledger,
        workdir=p["work"] / run_id, train_path=p["data"] / "train.bin",
        val_path=p["data"] / "val.bin", test_path=p["data"] / "test.bin",
    )
    budgets = Budgets(cfg)

    # Score the untouched seed once so `best` starts at the seed's score; the
    # first submission must then actually beat the seed to be accepted.
    base = cp.score_baseline()
    print(f"baseline (seed): "
          f"{('val_bpb=%.4f' % base.score) if base.ok else 'unscored (%s)' % base.error}")

    # short path: AF_UNIX names are capped near 104 chars on macOS
    sock_path = Path(f"/tmp/autox-{os.getpid()}.sock")
    if sock_path.exists():
        sock_path.unlink()
    server = socket.socket(socket.AF_UNIX, socket.SOCK_STREAM)
    server.bind(str(sock_path))
    server.listen(1)

    print(f"run {run_id}  (feedback={cfg.feedback}, "
          f"max_loops={cfg.max_loops}, train_seconds={cfg.train_seconds})")
    proc = _spawn_researcher(cfg, p["worktree"], p["canonical"], sock_path)
    try:
        serve_loop(cp, budgets, server, lambda: proc.poll() is None,
                   log=lambda v: print(_fmt(v)))
    finally:
        if proc.poll() is None:
            proc.terminate()
        server.close()
        sock_path.unlink(missing_ok=True)

    best = ledger.best()
    print(f"\nbest: {('val_bpb=%.4f @ %s' % (best['score'], best['sub_id'])) if best else 'none'}")
    reason = budgets.tripped()
    if reason:
        print(f"stopped on budget: {reason}")

    # hidden.test scored once, at run end (never fed back to the researcher).
    tr = cp.score_test_once()
    print(f"hidden.test: {('val_bpb=%.4f' % tr.score) if tr.ok else tr.error}")

    return {
        "run_id": run_id,
        "best": best,
        "rows": ledger.rows(),
        "budget_tripped": reason,
        "test": tr.score if tr.ok else None,
    }


# --- submit / doctor ----------------------------------------------------------

def submit(note, cost):
    sock = os.environ.get("AUTOX_SOCK")
    if not sock:
        raise SystemExit("AUTOX_SOCK not set — `autox submit` runs inside a session")
    verdict = _submit(sock, {"note": note, "cost_usd": cost})
    print(verdict)
    return verdict


def _sha(path):
    return hashlib.sha256(Path(path).read_bytes()).hexdigest()


def doctor(project):
    project, adir, p = _paths(project)
    cfg = _load_cfg(project)          # raises on invalid config
    checks = []

    wt = p["worktree"]
    hidden_leak = [n for n in ("val.bin", "test.bin")
                   if list(wt.rglob(n))] if wt.exists() else []
    checks.append(("no hidden val/test in agent worktree", not hidden_leak))

    data = p["data"]
    if data.exists():
        hashes = {n: _sha(data / f"{n}.bin") for n in ("train", "proxy", "val", "test")
                  if (data / f"{n}.bin").exists()}
        checks.append(("data splits disjoint by content hash",
                       len(set(hashes.values())) == len(hashes)))
    checks.append(("epsilon > 0", cfg.epsilon > 0))
    checks.append(("editable/protected disjoint",
                   not (set(cfg.editable) & set(cfg.protected))))

    ok = all(c[1] for c in checks)
    print("doctor:")
    for name, passed in checks:
        print(f"  [{'PASS' if passed else 'FAIL'}] {name}")
    if not ok:
        raise SystemExit("doctor found problems")


# --- entry points -------------------------------------------------------------

def build_parser():
    p = argparse.ArgumentParser(prog="autox")
    sub = p.add_subparsers(dest="command", required=True)
    for name in ("init", "run", "doctor"):
        sp = sub.add_parser(name)
        sp.add_argument("--project", default=".")
    ps = sub.add_parser("submit")
    ps.add_argument("-m", "--note", default="")
    ps.add_argument("--cost", type=float, default=0.0)
    return p


def main(argv=None):
    args = build_parser().parse_args(argv)
    if args.command == "init":
        init(args.project)
    elif args.command == "run":
        run(args.project)
    elif args.command == "doctor":
        doctor(args.project)
    elif args.command == "submit":
        submit(args.note, args.cost)


def ax_main(argv=None):
    print("warning: `ax` is deprecated; use `autox`.", file=sys.stderr)
    return main(argv)
