'use strict';

/**
 * pm2 应用定义。**同一份文件描述两台机器的进程模型**,由部署角色决定导出哪一组 apps:
 *
 *   主机 A(primary)  paygpo-worker  ROLE=worker  只跑 worker + 全部作业 + 迁移 + 权限播种,不监听端口
 *                     paygpo-api     ROLE=api     只处理 HTTP(PGPay 递单、后台登录),不加载任何 job
 *   备机 B(standby)  paygpo-backend ROLE=standby 只处理 HTTP,不跑任何作业
 *
 * 为什么要按角色分:2026-09-05 事故——GPO 协议 worker 单次调用挂 55s,把同一进程里的对外 API
 * 一起拖死。拆开后上游抽风只影响 worker。但**拆分只对主机成立**:备机不该跑任何作业,
 * 否则两台同时派单、同时发回调、并发跑迁移(#13 整套 ROLE 机制就是为了这个)。
 *
 * 角色从哪来(优先级从高到低):
 *   1. DEPLOY_ROLE —— 部署脚本注入(scripts/deploy-remote.sh)
 *   2. <repo>/.deploy_role —— 部署时落盘的那个文件。机器重启后 pm2 resurrect 不带任何环境变量,
 *      只有这个文件能告诉它自己是谁
 *   3. 都读不到 → **standby**。默认值必须是安全的那一侧:宁可备机不干活(A 还在跑,业务不停),
 *      也不要一台不知道自己是谁的机器偷偷起 worker 去抢线上出款任务。
 */
const fs = require('fs');
const path = require('path');

function deployRole() {
  const fromEnv = String(process.env.DEPLOY_ROLE || '').trim().toLowerCase();
  if (fromEnv) return fromEnv;
  try {
    const fromFile = fs.readFileSync(path.join(__dirname, '..', '.deploy_role'), 'utf8').trim().toLowerCase();
    if (fromFile) return fromFile;
  } catch (_) { /* 文件不在:按下面的安全默认处理 */ }
  return 'standby';
}

const shared = {
  cwd: __dirname,
  script: 'src/server.js',
  exec_mode: 'fork',
  instances: 1,
  autorestart: true,
  max_memory_restart: '1G',
  time: true,
  // 150s 而不是 120s:#14 的 drain 上限是 90s、HTTP 关闭上限 15s,合计 105s;
  // 120s 只剩 15 秒余量,一次慢一点的在途出款就会被 SIGKILL 打断。
  kill_timeout: 150000,
  listen_timeout: 30000,
};

// 主机上顺序有意义:pm2 按数组顺序启动,worker 必须排在 api 前面。
// 迁移只在 worker 跑(role.runsMigrations = runsJobs),api 排在前面就会出现
// "api 已经在对外服务、worker 还没跑完迁移"的窗口 —— 新代码引用新列的查询会打到还没加列的表上。
// 正常部署路径上这个窗口不存在(deploy 脚本在起进程之前已经显式跑过迁移),
// 但机器重启后的 pm2 resurrect、以及有人手工 pm2 restart all 时,顺序就是唯一的保障。
const PRIMARY_APPS = [
  { ...shared, name: 'paygpo-worker', env: { ROLE: 'worker' } },
  { ...shared, name: 'paygpo-api',    env: { ROLE: 'api' } },
];

// 备机保持单进程、沿用 paygpo-backend 这个名字:B 上现在跑的就是它,
// 换名字等于多一次删了再建的空窗,而 B 什么都不干,拆开没有收益。
const STANDBY_APPS = [
  { ...shared, name: 'paygpo-backend', env: { ROLE: 'standby' } },
];

const role = deployRole();
module.exports = {
  apps: role === 'primary' ? PRIMARY_APPS : STANDBY_APPS,
  // 导出给测试和排查用:pm2 忽略未知字段
  deployRole: role,
};
