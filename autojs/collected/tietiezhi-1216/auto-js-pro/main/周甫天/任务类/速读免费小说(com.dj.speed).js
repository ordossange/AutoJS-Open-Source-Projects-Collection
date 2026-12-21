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
    "options": [
      { "value": "签到任务", "label": "签到任务" },
      { "value": "看视频赚金币", "label": "看视频赚金币" },
      { "value": "吃饭赚钱", "label": "吃饭赚钱" },
      { "value": "开宝箱得金币", "label": "开宝箱得金币" },
      { "value": "领取", "label": "领取" },
      { "value": "立即领取", "label": "立即领取" },
      { "value": "立即观看", "label": "立即观看" }
    ]
  }
]
// @configuration_end
var { Lilboo } = require("../../modules/dev/lilboo");
var { utils, storage, root } = Lilboo.tools;

/* 必须：初始化创建存储系统 */
const SCRIPT_NAME = "速读免费小说"; // 脚本名称
const APP_LABEL = "速读免费小说"; // 执行的app名称
const APP_PACKAGE_NAME = "com.dj.speed"; // 执行的app包名
var lilboo = new Lilboo({ PACKAGE_NAME: APP_PACKAGE_NAME })
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60) || lilboo.duration); // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;

/* ===========================================配置======================================== */

const TASKS = [
  {
    name: "签到任务",
    btnWord: /^签到$/,
    enabled: true,
    cooldown: 1000 * 60 * 10,
    lastExecutedTime: 0,
  },
  {
    name: "看视频赚金币",
    btnWord: "去观看",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "吃饭赚钱",
    btnWord: "立即领取",
    enabled: false,
    cooldown: 1000 * 60 * 20,
    lastExecutedTime: 0,
  },
  {
    name: "开宝箱得金币",
    btnWord: "开宝箱得金币",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "领取",
    btnWord: /^领取$/,
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "立即领取",
    btnWord: /^立即领取$/,
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "立即观看",
    btnWord: /^立即观看$/,
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  }
];
const enabledTasks = config.tasks;
if (enabledTasks) TASKS.forEach(task => task.enabled = enabledTasks.some(item => item.split(",").map(s => s.trim()).includes(task.name)));


const CONFIG = {

  HOME_PAGE_WORD: [
    "书架",
    "书城",
    "赚金币",
    "分类",
    "我的",
    "推荐",
    "男生",
    "女生",
    "听书",
    "短剧",
    "出版",
  ],

  MINE_PAGE_WORD: [
    "金币",
    "现金",
    "去赚钱",
    "开通会员",
    "阅读记录",
    "消息",
    "关注",
    "阅读偏好",
    "帮助与反馈",
  ],

  MONEY_PAGE_WORD: [
    "书架",
    "书城",
    "领现金",
    "分类",
    "我的",
    "今日金币收益",
    "看视频最高得",
    "签到",
    "惊喜红包",
    "立即领取",
    "新人限时登录礼",
    "阅读提现礼",
    "立即阅读",
    "新人2元见面礼",
    "专享无门槛提现",
    "日常福利",
    "签到任务",
    "签到",
    "看视频赚金币",
    "去观看",
    "听书赚海量金币",
    "去听书",
    "微信任务",
    "支付宝任务",
    "去完成",
    "去阅读",
    "看看赚任务",
    "吃饭赚钱",
    "打开消息通知",
    "领取",
    "打开签到提醒",
    "去设置",
    "开宝箱得金币",
  ],

  LOGIN_WORD: [
    { word: "忍痛拒绝", isEquals: false },
    { word: "始终允许", isEquals: false },
    { word: "同意", isEquals: true },
    { word: "允许", isEquals: true },
    { word: "同意并继续", isEquals: true },
    { word: "知道了", isEquals: false },
    { word: "打开", isEquals: true },
    { word: "同意授权", isEquals: true },
    { word: "同意并登录", isEquals: true },
    { word: "微信登录", isEquals: false },
    { word: "注册", isEquals: false },
    { word: "我的", isEquals: true },
  ],
};
let first_run = true;
let listenStartTime = Date.now();
/* ===========================================方法======================================== */
// 登录
function login() {
  lilboo.log("开始执行登录流程...");
  lilboo.launchPackage(APP_PACKAGE_NAME);
  sleep(3000);
  const startTime = Date.now();
  const duration = 3 * 60 * 1000; // 登录超时时间
  while (Date.now() - startTime < duration) {
    sleep(2000);
    let ocrDate = lilboo.getOcr();

    let len = CONFIG.MINE_PAGE_WORD.filter(word => ocrDate.some(res => res.text.includes(word))).length;
    let isLogin = lilboo.ocrWord("登录", false, null, ocrDate);

    if (len >= 4 && !isLogin) {
      first_run = false;
      lilboo.log("已登陆")
      listenBook();
      return true;
    }

    let result = lilboo.detectKeywords(CONFIG.LOGIN_WORD, true, ocrDate);
    let isClicked = false;
    for (let { word } of CONFIG.LOGIN_WORD) {
      let pos = result[word];
      if (!pos) continue;
      lilboo.log(`检测到登录关键词，点击：${word}，坐标：(${pos.x}, ${pos.y})`);
      lilboo.click(word == "阅读并同意" ? pos.bounds.left + 10 : pos.x, pos.y);
      if (word == "我的") break;
      isClicked = true;
    }

    if (isClicked) continue;
    lilboo.handlePopups(ocrDate);
    lilboo.launchPackage(APP_PACKAGE_NAME);
    Math.random() > 0.8 && lilboo.back(2000);
  }
  lilboo.stop(`登录超时，退出脚本`);
}

function listenBook() {
  for (let i = 0; i < 6; i++) {
    let result = lilboo.getOcr();
    let homeLen = CONFIG.HOME_PAGE_WORD.filter(w => result.some(r => r.text.includes(w))).length;
    lilboo.handlePopups(result);

    let listenBook = lilboo.ocrWord("听书", true, [0, 0, device.width, device.height * 0.2]);
    if (homeLen > 6 && listenBook) {
      lilboo.log("听书");
      lilboo.click(listenBook.x, listenBook.y, 3000, 1);
      lilboo.click(listenBook.x, listenBook.y + 400, 3000);
      lilboo.ocrClick("立即收听", true)
      lilboo.back(3000)
      // let positon = lilboo.yoloFindOne(null, ["X"]);
      // if (!positon) continue;
      // lilboo.swipeFromStart(positon.x, positon.y, "down", 300, 8)
      listenStartTime = Date.now();
      return;
    }

    let bookCity = lilboo.ocrWord("书城", true, [0, ~~(device.height * 0.9), device.width, ~~(device.height * 0.1)], result);
    if (homeLen >= 4 && bookCity) {
      lilboo.log("书城");
      lilboo.click(bookCity.x, bookCity.y, 3000);
      continue;
    }

    lilboo.launchPackage(APP_PACKAGE_NAME);
  }
}

function ensureInMoneyPage() {
  lilboo.launchPackage(APP_PACKAGE_NAME);
  let count = 0;
  const retry_count = 8;
  while (count++ < retry_count) {
    sleep(2000);

    let result = lilboo.getOcr();

    let len = CONFIG.MONEY_PAGE_WORD.filter(w => result.some(r => r.text.includes(w))).length;
    lilboo.log(`检测到${len}个赚钱页面相关按钮`);

    if (len >= 8 && result.some(r => r.text == "提现")) return result;

    lilboo.handlePopups(result);

    if (len >= 8) {
      lilboo.swipe("down")
      sleep(1000)
      lilboo.swipe("down")
      continue;
    }

    let getCash = result.find(r => (r.text == "赚金币" || r.text == "赚金市") && r.y > device.height * 0.9);
    if (len >= 4 && getCash) {
      lilboo.click(getCash.x, getCash.y);
      continue;
    }

    if (count % 2 == 0) lilboo.back();
    lilboo.launchPackage(APP_PACKAGE_NAME);
  }

  utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
  lilboo.clearAll(`清除后台，重新进入${APP_LABEL}`);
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

    task.lastExecutedTime = Date.now();
    lilboo.log(`冷却结束，执行任务：${task.name}`);
    lilboo.click(button.x, button.y);

    // 不同任务执行逻辑
    switch (task.name) {

      case "立即观看":
      case "看视频赚金币":
        lilboo.adHandle();
        return true;

      case "听书赚海量金币":
        if (!lilboo.ocrClick("未开始阅读", true)) return true;
        let listenEndTime = Date.now() + 3 * 60 * 1000;
        while (Date.now() < listenEndTime) {
          sleep(random(60000, 120000));
          lilboo.popupHandleCount(!lilboo.handlePopups());
          lilboo.swipe("left");
        }
        return true;

      case "领取":
      case "立即领取":
      case "签到任务":
      case "开宝箱得金币":
        lilboo.handlePopups();
        return true;
    }
  }
  return false;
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
    setRuntimes()
    lilboo.log(`HID失效，退出脚本`);
    return true;
  }

  if (Date.now() - START_TIME > DURATION_TIME) {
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
      if (Date.now() - listenStartTime > 10 * 60 * 1000) {
        listenBook();
        listenStartTime = Date.now();
      }

      for (let i = 0; i < 4; i++) {
        let result = i === 0 ? ensureInMoneyPage() : lilboo.getOcr();
        if (!result) continue runTask;

        if (execute_tasks(result)) {
          lilboo.handlePopups();
          continue runTask;
        }

        lilboo.log(`当前页面没有可执行任务，上滑寻找任务`);
        lilboo.swipe("up");
        lilboo.yoloClickOne(null, ["X"]);
      }

      lilboo.log(`当前没有可执行任务，观看短剧`);
      let short_video = lilboo.ocrWord("短剧", true, [0, device.height * 0.9, device.width, device.height * 0.1]);
      if (!short_video) continue;
      lilboo.click(short_video.x, short_video.y);
      if (lilboo.ocrClick("热度", false)) continue;

      // 循环检测5分钟
      let endTime = Date.now() + 1000 * 60 * 5;
      while (Date.now() < endTime) {
        if (checkExitConditions()) return;
        sleep(random(30000, 60000));
        lilboo.popupHandleCount(!lilboo.handlePopups());
        lilboo.log(`上滑看视频`);
        lilboo.swipe("up");
      }

    } catch (error) {
      if (error.message.includes("退出脚本")) return;
      else throw error;
    }
  }
}




function main() {
  lilboo.KEY_WORDS.unshift({ word: "额外再领", isEquals: false });
  runAllTasks();
}

module.exports = main;