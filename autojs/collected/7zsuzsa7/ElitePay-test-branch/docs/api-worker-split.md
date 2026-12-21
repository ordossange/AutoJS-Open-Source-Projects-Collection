# API / worker 进程拆分

## 为什么

2026-09-05 17:25–17:39 服务对外不可用 14 分钟。同一个 Node 进程里:

- 对外 API(PGPay 递单、后台登录)要毫秒级响应
- GPO 协议 worker(出款、同步)单次调用可能挂 55 秒

上游一抽风,API 跟着一起死。拆成两个 pm2 应用后,worker 挂死只影响 worker。

## 进程

| pm2 应用 | ROLE | 干什么 | 不干什么 |
|---|---|---|---|
| `paygpo-api` | `api` | 监听 3900,处理全部 HTTP | 不跑任何 job/worker,不跑迁移、不播种权限 |
| `paygpo-worker` | `worker` | 协议 worker、全部定时作业、数据库迁移、权限播种 | 不监听端口 |

`ROLE` 由 `backend/ecosystem.config.js` 注入,`.env` 不用设。单机开发不设 ROLE = `primary`(两者都跑,和以前一样)。

## 两台机器分别跑什么

| 机器 | 部署角色 | pm2 应用 | ROLE | 干什么 |
|---|---|---|---|---|
| A(主) | `primary` | `paygpo-worker` | `worker` | worker + 全部作业 + 迁移 + 权限播种,**不监听端口** |
| A(主) | `primary` | `paygpo-api` | `api` | 只处理 HTTP,不加载任何作业 |
| B(备) | `standby` | `paygpo-backend` | `standby` | 只处理 HTTP,**不跑任何作业** |

**拆分只对主机成立。** 备机不能跑作业:两台同时派单、同时发回调、并发跑迁移,正是 #13 那套 ROLE 机制要防的事。

角色怎么决定(`backend/ecosystem.config.js`,优先级从高到低):

1. `DEPLOY_ROLE` —— 部署脚本注入(`scripts/deploy-remote.sh` 里 `DEPLOY_ROLE="$ROLE" pm2 startOrReload`)
2. `<repo>/.deploy_role` —— 部署时落盘。**机器重启后 `pm2 resurrect` 不带任何环境变量**,只有这个文件能告诉它自己是谁
3. 都读不到 → **`standby`**

第 3 条的方向是有意的:读不到角色时按备机处理。宁可备机不干活(A 还在跑,业务不停),也不要一台不知道自己是谁的机器起 worker 去抢线上出款任务。

## 部署

`deploy-paygpo.yml` 里:

```
pm2 delete paygpo-backend 2>/dev/null || true      # 旧单进程应用和 paygpo-api 抢端口,首次切换删一次
pm2 startOrReload /root/paygpo/backend/ecosystem.config.js --update-env
pm2 save
```

首次切换会有几秒 3900 端口无人监听(旧进程删掉到 api 起来之间),之后每次部署 `startOrReload` 各自重启。

## 注意

- 迁移只在 worker 跑,但 **api 不会先于迁移开始服务**,两道保障:
  1. 部署脚本在 `pm2 startOrReload` **之前**就跑过 `npm run migrate`(`set -Eeuo pipefail`,迁移失败即中止部署,进程不会被重启);
  2. `ecosystem.config.js` 里 worker 排在 api 前面 —— 机器重启后的 `pm2 resurrect`、或有人手工 `pm2 restart all` 时,顺序是唯一的保障。
- worker 启动时仍然会跑一次迁移(此时通常已无待执行项)。**故意保留**:它是走非部署路径上线时(手工 git pull + pm2 restart)的兜底,而"只有一个写手"这条约束靠的是 `role.runsMigrations` 只对 worker 为真,不是靠时机。
- 后台里由人触发的 GPO 调用(刷新余额、手动 Cash Out、登录)仍在 api 进程执行,它们受 GPO 请求并发上限和超时约束(P0-③),但不是零风险;下一步可以把这些改成投递给 worker 执行。
- 优雅停机(P0-②)对 worker 尤其重要:`kill_timeout` 设为 150s —— drain 上限 90s + HTTP 关闭 15s = 105s,余量 45 秒。

## 验证

`backend/test/api-worker-split.test.js`:起 api + worker 两个进程,把 worker 用 SIGSTOP 完全冻住,api 的 `/api/health` 与 `/api/v1/payout/create` 必须照常响应;对照组把两者合回一个 `primary` 进程冻住,请求必须超时。


## 部署失败后的中间态(B5)

观察期失败时,脚本只回滚**当前这台**。所以 A 回滚之后,现场是三者不一致的:

```
B    新代码(deploy_standby 已经跑完并通过观察期)
A    旧代码(观察期失败,已回滚到 .deploy_prev_sha 记的那个 commit)
库   新结构(migrate job 在两台之前就跑过了,而且不回滚)
```

**这个状态不会自动收敛,必须人工处理。** 脚本最后那句 `deploy still FAILED, investigate <sha>` 就是在说这件事。

为什么迁移不跟着回滚:回滚 DDL 比前滚危险得多(删列会丢数据、而且没有"回滚脚本"这个东西),
所以纪律是**迁移只增不减** —— 旧代码必须能在新结构上继续跑。这条同时也是灰度发布(T14)的硬前提。

处理顺序建议:

1. 先看 A 回滚后是不是健康的(job 日志里那一轮 `[primary rollback]` 观察期)。是,则线上已经可用。
2. 决定是把 B 也回滚(两台一致到旧版本),还是修好问题重新部署(两台一致到新版本)。
   **不要停在"B 新 A 旧"** —— nginx 分流一旦启用,那就是代收走新版、代付走旧版。
3. 回滚 B:在 B 上 `cd /root/paygpo && git reset --hard <旧 SHA> && cd backend && npm ci && pm2 startOrReload ecosystem.config.js --update-env`。
