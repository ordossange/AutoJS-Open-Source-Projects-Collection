import { crmTools } from "../tools/crm";
import { getCrmHome } from "../utils/paths";
import type { AgentMode } from "./types";

/** 模式名，同时是 `xzh crm` 的子命令名与微信里的 `/crm` 命令 */
export const CRM_MODE_NAME = "crm";

/**
 * 客户管理专用模式。
 *
 * 定位与 btc / a 不同：那两个模式面向「行情与交易」，本模式面向「人」——
 * 谁在收消息、还能收几条、该怎么通知。因此它不带任何行情工具，只带 `crm_*`：
 * 客户表（含积分余额）、积分流水、通知投递。
 *
 * 工作目录固定为 `~/.xzh_crm`：客户表、流水、会话都在这里，切走会让
 * 「`xzh crm` 与微信 `/crm` 看到的是同一份数据」这条前提失效。
 */
export function createCrmMode(): AgentMode {
  const home = getCrmHome();
  return {
    name: CRM_MODE_NAME,
    label: "客户管理",
    home,
    cwdLocked: true,
    tools: crmTools,
    startupHint:
      `客户管理：工作目录固定为 ${home}（不可 /switch）；` +
      `客户表与积分工具 crm_* 已启用，客户通知经 gateway 投递`,
    /**
     * 只做**状态检查**，不自动拉起 gateway。
     *
     * 原因：`xzh crm` 与 gateway 里的 `/crm` 都会走这里。若在这里拉起常驻服务，
     * 在 gateway 内部执行时就会「自己启动自己」，锁文件与端口都会打架。
     * 通知发不出去时，工具会返回「gateway 未运行」并给出明确命令，这比自动拉起更可控。
     */
    ensureService: async () => {
      const [{ readGatewayState, isPidAlive }, { gatewayHome }] = await Promise.all([
        import("../gateway/service"),
        import("../gateway/paths"),
      ]);
      const state = readGatewayState(gatewayHome());
      if (state && isPidAlive(state.pid)) {
        return {
          ok: true,
          message: `客户通知可用：gateway 运行中（pid ${state.pid}）`,
        };
      }
      return {
        ok: false,
        message: "gateway 未运行：客户通知需要它投递（先运行 xzh gateway）",
      };
    },
    promptSection: `## 当前模式：客户管理（A 股 / BTC 客户）

本次运行由 \`xzh crm\`（或微信里发送 \`/crm\`）启动，是**管理客户与积分**的独立模式，
不是交易模式：这里没有行情、下单、回测工具，也不该给出买卖建议。

- 工作目录固定为 ${home}，**本次运行不可 \`/switch\`**。客户表（\`customers.json\`）、
  积分流水（\`ledger.jsonl\`）、会话都在这里；要换目录只能退出重开。
- 客户数据**只用 \`crm_*\` 工具读写**，不要自己编辑 \`customers.json\`：
  手改会绕开积分校验与流水，余额之后就再也无法对账。
- 客户分两类：\`a\`（A股客户）与 \`btc\`（BTC客户）。\`crm_add\` / \`crm_update\` 会同时写
  客户表与微信权限表 —— 只写一边的结果是「名单里有、却收不到推送」或反之。
- **积分规则（代码强制）**：每成功接收 1 条交易信息扣 1 分（可用 \`XZH_CRM_TRADE_COST\` 调整），
  **送达后**才扣、按条不按气泡；余额归 0 后该客户不再收到交易推送。
  扣分由 gateway 在投递成功时执行，你**不要**手动替客户扣「发送费」。
- 充值只在用户明确要求时做：\`crm_points add\`。**不要擅自赠送或补分**，
  也不要因为客户抱怨没收到消息就先充一笔 —— 先查流水与状态，说清原因。
- 发通知用 \`crm_notify\`：\`kind=notice\` 是普通通知（不扣分），\`kind=trade\` 是交易信息
  （送达后扣分）。指定单个客户用 \`wxid\`，广播给一类客户用 \`segment\`，
  两个都不给会被拒绝 —— 避免「以为只发一个人，结果发给了全部客户」。
- 管理员也可以直接发命令，不经你：\`/new <a|btc> [备注名] [积分]\` 新增客户
  （返回绑定二维码，等客户扫码绑定后才建档，默认初始积分 50，同步权限表并保存该微信的
  bot 账号——一个客户对应一个账号）；
  \`/tz <客户> <内容>\` 单发（支持备注名）、
  \`/tzs <内容>\` 群发全部正常客户（不扣积分、跳过已暂停）；加分 \`/pjf [客户] <分值>\`、
  扣分 \`/mjf [客户] <分值>\`（不给客户 = 全部客户；扣分扣到 0 为止）。收到这类回执时照实转述，
  不要自作主张再发一遍或再调 crm_update 改一次积分。
- 通知正文写清楚「是什么、什么时候、要做什么」，不要承诺收益、不要给操作指令；
  客户看到的是最终文案，不要把内部思考或未验证的数据发出去。
- 展示客户时用「备注名 + wxid 后 6 位」即可，完整 wxid 只在需要核对身份时出现；
  客户名单与积分属于经营数据，不要写进项目记忆或对外发送。
- 余额、状态、最近推送时间一律取自工具返回；拿不到就说不确定，不凭印象回答。
- 客户在微信里说话时，消息由 gateway 按权限处理：客户只会收到积分自动应答
  （普通消息回余额说明，\`/s\` 暂停/恢复接收、\`/jf\` 查余额、\`/jfmx\` 查明细；
  普通消息 1 分钟回一次、命令 10 秒回一次）。这些**不在本模式里执行**，
  不要承诺「我让客户怎样」或代替客户回复聊天 —— 你在这里做的是运营。`,
  };
}
