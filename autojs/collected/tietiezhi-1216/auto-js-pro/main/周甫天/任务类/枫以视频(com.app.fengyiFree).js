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
      "新人限时登录礼",
      "见面礼",
      "每日签到",
      "看广告赚金币",
      "看短视频赚金币",
      "看短剧赚双份钱",
      "点击秒赚金币",
      "吃饭赚钱",
      "开宝箱得金币",
      "领取"
    ],
    "options": [
      { "value": "新人限时登录礼", "label": "新人限时登录礼" },
      { "value": "见面礼", "label": "见面礼" },
      { "value": "每日签到", "label": "每日签到" },
      { "value": "看广告赚金币", "label": "看广告赚金币" },
      { "value": "看短视频赚金币", "label": "看短视频赚金币" },
      { "value": "看短剧赚双份钱", "label": "看短剧赚双份钱" },
      { "value": "点击秒赚金币", "label": "点击秒赚金币" },
      { "value": "吃饭赚钱", "label": "吃饭赚钱" },
      { "value": "开宝箱得金币", "label": "开宝箱得金币" },
      { "value": "领取", "label": "领取" }
    ]
  }
]
// @configuration_end
var { Lilboo } = require("../../modules/dev/lilboo");
var { utils, storage, root } = Lilboo.tools;

/* 必须：初始化创建存储系统 */
const SCRIPT_NAME = "枫以视频"; // 脚本名称
const APP_LABEL = "枫以视频"; // 执行的app名称
const APP_PACKAGE_NAME = "com.app.fengyiFree"; // 执行的app包名
var lilboo = new Lilboo({ PACKAGE_NAME: APP_PACKAGE_NAME, })
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60) || lilboo.duration); // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;


/* ===========================================配置======================================== */

const TASKS = [
  {
    name: "新人限时登录礼",
    btnWord: "立即领取",
    enabled: true,
    cooldown: 1000 * 60 * 20, // 每24小时一次
    lastExecutedTime: 0,
  },
  {
    name: "见面礼",
    btnWord: "立即领取",
    enabled: true,
    cooldown: 1000 * 60 * 20,
    lastExecutedTime: 0,
  },
  {
    name: "每日签到",
    btnWord: /^签到$/,
    enabled: true,
    cooldown: 1000 * 60 * 60 * 24,
    lastExecutedTime: 0,
  },
  {
    name: "看广告赚金币",
    btnWord: "看视频",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "看短视频赚金币",
    btnWord: "领取",
    enabled: true,
    cooldown: 1000 * 60 * 2, // 每24小时一次
    lastExecutedTime: 0,
  },
  {
    name: "看短剧赚双份钱",
    btnWord: "去看看",
    enabled: false,
    cooldown: 1000 * 60 * 2, // 每24小时一次
    lastExecutedTime: 0,
  },

  {
    name: "点击秒赚金币",
    btnWord: "立即领取",
    enabled: true,
    cooldown: 1000 * 60 * 5,
    lastExecutedTime: 0,
  },
  {
    name: "吃饭赚钱",
    btnWord: "立即领取",
    enabled: true,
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
    name: /^领取$/,
    btnWord: /^领取$/,
    enabled: true,
    cooldown: 2, // 每24小时一次
    lastExecutedTime: 0,
  }
];

const enabledTasks = config.tasks;
if (enabledTasks) TASKS.forEach(task => task.enabled = enabledTasks.some(item => item.split(",").map(s => s.trim()).includes(task.name)));


const CONFIG = {
  HOME_PAGE_WORD: [
    "我的关注",
    "喜欢",
    "收藏",
    "观看历史",
  ],

  HOME_ELEMENT: [
    "我",
    "首页",
    "关注",
    "追剧",
    "优选",
    "推荐",
    "赚现金",
  ],

  MONEY_PAGE_WORD: [
    "我",
    "提现",
    "签到",
    "首页",
    "领取",
    "兑现金",
    "见面礼",
    "去看看",
    "去抽奖",
    "登录礼",
    "看视频",
    "赚现金",
    "现金收益",
    "金币收益",
    "日常福利",
    "每日签到",
    "新人福利",
    "立即领取",
    "立即提现",
    "睡觉赚钱",
    "吃饭赚钱",
    "阅读提现礼",
    "天天拆红包",
    "抽奖得大礼",
    "看广告赚金币",
    "点击秒赚金币",
    "开宝箱得金币",
    "看短视频赚金币",
    "看短剧赚双份钱",
    "新人限时登录礼",
  ],

  LOGIN_WORD: [
    { word: "始终允许", isEquals: false },
    { word: "允许", isEquals: true },
    { word: "始终打开", isEquals: true },
    { word: "打开", isEquals: true },
    { word: "同意并继续", isEquals: true },
    { word: "同意", isEquals: true },
    { word: "我知道了", isEquals: true },
    { word: "我已经阅读并同意", isEquals: false },
    { word: "本机号码一键登录", isEquals: true },
    { word: "同意并登录", isEquals: true },
    { word: "微信登录", isEquals: false },
    { word: "注册", isEquals: false },
    { word: "我", isEquals: true },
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
    sleep(2000);
    let ocrDate = lilboo.getOcr();


    let len = CONFIG.HOME_PAGE_WORD.filter(word => ocrDate.some(res => res.text.includes(word))).length;
    let isLogin = lilboo.ocrWord("登录", false, null, ocrDate);

    if (len >= 3 && !isLogin) {
      first_run = false;
      lilboo.log("已登陆")
      return true;
    }

    let result = lilboo.detectKeywords(CONFIG.LOGIN_WORD, true, ocrDate);
    let isClicked = false;
    for (let { word } of CONFIG.LOGIN_WORD) {
      let pos = result[word];
      if (!pos) continue;
      isClicked = true;
      lilboo.log(`检测到登录关键词，点击：${word}，坐标：(${pos.x}, ${pos.y})`);

      lilboo.click(word === "我已经阅读并同意" ? pos.bounds.left - 10 : pos.x, pos.y);
    }

    lilboo.handlePopups(ocrDate);
    if (isClicked) continue;
    Math.random() > 0.8 && lilboo.back(2000);
    lilboo.launchPackage(APP_PACKAGE_NAME);
  }
  lilboo.stop(`登录超时，退出脚本`);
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

    if (len >= 8 && result.some(r => r.text == "兑现金")) {
      lilboo.yoloClickOne();
      lilboo.swipe("down");
      sleep(1000);
      lilboo.swipe("down");
      return lilboo.getOcr();
    }

    lilboo.handlePopups(result);

    let makeMoneyBtn = lilboo.ocrWord("赚现金", true, [0, ~~(device.height * 0.9), device.width, ~~(device.height * 0.1)], result);
    if (len >= 3 && makeMoneyBtn) {
      lilboo.click(makeMoneyBtn.x, makeMoneyBtn.y);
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
      case "新人限时登录礼":
        sleep(3000)
        lilboo.ocrClick("立即领取", false, null);
        return true;

      case "看广告赚金币":
        lilboo.adHandle();
        return true;

      case "点击秒赚金币":
        sleep(8888)
        lilboo.handlePopups();
        return true;

      case "见面礼":
      case "每日签到":
      case "开宝箱得金币":
      case "看短视频赚金币":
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

        lilboo.handlePopups(result);
        if (execute_tasks(result)) {
          taskExecuted = true;
          break;
        }
        let len = CONFIG.MONEY_PAGE_WORD.filter(w => result.some(r => r.text.includes(w))).length;
        if (len <= 8) continue runTask;
        lilboo.log(`没有任务执行，尝试上滑`);
        lilboo.popupHandleCount(!lilboo.handlePopups(result));
        lilboo.swipe("up");
      }

      // 执行任务后开始下一轮任务
      if (taskExecuted) continue;

      // 没有任务执行，观看主页
      lilboo.log(`当前没有可执行任务，看5分钟视频`);
      let home_button = lilboo.ocrWord("首页", true, [0, ~~(device.height * 0.9), device.width, ~~(device.height * 0.1)]);
      if (!home_button) continue;

      lilboo.click(home_button.x, home_button.y);

      // 循环检测5分钟
      let endTime = Date.now() + 1000 * 60 * 5; // 5分钟
      while (Date.now() < endTime) {
        if (checkExitConditions()) break;
        result = lilboo.getOcr();
        let len = CONFIG.HOME_ELEMENT.filter(w => result.some(r => r.text.includes(w))).length;
        if (len <= 4) break;
        lilboo.log("上滑看视频...");
        lilboo.swipe("up");
        sleep(random(10000, 20000));
      }
    } catch (error) {
      if (error.message.includes("退出脚本")) return;
      throw error;
    }
  }
}


function main() {
  lilboo.KEY_WORDS = lilboo.KEY_WORDS.filter(item => item.word != "看视频领")
  lilboo.KEY_WORDS.push({ word: "继续看视频", isEquals: true })
  runAllTasks();
}

module.exports = main;