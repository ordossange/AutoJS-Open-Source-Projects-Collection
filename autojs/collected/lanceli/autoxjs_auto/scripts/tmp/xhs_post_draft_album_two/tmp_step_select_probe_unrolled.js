"use strict";

auto.waitFor();

function logx(msg) {
  log("xhs_select_probe_unrolled: " + msg);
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

function tapAndCheck(x, y, tag, prev) {
  logx(tag + " tap at=(" + x + "," + y + "), prev=" + prev);
  click(x, y);
  sleep(1100);
  let now = getPickedFromNext();
  if (now < 0) {
    sleep(900);
    now = getPickedFromNext();
  }
  logx(tag + " after=" + now);
  return now > prev ? now : prev;
}

function main() {
  sleep(1200);
  let picked = getPickedFromNext();
  logx("start=" + picked);

  picked = tapAndCheck(285, 388, "p1", picked);
  sleep(900);
  picked = tapAndCheck(647, 388, "p2", picked);
  sleep(900);
  picked = tapAndCheck(1011, 388, "p3", picked);
  sleep(1200);
  picked = tapAndCheck(285, 750, "p4", picked);
  sleep(900);
  picked = tapAndCheck(647, 750, "p5", picked);
  sleep(900);
  picked = tapAndCheck(1011, 750, "p6", picked);

  logx("final=" + picked);
}

main();
