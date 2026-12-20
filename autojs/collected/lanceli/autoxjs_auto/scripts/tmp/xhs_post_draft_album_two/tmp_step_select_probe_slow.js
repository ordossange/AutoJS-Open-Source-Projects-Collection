"use strict";

/**
 * 慢速坐标探测（相册选图页）
 * - 按 3 列网格逐个点击候选坐标
 * - 每次点击后等待“下一步(x)”变化
 * - 输出可用坐标序列
 */

auto.waitFor();

function logx(msg) {
  log("xhs_select_probe_slow: " + msg);
}

function getPickedFromNext() {
  const n = textMatches(/下一步\(\d+\)|下一步/).findOne(1800);
  if (!n) return -1;
  const t = String(n.text() || "");
  const m = t.match(/下一步\((\d+)\)/);
  if (m) return parseInt(m[1], 10) || 0;
  if (t === "下一步") return 1;
  return 0;
}

function waitPickedChange(prev, timeoutMs) {
  const timeout = timeoutMs || 2600;
  const start = Date.now();
  while (Date.now() - start < timeout) {
    const cur = getPickedFromNext();
    if (cur !== prev && cur >= 0) return cur;
    sleep(220);
  }
  return getPickedFromNext();
}

function main() {
  function getPoint(idx) {
    if (idx === 0) return { x: 285, y: 388 };
    if (idx === 1) return { x: 647, y: 388 };
    if (idx === 2) return { x: 1011, y: 388 };
    if (idx === 3) return { x: 285, y: 750 };
    if (idx === 4) return { x: 647, y: 750 };
    if (idx === 5) return { x: 1011, y: 750 };
    if (idx === 6) return { x: 285, y: 1112 };
    if (idx === 7) return { x: 647, y: 1112 };
    if (idx === 8) return { x: 1011, y: 1112 };
    return { x: 285, y: 388 };
  }
  const maxTap = 6; // 先短测两行，减少等待

  sleep(1200);
  let picked = getPickedFromNext();
  logx("start picked=" + picked);

  const successPts = [];
  for (let i = 0; i < maxTap; i += 1) {
    const pt = getPoint(i);
    const x = pt.x;
    const y = pt.y;

    logx("tap#" + (i + 1) + " at=(" + x + "," + y + "), prevPicked=" + picked);
    click(x, y);
    sleep(900); // 明确放慢点击节奏

    const after = waitPickedChange(picked, 3200);
    logx("tap#" + (i + 1) + " afterPicked=" + after);

    if (after > picked) {
      successPts.push("(" + x + "," + y + ")");
      picked = after;
    } else {
      // 若未变化，给一次更长等待，避免 UI 动画延迟
      sleep(700);
      const after2 = getPickedFromNext();
      logx("tap#" + (i + 1) + " retryCheck afterPicked=" + after2);
      if (after2 > picked) {
        successPts.push("(" + x + "," + y + ")");
        picked = after2;
      }
    }

    // 每 3 次稍作停顿，避免过快触发
    if ((i + 1) % 3 === 0) sleep(1000);
  }

  logx("final picked=" + picked);
  logx("success points: " + successPts.join(", "));
}

main();
