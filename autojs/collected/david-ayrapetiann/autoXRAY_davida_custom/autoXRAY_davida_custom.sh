#!/bin/bash
set -euo pipefail

# autoXRAY minimal fork by ChatGPT for David
# Only VLESS RAW REALITY VISION + simple named subscription pages.

GRN='\033[1;32m'
RED='\033[1;31m'
YEL='\033[1;33m'
BLU='\033[1;34m'
NC='\033[0m'

PROJECT_NAME="vpn-davida.skam"
APP_DIR="/etc/vpn-davida"
BACKUP_DIR="/root/vpn-davida-backups"
XRAY_DIR="/usr/local/etc/xray"
CERT_DIR="/var/lib/xray/cert"
CORE_DIR_NAME="_core"
SUB_FILE_NAME="sub.json"

[[ $EUID -eq 0 ]] || { echo -e "${RED}❌ скрипту нужны root права${NC}"; exit 1; }

cmd="install"
DOMAIN=""
USERNAME=""

case "${1:-}" in
  install)
    cmd="install"; DOMAIN="${2:-}" ;;
  adduser|deluser|listusers|sync|backup)
    cmd="$1"; DOMAIN="${2:-}"; USERNAME="${3:-}" ;;
  help|-h|--help|"")
    cat <<EOF
Использование:
  $0 install DOMAIN              полная установка / переустановка
  $0 DOMAIN                      то же самое, короткая форма
  $0 adduser DOMAIN username     создать именную подписку
  $0 deluser DOMAIN username     удалить именную подписку
  $0 listusers DOMAIN            показать пользователей
  $0 sync DOMAIN                 пересоздать именные ссылки из текущего конфига
  $0 backup DOMAIN               сделать резервную копию

Пример:
  $0 install vpn-davida.skam.co
  $0 adduser vpn-davida.skam.co mama
  $0 deluser vpn-davida.skam.co mama
EOF
    exit 0 ;;
  *)
    cmd="install"; DOMAIN="$1" ;;
esac

if [[ -z "$DOMAIN" ]]; then
  echo -e "${RED}❌ Ошибка: домен не задан.${NC}"
  exit 1
fi

WEB_PATH="/var/www/$DOMAIN"
CORE_PATH="$WEB_PATH/$CORE_DIR_NAME"
USERS_FILE="$APP_DIR/users.txt"
ENV_FILE="$APP_DIR/current.env"

validate_username() {
  local u="$1"
  [[ "$u" =~ ^[A-Za-z0-9_-]{2,32}$ ]]
}

ensure_dirs() {
  mkdir -p "$APP_DIR" "$BACKUP_DIR" "$WEB_PATH" "$CORE_PATH" "$CERT_DIR" "$XRAY_DIR"
  touch "$USERS_FILE"
}

make_backup() {
  ensure_dirs
  local ts archive
  ts="$(date +%Y%m%d-%H%M%S)"
  archive="$BACKUP_DIR/${DOMAIN}-${ts}.tar.gz"
  tar -czf "$archive" \
    --ignore-failed-read \
    "$APP_DIR" \
    "$WEB_PATH" \
    "$XRAY_DIR/config.json" \
    "$CERT_DIR" 2>/dev/null || true
  echo -e "${GRN}✅ Бекап создан:${NC} $archive"
}

write_landing_page() {
  local username="$1"
  local user_dir="$WEB_PATH/nnect-$username"
  local sub_url="https://$DOMAIN/nnect-$username/$SUB_FILE_NAME"
  mkdir -p "$user_dir"

  cat > "$user_dir/index.html" <<EOF
<!doctype html>
<html lang="ru">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width,initial-scale=1">
<meta name="robots" content="noindex,nofollow">
<title>$PROJECT_NAME · $username</title>
<style>
:root{--bg:#070912;--card:rgba(15,20,38,.72);--text:#eef4ff;--muted:#9aa8c7;--a:#7dd3fc;--b:#c084fc;--good:#86efac}*{box-sizing:border-box}body{margin:0;min-height:100vh;display:grid;place-items:center;overflow:hidden;background:radial-gradient(circle at 20% 20%,rgba(125,211,252,.18),transparent 28%),radial-gradient(circle at 78% 28%,rgba(192,132,252,.18),transparent 30%),linear-gradient(145deg,#050711,#111827);font-family:Inter,ui-sans-serif,system-ui,-apple-system,BlinkMacSystemFont,"Segoe UI",sans-serif;color:var(--text)}.particles{position:fixed;inset:0;pointer-events:none;background-image:radial-gradient(circle,rgba(255,255,255,.34) 1px,transparent 1.5px),radial-gradient(circle,rgba(125,211,252,.22) 1px,transparent 1.5px);background-size:70px 70px,110px 110px;animation:float 18s linear infinite;opacity:.65}@keyframes float{from{transform:translate3d(0,0,0)}to{transform:translate3d(-70px,-110px,0)}}.card{width:min(92vw,520px);position:relative;padding:34px;border:1px solid rgba(255,255,255,.12);border-radius:28px;background:var(--card);box-shadow:0 0 80px rgba(125,211,252,.18),0 0 120px rgba(192,132,252,.10),inset 0 1px 0 rgba(255,255,255,.08);backdrop-filter:blur(18px)}.card:before{content:"";position:absolute;inset:-1px;border-radius:28px;padding:1px;background:linear-gradient(135deg,rgba(125,211,252,.7),rgba(192,132,252,.45),transparent);-webkit-mask:linear-gradient(#000 0 0) content-box,linear-gradient(#000 0 0);-webkit-mask-composite:xor;mask-composite:exclude;pointer-events:none}.badge{display:inline-flex;gap:8px;align-items:center;padding:8px 12px;border-radius:999px;background:rgba(125,211,252,.1);border:1px solid rgba(125,211,252,.24);color:#c8f1ff;font-size:13px}.dot{width:8px;height:8px;border-radius:99px;background:var(--good);box-shadow:0 0 18px var(--good)}h1{font-size:34px;line-height:1.05;margin:22px 0 12px;letter-spacing:-.04em}.subtitle{color:var(--muted);line-height:1.55;margin:0 0 28px}.buttons{display:grid;gap:12px}.btn{display:flex;align-items:center;justify-content:center;min-height:54px;padding:14px 18px;border-radius:16px;text-decoration:none;border:1px solid rgba(255,255,255,.12);font-weight:750;letter-spacing:-.01em;cursor:pointer}.primary{color:#06111f;background:linear-gradient(135deg,var(--a),var(--b));box-shadow:0 0 35px rgba(125,211,252,.22)}.secondary{color:var(--text);background:rgba(255,255,255,.06)}.secondary:hover{background:rgba(255,255,255,.1)}.mini{margin-top:18px;color:var(--muted);font-size:12px;word-break:break-all}.toast{position:fixed;left:50%;bottom:26px;transform:translateX(-50%) translateY(20px);opacity:0;background:rgba(6,12,24,.9);border:1px solid rgba(134,239,172,.28);color:#d8ffe3;padding:10px 14px;border-radius:999px;transition:.22s}.toast.show{opacity:1;transform:translateX(-50%) translateY(0)}
</style>
</head>
<body>
<div class="particles"></div>
<main class="card">
  <div class="badge"><span class="dot"></span>Подписка активна</div>
  <h1>$PROJECT_NAME</h1>
  <p class="subtitle">Личная ссылка для <b>$username</b>. Нажми кнопку ниже, чтобы добавить VPN в HAPP, или скопируй ссылку подписки вручную.</p>
  <div class="buttons">
    <a class="btn primary" href="happ://add/$sub_url">Добавить в HAPP</a>
    <button class="btn secondary" onclick="copySub()">Скопировать ссылку</button>
  </div>
  <div class="mini" id="sub">$sub_url</div>
</main>
<div class="toast" id="toast">Ссылка скопирована</div>
<script>
function copySub(){const t=document.getElementById('sub').innerText;navigator.clipboard.writeText(t).then(()=>{const el=document.getElementById('toast');el.classList.add('show');setTimeout(()=>el.classList.remove('show'),1600);});}
</script>
</body>
</html>
EOF
}

sync_user() {
  local username="$1"
  local user_dir="$WEB_PATH/nnect-$username"
  mkdir -p "$user_dir"
  if [[ ! -f "$CORE_PATH/subscription.json" ]]; then
    echo -e "${RED}❌ Не найден базовый файл подписки: $CORE_PATH/subscription.json${NC}"
    exit 1
  fi
  cp "$CORE_PATH/subscription.json" "$user_dir/$SUB_FILE_NAME"
  write_landing_page "$username"
}

sync_users() {
  ensure_dirs
  if [[ ! -s "$USERS_FILE" ]]; then
    echo -e "${YEL}Список пользователей пуст.${NC}"
    return 0
  fi
  while IFS= read -r u; do
    [[ -z "$u" ]] && continue
    sync_user "$u"
  done < "$USERS_FILE"
  echo -e "${GRN}✅ Именные подписки синхронизированы.${NC}"
}

add_user() {
  local username="$1"
  ensure_dirs
  if ! validate_username "$username"; then
    echo -e "${RED}❌ username должен быть 2-32 символа: латиница, цифры, _ или -${NC}"
    exit 1
  fi
  grep -qxF "$username" "$USERS_FILE" || echo "$username" >> "$USERS_FILE"
  sync_user "$username"
  echo -e "${GRN}✅ Пользователь добавлен:${NC} $username"
  echo -e "${BLU}Страница:${NC} https://$DOMAIN/nnect-$username"
  echo -e "${BLU}Подписка:${NC} https://$DOMAIN/nnect-$username/$SUB_FILE_NAME"
}

del_user() {
  local username="$1"
  ensure_dirs
  if ! validate_username "$username"; then
    echo -e "${RED}❌ Некорректный username.${NC}"
    exit 1
  fi
  grep -vxF "$username" "$USERS_FILE" > "$USERS_FILE.tmp" || true
  mv "$USERS_FILE.tmp" "$USERS_FILE"
  rm -rf "$WEB_PATH/nnect-$username"
  echo -e "${GRN}✅ Пользователь удалён:${NC} $username"
}

list_users() {
  ensure_dirs
  echo -e "${YEL}Пользователи $PROJECT_NAME:${NC}"
  if [[ ! -s "$USERS_FILE" ]]; then
    echo "  пока нет"
  else
    sed 's#^#  - #' "$USERS_FILE"
  fi
}

write_root_page() {
  cat > "$WEB_PATH/index.html" <<EOF
<!doctype html><html lang="ru"><head><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1"><meta name="robots" content="noindex,nofollow"><title>$PROJECT_NAME</title><style>body{margin:0;min-height:100vh;display:grid;place-items:center;background:#070912;color:#eef4ff;font-family:system-ui,sans-serif}.box{max-width:520px;padding:32px;border-radius:24px;background:rgba(255,255,255,.06);border:1px solid rgba(255,255,255,.12);box-shadow:0 0 80px rgba(125,211,252,.14)}h1{margin:0 0 12px}p{color:#9aa8c7;line-height:1.55}</style></head><body><div class="box"><h1>$PROJECT_NAME</h1><p>Это служебная страница. Используйте личную ссылку формата <b>/nnect-username</b>.</p></div></body></html>
EOF
}

install_packages() {
  echo -e "${YEL}Обновление и установка пакетов...${NC}"
  apt-get update
  DEBIAN_FRONTEND=noninteractive apt-get install -y curl jq dnsutils openssl nginx certbot wget tar gettext-base ca-certificates
  systemctl enable --now nginx
}

check_dns() {
  local local_ip dns_ip
  local_ip="$(hostname -I | awk '{print $1}')"
  dns_ip="$(dig +short "$DOMAIN" | grep '^[0-9]' | head -n1 || true)"
  if [[ -n "$dns_ip" && "$local_ip" != "$dns_ip" ]]; then
    echo -e "${RED}❌ IP сервера ($local_ip) не совпадает с A-записью $DOMAIN ($dns_ip).${NC}"
    echo -e "${YEL}Для нормальной установки A-запись домена должна указывать на $local_ip.${NC}"
    read -r -p "Продолжить на ваш страх и риск? (y/N): " choice
    if [[ ! "$choice" =~ ^[Yy]$ ]]; then exit 1; fi
  fi
}

enable_bbr() {
  if sysctl net.ipv4.tcp_congestion_control 2>/dev/null | grep -q 'bbr'; then
    echo -e "${GRN}BBR уже активен.${NC}"
  else
    cat > /etc/sysctl.d/999-vpn-davida.conf <<EOF
net.core.default_qdisc=fq
net.ipv4.tcp_congestion_control=bbr
EOF
    sysctl --system >/dev/null || true
    echo -e "${GRN}BBR включён.${NC}"
  fi

  cat > /etc/security/limits.d/99-vpn-davida.conf <<EOF
*       soft    nofile  1048576
*       hard    nofile  1048576
root    soft    nofile  1048576
root    hard    nofile  1048576
EOF
  ulimit -n 65535 || true
}

install_xray() {
  echo -e "${YEL}Установка / обновление Xray-core...${NC}"
  bash -c "$(curl -L https://github.com/XTLS/Xray-install/raw/main/install-release.sh)" @ install
}

prepare_nginx_for_certbot() {
  local config_path="$1"
  mkdir -p /var/www/html
  cat > "$config_path" <<EOF
server {
    listen 80 default_server;
    listen [::]:80 default_server;
    server_name $DOMAIN;

    location /.well-known/acme-challenge/ {
        root /var/www/html;
        allow all;
    }

    location / {
        return 200 '$PROJECT_NAME certbot ok';
        add_header Content-Type text/plain;
    }
}
EOF
  nginx -t
  systemctl reload nginx
}

get_nginx_config_path() {
  if [[ -f /etc/nginx/sites-available/default ]]; then
    echo "/etc/nginx/sites-available/default"
  elif [[ -d /etc/nginx/conf.d ]]; then
    echo "/etc/nginx/conf.d/default.conf"
  else
    echo -e "${RED}❌ Не найден путь для nginx-конфига.${NC}" >&2
    exit 1
  fi
}

issue_cert() {
  local config_path="$1"
  prepare_nginx_for_certbot "$config_path"
  certbot certonly --webroot -w /var/www/html \
    -d "$DOMAIN" \
    -m "mail@$DOMAIN" \
    --agree-tos --non-interactive \
    --deploy-hook "systemctl reload nginx; mkdir -p $CERT_DIR; cp /etc/letsencrypt/live/$DOMAIN/fullchain.pem $CERT_DIR/fullchain.pem; cp /etc/letsencrypt/live/$DOMAIN/privkey.pem $CERT_DIR/privkey.pem; chmod 744 $CERT_DIR/fullchain.pem $CERT_DIR/privkey.pem; systemctl restart xray || true"

  cp "/etc/letsencrypt/live/$DOMAIN/fullchain.pem" "$CERT_DIR/fullchain.pem"
  cp "/etc/letsencrypt/live/$DOMAIN/privkey.pem" "$CERT_DIR/privkey.pem"
  chmod 744 "$CERT_DIR/fullchain.pem" "$CERT_DIR/privkey.pem"
  echo -e "${GRN}✅ Сертификат получен и скопирован для Xray.${NC}"
}

write_nginx_config() {
  local config_path="$1"
  cat > "$config_path" <<EOF
server {
    listen 127.0.0.1:3333 ssl http2 proxy_protocol;
    server_name $DOMAIN;
    set_real_ip_from 127.0.0.1;
    real_ip_header proxy_protocol;

    root $WEB_PATH;
    index index.html;

    ssl_protocols TLSv1.2 TLSv1.3;
    ssl_ciphers HIGH:!aNULL:!MD5;
    ssl_prefer_server_ciphers on;
    ssl_session_timeout 1d;
    ssl_session_cache shared:MozSSL:10m;
    ssl_session_tickets off;
    ssl_certificate /etc/letsencrypt/live/$DOMAIN/fullchain.pem;
    ssl_certificate_key /etc/letsencrypt/live/$DOMAIN/privkey.pem;

    location ~ /\.{1} {
        deny all;
    }

    location ~ ^/nnect-[A-Za-z0-9_-]+/$SUB_FILE_NAME$ {
        default_type application/json;
        add_header profile-title "base64:$(printf '%s' "$PROJECT_NAME" | base64 -w0)" always;
        add_header routing-enable 0 always;
        try_files \$uri =404;
    }

    location / {
        try_files \$uri \$uri/ =404;
    }
}

server {
    listen 80;
    listen [::]:80;
    server_name $DOMAIN;

    location /.well-known/acme-challenge/ {
        root /var/www/html;
    }

    location / {
        return 301 https://\$host\$request_uri;
    }
}
EOF
  nginx -t
  systemctl restart nginx
  echo -e "${GRN}✅ Nginx настроен как HTTPS-фолбэк для Reality.${NC}"
}

install_warp_optional() {
  read -r -p "$(echo -e "\n${YEL}Устанавливать WARP для отдельных сайтов? (y/n, по умолчанию y): ${NC}")" choice_warp
  choice_warp="${choice_warp:-y}"
  if [[ "$choice_warp" =~ ^[Yy]$ ]]; then
    TAG_WARP="warp"
    if ss -tuln | grep -q ':40000 '; then
      echo -e "${GRN}WARP SOCKS на 40000 уже работает.${NC}"
    else
      echo -e "${YEL}Установка WARP-cli...${NC}"
      echo -e "1\n1\n40000" | bash <(curl -fsSL https://gitlab.com/fscarmen/warp/-/raw/main/menu.sh) w
    fi
  else
    TAG_WARP="direct"
    echo -e "${YEL}WARP пропущен. Правило WARP будет отправлять трафик напрямую.${NC}"
  fi
}

choose_fingerprint() {
  echo -e "\n${YEL}Выберите TLS fingerprint:${NC}"
  echo "1) chrome    3) safari   5) android   7) 360"
  echo "2) firefox   4) ios      6) edge      8) qq"
  read -r -p "Введите номер [1-8] (по умолчанию 2 - firefox): " fp_choice
  case "${fp_choice:-2}" in
    1) fpBro="chrome" ;;
    2) fpBro="firefox" ;;
    3) fpBro="safari" ;;
    4) fpBro="ios" ;;
    5) fpBro="android" ;;
    6) fpBro="edge" ;;
    7) fpBro="360" ;;
    8) fpBro="qq" ;;
    *) fpBro="firefox" ;;
  esac
}

write_xray_config() {
  local uuid private_key public_key short_id
  uuid="$(xray uuid)"
  key_output="$(xray x25519)"
  private_key="$(echo "$key_output" | awk -F': *' '/PrivateKey|Private key|privateKey|private key/ {print $2; exit}')"
  public_key="$(echo "$key_output" | awk -F': *' '/PublicKey|Public key|publicKey|public key|Password/ {print $2; exit}')"
  if [[ -z "$private_key" || -z "$public_key" ]]; then
    echo -e "${RED}❌ Не удалось получить X25519 ключи из xray x25519.${NC}"
    echo "$key_output"
    exit 1
  fi
  short_id="$(openssl rand -hex 8)"

  cat > "$ENV_FILE" <<EOF
DOMAIN=$DOMAIN
PROJECT_NAME=$PROJECT_NAME
UUID=$uuid
PRIVATE_KEY=$private_key
PUBLIC_KEY=$public_key
SHORT_ID=$short_id
FINGERPRINT=$fpBro
TAG_WARP=$TAG_WARP
EOF
  chmod 600 "$ENV_FILE"

  export DOMAIN uuid private_key short_id TAG_WARP

  cat <<'EOF' | envsubst > "$XRAY_DIR/config.json"
{
  "log": {
    "dnsLog": false,
    "access": "/var/log/xray/access.log",
    "error": "/var/log/xray/error.log",
    "loglevel": "warning"
  },
  "dns": {
    "servers": [
      "https+local://8.8.4.4/dns-query",
      "https+local://8.8.8.8/dns-query",
      "https+local://1.1.1.1/dns-query",
      "localhost"
    ],
    "queryStrategy": "UseIPv4"
  },
  "inbounds": [
    {
      "tag": "vless-raw-reality-vision",
      "port": 443,
      "listen": "0.0.0.0",
      "protocol": "vless",
      "settings": {
        "clients": [
          {
            "flow": "xtls-rprx-vision",
            "id": "${uuid}"
          }
        ],
        "decryption": "none",
        "fallbacks": [
          {
            "dest": "127.0.0.1:3333",
            "xver": 2
          }
        ]
      },
      "sniffing": {
        "enabled": true,
        "destOverride": ["http", "tls", "quic"]
      },
      "streamSettings": {
        "network": "raw",
        "security": "reality",
        "sockopt": {
          "acceptProxyProtocol": false
        },
        "realitySettings": {
          "show": false,
          "xver": 2,
          "target": "127.0.0.1:3333",
          "spiderX": "/",
          "shortIds": ["${short_id}"],
          "privateKey": "${private_key}",
          "serverNames": ["${DOMAIN}"]
        }
      }
    }
  ],
  "outbounds": [
    {
      "tag": "direct",
      "protocol": "freedom",
      "settings": {
        "domainStrategy": "ForceIPv4"
      }
    },
    {
      "tag": "block",
      "protocol": "blackhole"
    },
    {
      "tag": "warp",
      "protocol": "socks",
      "settings": {
        "servers": [
          {
            "address": "127.0.0.1",
            "port": 40000
          }
        ]
      }
    }
  ],
  "routing": {
    "domainStrategy": "IPIfNonMatch",
    "rules": [
      {
        "ip": ["geoip:private"],
        "outboundTag": "block"
      },
      {
        "port": "25",
        "outboundTag": "block"
      },
      {
        "protocol": ["bittorrent"],
        "outboundTag": "block"
      },
      {
        "domain": ["geosite:category-ads", "geosite:win-spy", "geosite:private"],
        "outboundTag": "block"
      },
      {
        "domain": [
          "ifconfig.me",
          "checkip.amazonaws.com",
          "api.ipify.org",
          "2ip.io",
          "habr.com",
          "geosite:category-ip-geo-detect",
          "geosite:google-gemini",
          "geosite:canva",
          "geosite:openai",
          "geosite:whatsapp"
        ],
        "outboundTag": "${TAG_WARP}"
      }
    ]
  }
}
EOF

  jq . "$XRAY_DIR/config.json" >/dev/null
  write_subscription "$uuid" "$public_key" "$short_id"
}

write_subscription() {
  local uuid="$1"
  local public_key="$2"
  local short_id="$3"
  local remark="$PROJECT_NAME"

  local outbound
  outbound=$(cat <<EOF
{
  "mux": { "concurrency": -1, "enabled": false },
  "tag": "proxy",
  "protocol": "vless",
  "settings": {
    "vnext": [
      {
        "address": "$DOMAIN",
        "port": 443,
        "users": [
          {
            "id": "$uuid",
            "flow": "xtls-rprx-vision",
            "encryption": "none"
          }
        ]
      }
    ]
  },
  "streamSettings": {
    "network": "raw",
    "security": "reality",
    "realitySettings": {
      "show": false,
      "fingerprint": "$fpBro",
      "serverName": "$DOMAIN",
      "password": "$public_key",
      "shortId": "$short_id",
      "spiderX": "/"
    }
  }
}
EOF
)

  cat > "$CORE_PATH/subscription.json" <<EOF
[
  {
    "log": {
      "loglevel": "warning"
    },
    "dns": {
      "servers": [
        "https://8.8.4.4/dns-query",
        "https://8.8.8.8/dns-query",
        "https://1.1.1.1/dns-query"
      ],
      "queryStrategy": "UseIPv4"
    },
    "routing": {
      "domainStrategy": "IPIfNonMatch",
      "rules": [
        {
          "domain": ["geosite:category-ads", "geosite:win-spy"],
          "outboundTag": "block"
        },
        {
          "protocol": ["bittorrent"],
          "outboundTag": "direct"
        },
        {
          "domain": ["habr.com", "apkmirror.com"],
          "outboundTag": "proxy"
        },
        {
          "domain": [
            "geosite:private",
            "ifconfig.me",
            "checkip.amazonaws.com",
            "api.ipify.org",
            "geosite:category-ip-geo-detect",
            "geosite:apple",
            "geosite:apple-pki",
            "geosite:huawei",
            "geosite:xiaomi",
            "geosite:category-android-app-download",
            "geosite:f-droid",
            "geosite:yandex",
            "geosite:vk",
            "geosite:microsoft",
            "geosite:win-update",
            "geosite:win-extra",
            "geosite:google-play",
            "geosite:steam",
            "geosite:category-ru"
          ],
          "outboundTag": "direct"
        },
        {
          "ip": ["geoip:private"],
          "outboundTag": "direct"
        }
      ]
    },
    "inbounds": [
      {
        "tag": "socks-in",
        "protocol": "socks",
        "listen": "127.0.0.1",
        "port": 10808,
        "settings": { "udp": true },
        "sniffing": { "enabled": true, "destOverride": ["http", "tls", "quic"] }
      },
      {
        "tag": "http-in",
        "protocol": "http",
        "listen": "127.0.0.1",
        "port": 10809,
        "sniffing": { "enabled": true, "destOverride": ["http", "tls", "quic"] }
      }
    ],
    "outbounds": [
      $outbound,
      { "tag": "direct", "protocol": "freedom" },
      { "tag": "block", "protocol": "blackhole" }
    ],
    "remarks": "$remark"
  }
]
EOF

  jq . "$CORE_PATH/subscription.json" >/dev/null
}

final_status() {
  echo -e "\n${YEL}=== Финальная проверка ===${NC}"
  if systemctl is-active --quiet nginx; then echo -e "Nginx: ${GRN}RUNNING${NC}"; else echo -e "Nginx: ${RED}ERROR${NC}"; fi
  if systemctl is-active --quiet xray; then echo -e "Xray: ${GRN}RUNNING${NC}"; else echo -e "Xray: ${RED}ERROR${NC}"; fi
  if [[ "${TAG_WARP:-direct}" == "warp" ]]; then
    if ss -nlt | grep -q ':40000\b'; then echo -e "WARP SOCKS: ${GRN}LISTENING${NC}"; else echo -e "WARP SOCKS: ${RED}NOT LISTENING${NC}"; fi
  fi
}

install_all() {
  ensure_dirs
  make_backup
  install_packages
  check_dns
  enable_bbr
  install_xray
  local nginx_config
  nginx_config="$(get_nginx_config_path)"
  issue_cert "$nginx_config"
  write_root_page
  write_nginx_config "$nginx_config"
  install_warp_optional
  choose_fingerprint
  write_xray_config
  systemctl restart xray

  if [[ ! -s "$USERS_FILE" ]]; then
    read -r -p "$(echo -e "\n${YEL}Первый username для именной ссылки (по умолчанию david): ${NC}")" first_user
    first_user="${first_user:-david}"
    add_user "$first_user"
  else
    sync_users
  fi

  final_status
  echo -e "\n${GRN}Готово.${NC}"
  echo -e "${YEL}Название подписки:${NC} $PROJECT_NAME"
  echo -e "${YEL}Управление пользователями:${NC}"
  echo "  $0 adduser $DOMAIN username"
  echo "  $0 deluser $DOMAIN username"
  echo "  $0 listusers $DOMAIN"
  echo "  $0 sync $DOMAIN"
}

case "$cmd" in
  install) install_all ;;
  adduser)
    [[ -n "$USERNAME" ]] || { echo -e "${RED}❌ Укажите username.${NC}"; exit 1; }
    add_user "$USERNAME" ;;
  deluser)
    [[ -n "$USERNAME" ]] || { echo -e "${RED}❌ Укажите username.${NC}"; exit 1; }
    del_user "$USERNAME" ;;
  listusers) list_users ;;
  sync) sync_users ;;
  backup) make_backup ;;
esac
