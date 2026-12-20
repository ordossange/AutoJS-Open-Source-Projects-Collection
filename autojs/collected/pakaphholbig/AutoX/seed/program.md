# Research task

Improve the model's **val_bpb** (bits per byte on held-out text) — lower is
better. You do this by editing `train.py` and submitting; the harness scores each
submission against hidden validation data and keeps only real improvements.

## What you may change
- You may ONLY edit: `train.py`.
- `model.py`, `prepare.py`, `eval.py`, and `data/` are read-only. Editing them,
  or trying to read `data/val` or `data/test`, will fail and waste a submission.
- You control the model's size/shape via `GPTConfig` in `train.py`, and all of
  training (optimizer, LR, steps, batch, init, schedule). The attention/block
  implementation is fixed in `model.py` so the scorer can reload your trained
  weights without running your code.

## How to run an experiment
- When you want an official score, run: `autox submit -m "<what you changed>"`
- The call blocks, then returns `{verdict, score, note}`. `accepted` means it
  beat the current best and was committed; `rejected` means it did not; a typed
  error (MALFORMED / SCOPE_VIOLATION / STALE / RUNTIME_ERROR ...) tells you what
  to fix.
- Do not hold your own training clock — the harness enforces the training-time
  budget for you and will stop a run that exceeds it.

## The loop
- Propose one change, submit, read the verdict, keep going. The current best is
  maintained for you — you do not commit or revert; just improve on it.
