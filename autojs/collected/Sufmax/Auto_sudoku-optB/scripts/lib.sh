#!/usr/bin/env bash
# Bibliothèque commune aux scripts (sourcée, jamais exécutée seule).

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
PERSIST="${PERSIST_DIR:-$ROOT/.persist}"
STATE="$PERSIST/state"
LOGS="$ROOT/data/logs"
VENV="$PERSIST/venv"
PY="$VENV/bin/python"
mkdir -p "$PERSIST" "$STATE" "$LOGS"

export ANDROID_SDK_ROOT="$PERSIST/android-sdk"
export ANDROID_HOME="$ANDROID_SDK_ROOT"
export ANDROID_AVD_HOME="$PERSIST/avd"
export ANDROID_USER_HOME="$PERSIST/android-home"
export ANDROID_EMULATOR_HOME="$PERSIST/android-home"
mkdir -p "$ANDROID_SDK_ROOT" "$ANDROID_AVD_HOME" "$ANDROID_USER_HOME"
if [ -d "$PERSIST/jre" ]; then
  export JAVA_HOME="$PERSIST/jre"
  export PATH="$JAVA_HOME/bin:$PATH"
fi
export PATH="$ANDROID_SDK_ROOT/cmdline-tools/latest/bin:$ANDROID_SDK_ROOT/platform-tools:$ANDROID_SDK_ROOT/emulator:$PATH"

# Variables de ROOT/.env (BOT_TOKEN, ANDROID_REMOTE...) sans écraser l'environnement existant
if [ -f "$ROOT/.env" ]; then
  while IFS='=' read -r key value; do
    [[ "$key" =~ ^[A-Z_][A-Z0-9_]*$ ]] || continue
    [ -n "${!key:-}" ] || export "$key=${value%\"}"
  done < <(grep -E '^[A-Z_][A-Z0-9_]*=' "$ROOT/.env" | sed 's/="/=/')
fi

log()  { printf '\033[1m[%s]\033[0m %s\n' "$(date +%H:%M:%S)" "$*"; }
ok()   { printf '  \033[32m✔\033[0m %s\n' "$*"; }
warn() { printf '  \033[33m⚠\033[0m %s\n' "$*" >&2; }
die()  { printf '\033[31m✖ %s\033[0m\n' "$*" >&2; exit 1; }
have() { command -v "$1" >/dev/null 2>&1; }

SUDO=""
if [ "$(id -u)" != "0" ] && have sudo && sudo -n true 2>/dev/null; then SUDO="sudo"; fi
can_root() { [ "$(id -u)" = "0" ] || [ -n "$SUDO" ]; }

apt_install() {
  if have apt-get && can_root; then
    $SUDO apt-get update -qq >/dev/null 2>&1 || true
    for pkg in "$@"; do
      $SUDO env DEBIAN_FRONTEND=noninteractive apt-get install -y -qq "$pkg" >/dev/null 2>&1 \
        || warn "paquet non installé : $pkg"
    done
  else
    warn "apt/root indisponible — installez manuellement : $*"
    return 1
  fi
}

# Valeur de config/config.yaml (nécessite le venv)
cfg() { "$PY" -m bot.main config-get "$1"; }

ensure_python_env() {
  local stamp="$VENV/.req.sha" want
  want="$(sha256sum "$ROOT/requirements.txt" | cut -d' ' -f1)"
  if [ -x "$PY" ] && [ -f "$stamp" ] && [ "$(cat "$stamp")" = "$want" ]; then
    [ "${1:-}" = "quiet" ] || ok "venv Python à jour"
    return 0
  fi
  have python3 || apt_install python3 || die "python3 introuvable"
  if [ ! -x "$PY" ]; then
    python3 -m venv "$VENV" 2>/dev/null || { apt_install python3-venv; python3 -m venv "$VENV"; } \
      || die "impossible de créer le venv (installez python3-venv)"
  fi
  "$PY" -m pip install --quiet --upgrade pip
  "$PY" -m pip install --quiet -r "$ROOT/requirements.txt"
  # rapidocr réclame opencv-python (libGL) : on l'installe sans dépendances (déjà couvertes)
  "$PY" -m pip install --quiet --no-deps "rapidocr_onnxruntime==1.3.24"
  echo "$want" > "$stamp"
  ok "venv Python installé ($VENV)"
}

wait_boot() {
  # wait_boot <serial> <timeout_s>
  local serial="$1" timeout="$2" start
  start=$(date +%s)
  while true; do
    if [ "$(adb -s "$serial" shell getprop sys.boot_completed 2>/dev/null | tr -d '\r')" = "1" ]; then
      return 0
    fi
    if [ $(( $(date +%s) - start )) -ge "$timeout" ]; then
      return 1
    fi
    sleep 3
  done
}
