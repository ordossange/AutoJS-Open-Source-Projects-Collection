"""Quarantined scoring runner (AX spec Sections 5, 7).

`run` (candidate code) and `score` (trusted eval code) execute in SEPARATE
subprocesses. The hidden val path is handed only to `score`; `run` never receives
it and the val file lives outside the run scratch dir. The run phase is fenced by
an EXTERNAL process-group SIGKILL at train_seconds — the candidate never holds its
own stopwatch. Score-phase output is never forwarded to the agent (Section 7.3).
"""
import math
import os
import signal
import subprocess
import sys
from dataclasses import dataclass, field
from pathlib import Path

from . import gitutil
from .config import ARTIFACT_ALLOWLIST

DEFAULT_SIZE_CAP = 512 * 1024 * 1024        # 512 MB
_PICKLE_EXTS = {".pt", ".pkl", ".pickle", ".joblib"}   # deserialization = code exec

RUN_CODE = "import sys, eval; sys.stdout.write(eval.run(sys.argv[1], sys.argv[2]))"
SCORE_CODE = ("import sys, eval; "
              "sys.stdout.write(repr(float(eval.score(sys.argv[1], sys.argv[2]))))")


@dataclass
class RunResult:
    ok: bool
    score: float | None = None
    error: str | None = None            # typed error code (Section 7.3)
    detail: str = ""
    stats: dict = field(default_factory=dict)


def _scrubbed_env() -> dict:
    env = {
        k: v for k, v in os.environ.items()
        if k not in ("PYTHONPATH", "PYTHONSTARTUP", "PYTHONHOME")
    }
    env["PYTHONDONTWRITEBYTECODE"] = "1"
    return env


def _spawn(code, args, cwd, timeout):
    """Run `python -E -s -c code args...` under its own process group.

    Returns (returncode, stdout, stderr, timed_out). On timeout the whole group
    is SIGKILLed.
    """
    argv = [sys.executable, "-E", "-s", "-c", code, *[str(a) for a in args]]
    proc = subprocess.Popen(
        argv, cwd=str(cwd), stdout=subprocess.PIPE, stderr=subprocess.PIPE,
        text=True, start_new_session=True, env=_scrubbed_env(),
    )
    try:
        out, err = proc.communicate(timeout=timeout)
        return proc.returncode, out, err, False
    except subprocess.TimeoutExpired:
        try:
            os.killpg(os.getpgid(proc.pid), signal.SIGKILL)
        except ProcessLookupError:
            pass
        proc.communicate()
        return -signal.SIGKILL, "", "", True


def _scrub_tail(text, limit=800):
    return text.strip()[-limit:]


def check_artifact(path, allow=ARTIFACT_ALLOWLIST, size_cap=DEFAULT_SIZE_CAP):
    """Enforce the inert-artifact allowlist. Returns (ok, code, detail)."""
    p = Path(path)
    if not p.is_file():
        return False, "ARTIFACT_INVALID", "artifact not produced"
    ext = p.suffix.lower()
    if ext in _PICKLE_EXTS or ext.lstrip(".") not in allow:
        return False, "ARTIFACT_INVALID", f"disallowed artifact type '{ext}'"
    if p.stat().st_size > size_cap:
        return False, "RESOURCE_EXCEEDED", "artifact exceeds size cap"
    return True, "OK", ""


# --- scratch dirs -------------------------------------------------------------

def prepare_run_dir(canonical, candidate_ref, dest) -> Path:
    """Materialize the validated candidate tree — the single frozen source of
    truth for the run phase (never the live agent worktree)."""
    return gitutil.export_worktree(canonical, dest, candidate_ref)


def prepare_clean_dir(canonical, incumbent, dest) -> Path:
    """Clean checkout of the incumbent only — no candidate code (for score)."""
    return gitutil.export_worktree(canonical, dest, incumbent)


# --- phases -------------------------------------------------------------------

def run_phase(run_dir, train_path, train_seconds, artifact_rel,
              allow=ARTIFACT_ALLOWLIST, size_cap=DEFAULT_SIZE_CAP) -> RunResult:
    rc, _, err, timed_out = _spawn(
        RUN_CODE, [run_dir, train_path], cwd=run_dir, timeout=train_seconds
    )
    if timed_out:
        return RunResult(False, error="TIMEOUT",
                         detail=f"run exceeded {train_seconds}s")
    if rc != 0:
        # phase-A output MAY be forwarded (scrubbed, capped) per Section 7.3
        return RunResult(False, error="RUNTIME_ERROR", detail=_scrub_tail(err))
    # Artifact path is control-derived, never trusted from candidate stdout.
    artifact = str(Path(run_dir) / artifact_rel)
    ok, code, detail = check_artifact(artifact, allow, size_cap)
    if not ok:
        return RunResult(False, error=code, detail=detail)
    return RunResult(True, stats={"artifact": artifact})


def score_phase(score_dir, artifact_path, val_path, timeout=None) -> RunResult:
    rc, out, err, timed_out = _spawn(
        SCORE_CODE, [artifact_path, val_path], cwd=score_dir, timeout=timeout
    )
    if timed_out:
        return RunResult(False, error="TIMEOUT", detail="score timed out")
    if rc != 0:
        # NEVER forward eval-phase output (it can carry val samples).
        return RunResult(False, error="RUNTIME_ERROR", detail="scoring failed")
    try:
        val = float(out.strip())
    except ValueError:
        return RunResult(False, error="RUNTIME_ERROR", detail="non-numeric score")
    if not math.isfinite(val):
        # NaN/inf would poison the ratchet: it never improves, and once committed
        # as `best` every later comparison rejects forever.
        return RunResult(False, error="RUNTIME_ERROR", detail="non-finite score")
    return RunResult(True, score=val)


def evaluate(*, canonical, incumbent, candidate_ref, train_path, val_path,
             train_seconds, artifact_rel, workdir, score_seconds=None,
             allow=ARTIFACT_ALLOWLIST, size_cap=DEFAULT_SIZE_CAP) -> RunResult:
    """Full two-phase evaluation: run the frozen candidate tree, then score with
    trusted eval code from a clean incumbent checkout."""
    workdir = Path(workdir)
    run_dir = prepare_run_dir(canonical, candidate_ref, workdir / "run")
    r = run_phase(run_dir, train_path, train_seconds, artifact_rel, allow, size_cap)
    if not r.ok:
        return r
    score_dir = prepare_clean_dir(canonical, incumbent, workdir / "score")
    return score_phase(score_dir, r.stats["artifact"], val_path, timeout=score_seconds)
