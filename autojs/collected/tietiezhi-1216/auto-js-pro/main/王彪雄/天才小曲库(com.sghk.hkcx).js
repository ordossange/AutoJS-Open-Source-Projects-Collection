/* ********************************************************************************************** */
/* 脚本管理后台配置 */
// @configuration_start
[
  {
    "label": "脚本持续时长",
    "type": "number",
    "key": "duration",
    "placeholder": "请输入脚本持续时长（单位：分钟）",
    "default": 60
  }
]
// @configuration_end
const { WangYou } = require("../modules/dev/wbxEx");
const { utils, storage, root } = WangYou.tools;

/* 必须：初始化创建存储系统 */
const SCRIPT_NAME = "天才小曲库"; // 脚本名称
const APP_LABEL = "天才小曲库"; // 执行的app名称
const APP_PACKAGE_NAME = "com.sghk.hkcx"; // 执行的app包名
const CURRENT_SCRIPT = storage.get("currentScript") || {};
const START_TIME = Date.now();
const config = storage.get("config", {});
const runtimes = storage.get("runtimes", {});
const duration = ~~(
  (config.duration || 60) -
  (runtimes[CURRENT_SCRIPT.id] || 0) / 1000 / 60
);
const DURATION_TIME = 1000 * 60 * duration;
const adExactActivities = [
  //番茄畅听
  "com.sghk.hkcx/com.bytedance.sdk.openadsdk.stub.activity.Stub_Standard_Portrait_Activity",
];
const wangyou = new WangYou({
  APP_PACKAGE_NAME,
  DURATION_TIME,
  CURRENT_SCRIPT,
  START_TIME,
  duration,
  adExactActivities,
});

const popUp = {
  MainBulletFrame: [
    {
      word: "立即翻倍",
      region: [0, 0, device.width, device.height],
      enabled: true,
      isExact: true,
      count: 1000,
    },
    {
      word: "收下分红",
      region: [0, 0, device.width, device.height],
      enabled: true,
      isExact: true,
      count: 1000,
    },
    {
      word: "换你了",
      region: [0, 0, device.width, device.height],
      enabled: true,
      isExact: true,
      count: 1000,
    },
    {
      word: "点击查看详情",
      region: [0, 0, device.width, device.height],
      enabled: true,
      isExact: true,
      count: 1000,
    },
    {
      word: "立即挑战",
      region: [0, 0, device.width, device.height],
      enabled: true,
      isExact: true,
      count: 1000,
    },
    {
      word: "去提现",
      region: [0, 0, device.width, device.height],
      enabled: true,
      isExact: false,
      count: 1000,
    },
    {
      word: "确认加入",
      region: [0, 0, device.width, device.height],
      enabled: true,
      isExact: true,
      count: 1000,
    },
    {
      word: "立即加入",
      region: [0, 0, device.width, device.height],
      enabled: true,
      isExact: true,
      count: 1000,
    },

    {
      word: "转入微",
      region: [0, 0, device.width, device.height],
      enabled: true,
      isExact: false,
      count: 1000,
    },
    {
      word: "允许",
      region: [0, 0, device.width, device.height],
      enabled: true,
      isExact: true,
      count: 1000,
    },
    {
      word: "同意并继续",
      region: [0, 0, device.width, device.height],
      enabled: true,
      isExact: true,
      count: 1000,
    },
    {
      word: "微信登录",
      region: [0, 0, device.width, device.height],
      enabled: true,
      isExact: true,
      count: 1000,
    },
    {
      word: "签到",
      region: [0, 0, device.width, device.height],
      enabled: true,
      isExact: true,
      count: 2,
    },
    {
      word: "立即签到",
      region: [0, 0, device.width, device.height],
      enabled: true,
      isExact: true,
      count: 3,
    },
    {
      word: "看视频最高领",
      region: [0, 0, device.width, device.height],
      enabled: true,
      isExact: false,
      count: 1000,
    },
    {
      word: "開",
      region: [0, 0, device.width, device.height],
      enabled: true,
      count: 1000,
    },
    {
      word: "允许",
      region: [0, 0, device.width, device.height],
      enabled: true,
      isExact: false,
      count: 1000,
    },
    {
      word: "以后在说",
      region: [0, 0, device.width, device.height],
      enabled: true,
      isExact: true,
      count: 1000,
    },

    {
      word: "开心收下",
      region: [0, 0, device.width, device.height],
      enabled: true,
      count: 1000,
    },
    {
      word: "取消",
      region: [0, 0, device.width, device.height],
      enabled: true,
      count: 1000,
    },
    {
      word: "跳过",
      region: [0, 0, device.width, device.height],
      enabled: true,
      isExact: true,
      count: 1000,
    },
    {
      word: "未开启",
      region: [0, 0, device.width, device.height],
      enabled: true,
      isExact: false,
      count: 1000,
    },
  ],
};

let matchCounts = {};
// 清空后台时间记录
let resetRuntimeData = 0;
let currentScreen; // 当前屏幕
let notLog = false;
let cycleIndex = 0;

const homePage = (ocr, yolo) => {
  if (isHomePage(ocr, yolo)) {
    if (MainBulletFrame(ocr, yolo)) {
      wangyou.log("处理成功弹框");
      return false;
    } else if (yolo) {
      wangyou.log("点击X和<");
      wangyou.click(yolo.x, yolo.y);
      return false;
    } else if (DURATION_TIME - (Date.now() - START_TIME) < 5 * 60 * 1000) {
      let result = wangyou.findWordInRegion(
        "提现",
        ocr,
        0,
        0,
        device.width / 2,
        device.height * 0.1
      );
      if (result) {
        console.log(`点击提现`);
        wangyou.click(result.x, result.y);
        return true;
      }
      return false;
    } else if (TurnedOn(ocr, yolo)) {
      wangyou.log(`自动听歌`);
      return true;
    } else {
      wangyou.log("点击");
      wangyou.click(device.width * random(0.3, 0.6), device.height * 0.7);
      sleep(1000);
      return true;
    }
  } else {
    if (MainBulletFrame(ocr, yolo)) {
      wangyou.log("处理成功弹框");
      return false;
    } else if (yolo) {
      wangyou.log("点击X和<");
      wangyou.click(yolo.x, yolo.y);
      return false;
    } else {
      wangyou.log(`返回`);
      wangyou.back();
      return false;
    }
  }
};
//已开启
const TurnedOn = (ocr, yolo) => {
  let result = wangyou.findWordInRegion(
    "开启中",
    ocr,
    0,
    device.height / 2,
    device.width,
    device.height
  );
  return !!result;
};

const isHomePage = (ocr, yolo) => {
  let result = wangyou.checkTextsInArea(
    [
      {
        text: "提现",
        region: [0, 0, device.width, device.height],
      },
      { text: "元", region: [0, 0, device.width, device.height] },
    ],
    ocr,
    false
  );
  if (result.success) {
    wangyou.log("当前在主页面");
    return true;
  } else {
    wangyou.log("当前不在主页面");
    return false;
  }
};

//主弹窗
const MainBulletFrame = (ocr, yolo) => {
  let results = wangyou.detectWordsWithRegion(
    popUp.MainBulletFrame,
    ocr,
    matchCounts
  );
  if (results.every((r) => r === null)) {
    return false;
  }
  for (let res of results) {
    if (res) {
      if (res.word === "开心手下") {
        let result = wangyou.findWordInRegion(
          /\d+(?:\.\d+)?元/,
          ocr,
          device.width * 0.15,
          device.height * 0.3,
          device.width * 0.8,
          device.height * 0.6
        );
        if (result) {
          let m = result.match(/(\d+(?:\.\d+)?)元/);
          if (m) {
            console.log(`提现: ${m[1]} 元`);
            utils.submitEarnings(m[1]);
            utils.submitScreenshots(currentScreen, "提现");
          } else {
            console.warn("未找到金额格式");
          }
        }
      }
      wangyou.log(`点击弹窗: ${res.word}`);
      wangyou.click(res.x, res.y);
      if (res.word === "微信登录") {
        sleep(7000);
        wangyou.click(device.width * 0.5, device.height * 0.75);
        sleep(5000);
        wangyou.click(device.width * 0.7, device.height * 0.6);
      }

      return true;
    }
  }

  return false;
};

const main = () => {
  wangyou.log(`【${APP_LABEL}】开始执行`);
  root.switchFullScreen(true);
  sleep(2000);
  wangyou.launchPackage(2000);
  sleep(500);
  wangyou.弹出打开权限();
  resetRuntimeData = 1800 * 1000 + Date.now();
  while (true) {
    for (cycleIndex = 0; cycleIndex <= 10; cycleIndex++) {
      if (resetRuntimeData < Date.now()) {
        wangyou.log("清空后台保证APP流畅度");
        wangyou.exitApp();
        sleep(2000);
        wangyou.launchPackage(2000);
        sleep(2000);
        resetRuntimeData = 1800 * 1000 + Date.now();
      }
      let 脚本运行条件 = wangyou.checkExitConditions();
      if (脚本运行条件 === "时间到") {
        wangyou.log("运行时间到,去提现");
        wangyou.exitApp();
        sleep(2000);
        return;
      } else if (脚本运行条件 === "配置更新") {
        wangyou.exitApp();
        sleep(2000);

        return;
      } else if (notLog) {
        wangyou.exitApp();
        sleep(2000);
        return;
      }
      if (root.isInAdPage(null, adExactActivities)) {
        sleep(1000);
        wangyou.log("当前在广告界面,等待广告结束");
        adHandle();
      }
      root.installApkFile(APP_PACKAGE_NAME);
      currentScreen = captureScreen();
      let yolo = wangyou.yolofindOne("2", ["X"], null, null, currentScreen);
      let ocr = wangyou.ppocr(null, currentScreen);
      if (root.isInApp(APP_PACKAGE_NAME)) {
        // 首页
        if (homePage(ocr, yolo)) {
          cycleIndex = 0;
        }
      } else {
        wangyou.log("当前未在指定APP界面,打开APP");
        sleep(500);
        wangyou.exitApp();
        sleep(2000);
        wangyou.launchPackage(8000);
        sleep(7000);
      }
      sleep(500);
    }
    if (cycleIndex === 10) {
      wangyou.log("指定时间内未找到主界面退出重新进入");
      cycleIndex = 0;
      wangyou.exitApp();
      sleep(1000);
    }
  }
};

const test = function () {
  let ocr = wangyou.ppocr();
  console.log(ocr);
};

let 广告循环次数;
//广告模块
////////////////////////////////////////////////(注意:识别是都在广告页面根据当前app修改)
const adHandle = () => {
  var 广告模块识别结果;
  var 广告模块yoloX识别结果;
  // 屏幕截图对象 - 复用以减少截图次数
  var currentScreen;
  let start = Date.now();
  for (广告循环次数 = 0; 广告循环次数 < 20; 广告循环次数++) {
    let 脚本运行条件 = wangyou.checkExitConditions();
    if (脚本运行条件 == "时间到") {
      return;
    } else if (脚本运行条件 == "配置更新") {
      return;
    }
    if (root.isInApp(APP_PACKAGE_NAME)) {
      wangyou.log("进入广告模块正在处理");

      // 只截图一次，用于多次识别
      currentScreen = captureScreen();
      if (start - Date.now() > 3 * 60 * 1000) {
        wangyou.log("广告过不去");
        utils.submitScreenshots(currentScreen, "广告过不去");
        wangyou.exitApp();
        sleep(2000);
        wangyou.launchPackage(2000);
        sleep(7000);
      }
      root.installApkFile(APP_PACKAGE_NAME);
      广告模块yoloX识别结果 = wangyou.yoloX(currentScreen);
      sleep(100);
      广告模块识别结果 = wangyou.ppocr(null, currentScreen);
      //广告授权流程
      let 广告授权 = wangyou.checkTextsInArea(
        [
          {
            text: "权限申请",
            region: [0, device.height * 0.3, device.width, device.height * 0.5],
          },
          {
            text: "拒绝",
            region: [0, device.height * 0.3, device.width, device.height * 0.7],
          },
          {
            text: "同意去开启",
            region: [0, device.height * 0.3, device.width, device.height * 0.7],
          },
        ],
        广告模块识别结果
      );
      if (广告授权.success) {
        wangyou.log("关闭个性化广告权限");
        let 拒绝按钮位置 = 广告授权.region.find((item) =>
          item.text.includes("拒绝")
        ).center;
        wangyou.click(拒绝按钮位置[0], 拒绝按钮位置[1]);
        sleep(1000);
      } else {
        //判断是否还处在广告内,根据当前app修改
        // var 判断是否在主界面 = checkTextsInArea([{ text: "首页", region: [0, device.height * 0.8, device.width, device.height], }, { text: "热门", region: [0, device.height * 0.8, device.width, device.height], }, { text: "发现", region: [0, device.height * 0.8, device.width, device.height], }, { text: "我的", region: [0, device.height * 0.8, device.width, device.height] }], 广告模块识别结果);
        // var 判断是否在任务界面 = findWordInRegion("开宝箱得金币", 广告模块识别结果, 0, device.height * 0.8, device.width, device.height);
        // var 判断是否在任务界面倒计时 = checkTextsInArea([{ text: "时", region: [0, device.height * 0.8, device.width, device.height] }, { text: "分", region: [0, device.height * 0.8, device.width, device.height] }, { text: "秒", region: [0, device.height * 0.8, device.width, device.height] }], 广告模块识别结果);
        // var 判断是否在提现界面 = checkTextsInArea([{ text: "微信", region: [0, device.height * 0.3, device.width, device.height] }, { text: "立即提现", region: [0, device.height * 0.5, device.width, device.height] }], 广告模块识别结果);
        //判断是否还处在广告内,根据当前app修改
        if (!root.isInAdPage(null, adExactActivities)) {
          wangyou.log("广告模块调用结束");
          sleep(500);
          return;
        } else {
          if (下载弹窗(广告模块识别结果, 广告模块yoloX识别结果)) {
            sleep(500);
          } else if (
            再看一个获取更多奖励(广告模块识别结果, 广告模块yoloX识别结果)
          ) {
            sleep(500);
          } else if (领取奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
            sleep(500);
          } else if (我要直接拿奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
            sleep(500);
          } else if (抓住奖励机会(广告模块识别结果, 广告模块yoloX识别结果)) {
            sleep(500);
          } else if (确认(广告模块识别结果, 广告模块yoloX识别结果)) {
            sleep(500);
          } else if (放弃福利(广告模块识别结果, 广告模块yoloX识别结果)) {
            sleep(500);
          } else if (打开APP(广告模块识别结果, 广告模块yoloX识别结果)) {
            sleep(500);
          } else if (去领取奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
            sleep(500);
          } else if (继续观看(广告模块识别结果, 广告模块yoloX识别结果)) {
            sleep(500);
          } else if (
            再看一个继续领取(广告模块识别结果, 广告模块yoloX识别结果)
          ) {
            sleep(500);
          } else if (返回继续体验(广告模块识别结果, 广告模块yoloX识别结果)) {
            sleep(500);
          } else if (进入微信程序(广告模块识别结果, 广告模块yoloX识别结果)) {
            sleep(500);
          } else if (去下载拿奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
            sleep(500);
          } else if (查看广告详情(广告模块识别结果, 广告模块yoloX识别结果)) {
            sleep(500);
          } else if (立即前往(广告模块识别结果, 广告模块yoloX识别结果)) {
            sleep(500);
          } else if (允许(广告模块识别结果, 广告模块yoloX识别结果)) {
            sleep(500);
          } else if (留下看看(广告模块识别结果, 广告模块yoloX识别结果)) {
            sleep(500);
          } else if (残忍离开(广告模块识别结果, 广告模块yoloX识别结果)) {
            sleep(500);
          } else if (
            去看下载领取奖励(广告模块识别结果, 广告模块yoloX识别结果)
          ) {
            sleep(500);
          } else if (正在逛街(广告模块识别结果, 广告模块yoloX识别结果)) {
            sleep(500);
          } else {
            广告退出(广告模块识别结果, 广告模块yoloX识别结果);
          }
          sleep(500);
        }
      }
    } else {
      wangyou.log("当前广告未在指定APP界面内,切换回APP");
      sleep(500);
      wangyou.launchPackage(5);
      sleep(500);
    }
  }
  wangyou.log("广告模块循环结束");
};
const 允许 = (inputton, yoloinputton) => {
  var 允许 = wangyou.findWordInRegion(
    "允许",
    inputton,
    0,
    device.height * 0.7,
    device.width,
    device.height,
    true
  );
  if (允许) {
    wangyou.click(允许.x, 允许.y);
    sleep(500);
    wangyou.log("点击允许");
    return true;
  }
};
const 确认 = (inputton, yoloinputton) => {
  var 确认 = wangyou.findWordInRegion(
    "确认",
    inputton,
    0,
    device.height * 0.3,
    device.width,
    device.height * 0.7,
    true
  );
  if (确认) {
    wangyou.click(确认.x, 确认.y);
    sleep(500);
    wangyou.log("点击确认");
    return true;
  }
};
const 下载弹窗 = (inputton, yoloinputton) => {
  var 下载弹窗页面 = wangyou.checkTextsInArea(
    [
      {
        text: "出于安全考虑",
        region: [0, device.height * 0.4, device.width, device.height * 0.6],
      },
      {
        text: "取消",
        region: [0, device.height * 0.4, device.width, device.height * 0.6],
      },
    ],
    inputton
  );
  if (下载弹窗页面.success) {
    wangyou.log("出现安装弹窗");
    var 下载弹窗按钮 = 下载弹窗页面.region.find((item) =>
      item.text.includes("取消")
    ).center;
    wangyou.click(下载弹窗按钮[0], 下载弹窗按钮[1]);
    sleep(500);
    return true;
  }
};
const 再看一个获取更多奖励 = (inputton, yoloinputton) => {
  var 再看一个获取更多奖励按钮 = wangyou.findWordInRegion(
    "再看一个获取更多奖励",
    inputton,
    0,
    device.height * 0.5,
    device.width,
    device.height * 0.9
  );
  if (再看一个获取更多奖励按钮) {
    wangyou.click(再看一个获取更多奖励按钮.x, 再看一个获取更多奖励按钮.y);
    sleep(500);
    wangyou.log("再看一个获取更多奖励");
    return true;
  }
};

const 领取奖励 = (inputton, yoloinputton) => {
  // 查找 "领取奖励" 和 "坚持退出"
  var 领取奖励 = wangyou.findWordInRegion(
    "领取奖励",
    inputton,
    0,
    device.height * 0.5,
    device.width,
    device.height * 0.9
  );
  var 坚持退出 = wangyou.findWordInRegion(
    "坚持退出",
    inputton,
    0,
    device.height * 0.5,
    device.width,
    device.height * 0.9
  );

  // 查找符合 "最高...金币" 的文本
  var 金币 = wangyou.findWordInRegion(
    /\d+/,
    inputton,
    0,
    device.height * 0.4,
    device.width,
    device.height * 0.6
  );

  // 如果找到了金币，并且金币.text 是有效数字
  const 金币数量 = 金币 && !isNaN(金币.text) ? parseInt(金币.text) : 0;

  // 判断是否满足条件（金币大于等于1000）
  if (领取奖励 && 金币数量 >= 1000) {
    wangyou.log(`金币:${金币数量}，即将领取奖励`);
    wangyou.click(领取奖励.x, 领取奖励.y); // 点击领取奖励按钮
    sleep(500);
    wangyou.log("领取奖励成功");
    return true;
  } else if (坚持退出 && 领取奖励) {
    // 如果没找到领取奖励，或者金币数不大于1000，点击坚持退出按钮
    wangyou.log("未满足金币条件，点击坚持退出");
    wangyou.click(坚持退出.x, 坚持退出.y);
    sleep(500);
    return true;
  }

  // 如果都不满足条件，返回 false
  return false;
};

const 我要直接拿奖励 = (inputton, yoloinputton) => {
  var 我要直接拿奖励按钮 = wangyou.findWordInRegion(
    "我要直接",
    inputton,
    0,
    device.height * 0.5,
    device.width,
    device.height * 0.8
  );
  if (我要直接拿奖励按钮) {
    if (yoloinputton) {
      let 判断X位置 = wangyou.过滤yolo(
        "X",
        yoloinputton,
        我要直接拿奖励按钮.x - 241,
        我要直接拿奖励按钮.y + 400,
        我要直接拿奖励按钮.x,
        我要直接拿奖励按钮.y + 500
      );
      if (判断X位置) {
        wangyou.log("关闭直接拿奖励");
        wangyou.click(判断X位置.x, 判断X位置.y);
        广告循环次数 = 0;
        return true;
      }
    }
    var 检测时间 = wangyou.findWordInRegion(
      "自动放弃",
      inputton,
      我要直接拿奖励按钮.x - 241,
      我要直接拿奖励按钮.y,
      我要直接拿奖励按钮.x + 400,
      我要直接拿奖励按钮.y + 300
    );
    if (检测时间) {
      if (检测时间.text.match(/\d+/g)) {
        sleep(检测时间.text.match(/\d+/g)[0] * 1000 + 5000);
        广告循环次数 = 0;
        return true;
      } else {
        广告循环次数 = 0;
        return true;
      }
    } else {
      let 右上角跳过 = 跳过(inputton, yoloinputton);
      if (右上角跳过) {
        let 离开时间 = 读秒(
          inputton,
          0,
          右上角跳过.y - 40,
          device.width,
          右上角跳过.y + 40
        );
        if (离开时间) {
          wangyou.log("我要直接拿奖励");
          wangyou.click(我要直接拿奖励按钮.x, 我要直接拿奖励按钮.y);
          广告循环次数 = 0;
          sleep(3000);
          关闭快应用广告(离开时间 * 1000 + 2000);
          return true;
        } else {
          wangyou.log("我要直接拿奖励");
          wangyou.click(我要直接拿奖励按钮.x, 我要直接拿奖励按钮.y);
          广告循环次数 = 0;
          sleep(3000);
          关闭快应用广告(5000);
          return true;
        }
      } else {
        wangyou.log("我要直接拿奖励");
        wangyou.click(我要直接拿奖励按钮.x, 我要直接拿奖励按钮.y);
        广告循环次数 = 0;
        sleep(3000);
        关闭快应用广告(5000);
        return true;
      }
    }
  }
  return null;
};

const 跳过最左边是否有数字 = (inputton, yoloinputton) => {
  let 判断跳过的坐标 = wangyou.findWordInRegion(
    "跳过",
    inputton,
    0,
    0,
    device.width,
    device.height * 0.2
  );
  if (判断跳过的坐标) {
    let validItems = inputton.filter(
      (item) =>
        item.center[0] > 0 &&
        item.center[0] < 150 &&
        item.center[1] > 判断跳过的坐标.y - 80 &&
        item.center[1] < 判断跳过的坐标.y + 80
    );
    if (validItems.length === 0) {
      return "null";
    }
    return validItems[0].text;
  }
  return "null";
};
const 跳过 = (inputton, yoloinputton) => {
  var 跳过位置 = wangyou.findWordInRegion(
    "跳过",
    inputton,
    0,
    0,
    device.width,
    device.height * 0.5
  );
  if (跳过位置) {
    if (跳过位置.y > device.height * 0.1) {
      wangyou.click(跳过位置.x, 跳过位置.y);
      sleep(800);
      return false;
    } else if (跳过位置.y < device.height * 0.2) {
      return 跳过位置;
    }
    return false;
  } else {
    return false;
  }
};

const 读秒 = function (inputton, XTOP, YTOP, XBOTTOM, YBOTTOM) {
  let 时间位置 = wangyou.findWordInRegion(
    "秒",
    inputton,
    XTOP,
    YTOP,
    XBOTTOM,
    YBOTTOM
  );
  if (时间位置) {
    if (时间位置.text.match(/\d+/g)) {
      return Number(时间位置.text.match(/\d+/g)[0]);
    }
  } else {
    let S = wangyou.findWordInRegion(
      "S",
      inputton,
      XTOP,
      YTOP,
      XBOTTOM,
      YBOTTOM
    );
    if (S) {
      if (S.text.match(/\d+/g)) {
        return Number(S.text.match(/\d+/g)[0]);
      }
    } else {
      let s = wangyou.findWordInRegion(
        "s",
        inputton,
        XTOP,
        YTOP,
        XBOTTOM,
        YBOTTOM
      );
      if (s) {
        if (s.text.match(/\d+/g)) {
          return Number(s.text.match(/\d+/g)[0]);
        }
      }
    }
  }
  return 0;
};

//处理快应用广告,(需要改动,打开APP()功能换成自己的)
const 关闭快应用广告 = function (自定义延迟time) {
  let 机器型号 = device.brand.toUpperCase();
  if (机器型号 == "HONOR" || 机器型号 == "HUAWEI") {
    wangyou.menu();
    sleep(3000);
    for (let i = 0; i < 15; i++) {
      // 只截图一次，避免重复截图
       currentScreen = captureScreen();
      let 机器型号垃圾桶 = wangyou.全屏识别指定yoloTrash(currentScreen);
      let 机型型号垃圾桶位置 = wangyou.过滤yolo(
        "trash",
        机器型号垃圾桶,
        0,
        device.height * 0.7,
        device.width,
        device.height
      );
      if (机型型号垃圾桶位置) {
        sleep(1000);
        wangyou.log("找到系统功能界面");
        sleep(自定义延迟time);
        wangyou.log("返回到APP");
        wangyou.launchPackage(1000);
        sleep(1000);
        wangyou.back();
        break;
      } else {
        wangyou.log("尝试关闭快应用广告");
        wangyou.menu();
        sleep(3000);
      }
    }
  } else if (机器型号 == "REDMI" || 机器型号 == "VIVO") {
    wangyou.menu();
    sleep(3000);
    for (let i = 0; i < 15; i++) {
      let 机型型号X = wangyou.yolofind(
        "2",
        ["X"],
        [0, device.height * 0.83, device.width, device.height],
        {
          prob: 0.3,
          Nms: 0.45,
          size: 960,
        }
      );
      let 机器型号X位置 = wangyou.过滤yolo(
        "X",
        机型型号X,
        0,
        device.height * 0.83,
        device.width,
        device.height
      );
      if (机器型号X位置) {
        sleep(1000);
        wangyou.log("找到系统功能界面");
        sleep(自定义延迟time);
        wangyou.log("返回到APP");
        wangyou.launchPackage(1000);
        sleep(1000);
        wangyou.back();
        break;
      } else {
        wangyou.log("尝试关闭快应用广告");
        wangyou.menu();
        sleep(3000);
      }
    }
  } else {
    wangyou.menu();
    sleep(3000);
    for (let i = 0; i < 15; i++) {
      let 机器型号OCR = wangyou.ppocr(null,captureScreen);
      let 查找清除按钮 = wangyou.findWordInRegion(
        "清除",
        机器型号OCR,
        0,
        device.height * 0.7,
        device.width,
        device.height,
        true
      );
      if (查找清除按钮) {
        sleep(1000);
        wangyou.log("找到系统功能界面");
        sleep(自定义延迟time);
        wangyou.log("返回到APP");
        wangyou.launchPackage(1000);
        sleep(1000);
        wangyou.back();
        break;
      } else {
        wangyou.log("尝试关闭快应用广告");
        wangyou.menu();
        sleep(3000);
      }
    }
  }
};

const 抓住奖励机会 = (inputton, yoloinputton) => {
  var 抓住奖励机会按钮 = wangyou.checkTextsInArea(
    [
      {
        text: "抓住奖励机会",
        region: [0, device.height / 2, device.width, device.height],
      },
      {
        text: "放弃奖励离开",
        region: [0, device.height / 2, device.width, device.height],
      },
    ],
    inputton
  );
  if (抓住奖励机会按钮.success) {
    广告循环次数 = 0;
    wangyou.log("抓住奖励机会");
    let 按钮位置 = 抓住奖励机会按钮.region.find((item) =>
      item.text.includes("抓住奖励机会")
    ).center;
    wangyou.click(按钮位置[0], 按钮位置[1]);
    sleep(1000);
    return true;
  }
  return false;
};
const 放弃福利 = (inputton, yoloinputton) => {
  var 放弃福利按钮位置 = wangyou.findWordInRegion(
    "放弃福",
    inputton,
    0,
    device.height / 2,
    device.width,
    device.height * 0.9
  );
  if (放弃福利按钮位置) {
    广告循环次数 = 0;
    wangyou.log("放弃福利");
    wangyou.click(放弃福利按钮位置.x, 放弃福利按钮位置.y);
    sleep(1000);
    return true;
  }
  return false;
};

const 打开APP = (inputton, yoloinputton) => {
  var 点击打开APP = wangyou.findWordInRegion(
    "打开App体验15秒",
    inputton,
    0,
    0,
    device.width,
    device.height * 0.3
  );
  var 关闭广告 = wangyou.findWordInRegion(
    "关闭广告",
    inputton,
    0,
    0,
    device.width,
    device.height
  );
  let 右下上角X = wangyou.过滤yolo(
    "X",
    yoloinputton,
    0,
    0,
    device.width,
    device.height * 0.2
  );
  if (点击打开APP && 关闭广告) {
    广告循环次数 = 0;
    wangyou.log("点击打开APP");
    wangyou.click(关闭广告.x, 关闭广告.y);
    sleep(1000);
    return true;
  } else if (点击打开APP) {
    广告循环次数 = 0;
    sleep(15000);
    wangyou.click(右下上角X.x, 右下上角X.y);
    return true;
  }
  return false;
};

const 去领取奖励 = (inputton, yoloinputton) => {
  var 去领取奖励广告 = wangyou.checkTextsInArea(
    [
      {
        text: "去领取奖励",
        region: [0, device.height / 2, device.width, device.height],
      },
      {
        text: "坚持退出",
        region: [0, device.height / 2, device.width, device.height],
      },
    ],
    inputton
  );
  if (去领取奖励广告.success) {
    wangyou.log("去领取奖励");
    let 按钮位置 = 去领取奖励广告.region.find((item) =>
      item.text.includes("去领取奖励")
    ).center;
    广告循环次数 = 0;
    wangyou.click(按钮位置[0], 按钮位置[1]);
    sleep(1000);
    return true;
  }
  return false;
};
const 继续观看 = (inputton, yoloinputton) => {
  var 继续观看按钮位置 = wangyou.findWordInRegion(
    "继续观看",
    inputton,
    0,
    device.height / 2,
    device.width,
    device.height * 0.9,
    true
  );
  if (继续观看按钮位置) {
    let 右下角X = wangyou.过滤yolo(
      "X",
      yoloinputton,
      device.width * 0.7,
      device.height * 0.6,
      device.width,
      device.height * 0.9
    );
    if (右下角X) {
      wangyou.log("关闭底部弹窗");
      wangyou.click(右下角X.x, 右下角X.y);
      sleep(1000);
      return true;
    } else {
      wangyou.log("继续观看");
      广告循环次数 = 0;
      wangyou.click(继续观看按钮位置.x, 继续观看按钮位置.y);
      sleep(1000);
      return true;
    }
  }
  return false;
};
const 再看一个继续领取 = (inputton, yoloinputton) => {
  var 继续观看按钮位置 = wangyou.findWordInRegion(
    "再看一个继续领取",
    inputton,
    0,
    device.height / 2,
    device.width,
    device.height * 0.9,
    true
  );
  if (继续观看按钮位置) {
    let 右下角X = wangyou.过滤yolo(
      "X",
      yoloinputton,
      device.width * 0.7,
      device.height * 0.6,
      device.width,
      device.height * 0.9
    );
    if (右下角X) {
      wangyou.log("关闭底部弹窗");
      wangyou.click(右下角X.x, 右下角X.y);
      sleep(1000);
      return true;
    } else {
      wangyou.log("再看一个继续领取");
      广告循环次数 = 0;
      wangyou.click(继续观看按钮位置.x, 继续观看按钮位置.y);
      sleep(1000);
      return true;
    }
  }
  return false;
};
const 返回继续体验 = (inputton, yoloinputton) => {
  var 返回继续体验广告 = wangyou.findWordInRegion(
    "返回继续体验",
    inputton,
    0,
    device.height / 2,
    device.width,
    device.height * 0.9
  );
  if (返回继续体验广告) {
    let 右上角跳过 = 跳过(inputton, yoloinputton);
    if (右上角跳过) {
      let 离开时间 = 读秒(
        inputton,
        0,
        右上角跳过.y - 40,
        device.width,
        右上角跳过.y + 40
      );
      if (离开时间) {
        wangyou.log("返回继续体验");
        wangyou.click(返回继续体验广告.x, 返回继续体验广告.y);
        广告循环次数 = 0;
        sleep(5000);
        关闭快应用广告(离开时间 * 1000 + 2000);
        return true;
      } else {
        wangyou.log("强制跳过广告");
        wangyou.click(右上角跳过.x, 右上角跳过.y);
        广告循环次数 = 0;
        sleep(5000);
        return true;
      }
    }
    return false;
  }
  return false;
};
const 进入微信程序 = (inputton, yoloinputton) => {
  var 进入微信程序广告 = wangyou.findWordInRegion(
    "进入微信小",
    inputton,
    0,
    device.height / 2,
    device.width,
    device.height * 0.9
  );
  if (进入微信程序广告) {
    wangyou.log("进入微信小程序试玩");
    let 离开时间 = 读秒(inputton, 0, 0, device.width, device.width * 0.3);
    if (离开时间) {
      wangyou.click(进入微信程序广告.x, 进入微信程序广告.y);
      广告循环次数 = 0;
      sleep(2000);
      关闭快应用广告(离开时间 * 1000 + 2000);
      return true;
    } else {
      return false;
    }
  }
  return false;
};

const 去下载拿奖励 = (inputton, yoloinputton) => {
  let 去下载按钮 = wangyou.findWordInRegion(
    "去下载拿奖励",
    inputton,
    0,
    device.height / 2,
    device.width,
    device.height * 0.9
  );
  if (去下载按钮) {
    let 广告关闭按钮 = wangyou.findWordInRegion(
      "关闭广告",
      inputton,
      0,
      device.height / 2,
      device.width,
      device.height * 0.9
    );
    if (广告关闭按钮) {
      wangyou.log("放弃下载");
      wangyou.click(广告关闭按钮.x, 广告关闭按钮.y);
      sleep(1000);
      return true;
    } else {
      wangyou.log("去下载拿奖励");
      wangyou.click(去下载按钮.x, 去下载按钮.y);
      sleep(1000);
      关闭快应用广告(2000);
      return true;
    }
  }
  return false;
};
//
const 去看下载领取奖励 = (inputton, yoloinputton) => {
  var 去看下载领取奖励按钮;
  去看下载领取奖励按钮 = wangyou.checkTextsInArea(
    [
      {
        text: "去看",
        region: [0, 0, device.width, device.height * 0.2],
      },
      { text: "下载可", region: [0, 0, device.width, device.height * 0.2] },
      {
        text: "秒",
        region: [0, 0, device.width, device.height * 0.2],
      },
    ],
    inputton
  );
  if (去看下载领取奖励按钮.success) {
    广告循环次数 = 0;
    wangyou.log("等待自动放弃");
    return true;
  }
  return false;
};

const 查看广告详情 = (inputton, yoloinputton) => {
  var 进入查询广告 = wangyou.findWordInRegion(
    "查看广告详情",
    inputton,
    0,
    device.height / 2,
    device.width,
    device.height * 0.9
  );
  if (进入查询广告) {
    wangyou.log("查看广告详情");
    wangyou.click(进入查询广告.x, 进入查询广告.y);
    广告循环次数 = 0;
    sleep(2000);
    关闭快应用广告(2000); //  关闭快应用广告，等待2秒
    return true;
  }
  return false;
};
//
const 立即前往 = (inputton, yoloinputton) => {
  var 立即前往广告 = wangyou.findWordInRegion(
    "立即前往",
    inputton,
    0,
    device.height / 2,
    device.width,
    device.height * 0.9
  );
  if (立即前往广告) {
    wangyou.log("立即前往");
    wangyou.click(立即前往广告.x, 立即前往广告.y);
    广告循环次数 = 0;
    sleep(2000);
    关闭快应用广告(10000);
    return true;
  }
  return false;
};

//
const 留下看看 = (inputton, yoloinputton) => {
  var 留下看看按钮位置 = wangyou.findWordInRegion(
    "留下看看",
    inputton,
    0,
    device.height / 2,
    device.width,
    device.height * 0.9
  );
  if (留下看看按钮位置) {
    广告循环次数 = 0;
    wangyou.log("留下看看");
    wangyou.click(留下看看按钮位置.x, 留下看看按钮位置.y);
    sleep(3000);
    return true;
  }
  return false;
};
//
const 残忍离开 = (inputton, yoloinputton) => {
  var 残忍离开按钮位置 = wangyou.findWordInRegion(
    "残忍离开",
    inputton,
    0,
    device.height / 2,
    device.width,
    device.height * 0.9
  );
  if (残忍离开按钮位置) {
    广告循环次数 = 0;
    wangyou.log("残忍离开");
    wangyou.click(残忍离开按钮位置.x, 残忍离开按钮位置.y);
    sleep(1000);
    return true;
  }
  return false;
};

const 正在逛街 = (inputton, yoloinputton) => {
  var 查找逛街位置标签;
  查找逛街位置标签 = wangyou.findWordInRegion(
    "再逛",
    inputton,
    0,
    0,
    device.width,
    device.height * 0.1
  );
  if (查找逛街位置标签) {
    广告循环次数 = 0;
    var 是否有弹窗 = wangyou.过滤yolo(
      "X",
      yoloinputton,
      0,
      device.height * 0.5,
      device.width,
      device.height * 0.9
    );
    if (是否有弹窗) {
      wangyou.log("关闭逛街弹窗");
      wangyou.click(是否有弹窗.x, 是否有弹窗.y);
      sleep(1000);
      return true;
    } else {
      wangyou.log("正在广告逛街");
      wangyou.swipeScreen(random(344, 711), 1700, random(343, 648), 466);
      sleep(5000);
      return true;
    }
  }
  return false;
};

//广告子功能
//寻找跳过和X
const 广告退出 = (inputton, yoloinputton) => {
  var 跳过位置 = 跳过(inputton, yoloinputton);
  if (跳过位置) {
    var 读取计时 = 读秒(
      inputton,
      0,
      跳过位置.y - 40,
      device.width,
      跳过位置.y + 40
    );
    var 读取计时左 = 读秒(
      inputton,
      device.width * 0.06,
      device.height * 0.09,
      device.width * 0.37,
      device.height * 0.26
    );
    if (读取计时 || 读取计时左) {
      if (yoloinputton) {
        let 右下角是否有X = wangyou.过滤yolo(
          "X",
          yoloinputton,
          device.width * 0.7,
          device.height * 0.6,
          device.width,
          device.height * 0.9
        );
        if (右下角是否有X) {
          wangyou.log("关闭广告中右下角退出按钮");
          wangyou.click(右下角是否有X.x, 右下角是否有X.y);
          sleep(1000);
        }
      } else {
        let 是否需要点击 = 点击广告可领取(inputton, yoloinputton);
        let 是否去体验广告 = 体验可领取奖励(inputton, yoloinputton);
        if (是否去体验广告) {
          wangyou.log("去体验可领取奖励");
          wangyou.click(device.width * 0.5, device.height * 0.5);
          sleep(1000);
          wangyou.back();
          关闭快应用广告(20000);
        } else if (是否需要点击) {
          wangyou.log("点击广告可领取奖励");
          wangyou.click(device.width * 0.5, device.height * 0.9);
          sleep(1000);
          wangyou.back();
          关闭快应用广告(5000);
        } else {
          wangyou.log("广告播放中等待关闭");
          sleep(500);
        }
      }
    } else {
      var 判断右边数字 = 跳过最左边是否有数字(inputton, yoloinputton);
      wangyou.log("左上计时:" + 判断右边数字);
      if (判断右边数字.match(/\d+/g)) {
        if (yoloinputton) {
          let 右下角是否有X = wangyou.过滤yolo(
            "X",
            yoloinputton,
            device.width * 0.7,
            device.height * 0.6,
            device.width,
            device.height * 0.9
          );
          if (右下角是否有X) {
            wangyou.log("关闭广告中右下角弹弹窗");
            wangyou.click(右下角是否有X.x, 右下角是否有X.y);
            sleep(判断右边数字.match(/\d+/g)[0] * 1000);
          }
        } else {
          wangyou.log("广告播放中继续等待");
          sleep(500);
        }
      } else {
        let 右下角是否有X = wangyou.过滤yolo(
          "X",
          yoloinputton,
          device.width * 0.7,
          device.height * 0.6,
          device.width,
          device.height * 0.9
        );
        let 是否需要点击 = 点击广告可领取(inputton, yoloinputton);
        let 是否去体验广告 = 体验可领取奖励(inputton, yoloinputton);
        if (是否去体验广告) {
          wangyou.log("去体验可领取奖励");
          wangyou.click(device.width * 0.5, device.height * 0.5);
          sleep(1000);
          wangyou.back();
          关闭快应用广告(20000);
        } else if (是否需要点击) {
          wangyou.log("点击广告可领取奖励");
          wangyou.click(device.width * 0.5, device.height * 0.9);
          sleep(1000);
          wangyou.back();
          关闭快应用广告(5000);
        } else if (右下角是否有X) {
          wangyou.log("发现右下角弹窗");
          wangyou.click(右下角是否有X.x, 右下角是否有X.y);
          sleep(30000);
        } else {
          wangyou.log("跳过广告");
          wangyou.click(跳过位置.region - 20, 跳过位置.y);
          sleep(2000);
          if (root.isInAdPage(null, adExactActivities)) {
            wangyou.back();
          }
        }
      }
    }
  } else {
    var 右上X位置 = 右上角X(inputton, yoloinputton);
    if (右上X位置) {
      var 读取时间 = 读秒(
        inputton,
        0,
        右上X位置.y - 40,
        device.width,
        右上X位置.y + 40
      );
      if (读取时间) {
        wangyou.log("广告播放中等待关闭");
        sleep(500);
      } else {
        let 界面判断 = wangyou.findWordInRegion(
          "开宝箱得金币",
          inputton,
          0,
          device.height * 0.8,
          device.width,
          device.height
        );
        let 界面倒计时 = wangyou.checkTextsInArea(
          [
            {
              text: "时",
              region: [0, device.height * 0.8, device.width, device.height],
            },
            {
              text: "分",
              region: [0, device.height * 0.8, device.width, device.height],
            },
            {
              text: "秒",
              region: [0, device.height * 0.8, device.width, device.height],
            },
          ],
          inputton
        );
        if (界面判断 || 界面倒计时.success) {
          wangyou.log("当前不在广告界面");
        } else {
          wangyou.log("关闭广告");
          wangyou.click(右上X位置.x, 右上X位置.y);
          sleep(2000);
          if (root.isInAdPage(null, adExactActivities)) {
            wangyou.back();
          }
        }
      }
    } else {
      sleep(2000);
      wangyou.back();
    }
  }
};

const 点击广告可领取 = (inputton, yoloinputton) => {
  let 点击广告可领取位置 = wangyou.findWordInRegion(
    "点击广告可领取",
    inputton,
    0,
    0,
    device.width,
    device.height * 0.1
  );
  if (点击广告可领取位置) {
    return 点击广告可领取位置;
  }
  return false;
};

const 体验可领取奖励 = (inputton, yoloinputton) => {
  let 体验可领取奖励位置 = wangyou.checkTextsInArea(
    [
      {
        text: "体验",
        region: [0, 0, device.width, device.height * 0.1],
      },
      { text: "可", region: [0, 0, device.width, device.height * 0.1] },
    ],
    inputton
  );
  if (体验可领取奖励位置.success) {
    return 体验可领取奖励位置;
  }
  return false;
};

const 右上角X = (inputton, yoloinputton) => {
  if (yoloinputton) {
    var 右上X位置 = wangyou.过滤yolo(
      "X",
      yoloinputton,
      device.width * 0.6,
      0,
      device.width,
      device.height * 0.1
    );
    var 右上X位置1 = wangyou.过滤yolo(
      "X",
      yoloinputton,
      0,
      device.height * 0.1,
      device.width,
      device.height * 0.4
    );
    if (右上X位置) {
      return 右上X位置;
    } else if (右上X位置1) {
      wangyou.click(右上X位置1.x, 右上X位置1.y);
      return false;
    } else {
      return false;
    }
  }
  return false;
};

module.exports = main;
