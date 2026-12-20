import { ProxyAgent, fetch as undiciFetch } from "undici";
import type { Bar } from "./types";
import { cnClock } from "../../utils/tz";

/**
 * 15 分钟 K 线（新浪）。
 *
 * 同花顺免鉴权域没有 15 分钟周期（只有 5/30/60），东财 push2his 对部分网络
 * 不稳定；选股要求 15m 深度分析，因此单独使用新浪 `getKLineData`。
 *
 * 三层保护（2026-12-12 修「老是 15m 数据不足」）：
 * 1. **符号映射**：新浪的 `symbol` 必须带交易所前缀，且北交所是 `bj`、
 *    沪市 ETF/基金/转债是 `sh`。以前只按 `6/9→sh、4/8/92→bj` 判断，
 *    导致 `920xxx`（北交所）被发成 `sh920xxx`、`510300`（沪 ETF）被发成
 *    `sz510300` —— 新浪对这两个都返回空数组，表现为「15m 数据不足」，但行情、
 *    日线都正常，极难排查。
 * 2. **缓存 + 单飞**：巡检（池内每只）、监控规则（每个 tick）、选股（前 20）、
 *    `a_signal` 会在一分钟内重复请求同一代码；没有缓存时是「同一份数据请求几十次」。
 *    现在按「交易时段 60 秒 / 非交易时段 30 分钟」缓存，同一代码并发只发一次请求。
 * 3. **失败重试 + 过期兜底**：空数组/网络错误重试一次；仍失败时，如果手里有
 *    **上一次成功的数据**（哪怕已过期）就返回它 —— 15 分钟 K 线在几分钟内不会
 *    发生质变，拿旧数据算出的结构远好于「数据不足 0 分」。
 */

/** 交易时段内缓存 60 秒（15m 一根 K 线 15 分钟，1 分钟粒度足够跟踪结构） */
const CACHE_TRADING_MS = 60_000;
/** 非交易时段数据不再变化，缓存 30 分钟 */
const CACHE_IDLE_MS = 30 * 60_000;
const FETCH_TIMEOUT_MS = 15_000;
const MAX_ATTEMPTS = 2;
const RETRY_DELAY_MS = 300;
/**
 * 过期兜底的最长时限：超过这个时长的旧数据不再使用。
 *
 * 15m 结构在几分钟内不会质变，用「半小时前的数据」远好于 0 分；但隔了几天
 * （长假结束、接口连续故障）还拿旧数据算出的突破/破位是**错误信号**，
 * 此时宁可如实报「数据不足」。
 */
const STALE_MAX_MS = 6 * 60 * 60_000;

function debug(message: string): void {
  if (process.env.XZH_ASHARE_DEBUG) process.stderr.write(`[ashare] ${message}\n`);
}

/** 可注入的 fetch（测试用）：只要返回 `ok/status/json` 即可 */
export interface FifteenFetchResponse {
  ok: boolean;
  status: number;
  json: () => Promise<unknown>;
}
export type FifteenFetch = (
  url: string,
  init: Record<string, unknown>,
) => Promise<FifteenFetchResponse>;

export interface Fetch15mOptions {
  /** 测试注入；默认用 undici 的 fetch */
  fetchImpl?: FifteenFetch;
  /** 当前时间（毫秒）；测试用，默认 Date.now() */
  now?: number;
  /** 忽略缓存（选股收盘刷新时可用） */
  force?: boolean;
}

interface CacheEntry {
  at: number;
  bars: Bar[];
}

const cache = new Map<string, CacheEntry>();
const inflight = new Map<string, Promise<Bar[]>>();
let agentCache: { proxy: string; agent: ProxyAgent } | null = null;

/** 测试 / 排障：清空内存缓存 */
export function reset15mCache(): void {
  cache.clear();
  inflight.clear();
}

function firstProxy(): string | undefined {
  for (const key of ["HTTPS_PROXY", "https_proxy", "ALL_PROXY", "all_proxy"]) {
    const value = process.env[key]?.trim();
    if (value) return value;
  }
  return undefined;
}

/** 代理复用：以前每次请求都 `new ProxyAgent()`，几十次并发会各自建连接池 */
function proxyAgent(proxy: string): ProxyAgent {
  if (agentCache?.proxy === proxy) return agentCache.agent;
  const agent = new ProxyAgent(proxy);
  agentCache = { proxy, agent };
  return agent;
}

/**
 * 6 位代码 → 新浪 symbol（带 `sh` / `sz` / `bj` 前缀）。
 *
 * 规则按**交易所的真实代码段**：
 * - `bj`：920xxx（北交所新代码段）、4xxxxx、8xxxxx；
 * - `sh`：6xxxxx（含 68 科创板）、5xxxxx（ETF/LOF）、9xxxxx（B 股）、11/13xxxx（债券）；
 * - `sz`：0xxxxx、3xxxxx、15/16/18xxxx（基金）、12xxxx（转债）、39xxxx（指数）。
 *
 * 已带前缀的输入原样返回（调用方可能传 `sh600428`）。
 */
export function sinaSymbol(code: string): string {
  const raw = code.trim().toLowerCase().replace(/\s/g, "");
  if (/^(sh|sz|bj)\d{6}$/.test(raw)) return raw;
  const digits = raw.replace(/^(sh|sz|bj)/, "");
  if (!/^\d{6}$/.test(digits)) return `sz${digits}`;
  // 北交所要先判：920 也以 9 开头，落到下面的 sh 规则会请求错交易所
  if (/^(920|4|8)/.test(digits)) return `bj${digits}`;
  if (/^(6|5|9|11|13)/.test(digits)) return `sh${digits}`;
  return `sz${digits}`;
}

/** 当前是否连续竞价（北京时间），决定缓存时长 */
function cacheTtl(now: number): number {
  const clock = cnClock(new Date(now));
  const minutes = clock.minutes;
  const weekday = clock.weekday;
  const trading =
    weekday >= 1 &&
    weekday <= 5 &&
    ((minutes >= 9 * 60 + 30 && minutes <= 11 * 60 + 30) ||
      (minutes >= 13 * 60 && minutes <= 15 * 60));
  return trading ? CACHE_TRADING_MS : CACHE_IDLE_MS;
}

function sleep(ms: number): Promise<void> {
  return new Promise((resolve) => setTimeout(resolve, ms));
}

/** 解析新浪返回的行；非数组 / 字段缺失的行直接丢弃 */
function parseRows(payload: unknown): Bar[] {
  const bars: Bar[] = [];
  for (const row of Array.isArray(payload) ? payload : []) {
    const item = row as Record<string, unknown>;
    const open = Number(item.open);
    const high = Number(item.high);
    const low = Number(item.low);
    const close = Number(item.close);
    const volume = Number(item.volume);
    if (![open, high, low, close, volume].every(Number.isFinite)) continue;
    const amount = Number(item.amount);
    bars.push({
      time: String(item.day ?? "").replace(" ", "T"),
      open,
      high,
      low,
      close,
      volume,
      amount: Number.isFinite(amount) ? amount : close * volume,
    });
  }
  return bars;
}

/** 一次请求（带代理回退）：代理返回非 2xx 也按失败处理，改走直连 */
async function requestRows(
  symbol: string,
  datalen: number,
  fetchImpl: FifteenFetch,
): Promise<unknown> {
  const url =
    "https://quotes.sina.cn/cn/api/json_v2.php/CN_MarketDataService.getKLineData" +
    `?symbol=${symbol}&scale=15&ma=no&datalen=${datalen}`;
  const headers = { "user-agent": "Mozilla/5.0 xzh-ashare/1.0", accept: "application/json" };
  const call = async (dispatcher?: ProxyAgent): Promise<unknown> => {
    const response = await fetchImpl(url, {
      headers,
      signal: AbortSignal.timeout(FETCH_TIMEOUT_MS),
      ...(dispatcher ? { dispatcher } : {}),
    });
    if (!response.ok) throw new Error(`新浪 15m HTTP ${response.status}`);
    return await response.json();
  };

  const proxy = firstProxy();
  if (proxy) {
    try {
      return await call(proxyAgent(proxy));
    } catch {
      // 代理不可用 / 被拒：直连再试一次（很多环境只是代理没放行新浪域名）
    }
  }
  return await call(undefined);
}

async function loadBars(
  symbol: string,
  datalen: number,
  fetchImpl: FifteenFetch,
): Promise<Bar[]> {
  let lastError: Error | null = null;
  for (let attempt = 1; attempt <= MAX_ATTEMPTS; attempt += 1) {
    try {
      const payload = await requestRows(symbol, datalen, fetchImpl);
      const bars = parseRows(payload);
      if (bars.length === 0) {
        throw new Error(
          `新浪 15m 返回空（symbol=${symbol}，可能不支持该代码段或临时限流）`,
        );
      }
      return bars.slice(-datalen);
    } catch (err) {
      lastError = err instanceof Error ? err : new Error(String(err));
      debug(`15m ${symbol} 第 ${attempt} 次失败：${lastError.message}`);
      if (attempt < MAX_ATTEMPTS) await sleep(RETRY_DELAY_MS);
    }
  }
  throw lastError ?? new Error(`新浪 15m 取数失败（symbol=${symbol}）`);
}

/**
 * 取 15 分钟 K 线（缓存 + 单飞 + 重试 + 过期兜底）。
 *
 * 返回的 `bars` 一定是成功取到过的数据（可能来自缓存）；彻底取不到时**抛错**，
 * 由调用方决定是「降级」还是「如实报数据不足」—— 不再用空数组冒充成功。
 */
export async function fetch15mBars(
  code: string,
  limit = 160,
  options: Fetch15mOptions = {},
): Promise<Bar[]> {
  const datalen = Math.max(40, Math.min(500, limit));
  const symbol = sinaSymbol(code);
  const key = `${symbol}:${datalen}`;
  const now = options.now ?? Date.now();
  const cached = cache.get(key);

  if (!options.force && cached && cached.bars.length > 0) {
    if (now - cached.at < cacheTtl(now)) return cached.bars;
  }

  if (!options.force) {
    const running = inflight.get(key);
    if (running) return running;
  }

  const fetchImpl: FifteenFetch =
    options.fetchImpl ?? (undiciFetch as unknown as FifteenFetch);
  const task = loadBars(symbol, datalen, fetchImpl)
    .then((bars) => {
      cache.set(key, { at: now, bars });
      return bars;
    })
    .catch((err) => {
      // 过期兜底：15m 结构在几分钟内不会质变，旧数据远好于「0 分」；
      // 但超过 STALE_MAX_MS 的旧数据会给出错误的结构判断，宁可报数据不足。
      if (cached && cached.bars.length > 0 && now - cached.at <= STALE_MAX_MS) {
        debug(`15m ${symbol} 取数失败，使用 ${Math.round((now - cached.at) / 60_000)} 分钟前的缓存`);
        return cached.bars;
      }
      throw err;
    })
    .finally(() => {
      inflight.delete(key);
    });
  inflight.set(key, task);
  return task;
}
