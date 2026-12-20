"""Classification d'écrans, correspondance floue, pavé numérique, liste noire."""

from __future__ import annotations

from bot.config import Config
from bot.models import GridGeometry, KeypadLayout, Rect, ScreenKind
from bot.ocr.engine import label_score, normalize_text, parse_cell_value
from bot.vision.buttons import find_button
from bot.vision.keypad import KeypadParams, detect_keypad
from bot.vision.screens import classify_screen
from tests.conftest import tok

import numpy as np


def _grid() -> GridGeometry:
    xs = [90 + i * 100 for i in range(10)]
    ys = [400 + i * 100 for i in range(10)]
    return GridGeometry(rect=Rect(90, 400, 900, 900), n=9, box_rows=3, box_cols=3, xs=xs, ys=ys, confidence=0.95)


def test_normalization_and_scores() -> None:
    assert normalize_text("  Débutant ! ") == "debutant"
    assert label_score("Debutant", "Débutant") == 1.0
    assert label_score("Nouvelle partie", "Nouvelle partie") == 1.0
    assert label_score("Nouvel1e partie", "Nouvelle partie") > 0.85
    assert label_score("OK", "OK") == 1.0
    assert label_score("BOOK", "OK") == 0.0  # libellés courts : égalité stricte
    assert label_score("Facile", "Débutant") < 0.5


def test_parse_cell_value_with_ocr_confusions() -> None:
    alpha = [str(i) for i in range(1, 10)]
    assert parse_cell_value("7", alpha) == 7
    assert parse_cell_value("l", alpha) == 1
    assert parse_cell_value("S", alpha) == 5
    assert parse_cell_value("0", alpha) is None
    assert parse_cell_value("12", alpha) is None
    hexa = [str(i) for i in range(1, 10)] + ["A", "B", "C"]
    assert parse_cell_value("b", hexa) == 11


def test_end_screen_with_debutant_is_not_difficulty(cfg: Config) -> None:
    """Régression du bug historique : l'écran de fin contient « Débutant » (statistiques)."""
    tokens = [tok("Coup de génie !"), tok("Difficulté"), tok("Débutant"), tok("Temps"), tok("Score"),
              tok("Meilleur temps hebdomadaire"), tok("Statistiques"), tok("Nouvelle partie", y=1400)]
    a = classify_screen(cfg, tokens, None, None, 1080, 2340)
    assert a.kind == ScreenKind.END and a.screen_id == "game_end"


def test_difficulty_requires_three_levels(cfg: Config) -> None:
    tokens = [tok("Débutant", y=800), tok("Facile", y=950), tok("Moyen", y=1100), tok("Difficile", y=1250)]
    a = classify_screen(cfg, tokens, None, None, 1080, 2340)
    assert a.screen_id == "difficulty"
    a2 = classify_screen(cfg, [tok("Débutant")], None, None, 1080, 2340)
    assert a2.screen_id != "difficulty"


def test_home_and_popups_priority(cfg: Config) -> None:
    assert classify_screen(cfg, [tok("Nouvelle partie")], None, None, 1080, 2340).screen_id == "home"
    rate = [tok("Aimez-vous Sudoku ?"), tok("Plus tard"), tok("Nouvelle partie")]
    assert classify_screen(cfg, rate, None, None, 1080, 2340).screen_id == "rate"
    ad = [tok("Publicité"), tok("Installer")]
    assert classify_screen(cfg, ad, _grid(), None, 1080, 2340).kind == ScreenKind.AD


def test_real_flow_tokens_from_screenshots(cfg: Config) -> None:
    """Jeux de jetons reproduisant les captures réelles du dépôt (raw_02, 03, 06, 07, 08)."""
    sheet = [tok("Nouvelle partie"), tok("Taux de victoire hebdomadaire : 40%"), tok("Débutant"),
             tok("Facile"), tok("Moyen"), tok("Difficile"), tok("Expert"), tok("Extrême"), tok("Rapide")]
    assert classify_screen(cfg, sheet, None, None, 1080, 2340).screen_id == "difficulty"          # raw_02
    end_with_sheet = [tok("Nouveau Meilleur Temps !"), tok("Un jeu précis du début à la fin !")] + sheet
    assert classify_screen(cfg, end_with_sheet, None, None, 1080, 2340).screen_id == "difficulty"  # raw_08
    end = [tok("Nouveau Meilleur Temps !"), tok("Difficulté"), tok("Débutant"), tok("Temps"), tok("Score"),
           tok("Meilleur temps hebdomadaire"), tok("Statistiques"), tok("Nouvelle partie")]
    assert classify_screen(cfg, end, None, None, 1080, 2340).screen_id == "game_end"              # raw_07
    win = [tok("Bien joué !"), tok("Vous avez gagné 3 parties consécutives !"), tok("OK"),
           tok("Nouvelle partie", conf=0.7)]
    a = classify_screen(cfg, win, None, None, 1080, 2340)
    assert a.screen_id == "win_popup"                                                              # raw_06
    intro = [tok("Plus de 19.45% joueurs sont restés bloqués sur ce niveau corsé !")]
    assert classify_screen(cfg, intro, None, None, 1080, 2340).kind == ScreenKind.TRANSITION      # raw_03


def test_game_needs_grid_and_keypad(cfg: Config) -> None:
    keypad = KeypadLayout(keys={i: Rect(i * 100, 1900, 90, 120) for i in range(1, 10)}, confidence=0.95)
    assert classify_screen(cfg, [], _grid(), keypad, 1080, 2340).kind == ScreenKind.GAME
    assert classify_screen(cfg, [], _grid(), None, 1080, 2340).kind == ScreenKind.TRANSITION
    assert classify_screen(cfg, [], None, None, 1080, 2340).kind == ScreenKind.UNKNOWN


def test_keypad_detection_and_inference(cfg: Config) -> None:
    p = KeypadParams.from_dict(cfg.section("keypad"))
    alpha = [str(i) for i in range(1, 10)]
    # Chiffres 1..9 sauf 4 (masqué car terminé) + un petit compteur parasite + le minuteur
    tokens = [tok(str(v), x=60 + (v - 1) * 110, y=1900, w=40, h=70) for v in range(1, 10) if v != 4]
    tokens.append(tok("3", x=500, y=1985, w=15, h=20))
    tokens.append(tok("02:06", x=500, y=200, w=100, h=40))
    kp = detect_keypad(tokens, _grid(), 1080, 2340, alpha, p)
    assert kp is not None
    assert set(kp.keys) == set(range(1, 10))
    assert kp.inferred == {4}
    assert abs(kp.keys[4].cx - (60 + 3 * 110 + 20)) < 5
    assert kp.confidence >= 0.7


def test_keypad_merged_row_token(cfg: Config) -> None:
    p = KeypadParams.from_dict(cfg.section("keypad"))
    alpha = [str(i) for i in range(1, 10)]
    kp = detect_keypad([tok("123456789", x=50, y=1900, w=990, h=70)], _grid(), 1080, 2340, alpha, p)
    assert kp is not None and len(kp.keys) == 9
    assert kp.keys[1].cx < kp.keys[9].cx


def test_blacklist_never_tapped(cfg: Config) -> None:
    img = np.full((2340, 1080, 3), 240, np.uint8)
    tokens = [tok("Installer et fermer", y=1000)]
    assert find_button(img, tokens, ["fermer"], ["Installer"], 0.8, False, 18, 0.3, 0.35) is None
    tokens.append(tok("Fermer", y=1500))
    b = find_button(img, tokens, ["Fermer"], ["Installer"], 0.8, True, 18, 0.3, 0.35)
    assert b is not None and b.token.text == "Fermer"


def test_button_region_refined_to_pill() -> None:
    import cv2

    img = np.full((2340, 1080, 3), 240, np.uint8)
    cv2.rectangle(img, (90, 1340), (990, 1440), (220, 90, 30), -1)
    cv2.putText(img, "Nouvelle partie", (300, 1405), cv2.FONT_HERSHEY_SIMPLEX, 1.5, (255, 255, 255), 3)
    t = tok("Nouvelle partie", x=300, y=1370, w=380, h=45)
    b = find_button(img, [t], ["Nouvelle partie"], [], 0.8, True, 18, 0.5, 0.35)
    assert b is not None
    assert b.rect.x <= 95 and b.rect.x2 >= 985
