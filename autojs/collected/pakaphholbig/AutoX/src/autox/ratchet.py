"""Acceptance rule (AX spec Section 9).

Accept iff improve(candidate, incumbent) > epsilon, per direction. epsilon > 0 is
required (enforced in config) so the ratchet cannot climb run-to-run noise. The
first valid score always accepts. Ties and regressions reject.
"""


def improves(candidate: float, incumbent, direction: str, epsilon: float) -> bool:
    if incumbent is None:
        return True
    gain = (incumbent - candidate) if direction == "min" else (candidate - incumbent)
    return gain > epsilon
