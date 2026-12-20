"use strict";
importClass(android.provider.MediaStore);
importClass(android.net.Uri);

/**
 * 来源计划: scripts/plans/xhs_save_original_and_body.plan.md
 * 前置条件:
 * 1) 已在小红书笔记详情页（图文）
 * 2) AutoX 无障碍可用
 * 调试建议:
 * adb logcat -s GlobalConsole:D
 */

auto.waitFor();
try {
  runtime.requestPermissions([
    "android.permission.READ_EXTERNAL_STORAGE",
    "android.permission.WRITE_EXTERNAL_STORAGE"
  ]);
} catch (e) {
  log("xhs: requestPermissions failed: " + e);
}

const TOPIC = "xhs_save_original_and_body";
const TS = (function nowTs() {
  const d = new Date();
  const p = (n) => String(n).padStart(2, "0");
  return (
    d.getFullYear() +
    p(d.getMonth() + 1) +
    p(d.getDate()) +
    "_" +
    p(d.getHours()) +
    p(d.getMinutes()) +
    p(d.getSeconds())
  );
})();

const EXPORT_DIR = "/sdcard/脚本/" + TOPIC + "/" + TS;
files.ensureDir(EXPORT_DIR + "/");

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
  arr.forEach((x) => {
    if (!seen[x]) {
      seen[x] = true;
      out.push(x);
    }
  });
  return out;
}

function parseBodyFromScreen() {
  sleep(800);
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
    items.push({ text: t, rid, top, bottom });
  }

  // 先做去重（同文本保留第一次出现）
  const uniqItems = [];
  const seen = {};
  items.forEach((x) => {
    if (!seen[x.text]) {
      seen[x.text] = true;
      uniqItems.push(x);
    }
  });

  // 硬规则:
  // 1) 排除作者昵称节点 nickNameTV
  // 2) 优先在正文区(top>=1600)内提取：最长文本为正文，位于正文上方最近短文本为标题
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
    title,
    body,
    all_texts: uniqueKeepOrder(uniqItems.map((x) => x.text))
  };
}

function getSafeColumn(cursor, colName, getter) {
  try {
    const idx = cursor.getColumnIndex(colName);
    if (idx < 0) return null;
    return getter(idx);
  } catch (e) {
    return null;
  }
}

function listCameraXhsMap() {
  const map = {};
  const appCtx = context;
  const resolver = appCtx.getContentResolver();
  const imageUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
  const projection = [
    MediaStore.Images.Media._ID,
    MediaStore.Images.Media.DATA,
    MediaStore.Images.Media.DISPLAY_NAME,
    MediaStore.Images.Media.SIZE,
    MediaStore.Images.Media.DATE_MODIFIED,
    MediaStore.Images.Media.RELATIVE_PATH
  ];

  let cursor = null;
  try {
    cursor = resolver.query(
      imageUri,
      projection,
      null,
      null,
      MediaStore.Images.Media.DATE_MODIFIED + " DESC"
    );
    if (!cursor) {
      log("xhs: MediaStore query returned null cursor");
      return map;
    }

    while (cursor.moveToNext()) {
      const id = getSafeColumn(cursor, MediaStore.Images.Media._ID, (i) => cursor.getLong(i));
      const name = getSafeColumn(cursor, MediaStore.Images.Media.DISPLAY_NAME, (i) => String(cursor.getString(i) || ""));
      if (!/^Camera_XHS_.*\.(jpg|jpeg|png)$/i.test(name)) continue;

      const path = getSafeColumn(cursor, MediaStore.Images.Media.DATA, (i) => String(cursor.getString(i) || "")) || "";
      const relativePath = getSafeColumn(cursor, MediaStore.Images.Media.RELATIVE_PATH, (i) => String(cursor.getString(i) || "")) || "";
      const size = getSafeColumn(cursor, MediaStore.Images.Media.SIZE, (i) => cursor.getLong(i)) || 0;
      const modifiedSec = getSafeColumn(cursor, MediaStore.Images.Media.DATE_MODIFIED, (i) => cursor.getLong(i)) || 0;
      const contentUri = Uri.withAppendedPath(imageUri, String(id)).toString();

      // 用 contentUri 作为主键，避免同名文件覆盖与重复行
      map[contentUri] = {
        id: id,
        name: name,
        path: path,
        relative_path: relativePath,
        size: Number(size),
        mtime: Number(modifiedSec) * 1000,
        content_uri: contentUri
      };
    }
  } catch (e) {
    log("xhs: MediaStore query error: " + e);
  } finally {
    if (cursor) cursor.close();
  }
  log("xhs: MediaStore Camera_XHS count=" + Object.keys(map).length);
  return map;
}

function diffNewFiles(beforeMap, afterMap) {
  const out = [];
  Object.keys(afterMap).forEach((key) => {
    if (!beforeMap[key]) out.push(afterMap[key]);
  });
  // 某些 ROM 的 MediaStore 可能同一路径出现多个记录，这里按 path 去重
  const byPath = {};
  out.forEach((f) => {
    const k = f.path || f.content_uri || String(f.id);
    if (!byPath[k] || (f.mtime || 0) > (byPath[k].mtime || 0)) {
      byPath[k] = f;
    }
  });
  const deduped = Object.keys(byPath).map((k) => byPath[k]);
  deduped.sort((a, b) => a.mtime - b.mtime);
  return deduped;
}

function clickFirstClickableAncestor(node) {
  let cur = node;
  let hop = 0;
  while (cur && hop < 8) {
    try {
      if (cur.clickable()) {
        const ok = cur.click();
        return { ok: !!ok, hop };
      }
      cur = cur.parent();
      hop += 1;
    } catch (e) {
      break;
    }
  }
  return { ok: false, hop: -1 };
}

function parseTotalFromDesc() {
  const node = descContains("图片,第").findOne(4000);
  if (!node) return 1;
  const d = node.desc() || "";
  const m = d.match(/共(\d+)张/);
  if (!m) return 1;
  const n = parseInt(m[1], 10);
  return Number.isFinite(n) && n > 0 ? n : 1;
}

function saveCurrentImageAndTrackNewFile(index) {
  const imageArea = descContains("图片,第").findOne(3500);
  if (!imageArea) {
    log("xhs: index=" + index + " 未找到图片区域");
    return { index, ok: false, reason: "image_area_not_found", new_files: [] };
  }

  const before = listCameraXhsMap();
  log("xhs: index=" + index + " before_count=" + Object.keys(before).length);
  const b = imageArea.bounds();
  const x = Math.floor((b.left + b.right) / 2);
  const y = Math.floor((b.top + b.bottom) / 2);
  const pressOk = press(x, y, 900);
  log("xhs: index=" + index + " 长按图片中心, ok=" + pressOk + ", at=(" + x + "," + y + ")");
  sleep(1100);

  const saveText = text("保存").findOne(2600) || textContains("保存").findOne(1800);
  if (!saveText) {
    log("xhs: index=" + index + " 未找到保存菜单项");
    return { index, ok: false, reason: "save_menu_not_found", new_files: [] };
  }

  const clicked = clickFirstClickableAncestor(saveText);
  if (!clicked.ok) {
    const sb = saveText.bounds();
    click(Math.floor((sb.left + sb.right) / 2), Math.floor((sb.top + sb.bottom) / 2));
    log("xhs: index=" + index + " 保存菜单祖先点击失败，使用坐标兜底");
  } else {
    log("xhs: index=" + index + " 保存菜单点击成功, ancestor_hop=" + clicked.hop);
  }

  // 轮询等待系统写入相册文件，避免固定延迟导致漏检
  let after = listCameraXhsMap();
  let newFiles = diffNewFiles(before, after);
  const maxPoll = 8;
  for (let i = 0; i < maxPoll && newFiles.length === 0; i += 1) {
    sleep(700);
    after = listCameraXhsMap();
    newFiles = diffNewFiles(before, after);
  }
  log("xhs: index=" + index + " after_count=" + Object.keys(after).length);
  if (newFiles.length === 0) {
    log("xhs: index=" + index + " 未检测到新增 Camera_XHS 文件");
  } else {
    for (let i = 0; i < newFiles.length; i += 1) {
      log("xhs: index=" + index + " 新增文件 -> " + newFiles[i].path);
    }
  }
  return { index, ok: true, reason: "", new_files: newFiles };
}

function swipeToNext() {
  const ok = swipe(900, 950, 180, 950, 260);
  sleep(900);
  return ok;
}

function writeOutputs(out) {
  const jsonPath = EXPORT_DIR + "/result.json";
  const txtPath = EXPORT_DIR + "/result.txt";
  const latestJsonPath = "/sdcard/脚本/" + TOPIC + "/latest_result.json";
  files.write(jsonPath, JSON.stringify(out, null, 2), "utf-8");
  files.write(latestJsonPath, JSON.stringify(out, null, 2), "utf-8");

  const lines = [];
  lines.push("title: " + (out.note.title || ""));
  lines.push("");
  lines.push("body:");
  lines.push(out.note.body || "");
  lines.push("");
  lines.push("saved images:");
  out.save_records.forEach((r) => {
    if (!r.new_files || r.new_files.length === 0) {
      lines.push("- index " + r.index + ": no new Camera_XHS file detected");
      return;
    }
    r.new_files.forEach((f) => lines.push("- index " + r.index + ": " + f.path));
  });
  files.write(txtPath, lines.join("\n") + "\n", "utf-8");
  return { jsonPath, txtPath, latestJsonPath };
}

function run() {
  log("xhs: run start, export dir=" + EXPORT_DIR);

  const note = parseBodyFromScreen();
  log("xhs: title=" + note.title);

  const total = parseTotalFromDesc();
  log("xhs: total images=" + total);

  const saveRecords = [];
  for (let i = 1; i <= total; i += 1) {
    const rec = saveCurrentImageAndTrackNewFile(i);
    saveRecords.push(rec);
    if (i < total) swipeToNext();
  }

  const result = {
    topic: TOPIC,
    ts: new Date().toISOString(),
    export_dir: EXPORT_DIR,
    image_source: "MediaStore.Images.Media",
    note,
    image_total: total,
    save_records: saveRecords
  };
  const output = writeOutputs(result);
  log("xhs: done, json=" + output.jsonPath);
  log("xhs: done, txt=" + output.txtPath);
  log("xhs: done, latest_json=" + output.latestJsonPath);
}

run();
