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
/* ********************************************************************************************** */
/* 必须：初始化所有工具 */
var { tools, watchAd, findWordsappoint, detectKeywords, hidClickFirst, getAllOcrWords, clearAll, init } = require("../../modules/dev/wx");
var { utils, storage } = tools
/* 必须：初始化创建存储系统 */
const installPassword = storage.get("installPassword", ""); // 获取安装密码
const config = storage.get("config", {}); // 获取 @configuration_end 中的配置
const duration = config.duration || 180; // 脚本持续时长

/* 必须：脚本的全局常量 */
const SCRIPT_NAME = "猜歌趣赚钱【Root&&Hid】"; // 脚本名称
const APP_LABEL = "猜歌趣赚钱"; // 执行的app名称
const APP_PACKAGE_NAME = "com.maobei.funsong"; // 执行的app包名
//获取脚本开始时间
const START_TIMES = storage.get("startTimes", {});
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = START_TIMES[CURRENT_SCRIPT.id];
/* ********************************************************************************************** */
const MAX_RUNNING_TIME = duration * 60 * 1000; // 20分钟（毫秒）
const startTime = START_TIME;

// ============================================启动========================================
function openApp() {
  launchPackage(APP_PACKAGE_NAME);
  utils.log("打开" + APP_LABEL);
  detectKeywords(["打开", "允许", "始终允许", "确定", "关闭应用"], true);
  sleep(random(15000, 16000));
}
// ===========================================答题=========================================
function answer() {
  let maxAttempts = 60; // 设置最大尝试次数
  let attempts = 0;

  while (attempts < maxAttempts) {
    attempts++;
    if (Date.now() - startTime >= MAX_RUNNING_TIME) {
      utils.log(`${duration}分钟到，强制结束猜歌趣赚钱脚本`);
      clearAll();
      openApp();
      break; // 退出循环
    }
    if (!daohangButton("猜歌") && !findButton("今日音浪")) {
      utils.log("未找到猜歌按钮，清空后台...");
      utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
      clearAll();
      return false; // 返回false表示需要重新开始
    }
    sleep(random(3000, 4000));

    if (!boxButton("猜出这首歌的名字")) {
      //宝箱
      utils.log("未找到宝箱，处理广告");
      autoClickButton("跳过");
      hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
    }
    sleep(random(2000, 3000));
    if (autoClickButton("领取翻倍奖励")) {
      sleep(random(4000, 5000));
      watchAd({
        APP_PACKAGE_NAME: APP_PACKAGE_NAME  // 添加包名
      });
      sleep(random(4000, 5000));
      if (findButton("获得红包奖励")) {
        hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
      } else {
        hidClickFirst("2", ["跳过", "X", "<"], [0, 0, device.width, device.height * 0.2]);
        sleep(random(4000, 5000));
        hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
      }
    } else {
      hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
    }

    sleep(random(3000, 4000));
    let a = hidClickFirst("finger", ["手指"], [device.width / 2, device.height / 2, device.width, device.height * 0.8]);
    if (a) {
      utils.log("已找到手指按钮");
      sleep(random(1000, 2000));
      if (autoClickButton("领取翻倍奖励")) {
        sleep(random(4000, 5000));
        watchAd({
          APP_PACKAGE_NAME: APP_PACKAGE_NAME  // 添加包名
        });
        sleep(random(3000, 4000));

        if (findButton("获得红包奖励")) {
          hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
        } else {
          hidClickFirst("2", ["跳过", "X", "<"], [0, 0, device.width, device.height * 0.2]);
          sleep(random(4000, 5000));
          hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
        }

      } else {
        hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
      }
    } else {
      utils.log("未找到手指按钮，处理广告");
      autoClickButton("跳过");
      hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
    }
  }
  return true;
}
// ========================================提现============================================
function TX(buttonText) {
  tixianButton(buttonText);
  autoClickButton("立即提现");
  sleep(random(1000, 2000));
  if (findButton("五星好评")) {
    utils.submitScreenshots(captureScreen(), APP_LABEL + "提现界面");
    let amount = buttonText.slice(0, -1);
    utils.submitEarnings(amount);
    hidClickFirst("2", ["跳过", "X"], [0, 0, device.width, device.height * 0.8]);
    sleep(random(10000, 11000));
    hidClickFirst("2", ["跳过", "X"], [0, 0, device.width, device.height / 2]);
    sleep(random(1000, 2000));
    return true;
  } else {
    utils.log("未找到五星好评按钮，脚本结束");
    return null; // 返回null表示需要结束脚本
  }
}
function withdraw() {
  if (autoClickButton("今日音浪")) {
    sleep(random(9000, 10000));
    hidClickFirst("2", ["跳过", "X"], [0, 0, device.width, device.height / 2]);
    for (let i = 0; i < 3; i++) {
      let result = TX("0.3元");
      if (result === null) {
        return; // 结束脚本
      }
    }
    for (let i = 0; i < 2; i++) {
      let result = TX("0.5元");
      if (result === null) {
        return; // 结束脚本
      }
    }
    result = TX("1.0元");
    if (result === null) {
      return;
    }
    result = TX("5.0元");
    if (result === null) {
      return;
    }
    result = TX("10.0元");
    if (result === null) {
      return;
    }
    result = TX("20.0元");
    if (result === null) {
      return;
    }
  }
}
// ========================================点击函数============================================
function boxButton(buttonText) {
  const btn = findWordsappoint(buttonText, 0, 0, device.width, device.height);
  if (btn) {
    click(btn.x + 250, btn.y - 300, 300);
    utils.log("已点击按钮: " + buttonText);
    return true; // 添加返回值
  }
  utils.log("未找到按钮: " + buttonText);
  return false; // 添加返回值
}
function giftButton(buttonText) {
  const btn = findWordsappoint(
    buttonText,
    0,
    0,
    device.width,
    device.height
  );
  if (btn) {
    click(btn.x, btn.y + 400, 300);
    utils.log("已点击按钮: " + buttonText);
    return true; // 添加返回值
  }
  utils.log("未找到按钮: " + buttonText);
  return false; // 添加返回值
}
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
  utils.log("未找到按钮: " + buttonText);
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
function tixianButton(buttonText) {
  //30%-60%
  const btn = findWordsappoint(
    buttonText,
    0,
    device.height * 0.3,
    device.width,
    device.height * 0.6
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
    device.height
  );
  if (btn) {
    utils.log("已找到按钮: " + buttonText);
    return true; // 添加返回值
  }
  utils.log("未找到按钮: " + buttonText);
  return false; // 添加返回值
}
// ========================================登录============================================
function register() {
  const MAX_LOGIN_ATTEMPTS = 2; // 最大登录尝试次数
  let loginAttempts = 0;

  while (loginAttempts < MAX_LOGIN_ATTEMPTS) {
    loginAttempts++;
    utils.log(`第 ${loginAttempts} 次尝试登录`);
    launchPackage(APP_PACKAGE_NAME);
    sleep(random(4000, 5000));
    detectKeywords(["始终允许打开", "确定", "关闭应用"], false);
    detectKeywords(["允许", "始终允许", "打开"], true);
    sleep(random(5000, 6000));
    detectKeywords(["同意并继续"], true);
    sleep(random(20000, 21000));
    if (giftButton("可提现到微信")) {
      sleep(random(4000, 5000));
      watchAd({
        APP_PACKAGE_NAME: APP_PACKAGE_NAME  // 添加包名
      });
      sleep(random(4000, 5000));
      hidClickFirst("2", ["跳过", "X"], [0, 0, device.width, device.height / 2]);
    }
    sleep(random(2000, 3000));
    daohangButton("我的");
    sleep(random(2000, 3000));
    const btn = findWordsappoint(
      "游客",
      0,
      0,
      device.width,
      device.height * 0.2
    );
    if (btn) {
      click(btn.x - 200, btn.y, 300);
      utils.log("已点击按钮: 游客");
    }
    sleep(random(2000, 3000));
    let result = getAllOcrWords([0, 0, device.width, device.height]);
    let readed_and_allow = result.find((res) =>
      res.text.includes("已阅读并同意")
    );
    if (readed_and_allow) {
      click(
        ~~(readed_and_allow.bounds.left + 20),
        ~~((readed_and_allow.bounds.top + readed_and_allow.bounds.bottom) / 2)
      );
      sleep(random(1000, 2000));
      autoClickButton("微信登录");
      sleep(random(7000, 8000));
      autoClickButton("允许")
      sleep(random(6000, 7000));
    } else {
      log(`未检测到我已阅读并同意按钮`);
    }
    if (findButton("猜歌统计") && !findButton("微信登录")) {
      utils.log("登录成功！");
      sleep(random(2000, 3000));
      return true; // 登录成功返回true，继续执行后续脚本
    } else {
      utils.log("登录失败！");
      utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
      clearAll();
    }
  }
  // 所有尝试都失败后才结束脚本
  utils.log(`已尝试 ${MAX_LOGIN_ATTEMPTS} 次登录均失败，结束脚本`);
  return false; // 登录失败返回false，结束脚本
}
// ========================================主函数============================================
function main() {
  init();

  let retryCount = 0;
  const maxRetries = 1;
  let isFirstRun = true; // 标记是否是第一次运行

  while (retryCount < maxRetries) {
    if (!isFirstRun) {
      openApp();
    }
    // 只有第一次运行时执行登录
    if (isFirstRun) {
      if (!register()) {  // 如果登录失败，直接返回
        utils.log("登录失败，结束脚本");
        return;
      }
      isFirstRun = false;
    }
    if (!answer()) continue;
    if (!withdraw()) {
      utils.log("提现完成，结束脚本");
      clearAll();
      return;
    }
    retryCount++;
    utils.log(`已完成第 ${retryCount} 次循环`);
    clearAll();
  }
}
module.exports = main
