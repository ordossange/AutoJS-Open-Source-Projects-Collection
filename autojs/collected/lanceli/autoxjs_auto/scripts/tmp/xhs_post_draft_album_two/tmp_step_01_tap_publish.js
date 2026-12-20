"use strict";

auto.waitFor();
console.show();
log("step01: start tap publish");

app.launchPackage("com.xingin.xhs");
sleep(2500);

const publishBtn = desc("发布").className("android.widget.RelativeLayout").clickable(true).findOne(5000);
if (!publishBtn) {
  log("step01: publish button not found");
  exit();
}

publishBtn.click();
log("step01: tapped publish button");
sleep(2500);
log("step01: done");
