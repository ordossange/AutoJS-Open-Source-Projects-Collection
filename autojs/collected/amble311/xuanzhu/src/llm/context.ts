import type { ChatMessage } from "./types";

/**
 * 模型上下文窗口（token）的推断。
 *
 * 为什么需要推断：没有任何统一接口能查询这个值 ——
 * OpenAI 兼容端点的 `/models` 只返回 id 与 owner，Anthropic / Gemini 也没有对应字段。
 * 因此采用「精确模型名 → 关键词 → 保守默认值」三级回退，结果只是参考上限，
 * 用户可在 `xzh model add` 时手填覆盖。
 */

/** 完全无法判断时使用的保守默认值（宁小勿大，避免发出去被服务端拒绝） */
export const DEFAULT_CONTEXT_WINDOW = 32_000;

/**
 * 输入预算占窗口的比例。
 *
 * 留出的 20% 用于容纳：本次回复的输出 token、字符估算的误差、
 * 以及各 provider 对消息结构额外添加的开销。宁可略早裁剪，也不要撞上窗口上限
 * —— 撞上会直接 400（虽然会收敛预算后重试一次，但那一次请求纯属浪费）。
 */
export const INPUT_BUDGET_RATIO = 0.8;

/**
 * 预算下限：保证至少能带上一条消息（而不是把会话裁成空）。
 * 注意它不是硬下限 —— 实际取值会被窗口本身封顶，见 resolveConversationBudget。
 */
export const MIN_CONVERSATION_BUDGET = 1_000;

/** 每条消息的固定开销（role 标记、分隔符等） */
const PER_MESSAGE_OVERHEAD = 4;
/** 每个 tool_call 的固定开销（id / type / function 外壳） */
const PER_TOOL_CALL_OVERHEAD = 10;

/** 老旧工具输出被压缩后的上限（token） */
const STALE_TOOL_OUTPUT_TOKENS = 600;
/** 压缩时保留的头部占比（其余留给尾部 —— 报错信息常出现在末尾） */
const SQUEEZE_HEAD_RATIO = 0.6;
/** 最近这么多条消息不参与压缩：模型可能正在使用其中的内容 */
const RECENT_MESSAGES_PROTECTED = 6;

/**
 * 估算文本占用的 token 数。
 *
 * 按字符类型分段估算，因为差异极大：ASCII（英文 / 代码 / 标点）约 4 字符/token，
 * CJK 等宽字符约 1 字符/token。若统一按一个系数算，
 * 纯中文内容会被低估好几倍，裁剪就会失效。
 *
 * 两侧都取保守值（ASCII 按 3.5、CJK 按 1），即**宁可高估**。
 * 不引入 tokenizer 是因为各 provider 分词各不相同，而通用 tokenizer
 * （如 gpt-tokenizer）仅 BPE 表就有约 1MB，对当前约 200KB 的包是数量级的膨胀。
 * 估算误差由 INPUT_BUDGET_RATIO 兜住余量，并由**真实 usage 回填校正**逐次收敛
 * （见 `calibration.ts`：观测真实 prompt token 与本次估算的比值，只用于收紧预算）。
 */
export function estimateTokens(text: string): number {
  if (!text) return 0;
  let ascii = 0;
  let wide = 0;
  for (const char of text) {
    if (char.codePointAt(0)! < 0x80) ascii++;
    else wide++;
  }
  return Math.ceil(ascii / 3.5) + wide;
}

/**
 * 单张图片的估算 token 数。
 *
 * 图片不走文本分词 —— 它作为结构化字段发送，各家的计费方式都基于**尺寸分块**
 * （OpenAI 高细节图最多约 1445 token，Anthropic 约 (宽×高)/750）。这里不读图片
 * 尺寸（解析图片头只为估算不值得），统一按偏高的固定值估算：宁可高估、让历史
 * 早一点被裁剪，也不要低估后撞上窗口上限。
 */
export const IMAGE_TOKENS_ESTIMATE = 1_600;

/** 估算单条消息的 token 数（正文 + 工具调用 + 图片） */
export function estimateMessageTokens(message: ChatMessage): number {
  let tokens = PER_MESSAGE_OVERHEAD + estimateTokens(message.content ?? "");
  if (message.toolCalls) {
    for (const call of message.toolCalls) {
      tokens +=
        PER_TOOL_CALL_OVERHEAD +
        estimateTokens(call.name) +
        estimateTokens(call.arguments);
    }
  }
  if (message.images && message.images.length > 0) {
    tokens += message.images.length * IMAGE_TOKENS_ESTIMATE;
  }
  return tokens;
}

/**
 * 把**较旧**消息里的图片降级为文本占位。
 *
 * 图片以 base64 形式携带，成本随轮次线性叠加：如果每轮的历史都留着原图，
 * 上下文会被迅速撑爆（而且旧的截图对后续对话几乎没有价值）。
 * 因此只在请求里保留**一张**图，更早的一律替换成 `[图片已省略：<mime>]`。
 *
 * ⚠️ 只保留的那张必须是**本轮**的（`keepFrom` = 本轮消息在整个数组里的起始下标，
 * 由 `buildConversation` 传 `history.length`）。早期实现是「整个数组里最后一张」——
 * 于是上一轮发过的截图会被无限期地每轮重发，而且「模型不支持图片」的降级判断
 * 只看本轮、看不到它，导致每个模型都拿同一张旧图再撞一次。
 */
export function stripStaleImages(
  messages: ChatMessage[],
  keepFrom = 0,
): ChatMessage[] {
  if (messages.length === 0) return messages;
  const from = Math.max(0, Math.min(keepFrom, messages.length));

  let keepIndex = -1;
  for (let i = messages.length - 1; i >= from; i--) {
    if (messages[i]?.images?.length) {
      keepIndex = i;
      break;
    }
  }

  return messages.map((message, index) => {
    if (index === keepIndex) return message;
    const images = message.images;
    if (!images || images.length === 0) return message;
    const kinds = [...new Set(images.map((img) => img.mimeType))].join("、");
    const note = `\n\n[图片已省略：${kinds}${
      images.length > 1 ? `，共 ${images.length} 张` : ""
    }]`;
    return { ...message, content: `${message.content}${note}`, images: undefined };
  });
}

/** 把文本裁剪到不超过 maxTokens（与 estimateTokens 采用同一口径，避免裁完仍超） */
export function sliceToTokenBudget(text: string, maxTokens: number): string {
  if (maxTokens <= 0) return "";
  let ascii = 0;
  let wide = 0;
  let end = 0;
  for (const char of text) {
    // 先判断「加上这个字符后是否会超」，会超就不纳入 ——
    // 若先累加再判断，end 会包含那个越界字符，结果比预算多出一个字符。
    const isAscii = char.codePointAt(0)! < 0x80;
    const nextAscii = ascii + (isAscii ? 1 : 0);
    const nextWide = wide + (isAscii ? 0 : 1);
    if (Math.ceil(nextAscii / 3.5) + nextWide > maxTokens) break;
    ascii = nextAscii;
    wide = nextWide;
    end += char.length;
  }
  return text.slice(0, end);
}

/**
 * 截断单条消息以适配预算。连「无图片的空壳」都放不下时返回 null（理论上极难到达）。
 *
 * 只动 `content`，**绝不动 `toolCalls.arguments`** —— 那是 JSON，截断会产出非法结构，
 * 而 assistant 与其 tool 结果的配对完整性一旦破坏，下一次请求会直接 400。
 */
function shrinkMessage(message: ChatMessage, budget: number): ChatMessage | null {
  // 尝试在预算内收缩一条消息；keepImages=false 时把图片降级为占位文本。
  // 图片按固定高估值计费（IMAGE_TOKENS_ESTIMATE），多张图可能自身就吃掉全部预算 ——
  // 那会导致本函数返回 null、trimMessagesToBudget 返回空会话：模型对本轮任务彻底失忆，
  // 还可能重复执行已有副作用的操作。因此图片放不下时**丢图保内容**（请求里没有图
  // 远好于整个会话被裁空），reserve 多留一些给占位文本。
  const attempt = (keepImages: boolean): ChatMessage | null => {
    const reserve = keepImages ? 30 : 50; // 留给截断/占位提示语
    const probe = keepImages ? message : { ...message, images: undefined };
    const overhead = estimateMessageTokens({ ...probe, content: "" });
    if (overhead + reserve >= budget) return null;

    const content = message.content ?? "";
    const allow = budget - overhead - reserve;
    if (estimateTokens(content) <= allow) {
      return keepImages
        ? message
        : { ...probe, content: `${content}\n\n[图片已省略：因超出上下文预算]` };
    }

    const truncated = sliceToTokenBudget(content, allow);
    const dropped = content.length - truncated.length;
    return {
      ...probe,
      content: `${truncated}\n\n…（内容过长，已截断 ${dropped} 字符以适配模型上下文窗口）`,
    };
  };

  return attempt(true) ?? attempt(false);
}

/**
 * 压缩「老旧的大块工具输出」。
 *
 * 分层裁剪的第一步 —— 预算不够时**先压缩、再考虑丢弃整条**：
 *   - 工具输出（`ls` 结果、构建日志、文件内容）是一次性的大块信息，
 *     价值随时间迅速衰减，但「调用过它、大致看到了什么」这个事实仍有用；
 *   - 用户消息与助手结论是对话骨架，丢掉会让模型失去任务目标。
 * 所以保留头尾、砍掉中段，而不是整条丢弃。
 *
 * 只作用于本次请求的副本（调用方传入的是新数组），原始历史不被改写，
 * 因此不会出现「多轮压缩后越来越短」的累积损耗。
 *
 * ⚠️ 压缩会丢掉中间内容（常常是 `read_file` 读到的代码正文），**只在预算真的不够时**
 * 才能调用（见 `trimMessagesToBudget`）。无条件压缩曾导致 1M 窗口、仅 ~17k token 的
 * 会话里，6 条之前的读取结果也被砍成 600 token 头尾，模型随后重读又被去重闸门跳过
 * （2026-12-20 事故）。
 */
export function squeezeStaleToolOutput(
  messages: ChatMessage[],
): ChatMessage[] {
  if (messages.length <= RECENT_MESSAGES_PROTECTED) return messages;
  const boundary = messages.length - RECENT_MESSAGES_PROTECTED;

  return messages.map((message, index) => {
    // 近期消息保持原样 —— 模型可能正在使用它们的内容
    if (index >= boundary) return message;
    return squeezeToolMessage(message) ?? message;
  });
}

/**
 * 压缩单条老旧工具输出（保留头尾）。
 *
 * 不满足压缩条件（不是 tool / 体积未超阈值 / 压完反而更长）时返回 null。
 *
 * 压完反而更长的原因：head 按 token 折算、tail 按字符折算（口径不同，中文按
 * 1 token/字符），中文内容在 601–1080 字符这个区间会算出 omitted = 0，
 * 拼上提示反而比原文更长 —— 既多占 token，又给模型一句「省略 0 字符」的噪音。
 */
function squeezeToolMessage(message: ChatMessage): ChatMessage | null {
  if (message.role !== "tool") return null;
  const content = message.content ?? "";
  if (estimateTokens(content) <= STALE_TOOL_OUTPUT_TOKENS) return null;

  const headBudget = Math.floor(STALE_TOOL_OUTPUT_TOKENS * SQUEEZE_HEAD_RATIO);
  const tailBudget = STALE_TOOL_OUTPUT_TOKENS - headBudget;
  const head = sliceToTokenBudget(content, headBudget);
  // 尾部按偏保守的比例折算字符数（宁可多留一点，报错信息常在末尾）
  const tailChars = Math.min(
    content.length - head.length,
    Math.max(0, tailBudget) * 3,
  );
  const tail = tailChars > 0 ? content.slice(-tailChars) : "";
  const omitted = content.length - head.length - tail.length;

  const squeezedContent = `${head}\n\n…（此处省略 ${omitted} 字符的中间内容）\n\n${tail}`;
  // 压缩必须**真的变短**才替换。
  if (omitted <= 0 || squeezedContent.length >= content.length) return null;

  return { ...message, content: squeezedContent };
}

function totalMessageTokens(messages: ChatMessage[]): number {
  let total = 0;
  for (const message of messages) total += estimateMessageTokens(message);
  return total;
}

/**
 * 从将被裁剪掉的历史里**提取关键要点**（不调用模型的启发式提取）。
 *
 * 永久裁剪（trimHistory）会把旧对话整段丢弃 —— 模型随之忘记「做到哪了、
 * 定过什么决策」。与其只留一句「历史被裁剪」，不如在丢弃前先抽出骨架：
 *   - 用户消息的开头（任务需求的锚点）；
 *   - 助手消息里带结论性关键词的行（已完成 / 关键决策 / 未决 / 下一步 / 风险…）；
 *   - 全程调用过的工具名（「读过哪些文件、跑过什么命令」的事实）。
 * 结果封顶约 600 token：锚点是提示不是全文，超出的细节本就该被裁掉。
 */
const ANCHOR_KEYWORDS =
  /(已完成|已修复|已实现|关键决策|决定|未决|待办|下一步|结论|风险|注意|验证通过|测试通过)/;
const ANCHOR_MAX_TOKENS = 600;
const ANCHOR_USER_HEAD_CHARS = 120;
const ANCHOR_LINE_MAX = 100;

export function extractAnchorNotes(messages: ChatMessage[]): string | null {
  const lines: string[] = [];
  const toolNames = new Set<string>();

  for (const message of messages) {
    if (message.role === "user") {
      const content = (message.content ?? "").trim();
      if (!content) continue;
      const head = content.split("\n")[0].slice(0, ANCHOR_USER_HEAD_CHARS);
      lines.push(`- 需求：${head}`);
      continue;
    }
    if (message.role === "assistant") {
      if (message.toolCalls) {
        for (const call of message.toolCalls) toolNames.add(call.name);
      }
      const content = message.content ?? "";
      for (const line of content.split("\n")) {
        const trimmedLine = line.trim();
        if (!trimmedLine || trimmedLine.length < 6) continue;
        if (ANCHOR_KEYWORDS.test(trimmedLine)) {
          lines.push(`- ${trimmedLine.slice(0, ANCHOR_LINE_MAX)}`);
        }
      }
    }
  }

  if (toolNames.size > 0) {
    lines.push(`- 用过的工具：${[...toolNames].slice(0, 12).join("、")}`);
  }
  if (lines.length === 0) return null;

  const joined = lines.join("\n");
  const capped = sliceToTokenBudget(joined, ANCHOR_MAX_TOKENS);
  const dropped = joined.length - capped.length;
  const body =
    dropped > 0
      ? `${capped}\n（其余 ${dropped} 字符的要点因超出锚点预算未列出）`
      : capped;
  return body;
}

/**
 * 移除**所有**消息里的图片（用于「模型不支持图片输入」后的降级重试）。
 *
 * 与 `stripStaleImages` 的区别：这里是全删，因为整条链路用不了图片。但仍然留下
 * 一条占位说明，让模型知道「本轮原本带了图、只是没发过去」，否则它面对
 * 「请看这张图片」这样的正文只能凭空猜测。
 */
export function stripAllImages(messages: ChatMessage[]): ChatMessage[] {
  return messages.map((message) => {
    const images = message.images;
    if (!images || images.length === 0) return message;
    const kinds = [...new Set(images.map((img) => img.mimeType))].join("、");
    return {
      ...message,
      content: `${message.content}\n\n[图片已省略：${kinds}（当前模型不支持图片输入）]`,
      images: undefined,
    };
  });
}

/**
 * 去掉开头的 `assistant` / `tool` 消息，让保留窗口从一个**三家都能接受**的位置开始。
 *
 * - Anthropic / Gemini 的归一化会**丢掉开头所有非 user 的消息**
 *   （`while (merged[0].role !== "user") shift()`，见 toAnthropicMessages / toGeminiContents）。
 *   若窗口恰好从 `assistant(tool_calls)` 开始，前缀被丢后它后面的 `tool` 就成了
 *   **引用不存在 tool_use_id 的孤立结果** → 直接 400。所以开头的 assistant / tool
 *   干脆在这里一起去掉（它们本来就是这段窗口里的残渣）。
 * - `system` 消息**刻意保留**：Anthropic / Gemini 会把它并进系统提示词、OpenAI 也接受它；
 *   而且「本轮被中断」的说明（`role: "system"`）常常是这条窗口里**唯一**的消息，
 *   一并丢掉等于把该提示丢了。
 * - 全是残渣时返回空数组，由调用方兜底（见 trimMessagesToBudget 的第 3 步）。
 */
export function keepFromValidStart(messages: ChatMessage[]): ChatMessage[] {
  let start = 0;
  while (start < messages.length) {
    const role = messages[start].role;
    if (role !== "assistant" && role !== "tool") break;
    start++;
  }
  return start === 0 ? messages : messages.slice(start);
}

/**
 * 按 token 预算裁剪会话消息：**从最老的开始丢**，最近的对话优先保留
 * （那是当前任务真正需要的上下文）。
 *
 * 丢弃之前会先压缩老旧工具输出（见 squeezeStaleToolOutput），
 * 只有压缩后仍放不下才真正丢弃。
 *
 * 与旧实现的区别：旧实现是「保留最后 N 条」，与内容大小无关 ——
 * 一条 30000 字符的 `bash` 输出和一条「好的」占同样的份额，
 * 于是 60 条以内也可能轻松越过窗口上限，撞上 400。
 */
export function trimMessagesToBudget(
  messages: ChatMessage[],
  budget: number,
): ChatMessage[] {
  // 0. 预算够用就**完全不压缩**：压缩会丢掉工具输出的中间内容（常是 read_file 读到的
  //    文件正文），模型随后为了找回内容而重读，又被 read_file 去重闸门当成「已读过」
  //    跳过 —— 2026-12-20 实测：qw4 的 1M 窗口会话只用了约 17k token，6 条之前的
  //    signal.ts 读取结果仍被无条件压成 600 token，模型重读被连跳 5 次中止整轮。
  //    只有确实超出预算时才压缩，并且**从最旧开始、够用即停**，尽量多保留信息。
  let prepared = messages;
  let total = totalMessageTokens(messages);
  if (total > budget && messages.length > RECENT_MESSAGES_PROTECTED) {
    prepared = messages.slice();
    const boundary = messages.length - RECENT_MESSAGES_PROTECTED;
    for (let i = 0; i < boundary && total > budget; i++) {
      const squeezed = squeezeToolMessage(prepared[i]);
      if (!squeezed) continue;
      total += estimateMessageTokens(squeezed) - estimateMessageTokens(prepared[i]);
      prepared[i] = squeezed;
    }
  }

  // 1. 从尾部累加，找到预算内能覆盖到的最早位置
  let cut = prepared.length;
  let used = 0;
  for (let i = prepared.length - 1; i >= 0; i--) {
    const cost = estimateMessageTokens(prepared[i]);
    // 至少保留最后一条，否则会把整轮对话裁空、请求变成「没有输入」
    if (cut < prepared.length && used + cost > budget) break;
    used += cost;
    cut = i;
  }

  let kept = keepFromValidStart(prepared.slice(cut));

  // 3. 兜底：若什么都不剩（预算只够放下零散的工具结果，而它们作为前缀被清掉），
  //    至少保留最后一条 user 消息。否则模型对本轮完全失忆 ——
  //    工具其实已经执行过并产生了副作用，它却会重新执行一遍。
  if (kept.length === 0) {
    for (let i = messages.length - 1; i >= 0; i--) {
      if (messages[i].role === "user") {
        kept = [messages[i]];
        break;
      }
    }
  }

  // 4. 唯一保留的消息自身就超预算时，截断它的正文兜底
  if (kept.length === 1) {
    const cost = estimateMessageTokens(kept[0]);
    if (cost > budget) {
      const shrunk = shrinkMessage(kept[0], budget);
      if (shrunk === null) return [];
      kept[0] = shrunk;
    }
  }

  return kept;
}

/**
 * 输入 / 输出的固定分配比例：**输入 : 输出 = 4 : 1**，输入 + 输出 = 窗口总长。
 *
 * 用户显式设置窗口后（`/context <N>` 的全局覆盖），输出预算 = 窗口的 1/5、
 * 输入预算 = 4/5 —— 比例固定、**不可调**（没有配置项，也不接受参数）。
 *
 * 唯一的安全阀是上限 65536（64K，2026-12-20 用户决策，从 16K 上调）：
 *   - 行业参照：Claude Code 安全上限 32000、gpt-4o 输出上限 16384、
 *     deepseek-chat 8192 —— 但用户的 1M 本地端点（llama.cpp + llamaswap）
 *     声明 limit.output ≈ 1M，64K 远在能力范围内；
 *   - 更大的输出上限不会提升质量（模型该停时会停），只会挤占输入预算
 *     并增加超时风险 —— 64K 之上不再放宽；
 *   - 超大窗口（如 1M 的 1/5 = 20 万）取 64K，剩余窗口全部留给输入
 *     （输入只会更多，不会更少）。遇到输出上限更低的端点会 400，
 *     那是端点能力问题，不该用全局封顶替它兜底。
 */
const OUTPUT_SHARE = 1 / 5;
const MAX_ALLOCATED_OUTPUT = 65_536;

export function resolveOutputBudget(window: number): number {
  const byShare = Math.floor(window * OUTPUT_SHARE);
  return Math.max(1, Math.min(byShare, MAX_ALLOCATED_OUTPUT));
}

/**
 * 计算当前模型可用于「会话部分」（不含 system prompt）的 token 预算。
 *
 * 窗口取模型条目的 `contextWindow`（未设置则按模型名推断），
 * 减去 system prompt 自身的占用，再乘安全系数。
 */
export function resolveConversationBudget(
  contextWindow: number | undefined,
  model: string,
  systemPrompt: string,
): number {
  const total = resolveTotalBudget(contextWindow, model);
  const systemCost = estimateTokens(systemPrompt) + PER_MESSAGE_OVERHEAD;
  const available = total - systemCost;
  // 下限用于「至少能带一条消息」，但必须被 total 封顶：
  // 若窗口本身就不足 1000 token，把预算抬到 1000 反而会发出必然超限的请求。
  return Math.max(1, Math.min(Math.max(available, MIN_CONVERSATION_BUDGET), total));
}

/** 整个请求可用的 token 上限（窗口 × 安全系数） */
function resolveTotalBudget(
  contextWindow: number | undefined,
  model: string,
): number {
  const window =
    contextWindow && contextWindow > 0 ? contextWindow : inferContextWindow(model);
  return Math.floor(window * INPUT_BUDGET_RATIO);
}

/**
 * system prompt 是否已占去窗口的一半以上。
 *
 * 项目规则（AGENTS.md）与附加指令（systemPromptExtra）都是全文注入、无长度上限，
 * 它们可能把窗口吃光，此时裁历史毫无意义 —— 需要提示用户精简或换大窗口模型。
 */
export function isSystemPromptTight(
  contextWindow: number | undefined,
  model: string,
  systemPrompt: string,
): boolean {
  const total = resolveTotalBudget(contextWindow, model);
  const systemCost = estimateTokens(systemPrompt) + PER_MESSAGE_OVERHEAD;
  return systemCost >= total * 0.5;
}

/** 精确模型名 → 上下文窗口 */
const KNOWN_CONTEXT_WINDOWS: Record<string, number> = {
  // OpenAI
  "gpt-4o": 128_000,
  "gpt-4o-mini": 128_000,
  "gpt-4-turbo": 128_000,
  "gpt-4.1": 1_000_000,
  "gpt-4": 8_192,
  "gpt-3.5-turbo": 16_385,
  o1: 200_000,
  "o1-mini": 128_000,
  "o3-mini": 200_000,
  // Anthropic
  "claude-sonnet-4-5": 200_000,
  "claude-opus-4-1": 200_000,
  "claude-3-5-haiku-latest": 200_000,
  "claude-3-5-sonnet-latest": 200_000,
  // DeepSeek
  "deepseek-chat": 64_000,
  "deepseek-reasoner": 64_000,
  // Google
  "gemini-2.0-flash": 1_000_000,
  "gemini-2.5-pro": 1_000_000,
  "gemini-2.5-flash": 1_000_000,
  // 智谱
  "glm-4-plus": 128_000,
  "glm-4-air": 128_000,
  "glm-4-flash": 128_000,
  // 通义千问
  "qwen-max": 32_000,
  "qwen-plus": 128_000,
  "qwen2.5-coder-32b-instruct": 32_000,
  // Groq
  "llama-3.3-70b-versatile": 128_000,
  // Ollama（取决于本地模型，给常见的几个）
  "qwen2.5-coder": 32_000,
  "llama3.1": 128_000,
  "deepseek-coder-v2": 128_000,
};

/** 关键词 → 上下文窗口，用于模型名带日期/版本后缀等无法精确匹配的情况 */
const CONTEXT_HINTS: Array<[RegExp, number]> = [
  [/claude/i, 200_000],
  [/gemini/i, 1_000_000],
  [/deepseek/i, 64_000],
  [/gpt-4\.1|gpt-4o|gpt-4-turbo/i, 128_000],
  [/\bo[13]\b/i, 128_000],
  [/gpt-4\b/i, 8_192],
  [/gpt-3\.5/i, 16_385],
  [/qwen|glm|yi-|moonshot|kimi/i, 128_000],
  [/llama|mistral|mixtral|gemma|phi-|command-r/i, 128_000],
];

/**
 * 推断模型的上下文窗口（token）。
 *
 * 匹配顺序：精确名（忽略大小写）→ 去掉常见后缀再试 → 关键词 → 默认值。
 * 例：`claude-sonnet-4-5-20250929` 会命中 `/claude/i` 得到 200000。
 */
export function inferContextWindow(model: string): number {
  const name = model.trim();
  if (!name) return DEFAULT_CONTEXT_WINDOW;

  const lower = name.toLowerCase();
  const exact = KNOWN_CONTEXT_WINDOWS[lower];
  if (exact) return exact;

  // 去掉常见后缀再试一次：-latest / -preview / -20250929 / :7b 等
  const stripped = lower
    .replace(/[-_]?(latest|preview|stable|beta|exp)$/, "")
    .replace(/[-_]\d{6,8}$/, "")
    .replace(/[:@].*$/, "");
  const strippedExact =
    KNOWN_CONTEXT_WINDOWS[stripped] ??
    Object.entries(KNOWN_CONTEXT_WINDOWS).find(
      ([key]) => stripped.startsWith(key) || stripped === key,
    )?.[1];
  if (strippedExact) return strippedExact;

  for (const [pattern, size] of CONTEXT_HINTS) {
    if (pattern.test(stripped)) return size;
  }

  return DEFAULT_CONTEXT_WINDOW;
}

/**
 * 格式化上下文窗口大小。
 *
 * **输出完整数字**（`128000`），不做 `128k` / `1M` 之类的缩写：
 *   - 缩写会引入歧义（`1M` 究竟是 1000000 还是 1048576？`1.5k` 是 1500 还是 1536？）；
 *   - 这个值直接决定历史裁剪的预算，用户需要一眼看出确切数值。
 */
export function formatContextWindow(tokens: number): string {
  if (!Number.isFinite(tokens) || tokens <= 0) return "未设置";
  return String(Math.floor(tokens));
}
