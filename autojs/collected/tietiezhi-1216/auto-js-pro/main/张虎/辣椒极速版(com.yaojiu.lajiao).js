/* ********************************************** 初始化模块 ********************************************** */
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
/* 必须：初始化所有工具 */
var { utils, storage } = require("../modules/tools");

/* 必须：初始化创建存储系统 */
// const storage = storages.create("doudoubadingzi"); // 已经优化到tools中了，第16行的方式直接应用
// const installPassword = storage.get("installPassword") || ""; // 安装密码
const config = storage.get("config") || {}; // 脚本配置
const duration = config.duration || 60; // 脚本持续时长

/* 必须：脚本的全局常量 */
const SCRIPT_NAME = "辣椒极速版【YoloHid】"; // 脚本名称
const APP_LABEL = "辣椒极速版"; // 执行的app名称
const APP_PACKAGE_NAME = "com.yaojiu.lajiao"; // 执行的app包名
const START_TIMES = storage.get("startTimes", {});
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = START_TIMES[CURRENT_SCRIPT.id];

/* ********************************************************************************************** */

var 下载状态 = 0;
var startTime = START_TIME;
var 用户登录状态 = false;
var 向下滑动次数 = 0;
var 当前滑动方向 = "向下";
var 去瓜分金币次数 = 0;
var 每日金蛋挑战次数 = 0;
var 观看小视频次数 = 0;
var 开宝箱倒计时 = 1;
var 广告循环次数;
var 清空后台时间 = 1;
let HID;
let YOLO;
//脚本主程序
// const apprun = (hid, yolo) => {
//   utils.log(`【${SCRIPT_NAME}】开始执行`);
//   HID = hid;
//   YOLO = yolo;
//   while (true) {
//     var 识别结果 = 识别全屏OCR();
//     console.log(识别结果);
//     let 按钮111 = FWW("5元", 识别结果, 0, device.height * 0.4, device.width, device.height);
//     console.log(按钮111);
//     sleep(1000);
//   }
// }
//测试

//////////////////////////////////////////
const apprun = (hid, yolo) => {
  utils.log(`【${SCRIPT_NAME}】开始执行`);
  HID = hid;
  YOLO = yolo;
  // 退出APP();
  while (true) {
    if (Date.now() - startTime > duration * 1000 * 60) {
      utils.log("运行时间到,去提现");
      var amount = 提现界面();
      amount && utils.submitEarnings(amount);
      退出APP();
      sleep(2000);
      return;
    }
    if (清空后台时间 < Date.now()) {
      utils.log("清空后台保证APP流畅度");
      退出APP();
      sleep(2000);
      打开APP();
      清空后台时间 = 1800 * 1000 + Date.now();
    }
    if (!用户登录状态) {
      utils.log("查看用户是否登录");
      打开APP();
      sleep(500);
      弹出打开权限();
      sleep(500);
      登录成功();
    } else {
      创建任务配置文件();
      去瓜分金币次数 = readSpecificLine("/sdcard/辣椒极速版/config" + getCurrentDateYyyyMmDd() + ".txt", 1).match(/\d+/g)[0];
      每日金蛋挑战次数 = readSpecificLine("/sdcard/辣椒极速版/config" + getCurrentDateYyyyMmDd() + ".txt", 2).match(/\d+/g)[0];
      观看小视频次数 = readSpecificLine("/sdcard/辣椒极速版/config" + getCurrentDateYyyyMmDd() + ".txt", 3).match(/\d+/g)[0];
      if (Number(去瓜分金币次数) < 3) {
        utils.log("开始执行瓜分金币任务");
        瓜分金币任务();
      } else {
        if (开宝箱倒计时 < Date.now()) {
          utils.log("开始执行开宝箱任务");
          开宝箱任务();
        } else {
          if (Number(观看小视频次数) < 4) {
            utils.log("开始执行看小视频任务");
            观看小视频任务();
          } else {
            utils.log("开始执行随机刷视频任务");
            随机刷视频();
          }
        }
      }
    }
  }
}
//弹出权限
function 弹出打开权限() {
  var 允许按钮;
  var 打开按钮;
  var 始终允许按钮;
  var 允许识别结果;
  for (let i = 0; i < 3; i++) {
    允许识别结果 = 识别全屏OCR();
    始终允许按钮 = FW("始终", 允许识别结果, 0, device.height * 0.8, device.width, device.height);
    允许按钮 = FWW("允许", 允许识别结果, 0, device.height * 0.8, device.width, device.height);
    打开按钮 = FWW("打开", 允许识别结果, 0, device.height * 0.8, device.width, device.height);
    if (始终允许按钮) {
      utils.log("始终允许");
      HID.mouseClick(始终允许按钮.x, 始终允许按钮.y);
      sleep(500);
    }
    if (允许按钮) {
      utils.log("允许");
      HID.mouseClick(允许按钮.x, 允许按钮.y);
      break;
    } else if (打开按钮) {
      utils.log("允许打开");
      HID.mouseClick(打开按钮.x, 打开按钮.y);
      break;
    } else {
      utils.log("未找到相关点击对象");
      sleep(500);
    }
  }
}
//创建任务配置文件
function 创建任务配置文件() {
  var 配置文件是否存在 = false;
  while (!配置文件是否存在) {
    if (!files.exists("/sdcard/辣椒极速版/config" + getCurrentDateYyyyMmDd() + ".txt")) {
      files.removeDir("/sdcard/辣椒极速版/");
      files.ensureDir("/sdcard/辣椒极速版/");
      files.createWithDirs("/sdcard/辣椒极速版/config" + getCurrentDateYyyyMmDd() + ".txt");
      配置文件是否存在 = true;
      let filePath = "/sdcard/辣椒极速版/config" + getCurrentDateYyyyMmDd() + ".txt";
      let writer = files.open(filePath, "w");
      writer.write("去瓜分金币次数=0\n");
      writer.write("每日金蛋挑战次数=0\n");
      writer.write("观看小视频次数=0\n");
      writer.close();
      去瓜分金币次数 = 0;
      每日金蛋挑战次数 = 0;
      观看小视频次数 = 0;
    } else {
      配置文件是否存在 = true;
    }
  }
}
//登录成功后的界面
function 登录成功() {
  var 已登录特征;
  while (用户登录状态 == false) {
    if (用户登录状态 == false) {
      var 登录成功识别结果;
      var 登录成功yoloX识别结果;
      for (let i = 0; i < 15; i++) {
        if (Date.now() - startTime > duration * 1000 * 60) {
          return;
        }
        登录成功yoloX识别结果 = 识别全屏yoloX();
        登录成功识别结果 = 识别全屏OCR();
        已登录特征 = FF([{ text: "动态", region: [0, device.height * 0.3, device.width / 2, device.height * 0.6,] }, { text: "粉丝", region: [0, device.height * 0.3, device.width / 2, device.height * 0.6,], }, { text: "关注", region: [0, device.height * 0.3, device.width / 2, device.height * 0.6,] }], 登录成功识别结果);
        if (已登录特征.success) {
          utils.log("已登录");
          用户登录状态 = true;
          break;
        } else {
          if (欢迎界面(登录成功识别结果, 登录成功yoloX识别结果)) {
            sleep(500);
          } else {
            if (未登录红包弹窗(登录成功识别结果, 登录成功yoloX识别结果)) {
              sleep(500);
            } else {
              if (退出任务界面(登录成功识别结果, 登录成功yoloX识别结果)) {
                sleep(500);
              } else {
                if (微信授权界面(登录成功识别结果, 登录成功yoloX识别结果)) {
                  sleep(500);
                } else {
                  if (登录界面(登录成功识别结果, 登录成功yoloX识别结果)) {
                    sleep(500);
                  } else {
                    if (观看视频领取奖励(登录成功识别结果, 登录成功yoloX识别结果)) {
                      sleep(500);
                    } else {
                      if (广告弹窗(登录成功识别结果, 登录成功yoloX识别结果)) {
                        sleep(500);
                      } else {
                        if (点击底部我的按钮(登录成功识别结果, 登录成功yoloX识别结果)) {
                          sleep(500);
                        } else {
                          if (退出提现界面(登录成功识别结果, 登录成功yoloX识别结果)) {
                            sleep(500);
                          } else {
                            sleep(500);
                          }
                        }
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
      if (!已登录特征.success) {
        utils.submitScreenshots(captureScreen(), "辣椒极速版异常");
        退出APP();
        sleep(1000);
        打开APP();
        弹出打开权限();
        sleep(2000);
      }
    }
  }
}
//微信授权界面
function 微信授权界面(inputton, yoloinputton) {
  let 底部字体 = FF([{ text: "辣椒极速版", region: [0, 0, device.width, device.height * 0.3], }, { text: "申请使用", region: [0, 0, device.width, device.height * 0.3], }, { text: "允许", region: [0, device.height * 0.6, device.width, device.height], }, { text: "拒绝", region: [0, device.height * 0.6, device.width, device.height] }], inputton);
  if (底部字体.success) {
    let 我的按钮位置 = 底部字体.rigion.find((item) =>
      item.text.includes("允许")
    ).center;
    utils.log("微信授权界面允许");
    HID.mouseClick(我的按钮位置[0], 我的按钮位置[1]);
    sleep(3000);
    return true;
  }
}
//点击底部我的按钮
function 点击底部我的按钮(inputton, yoloinputton) {
  let 底部字体 = FF([{ text: "首页", region: [0, device.height * 0.8, device.width, device.height], }, { text: "热门", region: [0, device.height * 0.8, device.width, device.height], }, { text: "发现", region: [0, device.height * 0.8, device.width, device.height], }, { text: "我的", region: [0, device.height * 0.8, device.width, device.height] }], inputton);
  if (底部字体.success) {
    let 我的按钮位置 = 底部字体.rigion.find((item) =>
      item.text.includes("我的")
    ).center;
    utils.log("点击底部我的按钮");
    HID.mouseClick(我的按钮位置[0], 我的按钮位置[1]);
    sleep(1000);
    return true;
  }
}
//点击底部我的按钮
function 点击底部首页按钮(inputton, yoloinputton) {
  let 底部字体 = FF([{ text: "首页", region: [0, device.height * 0.8, device.width, device.height], }, { text: "热门", region: [0, device.height * 0.8, device.width, device.height], }, { text: "发现", region: [0, device.height * 0.8, device.width, device.height], }, { text: "我的", region: [0, device.height * 0.8, device.width, device.height] }], inputton);
  if (底部字体.success) {
    let 我的按钮位置 = 底部字体.rigion.find((item) =>
      item.text.includes("首页")
    ).center;
    utils.log("点击底部首页按钮");
    HID.mouseClick(我的按钮位置[0], 我的按钮位置[1]);
    sleep(1000);
    return true;
  }
}
//正常浏览弹出的界面
function 观看视频领取奖励(inputton, yoloinputton) {
  var 领取视频奖励位置 = FF([{ text: "恭喜你", region: [0, 0, device.width, device.height * 0.7], }, { text: "看视频奖励", region: [0, 0, device.width, device.height * 0.7] }], inputton);
  if (领取视频奖励位置.success) {
    var 视频按钮位置 = 领取视频奖励位置.rigion.find((item) => item.text.includes("看视频奖励")).center;
    utils.log("看视频奖励");
    HID.mouseClick(视频按钮位置[0], 视频按钮位置[1] + 30);
    sleep(2000);
    HID.keyBack();
    sleep(2000);
    广告模块();
    return true;
  } else {
    if (开宝箱弹窗(inputton, yoloinputton)) {
      sleep(10);
      return true;
    } else {
      if (签到成功弹窗(inputton, yoloinputton)) {
        sleep(10);
        return true;
      } else {
        if (广告弹窗(inputton, yoloinputton)) {
          return true;
        }
      }
    }
  }
}
//浮动界面红包点击可进入任务界面
function 红包计时(inputton, yoloinputton) {
  var 红包计时位置 = FW("/6", inputton, 0, 0, device.width * 0.5, device.height);
  if (红包计时位置) {
    utils.log("点击进入任务界面");
    HID.mouseClick(红包计时位置.x, 红包计时位置.y);
    sleep(2000);
    return true;
  } else {
    var 彩蛋大奖位置 = FW("彩蛋大奖", inputton, 0, 0, device.width * 0.5, device.height);
    if (彩蛋大奖位置) {
      utils.log("点击进入任务界面");
      HID.mouseClick(彩蛋大奖位置.x, 彩蛋大奖位置.y);
      sleep(2000);
      return true;
    } else {
      if (点击底部首页按钮(inputton, yoloinputton)) {
        return true;
      }
    }
  }
}
//退出任务界面
function 退出任务界面(inputton, yoloinputton) {
  let 退出任务界面位置 = FW("开宝箱得金币", inputton, 0, device.height * 0.8, device.width, device.height);
  if (退出任务界面位置) {
    utils.log("退出任务界面");
    HID.keyBack();
    向下滑动次数 = 0;
    当前滑动方向 = "向下";
    sleep(500);
    return true;
  } else {
    let 退出任务界面位置计时 = FF([{ text: "时", region: [0, device.height * 0.8, device.width, device.height] }, { text: "分", region: [0, device.height * 0.8, device.width, device.height] }, { text: "秒", region: [0, device.height * 0.8, device.width, device.height] }], inputton);
    if (退出任务界面位置计时.success) {
      向下滑动次数 = 0;
      当前滑动方向 = "向下";
      utils.log("退出任务界面");
      HID.keyBack();
      sleep(500);
      return true;
    }
  }
}
//初始打开app可能会出现的界面
function 欢迎界面(inputton, yoloinputton) {
  var 同意位置 = FF([{ text: "欢迎来到辣椒极速版", region: [0, device.height * 0.25, device.width, device.height * 0.8] }, { text: "同意", region: [0, device.height * 0.25, device.width, device.height * 0.8] }, { text: "不同意", region: [0, device.height * 0.25, device.width, device.height * 0.8] }], inputton);
  if (同意位置.success) {
    var 同意按钮位置 = FWW("同意", inputton, 0, device.height * 0.25, device.width, device.height * 0.8)
    if (同意按钮位置) {
      utils.log("同意进入app");
      sleep(1000);
      HID.mouseClick(同意按钮位置.x, 同意按钮位置.y);
      sleep(5000);
      return true;
    }
  }
}
//签到成功后的弹窗
function 签到成功弹窗(inputton, yoloinputton) {
  var 签到成功弹窗弹窗位置 = FF([{ text: "签到成功", region: [device.width * 0.1, device.height * 0.2, device.width * 0.84, device.height * 0.84] }, { text: "看视频再送", region: [device.width * 0.1, device.height * 0.2, device.width * 0.84, device.height * 0.84] }], inputton);
  if (签到成功弹窗弹窗位置.success) {
    utils.log("签到后弹窗");
    sleep(1000);
    var 打开弹窗位置 = 签到成功弹窗弹窗位置.rigion.find((item) =>
      item.text.includes("看视频再送")
    ).center;
    HID.mouseClick(打开弹窗位置[0], 打开弹窗位置[1]);
    sleep(5000);
    广告模块();
    return true
  }
}
//开宝箱后出现的弹窗
function 开宝箱弹窗(inputton, yoloinputton) {
  var 开宝箱弹窗位置 = FF([{ text: "最高可领取", region: [device.width * 0.2, device.height * 0.6, device.width * 0.84, device.height * 0.84] }, { text: "金币", region: [device.width * 0.2, device.height * 0.6, device.width * 0.84, device.height * 0.84] }], inputton);
  if (开宝箱弹窗位置.success) {
    utils.log("开宝箱后弹窗");
    sleep(1000);
    var 打开宝箱弹窗位置 = 开宝箱弹窗位置.rigion.find((item) =>
      item.text.includes("最高可领取")
    ).center;
    HID.mouseClick(打开宝箱弹窗位置[0], 打开宝箱弹窗位置[1]);
    sleep(5000);
    广告模块()
    return true
  }
}
//达到时间后收金币
function 收金币(inputton, yoloinputton) {
  if (每日金蛋挑战次数 < 3) {
    var 收金币位置 = FWW("收金币", inputton, 0, 0, device.width, device.height * 0.7);
    if (收金币位置) {
      utils.log("点击金蛋");
      HID.mouseClick(收金币位置.x, 收金币位置.y - 50);
      创建任务配置文件();
      writeToSpecificLine("/sdcard/辣椒极速版/config" + getCurrentDateYyyyMmDd() + ".txt", 2, "每日金蛋挑战次数 = " + (Number(每日金蛋挑战次数) + 1))
      sleep(5000);
      广告模块();
      return true;
    }
    return false;
  }
  return false;
}
//未登录打开APP可能会出现的弹窗
function 未登录红包弹窗(inputton, yoloinputton) {
  var 未登录红包弹窗位置 = FF([{ text: "登录后可领取", region: [0, 0, device.width, device.height] }, { text: "開", region: [0, 0, device.width, device.height] }], inputton);
  if (未登录红包弹窗位置.success) {
    utils.log("领取登录红包");
    sleep(1000);
    var 打开红包位置 = 未登录红包弹窗位置.rigion.find((item) =>
      item.text.includes("開")
    ).center;
    HID.mouseClick(打开红包位置[0], 打开红包位置[1]);
    sleep(3000);
    return true;
  }
}
//正常浏览会出现的广告弹窗
function 广告弹窗(inputton, yoloinputton) {
  var 弹窗X位置 = yoloinputton
  if (弹窗X位置) {
    if (弹窗X位置.x >= device.width * 0.07 && 弹窗X位置.x <= device.width && 弹窗X位置.y >= device.height * 0.15 && 弹窗X位置.y <= device.height * 0.44) {
      let 界面判断 = FW("开宝箱得金币", inputton, 0, device.height * 0.8, device.width, device.height);
      let 界面倒计时 = FF([{ text: "时", region: [0, device.height * 0.8, device.width, device.height] }, { text: "分", region: [0, device.height * 0.8, device.width, device.height] }, { text: "秒", region: [0, device.height * 0.8, device.width, device.height] }], inputton);
      if (界面判断 || 界面倒计时.success) {
        utils.log("当前不在广告界面");
      } else {
        utils.log("关闭运行中广告弹窗");
        sleep(500);
        HID.mouseClick(弹窗X位置.x, 弹窗X位置.y);
        sleep(1000);
        return true;
        // if (界面倒计时.success) {
        //   utils.log("当前不在广告界面");
        // } else {
        // }
      }
    }
  } else {
    let 弹窗跳过位置 = FW("跳过", inputton, device.width * 0.07, device.height * 0.15, device.width, device.height * 0.44);
    if (弹窗跳过位置) {
      sleep(500);
      utils.log("关闭运行中跳过弹窗");
      HID.mouseClick(弹窗跳过位置.x, 弹窗跳过位置.y);
      sleep(1000);
      return true;
    }
  }
}
//app的登录界面
function 登录界面(inputton, yoloinputton) {
  var 登录界面位置 = FF([{ text: "微信登录", region: [0, device.height / 2, device.width, device.height] }, { text: "支付宝登录", region: [0, device.height / 2, device.width, device.height] }, { text: "已阅读", region: [0, device.height / 2, device.width, device.height] }], inputton);
  if (登录界面位置.success) {
    var 同意协议位置 = 登录界面位置.rigion.find((item) =>
      item.text.includes("已阅读")
    ).center;
    utils.log("已阅读协议");
    sleep(500);
    HID.mouseClick(同意协议位置[0] - 100, 同意协议位置[1]);
    sleep(500);
    var 微信登录位置 = 登录界面位置.rigion.find((item) =>
      item.text.includes("微信登录")
    ).center;
    utils.log("微信登录");
    sleep(500);
    HID.mouseClick(微信登录位置[0], 微信登录位置[1]);
    sleep(5000);
  }
}
//退出提现界面
function 退出提现界面(inputton, yoloinputton) {
  var 是否处在提现界面 = FF([{ text: "微信", region: [0, device.height * 0.3, device.width, device.height] }, { text: "立即提现", region: [0, device.height * 0.5, device.width, device.height] }], inputton);
  if (是否处在提现界面.success) {
    utils.log("退出提现界面");
    HID.keyBack();
    return true;
  }
}
//打开APP
function 打开APP() {
  launchPackage(APP_PACKAGE_NAME);
  sleep(2000);
}
//退出APP
function 退出APP() {
  let 机器型号 = device.brand.toUpperCase();
  if (机器型号 == "HONOR" || 机器型号 == "HUAWEI") {
    HID.keyHome();
    sleep(2000);
    HID.keyRecent();
    sleep(3000);
    for (let i = 0; i < 5; i++) {
      let 机器型号垃圾桶 = 全屏识别指定yoloTrash();
      if (机器型号垃圾桶 && 机器型号垃圾桶.x >= 0 && 机器型号垃圾桶.x <= device.width && 机器型号垃圾桶.y >= device.height * 0.7 && 机器型号垃圾桶.y <= device.height) {
        sleep(1000);
        HID.mouseClick(机器型号垃圾桶.x, 机器型号垃圾桶.y);
        utils.log("退出APP");
        break;
      } else {
        utils.log("查找关闭任务界面");
        HID.keyRecent();
        sleep(3000);
      }
    }
  } else if (机器型号 == "REDMI" || 机器型号 == "VIVO") {
    HID.keyHome();
    sleep(2000);
    HID.keyRecent();
    sleep(3000);
    for (let i = 0; i < 5; i++) {
      let 机型型号X = yolofindOne("2", ["X"], [0, device.height * 0.83, device.width, device.height], { prob: 0.3, Nms: 0.45, size: 960 });
      if (机型型号X) {
        sleep(1000);
        HID.mouseClick(机型型号X.x, 机型型号X.y);
        utils.log("关闭APP");
        break;
      } else {
        utils.log("查找关闭任务界面");
        HID.keyRecent();
        sleep(3000);
      }
    }
  } else {
    HID.keyHome();
    sleep(2000);
    HID.keyRecent();
    sleep(3000);
    for (let i = 0; i < 5; i++) {
      let 机器型号OCR = 识别全屏OCR();
      let 查找清除按钮 = FWW("清除", 机器型号OCR, 0, device.height * 0.7, device.width, device.height);
      if (查找清除按钮) {
        sleep(1000);
        HID.mouseClick(查找清除按钮.x, 查找清除按钮.y);
        utils.log("清除当前运行APP");
        break;
      } else {
        utils.log("查找关闭任务界面");
        HID.keyRecent();
        sleep(3000);
      }
    }
  }
}
//滑动屏幕,根据页面特征自动向上或者向下滑动
function 滑动屏幕() {
  if (当前滑动方向 == "向下") {
    utils.log("向下滑动");
    HID.mouseSwipe1(random(344, 711), 1292, random(343, 648), 761, 5, 1);
    向下滑动次数 = 向下滑动次数 + 1;
    if (向下滑动次数 >= 7) {
      当前滑动方向 = "向上";
    }
  } else {
    utils.log("向上滑动");
    HID.mouseSwipe1(random(343, 648), 761, random(344, 711), 1292, 5, 1);
    向下滑动次数 = 向下滑动次数 - 1;
    if (向下滑动次数 <= 0) {
      当前滑动方向 = "向下";
    }
  }
}
//在任务界面滑动屏幕
function 任务界面滑动(inputton, yoloinputton) {
  let 退出任务界面位置 = FW(
    "开宝箱得金币", inputton,
    0,
    device.height * 0.8,
    device.width,
    device.height
  );
  if (退出任务界面位置) {
    滑动屏幕()
  } else {
    let 退出任务界面位置计时 = FF([{ text: "时", region: [0, device.height * 0.8, device.width, device.height] }, { text: "分", region: [0, device.height * 0.8, device.width, device.height] }, { text: "秒", region: [0, device.height * 0.8, device.width, device.height] }], inputton);
    if (退出任务界面位置计时.success) {
      滑动屏幕()
    }
  }
}
//功能函数////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
/**
 * 在屏幕上查找第一个指定标签
 * @param {string} yoloName - 使用的模型名称
 * @param {string[]} labels - 要查找的标签数组
 * @param {number[]} [region] - 识别区域[x,y,width,height],默认全屏
 * @param {Object} [config] - 其他配置参数
 * @returns {{x:number,y:number}|null} 找到的第一个标签位置,未找到返回null
 */
function yolofindOne(yoloName, labels, region, config) {
  config = config || {}
  region = region || [0, 0, $device.width, $device.height];
  // var bbox = YOLO.detect(captureScreen(), { prob: config.prob || 0.3, Nms: config.Nms || 0.45, imageSize: config.size || 640, yoloName: yoloName || '2' })
  var bbox = YOLO.detect(captureScreen(), config.prob || 0.3, config.Nms || 0.45, config.size || 680, yoloName || '2')
  var filterBbox = bbox.filter((e) => {
    var x = e.x1 + (e.x2 - e.x1) / 2;
    var y = e.y1 + (e.y2 - e.y1) / 2;
    return (
      labels.includes(e.label) &&
      x > region[0] &&
      x < region[2] &&
      y > region[1] &&
      y < region[3]
    );
  });
  // utils.log(filterBbox);
  if (filterBbox.length === 0) {
    return null;
  }
  return {
    x: filterBbox[0].x1 + (filterBbox[0].x2 - filterBbox[0].x1) / 2,
    y: filterBbox[0].y1 + (filterBbox[0].y2 - filterBbox[0].y1) / 2,
  };
};
///////////
function 识别全屏OCR() {
  var ppOCR = $plugins.load("com.daowuya.ppocrv3");
  ppOCR.init(false);
  var confidence = 0.3;
  var range = [];// 识别的范围(相对于传入的图片)，[x1, y1, x2, y2]，空数组则代表全图识别
  var scale = 1; // 图片宽高放大倍数，1代表不放大，小于1默认为1
  var result = ppOCR.ocr(captureScreen().bitmap, confidence, range, scale);
  ppOCR.exit();
  return result;
}
function 识别全屏yoloX() {
  return yolofindOne("2", ["X"], false, { prob: 0.3, Nms: 0.45, size: 960 });
}
function 全屏识别指定yoloTrash() {
  return yolofindOne("trash", ["trash"], false, { prob: 0.9, Nms: 0.45, size: 680 });
}
//查找文字判断多个预选的文字是否在预定的区域内
function FF(searchs, rigion) {
  var success = searchs.every((target) => {
    return rigion.some((item) => {
      return (item.text.includes(target.text) && item.center[0] >= target.region[0] && item.center[0] <= target.region[2] && item.center[1] >= target.region[1] && item.center[1] <= target.region[3]);
    });
  });
  return {
    success, rigion: rigion.filter((item) => searchs.find((i) => item.text.includes(i.text))),
  };
}
//查找指定的文字是否在预定的区域内
//查找指定的文字是否在预定的区域内
function FW(Word, KKresult, XTOP, YTOP, XBOTTOM, YBOTTOM) {
  var result = KKresult;
  var resultfn = result.filter((item) =>
    item.text.includes(Word) &&
    item.center[0] >= XTOP &&
    item.center[0] <= XBOTTOM &&
    item.center[1] >= YTOP &&
    item.center[1] <= YBOTTOM
  ).sort((a, b) => a.center[0] - b.center[0]).sort((a, b) => a.center[1] - b.center[1]);
  if (resultfn.length > 0) {
    var [x, y] = resultfn[0].center;
    return { x, y, text: resultfn[0].text, region: resultfn[0].region[2] };
  } return null;
}
//查找指定的文字是否在预定的区域内绝对相等
function FWW(Word, YYresult, XTOP, YTOP, XBOTTOM, YBOTTOM) {
  var result = YYresult;
  var resultfn = result.filter((item) =>
    item.text === Word &&
    item.center[0] >= XTOP &&
    item.center[0] <= XBOTTOM &&
    item.center[1] >= YTOP &&
    item.center[1] <= YBOTTOM
  ).sort((a, b) => a.center[0] - b.center[0]).sort((a, b) => a.center[1] - b.center[1]);
  if (resultfn.length > 0) {
    var [x, y] = resultfn[0].center;
    return { x, y, text: resultfn[0].text, region: resultfn[0].region[2] };
  }
  return null;
}
///////////////////////////
function 跳过最左边是否有数字(inputton, yoloinputton) {
  let 判断跳过的坐标 = FW("跳过", inputton, 0, 0, device.width, device.height * 0.2);
  if (判断跳过的坐标) {
    let validItems = inputton.filter(item => item.center[1] < 判断跳过的坐标.y + 30 && item.center[1] > 判断跳过的坐标.y - 30);
    let leftmostItem = validItems.reduce((prev, curr) => curr.center[0] < prev.center[0] ? curr : prev, validItems[0]);
    return leftmostItem.text;
  }
  return 0;
}
//命名配置文件的功能
function getCurrentDateYyyyMmDd() {
  const now = new Date();
  const year = now.getFullYear();
  const month = (now.getMonth() + 1).toString().padStart(2, "0"); // 月份从0开始
  const day = now.getDate().toString().padStart(2, "0");
  return `${year}${month}${day}`;
}
//读取TXT文件指定行
function readSpecificLine(filePath, lineNumber) {
  let writer = files.open(filePath, "r");
  let content = writer.read();
  let lines = content.split("\n");
  if (lineNumber < 1 || lineNumber > lines.length) {
    writer.close();
    return null;
  }
  writer.close();
  return lines[lineNumber - 1].trim();
}
//写入TXT文件指定行
function writeToSpecificLine(filePath, lineNumber, newContent) {
  let file = open(filePath, "r");
  let lines = file.readlines();
  file.close();
  if (lineNumber < 1 || lineNumber > lines.length + 1) {
    return;
  }
  if (lineNumber <= lines.length) {
    lines[lineNumber - 1] = newContent;
  } else {
    return;
  }
  file = open(filePath, "w");
  file.writelines(lines);
  file.close();
}
//获取时间倒计时
function timeStringToSeconds(timeStr) {
  let match = timeStr.match(/(?:(\d+)时)?(?:(\d+)分)?(?:(\d+)秒)?/);
  if (!match) return 0;
  let hours = parseInt(match[1] || 0);
  let minutes = parseInt(match[2] || 0);
  let seconds = parseInt(match[3] || 0);
  return hours * 3600 + minutes * 60 + seconds;
}
//任务功能列表
function 瓜分金币任务() {
  var 瓜分金币按钮位置;
  var 寻找瓜分金币按钮位置 = false;
  while (寻找瓜分金币按钮位置 == false) {
    if (Date.now() - startTime > duration * 1000 * 60) {
      return;
    }
    var 瓜分金币yoloX识别结果;
    var 瓜分金币识别结果;
    for (let i = 0; i < 15; i++) {
      打开APP();
      瓜分金币yoloX识别结果 = 识别全屏yoloX();
      瓜分金币识别结果 = 识别全屏OCR();
      var 瓜分金币按钮位置 = FW("去瓜分金币", 瓜分金币识别结果, device.width * 0.64, device.height * 0.09, device.width, device.height * 0.27);
      if (瓜分金币按钮位置) {
        utils.log("去瓜分金币");
        sleep(500);
        HID.mouseClick(瓜分金币按钮位置.x, 瓜分金币按钮位置.y);
        sleep(5000);
        创建任务配置文件();
        writeToSpecificLine("/sdcard/辣椒极速版/config" + getCurrentDateYyyyMmDd() + ".txt", 1, "去瓜分金币次数 = " + (Number(去瓜分金币次数) + 1))
        寻找瓜分金币按钮位置 = true;
        sleep(5000);
        广告模块();
        break;
      } else {
        if (观看视频领取奖励(瓜分金币识别结果, 瓜分金币yoloX识别结果)) {
          sleep(500);
        } else {
          if (红包计时(瓜分金币识别结果, 瓜分金币yoloX识别结果)) {
            sleep(500)
          } else {
            if (广告弹窗(瓜分金币识别结果, 瓜分金币yoloX识别结果)) {
              sleep(500);
            } else {
              if (退出提现界面(瓜分金币识别结果, 瓜分金币yoloX识别结果)) {
                sleep(500);
              } else {
                sleep(500);
              }
            }
          }
        }
      }
    }
    if (!瓜分金币按钮位置) {
      utils.submitScreenshots(captureScreen(), "辣椒极速版执行瓜分金币任务异常");
      退出APP();
      sleep(2000);
      打开APP();
    }
  }
}
//任务观看小视频
function 观看小视频任务() {
  var 观看小视频任务位置;
  var 观看小视频任务按钮位置 = false;
  while (观看小视频任务按钮位置 == false) {
    if (Date.now() - startTime > duration * 1000 * 60) {
      return;
    }
    var 观看小视频yoloX识别结果;
    var 观看小视频识别结果;
    for (let i = 0; i < 15; i++) {
      打开APP();
      观看小视频yoloX识别结果 = 识别全屏yoloX();
      观看小视频识别结果 = 识别全屏OCR();
      var 观看小视频任务位置 = FF([{ text: "观看小视频", region: [0, 0, device.width, device.height] }, { text: "去赚钱", region: [0, 0, device.width, device.height] }], 观看小视频识别结果);
      if (观看小视频任务位置.success) {
        let 观看小视频任务位置按钮 = 观看小视频任务位置.rigion.find((item) => item.text.includes("去赚钱")).center;
        utils.log("观看小视频");
        sleep(500);
        HID.mouseClick(观看小视频任务位置按钮[0], 观看小视频任务位置按钮[1]);
        sleep(5000);
        创建任务配置文件();
        writeToSpecificLine("/sdcard/辣椒极速版/config" + getCurrentDateYyyyMmDd() + ".txt", 3, "观看小视频次数 = " + (Number(观看小视频次数) + 1))
        观看小视频任务按钮位置 = true;
        广告模块();
        break;
      } else {
        if (观看视频领取奖励(观看小视频识别结果, 观看小视频yoloX识别结果)) {
          sleep(500);
        } else {
          if (红包计时(观看小视频识别结果, 观看小视频yoloX识别结果)) {
            sleep(500);
          } else {
            if (任务界面滑动(观看小视频识别结果, 观看小视频yoloX识别结果)) {
              sleep(500);
            } else {
              if (退出提现界面(观看小视频识别结果, 观看小视频yoloX识别结果)) {
                sleep(500);
              } else {
                sleep(500);
              }
            }
          }
        }
      }
    }
    if (!观看小视频任务位置.success) {
      utils.submitScreenshots(captureScreen(), "辣椒极速版执行小视频任务异常");
      退出APP();
      sleep(2000);
      打开APP();
    }
  }
}
//开宝箱任务
function 开宝箱任务() {
  var 寻找结果 = 0;
  while (寻找结果 == 0) {
    if (Date.now() - startTime > duration * 1000 * 60) {
      return;
    }
    var 任务界面位置;
    var 任务界面位置计时;
    var 开宝箱yoloX识别结果;
    var 开宝箱识别结果;
    for (let i = 0; i < 15; i++) {
      打开APP();
      开宝箱yoloX识别结果 = 识别全屏yoloX();
      开宝箱识别结果 = 识别全屏OCR();
      任务界面位置 = FW("开宝箱得金币", 开宝箱识别结果, 0, device.height * 0.8, device.width, device.height);
      if (任务界面位置) {
        if (每日金蛋挑战次数 < 6) {
          if (收金币(开宝箱识别结果, 开宝箱yoloX识别结果)) {
            sleep(500);
          } else {
            utils.log("点击宝箱");
            HID.mouseClick(任务界面位置.x, 任务界面位置.y);
            sleep(2000);
            寻找结果 = 1;
          }
        } else {
          utils.log("点击宝箱");
          HID.mouseClick(任务界面位置.x, 任务界面位置.y);
          sleep(2000);
          寻找结果 = 1;
        }
        break;
      } else {
        任务界面位置计时 = FF([{ text: "时", region: [0, device.height * 0.8, device.width, device.height] }, { text: "分", region: [0, device.height * 0.8, device.width, device.height] }, { text: "秒", region: [0, device.height * 0.8, device.width, device.height] }], 开宝箱识别结果);
        if (任务界面位置计时.success) {
          开宝箱倒计时 = 600 * 1000 + Date.now();
          utils.log("宝箱进入倒计时");
          收金币(开宝箱识别结果, 开宝箱yoloX识别结果);
          寻找结果 = 1;
          break;
        } else {
          if (观看视频领取奖励(开宝箱识别结果, 开宝箱yoloX识别结果)) {
            sleep(500);
          } else {
            if (红包计时(开宝箱识别结果, 开宝箱yoloX识别结果)) {
              sleep(500);
            } else {
              if (广告弹窗(开宝箱识别结果, 开宝箱yoloX识别结果)) {
                sleep(500);
              } else {
                if (退出提现界面(开宝箱识别结果, 开宝箱yoloX识别结果)) {
                  sleep(500);
                } else {
                  sleep(500);
                }
              }
            }
          }
        }
      }
    }
    if (!任务界面位置 && !任务界面位置计时.success) {
      utils.submitScreenshots(captureScreen(), "辣椒极速版执行宝箱任务异常");
      退出APP();
      sleep(2000);
      打开APP();
    }
  }
}
//刷视频任务
function 随机刷视频() {
  var 结果 = 0;
  while (结果 == 0) {
    if (Date.now() - startTime > duration * 1000 * 60) {
      return;
    }
    var 主界面位置;
    var 任务彩蛋大奖位置;
    var 随机刷视频yoloX识别结果;
    var 随机刷视频识别结果;
    for (let i = 0; i < 15; i++) {
      打开APP();
      随机刷视频yoloX识别结果 = 识别全屏yoloX();
      随机刷视频识别结果 = 识别全屏OCR();
      主界面位置 = FF([{ text: "首页", region: [0, 0, device.width, device.height] }, { text: "我的", region: [0, 0, device.width, device.height] }, { text: "/6", region: [0, 0, device.width, device.height] }], 随机刷视频识别结果);
      if (主界面位置.success) {
        结果 = 1;
        utils.log("正在刷视频");
        let 随机滑动 = random(0, 3);
        if (随机滑动 == 0) {
          HID.mouseSwipe1(random(344, 711), 1292, random(343, 648), 300, 5, 1);
        }
        break;
      } else {
        任务彩蛋大奖位置 = FW("彩蛋大奖", 随机刷视频识别结果, 0, 0, device.width * 0.5, device.height);
        if (任务彩蛋大奖位置) {
          结果 = 1;
          utils.log("正在刷视频");
          let 随机滑动 = random(0, 3);
          if (随机滑动 == 0) {
            HID.mouseSwipe1(random(344, 711), 1292, random(343, 648), 761, 5, 1);
          }
          break;
        } else {
          if (观看视频领取奖励(随机刷视频识别结果, 随机刷视频yoloX识别结果)) {
            sleep(500);
          } else {
            if (广告弹窗(随机刷视频识别结果, 随机刷视频yoloX识别结果)) {
              sleep(500);
            } else {
              if (退出任务界面(随机刷视频识别结果, 随机刷视频yoloX识别结果)) {
                sleep(500);
              } else {
                if (点击底部首页按钮(随机刷视频识别结果, 随机刷视频yoloX识别结果)) {
                  sleep(500);
                } else {
                  if (退出提现界面(随机刷视频识别结果, 随机刷视频yoloX识别结果)) {
                    sleep(500);
                  } else {
                    sleep(500);
                  }
                }
              }
            }
          }
        }
      }
    }
    if (!主界面位置.success && !任务彩蛋大奖位置) {
      utils.submitScreenshots(captureScreen(), "辣椒极速版执行刷视频任务异常");
      退出APP();
      sleep(2000);
      打开APP();
    }
  }
}
//广告模块
////////////////////////////////////////////////(注意:识别是都在广告页面根据当前app修改)
function 广告模块() {
  var 广告模块识别结果;
  var 广告模块yoloX识别结果;
  for (广告循环次数 = 0; 广告循环次数 < 20; 广告循环次数++) {
    if (Date.now() - startTime > duration * 1000 * 60) {
      return;
    }
    打开APP();
    utils.log("进入广告模块正在处理");
    广告模块yoloX识别结果 = 识别全屏yoloX();
    sleep(100);
    广告模块识别结果 = 识别全屏OCR();
    //广告授权流程
    let 广告授权 = FF([{ text: "权限申请", region: [0, device.height * 0.3, device.width, device.height * 0.5] }, { text: "拒绝", region: [0, device.height * 0.3, device.width, device.height * 0.7] }, { text: "同意去开启", region: [0, device.height * 0.3, device.width, device.height * 0.7] }], 广告模块识别结果);
    if (广告授权.success) {
      utils.log("关闭个性化广告权限");
      let 拒绝按钮位置 = 广告授权.rigion.find((item) =>
        item.text.includes("拒绝")
      ).center;
      HID.mouseClick(拒绝按钮位置[0], 拒绝按钮位置[1]);
      sleep(1000);
    } else {
      //判断是否还处在广告内,根据当前app修改
      var 判断是否在主界面 = FF([{ text: "首页", region: [0, device.height * 0.8, device.width, device.height], }, { text: "热门", region: [0, device.height * 0.8, device.width, device.height], }, { text: "发现", region: [0, device.height * 0.8, device.width, device.height], }, { text: "我的", region: [0, device.height * 0.8, device.width, device.height] }], 广告模块识别结果);
      var 判断是否在任务界面 = FW("开宝箱得金币", 广告模块识别结果, 0, device.height * 0.8, device.width, device.height);
      var 判断是否在任务界面倒计时 = FF([{ text: "时", region: [0, device.height * 0.8, device.width, device.height] }, { text: "分", region: [0, device.height * 0.8, device.width, device.height] }, { text: "秒", region: [0, device.height * 0.8, device.width, device.height] }], 广告模块识别结果);
      var 判断是否在提现界面 = FF([{ text: "微信", region: [0, device.height * 0.3, device.width, device.height] }, { text: "立即提现", region: [0, device.height * 0.5, device.width, device.height] }], 广告模块识别结果);
      //判断是否还处在广告内,根据当前app修改
      if (判断是否在主界面.success || 判断是否在任务界面 || 判断是否在任务界面倒计时.success || 判断是否在提现界面.success) {
        utils.log("广告模块调用结束");
        return;
      } else {
        if (再看一个获取更多奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
          sleep(500);
        } else if (我要直接拿奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
          sleep(500);
        } else if (抓住奖励机会(广告模块识别结果, 广告模块yoloX识别结果)) {
          sleep(500);
        } else if (留下看看(广告模块识别结果, 广告模块yoloX识别结果)) {
          sleep(500);
        } else if (放弃福利(广告模块识别结果, 广告模块yoloX识别结果)) {
          sleep(500);
        } else if (去领取奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
          sleep(500);
        } else if (残忍离开(广告模块识别结果, 广告模块yoloX识别结果)) {
          sleep(500);
        } else if (返回继续体验(广告模块识别结果, 广告模块yoloX识别结果)) {
          sleep(500);
        } else if (进入微信程序(广告模块识别结果, 广告模块yoloX识别结果)) {
          sleep(500);
        } else if (去下载拿奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
          sleep(500);
        } else if (查看广告详情(广告模块识别结果, 广告模块yoloX识别结果)) {
          sleep(500);
        } else if (继续观看(广告模块识别结果, 广告模块yoloX识别结果)) {
          sleep(500);
        } else if (去看下载领取奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
          sleep(500);
        } else if (正在逛街(广告模块识别结果, 广告模块yoloX识别结果)) {
          sleep(500);
        } else {
          广告退出(广告模块识别结果, 广告模块yoloX识别结果);
        }
      }
    }
    sleep(500);
  }
  utils.log("广告模块循环结束");
}
//广告子功能
//寻找跳过和X
function 广告退出(inputton, yoloinputton) {
  var 跳过位置 = 跳过(inputton, yoloinputton);
  if (跳过位置) {
    var 读取计时 = 读秒(inputton, 0, 跳过位置.y - 40, device.width, 跳过位置.y + 40);
    var 读取计时左 = 读秒(inputton, device.width * 0.06, device.height * 0.09, device.width * 0.37, device.height * 0.26);
    utils.log("右边计时:" + 读取计时, "左边计时:" + 读取计时左);
    if (读取计时 || 读取计时左) {
      if (yoloinputton) {
        let 右下角是否有X = yoloinputton
        if (右下角是否有X.x >= device.width * 0.7 && 右下角是否有X.x <= device.width && 右下角是否有X.y >= device.height * 0.6 && 右下角是否有X.y <= device.height * 0.9) {
          utils.log("关闭广告中右下角退出按钮");
          HID.mouseClick(右下角是否有X.x, 右下角是否有X.y);
          sleep(1000);
        }
      } else {
        let 是否需要点击 = 点击广告可领取(inputton, yoloinputton);
        let 是否去体验广告 = 体验可领取奖励(inputton, yoloinputton);
        if (是否去体验广告) {
          utils.log("去体验可领取奖励");
          HID.mouseClick(device.width * 0.5, device.height * 0.5);
          sleep(1000);
          HID.keyBack();
          关闭快应用广告(20000)
        } else if (是否需要点击) {
          utils.log("点击广告可领取奖励");
          HID.mouseClick(device.width * 0.5, device.height * 0.9);
          sleep(1000);
          HID.keyBack();
          关闭快应用广告(5000)
        } else {
          utils.log("广告播放中等待关闭");
          sleep(500);
        }
      }
    } else {
      var 判断右边数字 = 跳过最左边是否有数字(inputton, yoloinputton);
      utils.log("左上计时:" + 判断右边数字);
      if (判断右边数字.match(/\d+/g)) {
        if (yoloinputton) {
          let 右下角是否有X = yoloinputton
          if (右下角是否有X.x >= device.width * 0.7 && 右下角是否有X.x <= device.width && 右下角是否有X.y >= device.height * 0.6 && 右下角是否有X.y <= device.height * 0.9) {
            utils.log("关闭广告中右下角弹弹窗");
            HID.mouseClick(右下角是否有X.x, 右下角是否有X.y);
            sleep(判断右边数字.match(/\d+/g)[0] * 1000);
          }
        } else {
          utils.log("广告播放中继续等待");
          sleep(500);
        }
      } else {
        let 右下角是否有X = yoloinputton
        let 是否需要点击 = 点击广告可领取(inputton, yoloinputton);
        let 是否去体验广告 = 体验可领取奖励(inputton, yoloinputton);
        if (是否去体验广告) {
          utils.log("去体验可领取奖励");
          HID.mouseClick(device.width * 0.5, device.height * 0.5);
          sleep(1000);
          HID.keyBack();
          关闭快应用广告(20000)
        } else if (是否需要点击) {
          utils.log("点击广告可领取奖励");
          HID.mouseClick(device.width * 0.5, device.height * 0.9);
          sleep(1000);
          HID.keyBack();
          关闭快应用广告(5000)
        } else if (右下角是否有X && 右下角是否有X.x >= device.width * 0.7 && 右下角是否有X.x <= device.width && 右下角是否有X.y >= device.height * 0.6 && 右下角是否有X.y <= device.height * 0.9) {
          utils.log("发现右下角弹窗");
          HID.mouseClick(右下角是否有X.x, 右下角是否有X.y);
          sleep(30000);
        } else {
          utils.log("跳过广告");
          HID.mouseClick(跳过位置.region - 20, 跳过位置.y);
          sleep(500);
          HID.keyBack();
          sleep(2000);
        }
      }
    }
  } else {
    var 右上X位置 = 右上角X(inputton, yoloinputton);
    if (右上X位置) {
      var 读取时间 = 读秒(inputton, 0, 右上X位置.y - 40, device.width, 右上X位置.y + 40);
      if (读取时间) {
        utils.log("广告播放中等待关闭");
        sleep(500);
      } else {
        let 界面判断 = FW("开宝箱得金币", inputton, 0, device.height * 0.8, device.width, device.height);
        let 界面倒计时 = FF([{ text: "时", region: [0, device.height * 0.8, device.width, device.height] }, { text: "分", region: [0, device.height * 0.8, device.width, device.height] }, { text: "秒", region: [0, device.height * 0.8, device.width, device.height] }], inputton);
        if (界面判断 || 界面倒计时.success) {
          utils.log("当前不在广告界面");
        } else {
          utils.log("关闭广告");
          HID.mouseClick(右上X位置.x, 右上X位置.y);
          sleep(500);
          HID.keyBack();
          sleep(2000);
        }
      }
    } else {
      HID.keyBack();
      sleep(1000);

    }
  }
}
/////////////
function 再看一个获取更多奖励(inputton, yoloinputton) {
  var 再看一个获取更多奖励按钮 = FW("再看一个获取更多奖励", inputton, 0, device.height * 0.5, device.width, device.height * 0.9);
  if (再看一个获取更多奖励按钮) {
    HID.mouseClick(再看一个获取更多奖励按钮.x, 再看一个获取更多奖励按钮.y);
    sleep(500);
    utils.log("再看一个获取更多奖励");
    return true;
  }
}
//
function 我要直接拿奖励(inputton, yoloinputton) {
  var 我要直接拿奖励按钮 = FW("我要直接", inputton, 0, device.height * 0.5, device.width, device.height * 0.8);
  if (我要直接拿奖励按钮) {
    if (yoloinputton) {
      if (yoloinputton.x >= 我要直接拿奖励按钮.x - 241 && yoloinputton.x <= 我要直接拿奖励按钮.x && yoloinputton.y >= 我要直接拿奖励按钮.y, + 400 && yoloinputton.y <= 我要直接拿奖励按钮.y + 500) {
        utils.log("关闭直接拿奖励");
        HID.mouseClick(yoloinputton.x, yoloinputton.y);
        广告循环次数 = 0
        return true;
      }
    }
    var 检测时间 = FW("自动放弃", inputton, 我要直接拿奖励按钮.x - 241, 我要直接拿奖励按钮.y, 我要直接拿奖励按钮.x + 400, 我要直接拿奖励按钮.y + 300);
    if (检测时间) {
      if (检测时间.text.match(/\d+/g)) {
        sleep(检测时间.text.match(/\d+/g)[0] * 1000 + 5000)
        广告循环次数 = 0
        return true;
      } else {
        广告循环次数 = 0
        return true;
      }
    } else {
      let 右上角跳过 = 跳过(inputton, yoloinputton);
      if (右上角跳过) {
        let 离开时间 = 读秒(inputton, 0, 右上角跳过.y - 40, device.width, 右上角跳过.y + 40);
        if (离开时间) {
          utils.log("我要直接拿奖励");
          HID.mouseClick(我要直接拿奖励按钮.x, 我要直接拿奖励按钮.y);
          广告循环次数 = 0
          sleep(3000);
          关闭快应用广告(离开时间 * 1000 + 2000);
          return true;
        } else {
          utils.log("我要直接拿奖励");
          HID.mouseClick(我要直接拿奖励按钮.x, 我要直接拿奖励按钮.y);
          广告循环次数 = 0
          sleep(3000);
          关闭快应用广告(5000);
          return true;
        }
      } else {
        utils.log("我要直接拿奖励");
        HID.mouseClick(我要直接拿奖励按钮.x, 我要直接拿奖励按钮.y);
        广告循环次数 = 0
        sleep(3000);
        关闭快应用广告(5000);
        return true;
      }
    }
  }
  return null;
}
//
function 抓住奖励机会(inputton, yoloinputton) {
  var 抓住奖励机会按钮 = FF([{ text: "抓住奖励机会", region: [0, device.height / 2, device.width, device.height] }, { text: "放弃奖励离开", region: [0, device.height / 2, device.width, device.height] }], inputton);
  if (抓住奖励机会按钮.success) {
    广告循环次数 = 0
    utils.log("抓住奖励机会");
    let 按钮位置 = 抓住奖励机会按钮.rigion.find((item) =>
      item.text.includes("抓住奖励机会")
    ).center;
    HID.mouseClick(按钮位置[0], 按钮位置[1]);
    sleep(1000);
    return true;
  }
}
//
function 继续观看(inputton, yoloinputton) {
  var 继续观看按钮位置 = FWW("继续观看", inputton, 0, device.height / 2, device.width, device.height * 0.9);
  if (继续观看按钮位置) {
    utils.log("继续观看");
    广告循环次数 = 0
    HID.mouseClick(继续观看按钮位置.x, 继续观看按钮位置.y);
    sleep(1000);
    return true;
  }
}
//
function 放弃福利(inputton, yoloinputton) {
  var 放弃福利按钮位置 = FW("放弃福利", inputton, 0, device.height / 2, device.width, device.height * 0.9);
  if (放弃福利按钮位置) {
    广告循环次数 = 0
    utils.log("放弃福利");
    HID.mouseClick(放弃福利按钮位置.x, 放弃福利按钮位置.y);
    sleep(1000);
    return true;
  }
}
//
function 留下看看(inputton, yoloinputton) {
  var 留下看看按钮位置 = FW("留下看看", inputton, 0, device.height / 2, device.width, device.height * 0.9);
  if (留下看看按钮位置) {
    广告循环次数 = 0
    utils.log("留下看看");
    HID.mouseClick(留下看看按钮位置.x, 留下看看按钮位置.y);
    sleep(3000);
    return true;
  }
}
//
function 残忍离开(inputton, yoloinputton) {
  var 残忍离开按钮位置 = FW("残忍离开", inputton, 0, device.height / 2, device.width, device.height * 0.9);
  if (残忍离开按钮位置) {
    广告循环次数 = 0
    utils.log("残忍离开");
    HID.mouseClick(残忍离开按钮位置.x, 残忍离开按钮位置.y);
    sleep(1000);
    return true;
  }
}
//
function 去领取奖励(inputton, yoloinputton) {
  var 去领取奖励广告 = FF([{ text: "去领取奖励", region: [0, device.height / 2, device.width, device.height] }, { text: "坚持退出", region: [0, device.height / 2, device.width, device.height] }], inputton);
  if (去领取奖励广告.success) {
    utils.log("去领取奖励");
    let 按钮位置 = 去领取奖励广告.rigion.find((item) =>
      item.text.includes("去领取奖励")
    ).center;
    广告循环次数 = 0
    HID.mouseClick(按钮位置[0], 按钮位置[1]);
    sleep(1000);
    return true;
  }
}
//
function 返回继续体验(inputton, yoloinputton) {
  var 返回继续体验广告 = FW("返回继续体验", inputton, 0, device.height / 2, device.width, device.height * 0.9);
  if (返回继续体验广告) {
    let 右上角跳过 = 跳过(inputton, yoloinputton);
    if (右上角跳过) {
      let 离开时间 = 读秒(inputton, 0, 右上角跳过.y - 40, device.width, 右上角跳过.y + 40);
      if (离开时间) {
        utils.log("返回继续体验");
        HID.mouseClick(返回继续体验广告.x, 返回继续体验广告.y);
        广告循环次数 = 0
        sleep(5000);
        关闭快应用广告(离开时间 * 1000 + 2000);
        return true;
      } else {
        return false;
      }
    }
    return false;
  }
}
//
function 进入微信程序(inputton, yoloinputton) {
  var 进入微信程序广告 = FW("进入微信小", inputton, 0, device.height / 2, device.width, device.height * 0.9);
  if (进入微信程序广告) {
    utils.log("进入微信小程序试玩");
    let 离开时间 = 读秒(inputton, 0, 0, device.width, device.width * 0.3);
    if (离开时间) {
      HID.mouseClick(进入微信程序广告.x, 进入微信程序广告.y);
      广告循环次数 = 0
      sleep(2000);
      关闭快应用广告(离开时间 * 1000 + 2000);
      return true;
    } else {
      return false;
    }
  }
  return false;
}
//
function 查看广告详情(inputton, yoloinputton) {
  var 进入查询广告 = FW("查看广告详情", inputton, 0, device.height / 2, device.width, device.height * 0.9);
  if (进入查询广告) {
    utils.log("查看广告详情");
    HID.mouseClick(进入查询广告.x, 进入查询广告.y);
    广告循环次数 = 0
    sleep(2000);
    关闭快应用广告(2000);
    return true;
  }
  return false;
}
//
function 右上角X(inputton, yoloinputton) {
  var 右上X位置 = yoloinputton
  if (右上X位置) {
    if (右上X位置.x >= device.width * 0.6 && 右上X位置.x <= device.width && 右上X位置.y >= 0 && 右上X位置.y <= device.height * 0.3) {
      return 右上X位置;
    } else {
      return false;
    }
  }
}
//
function 读秒(inputton, XTOP, YTOP, XBOTTOM, YBOTTOM) {
  let 时间位置 = FW("秒", inputton, XTOP, YTOP, XBOTTOM, YBOTTOM);
  if (时间位置) {
    if (时间位置.text.match(/\d+/g)) {
      return Number(时间位置.text.match(/\d+/g)[0]);
    }
  } else {
    let S = FW("S", inputton, XTOP, YTOP, XBOTTOM, YBOTTOM);
    if (S) {
      if (S.text.match(/\d+/g)) {
        return Number(S.text.match(/\d+/g)[0]);
      }
    } else {
      let s = FW("s", inputton, XTOP, YTOP, XBOTTOM, YBOTTOM);
      if (s) {
        if (s.text.match(/\d+/g)) {
          return Number(s.text.match(/\d+/g)[0]);
        }
      }
    }
  }
  return 0;
}
//
function 跳过(inputton, yoloinputton) {
  var 跳过位置 = FW("跳过", inputton, 0, 0, device.width, device.height * 0.2);
  if (跳过位置) {
    return 跳过位置;
  } else {
    return false;
  }
}
//
function 点击广告可领取(inputton, yoloinputton) {
  let 点击广告可领取位置 = FW("点击广告可领取", inputton, 0, 0, device.width, device.height * 0.3);
  if (点击广告可领取位置) {
    return 点击广告可领取位置;
  }
}
//
function 体验可领取奖励(inputton, yoloinputton) {
  let 体验可领取奖励位置 = FF([{ text: "体验", region: [0, 0, device.width, device.height * 0.3] }, { text: "可", region: [0, 0, device.width, device.height * 0.3] }], inputton);
  if (体验可领取奖励位置.success) {
    return 体验可领取奖励位置;
  }
}
//处理快应用广告,(需要改动,打开APP()功能换成自己的)
function 关闭快应用广告(自定义延迟time) {
  let 机器型号 = device.brand.toUpperCase();
  if (机器型号 == "HONOR" || 机器型号 == "HUAWEI") {
    HID.keyRecent();
    sleep(3000);
    for (let i = 0; i < 15; i++) {
      let 机器型号垃圾桶 = 全屏识别指定yoloTrash();
      if (机器型号垃圾桶 && 机器型号垃圾桶.x >= 0 && 机器型号垃圾桶.x <= device.width && 机器型号垃圾桶.y >= device.height * 0.7 && 机器型号垃圾桶.y <= device.height) {
        sleep(1000);
        utils.log("找到系统功能界面");
        sleep(自定义延迟time);
        utils.log("返回到APP");
        打开APP();
        sleep(1000);
        HID.keyBack();
        break;
      } else {
        utils.log("尝试关闭快应用广告");
        HID.keyRecent();
        sleep(3000);
      }
    }
  } else if (机器型号 == "REDMI" || 机器型号 == "VIVO") {
    HID.keyRecent();
    sleep(3000);
    for (let i = 0; i < 15; i++) {
      let 机型型号X = yolofindOne("2", ["X"], [0, device.height * 0.83, device.width, device.height], { prob: 0.3, Nms: 0.45, size: 960 });
      if (机型型号X) {
        sleep(1000);
        utils.log("找到系统功能界面");
        sleep(自定义延迟time);
        utils.log("返回到APP");
        打开APP();
        sleep(1000);
        HID.keyBack();
        break;
      } else {
        utils.log("尝试关闭快应用广告");
        HID.keyRecent();
        sleep(3000);
      }
    }
  } else {
    HID.keyRecent();
    sleep(3000);
    for (let i = 0; i < 15; i++) {
      let 机器型号OCR = 识别全屏OCR();
      let 查找清除按钮 = FWW("清除", 机器型号OCR, 0, device.height * 0.7, device.width, device.height);
      if (查找清除按钮) {
        sleep(1000);
        utils.log("找到系统功能界面");
        sleep(自定义延迟time);
        utils.log("返回到APP");
        打开APP();
        sleep(1000);
        HID.keyBack();
        break;
      } else {
        utils.log("尝试关闭快应用广告");
        HID.keyRecent();
        sleep(3000);
      }
    }
  }
}
//
function 正在逛街(inputton, yoloinputton) {
  var 查找逛街位置标签;
  查找逛街位置标签 = FW("再逛", inputton, 0, 0, device.width, device.height * 0.3);
  if (查找逛街位置标签) {
    广告循环次数 = 0
    var 是否有弹窗 = yoloinputton;
    if (是否有弹窗) {
      if (是否有弹窗.x >= 0 && 是否有弹窗.x <= device.width && 是否有弹窗.y >= device.height * 0.5 && 是否有弹窗.y <= device.height * 0.9) {
        utils.log("关闭逛街弹窗");
        HID.mouseClick(是否有弹窗.x, 是否有弹窗.y);
        sleep(1000);
        return true;
      }
    } else {
      utils.log("正在广告逛街");
      HID.mouseSwipe1(random(344, 711), 1700, random(343, 648), 466, 3, 2);
      sleep(5000);
      return true;
    }
  }
}
//
function 去下载拿奖励(inputton, yoloinputton) {
  let 去下载按钮 = FW("去下载拿奖励", inputton, 0, device.height / 2, device.width, device.height * 0.9);
  if (去下载按钮) {
    utils.log("去下载拿奖励");
    HID.mouseClick(去下载按钮.x, 去下载按钮.y);
    sleep(1000);
    关闭快应用广告(2000);
    return true;
  }
}
//
function 去看下载领取奖励(inputton, yoloinputton) {
  var 去看下载领取奖励按钮;
  去看下载领取奖励按钮 = FF([{ text: "去看", region: [0, 0, device.width, device.height * 0.2] }, { text: "下载可", region: [0, 0, device.width, device.height * 0.2] }, { text: "秒", region: [0, 0, device.width, device.height * 0.2] }], inputton);
  if (去看下载领取奖励按钮.success) {
    广告循环次数 = 0
    utils.log("等待自动放弃");
    return true;
  }
}
// //提现
function 提现成功() {
  var 提现yoloX识别结果;
  var 提现识别结果;
  for (let i = 0; i < 5; i++) {
    提现yoloX识别结果 = 识别全屏yoloX();
    提现识别结果 = 识别全屏OCR();
    var 是否提现成功 = FWW("提现成功", 提现识别结果, 0, device.height * 0.3, device.width, device.height * 0.8);
    if (是否提现成功) {
      utils.submitScreenshots(captureScreen(), "辣椒极速版提现成功");
      return true;
    } else {
      广告弹窗(提现识别结果, 提现yoloX识别结果)
      sleep(500);
    }
  }
  if (!是否提现成功) {
    return false;
  }
}
// //提现界面
function 提现界面() {
  var 提现界面结果 = 0;
  var 提现界面yoloX识别结果;
  var 提现界面识别结果;
  while (提现界面结果 == 0) {
    var 提现界面位置;
    for (let i = 0; i < 15; i++) {
      提现界面yoloX识别结果 = 识别全屏yoloX();
      提现界面识别结果 = 识别全屏OCR();
      提现界面位置 = FF([{ text: "微信", region: [0, device.height * 0.3, device.width, device.height] }, { text: "立即提现", region: [0, device.height * 0.5, device.width, device.height] }], 提现界面识别结果);
      if (提现界面位置.success) {
        提现界面结果 = 1;
        utils.log("进入到提现界面");
        let 微信按钮 = 提现界面位置.rigion.find((item) => item.text.includes("微信")).center;
        HID.mouseClick(微信按钮[0], 微信按钮[1]);
        sleep(1000);
        let 提现5元 = FWW("5元", 提现界面识别结果, 0, device.height * 0.4, device.width, device.height);
        if (提现5元) {
          utils.log("点击提现5元");
          HID.mouseClick(提现5元.x, 提现5元.y);
          sleep(1000);
          let 立即提现按钮 = 提现界面位置.rigion.find((item) => item.text.includes("立即提现")).center;
          HID.mouseClick(立即提现按钮[0], 立即提现按钮[1]);
          sleep(3000);
          if (提现成功()) {
            utils.log("提现5元成功");
            return 5;
          }
        }
        let 提现1元 = FWW("1.0元", 提现界面识别结果, 0, device.height * 0.4, device.width, device.height);
        if (提现1元) {
          utils.log("点击提现1元");
          HID.mouseClick(提现1元.x, 提现1元.y);
          sleep(1000);
          let 立即提现按钮 = 提现界面位置.rigion.find((item) => item.text.includes("立即提现")).center;
          HID.mouseClick(立即提现按钮[0], 立即提现按钮[1]);
          sleep(3000);
          if (提现成功()) {
            utils.log("提现1元成功");
            return 1;
          }
        }
        let 提现5毛 = FWW("0.5元", 提现界面识别结果, 0, device.height * 0.4, device.width, device.height);
        if (提现5毛) {
          utils.log("点击提现0.5元");
          HID.mouseClick(提现5毛.x, 提现5毛.y);
          sleep(1000);
          let 立即提现按钮 = 提现界面位置.rigion.find((item) => item.text.includes("立即提现")).center;
          HID.mouseClick(立即提现按钮[0], 立即提现按钮[1]);
          sleep(3000);
          if (提现成功()) {
            utils.log("提现0.5元成功");
            return 0.5;
          }
        }
        let 提现3毛 = FWW("0.3元", 提现界面识别结果, 0, device.height * 0.4, device.width, device.height);
        if (提现3毛) {
          utils.log("点击提现0.3元");
          HID.mouseClick(提现3毛.x, 提现3毛.y);
          sleep(1000);
          let 立即提现按钮 = 提现界面位置.rigion.find((item) => item.text.includes("立即提现")).center;
          HID.mouseClick(立即提现按钮[0], 立即提现按钮[1]);
          sleep(3000);
          if (提现成功()) {
            utils.log("提现0.3元成功");
            return 0.3;
          }
        }
        utils.log("提现失败");
        return 0;
      } else {
        if (进入提现界面(提现界面识别结果, 提现界面yoloX识别结果)) {
          sleep(500);
        } else {
          if (观看视频领取奖励(提现界面识别结果, 提现界面yoloX识别结果)) {
            sleep(500);
          } else {
            if (红包计时(提现界面识别结果, 提现界面yoloX识别结果)) {
              sleep(500)
            } else {
              if (广告弹窗(提现界面识别结果, 提现界面yoloX识别结果)) {
                sleep(500);
              }
            }
          }
        }
      }
      sleep(500);
    }
    if (!提现界面位置.success) {
      退出APP();
      sleep(2000);
      打开APP();
    }
  }
}
///////
function 进入提现界面(inputton, yoloinputton) {
  var 进入提现界面按钮 = FF([{ text: "我的金币", region: [0, 0, device.width, device.height * 0.4] }, { text: "去瓜分金币", region: [0, 0, device.width, device.height * 0.4] }], inputton);
  if (进入提现界面按钮.success) {
    utils.log("点击我的金币");
    let 按钮位置 = 进入提现界面按钮.rigion.find((item) =>
      item.text.includes("我的金币")
    ).center;
    HID.mouseClick(按钮位置[0], 按钮位置[1]);
    sleep(5000);
    return true;
  }
}
//导出脚本
module.exports = apprun;