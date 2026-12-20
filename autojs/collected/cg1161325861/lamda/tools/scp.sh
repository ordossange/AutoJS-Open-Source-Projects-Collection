#!/bin/bash
[ $# -lt 2 ] && exit 1
DEFAULT_ID_RSA=$(mktemp)
PORT=${PORT:-65000}

HOST="${1%%:*}"
USER="${HOST%%@*}" TARGET="${HOST##*@}" && [ "$TARGET" = "$HOST" ] && USER="root"
case "$1" in *':'*) p1="$1"; [[ "$1" != *@* ]] && p1="root@$1" ;; *) p1="$1" ;; esac
case "$2" in *':'*) p2="$2"; [[ "$2" != *@* ]] && p2="root@$2" ;; *) p2="$2" ;; esac

umask 077
if [ ! -f "${CERTIFICATE}" ]; then
# this is the default id_rsa for ssh service
cat <<EOL >$DEFAULT_ID_RSA
-----BEGIN PRIVATE KEY-----
REDACTED
-----END PRIVATE KEY-----
EOL
else
DEFAULT_ID_RSA=$CERTIFICATE
fi
ssh-add $DEFAULT_ID_RSA >/dev/null 2>&1 || true
exec scp -o UserKnownHostsFile=/dev/null -o StrictHostKeyChecking=no \
         -o LogLevel=ERROR -i $DEFAULT_ID_RSA -P $PORT -pr $p1 $p2
