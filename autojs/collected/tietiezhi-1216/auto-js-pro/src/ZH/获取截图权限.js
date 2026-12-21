threads.start(function () {
  const timeout = 15000;
  const startTime = new Date().getTime();
  while (new Date().getTime() - startTime < timeout) {
    var Template = ["允许", "立即", "开始"];
    for (let i = 0; i < Template.length; i++) {
      let allowBtn = textContains(Template[i]).clickable().findOne(500);
      if (allowBtn) {
        sleep(1000);
        console.log("找到权限弹窗，点击允许");
        allowBtn.click();
        return true;
      }
    }
  }
  console.log("未找到权限弹窗或超时");
  return false;
});

if (images.getScreenCaptureOptions()) {
  console.log("截图权限已获取");
  //执行----------------------------
} else {
  if (!requestScreenCapture()) {
    console.log("请求截图权限失败");
    exit();
  } else {
    console.log("已获取到截图权限");
    sleep(3000);
    //执行----------------------------
  }
}
