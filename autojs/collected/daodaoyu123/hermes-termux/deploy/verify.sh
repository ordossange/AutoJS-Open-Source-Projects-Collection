#!/data/data/com.termux/files/usr/bin/bash
# 部署验证：版本 / Python / 补丁状态 / 并发线程池自测（Python 3.14 兼容）
set -u
ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
DIR="${HERMES_DIR:-$HOME/hermes-agent}"
PASS=0; FAIL=0
t(){ if eval "$2" >/dev/null 2>&1; then echo "  ✓ $1"; PASS=$((PASS+1)); else echo "  ✗ $1"; FAIL=$((FAIL+1)); fi; }

echo "== 1. Hermes 版本 =="
HERMES_BIN="$HOME/bin/hermes"
[ -x "$HERMES_BIN" ] || HERMES_BIN="$DIR/venv/bin/hermes"
"$HERMES_BIN" --version 2>&1 | head -2

echo "== 2. Python 版本（Termux 3.14，超官方范围属正常）=="
"$DIR/venv/bin/python" --version

echo "== 3. 补丁状态 =="
bash "$ROOT/deploy/apply-patches.sh" check || true

echo "== 4. Python 3.14 并发线程池自测（曾崩的路径）=="
if "$DIR/venv/bin/python" - << 'PY'
import threading
from tools.daemon_pool import DaemonThreadPoolExecutor

ex = DaemonThreadPoolExecutor(max_workers=4, thread_name_prefix="verify")
try:
    rs = list(ex.map(lambda n: n * n, range(8)))
    assert rs == [i * i for i in range(8)], rs
    # 注意：worker 检查必须在 shutdown 前做（关池后线程即销毁，enumerate 会为空）
    ws = [t for t in threading.enumerate() if t.name.startswith("verify")]
    assert ws, "没有创建出 worker 线程"
    assert all(t.daemon for t in ws), "worker 线程不是 daemon"
    print("  并发 8 任务 OK，worker 线程数", len(ws))
finally:
    ex.shutdown()
PY
then
  echo "  ✓ 并发线程池自测通过"
  PASS=$((PASS+1))
else
  echo "  ✗ 并发线程池自测失败（补丁 01 未应用？）"
  FAIL=$((FAIL+1))
fi

echo "== 5. CLI 可用 =="
t "hermes --version 可执行" "'$HERMES_BIN' --version"

echo
echo "通过 $PASS / 失败 $FAIL"
[ "$FAIL" = 0 ]
