var name = "赏金多多(shangjin.jzhc.app)";

var script = files.read(`./${name}.js`);

var isReady = false;

requestScreenCapture();

/* 格式化脚本导入模块 */
script.replace(
  `var tools = require("../modules/tools")`,
  `var tools = require("./tools");`
);

/* 开启新的脚本引擎执行脚本 */
var engine = engines.execScript(name, script, {
  path: files.cwd().replace("main", "modules/"),
});

$events.broadcast.on("click", function () {
  console.log("重置监听引擎");
  isReady = false;
});

$events.broadcast.on("clickListenerReady", function () {
  console.log("监听引擎已准备好");
  isReady = true;
});

/* 创建事件监听子脚本引擎请求点击获取截图权限 */
$events.broadcast.on("requestScreenCapture", function () {
  toastLog("正在请求截图权限");

  let ocr = $ocr.create();

  while (true) {
    sleep(2000);
    if (!isReady) return;
    let img = captureScreen();
    let item = ocr
      .detect(img, { region: [0, 0, device.width, device.height] })
      .find((res) => ["立即开始", "允许"].includes(res.text));
    img.recycle();
    if (item) {
      console.log(item);
      $events.broadcast.emit("click", {
        x: ~~item.bounds.centerX(),
        y: ~~item.bounds.centerY(),
      });
      break;
    }
  }

  ocr.release();
});

setInterval(() => {}, 1000);
