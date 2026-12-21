#!/usr/bin/env bash
#
# 把一台**曾经连着生产库、跑着生产代码**的机器,变成一台可以交给别人随便折腾的测试机(T29)。
#
#     bash scripts/test-machine-bootstrap.sh --prod-db-host <生产库地址> [--purge-credentials]
#
# 顺序是有意的,不能调换:先确认这台机器已经在**网络层**够不到生产库,再动 .env。
# 反过来做的话,中间那段时间 .env 里还是生产密码,而路又是通的。
#
# 前置(不在脚本里做,因为它们不在这台机器上):
#   1. 在安全组/防火墙里挡掉 本机 → 生产库:3306。只改 .env 不够 —— 同事把 DB_HOST 改回去就又通了
#   2. echo test > /etc/paygpo-environment
#   3. 本机装好 MariaDB 10.11(对齐生产),innodb_buffer_pool_size=512M(B 只有 1.6GB,别照抄生产的 768M)
#
# 这个脚本会做:换 .env(全新随机密钥)、建本地库、灌结构、跑迁移、灌假数据、
# 清历史痕迹、体检能推生产的凭据。
set -Eeuo pipefail

PROD_DB_HOST=""
PURGE=0
while [ $# -gt 0 ]; do
  case "$1" in
    --prod-db-host) PROD_DB_HOST="${2:-}"; shift 2 ;;
    --purge-credentials) PURGE=1; shift ;;
    *) echo "unknown argument: $1"; exit 2 ;;
  esac
done

cd "$(dirname "$0")/.."
REPO="$(pwd)"

say() { printf '\n==> %s\n' "$*"; }
die() { printf '\n!! %s\n' "$*" >&2; exit 1; }

# ── ① 环境标记 ────────────────────────────────────────────────────────────────
# 和两份 workflow 用的是同一个文件、同一套语义:读不到就拒绝,不猜。
# 这里查得比部署更狠一点:这个脚本会**删掉 .env、重建数据库**,在生产机上跑一次就是一次事故。
say "① 确认这台机器是测试机"
ENV_TAG="$(cat /etc/paygpo-environment 2>/dev/null || echo missing)"
[ "$ENV_TAG" = "test" ] || die "环境标记是 '$ENV_TAG',不是 test。这个脚本会删 .env、重建数据库 —— 拒绝在非测试机上运行。
   如果这台确实是测试机:echo test > /etc/paygpo-environment"
echo "   环境标记 OK: $ENV_TAG"

# ── ② 生产库必须在网络层就够不到 ──────────────────────────────────────────────
# 验收标准是"网络层拒绝,不是密码错误"。密码错误说明路还通着 —— 同事把密码试出来、
# 或者从 git 历史/别处翻出一份旧 .env,就又连上了。所以这里检查的是 TCP 能不能建连,
# 而不是能不能登录。
[ -n "$PROD_DB_HOST" ] || die "必须传 --prod-db-host <生产库地址>。
   不写死在仓库里是故意的:生产库地址不该出现在一个要交给别人的仓库的脚本里。"
say "② 确认 → $PROD_DB_HOST:3306 在网络层不通"
# 没有 timeout 就直接退出,不"当作不通"。
# 这道检查失败的方向必须是**保守**的:如果因为工具缺失而静默判成"不通",
# 得到的就是一份假的验收通过 —— 而这条恰恰是整个 T29 里最不能出错的一条。
command -v timeout >/dev/null 2>&1 || die "这台机器上没有 timeout(coreutils)。
   没有它就没法给 TCP 探测设上限,而"探测失败"和"路不通"会变得分不清。先装上:apt-get install -y coreutils"
set +e
timeout 6 bash -c "cat < /dev/null > /dev/tcp/$PROD_DB_HOST/3306" 2>/dev/null
probe_rc=$?
set -e
case "$probe_rc" in
  0)   die "TCP 连得上 $PROD_DB_HOST:3306 —— 路还通着,先去安全组/防火墙挡掉再回来。
   只靠 .env 里不写生产地址是不够的:同事改回去就又通了。" ;;
  124) echo "   探测超时(被防火墙丢包)—— 符合验收要求:网络层拦截,不是密码错误" ;;
  *)   echo "   连接被拒绝(rc=$probe_rc)—— 符合验收要求:没走到认证那一步" ;;
esac

# ── ③ 换掉 .env ───────────────────────────────────────────────────────────────
# 整个换掉,不是改几行。旧文件里有:生产库密码、JWT_SECRET(拿到就能伪造任意管理员/商户令牌,
# 对生产同样有效)、CREDENTIAL_VAULT_KEY(解密存储凭据)、GPO 凭据。
# 不做 .env.bak —— 备份一份就等于把生产密钥继续留在这台机器的磁盘上,那正是要消除的东西。
say "③ 生成全新的 backend/.env"
LOCAL_DB_PASS="$(openssl rand -hex 24)"
NEW_JWT="$(openssl rand -hex 32)"
NEW_JWT_ADMIN="$(openssl rand -hex 32)"
NEW_JWT_MERCHANT="$(openssl rand -hex 32)"
NEW_VAULT="$(openssl rand -hex 32)"   # CREDENTIAL_VAULT_KEY 是 32 字节 hex(AES-256)

if [ -f backend/.env ]; then
  # shred 而不是 rm:这台机器要交给别人,删除的文件块还在盘上
  shred -u backend/.env 2>/dev/null || rm -f backend/.env
  echo "   旧 .env 已抹掉(没有留备份 —— 备份就等于把生产密钥留在盘上)"
fi

cat > backend/.env <<ENVEOF
# 测试机 .env —— 由 scripts/test-machine-bootstrap.sh 生成。
# 这里**没有任何一个值**来自生产:密钥是新随机的,数据库是本机的,上游全部关掉。
NODE_ENV=production
PORT=3900
ROLE=primary

# 本机库。测试里那道"DB_HOST 必须是 localhost 否则拒绝运行"的守卫正是防止连生产的,别为了方便去掉它。
DB_HOST=127.0.0.1
DB_PORT=3306
DB_USER=paygpo_test
DB_PASSWORD=$LOCAL_DB_PASS
DB_NAME=gpo_payout_gateway

# 全新随机,和生产无关。旧的那几个拿到就能伪造对生产有效的令牌。
JWT_SECRET=$NEW_JWT
JWT_SECRET_ADMIN=$NEW_JWT_ADMIN
JWT_SECRET_MERCHANT=$NEW_JWT_MERCHANT
JWT_EXPIRES_IN=12h
CREDENTIAL_VAULT_KEY=$NEW_VAULT

# ── 上游:全部关掉或指向不存在的地址 ─────────────────────────────────────────
# 测试机不能调真实 GPO、不能对外发回调、不能碰真实钱包。
# 空值 / 127.0.0.1 的好处是:一旦有代码路径真的去调,它会**明显地失败并留下日志**,
# 而不是安静地成功 —— 安静地成功才是这台机器最危险的失败方式。
PROTOCOL_WORKER_ENABLED=false
PROTOCOL_MODE_ENABLED=false
PROTOCOL_DRY_RUN=true
GPO_API_BASE=http://127.0.0.1:9/gpo-not-configured
GPO_AGENT_URL=http://127.0.0.1:9/gpo-not-configured
GPO_MANAGEMENT_URL=
GPO_MANAGEMENT_INTERNAL_URL=
GPO_MANAGEMENT_INTERNAL_SECRET=
PAYMONGO_SECRET_KEY=
PAYMONGO_WEBHOOK_SECRET=
PAYMONGO_CALLBACK_URL=
COINS_WEB_API_KEY=
COINS_WEB_URL=
MAYA_CLIENT_ID=
MAYA_CLIENT_SECRET=
GEELARK_API_KEY=
GEELARK_BEARER_TOKEN=
BIT_CLOUD_API_KEY=
IPDEEP_API_KEY=
IPDEEP_API_SECRET=
TRONGRID_API_KEY=
USDT_MONITOR_ENABLED=false
SMS_INGEST_TOKEN=$(openssl rand -hex 16)
DEVICE_REGISTER_SECRET=$(openssl rand -hex 16)
INTERNAL_API_SECRET=$(openssl rand -hex 16)

CORS_ORIGIN=http://localhost:5173
SUPER_ADMIN_USERNAME=wayne
ENVEOF
chmod 600 backend/.env
echo "   已写入 backend/.env(600)"

# ── ④ 本地库 ─────────────────────────────────────────────────────────────────
say "④ 建本地数据库并灌结构"
mysql -uroot <<SQLEOF
CREATE DATABASE IF NOT EXISTS gpo_payout_gateway CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER IF NOT EXISTS 'paygpo_test'@'localhost' IDENTIFIED BY '$LOCAL_DB_PASS';
ALTER USER 'paygpo_test'@'localhost' IDENTIFIED BY '$LOCAL_DB_PASS';
GRANT ALL PRIVILEGES ON gpo_payout_gateway.* TO 'paygpo_test'@'localhost';
FLUSH PRIVILEGES;
SQLEOF
# 结构从 CI 基线来:migrations/ 是在一个已存在的库上逐步加出来的,从空库按文件名顺序跑不通
# (ALTER gpo_protocol_accounts 排在创建该表的迁移之前)。基线 + 增量迁移是仓库里既有的做法。
(cd backend && npm ci && npm run db:ci-baseline && npm run migrate)

say "⑤ 灌假数据"
mysql -uroot gpo_payout_gateway < "$REPO/sql/test-machine-seed.sql"
echo "   已插入 1 个 sandbox 测试商户(TESTM001)"

# ── ⑥ 清历史痕迹 ─────────────────────────────────────────────────────────────
# worker 日志里有 GPO 返回的**完整 JWT authorization token**(2026-09-06 在生产 worker 日志里
# 亲眼见过)。bash_history 里有连生产库的命令,连带密码。
say "⑥ 清掉历史痕迹"
pm2 flush >/dev/null 2>&1 || true
rm -rf ~/.pm2/logs/* 2>/dev/null || true
rm -rf "$REPO/backend/logs/"* 2>/dev/null || true
for h in /root/.bash_history /root/.mysql_history /root/.node_repl_history; do
  [ -f "$h" ] && { shred -u "$h" 2>/dev/null || rm -f "$h"; }
done
history -c 2>/dev/null || true
echo "   pm2 日志、backend/logs、bash/mysql/node 历史已清"

# ── ⑦ 体检:这台机器还能不能推生产 ───────────────────────────────────────────
# 只报告、默认不删:误删一把 SSH 私钥可能把人锁在门外,而这台机器的处置是运维决定,不是脚本决定。
# 确认过之后加 --purge-credentials 再跑一次。
say "⑦ 体检:还有没有能碰生产的凭据"
found=0
check() { # <描述> <路径>
  if [ -e "$2" ]; then
    echo "   [有] $1: $2"
    found=1
    if [ "$PURGE" = "1" ]; then
      shred -u "$2" 2>/dev/null || rm -rf "$2"
      echo "        → 已删除"
    fi
  fi
}
for k in /root/.ssh/id_rsa /root/.ssh/id_ed25519 /root/.ssh/deploy_key; do check "SSH 私钥" "$k"; done
check "gh 登录态"    /root/.config/gh/hosts.yml
check "阿里云 AK"    /root/.aliyun/config.json
check "aws 凭据"     /root/.aws/credentials
if [ -d "$REPO/.git" ] && git -C "$REPO" remote -v | grep -q 'git@'; then
  echo "   [注意] git remote 走的是 SSH:$(git -C "$REPO" remote get-url origin)"
  echo "          有可用私钥时这台机器就能 push。上面的 SSH 私钥项要清干净。"
  found=1
fi
[ "$found" = "0" ] && echo "   没发现能推生产的凭据"
[ "$found" = "1" ] && [ "$PURGE" = "0" ] && echo "
   ⚠️ 上面这些确认过之后,加 --purge-credentials 再跑一次把它们删掉。"

say "完成。接下来自己确认两条:"
cat <<'NEXT'
   1) 连生产库必须是**网络层**失败,不是密码错误:
        timeout 6 bash -c "cat < /dev/null > /dev/tcp/<生产库地址>/3306"; echo "exit=$?"
      exit 非 0(超时/拒绝)= 对。能连上再报密码错 = 路还通着,回去改安全组。
   2) 起进程之后 /api/health 的 role 应该是 api(和生产同构的两进程):
        printf 'primary\n' > .deploy_role
        DEPLOY_ROLE=primary pm2 startOrReload "$(pwd)/backend/ecosystem.config.js" --update-env
        curl -s localhost:3900/api/health
NEXT
