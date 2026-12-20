"""Modèles de données partagés : géométrie, détections, lectures, analyses d'écran."""

from __future__ import annotations

from dataclasses import dataclass, field
from enum import Enum
from typing import Any

import numpy as np
import numpy.typing as npt

Image = npt.NDArray[np.uint8]
"""Image OpenCV BGR (H, W, 3) ou niveaux de gris (H, W)."""


@dataclass(frozen=True)
class Rect:
    """Rectangle en pixels (coin haut-gauche + taille)."""

    x: float
    y: float
    w: float
    h: float

    @property
    def x2(self) -> float:
        return self.x + self.w

    @property
    def y2(self) -> float:
        return self.y + self.h

    @property
    def cx(self) -> float:
        return self.x + self.w / 2.0

    @property
    def cy(self) -> float:
        return self.y + self.h / 2.0

    @property
    def area(self) -> float:
        return max(0.0, self.w) * max(0.0, self.h)

    def contains(self, px: float, py: float) -> bool:
        return self.x <= px <= self.x2 and self.y <= py <= self.y2

    def scaled_about_center(self, fx: float, fy: float | None = None) -> "Rect":
        fy = fx if fy is None else fy
        nw, nh = self.w * fx, self.h * fy
        return Rect(self.cx - nw / 2.0, self.cy - nh / 2.0, nw, nh)

    def padded(self, px: float, py: float) -> "Rect":
        return Rect(self.x - px, self.y - py, self.w + 2 * px, self.h + 2 * py)

    def clipped(self, width: float, height: float) -> "Rect":
        x1, y1 = max(0.0, self.x), max(0.0, self.y)
        x2, y2 = min(width, self.x2), min(height, self.y2)
        return Rect(x1, y1, max(0.0, x2 - x1), max(0.0, y2 - y1))

    def union(self, other: "Rect") -> "Rect":
        x1, y1 = min(self.x, other.x), min(self.y, other.y)
        x2, y2 = max(self.x2, other.x2), max(self.y2, other.y2)
        return Rect(x1, y1, x2 - x1, y2 - y1)

    def scaled(self, k: float) -> "Rect":
        return Rect(self.x * k, self.y * k, self.w * k, self.h * k)

    def translated(self, dx: float, dy: float) -> "Rect":
        return Rect(self.x + dx, self.y + dy, self.w, self.h)

    def to_dict(self) -> dict[str, float]:
        return {"x": round(self.x, 1), "y": round(self.y, 1), "w": round(self.w, 1), "h": round(self.h, 1)}

    @staticmethod
    def from_points(points: list[list[float]] | list[tuple[float, float]]) -> "Rect":
        xs = [float(p[0]) for p in points]
        ys = [float(p[1]) for p in points]
        return Rect(min(xs), min(ys), max(xs) - min(xs), max(ys) - min(ys))


@dataclass(frozen=True)
class TextToken:
    """Texte détecté par OCR, en coordonnées écran."""

    text: str
    rect: Rect
    confidence: float


@dataclass
class GridGeometry:
    """Géométrie de grille déduite de l'image (jamais supposée)."""

    rect: Rect
    n: int
    box_rows: int
    box_cols: int
    xs: list[float]
    ys: list[float]
    confidence: float
    method: str = "contour+lattice"

    def cell_rect(self, row: int, col: int) -> Rect:
        return Rect(self.xs[col], self.ys[row], self.xs[col + 1] - self.xs[col], self.ys[row + 1] - self.ys[row])

    @property
    def cell_size(self) -> float:
        return (self.rect.w / self.n + self.rect.h / self.n) / 2.0

    def to_dict(self) -> dict[str, Any]:
        return {
            "rect": self.rect.to_dict(), "n": self.n, "box": [self.box_rows, self.box_cols],
            "confidence": round(self.confidence, 3), "method": self.method,
        }


class CellKind(str, Enum):
    EMPTY = "empty"
    GIVEN = "given"
    USER = "user"
    ERROR = "error"
    UNKNOWN = "unknown"


@dataclass
class CellReading:
    row: int
    col: int
    value: int
    kind: CellKind
    confidence: float
    ink_ratio: float


@dataclass
class GridReading:
    geometry: GridGeometry
    cells: list[list[CellReading]]

    def values(self) -> list[list[int]]:
        return [[c.value for c in row] for row in self.cells]

    def kinds(self) -> list[list[CellKind]]:
        return [[c.kind for c in row] for row in self.cells]

    @property
    def confidence(self) -> float:
        flat = [c.confidence for row in self.cells for c in row]
        return min(flat) if flat else 0.0

    def low_confidence(self, threshold: float) -> list[CellReading]:
        return [c for row in self.cells for c in row if c.confidence < threshold]

    def filled_count(self) -> int:
        return sum(1 for row in self.cells for c in row if c.value > 0)


@dataclass
class KeypadLayout:
    keys: dict[int, Rect]
    confidence: float
    inferred: set[int] = field(default_factory=set)

    def to_dict(self) -> dict[str, Any]:
        return {"keys": sorted(self.keys), "inferred": sorted(self.inferred), "confidence": round(self.confidence, 3)}


class ScreenKind(str, Enum):
    GAME = "game"
    MENU = "menu"
    POPUP = "popup"
    END = "end"
    AD = "ad"
    TRANSITION = "transition"
    UNKNOWN = "unknown"


@dataclass
class ScreenAnalysis:
    kind: ScreenKind
    screen_id: str
    confidence: float
    width: int
    height: int
    tokens: list[TextToken] = field(default_factory=list)
    grid: GridGeometry | None = None
    keypad: KeypadLayout | None = None
    action: dict[str, Any] | None = None
    matched: list[str] = field(default_factory=list)

    def signature(self) -> str:
        """Empreinte grossière de l'écran (pour détecter un changement après une action)."""
        words = sorted({t.text.strip().lower() for t in self.tokens if len(t.text.strip()) > 2})[:25]
        return f"{self.kind.value}:{self.screen_id}:{'|'.join(words)}"

    def to_dict(self) -> dict[str, Any]:
        return {
            "kind": self.kind.value, "screen_id": self.screen_id, "confidence": round(self.confidence, 3),
            "size": [self.width, self.height], "matched": self.matched,
            "grid": self.grid.to_dict() if self.grid else None,
            "keypad": self.keypad.to_dict() if self.keypad else None,
            "tokens": [{"text": t.text, "conf": round(t.confidence, 2), **t.rect.to_dict()} for t in self.tokens[:60]],
        }
