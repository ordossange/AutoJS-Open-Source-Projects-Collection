/**
 * `/xj`、`/tr` 这类「读几条」参数：`N` 或 `all`。
 *
 * 抽出来是为了让**网关与终端**共用同一套语义（以前两处各写一遍 `Number(arg) || 20`，
 * 改一处漏一处）：
 * - 空参数 → `fallback`；
 * - `all`（不区分大小写）→ `"all"`，由调用方决定「全量」怎么取；
 * - 非数字 / ≤0 → `fallback`（避免 `/tr abc` 变成 0 条）；
 * - 超过 `max` 就夹到 `max`（`/xj` 是 20，`/tr` 是 100）。
 */
export type CountArg = number | "all";

export function parseCountArg(
  arg: string,
  fallback: number,
  max = 100,
): CountArg {
  const value = arg.trim().toLowerCase();
  if (value === "all") return "all";
  if (!value) return fallback;
  const parsed = Number(value);
  if (!Number.isFinite(parsed) || parsed <= 0) return fallback;
  return Math.min(max, Math.max(1, Math.floor(parsed)));
}
