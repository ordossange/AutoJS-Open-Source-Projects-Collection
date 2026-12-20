# Phase 1.2 → 1.8 — Faisabilité, architecture, vision, états, vagues, roadmap

## 1.2 Faisabilité de l'infrastructure (analyse honnête)

### Ce que je sais
- CodeSandbox « VM sandboxes / Devbox » tournent sur des **microVMs Firecracker**.
- Firecracker **ne propose pas de virtualisation imbriquée** de façon supportée : `/dev/kvm` est donc **très probablement absent** dans la VM invitée.
- L'émulateur Android officiel (≥ 30.x) refuse de démarrer une image x86/x86_64 sans accélération matérielle (`x86_64 emulation currently requires hardware acceleration!`), et ne sait plus exécuter d'images ARM64 sur hôte x86_64.
- redroid exécute Android **nativement dans un conteneur** (pas de KVM) mais exige le pilote `binder` côté noyau hôte (module `binder_linux` ou `binderfs`) et un Docker privilégié.

### Ce que je dois vérifier (→ `scripts/diagnose.sh`)
`/dev/kvm` (présence + droits), flags `vmx/svm`, paramètre `nested`, `binder` dans `/proc/filesystems` / `/dev/binder*`, cgroups v1/v2, root/sudo, Docker, RAM/disque, accès sortant à `dl.google.com`.

### Les chemins réellement implémentés (`ANDROID_BACKEND=auto`)

| Chemin | Condition | Ce qui tourne | Play Store | Perf. attendue |
|---|---|---|---|---|
| **A — émulateur KVM** | `/dev/kvm` RW | AVD `google_apis_playstore;x86_64` API 33, `-gpu swiftshader_indirect`, Quick Boot | **natif** | boot à froid 60–120 s, réveil snapshot 5–15 s, `screencap` 250–500 ms, tap 80–200 ms |
| **B — redroid** | binder disponible + Docker | `redroid/redroid:13.0.0` (+ image GApps à construire) | via MindTheGapps, appareil à enregistrer sur `google.com/android/uncertified` | quasi natif, `screencap` 150–300 ms |
| **C — hybride ADB distant** | ni A ni B | bot + dashboard sur CodeSandbox ; Android sur un hôte KVM (VPS dédié, GCP nested-virt) ou un téléphone, relié par Tailscale/SSH (`ANDROID_REMOTE=host:port`) | natif sur l'hôte distant | dépend du RTT : +40–120 ms par commande ; vagues plus grosses recommandées |

**Position franche** : sur la configuration CodeSandbox décrite, le chemin A ne démarrera que si `diagnose.sh` trouve `/dev/kvm`. Je ne fournis **pas** de mode « émulation logicielle TCG » : il ne démarre pas avec les images Play Store actuelles, et ce serait vous vendre une solution qui ne marche pas. `run.sh` détecte la situation, l'explique et bascule vers B ou C. Les mêmes scripts lancés sur un hôte KVM (chemin C côté distant) construisent l'émulateur à l'identique.

### Estimation disque (chemin A)

| Élément | Disque |
|---|---|
| cmdline-tools + platform-tools + emulator | ~0,9 GB |
| Image système API 33 Play Store x86_64 (décompressée) | ~4,5 GB |
| AVD : userdata (6 GB max, ~2–4 GB réels) + cache | ~4,5 GB |
| Snapshot Quick Boot (≈ RAM invitée) | ~2,5 GB |
| JRE 17 (si absent) | ~0,2 GB |
| venv Python (OpenCV, onnxruntime, RapidOCR) | ~0,7 GB |
| Dashboard Next.js + PostgreSQL | ~0,8 GB |
| Logs + captures d'échec (plafonnés) | ≤ 1 GB |
| **Total** | **~15 GB / 30 GB** |

### Estimation RAM

| Processus | RAM |
|---|---|
| Émulateur (invité 2 560 MB + QEMU/swiftshader) | ~3,4 GB |
| Bot Python + OCR ONNX | 0,4–0,7 GB |
| Next.js + PostgreSQL | ~0,4 GB |
| Xvfb + x11vnc + noVNC (optionnel) | ~0,1 GB |
| Système | ~0,5 GB |
| **Total** | **~5 GB / 8 GiB** |

### Persistance / hibernation
Tout l'état vit dans `.persist/` (dans le workspace, donc persistant) : SDK, AVD, snapshots, venv, `data/` du bot. La session Google et le jeu installé sont dans `userdata-qemu.img` : ils survivent **même sans snapshot**. Le snapshot nommé `botstate` ne sert qu'à accélérer le réveil ; le bot le ressauvegarde entre deux parties (`emulator.snapshot_every_min`).

## 1.3 Architecture globale

```
run.sh ─► scripts/diagnose.sh ─► scripts/setup_emulator.sh (1er lancement)
       └► scripts/start_emulator.sh (réveil) ─► python -m bot.main run
bot/
  config.py          chargement YAML + surcouche data/config.override.yaml, getters typés, hot-reload
  models.py          Rect, TextToken, GridGeometry, CellReading, GridReading, KeypadLayout, ScreenAnalysis
  adb/client.py      AdbClient asynchrone (shell persistant, screencap, reconnexion, infos appareil)
  adb/humanize.py    Humanizer (points, durées, délais, pauses) + TouchExecutor
  ocr/engine.py      OcrEngine (RapidOCR | Tesseract), normalisation, correspondance floue scorée
  vision/grid.py     détection grille + déduction N, R×C
  vision/digits.py   lecture des cases (OCR global + reconnaissance par case + couleur donnée/saisie/erreur)
  vision/keypad.py   pavé numérique (OCR + régression linéaire des positions)
  vision/buttons.py  bouton cliquable autour d'un texte (remplissage par similarité de couleur)
  vision/screens.py  ScreenAnalyzer : catalogue déclaratif d'écrans → ScreenAnalysis
  solver/sudoku.py   validation + solveur générique N×N blocs R×C (unicité testée)
  state/machine.py   machine à états + GameContext persistant
  state/persistence.py écritures JSON atomiques
  speed/tiers.py     paliers + contrôleur adaptatif
  input/waves.py     planification des vagues, diff attendu/lu, corrections, taille dynamique
  telemetry/         logs JSON, métriques persistantes, liens HTTP (Next.js) et WebSocket (Worker)
  control.py         PRÊT / pause / vitesse depuis CLI (fichier) et dashboard (commandes)
  runner.py          boucle capturer → identifier → vérifier → agir → confirmer
  main.py            CLI : run | ready | pause | resume | speed | status | analyze | config-get
worker/              Cloudflare Worker + Durable Object + dashboard statique
src/                 Dashboard Next.js + PostgreSQL (même protocole, transport HTTP, tourne sur le VPS)
```

## 1.4 Pipeline de vision

1. **Grille** : niveaux de gris → seuillage adaptatif → plus grand contour quadrilatère quasi carré (≥ `grid.min_width_frac` de la largeur) → redressement perspective.
2. **Lignes** : ouverture morphologique avec noyaux longs (horizontal/vertical) → profils de projection → pics → regroupement → pour chaque ligne : position, épaisseur, « force » (somme d'encre).
3. **N** = nombre de lignes − 1, accepté seulement si l'espacement est régulier (coefficient de variation < `grid.spacing_cv_max`) et N ∈ `grid.allowed_sizes`. Si des lignes fines sont invisibles, on cherche le pas par autocorrélation parmi les N candidats.
4. **Blocs R×C** : 2-moyennes sur la force des lignes intérieures → lignes « épaisses ». Les indices épais doivent être multiples d'un pas régulier ; C = pas horizontal (colonnes par bloc), R = pas vertical ; contrôle R·C = N. Sinon : score de chaque diviseur (contraste épais/fin) — jamais de table supposée.
5. **Cases** : rectangle intérieur avec marge `digits.cell_margin` ; ratio d'encre → vide / rempli.
6. **Chiffres** : OCR (détection+reconnaissance) sur la grille entière, jetons projetés sur les cases ; les cases encrées sans jeton fiable passent en reconnaissance seule sur recadrage. Confiance par case = score OCR × pureté (un seul jeton, alphabet valide).
7. **Couleur** : HSV des pixels d'encre → `given` (peu saturé), `user` (teinte bleue), `error` (teinte rouge).
8. **Pavé** : jetons sous la grille appartenant à l'alphabet 1..N, rangée(s) dominante(s), régression linéaire position = a + b·valeur pour compléter les chiffres masqués ; zone de tap = milieu entre voisins.
9. **Boutons** : correspondance floue des libellés, puis remplissage par similarité de couleur autour du texte pour obtenir la vraie zone cliquable ; liste noire (« Installer »…) jamais tapée.
10. **Écrans anormaux** : catalogue déclaratif (`screens:`), priorité aux pop-ups sur la grille ; écran inconnu → attente, re-capture, puis politique de récupération bornée.
11. **Relecture** : toute lecture sous le seuil, incohérente (doublons) ou sans solution est relue (`reading.max_rereads`), jamais « réparée » au hasard.

## 1.5 Machine à états

États : `BOOT → WAIT_READY → NAVIGATE ⇄ TRANSITION → READ_GRID → SOLVE → PLAY_WAVE ⇄ VERIFY_WAVE → GAME_END → NAVIGATE …`, plus `RECOVER`, `PAUSED`, `STOPPED`.
Chaque transition est validée par une table ; une transition illégale lève `IllegalTransition` (bug, pas état). `PAUSED` mémorise l'état précédent. L'état et le `GameContext` (empreinte des données initiales, solution, géométrie, cases posées) sont persistés après chaque vague. **Reprise** : au redémarrage on ne fait jamais confiance à l'état mémorisé : on re-capture, on classe l'écran ; si c'est une grille dont les chiffres donnés correspondent à l'empreinte, on reprend la solution ; sinon on relit tout (les chiffres « saisis » sont distingués par leur couleur).

## 1.6 Vagues et mode adaptatif

- Ordre des cases : candidats initiaux croissants (comme un humain), avec mélange léger.
- Vague = `min(wave_size_courante, restant)` couples (case, chiffre) ; une seule capture après la vague.
- Diff : case attendue vide → *échec de placement* ; valeur différente → *mauvaise saisie* (rejouée, en effaçant si configuré) ; valeur donnée modifiée → arrêt de sécurité.
- Taux d'échec > `waves.shrink_failure_rate` → taille × `waves.shrink_factor` ; vague parfaite → +1 jusqu'au maximum du palier.
- **Adaptatif** : démarre à `medium`. Fenêtre glissante de `adaptive.window` vagues ; montée si 0 échec ET latence ADB p90 < `adaptive.promote_latency_ms` ET rendu < `adaptive.promote_settle_ms` ET CPU < seuil, après `adaptive.cooldown_waves` ; descente immédiate si taux d'échec > `adaptive.demote_failure_rate` ou 2 vagues échouées consécutives.

## 1.7 Protocole → voir `docs/03-protocol.md`.

## 1.8 Roadmap (lots)

| Lot | Objectif | Fichiers | Acceptation |
|---|---|---|---|
| 1 | Diagnostic + scripts émulateur | `run.sh`, `scripts/*` | `diagnose.sh` produit un verdict A/B/C ; idempotence |
| 2 | Solveur + validation | `bot/solver` | `tests/test_solver.py` (4×4, 6×6, 9×9, 12×12, unicité, incohérences) |
| 3 | Vision grille | `bot/vision/grid.py` | grilles synthétiques 4/6/9/12 + capture réelle 9×9 |
| 4 | OCR + pavé + boutons + écrans | `bot/ocr`, `bot/vision/*` | `tests/test_screens.py`, `tests/test_keypad.py` |
| 5 | ADB + humanisation | `bot/adb` | `tests/test_humanize.py` (bornes, distribution non biaisée) |
| 6 | Vagues + vitesse | `bot/input`, `bot/speed` | `tests/test_waves.py`, `tests/test_speed.py` |
| 7 | Machine à états + reprise | `bot/state`, `bot/runner.py` | `tests/test_state_machine.py` |
| 8 | Télémétrie + dashboards | `bot/telemetry`, `worker/`, `src/` | build Next + `wrangler deploy` |

## Informations encore utiles (non bloquantes)
- Une capture de l'**écran d'accueil** à froid et d'une **publicité interstitielle** réelle : le catalogue `screens.ad` est générique et devra peut-être être affiné.
- Confirmer si la saisie d'un chiffre sur une case contenant déjà une mauvaise valeur la **remplace** (hypothèse par défaut) ou exige « Effacer » (`input.erase_before_overwrite`).
