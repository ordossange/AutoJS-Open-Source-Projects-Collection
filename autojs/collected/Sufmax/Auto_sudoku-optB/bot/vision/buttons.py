"""Boutons : correspondance floue des libellés + zone cliquable réelle autour du texte."""

from __future__ import annotations

from dataclasses import dataclass
from typing import Any

import cv2
import numpy as np

from bot.models import Image, Rect, TextToken
from bot.ocr.engine import best_label_match


@dataclass(frozen=True)
class Button:
    rect: Rect
    token: TextToken
    label: str
    score: float

    def to_dict(self) -> dict[str, Any]:
        return {"label": self.label, "text": self.token.text, "score": round(self.score, 3), **self.rect.to_dict()}


def is_blacklisted(token: TextToken, blacklist: list[str], threshold: float) -> bool:
    return best_label_match(token.text, blacklist)[1] >= threshold if blacklist else False


def match_tokens(tokens: list[TextToken], labels: list[str], threshold: float) -> list[tuple[TextToken, str, float]]:
    """Jetons correspondant à un libellé, triés par score puis par taille de police."""
    out: list[tuple[TextToken, str, float]] = []
    for t in tokens:
        label, score = best_label_match(t.text, labels)
        if score >= threshold:
            out.append((t, label, score))
    out.sort(key=lambda x: (x[2], x[0].rect.h), reverse=True)
    return out


def refine_clickable_region(img: Image, text: Rect, tolerance: int, max_expand_frac: float, pad_frac: float) -> Rect:
    """Étend la boîte du texte à la forme de fond qui l'entoure (pastille, bouton).

    Remplissage par similarité de couleur depuis un point juste à côté du texte, borné à une
    fenêtre ; si la région touche les bords de la fenêtre sur ≥ 3 côtés, c'est le fond d'écran
    et non un bouton : repli sur la boîte du texte élargie.
    """
    H, W = img.shape[:2]
    fallback = text.padded(text.w * pad_frac / 2 + 4, text.h * pad_frac + 4).clipped(W, H)
    expand = max_expand_frac * W
    win = text.padded(expand, expand * 0.6).clipped(W, H)
    x0, y0, x1, y1 = int(win.x), int(win.y), int(win.x2), int(win.y2)
    roi = img[y0:y1, x0:x1].copy()
    if roi.size == 0:
        return fallback
    seed_x = int(text.x - x0 - 3)
    seed_y = int(text.cy - y0)
    if not (0 <= seed_x < roi.shape[1] and 0 <= seed_y < roi.shape[0]):
        return fallback
    mask = np.zeros((roi.shape[0] + 2, roi.shape[1] + 2), np.uint8)
    flags = 4 | cv2.FLOODFILL_MASK_ONLY | cv2.FLOODFILL_FIXED_RANGE | (255 << 8)
    diff = (tolerance, tolerance, tolerance)
    cv2.floodFill(roi, mask, (seed_x, seed_y), (0, 0, 0), diff, diff, flags)
    region = mask[1:-1, 1:-1] > 0
    ys, xs = np.where(region)
    if len(xs) < 20:
        return fallback
    rx0, rx1, ry0, ry1 = int(xs.min()), int(xs.max()), int(ys.min()), int(ys.max())
    touches = sum([rx0 <= 0, ry0 <= 0, rx1 >= roi.shape[1] - 1, ry1 >= roi.shape[0] - 1])
    if touches >= 3:
        return fallback
    found = Rect(x0 + rx0, y0 + ry0, rx1 - rx0 + 1, ry1 - ry0 + 1).union(text)
    if found.h > text.h * 6:
        return fallback
    return found.clipped(W, H)


def find_button(img: Image, tokens: list[TextToken], labels: list[str], blacklist: list[str],
                threshold: float, refine: bool, tolerance: int, max_expand_frac: float,
                pad_frac: float) -> Button | None:
    """Meilleur bouton correspondant aux libellés, hors liste noire."""
    for token, label, score in match_tokens(tokens, labels, threshold):
        if is_blacklisted(token, blacklist, threshold):
            continue
        H, W = img.shape[:2]
        rect = (refine_clickable_region(img, token.rect, tolerance, max_expand_frac, pad_frac) if refine
                else token.rect.padded(token.rect.w * pad_frac / 2, token.rect.h * pad_frac).clipped(W, H))
        return Button(rect=rect, token=token, label=label, score=score)
    return None


def region_is_active(img: Image, rect: Rect, min_saturation: float) -> bool:
    """Vrai si la zone est majoritairement saturée (bascule « activée », ex. pastille bleue)."""
    H, W = img.shape[:2]
    r = rect.clipped(W, H)
    crop = img[int(r.y):int(r.y2), int(r.x):int(r.x2)]
    if crop.size == 0:
        return False
    hsv = cv2.cvtColor(crop, cv2.COLOR_BGR2HSV)
    return float(np.median(hsv[:, :, 1])) >= min_saturation
