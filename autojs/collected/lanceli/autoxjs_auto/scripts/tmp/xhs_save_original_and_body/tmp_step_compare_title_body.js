"use strict";

auto.waitFor();

function cleanText(s) {
  return (s || "").replace(/\s+/g, " ").trim();
}

function isInterestingText(t) {
  if (!t || t.length <= 1) return false;
  const denyExact = {
    "说点什么...": true,
    "点赞": true,
    "收藏": true,
    "评论": true,
    "关注": true
  };
  if (denyExact[t]) return false;
  if (t.startsWith("第") || t.startsWith("共")) return false;
  return true;
}

function uniqueKeepOrder(arr) {
  const out = [];
  const seen = {};
  for (let i = 0; i < arr.length; i += 1) {
    const x = arr[i];
    if (!seen[x]) {
      seen[x] = true;
      out.push(x);
    }
  }
  return out;
}

function parseBodyFromScreen() {
  sleep(900);
  const nodes = className("android.widget.TextView").find();
  const items = [];
  for (let i = 0; i < nodes.size(); i += 1) {
    const n = nodes.get(i);
    const t = cleanText(n.text());
    if (!isInterestingText(t)) continue;
    let rid = "";
    let top = 0;
    let bottom = 0;
    try {
      rid = String(n.id() || "");
      const b = n.bounds();
      top = Number(b.top || 0);
      bottom = Number(b.bottom || 0);
    } catch (e) {}
    items.push({ text: t, rid: rid, top: top, bottom: bottom });
  }

  const uniqItems = [];
  const seen = {};
  for (let i = 0; i < items.length; i += 1) {
    const x = items[i];
    if (!seen[x.text]) {
      seen[x.text] = true;
      uniqItems.push(x);
    }
  }

  const withoutAuthor = uniqItems.filter((x) => x.rid !== "com.xingin.xhs:id/nickNameTV");
  const contentZone = withoutAuthor.filter((x) => x.top >= 1600);
  const pool = contentZone.length > 0 ? contentZone : withoutAuthor;

  let bodyItem = null;
  for (let i = 0; i < pool.length; i += 1) {
    const item = pool[i];
    if (!bodyItem || item.text.length > bodyItem.text.length) bodyItem = item;
  }
  const body = bodyItem ? bodyItem.text : "";

  let title = "";
  if (bodyItem) {
    let nearestAbove = null;
    for (let i = 0; i < pool.length; i += 1) {
      const item2 = pool[i];
      if (item2.text === bodyItem.text) continue;
      if (item2.top < bodyItem.top && item2.text.length <= 60) {
        if (!nearestAbove || item2.top > nearestAbove.top) nearestAbove = item2;
      }
    }
    if (nearestAbove) title = nearestAbove.text;
  }
  if (!title) {
    const fallbackShort = pool.find((x) => x.text.length <= 60);
    title = fallbackShort ? fallbackShort.text : "";
  }

  return {
    title: title,
    body: body,
    all_texts: uniqueKeepOrder(uniqItems.map((x) => x.text)),
    pool: pool
  };
}

function main() {
  const r = parseBodyFromScreen();
  log("xhs_compare: title=" + (r.title || "<empty>"));
  log("xhs_compare: body=" + (r.body || "<empty>"));
  log("xhs_compare: title_len=" + (r.title || "").length + ", body_len=" + (r.body || "").length);
  for (let i = 0; i < r.pool.length && i < 15; i += 1) {
    const p = r.pool[i];
    log("xhs_compare: pool[" + i + "] top=" + p.top + " rid=" + p.rid + " text=" + p.text);
  }
  for (let j = 0; j < r.all_texts.length && j < 20; j += 1) {
    log("xhs_compare: text[" + j + "] " + r.all_texts[j]);
  }
}

main();
