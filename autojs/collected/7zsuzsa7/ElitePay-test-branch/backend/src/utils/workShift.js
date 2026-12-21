'use strict';

/**
 * 协议账号工作班次(马尼拉时间 UTC+8,三段:0-8 / 8-16 / 16-24)。
 * gpo_protocol_accounts.work_shifts 为 CSV(如 '0-8,16-24');每账号最多 2 段(不允许
 * 24 小时运营);NULL/空 = 未配置 → 默认跑 8-24 两段。
 * 班次只约束自动分配(代付派单 + 代收分配),手动操作不受限。
 */

const DEFAULT_SHIFTS = '8-16,16-24';   // 未配置账号的默认班次(8-24 两段)
const DEFAULT_DAYS = '1,2,3,4,5,6';    // 未配置账号的默认工作日(休周日;每周必须至少休一天)

const SHIFT_KEYS = ['0-8', '8-16', '16-24'];

/** 当前马尼拉时段 key。 */
function currentShift(now = Date.now()) {
  const h = new Date(now + 8 * 3600 * 1000).getUTCHours();
  return h < 8 ? '0-8' : h < 16 ? '8-16' : '16-24';
}

// 纯 SQL 版当前时段(UTC_TIMESTAMP 不依赖会话时区;数值偏移写法,MariaDB 无 tz 表也能跑)
const CURRENT_SHIFT_SQL = `CASE
  WHEN HOUR(CONVERT_TZ(UTC_TIMESTAMP(), '+00:00', '+08:00')) < 8 THEN '0-8'
  WHEN HOUR(CONVERT_TZ(UTC_TIMESTAMP(), '+00:00', '+08:00')) < 16 THEN '8-16'
  ELSE '16-24' END`;

// 当前马尼拉星期(周一=1..周日=7)。WEEKDAY() 周一=0。
const CURRENT_DAY_SQL = `(WEEKDAY(CONVERT_TZ(UTC_TIMESTAMP(), '+00:00', '+08:00')) + 1)`;

/** 当前马尼拉星期 key(1-7)。 */
function currentDay(now = Date.now()) {
  return ((new Date(now + 8 * 3600 * 1000).getUTCDay() + 6) % 7) + 1;
}

/** WHERE 片段:当前时段在班次内(未配置默认 16-24) 且 今天是工作日(未配置默认每天)。
 *  无绑定参数,可直接拼接。 */
function shiftFilterSql(alias = 'pa') {
  return `(FIND_IN_SET(${CURRENT_SHIFT_SQL}, COALESCE(NULLIF(${alias}.work_shifts, ''), '${DEFAULT_SHIFTS}'))
    AND FIND_IN_SET(${CURRENT_DAY_SQL}, COALESCE(NULLIF(${alias}.work_days, ''), '${DEFAULT_DAYS}')))`;
}

/**
 * 规范化输入(数组或 CSV 字符串)→ 排好序的 CSV 或 null。
 * 非法 key 或超过 2 段抛错("不能 24 小时运营")。
 */
function normalizeShifts(input) {
  if (input == null || input === '') return null;
  const arr = Array.isArray(input) ? input : String(input).split(',');
  const set = [...new Set(arr.map(s => String(s).trim()).filter(Boolean))];
  if (!set.length) return null;
  for (const k of set) {
    if (!SHIFT_KEYS.includes(k)) throw new Error(`invalid work shift: ${k}`);
  }
  if (set.length > 2) throw new Error('work_shifts: at most 2 shifts per account (no 24h operation)');
  return SHIFT_KEYS.filter(k => set.includes(k)).join(',');
}

/**
 * 规范化工作日输入(数组或 CSV,1-7)→ 排序 CSV 或 null(= 默认休周日)。
 * 每周必须至少休息一天:选满 7 天直接拒绝。
 */
function normalizeDays(input) {
  if (input == null || input === '') return null;
  const arr = Array.isArray(input) ? input : String(input).split(',');
  const set = [...new Set(arr.map(s => Number(String(s).trim())).filter(Boolean))];
  if (!set.length) return null;
  for (const d of set) {
    if (!Number.isInteger(d) || d < 1 || d > 7) throw new Error(`invalid work day: ${d}`);
  }
  if (set.length >= 7) throw new Error('work_days: at least 1 rest day per week (cannot work all 7 days)');
  return set.sort((a, b) => a - b).join(',');
}

module.exports = { SHIFT_KEYS, DEFAULT_SHIFTS, DEFAULT_DAYS, currentShift, currentDay, shiftFilterSql, normalizeShifts, normalizeDays };
