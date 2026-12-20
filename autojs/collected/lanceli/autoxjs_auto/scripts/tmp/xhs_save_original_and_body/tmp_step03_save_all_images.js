"use strict";

auto.waitFor();

function clickFirstClickableAncestor(node) {
  let cur = node;
  let hop = 0;
  while (cur && hop < 8) {
    try {
      if (cur.clickable()) return cur.click();
      cur = cur.parent();
      hop += 1;
    } catch (e) {
      break;
    }
  }
  return false;
}

function parseTotalFromDesc() {
  const node = descContains("图片,第").findOne(3000);
  if (!node) return 1;
  const d = node.desc() || "";
  const m = d.match(/共(\d+)张/);
  if (!m) return 1;
  const n = parseInt(m[1], 10);
  return Number.isFinite(n) && n > 0 ? n : 1;
}

function saveCurrent() {
  const imageArea = descContains("图片,第").findOne(3000);
  if (!imageArea) {
    log("tmp step03: image area not found");
    return false;
  }
  const b = imageArea.bounds();
  const x = Math.floor((b.left + b.right) / 2);
  const y = Math.floor((b.top + b.bottom) / 2);
  press(x, y, 900);
  sleep(1000);

  const saveText = text("保存").findOne(2500) || textContains("保存").findOne(1200);
  if (!saveText) {
    log("tmp step03: save item not found");
    return false;
  }
  if (!clickFirstClickableAncestor(saveText)) {
    const sb = saveText.bounds();
    click(Math.floor((sb.left + sb.right) / 2), Math.floor((sb.top + sb.bottom) / 2));
  }
  sleep(1200);
  return true;
}

function swipeToNext() {
  const ok = swipe(900, 950, 180, 950, 260);
  sleep(900);
  return ok;
}

function run() {
  sleep(1000);
  const total = parseTotalFromDesc();
  log("tmp step03: total=" + total);

  for (let i = 1; i <= total; i += 1) {
    const ok = saveCurrent();
    log("tmp step03: save index=" + i + ", ok=" + ok);
    if (i < total) swipeToNext();
  }
  log("tmp step03: done");
}

run();
