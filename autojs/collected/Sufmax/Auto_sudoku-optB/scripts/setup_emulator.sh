#!/usr/bin/env bash
# Installation (idempotente) : JRE 17, SDK (cmdline-tools, platform-tools, emulator),
# image système Google Play, création et réglage de l'AVD ; ou préparation redroid / distant.
#   scripts/setup_emulator.sh emulator|redroid|remote
set -Eeuo pipefail
source "$(dirname "$0")/lib.sh"
BACKEND="${1:-emulator}"
CMDLINE_URL="https://dl.google.com/android/repository/commandlinetools-linux-11076708_latest.zip"
JRE_URL="https://api.adoptium.net/v3/binary/latest/17/ga/linux/x64/jre/hotspot/normal/eclipse"

ensure_java() {
  if have java && java -version 2>&1 | grep -Eq 'version "(1[7-9]|2[0-9])'; then ok "Java ≥ 17 présent"; return; fi
  log "Téléchargement d'un JRE 17 portable (sans root)"
  mkdir -p "$PERSIST/jre.tmp"
  curl -fL --retry 3 -o "$PERSIST/jre.tgz" "$JRE_URL"
  tar -xzf "$PERSIST/jre.tgz" -C "$PERSIST/jre.tmp" --strip-components=1
  rm -rf "$PERSIST/jre" && mv "$PERSIST/jre.tmp" "$PERSIST/jre" && rm -f "$PERSIST/jre.tgz"
  export JAVA_HOME="$PERSIST/jre" PATH="$PERSIST/jre/bin:$PATH"
  ok "JRE installé dans $PERSIST/jre"
}

ensure_cmdline_tools() {
  if [ -x "$ANDROID_SDK_ROOT/cmdline-tools/latest/bin/sdkmanager" ]; then ok "cmdline-tools présents"; return; fi
  have unzip || apt_install unzip || die "unzip requis"
  log "Téléchargement des Android cmdline-tools"
  curl -fL --retry 3 -o "$PERSIST/cmdline.zip" "$CMDLINE_URL"
  rm -rf "$ANDROID_SDK_ROOT/cmdline-tools/latest" "$PERSIST/cmdline.tmp"
  mkdir -p "$PERSIST/cmdline.tmp" "$ANDROID_SDK_ROOT/cmdline-tools"
  unzip -q "$PERSIST/cmdline.zip" -d "$PERSIST/cmdline.tmp"
  mv "$PERSIST/cmdline.tmp/cmdline-tools" "$ANDROID_SDK_ROOT/cmdline-tools/latest"
  rm -rf "$PERSIST/cmdline.zip" "$PERSIST/cmdline.tmp"
  ok "cmdline-tools installés"
}

sdk_install() {
  yes 2>/dev/null | sdkmanager --sdk_root="$ANDROID_SDK_ROOT" --licenses >/dev/null || true
  log "sdkmanager : $*"
  sdkmanager --sdk_root="$ANDROID_SDK_ROOT" --install "$@" | grep -vE '^\[=*' || true
}

set_ini() {
  # set_ini <fichier> <clé> <valeur>
  local file="$1" key="$2" value="$3"
  if grep -q "^${key}[ ]*=" "$file"; then sed -i "s|^${key}[ ]*=.*|${key}=${value}|" "$file"
  else echo "${key}=${value}" >> "$file"; fi
}

case "$BACKEND" in
  emulator)
    ensure_java
    log "Bibliothèques système de l'émulateur (best effort)"
    apt_install libpulse0 libnss3 libxcomposite1 libxcursor1 libxi6 libxtst6 libxdamage1 libxrandr2 \
      libxkbfile1 libgl1 libdrm2 libbsd0 libasound2 xvfb x11vnc novnc websockify unzip curl || true
    ensure_cmdline_tools
    IMAGE="$(cfg emulator.system_image)"
    AVD="$(cfg emulator.avd_name)"
    sdk_install "platform-tools" "emulator" "$IMAGE"
    if ! avdmanager list avd 2>/dev/null | grep -q "Name: $AVD$"; then
      log "Création de l'AVD $AVD ($IMAGE)"
      echo "no" | avdmanager create avd -n "$AVD" -k "$IMAGE" -d "$(cfg emulator.device_profile)" --force
    else
      ok "AVD $AVD déjà présent"
    fi
    INI="$ANDROID_AVD_HOME/$AVD.avd/config.ini"
    [ -f "$INI" ] || die "config.ini introuvable : $INI"
    set_ini "$INI" hw.ramSize "$(cfg emulator.ram_mb)"
    set_ini "$INI" disk.dataPartition.size "$(cfg emulator.data_partition_mb)M"
    set_ini "$INI" hw.lcd.width "$(cfg emulator.width)"
    set_ini "$INI" hw.lcd.height "$(cfg emulator.height)"
    set_ini "$INI" hw.lcd.density "$(cfg emulator.dpi)"
    set_ini "$INI" hw.cpu.ncore "$(cfg emulator.cores)"
    set_ini "$INI" hw.keyboard yes
    set_ini "$INI" hw.gpu.enabled yes
    set_ini "$INI" hw.gpu.mode "$(cfg emulator.gpu)"
    set_ini "$INI" hw.audioInput no
    set_ini "$INI" hw.audioOutput no
    set_ini "$INI" fastboot.forceColdBoot no
    set_ini "$INI" fastboot.forceFastBoot yes
    set_ini "$INI" PlayStore.enabled true
    set_ini "$INI" showDeviceFrame no
    ok "AVD configuré ($(cfg emulator.width)x$(cfg emulator.height) @ $(cfg emulator.dpi) dpi, $(cfg emulator.ram_mb) MB)"
    ;;
  redroid)
    ensure_cmdline_tools || true
    ensure_java
    sdk_install "platform-tools"
    log "Image redroid : $(cfg emulator.redroid_image)"
    docker pull "$(cfg emulator.redroid_image)"
    warn "redroid n'embarque PAS le Play Store : construisez une image GApps (README § Chemin B)"
    ;;
  remote)
    ensure_java
    ensure_cmdline_tools
    sdk_install "platform-tools"
    ;;
  *) die "backend inconnu : $BACKEND" ;;
esac

touch "$STATE/setup_done.$BACKEND"
ok "Installation terminée ($BACKEND)"
