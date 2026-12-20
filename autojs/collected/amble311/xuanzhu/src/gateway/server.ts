import { createServer, type IncomingMessage, type ServerResponse } from "node:http";
import { AsyncLocalStorage } from "node:async_hooks";
import { createHash } from "node:crypto";
import * as fs from "node:fs";
import * as path from "node:path";
import { Agent, type AgentEvents } from "../core/agent";
import { activeModelEntry, loadConfig, saveConfig, updateConfig } from "../config/store";
import { commandHelpLines } from "../core/help-text";
import { logEvent } from "../utils/diag-log";
import { formatLocalTime } from "../utils/time";
import { btcInfoLines, btcTradeHistoryLines, collectBtcPanelData } from "../btc/panel-data";
import { aInfoLines, aTradeLines, collectASharePanelData } from "../a/info";
import { TOOLS, toolVisibleInMode } from "../tools";
import { describeTrigger, readTriggers } from "../btc/triggers";
import { setPaused } from "../btc/pause";
import { ensureBtcBackend, stopBtcBackend } from "../btc/daemon";
import { startAService, stopAService } from "../a/monitor";
import { readPause as readAPause, setPaused as setAPaused } from "../a/pause";
import { describeAReset, resetASharePaper } from "../a/paper-reset";
import { canResetPaperLedger, resetPaperLedger } from "../btc/paper-reset";
import { expandHome, getDataSubdir } from "../utils/paths";
import { VERSION } from "../utils/version";
import { readRules, describeRule } from "../a/rules";
import { readRuleAudits } from "../a/rule-audit";
import { readScheduleQueue } from "../a/schedule";
import { loadWatchlist } from "../a/watchlist";
import { poolSize } from "../a/settings";
import { createProvider } from "../llm";
import { createAShareMode } from "../modes/a";
import { createBtcMode } from "../modes/btc";
import { createCrmMode } from "../modes/crm";
import type { AgentMode } from "../modes";
import { getAShareHome, getBtcHome, getCrmHome } from "../utils/paths";
import {
  adjustCustomerPoints,
  broadcastAnnouncement,
  canReceiveTrade,
  createCustomerResponder,
  findCustomer,
  loadCustomers,
  recordTradePush,
  sendToCustomer,
  syncCustomersFromRoles,
  tradePointCost,
  type CrmSegment,
} from "../crm";
import { startCustomerBind, waitForCustomerBind } from "../tools/crm";

import { gatewayHome, gatewayPaths } from "./paths";
import {
  gatewayPort,
  isPidAlive,
  parseGatewayCommand,
  readGatewayMode,
  readGatewayState,
  readPeerModes,
  sameGatewayMode,
  writePeerMode,
  writeGatewayMode,
  writeGatewayState,
  type GatewayModeState,
  type GatewayState,
} from "./service";
import { loadAccounts, type WeixinAccount } from "./weixin/paths";
import { startWeixinChannel, type WeixinChannel } from "./weixin/channel";
import {
  archiveSessionFile,
  readContextPolicy,
  shouldTruncateContext,
} from "./context";
import {
  isCustomerRole,
  loadUsers,
  pushRecipients,
  roleOf,
  type PushSource,
  type WeixinRole,
} from "./weixin/permissions";
import { startFeedForwarder, type FeedForwarder } from "./feed";
import { startOutbox, readOutbox, type Outbox } from "./outbox";
import { createGatewayMediaSender, type GatewayMediaSender } from "./media";
import { WEIXIN_CAPABILITIES } from "./channels";
import {
  appendDigest,
  digestCount,
  digestHint,
  digestScopeForMode,
  formatUnread,
  takeDigest,
  type DigestMode,
} from "./digest";
import { parseCountArg } from "../utils/count-arg";
import { authorizeRequest, ensureHttpToken } from "./auth";
import { createPeerQueues } from "./queues";
import { withBtcRole, type BtcRole } from "../btc/role";
import { loadSessionMessages, resetSessionFile } from "../core/sessions";
import { applyProxyConfig } from "../network/proxy";

/**
 * `xzh gateway run`：常驻后台进程。
 *
 * 语义等价于「在 `~/.xzh_gateway` 里启动 xzh」，差别是：
 * - 不渲染 TUI，没有 quit/exit 这类命令能让它退出；
 * - **忽略 SIGHUP**：关终端、SSH 断线都不该把它带走；
 * - 对外暴露一个极简 HTTP 接口（`/health`、`/message`、`/shutdown`），
 *   作为未来微信频道的接入点 —— 频道适配层只需要 POST 文本、拿回回复。
 *
 * 刻意不做的事：不在这里实现「微信协议」。协议会变、要凭据、要重连，
 * 属于适配层；gateway 只保证「进程常驻 + 一个稳定的消息入口」。
 */

function log(message: string): void {
  const line = `[${new Date().toISOString()}] ${message}`;
  process.stdout.write(`${line}\n`);
}

function acquireLock(lockFile: string): boolean {
  const write = (): boolean => {
    try {
      const fd = fs.openSync(lockFile, "wx");
      fs.writeSync(fd, String(process.pid));
      fs.closeSync(fd);
      return true;
    } catch {
      return false;
    }
  };
  if (write()) return true;
  // 已存在：只有确认「pid 不在了」才接管，避免把活着的实例顶掉
  try {
    const pid = Number(fs.readFileSync(lockFile, "utf8").trim());
    if (Number.isInteger(pid) && pid > 0 && isPidAlive(pid)) return false;
    fs.rmSync(lockFile, { force: true });
  } catch {
    return false;
  }
  return write();
}

function json(res: ServerResponse, status: number, body: unknown): void {
  const text = JSON.stringify(body);
  res.writeHead(status, {
    "content-type": "application/json; charset=utf-8",
    "content-length": Buffer.byteLength(text),
  });
  res.end(text);
}

async function readBody(req: IncomingMessage, limit = 64 * 1024): Promise<string> {
  return new Promise((resolve, reject) => {
    let size = 0;
    const chunks: Buffer[] = [];
    req.on("data", (chunk: Buffer) => {
      size += chunk.length;
      if (size > limit) {
        reject(new Error("请求体过大"));
        req.destroy();
        return;
      }
      chunks.push(chunk);
    });
    req.on("end", () => resolve(chunks.map((chunk) => chunk.toString("utf8")).join("")));
    req.on("error", reject);
  });
}

export async function runGateway(): Promise<void> {
  const home = gatewayHome();
  const paths = gatewayPaths(home);
  fs.mkdirSync(paths.run, { recursive: true });
  fs.mkdirSync(paths.logs, { recursive: true });

  if (!acquireLock(paths.lockFile)) {
    const existing = readGatewayState(home);
    process.stderr.write(
      `gateway 已在运行（pid ${existing?.pid ?? "?"}），本次退出。\n` +
        "要看状态用 `xzh gateway status`，重启用 `xzh gateway restart`。\n",
    );
    process.exit(1);
  }

  // `/message` 能驱动一个有 bash 的 agent：只监听 127.0.0.1 不等于安全，
  // 本机任意进程都能 POST。首次启动生成令牌（0600），客户端要带 Bearer。
  const httpToken = ensureHttpToken(home);

  // 代理：网关是 systemd 拉起的，**不会继承 shell 的 HTTP(S)_PROXY**（~/.bashrc 里的
  // export 只对交互式 shell 生效）。不应用配置代理的话，币安行情会直连失败，
  // 微信 `/info` 就显示「行情接口不可用」，而终端里（继承了 shell env）一切正常。
  const bootConfig = loadConfig();
  try {
    const applied = applyProxyConfig(bootConfig);
    if (applied.error) log(`代理：${applied.error}`);
    else if (applied.active) log(`代理：已启用 ${applied.proxy}`);
  } catch (err) {
    log(`代理初始化失败：${err instanceof Error ? err.message : String(err)}`);
  }

  const port = gatewayPort();
  const startedAt = new Date().toISOString();
  const state: GatewayState = {
    pid: process.pid,
    startedAt,
    updatedAt: startedAt,
    version: VERSION,
    cwd: home,
    port,
  };

  let modelLabel = "";
  let lastError: string | undefined;

  /**
   * 单个「对话对端」的会话。
   *
   * **为什么必须按对端隔离**：Agent 实例自带对话历史，模式（cwd / 工具集 / 记忆）也挂在
   * 实例上。以前全进程共用一个 Agent —— 微信里 A 股聊完再 `/btc`，旧上下文仍在，
   * 模型会把两个账本混着答（2026-11-13 实测「btc 模拟盘里说 A 股工具已加载」）；
   * 两个微信号同时使用时，还会互相覆盖模式与历史。
   *
   * 现在每个对端（HTTP `/message` 也算一个）各有一个 Agent + 模式 + 缓冲；
   * **同一对端串行、不同对端并发**（见 `createPeerQueues`），会话通过
   * AsyncLocalStorage 传给命令与事件回调，不再有可被并发覆盖的进程级变量。
   */
  interface GatewaySession {
    key: string;
    agent: Agent | null;
    mode: GatewayModeState | null;
    replyBuffer: string;
    deniedNote: string;
    lastToolNote: string;
    /**
     * 最近一次对话时间（毫秒）；用于「闲置超过 N 小时自动截断上下文」。
     *
     * 进程重启后为空，此时改看**会话文件 mtime**（见 `truncateIdleContext`）——
     * 否则重启一次就把「12 小时前的旧对话」当成刚聊过。
     */
    lastActiveAt?: number;
    /** 正在处理的消息数（同一对端串行，正常是 0/1）：清扫时跳过，避免截断正在跑的任务 */
    inFlight?: number;
  }

  const HTTP_SESSION_KEY = "__http__";

  /**
   * 每个「对端 + 模式」一份会话文件（JSONL，格式与 `src/core/sessions.ts` 一致）。
   *
   * 为什么分模式：切模式会清空对话历史（`agent.setMode`），但旧会话文件里仍有内容；
   * 若共用一个文件，重启后恢复出来的历史会带着上一个模式的上下文，正是
   * 「A 股聊完再 /btc，模型把两个账本混着答」的成因。
   */
  const sessionFileFor = (key: string, mode: GatewayModeState | null): string => {
    const hash = createHash("sha1")
      .update(`${key}|${mode?.name ?? "xzh"}${mode?.name === "btc" ? `:${mode.paper === true}` : ""}`)
      .digest("hex")
      .slice(0, 12);
    return path.join(home, "data", "sessions", `${hash}.jsonl`);
  };

  /** 会话文件不存在就写一行 meta（`loadSessionMessages` 会跳过它） */
  const ensureSessionFile = (file: string, cwd: string): string => {
    try {
      fs.mkdirSync(path.dirname(file), { recursive: true });
      if (!fs.existsSync(file)) {
        fs.writeFileSync(
          file,
          `${JSON.stringify({
            type: "meta",
            cwd: path.resolve(cwd),
            version: VERSION,
            startedAt: new Date().toISOString(),
          })}\n`,
          "utf8",
        );
      }
    } catch {
      // 会话文件创建失败只影响重启恢复，不阻断对话
    }
    return file;
  };

  const modeSpec = (
    state: GatewayModeState | null,
  ): { mode?: AgentMode; cwd: string; label: string } => {
    if (state?.name === "btc") {
      const mode = createBtcMode({ paper: state.paper === true });
      return { mode, cwd: mode.home, label: mode.label };
    }
    if (state?.name === "a") {
      const mode = createAShareMode();
      return { mode, cwd: mode.home, label: mode.label };
    }
    if (state?.name === "crm") {
      const mode = createCrmMode();
      return { mode, cwd: mode.home, label: mode.label };
    }
    return { cwd: home, label: "xzh 普通模式" };
  };

  /**
   * btc 的网络引导（直连交易所不通 → 自动找本机代理），进程内只做一次。
   *
   * 与 TUI 的 `xzh btc` 走同一条路径（`src/btc/network.ts`）：网关由 systemd 拉起，
   * **不继承 `~/.bashrc` 里的 HTTP(S)_PROXY** —— 不跑这一步，`fetchTicker` 会直连超时，
   * 面板与 `/info` 就只剩「行情接口不可用」，而终端里一切正常。
   */
  let btcNetworkReady: Promise<void> | undefined;
  const ensureBtcNetworkOnce = (): Promise<void> => {
    btcNetworkReady ??= import("../btc/network")
      .then(({ ensureBtcNetwork }) => ensureBtcNetwork({ config: loadConfig() }))
      .then((result) => {
        if (result.notes.length > 0) log(`网络：${result.notes.join("；")}`);
        else if (result.proxy) log(`网络：经代理 ${result.proxy}`);
      })
      .catch((err: unknown) => {
        log(`网络引导失败：${err instanceof Error ? err.message : String(err)}`);
      });
    return btcNetworkReady;
  };

  /**
   * 兼容用的「进程级角色」。
   *
   * 角色判定的**正确来源**是任务上下文（`src/btc/role.ts` 的 `currentBtcRole()`）：
   * 不同对端可能同时跑实盘与模拟盘，进程环境变量只能有一个值。这里只是给
   * feed 标签、子进程继承之类的兜底用，不参与账本/工具的角色判断。
   */
  const applyRoleEnv = (mode: GatewayModeState | null): void => {
    process.env.XZH_BTC_ROLE =
      mode?.name === "btc" ? (mode.paper ? "paper" : "live") : "live";
  };

  /** 当前模式（按微信对端持久化；重启后恢复最后一次对话的模式） */
  const peerModes = readPeerModes(home);
  const bootPeer = peerModes.lastPeer;
  const bootMode =
    (bootPeer ? peerModes.modes[bootPeer] : undefined) ?? readGatewayMode(home);

  const sessions = new Map<string, GatewaySession>();
  const initialSession: GatewaySession = {
    key: bootPeer ?? HTTP_SESSION_KEY,
    agent: null,
    mode: bootMode,
    replyBuffer: "",
    deniedNote: "",
    lastToolNote: "",
  };
  sessions.set(initialSession.key, initialSession);

  /**
   * 任务上下文：每条消息一个，跨 `await` 传播。
   *
   * 以前这里是 5 个进程级变量 + `activateSession()` / `saveSession()` 来回搬运；
   * 那种做法只在「同一时刻只处理一条消息」时成立。现在不同对端可以并发，
   * 状态必须跟着任务走 —— 否则 A 的流式回复会混进 B 的缓冲区、B 切模式会改掉
   * A 正在用的 cwd 与工具集。
   *
   * `rt()` 在任务内取 AsyncLocalStorage 里的会话；任务外（`/health`、状态展示）
   * 退回 `activeSession`（最近一次激活的会话），只用于只读展示。
   */
  const taskStore = new AsyncLocalStorage<GatewaySession>();
  let activeSession: GatewaySession = initialSession;
  const rt = (): GatewaySession => taskStore.getStore() ?? activeSession;
  applyRoleEnv(bootMode);

  const sessionFor = (peer?: string): GatewaySession => {
    const key = peer?.trim() || HTTP_SESSION_KEY;
    const existing = sessions.get(key);
    if (existing) return existing;
    // 新对端：优先用它上次的模式；没有记录才继承 gateway 最近一次的模式
    const saved = peer ? readPeerModes(home).modes[peer] : undefined;
    const session: GatewaySession = {
      key,
      agent: null,
      mode: saved ?? readGatewayMode(home),
      replyBuffer: "",
      deniedNote: "",
      lastToolNote: "",
    };
    sessions.set(key, session);
    return session;
  };

  // 不再需要 activateSession / saveSession：会话对象本身就是状态载体，
  // 任务内通过 `rt()` 拿到自己那一份，互不覆盖。

  /**
   * 切换模式：先清旧模式再切目录（否则 cwdLocked 会拒绝），然后重新注入提示词/工具。
   * 不启动 btc 常驻后端 —— 与 TUI 的 `/btc` 语义一致，避免切个模式就触发自主巡检。
   *
   * 只改**当前任务所属会话**的 Agent 与模式；其他对端的历史与模式完全不受影响
   * （状态都挂在各自的 GatewaySession 上，没有可被覆盖的进程级变量）。
   */
  const applyGatewayMode = (
    next: GatewayModeState | null,
    peer?: string,
    /** true = 用户显式切模式：目标模式的旧会话归档，避免切回/重启又把旧上下文带回来 */
    fresh = false,
  ): string => {
    const spec = modeSpec(next);
    const session = rt();
    const changed = !sameGatewayMode(session.mode, next);
    applyRoleEnv(next);

    const sessionAgent = session.agent;
    if (sessionAgent) {
      // setMode 检测到模式真的变了会清空该会话历史（见 core/agent.ts）
      sessionAgent.setMode(undefined);
      if (path.resolve(sessionAgent.getCwd()) !== path.resolve(spec.cwd)) {
        sessionAgent.setCwd(spec.cwd);
      }
      if (spec.mode) sessionAgent.setMode(spec.mode);
    }
    /**
     * 会话文件跟着模式走。
     *
     * 以前只 `setMode` 不换文件：A 股会话写进 btc 的 JSONL，重启后读到混合历史。
     * 显式切模式时把目标模式的旧文件归档（先清上下文，重启也一致）；重启恢复上次模式
     * 则不归档 —— 否则每次重启第一次对话都会把该模式的历史清掉。
     */
    if (changed) {
      const modeFile = sessionFileFor(session.key, next);
      try {
        if (fresh) resetSessionFile(modeFile, spec.cwd, VERSION);
        else ensureSessionFile(modeFile, spec.cwd);
      } catch {
        // 归档失败只影响历史，不阻断切模式
      }
      sessionAgent?.useSessionFile(modeFile);
    }
    try {
      spec.mode?.bootstrap?.(spec.cwd);
    } catch {
      // 资产释放失败不阻断；工具会自行报环境未就绪
    }

    session.mode = next;
    writeGatewayMode(next, home);
    if (peer) writePeerMode(peer, next, home);
    state.cwd = spec.cwd;
    writeGatewayState(state, home);
    log(`模式切换：${spec.label}（cwd=${spec.cwd}，会话=${rt().key}）`);
    return spec.label;
  };

  // 微信里的 /help：与 xzh 界面共用一个函数，按**当前模式**只列可用命令
  const commandHelp = (): string => {
    const state = rt().mode;
    const plain = commandHelpLines(state?.name ?? null, "gateway").map((line) =>
      line.replace(/\x1b\[[0-9;?]*[a-zA-Z]/g, ""),
    );
    return [
      state
        ? `${modeSpec(state).label} · 命令帮助（与 xzh 内一致）：`
        : "玄猪命令帮助（与 xzh 内一致）：",
      ...plain,
    ].join("\n");
  };

  /**
   * 客户管理角色（`crm`）面前哪些命令是不存在的。
   *
   * 他的定位是「在客户管理目录里维护客户与积分的人」：能看客户表、能调积分、
   * 能发通知；但**不能切到交易模式**，也不能拉 A 股 / BTC 的巡检与面板 ——
   * 那些内容属于管理员，客户管理角色看到就是越权。
   *
   * 这里只拦**命令**。自然语言里让他「分析一下这只票」时，模型本身没有
   * a_ / btc_ 工具（工具集由模式决定），也查不到行情。
   */
  const crmRoleDenial = (text: string): string | null => {
    const match = /^\s*[／/]([A-Za-z_-]+)/.exec(text);
    if (!match) return null;
    const name = match[1].toLowerCase();
    const blocked = new Set([
      "a",
      "btc",
      "xzh",
      "xj",
      "cj",
      "info",
      "switch",
      "watch",
      "watchlist",
      "pause",
      "tr",
      "start",
      "stop",
      "restart",
      "wakeup",
      "monitor",
    ]);
    if (!blocked.has(name)) return null;
    return (
      "当前账号只有客户管理权限：不能切换模式，也看不到 A 股 / BTC 的交易内容。\n" +
      "客户与积分请用 crm_* 工具（或 /help 查看可用命令）；需要更高权限请联系管理员在 " +
      "`xzh wechat` → 用户与用户类型 里调整。"
    );
  };

  /** 切模式后拉起对应后台（btc 的 live/paper 后端、A 股巡检）；已在运行时是「复用」 */
  const ensureBackend = async (mode: AgentMode): Promise<string | undefined> => {
    if (!mode.ensureService) return undefined;
    try {
      return (await mode.ensureService()).message || undefined;
    } catch (err) {
      return `后台进程启动失败：${err instanceof Error ? err.message : String(err)}`;
    }
  };

  /** 终端界面专属命令：微信里直接说明原因，而不是当成「未知命令」 */
  const TUI_ONLY: Record<string, string> = {
    clear: "/clear 用于清屏，微信没有界面；要清对话上下文请用 /reset。",
    copy: "/copy 仅终端可用（复制到系统剪贴板）。",
    image: "微信侧目前只支持文本；图片附件请在终端用 /image。",
    mouse: "/mouse 仅终端可用（切换鼠标捕获）。",
    term: "/term 仅终端可用（右侧终端面板）。",
    device: "/device 手机桥仅终端可用，命令行请用 xzh device ...。",
    feed: "/feed 过程流仅终端可用；微信侧只主动推成交，挂单与巡检结论请发 /xj 拉取。",
    focus: "/focus 工作集仅终端可用（终端里维护文件工作集）。",
    resume: "/resume 会话切换仅终端可用；微信频道固定使用 gateway 自己的会话。",
    init: "/init 需要交互确认，请在终端运行 xzh init。",
    undo: "/undo 需要逐项确认，请在终端使用 /undo。",
    exit: "gateway 是常驻服务，不能从对话退出；停止请用 xzh gateway stop。",
  };

  /**
   * 单次 `/xj` / `/cj` 回复的字符预算（约 3~4 块气泡）。
   *
   * 2026-12-20 实测：`/xj all` 一次取出 50 条巡检（53192 字）→ 切出 27 块，
   * 发到第 11 块开始被 iLink 拒收（ret=-2 prepare failed），回复卡在队列里
   * 重试 363 次、11 小时。超出预算的条目留在未读箱，下次 `/xj` 再取。
   */
  const UNREAD_REPLY_MAX_CHARS = 6_000;

  /** 后台通知管理员（`/new` 绑定成功/失败时回执）。在 sendViaWeixin 定义后赋值 */
  let notifyPeerText: (peer: string, text: string) => Promise<void> = async () => undefined;
  /** gateway 出站媒体发送工具（文字→图片；在 sendViaWeixinImage 定义后赋值） */
  let gatewayMedia: GatewayMediaSender | null = null;
  /** 立即按 accounts.json 增删频道（账号看护；/new 绑定成功后主动触发一次） */
  let refreshWeixinAccounts: () => void = () => undefined;

  /** 与终端同一套 /help 列表的命令路由（微信侧） */
  const runRawCommand = async (name: string, arg: string, peer?: string): Promise<string> => {
    if (TUI_ONLY[name]) return TUI_ONLY[name];

    switch (name) {
      /**
       * `/new`：客户管理模式生成待绑定客户 + 绑定二维码（默认初始积分 50）。
       * 用法：`/new <a|btc> [备注名] [初始积分]`
       *
       * 二维码返回后必须在回调里继续等待客户绑定（否则「等待客户绑定」无从谈起）：
       * 后台轮询扫码状态，确认后自动建档并给发起命令的管理员发一条回执。
       */
      case "new": {
        if (rt().mode?.name !== "crm") {
          return "/new 只在客户管理模式可用：先发送 /crm 切到客户管理。";
        }
        const started = await startCustomerBind(arg);
        if (!started.ok || !started.qrcode) return started.message;
        const qr = started.qrcode;
        void (async () => {
          const outcome = await waitForCustomerBind(qr, {
            onStatus: (status) => {
              if (status === "scaned") log("客户绑定：已扫码，等待确认");
            },
          });
          if (outcome.kind === "bound") refreshWeixinAccounts();
          log(`客户绑定结果：${outcome.message.replace(/\n/g, " / ")}`);
          if (peer) await notifyPeerText(peer, outcome.message);
        })();

        const textReply = started.qrPng
          ? started.message
          : `${started.message}\n${
              started.qrPlain ||
              "（本机未安装 qrencode，无法生成二维码图片；请安装 qrencode 后重试，或使用上方绑定链接）"
            }`;
        // HTTP /message 没有对端：只能把文字回给调用方（无法附图片）
        if (!peer) return textReply;
        // 微信频道：通过 gateway 媒体工具按顺序入队（文字说明 → PNG 二维码图片）；
        // 回复字符串要等 handleMessage 返回后由频道投递，因此这里直接发送并返回空串，
        // 避免文字被频道重复发一次。
        if (!gatewayMedia) return textReply;
        const sent = await gatewayMedia.send(
          peer,
          {
            text: textReply,
            image: started.qrPng
              ? { mime: "image/png", buffer: started.qrPng }
              : undefined,
          },
          { kind: "reply", label: "客户绑定二维码" },
        );
        if (!sent.ok) log(`客户绑定二维码发送失败：${sent.error ?? "未知原因"}`);
        return "";
      }
      case "cwd": {
        const runner = ensureAgent();
        const mode = rt().mode;
        return `工作目录：${runner.getCwd()}\n模式：${mode ? modeSpec(mode).label : "xzh 普通模式"}`;
      }
      /**
       * `/tz` / `/tzs`：管理员手动通知（只在客户管理模式）。
       *
       * 群发只发**正常**客户；单发允许发给已暂停客户（「你已暂停，充值后继续」要发得出去）。
       * 两者都是 `notice`，不扣积分；投递走 outbox，所以回执只代表「已入队」。
       */
      case "tz":
      case "tzs": {
        if (rt().mode?.name !== "crm") {
          return `/${name} 只在客户管理模式可用：先发送 /crm 切到客户管理。`;
        }
        const body = arg.trim();
        if (!body) {
          return "用法：/tz <客户微信ID或备注名> <内容> · /tzs <内容>（群发全部正常客户）";
        }
        if (name === "tzs") return (await broadcastAnnouncement(body)).message;
        const [query, ...parts] = body.split(/\s+/);
        return (await sendToCustomer(query ?? "", parts.join(" "))).message;
      }
      /**
       * `/pjf` / `/mjf`：管理员加减积分（只在客户管理模式）。
       *
       * 一个参数 = 分值（全部客户）；两个 = 客户 + 分值；扣分扣到 0 为止。
       */
      case "pjf":
      case "mjf": {
        if (rt().mode?.name !== "crm") {
          return `/${name} 只在客户管理模式可用：先发送 /crm 切到客户管理。`;
        }
        const tokens = arg.trim().split(/\s+/).filter(Boolean);
        const amountText = tokens[tokens.length - 1] ?? "";
        if (
          tokens.length === 0 ||
          tokens.length > 2 ||
          !/^\d+$/.test(amountText) ||
          Number(amountText) <= 0
        ) {
          return `用法：/${name} [客户] <分值>（/${name} 100 = 全部客户；/${name} two 100 = 指定客户）`;
        }
        const query = tokens.length === 2 ? (tokens[0] ?? null) : null;
        const delta = (name === "pjf" ? 1 : -1) * Number(amountText);
        return adjustCustomerPoints(query, delta).message;
      }
      case "switch": {
        if (!arg) return "用法：/switch <目录>";
        const current = rt().mode;
        if (current) return `当前为 ${modeSpec(current).label}，目录已锁定，不能 /switch；先 /xzh 退出模式。`;
        const runner = ensureAgent();
        try {
          runner.setCwd(path.resolve(expandHome(arg)));
        } catch (err) {
          return `切换失败：${err instanceof Error ? err.message : String(err)}`;
        }
        state.cwd = runner.getCwd();
        writeGatewayState(state, home);
        return `✓ 已切换工作目录：${state.cwd}`;
      }
      case "reset": {
        // `/reset a`：A 股模拟盘账本（持仓 / 成交 / 挂单 / 待卖 / 风控状态）
        if (arg.trim().toLowerCase() === "a") {
          if (rt().mode?.name !== "a") {
            return "当前不是 A 股模式；先发送 /a 进入 A 股分析，再用 /reset a 重置模拟盘账本。";
          }
          const result = resetASharePaper({ source: "command" });
          if (!result.ok) return `✗ 重置失败：${result.error}`;
          return (
            describeAReset(result.data) +
            (result.memoryWarning ? `\n${result.memoryWarning}` : "")
          );
        }
        if (arg.trim().toLowerCase().startsWith("moni")) {
          // 只在 BTC 模拟盘会话里允许：其他模式下重置会「顺手清掉另一个模式的账本」
          const current = rt().mode;
          const allowed = canResetPaperLedger(
            current && (current.name === "btc" || current.name === "a")
              ? { name: current.name, paper: current.paper }
              : null,
          );
          if (!allowed.ok) return allowed.reason;
          const capitalText = arg.trim().split(/\s+/)[1];
          const capital = capitalText === undefined ? undefined : Number(capitalText);
          if (capital !== undefined && (!Number.isFinite(capital) || capital <= 0)) {
            return "用法：/reset moni [初始资金]";
          }
          const result = await resetPaperLedger({
            home: getBtcHome(),
            capital,
            source: "command",
          });
          return result.ok
            ? `✓ 模拟盘已重置，初始资金 ${result.data.capital.toLocaleString("en-US")}`
            : `✗ 重置失败：${result.error}`;
        }
        // 重置必须同时换一个会话文件：否则旧历史还在文件里，重启后又会被恢复回来
        const runner = ensureAgent();
        // 持久化也要断开：只清内存，重启后旧会话会被恢复回来
        runner.reset({ rotateSession: true });
        const nextSession = ensureSessionFile(
          sessionFileFor(rt().key, rt().mode),
          runner.getCwd(),
        );
        runner.restoreSession([], nextSession);
        return "✓ 已重置对话上下文";
      }
      case "xj": {
        // 巡检内容与挂单**不主动推**，只在这里按需取（用户设定：gateway 只推成交）。
        // 2026-12-19：只对当前模式有效（A 股只看 A 股巡检，BTC 只看对应实盘/模拟盘）。
        const scope = digestScopeForMode(rt().mode);
        if (!scope) {
          return rt().mode?.name === "crm"
            ? "当前是客户管理模式，不支持 /xj；请切换到 A 股或 BTC 模式后再查看巡检内容。"
            : "当前是普通模式；发送 /a、/btc 或 /btc moni 切换模式后，/xj 才查看对应模式的巡检内容。";
        }
        // 取走 = 已读：FIFO 取最早的 N 条，避免总是看最新的、更早的永远积压。
        // `/xj 10` 取 10 条；`/xj all` 尽量多取，但单次回复受字符预算限制
        // （超出部分留在未读箱，再发 /xj 继续取）。
        const limit = parseCountArg(arg, 3, 20);
        const { entries, remaining } = takeDigest(
          home,
          limit === "all" ? 0 : limit,
          "inspect",
          scope,
          UNREAD_REPLY_MAX_CHARS,
        );
        return formatUnread(entries, remaining);
      }
      case "cj": {
        // 成交类**本该必达**，只有送不出去（重试耗尽 / 超时）才会落到未读箱。
        // 和 `/xj` 分开：巡检是可延迟内容，成交是「钱动了」，混在一起容易漏看。
        const scope = digestScopeForMode(rt().mode);
        if (!scope) {
          return rt().mode?.name === "crm"
            ? "当前是客户管理模式，不支持 /cj；请切换到 A 股或 BTC 模式后再查看成交消息。"
            : "当前是普通模式；发送 /a、/btc 或 /btc moni 切换模式后，/cj 才查看对应模式的成交消息。";
        }
        const limit = parseCountArg(arg, 3, 20);
        const { entries, remaining } = takeDigest(
          home,
          limit === "all" ? 0 : limit,
          "trade",
          scope,
          UNREAD_REPLY_MAX_CHARS,
        );
        return formatUnread(entries, remaining, "trade");
      }
      case "compact": {
        const result = await ensureAgent().compactHistory();
        return result.compacted
          ? `✓ 已压缩上下文：${result.before} 条 → ${result.after} 条`
          : `未压缩：${result.reason ?? "历史较短"}`;
      }
      case "tr": {
        const mode = rt().mode;
        if (!mode) {
          return "当前是普通模式；发送 /btc、/btc moni 或 /a 切换模式后，/tr 才有交易记录可看。";
        }
        if (mode.name === "crm") {
          return "客户管理模式没有交易记录；积分流水用 `xzh crm ledger` 查看（或让我用 crm_ledger 查）。";
        }
        const limit = parseCountArg(arg, 20, 100);
        const lines =
          mode.name === "btc"
            ? await btcTradeHistoryLines(
                getBtcHome(),
                mode.paper ? "paper" : "live",
                limit,
              )
            : aTradeLines(limit);
        return lines.join("\n");
      }
      case "tools": {
        const modeName = rt().mode?.name;
        const visible = TOOLS.filter((tool) => toolVisibleInMode(tool, modeName));
        return `当前可用工具 ${visible.length} 个：\n` + visible.map((tool) => `- ${tool.name}`).join("\n");
      }
      case "context": {
        const runner = ensureAgent();
        const chars = runner.messages.reduce((sum, message) => sum + message.content.length, 0);
        return `历史 ${runner.messages.length} 条 · 约 ${chars} 字\n工具 ${TOOLS.length} 个（当前模式可见 ${
          TOOLS.filter((tool) => toolVisibleInMode(tool, rt().mode?.name)).length
        } 个）\n（gateway 侧不做像素级预算统计，终端 /context 更完整）`;
      }
      case "usage":
        return "微信频道不统计 token 用量；终端的 /usage 会显示本轮与累计真实用量。";
      case "autonomy": {
        const runner = ensureAgent();
        const next = arg.trim().toLowerCase();
        if (!next) return `当前自治等级：${runner.getAutonomyMode()}（ask / observe / auto）`;
        if (next !== "ask" && next !== "observe" && next !== "auto") {
          return "用法：/autonomy [ask|observe|auto]";
        }
        runner.setAutonomyMode(next);
        return `✓ 自治等级已切换为 ${next}`;
      }
      case "auto": {
        const next = arg.trim().toLowerCase();
        if (next !== "on" && next !== "off") return "用法：/auto [on|off]";
        updateConfig((config) => {
          config.autoApprove = next === "on";
        });
        return `✓ 自动批准已${next === "on" ? "开启" : "关闭"}（写入配置，新会话生效）`;
      }
      case "jobs": {
        const runner = ensureAgent();
        const parts = arg.trim().split(/\s+/).filter(Boolean);
        if (parts[0] === "kill" && parts[1]) {
          const result = runner.killBackgroundJob(parts[1]);
          return result.ok ? `✓ ${result.message}` : `✗ ${result.message}`;
        }
        const jobs = runner.getBackgroundJobs();
        if (jobs.length === 0) return "没有后台任务";
        return jobs
          .map((job) => `${job.id} [${job.status}] ${job.command}${job.code !== null ? `（退出码 ${job.code}）` : ""}`)
          .join("\n");
      }
      case "goal": {
        const runner = ensureAgent();
        const value = arg.trim();
        if (!value || value === "status") {
          const goal = runner.getGoal();
          return goal ? `当前目标：${goal.text}` : "当前没有目标（/goal <目标> 设定）";
        }
        if (value === "off") {
          runner.clearGoal();
          return "✓ 已清除目标";
        }
        const goal = runner.setGoal(value);
        return `✓ 已设定目标：${goal.text}\n发送 /goal continue 继续推进`;
      }
      case "stop":
      case "start":
      case "restart": {
        const mode = rt().mode;
        if (!mode) return `/${name} 仅在 btc / btc moni / a 模式下可用。`;
        const isBtc = mode.name === "btc";
        const role = mode.paper ? "paper" : "live";
        const label = isBtc ? (role === "paper" ? "btc 模拟盘" : "btc 实盘") : "A 股后台服务";
        const messages: string[] = [];

        if (name !== "start") {
          if (isBtc) {
            const result = await stopBtcBackend(role);
            messages.push(
              result.stopped
                ? `✓ 已停止 ${label} 后端`
                : result.error
                  ? `✗ 停止失败：${result.error}`
                  : `${label} 后端本来没在运行`,
            );
          } else {
            const result = await stopAService();
            messages.push(
              result.ok
                ? result.stopped
                  ? "✓ 已停止 A 股后台服务"
                  : "A 股后台服务本来没在运行"
                : `✗ 停止失败：${result.error}`,
            );
          }
        }
        if (name !== "stop") {
          if (isBtc) {
            const result = await ensureBtcBackend({ role });
            messages.push(
              result.running
                ? result.started
                  ? `✓ 已启动 ${label} 后端`
                  : `${label} 后端已在运行`
                : `✗ 启动失败：${result.error ?? "未知原因"}`,
            );
          } else {
            const result = await startAService();
            messages.push(
              result.ok
                ? result.started
                  ? "✓ 已启动 A 股后台服务"
                  : "A 股后台服务已在运行"
                : `✗ 启动失败：${result.error ?? "未知原因"}`,
            );
          }
        }
        return messages.join("\n");
      }
      case "pause": {
        const resume = arg.trim().toLowerCase() === "resume";
        if (rt().mode?.name === "a") {
          if (arg.trim().toLowerCase() === "status") {
            const pause = readAPause();
            return pause.paused
              ? `A 股巡检已暂停（${pause.at ?? "?"}，/pause resume 恢复）`
              : "A 股巡检运行中（/pause 可暂停，进程仍在）";
          }
          setAPaused(!resume, "/pause");
          return resume ? "✓ 已恢复 A 股巡检与交易" : "✓ 已暂停 A 股巡检与交易（/pause resume 恢复）";
        }
        if (rt().mode?.name !== "btc") return "/pause 仅在 btc / btc moni / a 模式下有效";
        setPaused(getBtcHome(), !resume, "/pause");
        return resume ? "✓ 已恢复 btc 后端巡检" : "✓ 已暂停 btc 后端巡检（/pause resume 恢复）";
      }
      case "watch":
      case "watchlist": {
        if (rt().mode?.name !== "a") return "/watch 仅在 a 模式下显示自选股；btc 叫醒条件请用 /wakeup。";
        const data = await collectASharePanelData();
        const lines = [`A 股自选池 ${data.watch.length}/${poolSize()}（★=持仓）`];
        if (data.watch.length === 0) lines.push("为空；收盘后 16:00 自动选股。");
        for (const row of data.watch) {
          lines.push(
            `${row.held ? "★ " : "  "}- ${row.code} ${row.name} ${row.score} 分` +
              (row.price > 0 ? ` ${row.price.toFixed(2)}（${row.pct >= 0 ? "+" : ""}${row.pct.toFixed(2)}%）` : ""),
          );
        }
        lines.push("", "监控规则请用 /wakeup；完整详情用 /info。");
        return lines.join("\n");
      }
      case "wakeup":
      case "monitor": { // 旧名保留为别名
        const mode = rt().mode;
        if (mode?.name === "btc") {
          const triggers = readTriggers(
            getBtcHome(),
            mode.paper ? "paper" : "live",
          );
          if (triggers.length === 0) return "当前没有叫醒条件（btc_trigger 可添加）";
          return `叫醒条件 ${triggers.length} 条：\n` + triggers.map((trigger) => `- ${describeTrigger(trigger)}`).join("\n");
        }
        if (rt().mode?.name === "a") {
          const rules = readRules();
          const queue = readScheduleQueue();
          const lines: string[] = [`A 股监控规则 ${rules.length} 条（命中只唤醒巡检）`];
          if (queue[0]) {
            lines.push(`下一轮巡检：${formatLocalTime(queue[0].at, "monthday")} ${queue[0].reason}`);
          }
          if (rules.length === 0) {
            lines.push("暂无规则；可用 a_trigger 添加价格 / 涨跌幅 / MA20 / 链式 / formula 条件。");
          }
          for (const rule of rules) {
            lines.push(`- ${describeRule(rule)}${rule.note ? ` — ${rule.note}` : ""}`);
          }
          const audits = readRuleAudits(3);
          if (audits.length > 0) {
            lines.push("", "最近规则审计：");
            for (const audit of audits) {
              lines.push(
                `- ${formatLocalTime(audit.ts, "monthday")} ${audit.actor} ${audit.action} ` +
                  `${audit.code ?? ""} ${audit.kind ?? ""} ${audit.ok ? "通过" : `拒绝：${audit.error ?? ""}`}`,
              );
            }
          }
          lines.push("", "自选股列表请用 /watch（或 /watchlist）。");
          return lines.join("\n");
        }
        return "/wakeup 仅在 btc / a 模式下有效";
      }
      case "model": {
        const config = loadConfig();
        const runner = ensureAgent();
        const models = config.models ?? [];
        if (!arg.trim()) {
          if (models.length === 0) return `当前模型：${runner.getActiveModel()?.id ?? "未配置"}`;
          return (
            "可用模型：\n" +
            models
              .map((entry, index) => `${index + 1}. ${entry.id}${runner.getActiveModel()?.id === entry.id ? "（当前）" : ""}`)
              .join("\n") +
            "\n切换：/model <序号|id>"
          );
        }
        const key = arg.trim();
        const entry =
          models.find((item) => item.id === key) ??
          models[Number(key) - 1] ??
          models.find((item) => `${item.provider}/${item.model}` === key);
        if (!entry) return `没有找到模型：${key}`;
        try {
          const changed = runner.switchModel(entry);
          return changed ? `✓ 已切换到 ${entry.id}` : `当前已是 ${entry.id}`;
        } catch (err) {
          return `✗ 切换失败：${err instanceof Error ? err.message : String(err)}`;
        }
      }
      case "memory": {
        const runner = ensureAgent();
        const global = arg.trim().toLowerCase() === "global";
        const file = global
          ? path.join(getDataSubdir(), "memory", "MEMORY.md")
          : path.join(runner.getCwd(), ".xuanzhu", "MEMORY.md");
        try {
          const text = fs.readFileSync(file, "utf8").trim();
          if (!text) return `${file}\n（空）`;
          const lines = text.split("\n").slice(0, 25);
          return `${file}\n${lines.join("\n")}${text.split("\n").length > 25 ? "\n…" : ""}`;
        } catch {
          return `没有找到${global ? "全局" : "项目"}记忆：${file}`;
        }
      }
      case "prompt": {
        const config = loadConfig();
        const keys = Object.keys(config.promptOverrides ?? {});
        if (keys.length === 0) return "没有提示词分段覆盖";
        return `已覆盖的提示词段落：${keys.join("、")}\n（查看详情请在终端使用 /prompt list）`;
      }
      case "intent": {
        const next = arg.trim().toLowerCase();
        if (next !== "on" && next !== "off") return "用法：/intent [on|off]";
        updateConfig((config) => {
          config.intent.enabled = next === "on";
        });
        return `✓ 意图分析已${next === "on" ? "开启" : "关闭"}（写入配置，新会话生效）`;
      }
      default:
        return `未知命令 /${name}；发送 /help 查看全部命令。`;
    }
  };

  /** 返回 null 表示「不是命令」，应交给模型 */
  const handleCommand = async (text: string, peer?: string): Promise<string | null> => {
    const command = parseGatewayCommand(text);
    if (!command) return null;
    if (command.kind === "help") return commandHelp();
    if (command.kind === "usage") return command.message;

    if (command.kind === "raw") {
      return runRawCommand(command.name, command.arg, peer);
    }

    if (command.kind === "info") {
      const mode = rt().mode;
      if (!mode) {
        return "当前是普通模式；发送 /btc、/btc moni、/a 或 /crm 切换模式后，/info 才有对应的面板详情可看。";
      }
      if (mode.name === "crm") {
        const customers = loadCustomers();
        const active = customers.filter((item) => item.status === "active").length;
        const zero = customers.filter((item) => item.points <= 0).length;
        return [
          "客户管理面板",
          `客户 ${customers.length} 位 · 正常 ${active} · 余额为 0 的 ${zero}`,
          `计费：每成功接收 1 条交易信息扣 ${tradePointCost()} 分，归 0 后停止推送`,
          "",
          ...customers
            .slice(0, 15)
            .map(
              (item) =>
                `- ${item.name ? `${item.name} ` : ""}${item.wxid} ` +
                `[${item.segment === "a" ? "A股" : "BTC"}] 积分 ${item.points}`,
            ),
        ].join("\n");
      }
      if (mode.name === "btc") {
        const data = await collectBtcPanelData(
          getBtcHome(),
          mode.paper ? "paper" : "live",
        );
        return btcInfoLines(data).join("\n").replace(/^\n+/, "");
      }
      const data = await collectASharePanelData();
      return aInfoLines(data).join("\n").replace(/^\n+/, "");
    }

    if (command.kind === "xzh") {
      const mode = rt().mode;
      if (!mode) return `当前已是 xzh 普通模式（${home}）。`;
      const previous = modeSpec(mode).label;
      applyGatewayMode(null, peer, true);
      return `✓ 已退出 ${previous}，回到 ${home}。`;
    }

    if (command.kind === "crm") {
      const mode = rt().mode;
      if (mode?.name === "crm") {
        const serviceMessage = await ensureBackend(createCrmMode());
        return `已在 ${modeSpec(mode).label}。${serviceMessage ? `\n${serviceMessage}` : ""}`;
      }
      const label = applyGatewayMode({ name: "crm" }, peer, true);
      const serviceMessage = await ensureBackend(createCrmMode());
      return `✓ 已切换到 ${label}（工作目录 ${getCrmHome()}）。${serviceMessage ? `\n${serviceMessage}` : ""}`;
    }

    if (command.kind === "btc") {
      await ensureBtcNetworkOnce();
      const mode = rt().mode;
      if (mode?.name === "btc" && (mode.paper === true) === command.paper) {
        const serviceMessage = await ensureBackend(createBtcMode({ paper: command.paper }));
        return `已在 ${modeSpec(mode).label}。${serviceMessage ? `\n${serviceMessage}` : ""}`;
      }
      const label = applyGatewayMode({ name: "btc", paper: command.paper }, peer, true);
      const serviceMessage = await ensureBackend(createBtcMode({ paper: command.paper }));
      return `✓ 已切换到 ${label}（工作目录 ${getBtcHome()}）。${serviceMessage ? `\n${serviceMessage}` : ""}`;
    }

    if (rt().mode?.name === "a") {
      const serviceMessage = await ensureBackend(createAShareMode());
      return `已在 A 股分析模式。${serviceMessage ? `\n${serviceMessage}` : ""}`;
    }
    const label = applyGatewayMode({ name: "a" }, peer, true);
    const serviceMessage = await ensureBackend(createAShareMode());
    return `✓ 已切换到 ${label}（工作目录 ${getAShareHome()}）。${serviceMessage ? `\n${serviceMessage}` : ""}`;
  };

  /**
   * 闲置超时 → 截断该会话的上下文（默认 6 小时，`xzh gateway context` 可改）。
   *
   * 在 `ensureAgent()` 开头调用（每条走模型的消息都会经过），因此：
   * - 进程长期运行：超过 TTL 后的下一句自动换新上下文；
   * - 进程重启：没有内存时间戳时看**会话文件 mtime**，不会把 12 小时前的
   *   持仓讨论接回来；
   * - 只影响这一段会话（对端 + 模式各一份文件/Agent），别人的上下文不动。
   *
   * 截断 = 归档旧会话文件 + 重置 Agent 内存历史；旧文件保留最多 3 份便于排查。
   */
  const truncateIdleContext = (session: GatewaySession, file: string, cwd: string): void => {
    const policy = readContextPolicy(home);
    if (policy.hours <= 0) return;
    let fileMtime: number | undefined;
    try {
      fileMtime = fs.statSync(file).mtimeMs;
    } catch {
      // 文件不存在：本来就没有历史
    }
    const anchor = Math.max(session.lastActiveAt ?? 0, fileMtime ?? 0);
    if (!shouldTruncateContext(anchor, Date.now(), policy.hours)) {
      if (anchor > 0) session.lastActiveAt = anchor;
      return;
    }
    let archived: string | undefined;
    try {
      archived = archiveSessionFile(file);
      ensureSessionFile(file, cwd);
    } catch (err) {
      log(`上下文截断失败：${err instanceof Error ? err.message : String(err)}`);
      return;
    }
    session.agent?.reset();
    session.lastActiveAt = undefined;
    log(
      `上下文已自动截断（闲置超过 ${policy.hours} 小时）：${session.key.slice(-6)}` +
        (archived ? `，旧会话归档 ${path.basename(archived)}` : ""),
    );
  };

  /**
   * 定时清扫闲置上下文（10 分钟一次）。
   *
   * `truncateIdleContext` 在「下一条消息」时也会跑；加这个定时器是为了**没有人再发消息**时
   * 也真正释放内存里的旧对话（否则一个昨天的长对话会一直占着进程内存）。
   * 只扫有内存历史的会话；刚截断 / 空会话直接跳过，不重复打日志。
   */
  const contextSweep = setInterval(() => {
    for (const session of sessions.values()) {
      if (!session.agent || session.agent.messages.length === 0) continue;
      // 任务进行中绝不截断：一条 15 分钟的长任务可能刚好跨过 TTL
      if ((session.inFlight ?? 0) > 0) continue;
      try {
        truncateIdleContext(
          session,
          sessionFileFor(session.key, session.mode),
          modeSpec(session.mode).cwd,
        );
      } catch (err) {
        log(`上下文清扫失败：${err instanceof Error ? err.message : String(err)}`);
      }
    }
  }, 10 * 60_000);
  contextSweep.unref?.();

  const ensureAgent = (): Agent => {
    const session = rt();
    // 会话文件与模式先算出来：闲置截断要在「恢复旧历史 / 复用已有 Agent」之前判断
    const spec = modeSpec(session.mode);
    const sessionFile = sessionFileFor(session.key, session.mode);
    truncateIdleContext(session, sessionFile, spec.cwd);
    if (session.agent) return session.agent;
    const config = loadConfig();
    const active = activeModelEntry(config);
    if (!active) {
      throw new Error("尚未配置任何模型（先运行 xzh model add）");
    }
    const provider = createProvider(config, active);
    modelLabel = `${active.provider}/${active.model}`;

    /**
     * 事件回调**闭包捕获本会话**，而不是调用 `rt()`。
     *
     * `rt()` 在任务上下文里能拿到正确会话，但保险起见这里直接绑定：即使某个回调
     * 在任务结束后（后台任务完成、异步通知）才触发，也只会写回自己这一份，
     * 不会串到别的对端。
     */
    const events: AgentEvents = {
      onText: (delta) => {
        session.replyBuffer += delta;
      },
      onReasoning: () => undefined,
      onToolStart: (call) => log(`工具 ${call.name}`),
      onToolEnd: (call, result) => {
        const brief = (result.content ?? "").replace(/\s+/g, " ").trim().slice(0, 120);
        if (brief) session.lastToolNote = `${call.name} → ${brief}`;
      },
      onStatus: () => undefined,
      onNotice: (message) => log(`提示 ${message}`),
      // gateway 目前没有交互式确认通道；未来接微信时可以把这里换成「发消息问用户」
      confirm: async (request) => {
        session.deniedNote = `需要确认的操作（${request.tool}）已拒绝：gateway 当前没有交互式确认通道`;
        log(session.deniedNote);
        return false;
      },
      onRoundLimit: async () => false,
    };

    try {
      spec.mode?.bootstrap?.(spec.cwd);
    } catch {
      // 资产释放失败不阻断；工具会自行报环境未就绪
    }
    // 会话持久化：重启后把该对端（当前模式）的历史接回来，而不是从空白开始
    ensureSessionFile(sessionFile, spec.cwd);
    const created = new Agent(provider, config, spec.cwd, events, active, {
      mode: spec.mode,
      autoMemory: true,
      taskLedger: false,
      backgroundJobs: false,
      maxToolRounds: 60,
      sessionFile,
    });
    session.agent = created;
    try {
      const restored = loadSessionMessages(sessionFile);
      if (restored.length > 0) {
        created.restoreSession(restored, sessionFile);
        log(`会话已恢复（${session.key.slice(-6)} / ${restored.length} 条）`);
      }
    } catch (err) {
      log(`会话恢复失败：${err instanceof Error ? err.message : String(err)}`);
    }
    // 重启后恢复到持久化的 btc / a 模式时，后台也要跟着拉起来
    if (spec.mode?.ensureService) {
      void spec.mode
        .ensureService()
        .then((result) => log(result.message))
        .catch((err: unknown) => log(`后台拉起失败：${err instanceof Error ? err.message : String(err)}`));
    }
    state.model = modelLabel;
    state.cwd = spec.cwd;
    writeGatewayState(state, home);
    return created;
  };

  /**
   * 单条消息的墙钟上限。
   *
   * 以前固定 5 分钟：本地模型 + `btc_sync` 这类慢工具很容易跑过，超时后 `run` 回滚、
   * 一个字都没留下，gateway 便输出「本轮没有文本输出，但工具已执行」——
   * 用户看到的是「只查了个价就没了」（2026-11-13 实测）。默认放宽到 15 分钟，
   * 并让超时明确说自己超时（可设 `XZH_GATEWAY_MESSAGE_TIMEOUT_MS` 覆盖）。
   */
  const MESSAGE_TIMEOUT_MS = (() => {
    const raw = Number(process.env.XZH_GATEWAY_MESSAGE_TIMEOUT_MS);
    return Number.isFinite(raw) && raw >= 60_000 ? Math.floor(raw) : 15 * 60_000;
  })();
  const timeoutMinutes = Math.max(1, Math.round(MESSAGE_TIMEOUT_MS / 60_000));

  /**
   * 命令执行的硬上限。
   *
   * `/info` 要拉行情、读后台状态；接口无响应时（或模式刚切完、缓存正在重建）可能拖很久。
   * 以前这条链没有上限也没有兜底：命令一卡，微信端就是**彻底没有回复**，
   * 连「处理失败」都看不到。现在超时与异常都转成一条可读回复。
   */
  const COMMAND_TIMEOUT_MS = 25_000;
  const runCommandGuarded = async (text: string, peer?: string): Promise<string | null> => {
    let timer: NodeJS.Timeout | undefined;
    try {
      const timeout = new Promise<{ timedOut: true }>((resolve) => {
        timer = setTimeout(() => resolve({ timedOut: true }), COMMAND_TIMEOUT_MS);
        timer.unref?.();
      });
      const raced = await Promise.race([
        handleCommand(text, peer).then((reply) => ({ reply })),
        timeout,
      ]);
      if ("timedOut" in raced) {
        log(`命令超时：${text.slice(0, 40)}`);
        return (
          `⏱ 这条命令超过 ${Math.round(COMMAND_TIMEOUT_MS / 1000)} 秒还没完成` +
          `（多半是行情/后台接口无响应），请稍后重试。`
        );
      }
      return raced.reply;
    } catch (err) {
      const message = err instanceof Error ? err.message : String(err);
      log(`命令失败：${text.slice(0, 40)} → ${message}`);
      return `命令执行失败：${message}`;
    } finally {
      if (timer) clearTimeout(timer);
    }
  };

  /**
   * 「能拉的不推」的出口：巡检结论只进未读箱，用户下次说话时在回复尾部给一句提示
   * —— 不占推送额度，也不打断对话。
   *
   * `/xj` 自身不加（它就是把未读取出来）；HTTP `/message` 没有对端概念，也不加。
   */
  const withDigestHint = (reply: string, request: string, target?: string): string => {
    if (!target) return reply;
    if (/^[／/]\s*(xj|cj)\b/i.test(request.trim())) return reply;
    // 普通模式（没有交易模式）**不提示**未读巡检；A/BTC 模式只提示当前模式的未读。
    const scope = digestScopeForMode(rt().mode);
    if (!scope) return reply;
    const hint = digestHint(home, scope);
    return hint ? `${reply}\n\n${hint}` : reply;
  };

  /**
   * 消息处理：**按对端串行、不同对端并发**。
   *
   * - 同一对端的第二条消息必须等第一条跑完：Agent 历史是线性的，交错会互相污染；
   * - 不同对端没有共享状态（Agent / 模式 / 缓冲都在各自的 GatewaySession 上），
   *   所以可以同时跑 —— 一条 15 分钟的 BTC 巡检不该把另一个人的 `/info` 堵住。
   *
   * 两个任务级上下文：
   * - `taskStore`：这条消息属于哪个会话（命令与事件回调都用 `rt()` 取）；
   * - `withBtcRole`：这条消息是实盘还是模拟盘。btc 工具读任务上下文而不是进程环境变量，
   *   否则两个角色并发时账本会串（这是并发的硬前提）。
   */

  /** 临时白名单（环境变量）：让「还没进 users.json 的号」先能用，长期名单仍以 users.json 为准 */
  const allowedUsersEnv = (process.env.XZH_WEIXIN_ALLOWED_USERS ?? "")
    .split(",")
    .map((item) => item.trim())
    .filter(Boolean);

  /**
   * 解析一个微信用户的角色（`users.json` 为准）。
   *
   * 升级兼容：`users.json` 还是空的时候按旧行为放行 ——
   * 「扫码登录的那个号」与 `XZH_WEIXIN_ALLOWED_USERS` 里的人算管理员，
   * 否则老用户升级完会发现自己被关在门外。
   * 一旦名单里有内容，**没登记的人一律拒绝**（含白名单以外的人）。
   */
  const roleForPeer = (peer: string, accountId?: string): WeixinRole | null => {
    const users = loadUsers(home);
    const role = roleOf(peer, home, accountId);
    if (role) return role;
    if (users.length > 0) return null;
    const ownAccount = accounts.find((item) => item.userId === peer);
    if (ownAccount) return "admin";
    if (allowedUsersEnv.includes(peer)) return "admin";
    // 连 userId 都没拿到（iLink 偶尔不返回）：只能整体放行，否则谁都进不来
    if (accounts.every((item) => !item.userId)) return "admin";
    return null;
  };

  const queues = createPeerQueues();
  /**
   * 客户自动应答器（`/s` / `/jf` / `/jfmx` + 余额说明）。
   *
   * 限流状态在进程内按 wxid 记：普通消息 1 分钟一次、命令 10 秒一次。
   * 与 Agent 完全无关 —— 客户消息永远不会进模型。
   */
  const customerResponder = createCustomerResponder();
  const handleMessage = (text: string, peer?: string, role?: WeixinRole): Promise<string> => {
    const session = sessionFor(peer);
    // HTTP /message 没有对端，按管理员处理（带令牌 = 本机主人）
    const effective: WeixinRole = role ?? (peer ? roleForPeer(peer) ?? "crm" : "admin");
    return queues.run(session.key, () =>
      taskStore.run(session, async () => {
        session.inFlight = (session.inFlight ?? 0) + 1;
        activeSession = session; // 仅用于 /health、状态展示等任务外只读场景
        const btcRole: BtcRole =
          session.mode?.name === "btc" ? (session.mode.paper ? "paper" : "live") : "live";
        // env 只是兼容兜底（feed 标签等）；正确性由任务上下文保证。
        // 非 btc 会话不要写它 —— 否则会在别人跑 btc 巡检时把角色改成 live。
        if (session.mode?.name === "btc") applyRoleEnv(session.mode);
        try {
          return await withBtcRole(btcRole, () => runMessage(text, peer, session, effective));
        } finally {
          // 无论成功失败都算一次对话：闲置计时从「最后一次交互」起算
          session.inFlight = Math.max(0, (session.inFlight ?? 1) - 1);
          session.lastActiveAt = Date.now();
        }
      }),
    );
  };

  /** 单条消息的实际处理（在会话 + 角色上下文里执行） */
  const runMessage = async (
    text: string,
    peer: string | undefined,
    session: GatewaySession,
    role: WeixinRole,
  ): Promise<string> => {
    /**
     * 纯推送客户（`a` / `btc`）：**不进模型**，只回积分说明或执行客户命令。
     *
     * 返回空串 = 本轮不回复（1 分钟 / 10 秒限流），频道侧会跳过投递。
     * 放在最前面：客户消息不该碰会话、模式、Agent，也不该留下对话历史。
     */
    if (isCustomerRole(role)) {
      if (!peer) return "";
      const before = findCustomer(peer, getCrmHome())?.status;
      const reply = customerResponder({ text, wxid: peer, segment: role }) ?? "";
      const after = findCustomer(peer, getCrmHome())?.status;
      if (reply && before === "active" && after === "paused") {
        // 暂停要立刻生效：队列里还没发出去的成交不再补发（已在飞的那条撤不回来）
        outbox?.dropPending(peer, "trade");
      }
      return reply;
    }

    // 每轮都从空白开始：上一轮的兜底文案（尤其 lastToolNote）不能串到这一轮
    rt().replyBuffer = "";
    rt().deniedNote = "";
    rt().lastToolNote = "";

    /**
     * 客户管理角色：锁死在客户管理模式。
     *
     * 每次进来都强制回到 crm，而不是只在首次设置 —— 否则他在上一轮说过「/a」
     * 或重启前留下的模式状态，会让这一轮又跑进 A 股目录。
     * 与旧 `chat` 的区别：不再回 gateway 目录闲聊，而是进 `.xzh_crm` 做客户运营。
     */
    if (role === "crm" && session.mode?.name !== "crm") {
      // 只锁**这个会话**：不动全局模式，否则管理员正在跑 /btc 时会被客户一句消息踢出去
      const spec = modeSpec({ name: "crm" });
      session.agent?.setMode(undefined);
      if (session.agent && path.resolve(session.agent.getCwd()) !== path.resolve(spec.cwd)) {
        session.agent.setCwd(spec.cwd);
      }
      if (spec.mode && session.agent) session.agent.setMode(spec.mode);
      try {
        spec.mode?.bootstrap?.(spec.cwd);
      } catch {
        // 资产释放失败不阻断
      }
      // 会话文件跟着模式走：否则客户管理的对话会写进 A 股 / btc 的 JSONL
      const crmFile = ensureSessionFile(sessionFileFor(session.key, { name: "crm" }), spec.cwd);
      session.agent?.useSessionFile(crmFile);
      session.mode = { name: "crm" };
      if (peer) writePeerMode(peer, session.mode, home);
      log(`客户管理角色 ${peer?.slice(-6) ?? "?"}：已进入客户管理模式（${spec.cwd}）`);
    }
    if (role === "crm") {
      const denied = crmRoleDenial(text);
      if (denied) return denied;
    }

    // btc 模式：先确保网络引导跑完（首次会探直连 / 找本机代理，之后立即返回）
    if (session.mode?.name === "btc") await ensureBtcNetworkOnce();

    // 微信：恢复该对端上次使用的模式；没有记录时沿用当前模式并记住
    if (peer) {
      const saved = readPeerModes(home).modes[peer];
      if (saved && !sameGatewayMode(saved, session.mode)) applyGatewayMode(saved, peer);
      else writePeerMode(peer, session.mode, home);
    }

    // `/btc` / `/a` / `/xzh` 这类命令不进入对话历史，也不调用模型
    const commandReply = await runCommandGuarded(text, peer);
    if (commandReply !== null) {
      log(`命令回复 ${text.slice(0, 40)}：${commandReply.length} 字`);
      return withDigestHint(commandReply, text, peer);
    }

    const runner = ensureAgent();
    let timedOut = false;
    const controller = new AbortController();
    const timer = setTimeout(() => {
      timedOut = true;
      controller.abort();
    }, MESSAGE_TIMEOUT_MS);
    try {
      await runner.run(text, controller.signal);
    } finally {
      clearTimeout(timer);
    }
    if (timedOut) {
      const partial = rt().replyBuffer.trim();
      const done = rt().lastToolNote ? `已完成的最后一步：${rt().lastToolNote}` : "";
      return partial
        ? `${partial}\n\n[⏱ 本轮超过 ${timeoutMinutes} 分钟，已中断${done ? `；${done}` : ""}]`
        : `⏱ 本轮超过 ${timeoutMinutes} 分钟，已中断。${done ? `${done}。` : ""}` +
            `可以让我只做其中一步（例如「只查价格」「只跑一次巡检」），或把任务拆小。`;
    }
    const reply =
      rt().replyBuffer.trim() ||
      (rt().lastToolNote
        ? `（本轮没有文本输出，但工具已执行：${rt().lastToolNote}）`
        : "（本轮没有文本输出；可能是模型超时或工具轮数用尽，请重试一次）");
    return withDigestHint(
      rt().deniedNote ? `${reply}\n\n[${rt().deniedNote}]` : reply,
      text,
      peer,
    );
  };

  const server = createServer(async (req, res) => {
    const url = req.url ?? "/";
    try {
      if (req.method === "GET" && (url === "/health" || url === "/")) {
        json(res, 200, {
          ok: true,
          pid: process.pid,
          uptimeSec: Math.round(process.uptime()),
          version: VERSION,
          model: modelLabel || null,
          mode: rt().mode?.name ?? "xzh",
          cwd: modeSpec(rt().mode).cwd,
          lastError: lastError ?? null,
          pushBlocked: state.pushBlocked ?? null,
          // 微信频道上下文自动截断：0 = 关闭；默认 6 小时（xzh gateway context 可改）
          contextTtlHours: readContextPolicy(home).hours,
        });
        return;
      }

      if (req.method === "POST" && url === "/message") {
        if (!authorizeRequest(req, httpToken)) {
          json(res, 401, {
            ok: false,
            error: "缺少或错误的令牌：请带 Authorization: Bearer <run/http-token>",
          });
          return;
        }
        const raw = await readBody(req);
        let text = "";
        try {
          const parsed = JSON.parse(raw) as { text?: unknown };
          text = typeof parsed.text === "string" ? parsed.text.trim() : "";
        } catch {
          json(res, 400, { ok: false, error: "请求体必须是 JSON：{ \"text\": \"...\" }" });
          return;
        }
        if (!text) {
          json(res, 400, { ok: false, error: "text 不能为空" });
          return;
        }
        try {
          const reply = await handleMessage(text);
          json(res, 200, { ok: true, reply, model: modelLabel || null });
        } catch (err) {
          lastError = err instanceof Error ? err.message : String(err);
          state.lastError = lastError;
          writeGatewayState(state, home);
          json(res, 503, { ok: false, error: lastError });
        }
        return;
      }

      /**
       * 客户通知入口（客户管理模式 / `xzh crm notify` 用）。
       *
       * 只接受**已登记客户**的 wxid：这条接口不负责“给任意微信发消息”，
       * 否则令牌一旦泄漏就成了群发器。投递仍然走出站队列（窗口 / 频控 / 退避 / 转未读）。
       */
      if (req.method === "POST" && url === "/notify") {
        if (!authorizeRequest(req, httpToken)) {
          json(res, 401, { ok: false, error: "缺少或错误的令牌" });
          return;
        }
        const raw = await readBody(req);
        let parsed: { text?: unknown; wxids?: unknown; kind?: unknown; allowPaused?: unknown };
        try {
          parsed = JSON.parse(raw) as typeof parsed;
        } catch {
          json(res, 400, { ok: false, error: "请求体必须是 JSON：{ \"text\": \"...\", \"wxids\": [...] }" });
          return;
        }
        const text = typeof parsed.text === "string" ? parsed.text.trim() : "";
        const wxids = Array.isArray(parsed.wxids)
          ? parsed.wxids.filter((item): item is string => typeof item === "string" && Boolean(item.trim()))
          : [];
        if (!text || wxids.length === 0) {
          json(res, 400, { ok: false, error: "text 与 wxids 都不能为空" });
          return;
        }
        if (!outbox) {
          json(res, 503, { ok: false, error: "微信频道未启动（先 xzh wechat 登录，再 xzh gateway restart）" });
          return;
        }
        const kind: "trade" | "notice" = parsed.kind === "trade" ? "trade" : "notice";
        // 手动单发允许发给已暂停客户（否则「你已暂停，请充值」这类说明发不出去）；群发不带这个标记
        const allowPaused = parsed.allowPaused === true;
        const skipped: Array<{ wxid: string; reason: string }> = [];
        // 与成交推送共用同一套占用规则：已排队未送达的条数也要占余额
        const pending = kind === "trade" ? pendingTradeSpend() : new Map<string, number>();
        let queued = 0;
        for (const wxid of [...new Set(wxids.map((item) => item.trim()))]) {
          const customer = findCustomer(wxid, getCrmHome());
          if (!customer) {
            skipped.push({ wxid, reason: "未登记为客户" });
            continue;
          }
          if (customer.status !== "active" && !allowPaused) {
            skipped.push({ wxid, reason: "已暂停" });
            continue;
          }
          if (kind === "trade") {
            const reserved = pending.get(wxid) ?? 0;
            const need = tradePointCost();
            if (customer.points - reserved < need) {
              skipped.push({
                wxid,
                reason: `积分不足（${customer.points} 分，队列中已占用 ${reserved}）`,
              });
              continue;
            }
            pending.set(wxid, reserved + need);
          }
          outbox.enqueue({
            text,
            kind,
            peer: wxid,
            accountId: customer.accountId,
            deadline:
              kind === "trade"
                ? new Date(Date.now() + TRADE_PUSH_DEADLINE_MS).toISOString()
                : undefined,
          });
          queued += 1;
        }
        log(`客户通知：入队 ${queued} 位，跳过 ${skipped.length} 位（${kind}）`);
        json(res, 200, {
          ok: queued > 0,
          queued,
          skipped,
          ...(queued > 0 ? {} : { error: "没有可发送的客户" }),
        });
        return;
      }

      if (req.method === "POST" && url === "/shutdown") {
        // 能关服务就等于能让用户失联，同样要令牌
        if (!authorizeRequest(req, httpToken)) {
          json(res, 401, { ok: false, error: "缺少或错误的令牌" });
          return;
        }
        json(res, 200, { ok: true, stopping: true });
        setTimeout(() => void shutdown(0), 50);
        return;
      }

      json(res, 404, { ok: false, error: "未知路径（/health、/message、/notify、/shutdown）" });
    } catch (err) {
      json(res, 500, { ok: false, error: err instanceof Error ? err.message : String(err) });
    }
  });

  server.on("error", (err) => {
    lastError = `监听 127.0.0.1:${port} 失败：${err.message}`;
    state.lastError = lastError;
    writeGatewayState(state, home);
    log(lastError);
    cleanup();
    process.exit(1);
  });

  /**
   * 全部微信频道：**一个 bot 账号一条**。
   *
   * 多账号不是「同一份数据开多个口」：每个账号有自己的 token、游标与会话窗口，
   * 出站时再按对端选频道（谁认识这个人就用谁发），否则会拿 A 号 token 给 B 号的好友发消息。
   */
  /**
   * 成交推送的投递时限。
   *
   * 10 分钟是「客户刚好在线」的量级：iLink 的主动推送窗口本身也是 10 分钟，
   * 超过这个时长的成交已经不是「实时提醒」了，留在 `/cj` 里比反复撞墙更划算。
   */
  const TRADE_PUSH_DEADLINE_MS = 10 * 60_000;

  const channels: WeixinChannel[] = [];
  /**
   * 已登录的 bot 账号。
   *
   * 会随 `accounts.json` 变化刷新（见账号看护）：扫码加号后不必重启 ——
   * 否则用户会撞上「刚加完号发消息没反应」，因为那个账号根本没有人轮询。
   */
  let accounts: WeixinAccount[] = loadAccounts(home);
  let feed: FeedForwarder | null = null;
  let outbox: Outbox | null = null;

  /** 启动一个 bot 账号的频道（幂等：已启动的跳过） */
  const startOneChannel = (account: WeixinAccount): void => {
    if (channels.some((channel) => channel.accountId === account.accountId)) return;
    const channel = startWeixinChannel({
      home,
      account,
      log,
      // 白名单环境变量保留为「临时授权」，长期名单在 users.json
      allowedUsers: allowedUsersEnv,
      roleOf: (peer) => roleForPeer(peer, account.accountId),
      // 与 HTTP /message 共用同一条串行队列：同一个 Agent 实例不能并发
      onMessage: (text, peer, role) => handleMessage(text, peer, role),
      // 回复也走同一个出口：与成交推送共享排序、窗口与退避策略
      deliver: (peer, text) => outbox!.enqueueReply(peer, text),
      // 入站消息 = 会话窗口刷新：放开该对端的退避并补发积压
      onInbound: (peer) => outbox!.markInbound(peer),
    });
    channels.push(channel);
    // 这个账号绑定的就是 account.userId 那个微信号：账号刚可用时清掉该对端此前
    // 因「没有可用 bot 账号」累积的拒收退避，立即补发积压消息（不伪造最近入站）。
    if (account.userId && outbox) outbox.wakePeer(account.userId);
    log(
      `微信频道已启动 account=${account.accountId}${account.label ? `（${account.label}）` : ""}`,
    );
  };

  /**
   * 选一条能发给该对端的频道。
   *
   * 优先级：**指定的账号**（`accountId`，来自权限里的「生效范围」）→
   * 「认识这个人」的账号 → 全部账号依次兜底。
   * 指定账号优先是硬要求：拿别的 bot 的 token 发，iLink 会拒收，
   * 一次成交就在日志里留一条假的「未送达」，还会把对端误标成退避中。
   */
  const sendViaWeixin = async (
    peer: string | undefined,
    text: string,
    accountId?: string,
  ): Promise<{ ok: boolean; error?: string }> => {
    if (channels.length === 0) return { ok: false, error: "微信频道未启动" };
    const target = peer || channels[0]?.lastPeer;
    if (!target) return { ok: false, error: "没有可发送的对端（微信还没有过会话）" };

    if (accountId) {
      const pinned = channels.find((channel) => channel.accountId === accountId);
      if (pinned) return pinned.sendTo(target, text);
      // 指定的账号已经删了：宁可回落到「谁认识谁发」，也不要整条消息发不出去
      log(`微信：指定的账号 ${accountId} 不存在，回落到按对端选择频道`);
    }

    const known = channels.filter((channel) => channel.knows(target));
    const candidates = known.length > 0 ? known : channels;
    let last: { ok: boolean; error?: string } = { ok: false, error: "没有可用的微信频道" };
    for (const channel of candidates) {
      last = await channel.sendTo(target, text);
      if (last.ok) return last;
    }
    return last;
  };

  const sendViaWeixinImage = async (
    peer: string | undefined,
    media: { mime: string; data: string },
    accountId?: string,
  ): Promise<{ ok: boolean; error?: string }> => {
    if (channels.length === 0) return { ok: false, error: "微信频道未启动" };
    const target = peer || channels[0]?.lastPeer;
    if (!target) return { ok: false, error: "没有可发送的对端（微信还没有过会话）" };
    const image = Buffer.from(media.data, "base64");
    if (image.length === 0) return { ok: false, error: "图片内容为空" };

    if (accountId) {
      const pinned = channels.find((channel) => channel.accountId === accountId);
      if (pinned) return pinned.sendImage(target, image);
      log(`微信：指定的账号 ${accountId} 不存在，回落到按对端选择频道`);
    }
    const known = channels.filter((channel) => channel.knows(target));
    const candidates = known.length > 0 ? known : channels;
    let last: { ok: boolean; error?: string } = { ok: false, error: "没有可用的微信频道" };
    for (const channel of candidates) {
      last = await channel.sendImage(target, image);
      if (last.ok) return last;
    }
    return last;
  };

  gatewayMedia = createGatewayMediaSender({
    getOutbox: () => outbox,
    sendTextDirect: async (peer, text, accountId) => sendViaWeixin(peer, text, accountId),
    sendImageDirect: async (peer, media, accountId) => sendViaWeixinImage(peer, media, accountId),
    log,
  });

  notifyPeerText = async (peer, text) => {
    try {
      if (outbox) await outbox.enqueueReply(peer, text);
      else await sendViaWeixin(peer, text);
    } catch (err) {
      log(`通知管理员失败：${err instanceof Error ? err.message : String(err)}`);
    }
  };

  /**
   * 按角色分发推送。
   *
   * 客户只该看到「钱动了」：A 股成交给管理员 + A 股客户，BTC 成交给管理员 + BTC 客户，
   * 巡检 / 通知只给管理员。没有收件人时**不静默丢弃**——写进日志，
   * 否则「配置了客户却一条没收到」会变成无解的谜题。
   */
  /**
   * 队列里还没送达的成交条数（按对端）。
   *
   * 为什么门控要看它：成交密集时一秒能来好几条，若只看「余额 > 0」，
   * 1 分的客户会被同时放进 3 条推送 —— 送达后只扣得动 1 分，另外 2 条白送。
   * 这里把「已排队未送达」也算作占用，保证发出去的条数不超过余额。
   */
  const pendingTradeSpend = (): Map<string, number> => {
    const counts = new Map<string, number>();
    const cost = tradePointCost();
    try {
      for (const item of readOutbox(home)) {
        if (item.kind !== "trade" || !item.peer) continue;
        // 按**积分**占用：一条气泡可能含多条成交（units），只数「消息条数」会让
        // 余额 1 分的客户收下 4 条成交、只扣 1 分。
        counts.set(item.peer, (counts.get(item.peer) ?? 0) + cost * (item.units ?? 1));
      }
    } catch {
      // 队列文件读不到：按「没有积压」处理，不能因此一条都不发
    }
    return counts;
  };

  const pushToPeers = (
    text: string,
    kind: "trade" | "inspect" | "notice",
    source: PushSource,
    units = 1,
    mode?: DigestMode,
  ): void => {
    const users = loadUsers(home);
    const fallback = accounts.map((item) => item.userId).filter((id): id is string => Boolean(id));
    const pending = kind === "trade" ? pendingTradeSpend() : new Map<string, number>();
    const targets = pushRecipients(source, users, fallback).filter((target) => {
      // 积分门控只作用于**交易信息**：巡检、通知不扣分也不受余额限制。
      // 管理员不在客户表里，`canReceiveTrade` 对他们恒为放行。
      if (kind !== "trade") return true;
      const decision = canReceiveTrade(target.wxid, getCrmHome());
      if (!decision.allowed) {
        log(
          `微信：客户 ${target.wxid.slice(-6)} ${decision.reason}，跳过 ${source} 交易推送` +
            `（充值：xzh crm points <wxid> +N）`,
        );
        return false;
      }
      const reserved = pending.get(target.wxid) ?? 0;
      const need = tradePointCost() * Math.max(1, units);
      if (decision.customer && decision.customer.points - reserved < need) {
        log(
          `微信：客户 ${target.wxid.slice(-6)} 余额 ${decision.customer.points} 分、` +
            `队列中已占用 ${reserved} 分，本条需要 ${need} 分，不再占用`,
        );
        return false;
      }
      pending.set(target.wxid, reserved + need);
      return true;
    });
    if (targets.length === 0) {
      log(`微信：${source} 推送没有收件人（用 xzh wechat 添加管理员 / 客户，或给客户充值积分）`);
      return;
    }
    for (const target of targets) {
      outbox!.enqueue({
        text,
        kind,
        peer: target.wxid,
        accountId: target.accountId,
        // 成交类给 10 分钟窗口：期间反复撞墙最伤号，到点转未读箱（`/cj` 拉）
        deadline:
          kind === "trade"
            ? new Date(Date.now() + TRADE_PUSH_DEADLINE_MS).toISOString()
            : undefined,
        // 成交批量合并时带上条数：送达后按「条」扣分，不按「气泡」
        units: kind === "trade" ? Math.max(1, Math.trunc(units)) : undefined,
        // 未送达转未读箱时保留模式（`/cj` 只取当前模式）
        mode: mode ?? (source === "a" ? "a" : source === "btc" ? "btc" : undefined),
      });
    }
  };

  server.listen(port, "127.0.0.1", () => {
    log(`gateway 已启动 pid=${process.pid} port=${port} cwd=${home}`);
    logEvent("gateway.start", { port, home });
    // 启动即写一次状态：`xzh gateway` 的等待逻辑靠它判断「起来了」
    writeGatewayState(state, home);

    // 微信频道：登录过才启动（没登录不该在日志里刷重试）
    if (accounts.length > 0) {
      // 出站队列先建：send 通过闭包调用 channel（channel 要在拿到 outbox 之后才能注入 deliver）
      outbox = startOutbox({
        gatewayHome: home,
        capabilities: WEIXIN_CAPABILITIES,
        log,
        // 成交推送不带 peer：入队时就落到「最近对话的对端」，否则窗口判定会错位
        defaultPeer: () => channels[0]?.lastPeer,
        send: async (peer, text, accountId) => sendViaWeixin(peer, text, accountId),
        sendImage: async (peer, media, accountId) =>
          sendViaWeixinImage(peer, media, accountId),
        // 交易信息**送达后**按条扣积分：入队时扣会把没送出去的也计费
        onDelivered: (message) => {
          if (message.kind !== "trade") return;
          const units = Math.max(1, Math.trunc(message.units ?? 1));
          const result = recordTradePush(message.peer ?? "", getCrmHome(), units);
          if (!result.ok) {
            log(`积分扣减失败（${message.peer?.slice(-6) ?? "?"}）：${result.error ?? "未知原因"}`);
            return;
          }
          if (result.customer) {
            const charged = result.charged ?? units;
            log(
              `客户 ${result.customer.wxid.slice(-6)} 接收交易信息 ${units} 条，` +
                `扣 ${tradePointCost() * charged} 分，余 ${result.customer.points}` +
                (charged < units ? `（余额不足，少扣 ${units - charged} 条）` : ""),
            );
          }
        },
        // 队列满（含成交推送）时兜底落到未读箱：宁可让用户 `/xj` 拉，也不要静默丢弃
        onDigest: ({ kind, text, reason, mode }) => {
          if (kind === "trade") {
            // 成交没送出去：留在 `/cj` 能拉到的箱子里，而不是静默丢弃
            appendDigest(home, {
              source: reason ? `成交未送达（${reason}）` : "成交未送达",
              text,
              kind: "trade",
              mode,
            });
            return;
          }
          appendDigest(home, {
            source: kind === "notice" ? "通知" : "巡检",
            text,
            kind: "inspect",
            mode,
          });
        },
        // 推送通道被服务端拒收 / 恢复时写进状态文件：`xzh gateway status` 直接可见
        onBlocked: (reason) => {
          if (reason) state.pushBlocked = reason;
          else delete state.pushBlocked;
          try {
            writeGatewayState(state, home);
          } catch {
            // 状态写失败不影响推送本身
          }
        },
      });

      for (const account of accounts) startOneChannel(account);
      log(`微信频道已启动 ${channels.length} 个账号`);

      // 巡检内容转发：btc 后端结论 / 错误、A 股选股 / 买卖
      feed = startFeedForwarder({
        gatewayHome: home,
        log,
        send: async (text, kind, source, units, mode) => {
          pushToPeers(text, kind ?? "inspect", source ?? "inspect", units, mode);
          return true;
        },
      });

      // 巡检内容不再主动推送（用户设定）：历史积压的未读留在未读箱里，
      // 由用户发 /xj 拉取 —— 启动时**不要**再自动补发，否则又变成「主动推巡检」。
      const pendingUnread = digestCount(home);
      if (pendingUnread > 0) {
        log(`未读巡检 ${pendingUnread} 条（不主动推送，用户发送 /xj 拉取）`);
      }
      const pendingTrades = digestCount(home, "trade");
      if (pendingTrades > 0) {
        log(`未送达成交 ${pendingTrades} 条（用户发送 /cj 拉取）`);
      }

      const users = loadUsers(home);
      // 权限表里的 A股 / BTC 客户 → 客户表（积分余额）。只补不删：余额不能因为
      // 「改了一次权限」就消失；删除客户必须走 crm_remove / xzh crm remove。
      const synced = syncCustomersFromRoles(
        users
          .filter((user) => user.role === "a" || user.role === "btc")
          .map((user) => ({
            wxid: user.wxid,
            name: user.name,
            role: user.role as CrmSegment,
            accountId: user.accountId,
          })),
        getCrmHome(),
      );
      if (synced.added > 0 || synced.updated > 0) {
        log(`客户表已同步：新增 ${synced.added} 位，更新 ${synced.updated} 位（${getCrmHome()}）`);
      }
      if (users.length === 0) {
        log("微信权限：users.json 为空，暂按旧行为放行（建议 xzh wechat → 用户与用户类型 添加管理员）");
      }
    } else {
      log("微信未登录（要接微信请运行 xzh wechat）");
    }
  });

  const heartbeat = setInterval(() => {
    state.updatedAt = new Date().toISOString();
    try {
      writeGatewayState(state, home);
    } catch (err) {
      log(`写状态失败：${err instanceof Error ? err.message : String(err)}`);
    }
  }, 30_000);
  heartbeat.unref();

  // 关键：SIGHUP 不退出。关终端 / SSH 断线时 shell 会发它，
  // 常驻服务被「关窗口」带走就等于没有常驻。
  process.on("SIGHUP", () => log("收到 SIGHUP，继续运行"));

  let closing = false;

  /**
   * 账号看护：`accounts.json` 变了就增删频道，**不必重启**。
   *
   * 为什么需要：以前只在启动时读一次账号，扫码加完号立刻发消息是「完全没反应」——
   * 那个账号根本没有长轮询，消息连拉取都没发生，日志里一行都不会有，
   * 用户只能猜是权限、网络还是程序坏了。3 秒一次 stat 两个小文件，成本可以忽略；
   * `/new` 绑定成功时会主动调一次 `refreshWeixinAccounts`，不必等下一轮。
   */
  refreshWeixinAccounts = () => {
    if (closing || !outbox) return;
    let list: WeixinAccount[];
    try {
      list = loadAccounts(home);
    } catch {
      return; // 读到一半被换文件：下一轮再来
    }
    const ids = new Set(list.map((account) => account.accountId));
    for (const account of list) startOneChannel(account);
    for (const channel of [...channels]) {
      if (ids.has(channel.accountId)) continue;
      channel.stop();
      const index = channels.indexOf(channel);
      if (index >= 0) channels.splice(index, 1);
      log(`微信频道已停止 account=${channel.accountId}（账号已从配置移除）`);
    }
    accounts = list;
  };
  const accountWatcher = setInterval(refreshWeixinAccounts, 3_000);
  accountWatcher.unref();

  const cleanup = (): void => {
    clearInterval(contextSweep);
    try {
      fs.rmSync(paths.lockFile, { force: true });
    } catch {
      // ignore
    }
    try {
      fs.rmSync(paths.stateFile, { force: true });
    } catch {
      // ignore
    }
  };

  const shutdown = async (code: number): Promise<void> => {
    if (closing) return;
    closing = true;
    log("gateway 正在退出");
    /**
     * 退出看门狗：`systemctl stop` / `xzh gateway stop` 只等几秒就会判「没退出」，
     * 所以 shutdown 的每一步都不能无限等。卡住时强制结束进程，让停止/重启有确定性结果。
     */
    const forceExit = setTimeout(() => {
      log("gateway 退出超时，强制结束");
      cleanup();
      process.exit(code);
    }, 10_000);
    forceExit.unref();
    feed?.stop();
    outbox?.stop();
    clearInterval(accountWatcher);
    for (const channel of channels) channel.stop();
    /**
     * 关闭 HTTP 服务时**不能只等 `server.close()`**：
     * keep-alive 连接会让回调永远不触发，SIGTERM 于是「提交了但进程不动」。
     * 先关空闲连接；还有在飞请求（正在跑的 `/message`）就最多等 2 秒再强断。
     */
    await new Promise<void>((resolve) => {
      let finished = false;
      const finish = (): void => {
        if (finished) return;
        finished = true;
        resolve();
      };
      server.close(() => finish());
      server.closeIdleConnections();
      setTimeout(() => {
        server.closeAllConnections();
        finish();
      }, 2_000);
    });
    clearTimeout(forceExit);
    cleanup();
    process.exit(code);
  };

  /**
   * 兜底异常：**先落盘再退出**。
   *
   * 出站队列与会话都是增量落盘的，退出不会丢已确认的内容；而带着未知状态继续跑
   * 可能把同一轮巡检推两遍、或让会话状态错乱。systemd（`Restart=always`）会拉起，
   * 手工启动时用户能看到日志。
   */
  process.on("unhandledRejection", (reason) => {
    log(`未处理的 Promise 拒绝：${reason instanceof Error ? reason.stack ?? reason.message : String(reason)}`);
    logEvent("gateway.error", {
      kind: "unhandled-rejection",
      message: reason instanceof Error ? reason.message : String(reason),
    });
  });
  process.on("uncaughtException", (err) => {
    log(`未捕获异常：${err.stack ?? err.message}`);
    logEvent("gateway.error", { kind: "uncaught-exception", message: err.message });
    void shutdown(1);
  });

  process.on("SIGTERM", () => void shutdown(0));
  process.on("SIGINT", () => void shutdown(0));
  // 兜底：任何意外退出路径都别留下锁文件（否则下次启动要人工删）
  process.on("exit", cleanup);
}

/** 供测试与工具复用：当前 gateway 的日志尾部 */
export function tailGatewayLog(home = gatewayHome(), lines = 20): string {
  try {
    const file = path.join(gatewayPaths(home).logFile);
    const text = fs.readFileSync(file, "utf8").trimEnd().split("\n");
    return text.slice(-lines).join("\n");
  } catch {
    return "";
  }
}
