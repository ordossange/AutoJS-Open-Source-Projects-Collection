"use strict";

/**
 * 仅用于相册选图页临时探测：
 * 1) 枚举候选勾选节点
 * 2) 点击前 N 个候选
 * 3) 读取“下一步(x)”计数变化
 */

auto.waitFor();

function logx(msg) {
  log("xhs_select_probe: " + msg);
}

function getPickedFromNext() {
  const n = textMatches(/下一步\(\d+\)|下一步/).findOne(1200);
  if (!n) return -1;
  const t = String(n.text() || "");
  const m = t.match(/下一步\((\d+)\)/);
  if (m) return parseInt(m[1], 10) || 0;
  if (t === "下一步") return 1;
  return 0;
}

function collectCandidates() {
  const out = [];
  const nodes = className("android.widget.FrameLayout").clickable(true).find();
  if (!nodes || nodes.size() <= 0) return out;

  for (let i = 0; i < nodes.size(); i += 1) {
    const n = nodes.get(i);
    try {
      const b = n.bounds();
      const w = b.width();
      const h = b.height();
      const cx = b.centerX();
      const cy = b.centerY();
      if (w >= 100 && w <= 220 && h >= 100 && h <= 220 && cy >= 320 && cy <= 1900 && cx >= 180) {
        out.push({ idx: i, x: cx, y: cy, w: w, h: h, node: n });
      }
    } catch (e) {}
  }
  out.sort((a, b) => (a.y - b.y) || (a.x - b.x));
  return out;
}

function clickCandidate(c) {
  let ok = false;
  try {
    ok = !!c.node.click();
  } catch (e) {}
  if (!ok) {
    click(c.x, c.y);
    ok = true;
  }
  return ok;
}

function main() {
  sleep(1000);
  const before = getPickedFromNext();
  logx("before picked=" + before);

  const candidates = collectCandidates();
  logx("candidates=" + candidates.length);
  for (let i = 0; i < candidates.length && i < 12; i += 1) {
    let candInfo = candidates[i];
    logx("cand#" + i + " rawIdx=" + candInfo.idx + " at=(" + candInfo.x + "," + candInfo.y + ") size=" + candInfo.w + "x" + candInfo.h);
  }

  const tapN = Math.min(4, candidates.length);
  for (let i = 0; i < tapN; i += 1) {
    let candTap = candidates[i];
    clickCandidate(candTap);
    sleep(350);
  }

  sleep(900);
  const after = getPickedFromNext();
  logx("after picked=" + after + ", tapped=" + tapN);
}

main();
