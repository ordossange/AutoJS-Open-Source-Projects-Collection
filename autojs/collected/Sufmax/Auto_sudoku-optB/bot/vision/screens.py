"""Classification de l'écran courant par catalogue déclaratif (config `screens`)."""

from __future__ import annotations

from typing import Any

from bot.config import Config
from bot.models import GridGeometry, Image, KeypadLayout, ScreenAnalysis, ScreenKind, TextToken
from bot.ocr.engine import OcrEngine, best_label_match, default_alphabet, detect_scaled
from bot.vision.grid import GridParams, detect_grid
from bot.vision.keypad import KeypadParams, detect_keypad

_KIND_MAP: dict[str, ScreenKind] = {
    "ad": ScreenKind.AD, "popup": ScreenKind.POPUP, "end": ScreenKind.END,
    "menu": ScreenKind.MENU, "transition": ScreenKind.TRANSITION,
}


def matched_labels(tokens: list[TextToken], labels: list[str], threshold: float) -> dict[str, float]:
    """Libellés distincts trouvés (score max par libellé normalisé)."""
    found: dict[str, float] = {}
    for label in labels:
        best = 0.0
        for t in tokens:
            best = max(best, best_label_match(t.text, [label])[1])
        if best >= threshold:
            key = label.lower()
            found[key] = max(found.get(key, 0.0), best)
    return found


def classify_screen(cfg: Config, tokens: list[TextToken], grid: GridGeometry | None,
                    keypad: KeypadLayout | None, width: int, height: int) -> ScreenAnalysis:
    """Fonction pure : catalogue d'écrans (ordre = priorité), puis grille jouable, puis inconnu."""
    threshold = cfg.f("ocr.label_match_threshold")
    grid_ok = grid is not None
    keypad_ok = keypad is not None and keypad.confidence >= cfg.f("keypad.min_confidence")
    entries: list[dict[str, Any]] = cfg.get("screens")
    for entry in entries:
        labels = cfg.labels(entry["match_any"])
        found = matched_labels(tokens, labels, threshold)
        if len(found) < int(entry.get("min_matches", 1)):
            continue
        excludes = cfg.labels(entry["exclude_any"]) if entry.get("exclude_any") else []
        if excludes and matched_labels(tokens, excludes, threshold):
            continue
        req = entry.get("requires_grid")
        if req is True and not grid_ok:
            continue
        if req is False and grid_ok:
            continue
        conf = min(1.0, sum(found.values()) / len(found))
        return ScreenAnalysis(kind=_KIND_MAP[entry["kind"]], screen_id=str(entry["id"]), confidence=conf,
                              width=width, height=height, tokens=tokens, grid=grid, keypad=keypad,
                              action=dict(entry.get("action") or {"type": "wait"}), matched=sorted(found))
    if grid_ok and keypad_ok and grid is not None and keypad is not None:
        return ScreenAnalysis(kind=ScreenKind.GAME, screen_id="game",
                              confidence=min(grid.confidence, keypad.confidence), width=width, height=height,
                              tokens=tokens, grid=grid, keypad=keypad, action=None)
    if grid_ok and grid is not None:
        # Grille sans pavé exploitable : texte d'introduction ou animation en cours
        return ScreenAnalysis(kind=ScreenKind.TRANSITION, screen_id="grid_without_keypad",
                              confidence=grid.confidence, width=width, height=height, tokens=tokens,
                              grid=grid, keypad=keypad, action={"type": "wait"})
    return ScreenAnalysis(kind=ScreenKind.UNKNOWN, screen_id="unknown", confidence=0.0, width=width,
                          height=height, tokens=tokens, grid=None, keypad=None, action=None)


class ScreenAnalyzer:
    """Capture → jetons OCR + grille + pavé → ScreenAnalysis."""

    def __init__(self, cfg: Config, ocr: OcrEngine) -> None:
        self.cfg = cfg
        self.ocr = ocr

    def tokens(self, img: Image) -> list[TextToken]:
        return detect_scaled(self.ocr, img, self.cfg.i("ocr.max_side"), self.cfg.f("ocr.min_text_confidence"))

    def analyze(self, img: Image) -> ScreenAnalysis:
        h, w = img.shape[:2]
        tokens = self.tokens(img)
        grid = detect_grid(img, GridParams.from_dict(self.cfg.section("grid")))
        keypad = None
        if grid is not None:
            alphabet = default_alphabet(grid.n, self.cfg.get("digits.alphabet"))
            keypad = detect_keypad(tokens, grid, w, h, alphabet, KeypadParams.from_dict(self.cfg.section("keypad")))
        return classify_screen(self.cfg, tokens, grid, keypad, w, h)
