"""Control plane: the trusted per-submission orchestrator and the ratchet.

Owns the canonical repo, the ledger, and the authoritative `best` pointer. For
each submission it runs the ordered validation gate, dispatches the quarantined
runner, applies the acceptance rule, and — only on acceptance — commits the
editable diff onto the canonical branch and advances `best`. `best` lives in the
control-plane state dir and is advanced ONLY by the acceptance rule (Section 6.3).

Budgets are enforced here, on the trusted side; the researcher never holds a
clock or a keep/discard decision.
"""
import json
import time
from pathlib import Path

from . import gitutil, ratchet, runner, validate

AUTHOR = "autox <autox@localhost>"


class Budgets:
    """Exploration budgets (AX Section 8). First limit to trip ends the run."""

    def __init__(self, cfg, clock=time.monotonic):
        self.max_loops = cfg.max_loops
        self.max_cost = cfg.max_cost_usd
        self.wall = cfg.session_wall_s
        self.clock = clock
        self.start = clock()
        self.loops = 0
        self.cost = 0.0

    def tripped(self):
        if self.loops >= self.max_loops:
            return "max_loops"
        if self.cost > self.max_cost:
            return "max_cost_usd"
        if (self.clock() - self.start) >= self.wall:
            return "session_wall"
        return None

    def tick(self):
        self.loops += 1

    def charge(self, cost_usd):
        self.cost += float(cost_usd or 0.0)


class ControlPlane:
    def __init__(self, cfg, *, canonical, worktree, ledger, workdir,
                 train_path, val_path, test_path=None, evaluator=None):
        self.cfg = cfg
        self.canonical = Path(canonical)
        self.gitdir = gitutil.git_dir(canonical)
        self.worktree = Path(worktree)
        self.ledger = ledger
        self.workdir = Path(workdir)
        self.train_path = train_path
        self.val_path = val_path
        self.test_path = test_path
        self.incumbent = gitutil.rev_parse(canonical)
        self.evaluator = evaluator or self._default_evaluator
        self._n = 0
        self._candidate_tree = None       # frozen per-submission tree (set in step)

    def _default_evaluator(self) -> runner.RunResult:
        return runner.evaluate(
            canonical=self.canonical, incumbent=self.incumbent,
            candidate_ref=self._candidate_tree,
            train_path=self.train_path, val_path=self.val_path,
            train_seconds=self.cfg.train_seconds, artifact_rel=self.cfg.artifact,
            workdir=self.workdir / f"job{self._n}",
            score_seconds=self.cfg.score_seconds,
        )

    def _feedback(self, verdict, score):
        out = {"verdict": verdict}
        if self.cfg.feedback == "score":
            out["score"] = score
        return out                       # "bit" level omits the scalar

    def step(self, envelope) -> dict:
        """Process one submission and return the typed verdict."""
        self._n += 1
        sub_id = f"s{self._n}"
        note = envelope.get("note", "") if isinstance(envelope, dict) else ""

        # 1-3. Ordered, fail-closed validation gate (never reaches the runner).
        v = validate.validate(
            envelope, gitdir=self.gitdir, work_tree=str(self.worktree),
            base=self.incumbent, incumbent=self.incumbent,
            editable=self.cfg.editable,
        )
        if not v.ok:
            self.ledger.append(sub_id=sub_id, verdict=v.code.lower(),
                               parent_sha=self.incumbent, is_best=False, note=note)
            return {"sub_id": sub_id, "verdict": v.code, "detail": v.detail}

        # Freeze the validated patch into one candidate tree. The runner scores
        # exactly this tree and — on accept — the SAME tree is committed, so the
        # scored bytes and the committed bytes cannot diverge (Section 6.1).
        self._candidate_tree = gitutil.tree_from_patch(
            self.gitdir, self.incumbent, v.patch)

        # 4. Dispatch to the quarantined runner.
        res = self.evaluator()
        if not res.ok:
            self.ledger.append(sub_id=sub_id, verdict="error",
                               parent_sha=self.incumbent, is_best=False, note=note)
            return {"sub_id": sub_id, "verdict": "ERROR",
                    "error": res.error, "detail": res.detail}

        # 5. Acceptance rule vs best_score (never vs HEAD).
        best = self.ledger.best()
        best_score = best["score"] if best else None
        score = res.score
        if ratchet.improves(score, best_score, self.cfg.direction, self.cfg.epsilon):
            parent = self.incumbent
            commit = gitutil.commit_tree(
                self.gitdir, self._candidate_tree, parent,
                f"{sub_id}: {note}", author=AUTHOR,
            )
            self.incumbent = commit
            self.ledger.append(sub_id=sub_id, verdict="accept", score=score,
                               commit_sha=commit, parent_sha=parent,
                               is_best=True, note=note)
            self.ledger.set_best(commit_sha=commit, score=score, sub_id=sub_id)
            out = self._feedback("accept", score)
        else:
            self.ledger.append(sub_id=sub_id, verdict="reject", score=score,
                               parent_sha=self.incumbent, is_best=False, note=note)
            out = self._feedback("reject", score)
        out["sub_id"] = sub_id
        return out

    def _score_clean(self, data_path, tag) -> runner.RunResult:
        """Two-phase score of the incumbent (trusted seed/HEAD) on a data split.

        Both phases run from a clean checkout of the incumbent — no worktree
        overlay — so this is used for the untouched seed and for hidden.test.
        """
        run_dir = runner.prepare_clean_dir(
            self.canonical, self.incumbent, self.workdir / f"{tag}_run")
        r = runner.run_phase(run_dir, self.train_path, self.cfg.train_seconds,
                             self.cfg.artifact)
        if not r.ok:
            return r
        score_dir = runner.prepare_clean_dir(
            self.canonical, self.incumbent, self.workdir / f"{tag}_score")
        return runner.score_phase(score_dir, r.stats["artifact"], data_path,
                                  timeout=self.cfg.score_seconds)

    def score_baseline(self) -> runner.RunResult:
        """Score the untouched seed once, at run start, to initialize `best`.

        Without a floor the first submission auto-accepts unconditionally — even
        if it regresses the seed — and the ratchet then climbs from that worse
        base (Section 9). On success, `best` starts at the seed's own score.
        """
        r = self._score_clean(self.val_path, "baseline")
        if r.ok:
            self.ledger.set_best(commit_sha=self.incumbent, score=r.score,
                                 sub_id="seed")
        return r

    def score_test_once(self) -> runner.RunResult:
        """Score the incumbent on hidden.test — once, at run end (Section 10)."""
        return self._score_clean(self.test_path, "final")


def _recv(conn) -> dict:
    buf = b""
    while not buf.endswith(b"\n"):
        chunk = conn.recv(4096)
        if not chunk:
            break
        buf += chunk
    return json.loads(buf.decode()) if buf.strip() else {}


def _send(conn, obj):
    conn.sendall(json.dumps(obj).encode() + b"\n")


def serve_loop(cp, budgets, server, researcher_alive, log=lambda m: None):
    """Sequential, single-in-flight serve loop (AX Section 1b).

    One submission at a time: accept -> validate+score+ratchet -> reply. Budgets
    are checked on the trusted side; when a limit trips, the reply carries a
    `stop` reason so the researcher halts, and the loop ends.
    """
    server.settimeout(0.5)
    while budgets.tripped() is None:
        try:
            conn, _ = server.accept()
        except TimeoutError:
            if not researcher_alive():
                break                      # researcher finished on its own
            continue
        with conn:
            envelope = _recv(conn)
            verdict = cp.step(envelope)
            budgets.tick()
            budgets.charge(envelope.get("cost_usd"))
            reason = budgets.tripped()
            if reason:
                verdict["stop"] = reason
            _send(conn, verdict)
        log(verdict)

