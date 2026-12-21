/* *********************************配置项********************************* */
// let scripts = ["HID示例2", "HID示例1"];
// let path = `示例代码`
// var scripts = ["辣椒极速版(com.yaojiu.lajiao)"];
// var path = `张虎`
// var scripts = ["HID示例2"];
// var path = `示例代码`
// var path = `周甫天`
// var scripts = [
  // "河马剧场(com.dz.hmjc)",
  // "猜猜大赢家(com.mcxx.guesswinner)",
  // "赏金多多(shangjin.jzhc.app)",
  // "猿猜成语(com.guess.yuan)",
  // "成语闯关王(com.whshqxwl.cycgw)",
  // "极豆视频(com.zebra.jdsp.cn)",
  // "喜番免费短剧(com.kwai.theater)",
  // "抖音极速版(com.ss.android.ugc.aweme.lite)"
  // "抖音火山版(com.ss.android.ugc.live)"
  // "红果免费短剧(com.phoenix.read)",
  // "答题连连赚(com.gxdmd.dtllz)",
  // "终极答题王(com.gxdmd.zjdtw)",
  // "金牌猜歌王(com.jpcgw.yf)",
  // "今日头条(com.ss.android.article.news)",
// ];
// var path = `王鑫`
// var scripts = [
// "猜猜大赢家(com.mcxx.guesswinner)",
// "赏金多多(shangjin.jzhc.app)",
// "猿猜成语(com.guess.yuan)",
// "河马剧场(com.dz.hmjc)",
// "红果免费短剧(com.phoenix.read)",
// "成语闯关王(com.whshqxwl.cycgw)",
// "极豆视频(com.zebra.jdsp.cn)",
// "喜番免费短剧(com.kwai.theater)"
// ];
// var path = `王鑫`
// var scripts = [
//   // "每日红包(com.smile.dayvideo)",
//   // "答题赚钱王(com.aqyhkj.dtzqw)",
//   // "猜歌趣赚钱(com.maobei.funsong)",
//   // "成语赚钱记(com.aqkykj.cyzqj)",
//   // "答成语赚钱(com.aqyhkj.dcyzq)",
//   // "草莓短剧(com.cmeivideo.cpa)",
//   // "趣猜歌赚钱(com.aqyhkj.qcgzq)",
//   // "快领红包短视频(com.kling.hbao)",
//   // "每日红包短视频(com.xy.intact)",
//   "快手极速版(com.kuaishou.nebula)"
// ];

/* *********************************配置项********************************* */
var scripts = [
// "动感球球(com.qiugan.android.gdqqv8)",
// "乐看尽享(com.xfyl.lkjx.plus)"
    // "番茄免费小说(com.dragon.read)"
    "番茄畅听(com.xs.fm)"
// "test",
];
var path = "王彪雄";
// var script = files.read(path);

/* 获取截图权限 */
requestScreenCapture(false);

sleep(1000)

var Hid = require("./core/Hid/index")
let Yolo = require("./core/Yolo/index")
let hid


try {
  hid = new Hid()
} catch (e) {
  console.error(e)
  toastLog("HID 初始化失败，豆豆拔钉子启动失败！")
  exit()
}

let yolo = new Yolo([
  { model: "2", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 960 } },
  // { model: "trash", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 680 }, className: ["trash"] },
  // { model: "hand", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 960 }, className: ["hand"] },
  // { model: "finger", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 680 }, className: ["手指"], },
])


/* 确保开启悬浮窗权限 */
if (!floaty.checkPermission()) {
  toast("请授予悬浮窗权限");
  floaty.requestPermission();
  exit()
}

/* 创建悬浮窗保证前台调度 */
floaty.rawWindow(
  <frame gravity="left|top">
    <text id="versionText" text="---豆豆拔钉子---"
      textSize="3sp"
      textColor="#ffffff"
    />
  </frame>
);

/* 洗牌算法 */
const shuffle = (array) => {
  for (let i = array.length - 1; i > 0; i--) {
    var j = Math.floor(random() * (i + 1));
    [array[i], array[j]] = [array[j], array[i]];
  }
  return array;
}

var paths = shuffle(scripts).map(name => `./${path}/${name}.js`);

/* 创建本地存储 */
var storage = storages.create("doudoubadingzi");
storage.put("finished", [])
storage.put("logs", [])
storage.put("currentScript", { id: 0 })

storage.remove("startTimes")
var startTimes = storage.get("startTimes", {});
if (!startTimes[storage.get("currentScript").id]) {
  startTimes[storage.get("currentScript").id] = Date.now();
  storage.put("startTimes", startTimes);
}
console.log(`当前脚本运行时长记录如下\n${JSON.stringify(startTimes)}`);

/* 动态加载模块 */
const loadModuleOnce = (path) => {
  let code = $files.read(path)

  let module = { exports: {} };
  new Function("module", "exports", code.replace('../modules', './modules'))(module, module.exports);
  return module.exports;
}

const renderCloseBtn = () => {
  let float = floaty.rawWindow(
    <frame gravity="left|center" bg="#00000000">
      <button
        id="closeBtn"
        w="15"
        h="15"
        text=""
        style="Widget.AppCompat.Button.Borderless"
        background="#88FF0000"
      />
    </frame>
  );

  // 设置为不可移动、可点击
  float.setTouchable(true);

  // 设置初始位置：左侧中间偏一点（避免和屏幕左边缘重合）
  float.setPosition(0, device.height * (3 / 4));

  // 设置圆形样式（用 Java 接口）
  let radius = 50;
  let drawable = new android.graphics.drawable.GradientDrawable();
  drawable.setColor(android.graphics.Color.parseColor("#88FF0000")); // 半透明红色
  drawable.setCornerRadius(radius);
  ui.run(() => {
    float.closeBtn.setBackgroundDrawable(drawable);
  });

  // 点击关闭所有脚本
  float.closeBtn.setOnClickListener(() => {
    toast("正在关闭所有脚本...");
    engines.all().forEach(engine => {
      if (engine !== engines.myEngine()) {
        engine.forceStop();
      }
    });
    engines.myEngine().forceStop(); // 最后关闭自己
  });
}

renderCloseBtn()

for (let path of paths) {
  try {
    loadModuleOnce(path)(hid, yolo)
  } catch (e) {
    console.error(path, e, e.stack)
  }
}
