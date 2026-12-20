#!/usr/bin/env bash
# =============================================================================
#  SUDOKU AUTOMATE — point d'entrée UNIQUE (idempotent)
#    ./run.sh               premier lancement OU relancement (détection automatique)
#    ./run.sh ready         PRÊT (équivalent du bouton du dashboard)
#    ./run.sh pause|resume  pause / reprise
#    ./run.sh speed <tier>  adaptive|very_slow|slow|medium|fast|very_fast
#    ./run.sh status        statut courant
#    ./run.sh diagnose      diagnostic KVM / ressources
#    ./run.sh analyze <png> [--read]   analyse hors ligne d'une capture
#    ./run.sh test          tests pytest
#    ./run.sh stop          arrêt propre (sauvegarde du snapshot)
#    ./run.sh purge --yes   supprime AVD + SDK
# =============================================================================
set -Eeuo pipefail
source "$(dirname "$0")/scripts/lib.sh"
cd "$ROOT"

cmd="${1:-start}"
case "$cmd" in
  ready|pause|resume|status) ensure_python_env quiet; exec "$PY" -m bot.main "$cmd" ;;
  speed)    ensure_python_env quiet; exec "$PY" -m bot.main speed "${2:?palier attendu}" ;;
  analyze)  ensure_python_env quiet; exec "$PY" -m bot.main analyze "${@:2}" ;;
  test)     ensure_python_env quiet; exec "$PY" -m pytest -q tests ;;
  diagnose) exec bash "$ROOT/scripts/diagnose.sh" ;;
  stop)     exec bash "$ROOT/scripts/teardown.sh" ;;
  purge)    exec bash "$ROOT/scripts/teardown.sh" --purge "${@:2}" ;;
  start)    ;;
  *) sed -n '3,15p' "$0"; exit 1 ;;
esac

# Un seul run.sh actif à la fois
exec 9>"$STATE/run.lock"
flock -n 9 || die "run.sh est déjà en cours d'exécution (voir ./run.sh status)"

log "1/5 Environnement Python"
ensure_python_env

log "2/5 Diagnostic de la plateforme"
bash "$ROOT/scripts/diagnose.sh" --quiet || true
# shellcheck disable=SC1091
source "$STATE/diagnose.env"

BACKEND="${ANDROID_BACKEND:-$(cfg emulator.backend)}"
[ "$BACKEND" = "auto" ] && BACKEND="$VERDICT"
if [ "$BACKEND" = "none" ]; then
  cat >&2 <<'EOF'

✖ Aucun backend Android ne peut démarrer sur cette machine :
   • /dev/kvm absent       → l'émulateur officiel refuse les images x86_64 sans accélération ;
   • binder indisponible   → redroid ne peut pas démarrer ;
   • ANDROID_REMOTE vide   → pas d'appareil distant configuré.

  Solution hybride (bot + dashboard ici, Android ailleurs) :
   1. Sur un hôte avec KVM (VPS dédié, GCP nested-virt…) : git clone + ANDROID_BACKEND=emulator ./run.sh
      ou un téléphone Android avec le débogage ADB sans fil ;
   2. Reliez-le (Tailscale / tunnel SSH) et ajoutez dans .env :  ANDROID_REMOTE=100.x.y.z:5555
   3. Relancez ./run.sh   — détails : README.md § « Chemin C ».
EOF
  exit 3
fi
echo "$BACKEND" > "$STATE/backend"
ok "backend : $BACKEND"

if [ ! -f "$STATE/setup_done.$BACKEND" ]; then
  log "3/5 PREMIER LANCEMENT — création de l'infrastructure ($BACKEND)"
  bash "$ROOT/scripts/setup_emulator.sh" "$BACKEND"
else
  log "3/5 RELANCEMENT — infrastructure existante conservée"
fi

log "4/5 Démarrage / réveil d'Android"
bash "$ROOT/scripts/start_emulator.sh"
SERIAL="$(cat "$STATE/serial")"
export ANDROID_SERIAL="$SERIAL" ANDROID_BACKEND_RESOLVED="$BACKEND"

if ! curl -fs --max-time 3 "$(cfg dashboard.http_url)/api/health" >/dev/null 2>&1; then
  warn "dashboard local injoignable ($(cfg dashboard.http_url)) : 'npm run build && npm start' ou Worker Cloudflare"
fi

FIRST_FLAG=""
[ -f "$ROOT/data/state/ready_once.json" ] || FIRST_FLAG="--first-launch"

log "5/5 Lancement du bot (Ctrl+C = arrêt propre)"
exec "$PY" -m bot.main run $FIRST_FLAG
