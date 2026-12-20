# Sudoku Automate

Bot Android **100 % visuel** (ADB + OpenCV + OCR) qui joue au Sudoku `easy.sudoku.puzzle.solver.free`
en autonomie, avec son propre backend Android, une salle de contrôle locale (Next.js + PostgreSQL) et
un dashboard Cloudflare Worker temps réel. Remplace intégralement l'ancienne architecture Termux + AutoJS6
(audit : [`docs/01-audit.md`](docs/01-audit.md)).

> **À lire d'abord — honnêteté sur l'infrastructure.** Un émulateur Android avec Play Store a besoin de
> `/dev/kvm`. Les VM CodeSandbox (microVM Firecracker) ne l'exposent probablement pas. `./run.sh diagnose`
> le vérifie et `./run.sh` choisit le seul chemin qui fonctionne réellement — ou s'arrête en expliquant
> pourquoi. Aucun mode « émulation logicielle » n'est proposé : il ne démarre pas avec les images Play Store actuelles.
> Détails : [`docs/02-architecture.md`](docs/02-architecture.md) § 1.2.

## Démarrage rapide

```bash
cp .env.example .env        # DASHBOARD_PASSWORD, SESSION_SECRET, BOT_TOKEN (et ANDROID_REMOTE si chemin C)
./run.sh                    # premier lancement OU relancement : détection automatique
# … configuration manuelle via l'écran distant (dashboard) …
./run.sh ready              # ou bouton PRÊT dans le dashboard
```

| Commande | Effet |
|---|---|
| `./run.sh` | venv → diagnostic → installation (1er lancement) ou réveil → Android → bot |
| `./run.sh ready` / `pause` / `resume` | contrôle du bot (équivalents des boutons du dashboard) |
| `./run.sh speed fast` | `adaptive`, `very_slow`, `slow`, `medium`, `fast`, `very_fast` |
| `./run.sh status` | statut, état de la machine à états, statistiques |
| `./run.sh diagnose` | KVM, nested, modules, binder, cgroups, root, Docker, ressources |
| `./run.sh analyze capture.png --read` | analyse hors ligne (écran, grille, pavé, chiffres) |
| `./run.sh test` | tests pytest |
| `./run.sh stop` | arrêt propre (le coup en cours se termine, snapshot sauvegardé) |
| `./run.sh purge --yes` | supprime AVD + SDK + venv (statistiques et config conservées) |

## Cycle d'utilisation

1. **Lancement** — `./run.sh` est idempotent et verrouillé (`flock`) : un second lancement est refusé.
2. **Détection d'état** — `.persist/state/setup_done.<backend>` absent → premier lancement (JRE, SDK,
   image `google_apis_playstore;x86_64` API 33, AVD réglé) ; sinon réveil depuis le snapshot `botstate`.
3. **Configuration manuelle (1er lancement)** — le bot affiche où trouver l'écran distant ; connexion Google,
   installation du jeu, réglages. L'écran distant du dashboard accepte taps, glissements, touches et texte.
4. **Relancement** — même attente, plus courte : ouvrir le jeu, ajuster, PRÊT.
5. **Autonomie** — Nouvelle partie → Débutant → attente du texte d'intro → lecture → résolution → vagues →
   écran de fin → Nouvelle partie → Débutant… indéfiniment.

Interruption à tout moment (Ctrl+C, crash, réseau, hibernation) : au redémarrage le bot **ne fait confiance à
aucun état mémorisé**. Il re-capture, reclasse l'écran, et ne reprend la solution enregistrée que si les
chiffres donnés de la grille visible correspondent à son empreinte.

## Les trois chemins Android

| | Condition | Play Store | Remarques |
|---|---|---|---|
| **A — émulateur** | `/dev/kvm` accessible | natif (image Google Play) | `-gpu swiftshader_indirect`, headless, Quick Boot |
| **B — redroid** | binder noyau + Docker | à ajouter (image GApps) | sans KVM ; voir ci-dessous |
| **C — hybride** | ni A ni B | natif sur l'hôte distant | bot + dashboard ici, Android ailleurs |

**Chemin B** : redroid n'inclut pas Google Play. Construisez une image GApps (par ex. avec
[`redroid-script`](https://github.com/ayasa520/redroid-script), option MindTheGapps), renseignez
`emulator.redroid_image`, puis déclarez l'appareil sur `https://www.google.com/android/uncertified`
avec son GSF ID pour pouvoir vous connecter au Play Store.

**Chemin C** : sur un hôte KVM (serveur dédié, GCP avec nested virtualization…), clonez ce dépôt et lancez
`ANDROID_BACKEND=emulator ./run.sh` (ou utilisez un vrai téléphone en débogage sans fil). Reliez les deux
machines (Tailscale recommandé, ou `ssh -L 5555:localhost:5555`), puis dans `.env` du VPS :
`ANDROID_REMOTE=100.x.y.z:5555`. Comptez +40 à 120 ms par commande : le mode adaptatif compense par des
vagues plus grandes et moins de captures.

### Écran distant
- **Intégré** (par défaut) : capture JPEG throttlée + injection ADB depuis le dashboard, fonctionne avec les 3 chemins.
- **noVNC** (chemin A) : `emulator.remote_screen: novnc` → Xvfb + x11vnc + websockify sur le port 6080
  (`/vnc.html`). Exposez le port dans CodeSandbox et ne le laissez pas public.

## Ressources (chemin A)

Disque ≈ 15 GB / 30 (SDK 0,9 · image 4,5 · AVD 4,5 · snapshot 2,5 · venv 0,7 · dashboard 0,8 · logs ≤ 1).
RAM ≈ 5 GB / 8 (émulateur 3,4 · bot 0,5 · Next+PG 0,4). Tout est stocké dans `.persist/` et `data/`
(workspace persistant). La session Google et le jeu vivent dans `userdata-qemu.img` : ils survivent même sans snapshot.

## Dashboards

### Local — Next.js + PostgreSQL (ce dépôt, port 3000)
Transport `http` du bot (`POST /api/bot/sync`, commandes renvoyées dans la réponse : aucun port entrant).
Connexion : mot de passe `DASHBOARD_PASSWORD` → cookie de session signé HMAC, HttpOnly, SameSite=Strict,
Secure en HTTPS. Pages : salle de contrôle `/`, documents de conception `/docs/audit|architecture|protocol`.

### Cloudflare Worker (`worker/`)
```bash
cd worker && npm install
npx wrangler login
npx wrangler secret put DASHBOARD_PASSWORD
npx wrangler secret put SESSION_SECRET      # openssl rand -hex 32
npx wrangler secret put BOT_TOKEN           # même valeur que BOT_TOKEN du VPS
npx wrangler deploy
```
Puis dans `config/config.yaml` (ou depuis le dashboard) :
`dashboard.transports: ["http", "ws"]` et `dashboard.ws_url: "wss://sudoku-automate-dashboard.<compte>.workers.dev/ws/bot"`.
Le Durable Object `Hub` utilise l'API d'hibernation WebSocket ; le bot se reconnecte avec backoff
exponentiel (1 → 60 s, jitter). Local : `cp .dev.vars.example .dev.vars && npx wrangler dev`.
Protocole complet : [`docs/03-protocol.md`](docs/03-protocol.md).

## Configuration

Un seul fichier commenté : [`config/config.yaml`](config/config.yaml) — détection, OCR, timings,
humanisation, vagues, paliers, libellés, catalogue d'écrans, émulateur, dashboard. Les sections `[HOT]`
sont rechargées à chaud ; `machine`, `emulator`, `adb` exigent un redémarrage. Le dashboard écrit
`data/config.override.yaml` (fusion profonde, validée avant application).

Le **catalogue `screens`** décrit chaque écran (libellés, nombre minimal de correspondances, exclusions,
présence de grille, action). Ajouter un pop-up = ajouter une entrée, sans toucher au code.

## Architecture du bot

```
capture (adb exec-out screencap) → ScreenAnalyzer (OCR plein écran + grille + pavé) → classification
  ├─ menu / pop-up / fin / pub → bouton par OCR + zone cliquable réelle → tap humanisé → attente de changement d'écran
  ├─ transition → attendre (borné)
  ├─ jeu → lecture stable (relectures) → validation (doublons) → solveur (unicité) → vagues → vérification → corrections
  └─ inconnu → attente → fermeture → relance du jeu → Retour (avec délai de garde)
```

- **Grille** : contour quasi carré → lignes par morphologie → réseau régulier pour chaque N autorisé →
  blocs R×C par contraste d'épaisseur/noirceur. Aucune table N → blocs, aucune coordonnée.
- **Chiffres** : OCR global projeté sur les cases + reconnaissance par case ; couleur → donné / saisi / erreur.
  Illisible ⇒ `UNKNOWN`, jamais deviné.
- **Pavé** : symboles 1..N sous la grille, régression linéaire pour les touches masquées (chiffres terminés).
- **Vagues** : X couples case→chiffre, une capture, diff, corrections ; taille réduite si échec.
  Une chiffre initial modifié déclenche un arrêt de sécurité.
- **Vitesse** : 5 paliers + adaptatif (démarre à Moyen ; monte si 0 case ratée, latence ADB et temps
  d'analyse bas, CPU < seuil ; descend immédiatement si l'émulateur ne suit pas).
- **Humanisation** : point gaussien tronqué par rejet, appuis variables, micro-glissements, délais
  triangulaires avec jitter, pauses et hésitations.

## Tests

```bash
./run.sh test        # ou : python -m pytest -q
```
51 tests : solveur (4×4, 6×6, 9×9, 12×12, unicité, incohérences, interdits), vision sur grilles synthétiques
multi-résolutions **et sur les captures réelles du jeu** (`tests/fixtures/screens/`), classification
d'écrans reproduisant les captures du dépôt (dont la régression « Débutant » de l'écran de fin),
pavé, boutons, liste noire, vagues, exécution interrompue, humanisation, vitesse adaptative, machine à
états, reprise après crash, fichiers corrompus, configuration et canal CLI.

## Dépannage

| Symptôme | Piste |
|---|---|
| `Aucun backend Android ne peut démarrer` | `./run.sh diagnose` ; chemin C |
| boot > 10 min | `data/logs/emulator.log` ; réduire `emulator.ram_mb` ; vérifier `/dev/kvm` |
| `rapidocr_onnxruntime absent` | `./run.sh` réinstalle le venv ; ou `ocr.engine: tesseract` + `apt install tesseract-ocr tesseract-ocr-fra` |
| le bot n'appuie sur rien | il doute : voir `data/failures/` (capture + analyse JSON) et `./run.sh analyze` |
| bouton jamais trouvé | ajouter le libellé exact dans `labels` / `screens` |
| `401 : BOT_TOKEN refusé` | même `BOT_TOKEN` dans `.env` du bot et du dashboard / secret Worker |

## Ce qui reste hypothétique
- La disponibilité de KVM sur votre VM CodeSandbox (vérifiée par `diagnose.sh`, non vérifiable d'ici).
- Le comportement de la saisie sur une case déjà remplie (remplacement supposé ; sinon `input.erase_before_overwrite: true`).
- Les libellés des publicités réelles : le catalogue `ad` est générique.
