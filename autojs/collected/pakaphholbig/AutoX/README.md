# AutoX

A hardened, BYO-harness wrapper for Karpathy-style `autoresearch` loops.

Karpathy's loop is cooperative by design: the agent edits `train.py`, holds its
own training clock, sees the validation data in-process, and decides keep/discard
itself. **AutoX adds the threat model that leaves out** — it quarantines the
*researcher* (the code-editing agent) from the *evaluator* (the scorer), moves the
training clock and the keep/discard ratchet to a trusted control plane, and hides
the validation data from the agent.

> Assume the agent is capable, not benevolent.

## Status

v1 — thin end-to-end slice. A scripted researcher edits a tiny byte-level GPT
seed project and submits candidates; the control plane validates scope, scores
each candidate against hidden data in an isolated process, and keeps only real
improvements under externally enforced budgets (cost, wall-clock, loop count, and
per-submission training time).

Isolation in v1 is **process-level** (separate `run`/`score` processes; the
researcher never sees the hidden val/test paths). Docker/OS-user hardening, the
credential-brokering egress proxy, and real agent-CLI adapters are on the roadmap.

## Layout

- `src/autox/` — the tool: control plane, validation gate, ratchet, runner, CLI.
- `seed/` — the bundled seed project (tiny GPT); `train.py` is the only editable
  file, everything else is protected.

## Quickstart

```sh
python3 -m venv .venv && .venv/bin/pip install -r seed/requirements.txt
.venv/bin/autox init      # carve data splits + set up canonical repo/worktree
.venv/bin/autox run       # run the scripted researcher loop
```
