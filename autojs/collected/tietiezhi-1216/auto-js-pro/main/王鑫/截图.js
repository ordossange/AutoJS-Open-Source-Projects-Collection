if ($images.getScreenCaptureOptions()) {
    console.log("截图权限已获取");
    cap();
    sleep(1000);
  } else {
    if (!requestScreenCapture()) {
      console.log("请求截图权限失败");
      exit();
    } else {
      console.log("已获取到截图权限");
      sleep(3000);
      cap();
    }
  }
  
  function cap() {
    var now = new Date();
    var fileName = java.text.SimpleDateFormat("yyyyMMdd-HHmmss").format(now);
    images.captureScreen(`/sdcard/Pictures/${fileName}.png`);
    // images.stopScreenCapture();
  }
  