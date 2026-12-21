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
      "立即领取",
      "金币红包雨",
      "预约领金币",
      "吃饭补贴",
      "开宝箱得金币",
      "签到领金币",
      "翻卡赢金币",
      "看视频赚金币"
    ],
    "options": [
      { "value": "立即领取", "label": "立即领取" },
      { "value": "金币红包雨", "label": "金币红包雨" },
      { "value": "预约领金币", "label": "预约领金币" },
      { "value": "吃饭补贴", "label": "吃饭补贴" },
      { "value": "开宝箱得金币", "label": "开宝箱得金币" },
      { "value": "签到领金币", "label": "签到领金币" },
      { "value": "翻卡赢金币", "label": "翻卡赢金币" },
      { "value": "看视频赚金币", "label": "看视频赚金币" }
    ]
  }
]
// @configuration_end
var { Lilboo } = require("../../modules/dev/lilboo");
var { utils, storage, root } = Lilboo.tools;

/* 必须：初始化创建存储系统 */
const SCRIPT_NAME = "常读免费小说"; // 脚本名称
const APP_LABEL = "常读免费小说"; // 执行的app名称
const APP_PACKAGE_NAME = "com.woodleaves.read"; // 执行的app包名
var lilboo = new Lilboo({ PACKAGE_NAME: APP_PACKAGE_NAME })
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60) || lilboo.duration); // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;

/* ===========================================配置======================================== */

const TASKS = [
  {
    name: "金币红包雨",
    btnWord: "领红包",
    enabled: true,
    cooldown: 1000 * 60 * 5,
    lastExecutedTime: 0,
  },
  {
    name: "签到领金币",
    btnWord: "去签到",
    enabled: true,
    cooldown: 1000 * 60 * 20,
    lastExecutedTime: 0,
  },
  {
    name: "翻卡赢金币",
    btnWord: "立即翻卡",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "看视频赚金币",
    btnWord: "立即领取",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
  {
    name: "立即领取",
    btnWord: /^立即领取$/,
    enabled: true,
    cooldown: 1000 * 60 * 1,
    lastExecutedTime: 0,
  },
  {
    name: "预约领金币",
    btnWord: ["去预约", "去领取"],
    enabled: true,
    cooldown: 1000 * 60 * 20,
    lastExecutedTime: 0,
  },
  {
    name: "吃饭补贴",
    btnWord: "去领取",
    enabled: true,
    cooldown: 1000 * 60 * 10,
    lastExecutedTime: 0,
  },
  {
    name: "开宝箱得金币",
    btnWord: "开宝箱得金币",
    enabled: true,
    cooldown: 1000 * 60 * 2,
    lastExecutedTime: 0,
  },
];

const enabledTasks = config.tasks;
if (enabledTasks) TASKS.forEach(task => task.enabled = enabledTasks.some(item => item.split(",").map(s => s.trim()).includes(task.name)));


const CONFIG = {

  HOME_PAGE_WORD: [
    "书城",
    "短剧",
    "福利",
    "书架",
    "我的",
    "推荐",
    "小说",
    "经典",
    "知识",
    "动漫",
    "视频",
    "故事",
    "听书",
    "漫画"
  ],

  MINE_PAGE_WORD: [
    "浏览历史",
    "赞过",
    "我的订单",
    "我的预约",
    "金币",
    "余额",
    "提现",
  ],

  MONEY_PAGE_WORD: [
    "书城",
    "短剧",
    "福利",
    "书架",
    "我的",
    "新人",
    "提现",
    "新用户",
    "支付宝",
    "去完成",
    "去签到",
    "去预约",
    "去领取",
    "去阅读",
    "去听书",
    "领红包",
    "余额不足",
    "立即领取",
    "日常福利",
    "立即提现",
    "明日加倍",
    "金币收益",
    "现金收益",
    "吃饭补贴",
    "阅读赚金币",
    "听书赚金币",
    "签到领现金",
    "签到领金币",
    "预约领金币",
    "连续看短剧",
    "每日看听读",
    "金币红包雨",
    "连续阅读奖励",
    "开宝箱得金币",
    "看短剧赚金币",
    "看视频赚金币",
    "7天签到领现金",
    "每日看从没看过的剧",
  ],

  LOGIN_WORD: [
    { word: "始终允许", isEquals: false },
    { word: "同意", isEquals: true },
    { word: "始终打开", isEquals: true },
    { word: "允许", isEquals: true },
    { word: "确定", isEquals: true },
    { word: "同意并继续", isEquals: true },
    { word: "知道了", isEquals: false },
    { word: "打开", isEquals: true },
    { word: "同意授权", isEquals: true },
    { word: "同意并登录", isEquals: true },
    { word: "抖音一键登录", isEquals: true },
    { word: "立即登录", isEquals: true },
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
  sleep(5000);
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
    Math.random() > 0.8 && lilboo.back(2000);
    lilboo.launchPackage(APP_PACKAGE_NAME);
  }
  lilboo.stop(`登录超时，退出脚本`);
}

function listenBook() {
  for (let i = 0; i < 6; i++) {
    let result = lilboo.getOcr();
    let homeLen = CONFIG.HOME_PAGE_WORD.filter(w => result.some(r => r.text.includes(w))).length;
    lilboo.handlePopups(result);

    let listenBook = lilboo.ocrWord("听书", true, [0, 0, device.width, device.height * 0.2]);
    if (homeLen > 8 && listenBook) {
      lilboo.log("听书");
      lilboo.click(listenBook.x, listenBook.y, 3000, 1);
      lilboo.click(listenBook.x, listenBook.y + 300, 3000);
      lilboo.back()
      lilboo.back()
      let positon = lilboo.yoloFindOne(null, ["X"]);
      if (!positon) continue;
      lilboo.swipeFromStart(positon.x, positon.y, "left", 300, 8)
      listenStartTime = Date.now();
      return;
    }

    let short_video = lilboo.ocrWord("短剧", true, [0, 0, device.width, device.height * 0.2]);
    if (homeLen >= 8 && short_video) {
      lilboo.log("短剧");
      lilboo.swipeFromStart(short_video.x, short_video.y, "left", 300, 8)
      continue;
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

    if (len >= 8 && result.some(r => r.text.includes("金币收益") || r.text.includes("现金收益"))) return result;

    lilboo.handlePopups(result);

    let welfareBtn = lilboo.ocrWord("福利", false, [0, ~~(device.height * 0.9), device.width, ~~(device.height * 0.1)], result);
    if (len >= 8 && welfareBtn) {
      lilboo.doubleClick(welfareBtn.x, welfareBtn.y);
      continue;
    }

    if (len >= 4 && welfareBtn) {
      lilboo.click(welfareBtn.x, welfareBtn.y);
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

    lilboo.log(`执行任务：${typeof task.name === "string" ? task.name : button.text}`);
    task.lastExecutedTime = Date.now();
    lilboo.click(button.x, button.y, 3000);

    if (/^点击领(?:\d+|金币)$/.test(button.text)) {
      lilboo.handlePopups();
      return true
    }

    switch (task.name) {
      case "签到领金币":
        lilboo.ocrClick("立即签到", false);
        return true;

      case "立即领取":
      case "翻卡赢金币":
      case "开宝箱得金币":
        lilboo.handlePopups();
        return true

      case "金币红包雨":
        sleep(2000)
        let now = Date.now();
        while (Date.now() < now + 10000) {
          let redPacket = images.findMultiColors(captureScreen(), "#fada69", [[-19, -39, "#f76256"], [61, -23, "#fa5c54"], [-39, -12, "#fce391"], [-59, 21, "#ffb2a4"], [48, 44, "#f86358"], [-56, 61, "#ffaea2"], [14, 87, "#fe7067"]], { threshold: [26] })
          redPacket && lilboo.Hid.mouse.INSTANCE.click(redPacket.x, redPacket.y)
        }
        return true;

      case "看视频赚金币":
        lilboo.adHandle();
        return true

      case "预约领金币":
        sleep(2222);
        lilboo.ocrClick("立即预约领取", true);
        return true

      case "吃饭补贴":
        sleep(3000);
        let eatResult = lilboo.getOcr();
        let eatBtn = eatResult.find(res => /^领.*?补贴.*?金币$/.test(res.text));
        if (eatBtn) {
          lilboo.click(eatBtn.x, eatBtn.y);
          lilboo.handlePopups();
        } else if (lilboo.ocrClick("看视频补领", false)) lilboo.adHandle();
        return true

      case "七天签到必得":
        sleep(10000);
        lilboo.ocrClick("立即签到", false);
        return true

      case "开宝箱得金币":
        lilboo.ocrClick("开宝箱得金币", true);
        lilboo.handlePopups();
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
      if (Date.now() - listenStartTime > 10 * 60 * 1000) {
        listenBook();
        listenStartTime = Date.now();
      }

      for (let i = 0; i < 4; i++) {
        let result = i === 0 ? ensureInMoneyPage() : lilboo.getOcr();
        if (!result) continue runTask;

        lilboo.popupHandleCount(!lilboo.handlePopups(result))
        if (execute_tasks(result)) continue runTask;

        lilboo.log(`当前页面没有可执行任务，上滑寻找任务`);
        lilboo.swipe("up");
      }

      lilboo.log(`当前没有可执行任务，观看短剧`);
      let short_video = lilboo.ocrWord("短剧", true, [0, device.height * 0.9, device.width, device.height * 0.1]);
      if (!short_video) continue;
      lilboo.click(short_video.x, short_video.y);
      if (!lilboo.ocrClick("热度", false)) continue;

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
      throw error;
    }
  }
}

function main() {
  lilboo.KEY_WORDS.unshift({ word: "领取今日现金", isEquals: false });
  lilboo.KEY_WORDS = lilboo.KEY_WORDS.filter(item => item.word != "看视频领取");
  lilboo.KEY_WORDS = lilboo.KEY_WORDS.filter(item => item.word != "看视频领");
  runAllTasks();
}

module.exports = main;