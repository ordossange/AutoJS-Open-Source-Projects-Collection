import sharp from "sharp";
import type { Generated, Point } from "@/lib/groq";

const W = 1080;
const H = 1080;
const PAD = 70;
const FONT = "Arial, Helvetica, sans-serif";
const INK = "#0f172a";
const SOFT = "#334155";

const THEMES = [
  { bg: "#FEF3D6", accent: "#F97316" },
  { bg: "#E3EEFF", accent: "#2563EB" },
  { bg: "#DDF5E3", accent: "#16A34A" },
  { bg: "#EBE3FB", accent: "#7C3AED" },
];

function esc(s: string) {
  return s
    .replace(/&/g, "&amp;")
    .replace(/</g, "&lt;")
    .replace(/>/g, "&gt;")
    .replace(/"/g, "&quot;");
}

function wrap(
  text: string,
  size: number,
  maxWidth: number,
  factor: number
): string[] {
  const maxChars = Math.max(6, Math.floor(maxWidth / (size * factor)));
  const words = text.split(/\s+/).filter(Boolean);
  const lines: string[] = [];
  let line = "";
  for (const w of words) {
    const next = line ? `${line} ${w}` : w;
    if (next.length > maxChars && line) {
      lines.push(line);
      line = w;
    } else {
      line = next;
    }
  }
  if (line) lines.push(line);
  return lines;
}

function textBlock(
  ls: string[],
  x: number,
  y: number,
  lh: number,
  size: number,
  attrs: string
) {
  return ls
    .map(
      (l, i) =>
        `<text x="${x}" y="${y + i * lh}" font-family="${FONT}" font-size="${size}" ${attrs}>${esc(l)}</text>`
    )
    .join("\n");
}

function icon(x: number, y: number, size: number, inner: string) {
  return `<g transform="translate(${x} ${y}) scale(${size / 100})">${inner}</g>`;
}

const ROCKET = `<path d="M42 76 Q50 98 58 76 Z" fill="#f59e0b"/><path d="M38 64 L20 86 L38 78 Z" fill="#ef4444"/><path d="M62 64 L80 86 L62 78 Z" fill="#ef4444"/><path d="M50 4 C70 22 72 52 62 78 L38 78 C28 52 30 22 50 4 Z" fill="#3b82f6"/><circle cx="50" cy="38" r="10" fill="#ffffff" stroke="#1e3a8a" stroke-width="3"/>`;

const CHART = `<rect x="8" y="62" width="20" height="30" rx="3" fill="#7c3aed"/><rect x="38" y="44" width="20" height="48" rx="3" fill="#7c3aed"/><rect x="68" y="26" width="20" height="66" rx="3" fill="#7c3aed"/><path d="M8 40 L40 24 L58 32 L86 8" fill="none" stroke="#a78bfa" stroke-width="6" stroke-linecap="round" stroke-linejoin="round"/><path d="M74 6 L92 4 L90 22 Z" fill="#a78bfa"/>`;

const BULB = `<circle cx="50" cy="40" r="28" fill="#fbbf24"/><rect x="38" y="64" width="24" height="14" rx="4" fill="#94a3b8"/><rect x="42" y="80" width="16" height="8" rx="3" fill="#64748b"/><path d="M42 40 Q50 52 58 40" fill="none" stroke="#ffffff" stroke-width="4" stroke-linecap="round"/><path d="M50 8 V2 M14 20 L9 15 M86 20 L91 15" stroke="#f59e0b" stroke-width="4" stroke-linecap="round"/>`;

const LAPTOP = `<rect x="12" y="22" width="76" height="50" rx="6" fill="#1e293b"/><rect x="17" y="27" width="66" height="40" rx="3" fill="#e0efff"/><circle cx="23" cy="32" r="2" fill="#ef4444"/><circle cx="29" cy="32" r="2" fill="#f59e0b"/><circle cx="35" cy="32" r="2" fill="#22c55e"/><rect x="24" y="42" width="34" height="5" rx="2.5" fill="#9ec5f0"/><rect x="24" y="51" width="46" height="5" rx="2.5" fill="#bcd7f5"/><rect x="24" y="60" width="26" height="4" rx="2" fill="#bcd7f5"/><path d="M4 76 H96 L90 86 H10 Z" fill="#94a3b8"/><rect x="62" y="2" width="36" height="30" rx="9" fill="#f97316"/><path d="M70 31 L70 42 L82 31 Z" fill="#f97316"/><text x="80" y="25" text-anchor="middle" font-family="${FONT}" font-size="26" font-weight="bold" fill="#ffffff">?</text>`;

function check(cx: number, cy: number, r: number, color: string) {
  return `<circle cx="${cx}" cy="${cy}" r="${r}" fill="${color}"/><path d="M${cx - r * 0.45} ${cy + r * 0.02} L${cx - r * 0.1} ${cy + r * 0.38} L${cx + r * 0.48} ${cy - r * 0.32}" fill="none" stroke="#ffffff" stroke-width="${r * 0.28}" stroke-linecap="round" stroke-linejoin="round"/>`;
}

function card(x: number, y: number, w: number, h: number, accent: string) {
  return `<rect x="${x}" y="${y + 6}" width="${w}" height="${h}" rx="28" fill="${accent}" opacity="0.1"/><rect x="${x}" y="${y}" width="${w}" height="${h}" rx="28" fill="#ffffff" stroke="${accent}" stroke-opacity="0.18" stroke-width="2"/>`;
}

function header(n: number, title: string, subtitle: string, subSize: number) {
  const t = THEMES[n - 1];
  const subLines = wrap(subtitle, subSize, W - 2 * PAD, 0.54).slice(0, 3);
  const lh = subSize * 1.3;
  const y0 = 285;
  const markup = `<circle cx="${PAD + 55}" cy="${PAD + 60}" r="55" fill="${t.accent}"/>
<text x="${PAD + 55}" y="${PAD + 83}" text-anchor="middle" font-family="${FONT}" font-size="66" font-weight="bold" fill="#ffffff">${n}</text>
<text x="${PAD + 140}" y="${PAD + 90}" font-family="${FONT}" font-size="84" font-weight="bold" fill="${INK}">${esc(title)}</text>
${textBlock(subLines, PAD, y0, lh, subSize, `fill="${SOFT}"`)}`;
  return { markup, bottom: y0 + (subLines.length - 1) * lh };
}

function doc(n: number, body: string) {
  const t = THEMES[n - 1];
  return `<svg xmlns="http://www.w3.org/2000/svg" width="${W}" height="${H}" viewBox="0 0 ${W} ${H}">
<rect width="${W}" height="${H}" fill="${t.bg}"/>
<circle cx="${W - 30}" cy="40" r="230" fill="#ffffff" opacity="0.45"/>
<circle cx="0" cy="${H}" r="270" fill="${t.accent}" opacity="0.07"/>
${body}
<text x="${W - PAD}" y="${H - 45}" text-anchor="end" font-family="${FONT}" font-size="28" fill="#64748b">${n} / 4</text>
</svg>`;
}

function situationSlide(question: string, situation: string) {
  const t = THEMES[0];
  const h = header(1, "Situation", situation, 44);
  const cardTop = h.bottom + 40;
  const cardW = W - 2 * PAD;
  const padX = 36;
  const maxBottom = 810;

  let qs = 40;
  let ql: string[] = [];
  for (qs = 40; qs >= 26; qs -= 2) {
    ql = wrap(question, qs, cardW - 2 * padX, 0.6);
    if (cardTop + 100 + (ql.length - 1) * qs * 1.3 + 40 <= maxBottom) break;
  }
  const lh = qs * 1.3;
  const cardH = 100 + (ql.length - 1) * lh + 40;

  const body = `${h.markup}
${card(PAD, cardTop, cardW, cardH, t.accent)}
<text x="${PAD + padX}" y="${cardTop + 54}" font-family="${FONT}" font-size="26" font-weight="bold" fill="${t.accent}" letter-spacing="3">INTERVIEW QUESTION</text>
${textBlock(ql, PAD + padX, cardTop + 108, lh, qs, `font-weight="bold" fill="${INK}"`)}
${icon(W / 2 - 100, 850, 200, LAPTOP)}`;
  return doc(1, body);
}

function checklistSlide(
  n: number,
  title: string,
  subtitle: string,
  points: Point[]
) {
  const t = THEMES[n - 1];
  const h = header(n, title, subtitle, 40);
  const top = h.bottom + 45;
  const avail = H - 100 - top;
  const gap = 16;
  const textX = PAD + 100;
  const textW = W - 2 * PAD - 100 - 30;

  let size = 24;
  let lh = 0;
  let padY = 0;
  let blocks: string[][] = [];
  for (let s = 36; s >= 24; s -= 2) {
    size = s;
    lh = s * 1.32;
    padY = s * 0.6;
    blocks = points.map((p) => wrap(`${p.label}: ${p.text}`, s, textW, 0.56));
    const total =
      blocks.reduce((a, b) => a + 2 * padY + b.length * lh, 0) +
      gap * (blocks.length - 1);
    if (total <= avail) break;
  }

  const parts: string[] = [];
  let y = top;
  blocks.forEach((ls, i) => {
    const ch = 2 * padY + ls.length * lh;
    const label = `${points[i].label}:`;
    parts.push(card(PAD, y, W - 2 * PAD, ch, t.accent));
    parts.push(check(PAD + 50, y + ch / 2, 24, t.accent));
    ls.forEach((l, j) => {
      const ty = y + padY + size + j * lh;
      const body =
        j === 0 && l.startsWith(label)
          ? `<tspan font-weight="bold" fill="${INK}">${esc(label)}</tspan><tspan fill="${SOFT}">${esc(l.slice(label.length))}</tspan>`
          : `<tspan fill="${SOFT}">${esc(l)}</tspan>`;
      parts.push(
        `<text xml:space="preserve" x="${textX}" y="${ty}" font-family="${FONT}" font-size="${size}">${body}</text>`
      );
    });
    y += ch + gap;
  });

  return doc(n, `${h.markup}\n${parts.join("\n")}`);
}

function resultSlide(r: Generated["result"]) {
  const t = THEMES[3];
  const h = header(4, "Result", r.subtitle, 40);
  const tilesY = h.bottom + 40;
  const tileH = 240;
  const gap = 24;
  const tileW = (W - 2 * PAD - gap) / 2;

  const tiles = [0, 1]
    .map((i) => {
      const x = PAD + i * (tileW + gap);
      const cx = x + tileW / 2;
      const ls = wrap(r.highlights[i], 38, tileW - 40, 0.6).slice(0, 2);
      return `${card(x, tilesY, tileW, tileH, t.accent)}
${icon(cx - 55, tilesY + 18, 110, i === 0 ? ROCKET : CHART)}
${textBlock(ls, cx, tilesY + 175, 46, 38, `text-anchor="middle" font-weight="bold" fill="${INK}"`)}`;
    })
    .join("\n");

  const reflY = tilesY + tileH + 30;
  const reflH = Math.max(170, H - 95 - reflY);
  const rx = PAD + 150;
  const rw = W - PAD - 30 - rx;
  let rs = 22;
  let rl: string[] = [];
  for (let s = 32; s >= 22; s -= 2) {
    rs = s;
    rl = wrap(r.reflection, s, rw, 0.54);
    if (96 + (rl.length - 1) * s * 1.3 + 28 <= reflH) break;
  }

  const body = `${h.markup}
${tiles}
${card(PAD, reflY, W - 2 * PAD, reflH, t.accent)}
${icon(PAD + 25, reflY + reflH / 2 - 50, 100, BULB)}
<text x="${rx}" y="${reflY + 62}" font-family="${FONT}" font-size="40" font-weight="bold" fill="${INK}">Reflection</text>
${textBlock(rl, rx, reflY + 106, rs * 1.3, rs, `fill="${SOFT}"`)}`;
  return doc(4, body);
}

export function buildSlides(question: string, g: Generated) {
  return [
    situationSlide(question, g.situation),
    checklistSlide(2, "Prioritization", g.prioritization.subtitle, g.prioritization.points),
    checklistSlide(3, "Execution", g.execution.subtitle, g.execution.points),
    resultSlide(g.result),
  ];
}

export async function svgToPng(svg: string): Promise<Buffer> {
  return sharp(Buffer.from(svg), { density: 144 })
    .resize(W, H)
    .png()
    .toBuffer();
}