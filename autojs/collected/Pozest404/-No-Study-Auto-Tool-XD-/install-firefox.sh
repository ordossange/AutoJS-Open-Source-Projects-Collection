#!/usr/bin/env bash
#
# 把 study-auto.user.js 装进 Firefox。
#
#   chmod +x install-firefox.sh
#   ./install-firefox.sh
#
# 为什么不用 file:// 直接打开：
#   Tampermonkey / Violentmonkey 只在 http(s) 下才认 .user.js 的安装入口，
#   file:// 打开只会变成「查看源码」。所以这里起一个临时本地 HTTP 服务，
#   让 Firefox 去访问 http://127.0.0.1:PORT/study-auto.user.js，弹出安装页。
#
# 用法：
#   ./install-firefox.sh                 起服务 + 打开 Firefox，装完按回车退出
#   ./install-firefox.sh --daemon        后台常驻，脚本退出后服务仍活着
#   ./install-firefox.sh --url           前台起服务并打印地址（Ctrl+C 退出）
#   ./install-firefox.sh --check         只诊断：端口占用 / 残留进程 / 环境
#   ./install-firefox.sh --manager       顺带把 Violentmonkey 装进默认配置目录
#   ./install-firefox.sh -f other.js     指定要装的脚本文件
#   ./install-firefox.sh --port 8899     指定端口（默认 8848，被占自动 +1）
#
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
USERSCRIPT="$SCRIPT_DIR/study-auto.user.js"
PORT=8848
DO_OPEN=1
URL_ONLY=0
DAEMON=0
CHECK_ONLY=0
WITH_MANAGER=0
KEEP=0            # 0 = 交互模式等回车；非 tty 用 FALLBACK_KEEP
FALLBACK_KEEP=900
VM_ID="{aecec67f-0d10-4fa7-b7c7-609a2db280cf}"   # Violentmonkey 的扩展 ID

while [ $# -gt 0 ]; do
  case "$1" in
    -f|--file)      USERSCRIPT="$2"; shift 2 ;;
    --port)         PORT="$2"; shift 2 ;;
    --no-open)      DO_OPEN=0; shift ;;
    --url)          DO_OPEN=0; URL_ONLY=1; shift ;;
    --daemon)       DAEMON=1; DO_OPEN=0; shift ;;
    --check)        CHECK_ONLY=1; shift ;;
    --manager)      WITH_MANAGER=1; shift ;;
    -k|--keep)      KEEP="$2"; shift 2 ;;
    -h|--help)      awk 'NR>1 && /^#/ {sub(/^# ?/,""); print; next} NR>1 {exit}' "$0"; exit 0 ;;
    *) echo "未知参数：$1（用 -h 看用法）" >&2; exit 1 ;;
  esac
done

[ -f "$USERSCRIPT" ] || { echo "找不到脚本：$USERSCRIPT" >&2; exit 1; }
command -v python3 >/dev/null 2>&1 || { echo "需要 python3 起本地服务" >&2; exit 1; }

# ---------- 找 Firefox ----------
find_firefox() {
  local c
  for c in firefox firefox-esr firefox-bin; do
    if command -v "$c" >/dev/null 2>&1; then command -v "$c"; return 0; fi
  done
  for c in /usr/bin/firefox /usr/lib/firefox/firefox /opt/firefox/firefox \
           /snap/bin/firefox /var/lib/flatpak/exports/bin/org.mozilla.firefox; do
    [ -x "$c" ] && { echo "$c"; return 0; }
  done
  if [ -d "/Applications/Firefox.app" ]; then echo "open -a Firefox"; return 0; fi
  return 1
}
FF="$(find_firefox || true)"

# ---------- 找默认配置目录 ----------
find_profile() {
  local base
  for base in "$HOME/.mozilla/firefox" "$HOME/snap/firefox/common/.mozilla/firefox" \
              "$HOME/.var/app/org.mozilla.firefox/.mozilla/firefox"; do
    [ -f "$base/profiles.ini" ] || continue
    local p
    p="$(awk -F= '
      /^\[Profile/ {inp=1; path=""; def=0}
      /^\[Install/ {inp=0}
      inp && $1=="Path" {path=$2}
      inp && $1=="Default" && $2=="1" {def=1}
      inp && def && path {print path; exit}
    ' "$base/profiles.ini")"
    if [ -z "$p" ]; then
      p="$(awk -F= '/^Path=/ {print $2; exit}' "$base/profiles.ini")"
    fi
    if [ -n "$p" ] && [ -d "$base/$p" ]; then echo "$base/$p"; return 0; fi
  done
  return 1
}
PROFILE="$(find_profile || true)"

# ---------- 已装的用户脚本管理器 ----------
have_manager() {
  [ -n "$PROFILE" ] || return 1
  local d
  for d in "$PROFILE/extensions" "$PROFILE/extensions/staged"; do
    [ -d "$d" ] || continue
    ls "$d" 2>/dev/null | grep -qiE 'tampermonkey|violentmonkey|greasemonkey|firefox@tampermonkey' && return 0
  done
  [ -d "$PROFILE/browser-extension-data" ] && \
    ls "$PROFILE/browser-extension-data" 2>/dev/null | grep -qiE 'tampermonkey|violentmonkey' && return 0
  return 1
}

install_manager() {
  echo "→ 安装 Violentmonkey 到默认配置目录…"
  [ -n "$PROFILE" ] || { echo "  找不到 Firefox 配置目录，跳过" >&2; return 1; }
  command -v curl >/dev/null 2>&1 || { echo "  需要 curl" >&2; return 1; }
  mkdir -p "$PROFILE/extensions"
  local xpi="$PROFILE/extensions/$VM_ID.xpi"
  if curl -fsSL --max-time 60 -o "$xpi.tmp" \
      "https://addons.mozilla.org/firefox/downloads/latest/violentmonkey/latest.xpi"; then
    mv "$xpi.tmp" "$xpi"
    echo "  已放入 $xpi"
    echo "  重启 Firefox 后生效（about:addons 里能看到 Violentmonkey）"
    return 0
  fi
  rm -f "$xpi.tmp"
  echo "  下载失败（网络？），请手动装：https://addons.mozilla.org/firefox/addon/violentmonkey/" >&2
  return 1
}

port_busy() { (exec 3<>"/dev/tcp/127.0.0.1/$1") 2>/dev/null && { exec 3>&- 2>/dev/null || true; return 0; } || return 1; }

http_get() {  # $1=url  成功返回 0
  # 必须绕开代理：环境里只要设了 http_proxy，curl 会把 127.0.0.1 也走代理，
  # 探活就变成「代理连不上 → 报服务没起来」，而浏览器那边同样会被代理截走。
  if command -v curl >/dev/null 2>&1; then
    curl -fs --noproxy '*' --max-time 3 -o /dev/null "$1" 2>/dev/null
  else
    python3 - "$1" <<'PY' 2>/dev/null
import sys, urllib.request, os
for k in ('http_proxy','https_proxy','HTTP_PROXY','HTTPS_PROXY','all_proxy','ALL_PROXY'):
    os.environ.pop(k, None)
opener = urllib.request.build_opener(urllib.request.ProxyHandler({}))
opener.open(sys.argv[1], timeout=3).read(1)
PY
  fi
}

proxy_env() {
  local v
  for v in http_proxy https_proxy all_proxy HTTP_PROXY HTTPS_PROXY ALL_PROXY; do
    if [ -n "${!v:-}" ]; then echo "${v}=${!v}"; return 0; fi
  done
  return 1
}

echo "脚本：$USERSCRIPT"
echo "大小：$(wc -c <"$USERSCRIPT") 字节"
echo "版本：$(grep -m1 '^// @version' "$USERSCRIPT" | awk '{print $3}')"
echo "浏览器：${FF:-未找到 Firefox}"
echo "配置目录：${PROFILE:-未找到}"
if PXY="$(proxy_env)"; then
  echo "⚠️  检测到系统代理：$PXY"
  echo "    浏览器很可能把 127.0.0.1 也发给代理，表现就是「无法连接到 127.0.0.1」。"
  echo "    Firefox 里把 localhost 加入例外：设置 → 网络设置 → 不使用代理于：127.0.0.1, localhost"
  echo "    或先在 about:config 把 network.proxy.allow_hijacking_localhost 设为 false"
fi
if have_manager; then
  echo "用户脚本管理器：已安装"
else
  echo "用户脚本管理器：未检测到（Tampermonkey / Violentmonkey 都没有）"
  if [ "$WITH_MANAGER" = "1" ]; then
    install_manager || true
  else
    echo "  提示：没有管理器，装了脚本也不会运行。加 --manager 让我顺手装 Violentmonkey，"
    echo "        或自己打开 https://addons.mozilla.org/firefox/addon/violentmonkey/"
  fi
fi

# ---------- 服务脚本（双栈监听，日志不吞） ----------
SRV_PY="$(mktemp -t cwb-serve-XXXXXX.py)"
SRV_LOG="$(mktemp -t cwb-serve-XXXXXX.log)"
PID_FILE="/tmp/cwb-study-auto-${PORT}.pid"

cat > "$SRV_PY" <<'PYEOF'
import http.server, os, sys, socketserver, socket, threading

ROOT, PORT, FILE = sys.argv[1], int(sys.argv[2]), sys.argv[3]

PAGE = ('<!doctype html><meta charset="utf-8"><title>安装脚本</title>'
        '<body style="font:15px/1.8 -apple-system,\'PingFang SC\',sans-serif;'
        'max-width:640px;margin:60px auto;padding:0 20px;color:#1f2328">'
        '<h2>准备安装用户脚本</h2>'
        '<p>如果浏览器没有自动弹出安装页，点这里：</p>'
        '<p style="font-size:18px"><a href="/%s">安装 %s</a></p>'
        '<p style="color:#57606a;font-size:13px">装完后这个页面可以直接关掉。'
        '没装 Tampermonkey / Violentmonkey 的话，脚本不会运行。</p>'
        '</body>')

class H(http.server.SimpleHTTPRequestHandler):
    def __init__(self, *a, **kw):
        super().__init__(*a, directory=ROOT, **kw)
    def guess_type(self, path):
        if path.endswith('.user.js'):
            return 'application/javascript; charset=utf-8'
        return super().guess_type(path)
    def _send(self, body, ctype):
        self.send_response(200)
        self.send_header('Content-Type', ctype)
        self.send_header('Content-Length', str(len(body)))
        self.end_headers()
        self.wfile.write(body)
    def do_GET(self):
        if self.path in ('/', '/index.html'):
            return self._send((PAGE % (FILE, FILE)).encode(), 'text/html; charset=utf-8')
        if self.path == '/__alive':
            return self._send(b'ok', 'text/plain')
        return super().do_GET()
    def log_message(self, *a):
        pass

socketserver.TCPServer.allow_reuse_address = True
socketserver.ThreadingTCPServer.allow_reuse_address = True

class V6(socketserver.ThreadingTCPServer):
    address_family = socket.AF_INET6
    allow_reuse_address = True

servers = [socketserver.ThreadingTCPServer(('127.0.0.1', PORT), H)]
try:
    servers.append(V6(('::1', PORT), H))
except Exception as e:
    print('ipv6 skip:', e, file=sys.stderr)

for s in servers[1:]:
    threading.Thread(target=s.serve_forever, daemon=True).start()
print('listening on', PORT, flush=True)
servers[0].serve_forever()
PYEOF

# ---------- --check：只诊断 ----------
if [ "$CHECK_ONLY" = "1" ]; then
  echo
  echo "—— 诊断 ——"
  if port_busy "$PORT"; then echo "端口 $PORT：被占用"; else echo "端口 $PORT：空闲"; fi
  if [ -f "$PID_FILE" ]; then
    echo "残留 pid 文件：$PID_FILE → $(cat "$PID_FILE" 2>/dev/null || echo '?')"
  else
    echo "没有残留的 pid 文件"
  fi
  command -v ss >/dev/null 2>&1 && { echo "当前监听："; ss -ltn 2>/dev/null | head -10 || true; }
  echo "curl：$(command -v curl >/dev/null 2>&1 && echo 有 || echo 无)"
  if PXY="$(proxy_env)"; then
    echo "系统代理：$PXY"
    echo "  ⚠️  Firefox 若把 127.0.0.1 也走代理，就会报「无法连接到 127.0.0.1」。"
    echo "     解决：设置 → 网络设置 → 连接设置 → 不使用代理于：127.0.0.1, localhost"
  else
    echo "系统代理：无"
  fi
  rm -f "$SRV_PY" "$SRV_LOG"
  exit 0
fi

# 端口被占就顺延
ORIG_PORT=$PORT
for _ in $(seq 1 20); do
  port_busy "$PORT" || break
  PORT=$((PORT + 1))
done
[ "$PORT" != "$ORIG_PORT" ] && echo "端口 $ORIG_PORT 被占，改用 $PORT"

URL="http://127.0.0.1:$PORT/$(basename "$USERSCRIPT")"
LANDING="http://127.0.0.1:$PORT/"

# ---------- 后台常驻：先起常驻进程，再退出 ----------
if [ "$DAEMON" = "1" ]; then
  setsid python3 "$SRV_PY" "$SCRIPT_DIR" "$PORT" "$(basename "$USERSCRIPT")" \
    >"$SRV_LOG" 2>&1 &
  DS=$!
  echo "$DS" > "$PID_FILE"
  OK=0
  for _ in $(seq 1 60); do
    kill -0 "$DS" 2>/dev/null || break
    if http_get "http://127.0.0.1:$PORT/__alive"; then OK=1; break; fi
    sleep 0.15
  done
  if [ "$OK" != "1" ]; then
    echo "❌ 后台服务没起来。日志：" >&2
    cat "$SRV_LOG" >&2 || true
    rm -f "$SRV_PY" "$SRV_LOG"
    exit 1
  fi
  echo
  echo "✅ 服务已就绪（HTTP 探活通过），pid=$(cat "$PID_FILE")"
  echo "安装地址：$URL"
  echo "停止：kill \$(cat $PID_FILE)"
  exit 0
fi

python3 "$SRV_PY" "$SCRIPT_DIR" "$PORT" "$(basename "$USERSCRIPT")" >"$SRV_LOG" 2>&1 &
SRV=$!

cleanup() {
  kill "$SRV" 2>/dev/null || true
  wait "$SRV" 2>/dev/null || true
  rm -f "$SRV_PY" "$SRV_LOG"
}
trap cleanup EXIT INT TERM

# 真实 HTTP 探活：起不来就别再骗用户「地址在这里」
OK=0
for _ in $(seq 1 60); do
  if ! kill -0 "$SRV" 2>/dev/null; then break; fi
  if http_get "http://127.0.0.1:$PORT/__alive"; then OK=1; break; fi
  sleep 0.15
done

if [ "$OK" != "1" ]; then
  echo
  echo "❌ 本地服务没能起来，这个地址不可用（这就是「无法连接 127.0.0.1」的原因）。" >&2
  echo "---- 服务日志 ----" >&2
  cat "$SRV_LOG" >&2 || true
  echo "------------------" >&2
  echo "排查：" >&2
  echo "  1. 端口被占 → ./install-firefox.sh --port 18848" >&2
  echo "  2. python3 版本 → python3 -V（需 3.7+）" >&2
  echo "  3. 容器/沙箱限制回环监听 → 换宿主机执行" >&2
  echo "  4. 只看状态 → ./install-firefox.sh --check" >&2
  exit 1
fi

echo
echo "✅ 服务已就绪（HTTP 探活通过）"
echo "安装地址：$URL"
echo "页面地址：$LANDING"
echo

if [ "$DO_OPEN" = "1" ] && [ -n "$FF" ]; then
  case "$FF" in
    open*) $FF "$LANDING" >/dev/null 2>&1 || true ;;
    *)     "$FF" "$LANDING" >/dev/null 2>&1 & ;;
  esac
  echo "已拉起 Firefox，等你在安装页点「安装」。"
fi

if [ "$URL_ONLY" = "1" ]; then
  echo "把上面的安装地址粘到 Firefox 里打开。Ctrl+C 结束服务。"
  wait "$SRV"
fi

# 前台：装完按回车退出；非 tty 用固定时长
if [ -t 0 ]; then
  echo "装完之后回到这个终端按回车，服务就关了。"
  read -r _ || true
else
  echo "服务保留 ${KEEP:-$FALLBACK_KEEP}s（非交互环境）。要常驻请用 --daemon。"
  sleep "${KEEP:-$FALLBACK_KEEP}"
fi
echo "已关闭本地服务。"
