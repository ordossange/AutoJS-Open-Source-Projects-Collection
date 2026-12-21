'use strict';

/**
 * 只检查有没有待执行的迁移,不执行任何一条。退出码 1 = 还有待执行的。
 *
 * 为什么需要它:迁移现在由部署流程里一个独立的前置 job 统一跑(在任何一台拿到新代码之前),
 * 所以每台机器在重启之前只需要**确认**库已经是新结构 —— 如果这里报还有待执行的,
 * 说明前置 job 没跑或跑挂了,那就不能把新代码起起来。
 * "只有一个写手"这条约束因此从"靠 ROLE 门控"变成"靠流程里只有一个 job 会写"。
 */
require('dotenv').config();
const fs = require('fs');
const path = require('path');
const pool = require('../src/config/db');

(async () => {
  const dir = path.join(__dirname, '..', 'src', 'migrations');
  const files = fs.readdirSync(dir).filter((f) => f.endsWith('.sql')).sort();
  let done = [];
  try {
    const [rows] = await pool.query('SELECT filename FROM schema_migrations');
    done = rows.map((r) => r.filename);
  } catch (e) {
    console.error(`[migrations] cannot read schema_migrations: ${e.message}`);
    await pool.end().catch(() => {});
    process.exit(1);
  }
  const pending = files.filter((f) => !done.includes(f));

  // 反向检查:库里记着执行过、但仓库里已经没有这个文件名的。
  // 2026-09-06 实测生产有 122 条记录、仓库 121 个文件,多出来的是一次**改名**:
  //   20260615_backfill_payout_gpo_orderno.sql → 20260615z_...(内容 0 行变化)
  // 运行器按 filename 记录已执行,改名之后它看见的是"新文件",于是同一个 backfill 在生产上跑了第二遍。
  // 这个脚本正是拿文件名去比对,所以再有人改名就会被判成"有待执行的迁移"→ migrate job 重跑 →
  // 生产上再跑一遍。列出来让人看见:要么是改名(不允许),要么是有人跑过仓库外的 .sql。
  // 不 fail:它本身不阻止本次部署,而且历史上已经有一条(那次 backfill 恰好可重入)。
  const orphans = done.filter((f) => !files.includes(f));
  if (orphans.length) {
    console.warn(`[migrations] WARNING: ${orphans.length} recorded migration(s) have no file in the repo: ${orphans.join(', ')}`);
    console.warn('[migrations] that means either a migration file was renamed (never do that — it re-runs on production)');
    console.warn('[migrations] or someone applied a .sql that is not in the repo. Check before the next deploy.');
  }

  await pool.end().catch(() => {});
  if (pending.length) {
    console.error(`[migrations] ${pending.length} pending migration(s) — the migrate job must run first: ${pending.join(', ')}`);
    process.exit(1);
  }
  console.log(`[migrations] up to date (${files.length} applied${orphans.length ? `, ${orphans.length} orphaned record(s) — see warning above` : ''})`);
})().catch((e) => { console.error('[migrations]', e.message); process.exit(1); });
