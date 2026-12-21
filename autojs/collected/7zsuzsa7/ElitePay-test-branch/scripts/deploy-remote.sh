#!/usr/bin/env bash
#
# 服务器端部署脚本。由 .github/workflows/deploy-paygpo.yml 通过 SSH 调用:
#     cd /root/paygpo && git fetch && git reset --hard "$DEPLOY_SHA" && DEPLOY_ROLE=... bash scripts/deploy-remote.sh
#
# 为什么它是一个独立脚本而不是内联在 YAML 里:同一套步骤要在不止一台机器上跑,内联就得复制多份 ——
# 复制的那一刻起,各台的部署逻辑就开始各走各的(备机之前就是手工同步的,连 npm ci 都没有)。
#
# 2026-09-06 起**生产只有主机 A**(备机 B 退出生产)。脚本里 standby 那条分支保留着,不是遗留代码:
#   1) 它由 DEPLOY_ROLE 驱动,不传就是 primary,对生产路径零影响;
#   2) T29 的测试机、以及以后再加机器时都要用它。删掉再写回来只会写出一个没被任何环境验证过的版本。
#
# 需要的环境变量:
#   DEPLOY_ROLE   primary | standby   —— standby 不跑迁移、不发前端(当前生产只用 primary)
#   DEPLOY_SHA    本次部署的 commit(仅用于日志;checkout 由调用方完成)
#   PREV_SHA      部署前的 HEAD,用来判断依赖是否变动
set -Eeuo pipefail

ROLE="${DEPLOY_ROLE:-primary}"
PREV="${PREV_SHA:-}"
cd "$(dirname "$0")/.."
NOW="$(git rev-parse HEAD)"

# 观察期:重启后不是"响应过一次就算好了",而是静置 + 连续采样 + 回头看有没有崩过。
# 为什么:protocolWorker.start() 是唯一异步的作业,它失败要一两秒后才会让进程 exit(1);
# 而 pm2 一秒就把进程拉起来,下一次 curl 又是 200 —— 崩溃循环在"只查一次"的检查方式下是隐形的。
SETTLE_S="${DEPLOY_SETTLE_S:-15}"   # 静置:给异步 start 和潜在崩溃留时间
SOAK_S="${DEPLOY_SOAK_S:-60}"       # 观察期总长
POLL_S="${DEPLOY_POLL_S:-5}"        # 采样间隔

case "$ROLE" in
  primary) EXPECT_ROLE='primary|api' ;;   # 主机拆成 api/worker 后,对外那个进程报的是 api
  *)       EXPECT_ROLE="$ROLE" ;;
esac

echo "==> deploy-remote.sh  role=$ROLE  head=$NOW  prev=${PREV:-unknown}"

echo "==> Guard: refuse to deploy unresolved merge conflict markers"
if git grep -nE '^(<<<<<<< |>>>>>>> )' -- backend/src frontend/src '*.yml' '*.json' ':!frontend/dist' ':!*package-lock.json'; then
  echo "!! Conflict markers found — deploy aborted"
  exit 1
fi

# ── 依赖:变了才装,但"没装过"和"强制"也要能触发 ────────────────────────────────
# 2026-09-06 手工同步 B 时实测:#7 改过 backend/package.json,而 B 那边只有 git reset --hard,
# 结果是旧 node_modules 跑新代码 —— 进程起得来、health 200,只在真正调到新依赖的那条路径上炸。
DEPS_CHANGED=1
if [ -n "$PREV" ] && [ -d backend/node_modules ] && [ "${FORCE_NPM_CI:-0}" != "1" ]; then
  if git diff --quiet "$PREV" "$NOW" -- backend/package.json backend/package-lock.json; then
    DEPS_CHANGED=0
  fi
fi
if [ "$DEPS_CHANGED" = "1" ]; then
  echo "==> Backend deps changed (or node_modules missing / forced) → npm ci"
  (cd backend && npm ci)
else
  echo "==> Backend deps unchanged since $PREV → skipping npm ci"
fi

echo "==> Guard: backend syntax check before touching the running service"
(cd backend && find src -name '*.js' -print0 | xargs -0 -n1 node --check)

# ── 迁移:这里只校验,不执行 ────────────────────────────────────────────────────
# 执行放在部署流程的独立前置 job 里(verify → migrate → deploy)。
# 单机之后这一步仍然要留:它挡的是"库里还有没跑的迁移,进程却已经在跑引用新列的代码"——
# 那种情况下重启就是把线上换成会报 Unknown column 的版本。
# 单写手这条约束因此从"靠 ROLE 门控"变成"流程里只有那一个 job 会写"。
echo "==> Verify no pending migrations (they are applied by the migrate job, before any host restarts)"
(cd backend && npm run migrate:check)

# ── 前端:哪台机器提供静态站点就在哪台发 ────────────────────────────────────────
if [ -d /var/www/paygpo ]; then
  echo "==> Frontend build & deploy"
  (cd frontend && npm ci && npm run build)
  rsync -av --delete frontend/dist/ /var/www/paygpo/
else
  echo "==> /var/www/paygpo not present on this host — skipping frontend"
fi

# ── 重启 ───────────────────────────────────────────────────────────────────────
# ecosystem.config.js 落地前后都要能用:有就 startOrReload(它带 kill_timeout / 多应用定义),
# 没有就还原来那样重启单个应用。
restart_backend() {
  echo "==> Restart backend (role=$ROLE)"
  # 角色落盘:机器重启后 pm2 resurrect 不带任何环境变量,只有这个文件能告诉 ecosystem 自己是谁。
  # 读不到时 ecosystem 按 standby 处理 —— 宁可备机不干活,也不要一台不知道自己是谁的机器起 worker。
  printf '%s\n' "$ROLE" > .deploy_role
  if [ -f backend/ecosystem.config.js ]; then
    # 只有主机需要删旧的单进程应用:它和 paygpo-api 抢 3900。
    # 备机的 ecosystem 导出的就是 paygpo-backend 本身,在这里删掉等于凭空制造一次空窗。
    if [ "$ROLE" = "primary" ]; then
      pm2 delete paygpo-backend 2>/dev/null || true
    fi
    DEPLOY_ROLE="$ROLE" pm2 startOrReload "$(pwd)/backend/ecosystem.config.js" --update-env
  else
    # 回滚跨过 ecosystem 落地那个 commit 时,拆分出来的两个应用还活着,paygpo-api 正占着 3900 ——
    # 不先删掉的话,下面起的 paygpo-backend 会 EADDRINUSE 崩溃重启;更糟的是健康检查打到的是
    # 还活着的 paygpo-api(它内存里是新代码,git reset --hard 改不到),看起来还是健康的,
    # 真正的原因(端口被自己人占了)在日志里根本看不出来。
    # || true 是必需的:正常情况下这两个应用不存在,pm2 delete 返回非零,而脚本是 set -Eeuo pipefail。
    pm2 delete paygpo-api paygpo-worker 2>/dev/null || true
    # 没有 ecosystem(比如回滚到了它落地之前的 commit):pm2 restart 对一个不存在的应用会返回非零,
    # 而脚本头部是 set -Eeuo pipefail —— 回滚会直接死在这里,连告警都打不出来。所以先看它在不在。
    if pm2 describe paygpo-backend >/dev/null 2>&1; then
      pm2 restart paygpo-backend --update-env
    else
      echo "==> paygpo-backend not registered in pm2 — starting it fresh"
      (cd backend && ROLE="$ROLE" pm2 start src/server.js --name paygpo-backend --update-env)
    fi
  fi
  pm2 save || true
}

# pm2 里 paygpo* 各应用的累计重启次数之和。观察期前后各取一次:变大 = 期间崩过。
# 用 node 解析而不是 jq:node 一定在(应用本体就是 node),jq 不一定。
pm2_restart_total() {
  pm2 jlist 2>/dev/null | node -e '
    let s = "";
    process.stdin.on("data", (d) => { s += d; }).on("end", () => {
      let apps = [];
      try { apps = JSON.parse(s); } catch (_) { apps = []; }
      const n = apps.filter((a) => String(a.name || "").startsWith("paygpo"))
                    .reduce((t, a) => t + Number((a.pm2_env || {}).restart_time || 0), 0);
      console.log(n);
    });' 2>/dev/null || echo 0
}

# 观察期:静置 → 连续采样 → 回头比 restart_time。任何一次不满足立刻失败。
observe() {
  local label="$1" base_restarts="$2" health checks=0 deadline now_ts after_restarts
  echo "==> [$label] settle ${SETTLE_S}s, then soak ${SOAK_S}s (poll ${POLL_S}s)"
  sleep "$SETTLE_S"
  deadline=$(( $(date +%s) + SOAK_S ))
  while :; do
    # 不用 `|| true`:那会把"健康检查失败"变成一个可以被忽略的东西。
    # `if !` 同样能挡住 set -e,而且失败路径是显式的。
    # 打 readiness 而不是 liveness:liveness 不碰库、永远 200,2026-09-06 那天它就是这么绿着的。
    # readiness 会真的 SELECT 1,库不通时返回 503 —— curl 默认不因 4xx/5xx 失败,所以这里同时取状态码,
    # 非 200 一律判失败。库不通时部署就该失败,这是有意的。
    if ! health="$(curl --silent --max-time 5 -w '\n%{http_code}' http://127.0.0.1:3900/api/health/ready 2>/dev/null)"; then health=""; fi
    ready_code="$(printf '%s' "$health" | tail -n1)"
    health="$(printf '%s' "$health" | sed '$d')"
    if [ "$ready_code" != "200" ]; then
      echo "!! [$label] /api/health/ready returned $ready_code: $health"; pm2 logs --lines 50 --nostream || true; return 1
    fi
    if [ -z "$health" ]; then
      echo "!! [$label] /api/health did not respond"; pm2 logs --lines 50 --nostream || true; return 1
    fi
    if ! printf '%s' "$health" | grep -Eq '"role":"('"$EXPECT_ROLE"')"'; then
      echo "!! [$label] unexpected role (expected one of: $EXPECT_ROLE): $health"; return 1
    fi
    # jobs_ok=false = 有作业没起来。这台机器会以为自己在派单/发回调,其实没有。
    if ! printf '%s' "$health" | grep -q '"jobs_ok":true'; then
      echo "!! [$label] jobs_ok is not true: $health"; pm2 logs --lines 50 --nostream || true; return 1
    fi
    # 心跳监控自己坏了也要red:health 里 workers 走 {error} 分支时 jobs_ok 仍然是 true
    # (那个取舍是对的 —— 监控不该自己变成故障源),代价是"看不见 worker 死"变成"看不见监控死",
    # 而且同样是绿的。部署这一刻 gateway_worker_heartbeats 这张表一定在,读不出来就是有问题。
    if printf '%s' "$health" | grep -q '"workers":{"error"'; then
      echo "!! [$label] worker heartbeat is unreadable (health reports workers.error): $health"; return 1
    fi
    # 备机不该起任何作业:起了就是两台同时派单、同时发回调。
    # 当前生产是单机(ROLE 恒为 primary),这条走不到;留给 T29 的测试机和以后再加的机器。
    if [ "$ROLE" != "primary" ] && ! printf '%s' "$health" | grep -q '"started":\[\]'; then
      echo "!! [$label] standby is running background jobs: $health"; return 1
    fi
    checks=$((checks + 1))
    now_ts="$(date +%s)"
    [ "$now_ts" -ge "$deadline" ] && break
    sleep "$POLL_S"
  done

  # 崩溃循环在"只查一次"的方式下是隐形的:pm2 一秒就拉起来,下一次 curl 又是 200。
  after_restarts="$(pm2_restart_total)"
  if [ "$after_restarts" -gt "$base_restarts" ]; then
    echo "!! [$label] pm2 restart count went $base_restarts → $after_restarts during the soak — the process is crash-looping"
    pm2 logs --lines 80 --nostream || true
    return 1
  fi
  echo "==> [$label] OK: $checks consecutive healthy checks, no restarts (${base_restarts})"
  echo "$health"
  return 0
}

restart_backend
# 基线取在重启**之后**:部署自己那一次 restart/reload 也会让 pm2 的 restart_time +1
# (RestartProcessId 和 Reload 两条路径都自增,restart_time 不区分人为重启和崩溃重启),
# 取在重启之前的话每次部署都会被判成崩溃循环、走进回滚分支把刚发的代码撤掉。
# pm2 delete + startOrReload 那条路径下应用是全新的、restart_time=0,取在重启之后同样正确。
BASE_RESTARTS="$(pm2_restart_total)"
echo "==> pm2 restart baseline (taken after this deploy's own restart): $BASE_RESTARTS"

# ── 观察期:通过才算这台完成;不过就回滚 ──────────────────────────────────────
if ! observe "$ROLE" "$BASE_RESTARTS"; then
  if [ -z "$PREV" ] || [ "$PREV" = "$NOW" ]; then
    echo "!! observation failed and there is no previous commit to roll back to — manual intervention required"
    exit 1
  fi
  # 观察期失败时这台机器已经在跑新代码了,exit 1 只会让 job 变红、线上还是坏的。
  # 所以先把线上恢复成上一个能用的版本,再让 job 失败(要有人知道发生过什么)。
  echo "!! [$ROLE] observation failed — rolling back to $PREV"
  git reset --hard "$PREV"
  # 回滚时无条件 npm ci:依赖可能跟着新代码变过,回滚必须是确定性的,不在这里省一步
  (cd backend && npm ci)
  restart_backend
  ROLLBACK_BASE="$(pm2_restart_total)"   # 同样取在重启之后,理由同上
  if observe "$ROLE rollback" "$ROLLBACK_BASE"; then
    echo "!! rolled back to $PREV and it is healthy — deploy still FAILED, investigate $NOW"
  else
    echo "!! ROLLBACK ALSO FAILED on $ROLE — manual intervention required"
  fi
  exit 1
fi

if [ "$ROLE" = "primary" ] && [ -d /var/www/paygpo ]; then
  echo "==> Reload nginx"
  nginx -t
  systemctl reload nginx
fi

echo "==> Deployment complete on $ROLE ($NOW)"
pm2 ls || true
