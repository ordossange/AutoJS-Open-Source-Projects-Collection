"""Lecture des cases : vide/rempli (encre), valeur (OCR), nature (couleur), confiance."""

from __future__ import annotations

import re
from dataclasses import dataclass
from typing import Any

import cv2
import numpy as np

from bot.models import CellKind, CellReading, GridGeometry, GridReading, Image, Rect
from bot.ocr.engine import OcrEngine, default_alphabet, parse_cell_value


@dataclass(frozen=True)
class DigitParams:
    cell_margin: float
    ink_delta: float
    ink_ratio_empty: float
    min_digit_confidence: float
    upscale_cell_px: int
    alphabet: list[str]
    given_max_saturation: float
    colored_min_saturation: float
    error_hue_ranges: list[tuple[float, float]]
    user_hue_range: tuple[float, float]

    @staticmethod
    def from_dict(d: dict[str, Any]) -> "DigitParams":
        return DigitParams(
            cell_margin=float(d["cell_margin"]), ink_delta=float(d["ink_delta"]),
            ink_ratio_empty=float(d["ink_ratio_empty"]), min_digit_confidence=float(d["min_digit_confidence"]),
            upscale_cell_px=int(d["upscale_cell_px"]), alphabet=[str(a) for a in d.get("alphabet") or []],
            given_max_saturation=float(d["given_max_saturation"]),
            colored_min_saturation=float(d["colored_min_saturation"]),
            error_hue_ranges=[(float(a), float(b)) for a, b in d["error_hue_ranges"]],
            user_hue_range=(float(d["user_hue_range"][0]), float(d["user_hue_range"][1])),
        )


def _inner(rect: Rect, margin: float, w: int, h: int) -> tuple[int, int, int, int]:
    r = rect.scaled_about_center(1.0 - 2.0 * margin).clipped(w, h)
    return int(r.x), int(r.y), int(r.x2), int(r.y2)


def ink_mask(gray_crop: Image, ink_delta: float) -> np.ndarray:
    """Pixels s'écartant du fond (médiane) : robuste au surlignage de la case."""
    if gray_crop.size == 0:
        return np.zeros((0, 0), dtype=bool)
    bg = float(np.median(gray_crop))
    return np.abs(gray_crop.astype(np.int16) - bg) > ink_delta


def classify_ink(hsv_crop: Image, mask: np.ndarray, p: DigitParams) -> CellKind:
    """Donné (neutre), saisi (bleu) ou erreur (rouge) selon la couleur de l'encre."""
    if mask.sum() < 5:
        return CellKind.GIVEN
    pix = hsv_crop[mask]
    sat = float(np.median(pix[:, 1]))
    if sat < p.given_max_saturation:
        return CellKind.GIVEN
    if sat < p.colored_min_saturation:
        return CellKind.GIVEN
    colored = pix[pix[:, 1] >= p.colored_min_saturation]
    hue = float(np.median(colored[:, 0])) if len(colored) else float(np.median(pix[:, 0]))
    for lo, hi in p.error_hue_ranges:
        if lo <= hue <= hi:
            return CellKind.ERROR
    return CellKind.USER


def _cell_of(geom: GridGeometry, x: float, y: float) -> tuple[int, int] | None:
    if not geom.rect.contains(x, y):
        return None
    col = int(np.searchsorted(geom.xs, x, side="right")) - 1
    row = int(np.searchsorted(geom.ys, y, side="right")) - 1
    if 0 <= row < geom.n and 0 <= col < geom.n:
        return row, col
    return None


def _map_tokens(img: Image, geom: GridGeometry, ocr: OcrEngine, alphabet: list[str]) -> dict[tuple[int, int], tuple[int, float]]:
    """OCR global de la grille ; jetons projetés sur les cases (scission des jetons fusionnés)."""
    H, W = img.shape[:2]
    pad = geom.cell_size * 0.1
    region = geom.rect.padded(pad, pad).clipped(W, H)
    x0, y0 = int(region.x), int(region.y)
    crop = img[y0:int(region.y2), x0:int(region.x2)]
    scale = max(1.0, 56.0 / max(geom.cell_size, 1.0))
    work = cv2.resize(crop, None, fx=scale, fy=scale, interpolation=cv2.INTER_CUBIC) if scale > 1.0 else crop
    out: dict[tuple[int, int], tuple[int, float]] = {}
    for tok in ocr.detect(work):
        r = tok.rect.scaled(1.0 / scale).translated(x0, y0)
        raw = re.sub(r"\s+", "", tok.text)
        if not raw:
            continue
        covered = sorted({c for c in range(geom.n) if r.x <= (geom.xs[c] + geom.xs[c + 1]) / 2.0 <= r.x2})
        cell = _cell_of(geom, r.cx, r.cy)
        if cell is None:
            continue
        assignments: list[tuple[tuple[int, int], int]] = []
        if len(covered) <= 1:
            v = parse_cell_value(raw, alphabet)
            if v is not None:
                assignments.append((cell, v))
        elif len(raw) == len(covered) and all(len(a) == 1 for a in alphabet):
            vals = [parse_cell_value(ch, alphabet) for ch in raw]
            if all(v is not None for v in vals):
                assignments = [((cell[0], col), int(v)) for col, v in zip(covered, vals) if v is not None]
        for key, v in assignments:
            if key not in out or tok.confidence > out[key][1]:
                out[key] = (v, float(tok.confidence))
    return out


def recognize_cell(img: Image, rect: Rect, ocr: OcrEngine, alphabet: list[str], target_h: int) -> tuple[int | None, float]:
    """Reconnaissance seule sur la case agrandie et bordée de blanc."""
    H, W = img.shape[:2]
    r = rect.scaled_about_center(0.86).clipped(W, H)
    crop = img[int(r.y):int(r.y2), int(r.x):int(r.x2)]
    if crop.size == 0:
        return None, 0.0
    k = target_h / max(crop.shape[0], 1)
    crop = cv2.resize(crop, None, fx=k, fy=k, interpolation=cv2.INTER_CUBIC)
    border = target_h // 3
    crop = cv2.copyMakeBorder(crop, border, border, border, border, cv2.BORDER_REPLICATE)
    text, score = ocr.recognize(crop)
    return parse_cell_value(text, alphabet), float(score)


def read_grid(img: Image, geom: GridGeometry, ocr: OcrEngine, params: DigitParams) -> GridReading:
    """Lit toutes les cases ; aucune valeur n'est devinée : illisible ⇒ UNKNOWN (confiance 0)."""
    H, W = img.shape[:2]
    n = geom.n
    alphabet = default_alphabet(n, params.alphabet)
    gray = cv2.cvtColor(img, cv2.COLOR_BGR2GRAY)
    hsv = cv2.cvtColor(img, cv2.COLOR_BGR2HSV)
    ink: dict[tuple[int, int], tuple[float, np.ndarray, tuple[int, int, int, int]]] = {}
    for r in range(n):
        for c in range(n):
            x1, y1, x2, y2 = _inner(geom.cell_rect(r, c), params.cell_margin, W, H)
            mask = ink_mask(gray[y1:y2, x1:x2], params.ink_delta)
            ratio = float(mask.mean()) if mask.size else 0.0
            ink[(r, c)] = (ratio, mask, (x1, y1, x2, y2))
    need_ocr = any(v[0] >= params.ink_ratio_empty for v in ink.values())
    tokens = _map_tokens(img, geom, ocr, alphabet) if need_ocr else {}
    cells: list[list[CellReading]] = []
    for r in range(n):
        row: list[CellReading] = []
        for c in range(n):
            ratio, mask, (x1, y1, x2, y2) = ink[(r, c)]
            tok = tokens.get((r, c))
            if ratio < params.ink_ratio_empty and not (tok and tok[1] >= params.min_digit_confidence
                                                       and ratio >= params.ink_ratio_empty * 0.5):
                conf = max(0.0, 1.0 - 0.5 * ratio / max(params.ink_ratio_empty, 1e-6))
                row.append(CellReading(r, c, 0, CellKind.EMPTY, conf, ratio))
                continue
            value: int | None = None
            conf = 0.0
            if tok and tok[1] >= params.min_digit_confidence:
                value, conf = tok
            else:
                rec_v, rec_conf = recognize_cell(img, geom.cell_rect(r, c), ocr, alphabet, params.upscale_cell_px)
                if rec_v is not None and tok and tok[0] == rec_v:
                    value, conf = rec_v, max(rec_conf, tok[1])
                elif rec_v is not None:
                    value, conf = rec_v, rec_conf
            if value is None:
                row.append(CellReading(r, c, 0, CellKind.UNKNOWN, 0.0, ratio))
                continue
            kind = classify_ink(hsv[y1:y2, x1:x2], mask, params) if mask.size else CellKind.GIVEN
            row.append(CellReading(r, c, int(value), kind, float(conf), ratio))
        cells.append(row)
    return GridReading(geometry=geom, cells=cells)
