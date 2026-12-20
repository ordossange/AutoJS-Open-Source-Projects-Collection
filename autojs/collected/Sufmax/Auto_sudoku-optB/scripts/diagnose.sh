#!/usr/bin/env bash
# Diagnostic : KVM, virtualisation imbriquée, modules noyau, binder, cgroups, root, Docker, ressources.
# Écrit .persist/state/diagnose.env (KVM, BINDER, DOCKER, ROOT, VERDICT=emulator|redroid|remote|none).
set -uo pipefail
source "$(dirname "$0")/lib.sh"
QUIET=0; [ "${1:-}" = "--quiet" ] && QUIET=1
say() { [ "$QUIET" = 1 ] || echo "$@"; }

KVM=0; KVM_NOTE="absent"
if [ -e /dev/kvm ]; then
  if [ -r /dev/kvm ] && [ -w /dev/kvm ]; then KVM=1; KVM_NOTE="présent, lecture/écriture OK"
  elif can_root; then $SUDO chmod 666 /dev/kvm 2>/dev/null && KVM=1 && KVM_NOTE="présent (droits corrigés via root)"
  else KVM_NOTE="présent mais non accessible (ajoutez l'utilisateur au groupe kvm)"; fi
fi
CPU_FLAGS=$(grep -Ec '(vmx|svm)' /proc/cpuinfo 2>/dev/null); CPU_FLAGS=${CPU_FLAGS:-0}
NESTED="inconnu"
for f in /sys/module/kvm_intel/parameters/nested /sys/module/kvm_amd/parameters/nested; do
  [ -r "$f" ] && NESTED="$(cat "$f")"
done
VIRT="$(systemd-detect-virt 2>/dev/null || true)"
[ -z "$VIRT" ] && VIRT="$(cat /sys/class/dmi/id/product_name 2>/dev/null || echo inconnu)"
MODULES="$(lsmod 2>/dev/null | awk 'NR>1{print $1}' | grep -E '^(kvm|kvm_intel|kvm_amd|binder_linux|ashmem_linux)$' | tr '\n' ' ')"
[ -z "$MODULES" ] && MODULES="aucun (ou lsmod indisponible)"

BINDER=0; BINDER_NOTE="absent"
if grep -qw binder /proc/filesystems 2>/dev/null; then BINDER=1; BINDER_NOTE="binderfs supporté par le noyau"
elif ls /dev/binder* >/dev/null 2>&1; then BINDER=1; BINDER_NOTE="périphériques /dev/binder présents"
elif can_root && $SUDO modprobe binder_linux devices=binder,hwbinder,vndbinder 2>/dev/null; then BINDER=1; BINDER_NOTE="module binder_linux chargé"
fi

CGROUP="v1"; [ "$(stat -fc %T /sys/fs/cgroup 2>/dev/null)" = "cgroup2fs" ] && CGROUP="v2"
ROOT_ACCESS=0; ROOT_NOTE="non"
[ "$(id -u)" = 0 ] && ROOT_ACCESS=1 && ROOT_NOTE="root"
[ -n "$SUDO" ] && ROOT_ACCESS=1 && ROOT_NOTE="sudo sans mot de passe"
DOCKER=0; have docker && docker info >/dev/null 2>&1 && DOCKER=1

CPUS=$(nproc 2>/dev/null || echo "?")
MEM_MB=$(( $(grep MemTotal /proc/meminfo | awk '{print $2}') / 1024 ))
DISK_FREE_GB=$(df -BG "$ROOT" | awk 'NR==2{gsub("G","",$4); print $4}')
NET=0; curl -fsI --max-time 8 https://dl.google.com/android/repository/repository2-3.xml >/dev/null 2>&1 && NET=1

if [ -n "${ANDROID_REMOTE:-}" ]; then VERDICT="remote"
elif [ "$KVM" = 1 ]; then VERDICT="emulator"
elif [ "$BINDER" = 1 ] && [ "$DOCKER" = 1 ]; then VERDICT="redroid"
else VERDICT="none"; fi

cat > "$STATE/diagnose.env" <<EOF
KVM=$KVM
BINDER=$BINDER
DOCKER=$DOCKER
ROOT_ACCESS=$ROOT_ACCESS
CPUS=$CPUS
MEM_MB=$MEM_MB
DISK_FREE_GB=$DISK_FREE_GB
NET=$NET
VERDICT=$VERDICT
EOF

say ""
say "  DIAGNOSTIC — $(date)"
say "  ───────────────────────────────────────────────────────────"
say "  Virtualisation hôte : $VIRT"
say "  /dev/kvm            : $KVM_NOTE"
say "  Flags CPU vmx/svm   : $CPU_FLAGS cœur(s) exposant la virtualisation"
say "  Nested (kvm_*)      : $NESTED"
say "  Modules noyau       : $MODULES"
say "  Binder (redroid)    : $BINDER_NOTE"
say "  cgroups             : $CGROUP"
say "  Accès root          : $ROOT_NOTE"
say "  Docker              : $([ $DOCKER = 1 ] && echo disponible || echo indisponible)"
say "  CPU / RAM / disque  : $CPUS vCPU / $MEM_MB MB / ${DISK_FREE_GB} GB libres"
say "  Réseau dl.google    : $([ $NET = 1 ] && echo OK || echo injoignable)"
say "  ───────────────────────────────────────────────────────────"
case "$VERDICT" in
  emulator) say "  ✔ Chemin A : émulateur x86_64 accéléré KVM avec Play Store" ;;
  redroid)  say "  ✔ Chemin B : redroid (Android conteneurisé, sans KVM) — GApps à ajouter, voir README" ;;
  remote)   say "  ✔ Chemin C : appareil distant ANDROID_REMOTE=${ANDROID_REMOTE:-}" ;;
  none)     say "  ✖ Aucun backend local viable : voir README § Chemin C (hybride)" ;;
esac
[ "$MEM_MB" -lt 6000 ] 2>/dev/null && say "  ⚠ RAM < 6 GB : réduisez emulator.ram_mb à 2048"
[ "${DISK_FREE_GB:-0}" -lt 16 ] 2>/dev/null && say "  ⚠ moins de 16 GB libres : l'image Play Store + AVD peuvent ne pas tenir"
say ""
exit 0
