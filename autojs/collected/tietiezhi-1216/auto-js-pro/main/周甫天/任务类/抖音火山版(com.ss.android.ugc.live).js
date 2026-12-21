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
      "签到",
      "点击领",
      "逛街得火苗",
      "七天签到必得",
      "看广告赚金币",
      "开宝箱得火苗",
      "看视频赚火苗",
      "看直播领火苗",
      "限时任务赚火苗",
      "吃饭打卡赚金币"
    ],
    "options": [
      { "value": "签到", "label": "签到" },
      { "value": "点击领", "label": "点击领" },
      { "value": "逛街得火苗", "label": "逛街得火苗" },
      { "value": "七天签到必得", "label": "七天签到必得" },
      { "value": "看广告赚金币", "label": "看广告赚金币" },
      { "value": "开宝箱得火苗", "label": "开宝箱得火苗" },
      { "value": "看视频赚火苗", "label": "看视频赚火苗" },
      { "value": "看直播领火苗", "label": "看直播领火苗" },
      { "value": "吃饭打卡赚金币", "label": "吃饭打卡赚金币" },
      { "value": "限时任务赚火苗", "label": "限时任务赚火苗" }
    ]
  }
]
// @configuration_end
var { Lilboo } = require("../../modules/dev/lilboo");
var { utils, storage, root } = Lilboo.tools;

/* 必须：初始化创建存储系统 */
const SCRIPT_NAME = "抖音火山版"; // 脚本名称
const APP_LABEL = "抖音火山版"; // 执行的app名称
const APP_PACKAGE_NAME = "com.ss.android.ugc.live"; // 执行的app包名
var lilboo = new Lilboo({ PACKAGE_NAME: APP_PACKAGE_NAME })
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60) || lilboo.duration); // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;

/* ===========================================配置======================================== */

const TASKS = [
  {
    name: "签到",
    btnWord: "去签到",
    enabled: true,
    cooldown: 1000 * 60 * 60 * 24,
    lastExecutedTime: 0,
  },
  {
    name: "七天签到必得7元",
    btnWord: "去签到",
    enabled: true,
    cooldown: 1000 * 60 * 60 * 24,
    lastExecutedTime: 0,
  },
  {
    name: "点击领",
    btnWord: /^点击领(?:\d+|金币)$/,
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "吃饭打卡赚金币",
    btnWord: "去领取",
    enabled: true,
    cooldown: 1000 * 60 * 20,
    lastExecutedTime: 0,
  },
  {
    name: "看广告赚金币",
    btnWord: "去领取",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "开宝箱得火苗",
    btnWord: "开宝箱得火苗",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
    completedCount: 0,
    maxCount: 3,
  },
  {
    name: "逛街得火苗",
    btnWord: "去逛街",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "看视频赚火苗",
    btnWord: "看视频",
    enabled: true,
    cooldown: 1000 * 60 * 10,
    lastExecutedTime: 0,
  },
  {
    name: "看直播领火苗",
    btnWord: "去看看",
    enabled: false,
    cooldown: 1000 * 60 * 10,
    lastExecutedTime: 0,
  },
  {
    name: "限时任务赚火苗",
    btnWord: "去领取",
    enabled: 1000 * 60 * 3,
    cooldown: 0,
    lastExecutedTime: 0,
  },
  {
    name: "七天签到必得",
    btnWord: "去领取",
    enabled: true,
    cooldown: 1000 * 60 * 10,
    lastExecutedTime: 0,
  },
];

const enabledTasks = config.tasks;
if (enabledTasks) TASKS.forEach(task => task.enabled = enabledTasks.some(item => item.split(",").map(s => s.trim()).includes(task.name)));


const CONFIG = {

  HOME_ELEMENT: ["同城", "关注", "关注", "直播", "视频", "推荐", "商城", "首页", "朋友", "消息", "我", "免费送好友现金", "发现通讯录好友", "好友助力开红包"],

  MONEY_PAGE_WORD: [
    "去签到",
    "去查看",
    "去逛街",
    "去看看",
    "看视频",
    "玩游戏",
    "开红包",
    "领红包",
    "去提现",
    "去领取",
    "赚火力",
    "日常任务",
    "火苗收益",
    "我的火苗",
    "限时福利",
    "签到领火苗",
    "天天拍作品",
    "逛街得火苗",
    "天天领红包",
    "火山小游戏",
    "开宝箱得火苗",
    "看直播领火苗",
    "看视频赚火苗",
    "发作品爆火苗",
    "限时任务爆火苗",
    "免费送好友现金",
    "发现通讯录好友",
    "好友助力开红包",
    "七天签到必得7元",
  ],

  LOGIN_WORD: [
    { word: "始终允许", isEquals: false },
    { word: "始终打开", isEquals: true },
    { word: "同意", isEquals: true },
    { word: "允许", isEquals: true },
    { word: "同意并继续", isEquals: true },
    { word: "知道了", isEquals: false },
    { word: "打开", isEquals: true },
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
    let result = lilboo.getOcr();

    const login_words = ["抖音商城", "观看历史", "我的钱包", "稍后再看", "作品", "收藏", "喜欢"];
    let len = login_words.filter(word => result.some(res => res.text.includes(word))).length;
    let isLogin = lilboo.ocrWord("登录", false, null, result);
    if (len >= 4 && !isLogin) {
      lilboo.log(`已登陆`);
      lilboo.ocrClick("首页", true, [0, device.height * 0.9, device.width, device.height * 0.1], result);
      first_run = false;
      return true;
    }

    if (isLogin) return lilboo.stop(`请手动登录后再执行该脚本`);

    let loginResult = lilboo.detectKeywords(CONFIG.LOGIN_WORD, true, result);
    let is_clicked = false;
    for (let { word } of CONFIG.LOGIN_WORD) {
      let pos = loginResult[word];
      if (!pos) continue;
      lilboo.log(`检测到登录关键词，点击：${word}，坐标：(${pos.x}, ${pos.y})`);
      lilboo.click(pos.x, pos.y);
      if (word == "我") break;
      is_clicked = true;
    }

    if (is_clicked) continue;
    lilboo.handlePopups(result);
    lilboo.launchPackage(APP_PACKAGE_NAME);
    Math.random() > 0.8 && lilboo.back();
  }
  lilboo.stop(`登录超时，退出脚本`);
}

function ensureInMoneyPage() {

  for (let i = 0; i < 8; i++) {
    let result = lilboo.getOcr();
    const topRegion = [0, 0, device.width, device.height * 0.1];
    let len = CONFIG.MONEY_PAGE_WORD.filter(w => result.some(r => r.text.includes(w))).length;
    lilboo.log(`检测到${len}个赚钱页面相关按钮`);
    // 检查是否已在赚钱页面
    if (len >= 6 && lilboo.ocrWord("我的火苗", true, topRegion, result)) {
      lilboo.yoloClickOne(null, ["X"])
      return result;
    }

    // 在赚钱页面但不是在页面顶部，点击详情按钮
    let flameTop = lilboo.ocrWord("火苗", false, topRegion, result);
    if (len >= 6 && flameTop) {
      lilboo.yoloClickOne(null, ["X"])
      lilboo.click(flameTop.x, flameTop.y);
      continue;
    }

    let homeLen = CONFIG.HOME_ELEMENT.filter(w => result.some(r => r.text.includes(w))).length;
    let redPacket = images.findMultiColors(captureScreen(), "#ffefdb", [[-8, -13, "#ff3f52"], [7, -12, "#fc3e51"], [18, -12, "#ff3253"], [-9, 3, "#ffdbb2"], [3, 3, "#ffb56c"], [11, 3, "#fed5a5"], [5, 3, "#fd943f"], [-11, 19, "#fc4647"], [4, 18, "#fa273d"], [12, 16, "#f32239"]], { threshold: [26] })
      || images.findMultiColors(captureScreen(), "#ff4053", [[24, 30, "#fb862b"], [49, 61, "#ff294b"], [49, 0, "#fe3856"], [27, 29, "#f58630"], [7, 58, "#ff3243"], [0, 29, "#ffe9b5"], [26, 29, "#fe8b32"], [52, 27, "#ffd7b3"]], { threshold: [26] })

    if (homeLen >= 6 && redPacket) {
      lilboo.click(redPacket.x, redPacket.y);
      continue;
    }

    // 其他情况
    lilboo.handlePopups(result);
    lilboo.back();
    lilboo.launchPackage(APP_PACKAGE_NAME);
    sleep(2000);
  }

  // 多次尝试失败后的处理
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
      case "看直播领火苗":
        let endLive = Date.now() + 1000 * 60 * 4;
        while (Date.now() < endLive) {
          sleep(random(30000, 60000));
          lilboo.swipe("up");
        }
        return true;

      case "限时任务赚火苗":
        lilboo.adHandle();
        return true

      case "签到":
      case "七天签到必得":
        sleep(10000);
        lilboo.ocrClick("立即签到", false);
        return true

      case "点击领":
      case "开宝箱得火苗":
        // task.completedCount++;
        lilboo.handlePopups();
        return true

      case "逛街得火苗":
        let endStreet = Date.now() + 65 * 1000;
        while (Date.now() < endStreet) {
          Math.random() > 0.8 ? lilboo.swipe("down") : lilboo.swipe("up");
          sleep(random(3000, 7000));
        }
        return true

      case "吃饭打卡赚金币":
        sleep(3000);
        let eatResult = lilboo.getOcr();
        if (lilboo.ocrClick("点击补领", true, null, eatResult) || lilboo.ocrClick("看指定视频领", false, null, eatResult))
          lilboo.adHandle();
        return true

      case "看视频赚火苗":
        let endVedio = Date.now() + 1000 * 60 * 3;
        while (Date.now() < endVedio) {
          sleep(random(10000, 20000));
          lilboo.swipe("up");
        }
        return true

      case "七天签到必得5元":
        lilboo.ocrClick("点击领取", true)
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

      lilboo.log(`当前没有可执行任务，观看主页`);
      lilboo.back(3000);
      lilboo.ocrClick("首页", true, [0, device.height * 0.9, device.width, device.height * 0.1]);
      // 循环检测5分钟
      let endTime = Date.now() + 1000 * 60 * 5; // 5分钟
      while (Date.now() < endTime) {
        if (checkExitConditions()) return;
        let result = lilboo.getOcr();
        let homeLen = CONFIG.HOME_ELEMENT.filter(w => result.some(r => r.text.includes(w))).length;
        if (homeLen <= 6) break;

        sleep(random(10000, 20000));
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
  runAllTasks();
}

module.exports = main;