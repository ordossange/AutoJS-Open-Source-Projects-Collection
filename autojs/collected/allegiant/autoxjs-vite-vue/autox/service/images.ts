export default {
  requestCaptureshot() {
    threads.start(function () {
      if (!images.requestScreenCapture()) {
        toast("请求截图失败");
        exit();
      }
    });
  },

  captureScreen() {
    threads.start(function () {
      console.log("等待截图权限");
      toast("开始截图111");
      let image: Image = images.captureScreen();
      image.getWidth();
      let stat = new Date();
      console.log("开始OCR识别");
      console.log("图片宽度：" + image.getWidth() + "px");
      console.log("图片高度：" + image.getHeight() + "px");
      let result = gmlkit.ocr(image, "zh");
      //let result = paddle.ocr(image);
      console.log(
        "OCR识别耗时：" + (new Date().getTime() - stat.getTime()) + "ms"
      );
      console.log(JSON.stringify(result));
      image.recycle();
    });
  },
};
