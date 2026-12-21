'use strict';

/**
 * 进程角色(ROLE)——多台应用机共用一个数据库时,决定这台进程"干哪些活"。
 *
 *   primary(默认)  HTTP + 全部后台作业 + 数据库迁移 + 权限播种。单机部署 = 现状,ROLE 不设即此。
 *   standby         只跑 HTTP。不跑作业、不跑迁移、不跑播种。
 *                   后台作业是定时器驱动的,与 HTTP 流量无关:nginx 把请求都导给 A 也拦不住 B 自己扫库、派单、
 *                   发回调(retryPayoutCallbacks 跑两份 = 商户可能收到两次回调);两台同时启动还会并发 DDL /
 *                   并发权限播种(已经撞过一次死锁)。所以副机必须显式声明只做 HTTP。
 *   api             同 standby(语义上用于 API/worker 进程拆分:只处理 HTTP,不加载任何 worker/job)。
 *   worker          只跑作业 + 迁移 + 播种,不监听端口。
 *
 * 非法值直接拒绝启动:宁可起不来,也不要一台以为自己是 standby 的机器悄悄跑了作业。
 */
const VALID = ['primary', 'standby', 'api', 'worker'];
const raw = String(process.env.ROLE || 'primary').trim().toLowerCase();
if (!VALID.includes(raw)) {
  throw new Error(`[role] invalid ROLE="${process.env.ROLE}" — expected one of ${VALID.join(' | ')}`);
}

const ROLE = raw;
const runsHttp       = ROLE === 'primary' || ROLE === 'standby' || ROLE === 'api';
const runsJobs       = ROLE === 'primary' || ROLE === 'worker';
const runsMigrations = runsJobs;   // 迁移/播种只能有一个写手:跟作业绑在同一台
const isDefault      = !process.env.ROLE;

module.exports = { ROLE, VALID, runsHttp, runsJobs, runsMigrations, isDefault };
