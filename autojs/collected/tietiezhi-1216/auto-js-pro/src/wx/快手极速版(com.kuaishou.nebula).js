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
/* ********************************************************************************************** */
/* 必须：初始化所有工具 */
var { tools, findWordsappoint, detectKeywords, hidClickFirst, getAllOcrWords, clearAll, ocrClick, ocrWord, swipe, init } = require("../../main/modules/dev/wx");
var { utils, storage, } = tools

/* 必须：初始化创建存储系统 */
const installPassword = storage.get("installPassword", ""); // 获取安装密码
const config = storage.get("config", {}); // 获取 @configuration_end 中的配置
const CURRENT_SCRIPT = storage.get("currentScript");
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60) || 180); // 脚本持续时长

/* 必须：脚本的全局常量 */
const SCRIPT_NAME = "快手极速版"; // 脚本名称
const APP_LABEL = "快手极速版"; // 执行的app名称
const APP_PACKAGE_NAME = "com.kuaishou.nebula"; // 执行的app包名

//获取脚本开始时间
const START_TIME = Date.now();
/* ********************************************************************************************** */
// ============================================启动========================================
function openApp() {
  launchPackage(APP_PACKAGE_NAME);
  utils.log("打开" + APP_LABEL);
  detectKeywords(["始终允许打开", "确定", "关闭应用"], false);
  detectKeywords(["允许", "始终允许", "打开"], true);
  sleep(random(10000, 11000));
  detectKeywords(["同意并继续"], true);
}
// ========================================点击函数============================================
function autoClickButton(buttonText) {
  //全屏
  const btn = findWordsappoint(
    buttonText,
    0,
    0,
    device.width,
    device.height
  );
  if (btn) {
    click(btn.x + random(-10, 10), btn.y + random(-10, 10), random(200, 400));
    utils.log("已点击按钮: " + buttonText);
    return true; // 添加返回值
  }
  // utils.log("未找到按钮: " + buttonText);
  return false; // 添加返回值
}
function daohangButton(buttonText) {
  //下20%
  const btn = findWordsappoint(
    buttonText,
    0,
    device.height * 0.8,
    device.width,
    device.height
  );
  if (btn) {
    click(btn.x + random(-10, 10), btn.y + random(-10, 10), random(200, 400));
    utils.log("已点击按钮: " + buttonText);
    return true; // 添加返回值
  }
  utils.log("未找到按钮: " + buttonText);
  return false; // 添加返回值
}
function findButton(buttonText) {
  const btn = findWordsappoint(
    buttonText,
    0,
    0,
    device.width,
    device.height * 0.4
  );
  if (btn) {
    utils.log("已找到按钮: " + buttonText);
    return true; // 添加返回值
  }
  return false; // 添加返回值
}
// ========================================广告============================================
function watchAd() {
  for (let i = 0; i < 30; i++) {
    sleep(1000);
    if (findButton("已成功领取")) {
      back();
      if (autoClickButton("领取奖励")) {
        for (let i = 0; i < 30; i++) {
          sleep(1000);
          if (findButton("已成功领取")) {
            back();
            break;
          }
        }
      }
      autoClickButton("放弃奖励");
      sleep(random(1000, 2000));
      break;
    }
  }
}
// ========================================主函数============================================
function main() {
  init();
  let retryCount = 0;
  const maxRetries = 50;
  const MAX_RUNNING_TIME = duration * 60 * 1000; // 20分钟（毫秒）

  // 在文件开头添加任务完成标记
  let completedTasks = {
    watchVideo: false,
    lottery: false,
    shopping: false,
    bigReward: false,
    gold: false,
    assign: false,
    novel: false,
    sinatv: false,
    adVideo: false,
    subsidy: false,
  };

  openApp();
  while (retryCount < maxRetries) {
    retryCount++;
    if (!tools.root.isRooted() && !tools.HID.deviceState()) {
      utils.log(`HID失效，退出脚本`);
      return;
    }
    if (Date.now() - START_TIME >= MAX_RUNNING_TIME) {
      utils.log(`${duration}分钟到，强制结束快手极速版脚本`);
      clearAll();
      break;
    }
    if (storage.get("reset", false)) {
      let runtimes = storage.get("runtimes", {});
      runtimes[CURRENT_SCRIPT.id] = Date.now() - START_TIME;
      storage.put("runtimes", runtimes);
      utils.log(`配置更新，强制结束快手极速版脚本`);
      clearAll();
      break;
    }
    for (let i = 0; i <= 5; i++) {
      sleep(1000);
      if (findButton("金币暴涨")) {
        break;
      }
      else if (findButton("登录")) {
        utils.log("未登录");
        clearAll();
        return; // 未登录，退出脚本
      }
      else {
        detectKeywords(["取消", "允许"], true);
        hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
        daohangButton("去赚钱");
        if (i == 5 && !findButton("金币暴涨")) {
          utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
          clearAll();
          openApp();
        }
      }
    }
    hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);

    let result = getAllOcrWords();
    if (ocrClick("立即签到", true, null, result)) {
      sleep(random(1000, 2000));
      hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
    }
    else if (ocrClick("点可领", false, null, result)) {
      sleep(random(1000, 2000));
      if (autoClickButton("去看广告得最高")) {
        watchAd();
      }
      hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
      sleep(random(1000, 2000));
      autoClickButton("去赚钱");
    }
    else if (!completedTasks.lottery && ocrClick("天天抽大奖", false, null, result)) {
      sleep(random(6000, 7000));
      autoClickButton("可抽1次");
      sleep(random(5000, 6000));
      back();
      sleep(random(1000, 2000));
      autoClickButton("去赚钱");
      completedTasks.lottery = true;
    }
    else if (!completedTasks.shopping && ocrClick("去逛街", false, null, result)) {
      sleep(random(6000, 7000));
      autoClickButton("点击领取");
      sleep(random(1000, 2000));
      back();
      sleep(random(1000, 2000));
      autoClickButton("放弃");
      sleep(random(1000, 2000));
      autoClickButton("去赚钱");
      completedTasks.shopping = true;
    }
    else if (!completedTasks.bigReward && ocrClick("看广告得金币", false, null, result)) {
      watchAd();
      sleep(random(1000, 2000));
      autoClickButton("去赚钱");
      completedTasks.bigReward = true;
    }
    else if (!completedTasks.subsidy && ocrClick("到饭点领饭补", false, null, result)) {
      sleep(random(1000, 2000));
      if (autoClickButton("待补签")) {
        watchAd();
      }
      sleep(random(1000, 2000));
      autoClickButton("领取饭补");
      sleep(random(1000, 2000));
      back();
      sleep(random(1000, 2000));
      autoClickButton("去赚钱");
      completedTasks.subsidy = true;
    }
    else if (!completedTasks.watchVideo && ocrClick("看视频赚金币", false, null, result)) {
      let StartTime = Date.now();
      let END_TIME = 5 * 60 * 1000; // 转换为毫秒
      utils.log("开始刷视频");

      while (Date.now() - StartTime < END_TIME) {
        sleep(random(10000, 20000));
        // 滑动到下一个视频
        if (autoClickButton("打开推送提醒")) {
          hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
        }
        autoClickButton("忽略");
        swipe("up");
        utils.log(`已观看 ${((Date.now() - StartTime) / 60000).toFixed(1)} 分钟`);
      }
      back();
      completedTasks.watchVideo = true;
      autoClickButton("去赚钱");
    }
    else if (!completedTasks.gold && ocrClick("立即领取", false, null, result)) {
      sleep(random(1000, 2000));
      autoClickButton("去赚钱");
      completedTasks.gold = true;
    }
    else if (!completedTasks.assign && ocrClick("看指定视频赚金币", false, null, result)) {
      let StartTime = Date.now();
      let END_TIME = 5 * 60 * 1000; // 转换为毫秒
      while (Date.now() - StartTime < END_TIME) {
        sleep(random(15000, 30000));
        swipe("up");
        utils.log(`已观看 ${((Date.now() - StartTime) / 60000).toFixed(1)} 分钟`);

      }
      back();
      sleep(random(1000, 2000));
      completedTasks.assign = true;
      autoClickButton("去赚钱");
    }
    else if (!completedTasks.adVideo && ocrClick("刷广告视频赚金币", false, null, result)) {
      let StartTime = Date.now();
      let END_TIME = 5 * 60 * 1000; // 转换为毫秒
      while (Date.now() - StartTime < END_TIME) {
        sleep(random(15000, 30000));
        swipe("up");
        utils.log(`已观看 ${((Date.now() - StartTime) / 60000).toFixed(1)} 分钟`);

      }
      back();
      sleep(random(1000, 2000));
      completedTasks.adVideo = true;
      autoClickButton("去赚钱");
    }
    else if (!completedTasks.novel && ocrClick("看小说领金币", false, null, result)) {
      sleep(random(4000, 5000));
      autoClickButton("立即领取");
      sleep(random(1000, 2000));
      click(device.width * 0.3, device.height / 2);
      let StartTime = Date.now();
      let END_TIME = 5 * 60 * 1000; // 转换为毫秒
      while (Date.now() - StartTime < END_TIME) {
        click(device.width * random(0.9, 0.95), device.height * random(0.4, 0.5));
        sleep(random(10000, 15000));
        utils.log(`已阅读 ${((Date.now() - StartTime) / 60000).toFixed(1)} 分钟`);

      }
      back();
      sleep(random(1000, 2000));
      autoClickButton("立即领取");
      sleep(random(1000, 2000));
      back();
      completedTasks.novel = true;
      autoClickButton("去赚钱");
    }
    else if (!completedTasks.sinatv && ocrClick("直播领金币", false, null, result)) {
      for (let i = 0; i < 2; i++) {
        click(device.width * 0.3, device.height / 2);
        for (let i = 0; i < 30; i++) {
          sleep(random(1000, 2000));
          let button = ocrWord("已领取", true, [device.width * 0.7, 0, device.width * 0.3, device.height * 0.4])
          if (button) {
            back();
            sleep(random(1000, 2000));
            autoClickButton("退出") || autoClickButton("放弃奖励");
            break;
          }
          if(autoClickButton("账号安全")){
            back();
            sleep(random(1000, 2000));
            autoClickButton("退出") || autoClickButton("放弃奖励");
            break;
          }
          if (i == 29 && !button) {
            back();
            sleep(random(1000, 2000));
            autoClickButton("退出") || autoClickButton("放弃奖励");
          }

        }
        sleep(random(2000, 3000));
        swipe("up");
        sleep(random(1000, 2000));
      }
      back();
      sleep(random(1000, 2000));
      autoClickButton("仍要退出");
      completedTasks.sinatv = true;
      autoClickButton("去赚钱");
    }
    else {
      // 检查是否所有任务都已完成
      if (Object.values(completedTasks).every(done => done)) {
        utils.log("所有任务都已完成");
        clearAll();
        return; // 所有任务完成，退出脚本
      }
      hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
      if (ocrWord("金币购划算", false, null, result)) {
        ocrClick("去赚钱", false, null, result);
      }
      swipe("up");
    }
  }
  utils.log("脚本执行完毕");
  clearAll();
}
// function main() {
//     init();

// }

module.exports = main
