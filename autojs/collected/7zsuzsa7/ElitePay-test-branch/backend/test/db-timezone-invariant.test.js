'use strict';

/**
 * 回归测试 · 数据库服务端必须和驱动同时区(2026-09-07)。
 *
 * src/config/db.js 给 mysql2 写死了 `timezone: '+08:00'` —— 那只是**读**的规则:
 * "服务端返回的 DATETIME 按 +08 解释"。它不会让服务端**用** +08 去产出时间。
 * 两边不一致时,读出来的每个时间都偏,而且**静默地**偏,一行报错都没有。
 *
 * 修法是 db.js 里那个 pool.on('connection'):每条连接一建立就 SET SESSION
 * time_zone='+08:00',让"怎么解释"和"怎么产出"永远是同一个时区。
 *
 * 这条测试守的就是那个修法。它没了会怎样(一天之内出现过三个面):
 *
 *   gpoProtocol.cachedSession      会话一建好就被判成 8 小时前过期 → 无限重登
 *                                  (这正是 09-07 那 1878 次 100005 的形状)
 *   deposit.inConfirmWindow        出款确认窗口永远算已关闭 → 防同卡双请求双扣的闸门失效
 *   checkout.reviewSecondsLeft     取消复核页的倒计时永远是 0
 *
 * 前两个都是**动钱**的判断,而它们失效时一行报错都没有。
 *
 * 对照组(已在测试机 B 上实跑):把库的 time_zone 设成 '+00:00',
 *   保留 pool.on('connection') → 本条仍绿(说明钉死起作用了)
 *   删掉 pool.on('connection') → 本条立刻红,报"差了 8.00 小时"
 * 也就是说:删掉修复就变红,这条测试不是装饰。
 */

require('dotenv').config();
require('./helpers/testDb').claimSync(__filename);
const test = require('node:test');
const assert = require('node:assert/strict');
const db = require('../src/config/db');

test.after(async () => { await db.end(); });

test('库的 NOW() 和 Node 的 Date.now() 必须是同一个时钟(差值 < 5 秒)', async () => {
  const [[row]] = await db.execute(
    'SELECT NOW() AS now_dt, @@session.time_zone AS stz, @@system_time_zone AS systz');

  // 关键就是这一步:驱动怎么把 DATETIME 变成 JS Date。偏 8 小时就在这里发生。
  const fromDb = new Date(row.now_dt).getTime();
  const skewMs = Math.abs(Date.now() - fromDb);

  assert.ok(skewMs < 5000,
    `库和进程差了 ${(skewMs / 3600000).toFixed(2)} 小时。`
    + `session.time_zone=${row.stz} system_time_zone=${row.systz};`
    + ` db.js 的 pool.on('connection') 应该已经把会话时区钉成 +08:00 了;`
    + ' 差这么多说明那段没生效,或者被删了。');
});

test('任何刚写进去的时间,读回来的"年龄"都必须接近 0', async () => {
  // 这是上面那条的应用形状:全系统的会话年龄 / 确认窗口 / 倒计时都长这样。
  await db.execute(
    `CREATE TEMPORARY TABLE tz_probe (id INT PRIMARY KEY, at DATETIME NOT NULL)`);
  await db.execute(`INSERT INTO tz_probe (id, at) VALUES (1, NOW())`);
  const [[row]] = await db.execute(`SELECT at FROM tz_probe WHERE id=1`);

  const ageMs = Date.now() - new Date(row.at).getTime();
  assert.ok(Math.abs(ageMs) < 5000,
    `刚写进去的时间读回来是 ${(ageMs / 3600000).toFixed(2)} 小时前。`
    + ' 只要这个数不是 ~0,会话就永远是死的、确认窗口就永远是关的。');
});
