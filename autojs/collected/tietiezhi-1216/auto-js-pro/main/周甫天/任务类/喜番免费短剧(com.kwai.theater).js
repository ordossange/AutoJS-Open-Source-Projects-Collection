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
  },
  {
    "label": "任务",
    "type": "checkbox",
    "key": "tasks",
    "default": [
      "签到任务",
      "看视频领,翻倍领，点击领,领",
      "到饭点领饭补",
      "点赞剧集领,追剧领",
      "七天见面礼",
      "逛街领金币"
    ],
    "options": [
      { "value": "签到任务", "label": "签到" },
      { "value": "看视频领,翻倍领，点击领,领", "label": "看视频领金币" },
      { "value": "到饭点领饭补", "label": "饭补" },
      { "value": "点赞剧集领,追剧领", "label": "互动领" },
      { "value": "七天见面礼", "label": "新人礼" },
      { "value": "逛街领金币", "label": "逛街" }
    ]
  }
]
// @configuration_end
var { Lilboo } = require("../../modules/dev/lilboo");
var { utils, storage, root } = Lilboo.tools;

/* 必须：初始化创建存储系统 */
const SCRIPT_NAME = "喜番免费短剧"; // 脚本名称
const APP_LABEL = "喜番免费短剧"; // 执行的app名称
const APP_PACKAGE_NAME = "com.kwai.theater"; // 执行的app包名
var lilboo = new Lilboo({ PACKAGE_NAME: APP_PACKAGE_NAME, })
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60) || lilboo.duration); // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;
/* ===========================================配置======================================== */

const TASKS = [
  {
    name: "签到领金币",
    btnWord: "立即签到",
    enabled: true,
    cooldown: 1000 * 60 * 10,
    lastExecutedTime: 0,
  },
  // {
  //   name: "看视频领",
  //   btnWord: ["领金币", "去观看"],
  //   enabled: true,
  //   cooldown: 1000 * 60 * 2,
  //   lastExecutedTime: 0,
  // },
  {
    name: "到饭点领饭补",
    btnWord: "去领取",
    enabled: true,
    cooldown: 1000 * 60 * 20,
    lastExecutedTime: 0,
  },
  {
    name: "点击领",
    btnWord: /^点击领\d+金币/,
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "领",
    btnWord: /^领\d+金币$/,
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "点赞剧集领",
    btnWord: "去点赞",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "追剧领",
    btnWord: "去追剧",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "七天见面礼",
    btnWord: "领金币",
    enabled: true,
    cooldown: 1000 * 60 * 5,
    lastExecutedTime: 0,
  },
  {
    name: "逛街领金币",
    btnWord: "去领取",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "翻倍领",
    btnWord: "翻倍领",
    enabled: true,
    cooldown: 1000 * 60 * 1,
    lastExecutedTime: 0,
  },
  {
    name: "去领取",
    btnWord: /^去领取$/,
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
];
const enabledTasks = config.tasks;
if (enabledTasks) TASKS.forEach(task => task.enabled = enabledTasks.some(item => item.split(",").map(s => s.trim()).includes(task.name)));


const CONFIG = {

  MONEY_PAGE_WORD: [
    "首页",
    "剧场",
    "福利",
    "追剧",
    "我的",
    "金币",
    "领现金",
    "去添加",
    "去打开",
    "去抽奖",
    "去领取",
    "去阅读",
    "去赚钱",
    "去提现",
    "去观看",
    "已完成",
    "我的现金",
    "明日再来",
    "看视频领",
    "点赞剧集领",
    "逛街领金币",
    "七天见面礼",
    "连续七天看剧",
    "看短剧领金币",
    "到饭点领饭补",
    "阅读小说领金币",
    "天天抽奖赚金币",
    "添加桌面看剧组件",
    "邀请新朋友得现金",
  ],

  LOGIN_WORD: [
    { word: "始终允许", isEquals: false },
    { word: "始终打开", isEquals: true },
    { word: "允许", isEquals: true },
    { word: "同意并继续", isEquals: true },
    { word: "同意", isEquals: true },
    { word: "我知道了", isEquals: true },
    { word: "点击登录", isEquals: true },
    { word: "打开", isEquals: true },
    { word: "我的", isEquals: true },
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
    sleep(2000)
    let ocrDate = lilboo.getOcr();
    const login_element = ["观看历史", "我的追剧", "已购剧集", "我的点赞", "看剧偏好", "我的金币", "我的现金", "我的下载", "提现", "订单", "消息中心", "历史", "在追", "点赞", "已购", "下载", "短剧", "小说"]
    let len = login_element.filter(word => ocrDate.some(res => res.text.includes(word))).length;

    let login_btn = ocrDate.some(res => res.text.includes("登录"));
    if (len > 6 && login_btn) {
      toast(`请手动登录后再执行该脚本`)
      lilboo.stop(`请手动登录后再执行该脚本`)
    }
    if (len > 6 && !login_btn) {
      first_run = false;
      return true;
    }

    let result = lilboo.detectKeywords(CONFIG.LOGIN_WORD, true, ocrDate);
    let isClicked = false;
    for (let { word } of CONFIG.LOGIN_WORD) {
      let pos = result[word];
      if (!pos) continue;
      lilboo.log(`检测到登录关键词，点击：${word}，坐标：(${pos.x}, ${pos.y})`);
      lilboo.click(pos.x, pos.y);
      if (word == "我的") break;
      isClicked = true;
    }

    if (isClicked) continue;
    Math.random() > 0.8 && lilboo.handlePopups(ocrDate);
    // Math.random() > 0.8 && lilboo.back();
    lilboo.launchPackage(APP_PACKAGE_NAME);
  }
  lilboo.stop(`登录超时，退出脚本`);
}


function withdraw() {
  lilboo.log("开始执行提现流程...");
  /**********************************************************************************/
  let result = ensureInMoneyPage();
  if (!result) return lilboo.log(`未进入我的现金页面`), false;

  let button = lilboo.taskInfomation("我的现金", /\d+\.\d+/, 100, result);
  if (!button) return lilboo.log(`未找到我的现金按钮`), false;

  let my_balance = Number(button.text.replace(/[^0-9.]/g, ""));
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

  lilboo.click(amountBtn.x, amountBtn.y);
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
    lilboo.click(wechat_button.x, wechat_button.y);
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

    if (len >= 8 && result.some(res => res.text.includes("我的现金"))) return result;

    lilboo.handlePopups(result);

    let cashBtn = lilboo.ocrWord("现金", false, [0, 0, device.width, device.height * 0.1], result)
    if (len >= 8 && cashBtn) {
      lilboo.click(cashBtn.x, cashBtn.y);
      continue;
    }

    let welfareBtn = lilboo.ocrWord("福利", true, [0, device.height * 0.9, device.width, device.height * 0.1], result)
    if (len >= 4 && welfareBtn) {
      lilboo.click(welfareBtn.x, welfareBtn.y);
      continue;
    }

    lilboo.back();
    lilboo.launchPackage(APP_PACKAGE_NAME);
    sleep(3000);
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
    let button = lilboo.taskInfomation(task.name, task.btnWord, 100, result);
    if (!button) continue;

    lilboo.log(`执行任务：${task.name}`);
    task.lastExecutedTime = Date.now();
    lilboo.click(button.x, button.y, 3000);

    switch (task.name) {

      case "领":
        let videoregion = [device.width * 0.2, device.height * 0.6, device.width * 0.6, device.height * 0.2];
        let videoResult = lilboo.getOcr(videoregion);
        lilboo.ocrClick("看视频领", false, videoregion, videoResult) || lilboo.ocrClick("看视频开宝箱", false, videoregion, videoResult)
          && lilboo.adHandle();
        return true

      case "去领取":
      case "签到领金币":
        lilboo.handlePopups();
        return true

      // case "看视频领":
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
        lilboo.back();
        return true

      case "点赞剧集领":
        let randomX = device.width / 2 + random(-100, +100);
        let randomY = device.height / 2 + random(-100, +100);
        lilboo.doubleClick(randomX, randomY)
        lilboo.ocrClick("首页", true, [0, device.height * 0.9, device.width, device.height * 0.1])
        lilboo.doubleClick(randomX, randomY)
        return true

      case "追剧领":
        lilboo.ocrClick("追剧", true, [~~(device.width * 0.9), device.height * 0.7, ~~(device.width * 0.1), device.height * 0.2])
        sleep(2000);
        lilboo.ocrClick("首页", true, [0, device.height * 0.9, device.width, device.height * 0.1])
        sleep(2000);
        lilboo.ocrClick("追剧", true, [~~(device.width * 0.9), device.height * 0.7, ~~(device.width * 0.1), device.height * 0.2])
        return true
    }
  }
}

// 检查退出条件
function checkExitConditions() {
  function setRuntimes() {
    let runtimes = storage.get("runtimes", {});
    runtimes[CURRENT_SCRIPT.id] = Date.now() - START_TIME;
    storage.put("runtimes", runtimes);
  }

  if (lilboo.isClose()) {
    setRuntimes()
    lilboo.log(`配置更新，退出脚本`);
    return true
  }
  if (!lilboo.isRoot && !lilboo.Hid.deviceState()) {
    while (true) {
      if (confirm("检测到HID失效,确认退出脚本", `点击取消检测HID连接状态\n点击确认退出脚本`)) {
        lilboo.log("用户取消HID连接，退出脚本");
        setRuntimes();
        return true;
      }
      lilboo.Hid = new Lilboo.tools.Hid();
      if (lilboo.Hid.deviceState()) {
        lilboo.log("HID重连成功");
        return false;
      }
      lilboo.log("重连失败");
    }
  }

  if (Date.now() - START_TIME > DURATION_TIME) {
    withdraw();
    setRuntimes()
    lilboo.log(`脚本运行${duration}分钟，退出`);
    return true
  }
  return false
}

function runAllTasks() {
  lilboo.clearAll(`开始执行${APP_LABEL}`);
  runTask:
  while (true) {
    try {
      if (checkExitConditions()) return;
      if (first_run) login();
      if (lilboo.isRoot) root.installApkFile(APP_PACKAGE_NAME);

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
        lilboo.swipe("up");
      }

      if (!taskExecuted) {
        lilboo.log(`当前没有可执行任务，观看主页`);
        lilboo.ocrClick("首页", true, [0, ~~(device.height * 0.9), device.width, ~~(device.height * 0.1)]);

        // 循环检测5分钟
        let endTime = Date.now() + 1000 * 60 * 5; // 5分钟
        while (Date.now() < endTime) {
          sleep(1000 * 30);
          if (checkExitConditions()) return;
          lilboo.popupHandleCount(!lilboo.handlePopups());
          lilboo.launchPackage(APP_PACKAGE_NAME);
          lilboo.log("观看首页中...");
          lilboo.swipe("up");
        }
      }
    } catch (error) {
      if (error.message.includes("退出脚本")) return;
      throw error;
    }
  }
}


function main() {
  lilboo.KEY_WORDS.unshift({ word: "立即领取", isEquals: true })
  lilboo.KEY_WORDS = lilboo.KEY_WORDS.filter(w => !(w.word == "看视频领"));
  lilboo.KEY_WORDS = lilboo.KEY_WORDS.filter(w => !(w.word == "继续观看"));
  runAllTasks();
}

module.exports = main;