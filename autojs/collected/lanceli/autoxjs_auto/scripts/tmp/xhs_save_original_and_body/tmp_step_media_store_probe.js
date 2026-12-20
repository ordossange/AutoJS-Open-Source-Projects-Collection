"use strict";

importClass(android.provider.MediaStore);
importClass(android.net.Uri);

function getSafe(cursor, colName, getter) {
  try {
    const idx = cursor.getColumnIndex(colName);
    if (idx < 0) return null;
    return getter(idx);
  } catch (e) {
    return null;
  }
}

function run() {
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
  const rows = [];
  try {
    cursor = resolver.query(
      imageUri,
      projection,
      null,
      null,
      MediaStore.Images.Media.DATE_MODIFIED + " DESC"
    );
    if (!cursor) {
      log("probe: resolver.query returned null cursor");
      return;
    }

    while (cursor.moveToNext()) {
      const id = getSafe(cursor, MediaStore.Images.Media._ID, (i) => cursor.getLong(i));
      const name = getSafe(cursor, MediaStore.Images.Media.DISPLAY_NAME, (i) => String(cursor.getString(i) || ""));
      const path = getSafe(cursor, MediaStore.Images.Media.DATA, (i) => String(cursor.getString(i) || ""));
      const relativePath = getSafe(cursor, MediaStore.Images.Media.RELATIVE_PATH, (i) => String(cursor.getString(i) || ""));
      const size = getSafe(cursor, MediaStore.Images.Media.SIZE, (i) => cursor.getLong(i)) || 0;
      const modifiedSec = getSafe(cursor, MediaStore.Images.Media.DATE_MODIFIED, (i) => cursor.getLong(i)) || 0;
      const contentUri = Uri.withAppendedPath(imageUri, String(id)).toString();

      rows.push({
        id: id,
        name: name,
        path: path,
        relative_path: relativePath,
        size: size,
        date_modified_sec: modifiedSec,
        content_uri: contentUri
      });
    }
  } finally {
    if (cursor) cursor.close();
  }

  log("probe: total images from MediaStore = " + rows.length);
  const xhs = rows.filter((x) => /^Camera_XHS_/i.test(x.name || ""));
  log("probe: Camera_XHS count = " + xhs.length);

  const top = xhs.slice(0, 10);
  for (let i = 0; i < top.length; i += 1) {
    const r = top[i];
    log(
      "probe[" + (i + 1) + "] name=" + r.name +
      " | path=" + r.path +
      " | relative=" + r.relative_path +
      " | size=" + r.size +
      " | uri=" + r.content_uri
    );
  }

  const exportDir = "/sdcard/脚本/xhs_export_tmp";
  files.ensureDir(exportDir + "/");
  const outPath = exportDir + "/media_store_probe.json";
  files.write(outPath, JSON.stringify({ total: rows.length, xhs_count: xhs.length, xhs_top10: top }, null, 2), "utf-8");
  log("probe: exported -> " + outPath);
}

run();
