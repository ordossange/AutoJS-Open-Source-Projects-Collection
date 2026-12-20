#!/usr/bin/env node
/* =============================================================
   湖北大学赛事情报自动更新器（零依赖，Node 18+）
   -------------------------------------------------------------
   从湖北大学本科生院（jwc.hubu.edu.cn）「学科竞赛」栏目抓取
   最新赛事通知，解析报名截止时间，并与 data/competitions.js
   的竞赛目录做匹配，生成 data/intel-auto.js 供站点自动读取。

   用法（在站点根目录）：
     node tools/update-intel.mjs
   或直接双击 tools/update-intel.cmd
   ============================================================= */

import { writeFile, mkdir } from "node:fs/promises";
import { readFileSync } from "node:fs";
import { fileURLToPath } from "node:url";
import path from "node:path";

const ROOT = path.dirname(path.dirname(fileURLToPath(import.meta.url)));

/* 数据源：可按需扩充（各学院通知页同构，加条目即可） */
const SOURCES = [
  {
    name: "湖北大学本科生院 · 学科竞赛",
    entry: "https://jwc.hubu.edu.cn/sjjx/xkjs.htm",
    pages: 2,
  },
];

const DETAIL_LIMIT = 14; /* 最多抓取的通知详情数 */
const FETCH_TIMEOUT = 15000;
const POLITENESS_MS = 250; /* 每次请求之间的间隔，避免给对方添堵 */

/* ---------------- 竞赛官网信息提取 ----------------
   直接从各竞赛官网抓取赛程与最新通知。只保留确定可信的字段，
   抓不到就留空，绝不编造（提取质量随官网改版需要人工复核）。 */
const OFFICIAL_SOURCES = [
  {
    no: 42,
    name: "全国大学生数学建模竞赛",
    entry: "https://www.mcm.edu.cn/",
    /* 首页文本：竞赛开始时（2026年9月10日晚上6：00）发布 */
    contestRe: /竞赛(?:开始(?:时)?)?[（(]?(20\d{2})\s*年\s*(\d{1,2})\s*月\s*(\d{1,2})\s*日/,
  },
  {
    no: 41,
    name: "美国大学生数学建模竞赛 MCM/ICM",
    entry: "https://comap.org/contests/mcm-icm",
    /* 静态文本：Upcoming Contest Dates January 28 — February 1, 2027 */
    contestRe: /Upcoming Contest Dates[^A-Za-z]{0,40}([A-Z][a-z]+)\s+(\d{1,2})\s*[—–-]\s*([A-Z][a-z]+)\s+(\d{1,2}),\s*(20\d{2})/,
  },
  { no: 74, name: "全国大学生节能减排社会实践与科技竞赛", entry: "https://www.jienengjianpai.cn/" },
  { no: 14, name: "中国大学生计算机设计大赛", entry: "https://jsjds.blcu.edu.cn/" },
  { no: 44, name: "外研社·国才杯 理解当代中国", entry: "https://ucc.fltrp.com/" },
];
const OFFICIAL_NOTICE_LIMIT = 3;
const OFFICIAL_MONTHS = {
  january: 1, jan: 1, february: 2, feb: 2, march: 3, mar: 3, april: 4, apr: 4,
  may: 5, june: 6, jun: 6, july: 7, jul: 7, august: 8, aug: 8,
  september: 9, sept: 9, sep: 9, october: 10, oct: 10, november: 11, nov: 11, december: 12, dec: 12,
};
const officialPad = (n) => String(n).padStart(2, "0");

function parseContestWindow(source, text) {
  if (!source.contestRe) return null;
  const m = text.match(source.contestRe);
  if (!m) return null;
  let start = null;
  let end = null;
  if (m.length === 4) {
    /* 中文：竞赛…（2026年9月10日（晚上6:00 视为当天晚） */
    start = new Date(Date.UTC(Number(m[1]), Number(m[2]) - 1, Number(m[3]), 18 - 8, 0));
    end = start;
  } else if (m.length === 6) {
    /* 英文：January 28 — February 1, 2027 */
    const mo1 = OFFICIAL_MONTHS[m[1].toLowerCase()];
    const mo2 = OFFICIAL_MONTHS[m[3].toLowerCase()];
    if (!mo1 || !mo2) return null;
    start = new Date(Date.UTC(Number(m[5]), mo1 - 1, Number(m[2]), 0, 0));
    end = new Date(Date.UTC(Number(m[5]), mo2 - 1, Number(m[4]), 23, 59));
  }
  if (!start || Number.isNaN(start.getTime())) return null;
  const fmt = (d) => d.getUTCFullYear() + "." + officialPad(d.getUTCMonth() + 1) + "." + officialPad(d.getUTCDate());
  const sameDay = end && start.getTime() === end.getTime();
  return {
    startIso: start.toISOString().replace("Z", "+08:00"),
    endIso: end ? end.toISOString().replace("Z", "+08:00") : null,
    display: sameDay ? fmt(start) : fmt(start) + " — " + fmt(end),
    future: end ? end.getTime() > Date.now() : start.getTime() > Date.now(),
  };
}

function extractOfficialNotices(html, baseUrl) {
  const out = [];
  const seen = new Set();
  const anchorRe = /<a[^>]+href="([^"]+)"[^>]*>([\s\S]{0,240}?)<\/a>/g;
  let m;
  while ((m = anchorRe.exec(html)) !== null && out.length < OFFICIAL_NOTICE_LIMIT) {
    const title = stripTags(m[2]).replace(/\s+/g, " ").trim();
    if (title.length < 10 || title.length > 90) continue;
    if (!/竞赛|大赛|挑战赛|选拔赛|比赛|contest|competition/i.test(title)) continue;
    if (/获奖|名单|公示|结果|成绩|表彰|评审|落幕|圆满|闭幕|证书/.test(title)) continue;
    if (m[1].includes("#")) continue;
    let url;
    try {
      url = new URL(m[1], baseUrl).href;
    } catch {
      continue;
    }
    if (!/^https?:/.test(url) || seen.has(url)) continue;
    seen.add(url);
    const ctx = html.slice(m.index, m.index + m[0].length + 200);
    const dm = ctx.match(/20\d{2}[-/.年]\s*\d{1,2}[-/.月]\s*\d{1,2}/);
    out.push({ title, url, date: dm ? dm[0].replace(/\s+/g, "") : null });
  }
  return out;
}

/* ---------------- 小工具 ---------------- */

function log(...args) {
  console.log(...args);
}

async function fetchText(url) {
  const controller = new AbortController();
  const timer = setTimeout(() => controller.abort(), FETCH_TIMEOUT);
  try {
    const res = await fetch(url, {
      signal: controller.signal,
      headers: {
        "User-Agent":
          "Mozilla/5.0 (compatible; HubuCompassBot/1.0; +campus-competition-info)",
      },
    });
    if (!res.ok) throw new Error(`HTTP ${res.status}`);
    const buf = await res.arrayBuffer();
    let text = new TextDecoder("utf-8").decode(buf);
    /* utf-8 解出无效字节（U+FFFD）才尝试 gb18030 兜底，且只在坏字符更少时采用。
       不能用「无中文→gb18030」：纯英文页面（如 COMAP）会被打成乱码。 */
    if (text.includes("\uFFFD")) {
      try {
        const alt = new TextDecoder("gb18030").decode(buf);
        if (alt.split("\uFFFD").length < text.split("\uFFFD").length) {
          text = alt;
        }
      } catch {
        /* 保持 utf-8 结果 */
      }
    }
    return text;
  } finally {
    clearTimeout(timer);
  }
}

function stripTags(html) {
  return html
    .replace(/<script[\s\S]*?<\/script>/gi, " ")
    .replace(/<style[\s\S]*?<\/style>/gi, " ")
    .replace(/<br\s*\/?>/gi, "\n")
    .replace(/<\/(p|div|li|tr|h[1-6])>/gi, "\n")
    .replace(/<[^>]+>/g, " ")
    .replace(/&nbsp;/gi, " ")
    .replace(/&amp;/gi, "&")
    .replace(/&lt;/gi, "<")
    .replace(/&gt;/gi, ">")
    .replace(/&quot;/gi, '"')
    .replace(/&#39;/gi, "'")
    .replace(/[ \t]+/g, " ")
    .replace(/\n\s*\n\s*\n+/g, "\n\n");
}

/* ---------------- 列表页解析 ---------------- */

function parseListPage(html, baseUrl) {
  const items = [];
  const anchorRe = /<a[^>]+href="([^"]*\/info\/[^"]+)"[^>]*>([\s\S]*?)<\/a>/g;
  let match;
  while ((match = anchorRe.exec(html))) {
    const title = stripTags(match[2]).replace(/\s+/g, "").trim();
    if (title.length < 8) continue;
    const after = html.slice(match.index + match[0].length, match.index + match[0].length + 220);
    const dateMatch = after.match(/(20\d{2})-(\d{2})-(\d{2})/);
    if (!dateMatch) continue;
    let url;
    try {
      url = new URL(match[1], baseUrl).href;
    } catch {
      continue;
    }
    items.push({
      title,
      url,
      publishDate: `${dateMatch[1]}-${dateMatch[2]}-${dateMatch[3]}`,
    });
  }
  return items;
}

/* 顺着「下页」链接多抓一页（博达 CMS 的分页序号是倒着的） */
function findNextPage(html, baseUrl) {
  const m = html.match(/<a[^>]+href="([^"]+)"[^>]*>\s*下页\s*<\/a>/);
  if (!m) return null;
  try {
    return new URL(m[1], baseUrl).href;
  } catch {
    return null;
  }
}

const COMPETITION_RE = /竞赛|大赛|挑战赛|选拔赛|系列赛/;
const NOISE_RE = /公示|获奖|名单|结果|成绩|表彰|评审|通知查询/;

function isCompetitionNotice(title) {
  return COMPETITION_RE.test(title) && !NOISE_RE.test(title);
}

/* ---------------- 详情页截止时间解析 ---------------- */

const STRONG_WORDS = /截止|逾期|之前|结束/;
const DEADLINE_KEYWORDS = /截止|逾期|之前|结束|报送|提交|报名/g;

function buildDate(y, mo, d, hh, mi) {
  if (mo < 1 || mo > 12 || d < 1 || d > 31 || hh < 0 || hh > 23 || mi < 0 || mi > 59) return null;
  const ts = Date.UTC(y, mo - 1, d, hh - 8, mi); /* 按 +08:00 构建 */
  const date = new Date(ts);
  if (date.getUTCMonth() !== mo - 1 || date.getUTCDate() !== d) return null; /* 滚动月防御 */
  return date;
}

function collectDates(win, fallbackYear) {
  const found = [];
  let m;
  const full = /(\d{4})\s*年\s*(\d{1,2})\s*月\s*(\d{1,2})\s*日/g;
  while ((m = full.exec(win))) found.push({ y: +m[1], mo: +m[2], d: +m[3], end: m.index + m[0].length });
  const iso = /(\d{4})[-/.](\d{1,2})[-/.](\d{1,2})/g;
  while ((m = iso.exec(win))) found.push({ y: +m[1], mo: +m[2], d: +m[3], end: m.index + m[0].length });
  const md = /(\d{1,2})\s*月\s*(\d{1,2})\s*日/g;
  while ((m = md.exec(win))) found.push({ y: fallbackYear, mo: +m[1], d: +m[2], end: m.index + m[0].length });
  return found;
}

function extractDeadline(text, publishDate) {
  const now = Date.now();
  const pub = publishDate ? new Date(`${publishDate}T00:00:00+08:00`) : null;
  const fallbackYear = pub && !Number.isNaN(pub.getTime()) ? pub.getUTCFullYear() : new Date().getFullYear();

  let km;
  const strong = [];
  const weak = [];
  DEADLINE_KEYWORDS.lastIndex = 0;
  while ((km = DEADLINE_KEYWORDS.exec(text))) {
    const start = Math.max(0, km.index - 80);
    const win = text.slice(start, km.index + 100);
    const bucket = STRONG_WORDS.test(win) ? strong : weak;
    for (const cand of collectDates(win, fallbackYear)) {
      const timeMatch = text
        .slice(start + cand.end, start + cand.end + 16)
        .match(/(\d{1,2})[:：时](\d{2})/);
      const hh = timeMatch ? +timeMatch[1] : 23;
      const mi = timeMatch ? +timeMatch[2] : 59;
      const date = buildDate(cand.y, cand.mo, cand.d, hh, mi);
      if (date) bucket.push(date);
    }
  }

  /* 优先取「截止/逾期/之前」等强词附近的未来时间；实在没有再看弱词。
     官方存档通知大多已过期：过期即丢弃，且只认一年内的（更远的视为噪声）。 */
  const pool = strong.length > 0 ? strong : weak;
  const future = pool
    .map((d) => d.getTime())
    .filter((ts) => ts > now && ts < now + 400 * 86400000)
    .sort((a, b) => a - b);
  if (future.length === 0) return null;
  return new Date(future[0]).toISOString().replace("Z", "+08:00");
}

/* ---------------- 与竞赛目录匹配 ---------------- */

function normalizeName(s) {
  return s.replace(/[“”"'’‘（）()\s·、，,]/g, "");
}

function shortenLabel(name) {
  return name.length <= 12 ? name : `${name.slice(0, 11)}…`;
}

function matchCatalog(title, catalog) {
  const t = normalizeName(title);
  let best = null;
  let bestLen = 0;
  for (const comp of catalog) {
    const n = normalizeName(comp.name);
    if (n.length >= 5 && t.includes(n) && n.length > bestLen) {
      best = comp;
      bestLen = n.length;
    }
  }
  for (const comp of catalog) {
    const n = normalizeName(comp.name);
    const tokens = n
      .split(/全国|中国|国际|美国|湖北大学|第[一二三四五六七八九十百\d]+届/)
      .filter((token) => token.length >= 3);
    for (const token of tokens) {
      if (t.includes(token) && token.length > bestLen) {
        best = comp;
        bestLen = token.length;
      }
    }
  }
  return best;
}

/* ---------------- 主流程 ---------------- */

const sleep = (ms) => new Promise((resolve) => setTimeout(resolve, ms));

async function main() {
  log("── 湖北大学赛事情报更新 ──");

  /* 1. 抓列表 */
  const notices = new Map(); /* url -> notice */
  const sourcesUsed = [];
  for (const source of SOURCES) {
    let listHtml;
    try {
      listHtml = await fetchText(source.entry);
    } catch (err) {
      log(`✗ 拉取列表失败 ${source.entry}：${err.message}`);
      continue;
    }
    let pageUrl = source.entry;
    let pages = 0;
    while (pageUrl && pages < source.pages) {
      const pageItems = parseListPage(listHtml, pageUrl);
      for (const item of pageItems) {
        if (!notices.has(item.url)) notices.set(item.url, item);
      }
      pages += 1;
      const next = findNextPage(listHtml, pageUrl);
      if (!next || pages >= source.pages) break;
      await sleep(POLITENESS_MS);
      try {
        listHtml = await fetchText(next);
        pageUrl = next;
      } catch {
        break;
      }
    }
    sourcesUsed.push(source.name);
    log(`✓ ${source.name}：累计 ${notices.size} 条通知`);
  }

  if (notices.size === 0) {
    log("✗ 没有抓到任何通知，保留原有 data/intel-auto.js 不动。");
    process.exit(1);
  }

  /* 2. 过滤出竞赛类通知，按发布时间倒序 */
  const competitionNotices = [...notices.values()]
    .filter((item) => isCompetitionNotice(item.title))
    .sort((a, b) => (a.publishDate < b.publishDate ? 1 : -1))
    .slice(0, DETAIL_LIMIT);
  log(`✓ 其中竞赛相关通知 ${competitionNotices.length} 条（最多处理 ${DETAIL_LIMIT} 条详情）`);

  /* 3. 逐条抓详情，提取截止时间 */
  const catalog = JSON.parse(
    extractCatalogJson(readFileSync(path.join(ROOT, "data", "competitions.js"), "utf8")),
  );
  const items = [];
  for (const notice of competitionNotices) {
    await sleep(POLITENESS_MS);
    let detailText = "";
    try {
      detailText = stripTags(await fetchText(notice.url));
    } catch (err) {
      log(`  · 详情失败 ${notice.title.slice(0, 24)}…（${err.message}）`);
    }
    const deadline = detailText ? extractDeadline(detailText, notice.publishDate) : null;
    const comp = matchCatalog(notice.title, catalog);
    items.push({
      title: notice.title,
      url: notice.url,
      publishDate: notice.publishDate,
      deadline,
      no: comp ? comp.no : null,
      label: comp ? shortenLabel(comp.name) : null,
      matched: Boolean(comp),
    });
    const flag = deadline ? `截止 ${deadline.slice(0, 16).replace("T", " ")}` : "未见明确截止";
    const cat = comp ? `目录#${comp.no} ${comp.level}` : "目录外";
    log(`  · [${cat}] ${flag} · ${notice.title.slice(0, 30)}`);
  }

  const matchedCount = items.filter((item) => item.matched).length;
  const deadlineCount = items.filter((item) => item.deadline).length;
  const futureCount = items.filter(
    (item) => item.deadline && new Date(item.deadline).getTime() > Date.now(),
  ).length;

  if (items.length === 0) {
    log("✗ 过滤后没有竞赛通知，保留原有文件。");
    process.exit(2);
  }

  /* 3.5 竞赛官网信息提取 */
  const official = [];
  log("");
  log("── 竞赛官网信息提取 ──");
  for (const source of OFFICIAL_SOURCES) {
    let html = "";
    let lastErr = null;
    for (let attempt = 0; attempt < 2; attempt += 1) {
      try {
        html = await fetchText(source.entry);
        break;
      } catch (err) {
        lastErr = err;
        await sleep(800);
      }
    }
    if (!html) {
      log(`✗ 官网拉取失败 ${source.entry}：${lastErr ? lastErr.message : "空响应"}`);
      continue;
    }
    const text = stripTags(html);
    const win = parseContestWindow(source, text);
    official.push({
      no: source.no,
      name: source.name,
      url: source.entry,
      contestStart: win ? win.startIso : null,
      contestEnd: win ? win.endIso : null,
      contestDisplay: win ? win.display : null,
      contestFuture: win ? win.future : false,
      signupDeadline: null,
      notices: extractOfficialNotices(html, source.entry),
    });
    const flag = win ? (win.future ? `赛程 ${win.display}（未来）` : `赛程 ${win.display}（往届）`) : "未见赛程";
    log(`  · 目录#${source.no} ${source.name} · ${flag} · 官网通知 ${official[official.length - 1].notices.length} 条 · ${(html.length / 1024).toFixed(0)}KB`);
    await sleep(POLITENESS_MS);
  }

  /* 4. 写 data/intel-auto.js */
  const payload = {
    fetchedAt: new Date().toISOString().replace("Z", "+08:00"),
    sources: sourcesUsed,
    items,
    official,
  };
  const banner = [
    "/* ============================================================",
    "   本文件由 tools/update-intel.mjs 自动生成，请勿手改。",
    "   更新方式：在站点根目录执行 node tools/update-intel.mjs",
    "   或双击 tools/update-intel.cmd（需 Node.js 18+）。",
    `   数据来源：${sourcesUsed.join("；")}`,
    "   ============================================================ */",
  ].join("\n");
  const out = `${banner}\nwindow.INTEL_AUTO = ${JSON.stringify(payload, null, 2)};\n`;
  await mkdir(path.join(ROOT, "data"), { recursive: true });
  await writeFile(path.join(ROOT, "data", "intel-auto.js"), out, "utf8");

  log("");
  log(`✓ 已写入 data/intel-auto.js`);
  log(`  通知 ${items.length} 条 · 命中目录 ${matchedCount} 条 · 有截止时间 ${deadlineCount} 条（未来 ${futureCount} 条）`);
  log("  刷新网页即可看到合并结果（file:// 直接打开同样生效）。");
}

/* 从 competitions.js 文本里抠出 COMPETITIONS 的 JSON 数组 */
function extractCatalogJson(raw) {
  const marker = raw.indexOf("window.COMPETITIONS");
  if (marker < 0) throw new Error("找不到 window.COMPETITIONS");
  const start = raw.indexOf("[", marker);
  let depth = 0;
  let end = -1;
  for (let i = start; i < raw.length; i += 1) {
    if (raw[i] === "[") depth += 1;
    if (raw[i] === "]") {
      depth -= 1;
      if (depth === 0) {
        end = i;
        break;
      }
    }
  }
  if (end < 0) throw new Error("COMPETITIONS 数组解析失败");
  return raw.slice(start, end + 1);
}

main().catch((err) => {
  console.error("✗ 更新失败：", err);
  process.exit(1);
});
