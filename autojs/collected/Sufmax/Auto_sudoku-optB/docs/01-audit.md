# Phase 1.1 — Audit du dépôt existant

> Dépôt audité : `touslesmanga002-a11y/Auto_sudoku-android-main` (clone réel, 9 035 lignes, 29 captures).
> Légende : **[VÉRIFIÉ]** = constaté dans le code ; **[PROBABLE]** = déduit de la lecture, non reproduit en exécution ; **[HYPOTHÈSE]** = à confirmer.

## Architecture actuelle

```
Téléphone (Redmi Note 13)
  Jeu easy.sudoku.puzzle.solver.free
  AutoJs6  autojs/agent.js (511 l.)   = yeux + mains (captureScreen, press, OCR AutoJs)
     ⇅ HTTP long-polling 127.0.0.1:8765
  Termux   server/sudokubot (Python)  = cerveau
           server.py      (278 l.)  serveur HTTP + page web/
           controller.py  (2 840 l.) orchestration, menus, popups, salves, watchdog
           vision.py      (891 l.)  grille par « crêtes », gabarits de chiffres, pavé
           spots.py       (619 l.)  emplacements mémorisés (emplacements/*.jpg → data/spots.json)
           solver.py      (151 l.)  backtracking MRV N×N, blocs br×bc
           speed.py       (109 l.)  paliers + mode auto
           human.py       (88 l.)   dispersion des appuis
  config.json (480 l.) / config.example.json (257 l.)
```

| Fichier | Rôle | Dépendance Termux/AutoJs6 | Verdict |
|---|---|---|---|
| `autojs/agent.js` | capture, appuis, OCR, barre flottante | 100 % AutoJs6 | **abandonné** (remplacé par ADB) |
| `server/sudokubot/server.py` | pont HTTP agent ↔ cerveau | Termux | **abandonné** (remplacé par lien sortant WS/HTTP) |
| `controller.py` | god-object de 2 840 lignes | indirecte | **réécrit** en machine à états + catalogue d'écrans déclaratif |
| `vision.py` | détection grille / chiffres | aucune | **idée récupérée** (crêtes de lignes, épaisseur → blocs), code réécrit |
| `spots.py`, `emplacements/` | coordonnées mémorisées | aucune | **supprimé** (exigence « zéro emplacement prédéfini ») |
| `solver.py` | solveur générique | aucune | **réécrit** (itératif, monotonic, typé) |
| `speed.py`, `human.py` | vitesse, humanisation | aucune | **réécrits** (bugs ci-dessous) |
| `config.json` | libellés FR/EN, catalogue de pop-ups | — | **libellés migrés** dans `config/config.yaml` |
| `tests/` | 2 126 lignes de tests | — | les cas pop-ups ont inspiré `tests/test_screens.py` |

## Coordonnées en dur repérées **[VÉRIFIÉ]** — toutes supprimées

| Clé (`config.json` → `menus`) | Valeur | Usage |
|---|---|---|
| `fallback_taps.nouvelle_partie` | `[0.3199, 0.895]` | appui **aveugle** si le texte n'est pas trouvé |
| `rate_close_pos` | `[0.5, 0.625]` (« calibré sur 1080×2340 ») | fermeture pop-up notation |
| `streak_flame_pos` / `streak_retour_pos` | `[0.5, 0.32]` / `[0.5, 0.92]` | écran « série » |
| `bonus_close_pos`, `win_ok_pos` | `[0.5, 0.72]`, `[0.5, 0.73]` | pop-ups bonus / victoire |
| `tutorial_next_pos`, `tutorial_close_pos`, `astuce_pos` | divers | didacticiel / astuce |
| `spots_enabled`, `learn_buttons` | `true` | hitboxes mémorisées + **apprentissage persistant des positions** |
| `vision.box_table`, `vision.force_box`, `force_size` | table N → blocs | géométrie **supposée** au lieu d'être déduite |

## Bugs et erreurs logiques identifiés

1. **[VÉRIFIÉ] 107 blocs `except: pass` / `except Exception: pass`** dans `server/` : les erreurs sont avalées, l'état réel est inconnu, aucun log. → Nouveau code : exceptions typées (`AdbError`, `VisionError`, `ConfigError`…), toujours journalisées.
2. **[VÉRIFIÉ] Appuis aveugles** (`fallback_taps`, `*_pos`) : si l'OCR échoue, le bot tape quand même à une position fixe — y compris sur une publicité « Installer » qui aurait recouvert l'écran. Comportement dangereux. → Le nouveau bot **refuse d'agir sous le seuil de confiance**.
3. **[PROBABLE] Collision « Débutant » sur l'écran de fin** : les règles sont testées dans l'ordre et `debutant` passe **avant** `nouvelle_partie`, en correspondance non exacte. Or l'écran de fin affiche « Difficulté — Débutant » dans ses statistiques (capture `fin_partie.jpg`). Le bot tape alors sur une ligne de statistiques inerte, ce qui explique l'existence du mécanisme `stuck_repeats` (contournement, pas correction). → Le nouvel écran « difficulté » exige **au moins 3 libellés de niveau distincts** simultanés.
4. **[VÉRIFIÉ] Double appui possible** dans `agent.js` (l. 63-66) : si `press()` lève une exception ou retourne `false` alors que le geste a été injecté, il est rejoué 30 ms plus tard → double saisie (dramatique sur un bouton bascule comme « Crayon »). → Le nouvel exécuteur ne rejoue **jamais** un geste ; il re-capture et vérifie.
5. **[VÉRIFIÉ] `human.gauss_clip` biaise la distribution** : la valeur gaussienne est *bornée* (clamp) au lieu d'être *rééchantillonnée* ; toute la masse hors bornes s'accumule exactement sur le bord de la case. → Gaussienne tronquée par rejet.
6. **[VÉRIFIÉ] `solver.py` utilise `time.time()`** pour son délai (non monotone : un ajustement NTP/ hibernation casse le timeout) et des copies de listes à chaque nœud (`empties[:i] + empties[i+1:]`, O(n²)). → `time.monotonic()`, échanges en place.
7. **[VÉRIFIÉ] `speed.report`** considère tout `misses > 0` comme un signe de surcharge, même quand le « raté » vient d'une erreur de lecture OCR → descentes de palier injustifiées. → Le contrôleur adaptatif distingue *échec de placement* (case toujours vide) et *divergence de lecture* (relue autrement).
8. **[VÉRIFIÉ] `data/perf.json` vide (0 octet)** : `load_perf` échoue silencieusement à chaque démarrage, le palier auto n'est jamais restauré. → Écritures atomiques (`tmp` + `rename`) + validation à la relecture.
9. **[VÉRIFIÉ] `config.json` (480 l.) et `config.example.json` (257 l.) divergent** : une installation neuve n'a pas la moitié des clés ; les valeurs par défaut sont dispersées dans le code via `.get(…, défaut)`. → Un seul `config.yaml` exhaustif, les clés manquantes sont une erreur explicite.
10. **[PROBABLE] `unknown_action: back` + `stuck_back`** : la touche Retour sur l'écran d'accueil ferme l'application ; aucun garde-fou. → Retour borné (1 fois par fenêtre), puis relance explicite du paquet.
11. **[VÉRIFIÉ] Données binaires versionnées** (`data/templates.npz`) et état runtime dans le dépôt.

## Ce qui est récupéré

- Le paquet cible : `easy.sudoku.puzzle.solver.free`.
- Les libellés FR/EN de **tous** les écrans connus : accueil, niveaux, fin, perte, notation, série, didacticiel, astuce, indices, amis, bonus, victoire, « Placement rapide ».
- L'idée de détection par « crêtes » + classification des lignes épaisses.
- L'idée des salves vérifiées et du mode auto démarrant à « Moyen ».
- 29 captures réelles → `tests/fixtures/screens/` (fixtures de tests de vision).
