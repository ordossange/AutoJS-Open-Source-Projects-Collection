"""Détection de grille : synthétiques 4×4 / 6×6 / 9×9 / 12×12 + capture réelle du jeu."""

from __future__ import annotations

import cv2
import pytest

from bot.config import Config
from bot.models import CellKind
from bot.vision.digits import DigitParams, classify_ink, ink_mask, read_grid
from bot.vision.grid import GridParams, detect_grid, infer_block
from tests.conftest import FIXTURES, FakeOcr, render_grid


@pytest.mark.parametrize("n,br,bc", [(4, 2, 2), (6, 2, 3), (9, 3, 3), (12, 3, 4), (8, 2, 4)])
def test_geometry_deduced_from_image(cfg: Config, n: int, br: int, bc: int) -> None:
    img, (x0, y0, size) = render_grid([[0] * n for _ in range(n)], br, bc)
    geom = detect_grid(img, GridParams.from_dict(cfg.section("grid")))
    assert geom is not None, "grille non détectée"
    assert geom.n == n
    assert (geom.box_rows, geom.box_cols) == (br, bc)
    assert abs(geom.rect.x - x0) < 6 and abs(geom.rect.w - size) < 10
    assert geom.confidence >= 0.7


def test_geometry_independent_of_resolution(cfg: Config) -> None:
    for screen, size in (((720, 1280), 640), ((1440, 3120), 1300)):
        img, _ = render_grid([[0] * 9 for _ in range(9)], 3, 3, size=size, screen=screen, top=200)
        geom = detect_grid(img, GridParams.from_dict(cfg.section("grid")))
        assert geom is not None and geom.n == 9 and geom.box_rows == 3


def test_no_grid_on_blank_screen(cfg: Config) -> None:
    import numpy as np

    img = np.full((2000, 1080, 3), 245, np.uint8)
    cv2.putText(img, "Nouvelle partie", (200, 1000), cv2.FONT_HERSHEY_SIMPLEX, 2, (0, 0, 0), 4)
    assert detect_grid(img, GridParams.from_dict(cfg.section("grid"))) is None


def test_infer_block_rejects_flat_strengths() -> None:
    k, contrast = infer_block([10.0] * 10, 9)
    assert contrast < 1.25
    k2, contrast2 = infer_block([30, 10, 10, 30, 10, 10, 30, 10, 10, 30], 9)
    assert k2 == 3 and contrast2 > 2


def test_ink_and_color_classification(cfg: Config) -> None:
    values = [[0] * 9 for _ in range(9)]
    values[0][0] = 5
    values[0][1] = 7
    img, _ = render_grid(values, 3, 3, user_cells={(0, 1)})
    p = DigitParams.from_dict(cfg.section("digits"))
    geom = detect_grid(img, GridParams.from_dict(cfg.section("grid")))
    assert geom is not None
    hsv = cv2.cvtColor(img, cv2.COLOR_BGR2HSV)
    gray = cv2.cvtColor(img, cv2.COLOR_BGR2GRAY)
    kinds = []
    for c in (0, 1):
        r = geom.cell_rect(0, c).scaled_about_center(0.7)
        sl = (slice(int(r.y), int(r.y2)), slice(int(r.x), int(r.x2)))
        m = ink_mask(gray[sl], p.ink_delta)
        kinds.append(classify_ink(hsv[sl], m, p))
    assert kinds == [CellKind.GIVEN, CellKind.USER]


def test_read_grid_with_cell_recognition(cfg: Config) -> None:
    values = [[0] * 4 for _ in range(4)]
    values[1][2] = 3
    img, _ = render_grid(values, 2, 2, size=800)
    geom = detect_grid(img, GridParams.from_dict(cfg.section("grid")))
    assert geom is not None
    ocr = FakeOcr()
    ocr.recognize_queue = [("3", 0.97)]
    reading = read_grid(img, geom, ocr, DigitParams.from_dict(cfg.section("digits")))
    assert reading.values()[1][2] == 3
    assert reading.filled_count() == 1
    assert reading.cells[0][0].kind == CellKind.EMPTY


def test_unreadable_cell_is_never_guessed(cfg: Config) -> None:
    values = [[0] * 4 for _ in range(4)]
    values[0][0] = 2
    img, _ = render_grid(values, 2, 2, size=800)
    geom = detect_grid(img, GridParams.from_dict(cfg.section("grid")))
    assert geom is not None
    reading = read_grid(img, geom, FakeOcr(), DigitParams.from_dict(cfg.section("digits")))
    cell = reading.cells[0][0]
    assert cell.kind == CellKind.UNKNOWN and cell.value == 0 and cell.confidence == 0.0


@pytest.mark.parametrize("name", ["game_9x9.jpg", "game_red_digits.jpg"])
def test_real_screenshot_grid(cfg: Config, name: str) -> None:
    path = FIXTURES / name
    if not path.exists():
        pytest.skip("capture absente")
    img = cv2.imread(str(path))
    geom = detect_grid(img, GridParams.from_dict(cfg.section("grid")))
    assert geom is not None, "grille non détectée sur la capture réelle"
    assert geom.n == 9 and (geom.box_rows, geom.box_cols) == (3, 3)
    h, w = img.shape[:2]
    assert geom.rect.w > 0.8 * w
