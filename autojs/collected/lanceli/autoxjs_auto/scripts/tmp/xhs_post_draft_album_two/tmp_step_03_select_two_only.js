"use strict";

auto.waitFor();
console.show();
log("step03b: ensure in album picker and select two");

app.launchPackage("com.xingin.xhs");
sleep(1800);

let albumEntry = text("从相册选择").clickable(true).findOne(1200);
if (!albumEntry) {
  const publishBtn = desc("发布").clickable(true).findOne(2000);
  if (publishBtn) {
    publishBtn.click();
    sleep(1200);
    albumEntry = text("从相册选择").clickable(true).findOne(2000);
  }
}
if (!albumEntry) {
  log("step03b: album entry not found");
  exit();
}

albumEntry.click();
sleep(2000);

// 按首行前两格中心点选择
click(177, 496);
sleep(500);
click(539, 496);
log("step03b: tapped first two cells");
sleep(1500);
log("step03b: done");
