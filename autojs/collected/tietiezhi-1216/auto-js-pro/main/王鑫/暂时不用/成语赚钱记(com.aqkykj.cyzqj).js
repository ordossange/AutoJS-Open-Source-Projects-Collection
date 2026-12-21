/* ********************************************************************************************** */
/* 脚本管理后台配置 */
// @configuration_start
[
  {
    "label": "脚本持续时长",
    "type": "number",
    "key": "duration",
    "placeholder": "请输入脚本持续时长（单位：分钟）",
    "default": 30
  }
]
// @configuration_end
/* ********************************************************************************************** */
/* ********************************************************************************************** */
/* 必须：初始化所有工具 */
var { tools, watchAd, findWordsappoint, detectKeywords, hidClickFirst, getAllOcrWords, clearAll, HID } = require("../modules/dev/wx");
var { utils, storage } = tools
/* 必须：初始化创建存储系统 */
const installPassword = storage.get("installPassword", ""); // 获取安装密码
const config = storage.get("config", {}); // 获取 @configuration_end 中的配置
const duration = config.duration || 30; // 脚本持续时长

/* 必须：脚本的全局常量 */
const SCRIPT_NAME = "成语赚钱记【YoloHid】"; // 脚本名称
const APP_LABEL = "成语赚钱记"; // 执行的app名称
const APP_PACKAGE_NAME = "com.aqkykj.cyzqj"; // 执行的app包名

//获取脚本开始时间
const START_TIMES = storage.get("startTimes", {});
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = START_TIMES[CURRENT_SCRIPT.id];
/* ********************************************************************************************** */
const MAX_RUNNING_TIME = duration * 60 * 1000; // 20分钟（毫秒）
const startTime = START_TIME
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
  daohangButton("答题")
  while (attempts < maxAttempts) {
    attempts++;
    if (Date.now() - startTime >= MAX_RUNNING_TIME) {
      utils.log(`${duration}分钟到，强制结束成语赚钱记脚本`);
      clearAll();
      openApp();
      break; // 退出循环
    }
    if (!findButton("全部提现")) {
      utils.log("不在答题页，清空后台...");
      utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
      clearAll();
      return false; // 返回false表示需要重新开始
    }
    if (findButton("加载中")) {
      utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
      clearAll();
      return false; // 返回false表示需要重新开始
    }
    else if (findButton("排行榜")) {
      daticlickButton("排行榜");
      sleep(random(2000, 3000));
    }
    else if (chuangguanButton("闯关红包") || chuangguanButton("惊喜红包")) {
      sleep(random(2000, 3000));
      if (findButton("好的")) {
        autoClickButton("好的");
      } else {
        sleep(random(6000, 7000));
        watchAd({
          APP_PACKAGE_NAME: APP_PACKAGE_NAME  // 添加包名
        });
        sleep(random(5000, 6000));
        if (findButton("好的")) {
          autoClickButton("好的");
        } else {
          hidClickFirst("2", ["跳过", "X", "<"], [0, 0, device.width, device.height * 0.2]);
          sleep(random(5000, 6000));
          autoClickButton("好的");
        }
      }
    } else {
      utils.log("未找按钮，处理广告");
      autoClickButton("跳过") || autoClickButton("好的");
      hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
    }
  }
  return true;
}
// ========================================提现============================================
function withdraw() {
  if (!daohangButton("答题")) {
    utils.log("未找到答题按钮，清空后台...");
    utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
    clearAll();
    return false; // 返回false表示需要重新开始
  }
  if (daohangButton("提现")) {
    sleep(random(3000, 4000));
    TXButton("全部提现");
    sleep(random(4000, 5000));
    if (findButton("绑定微信")) {
      ["绑定微信", "同意并继续", "绑定微信"].forEach((btn) => {
        clickButton(btn);
        sleep(random(2000, 3000)); // 每个按钮间隔1.5秒
      });
      sleep(random(4000, 5000));
      autoClickButton("允许");
      sleep(random(4000, 5000));
      hidClickFirst( "2", ["X"], [0, 0, device.width, device.height]);
      sleep(random(1000, 2000));
      TXButton("全部提现");
      sleep(random(1000, 2000));
      if (findButton("提现成功")) {
        // 获取总金额
        region = [0, device.height * 0.1, device.width, device.height * 0.3];
        let result = getAllOcrWords(region);
        let totalAmount = 0;
        // 遍历OCR结果，查找包含数字的文本
        for (let item of result) {
          if (item && item.text && item.text.match(/\d+\.?\d*/g)) {
            totalAmount = parseFloat(item.text.match(/\d+\.?\d*/g)[0]);
            if (totalAmount > 1) {
              totalAmount = 0.3;
            }
            utils.log("找到总金额：" + totalAmount + "元");
            break; // 找到第一个数字就退出
          }
        }
        utils.submitScreenshots(captureScreen(), APP_LABEL + "提现界面");
        utils.submitEarnings(totalAmount);
      }
    } else if (findButton("提现成功")) {
      // 获取总金额
      region = [0, device.height * 0.1, device.width, device.height * 0.3];
      let result = getAllOcrWords(region);
      let totalAmount = 0;
      // 遍历OCR结果，查找包含数字的文本
      for (let item of result) {
        if (item && item.text && item.text.match(/\d+\.?\d*/g)) {
          totalAmount = parseFloat(item.text.match(/\d+\.?\d*/g)[0]);
          if (totalAmount > 1) {
            totalAmount = 0.3;
          }
          utils.log("找到总金额：" + totalAmount + "元");
          break; // 找到第一个数字就退出
        }
      }
      utils.submitScreenshots(captureScreen(), APP_LABEL + "提现界面");
      utils.submitEarnings(totalAmount);
    }
  }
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
    HID.mouseClick(btn.x + random(-10, 10), btn.y + random(-10, 10), random(200, 400));
    utils.log("已点击按钮: " + buttonText);
    return true; // 添加返回值
  }
  utils.log("未找到按钮: " + buttonText);
  return false; // 添加返回值
}
function daticlickButton(buttonText) {
  const btn = findWordsappoint(
    buttonText,
    0,
    0,
    device.width,
    device.height
  );
  if (btn) {
    HID.mouseClick(btn.x + 300, btn.y, 300);
    utils.log("已点击按钮: " + buttonText);
    // utils.log("以点击位置：" + btn.x + "," + btn.y);
    return true; // 添加返回值
  }
  utils.log("未找到按钮: " + buttonText);
  return false; // 添加返回值
}
function TXButton(buttonText) {
  //左半屏
  const btn = findWordsappoint(
    buttonText,
    0,
    0,
    device.width / 2,
    device.height
  );
  if (btn) {
    HID.mouseClick(btn.x, btn.y, 300);
    utils.log("已点击按钮: " + buttonText);
    return true; // 添加返回值
  }
  utils.log("未找到按钮: " + buttonText);
  return false; // 添加返回值
}
function clickButton(buttonText) {
  //下60%
  const btn = findWordsappoint(
    buttonText,
    0,
    device.height * 0.6,
    device.width,
    device.height
  );
  if (btn) {
    HID.mouseClick(btn.x, btn.y, 300);
    utils.log("已点击按钮: " + buttonText);
    // utils.log("以点击位置：" + btn.x + "," + btn.y);
    return true; // 添加返回值
  }
  utils.log("未找到按钮: " + buttonText);
  return false; // 添加返回值
}
function chuangguanButton(buttonText) {
  const btn = findWordsappoint(
    buttonText,
    0,
    0,
    device.width,
    device.height
  );
  if (btn) {
    HID.mouseClick(btn.x, btn.y + 300, 300);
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
    HID.mouseClick(btn.x + random(-10, 10), btn.y + random(-10, 10), random(200, 400));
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

    if (findButton("排行榜") && findButton("全部提现")) {
      utils.log("登录成功！");
      return true; // 登录成功返回true，继续执行后续脚本
    } else {
      utils.log("登录失败！");
      utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
      clearAll();
    }
  }
  utils.log(`已尝试 ${MAX_LOGIN_ATTEMPTS} 次登录均失败，结束脚本`);
  return false; // 登录失败返回false，结束脚本
}
// ========================================主函数============================================
function main() {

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
    withdraw();
    retryCount++;
    utils.log(`已完成第 ${retryCount} 次循环`);
    clearAll();
  }
}
module.exports = main
