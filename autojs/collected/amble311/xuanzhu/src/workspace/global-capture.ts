import {
  appendGlobalTopicEntry,
  DEFAULT_GLOBAL_MEMORY_MAX_CHARS,
} from "./index";
import {
  hasCredentialAssignment,
  protectSecretsInText,
} from "../secrets/vault";

/**
 * 从用户消息里自动提取「全局信息」并写入全局记忆。
 *
 * 为什么需要确定性提取：全局记忆对所有项目生效，不能靠模型“想起来”才写；
 * 但也不能把整段对话都存进去。2026-12-19 起规则收紧，避免把项目专属内容
 * 扫进全局记忆：
 *   - 只认**显式跨项目**表述（全局 / 所有项目 / 每个项目 / 跨项目）；
 *     「以后都 / 统一用 / 本机 / 系统级」这类弱信号不再触发自动捕获，
 *     交给提示词的全局记忆段让模型自行判断；
 *   - 同一行出现项目语境词（项目记忆 / 本项目 / 这个仓库…）且没明说「全局」
 *     时跳过 —— 用户要的是存项目记忆；
 *   - 显式全局的行也要带偏好 / 凭据 / 代理信号才捕获。
 *
 * 凭据值在写入前由 `protectSecretsInText()` 替换为加密引用，记忆里永远没有明文。
 * 这是启发式提取：拿不准的内容不写，交给模型用 memory_write target=global 补充。
 */

/** 显式跨项目表述（只有这些才触发自动捕获，2026-12-19 收紧） */
const GLOBAL_INTENT = /(全局|所有项目|每个项目|跨项目|all projects|across projects)/i;

/** 项目语境表述：出现且没有明说「全局」时，内容属于项目，不自动写进全局 */
const PROJECT_CONTEXT =
  /(项目记忆|本项目|这个项目|当前项目|本仓库|这个仓库|当前目录|本目录|项目里|仓库里)/;

const PREFERENCE =
  /(记住|保存|记录|以后|统一|默认|习惯|偏好|路径|安装|使用|采用|都要|都用)/i;
const PROXY_ENDPOINT =
  /(socks5h?|https?:\/\/(?:127\.0\.0\.1|localhost|\[::1\])|v2ray|clash|sing-box|本机代理)/i;
const QUESTION_END = /(什么|怎么|如何|多少|是否|吗)\s*[?？]?\s*$/;

function isCandidateLine(line: string): boolean {
  const text = line.trim();
  if (!text || text.length < 4) return false;
  if (/^```/.test(text)) return false;

  const question = QUESTION_END.test(text);

  // 问句基本不写；只有「记住 / 保存 / 记录」这种明确指令才继续。
  // 这一步必须在凭据扫描**之前**：「密码是什么？」会被凭据正则匹配到，
  // 值为「什么」时又不是真凭据 —— 既白扫一遍，也最容易踩到正则死循环。
  if (question && !/^(记住|保存|记录)/.test(text)) return false;

  // 项目语境（项目记忆 / 本项目 / 这个仓库…）的内容属于项目，不自动推给全局；
  // 除非同一行明说「全局 / 所有项目」—— 用户明确要跨项目。
  const explicitGlobal = GLOBAL_INTENT.test(text);
  if (PROJECT_CONTEXT.test(text) && !explicitGlobal) return false;

  // 2026-12-19 起只捕获显式跨项目表述：旧版「本机代理端点单独即捕获」与
  // 「sudo + 凭据单独即捕获」被移除 —— 它们正是把项目内容扫进全局的两条
  // 通道（例如「记住本机代理这个坑，存到项目记忆」）。
  if (!explicitGlobal) return false;
  const credential = hasCredentialAssignment(text);
  const proxy = PROXY_ENDPOINT.test(text) && /(代理|端口|proxy)/i.test(text);
  return PREFERENCE.test(text) || credential || proxy;
}

function localDateStamp(): string {
  const d = new Date();
  return `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, "0")}-${String(
    d.getDate(),
  ).padStart(2, "0")}`;
}

export interface GlobalCaptureResult {
  added: boolean;
  entry?: string;
  credentialIds: string[];
}

/** 扫描一条用户消息；有值得跨项目保留的内容时写入全局记忆 */
export function captureGlobalMemoryFromUser(
  text: string,
): GlobalCaptureResult {
  if (!text || text.length > 8_000) {
    return { added: false, credentialIds: [] };
  }

  const lines: string[] = [];
  let inFence = false;
  for (const raw of text.split(/\r?\n/)) {
    const line = raw.trim();
    if (/^```/.test(line)) {
      inFence = !inFence;
      continue;
    }
    if (inFence) continue;
    if (isCandidateLine(line)) lines.push(line);
  }

  if (lines.length === 0) return { added: false, credentialIds: [] };

  // 一条消息最多吸收 4 行 / 800 字符，避免把长文塞进全局记忆
  const selected = lines.slice(0, 4).join("；").slice(0, 800);
  const protectedText = protectSecretsInText(selected);
  const entry = `- ${localDateStamp()}：${protectedText.text}`;

  const result = appendGlobalTopicEntry(
    "全局信息",
    entry,
    DEFAULT_GLOBAL_MEMORY_MAX_CHARS,
  );

  return {
    added: result.added,
    entry: result.added ? entry : undefined,
    credentialIds: protectedText.credentialIds,
  };
}
