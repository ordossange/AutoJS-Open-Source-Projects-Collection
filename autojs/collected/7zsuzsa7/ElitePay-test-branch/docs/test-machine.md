# 测试机(T29)

一台可以随便停库、随便部署坏代码、随便重启的机器 —— 现在最缺的就是这个。

2026-09-06 一天之内,风险几乎全部出现在**部署链路**上:某个改动会让备机跑成第二个 worker(两台同时派单、同时发回调)、部署卡在迁移导致 `main` 有代码而线上没有持续一小时、回滚会留下孤儿进程抢占 3900。**这些本地一条都测不出来** —— 本地没有 pm2、没有部署脚本、没有 nginx、没有观察期。

这台机器**会交给同事使用、让他折腾学习**,所以安全要求比普通测试机高一档:下面第 0 步做完之前,不要给任何人 shell。

---

## 它现在是什么

一台跑着**生产代码、连着生产库**的机器。它的 `backend/.env` 里有:

- 生产库的地址和密码
- `JWT_SECRET` —— 拿到就能伪造任意管理员/商户的登录令牌,**对生产同样有效**
- `CREDENTIAL_VAULT_KEY` —— 解密存储凭据用,泄漏 = 所有加密存的东西一起泄漏
- GPO 协议账号凭据、商户回调密钥

pm2 的 worker 日志里还有 GPO 返回的**完整 JWT authorization token**(2026-09-06 在生产 worker 日志里亲眼见过)。

**所以顺序不能反:先清干净,再给 shell。**

---

## 第 0 步:三件必须在控制台/机器上手做的事

脚本做不了这三件,因为它们不在这台机器的文件系统里。

### ① 在安全组/防火墙里挡掉 本机 → 生产库:3306

**只改 `.env` 不够** —— 同事把 `DB_HOST` 改回去就又通了。要让它**在网络上就不可能**。

验收标准是**网络层拒绝,不是密码错误**。密码错误说明路还通着:密码试出来、或者从别处翻出一份旧 `.env`,就又连上了。

### ② 打环境标记

```bash
echo test > /etc/paygpo-environment
```

这个文件是两份部署 workflow 和下面那个脚本共同的判据:测试那份要求它是 `test`,生产那份要求它是 `production`,**读不到时两边都拒绝**。放在 `/etc/` 而不是仓库里,是因为 `git reset --hard` 冲不掉它。

### ③ 装本地 MariaDB 10.11(对齐生产)

`innodb_buffer_pool_size` 按 **512MB** 配。别照抄生产的 768MB —— 这台只有 1.6GB。

---

## 第 1 步:跑 bootstrap

```bash
bash scripts/test-machine-bootstrap.sh --prod-db-host <生产库地址>
```

生产库地址是参数、不写死在仓库里:它不该出现在一个要交给别人的仓库的脚本里。

脚本会按顺序做:

1. **确认环境标记是 `test`**,否则拒绝运行(它会删 `.env`、重建数据库,在生产机上跑一次就是一次事故)
2. **确认到生产库的 TCP 连不上**。连得上就停下来让你先去改安全组 —— 这一步在动 `.env` 之前,因为反过来做的话,中间那段时间 `.env` 里还是生产密码而路又是通的
3. **整个换掉 `.env`**,全新随机的 `JWT_SECRET` / `JWT_SECRET_ADMIN` / `JWT_SECRET_MERCHANT` / `CREDENTIAL_VAULT_KEY`,本地库新密码,GPO 指向 `127.0.0.1:9`,PayMongo / Coins / Maya / Geelark / 代理商 / TronGrid 全部留空。**不留 `.env.bak`** —— 备份一份就等于把生产密钥继续留在这台机器的盘上
4. 建本地库、灌 CI 基线结构、跑增量迁移
5. 灌假数据(一个 `environment='sandbox'` 的测试商户,回调指向本地黑洞)
6. 清 pm2 日志、`backend/logs/`、`~/.bash_history`、`~/.mysql_history`
7. **体检**:列出这台机器上还有哪些能推生产的凭据(SSH 私钥、`gh` 登录态、阿里云/AWS AK、SSH 形式的 git remote)。默认只报告不删 —— 误删一把私钥可能把人锁在门外。确认过之后加 `--purge-credentials` 再跑一次

上游全部指向不存在的地址而不是"假装成功",是有意的:一旦有代码路径真的去调,它会**明显地失败并留下日志**。安静地成功才是这台机器最危险的失败方式。

---

## 第 2 步:自己确认两条

```bash
# ① 连生产库必须是网络层失败,不是密码错误
timeout 6 bash -c "cat < /dev/null > /dev/tcp/<生产库地址>/3306"; echo "exit=$?"
```

`exit` 是 124(超时)或非 0(拒绝)= 对。**能连上再报密码错 = 路还通着**,回去改安全组。

```bash
# ② 起进程,确认是和生产同构的两进程
printf 'primary\n' > .deploy_role
DEPLOY_ROLE=primary pm2 startOrReload "$(pwd)/backend/ecosystem.config.js" --update-env
curl -s localhost:3900/api/health
```

`role` 应该是 `api`(对外那个进程),`pm2 ls` 里应该有 `paygpo-worker` 和 `paygpo-api` 两个。

---

## 第 3 步:接上部署

配四个 secret:`DEPLOY_HOST_TEST` / `DEPLOY_USER_TEST` / `DEPLOY_PORT_TEST` / `DEPLOY_SSH_KEY_TEST`(SSH key 建议单独一把),建 `test` 分支,推一个 commit。

`.github/workflows/deploy-test.yml` 只由 `push: [test]` 和手动触发驱动,并发组和生产分开,**没有**观察期自动回滚 —— 测试机的目的就是让它坏,坏了要能停在坏的状态上看日志。

---

## 安全边界(这一节比功能本身重要)

1. **不碰生产库、不对外发回调、不调真实 GPO。** 三条分别由:网络层拦截、种子数据里 `notify_url` 指向 `127.0.0.1:9`、`.env` 里 GPO 指向不存在的地址 + `PROTOCOL_DRY_RUN=true` 保证
2. **业务数据一律 `environment='sandbox'`。** `taskOperations.routes.js` 的 `router.param('id')` 会拒绝对 sandbox 单执行真实操作 —— 这是最后一道"别真的把钱发出去"的闸门
3. **不许出现在任何生产监控/告警里。** 否则它一红就分不清是不是真事故
4. **测试里那道「`DB_HOST` 必须是 localhost,否则拒绝运行」的守卫不要删。** 它防的就是有人图方便把测试指到真库上

---

## 顺带:T27 的那条验收可以在这里真跑

T27(连接层韧性)最重要的一条是「**停库 → 起库 → 不重启进程,60 秒内自动恢复**」。这个动作在生产上做太危险,在开发机上做又不像真实环境。在这台机器上:

```bash
systemctl stop mariadb
curl -s -o /dev/null -w '%{http_code} %{time_total}s\n' localhost:3900/api/health        # liveness,应当仍是 200
curl -s -o /dev/null -w '%{http_code}\n' localhost:3900/api/health/ready                 # readiness,应当变 503
systemctl start mariadb
# 不重启任何进程,等 60 秒
curl -s -o /dev/null -w '%{http_code}\n' localhost:3900/api/health/ready                 # 应当回到 200
```

输出可以直接作为 T27 的证据 —— 比在开发机上模拟真实得多。
