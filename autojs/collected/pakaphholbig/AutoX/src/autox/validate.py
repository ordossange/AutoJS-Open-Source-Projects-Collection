"""Ordered, fail-closed validation gate (AX spec Section 6.2).

Applied in order; the first breach returns immediately and does NOT reach the
runner. This is the logic of a git pre-receive hook, but it runs control-side on
a *pulled* diff — the agent never pushes.
"""
from dataclasses import dataclass, field
from pathlib import Path

from . import gitutil


@dataclass
class Verdict:
    ok: bool
    code: str                       # OK | MALFORMED | SCOPE_VIOLATION | STALE
    detail: str = ""
    changed: tuple = ()
    patch: str = field(default="", repr=False)


def _in_scope(path: str, editable) -> bool:
    p = Path(path)
    for e in editable:
        e = e.rstrip("/")
        if str(p) == e or e in (str(x) for x in p.parents):
            return True
    return False


def validate(envelope, *, gitdir, work_tree, base, incumbent, editable,
             max_diff_bytes=1_000_000) -> Verdict:
    # 1. Well-formed?
    if not isinstance(envelope, dict) or "note" not in envelope:
        return Verdict(False, "MALFORMED", "missing required field: note")

    # Pull the diff control-side (the agent never pushes).
    try:
        changed, patch = gitutil.snapshot(gitdir, work_tree, base)
    except gitutil.GitError as e:
        return Verdict(False, "MALFORMED", f"cannot read worktree diff: {e}")
    if not changed:
        return Verdict(False, "MALFORMED", "empty diff (nothing to submit)")

    # 2. In scope?
    out = [p for p in changed if not _in_scope(p, editable)]
    if out:
        return Verdict(False, "SCOPE_VIOLATION", f"touched non-editable paths: {out}")
    if len(patch.encode()) > max_diff_bytes:
        return Verdict(False, "SCOPE_VIOLATION",
                       f"diff exceeds size cap ({max_diff_bytes} bytes)")

    # 3. Applies cleanly to the current incumbent?
    if not gitutil.applies_to(gitdir, patch, incumbent):
        return Verdict(False, "STALE", "patch does not apply to current incumbent")

    return Verdict(True, "OK", changed=tuple(changed), patch=patch)
