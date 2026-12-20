"use strict";

auto.waitFor();

function clickFirstClickableAncestor(node) {
  let cur = node;
  let hop = 0;
  while (cur && hop < 8) {
    try {
      if (cur.clickable()) {
        const ok = cur.click();
        log("tmp step02: clicked ancestor hop=" + hop + ", ok=" + ok);
        return true;
      }
      cur = cur.parent();
      hop += 1;
    } catch (e) {
      break;
    }
  }
  return false;
}

function run() {
  sleep(1000);
  const imageArea = descContains("图片,第").findOne(4000);
  if (!imageArea) {
    log("tmp step02: image area not found");
    return;
  }
  const b = imageArea.bounds();
  const x = Math.floor((b.left + b.right) / 2);
  const y = Math.floor((b.top + b.bottom) / 2);
  const pressOk = press(x, y, 900);
  log("tmp step02: long press image center, ok=" + pressOk + ", at=(" + x + "," + y + ")");

  sleep(1200);
  const saveText = text("保存").findOne(3500) || textContains("保存").findOne(2000);
  if (!saveText) {
    log("tmp step02: save item not found after long press");
    return;
  }

  const clicked = clickFirstClickableAncestor(saveText);
  if (!clicked) {
    const sb = saveText.bounds();
    click(Math.floor((sb.left + sb.right) / 2), Math.floor((sb.top + sb.bottom) / 2));
    log("tmp step02: fallback click by bounds center");
  }

  sleep(1200);
  log("tmp step02: done");
}

run();
