import { resolveCustomerTarget } from "./announce";
import { adjustPoints, loadCustomers, type CrmCustomer } from "./store";

/**
 * 管理员手动加减积分（crm 模式 `/pjf` / `/mjf`）。
 *
 * 两种用法（与 `/tz` 一致）：
 * - `/pjf 100`：**全部客户**各 +100；`/pjf two 100`：指定客户（wxid / 备注名 / 唯一子串）；
 * - `/mjf 100` / `/mjf two 100`：同上，方向为扣减。
 *
 * 扣减**扣到 0 为止**：批量扣分不能因为某位客户余额不足就整批失败，也绝不产生负余额；
 * 回执写明「请求多少、实扣多少」，避免管理员以为扣了 100 实际只扣了 18。
 */

export interface PointsAdminOutcome {
  ok: boolean;
  /** 实际改动的客户数 */
  changed: number;
  message: string;
}

function shortId(wxid: string): string {
  return wxid.length <= 8 ? wxid : `…${wxid.slice(-6)}`;
}

function label(customer: CrmCustomer): string {
  return `${customer.name ? `${customer.name} ` : ""}${shortId(customer.wxid)}`;
}

function signed(value: number): string {
  return `${value > 0 ? "+" : ""}${value}`;
}

export function adjustCustomerPoints(
  query: string | null,
  delta: number,
): PointsAdminOutcome {
  const amount = Math.trunc(delta);
  if (!Number.isInteger(delta) || !Number.isFinite(amount) || amount === 0) {
    return { ok: false, changed: 0, message: "✗ 分值必须是非零整数" };
  }
  const recharge = amount > 0;
  const requested = Math.abs(amount);

  let targets: CrmCustomer[];
  if (query) {
    const resolved = resolveCustomerTarget(query);
    if (!resolved.ok || !resolved.customer) {
      return { ok: false, changed: 0, message: `✗ ${resolved.error ?? "找不到客户"}` };
    }
    targets = [resolved.customer];
  } else {
    targets = loadCustomers();
    if (targets.length === 0) {
      return {
        ok: false,
        changed: 0,
        message: "✗ 还没有客户（先用 xzh crm add / crm_add 建档）",
      };
    }
  }

  const reason = `管理员手动${recharge ? "充值" : "扣减"}${query ? "" : "（批量）"}`;
  const details: string[] = [];
  const skipped: string[] = [];
  let changed = 0;
  let total = 0;

  for (const customer of targets) {
    let actual = amount;
    if (!recharge && customer.points + amount < 0) {
      // 扣到 0 为止：不做「余额不足整条失败」，也不写负余额
      actual = -customer.points;
    }
    if (actual === 0) {
      skipped.push(`${label(customer)}（余额 0）`);
      continue;
    }
    const before = customer.points;
    const result = adjustPoints(customer.wxid, actual, reason);
    if (!result.ok || !result.customer) {
      skipped.push(`${label(customer)}（${result.error ?? "更新失败"}）`);
      continue;
    }
    changed += 1;
    total += actual;
    details.push(query ? `${before} → ${result.customer.points}` : `${label(customer)} ${before} → ${result.customer.points}`);
  }

  if (changed === 0) {
    return {
      ok: false,
      changed: 0,
      message:
        `✗ 没有客户被${recharge ? "充值" : "扣减"}` +
        (skipped.length > 0 ? `：${skipped.slice(0, 5).join("、")}` : ""),
    };
  }

  const head = query
    ? `✓ 已给 ${label(targets[0])} ${recharge ? "充值" : "扣减"} ${Math.abs(total)} 分`
    : `✓ 已给 ${changed} 位客户各${recharge ? "充值" : "扣减"} ${requested} 分（共 ${signed(total)}）`;
  const lines = [`${head}：${details.slice(0, 3).join("；")}${details.length > 3 ? " …" : ""}`];

  // 单笔扣减被「扣到 0」时把请求值与实扣值都写出来（批量在 head 里已写请求值）
  if (!recharge && Math.abs(total) < requested * changed) {
    lines.push(
      `（余额不足的按可用扣至 0：请求 ${query ? requested : `${requested}/人`}，实扣 ${Math.abs(total)}）`,
    );
  }
  if (skipped.length > 0) {
    lines.push(`跳过 ${skipped.length} 位：${skipped.slice(0, 5).join("、")}`);
  }
  return { ok: true, changed, message: lines.join("\n") };
}
