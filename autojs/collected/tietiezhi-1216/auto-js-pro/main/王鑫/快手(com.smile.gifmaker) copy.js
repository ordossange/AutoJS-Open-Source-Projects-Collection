/* ********************************************** 初始化模块 ********************************************** */
/* 脚本管理后台配置 */
// @configuration_start
[
  {
    "label": "脚本持续时长",
    "type": "number",
    "key": "duration",
    "placeholder": "请输入脚本持续时长（单位：分钟）",
    "default": 20
  }
]
// @configuration_end
/* 必须：初始化所有工具 */
const { WX } = require("../modules/dev/wxNew");
var { utils, storage, Hid, Yolo, root } = WX.tools;
/* 必须：初始化创建存储系统 */
// const storage = storages.create("doudoubadingzi"); // 已经优化到tools中了，第16行的方式直接应用
// const installPassword = storage.get("installPassword") || ""; // 安装密码
/* 必须：初始化创建存储系统 */
// const installPassword = storage.get("installPassword", ""); // 获取安装密码
const config = storage.get("config", {}); // 获取 @configuration_end 中的配置
const CURRENT_SCRIPT = storage.get("currentScript");
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] || 0) / 1000 / 60) || 20; // 脚本持续时长

/* 必须：脚本的全局常量 */
const SCRIPT_NAME = "快手"; // 脚本名称
const APP_NAME = "快手"; // 执行的app名称
const APP_PACKAGE_NAME = "com.smile.gifmaker"; // 执行的app包名

const START_TIME = Date.now();
const DURATION_TIME = 1000 * 60 * duration;
var wx = new WX({
  APP_PACKAGE_NAME: APP_PACKAGE_NAME,
  DURATION_TIME: DURATION_TIME,
  CURRENT_SCRIPT: CURRENT_SCRIPT,
  START_TIME: START_TIME,
  duration: duration,
})
/* ********************************************************************************************** */
var 未登录 = 0;
let 广告循环结束 = 0;
var adExactActivities=[
  "com.smile.gifmaker/com.yxcorp.gifshow.ad.neo.video.award.AwardVideoPlayActivity"
]
//脚本主程序
const apprun = () => {
  utils.log(`【${APP_NAME}】开始执行`);
  utils.launchPackage(APP_PACKAGE_NAME);
  sleep(500);
  wx.弹出打开权限()
  while (true) {
    var 主循环次数;
    var 任务主界面判断;

    for (主循环次数 = 0; 主循环次数 < 15; 主循环次数++) {
      if (root.isInApp(APP_PACKAGE_NAME)) {
        let 脚本运行条件 = wx.checkExitConditions();
        if (脚本运行条件 == "时间到" || 脚本运行条件 == "配置更新" || 脚本运行条件 == "HID失效") {
          wx.退出APP();
          sleep(2000);
          return;
        } else if (未登录 == 1) {
          wx.退出APP();
          sleep(2000);
          return;
        }
        if (root.isInAdPage(null,adExactActivities) && 广告循环结束 == 0) {
          sleep(1000);
          wx.广告模块();
        } else {
          let ocrresult = wx.识别全屏OCR()
          sleep(10)
          let yoloresult = wx.识别全屏yoloX()
          任务主界面判断 = 任务页(ocrresult, yoloresult)
          if (任务主界面判断) {
            if (弹窗处理(ocrresult, yoloresult)) {
              sleep(10)
              广告循环结束 = 0;
              主循环次数 = 0;
            }
            if (开宝箱(ocrresult, yoloresult)) {
              sleep(10)
              广告循环结束 = 0;
              主循环次数 = 0;
            }
            else if (预约领金币(ocrresult, yoloresult)) {
              sleep(10)
              广告循环结束 = 0;
              主循环次数 = 0;
            }
            else if (滑到底部(ocrresult, yoloresult)) {
              sleep(10)
              广告循环结束 = 0;
              主循环次数 = 0;
            }
            else {
              wx.滑动屏幕(random(344, 711), 1700, random(343, 648), 466);
              sleep(10)
              广告循环结束 = 0;
              主循环次数 = 0;
            }
          } else {
            if (弹窗处理(ocrresult, yoloresult)) {
              sleep(10)
              广告循环结束 = 0;
              主循环次数 = 0;
            }
            else if (登录判断(ocrresult, yoloresult)) {
              sleep(10)
              广告循环结束 = 0;
              主循环次数 = 0;
            }
            else if (进入任务页(ocrresult, yoloresult)) {
              sleep(10)
              广告循环结束 = 0;
              主循环次数 = 0;
            } else {
              wx.点击返回键();
              sleep(10)
            }
            sleep(1000);
          }
        }
      } else {
        utils.log("当前未在指定APP界面,打开APP")
        wx.打开APP()
        sleep(500)
      }
    }
    if (!任务主界面判断) {
      utils.log("指定时间内未找到主界面退出重新进入")
      广告循环结束 = 0;
      wx.退出APP();
      sleep(1000);
    }
  }
}
// const apprun = () => {
//   ppOCR = $plugins.load("com.daowuya.ppocrv3");
//   ppOCR.init(false);
//   let ocrresult = 识别全屏OCR();
//   console.log(ocrresult);
// }

function 弹窗处理(inputton, yoloinputton) {
  var 弹窗1 = wx.FW("去看广告得最高", inputton, 0, 0, device.width, device.height);
  var 弹窗2 = wx.FW("一键领取", inputton, 0, 0, device.width, device.height);
  var 弹窗3 = wx.FW("开心收下", inputton, 0, 0, device.width, device.height);
  var 弹窗4 = wx.FW("立即预约", inputton, 0, 0, device.width, device.height);
  var 弹窗5 = wx.FW("邀请2个新用户必得", inputton, 0, 0, device.width, device.height);
  var 弹窗6 = wx.FW("明日签到可领", inputton, 0, 0, device.width, device.height);
  var 弹窗7 = wx.FW("每日打卡白拿好礼", inputton, 0, 0, device.width, device.height);
  var 弹窗8 = wx.FW("去微信邀请好友", inputton, 0, 0, device.width, device.height);
  var 弹窗9 = wx.FW("开启日历提醒", inputton, 0, 0, device.width, device.height);
  var 弹窗10 = wx.FW("看视频任务奖励", inputton, 0, 0, device.width, device.height);
  var 弹窗11 = wx.FW("限时3天高额奖励", inputton, 0, 0, device.width, device.height);
  var 弹窗12 = wx.FW("立即签到", inputton, 0, 0, device.width, device.height);
  var 弹窗13 = wx.FW("忽略", inputton, 0, 0, device.width, device.height);

  if (弹窗1) {
    utils.log("进入广告");
    wx.点击屏幕(弹窗1.x, 弹窗1.y);
    sleep(1000);
    return true;
  }
  else if (弹窗3) {
    utils.log("开心收下");
    wx.点击屏幕(弹窗3.x, 弹窗3.y);
    sleep(2000);
    return true;
  }
  else if (弹窗4) {
    utils.log("立即预约");
    wx.点击屏幕(弹窗4.x, 弹窗4.y);
    sleep(1000);
    return true;
  }
  else if (弹窗9) {
    utils.log("预约成功");
    wx.点击返回键();
    sleep(1000);
    return true;
  }
  else if (弹窗2) {
    utils.log("领取预约金币");
    wx.点击屏幕(弹窗2.x, 弹窗2.y);
    sleep(2000);
    return true;
  }
  else if (弹窗5) {
    var 弹窗X位置 = wx.过滤yolo("X", yoloinputton, 0, device.height * 0.6, device.width, device.height)
    if (弹窗X位置) {
      utils.log("关闭运行中广告弹窗");
      wx.点击屏幕(弹窗X位置.x, 弹窗X位置.y);
      sleep(1000);
      return true;
    }
  }
  else if (弹窗12) {
    utils.log("立即签到");
    wx.点击屏幕(弹窗12.x, 弹窗12.y);
    sleep(1000);
    return true;
  }
  else if (弹窗13) {
    utils.log("关闭推送通知");
    wx.点击屏幕(弹窗13.x, 弹窗13.y);
    sleep(1000);
    return true;
  }
  else if (弹窗6 || 弹窗7 || 弹窗8 || 弹窗10 || 弹窗11) {
    var 弹窗X位置 = wx.过滤yolo("X", yoloinputton, 0, 0, device.width, device.height)
    if (弹窗X位置) {
      utils.log("关闭运行中广告弹窗");
      wx.点击屏幕(弹窗X位置.x, 弹窗X位置.y);
      sleep(1000);
      return true;
    }
  } else {
    wx.弹窗X(inputton, yoloinputton);
  }

}
///////////////////////
function 进入任务页(inputton, yoloinputton) {
  let 红包1 = images.findMultiColors(captureScreen(), "#ff0037", [[27, 2, "#ff0038"], [-4, 37, "#ff2532"], [27, 33, "#ff003d"], [12, 9, "#fff6af"], [-7, 13, "#ffd28f"], [9, 19, "#f88d38"], [29, 14, "#ffc47c"], [12, 16, "#ee5303"], [18, 20, "#ffae59"]], { threshold: [26] });
  let 红包2 = images.findMultiColors(captureScreen(), "#ff5647", [[33, 0, "#ff493d"], [37, 47, "#ff234b"], [-13, 50, "#fe2740"], [8, 15, "#fffffe"], [-20, 23, "#fbe1bd"], [36, 23, "#ebb17a"]], { threshold: [26] });
  let 红包3 = images.findMultiColors(captureScreen(), "#fe0036", [[18, 13, "#fff5ad"], [17, 24, "#e65100"], [50, 19, "#fece84"], [6, 32, "#ffd37c"]], { threshold: [26] });

  if (红包1) {
    utils.log("进入任务页");
    wx.点击屏幕(红包1.x, 红包1.y);
    sleep(8000);
    return true;
  }
  else if (红包2) {
    utils.log("进入任务页");
    wx.点击屏幕(红包2.x, 红包2.y);
    sleep(8000);
    return true;
  }
  else if (红包3) {
    utils.log("进入任务页");
    wx.点击屏幕(红包3.x, 红包3.y);
    sleep(8000);
    return true;
  }
}
function 任务页(inputton, yoloinputton) {
  var 主界面情况 = wx.FF([{ text: "现金", region: [0, 0, device.width, device.height * 0.3] }, { text: "金币", region: [0, 0, device.width, device.height * 0.3] }], inputton);
  if (主界面情况.success) {
    utils.log("在任务主界面");
    return true;
  }
}
function 登录判断(inputton, yoloinputton) {
  var 登录按钮 = wx.FW("登录", inputton, 0, device.height * 0.3, device.width, device.height);
  if (登录按钮) {
    utils.log("未登录");
    未登录 = 1;
    return true;
  }
}
function 开宝箱(inputton, yoloinputton) {
  var 宝箱按钮 = wx.FW("点可领", inputton, 0, 0, device.width, device.height);
  if (宝箱按钮) {
    utils.log("开宝箱");
    wx.点击屏幕(宝箱按钮.x, 宝箱按钮.y);
    sleep(2000);
    return true;
  }

}
function 预约领金币(inputton, yoloinputton) {
  var 预约按钮 = wx.FW("预约领金币", inputton, 0, 0, device.width, device.height);
  var 预约领取按钮 = wx.FW("预约金币可领取", inputton, 0, 0, device.width, device.height);

  if (预约按钮) {
    utils.log("预约领金币");
    wx.点击屏幕(预约按钮.x, 预约按钮.y);
    sleep(4000);
    return true;
  } else if (预约领取按钮) {
    utils.log("预约领金币");
    wx.点击屏幕(预约领取按钮.x, 预约领取按钮.y);
    sleep(4000);
    return true;
  }
}
function 滑到底部(inputton, yoloinputton) {
  var 底部关键字1 = wx.FW("金币购划算", inputton, 0, 0, device.width, device.height);
  var 底部关键字2 = wx.FW("去看更多好物", inputton, 0, 0, device.width, device.height);
  var 底部关键字3 = wx.FW("查看活动规则", inputton, 0, 0, device.width, device.height);
  var 详情按钮 = wx.FW("详情", inputton, 0, 0, device.width, device.height * 0.1);

  if (底部关键字1 || 底部关键字2 || 底部关键字3) {
    utils.log("到达底部");
    wx.点击屏幕(详情按钮.x, 详情按钮.y);
    sleep(2000);
    return true;
  }
}

//导出脚本
module.exports = apprun;