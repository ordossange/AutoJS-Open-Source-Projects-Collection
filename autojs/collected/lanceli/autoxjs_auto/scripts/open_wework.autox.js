"use strict";

toast("AutoX.js: 准备拉起企业微信");
const ok = app.launchPackage("com.tencent.wework");
if (!ok) {
  toast("未能拉起企业微信，请检查是否已安装");
  log("launch failed: com.tencent.wework");
} else {
  log("launch success: com.tencent.wework");
}
