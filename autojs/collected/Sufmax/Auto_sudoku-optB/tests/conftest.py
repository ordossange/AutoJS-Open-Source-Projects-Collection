"""Fixtures communes : configuration isolée, générateur de grilles synthétiques, faux OCR."""

from __future__ import annotations

import shutil
import sys
from pathlib import Path

import cv2
import numpy as np
import pytest

ROOT = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(ROOT))

from bot.config import Config  # noqa: E402
from bot.models import Rect, TextToken  # noqa: E402

FIXTURES = ROOT / "tests" / "fixtures" / "screens"


@pytest.fixture()
def cfg(tmp_path: Path) -> Config:
    """Configuration réelle, surcouche isolée dans un répertoire temporaire."""
    shutil.copy(ROOT / "config" / "config.yaml", tmp_path / "config.yaml")
    return Config(path=tmp_path / "config.yaml", override_path=tmp_path / "override.yaml")


def tok(text: str, x: float = 100, y: float = 100, w: float = 200, h: float = 40, conf: float = 0.95) -> TextToken:
    return TextToken(text=text, rect=Rect(x, y, w, h), confidence=conf)


def render_grid(values: list[list[int]], box_rows: int, box_cols: int, size: int = 900,
                screen: tuple[int, int] = (1080, 2000), top: int = 300,
                user_cells: set[tuple[int, int]] | None = None) -> tuple[np.ndarray, tuple[int, int, int]]:
    """Dessine une grille réaliste (lignes fines claires, lignes de bloc épaisses foncées).

    Renvoie (image BGR, (x0, y0, taille)).
    """
    w, h = screen
    img = np.full((h, w, 3), 250, np.uint8)
    n = len(values)
    x0 = (w - size) // 2
    y0 = top
    step = size / n
    for i in range(n + 1):
        thick = i % box_cols == 0
        color = (40, 40, 40) if thick else (200, 200, 200)
        t = 6 if thick else 2
        x = int(round(x0 + i * step))
        cv2.line(img, (x, y0), (x, y0 + size), color, t)
    for i in range(n + 1):
        thick = i % box_rows == 0
        color = (40, 40, 40) if thick else (200, 200, 200)
        t = 6 if thick else 2
        y = int(round(y0 + i * step))
        cv2.line(img, (x0, y), (x0 + size, y), color, t)
    for r in range(n):
        for c in range(n):
            v = values[r][c]
            if not v:
                continue
            color = (220, 90, 30) if user_cells and (r, c) in user_cells else (30, 30, 30)
            text = str(v)
            scale = step / 45.0
            (tw, th), _ = cv2.getTextSize(text, cv2.FONT_HERSHEY_SIMPLEX, scale, 3)
            cx = int(x0 + c * step + step / 2 - tw / 2)
            cy = int(y0 + r * step + step / 2 + th / 2)
            cv2.putText(img, text, (cx, cy), cv2.FONT_HERSHEY_SIMPLEX, scale, color, 3, cv2.LINE_AA)
    return img, (x0, y0, size)


class FakeOcr:
    """OCR déterministe pour les tests : connaît la vérité terrain des cases."""

    name = "fake"

    def __init__(self, tokens: list[TextToken] | None = None, recognize_map: dict[tuple[int, int], str] | None = None) -> None:
        self.tokens = tokens or []
        self.recognize_queue: list[tuple[str, float]] = []

    def detect(self, image: np.ndarray) -> list[TextToken]:
        return list(self.tokens)

    def recognize(self, image: np.ndarray) -> tuple[str, float]:
        if self.recognize_queue:
            return self.recognize_queue.pop(0)
        return "", 0.0
