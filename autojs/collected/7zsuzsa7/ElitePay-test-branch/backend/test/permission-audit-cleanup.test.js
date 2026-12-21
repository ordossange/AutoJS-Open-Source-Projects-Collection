'use strict';

/**
 * 回归测试 · P2-⑧ 权限审计表清理作业:超过保留期(30 天)的行被删,新行保留。
 * 需要本地数据库;临时行 username 以 audittest_ 开头,用完即删。
 * 对照组:把 cleanupOnce 里的 DELETE 去掉 → 变红。
 */
require('dotenv').config();
require('./helpers/testDb').claimSync(__filename);   // 每个测试文件一个独立库(见 helpers/testDb.js)
const test = require('node:test');
const assert = require('node:assert/strict');

const DB_HOST = process.env.DB_HOST || '127.0.0.1';
if (!['localhost', '127.0.0.1', '::1'].includes(DB_HOST) && process.env.ALLOW_DESTRUCTIVE_DB_TEST !== '1') {
  throw new Error(`Refusing to run against non-local DB host ${DB_HOST}`);
}
const pool = require('../src/config/db');
const job = require('../src/jobs/permissionAuditCleanup');

const count = async () => Number((await pool.execute(`SELECT COUNT(*) n FROM gateway_admin_permission_audit WHERE username LIKE 'audittest_%'`))[0][0].n);

test.before(async () => { await pool.execute(`DELETE FROM gateway_admin_permission_audit WHERE username LIKE 'audittest_%'`); });
test.after(async () => { await pool.execute(`DELETE FROM gateway_admin_permission_audit WHERE username LIKE 'audittest_%'`); await pool.end(); });

test('超过 30 天的审计行被清理,30 天内的保留', async () => {
  const ins = (username, daysAgo) => pool.execute(
    `INSERT INTO gateway_admin_permission_audit (admin_user_id, username, method, path, code, kind, mode, allowed, created_at)
     VALUES (NULL, ?, 'GET', '/x', 'menu.dashboard', 'read', 'observe', 1, DATE_SUB(NOW(), INTERVAL ? DAY))`, [username, daysAgo]);
  await ins('audittest_old1', 40); await ins('audittest_old2', 31); await ins('audittest_new', 1);
  assert.equal(await count(), 3, 'sanity');
  const deleted = await job.cleanupOnce();
  assert.ok(deleted >= 2, `expected to delete the 2 old rows (got ${deleted})`);
  const [rows] = await pool.execute(`SELECT username FROM gateway_admin_permission_audit WHERE username LIKE 'audittest_%'`);
  assert.deepEqual(rows.map((r) => r.username), ['audittest_new'], 'only the recent row survives');
  assert.equal(job.KEEP_DAYS, 30);
});

test('ROLE=standby:清理作业必须出现在 skipped 清单里(受 ROLE 控制,不是表外的裸 .start())', async (t) => {
  // 合并 #13 的 JOBS 表时,如果把这个作业留成别处的裸 require(...).start(),
  // 它就不受 ROLE 控制 —— ROLE=standby 的副机也会跑它,#13 的隔离被绕过,而且不会有任何报错。
  const { spawn } = require('node:child_process');
  const path = require('node:path');
  const net = require('node:net');
  const port = await new Promise((res, rej) => {
    const srv = net.createServer();
    srv.listen(0, '127.0.0.1', () => { const p = srv.address().port; srv.close(() => res(p)); });
    srv.on('error', rej);
  });
  const child = spawn(process.execPath, [path.join(__dirname, '..', 'src', 'server.js')], {
    cwd: path.join(__dirname, '..'),
    env: { ...process.env, ROLE: 'standby', PORT: String(port), PAYMONGO_SECRET_KEY: '', COINS_WEB_API_KEY: '' },
    stdio: ['ignore', 'pipe', 'pipe'],
  });
  t.after(() => { try { child.kill('SIGKILL'); } catch (_) {} });
  let out = '';
  child.stdout.on('data', (d) => { out += d; });
  child.stderr.on('data', (d) => { out += d; });
  await new Promise((resolve, reject) => {
    const t0 = Date.now();
    const iv = setInterval(() => {
      if (/HTTP only — skipped/.test(out)) { clearInterval(iv); resolve(); }
      else if (child.exitCode !== null) { clearInterval(iv); reject(new Error(`exited ${child.exitCode}:\n${out.slice(-800)}`)); }
      else if (Date.now() - t0 > 30000) { clearInterval(iv); reject(new Error(`timeout:\n${out.slice(-800)}`)); }
    }, 80);
  });
  assert.match(out, /HTTP only — skipped[^\n]*permissionAuditCleanup/,
    'the cleanup job must be listed among the skipped jobs on a standby node');
  assert.doesNotMatch(out, /\[permissionAuditCleanup\] scheduler started/,
    'a standby node must not actually start it');
});

test('状态不说谎:没启动是 stopped,跑完一轮回到 scheduled、running=false', async () => {
  // 原来 start() 把 running 置 true 之后再没置回去,getStatus() 永远报 'running' ——
  // 既看不出它有没有被启动过,也看不出它是不是卡在某一轮里。
  const fresh = job.getStatus();
  assert.equal(fresh.status, 'stopped', 'a job that was never started must not report itself as running');
  assert.equal(fresh.running, false);

  await job.cleanupOnce();
  const after = job.getStatus();
  assert.equal(after.running, false, 'running must go back to false when the sweep finishes');
  assert.ok(after.lastRunAt, 'lastRunAt must be recorded');
});
