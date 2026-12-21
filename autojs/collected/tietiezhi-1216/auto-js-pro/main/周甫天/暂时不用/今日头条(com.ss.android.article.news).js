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
var { Lilboo } = require("../modules/dev/lilboo");
var { utils, storage } = Lilboo.tools;

/* 必须：初始化创建存储系统 */
const installPassword = storage.get("installPassword", ""); // 获取安装密码
const SCRIPT_NAME = "今日头条【YoloHid】"; // 脚本名称
const APP_LABEL = "今日头条"; // 执行的app名称
const APP_PACKAGE_NAME = "com.ss.android.article.news"; // 执行的app包名
var lilboo = new Lilboo({
  PACKAGE_NAME: APP_PACKAGE_NAME,
  PASSWORD: installPassword || "a12345678",
})
const START_TIMES = storage.get("startTimes", {});
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = START_TIMES[CURRENT_SCRIPT.id];
const config = storage.get("config", {}); // 获取 @configuration_end 中的配置
const duration = config.duration || lilboo.duration; // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;

/* ===========================================配置======================================== */

const TASKS = [
  {
    name: "7天签到赚金币",
    btnWord: "立即领取",
    enabled: true,
    cooldown: 0,
    lastExecutedTime: 0,
  },
  // {
  //   name: /^看视频领\d+金币/,
  //   btnWord: ["领金币", "去观看"],
  //   enabled: true,
  //   cooldown: 0,
  //   lastExecutedTime: 0,
  // },
  // {
  //   name: "到饭点领饭补",
  //   btnWord: "去领取",
  //   enabled: true,
  //   cooldown: 1000 * 60 * 60 * 3,
  //   lastExecutedTime: 0,
  // },
  // {
  //   name: /点击领\d+金币/,
  //   btnWord: /点击领\d+金币/,
  //   enabled: true,
  //   cooldown: 0,
  //   lastExecutedTime: 0,
  // },
  // {
  //   name: /^领\d+金币/,
  //   btnWord: /^领\d+金币/,
  //   enabled: true,
  //   cooldown: 0,
  //   lastExecutedTime: 0,
  // },
  // {
  //   name: "点赞剧集领",
  //   btnWord: "去点赞",
  //   enabled: true,
  //   cooldown: 0,
  //   lastExecutedTime: 0,
  // },
  // {
  //   name: "追剧领",
  //   btnWord: "去追剧",
  //   enabled: true,
  //   cooldown: 0,
  //   lastExecutedTime: 0,
  // },
  // {
  //   name: "七天见面礼",
  //   btnWord: "领金币",
  //   enabled: true,
  //   cooldown: 0,
  //   lastExecutedTime: 0,
  // },
  // {
  //   name: "逛街领金币",
  //   btnWord: "去领取",
  //   enabled: true,
  //   cooldown: 0,
  //   lastExecutedTime: 0,
  // },
  // {
  //   name: "翻倍领",
  //   btnWord: "翻倍领",
  //   enabled: true,
  //   cooldown: 0,
  //   lastExecutedTime: 0,
  // }
];

const CONFIG = {

  MONEY_PAGE_WORD: [
    "头条",
    "视频",
    "任务",
    "商城",
    "我的",
    "现金收益",
    "7天签到赚金币",
    "走路赚金币",
    "吃饭赚金币",
    "睡觉赚金币",
    "看广告赚金币",
    "看头条赚金币",
    "看广告赚钱",
    "看小说赚金币",
    "听书赚金币",
    "立即领取",
    "去阅读",
    "领福利",
    "看小说",
    "去完成",
    "开宝箱得金币",
  ],

  LOGIN_WORD: [
    { word: "始终允许", isEquals: false },
    { word: "赚钱", isEquals: true },
    { word: "同意并继续", isEquals: true },
    { word: "同意", isEquals: true },
    { word: "福利", isEquals: true },
    { word: "我知道了", isEquals: true },
    { word: "点击登录", isEquals: true },
    { word: "允许", isEquals: true },
    { word: "打开", isEquals: true },
  ],
};
let first_run = true;
/* ===========================================方法======================================== */
// 登录
function login() {
  lilboo.log("开始执行登录流程...");
  lilboo.launchPackage(APP_PACKAGE_NAME);
  sleep(5000);
  const startTime = Date.now();
  const duration = 3 * 60 * 1000; // 登录超时时间
  while (Date.now() - startTime < duration) {
    let ocrDate = lilboo.getOcr();
    let len = CONFIG.MONEY_PAGE_WORD.filter(word => ocrDate.some(res => res.text.includes(word))).length;

    lilboo.log(`检测到${len}个赚钱页面相关按钮`);
    if (len > 6 && ocrDate.some(res => res.text.includes("现金收益"))) {
      first_run = false;
      return true;
    }

    let isLogin = ocrDate.find(res => res.text.includes("登录"));
    if (isLogin) {
      toast(`请手动登录后再执行该脚本`)
      lilboo.stop(`请手动登录后再执行该脚本`)
    }

    let result = lilboo.detectKeywords(CONFIG.LOGIN_WORD, true, ocrDate);
    let is_clicked = false;
    for (let { word } of CONFIG.LOGIN_WORD) {
      let pos = result[word];
      if (!pos) continue;
      is_clicked = true;
      lilboo.log(`检测到登录关键词，点击：${word}，坐标：(${pos.x}, ${pos.y})`);
      lilboo.Hid.mouseClick(pos.x, pos.y);
      sleep(1000);
    }

    if (is_clicked) continue;
    lilboo.launchPackage(APP_PACKAGE_NAME);
    lilboo.handlePopups(ocrDate);
    lilboo.Hid.keyBack(5000);
  }
  lilboo.stop(`登录超时，退出脚本`);
}


function withdraw() {
  lilboo.log("开始执行提现流程...");
  /**********************************************************************************/
  let result = ensureInMoneyPage();
  if (!result) return lilboo.log(`未进入我的现金页面`), false;

  let { text } = lilboo.taskInfomation("我的现金", /\d+\.\d+/, 100, result);

  let my_balance = Number(text.replace(/[^0-9.]/g, ""));
  if (my_balance <= 0.3) return lilboo.log(`余额不足，无法提现`), false

  lilboo.log(`我的现金：${my_balance}元`)
  if (!lilboo.ocrClick("领现金", false, null, result)) return lilboo.log(`未找到领现金按钮`), false;

  sleep(2000);
  /**********************************************************************************/
  result = lilboo.getOcr();
  const withdraw_gears = [50, 20, 10, 2, 0.3]
  if (result.some(res => res.text.includes("新人专享"))) withdraw_gears.splice(4, 0, 1); //如果有新人专享，增加1块钱的可选提现金额

  let original_amount = withdraw_gears.find(m => my_balance >= m);
  if (!original_amount) return lilboo.log(`余额不足，无法提现`), false

  const amountBtn = result.find(res => res.text === (`${original_amount}元`));
  if (!amountBtn) return lilboo.log(`未找到提现金额按钮`), false;

  if (original_amount == 0.3 && result.some(res => res.text.includes("去看短剧赚金币"))) return lilboo.log(`观看短剧时长不足,无法提现`), false;

  lilboo.Hid.mouseClick(amountBtn.x, amountBtn.y);
  lilboo.ocrClick("立即提现", true, null, result);

  if (lilboo.ocrClick("分享微信", false)) {
    sleep(5000); //如果有分享到微信的按钮，就点一下，防止被微信识别为
    lilboo.launchPackage(APP_PACKAGE_NAME);
  }
  sleep(5000);
  /**********************************************************************************/
  result = lilboo.getOcr();
  let wechat_button = lilboo.taskInfomation("提现至微信", "去绑定", 100, result);
  if (wechat_button) {
    lilboo.Hid.mouseClick(wechat_button.x, wechat_button.y);
    sleep(5000);
    lilboo.ocrClick("允许", true);
    sleep(3000);
  }

  lilboo.ocrClick("立即提现", true, null, result);
  sleep(3000);

  lilboo.ocrClick("确认无误", true);
  sleep(3000);

  if (!(lilboo.getOcr().some(res => res.text.includes("提现申请成功")))) return false

  lilboo.log(`提现成功: ${original_amount}元`)
  utils.submitScreenshots(captureScreen(), APP_LABEL + "提现成功");
  utils.submitEarnings(original_amount);
  return true;
}

function ensureInMoneyPage() {

  for (let i = 0; i < 8; i++) {
    let result = lilboo.getOcr();
    let len = CONFIG.MONEY_PAGE_WORD.filter(w => result.some(r => r.text.includes(w))).length;
    lilboo.log(`检测到${len}个赚钱页面相关按钮`);

    if (len > 9 && lilboo.ocrWord("现金收益", false, [0, 0, device.width, device.height * 0.2], result)) return result;

    lilboo.handlePopups(result);

    let { bounds } = lilboo.ocrWord("任务", false, [0, device.height * 0.9, device.width, device.height * 0.1], result) || {};
    if (len > 7) {
      bounds && lilboo.Hid.mouseClick(x, y - 30, 10)
        .mouseClick(x, y - 30, 10);
      continue;
    }

    if (len >= 5) {
      bounds && lilboo.Hid.mouseClick(x, y - 30, 10);
      continue;
    }

    lilboo.Hid.keyBack(1000);
    lilboo.launchPackage(APP_PACKAGE_NAME);
    sleep(5000);
  }
  utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
  lilboo.clearAll(`多次未进入任务页面，重新进入${APP_LABEL}`);
  sleep(2000);
  lilboo.launchPackage(APP_PACKAGE_NAME);
  return false;
}

/* ===========================================任务======================================== */

function execute_tasks(result) {
  for (let task of TASKS) {
    // 过滤不可用任务和冷却内任务
    if (!task.enabled || Date.now() - task.lastExecutedTime <= task.cooldown) continue;

    // 查找当前页面内任务
    let button = lilboo.taskInfomation(task.name, task.btnWord, 400, result);
    if (!button) continue;

    lilboo.log(`执行任务：${task.name}`);
    task.lastExecutedTime = Date.now();
    lilboo.hid_random_click(button.x, button.y, 3000);


    switch (task.name) {
      case "7天签到赚金币":
        lilboo.ocrClick("签到领红包", true);
        return true

      case "翻倍领":
        lilboo.adHandle();
        return true

      case "到饭点领饭补":
        lilboo.ocrClick("补签", true, [0, device.height * 0.5, device.width, device.height * 0.2])
          && lilboo.adHandle();
        return true

      case "逛街领金币":
        let endTime = Date.now() + 1000 * 30;
        while (Date.now() < endTime) {
          sleep(random(3000, 5000));
          Math.random() > 0.8 ? lilboo.swipe("down") : lilboo.swipe("up");
        }
        lilboo.Hid.keyBack();
        return true

      case "点赞剧集领":
        let randomX = device.width / 2 + random(-100, +100);
        let randomY = device.height / 2 + random(-100, +100);
        lilboo.Hid.mouseClick(randomX, randomY, 10)
          .mouseClick(randomX, randomY, 10);
        sleep(2000);
        lilboo.cache_click("首页")
        sleep(2000);
        lilboo.Hid.mouseClick(randomX, randomY, 10)
          .mouseClick(randomX, randomY, 10);
        return true

      case "追剧领":
        lilboo.ocrClick("追剧", true, [~~(device.width * 0.9), device.height * 0.7, ~~(device.width * 0.1), device.height * 0.2])
        sleep(2000);
        lilboo.cache_click("首页")
        sleep(2000);
        lilboo.ocrClick("追剧", true, [~~(device.width * 0.9), device.height * 0.7, ~~(device.width * 0.1), device.height * 0.2])
        return true
    }
  }
}

function runAllTasks() {
  lilboo.launchPackage(APP_PACKAGE_NAME);
  sleep(5000);
  runTask:
  while (true) {
    try {
      if (!lilboo.Hid.deviceState()) return lilboo.log(`HID失效，退出脚本`);
      if (Date.now() - START_TIME > DURATION_TIME) {
        withdraw();
        lilboo.stop(`脚本执行时间已达到${duration}分钟，退出脚本`);
      }
      // if (first_run) login();

      let taskExecuted = false;
      for (let i = 0; i < 3; i++) {
        let result = i === 0 ? ensureInMoneyPage() : lilboo.getOcr();
        if (!result) continue runTask;

        if (execute_tasks(result)) {
          taskExecuted = true;
          lilboo.handlePopups();
          break;
        }
        lilboo.log(`没有任务执行，尝试上滑`);
        lilboo.popupHandleCount(!lilboo.handlePopups(result));
        utils.hidSwipeUp(lilboo.Hid);
      }

      if (!taskExecuted) {
        lilboo.log(`当前没有可执行任务，观看主页`);
        lilboo.cache_click("首页", true, [0, ~~(device.height * 0.9), device.width, ~~(device.height * 0.1)]);

        // 循环检测5分钟
        let endTime = Date.now() + 1000 * 60 * 5; // 5分钟
        while (Date.now() < endTime) {
          sleep(1000 * 30);
          // if (TASKS.some(task => task.enabled && task.cooldown > 0 && Date.now() - task.lastExecutedTime >= task.cooldown)) break;
          if (Date.now() - START_TIME > DURATION_TIME) break;
          lilboo.handlePopups();
          lilboo.cache_click("首页");
          lilboo.log("观看首页中...");
        }
      }
    } catch (error) {
      if (error.message.includes("退出脚本")) return;
      else throw error;
    }
  }
}


function main() {
  runAllTasks();
}

module.exports = main;