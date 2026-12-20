import * as fs from "fs";
import * as path from "path";
import { monitorDir } from "./watchlist";

/**
 * 持仓期最高价（移动止盈 / 分批止盈）的**跨轮持久化**。
 *
 * 为什么不直接写回 `paper/account.json`：账本同时被 gateway 里的 `a_order` 写，
 * 巡检进程每一分钟整份回写会把刚落地的成交覆盖掉。这里单独存一份只升不降的
 * `run/peak-prices.json`，由巡检合并、Agent 下单不碰它。
 *
 * 以前 `markPaperAccount()` 只在内存里更新 `peakPrice`、从不落盘（`tookPartial` 也一样），
 * 导致「峰值 +12% 后回撤」这条路径永远不会触发 —— 审计于 2026-12-15 发现。
 */

const FILE = "run/peak-prices.json";

interface PeakFile {
  version: 1;
  updatedAt: string;
  peaks: Record<string, number>;
}

function filePath(): string {
  return path.join(monitorDir(), FILE);
}

export function readPeakPrices(): Map<string, number> {
  try {
    const raw = JSON.parse(fs.readFileSync(filePath(), "utf8")) as Partial<PeakFile>;
    const map = new Map<string, number>();
    for (const [code, value] of Object.entries(raw.peaks ?? {})) {
      const number = Number(value);
      if (/^\d{6}$/.test(code) && Number.isFinite(number) && number > 0) map.set(code, number);
    }
    return map;
  } catch {
    return new Map();
  }
}

/**
 * 把本轮行情并入峰值文件（只升不降），并剪掉已不在持仓的代码。
 *
 * @param held 当前持仓与最新价（`price<=0` 的跳过，不用坏行情抬高峰值）
 */
export function recordPeakPrices(
  held: Iterable<{ code: string; price: number }>,
): Map<string, number> {
  const previous = readPeakPrices();
  const peaks = new Map<string, number>();
  for (const item of held) {
    if (!Number.isFinite(item.price) || item.price <= 0) continue;
    peaks.set(item.code, Math.max(previous.get(item.code) ?? 0, item.price));
  }
  try {
    fs.mkdirSync(path.dirname(filePath()), { recursive: true });
    const file: PeakFile = {
      version: 1,
      updatedAt: new Date().toISOString(),
      peaks: Object.fromEntries([...peaks.entries()].sort(([a], [b]) => a.localeCompare(b))),
    };
    const tmp = `${filePath()}.tmp`;
    fs.writeFileSync(tmp, `${JSON.stringify(file, null, 2)}\n`, "utf8");
    fs.renameSync(tmp, filePath());
  } catch {
    // 写不了只影响移动止盈精度，不阻断巡检
  }
  return peaks;
}
