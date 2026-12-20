"use strict";

/**
 * 来源计划: scripts/plans/xhs_post_draft_album_two.plan.md
 * 目标: 首页 -> 发布 -> 相册选前两张 -> 填标题正文 -> 存草稿(确认)
 * 调试建议: adb logcat -s GlobalConsole:D
 */

auto.waitFor();

const APP_PKG = "com.xingin.xhs";
const SAVE_TOPIC = "xhs_save_original_and_body";
const CONTENT_SOURCE_LATEST_JSON = "/sdcard/脚本/" + SAVE_TOPIC + "/latest_result.json";
const FALLBACK_TITLE_TEXT = "AutoX草稿标题";
const FALLBACK_BODY_TEXT = "这是 AutoX 自动填写的草稿正文，用于验证存草稿弹窗确认链路。";

function logx(msg) {
  log("xhs_draft: " + msg);
}

function sleepShort(ms) {
  sleep(ms || 900);
}

function cleanText(s) {
  return String(s || "").replace(/\s+/g, " ").trim();
}

function waitForFile(path, timeoutMs) {
  const timeout = timeoutMs || 20000;
  const started = Date.now();
  while (Date.now() - started < timeout) {
    if (files.exists(path)) return true;
    sleep(500);
  }
  return files.exists(path);
}

function loadContentFromSavedNote() {
  waitForFile(CONTENT_SOURCE_LATEST_JSON, 22000);
  if (!files.exists(CONTENT_SOURCE_LATEST_JSON)) {
    logx("content source not found, fallback to default text");
    return {
      source: "fallback",
      title: FALLBACK_TITLE_TEXT,
      body: FALLBACK_BODY_TEXT,
      target_images: []
    };
  }

  try {
    const raw = files.read(CONTENT_SOURCE_LATEST_JSON, "utf-8");
    const data = JSON.parse(raw || "{}");
    const title = cleanText(data && data.note && data.note.title);
    const body = cleanText(data && data.note && data.note.body);
    const saveRecords = (data && data.save_records) || [];
    const imageCandidates = [];
    for (let i = 0; i < saveRecords.length; i += 1) {
      const rec = saveRecords[i] || {};
      const newFiles = rec.new_files || [];
      for (let j = 0; j < newFiles.length; j += 1) {
        const f = newFiles[j] || {};
        imageCandidates.push({
          path: String(f.path || ""),
          mtime: Number(f.mtime || 0),
          name: String(f.name || "")
        });
      }
    }
    imageCandidates.sort((a, b) => b.mtime - a.mtime);
    const seenPath = {};
    const targetImages = [];
    for (let i = 0; i < imageCandidates.length; i += 1) {
      const p = String(imageCandidates[i].path || "");
      const key = p || "row_" + i;
      if (seenPath[key]) continue;
      seenPath[key] = true;
      targetImages.push(imageCandidates[i]);
    }

    if (!title && !body) {
      logx("content source exists but note is empty, fallback to default text");
      return {
        source: "fallback",
        title: FALLBACK_TITLE_TEXT,
        body: FALLBACK_BODY_TEXT,
        target_images: targetImages
      };
    }
    logx("loaded content source from " + CONTENT_SOURCE_LATEST_JSON);
    return {
      source: CONTENT_SOURCE_LATEST_JSON,
      title: title || FALLBACK_TITLE_TEXT,
      body: body || FALLBACK_BODY_TEXT,
      target_images: targetImages
    };
  } catch (e) {
    logx("failed to parse content source, fallback: " + e);
    return {
      source: "fallback",
      title: FALLBACK_TITLE_TEXT,
      body: FALLBACK_BODY_TEXT,
      target_images: []
    };
  }
}

function waitTextClickable(t, timeoutMs) {
  return text(t).clickable(true).findOne(timeoutMs || 4000);
}

function clickByCenter(node) {
  if (!node) return false;
  try {
    const b = node.bounds();
    return click(b.centerX(), b.centerY());
  } catch (e) {
    return false;
  }
}

function clickFirstClickableAncestor(node, maxHop) {
  let cur = node;
  let hop = 0;
  const max = maxHop || 8;
  while (cur && hop < max) {
    try {
      if (cur.clickable()) return !!cur.click();
      cur = cur.parent();
      hop += 1;
    } catch (e) {
      break;
    }
  }
  return false;
}

function tapPublishFromHome() {
  let btn = desc("发布").clickable(true).findOne(2200);
  if (!btn) btn = descContains("发布").clickable(true).findOne(1200);
  if (!btn) {
    // 兜底: 文本或坐标
    btn = text("发布").clickable(true).findOne(1200);
  }
  if (!btn) {
    btn = textContains("发布").clickable(true).findOne(800);
  }
  if (btn) {
    btn.click();
    logx("clicked publish entry");
    return true;
  }
  // 首页底部发布区域中心兜底
  click(540, 2110);
  sleepShort(900);
  logx("fallback tapped publish area");
  return true;
}

function hasPublishPlusButton(timeoutMs) {
  const t = timeoutMs || 800;
  const byDesc =
    desc("发布").findOne(t) ||
    descContains("发布").findOne(300) ||
    text("发布").findOne(300) ||
    textContains("发布").findOne(300);
  if (byDesc) return true;

  // 文案缺失场景兜底: 首页底部中间加号按钮常见于 ImageView，可点击且位于底部中间区域
  const icons = className("android.widget.ImageView").clickable(true).find();
  if (!icons || icons.size() <= 0) return false;
  for (let i = 0; i < icons.size(); i += 1) {
    const n = icons.get(i);
    try {
      const b = n.bounds();
      const cx = b.centerX();
      const cy = b.centerY();
      if (cx >= 430 && cx <= 650 && cy >= 1800) return true;
    } catch (e) {}
  }
  return false;
}

function backToHomeFeed(maxTry) {
  const max = maxTry || 8;
  for (let i = 0; i < max; i += 1) {
    if (hasPublishPlusButton(900)) {
      logx("already at home-like page, publish-plus visible");
      return true;
    }
    back();
    sleep(900);
  }
  return hasPublishPlusButton(1200);
}

function openAlbumPicker() {
  const album = waitTextClickable("从相册选择", 5000);
  if (!album) return false;
  album.click();
  logx("opened album picker");
  return true;
}

function selectImagesInAlbum(content) {
  const targetImages = (content && content.target_images) || [];
  let pickCount = targetImages.length;
  if (pickCount <= 0) pickCount = 2;
  function getPickedFromNext() {
    const n = textMatches(/下一步\(\d+\)|下一步/).findOne(1800);
    if (!n) return -1;
    const t = String(n.text() || "");
    const m = t.match(/下一步\((\d+)\)/);
    if (m) return parseInt(m[1], 10) || 0;
    if (t === "下一步") return 1;
    return 0;
  }
  function tapAndWaitIncrease(x, y, prevPicked) {
    click(x, y);
    sleep(1100);
    let now = getPickedFromNext();
    if (now <= prevPicked) {
      sleep(900);
      now = getPickedFromNext();
    }
    return now;
  }

  // 与 tmp_step_select_probe_unrolled 一致：三列网格、显式坐标，避免 AutoX 下数组/取模导致坐标错乱
  let picked = getPickedFromNext();
  if (picked < 0) picked = 0;
  let selected = 0;
  let row = 0;
  const maxRows = 12;
  while (selected < pickCount && row < maxRows) {
    const y = 388 + row * 362;

    if (selected < pickCount) {
      let after = tapAndWaitIncrease(285, y, picked);
      if (after > picked) {
        selected += 1;
        picked = after;
      }
    }
    if (selected < pickCount) {
      let after2 = tapAndWaitIncrease(647, y, picked);
      if (after2 > picked) {
        selected += 1;
        picked = after2;
      }
    }
    if (selected < pickCount) {
      let after3 = tapAndWaitIncrease(1011, y, picked);
      if (after3 > picked) {
        selected += 1;
        picked = after3;
      }
    }

    row += 1;
    if (row % 3 === 0 && selected < pickCount) {
      swipe(540, 1700, 540, 900, 260);
      sleep(1000);
    }
  }

  let pickedByNext = getPickedFromNext();
  if (pickedByNext < 0) pickedByNext = 0;
  const ok = selected >= pickCount || picked >= pickCount || pickedByNext >= pickCount;
  logx(
    "album pickCount=" +
      pickCount +
      ", selectedConfirmed=" +
      selected +
      ", finalPicked=" +
      picked +
      ", nextRead=" +
      pickedByNext +
      ", ok=" +
      ok
  );
  for (let i = 0; i < targetImages.length; i += 1) {
    const t = targetImages[i];
    logx("target image[" + i + "]: " + (t.path || t.name || "unknown"));
  }
  return ok;
}

function tapNextAfterAlbum() {
  let nextBtn = textMatches(/下一步\(\d+\)|下一步/).clickable(true).findOne(5000);
  if (!nextBtn) nextBtn = textMatches(/下一步\(\d+\)|下一步/).findOne(2000);
  if (!nextBtn) return false;
  if (!clickFirstClickableAncestor(nextBtn, 6)) clickByCenter(nextBtn);
  logx("tapped album next");
  return true;
}

function tapNextOnImageEdit() {
  const nextBtn = text("下一步").clickable(true).findOne(5000) || text("下一步").findOne(2000);
  if (!nextBtn) return false;
  if (!clickFirstClickableAncestor(nextBtn, 6)) clickByCenter(nextBtn);
  logx("tapped image-edit next");
  return true;
}

function fillTitleAndBody(content) {
  const edits = className("android.widget.EditText").find();
  if (!edits || edits.size() < 2) return false;

  const titleEt = edits.get(0);
  const bodyEt = edits.get(1);
  const titleText = cleanText(content && content.title) || FALLBACK_TITLE_TEXT;
  const bodyText = cleanText(content && content.body) || FALLBACK_BODY_TEXT;

  clickByCenter(titleEt);
  sleep(300);
  setText(titleText);
  sleep(400);

  clickByCenter(bodyEt);
  sleep(300);
  setText(bodyText);
  sleep(500);

  logx("filled title and body, source=" + (content && content.source ? content.source : "unknown"));
  return true;
}

function clickDraftSaveAndConfirm() {
  // 优先底部存草稿，触发确认弹窗更稳定
  let clicked = false;
  const all = text("存草稿").find();
  if (all && all.size() > 0) {
    let target = all.get(0);
    for (let i = 0; i < all.size(); i += 1) {
      const n = all.get(i);
      try {
        if (n.bounds().top > target.bounds().top) target = n;
      } catch (e) {}
    }
    clicked = clickFirstClickableAncestor(target, 6) || clickByCenter(target);
  }
  if (!clicked) {
    const topSave = text("存草稿").clickable(true).findOne(2000);
    if (topSave) clicked = topSave.click();
  }
  if (!clicked) return false;
  sleep(700);

  const confirm = text("确定").clickable(true).findOne(4000) || text("确定").findOne(2000);
  if (!confirm) {
    logx("confirm dialog not found after tap save");
    return false;
  }
  clickFirstClickableAncestor(confirm, 5) || clickByCenter(confirm);
  logx("confirmed save draft dialog");
  return true;
}

function main() {
  const draftContent = loadContentFromSavedNote();
  app.launchPackage(APP_PKG);
  sleep(3000);
  backToHomeFeed(8);

  if (!tapPublishFromHome()) throw new Error("publish entry not found");
  sleepShort(1200);

  if (!openAlbumPicker()) throw new Error("album entry not found");
  sleep(2500);

  if (!selectImagesInAlbum(draftContent)) throw new Error("failed to select target images");

  if (!tapNextAfterAlbum()) throw new Error("album next not found");
  sleep(2200);

  if (!tapNextOnImageEdit()) throw new Error("image edit next not found");
  sleep(2500);

  if (!fillTitleAndBody(draftContent)) throw new Error("title/body edit boxes not found");

  if (!clickDraftSaveAndConfirm()) throw new Error("save draft confirmation flow failed");
  sleep(2500);

  logx("done, currentPackage=" + currentPackage());
  try {
    logx("done, currentActivity=" + currentActivity());
  } catch (e) {}
}

main();
