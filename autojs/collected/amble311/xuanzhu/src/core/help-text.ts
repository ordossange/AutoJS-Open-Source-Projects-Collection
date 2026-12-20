import { ansi } from "../utils/ansi";

/** `/help` 能识别的模式（普通模式 = 不传） */
export type HelpMode = "a" | "btc" | "crm";

export type HelpSurface = "tui" | "gateway";

/**
 * 玄猪的内置命令帮助，TUI（`/help`）与 gateway（微信里的 `/help`）共用。
 *
 * **严格按当前模式过滤**（2026-12-20）：
 * - 普通模式：只列普通模式真正可用的命令（模式专属命令不出现 —— 进入 /a /btc /crm
 *   后各模式自己的 `/help` 会列出它们）；
 * - a / btc / crm 模式：只列该模式专属命令 + 通用命令 + 界面命令；
 * - gateway（微信）：再剔除仅终端可用的命令（`/feed` `/copy` `/thinking` 等，
 *   它们走 TUI 的 / 或只在终端有意义），且不给 CLI / 快捷键段。
 *
 * 放在这里而不是各模式里：TUI 与微信两处必须一致；模式只提供「有哪些命令」，
 * 文案仍集中一份。
 *
 * 行内含 ANSI 转义；纯文本渠道（微信）发送前需要自行 strip。
 */
export function commandHelpLines(
  mode?: HelpMode | string | null,
  surface: HelpSurface = "tui",
): string[] {
  if (!mode || !Object.prototype.hasOwnProperty.call(MODE_HELP, mode)) {
    return normalHelpLines(surface);
  }
  return modeHelpLines(mode as HelpMode, surface);
}

/** 微信侧（gateway）不存在的命令：仅终端可用（与 gateway TUI_ONLY 表一致） */
const GATEWAY_HIDDEN = new Set([
  "clear",
  "copy",
  "image",
  "mouse",
  "term",
  "device",
  "feed",
  "focus",
  "resume",
  "init",
  "undo",
  "exit",
  "thinking",
]);

/** 一行帮助对应的命令名（没有则返回 ""）：`  /foo ...` → `foo` */
function lineCommand(line: string): string {
  const match = /^\s+\/([a-z_-]+)/i.exec(line);
  return match ? match[1].toLowerCase() : "";
}

/** 按渠道过滤帮助行：gateway 剔掉仅终端可用的命令 */
function filterForSurface(lines: string[], surface: HelpSurface): string[] {
  if (surface === "tui") return lines;
  return lines.filter((line) => {
    const name = lineCommand(line);
    return !name || !GATEWAY_HIDDEN.has(name);
  });
}

/** 所有模式都能用的命令（模式帮助的尾部） */
const GENERIC_HELP = [
  "  /help          显示当前模式的帮助",
  "  /model [编号|id|模型名]  查看 / 切换当前模型",
  "  /reset         重置对话上下文",
  "  /compact [deep]  将旧历史压缩成摘要",
  "  /context [N]   查看 / 设置上下文窗口（自动 4:1 分配输入输出）",
  "  /usage         查看 token 用量",
  "  /tools         列出本轮发给模型的工具",
  "  /memory        查看项目记忆",
  "  /xzh           退出专用模式，回到进入前的项目目录",
];

const TUI_HELP = [
  "  /clear 清屏 · /copy 复制 · /image 图片 · /term 终端 · /undo 撤销 · /exit 退出",
];

const MODE_HELP: Record<HelpMode, { title: string; lines: string[]; cli?: string }> = {
  a: {
    title: "A 股模式",
    lines: [
      "  /info          右侧面板详情（账户 / 持仓 / 挂单 / 风控）",
      "  /watch         A 股自选池列表（别名 /watchlist）",
      "  /wakeup        查看监控规则与叫醒条件（别名 /monitor）",
      "  /pause [resume|status]  暂停 / 恢复巡检与模拟交易（进程仍在）",
      "  /start        启动 A 股后台服务（巡检 / 监控 / 模拟交易）",
      "  /stop         关闭 A 股后台服务",
      "  /restart      重启 A 股后台服务",
      "  /tr [N|all]   查看模拟盘交易记录（成交 / 挂单 / 持仓）",
      "  /xj [N|all]   拉取当前 A 股模式的未读巡检消息（后台结论 / 选股 / 拒单记录）",
      "  /cj [N|all]   拉取当前模式未送达的成交推送",
      "  /reset a      重置 A 股模拟盘账本（持仓 / 成交 / 挂单 / 风控）",
    ],
    cli: "  xzh a status|start|stop|pause|settings|fk   命令行同款操作",
  },
  btc: {
    title: "BTC 模式",
    lines: [
      "  /info          右侧面板详情（账户 / 持仓 / 风控 / 排期）",
      "  /feed          开关后台巡检过程流（思考 / 工具调用实时显示）",
      "  /wakeup        查看监控规则与叫醒条件（别名 /monitor）",
      "  /pause [resume|status]  暂停 / 恢复巡检与交易（进程仍在）",
      "  /start        启动当前角色的后台",
      "  /stop         停止当前角色的后台",
      "  /restart      重启当前角色的后台",
      "  /tr [N|all]   查看交易记录（实盘 = 本机动作账本；模拟盘 = 模拟账本）",
      "  /xj [N|all]   拉取当前 BTC 模式的未读巡检消息",
      "  /cj [N|all]   拉取当前模式未送达的成交推送",
      "  /reset moni [初始资金]  重置模拟盘账本（仅模拟盘）",
    ],
    cli: "  xzh btc status|start|stop|moni start|moni stop   命令行同款操作",
  },
  crm: {
    title: "客户管理模式",
    lines: [
      "  /info          客户与积分摘要（人数 / 余额 / 最近推送）",
      "  /new <a|btc> [备注名] [积分]  新增客户（返回绑定二维码，默认 50 分）",
      "  /tz <客户> <内容>   给指定客户发通知（wxid 或备注名）",
      "  /tzs <内容>         群发给全部正常客户（跳过已暂停）",
      "  /pjf [客户] <分值>  充值：/pjf 100 = 全部客户各 +100；/pjf two 100 = 指定客户",
      "  /mjf [客户] <分值>  扣积分：/mjf 100 = 全部客户各 -100；/mjf two 100 = 指定客户",
      "                      扣到 0 为止（不会出现负余额），回执会写明实扣",
    ],
    cli: "  xzh crm list|add|points|ledger|notify|sync   命令行客户与积分管理",
  },
};

function modeHelpLines(mode: HelpMode, surface: HelpSurface): string[] {
  const spec = MODE_HELP[mode];
  const lines = [
    `${ansi.bold}玄猪 · ${spec.title}${ansi.reset}`,
    `${ansi.gray}当前模式下可用的命令（其他模式的命令请先 /xzh 退出）${ansi.reset}`,
    ...filterForSurface(spec.lines, surface),
  ];
  if (spec.cli) lines.push(`${ansi.gray}${spec.cli}${ansi.reset}`);
  lines.push("", `${ansi.bold}通用${ansi.reset}`, ...filterForSurface(GENERIC_HELP, surface));
  if (surface === "tui") {
    lines.push("", `${ansi.bold}界面${ansi.reset}`, ...TUI_HELP);
  } else {
    lines.push(
      "",
      `${ansi.gray}微信侧说明：以上命令与终端一致；/help 只列当前模式可用项，/xzh 退出模式。${ansi.reset}`,
    );
  }
  return lines;
}

/**
 * 普通模式可用的命令（严格过滤：模式专属命令如 /watch /tz /feed /xj /pause
 * 不在其中 —— 进入对应模式后由模式自己的 /help 列出）。
 */
const NORMAL_HELP = [
  `  /a             切到 A 股分析模式；/xzh 回到普通模式`,
  `  /auto [on|off] 切换自动批准（on：所有工具直接执行，写入配置）`,
  `  /autonomy [ask|observe|auto]  自治等级：逐项确认 / 只观察（拦截并记录写操作）/ 全自动`,
  `  /btc [moni]    切到 btc 模式（moni = 模拟盘）；/xzh 回到普通模式`,
  `  /clear         清空屏幕`,
  `  /compact [deep]  将旧历史压缩成摘要（一次模型调用；deep 更彻底：只留当前轮，旧摘要逐级合并）`,
  `  /context [N|auto]  查看上下文预算；/context 65536 设全局窗口（自动按 4:1 分配输入/输出，不可调）；auto 清除覆盖`,
  `  /copy [N|A-B|last|all]  复制左侧对话到系统剪贴板（默认最近 30 行）`,
  `  /copy term [N|A-B|all]  复制右侧终端输出（按栏取内容，不会串栏）`,
  `  /crm           切到客户管理模式（客户表 / 积分 / 客户通知）；/xzh 回到普通模式`,
  `  /cwd           显示当前工作目录`,
  `  /device        手机设备桥（先 /device serve 或 /device connect <手机IP>）`,
  `                 子命令：connect｜serve｜stop｜list｜push <文件>｜run <文件>｜logs [N]`,
  `                 体检与截图请用命令行：xzh device check / xzh device shot`,
  `  /exit          退出玄猪`,
  `  /focus [文件]  查看 / 维护工作集（/focus <文件>、rm、clear）`,
  `  /goal <目标>   目标模式：持续自动执行直到完成（Ctrl+C 中断；/goal off 清除）`,
  `  /goal [status|continue|off]  查看当前目标 / 继续已暂停的目标 / 清除目标`,
  `  /help          显示本帮助`,
  `  /image         把系统剪贴板里的图片加为本轮附件（同 Ctrl+V；别名 /paste）`,
  `  /init [--dry-run|--force|--no-ai]  扫描项目并用模型补全说明，生成 AGENTS.md 与 docs/（已有则确认后重建）`,
  `  /intent [on|off] 切换意图分析（on：每条消息先做意图分析再处理，写入配置）`,
  `  /jobs [id|kill <id>]  查看后台任务与输出（长命令会自动转后台，结束时通知）`,
  `  /memory        查看项目记忆；/memory show [global] 查看全文；/memory global 状态；/memory clear [global] 清空（需确认）`,
  `  /model [编号|id|模型名]  查看 / 切换当前模型（不带参数：↑ ↓ 选择，Enter 确认）`,
  `  /mouse         切换鼠标捕获：开启后可在输出区拖拽选择（按整行）`,
  `  /prompt [list|show <段落>|reset <段落|--all>]  查看 / 重置系统提示词的分段覆盖`,
  `  /reset         重置对话上下文`,
  `  /resume [编号]  列出 / 恢复历史会话（对话历史会自动保存）`,
  `  /switch <目录> 切换项目（载入该项目上次会话接着聊）`,
  `  /term          显示/隐藏右侧终端面板（/term clear 清空输出）`,
  `  /thinking [off|low|medium|high]  思考档位（off 不主动请求；low/medium/high 更深推理，推理内容实时流进输出区）；不带参数切换 off⇄medium，写入配置`,
  `  /tools         列出本轮发给模型的工具（排查「某个工具似乎没被调用过」）`,
  `  /undo [N]      撤销玄猪最近 N 次文件修改（默认 1，最多 20；改前自动备份）`,
  `  /usage         查看本轮 / 累计真实 token 用量（模型返回 usage 时）`,
];

/** 命令行（终端直接运行）——普通模式帮助里的独立段，不随渠道过滤 */
const CLI_HELP = [
  `${ansi.bold}命令行（终端直接运行）${ansi.reset}`,
  `  xzh a          启动 A 股模式（前端 + 自动拉起后台服务）`,
  `  xzh a bars <代码>  K 线（--period / --adjust / --limit / --from）`,
  `  xzh a fk [当日% 单票%]  查看 / 修改硬风控（fk reset [代码] 解除；单票锁只锁该股）`,
  `  xzh a market   主要指数一览`,
  `  xzh a pause [resume|status]  暂停/恢复 A 股巡检与模拟交易（进程仍在）`,
  `  xzh a quote <代码...>  实时快照；指数写 1A0001`,
  `  xzh a screen   横截面筛选（--pct-min / --amount-min / --above-ma20 …）`,
  `  xzh a snapshot 全市场温度（涨跌家数 / 涨跌停 / 成交额 / 分布）`,
  `  xzh a start    启动 A 股后台服务（巡检 / 监控 / 模拟交易）`,
  `  xzh a stop     关闭 A 股后台服务`,
  `  xzh a sync|status 建股票池 + 预计算指标 / 查看缓存状态`,
  `  xzh a watch [add|remove]  自选池（默认 5 只，持仓强制保留）`,
  `  xzh a settings [set max-positions|pool-size N]  持仓上限（默认 3）/ 池子容量（默认 5）`,
  `  xzh btc        启动 BTC 实盘模式（前端 + 自动拉起实盘后台）`,
  `  xzh btc moni   启动 BTC 模拟盘（前端 + 自动拉起模拟盘后台）`,
  `  xzh btc moni start  启动模拟盘后台（不进入界面）`,
  `  xzh btc moni stop   关闭模拟盘后台`,
  `  xzh btc start  启动实盘后台（不进入界面）`,
  `  xzh btc status 查看实盘 / 模拟盘两个后台与排期队列`,
  `  xzh btc stop   关闭实盘后台`,
  `  xzh crm        启动客户管理模式（工作目录 ~/.xzh_crm，客户表 + 积分）`,
  `  xzh crm list|add|points|notify|ledger|remove|sync  客户与积分的命令行管理`,
];

/** 快捷键（仅终端 TUI） */
const SHORTCUT_HELP = [
  `${ansi.bold}快捷键${ansi.reset}`,
  `  Enter 提交 · ${ansi.bold}Alt+Enter${ansi.reset} 换行（Ctrl/Shift+Enter 视终端而定）`,
  `  ↑/↓ 历史 · Ctrl+A/Ctrl+E 行首/行尾 · PgUp/PgDn 翻页 · Shift+↑/↓ 逐行`,
  `  Home/End 跳到最早/最新`,
  `  ${ansi.gray}鼠标${ansi.reset}：滚轮滚动输出区；${ansi.bold}在输出区拖拽即可选中并复制${ansi.reset}${ansi.gray}（松开写入剪贴板）。${ansi.reset}`,
  `      想用终端原生框选/右键菜单：${ansi.reset}Shift+拖拽${ansi.gray} 绕过，或 ${ansi.reset}/mouse${ansi.gray} 交还鼠标（滚动改用 PgUp/PgDn）。${ansi.reset}`,
  `      ⚠ 拖选是矩形选择，跨过中缝会把另一栏一起带走 ——` + `跨栏内容请改用 ${ansi.reset}/copy${ansi.gray}（左栏）或 ${ansi.reset}/copy term${ansi.gray}（右栏）。${ansi.reset}`,
  `  ${ansi.gray}粘贴${ansi.reset}：支持多行整段粘贴（不会逐行提交）；也可用 ${ansi.reset}/copy${ansi.gray} 复制输出区。${ansi.reset}`,
  `  ${ansi.bold}Ctrl+V${ansi.reset} ${ansi.gray}粘贴图片：读取系统剪贴板里的图片作为附件（输入框显示${ansi.reset}[图片N]${ansi.gray}，回车发送）。${ansi.reset}`,
  `       ${ansi.gray}终端只会传文本，图片拿不到，因此由玄猪主动读剪贴板：${ansi.reset}`,
  `       ${ansi.gray}Linux 缺 ${ansi.reset}wl-clipboard${ansi.gray}/${ansi.reset}xclip${ansi.gray} 时会询问后自动安装；Windows 用内置 PowerShell；macOS 用 ${ansi.reset}pngpaste${ansi.gray} 或内置 osascript。${ansi.reset}`,
  `       ${ansi.gray}若本终端把 Ctrl+V 当自己的粘贴键（如 Windows Terminal），改用 ${ansi.reset}/image${ansi.gray}。${ansi.reset}`,
  `       ${ansi.gray}需要模型支持视觉（glm-4v / qwen-vl / gpt-4o / claude 等）；可用 ${ansi.reset}xzh model vision <id> on${ansi.gray} 手动标注。${ansi.reset}`,
  `  Shift+Tab 切换焦点（对话 ⇄ 右侧终端）· 鼠标点击亦可`,
  `  Ctrl+C 中断任务 / 清空输入 / 退出（空闲且输入为空时退出）`,
  `  Ctrl+D 结束本轮正在进行的对话 · 任何情况下都不会退出玄猪`,
  `  Ctrl+L 清屏`,
  `  注：${ansi.bold}Alt+Enter${ansi.reset} 走终端原生编码，各终端通用；`,
  `      Ctrl/Shift+Enter 需要终端支持扩展键盘协议，部分终端（尤其 IDE 内置）不支持。`,
  `${ansi.bold}右侧终端${ansi.reset}`,
  `  Enter 执行命令 · ↑/↓ 命令历史 · Ctrl+C / Ctrl+D 中断运行中的命令 · Ctrl+L 清空`,
  `  PgUp/PgDn / Shift+↑↓ / Home/End 回看历史输出（滚动不影响正在运行的命令）`,
  `  命令在当前项目目录下执行；cd 生效（面板自行维护工作目录）`,
];

/** 普通模式帮助：只列普通模式可用的命令 */
function normalHelpLines(surface: HelpSurface): string[] {
  const lines = [
    `${ansi.bold}玄猪 内置命令${ansi.reset}`,
    `${ansi.gray}当前模式（普通模式）可用的命令；模式专属命令进入 /a /btc /crm 后用 /help 查看${ansi.reset}`,
    ...filterForSurface(NORMAL_HELP, surface),
  ];
  if (surface === "tui") {
    lines.push(...CLI_HELP, ...SHORTCUT_HELP);
  } else {
    lines.push(
      "",
      `${ansi.gray}微信侧说明：以上命令与终端一致；切换模式请发 /a 或 /btc 或 /crm，/xzh 退出模式。${ansi.reset}`,
    );
  }
  return lines;
}
