"""Détection du pavé numérique par OCR sous la grille + régression des positions."""

from __future__ import annotations

import re
from dataclasses import dataclass
from typing import Any

import numpy as np

from bot.models import GridGeometry, KeypadLayout, Rect, TextToken
from bot.ocr.engine import parse_cell_value


@dataclass(frozen=True)
class KeypadParams:
    min_found_ratio: float
    max_fit_residual_frac: float
    min_height_ratio: float
    key_height_factor: float
    min_confidence: float

    @staticmethod
    def from_dict(d: dict[str, Any]) -> "KeypadParams":
        return KeypadParams(float(d["min_found_ratio"]), float(d["max_fit_residual_frac"]),
                            float(d["min_height_ratio"]), float(d["key_height_factor"]),
                            float(d["min_confidence"]))


@dataclass(frozen=True)
class _Cand:
    value: int
    rect: Rect
    conf: float


def _candidates(tokens: list[TextToken], below_y: float, alphabet: list[str]) -> list[_Cand]:
    out: list[_Cand] = []
    single = all(len(a) == 1 for a in alphabet)
    for t in tokens:
        if t.rect.cy <= below_y:
            continue
        raw = re.sub(r"\s+", "", t.text)
        if not raw:
            continue
        v = parse_cell_value(raw, alphabet)
        if v is not None:
            out.append(_Cand(v, t.rect, t.confidence))
            continue
        if single and len(raw) >= 2:
            vals = [parse_cell_value(ch, alphabet) for ch in raw]
            if all(x is not None for x in vals):
                # Rangée fusionnée par l'OCR : découpage régulier du jeton
                w = t.rect.w / len(raw)
                for i, x in enumerate(vals):
                    if x is not None:
                        out.append(_Cand(x, Rect(t.rect.x + i * w, t.rect.y, w, t.rect.h), t.confidence))
    return out


def _rows(cands: list[_Cand]) -> list[list[_Cand]]:
    if not cands:
        return []
    med_h = float(np.median([c.rect.h for c in cands]))
    rows: list[list[_Cand]] = []
    for c in sorted(cands, key=lambda c: c.rect.cy):
        if rows and abs(c.rect.cy - float(np.mean([x.rect.cy for x in rows[-1]]))) < 0.6 * med_h:
            rows[-1].append(c)
        else:
            rows.append([c])
    return rows


def detect_keypad(tokens: list[TextToken], geom: GridGeometry, screen_w: int, screen_h: int,
                  alphabet: list[str], p: KeypadParams) -> KeypadLayout | None:
    """Pavé : rangée(s) de symboles 1..N sous la grille. None si insuffisant."""
    n = len(alphabet)
    cands = _candidates(tokens, geom.rect.y2, alphabet)
    if not cands:
        return None
    max_h = max(c.rect.h for c in cands)
    cands = [c for c in cands if c.rect.h >= p.min_height_ratio * max_h]
    rows = [r for r in _rows(cands) if len({c.value for c in r}) >= 2]
    if not rows:
        return None
    rows.sort(key=lambda r: len({c.value for c in r}), reverse=True)
    chosen: list[list[_Cand]] = []
    covered: set[int] = set()
    for r in rows:
        values = {c.value for c in r}
        if values - covered:
            chosen.append(r)
            covered |= values
        if len(covered) == n:
            break
    found: dict[int, _Cand] = {}
    for r in chosen:
        for c in r:
            if c.value not in found or c.conf > found[c.value].conf:
                found[c.value] = c
    if len(found) / n < p.min_found_ratio:
        return None
    keys: dict[int, Rect] = {}
    inferred: set[int] = set()
    fit_quality = 1.0
    for r in chosen:
        row_vals = sorted({c.value for c in r if found.get(c.value) is c})
        members = [found[v] for v in row_vals]
        if len(members) >= 2:
            centers = sorted(m.rect.cx for m in members)
            spacing = float(np.median(np.diff(centers)))
        else:
            spacing = members[0].rect.w * 2.0 if members else 0.0
        height = float(np.median([m.rect.h for m in members])) * p.key_height_factor if members else 0.0
        cy = float(np.median([m.rect.cy for m in members])) if members else 0.0
        for m in members:
            keys[m.value] = Rect(m.rect.cx - spacing * 0.45, m.rect.cy - height / 2, spacing * 0.9, height)
        # Inférence des touches masquées : uniquement pour un pavé sur une seule rangée
        if len(chosen) == 1 and len(members) >= 3 and len(found) < n:
            xs = np.array([m.value for m in members], dtype=np.float64)
            ys = np.array([m.rect.cx for m in members], dtype=np.float64)
            b, a = np.polyfit(xs, ys, 1)
            residual = float(np.max(np.abs(ys - (a + b * xs)))) / max(abs(b), 1e-6)
            if residual <= p.max_fit_residual_frac and b > 0:
                fit_quality = 1.0 - residual
                for v in range(1, n + 1):
                    if v not in keys:
                        cx = a + b * v
                        if 0 <= cx <= screen_w:
                            keys[v] = Rect(cx - abs(b) * 0.45, cy - height / 2, abs(b) * 0.9, height)
                            inferred.add(v)
    keys = {v: r.clipped(screen_w, screen_h) for v, r in keys.items()}
    real = len(found) / n
    confidence = real * fit_quality * (1.0 if len(keys) == n else 0.9)
    return KeypadLayout(keys=keys, confidence=float(confidence), inferred=inferred)
