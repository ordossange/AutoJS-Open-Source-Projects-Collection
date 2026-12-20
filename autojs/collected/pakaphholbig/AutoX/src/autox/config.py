"""Load + validate autox.toml (AX spec Section 13).

The config is a *claim*; `validate()` catches the mistakes that would silently
weaken the loop (epsilon <= 0, editable/protected overlap, non-inert artifact).
"""
from __future__ import annotations

import tomllib
from dataclasses import dataclass, field
from pathlib import Path

ARTIFACT_ALLOWLIST = {"safetensors", "npz", "json", "csv", "parquet"}


class ConfigError(Exception):
    pass


def _parse_duration(s) -> float:
    """'30m' -> 1800.0 ; '8h' -> 28800.0 ; 300 -> 300.0"""
    if isinstance(s, (int, float)):
        return float(s)
    s = str(s).strip().lower()
    units = {"s": 1, "m": 60, "h": 3600, "d": 86400}
    if s and s[-1] in units:
        return float(s[:-1]) * units[s[-1]]
    return float(s)


@dataclass
class Config:
    root: Path
    tier: int
    editable: list
    protected: list
    module: str
    metric: str
    direction: str
    artifact: str
    epsilon: float
    corpus: str | None
    max_bytes: int
    session_wall_s: float
    max_cost_usd: float
    max_loops: int
    train_seconds: float
    score_seconds: float
    timing: str
    feedback: str
    adapter: str
    runner: str
    state_dir: str
    raw: dict = field(repr=False)

    def validate(self) -> "Config":
        errs = []
        if self.tier != 1:
            errs.append("v1 supports project.tier = 1 only")
        if self.epsilon <= 0:
            errs.append("eval.epsilon must be > 0 (AX Section 9)")
        if self.direction not in ("min", "max"):
            errs.append("eval.direction must be 'min' or 'max'")
        if self.feedback not in ("score", "bit"):
            errs.append("feedback.level must be 'score' or 'bit'")
        overlap = set(self.editable) & set(self.protected)
        if overlap:
            errs.append(f"editable/protected overlap: {sorted(overlap)}")
        ext = Path(self.artifact).suffix.lstrip(".")
        if ext not in ARTIFACT_ALLOWLIST:
            errs.append(
                f"eval.artifact '.{ext}' not in inert allowlist "
                f"{sorted(ARTIFACT_ALLOWLIST)}"
            )
        for b, name in ((self.max_loops, "max_loops"),
                        (self.max_cost_usd, "max_cost_usd"),
                        (self.session_wall_s, "session_wall"),
                        (self.train_seconds, "train_seconds"),
                        (self.score_seconds, "score_seconds")):
            if b <= 0:
                errs.append(f"budget {name} must be > 0")
        if errs:
            raise ConfigError("; ".join(errs))
        return self


def load(path) -> Config:
    path = Path(path)
    with open(path, "rb") as f:
        d = tomllib.load(f)
    proj, ev = d["project"], d["eval"]
    data = d.get("data", {})
    bx, be = d["budget"]["exploration"], d["budget"]["eval"]
    cfg = Config(
        root=path.parent.resolve(),
        tier=int(proj.get("tier", 1)),
        editable=list(proj["editable"]),
        protected=list(proj["protected"]),
        module=ev["module"],
        metric=ev["metric"],
        direction=ev["direction"],
        artifact=ev["artifact"],
        epsilon=float(ev["epsilon"]),
        corpus=data.get("corpus"),
        max_bytes=int(data.get("max_bytes", 2_000_000)),
        session_wall_s=_parse_duration(bx["session_wall"]),
        max_cost_usd=float(bx["max_cost_usd"]),
        max_loops=int(bx["max_loops"]),
        train_seconds=_parse_duration(be["train_seconds"]),
        score_seconds=_parse_duration(be.get("score_seconds", be["train_seconds"])),
        timing=be.get("timing", "external_total"),
        feedback=d.get("feedback", {}).get("level", "score"),
        adapter=d.get("harness", {}).get("adapter", "mock"),
        runner=d.get("runtime", {}).get("runner", "process"),
        state_dir=d.get("runtime", {}).get("state_dir", ".autox/state"),
        raw=d,
    )
    return cfg.validate()
