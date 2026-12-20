"use strict";

auto.waitFor();

const EXPORT_DIR = "/sdcard/脚本/xhs_export_tmp";
files.ensureDir(EXPORT_DIR + "/");

function cleanText(s) {
  return (s || "").replace(/\s+/g, " ").trim();
}

function shouldKeepText(t) {
  if (!t) return false;
  const deny = [
    "说点什么...",
    "点赞",
    "收藏",
    "评论",
    "关注",
    "第",
    "共"
  ];
  if (t.length <= 1) return false;
  return !deny.some((x) => t === x || t.startsWith(x));
}

function run() {
  sleep(800);
  const nodes = className("android.widget.TextView").find();
  const arr = [];
  for (let i = 0; i < nodes.size(); i += 1) {
    const n = nodes.get(i);
    const t = cleanText(n.text());
    if (shouldKeepText(t)) arr.push(t);
  }

  // 去重并保持顺序
  const uniq = [];
  const seen = {};
  arr.forEach((t) => {
    if (!seen[t]) {
      seen[t] = true;
      uniq.push(t);
    }
  });

  const out = {
    ts: new Date().toISOString(),
    title: uniq[0] || "",
    body: uniq.slice(1).join("\n"),
    all_texts: uniq
  };

  const jsonPath = EXPORT_DIR + "/body_step01.json";
  const txtPath = EXPORT_DIR + "/body_step01.txt";
  files.write(jsonPath, JSON.stringify(out, null, 2), "utf-8");
  files.write(txtPath, [out.title, out.body].filter(Boolean).join("\n\n"), "utf-8");

  log("tmp step01: exported -> " + jsonPath);
  log("tmp step01: exported -> " + txtPath);
  log("tmp step01: title=" + out.title);
}

run();
