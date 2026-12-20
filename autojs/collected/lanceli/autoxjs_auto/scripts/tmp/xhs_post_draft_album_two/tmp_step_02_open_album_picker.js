"use strict";

auto.waitFor();
console.show();
log("step02: start open album picker");

const albumEntry = text("从相册选择").clickable(true).findOne(5000);
if (!albumEntry) {
  log("step02: album entry not found");
  exit();
}

albumEntry.click();
log("step02: tapped 从相册选择");
sleep(3000);
log("step02: done");
