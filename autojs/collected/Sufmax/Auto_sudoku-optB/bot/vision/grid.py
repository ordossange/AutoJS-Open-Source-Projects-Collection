"""Détection de la grille et déduction de sa géométrie (N×N, blocs R×C) depuis l'image.

Méthode :
1. contour quadrilatère quasi carré (seuillage adaptatif) — repli : enveloppe des longues lignes ;
2. extraction des lignes par ouverture morphologique + profils de projection ;
3. ajustement d'un réseau régulier pour chaque N autorisé (score = lignes attendues trouvées ×
   lignes trouvées expliquées) ;
4. blocs : diviseur de N maximisant le contraste de « force » (épaisseur × noirceur) entre les
   lignes multiples du diviseur et les autres. Aucune table N → blocs n'est utilisée.

Une capture d'écran est une projection orthogonale : aucun redressement de perspective n'est
nécessaire ; un contour non rectangulaire est simplement rejeté.
"""

from __future__ import annotations

from dataclasses import dataclass
from typing import Any

import cv2
import numpy as np

from bot.models import GridGeometry, Image, Rect


@dataclass(frozen=True)
class Line:
    pos: float
    thickness: int
    strength: float


@dataclass(frozen=True)
class AxisFit:
    n: int
    positions: list[float]
    strengths: list[float]
    hit: float
    cv: float


@dataclass(frozen=True)
class GridParams:
    ignore_top_frac: float
    min_width_frac: float
    square_tolerance: float
    rectangularity_min: float
    allowed_sizes: list[int]
    adaptive_block: int
    adaptive_c: float
    line_kernel_frac: float
    line_min_coverage: float
    spacing_cv_max: float
    lattice_tolerance: float
    thick_ratio_min: float
    min_confidence: float

    @staticmethod
    def from_dict(d: dict[str, Any]) -> "GridParams":
        block = int(d["adaptive_block"])
        return GridParams(
            ignore_top_frac=float(d["ignore_top_frac"]), min_width_frac=float(d["min_width_frac"]),
            square_tolerance=float(d["square_tolerance"]), rectangularity_min=float(d["rectangularity_min"]),
            allowed_sizes=[int(x) for x in d["allowed_sizes"]], adaptive_block=block if block % 2 else block + 1,
            adaptive_c=float(d["adaptive_c"]), line_kernel_frac=float(d["line_kernel_frac"]),
            line_min_coverage=float(d["line_min_coverage"]), spacing_cv_max=float(d["spacing_cv_max"]),
            lattice_tolerance=float(d["lattice_tolerance"]), thick_ratio_min=float(d["thick_ratio_min"]),
            min_confidence=float(d["min_confidence"]),
        )


def _to_gray(img: Image) -> Image:
    return cv2.cvtColor(img, cv2.COLOR_BGR2GRAY) if img.ndim == 3 else img


def _binarize(gray: Image, p: GridParams) -> Image:
    return cv2.adaptiveThreshold(gray, 255, cv2.ADAPTIVE_THRESH_MEAN_C, cv2.THRESH_BINARY_INV,
                                 p.adaptive_block, p.adaptive_c)


def find_lines(coverage: np.ndarray, darkness: np.ndarray, min_cov: float) -> list[Line]:
    """Segments consécutifs dont la couverture dépasse `min_cov` → lignes."""
    mask = coverage >= min_cov
    lines: list[Line] = []
    i, length = 0, len(mask)
    while i < length:
        if not mask[i]:
            i += 1
            continue
        j = i
        while j < length and mask[j]:
            j += 1
        seg = slice(i, j)
        weights = coverage[seg]
        idx = np.arange(i, j, dtype=np.float64)
        pos = float((idx * weights).sum() / max(weights.sum(), 1e-9))
        thickness = j - i
        strength = float(thickness * (float(darkness[seg].mean()) + 1.0))
        lines.append(Line(pos=pos, thickness=thickness, strength=strength))
        i = j
    return lines


def fit_axis(lines: list[Line], size: float, p: GridParams) -> AxisFit | None:
    """Ajuste un réseau régulier sur les lignes d'un axe ; renvoie le meilleur N."""
    if len(lines) < 3:
        return None
    start, end = lines[0].pos, lines[-1].pos
    span = end - start
    if span < 0.5 * size:
        return None
    best: AxisFit | None = None
    best_score = -1.0
    for n in sorted(p.allowed_sizes):
        step = span / n
        tol = p.lattice_tolerance * step
        positions: list[float] = []
        strengths: list[float] = []
        hits = 0
        used: set[int] = set()
        for i in range(n + 1):
            expected = start + i * step
            j = int(np.argmin([abs(ln.pos - expected) for ln in lines]))
            if abs(lines[j].pos - expected) <= tol and j not in used:
                hits += 1
                used.add(j)
                positions.append(lines[j].pos)
                strengths.append(lines[j].strength)
            else:
                positions.append(expected)
                strengths.append(0.0)
        hit = hits / (n + 1)
        explained = len(used) / len(lines)
        score = hit * explained
        diffs = np.diff([pos for pos, s in zip(positions, strengths) if s > 0])
        cv = float(np.std(diffs) / np.mean(diffs)) if len(diffs) >= 2 and np.mean(diffs) > 0 else 1.0
        # Une ligne fine manquante double un écart : on mesure l'irrégularité sur les écarts ≈ step
        regular = [d for d in diffs if d < 1.5 * step]
        if len(regular) >= 2:
            cv = float(np.std(regular) / np.mean(regular))
        if score > best_score + 1e-9:
            best_score = score
            best = AxisFit(n=n, positions=positions, strengths=strengths, hit=hit, cv=cv)
    if best is None or best_score < 0.6:
        return None
    return best


def infer_block(strengths: list[float], n: int) -> tuple[int, float]:
    """Diviseur k de N (1 < k < N) maximisant le contraste lignes épaisses / fines.

    `strengths` : forces des N+1 lignes (bords inclus). Renvoie (k, contraste).
    """
    inner = strengths[1:-1]
    best_k, best_contrast = 0, 0.0
    for k in range(2, n):
        if n % k:
            continue
        thick = [s for i, s in enumerate(inner, start=1) if i % k == 0]
        thin = [s for i, s in enumerate(inner, start=1) if i % k != 0]
        if not thick or not thin:
            continue
        mean_thin = max(float(np.mean(thin)), 1e-6)
        contrast = float(np.mean(thick)) / mean_thin
        separated = min(thick) > max(thin)
        score = contrast if separated else contrast * 0.6
        if score > best_contrast:
            best_k, best_contrast = k, score
    return best_k, best_contrast


def _candidate_rects(gray: Image, p: GridParams) -> list[tuple[int, int, int, int]]:
    h, w = gray.shape[:2]
    top = int(h * p.ignore_top_frac)
    binary = _binarize(gray, p)
    binary[:top, :] = 0
    binary = cv2.dilate(binary, np.ones((3, 3), np.uint8))
    contours, _ = cv2.findContours(binary, cv2.RETR_LIST, cv2.CHAIN_APPROX_SIMPLE)
    rects: list[tuple[int, int, int, int]] = []
    for cnt in contours:
        x, y, cw, ch = cv2.boundingRect(cnt)
        if cw < p.min_width_frac * w or ch == 0:
            continue
        if abs(cw / ch - 1.0) > p.square_tolerance:
            continue
        if cv2.contourArea(cnt) / float(cw * ch) < p.rectangularity_min:
            continue
        rects.append((x, y, cw, ch))
    rects.sort(key=lambda r: r[2] * r[3], reverse=True)
    deduped: list[tuple[int, int, int, int]] = []
    for r in rects:
        if all(abs(r[0] - d[0]) + abs(r[1] - d[1]) + abs(r[2] - d[2]) > 0.02 * w for d in deduped):
            deduped.append(r)
    # Repli : enveloppe des longues lignes horizontales / verticales
    if not deduped:
        k = max(10, int(w * p.min_width_frac * 0.8))
        horiz = cv2.morphologyEx(binary, cv2.MORPH_OPEN, cv2.getStructuringElement(cv2.MORPH_RECT, (k, 1)))
        vert = cv2.morphologyEx(binary, cv2.MORPH_OPEN, cv2.getStructuringElement(cv2.MORPH_RECT, (1, k)))
        ys = np.where(horiz.sum(axis=1) > 0)[0]
        xs = np.where(vert.sum(axis=0) > 0)[0]
        if len(xs) and len(ys):
            x, y = int(xs.min()), int(ys.min())
            cw, ch = int(xs.max() - x), int(ys.max() - y)
            if cw > 0 and ch > 0 and abs(cw / ch - 1.0) <= p.square_tolerance:
                deduped.append((x, y, cw, ch))
    return deduped[:6]


def analyze_lattice(gray: Image, rect: tuple[int, int, int, int], p: GridParams) -> GridGeometry | None:
    """Analyse des lignes dans le rectangle candidat ; renvoie la géométrie ou None."""
    H, W = gray.shape[:2]
    x, y, w, h = rect
    pad = int(0.02 * max(w, h)) + 2
    x0, y0 = max(0, x - pad), max(0, y - pad)
    x1, y1 = min(W, x + w + pad), min(H, y + h + pad)
    crop = gray[y0:y1, x0:x1]
    ch, cw = crop.shape[:2]
    binary = _binarize(crop, p)
    kx = max(8, int(cw * p.line_kernel_frac))
    ky = max(8, int(ch * p.line_kernel_frac))
    # Le seuillage adaptatif troue les lignes fines près des lignes épaisses (moyenne locale
    # assombrie) : une fermeture courte comble ces coupures avant l'ouverture longue.
    gx = max(3, int(cw * 0.04))
    gy = max(3, int(ch * 0.04))
    closed_h = cv2.morphologyEx(binary, cv2.MORPH_CLOSE, cv2.getStructuringElement(cv2.MORPH_RECT, (gx, 1)))
    closed_v = cv2.morphologyEx(binary, cv2.MORPH_CLOSE, cv2.getStructuringElement(cv2.MORPH_RECT, (1, gy)))
    horiz = cv2.morphologyEx(closed_h, cv2.MORPH_OPEN, cv2.getStructuringElement(cv2.MORPH_RECT, (kx, 1)))
    vert = cv2.morphologyEx(closed_v, cv2.MORPH_OPEN, cv2.getStructuringElement(cv2.MORPH_RECT, (1, ky)))
    dark = (255 - crop.astype(np.float32))
    hmask, vmask = horiz > 0, vert > 0
    cov_y = hmask.sum(axis=1) / float(w)
    cov_x = vmask.sum(axis=0) / float(h)
    dark_y = (dark * hmask).sum(axis=1) / np.maximum(hmask.sum(axis=1), 1)
    dark_x = (dark * vmask).sum(axis=0) / np.maximum(vmask.sum(axis=0), 1)
    lines_y = find_lines(cov_y, dark_y, p.line_min_coverage)
    lines_x = find_lines(cov_x, dark_x, p.line_min_coverage)
    fy = fit_axis(lines_y, float(h), p)
    fx = fit_axis(lines_x, float(w), p)
    if fx is None or fy is None or fx.n != fy.n:
        return None
    n = fx.n
    if fx.cv > p.spacing_cv_max or fy.cv > p.spacing_cv_max:
        return None
    k_cols, c_cols = infer_block(fx.strengths, n)
    k_rows, c_rows = infer_block(fy.strengths, n)
    box_cols, box_rows = k_cols, k_rows
    ok_cols = c_cols >= p.thick_ratio_min and k_cols > 0
    ok_rows = c_rows >= p.thick_ratio_min and k_rows > 0
    method = "contour+lattice+thickness"
    if ok_cols and ok_rows and box_cols * box_rows == n:
        block_conf = 1.0
    elif ok_cols and n % box_cols == 0 and (not ok_rows or box_cols * box_rows != n):
        box_rows = n // box_cols
        block_conf, method = 0.85, "contour+lattice+thickness(cols)"
    elif ok_rows and n % box_rows == 0:
        box_cols = n // box_rows
        block_conf, method = 0.85, "contour+lattice+thickness(rows)"
    else:
        return None
    reg = 1.0 - 0.5 * min(1.0, max(fx.cv, fy.cv) / max(p.spacing_cv_max, 1e-6))
    confidence = min(fx.hit, fy.hit) * reg * block_conf
    xs = [x0 + v for v in fx.positions]
    ys = [y0 + v for v in fy.positions]
    geom = GridGeometry(rect=Rect(xs[0], ys[0], xs[-1] - xs[0], ys[-1] - ys[0]), n=n,
                        box_rows=box_rows, box_cols=box_cols, xs=xs, ys=ys,
                        confidence=float(confidence), method=method)
    return geom


def detect_grid(img: Image, params: GridParams) -> GridGeometry | None:
    """Renvoie la géométrie la plus fiable au-dessus du seuil, sinon None."""
    gray = _to_gray(img)
    best: GridGeometry | None = None
    for rect in _candidate_rects(gray, params):
        geom = analyze_lattice(gray, rect, params)
        if geom is not None and (best is None or geom.confidence > best.confidence):
            best = geom
            if geom.confidence >= 0.95:
                break
    if best is None or best.confidence < params.min_confidence:
        return None
    return best
