"""Moteurs OCR (RapidOCR / Tesseract), normalisation et scoring de correspondance."""

from __future__ import annotations

import difflib
import re
import threading
import unicodedata
from typing import Any, Protocol

import cv2
import numpy as np

from bot.models import Image, Rect, TextToken


class OcrError(Exception):
    """Moteur OCR indisponible ou en échec."""


class OcrEngine(Protocol):
    """Interface commune des moteurs OCR."""

    name: str

    def detect(self, image: Image) -> list[TextToken]:
        """Détection + reconnaissance : jetons en coordonnées de `image`."""
        ...

    def recognize(self, image: Image) -> tuple[str, float]:
        """Reconnaissance seule sur un recadrage (une ligne de texte)."""
        ...


# --------------------------------------------------------------------------- RapidOCR
class RapidOcrEngine:
    """RapidOCR (PaddleOCR converti ONNX) : boîtes + scores, CPU, sans dépendance système."""

    name = "rapidocr"

    def __init__(self) -> None:
        try:
            from rapidocr_onnxruntime import RapidOCR  # type: ignore[import-not-found]
        except ImportError as exc:
            raise OcrError(
                "rapidocr_onnxruntime absent : `pip install --no-deps rapidocr_onnxruntime==1.3.24`"
            ) from exc
        self._engine: Any = RapidOCR()
        self._lock = threading.Lock()  # la session ONNX n'est pas garantie réentrante

    def detect(self, image: Image) -> list[TextToken]:
        with self._lock:
            result, _elapsed = self._engine(image)
        tokens: list[TextToken] = []
        for item in result or []:
            if not isinstance(item, (list, tuple)) or len(item) < 3:
                continue
            box, text, score = item[0], str(item[1]), float(item[2])
            tokens.append(TextToken(text=text, rect=Rect.from_points(box), confidence=score))
        return tokens

    def recognize(self, image: Image) -> tuple[str, float]:
        with self._lock:
            result, _elapsed = self._engine(image, use_det=False, use_cls=False)
        if not result:
            return "", 0.0
        first = result[0]
        if isinstance(first, (list, tuple)):
            if len(first) == 2:
                return str(first[0]), float(first[1])
            if len(first) >= 3:
                return str(first[1]), float(first[2])
        return "", 0.0


# --------------------------------------------------------------------------- Tesseract
class TesseractEngine:
    """Tesseract via pytesseract : regroupement des mots par ligne."""

    name = "tesseract"

    def __init__(self, lang: str) -> None:
        try:
            import pytesseract  # type: ignore[import-untyped]
        except ImportError as exc:
            raise OcrError("pytesseract absent") from exc
        self._tess: Any = pytesseract
        self.lang = lang
        try:
            self._tess.get_tesseract_version()
        except Exception as exc:  # binaire absent
            raise OcrError("binaire tesseract introuvable (apt install tesseract-ocr tesseract-ocr-fra)") from exc

    def detect(self, image: Image) -> list[TextToken]:
        data = self._tess.image_to_data(image, lang=self.lang, config="--psm 11",
                                        output_type=self._tess.Output.DICT)
        lines: dict[tuple[int, int, int], list[int]] = {}
        for i, word in enumerate(data["text"]):
            if not str(word).strip() or float(data["conf"][i]) < 0:
                continue
            key = (int(data["block_num"][i]), int(data["par_num"][i]), int(data["line_num"][i]))
            lines.setdefault(key, []).append(i)
        tokens: list[TextToken] = []
        for idx in lines.values():
            text = " ".join(str(data["text"][i]) for i in idx)
            x1 = min(int(data["left"][i]) for i in idx)
            y1 = min(int(data["top"][i]) for i in idx)
            x2 = max(int(data["left"][i]) + int(data["width"][i]) for i in idx)
            y2 = max(int(data["top"][i]) + int(data["height"][i]) for i in idx)
            conf = float(np.mean([float(data["conf"][i]) for i in idx])) / 100.0
            tokens.append(TextToken(text=text, rect=Rect(x1, y1, x2 - x1, y2 - y1), confidence=conf))
        return tokens

    def recognize(self, image: Image) -> tuple[str, float]:
        data = self._tess.image_to_data(image, lang=self.lang, config="--psm 7",
                                        output_type=self._tess.Output.DICT)
        words = [(str(w), float(c)) for w, c in zip(data["text"], data["conf"]) if str(w).strip() and float(c) >= 0]
        if not words:
            return "", 0.0
        return " ".join(w for w, _ in words), float(np.mean([c for _, c in words])) / 100.0


def create_engine(engine: str, tesseract_lang: str = "fra+eng") -> OcrEngine:
    """Fabrique : `rapidocr` ou `tesseract`. Lève OcrError si indisponible."""
    if engine == "rapidocr":
        return RapidOcrEngine()
    if engine == "tesseract":
        return TesseractEngine(tesseract_lang)
    raise OcrError(f"Moteur OCR inconnu : {engine}")


def detect_scaled(engine: OcrEngine, image: Image, max_side: int, min_conf: float) -> list[TextToken]:
    """OCR plein écran sur une image réduite ; jetons ramenés en coordonnées d'origine."""
    h, w = image.shape[:2]
    k = min(1.0, float(max_side) / float(max(h, w)))
    work = cv2.resize(image, (int(w * k), int(h * k)), interpolation=cv2.INTER_AREA) if k < 1.0 else image
    tokens = engine.detect(work)
    inv = 1.0 / k
    return [TextToken(t.text, t.rect.scaled(inv), t.confidence) for t in tokens if t.confidence >= min_conf]


# --------------------------------------------------------------------------- texte
_SPACES = re.compile(r"\s+")


def normalize_text(text: str) -> str:
    """Minuscules, sans accents, apostrophes unifiées, espaces compactés, ponctuation de bord retirée."""
    decomposed = unicodedata.normalize("NFKD", text)
    stripped = "".join(ch for ch in decomposed if not unicodedata.combining(ch))
    stripped = stripped.replace("’", "'").replace("`", "'").lower()
    stripped = _SPACES.sub(" ", stripped).strip()
    return stripped.strip(" .,:;!?«»\"()[]")


def label_score(text: str, label: str) -> float:
    """Similarité 0..1 entre un texte lu et un libellé attendu.

    - libellés très courts (≤ 2 caractères, ex. « OK », « X ») : égalité stricte seulement ;
    - inclusion du libellé dans le texte : 0.97 ;
    - sinon meilleur ratio difflib sur des fenêtres de même longueur (tolère OCR bruité).
    """
    t, lab = normalize_text(text), normalize_text(label)
    if not t or not lab:
        return 0.0
    if t == lab:
        return 1.0
    if len(lab) <= 2:
        return 0.0
    if lab in t:
        return 0.97 if len(lab) >= 4 else (0.9 if len(t) <= len(lab) + 2 else 0.0)
    best = difflib.SequenceMatcher(None, t, lab).ratio()
    if len(t) > len(lab):
        span = len(lab)
        for start in range(0, len(t) - span + 1):
            best = max(best, difflib.SequenceMatcher(None, t[start:start + span], lab).ratio())
    return best


def best_label_match(text: str, labels: list[str]) -> tuple[str, float]:
    """Meilleur libellé et son score."""
    best_label, best = "", 0.0
    for label in labels:
        score = label_score(text, label)
        if score > best:
            best_label, best = label, score
    return best_label, best


_OCR_DIGIT_FIXES: dict[str, str] = {
    "l": "1", "I": "1", "|": "1", "i": "1", "!": "1", "]": "1", "[": "1",
    "S": "5", "s": "5", "B": "8", "g": "9", "q": "9", "Z": "2", "z": "2",
    "O": "0", "o": "0", "D": "0", "T": "7", "?": "7",
}


def parse_cell_value(text: str, alphabet: list[str]) -> int | None:
    """Convertit un texte OCR en valeur 1..N selon l'alphabet ; None si invalide/ambigu."""
    raw = re.sub(r"[\s.,:;'\"`_\-]", "", text)
    if not raw:
        return None
    if raw in alphabet:
        return alphabet.index(raw) + 1
    upper = raw.upper()
    if upper in alphabet:
        return alphabet.index(upper) + 1
    fixed = "".join(_OCR_DIGIT_FIXES.get(ch, ch) for ch in raw)
    if fixed in alphabet:
        return alphabet.index(fixed) + 1
    return None


def default_alphabet(n: int, configured: list[str] | None = None) -> list[str]:
    """Alphabet des symboles : configuré, sinon « 1 ».. « N »."""
    if configured:
        if len(configured) < n:
            raise OcrError(f"digits.alphabet contient {len(configured)} symboles, {n} requis")
        return [str(s) for s in configured[:n]]
    return [str(i) for i in range(1, n + 1)]
