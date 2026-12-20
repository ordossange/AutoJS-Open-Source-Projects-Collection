import { readHttpToken } from "../gateway/auth";
import { gatewayHome } from "../gateway/paths";
import { gatewayPort } from "../gateway/service";
import { proxyFetch } from "../network/proxy";
import {
  CRM_SEGMENT_LABELS,
  findCustomer,
  loadCustomers,
  tradePointCost,
  type CrmSegment,
} from "./store";

/**
 * 客户通知的投递入口。
 *
 * 为什么不在 CRM 模式里直接调 iLink 发消息：主动推送是否发得出去取决于
 * 「会话窗口」、每对端频控与服务端拒收退避 —— 这些状态都在常驻 gateway 的出站队列里。
 * 绕过它自己发，会出现「这里显示已发送、客户根本没收到」，还会让队列的窗口判定失真。
 *
 * 因此统一走 gateway 的 `POST /notify`：客户管理只负责「发给谁、发什么」，
 * 投递、重试、限流、转未读都由 gateway 负责。gateway 没运行就明确报错，
 * 而不是假装成功。
 */

export interface NotifyInput {
  text: string;
  /** 指定单个客户（与 segment 二选一） */
  wxid?: string;
  /** 指定一类客户（a = A股客户、btc = BTC客户） */
  segment?: CrmSegment;
  /** 全体正常客户（不含已暂停）；与 wxid / segment 三选一 */
  all?: boolean;
  /**
   * 即使客户已暂停接收，也照发（**只给手动单发用**）。
   *
   * 典型场景：客户自己 `/s` 暂停后需要收到「余额不足，请充值」这类人工说明；
   * 群发（`all`）绝不带这个开关 —— 否则暂停就失去意义。
   */
  includePaused?: boolean;
  /**
   * 内容类型：`trade` = 交易信息（**送达后按条扣积分**）；`notice` = 普通通知（不扣分）。
   * 默认 notice —— 手动通知不该悄悄消耗客户余额。
   */
  kind?: "notice" | "trade";
}

export interface NotifySkipped {
  wxid: string;
  reason: string;
}

export interface NotifyResult {
  ok: boolean;
  /** 已进入出站队列的条数 */
  queued: number;
  skipped: NotifySkipped[];
  error?: string;
}

const NOTIFY_TIMEOUT_MS = 8_000;

/**
 * 解析收件人：显式 wxid 优先，其次按客户类型。
 *
 * 在本地先解析一遍不是为了省一次请求，而是为了给出**可读的跳过原因**：
 * 「积分 0」「已暂停」「未登记」是运营最常问的三件事，交给 gateway 只能得到
 * 一句概括的失败。
 */
export function resolveNotifyTargets(input: {
  wxid?: string;
  segment?: CrmSegment;
  all?: boolean;
  includePaused?: boolean;
}): { targets: string[]; skipped: NotifySkipped[] } {
  const skipped: NotifySkipped[] = [];
  const wxid = input.wxid?.trim();
  if (wxid) {
    const customer = findCustomer(wxid);
    if (!customer) return { targets: [], skipped: [{ wxid, reason: "未登记为客户" }] };
    if (customer.status !== "active" && !input.includePaused) {
      return { targets: [], skipped: [{ wxid, reason: "客户已暂停推送" }] };
    }
    return { targets: [wxid], skipped };
  }

  if (!input.segment && !input.all) return { targets: [], skipped };
  const targets: string[] = [];
  for (const customer of loadCustomers()) {
    if (input.segment && customer.segment !== input.segment) continue;
    if (customer.status !== "active" && !input.includePaused) {
      skipped.push({ wxid: customer.wxid, reason: "已暂停" });
      continue;
    }
    targets.push(customer.wxid);
  }
  return { targets, skipped };
}

function describeNetworkError(err: unknown): string {
  const anyErr = err as { code?: string; cause?: { code?: string; message?: string } };
  const code = anyErr?.code ?? anyErr?.cause?.code;
  if (code === "ECONNREFUSED" || code === "ECONNRESET") {
    return "gateway 未运行（客户消息需要它投递）：先运行 xzh gateway";
  }
  // undici 把底层错误包在 `TypeError: fetch failed` 的 cause 里，
  // 只显示 "fetch failed" 等于什么都没说
  if (err instanceof Error) {
    return anyErr?.cause?.message ? `${err.message}（${anyErr.cause.message}）` : err.message;
  }
  return String(err);
}

export async function notifyCustomers(input: NotifyInput): Promise<NotifyResult> {
  const text = input.text?.trim();
  if (!text) return { ok: false, queued: 0, skipped: [], error: "通知内容不能为空" };
  if (!input.wxid?.trim() && !input.segment && !input.all) {
    return {
      ok: false,
      queued: 0,
      skipped: [],
      error: "必须指定 wxid（单个客户）、segment（一类客户）或 all（全体正常客户）",
    };
  }

  const { targets, skipped } = resolveNotifyTargets(input);
  if (targets.length === 0) {
    return {
      ok: false,
      queued: 0,
      skipped,
      error:
        skipped.length > 0
          ? `没有可发送的客户：${skipped.map((item) => `${item.wxid}（${item.reason}）`).join("、")}`
          : "没有匹配的客户（检查 --segment / --all / wxid）",
    };
  }

  const kind = input.kind === "trade" ? "trade" : "notice";
  const cost = tradePointCost();
  if (kind === "trade" && cost > 0) {
    // 交易信息按条扣分：余额不够的客户先剔掉，避免「发了但扣不动」
    const payable: string[] = [];
    for (const wxid of targets) {
      const customer = findCustomer(wxid);
      if (!customer) {
        payable.push(wxid);
        continue;
      }
      if (customer.points < cost) {
        skipped.push({ wxid, reason: `积分不足（${customer.points} 分）` });
        continue;
      }
      payable.push(wxid);
    }
    targets.length = 0;
    targets.push(...payable);
  }
  if (targets.length === 0) {
    return {
      ok: false,
      queued: 0,
      skipped,
      error: "所有目标客户积分不足或已暂停，未发送",
    };
  }

  const url = `http://127.0.0.1:${gatewayPort()}/notify`;
  const token = readHttpToken(gatewayHome());
  const controller = new AbortController();
  const timer = setTimeout(() => controller.abort(), NOTIFY_TIMEOUT_MS);
  timer.unref?.();
  try {
    const response = await proxyFetch(url, {
      method: "POST",
      headers: {
        "content-type": "application/json",
        ...(token ? { authorization: `Bearer ${token}` } : {}),
      },
      body: JSON.stringify({
        text,
        wxids: targets,
        kind,
        // 手动单发可以发给已暂停客户；群发永远不带这个标记
        allowPaused: input.includePaused === true,
      }),
      signal: controller.signal,
    });
    const payload = (await response.json().catch(() => null)) as
      | { ok?: boolean; queued?: number; skipped?: NotifySkipped[]; error?: string }
      | null;
    if (!response.ok || !payload?.ok) {
      return {
        ok: false,
        queued: 0,
        skipped: [...skipped, ...(payload?.skipped ?? [])],
        error: payload?.error ?? `gateway 返回 ${response.status}`,
      };
    }
    return {
      ok: true,
      queued: payload.queued ?? targets.length,
      skipped: [...skipped, ...(payload?.skipped ?? [])],
    };
  } catch (err) {
    return { ok: false, queued: 0, skipped, error: describeNetworkError(err) };
  } finally {
    clearTimeout(timer);
  }
}

/** 终端/模型展示用：一句话说明这次通知的结果 */
export function describeNotifyResult(result: NotifyResult, segment?: CrmSegment): string {
  const scope = segment ? CRM_SEGMENT_LABELS[segment] : "客户";
  if (!result.ok) {
    return `✗ 通知未发送（${scope}）：${result.error ?? "未知原因"}`;
  }
  const lines = [`✓ 已进入投递队列：${result.queued} 位${scope}`];
  if (result.skipped.length > 0) {
    lines.push(
      `跳过 ${result.skipped.length} 位：` +
        result.skipped.map((item) => `${item.wxid}（${item.reason}）`).join("、"),
    );
  }
  lines.push("送达与重试由 gateway 负责；交易信息在**送达后**按条扣积分。");
  return lines.join("\n");
}
